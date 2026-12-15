// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class pi9 extends jv5 {
    public static final pi9 n;
    public final transient dz7 e;
    public final transient int f;
    public transient iv5 h;

    static {
        dz7 dz7Var = new dz7();
        dz7Var.d(3);
        n = new pi9(dz7Var);
    }

    public pi9(dz7 dz7Var) {
        this.e = dz7Var;
        long j = 0;
        int i = 0;
        while (true) {
            int i2 = dz7Var.c;
            if (i >= i2) {
                this.f = h1f.d(j);
                return;
            } else {
                m7f.j(i, i2);
                j += dz7Var.b[i];
                i++;
            }
        }
    }

    @Override // tu5
    public final boolean m() {
        throw null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.f;
    }
}
