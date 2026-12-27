// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s03 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h13 b;

    public /* synthetic */ s03(h13 h13Var, byte b) {
        this.a = b;
        this.b = h13Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        h13 h13Var = this.b;
        switch (b) {
            case 0:
                h13Var.c0 = null;
                break;
            case 1:
                h13Var.A.f0(null);
                fe8 fe8Var = h13Var.C;
                if (fe8Var != null) {
                    fe8Var.a();
                    h13Var.z.removeView(h13Var.C);
                    h13Var.C = null;
                    break;
                }
                break;
            default:
                h13Var.Q.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(420L).setInterpolator(d93.h).start();
                break;
        }
    }
}
