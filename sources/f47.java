// default package

import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class f47 implements z64 {
    public final z64 a;
    public final l8f b;

    public f47(z64 z64Var, l8f l8fVar) {
        this.a = z64Var;
        this.b = l8fVar;
    }

    @Override // z64
    public final boolean a(int i, long j) {
        return this.a.a(i, j);
    }

    @Override // z64
    public final void b(long j, long j2, long j3, List list, fo6[] fo6VarArr) {
        this.a.b(j, j2, j3, list, fo6VarArr);
    }

    @Override // z64
    public final l8f c() {
        return this.b;
    }

    @Override // z64
    public final int d() {
        return this.a.d();
    }

    @Override // z64
    public final int e(wo4 wo4Var) {
        return this.a.u(this.b.a(wo4Var));
    }

    @Override // z64
    public final void enable() {
        this.a.enable();
    }

    public final boolean equals(Object obj) {
        if (v(obj) && (obj instanceof f47)) {
            return this.b.equals(((f47) obj).b);
        }
        return false;
    }

    @Override // z64
    public final void f() {
        this.a.f();
    }

    @Override // z64
    public final boolean g(long j, eh2 eh2Var, List list) {
        return this.a.g(j, eh2Var, list);
    }

    @Override // z64
    public final void h(boolean z) {
        this.a.h(z);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    @Override // z64
    public final wo4 i(int i) {
        return this.b.d[this.a.j(i)];
    }

    @Override // z64
    public final int j(int i) {
        return this.a.j(i);
    }

    @Override // z64
    public final int k(long j, List list) {
        return this.a.k(j, list);
    }

    @Override // z64
    public final void l() {
        this.a.l();
    }

    @Override // z64
    public final int length() {
        return this.a.length();
    }

    @Override // z64
    public final int m() {
        return this.a.m();
    }

    @Override // z64
    public final wo4 n() {
        return this.b.d[this.a.m()];
    }

    @Override // z64
    public final int o() {
        return this.a.o();
    }

    @Override // z64
    public final boolean p(int i, long j) {
        return this.a.p(i, j);
    }

    @Override // z64
    public final void q(float f) {
        this.a.q(f);
    }

    @Override // z64
    public final Object r() {
        return this.a.r();
    }

    @Override // z64
    public final void s() {
        this.a.s();
    }

    @Override // z64
    public final void t() {
        this.a.t();
    }

    @Override // z64
    public final int u(int i) {
        return this.a.u(i);
    }

    public final boolean v(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof f47) {
            return this.a.equals(((f47) obj).a);
        }
        return false;
    }
}
