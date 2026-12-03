// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class rz0 {
    public final int a;
    public int b;
    public int c;
    public long d;
    public final boolean e;
    public final d38 f;
    public final d38 g;
    public int h;
    public int i;

    public rz0(d38 d38Var, d38 d38Var2, boolean z) {
        this.g = d38Var;
        this.f = d38Var2;
        this.e = z;
        d38Var2.N(12);
        this.a = d38Var2.E();
        d38Var.N(12);
        this.i = d38Var.E();
        pre.a("first_chunk must be 1", d38Var.m() == 1);
        this.b = -1;
    }

    public final boolean a() {
        int i = this.b + 1;
        this.b = i;
        if (i == this.a) {
            return false;
        }
        boolean z = this.e;
        d38 d38Var = this.f;
        this.d = z ? d38Var.G() : d38Var.C();
        if (this.b == this.h) {
            d38 d38Var2 = this.g;
            this.c = d38Var2.E();
            d38Var2.O(4);
            int i2 = this.i - 1;
            this.i = i2;
            this.h = i2 > 0 ? d38Var2.E() - 1 : -1;
        }
        return true;
    }
}
