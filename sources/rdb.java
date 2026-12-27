// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class rdb {
    public mp7 a;
    public bqd b;
    public int c;
    public int d;
    public float e;

    public final void a(mp7 mp7Var) {
        this.a = mp7Var;
        if (mp7Var == null) {
            this.c = fqd.u0(fqd.u8, this.b);
            this.d = fqd.u0(fqd.m8, this.b);
            this.c = fr2.f(this.e, this.c, 603979776);
            this.d = fr2.f(this.e, this.d, -1);
            return;
        }
        int c = mp7Var.c(fqd.I.o());
        int d = mp7Var.d(fqd.I.o());
        bqd bqdVar = this.b;
        int f = fr2.f(0.75f, d, c);
        int u0 = an.B(f) > 0.721f ? fqd.u0(fqd.p6, bqdVar) : fqd.a(0.08f, -0.08f, f);
        this.c = u0;
        this.d = an.B(u0) > 0.721f ? -16777216 : -1;
        this.c = fr2.f(this.e, this.c, 603979776);
        this.d = fr2.f(this.e, this.d, -1);
    }
}
