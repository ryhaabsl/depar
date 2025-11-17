import java.util.HashSet;
import java.util.Set;

public class DepartementHashSet implements IDepartement<Departement> {

    private Set<Departement> departements;

    public DepartementHashSet() {
        departements = new HashSet<>();
    }

    @Override
    public void ajouterDepartement(Departement d) {
        departements.add(d);
    }

    @Override
    public boolean rechercherDepartement(String nomDepartement) {
        for (Departement d : departements) {
            if (d.getNomDepartement().equalsIgnoreCase(nomDepartement)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean rechercherDepartement(Departement d) {
        return departements.contains(d);
    }

    @Override
    public void supprimerDepartement(Departement d) {
        departements.remove(d);
    }

    @Override
    public void afficherDepartements() {
        for (Departement d : departements) {
            System.out.println(d);
        }
    }

    @Override
    public void trierDepartementsParId() {
        departements.stream()
                .sorted((d1, d2) -> d1.getId() - d2.getId())
                .forEach(System.out::println);
    }

    @Override
    public void trierDepartementsParNomEtNombreEmployes() {
        departements.stream()
                .sorted((d1, d2) -> {
                    int cmp = d1.getNomDepartement()
                            .compareToIgnoreCase(d2.getNomDepartement());
                    if (cmp == 0)
                        return d1.getNombreEmployes() - d2.getNombreEmployes();
                    return cmp;
                })
                .forEach(System.out::println);
    }
}
