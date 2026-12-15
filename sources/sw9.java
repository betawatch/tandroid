// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class sw9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vw9 b;

    public /* synthetic */ sw9(vw9 vw9Var, byte b) {
        this.a = b;
        this.b = vw9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vw9 vw9Var = this.b;
        switch (b) {
            case 0:
                if (vw9Var.W != 0) {
                    vw9Var.V = true;
                    break;
                }
                break;
            default:
                vw9Var.c();
                break;
        }
    }
}
