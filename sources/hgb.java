// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class hgb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nhb b;

    public /* synthetic */ hgb(nhb nhbVar, byte b) {
        this.a = b;
        this.b = nhbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nhb nhbVar = this.b;
        switch (b) {
            case 0:
                nhbVar.j0(false);
                nhbVar.f2 = null;
                break;
            case 1:
                nhbVar.j0(false);
                nhbVar.f2 = null;
                break;
            default:
                nhbVar.T();
                break;
        }
    }
}
