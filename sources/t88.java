// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t88 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x88 b;

    public /* synthetic */ t88(x88 x88Var, byte b) {
        this.a = b;
        this.b = x88Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        x88 x88Var = this.b;
        switch (b) {
            case 0:
                if (x88Var.j2) {
                    x88Var.j2 = false;
                    x88Var.b2.setLoading(false);
                    x88Var.W0();
                    break;
                }
                break;
            case 1:
                if (!x88Var.h2) {
                    x88Var.h2 = true;
                    x88Var.g2 = false;
                    x88Var.f2 = false;
                    x88Var.dismiss();
                    Runnable runnable = x88Var.q2;
                    if (runnable != null) {
                        runnable.run();
                    }
                }
                if (!x88Var.i2) {
                    x88Var.i2 = true;
                    Runnable runnable2 = x88Var.s2;
                    if (runnable2 != null) {
                        runnable2.run();
                        break;
                    }
                }
                break;
            case 2:
                x88Var.V0();
                break;
            default:
                x88Var.dismiss();
                break;
        }
    }
}
