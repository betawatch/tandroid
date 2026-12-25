// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class ti6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ aj6 b;

    public /* synthetic */ ti6(aj6 aj6Var, byte b) {
        this.a = b;
        this.b = aj6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        aj6 aj6Var = this.b;
        switch (b) {
            case 0:
                k31.u(aj6Var.getParentActivity(), uo6.M0(2131745718, null));
                break;
            case 1:
                aj6Var.r.d.requestFocus();
                cn.I3(aj6Var.r.d);
                break;
            default:
                aj6Var.r.d.clearFocus();
                cn.x1(aj6Var.r.d);
                break;
        }
    }
}
