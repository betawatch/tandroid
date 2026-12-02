// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final /* synthetic */ class hab implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ebb b;

    public /* synthetic */ hab(ebb ebbVar, byte b) {
        this.a = b;
        this.b = ebbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ebb ebbVar = this.b;
        switch (b) {
            case 0:
                ebbVar.s = true;
                ebbVar.l.edit().putBoolean("read_loaded", true).apply();
                break;
            case 1:
            default:
                ebbVar.R = false;
                ebbVar.S = null;
                break;
        }
    }
}
