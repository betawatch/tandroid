// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class c67 implements ew2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kq b;
    public final /* synthetic */ ch6 c;
    public final /* synthetic */ pz6 d;

    public /* synthetic */ c67(kq kqVar, ch6 ch6Var, pz6 pz6Var, byte b) {
        this.a = b;
        this.b = kqVar;
        this.c = ch6Var;
        this.d = pz6Var;
    }

    @Override // ew2
    public final void accept(Object obj) {
        byte b = this.a;
        pz6 pz6Var = this.d;
        ch6 ch6Var = this.c;
        kq kqVar = this.b;
        e67 e67Var = (e67) obj;
        switch (b) {
            case 0:
                e67Var.u(kqVar.b, (a67) kqVar.c, ch6Var, pz6Var);
                break;
            default:
                e67Var.s(kqVar.b, (a67) kqVar.c, ch6Var, pz6Var);
                break;
        }
    }
}
