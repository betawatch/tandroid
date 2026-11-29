// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class k88 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wcb b;

    public /* synthetic */ k88(wcb wcbVar, byte b) {
        this.a = b;
        this.b = wcbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wcb wcbVar = this.b;
        switch (b) {
            case 0:
                wcbVar.dismiss();
                break;
            case 1:
                wcbVar.dismiss();
                break;
            default:
                wcbVar.onBackPressed();
                break;
        }
    }
}
