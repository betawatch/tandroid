// default package

import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseArray;
import java.io.IOException;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class p93 implements ri8, g17, ds3 {
    public final peb a;
    public final aze b;
    public final cze c;
    public final sq d;
    public final SparseArray e;
    public m96 f;
    public m64 h;
    public reb n;
    public boolean r;

    public p93(peb pebVar) {
        pebVar.getClass();
        this.a = pebVar;
        this.f = new m96(ojf.B());
        aze azeVar = new aze();
        this.b = azeVar;
        this.c = new cze();
        sq sqVar = new sq();
        sqVar.a = azeVar;
        sn4 sn4Var = xp5.b;
        sqVar.b = da9.e;
        sqVar.c = ia9.h;
        this.d = sqVar;
        this.e = new SparseArray();
    }

    @Override // ri8
    public final void A(int i, si8 si8Var, si8 si8Var2) {
        if (i == 1) {
            this.r = false;
        }
        m64 m64Var = this.h;
        m64Var.getClass();
        sq sqVar = this.d;
        sqVar.d = sq.h(m64Var, (xp5) sqVar.b, (c17) sqVar.e, (aze) sqVar.a);
        cl Q = Q();
        V(Q, 11, new m93(Q, i, si8Var, si8Var2));
    }

    @Override // ri8
    public final void B(xu6 xu6Var) {
        cl Q = Q();
        V(Q, 14, new l93(Q, xu6Var, (byte) 15));
    }

    @Override // ri8
    public final void C(xu6 xu6Var) {
        cl Q = Q();
        V(Q, 15, new o93(Q, xu6Var, (byte) 9));
    }

    @Override // ri8
    public final void D(dze dzeVar, int i) {
        m64 m64Var = this.h;
        m64Var.getClass();
        sq sqVar = this.d;
        sqVar.d = sq.h(m64Var, (xp5) sqVar.b, (c17) sqVar.e, (aze) sqVar.a);
        sqVar.v(m64Var.y0());
        cl Q = Q();
        V(Q, 0, new o93(Q, i));
    }

    @Override // ri8
    public final void E(v54 v54Var) {
        c17 c17Var;
        cl Q = (!(v54Var instanceof v54) || (c17Var = v54Var.r) == null) ? Q() : R(c17Var);
        V(Q, 10, new l93(Q, v54Var, (byte) 0));
    }

    @Override // ri8
    public final void F(v54 v54Var) {
        c17 c17Var;
        cl Q = (!(v54Var instanceof v54) || (c17Var = v54Var.r) == null) ? Q() : R(c17Var);
        V(Q, 10, new ql2(Q, v54Var, (byte) 16));
    }

    @Override // ri8
    public final void G(da9 da9Var) {
        cl Q = Q();
        V(Q, 27, new l93(Q, da9Var, (byte) 4));
    }

    @Override // ds3
    public final void H(int i, c17 c17Var, hjh hjhVar) {
        cl T = T(i, c17Var);
        V(T, 1023, new o93(T, hjhVar, (byte) 7));
    }

    @Override // ri8
    public final void I(int i, boolean z) {
        cl Q = Q();
        V(Q, -1, new an2(Q, z, i));
    }

    @Override // ds3
    public final void J(int i, c17 c17Var) {
        cl T = T(i, c17Var);
        V(T, 1027, new o93(T, (byte) 0));
    }

    @Override // ri8
    public final void K(di8 di8Var) {
        cl Q = Q();
        V(Q, 12, new an2(Q, di8Var, (byte) 21));
    }

    @Override // ri8
    public final void L(pi8 pi8Var) {
        cl Q = Q();
        V(Q, 13, new o93(Q, pi8Var, (byte) 12));
    }

    @Override // ri8
    public final void M(tg7 tg7Var) {
        cl Q = Q();
        V(Q, 28, new an2(Q, tg7Var, (byte) 25));
    }

    @Override // ri8
    public final void N(int i, int i2) {
        cl U = U();
        V(U, 24, new l93(U, i, i2));
    }

    @Override // g17
    public final void O(int i, c17 c17Var, sb6 sb6Var, tu6 tu6Var, int i2) {
        cl T = T(i, c17Var);
        V(T, 1000, new l93(T, sb6Var, tu6Var, i2));
    }

    @Override // ri8
    public final void P(boolean z) {
        cl Q = Q();
        V(Q, 7, new an2(Q, z));
    }

    public final cl Q() {
        return R((c17) this.d.d);
    }

    public final cl R(c17 c17Var) {
        this.h.getClass();
        dze dzeVar = c17Var == null ? null : (dze) ((ia9) this.d.c).get(c17Var);
        if (c17Var != null && dzeVar != null) {
            return S(dzeVar, dzeVar.g(c17Var.a, this.b).c, c17Var);
        }
        int l0 = this.h.l0();
        dze y0 = this.h.y0();
        if (l0 >= y0.o()) {
            y0 = dze.a;
        }
        return S(y0, l0, null);
    }

    public final cl S(dze dzeVar, int i, c17 c17Var) {
        c17 c17Var2 = dzeVar.p() ? null : c17Var;
        this.a.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = dzeVar.equals(this.h.y0()) && i == this.h.l0();
        long j = 0;
        if (c17Var2 == null || !c17Var2.c()) {
            if (z) {
                j = this.h.Y();
            } else if (!dzeVar.p()) {
                j = ojf.n0(dzeVar.m(i, this.c, 0L).k);
            }
        } else if (z && this.h.k0() == c17Var2.b && this.h.L() == c17Var2.c) {
            j = this.h.l();
        }
        return new cl(elapsedRealtime, dzeVar, i, c17Var2, j, this.h.y0(), this.h.l0(), (c17) this.d.d, this.h.l(), this.h.o());
    }

    public final cl T(int i, c17 c17Var) {
        this.h.getClass();
        if (c17Var != null) {
            return ((dze) ((ia9) this.d.c).get(c17Var)) != null ? R(c17Var) : S(dze.a, i, c17Var);
        }
        dze y0 = this.h.y0();
        if (i >= y0.o()) {
            y0 = dze.a;
        }
        return S(y0, i, null);
    }

    public final cl U() {
        return R((c17) this.d.f);
    }

    public final void V(cl clVar, int i, j96 j96Var) {
        this.e.put(i, clVar);
        this.f.e(i, j96Var);
    }

    public final void W(m64 m64Var, Looper looper) {
        d7i.q(this.h == null || ((xp5) this.d.b).isEmpty());
        this.h = m64Var;
        peb pebVar = this.a;
        this.n = pebVar.a(looper, null);
        m96 m96Var = this.f;
        i72 i72Var = new i72((Object) this, (Object) m64Var, (byte) 19);
        d7i.q(pebVar != null);
        this.f = new m96(m96Var.e, looper, looper.getThread(), pebVar, i72Var, m96Var.j);
    }

    @Override // ds3
    public final void a(int i, c17 c17Var, Exception exc) {
        cl T = T(i, c17Var);
        V(T, 1024, new l93(T, exc, (byte) 21));
    }

    @Override // g17
    public final void b(int i, c17 c17Var, tu6 tu6Var) {
        cl T = T(i, c17Var);
        V(T, 1004, new i72((Object) T, (Object) tu6Var, (byte) 20));
    }

    @Override // g17
    public final void c(int i, c17 c17Var, tu6 tu6Var) {
        cl T = T(i, c17Var);
        V(T, 1005, new l93(T, tu6Var, (byte) 29));
    }

    @Override // ri8
    public final void d(int i) {
        cl U = U();
        V(U, 21, new l93(U, i, (byte) 25));
    }

    @Override // ds3
    public final void e(int i, c17 c17Var, int i2) {
        cl T = T(i, c17Var);
        V(T, 1022, new l93(T, i2, (byte) 20));
    }

    @Override // g17
    public final void f(int i, c17 c17Var, sb6 sb6Var, tu6 tu6Var) {
        cl T = T(i, c17Var);
        V(T, 1002, new l93(T, (Object) sb6Var, (Object) tu6Var, (byte) 18));
    }

    @Override // ri8
    public final void g(int i) {
        cl Q = Q();
        V(Q, 8, new l93(Q, i, (byte) 7));
    }

    @Override // ri8
    public final void h(bpf bpfVar) {
        cl U = U();
        V(U, 25, new n93(U, bpfVar));
    }

    @Override // ri8
    public final void i(int i) {
        cl Q = Q();
        V(Q, 6, new an2(Q, i));
    }

    @Override // ri8
    public final void j(boolean z) {
        cl U = U();
        V(U, 23, new o93(U, z, (byte) 3));
    }

    @Override // ri8
    public final void n(h10 h10Var) {
        cl U = U();
        V(U, 20, new an2(U, h10Var, (byte) 24));
    }

    @Override // ri8
    public final void o(u8f u8fVar) {
        cl Q = Q();
        V(Q, 19, new o93(Q, u8fVar, (byte) 2));
    }

    @Override // ri8
    public final void p(boolean z) {
        cl Q = Q();
        V(Q, 3, new l93(Q, z));
    }

    @Override // ri8
    public final void q(int i, boolean z) {
        cl Q = Q();
        V(Q, 5, new l93(Q, z, i));
    }

    @Override // ri8
    public final void r(float f) {
        cl U = U();
        V(U, 22, new o93(U, f));
    }

    @Override // ri8
    public final void s(int i, pu6 pu6Var) {
        cl Q = Q();
        V(Q, 1, new o93(Q, pu6Var, i));
    }

    @Override // ri8
    public final void t(int i) {
        cl Q = Q();
        V(Q, 4, new l93(Q, i, (byte) 6));
    }

    @Override // g17
    public final void u(int i, c17 c17Var, sb6 sb6Var, tu6 tu6Var) {
        cl T = T(i, c17Var);
        V(T, 1001, new l93(T, (Object) sb6Var, (Object) tu6Var, (byte) 22));
    }

    @Override // ri8
    public final void v(boolean z) {
        cl Q = Q();
        V(Q, 9, new o93(Q, z, (byte) 10));
    }

    @Override // g17
    public final void w(int i, c17 c17Var, sb6 sb6Var, tu6 tu6Var, IOException iOException, boolean z) {
        cl T = T(i, c17Var);
        V(T, 1003, new ql2(T, sb6Var, tu6Var, iOException, z));
    }

    @Override // ri8
    public final void x(t33 t33Var) {
        cl Q = Q();
        V(Q, 27, new l93(Q, t33Var, (byte) 8));
    }

    @Override // ds3
    public final void y(int i, c17 c17Var) {
        cl T = T(i, c17Var);
        V(T, 1025, new o93(T, (byte) 8));
    }

    @Override // ri8
    public final void z(w8f w8fVar) {
        cl Q = Q();
        V(Q, 2, new l93(Q, w8fVar, (byte) 1));
    }

    @Override // ri8
    public final void onRenderedFirstFrame() {
    }

    @Override // ri8
    public final void k(qi8 qi8Var) {
    }

    @Override // ri8
    public final void l(boolean z) {
    }

    @Override // ri8
    public final void m(int i) {
    }
}
