// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class b01 {
    public final int a;
    public int b;
    public int c;
    public long d;
    public final boolean e;
    public final t68 f;
    public final t68 g;
    public int h;
    public int i;

    public b01(t68 t68Var, t68 t68Var2, boolean z) {
        this.g = t68Var;
        this.f = t68Var2;
        this.e = z;
        t68Var2.N(12);
        this.a = t68Var2.E();
        t68Var.N(12);
        this.i = t68Var.E();
        fwe.a("first_chunk must be 1", t68Var.m() == 1);
        this.b = -1;
    }

    public final boolean a() {
        int i = this.b + 1;
        this.b = i;
        if (i == this.a) {
            return false;
        }
        boolean z = this.e;
        t68 t68Var = this.f;
        this.d = z ? t68Var.G() : t68Var.C();
        if (this.b == this.h) {
            t68 t68Var2 = this.g;
            this.c = t68Var2.E();
            t68Var2.O(4);
            int i2 = this.i - 1;
            this.i = i2;
            this.h = i2 > 0 ? t68Var2.E() - 1 : -1;
        }
        return true;
    }
}
