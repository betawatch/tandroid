// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ky0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hva b;

    public /* synthetic */ ky0(hva hvaVar, byte b) {
        this.a = b;
        this.b = hvaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hva hvaVar = this.b;
        switch (b) {
            case 0:
                hvaVar.a(true);
                break;
            case 1:
                hvaVar.a(true);
                break;
            case 2:
                hvaVar.a(true);
                break;
            case 3:
                if (!hvaVar.I && hvaVar.W) {
                    hvaVar.c();
                    break;
                }
                break;
            default:
                hvaVar.a(true);
                break;
        }
    }
}
