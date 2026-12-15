// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class b01 {
    public final int a;
    public int b;
    public int c;
    public long d;
    public final boolean e;
    public final s68 f;
    public final s68 g;
    public int h;
    public int i;

    public b01(s68 s68Var, s68 s68Var2, boolean z) {
        this.g = s68Var;
        this.f = s68Var2;
        this.e = z;
        s68Var2.N(12);
        this.a = s68Var2.E();
        s68Var.N(12);
        this.i = s68Var.E();
        dwe.a("first_chunk must be 1", s68Var.m() == 1);
        this.b = -1;
    }

    public final boolean a() {
        int i = this.b + 1;
        this.b = i;
        if (i == this.a) {
            return false;
        }
        boolean z = this.e;
        s68 s68Var = this.f;
        this.d = z ? s68Var.G() : s68Var.C();
        if (this.b == this.h) {
            s68 s68Var2 = this.g;
            this.c = s68Var2.E();
            s68Var2.O(4);
            int i2 = this.i - 1;
            this.i = i2;
            this.h = i2 > 0 ? s68Var2.E() - 1 : -1;
        }
        return true;
    }
}
