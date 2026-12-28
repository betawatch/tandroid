// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class b1g extends dt2 {
    public final ri0 k;

    public b1g(ri0 ri0Var) {
        this.k = ri0Var;
    }

    public void A(cne cneVar) {
        n(new ap6(cneVar, (byte) 0));
    }

    public void B() {
        y(null, this.k);
    }

    @Override // ri0
    public boolean a(nz6 nz6Var) {
        return this.k.a(nz6Var);
    }

    @Override // ri0
    public cne h() {
        return this.k.h();
    }

    @Override // ri0
    public final nz6 i() {
        return this.k.i();
    }

    @Override // ri0
    public boolean j() {
        return this.k.j();
    }

    @Override // ri0
    public final void m(yxe yxeVar) {
        this.j = t7f.r(null);
        B();
    }

    @Override // ri0
    public void t(nz6 nz6Var) {
        this.k.t(nz6Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // dt2
    public final a67 u(Integer num, a67 a67Var) {
        return z(a67Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // dt2
    public final long v(long j, Integer num) {
        return j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // dt2
    public final int w(int i, Integer num) {
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // dt2
    public final void x(Integer num, ri0 ri0Var, cne cneVar) {
        A(cneVar);
    }

    public a67 z(a67 a67Var) {
        return a67Var;
    }
}
