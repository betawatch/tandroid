// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class pz9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wz9 b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ pz9(wz9 wz9Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = wz9Var;
        this.c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Runnable runnable = this.c;
        wz9 wz9Var = this.b;
        switch (b) {
            case 0:
                if (!wz9Var.h) {
                    runnable.run();
                    break;
                }
                break;
            default:
                if (!wz9Var.h) {
                    wz9Var.h = true;
                    wz9Var.e.C();
                    wz9Var.b.removeCallbacks(wz9Var.n);
                    ea4 ea4Var = wz9Var.f;
                    if (ea4Var != null) {
                        ea4Var.h1();
                        wz9Var.f = null;
                    }
                    wz9Var.g = null;
                    wz9Var.a.quitSafely();
                }
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
        }
    }
}
