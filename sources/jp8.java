// default package

import android.os.Looper;
import android.os.SystemClock;
import android.view.SurfaceHolder;
import java.util.IdentityHashMap;
import java.util.List;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class jp8 implements yo8 {
    public final yo8 a;
    public final IdentityHashMap b = new IdentityHashMap();

    public jp8(yo8 yo8Var) {
        this.a = yo8Var;
    }

    @Override // yo8
    public final int A() {
        V0();
        return this.a.A();
    }

    @Override // yo8
    public final void A0(int i, lz6 lz6Var) {
        V0();
        this.a.A0(i, lz6Var);
    }

    @Override // yo8
    public final sqc B() {
        V0();
        return this.a.B();
    }

    @Override // yo8
    public final Looper B0() {
        return this.a.B0();
    }

    @Override // yo8
    public final void C() {
        V0();
        this.a.C();
    }

    @Override // yo8
    public final void C0() {
        V0();
        this.a.C0();
    }

    @Override // yo8
    public final float D() {
        V0();
        return this.a.D();
    }

    @Override // yo8
    public final void D0(lz6 lz6Var) {
        V0();
        this.a.D0(lz6Var);
    }

    @Override // yo8
    public final void E() {
        V0();
        this.a.E();
    }

    @Override // yo8
    public final void E0() {
        V0();
        this.a.E0();
    }

    @Override // yo8
    public final y00 F() {
        V0();
        return this.a.F();
    }

    @Override // yo8
    public final boolean F0() {
        V0();
        return this.a.F0();
    }

    @Override // yo8
    public final void G(int i, boolean z) {
        V0();
        this.a.G(i, z);
    }

    @Override // yo8
    public final kcc G0() {
        V0();
        return this.a.G0();
    }

    @Override // yo8
    public final rh3 H() {
        V0();
        return this.a.H();
    }

    @Override // yo8
    public final long H0() {
        V0();
        return this.a.H0();
    }

    @Override // yo8
    public final void I() {
        V0();
        this.a.I();
    }

    @Override // yo8
    public final void I0(int i) {
        V0();
        this.a.I0(i);
    }

    @Override // yo8
    public final void J(int i, int i2) {
        V0();
        this.a.J(i, i2);
    }

    @Override // yo8
    public final void J0() {
        V0();
        this.a.J0();
    }

    @Override // yo8
    public final void K(int i) {
        V0();
        this.a.K(i);
    }

    @Override // yo8
    public final void K0() {
        V0();
        this.a.K0();
    }

    @Override // yo8
    public final int L() {
        V0();
        return this.a.L();
    }

    @Override // yo8
    public final void L0() {
        V0();
        this.a.L0();
    }

    @Override // yo8
    public final void M(kcc kccVar) {
        V0();
        this.a.M(kccVar);
    }

    @Override // yo8
    public final tz6 M0() {
        V0();
        return this.a.M0();
    }

    @Override // yo8
    public final boolean N() {
        return this.a.N();
    }

    @Override // yo8
    public final void N0(List list) {
        V0();
        this.a.N0(list);
    }

    @Override // yo8
    public final void O(int i) {
        V0();
        this.a.O(i);
    }

    @Override // yo8
    public final long O0() {
        V0();
        return this.a.O0();
    }

    @Override // yo8
    public final void P(int i, int i2) {
        V0();
        this.a.P(i, i2);
    }

    @Override // yo8
    public final boolean P0() {
        V0();
        return this.a.P0();
    }

    @Override // yo8
    public final void Q(SurfaceHolder surfaceHolder) {
        V0();
        this.a.Q(surfaceHolder);
    }

    public final xo8 Q0() {
        long j;
        long j2;
        int i;
        int i2;
        boolean m0 = m0(16);
        boolean m02 = m0(17);
        int l0 = m02 ? l0() : 0;
        m7f.p(l0 >= 0);
        int A = m02 ? A() : 0;
        m7f.p(A >= 0);
        if (m02) {
            j2c y0 = y0();
            if (!y0.p()) {
                m7f.p(l0 < y0.o());
                i2c m = y0.m(l0, new i2c(), 0L);
                m7f.p(A == pmc.i(A, m.m, m.n));
            }
        }
        lz6 u = m0 ? u() : null;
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
        return new xo8(null, l0, u, null, A, j, j2, i, i2);
    }

    @Override // yo8
    public final void R(float f) {
        V0();
        this.a.R(f);
    }

    public final jja R0() {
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
        xo8 Q0 = Q0();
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
        return new jja(Q0, z, j5, j6, j7, i, j3, j, j2, j4);
    }

    @Override // yo8
    public final void S() {
        V0();
        this.a.S();
    }

    public final lz6 S0() {
        if (m0(16)) {
            return u();
        }
        return null;
    }

    @Override // yo8
    public final void T(List list, int i, long j) {
        V0();
        this.a.T(list, i, j);
    }

    public final j2c T0() {
        return m0(17) ? y0() : S0() != null ? new ip8(this) : j2c.a;
    }

    @Override // yo8
    public final d94 U() {
        V0();
        return this.a.U();
    }

    public final tz6 U0() {
        return m0(18) ? M0() : tz6.M;
    }

    @Override // yo8
    public final void V(boolean z) {
        V0();
        this.a.V(z);
    }

    public final void V0() {
        m7f.p(Looper.myLooper() == this.a.B0());
    }

    @Override // yo8
    public final void W(int i) {
        V0();
        this.a.W(i);
    }

    @Override // yo8
    public final long X() {
        V0();
        return this.a.X();
    }

    @Override // yo8
    public final long Y() {
        V0();
        return this.a.Y();
    }

    @Override // yo8
    public final void Z(int i, List list) {
        V0();
        this.a.Z(i, list);
    }

    @Override // yo8
    public final void a() {
        V0();
        this.a.a();
    }

    @Override // yo8
    public final void a0() {
        V0();
        this.a.a0();
    }

    @Override // yo8
    public final void b(jo8 jo8Var) {
        V0();
        this.a.b(jo8Var);
    }

    @Override // yo8
    public final long b0() {
        V0();
        return this.a.b0();
    }

    @Override // yo8
    public final void c(float f) {
        V0();
        this.a.c(f);
    }

    @Override // yo8
    public final boolean c0() {
        V0();
        return this.a.c0();
    }

    @Override // yo8
    public final boolean d() {
        V0();
        return this.a.d();
    }

    @Override // yo8
    public final void d0() {
        V0();
        this.a.d0();
    }

    @Override // yo8
    public final jo8 e() {
        V0();
        return this.a.e();
    }

    @Override // yo8
    public final void e0(int i) {
        V0();
        this.a.e0(i);
    }

    @Override // yo8
    public final void f() {
        V0();
        this.a.f();
    }

    @Override // yo8
    public final ncc f0() {
        V0();
        return this.a.f0();
    }

    @Override // yo8
    public final void g(long j) {
        V0();
        this.a.g(j);
    }

    @Override // yo8
    public final tz6 g0() {
        V0();
        return this.a.g0();
    }

    @Override // yo8
    public final long getDuration() {
        V0();
        return this.a.getDuration();
    }

    @Override // yo8
    public final int h() {
        V0();
        return this.a.h();
    }

    @Override // yo8
    public final i73 h0() {
        V0();
        return this.a.h0();
    }

    @Override // yo8
    public final int i() {
        V0();
        return this.a.i();
    }

    @Override // yo8
    public final void i0(y00 y00Var, boolean z) {
        this.a.i0(y00Var, z);
    }

    @Override // yo8
    public final boolean j() {
        V0();
        return this.a.j();
    }

    @Override // yo8
    public final void j0(tz6 tz6Var) {
        V0();
        this.a.j0(tz6Var);
    }

    @Override // yo8
    public final boolean k() {
        V0();
        return this.a.k();
    }

    @Override // yo8
    public final int k0() {
        V0();
        return this.a.k0();
    }

    @Override // yo8
    public final void l() {
        V0();
        this.a.l();
    }

    @Override // yo8
    public final int l0() {
        V0();
        return this.a.l0();
    }

    @Override // yo8
    public final long m() {
        V0();
        return this.a.m();
    }

    @Override // yo8
    public final boolean m0(int i) {
        V0();
        return this.a.m0(i);
    }

    @Override // yo8
    public final long n() {
        V0();
        return this.a.n();
    }

    @Override // yo8
    public final void n0(int i) {
        V0();
        this.a.n0(i);
    }

    @Override // yo8
    public final long o() {
        V0();
        return this.a.o();
    }

    @Override // yo8
    public final void o0(boolean z) {
        V0();
        this.a.o0(z);
    }

    @Override // yo8
    public final void p(int i, long j) {
        V0();
        this.a.p(i, j);
    }

    @Override // yo8
    public final void p0(wo8 wo8Var) {
        V0();
        synchronized (this.b) {
            wo8 wo8Var2 = (wo8) this.b.remove(wo8Var);
            yo8 yo8Var = this.a;
            if (wo8Var2 != null) {
                wo8Var = wo8Var2;
            }
            yo8Var.p0(wo8Var);
        }
    }

    @Override // yo8
    public final uo8 q() {
        V0();
        return this.a.q();
    }

    @Override // yo8
    public final void q0(lz6 lz6Var) {
        V0();
        this.a.q0(lz6Var);
    }

    @Override // yo8
    public final void r(lz6 lz6Var, long j) {
        V0();
        this.a.r(lz6Var, j);
    }

    @Override // yo8
    public final void r0(List list, int i, int i2) {
        V0();
        this.a.r0(list, i, i2);
    }

    @Override // yo8
    public final boolean s() {
        V0();
        return this.a.s();
    }

    @Override // yo8
    public final void s0(int i, int i2) {
        V0();
        this.a.s0(i, i2);
    }

    @Override // yo8
    public final void stop() {
        V0();
        this.a.stop();
    }

    @Override // yo8
    public final void t() {
        V0();
        this.a.t();
    }

    @Override // yo8
    public final void t0(int i, int i2, int i3) {
        V0();
        this.a.t0(i, i2, i3);
    }

    @Override // yo8
    public final lz6 u() {
        V0();
        return this.a.u();
    }

    @Override // yo8
    public final boolean u0() {
        V0();
        return this.a.u0();
    }

    @Override // yo8
    public final void v(boolean z) {
        V0();
        this.a.v(z);
    }

    @Override // yo8
    public final int v0() {
        V0();
        return this.a.v0();
    }

    @Override // yo8
    public final int w() {
        V0();
        return this.a.w();
    }

    @Override // yo8
    public final void w0(List list) {
        V0();
        this.a.w0(list);
    }

    @Override // yo8
    public final long x() {
        V0();
        return this.a.x();
    }

    @Override // yo8
    public final int x0() {
        V0();
        return this.a.x0();
    }

    @Override // yo8
    public final void y(wo8 wo8Var) {
        V0();
        synchronized (this.b) {
            ts4 ts4Var = (ts4) this.b.get(wo8Var);
            if (ts4Var == null) {
                ts4Var = new ts4(this, wo8Var);
            }
            this.a.y(ts4Var);
            this.b.put(wo8Var, ts4Var);
        }
    }

    @Override // yo8
    public final j2c y0() {
        V0();
        return this.a.y0();
    }

    @Override // yo8
    public final long z() {
        V0();
        return this.a.z();
    }

    @Override // yo8
    public final boolean z0() {
        V0();
        return this.a.z0();
    }
}
