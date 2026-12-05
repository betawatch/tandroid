// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class pbd extends ys2 {
    public final qh0 k;

    public pbd(qh0 qh0Var) {
        this.k = qh0Var;
    }

    public void A(nzb nzbVar) {
        n(new om6(nzbVar, (byte) 0));
    }

    public void B() {
        y(null, this.k);
    }

    @Override // qh0
    public boolean a(nx6 nx6Var) {
        return this.k.a(nx6Var);
    }

    @Override // qh0
    public nzb h() {
        return this.k.h();
    }

    @Override // qh0
    public final nx6 i() {
        return this.k.i();
    }

    @Override // qh0
    public boolean j() {
        return this.k.j();
    }

    @Override // qh0
    public final void m(hac hacVar) {
        this.j = wjc.q(null);
        B();
    }

    @Override // qh0
    public void t(nx6 nx6Var) {
        this.k.t(nx6Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ys2
    public final d47 u(Integer num, d47 d47Var) {
        return z(d47Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ys2
    public final long v(long j, Integer num) {
        return j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ys2
    public final int w(int i, Integer num) {
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ys2
    public final void x(Integer num, qh0 qh0Var, nzb nzbVar) {
        A(nzbVar);
    }

    public d47 z(d47 d47Var) {
        return d47Var;
    }
}
