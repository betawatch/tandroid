// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class oz7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sz7 b;

    public /* synthetic */ oz7(sz7 sz7Var, byte b) {
        this.a = b;
        this.b = sz7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sz7 sz7Var = this.b;
        switch (b) {
            case 0:
                if (sz7Var.g2) {
                    sz7Var.g2 = false;
                    sz7Var.Y1.setLoading(false);
                    sz7Var.V0();
                    break;
                }
                break;
            case 1:
                if (!sz7Var.e2) {
                    sz7Var.e2 = true;
                    sz7Var.d2 = false;
                    sz7Var.c2 = false;
                    sz7Var.dismiss();
                    Runnable runnable = sz7Var.m2;
                    if (runnable != null) {
                        runnable.run();
                    }
                }
                if (!sz7Var.f2) {
                    sz7Var.f2 = true;
                    yb5 yb5Var = sz7Var.o2;
                    if (yb5Var != null) {
                        yb5Var.run();
                        break;
                    }
                }
                break;
            case 2:
                sz7Var.U0();
                break;
            default:
                sz7Var.dismiss();
                break;
        }
    }
}
