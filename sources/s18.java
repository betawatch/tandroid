// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class s18 implements dc1 {
    public final zt4 a;
    public final /* synthetic */ t18 b;

    public s18(t18 t18Var, zt4 zt4Var) {
        this.b = t18Var;
        this.a = zt4Var;
    }

    @Override // dc1
    public final void cancel() {
        t18 t18Var = this.b;
        kt ktVar = t18Var.b;
        zt4 zt4Var = this.a;
        ktVar.remove(zt4Var);
        if (ry5.a(t18Var.c, zt4Var)) {
            zt4Var.a();
            t18Var.c = null;
        }
        zt4Var.b.remove(this);
        yv4 yv4Var = zt4Var.c;
        if (yv4Var != null) {
            yv4Var.invoke();
        }
        zt4Var.c = null;
    }
}
