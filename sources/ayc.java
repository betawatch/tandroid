// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ayc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eyc b;

    public /* synthetic */ ayc(eyc eycVar, byte b) {
        this.a = b;
        this.b = eycVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        eyc eycVar = this.b;
        switch (b) {
            case 0:
                eycVar.i();
                break;
            default:
                Runnable runnable = eycVar.d0;
                eycVar.d0 = null;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
        }
    }
}
