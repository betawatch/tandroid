// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class b78 implements ag6, pd1 {
    public final vf6 a;
    public final sy4 b;
    public c78 c;
    public final /* synthetic */ d78 d;

    public b78(d78 d78Var, vf6 vf6Var, sy4 sy4Var) {
        sy4Var.getClass();
        this.d = d78Var;
        this.a = vf6Var;
        this.b = sy4Var;
        vf6Var.a(this);
    }

    @Override // ag6
    public final void b(dg6 dg6Var, tf6 tf6Var) {
        if (tf6Var == tf6.ON_START) {
            d78 d78Var = this.d;
            ju juVar = d78Var.b;
            sy4 sy4Var = this.b;
            juVar.addLast(sy4Var);
            c78 c78Var = new c78(d78Var, sy4Var);
            sy4Var.b.add(c78Var);
            d78Var.c();
            sy4Var.c = new y43(0, d78Var, d78.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, (byte) 4);
            this.c = c78Var;
            return;
        }
        if (tf6Var != tf6.ON_STOP) {
            if (tf6Var == tf6.ON_DESTROY) {
                cancel();
            }
        } else {
            c78 c78Var2 = this.c;
            if (c78Var2 != null) {
                c78Var2.cancel();
            }
        }
    }

    @Override // pd1
    public final void cancel() {
        this.a.b(this);
        this.b.b.remove(this);
        c78 c78Var = this.c;
        if (c78Var != null) {
            c78Var.cancel();
        }
        this.c = null;
    }
}
