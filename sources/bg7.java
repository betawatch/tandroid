// default package

import java.util.List;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class bg7 implements le4 {
    public final le4 a;
    public final hlc b;

    public bg7(le4 le4Var, hlc hlcVar) {
        this.a = le4Var;
        this.b = hlcVar;
    }

    @Override // le4
    public final boolean a(int i, long j) {
        return this.a.a(i, j);
    }

    @Override // le4
    public final void b(long j, long j2, long j3, List list, sz6[] sz6VarArr) {
        this.a.b(j, j2, j3, list, sz6VarArr);
    }

    @Override // le4
    public final hlc c() {
        return this.b;
    }

    @Override // le4
    public final int d() {
        return this.a.d();
    }

    @Override // le4
    public final int e(gx4 gx4Var) {
        return this.a.u(this.b.a(gx4Var));
    }

    @Override // le4
    public final void enable() {
        this.a.enable();
    }

    public final boolean equals(Object obj) {
        if (v(obj) && (obj instanceof bg7)) {
            return this.b.equals(((bg7) obj).b);
        }
        return false;
    }

    @Override // le4
    public final void f() {
        this.a.f();
    }

    @Override // le4
    public final boolean g(long j, fm2 fm2Var, List list) {
        return this.a.g(j, fm2Var, list);
    }

    @Override // le4
    public final void h(boolean z) {
        this.a.h(z);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    @Override // le4
    public final gx4 i(int i) {
        return this.b.d[this.a.j(i)];
    }

    @Override // le4
    public final int j(int i) {
        return this.a.j(i);
    }

    @Override // le4
    public final int k(long j, List list) {
        return this.a.k(j, list);
    }

    @Override // le4
    public final void l() {
        this.a.l();
    }

    @Override // le4
    public final int length() {
        return this.a.length();
    }

    @Override // le4
    public final int m() {
        return this.a.m();
    }

    @Override // le4
    public final gx4 n() {
        return this.b.d[this.a.m()];
    }

    @Override // le4
    public final int o() {
        return this.a.o();
    }

    @Override // le4
    public final boolean p(int i, long j) {
        return this.a.p(i, j);
    }

    @Override // le4
    public final void q(float f) {
        this.a.q(f);
    }

    @Override // le4
    public final Object r() {
        return this.a.r();
    }

    @Override // le4
    public final void s() {
        this.a.s();
    }

    @Override // le4
    public final void t() {
        this.a.t();
    }

    @Override // le4
    public final int u(int i) {
        return this.a.u(i);
    }

    public final boolean v(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof bg7) {
            return this.a.equals(((bg7) obj).a);
        }
        return false;
    }
}
