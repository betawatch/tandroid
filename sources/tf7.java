// default package

import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class tf7 implements fe4 {
    public final fe4 a;
    public final i4e b;

    public tf7(fe4 fe4Var, i4e i4eVar) {
        this.a = fe4Var;
        this.b = i4eVar;
    }

    @Override // fe4
    public final boolean a(int i, long j) {
        return this.a.a(i, j);
    }

    @Override // fe4
    public final void b(long j, long j2, long j3, List list, lz6[] lz6VarArr) {
        this.a.b(j, j2, j3, list, lz6VarArr);
    }

    @Override // fe4
    public final i4e c() {
        return this.b;
    }

    @Override // fe4
    public final int d() {
        return this.a.d();
    }

    @Override // fe4
    public final int e(bx4 bx4Var) {
        return this.a.u(this.b.a(bx4Var));
    }

    @Override // fe4
    public final void enable() {
        this.a.enable();
    }

    public final boolean equals(Object obj) {
        if (v(obj) && (obj instanceof tf7)) {
            return this.b.equals(((tf7) obj).b);
        }
        return false;
    }

    @Override // fe4
    public final void f() {
        this.a.f();
    }

    @Override // fe4
    public final boolean g(long j, xl2 xl2Var, List list) {
        return this.a.g(j, xl2Var, list);
    }

    @Override // fe4
    public final void h(boolean z) {
        this.a.h(z);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    @Override // fe4
    public final bx4 i(int i) {
        return this.b.d[this.a.j(i)];
    }

    @Override // fe4
    public final int j(int i) {
        return this.a.j(i);
    }

    @Override // fe4
    public final int k(long j, List list) {
        return this.a.k(j, list);
    }

    @Override // fe4
    public final void l() {
        this.a.l();
    }

    @Override // fe4
    public final int length() {
        return this.a.length();
    }

    @Override // fe4
    public final int m() {
        return this.a.m();
    }

    @Override // fe4
    public final bx4 n() {
        return this.b.d[this.a.m()];
    }

    @Override // fe4
    public final int o() {
        return this.a.o();
    }

    @Override // fe4
    public final boolean p(int i, long j) {
        return this.a.p(i, j);
    }

    @Override // fe4
    public final void q(float f) {
        this.a.q(f);
    }

    @Override // fe4
    public final Object r() {
        return this.a.r();
    }

    @Override // fe4
    public final void s() {
        this.a.s();
    }

    @Override // fe4
    public final void t() {
        this.a.t();
    }

    @Override // fe4
    public final int u(int i) {
        return this.a.u(i);
    }

    public final boolean v(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof tf7) {
            return this.a.equals(((tf7) obj).a);
        }
        return false;
    }
}
