// default package

import java.util.List;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class k97 implements ca4 {
    public final ca4 a;
    public final zbc b;

    public k97(ca4 ca4Var, zbc zbcVar) {
        this.a = ca4Var;
        this.b = zbcVar;
    }

    @Override // ca4
    public final boolean a(int i, long j) {
        return this.a.a(i, j);
    }

    @Override // ca4
    public final void b(long j, long j2, long j3, List list, ys6[] ys6VarArr) {
        this.a.b(j, j2, j3, list, ys6VarArr);
    }

    @Override // ca4
    public final zbc c() {
        return this.b;
    }

    @Override // ca4
    public final int d() {
        return this.a.d();
    }

    @Override // ca4
    public final int e(hs4 hs4Var) {
        return this.a.u(this.b.a(hs4Var));
    }

    @Override // ca4
    public final void enable() {
        this.a.enable();
    }

    public final boolean equals(Object obj) {
        if (v(obj) && (obj instanceof k97)) {
            return this.b.equals(((k97) obj).b);
        }
        return false;
    }

    @Override // ca4
    public final void f() {
        this.a.f();
    }

    @Override // ca4
    public final boolean g(long j, bk2 bk2Var, List list) {
        return this.a.g(j, bk2Var, list);
    }

    @Override // ca4
    public final void h(boolean z) {
        this.a.h(z);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    @Override // ca4
    public final hs4 i(int i) {
        return this.b.d[this.a.j(i)];
    }

    @Override // ca4
    public final int j(int i) {
        return this.a.j(i);
    }

    @Override // ca4
    public final int k(long j, List list) {
        return this.a.k(j, list);
    }

    @Override // ca4
    public final void l() {
        this.a.l();
    }

    @Override // ca4
    public final int length() {
        return this.a.length();
    }

    @Override // ca4
    public final int m() {
        return this.a.m();
    }

    @Override // ca4
    public final hs4 n() {
        return this.b.d[this.a.m()];
    }

    @Override // ca4
    public final int o() {
        return this.a.o();
    }

    @Override // ca4
    public final boolean p(int i, long j) {
        return this.a.p(i, j);
    }

    @Override // ca4
    public final void q(float f) {
        this.a.q(f);
    }

    @Override // ca4
    public final Object r() {
        return this.a.r();
    }

    @Override // ca4
    public final void s() {
        this.a.s();
    }

    @Override // ca4
    public final void t() {
        this.a.t();
    }

    @Override // ca4
    public final int u(int i) {
        return this.a.u(i);
    }

    public final boolean v(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof k97) {
            return this.a.equals(((k97) obj).a);
        }
        return false;
    }
}
