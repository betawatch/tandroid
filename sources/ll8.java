// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ll8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ urb b;

    public /* synthetic */ ll8(urb urbVar, byte b) {
        this.a = b;
        this.b = urbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        urb urbVar = this.b;
        switch (b) {
            case 0:
                urbVar.dismiss();
                break;
            case 1:
                urbVar.dismiss();
                break;
            default:
                urbVar.onBackPressed();
                break;
        }
    }
}
