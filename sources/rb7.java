// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rb7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sb7 b;

    public /* synthetic */ rb7(sb7 sb7Var, byte b) {
        this.a = b;
        this.b = sb7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sb7 sb7Var = this.b;
        switch (b) {
            case 0:
                if (sb7Var.W != -1) {
                    rv7.f(sb7Var.Y.d0.x).j(sb7Var.W);
                    sb7Var.W = -1;
                    break;
                }
                break;
            case 1:
                sb7Var.Y.i();
                break;
            default:
                if (sb7Var.W != -1) {
                    rv7.f(sb7Var.Y.d0.x).j(sb7Var.W);
                    sb7Var.W = -1;
                    break;
                }
                break;
        }
    }
}
