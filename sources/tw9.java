// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class tw9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ax9 b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ tw9(ax9 ax9Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = ax9Var;
        this.c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Runnable runnable = this.c;
        ax9 ax9Var = this.b;
        switch (b) {
            case 0:
                if (!ax9Var.h) {
                    runnable.run();
                    break;
                }
                break;
            default:
                if (!ax9Var.h) {
                    ax9Var.h = true;
                    ax9Var.e.C();
                    ax9Var.b.removeCallbacks(ax9Var.n);
                    t84 t84Var = ax9Var.f;
                    if (t84Var != null) {
                        t84Var.g1();
                        ax9Var.f = null;
                    }
                    ax9Var.g = null;
                    ax9Var.a.quitSafely();
                }
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
        }
    }
}
