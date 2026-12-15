// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ql7 b;

    public /* synthetic */ pf(ql7 ql7Var, byte b) {
        this.a = b;
        this.b = ql7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ql7 ql7Var = this.b;
        switch (b) {
            case 0:
                ql7Var.n(false);
                break;
            case 1:
                ql7Var.n(false);
                break;
            default:
                ql7Var.n(true);
                break;
        }
    }
}
