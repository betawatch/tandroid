// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v29 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f39 b;

    public /* synthetic */ v29(f39 f39Var, byte b) {
        this.a = b;
        this.b = f39Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        f39 f39Var = this.b;
        switch (b) {
            case 0:
                f39Var.c();
                break;
            case 1:
                f39Var.d();
                break;
            case 2:
                f39Var.g(false);
                break;
            default:
                f39Var.e();
                break;
        }
    }
}
