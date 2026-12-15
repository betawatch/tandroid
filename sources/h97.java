// default package

import java.util.List;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class h97 implements aa4 {
    public final aa4 a;
    public final sbc b;

    public h97(aa4 aa4Var, sbc sbcVar) {
        this.a = aa4Var;
        this.b = sbcVar;
    }

    @Override // aa4
    public final boolean a(int i, long j) {
        return this.a.a(i, j);
    }

    @Override // aa4
    public final void b(long j, long j2, long j3, List list, ws6[] ws6VarArr) {
        this.a.b(j, j2, j3, list, ws6VarArr);
    }

    @Override // aa4
    public final sbc c() {
        return this.b;
    }

    @Override // aa4
    public final int d() {
        return this.a.d();
    }

    @Override // aa4
    public final int e(fs4 fs4Var) {
        return this.a.u(this.b.a(fs4Var));
    }

    @Override // aa4
    public final void enable() {
        this.a.enable();
    }

    public final boolean equals(Object obj) {
        if (v(obj) && (obj instanceof h97)) {
            return this.b.equals(((h97) obj).b);
        }
        return false;
    }

    @Override // aa4
    public final void f() {
        this.a.f();
    }

    @Override // aa4
    public final boolean g(long j, bk2 bk2Var, List list) {
        return this.a.g(j, bk2Var, list);
    }

    @Override // aa4
    public final void h(boolean z) {
        this.a.h(z);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    @Override // aa4
    public final fs4 i(int i) {
        return this.b.d[this.a.j(i)];
    }

    @Override // aa4
    public final int j(int i) {
        return this.a.j(i);
    }

    @Override // aa4
    public final int k(long j, List list) {
        return this.a.k(j, list);
    }

    @Override // aa4
    public final void l() {
        this.a.l();
    }

    @Override // aa4
    public final int length() {
        return this.a.length();
    }

    @Override // aa4
    public final int m() {
        return this.a.m();
    }

    @Override // aa4
    public final fs4 n() {
        return this.b.d[this.a.m()];
    }

    @Override // aa4
    public final int o() {
        return this.a.o();
    }

    @Override // aa4
    public final boolean p(int i, long j) {
        return this.a.p(i, j);
    }

    @Override // aa4
    public final void q(float f) {
        this.a.q(f);
    }

    @Override // aa4
    public final Object r() {
        return this.a.r();
    }

    @Override // aa4
    public final void s() {
        this.a.s();
    }

    @Override // aa4
    public final void t() {
        this.a.t();
    }

    @Override // aa4
    public final int u(int i) {
        return this.a.u(i);
    }

    public final boolean v(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof h97) {
            return this.a.equals(((h97) obj).a);
        }
        return false;
    }
}
