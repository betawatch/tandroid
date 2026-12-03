// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class tbb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vbb b;

    public /* synthetic */ tbb(vbb vbbVar, byte b) {
        this.a = b;
        this.b = vbbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vbb vbbVar = this.b;
        switch (b) {
            case 0:
                vbbVar.e();
                break;
            default:
                vbbVar.b();
                break;
        }
    }
}
