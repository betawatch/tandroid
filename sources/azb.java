// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class azb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ izb b;

    public /* synthetic */ azb(izb izbVar, byte b) {
        this.a = b;
        this.b = izbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        izb izbVar = this.b;
        switch (b) {
            case 0:
                izbVar.b(false);
                break;
            case 1:
                izbVar.c();
                break;
            default:
                izbVar.b(false);
                break;
        }
    }
}
