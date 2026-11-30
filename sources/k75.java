// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class k75 extends yo {
    public final /* synthetic */ ha5 c;

    public k75(ha5 ha5Var) {
        this.c = ha5Var;
    }

    @Override // yo
    public final int i(int i) {
        ca5 ca5Var;
        int i2;
        int i3;
        int i4 = ha5.u5 ? 6 : 2;
        if (ha5.v5 || i < (i2 = (ca5Var = this.c.I1).H) || i >= (i3 = ca5Var.I)) {
            return i4;
        }
        int i5 = i3 - i2;
        int i6 = (i != i3 - 1 || (!ha5.u5 && i5 % 2 == 0)) ? 1 : 2;
        if (!ha5.u5) {
            return i6;
        }
        if (i5 == 1) {
            return 6;
        }
        return i5 == 2 ? 3 : 2;
    }
}
