// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class jya {
    public wf7 a;
    public wue b;
    public int c;
    public int d;
    public float e;

    public final void a(wf7 wf7Var) {
        this.a = wf7Var;
        if (wf7Var == null) {
            this.c = ave.u0(ave.u8, this.b);
            this.d = ave.u0(ave.m8, this.b);
            this.c = en2.f(this.e, this.c, 603979776);
            this.d = en2.f(this.e, this.d, -1);
            return;
        }
        int c = wf7Var.c(ave.I.o());
        int d = wf7Var.d(ave.I.o());
        wue wueVar = this.b;
        int f = en2.f(0.75f, d, c);
        int u0 = pm.B(f) > 0.721f ? ave.u0(ave.p6, wueVar) : ave.a(0.08f, -0.08f, f);
        this.c = u0;
        this.d = pm.B(u0) > 0.721f ? -16777216 : -1;
        this.c = en2.f(this.e, this.c, 603979776);
        this.d = en2.f(this.e, this.d, -1);
    }
}
