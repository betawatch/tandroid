// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class t16 implements Comparable {
    public static final t16 b = new t16();
    public final int a = 131594;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        t16 t16Var = (t16) obj;
        t16Var.getClass();
        return this.a - t16Var.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        t16 t16Var = obj instanceof t16 ? (t16) obj : null;
        return t16Var != null && this.a == t16Var.a;
    }

    public final int hashCode() {
        return this.a;
    }

    public final String toString() {
        return "2.2.10";
    }
}
