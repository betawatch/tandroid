// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class bxc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ exc b;

    public /* synthetic */ bxc(exc excVar, byte b) {
        this.a = b;
        this.b = excVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        exc excVar = this.b;
        switch (b) {
            case 0:
                excVar.performClick();
                break;
            default:
                excVar.h.invalidate();
                excVar.n.invalidate();
                excVar.e.invalidate();
                break;
        }
    }
}
