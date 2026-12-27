// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r03 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g13 b;

    public /* synthetic */ r03(g13 g13Var, byte b) {
        this.a = b;
        this.b = g13Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        g13 g13Var = this.b;
        switch (b) {
            case 0:
                g13Var.c0 = null;
                break;
            case 1:
                g13Var.A.f0(null);
                fd8 fd8Var = g13Var.C;
                if (fd8Var != null) {
                    fd8Var.a();
                    g13Var.z.removeView(g13Var.C);
                    g13Var.C = null;
                    break;
                }
                break;
            default:
                g13Var.Q.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(420L).setInterpolator(c93.h).start();
                break;
        }
    }
}
