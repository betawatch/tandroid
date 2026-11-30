// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class b17 implements xt2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kp b;
    public final /* synthetic */ nb6 c;
    public final /* synthetic */ nu6 d;

    public /* synthetic */ b17(kp kpVar, nb6 nb6Var, nu6 nu6Var, byte b) {
        this.a = b;
        this.b = kpVar;
        this.c = nb6Var;
        this.d = nu6Var;
    }

    @Override // xt2
    public final void accept(Object obj) {
        byte b = this.a;
        nu6 nu6Var = this.d;
        nb6 nb6Var = this.c;
        kp kpVar = this.b;
        d17 d17Var = (d17) obj;
        switch (b) {
            case 0:
                d17Var.u(kpVar.b, (z07) kpVar.c, nb6Var, nu6Var);
                break;
            default:
                d17Var.s(kpVar.b, (z07) kpVar.c, nb6Var, nu6Var);
                break;
        }
    }
}
