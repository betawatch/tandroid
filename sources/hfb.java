// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class hfb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ egb b;

    public /* synthetic */ hfb(egb egbVar, byte b) {
        this.a = b;
        this.b = egbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        egb egbVar = this.b;
        switch (b) {
            case 0:
                egbVar.s = true;
                egbVar.l.edit().putBoolean("read_loaded", true).apply();
                break;
            case 1:
            default:
                egbVar.R = false;
                egbVar.S = null;
                break;
        }
    }
}
