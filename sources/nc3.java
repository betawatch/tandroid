// default package

import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseArray;
import java.io.IOException;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class nc3 implements co8, r57, yt3 {
    public final ipb a;
    public final l0c b;
    public final n0c c;
    public final dq d;
    public final SparseArray e;
    public xd6 f;
    public b94 h;
    public kpb n;
    public boolean r;

    public nc3(ipb ipbVar) {
        ipbVar.getClass();
        this.a = ipbVar;
        this.f = new xd6(wkc.z().getThread());
        l0c l0cVar = new l0c();
        this.b = l0cVar;
        this.c = new n0c();
        dq dqVar = new dq();
        dqVar.a = l0cVar;
        au5 au5Var = cu5.b;
        dqVar.b = mh9.e;
        dqVar.c = rh9.h;
        this.d = dqVar;
        this.e = new SparseArray();
    }

    @Override // co8
    public final void A(int i, do8 do8Var, do8 do8Var2) {
        if (i == 1) {
            this.r = false;
        }
        b94 b94Var = this.h;
        b94Var.getClass();
        dq dqVar = this.d;
        dqVar.d = dq.e(b94Var, (cu5) dqVar.b, (n57) dqVar.e, (l0c) dqVar.a);
        ok Q = Q();
        V(Q, 11, new kc3(Q, i, do8Var, do8Var2));
    }

    @Override // co8
    public final void B(gz6 gz6Var) {
        ok Q = Q();
        V(Q, 14, new jc3(Q, gz6Var, (byte) 11));
    }

    @Override // co8
    public final void C(gz6 gz6Var) {
        ok Q = Q();
        V(Q, 15, new mc3(Q, gz6Var, (byte) 5));
    }

    @Override // co8
    public final void D(o0c o0cVar, int i) {
        b94 b94Var = this.h;
        b94Var.getClass();
        dq dqVar = this.d;
        dqVar.d = dq.e(b94Var, (cu5) dqVar.b, (n57) dqVar.e, (l0c) dqVar.a);
        dqVar.s(b94Var.y0());
        ok Q = Q();
        V(Q, 0, new mc3(Q, i));
    }

    @Override // co8
    public final void E(n84 n84Var) {
        n57 n57Var;
        ok Q = (!(n84Var instanceof n84) || (n57Var = n84Var.r) == null) ? Q() : R(n57Var);
        V(Q, 10, new nw2(Q, n84Var, (byte) 26));
    }

    @Override // co8
    public final void F(n84 n84Var) {
        n57 n57Var;
        ok Q = (!(n84Var instanceof n84) || (n57Var = n84Var.r) == null) ? Q() : R(n57Var);
        V(Q, 10, new nv2(Q, n84Var, (byte) 15));
    }

    @Override // co8
    public final void G(mh9 mh9Var) {
        ok Q = Q();
        V(Q, 27, new jc3(Q, mh9Var, (byte) 0));
    }

    @Override // co8
    public final void H(int i, boolean z) {
        ok Q = Q();
        V(Q, -1, new nw2(Q, z, i, (byte) 19));
    }

    @Override // yt3
    public final void I(int i, n57 n57Var) {
        ok T = T(i, n57Var);
        V(T, 1027, new jc3(T, (byte) 26));
    }

    @Override // co8
    public final void J(pn8 pn8Var) {
        ok Q = Q();
        V(Q, 12, new nw2(Q, pn8Var, (byte) 17));
    }

    @Override // co8
    public final void K(ao8 ao8Var) {
        ok Q = Q();
        V(Q, 13, new mc3(Q, ao8Var, (byte) 8));
    }

    @Override // co8
    public final void L(xl7 xl7Var) {
        ok Q = Q();
        V(Q, 28, new nw2(Q, xl7Var, (byte) 21));
    }

    @Override // co8
    public final void M(int i, int i2) {
        ok U = U();
        V(U, 24, new jc3(U, i, i2));
    }

    @Override // yt3
    public final void N(int i, n57 n57Var, pl2 pl2Var) {
        ok T = T(i, n57Var);
        V(T, 1023, new mc3(T, pl2Var, (byte) 3));
    }

    @Override // r57
    public final void O(int i, n57 n57Var, eg6 eg6Var, cz6 cz6Var, int i2) {
        ok T = T(i, n57Var);
        V(T, 1000, new jc3(T, eg6Var, cz6Var, i2));
    }

    @Override // co8
    public final void P(boolean z) {
        ok Q = Q();
        V(Q, 7, new nw2(Q, z));
    }

    public final ok Q() {
        return R((n57) this.d.d);
    }

    public final ok R(n57 n57Var) {
        this.h.getClass();
        o0c o0cVar = n57Var == null ? null : (o0c) ((rh9) this.d.c).get(n57Var);
        if (n57Var != null && o0cVar != null) {
            return S(o0cVar, o0cVar.g(n57Var.a, this.b).c, n57Var);
        }
        int l0 = this.h.l0();
        o0c y0 = this.h.y0();
        if (l0 >= y0.o()) {
            y0 = o0c.a;
        }
        return S(y0, l0, null);
    }

    public final ok S(o0c o0cVar, int i, n57 n57Var) {
        n57 n57Var2 = o0cVar.p() ? null : n57Var;
        this.a.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = o0cVar.equals(this.h.y0()) && i == this.h.l0();
        long j = 0;
        if (n57Var2 == null || !n57Var2.c()) {
            if (z) {
                j = this.h.Y();
            } else if (!o0cVar.p()) {
                j = wkc.i0(o0cVar.m(i, this.c, 0L).k);
            }
        } else if (z && this.h.k0() == n57Var2.b && this.h.L() == n57Var2.c) {
            j = this.h.k();
        }
        return new ok(elapsedRealtime, o0cVar, i, n57Var2, j, this.h.y0(), this.h.l0(), (n57) this.d.d, this.h.k(), this.h.o());
    }

    public final ok T(int i, n57 n57Var) {
        this.h.getClass();
        if (n57Var != null) {
            return ((o0c) ((rh9) this.d.c).get(n57Var)) != null ? R(n57Var) : S(o0c.a, i, n57Var);
        }
        o0c y0 = this.h.y0();
        if (i >= y0.o()) {
            y0 = o0c.a;
        }
        return S(y0, i, null);
    }

    public final ok U() {
        return R((n57) this.d.f);
    }

    public final void V(ok okVar, int i, ud6 ud6Var) {
        this.e.put(i, okVar);
        this.f.e(i, ud6Var);
    }

    public final void W(b94 b94Var, Looper looper) {
        p5f.p(this.h == null || ((cu5) this.d.b).isEmpty());
        this.h = b94Var;
        this.n = this.a.a(looper, null);
        xd6 xd6Var = this.f;
        n92 n92Var = new n92((Object) this, (Object) b94Var, (byte) 19);
        ipb ipbVar = this.a;
        p5f.p(ipbVar != null);
        this.f = new xd6(xd6Var.d, looper, looper.getThread(), ipbVar, n92Var, xd6Var.i);
    }

    @Override // yt3
    public final void a(int i, n57 n57Var, Exception exc) {
        ok T = T(i, n57Var);
        V(T, 1024, new jc3(T, exc, (byte) 17));
    }

    @Override // co8
    public final void b(zoc zocVar) {
        ok U = U();
        V(U, 25, new lc3(U, zocVar));
    }

    @Override // co8
    public final void c(int i) {
        ok Q = Q();
        V(Q, 6, new nw2(Q, i));
    }

    @Override // co8
    public final void d(int i) {
        ok U = U();
        V(U, 21, new jc3(U, i, (byte) 21));
    }

    @Override // co8
    public final void g(int i) {
        ok Q = Q();
        V(Q, 8, new jc3(Q, i, (byte) 3));
    }

    @Override // co8
    public final void h(boolean z) {
        ok U = U();
        V(U, 23, new jc3(U, z, (byte) 29));
    }

    @Override // r57
    public final void j(int i, n57 n57Var, cz6 cz6Var) {
        ok T = T(i, n57Var);
        V(T, 1004, new n92((Object) T, (Object) cz6Var, (byte) 20));
    }

    @Override // r57
    public final void k(int i, n57 n57Var, cz6 cz6Var) {
        ok T = T(i, n57Var);
        V(T, 1005, new jc3(T, cz6Var, (byte) 25));
    }

    @Override // co8
    public final void l(y00 y00Var) {
        ok U = U();
        V(U, 20, new nw2(U, y00Var, (byte) 20));
    }

    @Override // co8
    public final void m(oac oacVar) {
        ok Q = Q();
        V(Q, 19, new jc3(Q, oacVar, (byte) 28));
    }

    @Override // yt3
    public final void n(int i, n57 n57Var, int i2) {
        ok T = T(i, n57Var);
        V(T, 1022, new jc3(T, i2, (byte) 16));
    }

    @Override // co8
    public final void o(boolean z) {
        ok Q = Q();
        V(Q, 3, new jc3(Q, z, (byte) 22));
    }

    @Override // co8
    public final void p(int i, boolean z) {
        ok Q = Q();
        V(Q, 5, new nw2(Q, z, i, (byte) 28));
    }

    @Override // co8
    public final void q(float f) {
        ok U = U();
        V(U, 22, new mc3(U, f));
    }

    @Override // co8
    public final void r(int i, yy6 yy6Var) {
        ok Q = Q();
        V(Q, 1, new mc3(Q, yy6Var, i));
    }

    @Override // r57
    public final void s(int i, n57 n57Var, eg6 eg6Var, cz6 cz6Var) {
        ok T = T(i, n57Var);
        V(T, 1002, new jc3(T, (Object) eg6Var, (Object) cz6Var, (byte) 14));
    }

    @Override // co8
    public final void t(int i) {
        ok Q = Q();
        V(Q, 4, new jc3(Q, i, (byte) 2));
    }

    @Override // r57
    public final void u(int i, n57 n57Var, eg6 eg6Var, cz6 cz6Var) {
        ok T = T(i, n57Var);
        V(T, 1001, new jc3(T, (Object) eg6Var, (Object) cz6Var, (byte) 18));
    }

    @Override // co8
    public final void v(boolean z) {
        ok Q = Q();
        V(Q, 9, new mc3(Q, z));
    }

    @Override // r57
    public final void w(int i, n57 n57Var, eg6 eg6Var, cz6 cz6Var, IOException iOException, boolean z) {
        ok T = T(i, n57Var);
        V(T, 1003, new nv2(T, eg6Var, cz6Var, iOException, z));
    }

    @Override // co8
    public final void x(w63 w63Var) {
        ok Q = Q();
        V(Q, 27, new jc3(Q, w63Var, (byte) 4));
    }

    @Override // yt3
    public final void y(int i, n57 n57Var) {
        ok T = T(i, n57Var);
        V(T, 1025, new mc3(T));
    }

    @Override // co8
    public final void z(rac racVar) {
        ok Q = Q();
        V(Q, 2, new nw2(Q, racVar, (byte) 27));
    }

    @Override // co8
    public final void onRenderedFirstFrame() {
    }

    @Override // co8
    public final void e(bo8 bo8Var) {
    }

    @Override // co8
    public final void f(boolean z) {
    }

    @Override // co8
    public final void i(int i) {
    }
}
