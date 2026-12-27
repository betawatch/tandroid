// default package

import android.os.Handler;
import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class r50 implements xv8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ r50(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // xv8
    public final void A(u4e u4eVar) {
        byte b = this.a;
    }

    @Override // xv8
    public final void B(int i, yv8 yv8Var, yv8 yv8Var2) {
        byte b = this.a;
    }

    @Override // xv8
    public final void C(f67 f67Var) {
        byte b = this.a;
    }

    @Override // xv8
    public final void D(f67 f67Var) {
        byte b = this.a;
    }

    @Override // xv8
    public final void E(nud nudVar, int i) {
        byte b = this.a;
    }

    @Override // xv8
    public final void F(bd4 bd4Var) {
        byte b = this.a;
    }

    @Override // xv8
    public final void G(bd4 bd4Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((y50) obj).h(bd4Var);
                break;
            case 1:
                y5a y5aVar = (y5a) obj;
                y5aVar.o.b("preview player error: code=" + bd4Var.a);
                if (y5aVar.l0 == 5) {
                    y5aVar.B();
                    y5aVar.d.getClass();
                    y5aVar.v();
                    break;
                } else {
                    y5aVar.l(bd4Var);
                    break;
                }
            case 2:
                lk4.e("[RtmpStream] player error", bd4Var);
                m8a m8aVar = (m8a) obj;
                m8aVar.j.clear();
                sd4 sd4Var = m8aVar.f;
                if (sd4Var != null) {
                    sd4Var.t();
                    m8aVar.f.d();
                    break;
                }
                break;
        }
    }

    @Override // xv8
    public final void H(up9 up9Var) {
        byte b = this.a;
    }

    @Override // xv8
    public final void I(int i, boolean z) {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            case 3:
                break;
            default:
                cke ckeVar = (cke) this.b;
                if (!ckeVar.L && i == 3) {
                    ckeVar.L = true;
                    if (ckeVar.K && ckeVar.M) {
                        ckeVar.g0();
                        break;
                    }
                }
                break;
        }
    }

    @Override // xv8
    public final void K(jv8 jv8Var) {
        byte b = this.a;
    }

    @Override // xv8
    public final void L(vv8 vv8Var) {
        byte b = this.a;
    }

    @Override // xv8
    public final void M(ys7 ys7Var) {
        byte b = this.a;
    }

    @Override // xv8
    public final void N(int i, int i2) {
        byte b = this.a;
    }

    @Override // xv8
    public final void P(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                y50 y50Var = (y50) obj;
                p50 p50Var = y50Var.E;
                Handler handler = y50Var.i;
                if (y50Var.u != z) {
                    y50Var.u = z;
                    handler.removeCallbacks(p50Var);
                    if (z) {
                        handler.post(p50Var);
                    }
                    y50Var.f.getClass();
                    y50Var.n();
                    break;
                }
                break;
            case 1:
                y5a y5aVar = (y5a) obj;
                if (y5aVar.l0 == 5) {
                    y5aVar.J(z);
                    break;
                }
                break;
        }
    }

    @Override // xv8
    public final void b(cle cleVar) {
        int i;
        int i2;
        switch (this.a) {
            case 2:
                l8a l8aVar = ((m8a) this.b).g;
                if (l8aVar != null && (i = cleVar.a) > 0 && (i2 = cleVar.b) > 0) {
                    l8aVar.a(i, i2);
                    break;
                }
                break;
        }
    }

    @Override // xv8
    public final void c(int i) {
        byte b = this.a;
    }

    @Override // xv8
    public final void d(wv8 wv8Var) {
        switch (this.a) {
            case 3:
                ic0 ic0Var = (ic0) this.b;
                ((pwb) ic0Var.g).a();
                ((qwb) ic0Var.h).a();
                ((rwb) ic0Var.i).a();
                ((swb) ic0Var.j).a();
                break;
        }
    }

    @Override // xv8
    public final void e(boolean z) {
        byte b = this.a;
    }

    @Override // xv8
    public final void f(int i) {
        byte b = this.a;
    }

    @Override // xv8
    public final void g(int i) {
        byte b = this.a;
    }

    @Override // xv8
    public final void h(int i) {
        byte b = this.a;
    }

    @Override // xv8
    public final void k(boolean z) {
        byte b = this.a;
    }

    @Override // xv8
    public final void l(c20 c20Var) {
        byte b = this.a;
    }

    @Override // xv8
    public final void n(r4e r4eVar) {
        byte b = this.a;
    }

    @Override // xv8
    public final void onRenderedFirstFrame() {
        switch (this.a) {
            case 1:
                y5a y5aVar = (y5a) this.b;
                if (y5aVar.l0 == 5) {
                    s sVar = (s) y5aVar.d.b;
                    sVar.D(true);
                    sVar.w();
                    break;
                }
                break;
        }
    }

    @Override // xv8
    public final void p(boolean z) {
        byte b = this.a;
    }

    @Override // xv8
    public final void q(int i, boolean z) {
        byte b = this.a;
    }

    @Override // xv8
    public final void r(float f) {
        byte b = this.a;
    }

    @Override // xv8
    public final void s(int i, x57 x57Var) {
        byte b = this.a;
    }

    @Override // xv8
    public final void u(int i) {
        sd4 sd4Var;
        sd4 sd4Var2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                y50 y50Var = (y50) obj;
                if (i == 4 && y50Var.G == 5 && (sd4Var = y50Var.A) != null) {
                    sd4Var.l1(y50Var.r);
                    y50Var.A.V(false);
                    break;
                }
                break;
            case 1:
                y5a y5aVar = (y5a) obj;
                y5aVar.o.b("preview playback state=" + i);
                if (y5aVar.l0 == 5 && i == 4 && (sd4Var2 = y5aVar.e0) != null) {
                    sd4Var2.l1(y5aVar.S);
                    y5aVar.e0.V(true);
                    break;
                }
                break;
            case 2:
                m8a m8aVar = (m8a) obj;
                m8aVar.l = i == 4;
                if (m8aVar.f != null) {
                    StringBuilder sb = new StringBuilder("player state ");
                    sb.append(i != 1 ? i != 2 ? i != 3 ? i != 4 ? String.valueOf(i) : "ended" : "ready" : "buffering" : "idle");
                    sb.append(" at item ");
                    sb.append(m8aVar.f.l0());
                    sb.append("/");
                    sb.append(m8aVar.j.size());
                    sb.append(" +");
                    sb.append(m8aVar.f.j());
                    sb.append(" ms");
                    m8aVar.a(sb.toString());
                    break;
                }
                break;
        }
    }

    @Override // xv8
    public final void w(boolean z) {
        byte b = this.a;
    }

    @Override // xv8
    public final void y(f93 f93Var) {
        byte b = this.a;
    }

    private final void B1() {
    }

    private final void C1() {
    }

    private final void D1() {
    }

    private final void E1() {
    }

    private final void A0(f67 f67Var) {
    }

    private final void B0(f67 f67Var) {
    }

    private final void C0(f67 f67Var) {
    }

    private final void D0(f67 f67Var) {
    }

    private final void E0(f67 f67Var) {
    }

    private final void F0(ys7 ys7Var) {
    }

    private final void F1(int i) {
    }

    private final void G0(ys7 ys7Var) {
    }

    private final void G1(int i) {
    }

    private final void H0(ys7 ys7Var) {
    }

    private final void H1(int i) {
    }

    private final void I0(ys7 ys7Var) {
    }

    private final void I1(int i) {
    }

    private final void J(int i) {
    }

    private final void J0(ys7 ys7Var) {
    }

    private final void J1(int i) {
    }

    private final void K1(boolean z) {
    }

    private final void L1(boolean z) {
    }

    private final void M1(boolean z) {
    }

    private final void N1(boolean z) {
    }

    private final void O(vv8 vv8Var) {
    }

    private final void O1(boolean z) {
    }

    private final void P0(jv8 jv8Var) {
    }

    private final void P1(boolean z) {
    }

    private final void Q(vv8 vv8Var) {
    }

    private final void Q0(jv8 jv8Var) {
    }

    private final void Q1(boolean z) {
    }

    private final void R(vv8 vv8Var) {
    }

    private final void R0(jv8 jv8Var) {
    }

    private final void R1(boolean z) {
    }

    private final void S(vv8 vv8Var) {
    }

    private final void S0(jv8 jv8Var) {
    }

    private final void S1(boolean z) {
    }

    private final void T(vv8 vv8Var) {
    }

    private final void T0(jv8 jv8Var) {
    }

    private final void T1(boolean z) {
    }

    private final void U(f93 f93Var) {
    }

    private final void U0(int i) {
    }

    private final void V(up9 up9Var) {
    }

    private final void V0(int i) {
    }

    private final void W(f93 f93Var) {
    }

    private final void W0(int i) {
    }

    private final void X(up9 up9Var) {
    }

    private final void X0(int i) {
    }

    private final void Y(f93 f93Var) {
    }

    private final void Y0(int i) {
    }

    private final void Z(up9 up9Var) {
    }

    private final void Z0(int i) {
    }

    private final void a(c20 c20Var) {
    }

    private final void a0(f93 f93Var) {
    }

    private final void a1(int i) {
    }

    private final void b0(up9 up9Var) {
    }

    private final void b1(bd4 bd4Var) {
    }

    private final void c0(f93 f93Var) {
    }

    private final void c1(bd4 bd4Var) {
    }

    private final void d0(up9 up9Var) {
    }

    private final void d1(bd4 bd4Var) {
    }

    private final void e0(wv8 wv8Var) {
    }

    private final void e1(bd4 bd4Var) {
    }

    private final void e2(r4e r4eVar) {
    }

    private final void f0(wv8 wv8Var) {
    }

    private final void f1(bd4 bd4Var) {
    }

    private final void f2(r4e r4eVar) {
    }

    private final void g0(wv8 wv8Var) {
    }

    private final void g1(bd4 bd4Var) {
    }

    private final void g2(r4e r4eVar) {
    }

    private final void h0(wv8 wv8Var) {
    }

    private final void h1(bd4 bd4Var) {
    }

    private final void h2(r4e r4eVar) {
    }

    private final void i(c20 c20Var) {
    }

    private final void i0(boolean z) {
    }

    private final void i2(r4e r4eVar) {
    }

    private final void j(c20 c20Var) {
    }

    private final void j0(boolean z) {
    }

    private final void j2(u4e u4eVar) {
    }

    private final void k0(boolean z) {
    }

    private final void k2(u4e u4eVar) {
    }

    private final void l0(boolean z) {
    }

    private final void l2(u4e u4eVar) {
    }

    private final void m(c20 c20Var) {
    }

    private final void m0(boolean z) {
    }

    private final void m1(f67 f67Var) {
    }

    private final void m2(u4e u4eVar) {
    }

    private final void n0(boolean z) {
    }

    private final void n1(f67 f67Var) {
    }

    private final void n2(u4e u4eVar) {
    }

    private final void o(c20 c20Var) {
    }

    private final void o0(boolean z) {
    }

    private final void o1(f67 f67Var) {
    }

    private final void o2(cle cleVar) {
    }

    private final void p0(boolean z) {
    }

    private final void p1(f67 f67Var) {
    }

    private final void p2(cle cleVar) {
    }

    private final void q0(boolean z) {
    }

    private final void q1(f67 f67Var) {
    }

    private final void q2(cle cleVar) {
    }

    private final void r0(boolean z) {
    }

    private final void r1(int i) {
    }

    private final void r2(cle cleVar) {
    }

    private final void s0(boolean z) {
    }

    private final void s2(float f) {
    }

    private final void t(int i) {
    }

    private final void t0(boolean z) {
    }

    private final void t1(int i) {
    }

    private final void t2(float f) {
    }

    private final void u0(boolean z) {
    }

    private final void u2(float f) {
    }

    private final void v(int i) {
    }

    private final void v1(int i) {
    }

    private final void v2(float f) {
    }

    private final void w2(float f) {
    }

    private final void x(int i) {
    }

    private final void x1(int i) {
    }

    private final void z(int i) {
    }

    private final void z1(int i) {
    }

    private final void K0(int i, boolean z) {
    }

    private final void L0(int i, boolean z) {
    }

    private final void M0(int i, boolean z) {
    }

    private final void N0(int i, boolean z) {
    }

    private final void O0(int i, boolean z) {
    }

    private final void U1(int i, int i2) {
    }

    private final void V1(int i, int i2) {
    }

    private final void W1(int i, int i2) {
    }

    private final void X1(int i, int i2) {
    }

    private final void Y1(int i, int i2) {
    }

    private final void Z1(nud nudVar, int i) {
    }

    private final void a2(nud nudVar, int i) {
    }

    private final void b2(nud nudVar, int i) {
    }

    private final void c2(nud nudVar, int i) {
    }

    private final void d2(nud nudVar, int i) {
    }

    private final void i1(int i, boolean z) {
    }

    private final void j1(int i, boolean z) {
    }

    private final void k1(int i, boolean z) {
    }

    private final void l1(int i, boolean z) {
    }

    private final void v0(int i, x57 x57Var) {
    }

    private final void w0(int i, x57 x57Var) {
    }

    private final void x0(int i, x57 x57Var) {
    }

    private final void y0(int i, x57 x57Var) {
    }

    private final void z0(int i, x57 x57Var) {
    }

    private final void A1(int i, yv8 yv8Var, yv8 yv8Var2) {
    }

    private final void s1(int i, yv8 yv8Var, yv8 yv8Var2) {
    }

    private final void u1(int i, yv8 yv8Var, yv8 yv8Var2) {
    }

    private final void w1(int i, yv8 yv8Var, yv8 yv8Var2) {
    }

    private final void y1(int i, yv8 yv8Var, yv8 yv8Var2) {
    }
}
