// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sy2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iz2 b;

    public /* synthetic */ sy2(iz2 iz2Var, byte b) {
        this.a = b;
        this.b = iz2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        iz2 iz2Var = this.b;
        switch (b) {
            case 0:
                iz2Var.c0 = null;
                break;
            case 1:
                iz2Var.A.g0(null);
                b68 b68Var = iz2Var.C;
                if (b68Var != null) {
                    b68Var.a();
                    iz2Var.z.removeView(iz2Var.C);
                    iz2Var.C = null;
                    break;
                }
                break;
            default:
                iz2Var.Q.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(420L).setInterpolator(f73.h).start();
                break;
        }
    }
}
