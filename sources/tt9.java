// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class tt9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ au9 b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ tt9(au9 au9Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = au9Var;
        this.c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Runnable runnable = this.c;
        au9 au9Var = this.b;
        switch (b) {
            case 0:
                if (!au9Var.h) {
                    runnable.run();
                    break;
                }
                break;
            default:
                if (!au9Var.h) {
                    au9Var.h = true;
                    au9Var.e.C();
                    au9Var.b.removeCallbacks(au9Var.n);
                    b74 b74Var = au9Var.f;
                    if (b74Var != null) {
                        b74Var.g1();
                        au9Var.f = null;
                    }
                    au9Var.g = null;
                    au9Var.a.quitSafely();
                }
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
        }
    }
}
