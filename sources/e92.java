// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class e92 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zw3 b;

    public /* synthetic */ e92(zw3 zw3Var, byte b) {
        this.a = b;
        this.b = zw3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zw3 zw3Var = this.b;
        switch (b) {
            case 0:
                yw3 yw3Var = zw3Var.d;
                yw3Var.requestFocus();
                bm.H3(yw3Var);
                break;
            default:
                bm.w1(zw3Var.d);
                break;
        }
    }
}
