// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final /* synthetic */ class v37 implements lv2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xp b;
    public final /* synthetic */ ke6 c;
    public final /* synthetic */ hx6 d;

    public /* synthetic */ v37(xp xpVar, ke6 ke6Var, hx6 hx6Var, byte b) {
        this.a = b;
        this.b = xpVar;
        this.c = ke6Var;
        this.d = hx6Var;
    }

    @Override // lv2
    public final void accept(Object obj) {
        byte b = this.a;
        hx6 hx6Var = this.d;
        ke6 ke6Var = this.c;
        xp xpVar = this.b;
        x37 x37Var = (x37) obj;
        switch (b) {
            case 0:
                x37Var.u(xpVar.b, (t37) xpVar.c, ke6Var, hx6Var);
                break;
            default:
                x37Var.s(xpVar.b, (t37) xpVar.c, ke6Var, hx6Var);
                break;
        }
    }
}
