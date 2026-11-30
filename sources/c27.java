// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class c27 implements xt2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kp b;
    public final /* synthetic */ rc6 c;
    public final /* synthetic */ pv6 d;

    public /* synthetic */ c27(kp kpVar, rc6 rc6Var, pv6 pv6Var, byte b) {
        this.a = b;
        this.b = kpVar;
        this.c = rc6Var;
        this.d = pv6Var;
    }

    @Override // xt2
    public final void accept(Object obj) {
        byte b = this.a;
        pv6 pv6Var = this.d;
        rc6 rc6Var = this.c;
        kp kpVar = this.b;
        e27 e27Var = (e27) obj;
        switch (b) {
            case 0:
                e27Var.u(kpVar.b, (a27) kpVar.c, rc6Var, pv6Var);
                break;
            default:
                e27Var.s(kpVar.b, (a27) kpVar.c, rc6Var, pv6Var);
                break;
        }
    }
}
