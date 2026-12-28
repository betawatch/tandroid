// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class m3b {
    public xi7 a;
    public wie b;
    public int c;
    public int d;
    public float e;

    public final void a(xi7 xi7Var) {
        this.a = xi7Var;
        if (xi7Var == null) {
            this.c = aje.u0(aje.u8, this.b);
            this.d = aje.u0(aje.m8, this.b);
            this.c = ro2.f(this.e, this.c, 603979776);
            this.d = ro2.f(this.e, this.d, -1);
            return;
        }
        int c = xi7Var.c(aje.I.o());
        int d = xi7Var.d(aje.I.o());
        wie wieVar = this.b;
        int f = ro2.f(0.75f, d, c);
        int u0 = nm.B(f) > 0.721f ? aje.u0(aje.p6, wieVar) : aje.a(0.08f, -0.08f, f);
        this.c = u0;
        this.d = nm.B(u0) > 0.721f ? -16777216 : -1;
        this.c = ro2.f(this.e, this.c, 603979776);
        this.d = ro2.f(this.e, this.d, -1);
    }
}
