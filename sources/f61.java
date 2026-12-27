// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class f61 implements m4e {
    public final int a;
    public final bx4 b;
    public final ev3 c = new ev3();
    public bx4 d;
    public m4e e;
    public long f;

    public f61(int i, int i2, bx4 bx4Var) {
        this.a = i2;
        this.b = bx4Var;
    }

    @Override // m4e
    public final void a(long j, int i, int i2, int i3, l4e l4eVar) {
        long j2 = this.f;
        if (j2 != -9223372036854775807L && j >= j2) {
            this.e = this.c;
        }
        m4e m4eVar = this.e;
        String str = ufe.a;
        m4eVar.a(j, i, i2, i3, l4eVar);
    }

    @Override // m4e
    public final void b(td8 td8Var, int i, int i2) {
        m4e m4eVar = this.e;
        String str = ufe.a;
        m4eVar.e(i, td8Var);
    }

    @Override // m4e
    public final int c(vb3 vb3Var, int i, boolean z) {
        m4e m4eVar = this.e;
        String str = ufe.a;
        return m4eVar.f(vb3Var, i, z);
    }

    @Override // m4e
    public final /* synthetic */ void e(int i, td8 td8Var) {
        uwb.e(this, td8Var, i);
    }

    @Override // m4e
    public final int f(vb3 vb3Var, int i, boolean z) {
        return c(vb3Var, i, z);
    }

    @Override // m4e
    public final void g(bx4 bx4Var) {
        bx4 bx4Var2 = this.b;
        if (bx4Var2 != null) {
            bx4Var = bx4Var.e(bx4Var2);
        }
        this.d = bx4Var;
        m4e m4eVar = this.e;
        String str = ufe.a;
        m4eVar.g(bx4Var);
    }

    @Override // m4e
    public final void d(long j) {
    }
}
