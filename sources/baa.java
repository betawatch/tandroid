// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class baa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ caa b;

    public /* synthetic */ baa(caa caaVar, byte b) {
        this.a = b;
        this.b = caaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        caa caaVar = this.b;
        switch (b) {
            case 0:
                caaVar.dismiss();
                break;
            default:
                caaVar.b();
                break;
        }
    }
}
