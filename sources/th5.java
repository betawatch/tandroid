// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class th5 extends zp {
    public final /* synthetic */ rk5 c;

    public th5(rk5 rk5Var) {
        this.c = rk5Var;
    }

    @Override // zp
    public final int i(int i) {
        mk5 mk5Var;
        int i2;
        int i3;
        int i4 = rk5.t5 ? 6 : 2;
        if (rk5.u5 || i < (i2 = (mk5Var = this.c.H1).K) || i >= (i3 = mk5Var.L)) {
            return i4;
        }
        int i5 = i3 - i2;
        int i6 = (i != i3 - 1 || (!rk5.t5 && i5 % 2 == 0)) ? 1 : 2;
        if (!rk5.t5) {
            return i6;
        }
        if (i5 == 1) {
            return 6;
        }
        return i5 == 2 ? 3 : 2;
    }
}
