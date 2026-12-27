// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class pi5 extends xq {
    public final /* synthetic */ nl5 c;

    public pi5(nl5 nl5Var) {
        this.c = nl5Var;
    }

    @Override // xq
    public final int i(int i) {
        il5 il5Var;
        int i2;
        int i3;
        int i4 = nl5.t5 ? 6 : 2;
        if (nl5.u5 || i < (i2 = (il5Var = this.c.H1).K) || i >= (i3 = il5Var.L)) {
            return i4;
        }
        int i5 = i3 - i2;
        int i6 = (i != i3 - 1 || (!nl5.t5 && i5 % 2 == 0)) ? 1 : 2;
        if (!nl5.t5) {
            return i6;
        }
        if (i5 == 1) {
            return 6;
        }
        return i5 == 2 ? 3 : 2;
    }
}
