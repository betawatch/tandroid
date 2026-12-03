// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class atb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ctb b;
    public final /* synthetic */ btb c;

    public /* synthetic */ atb(ctb ctbVar, btb btbVar, byte b) {
        this.a = b;
        this.b = ctbVar;
        this.c = btbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        btb btbVar = this.c;
        ctb ctbVar = this.b;
        switch (b) {
            case 0:
                ctbVar.a(btbVar);
                break;
            case 1:
                ctbVar.a(btbVar);
                break;
            default:
                ctbVar.a(btbVar);
                break;
        }
    }
}
