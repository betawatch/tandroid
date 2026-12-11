// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class gcd extends gt2 {
    public final bi0 k;

    public gcd(bi0 bi0Var) {
        this.k = bi0Var;
    }

    public void A(j0c j0cVar) {
        n(new yn6(j0cVar, (byte) 0));
    }

    public void B() {
        y(null, this.k);
    }

    @Override // bi0
    public boolean a(my6 my6Var) {
        return this.k.a(my6Var);
    }

    @Override // bi0
    public j0c h() {
        return this.k.h();
    }

    @Override // bi0
    public final my6 i() {
        return this.k.i();
    }

    @Override // bi0
    public boolean j() {
        return this.k.j();
    }

    @Override // bi0
    public final void m(bbc bbcVar) {
        this.j = nkc.q(null);
        B();
    }

    @Override // bi0
    public void t(my6 my6Var) {
        this.k.t(my6Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // gt2
    public final b57 u(Integer num, b57 b57Var) {
        return z(b57Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // gt2
    public final long v(long j, Integer num) {
        return j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // gt2
    public final int w(int i, Integer num) {
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // gt2
    public final void x(Integer num, bi0 bi0Var, j0c j0cVar) {
        A(j0cVar);
    }

    public b57 z(b57 b57Var) {
        return b57Var;
    }
}
