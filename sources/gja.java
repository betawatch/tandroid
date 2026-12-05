// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class gja implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hja b;

    public /* synthetic */ gja(hja hjaVar, byte b) {
        this.a = b;
        this.b = hjaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hja hjaVar = this.b;
        switch (b) {
            case 0:
                if (hjaVar.x) {
                    hjaVar.d();
                    break;
                }
                break;
            default:
                hjaVar.invalidateSelf();
                break;
        }
    }
}
