// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class c5b {
    public aj7 a;
    public yxb b;
    public int c;
    public int d;
    public float e;

    public final void a(aj7 aj7Var) {
        this.a = aj7Var;
        if (aj7Var == null) {
            this.c = cyb.u0(cyb.u8, this.b);
            this.d = cyb.u0(cyb.m8, this.b);
            this.c = hp2.f(this.e, this.c, 603979776);
            this.d = hp2.f(this.e, this.d, -1);
            return;
        }
        int c = aj7Var.c(cyb.I.o());
        int d = aj7Var.d(cyb.I.o());
        yxb yxbVar = this.b;
        int f = hp2.f(0.75f, d, c);
        int u0 = bm.B(f) > 0.721f ? cyb.u0(cyb.p6, yxbVar) : cyb.a(0.08f, -0.08f, f);
        this.c = u0;
        this.d = bm.B(u0) > 0.721f ? -16777216 : -1;
        this.c = hp2.f(this.e, this.c, 603979776);
        this.d = hp2.f(this.e, this.d, -1);
    }
}
