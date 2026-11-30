// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ed9 extends cr5 {
    public static final ed9 n;
    public final transient zt7 e;
    public final transient int f;
    public transient br5 h;

    static {
        zt7 zt7Var = new zt7();
        zt7Var.d(3);
        n = new ed9(zt7Var);
    }

    public ed9(zt7 zt7Var) {
        this.e = zt7Var;
        long j = 0;
        int i = 0;
        while (true) {
            int i2 = zt7Var.c;
            if (i >= i2) {
                this.f = que.d(j);
                return;
            } else {
                u0f.j(i, i2);
                j += zt7Var.b[i];
                i++;
            }
        }
    }

    @Override // mq5
    public final boolean m() {
        throw null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.f;
    }
}
