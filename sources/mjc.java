// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mjc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ekc b;

    public /* synthetic */ mjc(ekc ekcVar, byte b) {
        this.a = b;
        this.b = ekcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ekc ekcVar = this.b;
        switch (b) {
            case 0:
                if (ekcVar.i()) {
                    ekcVar.j();
                    break;
                }
                break;
            default:
                ujc ujcVar = ekcVar.N;
                ujcVar.G1(true);
                sjc sjcVar = ekcVar.y;
                sjcVar.G1(true);
                ekcVar.Q.a(true, true);
                cm.Y3(sjcVar);
                cm.Y3(ujcVar);
                break;
        }
    }
}
