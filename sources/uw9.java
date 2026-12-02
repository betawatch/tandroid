// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
                    t84 t84Var = bx9Var.f;
                    if (t84Var != null) {
                        t84Var.g1();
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
