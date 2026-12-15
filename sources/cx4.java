// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cx4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dx4 b;

    public /* synthetic */ cx4(dx4 dx4Var, byte b) {
        this.a = b;
        this.b = dx4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dx4 dx4Var = this.b;
        switch (b) {
            case 0:
                if (dx4Var.d.K == dx4Var) {
                    dx4Var.d.a0 = false;
                    dx4Var.d.b0 = null;
                    dx4Var.d.h();
                    break;
                }
                break;
            default:
                if (dx4Var.d.K == dx4Var && !dx4Var.b) {
                    dx4Var.d.a0 = true;
                    Runnable runnable = dx4Var.d.b0;
                    dx4Var.d.b0 = null;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
        }
    }
}
