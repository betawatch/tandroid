// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class u17 implements tu2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kq b;
    public final /* synthetic */ ic6 c;
    public final /* synthetic */ hv6 d;

    public /* synthetic */ u17(kq kqVar, ic6 ic6Var, hv6 hv6Var, byte b) {
        this.a = b;
        this.b = kqVar;
        this.c = ic6Var;
        this.d = hv6Var;
    }

    @Override // tu2
    public final void accept(Object obj) {
        byte b = this.a;
        hv6 hv6Var = this.d;
        ic6 ic6Var = this.c;
        kq kqVar = this.b;
        w17 w17Var = (w17) obj;
        switch (b) {
            case 0:
                w17Var.u(kqVar.b, (s17) kqVar.c, ic6Var, hv6Var);
                break;
            default:
                w17Var.s(kqVar.b, (s17) kqVar.c, ic6Var, hv6Var);
                break;
        }
    }
}
