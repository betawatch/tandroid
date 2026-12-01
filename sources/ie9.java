// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ie9 extends zr5 {
    public static final ie9 n;
    public final transient dv7 e;
    public final transient int f;
    public transient yr5 h;

    static {
        dv7 dv7Var = new dv7();
        dv7Var.d(3);
        n = new ie9(dv7Var);
    }

    public ie9(dv7 dv7Var) {
        this.e = dv7Var;
        long j = 0;
        int i = 0;
        while (true) {
            int i2 = dv7Var.c;
            if (i >= i2) {
                this.f = vve.d(j);
                return;
            } else {
                x1f.j(i, i2);
                j += dv7Var.b[i];
                i++;
            }
        }
    }

    @Override // jr5
    public final boolean m() {
        throw null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.f;
    }
}
