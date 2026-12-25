// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class nu7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pu7 b;

    public /* synthetic */ nu7(pu7 pu7Var, byte b) {
        this.a = b;
        this.b = pu7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pu7 pu7Var = this.b;
        switch (b) {
            case 0:
                pu7Var.A();
                break;
            case 1:
                pu7Var.a();
                break;
            default:
                pu7Var.p(true);
                break;
        }
    }
}
