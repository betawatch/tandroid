// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class l95 extends xo {
    public final /* synthetic */ jc5 c;

    public l95(jc5 jc5Var) {
        this.c = jc5Var;
    }

    @Override // xo
    public final int i(int i) {
        ec5 ec5Var;
        int i2;
        int i3;
        int i4 = jc5.q5 ? 6 : 2;
        if (jc5.r5 || i < (i2 = (ec5Var = this.c.E1).H) || i >= (i3 = ec5Var.I)) {
            return i4;
        }
        int i5 = i3 - i2;
        int i6 = (i != i3 - 1 || (!jc5.q5 && i5 % 2 == 0)) ? 1 : 2;
        if (!jc5.q5) {
            return i6;
        }
        if (i5 == 1) {
            return 6;
        }
        return i5 == 2 ? 3 : 2;
    }
}
