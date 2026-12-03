// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class i10 {
    public static final i10 d = new h10().a();
    public final boolean a;
    public final boolean b;
    public final boolean c;

    public i10(h10 h10Var) {
        this.a = h10Var.a;
        this.b = h10Var.b;
        this.c = h10Var.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || i10.class != obj.getClass()) {
            return false;
        }
        i10 i10Var = (i10) obj;
        return this.a == i10Var.a && this.b == i10Var.b && this.c == i10Var.c;
    }

    public final int hashCode() {
        return ((this.a ? 1 : 0) << 2) + ((this.b ? 1 : 0) << 1) + (this.c ? 1 : 0);
    }
}
