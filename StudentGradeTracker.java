import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class StudentGradeTracker extends JFrame {

JTextField nameField, mark1Field, mark2Field, mark3Field;

JButton addButton, clearButton, summaryButton, deleteButton;

JTable table;
DefaultTableModel model;

JLabel totalStudentsLabel;
JLabel highestLabel;
JLabel lowestLabel;
JLabel classAverageLabel;

ArrayList<Student> students = new ArrayList<>();

class Student {
    String name;
    int m1, m2, m3;
    int total;
    double average;
    String grade;

    Student(String name, int m1, int m2, int m3) {
        this.name = name;
        this.m1 = m1;
        this.m2 = m2;
        this.m3 = m3;

        total = m1 + m2 + m3;
        average = total / 3.0;

        if (average >= 90)
            grade = "A";
        else if (average >= 75)
            grade = "B";
        else if (average >= 50)
            grade = "C";
        else
            grade = "F";
    }
}

public StudentGradeTracker() {

    setTitle("Student Grade Management System");
    setSize(950, 650);
    setLocationRelativeTo(null);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

    setLayout(new BorderLayout(10, 10));

    JLabel heading = new JLabel(
            "STUDENT GRADE MANAGEMENT SYSTEM",
            JLabel.CENTER);

    heading.setFont(new Font("Arial", Font.BOLD, 24));
    heading.setBorder(BorderFactory.createEmptyBorder(15, 10, 15, 10));

    add(heading, BorderLayout.NORTH);

    JPanel inputPanel = new JPanel();
inputPanel.setBorder(
        BorderFactory.createTitledBorder("Enter Student Details"));
inputPanel.setLayout(new GridBagLayout());

GridBagConstraints gbc = new GridBagConstraints();
gbc.insets = new Insets(10, 10, 10, 10);
gbc.anchor = GridBagConstraints.WEST;

Dimension fieldSize = new Dimension(180, 28);

nameField = new JTextField();
nameField.setPreferredSize(fieldSize);

mark1Field = new JTextField();
mark1Field.setPreferredSize(new Dimension(80, 28));

mark2Field = new JTextField();
mark2Field.setPreferredSize(new Dimension(80, 28));

mark3Field = new JTextField();
mark3Field.setPreferredSize(new Dimension(80, 28));

gbc.gridx = 0;
gbc.gridy = 0;
inputPanel.add(new JLabel("Student Name"), gbc);

gbc.gridx = 1;
inputPanel.add(nameField, gbc);

gbc.gridx = 0;
gbc.gridy = 1;
inputPanel.add(new JLabel("Subject 1 Marks"), gbc);

gbc.gridx = 1;
inputPanel.add(mark1Field, gbc);

gbc.gridx = 0;
gbc.gridy = 2;
inputPanel.add(new JLabel("Subject 2 Marks"), gbc);

gbc.gridx = 1;
inputPanel.add(mark2Field, gbc);

gbc.gridx = 0;
gbc.gridy = 3;
inputPanel.add(new JLabel("Subject 3 Marks"), gbc);

gbc.gridx = 1;
inputPanel.add(mark3Field, gbc);

    addButton = new JButton("Add Student");
    clearButton = new JButton("Clear");
    summaryButton = new JButton("Generate Summary");
    deleteButton = new JButton("Delete Selected");

    JPanel buttonPanel = new JPanel();
    buttonPanel.add(addButton);
    buttonPanel.add(clearButton);
    buttonPanel.add(summaryButton);
    buttonPanel.add(deleteButton);

    JPanel topCenterPanel = new JPanel(new BorderLayout());
    topCenterPanel.add(inputPanel, BorderLayout.CENTER);
    topCenterPanel.add(buttonPanel, BorderLayout.SOUTH);

    add(topCenterPanel, BorderLayout.WEST);

    String[] columns = {
            "Name",
            "Subject 1",
            "Subject 2",
            "Subject 3",
            "Total",
            "Average",
            "Grade"
    };

    model = new DefaultTableModel(columns, 0);

    table = new JTable(model);
    table.setRowHeight(25);
    table.getTableHeader().setFont(
            new Font("Arial", Font.BOLD, 14));

    JScrollPane scrollPane = new JScrollPane(table);
    scrollPane.setBorder(
            BorderFactory.createTitledBorder("Student Records"));

    add(scrollPane, BorderLayout.CENTER);

    JPanel summaryPanel = new JPanel(new GridLayout(4, 1, 5, 5));
    summaryPanel.setBorder(
            BorderFactory.createTitledBorder("Summary Report"));

    totalStudentsLabel = new JLabel("Total Students : 0");
    highestLabel = new JLabel("Highest Average : -");
    lowestLabel = new JLabel("Lowest Average : -");
    classAverageLabel = new JLabel("Class Average : -");

    summaryPanel.add(totalStudentsLabel);
    summaryPanel.add(highestLabel);
    summaryPanel.add(lowestLabel);
    summaryPanel.add(classAverageLabel);

    add(summaryPanel, BorderLayout.SOUTH);

    addButton.addActionListener(e -> addStudent());

    clearButton.addActionListener(e -> clearFields());

    summaryButton.addActionListener(e -> generateSummary());

    deleteButton.addActionListener(e -> deleteStudent());

    setVisible(true);
}

private void addStudent() {

    try {

        String name = nameField.getText().trim();

        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please enter student name.");
            return;
        }

        int m1 = Integer.parseInt(mark1Field.getText());
        int m2 = Integer.parseInt(mark2Field.getText());
        int m3 = Integer.parseInt(mark3Field.getText());

        if (m1 < 0 || m1 > 100 ||
            m2 < 0 || m2 > 100 ||
            m3 < 0 || m3 > 100) {

            JOptionPane.showMessageDialog(
                    this,
                    "Marks should be between 0 and 100.");
            return;
        }

        Student student = new Student(name, m1, m2, m3);

        students.add(student);

        model.addRow(new Object[]{
                student.name,
                student.m1,
                student.m2,
                student.m3,
                student.total,
                String.format("%.2f", student.average),
                student.grade
        });

        JOptionPane.showMessageDialog(
                this,
                "Student added successfully!");

        clearFields();

    } catch (Exception ex) {

        JOptionPane.showMessageDialog(
                this,
                "Please enter valid numeric marks.");
    }
}

private void clearFields() {

    nameField.setText("");
    mark1Field.setText("");
    mark2Field.setText("");
    mark3Field.setText("");
}

private void generateSummary() {

    if (students.isEmpty()) {

        JOptionPane.showMessageDialog(
                this,
                "No student records available.");
        return;
    }

    double highest = students.get(0).average;
    double lowest = students.get(0).average;
    double sum = 0;

    for (Student s : students) {

        if (s.average > highest)
            highest = s.average;

        if (s.average < lowest)
            lowest = s.average;

        sum += s.average;
    }

    double classAverage = sum / students.size();

    totalStudentsLabel.setText(
            "Total Students : " + students.size());

    highestLabel.setText(
            "Highest Average : " +
                    String.format("%.2f", highest));

    lowestLabel.setText(
            "Lowest Average : " +
                    String.format("%.2f", lowest));

    classAverageLabel.setText(
            "Class Average : " +
                    String.format("%.2f", classAverage));
}

private void deleteStudent() {

    int selectedRow = table.getSelectedRow();

    if (selectedRow == -1) {

        JOptionPane.showMessageDialog(
                this,
                "Please select a student record.");
        return;
    }

    students.remove(selectedRow);
    model.removeRow(selectedRow);

    JOptionPane.showMessageDialog(
            this,
            "Record deleted successfully.");
}

public static void main(String[] args) {

    SwingUtilities.invokeLater(() ->
            new StudentGradeTracker());
}

}
