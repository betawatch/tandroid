// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class lc4 implements yj6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vc4 b;

    public /* synthetic */ lc4(vc4 vc4Var, byte b) {
        this.a = b;
        this.b = vc4Var;
    }

    @Override // yj6
    public final void invoke(Object obj) {
        byte b = this.a;
        vc4 vc4Var = this.b;
        pv8 pv8Var = (pv8) obj;
        switch (b) {
            case 2:
                pv8Var.L(vc4Var.P);
                break;
            default:
                pv8Var.D(vc4Var.R);
                break;
        }
    }
}
