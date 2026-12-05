// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class f47 implements kv2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xp b;
    public final /* synthetic */ ue6 c;
    public final /* synthetic */ rx6 d;

    public /* synthetic */ f47(xp xpVar, ue6 ue6Var, rx6 rx6Var, byte b) {
        this.a = b;
        this.b = xpVar;
        this.c = ue6Var;
        this.d = rx6Var;
    }

    @Override // kv2
    public final void accept(Object obj) {
        byte b = this.a;
        rx6 rx6Var = this.d;
        ue6 ue6Var = this.c;
        xp xpVar = this.b;
        h47 h47Var = (h47) obj;
        switch (b) {
            case 0:
                h47Var.u(xpVar.b, (d47) xpVar.c, ue6Var, rx6Var);
                break;
            default:
                h47Var.s(xpVar.b, (d47) xpVar.c, ue6Var, rx6Var);
                break;
        }
    }
}
