// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class hc9 extends uq5 {
    public static final hc9 n;
    public final transient bt7 e;
    public final transient int f;
    public transient tq5 h;

    static {
        bt7 bt7Var = new bt7();
        bt7Var.d(3);
        n = new hc9(bt7Var);
    }

    public hc9(bt7 bt7Var) {
        this.e = bt7Var;
        long j = 0;
        int i = 0;
        while (true) {
            int i2 = bt7Var.c;
            if (i >= i2) {
                this.f = ite.d(j);
                return;
            } else {
                kze.j(i, i2);
                j += bt7Var.b[i];
                i++;
            }
        }
    }

    @Override // eq5
    public final boolean m() {
        throw null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.f;
    }
}
