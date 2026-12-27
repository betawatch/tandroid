// default package

import android.os.Looper;
import android.os.SystemClock;
import android.view.SurfaceHolder;
import java.util.IdentityHashMap;
import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class kw8 implements zv8 {
    public final zv8 a;
    public final IdentityHashMap b = new IdentityHashMap();

    public kw8(zv8 zv8Var) {
        this.a = zv8Var;
    }

    @Override // zv8
    public final int A() {
        V0();
        return this.a.A();
    }

    @Override // zv8
    public final void A0(int i, x57 x57Var) {
        V0();
        this.a.A0(i, x57Var);
    }

    @Override // zv8
    public final cle B() {
        V0();
        return this.a.B();
    }

    @Override // zv8
    public final Looper B0() {
        return this.a.B0();
    }

    @Override // zv8
    public final void C() {
        V0();
        this.a.C();
    }

    @Override // zv8
    public final void C0() {
        V0();
        this.a.C0();
    }

    @Override // zv8
    public final float D() {
        V0();
        return this.a.D();
    }

    @Override // zv8
    public final void D0(x57 x57Var) {
        V0();
        this.a.D0(x57Var);
    }

    @Override // zv8
    public final void E() {
        V0();
        this.a.E();
    }

    @Override // zv8
    public final void E0() {
        V0();
        this.a.E0();
    }

    @Override // zv8
    public final c20 F() {
        V0();
        return this.a.F();
    }

    @Override // zv8
    public final boolean F0() {
        V0();
        return this.a.F0();
    }

    @Override // zv8
    public final void G(int i, boolean z) {
        V0();
        this.a.G(i, z);
    }

    @Override // zv8
    public final r4e G0() {
        V0();
        return this.a.G0();
    }

    @Override // zv8
    public final dl3 H() {
        V0();
        return this.a.H();
    }

    @Override // zv8
    public final long H0() {
        V0();
        return this.a.H0();
    }

    @Override // zv8
    public final void I() {
        V0();
        this.a.I();
    }

    @Override // zv8
    public final void I0(int i) {
        V0();
        this.a.I0(i);
    }

    @Override // zv8
    public final void J(int i, int i2) {
        V0();
        this.a.J(i, i2);
    }

    @Override // zv8
    public final void J0() {
        V0();
        this.a.J0();
    }

    @Override // zv8
    public final void K(int i) {
        V0();
        this.a.K(i);
    }

    @Override // zv8
    public final void K0() {
        V0();
        this.a.K0();
    }

    @Override // zv8
    public final int L() {
        V0();
        return this.a.L();
    }

    @Override // zv8
    public final void L0() {
        V0();
        this.a.L0();
    }

    @Override // zv8
    public final void M(r4e r4eVar) {
        V0();
        this.a.M(r4eVar);
    }

    @Override // zv8
    public final f67 M0() {
        V0();
        return this.a.M0();
    }

    @Override // zv8
    public final boolean N() {
        return this.a.N();
    }

    @Override // zv8
    public final void N0(List list) {
        V0();
        this.a.N0(list);
    }

    @Override // zv8
    public final void O(int i) {
        V0();
        this.a.O(i);
    }

    @Override // zv8
    public final long O0() {
        V0();
        return this.a.O0();
    }

    @Override // zv8
    public final void P(int i, int i2) {
        V0();
        this.a.P(i, i2);
    }

    @Override // zv8
    public final boolean P0() {
        V0();
        return this.a.P0();
    }

    @Override // zv8
    public final void Q(SurfaceHolder surfaceHolder) {
        V0();
        this.a.Q(surfaceHolder);
    }

    public final yv8 Q0() {
        long j;
        long j2;
        int i;
        int i2;
        boolean m0 = m0(16);
        boolean m02 = m0(17);
        int l0 = m02 ? l0() : 0;
        v2h.q(l0 >= 0);
        int A = m02 ? A() : 0;
        v2h.q(A >= 0);
        if (m02) {
            nud y0 = y0();
            if (!y0.p()) {
                v2h.q(l0 < y0.o());
                mud m = y0.m(l0, new mud(), 0L);
                v2h.q(A == ufe.j(A, m.m, m.n));
            }
        }
        x57 u = m0 ? u() : null;
        if (m0) {
            long j3 = j();
            long Y = Y();
            int k0 = k0();
            i2 = L();
            j = j3;
            j2 = Y;
            i = k0;
        } else {
            j = 0;
            j2 = 0;
            i = -1;
            i2 = -1;
        }
        return new yv8(null, l0, u, null, A, j, j2, i, i2);
    }

    @Override // zv8
    public final void R(float f) {
        V0();
        this.a.R(f);
    }

    public final sra R0() {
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
        yv8 Q0 = Q0();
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
        return new sra(Q0, z, j5, j6, j7, i, j3, j, j2, j4);
    }

    @Override // zv8
    public final void S() {
        V0();
        this.a.S();
    }

    public final x57 S0() {
        if (m0(16)) {
            return u();
        }
        return null;
    }

    @Override // zv8
    public final void T(List list, int i, long j) {
        V0();
        this.a.T(list, i, j);
    }

    public final nud T0() {
        return m0(17) ? y0() : S0() != null ? new jw8(this) : nud.a;
    }

    @Override // zv8
    public final bd4 U() {
        V0();
        return this.a.U();
    }

    public final f67 U0() {
        return m0(18) ? M0() : f67.M;
    }

    @Override // zv8
    public final void V(boolean z) {
        V0();
        this.a.V(z);
    }

    public final void V0() {
        v2h.q(Looper.myLooper() == this.a.B0());
    }

    @Override // zv8
    public final void W(int i) {
        V0();
        this.a.W(i);
    }

    @Override // zv8
    public final long X() {
        V0();
        return this.a.X();
    }

    @Override // zv8
    public final long Y() {
        V0();
        return this.a.Y();
    }

    @Override // zv8
    public final void Z(int i, List list) {
        V0();
        this.a.Z(i, list);
    }

    @Override // zv8
    public final void a(jv8 jv8Var) {
        V0();
        this.a.a(jv8Var);
    }

    @Override // zv8
    public final void a0() {
        V0();
        this.a.a0();
    }

    @Override // zv8
    public final void b() {
        V0();
        this.a.b();
    }

    @Override // zv8
    public final long b0() {
        V0();
        return this.a.b0();
    }

    @Override // zv8
    public final void c(long j) {
        V0();
        this.a.c(j);
    }

    @Override // zv8
    public final boolean c0() {
        V0();
        return this.a.c0();
    }

    @Override // zv8
    public final void d() {
        V0();
        this.a.d();
    }

    @Override // zv8
    public final void d0() {
        V0();
        this.a.d0();
    }

    @Override // zv8
    public final void e(float f) {
        V0();
        this.a.e(f);
    }

    @Override // zv8
    public final void e0(int i) {
        V0();
        this.a.e0(i);
    }

    @Override // zv8
    public final boolean f() {
        V0();
        return this.a.f();
    }

    @Override // zv8
    public final u4e f0() {
        V0();
        return this.a.f0();
    }

    @Override // zv8
    public final boolean g() {
        V0();
        return this.a.g();
    }

    @Override // zv8
    public final f67 g0() {
        V0();
        return this.a.g0();
    }

    @Override // zv8
    public final long getDuration() {
        V0();
        return this.a.getDuration();
    }

    @Override // zv8
    public final int h() {
        V0();
        return this.a.h();
    }

    @Override // zv8
    public final f93 h0() {
        V0();
        return this.a.h0();
    }

    @Override // zv8
    public final void i() {
        V0();
        this.a.i();
    }

    @Override // zv8
    public final void i0(c20 c20Var, boolean z) {
        this.a.i0(c20Var, z);
    }

    @Override // zv8
    public final long j() {
        V0();
        return this.a.j();
    }

    @Override // zv8
    public final void j0(f67 f67Var) {
        V0();
        this.a.j0(f67Var);
    }

    @Override // zv8
    public final jv8 k() {
        V0();
        return this.a.k();
    }

    @Override // zv8
    public final int k0() {
        V0();
        return this.a.k0();
    }

    @Override // zv8
    public final int l() {
        V0();
        return this.a.l();
    }

    @Override // zv8
    public final int l0() {
        V0();
        return this.a.l0();
    }

    @Override // zv8
    public final boolean m() {
        V0();
        return this.a.m();
    }

    @Override // zv8
    public final boolean m0(int i) {
        V0();
        return this.a.m0(i);
    }

    @Override // zv8
    public final long n() {
        V0();
        return this.a.n();
    }

    @Override // zv8
    public final void n0(int i) {
        V0();
        this.a.n0(i);
    }

    @Override // zv8
    public final long o() {
        V0();
        return this.a.o();
    }

    @Override // zv8
    public final void o0(boolean z) {
        V0();
        this.a.o0(z);
    }

    @Override // zv8
    public final void p(int i, long j) {
        V0();
        this.a.p(i, j);
    }

    @Override // zv8
    public final void p0(xv8 xv8Var) {
        V0();
        synchronized (this.b) {
            xv8 xv8Var2 = (xv8) this.b.remove(xv8Var);
            zv8 zv8Var = this.a;
            if (xv8Var2 != null) {
                xv8Var = xv8Var2;
            }
            zv8Var.p0(xv8Var);
        }
    }

    @Override // zv8
    public final vv8 q() {
        V0();
        return this.a.q();
    }

    @Override // zv8
    public final void q0(x57 x57Var) {
        V0();
        this.a.q0(x57Var);
    }

    @Override // zv8
    public final void r(x57 x57Var, long j) {
        V0();
        this.a.r(x57Var, j);
    }

    @Override // zv8
    public final void r0(List list, int i, int i2) {
        V0();
        this.a.r0(list, i, i2);
    }

    @Override // zv8
    public final boolean s() {
        V0();
        return this.a.s();
    }

    @Override // zv8
    public final void s0(int i, int i2) {
        V0();
        this.a.s0(i, i2);
    }

    @Override // zv8
    public final void stop() {
        V0();
        this.a.stop();
    }

    @Override // zv8
    public final void t() {
        V0();
        this.a.t();
    }

    @Override // zv8
    public final void t0(int i, int i2, int i3) {
        V0();
        this.a.t0(i, i2, i3);
    }

    @Override // zv8
    public final x57 u() {
        V0();
        return this.a.u();
    }

    @Override // zv8
    public final boolean u0() {
        V0();
        return this.a.u0();
    }

    @Override // zv8
    public final void v(boolean z) {
        V0();
        this.a.v(z);
    }

    @Override // zv8
    public final int v0() {
        V0();
        return this.a.v0();
    }

    @Override // zv8
    public final int w() {
        V0();
        return this.a.w();
    }

    @Override // zv8
    public final void w0(List list) {
        V0();
        this.a.w0(list);
    }

    @Override // zv8
    public final long x() {
        V0();
        return this.a.x();
    }

    @Override // zv8
    public final int x0() {
        V0();
        return this.a.x0();
    }

    @Override // zv8
    public final void y(xv8 xv8Var) {
        V0();
        synchronized (this.b) {
            mx4 mx4Var = (mx4) this.b.get(xv8Var);
            if (mx4Var == null) {
                mx4Var = new mx4(this, xv8Var);
            }
            this.a.y(mx4Var);
            this.b.put(xv8Var, mx4Var);
        }
    }

    @Override // zv8
    public final nud y0() {
        V0();
        return this.a.y0();
    }

    @Override // zv8
    public final long z() {
        V0();
        return this.a.z();
    }

    @Override // zv8
    public final boolean z0() {
        V0();
        return this.a.z0();
    }
}
