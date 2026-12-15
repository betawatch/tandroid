// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class d5b {
    public bj7 a;
    public ayb b;
    public int c;
    public int d;
    public float e;

    public final void a(bj7 bj7Var) {
        this.a = bj7Var;
        if (bj7Var == null) {
            this.c = eyb.u0(eyb.u8, this.b);
            this.d = eyb.u0(eyb.m8, this.b);
            this.c = hp2.f(this.e, this.c, 603979776);
            this.d = hp2.f(this.e, this.d, -1);
            return;
        }
        int c = bj7Var.c(eyb.I.o());
        int d = bj7Var.d(eyb.I.o());
        ayb aybVar = this.b;
        int f = hp2.f(0.75f, d, c);
        int u0 = bm.B(f) > 0.721f ? eyb.u0(eyb.p6, aybVar) : eyb.a(0.08f, -0.08f, f);
        this.c = u0;
        this.d = bm.B(u0) > 0.721f ? -16777216 : -1;
        this.c = hp2.f(this.e, this.c, 603979776);
        this.d = hp2.f(this.e, this.d, -1);
    }
}
