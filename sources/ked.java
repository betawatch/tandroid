// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class ked extends st2 {
    public final bi0 k;

    public ked(bi0 bi0Var) {
        this.k = bi0Var;
    }

    public void A(j2c j2cVar) {
        n(new xo6(j2cVar, (byte) 0));
    }

    public void B() {
        y(null, this.k);
    }

    @Override // bi0
    public boolean a(lz6 lz6Var) {
        return this.k.a(lz6Var);
    }

    @Override // bi0
    public j2c h() {
        return this.k.h();
    }

    @Override // bi0
    public final lz6 i() {
        return this.k.i();
    }

    @Override // bi0
    public boolean j() {
        return this.k.j();
    }

    @Override // bi0
    public final void m(ddc ddcVar) {
        this.j = pmc.q(null);
        B();
    }

    @Override // bi0
    public void t(lz6 lz6Var) {
        this.k.t(lz6Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // st2
    public final a67 u(Integer num, a67 a67Var) {
        return z(a67Var);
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
    public final void x(Integer num, bi0 bi0Var, j2c j2cVar) {
        A(j2cVar);
    }

    public a67 z(a67 a67Var) {
        return a67Var;
    }
}
