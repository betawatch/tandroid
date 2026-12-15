// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ex4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fx4 b;

    public /* synthetic */ ex4(fx4 fx4Var, byte b) {
        this.a = b;
        this.b = fx4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fx4 fx4Var = this.b;
        switch (b) {
            case 0:
                if (fx4Var.d.K == fx4Var) {
                    fx4Var.d.a0 = false;
                    fx4Var.d.b0 = null;
                    fx4Var.d.h();
                    break;
                }
                break;
            default:
                if (fx4Var.d.K == fx4Var && !fx4Var.b) {
                    fx4Var.d.a0 = true;
                    Runnable runnable = fx4Var.d.b0;
                    fx4Var.d.b0 = null;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
        }
    }
}
