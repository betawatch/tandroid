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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class no8 implements pqc {
    public yu5 a;
    public hs4 b;
    public long c;
    public int d;
    public Executor e;
    public final /* synthetic */ ro8 f;

    public no8(ro8 ro8Var, Context context) {
        this.f = ro8Var;
        nmc.O(context);
        wu5 wu5Var = yu5.b;
        this.a = ii9.e;
        this.e = ro8.q;
    }

    @Override // pqc
    public final boolean a() {
        return false;
    }

    @Override // pqc
    public final Surface b() {
        k7f.p(false);
        throw null;
    }

    @Override // pqc
    public final void c(float f) {
        ro8 ro8Var = this.f;
        ro8Var.i.c(f);
        ro8Var.e.c(f);
    }

    @Override // pqc
    public final void d(Surface surface, iwa iwaVar) {
        ro8 ro8Var = this.f;
        Pair pair = ro8Var.l;
        if (pair != null && ((Surface) pair.first).equals(surface) && ((iwa) ro8Var.l.second).equals(iwaVar)) {
            return;
        }
        ro8Var.l = Pair.create(surface, iwaVar);
        int i = iwaVar.a;
    }

    @Override // pqc
    public final void e() {
        ro8 ro8Var = this.f;
        if (ro8Var.d) {
            ro8Var.e.e();
        }
    }

    @Override // pqc
    public final void f() {
        ro8 ro8Var = this.f;
        if (ro8Var.d) {
            ro8Var.e.f();
        }
    }

    @Override // pqc
    public final void g(hs4 hs4Var, long j, int i, List list) {
        k7f.p(false);
        this.a = yu5.q(list);
        this.b = hs4Var;
        gs4 a = hs4Var.a();
        no2 no2Var = hs4Var.L;
        if (no2Var == null || !no2Var.d()) {
            no2Var = no2.h;
        }
        a.K = no2Var;
        new hs4(a);
        throw null;
    }

    @Override // pqc
    public final void h(long j) {
        this.c = j;
    }

    @Override // pqc
    public final void i() {
        ro8 ro8Var = this.f;
        if (ro8Var.o >= -9223372036854775807L) {
            ro8Var.e.i();
        }
    }

    @Override // pqc
    public final void j(int i) {
        this.f.e.j(i);
    }

    @Override // pqc
    public final void k() {
        int i = iwa.c.a;
        this.f.l = null;
    }

    @Override // pqc
    public final boolean l(long j, qt6 qt6Var) {
        int i;
        k7f.p(false);
        long j2 = j + this.c;
        ro8 ro8Var = this.f;
        epc epcVar = ro8Var.i;
        long j3 = epcVar.a == -9223372036854775807L ? -9223372036854775807L : (long) (((j2 - r3) * epcVar.c) + epcVar.b);
        if (j3 != -9223372036854775807L) {
            long j4 = ro8Var.h;
            if (j4 != -9223372036854775807L && j3 < j4 && (i = this.d) < 2) {
                this.d = i + 1;
                tt6 tt6Var = qt6Var.c;
                bt6 bt6Var = qt6Var.a;
                int i2 = qt6Var.b;
                Trace.beginSection("dropVideoBuffer");
                bt6Var.k(i2);
                Trace.endSection();
                tt6Var.Y0(0, 1);
                return true;
            }
        }
        int i3 = ro8Var.p;
        if (i3 == -1 || i3 != 0) {
            return false;
        }
        throw null;
    }

    @Override // pqc
    public final boolean m(hs4 hs4Var) {
        ro8 ro8Var = this.f;
        boolean z = true;
        k7f.p(ro8Var.n == 0);
        no2 no2Var = hs4Var.L;
        if (no2Var == null || !no2Var.d()) {
            no2Var = no2.h;
        }
        int i = no2Var.c;
        if (i == 7) {
            try {
                int i2 = Build.VERSION.SDK_INT;
                if (i2 < 34) {
                    if (i2 >= 33 && aze.b("EGL_EXT_gl_colorspace_bt2020_pq")) {
                        wqb wqbVar = ro8Var.f;
                        Looper myLooper = Looper.myLooper();
                        myLooper.getClass();
                        ro8Var.k = wqbVar.a(myLooper, null);
                        ro8Var.b.a();
                        throw null;
                    }
                }
            } catch (x35 e) {
                throw new oqc(e, hs4Var);
            }
        }
        if (i == 6) {
            if (Build.VERSION.SDK_INT < 33 || !aze.b("EGL_EXT_gl_colorspace_bt2020_pq")) {
                z = false;
            }
        } else if (i == 7) {
            z = aze.b("EGL_EXT_gl_colorspace_bt2020_hlg");
        }
        if (!z && Build.VERSION.SDK_INT >= 29) {
            Locale locale = Locale.US;
            jqd.f("PlaybackVidGraphWrapper", "Color transfer " + i + " is not supported. Falling back to OpenGl tone mapping.");
            no2 no2Var2 = no2.h;
        } else if (i == 2 || i == 10) {
            no2 no2Var3 = no2.h;
        }
        wqb wqbVar2 = ro8Var.f;
        Looper myLooper2 = Looper.myLooper();
        myLooper2.getClass();
        ro8Var.k = wqbVar2.a(myLooper2, null);
        ro8Var.b.a();
        throw null;
    }

    @Override // pqc
    public final void n(boolean z) {
        ir irVar;
        ro8 ro8Var = this.f;
        lg3 lg3Var = ro8Var.e;
        if (ro8Var.n == 1) {
            ro8Var.m++;
            lg3Var.n(z);
            while (true) {
                int s = ro8Var.j.s();
                irVar = ro8Var.j;
                if (s <= 1) {
                    break;
                } else {
                    irVar.l();
                }
            }
            if (irVar.s() == 1) {
                ((qo8) ro8Var.j.l()).getClass();
                throw null;
            }
            ro8Var.o = -9223372036854775807L;
            yqb yqbVar = ro8Var.k;
            yqbVar.getClass();
            yqbVar.e(new gl8(ro8Var, (byte) 10));
        }
    }

    @Override // pqc
    public final void o(List list) {
        if (this.a.equals(list)) {
            return;
        }
        this.a = yu5.q(list);
        hs4 hs4Var = this.b;
        if (hs4Var == null) {
            return;
        }
        gs4 a = hs4Var.a();
        no2 no2Var = hs4Var.L;
        if (no2Var == null || !no2Var.d()) {
            no2Var = no2.h;
        }
        a.K = no2Var;
        new hs4(a);
        throw null;
    }

    @Override // pqc
    public final void p(long j, long j2) {
        this.f.e.p(j + this.c, j2);
    }

    @Override // pqc
    public final void q(boolean z) {
        ro8 ro8Var = this.f;
        if (ro8Var.d) {
            ro8Var.e.q(z);
        }
    }

    @Override // pqc
    public final boolean r(boolean z) {
        return this.f.e.a.b(false);
    }

    @Override // pqc
    public final void release() {
        ro8 ro8Var = this.f;
        if (ro8Var.n == 2) {
            return;
        }
        yqb yqbVar = ro8Var.k;
        if (yqbVar != null) {
            yqbVar.f();
        }
        ro8Var.l = null;
        ro8Var.n = (byte) 2;
    }

    @Override // pqc
    public final void s(bpc bpcVar) {
        this.f.e.k = bpcVar;
    }

    @Override // pqc
    public final void u(pd3 pd3Var) {
        this.e = lr3.a;
    }

    @Override // pqc
    public final boolean v() {
        return false;
    }

    @Override // pqc
    public final void w() {
        ro8 ro8Var = this.f;
        if (ro8Var.j.s() == 0) {
            ro8Var.e.w();
            return;
        }
        ir irVar = new ir();
        if (ro8Var.j.s() <= 0) {
            ro8Var.j = irVar;
        } else {
            ((qo8) ro8Var.j.l()).getClass();
            throw null;
        }
    }

    @Override // pqc
    public final void t() {
    }
}
