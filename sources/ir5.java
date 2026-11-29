// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ir5 extends kq5 {
    public final /* synthetic */ tq5 c;

    public ir5(tq5 tq5Var) {
        this.c = tq5Var;
    }

    @Override // java.util.List
    public final Object get(int i) {
        tq5 tq5Var = this.c;
        switch (tq5Var.d) {
            case 0:
                bt7 bt7Var = ((hc9) tq5Var.e).e;
                kze.j(i, bt7Var.c);
                return new at7(bt7Var, i);
            default:
                bt7 bt7Var2 = ((hc9) tq5Var.e).e;
                kze.j(i, bt7Var2.c);
                return bt7Var2.a[i];
        }
    }

    @Override // eq5
    public final boolean m() {
        return this.c.m();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.c.size();
    }
}
