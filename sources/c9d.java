// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public abstract class c9d extends fs2 {
    public final ch0 k;

    public c9d(ch0 ch0Var) {
        this.k = ch0Var;
    }

    public void A(exb exbVar) {
        n(new il6(exbVar, (byte) 0));
    }

    public void B() {
        y(null, this.k);
    }

    @Override // ch0
    public boolean a(iw6 iw6Var) {
        return this.k.a(iw6Var);
    }

    @Override // ch0
    public exb h() {
        return this.k.h();
    }

    @Override // ch0
    public final iw6 i() {
        return this.k.i();
    }

    @Override // ch0
    public boolean j() {
        return this.k.j();
    }

    @Override // ch0
    public final void m(a8c a8cVar) {
        this.j = mhc.q(null);
        B();
    }

    @Override // ch0
    public void t(iw6 iw6Var) {
        this.k.t(iw6Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // fs2
    public final y27 u(Integer num, y27 y27Var) {
        return z(y27Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // fs2
    public final long v(long j, Integer num) {
        return j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // fs2
    public final int w(int i, Integer num) {
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // fs2
    public final void x(Integer num, ch0 ch0Var, exb exbVar) {
        A(exbVar);
    }

    public y27 z(y27 y27Var) {
        return y27Var;
    }
}
