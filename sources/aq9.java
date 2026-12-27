// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class aq9 extends b16 {
    public static final aq9 n;
    public final transient c68 e;
    public final transient int f;
    public transient a16 h;

    static {
        c68 c68Var = new c68();
        c68Var.d(3);
        n = new aq9(c68Var);
    }

    public aq9(c68 c68Var) {
        this.e = c68Var;
        long j = 0;
        int i = 0;
        while (true) {
            int i2 = c68Var.c;
            if (i >= i2) {
                this.f = lwg.e(j);
                return;
            } else {
                v2h.j(i, i2);
                j += c68Var.b[i];
                i++;
            }
        }
    }

    @Override // m06
    public final boolean m() {
        throw null;
    }

    @Override // b16
    public final d16 o() {
        a16 a16Var = this.h;
        if (a16Var != null) {
            return a16Var;
        }
        a16 a16Var2 = new a16(this, (byte) 1);
        this.h = a16Var2;
        return a16Var2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.f;
    }
}
