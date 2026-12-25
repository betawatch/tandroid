// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class qg implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hs7 b;

    public /* synthetic */ qg(hs7 hs7Var, byte b) {
        this.a = b;
        this.b = hs7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hs7 hs7Var = this.b;
        switch (b) {
            case 0:
                hs7Var.p(false);
                break;
            case 1:
                hs7Var.p(false);
                break;
            default:
                hs7Var.p(true);
                break;
        }
    }
}
