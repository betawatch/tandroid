// default package

import java.util.List;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class df7 implements id4 {
    public final id4 a;
    public final nkc b;

    public df7(id4 id4Var, nkc nkcVar) {
        this.a = id4Var;
        this.b = nkcVar;
    }

    @Override // id4
    public final boolean a(int i, long j) {
        return this.a.a(i, j);
    }

    @Override // id4
    public final void b(long j, long j2, long j3, List list, wy6[] wy6VarArr) {
        this.a.b(j, j2, j3, list, wy6VarArr);
    }

    @Override // id4
    public final nkc c() {
        return this.b;
    }

    @Override // id4
    public final int d() {
        return this.a.d();
    }

    @Override // id4
    public final int e(ew4 ew4Var) {
        return this.a.u(this.b.a(ew4Var));
    }

    @Override // id4
    public final void enable() {
        this.a.enable();
    }

    public final boolean equals(Object obj) {
        if (v(obj) && (obj instanceof df7)) {
            return this.b.equals(((df7) obj).b);
        }
        return false;
    }

    @Override // id4
    public final void f() {
        this.a.f();
    }

    @Override // id4
    public final boolean g(long j, el2 el2Var, List list) {
        return this.a.g(j, el2Var, list);
    }

    @Override // id4
    public final void h(boolean z) {
        this.a.h(z);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    @Override // id4
    public final ew4 i(int i) {
        return this.b.d[this.a.j(i)];
    }

    @Override // id4
    public final int j(int i) {
        return this.a.j(i);
    }

    @Override // id4
    public final int k(long j, List list) {
        return this.a.k(j, list);
    }

    @Override // id4
    public final void l() {
        this.a.l();
    }

    @Override // id4
    public final int length() {
        return this.a.length();
    }

    @Override // id4
    public final int m() {
        return this.a.m();
    }

    @Override // id4
    public final ew4 n() {
        return this.b.d[this.a.m()];
    }

    @Override // id4
    public final int o() {
        return this.a.o();
    }

    @Override // id4
    public final boolean p(int i, long j) {
        return this.a.p(i, j);
    }

    @Override // id4
    public final void q(float f) {
        this.a.q(f);
    }

    @Override // id4
    public final Object r() {
        return this.a.r();
    }

    @Override // id4
    public final void s() {
        this.a.s();
    }

    @Override // id4
    public final void t() {
        this.a.t();
    }

    @Override // id4
    public final int u(int i) {
        return this.a.u(i);
    }

    public final boolean v(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof df7) {
            return this.a.equals(((df7) obj).a);
        }
        return false;
    }
}
