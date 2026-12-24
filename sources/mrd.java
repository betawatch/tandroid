// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class mrd extends aw2 {
    public final nj0 k;

    public mrd(nj0 nj0Var) {
        this.k = nj0Var;
    }

    public void A(wcc wccVar) {
        n(new pv6(wccVar, (byte) 0));
    }

    public void B() {
        y(null, this.k);
    }

    @Override // nj0
    public boolean a(s67 s67Var) {
        return this.k.a(s67Var);
    }

    @Override // nj0
    public wcc h() {
        return this.k.h();
    }

    @Override // nj0
    public final s67 i() {
        return this.k.i();
    }

    @Override // nj0
    public boolean j() {
        return this.k.j();
    }

    @Override // nj0
    public final void m(snc sncVar) {
        this.j = ayc.r(null);
        B();
    }

    @Override // nj0
    public void t(s67 s67Var) {
        this.k.t(s67Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // aw2
    public final fd7 u(Integer num, fd7 fd7Var) {
        return z(fd7Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // aw2
    public final long v(long j, Integer num) {
        return j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // aw2
    public final int w(int i, Integer num) {
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // aw2
    public final void x(Integer num, nj0 nj0Var, wcc wccVar) {
        A(wccVar);
    }

    public fd7 z(fd7 fd7Var) {
        return fd7Var;
    }
}
