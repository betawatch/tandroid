// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class n3b {
    public ai7 a;
    public ewb b;
    public int c;
    public int d;
    public float e;

    public final void a(ai7 ai7Var) {
        this.a = ai7Var;
        if (ai7Var == null) {
            this.c = jwb.w0(jwb.A8, this.b);
            this.d = jwb.w0(jwb.s8, this.b);
            this.c = vo2.f(this.e, this.c, 603979776);
            this.d = vo2.f(this.e, this.d, -1);
            return;
        }
        int c = ai7Var.c(jwb.I.o());
        int d = ai7Var.d(jwb.I.o());
        ewb ewbVar = this.b;
        int f = vo2.f(0.75f, d, c);
        int w0 = am.B(f) > 0.721f ? jwb.w0(jwb.v6, ewbVar) : jwb.a(0.08f, -0.08f, f);
        this.c = w0;
        this.d = am.B(w0) > 0.721f ? -16777216 : -1;
        this.c = vo2.f(this.e, this.c, 603979776);
        this.d = vo2.f(this.e, this.d, -1);
    }
}
