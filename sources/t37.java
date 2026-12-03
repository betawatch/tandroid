// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class t37 implements kv2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wp b;
    public final /* synthetic */ ie6 c;
    public final /* synthetic */ fx6 d;

    public /* synthetic */ t37(wp wpVar, ie6 ie6Var, fx6 fx6Var, byte b) {
        this.a = b;
        this.b = wpVar;
        this.c = ie6Var;
        this.d = fx6Var;
    }

    @Override // kv2
    public final void accept(Object obj) {
        byte b = this.a;
        fx6 fx6Var = this.d;
        ie6 ie6Var = this.c;
        wp wpVar = this.b;
        v37 v37Var = (v37) obj;
        switch (b) {
            case 0:
                v37Var.u(wpVar.b, (r37) wpVar.c, ie6Var, fx6Var);
                break;
            default:
                v37Var.s(wpVar.b, (r37) wpVar.c, ie6Var, fx6Var);
                break;
        }
    }
}
