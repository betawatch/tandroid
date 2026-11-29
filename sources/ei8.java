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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ei8 implements hjc {
    public kq5 a;
    public np4 b;
    public long c;
    public int d;
    public Executor e;
    public final /* synthetic */ ii8 f;

    public ei8(ii8 ii8Var, Context context) {
        this.f = ii8Var;
        ifc.O(context);
        iq5 iq5Var = kq5.b;
        this.a = bc9.e;
        this.e = ii8.q;
    }

    @Override // hjc
    public final boolean a() {
        return false;
    }

    @Override // hjc
    public final Surface b() {
        kze.p(false);
        throw null;
    }

    @Override // hjc
    public final void c(Surface surface, lpa lpaVar) {
        ii8 ii8Var = this.f;
        Pair pair = ii8Var.l;
        if (pair != null && ((Surface) pair.first).equals(surface) && ((lpa) ii8Var.l.second).equals(lpaVar)) {
            return;
        }
        ii8Var.l = Pair.create(surface, lpaVar);
        int i = lpaVar.a;
    }

    @Override // hjc
    public final void d(float f) {
        ii8 ii8Var = this.f;
        ii8Var.i.c(f);
        ii8Var.e.d(f);
    }

    @Override // hjc
    public final void e() {
        ii8 ii8Var = this.f;
        if (ii8Var.d) {
            ii8Var.e.e();
        }
    }

    @Override // hjc
    public final void f() {
        ii8 ii8Var = this.f;
        if (ii8Var.d) {
            ii8Var.e.f();
        }
    }

    @Override // hjc
    public final void g(ci4 ci4Var) {
        this.e = tp3.a;
    }

    @Override // hjc
    public final void h(np4 np4Var, long j, int i, List list) {
        kze.p(false);
        this.a = kq5.q(list);
        this.b = np4Var;
        mp4 a = np4Var.a();
        in2 in2Var = np4Var.L;
        if (in2Var == null || !in2Var.d()) {
            in2Var = in2.h;
        }
        a.K = in2Var;
        new np4(a);
        throw null;
    }

    @Override // hjc
    public final void i(long j) {
        this.c = j;
    }

    @Override // hjc
    public final void j() {
        ii8 ii8Var = this.f;
        if (ii8Var.o >= -9223372036854775807L) {
            ii8Var.e.j();
        }
    }

    @Override // hjc
    public final void k(int i) {
        this.f.e.k(i);
    }

    @Override // hjc
    public final void l() {
        int i = lpa.c.a;
        this.f.l = null;
    }

    @Override // hjc
    public final boolean m(long j, xo6 xo6Var) {
        int i;
        kze.p(false);
        long j2 = j + this.c;
        ii8 ii8Var = this.f;
        xhc xhcVar = ii8Var.i;
        long j3 = xhcVar.a == -9223372036854775807L ? -9223372036854775807L : (long) (((j2 - r3) * xhcVar.c) + xhcVar.b);
        if (j3 != -9223372036854775807L) {
            long j4 = ii8Var.h;
            if (j4 != -9223372036854775807L && j3 < j4 && (i = this.d) < 2) {
                this.d = i + 1;
                ap6 ap6Var = xo6Var.c;
                ho6 ho6Var = xo6Var.a;
                int i2 = xo6Var.b;
                Trace.beginSection("dropVideoBuffer");
                ho6Var.c(i2);
                Trace.endSection();
                ap6Var.Y0(0, 1);
                return true;
            }
        }
        int i3 = ii8Var.p;
        if (i3 == -1 || i3 != 0) {
            return false;
        }
        throw null;
    }

    @Override // hjc
    public final boolean n(np4 np4Var) {
        ii8 ii8Var = this.f;
        boolean z = true;
        kze.p(ii8Var.n == 0);
        in2 in2Var = np4Var.L;
        if (in2Var == null || !in2Var.d()) {
            in2Var = in2.h;
        }
        int i = in2Var.c;
        if (i == 7) {
            try {
                int i2 = Build.VERSION.SDK_INT;
                if (i2 < 34) {
                    if (i2 >= 33 && are.b("EGL_EXT_gl_colorspace_bt2020_pq")) {
                        vjb vjbVar = ii8Var.f;
                        Looper myLooper = Looper.myLooper();
                        myLooper.getClass();
                        ii8Var.k = vjbVar.a(myLooper, null);
                        ii8Var.b.a();
                        throw null;
                    }
                }
            } catch (zz4 e) {
                throw new gjc(e, np4Var);
            }
        }
        if (i == 6) {
            if (Build.VERSION.SDK_INT < 33 || !are.b("EGL_EXT_gl_colorspace_bt2020_pq")) {
                z = false;
            }
        } else if (i == 7) {
            z = are.b("EGL_EXT_gl_colorspace_bt2020_hlg");
        }
        if (!z && Build.VERSION.SDK_INT >= 29) {
            Locale locale = Locale.US;
            rid.f("PlaybackVidGraphWrapper", "Color transfer " + i + " is not supported. Falling back to OpenGl tone mapping.");
            in2 in2Var2 = in2.h;
        } else if (i == 2 || i == 10) {
            in2 in2Var3 = in2.h;
        }
        vjb vjbVar2 = ii8Var.f;
        Looper myLooper2 = Looper.myLooper();
        myLooper2.getClass();
        ii8Var.k = vjbVar2.a(myLooper2, null);
        ii8Var.b.a();
        throw null;
    }

    @Override // hjc
    public final void o(boolean z) {
        ir irVar;
        ii8 ii8Var = this.f;
        ze3 ze3Var = ii8Var.e;
        if (ii8Var.n == 1) {
            ii8Var.m++;
            ze3Var.o(z);
            while (true) {
                int p = ii8Var.j.p();
                irVar = ii8Var.j;
                if (p <= 1) {
                    break;
                } else {
                    irVar.i();
                }
            }
            if (irVar.p() == 1) {
                ((hi8) ii8Var.j.i()).getClass();
                throw null;
            }
            ii8Var.o = -9223372036854775807L;
            xjb xjbVar = ii8Var.k;
            xjbVar.getClass();
            xjbVar.e(new z48(ii8Var, (byte) 29));
        }
    }

    @Override // hjc
    public final void p(List list) {
        if (this.a.equals(list)) {
            return;
        }
        this.a = kq5.q(list);
        np4 np4Var = this.b;
        if (np4Var == null) {
            return;
        }
        mp4 a = np4Var.a();
        in2 in2Var = np4Var.L;
        if (in2Var == null || !in2Var.d()) {
            in2Var = in2.h;
        }
        a.K = in2Var;
        new np4(a);
        throw null;
    }

    @Override // hjc
    public final void q(long j, long j2) {
        this.f.e.q(j + this.c, j2);
    }

    @Override // hjc
    public final void r(boolean z) {
        ii8 ii8Var = this.f;
        if (ii8Var.d) {
            ii8Var.e.r(z);
        }
    }

    @Override // hjc
    public final void release() {
        ii8 ii8Var = this.f;
        if (ii8Var.n == 2) {
            return;
        }
        xjb xjbVar = ii8Var.k;
        if (xjbVar != null) {
            xjbVar.f();
        }
        ii8Var.l = null;
        ii8Var.n = (byte) 2;
    }

    @Override // hjc
    public final boolean s(boolean z) {
        return this.f.e.a.b(false);
    }

    @Override // hjc
    public final void t(uhc uhcVar) {
        this.f.e.k = uhcVar;
    }

    @Override // hjc
    public final boolean v() {
        return false;
    }

    @Override // hjc
    public final void w() {
        ii8 ii8Var = this.f;
        if (ii8Var.j.p() == 0) {
            ii8Var.e.w();
            return;
        }
        ir irVar = new ir();
        if (ii8Var.j.p() <= 0) {
            ii8Var.j = irVar;
        } else {
            ((hi8) ii8Var.j.i()).getClass();
            throw null;
        }
    }

    @Override // hjc
    public final void u() {
    }
}
