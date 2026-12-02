// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
