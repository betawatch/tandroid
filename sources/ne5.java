// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ne5 extends kq {
    public final /* synthetic */ byte c;
    public final /* synthetic */ mg5 d;

    public /* synthetic */ ne5(mg5 mg5Var, byte b) {
        this.c = b;
        this.d = mg5Var;
    }

    @Override // kq
    public final int i(int i) {
        hg5 hg5Var;
        int i2;
        int i3;
        byte b = this.c;
        mg5 mg5Var = this.d;
        switch (b) {
            case 0:
                int i4 = mg5.t5 ? 6 : 2;
                if (mg5.u5 || i < (i2 = (hg5Var = mg5Var.H1).K) || i >= (i3 = hg5Var.L)) {
                    return i4;
                }
                int i5 = i3 - i2;
                int i6 = (i != i3 - 1 || (!mg5.t5 && i5 % 2 == 0)) ? 1 : 2;
                if (!mg5.t5) {
                    return i6;
                }
                if (i5 == 1) {
                    return 6;
                }
                return i5 == 2 ? 3 : 2;
            default:
                int size = mg5Var.f4.e.size();
                if (size <= 1 || size == 2) {
                    return 6;
                }
                return (size != 3 || i == 0 || i == 1) ? 3 : 6;
        }
    }
}
