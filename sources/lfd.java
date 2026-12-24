// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class lfd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ofd b;

    public /* synthetic */ lfd(ofd ofdVar, byte b) {
        this.a = b;
        this.b = ofdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ofd ofdVar = this.b;
        switch (b) {
            case 0:
                ofdVar.i();
                break;
            default:
                Runnable runnable = ofdVar.g0;
                ofdVar.g0 = null;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
        }
    }
}
