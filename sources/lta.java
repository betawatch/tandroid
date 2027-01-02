// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class lta {
    public hd7 a;
    public ave b;
    public int c;
    public int d;
    public float e;

    public final void a(hd7 hd7Var) {
        this.a = hd7Var;
        if (hd7Var == null) {
            this.c = eve.u0(eve.u8, this.b);
            this.d = eve.u0(eve.m8, this.b);
            this.c = im2.f(this.e, this.c, 603979776);
            this.d = im2.f(this.e, this.d, -1);
            return;
        }
        int c = hd7Var.c(eve.I.o());
        int d = hd7Var.d(eve.I.o());
        ave aveVar = this.b;
        int f = im2.f(0.75f, d, c);
        int u0 = pm.B(f) > 0.721f ? eve.u0(eve.p6, aveVar) : eve.a(0.08f, -0.08f, f);
        this.c = u0;
        this.d = pm.B(u0) > 0.721f ? -16777216 : -1;
        this.c = im2.f(this.e, this.c, 603979776);
        this.d = im2.f(this.e, this.d, -1);
    }
}
