// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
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
