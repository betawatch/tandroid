// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uga implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fha b;

    public /* synthetic */ uga(fha fhaVar, byte b) {
        this.a = b;
        this.b = fhaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fha fhaVar = this.b;
        switch (b) {
            case 0:
                fhaVar.c0();
                break;
            case 1:
                k11.u(fhaVar.getParentActivity(), of6.M0(2131752111, null));
                break;
            default:
                fhaVar.c.g3.O(true);
                break;
        }
    }
}
