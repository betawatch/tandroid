// default package

import java.util.List;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class j97 implements ra4 {
    public final ra4 a;
    public final wwe b;

    public j97(ra4 ra4Var, wwe wweVar) {
        this.a = ra4Var;
        this.b = wweVar;
    }

    @Override // ra4
    public final boolean a(int i, long j) {
        return this.a.a(i, j);
    }

    @Override // ra4
    public final void b(long j, long j2, long j3, List list, bt6[] bt6VarArr) {
        this.a.b(j, j2, j3, list, bt6VarArr);
    }

    @Override // ra4
    public final wwe c() {
        return this.b;
    }

    @Override // ra4
    public final int d() {
        return this.a.d();
    }

    @Override // ra4
    public final int e(dt4 dt4Var) {
        return this.a.u(this.b.a(dt4Var));
    }

    @Override // ra4
    public final void enable() {
        this.a.enable();
    }

    public final boolean equals(Object obj) {
        if (v(obj) && (obj instanceof j97)) {
            return this.b.equals(((j97) obj).b);
        }
        return false;
    }

    @Override // ra4
    public final void f() {
        this.a.f();
    }

    @Override // ra4
    public final boolean g(long j, lj2 lj2Var, List list) {
        return this.a.g(j, lj2Var, list);
    }

    @Override // ra4
    public final void h(boolean z) {
        this.a.h(z);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    @Override // ra4
    public final dt4 i(int i) {
        return this.b.d[this.a.j(i)];
    }

    @Override // ra4
    public final int j(int i) {
        return this.a.j(i);
    }

    @Override // ra4
    public final int k(long j, List list) {
        return this.a.k(j, list);
    }

    @Override // ra4
    public final void l() {
        this.a.l();
    }

    @Override // ra4
    public final int length() {
        return this.a.length();
    }

    @Override // ra4
    public final int m() {
        return this.a.m();
    }

    @Override // ra4
    public final dt4 n() {
        return this.b.d[this.a.m()];
    }

    @Override // ra4
    public final int o() {
        return this.a.o();
    }

    @Override // ra4
    public final boolean p(int i, long j) {
        return this.a.p(i, j);
    }

    @Override // ra4
    public final void q(float f) {
        this.a.q(f);
    }

    @Override // ra4
    public final Object r() {
        return this.a.r();
    }

    @Override // ra4
    public final void s() {
        this.a.s();
    }

    @Override // ra4
    public final void t() {
        this.a.t();
    }

    @Override // ra4
    public final int u(int i) {
        return this.a.u(i);
    }

    public final boolean v(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof j97) {
            return this.a.equals(((j97) obj).a);
        }
        return false;
    }
}
