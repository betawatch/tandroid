// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n96 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u96 b;

    public /* synthetic */ n96(u96 u96Var, byte b) {
        this.a = b;
        this.b = u96Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        u96 u96Var = this.b;
        switch (b) {
            case 0:
                l11.u(u96Var.getParentActivity(), qf6.M0(2131745868, null));
                break;
            case 1:
                u96Var.r.d.requestFocus();
                pl.G3(u96Var.r.d);
                break;
            default:
                u96Var.r.d.clearFocus();
                pl.v1(u96Var.r.d);
                break;
        }
    }
}
