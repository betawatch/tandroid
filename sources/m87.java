// default package

import java.util.List;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class m87 implements m94 {
    public final m94 a;
    public final z9c b;

    public m87(m94 m94Var, z9c z9cVar) {
        this.a = m94Var;
        this.b = z9cVar;
    }

    @Override // m94
    public final boolean a(int i, long j) {
        return this.a.a(i, j);
    }

    @Override // m94
    public final void b(long j, long j2, long j3, List list, bs6[] bs6VarArr) {
        this.a.b(j, j2, j3, list, bs6VarArr);
    }

    @Override // m94
    public final z9c c() {
        return this.b;
    }

    @Override // m94
    public final int d() {
        return this.a.d();
    }

    @Override // m94
    public final int e(sr4 sr4Var) {
        return this.a.u(this.b.a(sr4Var));
    }

    @Override // m94
    public final void enable() {
        this.a.enable();
    }

    public final boolean equals(Object obj) {
        if (v(obj) && (obj instanceof m87)) {
            return this.b.equals(((m87) obj).b);
        }
        return false;
    }

    @Override // m94
    public final void f() {
        this.a.f();
    }

    @Override // m94
    public final boolean g(long j, pj2 pj2Var, List list) {
        return this.a.g(j, pj2Var, list);
    }

    @Override // m94
    public final void h(boolean z) {
        this.a.h(z);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    @Override // m94
    public final sr4 i(int i) {
        return this.b.d[this.a.j(i)];
    }

    @Override // m94
    public final int j(int i) {
        return this.a.j(i);
    }

    @Override // m94
    public final int k(long j, List list) {
        return this.a.k(j, list);
    }

    @Override // m94
    public final void l() {
        this.a.l();
    }

    @Override // m94
    public final int length() {
        return this.a.length();
    }

    @Override // m94
    public final int m() {
        return this.a.m();
    }

    @Override // m94
    public final sr4 n() {
        return this.b.d[this.a.m()];
    }

    @Override // m94
    public final int o() {
        return this.a.o();
    }

    @Override // m94
    public final boolean p(int i, long j) {
        return this.a.p(i, j);
    }

    @Override // m94
    public final void q(float f) {
        this.a.q(f);
    }

    @Override // m94
    public final Object r() {
        return this.a.r();
    }

    @Override // m94
    public final void s() {
        this.a.s();
    }

    @Override // m94
    public final void t() {
        this.a.t();
    }

    @Override // m94
    public final int u(int i) {
        return this.a.u(i);
    }

    public final boolean v(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof m87) {
            return this.a.equals(((m87) obj).a);
        }
        return false;
    }
}
