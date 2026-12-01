// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fga implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qga b;

    public /* synthetic */ fga(qga qgaVar, byte b) {
        this.a = b;
        this.b = qgaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qga qgaVar = this.b;
        switch (b) {
            case 0:
                qgaVar.b0();
                break;
            case 1:
                y01.u(qgaVar.getParentActivity(), ve6.M0(2131752111, null));
                break;
            default:
                qgaVar.c.g3.O(true);
                break;
        }
    }
}
