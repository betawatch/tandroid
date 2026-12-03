// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class aad extends xs2 {
    public final ph0 k;

    public aad(ph0 ph0Var) {
        this.k = ph0Var;
    }

    public void A(wxb wxbVar) {
        n(new cm6(wxbVar, (byte) 0));
    }

    public void B() {
        y(null, this.k);
    }

    @Override // ph0
    public boolean a(bx6 bx6Var) {
        return this.k.a(bx6Var);
    }

    @Override // ph0
    public wxb h() {
        return this.k.h();
    }

    @Override // ph0
    public final bx6 i() {
        return this.k.i();
    }

    @Override // ph0
    public boolean j() {
        return this.k.j();
    }

    @Override // ph0
    public final void m(s8c s8cVar) {
        this.j = gic.q(null);
        B();
    }

    @Override // ph0
    public void t(bx6 bx6Var) {
        this.k.t(bx6Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // xs2
    public final r37 u(Integer num, r37 r37Var) {
        return z(r37Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // xs2
    public final long v(long j, Integer num) {
        return j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // xs2
    public final int w(int i, Integer num) {
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // xs2
    public final void x(Integer num, ph0 ph0Var, wxb wxbVar) {
        A(wxbVar);
    }

    public r37 z(r37 r37Var) {
        return r37Var;
    }
}
