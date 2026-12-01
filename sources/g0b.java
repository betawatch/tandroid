// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class g0b {
    public vf7 a;
    public ysb b;
    public int c;
    public int d;
    public float e;

    public final void a(vf7 vf7Var) {
        this.a = vf7Var;
        if (vf7Var == null) {
            this.c = ctb.v0(ctb.A8, this.b);
            this.d = ctb.v0(ctb.s8, this.b);
            this.c = yn2.f(this.e, this.c, 603979776);
            this.d = yn2.f(this.e, this.d, -1);
            return;
        }
        int c = vf7Var.c(ctb.I.o());
        int d = vf7Var.d(ctb.I.o());
        ysb ysbVar = this.b;
        int f = yn2.f(0.75f, d, c);
        int v0 = gl.B(f) > 0.721f ? ctb.v0(ctb.v6, ysbVar) : ctb.a(0.08f, -0.08f, f);
        this.c = v0;
        this.d = gl.B(v0) > 0.721f ? -16777216 : -1;
        this.c = yn2.f(this.e, this.c, 603979776);
        this.d = yn2.f(this.e, this.d, -1);
    }
}
