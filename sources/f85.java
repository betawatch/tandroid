// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class f85 extends yp {
    public final /* synthetic */ db5 c;

    public f85(db5 db5Var) {
        this.c = db5Var;
    }

    @Override // yp
    public final int i(int i) {
        ya5 ya5Var;
        int i2;
        int i3;
        int i4 = db5.u5 ? 6 : 2;
        if (db5.v5 || i < (i2 = (ya5Var = this.c.I1).H) || i >= (i3 = ya5Var.I)) {
            return i4;
        }
        int i5 = i3 - i2;
        int i6 = (i != i3 - 1 || (!db5.u5 && i5 % 2 == 0)) ? 1 : 2;
        if (!db5.u5) {
            return i6;
        }
        if (i5 == 1) {
            return 6;
        }
        return i5 == 2 ? 3 : 2;
    }
}
