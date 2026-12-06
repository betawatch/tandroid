// default package

import java.util.List;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class dt2 implements nfa {
    public final nfa a;
    public final ys5 b;

    public dt2(nfa nfaVar, List list) {
        this.a = nfaVar;
        this.b = ys5.q(list);
    }

    @Override // nfa
    public final boolean e() {
        return this.a.e();
    }

    @Override // nfa
    public final long g() {
        return this.a.g();
    }

    @Override // nfa
    public final boolean r(nf6 nf6Var) {
        return this.a.r(nf6Var);
    }

    @Override // nfa
    public final long s() {
        return this.a.s();
    }

    @Override // nfa
    public final void t(long j) {
        this.a.t(j);
    }
}
