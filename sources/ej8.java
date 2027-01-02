// default package

import android.os.Looper;
import android.os.SystemClock;
import android.view.SurfaceHolder;
import java.util.IdentityHashMap;
import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ej8 implements ti8 {
    public final ti8 a;
    public final IdentityHashMap b = new IdentityHashMap();

    public ej8(ti8 ti8Var) {
        this.a = ti8Var;
    }

    @Override // ti8
    public final int A() {
        V0();
        return this.a.A();
    }

    @Override // ti8
    public final void A0(int i, pu6 pu6Var) {
        V0();
        this.a.A0(i, pu6Var);
    }

    @Override // ti8
    public final bpf B() {
        V0();
        return this.a.B();
    }

    @Override // ti8
    public final Looper B0() {
        return this.a.B0();
    }

    @Override // ti8
    public final void C() {
        V0();
        this.a.C();
    }

    @Override // ti8
    public final void C0() {
        V0();
        this.a.C0();
    }

    @Override // ti8
    public final float D() {
        V0();
        return this.a.D();
    }

    @Override // ti8
    public final void D0(pu6 pu6Var) {
        V0();
        this.a.D0(pu6Var);
    }

    @Override // ti8
    public final void E() {
        V0();
        this.a.E();
    }

    @Override // ti8
    public final void E0() {
        V0();
        this.a.E0();
    }

    @Override // ti8
    public final h10 F() {
        V0();
        return this.a.F();
    }

    @Override // ti8
    public final boolean F0() {
        V0();
        return this.a.F0();
    }

    @Override // ti8
    public final void G(int i, boolean z) {
        V0();
        this.a.G(i, z);
    }

    @Override // ti8
    public final u8f G0() {
        V0();
        return this.a.G0();
    }

    @Override // ti8
    public final of3 H() {
        V0();
        return this.a.H();
    }

    @Override // ti8
    public final long H0() {
        V0();
        return this.a.H0();
    }

    @Override // ti8
    public final void I() {
        V0();
        this.a.I();
    }

    @Override // ti8
    public final void I0(int i) {
        V0();
        this.a.I0(i);
    }

    @Override // ti8
    public final void J(int i, int i2) {
        V0();
        this.a.J(i, i2);
    }

    @Override // ti8
    public final void J0() {
        V0();
        this.a.J0();
    }

    @Override // ti8
    public final void K(int i) {
        V0();
        this.a.K(i);
    }

    @Override // ti8
    public final void K0() {
        V0();
        this.a.K0();
    }

    @Override // ti8
    public final int L() {
        V0();
        return this.a.L();
    }

    @Override // ti8
    public final void L0() {
        V0();
        this.a.L0();
    }

    @Override // ti8
    public final void M(u8f u8fVar) {
        V0();
        this.a.M(u8fVar);
    }

    @Override // ti8
    public final xu6 M0() {
        V0();
        return this.a.M0();
    }

    @Override // ti8
    public final boolean N() {
        return this.a.N();
    }

    @Override // ti8
    public final void N0(List list) {
        V0();
        this.a.N0(list);
    }

    @Override // ti8
    public final void O(int i) {
        V0();
        this.a.O(i);
    }

    @Override // ti8
    public final long O0() {
        V0();
        return this.a.O0();
    }

    @Override // ti8
    public final void P(int i, int i2) {
        V0();
        this.a.P(i, i2);
    }

    @Override // ti8
    public final boolean P0() {
        V0();
        return this.a.P0();
    }

    @Override // ti8
    public final void Q(SurfaceHolder surfaceHolder) {
        V0();
        this.a.Q(surfaceHolder);
    }

    public final si8 Q0() {
        long j;
        long j2;
        int i;
        int i2;
        boolean m0 = m0(16);
        boolean m02 = m0(17);
        int l0 = m02 ? l0() : 0;
        d7i.q(l0 >= 0);
        int A = m02 ? A() : 0;
        d7i.q(A >= 0);
        if (m02) {
            dze y0 = y0();
            if (!y0.p()) {
                d7i.q(l0 < y0.o());
                cze m = y0.m(l0, new cze(), 0L);
                d7i.q(A == ojf.j(A, m.m, m.n));
            }
        }
        pu6 u = m0 ? u() : null;
        if (m0) {
            long l = l();
            long Y = Y();
            int k0 = k0();
            i2 = L();
            j = l;
            j2 = Y;
            i = k0;
        } else {
            j = 0;
            j2 = 0;
            i = -1;
            i2 = -1;
        }
        return new si8(null, l0, u, null, A, j, j2, i, i2);
    }

    @Override // ti8
    public final void R(float f) {
        V0();
        this.a.R(f);
    }

    public final i9a R0() {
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
        si8 Q0 = Q0();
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
        return new i9a(Q0, z, j5, j6, j7, i, j3, j, j2, j4);
    }

    @Override // ti8
    public final void S() {
        V0();
        this.a.S();
    }

    public final pu6 S0() {
        if (m0(16)) {
            return u();
        }
        return null;
    }

    @Override // ti8
    public final void T(List list, int i, long j) {
        V0();
        this.a.T(list, i, j);
    }

    public final dze T0() {
        return m0(17) ? y0() : S0() != null ? new dj8(this) : dze.a;
    }

    @Override // ti8
    public final v54 U() {
        V0();
        return this.a.U();
    }

    public final xu6 U0() {
        return m0(18) ? M0() : xu6.M;
    }

    @Override // ti8
    public final void V(boolean z) {
        V0();
        this.a.V(z);
    }

    public final void V0() {
        d7i.q(Looper.myLooper() == this.a.B0());
    }

    @Override // ti8
    public final void W(int i) {
        V0();
        this.a.W(i);
    }

    @Override // ti8
    public final long X() {
        V0();
        return this.a.X();
    }

    @Override // ti8
    public final long Y() {
        V0();
        return this.a.Y();
    }

    @Override // ti8
    public final void Z(int i, List list) {
        V0();
        this.a.Z(i, list);
    }

    @Override // ti8
    public final void a() {
        V0();
        this.a.a();
    }

    @Override // ti8
    public final void a0() {
        V0();
        this.a.a0();
    }

    @Override // ti8
    public final void b() {
        V0();
        this.a.b();
    }

    @Override // ti8
    public final long b0() {
        V0();
        return this.a.b0();
    }

    @Override // ti8
    public final void c(float f) {
        V0();
        this.a.c(f);
    }

    @Override // ti8
    public final boolean c0() {
        V0();
        return this.a.c0();
    }

    @Override // ti8
    public final boolean d() {
        V0();
        return this.a.d();
    }

    @Override // ti8
    public final void d0() {
        V0();
        this.a.d0();
    }

    @Override // ti8
    public final void e(di8 di8Var) {
        V0();
        this.a.e(di8Var);
    }

    @Override // ti8
    public final void e0(int i) {
        V0();
        this.a.e0(i);
    }

    @Override // ti8
    public final void f(long j) {
        V0();
        this.a.f(j);
    }

    @Override // ti8
    public final w8f f0() {
        V0();
        return this.a.f0();
    }

    @Override // ti8
    public final di8 g() {
        V0();
        return this.a.g();
    }

    @Override // ti8
    public final xu6 g0() {
        V0();
        return this.a.g0();
    }

    @Override // ti8
    public final long getDuration() {
        V0();
        return this.a.getDuration();
    }

    @Override // ti8
    public final int h() {
        V0();
        return this.a.h();
    }

    @Override // ti8
    public final t33 h0() {
        V0();
        return this.a.h0();
    }

    @Override // ti8
    public final int i() {
        V0();
        return this.a.i();
    }

    @Override // ti8
    public final void i0(h10 h10Var, boolean z) {
        this.a.i0(h10Var, z);
    }

    @Override // ti8
    public final boolean j() {
        V0();
        return this.a.j();
    }

    @Override // ti8
    public final void j0(xu6 xu6Var) {
        V0();
        this.a.j0(xu6Var);
    }

    @Override // ti8
    public final void k() {
        V0();
        this.a.k();
    }

    @Override // ti8
    public final int k0() {
        V0();
        return this.a.k0();
    }

    @Override // ti8
    public final long l() {
        V0();
        return this.a.l();
    }

    @Override // ti8
    public final int l0() {
        V0();
        return this.a.l0();
    }

    @Override // ti8
    public final boolean m() {
        V0();
        return this.a.m();
    }

    @Override // ti8
    public final boolean m0(int i) {
        V0();
        return this.a.m0(i);
    }

    @Override // ti8
    public final long n() {
        V0();
        return this.a.n();
    }

    @Override // ti8
    public final void n0(int i) {
        V0();
        this.a.n0(i);
    }

    @Override // ti8
    public final long o() {
        V0();
        return this.a.o();
    }

    @Override // ti8
    public final void o0(boolean z) {
        V0();
        this.a.o0(z);
    }

    @Override // ti8
    public final void p(int i, long j) {
        V0();
        this.a.p(i, j);
    }

    @Override // ti8
    public final void p0(ri8 ri8Var) {
        V0();
        synchronized (this.b) {
            ri8 ri8Var2 = (ri8) this.b.remove(ri8Var);
            ti8 ti8Var = this.a;
            if (ri8Var2 != null) {
                ri8Var = ri8Var2;
            }
            ti8Var.p0(ri8Var);
        }
    }

    @Override // ti8
    public final pi8 q() {
        V0();
        return this.a.q();
    }

    @Override // ti8
    public final void q0(pu6 pu6Var) {
        V0();
        this.a.q0(pu6Var);
    }

    @Override // ti8
    public final void r(pu6 pu6Var, long j) {
        V0();
        this.a.r(pu6Var, j);
    }

    @Override // ti8
    public final void r0(List list, int i, int i2) {
        V0();
        this.a.r0(list, i, i2);
    }

    @Override // ti8
    public final boolean s() {
        V0();
        return this.a.s();
    }

    @Override // ti8
    public final void s0(int i, int i2) {
        V0();
        this.a.s0(i, i2);
    }

    @Override // ti8
    public final void stop() {
        V0();
        this.a.stop();
    }

    @Override // ti8
    public final void t() {
        V0();
        this.a.t();
    }

    @Override // ti8
    public final void t0(int i, int i2, int i3) {
        V0();
        this.a.t0(i, i2, i3);
    }

    @Override // ti8
    public final pu6 u() {
        V0();
        return this.a.u();
    }

    @Override // ti8
    public final boolean u0() {
        V0();
        return this.a.u0();
    }

    @Override // ti8
    public final void v(boolean z) {
        V0();
        this.a.v(z);
    }

    @Override // ti8
    public final int v0() {
        V0();
        return this.a.v0();
    }

    @Override // ti8
    public final int w() {
        V0();
        return this.a.w();
    }

    @Override // ti8
    public final void w0(List list) {
        V0();
        this.a.w0(list);
    }

    @Override // ti8
    public final long x() {
        V0();
        return this.a.x();
    }

    @Override // ti8
    public final int x0() {
        V0();
        return this.a.x0();
    }

    @Override // ti8
    public final void y(ri8 ri8Var) {
        V0();
        synchronized (this.b) {
            hp4 hp4Var = (hp4) this.b.get(ri8Var);
            if (hp4Var == null) {
                hp4Var = new hp4(this, ri8Var);
            }
            this.a.y(hp4Var);
            this.b.put(ri8Var, hp4Var);
        }
    }

    @Override // ti8
    public final dze y0() {
        V0();
        return this.a.y0();
    }

    @Override // ti8
    public final long z() {
        V0();
        return this.a.z();
    }

    @Override // ti8
    public final boolean z0() {
        V0();
        return this.a.z0();
    }
}
