// default package

import java.util.List;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class d57 implements h84 {
    public final h84 a;
    public final u4c b;

    public d57(h84 h84Var, u4c u4cVar) {
        this.a = h84Var;
        this.b = u4cVar;
    }

    @Override // h84
    public final boolean a(int i, long j) {
        return this.a.a(i, j);
    }

    @Override // h84
    public final void b(long j, long j2, long j3, List list, eo6[] eo6VarArr) {
        this.a.b(j, j2, j3, list, eo6VarArr);
    }

    @Override // h84
    public final u4c c() {
        return this.b;
    }

    @Override // h84
    public final int d() {
        return this.a.d();
    }

    @Override // h84
    public final int e(np4 np4Var) {
        return this.a.u(this.b.a(np4Var));
    }

    @Override // h84
    public final void enable() {
        this.a.enable();
    }

    public final boolean equals(Object obj) {
        if (v(obj) && (obj instanceof d57)) {
            return this.b.equals(((d57) obj).b);
        }
        return false;
    }

    @Override // h84
    public final void f() {
        this.a.f();
    }

    @Override // h84
    public final boolean g(long j, yi2 yi2Var, List list) {
        return this.a.g(j, yi2Var, list);
    }

    @Override // h84
    public final void h(boolean z) {
        this.a.h(z);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    @Override // h84
    public final np4 i(int i) {
        return this.b.d[this.a.j(i)];
    }

    @Override // h84
    public final int j(int i) {
        return this.a.j(i);
    }

    @Override // h84
    public final int k(long j, List list) {
        return this.a.k(j, list);
    }

    @Override // h84
    public final void l() {
        this.a.l();
    }

    @Override // h84
    public final int length() {
        return this.a.length();
    }

    @Override // h84
    public final int m() {
        return this.a.m();
    }

    @Override // h84
    public final np4 n() {
        return this.b.d[this.a.m()];
    }

    @Override // h84
    public final int o() {
        return this.a.o();
    }

    @Override // h84
    public final boolean p(int i, long j) {
        return this.a.p(i, j);
    }

    @Override // h84
    public final void q(float f) {
        this.a.q(f);
    }

    @Override // h84
    public final Object r() {
        return this.a.r();
    }

    @Override // h84
    public final void s() {
        this.a.s();
    }

    @Override // h84
    public final void t() {
        this.a.t();
    }

    @Override // h84
    public final int u(int i) {
        return this.a.u(i);
    }

    public final boolean v(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof d57) {
            return this.a.equals(((d57) obj).a);
        }
        return false;
    }
}
