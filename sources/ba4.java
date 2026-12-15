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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ba4 implements Handler.Callback, c07, dpc {
    public static final long x0 = pmc.i0(10000);
    public final ArrayList E;
    public final arb F;
    public final i94 G;
    public final g07 H;
    public final n67 I;
    public final ye3 J;
    public final short K;
    public final dp8 L;
    public final boolean M;
    public final zc3 N;
    public final crb O;
    public final boolean P;
    public final k10 Q;
    public boolean R;
    public z7a S;
    public d4a T;
    public boolean U;
    public boolean V;
    public aa4 W;
    public int X;
    public io8 Y;
    public y94 Z;
    public final rj9[] a;
    public boolean a0;
    public final ei0[] b;
    public boolean b0;
    public final boolean[] c;
    public boolean c0;
    public final hg3 d;
    public boolean d0;
    public final lcc e;
    public long e0;
    public final af3 f;
    public boolean f0;
    public int g0;
    public final crb h;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public int l0;
    public aa4 m0;
    public final awf n;
    public long n0;
    public long o0;
    public int p0;
    public boolean q0;
    public final Looper r;
    public d94 r0;
    public final i2c s;
    public long s0;
    public f94 t0;
    public long u0;
    public boolean v0;
    public final g2c w;
    public float w0;
    public final long x;
    public final bf3 y;

    /* JADX WARN: Type inference failed for: r9v5, types: [int, short] */
    public ba4(Context context, ei0[] ei0VarArr, ei0[] ei0VarArr2, hg3 hg3Var, lcc lccVar, af3 af3Var, gd3 gd3Var, int i, boolean z, zc3 zc3Var, z7a z7aVar, ye3 ye3Var, long j, boolean z2, Looper looper, arb arbVar, i94 i94Var, dp8 dp8Var, final dpc dpcVar, boolean z3) {
        f94 f94Var = f94.a;
        this.u0 = -9223372036854775807L;
        this.G = i94Var;
        this.d = hg3Var;
        this.e = lccVar;
        this.f = af3Var;
        this.g0 = i;
        this.h0 = z;
        this.S = z7aVar;
        this.J = ye3Var;
        this.K = (int) j;
        this.b0 = false;
        this.M = z2;
        this.F = arbVar;
        this.L = dp8Var;
        this.t0 = f94Var;
        this.N = zc3Var;
        this.w0 = 1.0f;
        this.T = d4a.b;
        this.R = z3;
        this.s0 = -9223372036854775807L;
        this.e0 = -9223372036854775807L;
        this.x = af3Var.m;
        f2c f2cVar = j2c.a;
        io8 k = io8.k(lccVar);
        this.Y = k;
        this.Z = new y94(k);
        this.b = new ei0[ei0VarArr.length];
        this.c = new boolean[ei0VarArr.length];
        hg3Var.getClass();
        this.a = new rj9[ei0VarArr.length];
        boolean z4 = false;
        for (int i2 = 0; i2 < ei0VarArr.length; i2++) {
            ei0 ei0Var = ei0VarArr[i2];
            ei0Var.e = i2;
            ei0Var.f = dp8Var;
            ei0Var.h = arbVar;
            this.b[i2] = ei0Var;
            ei0 ei0Var2 = this.b[i2];
            synchronized (ei0Var2.a) {
                ei0Var2.J = hg3Var;
            }
            ei0 ei0Var3 = ei0VarArr2[i2];
            if (ei0Var3 != null) {
                ei0Var3.e = i2;
                ei0Var3.f = dp8Var;
                ei0Var3.h = arbVar;
                z4 = true;
            }
            this.a[i2] = new rj9(ei0VarArr[i2], ei0Var3, i2);
        }
        this.P = z4;
        this.y = new bf3(this, arbVar);
        this.E = new ArrayList();
        this.s = new i2c();
        this.w = new g2c();
        m7f.p(hg3Var.a == null);
        hg3Var.a = this;
        hg3Var.b = gd3Var;
        hg3Var.g = hg3Var.f;
        this.q0 = true;
        crb a = arbVar.a(looper, null);
        this.O = a;
        this.H = new g07(zc3Var, a, new hx3(this, (byte) 15), ei0VarArr.length);
        this.I = new n67(this, zc3Var, a, dp8Var, gd3Var);
        awf awfVar = new awf((byte) 2);
        this.n = awfVar;
        Looper p = awfVar.p();
        this.r = p;
        crb a2 = arbVar.a(p, this);
        this.h = a2;
        this.Q = new k10(context, p, this);
        a2.c(35, new dpc() { // from class: t94
            @Override // dpc
            public final void b(long j2, long j3, is4 is4Var, MediaFormat mediaFormat) {
                dpcVar.b(j2, j3, is4Var, mediaFormat);
                ba4.this.b(j2, j3, is4Var, mediaFormat);
            }
        }).b();
        a2.c(39, new u94(this)).b();
    }

    public static Pair S(j2c j2cVar, aa4 aa4Var, boolean z, int i, boolean z2, i2c i2cVar, g2c g2cVar) {
        int T;
        j2c j2cVar2 = aa4Var.a;
        if (j2cVar.p()) {
            return null;
        }
        j2c j2cVar3 = j2cVar2.p() ? j2cVar : j2cVar2;
        try {
            Pair i2 = j2cVar3.i(i2cVar, g2cVar, aa4Var.b, aa4Var.c);
            if (!j2cVar.equals(j2cVar3)) {
                if (j2cVar.b(i2.first) == -1) {
                    if (!z || (T = T(i2cVar, g2cVar, i, z2, i2.first, j2cVar3, j2cVar)) == -1) {
                        return null;
                    }
                    return j2cVar.i(i2cVar, g2cVar, T, -9223372036854775807L);
                }
                if (j2cVar3.g(i2.first, g2cVar).f && j2cVar3.m(g2cVar.c, i2cVar, 0L).m == j2cVar3.b(i2.first)) {
                    return j2cVar.i(i2cVar, g2cVar, j2cVar.g(i2.first, g2cVar).c, aa4Var.c);
                }
            }
            return i2;
        } catch (IndexOutOfBoundsException unused) {
            return null;
        }
    }

    public static int T(i2c i2cVar, g2c g2cVar, int i, boolean z, Object obj, j2c j2cVar, j2c j2cVar2) {
        i2c i2cVar2 = i2cVar;
        j2c j2cVar3 = j2cVar;
        Object obj2 = j2cVar3.m(j2cVar3.g(obj, g2cVar).c, i2cVar, 0L).a;
        for (int i2 = 0; i2 < j2cVar2.o(); i2++) {
            if (j2cVar2.m(i2, i2cVar, 0L).a.equals(obj2)) {
                return i2;
            }
        }
        int b = j2cVar3.b(obj);
        int h = j2cVar3.h();
        int i3 = -1;
        int i4 = 0;
        while (i4 < h && i3 == -1) {
            j2c j2cVar4 = j2cVar3;
            int d = j2cVar4.d(b, g2cVar, i2cVar2, i, z);
            if (d == -1) {
                break;
            }
            i3 = j2cVar2.b(j2cVar4.l(d));
            i4++;
            j2cVar3 = j2cVar4;
            b = d;
            i2cVar2 = i2cVar;
        }
        if (i3 == -1) {
            return -1;
        }
        return j2cVar2.f(i3, g2cVar, false).c;
    }

    public static boolean y(e07 e07Var) {
        if (e07Var != null) {
            try {
                cs6 cs6Var = e07Var.a;
                if (e07Var.e) {
                    for (y1a y1aVar : e07Var.c) {
                        if (y1aVar != null) {
                            y1aVar.b();
                        }
                    }
                } else {
                    cs6Var.k();
                }
                if ((!e07Var.e ? 0L : cs6Var.g()) != Long.MIN_VALUE) {
                    return true;
                }
            } catch (IOException unused) {
            }
        }
        return false;
    }

    public final boolean A(int i, a67 a67Var) {
        g07 g07Var = this.H;
        e07 e07Var = g07Var.k[i];
        if (e07Var == null || !e07Var.g.a.equals(a67Var)) {
            return false;
        }
        return this.a[i].h(g07Var.k[i]);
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
        io8 io8Var = this.Y;
        if (io8Var.l == z2 && io8Var.n == i2 && io8Var.m == i3) {
            return;
        }
        this.Y = io8Var.e(i3, i2, z2);
        D0(false, false);
        g07 g07Var = this.H;
        for (e07 e07Var = g07Var.i; e07Var != null; e07Var = e07Var.m) {
            for (da4 da4Var : (da4[]) e07Var.o.d) {
                if (da4Var != null) {
                    da4Var.h(z2);
                }
            }
        }
        if (!s0()) {
            w0();
            B0();
            io8 io8Var2 = this.Y;
            if (io8Var2.p) {
                this.Y = io8Var2.i(false);
            }
            g07Var.r(this.n0);
            return;
        }
        int i4 = this.Y.e;
        crb crbVar = this.h;
        if (i4 != 3) {
            if (i4 == 2) {
                crbVar.h(2);
            }
        } else {
            bf3 bf3Var = this.y;
            bf3Var.b = true;
            ((gh2) bf3Var.c).c();
            u0();
            crbVar.h(2);
        }
    }

    public final boolean B() {
        e07 e07Var = this.H.i;
        long j = e07Var.g.e;
        if (e07Var.e) {
            return j == -9223372036854775807L || this.Y.s < j || !s0();
        }
        return false;
    }

    public final void B0() {
        long j;
        float f;
        long j2;
        e07 e07Var = this.H.i;
        if (e07Var != null) {
            long p = e07Var.e ? e07Var.a.p() : -9223372036854775807L;
            if (p != -9223372036854775807L) {
                if (!e07Var.g()) {
                    this.H.s(e07Var);
                    g();
                    t(false);
                    C();
                }
                Q(p, true);
                if (p != this.Y.s) {
                    io8 io8Var = this.Y;
                    this.Y = x(io8Var.b, p, io8Var.c, p, true, 5);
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
                    at6 at6Var = (at6) bf3Var.f;
                    at6Var.getClass();
                    long f2 = at6Var.f();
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
                    jo8 e = at6Var.e();
                    if (!e.equals((jo8) gh2Var.e)) {
                        gh2Var.b(e);
                        ((ba4) bf3Var.d).h.c(16, e).b();
                    }
                }
                long f3 = bf3Var.f();
                this.n0 = f3;
                long j3 = f3 - e07Var.p;
                long j4 = this.Y.s;
                if (!this.E.isEmpty() && !this.Y.b.c()) {
                    if (this.q0) {
                        this.q0 = false;
                    }
                    io8 io8Var2 = this.Y;
                    io8Var2.a.b(io8Var2.b.a);
                    int min = Math.min(this.p0, this.E.size());
                    if (min > 0 && this.E.get(min - 1) != null) {
                        pfc.e();
                        return;
                    } else {
                        if (min < this.E.size() && this.E.get(min) != null) {
                            pfc.e();
                            return;
                        }
                        this.p0 = min;
                    }
                }
                if (this.y.g()) {
                    boolean z2 = !this.Z.d;
                    io8 io8Var3 = this.Y;
                    this.Y = x(io8Var3.b, j3, io8Var3.c, j3, z2, 6);
                } else {
                    io8 io8Var4 = this.Y;
                    io8Var4.s = j3;
                    io8Var4.t = SystemClock.elapsedRealtime();
                }
            }
            this.Y.q = this.H.l.d();
            io8 io8Var5 = this.Y;
            io8Var5.r = o(io8Var5.q);
            io8 io8Var6 = this.Y;
            if (io8Var6.l && io8Var6.e == 3 && t0(io8Var6.a, io8Var6.b)) {
                io8 io8Var7 = this.Y;
                float f4 = 1.0f;
                if (io8Var7.o.a == 1.0f) {
                    ye3 ye3Var = this.J;
                    long l = l(io8Var7.a, io8Var7.b.a, io8Var7.s);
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
                            float T = pmc.T(j);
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
                            j2 = pmc.j(l - ((long) (Math.max(0.0f, ye3Var.k - 1.0f) / 1.0E-7f)), ye3Var.h, j8);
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
                            f4 = pmc.h((f * j11) + 1.0f, ye3Var.j, ye3Var.i);
                            ye3Var.k = f4;
                        }
                    }
                    if (this.y.e().a != f4) {
                        jo8 jo8Var = new jo8(f4, this.Y.o.b);
                        this.h.g(16);
                        this.y.b(jo8Var);
                        w(this.Y.o, this.y.e().a, false, false);
                    }
                }
            }
        }
    }

    public final void C() {
        boolean c;
        if (y(this.H.l)) {
            e07 e07Var = this.H.l;
            long o = o(!e07Var.e ? 0L : e07Var.a.g());
            e07 e07Var2 = this.H.i;
            long j = t0(this.Y.a, e07Var.g.a) ? this.J.h : -9223372036854775807L;
            dp8 dp8Var = this.L;
            j2c j2cVar = this.Y.a;
            a67 a67Var = e07Var.g.a;
            float f = this.y.e().a;
            boolean z = this.Y.l;
            yg6 yg6Var = new yg6(dp8Var, j2cVar, a67Var, o, f, this.d0, j);
            c = this.f.c(yg6Var);
            e07 e07Var3 = this.H.i;
            if (!c && e07Var3.e && o < 500000 && this.x > 0) {
                e07Var3.a.n(this.Y.s);
                c = this.f.c(yg6Var);
            }
        } else {
            c = false;
        }
        this.f0 = c;
        if (c) {
            e07 e07Var4 = this.H.l;
            e07Var4.getClass();
            ph6 ph6Var = new ph6();
            ph6Var.a = this.n0 - e07Var4.p;
            float f2 = this.y.e().a;
            m7f.f(f2 > 0.0f || f2 == -3.4028235E38f);
            ph6Var.b = f2;
            long j2 = this.e0;
            m7f.f(j2 >= 0 || j2 == -9223372036854775807L);
            ph6Var.c = j2;
            qh6 qh6Var = new qh6(ph6Var);
            m7f.p(e07Var4.m == null);
            e07Var4.a.u(qh6Var);
        }
        x0();
    }

    public final void C0(j2c j2cVar, a67 a67Var, j2c j2cVar2, a67 a67Var2, long j, boolean z) {
        boolean t0 = t0(j2cVar, a67Var);
        Object obj = a67Var.a;
        if (!t0) {
            jo8 jo8Var = a67Var.c() ? jo8.d : this.Y.o;
            bf3 bf3Var = this.y;
            if (bf3Var.e().equals(jo8Var)) {
                return;
            }
            this.h.g(16);
            bf3Var.b(jo8Var);
            w(this.Y.o, jo8Var.a, false, false);
            return;
        }
        g2c g2cVar = this.w;
        int i = j2cVar.g(obj, g2cVar).c;
        i2c i2cVar = this.s;
        j2cVar.n(i, i2cVar);
        fz6 fz6Var = i2cVar.i;
        String str = pmc.a;
        ye3 ye3Var = this.J;
        ye3Var.getClass();
        ye3Var.c = pmc.T(fz6Var.a);
        ye3Var.f = pmc.T(fz6Var.b);
        ye3Var.g = pmc.T(fz6Var.c);
        float f = fz6Var.d;
        if (f == -3.4028235E38f) {
            f = 0.97f;
        }
        ye3Var.j = f;
        float f2 = fz6Var.e;
        if (f2 == -3.4028235E38f) {
            f2 = 1.03f;
        }
        ye3Var.i = f2;
        if (f == 1.0f && f2 == 1.0f) {
            ye3Var.c = -9223372036854775807L;
        }
        ye3Var.a();
        if (j != -9223372036854775807L) {
            ye3Var.d = l(j2cVar, obj, j);
            ye3Var.a();
            return;
        }
        if (!Objects.equals(!j2cVar2.p() ? j2cVar2.m(j2cVar2.g(a67Var2.a, g2cVar).c, i2cVar, 0L).a : null, i2cVar.a) || z) {
            ye3Var.d = -9223372036854775807L;
            ye3Var.a();
        }
    }

    public final void D() {
        g07 g07Var = this.H;
        g07Var.p();
        e07 e07Var = g07Var.m;
        if (e07Var != null) {
            cs6 cs6Var = e07Var.a;
            if ((!e07Var.d || e07Var.e) && !cs6Var.d()) {
                j2c j2cVar = this.Y.a;
                if (e07Var.e) {
                    cs6Var.v();
                }
                Iterator it = this.f.o.values().iterator();
                while (it.hasNext()) {
                    if (((ze3) it.next()).b) {
                        return;
                    }
                }
                if (!e07Var.d) {
                    long j = e07Var.g.b;
                    e07Var.d = true;
                    cs6Var.q(this, j);
                    return;
                }
                ph6 ph6Var = new ph6();
                ph6Var.a = this.n0 - e07Var.p;
                float f = this.y.e().a;
                m7f.f(f > 0.0f || f == -3.4028235E38f);
                ph6Var.b = f;
                long j2 = this.e0;
                m7f.f(j2 >= 0 || j2 == -9223372036854775807L);
                ph6Var.c = j2;
                qh6 qh6Var = new qh6(ph6Var);
                m7f.p(e07Var.m == null);
                cs6Var.u(qh6Var);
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
        io8 io8Var = this.Y;
        boolean z = y94Var.a | (y94Var.b != io8Var);
        y94Var.a = z;
        y94Var.b = io8Var;
        if (z) {
            if (!io8Var.a.p()) {
                io8 io8Var2 = this.Y;
                boolean z2 = io8Var2.a.b(io8Var2.b.a) != -1;
                Locale locale = Locale.US;
                io8 io8Var3 = this.Y;
                m7f.o(String.format(locale, "periodUid %s not found in timeline %s with size %d triggered by msg %d", io8Var3.b.a, io8Var3.a.getClass().getName(), Integer.valueOf(this.Y.a.o()), Integer.valueOf(i)), z2);
            }
            y94 y94Var2 = this.Z;
            r94 r94Var = this.G.b;
            r94Var.j.e(new a34(r94Var, y94Var2, (byte) 7));
            this.Z = new y94(this.Y);
        }
    }

    public final void F(int i) {
        rj9 rj9Var = this.a[i];
        try {
            e07 e07Var = this.H.i;
            e07Var.getClass();
            ei0 d = rj9Var.d(e07Var);
            d.getClass();
            y1a y1aVar = d.r;
            y1aVar.getClass();
            y1aVar.b();
        } catch (IOException | RuntimeException e) {
            byte b = rj9Var.a.b;
            if (b != 3 && b != 5) {
                throw e;
            }
            lcc lccVar = this.H.i.o;
            lqd.d("ExoPlayerImplInternal", "Disabling track due to error: ".concat(is4.c(((da4[]) lccVar.d)[i].n())), e);
            lcc lccVar2 = new lcc((qj9[]) ((qj9[]) lccVar.c).clone(), (da4[]) ((da4[]) lccVar.d).clone(), (ncc) lccVar.e, (ry4) lccVar.f);
            ((qj9[]) lccVar2.c)[i] = null;
            ((da4[]) lccVar2.d)[i] = null;
            h(i);
            e07 e07Var2 = this.H.i;
            e07Var2.a(lccVar2, this.Y.s, false, new boolean[e07Var2.j.length]);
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
        j2c b;
        this.Z.a(1);
        int i = x94Var.a;
        int i2 = x94Var.b;
        int i3 = x94Var.c;
        aua auaVar = x94Var.d;
        n67 n67Var = this.I;
        ArrayList arrayList = n67Var.c;
        m7f.f(i >= 0 && i <= i2 && i2 <= arrayList.size() && i3 >= 0);
        n67Var.k = auaVar;
        if (i == i2 || i == i3) {
            b = n67Var.b();
        } else {
            int min = Math.min(i, i3);
            int max = Math.max(((i2 - i) + i3) - 1, i2 - 1);
            int i4 = ((m67) arrayList.get(min)).d;
            pmc.S(i, i2, i3, arrayList);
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
        this.Z.a(1);
        O(false, false, false, true);
        af3 af3Var = this.f;
        ConcurrentHashMap concurrentHashMap = af3Var.o;
        long id = Thread.currentThread().getId();
        long j = af3Var.p;
        m7f.o("Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper).", j == -1 || j == id);
        af3Var.p = id;
        dp8 dp8Var = this.L;
        ze3 ze3Var = (ze3) concurrentHashMap.get(dp8Var);
        if (ze3Var == null) {
            ze3 ze3Var2 = new ze3();
            ze3Var2.a = 1;
            concurrentHashMap.put(dp8Var, ze3Var2);
        } else {
            ze3Var.a++;
        }
        ze3 ze3Var3 = (ze3) concurrentHashMap.get(dp8Var);
        ze3Var3.getClass();
        Integer num = (Integer) af3Var.n.get(dp8Var.a);
        int intValue = (num == null || num.intValue() == -1) ? -1 : num.intValue();
        if (intValue == -1) {
            intValue = 13107200;
        }
        ze3Var3.c = intValue;
        ze3Var3.b = false;
        o0(this.Y.a.p() ? 4 : 2);
        io8 io8Var = this.Y;
        boolean z = io8Var.l;
        A0(this.Q.c(io8Var.e, z), io8Var.n, io8Var.m, z);
        n67 n67Var = this.I;
        ArrayList arrayList = n67Var.c;
        m7f.p(!n67Var.l);
        for (int i = 0; i < arrayList.size(); i++) {
            m67 m67Var = (m67) arrayList.get(i);
            n67Var.e(m67Var);
            n67Var.h.add(m67Var);
        }
        n67Var.l = true;
        this.h.h(2);
    }

    public final void K(eu2 eu2Var) {
        dya dyaVar;
        try {
            O(true, false, true, false);
            L();
            af3 af3Var = this.f;
            dp8 dp8Var = this.L;
            ConcurrentHashMap concurrentHashMap = af3Var.o;
            ze3 ze3Var = (ze3) concurrentHashMap.get(dp8Var);
            if (ze3Var != null) {
                int i = ze3Var.a - 1;
                ze3Var.a = i;
                if (i == 0) {
                    concurrentHashMap.remove(dp8Var);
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
                m7f.o("DefaultTrackSelector is accessed on the wrong thread.", Thread.currentThread().equals(hg3Var.h));
            }
            if (Build.VERSION.SDK_INT >= 32 && (dyaVar = hg3Var.i) != null) {
                dyaVar.e();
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
            rj9 rj9Var = this.a[i];
            ei0 ei0Var2 = rj9Var.a;
            m7f.p(ei0Var2.n == 0);
            ei0Var2.t();
            rj9Var.e = false;
            ei0 ei0Var3 = rj9Var.c;
            if (ei0Var3 != null) {
                m7f.p(ei0Var3.n == 0);
                ei0Var3.t();
                rj9Var.f = false;
            }
        }
    }

    public final void M(int i, int i2, aua auaVar) {
        this.Z.a(1);
        n67 n67Var = this.I;
        n67Var.getClass();
        m7f.f(i >= 0 && i <= i2 && i2 <= n67Var.c.size());
        n67Var.k = auaVar;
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
        float f = this.y.e().a;
        g07 g07Var = this.H;
        e07 e07Var = g07Var.i;
        e07 f2 = g07Var.f();
        lcc lccVar = null;
        e07 e07Var2 = e07Var;
        boolean z2 = true;
        while (e07Var2 != null && e07Var2.e) {
            io8 io8Var = this.Y;
            lcc j = e07Var2.j(f, io8Var.a, io8Var.l);
            lcc lccVar2 = e07Var2 == this.H.i ? j : lccVar;
            lcc lccVar3 = e07Var2.o;
            da4[] da4VarArr = (da4[]) j.d;
            boolean z3 = false;
            if (((da4[]) lccVar3.d).length == da4VarArr.length) {
                int i3 = 0;
                while (i3 < da4VarArr.length) {
                    if (j.p(lccVar3, i3)) {
                        i3++;
                        lccVar2 = lccVar2;
                        j = j;
                    }
                }
                lcc lccVar4 = lccVar2;
                if (e07Var2 == f2) {
                    z2 = false;
                }
                e07Var2 = e07Var2.m;
                lccVar = lccVar4;
            }
            g07 g07Var2 = this.H;
            if (z2) {
                e07 e07Var3 = g07Var2.i;
                boolean z4 = (g07Var2.s(e07Var3) & 1) != 0;
                boolean[] zArr = new boolean[this.a.length];
                lccVar2.getClass();
                long a = e07Var3.a(lccVar2, this.Y.s, z4, zArr);
                io8 io8Var2 = this.Y;
                if (io8Var2.e == 4 || a == io8Var2.s) {
                    z = false;
                } else {
                    z = false;
                    z3 = true;
                }
                io8 io8Var3 = this.Y;
                boolean z5 = z;
                i = 4;
                this.Y = x(io8Var3.b, a, io8Var3.c, io8Var3.d, z3, 5);
                if (z3) {
                    Q(a, true);
                }
                g();
                boolean[] zArr2 = new boolean[this.a.length];
                int i4 = z5;
                while (true) {
                    rj9[] rj9VarArr = this.a;
                    if (i4 >= rj9VarArr.length) {
                        break;
                    }
                    int c = rj9VarArr[i4].c();
                    zArr2[i4] = this.a[i4].j();
                    rj9 rj9Var = this.a[i4];
                    y1a y1aVar = e07Var3.c[i4];
                    bf3 bf3Var = this.y;
                    long j2 = this.n0;
                    boolean z6 = zArr[i4];
                    ei0 ei0Var = rj9Var.a;
                    if (rj9.k(ei0Var)) {
                        if (y1aVar != ei0Var.r) {
                            rj9Var.a(ei0Var, bf3Var);
                        } else if (z6) {
                            ei0Var.D(j2, z5, true);
                        }
                    }
                    ei0 ei0Var2 = rj9Var.c;
                    if (ei0Var2 != null && rj9.k(ei0Var2)) {
                        if (y1aVar != ei0Var2.r) {
                            rj9Var.a(ei0Var2, bf3Var);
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
                a0(e07Var3);
            } else {
                i = 4;
                g07Var2.s(e07Var2);
                if (e07Var2.e) {
                    long max = Math.max(e07Var2.g.b, this.n0 - e07Var2.p);
                    if (this.P) {
                        int i5 = 0;
                        while (true) {
                            rj9[] rj9VarArr2 = this.a;
                            if (i5 < rj9VarArr2.length) {
                                if (this.H.k[i5] == e07Var2 && rj9VarArr2[i5].h(e07Var2)) {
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
                    e07Var2.a(j, max, false, new boolean[e07Var2.j.length]);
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
        j2c j2cVar;
        j2c j2cVar2;
        a67 a67Var;
        ccc cccVar;
        lcc lccVar;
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
                lqd.d("ExoPlayerImplInternal", "Disable failed.", e);
            }
        }
        this.u0 = -9223372036854775807L;
        if (z) {
            for (rj9 rj9Var : this.a) {
                try {
                    rj9Var.n();
                } catch (RuntimeException e2) {
                    lqd.d("ExoPlayerImplInternal", "Reset failed.", e2);
                }
            }
        }
        this.l0 = 0;
        io8 io8Var = this.Y;
        a67 a67Var2 = io8Var.b;
        long j4 = io8Var.s;
        if (!this.Y.b.c()) {
            io8 io8Var2 = this.Y;
            g2c g2cVar = this.w;
            a67 a67Var3 = io8Var2.b;
            j2c j2cVar3 = io8Var2.a;
            if (!j2cVar3.p() && !j2cVar3.g(a67Var3.a, g2cVar).f) {
                j = this.Y.s;
                if (z2) {
                    j2 = j4;
                    j3 = j;
                    z5 = false;
                } else {
                    this.m0 = null;
                    Pair m = m(this.Y.a);
                    a67Var2 = (a67) m.first;
                    long longValue = ((Long) m.second).longValue();
                    z5 = a67Var2.equals(this.Y.b) ? false : true;
                    j2 = longValue;
                    j3 = -9223372036854775807L;
                }
                this.H.b();
                this.f0 = false;
                j2cVar = this.Y.a;
                if (z3 || !(j2cVar instanceof mp8)) {
                    j2cVar2 = j2cVar;
                } else {
                    mp8 mp8Var = (mp8) j2cVar;
                    aua auaVar = this.I.k;
                    j2c[] j2cVarArr = mp8Var.k;
                    j2c[] j2cVarArr2 = new j2c[j2cVarArr.length];
                    for (int i2 = 0; i2 < j2cVarArr.length; i2++) {
                        j2cVarArr2[i2] = new lp8(j2cVarArr[i2]);
                    }
                    j2cVar2 = new mp8(j2cVarArr2, mp8Var.l, auaVar);
                    if (a67Var2.b != -1) {
                        j2cVar2.g(a67Var2.a, this.w);
                        int i3 = this.w.c;
                        i2c i2cVar = this.s;
                        j2cVar2.m(i3, i2cVar, 0L);
                        if (i2cVar.a()) {
                            a67Var = new a67(a67Var2.d, a67Var2.a);
                            io8 io8Var3 = this.Y;
                            int i4 = io8Var3.e;
                            d94 d94Var = z4 ? null : io8Var3.f;
                            if (z5) {
                                cccVar = ccc.d;
                                lccVar = this.e;
                                xu5 xu5Var = zu5.b;
                                list = ji9.e;
                            } else {
                                cccVar = io8Var3.h;
                                lccVar = io8Var3.i;
                                list = io8Var3.j;
                            }
                            this.Y = new io8(j2cVar2, a67Var, j3, j2, i4, d94Var, false, cccVar, lccVar, list, a67Var, io8Var3.l, io8Var3.m, io8Var3.n, io8Var3.o, j2, 0L, j2, 0L, false);
                            if (z3) {
                                g07 g07Var = this.H;
                                if (!g07Var.q.isEmpty()) {
                                    ArrayList arrayList = new ArrayList();
                                    for (int i5 = 0; i5 < g07Var.q.size(); i5++) {
                                        ((e07) g07Var.q.get(i5)).i();
                                    }
                                    g07Var.q = arrayList;
                                    g07Var.m = null;
                                    g07Var.p();
                                }
                                n67 n67Var = this.I;
                                HashMap hashMap = n67Var.g;
                                for (l67 l67Var : hashMap.values()) {
                                    try {
                                        l67Var.a.p(l67Var.b);
                                    } catch (RuntimeException e3) {
                                        lqd.d("MediaSourceList", "Failed to release child source.", e3);
                                    }
                                    bi0 bi0Var = l67Var.a;
                                    k67 k67Var = l67Var.c;
                                    bi0Var.s(k67Var);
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
                io8 io8Var32 = this.Y;
                int i42 = io8Var32.e;
                if (z4) {
                }
                if (z5) {
                }
                this.Y = new io8(j2cVar2, a67Var, j3, j2, i42, d94Var, false, cccVar, lccVar, list, a67Var, io8Var32.l, io8Var32.m, io8Var32.n, io8Var32.o, j2, 0L, j2, 0L, false);
                if (z3) {
                }
            }
        }
        j = this.Y.c;
        if (z2) {
        }
        this.H.b();
        this.f0 = false;
        j2cVar = this.Y.a;
        if (z3) {
        }
        j2cVar2 = j2cVar;
        a67Var = a67Var2;
        io8 io8Var322 = this.Y;
        int i422 = io8Var322.e;
        if (z4) {
        }
        if (z5) {
        }
        this.Y = new io8(j2cVar2, a67Var, j3, j2, i422, d94Var, false, cccVar, lccVar, list, a67Var, io8Var322.l, io8Var322.m, io8Var322.n, io8Var322.o, j2, 0L, j2, 0L, false);
        if (z3) {
        }
    }

    public final void P() {
        e07 e07Var = this.H.i;
        this.c0 = e07Var != null && e07Var.g.h && this.b0;
    }

    public final void Q(long j, boolean z) {
        e07 e07Var = this.H.i;
        long j2 = j + (e07Var == null ? 1000000000000L : e07Var.p);
        this.n0 = j2;
        ((gh2) this.y.c).a(j2);
        for (rj9 rj9Var : this.a) {
            long j3 = this.n0;
            ei0 d = rj9Var.d(e07Var);
            if (d != null) {
                d.D(j3, false, z);
            }
        }
        for (e07 e07Var2 = r0.i; e07Var2 != null; e07Var2 = e07Var2.m) {
            for (da4 da4Var : (da4[]) e07Var2.o.d) {
                if (da4Var != null) {
                    da4Var.s();
                }
            }
        }
    }

    public final void R(j2c j2cVar, j2c j2cVar2) {
        if (j2cVar.p() && j2cVar2.p()) {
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
        for (rj9 rj9Var : this.a) {
            long j3 = this.n0;
            long j4 = this.o0;
            ei0 ei0Var = rj9Var.c;
            ei0 ei0Var2 = rj9Var.a;
            long j5 = rj9.k(ei0Var2) ? ei0Var2.j(j3, j4) : Long.MAX_VALUE;
            if (ei0Var != null && ei0Var.n != 0) {
                j5 = Math.min(j5, ei0Var.j(j3, j4));
            }
            r2 = Math.min(r2, pmc.i0(j5));
        }
        if (this.Y.m()) {
            e07 e07Var = this.H.i;
            if ((e07Var != null ? e07Var.m : null) != null) {
                if ((pmc.T(r2) * this.Y.o.a) + this.n0 >= r1.e()) {
                    r2 = Math.min(r2, j2);
                }
            }
        }
        this.h.a.sendEmptyMessageAtTime(2, j + r2);
    }

    public final void V(boolean z) {
        a67 a67Var = this.H.i.g.a;
        long X = X(a67Var, this.Y.s, true, false);
        if (X != this.Y.s) {
            io8 io8Var = this.Y;
            this.Y = x(a67Var, X, io8Var.c, io8Var.d, z, 5);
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
        io8 io8Var;
        int i;
        long j7;
        int i2;
        long j8;
        a67 a67Var2;
        long j9;
        long X;
        io8 io8Var2;
        a67 a67Var3;
        j2c j2cVar;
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
            u = (a67) m.first;
            j2 = ((Long) m.second).longValue();
            z = !ba4Var.Y.a.p();
            j = -9223372036854775807L;
        } else {
            Object obj = S.first;
            long longValue = ((Long) S.second).longValue();
            long j11 = aa4Var.c == -9223372036854775807L ? -9223372036854775807L : longValue;
            g07 g07Var = ba4Var.H;
            io8 io8Var3 = ba4Var.Y;
            u = g07Var.u(io8Var3, io8Var3.a, obj, longValue, true, false);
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
                    io8 io8Var4 = ba4Var.Y;
                    if (S == null) {
                        if (io8Var4.e != 1) {
                            ba4Var.o0(4);
                        }
                        ba4Var.O(false, true, false, true);
                    } else {
                        try {
                            if (u.equals(io8Var4.b)) {
                                try {
                                    e07 e07Var = ba4Var.H.i;
                                    if (e07Var == null || !e07Var.e || j2 == 0) {
                                        j6 = j2;
                                    } else {
                                        cs6 cs6Var = e07Var.a;
                                        long j12 = ba4Var.s.l;
                                        if (ba4Var.U && j12 != -9223372036854775807L) {
                                            ba4Var.T.getClass();
                                        }
                                        j6 = cs6Var.h(j2, ba4Var.S);
                                    }
                                    if (pmc.i0(j6) == pmc.i0(ba4Var.Y.s) && ((i = (io8Var = ba4Var.Y).e) == 2 || i == 3)) {
                                        j7 = io8Var.s;
                                        i2 = 2;
                                        j8 = j7;
                                        z2 = z;
                                        a67Var2 = u;
                                        j9 = j;
                                        ba4Var.Y = ba4Var.x(a67Var2, j7, j9, j8, z2, i2);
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
                                    ba4Var.Y = ba4Var.x(a67Var, j4, j3, j4, z2, 2);
                                    throw th;
                                }
                            } else {
                                z2 = z;
                                a67Var = u;
                                j5 = j;
                                j6 = j2;
                            }
                            ba4Var.C0(j2cVar, a67Var3, j2cVar, io8Var2.b, j10, true);
                            a67Var2 = a67Var3;
                            j9 = j10;
                            j7 = X;
                            i2 = 2;
                            j8 = j7;
                            ba4Var = this;
                            ba4Var.Y = ba4Var.x(a67Var2, j7, j9, j8, z2, i2);
                        } catch (Throwable th2) {
                            th = th2;
                            a67Var = a67Var3;
                            j3 = j10;
                            j4 = X;
                            ba4Var.Y = ba4Var.x(a67Var, j4, j3, j4, z2, 2);
                            throw th;
                        }
                        X = ba4Var.X(a67Var, j6, ba4Var.z(), ba4Var.Y.e == 4);
                        z2 |= j2 != X;
                        io8Var2 = ba4Var.Y;
                        a67Var3 = a67Var;
                        j2cVar = io8Var2.a;
                        j10 = j5;
                    }
                }
                z2 = z;
                a67Var2 = u;
                j7 = j2;
                j9 = j;
                i2 = 2;
                j8 = j7;
                ba4Var = this;
                ba4Var.Y = ba4Var.x(a67Var2, j7, j9, j8, z2, i2);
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
        g07 g07Var;
        byte b;
        w0();
        boolean z3 = true;
        D0(false, true);
        if (z2 || this.Y.e == 3) {
            o0(2);
        }
        e07 e07Var = this.H.i;
        e07 e07Var2 = e07Var;
        while (e07Var2 != null && !a67Var.equals(e07Var2.g.a)) {
            e07Var2 = e07Var2.m;
        }
        if (z || e07Var != e07Var2 || (e07Var2 != null && e07Var2.p + j < 0)) {
            for (int i = 0; i < this.a.length; i++) {
                h(i);
            }
            this.u0 = -9223372036854775807L;
            if (e07Var2 != null) {
                while (true) {
                    g07Var = this.H;
                    if (g07Var.i == e07Var2) {
                        break;
                    }
                    g07Var.a();
                }
                g07Var.s(e07Var2);
                e07Var2.p = 1000000000000L;
                m7f.p(!z());
                k(this.H.d().e(), new boolean[this.a.length]);
                a0(e07Var2);
            }
        }
        g();
        if (this.U) {
            for (rj9 rj9Var : this.a) {
                if (rj9Var.j() && ((b = rj9Var.a.b) == 2 || b == 4)) {
                    this.V = true;
                    break;
                }
            }
        }
        g07 g07Var2 = this.H;
        if (e07Var2 != null) {
            g07Var2.s(e07Var2);
            if (!e07Var2.e) {
                e07Var2.g = e07Var2.g.b(j, -9223372036854775807L);
            } else if (e07Var2.f) {
                if (this.U) {
                    this.T.getClass();
                    if (!this.Y.a.p() && e07Var2.g.a.equals(this.Y.b)) {
                        long j2 = e07Var2.p + j;
                        boolean z4 = true;
                        for (rj9 rj9Var2 : this.a) {
                            if (rj9Var2.j()) {
                                ei0 d = rj9Var2.d(e07Var2);
                                z4 &= d != null && d.I(j2);
                            }
                        }
                        if (z4) {
                            cs6 cs6Var = e07Var2.a;
                            long j3 = this.Y.s;
                            z7a z7aVar = z7a.e;
                            if (cs6Var.h(j3, z7aVar) == e07Var2.a.h(j, z7aVar)) {
                                z3 = false;
                            }
                        }
                    }
                }
                j = e07Var2.a.m(j);
                e07Var2.a.n(j - this.x);
            }
            Q(j, z3);
            C();
        } else {
            g07Var2.b();
            Q(j, true);
        }
        t(false);
        this.h.h(2);
        return j;
    }

    public final void Y(hp8 hp8Var) {
        hp8Var.getClass();
        crb crbVar = this.h;
        if (hp8Var.e != this.r) {
            crbVar.c(15, hp8Var).b();
            return;
        }
        synchronized (hp8Var) {
        }
        try {
            hp8Var.a.d(hp8Var.c, hp8Var.d);
            hp8Var.a(true);
            int i = this.Y.e;
            if (i == 3 || i == 2) {
                crbVar.h(2);
            }
        } catch (Throwable th) {
            hp8Var.a(true);
            throw th;
        }
    }

    public final void Z(hp8 hp8Var) {
        Looper looper = hp8Var.e;
        if (looper.getThread().isAlive()) {
            this.F.a(looper, null).e(new wy3(this, hp8Var));
        } else {
            lqd.f("TAG", "Trying to send message on a dead thread.");
            hp8Var.a(false);
        }
    }

    @Override // c07
    public final void a(d07 d07Var) {
        this.h.c(8, d07Var).b();
    }

    public final void a0(e07 e07Var) {
        for (int i = 0; i < this.a.length; i++) {
            e07Var.h[i] = true;
        }
    }

    @Override // dpc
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
        dya dyaVar;
        ba4 ba4Var;
        hg3 hg3Var = this.d;
        if (!hg3Var.j.equals(y00Var)) {
            hg3Var.j = y00Var;
            if (hg3Var.g.A0 && Build.VERSION.SDK_INT >= 32 && (dyaVar = hg3Var.i) != null && dyaVar.b && (ba4Var = hg3Var.a) != null) {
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
                        lqd.f("AudioFocusManager", "Specify a proper usage in the audio attributes for audio focus handling. Using AUDIOFOCUS_GAIN by default.");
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
                        dt8.q(i, "Unidentified audio usage: ", "AudioFocusManager");
                        break;
                    case 16:
                        b = 4;
                        break;
                }
                k10Var.f = b;
                m7f.e("Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.", b != 1 || b == 0);
            }
            b = 0;
            k10Var.f = b;
            m7f.e("Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.", b != 1 || b == 0);
        }
        io8 io8Var = this.Y;
        boolean z2 = io8Var.l;
        A0(k10Var.c(io8Var.e, z2), io8Var.n, io8Var.m, z2);
    }

    @Override // iha
    public final void c(jha jhaVar) {
        this.h.c(9, (d07) jhaVar).b();
    }

    public final void c0(int i) {
        for (rj9 rj9Var : this.a) {
            ei0 ei0Var = rj9Var.a;
            byte b = ei0Var.b;
            if (b == 1 || b == 2) {
                ei0Var.d(10, Integer.valueOf(i));
                ei0 ei0Var2 = rj9Var.c;
                if (ei0Var2 != null) {
                    ei0Var2.d(10, Integer.valueOf(i));
                }
            }
        }
    }

    public final void d(w94 w94Var, int i) {
        this.Z.a(1);
        n67 n67Var = this.I;
        if (i == -1) {
            i = n67Var.c.size();
        }
        u(n67Var.a(i, w94Var.a, w94Var.b), false);
    }

    public final void d0(boolean z, eu2 eu2Var) {
        if (this.i0 != z) {
            this.i0 = z;
            if (!z) {
                for (rj9 rj9Var : this.a) {
                    rj9Var.n();
                }
            }
        }
        if (eu2Var != null) {
            eu2Var.e();
        }
    }

    public final void e() {
        for (rj9 rj9Var : this.a) {
            d4a d4aVar = this.U ? this.T : null;
            rj9Var.a.d(18, d4aVar);
            ei0 ei0Var = rj9Var.c;
            if (ei0Var != null) {
                ei0Var.d(18, d4aVar);
            }
        }
    }

    public final void e0(u94 u94Var) {
        for (rj9 rj9Var : this.a) {
            ei0 ei0Var = rj9Var.a;
            if (ei0Var.b == 4) {
                ei0Var.d(23, u94Var);
                ei0 ei0Var2 = rj9Var.c;
                if (ei0Var2 != null) {
                    ei0Var2.d(23, u94Var);
                }
            }
        }
    }

    public final boolean f() {
        if (this.P) {
            for (rj9 rj9Var : this.a) {
                if (rj9Var.g()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void f0(w94 w94Var) {
        this.Z.a(1);
        int i = w94Var.c;
        aua auaVar = w94Var.b;
        ArrayList arrayList = w94Var.a;
        if (i != -1) {
            this.m0 = new aa4(new mp8(arrayList, auaVar), w94Var.c, w94Var.d);
        }
        n67 n67Var = this.I;
        ArrayList arrayList2 = n67Var.c;
        n67Var.f(0, arrayList2.size());
        u(n67Var.a(arrayList2.size(), arrayList, auaVar), false);
    }

    public final void g() {
        ei0 ei0Var;
        if (this.P && f()) {
            for (rj9 rj9Var : this.a) {
                int c = rj9Var.c();
                bf3 bf3Var = this.y;
                if (rj9Var.g()) {
                    byte b = rj9Var.d;
                    byte b2 = 1;
                    boolean z = b == 5 || b == 2;
                    if (b != 5 && b != 3) {
                        b2 = 0;
                    }
                    if (z) {
                        try {
                            ei0Var = rj9Var.a;
                        } catch (RuntimeException e) {
                            lqd.d("RendererHolder", "Disable prewarming failed.", e);
                        }
                    } else {
                        ei0Var = rj9Var.c;
                        ei0Var.getClass();
                    }
                    rj9Var.a(ei0Var, bf3Var);
                    try {
                        rj9Var.l(z);
                    } catch (RuntimeException e2) {
                        lqd.d("RendererHolder", "Reset prewarming failed.", e2);
                    }
                    rj9Var.d = b2;
                }
                this.l0 -= c - rj9Var.c();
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
        rj9[] rj9VarArr = this.a;
        int c = rj9VarArr[i].c();
        rj9 rj9Var = rj9VarArr[i];
        ei0 ei0Var = rj9Var.a;
        bf3 bf3Var = this.y;
        rj9Var.a(ei0Var, bf3Var);
        ei0 ei0Var2 = rj9Var.c;
        if (ei0Var2 != null) {
            byte b = rj9Var.d;
            boolean z = true;
            if (b != 5 && b != 1 && b != 3) {
                z = false;
            }
            rj9Var.a(ei0Var2, bf3Var);
            rj9Var.l(false);
            if (z) {
                ei0 ei0Var3 = rj9Var.a;
                ei0Var2.getClass();
                ei0Var2.d(17, ei0Var3);
            }
        }
        rj9Var.d = (byte) 0;
        G(i, false);
        this.l0 -= c;
    }

    public final void h0(jo8 jo8Var) {
        this.h.g(16);
        bf3 bf3Var = this.y;
        bf3Var.b(jo8Var);
        jo8 e = bf3Var.e();
        w(e, e.a, true, true);
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i;
        crb crbVar;
        int i2;
        e07 e07Var;
        a67 a67Var;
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
                    h0((jo8) message.obj);
                    break;
                case 5:
                    this.S = (z7a) message.obj;
                    break;
                case 6:
                    v0(false, true);
                    break;
                case 7:
                    K((eu2) message.obj);
                    return true;
                case 8:
                    v((d07) message.obj);
                    break;
                case 9:
                    r((d07) message.obj);
                    break;
                case 10:
                    this.d.i((kcc) message.obj);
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
                    Y((hp8) message.obj);
                    break;
                case 15:
                    Z((hp8) message.obj);
                    break;
                case 16:
                    jo8 jo8Var = (jo8) message.obj;
                    w(jo8Var, jo8Var.a, true, false);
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
                    M(message.arg1, message.arg2, (aua) message.obj);
                    break;
                case 21:
                    n0((aua) message.obj);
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
                case sv7.S /* 30 */:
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
                    p0((dpc) message.obj);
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
                    l0((d4a) message.obj);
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
            g07 g07Var = this.H;
            if (b == 1 && e.r == null) {
                rj9 rj9Var = this.a[e.f];
                e07 e07Var2 = g07Var.i;
                while (true) {
                    if (e07Var2 == null) {
                        e07Var2 = g07Var.d();
                        break;
                    }
                    if (rj9Var.i(e07Var2)) {
                        break;
                    }
                    e07Var2 = e07Var2.m;
                }
                if (e07Var2 != null) {
                    e = e.a(e07Var2.g.a);
                }
            }
            int i4 = e.f;
            byte b2 = e.d;
            crb crbVar2 = this.h;
            if (b2 == 1 && (a67Var = e.r) != null && A(i4, a67Var)) {
                this.v0 = true;
                g();
                e07 k = g07Var.k(i4);
                e07 e07Var3 = g07Var.i;
                if (e07Var3 != k) {
                    while (e07Var3 != null) {
                        e07 e07Var4 = e07Var3.m;
                        if (e07Var4 == k) {
                            break;
                        }
                        e07Var3 = e07Var4;
                    }
                }
                g07Var.s(e07Var3);
                if (this.Y.e != 4) {
                    C();
                    crbVar2.h(2);
                }
            } else {
                d94 d94Var = this.r0;
                if (d94Var != null) {
                    d94Var.addSuppressed(e);
                    e = this.r0;
                }
                if (e.d != 1 || g07Var.i == g07Var.f()) {
                    crbVar = crbVar2;
                } else {
                    e07 e07Var5 = g07Var.i;
                    while (true) {
                        if (e07Var5 == null) {
                            e07Var5 = g07Var.d();
                            break;
                        }
                        if (e07Var5.g.a.equals(e.r)) {
                            break;
                        }
                        e07Var5 = e07Var5.m;
                    }
                    while (true) {
                        e07Var = g07Var.i;
                        if (e07Var == e07Var5) {
                            break;
                        }
                        g07Var.a();
                    }
                    m7f.k(e07Var);
                    E(message.what);
                    f07 f07Var = e07Var.g;
                    a67 a67Var2 = f07Var.a;
                    long j = f07Var.b;
                    crbVar = crbVar2;
                    this.Y = x(a67Var2, j, f07Var.d, j, true, 0);
                }
                if (e.s && (this.r0 == null || (i2 = e.a) == 5004 || i2 == 5003)) {
                    lqd.g("ExoPlayerImplInternal", "Recoverable renderer error", e);
                    if (this.r0 == null) {
                        this.r0 = e;
                    }
                    brb c = crbVar.c(25, e);
                    Handler handler = crbVar.a;
                    Message message2 = c.a;
                    message2.getClass();
                    handler.sendMessageAtFrontOfQueue(message2);
                    c.a();
                } else {
                    lqd.d("ExoPlayerImplInternal", "Playback error", e);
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
            lqd.d("ExoPlayerImplInternal", "Playback error", d94Var2);
            v0(true, false);
            this.Y = this.Y.f(d94Var2);
        } catch (ti0 e6) {
            s(e6, 1002);
        } catch (w68 e7) {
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
        io8 io8Var;
        long j3;
        boolean z4;
        boolean z5;
        long j4;
        boolean z6;
        boolean z7;
        io8 io8Var2;
        int i2;
        byte b;
        long j5;
        f07 e;
        e07 e07Var;
        long j6;
        int i3;
        e07 d;
        e07 d2;
        byte b2;
        rj9[] rj9VarArr;
        g07 g07Var;
        boolean z8;
        e07 e07Var2;
        e07 e07Var3;
        int i4;
        e07 a;
        boolean z9;
        byte b3;
        int i5;
        int i6;
        int i7;
        boolean z10;
        e07[] e07VarArr;
        byte b4;
        e07 e07Var4;
        byte b5;
        byte b6;
        e07 c;
        e07 e07Var5;
        boolean z11;
        lcc lccVar;
        long j7;
        boolean z12;
        this.F.getClass();
        long uptimeMillis = SystemClock.uptimeMillis();
        this.h.g(2);
        io8 io8Var3 = this.Y;
        int i8 = io8Var3.e;
        if (i8 == 1 || i8 == 4) {
            return;
        }
        int i9 = 0;
        if (io8Var3.a.p() || !this.I.l) {
            j = uptimeMillis;
            i = 5;
        } else {
            this.H.r(this.n0);
            g07 g07Var2 = this.H;
            e07 e07Var6 = g07Var2.l;
            if (e07Var6 == null || (!e07Var6.g.i && e07Var6.g() && g07Var2.l.g.e != -9223372036854775807L && g07Var2.n < 100)) {
                g07 g07Var3 = this.H;
                long j8 = this.n0;
                io8 io8Var4 = this.Y;
                j5 = -9223372036854775807L;
                e07 e07Var7 = g07Var3.l;
                if (e07Var7 == null) {
                    j = uptimeMillis;
                    e = g07Var3.h(io8Var4.a, io8Var4.b, io8Var4.c, io8Var4.s, -9223372036854775807L);
                } else {
                    j = uptimeMillis;
                    e = g07Var3.e(io8Var4.a, e07Var7, j8);
                }
                if (e != null) {
                    g07 g07Var4 = this.H;
                    e07 e07Var8 = g07Var4.l;
                    long j9 = e07Var8 == null ? 1000000000000L : (e07Var8.p + e07Var8.g.e) - e.b;
                    int i10 = 0;
                    while (true) {
                        if (i10 >= g07Var4.q.size()) {
                            e07Var = null;
                            break;
                        }
                        f07 f07Var = ((e07) g07Var4.q.get(i10)).g;
                        long j10 = f07Var.e;
                        long j11 = e.e;
                        if ((j10 == -9223372036854775807L || j10 == j11) && f07Var.b == e.b && f07Var.a.equals(e.a)) {
                            e07Var = (e07) g07Var4.q.remove(i10);
                            break;
                        }
                        i10++;
                    }
                    if (e07Var == null) {
                        ba4 ba4Var = (ba4) g07Var4.e.b;
                        ei0[] ei0VarArr = ba4Var.b;
                        hg3 hg3Var = ba4Var.d;
                        af3 af3Var = ba4Var.f;
                        dp8 dp8Var = ba4Var.L;
                        af3Var.getClass();
                        w37 w37Var = new w37(af3Var, dp8Var);
                        n67 n67Var = ba4Var.I;
                        lcc lccVar2 = ba4Var.e;
                        ba4Var.t0.getClass();
                        e07Var = new e07(ei0VarArr, j9, hg3Var, w37Var, n67Var, e, lccVar2);
                    } else {
                        e07Var.g = e;
                        e07Var.p = j9;
                    }
                    e07 e07Var9 = g07Var4.l;
                    if (e07Var9 == null) {
                        g07Var4.i = e07Var;
                        Arrays.fill(g07Var4.j, e07Var);
                        Arrays.fill(g07Var4.k, e07Var);
                    } else if (e07Var != e07Var9.m) {
                        e07Var9.b();
                        e07Var9.m = e07Var;
                        e07Var9.c();
                    }
                    g07Var4.o = null;
                    g07Var4.l = e07Var;
                    g07Var4.n++;
                    g07Var4.q();
                    if (!e07Var.d) {
                        long j12 = e.b;
                        e07Var.d = true;
                        e07Var.a.q(this, j12);
                    } else if (e07Var.e) {
                        this.h.c(8, e07Var.a).b();
                    }
                    if (this.H.i == e07Var) {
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
            g07 g07Var5 = this.H;
            long j13 = 10000000;
            if (!this.c0 && this.P && !this.v0 && !f() && (c = g07Var5.c()) != null && c == g07Var5.d() && (e07Var5 = c.m) != null && (z11 = e07Var5.e)) {
                m7f.p(z11);
                if (((long) ((e07Var5.e() - this.n0) / this.y.e().a)) > 10000000) {
                    j6 = 10000000;
                    i3 = 0;
                } else {
                    int i11 = 0;
                    while (true) {
                        e07[] e07VarArr2 = g07Var5.k;
                        if (i11 >= e07VarArr2.length) {
                            break;
                        }
                        e07 e07Var10 = e07VarArr2[i11];
                        e07Var10.getClass();
                        e07VarArr2[i11] = e07Var10.m;
                        g07Var5.q();
                        i11++;
                    }
                    rj9[] rj9VarArr2 = this.a;
                    i9 = 0;
                    e07 c2 = g07Var5.c();
                    if (c2 != null) {
                        lcc lccVar3 = c2.o;
                        boolean z13 = false;
                        while (i9 < rj9VarArr2.length) {
                            if (lccVar3.q(i9)) {
                                rj9 rj9Var = rj9VarArr2[i9];
                                if (rj9Var.c == null || rj9Var.g()) {
                                    lccVar = lccVar3;
                                    j7 = j13;
                                    z12 = false;
                                } else {
                                    rj9 rj9Var2 = rj9VarArr2[i9];
                                    m7f.p(!rj9Var2.g());
                                    if (rj9.k(rj9Var2.a)) {
                                        rj9Var2.d = (byte) 4;
                                    } else {
                                        ei0 ei0Var = rj9Var2.c;
                                        if (ei0Var != null && ei0Var.n != 0) {
                                            rj9Var2.d = (byte) 5;
                                        } else if (rj9Var2.d == 0) {
                                            rj9Var2.d = (byte) 2;
                                        } else {
                                            rj9Var2.d = (byte) 3;
                                        }
                                    }
                                    lccVar = lccVar3;
                                    j7 = j13;
                                    z12 = false;
                                    j(c2, i9, false, c2.e());
                                }
                            } else {
                                lccVar = lccVar3;
                                j7 = j13;
                                z12 = z13;
                            }
                            i9++;
                            z13 = z12;
                            lccVar3 = lccVar;
                            j13 = j7;
                        }
                        j6 = j13;
                        boolean z14 = z13;
                        i3 = z14;
                        if (f()) {
                            this.u0 = c2.a.p();
                            i3 = z14;
                            if (!c2.g()) {
                                g07Var5.s(c2);
                                t(z14);
                                C();
                                i3 = z14;
                            }
                        }
                    }
                }
                boolean z15 = this.P;
                rj9[] rj9VarArr3 = this.a;
                g07 g07Var6 = this.H;
                d = g07Var6.d();
                if (d != null) {
                    if (d.m != null && !this.c0) {
                        e07 d3 = g07Var6.d();
                        if (d3.e) {
                            rj9[] rj9VarArr4 = this.a;
                            int length = rj9VarArr4.length;
                            int i12 = i3;
                            while (true) {
                                if (i12 < length) {
                                    rj9 rj9Var3 = rj9VarArr4[i12];
                                    if (!rj9Var3.e(d3, rj9Var3.a) || !rj9Var3.e(d3, rj9Var3.c)) {
                                        break;
                                    } else {
                                        i12++;
                                    }
                                } else if (!f() || g07Var6.c() != g07Var6.d()) {
                                    e07 e07Var11 = d.m;
                                    if (e07Var11.e || this.n0 >= e07Var11.e()) {
                                        boolean z16 = d.m.e;
                                        if (z16) {
                                            m7f.p(z16);
                                        }
                                        lcc lccVar4 = d.o;
                                        int i13 = i3;
                                        while (true) {
                                            e07VarArr = g07Var6.j;
                                            if (i13 >= e07VarArr.length) {
                                                break;
                                            }
                                            e07[] e07VarArr3 = g07Var6.k;
                                            e07 e07Var12 = e07VarArr3[i13];
                                            e07 e07Var13 = e07VarArr[i13];
                                            if (e07Var12 == e07Var13) {
                                                e07Var13.getClass();
                                                e07VarArr3[i13] = e07Var13.m;
                                            }
                                            e07 e07Var14 = e07VarArr[i13];
                                            e07Var14.getClass();
                                            e07VarArr[i13] = e07Var14.m;
                                            g07Var6.q();
                                            e07VarArr[i13].getClass();
                                            i13++;
                                        }
                                        e07 e07Var15 = e07VarArr[i3];
                                        e07Var15.getClass();
                                        lcc lccVar5 = e07Var15.o;
                                        j2c j2cVar = this.Y.a;
                                        long j14 = j5;
                                        C0(j2cVar, e07Var15.g.a, j2cVar, d.g.a, -9223372036854775807L, false);
                                        if (e07Var15.e && ((z15 && this.u0 != j14) || e07Var15.a.p() != j14)) {
                                            this.u0 = j14;
                                            boolean z17 = z15 && !this.v0;
                                            if (z17) {
                                                int i14 = 0;
                                                while (true) {
                                                    if (i14 >= rj9VarArr3.length) {
                                                        break;
                                                    }
                                                    boolean q = lccVar5.q(i14);
                                                    da4[] da4VarArr = (da4[]) lccVar5.d;
                                                    if (q && rj9VarArr3[i14].a.b != -2 && !um7.a(da4VarArr[i14].n().t, da4VarArr[i14].n().l) && !rj9VarArr3[i14].g()) {
                                                        z17 = false;
                                                        break;
                                                    }
                                                    i14++;
                                                }
                                            }
                                            if (!z17) {
                                                long e2 = e07Var15.e();
                                                int length2 = rj9VarArr3.length;
                                                int i15 = 0;
                                                while (i15 < length2) {
                                                    rj9 rj9Var4 = rj9VarArr3[i15];
                                                    ei0 ei0Var2 = rj9Var4.c;
                                                    ei0 ei0Var3 = rj9Var4.a;
                                                    if (rj9.k(ei0Var3) && (b6 = rj9Var4.d) != 5 && b6 != 2) {
                                                        rj9.o(ei0Var3, e2);
                                                    }
                                                    if (ei0Var2 == null || ei0Var2.n == 0 || (b5 = rj9Var4.d) == 4 || b5 == 3) {
                                                        e07Var4 = e07Var15;
                                                    } else {
                                                        e07Var4 = e07Var15;
                                                        rj9.o(ei0Var2, e2);
                                                    }
                                                    i15++;
                                                    e07Var15 = e07Var4;
                                                }
                                                e07 e07Var16 = e07Var15;
                                                if (!e07Var16.g()) {
                                                    g07Var6.s(e07Var16);
                                                    t(false);
                                                    C();
                                                }
                                            }
                                        }
                                        for (rj9 rj9Var5 : rj9VarArr3) {
                                            long e3 = e07Var15.e();
                                            ei0 ei0Var4 = rj9Var5.a;
                                            int i16 = rj9Var5.b;
                                            boolean q2 = lccVar4.q(i16);
                                            boolean q3 = lccVar5.q(i16);
                                            ei0 ei0Var5 = rj9Var5.c;
                                            if (ei0Var5 == null || (b4 = rj9Var5.d) == 4 || b4 == 3 || (b4 == 0 && rj9.k(ei0Var4))) {
                                                ei0Var5 = ei0Var4;
                                            }
                                            if (q2 && !ei0Var5.E) {
                                                boolean z18 = ei0Var4.b == -2;
                                                qj9 qj9Var = ((qj9[]) lccVar4.c)[i16];
                                                qj9 qj9Var2 = ((qj9[]) lccVar5.c)[i16];
                                                if (!q3 || !Objects.equals(qj9Var2, qj9Var) || z18 || rj9Var5.g()) {
                                                    rj9.o(ei0Var5, e3);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else if (d.g.i || this.c0) {
                        for (rj9 rj9Var6 : rj9VarArr3) {
                            if (rj9Var6.i(d)) {
                                ei0 d4 = rj9Var6.d(d);
                                d4.getClass();
                                if (d4.m()) {
                                    long j15 = d.g.e;
                                    long j16 = (j15 == j5 || j15 == Long.MIN_VALUE) ? j5 : j15 + d.p;
                                    ei0 d5 = rj9Var6.d(d);
                                    d5.getClass();
                                    rj9.o(d5, j16);
                                }
                            }
                        }
                    }
                }
                g07 g07Var7 = this.H;
                d2 = g07Var7.d();
                if (d2 != null && g07Var7.i != d2) {
                    for (i7 = 0; i7 < this.a.length; i7++) {
                        if (!d2.h[i7]) {
                            e07 d6 = g07Var7.d();
                            lcc lccVar6 = d6.o;
                            rj9[] rj9VarArr5 = this.a;
                            boolean z19 = true;
                            for (rj9 rj9Var7 : rj9VarArr5) {
                                int c3 = rj9Var7.c();
                                bf3 bf3Var = this.y;
                                int m = rj9Var7.m(rj9Var7.a, d6, lccVar6, bf3Var);
                                int m2 = rj9Var7.m(rj9Var7.c, d6, lccVar6, bf3Var);
                                if (m == 1) {
                                    m = m2;
                                }
                                if ((m & 2) != 0 && (z10 = this.k0) && z10) {
                                    this.k0 = false;
                                    if (this.Y.p) {
                                        this.h.h(2);
                                    }
                                }
                                this.l0 -= c3 - rj9Var7.c();
                                z19 &= (m & 1) != 0;
                            }
                            if (z19) {
                                for (int i17 = 0; i17 < rj9VarArr5.length; i17++) {
                                    if (lccVar6.q(i17) && !rj9VarArr5[i17].i(d6)) {
                                        j(d6, i17, false, d6.e());
                                    }
                                }
                            }
                            b2 = 3;
                            if (z19) {
                                a0(g07Var7.d());
                            }
                            rj9VarArr = this.a;
                            g07Var = this.H;
                            z8 = false;
                            loop9: while (s0() && !this.c0 && (e07Var2 = g07Var.i) != null && (e07Var3 = e07Var2.m) != null && this.n0 >= e07Var3.e()) {
                                for (i4 = 0; i4 < this.a.length; i4++) {
                                    if (!e07Var3.h[i4]) {
                                        break loop9;
                                    }
                                }
                                if (z8) {
                                    E(-1);
                                }
                                this.v0 = false;
                                a = g07Var.a();
                                a.getClass();
                                if (this.Y.b.a.equals(a.g.a.a)) {
                                    a67 a67Var = this.Y.b;
                                    if (a67Var.b == -1) {
                                        a67 a67Var2 = a.g.a;
                                        if (a67Var2.b == -1 && a67Var.e != a67Var2.e) {
                                            z9 = true;
                                            f07 f07Var2 = a.g;
                                            a67 a67Var3 = f07Var2.a;
                                            boolean z20 = z9;
                                            long j17 = f07Var2.b;
                                            b3 = b2;
                                            this.Y = x(a67Var3, j17, f07Var2.d, j17, !z20, 0);
                                            P();
                                            B0();
                                            for (i5 = 0; i5 < rj9VarArr.length; i5++) {
                                                if ((!this.P ? false : this.a[i5].g()) && a == g07Var.k[i5]) {
                                                    rj9 rj9Var8 = rj9VarArr[i5];
                                                    byte b7 = rj9Var8.d;
                                                    if (b7 == 4 || b7 == 5) {
                                                        boolean z21 = b7 == 5;
                                                        ei0 ei0Var6 = rj9Var8.a;
                                                        ei0 ei0Var7 = rj9Var8.c;
                                                        if (z21) {
                                                            ei0Var7.getClass();
                                                            ei0Var7.d(17, ei0Var6);
                                                        } else {
                                                            ei0Var7.getClass();
                                                            ei0Var6.d(17, ei0Var7);
                                                        }
                                                        rj9Var8.d = rj9Var8.d == 5 ? (byte) 0 : (byte) 1;
                                                    } else if (b7 == 2) {
                                                        rj9Var8.d = (byte) 0;
                                                    } else if (b7 == b3) {
                                                        rj9Var8.d = (byte) 1;
                                                    }
                                                }
                                            }
                                            if (this.Y.e == b3) {
                                                u0();
                                            }
                                            lcc lccVar7 = g07Var.i.o;
                                            for (i6 = 0; i6 < rj9VarArr.length; i6++) {
                                                if (lccVar7.q(i6)) {
                                                    rj9 rj9Var9 = rj9VarArr[i6];
                                                    ei0 ei0Var8 = rj9Var9.c;
                                                    ei0 ei0Var9 = rj9Var9.a;
                                                    if (rj9.k(ei0Var9)) {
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
                                f07 f07Var22 = a.g;
                                a67 a67Var32 = f07Var22.a;
                                boolean z202 = z9;
                                long j172 = f07Var22.b;
                                b3 = b2;
                                this.Y = x(a67Var32, j172, f07Var22.d, j172, !z202, 0);
                                P();
                                B0();
                                while (i5 < rj9VarArr.length) {
                                }
                                if (this.Y.e == b3) {
                                }
                                lcc lccVar72 = g07Var.i.o;
                                while (i6 < rj9VarArr.length) {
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
                rj9VarArr = this.a;
                g07Var = this.H;
                z8 = false;
                loop9: while (s0()) {
                    while (i4 < this.a.length) {
                    }
                    if (z8) {
                    }
                    this.v0 = false;
                    a = g07Var.a();
                    a.getClass();
                    if (this.Y.b.a.equals(a.g.a.a)) {
                    }
                    z9 = false;
                    f07 f07Var222 = a.g;
                    a67 a67Var322 = f07Var222.a;
                    boolean z2022 = z9;
                    long j1722 = f07Var222.b;
                    b3 = b2;
                    this.Y = x(a67Var322, j1722, f07Var222.d, j1722, !z2022, 0);
                    P();
                    B0();
                    while (i5 < rj9VarArr.length) {
                    }
                    if (this.Y.e == b3) {
                    }
                    lcc lccVar722 = g07Var.i.o;
                    while (i6 < rj9VarArr.length) {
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
            rj9[] rj9VarArr32 = this.a;
            g07 g07Var62 = this.H;
            d = g07Var62.d();
            if (d != null) {
            }
            g07 g07Var72 = this.H;
            d2 = g07Var72.d();
            if (d2 != null) {
                while (i7 < this.a.length) {
                }
            }
            b2 = 3;
            rj9VarArr = this.a;
            g07Var = this.H;
            z8 = false;
            loop9: while (s0()) {
            }
            i = 5;
            this.t0.getClass();
        }
        e07 e07Var17 = this.H.i;
        long j18 = j;
        if (e07Var17 == null) {
            U(j18);
            return;
        }
        Trace.beginSection("doSomeWork");
        B0();
        if (e07Var17.e) {
            this.F.getClass();
            this.o0 = pmc.T(SystemClock.elapsedRealtime());
            e07Var17.a.n(this.Y.s - this.x);
            int i18 = 0;
            boolean z22 = false;
            z = true;
            z2 = true;
            while (true) {
                rj9[] rj9VarArr6 = this.a;
                if (i18 >= rj9VarArr6.length) {
                    break;
                }
                rj9 rj9Var10 = rj9VarArr6[i18];
                if (rj9Var10.c() == 0) {
                    G(i18, false);
                } else {
                    long j19 = this.n0;
                    long j20 = this.o0;
                    ei0 ei0Var10 = rj9Var10.c;
                    ei0 ei0Var11 = rj9Var10.a;
                    if (rj9.k(ei0Var11)) {
                        ei0Var11.B(j19, j20);
                    }
                    if (ei0Var10 != null && ei0Var10.n != 0) {
                        ei0Var10.B(j19, j20);
                    }
                    boolean z23 = z2 && rj9Var10.f();
                    boolean z24 = (this.V && rj9Var10.j() && ((b = rj9Var10.a.b) == 2 || b == 4) && !rj9Var10.f()) ? true : z22;
                    ei0 d7 = rj9Var10.d(e07Var17);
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
            e07Var17.a.k();
            z = true;
            z2 = true;
        }
        long j21 = e07Var17.g.e;
        if (z2 && e07Var17.e) {
            j2 = -9223372036854775807L;
            if (j21 == -9223372036854775807L || j21 <= this.Y.s) {
                z3 = true;
                if (z3 && this.c0) {
                    this.c0 = false;
                    int i19 = this.Y.n;
                    this.Z.a(0);
                    A0(this.Q.c(this.Y.e, false), i19, i, false);
                }
                if (z3 || !e07Var17.g.i) {
                    io8Var = this.Y;
                    if (io8Var.e != 2) {
                        g07 g07Var8 = this.H;
                        if (this.l0 == 0) {
                            z6 = B();
                            j3 = j2;
                        } else {
                            if (z) {
                                if (io8Var.g) {
                                    e07 e07Var18 = g07Var8.i;
                                    long j22 = t0(io8Var.a, e07Var18.g.a) ? this.J.h : j2;
                                    e07 e07Var19 = g07Var8.l;
                                    boolean z26 = e07Var19.g() && e07Var19.g.i;
                                    boolean z27 = e07Var19.g.a.c() && !e07Var19.e;
                                    if (!z26 && !z27) {
                                        long o = o(e07Var19.d());
                                        af3 af3Var2 = this.f;
                                        dp8 dp8Var2 = this.L;
                                        j2c j2cVar2 = this.Y.a;
                                        a67 a67Var4 = e07Var18.g.a;
                                        float f = this.y.e().a;
                                        j3 = j2;
                                        boolean z28 = this.Y.l;
                                        boolean z29 = this.d0;
                                        af3Var2.getClass();
                                        long j23 = j22;
                                        gz6 gz6Var = j2cVar2.m(j2cVar2.g(a67Var4.a, af3Var2.b).c, af3Var2.a, 0L).b.b;
                                        if (gz6Var != null) {
                                            String scheme = gz6Var.a.getScheme();
                                            if (TextUtils.isEmpty(scheme) || af3.q.contains(scheme)) {
                                                z5 = true;
                                                long H = pmc.H(o, f);
                                                j4 = !z29 ? z5 ? af3Var2.k : af3Var2.j : z5 ? af3Var2.i : af3Var2.h;
                                                if (j23 != j3) {
                                                    j4 = Math.min(j23 / 2, j4);
                                                }
                                                if (j4 > 0 && H < j4) {
                                                    if (!(!z5 ? af3Var2.l : false)) {
                                                        int b8 = af3Var2.b(dp8Var2);
                                                        ze3 ze3Var = (ze3) af3Var2.o.get(dp8Var2);
                                                        ze3Var.getClass();
                                                    }
                                                }
                                                z6 = true;
                                            }
                                        }
                                        z5 = false;
                                        long H2 = pmc.H(o, f);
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
                                        rj9[] rj9VarArr7 = this.a;
                                        if (i20 >= rj9VarArr7.length) {
                                            break;
                                        }
                                        if (rj9VarArr7[i20].i(e07Var17)) {
                                            F(i20);
                                        }
                                        i20++;
                                    }
                                    io8 io8Var5 = this.Y;
                                    if (!io8Var5.g && io8Var5.r < 500000 && y(this.H.l) && s0()) {
                                        long j24 = this.s0;
                                        arb arbVar = this.F;
                                        if (j24 == -9223372036854775807L) {
                                            arbVar.getClass();
                                            this.s0 = SystemClock.elapsedRealtime();
                                        } else {
                                            arbVar.getClass();
                                            if (SystemClock.elapsedRealtime() - this.s0 >= 4000) {
                                                throw new dob(0, 4000);
                                            }
                                        }
                                        boolean z30 = (s0() || this.Y.e != 3) ? false : z4;
                                        z7 = (!this.k0 && this.j0 && z30) ? z4 : false;
                                        io8Var2 = this.Y;
                                        if (io8Var2.p != z7) {
                                            io8Var2 = io8Var2.i(z7);
                                            this.Y = io8Var2;
                                        }
                                        this.j0 = false;
                                        if (!z7 && (i2 = io8Var2.e) != 4 && (z30 || i2 == 2 || (i2 == 3 && this.l0 != 0))) {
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
                                io8Var2 = this.Y;
                                if (io8Var2.p != z7) {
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
                            for (e07 e07Var20 = this.H.i; e07Var20 != null; e07Var20 = e07Var20.m) {
                                for (da4 da4Var : (da4[]) e07Var20.o.d) {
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
                    io8Var2 = this.Y;
                    if (io8Var2.p != z7) {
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
                io8Var2 = this.Y;
                if (io8Var2.p != z7) {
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
        io8Var = this.Y;
        if (io8Var.e != 2) {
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
        io8Var2 = this.Y;
        if (io8Var2.p != z7) {
        }
        this.j0 = false;
        if (!z7) {
        }
        Trace.endSection();
    }

    public final void i0(f94 f94Var) {
        this.t0 = f94Var;
        j2c j2cVar = this.Y.a;
        g07 g07Var = this.H;
        g07Var.getClass();
        f94Var.getClass();
        if (g07Var.q.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < g07Var.q.size(); i++) {
            ((e07) g07Var.q.get(i)).i();
        }
        g07Var.q = arrayList;
        g07Var.m = null;
        g07Var.p();
    }

    public final void j(e07 e07Var, int i, boolean z, long j) {
        rj9 rj9Var = this.a[i];
        boolean j2 = rj9Var.j();
        ei0 ei0Var = rj9Var.a;
        if (j2) {
            return;
        }
        boolean z2 = e07Var == this.H.i;
        lcc lccVar = e07Var.o;
        qj9 qj9Var = ((qj9[]) lccVar.c)[i];
        da4 da4Var = ((da4[]) lccVar.d)[i];
        boolean z3 = s0() && this.Y.e == 3;
        boolean z4 = !z && z3;
        this.l0++;
        y1a y1aVar = e07Var.c[i];
        long j3 = e07Var.p;
        a67 a67Var = e07Var.g.a;
        ei0 ei0Var2 = rj9Var.c;
        int length = da4Var != null ? da4Var.length() : 0;
        is4[] is4VarArr = new is4[length];
        for (int i2 = 0; i2 < length; i2++) {
            da4Var.getClass();
            is4VarArr[i2] = da4Var.i(i2);
        }
        byte b = rj9Var.d;
        bf3 bf3Var = this.y;
        if (b == 0 || b == 2 || b == 5) {
            rj9Var.e = true;
            m7f.p(ei0Var.n == 0);
            ei0Var.d = qj9Var;
            ei0Var.H = a67Var;
            ei0Var.n = (byte) 1;
            ei0Var.r(z4, z2);
            ei0Var.C(is4VarArr, y1aVar, j, j3, a67Var);
            ei0Var.D(j, z4, true);
            bf3Var.i(ei0Var);
        } else {
            rj9Var.f = true;
            ei0Var2.getClass();
            m7f.p(ei0Var2.n == 0);
            ei0Var2.d = qj9Var;
            ei0Var2.H = a67Var;
            ei0Var2.n = (byte) 1;
            ei0Var2.r(z4, z2);
            ei0Var2.C(is4VarArr, y1aVar, j, j3, a67Var);
            ei0Var2.D(j, z4, true);
            bf3Var.i(ei0Var2);
        }
        v94 v94Var = new v94(this);
        ei0 d = rj9Var.d(e07Var);
        d.getClass();
        d.d(11, v94Var);
        if (z3 && z2) {
            rj9Var.p();
        }
    }

    public final void j0(int i) {
        this.g0 = i;
        j2c j2cVar = this.Y.a;
        g07 g07Var = this.H;
        g07Var.g = i;
        int w = g07Var.w(j2cVar);
        if ((w & 1) != 0) {
            V(true);
        } else if ((w & 2) != 0) {
            g();
        }
        t(false);
    }

    public final void k(long j, boolean[] zArr) {
        rj9[] rj9VarArr;
        ba4 ba4Var;
        long j2;
        m7f.p(!z());
        e07 d = this.H.d();
        lcc lccVar = d.o;
        int i = 0;
        while (true) {
            rj9VarArr = this.a;
            if (i >= rj9VarArr.length) {
                break;
            }
            if (!lccVar.q(i)) {
                rj9VarArr[i].n();
            }
            i++;
        }
        int i2 = 0;
        while (i2 < rj9VarArr.length) {
            if (!lccVar.q(i2) || rj9VarArr[i2].i(d)) {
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
            crb crbVar = this.h;
            if (aa4Var != null && this.V && !crbVar.a.hasMessages(37)) {
                this.X++;
            }
            int i = this.X;
            if (i > 0) {
                this.O.e(new f33((Object) this, i, (byte) 8));
            }
            this.X = 0;
            this.V = false;
            crbVar.g(37);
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

    public final long l(j2c j2cVar, Object obj, long j) {
        g2c g2cVar = this.w;
        int i = j2cVar.g(obj, g2cVar).c;
        i2c i2cVar = this.s;
        j2cVar.n(i, i2cVar);
        if (i2cVar.e != -9223372036854775807L && i2cVar.a() && i2cVar.h) {
            return pmc.T(pmc.E(i2cVar.f) - i2cVar.e) - (j + g2cVar.e);
        }
        return -9223372036854775807L;
    }

    public final void l0(d4a d4aVar) {
        this.T = d4aVar;
        e();
    }

    public final Pair m(j2c j2cVar) {
        long j = 0;
        if (j2cVar.p()) {
            return Pair.create(io8.u, 0L);
        }
        int a = j2cVar.a(this.h0);
        Pair i = j2cVar.i(this.s, this.w, a, -9223372036854775807L);
        a67 u = this.H.u(this.Y, j2cVar, i.first, 0L, true, false);
        long longValue = ((Long) i.second).longValue();
        if (u.c()) {
            Object obj = u.a;
            g2c g2cVar = this.w;
            j2cVar.g(obj, g2cVar);
            if (u.c == g2cVar.e(u.b)) {
                ha haVar = ha.c;
            }
        } else {
            j = longValue;
        }
        return Pair.create(u, Long.valueOf(j));
    }

    public final void m0(boolean z) {
        this.h0 = z;
        j2c j2cVar = this.Y.a;
        g07 g07Var = this.H;
        g07Var.h = z;
        int w = g07Var.w(j2cVar);
        if ((w & 1) != 0) {
            V(true);
        } else if ((w & 2) != 0) {
            g();
        }
        t(false);
    }

    public final long n(e07 e07Var, int i) {
        if (e07Var == null) {
            return 0L;
        }
        if (e07Var.e) {
            rj9[] rj9VarArr = this.a;
            if (rj9VarArr[i].i(e07Var)) {
                ei0 d = rj9VarArr[i].d(e07Var);
                Objects.requireNonNull(d);
                return d.y;
            }
        }
        return e07Var.p;
    }

    public final void n0(aua auaVar) {
        this.Z.a(1);
        n67 n67Var = this.I;
        int size = n67Var.c.size();
        if (auaVar.c() != size) {
            auaVar = auaVar.a().b(0, size);
        }
        n67Var.k = auaVar;
        u(n67Var.b(), false);
    }

    public final long o(long j) {
        e07 e07Var = this.H.l;
        if (e07Var == null) {
            return 0L;
        }
        return Math.max(0L, j - (this.n0 - e07Var.p));
    }

    public final void o0(int i) {
        io8 io8Var = this.Y;
        if (io8Var.e != i) {
            if (i != 2) {
                this.s0 = -9223372036854775807L;
            }
            if (i != 3 && io8Var.p) {
                io8Var = io8Var.i(false);
                this.Y = io8Var;
            }
            this.Y = io8Var.h(i);
        }
    }

    public final void p(int i) {
        io8 io8Var = this.Y;
        A0(i, io8Var.n, io8Var.m, io8Var.l);
    }

    public final void p0(dpc dpcVar) {
        for (rj9 rj9Var : this.a) {
            ei0 ei0Var = rj9Var.a;
            byte b = ei0Var.b;
            if (b == 2 || b == 4) {
                ei0Var.d(7, dpcVar);
                ei0 ei0Var2 = rj9Var.c;
                if (ei0Var2 != null) {
                    ei0Var2.d(7, dpcVar);
                }
            }
        }
    }

    public final void q() {
        r0(this.w0);
    }

    public final void q0(Object obj, eu2 eu2Var) {
        for (rj9 rj9Var : this.a) {
            ei0 ei0Var = rj9Var.a;
            if (ei0Var.b == 2) {
                byte b = rj9Var.d;
                if (b == 5 || b == 3 || b == 1) {
                    ei0 ei0Var2 = rj9Var.c;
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

    public final void r(d07 d07Var) {
        g07 g07Var = this.H;
        e07 e07Var = g07Var.l;
        if (e07Var != null && e07Var.a == d07Var) {
            g07Var.r(this.n0);
            C();
            return;
        }
        e07 e07Var2 = g07Var.m;
        if (e07Var2 == null || e07Var2.a != d07Var) {
            return;
        }
        D();
    }

    public final void r0(float f) {
        this.w0 = f;
        float f2 = f * this.Q.g;
        for (rj9 rj9Var : this.a) {
            ei0 ei0Var = rj9Var.a;
            if (ei0Var.b == 1) {
                ei0Var.d(2, Float.valueOf(f2));
                ei0 ei0Var2 = rj9Var.c;
                if (ei0Var2 != null) {
                    ei0Var2.d(2, Float.valueOf(f2));
                }
            }
        }
    }

    public final void s(IOException iOException, int i) {
        d94 d94Var = new d94(0, iOException, i);
        e07 e07Var = this.H.i;
        if (e07Var != null) {
            d94Var = d94Var.a(e07Var.g.a);
        }
        lqd.d("ExoPlayerImplInternal", "Playback error", d94Var);
        v0(false, false);
        this.Y = this.Y.f(d94Var);
    }

    public final boolean s0() {
        io8 io8Var = this.Y;
        return io8Var.l && io8Var.n == 0;
    }

    public final void t(boolean z) {
        e07 e07Var = this.H.l;
        a67 a67Var = e07Var == null ? this.Y.b : e07Var.g.a;
        boolean equals = this.Y.k.equals(a67Var);
        if (!equals) {
            this.Y = this.Y.c(a67Var);
        }
        io8 io8Var = this.Y;
        io8Var.q = e07Var == null ? io8Var.s : e07Var.d();
        io8 io8Var2 = this.Y;
        io8Var2.r = o(io8Var2.q);
        if ((!equals || z) && e07Var != null && e07Var.e) {
            y0(e07Var.g.a, e07Var.o);
        }
    }

    public final boolean t0(j2c j2cVar, a67 a67Var) {
        if (a67Var.c() || j2cVar.p()) {
            return false;
        }
        int i = j2cVar.g(a67Var.a, this.w).c;
        i2c i2cVar = this.s;
        j2cVar.n(i, i2cVar);
        return i2cVar.a() && i2cVar.h && i2cVar.e != -9223372036854775807L;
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
    public final void u(j2c j2cVar, boolean z) {
        g07 g07Var;
        boolean z2;
        a67 a67Var;
        long j;
        j2c j2cVar2;
        i2c i2cVar;
        long j2;
        int i;
        long j3;
        int i2;
        boolean z3;
        boolean z4;
        boolean z5;
        int i3;
        boolean z6;
        io8 io8Var;
        g2c g2cVar;
        boolean z7;
        g07 g07Var2;
        long j4;
        j2c j2cVar3;
        long j5;
        long j6;
        int i4;
        j2c j2cVar4;
        z94 z94Var;
        int i5;
        long longValue;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        j2c j2cVar5;
        a67 a67Var2;
        rj9[] rj9VarArr;
        g07 g07Var3;
        boolean z12;
        long j7;
        long j8;
        io8 io8Var2 = this.Y;
        aa4 aa4Var = this.m0;
        g07 g07Var4 = this.H;
        int i6 = this.g0;
        boolean z13 = this.h0;
        i2c i2cVar2 = this.s;
        g2c g2cVar2 = this.w;
        boolean z14 = this.R;
        if (j2cVar.p()) {
            a67 a67Var3 = io8.u;
            boolean z15 = (a67Var3.equals(io8Var2.b) && io8Var2.s == 0) ? false : true;
            j2cVar3 = j2cVar;
            z94Var = new z94(a67Var3, 0L, -9223372036854775807L, false, true, false, z15, z15 && z && !io8Var2.a.p() && !io8Var2.a.g(io8Var2.b.a, g2cVar2).f, 4);
        } else {
            a67 a67Var4 = io8Var2.b;
            Object obj = a67Var4.a;
            j2c j2cVar6 = io8Var2.a;
            if (j2cVar6.p() || j2cVar6.g(a67Var4.a, g2cVar2).f) {
                g07Var = g07Var4;
                z2 = true;
            } else {
                g07Var = g07Var4;
                z2 = false;
            }
            long j9 = (io8Var2.b.c() || z2) ? io8Var2.c : io8Var2.s;
            if (aa4Var != null) {
                a67Var = a67Var4;
                j = 1;
                j2cVar2 = j2cVar;
                Pair S = S(j2cVar2, aa4Var, true, i6, z13, i2cVar2, g2cVar2);
                if (S == null) {
                    i = j2cVar2.a(z13);
                    longValue = j9;
                    z11 = true;
                    z10 = false;
                    z9 = false;
                } else {
                    long j10 = aa4Var.c;
                    Object obj2 = S.first;
                    if (j10 == -9223372036854775807L) {
                        i = j2cVar2.g(obj2, g2cVar2).c;
                        longValue = j9;
                        z8 = false;
                    } else {
                        longValue = ((Long) S.second).longValue();
                        obj = obj2;
                        i = -1;
                        z8 = true;
                    }
                    z9 = io8Var2.e == 4;
                    z10 = z8;
                    z11 = false;
                }
                z4 = z11;
                z5 = z10;
                z3 = z9;
                i2 = -1;
                long j11 = longValue;
                i2cVar = i2cVar2;
                j2 = j11;
            } else {
                a67Var = a67Var4;
                j = 1;
                j2cVar2 = j2cVar;
                if (io8Var2.a.p()) {
                    i = j2cVar2.a(z13);
                    i2cVar = i2cVar2;
                } else if (j2cVar2.b(obj) == -1) {
                    int T = T(i2cVar2, g2cVar2, i6, z13, obj, io8Var2.a, j2cVar2);
                    i2cVar = i2cVar2;
                    j2cVar2 = j2cVar2;
                    g2cVar2 = g2cVar2;
                    if (T == -1) {
                        i3 = j2cVar2.a(z13);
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
                    i2cVar = i2cVar2;
                    if (j9 == -9223372036854775807L) {
                        int i7 = j2cVar2.g(obj, g2cVar2).c;
                        obj = obj;
                        i = i7;
                    } else if (z2) {
                        io8Var2.a.g(a67Var.a, g2cVar2);
                        if (io8Var2.a.m(g2cVar2.c, i2cVar, 0L).m == io8Var2.a.b(a67Var.a)) {
                            Pair i8 = j2cVar2.i(i2cVar, g2cVar2, j2cVar2.g(obj, g2cVar2).c, j9 + g2cVar2.e);
                            obj = i8.first;
                            j3 = ((Long) i8.second).longValue();
                        } else if (j2cVar2.g(obj, g2cVar2).d != -9223372036854775807L) {
                            j3 = pmc.j(j9, 0L, g2cVar2.d - 1);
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
                Pair i9 = j2cVar2.i(i2cVar, g2cVar2, i, -9223372036854775807L);
                obj = i9.first;
                j2 = ((Long) i9.second).longValue();
                io8Var = io8Var2;
                g2cVar = g2cVar2;
                z7 = z14;
                g07Var2 = g07Var;
                j4 = -9223372036854775807L;
            } else {
                io8Var = io8Var2;
                g2cVar = g2cVar2;
                z7 = z14;
                g07Var2 = g07Var;
                j4 = j2;
            }
            Object obj3 = obj;
            a67 u = g07Var2.u(io8Var, j2cVar, obj3, j2, z7, z2);
            io8 io8Var3 = io8Var;
            j2cVar3 = j2cVar;
            int i10 = u.e;
            boolean z16 = i10 == i2 || ((i5 = a67Var.e) != i2 && i10 >= i5);
            boolean equals = a67Var.a.equals(obj3);
            boolean z17 = equals && !a67Var.c() && !u.c() && z16;
            if (!z2 && j9 == j4) {
                Object obj4 = a67Var.a;
                int i11 = a67Var.b;
                if (obj4.equals(u.a)) {
                    j2cVar3.g(u.a, g2cVar);
                    if (a67Var.c()) {
                        g2cVar.g(i11);
                    }
                    if (u.c()) {
                        g2cVar.g(u.b);
                    }
                }
            }
            if (z17) {
                u = a67Var;
            }
            if (!u.c()) {
                if (equals && a67Var.c()) {
                    j2cVar3.g(obj3, g2cVar).getClass();
                    fa a = ha.c.a(a67Var.b);
                    a.getClass();
                    long j12 = io8Var3.c;
                    if (j12 == -9223372036854775807L || 0 > j12) {
                        int i12 = a.a;
                        int i13 = a67Var.c;
                        if (i12 > i13 && a.d[i13] == 2) {
                            long j13 = j2cVar3.g(obj3, g2cVar).d;
                            j5 = j13 != -9223372036854775807L ? Math.min(j13 - j, j2) : j2;
                            j6 = j5;
                        }
                    }
                }
                j5 = j2;
                j6 = j4;
            } else if (u.equals(a67Var)) {
                j6 = j4;
                j5 = io8Var3.s;
            } else {
                j2cVar3.g(u.a, g2cVar);
                if (u.c == g2cVar.e(u.b)) {
                    ha haVar = ha.c;
                }
                j6 = j4;
                j5 = 0;
            }
            boolean z18 = (u.equals(io8Var3.b) && j5 == io8Var3.s) ? false : true;
            int i14 = j2cVar3.b(io8Var3.b.a) == -1 ? 4 : 3;
            Object obj5 = u.a;
            Object obj6 = io8Var3.b.a;
            boolean equals2 = obj5.equals(obj6);
            j2c j2cVar7 = obj6;
            if (equals2) {
                j2cVar7 = obj6;
                if (u.b != -1) {
                    j2cVar3.g(u.a, g2cVar).getClass();
                    fa a2 = ha.c.a(u.b);
                    int i15 = u.c;
                    int[] iArr = a2.d;
                    if (i15 < iArr.length) {
                        int i16 = iArr[i15];
                        j2cVar7 = i15;
                    }
                    i4 = 0;
                    j2cVar4 = i15;
                    z94Var = new z94(u, j5, j6, z3, z4, z5, z18, (z18 || !z || io8Var3.a.p() || io8Var3.a.g(io8Var3.b.a, g2cVar).f) ? false : true, i4);
                }
            }
            i4 = i14;
            j2cVar4 = j2cVar7;
            z94Var = new z94(u, j5, j6, z3, z4, z5, z18, (z18 || !z || io8Var3.a.p() || io8Var3.a.g(io8Var3.b.a, g2cVar).f) ? false : true, i4);
        }
        a67 a67Var5 = z94Var.a;
        long j14 = z94Var.b;
        try {
            if (z94Var.e) {
                if (this.Y.e != 1) {
                    o0(4);
                }
                O(false, false, false, true);
            }
            rj9[] rj9VarArr2 = this.a;
            int length = rj9VarArr2.length;
            int i17 = 0;
            j2c j2cVar8 = j2cVar4;
            while (i17 < length) {
                rj9 rj9Var = rj9VarArr2[i17];
                ei0 ei0Var = rj9Var.a;
                boolean equals3 = ei0Var.G.equals(j2cVar3);
                if (equals3 == 0) {
                    ei0Var.G = j2cVar3;
                    ei0Var.J();
                    ei0Var.z();
                }
                ei0 ei0Var2 = rj9Var.c;
                if (ei0Var2 != null && !ei0Var2.G.equals(j2cVar3)) {
                    ei0Var2.G = j2cVar3;
                    ei0Var2.J();
                    ei0Var2.z();
                }
                i17++;
                j2cVar8 = equals3;
            }
            try {
                if (z94Var.g) {
                    j2c j2cVar9 = j2cVar3;
                    if (!j2cVar9.p()) {
                        try {
                            for (e07 e07Var = this.H.i; e07Var != null; e07Var = e07Var.m) {
                                if (e07Var.g.a.equals(a67Var5)) {
                                    e07Var.g = this.H.l(j2cVar9, e07Var.g);
                                }
                            }
                            a67Var2 = a67Var5;
                            try {
                                j14 = X(a67Var2, j14, z(), z94Var.d);
                                io8 io8Var4 = this.Y;
                                a67 a67Var6 = a67Var2;
                                C0(j2cVar, a67Var6, io8Var4.a, io8Var4.b, !z94Var.f ? j14 : -9223372036854775807L, false);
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
                                    this.Y = x(a67Var6, j8, j15, j7, z12, z94Var.i);
                                }
                                P();
                                R(j2cVar, this.Y.a);
                                this.Y = this.Y.j(j2cVar);
                                if (!j2cVar.p()) {
                                    this.m0 = null;
                                }
                                t(false);
                                this.h.h(2);
                            } catch (Throwable th) {
                                th = th;
                                j14 = j14;
                                j2cVar5 = j2cVar9;
                                io8 io8Var5 = this.Y;
                                j2c j2cVar10 = io8Var5.a;
                                a67 a67Var7 = io8Var5.b;
                                a67 a67Var8 = a67Var2;
                                C0(j2cVar5, a67Var8, j2cVar10, a67Var7, !z94Var.f ? j14 : -9223372036854775807L, false);
                                if (!z94Var.g) {
                                }
                                long j16 = z94Var.c;
                                boolean z19 = z94Var.h;
                                this.Y = x(a67Var8, j14, j16, !z19 ? j14 : this.Y.d, z19, z94Var.i);
                                P();
                                R(j2cVar5, this.Y.a);
                                this.Y = this.Y.j(j2cVar5);
                                if (!j2cVar5.p()) {
                                }
                                t(false);
                                this.h.h(2);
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
                            rj9VarArr = this.a;
                            if (i18 >= rj9VarArr.length) {
                                break;
                            }
                            jArr[i18] = n(this.H.j[i18], i18);
                            i18++;
                        }
                        long[] jArr2 = new long[rj9VarArr.length];
                        int i19 = 0;
                        while (true) {
                            int length2 = this.a.length;
                            g07Var3 = this.H;
                            if (i19 >= length2) {
                                break;
                            }
                            jArr2[i19] = n(g07Var3.k[i19], i19);
                            i19++;
                        }
                        int x = g07Var3.x(j2cVar3, this.n0, jArr, jArr2);
                        if ((x & 1) != 0) {
                            V(false);
                        } else if ((x & 2) != 0) {
                            g();
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        j2cVar8 = j2cVar3;
                        j2cVar5 = j2cVar8;
                        a67Var2 = a67Var5;
                        io8 io8Var52 = this.Y;
                        j2c j2cVar102 = io8Var52.a;
                        a67 a67Var72 = io8Var52.b;
                        a67 a67Var82 = a67Var2;
                        C0(j2cVar5, a67Var82, j2cVar102, a67Var72, !z94Var.f ? j14 : -9223372036854775807L, false);
                        if (!z94Var.g || z94Var.c != this.Y.c) {
                            long j162 = z94Var.c;
                            boolean z192 = z94Var.h;
                            this.Y = x(a67Var82, j14, j162, !z192 ? j14 : this.Y.d, z192, z94Var.i);
                        }
                        P();
                        R(j2cVar5, this.Y.a);
                        this.Y = this.Y.j(j2cVar5);
                        if (!j2cVar5.p()) {
                            this.m0 = null;
                        }
                        t(false);
                        this.h.h(2);
                        throw th;
                    }
                }
                a67Var2 = a67Var5;
                io8 io8Var42 = this.Y;
                a67 a67Var62 = a67Var2;
                C0(j2cVar, a67Var62, io8Var42.a, io8Var42.b, !z94Var.f ? j14 : -9223372036854775807L, false);
                if (!z94Var.g) {
                }
                long j152 = z94Var.c;
                z12 = z94Var.h;
                if (z12) {
                }
                this.Y = x(a67Var62, j8, j152, j7, z12, z94Var.i);
                P();
                R(j2cVar, this.Y.a);
                this.Y = this.Y.j(j2cVar);
                if (!j2cVar.p()) {
                }
                t(false);
                this.h.h(2);
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Throwable th5) {
            th = th5;
            j2cVar5 = j2cVar3;
        }
    }

    public final void u0() {
        e07 e07Var = this.H.i;
        if (e07Var == null) {
            return;
        }
        lcc lccVar = e07Var.o;
        int i = 0;
        while (true) {
            rj9[] rj9VarArr = this.a;
            if (i >= rj9VarArr.length) {
                return;
            }
            if (lccVar.q(i)) {
                rj9VarArr[i].p();
            }
            i++;
        }
    }

    public final void v(d07 d07Var) {
        e07 e07Var;
        ba4 ba4Var;
        g07 g07Var = this.H;
        e07 e07Var2 = g07Var.l;
        bf3 bf3Var = this.y;
        if (e07Var2 == null || e07Var2.a != d07Var) {
            int i = 0;
            while (true) {
                if (i >= g07Var.q.size()) {
                    e07Var = null;
                    break;
                }
                e07Var = (e07) g07Var.q.get(i);
                if (e07Var.a == d07Var) {
                    break;
                } else {
                    i++;
                }
            }
            if (e07Var != null) {
                m7f.p(!e07Var.e);
                float f = bf3Var.e().a;
                io8 io8Var = this.Y;
                e07Var.f(f, io8Var.a, io8Var.l);
                e07 e07Var3 = g07Var.m;
                if (e07Var3 == null || e07Var3.a != d07Var) {
                    return;
                }
                D();
                return;
            }
            return;
        }
        e07Var2.getClass();
        if (!e07Var2.e) {
            float f2 = bf3Var.e().a;
            io8 io8Var2 = this.Y;
            e07Var2.f(f2, io8Var2.a, io8Var2.l);
        }
        y0(e07Var2.g.a, e07Var2.o);
        if (e07Var2 == g07Var.i) {
            Q(e07Var2.g.b, true);
            m7f.p(!z());
            k(g07Var.d().e(), new boolean[this.a.length]);
            a0(e07Var2);
            io8 io8Var3 = this.Y;
            a67 a67Var = io8Var3.b;
            long j = e07Var2.g.b;
            ba4Var = this;
            ba4Var.Y = x(a67Var, j, io8Var3.c, j, false, 5);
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
        dp8 dp8Var = this.L;
        ze3 ze3Var = (ze3) concurrentHashMap.get(dp8Var);
        if (ze3Var != null) {
            int i = ze3Var.a - 1;
            ze3Var.a = i;
            if (i == 0) {
                concurrentHashMap.remove(dp8Var);
                af3Var.d();
            }
        }
        this.Q.c(1, this.Y.l);
        o0(1);
    }

    public final void w(jo8 jo8Var, float f, boolean z, boolean z2) {
        int i;
        if (z) {
            if (z2) {
                this.Z.a(1);
            }
            this.Y = this.Y.g(jo8Var);
        }
        float f2 = jo8Var.a;
        e07 e07Var = this.H.i;
        while (true) {
            i = 0;
            if (e07Var == null) {
                break;
            }
            da4[] da4VarArr = (da4[]) e07Var.o.d;
            int length = da4VarArr.length;
            while (i < length) {
                da4 da4Var = da4VarArr[i];
                if (da4Var != null) {
                    da4Var.q(f2);
                }
                i++;
            }
            e07Var = e07Var.m;
        }
        rj9[] rj9VarArr = this.a;
        int length2 = rj9VarArr.length;
        while (i < length2) {
            rj9 rj9Var = rj9VarArr[i];
            float f3 = jo8Var.a;
            rj9Var.a.E(f, f3);
            ei0 ei0Var = rj9Var.c;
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
        for (rj9 rj9Var : this.a) {
            ei0 ei0Var = rj9Var.c;
            ei0 ei0Var2 = rj9Var.a;
            if (rj9.k(ei0Var2)) {
                rj9.b(ei0Var2);
            }
            if (ei0Var != null && ei0Var.n != 0) {
                rj9.b(ei0Var);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final io8 x(a67 a67Var, long j, long j2, long j3, boolean z, int i) {
        ji9 ji9Var;
        e07 e07Var;
        boolean z2;
        this.q0 = (!this.q0 && j == this.Y.s && a67Var.equals(this.Y.b)) ? false : true;
        P();
        io8 io8Var = this.Y;
        ccc cccVar = io8Var.h;
        lcc lccVar = io8Var.i;
        List list = io8Var.j;
        if (this.I.l) {
            e07 e07Var2 = this.H.i;
            if (e07Var2 == null) {
                cccVar = ccc.d;
                lccVar = this.e;
            } else {
                cccVar = e07Var2.n;
                lccVar = e07Var2.o;
            }
            da4[] da4VarArr = (da4[]) lccVar.d;
            wu5 wu5Var = new wu5(4);
            boolean z3 = false;
            for (da4 da4Var : da4VarArr) {
                if (da4Var != null) {
                    lm7 lm7Var = da4Var.i(0).m;
                    if (lm7Var == null) {
                        wu5Var.c(new lm7(new jm7[0]));
                    } else {
                        wu5Var.c(lm7Var);
                        z3 = true;
                    }
                }
            }
            if (z3) {
                ji9Var = wu5Var.f();
            } else {
                xu5 xu5Var = zu5.b;
                ji9Var = ji9.e;
            }
            list = ji9Var;
            if (e07Var2 != null) {
                f07 f07Var = e07Var2.g;
                if (f07Var.d != j2) {
                    e07Var2.g = f07Var.a(j2);
                }
            }
            rj9[] rj9VarArr = this.a;
            if (!z() && (e07Var = this.H.i) != null) {
                lcc lccVar2 = e07Var.o;
                int i2 = 0;
                boolean z4 = false;
                while (true) {
                    if (i2 >= rj9VarArr.length) {
                        z2 = true;
                        break;
                    }
                    if (lccVar2.q(i2)) {
                        if (rj9VarArr[i2].a.b != 1) {
                            z2 = false;
                            break;
                        }
                        if (((qj9[]) lccVar2.c)[i2].a != 0) {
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
        } else if (!a67Var.equals(io8Var.b)) {
            cccVar = ccc.d;
            lccVar = this.e;
            xu5 xu5Var2 = zu5.b;
            list = ji9.e;
        }
        lcc lccVar3 = lccVar;
        List list2 = list;
        ccc cccVar2 = cccVar;
        if (z) {
            y94 y94Var = this.Z;
            if (!y94Var.d || y94Var.e == 5) {
                y94Var.a = true;
                y94Var.d = true;
                y94Var.e = i;
            } else {
                m7f.f(i == 5);
            }
        }
        io8 io8Var2 = this.Y;
        return io8Var2.d(a67Var, j, j2, j3, o(io8Var2.q), cccVar2, lccVar3, list2);
    }

    public final void x0() {
        e07 e07Var = this.H.l;
        boolean z = this.f0 || (e07Var != null && e07Var.a.d());
        io8 io8Var = this.Y;
        if (z != io8Var.g) {
            this.Y = io8Var.b(z);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c0 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y0(a67 a67Var, lcc lccVar) {
        boolean z;
        int length;
        int i;
        e07 e07Var = this.H.l;
        e07Var.getClass();
        o(e07Var.d());
        if (t0(this.Y.a, e07Var.g.a)) {
            long j = this.J.h;
        }
        j2c j2cVar = this.Y.a;
        float f = this.y.e().a;
        boolean z2 = this.Y.l;
        da4[] da4VarArr = (da4[]) lccVar.d;
        af3 af3Var = this.f;
        af3Var.getClass();
        dv5 dv5Var = af3Var.n;
        dp8 dp8Var = this.L;
        Integer num = (Integer) dv5Var.get(dp8Var.a);
        int intValue = (num == null || num.intValue() == -1) ? -1 : num.intValue();
        ze3 ze3Var = (ze3) af3Var.o.get(dp8Var);
        ze3Var.getClass();
        if (intValue == -1) {
            gz6 gz6Var = j2cVar.m(j2cVar.g(a67Var.a, af3Var.b).c, af3Var.a, 0L).b.b;
            if (gz6Var != null) {
                String scheme = gz6Var.a.getScheme();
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
                                        jd8.h();
                                        break;
                                }
                                return;
                            }
                            i++;
                        } else {
                            intValue = pmc.i(i2, 13107200, 210239488);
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
            g07 g07Var = this.H;
            if (g07Var.i != g07Var.j[i]) {
                return true;
            }
        }
        return false;
    }

    public final void z0(List list, int i, int i2) {
        this.Z.a(1);
        n67 n67Var = this.I;
        n67Var.getClass();
        ArrayList arrayList = n67Var.c;
        m7f.f(i >= 0 && i <= i2 && i2 <= arrayList.size());
        m7f.f(list.size() == i2 - i);
        for (int i3 = i; i3 < i2; i3++) {
            ((m67) arrayList.get(i3)).a.t((lz6) list.get(i3 - i));
        }
        u(n67Var.b(), false);
    }
}
