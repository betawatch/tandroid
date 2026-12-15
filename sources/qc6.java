// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qc6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uc6 b;

    public /* synthetic */ qc6(uc6 uc6Var, byte b) {
        this.a = b;
        this.b = uc6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        uc6 uc6Var = this.b;
        switch (b) {
            case 0:
                uc6Var.b();
                break;
            case 1:
                uc6Var.v(new i1d(), false);
                break;
            default:
                uc6Var.c();
                break;
        }
    }
}
