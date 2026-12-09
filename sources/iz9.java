// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class iz9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pz9 b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ iz9(pz9 pz9Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = pz9Var;
        this.c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Runnable runnable = this.c;
        pz9 pz9Var = this.b;
        switch (b) {
            case 0:
                if (!pz9Var.h) {
                    runnable.run();
                    break;
                }
                break;
            default:
                if (!pz9Var.h) {
                    pz9Var.h = true;
                    pz9Var.e.C();
                    pz9Var.b.removeCallbacks(pz9Var.n);
                    b94 b94Var = pz9Var.f;
                    if (b94Var != null) {
                        b94Var.g1();
                        pz9Var.f = null;
                    }
                    pz9Var.g = null;
                    pz9Var.a.quitSafely();
                }
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
        }
    }
}
