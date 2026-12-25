// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class aed implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ded b;

    public /* synthetic */ aed(ded dedVar, byte b) {
        this.a = b;
        this.b = dedVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ded dedVar = this.b;
        switch (b) {
            case 0:
                dedVar.i();
                break;
            default:
                Runnable runnable = dedVar.g0;
                dedVar.g0 = null;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
        }
    }
}
