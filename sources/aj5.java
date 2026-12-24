// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class aj5 extends zq {
    public final /* synthetic */ yl5 c;

    public aj5(yl5 yl5Var) {
        this.c = yl5Var;
    }

    @Override // zq
    public final int i(int i) {
        tl5 tl5Var;
        int i2;
        int i3;
        int i4 = yl5.t5 ? 6 : 2;
        if (yl5.u5 || i < (i2 = (tl5Var = this.c.H1).K) || i >= (i3 = tl5Var.L)) {
            return i4;
        }
        int i5 = i3 - i2;
        int i6 = (i != i3 - 1 || (!yl5.t5 && i5 % 2 == 0)) ? 1 : 2;
        if (!yl5.t5) {
            return i6;
        }
        if (i5 == 1) {
            return 6;
        }
        return i5 == 2 ? 3 : 2;
    }
}
