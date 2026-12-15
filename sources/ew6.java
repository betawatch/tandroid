// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class ew6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ py6 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int d;

    public /* synthetic */ ew6(py6 py6Var, boolean z, int i, byte b) {
        this.a = b;
        this.b = py6Var;
        this.c = z;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        boolean z = this.c;
        py6 py6Var = this.b;
        switch (b) {
            case 0:
                py6Var.r0[z ? 1 : 0] = i;
                break;
            default:
                py6Var.x0[z ? 1 : 0] = false;
                py6Var.y0[z ? 1 : 0] = true;
                py6Var.r0[z ? 1 : 0] = i;
                break;
        }
    }
}
