import models.Person;
import controllers.PersonController;

public class App {
    public static void main(String[] args) throws Exception {
        Person[] personas = {
            new Person("Juan", 20, new int[] {10, 15, 20}),
            new Person("Maria", 18, new int[] {15 ,15, 20}),
            new Person("Pedro", 25, new int[]{20, 15, 20}),
            new Person("Ana", 22, new int[]{20, 20, 20}),
            new Person("Jorge", 15, new int[]{10, 10, 20}),
        };

        PersonController controller = new PersonController();
        for (Person person : personas) {
            System.out.println(person);
        }

        System.out.println("\nOrden por edad");
        controller.sortPeopleByAge(personas);
        for (Person person : personas) {
            System.out.println(person);
        }
        System.out.println("\nOrden por nombre");
        controller.sortPeopleByName(personas);
        for (Person person : personas) {
            System.out.println(person);
        }

        System.out.println("\nOrden por promedio");
        controller.sortPeopleByAverage(personas);
        for (Person person : personas) {
            System.out.println(person);
        }
    }
}