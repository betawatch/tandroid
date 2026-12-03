// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ubb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wbb b;

    public /* synthetic */ ubb(wbb wbbVar, byte b) {
        this.a = b;
        this.b = wbbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wbb wbbVar = this.b;
        switch (b) {
            case 0:
                wbbVar.e();
                break;
            default:
                wbbVar.b();
                break;
        }
    }
}
