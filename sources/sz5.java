// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class sz5 implements Comparable {
    public static final sz5 b = new sz5();
    public final int a = 131594;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        sz5 sz5Var = (sz5) obj;
        sz5Var.getClass();
        return this.a - sz5Var.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        sz5 sz5Var = obj instanceof sz5 ? (sz5) obj : null;
        return sz5Var != null && this.a == sz5Var.a;
    }

    public final int hashCode() {
        return this.a;
    }

    public final String toString() {
        return "2.2.10";
    }
}
