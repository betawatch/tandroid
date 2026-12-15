// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class oi9 extends iv5 {
    public static final oi9 n;
    public final transient cz7 e;
    public final transient int f;
    public transient hv5 h;

    static {
        cz7 cz7Var = new cz7();
        cz7Var.d(3);
        n = new oi9(cz7Var);
    }

    public oi9(cz7 cz7Var) {
        this.e = cz7Var;
        long j = 0;
        int i = 0;
        while (true) {
            int i2 = cz7Var.c;
            if (i >= i2) {
                this.f = f1f.d(j);
                return;
            } else {
                k7f.j(i, i2);
                j += cz7Var.b[i];
                i++;
            }
        }
    }

    @Override // su5
    public final boolean m() {
        throw null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.f;
    }
}
