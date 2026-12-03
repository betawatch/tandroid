// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class gt5 extends is5 {
    public final /* synthetic */ rs5 c;

    public gt5(rs5 rs5Var) {
        this.c = rs5Var;
    }

    @Override // java.util.List
    public final Object get(int i) {
        rs5 rs5Var = this.c;
        switch (rs5Var.d) {
            case 0:
                tv7 tv7Var = ((ye9) rs5Var.e).e;
                v2f.j(i, tv7Var.c);
                return new sv7(tv7Var, i);
            default:
                tv7 tv7Var2 = ((ye9) rs5Var.e).e;
                v2f.j(i, tv7Var2.c);
                return tv7Var2.a[i];
        }
    }

    @Override // cs5
    public final boolean m() {
        return this.c.m();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.c.size();
    }
}
