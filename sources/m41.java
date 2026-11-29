// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class m41 implements y4c {
    public final int a;
    public final np4 b;
    public final wp3 c = new wp3();
    public np4 d;
    public y4c e;
    public long f;

    public m41(int i, int i2, np4 np4Var) {
        this.a = i2;
        this.b = np4Var;
    }

    @Override // y4c
    public final void a(long j, int i, int i2, int i3, x4c x4cVar) {
        long j2 = this.f;
        if (j2 != -9223372036854775807L && j >= j2) {
            this.e = this.c;
        }
        y4c y4cVar = this.e;
        String str = ifc.a;
        y4cVar.a(j, i, i2, i3, x4cVar);
    }

    @Override // y4c
    public final void b(n08 n08Var, int i, int i2) {
        y4c y4cVar = this.e;
        String str = ifc.a;
        y4cVar.e(i, n08Var);
    }

    @Override // y4c
    public final int c(h83 h83Var, int i, boolean z) {
        y4c y4cVar = this.e;
        String str = ifc.a;
        return y4cVar.f(h83Var, i, z);
    }

    @Override // y4c
    public final /* synthetic */ void e(int i, n08 n08Var) {
        yqb.b(this, n08Var, i);
    }

    @Override // y4c
    public final int f(h83 h83Var, int i, boolean z) {
        return c(h83Var, i, z);
    }

    @Override // y4c
    public final void g(np4 np4Var) {
        np4 np4Var2 = this.b;
        if (np4Var2 != null) {
            np4Var = np4Var.d(np4Var2);
        }
        this.d = np4Var;
        y4c y4cVar = this.e;
        String str = ifc.a;
        y4cVar.g(np4Var);
    }

    @Override // y4c
    public final void d(long j) {
    }
}
