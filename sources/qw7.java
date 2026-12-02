// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qw7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uw7 b;

    public /* synthetic */ qw7(uw7 uw7Var, byte b) {
        this.a = b;
        this.b = uw7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        uw7 uw7Var = this.b;
        switch (b) {
            case 0:
                if (uw7Var.g2) {
                    uw7Var.g2 = false;
                    uw7Var.Y1.setLoading(false);
                    uw7Var.V0();
                    break;
                }
                break;
            case 1:
                if (!uw7Var.e2) {
                    uw7Var.e2 = true;
                    uw7Var.d2 = false;
                    uw7Var.c2 = false;
                    uw7Var.dismiss();
                    Runnable runnable = uw7Var.m2;
                    if (runnable != null) {
                        runnable.run();
                    }
                }
                if (!uw7Var.f2) {
                    uw7Var.f2 = true;
                    j95 j95Var = uw7Var.o2;
                    if (j95Var != null) {
                        j95Var.run();
                        break;
                    }
                }
                break;
            case 2:
                uw7Var.U0();
                break;
            default:
                uw7Var.dismiss();
                break;
        }
    }
}
