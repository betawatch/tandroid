// default package

import android.content.Context;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.os.Trace;
import android.text.TextUtils;
import android.util.Pair;
import j$.util.Objects;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class oa4 implements Handler.Callback, e07, kaf {
    public static final long A0 = t7f.n0(10000);
    public final ArrayList H;
    public final apb I;
    public final u94 J;
    public final i07 K;
    public final n67 L;
    public final te3 M;
    public final short N;
    public final uo8 O;
    public final boolean P;
    public final ic3 Q;
    public final cpb R;
    public final boolean S;
    public final y10 T;
    public boolean U;
    public g7a V;
    public j3a W;
    public boolean X;
    public boolean Y;
    public na4 Z;
    public final wi9[] a;
    public int a0;
    public final ui0[] b;
    public yn8 b0;
    public final boolean[] c;
    public la4 c0;
    public final gg3 d;
    public boolean d0;
    public final gxe e;
    public boolean e0;
    public final ve3 f;
    public boolean f0;
    public boolean g0;
    public final cpb h;
    public long h0;
    public boolean i0;
    public int j0;
    public boolean k0;
    public boolean l0;
    public boolean m0;
    public final iii n;
    public boolean n0;
    public int o0;
    public na4 p0;
    public long q0;
    public final Looper r;
    public long r0;
    public final bne s;
    public int s0;
    public boolean t0;
    public n94 u0;
    public long v0;
    public final zme w;
    public p94 w0;
    public final long x;
    public long x0;
    public final we3 y;
    public boolean y0;
    public float z0;

    /* JADX WARN: Type inference failed for: r9v5, types: [int, short] */
    public oa4(Context context, ui0[] ui0VarArr, ui0[] ui0VarArr2, gg3 gg3Var, gxe gxeVar, ve3 ve3Var, tc3 tc3Var, int i, boolean z, ic3 ic3Var, g7a g7aVar, te3 te3Var, long j, boolean z2, Looper looper, apb apbVar, u94 u94Var, uo8 uo8Var, final kaf kafVar, boolean z3) {
        p94 p94Var = p94.a;
        this.x0 = -9223372036854775807L;
        this.J = u94Var;
        this.d = gg3Var;
        this.e = gxeVar;
        this.f = ve3Var;
        this.j0 = i;
        this.k0 = z;
        this.V = g7aVar;
        this.M = te3Var;
        this.N = (int) j;
        this.e0 = false;
        this.P = z2;
        this.I = apbVar;
        this.O = uo8Var;
        this.w0 = p94Var;
        this.Q = ic3Var;
        this.z0 = 1.0f;
        this.W = j3a.b;
        this.U = z3;
        this.v0 = -9223372036854775807L;
        this.h0 = -9223372036854775807L;
        this.x = ve3Var.n;
        yme ymeVar = cne.a;
        yn8 k = yn8.k(gxeVar);
        this.b0 = k;
        this.c0 = new la4(k);
        this.b = new ui0[ui0VarArr.length];
        this.c = new boolean[ui0VarArr.length];
        gg3Var.getClass();
        this.a = new wi9[ui0VarArr.length];
        boolean z4 = false;
        for (int i2 = 0; i2 < ui0VarArr.length; i2++) {
            ui0 ui0Var = ui0VarArr[i2];
            ui0Var.e = i2;
            ui0Var.f = uo8Var;
            ui0Var.h = apbVar;
            this.b[i2] = ui0Var;
            ui0 ui0Var2 = this.b[i2];
            synchronized (ui0Var2.a) {
                ui0Var2.M = gg3Var;
            }
            ui0 ui0Var3 = ui0VarArr2[i2];
            if (ui0Var3 != null) {
                ui0Var3.e = i2;
                ui0Var3.f = uo8Var;
                ui0Var3.h = apbVar;
                z4 = true;
            }
            this.a[i2] = new wi9(ui0VarArr[i2], ui0Var3, i2);
        }
        this.S = z4;
        this.y = new we3(this, apbVar);
        this.H = new ArrayList();
        this.s = new bne();
        this.w = new zme();
        evh.q(gg3Var.a == null);
        gg3Var.a = this;
        gg3Var.b = tc3Var;
        gg3Var.g = gg3Var.f;
        this.t0 = true;
        cpb a = apbVar.a(looper, null);
        this.R = a;
        this.K = new i07(ic3Var, a, new tu3((Object) this, (byte) 17), ui0VarArr.length);
        this.L = new n67(this, ic3Var, a, uo8Var, tc3Var);
        iii iiiVar = new iii((byte) 3);
        this.n = iiiVar;
        Looper p = iiiVar.p();
        this.r = p;
        cpb a2 = apbVar.a(p, this);
        this.h = a2;
        this.T = new y10(context, p, this);
        a2.c(35, new kaf() { // from class: ga4
            @Override // kaf
            public final void a(long j2, long j3, dt4 dt4Var, MediaFormat mediaFormat) {
                kafVar.a(j2, j3, dt4Var, mediaFormat);
                oa4.this.a(j2, j3, dt4Var, mediaFormat);
            }
        }).b();
        a2.c(39, new ha4(this)).b();
    }

    public static Pair S(cne cneVar, na4 na4Var, boolean z, int i, boolean z2, bne bneVar, zme zmeVar) {
        int T;
        cne cneVar2 = na4Var.a;
        if (cneVar.p()) {
            return null;
        }
        cne cneVar3 = cneVar2.p() ? cneVar : cneVar2;
        try {
            Pair i2 = cneVar3.i(bneVar, zmeVar, na4Var.b, na4Var.c);
            if (!cneVar.equals(cneVar3)) {
                if (cneVar.b(i2.first) == -1) {
                    if (!z || (T = T(bneVar, zmeVar, i, z2, i2.first, cneVar3, cneVar)) == -1) {
                        return null;
                    }
                    return cneVar.i(bneVar, zmeVar, T, -9223372036854775807L);
                }
                if (cneVar3.g(i2.first, zmeVar).f && cneVar3.m(zmeVar.c, bneVar, 0L).m == cneVar3.b(i2.first)) {
                    return cneVar.i(bneVar, zmeVar, cneVar.g(i2.first, zmeVar).c, na4Var.c);
                }
            }
            return i2;
        } catch (IndexOutOfBoundsException unused) {
            return null;
        }
    }

    public static int T(bne bneVar, zme zmeVar, int i, boolean z, Object obj, cne cneVar, cne cneVar2) {
        bne bneVar2 = bneVar;
        cne cneVar3 = cneVar;
        Object obj2 = cneVar3.m(cneVar3.g(obj, zmeVar).c, bneVar, 0L).a;
        for (int i2 = 0; i2 < cneVar2.o(); i2++) {
            if (cneVar2.m(i2, bneVar, 0L).a.equals(obj2)) {
                return i2;
            }
        }
        int b = cneVar3.b(obj);
        int h = cneVar3.h();
        int i3 = -1;
        int i4 = 0;
        while (i4 < h && i3 == -1) {
            cne cneVar4 = cneVar3;
            int d = cneVar4.d(b, zmeVar, bneVar2, i, z);
            if (d == -1) {
                break;
            }
            i3 = cneVar2.b(cneVar4.l(d));
            i4++;
            cneVar3 = cneVar4;
            b = d;
            bneVar2 = bneVar;
        }
        if (i3 == -1) {
            return -1;
        }
        return cneVar2.f(i3, zmeVar, false).c;
    }

    public static boolean y(g07 g07Var) {
        if (g07Var != null) {
            try {
                ds6 ds6Var = g07Var.a;
                if (g07Var.e) {
                    for (f1a f1aVar : g07Var.c) {
                        if (f1aVar != null) {
                            f1aVar.e();
                        }
                    }
                } else {
                    ds6Var.l();
                }
                if ((!g07Var.e ? 0L : ds6Var.j()) != Long.MIN_VALUE) {
                    return true;
                }
            } catch (IOException unused) {
            }
        }
        return false;
    }

    public final boolean A(int i, a67 a67Var) {
        i07 i07Var = this.K;
        g07 g07Var = i07Var.k[i];
        if (g07Var == null || !g07Var.g.a.equals(a67Var)) {
            return false;
        }
        return this.a[i].h(i07Var.k[i]);
    }

    public final void A0(int i, int i2, int i3, boolean z) {
        boolean z2 = z && i != -1;
        if (i == -1) {
            i3 = 2;
        } else if (i3 == 2) {
            i3 = 1;
        }
        boolean z3 = this.X;
        if (i == 0) {
            i2 = 1;
        } else if (i2 == 1) {
            i2 = z3 ? 4 : 0;
        }
        yn8 yn8Var = this.b0;
        if (yn8Var.l == z2 && yn8Var.n == i2 && yn8Var.m == i3) {
            return;
        }
        this.b0 = yn8Var.e(i3, i2, z2);
        D0(false, false);
        i07 i07Var = this.K;
        for (g07 g07Var = i07Var.i; g07Var != null; g07Var = g07Var.m) {
            for (ra4 ra4Var : (ra4[]) g07Var.o.d) {
                if (ra4Var != null) {
                    ra4Var.h(z2);
                }
            }
        }
        if (!s0()) {
            w0();
            B0();
            yn8 yn8Var2 = this.b0;
            if (yn8Var2.p) {
                this.b0 = yn8Var2.i(false);
            }
            i07Var.r(this.q0);
            return;
        }
        int i4 = this.b0.e;
        cpb cpbVar = this.h;
        if (i4 != 3) {
            if (i4 == 2) {
                cpbVar.j(2);
            }
        } else {
            we3 we3Var = this.y;
            we3Var.b = true;
            ((rg2) we3Var.c).b();
            u0();
            cpbVar.j(2);
        }
    }

    public final boolean B() {
        g07 g07Var = this.K.i;
        long j = g07Var.g.e;
        if (g07Var.e) {
            return j == -9223372036854775807L || this.b0.s < j || !s0();
        }
        return false;
    }

    public final void B0() {
        long j;
        float f;
        long k;
        g07 g07Var = this.K.i;
        if (g07Var != null) {
            long q = g07Var.e ? g07Var.a.q() : -9223372036854775807L;
            if (q != -9223372036854775807L) {
                if (!g07Var.g()) {
                    this.K.s(g07Var);
                    f();
                    t(false);
                    C();
                }
                Q(q, true);
                if (q != this.b0.s) {
                    yn8 yn8Var = this.b0;
                    this.b0 = x(yn8Var.b, q, yn8Var.c, q, true, 5);
                }
            } else {
                we3 we3Var = this.y;
                boolean z = z();
                rg2 rg2Var = (rg2) we3Var.c;
                ui0 ui0Var = (ui0) we3Var.e;
                if (ui0Var == null || ui0Var.l() || ((z && ((ui0) we3Var.e).n != 2) || (!((ui0) we3Var.e).m() && (z || ((ui0) we3Var.e).k())))) {
                    we3Var.a = true;
                    if (we3Var.b) {
                        rg2Var.b();
                    }
                } else {
                    ct6 ct6Var = (ct6) we3Var.f;
                    ct6Var.getClass();
                    long o = ct6Var.o();
                    if (we3Var.a) {
                        if (o >= rg2Var.o()) {
                            we3Var.a = false;
                            if (we3Var.b) {
                                rg2Var.b();
                            }
                        } else if (rg2Var.c) {
                            rg2Var.a(rg2Var.o());
                            rg2Var.c = false;
                        }
                    }
                    rg2Var.a(o);
                    zn8 j2 = ct6Var.j();
                    if (!j2.equals((zn8) rg2Var.e)) {
                        rg2Var.c(j2);
                        ((oa4) we3Var.d).h.c(16, j2).b();
                    }
                }
                long o2 = we3Var.o();
                this.q0 = o2;
                long j3 = o2 - g07Var.p;
                long j4 = this.b0.s;
                if (!this.H.isEmpty() && !this.b0.b.c()) {
                    if (this.t0) {
                        this.t0 = false;
                    }
                    yn8 yn8Var2 = this.b0;
                    yn8Var2.a.b(yn8Var2.b.a);
                    int min = Math.min(this.s0, this.H.size());
                    if (min > 0 && this.H.get(min - 1) != null) {
                        wte.g();
                        return;
                    } else {
                        if (min < this.H.size() && this.H.get(min) != null) {
                            wte.g();
                            return;
                        }
                        this.s0 = min;
                    }
                }
                if (this.y.s()) {
                    boolean z2 = !this.c0.d;
                    yn8 yn8Var3 = this.b0;
                    this.b0 = x(yn8Var3.b, j3, yn8Var3.c, j3, z2, 6);
                } else {
                    yn8 yn8Var4 = this.b0;
                    yn8Var4.s = j3;
                    yn8Var4.t = SystemClock.elapsedRealtime();
                }
            }
            this.b0.q = this.K.l.d();
            yn8 yn8Var5 = this.b0;
            yn8Var5.r = n(yn8Var5.q);
            yn8 yn8Var6 = this.b0;
            if (yn8Var6.l && yn8Var6.e == 3 && t0(yn8Var6.a, yn8Var6.b)) {
                yn8 yn8Var7 = this.b0;
                float f2 = 1.0f;
                if (yn8Var7.o.a == 1.0f) {
                    te3 te3Var = this.M;
                    long k2 = k(yn8Var7.a, yn8Var7.b.a, yn8Var7.s);
                    long j5 = this.b0.r;
                    if (te3Var.c != -9223372036854775807L) {
                        long j6 = k2 - j5;
                        long j7 = te3Var.m;
                        if (j7 == -9223372036854775807L) {
                            te3Var.m = j6;
                            te3Var.n = 0L;
                        } else {
                            te3Var.m = Math.max(j6, (long) ((j6 * 9.999871E-4f) + (j7 * 0.999f)));
                            te3Var.n = (long) ((9.999871E-4f * Math.abs(j6 - r9)) + (te3Var.n * 0.999f));
                        }
                        if (te3Var.l != -9223372036854775807L) {
                            j = 1000;
                            if (SystemClock.elapsedRealtime() - te3Var.l < 1000) {
                                f2 = te3Var.k;
                            }
                        } else {
                            j = 1000;
                        }
                        te3Var.l = SystemClock.elapsedRealtime();
                        long j8 = (te3Var.n * 3) + te3Var.m;
                        if (te3Var.h > j8) {
                            float X = t7f.X(j);
                            f = 1.0E-7f;
                            long[] jArr = {j8, te3Var.e, te3Var.h - (((long) ((te3Var.k - 1.0f) * X)) + ((long) ((te3Var.i - 1.0f) * X)))};
                            k = jArr[0];
                            for (int i = 1; i < 3; i++) {
                                long j9 = jArr[i];
                                if (j9 > k) {
                                    k = j9;
                                }
                            }
                            te3Var.h = k;
                        } else {
                            f = 1.0E-7f;
                            k = t7f.k(k2 - ((long) (Math.max(0.0f, te3Var.k - 1.0f) / 1.0E-7f)), te3Var.h, j8);
                            te3Var.h = k;
                            long j10 = te3Var.g;
                            if (j10 != -9223372036854775807L && k > j10) {
                                te3Var.h = j10;
                                k = j10;
                            }
                        }
                        long j11 = k2 - k;
                        if (Math.abs(j11) < te3Var.a) {
                            te3Var.k = 1.0f;
                        } else {
                            f2 = t7f.i((f * j11) + 1.0f, te3Var.j, te3Var.i);
                            te3Var.k = f2;
                        }
                    }
                    if (this.y.j().a != f2) {
                        zn8 zn8Var = new zn8(f2, this.b0.o.b);
                        this.h.i(16);
                        this.y.c(zn8Var);
                        w(this.b0.o, this.y.j().a, false, false);
                    }
                }
            }
        }
    }

    public final void C() {
        boolean c;
        if (y(this.K.l)) {
            g07 g07Var = this.K.l;
            long n = n(!g07Var.e ? 0L : g07Var.a.j());
            g07 g07Var2 = this.K.i;
            long j = t0(this.b0.a, g07Var.g.a) ? this.M.h : -9223372036854775807L;
            uo8 uo8Var = this.O;
            cne cneVar = this.b0.a;
            a67 a67Var = g07Var.g.a;
            float f = this.y.j().a;
            boolean z = this.b0.l;
            ah6 ah6Var = new ah6(uo8Var, cneVar, a67Var, n, f, this.g0, j);
            c = this.f.c(ah6Var);
            g07 g07Var3 = this.K.i;
            if (!c && g07Var3.e && n < 500000 && this.x > 0) {
                g07Var3.a.n(this.b0.s);
                c = this.f.c(ah6Var);
            }
        } else {
            c = false;
        }
        this.i0 = c;
        if (c) {
            g07 g07Var4 = this.K.l;
            g07Var4.getClass();
            rh6 rh6Var = new rh6();
            rh6Var.a = this.q0 - g07Var4.p;
            float f2 = this.y.j().a;
            evh.f(f2 > 0.0f || f2 == -3.4028235E38f);
            rh6Var.b = f2;
            long j2 = this.h0;
            evh.f(j2 >= 0 || j2 == -9223372036854775807L);
            rh6Var.c = j2;
            sh6 sh6Var = new sh6(rh6Var);
            evh.q(g07Var4.m == null);
            g07Var4.a.t(sh6Var);
        }
        x0();
    }

    public final void C0(cne cneVar, a67 a67Var, cne cneVar2, a67 a67Var2, long j, boolean z) {
        boolean t0 = t0(cneVar, a67Var);
        Object obj = a67Var.a;
        if (!t0) {
            zn8 zn8Var = a67Var.c() ? zn8.d : this.b0.o;
            we3 we3Var = this.y;
            if (we3Var.j().equals(zn8Var)) {
                return;
            }
            this.h.i(16);
            we3Var.c(zn8Var);
            w(this.b0.o, zn8Var.a, false, false);
            return;
        }
        zme zmeVar = this.w;
        int i = cneVar.g(obj, zmeVar).c;
        bne bneVar = this.s;
        cneVar.n(i, bneVar);
        hz6 hz6Var = bneVar.i;
        String str = t7f.a;
        te3 te3Var = this.M;
        te3Var.getClass();
        te3Var.c = t7f.X(hz6Var.a);
        te3Var.f = t7f.X(hz6Var.b);
        te3Var.g = t7f.X(hz6Var.c);
        float f = hz6Var.d;
        if (f == -3.4028235E38f) {
            f = 0.97f;
        }
        te3Var.j = f;
        float f2 = hz6Var.e;
        if (f2 == -3.4028235E38f) {
            f2 = 1.03f;
        }
        te3Var.i = f2;
        if (f == 1.0f && f2 == 1.0f) {
            te3Var.c = -9223372036854775807L;
        }
        te3Var.a();
        if (j != -9223372036854775807L) {
            te3Var.d = k(cneVar, obj, j);
            te3Var.a();
            return;
        }
        if (!Objects.equals(!cneVar2.p() ? cneVar2.m(cneVar2.g(a67Var2.a, zmeVar).c, bneVar, 0L).a : null, bneVar.a) || z) {
            te3Var.d = -9223372036854775807L;
            te3Var.a();
        }
    }

    public final void D() {
        i07 i07Var = this.K;
        i07Var.p();
        g07 g07Var = i07Var.m;
        if (g07Var != null) {
            ds6 ds6Var = g07Var.a;
            if ((!g07Var.d || g07Var.e) && !ds6Var.f()) {
                cne cneVar = this.b0.a;
                if (g07Var.e) {
                    ds6Var.u();
                }
                Iterator it = this.f.p.values().iterator();
                while (it.hasNext()) {
                    if (((ue3) it.next()).b) {
                        return;
                    }
                }
                if (!g07Var.d) {
                    long j = g07Var.g.b;
                    g07Var.d = true;
                    ds6Var.r(this, j);
                    return;
                }
                rh6 rh6Var = new rh6();
                rh6Var.a = this.q0 - g07Var.p;
                float f = this.y.j().a;
                evh.f(f > 0.0f || f == -3.4028235E38f);
                rh6Var.b = f;
                long j2 = this.h0;
                evh.f(j2 >= 0 || j2 == -9223372036854775807L);
                rh6Var.c = j2;
                sh6 sh6Var = new sh6(rh6Var);
                evh.q(g07Var.m == null);
                ds6Var.t(sh6Var);
            }
        }
    }

    public final void D0(boolean z, boolean z2) {
        long j;
        this.g0 = z;
        if (!z || z2) {
            j = -9223372036854775807L;
        } else {
            this.I.getClass();
            j = SystemClock.elapsedRealtime();
        }
        this.h0 = j;
    }

    public final void E(int i) {
        la4 la4Var = this.c0;
        yn8 yn8Var = this.b0;
        boolean z = la4Var.a | (la4Var.b != yn8Var);
        la4Var.a = z;
        la4Var.b = yn8Var;
        if (z) {
            if (!yn8Var.a.p()) {
                yn8 yn8Var2 = this.b0;
                boolean z2 = yn8Var2.a.b(yn8Var2.b.a) != -1;
                Locale locale = Locale.US;
                yn8 yn8Var3 = this.b0;
                evh.p(String.format(locale, "periodUid %s not found in timeline %s with size %d triggered by msg %d", yn8Var3.b.a, yn8Var3.a.getClass().getName(), Integer.valueOf(this.b0.a.o()), Integer.valueOf(i)), z2);
            }
            la4 la4Var2 = this.c0;
            ea4 ea4Var = this.J.b;
            ea4Var.j.f(new b04(ea4Var, la4Var2, (byte) 10));
            this.c0 = new la4(this.b0);
        }
    }

    public final void F(int i) {
        wi9 wi9Var = this.a[i];
        try {
            g07 g07Var = this.K.i;
            g07Var.getClass();
            ui0 d = wi9Var.d(g07Var);
            d.getClass();
            f1a f1aVar = d.r;
            f1aVar.getClass();
            f1aVar.e();
        } catch (IOException | RuntimeException e) {
            byte b = wi9Var.a.b;
            if (b != 3 && b != 5) {
                throw e;
            }
            gxe gxeVar = this.K.i.o;
            cdg.e("ExoPlayerImplInternal", "Disabling track due to error: ".concat(dt4.d(((ra4[]) gxeVar.d)[i].n())), e);
            gxe gxeVar2 = new gxe((vi9[]) ((vi9[]) gxeVar.c).clone(), (ra4[]) ((ra4[]) gxeVar.d).clone(), (ixe) gxeVar.e, (sz4) gxeVar.f);
            ((vi9[]) gxeVar2.c)[i] = null;
            ((ra4[]) gxeVar2.d)[i] = null;
            g(i);
            g07 g07Var2 = this.K.i;
            g07Var2.a(gxeVar2, this.b0.s, false, new boolean[g07Var2.j.length]);
        }
    }

    public final void G(int i, boolean z) {
        boolean[] zArr = this.c;
        if (zArr[i] != z) {
            zArr[i] = z;
            this.R.f(new fa4((Object) this, i, z, (byte) 0));
        }
    }

    public final void H() {
        u(this.L.b(), true);
    }

    public final void I(ka4 ka4Var) {
        cne b;
        this.c0.a(1);
        int i = ka4Var.a;
        int i2 = ka4Var.b;
        int i3 = ka4Var.c;
        esa esaVar = ka4Var.d;
        n67 n67Var = this.L;
        ArrayList arrayList = n67Var.c;
        evh.f(i >= 0 && i <= i2 && i2 <= arrayList.size() && i3 >= 0);
        n67Var.k = esaVar;
        if (i == i2 || i == i3) {
            b = n67Var.b();
        } else {
            int min = Math.min(i, i3);
            int max = Math.max(((i2 - i) + i3) - 1, i2 - 1);
            int i4 = ((m67) arrayList.get(min)).d;
            t7f.W(i, i2, i3, arrayList);
            while (min <= max) {
                m67 m67Var = (m67) arrayList.get(min);
                m67Var.d = i4;
                i4 += m67Var.a.o.e.o();
                min++;
            }
            b = n67Var.b();
        }
        u(b, false);
    }

    public final void J() {
        this.c0.a(1);
        O(false, false, false, true);
        ve3 ve3Var = this.f;
        ConcurrentHashMap concurrentHashMap = ve3Var.p;
        long id = Thread.currentThread().getId();
        long j = ve3Var.q;
        evh.p("Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper).", j == -1 || j == id);
        ve3Var.q = id;
        uo8 uo8Var = this.O;
        ue3 ue3Var = (ue3) concurrentHashMap.get(uo8Var);
        if (ue3Var == null) {
            ue3 ue3Var2 = new ue3();
            ue3Var2.a = 1;
            concurrentHashMap.put(uo8Var, ue3Var2);
        } else {
            ue3Var.a++;
        }
        ue3 ue3Var3 = (ue3) concurrentHashMap.get(uo8Var);
        ue3Var3.getClass();
        Integer num = (Integer) ve3Var.o.get(uo8Var.a);
        int intValue = (num == null || num.intValue() == -1) ? ve3Var.l : num.intValue();
        if (intValue == -1) {
            intValue = 13107200;
        }
        ue3Var3.c = intValue;
        ue3Var3.b = false;
        o0(this.b0.a.p() ? 4 : 2);
        yn8 yn8Var = this.b0;
        boolean z = yn8Var.l;
        A0(this.T.c(yn8Var.e, z), yn8Var.n, yn8Var.m, z);
        n67 n67Var = this.L;
        ArrayList arrayList = n67Var.c;
        evh.q(!n67Var.l);
        for (int i = 0; i < arrayList.size(); i++) {
            m67 m67Var = (m67) arrayList.get(i);
            n67Var.e(m67Var);
            n67Var.h.add(m67Var);
        }
        n67Var.l = true;
        this.h.j(2);
    }

    public final void K(qt2 qt2Var) {
        owa owaVar;
        try {
            O(true, false, true, false);
            L();
            ve3 ve3Var = this.f;
            uo8 uo8Var = this.O;
            ConcurrentHashMap concurrentHashMap = ve3Var.p;
            ue3 ue3Var = (ue3) concurrentHashMap.get(uo8Var);
            if (ue3Var != null) {
                int i = ue3Var.a - 1;
                ue3Var.a = i;
                if (i == 0) {
                    concurrentHashMap.remove(uo8Var);
                    ve3Var.d();
                }
            }
            if (ve3Var.p.isEmpty()) {
                ve3Var.q = -1L;
            }
            y10 y10Var = this.T;
            y10Var.c = null;
            y10Var.a();
            y10Var.b(0);
            gg3 gg3Var = this.d;
            if (gg3Var.h != null) {
                evh.p("DefaultTrackSelector is accessed on the wrong thread.", Thread.currentThread().equals(gg3Var.h));
            }
            if (Build.VERSION.SDK_INT >= 32 && (owaVar = gg3Var.i) != null) {
                owaVar.e();
                gg3Var.i = null;
            }
            gg3Var.a = null;
            gg3Var.b = null;
            o0(1);
        } finally {
            this.h.h();
            this.n.r();
            qt2Var.e();
        }
    }

    public final void L() {
        for (int i = 0; i < this.a.length; i++) {
            ui0 ui0Var = this.b[i];
            synchronized (ui0Var.a) {
                ui0Var.M = null;
            }
            wi9 wi9Var = this.a[i];
            ui0 ui0Var2 = wi9Var.a;
            evh.q(ui0Var2.n == 0);
            ui0Var2.t();
            wi9Var.e = false;
            ui0 ui0Var3 = wi9Var.c;
            if (ui0Var3 != null) {
                evh.q(ui0Var3.n == 0);
                ui0Var3.t();
                wi9Var.f = false;
            }
        }
    }

    public final void M(int i, int i2, esa esaVar) {
        this.c0.a(1);
        n67 n67Var = this.L;
        n67Var.getClass();
        evh.f(i >= 0 && i <= i2 && i2 <= n67Var.c.size());
        n67Var.k = esaVar;
        n67Var.f(i, i2);
        u(n67Var.b(), false);
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0189 A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void N() {
        int i;
        int i2;
        boolean z;
        float f = this.y.j().a;
        i07 i07Var = this.K;
        g07 g07Var = i07Var.i;
        g07 f2 = i07Var.f();
        gxe gxeVar = null;
        g07 g07Var2 = g07Var;
        boolean z2 = true;
        while (g07Var2 != null && g07Var2.e) {
            yn8 yn8Var = this.b0;
            gxe j = g07Var2.j(f, yn8Var.a, yn8Var.l);
            gxe gxeVar2 = g07Var2 == this.K.i ? j : gxeVar;
            gxe gxeVar3 = g07Var2.o;
            ra4[] ra4VarArr = (ra4[]) j.d;
            boolean z3 = false;
            if (((ra4[]) gxeVar3.d).length == ra4VarArr.length) {
                int i3 = 0;
                while (i3 < ra4VarArr.length) {
                    if (j.q(gxeVar3, i3)) {
                        i3++;
                        gxeVar2 = gxeVar2;
                        j = j;
                    }
                }
                gxe gxeVar4 = gxeVar2;
                if (g07Var2 == f2) {
                    z2 = false;
                }
                g07Var2 = g07Var2.m;
                gxeVar = gxeVar4;
            }
            i07 i07Var2 = this.K;
            if (z2) {
                g07 g07Var3 = i07Var2.i;
                boolean z4 = (i07Var2.s(g07Var3) & 1) != 0;
                boolean[] zArr = new boolean[this.a.length];
                gxeVar2.getClass();
                long a = g07Var3.a(gxeVar2, this.b0.s, z4, zArr);
                yn8 yn8Var2 = this.b0;
                if (yn8Var2.e == 4 || a == yn8Var2.s) {
                    z = false;
                } else {
                    z = false;
                    z3 = true;
                }
                yn8 yn8Var3 = this.b0;
                boolean z5 = z;
                i = 4;
                this.b0 = x(yn8Var3.b, a, yn8Var3.c, yn8Var3.d, z3, 5);
                if (z3) {
                    Q(a, true);
                }
                f();
                boolean[] zArr2 = new boolean[this.a.length];
                int i4 = z5;
                while (true) {
                    wi9[] wi9VarArr = this.a;
                    if (i4 >= wi9VarArr.length) {
                        break;
                    }
                    int c = wi9VarArr[i4].c();
                    zArr2[i4] = this.a[i4].j();
                    wi9 wi9Var = this.a[i4];
                    f1a f1aVar = g07Var3.c[i4];
                    we3 we3Var = this.y;
                    long j2 = this.q0;
                    boolean z6 = zArr[i4];
                    ui0 ui0Var = wi9Var.a;
                    if (wi9.k(ui0Var)) {
                        if (f1aVar != ui0Var.r) {
                            wi9Var.a(ui0Var, we3Var);
                        } else if (z6) {
                            ui0Var.D(j2, z5, true);
                        }
                    }
                    ui0 ui0Var2 = wi9Var.c;
                    if (ui0Var2 != null && wi9.k(ui0Var2)) {
                        if (f1aVar != ui0Var2.r) {
                            wi9Var.a(ui0Var2, we3Var);
                        } else if (z6) {
                            ui0Var2.D(j2, z5, true);
                        }
                    }
                    if (c - this.a[i4].c() > 0) {
                        G(i4, z5);
                    }
                    this.o0 -= c - this.a[i4].c();
                    i4++;
                }
                j(this.q0, zArr2);
                a0(g07Var3);
            } else {
                i = 4;
                i07Var2.s(g07Var2);
                if (g07Var2.e) {
                    long max = Math.max(g07Var2.g.b, this.q0 - g07Var2.p);
                    if (this.S) {
                        int i5 = 0;
                        while (true) {
                            wi9[] wi9VarArr2 = this.a;
                            if (i5 < wi9VarArr2.length) {
                                if (this.K.k[i5] == g07Var2 && wi9VarArr2[i5].h(g07Var2)) {
                                    f();
                                    break;
                                }
                                i5++;
                            } else {
                                break;
                            }
                        }
                    }
                    i2 = 4;
                    g07Var2.a(j, max, false, new boolean[g07Var2.j.length]);
                    t(true);
                    if (this.b0.e == i2) {
                        C();
                        B0();
                        this.h.j(2);
                        return;
                    }
                    return;
                }
            }
            i2 = i;
            t(true);
            if (this.b0.e == i2) {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:85:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00c8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void O(boolean z, boolean z2, boolean z3, boolean z4) {
        long j;
        long j2;
        long j3;
        boolean z5;
        cne cneVar;
        cne cneVar2;
        a67 a67Var;
        xwe xweVar;
        gxe gxeVar;
        List list;
        this.h.i(2);
        this.Y = false;
        if (this.Z != null) {
            this.c0.a(1);
            this.Z = null;
        }
        this.u0 = null;
        D0(false, true);
        we3 we3Var = this.y;
        we3Var.b = false;
        rg2 rg2Var = (rg2) we3Var.c;
        if (rg2Var.c) {
            rg2Var.a(rg2Var.o());
            rg2Var.c = false;
        }
        this.q0 = 1000000000000L;
        for (int i = 0; i < this.a.length; i++) {
            try {
                g(i);
            } catch (RuntimeException | n94 e) {
                cdg.e("ExoPlayerImplInternal", "Disable failed.", e);
            }
        }
        this.x0 = -9223372036854775807L;
        if (z) {
            for (wi9 wi9Var : this.a) {
                try {
                    wi9Var.n();
                } catch (RuntimeException e2) {
                    cdg.e("ExoPlayerImplInternal", "Reset failed.", e2);
                }
            }
        }
        this.o0 = 0;
        yn8 yn8Var = this.b0;
        a67 a67Var2 = yn8Var.b;
        long j4 = yn8Var.s;
        if (!this.b0.b.c()) {
            yn8 yn8Var2 = this.b0;
            zme zmeVar = this.w;
            a67 a67Var3 = yn8Var2.b;
            cne cneVar3 = yn8Var2.a;
            if (!cneVar3.p() && !cneVar3.g(a67Var3.a, zmeVar).f) {
                j = this.b0.s;
                if (z2) {
                    j2 = j4;
                    j3 = j;
                    z5 = false;
                } else {
                    this.p0 = null;
                    Pair l = l(this.b0.a);
                    a67Var2 = (a67) l.first;
                    long longValue = ((Long) l.second).longValue();
                    z5 = a67Var2.equals(this.b0.b) ? false : true;
                    j2 = longValue;
                    j3 = -9223372036854775807L;
                }
                this.K.b();
                this.i0 = false;
                cneVar = this.b0.a;
                if (z3 || !(cneVar instanceof dp8)) {
                    cneVar2 = cneVar;
                } else {
                    dp8 dp8Var = (dp8) cneVar;
                    esa esaVar = this.L.k;
                    cne[] cneVarArr = dp8Var.k;
                    cne[] cneVarArr2 = new cne[cneVarArr.length];
                    for (int i2 = 0; i2 < cneVarArr.length; i2++) {
                        cneVarArr2[i2] = new cp8(cneVarArr[i2]);
                    }
                    cneVar2 = new dp8(cneVarArr2, dp8Var.l, esaVar);
                    if (a67Var2.b != -1) {
                        cneVar2.g(a67Var2.a, this.w);
                        int i3 = this.w.c;
                        bne bneVar = this.s;
                        cneVar2.m(i3, bneVar, 0L);
                        if (bneVar.a()) {
                            a67Var = new a67(a67Var2.d, a67Var2.a);
                            yn8 yn8Var3 = this.b0;
                            int i4 = yn8Var3.e;
                            n94 n94Var = z4 ? null : yn8Var3.f;
                            if (z5) {
                                xweVar = xwe.d;
                                gxeVar = this.e;
                                xr4 xr4Var = dv5.b;
                                list = oh9.e;
                            } else {
                                xweVar = yn8Var3.h;
                                gxeVar = yn8Var3.i;
                                list = yn8Var3.j;
                            }
                            this.b0 = new yn8(cneVar2, a67Var, j3, j2, i4, n94Var, false, xweVar, gxeVar, list, a67Var, yn8Var3.l, yn8Var3.m, yn8Var3.n, yn8Var3.o, j2, 0L, j2, 0L, false);
                            if (z3) {
                                i07 i07Var = this.K;
                                if (!i07Var.q.isEmpty()) {
                                    ArrayList arrayList = new ArrayList();
                                    for (int i5 = 0; i5 < i07Var.q.size(); i5++) {
                                        ((g07) i07Var.q.get(i5)).i();
                                    }
                                    i07Var.q = arrayList;
                                    i07Var.m = null;
                                    i07Var.p();
                                }
                                n67 n67Var = this.L;
                                HashMap hashMap = n67Var.g;
                                for (l67 l67Var : hashMap.values()) {
                                    try {
                                        l67Var.a.p(l67Var.b);
                                    } catch (RuntimeException e3) {
                                        cdg.e("MediaSourceList", "Failed to release child source.", e3);
                                    }
                                    ri0 ri0Var = l67Var.a;
                                    k67 k67Var = l67Var.c;
                                    ri0Var.s(k67Var);
                                    l67Var.a.r(k67Var);
                                }
                                hashMap.clear();
                                n67Var.h.clear();
                                n67Var.l = false;
                                return;
                            }
                            return;
                        }
                    }
                }
                a67Var = a67Var2;
                yn8 yn8Var32 = this.b0;
                int i42 = yn8Var32.e;
                if (z4) {
                }
                if (z5) {
                }
                this.b0 = new yn8(cneVar2, a67Var, j3, j2, i42, n94Var, false, xweVar, gxeVar, list, a67Var, yn8Var32.l, yn8Var32.m, yn8Var32.n, yn8Var32.o, j2, 0L, j2, 0L, false);
                if (z3) {
                }
            }
        }
        j = this.b0.c;
        if (z2) {
        }
        this.K.b();
        this.i0 = false;
        cneVar = this.b0.a;
        if (z3) {
        }
        cneVar2 = cneVar;
        a67Var = a67Var2;
        yn8 yn8Var322 = this.b0;
        int i422 = yn8Var322.e;
        if (z4) {
        }
        if (z5) {
        }
        this.b0 = new yn8(cneVar2, a67Var, j3, j2, i422, n94Var, false, xweVar, gxeVar, list, a67Var, yn8Var322.l, yn8Var322.m, yn8Var322.n, yn8Var322.o, j2, 0L, j2, 0L, false);
        if (z3) {
        }
    }

    public final void P() {
        g07 g07Var = this.K.i;
        this.f0 = g07Var != null && g07Var.g.h && this.e0;
    }

    public final void Q(long j, boolean z) {
        g07 g07Var = this.K.i;
        long j2 = j + (g07Var == null ? 1000000000000L : g07Var.p);
        this.q0 = j2;
        ((rg2) this.y.c).a(j2);
        for (wi9 wi9Var : this.a) {
            long j3 = this.q0;
            ui0 d = wi9Var.d(g07Var);
            if (d != null) {
                d.D(j3, false, z);
            }
        }
        for (g07 g07Var2 = r0.i; g07Var2 != null; g07Var2 = g07Var2.m) {
            for (ra4 ra4Var : (ra4[]) g07Var2.o.d) {
                if (ra4Var != null) {
                    ra4Var.s();
                }
            }
        }
    }

    public final void R(cne cneVar, cne cneVar2) {
        if (cneVar.p() && cneVar2.p()) {
            return;
        }
        ArrayList arrayList = this.H;
        int size = arrayList.size() - 1;
        if (size < 0) {
            Collections.sort(arrayList);
        } else {
            du2.u(arrayList.get(size));
            throw null;
        }
    }

    public final void U(long j) {
        boolean z = this.P;
        long j2 = A0;
        if (!z) {
            if (!this.X) {
                if (this.b0.e != 3 || s0()) {
                    r2 = j2;
                }
                this.h.a.sendEmptyMessageAtTime(2, j + r2);
            }
            this.W.getClass();
        }
        r2 = this.b0.e != 3 ? j2 : 1000L;
        for (wi9 wi9Var : this.a) {
            long j3 = this.q0;
            long j4 = this.r0;
            ui0 ui0Var = wi9Var.c;
            ui0 ui0Var2 = wi9Var.a;
            long g = wi9.k(ui0Var2) ? ui0Var2.g(j3, j4) : Long.MAX_VALUE;
            if (ui0Var != null && ui0Var.n != 0) {
                g = Math.min(g, ui0Var.g(j3, j4));
            }
            r2 = Math.min(r2, t7f.n0(g));
        }
        if (this.b0.m()) {
            g07 g07Var = this.K.i;
            if ((g07Var != null ? g07Var.m : null) != null) {
                if ((t7f.X(r2) * this.b0.o.a) + this.q0 >= r1.e()) {
                    r2 = Math.min(r2, j2);
                }
            }
        }
        this.h.a.sendEmptyMessageAtTime(2, j + r2);
    }

    public final void V(boolean z) {
        a67 a67Var = this.K.i.g.a;
        long X = X(a67Var, this.b0.s, true, false);
        if (X != this.b0.s) {
            yn8 yn8Var = this.b0;
            this.b0 = x(a67Var, X, yn8Var.c, yn8Var.d, z, 5);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(15:28|(7:(5:67|68|(1:90)(3:74|(1:78)|79)|80|(1:89)(4:86|87|19|20))(1:30)|46|47|48|18|19|20)|31|32|(1:34)(1:63)|35|36|(1:38)(1:61)|39|40|41|42|43|44|45) */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0193, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0194, code lost:
    
        r2 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0195, code lost:
    
        r5 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0197, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0199, code lost:
    
        r0 = th;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void W(na4 na4Var) {
        a67 u;
        boolean z;
        long j;
        long j2;
        boolean z2;
        a67 a67Var;
        long j3;
        long j4;
        long j5;
        long j6;
        yn8 yn8Var;
        int i;
        long j7;
        int i2;
        long j8;
        a67 a67Var2;
        long j9;
        long X;
        yn8 yn8Var2;
        a67 a67Var3;
        cne cneVar;
        long j10;
        oa4 oa4Var = this;
        if (oa4Var.Y) {
            if (oa4Var.Z != null) {
                oa4Var.a0++;
                oa4Var.c0.a(1);
            }
            oa4Var.Z = na4Var;
            return;
        }
        oa4Var.c0.a(1);
        Pair S = S(oa4Var.b0.a, na4Var, true, oa4Var.j0, oa4Var.k0, oa4Var.s, oa4Var.w);
        if (S == null) {
            Pair l = oa4Var.l(oa4Var.b0.a);
            u = (a67) l.first;
            j2 = ((Long) l.second).longValue();
            z = !oa4Var.b0.a.p();
            j = -9223372036854775807L;
        } else {
            Object obj = S.first;
            long longValue = ((Long) S.second).longValue();
            long j11 = na4Var.c == -9223372036854775807L ? -9223372036854775807L : longValue;
            i07 i07Var = oa4Var.K;
            yn8 yn8Var3 = oa4Var.b0;
            u = i07Var.u(yn8Var3, yn8Var3.a, obj, longValue, true, false);
            if (u.c()) {
                oa4Var.b0.a.g(u.a, oa4Var.w);
                if (oa4Var.w.e(u.b) == u.c) {
                    oa4Var.w.getClass();
                    fa faVar = fa.c;
                }
                oa4Var.w.getClass();
                fa.c.a(u.b).getClass();
                z = true;
                j = Math.max(j11, 0L);
                j2 = 0;
            } else {
                z = na4Var.c == -9223372036854775807L;
                j = j11;
                j2 = longValue;
            }
        }
        try {
            try {
                if (oa4Var.b0.a.p()) {
                    oa4Var.p0 = na4Var;
                } else {
                    yn8 yn8Var4 = oa4Var.b0;
                    if (S == null) {
                        if (yn8Var4.e != 1) {
                            oa4Var.o0(4);
                        }
                        oa4Var.O(false, true, false, true);
                    } else {
                        try {
                            if (u.equals(yn8Var4.b)) {
                                try {
                                    g07 g07Var = oa4Var.K.i;
                                    if (g07Var == null || !g07Var.e || j2 == 0) {
                                        j6 = j2;
                                    } else {
                                        ds6 ds6Var = g07Var.a;
                                        long j12 = oa4Var.s.l;
                                        if (oa4Var.X && j12 != -9223372036854775807L) {
                                            oa4Var.W.getClass();
                                        }
                                        j6 = ds6Var.k(j2, oa4Var.V);
                                    }
                                    if (t7f.n0(j6) == t7f.n0(oa4Var.b0.s) && ((i = (yn8Var = oa4Var.b0).e) == 2 || i == 3)) {
                                        j7 = yn8Var.s;
                                        i2 = 2;
                                        j8 = j7;
                                        z2 = z;
                                        a67Var2 = u;
                                        j9 = j;
                                        oa4Var.b0 = oa4Var.x(a67Var2, j7, j9, j8, z2, i2);
                                    }
                                    z2 = z;
                                    a67Var = u;
                                    j5 = j;
                                } catch (Throwable th) {
                                    th = th;
                                    z2 = z;
                                    a67Var = u;
                                    j5 = j;
                                    j3 = j5;
                                    j4 = j2;
                                    oa4Var.b0 = oa4Var.x(a67Var, j4, j3, j4, z2, 2);
                                    throw th;
                                }
                            } else {
                                z2 = z;
                                a67Var = u;
                                j5 = j;
                                j6 = j2;
                            }
                            oa4Var.C0(cneVar, a67Var3, cneVar, yn8Var2.b, j10, true);
                            a67Var2 = a67Var3;
                            j9 = j10;
                            j7 = X;
                            i2 = 2;
                            j8 = j7;
                            oa4Var = this;
                            oa4Var.b0 = oa4Var.x(a67Var2, j7, j9, j8, z2, i2);
                        } catch (Throwable th2) {
                            th = th2;
                            a67Var = a67Var3;
                            j3 = j10;
                            j4 = X;
                            oa4Var.b0 = oa4Var.x(a67Var, j4, j3, j4, z2, 2);
                            throw th;
                        }
                        X = oa4Var.X(a67Var, j6, oa4Var.z(), oa4Var.b0.e == 4);
                        z2 |= j2 != X;
                        yn8Var2 = oa4Var.b0;
                        a67Var3 = a67Var;
                        cneVar = yn8Var2.a;
                        j10 = j5;
                    }
                }
                z2 = z;
                a67Var2 = u;
                j7 = j2;
                j9 = j;
                i2 = 2;
                j8 = j7;
                oa4Var = this;
                oa4Var.b0 = oa4Var.x(a67Var2, j7, j9, j8, z2, i2);
            } catch (Throwable th3) {
                th = th3;
                z2 = z;
                a67Var = u;
                j4 = j2;
                j3 = j;
            }
        } catch (Throwable th4) {
            th = th4;
            z2 = z;
            a67Var = u;
            j3 = j;
        }
    }

    public final long X(a67 a67Var, long j, boolean z, boolean z2) {
        i07 i07Var;
        byte b;
        w0();
        boolean z3 = true;
        D0(false, true);
        if (z2 || this.b0.e == 3) {
            o0(2);
        }
        g07 g07Var = this.K.i;
        g07 g07Var2 = g07Var;
        while (g07Var2 != null && !a67Var.equals(g07Var2.g.a)) {
            g07Var2 = g07Var2.m;
        }
        if (z || g07Var != g07Var2 || (g07Var2 != null && g07Var2.p + j < 0)) {
            for (int i = 0; i < this.a.length; i++) {
                g(i);
            }
            this.x0 = -9223372036854775807L;
            if (g07Var2 != null) {
                while (true) {
                    i07Var = this.K;
                    if (i07Var.i == g07Var2) {
                        break;
                    }
                    i07Var.a();
                }
                i07Var.s(g07Var2);
                g07Var2.p = 1000000000000L;
                evh.q(!z());
                j(this.K.d().e(), new boolean[this.a.length]);
                a0(g07Var2);
            }
        }
        f();
        if (this.X) {
            for (wi9 wi9Var : this.a) {
                if (wi9Var.j() && ((b = wi9Var.a.b) == 2 || b == 4)) {
                    this.Y = true;
                    break;
                }
            }
        }
        i07 i07Var2 = this.K;
        if (g07Var2 != null) {
            i07Var2.s(g07Var2);
            if (!g07Var2.e) {
                g07Var2.g = g07Var2.g.b(j, -9223372036854775807L);
            } else if (g07Var2.f) {
                if (this.X) {
                    this.W.getClass();
                    if (!this.b0.a.p() && g07Var2.g.a.equals(this.b0.b)) {
                        long j2 = g07Var2.p + j;
                        boolean z4 = true;
                        for (wi9 wi9Var2 : this.a) {
                            if (wi9Var2.j()) {
                                ui0 d = wi9Var2.d(g07Var2);
                                z4 &= d != null && d.I(j2);
                            }
                        }
                        if (z4) {
                            ds6 ds6Var = g07Var2.a;
                            long j3 = this.b0.s;
                            g7a g7aVar = g7a.e;
                            if (ds6Var.k(j3, g7aVar) == g07Var2.a.k(j, g7aVar)) {
                                z3 = false;
                            }
                        }
                    }
                }
                j = g07Var2.a.m(j);
                g07Var2.a.n(j - this.x);
            }
            Q(j, z3);
            C();
        } else {
            i07Var2.b();
            Q(j, true);
        }
        t(false);
        this.h.j(2);
        return j;
    }

    public final void Y(yo8 yo8Var) {
        yo8Var.getClass();
        cpb cpbVar = this.h;
        if (yo8Var.e != this.r) {
            cpbVar.c(15, yo8Var).b();
            return;
        }
        synchronized (yo8Var) {
        }
        try {
            yo8Var.a.d(yo8Var.c, yo8Var.d);
            yo8Var.a(true);
            int i = this.b0.e;
            if (i == 3 || i == 2) {
                cpbVar.j(2);
            }
        } catch (Throwable th) {
            yo8Var.a(true);
            throw th;
        }
    }

    public final void Z(yo8 yo8Var) {
        Looper looper = yo8Var.e;
        if (looper.getThread().isAlive()) {
            this.I.a(looper, null).f(new wy3(this, yo8Var));
        } else {
            cdg.g("TAG", "Trying to send message on a dead thread.");
            yo8Var.a(false);
        }
    }

    @Override // kaf
    public final void a(long j, long j2, dt4 dt4Var, MediaFormat mediaFormat) {
        if (this.Y) {
            this.h.a(37).b();
        }
    }

    public final void a0(g07 g07Var) {
        for (int i = 0; i < this.a.length; i++) {
            g07Var.h[i] = true;
        }
    }

    public final void b(ja4 ja4Var, int i) {
        this.c0.a(1);
        n67 n67Var = this.L;
        if (i == -1) {
            i = n67Var.c.size();
        }
        u(n67Var.a(i, ja4Var.a, ja4Var.b), false);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0057, code lost:
    
        if (r7.a == 1) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b0(n10 n10Var, boolean z) {
        byte b;
        owa owaVar;
        oa4 oa4Var;
        gg3 gg3Var = this.d;
        if (!gg3Var.j.equals(n10Var)) {
            gg3Var.j = n10Var;
            if (gg3Var.g.A0 && Build.VERSION.SDK_INT >= 32 && (owaVar = gg3Var.i) != null && owaVar.b && (oa4Var = gg3Var.a) != null) {
                oa4Var.h.c(10, null).b();
            }
        }
        if (!z) {
            n10Var = null;
        }
        y10 y10Var = this.T;
        if (!Objects.equals(y10Var.d, n10Var)) {
            y10Var.d = n10Var;
            if (n10Var != null) {
                int i = n10Var.c;
                b = 3;
                switch (i) {
                    case 0:
                        cdg.g("AudioFocusManager", "Specify a proper usage in the audio attributes for audio focus handling. Using AUDIOFOCUS_GAIN by default.");
                        b = 1;
                        break;
                    case 1:
                    case 14:
                        b = 1;
                        break;
                    case 2:
                    case 4:
                        b = 2;
                        break;
                    case 3:
                        break;
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                    case 10:
                    case 12:
                    case 13:
                        break;
                    case 11:
                        break;
                    case 15:
                    default:
                        vs8.q(i, "Unidentified audio usage: ", "AudioFocusManager");
                        break;
                    case 16:
                        b = 4;
                        break;
                }
                y10Var.f = b;
                evh.e("Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.", b != 1 || b == 0);
            }
            b = 0;
            y10Var.f = b;
            evh.e("Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.", b != 1 || b == 0);
        }
        yn8 yn8Var = this.b0;
        boolean z2 = yn8Var.l;
        A0(y10Var.c(yn8Var.e, z2), yn8Var.n, yn8Var.m, z2);
    }

    public final void c() {
        for (wi9 wi9Var : this.a) {
            j3a j3aVar = this.X ? this.W : null;
            wi9Var.a.d(18, j3aVar);
            ui0 ui0Var = wi9Var.c;
            if (ui0Var != null) {
                ui0Var.d(18, j3aVar);
            }
        }
    }

    public final void c0(int i) {
        for (wi9 wi9Var : this.a) {
            ui0 ui0Var = wi9Var.a;
            byte b = ui0Var.b;
            if (b == 1 || b == 2) {
                ui0Var.d(10, Integer.valueOf(i));
                ui0 ui0Var2 = wi9Var.c;
                if (ui0Var2 != null) {
                    ui0Var2.d(10, Integer.valueOf(i));
                }
            }
        }
    }

    @Override // e07
    public final void d(f07 f07Var) {
        this.h.c(8, f07Var).b();
    }

    public final void d0(boolean z, qt2 qt2Var) {
        if (this.l0 != z) {
            this.l0 = z;
            if (!z) {
                for (wi9 wi9Var : this.a) {
                    wi9Var.n();
                }
            }
        }
        if (qt2Var != null) {
            qt2Var.e();
        }
    }

    public final boolean e() {
        if (this.S) {
            for (wi9 wi9Var : this.a) {
                if (wi9Var.g()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void e0(ha4 ha4Var) {
        for (wi9 wi9Var : this.a) {
            ui0 ui0Var = wi9Var.a;
            if (ui0Var.b == 4) {
                ui0Var.d(23, ha4Var);
                ui0 ui0Var2 = wi9Var.c;
                if (ui0Var2 != null) {
                    ui0Var2.d(23, ha4Var);
                }
            }
        }
    }

    public final void f() {
        ui0 ui0Var;
        if (this.S && e()) {
            for (wi9 wi9Var : this.a) {
                int c = wi9Var.c();
                we3 we3Var = this.y;
                if (wi9Var.g()) {
                    byte b = wi9Var.d;
                    byte b2 = 1;
                    boolean z = b == 5 || b == 2;
                    if (b != 5 && b != 3) {
                        b2 = 0;
                    }
                    if (z) {
                        try {
                            ui0Var = wi9Var.a;
                        } catch (RuntimeException e) {
                            cdg.e("RendererHolder", "Disable prewarming failed.", e);
                        }
                    } else {
                        ui0Var = wi9Var.c;
                        ui0Var.getClass();
                    }
                    wi9Var.a(ui0Var, we3Var);
                    try {
                        wi9Var.l(z);
                    } catch (RuntimeException e2) {
                        cdg.e("RendererHolder", "Reset prewarming failed.", e2);
                    }
                    wi9Var.d = b2;
                }
                this.o0 -= c - wi9Var.c();
            }
            this.x0 = -9223372036854775807L;
        }
    }

    public final void f0(ja4 ja4Var) {
        this.c0.a(1);
        int i = ja4Var.c;
        esa esaVar = ja4Var.b;
        ArrayList arrayList = ja4Var.a;
        if (i != -1) {
            this.p0 = new na4(new dp8(arrayList, esaVar), ja4Var.c, ja4Var.d);
        }
        n67 n67Var = this.L;
        ArrayList arrayList2 = n67Var.c;
        n67Var.f(0, arrayList2.size());
        u(n67Var.a(arrayList2.size(), arrayList, esaVar), false);
    }

    public final void g(int i) {
        wi9[] wi9VarArr = this.a;
        int c = wi9VarArr[i].c();
        wi9 wi9Var = wi9VarArr[i];
        ui0 ui0Var = wi9Var.a;
        we3 we3Var = this.y;
        wi9Var.a(ui0Var, we3Var);
        ui0 ui0Var2 = wi9Var.c;
        if (ui0Var2 != null) {
            byte b = wi9Var.d;
            boolean z = true;
            if (b != 5 && b != 1 && b != 3) {
                z = false;
            }
            wi9Var.a(ui0Var2, we3Var);
            wi9Var.l(false);
            if (z) {
                ui0 ui0Var3 = wi9Var.a;
                ui0Var2.getClass();
                ui0Var2.d(17, ui0Var3);
            }
        }
        wi9Var.d = (byte) 0;
        G(i, false);
        this.o0 -= c;
    }

    public final void g0(boolean z) {
        this.e0 = z;
        P();
        if (this.f0 && z()) {
            V(true);
            t(false);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:489:0x088a, code lost:
    
        if (r4 >= r5.c) goto L468;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x02f9, code lost:
    
        if (((long) ((r4.e() - r30.q0) / r30.y.j().a)) <= r18) goto L151;
     */
    /* JADX WARN: Removed duplicated region for block: B:202:0x04b4  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0547  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0563  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x091f  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x098f  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x099d  */
    /* JADX WARN: Removed duplicated region for block: B:382:0x09ac  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x09b7  */
    /* JADX WARN: Removed duplicated region for block: B:406:0x0798  */
    /* JADX WARN: Removed duplicated region for block: B:422:0x08db  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:476:0x084e  */
    /* JADX WARN: Removed duplicated region for block: B:480:0x0861  */
    /* JADX WARN: Removed duplicated region for block: B:486:0x0873  */
    /* JADX WARN: Removed duplicated region for block: B:488:0x0879  */
    /* JADX WARN: Removed duplicated region for block: B:490:0x0876  */
    /* JADX WARN: Removed duplicated region for block: B:492:0x0856  */
    /* JADX WARN: Removed duplicated region for block: B:499:0x08b4  */
    /* JADX WARN: Removed duplicated region for block: B:506:0x056f  */
    /* JADX WARN: Removed duplicated region for block: B:509:0x058e  */
    /* JADX WARN: Removed duplicated region for block: B:519:0x05cb  */
    /* JADX WARN: Removed duplicated region for block: B:556:0x0623  */
    /* JADX WARN: Removed duplicated region for block: B:560:0x062e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h() {
        long j;
        int i;
        boolean z;
        boolean z2;
        long j2;
        boolean z3;
        yn8 yn8Var;
        long j3;
        boolean z4;
        boolean z5;
        long j4;
        boolean z6;
        boolean z7;
        yn8 yn8Var2;
        int i2;
        byte b;
        long j5;
        h07 e;
        g07 g07Var;
        long j6;
        int i3;
        g07 d;
        g07 d2;
        byte b2;
        wi9[] wi9VarArr;
        i07 i07Var;
        boolean z8;
        g07 g07Var2;
        g07 g07Var3;
        int i4;
        g07 a;
        boolean z9;
        byte b3;
        int i5;
        int i6;
        int i7;
        boolean z10;
        g07[] g07VarArr;
        byte b4;
        g07 g07Var4;
        byte b5;
        byte b6;
        g07 c;
        g07 g07Var5;
        boolean z11;
        gxe gxeVar;
        long j7;
        boolean z12;
        this.I.getClass();
        long uptimeMillis = SystemClock.uptimeMillis();
        this.h.i(2);
        yn8 yn8Var3 = this.b0;
        int i8 = yn8Var3.e;
        if (i8 == 1 || i8 == 4) {
            return;
        }
        int i9 = 0;
        if (yn8Var3.a.p() || !this.L.l) {
            j = uptimeMillis;
            i = 5;
        } else {
            this.K.r(this.q0);
            i07 i07Var2 = this.K;
            g07 g07Var6 = i07Var2.l;
            if (g07Var6 == null || (!g07Var6.g.i && g07Var6.g() && i07Var2.l.g.e != -9223372036854775807L && i07Var2.n < 100)) {
                i07 i07Var3 = this.K;
                long j8 = this.q0;
                yn8 yn8Var4 = this.b0;
                j5 = -9223372036854775807L;
                g07 g07Var7 = i07Var3.l;
                if (g07Var7 == null) {
                    j = uptimeMillis;
                    e = i07Var3.h(yn8Var4.a, yn8Var4.b, yn8Var4.c, yn8Var4.s, -9223372036854775807L);
                } else {
                    j = uptimeMillis;
                    e = i07Var3.e(yn8Var4.a, g07Var7, j8);
                }
                if (e != null) {
                    i07 i07Var4 = this.K;
                    g07 g07Var8 = i07Var4.l;
                    long j9 = g07Var8 == null ? 1000000000000L : (g07Var8.p + g07Var8.g.e) - e.b;
                    int i10 = 0;
                    while (true) {
                        if (i10 >= i07Var4.q.size()) {
                            g07Var = null;
                            break;
                        }
                        h07 h07Var = ((g07) i07Var4.q.get(i10)).g;
                        long j10 = h07Var.e;
                        long j11 = e.e;
                        if ((j10 == -9223372036854775807L || j10 == j11) && h07Var.b == e.b && h07Var.a.equals(e.a)) {
                            g07Var = (g07) i07Var4.q.remove(i10);
                            break;
                        }
                        i10++;
                    }
                    if (g07Var == null) {
                        oa4 oa4Var = (oa4) i07Var4.e.b;
                        ui0[] ui0VarArr = oa4Var.b;
                        gg3 gg3Var = oa4Var.d;
                        ve3 ve3Var = oa4Var.f;
                        uo8 uo8Var = oa4Var.O;
                        ve3Var.getClass();
                        bl2 bl2Var = new bl2(ve3Var, uo8Var);
                        n67 n67Var = oa4Var.L;
                        gxe gxeVar2 = oa4Var.e;
                        oa4Var.w0.getClass();
                        g07Var = new g07(ui0VarArr, j9, gg3Var, bl2Var, n67Var, e, gxeVar2);
                    } else {
                        g07Var.g = e;
                        g07Var.p = j9;
                    }
                    g07 g07Var9 = i07Var4.l;
                    if (g07Var9 == null) {
                        i07Var4.i = g07Var;
                        Arrays.fill(i07Var4.j, g07Var);
                        Arrays.fill(i07Var4.k, g07Var);
                    } else if (g07Var != g07Var9.m) {
                        g07Var9.b();
                        g07Var9.m = g07Var;
                        g07Var9.c();
                    }
                    i07Var4.o = null;
                    i07Var4.l = g07Var;
                    i07Var4.n++;
                    i07Var4.q();
                    if (!g07Var.d) {
                        long j12 = e.b;
                        g07Var.d = true;
                        g07Var.a.r(this, j12);
                    } else if (g07Var.e) {
                        this.h.c(8, g07Var.a).b();
                    }
                    if (this.K.i == g07Var) {
                        Q(e.b, true);
                    }
                    t(false);
                }
            } else {
                j5 = -9223372036854775807L;
                j = uptimeMillis;
            }
            if (this.i0) {
                this.i0 = y(this.K.l);
                x0();
            } else {
                C();
            }
            i07 i07Var5 = this.K;
            long j13 = 10000000;
            if (!this.f0 && this.S && !this.y0 && !e() && (c = i07Var5.c()) != null && c == i07Var5.d() && (g07Var5 = c.m) != null && (z11 = g07Var5.e)) {
                evh.q(z11);
                if (((long) ((g07Var5.e() - this.q0) / this.y.j().a)) > 10000000) {
                    j6 = 10000000;
                    i3 = 0;
                } else {
                    int i11 = 0;
                    while (true) {
                        g07[] g07VarArr2 = i07Var5.k;
                        if (i11 >= g07VarArr2.length) {
                            break;
                        }
                        g07 g07Var10 = g07VarArr2[i11];
                        g07Var10.getClass();
                        g07VarArr2[i11] = g07Var10.m;
                        i07Var5.q();
                        i11++;
                    }
                    wi9[] wi9VarArr2 = this.a;
                    i9 = 0;
                    g07 c2 = i07Var5.c();
                    if (c2 != null) {
                        gxe gxeVar3 = c2.o;
                        boolean z13 = false;
                        while (i9 < wi9VarArr2.length) {
                            if (gxeVar3.r(i9)) {
                                wi9 wi9Var = wi9VarArr2[i9];
                                if (wi9Var.c == null || wi9Var.g()) {
                                    gxeVar = gxeVar3;
                                    j7 = j13;
                                    z12 = false;
                                } else {
                                    wi9 wi9Var2 = wi9VarArr2[i9];
                                    evh.q(!wi9Var2.g());
                                    if (wi9.k(wi9Var2.a)) {
                                        wi9Var2.d = (byte) 4;
                                    } else {
                                        ui0 ui0Var = wi9Var2.c;
                                        if (ui0Var != null && ui0Var.n != 0) {
                                            wi9Var2.d = (byte) 5;
                                        } else if (wi9Var2.d == 0) {
                                            wi9Var2.d = (byte) 2;
                                        } else {
                                            wi9Var2.d = (byte) 3;
                                        }
                                    }
                                    gxeVar = gxeVar3;
                                    j7 = j13;
                                    z12 = false;
                                    i(c2, i9, false, c2.e());
                                }
                            } else {
                                gxeVar = gxeVar3;
                                j7 = j13;
                                z12 = z13;
                            }
                            i9++;
                            z13 = z12;
                            gxeVar3 = gxeVar;
                            j13 = j7;
                        }
                        j6 = j13;
                        boolean z14 = z13;
                        i3 = z14;
                        if (e()) {
                            this.x0 = c2.a.q();
                            i3 = z14;
                            if (!c2.g()) {
                                i07Var5.s(c2);
                                t(z14);
                                C();
                                i3 = z14;
                            }
                        }
                    }
                }
                boolean z15 = this.S;
                wi9[] wi9VarArr3 = this.a;
                i07 i07Var6 = this.K;
                d = i07Var6.d();
                if (d != null) {
                    if (d.m != null && !this.f0) {
                        g07 d3 = i07Var6.d();
                        if (d3.e) {
                            wi9[] wi9VarArr4 = this.a;
                            int length = wi9VarArr4.length;
                            int i12 = i3;
                            while (true) {
                                if (i12 < length) {
                                    wi9 wi9Var3 = wi9VarArr4[i12];
                                    if (!wi9Var3.e(d3, wi9Var3.a) || !wi9Var3.e(d3, wi9Var3.c)) {
                                        break;
                                    } else {
                                        i12++;
                                    }
                                } else if (!e() || i07Var6.c() != i07Var6.d()) {
                                    g07 g07Var11 = d.m;
                                    if (g07Var11.e || this.q0 >= g07Var11.e()) {
                                        boolean z16 = d.m.e;
                                        if (z16) {
                                            evh.q(z16);
                                        }
                                        gxe gxeVar4 = d.o;
                                        int i13 = i3;
                                        while (true) {
                                            g07VarArr = i07Var6.j;
                                            if (i13 >= g07VarArr.length) {
                                                break;
                                            }
                                            g07[] g07VarArr3 = i07Var6.k;
                                            g07 g07Var12 = g07VarArr3[i13];
                                            g07 g07Var13 = g07VarArr[i13];
                                            if (g07Var12 == g07Var13) {
                                                g07Var13.getClass();
                                                g07VarArr3[i13] = g07Var13.m;
                                            }
                                            g07 g07Var14 = g07VarArr[i13];
                                            g07Var14.getClass();
                                            g07VarArr[i13] = g07Var14.m;
                                            i07Var6.q();
                                            g07VarArr[i13].getClass();
                                            i13++;
                                        }
                                        g07 g07Var15 = g07VarArr[i3];
                                        g07Var15.getClass();
                                        gxe gxeVar5 = g07Var15.o;
                                        cne cneVar = this.b0.a;
                                        long j14 = j5;
                                        C0(cneVar, g07Var15.g.a, cneVar, d.g.a, -9223372036854775807L, false);
                                        if (g07Var15.e && ((z15 && this.x0 != j14) || g07Var15.a.q() != j14)) {
                                            this.x0 = j14;
                                            boolean z17 = z15 && !this.y0;
                                            if (z17) {
                                                int i14 = 0;
                                                while (true) {
                                                    if (i14 >= wi9VarArr3.length) {
                                                        break;
                                                    }
                                                    boolean r = gxeVar5.r(i14);
                                                    ra4[] ra4VarArr = (ra4[]) gxeVar5.d;
                                                    if (r && wi9VarArr3[i14].a.b != -2 && !sm7.a(ra4VarArr[i14].n().t, ra4VarArr[i14].n().l) && !wi9VarArr3[i14].g()) {
                                                        z17 = false;
                                                        break;
                                                    }
                                                    i14++;
                                                }
                                            }
                                            if (!z17) {
                                                long e2 = g07Var15.e();
                                                int length2 = wi9VarArr3.length;
                                                int i15 = 0;
                                                while (i15 < length2) {
                                                    wi9 wi9Var4 = wi9VarArr3[i15];
                                                    ui0 ui0Var2 = wi9Var4.c;
                                                    ui0 ui0Var3 = wi9Var4.a;
                                                    if (wi9.k(ui0Var3) && (b6 = wi9Var4.d) != 5 && b6 != 2) {
                                                        wi9.o(ui0Var3, e2);
                                                    }
                                                    if (ui0Var2 == null || ui0Var2.n == 0 || (b5 = wi9Var4.d) == 4 || b5 == 3) {
                                                        g07Var4 = g07Var15;
                                                    } else {
                                                        g07Var4 = g07Var15;
                                                        wi9.o(ui0Var2, e2);
                                                    }
                                                    i15++;
                                                    g07Var15 = g07Var4;
                                                }
                                                g07 g07Var16 = g07Var15;
                                                if (!g07Var16.g()) {
                                                    i07Var6.s(g07Var16);
                                                    t(false);
                                                    C();
                                                }
                                            }
                                        }
                                        for (wi9 wi9Var5 : wi9VarArr3) {
                                            long e3 = g07Var15.e();
                                            ui0 ui0Var4 = wi9Var5.a;
                                            int i16 = wi9Var5.b;
                                            boolean r2 = gxeVar4.r(i16);
                                            boolean r3 = gxeVar5.r(i16);
                                            ui0 ui0Var5 = wi9Var5.c;
                                            if (ui0Var5 == null || (b4 = wi9Var5.d) == 4 || b4 == 3 || (b4 == 0 && wi9.k(ui0Var4))) {
                                                ui0Var5 = ui0Var4;
                                            }
                                            if (r2 && !ui0Var5.H) {
                                                boolean z18 = ui0Var4.b == -2;
                                                vi9 vi9Var = ((vi9[]) gxeVar4.c)[i16];
                                                vi9 vi9Var2 = ((vi9[]) gxeVar5.c)[i16];
                                                if (!r3 || !Objects.equals(vi9Var2, vi9Var) || z18 || wi9Var5.g()) {
                                                    wi9.o(ui0Var5, e3);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else if (d.g.i || this.f0) {
                        for (wi9 wi9Var6 : wi9VarArr3) {
                            if (wi9Var6.i(d)) {
                                ui0 d4 = wi9Var6.d(d);
                                d4.getClass();
                                if (d4.k()) {
                                    long j15 = d.g.e;
                                    long j16 = (j15 == j5 || j15 == Long.MIN_VALUE) ? j5 : j15 + d.p;
                                    ui0 d5 = wi9Var6.d(d);
                                    d5.getClass();
                                    wi9.o(d5, j16);
                                }
                            }
                        }
                    }
                }
                i07 i07Var7 = this.K;
                d2 = i07Var7.d();
                if (d2 != null && i07Var7.i != d2) {
                    for (i7 = 0; i7 < this.a.length; i7++) {
                        if (!d2.h[i7]) {
                            g07 d6 = i07Var7.d();
                            gxe gxeVar6 = d6.o;
                            wi9[] wi9VarArr5 = this.a;
                            boolean z19 = true;
                            for (wi9 wi9Var7 : wi9VarArr5) {
                                int c3 = wi9Var7.c();
                                we3 we3Var = this.y;
                                int m = wi9Var7.m(wi9Var7.a, d6, gxeVar6, we3Var);
                                int m2 = wi9Var7.m(wi9Var7.c, d6, gxeVar6, we3Var);
                                if (m == 1) {
                                    m = m2;
                                }
                                if ((m & 2) != 0 && (z10 = this.n0) && z10) {
                                    this.n0 = false;
                                    if (this.b0.p) {
                                        this.h.j(2);
                                    }
                                }
                                this.o0 -= c3 - wi9Var7.c();
                                z19 &= (m & 1) != 0;
                            }
                            if (z19) {
                                for (int i17 = 0; i17 < wi9VarArr5.length; i17++) {
                                    if (gxeVar6.r(i17) && !wi9VarArr5[i17].i(d6)) {
                                        i(d6, i17, false, d6.e());
                                    }
                                }
                            }
                            b2 = 3;
                            if (z19) {
                                a0(i07Var7.d());
                            }
                            wi9VarArr = this.a;
                            i07Var = this.K;
                            z8 = false;
                            loop9: while (s0() && !this.f0 && (g07Var2 = i07Var.i) != null && (g07Var3 = g07Var2.m) != null && this.q0 >= g07Var3.e()) {
                                for (i4 = 0; i4 < this.a.length; i4++) {
                                    if (!g07Var3.h[i4]) {
                                        break loop9;
                                    }
                                }
                                if (z8) {
                                    E(-1);
                                }
                                this.y0 = false;
                                a = i07Var.a();
                                a.getClass();
                                if (this.b0.b.a.equals(a.g.a.a)) {
                                    a67 a67Var = this.b0.b;
                                    if (a67Var.b == -1) {
                                        a67 a67Var2 = a.g.a;
                                        if (a67Var2.b == -1 && a67Var.e != a67Var2.e) {
                                            z9 = true;
                                            h07 h07Var2 = a.g;
                                            a67 a67Var3 = h07Var2.a;
                                            boolean z20 = z9;
                                            long j17 = h07Var2.b;
                                            b3 = b2;
                                            this.b0 = x(a67Var3, j17, h07Var2.d, j17, !z20, 0);
                                            P();
                                            B0();
                                            for (i5 = 0; i5 < wi9VarArr.length; i5++) {
                                                if ((!this.S ? false : this.a[i5].g()) && a == i07Var.k[i5]) {
                                                    wi9 wi9Var8 = wi9VarArr[i5];
                                                    byte b7 = wi9Var8.d;
                                                    if (b7 == 4 || b7 == 5) {
                                                        boolean z21 = b7 == 5;
                                                        ui0 ui0Var6 = wi9Var8.a;
                                                        ui0 ui0Var7 = wi9Var8.c;
                                                        if (z21) {
                                                            ui0Var7.getClass();
                                                            ui0Var7.d(17, ui0Var6);
                                                        } else {
                                                            ui0Var7.getClass();
                                                            ui0Var6.d(17, ui0Var7);
                                                        }
                                                        wi9Var8.d = wi9Var8.d == 5 ? (byte) 0 : (byte) 1;
                                                    } else if (b7 == 2) {
                                                        wi9Var8.d = (byte) 0;
                                                    } else if (b7 == b3) {
                                                        wi9Var8.d = (byte) 1;
                                                    }
                                                }
                                            }
                                            if (this.b0.e == b3) {
                                                u0();
                                            }
                                            gxe gxeVar7 = i07Var.i.o;
                                            for (i6 = 0; i6 < wi9VarArr.length; i6++) {
                                                if (gxeVar7.r(i6)) {
                                                    wi9 wi9Var9 = wi9VarArr[i6];
                                                    ui0 ui0Var8 = wi9Var9.c;
                                                    ui0 ui0Var9 = wi9Var9.a;
                                                    if (wi9.k(ui0Var9)) {
                                                        ui0Var9.f();
                                                    } else if (ui0Var8 != null && ui0Var8.n != 0) {
                                                        ui0Var8.f();
                                                    }
                                                }
                                            }
                                            b2 = b3;
                                            z8 = true;
                                        }
                                    }
                                }
                                z9 = false;
                                h07 h07Var22 = a.g;
                                a67 a67Var32 = h07Var22.a;
                                boolean z202 = z9;
                                long j172 = h07Var22.b;
                                b3 = b2;
                                this.b0 = x(a67Var32, j172, h07Var22.d, j172, !z202, 0);
                                P();
                                B0();
                                while (i5 < wi9VarArr.length) {
                                }
                                if (this.b0.e == b3) {
                                }
                                gxe gxeVar72 = i07Var.i.o;
                                while (i6 < wi9VarArr.length) {
                                }
                                b2 = b3;
                                z8 = true;
                            }
                            i = 5;
                            this.w0.getClass();
                        }
                    }
                }
                b2 = 3;
                wi9VarArr = this.a;
                i07Var = this.K;
                z8 = false;
                loop9: while (s0()) {
                    while (i4 < this.a.length) {
                    }
                    if (z8) {
                    }
                    this.y0 = false;
                    a = i07Var.a();
                    a.getClass();
                    if (this.b0.b.a.equals(a.g.a.a)) {
                    }
                    z9 = false;
                    h07 h07Var222 = a.g;
                    a67 a67Var322 = h07Var222.a;
                    boolean z2022 = z9;
                    long j1722 = h07Var222.b;
                    b3 = b2;
                    this.b0 = x(a67Var322, j1722, h07Var222.d, j1722, !z2022, 0);
                    P();
                    B0();
                    while (i5 < wi9VarArr.length) {
                    }
                    if (this.b0.e == b3) {
                    }
                    gxe gxeVar722 = i07Var.i.o;
                    while (i6 < wi9VarArr.length) {
                    }
                    b2 = b3;
                    z8 = true;
                }
                i = 5;
                this.w0.getClass();
            }
            j6 = 10000000;
            i3 = i9;
            boolean z152 = this.S;
            wi9[] wi9VarArr32 = this.a;
            i07 i07Var62 = this.K;
            d = i07Var62.d();
            if (d != null) {
            }
            i07 i07Var72 = this.K;
            d2 = i07Var72.d();
            if (d2 != null) {
                while (i7 < this.a.length) {
                }
            }
            b2 = 3;
            wi9VarArr = this.a;
            i07Var = this.K;
            z8 = false;
            loop9: while (s0()) {
            }
            i = 5;
            this.w0.getClass();
        }
        g07 g07Var17 = this.K.i;
        long j18 = j;
        if (g07Var17 == null) {
            U(j18);
            return;
        }
        Trace.beginSection("doSomeWork");
        B0();
        if (g07Var17.e) {
            this.I.getClass();
            this.r0 = t7f.X(SystemClock.elapsedRealtime());
            g07Var17.a.n(this.b0.s - this.x);
            int i18 = 0;
            boolean z22 = false;
            z = true;
            z2 = true;
            while (true) {
                wi9[] wi9VarArr6 = this.a;
                if (i18 >= wi9VarArr6.length) {
                    break;
                }
                wi9 wi9Var10 = wi9VarArr6[i18];
                if (wi9Var10.c() == 0) {
                    G(i18, false);
                } else {
                    long j19 = this.q0;
                    long j20 = this.r0;
                    ui0 ui0Var10 = wi9Var10.c;
                    ui0 ui0Var11 = wi9Var10.a;
                    if (wi9.k(ui0Var11)) {
                        ui0Var11.B(j19, j20);
                    }
                    if (ui0Var10 != null && ui0Var10.n != 0) {
                        ui0Var10.B(j19, j20);
                    }
                    boolean z23 = z2 && wi9Var10.f();
                    boolean z24 = (this.Y && wi9Var10.j() && ((b = wi9Var10.a.b) == 2 || b == 4) && !wi9Var10.f()) ? true : z22;
                    ui0 d7 = wi9Var10.d(g07Var17);
                    boolean z25 = d7 == null || d7.k() || d7.m() || d7.l();
                    G(i18, z25);
                    z = z && z25;
                    if (!z25) {
                        F(i18);
                    }
                    z22 = z24;
                    z2 = z23;
                }
                i18++;
            }
            if (this.Y && !z22 && !this.h.a.hasMessages(37)) {
                this.h.a(37).b();
            }
        } else {
            g07Var17.a.l();
            z = true;
            z2 = true;
        }
        long j21 = g07Var17.g.e;
        if (z2 && g07Var17.e) {
            j2 = -9223372036854775807L;
            if (j21 == -9223372036854775807L || j21 <= this.b0.s) {
                z3 = true;
                if (z3 && this.f0) {
                    this.f0 = false;
                    int i19 = this.b0.n;
                    this.c0.a(0);
                    A0(this.T.c(this.b0.e, false), i19, i, false);
                }
                if (z3 || !g07Var17.g.i) {
                    yn8Var = this.b0;
                    if (yn8Var.e != 2) {
                        i07 i07Var8 = this.K;
                        if (this.o0 == 0) {
                            z6 = B();
                            j3 = j2;
                        } else {
                            if (z) {
                                if (yn8Var.g) {
                                    g07 g07Var18 = i07Var8.i;
                                    long j22 = t0(yn8Var.a, g07Var18.g.a) ? this.M.h : j2;
                                    g07 g07Var19 = i07Var8.l;
                                    boolean z26 = g07Var19.g() && g07Var19.g.i;
                                    boolean z27 = g07Var19.g.a.c() && !g07Var19.e;
                                    if (!z26 && !z27) {
                                        long n = n(g07Var19.d());
                                        ve3 ve3Var2 = this.f;
                                        uo8 uo8Var2 = this.O;
                                        cne cneVar2 = this.b0.a;
                                        a67 a67Var4 = g07Var18.g.a;
                                        float f = this.y.j().a;
                                        j3 = j2;
                                        boolean z28 = this.b0.l;
                                        boolean z29 = this.g0;
                                        ve3Var2.getClass();
                                        long j23 = j22;
                                        iz6 iz6Var = cneVar2.m(cneVar2.g(a67Var4.a, ve3Var2.b).c, ve3Var2.a, 0L).b.b;
                                        if (iz6Var != null) {
                                            String scheme = iz6Var.a.getScheme();
                                            if (TextUtils.isEmpty(scheme) || ve3.r.contains(scheme)) {
                                                z5 = true;
                                                long J = t7f.J(n, f);
                                                j4 = !z29 ? z5 ? ve3Var2.k : ve3Var2.j : z5 ? ve3Var2.i : ve3Var2.h;
                                                if (j23 != j3) {
                                                    j4 = Math.min(j23 / 2, j4);
                                                }
                                                if (j4 > 0 && J < j4) {
                                                    if (!(!z5 ? ve3Var2.m : false)) {
                                                        int b8 = ve3Var2.b(uo8Var2);
                                                        ue3 ue3Var = (ue3) ve3Var2.p.get(uo8Var2);
                                                        ue3Var.getClass();
                                                    }
                                                }
                                                z6 = true;
                                            }
                                        }
                                        z5 = false;
                                        long J2 = t7f.J(n, f);
                                        if (!z29) {
                                        }
                                        if (j23 != j3) {
                                        }
                                        if (j4 > 0) {
                                            if (!(!z5 ? ve3Var2.m : false)) {
                                            }
                                        }
                                        z6 = true;
                                    }
                                }
                                j3 = j2;
                                z6 = true;
                            } else {
                                j3 = j2;
                            }
                            z6 = false;
                        }
                        if (z6) {
                            o0(3);
                            this.u0 = null;
                            if (s0()) {
                                D0(false, false);
                                we3 we3Var2 = this.y;
                                z4 = true;
                                we3Var2.b = true;
                                ((rg2) we3Var2.c).b();
                                u0();
                                if (this.b0.e == 2) {
                                    int i20 = 0;
                                    while (true) {
                                        wi9[] wi9VarArr7 = this.a;
                                        if (i20 >= wi9VarArr7.length) {
                                            break;
                                        }
                                        if (wi9VarArr7[i20].i(g07Var17)) {
                                            F(i20);
                                        }
                                        i20++;
                                    }
                                    yn8 yn8Var5 = this.b0;
                                    if (!yn8Var5.g && yn8Var5.r < 500000 && y(this.K.l) && s0()) {
                                        long j24 = this.v0;
                                        apb apbVar = this.I;
                                        if (j24 == -9223372036854775807L) {
                                            apbVar.getClass();
                                            this.v0 = SystemClock.elapsedRealtime();
                                        } else {
                                            apbVar.getClass();
                                            if (SystemClock.elapsedRealtime() - this.v0 >= 4000) {
                                                throw new dmb(0, 4000);
                                            }
                                        }
                                        boolean z30 = (s0() || this.b0.e != 3) ? false : z4;
                                        z7 = (!this.n0 && this.m0 && z30) ? z4 : false;
                                        yn8Var2 = this.b0;
                                        if (yn8Var2.p != z7) {
                                            yn8Var2 = yn8Var2.i(z7);
                                            this.b0 = yn8Var2;
                                        }
                                        this.m0 = false;
                                        if (!z7 && (i2 = yn8Var2.e) != 4 && (z30 || i2 == 2 || (i2 == 3 && this.o0 != 0))) {
                                            U(j18);
                                        }
                                        Trace.endSection();
                                    }
                                }
                                this.v0 = -9223372036854775807L;
                                if (s0()) {
                                }
                                if (!this.n0) {
                                }
                                yn8Var2 = this.b0;
                                if (yn8Var2.p != z7) {
                                }
                                this.m0 = false;
                                if (!z7) {
                                    U(j18);
                                }
                                Trace.endSection();
                            }
                        }
                    } else {
                        j3 = j2;
                    }
                    z4 = true;
                    if (this.b0.e == 3 && (this.o0 != 0 ? !z : !B())) {
                        D0(s0(), false);
                        o0(2);
                        if (this.g0) {
                            for (g07 g07Var20 = this.K.i; g07Var20 != null; g07Var20 = g07Var20.m) {
                                for (ra4 ra4Var : (ra4[]) g07Var20.o.d) {
                                    if (ra4Var != null) {
                                        ra4Var.t();
                                    }
                                }
                            }
                            te3 te3Var = this.M;
                            long j25 = te3Var.h;
                            if (j25 != j3) {
                                long j26 = j25 + te3Var.b;
                                te3Var.h = j26;
                                long j27 = te3Var.g;
                                if (j27 != j3 && j26 > j27) {
                                    te3Var.h = j27;
                                }
                                te3Var.l = j3;
                            }
                        }
                        w0();
                    }
                    if (this.b0.e == 2) {
                    }
                    this.v0 = -9223372036854775807L;
                    if (s0()) {
                    }
                    if (!this.n0) {
                    }
                    yn8Var2 = this.b0;
                    if (yn8Var2.p != z7) {
                    }
                    this.m0 = false;
                    if (!z7) {
                    }
                    Trace.endSection();
                }
                o0(4);
                w0();
                z4 = true;
                if (this.b0.e == 2) {
                }
                this.v0 = -9223372036854775807L;
                if (s0()) {
                }
                if (!this.n0) {
                }
                yn8Var2 = this.b0;
                if (yn8Var2.p != z7) {
                }
                this.m0 = false;
                if (!z7) {
                }
                Trace.endSection();
            }
        } else {
            j2 = -9223372036854775807L;
        }
        z3 = false;
        if (z3) {
            this.f0 = false;
            int i192 = this.b0.n;
            this.c0.a(0);
            A0(this.T.c(this.b0.e, false), i192, i, false);
        }
        if (z3) {
        }
        yn8Var = this.b0;
        if (yn8Var.e != 2) {
        }
        z4 = true;
        if (this.b0.e == 3) {
            D0(s0(), false);
            o0(2);
            if (this.g0) {
            }
            w0();
        }
        if (this.b0.e == 2) {
        }
        this.v0 = -9223372036854775807L;
        if (s0()) {
        }
        if (!this.n0) {
        }
        yn8Var2 = this.b0;
        if (yn8Var2.p != z7) {
        }
        this.m0 = false;
        if (!z7) {
        }
        Trace.endSection();
    }

    public final void h0(zn8 zn8Var) {
        this.h.i(16);
        we3 we3Var = this.y;
        we3Var.c(zn8Var);
        zn8 j = we3Var.j();
        w(j, j.a, true, true);
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        cpb cpbVar;
        int i;
        g07 g07Var;
        a67 a67Var;
        int i2;
        try {
            switch (message.what) {
                case 1:
                    boolean z = message.arg1 != 0;
                    int i3 = message.arg2;
                    this.c0.a(1);
                    A0(this.T.c(this.b0.e, z), i3 >> 4, i3 & 15, z);
                    break;
                case 2:
                    h();
                    break;
                case 3:
                    W((na4) message.obj);
                    break;
                case 4:
                    h0((zn8) message.obj);
                    break;
                case 5:
                    this.V = (g7a) message.obj;
                    break;
                case 6:
                    v0(false, true);
                    break;
                case 7:
                    K((qt2) message.obj);
                    return true;
                case 8:
                    v((f07) message.obj);
                    break;
                case 9:
                    r((f07) message.obj);
                    break;
                case 10:
                    this.d.i((fxe) message.obj);
                    N();
                    break;
                case 11:
                    j0(message.arg1);
                    break;
                case 12:
                    m0(message.arg1 != 0);
                    break;
                case 13:
                    d0(message.arg1 != 0, (qt2) message.obj);
                    break;
                case 14:
                    Y((yo8) message.obj);
                    break;
                case 15:
                    Z((yo8) message.obj);
                    break;
                case 16:
                    zn8 zn8Var = (zn8) message.obj;
                    w(zn8Var, zn8Var.a, true, false);
                    break;
                case 17:
                    f0((ja4) message.obj);
                    break;
                case 18:
                    b((ja4) message.obj, message.arg1);
                    break;
                case 19:
                    I((ka4) message.obj);
                    break;
                case 20:
                    M(message.arg1, message.arg2, (esa) message.obj);
                    break;
                case 21:
                    n0((esa) message.obj);
                    break;
                case 22:
                    H();
                    break;
                case 23:
                    g0(message.arg1 != 0);
                    break;
                case 24:
                    this.U = message.arg1 != 0;
                    break;
                case 25:
                    N();
                    V(true);
                    break;
                case 26:
                    N();
                    V(true);
                    break;
                case 27:
                    z0((List) message.obj, message.arg1, message.arg2);
                    break;
                case 28:
                    i0((p94) message.obj);
                    break;
                case 29:
                    J();
                    break;
                case yv7.S /* 30 */:
                    Pair pair = (Pair) message.obj;
                    q0(pair.first, (qt2) pair.second);
                    break;
                case 31:
                    b0((n10) message.obj, message.arg1 != 0);
                    break;
                case 32:
                    r0(((Float) message.obj).floatValue());
                    break;
                case 33:
                    o(message.arg1);
                    break;
                case 34:
                    q();
                    break;
                case 35:
                    p0((kaf) message.obj);
                    break;
                case 36:
                    k0(((Boolean) message.obj).booleanValue());
                    break;
                case 37:
                    this.Y = false;
                    na4 na4Var = this.Z;
                    if (na4Var != null) {
                        W(na4Var);
                        this.Z = null;
                        break;
                    }
                    break;
                case 38:
                    l0((j3a) message.obj);
                    break;
                case 39:
                    e0((ha4) message.obj);
                    break;
                case 40:
                    c0(message.arg1);
                    break;
                default:
                    return false;
            }
        } catch (c78 e) {
            boolean z2 = e.a;
            byte b = e.b;
            if (b == 1) {
                i2 = z2 ? 3001 : 3003;
            } else {
                if (b == 4) {
                    i2 = z2 ? 3002 : 3004;
                }
                s(e, r3);
            }
            r3 = i2;
            s(e, r3);
        } catch (RuntimeException e2) {
            n94 n94Var = new n94(2, e2, ((e2 instanceof IllegalStateException) || (e2 instanceof IllegalArgumentException)) ? 1004 : 1000);
            cdg.e("ExoPlayerImplInternal", "Playback error", n94Var);
            v0(true, false);
            this.b0 = this.b0.f(n94Var);
        } catch (jj0 e3) {
            s(e3, 1002);
        } catch (k93 e4) {
            s(e4, e4.a);
        } catch (n94 e5) {
            e = e5;
            byte b2 = e.d;
            i07 i07Var = this.K;
            if (b2 == 1 && e.r == null) {
                wi9 wi9Var = this.a[e.f];
                g07 g07Var2 = i07Var.i;
                while (true) {
                    if (g07Var2 == null) {
                        g07Var2 = i07Var.d();
                        break;
                    }
                    if (wi9Var.i(g07Var2)) {
                        break;
                    }
                    g07Var2 = g07Var2.m;
                }
                if (g07Var2 != null) {
                    e = e.a(g07Var2.g.a);
                }
            }
            int i4 = e.f;
            byte b3 = e.d;
            cpb cpbVar2 = this.h;
            if (b3 == 1 && (a67Var = e.r) != null && A(i4, a67Var)) {
                this.y0 = true;
                f();
                g07 k = i07Var.k(i4);
                g07 g07Var3 = i07Var.i;
                if (g07Var3 != k) {
                    while (g07Var3 != null) {
                        g07 g07Var4 = g07Var3.m;
                        if (g07Var4 == k) {
                            break;
                        }
                        g07Var3 = g07Var4;
                    }
                }
                i07Var.s(g07Var3);
                if (this.b0.e != 4) {
                    C();
                    cpbVar2.j(2);
                }
            } else {
                n94 n94Var2 = this.u0;
                if (n94Var2 != null) {
                    n94Var2.addSuppressed(e);
                    e = this.u0;
                }
                if (e.d != 1 || i07Var.i == i07Var.f()) {
                    cpbVar = cpbVar2;
                } else {
                    g07 g07Var5 = i07Var.i;
                    while (true) {
                        if (g07Var5 == null) {
                            g07Var5 = i07Var.d();
                            break;
                        }
                        if (g07Var5.g.a.equals(e.r)) {
                            break;
                        }
                        g07Var5 = g07Var5.m;
                    }
                    while (true) {
                        g07Var = i07Var.i;
                        if (g07Var == g07Var5) {
                            break;
                        }
                        i07Var.a();
                    }
                    evh.k(g07Var);
                    E(message.what);
                    h07 h07Var = g07Var.g;
                    a67 a67Var2 = h07Var.a;
                    long j = h07Var.b;
                    cpbVar = cpbVar2;
                    this.b0 = x(a67Var2, j, h07Var.d, j, true, 0);
                }
                if (e.s && (this.u0 == null || (i = e.a) == 5004 || i == 5003)) {
                    cdg.h("ExoPlayerImplInternal", "Recoverable renderer error", e);
                    if (this.u0 == null) {
                        this.u0 = e;
                    }
                    bpb c = cpbVar.c(25, e);
                    Handler handler = cpbVar.a;
                    Message message2 = c.a;
                    message2.getClass();
                    handler.sendMessageAtFrontOfQueue(message2);
                    c.a();
                } else {
                    cdg.e("ExoPlayerImplInternal", "Playback error", e);
                    v0(true, false);
                    this.b0 = this.b0.f(e);
                }
            }
        } catch (xu3 e6) {
            s(e6, e6.a);
        } catch (IOException e7) {
            s(e7, 2000);
        }
        E(message.what);
        return true;
    }

    public final void i(g07 g07Var, int i, boolean z, long j) {
        wi9 wi9Var = this.a[i];
        boolean j2 = wi9Var.j();
        ui0 ui0Var = wi9Var.a;
        if (j2) {
            return;
        }
        boolean z2 = g07Var == this.K.i;
        gxe gxeVar = g07Var.o;
        vi9 vi9Var = ((vi9[]) gxeVar.c)[i];
        ra4 ra4Var = ((ra4[]) gxeVar.d)[i];
        boolean z3 = s0() && this.b0.e == 3;
        boolean z4 = !z && z3;
        this.o0++;
        f1a f1aVar = g07Var.c[i];
        long j3 = g07Var.p;
        a67 a67Var = g07Var.g.a;
        ui0 ui0Var2 = wi9Var.c;
        int length = ra4Var != null ? ra4Var.length() : 0;
        dt4[] dt4VarArr = new dt4[length];
        for (int i2 = 0; i2 < length; i2++) {
            ra4Var.getClass();
            dt4VarArr[i2] = ra4Var.i(i2);
        }
        byte b = wi9Var.d;
        we3 we3Var = this.y;
        if (b == 0 || b == 2 || b == 5) {
            wi9Var.e = true;
            evh.q(ui0Var.n == 0);
            ui0Var.d = vi9Var;
            ui0Var.K = a67Var;
            ui0Var.n = (byte) 1;
            ui0Var.q(z4, z2);
            ui0Var.C(dt4VarArr, f1aVar, j, j3, a67Var);
            ui0Var.D(j, z4, true);
            we3Var.f(ui0Var);
        } else {
            wi9Var.f = true;
            ui0Var2.getClass();
            evh.q(ui0Var2.n == 0);
            ui0Var2.d = vi9Var;
            ui0Var2.K = a67Var;
            ui0Var2.n = (byte) 1;
            ui0Var2.q(z4, z2);
            ui0Var2.C(dt4VarArr, f1aVar, j, j3, a67Var);
            ui0Var2.D(j, z4, true);
            we3Var.f(ui0Var2);
        }
        ia4 ia4Var = new ia4(this);
        ui0 d = wi9Var.d(g07Var);
        d.getClass();
        d.d(11, ia4Var);
        if (z3 && z2) {
            wi9Var.p();
        }
    }

    public final void i0(p94 p94Var) {
        this.w0 = p94Var;
        cne cneVar = this.b0.a;
        i07 i07Var = this.K;
        i07Var.getClass();
        p94Var.getClass();
        if (i07Var.q.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < i07Var.q.size(); i++) {
            ((g07) i07Var.q.get(i)).i();
        }
        i07Var.q = arrayList;
        i07Var.m = null;
        i07Var.p();
    }

    public final void j(long j, boolean[] zArr) {
        wi9[] wi9VarArr;
        oa4 oa4Var;
        long j2;
        evh.q(!z());
        g07 d = this.K.d();
        gxe gxeVar = d.o;
        int i = 0;
        while (true) {
            wi9VarArr = this.a;
            if (i >= wi9VarArr.length) {
                break;
            }
            if (!gxeVar.r(i)) {
                wi9VarArr[i].n();
            }
            i++;
        }
        int i2 = 0;
        while (i2 < wi9VarArr.length) {
            if (!gxeVar.r(i2) || wi9VarArr[i2].i(d)) {
                oa4Var = this;
                j2 = j;
            } else {
                oa4Var = this;
                j2 = j;
                oa4Var.i(d, i2, zArr[i2], j2);
            }
            i2++;
            this = oa4Var;
            j = j2;
        }
    }

    public final void j0(int i) {
        this.j0 = i;
        cne cneVar = this.b0.a;
        i07 i07Var = this.K;
        i07Var.g = i;
        int w = i07Var.w(cneVar);
        if ((w & 1) != 0) {
            V(true);
        } else if ((w & 2) != 0) {
            f();
        }
        t(false);
    }

    public final long k(cne cneVar, Object obj, long j) {
        zme zmeVar = this.w;
        int i = cneVar.g(obj, zmeVar).c;
        bne bneVar = this.s;
        cneVar.n(i, bneVar);
        if (bneVar.e != -9223372036854775807L && bneVar.a() && bneVar.h) {
            return t7f.X(t7f.G(bneVar.f) - bneVar.e) - (j + zmeVar.e);
        }
        return -9223372036854775807L;
    }

    public final void k0(boolean z) {
        if (!z) {
            na4 na4Var = this.Z;
            cpb cpbVar = this.h;
            if (na4Var != null && this.Y && !cpbVar.a.hasMessages(37)) {
                this.a0++;
            }
            int i = this.a0;
            if (i > 0) {
                this.R.f(new k23((Object) this, i, (byte) 8));
            }
            this.a0 = 0;
            this.Y = false;
            cpbVar.i(37);
            na4 na4Var2 = this.Z;
            if (na4Var2 != null) {
                W(na4Var2);
                this.Z = null;
                this.Y = false;
            }
        }
        this.X = z;
        c();
    }

    public final Pair l(cne cneVar) {
        long j = 0;
        if (cneVar.p()) {
            return Pair.create(yn8.u, 0L);
        }
        int a = cneVar.a(this.k0);
        Pair i = cneVar.i(this.s, this.w, a, -9223372036854775807L);
        a67 u = this.K.u(this.b0, cneVar, i.first, 0L, true, false);
        long longValue = ((Long) i.second).longValue();
        if (u.c()) {
            Object obj = u.a;
            zme zmeVar = this.w;
            cneVar.g(obj, zmeVar);
            if (u.c == zmeVar.e(u.b)) {
                fa faVar = fa.c;
            }
        } else {
            j = longValue;
        }
        return Pair.create(u, Long.valueOf(j));
    }

    public final void l0(j3a j3aVar) {
        this.W = j3aVar;
        c();
    }

    public final long m(g07 g07Var, int i) {
        if (g07Var == null) {
            return 0L;
        }
        if (g07Var.e) {
            wi9[] wi9VarArr = this.a;
            if (wi9VarArr[i].i(g07Var)) {
                ui0 d = wi9VarArr[i].d(g07Var);
                Objects.requireNonNull(d);
                return d.y;
            }
        }
        return g07Var.p;
    }

    public final void m0(boolean z) {
        this.k0 = z;
        cne cneVar = this.b0.a;
        i07 i07Var = this.K;
        i07Var.h = z;
        int w = i07Var.w(cneVar);
        if ((w & 1) != 0) {
            V(true);
        } else if ((w & 2) != 0) {
            f();
        }
        t(false);
    }

    public final long n(long j) {
        g07 g07Var = this.K.l;
        if (g07Var == null) {
            return 0L;
        }
        return Math.max(0L, j - (this.q0 - g07Var.p));
    }

    public final void n0(esa esaVar) {
        this.c0.a(1);
        n67 n67Var = this.L;
        int size = n67Var.c.size();
        if (esaVar.c() != size) {
            esaVar = esaVar.a().b(0, size);
        }
        n67Var.k = esaVar;
        u(n67Var.b(), false);
    }

    public final void o(int i) {
        yn8 yn8Var = this.b0;
        A0(i, yn8Var.n, yn8Var.m, yn8Var.l);
    }

    public final void o0(int i) {
        yn8 yn8Var = this.b0;
        if (yn8Var.e != i) {
            if (i != 2) {
                this.v0 = -9223372036854775807L;
            }
            if (i != 3 && yn8Var.p) {
                yn8Var = yn8Var.i(false);
                this.b0 = yn8Var;
            }
            this.b0 = yn8Var.h(i);
        }
    }

    @Override // nga
    public final void p(oga ogaVar) {
        this.h.c(9, (f07) ogaVar).b();
    }

    public final void p0(kaf kafVar) {
        for (wi9 wi9Var : this.a) {
            ui0 ui0Var = wi9Var.a;
            byte b = ui0Var.b;
            if (b == 2 || b == 4) {
                ui0Var.d(7, kafVar);
                ui0 ui0Var2 = wi9Var.c;
                if (ui0Var2 != null) {
                    ui0Var2.d(7, kafVar);
                }
            }
        }
    }

    public final void q() {
        r0(this.z0);
    }

    public final void q0(Object obj, qt2 qt2Var) {
        for (wi9 wi9Var : this.a) {
            ui0 ui0Var = wi9Var.a;
            if (ui0Var.b == 2) {
                byte b = wi9Var.d;
                if (b == 5 || b == 3 || b == 1) {
                    ui0 ui0Var2 = wi9Var.c;
                    ui0Var2.getClass();
                    ui0Var2.d(1, obj);
                } else {
                    ui0Var.d(1, obj);
                }
            }
        }
        int i = this.b0.e;
        if (i == 3 || i == 2) {
            this.h.j(2);
        }
        if (qt2Var != null) {
            qt2Var.e();
        }
    }

    public final void r(f07 f07Var) {
        i07 i07Var = this.K;
        g07 g07Var = i07Var.l;
        if (g07Var != null && g07Var.a == f07Var) {
            i07Var.r(this.q0);
            C();
            return;
        }
        g07 g07Var2 = i07Var.m;
        if (g07Var2 == null || g07Var2.a != f07Var) {
            return;
        }
        D();
    }

    public final void r0(float f) {
        this.z0 = f;
        float f2 = f * this.T.g;
        for (wi9 wi9Var : this.a) {
            ui0 ui0Var = wi9Var.a;
            if (ui0Var.b == 1) {
                ui0Var.d(2, Float.valueOf(f2));
                ui0 ui0Var2 = wi9Var.c;
                if (ui0Var2 != null) {
                    ui0Var2.d(2, Float.valueOf(f2));
                }
            }
        }
    }

    public final void s(IOException iOException, int i) {
        n94 n94Var = new n94(0, iOException, i);
        g07 g07Var = this.K.i;
        if (g07Var != null) {
            n94Var = n94Var.a(g07Var.g.a);
        }
        cdg.e("ExoPlayerImplInternal", "Playback error", n94Var);
        v0(false, false);
        this.b0 = this.b0.f(n94Var);
    }

    public final boolean s0() {
        yn8 yn8Var = this.b0;
        return yn8Var.l && yn8Var.n == 0;
    }

    public final void t(boolean z) {
        g07 g07Var = this.K.l;
        a67 a67Var = g07Var == null ? this.b0.b : g07Var.g.a;
        boolean equals = this.b0.k.equals(a67Var);
        if (!equals) {
            this.b0 = this.b0.c(a67Var);
        }
        yn8 yn8Var = this.b0;
        yn8Var.q = g07Var == null ? yn8Var.s : g07Var.d();
        yn8 yn8Var2 = this.b0;
        yn8Var2.r = n(yn8Var2.q);
        if ((!equals || z) && g07Var != null && g07Var.e) {
            y0(g07Var.g.a, g07Var.o);
        }
    }

    public final boolean t0(cne cneVar, a67 a67Var) {
        if (a67Var.c() || cneVar.p()) {
            return false;
        }
        int i = cneVar.g(a67Var.a, this.w).c;
        bne bneVar = this.s;
        cneVar.n(i, bneVar);
        return bneVar.a() && bneVar.h && bneVar.e != -9223372036854775807L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:202:0x0303, code lost:
    
        if (r6 != 2) goto L149;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0418  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0463  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0439  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x043c  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x041a  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0480  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x04cb  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x049f  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x04a1  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0482  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void u(cne cneVar, boolean z) {
        i07 i07Var;
        boolean z2;
        a67 a67Var;
        long j;
        cne cneVar2;
        bne bneVar;
        long j2;
        int i;
        long j3;
        int i2;
        boolean z3;
        boolean z4;
        boolean z5;
        int i3;
        boolean z6;
        yn8 yn8Var;
        zme zmeVar;
        boolean z7;
        i07 i07Var2;
        long j4;
        cne cneVar3;
        long j5;
        long j6;
        int i4;
        cne cneVar4;
        ma4 ma4Var;
        int i5;
        long longValue;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        cne cneVar5;
        a67 a67Var2;
        wi9[] wi9VarArr;
        i07 i07Var3;
        boolean z12;
        long j7;
        long j8;
        yn8 yn8Var2 = this.b0;
        na4 na4Var = this.p0;
        i07 i07Var4 = this.K;
        int i6 = this.j0;
        boolean z13 = this.k0;
        bne bneVar2 = this.s;
        zme zmeVar2 = this.w;
        boolean z14 = this.U;
        if (cneVar.p()) {
            a67 a67Var3 = yn8.u;
            boolean z15 = (a67Var3.equals(yn8Var2.b) && yn8Var2.s == 0) ? false : true;
            cneVar3 = cneVar;
            ma4Var = new ma4(a67Var3, 0L, -9223372036854775807L, false, true, false, z15, z15 && z && !yn8Var2.a.p() && !yn8Var2.a.g(yn8Var2.b.a, zmeVar2).f, 4);
        } else {
            a67 a67Var4 = yn8Var2.b;
            Object obj = a67Var4.a;
            cne cneVar6 = yn8Var2.a;
            if (cneVar6.p() || cneVar6.g(a67Var4.a, zmeVar2).f) {
                i07Var = i07Var4;
                z2 = true;
            } else {
                i07Var = i07Var4;
                z2 = false;
            }
            long j9 = (yn8Var2.b.c() || z2) ? yn8Var2.c : yn8Var2.s;
            if (na4Var != null) {
                a67Var = a67Var4;
                j = 1;
                cneVar2 = cneVar;
                Pair S = S(cneVar2, na4Var, true, i6, z13, bneVar2, zmeVar2);
                if (S == null) {
                    i = cneVar2.a(z13);
                    longValue = j9;
                    z11 = true;
                    z10 = false;
                    z9 = false;
                } else {
                    long j10 = na4Var.c;
                    Object obj2 = S.first;
                    if (j10 == -9223372036854775807L) {
                        i = cneVar2.g(obj2, zmeVar2).c;
                        longValue = j9;
                        z8 = false;
                    } else {
                        longValue = ((Long) S.second).longValue();
                        obj = obj2;
                        i = -1;
                        z8 = true;
                    }
                    z9 = yn8Var2.e == 4;
                    z10 = z8;
                    z11 = false;
                }
                z4 = z11;
                z5 = z10;
                z3 = z9;
                i2 = -1;
                long j11 = longValue;
                bneVar = bneVar2;
                j2 = j11;
            } else {
                a67Var = a67Var4;
                j = 1;
                cneVar2 = cneVar;
                if (yn8Var2.a.p()) {
                    i = cneVar2.a(z13);
                    bneVar = bneVar2;
                } else if (cneVar2.b(obj) == -1) {
                    int T = T(bneVar2, zmeVar2, i6, z13, obj, yn8Var2.a, cneVar2);
                    bneVar = bneVar2;
                    cneVar2 = cneVar2;
                    zmeVar2 = zmeVar2;
                    if (T == -1) {
                        i3 = cneVar2.a(z13);
                        z6 = true;
                    } else {
                        i3 = T;
                        z6 = false;
                    }
                    z4 = z6;
                    obj = obj;
                    i = i3;
                    j2 = j9;
                    i2 = -1;
                    z3 = false;
                    z5 = false;
                } else {
                    bneVar = bneVar2;
                    if (j9 == -9223372036854775807L) {
                        int i7 = cneVar2.g(obj, zmeVar2).c;
                        obj = obj;
                        i = i7;
                    } else if (z2) {
                        yn8Var2.a.g(a67Var.a, zmeVar2);
                        if (yn8Var2.a.m(zmeVar2.c, bneVar, 0L).m == yn8Var2.a.b(a67Var.a)) {
                            Pair i8 = cneVar2.i(bneVar, zmeVar2, cneVar2.g(obj, zmeVar2).c, j9 + zmeVar2.e);
                            obj = i8.first;
                            j3 = ((Long) i8.second).longValue();
                        } else if (cneVar2.g(obj, zmeVar2).d != -9223372036854775807L) {
                            j3 = t7f.k(j9, 0L, zmeVar2.d - 1);
                            obj = obj;
                        } else {
                            obj = obj;
                            j3 = j9;
                        }
                        j2 = j3;
                        i = -1;
                        i2 = -1;
                        z3 = false;
                        z4 = false;
                        z5 = true;
                    } else {
                        obj = obj;
                        j2 = j9;
                        i = -1;
                        i2 = -1;
                        z3 = false;
                        z4 = false;
                        z5 = false;
                    }
                }
                j2 = j9;
                i2 = -1;
                z3 = false;
                z4 = false;
                z5 = false;
            }
            if (i != i2) {
                Pair i9 = cneVar2.i(bneVar, zmeVar2, i, -9223372036854775807L);
                obj = i9.first;
                j2 = ((Long) i9.second).longValue();
                yn8Var = yn8Var2;
                zmeVar = zmeVar2;
                z7 = z14;
                i07Var2 = i07Var;
                j4 = -9223372036854775807L;
            } else {
                yn8Var = yn8Var2;
                zmeVar = zmeVar2;
                z7 = z14;
                i07Var2 = i07Var;
                j4 = j2;
            }
            Object obj3 = obj;
            a67 u = i07Var2.u(yn8Var, cneVar, obj3, j2, z7, z2);
            yn8 yn8Var3 = yn8Var;
            cneVar3 = cneVar;
            int i10 = u.e;
            boolean z16 = i10 == i2 || ((i5 = a67Var.e) != i2 && i10 >= i5);
            boolean equals = a67Var.a.equals(obj3);
            boolean z17 = equals && !a67Var.c() && !u.c() && z16;
            if (!z2 && j9 == j4) {
                Object obj4 = a67Var.a;
                int i11 = a67Var.b;
                if (obj4.equals(u.a)) {
                    cneVar3.g(u.a, zmeVar);
                    if (a67Var.c()) {
                        zmeVar.g(i11);
                    }
                    if (u.c()) {
                        zmeVar.g(u.b);
                    }
                }
            }
            if (z17) {
                u = a67Var;
            }
            if (!u.c()) {
                if (equals && a67Var.c()) {
                    cneVar3.g(obj3, zmeVar).getClass();
                    da a = fa.c.a(a67Var.b);
                    a.getClass();
                    long j12 = yn8Var3.c;
                    if (j12 == -9223372036854775807L || 0 > j12) {
                        int i12 = a.a;
                        int i13 = a67Var.c;
                        if (i12 > i13 && a.d[i13] == 2) {
                            long j13 = cneVar3.g(obj3, zmeVar).d;
                            j5 = j13 != -9223372036854775807L ? Math.min(j13 - j, j2) : j2;
                            j6 = j5;
                        }
                    }
                }
                j5 = j2;
                j6 = j4;
            } else if (u.equals(a67Var)) {
                j6 = j4;
                j5 = yn8Var3.s;
            } else {
                cneVar3.g(u.a, zmeVar);
                if (u.c == zmeVar.e(u.b)) {
                    fa faVar = fa.c;
                }
                j6 = j4;
                j5 = 0;
            }
            boolean z18 = (u.equals(yn8Var3.b) && j5 == yn8Var3.s) ? false : true;
            int i14 = cneVar3.b(yn8Var3.b.a) == -1 ? 4 : 3;
            Object obj5 = u.a;
            Object obj6 = yn8Var3.b.a;
            boolean equals2 = obj5.equals(obj6);
            cne cneVar7 = obj6;
            if (equals2) {
                cneVar7 = obj6;
                if (u.b != -1) {
                    cneVar3.g(u.a, zmeVar).getClass();
                    da a2 = fa.c.a(u.b);
                    int i15 = u.c;
                    int[] iArr = a2.d;
                    if (i15 < iArr.length) {
                        int i16 = iArr[i15];
                        cneVar7 = i15;
                    }
                    i4 = 0;
                    cneVar4 = i15;
                    ma4Var = new ma4(u, j5, j6, z3, z4, z5, z18, (z18 || !z || yn8Var3.a.p() || yn8Var3.a.g(yn8Var3.b.a, zmeVar).f) ? false : true, i4);
                }
            }
            i4 = i14;
            cneVar4 = cneVar7;
            ma4Var = new ma4(u, j5, j6, z3, z4, z5, z18, (z18 || !z || yn8Var3.a.p() || yn8Var3.a.g(yn8Var3.b.a, zmeVar).f) ? false : true, i4);
        }
        a67 a67Var5 = ma4Var.a;
        long j14 = ma4Var.b;
        try {
            if (ma4Var.e) {
                if (this.b0.e != 1) {
                    o0(4);
                }
                O(false, false, false, true);
            }
            wi9[] wi9VarArr2 = this.a;
            int length = wi9VarArr2.length;
            int i17 = 0;
            cne cneVar8 = cneVar4;
            while (i17 < length) {
                wi9 wi9Var = wi9VarArr2[i17];
                ui0 ui0Var = wi9Var.a;
                boolean equals3 = ui0Var.J.equals(cneVar3);
                if (equals3 == 0) {
                    ui0Var.J = cneVar3;
                    ui0Var.J();
                    ui0Var.z();
                }
                ui0 ui0Var2 = wi9Var.c;
                if (ui0Var2 != null && !ui0Var2.J.equals(cneVar3)) {
                    ui0Var2.J = cneVar3;
                    ui0Var2.J();
                    ui0Var2.z();
                }
                i17++;
                cneVar8 = equals3;
            }
            try {
                if (ma4Var.g) {
                    cne cneVar9 = cneVar3;
                    if (!cneVar9.p()) {
                        try {
                            for (g07 g07Var = this.K.i; g07Var != null; g07Var = g07Var.m) {
                                if (g07Var.g.a.equals(a67Var5)) {
                                    g07Var.g = this.K.l(cneVar9, g07Var.g);
                                }
                            }
                            a67Var2 = a67Var5;
                            try {
                                j14 = X(a67Var2, j14, z(), ma4Var.d);
                                yn8 yn8Var4 = this.b0;
                                a67 a67Var6 = a67Var2;
                                C0(cneVar, a67Var6, yn8Var4.a, yn8Var4.b, !ma4Var.f ? j14 : -9223372036854775807L, false);
                                if (!ma4Var.g || ma4Var.c != this.b0.c) {
                                    long j15 = ma4Var.c;
                                    z12 = ma4Var.h;
                                    if (z12) {
                                        j7 = this.b0.d;
                                        j8 = j14;
                                    } else {
                                        j8 = j14;
                                        j7 = j8;
                                    }
                                    this.b0 = x(a67Var6, j8, j15, j7, z12, ma4Var.i);
                                }
                                P();
                                R(cneVar, this.b0.a);
                                this.b0 = this.b0.j(cneVar);
                                if (!cneVar.p()) {
                                    this.p0 = null;
                                }
                                t(false);
                                this.h.j(2);
                            } catch (Throwable th) {
                                th = th;
                                j14 = j14;
                                cneVar5 = cneVar9;
                                yn8 yn8Var5 = this.b0;
                                cne cneVar10 = yn8Var5.a;
                                a67 a67Var7 = yn8Var5.b;
                                a67 a67Var8 = a67Var2;
                                C0(cneVar5, a67Var8, cneVar10, a67Var7, !ma4Var.f ? j14 : -9223372036854775807L, false);
                                if (!ma4Var.g) {
                                }
                                long j16 = ma4Var.c;
                                boolean z19 = ma4Var.h;
                                this.b0 = x(a67Var8, j14, j16, !z19 ? j14 : this.b0.d, z19, ma4Var.i);
                                P();
                                R(cneVar5, this.b0.a);
                                this.b0 = this.b0.j(cneVar5);
                                if (!cneVar5.p()) {
                                }
                                t(false);
                                this.h.j(2);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            a67Var2 = a67Var5;
                        }
                    }
                } else {
                    try {
                        long[] jArr = new long[this.a.length];
                        int i18 = 0;
                        while (true) {
                            wi9VarArr = this.a;
                            if (i18 >= wi9VarArr.length) {
                                break;
                            }
                            jArr[i18] = m(this.K.j[i18], i18);
                            i18++;
                        }
                        long[] jArr2 = new long[wi9VarArr.length];
                        int i19 = 0;
                        while (true) {
                            int length2 = this.a.length;
                            i07Var3 = this.K;
                            if (i19 >= length2) {
                                break;
                            }
                            jArr2[i19] = m(i07Var3.k[i19], i19);
                            i19++;
                        }
                        int x = i07Var3.x(cneVar3, this.q0, jArr, jArr2);
                        if ((x & 1) != 0) {
                            V(false);
                        } else if ((x & 2) != 0) {
                            f();
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        cneVar8 = cneVar3;
                        cneVar5 = cneVar8;
                        a67Var2 = a67Var5;
                        yn8 yn8Var52 = this.b0;
                        cne cneVar102 = yn8Var52.a;
                        a67 a67Var72 = yn8Var52.b;
                        a67 a67Var82 = a67Var2;
                        C0(cneVar5, a67Var82, cneVar102, a67Var72, !ma4Var.f ? j14 : -9223372036854775807L, false);
                        if (!ma4Var.g || ma4Var.c != this.b0.c) {
                            long j162 = ma4Var.c;
                            boolean z192 = ma4Var.h;
                            this.b0 = x(a67Var82, j14, j162, !z192 ? j14 : this.b0.d, z192, ma4Var.i);
                        }
                        P();
                        R(cneVar5, this.b0.a);
                        this.b0 = this.b0.j(cneVar5);
                        if (!cneVar5.p()) {
                            this.p0 = null;
                        }
                        t(false);
                        this.h.j(2);
                        throw th;
                    }
                }
                a67Var2 = a67Var5;
                yn8 yn8Var42 = this.b0;
                a67 a67Var62 = a67Var2;
                C0(cneVar, a67Var62, yn8Var42.a, yn8Var42.b, !ma4Var.f ? j14 : -9223372036854775807L, false);
                if (!ma4Var.g) {
                }
                long j152 = ma4Var.c;
                z12 = ma4Var.h;
                if (z12) {
                }
                this.b0 = x(a67Var62, j8, j152, j7, z12, ma4Var.i);
                P();
                R(cneVar, this.b0.a);
                this.b0 = this.b0.j(cneVar);
                if (!cneVar.p()) {
                }
                t(false);
                this.h.j(2);
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Throwable th5) {
            th = th5;
            cneVar5 = cneVar3;
        }
    }

    public final void u0() {
        g07 g07Var = this.K.i;
        if (g07Var == null) {
            return;
        }
        gxe gxeVar = g07Var.o;
        int i = 0;
        while (true) {
            wi9[] wi9VarArr = this.a;
            if (i >= wi9VarArr.length) {
                return;
            }
            if (gxeVar.r(i)) {
                wi9VarArr[i].p();
            }
            i++;
        }
    }

    public final void v(f07 f07Var) {
        g07 g07Var;
        oa4 oa4Var;
        i07 i07Var = this.K;
        g07 g07Var2 = i07Var.l;
        we3 we3Var = this.y;
        if (g07Var2 == null || g07Var2.a != f07Var) {
            int i = 0;
            while (true) {
                if (i >= i07Var.q.size()) {
                    g07Var = null;
                    break;
                }
                g07Var = (g07) i07Var.q.get(i);
                if (g07Var.a == f07Var) {
                    break;
                } else {
                    i++;
                }
            }
            if (g07Var != null) {
                evh.q(!g07Var.e);
                float f = we3Var.j().a;
                yn8 yn8Var = this.b0;
                g07Var.f(f, yn8Var.a, yn8Var.l);
                g07 g07Var3 = i07Var.m;
                if (g07Var3 == null || g07Var3.a != f07Var) {
                    return;
                }
                D();
                return;
            }
            return;
        }
        g07Var2.getClass();
        if (!g07Var2.e) {
            float f2 = we3Var.j().a;
            yn8 yn8Var2 = this.b0;
            g07Var2.f(f2, yn8Var2.a, yn8Var2.l);
        }
        y0(g07Var2.g.a, g07Var2.o);
        if (g07Var2 == i07Var.i) {
            Q(g07Var2.g.b, true);
            evh.q(!z());
            j(i07Var.d().e(), new boolean[this.a.length]);
            a0(g07Var2);
            yn8 yn8Var3 = this.b0;
            a67 a67Var = yn8Var3.b;
            long j = g07Var2.g.b;
            oa4Var = this;
            oa4Var.b0 = x(a67Var, j, yn8Var3.c, j, false, 5);
        } else {
            oa4Var = this;
        }
        oa4Var.C();
    }

    public final void v0(boolean z, boolean z2) {
        O(z || !this.l0, false, true, false);
        this.c0.a(z2 ? 1 : 0);
        ve3 ve3Var = this.f;
        ConcurrentHashMap concurrentHashMap = ve3Var.p;
        uo8 uo8Var = this.O;
        ue3 ue3Var = (ue3) concurrentHashMap.get(uo8Var);
        if (ue3Var != null) {
            int i = ue3Var.a - 1;
            ue3Var.a = i;
            if (i == 0) {
                concurrentHashMap.remove(uo8Var);
                ve3Var.d();
            }
        }
        this.T.c(1, this.b0.l);
        o0(1);
    }

    public final void w(zn8 zn8Var, float f, boolean z, boolean z2) {
        int i;
        if (z) {
            if (z2) {
                this.c0.a(1);
            }
            this.b0 = this.b0.g(zn8Var);
        }
        float f2 = zn8Var.a;
        g07 g07Var = this.K.i;
        while (true) {
            i = 0;
            if (g07Var == null) {
                break;
            }
            ra4[] ra4VarArr = (ra4[]) g07Var.o.d;
            int length = ra4VarArr.length;
            while (i < length) {
                ra4 ra4Var = ra4VarArr[i];
                if (ra4Var != null) {
                    ra4Var.q(f2);
                }
                i++;
            }
            g07Var = g07Var.m;
        }
        wi9[] wi9VarArr = this.a;
        int length2 = wi9VarArr.length;
        while (i < length2) {
            wi9 wi9Var = wi9VarArr[i];
            float f3 = zn8Var.a;
            wi9Var.a.E(f, f3);
            ui0 ui0Var = wi9Var.c;
            if (ui0Var != null) {
                ui0Var.E(f, f3);
            }
            i++;
        }
    }

    public final void w0() {
        we3 we3Var = this.y;
        we3Var.b = false;
        rg2 rg2Var = (rg2) we3Var.c;
        if (rg2Var.c) {
            rg2Var.a(rg2Var.o());
            rg2Var.c = false;
        }
        for (wi9 wi9Var : this.a) {
            ui0 ui0Var = wi9Var.c;
            ui0 ui0Var2 = wi9Var.a;
            if (wi9.k(ui0Var2)) {
                wi9.b(ui0Var2);
            }
            if (ui0Var != null && ui0Var.n != 0) {
                wi9.b(ui0Var);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final yn8 x(a67 a67Var, long j, long j2, long j3, boolean z, int i) {
        oh9 oh9Var;
        g07 g07Var;
        boolean z2;
        this.t0 = (!this.t0 && j == this.b0.s && a67Var.equals(this.b0.b)) ? false : true;
        P();
        yn8 yn8Var = this.b0;
        xwe xweVar = yn8Var.h;
        gxe gxeVar = yn8Var.i;
        List list = yn8Var.j;
        if (this.L.l) {
            g07 g07Var2 = this.K.i;
            if (g07Var2 == null) {
                xweVar = xwe.d;
                gxeVar = this.e;
            } else {
                xweVar = g07Var2.n;
                gxeVar = g07Var2.o;
            }
            ra4[] ra4VarArr = (ra4[]) gxeVar.d;
            bv5 bv5Var = new bv5(4);
            boolean z3 = false;
            for (ra4 ra4Var : ra4VarArr) {
                if (ra4Var != null) {
                    jm7 jm7Var = ra4Var.i(0).m;
                    if (jm7Var == null) {
                        bv5Var.c(new jm7(new hm7[0]));
                    } else {
                        bv5Var.c(jm7Var);
                        z3 = true;
                    }
                }
            }
            if (z3) {
                oh9Var = bv5Var.g();
            } else {
                xr4 xr4Var = dv5.b;
                oh9Var = oh9.e;
            }
            list = oh9Var;
            if (g07Var2 != null) {
                h07 h07Var = g07Var2.g;
                if (h07Var.d != j2) {
                    g07Var2.g = h07Var.a(j2);
                }
            }
            wi9[] wi9VarArr = this.a;
            if (!z() && (g07Var = this.K.i) != null) {
                gxe gxeVar2 = g07Var.o;
                int i2 = 0;
                boolean z4 = false;
                while (true) {
                    if (i2 >= wi9VarArr.length) {
                        z2 = true;
                        break;
                    }
                    if (gxeVar2.r(i2)) {
                        if (wi9VarArr[i2].a.b != 1) {
                            z2 = false;
                            break;
                        }
                        if (((vi9[]) gxeVar2.c)[i2].a != 0) {
                            z4 = true;
                        }
                    }
                    i2++;
                }
                boolean z5 = z4 && z2;
                if (z5 != this.n0) {
                    this.n0 = z5;
                    if (!z5 && this.b0.p) {
                        this.h.j(2);
                    }
                }
            }
        } else if (!a67Var.equals(yn8Var.b)) {
            xweVar = xwe.d;
            gxeVar = this.e;
            xr4 xr4Var2 = dv5.b;
            list = oh9.e;
        }
        gxe gxeVar3 = gxeVar;
        List list2 = list;
        xwe xweVar2 = xweVar;
        if (z) {
            la4 la4Var = this.c0;
            if (!la4Var.d || la4Var.e == 5) {
                la4Var.a = true;
                la4Var.d = true;
                la4Var.e = i;
            } else {
                evh.f(i == 5);
            }
        }
        yn8 yn8Var2 = this.b0;
        return yn8Var2.d(a67Var, j, j2, j3, n(yn8Var2.q), xweVar2, gxeVar3, list2);
    }

    public final void x0() {
        g07 g07Var = this.K.l;
        boolean z = this.i0 || (g07Var != null && g07Var.a.f());
        yn8 yn8Var = this.b0;
        if (z != yn8Var.g) {
            this.b0 = yn8Var.b(z);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c1 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y0(a67 a67Var, gxe gxeVar) {
        boolean z;
        int length;
        int i;
        g07 g07Var = this.K.l;
        g07Var.getClass();
        n(g07Var.d());
        if (t0(this.b0.a, g07Var.g.a)) {
            long j = this.M.h;
        }
        cne cneVar = this.b0.a;
        float f = this.y.j().a;
        boolean z2 = this.b0.l;
        ra4[] ra4VarArr = (ra4[]) gxeVar.d;
        ve3 ve3Var = this.f;
        ve3Var.getClass();
        hv5 hv5Var = ve3Var.o;
        uo8 uo8Var = this.O;
        Integer num = (Integer) hv5Var.get(uo8Var.a);
        int intValue = (num == null || num.intValue() == -1) ? ve3Var.l : num.intValue();
        ue3 ue3Var = (ue3) ve3Var.p.get(uo8Var);
        ue3Var.getClass();
        if (intValue == -1) {
            iz6 iz6Var = cneVar.m(cneVar.g(a67Var.a, ve3Var.b).c, ve3Var.a, 0L).b.b;
            if (iz6Var != null) {
                String scheme = iz6Var.a.getScheme();
                if (TextUtils.isEmpty(scheme) || ve3.r.contains(scheme)) {
                    z = true;
                    length = ra4VarArr.length;
                    i = 0;
                    int i2 = 0;
                    while (true) {
                        int i3 = 13107200;
                        if (i >= length) {
                            ra4 ra4Var = ra4VarArr[i];
                            if (ra4Var != null) {
                                switch (ra4Var.c().c) {
                                    case -2:
                                        i3 = 0;
                                        i2 += i3;
                                        break;
                                    case -1:
                                    case 1:
                                        i2 += i3;
                                        break;
                                    case 0:
                                        i3 = 144310272;
                                        i2 += i3;
                                        break;
                                    case 2:
                                        i3 = z ? 19660800 : 131072000;
                                        i2 += i3;
                                        break;
                                    case 3:
                                    case 5:
                                    case 6:
                                        i3 = 131072;
                                        i2 += i3;
                                        break;
                                    case 4:
                                        i3 = 26214400;
                                        i2 += i3;
                                        break;
                                    default:
                                        q78.d();
                                        break;
                                }
                                return;
                            }
                            i++;
                        } else {
                            intValue = t7f.j(i2, 13107200, 210239488);
                        }
                    }
                }
            }
            z = false;
            length = ra4VarArr.length;
            i = 0;
            int i22 = 0;
            while (true) {
                int i32 = 13107200;
                if (i >= length) {
                }
                i++;
            }
        }
        ue3Var.c = intValue;
        ve3Var.d();
    }

    public final boolean z() {
        for (int i = 0; i < this.a.length; i++) {
            i07 i07Var = this.K;
            if (i07Var.i != i07Var.j[i]) {
                return true;
            }
        }
        return false;
    }

    public final void z0(List list, int i, int i2) {
        this.c0.a(1);
        n67 n67Var = this.L;
        n67Var.getClass();
        ArrayList arrayList = n67Var.c;
        evh.f(i >= 0 && i <= i2 && i2 <= arrayList.size());
        evh.f(list.size() == i2 - i);
        for (int i3 = i; i3 < i2; i3++) {
            ((m67) arrayList.get(i3)).a.t((nz6) list.get(i3 - i));
        }
        u(n67Var.b(), false);
    }
}
