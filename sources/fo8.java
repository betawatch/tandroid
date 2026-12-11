// default package

import android.os.Looper;
import android.os.SystemClock;
import android.view.SurfaceHolder;
import java.util.IdentityHashMap;
import java.util.List;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class fo8 implements un8 {
    public final un8 a;
    public final IdentityHashMap b = new IdentityHashMap();

    public fo8(un8 un8Var) {
        this.a = un8Var;
    }

    @Override // un8
    public final int A() {
        V0();
        return this.a.A();
    }

    @Override // un8
    public final void A0(int i, my6 my6Var) {
        V0();
        this.a.A0(i, my6Var);
    }

    @Override // un8
    public final poc B() {
        V0();
        return this.a.B();
    }

    @Override // un8
    public final Looper B0() {
        return this.a.B0();
    }

    @Override // un8
    public final void C() {
        V0();
        this.a.C();
    }

    @Override // un8
    public final void C0() {
        V0();
        this.a.C0();
    }

    @Override // un8
    public final float D() {
        V0();
        return this.a.D();
    }

    @Override // un8
    public final void D0(my6 my6Var) {
        V0();
        this.a.D0(my6Var);
    }

    @Override // un8
    public final void E() {
        V0();
        this.a.E();
    }

    @Override // un8
    public final void E0() {
        V0();
        this.a.E0();
    }

    @Override // un8
    public final x00 F() {
        V0();
        return this.a.F();
    }

    @Override // un8
    public final boolean F0() {
        V0();
        return this.a.F0();
    }

    @Override // un8
    public final void G(int i, boolean z) {
        V0();
        this.a.G(i, z);
    }

    @Override // un8
    public final iac G0() {
        V0();
        return this.a.G0();
    }

    @Override // un8
    public final fh3 H() {
        V0();
        return this.a.H();
    }

    @Override // un8
    public final long H0() {
        V0();
        return this.a.H0();
    }

    @Override // un8
    public final void I() {
        V0();
        this.a.I();
    }

    @Override // un8
    public final void I0(int i) {
        V0();
        this.a.I0(i);
    }

    @Override // un8
    public final void J(int i, int i2) {
        V0();
        this.a.J(i, i2);
    }

    @Override // un8
    public final void J0() {
        V0();
        this.a.J0();
    }

    @Override // un8
    public final void K(int i) {
        V0();
        this.a.K(i);
    }

    @Override // un8
    public final void K0() {
        V0();
        this.a.K0();
    }

    @Override // un8
    public final int L() {
        V0();
        return this.a.L();
    }

    @Override // un8
    public final void L0() {
        V0();
        this.a.L0();
    }

    @Override // un8
    public final void M(iac iacVar) {
        V0();
        this.a.M(iacVar);
    }

    @Override // un8
    public final uy6 M0() {
        V0();
        return this.a.M0();
    }

    @Override // un8
    public final boolean N() {
        return this.a.N();
    }

    @Override // un8
    public final void N0(List list) {
        V0();
        this.a.N0(list);
    }

    @Override // un8
    public final void O(int i) {
        V0();
        this.a.O(i);
    }

    @Override // un8
    public final long O0() {
        V0();
        return this.a.O0();
    }

    @Override // un8
    public final void P(int i, int i2) {
        V0();
        this.a.P(i, i2);
    }

    @Override // un8
    public final boolean P0() {
        V0();
        return this.a.P0();
    }

    @Override // un8
    public final void Q(SurfaceHolder surfaceHolder) {
        V0();
        this.a.Q(surfaceHolder);
    }

    public final tn8 Q0() {
        long j;
        long j2;
        int i;
        int i2;
        boolean m0 = m0(16);
        boolean m02 = m0(17);
        int l0 = m02 ? l0() : 0;
        g5f.p(l0 >= 0);
        int A = m02 ? A() : 0;
        g5f.p(A >= 0);
        if (m02) {
            j0c y0 = y0();
            if (!y0.p()) {
                g5f.p(l0 < y0.o());
                i0c m = y0.m(l0, new i0c(), 0L);
                g5f.p(A == nkc.i(A, m.m, m.n));
            }
        }
        my6 u = m0 ? u() : null;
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
        return new tn8(null, l0, u, null, A, j, j2, i, i2);
    }

    @Override // un8
    public final void R(float f) {
        V0();
        this.a.R(f);
    }

    public final vha R0() {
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
        tn8 Q0 = Q0();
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
        return new vha(Q0, z, j5, j6, j7, i, j3, j, j2, j4);
    }

    @Override // un8
    public final void S() {
        V0();
        this.a.S();
    }

    public final my6 S0() {
        if (m0(16)) {
            return u();
        }
        return null;
    }

    @Override // un8
    public final void T(List list, int i, long j) {
        V0();
        this.a.T(list, i, j);
    }

    public final j0c T0() {
        return m0(17) ? y0() : S0() != null ? new eo8(this) : j0c.a;
    }

    @Override // un8
    public final m84 U() {
        V0();
        return this.a.U();
    }

    public final uy6 U0() {
        return m0(18) ? M0() : uy6.M;
    }

    @Override // un8
    public final void V(boolean z) {
        V0();
        this.a.V(z);
    }

    public final void V0() {
        g5f.p(Looper.myLooper() == this.a.B0());
    }

    @Override // un8
    public final void W(int i) {
        V0();
        this.a.W(i);
    }

    @Override // un8
    public final long X() {
        V0();
        return this.a.X();
    }

    @Override // un8
    public final long Y() {
        V0();
        return this.a.Y();
    }

    @Override // un8
    public final void Z(int i, List list) {
        V0();
        this.a.Z(i, list);
    }

    @Override // un8
    public final void a() {
        V0();
        this.a.a();
    }

    @Override // un8
    public final void a0() {
        V0();
        this.a.a0();
    }

    @Override // un8
    public final void b() {
        V0();
        this.a.b();
    }

    @Override // un8
    public final long b0() {
        V0();
        return this.a.b0();
    }

    @Override // un8
    public final void c(fn8 fn8Var) {
        V0();
        this.a.c(fn8Var);
    }

    @Override // un8
    public final boolean c0() {
        V0();
        return this.a.c0();
    }

    @Override // un8
    public final void d(float f) {
        V0();
        this.a.d(f);
    }

    @Override // un8
    public final void d0() {
        V0();
        this.a.d0();
    }

    @Override // un8
    public final void e(long j) {
        V0();
        this.a.e(j);
    }

    @Override // un8
    public final void e0(int i) {
        V0();
        this.a.e0(i);
    }

    @Override // un8
    public final boolean f() {
        V0();
        return this.a.f();
    }

    @Override // un8
    public final lac f0() {
        V0();
        return this.a.f0();
    }

    @Override // un8
    public final boolean g() {
        V0();
        return this.a.g();
    }

    @Override // un8
    public final uy6 g0() {
        V0();
        return this.a.g0();
    }

    @Override // un8
    public final long getDuration() {
        V0();
        return this.a.getDuration();
    }

    @Override // un8
    public final int h() {
        V0();
        return this.a.h();
    }

    @Override // un8
    public final u63 h0() {
        V0();
        return this.a.h0();
    }

    @Override // un8
    public final void i() {
        V0();
        this.a.i();
    }

    @Override // un8
    public final void i0(x00 x00Var, boolean z) {
        this.a.i0(x00Var, z);
    }

    @Override // un8
    public final fn8 j() {
        V0();
        return this.a.j();
    }

    @Override // un8
    public final void j0(uy6 uy6Var) {
        V0();
        this.a.j0(uy6Var);
    }

    @Override // un8
    public final long k() {
        V0();
        return this.a.k();
    }

    @Override // un8
    public final int k0() {
        V0();
        return this.a.k0();
    }

    @Override // un8
    public final int l() {
        V0();
        return this.a.l();
    }

    @Override // un8
    public final int l0() {
        V0();
        return this.a.l0();
    }

    @Override // un8
    public final boolean m() {
        V0();
        return this.a.m();
    }

    @Override // un8
    public final boolean m0(int i) {
        V0();
        return this.a.m0(i);
    }

    @Override // un8
    public final long n() {
        V0();
        return this.a.n();
    }

    @Override // un8
    public final void n0(int i) {
        V0();
        this.a.n0(i);
    }

    @Override // un8
    public final long o() {
        V0();
        return this.a.o();
    }

    @Override // un8
    public final void o0(boolean z) {
        V0();
        this.a.o0(z);
    }

    @Override // un8
    public final void p(int i, long j) {
        V0();
        this.a.p(i, j);
    }

    @Override // un8
    public final void p0(sn8 sn8Var) {
        V0();
        synchronized (this.b) {
            sn8 sn8Var2 = (sn8) this.b.remove(sn8Var);
            un8 un8Var = this.a;
            if (sn8Var2 != null) {
                sn8Var = sn8Var2;
            }
            un8Var.p0(sn8Var);
        }
    }

    @Override // un8
    public final qn8 q() {
        V0();
        return this.a.q();
    }

    @Override // un8
    public final void q0(my6 my6Var) {
        V0();
        this.a.q0(my6Var);
    }

    @Override // un8
    public final void r(my6 my6Var, long j) {
        V0();
        this.a.r(my6Var, j);
    }

    @Override // un8
    public final void r0(List list, int i, int i2) {
        V0();
        this.a.r0(list, i, i2);
    }

    @Override // un8
    public final boolean s() {
        V0();
        return this.a.s();
    }

    @Override // un8
    public final void s0(int i, int i2) {
        V0();
        this.a.s0(i, i2);
    }

    @Override // un8
    public final void stop() {
        V0();
        this.a.stop();
    }

    @Override // un8
    public final void t() {
        V0();
        this.a.t();
    }

    @Override // un8
    public final void t0(int i, int i2, int i3) {
        V0();
        this.a.t0(i, i2, i3);
    }

    @Override // un8
    public final my6 u() {
        V0();
        return this.a.u();
    }

    @Override // un8
    public final boolean u0() {
        V0();
        return this.a.u0();
    }

    @Override // un8
    public final void v(boolean z) {
        V0();
        this.a.v(z);
    }

    @Override // un8
    public final int v0() {
        V0();
        return this.a.v0();
    }

    @Override // un8
    public final int w() {
        V0();
        return this.a.w();
    }

    @Override // un8
    public final void w0(List list) {
        V0();
        this.a.w0(list);
    }

    @Override // un8
    public final long x() {
        V0();
        return this.a.x();
    }

    @Override // un8
    public final int x0() {
        V0();
        return this.a.x0();
    }

    @Override // un8
    public final void y(sn8 sn8Var) {
        V0();
        synchronized (this.b) {
            ds4 ds4Var = (ds4) this.b.get(sn8Var);
            if (ds4Var == null) {
                ds4Var = new ds4(this, sn8Var);
            }
            this.a.y(ds4Var);
            this.b.put(sn8Var, ds4Var);
        }
    }

    @Override // un8
    public final j0c y0() {
        V0();
        return this.a.y0();
    }

    @Override // un8
    public final long z() {
        V0();
        return this.a.z();
    }

    @Override // un8
    public final boolean z0() {
        V0();
        return this.a.z0();
    }
}
