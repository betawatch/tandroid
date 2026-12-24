// default package

import android.os.Looper;
import android.os.SystemClock;
import android.view.SurfaceHolder;
import java.util.IdentityHashMap;
import java.util.List;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class br8 implements qq8 {
    public final qq8 a;
    public final IdentityHashMap b = new IdentityHashMap();

    public br8(qq8 qq8Var) {
        this.a = qq8Var;
    }

    @Override // qq8
    public final int A() {
        V0();
        return this.a.A();
    }

    @Override // qq8
    public final void A0(int i, p07 p07Var) {
        V0();
        this.a.A0(i, p07Var);
    }

    @Override // qq8
    public final buc B() {
        V0();
        return this.a.B();
    }

    @Override // qq8
    public final Looper B0() {
        return this.a.B0();
    }

    @Override // qq8
    public final void C() {
        V0();
        this.a.C();
    }

    @Override // qq8
    public final void C0() {
        V0();
        this.a.C0();
    }

    @Override // qq8
    public final float D() {
        V0();
        return this.a.D();
    }

    @Override // qq8
    public final void D0(p07 p07Var) {
        V0();
        this.a.D0(p07Var);
    }

    @Override // qq8
    public final void E() {
        V0();
        this.a.E();
    }

    @Override // qq8
    public final void E0() {
        V0();
        this.a.E0();
    }

    @Override // qq8
    public final z00 F() {
        V0();
        return this.a.F();
    }

    @Override // qq8
    public final boolean F0() {
        V0();
        return this.a.F0();
    }

    @Override // qq8
    public final void G(int i, boolean z) {
        V0();
        this.a.G(i, z);
    }

    @Override // qq8
    public final bfc G0() {
        V0();
        return this.a.G0();
    }

    @Override // qq8
    public final ph3 H() {
        V0();
        return this.a.H();
    }

    @Override // qq8
    public final long H0() {
        V0();
        return this.a.H0();
    }

    @Override // qq8
    public final void I() {
        V0();
        this.a.I();
    }

    @Override // qq8
    public final void I0(int i) {
        V0();
        this.a.I0(i);
    }

    @Override // qq8
    public final void J(int i, int i2) {
        V0();
        this.a.J(i, i2);
    }

    @Override // qq8
    public final void J0() {
        V0();
        this.a.J0();
    }

    @Override // qq8
    public final void K(int i) {
        V0();
        this.a.K(i);
    }

    @Override // qq8
    public final void K0() {
        V0();
        this.a.K0();
    }

    @Override // qq8
    public final int L() {
        V0();
        return this.a.L();
    }

    @Override // qq8
    public final void L0() {
        V0();
        this.a.L0();
    }

    @Override // qq8
    public final void M(bfc bfcVar) {
        V0();
        this.a.M(bfcVar);
    }

    @Override // qq8
    public final x07 M0() {
        V0();
        return this.a.M0();
    }

    @Override // qq8
    public final boolean N() {
        return this.a.N();
    }

    @Override // qq8
    public final void N0(List list) {
        V0();
        this.a.N0(list);
    }

    @Override // qq8
    public final void O(int i) {
        V0();
        this.a.O(i);
    }

    @Override // qq8
    public final long O0() {
        V0();
        return this.a.O0();
    }

    @Override // qq8
    public final void P(int i, int i2) {
        V0();
        this.a.P(i, i2);
    }

    @Override // qq8
    public final boolean P0() {
        V0();
        return this.a.P0();
    }

    @Override // qq8
    public final void Q(SurfaceHolder surfaceHolder) {
        V0();
        this.a.Q(surfaceHolder);
    }

    public final pq8 Q0() {
        long j;
        long j2;
        int i;
        int i2;
        boolean m0 = m0(16);
        boolean m02 = m0(17);
        int l0 = m02 ? l0() : 0;
        uaf.p(l0 >= 0);
        int A = m02 ? A() : 0;
        uaf.p(A >= 0);
        if (m02) {
            y4c y0 = y0();
            if (!y0.p()) {
                uaf.p(l0 < y0.o());
                x4c m = y0.m(l0, new x4c(), 0L);
                uaf.p(A == spc.i(A, m.m, m.n));
            }
        }
        p07 u = m0 ? u() : null;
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
        return new pq8(null, l0, u, null, A, j, j2, i, i2);
    }

    @Override // qq8
    public final void R(float f) {
        V0();
        this.a.R(f);
    }

    public final hla R0() {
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
        pq8 Q0 = Q0();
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
        return new hla(Q0, z, j5, j6, j7, i, j3, j, j2, j4);
    }

    @Override // qq8
    public final void S() {
        V0();
        this.a.S();
    }

    public final p07 S0() {
        if (m0(16)) {
            return u();
        }
        return null;
    }

    @Override // qq8
    public final void T(List list, int i, long j) {
        V0();
        this.a.T(list, i, j);
    }

    public final y4c T0() {
        return m0(17) ? y0() : S0() != null ? new ar8(this) : y4c.a;
    }

    @Override // qq8
    public final a94 U() {
        V0();
        return this.a.U();
    }

    public final x07 U0() {
        return m0(18) ? M0() : x07.M;
    }

    @Override // qq8
    public final void V(boolean z) {
        V0();
        this.a.V(z);
    }

    public final void V0() {
        uaf.p(Looper.myLooper() == this.a.B0());
    }

    @Override // qq8
    public final void W(int i) {
        V0();
        this.a.W(i);
    }

    @Override // qq8
    public final long X() {
        V0();
        return this.a.X();
    }

    @Override // qq8
    public final long Y() {
        V0();
        return this.a.Y();
    }

    @Override // qq8
    public final void Z(int i, List list) {
        V0();
        this.a.Z(i, list);
    }

    @Override // qq8
    public final void a() {
        V0();
        this.a.a();
    }

    @Override // qq8
    public final void a0() {
        V0();
        this.a.a0();
    }

    @Override // qq8
    public final void b(bq8 bq8Var) {
        V0();
        this.a.b(bq8Var);
    }

    @Override // qq8
    public final long b0() {
        V0();
        return this.a.b0();
    }

    @Override // qq8
    public final void c() {
        V0();
        this.a.c();
    }

    @Override // qq8
    public final boolean c0() {
        V0();
        return this.a.c0();
    }

    @Override // qq8
    public final void d(long j) {
        V0();
        this.a.d(j);
    }

    @Override // qq8
    public final void d0() {
        V0();
        this.a.d0();
    }

    @Override // qq8
    public final void e(float f) {
        V0();
        this.a.e(f);
    }

    @Override // qq8
    public final void e0(int i) {
        V0();
        this.a.e0(i);
    }

    @Override // qq8
    public final bq8 f() {
        V0();
        return this.a.f();
    }

    @Override // qq8
    public final dfc f0() {
        V0();
        return this.a.f0();
    }

    @Override // qq8
    public final boolean g() {
        V0();
        return this.a.g();
    }

    @Override // qq8
    public final x07 g0() {
        V0();
        return this.a.g0();
    }

    @Override // qq8
    public final long getDuration() {
        V0();
        return this.a.getDuration();
    }

    @Override // qq8
    public final int h() {
        V0();
        return this.a.h();
    }

    @Override // qq8
    public final d73 h0() {
        V0();
        return this.a.h0();
    }

    @Override // qq8
    public final boolean i() {
        V0();
        return this.a.i();
    }

    @Override // qq8
    public final void i0(z00 z00Var, boolean z) {
        this.a.i0(z00Var, z);
    }

    @Override // qq8
    public final void j() {
        V0();
        this.a.j();
    }

    @Override // qq8
    public final void j0(x07 x07Var) {
        V0();
        this.a.j0(x07Var);
    }

    @Override // qq8
    public final long k() {
        V0();
        return this.a.k();
    }

    @Override // qq8
    public final int k0() {
        V0();
        return this.a.k0();
    }

    @Override // qq8
    public final int l() {
        V0();
        return this.a.l();
    }

    @Override // qq8
    public final int l0() {
        V0();
        return this.a.l0();
    }

    @Override // qq8
    public final boolean m() {
        V0();
        return this.a.m();
    }

    @Override // qq8
    public final boolean m0(int i) {
        V0();
        return this.a.m0(i);
    }

    @Override // qq8
    public final long n() {
        V0();
        return this.a.n();
    }

    @Override // qq8
    public final void n0(int i) {
        V0();
        this.a.n0(i);
    }

    @Override // qq8
    public final long o() {
        V0();
        return this.a.o();
    }

    @Override // qq8
    public final void o0(boolean z) {
        V0();
        this.a.o0(z);
    }

    @Override // qq8
    public final void p(int i, long j) {
        V0();
        this.a.p(i, j);
    }

    @Override // qq8
    public final void p0(oq8 oq8Var) {
        V0();
        synchronized (this.b) {
            oq8 oq8Var2 = (oq8) this.b.remove(oq8Var);
            qq8 qq8Var = this.a;
            if (oq8Var2 != null) {
                oq8Var = oq8Var2;
            }
            qq8Var.p0(oq8Var);
        }
    }

    @Override // qq8
    public final mq8 q() {
        V0();
        return this.a.q();
    }

    @Override // qq8
    public final void q0(p07 p07Var) {
        V0();
        this.a.q0(p07Var);
    }

    @Override // qq8
    public final void r(p07 p07Var, long j) {
        V0();
        this.a.r(p07Var, j);
    }

    @Override // qq8
    public final void r0(List list, int i, int i2) {
        V0();
        this.a.r0(list, i, i2);
    }

    @Override // qq8
    public final boolean s() {
        V0();
        return this.a.s();
    }

    @Override // qq8
    public final void s0(int i, int i2) {
        V0();
        this.a.s0(i, i2);
    }

    @Override // qq8
    public final void stop() {
        V0();
        this.a.stop();
    }

    @Override // qq8
    public final void t() {
        V0();
        this.a.t();
    }

    @Override // qq8
    public final void t0(int i, int i2, int i3) {
        V0();
        this.a.t0(i, i2, i3);
    }

    @Override // qq8
    public final p07 u() {
        V0();
        return this.a.u();
    }

    @Override // qq8
    public final boolean u0() {
        V0();
        return this.a.u0();
    }

    @Override // qq8
    public final void v(boolean z) {
        V0();
        this.a.v(z);
    }

    @Override // qq8
    public final int v0() {
        V0();
        return this.a.v0();
    }

    @Override // qq8
    public final int w() {
        V0();
        return this.a.w();
    }

    @Override // qq8
    public final void w0(List list) {
        V0();
        this.a.w0(list);
    }

    @Override // qq8
    public final long x() {
        V0();
        return this.a.x();
    }

    @Override // qq8
    public final int x0() {
        V0();
        return this.a.x0();
    }

    @Override // qq8
    public final void y(oq8 oq8Var) {
        V0();
        synchronized (this.b) {
            ts4 ts4Var = (ts4) this.b.get(oq8Var);
            if (ts4Var == null) {
                ts4Var = new ts4(this, oq8Var);
            }
            this.a.y(ts4Var);
            this.b.put(oq8Var, ts4Var);
        }
    }

    @Override // qq8
    public final y4c y0() {
        V0();
        return this.a.y0();
    }

    @Override // qq8
    public final long z() {
        V0();
        return this.a.z();
    }

    @Override // qq8
    public final boolean z0() {
        V0();
        return this.a.z0();
    }
}
