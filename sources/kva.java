// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class kva implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lva b;

    public /* synthetic */ kva(lva lvaVar, byte b) {
        this.a = b;
        this.b = lvaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lva lvaVar = this.b;
        switch (b) {
            case 0:
                if (lvaVar.x) {
                    lvaVar.d();
                    break;
                }
                break;
            default:
                lvaVar.invalidateSelf();
                break;
        }
    }
}
