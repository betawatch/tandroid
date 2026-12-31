// default package

import java.util.List;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class p67 implements r84 {
    public final r84 a;
    public final i8f b;

    public p67(r84 r84Var, i8f i8fVar) {
        this.a = r84Var;
        this.b = i8fVar;
    }

    @Override // r84
    public final boolean a(int i, long j) {
        return this.a.a(i, j);
    }

    @Override // r84
    public final void b(long j, long j2, long j3, List list, lq6[] lq6VarArr) {
        this.a.b(j, j2, j3, list, lq6VarArr);
    }

    @Override // r84
    public final i8f c() {
        return this.b;
    }

    @Override // r84
    public final int d() {
        return this.a.d();
    }

    @Override // r84
    public final int e(qq4 qq4Var) {
        return this.a.u(this.b.a(qq4Var));
    }

    @Override // r84
    public final void enable() {
        this.a.enable();
    }

    public final boolean equals(Object obj) {
        if (v(obj) && (obj instanceof p67)) {
            return this.b.equals(((p67) obj).b);
        }
        return false;
    }

    @Override // r84
    public final void f() {
        this.a.f();
    }

    @Override // r84
    public final boolean g(long j, ai2 ai2Var, List list) {
        return this.a.g(j, ai2Var, list);
    }

    @Override // r84
    public final void h(boolean z) {
        this.a.h(z);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    @Override // r84
    public final qq4 i(int i) {
        return this.b.d[this.a.j(i)];
    }

    @Override // r84
    public final int j(int i) {
        return this.a.j(i);
    }

    @Override // r84
    public final int k(long j, List list) {
        return this.a.k(j, list);
    }

    @Override // r84
    public final void l() {
        this.a.l();
    }

    @Override // r84
    public final int length() {
        return this.a.length();
    }

    @Override // r84
    public final int m() {
        return this.a.m();
    }

    @Override // r84
    public final qq4 n() {
        return this.b.d[this.a.m()];
    }

    @Override // r84
    public final int o() {
        return this.a.o();
    }

    @Override // r84
    public final boolean p(int i, long j) {
        return this.a.p(i, j);
    }

    @Override // r84
    public final void q(float f) {
        this.a.q(f);
    }

    @Override // r84
    public final Object r() {
        return this.a.r();
    }

    @Override // r84
    public final void s() {
        this.a.s();
    }

    @Override // r84
    public final void t() {
        this.a.t();
    }

    @Override // r84
    public final int u(int i) {
        return this.a.u(i);
    }

    public final boolean v(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof p67) {
            return this.a.equals(((p67) obj).a);
        }
        return false;
    }
}
