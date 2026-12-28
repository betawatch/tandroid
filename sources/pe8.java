// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class pe8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cib b;

    public /* synthetic */ pe8(cib cibVar, byte b) {
        this.a = b;
        this.b = cibVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cib cibVar = this.b;
        switch (b) {
            case 0:
                cibVar.dismiss();
                break;
            case 1:
                cibVar.dismiss();
                break;
            default:
                cibVar.onBackPressed();
                break;
        }
    }
}
