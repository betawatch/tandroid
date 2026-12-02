// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class h0b {
    public vf7 a;
    public atb b;
    public int c;
    public int d;
    public float e;

    public final void a(vf7 vf7Var) {
        this.a = vf7Var;
        if (vf7Var == null) {
            this.c = etb.v0(etb.A8, this.b);
            this.d = etb.v0(etb.s8, this.b);
            this.c = yn2.f(this.e, this.c, 603979776);
            this.d = yn2.f(this.e, this.d, -1);
            return;
        }
        int c = vf7Var.c(etb.I.o());
        int d = vf7Var.d(etb.I.o());
        atb atbVar = this.b;
        int f = yn2.f(0.75f, d, c);
        int v0 = gl.B(f) > 0.721f ? etb.v0(etb.v6, atbVar) : etb.a(0.08f, -0.08f, f);
        this.c = v0;
        this.d = gl.B(v0) > 0.721f ? -16777216 : -1;
        this.c = yn2.f(this.e, this.c, 603979776);
        this.d = yn2.f(this.e, this.d, -1);
    }
}
