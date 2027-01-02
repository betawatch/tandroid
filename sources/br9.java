// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class br9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ir9 b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ br9(ir9 ir9Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = ir9Var;
        this.c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Runnable runnable = this.c;
        ir9 ir9Var = this.b;
        switch (b) {
            case 0:
                if (!ir9Var.h) {
                    runnable.run();
                    break;
                }
                break;
            default:
                if (!ir9Var.h) {
                    ir9Var.h = true;
                    ir9Var.e.C();
                    ir9Var.b.removeCallbacks(ir9Var.n);
                    m64 m64Var = ir9Var.f;
                    if (m64Var != null) {
                        m64Var.h1();
                        ir9Var.f = null;
                    }
                    ir9Var.g = null;
                    ir9Var.a.quitSafely();
                }
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
        }
    }
}
