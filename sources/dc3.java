// default package

import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseArray;
import java.io.IOException;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class dc3 implements hl8, w37, ot3 {
    public final rmb a;
    public final uxb b;
    public final wxb c;
    public final qp d;
    public final SparseArray e;
    public cc6 f;
    public t84 h;
    public tmb n;
    public boolean r;

    public dc3(rmb rmbVar) {
        rmbVar.getClass();
        this.a = rmbVar;
        this.f = new cc6(hic.z().getThread());
        uxb uxbVar = new uxb();
        this.b = uxbVar;
        this.c = new wxb();
        qp qpVar = new qp();
        qpVar.a = uxbVar;
        hs5 hs5Var = js5.b;
        qpVar.b = te9.e;
        qpVar.c = ye9.h;
        this.d = qpVar;
        this.e = new SparseArray();
    }

    @Override // hl8
    public final void A(int i, il8 il8Var, il8 il8Var2) {
        if (i == 1) {
            this.r = false;
        }
        t84 t84Var = this.h;
        t84Var.getClass();
        qp qpVar = this.d;
        qpVar.d = qp.e(t84Var, (js5) qpVar.b, (s37) qpVar.e, (uxb) qpVar.a);
        bk Q = Q();
        V(Q, 11, new ac3(Q, i, il8Var, il8Var2));
    }

    @Override // hl8
    public final void B(kx6 kx6Var) {
        bk Q = Q();
        V(Q, 14, new zb3(Q, kx6Var, (byte) 11));
    }

    @Override // hl8
    public final void C(kx6 kx6Var) {
        bk Q = Q();
        V(Q, 15, new cc3(Q, kx6Var, (byte) 5));
    }

    @Override // hl8
    public final void D(xxb xxbVar, int i) {
        t84 t84Var = this.h;
        t84Var.getClass();
        qp qpVar = this.d;
        qpVar.d = qp.e(t84Var, (js5) qpVar.b, (s37) qpVar.e, (uxb) qpVar.a);
        qpVar.s(t84Var.y0());
        bk Q = Q();
        V(Q, 0, new cc3(Q, i));
    }

    @Override // hl8
    public final void E(f84 f84Var) {
        s37 s37Var;
        bk Q = (!(f84Var instanceof f84) || (s37Var = f84Var.r) == null) ? Q() : R(s37Var);
        V(Q, 10, new dw2(Q, f84Var, (byte) 26));
    }

    @Override // hl8
    public final void F(f84 f84Var) {
        s37 s37Var;
        bk Q = (!(f84Var instanceof f84) || (s37Var = f84Var.r) == null) ? Q() : R(s37Var);
        V(Q, 10, new dv2(Q, f84Var, (byte) 15));
    }

    @Override // hl8
    public final void G(te9 te9Var) {
        bk Q = Q();
        V(Q, 27, new zb3(Q, te9Var, (byte) 0));
    }

    @Override // hl8
    public final void H(int i, boolean z) {
        bk Q = Q();
        V(Q, -1, new dw2(Q, z, i, (byte) 19));
    }

    @Override // ot3
    public final void I(int i, s37 s37Var) {
        bk T = T(i, s37Var);
        V(T, 1027, new zb3(T, (byte) 26));
    }

    @Override // hl8
    public final void J(uk8 uk8Var) {
        bk Q = Q();
        V(Q, 12, new dw2(Q, uk8Var, (byte) 17));
    }

    @Override // hl8
    public final void K(fl8 fl8Var) {
        bk Q = Q();
        V(Q, 13, new cc3(Q, fl8Var, (byte) 8));
    }

    @Override // hl8
    public final void L(ak7 ak7Var) {
        bk Q = Q();
        V(Q, 28, new dw2(Q, ak7Var, (byte) 21));
    }

    @Override // hl8
    public final void M(int i, int i2) {
        bk U = U();
        V(U, 24, new zb3(U, i, i2));
    }

    @Override // ot3
    public final void N(int i, s37 s37Var, gl2 gl2Var) {
        bk T = T(i, s37Var);
        V(T, 1023, new cc3(T, gl2Var, (byte) 3));
    }

    @Override // w37
    public final void O(int i, s37 s37Var, je6 je6Var, gx6 gx6Var, int i2) {
        bk T = T(i, s37Var);
        V(T, 1000, new zb3(T, je6Var, gx6Var, i2));
    }

    @Override // hl8
    public final void P(boolean z) {
        bk Q = Q();
        V(Q, 7, new dw2(Q, z));
    }

    public final bk Q() {
        return R((s37) this.d.d);
    }

    public final bk R(s37 s37Var) {
        this.h.getClass();
        xxb xxbVar = s37Var == null ? null : (xxb) ((ye9) this.d.c).get(s37Var);
        if (s37Var != null && xxbVar != null) {
            return S(xxbVar, xxbVar.g(s37Var.a, this.b).c, s37Var);
        }
        int l0 = this.h.l0();
        xxb y0 = this.h.y0();
        if (l0 >= y0.o()) {
            y0 = xxb.a;
        }
        return S(y0, l0, null);
    }

    public final bk S(xxb xxbVar, int i, s37 s37Var) {
        s37 s37Var2 = xxbVar.p() ? null : s37Var;
        this.a.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = xxbVar.equals(this.h.y0()) && i == this.h.l0();
        long j = 0;
        if (s37Var2 == null || !s37Var2.c()) {
            if (z) {
                j = this.h.Y();
            } else if (!xxbVar.p()) {
                j = hic.i0(xxbVar.m(i, this.c, 0L).k);
            }
        } else if (z && this.h.k0() == s37Var2.b && this.h.L() == s37Var2.c) {
            j = this.h.k();
        }
        return new bk(elapsedRealtime, xxbVar, i, s37Var2, j, this.h.y0(), this.h.l0(), (s37) this.d.d, this.h.k(), this.h.o());
    }

    public final bk T(int i, s37 s37Var) {
        this.h.getClass();
        if (s37Var != null) {
            return ((xxb) ((ye9) this.d.c).get(s37Var)) != null ? R(s37Var) : S(xxb.a, i, s37Var);
        }
        xxb y0 = this.h.y0();
        if (i >= y0.o()) {
            y0 = xxb.a;
        }
        return S(y0, i, null);
    }

    public final bk U() {
        return R((s37) this.d.f);
    }

    public final void V(bk bkVar, int i, zb6 zb6Var) {
        this.e.put(i, bkVar);
        this.f.e(i, zb6Var);
    }

    public final void W(t84 t84Var, Looper looper) {
        w2f.p(this.h == null || ((js5) this.d.b).isEmpty());
        this.h = t84Var;
        this.n = this.a.a(looper, null);
        cc6 cc6Var = this.f;
        e92 e92Var = new e92((Object) this, (Object) t84Var, (byte) 19);
        rmb rmbVar = this.a;
        w2f.p(rmbVar != null);
        this.f = new cc6(cc6Var.d, looper, looper.getThread(), rmbVar, e92Var, cc6Var.i);
    }

    @Override // hl8
    public final void a(imc imcVar) {
        bk U = U();
        V(U, 25, new bc3(U, imcVar));
    }

    @Override // hl8
    public final void b(int i) {
        bk Q = Q();
        V(Q, 6, new dw2(Q, i));
    }

    @Override // hl8
    public final void f(int i) {
        bk U = U();
        V(U, 21, new zb3(U, i, (byte) 21));
    }

    @Override // hl8
    public final void g(int i) {
        bk Q = Q();
        V(Q, 8, new zb3(Q, i, (byte) 3));
    }

    @Override // ot3
    public final void h(int i, s37 s37Var, Exception exc) {
        bk T = T(i, s37Var);
        V(T, 1024, new zb3(T, exc, (byte) 17));
    }

    @Override // hl8
    public final void i(boolean z) {
        bk U = U();
        V(U, 23, new zb3(U, z, (byte) 29));
    }

    @Override // w37
    public final void j(int i, s37 s37Var, gx6 gx6Var) {
        bk T = T(i, s37Var);
        V(T, 1004, new e92((Object) T, (Object) gx6Var, (byte) 20));
    }

    @Override // w37
    public final void k(int i, s37 s37Var, gx6 gx6Var) {
        bk T = T(i, s37Var);
        V(T, 1005, new zb3(T, gx6Var, (byte) 25));
    }

    @Override // hl8
    public final void l(n00 n00Var) {
        bk U = U();
        V(U, 20, new dw2(U, n00Var, (byte) 20));
    }

    @Override // hl8
    public final void m(a8c a8cVar) {
        bk Q = Q();
        V(Q, 19, new zb3(Q, a8cVar, (byte) 28));
    }

    @Override // ot3
    public final void n(int i, s37 s37Var, int i2) {
        bk T = T(i, s37Var);
        V(T, 1022, new zb3(T, i2, (byte) 16));
    }

    @Override // hl8
    public final void o(boolean z) {
        bk Q = Q();
        V(Q, 3, new zb3(Q, z, (byte) 22));
    }

    @Override // hl8
    public final void p(int i, boolean z) {
        bk Q = Q();
        V(Q, 5, new dw2(Q, z, i, (byte) 28));
    }

    @Override // hl8
    public final void q(float f) {
        bk U = U();
        V(U, 22, new cc3(U, f));
    }

    @Override // hl8
    public final void r(int i, cx6 cx6Var) {
        bk Q = Q();
        V(Q, 1, new cc3(Q, cx6Var, i));
    }

    @Override // w37
    public final void s(int i, s37 s37Var, je6 je6Var, gx6 gx6Var) {
        bk T = T(i, s37Var);
        V(T, 1002, new zb3(T, (Object) je6Var, (Object) gx6Var, (byte) 14));
    }

    @Override // hl8
    public final void t(int i) {
        bk Q = Q();
        V(Q, 4, new zb3(Q, i, (byte) 2));
    }

    @Override // w37
    public final void u(int i, s37 s37Var, je6 je6Var, gx6 gx6Var) {
        bk T = T(i, s37Var);
        V(T, 1001, new zb3(T, (Object) je6Var, (Object) gx6Var, (byte) 18));
    }

    @Override // hl8
    public final void v(boolean z) {
        bk Q = Q();
        V(Q, 9, new cc3(Q, z));
    }

    @Override // w37
    public final void w(int i, s37 s37Var, je6 je6Var, gx6 gx6Var, IOException iOException, boolean z) {
        bk T = T(i, s37Var);
        V(T, 1003, new dv2(T, je6Var, gx6Var, iOException, z));
    }

    @Override // hl8
    public final void x(m63 m63Var) {
        bk Q = Q();
        V(Q, 27, new zb3(Q, m63Var, (byte) 4));
    }

    @Override // ot3
    public final void y(int i, s37 s37Var) {
        bk T = T(i, s37Var);
        V(T, 1025, new cc3(T));
    }

    @Override // hl8
    public final void z(d8c d8cVar) {
        bk Q = Q();
        V(Q, 2, new dw2(Q, d8cVar, (byte) 27));
    }

    @Override // hl8
    public final void onRenderedFirstFrame() {
    }

    @Override // hl8
    public final void c(gl8 gl8Var) {
    }

    @Override // hl8
    public final void d(boolean z) {
    }

    @Override // hl8
    public final void e(int i) {
    }
}
