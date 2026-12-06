// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class og9 extends it5 {
    public static final og9 n;
    public final transient kx7 e;
    public final transient int f;
    public transient ht5 h;

    static {
        kx7 kx7Var = new kx7();
        kx7Var.d(3);
        n = new og9(kx7Var);
    }

    public og9(kx7 kx7Var) {
        this.e = kx7Var;
        long j = 0;
        int i = 0;
        while (true) {
            int i2 = kx7Var.c;
            if (i >= i2) {
                this.f = oye.d(j);
                return;
            } else {
                u4f.j(i, i2);
                j += kx7Var.b[i];
                i++;
            }
        }
    }

    @Override // ss5
    public final boolean m() {
        throw null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.f;
    }
}
