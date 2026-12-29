// default package

import java.util.List;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class pa7 implements sa4 {
    public final sa4 a;
    public final a0f b;

    public pa7(sa4 sa4Var, a0f a0fVar) {
        this.a = sa4Var;
        this.b = a0fVar;
    }

    @Override // sa4
    public final boolean a(int i, long j) {
        return this.a.a(i, j);
    }

    @Override // sa4
    public final void b(long j, long j2, long j3, List list, iu6[] iu6VarArr) {
        this.a.b(j, j2, j3, list, iu6VarArr);
    }

    @Override // sa4
    public final a0f c() {
        return this.b;
    }

    @Override // sa4
    public final int d() {
        return this.a.d();
    }

    @Override // sa4
    public final int e(et4 et4Var) {
        return this.a.u(this.b.a(et4Var));
    }

    @Override // sa4
    public final void enable() {
        this.a.enable();
    }

    public final boolean equals(Object obj) {
        if (v(obj) && (obj instanceof pa7)) {
            return this.b.equals(((pa7) obj).b);
        }
        return false;
    }

    @Override // sa4
    public final void f() {
        this.a.f();
    }

    @Override // sa4
    public final boolean g(long j, mj2 mj2Var, List list) {
        return this.a.g(j, mj2Var, list);
    }

    @Override // sa4
    public final void h(boolean z) {
        this.a.h(z);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    @Override // sa4
    public final et4 i(int i) {
        return this.b.d[this.a.j(i)];
    }

    @Override // sa4
    public final int j(int i) {
        return this.a.j(i);
    }

    @Override // sa4
    public final int k(long j, List list) {
        return this.a.k(j, list);
    }

    @Override // sa4
    public final void l() {
        this.a.l();
    }

    @Override // sa4
    public final int length() {
        return this.a.length();
    }

    @Override // sa4
    public final int m() {
        return this.a.m();
    }

    @Override // sa4
    public final et4 n() {
        return this.b.d[this.a.m()];
    }

    @Override // sa4
    public final int o() {
        return this.a.o();
    }

    @Override // sa4
    public final boolean p(int i, long j) {
        return this.a.p(i, j);
    }

    @Override // sa4
    public final void q(float f) {
        this.a.q(f);
    }

    @Override // sa4
    public final Object r() {
        return this.a.r();
    }

    @Override // sa4
    public final void s() {
        this.a.s();
    }

    @Override // sa4
    public final void t() {
        this.a.t();
    }

    @Override // sa4
    public final int u(int i) {
        return this.a.u(i);
    }

    public final boolean v(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof pa7) {
            return this.a.equals(((pa7) obj).a);
        }
        return false;
    }
}
