// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class ied extends st2 {
    public final bi0 k;

    public ied(bi0 bi0Var) {
        this.k = bi0Var;
    }

    public void A(h2c h2cVar) {
        n(new wo6(h2cVar, (byte) 0));
    }

    public void B() {
        y(null, this.k);
    }

    @Override // bi0
    public boolean a(kz6 kz6Var) {
        return this.k.a(kz6Var);
    }

    @Override // bi0
    public h2c h() {
        return this.k.h();
    }

    @Override // bi0
    public final kz6 i() {
        return this.k.i();
    }

    @Override // bi0
    public boolean j() {
        return this.k.j();
    }

    @Override // bi0
    public final void m(bdc bdcVar) {
        this.j = nmc.q(null);
        B();
    }

    @Override // bi0
    public void t(kz6 kz6Var) {
        this.k.t(kz6Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // st2
    public final z57 u(Integer num, z57 z57Var) {
        return z(z57Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // st2
    public final long v(long j, Integer num) {
        return j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // st2
    public final int w(int i, Integer num) {
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // st2
    public final void x(Integer num, bi0 bi0Var, h2c h2cVar) {
        A(h2cVar);
    }

    public z57 z(z57 z57Var) {
        return z57Var;
    }
}
