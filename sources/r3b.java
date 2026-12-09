// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class r3b {
    public ni7 a;
    public iwb b;
    public int c;
    public int d;
    public float e;

    public final void a(ni7 ni7Var) {
        this.a = ni7Var;
        if (ni7Var == null) {
            this.c = nwb.w0(nwb.A8, this.b);
            this.d = nwb.w0(nwb.s8, this.b);
            this.c = vo2.f(this.e, this.c, 603979776);
            this.d = vo2.f(this.e, this.d, -1);
            return;
        }
        int c = ni7Var.c(nwb.I.o());
        int d = ni7Var.d(nwb.I.o());
        iwb iwbVar = this.b;
        int f = vo2.f(0.75f, d, c);
        int w0 = bm.B(f) > 0.721f ? nwb.w0(nwb.v6, iwbVar) : nwb.a(0.08f, -0.08f, f);
        this.c = w0;
        this.d = bm.B(w0) > 0.721f ? -16777216 : -1;
        this.c = vo2.f(this.e, this.c, 603979776);
        this.d = vo2.f(this.e, this.d, -1);
    }
}
