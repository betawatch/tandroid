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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class go8 implements ddf {
    public final int a;
    public dv5 b;
    public dt4 c;
    public boolean d;
    public long e;
    public long f;
    public int g;
    public adf h;
    public Executor i;
    public boolean j;
    public final /* synthetic */ jo8 k;

    public go8(jo8 jo8Var, Context context) {
        this.k = jo8Var;
        this.a = t7f.Q(context) ? 1 : 5;
        xr4 xr4Var = dv5.b;
        this.b = oh9.e;
        this.f = -9223372036854775807L;
        this.h = adf.F;
        this.i = jo8.B;
    }

    @Override // ddf
    public final Surface a() {
        evh.q(this.j);
        ebf ebfVar = this.k.p;
        ebfVar.getClass();
        return ebfVar.j(0);
    }

    @Override // ddf
    public final void b() {
        long j = this.f;
        jo8 jo8Var = this.k;
        jo8Var.x = j;
        if (jo8Var.w >= j) {
            jo8Var.e.b();
            jo8Var.y = true;
        }
    }

    @Override // ddf
    public final boolean c() {
        if (!this.j) {
            return false;
        }
        jo8 jo8Var = this.k;
        return jo8Var.u == 0 && jo8Var.y && jo8Var.e.c();
    }

    @Override // ddf
    public final void d() {
        if (this.j) {
            jo8 jo8Var = this.k;
            long j = jo8Var.w;
            jo8Var.b(false);
            ebf ebfVar = jo8Var.p;
            ebfVar.getClass();
            ebfVar.d();
            jo8Var.w = j;
        }
    }

    @Override // ddf
    public final void e(float f) {
        jo8 jo8Var = this.k;
        jo8Var.j.c(f);
        jo8Var.e.e(f);
    }

    @Override // ddf
    public final void f(Surface surface, vua vuaVar) {
        jo8 jo8Var = this.k;
        Pair pair = jo8Var.t;
        if (pair != null && ((Surface) pair.first).equals(surface) && ((vua) jo8Var.t.second).equals(vuaVar)) {
            return;
        }
        jo8Var.t = Pair.create(surface, vuaVar);
        jo8Var.c(surface, vuaVar.a, vuaVar.b);
    }

    @Override // ddf
    public final boolean g(long j, bdf bdfVar) {
        int i;
        evh.q(this.j);
        long j2 = j + this.e;
        jo8 jo8Var = this.k;
        waf wafVar = jo8Var.j;
        long j3 = wafVar.a == -9223372036854775807L ? -9223372036854775807L : (long) (((j2 - r2) * wafVar.c) + wafVar.b);
        if (j3 != -9223372036854775807L) {
            long j4 = jo8Var.i;
            if (j4 != -9223372036854775807L && j3 < j4 && (i = this.g) < 2) {
                this.g = i + 1;
                ((tt6) bdfVar).b();
                return true;
            }
        }
        int i2 = jo8Var.z;
        if (i2 != -1 && i2 == jo8Var.A) {
            ebf ebfVar = jo8Var.p;
            ebfVar.getClass();
            if (ebfVar.g(0) < this.a) {
                ebf ebfVar2 = jo8Var.p;
                ebfVar2.getClass();
                if (ebfVar2.f(0)) {
                    this.f = j2;
                    ((tt6) bdfVar).a(j2 * 1000);
                    this.g = 0;
                    return true;
                }
            }
        }
        return false;
    }

    @Override // ddf
    public final void h() {
        jo8 jo8Var = this.k;
        if (jo8Var.d) {
            jo8Var.e.h();
        }
    }

    @Override // ddf
    public final void i(mk4 mk4Var) {
        this.h = mk4Var;
        this.i = bs3.a;
    }

    @Override // ddf
    public final void j() {
        jo8 jo8Var = this.k;
        if (jo8Var.d) {
            jo8Var.e.j();
        }
    }

    @Override // ddf
    public final void k(long j) {
        this.e = j;
    }

    @Override // ddf
    public final void l(int i) {
        this.k.e.l(i);
    }

    @Override // ddf
    public final void m() {
        vua vuaVar = vua.c;
        int i = vuaVar.a;
        int i2 = vuaVar.b;
        jo8 jo8Var = this.k;
        jo8Var.c(null, i, i2);
        jo8Var.t = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00b9  */
    @Override // ddf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean n(dt4 dt4Var) {
        Pair pair;
        evh.q(!this.j);
        jo8 jo8Var = this.k;
        ah3 ah3Var = jo8Var.e;
        evh.q(jo8Var.v == 0);
        wn2 wn2Var = dt4Var.L;
        if (wn2Var == null || !wn2Var.f()) {
            wn2Var = wn2.h;
        }
        int i = wn2Var.c;
        byte b = 10;
        try {
            try {
                if (i == 7) {
                    try {
                        if (Build.VERSION.SDK_INT < 34 && ncg.s()) {
                            vn2 a = wn2Var.a();
                            a.c = 6;
                            wn2Var = a.a();
                            wn2 wn2Var2 = wn2Var;
                            apb apbVar = jo8Var.g;
                            Looper myLooper = Looper.myLooper();
                            myLooper.getClass();
                            cpb a2 = apbVar.a(myLooper, null);
                            jo8Var.o = a2;
                            ebf a3 = jo8Var.b.a(jo8Var.a, wn2Var2, jo8Var, new ca4(a2, (byte) 0), 0L, false);
                            jo8Var.p = a3;
                            a3.h(jo8Var.n);
                            jo8Var.p.m(jo8Var.m);
                            jo8Var.p.e();
                            pair = jo8Var.t;
                            if (pair != null) {
                                Surface surface = (Surface) pair.first;
                                vua vuaVar = (vua) pair.second;
                                jo8Var.c(surface, vuaVar.a, vuaVar.b);
                            }
                            ah3Var.getClass();
                            p77 p77Var = new p77(jo8Var, b);
                            cpb cpbVar = jo8Var.o;
                            Objects.requireNonNull(cpbVar);
                            ca4 ca4Var = new ca4(cpbVar, (byte) 1);
                            ah3Var.i = p77Var;
                            ah3Var.j = ca4Var;
                            jo8Var.v = (byte) 1;
                            ebf ebfVar = jo8Var.p;
                            ebfVar.getClass();
                            ebfVar.i(0);
                            jo8Var.A++;
                            this.j = true;
                            return true;
                        }
                    } catch (o55 e) {
                        throw new cdf(e, dt4Var);
                    }
                }
                ebf ebfVar2 = jo8Var.p;
                ebfVar2.getClass();
                ebfVar2.i(0);
                jo8Var.A++;
                this.j = true;
                return true;
            } catch (laf e2) {
                throw new cdf(e2, dt4Var);
            }
            ebf a32 = jo8Var.b.a(jo8Var.a, wn2Var2, jo8Var, new ca4(a2, (byte) 0), 0L, false);
            jo8Var.p = a32;
            a32.h(jo8Var.n);
            jo8Var.p.m(jo8Var.m);
            jo8Var.p.e();
            pair = jo8Var.t;
            if (pair != null) {
            }
            ah3Var.getClass();
            p77 p77Var2 = new p77(jo8Var, b);
            cpb cpbVar2 = jo8Var.o;
            Objects.requireNonNull(cpbVar2);
            ca4 ca4Var2 = new ca4(cpbVar2, (byte) 1);
            ah3Var.i = p77Var2;
            ah3Var.j = ca4Var2;
            jo8Var.v = (byte) 1;
        } catch (laf e3) {
            throw new cdf(e3, dt4Var);
        }
        if (!(i == 6 ? ncg.s() : i == 7 ? ncg.t("EGL_EXT_gl_colorspace_bt2020_hlg") : true) && Build.VERSION.SDK_INT >= 29) {
            Locale locale = Locale.US;
            cdg.g("PlaybackVidGraphWrapper", "Color transfer " + i + " is not supported. Falling back to OpenGl tone mapping.");
            wn2Var = wn2.h;
        } else if (i == 2 || i == 10) {
            wn2Var = wn2.h;
        }
        wn2 wn2Var22 = wn2Var;
        apb apbVar2 = jo8Var.g;
        Looper myLooper2 = Looper.myLooper();
        myLooper2.getClass();
        cpb a22 = apbVar2.a(myLooper2, null);
        jo8Var.o = a22;
    }

    @Override // ddf
    public final void o(boolean z) {
        boolean z2 = this.j;
        jo8 jo8Var = this.k;
        if (z2) {
            ebf ebfVar = jo8Var.p;
            ebfVar.getClass();
            ebfVar.flush();
        }
        this.f = -9223372036854775807L;
        jo8Var.b(z);
    }

    @Override // ddf
    public final void p(List list) {
        if (this.b.equals(list)) {
            return;
        }
        this.b = dv5.q(list);
        dt4 dt4Var = this.c;
        if (dt4Var != null) {
            x(dt4Var);
        }
    }

    @Override // ddf
    public final void q(long j, long j2) {
        this.k.e.q(j + this.e, j2);
    }

    @Override // ddf
    public final void r(boolean z) {
        jo8 jo8Var = this.k;
        if (jo8Var.d) {
            jo8Var.e.r(z);
        }
    }

    @Override // ddf
    public final void release() {
        jo8 jo8Var = this.k;
        if (jo8Var.v == 2) {
            return;
        }
        cpb cpbVar = jo8Var.o;
        if (cpbVar != null) {
            cpbVar.h();
        }
        ebf ebfVar = jo8Var.p;
        if (ebfVar != null) {
            ebfVar.release();
        }
        jo8Var.t = null;
        jo8Var.v = (byte) 2;
    }

    @Override // ddf
    public final boolean s(boolean z) {
        boolean z2 = false;
        boolean z3 = z && this.j;
        jo8 jo8Var = this.k;
        ah3 ah3Var = jo8Var.e;
        if (z3 && jo8Var.u == 0) {
            z2 = true;
        }
        return ah3Var.a.b(z2);
    }

    @Override // ddf
    public final void t(kaf kafVar) {
        jo8 jo8Var = this.k;
        jo8Var.q = kafVar;
        jo8Var.e.k = kafVar;
    }

    @Override // ddf
    public final boolean u() {
        return this.j;
    }

    @Override // ddf
    public final void v(int i, long j, dt4 dt4Var, List list) {
        evh.q(this.j);
        this.b = dv5.q(list);
        this.d = true;
        this.c = dt4Var;
        jo8 jo8Var = this.k;
        jo8Var.x = -9223372036854775807L;
        jo8Var.y = false;
        x(dt4Var);
        long j2 = this.f;
        boolean z = j2 == -9223372036854775807L;
        if (jo8Var.d || z) {
            long j3 = z ? -4611686018427387904L : 1 + j2;
            jo8Var.k.b(j3, new io8(this.e + j, i, j3));
        }
    }

    @Override // ddf
    public final void w() {
        jo8 jo8Var = this.k;
        ah3 ah3Var = jo8Var.e;
        if (jo8Var.k.u() == 0) {
            ah3Var.w();
            return;
        }
        ur urVar = new ur();
        boolean z = true;
        while (jo8Var.k.u() > 0) {
            io8 io8Var = (io8) jo8Var.k.m();
            io8Var.getClass();
            if (z) {
                int i = io8Var.b;
                if (i == 0 || i == 1) {
                    io8Var = new io8(io8Var.a, 0, io8Var.c);
                } else {
                    ah3Var.w();
                }
                z = false;
            }
            urVar.b(io8Var.c, io8Var);
        }
        jo8Var.k = urVar;
    }

    public final void x(dt4 dt4Var) {
        ct4 a = dt4Var.a();
        wn2 wn2Var = dt4Var.L;
        if (wn2Var == null || !wn2Var.f()) {
            wn2Var = wn2.h;
        }
        a.K = wn2Var;
        dt4 dt4Var2 = new dt4(a);
        int i = !this.d ? 2 : 1;
        ebf ebfVar = this.k.p;
        ebfVar.getClass();
        ebfVar.l(0, i, dt4Var2, this.b, 0L);
    }
}
