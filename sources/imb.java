// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class imb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xnb b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ imb(xnb xnbVar, boolean z, byte b) {
        this.a = b;
        this.b = xnbVar;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        xnb xnbVar = this.b;
        switch (b) {
            case 0:
                xnbVar.S = null;
                xnbVar.e = false;
                xnbVar.p(z);
                break;
            case 1:
                xnbVar.d(z);
                break;
            default:
                if (!z) {
                    xnbVar.K0.b(false, false);
                    break;
                }
                break;
        }
    }
}
