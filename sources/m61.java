// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class m61 implements vmc {
    public final int a;
    public final ix4 b;
    public final lv3 c = new lv3();
    public ix4 d;
    public vmc e;
    public long f;

    public m61(int i, int i2, ix4 ix4Var) {
        this.a = i2;
        this.b = ix4Var;
    }

    @Override // vmc
    public final void a(long j, int i, int i2, int i3, umc umcVar) {
        long j2 = this.f;
        if (j2 != -9223372036854775807L && j >= j2) {
            this.e = this.c;
        }
        vmc vmcVar = this.e;
        String str = ayc.a;
        vmcVar.a(j, i, i2, i3, umcVar);
    }

    @Override // vmc
    public final void b(ye8 ye8Var, int i, int i2) {
        vmc vmcVar = this.e;
        String str = ayc.a;
        vmcVar.e(i, ye8Var);
    }

    @Override // vmc
    public final int c(ec3 ec3Var, int i, boolean z) {
        vmc vmcVar = this.e;
        String str = ayc.a;
        return vmcVar.f(ec3Var, i, z);
    }

    @Override // vmc
    public final /* synthetic */ void e(int i, ye8 ye8Var) {
        xyb.e(this, ye8Var, i);
    }

    @Override // vmc
    public final int f(ec3 ec3Var, int i, boolean z) {
        return c(ec3Var, i, z);
    }

    @Override // vmc
    public final void g(ix4 ix4Var) {
        ix4 ix4Var2 = this.b;
        if (ix4Var2 != null) {
            ix4Var = ix4Var.e(ix4Var2);
        }
        this.d = ix4Var;
        vmc vmcVar = this.e;
        String str = ayc.a;
        vmcVar.g(ix4Var);
    }

    @Override // vmc
    public final void d(long j) {
    }
}
