// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class h20 {
    public static final h20 d = new g20().a();
    public final boolean a;
    public final boolean b;
    public final boolean c;

    public h20(g20 g20Var) {
        this.a = g20Var.a;
        this.b = g20Var.b;
        this.c = g20Var.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || h20.class != obj.getClass()) {
            return false;
        }
        h20 h20Var = (h20) obj;
        return this.a == h20Var.a && this.b == h20Var.b && this.c == h20Var.c;
    }

    public final int hashCode() {
        return ((this.a ? 1 : 0) << 2) + ((this.b ? 1 : 0) << 1) + (this.c ? 1 : 0);
    }
}
