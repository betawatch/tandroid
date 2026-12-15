// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class b08 implements u96, gc1 {
    public final p96 a;
    public final zt4 b;
    public c08 c;
    public final /* synthetic */ d08 d;

    public b08(d08 d08Var, p96 p96Var, zt4 zt4Var) {
        zt4Var.getClass();
        this.d = d08Var;
        this.a = p96Var;
        this.b = zt4Var;
        p96Var.a(this);
    }

    @Override // u96
    public final void b(x96 x96Var, n96 n96Var) {
        if (n96Var == n96.ON_START) {
            d08 d08Var = this.d;
            kt ktVar = d08Var.b;
            zt4 zt4Var = this.b;
            ktVar.addLast(zt4Var);
            c08 c08Var = new c08(d08Var, zt4Var);
            zt4Var.b.add(c08Var);
            d08Var.c();
            zt4Var.c = new z23(0, d08Var, d08.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, (byte) 4);
            this.c = c08Var;
            return;
        }
        if (n96Var != n96.ON_STOP) {
            if (n96Var == n96.ON_DESTROY) {
                cancel();
            }
        } else {
            c08 c08Var2 = this.c;
            if (c08Var2 != null) {
                c08Var2.cancel();
            }
        }
    }

    @Override // gc1
    public final void cancel() {
        this.a.b(this);
        this.b.b.remove(this);
        c08 c08Var = this.c;
        if (c08Var != null) {
            c08Var.cancel();
        }
        this.c = null;
    }
}
