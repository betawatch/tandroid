// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class mk9 extends vv5 {
    public static final mk9 n;
    public final transient j08 e;
    public final transient int f;
    public transient uv5 h;

    static {
        j08 j08Var = new j08();
        j08Var.d(3);
        n = new mk9(j08Var);
    }

    public mk9(j08 j08Var) {
        this.e = j08Var;
        long j = 0;
        int i = 0;
        while (true) {
            int i2 = j08Var.c;
            if (i >= i2) {
                this.f = o4f.d(j);
                return;
            } else {
                uaf.j(i, i2);
                j += j08Var.b[i];
                i++;
            }
        }
    }

    @Override // fv5
    public final boolean m() {
        throw null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.f;
    }
}
