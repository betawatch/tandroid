// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class v41 implements fcc {
    public final int a;
    public final is4 b;
    public final pr3 c = new pr3();
    public is4 d;
    public fcc e;
    public long f;

    public v41(int i, int i2, is4 is4Var) {
        this.a = i2;
        this.b = is4Var;
    }

    @Override // fcc
    public final void a(long j, int i, int i2, int i3, ecc eccVar) {
        long j2 = this.f;
        if (j2 != -9223372036854775807L && j >= j2) {
            this.e = this.c;
        }
        fcc fccVar = this.e;
        String str = pmc.a;
        fccVar.a(j, i, i2, i3, eccVar);
    }

    @Override // fcc
    public final void b(t68 t68Var, int i, int i2) {
        fcc fccVar = this.e;
        String str = pmc.a;
        fccVar.e(i, t68Var);
    }

    @Override // fcc
    public final int c(u93 u93Var, int i, boolean z) {
        fcc fccVar = this.e;
        String str = pmc.a;
        return fccVar.f(u93Var, i, z);
    }

    @Override // fcc
    public final /* synthetic */ void e(int i, t68 t68Var) {
        l4c.b(this, t68Var, i);
    }

    @Override // fcc
    public final int f(u93 u93Var, int i, boolean z) {
        return c(u93Var, i, z);
    }

    @Override // fcc
    public final void g(is4 is4Var) {
        is4 is4Var2 = this.b;
        if (is4Var2 != null) {
            is4Var = is4Var.d(is4Var2);
        }
        this.d = is4Var;
        fcc fccVar = this.e;
        String str = pmc.a;
        fccVar.g(is4Var);
    }

    @Override // fcc
    public final void d(long j) {
    }
}
