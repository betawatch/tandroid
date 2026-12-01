// default package

import java.util.List;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class k67 implements l84 {
    public final l84 a;
    public final w6c b;

    public k67(l84 l84Var, w6c w6cVar) {
        this.a = l84Var;
        this.b = w6cVar;
    }

    @Override // l84
    public final boolean a(int i, long j) {
        return this.a.a(i, j);
    }

    @Override // l84
    public final void b(long j, long j2, long j3, List list, mp6[] mp6VarArr) {
        this.a.b(j, j2, j3, list, mp6VarArr);
    }

    @Override // l84
    public final w6c c() {
        return this.b;
    }

    @Override // l84
    public final int d() {
        return this.a.d();
    }

    @Override // l84
    public final int e(kq4 kq4Var) {
        return this.a.u(this.b.a(kq4Var));
    }

    @Override // l84
    public final void enable() {
        this.a.enable();
    }

    public final boolean equals(Object obj) {
        if (v(obj) && (obj instanceof k67)) {
            return this.b.equals(((k67) obj).b);
        }
        return false;
    }

    @Override // l84
    public final void f() {
        this.a.f();
    }

    @Override // l84
    public final boolean g(long j, ti2 ti2Var, List list) {
        return this.a.g(j, ti2Var, list);
    }

    @Override // l84
    public final void h(boolean z) {
        this.a.h(z);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    @Override // l84
    public final kq4 i(int i) {
        return this.b.d[this.a.j(i)];
    }

    @Override // l84
    public final int j(int i) {
        return this.a.j(i);
    }

    @Override // l84
    public final int k(long j, List list) {
        return this.a.k(j, list);
    }

    @Override // l84
    public final void l() {
        this.a.l();
    }

    @Override // l84
    public final int length() {
        return this.a.length();
    }

    @Override // l84
    public final int m() {
        return this.a.m();
    }

    @Override // l84
    public final kq4 n() {
        return this.b.d[this.a.m()];
    }

    @Override // l84
    public final int o() {
        return this.a.o();
    }

    @Override // l84
    public final boolean p(int i, long j) {
        return this.a.p(i, j);
    }

    @Override // l84
    public final void q(float f) {
        this.a.q(f);
    }

    @Override // l84
    public final Object r() {
        return this.a.r();
    }

    @Override // l84
    public final void s() {
        this.a.s();
    }

    @Override // l84
    public final void t() {
        this.a.t();
    }

    @Override // l84
    public final int u(int i) {
        return this.a.u(i);
    }

    public final boolean v(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof k67) {
            return this.a.equals(((k67) obj).a);
        }
        return false;
    }
}
