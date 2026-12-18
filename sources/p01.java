// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class p01 {
    public final int a;
    public int b;
    public int c;
    public long d;
    public final boolean e;
    public final jd8 f;
    public final jd8 g;
    public int h;
    public int i;

    public p01(jd8 jd8Var, jd8 jd8Var2, boolean z) {
        this.g = jd8Var;
        this.f = jd8Var2;
        this.e = z;
        jd8Var2.N(12);
        this.a = jd8Var2.E();
        jd8Var.N(12);
        this.i = jd8Var.E();
        h7f.a("first_chunk must be 1", jd8Var.m() == 1);
        this.b = -1;
    }

    public final boolean a() {
        int i = this.b + 1;
        this.b = i;
        if (i == this.a) {
            return false;
        }
        boolean z = this.e;
        jd8 jd8Var = this.f;
        this.d = z ? jd8Var.G() : jd8Var.C();
        if (this.b == this.h) {
            jd8 jd8Var2 = this.g;
            this.c = jd8Var2.E();
            jd8Var2.O(4);
            int i2 = this.i - 1;
            this.i = i2;
            this.h = i2 > 0 ? jd8Var2.E() - 1 : -1;
        }
        return true;
    }
}
