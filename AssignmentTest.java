public class AssignmentTest {

    static class Car {

        public Car(int yr, String mk) {
            this.year = yr;
            this.make = mk;
        }

        int year;
        String make;

    }

    static class Dog {
        public Dog(String nm, int age) {
            this.name = nm;
            this.age = age;
        }

        String name;
        int age;

       
    }

    static class Student {
        
         public Student(String fn, String ln, int SID) {
            this.firstName=fn;
            this.lastName=ln;
            this.studentId=SID;     
        }
        
        
        
        String firstName;
        String lastName;
        int studentId;
    }

    public static void main(String[] args) {
        Car myCar1 = new Car(2022, "Honda");
        Car myCar2 = new Car(2000, "Lincoln");
        Car myCar3 = new Car(2014, "Lamborghini");
        Dog myDog1 = new Dog("Sparky", 5);
        Dog myDog2 = new Dog("Bella", 8);
        Dog myDog3 = new Dog("Sparky", 5);
        Student myStudent1 = new Student("Jane", "Doe", 12345);
        Student myStudent2 = new Student("John", "Matthew", 45678);
        Student myStudent3 = new Student("Mister", "Mann", 91011);
        System.out.println("Car1 Make: "+myCar1.make);
        System.out.println("Car1 Year: "+myCar1.year);
        System.out.println("Car2 Make: "+myCar2.make);
        System.out.println("Car2 Year: "+myCar2.year);
        System.out.println("Car3 Make: "+myCar3.make);
        System.out.println("Car3 Year: "+myCar3.year);
        System.out.println("Dog1 Name: "+myDog1.name);
        System.out.println("Dog1 Age: "+myDog1.age);
        System.out.println("Dog2 Name: "+myDog2.name);
        System.out.println("Dog2 Age: "+myDog2.age);
        System.out.println("Dog3 Name: "+myDog3.name);
        System.out.println("Dog3 Age: "+myDog3.age);
        System.out.println("Student1 First Name: "+myStudent1.firstName);
        System.out.println("Student1 Last Name: "+myStudent1.lastName);
        System.out.println("Student1 ID: "+myStudent1.studentId);
        System.out.println("Student2 First Name: "+myStudent2.firstName);
        System.out.println("Student2 Last Name: "+myStudent2.lastName);
        System.out.println("Student2 ID: "+myStudent2.studentId);
        System.out.println("Student3 First Name: "+myStudent3.firstName);
        System.out.println("Student3 Last Name: "+myStudent3.lastName);
        System.out.println("Student3 ID: "+myStudent3.studentId);

    }
}
