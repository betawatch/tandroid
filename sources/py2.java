// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class py2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fz2 b;

    public /* synthetic */ py2(fz2 fz2Var, byte b) {
        this.a = b;
        this.b = fz2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fz2 fz2Var = this.b;
        switch (b) {
            case 0:
                fz2Var.c0 = null;
                break;
            case 1:
                fz2Var.A.e0(null);
                y78 y78Var = fz2Var.C;
                if (y78Var != null) {
                    y78Var.a();
                    fz2Var.z.removeView(fz2Var.C);
                    fz2Var.C = null;
                    break;
                }
                break;
            default:
                fz2Var.Q.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(420L).setInterpolator(a73.h).start();
                break;
        }
    }
}
