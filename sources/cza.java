// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class cza {
    public ue7 a;
    public trb b;
    public int c;
    public int d;
    public float e;

    public final void a(ue7 ue7Var) {
        this.a = ue7Var;
        if (ue7Var == null) {
            this.c = xrb.v0(xrb.A8, this.b);
            this.d = xrb.v0(xrb.s8, this.b);
            this.c = fn2.f(this.e, this.c, 603979776);
            this.d = fn2.f(this.e, this.d, -1);
            return;
        }
        int c = ue7Var.c(xrb.I.o());
        int d = ue7Var.d(xrb.I.o());
        trb trbVar = this.b;
        int f = fn2.f(0.75f, d, c);
        int v0 = hl.B(f) > 0.721f ? xrb.v0(xrb.v6, trbVar) : xrb.a(0.08f, -0.08f, f);
        this.c = v0;
        this.d = hl.B(v0) > 0.721f ? -16777216 : -1;
        this.c = fn2.f(this.e, this.c, 603979776);
        this.d = fn2.f(this.e, this.d, -1);
    }
}
