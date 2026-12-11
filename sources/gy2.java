// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class gy2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vy2 b;

    public /* synthetic */ gy2(vy2 vy2Var, byte b) {
        this.a = b;
        this.b = vy2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vy2 vy2Var = this.b;
        switch (b) {
            case 0:
                vy2Var.c0 = null;
                break;
            case 1:
                vy2Var.A.g0(null);
                a58 a58Var = vy2Var.C;
                if (a58Var != null) {
                    a58Var.a();
                    vy2Var.z.removeView(vy2Var.C);
                    vy2Var.C = null;
                    break;
                }
                break;
            default:
                vy2Var.Q.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(420L).setInterpolator(r63.h).start();
                break;
        }
    }
}
