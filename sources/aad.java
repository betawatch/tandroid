// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public abstract class aad extends ys2 {
    public final qh0 k;

    public aad(qh0 qh0Var) {
        this.k = qh0Var;
    }

    public void A(wxb wxbVar) {
        n(new em6(wxbVar, (byte) 0));
    }

    public void B() {
        y(null, this.k);
    }

    @Override // qh0
    public boolean a(dx6 dx6Var) {
        return this.k.a(dx6Var);
    }

    @Override // qh0
    public wxb h() {
        return this.k.h();
    }

    @Override // qh0
    public final dx6 i() {
        return this.k.i();
    }

    @Override // qh0
    public boolean j() {
        return this.k.j();
    }

    @Override // qh0
    public final void m(t8c t8cVar) {
        this.j = hic.q(null);
        B();
    }

    @Override // qh0
    public void t(dx6 dx6Var) {
        this.k.t(dx6Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ys2
    public final t37 u(Integer num, t37 t37Var) {
        return z(t37Var);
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
    public final void x(Integer num, qh0 qh0Var, wxb wxbVar) {
        A(wxbVar);
    }

    public t37 z(t37 t37Var) {
        return t37Var;
    }
}
