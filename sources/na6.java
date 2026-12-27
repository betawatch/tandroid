// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class na6 implements Comparable {
    public static final na6 b = new na6();
    public final int a = 131594;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        na6 na6Var = (na6) obj;
        na6Var.getClass();
        return this.a - na6Var.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        na6 na6Var = obj instanceof na6 ? (na6) obj : null;
        return na6Var != null && this.a == na6Var.a;
    }

    public final int hashCode() {
        return this.a;
    }

    public final String toString() {
        return "2.2.10";
    }
}
