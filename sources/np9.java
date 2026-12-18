// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class np9 extends e06 {
    public static final np9 n;
    public final transient g58 e;
    public final transient int f;
    public transient d06 h;

    static {
        g58 g58Var = new g58();
        g58Var.d(3);
        n = new np9(g58Var);
    }

    public np9(g58 g58Var) {
        this.e = g58Var;
        long j = 0;
        int i = 0;
        while (true) {
            int i2 = g58Var.c;
            if (i >= i2) {
                this.f = bcf.e(j);
                return;
            } else {
                nif.j(i, i2);
                j += g58Var.b[i];
                i++;
            }
        }
    }

    @Override // pz5
    public final boolean m() {
        throw null;
    }

    @Override // e06
    public final g06 o() {
        d06 d06Var = this.h;
        if (d06Var != null) {
            return d06Var;
        }
        d06 d06Var2 = new d06(this, (byte) 1);
        this.h = d06Var2;
        return d06Var2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.f;
    }
}
