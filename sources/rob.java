// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class rob implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tob b;

    public /* synthetic */ rob(tob tobVar, byte b) {
        this.a = b;
        this.b = tobVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tob tobVar = this.b;
        switch (b) {
            case 0:
                tobVar.e();
                break;
            default:
                tobVar.b();
                break;
        }
    }
}
