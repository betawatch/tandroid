// default package

import java.util.List;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class d77 implements f94 {
    public final f94 a;
    public final r7c b;

    public d77(f94 f94Var, r7c r7cVar) {
        this.a = f94Var;
        this.b = r7cVar;
    }

    @Override // f94
    public final boolean a(int i, long j) {
        return this.a.a(i, j);
    }

    @Override // f94
    public final void b(long j, long j2, long j3, List list, fq6[] fq6VarArr) {
        this.a.b(j, j2, j3, list, fq6VarArr);
    }

    @Override // f94
    public final r7c c() {
        return this.b;
    }

    @Override // f94
    public final int d() {
        return this.a.d();
    }

    @Override // f94
    public final int e(dr4 dr4Var) {
        return this.a.u(this.b.a(dr4Var));
    }

    @Override // f94
    public final void enable() {
        this.a.enable();
    }

    public final boolean equals(Object obj) {
        if (v(obj) && (obj instanceof d77)) {
            return this.b.equals(((d77) obj).b);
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
    public final dr4 i(int i) {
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
    public final dr4 n() {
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
        if (obj instanceof d77) {
            return this.a.equals(((d77) obj).a);
        }
        return false;
    }
}
