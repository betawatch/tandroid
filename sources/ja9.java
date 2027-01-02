// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ja9 extends hq5 {
    public static final ja9 n;
    public final transient st7 e;
    public final transient int f;
    public transient gq5 h;

    static {
        st7 st7Var = new st7();
        st7Var.d(3);
        n = new ja9(st7Var);
    }

    public ja9(st7 st7Var) {
        this.e = st7Var;
        long j = 0;
        int i = 0;
        while (true) {
            int i2 = st7Var.c;
            if (i >= i2) {
                this.f = k1i.e(j);
                return;
            } else {
                d7i.j(i, i2);
                j += st7Var.b[i];
                i++;
            }
        }
    }

    @Override // tp5
    public final boolean m() {
        throw null;
    }

    @Override // hq5
    public final jq5 o() {
        gq5 gq5Var = this.h;
        if (gq5Var != null) {
            return gq5Var;
        }
        gq5 gq5Var2 = new gq5(this, (byte) 1);
        this.h = gq5Var2;
        return gq5Var2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.f;
    }
}
