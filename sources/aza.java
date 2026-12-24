// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class aza implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cza b;

    public /* synthetic */ aza(cza czaVar, byte b) {
        this.a = b;
        this.b = czaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cza czaVar = this.b;
        switch (b) {
            case 0:
                czaVar.U0 = false;
                if (!czaVar.X0 && czaVar.V0) {
                    czaVar.y(true);
                    break;
                }
                break;
            case 1:
                czaVar.U0 = false;
                break;
            case 2:
                czaVar.X0 = false;
                if (!czaVar.U0 && czaVar.V0) {
                    czaVar.y(true);
                    break;
                }
                break;
            default:
                czaVar.X0 = false;
                break;
        }
    }
}
