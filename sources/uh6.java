// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class uh6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rz5 b;
    public final /* synthetic */ di6 c;

    public /* synthetic */ uh6(rz5 rz5Var, di6 di6Var, byte b) {
        this.a = b;
        this.b = rz5Var;
        this.c = di6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        di6 di6Var = this.c;
        rz5 rz5Var = this.b;
        switch (b) {
            case 0:
                rz5Var.run();
                di6Var.a();
                break;
            default:
                rz5Var.run();
                di6Var.a();
                break;
        }
    }
}
