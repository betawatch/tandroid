// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ay0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kra b;

    public /* synthetic */ ay0(kra kraVar, byte b) {
        this.a = b;
        this.b = kraVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kra kraVar = this.b;
        switch (b) {
            case 0:
                kraVar.a(true);
                break;
            case 1:
                kraVar.a(true);
                break;
            case 2:
                if (!kraVar.I && kraVar.W) {
                    kraVar.c();
                    break;
                }
                break;
            default:
                kraVar.a(true);
                break;
        }
    }
}
