// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class tla extends kq {
    public final /* synthetic */ byte c;
    public final /* synthetic */ rma d;

    public /* synthetic */ tla(rma rmaVar, byte b) {
        this.c = b;
        this.d = rmaVar;
    }

    @Override // kq
    public final int i(int i) {
        byte b = this.c;
        rma rmaVar = this.d;
        switch (b) {
            case 0:
                if (i == 0) {
                    return rmaVar.B1.J;
                }
                return 1;
            case 1:
                oma omaVar = rmaVar.G1;
                return (i == omaVar.x || i == omaVar.y || i == omaVar.H || i == omaVar.J || omaVar.d(i) == 0) ? 4 : 1;
            default:
                if (i == 0) {
                    return rmaVar.C1.J;
                }
                return 1;
        }
    }
}
