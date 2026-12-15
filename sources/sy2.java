// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
                f68 f68Var = iz2Var.C;
                if (f68Var != null) {
                    f68Var.a();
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
