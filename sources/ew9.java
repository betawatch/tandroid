// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class ew9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lw9 b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ ew9(lw9 lw9Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = lw9Var;
        this.c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Runnable runnable = this.c;
        lw9 lw9Var = this.b;
        switch (b) {
            case 0:
                if (!lw9Var.h) {
                    runnable.run();
                    break;
                }
                break;
            default:
                if (!lw9Var.h) {
                    lw9Var.h = true;
                    lw9Var.e.C();
                    lw9Var.b.removeCallbacks(lw9Var.n);
                    z74 z74Var = lw9Var.f;
                    if (z74Var != null) {
                        z74Var.g1();
                        lw9Var.f = null;
                    }
                    lw9Var.g = null;
                    lw9Var.a.quitSafely();
                }
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
        }
    }
}
