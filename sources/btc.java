// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class btc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gtc b;
    public final /* synthetic */ int c;

    public /* synthetic */ btc(gtc gtcVar, int i, byte b) {
        this.a = b;
        this.b = gtcVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        gtc gtcVar = this.b;
        switch (b) {
            case 0:
                ol.d3(new btc(gtcVar, i, (byte) 2));
                break;
            case 1:
                ol.d3(new btc(gtcVar, i, (byte) 3));
                break;
            case 2:
                gtcVar.c(i);
                break;
            default:
                gtcVar.a(i);
                break;
        }
    }
}
