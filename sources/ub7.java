// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class ub7 implements kx2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lq b;
    public final /* synthetic */ im6 c;
    public final /* synthetic */ k57 d;

    public /* synthetic */ ub7(lq lqVar, im6 im6Var, k57 k57Var, byte b) {
        this.a = b;
        this.b = lqVar;
        this.c = im6Var;
        this.d = k57Var;
    }

    @Override // kx2
    public final void accept(Object obj) {
        byte b = this.a;
        k57 k57Var = this.d;
        im6 im6Var = this.c;
        lq lqVar = this.b;
        wb7 wb7Var = (wb7) obj;
        switch (b) {
            case 0:
                wb7Var.v(lqVar.b, (sb7) lqVar.c, im6Var, k57Var);
                break;
            default:
                wb7Var.t(lqVar.b, (sb7) lqVar.c, im6Var, k57Var);
                break;
        }
    }
}
