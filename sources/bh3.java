// default package

import android.view.Surface;
import java.util.ArrayDeque;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class bh3 implements zgf {
    public final ref a;
    public final sef b;
    public final xef c;
    public final ArrayDeque d;
    public final so4 e;
    public Surface f;
    public et4 g;
    public long h;
    public wgf i;
    public Executor j;
    public gef k;

    public bh3(ref refVar, sef sefVar, irb irbVar) {
        this.a = refVar;
        this.b = sefVar;
        refVar.k = irbVar;
        so4 so4Var = new so4(new ao2(refVar, (byte) 22));
        this.e = so4Var;
        this.c = new xef(new gj2(this), refVar, sefVar, so4Var);
        this.d = new ArrayDeque();
        this.g = new et4(new dt4());
        this.h = -9223372036854775807L;
        this.i = wgf.F;
        this.j = new lc((byte) 2);
        this.k = new yg3();
    }

    @Override // zgf
    public final Surface a() {
        Surface surface = this.f;
        surface.getClass();
        return surface;
    }

    @Override // zgf
    public final void b() {
        xef xefVar = this.c;
        long j = xefVar.i;
        if (j == -9223372036854775807L) {
            j = Long.MIN_VALUE;
            xefVar.i = Long.MIN_VALUE;
            xefVar.j = Long.MIN_VALUE;
        }
        xefVar.k = j;
    }

    @Override // zgf
    public final boolean c() {
        xef xefVar = this.c;
        long j = xefVar.k;
        return j != -9223372036854775807L && xefVar.j == j;
    }

    @Override // zgf
    public final void d() {
        throw new UnsupportedOperationException();
    }

    @Override // zgf
    public final void e(float f) {
        this.a.g(f);
    }

    @Override // zgf
    public final void f(Surface surface, pwa pwaVar) {
        this.f = surface;
        this.a.f(surface);
    }

    @Override // zgf
    public final boolean g(long j, xgf xgfVar) {
        this.d.add(xgfVar);
        xef xefVar = this.c;
        xefVar.f.b(j);
        xefVar.i = j;
        xefVar.k = -9223372036854775807L;
        this.j.execute(new fd3((Object) this, (byte) 5));
        return true;
    }

    @Override // zgf
    public final void h() {
        this.b.b();
        ref refVar = this.a;
        refVar.d = false;
        refVar.h = -9223372036854775807L;
        wef wefVar = refVar.b;
        wefVar.d = false;
        tef tefVar = wefVar.c;
        if (tefVar != null) {
            tefVar.b();
        }
        wefVar.a();
    }

    @Override // zgf
    public final void i(nk4 nk4Var) {
        this.i = nk4Var;
        this.j = cs3.a;
    }

    @Override // zgf
    public final void j() {
        this.b.b();
        this.a.d();
    }

    @Override // zgf
    public final void k(long j) {
        throw new UnsupportedOperationException();
    }

    @Override // zgf
    public final void l(int i) {
        wef wefVar = this.a.b;
        if (wefVar.i == i) {
            return;
        }
        wefVar.i = i;
        wefVar.c(true);
    }

    @Override // zgf
    public final void m() {
        this.f = null;
        this.a.f(null);
    }

    @Override // zgf
    public final boolean n(et4 et4Var) {
        return true;
    }

    @Override // zgf
    public final void o(boolean z) {
        if (z) {
            ref refVar = this.a;
            refVar.b.b();
            refVar.f = -9223372036854775807L;
            refVar.e = Math.min(refVar.e, 1);
            refVar.h = -9223372036854775807L;
            refVar.m = false;
        }
        this.b.b();
        xef xefVar = this.c;
        ur urVar = xefVar.d;
        ny4 ny4Var = xefVar.f;
        ny4Var.a = 0;
        ny4Var.b = -1;
        ny4Var.c = 0;
        xefVar.i = -9223372036854775807L;
        xefVar.j = -9223372036854775807L;
        xefVar.k = -9223372036854775807L;
        ur urVar2 = xefVar.e;
        if (urVar2.u() > 0) {
            wyh.f(urVar2.u() > 0);
            while (urVar2.u() > 1) {
                urVar2.m();
            }
            Object m = urVar2.m();
            m.getClass();
            xefVar.m = ((Long) m).longValue();
        }
        if (urVar.u() > 0) {
            wyh.f(urVar.u() > 0);
            while (urVar.u() > 1) {
                urVar.m();
            }
            Object m2 = urVar.m();
            m2.getClass();
            urVar.b(0L, (ahf) m2);
        }
        this.d.clear();
    }

    @Override // zgf
    public final void p(List list) {
        throw new UnsupportedOperationException();
    }

    @Override // zgf
    public final void q(long j, long j2) {
        try {
            this.c.a(j, j2);
        } catch (o94 e) {
            throw new ygf(e, this.g);
        }
    }

    @Override // zgf
    public final void r(boolean z) {
        this.a.c(z);
    }

    @Override // zgf
    public final boolean s(boolean z) {
        return this.a.b(z);
    }

    @Override // zgf
    public final void t(gef gefVar) {
        this.k = gefVar;
    }

    @Override // zgf
    public final boolean u() {
        return true;
    }

    @Override // zgf
    public final void v(int i, long j, et4 et4Var, List list) {
        wyh.q(list.isEmpty());
        int i2 = et4Var.A;
        int i3 = et4Var.B;
        et4 et4Var2 = this.g;
        int i4 = et4Var2.A;
        xef xefVar = this.c;
        if (i2 != i4 || i3 != et4Var2.B) {
            ur urVar = xefVar.d;
            long j2 = xefVar.i;
            urVar.b(j2 == -9223372036854775807L ? 0L : j2 + 1, new ahf(i2, i3));
        }
        float f = et4Var.F;
        if (f != this.g.F) {
            so4 so4Var = this.e;
            so4Var.f = f;
            so4Var.a.c();
            so4Var.b.c();
            so4Var.c = false;
            so4Var.d = -9223372036854775807L;
            so4Var.e = 0;
            so4Var.c();
        }
        this.g = et4Var;
        if (j != this.h) {
            if (xefVar.f.c == 0) {
                xefVar.b.e(i);
                xefVar.m = j;
            } else {
                ur urVar2 = xefVar.e;
                long j3 = xefVar.i;
                urVar2.b(j3 == -9223372036854775807L ? -4611686018427387904L : j3 + 1, Long.valueOf(j));
            }
            this.h = j;
        }
    }

    @Override // zgf
    public final void w() {
        ref refVar = this.a;
        if (refVar.e == 0) {
            refVar.e = 1;
        }
    }

    @Override // zgf
    public final void release() {
    }
}
