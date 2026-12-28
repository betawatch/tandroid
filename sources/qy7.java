// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class qy7 implements d46 {
    public final d46 a;
    public final vga b;

    public qy7(d46 d46Var) {
        d46Var.getClass();
        this.a = d46Var;
        this.b = new vga(d46Var.d());
    }

    @Override // d46
    public final void b(d50 d50Var, Object obj) {
        if (obj != null) {
            d50Var.j(this.a, obj);
        } else {
            d50Var.g();
        }
    }

    @Override // d46
    public final Object c(iii iiiVar) {
        if (iiiVar.i()) {
            return iiiVar.l(this.a);
        }
        return null;
    }

    @Override // d46
    public final uga d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && qy7.class == obj.getClass() && uy5.a(this.a, ((qy7) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
