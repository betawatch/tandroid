// default package

import android.os.Looper;
import android.os.SystemClock;
import android.view.SurfaceHolder;
import java.util.IdentityHashMap;
import java.util.List;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ap8 implements po8 {
    public final po8 a;
    public final IdentityHashMap b = new IdentityHashMap();

    public ap8(po8 po8Var) {
        this.a = po8Var;
    }

    @Override // po8
    public final int A() {
        V0();
        return this.a.A();
    }

    @Override // po8
    public final void A0(int i, nz6 nz6Var) {
        V0();
        this.a.A0(i, nz6Var);
    }

    @Override // po8
    public final edf B() {
        V0();
        return this.a.B();
    }

    @Override // po8
    public final Looper B0() {
        return this.a.B0();
    }

    @Override // po8
    public final void C() {
        V0();
        this.a.C();
    }

    @Override // po8
    public final void C0() {
        V0();
        this.a.C0();
    }

    @Override // po8
    public final float D() {
        V0();
        return this.a.D();
    }

    @Override // po8
    public final void D0(nz6 nz6Var) {
        V0();
        this.a.D0(nz6Var);
    }

    @Override // po8
    public final void E() {
        V0();
        this.a.E();
    }

    @Override // po8
    public final void E0() {
        V0();
        this.a.E0();
    }

    @Override // po8
    public final n10 F() {
        V0();
        return this.a.F();
    }

    @Override // po8
    public final boolean F0() {
        V0();
        return this.a.F0();
    }

    @Override // po8
    public final void G(int i, boolean z) {
        V0();
        this.a.G(i, z);
    }

    @Override // po8
    public final fxe G0() {
        V0();
        return this.a.G0();
    }

    @Override // po8
    public final hi3 H() {
        V0();
        return this.a.H();
    }

    @Override // po8
    public final long H0() {
        V0();
        return this.a.H0();
    }

    @Override // po8
    public final void I() {
        V0();
        this.a.I();
    }

    @Override // po8
    public final void I0(int i) {
        V0();
        this.a.I0(i);
    }

    @Override // po8
    public final void J(int i, int i2) {
        V0();
        this.a.J(i, i2);
    }

    @Override // po8
    public final void J0() {
        V0();
        this.a.J0();
    }

    @Override // po8
    public final void K(int i) {
        V0();
        this.a.K(i);
    }

    @Override // po8
    public final void K0() {
        V0();
        this.a.K0();
    }

    @Override // po8
    public final int L() {
        V0();
        return this.a.L();
    }

    @Override // po8
    public final void L0() {
        V0();
        this.a.L0();
    }

    @Override // po8
    public final void M(fxe fxeVar) {
        V0();
        this.a.M(fxeVar);
    }

    @Override // po8
    public final vz6 M0() {
        V0();
        return this.a.M0();
    }

    @Override // po8
    public final boolean N() {
        return this.a.N();
    }

    @Override // po8
    public final void N0(List list) {
        V0();
        this.a.N0(list);
    }

    @Override // po8
    public final void O(int i) {
        V0();
        this.a.O(i);
    }

    @Override // po8
    public final long O0() {
        V0();
        return this.a.O0();
    }

    @Override // po8
    public final void P(int i, int i2) {
        V0();
        this.a.P(i, i2);
    }

    @Override // po8
    public final boolean P0() {
        V0();
        return this.a.P0();
    }

    @Override // po8
    public final void Q(SurfaceHolder surfaceHolder) {
        V0();
        this.a.Q(surfaceHolder);
    }

    public final oo8 Q0() {
        long j;
        long j2;
        int i;
        int i2;
        boolean m0 = m0(16);
        boolean m02 = m0(17);
        int l0 = m02 ? l0() : 0;
        evh.q(l0 >= 0);
        int A = m02 ? A() : 0;
        evh.q(A >= 0);
        if (m02) {
            cne y0 = y0();
            if (!y0.p()) {
                evh.q(l0 < y0.o());
                bne m = y0.m(l0, new bne(), 0L);
                evh.q(A == t7f.j(A, m.m, m.n));
            }
        }
        nz6 u = m0 ? u() : null;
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
        return new oo8(null, l0, u, null, A, j, j2, i, i2);
    }

    @Override // po8
    public final void R(float f) {
        V0();
        this.a.R(f);
    }

    public final jia R0() {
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
        oo8 Q0 = Q0();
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
        return new jia(Q0, z, j5, j6, j7, i, j3, j, j2, j4);
    }

    @Override // po8
    public final void S() {
        V0();
        this.a.S();
    }

    public final nz6 S0() {
        if (m0(16)) {
            return u();
        }
        return null;
    }

    @Override // po8
    public final void T(List list, int i, long j) {
        V0();
        this.a.T(list, i, j);
    }

    public final cne T0() {
        return m0(17) ? y0() : S0() != null ? new zo8(this) : cne.a;
    }

    @Override // po8
    public final n94 U() {
        V0();
        return this.a.U();
    }

    public final vz6 U0() {
        return m0(18) ? M0() : vz6.M;
    }

    @Override // po8
    public final void V(boolean z) {
        V0();
        this.a.V(z);
    }

    public final void V0() {
        evh.q(Looper.myLooper() == this.a.B0());
    }

    @Override // po8
    public final void W(int i) {
        V0();
        this.a.W(i);
    }

    @Override // po8
    public final long X() {
        V0();
        return this.a.X();
    }

    @Override // po8
    public final long Y() {
        V0();
        return this.a.Y();
    }

    @Override // po8
    public final void Z(int i, List list) {
        V0();
        this.a.Z(i, list);
    }

    @Override // po8
    public final void a() {
        V0();
        this.a.a();
    }

    @Override // po8
    public final void a0() {
        V0();
        this.a.a0();
    }

    @Override // po8
    public final void b() {
        V0();
        this.a.b();
    }

    @Override // po8
    public final long b0() {
        V0();
        return this.a.b0();
    }

    @Override // po8
    public final void c(zn8 zn8Var) {
        V0();
        this.a.c(zn8Var);
    }

    @Override // po8
    public final boolean c0() {
        V0();
        return this.a.c0();
    }

    @Override // po8
    public final void d(long j) {
        V0();
        this.a.d(j);
    }

    @Override // po8
    public final void d0() {
        V0();
        this.a.d0();
    }

    @Override // po8
    public final void e(float f) {
        V0();
        this.a.e(f);
    }

    @Override // po8
    public final void e0(int i) {
        V0();
        this.a.e0(i);
    }

    @Override // po8
    public final boolean f() {
        V0();
        return this.a.f();
    }

    @Override // po8
    public final ixe f0() {
        V0();
        return this.a.f0();
    }

    @Override // po8
    public final boolean g() {
        V0();
        return this.a.g();
    }

    @Override // po8
    public final vz6 g0() {
        V0();
        return this.a.g0();
    }

    @Override // po8
    public final long getDuration() {
        V0();
        return this.a.getDuration();
    }

    @Override // po8
    public final int h() {
        V0();
        return this.a.h();
    }

    @Override // po8
    public final k63 h0() {
        V0();
        return this.a.h0();
    }

    @Override // po8
    public final void i() {
        V0();
        this.a.i();
    }

    @Override // po8
    public final void i0(n10 n10Var, boolean z) {
        this.a.i0(n10Var, z);
    }

    @Override // po8
    public final zn8 j() {
        V0();
        return this.a.j();
    }

    @Override // po8
    public final void j0(vz6 vz6Var) {
        V0();
        this.a.j0(vz6Var);
    }

    @Override // po8
    public final long k() {
        V0();
        return this.a.k();
    }

    @Override // po8
    public final int k0() {
        V0();
        return this.a.k0();
    }

    @Override // po8
    public final int l() {
        V0();
        return this.a.l();
    }

    @Override // po8
    public final int l0() {
        V0();
        return this.a.l0();
    }

    @Override // po8
    public final boolean m() {
        V0();
        return this.a.m();
    }

    @Override // po8
    public final boolean m0(int i) {
        V0();
        return this.a.m0(i);
    }

    @Override // po8
    public final long n() {
        V0();
        return this.a.n();
    }

    @Override // po8
    public final void n0(int i) {
        V0();
        this.a.n0(i);
    }

    @Override // po8
    public final long o() {
        V0();
        return this.a.o();
    }

    @Override // po8
    public final void o0(boolean z) {
        V0();
        this.a.o0(z);
    }

    @Override // po8
    public final void p(int i, long j) {
        V0();
        this.a.p(i, j);
    }

    @Override // po8
    public final void p0(no8 no8Var) {
        V0();
        synchronized (this.b) {
            no8 no8Var2 = (no8) this.b.remove(no8Var);
            po8 po8Var = this.a;
            if (no8Var2 != null) {
                no8Var = no8Var2;
            }
            po8Var.p0(no8Var);
        }
    }

    @Override // po8
    public final lo8 q() {
        V0();
        return this.a.q();
    }

    @Override // po8
    public final void q0(nz6 nz6Var) {
        V0();
        this.a.q0(nz6Var);
    }

    @Override // po8
    public final void r(nz6 nz6Var, long j) {
        V0();
        this.a.r(nz6Var, j);
    }

    @Override // po8
    public final void r0(List list, int i, int i2) {
        V0();
        this.a.r0(list, i, i2);
    }

    @Override // po8
    public final boolean s() {
        V0();
        return this.a.s();
    }

    @Override // po8
    public final void s0(int i, int i2) {
        V0();
        this.a.s0(i, i2);
    }

    @Override // po8
    public final void stop() {
        V0();
        this.a.stop();
    }

    @Override // po8
    public final void t() {
        V0();
        this.a.t();
    }

    @Override // po8
    public final void t0(int i, int i2, int i3) {
        V0();
        this.a.t0(i, i2, i3);
    }

    @Override // po8
    public final nz6 u() {
        V0();
        return this.a.u();
    }

    @Override // po8
    public final boolean u0() {
        V0();
        return this.a.u0();
    }

    @Override // po8
    public final void v(boolean z) {
        V0();
        this.a.v(z);
    }

    @Override // po8
    public final int v0() {
        V0();
        return this.a.v0();
    }

    @Override // po8
    public final int w() {
        V0();
        return this.a.w();
    }

    @Override // po8
    public final void w0(List list) {
        V0();
        this.a.w0(list);
    }

    @Override // po8
    public final long x() {
        V0();
        return this.a.x();
    }

    @Override // po8
    public final int x0() {
        V0();
        return this.a.x0();
    }

    @Override // po8
    public final void y(no8 no8Var) {
        V0();
        synchronized (this.b) {
            ot4 ot4Var = (ot4) this.b.get(no8Var);
            if (ot4Var == null) {
                ot4Var = new ot4(this, no8Var);
            }
            this.a.y(ot4Var);
            this.b.put(no8Var, ot4Var);
        }
    }

    @Override // po8
    public final cne y0() {
        V0();
        return this.a.y0();
    }

    @Override // po8
    public final long z() {
        V0();
        return this.a.z();
    }

    @Override // po8
    public final boolean z0() {
        V0();
        return this.a.z0();
    }
}
