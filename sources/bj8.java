// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bj8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dj8 b;

    public /* synthetic */ bj8(dj8 dj8Var, byte b) {
        this.a = b;
        this.b = dj8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dj8 dj8Var = this.b;
        switch (b) {
            case 0:
                dj8Var.d.a(false);
                break;
            default:
                Runnable runnable = dj8Var.I;
                dj8Var.I = null;
                if (runnable != null) {
                    runnable.run();
                }
                Runnable runnable2 = dj8Var.J;
                if (runnable2 != null) {
                    runnable2.run();
                    break;
                }
                break;
        }
    }
}
