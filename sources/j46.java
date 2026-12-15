// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class j46 implements Comparable {
    public static final j46 b = new j46();
    public final int a = 131594;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        j46 j46Var = (j46) obj;
        j46Var.getClass();
        return this.a - j46Var.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        j46 j46Var = obj instanceof j46 ? (j46) obj : null;
        return j46Var != null && this.a == j46Var.a;
    }

    public final int hashCode() {
        return this.a;
    }

    public final String toString() {
        return "2.2.10";
    }
}
