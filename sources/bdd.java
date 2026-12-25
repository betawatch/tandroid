// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class bdd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ edd b;

    public /* synthetic */ bdd(edd eddVar, byte b) {
        this.a = b;
        this.b = eddVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        edd eddVar = this.b;
        switch (b) {
            case 0:
                eddVar.performClick();
                break;
            default:
                eddVar.h.invalidate();
                eddVar.n.invalidate();
                eddVar.e.invalidate();
                break;
        }
    }
}
