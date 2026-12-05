// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pc b;

    public /* synthetic */ oc(pc pcVar, byte b) {
        this.a = b;
        this.b = pcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pc pcVar = this.b;
        switch (b) {
            case 0:
                pcVar.invalidateSelf();
                break;
            case 1:
            default:
                pcVar.a();
                break;
        }
    }
}
