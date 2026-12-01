// default package

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import android.os.Trace;
import android.util.Pair;
import android.view.Surface;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class hk8 implements jlc {
    public pr5 a;
    public kq4 b;
    public long c;
    public int d;
    public Executor e;
    public final /* synthetic */ lk8 f;

    public hk8(lk8 lk8Var, Context context) {
        this.f = lk8Var;
        jhc.O(context);
        nr5 nr5Var = pr5.b;
        this.a = ce9.e;
        this.e = lk8.q;
    }

    @Override // jlc
    public final boolean a() {
        return false;
    }

    @Override // jlc
    public final void b(tq3 tq3Var) {
        this.e = tp3.a;
    }

    @Override // jlc
    public final Surface c() {
        x1f.p(false);
        throw null;
    }

    @Override // jlc
    public final void d(Surface surface, qra qraVar) {
        lk8 lk8Var = this.f;
        Pair pair = lk8Var.l;
        if (pair != null && ((Surface) pair.first).equals(surface) && ((qra) lk8Var.l.second).equals(qraVar)) {
            return;
        }
        lk8Var.l = Pair.create(surface, qraVar);
        int i = qraVar.a;
    }

    @Override // jlc
    public final void e(float f) {
        lk8 lk8Var = this.f;
        lk8Var.i.c(f);
        lk8Var.e.e(f);
    }

    @Override // jlc
    public final void f() {
        lk8 lk8Var = this.f;
        if (lk8Var.d) {
            lk8Var.e.f();
        }
    }

    @Override // jlc
    public final void g() {
        lk8 lk8Var = this.f;
        if (lk8Var.d) {
            lk8Var.e.g();
        }
    }

    @Override // jlc
    public final void h(kq4 kq4Var, long j, int i, List list) {
        x1f.p(false);
        this.a = pr5.q(list);
        this.b = kq4Var;
        jq4 a = kq4Var.a();
        en2 en2Var = kq4Var.L;
        if (en2Var == null || !en2Var.d()) {
            en2Var = en2.h;
        }
        a.K = en2Var;
        new kq4(a);
        throw null;
    }

    @Override // jlc
    public final void i(long j) {
        this.c = j;
    }

    @Override // jlc
    public final void j() {
        lk8 lk8Var = this.f;
        if (lk8Var.o >= -9223372036854775807L) {
            lk8Var.e.j();
        }
    }

    @Override // jlc
    public final void k(int i) {
        this.f.e.k(i);
    }

    @Override // jlc
    public final void l() {
        int i = qra.c.a;
        this.f.l = null;
    }

    @Override // jlc
    public final boolean m(long j, eq6 eq6Var) {
        int i;
        x1f.p(false);
        long j2 = j + this.c;
        lk8 lk8Var = this.f;
        zjc zjcVar = lk8Var.i;
        long j3 = zjcVar.a == -9223372036854775807L ? -9223372036854775807L : (long) (((j2 - r3) * zjcVar.c) + zjcVar.b);
        if (j3 != -9223372036854775807L) {
            long j4 = lk8Var.h;
            if (j4 != -9223372036854775807L && j3 < j4 && (i = this.d) < 2) {
                this.d = i + 1;
                hq6 hq6Var = eq6Var.c;
                pp6 pp6Var = eq6Var.a;
                int i2 = eq6Var.b;
                Trace.beginSection("dropVideoBuffer");
                pp6Var.c(i2);
                Trace.endSection();
                hq6Var.Y0(0, 1);
                return true;
            }
        }
        int i3 = lk8Var.p;
        if (i3 == -1 || i3 != 0) {
            return false;
        }
        throw null;
    }

    @Override // jlc
    public final boolean n(kq4 kq4Var) {
        lk8 lk8Var = this.f;
        boolean z = true;
        x1f.p(lk8Var.n == 0);
        en2 en2Var = kq4Var.L;
        if (en2Var == null || !en2Var.d()) {
            en2Var = en2.h;
        }
        int i = en2Var.c;
        if (i == 7) {
            try {
                int i2 = Build.VERSION.SDK_INT;
                if (i2 < 34) {
                    if (i2 >= 33 && kte.b("EGL_EXT_gl_colorspace_bt2020_pq")) {
                        xlb xlbVar = lk8Var.f;
                        Looper myLooper = Looper.myLooper();
                        myLooper.getClass();
                        lk8Var.k = xlbVar.a(myLooper, null);
                        lk8Var.b.a();
                        throw null;
                    }
                }
            } catch (v05 e) {
                throw new ilc(e, kq4Var);
            }
        }
        if (i == 6) {
            if (Build.VERSION.SDK_INT < 33 || !kte.b("EGL_EXT_gl_colorspace_bt2020_pq")) {
                z = false;
            }
        } else if (i == 7) {
            z = kte.b("EGL_EXT_gl_colorspace_bt2020_hlg");
        }
        if (!z && Build.VERSION.SDK_INT >= 29) {
            Locale locale = Locale.US;
            ald.f("PlaybackVidGraphWrapper", "Color transfer " + i + " is not supported. Falling back to OpenGl tone mapping.");
            en2 en2Var2 = en2.h;
        } else if (i == 2 || i == 10) {
            en2 en2Var3 = en2.h;
        }
        xlb xlbVar2 = lk8Var.f;
        Looper myLooper2 = Looper.myLooper();
        myLooper2.getClass();
        lk8Var.k = xlbVar2.a(myLooper2, null);
        lk8Var.b.a();
        throw null;
    }

    @Override // jlc
    public final void o(boolean z) {
        hq hqVar;
        lk8 lk8Var = this.f;
        we3 we3Var = lk8Var.e;
        if (lk8Var.n == 1) {
            lk8Var.m++;
            we3Var.o(z);
            while (true) {
                int s = lk8Var.j.s();
                hqVar = lk8Var.j;
                if (s <= 1) {
                    break;
                } else {
                    hqVar.l();
                }
            }
            if (hqVar.s() == 1) {
                ((kk8) lk8Var.j.l()).getClass();
                throw null;
            }
            lk8Var.o = -9223372036854775807L;
            zlb zlbVar = lk8Var.k;
            zlbVar.getClass();
            zlbVar.e(new a78(lk8Var, (byte) 29));
        }
    }

    @Override // jlc
    public final void p(List list) {
        if (this.a.equals(list)) {
            return;
        }
        this.a = pr5.q(list);
        kq4 kq4Var = this.b;
        if (kq4Var == null) {
            return;
        }
        jq4 a = kq4Var.a();
        en2 en2Var = kq4Var.L;
        if (en2Var == null || !en2Var.d()) {
            en2Var = en2.h;
        }
        a.K = en2Var;
        new kq4(a);
        throw null;
    }

    @Override // jlc
    public final void q(long j, long j2) {
        this.f.e.q(j + this.c, j2);
    }

    @Override // jlc
    public final void r(boolean z) {
        lk8 lk8Var = this.f;
        if (lk8Var.d) {
            lk8Var.e.r(z);
        }
    }

    @Override // jlc
    public final void release() {
        lk8 lk8Var = this.f;
        if (lk8Var.n == 2) {
            return;
        }
        zlb zlbVar = lk8Var.k;
        if (zlbVar != null) {
            zlbVar.f();
        }
        lk8Var.l = null;
        lk8Var.n = (byte) 2;
    }

    @Override // jlc
    public final boolean s(boolean z) {
        return this.f.e.a.b(false);
    }

    @Override // jlc
    public final void t(wjc wjcVar) {
        this.f.e.k = wjcVar;
    }

    @Override // jlc
    public final boolean v() {
        return false;
    }

    @Override // jlc
    public final void w() {
        lk8 lk8Var = this.f;
        if (lk8Var.j.s() == 0) {
            lk8Var.e.w();
            return;
        }
        hq hqVar = new hq();
        if (lk8Var.j.s() <= 0) {
            lk8Var.j = hqVar;
        } else {
            ((kk8) lk8Var.j.l()).getClass();
            throw null;
        }
    }

    @Override // jlc
    public final void u() {
    }
}
