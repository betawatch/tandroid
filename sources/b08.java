// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b08 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f08 b;

    public /* synthetic */ b08(f08 f08Var, byte b) {
        this.a = b;
        this.b = f08Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        f08 f08Var = this.b;
        switch (b) {
            case 0:
                if (f08Var.g2) {
                    f08Var.g2 = false;
                    f08Var.Y1.setLoading(false);
                    f08Var.V0();
                    break;
                }
                break;
            case 1:
                if (!f08Var.e2) {
                    f08Var.e2 = true;
                    f08Var.d2 = false;
                    f08Var.c2 = false;
                    f08Var.dismiss();
                    Runnable runnable = f08Var.m2;
                    if (runnable != null) {
                        runnable.run();
                    }
                }
                if (!f08Var.f2) {
                    f08Var.f2 = true;
                    yb5 yb5Var = f08Var.o2;
                    if (yb5Var != null) {
                        yb5Var.run();
                        break;
                    }
                }
                break;
            case 2:
                f08Var.U0();
                break;
            default:
                f08Var.dismiss();
                break;
        }
    }
}
