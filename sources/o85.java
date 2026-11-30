// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class o85 extends yo {
    public final /* synthetic */ lb5 c;

    public o85(lb5 lb5Var) {
        this.c = lb5Var;
    }

    @Override // yo
    public final int i(int i) {
        gb5 gb5Var;
        int i2;
        int i3;
        int i4 = lb5.u5 ? 6 : 2;
        if (lb5.v5 || i < (i2 = (gb5Var = this.c.I1).H) || i >= (i3 = gb5Var.I)) {
            return i4;
        }
        int i5 = i3 - i2;
        int i6 = (i != i3 - 1 || (!lb5.u5 && i5 % 2 == 0)) ? 1 : 2;
        if (!lb5.u5) {
            return i6;
        }
        if (i5 == 1) {
            return 6;
        }
        return i5 == 2 ? 3 : 2;
    }
}
