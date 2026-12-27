// default package

import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseArray;
import java.io.IOException;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ef3 implements xv8, nc7, cy3 {
    public final rzb a;
    public final kud b;
    public final mud c;
    public final dr d;
    public final SparseArray e;
    public cl6 f;
    public sd4 h;
    public tzb n;
    public boolean r;

    public ef3(rzb rzbVar) {
        rzbVar.getClass();
        this.a = rzbVar;
        this.f = new cl6(ufe.B());
        kud kudVar = new kud();
        this.b = kudVar;
        this.c = new mud();
        dr drVar = new dr();
        drVar.a = kudVar;
        uv4 uv4Var = r06.b;
        drVar.b = up9.e;
        drVar.c = zp9.h;
        this.d = drVar;
        this.e = new SparseArray();
    }

    @Override // xv8
    public final void A(u4e u4eVar) {
        nl Q = Q();
        V(Q, 2, new af3(Q, u4eVar, (byte) 1));
    }

    @Override // xv8
    public final void B(int i, yv8 yv8Var, yv8 yv8Var2) {
        if (i == 1) {
            this.r = false;
        }
        sd4 sd4Var = this.h;
        sd4Var.getClass();
        dr drVar = this.d;
        drVar.d = dr.e(sd4Var, (r06) drVar.b, (jc7) drVar.e, (kud) drVar.a);
        nl Q = Q();
        V(Q, 11, new bf3(Q, i, yv8Var, yv8Var2));
    }

    @Override // xv8
    public final void C(f67 f67Var) {
        nl Q = Q();
        V(Q, 14, new af3(Q, f67Var, (byte) 15));
    }

    @Override // xv8
    public final void D(f67 f67Var) {
        nl Q = Q();
        V(Q, 15, new df3(Q, f67Var, (byte) 9));
    }

    @Override // xv8
    public final void E(nud nudVar, int i) {
        sd4 sd4Var = this.h;
        sd4Var.getClass();
        dr drVar = this.d;
        drVar.d = dr.e(sd4Var, (r06) drVar.b, (jc7) drVar.e, (kud) drVar.a);
        drVar.s(sd4Var.y0());
        nl Q = Q();
        V(Q, 0, new df3(Q, i));
    }

    @Override // xv8
    public final void F(bd4 bd4Var) {
        jc7 jc7Var;
        nl Q = (!(bd4Var instanceof bd4) || (jc7Var = bd4Var.r) == null) ? Q() : R(jc7Var);
        V(Q, 10, new af3(Q, bd4Var, (byte) 0));
    }

    @Override // xv8
    public final void G(bd4 bd4Var) {
        jc7 jc7Var;
        nl Q = (!(bd4Var instanceof bd4) || (jc7Var = bd4Var.r) == null) ? Q() : R(jc7Var);
        V(Q, 10, new nq2(Q, bd4Var, (byte) 16));
    }

    @Override // xv8
    public final void H(up9 up9Var) {
        nl Q = Q();
        V(Q, 27, new af3(Q, up9Var, (byte) 4));
    }

    @Override // xv8
    public final void I(int i, boolean z) {
        nl Q = Q();
        V(Q, -1, new xr2(Q, z, i));
    }

    @Override // cy3
    public final void J(int i, jc7 jc7Var) {
        nl T = T(i, jc7Var);
        V(T, 1027, new df3(T, (byte) 0));
    }

    @Override // xv8
    public final void K(jv8 jv8Var) {
        nl Q = Q();
        V(Q, 12, new xr2(Q, jv8Var, (byte) 21));
    }

    @Override // xv8
    public final void L(vv8 vv8Var) {
        nl Q = Q();
        V(Q, 13, new df3(Q, vv8Var, (byte) 12));
    }

    @Override // xv8
    public final void M(ys7 ys7Var) {
        nl Q = Q();
        V(Q, 28, new xr2(Q, ys7Var, (byte) 25));
    }

    @Override // xv8
    public final void N(int i, int i2) {
        nl U = U();
        V(U, 24, new af3(U, i, i2));
    }

    @Override // nc7
    public final void O(int i, jc7 jc7Var, in6 in6Var, b67 b67Var, int i2) {
        nl T = T(i, jc7Var);
        V(T, 1000, new af3(T, in6Var, b67Var, i2));
    }

    @Override // xv8
    public final void P(boolean z) {
        nl Q = Q();
        V(Q, 7, new xr2(Q, z));
    }

    public final nl Q() {
        return R((jc7) this.d.d);
    }

    public final nl R(jc7 jc7Var) {
        this.h.getClass();
        nud nudVar = jc7Var == null ? null : (nud) ((zp9) this.d.c).get(jc7Var);
        if (jc7Var != null && nudVar != null) {
            return S(nudVar, nudVar.g(jc7Var.a, this.b).c, jc7Var);
        }
        int l0 = this.h.l0();
        nud y0 = this.h.y0();
        if (l0 >= y0.o()) {
            y0 = nud.a;
        }
        return S(y0, l0, null);
    }

    public final nl S(nud nudVar, int i, jc7 jc7Var) {
        jc7 jc7Var2 = nudVar.p() ? null : jc7Var;
        this.a.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = nudVar.equals(this.h.y0()) && i == this.h.l0();
        long j = 0;
        if (jc7Var2 == null || !jc7Var2.c()) {
            if (z) {
                j = this.h.Y();
            } else if (!nudVar.p()) {
                j = ufe.n0(nudVar.m(i, this.c, 0L).k);
            }
        } else if (z && this.h.k0() == jc7Var2.b && this.h.L() == jc7Var2.c) {
            j = this.h.j();
        }
        return new nl(elapsedRealtime, nudVar, i, jc7Var2, j, this.h.y0(), this.h.l0(), (jc7) this.d.d, this.h.j(), this.h.o());
    }

    public final nl T(int i, jc7 jc7Var) {
        this.h.getClass();
        if (jc7Var != null) {
            return ((nud) ((zp9) this.d.c).get(jc7Var)) != null ? R(jc7Var) : S(nud.a, i, jc7Var);
        }
        nud y0 = this.h.y0();
        if (i >= y0.o()) {
            y0 = nud.a;
        }
        return S(y0, i, null);
    }

    public final nl U() {
        return R((jc7) this.d.f);
    }

    public final void V(nl nlVar, int i, zk6 zk6Var) {
        this.e.put(i, nlVar);
        this.f.e(i, zk6Var);
    }

    public final void W(sd4 sd4Var, Looper looper) {
        v2h.q(this.h == null || ((r06) this.d.b).isEmpty());
        this.h = sd4Var;
        rzb rzbVar = this.a;
        this.n = rzbVar.a(looper, null);
        cl6 cl6Var = this.f;
        db2 db2Var = new db2((Object) this, (Object) sd4Var, (byte) 19);
        v2h.q(rzbVar != null);
        this.f = new cl6(cl6Var.e, looper, looper.getThread(), rzbVar, db2Var, cl6Var.j);
    }

    @Override // cy3
    public final void a(int i, jc7 jc7Var, Exception exc) {
        nl T = T(i, jc7Var);
        V(T, 1024, new af3(T, exc, (byte) 21));
    }

    @Override // xv8
    public final void b(cle cleVar) {
        nl U = U();
        V(U, 25, new cf3(U, cleVar));
    }

    @Override // xv8
    public final void c(int i) {
        nl Q = Q();
        V(Q, 6, new xr2(Q, i));
    }

    @Override // xv8
    public final void g(int i) {
        nl Q = Q();
        V(Q, 8, new af3(Q, i, (byte) 7));
    }

    @Override // xv8
    public final void h(int i) {
        nl U = U();
        V(U, 21, new af3(U, i, (byte) 25));
    }

    @Override // nc7
    public final void i(int i, jc7 jc7Var, b67 b67Var) {
        nl T = T(i, jc7Var);
        V(T, 1004, new db2((Object) T, (Object) b67Var, (byte) 20));
    }

    @Override // nc7
    public final void j(int i, jc7 jc7Var, b67 b67Var) {
        nl T = T(i, jc7Var);
        V(T, 1005, new af3(T, b67Var, (byte) 29));
    }

    @Override // xv8
    public final void k(boolean z) {
        nl U = U();
        V(U, 23, new df3(U, z, (byte) 3));
    }

    @Override // xv8
    public final void l(c20 c20Var) {
        nl U = U();
        V(U, 20, new xr2(U, c20Var, (byte) 24));
    }

    @Override // cy3
    public final void m(int i, jc7 jc7Var, gph gphVar) {
        nl T = T(i, jc7Var);
        V(T, 1023, new df3(T, gphVar, (byte) 7));
    }

    @Override // xv8
    public final void n(r4e r4eVar) {
        nl Q = Q();
        V(Q, 19, new df3(Q, r4eVar, (byte) 2));
    }

    @Override // cy3
    public final void o(int i, jc7 jc7Var, int i2) {
        nl T = T(i, jc7Var);
        V(T, 1022, new af3(T, i2, (byte) 20));
    }

    @Override // xv8
    public final void p(boolean z) {
        nl Q = Q();
        V(Q, 3, new af3(Q, z));
    }

    @Override // xv8
    public final void q(int i, boolean z) {
        nl Q = Q();
        V(Q, 5, new af3(Q, z, i));
    }

    @Override // xv8
    public final void r(float f) {
        nl U = U();
        V(U, 22, new df3(U, f));
    }

    @Override // xv8
    public final void s(int i, x57 x57Var) {
        nl Q = Q();
        V(Q, 1, new df3(Q, x57Var, i));
    }

    @Override // nc7
    public final void t(int i, jc7 jc7Var, in6 in6Var, b67 b67Var) {
        nl T = T(i, jc7Var);
        V(T, 1002, new af3(T, (Object) in6Var, (Object) b67Var, (byte) 18));
    }

    @Override // xv8
    public final void u(int i) {
        nl Q = Q();
        V(Q, 4, new af3(Q, i, (byte) 6));
    }

    @Override // nc7
    public final void v(int i, jc7 jc7Var, in6 in6Var, b67 b67Var) {
        nl T = T(i, jc7Var);
        V(T, 1001, new af3(T, (Object) in6Var, (Object) b67Var, (byte) 22));
    }

    @Override // xv8
    public final void w(boolean z) {
        nl Q = Q();
        V(Q, 9, new df3(Q, z, (byte) 10));
    }

    @Override // nc7
    public final void x(int i, jc7 jc7Var, in6 in6Var, b67 b67Var, IOException iOException, boolean z) {
        nl T = T(i, jc7Var);
        V(T, 1003, new nq2(T, in6Var, b67Var, iOException, z));
    }

    @Override // xv8
    public final void y(f93 f93Var) {
        nl Q = Q();
        V(Q, 27, new af3(Q, f93Var, (byte) 8));
    }

    @Override // cy3
    public final void z(int i, jc7 jc7Var) {
        nl T = T(i, jc7Var);
        V(T, 1025, new df3(T, (byte) 8));
    }

    @Override // xv8
    public final void onRenderedFirstFrame() {
    }

    @Override // xv8
    public final void d(wv8 wv8Var) {
    }

    @Override // xv8
    public final void e(boolean z) {
    }

    @Override // xv8
    public final void f(int i) {
    }
}
