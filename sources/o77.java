// default package

import java.util.List;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class o77 implements f94 {
    public final f94 a;
    public final f9c b;

    public o77(f94 f94Var, f9c f9cVar) {
        this.a = f94Var;
        this.b = f9cVar;
    }

    @Override // f94
    public final boolean a(int i, long j) {
        return this.a.a(i, j);
    }

    @Override // f94
    public final void b(long j, long j2, long j3, List list, rq6[] rq6VarArr) {
        this.a.b(j, j2, j3, list, rq6VarArr);
    }

    @Override // f94
    public final f9c c() {
        return this.b;
    }

    @Override // f94
    public final int d() {
        return this.a.d();
    }

    @Override // f94
    public final int e(mr4 mr4Var) {
        return this.a.u(this.b.a(mr4Var));
    }

    @Override // f94
    public final void enable() {
        this.a.enable();
    }

    public final boolean equals(Object obj) {
        if (v(obj) && (obj instanceof o77)) {
            return this.b.equals(((o77) obj).b);
        }
        return false;
    }

    @Override // f94
    public final void f() {
        this.a.f();
    }

    @Override // f94
    public final boolean g(long j, gj2 gj2Var, List list) {
        return this.a.g(j, gj2Var, list);
    }

    @Override // f94
    public final void h(boolean z) {
        this.a.h(z);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    @Override // f94
    public final mr4 i(int i) {
        return this.b.d[this.a.j(i)];
    }

    @Override // f94
    public final int j(int i) {
        return this.a.j(i);
    }

    @Override // f94
    public final int k(long j, List list) {
        return this.a.k(j, list);
    }

    @Override // f94
    public final void l() {
        this.a.l();
    }

    @Override // f94
    public final int length() {
        return this.a.length();
    }

    @Override // f94
    public final int m() {
        return this.a.m();
    }

    @Override // f94
    public final mr4 n() {
        return this.b.d[this.a.m()];
    }

    @Override // f94
    public final int o() {
        return this.a.o();
    }

    @Override // f94
    public final boolean p(int i, long j) {
        return this.a.p(i, j);
    }

    @Override // f94
    public final void q(float f) {
        this.a.q(f);
    }

    @Override // f94
    public final Object r() {
        return this.a.r();
    }

    @Override // f94
    public final void s() {
        this.a.s();
    }

    @Override // f94
    public final void t() {
        this.a.t();
    }

    @Override // f94
    public final int u(int i) {
        return this.a.u(i);
    }

    public final boolean v(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof o77) {
            return this.a.equals(((o77) obj).a);
        }
        return false;
    }
}
