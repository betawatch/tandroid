// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class i01 {
    public final int a;
    public int b;
    public int c;
    public long d;
    public final boolean e;
    public final z68 f;
    public final z68 g;
    public int h;
    public int i;

    public i01(z68 z68Var, z68 z68Var2, boolean z) {
        this.g = z68Var;
        this.f = z68Var2;
        this.e = z;
        z68Var2.N(12);
        this.a = z68Var2.E();
        z68Var.N(12);
        this.i = z68Var.E();
        pkh.a("first_chunk must be 1", z68Var.m() == 1);
        this.b = -1;
    }

    public final boolean a() {
        int i = this.b + 1;
        this.b = i;
        if (i == this.a) {
            return false;
        }
        boolean z = this.e;
        z68 z68Var = this.f;
        this.d = z ? z68Var.G() : z68Var.C();
        if (this.b == this.h) {
            z68 z68Var2 = this.g;
            this.c = z68Var2.E();
            z68Var2.O(4);
            int i2 = this.i - 1;
            this.i = i2;
            this.h = i2 > 0 ? z68Var2.E() - 1 : -1;
        }
        return true;
    }
}
