// default package

import java.util.List;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class l57 implements p74 {
    public final p74 a;
    public final r5c b;

    public l57(p74 p74Var, r5c r5cVar) {
        this.a = p74Var;
        this.b = r5cVar;
    }

    @Override // p74
    public final boolean a(int i, long j) {
        return this.a.a(i, j);
    }

    @Override // p74
    public final void b(long j, long j2, long j3, List list, no6[] no6VarArr) {
        this.a.b(j, j2, j3, list, no6VarArr);
    }

    @Override // p74
    public final r5c c() {
        return this.b;
    }

    @Override // p74
    public final int d() {
        return this.a.d();
    }

    @Override // p74
    public final int e(np4 np4Var) {
        return this.a.u(this.b.a(np4Var));
    }

    @Override // p74
    public final void enable() {
        this.a.enable();
    }

    public final boolean equals(Object obj) {
        if (v(obj) && (obj instanceof l57)) {
            return this.b.equals(((l57) obj).b);
        }
        return false;
    }

    @Override // p74
    public final void f() {
        this.a.f();
    }

    @Override // p74
    public final boolean g(long j, ai2 ai2Var, List list) {
        return this.a.g(j, ai2Var, list);
    }

    @Override // p74
    public final void h(boolean z) {
        this.a.h(z);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    @Override // p74
    public final np4 i(int i) {
        return this.b.d[this.a.j(i)];
    }

    @Override // p74
    public final int j(int i) {
        return this.a.j(i);
    }

    @Override // p74
    public final int k(long j, List list) {
        return this.a.k(j, list);
    }

    @Override // p74
    public final void l() {
        this.a.l();
    }

    @Override // p74
    public final int length() {
        return this.a.length();
    }

    @Override // p74
    public final int m() {
        return this.a.m();
    }

    @Override // p74
    public final np4 n() {
        return this.b.d[this.a.m()];
    }

    @Override // p74
    public final int o() {
        return this.a.o();
    }

    @Override // p74
    public final boolean p(int i, long j) {
        return this.a.p(i, j);
    }

    @Override // p74
    public final void q(float f) {
        this.a.q(f);
    }

    @Override // p74
    public final Object r() {
        return this.a.r();
    }

    @Override // p74
    public final void s() {
        this.a.s();
    }

    @Override // p74
    public final void t() {
        this.a.t();
    }

    @Override // p74
    public final int u(int i) {
        return this.a.u(i);
    }

    public final boolean v(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof l57) {
            return this.a.equals(((l57) obj).a);
        }
        return false;
    }
}
