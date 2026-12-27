// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class raf extends sv2 {
    public final kj0 k;

    public raf(kj0 kj0Var) {
        this.k = kj0Var;
    }

    public void A(awd awdVar) {
        n(new iv6(awdVar, (byte) 0));
    }

    public void B() {
        y(null, this.k);
    }

    @Override // kj0
    public boolean a(l67 l67Var) {
        return this.k.a(l67Var);
    }

    @Override // kj0
    public awd h() {
        return this.k.h();
    }

    @Override // kj0
    public final l67 i() {
        return this.k.i();
    }

    @Override // kj0
    public boolean j() {
        return this.k.j();
    }

    @Override // kj0
    public final void m(w6e w6eVar) {
        this.j = ghe.r(null);
        B();
    }

    @Override // kj0
    public void t(l67 l67Var) {
        this.k.t(l67Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // sv2
    public final xc7 u(Integer num, xc7 xc7Var) {
        return z(xc7Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // sv2
    public final long v(long j, Integer num) {
        return j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // sv2
    public final int w(int i, Integer num) {
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // sv2
    public final void x(Integer num, kj0 kj0Var, awd awdVar) {
        A(awdVar);
    }

    public xc7 z(xc7 xc7Var) {
        return xc7Var;
    }
}
