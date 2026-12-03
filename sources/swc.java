// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final /* synthetic */ class swc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ twc b;

    public /* synthetic */ swc(twc twcVar, byte b) {
        this.a = b;
        this.b = twcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        twc twcVar = this.b;
        switch (b) {
            case 0:
                pl.e3(new swc(twcVar, (byte) 1));
                break;
            default:
                twcVar.a();
                break;
        }
    }
}
