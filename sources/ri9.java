// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ri9 extends lv5 {
    public static final ri9 n;
    public final transient fz7 e;
    public final transient int f;
    public transient kv5 h;

    static {
        fz7 fz7Var = new fz7();
        fz7Var.d(3);
        n = new ri9(fz7Var);
    }

    public ri9(fz7 fz7Var) {
        this.e = fz7Var;
        long j = 0;
        int i = 0;
        while (true) {
            int i2 = fz7Var.c;
            if (i >= i2) {
                this.f = j1f.d(j);
                return;
            } else {
                o7f.j(i, i2);
                j += fz7Var.b[i];
                i++;
            }
        }
    }

    @Override // vu5
    public final boolean m() {
        throw null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.f;
    }
}
