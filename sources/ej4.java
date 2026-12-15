// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ej4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gj4 b;

    public /* synthetic */ ej4(gj4 gj4Var, byte b) {
        this.a = b;
        this.b = gj4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gj4 gj4Var = this.b;
        switch (b) {
            case 0:
                gj4Var.d();
                break;
            case 1:
                gj4Var.a();
                break;
            default:
                gj4Var.b(gj4Var.E);
                break;
        }
    }
}
