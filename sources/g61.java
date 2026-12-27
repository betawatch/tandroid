// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class g61 implements z5e {
    public final int a;
    public final cx4 b;
    public final fv3 c = new fv3();
    public cx4 d;
    public z5e e;
    public long f;

    public g61(int i, int i2, cx4 cx4Var) {
        this.a = i2;
        this.b = cx4Var;
    }

    @Override // z5e
    public final void a(long j, int i, int i2, int i3, y5e y5eVar) {
        long j2 = this.f;
        if (j2 != -9223372036854775807L && j >= j2) {
            this.e = this.c;
        }
        z5e z5eVar = this.e;
        String str = ghe.a;
        z5eVar.a(j, i, i2, i3, y5eVar);
    }

    @Override // z5e
    public final void b(te8 te8Var, int i, int i2) {
        z5e z5eVar = this.e;
        String str = ghe.a;
        z5eVar.e(i, te8Var);
    }

    @Override // z5e
    public final int c(wb3 wb3Var, int i, boolean z) {
        z5e z5eVar = this.e;
        String str = ghe.a;
        return z5eVar.f(wb3Var, i, z);
    }

    @Override // z5e
    public final /* synthetic */ void e(int i, te8 te8Var) {
        ayb.e(this, te8Var, i);
    }

    @Override // z5e
    public final int f(wb3 wb3Var, int i, boolean z) {
        return c(wb3Var, i, z);
    }

    @Override // z5e
    public final void g(cx4 cx4Var) {
        cx4 cx4Var2 = this.b;
        if (cx4Var2 != null) {
            cx4Var = cx4Var.e(cx4Var2);
        }
        this.d = cx4Var;
        z5e z5eVar = this.e;
        String str = ghe.a;
        z5eVar.g(cx4Var);
    }

    @Override // z5e
    public final void d(long j) {
    }
}
