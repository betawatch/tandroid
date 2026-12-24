// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gcc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hcc b;

    public /* synthetic */ gcc(hcc hccVar, byte b) {
        this.a = b;
        this.b = hccVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hcc hccVar = this.b;
        switch (b) {
            case 0:
                hccVar.F = null;
                if (hccVar.G != -1) {
                    hccVar.H.getNotificationCenter().j(hccVar.G);
                    hccVar.G = -1;
                    break;
                }
                break;
            default:
                hccVar.F = null;
                if (hccVar.G != -1) {
                    hccVar.H.getNotificationCenter().j(hccVar.G);
                    hccVar.G = -1;
                    break;
                }
                break;
        }
    }
}
