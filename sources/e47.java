// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class e47 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u47 b;

    public /* synthetic */ e47(u47 u47Var, byte b) {
        this.a = b;
        this.b = u47Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        u47 u47Var = this.b;
        switch (b) {
            case 0:
                u47Var.m0(new e47(u47Var, (byte) 1));
                break;
            default:
                u47Var.p0();
                break;
        }
    }
}
