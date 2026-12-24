// default package

import android.os.Looper;
import android.os.SystemClock;
import android.view.SurfaceHolder;
import java.util.IdentityHashMap;
import java.util.List;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class px8 implements ex8 {
    public final ex8 a;
    public final IdentityHashMap b = new IdentityHashMap();

    public px8(ex8 ex8Var) {
        this.a = ex8Var;
    }

    @Override // ex8
    public final int A() {
        V0();
        return this.a.A();
    }

    @Override // ex8
    public final void A0(int i, s67 s67Var) {
        V0();
        this.a.A0(i, s67Var);
    }

    @Override // ex8
    public final l3d B() {
        V0();
        return this.a.B();
    }

    @Override // ex8
    public final Looper B0() {
        return this.a.B0();
    }

    @Override // ex8
    public final void C() {
        V0();
        this.a.C();
    }

    @Override // ex8
    public final void C0() {
        V0();
        this.a.C0();
    }

    @Override // ex8
    public final float D() {
        V0();
        return this.a.D();
    }

    @Override // ex8
    public final void D0(s67 s67Var) {
        V0();
        this.a.D0(s67Var);
    }

    @Override // ex8
    public final void E() {
        V0();
        this.a.E();
    }

    @Override // ex8
    public final void E0() {
        V0();
        this.a.E0();
    }

    @Override // ex8
    public final e20 F() {
        V0();
        return this.a.F();
    }

    @Override // ex8
    public final boolean F0() {
        V0();
        return this.a.F0();
    }

    @Override // ex8
    public final void G(int i, boolean z) {
        V0();
        this.a.G(i, z);
    }

    @Override // ex8
    public final anc G0() {
        V0();
        return this.a.G0();
    }

    @Override // ex8
    public final ll3 H() {
        V0();
        return this.a.H();
    }

    @Override // ex8
    public final long H0() {
        V0();
        return this.a.H0();
    }

    @Override // ex8
    public final void I() {
        V0();
        this.a.I();
    }

    @Override // ex8
    public final void I0(int i) {
        V0();
        this.a.I0(i);
    }

    @Override // ex8
    public final void J(int i, int i2) {
        V0();
        this.a.J(i, i2);
    }

    @Override // ex8
    public final void J0() {
        V0();
        this.a.J0();
    }

    @Override // ex8
    public final void K(int i) {
        V0();
        this.a.K(i);
    }

    @Override // ex8
    public final void K0() {
        V0();
        this.a.K0();
    }

    @Override // ex8
    public final int L() {
        V0();
        return this.a.L();
    }

    @Override // ex8
    public final void L0() {
        V0();
        this.a.L0();
    }

    @Override // ex8
    public final void M(anc ancVar) {
        V0();
        this.a.M(ancVar);
    }

    @Override // ex8
    public final a77 M0() {
        V0();
        return this.a.M0();
    }

    @Override // ex8
    public final boolean N() {
        return this.a.N();
    }

    @Override // ex8
    public final void N0(List list) {
        V0();
        this.a.N0(list);
    }

    @Override // ex8
    public final void O(int i) {
        V0();
        this.a.O(i);
    }

    @Override // ex8
    public final long O0() {
        V0();
        return this.a.O0();
    }

    @Override // ex8
    public final void P(int i, int i2) {
        V0();
        this.a.P(i, i2);
    }

    @Override // ex8
    public final boolean P0() {
        V0();
        return this.a.P0();
    }

    @Override // ex8
    public final void Q(SurfaceHolder surfaceHolder) {
        V0();
        this.a.Q(surfaceHolder);
    }

    public final dx8 Q0() {
        long j;
        long j2;
        int i;
        int i2;
        boolean m0 = m0(16);
        boolean m02 = m0(17);
        int l0 = m02 ? l0() : 0;
        alf.q(l0 >= 0);
        int A = m02 ? A() : 0;
        alf.q(A >= 0);
        if (m02) {
            wcc y0 = y0();
            if (!y0.p()) {
                alf.q(l0 < y0.o());
                vcc m = y0.m(l0, new vcc(), 0L);
                alf.q(A == ayc.j(A, m.m, m.n));
            }
        }
        s67 u = m0 ? u() : null;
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
        return new dx8(null, l0, u, null, A, j, j2, i, i2);
    }

    @Override // ex8
    public final void R(float f) {
        V0();
        this.a.R(f);
    }

    public final zsa R0() {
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
        dx8 Q0 = Q0();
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
        return new zsa(Q0, z, j5, j6, j7, i, j3, j, j2, j4);
    }

    @Override // ex8
    public final void S() {
        V0();
        this.a.S();
    }

    public final s67 S0() {
        if (m0(16)) {
            return u();
        }
        return null;
    }

    @Override // ex8
    public final void T(List list, int i, long j) {
        V0();
        this.a.T(list, i, j);
    }

    public final wcc T0() {
        return m0(17) ? y0() : S0() != null ? new ox8(this) : wcc.a;
    }

    @Override // ex8
    public final jd4 U() {
        V0();
        return this.a.U();
    }

    public final a77 U0() {
        return m0(18) ? M0() : a77.M;
    }

    @Override // ex8
    public final void V(boolean z) {
        V0();
        this.a.V(z);
    }

    public final void V0() {
        alf.q(Looper.myLooper() == this.a.B0());
    }

    @Override // ex8
    public final void W(int i) {
        V0();
        this.a.W(i);
    }

    @Override // ex8
    public final long X() {
        V0();
        return this.a.X();
    }

    @Override // ex8
    public final long Y() {
        V0();
        return this.a.Y();
    }

    @Override // ex8
    public final void Z(int i, List list) {
        V0();
        this.a.Z(i, list);
    }

    @Override // ex8
    public final void a() {
        V0();
        this.a.a();
    }

    @Override // ex8
    public final void a0() {
        V0();
        this.a.a0();
    }

    @Override // ex8
    public final void b(ow8 ow8Var) {
        V0();
        this.a.b(ow8Var);
    }

    @Override // ex8
    public final long b0() {
        V0();
        return this.a.b0();
    }

    @Override // ex8
    public final void c(long j) {
        V0();
        this.a.c(j);
    }

    @Override // ex8
    public final boolean c0() {
        V0();
        return this.a.c0();
    }

    @Override // ex8
    public final void d() {
        V0();
        this.a.d();
    }

    @Override // ex8
    public final void d0() {
        V0();
        this.a.d0();
    }

    @Override // ex8
    public final void e(float f) {
        V0();
        this.a.e(f);
    }

    @Override // ex8
    public final void e0(int i) {
        V0();
        this.a.e0(i);
    }

    @Override // ex8
    public final boolean f() {
        V0();
        return this.a.f();
    }

    @Override // ex8
    public final cnc f0() {
        V0();
        return this.a.f0();
    }

    @Override // ex8
    public final boolean g() {
        V0();
        return this.a.g();
    }

    @Override // ex8
    public final a77 g0() {
        V0();
        return this.a.g0();
    }

    @Override // ex8
    public final long getDuration() {
        V0();
        return this.a.getDuration();
    }

    @Override // ex8
    public final int h() {
        V0();
        return this.a.h();
    }

    @Override // ex8
    public final p93 h0() {
        V0();
        return this.a.h0();
    }

    @Override // ex8
    public final void i() {
        V0();
        this.a.i();
    }

    @Override // ex8
    public final void i0(e20 e20Var, boolean z) {
        this.a.i0(e20Var, z);
    }

    @Override // ex8
    public final ow8 j() {
        V0();
        return this.a.j();
    }

    @Override // ex8
    public final void j0(a77 a77Var) {
        V0();
        this.a.j0(a77Var);
    }

    @Override // ex8
    public final long k() {
        V0();
        return this.a.k();
    }

    @Override // ex8
    public final int k0() {
        V0();
        return this.a.k0();
    }

    @Override // ex8
    public final int l() {
        V0();
        return this.a.l();
    }

    @Override // ex8
    public final int l0() {
        V0();
        return this.a.l0();
    }

    @Override // ex8
    public final boolean m() {
        V0();
        return this.a.m();
    }

    @Override // ex8
    public final boolean m0(int i) {
        V0();
        return this.a.m0(i);
    }

    @Override // ex8
    public final long n() {
        V0();
        return this.a.n();
    }

    @Override // ex8
    public final void n0(int i) {
        V0();
        this.a.n0(i);
    }

    @Override // ex8
    public final long o() {
        V0();
        return this.a.o();
    }

    @Override // ex8
    public final void o0(boolean z) {
        V0();
        this.a.o0(z);
    }

    @Override // ex8
    public final void p(int i, long j) {
        V0();
        this.a.p(i, j);
    }

    @Override // ex8
    public final void p0(cx8 cx8Var) {
        V0();
        synchronized (this.b) {
            cx8 cx8Var2 = (cx8) this.b.remove(cx8Var);
            ex8 ex8Var = this.a;
            if (cx8Var2 != null) {
                cx8Var = cx8Var2;
            }
            ex8Var.p0(cx8Var);
        }
    }

    @Override // ex8
    public final ax8 q() {
        V0();
        return this.a.q();
    }

    @Override // ex8
    public final void q0(s67 s67Var) {
        V0();
        this.a.q0(s67Var);
    }

    @Override // ex8
    public final void r(s67 s67Var, long j) {
        V0();
        this.a.r(s67Var, j);
    }

    @Override // ex8
    public final void r0(List list, int i, int i2) {
        V0();
        this.a.r0(list, i, i2);
    }

    @Override // ex8
    public final boolean s() {
        V0();
        return this.a.s();
    }

    @Override // ex8
    public final void s0(int i, int i2) {
        V0();
        this.a.s0(i, i2);
    }

    @Override // ex8
    public final void stop() {
        V0();
        this.a.stop();
    }

    @Override // ex8
    public final void t() {
        V0();
        this.a.t();
    }

    @Override // ex8
    public final void t0(int i, int i2, int i3) {
        V0();
        this.a.t0(i, i2, i3);
    }

    @Override // ex8
    public final s67 u() {
        V0();
        return this.a.u();
    }

    @Override // ex8
    public final boolean u0() {
        V0();
        return this.a.u0();
    }

    @Override // ex8
    public final void v(boolean z) {
        V0();
        this.a.v(z);
    }

    @Override // ex8
    public final int v0() {
        V0();
        return this.a.v0();
    }

    @Override // ex8
    public final int w() {
        V0();
        return this.a.w();
    }

    @Override // ex8
    public final void w0(List list) {
        V0();
        this.a.w0(list);
    }

    @Override // ex8
    public final long x() {
        V0();
        return this.a.x();
    }

    @Override // ex8
    public final int x0() {
        V0();
        return this.a.x0();
    }

    @Override // ex8
    public final void y(cx8 cx8Var) {
        V0();
        synchronized (this.b) {
            tx4 tx4Var = (tx4) this.b.get(cx8Var);
            if (tx4Var == null) {
                tx4Var = new tx4(this, cx8Var);
            }
            this.a.y(tx4Var);
            this.b.put(cx8Var, tx4Var);
        }
    }

    @Override // ex8
    public final wcc y0() {
        V0();
        return this.a.y0();
    }

    @Override // ex8
    public final long z() {
        V0();
        return this.a.z();
    }

    @Override // ex8
    public final boolean z0() {
        V0();
        return this.a.z0();
    }
}
