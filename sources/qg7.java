// default package

import java.util.List;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class qg7 implements ne4 {
    public final ne4 a;
    public final rmc b;

    public qg7(ne4 ne4Var, rmc rmcVar) {
        this.a = ne4Var;
        this.b = rmcVar;
    }

    @Override // ne4
    public final boolean a(int i, long j) {
        return this.a.a(i, j);
    }

    @Override // ne4
    public final void b(long j, long j2, long j3, List list, h07[] h07VarArr) {
        this.a.b(j, j2, j3, list, h07VarArr);
    }

    @Override // ne4
    public final rmc c() {
        return this.b;
    }

    @Override // ne4
    public final int d() {
        return this.a.d();
    }

    @Override // ne4
    public final int e(ix4 ix4Var) {
        return this.a.u(this.b.a(ix4Var));
    }

    @Override // ne4
    public final void enable() {
        this.a.enable();
    }

    public final boolean equals(Object obj) {
        if (v(obj) && (obj instanceof qg7)) {
            return this.b.equals(((qg7) obj).b);
        }
        return false;
    }

    @Override // ne4
    public final void f() {
        this.a.f();
    }

    @Override // ne4
    public final boolean g(long j, hm2 hm2Var, List list) {
        return this.a.g(j, hm2Var, list);
    }

    @Override // ne4
    public final void h(boolean z) {
        this.a.h(z);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    @Override // ne4
    public final ix4 i(int i) {
        return this.b.d[this.a.j(i)];
    }

    @Override // ne4
    public final int j(int i) {
        return this.a.j(i);
    }

    @Override // ne4
    public final int k(long j, List list) {
        return this.a.k(j, list);
    }

    @Override // ne4
    public final void l() {
        this.a.l();
    }

    @Override // ne4
    public final int length() {
        return this.a.length();
    }

    @Override // ne4
    public final int m() {
        return this.a.m();
    }

    @Override // ne4
    public final ix4 n() {
        return this.b.d[this.a.m()];
    }

    @Override // ne4
    public final int o() {
        return this.a.o();
    }

    @Override // ne4
    public final boolean p(int i, long j) {
        return this.a.p(i, j);
    }

    @Override // ne4
    public final void q(float f) {
        this.a.q(f);
    }

    @Override // ne4
    public final Object r() {
        return this.a.r();
    }

    @Override // ne4
    public final void s() {
        this.a.s();
    }

    @Override // ne4
    public final void t() {
        this.a.t();
    }

    @Override // ne4
    public final int u(int i) {
        return this.a.u(i);
    }

    public final boolean v(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof qg7) {
            return this.a.equals(((qg7) obj).a);
        }
        return false;
    }
}
