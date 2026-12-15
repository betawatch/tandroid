// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class g46 implements Comparable {
    public static final g46 b = new g46();
    public final int a = 131594;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        g46 g46Var = (g46) obj;
        g46Var.getClass();
        return this.a - g46Var.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        g46 g46Var = obj instanceof g46 ? (g46) obj : null;
        return g46Var != null && this.a == g46Var.a;
    }

    public final int hashCode() {
        return this.a;
    }

    public final String toString() {
        return "2.2.10";
    }
}
