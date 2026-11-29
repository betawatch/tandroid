// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class s6d extends is2 {
    public final sh0 k;

    public s6d(sh0 sh0Var) {
        this.k = sh0Var;
    }

    public void A(cvb cvbVar) {
        n(new ck6(cvbVar, (byte) 0));
    }

    public void B() {
        y(null, this.k);
    }

    @Override // sh0
    public boolean a(dv6 dv6Var) {
        return this.k.a(dv6Var);
    }

    @Override // sh0
    public cvb h() {
        return this.k.h();
    }

    @Override // sh0
    public final dv6 i() {
        return this.k.i();
    }

    @Override // sh0
    public boolean j() {
        return this.k.j();
    }

    @Override // sh0
    public final void m(w5c w5cVar) {
        this.j = ifc.q(null);
        B();
    }

    @Override // sh0
    public void t(dv6 dv6Var) {
        this.k.t(dv6Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // is2
    public final s17 u(Integer num, s17 s17Var) {
        return z(s17Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // is2
    public final long v(long j, Integer num) {
        return j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // is2
    public final int w(int i, Integer num) {
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // is2
    public final void x(Integer num, sh0 sh0Var, cvb cvbVar) {
        A(cvbVar);
    }

    public s17 z(s17 s17Var) {
        return s17Var;
    }
}
