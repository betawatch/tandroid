// default package

import java.util.List;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class hg7 implements ge4 {
    public final ge4 a;
    public final v5e b;

    public hg7(ge4 ge4Var, v5e v5eVar) {
        this.a = ge4Var;
        this.b = v5eVar;
    }

    @Override // ge4
    public final boolean a(int i, long j) {
        return this.a.a(i, j);
    }

    @Override // ge4
    public final void b(long j, long j2, long j3, List list, zz6[] zz6VarArr) {
        this.a.b(j, j2, j3, list, zz6VarArr);
    }

    @Override // ge4
    public final v5e c() {
        return this.b;
    }

    @Override // ge4
    public final int d() {
        return this.a.d();
    }

    @Override // ge4
    public final int e(cx4 cx4Var) {
        return this.a.u(this.b.a(cx4Var));
    }

    @Override // ge4
    public final void enable() {
        this.a.enable();
    }

    public final boolean equals(Object obj) {
        if (v(obj) && (obj instanceof hg7)) {
            return this.b.equals(((hg7) obj).b);
        }
        return false;
    }

    @Override // ge4
    public final void f() {
        this.a.f();
    }

    @Override // ge4
    public final boolean g(long j, yl2 yl2Var, List list) {
        return this.a.g(j, yl2Var, list);
    }

    @Override // ge4
    public final void h(boolean z) {
        this.a.h(z);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    @Override // ge4
    public final cx4 i(int i) {
        return this.b.d[this.a.j(i)];
    }

    @Override // ge4
    public final int j(int i) {
        return this.a.j(i);
    }

    @Override // ge4
    public final int k(long j, List list) {
        return this.a.k(j, list);
    }

    @Override // ge4
    public final void l() {
        this.a.l();
    }

    @Override // ge4
    public final int length() {
        return this.a.length();
    }

    @Override // ge4
    public final int m() {
        return this.a.m();
    }

    @Override // ge4
    public final cx4 n() {
        return this.b.d[this.a.m()];
    }

    @Override // ge4
    public final int o() {
        return this.a.o();
    }

    @Override // ge4
    public final boolean p(int i, long j) {
        return this.a.p(i, j);
    }

    @Override // ge4
    public final void q(float f) {
        this.a.q(f);
    }

    @Override // ge4
    public final Object r() {
        return this.a.r();
    }

    @Override // ge4
    public final void s() {
        this.a.s();
    }

    @Override // ge4
    public final void t() {
        this.a.t();
    }

    @Override // ge4
    public final int u(int i) {
        return this.a.u(i);
    }

    public final boolean v(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof hg7) {
            return this.a.equals(((hg7) obj).a);
        }
        return false;
    }
}
