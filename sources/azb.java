// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class azb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ izb b;

    public /* synthetic */ azb(izb izbVar, byte b) {
        this.a = b;
        this.b = izbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        izb izbVar = this.b;
        switch (b) {
            case 0:
                izbVar.b(false);
                break;
            case 1:
                izbVar.c();
                break;
            default:
                izbVar.b(false);
                break;
        }
    }
}
