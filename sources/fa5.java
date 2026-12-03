// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class fa5 extends kp {
    public final /* synthetic */ dd5 c;

    public fa5(dd5 dd5Var) {
        this.c = dd5Var;
    }

    @Override // kp
    public final int i(int i) {
        yc5 yc5Var;
        int i2;
        int i3;
        int i4 = dd5.q5 ? 6 : 2;
        if (dd5.r5 || i < (i2 = (yc5Var = this.c.E1).H) || i >= (i3 = yc5Var.I)) {
            return i4;
        }
        int i5 = i3 - i2;
        int i6 = (i != i3 - 1 || (!dd5.q5 && i5 % 2 == 0)) ? 1 : 2;
        if (!dd5.q5) {
            return i6;
        }
        if (i5 == 1) {
            return 6;
        }
        return i5 == 2 ? 3 : 2;
    }
}
