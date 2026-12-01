// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ez0 {
    public final int a;
    public int b;
    public int c;
    public long d;
    public final boolean e;
    public final m28 f;
    public final m28 g;
    public int h;
    public int i;

    public ez0(m28 m28Var, m28 m28Var2, boolean z) {
        this.g = m28Var;
        this.f = m28Var2;
        this.e = z;
        m28Var2.N(12);
        this.a = m28Var2.E();
        m28Var.N(12);
        this.i = m28Var.E();
        qqe.a("first_chunk must be 1", m28Var.m() == 1);
        this.b = -1;
    }

    public final boolean a() {
        int i = this.b + 1;
        this.b = i;
        if (i == this.a) {
            return false;
        }
        boolean z = this.e;
        m28 m28Var = this.f;
        this.d = z ? m28Var.G() : m28Var.C();
        if (this.b == this.h) {
            m28 m28Var2 = this.g;
            this.c = m28Var2.E();
            m28Var2.O(4);
            int i2 = this.i - 1;
            this.i = i2;
            this.h = i2 > 0 ? m28Var2.E() - 1 : -1;
        }
        return true;
    }
}
