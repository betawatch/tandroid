// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class ny9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uy9 b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ ny9(uy9 uy9Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = uy9Var;
        this.c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Runnable runnable = this.c;
        uy9 uy9Var = this.b;
        switch (b) {
            case 0:
                if (!uy9Var.h) {
                    runnable.run();
                    break;
                }
                break;
            default:
                if (!uy9Var.h) {
                    uy9Var.h = true;
                    uy9Var.e.C();
                    uy9Var.b.removeCallbacks(uy9Var.n);
                    x84 x84Var = uy9Var.f;
                    if (x84Var != null) {
                        x84Var.g1();
                        uy9Var.f = null;
                    }
                    uy9Var.g = null;
                    uy9Var.a.quitSafely();
                }
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
        }
    }
}
