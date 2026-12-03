// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d5c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e5c b;

    public /* synthetic */ d5c(e5c e5cVar, byte b) {
        this.a = b;
        this.b = e5cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e5c e5cVar = this.b;
        switch (b) {
            case 0:
                e5cVar.F = null;
                if (e5cVar.G != -1) {
                    e5cVar.H.getNotificationCenter().j(e5cVar.G);
                    e5cVar.G = -1;
                    break;
                }
                break;
            default:
                e5cVar.F = null;
                if (e5cVar.G != -1) {
                    e5cVar.H.getNotificationCenter().j(e5cVar.G);
                    e5cVar.G = -1;
                    break;
                }
                break;
        }
    }
}
