// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ay2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ py2 b;

    public /* synthetic */ ay2(py2 py2Var, byte b) {
        this.a = b;
        this.b = py2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        py2 py2Var = this.b;
        switch (b) {
            case 0:
                py2Var.c0 = null;
                break;
            case 1:
                py2Var.A.g0(null);
                p28 p28Var = py2Var.C;
                if (p28Var != null) {
                    p28Var.a();
                    py2Var.z.removeView(py2Var.C);
                    py2Var.C = null;
                    break;
                }
                break;
            default:
                py2Var.Q.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(420L).setInterpolator(k63.h).start();
                break;
        }
    }
}
