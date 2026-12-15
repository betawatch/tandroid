// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class f5b {
    public dj7 a;
    public cyb b;
    public int c;
    public int d;
    public float e;

    public final void a(dj7 dj7Var) {
        this.a = dj7Var;
        if (dj7Var == null) {
            this.c = gyb.u0(gyb.u8, this.b);
            this.d = gyb.u0(gyb.m8, this.b);
            this.c = hp2.f(this.e, this.c, 603979776);
            this.d = hp2.f(this.e, this.d, -1);
            return;
        }
        int c = dj7Var.c(gyb.I.o());
        int d = dj7Var.d(gyb.I.o());
        cyb cybVar = this.b;
        int f = hp2.f(0.75f, d, c);
        int u0 = bm.B(f) > 0.721f ? gyb.u0(gyb.p6, cybVar) : gyb.a(0.08f, -0.08f, f);
        this.c = u0;
        this.d = bm.B(u0) > 0.721f ? -16777216 : -1;
        this.c = hp2.f(this.e, this.c, 603979776);
        this.d = hp2.f(this.e, this.d, -1);
    }
}
