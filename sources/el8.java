// default package

import android.os.Looper;
import android.os.SystemClock;
import android.view.SurfaceHolder;
import java.util.IdentityHashMap;
import java.util.List;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class el8 implements tk8 {
    public final tk8 a;
    public final IdentityHashMap b = new IdentityHashMap();

    public el8(tk8 tk8Var) {
        this.a = tk8Var;
    }

    @Override // tk8
    public final int A() {
        V0();
        return this.a.A();
    }

    @Override // tk8
    public final void A0(int i, iw6 iw6Var) {
        V0();
        this.a.A0(i, iw6Var);
    }

    @Override // tk8
    public final nlc B() {
        V0();
        return this.a.B();
    }

    @Override // tk8
    public final Looper B0() {
        return this.a.B0();
    }

    @Override // tk8
    public final void C() {
        V0();
        this.a.C();
    }

    @Override // tk8
    public final void C0() {
        V0();
        this.a.C0();
    }

    @Override // tk8
    public final float D() {
        V0();
        return this.a.D();
    }

    @Override // tk8
    public final void D0(iw6 iw6Var) {
        V0();
        this.a.D0(iw6Var);
    }

    @Override // tk8
    public final void E() {
        V0();
        this.a.E();
    }

    @Override // tk8
    public final void E0() {
        V0();
        this.a.E0();
    }

    @Override // tk8
    public final a00 F() {
        V0();
        return this.a.F();
    }

    @Override // tk8
    public final boolean F0() {
        V0();
        return this.a.F0();
    }

    @Override // tk8
    public final void G(int i, boolean z) {
        V0();
        this.a.G(i, z);
    }

    @Override // tk8
    public final h7c G0() {
        V0();
        return this.a.G0();
    }

    @Override // tk8
    public final cg3 H() {
        V0();
        return this.a.H();
    }

    @Override // tk8
    public final long H0() {
        V0();
        return this.a.H0();
    }

    @Override // tk8
    public final void I() {
        V0();
        this.a.I();
    }

    @Override // tk8
    public final void I0(int i) {
        V0();
        this.a.I0(i);
    }

    @Override // tk8
    public final void J(int i, int i2) {
        V0();
        this.a.J(i, i2);
    }

    @Override // tk8
    public final void J0() {
        V0();
        this.a.J0();
    }

    @Override // tk8
    public final void K(int i) {
        V0();
        this.a.K(i);
    }

    @Override // tk8
    public final void K0() {
        V0();
        this.a.K0();
    }

    @Override // tk8
    public final int L() {
        V0();
        return this.a.L();
    }

    @Override // tk8
    public final void L0() {
        V0();
        this.a.L0();
    }

    @Override // tk8
    public final void M(h7c h7cVar) {
        V0();
        this.a.M(h7cVar);
    }

    @Override // tk8
    public final qw6 M0() {
        V0();
        return this.a.M0();
    }

    @Override // tk8
    public final boolean N() {
        return this.a.N();
    }

    @Override // tk8
    public final void N0(List list) {
        V0();
        this.a.N0(list);
    }

    @Override // tk8
    public final void O(int i) {
        V0();
        this.a.O(i);
    }

    @Override // tk8
    public final long O0() {
        V0();
        return this.a.O0();
    }

    @Override // tk8
    public final void P(int i, int i2) {
        V0();
        this.a.P(i, i2);
    }

    @Override // tk8
    public final boolean P0() {
        V0();
        return this.a.P0();
    }

    @Override // tk8
    public final void Q(SurfaceHolder surfaceHolder) {
        V0();
        this.a.Q(surfaceHolder);
    }

    public final sk8 Q0() {
        long j;
        long j2;
        int i;
        int i2;
        boolean m0 = m0(16);
        boolean m02 = m0(17);
        int l0 = m02 ? l0() : 0;
        y1f.p(l0 >= 0);
        int A = m02 ? A() : 0;
        y1f.p(A >= 0);
        if (m02) {
            exb y0 = y0();
            if (!y0.p()) {
                y1f.p(l0 < y0.o());
                dxb m = y0.m(l0, new dxb(), 0L);
                y1f.p(A == mhc.i(A, m.m, m.n));
            }
        }
        iw6 u = m0 ? u() : null;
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
        return new sk8(null, l0, u, null, A, j, j2, i, i2);
    }

    @Override // tk8
    public final void R(float f) {
        V0();
        this.a.R(f);
    }

    public final bfa R0() {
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
        sk8 Q0 = Q0();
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
        return new bfa(Q0, z, j5, j6, j7, i, j3, j, j2, j4);
    }

    @Override // tk8
    public final void S() {
        V0();
        this.a.S();
    }

    public final iw6 S0() {
        if (m0(16)) {
            return u();
        }
        return null;
    }

    @Override // tk8
    public final void T(List list, int i, long j) {
        V0();
        this.a.T(list, i, j);
    }

    public final exb T0() {
        return m0(17) ? y0() : S0() != null ? new dl8(this) : exb.a;
    }

    @Override // tk8
    public final k74 U() {
        V0();
        return this.a.U();
    }

    public final qw6 U0() {
        return m0(18) ? M0() : qw6.M;
    }

    @Override // tk8
    public final void V(boolean z) {
        V0();
        this.a.V(z);
    }

    public final void V0() {
        y1f.p(Looper.myLooper() == this.a.B0());
    }

    @Override // tk8
    public final void W(int i) {
        V0();
        this.a.W(i);
    }

    @Override // tk8
    public final long X() {
        V0();
        return this.a.X();
    }

    @Override // tk8
    public final long Y() {
        V0();
        return this.a.Y();
    }

    @Override // tk8
    public final void Z(int i, List list) {
        V0();
        this.a.Z(i, list);
    }

    @Override // tk8
    public final void a() {
        V0();
        this.a.a();
    }

    @Override // tk8
    public final void a0() {
        V0();
        this.a.a0();
    }

    @Override // tk8
    public final void b() {
        V0();
        this.a.b();
    }

    @Override // tk8
    public final long b0() {
        V0();
        return this.a.b0();
    }

    @Override // tk8
    public final void c(ek8 ek8Var) {
        V0();
        this.a.c(ek8Var);
    }

    @Override // tk8
    public final boolean c0() {
        V0();
        return this.a.c0();
    }

    @Override // tk8
    public final void d(long j) {
        V0();
        this.a.d(j);
    }

    @Override // tk8
    public final void d0() {
        V0();
        this.a.d0();
    }

    @Override // tk8
    public final void e(float f) {
        V0();
        this.a.e(f);
    }

    @Override // tk8
    public final void e0(int i) {
        V0();
        this.a.e0(i);
    }

    @Override // tk8
    public final boolean f() {
        V0();
        return this.a.f();
    }

    @Override // tk8
    public final k7c f0() {
        V0();
        return this.a.f0();
    }

    @Override // tk8
    public final boolean g() {
        V0();
        return this.a.g();
    }

    @Override // tk8
    public final qw6 g0() {
        V0();
        return this.a.g0();
    }

    @Override // tk8
    public final long getDuration() {
        V0();
        return this.a.getDuration();
    }

    @Override // tk8
    public final int h() {
        V0();
        return this.a.h();
    }

    @Override // tk8
    public final t53 h0() {
        V0();
        return this.a.h0();
    }

    @Override // tk8
    public final ek8 i() {
        V0();
        return this.a.i();
    }

    @Override // tk8
    public final void i0(a00 a00Var, boolean z) {
        this.a.i0(a00Var, z);
    }

    @Override // tk8
    public final void j() {
        V0();
        this.a.j();
    }

    @Override // tk8
    public final void j0(qw6 qw6Var) {
        V0();
        this.a.j0(qw6Var);
    }

    @Override // tk8
    public final long k() {
        V0();
        return this.a.k();
    }

    @Override // tk8
    public final int k0() {
        V0();
        return this.a.k0();
    }

    @Override // tk8
    public final int l() {
        V0();
        return this.a.l();
    }

    @Override // tk8
    public final int l0() {
        V0();
        return this.a.l0();
    }

    @Override // tk8
    public final boolean m() {
        V0();
        return this.a.m();
    }

    @Override // tk8
    public final boolean m0(int i) {
        V0();
        return this.a.m0(i);
    }

    @Override // tk8
    public final long n() {
        V0();
        return this.a.n();
    }

    @Override // tk8
    public final void n0(int i) {
        V0();
        this.a.n0(i);
    }

    @Override // tk8
    public final long o() {
        V0();
        return this.a.o();
    }

    @Override // tk8
    public final void o0(boolean z) {
        V0();
        this.a.o0(z);
    }

    @Override // tk8
    public final void p(int i, long j) {
        V0();
        this.a.p(i, j);
    }

    @Override // tk8
    public final void p0(rk8 rk8Var) {
        V0();
        synchronized (this.b) {
            rk8 rk8Var2 = (rk8) this.b.remove(rk8Var);
            tk8 tk8Var = this.a;
            if (rk8Var2 != null) {
                rk8Var = rk8Var2;
            }
            tk8Var.p0(rk8Var);
        }
    }

    @Override // tk8
    public final pk8 q() {
        V0();
        return this.a.q();
    }

    @Override // tk8
    public final void q0(iw6 iw6Var) {
        V0();
        this.a.q0(iw6Var);
    }

    @Override // tk8
    public final void r(iw6 iw6Var, long j) {
        V0();
        this.a.r(iw6Var, j);
    }

    @Override // tk8
    public final void r0(List list, int i, int i2) {
        V0();
        this.a.r0(list, i, i2);
    }

    @Override // tk8
    public final boolean s() {
        V0();
        return this.a.s();
    }

    @Override // tk8
    public final void s0(int i, int i2) {
        V0();
        this.a.s0(i, i2);
    }

    @Override // tk8
    public final void stop() {
        V0();
        this.a.stop();
    }

    @Override // tk8
    public final void t() {
        V0();
        this.a.t();
    }

    @Override // tk8
    public final void t0(int i, int i2, int i3) {
        V0();
        this.a.t0(i, i2, i3);
    }

    @Override // tk8
    public final iw6 u() {
        V0();
        return this.a.u();
    }

    @Override // tk8
    public final boolean u0() {
        V0();
        return this.a.u0();
    }

    @Override // tk8
    public final void v(boolean z) {
        V0();
        this.a.v(z);
    }

    @Override // tk8
    public final int v0() {
        V0();
        return this.a.v0();
    }

    @Override // tk8
    public final int w() {
        V0();
        return this.a.w();
    }

    @Override // tk8
    public final void w0(List list) {
        V0();
        this.a.w0(list);
    }

    @Override // tk8
    public final long x() {
        V0();
        return this.a.x();
    }

    @Override // tk8
    public final int x0() {
        V0();
        return this.a.x0();
    }

    @Override // tk8
    public final void y(rk8 rk8Var) {
        V0();
        synchronized (this.b) {
            uq4 uq4Var = (uq4) this.b.get(rk8Var);
            if (uq4Var == null) {
                uq4Var = new uq4(this, rk8Var);
            }
            this.a.y(uq4Var);
            this.b.put(rk8Var, uq4Var);
        }
    }

    @Override // tk8
    public final exb y0() {
        V0();
        return this.a.y0();
    }

    @Override // tk8
    public final long z() {
        V0();
        return this.a.z();
    }

    @Override // tk8
    public final boolean z0() {
        V0();
        return this.a.z0();
    }
}
