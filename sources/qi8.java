// default package

import android.os.Looper;
import android.os.SystemClock;
import android.view.SurfaceHolder;
import java.util.IdentityHashMap;
import java.util.List;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class qi8 implements fi8 {
    public final fi8 a;
    public final IdentityHashMap b = new IdentityHashMap();

    public qi8(fi8 fi8Var) {
        this.a = fi8Var;
    }

    @Override // fi8
    public final int A() {
        V0();
        return this.a.A();
    }

    @Override // fi8
    public final void A0(int i, ju6 ju6Var) {
        V0();
        this.a.A0(i, ju6Var);
    }

    @Override // fi8
    public final xic B() {
        V0();
        return this.a.B();
    }

    @Override // fi8
    public final Looper B0() {
        return this.a.B0();
    }

    @Override // fi8
    public final void C() {
        V0();
        this.a.C();
    }

    @Override // fi8
    public final void C0() {
        V0();
        this.a.C0();
    }

    @Override // fi8
    public final float D() {
        V0();
        return this.a.D();
    }

    @Override // fi8
    public final void D0(ju6 ju6Var) {
        V0();
        this.a.D0(ju6Var);
    }

    @Override // fi8
    public final void E() {
        V0();
        this.a.E();
    }

    @Override // fi8
    public final void E0() {
        V0();
        this.a.E0();
    }

    @Override // fi8
    public final nz F() {
        V0();
        return this.a.F();
    }

    @Override // fi8
    public final boolean F0() {
        V0();
        return this.a.F0();
    }

    @Override // fi8
    public final void G(int i, boolean z) {
        V0();
        this.a.G(i, z);
    }

    @Override // fi8
    public final t4c G0() {
        V0();
        return this.a.G0();
    }

    @Override // fi8
    public final gf3 H() {
        V0();
        return this.a.H();
    }

    @Override // fi8
    public final long H0() {
        V0();
        return this.a.H0();
    }

    @Override // fi8
    public final void I() {
        V0();
        this.a.I();
    }

    @Override // fi8
    public final void I0(int i) {
        V0();
        this.a.I0(i);
    }

    @Override // fi8
    public final void J(int i, int i2) {
        V0();
        this.a.J(i, i2);
    }

    @Override // fi8
    public final void J0() {
        V0();
        this.a.J0();
    }

    @Override // fi8
    public final void K(int i) {
        V0();
        this.a.K(i);
    }

    @Override // fi8
    public final void K0() {
        V0();
        this.a.K0();
    }

    @Override // fi8
    public final int L() {
        V0();
        return this.a.L();
    }

    @Override // fi8
    public final void L0() {
        V0();
        this.a.L0();
    }

    @Override // fi8
    public final void M(t4c t4cVar) {
        V0();
        this.a.M(t4cVar);
    }

    @Override // fi8
    public final ru6 M0() {
        V0();
        return this.a.M0();
    }

    @Override // fi8
    public final boolean N() {
        return this.a.N();
    }

    @Override // fi8
    public final void N0(List list) {
        V0();
        this.a.N0(list);
    }

    @Override // fi8
    public final void O(int i) {
        V0();
        this.a.O(i);
    }

    @Override // fi8
    public final long O0() {
        V0();
        return this.a.O0();
    }

    @Override // fi8
    public final void P(int i, int i2) {
        V0();
        this.a.P(i, i2);
    }

    @Override // fi8
    public final boolean P0() {
        V0();
        return this.a.P0();
    }

    @Override // fi8
    public final void Q(SurfaceHolder surfaceHolder) {
        V0();
        this.a.Q(surfaceHolder);
    }

    public final ei8 Q0() {
        long j;
        long j2;
        int i;
        int i2;
        boolean m0 = m0(16);
        boolean m02 = m0(17);
        int l0 = m02 ? l0() : 0;
        yye.p(l0 >= 0);
        int A = m02 ? A() : 0;
        yye.p(A >= 0);
        if (m02) {
            qub y0 = y0();
            if (!y0.p()) {
                yye.p(l0 < y0.o());
                pub m = y0.m(l0, new pub(), 0L);
                yye.p(A == xec.i(A, m.m, m.n));
            }
        }
        ju6 u = m0 ? u() : null;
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
        return new ei8(null, l0, u, null, A, j, j2, i, i2);
    }

    @Override // fi8
    public final void R(float f) {
        V0();
        this.a.R(f);
    }

    public final qca R0() {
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
        ei8 Q0 = Q0();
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
        return new qca(Q0, z, j5, j6, j7, i, j3, j, j2, j4);
    }

    @Override // fi8
    public final void S() {
        V0();
        this.a.S();
    }

    public final ju6 S0() {
        if (m0(16)) {
            return u();
        }
        return null;
    }

    @Override // fi8
    public final void T(List list, int i, long j) {
        V0();
        this.a.T(list, i, j);
    }

    public final qub T0() {
        return m0(17) ? y0() : S0() != null ? new pi8(this) : qub.a;
    }

    @Override // fi8
    public final n64 U() {
        V0();
        return this.a.U();
    }

    public final ru6 U0() {
        return m0(18) ? M0() : ru6.M;
    }

    @Override // fi8
    public final void V(boolean z) {
        V0();
        this.a.V(z);
    }

    public final void V0() {
        yye.p(Looper.myLooper() == this.a.B0());
    }

    @Override // fi8
    public final void W(int i) {
        V0();
        this.a.W(i);
    }

    @Override // fi8
    public final long X() {
        V0();
        return this.a.X();
    }

    @Override // fi8
    public final long Y() {
        V0();
        return this.a.Y();
    }

    @Override // fi8
    public final void Z(int i, List list) {
        V0();
        this.a.Z(i, list);
    }

    @Override // fi8
    public final void a() {
        V0();
        this.a.a();
    }

    @Override // fi8
    public final void a0() {
        V0();
        this.a.a0();
    }

    @Override // fi8
    public final void b() {
        V0();
        this.a.b();
    }

    @Override // fi8
    public final long b0() {
        V0();
        return this.a.b0();
    }

    @Override // fi8
    public final void c(qh8 qh8Var) {
        V0();
        this.a.c(qh8Var);
    }

    @Override // fi8
    public final boolean c0() {
        V0();
        return this.a.c0();
    }

    @Override // fi8
    public final void d(float f) {
        V0();
        this.a.d(f);
    }

    @Override // fi8
    public final void d0() {
        V0();
        this.a.d0();
    }

    @Override // fi8
    public final boolean e() {
        V0();
        return this.a.e();
    }

    @Override // fi8
    public final void e0(int i) {
        V0();
        this.a.e0(i);
    }

    @Override // fi8
    public final qh8 f() {
        V0();
        return this.a.f();
    }

    @Override // fi8
    public final w4c f0() {
        V0();
        return this.a.f0();
    }

    @Override // fi8
    public final void g(long j) {
        V0();
        this.a.g(j);
    }

    @Override // fi8
    public final ru6 g0() {
        V0();
        return this.a.g0();
    }

    @Override // fi8
    public final long getDuration() {
        V0();
        return this.a.getDuration();
    }

    @Override // fi8
    public final int h() {
        V0();
        return this.a.h();
    }

    @Override // fi8
    public final w43 h0() {
        V0();
        return this.a.h0();
    }

    @Override // fi8
    public final boolean i() {
        V0();
        return this.a.i();
    }

    @Override // fi8
    public final void i0(nz nzVar, boolean z) {
        this.a.i0(nzVar, z);
    }

    @Override // fi8
    public final void j() {
        V0();
        this.a.j();
    }

    @Override // fi8
    public final void j0(ru6 ru6Var) {
        V0();
        this.a.j0(ru6Var);
    }

    @Override // fi8
    public final long k() {
        V0();
        return this.a.k();
    }

    @Override // fi8
    public final int k0() {
        V0();
        return this.a.k0();
    }

    @Override // fi8
    public final int l() {
        V0();
        return this.a.l();
    }

    @Override // fi8
    public final int l0() {
        V0();
        return this.a.l0();
    }

    @Override // fi8
    public final boolean m() {
        V0();
        return this.a.m();
    }

    @Override // fi8
    public final boolean m0(int i) {
        V0();
        return this.a.m0(i);
    }

    @Override // fi8
    public final long n() {
        V0();
        return this.a.n();
    }

    @Override // fi8
    public final void n0(int i) {
        V0();
        this.a.n0(i);
    }

    @Override // fi8
    public final long o() {
        V0();
        return this.a.o();
    }

    @Override // fi8
    public final void o0(boolean z) {
        V0();
        this.a.o0(z);
    }

    @Override // fi8
    public final void p(int i, long j) {
        V0();
        this.a.p(i, j);
    }

    @Override // fi8
    public final void p0(di8 di8Var) {
        V0();
        synchronized (this.b) {
            di8 di8Var2 = (di8) this.b.remove(di8Var);
            fi8 fi8Var = this.a;
            if (di8Var2 != null) {
                di8Var = di8Var2;
            }
            fi8Var.p0(di8Var);
        }
    }

    @Override // fi8
    public final bi8 q() {
        V0();
        return this.a.q();
    }

    @Override // fi8
    public final void q0(ju6 ju6Var) {
        V0();
        this.a.q0(ju6Var);
    }

    @Override // fi8
    public final void r(ju6 ju6Var, long j) {
        V0();
        this.a.r(ju6Var, j);
    }

    @Override // fi8
    public final void r0(List list, int i, int i2) {
        V0();
        this.a.r0(list, i, i2);
    }

    @Override // fi8
    public final boolean s() {
        V0();
        return this.a.s();
    }

    @Override // fi8
    public final void s0(int i, int i2) {
        V0();
        this.a.s0(i, i2);
    }

    @Override // fi8
    public final void stop() {
        V0();
        this.a.stop();
    }

    @Override // fi8
    public final void t() {
        V0();
        this.a.t();
    }

    @Override // fi8
    public final void t0(int i, int i2, int i3) {
        V0();
        this.a.t0(i, i2, i3);
    }

    @Override // fi8
    public final ju6 u() {
        V0();
        return this.a.u();
    }

    @Override // fi8
    public final boolean u0() {
        V0();
        return this.a.u0();
    }

    @Override // fi8
    public final void v(boolean z) {
        V0();
        this.a.v(z);
    }

    @Override // fi8
    public final int v0() {
        V0();
        return this.a.v0();
    }

    @Override // fi8
    public final int w() {
        V0();
        return this.a.w();
    }

    @Override // fi8
    public final void w0(List list) {
        V0();
        this.a.w0(list);
    }

    @Override // fi8
    public final long x() {
        V0();
        return this.a.x();
    }

    @Override // fi8
    public final int x0() {
        V0();
        return this.a.x0();
    }

    @Override // fi8
    public final void y(di8 di8Var) {
        V0();
        synchronized (this.b) {
            tp4 tp4Var = (tp4) this.b.get(di8Var);
            if (tp4Var == null) {
                tp4Var = new tp4(this, di8Var);
            }
            this.a.y(tp4Var);
            this.b.put(di8Var, tp4Var);
        }
    }

    @Override // fi8
    public final qub y0() {
        V0();
        return this.a.y0();
    }

    @Override // fi8
    public final long z() {
        V0();
        return this.a.z();
    }

    @Override // fi8
    public final boolean z0() {
        V0();
        return this.a.z0();
    }
}
