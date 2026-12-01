// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gx2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vx2 b;

    public /* synthetic */ gx2(vx2 vx2Var, byte b) {
        this.a = b;
        this.b = vx2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vx2 vx2Var = this.b;
        switch (b) {
            case 0:
                vx2Var.c0 = null;
                break;
            case 1:
                vx2Var.A.g0(null);
                y18 y18Var = vx2Var.C;
                if (y18Var != null) {
                    y18Var.a();
                    vx2Var.z.removeView(vx2Var.C);
                    vx2Var.C = null;
                    break;
                }
                break;
            default:
                vx2Var.Q.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(420L).setInterpolator(q53.h).start();
                break;
        }
    }
}
