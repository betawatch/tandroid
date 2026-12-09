// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class v41 implements jac {
    public final int a;
    public final ur4 b;
    public final zq3 c = new zq3();
    public ur4 d;
    public jac e;
    public long f;

    public v41(int i, int i2, ur4 ur4Var) {
        this.a = i2;
        this.b = ur4Var;
    }

    @Override // jac
    public final void a(long j, int i, int i2, int i3, iac iacVar) {
        long j2 = this.f;
        if (j2 != -9223372036854775807L && j >= j2) {
            this.e = this.c;
        }
        jac jacVar = this.e;
        String str = wkc.a;
        jacVar.a(j, i, i2, i3, iacVar);
    }

    @Override // jac
    public final void b(z58 z58Var, int i, int i2) {
        jac jacVar = this.e;
        String str = wkc.a;
        jacVar.e(i, z58Var);
    }

    @Override // jac
    public final int c(i93 i93Var, int i, boolean z) {
        jac jacVar = this.e;
        String str = wkc.a;
        return jacVar.f(i93Var, i, z);
    }

    @Override // jac
    public final /* synthetic */ void e(int i, z58 z58Var) {
        kwb.b(this, z58Var, i);
    }

    @Override // jac
    public final int f(i93 i93Var, int i, boolean z) {
        return c(i93Var, i, z);
    }

    @Override // jac
    public final void g(ur4 ur4Var) {
        ur4 ur4Var2 = this.b;
        if (ur4Var2 != null) {
            ur4Var = ur4Var.d(ur4Var2);
        }
        this.d = ur4Var;
        jac jacVar = this.e;
        String str = wkc.a;
        jacVar.g(ur4Var);
    }

    @Override // jac
    public final void d(long j) {
    }
}
