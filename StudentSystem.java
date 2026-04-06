import java.util.Scanner;
public class StudentSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = 5;
        int[] id = new int[n];
        String[] name = new String[n];
        int[] marks = new int[n];
        int count = 0;
        int ch;
        do {
            System.out.println("\n--- STUDENT SYSTEM ---");
            System.out.println("1. Add Student");
            System.out.println("2. Display Students");
            System.out.println("3. Search Student by ID");
            System.out.println("4. Find Topper");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            ch = sc.nextInt();
            switch (ch) {
                case 1:
                    if (count < n) {
                        System.out.print("Enter ID: ");
                        id[count] = sc.nextInt();
                        System.out.print("Enter Name: ");
                        name[count] = sc.next();
                        System.out.print("Enter Marks: ");
                        marks[count] = sc.nextInt();
                        count++;
                        System.out.println("Student Added");
                    } else {
                        System.out.println("Storage Full");
                    }
                    break;
                case 2:
                    if (count == 0) {
                        System.out.println("No Students");
                    } else {
                        for (int i = 0; i < count; i++) {
                            System.out.println(id[i] + " " + name[i] + " " + marks[i]);
                        }
                    }
                    break;
                case 3:
                    System.out.print("Enter ID to search: ");
                    int s = sc.nextInt();
                    int found = 0;
                    for (int i = 0; i < count; i++) {
                        if (id[i] == s) {
                            System.out.println("Found: " + name[i] + " " + marks[i]);
                            found = 1;
                            break;
                        }
                    }
                    if (found == 0)
                        System.out.println("Student Not Found");
                    break;
                case 4:
                    if (count == 0) {
                        System.out.println("No Data");
                    } else {
                        int max = marks[0];
                        int pos = 0;
                        for (int i = 1; i < count; i++) {
                            if (marks[i] > max) {
                                max = marks[i];
                                pos = i;
                            }
                        }
                        System.out.println("Topper: " + name[pos] + " with " + max);
                    }
                    break;
                case 5:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid Choice");
            }
        } while (ch != 5);
    }
}