// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class qz0 {
    public final int a;
    public int b;
    public int c;
    public long d;
    public final boolean e;
    public final c38 f;
    public final c38 g;
    public int h;
    public int i;

    public qz0(c38 c38Var, c38 c38Var2, boolean z) {
        this.g = c38Var;
        this.f = c38Var2;
        this.e = z;
        c38Var2.N(12);
        this.a = c38Var2.E();
        c38Var.N(12);
        this.i = c38Var.E();
        pre.a("first_chunk must be 1", c38Var.m() == 1);
        this.b = -1;
    }

    public final boolean a() {
        int i = this.b + 1;
        this.b = i;
        if (i == this.a) {
            return false;
        }
        boolean z = this.e;
        c38 c38Var = this.f;
        this.d = z ? c38Var.G() : c38Var.C();
        if (this.b == this.h) {
            c38 c38Var2 = this.g;
            this.c = c38Var2.E();
            c38Var2.O(4);
            int i2 = this.i - 1;
            this.i = i2;
            this.h = i2 > 0 ? c38Var2.E() - 1 : -1;
        }
        return true;
    }
}
