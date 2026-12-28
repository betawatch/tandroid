// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iy4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jy4 b;

    public /* synthetic */ iy4(jy4 jy4Var, byte b) {
        this.a = b;
        this.b = jy4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jy4 jy4Var = this.b;
        switch (b) {
            case 0:
                if (jy4Var.d.N == jy4Var) {
                    jy4Var.d.d0 = false;
                    jy4Var.d.e0 = null;
                    jy4Var.d.h();
                    break;
                }
                break;
            default:
                if (jy4Var.d.N == jy4Var && !jy4Var.b) {
                    jy4Var.d.d0 = true;
                    Runnable runnable = jy4Var.d.e0;
                    jy4Var.d.e0 = null;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
        }
    }
}
