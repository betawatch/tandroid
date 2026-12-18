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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class iv8 implements a1d {
    public final int a;
    public uz5 b;
    public ew4 c;
    public boolean d;
    public long e;
    public long f;
    public int g;
    public x0d h;
    public Executor i;
    public boolean j;
    public final /* synthetic */ lv8 k;

    public iv8(lv8 lv8Var, Context context) {
        this.k = lv8Var;
        this.a = ovc.Q(context) ? 1 : 5;
        xu4 xu4Var = uz5.b;
        this.b = hp9.e;
        this.f = -9223372036854775807L;
        this.h = x0d.F;
        this.i = lv8.B;
    }

    @Override // a1d
    public final Surface a() {
        nif.q(this.j);
        dzc dzcVar = this.k.p;
        dzcVar.getClass();
        return dzcVar.j(0);
    }

    @Override // a1d
    public final void b() {
        long j = this.f;
        lv8 lv8Var = this.k;
        lv8Var.x = j;
        if (lv8Var.w >= j) {
            lv8Var.e.b();
            lv8Var.y = true;
        }
    }

    @Override // a1d
    public final boolean c() {
        if (!this.j) {
            return false;
        }
        lv8 lv8Var = this.k;
        return lv8Var.u == 0 && lv8Var.y && lv8Var.e.c();
    }

    @Override // a1d
    public final void d() {
        if (this.j) {
            lv8 lv8Var = this.k;
            long j = lv8Var.w;
            lv8Var.b(false);
            dzc dzcVar = lv8Var.p;
            dzcVar.getClass();
            dzcVar.d();
            lv8Var.w = j;
        }
    }

    @Override // a1d
    public final void e(float f) {
        lv8 lv8Var = this.k;
        lv8Var.j.c(f);
        lv8Var.e.e(f);
    }

    @Override // a1d
    public final void f(Surface surface, h4b h4bVar) {
        lv8 lv8Var = this.k;
        Pair pair = lv8Var.t;
        if (pair != null && ((Surface) pair.first).equals(surface) && ((h4b) lv8Var.t.second).equals(h4bVar)) {
            return;
        }
        lv8Var.t = Pair.create(surface, h4bVar);
        lv8Var.d(surface, h4bVar.a, h4bVar.b);
    }

    @Override // a1d
    public final boolean g(long j, y0d y0dVar) {
        int i;
        nif.q(this.j);
        long j2 = j + this.e;
        lv8 lv8Var = this.k;
        vyc vycVar = lv8Var.j;
        long j3 = vycVar.a == -9223372036854775807L ? -9223372036854775807L : (long) (((j2 - r2) * vycVar.c) + vycVar.b);
        if (j3 != -9223372036854775807L) {
            long j4 = lv8Var.i;
            if (j4 != -9223372036854775807L && j3 < j4 && (i = this.g) < 2) {
                this.g = i + 1;
                ((oz6) y0dVar).b();
                return true;
            }
        }
        int i2 = lv8Var.z;
        if (i2 != -1 && i2 == lv8Var.A) {
            dzc dzcVar = lv8Var.p;
            dzcVar.getClass();
            if (dzcVar.g(0) < this.a) {
                dzc dzcVar2 = lv8Var.p;
                dzcVar2.getClass();
                if (dzcVar2.f(0)) {
                    this.f = j2;
                    ((oz6) y0dVar).a(j2 * 1000);
                    this.g = 0;
                    return true;
                }
            }
        }
        return false;
    }

    @Override // a1d
    public final void h() {
        lv8 lv8Var = this.k;
        if (lv8Var.d) {
            lv8Var.e.h();
        }
    }

    @Override // a1d
    public final void i() {
        lv8 lv8Var = this.k;
        if (lv8Var.d) {
            lv8Var.e.i();
        }
    }

    @Override // a1d
    public final void j(long j) {
        this.e = j;
    }

    @Override // a1d
    public final void k(int i) {
        this.k.e.k(i);
    }

    @Override // a1d
    public final void l() {
        h4b h4bVar = h4b.c;
        int i = h4bVar.a;
        int i2 = h4bVar.b;
        lv8 lv8Var = this.k;
        lv8Var.d(null, i, i2);
        lv8Var.t = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00b9  */
    @Override // a1d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m(ew4 ew4Var) {
        Pair pair;
        nif.q(!this.j);
        lv8 lv8Var = this.k;
        zi3 zi3Var = lv8Var.e;
        nif.q(lv8Var.v == 0);
        rp2 rp2Var = ew4Var.L;
        if (rp2Var == null || !rp2Var.f()) {
            rp2Var = rp2.h;
        }
        int i = rp2Var.c;
        try {
            try {
                if (i == 7) {
                    try {
                        if (Build.VERSION.SDK_INT < 34 && c0e.s()) {
                            qp2 a = rp2Var.a();
                            a.c = 6;
                            rp2Var = a.a();
                            rp2 rp2Var2 = rp2Var;
                            dzb dzbVar = lv8Var.g;
                            Looper myLooper = Looper.myLooper();
                            myLooper.getClass();
                            fzb a2 = dzbVar.a(myLooper, null);
                            lv8Var.o = a2;
                            dzc a3 = lv8Var.b.a(lv8Var.a, rp2Var2, lv8Var, new tc4(a2, (byte) 0), 0L, false);
                            lv8Var.p = a3;
                            a3.h(lv8Var.n);
                            lv8Var.p.m(lv8Var.m);
                            lv8Var.p.e();
                            pair = lv8Var.t;
                            if (pair != null) {
                                Surface surface = (Surface) pair.first;
                                h4b h4bVar = (h4b) pair.second;
                                lv8Var.d(surface, h4bVar.a, h4bVar.b);
                            }
                            zi3Var.getClass();
                            hn4 hn4Var = new hn4((Object) lv8Var, (byte) 27);
                            fzb fzbVar = lv8Var.o;
                            Objects.requireNonNull(fzbVar);
                            tc4 tc4Var = new tc4(fzbVar, (byte) 1);
                            zi3Var.i = hn4Var;
                            zi3Var.j = tc4Var;
                            lv8Var.v = (byte) 1;
                            dzc dzcVar = lv8Var.p;
                            dzcVar.getClass();
                            dzcVar.i(0);
                            lv8Var.A++;
                            this.j = true;
                            return true;
                        }
                    } catch (n85 e) {
                        throw new z0d(e, ew4Var);
                    }
                }
                dzc dzcVar2 = lv8Var.p;
                dzcVar2.getClass();
                dzcVar2.i(0);
                lv8Var.A++;
                this.j = true;
                return true;
            } catch (kyc e2) {
                throw new z0d(e2, ew4Var);
            }
            dzc a32 = lv8Var.b.a(lv8Var.a, rp2Var2, lv8Var, new tc4(a2, (byte) 0), 0L, false);
            lv8Var.p = a32;
            a32.h(lv8Var.n);
            lv8Var.p.m(lv8Var.m);
            lv8Var.p.e();
            pair = lv8Var.t;
            if (pair != null) {
            }
            zi3Var.getClass();
            hn4 hn4Var2 = new hn4((Object) lv8Var, (byte) 27);
            fzb fzbVar2 = lv8Var.o;
            Objects.requireNonNull(fzbVar2);
            tc4 tc4Var2 = new tc4(fzbVar2, (byte) 1);
            zi3Var.i = hn4Var2;
            zi3Var.j = tc4Var2;
            lv8Var.v = (byte) 1;
        } catch (kyc e3) {
            throw new z0d(e3, ew4Var);
        }
        if (!(i == 6 ? c0e.s() : i == 7 ? c0e.t("EGL_EXT_gl_colorspace_bt2020_hlg") : true) && Build.VERSION.SDK_INT >= 29) {
            Locale locale = Locale.US;
            v0e.g("PlaybackVidGraphWrapper", "Color transfer " + i + " is not supported. Falling back to OpenGl tone mapping.");
            rp2Var = rp2.h;
        } else if (i == 2 || i == 10) {
            rp2Var = rp2.h;
        }
        rp2 rp2Var22 = rp2Var;
        dzb dzbVar2 = lv8Var.g;
        Looper myLooper2 = Looper.myLooper();
        myLooper2.getClass();
        fzb a22 = dzbVar2.a(myLooper2, null);
        lv8Var.o = a22;
    }

    @Override // a1d
    public final void n(boolean z) {
        boolean z2 = this.j;
        lv8 lv8Var = this.k;
        if (z2) {
            dzc dzcVar = lv8Var.p;
            dzcVar.getClass();
            dzcVar.flush();
        }
        this.f = -9223372036854775807L;
        lv8Var.b(z);
    }

    @Override // a1d
    public final void o(List list) {
        if (this.b.equals(list)) {
            return;
        }
        this.b = uz5.q(list);
        ew4 ew4Var = this.c;
        if (ew4Var != null) {
            x(ew4Var);
        }
    }

    @Override // a1d
    public final void p(long j, long j2) {
        this.k.e.p(j + this.e, j2);
    }

    @Override // a1d
    public final void q(boolean z) {
        lv8 lv8Var = this.k;
        if (lv8Var.d) {
            lv8Var.e.q(z);
        }
    }

    @Override // a1d
    public final boolean r(boolean z) {
        boolean z2 = false;
        boolean z3 = z && this.j;
        lv8 lv8Var = this.k;
        zi3 zi3Var = lv8Var.e;
        if (z3 && lv8Var.u == 0) {
            z2 = true;
        }
        return zi3Var.a.b(z2);
    }

    @Override // a1d
    public final void release() {
        lv8 lv8Var = this.k;
        if (lv8Var.v == 2) {
            return;
        }
        fzb fzbVar = lv8Var.o;
        if (fzbVar != null) {
            fzbVar.h();
        }
        dzc dzcVar = lv8Var.p;
        if (dzcVar != null) {
            dzcVar.release();
        }
        lv8Var.t = null;
        lv8Var.v = (byte) 2;
    }

    @Override // a1d
    public final void s(jyc jycVar) {
        lv8 lv8Var = this.k;
        lv8Var.q = jycVar;
        lv8Var.e.k = jycVar;
    }

    @Override // a1d
    public final void t(ah3 ah3Var) {
        this.h = ah3Var;
        this.i = bu3.a;
    }

    @Override // a1d
    public final boolean u() {
        return this.j;
    }

    @Override // a1d
    public final void v(int i, long j, ew4 ew4Var, List list) {
        nif.q(this.j);
        this.b = uz5.q(list);
        this.d = true;
        this.c = ew4Var;
        lv8 lv8Var = this.k;
        lv8Var.x = -9223372036854775807L;
        lv8Var.y = false;
        x(ew4Var);
        long j2 = this.f;
        boolean z = j2 == -9223372036854775807L;
        if (lv8Var.d || z) {
            long j3 = z ? -4611686018427387904L : 1 + j2;
            lv8Var.k.b(j3, new kv8(this.e + j, i, j3));
        }
    }

    @Override // a1d
    public final void w() {
        lv8 lv8Var = this.k;
        zi3 zi3Var = lv8Var.e;
        if (lv8Var.k.u() == 0) {
            zi3Var.w();
            return;
        }
        jr jrVar = new jr();
        boolean z = true;
        while (lv8Var.k.u() > 0) {
            kv8 kv8Var = (kv8) lv8Var.k.m();
            kv8Var.getClass();
            if (z) {
                int i = kv8Var.b;
                if (i == 0 || i == 1) {
                    kv8Var = new kv8(kv8Var.a, 0, kv8Var.c);
                } else {
                    zi3Var.w();
                }
                z = false;
            }
            jrVar.b(kv8Var.c, kv8Var);
        }
        lv8Var.k = jrVar;
    }

    public final void x(ew4 ew4Var) {
        dw4 a = ew4Var.a();
        rp2 rp2Var = ew4Var.L;
        if (rp2Var == null || !rp2Var.f()) {
            rp2Var = rp2.h;
        }
        a.K = rp2Var;
        ew4 ew4Var2 = new ew4(a);
        int i = !this.d ? 2 : 1;
        dzc dzcVar = this.k.p;
        dzcVar.getClass();
        dzcVar.l(0, i, ew4Var2, this.b, 0L);
    }
}
