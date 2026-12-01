// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
