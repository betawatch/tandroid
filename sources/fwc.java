// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class fwc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iwc b;

    public /* synthetic */ fwc(iwc iwcVar, byte b) {
        this.a = b;
        this.b = iwcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        iwc iwcVar = this.b;
        switch (b) {
            case 0:
                iwcVar.performClick();
                break;
            default:
                iwcVar.h.invalidate();
                iwcVar.n.invalidate();
                iwcVar.e.invalidate();
                break;
        }
    }
}
