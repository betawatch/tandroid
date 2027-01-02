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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ki8 implements apf {
    public final int a;
    public xp5 b;
    public wo4 c;
    public boolean d;
    public long e;
    public long f;
    public int g;
    public xof h;
    public Executor i;
    public boolean j;
    public final /* synthetic */ ni8 k;

    public ki8(ni8 ni8Var, Context context) {
        this.k = ni8Var;
        this.a = ojf.Q(context) ? 1 : 5;
        sn4 sn4Var = xp5.b;
        this.b = da9.e;
        this.f = -9223372036854775807L;
        this.h = xof.F;
        this.i = ni8.B;
    }

    @Override // apf
    public final Surface a() {
        d7i.q(this.j);
        dnf dnfVar = this.k.p;
        dnfVar.getClass();
        return dnfVar.k(0);
    }

    @Override // apf
    public final void b() {
        long j = this.f;
        ni8 ni8Var = this.k;
        ni8Var.x = j;
        if (ni8Var.w >= j) {
            ni8Var.e.b();
            ni8Var.y = true;
        }
    }

    @Override // apf
    public final void c(float f) {
        ni8 ni8Var = this.k;
        ni8Var.j.c(f);
        ni8Var.e.c(f);
    }

    @Override // apf
    public final boolean d() {
        if (!this.j) {
            return false;
        }
        ni8 ni8Var = this.k;
        return ni8Var.u == 0 && ni8Var.y && ni8Var.e.d();
    }

    @Override // apf
    public final void e() {
        if (this.j) {
            ni8 ni8Var = this.k;
            long j = ni8Var.w;
            ni8Var.b(false);
            dnf dnfVar = ni8Var.p;
            dnfVar.getClass();
            dnfVar.e();
            ni8Var.w = j;
        }
    }

    @Override // apf
    public final void f(Surface surface, bla blaVar) {
        ni8 ni8Var = this.k;
        Pair pair = ni8Var.t;
        if (pair != null && ((Surface) pair.first).equals(surface) && ((bla) ni8Var.t.second).equals(blaVar)) {
            return;
        }
        ni8Var.t = Pair.create(surface, blaVar);
        ni8Var.c(surface, blaVar.a, blaVar.b);
    }

    @Override // apf
    public final boolean g(long j, yof yofVar) {
        int i;
        d7i.q(this.j);
        long j2 = j + this.e;
        ni8 ni8Var = this.k;
        vmf vmfVar = ni8Var.j;
        long j3 = vmfVar.a == -9223372036854775807L ? -9223372036854775807L : (long) (((j2 - r2) * vmfVar.c) + vmfVar.b);
        if (j3 != -9223372036854775807L) {
            long j4 = ni8Var.i;
            if (j4 != -9223372036854775807L && j3 < j4 && (i = this.g) < 2) {
                this.g = i + 1;
                ((xo6) yofVar).b();
                return true;
            }
        }
        int i2 = ni8Var.z;
        if (i2 != -1 && i2 == ni8Var.A) {
            dnf dnfVar = ni8Var.p;
            dnfVar.getClass();
            if (dnfVar.h(0) < this.a) {
                dnf dnfVar2 = ni8Var.p;
                dnfVar2.getClass();
                if (dnfVar2.g(0)) {
                    this.f = j2;
                    ((xo6) yofVar).a(j2 * 1000);
                    this.g = 0;
                    return true;
                }
            }
        }
        return false;
    }

    @Override // apf
    public final void h() {
        ni8 ni8Var = this.k;
        if (ni8Var.d) {
            ni8Var.e.h();
        }
    }

    @Override // apf
    public final void i(kg4 kg4Var) {
        this.h = kg4Var;
        this.i = dp3.a;
    }

    @Override // apf
    public final void j() {
        ni8 ni8Var = this.k;
        if (ni8Var.d) {
            ni8Var.e.j();
        }
    }

    @Override // apf
    public final void k(long j) {
        this.e = j;
    }

    @Override // apf
    public final void l(int i) {
        this.k.e.l(i);
    }

    @Override // apf
    public final void m() {
        bla blaVar = bla.c;
        int i = blaVar.a;
        int i2 = blaVar.b;
        ni8 ni8Var = this.k;
        ni8Var.c(null, i, i2);
        ni8Var.t = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00b9  */
    @Override // apf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean n(wo4 wo4Var) {
        Pair pair;
        d7i.q(!this.j);
        ni8 ni8Var = this.k;
        ge3 ge3Var = ni8Var.e;
        d7i.q(ni8Var.v == 0);
        nl2 nl2Var = wo4Var.L;
        if (nl2Var == null || !nl2Var.f()) {
            nl2Var = nl2.h;
        }
        int i = nl2Var.c;
        byte b = 10;
        try {
            try {
                if (i == 7) {
                    try {
                        if (Build.VERSION.SDK_INT < 34 && kng.s()) {
                            ml2 a = nl2Var.a();
                            a.c = 6;
                            nl2Var = a.a();
                            nl2 nl2Var2 = nl2Var;
                            peb pebVar = ni8Var.g;
                            Looper myLooper = Looper.myLooper();
                            myLooper.getClass();
                            reb a2 = pebVar.a(myLooper, null);
                            ni8Var.o = a2;
                            dnf a3 = ni8Var.b.a(ni8Var.a, nl2Var2, ni8Var, new k64(a2, (byte) 0), 0L, false);
                            ni8Var.p = a3;
                            a3.i(ni8Var.n);
                            ni8Var.p.n(ni8Var.m);
                            ni8Var.p.f();
                            pair = ni8Var.t;
                            if (pair != null) {
                                Surface surface = (Surface) pair.first;
                                bla blaVar = (bla) pair.second;
                                ni8Var.c(surface, blaVar.a, blaVar.b);
                            }
                            ge3Var.getClass();
                            mq6 mq6Var = new mq6(ni8Var, b);
                            reb rebVar = ni8Var.o;
                            Objects.requireNonNull(rebVar);
                            k64 k64Var = new k64(rebVar, (byte) 1);
                            ge3Var.i = mq6Var;
                            ge3Var.j = k64Var;
                            ni8Var.v = (byte) 1;
                            dnf dnfVar = ni8Var.p;
                            dnfVar.getClass();
                            dnfVar.j(0);
                            ni8Var.A++;
                            this.j = true;
                            return true;
                        }
                    } catch (z05 e) {
                        throw new zof(e, wo4Var);
                    }
                }
                dnf dnfVar2 = ni8Var.p;
                dnfVar2.getClass();
                dnfVar2.j(0);
                ni8Var.A++;
                this.j = true;
                return true;
            } catch (kmf e2) {
                throw new zof(e2, wo4Var);
            }
            dnf a32 = ni8Var.b.a(ni8Var.a, nl2Var2, ni8Var, new k64(a2, (byte) 0), 0L, false);
            ni8Var.p = a32;
            a32.i(ni8Var.n);
            ni8Var.p.n(ni8Var.m);
            ni8Var.p.f();
            pair = ni8Var.t;
            if (pair != null) {
            }
            ge3Var.getClass();
            mq6 mq6Var2 = new mq6(ni8Var, b);
            reb rebVar2 = ni8Var.o;
            Objects.requireNonNull(rebVar2);
            k64 k64Var2 = new k64(rebVar2, (byte) 1);
            ge3Var.i = mq6Var2;
            ge3Var.j = k64Var2;
            ni8Var.v = (byte) 1;
        } catch (kmf e3) {
            throw new zof(e3, wo4Var);
        }
        if (!(i == 6 ? kng.s() : i == 7 ? kng.t("EGL_EXT_gl_colorspace_bt2020_hlg") : true) && Build.VERSION.SDK_INT >= 29) {
            Locale locale = Locale.US;
            dog.g("PlaybackVidGraphWrapper", "Color transfer " + i + " is not supported. Falling back to OpenGl tone mapping.");
            nl2Var = nl2.h;
        } else if (i == 2 || i == 10) {
            nl2Var = nl2.h;
        }
        nl2 nl2Var22 = nl2Var;
        peb pebVar2 = ni8Var.g;
        Looper myLooper2 = Looper.myLooper();
        myLooper2.getClass();
        reb a22 = pebVar2.a(myLooper2, null);
        ni8Var.o = a22;
    }

    @Override // apf
    public final void o(boolean z) {
        boolean z2 = this.j;
        ni8 ni8Var = this.k;
        if (z2) {
            dnf dnfVar = ni8Var.p;
            dnfVar.getClass();
            dnfVar.flush();
        }
        this.f = -9223372036854775807L;
        ni8Var.b(z);
    }

    @Override // apf
    public final void p(List list) {
        if (this.b.equals(list)) {
            return;
        }
        this.b = xp5.q(list);
        wo4 wo4Var = this.c;
        if (wo4Var != null) {
            x(wo4Var);
        }
    }

    @Override // apf
    public final void q(long j, long j2) {
        this.k.e.q(j + this.e, j2);
    }

    @Override // apf
    public final void r(boolean z) {
        ni8 ni8Var = this.k;
        if (ni8Var.d) {
            ni8Var.e.r(z);
        }
    }

    @Override // apf
    public final void release() {
        ni8 ni8Var = this.k;
        if (ni8Var.v == 2) {
            return;
        }
        reb rebVar = ni8Var.o;
        if (rebVar != null) {
            rebVar.h();
        }
        dnf dnfVar = ni8Var.p;
        if (dnfVar != null) {
            dnfVar.release();
        }
        ni8Var.t = null;
        ni8Var.v = (byte) 2;
    }

    @Override // apf
    public final boolean s(boolean z) {
        boolean z2 = false;
        boolean z3 = z && this.j;
        ni8 ni8Var = this.k;
        ge3 ge3Var = ni8Var.e;
        if (z3 && ni8Var.u == 0) {
            z2 = true;
        }
        return ge3Var.a.b(z2);
    }

    @Override // apf
    public final void t(jmf jmfVar) {
        ni8 ni8Var = this.k;
        ni8Var.q = jmfVar;
        ni8Var.e.k = jmfVar;
    }

    @Override // apf
    public final boolean u() {
        return this.j;
    }

    @Override // apf
    public final void v(int i, long j, wo4 wo4Var, List list) {
        d7i.q(this.j);
        this.b = xp5.q(list);
        this.d = true;
        this.c = wo4Var;
        ni8 ni8Var = this.k;
        ni8Var.x = -9223372036854775807L;
        ni8Var.y = false;
        x(wo4Var);
        long j2 = this.f;
        boolean z = j2 == -9223372036854775807L;
        if (ni8Var.d || z) {
            long j3 = z ? -4611686018427387904L : 1 + j2;
            ni8Var.k.b(j3, new mi8(this.e + j, i, j3));
        }
    }

    @Override // apf
    public final void w() {
        ni8 ni8Var = this.k;
        ge3 ge3Var = ni8Var.e;
        if (ni8Var.k.v() == 0) {
            ge3Var.w();
            return;
        }
        wr wrVar = new wr();
        boolean z = true;
        while (ni8Var.k.v() > 0) {
            mi8 mi8Var = (mi8) ni8Var.k.n();
            mi8Var.getClass();
            if (z) {
                int i = mi8Var.b;
                if (i == 0 || i == 1) {
                    mi8Var = new mi8(mi8Var.a, 0, mi8Var.c);
                } else {
                    ge3Var.w();
                }
                z = false;
            }
            wrVar.b(mi8Var.c, mi8Var);
        }
        ni8Var.k = wrVar;
    }

    public final void x(wo4 wo4Var) {
        vo4 a = wo4Var.a();
        nl2 nl2Var = wo4Var.L;
        if (nl2Var == null || !nl2Var.f()) {
            nl2Var = nl2.h;
        }
        a.K = nl2Var;
        wo4 wo4Var2 = new wo4(a);
        int i = !this.d ? 2 : 1;
        dnf dnfVar = this.k.p;
        dnfVar.getClass();
        dnfVar.m(0, i, wo4Var2, this.b, 0L);
    }
}
