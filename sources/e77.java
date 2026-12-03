// default package

import java.util.List;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class e77 implements g94 {
    public final g94 a;
    public final r7c b;

    public e77(g94 g94Var, r7c r7cVar) {
        this.a = g94Var;
        this.b = r7cVar;
    }

    @Override // g94
    public final boolean a(int i, long j) {
        return this.a.a(i, j);
    }

    @Override // g94
    public final void b(long j, long j2, long j3, List list, gq6[] gq6VarArr) {
        this.a.b(j, j2, j3, list, gq6VarArr);
    }

    @Override // g94
    public final r7c c() {
        return this.b;
    }

    @Override // g94
    public final int d() {
        return this.a.d();
    }

    @Override // g94
    public final int e(er4 er4Var) {
        return this.a.u(this.b.a(er4Var));
    }

    @Override // g94
    public final void enable() {
        this.a.enable();
    }

    public final boolean equals(Object obj) {
        if (v(obj) && (obj instanceof e77)) {
            return this.b.equals(((e77) obj).b);
        }
        return false;
    }

    @Override // g94
    public final void f() {
        this.a.f();
    }

    @Override // g94
    public final boolean g(long j, hj2 hj2Var, List list) {
        return this.a.g(j, hj2Var, list);
    }

    @Override // g94
    public final void h(boolean z) {
        this.a.h(z);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    @Override // g94
    public final er4 i(int i) {
        return this.b.d[this.a.j(i)];
    }

    @Override // g94
    public final int j(int i) {
        return this.a.j(i);
    }

    @Override // g94
    public final int k(long j, List list) {
        return this.a.k(j, list);
    }

    @Override // g94
    public final void l() {
        this.a.l();
    }

    @Override // g94
    public final int length() {
        return this.a.length();
    }

    @Override // g94
    public final int m() {
        return this.a.m();
    }

    @Override // g94
    public final er4 n() {
        return this.b.d[this.a.m()];
    }

    @Override // g94
    public final int o() {
        return this.a.o();
    }

    @Override // g94
    public final boolean p(int i, long j) {
        return this.a.p(i, j);
    }

    @Override // g94
    public final void q(float f) {
        this.a.q(f);
    }

    @Override // g94
    public final Object r() {
        return this.a.r();
    }

    @Override // g94
    public final void s() {
        this.a.s();
    }

    @Override // g94
    public final void t() {
        this.a.t();
    }

    @Override // g94
    public final int u(int i) {
        return this.a.u(i);
    }

    public final boolean v(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof e77) {
            return this.a.equals(((e77) obj).a);
        }
        return false;
    }
}
