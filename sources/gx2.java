// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
                z18 z18Var = vx2Var.C;
                if (z18Var != null) {
                    z18Var.a();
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
