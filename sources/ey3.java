// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class ey3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gy3 b;
    public final /* synthetic */ hy3 c;

    public /* synthetic */ ey3(gy3 gy3Var, hy3 hy3Var, byte b) {
        this.a = b;
        this.b = gy3Var;
        this.c = hy3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hy3 hy3Var = this.c;
        gy3 gy3Var = this.b;
        switch (b) {
            case 0:
                hy3Var.J(gy3Var.a, gy3Var.b);
                break;
            default:
                hy3Var.z(gy3Var.a, gy3Var.b);
                break;
        }
    }
}
