// default package

import android.os.Looper;
import android.os.SystemClock;
import android.view.SurfaceHolder;
import java.util.IdentityHashMap;
import java.util.List;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class sq8 implements hq8 {
    public final hq8 a;
    public final IdentityHashMap b = new IdentityHashMap();

    public sq8(hq8 hq8Var) {
        this.a = hq8Var;
    }

    @Override // hq8
    public final int A() {
        V0();
        return this.a.A();
    }

    @Override // hq8
    public final void A0(int i, u07 u07Var) {
        V0();
        this.a.A0(i, u07Var);
    }

    @Override // hq8
    public final ahf B() {
        V0();
        return this.a.B();
    }

    @Override // hq8
    public final Looper B0() {
        return this.a.B0();
    }

    @Override // hq8
    public final void C() {
        V0();
        this.a.C();
    }

    @Override // hq8
    public final void C0() {
        V0();
        this.a.C0();
    }

    @Override // hq8
    public final float D() {
        V0();
        return this.a.D();
    }

    @Override // hq8
    public final void D0(u07 u07Var) {
        V0();
        this.a.D0(u07Var);
    }

    @Override // hq8
    public final void E() {
        V0();
        this.a.E();
    }

    @Override // hq8
    public final void E0() {
        V0();
        this.a.E0();
    }

    @Override // hq8
    public final n10 F() {
        V0();
        return this.a.F();
    }

    @Override // hq8
    public final boolean F0() {
        V0();
        return this.a.F0();
    }

    @Override // hq8
    public final void G(int i, boolean z) {
        V0();
        this.a.G(i, z);
    }

    @Override // hq8
    public final j0f G0() {
        V0();
        return this.a.G0();
    }

    @Override // hq8
    public final ii3 H() {
        V0();
        return this.a.H();
    }

    @Override // hq8
    public final long H0() {
        V0();
        return this.a.H0();
    }

    @Override // hq8
    public final void I() {
        V0();
        this.a.I();
    }

    @Override // hq8
    public final void I0(int i) {
        V0();
        this.a.I0(i);
    }

    @Override // hq8
    public final void J(int i, int i2) {
        V0();
        this.a.J(i, i2);
    }

    @Override // hq8
    public final void J0() {
        V0();
        this.a.J0();
    }

    @Override // hq8
    public final void K(int i) {
        V0();
        this.a.K(i);
    }

    @Override // hq8
    public final void K0() {
        V0();
        this.a.K0();
    }

    @Override // hq8
    public final int L() {
        V0();
        return this.a.L();
    }

    @Override // hq8
    public final void L0() {
        V0();
        this.a.L0();
    }

    @Override // hq8
    public final void M(j0f j0fVar) {
        V0();
        this.a.M(j0fVar);
    }

    @Override // hq8
    public final c17 M0() {
        V0();
        return this.a.M0();
    }

    @Override // hq8
    public final boolean N() {
        return this.a.N();
    }

    @Override // hq8
    public final void N0(List list) {
        V0();
        this.a.N0(list);
    }

    @Override // hq8
    public final void O(int i) {
        V0();
        this.a.O(i);
    }

    @Override // hq8
    public final long O0() {
        V0();
        return this.a.O0();
    }

    @Override // hq8
    public final void P(int i, int i2) {
        V0();
        this.a.P(i, i2);
    }

    @Override // hq8
    public final boolean P0() {
        V0();
        return this.a.P0();
    }

    @Override // hq8
    public final void Q(SurfaceHolder surfaceHolder) {
        V0();
        this.a.Q(surfaceHolder);
    }

    public final gq8 Q0() {
        long j;
        long j2;
        int i;
        int i2;
        boolean m0 = m0(16);
        boolean m02 = m0(17);
        int l0 = m02 ? l0() : 0;
        wyh.q(l0 >= 0);
        int A = m02 ? A() : 0;
        wyh.q(A >= 0);
        if (m02) {
            dqe y0 = y0();
            if (!y0.p()) {
                wyh.q(l0 < y0.o());
                cqe m = y0.m(l0, new cqe(), 0L);
                wyh.q(A == lbf.j(A, m.m, m.n));
            }
        }
        u07 u = m0 ? u() : null;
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
        return new gq8(null, l0, u, null, A, j, j2, i, i2);
    }

    @Override // hq8
    public final void R(float f) {
        V0();
        this.a.R(f);
    }

    public final dka R0() {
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
        gq8 Q0 = Q0();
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
        return new dka(Q0, z, j5, j6, j7, i, j3, j, j2, j4);
    }

    @Override // hq8
    public final void S() {
        V0();
        this.a.S();
    }

    public final u07 S0() {
        if (m0(16)) {
            return u();
        }
        return null;
    }

    @Override // hq8
    public final void T(List list, int i, long j) {
        V0();
        this.a.T(list, i, j);
    }

    public final dqe T0() {
        return m0(17) ? y0() : S0() != null ? new rq8(this) : dqe.a;
    }

    @Override // hq8
    public final o94 U() {
        V0();
        return this.a.U();
    }

    public final c17 U0() {
        return m0(18) ? M0() : c17.M;
    }

    @Override // hq8
    public final void V(boolean z) {
        V0();
        this.a.V(z);
    }

    public final void V0() {
        wyh.q(Looper.myLooper() == this.a.B0());
    }

    @Override // hq8
    public final void W(int i) {
        V0();
        this.a.W(i);
    }

    @Override // hq8
    public final long X() {
        V0();
        return this.a.X();
    }

    @Override // hq8
    public final long Y() {
        V0();
        return this.a.Y();
    }

    @Override // hq8
    public final void Z(int i, List list) {
        V0();
        this.a.Z(i, list);
    }

    @Override // hq8
    public final void a() {
        V0();
        this.a.a();
    }

    @Override // hq8
    public final void a0() {
        V0();
        this.a.a0();
    }

    @Override // hq8
    public final void b() {
        V0();
        this.a.b();
    }

    @Override // hq8
    public final long b0() {
        V0();
        return this.a.b0();
    }

    @Override // hq8
    public final void c(rp8 rp8Var) {
        V0();
        this.a.c(rp8Var);
    }

    @Override // hq8
    public final boolean c0() {
        V0();
        return this.a.c0();
    }

    @Override // hq8
    public final void d(long j) {
        V0();
        this.a.d(j);
    }

    @Override // hq8
    public final void d0() {
        V0();
        this.a.d0();
    }

    @Override // hq8
    public final void e(float f) {
        V0();
        this.a.e(f);
    }

    @Override // hq8
    public final void e0(int i) {
        V0();
        this.a.e0(i);
    }

    @Override // hq8
    public final boolean f() {
        V0();
        return this.a.f();
    }

    @Override // hq8
    public final l0f f0() {
        V0();
        return this.a.f0();
    }

    @Override // hq8
    public final boolean g() {
        V0();
        return this.a.g();
    }

    @Override // hq8
    public final c17 g0() {
        V0();
        return this.a.g0();
    }

    @Override // hq8
    public final long getDuration() {
        V0();
        return this.a.getDuration();
    }

    @Override // hq8
    public final int h() {
        V0();
        return this.a.h();
    }

    @Override // hq8
    public final l63 h0() {
        V0();
        return this.a.h0();
    }

    @Override // hq8
    public final void i() {
        V0();
        this.a.i();
    }

    @Override // hq8
    public final void i0(n10 n10Var, boolean z) {
        this.a.i0(n10Var, z);
    }

    @Override // hq8
    public final rp8 j() {
        V0();
        return this.a.j();
    }

    @Override // hq8
    public final void j0(c17 c17Var) {
        V0();
        this.a.j0(c17Var);
    }

    @Override // hq8
    public final long k() {
        V0();
        return this.a.k();
    }

    @Override // hq8
    public final int k0() {
        V0();
        return this.a.k0();
    }

    @Override // hq8
    public final int l() {
        V0();
        return this.a.l();
    }

    @Override // hq8
    public final int l0() {
        V0();
        return this.a.l0();
    }

    @Override // hq8
    public final boolean m() {
        V0();
        return this.a.m();
    }

    @Override // hq8
    public final boolean m0(int i) {
        V0();
        return this.a.m0(i);
    }

    @Override // hq8
    public final long n() {
        V0();
        return this.a.n();
    }

    @Override // hq8
    public final void n0(int i) {
        V0();
        this.a.n0(i);
    }

    @Override // hq8
    public final long o() {
        V0();
        return this.a.o();
    }

    @Override // hq8
    public final void o0(boolean z) {
        V0();
        this.a.o0(z);
    }

    @Override // hq8
    public final void p(int i, long j) {
        V0();
        this.a.p(i, j);
    }

    @Override // hq8
    public final void p0(fq8 fq8Var) {
        V0();
        synchronized (this.b) {
            fq8 fq8Var2 = (fq8) this.b.remove(fq8Var);
            hq8 hq8Var = this.a;
            if (fq8Var2 != null) {
                fq8Var = fq8Var2;
            }
            hq8Var.p0(fq8Var);
        }
    }

    @Override // hq8
    public final dq8 q() {
        V0();
        return this.a.q();
    }

    @Override // hq8
    public final void q0(u07 u07Var) {
        V0();
        this.a.q0(u07Var);
    }

    @Override // hq8
    public final void r(u07 u07Var, long j) {
        V0();
        this.a.r(u07Var, j);
    }

    @Override // hq8
    public final void r0(List list, int i, int i2) {
        V0();
        this.a.r0(list, i, i2);
    }

    @Override // hq8
    public final boolean s() {
        V0();
        return this.a.s();
    }

    @Override // hq8
    public final void s0(int i, int i2) {
        V0();
        this.a.s0(i, i2);
    }

    @Override // hq8
    public final void stop() {
        V0();
        this.a.stop();
    }

    @Override // hq8
    public final void t() {
        V0();
        this.a.t();
    }

    @Override // hq8
    public final void t0(int i, int i2, int i3) {
        V0();
        this.a.t0(i, i2, i3);
    }

    @Override // hq8
    public final u07 u() {
        V0();
        return this.a.u();
    }

    @Override // hq8
    public final boolean u0() {
        V0();
        return this.a.u0();
    }

    @Override // hq8
    public final void v(boolean z) {
        V0();
        this.a.v(z);
    }

    @Override // hq8
    public final int v0() {
        V0();
        return this.a.v0();
    }

    @Override // hq8
    public final int w() {
        V0();
        return this.a.w();
    }

    @Override // hq8
    public final void w0(List list) {
        V0();
        this.a.w0(list);
    }

    @Override // hq8
    public final long x() {
        V0();
        return this.a.x();
    }

    @Override // hq8
    public final int x0() {
        V0();
        return this.a.x0();
    }

    @Override // hq8
    public final void y(fq8 fq8Var) {
        V0();
        synchronized (this.b) {
            pt4 pt4Var = (pt4) this.b.get(fq8Var);
            if (pt4Var == null) {
                pt4Var = new pt4(this, fq8Var);
            }
            this.a.y(pt4Var);
            this.b.put(fq8Var, pt4Var);
        }
    }

    @Override // hq8
    public final dqe y0() {
        V0();
        return this.a.y0();
    }

    @Override // hq8
    public final long z() {
        V0();
        return this.a.z();
    }

    @Override // hq8
    public final boolean z0() {
        V0();
        return this.a.z0();
    }
}
