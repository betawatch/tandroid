// default package

import android.os.Looper;
import android.os.SystemClock;
import android.view.SurfaceHolder;
import java.util.IdentityHashMap;
import java.util.List;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class ul8 implements jl8 {
    public final jl8 a;
    public final IdentityHashMap b = new IdentityHashMap();

    public ul8(jl8 jl8Var) {
        this.a = jl8Var;
    }

    @Override // jl8
    public final int A() {
        V0();
        return this.a.A();
    }

    @Override // jl8
    public final void A0(int i, dx6 dx6Var) {
        V0();
        this.a.A0(i, dx6Var);
    }

    @Override // jl8
    public final imc B() {
        V0();
        return this.a.B();
    }

    @Override // jl8
    public final Looper B0() {
        return this.a.B0();
    }

    @Override // jl8
    public final void C() {
        V0();
        this.a.C();
    }

    @Override // jl8
    public final void C0() {
        V0();
        this.a.C0();
    }

    @Override // jl8
    public final float D() {
        V0();
        return this.a.D();
    }

    @Override // jl8
    public final void D0(dx6 dx6Var) {
        V0();
        this.a.D0(dx6Var);
    }

    @Override // jl8
    public final void E() {
        V0();
        this.a.E();
    }

    @Override // jl8
    public final void E0() {
        V0();
        this.a.E0();
    }

    @Override // jl8
    public final o00 F() {
        V0();
        return this.a.F();
    }

    @Override // jl8
    public final boolean F0() {
        V0();
        return this.a.F0();
    }

    @Override // jl8
    public final void G(int i, boolean z) {
        V0();
        this.a.G(i, z);
    }

    @Override // jl8
    public final a8c G0() {
        V0();
        return this.a.G0();
    }

    @Override // jl8
    public final wg3 H() {
        V0();
        return this.a.H();
    }

    @Override // jl8
    public final long H0() {
        V0();
        return this.a.H0();
    }

    @Override // jl8
    public final void I() {
        V0();
        this.a.I();
    }

    @Override // jl8
    public final void I0(int i) {
        V0();
        this.a.I0(i);
    }

    @Override // jl8
    public final void J(int i, int i2) {
        V0();
        this.a.J(i, i2);
    }

    @Override // jl8
    public final void J0() {
        V0();
        this.a.J0();
    }

    @Override // jl8
    public final void K(int i) {
        V0();
        this.a.K(i);
    }

    @Override // jl8
    public final void K0() {
        V0();
        this.a.K0();
    }

    @Override // jl8
    public final int L() {
        V0();
        return this.a.L();
    }

    @Override // jl8
    public final void L0() {
        V0();
        this.a.L0();
    }

    @Override // jl8
    public final void M(a8c a8cVar) {
        V0();
        this.a.M(a8cVar);
    }

    @Override // jl8
    public final lx6 M0() {
        V0();
        return this.a.M0();
    }

    @Override // jl8
    public final boolean N() {
        return this.a.N();
    }

    @Override // jl8
    public final void N0(List list) {
        V0();
        this.a.N0(list);
    }

    @Override // jl8
    public final void O(int i) {
        V0();
        this.a.O(i);
    }

    @Override // jl8
    public final long O0() {
        V0();
        return this.a.O0();
    }

    @Override // jl8
    public final void P(int i, int i2) {
        V0();
        this.a.P(i, i2);
    }

    @Override // jl8
    public final boolean P0() {
        V0();
        return this.a.P0();
    }

    @Override // jl8
    public final void Q(SurfaceHolder surfaceHolder) {
        V0();
        this.a.Q(surfaceHolder);
    }

    public final il8 Q0() {
        long j;
        long j2;
        int i;
        int i2;
        boolean m0 = m0(16);
        boolean m02 = m0(17);
        int l0 = m02 ? l0() : 0;
        v2f.p(l0 >= 0);
        int A = m02 ? A() : 0;
        v2f.p(A >= 0);
        if (m02) {
            wxb y0 = y0();
            if (!y0.p()) {
                v2f.p(l0 < y0.o());
                vxb m = y0.m(l0, new vxb(), 0L);
                v2f.p(A == hic.i(A, m.m, m.n));
            }
        }
        dx6 u = m0 ? u() : null;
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
        return new il8(null, l0, u, null, A, j, j2, i, i2);
    }

    @Override // jl8
    public final void R(float f) {
        V0();
        this.a.R(f);
    }

    public final qfa R0() {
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
        il8 Q0 = Q0();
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
        return new qfa(Q0, z, j5, j6, j7, i, j3, j, j2, j4);
    }

    @Override // jl8
    public final void S() {
        V0();
        this.a.S();
    }

    public final dx6 S0() {
        if (m0(16)) {
            return u();
        }
        return null;
    }

    @Override // jl8
    public final void T(List list, int i, long j) {
        V0();
        this.a.T(list, i, j);
    }

    public final wxb T0() {
        return m0(17) ? y0() : S0() != null ? new tl8(this) : wxb.a;
    }

    @Override // jl8
    public final g84 U() {
        V0();
        return this.a.U();
    }

    public final lx6 U0() {
        return m0(18) ? M0() : lx6.M;
    }

    @Override // jl8
    public final void V(boolean z) {
        V0();
        this.a.V(z);
    }

    public final void V0() {
        v2f.p(Looper.myLooper() == this.a.B0());
    }

    @Override // jl8
    public final void W(int i) {
        V0();
        this.a.W(i);
    }

    @Override // jl8
    public final long X() {
        V0();
        return this.a.X();
    }

    @Override // jl8
    public final long Y() {
        V0();
        return this.a.Y();
    }

    @Override // jl8
    public final void Z(int i, List list) {
        V0();
        this.a.Z(i, list);
    }

    @Override // jl8
    public final void a() {
        V0();
        this.a.a();
    }

    @Override // jl8
    public final void a0() {
        V0();
        this.a.a0();
    }

    @Override // jl8
    public final void b() {
        V0();
        this.a.b();
    }

    @Override // jl8
    public final long b0() {
        V0();
        return this.a.b0();
    }

    @Override // jl8
    public final void c(uk8 uk8Var) {
        V0();
        this.a.c(uk8Var);
    }

    @Override // jl8
    public final boolean c0() {
        V0();
        return this.a.c0();
    }

    @Override // jl8
    public final void d(long j) {
        V0();
        this.a.d(j);
    }

    @Override // jl8
    public final void d0() {
        V0();
        this.a.d0();
    }

    @Override // jl8
    public final void e(float f) {
        V0();
        this.a.e(f);
    }

    @Override // jl8
    public final void e0(int i) {
        V0();
        this.a.e0(i);
    }

    @Override // jl8
    public final boolean f() {
        V0();
        return this.a.f();
    }

    @Override // jl8
    public final d8c f0() {
        V0();
        return this.a.f0();
    }

    @Override // jl8
    public final boolean g() {
        V0();
        return this.a.g();
    }

    @Override // jl8
    public final lx6 g0() {
        V0();
        return this.a.g0();
    }

    @Override // jl8
    public final long getDuration() {
        V0();
        return this.a.getDuration();
    }

    @Override // jl8
    public final int h() {
        V0();
        return this.a.h();
    }

    @Override // jl8
    public final n63 h0() {
        V0();
        return this.a.h0();
    }

    @Override // jl8
    public final uk8 i() {
        V0();
        return this.a.i();
    }

    @Override // jl8
    public final void i0(o00 o00Var, boolean z) {
        this.a.i0(o00Var, z);
    }

    @Override // jl8
    public final void j() {
        V0();
        this.a.j();
    }

    @Override // jl8
    public final void j0(lx6 lx6Var) {
        V0();
        this.a.j0(lx6Var);
    }

    @Override // jl8
    public final long k() {
        V0();
        return this.a.k();
    }

    @Override // jl8
    public final int k0() {
        V0();
        return this.a.k0();
    }

    @Override // jl8
    public final int l() {
        V0();
        return this.a.l();
    }

    @Override // jl8
    public final int l0() {
        V0();
        return this.a.l0();
    }

    @Override // jl8
    public final boolean m() {
        V0();
        return this.a.m();
    }

    @Override // jl8
    public final boolean m0(int i) {
        V0();
        return this.a.m0(i);
    }

    @Override // jl8
    public final long n() {
        V0();
        return this.a.n();
    }

    @Override // jl8
    public final void n0(int i) {
        V0();
        this.a.n0(i);
    }

    @Override // jl8
    public final long o() {
        V0();
        return this.a.o();
    }

    @Override // jl8
    public final void o0(boolean z) {
        V0();
        this.a.o0(z);
    }

    @Override // jl8
    public final void p(int i, long j) {
        V0();
        this.a.p(i, j);
    }

    @Override // jl8
    public final void p0(hl8 hl8Var) {
        V0();
        synchronized (this.b) {
            hl8 hl8Var2 = (hl8) this.b.remove(hl8Var);
            jl8 jl8Var = this.a;
            if (hl8Var2 != null) {
                hl8Var = hl8Var2;
            }
            jl8Var.p0(hl8Var);
        }
    }

    @Override // jl8
    public final fl8 q() {
        V0();
        return this.a.q();
    }

    @Override // jl8
    public final void q0(dx6 dx6Var) {
        V0();
        this.a.q0(dx6Var);
    }

    @Override // jl8
    public final void r(dx6 dx6Var, long j) {
        V0();
        this.a.r(dx6Var, j);
    }

    @Override // jl8
    public final void r0(List list, int i, int i2) {
        V0();
        this.a.r0(list, i, i2);
    }

    @Override // jl8
    public final boolean s() {
        V0();
        return this.a.s();
    }

    @Override // jl8
    public final void s0(int i, int i2) {
        V0();
        this.a.s0(i, i2);
    }

    @Override // jl8
    public final void stop() {
        V0();
        this.a.stop();
    }

    @Override // jl8
    public final void t() {
        V0();
        this.a.t();
    }

    @Override // jl8
    public final void t0(int i, int i2, int i3) {
        V0();
        this.a.t0(i, i2, i3);
    }

    @Override // jl8
    public final dx6 u() {
        V0();
        return this.a.u();
    }

    @Override // jl8
    public final boolean u0() {
        V0();
        return this.a.u0();
    }

    @Override // jl8
    public final void v(boolean z) {
        V0();
        this.a.v(z);
    }

    @Override // jl8
    public final int v0() {
        V0();
        return this.a.v0();
    }

    @Override // jl8
    public final int w() {
        V0();
        return this.a.w();
    }

    @Override // jl8
    public final void w0(List list) {
        V0();
        this.a.w0(list);
    }

    @Override // jl8
    public final long x() {
        V0();
        return this.a.x();
    }

    @Override // jl8
    public final int x0() {
        V0();
        return this.a.x0();
    }

    @Override // jl8
    public final void y(hl8 hl8Var) {
        V0();
        synchronized (this.b) {
            pr4 pr4Var = (pr4) this.b.get(hl8Var);
            if (pr4Var == null) {
                pr4Var = new pr4(this, hl8Var);
            }
            this.a.y(pr4Var);
            this.b.put(hl8Var, pr4Var);
        }
    }

    @Override // jl8
    public final wxb y0() {
        V0();
        return this.a.y0();
    }

    @Override // jl8
    public final long z() {
        V0();
        return this.a.z();
    }

    @Override // jl8
    public final boolean z0() {
        V0();
        return this.a.z0();
    }
}
