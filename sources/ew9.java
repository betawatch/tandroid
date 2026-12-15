// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ew9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r89 b;

    public /* synthetic */ ew9(r89 r89Var, byte b) {
        this.a = b;
        this.b = r89Var;
    }

    public final void a(Exception exc) {
        byte b = this.a;
        r89 r89Var = this.b;
        switch (b) {
            case 0:
                ((fy9) r89Var.b).i.post(new vx9(r89Var, exc, (byte) 0));
                break;
            default:
                ((fy9) r89Var.b).i.post(new vx9(r89Var, exc, (byte) 1));
                break;
        }
    }
}
