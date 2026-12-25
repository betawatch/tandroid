// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class dqd extends yv2 {
    public final nj0 k;

    public dqd(nj0 nj0Var) {
        this.k = nj0Var;
    }

    public void A(lbc lbcVar) {
        n(new mv6(lbcVar, (byte) 0));
    }

    public void B() {
        y(null, this.k);
    }

    @Override // nj0
    public boolean a(d67 d67Var) {
        return this.k.a(d67Var);
    }

    @Override // nj0
    public lbc h() {
        return this.k.h();
    }

    @Override // nj0
    public final d67 i() {
        return this.k.i();
    }

    @Override // nj0
    public boolean j() {
        return this.k.j();
    }

    @Override // nj0
    public final void m(kmc kmcVar) {
        this.j = swc.r(null);
        B();
    }

    @Override // nj0
    public void t(d67 d67Var) {
        this.k.t(d67Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yv2
    public final qc7 u(Integer num, qc7 qc7Var) {
        return z(qc7Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yv2
    public final long v(long j, Integer num) {
        return j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yv2
    public final int w(int i, Integer num) {
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yv2
    public final void x(Integer num, nj0 nj0Var, lbc lbcVar) {
        A(lbcVar);
    }

    public qc7 z(qc7 qc7Var) {
        return qc7Var;
    }
}
