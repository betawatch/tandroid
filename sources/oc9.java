// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class oc9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uc9 b;

    public /* synthetic */ oc9(uc9 uc9Var, byte b) {
        this.a = b;
        this.b = uc9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        uc9 uc9Var = this.b;
        switch (b) {
            case 0:
                uc9Var.h0 = true;
                break;
            case 1:
                uc9Var.x();
                break;
            default:
                if (!uc9Var.n0) {
                    t67 t67Var = uc9Var.M;
                    t67Var.getClass();
                    t67Var.R(uc9Var);
                    break;
                }
                break;
        }
    }
}
