// default package

import android.os.Looper;
import android.os.SystemClock;
import android.view.SurfaceHolder;
import java.util.IdentityHashMap;
import java.util.List;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class in8 implements xm8 {
    public final xm8 a;
    public final IdentityHashMap b = new IdentityHashMap();

    public in8(xm8 xm8Var) {
        this.a = xm8Var;
    }

    @Override // xm8
    public final int A() {
        V0();
        return this.a.A();
    }

    @Override // xm8
    public final void A0(int i, tx6 tx6Var) {
        V0();
        this.a.A0(i, tx6Var);
    }

    @Override // xm8
    public final foc B() {
        V0();
        return this.a.B();
    }

    @Override // xm8
    public final Looper B0() {
        return this.a.B0();
    }

    @Override // xm8
    public final void C() {
        V0();
        this.a.C();
    }

    @Override // xm8
    public final void C0() {
        V0();
        this.a.C0();
    }

    @Override // xm8
    public final float D() {
        V0();
        return this.a.D();
    }

    @Override // xm8
    public final void D0(tx6 tx6Var) {
        V0();
        this.a.D0(tx6Var);
    }

    @Override // xm8
    public final void E() {
        V0();
        this.a.E();
    }

    @Override // xm8
    public final void E0() {
        V0();
        this.a.E0();
    }

    @Override // xm8
    public final t00 F() {
        V0();
        return this.a.F();
    }

    @Override // xm8
    public final boolean F0() {
        V0();
        return this.a.F0();
    }

    @Override // xm8
    public final void G(int i, boolean z) {
        V0();
        this.a.G(i, z);
    }

    @Override // xm8
    public final u9c G0() {
        V0();
        return this.a.G0();
    }

    @Override // xm8
    public final bh3 H() {
        V0();
        return this.a.H();
    }

    @Override // xm8
    public final long H0() {
        V0();
        return this.a.H0();
    }

    @Override // xm8
    public final void I() {
        V0();
        this.a.I();
    }

    @Override // xm8
    public final void I0(int i) {
        V0();
        this.a.I0(i);
    }

    @Override // xm8
    public final void J(int i, int i2) {
        V0();
        this.a.J(i, i2);
    }

    @Override // xm8
    public final void J0() {
        V0();
        this.a.J0();
    }

    @Override // xm8
    public final void K(int i) {
        V0();
        this.a.K(i);
    }

    @Override // xm8
    public final void K0() {
        V0();
        this.a.K0();
    }

    @Override // xm8
    public final int L() {
        V0();
        return this.a.L();
    }

    @Override // xm8
    public final void L0() {
        V0();
        this.a.L0();
    }

    @Override // xm8
    public final void M(u9c u9cVar) {
        V0();
        this.a.M(u9cVar);
    }

    @Override // xm8
    public final by6 M0() {
        V0();
        return this.a.M0();
    }

    @Override // xm8
    public final boolean N() {
        return this.a.N();
    }

    @Override // xm8
    public final void N0(List list) {
        V0();
        this.a.N0(list);
    }

    @Override // xm8
    public final void O(int i) {
        V0();
        this.a.O(i);
    }

    @Override // xm8
    public final long O0() {
        V0();
        return this.a.O0();
    }

    @Override // xm8
    public final void P(int i, int i2) {
        V0();
        this.a.P(i, i2);
    }

    @Override // xm8
    public final boolean P0() {
        V0();
        return this.a.P0();
    }

    @Override // xm8
    public final void Q(SurfaceHolder surfaceHolder) {
        V0();
        this.a.Q(surfaceHolder);
    }

    public final wm8 Q0() {
        long j;
        long j2;
        int i;
        int i2;
        boolean m0 = m0(16);
        boolean m02 = m0(17);
        int l0 = m02 ? l0() : 0;
        u4f.p(l0 >= 0);
        int A = m02 ? A() : 0;
        u4f.p(A >= 0);
        if (m02) {
            uzb y0 = y0();
            if (!y0.p()) {
                u4f.p(l0 < y0.o());
                tzb m = y0.m(l0, new tzb(), 0L);
                u4f.p(A == dkc.i(A, m.m, m.n));
            }
        }
        tx6 u = m0 ? u() : null;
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
        return new wm8(null, l0, u, null, A, j, j2, i, i2);
    }

    @Override // xm8
    public final void R(float f) {
        V0();
        this.a.R(f);
    }

    public final iha R0() {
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
        wm8 Q0 = Q0();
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
        return new iha(Q0, z, j5, j6, j7, i, j3, j, j2, j4);
    }

    @Override // xm8
    public final void S() {
        V0();
        this.a.S();
    }

    public final tx6 S0() {
        if (m0(16)) {
            return u();
        }
        return null;
    }

    @Override // xm8
    public final void T(List list, int i, long j) {
        V0();
        this.a.T(list, i, j);
    }

    public final uzb T0() {
        return m0(17) ? y0() : S0() != null ? new hn8(this) : uzb.a;
    }

    @Override // xm8
    public final j84 U() {
        V0();
        return this.a.U();
    }

    public final by6 U0() {
        return m0(18) ? M0() : by6.M;
    }

    @Override // xm8
    public final void V(boolean z) {
        V0();
        this.a.V(z);
    }

    public final void V0() {
        u4f.p(Looper.myLooper() == this.a.B0());
    }

    @Override // xm8
    public final void W(int i) {
        V0();
        this.a.W(i);
    }

    @Override // xm8
    public final long X() {
        V0();
        return this.a.X();
    }

    @Override // xm8
    public final long Y() {
        V0();
        return this.a.Y();
    }

    @Override // xm8
    public final void Z(int i, List list) {
        V0();
        this.a.Z(i, list);
    }

    @Override // xm8
    public final void a() {
        V0();
        this.a.a();
    }

    @Override // xm8
    public final void a0() {
        V0();
        this.a.a0();
    }

    @Override // xm8
    public final void b() {
        V0();
        this.a.b();
    }

    @Override // xm8
    public final long b0() {
        V0();
        return this.a.b0();
    }

    @Override // xm8
    public final void c(im8 im8Var) {
        V0();
        this.a.c(im8Var);
    }

    @Override // xm8
    public final boolean c0() {
        V0();
        return this.a.c0();
    }

    @Override // xm8
    public final void d(float f) {
        V0();
        this.a.d(f);
    }

    @Override // xm8
    public final void d0() {
        V0();
        this.a.d0();
    }

    @Override // xm8
    public final boolean e() {
        V0();
        return this.a.e();
    }

    @Override // xm8
    public final void e0(int i) {
        V0();
        this.a.e0(i);
    }

    @Override // xm8
    public final void f(long j) {
        V0();
        this.a.f(j);
    }

    @Override // xm8
    public final x9c f0() {
        V0();
        return this.a.f0();
    }

    @Override // xm8
    public final boolean g() {
        V0();
        return this.a.g();
    }

    @Override // xm8
    public final by6 g0() {
        V0();
        return this.a.g0();
    }

    @Override // xm8
    public final long getDuration() {
        V0();
        return this.a.getDuration();
    }

    @Override // xm8
    public final int h() {
        V0();
        return this.a.h();
    }

    @Override // xm8
    public final q63 h0() {
        V0();
        return this.a.h0();
    }

    @Override // xm8
    public final void i() {
        V0();
        this.a.i();
    }

    @Override // xm8
    public final void i0(t00 t00Var, boolean z) {
        this.a.i0(t00Var, z);
    }

    @Override // xm8
    public final im8 j() {
        V0();
        return this.a.j();
    }

    @Override // xm8
    public final void j0(by6 by6Var) {
        V0();
        this.a.j0(by6Var);
    }

    @Override // xm8
    public final long k() {
        V0();
        return this.a.k();
    }

    @Override // xm8
    public final int k0() {
        V0();
        return this.a.k0();
    }

    @Override // xm8
    public final int l() {
        V0();
        return this.a.l();
    }

    @Override // xm8
    public final int l0() {
        V0();
        return this.a.l0();
    }

    @Override // xm8
    public final boolean m() {
        V0();
        return this.a.m();
    }

    @Override // xm8
    public final boolean m0(int i) {
        V0();
        return this.a.m0(i);
    }

    @Override // xm8
    public final long n() {
        V0();
        return this.a.n();
    }

    @Override // xm8
    public final void n0(int i) {
        V0();
        this.a.n0(i);
    }

    @Override // xm8
    public final long o() {
        V0();
        return this.a.o();
    }

    @Override // xm8
    public final void o0(boolean z) {
        V0();
        this.a.o0(z);
    }

    @Override // xm8
    public final void p(int i, long j) {
        V0();
        this.a.p(i, j);
    }

    @Override // xm8
    public final void p0(vm8 vm8Var) {
        V0();
        synchronized (this.b) {
            vm8 vm8Var2 = (vm8) this.b.remove(vm8Var);
            xm8 xm8Var = this.a;
            if (vm8Var2 != null) {
                vm8Var = vm8Var2;
            }
            xm8Var.p0(vm8Var);
        }
    }

    @Override // xm8
    public final tm8 q() {
        V0();
        return this.a.q();
    }

    @Override // xm8
    public final void q0(tx6 tx6Var) {
        V0();
        this.a.q0(tx6Var);
    }

    @Override // xm8
    public final void r(tx6 tx6Var, long j) {
        V0();
        this.a.r(tx6Var, j);
    }

    @Override // xm8
    public final void r0(List list, int i, int i2) {
        V0();
        this.a.r0(list, i, i2);
    }

    @Override // xm8
    public final boolean s() {
        V0();
        return this.a.s();
    }

    @Override // xm8
    public final void s0(int i, int i2) {
        V0();
        this.a.s0(i, i2);
    }

    @Override // xm8
    public final void stop() {
        V0();
        this.a.stop();
    }

    @Override // xm8
    public final void t() {
        V0();
        this.a.t();
    }

    @Override // xm8
    public final void t0(int i, int i2, int i3) {
        V0();
        this.a.t0(i, i2, i3);
    }

    @Override // xm8
    public final tx6 u() {
        V0();
        return this.a.u();
    }

    @Override // xm8
    public final boolean u0() {
        V0();
        return this.a.u0();
    }

    @Override // xm8
    public final void v(boolean z) {
        V0();
        this.a.v(z);
    }

    @Override // xm8
    public final int v0() {
        V0();
        return this.a.v0();
    }

    @Override // xm8
    public final int w() {
        V0();
        return this.a.w();
    }

    @Override // xm8
    public final void w0(List list) {
        V0();
        this.a.w0(list);
    }

    @Override // xm8
    public final long x() {
        V0();
        return this.a.x();
    }

    @Override // xm8
    public final int x0() {
        V0();
        return this.a.x0();
    }

    @Override // xm8
    public final void y(vm8 vm8Var) {
        V0();
        synchronized (this.b) {
            zr4 zr4Var = (zr4) this.b.get(vm8Var);
            if (zr4Var == null) {
                zr4Var = new zr4(this, vm8Var);
            }
            this.a.y(zr4Var);
            this.b.put(vm8Var, zr4Var);
        }
    }

    @Override // xm8
    public final uzb y0() {
        V0();
        return this.a.y0();
    }

    @Override // xm8
    public final long z() {
        V0();
        return this.a.z();
    }

    @Override // xm8
    public final boolean z0() {
        V0();
        return this.a.z0();
    }
}
