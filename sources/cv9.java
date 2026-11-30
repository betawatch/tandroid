// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class cv9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jv9 b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ cv9(jv9 jv9Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = jv9Var;
        this.c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Runnable runnable = this.c;
        jv9 jv9Var = this.b;
        switch (b) {
            case 0:
                if (!jv9Var.h) {
                    runnable.run();
                    break;
                }
                break;
            default:
                if (!jv9Var.h) {
                    jv9Var.h = true;
                    jv9Var.e.C();
                    jv9Var.b.removeCallbacks(jv9Var.n);
                    d74 d74Var = jv9Var.f;
                    if (d74Var != null) {
                        d74Var.g1();
                        jv9Var.f = null;
                    }
                    jv9Var.g = null;
                    jv9Var.a.quitSafely();
                }
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
        }
    }
}
