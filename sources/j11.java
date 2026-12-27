// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class j11 {
    public final int a;
    public int b;
    public int c;
    public long d;
    public final boolean e;
    public final te8 f;
    public final te8 g;
    public int h;
    public int i;

    public j11(te8 te8Var, te8 te8Var2, boolean z) {
        this.g = te8Var;
        this.f = te8Var2;
        this.e = z;
        te8Var2.N(12);
        this.a = te8Var2.E();
        te8Var.N(12);
        this.i = te8Var.E();
        etg.a("first_chunk must be 1", te8Var.m() == 1);
        this.b = -1;
    }

    public final boolean a() {
        int i = this.b + 1;
        this.b = i;
        if (i == this.a) {
            return false;
        }
        boolean z = this.e;
        te8 te8Var = this.f;
        this.d = z ? te8Var.G() : te8Var.C();
        if (this.b == this.h) {
            te8 te8Var2 = this.g;
            this.c = te8Var2.E();
            te8Var2.O(4);
            int i2 = this.i - 1;
            this.i = i2;
            this.h = i2 > 0 ? te8Var2.E() - 1 : -1;
        }
        return true;
    }
}
