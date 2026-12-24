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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class gq8 implements auc {
    public lv5 a;
    public is4 b;
    public long c;
    public int d;
    public Executor e;
    public final /* synthetic */ kq8 f;

    public gq8(kq8 kq8Var, Context context) {
        this.f = kq8Var;
        spc.O(context);
        jv5 jv5Var = lv5.b;
        this.a = gk9.e;
        this.e = kq8.q;
    }

    @Override // auc
    public final boolean a() {
        return false;
    }

    @Override // auc
    public final Surface b() {
        uaf.p(false);
        throw null;
    }

    @Override // auc
    public final void c(Surface surface, kya kyaVar) {
        kq8 kq8Var = this.f;
        Pair pair = kq8Var.l;
        if (pair != null && ((Surface) pair.first).equals(surface) && ((kya) kq8Var.l.second).equals(kyaVar)) {
            return;
        }
        kq8Var.l = Pair.create(surface, kyaVar);
        int i = kyaVar.a;
    }

    @Override // auc
    public final void d() {
        kq8 kq8Var = this.f;
        if (kq8Var.d) {
            kq8Var.e.d();
        }
    }

    @Override // auc
    public final void e(float f) {
        kq8 kq8Var = this.f;
        kq8Var.i.c(f);
        kq8Var.e.e(f);
    }

    @Override // auc
    public final void f(en4 en4Var) {
        this.e = pr3.a;
    }

    @Override // auc
    public final void g() {
        kq8 kq8Var = this.f;
        if (kq8Var.d) {
            kq8Var.e.g();
        }
    }

    @Override // auc
    public final void h(is4 is4Var, long j, int i, List list) {
        uaf.p(false);
        this.a = lv5.q(list);
        this.b = is4Var;
        hs4 a = is4Var.a();
        lo2 lo2Var = is4Var.L;
        if (lo2Var == null || !lo2Var.d()) {
            lo2Var = lo2.h;
        }
        a.K = lo2Var;
        new is4(a);
        throw null;
    }

    @Override // auc
    public final void i(long j) {
        this.c = j;
    }

    @Override // auc
    public final void j() {
        kq8 kq8Var = this.f;
        if (kq8Var.o >= -9223372036854775807L) {
            kq8Var.e.j();
        }
    }

    @Override // auc
    public final void k(int i) {
        this.f.e.k(i);
    }

    @Override // auc
    public final void l() {
        int i = kya.c.a;
        this.f.l = null;
    }

    @Override // auc
    public final boolean m(long j, uu6 uu6Var) {
        int i;
        uaf.p(false);
        long j2 = j + this.c;
        kq8 kq8Var = this.f;
        nsc nscVar = kq8Var.i;
        long j3 = nscVar.a == -9223372036854775807L ? -9223372036854775807L : (long) (((j2 - r3) * nscVar.c) + nscVar.b);
        if (j3 != -9223372036854775807L) {
            long j4 = kq8Var.h;
            if (j4 != -9223372036854775807L && j3 < j4 && (i = this.d) < 2) {
                this.d = i + 1;
                xu6 xu6Var = uu6Var.c;
                gu6 gu6Var = uu6Var.a;
                int i2 = uu6Var.b;
                Trace.beginSection("dropVideoBuffer");
                gu6Var.g(i2);
                Trace.endSection();
                xu6Var.Y0(0, 1);
                return true;
            }
        }
        int i3 = kq8Var.p;
        if (i3 == -1 || i3 != 0) {
            return false;
        }
        throw null;
    }

    @Override // auc
    public final boolean n(is4 is4Var) {
        kq8 kq8Var = this.f;
        boolean z = true;
        uaf.p(kq8Var.n == 0);
        lo2 lo2Var = is4Var.L;
        if (lo2Var == null || !lo2Var.d()) {
            lo2Var = lo2.h;
        }
        int i = lo2Var.c;
        if (i == 7) {
            try {
                int i2 = Build.VERSION.SDK_INT;
                if (i2 < 34) {
                    if (i2 >= 33 && e2f.b("EGL_EXT_gl_colorspace_bt2020_pq")) {
                        itb itbVar = kq8Var.f;
                        Looper myLooper = Looper.myLooper();
                        myLooper.getClass();
                        kq8Var.k = itbVar.a(myLooper, null);
                        kq8Var.b.a();
                        throw null;
                    }
                }
            } catch (j45 e) {
                throw new ztc(e, is4Var);
            }
        }
        if (i == 6) {
            if (Build.VERSION.SDK_INT < 33 || !e2f.b("EGL_EXT_gl_colorspace_bt2020_pq")) {
                z = false;
            }
        } else if (i == 7) {
            z = e2f.b("EGL_EXT_gl_colorspace_bt2020_hlg");
        }
        if (!z && Build.VERSION.SDK_INT >= 29) {
            Locale locale = Locale.US;
            rtd.f("PlaybackVidGraphWrapper", "Color transfer " + i + " is not supported. Falling back to OpenGl tone mapping.");
            lo2 lo2Var2 = lo2.h;
        } else if (i == 2 || i == 10) {
            lo2 lo2Var3 = lo2.h;
        }
        itb itbVar2 = kq8Var.f;
        Looper myLooper2 = Looper.myLooper();
        myLooper2.getClass();
        kq8Var.k = itbVar2.a(myLooper2, null);
        kq8Var.b.a();
        throw null;
    }

    @Override // auc
    public final void o(boolean z) {
        ir irVar;
        kq8 kq8Var = this.f;
        ig3 ig3Var = kq8Var.e;
        if (kq8Var.n == 1) {
            kq8Var.m++;
            ig3Var.o(z);
            while (true) {
                int s = kq8Var.j.s();
                irVar = kq8Var.j;
                if (s <= 1) {
                    break;
                } else {
                    irVar.l();
                }
            }
            if (irVar.s() == 1) {
                ((jq8) kq8Var.j.l()).getClass();
                throw null;
            }
            kq8Var.o = -9223372036854775807L;
            ktb ktbVar = kq8Var.k;
            ktbVar.getClass();
            ktbVar.e(new zm8(kq8Var, (byte) 10));
        }
    }

    @Override // auc
    public final void p(List list) {
        if (this.a.equals(list)) {
            return;
        }
        this.a = lv5.q(list);
        is4 is4Var = this.b;
        if (is4Var == null) {
            return;
        }
        hs4 a = is4Var.a();
        lo2 lo2Var = is4Var.L;
        if (lo2Var == null || !lo2Var.d()) {
            lo2Var = lo2.h;
        }
        a.K = lo2Var;
        new is4(a);
        throw null;
    }

    @Override // auc
    public final void q(long j, long j2) {
        this.f.e.q(j + this.c, j2);
    }

    @Override // auc
    public final void r(boolean z) {
        kq8 kq8Var = this.f;
        if (kq8Var.d) {
            kq8Var.e.r(z);
        }
    }

    @Override // auc
    public final void release() {
        kq8 kq8Var = this.f;
        if (kq8Var.n == 2) {
            return;
        }
        ktb ktbVar = kq8Var.k;
        if (ktbVar != null) {
            ktbVar.f();
        }
        kq8Var.l = null;
        kq8Var.n = (byte) 2;
    }

    @Override // auc
    public final boolean s(boolean z) {
        return this.f.e.a.b(false);
    }

    @Override // auc
    public final void t(ksc kscVar) {
        this.f.e.k = kscVar;
    }

    @Override // auc
    public final boolean v() {
        return false;
    }

    @Override // auc
    public final void w() {
        kq8 kq8Var = this.f;
        if (kq8Var.j.s() == 0) {
            kq8Var.e.w();
            return;
        }
        ir irVar = new ir();
        if (kq8Var.j.s() <= 0) {
            kq8Var.j = irVar;
        } else {
            ((jq8) kq8Var.j.l()).getClass();
            throw null;
        }
    }

    @Override // auc
    public final void u() {
    }
}
