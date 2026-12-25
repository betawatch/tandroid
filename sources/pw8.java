// default package

import android.os.Looper;
import android.os.SystemClock;
import android.view.SurfaceHolder;
import java.util.IdentityHashMap;
import java.util.List;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class pw8 implements ew8 {
    public final ew8 a;
    public final IdentityHashMap b = new IdentityHashMap();

    public pw8(ew8 ew8Var) {
        this.a = ew8Var;
    }

    @Override // ew8
    public final int A() {
        V0();
        return this.a.A();
    }

    @Override // ew8
    public final void A0(int i, d67 d67Var) {
        V0();
        this.a.A0(i, d67Var);
    }

    @Override // ew8
    public final a2d B() {
        V0();
        return this.a.B();
    }

    @Override // ew8
    public final Looper B0() {
        return this.a.B0();
    }

    @Override // ew8
    public final void C() {
        V0();
        this.a.C();
    }

    @Override // ew8
    public final void C0() {
        V0();
        this.a.C0();
    }

    @Override // ew8
    public final float D() {
        V0();
        return this.a.D();
    }

    @Override // ew8
    public final void D0(d67 d67Var) {
        V0();
        this.a.D0(d67Var);
    }

    @Override // ew8
    public final void E() {
        V0();
        this.a.E();
    }

    @Override // ew8
    public final void E0() {
        V0();
        this.a.E0();
    }

    @Override // ew8
    public final e20 F() {
        V0();
        return this.a.F();
    }

    @Override // ew8
    public final boolean F0() {
        V0();
        return this.a.F0();
    }

    @Override // ew8
    public final void G(int i, boolean z) {
        V0();
        this.a.G(i, z);
    }

    @Override // ew8
    public final qlc G0() {
        V0();
        return this.a.G0();
    }

    @Override // ew8
    public final jl3 H() {
        V0();
        return this.a.H();
    }

    @Override // ew8
    public final long H0() {
        V0();
        return this.a.H0();
    }

    @Override // ew8
    public final void I() {
        V0();
        this.a.I();
    }

    @Override // ew8
    public final void I0(int i) {
        V0();
        this.a.I0(i);
    }

    @Override // ew8
    public final void J(int i, int i2) {
        V0();
        this.a.J(i, i2);
    }

    @Override // ew8
    public final void J0() {
        V0();
        this.a.J0();
    }

    @Override // ew8
    public final void K(int i) {
        V0();
        this.a.K(i);
    }

    @Override // ew8
    public final void K0() {
        V0();
        this.a.K0();
    }

    @Override // ew8
    public final int L() {
        V0();
        return this.a.L();
    }

    @Override // ew8
    public final void L0() {
        V0();
        this.a.L0();
    }

    @Override // ew8
    public final void M(qlc qlcVar) {
        V0();
        this.a.M(qlcVar);
    }

    @Override // ew8
    public final l67 M0() {
        V0();
        return this.a.M0();
    }

    @Override // ew8
    public final boolean N() {
        return this.a.N();
    }

    @Override // ew8
    public final void N0(List list) {
        V0();
        this.a.N0(list);
    }

    @Override // ew8
    public final void O(int i) {
        V0();
        this.a.O(i);
    }

    @Override // ew8
    public final long O0() {
        V0();
        return this.a.O0();
    }

    @Override // ew8
    public final void P(int i, int i2) {
        V0();
        this.a.P(i, i2);
    }

    @Override // ew8
    public final boolean P0() {
        V0();
        return this.a.P0();
    }

    @Override // ew8
    public final void Q(SurfaceHolder surfaceHolder) {
        V0();
        this.a.Q(surfaceHolder);
    }

    public final dw8 Q0() {
        long j;
        long j2;
        int i;
        int i2;
        boolean m0 = m0(16);
        boolean m02 = m0(17);
        int l0 = m02 ? l0() : 0;
        tjf.q(l0 >= 0);
        int A = m02 ? A() : 0;
        tjf.q(A >= 0);
        if (m02) {
            lbc y0 = y0();
            if (!y0.p()) {
                tjf.q(l0 < y0.o());
                kbc m = y0.m(l0, new kbc(), 0L);
                tjf.q(A == swc.j(A, m.m, m.n));
            }
        }
        d67 u = m0 ? u() : null;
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
        return new dw8(null, l0, u, null, A, j, j2, i, i2);
    }

    @Override // ew8
    public final void R(float f) {
        V0();
        this.a.R(f);
    }

    public final zra R0() {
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
        dw8 Q0 = Q0();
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
        return new zra(Q0, z, j5, j6, j7, i, j3, j, j2, j4);
    }

    @Override // ew8
    public final void S() {
        V0();
        this.a.S();
    }

    public final d67 S0() {
        if (m0(16)) {
            return u();
        }
        return null;
    }

    @Override // ew8
    public final void T(List list, int i, long j) {
        V0();
        this.a.T(list, i, j);
    }

    public final lbc T0() {
        return m0(17) ? y0() : S0() != null ? new ow8(this) : lbc.a;
    }

    @Override // ew8
    public final hd4 U() {
        V0();
        return this.a.U();
    }

    public final l67 U0() {
        return m0(18) ? M0() : l67.M;
    }

    @Override // ew8
    public final void V(boolean z) {
        V0();
        this.a.V(z);
    }

    public final void V0() {
        tjf.q(Looper.myLooper() == this.a.B0());
    }

    @Override // ew8
    public final void W(int i) {
        V0();
        this.a.W(i);
    }

    @Override // ew8
    public final long X() {
        V0();
        return this.a.X();
    }

    @Override // ew8
    public final long Y() {
        V0();
        return this.a.Y();
    }

    @Override // ew8
    public final void Z(int i, List list) {
        V0();
        this.a.Z(i, list);
    }

    @Override // ew8
    public final void a() {
        V0();
        this.a.a();
    }

    @Override // ew8
    public final void a0() {
        V0();
        this.a.a0();
    }

    @Override // ew8
    public final void b(ov8 ov8Var) {
        V0();
        this.a.b(ov8Var);
    }

    @Override // ew8
    public final long b0() {
        V0();
        return this.a.b0();
    }

    @Override // ew8
    public final void c(long j) {
        V0();
        this.a.c(j);
    }

    @Override // ew8
    public final boolean c0() {
        V0();
        return this.a.c0();
    }

    @Override // ew8
    public final void d() {
        V0();
        this.a.d();
    }

    @Override // ew8
    public final void d0() {
        V0();
        this.a.d0();
    }

    @Override // ew8
    public final void e(float f) {
        V0();
        this.a.e(f);
    }

    @Override // ew8
    public final void e0(int i) {
        V0();
        this.a.e0(i);
    }

    @Override // ew8
    public final boolean f() {
        V0();
        return this.a.f();
    }

    @Override // ew8
    public final tlc f0() {
        V0();
        return this.a.f0();
    }

    @Override // ew8
    public final boolean g() {
        V0();
        return this.a.g();
    }

    @Override // ew8
    public final l67 g0() {
        V0();
        return this.a.g0();
    }

    @Override // ew8
    public final long getDuration() {
        V0();
        return this.a.getDuration();
    }

    @Override // ew8
    public final int h() {
        V0();
        return this.a.h();
    }

    @Override // ew8
    public final n93 h0() {
        V0();
        return this.a.h0();
    }

    @Override // ew8
    public final void i() {
        V0();
        this.a.i();
    }

    @Override // ew8
    public final void i0(e20 e20Var, boolean z) {
        this.a.i0(e20Var, z);
    }

    @Override // ew8
    public final ov8 j() {
        V0();
        return this.a.j();
    }

    @Override // ew8
    public final void j0(l67 l67Var) {
        V0();
        this.a.j0(l67Var);
    }

    @Override // ew8
    public final long k() {
        V0();
        return this.a.k();
    }

    @Override // ew8
    public final int k0() {
        V0();
        return this.a.k0();
    }

    @Override // ew8
    public final int l() {
        V0();
        return this.a.l();
    }

    @Override // ew8
    public final int l0() {
        V0();
        return this.a.l0();
    }

    @Override // ew8
    public final boolean m() {
        V0();
        return this.a.m();
    }

    @Override // ew8
    public final boolean m0(int i) {
        V0();
        return this.a.m0(i);
    }

    @Override // ew8
    public final long n() {
        V0();
        return this.a.n();
    }

    @Override // ew8
    public final void n0(int i) {
        V0();
        this.a.n0(i);
    }

    @Override // ew8
    public final long o() {
        V0();
        return this.a.o();
    }

    @Override // ew8
    public final void o0(boolean z) {
        V0();
        this.a.o0(z);
    }

    @Override // ew8
    public final void p(int i, long j) {
        V0();
        this.a.p(i, j);
    }

    @Override // ew8
    public final void p0(cw8 cw8Var) {
        V0();
        synchronized (this.b) {
            cw8 cw8Var2 = (cw8) this.b.remove(cw8Var);
            ew8 ew8Var = this.a;
            if (cw8Var2 != null) {
                cw8Var = cw8Var2;
            }
            ew8Var.p0(cw8Var);
        }
    }

    @Override // ew8
    public final aw8 q() {
        V0();
        return this.a.q();
    }

    @Override // ew8
    public final void q0(d67 d67Var) {
        V0();
        this.a.q0(d67Var);
    }

    @Override // ew8
    public final void r(d67 d67Var, long j) {
        V0();
        this.a.r(d67Var, j);
    }

    @Override // ew8
    public final void r0(List list, int i, int i2) {
        V0();
        this.a.r0(list, i, i2);
    }

    @Override // ew8
    public final boolean s() {
        V0();
        return this.a.s();
    }

    @Override // ew8
    public final void s0(int i, int i2) {
        V0();
        this.a.s0(i, i2);
    }

    @Override // ew8
    public final void stop() {
        V0();
        this.a.stop();
    }

    @Override // ew8
    public final void t() {
        V0();
        this.a.t();
    }

    @Override // ew8
    public final void t0(int i, int i2, int i3) {
        V0();
        this.a.t0(i, i2, i3);
    }

    @Override // ew8
    public final d67 u() {
        V0();
        return this.a.u();
    }

    @Override // ew8
    public final boolean u0() {
        V0();
        return this.a.u0();
    }

    @Override // ew8
    public final void v(boolean z) {
        V0();
        this.a.v(z);
    }

    @Override // ew8
    public final int v0() {
        V0();
        return this.a.v0();
    }

    @Override // ew8
    public final int w() {
        V0();
        return this.a.w();
    }

    @Override // ew8
    public final void w0(List list) {
        V0();
        this.a.w0(list);
    }

    @Override // ew8
    public final long x() {
        V0();
        return this.a.x();
    }

    @Override // ew8
    public final int x0() {
        V0();
        return this.a.x0();
    }

    @Override // ew8
    public final void y(cw8 cw8Var) {
        V0();
        synchronized (this.b) {
            rx4 rx4Var = (rx4) this.b.get(cw8Var);
            if (rx4Var == null) {
                rx4Var = new rx4(this, cw8Var);
            }
            this.a.y(rx4Var);
            this.b.put(cw8Var, rx4Var);
        }
    }

    @Override // ew8
    public final lbc y0() {
        V0();
        return this.a.y0();
    }

    @Override // ew8
    public final long z() {
        V0();
        return this.a.z();
    }

    @Override // ew8
    public final boolean z0() {
        V0();
        return this.a.z0();
    }
}
