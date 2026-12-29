// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class f5b {
    public ck7 a;
    public ule b;
    public int c;
    public int d;
    public float e;

    public final void a(ck7 ck7Var) {
        this.a = ck7Var;
        if (ck7Var == null) {
            this.c = yle.u0(yle.u8, this.b);
            this.d = yle.u0(yle.m8, this.b);
            this.c = so2.f(this.e, this.c, 603979776);
            this.d = so2.f(this.e, this.d, -1);
            return;
        }
        int c = ck7Var.c(yle.I.o());
        int d = ck7Var.d(yle.I.o());
        ule uleVar = this.b;
        int f = so2.f(0.75f, d, c);
        int u0 = nm.B(f) > 0.721f ? yle.u0(yle.p6, uleVar) : yle.a(0.08f, -0.08f, f);
        this.c = u0;
        this.d = nm.B(u0) > 0.721f ? -16777216 : -1;
        this.c = so2.f(this.e, this.c, 603979776);
        this.d = so2.f(this.e, this.d, -1);
    }
}
