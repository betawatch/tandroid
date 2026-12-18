// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class c20 {
    public static final c20 d = new b20().a();
    public final boolean a;
    public final boolean b;
    public final boolean c;

    public c20(b20 b20Var) {
        this.a = b20Var.a;
        this.b = b20Var.b;
        this.c = b20Var.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c20.class != obj.getClass()) {
            return false;
        }
        c20 c20Var = (c20) obj;
        return this.a == c20Var.a && this.b == c20Var.b && this.c == c20Var.c;
    }

    public final int hashCode() {
        return ((this.a ? 1 : 0) << 2) + ((this.b ? 1 : 0) << 1) + (this.c ? 1 : 0);
    }
}
