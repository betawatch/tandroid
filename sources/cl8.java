// default package

import android.os.Looper;
import android.os.SystemClock;
import android.view.SurfaceHolder;
import java.util.IdentityHashMap;
import java.util.List;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class cl8 implements rk8 {
    public final rk8 a;
    public final IdentityHashMap b = new IdentityHashMap();

    public cl8(rk8 rk8Var) {
        this.a = rk8Var;
    }

    @Override // rk8
    public final int A() {
        V0();
        return this.a.A();
    }

    @Override // rk8
    public final void A0(int i, jw6 jw6Var) {
        V0();
        this.a.A0(i, jw6Var);
    }

    @Override // rk8
    public final klc B() {
        V0();
        return this.a.B();
    }

    @Override // rk8
    public final Looper B0() {
        return this.a.B0();
    }

    @Override // rk8
    public final void C() {
        V0();
        this.a.C();
    }

    @Override // rk8
    public final void C0() {
        V0();
        this.a.C0();
    }

    @Override // rk8
    public final float D() {
        V0();
        return this.a.D();
    }

    @Override // rk8
    public final void D0(jw6 jw6Var) {
        V0();
        this.a.D0(jw6Var);
    }

    @Override // rk8
    public final void E() {
        V0();
        this.a.E();
    }

    @Override // rk8
    public final void E0() {
        V0();
        this.a.E0();
    }

    @Override // rk8
    public final a00 F() {
        V0();
        return this.a.F();
    }

    @Override // rk8
    public final boolean F0() {
        V0();
        return this.a.F0();
    }

    @Override // rk8
    public final void G(int i, boolean z) {
        V0();
        this.a.G(i, z);
    }

    @Override // rk8
    public final f7c G0() {
        V0();
        return this.a.G0();
    }

    @Override // rk8
    public final cg3 H() {
        V0();
        return this.a.H();
    }

    @Override // rk8
    public final long H0() {
        V0();
        return this.a.H0();
    }

    @Override // rk8
    public final void I() {
        V0();
        this.a.I();
    }

    @Override // rk8
    public final void I0(int i) {
        V0();
        this.a.I0(i);
    }

    @Override // rk8
    public final void J(int i, int i2) {
        V0();
        this.a.J(i, i2);
    }

    @Override // rk8
    public final void J0() {
        V0();
        this.a.J0();
    }

    @Override // rk8
    public final void K(int i) {
        V0();
        this.a.K(i);
    }

    @Override // rk8
    public final void K0() {
        V0();
        this.a.K0();
    }

    @Override // rk8
    public final int L() {
        V0();
        return this.a.L();
    }

    @Override // rk8
    public final void L0() {
        V0();
        this.a.L0();
    }

    @Override // rk8
    public final void M(f7c f7cVar) {
        V0();
        this.a.M(f7cVar);
    }

    @Override // rk8
    public final rw6 M0() {
        V0();
        return this.a.M0();
    }

    @Override // rk8
    public final boolean N() {
        return this.a.N();
    }

    @Override // rk8
    public final void N0(List list) {
        V0();
        this.a.N0(list);
    }

    @Override // rk8
    public final void O(int i) {
        V0();
        this.a.O(i);
    }

    @Override // rk8
    public final long O0() {
        V0();
        return this.a.O0();
    }

    @Override // rk8
    public final void P(int i, int i2) {
        V0();
        this.a.P(i, i2);
    }

    @Override // rk8
    public final boolean P0() {
        V0();
        return this.a.P0();
    }

    @Override // rk8
    public final void Q(SurfaceHolder surfaceHolder) {
        V0();
        this.a.Q(surfaceHolder);
    }

    public final qk8 Q0() {
        long j;
        long j2;
        int i;
        int i2;
        boolean m0 = m0(16);
        boolean m02 = m0(17);
        int l0 = m02 ? l0() : 0;
        x1f.p(l0 >= 0);
        int A = m02 ? A() : 0;
        x1f.p(A >= 0);
        if (m02) {
            cxb y0 = y0();
            if (!y0.p()) {
                x1f.p(l0 < y0.o());
                bxb m = y0.m(l0, new bxb(), 0L);
                x1f.p(A == jhc.i(A, m.m, m.n));
            }
        }
        jw6 u = m0 ? u() : null;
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
        return new qk8(null, l0, u, null, A, j, j2, i, i2);
    }

    @Override // rk8
    public final void R(float f) {
        V0();
        this.a.R(f);
    }

    public final afa R0() {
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
        qk8 Q0 = Q0();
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
        return new afa(Q0, z, j5, j6, j7, i, j3, j, j2, j4);
    }

    @Override // rk8
    public final void S() {
        V0();
        this.a.S();
    }

    public final jw6 S0() {
        if (m0(16)) {
            return u();
        }
        return null;
    }

    @Override // rk8
    public final void T(List list, int i, long j) {
        V0();
        this.a.T(list, i, j);
    }

    public final cxb T0() {
        return m0(17) ? y0() : S0() != null ? new bl8(this) : cxb.a;
    }

    @Override // rk8
    public final l74 U() {
        V0();
        return this.a.U();
    }

    public final rw6 U0() {
        return m0(18) ? M0() : rw6.M;
    }

    @Override // rk8
    public final void V(boolean z) {
        V0();
        this.a.V(z);
    }

    public final void V0() {
        x1f.p(Looper.myLooper() == this.a.B0());
    }

    @Override // rk8
    public final void W(int i) {
        V0();
        this.a.W(i);
    }

    @Override // rk8
    public final long X() {
        V0();
        return this.a.X();
    }

    @Override // rk8
    public final long Y() {
        V0();
        return this.a.Y();
    }

    @Override // rk8
    public final void Z(int i, List list) {
        V0();
        this.a.Z(i, list);
    }

    @Override // rk8
    public final void a() {
        V0();
        this.a.a();
    }

    @Override // rk8
    public final void a0() {
        V0();
        this.a.a0();
    }

    @Override // rk8
    public final void b() {
        V0();
        this.a.b();
    }

    @Override // rk8
    public final long b0() {
        V0();
        return this.a.b0();
    }

    @Override // rk8
    public final void c(ck8 ck8Var) {
        V0();
        this.a.c(ck8Var);
    }

    @Override // rk8
    public final boolean c0() {
        V0();
        return this.a.c0();
    }

    @Override // rk8
    public final void d(long j) {
        V0();
        this.a.d(j);
    }

    @Override // rk8
    public final void d0() {
        V0();
        this.a.d0();
    }

    @Override // rk8
    public final void e(float f) {
        V0();
        this.a.e(f);
    }

    @Override // rk8
    public final void e0(int i) {
        V0();
        this.a.e0(i);
    }

    @Override // rk8
    public final boolean f() {
        V0();
        return this.a.f();
    }

    @Override // rk8
    public final i7c f0() {
        V0();
        return this.a.f0();
    }

    @Override // rk8
    public final boolean g() {
        V0();
        return this.a.g();
    }

    @Override // rk8
    public final rw6 g0() {
        V0();
        return this.a.g0();
    }

    @Override // rk8
    public final long getDuration() {
        V0();
        return this.a.getDuration();
    }

    @Override // rk8
    public final int h() {
        V0();
        return this.a.h();
    }

    @Override // rk8
    public final t53 h0() {
        V0();
        return this.a.h0();
    }

    @Override // rk8
    public final ck8 i() {
        V0();
        return this.a.i();
    }

    @Override // rk8
    public final void i0(a00 a00Var, boolean z) {
        this.a.i0(a00Var, z);
    }

    @Override // rk8
    public final void j() {
        V0();
        this.a.j();
    }

    @Override // rk8
    public final void j0(rw6 rw6Var) {
        V0();
        this.a.j0(rw6Var);
    }

    @Override // rk8
    public final long k() {
        V0();
        return this.a.k();
    }

    @Override // rk8
    public final int k0() {
        V0();
        return this.a.k0();
    }

    @Override // rk8
    public final int l() {
        V0();
        return this.a.l();
    }

    @Override // rk8
    public final int l0() {
        V0();
        return this.a.l0();
    }

    @Override // rk8
    public final boolean m() {
        V0();
        return this.a.m();
    }

    @Override // rk8
    public final boolean m0(int i) {
        V0();
        return this.a.m0(i);
    }

    @Override // rk8
    public final long n() {
        V0();
        return this.a.n();
    }

    @Override // rk8
    public final void n0(int i) {
        V0();
        this.a.n0(i);
    }

    @Override // rk8
    public final long o() {
        V0();
        return this.a.o();
    }

    @Override // rk8
    public final void o0(boolean z) {
        V0();
        this.a.o0(z);
    }

    @Override // rk8
    public final void p(int i, long j) {
        V0();
        this.a.p(i, j);
    }

    @Override // rk8
    public final void p0(pk8 pk8Var) {
        V0();
        synchronized (this.b) {
            pk8 pk8Var2 = (pk8) this.b.remove(pk8Var);
            rk8 rk8Var = this.a;
            if (pk8Var2 != null) {
                pk8Var = pk8Var2;
            }
            rk8Var.p0(pk8Var);
        }
    }

    @Override // rk8
    public final nk8 q() {
        V0();
        return this.a.q();
    }

    @Override // rk8
    public final void q0(jw6 jw6Var) {
        V0();
        this.a.q0(jw6Var);
    }

    @Override // rk8
    public final void r(jw6 jw6Var, long j) {
        V0();
        this.a.r(jw6Var, j);
    }

    @Override // rk8
    public final void r0(List list, int i, int i2) {
        V0();
        this.a.r0(list, i, i2);
    }

    @Override // rk8
    public final boolean s() {
        V0();
        return this.a.s();
    }

    @Override // rk8
    public final void s0(int i, int i2) {
        V0();
        this.a.s0(i, i2);
    }

    @Override // rk8
    public final void stop() {
        V0();
        this.a.stop();
    }

    @Override // rk8
    public final void t() {
        V0();
        this.a.t();
    }

    @Override // rk8
    public final void t0(int i, int i2, int i3) {
        V0();
        this.a.t0(i, i2, i3);
    }

    @Override // rk8
    public final jw6 u() {
        V0();
        return this.a.u();
    }

    @Override // rk8
    public final boolean u0() {
        V0();
        return this.a.u0();
    }

    @Override // rk8
    public final void v(boolean z) {
        V0();
        this.a.v(z);
    }

    @Override // rk8
    public final int v0() {
        V0();
        return this.a.v0();
    }

    @Override // rk8
    public final int w() {
        V0();
        return this.a.w();
    }

    @Override // rk8
    public final void w0(List list) {
        V0();
        this.a.w0(list);
    }

    @Override // rk8
    public final long x() {
        V0();
        return this.a.x();
    }

    @Override // rk8
    public final int x0() {
        V0();
        return this.a.x0();
    }

    @Override // rk8
    public final void y(pk8 pk8Var) {
        V0();
        synchronized (this.b) {
            vq4 vq4Var = (vq4) this.b.get(pk8Var);
            if (vq4Var == null) {
                vq4Var = new vq4(this, pk8Var);
            }
            this.a.y(vq4Var);
            this.b.put(pk8Var, vq4Var);
        }
    }

    @Override // rk8
    public final cxb y0() {
        V0();
        return this.a.y0();
    }

    @Override // rk8
    public final long z() {
        V0();
        return this.a.z();
    }

    @Override // rk8
    public final boolean z0() {
        V0();
        return this.a.z0();
    }
}
