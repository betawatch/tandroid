// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class cy9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jy9 b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ cy9(jy9 jy9Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = jy9Var;
        this.c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Runnable runnable = this.c;
        jy9 jy9Var = this.b;
        switch (b) {
            case 0:
                if (!jy9Var.h) {
                    runnable.run();
                    break;
                }
                break;
            default:
                if (!jy9Var.h) {
                    jy9Var.h = true;
                    jy9Var.e.C();
                    jy9Var.b.removeCallbacks(jy9Var.n);
                    t84 t84Var = jy9Var.f;
                    if (t84Var != null) {
                        t84Var.g1();
                        jy9Var.f = null;
                    }
                    jy9Var.g = null;
                    jy9Var.a.quitSafely();
                }
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
        }
    }
}
