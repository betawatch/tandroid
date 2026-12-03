// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class uw9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bx9 b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ uw9(bx9 bx9Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = bx9Var;
        this.c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Runnable runnable = this.c;
        bx9 bx9Var = this.b;
        switch (b) {
            case 0:
                if (!bx9Var.h) {
                    runnable.run();
                    break;
                }
                break;
            default:
                if (!bx9Var.h) {
                    bx9Var.h = true;
                    bx9Var.e.C();
                    bx9Var.b.removeCallbacks(bx9Var.n);
                    u84 u84Var = bx9Var.f;
                    if (u84Var != null) {
                        u84Var.g1();
                        bx9Var.f = null;
                    }
                    bx9Var.g = null;
                    bx9Var.a.quitSafely();
                }
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
        }
    }
}
