// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ka8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zeb b;

    public /* synthetic */ ka8(zeb zebVar, byte b) {
        this.a = b;
        this.b = zebVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zeb zebVar = this.b;
        switch (b) {
            case 0:
                zebVar.dismiss();
                break;
            case 1:
                zebVar.dismiss();
                break;
            default:
                zebVar.onBackPressed();
                break;
        }
    }
}
