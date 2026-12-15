// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ky0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lva b;

    public /* synthetic */ ky0(lva lvaVar, byte b) {
        this.a = b;
        this.b = lvaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lva lvaVar = this.b;
        switch (b) {
            case 0:
                lvaVar.a(true);
                break;
            case 1:
                lvaVar.a(true);
                break;
            case 2:
                lvaVar.a(true);
                break;
            case 3:
                if (!lvaVar.I && lvaVar.W) {
                    lvaVar.c();
                    break;
                }
                break;
            default:
                lvaVar.a(true);
                break;
        }
    }
}
