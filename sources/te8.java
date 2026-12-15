// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class te8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bkb b;

    public /* synthetic */ te8(bkb bkbVar, byte b) {
        this.a = b;
        this.b = bkbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bkb bkbVar = this.b;
        switch (b) {
            case 0:
                bkbVar.dismiss();
                break;
            case 1:
                bkbVar.dismiss();
                break;
            default:
                bkbVar.onBackPressed();
                break;
        }
    }
}
