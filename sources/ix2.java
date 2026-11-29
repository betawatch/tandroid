// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ix2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xx2 b;

    public /* synthetic */ ix2(xx2 xx2Var, byte b) {
        this.a = b;
        this.b = xx2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xx2 xx2Var = this.b;
        switch (b) {
            case 0:
                xx2Var.c0 = null;
                break;
            case 1:
                xx2Var.A.g0(null);
                zz7 zz7Var = xx2Var.C;
                if (zz7Var != null) {
                    zz7Var.a();
                    xx2Var.z.removeView(xx2Var.C);
                    xx2Var.C = null;
                    break;
                }
                break;
            default:
                xx2Var.Q.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(420L).setInterpolator(r53.h).start();
                break;
        }
    }
}
