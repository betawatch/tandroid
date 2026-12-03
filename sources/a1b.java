// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class a1b {
    public pg7 a;
    public stb b;
    public int c;
    public int d;
    public float e;

    public final void a(pg7 pg7Var) {
        this.a = pg7Var;
        if (pg7Var == null) {
            this.c = xtb.v0(xtb.A8, this.b);
            this.d = xtb.v0(xtb.s8, this.b);
            this.c = lo2.f(this.e, this.c, 603979776);
            this.d = lo2.f(this.e, this.d, -1);
            return;
        }
        int c = pg7Var.c(xtb.I.o());
        int d = pg7Var.d(xtb.I.o());
        stb stbVar = this.b;
        int f = lo2.f(0.75f, d, c);
        int v0 = ol.B(f) > 0.721f ? xtb.v0(xtb.v6, stbVar) : xtb.a(0.08f, -0.08f, f);
        this.c = v0;
        this.d = ol.B(v0) > 0.721f ? -16777216 : -1;
        this.c = lo2.f(this.e, this.c, 603979776);
        this.d = lo2.f(this.e, this.d, -1);
    }
}
