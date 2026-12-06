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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class nm8 implements eoc {
    public ys5 a;
    public or4 b;
    public long c;
    public int d;
    public Executor e;
    public final /* synthetic */ rm8 f;

    public nm8(rm8 rm8Var, Context context) {
        this.f = rm8Var;
        dkc.O(context);
        ws5 ws5Var = ys5.b;
        this.a = ig9.e;
        this.e = rm8.q;
    }

    @Override // eoc
    public final boolean a() {
        return false;
    }

    @Override // eoc
    public final Surface b() {
        u4f.p(false);
        throw null;
    }

    @Override // eoc
    public final void c(Surface surface, gua guaVar) {
        rm8 rm8Var = this.f;
        Pair pair = rm8Var.l;
        if (pair != null && ((Surface) pair.first).equals(surface) && ((gua) rm8Var.l.second).equals(guaVar)) {
            return;
        }
        rm8Var.l = Pair.create(surface, guaVar);
        int i = guaVar.a;
    }

    @Override // eoc
    public final void d(float f) {
        rm8 rm8Var = this.f;
        rm8Var.i.c(f);
        rm8Var.e.d(f);
    }

    @Override // eoc
    public final void e() {
        rm8 rm8Var = this.f;
        if (rm8Var.d) {
            rm8Var.e.e();
        }
    }

    @Override // eoc
    public final void f() {
        rm8 rm8Var = this.f;
        if (rm8Var.d) {
            rm8Var.e.f();
        }
    }

    @Override // eoc
    public final void g(or4 or4Var, long j, int i, List list) {
        u4f.p(false);
        this.a = ys5.q(list);
        this.b = or4Var;
        nr4 a = or4Var.a();
        wn2 wn2Var = or4Var.L;
        if (wn2Var == null || !wn2Var.d()) {
            wn2Var = wn2.h;
        }
        a.K = wn2Var;
        new or4(a);
        throw null;
    }

    @Override // eoc
    public final void h(long j) {
        this.c = j;
    }

    @Override // eoc
    public final void i() {
        rm8 rm8Var = this.f;
        if (rm8Var.o >= -9223372036854775807L) {
            rm8Var.e.i();
        }
    }

    @Override // eoc
    public final void j(int i) {
        this.f.e.j(i);
    }

    @Override // eoc
    public final void k(ad3 ad3Var) {
        this.e = tq3.a;
    }

    @Override // eoc
    public final void l() {
        int i = gua.c.a;
        this.f.l = null;
    }

    @Override // eoc
    public final boolean m(long j, pr6 pr6Var) {
        int i;
        u4f.p(false);
        long j2 = j + this.c;
        rm8 rm8Var = this.f;
        smc smcVar = rm8Var.i;
        long j3 = smcVar.a == -9223372036854775807L ? -9223372036854775807L : (long) (((j2 - r3) * smcVar.c) + smcVar.b);
        if (j3 != -9223372036854775807L) {
            long j4 = rm8Var.h;
            if (j4 != -9223372036854775807L && j3 < j4 && (i = this.d) < 2) {
                this.d = i + 1;
                sr6 sr6Var = pr6Var.c;
                ar6 ar6Var = pr6Var.a;
                int i2 = pr6Var.b;
                Trace.beginSection("dropVideoBuffer");
                ar6Var.c(i2);
                Trace.endSection();
                sr6Var.Y0(0, 1);
                return true;
            }
        }
        int i3 = rm8Var.p;
        if (i3 == -1 || i3 != 0) {
            return false;
        }
        throw null;
    }

    @Override // eoc
    public final boolean n(or4 or4Var) {
        rm8 rm8Var = this.f;
        boolean z = true;
        u4f.p(rm8Var.n == 0);
        wn2 wn2Var = or4Var.L;
        if (wn2Var == null || !wn2Var.d()) {
            wn2Var = wn2.h;
        }
        int i = wn2Var.c;
        if (i == 7) {
            try {
                int i2 = Build.VERSION.SDK_INT;
                if (i2 < 34) {
                    if (i2 >= 33 && ewe.b("EGL_EXT_gl_colorspace_bt2020_pq")) {
                        mob mobVar = rm8Var.f;
                        Looper myLooper = Looper.myLooper();
                        myLooper.getClass();
                        rm8Var.k = mobVar.a(myLooper, null);
                        rm8Var.b.a();
                        throw null;
                    }
                }
            } catch (e25 e) {
                throw new doc(e, or4Var);
            }
        }
        if (i == 6) {
            if (Build.VERSION.SDK_INT < 33 || !ewe.b("EGL_EXT_gl_colorspace_bt2020_pq")) {
                z = false;
            }
        } else if (i == 7) {
            z = ewe.b("EGL_EXT_gl_colorspace_bt2020_hlg");
        }
        if (!z && Build.VERSION.SDK_INT >= 29) {
            Locale locale = Locale.US;
            vnd.f("PlaybackVidGraphWrapper", "Color transfer " + i + " is not supported. Falling back to OpenGl tone mapping.");
            wn2 wn2Var2 = wn2.h;
        } else if (i == 2 || i == 10) {
            wn2 wn2Var3 = wn2.h;
        }
        mob mobVar2 = rm8Var.f;
        Looper myLooper2 = Looper.myLooper();
        myLooper2.getClass();
        rm8Var.k = mobVar2.a(myLooper2, null);
        rm8Var.b.a();
        throw null;
    }

    @Override // eoc
    public final void o(boolean z) {
        ar arVar;
        rm8 rm8Var = this.f;
        vf3 vf3Var = rm8Var.e;
        if (rm8Var.n == 1) {
            rm8Var.m++;
            vf3Var.o(z);
            while (true) {
                int s = rm8Var.j.s();
                arVar = rm8Var.j;
                if (s <= 1) {
                    break;
                } else {
                    arVar.l();
                }
            }
            if (arVar.s() == 1) {
                ((qm8) rm8Var.j.l()).getClass();
                throw null;
            }
            rm8Var.o = -9223372036854775807L;
            oob oobVar = rm8Var.k;
            oobVar.getClass();
            oobVar.e(new dk8(rm8Var, (byte) 6));
        }
    }

    @Override // eoc
    public final void p(List list) {
        if (this.a.equals(list)) {
            return;
        }
        this.a = ys5.q(list);
        or4 or4Var = this.b;
        if (or4Var == null) {
            return;
        }
        nr4 a = or4Var.a();
        wn2 wn2Var = or4Var.L;
        if (wn2Var == null || !wn2Var.d()) {
            wn2Var = wn2.h;
        }
        a.K = wn2Var;
        new or4(a);
        throw null;
    }

    @Override // eoc
    public final void q(long j, long j2) {
        this.f.e.q(j + this.c, j2);
    }

    @Override // eoc
    public final void r(boolean z) {
        rm8 rm8Var = this.f;
        if (rm8Var.d) {
            rm8Var.e.r(z);
        }
    }

    @Override // eoc
    public final void release() {
        rm8 rm8Var = this.f;
        if (rm8Var.n == 2) {
            return;
        }
        oob oobVar = rm8Var.k;
        if (oobVar != null) {
            oobVar.f();
        }
        rm8Var.l = null;
        rm8Var.n = (byte) 2;
    }

    @Override // eoc
    public final boolean s(boolean z) {
        return this.f.e.a.b(false);
    }

    @Override // eoc
    public final void t(pmc pmcVar) {
        this.f.e.k = pmcVar;
    }

    @Override // eoc
    public final boolean v() {
        return false;
    }

    @Override // eoc
    public final void w() {
        rm8 rm8Var = this.f;
        if (rm8Var.j.s() == 0) {
            rm8Var.e.w();
            return;
        }
        ar arVar = new ar();
        if (rm8Var.j.s() <= 0) {
            rm8Var.j = arVar;
        } else {
            ((qm8) rm8Var.j.l()).getClass();
            throw null;
        }
    }

    @Override // eoc
    public final void u() {
    }
}
