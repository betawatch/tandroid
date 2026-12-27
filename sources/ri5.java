// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ri5 extends xq {
    public final /* synthetic */ pl5 c;

    public ri5(pl5 pl5Var) {
        this.c = pl5Var;
    }

    @Override // xq
    public final int i(int i) {
        kl5 kl5Var;
        int i2;
        int i3;
        int i4 = pl5.t5 ? 6 : 2;
        if (pl5.u5 || i < (i2 = (kl5Var = this.c.H1).K) || i >= (i3 = kl5Var.L)) {
            return i4;
        }
        int i5 = i3 - i2;
        int i6 = (i != i3 - 1 || (!pl5.t5 && i5 % 2 == 0)) ? 1 : 2;
        if (!pl5.t5) {
            return i6;
        }
        if (i5 == 1) {
            return 6;
        }
        return i5 == 2 ? 3 : 2;
    }
}
