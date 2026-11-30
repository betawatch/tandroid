// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d3c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e3c b;

    public /* synthetic */ d3c(e3c e3cVar, byte b) {
        this.a = b;
        this.b = e3cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e3c e3cVar = this.b;
        switch (b) {
            case 0:
                e3cVar.F = null;
                if (e3cVar.G != -1) {
                    e3cVar.H.getNotificationCenter().j(e3cVar.G);
                    e3cVar.G = -1;
                    break;
                }
                break;
            default:
                e3cVar.F = null;
                if (e3cVar.G != -1) {
                    e3cVar.H.getNotificationCenter().j(e3cVar.G);
                    e3cVar.G = -1;
                    break;
                }
                break;
        }
    }
}
