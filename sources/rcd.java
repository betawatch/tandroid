// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class rcd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ scd b;

    public /* synthetic */ rcd(scd scdVar, byte b) {
        this.a = b;
        this.b = scdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        scd scdVar = this.b;
        switch (b) {
            case 0:
                cn.g3(new rcd(scdVar, (byte) 1));
                break;
            default:
                scdVar.a();
                break;
        }
    }
}
