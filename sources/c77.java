// default package

import java.util.List;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class c77 implements f94 {
    public final f94 a;
    public final q7c b;

    public c77(f94 f94Var, q7c q7cVar) {
        this.a = f94Var;
        this.b = q7cVar;
    }

    @Override // f94
    public final boolean a(int i, long j) {
        return this.a.a(i, j);
    }

    @Override // f94
    public final void b(long j, long j2, long j3, List list, eq6[] eq6VarArr) {
        this.a.b(j, j2, j3, list, eq6VarArr);
    }

    @Override // f94
    public final q7c c() {
        return this.b;
    }

    @Override // f94
    public final int d() {
        return this.a.d();
    }

    @Override // f94
    public final int e(cr4 cr4Var) {
        return this.a.u(this.b.a(cr4Var));
    }

    @Override // f94
    public final void enable() {
        this.a.enable();
    }

    public final boolean equals(Object obj) {
        if (v(obj) && (obj instanceof c77)) {
            return this.b.equals(((c77) obj).b);
        }
        return false;
    }

    @Override // f94
    public final void f() {
        this.a.f();
    }

    @Override // f94
    public final boolean g(long j, gj2 gj2Var, List list) {
        return this.a.g(j, gj2Var, list);
    }

    @Override // f94
    public final void h(boolean z) {
        this.a.h(z);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    @Override // f94
    public final cr4 i(int i) {
        return this.b.d[this.a.j(i)];
    }

    @Override // f94
    public final int j(int i) {
        return this.a.j(i);
    }

    @Override // f94
    public final int k(long j, List list) {
        return this.a.k(j, list);
    }

    @Override // f94
    public final void l() {
        this.a.l();
    }

    @Override // f94
    public final int length() {
        return this.a.length();
    }

    @Override // f94
    public final int m() {
        return this.a.m();
    }

    @Override // f94
    public final cr4 n() {
        return this.b.d[this.a.m()];
    }

    @Override // f94
    public final int o() {
        return this.a.o();
    }

    @Override // f94
    public final boolean p(int i, long j) {
        return this.a.p(i, j);
    }

    @Override // f94
    public final void q(float f) {
        this.a.q(f);
    }

    @Override // f94
    public final Object r() {
        return this.a.r();
    }

    @Override // f94
    public final void s() {
        this.a.s();
    }

    @Override // f94
    public final void t() {
        this.a.t();
    }

    @Override // f94
    public final int u(int i) {
        return this.a.u(i);
    }

    public final boolean v(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof c77) {
            return this.a.equals(((c77) obj).a);
        }
        return false;
    }
}
