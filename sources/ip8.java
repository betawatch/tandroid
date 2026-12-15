// default package

import android.os.Looper;
import android.os.SystemClock;
import android.view.SurfaceHolder;
import java.util.IdentityHashMap;
import java.util.List;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class ip8 implements xo8 {
    public final xo8 a;
    public final IdentityHashMap b = new IdentityHashMap();

    public ip8(xo8 xo8Var) {
        this.a = xo8Var;
    }

    @Override // xo8
    public final int A() {
        V0();
        return this.a.A();
    }

    @Override // xo8
    public final void A0(int i, kz6 kz6Var) {
        V0();
        this.a.A0(i, kz6Var);
    }

    @Override // xo8
    public final qqc B() {
        V0();
        return this.a.B();
    }

    @Override // xo8
    public final Looper B0() {
        return this.a.B0();
    }

    @Override // xo8
    public final void C() {
        V0();
        this.a.C();
    }

    @Override // xo8
    public final void C0() {
        V0();
        this.a.C0();
    }

    @Override // xo8
    public final float D() {
        V0();
        return this.a.D();
    }

    @Override // xo8
    public final void D0(kz6 kz6Var) {
        V0();
        this.a.D0(kz6Var);
    }

    @Override // xo8
    public final void E() {
        V0();
        this.a.E();
    }

    @Override // xo8
    public final void E0() {
        V0();
        this.a.E0();
    }

    @Override // xo8
    public final y00 F() {
        V0();
        return this.a.F();
    }

    @Override // xo8
    public final boolean F0() {
        V0();
        return this.a.F0();
    }

    @Override // xo8
    public final void G(int i, boolean z) {
        V0();
        this.a.G(i, z);
    }

    @Override // xo8
    public final icc G0() {
        V0();
        return this.a.G0();
    }

    @Override // xo8
    public final rh3 H() {
        V0();
        return this.a.H();
    }

    @Override // xo8
    public final long H0() {
        V0();
        return this.a.H0();
    }

    @Override // xo8
    public final void I() {
        V0();
        this.a.I();
    }

    @Override // xo8
    public final void I0(int i) {
        V0();
        this.a.I0(i);
    }

    @Override // xo8
    public final void J(int i, int i2) {
        V0();
        this.a.J(i, i2);
    }

    @Override // xo8
    public final void J0() {
        V0();
        this.a.J0();
    }

    @Override // xo8
    public final void K(int i) {
        V0();
        this.a.K(i);
    }

    @Override // xo8
    public final void K0() {
        V0();
        this.a.K0();
    }

    @Override // xo8
    public final int L() {
        V0();
        return this.a.L();
    }

    @Override // xo8
    public final void L0() {
        V0();
        this.a.L0();
    }

    @Override // xo8
    public final void M(icc iccVar) {
        V0();
        this.a.M(iccVar);
    }

    @Override // xo8
    public final sz6 M0() {
        V0();
        return this.a.M0();
    }

    @Override // xo8
    public final boolean N() {
        return this.a.N();
    }

    @Override // xo8
    public final void N0(List list) {
        V0();
        this.a.N0(list);
    }

    @Override // xo8
    public final void O(int i) {
        V0();
        this.a.O(i);
    }

    @Override // xo8
    public final long O0() {
        V0();
        return this.a.O0();
    }

    @Override // xo8
    public final void P(int i, int i2) {
        V0();
        this.a.P(i, i2);
    }

    @Override // xo8
    public final boolean P0() {
        V0();
        return this.a.P0();
    }

    @Override // xo8
    public final void Q(SurfaceHolder surfaceHolder) {
        V0();
        this.a.Q(surfaceHolder);
    }

    public final wo8 Q0() {
        long j;
        long j2;
        int i;
        int i2;
        boolean m0 = m0(16);
        boolean m02 = m0(17);
        int l0 = m02 ? l0() : 0;
        k7f.p(l0 >= 0);
        int A = m02 ? A() : 0;
        k7f.p(A >= 0);
        if (m02) {
            h2c y0 = y0();
            if (!y0.p()) {
                k7f.p(l0 < y0.o());
                g2c m = y0.m(l0, new g2c(), 0L);
                k7f.p(A == nmc.i(A, m.m, m.n));
            }
        }
        kz6 u = m0 ? u() : null;
        if (m0) {
            long n = n();
            long Y = Y();
            int k0 = k0();
            i2 = L();
            j = n;
            j2 = Y;
            i = k0;
        } else {
            j = 0;
            j2 = 0;
            i = -1;
            i2 = -1;
        }
        return new wo8(null, l0, u, null, A, j, j2, i, i2);
    }

    @Override // xo8
    public final void R(float f) {
        V0();
        this.a.R(f);
    }

    public final ija R0() {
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
        wo8 Q0 = Q0();
        boolean z2 = m0 && j();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (m0) {
            long duration = getDuration();
            long b0 = b0();
            int w = w();
            j3 = o();
            j = m();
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
        return new ija(Q0, z, j5, j6, j7, i, j3, j, j2, j4);
    }

    @Override // xo8
    public final void S() {
        V0();
        this.a.S();
    }

    public final kz6 S0() {
        if (m0(16)) {
            return u();
        }
        return null;
    }

    @Override // xo8
    public final void T(List list, int i, long j) {
        V0();
        this.a.T(list, i, j);
    }

    public final h2c T0() {
        return m0(17) ? y0() : S0() != null ? new hp8(this) : h2c.a;
    }

    @Override // xo8
    public final c94 U() {
        V0();
        return this.a.U();
    }

    public final sz6 U0() {
        return m0(18) ? M0() : sz6.M;
    }

    @Override // xo8
    public final void V(boolean z) {
        V0();
        this.a.V(z);
    }

    public final void V0() {
        k7f.p(Looper.myLooper() == this.a.B0());
    }

    @Override // xo8
    public final void W(int i) {
        V0();
        this.a.W(i);
    }

    @Override // xo8
    public final long X() {
        V0();
        return this.a.X();
    }

    @Override // xo8
    public final long Y() {
        V0();
        return this.a.Y();
    }

    @Override // xo8
    public final void Z(int i, List list) {
        V0();
        this.a.Z(i, list);
    }

    @Override // xo8
    public final void a() {
        V0();
        this.a.a();
    }

    @Override // xo8
    public final void a0() {
        V0();
        this.a.a0();
    }

    @Override // xo8
    public final void b(io8 io8Var) {
        V0();
        this.a.b(io8Var);
    }

    @Override // xo8
    public final long b0() {
        V0();
        return this.a.b0();
    }

    @Override // xo8
    public final void c(float f) {
        V0();
        this.a.c(f);
    }

    @Override // xo8
    public final boolean c0() {
        V0();
        return this.a.c0();
    }

    @Override // xo8
    public final boolean d() {
        V0();
        return this.a.d();
    }

    @Override // xo8
    public final void d0() {
        V0();
        this.a.d0();
    }

    @Override // xo8
    public final io8 e() {
        V0();
        return this.a.e();
    }

    @Override // xo8
    public final void e0(int i) {
        V0();
        this.a.e0(i);
    }

    @Override // xo8
    public final void f() {
        V0();
        this.a.f();
    }

    @Override // xo8
    public final lcc f0() {
        V0();
        return this.a.f0();
    }

    @Override // xo8
    public final void g(long j) {
        V0();
        this.a.g(j);
    }

    @Override // xo8
    public final sz6 g0() {
        V0();
        return this.a.g0();
    }

    @Override // xo8
    public final long getDuration() {
        V0();
        return this.a.getDuration();
    }

    @Override // xo8
    public final int h() {
        V0();
        return this.a.h();
    }

    @Override // xo8
    public final i73 h0() {
        V0();
        return this.a.h0();
    }

    @Override // xo8
    public final int i() {
        V0();
        return this.a.i();
    }

    @Override // xo8
    public final void i0(y00 y00Var, boolean z) {
        this.a.i0(y00Var, z);
    }

    @Override // xo8
    public final boolean j() {
        V0();
        return this.a.j();
    }

    @Override // xo8
    public final void j0(sz6 sz6Var) {
        V0();
        this.a.j0(sz6Var);
    }

    @Override // xo8
    public final boolean k() {
        V0();
        return this.a.k();
    }

    @Override // xo8
    public final int k0() {
        V0();
        return this.a.k0();
    }

    @Override // xo8
    public final void l() {
        V0();
        this.a.l();
    }

    @Override // xo8
    public final int l0() {
        V0();
        return this.a.l0();
    }

    @Override // xo8
    public final long m() {
        V0();
        return this.a.m();
    }

    @Override // xo8
    public final boolean m0(int i) {
        V0();
        return this.a.m0(i);
    }

    @Override // xo8
    public final long n() {
        V0();
        return this.a.n();
    }

    @Override // xo8
    public final void n0(int i) {
        V0();
        this.a.n0(i);
    }

    @Override // xo8
    public final long o() {
        V0();
        return this.a.o();
    }

    @Override // xo8
    public final void o0(boolean z) {
        V0();
        this.a.o0(z);
    }

    @Override // xo8
    public final void p(int i, long j) {
        V0();
        this.a.p(i, j);
    }

    @Override // xo8
    public final void p0(vo8 vo8Var) {
        V0();
        synchronized (this.b) {
            vo8 vo8Var2 = (vo8) this.b.remove(vo8Var);
            xo8 xo8Var = this.a;
            if (vo8Var2 != null) {
                vo8Var = vo8Var2;
            }
            xo8Var.p0(vo8Var);
        }
    }

    @Override // xo8
    public final to8 q() {
        V0();
        return this.a.q();
    }

    @Override // xo8
    public final void q0(kz6 kz6Var) {
        V0();
        this.a.q0(kz6Var);
    }

    @Override // xo8
    public final void r(kz6 kz6Var, long j) {
        V0();
        this.a.r(kz6Var, j);
    }

    @Override // xo8
    public final void r0(List list, int i, int i2) {
        V0();
        this.a.r0(list, i, i2);
    }

    @Override // xo8
    public final boolean s() {
        V0();
        return this.a.s();
    }

    @Override // xo8
    public final void s0(int i, int i2) {
        V0();
        this.a.s0(i, i2);
    }

    @Override // xo8
    public final void stop() {
        V0();
        this.a.stop();
    }

    @Override // xo8
    public final void t() {
        V0();
        this.a.t();
    }

    @Override // xo8
    public final void t0(int i, int i2, int i3) {
        V0();
        this.a.t0(i, i2, i3);
    }

    @Override // xo8
    public final kz6 u() {
        V0();
        return this.a.u();
    }

    @Override // xo8
    public final boolean u0() {
        V0();
        return this.a.u0();
    }

    @Override // xo8
    public final void v(boolean z) {
        V0();
        this.a.v(z);
    }

    @Override // xo8
    public final int v0() {
        V0();
        return this.a.v0();
    }

    @Override // xo8
    public final int w() {
        V0();
        return this.a.w();
    }

    @Override // xo8
    public final void w0(List list) {
        V0();
        this.a.w0(list);
    }

    @Override // xo8
    public final long x() {
        V0();
        return this.a.x();
    }

    @Override // xo8
    public final int x0() {
        V0();
        return this.a.x0();
    }

    @Override // xo8
    public final void y(vo8 vo8Var) {
        V0();
        synchronized (this.b) {
            ss4 ss4Var = (ss4) this.b.get(vo8Var);
            if (ss4Var == null) {
                ss4Var = new ss4(this, vo8Var);
            }
            this.a.y(ss4Var);
            this.b.put(vo8Var, ss4Var);
        }
    }

    @Override // xo8
    public final h2c y0() {
        V0();
        return this.a.y0();
    }

    @Override // xo8
    public final long z() {
        V0();
        return this.a.z();
    }

    @Override // xo8
    public final boolean z0() {
        V0();
        return this.a.z0();
    }
}
