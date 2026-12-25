// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class ik0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kk0 b;

    public /* synthetic */ ik0(kk0 kk0Var, byte b) {
        this.a = b;
        this.b = kk0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kk0 kk0Var = this.b;
        switch (b) {
            case 0:
                kk0Var.a(null, false);
                break;
            default:
                kk0Var.b(true);
                break;
        }
    }
}
