// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
