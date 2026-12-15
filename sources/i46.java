// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class i46 implements Comparable {
    public static final i46 b = new i46();
    public final int a = 131594;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        i46 i46Var = (i46) obj;
        i46Var.getClass();
        return this.a - i46Var.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        i46 i46Var = obj instanceof i46 ? (i46) obj : null;
        return i46Var != null && this.a == i46Var.a;
    }

    public final int hashCode() {
        return this.a;
    }

    public final String toString() {
        return "2.2.10";
    }
}
