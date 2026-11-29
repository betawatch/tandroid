// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class du9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ku9 b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ du9(ku9 ku9Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = ku9Var;
        this.c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Runnable runnable = this.c;
        ku9 ku9Var = this.b;
        switch (b) {
            case 0:
                if (!ku9Var.h) {
                    runnable.run();
                    break;
                }
                break;
            default:
                if (!ku9Var.h) {
                    ku9Var.h = true;
                    ku9Var.e.C();
                    ku9Var.b.removeCallbacks(ku9Var.n);
                    v74 v74Var = ku9Var.f;
                    if (v74Var != null) {
                        v74Var.g1();
                        ku9Var.f = null;
                    }
                    ku9Var.g = null;
                    ku9Var.a.quitSafely();
                }
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
        }
    }
}
