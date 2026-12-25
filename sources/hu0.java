// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class hu0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mu0 b;

    public /* synthetic */ hu0(mu0 mu0Var, byte b) {
        this.a = b;
        this.b = mu0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mu0 mu0Var = this.b;
        switch (b) {
            case 0:
                mu0Var.s0();
                break;
            default:
                mu0Var.getSendMessagesHelper().q0(cpa.b("/start", mu0Var.a, null, null, null, false, null, null, null, true, 0, 0, null, false));
                break;
        }
    }
}
