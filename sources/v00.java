// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class v00 {
    public static final v00 d = new u00().a();
    public final boolean a;
    public final boolean b;
    public final boolean c;

    public v00(u00 u00Var) {
        this.a = u00Var.a;
        this.b = u00Var.b;
        this.c = u00Var.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || v00.class != obj.getClass()) {
            return false;
        }
        v00 v00Var = (v00) obj;
        return this.a == v00Var.a && this.b == v00Var.b && this.c == v00Var.c;
    }

    public final int hashCode() {
        return ((this.a ? 1 : 0) << 2) + ((this.b ? 1 : 0) << 1) + (this.c ? 1 : 0);
    }
}
