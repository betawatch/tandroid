// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class b9d extends fs2 {
    public final ch0 k;

    public b9d(ch0 ch0Var) {
        this.k = ch0Var;
    }

    public void A(cxb cxbVar) {
        n(new jl6(cxbVar, (byte) 0));
    }

    public void B() {
        y(null, this.k);
    }

    @Override // ch0
    public boolean a(jw6 jw6Var) {
        return this.k.a(jw6Var);
    }

    @Override // ch0
    public cxb h() {
        return this.k.h();
    }

    @Override // ch0
    public final jw6 i() {
        return this.k.i();
    }

    @Override // ch0
    public boolean j() {
        return this.k.j();
    }

    @Override // ch0
    public final void m(y7c y7cVar) {
        this.j = jhc.q(null);
        B();
    }

    @Override // ch0
    public void t(jw6 jw6Var) {
        this.k.t(jw6Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // fs2
    public final z27 u(Integer num, z27 z27Var) {
        return z(z27Var);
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
    public final void x(Integer num, ch0 ch0Var, cxb cxbVar) {
        A(cxbVar);
    }

    public z27 z(z27 z27Var) {
        return z27Var;
    }
}
