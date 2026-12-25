// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class ej6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ij6 b;

    public /* synthetic */ ej6(ij6 ij6Var, byte b) {
        this.a = b;
        this.b = ij6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ij6 ij6Var = this.b;
        switch (b) {
            case 0:
                ij6Var.b();
                break;
            case 1:
                ij6Var.v(new ycd(), false);
                break;
            default:
                ij6Var.c();
                break;
        }
    }
}
