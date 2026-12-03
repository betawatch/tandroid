// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class k84 implements yb6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t84 b;

    public /* synthetic */ k84(t84 t84Var, byte b) {
        this.a = b;
        this.b = t84Var;
    }

    @Override // yb6
    public final void invoke(Object obj) {
        byte b = this.a;
        t84 t84Var = this.b;
        gl8 gl8Var = (gl8) obj;
        switch (b) {
            case 2:
                gl8Var.K(t84Var.P);
                break;
            default:
                gl8Var.C(t84Var.R);
                break;
        }
    }
}
