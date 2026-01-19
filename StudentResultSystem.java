import java.util.Scanner;

public class StudentResultSystem {

    static char calculateGrade(double percentage) {
        if (percentage >= 90) return 'A';
        else if (percentage >= 75) return 'B';
        else if (percentage >= 60) return 'C';
        else if (percentage >= 40) return 'D';
        else return 'F';
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.print("Enter Student Name: ");
            String name = sc.nextLine();

            int subjects = 3;
            int total = 0;

            for (int i = 1; i <= subjects; i++) {
                System.out.print("Enter marks for subject " + i + ": ");
                int marks = sc.nextInt();

                if (marks < 0 || marks > 100) {
                    System.out.println("Invalid marks! Try again.");
                    i--;
                    continue;
                }
                total += marks;
            }

            sc.nextLine(); 

            double percentage = (total / (subjects * 100.0)) * 100;
            char grade = calculateGrade(percentage);

            System.out.println("\n--- Result Summary ---");
            System.out.println("Name: " + name);
            System.out.println("Total Marks: " + total);
            System.out.println("Percentage: " + percentage + "%");
            System.out.println("Grade: " + grade);

            switch (grade) {
                case 'A': System.out.println("Excellent"); break;
                case 'B': System.out.println("Very Good"); break;
                case 'C': System.out.println("Good"); break;
                case 'D': System.out.println("Needs Improvement"); break;
                case 'F': System.out.println("Failed"); break;
            }

            System.out.print("\nDo you want to enter another student? (yes/no): ");
            String choice = sc.nextLine();

            if (choice.equalsIgnoreCase("no")) {
                break;
            }
        }
        sc.close();
    }
}
