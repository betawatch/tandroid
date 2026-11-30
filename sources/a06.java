// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class a06 implements Comparable {
    public static final a06 b = new a06();
    public final int a = 131594;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        a06 a06Var = (a06) obj;
        a06Var.getClass();
        return this.a - a06Var.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        a06 a06Var = obj instanceof a06 ? (a06) obj : null;
        return a06Var != null && this.a == a06Var.a;
    }

    public final int hashCode() {
        return this.a;
    }

    public final String toString() {
        return "2.2.10";
    }
}
