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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ba4 implements Handler.Callback, e07, fpc {
    public static final long x0 = smc.i0(10000);
    public final ArrayList E;
    public final crb F;
    public final i94 G;
    public final i07 H;
    public final p67 I;
    public final ye3 J;
    public final short K;
    public final fp8 L;
    public final boolean M;
    public final zc3 N;
    public final erb O;
    public final boolean P;
    public final k10 Q;
    public boolean R;
    public b8a S;
    public f4a T;
    public boolean U;
    public boolean V;
    public aa4 W;
    public int X;
    public ko8 Y;
    public y94 Z;
    public final tj9[] a;
    public boolean a0;
    public final ei0[] b;
    public boolean b0;
    public final boolean[] c;
    public boolean c0;
    public final hg3 d;
    public boolean d0;
    public final ncc e;
    public long e0;
    public final af3 f;
    public boolean f0;
    public int g0;
    public final erb h;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public int l0;
    public aa4 m0;
    public final cwf n;
    public long n0;
    public long o0;
    public int p0;
    public boolean q0;
    public final Looper r;
    public d94 r0;
    public final k2c s;
    public long s0;
    public f94 t0;
    public long u0;
    public boolean v0;
    public final i2c w;
    public float w0;
    public final long x;
    public final bf3 y;

    /* JADX WARN: Type inference failed for: r9v5, types: [int, short] */
    public ba4(Context context, ei0[] ei0VarArr, ei0[] ei0VarArr2, hg3 hg3Var, ncc nccVar, af3 af3Var, gd3 gd3Var, int i, boolean z, zc3 zc3Var, b8a b8aVar, ye3 ye3Var, long j, boolean z2, Looper looper, crb crbVar, i94 i94Var, fp8 fp8Var, final fpc fpcVar, boolean z3) {
        f94 f94Var = f94.a;
        this.u0 = -9223372036854775807L;
        this.G = i94Var;
        this.d = hg3Var;
        this.e = nccVar;
        this.f = af3Var;
        this.g0 = i;
        this.h0 = z;
        this.S = b8aVar;
        this.J = ye3Var;
        this.K = (int) j;
        this.b0 = false;
        this.M = z2;
        this.F = crbVar;
        this.L = fp8Var;
        this.t0 = f94Var;
        this.N = zc3Var;
        this.w0 = 1.0f;
        this.T = f4a.b;
        this.R = z3;
        this.s0 = -9223372036854775807L;
        this.e0 = -9223372036854775807L;
        this.x = af3Var.m;
        h2c h2cVar = l2c.a;
        ko8 k = ko8.k(nccVar);
        this.Y = k;
        this.Z = new y94(k);
        this.b = new ei0[ei0VarArr.length];
        this.c = new boolean[ei0VarArr.length];
        hg3Var.getClass();
        this.a = new tj9[ei0VarArr.length];
        boolean z4 = false;
        for (int i2 = 0; i2 < ei0VarArr.length; i2++) {
            ei0 ei0Var = ei0VarArr[i2];
            ei0Var.e = i2;
            ei0Var.f = fp8Var;
            ei0Var.h = crbVar;
            this.b[i2] = ei0Var;
            ei0 ei0Var2 = this.b[i2];
            synchronized (ei0Var2.a) {
                ei0Var2.J = hg3Var;
            }
            ei0 ei0Var3 = ei0VarArr2[i2];
            if (ei0Var3 != null) {
                ei0Var3.e = i2;
                ei0Var3.f = fp8Var;
                ei0Var3.h = crbVar;
                z4 = true;
            }
            this.a[i2] = new tj9(ei0VarArr[i2], ei0Var3, i2);
        }
        this.P = z4;
        this.y = new bf3(this, crbVar);
        this.E = new ArrayList();
        this.s = new k2c();
        this.w = new i2c();
        o7f.p(hg3Var.a == null);
        hg3Var.a = this;
        hg3Var.b = gd3Var;
        hg3Var.g = hg3Var.f;
        this.q0 = true;
        erb a = crbVar.a(looper, null);
        this.O = a;
        this.H = new i07(zc3Var, a, new hx3(this, (byte) 15), ei0VarArr.length);
        this.I = new p67(this, zc3Var, a, fp8Var, gd3Var);
        cwf cwfVar = new cwf((byte) 2);
        this.n = cwfVar;
        Looper p = cwfVar.p();
        this.r = p;
        erb a2 = crbVar.a(p, this);
        this.h = a2;
        this.Q = new k10(context, p, this);
        a2.c(35, new fpc() { // from class: t94
            @Override // fpc
            public final void b(long j2, long j3, is4 is4Var, MediaFormat mediaFormat) {
                fpcVar.b(j2, j3, is4Var, mediaFormat);
                ba4.this.b(j2, j3, is4Var, mediaFormat);
            }
        }).b();
        a2.c(39, new u94(this)).b();
    }

    public static Pair S(l2c l2cVar, aa4 aa4Var, boolean z, int i, boolean z2, k2c k2cVar, i2c i2cVar) {
        int T;
        l2c l2cVar2 = aa4Var.a;
        if (l2cVar.p()) {
            return null;
        }
        l2c l2cVar3 = l2cVar2.p() ? l2cVar : l2cVar2;
        try {
            Pair i2 = l2cVar3.i(k2cVar, i2cVar, aa4Var.b, aa4Var.c);
            if (!l2cVar.equals(l2cVar3)) {
                if (l2cVar.b(i2.first) == -1) {
                    if (!z || (T = T(k2cVar, i2cVar, i, z2, i2.first, l2cVar3, l2cVar)) == -1) {
                        return null;
                    }
                    return l2cVar.i(k2cVar, i2cVar, T, -9223372036854775807L);
                }
                if (l2cVar3.g(i2.first, i2cVar).f && l2cVar3.m(i2cVar.c, k2cVar, 0L).m == l2cVar3.b(i2.first)) {
                    return l2cVar.i(k2cVar, i2cVar, l2cVar.g(i2.first, i2cVar).c, aa4Var.c);
                }
            }
            return i2;
        } catch (IndexOutOfBoundsException unused) {
            return null;
        }
    }

    public static int T(k2c k2cVar, i2c i2cVar, int i, boolean z, Object obj, l2c l2cVar, l2c l2cVar2) {
        k2c k2cVar2 = k2cVar;
        l2c l2cVar3 = l2cVar;
        Object obj2 = l2cVar3.m(l2cVar3.g(obj, i2cVar).c, k2cVar, 0L).a;
        for (int i2 = 0; i2 < l2cVar2.o(); i2++) {
            if (l2cVar2.m(i2, k2cVar, 0L).a.equals(obj2)) {
                return i2;
            }
        }
        int b = l2cVar3.b(obj);
        int h = l2cVar3.h();
        int i3 = -1;
        int i4 = 0;
        while (i4 < h && i3 == -1) {
            l2c l2cVar4 = l2cVar3;
            int d = l2cVar4.d(b, i2cVar, k2cVar2, i, z);
            if (d == -1) {
                break;
            }
            i3 = l2cVar2.b(l2cVar4.l(d));
            i4++;
            l2cVar3 = l2cVar4;
            b = d;
            k2cVar2 = k2cVar;
        }
        if (i3 == -1) {
            return -1;
        }
        return l2cVar2.f(i3, i2cVar, false).c;
    }

    public static boolean y(g07 g07Var) {
        if (g07Var != null) {
            try {
                es6 es6Var = g07Var.a;
                if (g07Var.e) {
                    for (a2a a2aVar : g07Var.c) {
                        if (a2aVar != null) {
                            a2aVar.b();
                        }
                    }
                } else {
                    es6Var.k();
                }
                if ((!g07Var.e ? 0L : es6Var.g()) != Long.MIN_VALUE) {
                    return true;
                }
            } catch (IOException unused) {
            }
        }
        return false;
    }

    public final boolean A(int i, c67 c67Var) {
        i07 i07Var = this.H;
        g07 g07Var = i07Var.k[i];
        if (g07Var == null || !g07Var.g.a.equals(c67Var)) {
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
        boolean z3 = this.U;
        if (i == 0) {
            i2 = 1;
        } else if (i2 == 1) {
            i2 = z3 ? 4 : 0;
        }
        ko8 ko8Var = this.Y;
        if (ko8Var.l == z2 && ko8Var.n == i2 && ko8Var.m == i3) {
            return;
        }
        this.Y = ko8Var.e(i3, i2, z2);
        D0(false, false);
        i07 i07Var = this.H;
        for (g07 g07Var = i07Var.i; g07Var != null; g07Var = g07Var.m) {
            for (da4 da4Var : (da4[]) g07Var.o.d) {
                if (da4Var != null) {
                    da4Var.h(z2);
                }
            }
        }
        if (!s0()) {
            w0();
            B0();
            ko8 ko8Var2 = this.Y;
            if (ko8Var2.p) {
                this.Y = ko8Var2.i(false);
            }
            i07Var.r(this.n0);
            return;
        }
        int i4 = this.Y.e;
        erb erbVar = this.h;
        if (i4 != 3) {
            if (i4 == 2) {
                erbVar.h(2);
            }
        } else {
            bf3 bf3Var = this.y;
            bf3Var.b = true;
            ((gh2) bf3Var.c).c();
            u0();
            erbVar.h(2);
        }
    }

    public final boolean B() {
        g07 g07Var = this.H.i;
        long j = g07Var.g.e;
        if (g07Var.e) {
            return j == -9223372036854775807L || this.Y.s < j || !s0();
        }
        return false;
    }

    public final void B0() {
        long j;
        float f;
        long j2;
        g07 g07Var = this.H.i;
        if (g07Var != null) {
            long p = g07Var.e ? g07Var.a.p() : -9223372036854775807L;
            if (p != -9223372036854775807L) {
                if (!g07Var.g()) {
                    this.H.s(g07Var);
                    g();
                    t(false);
                    C();
                }
                Q(p, true);
                if (p != this.Y.s) {
                    ko8 ko8Var = this.Y;
                    this.Y = x(ko8Var.b, p, ko8Var.c, p, true, 5);
                }
            } else {
                bf3 bf3Var = this.y;
                boolean z = z();
                gh2 gh2Var = (gh2) bf3Var.c;
                ei0 ei0Var = (ei0) bf3Var.e;
                if (ei0Var == null || ei0Var.n() || ((z && ((ei0) bf3Var.e).n != 2) || (!((ei0) bf3Var.e).o() && (z || ((ei0) bf3Var.e).m())))) {
                    bf3Var.a = true;
                    if (bf3Var.b) {
                        gh2Var.c();
                    }
                } else {
                    ct6 ct6Var = (ct6) bf3Var.f;
                    ct6Var.getClass();
                    long f2 = ct6Var.f();
                    if (bf3Var.a) {
                        if (f2 >= gh2Var.f()) {
                            bf3Var.a = false;
                            if (bf3Var.b) {
                                gh2Var.c();
                            }
                        } else if (gh2Var.c) {
                            gh2Var.a(gh2Var.f());
                            gh2Var.c = false;
                        }
                    }
                    gh2Var.a(f2);
                    lo8 e = ct6Var.e();
                    if (!e.equals((lo8) gh2Var.e)) {
                        gh2Var.b(e);
                        ((ba4) bf3Var.d).h.c(16, e).b();
                    }
                }
                long f3 = bf3Var.f();
                this.n0 = f3;
                long j3 = f3 - g07Var.p;
                long j4 = this.Y.s;
                if (!this.E.isEmpty() && !this.Y.b.c()) {
                    if (this.q0) {
                        this.q0 = false;
                    }
                    ko8 ko8Var2 = this.Y;
                    ko8Var2.a.b(ko8Var2.b.a);
                    int min = Math.min(this.p0, this.E.size());
                    if (min > 0 && this.E.get(min - 1) != null) {
                        rfc.e();
                        return;
                    } else {
                        if (min < this.E.size() && this.E.get(min) != null) {
                            rfc.e();
                            return;
                        }
                        this.p0 = min;
                    }
                }
                if (this.y.g()) {
                    boolean z2 = !this.Z.d;
                    ko8 ko8Var3 = this.Y;
                    this.Y = x(ko8Var3.b, j3, ko8Var3.c, j3, z2, 6);
                } else {
                    ko8 ko8Var4 = this.Y;
                    ko8Var4.s = j3;
                    ko8Var4.t = SystemClock.elapsedRealtime();
                }
            }
            this.Y.q = this.H.l.d();
            ko8 ko8Var5 = this.Y;
            ko8Var5.r = o(ko8Var5.q);
            ko8 ko8Var6 = this.Y;
            if (ko8Var6.l && ko8Var6.e == 3 && t0(ko8Var6.a, ko8Var6.b)) {
                ko8 ko8Var7 = this.Y;
                float f4 = 1.0f;
                if (ko8Var7.o.a == 1.0f) {
                    ye3 ye3Var = this.J;
                    long l = l(ko8Var7.a, ko8Var7.b.a, ko8Var7.s);
                    long j5 = this.Y.r;
                    if (ye3Var.c != -9223372036854775807L) {
                        long j6 = l - j5;
                        long j7 = ye3Var.m;
                        if (j7 == -9223372036854775807L) {
                            ye3Var.m = j6;
                            ye3Var.n = 0L;
                        } else {
                            ye3Var.m = Math.max(j6, (long) ((j6 * 9.999871E-4f) + (j7 * 0.999f)));
                            ye3Var.n = (long) ((9.999871E-4f * Math.abs(j6 - r9)) + (ye3Var.n * 0.999f));
                        }
                        if (ye3Var.l != -9223372036854775807L) {
                            j = 1000;
                            if (SystemClock.elapsedRealtime() - ye3Var.l < 1000) {
                                f4 = ye3Var.k;
                            }
                        } else {
                            j = 1000;
                        }
                        ye3Var.l = SystemClock.elapsedRealtime();
                        long j8 = (ye3Var.n * 3) + ye3Var.m;
                        if (ye3Var.h > j8) {
                            float T = smc.T(j);
                            f = 1.0E-7f;
                            long[] jArr = {j8, ye3Var.e, ye3Var.h - (((long) ((ye3Var.k - 1.0f) * T)) + ((long) ((ye3Var.i - 1.0f) * T)))};
                            j2 = jArr[0];
                            for (int i = 1; i < 3; i++) {
                                long j9 = jArr[i];
                                if (j9 > j2) {
                                    j2 = j9;
                                }
                            }
                            ye3Var.h = j2;
                        } else {
                            f = 1.0E-7f;
                            j2 = smc.j(l - ((long) (Math.max(0.0f, ye3Var.k - 1.0f) / 1.0E-7f)), ye3Var.h, j8);
                            ye3Var.h = j2;
                            long j10 = ye3Var.g;
                            if (j10 != -9223372036854775807L && j2 > j10) {
                                ye3Var.h = j10;
                                j2 = j10;
                            }
                        }
                        long j11 = l - j2;
                        if (Math.abs(j11) < ye3Var.a) {
                            ye3Var.k = 1.0f;
                        } else {
                            f4 = smc.h((f * j11) + 1.0f, ye3Var.j, ye3Var.i);
                            ye3Var.k = f4;
                        }
                    }
                    if (this.y.e().a != f4) {
                        lo8 lo8Var = new lo8(f4, this.Y.o.b);
                        this.h.g(16);
                        this.y.b(lo8Var);
                        w(this.Y.o, this.y.e().a, false, false);
                    }
                }
            }
        }
    }

    public final void C() {
        boolean c;
        if (y(this.H.l)) {
            g07 g07Var = this.H.l;
            long o = o(!g07Var.e ? 0L : g07Var.a.g());
            g07 g07Var2 = this.H.i;
            long j = t0(this.Y.a, g07Var.g.a) ? this.J.h : -9223372036854775807L;
            fp8 fp8Var = this.L;
            l2c l2cVar = this.Y.a;
            c67 c67Var = g07Var.g.a;
            float f = this.y.e().a;
            boolean z = this.Y.l;
            ah6 ah6Var = new ah6(fp8Var, l2cVar, c67Var, o, f, this.d0, j);
            c = this.f.c(ah6Var);
            g07 g07Var3 = this.H.i;
            if (!c && g07Var3.e && o < 500000 && this.x > 0) {
                g07Var3.a.n(this.Y.s);
                c = this.f.c(ah6Var);
            }
        } else {
            c = false;
        }
        this.f0 = c;
        if (c) {
            g07 g07Var4 = this.H.l;
            g07Var4.getClass();
            rh6 rh6Var = new rh6();
            rh6Var.a = this.n0 - g07Var4.p;
            float f2 = this.y.e().a;
            o7f.f(f2 > 0.0f || f2 == -3.4028235E38f);
            rh6Var.b = f2;
            long j2 = this.e0;
            o7f.f(j2 >= 0 || j2 == -9223372036854775807L);
            rh6Var.c = j2;
            sh6 sh6Var = new sh6(rh6Var);
            o7f.p(g07Var4.m == null);
            g07Var4.a.u(sh6Var);
        }
        x0();
    }

    public final void C0(l2c l2cVar, c67 c67Var, l2c l2cVar2, c67 c67Var2, long j, boolean z) {
        boolean t0 = t0(l2cVar, c67Var);
        Object obj = c67Var.a;
        if (!t0) {
            lo8 lo8Var = c67Var.c() ? lo8.d : this.Y.o;
            bf3 bf3Var = this.y;
            if (bf3Var.e().equals(lo8Var)) {
                return;
            }
            this.h.g(16);
            bf3Var.b(lo8Var);
            w(this.Y.o, lo8Var.a, false, false);
            return;
        }
        i2c i2cVar = this.w;
        int i = l2cVar.g(obj, i2cVar).c;
        k2c k2cVar = this.s;
        l2cVar.n(i, k2cVar);
        hz6 hz6Var = k2cVar.i;
        String str = smc.a;
        ye3 ye3Var = this.J;
        ye3Var.getClass();
        ye3Var.c = smc.T(hz6Var.a);
        ye3Var.f = smc.T(hz6Var.b);
        ye3Var.g = smc.T(hz6Var.c);
        float f = hz6Var.d;
        if (f == -3.4028235E38f) {
            f = 0.97f;
        }
        ye3Var.j = f;
        float f2 = hz6Var.e;
        if (f2 == -3.4028235E38f) {
            f2 = 1.03f;
        }
        ye3Var.i = f2;
        if (f == 1.0f && f2 == 1.0f) {
            ye3Var.c = -9223372036854775807L;
        }
        ye3Var.a();
        if (j != -9223372036854775807L) {
            ye3Var.d = l(l2cVar, obj, j);
            ye3Var.a();
            return;
        }
        if (!Objects.equals(!l2cVar2.p() ? l2cVar2.m(l2cVar2.g(c67Var2.a, i2cVar).c, k2cVar, 0L).a : null, k2cVar.a) || z) {
            ye3Var.d = -9223372036854775807L;
            ye3Var.a();
        }
    }

    public final void D() {
        i07 i07Var = this.H;
        i07Var.p();
        g07 g07Var = i07Var.m;
        if (g07Var != null) {
            es6 es6Var = g07Var.a;
            if ((!g07Var.d || g07Var.e) && !es6Var.d()) {
                l2c l2cVar = this.Y.a;
                if (g07Var.e) {
                    es6Var.v();
                }
                Iterator it = this.f.o.values().iterator();
                while (it.hasNext()) {
                    if (((ze3) it.next()).b) {
                        return;
                    }
                }
                if (!g07Var.d) {
                    long j = g07Var.g.b;
                    g07Var.d = true;
                    es6Var.q(this, j);
                    return;
                }
                rh6 rh6Var = new rh6();
                rh6Var.a = this.n0 - g07Var.p;
                float f = this.y.e().a;
                o7f.f(f > 0.0f || f == -3.4028235E38f);
                rh6Var.b = f;
                long j2 = this.e0;
                o7f.f(j2 >= 0 || j2 == -9223372036854775807L);
                rh6Var.c = j2;
                sh6 sh6Var = new sh6(rh6Var);
                o7f.p(g07Var.m == null);
                es6Var.u(sh6Var);
            }
        }
    }

    public final void D0(boolean z, boolean z2) {
        long j;
        this.d0 = z;
        if (!z || z2) {
            j = -9223372036854775807L;
        } else {
            this.F.getClass();
            j = SystemClock.elapsedRealtime();
        }
        this.e0 = j;
    }

    public final void E(int i) {
        y94 y94Var = this.Z;
        ko8 ko8Var = this.Y;
        boolean z = y94Var.a | (y94Var.b != ko8Var);
        y94Var.a = z;
        y94Var.b = ko8Var;
        if (z) {
            if (!ko8Var.a.p()) {
                ko8 ko8Var2 = this.Y;
                boolean z2 = ko8Var2.a.b(ko8Var2.b.a) != -1;
                Locale locale = Locale.US;
                ko8 ko8Var3 = this.Y;
                o7f.o(String.format(locale, "periodUid %s not found in timeline %s with size %d triggered by msg %d", ko8Var3.b.a, ko8Var3.a.getClass().getName(), Integer.valueOf(this.Y.a.o()), Integer.valueOf(i)), z2);
            }
            y94 y94Var2 = this.Z;
            r94 r94Var = this.G.b;
            r94Var.j.e(new a34(r94Var, y94Var2, (byte) 7));
            this.Z = new y94(this.Y);
        }
    }

    public final void F(int i) {
        tj9 tj9Var = this.a[i];
        try {
            g07 g07Var = this.H.i;
            g07Var.getClass();
            ei0 d = tj9Var.d(g07Var);
            d.getClass();
            a2a a2aVar = d.r;
            a2aVar.getClass();
            a2aVar.b();
        } catch (IOException | RuntimeException e) {
            byte b = tj9Var.a.b;
            if (b != 3 && b != 5) {
                throw e;
            }
            ncc nccVar = this.H.i.o;
            nqd.d("ExoPlayerImplInternal", "Disabling track due to error: ".concat(is4.c(((da4[]) nccVar.d)[i].n())), e);
            ncc nccVar2 = new ncc((sj9[]) ((sj9[]) nccVar.c).clone(), (da4[]) ((da4[]) nccVar.d).clone(), (pcc) nccVar.e, (ty4) nccVar.f);
            ((sj9[]) nccVar2.c)[i] = null;
            ((da4[]) nccVar2.d)[i] = null;
            h(i);
            g07 g07Var2 = this.H.i;
            g07Var2.a(nccVar2, this.Y.s, false, new boolean[g07Var2.j.length]);
        }
    }

    public final void G(int i, boolean z) {
        boolean[] zArr = this.c;
        if (zArr[i] != z) {
            zArr[i] = z;
            this.O.e(new s94((Object) this, i, z, (byte) 0));
        }
    }

    public final void H() {
        u(this.I.b(), true);
    }

    public final void I(x94 x94Var) {
        l2c b;
        this.Z.a(1);
        int i = x94Var.a;
        int i2 = x94Var.b;
        int i3 = x94Var.c;
        cua cuaVar = x94Var.d;
        p67 p67Var = this.I;
        ArrayList arrayList = p67Var.c;
        o7f.f(i >= 0 && i <= i2 && i2 <= arrayList.size() && i3 >= 0);
        p67Var.k = cuaVar;
        if (i == i2 || i == i3) {
            b = p67Var.b();
        } else {
            int min = Math.min(i, i3);
            int max = Math.max(((i2 - i) + i3) - 1, i2 - 1);
            int i4 = ((o67) arrayList.get(min)).d;
            smc.S(i, i2, i3, arrayList);
            while (min <= max) {
                o67 o67Var = (o67) arrayList.get(min);
                o67Var.d = i4;
                i4 += o67Var.a.o.e.o();
                min++;
            }
            b = p67Var.b();
        }
        u(b, false);
    }

    public final void J() {
        this.Z.a(1);
        O(false, false, false, true);
        af3 af3Var = this.f;
        ConcurrentHashMap concurrentHashMap = af3Var.o;
        long id = Thread.currentThread().getId();
        long j = af3Var.p;
        o7f.o("Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper).", j == -1 || j == id);
        af3Var.p = id;
        fp8 fp8Var = this.L;
        ze3 ze3Var = (ze3) concurrentHashMap.get(fp8Var);
        if (ze3Var == null) {
            ze3 ze3Var2 = new ze3();
            ze3Var2.a = 1;
            concurrentHashMap.put(fp8Var, ze3Var2);
        } else {
            ze3Var.a++;
        }
        ze3 ze3Var3 = (ze3) concurrentHashMap.get(fp8Var);
        ze3Var3.getClass();
        Integer num = (Integer) af3Var.n.get(fp8Var.a);
        int intValue = (num == null || num.intValue() == -1) ? -1 : num.intValue();
        if (intValue == -1) {
            intValue = 13107200;
        }
        ze3Var3.c = intValue;
        ze3Var3.b = false;
        o0(this.Y.a.p() ? 4 : 2);
        ko8 ko8Var = this.Y;
        boolean z = ko8Var.l;
        A0(this.Q.c(ko8Var.e, z), ko8Var.n, ko8Var.m, z);
        p67 p67Var = this.I;
        ArrayList arrayList = p67Var.c;
        o7f.p(!p67Var.l);
        for (int i = 0; i < arrayList.size(); i++) {
            o67 o67Var = (o67) arrayList.get(i);
            p67Var.e(o67Var);
            p67Var.h.add(o67Var);
        }
        p67Var.l = true;
        this.h.h(2);
    }

    public final void K(eu2 eu2Var) {
        fya fyaVar;
        try {
            O(true, false, true, false);
            L();
            af3 af3Var = this.f;
            fp8 fp8Var = this.L;
            ConcurrentHashMap concurrentHashMap = af3Var.o;
            ze3 ze3Var = (ze3) concurrentHashMap.get(fp8Var);
            if (ze3Var != null) {
                int i = ze3Var.a - 1;
                ze3Var.a = i;
                if (i == 0) {
                    concurrentHashMap.remove(fp8Var);
                    af3Var.d();
                }
            }
            if (af3Var.o.isEmpty()) {
                af3Var.p = -1L;
            }
            k10 k10Var = this.Q;
            k10Var.c = null;
            k10Var.a();
            k10Var.b(0);
            hg3 hg3Var = this.d;
            if (hg3Var.h != null) {
                o7f.o("DefaultTrackSelector is accessed on the wrong thread.", Thread.currentThread().equals(hg3Var.h));
            }
            if (Build.VERSION.SDK_INT >= 32 && (fyaVar = hg3Var.i) != null) {
                fyaVar.e();
                hg3Var.i = null;
            }
            hg3Var.a = null;
            hg3Var.b = null;
            o0(1);
        } finally {
            this.h.f();
            this.n.r();
            eu2Var.e();
        }
    }

    public final void L() {
        for (int i = 0; i < this.a.length; i++) {
            ei0 ei0Var = this.b[i];
            synchronized (ei0Var.a) {
                ei0Var.J = null;
            }
            tj9 tj9Var = this.a[i];
            ei0 ei0Var2 = tj9Var.a;
            o7f.p(ei0Var2.n == 0);
            ei0Var2.t();
            tj9Var.e = false;
            ei0 ei0Var3 = tj9Var.c;
            if (ei0Var3 != null) {
                o7f.p(ei0Var3.n == 0);
                ei0Var3.t();
                tj9Var.f = false;
            }
        }
    }

    public final void M(int i, int i2, cua cuaVar) {
        this.Z.a(1);
        p67 p67Var = this.I;
        p67Var.getClass();
        o7f.f(i >= 0 && i <= i2 && i2 <= p67Var.c.size());
        p67Var.k = cuaVar;
        p67Var.f(i, i2);
        u(p67Var.b(), false);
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
        float f = this.y.e().a;
        i07 i07Var = this.H;
        g07 g07Var = i07Var.i;
        g07 f2 = i07Var.f();
        ncc nccVar = null;
        g07 g07Var2 = g07Var;
        boolean z2 = true;
        while (g07Var2 != null && g07Var2.e) {
            ko8 ko8Var = this.Y;
            ncc j = g07Var2.j(f, ko8Var.a, ko8Var.l);
            ncc nccVar2 = g07Var2 == this.H.i ? j : nccVar;
            ncc nccVar3 = g07Var2.o;
            da4[] da4VarArr = (da4[]) j.d;
            boolean z3 = false;
            if (((da4[]) nccVar3.d).length == da4VarArr.length) {
                int i3 = 0;
                while (i3 < da4VarArr.length) {
                    if (j.p(nccVar3, i3)) {
                        i3++;
                        nccVar2 = nccVar2;
                        j = j;
                    }
                }
                ncc nccVar4 = nccVar2;
                if (g07Var2 == f2) {
                    z2 = false;
                }
                g07Var2 = g07Var2.m;
                nccVar = nccVar4;
            }
            i07 i07Var2 = this.H;
            if (z2) {
                g07 g07Var3 = i07Var2.i;
                boolean z4 = (i07Var2.s(g07Var3) & 1) != 0;
                boolean[] zArr = new boolean[this.a.length];
                nccVar2.getClass();
                long a = g07Var3.a(nccVar2, this.Y.s, z4, zArr);
                ko8 ko8Var2 = this.Y;
                if (ko8Var2.e == 4 || a == ko8Var2.s) {
                    z = false;
                } else {
                    z = false;
                    z3 = true;
                }
                ko8 ko8Var3 = this.Y;
                boolean z5 = z;
                i = 4;
                this.Y = x(ko8Var3.b, a, ko8Var3.c, ko8Var3.d, z3, 5);
                if (z3) {
                    Q(a, true);
                }
                g();
                boolean[] zArr2 = new boolean[this.a.length];
                int i4 = z5;
                while (true) {
                    tj9[] tj9VarArr = this.a;
                    if (i4 >= tj9VarArr.length) {
                        break;
                    }
                    int c = tj9VarArr[i4].c();
                    zArr2[i4] = this.a[i4].j();
                    tj9 tj9Var = this.a[i4];
                    a2a a2aVar = g07Var3.c[i4];
                    bf3 bf3Var = this.y;
                    long j2 = this.n0;
                    boolean z6 = zArr[i4];
                    ei0 ei0Var = tj9Var.a;
                    if (tj9.k(ei0Var)) {
                        if (a2aVar != ei0Var.r) {
                            tj9Var.a(ei0Var, bf3Var);
                        } else if (z6) {
                            ei0Var.D(j2, z5, true);
                        }
                    }
                    ei0 ei0Var2 = tj9Var.c;
                    if (ei0Var2 != null && tj9.k(ei0Var2)) {
                        if (a2aVar != ei0Var2.r) {
                            tj9Var.a(ei0Var2, bf3Var);
                        } else if (z6) {
                            ei0Var2.D(j2, z5, true);
                        }
                    }
                    if (c - this.a[i4].c() > 0) {
                        G(i4, z5);
                    }
                    this.l0 -= c - this.a[i4].c();
                    i4++;
                }
                k(this.n0, zArr2);
                a0(g07Var3);
            } else {
                i = 4;
                i07Var2.s(g07Var2);
                if (g07Var2.e) {
                    long max = Math.max(g07Var2.g.b, this.n0 - g07Var2.p);
                    if (this.P) {
                        int i5 = 0;
                        while (true) {
                            tj9[] tj9VarArr2 = this.a;
                            if (i5 < tj9VarArr2.length) {
                                if (this.H.k[i5] == g07Var2 && tj9VarArr2[i5].h(g07Var2)) {
                                    g();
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
                    if (this.Y.e == i2) {
                        C();
                        B0();
                        this.h.h(2);
                        return;
                    }
                    return;
                }
            }
            i2 = i;
            t(true);
            if (this.Y.e == i2) {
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
        l2c l2cVar;
        l2c l2cVar2;
        c67 c67Var;
        ecc eccVar;
        ncc nccVar;
        List list;
        this.h.g(2);
        this.V = false;
        if (this.W != null) {
            this.Z.a(1);
            this.W = null;
        }
        this.r0 = null;
        D0(false, true);
        bf3 bf3Var = this.y;
        bf3Var.b = false;
        gh2 gh2Var = (gh2) bf3Var.c;
        if (gh2Var.c) {
            gh2Var.a(gh2Var.f());
            gh2Var.c = false;
        }
        this.n0 = 1000000000000L;
        for (int i = 0; i < this.a.length; i++) {
            try {
                h(i);
            } catch (d94 | RuntimeException e) {
                nqd.d("ExoPlayerImplInternal", "Disable failed.", e);
            }
        }
        this.u0 = -9223372036854775807L;
        if (z) {
            for (tj9 tj9Var : this.a) {
                try {
                    tj9Var.n();
                } catch (RuntimeException e2) {
                    nqd.d("ExoPlayerImplInternal", "Reset failed.", e2);
                }
            }
        }
        this.l0 = 0;
        ko8 ko8Var = this.Y;
        c67 c67Var2 = ko8Var.b;
        long j4 = ko8Var.s;
        if (!this.Y.b.c()) {
            ko8 ko8Var2 = this.Y;
            i2c i2cVar = this.w;
            c67 c67Var3 = ko8Var2.b;
            l2c l2cVar3 = ko8Var2.a;
            if (!l2cVar3.p() && !l2cVar3.g(c67Var3.a, i2cVar).f) {
                j = this.Y.s;
                if (z2) {
                    j2 = j4;
                    j3 = j;
                    z5 = false;
                } else {
                    this.m0 = null;
                    Pair m = m(this.Y.a);
                    c67Var2 = (c67) m.first;
                    long longValue = ((Long) m.second).longValue();
                    z5 = c67Var2.equals(this.Y.b) ? false : true;
                    j2 = longValue;
                    j3 = -9223372036854775807L;
                }
                this.H.b();
                this.f0 = false;
                l2cVar = this.Y.a;
                if (z3 || !(l2cVar instanceof op8)) {
                    l2cVar2 = l2cVar;
                } else {
                    op8 op8Var = (op8) l2cVar;
                    cua cuaVar = this.I.k;
                    l2c[] l2cVarArr = op8Var.k;
                    l2c[] l2cVarArr2 = new l2c[l2cVarArr.length];
                    for (int i2 = 0; i2 < l2cVarArr.length; i2++) {
                        l2cVarArr2[i2] = new np8(l2cVarArr[i2]);
                    }
                    l2cVar2 = new op8(l2cVarArr2, op8Var.l, cuaVar);
                    if (c67Var2.b != -1) {
                        l2cVar2.g(c67Var2.a, this.w);
                        int i3 = this.w.c;
                        k2c k2cVar = this.s;
                        l2cVar2.m(i3, k2cVar, 0L);
                        if (k2cVar.a()) {
                            c67Var = new c67(c67Var2.d, c67Var2.a);
                            ko8 ko8Var3 = this.Y;
                            int i4 = ko8Var3.e;
                            d94 d94Var = z4 ? null : ko8Var3.f;
                            if (z5) {
                                eccVar = ecc.d;
                                nccVar = this.e;
                                zu5 zu5Var = bv5.b;
                                list = li9.e;
                            } else {
                                eccVar = ko8Var3.h;
                                nccVar = ko8Var3.i;
                                list = ko8Var3.j;
                            }
                            this.Y = new ko8(l2cVar2, c67Var, j3, j2, i4, d94Var, false, eccVar, nccVar, list, c67Var, ko8Var3.l, ko8Var3.m, ko8Var3.n, ko8Var3.o, j2, 0L, j2, 0L, false);
                            if (z3) {
                                i07 i07Var = this.H;
                                if (!i07Var.q.isEmpty()) {
                                    ArrayList arrayList = new ArrayList();
                                    for (int i5 = 0; i5 < i07Var.q.size(); i5++) {
                                        ((g07) i07Var.q.get(i5)).i();
                                    }
                                    i07Var.q = arrayList;
                                    i07Var.m = null;
                                    i07Var.p();
                                }
                                p67 p67Var = this.I;
                                HashMap hashMap = p67Var.g;
                                for (n67 n67Var : hashMap.values()) {
                                    try {
                                        n67Var.a.p(n67Var.b);
                                    } catch (RuntimeException e3) {
                                        nqd.d("MediaSourceList", "Failed to release child source.", e3);
                                    }
                                    bi0 bi0Var = n67Var.a;
                                    m67 m67Var = n67Var.c;
                                    bi0Var.s(m67Var);
                                    n67Var.a.r(m67Var);
                                }
                                hashMap.clear();
                                p67Var.h.clear();
                                p67Var.l = false;
                                return;
                            }
                            return;
                        }
                    }
                }
                c67Var = c67Var2;
                ko8 ko8Var32 = this.Y;
                int i42 = ko8Var32.e;
                if (z4) {
                }
                if (z5) {
                }
                this.Y = new ko8(l2cVar2, c67Var, j3, j2, i42, d94Var, false, eccVar, nccVar, list, c67Var, ko8Var32.l, ko8Var32.m, ko8Var32.n, ko8Var32.o, j2, 0L, j2, 0L, false);
                if (z3) {
                }
            }
        }
        j = this.Y.c;
        if (z2) {
        }
        this.H.b();
        this.f0 = false;
        l2cVar = this.Y.a;
        if (z3) {
        }
        l2cVar2 = l2cVar;
        c67Var = c67Var2;
        ko8 ko8Var322 = this.Y;
        int i422 = ko8Var322.e;
        if (z4) {
        }
        if (z5) {
        }
        this.Y = new ko8(l2cVar2, c67Var, j3, j2, i422, d94Var, false, eccVar, nccVar, list, c67Var, ko8Var322.l, ko8Var322.m, ko8Var322.n, ko8Var322.o, j2, 0L, j2, 0L, false);
        if (z3) {
        }
    }

    public final void P() {
        g07 g07Var = this.H.i;
        this.c0 = g07Var != null && g07Var.g.h && this.b0;
    }

    public final void Q(long j, boolean z) {
        g07 g07Var = this.H.i;
        long j2 = j + (g07Var == null ? 1000000000000L : g07Var.p);
        this.n0 = j2;
        ((gh2) this.y.c).a(j2);
        for (tj9 tj9Var : this.a) {
            long j3 = this.n0;
            ei0 d = tj9Var.d(g07Var);
            if (d != null) {
                d.D(j3, false, z);
            }
        }
        for (g07 g07Var2 = r0.i; g07Var2 != null; g07Var2 = g07Var2.m) {
            for (da4 da4Var : (da4[]) g07Var2.o.d) {
                if (da4Var != null) {
                    da4Var.s();
                }
            }
        }
    }

    public final void R(l2c l2cVar, l2c l2cVar2) {
        if (l2cVar.p() && l2cVar2.p()) {
            return;
        }
        ArrayList arrayList = this.E;
        int size = arrayList.size() - 1;
        if (size < 0) {
            Collections.sort(arrayList);
        } else {
            zu2.t(arrayList.get(size));
            throw null;
        }
    }

    public final void U(long j) {
        boolean z = this.M;
        long j2 = x0;
        if (!z) {
            if (!this.U) {
                if (this.Y.e != 3 || s0()) {
                    r2 = j2;
                }
                this.h.a.sendEmptyMessageAtTime(2, j + r2);
            }
            this.T.getClass();
        }
        r2 = this.Y.e != 3 ? j2 : 1000L;
        for (tj9 tj9Var : this.a) {
            long j3 = this.n0;
            long j4 = this.o0;
            ei0 ei0Var = tj9Var.c;
            ei0 ei0Var2 = tj9Var.a;
            long j5 = tj9.k(ei0Var2) ? ei0Var2.j(j3, j4) : Long.MAX_VALUE;
            if (ei0Var != null && ei0Var.n != 0) {
                j5 = Math.min(j5, ei0Var.j(j3, j4));
            }
            r2 = Math.min(r2, smc.i0(j5));
        }
        if (this.Y.m()) {
            g07 g07Var = this.H.i;
            if ((g07Var != null ? g07Var.m : null) != null) {
                if ((smc.T(r2) * this.Y.o.a) + this.n0 >= r1.e()) {
                    r2 = Math.min(r2, j2);
                }
            }
        }
        this.h.a.sendEmptyMessageAtTime(2, j + r2);
    }

    public final void V(boolean z) {
        c67 c67Var = this.H.i.g.a;
        long X = X(c67Var, this.Y.s, true, false);
        if (X != this.Y.s) {
            ko8 ko8Var = this.Y;
            this.Y = x(c67Var, X, ko8Var.c, ko8Var.d, z, 5);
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
    public final void W(aa4 aa4Var) {
        c67 u;
        boolean z;
        long j;
        long j2;
        boolean z2;
        c67 c67Var;
        long j3;
        long j4;
        long j5;
        long j6;
        ko8 ko8Var;
        int i;
        long j7;
        int i2;
        long j8;
        c67 c67Var2;
        long j9;
        long X;
        ko8 ko8Var2;
        c67 c67Var3;
        l2c l2cVar;
        long j10;
        ba4 ba4Var = this;
        if (ba4Var.V) {
            if (ba4Var.W != null) {
                ba4Var.X++;
                ba4Var.Z.a(1);
            }
            ba4Var.W = aa4Var;
            return;
        }
        ba4Var.Z.a(1);
        Pair S = S(ba4Var.Y.a, aa4Var, true, ba4Var.g0, ba4Var.h0, ba4Var.s, ba4Var.w);
        if (S == null) {
            Pair m = ba4Var.m(ba4Var.Y.a);
            u = (c67) m.first;
            j2 = ((Long) m.second).longValue();
            z = !ba4Var.Y.a.p();
            j = -9223372036854775807L;
        } else {
            Object obj = S.first;
            long longValue = ((Long) S.second).longValue();
            long j11 = aa4Var.c == -9223372036854775807L ? -9223372036854775807L : longValue;
            i07 i07Var = ba4Var.H;
            ko8 ko8Var3 = ba4Var.Y;
            u = i07Var.u(ko8Var3, ko8Var3.a, obj, longValue, true, false);
            if (u.c()) {
                ba4Var.Y.a.g(u.a, ba4Var.w);
                if (ba4Var.w.e(u.b) == u.c) {
                    ba4Var.w.getClass();
                    ha haVar = ha.c;
                }
                ba4Var.w.getClass();
                ha.c.a(u.b).getClass();
                z = true;
                j = Math.max(j11, 0L);
                j2 = 0;
            } else {
                z = aa4Var.c == -9223372036854775807L;
                j = j11;
                j2 = longValue;
            }
        }
        try {
            try {
                if (ba4Var.Y.a.p()) {
                    ba4Var.m0 = aa4Var;
                } else {
                    ko8 ko8Var4 = ba4Var.Y;
                    if (S == null) {
                        if (ko8Var4.e != 1) {
                            ba4Var.o0(4);
                        }
                        ba4Var.O(false, true, false, true);
                    } else {
                        try {
                            if (u.equals(ko8Var4.b)) {
                                try {
                                    g07 g07Var = ba4Var.H.i;
                                    if (g07Var == null || !g07Var.e || j2 == 0) {
                                        j6 = j2;
                                    } else {
                                        es6 es6Var = g07Var.a;
                                        long j12 = ba4Var.s.l;
                                        if (ba4Var.U && j12 != -9223372036854775807L) {
                                            ba4Var.T.getClass();
                                        }
                                        j6 = es6Var.h(j2, ba4Var.S);
                                    }
                                    if (smc.i0(j6) == smc.i0(ba4Var.Y.s) && ((i = (ko8Var = ba4Var.Y).e) == 2 || i == 3)) {
                                        j7 = ko8Var.s;
                                        i2 = 2;
                                        j8 = j7;
                                        z2 = z;
                                        c67Var2 = u;
                                        j9 = j;
                                        ba4Var.Y = ba4Var.x(c67Var2, j7, j9, j8, z2, i2);
                                    }
                                    z2 = z;
                                    c67Var = u;
                                    j5 = j;
                                } catch (Throwable th) {
                                    th = th;
                                    z2 = z;
                                    c67Var = u;
                                    j5 = j;
                                    j3 = j5;
                                    j4 = j2;
                                    ba4Var.Y = ba4Var.x(c67Var, j4, j3, j4, z2, 2);
                                    throw th;
                                }
                            } else {
                                z2 = z;
                                c67Var = u;
                                j5 = j;
                                j6 = j2;
                            }
                            ba4Var.C0(l2cVar, c67Var3, l2cVar, ko8Var2.b, j10, true);
                            c67Var2 = c67Var3;
                            j9 = j10;
                            j7 = X;
                            i2 = 2;
                            j8 = j7;
                            ba4Var = this;
                            ba4Var.Y = ba4Var.x(c67Var2, j7, j9, j8, z2, i2);
                        } catch (Throwable th2) {
                            th = th2;
                            c67Var = c67Var3;
                            j3 = j10;
                            j4 = X;
                            ba4Var.Y = ba4Var.x(c67Var, j4, j3, j4, z2, 2);
                            throw th;
                        }
                        X = ba4Var.X(c67Var, j6, ba4Var.z(), ba4Var.Y.e == 4);
                        z2 |= j2 != X;
                        ko8Var2 = ba4Var.Y;
                        c67Var3 = c67Var;
                        l2cVar = ko8Var2.a;
                        j10 = j5;
                    }
                }
                z2 = z;
                c67Var2 = u;
                j7 = j2;
                j9 = j;
                i2 = 2;
                j8 = j7;
                ba4Var = this;
                ba4Var.Y = ba4Var.x(c67Var2, j7, j9, j8, z2, i2);
            } catch (Throwable th3) {
                th = th3;
                z2 = z;
                c67Var = u;
                j4 = j2;
                j3 = j;
            }
        } catch (Throwable th4) {
            th = th4;
            z2 = z;
            c67Var = u;
            j3 = j;
        }
    }

    public final long X(c67 c67Var, long j, boolean z, boolean z2) {
        i07 i07Var;
        byte b;
        w0();
        boolean z3 = true;
        D0(false, true);
        if (z2 || this.Y.e == 3) {
            o0(2);
        }
        g07 g07Var = this.H.i;
        g07 g07Var2 = g07Var;
        while (g07Var2 != null && !c67Var.equals(g07Var2.g.a)) {
            g07Var2 = g07Var2.m;
        }
        if (z || g07Var != g07Var2 || (g07Var2 != null && g07Var2.p + j < 0)) {
            for (int i = 0; i < this.a.length; i++) {
                h(i);
            }
            this.u0 = -9223372036854775807L;
            if (g07Var2 != null) {
                while (true) {
                    i07Var = this.H;
                    if (i07Var.i == g07Var2) {
                        break;
                    }
                    i07Var.a();
                }
                i07Var.s(g07Var2);
                g07Var2.p = 1000000000000L;
                o7f.p(!z());
                k(this.H.d().e(), new boolean[this.a.length]);
                a0(g07Var2);
            }
        }
        g();
        if (this.U) {
            for (tj9 tj9Var : this.a) {
                if (tj9Var.j() && ((b = tj9Var.a.b) == 2 || b == 4)) {
                    this.V = true;
                    break;
                }
            }
        }
        i07 i07Var2 = this.H;
        if (g07Var2 != null) {
            i07Var2.s(g07Var2);
            if (!g07Var2.e) {
                g07Var2.g = g07Var2.g.b(j, -9223372036854775807L);
            } else if (g07Var2.f) {
                if (this.U) {
                    this.T.getClass();
                    if (!this.Y.a.p() && g07Var2.g.a.equals(this.Y.b)) {
                        long j2 = g07Var2.p + j;
                        boolean z4 = true;
                        for (tj9 tj9Var2 : this.a) {
                            if (tj9Var2.j()) {
                                ei0 d = tj9Var2.d(g07Var2);
                                z4 &= d != null && d.I(j2);
                            }
                        }
                        if (z4) {
                            es6 es6Var = g07Var2.a;
                            long j3 = this.Y.s;
                            b8a b8aVar = b8a.e;
                            if (es6Var.h(j3, b8aVar) == g07Var2.a.h(j, b8aVar)) {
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
        this.h.h(2);
        return j;
    }

    public final void Y(jp8 jp8Var) {
        jp8Var.getClass();
        erb erbVar = this.h;
        if (jp8Var.e != this.r) {
            erbVar.c(15, jp8Var).b();
            return;
        }
        synchronized (jp8Var) {
        }
        try {
            jp8Var.a.d(jp8Var.c, jp8Var.d);
            jp8Var.a(true);
            int i = this.Y.e;
            if (i == 3 || i == 2) {
                erbVar.h(2);
            }
        } catch (Throwable th) {
            jp8Var.a(true);
            throw th;
        }
    }

    public final void Z(jp8 jp8Var) {
        Looper looper = jp8Var.e;
        if (looper.getThread().isAlive()) {
            this.F.a(looper, null).e(new wy3(this, jp8Var));
        } else {
            nqd.f("TAG", "Trying to send message on a dead thread.");
            jp8Var.a(false);
        }
    }

    @Override // e07
    public final void a(f07 f07Var) {
        this.h.c(8, f07Var).b();
    }

    public final void a0(g07 g07Var) {
        for (int i = 0; i < this.a.length; i++) {
            g07Var.h[i] = true;
        }
    }

    @Override // fpc
    public final void b(long j, long j2, is4 is4Var, MediaFormat mediaFormat) {
        if (this.V) {
            this.h.a(37).b();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0057, code lost:
    
        if (r7.a == 1) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b0(y00 y00Var, boolean z) {
        byte b;
        fya fyaVar;
        ba4 ba4Var;
        hg3 hg3Var = this.d;
        if (!hg3Var.j.equals(y00Var)) {
            hg3Var.j = y00Var;
            if (hg3Var.g.A0 && Build.VERSION.SDK_INT >= 32 && (fyaVar = hg3Var.i) != null && fyaVar.b && (ba4Var = hg3Var.a) != null) {
                ba4Var.h.c(10, null).b();
            }
        }
        if (!z) {
            y00Var = null;
        }
        k10 k10Var = this.Q;
        if (!Objects.equals(k10Var.d, y00Var)) {
            k10Var.d = y00Var;
            if (y00Var != null) {
                int i = y00Var.c;
                b = 3;
                switch (i) {
                    case 0:
                        nqd.f("AudioFocusManager", "Specify a proper usage in the audio attributes for audio focus handling. Using AUDIOFOCUS_GAIN by default.");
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
                        ft8.q(i, "Unidentified audio usage: ", "AudioFocusManager");
                        break;
                    case 16:
                        b = 4;
                        break;
                }
                k10Var.f = b;
                o7f.e("Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.", b != 1 || b == 0);
            }
            b = 0;
            k10Var.f = b;
            o7f.e("Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.", b != 1 || b == 0);
        }
        ko8 ko8Var = this.Y;
        boolean z2 = ko8Var.l;
        A0(k10Var.c(ko8Var.e, z2), ko8Var.n, ko8Var.m, z2);
    }

    @Override // kha
    public final void c(lha lhaVar) {
        this.h.c(9, (f07) lhaVar).b();
    }

    public final void c0(int i) {
        for (tj9 tj9Var : this.a) {
            ei0 ei0Var = tj9Var.a;
            byte b = ei0Var.b;
            if (b == 1 || b == 2) {
                ei0Var.d(10, Integer.valueOf(i));
                ei0 ei0Var2 = tj9Var.c;
                if (ei0Var2 != null) {
                    ei0Var2.d(10, Integer.valueOf(i));
                }
            }
        }
    }

    public final void d(w94 w94Var, int i) {
        this.Z.a(1);
        p67 p67Var = this.I;
        if (i == -1) {
            i = p67Var.c.size();
        }
        u(p67Var.a(i, w94Var.a, w94Var.b), false);
    }

    public final void d0(boolean z, eu2 eu2Var) {
        if (this.i0 != z) {
            this.i0 = z;
            if (!z) {
                for (tj9 tj9Var : this.a) {
                    tj9Var.n();
                }
            }
        }
        if (eu2Var != null) {
            eu2Var.e();
        }
    }

    public final void e() {
        for (tj9 tj9Var : this.a) {
            f4a f4aVar = this.U ? this.T : null;
            tj9Var.a.d(18, f4aVar);
            ei0 ei0Var = tj9Var.c;
            if (ei0Var != null) {
                ei0Var.d(18, f4aVar);
            }
        }
    }

    public final void e0(u94 u94Var) {
        for (tj9 tj9Var : this.a) {
            ei0 ei0Var = tj9Var.a;
            if (ei0Var.b == 4) {
                ei0Var.d(23, u94Var);
                ei0 ei0Var2 = tj9Var.c;
                if (ei0Var2 != null) {
                    ei0Var2.d(23, u94Var);
                }
            }
        }
    }

    public final boolean f() {
        if (this.P) {
            for (tj9 tj9Var : this.a) {
                if (tj9Var.g()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void f0(w94 w94Var) {
        this.Z.a(1);
        int i = w94Var.c;
        cua cuaVar = w94Var.b;
        ArrayList arrayList = w94Var.a;
        if (i != -1) {
            this.m0 = new aa4(new op8(arrayList, cuaVar), w94Var.c, w94Var.d);
        }
        p67 p67Var = this.I;
        ArrayList arrayList2 = p67Var.c;
        p67Var.f(0, arrayList2.size());
        u(p67Var.a(arrayList2.size(), arrayList, cuaVar), false);
    }

    public final void g() {
        ei0 ei0Var;
        if (this.P && f()) {
            for (tj9 tj9Var : this.a) {
                int c = tj9Var.c();
                bf3 bf3Var = this.y;
                if (tj9Var.g()) {
                    byte b = tj9Var.d;
                    byte b2 = 1;
                    boolean z = b == 5 || b == 2;
                    if (b != 5 && b != 3) {
                        b2 = 0;
                    }
                    if (z) {
                        try {
                            ei0Var = tj9Var.a;
                        } catch (RuntimeException e) {
                            nqd.d("RendererHolder", "Disable prewarming failed.", e);
                        }
                    } else {
                        ei0Var = tj9Var.c;
                        ei0Var.getClass();
                    }
                    tj9Var.a(ei0Var, bf3Var);
                    try {
                        tj9Var.l(z);
                    } catch (RuntimeException e2) {
                        nqd.d("RendererHolder", "Reset prewarming failed.", e2);
                    }
                    tj9Var.d = b2;
                }
                this.l0 -= c - tj9Var.c();
            }
            this.u0 = -9223372036854775807L;
        }
    }

    public final void g0(boolean z) {
        this.b0 = z;
        P();
        if (this.c0 && z()) {
            V(true);
            t(false);
        }
    }

    public final void h(int i) {
        tj9[] tj9VarArr = this.a;
        int c = tj9VarArr[i].c();
        tj9 tj9Var = tj9VarArr[i];
        ei0 ei0Var = tj9Var.a;
        bf3 bf3Var = this.y;
        tj9Var.a(ei0Var, bf3Var);
        ei0 ei0Var2 = tj9Var.c;
        if (ei0Var2 != null) {
            byte b = tj9Var.d;
            boolean z = true;
            if (b != 5 && b != 1 && b != 3) {
                z = false;
            }
            tj9Var.a(ei0Var2, bf3Var);
            tj9Var.l(false);
            if (z) {
                ei0 ei0Var3 = tj9Var.a;
                ei0Var2.getClass();
                ei0Var2.d(17, ei0Var3);
            }
        }
        tj9Var.d = (byte) 0;
        G(i, false);
        this.l0 -= c;
    }

    public final void h0(lo8 lo8Var) {
        this.h.g(16);
        bf3 bf3Var = this.y;
        bf3Var.b(lo8Var);
        lo8 e = bf3Var.e();
        w(e, e.a, true, true);
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i;
        erb erbVar;
        int i2;
        g07 g07Var;
        c67 c67Var;
        try {
            switch (message.what) {
                case 1:
                    boolean z = message.arg1 != 0;
                    int i3 = message.arg2;
                    this.Z.a(1);
                    A0(this.Q.c(this.Y.e, z), i3 >> 4, i3 & 15, z);
                    break;
                case 2:
                    i();
                    break;
                case 3:
                    W((aa4) message.obj);
                    break;
                case 4:
                    h0((lo8) message.obj);
                    break;
                case 5:
                    this.S = (b8a) message.obj;
                    break;
                case 6:
                    v0(false, true);
                    break;
                case 7:
                    K((eu2) message.obj);
                    return true;
                case 8:
                    v((f07) message.obj);
                    break;
                case 9:
                    r((f07) message.obj);
                    break;
                case 10:
                    this.d.i((mcc) message.obj);
                    N();
                    break;
                case 11:
                    j0(message.arg1);
                    break;
                case 12:
                    m0(message.arg1 != 0);
                    break;
                case 13:
                    d0(message.arg1 != 0, (eu2) message.obj);
                    break;
                case 14:
                    Y((jp8) message.obj);
                    break;
                case 15:
                    Z((jp8) message.obj);
                    break;
                case 16:
                    lo8 lo8Var = (lo8) message.obj;
                    w(lo8Var, lo8Var.a, true, false);
                    break;
                case 17:
                    f0((w94) message.obj);
                    break;
                case 18:
                    d((w94) message.obj, message.arg1);
                    break;
                case 19:
                    I((x94) message.obj);
                    break;
                case 20:
                    M(message.arg1, message.arg2, (cua) message.obj);
                    break;
                case 21:
                    n0((cua) message.obj);
                    break;
                case 22:
                    H();
                    break;
                case 23:
                    g0(message.arg1 != 0);
                    break;
                case 24:
                    this.R = message.arg1 != 0;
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
                    i0((f94) message.obj);
                    break;
                case 29:
                    J();
                    break;
                case uv7.S /* 30 */:
                    Pair pair = (Pair) message.obj;
                    q0(pair.first, (eu2) pair.second);
                    break;
                case 31:
                    b0((y00) message.obj, message.arg1 != 0);
                    break;
                case 32:
                    r0(((Float) message.obj).floatValue());
                    break;
                case 33:
                    p(message.arg1);
                    break;
                case 34:
                    q();
                    break;
                case 35:
                    p0((fpc) message.obj);
                    break;
                case 36:
                    k0(((Boolean) message.obj).booleanValue());
                    break;
                case 37:
                    this.V = false;
                    aa4 aa4Var = this.W;
                    if (aa4Var != null) {
                        W(aa4Var);
                        this.W = null;
                        break;
                    }
                    break;
                case 38:
                    l0((f4a) message.obj);
                    break;
                case 39:
                    e0((u94) message.obj);
                    break;
                case 40:
                    c0(message.arg1);
                    break;
                default:
                    return false;
            }
        } catch (d94 e) {
            e = e;
            byte b = e.d;
            i07 i07Var = this.H;
            if (b == 1 && e.r == null) {
                tj9 tj9Var = this.a[e.f];
                g07 g07Var2 = i07Var.i;
                while (true) {
                    if (g07Var2 == null) {
                        g07Var2 = i07Var.d();
                        break;
                    }
                    if (tj9Var.i(g07Var2)) {
                        break;
                    }
                    g07Var2 = g07Var2.m;
                }
                if (g07Var2 != null) {
                    e = e.a(g07Var2.g.a);
                }
            }
            int i4 = e.f;
            byte b2 = e.d;
            erb erbVar2 = this.h;
            if (b2 == 1 && (c67Var = e.r) != null && A(i4, c67Var)) {
                this.v0 = true;
                g();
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
                if (this.Y.e != 4) {
                    C();
                    erbVar2.h(2);
                }
            } else {
                d94 d94Var = this.r0;
                if (d94Var != null) {
                    d94Var.addSuppressed(e);
                    e = this.r0;
                }
                if (e.d != 1 || i07Var.i == i07Var.f()) {
                    erbVar = erbVar2;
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
                    o7f.k(g07Var);
                    E(message.what);
                    h07 h07Var = g07Var.g;
                    c67 c67Var2 = h07Var.a;
                    long j = h07Var.b;
                    erbVar = erbVar2;
                    this.Y = x(c67Var2, j, h07Var.d, j, true, 0);
                }
                if (e.s && (this.r0 == null || (i2 = e.a) == 5004 || i2 == 5003)) {
                    nqd.g("ExoPlayerImplInternal", "Recoverable renderer error", e);
                    if (this.r0 == null) {
                        this.r0 = e;
                    }
                    drb c = erbVar.c(25, e);
                    Handler handler = erbVar.a;
                    Message message2 = c.a;
                    message2.getClass();
                    handler.sendMessageAtFrontOfQueue(message2);
                    c.a();
                } else {
                    nqd.d("ExoPlayerImplInternal", "Playback error", e);
                    v0(true, false);
                    this.Y = this.Y.f(e);
                }
            }
        } catch (fa3 e2) {
            s(e2, e2.a);
        } catch (iu3 e3) {
            s(e3, e3.a);
        } catch (IOException e4) {
            s(e4, 2000);
        } catch (RuntimeException e5) {
            d94 d94Var2 = new d94(2, e5, ((e5 instanceof IllegalStateException) || (e5 instanceof IllegalArgumentException)) ? 1004 : 1000);
            nqd.d("ExoPlayerImplInternal", "Playback error", d94Var2);
            v0(true, false);
            this.Y = this.Y.f(d94Var2);
        } catch (ti0 e6) {
            s(e6, 1002);
        } catch (y68 e7) {
            boolean z2 = e7.a;
            byte b3 = e7.b;
            if (b3 == 1) {
                i = z2 ? 3001 : 3003;
            } else {
                if (b3 == 4) {
                    i = z2 ? 3002 : 3004;
                }
                s(e7, r3);
            }
            r3 = i;
            s(e7, r3);
        }
        E(message.what);
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:489:0x088a, code lost:
    
        if (r4 >= r5.c) goto L468;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x02f9, code lost:
    
        if (((long) ((r4.e() - r30.n0) / r30.y.e().a)) <= r18) goto L151;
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
    public final void i() {
        long j;
        int i;
        boolean z;
        boolean z2;
        long j2;
        boolean z3;
        ko8 ko8Var;
        long j3;
        boolean z4;
        boolean z5;
        long j4;
        boolean z6;
        boolean z7;
        ko8 ko8Var2;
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
        tj9[] tj9VarArr;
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
        ncc nccVar;
        long j7;
        boolean z12;
        this.F.getClass();
        long uptimeMillis = SystemClock.uptimeMillis();
        this.h.g(2);
        ko8 ko8Var3 = this.Y;
        int i8 = ko8Var3.e;
        if (i8 == 1 || i8 == 4) {
            return;
        }
        int i9 = 0;
        if (ko8Var3.a.p() || !this.I.l) {
            j = uptimeMillis;
            i = 5;
        } else {
            this.H.r(this.n0);
            i07 i07Var2 = this.H;
            g07 g07Var6 = i07Var2.l;
            if (g07Var6 == null || (!g07Var6.g.i && g07Var6.g() && i07Var2.l.g.e != -9223372036854775807L && i07Var2.n < 100)) {
                i07 i07Var3 = this.H;
                long j8 = this.n0;
                ko8 ko8Var4 = this.Y;
                j5 = -9223372036854775807L;
                g07 g07Var7 = i07Var3.l;
                if (g07Var7 == null) {
                    j = uptimeMillis;
                    e = i07Var3.h(ko8Var4.a, ko8Var4.b, ko8Var4.c, ko8Var4.s, -9223372036854775807L);
                } else {
                    j = uptimeMillis;
                    e = i07Var3.e(ko8Var4.a, g07Var7, j8);
                }
                if (e != null) {
                    i07 i07Var4 = this.H;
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
                        ba4 ba4Var = (ba4) i07Var4.e.b;
                        ei0[] ei0VarArr = ba4Var.b;
                        hg3 hg3Var = ba4Var.d;
                        af3 af3Var = ba4Var.f;
                        fp8 fp8Var = ba4Var.L;
                        af3Var.getClass();
                        y37 y37Var = new y37(af3Var, fp8Var);
                        p67 p67Var = ba4Var.I;
                        ncc nccVar2 = ba4Var.e;
                        ba4Var.t0.getClass();
                        g07Var = new g07(ei0VarArr, j9, hg3Var, y37Var, p67Var, e, nccVar2);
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
                        g07Var.a.q(this, j12);
                    } else if (g07Var.e) {
                        this.h.c(8, g07Var.a).b();
                    }
                    if (this.H.i == g07Var) {
                        Q(e.b, true);
                    }
                    t(false);
                }
            } else {
                j5 = -9223372036854775807L;
                j = uptimeMillis;
            }
            if (this.f0) {
                this.f0 = y(this.H.l);
                x0();
            } else {
                C();
            }
            i07 i07Var5 = this.H;
            long j13 = 10000000;
            if (!this.c0 && this.P && !this.v0 && !f() && (c = i07Var5.c()) != null && c == i07Var5.d() && (g07Var5 = c.m) != null && (z11 = g07Var5.e)) {
                o7f.p(z11);
                if (((long) ((g07Var5.e() - this.n0) / this.y.e().a)) > 10000000) {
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
                    tj9[] tj9VarArr2 = this.a;
                    i9 = 0;
                    g07 c2 = i07Var5.c();
                    if (c2 != null) {
                        ncc nccVar3 = c2.o;
                        boolean z13 = false;
                        while (i9 < tj9VarArr2.length) {
                            if (nccVar3.q(i9)) {
                                tj9 tj9Var = tj9VarArr2[i9];
                                if (tj9Var.c == null || tj9Var.g()) {
                                    nccVar = nccVar3;
                                    j7 = j13;
                                    z12 = false;
                                } else {
                                    tj9 tj9Var2 = tj9VarArr2[i9];
                                    o7f.p(!tj9Var2.g());
                                    if (tj9.k(tj9Var2.a)) {
                                        tj9Var2.d = (byte) 4;
                                    } else {
                                        ei0 ei0Var = tj9Var2.c;
                                        if (ei0Var != null && ei0Var.n != 0) {
                                            tj9Var2.d = (byte) 5;
                                        } else if (tj9Var2.d == 0) {
                                            tj9Var2.d = (byte) 2;
                                        } else {
                                            tj9Var2.d = (byte) 3;
                                        }
                                    }
                                    nccVar = nccVar3;
                                    j7 = j13;
                                    z12 = false;
                                    j(c2, i9, false, c2.e());
                                }
                            } else {
                                nccVar = nccVar3;
                                j7 = j13;
                                z12 = z13;
                            }
                            i9++;
                            z13 = z12;
                            nccVar3 = nccVar;
                            j13 = j7;
                        }
                        j6 = j13;
                        boolean z14 = z13;
                        i3 = z14;
                        if (f()) {
                            this.u0 = c2.a.p();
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
                boolean z15 = this.P;
                tj9[] tj9VarArr3 = this.a;
                i07 i07Var6 = this.H;
                d = i07Var6.d();
                if (d != null) {
                    if (d.m != null && !this.c0) {
                        g07 d3 = i07Var6.d();
                        if (d3.e) {
                            tj9[] tj9VarArr4 = this.a;
                            int length = tj9VarArr4.length;
                            int i12 = i3;
                            while (true) {
                                if (i12 < length) {
                                    tj9 tj9Var3 = tj9VarArr4[i12];
                                    if (!tj9Var3.e(d3, tj9Var3.a) || !tj9Var3.e(d3, tj9Var3.c)) {
                                        break;
                                    } else {
                                        i12++;
                                    }
                                } else if (!f() || i07Var6.c() != i07Var6.d()) {
                                    g07 g07Var11 = d.m;
                                    if (g07Var11.e || this.n0 >= g07Var11.e()) {
                                        boolean z16 = d.m.e;
                                        if (z16) {
                                            o7f.p(z16);
                                        }
                                        ncc nccVar4 = d.o;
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
                                        ncc nccVar5 = g07Var15.o;
                                        l2c l2cVar = this.Y.a;
                                        long j14 = j5;
                                        C0(l2cVar, g07Var15.g.a, l2cVar, d.g.a, -9223372036854775807L, false);
                                        if (g07Var15.e && ((z15 && this.u0 != j14) || g07Var15.a.p() != j14)) {
                                            this.u0 = j14;
                                            boolean z17 = z15 && !this.v0;
                                            if (z17) {
                                                int i14 = 0;
                                                while (true) {
                                                    if (i14 >= tj9VarArr3.length) {
                                                        break;
                                                    }
                                                    boolean q = nccVar5.q(i14);
                                                    da4[] da4VarArr = (da4[]) nccVar5.d;
                                                    if (q && tj9VarArr3[i14].a.b != -2 && !wm7.a(da4VarArr[i14].n().t, da4VarArr[i14].n().l) && !tj9VarArr3[i14].g()) {
                                                        z17 = false;
                                                        break;
                                                    }
                                                    i14++;
                                                }
                                            }
                                            if (!z17) {
                                                long e2 = g07Var15.e();
                                                int length2 = tj9VarArr3.length;
                                                int i15 = 0;
                                                while (i15 < length2) {
                                                    tj9 tj9Var4 = tj9VarArr3[i15];
                                                    ei0 ei0Var2 = tj9Var4.c;
                                                    ei0 ei0Var3 = tj9Var4.a;
                                                    if (tj9.k(ei0Var3) && (b6 = tj9Var4.d) != 5 && b6 != 2) {
                                                        tj9.o(ei0Var3, e2);
                                                    }
                                                    if (ei0Var2 == null || ei0Var2.n == 0 || (b5 = tj9Var4.d) == 4 || b5 == 3) {
                                                        g07Var4 = g07Var15;
                                                    } else {
                                                        g07Var4 = g07Var15;
                                                        tj9.o(ei0Var2, e2);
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
                                        for (tj9 tj9Var5 : tj9VarArr3) {
                                            long e3 = g07Var15.e();
                                            ei0 ei0Var4 = tj9Var5.a;
                                            int i16 = tj9Var5.b;
                                            boolean q2 = nccVar4.q(i16);
                                            boolean q3 = nccVar5.q(i16);
                                            ei0 ei0Var5 = tj9Var5.c;
                                            if (ei0Var5 == null || (b4 = tj9Var5.d) == 4 || b4 == 3 || (b4 == 0 && tj9.k(ei0Var4))) {
                                                ei0Var5 = ei0Var4;
                                            }
                                            if (q2 && !ei0Var5.E) {
                                                boolean z18 = ei0Var4.b == -2;
                                                sj9 sj9Var = ((sj9[]) nccVar4.c)[i16];
                                                sj9 sj9Var2 = ((sj9[]) nccVar5.c)[i16];
                                                if (!q3 || !Objects.equals(sj9Var2, sj9Var) || z18 || tj9Var5.g()) {
                                                    tj9.o(ei0Var5, e3);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else if (d.g.i || this.c0) {
                        for (tj9 tj9Var6 : tj9VarArr3) {
                            if (tj9Var6.i(d)) {
                                ei0 d4 = tj9Var6.d(d);
                                d4.getClass();
                                if (d4.m()) {
                                    long j15 = d.g.e;
                                    long j16 = (j15 == j5 || j15 == Long.MIN_VALUE) ? j5 : j15 + d.p;
                                    ei0 d5 = tj9Var6.d(d);
                                    d5.getClass();
                                    tj9.o(d5, j16);
                                }
                            }
                        }
                    }
                }
                i07 i07Var7 = this.H;
                d2 = i07Var7.d();
                if (d2 != null && i07Var7.i != d2) {
                    for (i7 = 0; i7 < this.a.length; i7++) {
                        if (!d2.h[i7]) {
                            g07 d6 = i07Var7.d();
                            ncc nccVar6 = d6.o;
                            tj9[] tj9VarArr5 = this.a;
                            boolean z19 = true;
                            for (tj9 tj9Var7 : tj9VarArr5) {
                                int c3 = tj9Var7.c();
                                bf3 bf3Var = this.y;
                                int m = tj9Var7.m(tj9Var7.a, d6, nccVar6, bf3Var);
                                int m2 = tj9Var7.m(tj9Var7.c, d6, nccVar6, bf3Var);
                                if (m == 1) {
                                    m = m2;
                                }
                                if ((m & 2) != 0 && (z10 = this.k0) && z10) {
                                    this.k0 = false;
                                    if (this.Y.p) {
                                        this.h.h(2);
                                    }
                                }
                                this.l0 -= c3 - tj9Var7.c();
                                z19 &= (m & 1) != 0;
                            }
                            if (z19) {
                                for (int i17 = 0; i17 < tj9VarArr5.length; i17++) {
                                    if (nccVar6.q(i17) && !tj9VarArr5[i17].i(d6)) {
                                        j(d6, i17, false, d6.e());
                                    }
                                }
                            }
                            b2 = 3;
                            if (z19) {
                                a0(i07Var7.d());
                            }
                            tj9VarArr = this.a;
                            i07Var = this.H;
                            z8 = false;
                            loop9: while (s0() && !this.c0 && (g07Var2 = i07Var.i) != null && (g07Var3 = g07Var2.m) != null && this.n0 >= g07Var3.e()) {
                                for (i4 = 0; i4 < this.a.length; i4++) {
                                    if (!g07Var3.h[i4]) {
                                        break loop9;
                                    }
                                }
                                if (z8) {
                                    E(-1);
                                }
                                this.v0 = false;
                                a = i07Var.a();
                                a.getClass();
                                if (this.Y.b.a.equals(a.g.a.a)) {
                                    c67 c67Var = this.Y.b;
                                    if (c67Var.b == -1) {
                                        c67 c67Var2 = a.g.a;
                                        if (c67Var2.b == -1 && c67Var.e != c67Var2.e) {
                                            z9 = true;
                                            h07 h07Var2 = a.g;
                                            c67 c67Var3 = h07Var2.a;
                                            boolean z20 = z9;
                                            long j17 = h07Var2.b;
                                            b3 = b2;
                                            this.Y = x(c67Var3, j17, h07Var2.d, j17, !z20, 0);
                                            P();
                                            B0();
                                            for (i5 = 0; i5 < tj9VarArr.length; i5++) {
                                                if ((!this.P ? false : this.a[i5].g()) && a == i07Var.k[i5]) {
                                                    tj9 tj9Var8 = tj9VarArr[i5];
                                                    byte b7 = tj9Var8.d;
                                                    if (b7 == 4 || b7 == 5) {
                                                        boolean z21 = b7 == 5;
                                                        ei0 ei0Var6 = tj9Var8.a;
                                                        ei0 ei0Var7 = tj9Var8.c;
                                                        if (z21) {
                                                            ei0Var7.getClass();
                                                            ei0Var7.d(17, ei0Var6);
                                                        } else {
                                                            ei0Var7.getClass();
                                                            ei0Var6.d(17, ei0Var7);
                                                        }
                                                        tj9Var8.d = tj9Var8.d == 5 ? (byte) 0 : (byte) 1;
                                                    } else if (b7 == 2) {
                                                        tj9Var8.d = (byte) 0;
                                                    } else if (b7 == b3) {
                                                        tj9Var8.d = (byte) 1;
                                                    }
                                                }
                                            }
                                            if (this.Y.e == b3) {
                                                u0();
                                            }
                                            ncc nccVar7 = i07Var.i.o;
                                            for (i6 = 0; i6 < tj9VarArr.length; i6++) {
                                                if (nccVar7.q(i6)) {
                                                    tj9 tj9Var9 = tj9VarArr[i6];
                                                    ei0 ei0Var8 = tj9Var9.c;
                                                    ei0 ei0Var9 = tj9Var9.a;
                                                    if (tj9.k(ei0Var9)) {
                                                        ei0Var9.i();
                                                    } else if (ei0Var8 != null && ei0Var8.n != 0) {
                                                        ei0Var8.i();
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
                                c67 c67Var32 = h07Var22.a;
                                boolean z202 = z9;
                                long j172 = h07Var22.b;
                                b3 = b2;
                                this.Y = x(c67Var32, j172, h07Var22.d, j172, !z202, 0);
                                P();
                                B0();
                                while (i5 < tj9VarArr.length) {
                                }
                                if (this.Y.e == b3) {
                                }
                                ncc nccVar72 = i07Var.i.o;
                                while (i6 < tj9VarArr.length) {
                                }
                                b2 = b3;
                                z8 = true;
                            }
                            i = 5;
                            this.t0.getClass();
                        }
                    }
                }
                b2 = 3;
                tj9VarArr = this.a;
                i07Var = this.H;
                z8 = false;
                loop9: while (s0()) {
                    while (i4 < this.a.length) {
                    }
                    if (z8) {
                    }
                    this.v0 = false;
                    a = i07Var.a();
                    a.getClass();
                    if (this.Y.b.a.equals(a.g.a.a)) {
                    }
                    z9 = false;
                    h07 h07Var222 = a.g;
                    c67 c67Var322 = h07Var222.a;
                    boolean z2022 = z9;
                    long j1722 = h07Var222.b;
                    b3 = b2;
                    this.Y = x(c67Var322, j1722, h07Var222.d, j1722, !z2022, 0);
                    P();
                    B0();
                    while (i5 < tj9VarArr.length) {
                    }
                    if (this.Y.e == b3) {
                    }
                    ncc nccVar722 = i07Var.i.o;
                    while (i6 < tj9VarArr.length) {
                    }
                    b2 = b3;
                    z8 = true;
                }
                i = 5;
                this.t0.getClass();
            }
            j6 = 10000000;
            i3 = i9;
            boolean z152 = this.P;
            tj9[] tj9VarArr32 = this.a;
            i07 i07Var62 = this.H;
            d = i07Var62.d();
            if (d != null) {
            }
            i07 i07Var72 = this.H;
            d2 = i07Var72.d();
            if (d2 != null) {
                while (i7 < this.a.length) {
                }
            }
            b2 = 3;
            tj9VarArr = this.a;
            i07Var = this.H;
            z8 = false;
            loop9: while (s0()) {
            }
            i = 5;
            this.t0.getClass();
        }
        g07 g07Var17 = this.H.i;
        long j18 = j;
        if (g07Var17 == null) {
            U(j18);
            return;
        }
        Trace.beginSection("doSomeWork");
        B0();
        if (g07Var17.e) {
            this.F.getClass();
            this.o0 = smc.T(SystemClock.elapsedRealtime());
            g07Var17.a.n(this.Y.s - this.x);
            int i18 = 0;
            boolean z22 = false;
            z = true;
            z2 = true;
            while (true) {
                tj9[] tj9VarArr6 = this.a;
                if (i18 >= tj9VarArr6.length) {
                    break;
                }
                tj9 tj9Var10 = tj9VarArr6[i18];
                if (tj9Var10.c() == 0) {
                    G(i18, false);
                } else {
                    long j19 = this.n0;
                    long j20 = this.o0;
                    ei0 ei0Var10 = tj9Var10.c;
                    ei0 ei0Var11 = tj9Var10.a;
                    if (tj9.k(ei0Var11)) {
                        ei0Var11.B(j19, j20);
                    }
                    if (ei0Var10 != null && ei0Var10.n != 0) {
                        ei0Var10.B(j19, j20);
                    }
                    boolean z23 = z2 && tj9Var10.f();
                    boolean z24 = (this.V && tj9Var10.j() && ((b = tj9Var10.a.b) == 2 || b == 4) && !tj9Var10.f()) ? true : z22;
                    ei0 d7 = tj9Var10.d(g07Var17);
                    boolean z25 = d7 == null || d7.m() || d7.o() || d7.n();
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
            if (this.V && !z22 && !this.h.a.hasMessages(37)) {
                this.h.a(37).b();
            }
        } else {
            g07Var17.a.k();
            z = true;
            z2 = true;
        }
        long j21 = g07Var17.g.e;
        if (z2 && g07Var17.e) {
            j2 = -9223372036854775807L;
            if (j21 == -9223372036854775807L || j21 <= this.Y.s) {
                z3 = true;
                if (z3 && this.c0) {
                    this.c0 = false;
                    int i19 = this.Y.n;
                    this.Z.a(0);
                    A0(this.Q.c(this.Y.e, false), i19, i, false);
                }
                if (z3 || !g07Var17.g.i) {
                    ko8Var = this.Y;
                    if (ko8Var.e != 2) {
                        i07 i07Var8 = this.H;
                        if (this.l0 == 0) {
                            z6 = B();
                            j3 = j2;
                        } else {
                            if (z) {
                                if (ko8Var.g) {
                                    g07 g07Var18 = i07Var8.i;
                                    long j22 = t0(ko8Var.a, g07Var18.g.a) ? this.J.h : j2;
                                    g07 g07Var19 = i07Var8.l;
                                    boolean z26 = g07Var19.g() && g07Var19.g.i;
                                    boolean z27 = g07Var19.g.a.c() && !g07Var19.e;
                                    if (!z26 && !z27) {
                                        long o = o(g07Var19.d());
                                        af3 af3Var2 = this.f;
                                        fp8 fp8Var2 = this.L;
                                        l2c l2cVar2 = this.Y.a;
                                        c67 c67Var4 = g07Var18.g.a;
                                        float f = this.y.e().a;
                                        j3 = j2;
                                        boolean z28 = this.Y.l;
                                        boolean z29 = this.d0;
                                        af3Var2.getClass();
                                        long j23 = j22;
                                        iz6 iz6Var = l2cVar2.m(l2cVar2.g(c67Var4.a, af3Var2.b).c, af3Var2.a, 0L).b.b;
                                        if (iz6Var != null) {
                                            String scheme = iz6Var.a.getScheme();
                                            if (TextUtils.isEmpty(scheme) || af3.q.contains(scheme)) {
                                                z5 = true;
                                                long H = smc.H(o, f);
                                                j4 = !z29 ? z5 ? af3Var2.k : af3Var2.j : z5 ? af3Var2.i : af3Var2.h;
                                                if (j23 != j3) {
                                                    j4 = Math.min(j23 / 2, j4);
                                                }
                                                if (j4 > 0 && H < j4) {
                                                    if (!(!z5 ? af3Var2.l : false)) {
                                                        int b8 = af3Var2.b(fp8Var2);
                                                        ze3 ze3Var = (ze3) af3Var2.o.get(fp8Var2);
                                                        ze3Var.getClass();
                                                    }
                                                }
                                                z6 = true;
                                            }
                                        }
                                        z5 = false;
                                        long H2 = smc.H(o, f);
                                        if (!z29) {
                                        }
                                        if (j23 != j3) {
                                        }
                                        if (j4 > 0) {
                                            if (!(!z5 ? af3Var2.l : false)) {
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
                            this.r0 = null;
                            if (s0()) {
                                D0(false, false);
                                bf3 bf3Var2 = this.y;
                                z4 = true;
                                bf3Var2.b = true;
                                ((gh2) bf3Var2.c).c();
                                u0();
                                if (this.Y.e == 2) {
                                    int i20 = 0;
                                    while (true) {
                                        tj9[] tj9VarArr7 = this.a;
                                        if (i20 >= tj9VarArr7.length) {
                                            break;
                                        }
                                        if (tj9VarArr7[i20].i(g07Var17)) {
                                            F(i20);
                                        }
                                        i20++;
                                    }
                                    ko8 ko8Var5 = this.Y;
                                    if (!ko8Var5.g && ko8Var5.r < 500000 && y(this.H.l) && s0()) {
                                        long j24 = this.s0;
                                        crb crbVar = this.F;
                                        if (j24 == -9223372036854775807L) {
                                            crbVar.getClass();
                                            this.s0 = SystemClock.elapsedRealtime();
                                        } else {
                                            crbVar.getClass();
                                            if (SystemClock.elapsedRealtime() - this.s0 >= 4000) {
                                                throw new fob(0, 4000);
                                            }
                                        }
                                        boolean z30 = (s0() || this.Y.e != 3) ? false : z4;
                                        z7 = (!this.k0 && this.j0 && z30) ? z4 : false;
                                        ko8Var2 = this.Y;
                                        if (ko8Var2.p != z7) {
                                            ko8Var2 = ko8Var2.i(z7);
                                            this.Y = ko8Var2;
                                        }
                                        this.j0 = false;
                                        if (!z7 && (i2 = ko8Var2.e) != 4 && (z30 || i2 == 2 || (i2 == 3 && this.l0 != 0))) {
                                            U(j18);
                                        }
                                        Trace.endSection();
                                    }
                                }
                                this.s0 = -9223372036854775807L;
                                if (s0()) {
                                }
                                if (!this.k0) {
                                }
                                ko8Var2 = this.Y;
                                if (ko8Var2.p != z7) {
                                }
                                this.j0 = false;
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
                    if (this.Y.e == 3 && (this.l0 != 0 ? !z : !B())) {
                        D0(s0(), false);
                        o0(2);
                        if (this.d0) {
                            for (g07 g07Var20 = this.H.i; g07Var20 != null; g07Var20 = g07Var20.m) {
                                for (da4 da4Var : (da4[]) g07Var20.o.d) {
                                    if (da4Var != null) {
                                        da4Var.t();
                                    }
                                }
                            }
                            ye3 ye3Var = this.J;
                            long j25 = ye3Var.h;
                            if (j25 != j3) {
                                long j26 = j25 + ye3Var.b;
                                ye3Var.h = j26;
                                long j27 = ye3Var.g;
                                if (j27 != j3 && j26 > j27) {
                                    ye3Var.h = j27;
                                }
                                ye3Var.l = j3;
                            }
                        }
                        w0();
                    }
                    if (this.Y.e == 2) {
                    }
                    this.s0 = -9223372036854775807L;
                    if (s0()) {
                    }
                    if (!this.k0) {
                    }
                    ko8Var2 = this.Y;
                    if (ko8Var2.p != z7) {
                    }
                    this.j0 = false;
                    if (!z7) {
                    }
                    Trace.endSection();
                }
                o0(4);
                w0();
                z4 = true;
                if (this.Y.e == 2) {
                }
                this.s0 = -9223372036854775807L;
                if (s0()) {
                }
                if (!this.k0) {
                }
                ko8Var2 = this.Y;
                if (ko8Var2.p != z7) {
                }
                this.j0 = false;
                if (!z7) {
                }
                Trace.endSection();
            }
        } else {
            j2 = -9223372036854775807L;
        }
        z3 = false;
        if (z3) {
            this.c0 = false;
            int i192 = this.Y.n;
            this.Z.a(0);
            A0(this.Q.c(this.Y.e, false), i192, i, false);
        }
        if (z3) {
        }
        ko8Var = this.Y;
        if (ko8Var.e != 2) {
        }
        z4 = true;
        if (this.Y.e == 3) {
            D0(s0(), false);
            o0(2);
            if (this.d0) {
            }
            w0();
        }
        if (this.Y.e == 2) {
        }
        this.s0 = -9223372036854775807L;
        if (s0()) {
        }
        if (!this.k0) {
        }
        ko8Var2 = this.Y;
        if (ko8Var2.p != z7) {
        }
        this.j0 = false;
        if (!z7) {
        }
        Trace.endSection();
    }

    public final void i0(f94 f94Var) {
        this.t0 = f94Var;
        l2c l2cVar = this.Y.a;
        i07 i07Var = this.H;
        i07Var.getClass();
        f94Var.getClass();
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

    public final void j(g07 g07Var, int i, boolean z, long j) {
        tj9 tj9Var = this.a[i];
        boolean j2 = tj9Var.j();
        ei0 ei0Var = tj9Var.a;
        if (j2) {
            return;
        }
        boolean z2 = g07Var == this.H.i;
        ncc nccVar = g07Var.o;
        sj9 sj9Var = ((sj9[]) nccVar.c)[i];
        da4 da4Var = ((da4[]) nccVar.d)[i];
        boolean z3 = s0() && this.Y.e == 3;
        boolean z4 = !z && z3;
        this.l0++;
        a2a a2aVar = g07Var.c[i];
        long j3 = g07Var.p;
        c67 c67Var = g07Var.g.a;
        ei0 ei0Var2 = tj9Var.c;
        int length = da4Var != null ? da4Var.length() : 0;
        is4[] is4VarArr = new is4[length];
        for (int i2 = 0; i2 < length; i2++) {
            da4Var.getClass();
            is4VarArr[i2] = da4Var.i(i2);
        }
        byte b = tj9Var.d;
        bf3 bf3Var = this.y;
        if (b == 0 || b == 2 || b == 5) {
            tj9Var.e = true;
            o7f.p(ei0Var.n == 0);
            ei0Var.d = sj9Var;
            ei0Var.H = c67Var;
            ei0Var.n = (byte) 1;
            ei0Var.r(z4, z2);
            ei0Var.C(is4VarArr, a2aVar, j, j3, c67Var);
            ei0Var.D(j, z4, true);
            bf3Var.i(ei0Var);
        } else {
            tj9Var.f = true;
            ei0Var2.getClass();
            o7f.p(ei0Var2.n == 0);
            ei0Var2.d = sj9Var;
            ei0Var2.H = c67Var;
            ei0Var2.n = (byte) 1;
            ei0Var2.r(z4, z2);
            ei0Var2.C(is4VarArr, a2aVar, j, j3, c67Var);
            ei0Var2.D(j, z4, true);
            bf3Var.i(ei0Var2);
        }
        v94 v94Var = new v94(this);
        ei0 d = tj9Var.d(g07Var);
        d.getClass();
        d.d(11, v94Var);
        if (z3 && z2) {
            tj9Var.p();
        }
    }

    public final void j0(int i) {
        this.g0 = i;
        l2c l2cVar = this.Y.a;
        i07 i07Var = this.H;
        i07Var.g = i;
        int w = i07Var.w(l2cVar);
        if ((w & 1) != 0) {
            V(true);
        } else if ((w & 2) != 0) {
            g();
        }
        t(false);
    }

    public final void k(long j, boolean[] zArr) {
        tj9[] tj9VarArr;
        ba4 ba4Var;
        long j2;
        o7f.p(!z());
        g07 d = this.H.d();
        ncc nccVar = d.o;
        int i = 0;
        while (true) {
            tj9VarArr = this.a;
            if (i >= tj9VarArr.length) {
                break;
            }
            if (!nccVar.q(i)) {
                tj9VarArr[i].n();
            }
            i++;
        }
        int i2 = 0;
        while (i2 < tj9VarArr.length) {
            if (!nccVar.q(i2) || tj9VarArr[i2].i(d)) {
                ba4Var = this;
                j2 = j;
            } else {
                ba4Var = this;
                j2 = j;
                ba4Var.j(d, i2, zArr[i2], j2);
            }
            i2++;
            this = ba4Var;
            j = j2;
        }
    }

    public final void k0(boolean z) {
        if (!z) {
            aa4 aa4Var = this.W;
            erb erbVar = this.h;
            if (aa4Var != null && this.V && !erbVar.a.hasMessages(37)) {
                this.X++;
            }
            int i = this.X;
            if (i > 0) {
                this.O.e(new f33((Object) this, i, (byte) 8));
            }
            this.X = 0;
            this.V = false;
            erbVar.g(37);
            aa4 aa4Var2 = this.W;
            if (aa4Var2 != null) {
                W(aa4Var2);
                this.W = null;
                this.V = false;
            }
        }
        this.U = z;
        e();
    }

    public final long l(l2c l2cVar, Object obj, long j) {
        i2c i2cVar = this.w;
        int i = l2cVar.g(obj, i2cVar).c;
        k2c k2cVar = this.s;
        l2cVar.n(i, k2cVar);
        if (k2cVar.e != -9223372036854775807L && k2cVar.a() && k2cVar.h) {
            return smc.T(smc.E(k2cVar.f) - k2cVar.e) - (j + i2cVar.e);
        }
        return -9223372036854775807L;
    }

    public final void l0(f4a f4aVar) {
        this.T = f4aVar;
        e();
    }

    public final Pair m(l2c l2cVar) {
        long j = 0;
        if (l2cVar.p()) {
            return Pair.create(ko8.u, 0L);
        }
        int a = l2cVar.a(this.h0);
        Pair i = l2cVar.i(this.s, this.w, a, -9223372036854775807L);
        c67 u = this.H.u(this.Y, l2cVar, i.first, 0L, true, false);
        long longValue = ((Long) i.second).longValue();
        if (u.c()) {
            Object obj = u.a;
            i2c i2cVar = this.w;
            l2cVar.g(obj, i2cVar);
            if (u.c == i2cVar.e(u.b)) {
                ha haVar = ha.c;
            }
        } else {
            j = longValue;
        }
        return Pair.create(u, Long.valueOf(j));
    }

    public final void m0(boolean z) {
        this.h0 = z;
        l2c l2cVar = this.Y.a;
        i07 i07Var = this.H;
        i07Var.h = z;
        int w = i07Var.w(l2cVar);
        if ((w & 1) != 0) {
            V(true);
        } else if ((w & 2) != 0) {
            g();
        }
        t(false);
    }

    public final long n(g07 g07Var, int i) {
        if (g07Var == null) {
            return 0L;
        }
        if (g07Var.e) {
            tj9[] tj9VarArr = this.a;
            if (tj9VarArr[i].i(g07Var)) {
                ei0 d = tj9VarArr[i].d(g07Var);
                Objects.requireNonNull(d);
                return d.y;
            }
        }
        return g07Var.p;
    }

    public final void n0(cua cuaVar) {
        this.Z.a(1);
        p67 p67Var = this.I;
        int size = p67Var.c.size();
        if (cuaVar.c() != size) {
            cuaVar = cuaVar.a().b(0, size);
        }
        p67Var.k = cuaVar;
        u(p67Var.b(), false);
    }

    public final long o(long j) {
        g07 g07Var = this.H.l;
        if (g07Var == null) {
            return 0L;
        }
        return Math.max(0L, j - (this.n0 - g07Var.p));
    }

    public final void o0(int i) {
        ko8 ko8Var = this.Y;
        if (ko8Var.e != i) {
            if (i != 2) {
                this.s0 = -9223372036854775807L;
            }
            if (i != 3 && ko8Var.p) {
                ko8Var = ko8Var.i(false);
                this.Y = ko8Var;
            }
            this.Y = ko8Var.h(i);
        }
    }

    public final void p(int i) {
        ko8 ko8Var = this.Y;
        A0(i, ko8Var.n, ko8Var.m, ko8Var.l);
    }

    public final void p0(fpc fpcVar) {
        for (tj9 tj9Var : this.a) {
            ei0 ei0Var = tj9Var.a;
            byte b = ei0Var.b;
            if (b == 2 || b == 4) {
                ei0Var.d(7, fpcVar);
                ei0 ei0Var2 = tj9Var.c;
                if (ei0Var2 != null) {
                    ei0Var2.d(7, fpcVar);
                }
            }
        }
    }

    public final void q() {
        r0(this.w0);
    }

    public final void q0(Object obj, eu2 eu2Var) {
        for (tj9 tj9Var : this.a) {
            ei0 ei0Var = tj9Var.a;
            if (ei0Var.b == 2) {
                byte b = tj9Var.d;
                if (b == 5 || b == 3 || b == 1) {
                    ei0 ei0Var2 = tj9Var.c;
                    ei0Var2.getClass();
                    ei0Var2.d(1, obj);
                } else {
                    ei0Var.d(1, obj);
                }
            }
        }
        int i = this.Y.e;
        if (i == 3 || i == 2) {
            this.h.h(2);
        }
        if (eu2Var != null) {
            eu2Var.e();
        }
    }

    public final void r(f07 f07Var) {
        i07 i07Var = this.H;
        g07 g07Var = i07Var.l;
        if (g07Var != null && g07Var.a == f07Var) {
            i07Var.r(this.n0);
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
        this.w0 = f;
        float f2 = f * this.Q.g;
        for (tj9 tj9Var : this.a) {
            ei0 ei0Var = tj9Var.a;
            if (ei0Var.b == 1) {
                ei0Var.d(2, Float.valueOf(f2));
                ei0 ei0Var2 = tj9Var.c;
                if (ei0Var2 != null) {
                    ei0Var2.d(2, Float.valueOf(f2));
                }
            }
        }
    }

    public final void s(IOException iOException, int i) {
        d94 d94Var = new d94(0, iOException, i);
        g07 g07Var = this.H.i;
        if (g07Var != null) {
            d94Var = d94Var.a(g07Var.g.a);
        }
        nqd.d("ExoPlayerImplInternal", "Playback error", d94Var);
        v0(false, false);
        this.Y = this.Y.f(d94Var);
    }

    public final boolean s0() {
        ko8 ko8Var = this.Y;
        return ko8Var.l && ko8Var.n == 0;
    }

    public final void t(boolean z) {
        g07 g07Var = this.H.l;
        c67 c67Var = g07Var == null ? this.Y.b : g07Var.g.a;
        boolean equals = this.Y.k.equals(c67Var);
        if (!equals) {
            this.Y = this.Y.c(c67Var);
        }
        ko8 ko8Var = this.Y;
        ko8Var.q = g07Var == null ? ko8Var.s : g07Var.d();
        ko8 ko8Var2 = this.Y;
        ko8Var2.r = o(ko8Var2.q);
        if ((!equals || z) && g07Var != null && g07Var.e) {
            y0(g07Var.g.a, g07Var.o);
        }
    }

    public final boolean t0(l2c l2cVar, c67 c67Var) {
        if (c67Var.c() || l2cVar.p()) {
            return false;
        }
        int i = l2cVar.g(c67Var.a, this.w).c;
        k2c k2cVar = this.s;
        l2cVar.n(i, k2cVar);
        return k2cVar.a() && k2cVar.h && k2cVar.e != -9223372036854775807L;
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
    public final void u(l2c l2cVar, boolean z) {
        i07 i07Var;
        boolean z2;
        c67 c67Var;
        long j;
        l2c l2cVar2;
        k2c k2cVar;
        long j2;
        int i;
        long j3;
        int i2;
        boolean z3;
        boolean z4;
        boolean z5;
        int i3;
        boolean z6;
        ko8 ko8Var;
        i2c i2cVar;
        boolean z7;
        i07 i07Var2;
        long j4;
        l2c l2cVar3;
        long j5;
        long j6;
        int i4;
        l2c l2cVar4;
        z94 z94Var;
        int i5;
        long longValue;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        l2c l2cVar5;
        c67 c67Var2;
        tj9[] tj9VarArr;
        i07 i07Var3;
        boolean z12;
        long j7;
        long j8;
        ko8 ko8Var2 = this.Y;
        aa4 aa4Var = this.m0;
        i07 i07Var4 = this.H;
        int i6 = this.g0;
        boolean z13 = this.h0;
        k2c k2cVar2 = this.s;
        i2c i2cVar2 = this.w;
        boolean z14 = this.R;
        if (l2cVar.p()) {
            c67 c67Var3 = ko8.u;
            boolean z15 = (c67Var3.equals(ko8Var2.b) && ko8Var2.s == 0) ? false : true;
            l2cVar3 = l2cVar;
            z94Var = new z94(c67Var3, 0L, -9223372036854775807L, false, true, false, z15, z15 && z && !ko8Var2.a.p() && !ko8Var2.a.g(ko8Var2.b.a, i2cVar2).f, 4);
        } else {
            c67 c67Var4 = ko8Var2.b;
            Object obj = c67Var4.a;
            l2c l2cVar6 = ko8Var2.a;
            if (l2cVar6.p() || l2cVar6.g(c67Var4.a, i2cVar2).f) {
                i07Var = i07Var4;
                z2 = true;
            } else {
                i07Var = i07Var4;
                z2 = false;
            }
            long j9 = (ko8Var2.b.c() || z2) ? ko8Var2.c : ko8Var2.s;
            if (aa4Var != null) {
                c67Var = c67Var4;
                j = 1;
                l2cVar2 = l2cVar;
                Pair S = S(l2cVar2, aa4Var, true, i6, z13, k2cVar2, i2cVar2);
                if (S == null) {
                    i = l2cVar2.a(z13);
                    longValue = j9;
                    z11 = true;
                    z10 = false;
                    z9 = false;
                } else {
                    long j10 = aa4Var.c;
                    Object obj2 = S.first;
                    if (j10 == -9223372036854775807L) {
                        i = l2cVar2.g(obj2, i2cVar2).c;
                        longValue = j9;
                        z8 = false;
                    } else {
                        longValue = ((Long) S.second).longValue();
                        obj = obj2;
                        i = -1;
                        z8 = true;
                    }
                    z9 = ko8Var2.e == 4;
                    z10 = z8;
                    z11 = false;
                }
                z4 = z11;
                z5 = z10;
                z3 = z9;
                i2 = -1;
                long j11 = longValue;
                k2cVar = k2cVar2;
                j2 = j11;
            } else {
                c67Var = c67Var4;
                j = 1;
                l2cVar2 = l2cVar;
                if (ko8Var2.a.p()) {
                    i = l2cVar2.a(z13);
                    k2cVar = k2cVar2;
                } else if (l2cVar2.b(obj) == -1) {
                    int T = T(k2cVar2, i2cVar2, i6, z13, obj, ko8Var2.a, l2cVar2);
                    k2cVar = k2cVar2;
                    l2cVar2 = l2cVar2;
                    i2cVar2 = i2cVar2;
                    if (T == -1) {
                        i3 = l2cVar2.a(z13);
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
                    k2cVar = k2cVar2;
                    if (j9 == -9223372036854775807L) {
                        int i7 = l2cVar2.g(obj, i2cVar2).c;
                        obj = obj;
                        i = i7;
                    } else if (z2) {
                        ko8Var2.a.g(c67Var.a, i2cVar2);
                        if (ko8Var2.a.m(i2cVar2.c, k2cVar, 0L).m == ko8Var2.a.b(c67Var.a)) {
                            Pair i8 = l2cVar2.i(k2cVar, i2cVar2, l2cVar2.g(obj, i2cVar2).c, j9 + i2cVar2.e);
                            obj = i8.first;
                            j3 = ((Long) i8.second).longValue();
                        } else if (l2cVar2.g(obj, i2cVar2).d != -9223372036854775807L) {
                            j3 = smc.j(j9, 0L, i2cVar2.d - 1);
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
                Pair i9 = l2cVar2.i(k2cVar, i2cVar2, i, -9223372036854775807L);
                obj = i9.first;
                j2 = ((Long) i9.second).longValue();
                ko8Var = ko8Var2;
                i2cVar = i2cVar2;
                z7 = z14;
                i07Var2 = i07Var;
                j4 = -9223372036854775807L;
            } else {
                ko8Var = ko8Var2;
                i2cVar = i2cVar2;
                z7 = z14;
                i07Var2 = i07Var;
                j4 = j2;
            }
            Object obj3 = obj;
            c67 u = i07Var2.u(ko8Var, l2cVar, obj3, j2, z7, z2);
            ko8 ko8Var3 = ko8Var;
            l2cVar3 = l2cVar;
            int i10 = u.e;
            boolean z16 = i10 == i2 || ((i5 = c67Var.e) != i2 && i10 >= i5);
            boolean equals = c67Var.a.equals(obj3);
            boolean z17 = equals && !c67Var.c() && !u.c() && z16;
            if (!z2 && j9 == j4) {
                Object obj4 = c67Var.a;
                int i11 = c67Var.b;
                if (obj4.equals(u.a)) {
                    l2cVar3.g(u.a, i2cVar);
                    if (c67Var.c()) {
                        i2cVar.g(i11);
                    }
                    if (u.c()) {
                        i2cVar.g(u.b);
                    }
                }
            }
            if (z17) {
                u = c67Var;
            }
            if (!u.c()) {
                if (equals && c67Var.c()) {
                    l2cVar3.g(obj3, i2cVar).getClass();
                    fa a = ha.c.a(c67Var.b);
                    a.getClass();
                    long j12 = ko8Var3.c;
                    if (j12 == -9223372036854775807L || 0 > j12) {
                        int i12 = a.a;
                        int i13 = c67Var.c;
                        if (i12 > i13 && a.d[i13] == 2) {
                            long j13 = l2cVar3.g(obj3, i2cVar).d;
                            j5 = j13 != -9223372036854775807L ? Math.min(j13 - j, j2) : j2;
                            j6 = j5;
                        }
                    }
                }
                j5 = j2;
                j6 = j4;
            } else if (u.equals(c67Var)) {
                j6 = j4;
                j5 = ko8Var3.s;
            } else {
                l2cVar3.g(u.a, i2cVar);
                if (u.c == i2cVar.e(u.b)) {
                    ha haVar = ha.c;
                }
                j6 = j4;
                j5 = 0;
            }
            boolean z18 = (u.equals(ko8Var3.b) && j5 == ko8Var3.s) ? false : true;
            int i14 = l2cVar3.b(ko8Var3.b.a) == -1 ? 4 : 3;
            Object obj5 = u.a;
            Object obj6 = ko8Var3.b.a;
            boolean equals2 = obj5.equals(obj6);
            l2c l2cVar7 = obj6;
            if (equals2) {
                l2cVar7 = obj6;
                if (u.b != -1) {
                    l2cVar3.g(u.a, i2cVar).getClass();
                    fa a2 = ha.c.a(u.b);
                    int i15 = u.c;
                    int[] iArr = a2.d;
                    if (i15 < iArr.length) {
                        int i16 = iArr[i15];
                        l2cVar7 = i15;
                    }
                    i4 = 0;
                    l2cVar4 = i15;
                    z94Var = new z94(u, j5, j6, z3, z4, z5, z18, (z18 || !z || ko8Var3.a.p() || ko8Var3.a.g(ko8Var3.b.a, i2cVar).f) ? false : true, i4);
                }
            }
            i4 = i14;
            l2cVar4 = l2cVar7;
            z94Var = new z94(u, j5, j6, z3, z4, z5, z18, (z18 || !z || ko8Var3.a.p() || ko8Var3.a.g(ko8Var3.b.a, i2cVar).f) ? false : true, i4);
        }
        c67 c67Var5 = z94Var.a;
        long j14 = z94Var.b;
        try {
            if (z94Var.e) {
                if (this.Y.e != 1) {
                    o0(4);
                }
                O(false, false, false, true);
            }
            tj9[] tj9VarArr2 = this.a;
            int length = tj9VarArr2.length;
            int i17 = 0;
            l2c l2cVar8 = l2cVar4;
            while (i17 < length) {
                tj9 tj9Var = tj9VarArr2[i17];
                ei0 ei0Var = tj9Var.a;
                boolean equals3 = ei0Var.G.equals(l2cVar3);
                if (equals3 == 0) {
                    ei0Var.G = l2cVar3;
                    ei0Var.J();
                    ei0Var.z();
                }
                ei0 ei0Var2 = tj9Var.c;
                if (ei0Var2 != null && !ei0Var2.G.equals(l2cVar3)) {
                    ei0Var2.G = l2cVar3;
                    ei0Var2.J();
                    ei0Var2.z();
                }
                i17++;
                l2cVar8 = equals3;
            }
            try {
                if (z94Var.g) {
                    l2c l2cVar9 = l2cVar3;
                    if (!l2cVar9.p()) {
                        try {
                            for (g07 g07Var = this.H.i; g07Var != null; g07Var = g07Var.m) {
                                if (g07Var.g.a.equals(c67Var5)) {
                                    g07Var.g = this.H.l(l2cVar9, g07Var.g);
                                }
                            }
                            c67Var2 = c67Var5;
                            try {
                                j14 = X(c67Var2, j14, z(), z94Var.d);
                                ko8 ko8Var4 = this.Y;
                                c67 c67Var6 = c67Var2;
                                C0(l2cVar, c67Var6, ko8Var4.a, ko8Var4.b, !z94Var.f ? j14 : -9223372036854775807L, false);
                                if (!z94Var.g || z94Var.c != this.Y.c) {
                                    long j15 = z94Var.c;
                                    z12 = z94Var.h;
                                    if (z12) {
                                        j7 = this.Y.d;
                                        j8 = j14;
                                    } else {
                                        j8 = j14;
                                        j7 = j8;
                                    }
                                    this.Y = x(c67Var6, j8, j15, j7, z12, z94Var.i);
                                }
                                P();
                                R(l2cVar, this.Y.a);
                                this.Y = this.Y.j(l2cVar);
                                if (!l2cVar.p()) {
                                    this.m0 = null;
                                }
                                t(false);
                                this.h.h(2);
                            } catch (Throwable th) {
                                th = th;
                                j14 = j14;
                                l2cVar5 = l2cVar9;
                                ko8 ko8Var5 = this.Y;
                                l2c l2cVar10 = ko8Var5.a;
                                c67 c67Var7 = ko8Var5.b;
                                c67 c67Var8 = c67Var2;
                                C0(l2cVar5, c67Var8, l2cVar10, c67Var7, !z94Var.f ? j14 : -9223372036854775807L, false);
                                if (!z94Var.g) {
                                }
                                long j16 = z94Var.c;
                                boolean z19 = z94Var.h;
                                this.Y = x(c67Var8, j14, j16, !z19 ? j14 : this.Y.d, z19, z94Var.i);
                                P();
                                R(l2cVar5, this.Y.a);
                                this.Y = this.Y.j(l2cVar5);
                                if (!l2cVar5.p()) {
                                }
                                t(false);
                                this.h.h(2);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            c67Var2 = c67Var5;
                        }
                    }
                } else {
                    try {
                        long[] jArr = new long[this.a.length];
                        int i18 = 0;
                        while (true) {
                            tj9VarArr = this.a;
                            if (i18 >= tj9VarArr.length) {
                                break;
                            }
                            jArr[i18] = n(this.H.j[i18], i18);
                            i18++;
                        }
                        long[] jArr2 = new long[tj9VarArr.length];
                        int i19 = 0;
                        while (true) {
                            int length2 = this.a.length;
                            i07Var3 = this.H;
                            if (i19 >= length2) {
                                break;
                            }
                            jArr2[i19] = n(i07Var3.k[i19], i19);
                            i19++;
                        }
                        int x = i07Var3.x(l2cVar3, this.n0, jArr, jArr2);
                        if ((x & 1) != 0) {
                            V(false);
                        } else if ((x & 2) != 0) {
                            g();
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        l2cVar8 = l2cVar3;
                        l2cVar5 = l2cVar8;
                        c67Var2 = c67Var5;
                        ko8 ko8Var52 = this.Y;
                        l2c l2cVar102 = ko8Var52.a;
                        c67 c67Var72 = ko8Var52.b;
                        c67 c67Var82 = c67Var2;
                        C0(l2cVar5, c67Var82, l2cVar102, c67Var72, !z94Var.f ? j14 : -9223372036854775807L, false);
                        if (!z94Var.g || z94Var.c != this.Y.c) {
                            long j162 = z94Var.c;
                            boolean z192 = z94Var.h;
                            this.Y = x(c67Var82, j14, j162, !z192 ? j14 : this.Y.d, z192, z94Var.i);
                        }
                        P();
                        R(l2cVar5, this.Y.a);
                        this.Y = this.Y.j(l2cVar5);
                        if (!l2cVar5.p()) {
                            this.m0 = null;
                        }
                        t(false);
                        this.h.h(2);
                        throw th;
                    }
                }
                c67Var2 = c67Var5;
                ko8 ko8Var42 = this.Y;
                c67 c67Var62 = c67Var2;
                C0(l2cVar, c67Var62, ko8Var42.a, ko8Var42.b, !z94Var.f ? j14 : -9223372036854775807L, false);
                if (!z94Var.g) {
                }
                long j152 = z94Var.c;
                z12 = z94Var.h;
                if (z12) {
                }
                this.Y = x(c67Var62, j8, j152, j7, z12, z94Var.i);
                P();
                R(l2cVar, this.Y.a);
                this.Y = this.Y.j(l2cVar);
                if (!l2cVar.p()) {
                }
                t(false);
                this.h.h(2);
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Throwable th5) {
            th = th5;
            l2cVar5 = l2cVar3;
        }
    }

    public final void u0() {
        g07 g07Var = this.H.i;
        if (g07Var == null) {
            return;
        }
        ncc nccVar = g07Var.o;
        int i = 0;
        while (true) {
            tj9[] tj9VarArr = this.a;
            if (i >= tj9VarArr.length) {
                return;
            }
            if (nccVar.q(i)) {
                tj9VarArr[i].p();
            }
            i++;
        }
    }

    public final void v(f07 f07Var) {
        g07 g07Var;
        ba4 ba4Var;
        i07 i07Var = this.H;
        g07 g07Var2 = i07Var.l;
        bf3 bf3Var = this.y;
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
                o7f.p(!g07Var.e);
                float f = bf3Var.e().a;
                ko8 ko8Var = this.Y;
                g07Var.f(f, ko8Var.a, ko8Var.l);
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
            float f2 = bf3Var.e().a;
            ko8 ko8Var2 = this.Y;
            g07Var2.f(f2, ko8Var2.a, ko8Var2.l);
        }
        y0(g07Var2.g.a, g07Var2.o);
        if (g07Var2 == i07Var.i) {
            Q(g07Var2.g.b, true);
            o7f.p(!z());
            k(i07Var.d().e(), new boolean[this.a.length]);
            a0(g07Var2);
            ko8 ko8Var3 = this.Y;
            c67 c67Var = ko8Var3.b;
            long j = g07Var2.g.b;
            ba4Var = this;
            ba4Var.Y = x(c67Var, j, ko8Var3.c, j, false, 5);
        } else {
            ba4Var = this;
        }
        ba4Var.C();
    }

    public final void v0(boolean z, boolean z2) {
        O(z || !this.i0, false, true, false);
        this.Z.a(z2 ? 1 : 0);
        af3 af3Var = this.f;
        ConcurrentHashMap concurrentHashMap = af3Var.o;
        fp8 fp8Var = this.L;
        ze3 ze3Var = (ze3) concurrentHashMap.get(fp8Var);
        if (ze3Var != null) {
            int i = ze3Var.a - 1;
            ze3Var.a = i;
            if (i == 0) {
                concurrentHashMap.remove(fp8Var);
                af3Var.d();
            }
        }
        this.Q.c(1, this.Y.l);
        o0(1);
    }

    public final void w(lo8 lo8Var, float f, boolean z, boolean z2) {
        int i;
        if (z) {
            if (z2) {
                this.Z.a(1);
            }
            this.Y = this.Y.g(lo8Var);
        }
        float f2 = lo8Var.a;
        g07 g07Var = this.H.i;
        while (true) {
            i = 0;
            if (g07Var == null) {
                break;
            }
            da4[] da4VarArr = (da4[]) g07Var.o.d;
            int length = da4VarArr.length;
            while (i < length) {
                da4 da4Var = da4VarArr[i];
                if (da4Var != null) {
                    da4Var.q(f2);
                }
                i++;
            }
            g07Var = g07Var.m;
        }
        tj9[] tj9VarArr = this.a;
        int length2 = tj9VarArr.length;
        while (i < length2) {
            tj9 tj9Var = tj9VarArr[i];
            float f3 = lo8Var.a;
            tj9Var.a.E(f, f3);
            ei0 ei0Var = tj9Var.c;
            if (ei0Var != null) {
                ei0Var.E(f, f3);
            }
            i++;
        }
    }

    public final void w0() {
        bf3 bf3Var = this.y;
        bf3Var.b = false;
        gh2 gh2Var = (gh2) bf3Var.c;
        if (gh2Var.c) {
            gh2Var.a(gh2Var.f());
            gh2Var.c = false;
        }
        for (tj9 tj9Var : this.a) {
            ei0 ei0Var = tj9Var.c;
            ei0 ei0Var2 = tj9Var.a;
            if (tj9.k(ei0Var2)) {
                tj9.b(ei0Var2);
            }
            if (ei0Var != null && ei0Var.n != 0) {
                tj9.b(ei0Var);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ko8 x(c67 c67Var, long j, long j2, long j3, boolean z, int i) {
        li9 li9Var;
        g07 g07Var;
        boolean z2;
        this.q0 = (!this.q0 && j == this.Y.s && c67Var.equals(this.Y.b)) ? false : true;
        P();
        ko8 ko8Var = this.Y;
        ecc eccVar = ko8Var.h;
        ncc nccVar = ko8Var.i;
        List list = ko8Var.j;
        if (this.I.l) {
            g07 g07Var2 = this.H.i;
            if (g07Var2 == null) {
                eccVar = ecc.d;
                nccVar = this.e;
            } else {
                eccVar = g07Var2.n;
                nccVar = g07Var2.o;
            }
            da4[] da4VarArr = (da4[]) nccVar.d;
            yu5 yu5Var = new yu5(4);
            boolean z3 = false;
            for (da4 da4Var : da4VarArr) {
                if (da4Var != null) {
                    nm7 nm7Var = da4Var.i(0).m;
                    if (nm7Var == null) {
                        yu5Var.c(new nm7(new lm7[0]));
                    } else {
                        yu5Var.c(nm7Var);
                        z3 = true;
                    }
                }
            }
            if (z3) {
                li9Var = yu5Var.f();
            } else {
                zu5 zu5Var = bv5.b;
                li9Var = li9.e;
            }
            list = li9Var;
            if (g07Var2 != null) {
                h07 h07Var = g07Var2.g;
                if (h07Var.d != j2) {
                    g07Var2.g = h07Var.a(j2);
                }
            }
            tj9[] tj9VarArr = this.a;
            if (!z() && (g07Var = this.H.i) != null) {
                ncc nccVar2 = g07Var.o;
                int i2 = 0;
                boolean z4 = false;
                while (true) {
                    if (i2 >= tj9VarArr.length) {
                        z2 = true;
                        break;
                    }
                    if (nccVar2.q(i2)) {
                        if (tj9VarArr[i2].a.b != 1) {
                            z2 = false;
                            break;
                        }
                        if (((sj9[]) nccVar2.c)[i2].a != 0) {
                            z4 = true;
                        }
                    }
                    i2++;
                }
                boolean z5 = z4 && z2;
                if (z5 != this.k0) {
                    this.k0 = z5;
                    if (!z5 && this.Y.p) {
                        this.h.h(2);
                    }
                }
            }
        } else if (!c67Var.equals(ko8Var.b)) {
            eccVar = ecc.d;
            nccVar = this.e;
            zu5 zu5Var2 = bv5.b;
            list = li9.e;
        }
        ncc nccVar3 = nccVar;
        List list2 = list;
        ecc eccVar2 = eccVar;
        if (z) {
            y94 y94Var = this.Z;
            if (!y94Var.d || y94Var.e == 5) {
                y94Var.a = true;
                y94Var.d = true;
                y94Var.e = i;
            } else {
                o7f.f(i == 5);
            }
        }
        ko8 ko8Var2 = this.Y;
        return ko8Var2.d(c67Var, j, j2, j3, o(ko8Var2.q), eccVar2, nccVar3, list2);
    }

    public final void x0() {
        g07 g07Var = this.H.l;
        boolean z = this.f0 || (g07Var != null && g07Var.a.d());
        ko8 ko8Var = this.Y;
        if (z != ko8Var.g) {
            this.Y = ko8Var.b(z);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c0 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y0(c67 c67Var, ncc nccVar) {
        boolean z;
        int length;
        int i;
        g07 g07Var = this.H.l;
        g07Var.getClass();
        o(g07Var.d());
        if (t0(this.Y.a, g07Var.g.a)) {
            long j = this.J.h;
        }
        l2c l2cVar = this.Y.a;
        float f = this.y.e().a;
        boolean z2 = this.Y.l;
        da4[] da4VarArr = (da4[]) nccVar.d;
        af3 af3Var = this.f;
        af3Var.getClass();
        fv5 fv5Var = af3Var.n;
        fp8 fp8Var = this.L;
        Integer num = (Integer) fv5Var.get(fp8Var.a);
        int intValue = (num == null || num.intValue() == -1) ? -1 : num.intValue();
        ze3 ze3Var = (ze3) af3Var.o.get(fp8Var);
        ze3Var.getClass();
        if (intValue == -1) {
            iz6 iz6Var = l2cVar.m(l2cVar.g(c67Var.a, af3Var.b).c, af3Var.a, 0L).b.b;
            if (iz6Var != null) {
                String scheme = iz6Var.a.getScheme();
                if (TextUtils.isEmpty(scheme) || af3.q.contains(scheme)) {
                    z = true;
                    length = da4VarArr.length;
                    i = 0;
                    int i2 = 0;
                    while (true) {
                        int i3 = 13107200;
                        if (i >= length) {
                            da4 da4Var = da4VarArr[i];
                            if (da4Var != null) {
                                switch (da4Var.c().c) {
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
                                        ld8.h();
                                        break;
                                }
                                return;
                            }
                            i++;
                        } else {
                            intValue = smc.i(i2, 13107200, 210239488);
                        }
                    }
                }
            }
            z = false;
            length = da4VarArr.length;
            i = 0;
            int i22 = 0;
            while (true) {
                int i32 = 13107200;
                if (i >= length) {
                }
                i++;
            }
        }
        ze3Var.c = intValue;
        af3Var.d();
    }

    public final boolean z() {
        for (int i = 0; i < this.a.length; i++) {
            i07 i07Var = this.H;
            if (i07Var.i != i07Var.j[i]) {
                return true;
            }
        }
        return false;
    }

    public final void z0(List list, int i, int i2) {
        this.Z.a(1);
        p67 p67Var = this.I;
        p67Var.getClass();
        ArrayList arrayList = p67Var.c;
        o7f.f(i >= 0 && i <= i2 && i2 <= arrayList.size());
        o7f.f(list.size() == i2 - i);
        for (int i3 = i; i3 < i2; i3++) {
            ((o67) arrayList.get(i3)).a.t((nz6) list.get(i3 - i));
        }
        u(p67Var.b(), false);
    }
}
