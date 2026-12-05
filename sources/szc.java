// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class szc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vzc b;

    public /* synthetic */ szc(vzc vzcVar, byte b) {
        this.a = b;
        this.b = vzcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vzc vzcVar = this.b;
        switch (b) {
            case 0:
                vzcVar.i();
                break;
            default:
                Runnable runnable = vzcVar.d0;
                vzcVar.d0 = null;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
        }
    }
}
