import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ArrayList<Student> students = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        int choice = 0;

        while (choice != 4) {
            System.out.println("\n=== Student Management System ===");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student by ID");
            System.out.println("4. Exit");

            choice = readInt(scanner, "Enter your choice: ");

            switch (choice) {
                case 1:
                    int id = readInt(scanner, "Enter Student ID: ");

                    if (findStudentById(students, id) != null) {
                        System.out.println("A student with ID " + id + " already exists.");
                        break;
                    }

                    System.out.print("Enter Student Name: ");
                    String name = scanner.nextLine();

                    int age = readInt(scanner, "Enter Student Age: ");

                    System.out.print("Enter Department: ");
                    String department = scanner.nextLine();

                    students.add(new Student(id, name, age, department));
                    System.out.println("Student added successfully!");
                    break;

                case 2:
                    if (students.isEmpty()) {
                        System.out.println("No students found.");
                    } else {
                        System.out.println("\n--- All Students ---");
                        for (Student s : students) {
                            s.displayInfo();
                        }
                    }
                    break;

                case 3:
                    int searchId = readInt(scanner, "Enter Student ID to search: ");
                    Student foundStudent = findStudentById(students, searchId);

                    if (foundStudent != null) {
                        System.out.println("\nStudent Found:");
                        foundStudent.displayInfo();
                    } else {
                        System.out.println("Student with ID " + searchId + " not found.");
                    }
                    break;

                case 4:
                    System.out.println("Exiting Student Management System. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice. Please select a number from 1 to 4.");
            }
        }

        scanner.close();
    }

    private static int readInt(Scanner scanner, String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextInt()) {
            System.out.print("Invalid number. " + prompt);
            scanner.nextLine();
        }
        int value = scanner.nextInt();
        scanner.nextLine();
        return value;
    }

    private static Student findStudentById(ArrayList<Student> students, int id) {
        for (Student s : students) {
            if (s.getId() == id) {
                return s;
            }
        }
        return null;
    }
}