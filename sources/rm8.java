// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rm8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tm8 b;

    public /* synthetic */ rm8(tm8 tm8Var, byte b) {
        this.a = b;
        this.b = tm8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tm8 tm8Var = this.b;
        switch (b) {
            case 0:
                tm8Var.d.a(false);
                break;
            default:
                Runnable runnable = tm8Var.I;
                tm8Var.I = null;
                if (runnable != null) {
                    runnable.run();
                }
                Runnable runnable2 = tm8Var.J;
                if (runnable2 != null) {
                    runnable2.run();
                    break;
                }
                break;
        }
    }
}
