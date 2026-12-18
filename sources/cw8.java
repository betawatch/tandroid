// default package

import android.os.Looper;
import android.os.SystemClock;
import android.view.SurfaceHolder;
import java.util.IdentityHashMap;
import java.util.List;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class cw8 implements rv8 {
    public final rv8 a;
    public final IdentityHashMap b = new IdentityHashMap();

    public cw8(rv8 rv8Var) {
        this.a = rv8Var;
    }

    @Override // rv8
    public final int A() {
        V0();
        return this.a.A();
    }

    @Override // rv8
    public final void A0(int i, g57 g57Var) {
        V0();
        this.a.A0(i, g57Var);
    }

    @Override // rv8
    public final b1d B() {
        V0();
        return this.a.B();
    }

    @Override // rv8
    public final Looper B0() {
        return this.a.B0();
    }

    @Override // rv8
    public final void C() {
        V0();
        this.a.C();
    }

    @Override // rv8
    public final void C0() {
        V0();
        this.a.C0();
    }

    @Override // rv8
    public final float D() {
        V0();
        return this.a.D();
    }

    @Override // rv8
    public final void D0(g57 g57Var) {
        V0();
        this.a.D0(g57Var);
    }

    @Override // rv8
    public final void E() {
        V0();
        this.a.E();
    }

    @Override // rv8
    public final void E0() {
        V0();
        this.a.E0();
    }

    @Override // rv8
    public final e10 F() {
        V0();
        return this.a.F();
    }

    @Override // rv8
    public final boolean F0() {
        V0();
        return this.a.F0();
    }

    @Override // rv8
    public final void G(int i, boolean z) {
        V0();
        this.a.G(i, z);
    }

    @Override // rv8
    public final wkc G0() {
        V0();
        return this.a.G0();
    }

    @Override // rv8
    public final gk3 H() {
        V0();
        return this.a.H();
    }

    @Override // rv8
    public final long H0() {
        V0();
        return this.a.H0();
    }

    @Override // rv8
    public final void I() {
        V0();
        this.a.I();
    }

    @Override // rv8
    public final void I0(int i) {
        V0();
        this.a.I0(i);
    }

    @Override // rv8
    public final void J(int i, int i2) {
        V0();
        this.a.J(i, i2);
    }

    @Override // rv8
    public final void J0() {
        V0();
        this.a.J0();
    }

    @Override // rv8
    public final void K(int i) {
        V0();
        this.a.K(i);
    }

    @Override // rv8
    public final void K0() {
        V0();
        this.a.K0();
    }

    @Override // rv8
    public final int L() {
        V0();
        return this.a.L();
    }

    @Override // rv8
    public final void L0() {
        V0();
        this.a.L0();
    }

    @Override // rv8
    public final void M(wkc wkcVar) {
        V0();
        this.a.M(wkcVar);
    }

    @Override // rv8
    public final o57 M0() {
        V0();
        return this.a.M0();
    }

    @Override // rv8
    public final boolean N() {
        return this.a.N();
    }

    @Override // rv8
    public final void N0(List list) {
        V0();
        this.a.N0(list);
    }

    @Override // rv8
    public final void O(int i) {
        V0();
        this.a.O(i);
    }

    @Override // rv8
    public final long O0() {
        V0();
        return this.a.O0();
    }

    @Override // rv8
    public final void P(int i, int i2) {
        V0();
        this.a.P(i, i2);
    }

    @Override // rv8
    public final boolean P0() {
        V0();
        return this.a.P0();
    }

    @Override // rv8
    public final void Q(SurfaceHolder surfaceHolder) {
        V0();
        this.a.Q(surfaceHolder);
    }

    public final qv8 Q0() {
        long j;
        long j2;
        int i;
        int i2;
        boolean m0 = m0(16);
        boolean m02 = m0(17);
        int l0 = m02 ? l0() : 0;
        nif.q(l0 >= 0);
        int A = m02 ? A() : 0;
        nif.q(A >= 0);
        if (m02) {
            uac y0 = y0();
            if (!y0.p()) {
                nif.q(l0 < y0.o());
                tac m = y0.m(l0, new tac(), 0L);
                nif.q(A == ovc.j(A, m.m, m.n));
            }
        }
        g57 u = m0 ? u() : null;
        if (m0) {
            long k = k();
            long Y = Y();
            int k0 = k0();
            i2 = L();
            j = k;
            j2 = Y;
            i = k0;
        } else {
            j = 0;
            j2 = 0;
            i = -1;
            i2 = -1;
        }
        return new qv8(null, l0, u, null, A, j, j2, i, i2);
    }

    @Override // rv8
    public final void R(float f) {
        V0();
        this.a.R(f);
    }

    public final ira R0() {
        long j;
        long j2;
        long j3;
        long j4;
        int i;
        boolean z;
        long j5;
        long j6;
        long j7;
        boolean m0 = m0(16);
        qv8 Q0 = Q0();
        boolean z2 = m0 && m();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (m0) {
            long duration = getDuration();
            long b0 = b0();
            int w = w();
            j3 = o();
            j = n();
            j2 = z();
            j4 = H0();
            i = w;
            z = z2;
            j5 = elapsedRealtime;
            j6 = duration;
            j7 = b0;
        } else {
            j = -9223372036854775807L;
            j2 = -9223372036854775807L;
            j3 = 0;
            j4 = 0;
            i = 0;
            z = z2;
            j5 = elapsedRealtime;
            j6 = -9223372036854775807L;
            j7 = 0;
        }
        return new ira(Q0, z, j5, j6, j7, i, j3, j, j2, j4);
    }

    @Override // rv8
    public final void S() {
        V0();
        this.a.S();
    }

    public final g57 S0() {
        if (m0(16)) {
            return u();
        }
        return null;
    }

    @Override // rv8
    public final void T(List list, int i, long j) {
        V0();
        this.a.T(list, i, j);
    }

    public final uac T0() {
        return m0(17) ? y0() : S0() != null ? new bw8(this) : uac.a;
    }

    @Override // rv8
    public final dc4 U() {
        V0();
        return this.a.U();
    }

    public final o57 U0() {
        return m0(18) ? M0() : o57.M;
    }

    @Override // rv8
    public final void V(boolean z) {
        V0();
        this.a.V(z);
    }

    public final void V0() {
        nif.q(Looper.myLooper() == this.a.B0());
    }

    @Override // rv8
    public final void W(int i) {
        V0();
        this.a.W(i);
    }

    @Override // rv8
    public final long X() {
        V0();
        return this.a.X();
    }

    @Override // rv8
    public final long Y() {
        V0();
        return this.a.Y();
    }

    @Override // rv8
    public final void Z(int i, List list) {
        V0();
        this.a.Z(i, list);
    }

    @Override // rv8
    public final void a() {
        V0();
        this.a.a();
    }

    @Override // rv8
    public final void a0() {
        V0();
        this.a.a0();
    }

    @Override // rv8
    public final void b(bv8 bv8Var) {
        V0();
        this.a.b(bv8Var);
    }

    @Override // rv8
    public final long b0() {
        V0();
        return this.a.b0();
    }

    @Override // rv8
    public final void c(long j) {
        V0();
        this.a.c(j);
    }

    @Override // rv8
    public final boolean c0() {
        V0();
        return this.a.c0();
    }

    @Override // rv8
    public final void d() {
        V0();
        this.a.d();
    }

    @Override // rv8
    public final void d0() {
        V0();
        this.a.d0();
    }

    @Override // rv8
    public final void e(float f) {
        V0();
        this.a.e(f);
    }

    @Override // rv8
    public final void e0(int i) {
        V0();
        this.a.e0(i);
    }

    @Override // rv8
    public final boolean f() {
        V0();
        return this.a.f();
    }

    @Override // rv8
    public final ykc f0() {
        V0();
        return this.a.f0();
    }

    @Override // rv8
    public final boolean g() {
        V0();
        return this.a.g();
    }

    @Override // rv8
    public final o57 g0() {
        V0();
        return this.a.g0();
    }

    @Override // rv8
    public final long getDuration() {
        V0();
        return this.a.getDuration();
    }

    @Override // rv8
    public final int h() {
        V0();
        return this.a.h();
    }

    @Override // rv8
    public final l83 h0() {
        V0();
        return this.a.h0();
    }

    @Override // rv8
    public final void i() {
        V0();
        this.a.i();
    }

    @Override // rv8
    public final void i0(e10 e10Var, boolean z) {
        this.a.i0(e10Var, z);
    }

    @Override // rv8
    public final bv8 j() {
        V0();
        return this.a.j();
    }

    @Override // rv8
    public final void j0(o57 o57Var) {
        V0();
        this.a.j0(o57Var);
    }

    @Override // rv8
    public final long k() {
        V0();
        return this.a.k();
    }

    @Override // rv8
    public final int k0() {
        V0();
        return this.a.k0();
    }

    @Override // rv8
    public final int l() {
        V0();
        return this.a.l();
    }

    @Override // rv8
    public final int l0() {
        V0();
        return this.a.l0();
    }

    @Override // rv8
    public final boolean m() {
        V0();
        return this.a.m();
    }

    @Override // rv8
    public final boolean m0(int i) {
        V0();
        return this.a.m0(i);
    }

    @Override // rv8
    public final long n() {
        V0();
        return this.a.n();
    }

    @Override // rv8
    public final void n0(int i) {
        V0();
        this.a.n0(i);
    }

    @Override // rv8
    public final long o() {
        V0();
        return this.a.o();
    }

    @Override // rv8
    public final void o0(boolean z) {
        V0();
        this.a.o0(z);
    }

    @Override // rv8
    public final void p(int i, long j) {
        V0();
        this.a.p(i, j);
    }

    @Override // rv8
    public final void p0(pv8 pv8Var) {
        V0();
        synchronized (this.b) {
            pv8 pv8Var2 = (pv8) this.b.remove(pv8Var);
            rv8 rv8Var = this.a;
            if (pv8Var2 != null) {
                pv8Var = pv8Var2;
            }
            rv8Var.p0(pv8Var);
        }
    }

    @Override // rv8
    public final nv8 q() {
        V0();
        return this.a.q();
    }

    @Override // rv8
    public final void q0(g57 g57Var) {
        V0();
        this.a.q0(g57Var);
    }

    @Override // rv8
    public final void r(g57 g57Var, long j) {
        V0();
        this.a.r(g57Var, j);
    }

    @Override // rv8
    public final void r0(List list, int i, int i2) {
        V0();
        this.a.r0(list, i, i2);
    }

    @Override // rv8
    public final boolean s() {
        V0();
        return this.a.s();
    }

    @Override // rv8
    public final void s0(int i, int i2) {
        V0();
        this.a.s0(i, i2);
    }

    @Override // rv8
    public final void stop() {
        V0();
        this.a.stop();
    }

    @Override // rv8
    public final void t() {
        V0();
        this.a.t();
    }

    @Override // rv8
    public final void t0(int i, int i2, int i3) {
        V0();
        this.a.t0(i, i2, i3);
    }

    @Override // rv8
    public final g57 u() {
        V0();
        return this.a.u();
    }

    @Override // rv8
    public final boolean u0() {
        V0();
        return this.a.u0();
    }

    @Override // rv8
    public final void v(boolean z) {
        V0();
        this.a.v(z);
    }

    @Override // rv8
    public final int v0() {
        V0();
        return this.a.v0();
    }

    @Override // rv8
    public final int w() {
        V0();
        return this.a.w();
    }

    @Override // rv8
    public final void w0(List list) {
        V0();
        this.a.w0(list);
    }

    @Override // rv8
    public final long x() {
        V0();
        return this.a.x();
    }

    @Override // rv8
    public final int x0() {
        V0();
        return this.a.x0();
    }

    @Override // rv8
    public final void y(pv8 pv8Var) {
        V0();
        synchronized (this.b) {
            pw4 pw4Var = (pw4) this.b.get(pv8Var);
            if (pw4Var == null) {
                pw4Var = new pw4(this, pv8Var);
            }
            this.a.y(pw4Var);
            this.b.put(pv8Var, pw4Var);
        }
    }

    @Override // rv8
    public final uac y0() {
        V0();
        return this.a.y0();
    }

    @Override // rv8
    public final long z() {
        V0();
        return this.a.z();
    }

    @Override // rv8
    public final boolean z0() {
        V0();
        return this.a.z0();
    }
}
