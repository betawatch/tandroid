// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class pa6 implements Comparable {
    public static final pa6 b = new pa6();
    public final int a = 131594;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        pa6 pa6Var = (pa6) obj;
        pa6Var.getClass();
        return this.a - pa6Var.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        pa6 pa6Var = obj instanceof pa6 ? (pa6) obj : null;
        return pa6Var != null && this.a == pa6Var.a;
    }

    public final int hashCode() {
        return this.a;
    }

    public final String toString() {
        return "2.2.10";
    }
}
