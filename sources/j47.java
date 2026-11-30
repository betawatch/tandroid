// default package

import java.util.List;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class j47 implements n74 {
    public final n74 a;
    public final k4c b;

    public j47(n74 n74Var, k4c k4cVar) {
        this.a = n74Var;
        this.b = k4cVar;
    }

    @Override // n74
    public final boolean a(int i, long j) {
        return this.a.a(i, j);
    }

    @Override // n74
    public final void b(long j, long j2, long j3, List list, ln6[] ln6VarArr) {
        this.a.b(j, j2, j3, list, ln6VarArr);
    }

    @Override // n74
    public final k4c c() {
        return this.b;
    }

    @Override // n74
    public final int d() {
        return this.a.d();
    }

    @Override // n74
    public final int e(ip4 ip4Var) {
        return this.a.u(this.b.a(ip4Var));
    }

    @Override // n74
    public final void enable() {
        this.a.enable();
    }

    public final boolean equals(Object obj) {
        if (v(obj) && (obj instanceof j47)) {
            return this.b.equals(((j47) obj).b);
        }
        return false;
    }

    @Override // n74
    public final void f() {
        this.a.f();
    }

    @Override // n74
    public final boolean g(long j, zh2 zh2Var, List list) {
        return this.a.g(j, zh2Var, list);
    }

    @Override // n74
    public final void h(boolean z) {
        this.a.h(z);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    @Override // n74
    public final ip4 i(int i) {
        return this.b.d[this.a.j(i)];
    }

    @Override // n74
    public final int j(int i) {
        return this.a.j(i);
    }

    @Override // n74
    public final int k(long j, List list) {
        return this.a.k(j, list);
    }

    @Override // n74
    public final void l() {
        this.a.l();
    }

    @Override // n74
    public final int length() {
        return this.a.length();
    }

    @Override // n74
    public final int m() {
        return this.a.m();
    }

    @Override // n74
    public final ip4 n() {
        return this.b.d[this.a.m()];
    }

    @Override // n74
    public final int o() {
        return this.a.o();
    }

    @Override // n74
    public final boolean p(int i, long j) {
        return this.a.p(i, j);
    }

    @Override // n74
    public final void q(float f) {
        this.a.q(f);
    }

    @Override // n74
    public final Object r() {
        return this.a.r();
    }

    @Override // n74
    public final void s() {
        this.a.s();
    }

    @Override // n74
    public final void t() {
        this.a.t();
    }

    @Override // n74
    public final int u(int i) {
        return this.a.u(i);
    }

    public final boolean v(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof j47) {
            return this.a.equals(((j47) obj).a);
        }
        return false;
    }
}
