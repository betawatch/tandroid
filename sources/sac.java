// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sac implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kbc b;

    public /* synthetic */ sac(kbc kbcVar, byte b) {
        this.a = b;
        this.b = kbcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kbc kbcVar = this.b;
        switch (b) {
            case 0:
                if (kbcVar.i()) {
                    kbcVar.j();
                    break;
                }
                break;
            default:
                abc abcVar = kbcVar.K;
                abcVar.G1(true);
                yac yacVar = kbcVar.y;
                yacVar.G1(true);
                kbcVar.N.a(true, true);
                bm.Y3(yacVar);
                bm.Y3(abcVar);
                break;
        }
    }
}
