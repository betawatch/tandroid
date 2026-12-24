// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class bhb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yhb b;

    public /* synthetic */ bhb(yhb yhbVar, byte b) {
        this.a = b;
        this.b = yhbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yhb yhbVar = this.b;
        switch (b) {
            case 0:
                yhbVar.s = true;
                yhbVar.l.edit().putBoolean("read_loaded", true).apply();
                break;
            case 1:
            default:
                yhbVar.R = false;
                yhbVar.S = null;
                break;
        }
    }
}
