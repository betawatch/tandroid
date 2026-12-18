// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class m51 implements rkc {
    public final int a;
    public final ew4 b;
    public final eu3 c = new eu3();
    public ew4 d;
    public rkc e;
    public long f;

    public m51(int i, int i2, ew4 ew4Var) {
        this.a = i2;
        this.b = ew4Var;
    }

    @Override // rkc
    public final void a(long j, int i, int i2, int i3, qkc qkcVar) {
        long j2 = this.f;
        if (j2 != -9223372036854775807L && j >= j2) {
            this.e = this.c;
        }
        rkc rkcVar = this.e;
        String str = ovc.a;
        rkcVar.a(j, i, i2, i3, qkcVar);
    }

    @Override // rkc
    public final void b(jd8 jd8Var, int i, int i2) {
        rkc rkcVar = this.e;
        String str = ovc.a;
        rkcVar.e(i, jd8Var);
    }

    @Override // rkc
    public final int c(ab3 ab3Var, int i, boolean z) {
        rkc rkcVar = this.e;
        String str = ovc.a;
        return rkcVar.f(ab3Var, i, z);
    }

    @Override // rkc
    public final /* synthetic */ void e(int i, jd8 jd8Var) {
        cyb.d(this, jd8Var, i);
    }

    @Override // rkc
    public final int f(ab3 ab3Var, int i, boolean z) {
        return c(ab3Var, i, z);
    }

    @Override // rkc
    public final void g(ew4 ew4Var) {
        ew4 ew4Var2 = this.b;
        if (ew4Var2 != null) {
            ew4Var = ew4Var.e(ew4Var2);
        }
        this.d = ew4Var;
        rkc rkcVar = this.e;
        String str = ovc.a;
        rkcVar.g(ew4Var);
    }

    @Override // rkc
    public final void d(long j) {
    }
}
