// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class med extends st2 {
    public final bi0 k;

    public med(bi0 bi0Var) {
        this.k = bi0Var;
    }

    public void A(l2c l2cVar) {
        n(new zo6(l2cVar, (byte) 0));
    }

    public void B() {
        y(null, this.k);
    }

    @Override // bi0
    public boolean a(nz6 nz6Var) {
        return this.k.a(nz6Var);
    }

    @Override // bi0
    public l2c h() {
        return this.k.h();
    }

    @Override // bi0
    public final nz6 i() {
        return this.k.i();
    }

    @Override // bi0
    public boolean j() {
        return this.k.j();
    }

    @Override // bi0
    public final void m(fdc fdcVar) {
        this.j = smc.q(null);
        B();
    }

    @Override // bi0
    public void t(nz6 nz6Var) {
        this.k.t(nz6Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // st2
    public final c67 u(Integer num, c67 c67Var) {
        return z(c67Var);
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
    public final void x(Integer num, bi0 bi0Var, l2c l2cVar) {
        A(l2cVar);
    }

    public c67 z(c67 c67Var) {
        return c67Var;
    }
}
