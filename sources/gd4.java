// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gd4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ld4 b;

    public /* synthetic */ gd4(ld4 ld4Var, byte b) {
        this.a = b;
        this.b = ld4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        ld4 ld4Var = this.b;
        switch (b) {
            case 0:
                ld4Var.U = false;
                ld4Var.T = true;
                ld4Var.g();
                break;
            default:
                ld4Var.post(new gd4(ld4Var, b2));
                break;
        }
    }
}
