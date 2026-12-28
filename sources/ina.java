// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ina implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kna b;

    public /* synthetic */ ina(kna knaVar, byte b) {
        this.a = b;
        this.b = knaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        kna knaVar = this.b;
        switch (b) {
            case 0:
                knaVar.post(new ina(knaVar, b2));
                break;
            default:
                knaVar.f0.N0 = true;
                knaVar.L.clear();
                knaVar.M.clear();
                knaVar.N.clear();
                knaVar.invalidate();
                break;
        }
    }
}
