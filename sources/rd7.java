// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class rd7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ be7 b;

    public /* synthetic */ rd7(be7 be7Var, byte b) {
        this.a = b;
        this.b = be7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        be7 be7Var = this.b;
        switch (b) {
            case 0:
                be7Var.e();
                break;
            case 1:
                be7.k(be7Var.q, true, true);
                break;
            default:
                be7Var.e();
                break;
        }
    }
}
