// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ce9 extends fs5 {
    public static final ce9 n;
    public final transient iw7 e;
    public final transient int f;
    public transient es5 h;

    static {
        iw7 iw7Var = new iw7();
        iw7Var.d(3);
        n = new ce9(iw7Var);
    }

    public ce9(iw7 iw7Var) {
        this.e = iw7Var;
        long j = 0;
        int i = 0;
        while (true) {
            int i2 = iw7Var.c;
            if (i >= i2) {
                this.f = h1i.e(j);
                return;
            } else {
                a7i.j(i, i2);
                j += iw7Var.b[i];
                i++;
            }
        }
    }

    @Override // rr5
    public final boolean m() {
        throw null;
    }

    @Override // fs5
    public final hs5 o() {
        es5 es5Var = this.h;
        if (es5Var != null) {
            return es5Var;
        }
        es5 es5Var2 = new es5(this, (byte) 1);
        this.h = es5Var2;
        return es5Var2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.f;
    }
}
