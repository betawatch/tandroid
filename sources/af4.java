// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class af4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ff4 b;

    public /* synthetic */ af4(ff4 ff4Var, byte b) {
        this.a = b;
        this.b = ff4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ff4 ff4Var = this.b;
        switch (b) {
            case 0:
                Runnable runnable = ff4Var.l;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            default:
                Runnable runnable2 = ff4Var.l;
                if (runnable2 != null) {
                    runnable2.run();
                    break;
                }
                break;
        }
    }
}
