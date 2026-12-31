// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class lcg extends or2 {
    public final li0 k;

    public lcg(li0 li0Var) {
        this.k = li0Var;
    }

    public void A(zye zyeVar) {
        n(new em6(zyeVar, (byte) 0));
    }

    public void B() {
        y(null, this.k);
    }

    @Override // li0
    public boolean a(ww6 ww6Var) {
        return this.k.a(ww6Var);
    }

    @Override // li0
    public zye h() {
        return this.k.h();
    }

    @Override // li0
    public final ww6 i() {
        return this.k.i();
    }

    @Override // li0
    public boolean j() {
        return this.k.j();
    }

    @Override // li0
    public final void m(l9f l9fVar) {
        this.j = pjf.r(null);
        B();
    }

    @Override // li0
    public void t(ww6 ww6Var) {
        this.k.t(ww6Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // or2
    public final k37 u(Integer num, k37 k37Var) {
        return z(k37Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // or2
    public final long v(long j, Integer num) {
        return j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // or2
    public final int w(int i, Integer num) {
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // or2
    public final void x(Integer num, li0 li0Var, zye zyeVar) {
        A(zyeVar);
    }

    public k37 z(k37 k37Var) {
        return k37Var;
    }
}
