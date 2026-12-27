// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class c9f extends rv2 {
    public final kj0 k;

    public c9f(kj0 kj0Var) {
        this.k = kj0Var;
    }

    public void A(nud nudVar) {
        n(new gv6(nudVar, (byte) 0));
    }

    public void B() {
        y(null, this.k);
    }

    @Override // kj0
    public boolean a(x57 x57Var) {
        return this.k.a(x57Var);
    }

    @Override // kj0
    public nud h() {
        return this.k.h();
    }

    @Override // kj0
    public final x57 i() {
        return this.k.i();
    }

    @Override // kj0
    public boolean j() {
        return this.k.j();
    }

    @Override // kj0
    public final void m(k5e k5eVar) {
        this.j = ufe.r(null);
        B();
    }

    @Override // kj0
    public void t(x57 x57Var) {
        this.k.t(x57Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // rv2
    public final jc7 u(Integer num, jc7 jc7Var) {
        return z(jc7Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // rv2
    public final long v(long j, Integer num) {
        return j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // rv2
    public final int w(int i, Integer num) {
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // rv2
    public final void x(Integer num, kj0 kj0Var, nud nudVar) {
        A(nudVar);
    }

    public jc7 z(jc7 jc7Var) {
        return jc7Var;
    }
}
