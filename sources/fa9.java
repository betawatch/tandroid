// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class fa9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pa9 b;

    public /* synthetic */ fa9(pa9 pa9Var, byte b) {
        this.a = b;
        this.b = pa9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pa9 pa9Var = this.b;
        switch (b) {
            case 0:
                pa9Var.c();
                break;
            case 1:
                pa9Var.d();
                break;
            case 2:
                pa9Var.g(false);
                break;
            default:
                pa9Var.e();
                break;
        }
    }
}
