// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
