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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class jk8 implements mlc {
    public or5 a;
    public jq4 b;
    public long c;
    public int d;
    public Executor e;
    public final /* synthetic */ nk8 f;

    public jk8(nk8 nk8Var, Context context) {
        this.f = nk8Var;
        mhc.O(context);
        mr5 mr5Var = or5.b;
        this.a = de9.e;
        this.e = nk8.q;
    }

    @Override // mlc
    public final boolean a() {
        return false;
    }

    @Override // mlc
    public final void b(sq3 sq3Var) {
        this.e = sp3.a;
    }

    @Override // mlc
    public final Surface c() {
        y1f.p(false);
        throw null;
    }

    @Override // mlc
    public final void d(Surface surface, rra rraVar) {
        nk8 nk8Var = this.f;
        Pair pair = nk8Var.l;
        if (pair != null && ((Surface) pair.first).equals(surface) && ((rra) nk8Var.l.second).equals(rraVar)) {
            return;
        }
        nk8Var.l = Pair.create(surface, rraVar);
        int i = rraVar.a;
    }

    @Override // mlc
    public final void e(float f) {
        nk8 nk8Var = this.f;
        nk8Var.i.c(f);
        nk8Var.e.e(f);
    }

    @Override // mlc
    public final void f() {
        nk8 nk8Var = this.f;
        if (nk8Var.d) {
            nk8Var.e.f();
        }
    }

    @Override // mlc
    public final void g() {
        nk8 nk8Var = this.f;
        if (nk8Var.d) {
            nk8Var.e.g();
        }
    }

    @Override // mlc
    public final void h(jq4 jq4Var, long j, int i, List list) {
        y1f.p(false);
        this.a = or5.q(list);
        this.b = jq4Var;
        iq4 a = jq4Var.a();
        en2 en2Var = jq4Var.L;
        if (en2Var == null || !en2Var.d()) {
            en2Var = en2.h;
        }
        a.K = en2Var;
        new jq4(a);
        throw null;
    }

    @Override // mlc
    public final void i(long j) {
        this.c = j;
    }

    @Override // mlc
    public final void j() {
        nk8 nk8Var = this.f;
        if (nk8Var.o >= -9223372036854775807L) {
            nk8Var.e.j();
        }
    }

    @Override // mlc
    public final void k(int i) {
        this.f.e.k(i);
    }

    @Override // mlc
    public final void l() {
        int i = rra.c.a;
        this.f.l = null;
    }

    @Override // mlc
    public final boolean m(long j, dq6 dq6Var) {
        int i;
        y1f.p(false);
        long j2 = j + this.c;
        nk8 nk8Var = this.f;
        ckc ckcVar = nk8Var.i;
        long j3 = ckcVar.a == -9223372036854775807L ? -9223372036854775807L : (long) (((j2 - r3) * ckcVar.c) + ckcVar.b);
        if (j3 != -9223372036854775807L) {
            long j4 = nk8Var.h;
            if (j4 != -9223372036854775807L && j3 < j4 && (i = this.d) < 2) {
                this.d = i + 1;
                gq6 gq6Var = dq6Var.c;
                op6 op6Var = dq6Var.a;
                int i2 = dq6Var.b;
                Trace.beginSection("dropVideoBuffer");
                op6Var.c(i2);
                Trace.endSection();
                gq6Var.Y0(0, 1);
                return true;
            }
        }
        int i3 = nk8Var.p;
        if (i3 == -1 || i3 != 0) {
            return false;
        }
        throw null;
    }

    @Override // mlc
    public final boolean n(jq4 jq4Var) {
        nk8 nk8Var = this.f;
        boolean z = true;
        y1f.p(nk8Var.n == 0);
        en2 en2Var = jq4Var.L;
        if (en2Var == null || !en2Var.d()) {
            en2Var = en2.h;
        }
        int i = en2Var.c;
        if (i == 7) {
            try {
                int i2 = Build.VERSION.SDK_INT;
                if (i2 < 34) {
                    if (i2 >= 33 && lte.b("EGL_EXT_gl_colorspace_bt2020_pq")) {
                        ylb ylbVar = nk8Var.f;
                        Looper myLooper = Looper.myLooper();
                        myLooper.getClass();
                        nk8Var.k = ylbVar.a(myLooper, null);
                        nk8Var.b.a();
                        throw null;
                    }
                }
            } catch (u05 e) {
                throw new llc(e, jq4Var);
            }
        }
        if (i == 6) {
            if (Build.VERSION.SDK_INT < 33 || !lte.b("EGL_EXT_gl_colorspace_bt2020_pq")) {
                z = false;
            }
        } else if (i == 7) {
            z = lte.b("EGL_EXT_gl_colorspace_bt2020_hlg");
        }
        if (!z && Build.VERSION.SDK_INT >= 29) {
            Locale locale = Locale.US;
            bld.f("PlaybackVidGraphWrapper", "Color transfer " + i + " is not supported. Falling back to OpenGl tone mapping.");
            en2 en2Var2 = en2.h;
        } else if (i == 2 || i == 10) {
            en2 en2Var3 = en2.h;
        }
        ylb ylbVar2 = nk8Var.f;
        Looper myLooper2 = Looper.myLooper();
        myLooper2.getClass();
        nk8Var.k = ylbVar2.a(myLooper2, null);
        nk8Var.b.a();
        throw null;
    }

    @Override // mlc
    public final void o(boolean z) {
        hq hqVar;
        nk8 nk8Var = this.f;
        we3 we3Var = nk8Var.e;
        if (nk8Var.n == 1) {
            nk8Var.m++;
            we3Var.o(z);
            while (true) {
                int s = nk8Var.j.s();
                hqVar = nk8Var.j;
                if (s <= 1) {
                    break;
                } else {
                    hqVar.l();
                }
            }
            if (hqVar.s() == 1) {
                ((mk8) nk8Var.j.l()).getClass();
                throw null;
            }
            nk8Var.o = -9223372036854775807L;
            amb ambVar = nk8Var.k;
            ambVar.getClass();
            ambVar.e(new bj8(nk8Var, (byte) 2));
        }
    }

    @Override // mlc
    public final void p(List list) {
        if (this.a.equals(list)) {
            return;
        }
        this.a = or5.q(list);
        jq4 jq4Var = this.b;
        if (jq4Var == null) {
            return;
        }
        iq4 a = jq4Var.a();
        en2 en2Var = jq4Var.L;
        if (en2Var == null || !en2Var.d()) {
            en2Var = en2.h;
        }
        a.K = en2Var;
        new jq4(a);
        throw null;
    }

    @Override // mlc
    public final void q(long j, long j2) {
        this.f.e.q(j + this.c, j2);
    }

    @Override // mlc
    public final void r(boolean z) {
        nk8 nk8Var = this.f;
        if (nk8Var.d) {
            nk8Var.e.r(z);
        }
    }

    @Override // mlc
    public final void release() {
        nk8 nk8Var = this.f;
        if (nk8Var.n == 2) {
            return;
        }
        amb ambVar = nk8Var.k;
        if (ambVar != null) {
            ambVar.f();
        }
        nk8Var.l = null;
        nk8Var.n = (byte) 2;
    }

    @Override // mlc
    public final boolean s(boolean z) {
        return this.f.e.a.b(false);
    }

    @Override // mlc
    public final void t(zjc zjcVar) {
        this.f.e.k = zjcVar;
    }

    @Override // mlc
    public final boolean v() {
        return false;
    }

    @Override // mlc
    public final void w() {
        nk8 nk8Var = this.f;
        if (nk8Var.j.s() == 0) {
            nk8Var.e.w();
            return;
        }
        hq hqVar = new hq();
        if (nk8Var.j.s() <= 0) {
            nk8Var.j = hqVar;
        } else {
            ((mk8) nk8Var.j.l()).getClass();
            throw null;
        }
    }

    @Override // mlc
    public final void u() {
    }
}
