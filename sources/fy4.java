// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class fy4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iy4 b;

    public /* synthetic */ fy4(iy4 iy4Var, byte b) {
        this.a = b;
        this.b = iy4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        iy4 iy4Var = this.b;
        switch (b) {
            case 0:
                iy4Var.dismiss();
                break;
            default:
                iy4Var.z0();
                break;
        }
    }
}
