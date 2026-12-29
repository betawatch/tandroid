// default package

import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseArray;
import java.io.IOException;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class jc3 implements fq8, l77, dv3 {
    public final irb a;
    public final aqe b;
    public final cqe c;
    public final qq d;
    public final SparseArray e;
    public df6 f;
    public fa4 h;
    public krb n;
    public boolean r;

    public jc3(irb irbVar) {
        irbVar.getClass();
        this.a = irbVar;
        this.f = new df6(lbf.B());
        aqe aqeVar = new aqe();
        this.b = aqeVar;
        this.c = new cqe();
        qq qqVar = new qq();
        qqVar.a = aqeVar;
        yr4 yr4Var = fv5.b;
        qqVar.b = gj9.e;
        qqVar.c = lj9.h;
        this.d = qqVar;
        this.e = new SparseArray();
    }

    @Override // fq8
    public final void A(l0f l0fVar) {
        al Q = Q();
        V(Q, 2, new fc3(Q, l0fVar, (byte) 1));
    }

    @Override // fq8
    public final void B(int i, gq8 gq8Var, gq8 gq8Var2) {
        if (i == 1) {
            this.r = false;
        }
        fa4 fa4Var = this.h;
        fa4Var.getClass();
        qq qqVar = this.d;
        qqVar.d = qq.g(fa4Var, (fv5) qqVar.b, (h77) qqVar.e, (aqe) qqVar.a);
        al Q = Q();
        V(Q, 11, new gc3(Q, i, gq8Var, gq8Var2));
    }

    @Override // fq8
    public final void C(c17 c17Var) {
        al Q = Q();
        V(Q, 14, new fc3(Q, c17Var, (byte) 15));
    }

    @Override // fq8
    public final void D(c17 c17Var) {
        al Q = Q();
        V(Q, 15, new ic3(Q, c17Var, (byte) 9));
    }

    @Override // fq8
    public final void E(dqe dqeVar, int i) {
        fa4 fa4Var = this.h;
        fa4Var.getClass();
        qq qqVar = this.d;
        qqVar.d = qq.g(fa4Var, (fv5) qqVar.b, (h77) qqVar.e, (aqe) qqVar.a);
        qqVar.u(fa4Var.y0());
        al Q = Q();
        V(Q, 0, new ic3(Q, i));
    }

    @Override // fq8
    public final void F(o94 o94Var) {
        h77 h77Var;
        al Q = (!(o94Var instanceof o94) || (h77Var = o94Var.r) == null) ? Q() : R(h77Var);
        V(Q, 10, new fc3(Q, o94Var, (byte) 0));
    }

    @Override // fq8
    public final void G(o94 o94Var) {
        h77 h77Var;
        al Q = (!(o94Var instanceof o94) || (h77Var = o94Var.r) == null) ? Q() : R(h77Var);
        V(Q, 10, new ao2(Q, o94Var, (byte) 16));
    }

    @Override // fq8
    public final void H(gj9 gj9Var) {
        al Q = Q();
        V(Q, 27, new fc3(Q, gj9Var, (byte) 4));
    }

    @Override // fq8
    public final void I(int i, boolean z) {
        al Q = Q();
        V(Q, -1, new kp2(Q, z, i));
    }

    @Override // dv3
    public final void J(int i, h77 h77Var) {
        al T = T(i, h77Var);
        V(T, 1027, new ic3(T, (byte) 0));
    }

    @Override // fq8
    public final void K(rp8 rp8Var) {
        al Q = Q();
        V(Q, 12, new kp2(Q, rp8Var, (byte) 21));
    }

    @Override // fq8
    public final void L(dq8 dq8Var) {
        al Q = Q();
        V(Q, 13, new ic3(Q, dq8Var, (byte) 12));
    }

    @Override // fq8
    public final void M(on7 on7Var) {
        al Q = Q();
        V(Q, 28, new kp2(Q, on7Var, (byte) 25));
    }

    @Override // fq8
    public final void N(int i, int i2) {
        al U = U();
        V(U, 24, new fc3(U, i, i2));
    }

    @Override // l77
    public final void O(int i, h77 h77Var, ih6 ih6Var, y07 y07Var, int i2) {
        al T = T(i, h77Var);
        V(T, 1000, new fc3(T, ih6Var, y07Var, i2));
    }

    @Override // fq8
    public final void P(boolean z) {
        al Q = Q();
        V(Q, 7, new kp2(Q, z));
    }

    public final al Q() {
        return R((h77) this.d.d);
    }

    public final al R(h77 h77Var) {
        this.h.getClass();
        dqe dqeVar = h77Var == null ? null : (dqe) ((lj9) this.d.c).get(h77Var);
        if (h77Var != null && dqeVar != null) {
            return S(dqeVar, dqeVar.g(h77Var.a, this.b).c, h77Var);
        }
        int l0 = this.h.l0();
        dqe y0 = this.h.y0();
        if (l0 >= y0.o()) {
            y0 = dqe.a;
        }
        return S(y0, l0, null);
    }

    public final al S(dqe dqeVar, int i, h77 h77Var) {
        h77 h77Var2 = dqeVar.p() ? null : h77Var;
        this.a.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = dqeVar.equals(this.h.y0()) && i == this.h.l0();
        long j = 0;
        if (h77Var2 == null || !h77Var2.c()) {
            if (z) {
                j = this.h.Y();
            } else if (!dqeVar.p()) {
                j = lbf.n0(dqeVar.m(i, this.c, 0L).k);
            }
        } else if (z && this.h.k0() == h77Var2.b && this.h.L() == h77Var2.c) {
            j = this.h.k();
        }
        return new al(elapsedRealtime, dqeVar, i, h77Var2, j, this.h.y0(), this.h.l0(), (h77) this.d.d, this.h.k(), this.h.o());
    }

    public final al T(int i, h77 h77Var) {
        this.h.getClass();
        if (h77Var != null) {
            return ((dqe) ((lj9) this.d.c).get(h77Var)) != null ? R(h77Var) : S(dqe.a, i, h77Var);
        }
        dqe y0 = this.h.y0();
        if (i >= y0.o()) {
            y0 = dqe.a;
        }
        return S(y0, i, null);
    }

    public final al U() {
        return R((h77) this.d.f);
    }

    public final void V(al alVar, int i, af6 af6Var) {
        this.e.put(i, alVar);
        this.f.e(i, af6Var);
    }

    public final void W(fa4 fa4Var, Looper looper) {
        wyh.q(this.h == null || ((fv5) this.d.b).isEmpty());
        this.h = fa4Var;
        irb irbVar = this.a;
        this.n = irbVar.a(looper, null);
        df6 df6Var = this.f;
        f92 f92Var = new f92((Object) this, (Object) fa4Var, (byte) 19);
        wyh.q(irbVar != null);
        this.f = new df6(df6Var.e, looper, looper.getThread(), irbVar, f92Var, df6Var.j);
    }

    @Override // dv3
    public final void a(int i, h77 h77Var, Exception exc) {
        al T = T(i, h77Var);
        V(T, 1024, new fc3(T, exc, (byte) 21));
    }

    @Override // l77
    public final void b(int i, h77 h77Var, y07 y07Var) {
        al T = T(i, h77Var);
        V(T, 1004, new f92((Object) T, (Object) y07Var, (byte) 20));
    }

    @Override // fq8
    public final void c(int i) {
        al U = U();
        V(U, 21, new fc3(U, i, (byte) 25));
    }

    @Override // l77
    public final void d(int i, h77 h77Var, y07 y07Var) {
        al T = T(i, h77Var);
        V(T, 1005, new fc3(T, y07Var, (byte) 29));
    }

    @Override // fq8
    public final void e(ahf ahfVar) {
        al U = U();
        V(U, 25, new hc3(U, ahfVar));
    }

    @Override // fq8
    public final void f(int i) {
        al Q = Q();
        V(Q, 6, new kp2(Q, i));
    }

    @Override // fq8
    public final void g(int i) {
        al Q = Q();
        V(Q, 8, new fc3(Q, i, (byte) 7));
    }

    @Override // fq8
    public final void h(boolean z) {
        al U = U();
        V(U, 23, new ic3(U, z, (byte) 3));
    }

    @Override // fq8
    public final void l(n10 n10Var) {
        al U = U();
        V(U, 20, new kp2(U, n10Var, (byte) 24));
    }

    @Override // fq8
    public final void m(j0f j0fVar) {
        al Q = Q();
        V(Q, 19, new ic3(Q, j0fVar, (byte) 2));
    }

    @Override // dv3
    public final void n(int i, h77 h77Var, int i2) {
        al T = T(i, h77Var);
        V(T, 1022, new fc3(T, i2, (byte) 20));
    }

    @Override // fq8
    public final void o(boolean z) {
        al Q = Q();
        V(Q, 3, new fc3(Q, z));
    }

    @Override // fq8
    public final void p(int i, boolean z) {
        al Q = Q();
        V(Q, 5, new fc3(Q, z, i));
    }

    @Override // fq8
    public final void q(float f) {
        al U = U();
        V(U, 22, new ic3(U, f));
    }

    @Override // fq8
    public final void r(int i, u07 u07Var) {
        al Q = Q();
        V(Q, 1, new ic3(Q, u07Var, i));
    }

    @Override // l77
    public final void s(int i, h77 h77Var, ih6 ih6Var, y07 y07Var) {
        al T = T(i, h77Var);
        V(T, 1002, new fc3(T, (Object) ih6Var, (Object) y07Var, (byte) 18));
    }

    @Override // fq8
    public final void t(int i) {
        al Q = Q();
        V(Q, 4, new fc3(Q, i, (byte) 6));
    }

    @Override // l77
    public final void u(int i, h77 h77Var, ih6 ih6Var, y07 y07Var) {
        al T = T(i, h77Var);
        V(T, 1001, new fc3(T, (Object) ih6Var, (Object) y07Var, (byte) 22));
    }

    @Override // fq8
    public final void v(boolean z) {
        al Q = Q();
        V(Q, 9, new ic3(Q, z, (byte) 10));
    }

    @Override // l77
    public final void w(int i, h77 h77Var, ih6 ih6Var, y07 y07Var, IOException iOException, boolean z) {
        al T = T(i, h77Var);
        V(T, 1003, new ao2(T, ih6Var, y07Var, iOException, z));
    }

    @Override // dv3
    public final void x(int i, h77 h77Var, lo7 lo7Var) {
        al T = T(i, h77Var);
        V(T, 1023, new ic3(T, lo7Var, (byte) 7));
    }

    @Override // fq8
    public final void y(l63 l63Var) {
        al Q = Q();
        V(Q, 27, new fc3(Q, l63Var, (byte) 8));
    }

    @Override // dv3
    public final void z(int i, h77 h77Var) {
        al T = T(i, h77Var);
        V(T, 1025, new ic3(T, (byte) 8));
    }

    @Override // fq8
    public final void onRenderedFirstFrame() {
    }

    @Override // fq8
    public final void i(eq8 eq8Var) {
    }

    @Override // fq8
    public final void j(boolean z) {
    }

    @Override // fq8
    public final void k(int i) {
    }
}
