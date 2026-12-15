// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ad5 extends yp {
    public final /* synthetic */ xf5 c;

    public ad5(xf5 xf5Var) {
        this.c = xf5Var;
    }

    @Override // yp
    public final int i(int i) {
        sf5 sf5Var;
        int i2;
        int i3;
        int i4 = xf5.q5 ? 6 : 2;
        if (xf5.r5 || i < (i2 = (sf5Var = this.c.E1).H) || i >= (i3 = sf5Var.I)) {
            return i4;
        }
        int i5 = i3 - i2;
        int i6 = (i != i3 - 1 || (!xf5.q5 && i5 % 2 == 0)) ? 1 : 2;
        if (!xf5.q5) {
            return i6;
        }
        if (i5 == 1) {
            return 6;
        }
        return i5 == 2 ? 3 : 2;
    }
}
