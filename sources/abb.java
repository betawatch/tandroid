// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final /* synthetic */ class abb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xbb b;

    public /* synthetic */ abb(xbb xbbVar, byte b) {
        this.a = b;
        this.b = xbbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xbb xbbVar = this.b;
        switch (b) {
            case 0:
                xbbVar.s = true;
                xbbVar.l.edit().putBoolean("read_loaded", true).apply();
                break;
            case 1:
            default:
                xbbVar.R = false;
                xbbVar.S = null;
                break;
        }
    }
}
