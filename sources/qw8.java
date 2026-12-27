// default package

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import android.util.Pair;
import android.view.Surface;
import j$.util.Objects;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class qw8 implements qme {
    public final int a;
    public t06 b;
    public cx4 c;
    public boolean d;
    public long e;
    public long f;
    public int g;
    public nme h;
    public Executor i;
    public boolean j;
    public final /* synthetic */ tw8 k;

    public qw8(tw8 tw8Var, Context context) {
        this.k = tw8Var;
        this.a = ghe.Q(context) ? 1 : 5;
        vv4 vv4Var = t06.b;
        this.b = tq9.e;
        this.f = -9223372036854775807L;
        this.h = nme.F;
        this.i = tw8.B;
    }

    @Override // qme
    public final Surface a() {
        i4h.q(this.j);
        tke tkeVar = this.k.p;
        tkeVar.getClass();
        return tkeVar.j(0);
    }

    @Override // qme
    public final void b() {
        long j = this.f;
        tw8 tw8Var = this.k;
        tw8Var.x = j;
        if (tw8Var.w >= j) {
            tw8Var.e.b();
            tw8Var.y = true;
        }
    }

    @Override // qme
    public final boolean c() {
        if (!this.j) {
            return false;
        }
        tw8 tw8Var = this.k;
        return tw8Var.u == 0 && tw8Var.y && tw8Var.e.c();
    }

    @Override // qme
    public final void d() {
        if (this.j) {
            tw8 tw8Var = this.k;
            long j = tw8Var.w;
            tw8Var.b(false);
            tke tkeVar = tw8Var.p;
            tkeVar.getClass();
            tkeVar.d();
            tw8Var.w = j;
        }
    }

    @Override // qme
    public final void e(float f) {
        tw8 tw8Var = this.k;
        tw8Var.j.c(f);
        tw8Var.e.e(f);
    }

    @Override // qme
    public final void f(Surface surface, w5b w5bVar) {
        tw8 tw8Var = this.k;
        Pair pair = tw8Var.t;
        if (pair != null && ((Surface) pair.first).equals(surface) && ((w5b) tw8Var.t.second).equals(w5bVar)) {
            return;
        }
        tw8Var.t = Pair.create(surface, w5bVar);
        tw8Var.d(surface, w5bVar.a, w5bVar.b);
    }

    @Override // qme
    public final boolean g(long j, ome omeVar) {
        int i;
        i4h.q(this.j);
        long j2 = j + this.e;
        tw8 tw8Var = this.k;
        lke lkeVar = tw8Var.j;
        long j3 = lkeVar.a == -9223372036854775807L ? -9223372036854775807L : (long) (((j2 - r2) * lkeVar.c) + lkeVar.b);
        if (j3 != -9223372036854775807L) {
            long j4 = tw8Var.i;
            if (j4 != -9223372036854775807L && j3 < j4 && (i = this.g) < 2) {
                this.g = i + 1;
                ((r07) omeVar).b();
                return true;
            }
        }
        int i2 = tw8Var.z;
        if (i2 != -1 && i2 == tw8Var.A) {
            tke tkeVar = tw8Var.p;
            tkeVar.getClass();
            if (tkeVar.g(0) < this.a) {
                tke tkeVar2 = tw8Var.p;
                tkeVar2.getClass();
                if (tkeVar2.f(0)) {
                    this.f = j2;
                    ((r07) omeVar).a(j2 * 1000);
                    this.g = 0;
                    return true;
                }
            }
        }
        return false;
    }

    @Override // qme
    public final void h() {
        tw8 tw8Var = this.k;
        if (tw8Var.d) {
            tw8Var.e.h();
        }
    }

    @Override // qme
    public final void i() {
        tw8 tw8Var = this.k;
        if (tw8Var.d) {
            tw8Var.e.i();
        }
    }

    @Override // qme
    public final void j(bl3 bl3Var) {
        this.h = bl3Var;
        this.i = cv3.a;
    }

    @Override // qme
    public final void k(long j) {
        this.e = j;
    }

    @Override // qme
    public final void l(int i) {
        this.k.e.l(i);
    }

    @Override // qme
    public final void m() {
        w5b w5bVar = w5b.c;
        int i = w5bVar.a;
        int i2 = w5bVar.b;
        tw8 tw8Var = this.k;
        tw8Var.d(null, i, i2);
        tw8Var.t = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00b9  */
    @Override // qme
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean n(cx4 cx4Var) {
        Pair pair;
        i4h.q(!this.j);
        tw8 tw8Var = this.k;
        vj3 vj3Var = tw8Var.e;
        i4h.q(tw8Var.v == 0);
        lq2 lq2Var = cx4Var.L;
        if (lq2Var == null || !lq2Var.f()) {
            lq2Var = lq2.h;
        }
        int i = lq2Var.c;
        try {
            try {
                if (i == 7) {
                    try {
                        if (Build.VERSION.SDK_INT < 34 && ylf.s()) {
                            kq2 a = lq2Var.a();
                            a.c = 6;
                            lq2Var = a.a();
                            lq2 lq2Var2 = lq2Var;
                            y0c y0cVar = tw8Var.g;
                            Looper myLooper = Looper.myLooper();
                            myLooper.getClass();
                            a1c a2 = y0cVar.a(myLooper, null);
                            tw8Var.o = a2;
                            tke a3 = tw8Var.b.a(tw8Var.a, lq2Var2, tw8Var, new rd4(a2, (byte) 0), 0L, false);
                            tw8Var.p = a3;
                            a3.h(tw8Var.n);
                            tw8Var.p.m(tw8Var.m);
                            tw8Var.p.e();
                            pair = tw8Var.t;
                            if (pair != null) {
                                Surface surface = (Surface) pair.first;
                                w5b w5bVar = (w5b) pair.second;
                                tw8Var.d(surface, w5bVar.a, w5bVar.b);
                            }
                            vj3Var.getClass();
                            kc5 kc5Var = new kc5(tw8Var, (byte) 19);
                            a1c a1cVar = tw8Var.o;
                            Objects.requireNonNull(a1cVar);
                            rd4 rd4Var = new rd4(a1cVar, (byte) 1);
                            vj3Var.i = kc5Var;
                            vj3Var.j = rd4Var;
                            tw8Var.v = (byte) 1;
                            tke tkeVar = tw8Var.p;
                            tkeVar.getClass();
                            tkeVar.i(0);
                            tw8Var.A++;
                            this.j = true;
                            return true;
                        }
                    } catch (q95 e) {
                        throw new pme(e, cx4Var);
                    }
                }
                tke tkeVar2 = tw8Var.p;
                tkeVar2.getClass();
                tkeVar2.i(0);
                tw8Var.A++;
                this.j = true;
                return true;
            } catch (ake e2) {
                throw new pme(e2, cx4Var);
            }
            tke a32 = tw8Var.b.a(tw8Var.a, lq2Var2, tw8Var, new rd4(a2, (byte) 0), 0L, false);
            tw8Var.p = a32;
            a32.h(tw8Var.n);
            tw8Var.p.m(tw8Var.m);
            tw8Var.p.e();
            pair = tw8Var.t;
            if (pair != null) {
            }
            vj3Var.getClass();
            kc5 kc5Var2 = new kc5(tw8Var, (byte) 19);
            a1c a1cVar2 = tw8Var.o;
            Objects.requireNonNull(a1cVar2);
            rd4 rd4Var2 = new rd4(a1cVar2, (byte) 1);
            vj3Var.i = kc5Var2;
            vj3Var.j = rd4Var2;
            tw8Var.v = (byte) 1;
        } catch (ake e3) {
            throw new pme(e3, cx4Var);
        }
        if (!(i == 6 ? ylf.s() : i == 7 ? ylf.t("EGL_EXT_gl_colorspace_bt2020_hlg") : true) && Build.VERSION.SDK_INT >= 29) {
            Locale locale = Locale.US;
            rmf.g("PlaybackVidGraphWrapper", "Color transfer " + i + " is not supported. Falling back to OpenGl tone mapping.");
            lq2Var = lq2.h;
        } else if (i == 2 || i == 10) {
            lq2Var = lq2.h;
        }
        lq2 lq2Var22 = lq2Var;
        y0c y0cVar2 = tw8Var.g;
        Looper myLooper2 = Looper.myLooper();
        myLooper2.getClass();
        a1c a22 = y0cVar2.a(myLooper2, null);
        tw8Var.o = a22;
    }

    @Override // qme
    public final void o(boolean z) {
        boolean z2 = this.j;
        tw8 tw8Var = this.k;
        if (z2) {
            tke tkeVar = tw8Var.p;
            tkeVar.getClass();
            tkeVar.flush();
        }
        this.f = -9223372036854775807L;
        tw8Var.b(z);
    }

    @Override // qme
    public final void p(List list) {
        if (this.b.equals(list)) {
            return;
        }
        this.b = t06.q(list);
        cx4 cx4Var = this.c;
        if (cx4Var != null) {
            x(cx4Var);
        }
    }

    @Override // qme
    public final void q(long j, long j2) {
        this.k.e.q(j + this.e, j2);
    }

    @Override // qme
    public final void r(boolean z) {
        tw8 tw8Var = this.k;
        if (tw8Var.d) {
            tw8Var.e.r(z);
        }
    }

    @Override // qme
    public final void release() {
        tw8 tw8Var = this.k;
        if (tw8Var.v == 2) {
            return;
        }
        a1c a1cVar = tw8Var.o;
        if (a1cVar != null) {
            a1cVar.h();
        }
        tke tkeVar = tw8Var.p;
        if (tkeVar != null) {
            tkeVar.release();
        }
        tw8Var.t = null;
        tw8Var.v = (byte) 2;
    }

    @Override // qme
    public final boolean s(boolean z) {
        boolean z2 = false;
        boolean z3 = z && this.j;
        tw8 tw8Var = this.k;
        vj3 vj3Var = tw8Var.e;
        if (z3 && tw8Var.u == 0) {
            z2 = true;
        }
        return vj3Var.a.b(z2);
    }

    @Override // qme
    public final void t(zje zjeVar) {
        tw8 tw8Var = this.k;
        tw8Var.q = zjeVar;
        tw8Var.e.k = zjeVar;
    }

    @Override // qme
    public final boolean u() {
        return this.j;
    }

    @Override // qme
    public final void v(int i, long j, cx4 cx4Var, List list) {
        i4h.q(this.j);
        this.b = t06.q(list);
        this.d = true;
        this.c = cx4Var;
        tw8 tw8Var = this.k;
        tw8Var.x = -9223372036854775807L;
        tw8Var.y = false;
        x(cx4Var);
        long j2 = this.f;
        boolean z = j2 == -9223372036854775807L;
        if (tw8Var.d || z) {
            long j3 = z ? -4611686018427387904L : 1 + j2;
            tw8Var.k.b(j3, new sw8(this.e + j, i, j3));
        }
    }

    @Override // qme
    public final void w() {
        tw8 tw8Var = this.k;
        vj3 vj3Var = tw8Var.e;
        if (tw8Var.k.u() == 0) {
            vj3Var.w();
            return;
        }
        hs hsVar = new hs();
        boolean z = true;
        while (tw8Var.k.u() > 0) {
            sw8 sw8Var = (sw8) tw8Var.k.m();
            sw8Var.getClass();
            if (z) {
                int i = sw8Var.b;
                if (i == 0 || i == 1) {
                    sw8Var = new sw8(sw8Var.a, 0, sw8Var.c);
                } else {
                    vj3Var.w();
                }
                z = false;
            }
            hsVar.b(sw8Var.c, sw8Var);
        }
        tw8Var.k = hsVar;
    }

    public final void x(cx4 cx4Var) {
        bx4 a = cx4Var.a();
        lq2 lq2Var = cx4Var.L;
        if (lq2Var == null || !lq2Var.f()) {
            lq2Var = lq2.h;
        }
        a.K = lq2Var;
        cx4 cx4Var2 = new cx4(a);
        int i = !this.d ? 2 : 1;
        tke tkeVar = this.k.p;
        tkeVar.getClass();
        tkeVar.l(0, i, cx4Var2, this.b, 0L);
    }
}
