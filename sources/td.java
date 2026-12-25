// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class td implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ud b;

    public /* synthetic */ td(ud udVar, byte b) {
        this.a = b;
        this.b = udVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ud udVar = this.b;
        switch (b) {
            case 0:
                udVar.invalidateSelf();
                break;
            case 1:
            default:
                udVar.a();
                break;
        }
    }
}
