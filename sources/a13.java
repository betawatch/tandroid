// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a13 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p13 b;

    public /* synthetic */ a13(p13 p13Var, byte b) {
        this.a = b;
        this.b = p13Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        p13 p13Var = this.b;
        switch (b) {
            case 0:
                p13Var.c0 = null;
                break;
            case 1:
                p13Var.A.f0(null);
                ke8 ke8Var = p13Var.C;
                if (ke8Var != null) {
                    ke8Var.a();
                    p13Var.z.removeView(p13Var.C);
                    p13Var.C = null;
                    break;
                }
                break;
            default:
                p13Var.Q.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(420L).setInterpolator(m93.h).start();
                break;
        }
    }
}
