// default package

import android.os.Looper;
import android.os.SystemClock;
import android.view.SurfaceHolder;
import java.util.IdentityHashMap;
import java.util.List;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class bn8 implements qm8 {
    public final qm8 a;
    public final IdentityHashMap b = new IdentityHashMap();

    public bn8(qm8 qm8Var) {
        this.a = qm8Var;
    }

    @Override // qm8
    public final int A() {
        V0();
        return this.a.A();
    }

    @Override // qm8
    public final void A0(int i, nx6 nx6Var) {
        V0();
        this.a.A0(i, nx6Var);
    }

    @Override // qm8
    public final ync B() {
        V0();
        return this.a.B();
    }

    @Override // qm8
    public final Looper B0() {
        return this.a.B0();
    }

    @Override // qm8
    public final void C() {
        V0();
        this.a.C();
    }

    @Override // qm8
    public final void C0() {
        V0();
        this.a.C0();
    }

    @Override // qm8
    public final float D() {
        V0();
        return this.a.D();
    }

    @Override // qm8
    public final void D0(nx6 nx6Var) {
        V0();
        this.a.D0(nx6Var);
    }

    @Override // qm8
    public final void E() {
        V0();
        this.a.E();
    }

    @Override // qm8
    public final void E0() {
        V0();
        this.a.E0();
    }

    @Override // qm8
    public final o00 F() {
        V0();
        return this.a.F();
    }

    @Override // qm8
    public final boolean F0() {
        V0();
        return this.a.F0();
    }

    @Override // qm8
    public final void G(int i, boolean z) {
        V0();
        this.a.G(i, z);
    }

    @Override // qm8
    public final o9c G0() {
        V0();
        return this.a.G0();
    }

    @Override // qm8
    public final vg3 H() {
        V0();
        return this.a.H();
    }

    @Override // qm8
    public final long H0() {
        V0();
        return this.a.H0();
    }

    @Override // qm8
    public final void I() {
        V0();
        this.a.I();
    }

    @Override // qm8
    public final void I0(int i) {
        V0();
        this.a.I0(i);
    }

    @Override // qm8
    public final void J(int i, int i2) {
        V0();
        this.a.J(i, i2);
    }

    @Override // qm8
    public final void J0() {
        V0();
        this.a.J0();
    }

    @Override // qm8
    public final void K(int i) {
        V0();
        this.a.K(i);
    }

    @Override // qm8
    public final void K0() {
        V0();
        this.a.K0();
    }

    @Override // qm8
    public final int L() {
        V0();
        return this.a.L();
    }

    @Override // qm8
    public final void L0() {
        V0();
        this.a.L0();
    }

    @Override // qm8
    public final void M(o9c o9cVar) {
        V0();
        this.a.M(o9cVar);
    }

    @Override // qm8
    public final vx6 M0() {
        V0();
        return this.a.M0();
    }

    @Override // qm8
    public final boolean N() {
        return this.a.N();
    }

    @Override // qm8
    public final void N0(List list) {
        V0();
        this.a.N0(list);
    }

    @Override // qm8
    public final void O(int i) {
        V0();
        this.a.O(i);
    }

    @Override // qm8
    public final long O0() {
        V0();
        return this.a.O0();
    }

    @Override // qm8
    public final void P(int i, int i2) {
        V0();
        this.a.P(i, i2);
    }

    @Override // qm8
    public final boolean P0() {
        V0();
        return this.a.P0();
    }

    @Override // qm8
    public final void Q(SurfaceHolder surfaceHolder) {
        V0();
        this.a.Q(surfaceHolder);
    }

    public final pm8 Q0() {
        long j;
        long j2;
        int i;
        int i2;
        boolean m0 = m0(16);
        boolean m02 = m0(17);
        int l0 = m02 ? l0() : 0;
        q4f.p(l0 >= 0);
        int A = m02 ? A() : 0;
        q4f.p(A >= 0);
        if (m02) {
            nzb y0 = y0();
            if (!y0.p()) {
                q4f.p(l0 < y0.o());
                mzb m = y0.m(l0, new mzb(), 0L);
                q4f.p(A == wjc.i(A, m.m, m.n));
            }
        }
        nx6 u = m0 ? u() : null;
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
        return new pm8(null, l0, u, null, A, j, j2, i, i2);
    }

    @Override // qm8
    public final void R(float f) {
        V0();
        this.a.R(f);
    }

    public final xga R0() {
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
        pm8 Q0 = Q0();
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
        return new xga(Q0, z, j5, j6, j7, i, j3, j, j2, j4);
    }

    @Override // qm8
    public final void S() {
        V0();
        this.a.S();
    }

    public final nx6 S0() {
        if (m0(16)) {
            return u();
        }
        return null;
    }

    @Override // qm8
    public final void T(List list, int i, long j) {
        V0();
        this.a.T(list, i, j);
    }

    public final nzb T0() {
        return m0(17) ? y0() : S0() != null ? new an8(this) : nzb.a;
    }

    @Override // qm8
    public final f84 U() {
        V0();
        return this.a.U();
    }

    public final vx6 U0() {
        return m0(18) ? M0() : vx6.M;
    }

    @Override // qm8
    public final void V(boolean z) {
        V0();
        this.a.V(z);
    }

    public final void V0() {
        q4f.p(Looper.myLooper() == this.a.B0());
    }

    @Override // qm8
    public final void W(int i) {
        V0();
        this.a.W(i);
    }

    @Override // qm8
    public final long X() {
        V0();
        return this.a.X();
    }

    @Override // qm8
    public final long Y() {
        V0();
        return this.a.Y();
    }

    @Override // qm8
    public final void Z(int i, List list) {
        V0();
        this.a.Z(i, list);
    }

    @Override // qm8
    public final void a() {
        V0();
        this.a.a();
    }

    @Override // qm8
    public final void a0() {
        V0();
        this.a.a0();
    }

    @Override // qm8
    public final void b() {
        V0();
        this.a.b();
    }

    @Override // qm8
    public final long b0() {
        V0();
        return this.a.b0();
    }

    @Override // qm8
    public final void c(bm8 bm8Var) {
        V0();
        this.a.c(bm8Var);
    }

    @Override // qm8
    public final boolean c0() {
        V0();
        return this.a.c0();
    }

    @Override // qm8
    public final void d(long j) {
        V0();
        this.a.d(j);
    }

    @Override // qm8
    public final void d0() {
        V0();
        this.a.d0();
    }

    @Override // qm8
    public final void e(float f) {
        V0();
        this.a.e(f);
    }

    @Override // qm8
    public final void e0(int i) {
        V0();
        this.a.e0(i);
    }

    @Override // qm8
    public final boolean f() {
        V0();
        return this.a.f();
    }

    @Override // qm8
    public final r9c f0() {
        V0();
        return this.a.f0();
    }

    @Override // qm8
    public final boolean g() {
        V0();
        return this.a.g();
    }

    @Override // qm8
    public final vx6 g0() {
        V0();
        return this.a.g0();
    }

    @Override // qm8
    public final long getDuration() {
        V0();
        return this.a.getDuration();
    }

    @Override // qm8
    public final int h() {
        V0();
        return this.a.h();
    }

    @Override // qm8
    public final m63 h0() {
        V0();
        return this.a.h0();
    }

    @Override // qm8
    public final bm8 i() {
        V0();
        return this.a.i();
    }

    @Override // qm8
    public final void i0(o00 o00Var, boolean z) {
        this.a.i0(o00Var, z);
    }

    @Override // qm8
    public final void j() {
        V0();
        this.a.j();
    }

    @Override // qm8
    public final void j0(vx6 vx6Var) {
        V0();
        this.a.j0(vx6Var);
    }

    @Override // qm8
    public final long k() {
        V0();
        return this.a.k();
    }

    @Override // qm8
    public final int k0() {
        V0();
        return this.a.k0();
    }

    @Override // qm8
    public final int l() {
        V0();
        return this.a.l();
    }

    @Override // qm8
    public final int l0() {
        V0();
        return this.a.l0();
    }

    @Override // qm8
    public final boolean m() {
        V0();
        return this.a.m();
    }

    @Override // qm8
    public final boolean m0(int i) {
        V0();
        return this.a.m0(i);
    }

    @Override // qm8
    public final long n() {
        V0();
        return this.a.n();
    }

    @Override // qm8
    public final void n0(int i) {
        V0();
        this.a.n0(i);
    }

    @Override // qm8
    public final long o() {
        V0();
        return this.a.o();
    }

    @Override // qm8
    public final void o0(boolean z) {
        V0();
        this.a.o0(z);
    }

    @Override // qm8
    public final void p(int i, long j) {
        V0();
        this.a.p(i, j);
    }

    @Override // qm8
    public final void p0(om8 om8Var) {
        V0();
        synchronized (this.b) {
            om8 om8Var2 = (om8) this.b.remove(om8Var);
            qm8 qm8Var = this.a;
            if (om8Var2 != null) {
                om8Var = om8Var2;
            }
            qm8Var.p0(om8Var);
        }
    }

    @Override // qm8
    public final mm8 q() {
        V0();
        return this.a.q();
    }

    @Override // qm8
    public final void q0(nx6 nx6Var) {
        V0();
        this.a.q0(nx6Var);
    }

    @Override // qm8
    public final void r(nx6 nx6Var, long j) {
        V0();
        this.a.r(nx6Var, j);
    }

    @Override // qm8
    public final void r0(List list, int i, int i2) {
        V0();
        this.a.r0(list, i, i2);
    }

    @Override // qm8
    public final boolean s() {
        V0();
        return this.a.s();
    }

    @Override // qm8
    public final void s0(int i, int i2) {
        V0();
        this.a.s0(i, i2);
    }

    @Override // qm8
    public final void stop() {
        V0();
        this.a.stop();
    }

    @Override // qm8
    public final void t() {
        V0();
        this.a.t();
    }

    @Override // qm8
    public final void t0(int i, int i2, int i3) {
        V0();
        this.a.t0(i, i2, i3);
    }

    @Override // qm8
    public final nx6 u() {
        V0();
        return this.a.u();
    }

    @Override // qm8
    public final boolean u0() {
        V0();
        return this.a.u0();
    }

    @Override // qm8
    public final void v(boolean z) {
        V0();
        this.a.v(z);
    }

    @Override // qm8
    public final int v0() {
        V0();
        return this.a.v0();
    }

    @Override // qm8
    public final int w() {
        V0();
        return this.a.w();
    }

    @Override // qm8
    public final void w0(List list) {
        V0();
        this.a.w0(list);
    }

    @Override // qm8
    public final long x() {
        V0();
        return this.a.x();
    }

    @Override // qm8
    public final int x0() {
        V0();
        return this.a.x0();
    }

    @Override // qm8
    public final void y(om8 om8Var) {
        V0();
        synchronized (this.b) {
            xr4 xr4Var = (xr4) this.b.get(om8Var);
            if (xr4Var == null) {
                xr4Var = new xr4(this, om8Var);
            }
            this.a.y(xr4Var);
            this.b.put(om8Var, xr4Var);
        }
    }

    @Override // qm8
    public final nzb y0() {
        V0();
        return this.a.y0();
    }

    @Override // qm8
    public final long z() {
        V0();
        return this.a.z();
    }

    @Override // qm8
    public final boolean z0() {
        V0();
        return this.a.z0();
    }
}
