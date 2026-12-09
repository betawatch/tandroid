// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class ocd extends ht2 {
    public final ai0 k;

    public ocd(ai0 ai0Var) {
        this.k = ai0Var;
    }

    public void A(o0c o0cVar) {
        n(new zn6(o0cVar, (byte) 0));
    }

    public void B() {
        y(null, this.k);
    }

    @Override // ai0
    public boolean a(yy6 yy6Var) {
        return this.k.a(yy6Var);
    }

    @Override // ai0
    public o0c h() {
        return this.k.h();
    }

    @Override // ai0
    public final yy6 i() {
        return this.k.i();
    }

    @Override // ai0
    public boolean j() {
        return this.k.j();
    }

    @Override // ai0
    public final void m(hbc hbcVar) {
        this.j = wkc.q(null);
        B();
    }

    @Override // ai0
    public void t(yy6 yy6Var) {
        this.k.t(yy6Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ht2
    public final n57 u(Integer num, n57 n57Var) {
        return z(n57Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ht2
    public final long v(long j, Integer num) {
        return j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ht2
    public final int w(int i, Integer num) {
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ht2
    public final void x(Integer num, ai0 ai0Var, o0c o0cVar) {
        A(o0cVar);
    }

    public n57 z(n57 n57Var) {
        return n57Var;
    }
}
