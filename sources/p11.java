// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class p11 {
    public final int a;
    public int b;
    public int c;
    public long d;
    public final boolean e;
    public final ye8 f;
    public final ye8 g;
    public int h;
    public int i;

    public p11(ye8 ye8Var, ye8 ye8Var2, boolean z) {
        this.g = ye8Var;
        this.f = ye8Var2;
        this.e = z;
        ye8Var2.N(12);
        this.a = ye8Var2.E();
        ye8Var.N(12);
        this.i = ye8Var.E();
        u9f.a("first_chunk must be 1", ye8Var.m() == 1);
        this.b = -1;
    }

    public final boolean a() {
        int i = this.b + 1;
        this.b = i;
        if (i == this.a) {
            return false;
        }
        boolean z = this.e;
        ye8 ye8Var = this.f;
        this.d = z ? ye8Var.G() : ye8Var.C();
        if (this.b == this.h) {
            ye8 ye8Var2 = this.g;
            this.c = ye8Var2.E();
            ye8Var2.O(4);
            int i2 = this.i - 1;
            this.i = i2;
            this.h = i2 > 0 ? ye8Var2.E() - 1 : -1;
        }
        return true;
    }
}
