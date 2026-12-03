// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final /* synthetic */ class cxc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fxc b;

    public /* synthetic */ cxc(fxc fxcVar, byte b) {
        this.a = b;
        this.b = fxcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fxc fxcVar = this.b;
        switch (b) {
            case 0:
                fxcVar.performClick();
                break;
            default:
                fxcVar.h.invalidate();
                fxcVar.n.invalidate();
                fxcVar.e.invalidate();
                break;
        }
    }
}
