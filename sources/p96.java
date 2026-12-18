// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class p96 implements Comparable {
    public static final p96 b = new p96();
    public final int a = 131594;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        p96 p96Var = (p96) obj;
        p96Var.getClass();
        return this.a - p96Var.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        p96 p96Var = obj instanceof p96 ? (p96) obj : null;
        return p96Var != null && this.a == p96Var.a;
    }

    public final int hashCode() {
        return this.a;
    }

    public final String toString() {
        return "2.2.10";
    }
}
