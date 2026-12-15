// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class iv7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rv7 b;

    public /* synthetic */ iv7(rv7 rv7Var, byte b) {
        this.a = b;
        this.b = rv7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rv7 rv7Var = this.b;
        switch (b) {
            case 0:
            case 2:
                rv7Var.c();
                break;
            case 1:
                rv7Var.getClass();
                rv7Var.i = new iv7(rv7Var, (byte) 2);
                break;
            default:
                rv7Var.o();
                break;
        }
    }
}
