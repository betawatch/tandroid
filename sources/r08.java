// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r08 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v08 b;

    public /* synthetic */ r08(v08 v08Var, byte b) {
        this.a = b;
        this.b = v08Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        v08 v08Var = this.b;
        switch (b) {
            case 0:
                if (v08Var.g2) {
                    v08Var.g2 = false;
                    v08Var.Y1.setLoading(false);
                    v08Var.V0();
                    break;
                }
                break;
            case 1:
                if (!v08Var.e2) {
                    v08Var.e2 = true;
                    v08Var.d2 = false;
                    v08Var.c2 = false;
                    v08Var.dismiss();
                    Runnable runnable = v08Var.m2;
                    if (runnable != null) {
                        runnable.run();
                    }
                }
                if (!v08Var.f2) {
                    v08Var.f2 = true;
                    wc5 wc5Var = v08Var.o2;
                    if (wc5Var != null) {
                        wc5Var.run();
                        break;
                    }
                }
                break;
            case 2:
                v08Var.U0();
                break;
            default:
                v08Var.dismiss();
                break;
        }
    }
}
