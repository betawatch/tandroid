// default package

import java.util.List;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class l97 implements da4 {
    public final da4 a;
    public final bcc b;

    public l97(da4 da4Var, bcc bccVar) {
        this.a = da4Var;
        this.b = bccVar;
    }

    @Override // da4
    public final boolean a(int i, long j) {
        return this.a.a(i, j);
    }

    @Override // da4
    public final void b(long j, long j2, long j3, List list, zs6[] zs6VarArr) {
        this.a.b(j, j2, j3, list, zs6VarArr);
    }

    @Override // da4
    public final bcc c() {
        return this.b;
    }

    @Override // da4
    public final int d() {
        return this.a.d();
    }

    @Override // da4
    public final int e(is4 is4Var) {
        return this.a.u(this.b.a(is4Var));
    }

    @Override // da4
    public final void enable() {
        this.a.enable();
    }

    public final boolean equals(Object obj) {
        if (v(obj) && (obj instanceof l97)) {
            return this.b.equals(((l97) obj).b);
        }
        return false;
    }

    @Override // da4
    public final void f() {
        this.a.f();
    }

    @Override // da4
    public final boolean g(long j, bk2 bk2Var, List list) {
        return this.a.g(j, bk2Var, list);
    }

    @Override // da4
    public final void h(boolean z) {
        this.a.h(z);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    @Override // da4
    public final is4 i(int i) {
        return this.b.d[this.a.j(i)];
    }

    @Override // da4
    public final int j(int i) {
        return this.a.j(i);
    }

    @Override // da4
    public final int k(long j, List list) {
        return this.a.k(j, list);
    }

    @Override // da4
    public final void l() {
        this.a.l();
    }

    @Override // da4
    public final int length() {
        return this.a.length();
    }

    @Override // da4
    public final int m() {
        return this.a.m();
    }

    @Override // da4
    public final is4 n() {
        return this.b.d[this.a.m()];
    }

    @Override // da4
    public final int o() {
        return this.a.o();
    }

    @Override // da4
    public final boolean p(int i, long j) {
        return this.a.p(i, j);
    }

    @Override // da4
    public final void q(float f) {
        this.a.q(f);
    }

    @Override // da4
    public final Object r() {
        return this.a.r();
    }

    @Override // da4
    public final void s() {
        this.a.s();
    }

    @Override // da4
    public final void t() {
        this.a.t();
    }

    @Override // da4
    public final int u(int i) {
        return this.a.u(i);
    }

    public final boolean v(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof l97) {
            return this.a.equals(((l97) obj).a);
        }
        return false;
    }
}
