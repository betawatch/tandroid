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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class aa4 implements Handler.Callback, b07, bpc {
    public static final long x0 = nmc.i0(10000);
    public final ArrayList E;
    public final wqb F;
    public final h94 G;
    public final f07 H;
    public final m67 I;
    public final ye3 J;
    public final short K;
    public final cp8 L;
    public final boolean M;
    public final zc3 N;
    public final yqb O;
    public final boolean P;
    public final k10 Q;
    public boolean R;
    public y7a S;
    public c4a T;
    public boolean U;
    public boolean V;
    public z94 W;
    public int X;
    public ho8 Y;
    public x94 Z;
    public final qj9[] a;
    public boolean a0;
    public final ei0[] b;
    public boolean b0;
    public final boolean[] c;
    public boolean c0;
    public final hg3 d;
    public boolean d0;
    public final jcc e;
    public long e0;
    public final af3 f;
    public boolean f0;
    public int g0;
    public final yqb h;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public int l0;
    public z94 m0;
    public final yvf n;
    public long n0;
    public long o0;
    public int p0;
    public boolean q0;
    public final Looper r;
    public c94 r0;
    public final g2c s;
    public long s0;
    public e94 t0;
    public long u0;
    public boolean v0;
    public final e2c w;
    public float w0;
    public final long x;
    public final bf3 y;

    /* JADX WARN: Type inference failed for: r9v5, types: [int, short] */
    public aa4(Context context, ei0[] ei0VarArr, ei0[] ei0VarArr2, hg3 hg3Var, jcc jccVar, af3 af3Var, gd3 gd3Var, int i, boolean z, zc3 zc3Var, y7a y7aVar, ye3 ye3Var, long j, boolean z2, Looper looper, wqb wqbVar, h94 h94Var, cp8 cp8Var, final bpc bpcVar, boolean z3) {
        e94 e94Var = e94.a;
        this.u0 = -9223372036854775807L;
        this.G = h94Var;
        this.d = hg3Var;
        this.e = jccVar;
        this.f = af3Var;
        this.g0 = i;
        this.h0 = z;
        this.S = y7aVar;
        this.J = ye3Var;
        this.K = (int) j;
        this.b0 = false;
        this.M = z2;
        this.F = wqbVar;
        this.L = cp8Var;
        this.t0 = e94Var;
        this.N = zc3Var;
        this.w0 = 1.0f;
        this.T = c4a.b;
        this.R = z3;
        this.s0 = -9223372036854775807L;
        this.e0 = -9223372036854775807L;
        this.x = af3Var.m;
        d2c d2cVar = h2c.a;
        ho8 k = ho8.k(jccVar);
        this.Y = k;
        this.Z = new x94(k);
        this.b = new ei0[ei0VarArr.length];
        this.c = new boolean[ei0VarArr.length];
        hg3Var.getClass();
        this.a = new qj9[ei0VarArr.length];
        boolean z4 = false;
        for (int i2 = 0; i2 < ei0VarArr.length; i2++) {
            ei0 ei0Var = ei0VarArr[i2];
            ei0Var.e = i2;
            ei0Var.f = cp8Var;
            ei0Var.h = wqbVar;
            this.b[i2] = ei0Var;
            ei0 ei0Var2 = this.b[i2];
            synchronized (ei0Var2.a) {
                ei0Var2.J = hg3Var;
            }
            ei0 ei0Var3 = ei0VarArr2[i2];
            if (ei0Var3 != null) {
                ei0Var3.e = i2;
                ei0Var3.f = cp8Var;
                ei0Var3.h = wqbVar;
                z4 = true;
            }
            this.a[i2] = new qj9(ei0VarArr[i2], ei0Var3, i2);
        }
        this.P = z4;
        this.y = new bf3(this, wqbVar);
        this.E = new ArrayList();
        this.s = new g2c();
        this.w = new e2c();
        k7f.p(hg3Var.a == null);
        hg3Var.a = this;
        hg3Var.b = gd3Var;
        hg3Var.g = hg3Var.f;
        this.q0 = true;
        yqb a = wqbVar.a(looper, null);
        this.O = a;
        this.H = new f07(zc3Var, a, new gx3(this, (byte) 15), ei0VarArr.length);
        this.I = new m67(this, zc3Var, a, cp8Var, gd3Var);
        yvf yvfVar = new yvf((byte) 2);
        this.n = yvfVar;
        Looper p = yvfVar.p();
        this.r = p;
        yqb a2 = wqbVar.a(p, this);
        this.h = a2;
        this.Q = new k10(context, p, this);
        a2.c(35, new bpc() { // from class: s94
            @Override // bpc
            public final void b(long j2, long j3, hs4 hs4Var, MediaFormat mediaFormat) {
                bpcVar.b(j2, j3, hs4Var, mediaFormat);
                aa4.this.b(j2, j3, hs4Var, mediaFormat);
            }
        }).b();
        a2.c(39, new t94(this)).b();
    }

    public static Pair S(h2c h2cVar, z94 z94Var, boolean z, int i, boolean z2, g2c g2cVar, e2c e2cVar) {
        int T;
        h2c h2cVar2 = z94Var.a;
        if (h2cVar.p()) {
            return null;
        }
        h2c h2cVar3 = h2cVar2.p() ? h2cVar : h2cVar2;
        try {
            Pair i2 = h2cVar3.i(g2cVar, e2cVar, z94Var.b, z94Var.c);
            if (!h2cVar.equals(h2cVar3)) {
                if (h2cVar.b(i2.first) == -1) {
                    if (!z || (T = T(g2cVar, e2cVar, i, z2, i2.first, h2cVar3, h2cVar)) == -1) {
                        return null;
                    }
                    return h2cVar.i(g2cVar, e2cVar, T, -9223372036854775807L);
                }
                if (h2cVar3.g(i2.first, e2cVar).f && h2cVar3.m(e2cVar.c, g2cVar, 0L).m == h2cVar3.b(i2.first)) {
                    return h2cVar.i(g2cVar, e2cVar, h2cVar.g(i2.first, e2cVar).c, z94Var.c);
                }
            }
            return i2;
        } catch (IndexOutOfBoundsException unused) {
            return null;
        }
    }

    public static int T(g2c g2cVar, e2c e2cVar, int i, boolean z, Object obj, h2c h2cVar, h2c h2cVar2) {
        g2c g2cVar2 = g2cVar;
        h2c h2cVar3 = h2cVar;
        Object obj2 = h2cVar3.m(h2cVar3.g(obj, e2cVar).c, g2cVar, 0L).a;
        for (int i2 = 0; i2 < h2cVar2.o(); i2++) {
            if (h2cVar2.m(i2, g2cVar, 0L).a.equals(obj2)) {
                return i2;
            }
        }
        int b = h2cVar3.b(obj);
        int h = h2cVar3.h();
        int i3 = -1;
        int i4 = 0;
        while (i4 < h && i3 == -1) {
            h2c h2cVar4 = h2cVar3;
            int d = h2cVar4.d(b, e2cVar, g2cVar2, i, z);
            if (d == -1) {
                break;
            }
            i3 = h2cVar2.b(h2cVar4.l(d));
            i4++;
            h2cVar3 = h2cVar4;
            b = d;
            g2cVar2 = g2cVar;
        }
        if (i3 == -1) {
            return -1;
        }
        return h2cVar2.f(i3, e2cVar, false).c;
    }

    public static boolean y(d07 d07Var) {
        if (d07Var != null) {
            try {
                bs6 bs6Var = d07Var.a;
                if (d07Var.e) {
                    for (x1a x1aVar : d07Var.c) {
                        if (x1aVar != null) {
                            x1aVar.b();
                        }
                    }
                } else {
                    bs6Var.k();
                }
                if ((!d07Var.e ? 0L : bs6Var.g()) != Long.MIN_VALUE) {
                    return true;
                }
            } catch (IOException unused) {
            }
        }
        return false;
    }

    public final boolean A(int i, z57 z57Var) {
        f07 f07Var = this.H;
        d07 d07Var = f07Var.k[i];
        if (d07Var == null || !d07Var.g.a.equals(z57Var)) {
            return false;
        }
        return this.a[i].h(f07Var.k[i]);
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
        ho8 ho8Var = this.Y;
        if (ho8Var.l == z2 && ho8Var.n == i2 && ho8Var.m == i3) {
            return;
        }
        this.Y = ho8Var.e(i3, i2, z2);
        D0(false, false);
        f07 f07Var = this.H;
        for (d07 d07Var = f07Var.i; d07Var != null; d07Var = d07Var.m) {
            for (ca4 ca4Var : (ca4[]) d07Var.o.d) {
                if (ca4Var != null) {
                    ca4Var.h(z2);
                }
            }
        }
        if (!s0()) {
            w0();
            B0();
            ho8 ho8Var2 = this.Y;
            if (ho8Var2.p) {
                this.Y = ho8Var2.i(false);
            }
            f07Var.r(this.n0);
            return;
        }
        int i4 = this.Y.e;
        yqb yqbVar = this.h;
        if (i4 != 3) {
            if (i4 == 2) {
                yqbVar.h(2);
            }
        } else {
            bf3 bf3Var = this.y;
            bf3Var.b = true;
            ((gh2) bf3Var.c).c();
            u0();
            yqbVar.h(2);
        }
    }

    public final boolean B() {
        d07 d07Var = this.H.i;
        long j = d07Var.g.e;
        if (d07Var.e) {
            return j == -9223372036854775807L || this.Y.s < j || !s0();
        }
        return false;
    }

    public final void B0() {
        long j;
        float f;
        long j2;
        d07 d07Var = this.H.i;
        if (d07Var != null) {
            long p = d07Var.e ? d07Var.a.p() : -9223372036854775807L;
            if (p != -9223372036854775807L) {
                if (!d07Var.g()) {
                    this.H.s(d07Var);
                    g();
                    t(false);
                    C();
                }
                Q(p, true);
                if (p != this.Y.s) {
                    ho8 ho8Var = this.Y;
                    this.Y = x(ho8Var.b, p, ho8Var.c, p, true, 5);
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
                    zs6 zs6Var = (zs6) bf3Var.f;
                    zs6Var.getClass();
                    long f2 = zs6Var.f();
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
                    io8 e = zs6Var.e();
                    if (!e.equals((io8) gh2Var.e)) {
                        gh2Var.b(e);
                        ((aa4) bf3Var.d).h.c(16, e).b();
                    }
                }
                long f3 = bf3Var.f();
                this.n0 = f3;
                long j3 = f3 - d07Var.p;
                long j4 = this.Y.s;
                if (!this.E.isEmpty() && !this.Y.b.c()) {
                    if (this.q0) {
                        this.q0 = false;
                    }
                    ho8 ho8Var2 = this.Y;
                    ho8Var2.a.b(ho8Var2.b.a);
                    int min = Math.min(this.p0, this.E.size());
                    if (min > 0 && this.E.get(min - 1) != null) {
                        nfc.e();
                        return;
                    } else {
                        if (min < this.E.size() && this.E.get(min) != null) {
                            nfc.e();
                            return;
                        }
                        this.p0 = min;
                    }
                }
                if (this.y.g()) {
                    boolean z2 = !this.Z.d;
                    ho8 ho8Var3 = this.Y;
                    this.Y = x(ho8Var3.b, j3, ho8Var3.c, j3, z2, 6);
                } else {
                    ho8 ho8Var4 = this.Y;
                    ho8Var4.s = j3;
                    ho8Var4.t = SystemClock.elapsedRealtime();
                }
            }
            this.Y.q = this.H.l.d();
            ho8 ho8Var5 = this.Y;
            ho8Var5.r = o(ho8Var5.q);
            ho8 ho8Var6 = this.Y;
            if (ho8Var6.l && ho8Var6.e == 3 && t0(ho8Var6.a, ho8Var6.b)) {
                ho8 ho8Var7 = this.Y;
                float f4 = 1.0f;
                if (ho8Var7.o.a == 1.0f) {
                    ye3 ye3Var = this.J;
                    long l = l(ho8Var7.a, ho8Var7.b.a, ho8Var7.s);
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
                            float T = nmc.T(j);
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
                            j2 = nmc.j(l - ((long) (Math.max(0.0f, ye3Var.k - 1.0f) / 1.0E-7f)), ye3Var.h, j8);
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
                            f4 = nmc.h((f * j11) + 1.0f, ye3Var.j, ye3Var.i);
                            ye3Var.k = f4;
                        }
                    }
                    if (this.y.e().a != f4) {
                        io8 io8Var = new io8(f4, this.Y.o.b);
                        this.h.g(16);
                        this.y.b(io8Var);
                        w(this.Y.o, this.y.e().a, false, false);
                    }
                }
            }
        }
    }

    public final void C() {
        boolean c;
        if (y(this.H.l)) {
            d07 d07Var = this.H.l;
            long o = o(!d07Var.e ? 0L : d07Var.a.g());
            d07 d07Var2 = this.H.i;
            long j = t0(this.Y.a, d07Var.g.a) ? this.J.h : -9223372036854775807L;
            cp8 cp8Var = this.L;
            h2c h2cVar = this.Y.a;
            z57 z57Var = d07Var.g.a;
            float f = this.y.e().a;
            boolean z = this.Y.l;
            xg6 xg6Var = new xg6(cp8Var, h2cVar, z57Var, o, f, this.d0, j);
            c = this.f.c(xg6Var);
            d07 d07Var3 = this.H.i;
            if (!c && d07Var3.e && o < 500000 && this.x > 0) {
                d07Var3.a.n(this.Y.s);
                c = this.f.c(xg6Var);
            }
        } else {
            c = false;
        }
        this.f0 = c;
        if (c) {
            d07 d07Var4 = this.H.l;
            d07Var4.getClass();
            oh6 oh6Var = new oh6();
            oh6Var.a = this.n0 - d07Var4.p;
            float f2 = this.y.e().a;
            k7f.f(f2 > 0.0f || f2 == -3.4028235E38f);
            oh6Var.b = f2;
            long j2 = this.e0;
            k7f.f(j2 >= 0 || j2 == -9223372036854775807L);
            oh6Var.c = j2;
            ph6 ph6Var = new ph6(oh6Var);
            k7f.p(d07Var4.m == null);
            d07Var4.a.u(ph6Var);
        }
        x0();
    }

    public final void C0(h2c h2cVar, z57 z57Var, h2c h2cVar2, z57 z57Var2, long j, boolean z) {
        boolean t0 = t0(h2cVar, z57Var);
        Object obj = z57Var.a;
        if (!t0) {
            io8 io8Var = z57Var.c() ? io8.d : this.Y.o;
            bf3 bf3Var = this.y;
            if (bf3Var.e().equals(io8Var)) {
                return;
            }
            this.h.g(16);
            bf3Var.b(io8Var);
            w(this.Y.o, io8Var.a, false, false);
            return;
        }
        e2c e2cVar = this.w;
        int i = h2cVar.g(obj, e2cVar).c;
        g2c g2cVar = this.s;
        h2cVar.n(i, g2cVar);
        ez6 ez6Var = g2cVar.i;
        String str = nmc.a;
        ye3 ye3Var = this.J;
        ye3Var.getClass();
        ye3Var.c = nmc.T(ez6Var.a);
        ye3Var.f = nmc.T(ez6Var.b);
        ye3Var.g = nmc.T(ez6Var.c);
        float f = ez6Var.d;
        if (f == -3.4028235E38f) {
            f = 0.97f;
        }
        ye3Var.j = f;
        float f2 = ez6Var.e;
        if (f2 == -3.4028235E38f) {
            f2 = 1.03f;
        }
        ye3Var.i = f2;
        if (f == 1.0f && f2 == 1.0f) {
            ye3Var.c = -9223372036854775807L;
        }
        ye3Var.a();
        if (j != -9223372036854775807L) {
            ye3Var.d = l(h2cVar, obj, j);
            ye3Var.a();
            return;
        }
        if (!Objects.equals(!h2cVar2.p() ? h2cVar2.m(h2cVar2.g(z57Var2.a, e2cVar).c, g2cVar, 0L).a : null, g2cVar.a) || z) {
            ye3Var.d = -9223372036854775807L;
            ye3Var.a();
        }
    }

    public final void D() {
        f07 f07Var = this.H;
        f07Var.p();
        d07 d07Var = f07Var.m;
        if (d07Var != null) {
            bs6 bs6Var = d07Var.a;
            if ((!d07Var.d || d07Var.e) && !bs6Var.d()) {
                h2c h2cVar = this.Y.a;
                if (d07Var.e) {
                    bs6Var.v();
                }
                Iterator it = this.f.o.values().iterator();
                while (it.hasNext()) {
                    if (((ze3) it.next()).b) {
                        return;
                    }
                }
                if (!d07Var.d) {
                    long j = d07Var.g.b;
                    d07Var.d = true;
                    bs6Var.q(this, j);
                    return;
                }
                oh6 oh6Var = new oh6();
                oh6Var.a = this.n0 - d07Var.p;
                float f = this.y.e().a;
                k7f.f(f > 0.0f || f == -3.4028235E38f);
                oh6Var.b = f;
                long j2 = this.e0;
                k7f.f(j2 >= 0 || j2 == -9223372036854775807L);
                oh6Var.c = j2;
                ph6 ph6Var = new ph6(oh6Var);
                k7f.p(d07Var.m == null);
                bs6Var.u(ph6Var);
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
        x94 x94Var = this.Z;
        ho8 ho8Var = this.Y;
        boolean z = x94Var.a | (x94Var.b != ho8Var);
        x94Var.a = z;
        x94Var.b = ho8Var;
        if (z) {
            if (!ho8Var.a.p()) {
                ho8 ho8Var2 = this.Y;
                boolean z2 = ho8Var2.a.b(ho8Var2.b.a) != -1;
                Locale locale = Locale.US;
                ho8 ho8Var3 = this.Y;
                k7f.o(String.format(locale, "periodUid %s not found in timeline %s with size %d triggered by msg %d", ho8Var3.b.a, ho8Var3.a.getClass().getName(), Integer.valueOf(this.Y.a.o()), Integer.valueOf(i)), z2);
            }
            x94 x94Var2 = this.Z;
            q94 q94Var = this.G.b;
            q94Var.j.e(new z24(q94Var, x94Var2, (byte) 7));
            this.Z = new x94(this.Y);
        }
    }

    public final void F(int i) {
        qj9 qj9Var = this.a[i];
        try {
            d07 d07Var = this.H.i;
            d07Var.getClass();
            ei0 d = qj9Var.d(d07Var);
            d.getClass();
            x1a x1aVar = d.r;
            x1aVar.getClass();
            x1aVar.b();
        } catch (IOException | RuntimeException e) {
            byte b = qj9Var.a.b;
            if (b != 3 && b != 5) {
                throw e;
            }
            jcc jccVar = this.H.i.o;
            jqd.d("ExoPlayerImplInternal", "Disabling track due to error: ".concat(hs4.c(((ca4[]) jccVar.d)[i].n())), e);
            jcc jccVar2 = new jcc((pj9[]) ((pj9[]) jccVar.c).clone(), (ca4[]) ((ca4[]) jccVar.d).clone(), (lcc) jccVar.e, (qy4) jccVar.f);
            ((pj9[]) jccVar2.c)[i] = null;
            ((ca4[]) jccVar2.d)[i] = null;
            h(i);
            d07 d07Var2 = this.H.i;
            d07Var2.a(jccVar2, this.Y.s, false, new boolean[d07Var2.j.length]);
        }
    }

    public final void G(int i, boolean z) {
        boolean[] zArr = this.c;
        if (zArr[i] != z) {
            zArr[i] = z;
            this.O.e(new r94((Object) this, i, z, (byte) 0));
        }
    }

    public final void H() {
        u(this.I.b(), true);
    }

    public final void I(w94 w94Var) {
        h2c b;
        this.Z.a(1);
        int i = w94Var.a;
        int i2 = w94Var.b;
        int i3 = w94Var.c;
        zta ztaVar = w94Var.d;
        m67 m67Var = this.I;
        ArrayList arrayList = m67Var.c;
        k7f.f(i >= 0 && i <= i2 && i2 <= arrayList.size() && i3 >= 0);
        m67Var.k = ztaVar;
        if (i == i2 || i == i3) {
            b = m67Var.b();
        } else {
            int min = Math.min(i, i3);
            int max = Math.max(((i2 - i) + i3) - 1, i2 - 1);
            int i4 = ((l67) arrayList.get(min)).d;
            nmc.S(i, i2, i3, arrayList);
            while (min <= max) {
                l67 l67Var = (l67) arrayList.get(min);
                l67Var.d = i4;
                i4 += l67Var.a.o.e.o();
                min++;
            }
            b = m67Var.b();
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
        k7f.o("Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper).", j == -1 || j == id);
        af3Var.p = id;
        cp8 cp8Var = this.L;
        ze3 ze3Var = (ze3) concurrentHashMap.get(cp8Var);
        if (ze3Var == null) {
            ze3 ze3Var2 = new ze3();
            ze3Var2.a = 1;
            concurrentHashMap.put(cp8Var, ze3Var2);
        } else {
            ze3Var.a++;
        }
        ze3 ze3Var3 = (ze3) concurrentHashMap.get(cp8Var);
        ze3Var3.getClass();
        Integer num = (Integer) af3Var.n.get(cp8Var.a);
        int intValue = (num == null || num.intValue() == -1) ? -1 : num.intValue();
        if (intValue == -1) {
            intValue = 13107200;
        }
        ze3Var3.c = intValue;
        ze3Var3.b = false;
        o0(this.Y.a.p() ? 4 : 2);
        ho8 ho8Var = this.Y;
        boolean z = ho8Var.l;
        A0(this.Q.c(ho8Var.e, z), ho8Var.n, ho8Var.m, z);
        m67 m67Var = this.I;
        ArrayList arrayList = m67Var.c;
        k7f.p(!m67Var.l);
        for (int i = 0; i < arrayList.size(); i++) {
            l67 l67Var = (l67) arrayList.get(i);
            m67Var.e(l67Var);
            m67Var.h.add(l67Var);
        }
        m67Var.l = true;
        this.h.h(2);
    }

    public final void K(eu2 eu2Var) {
        cya cyaVar;
        try {
            O(true, false, true, false);
            L();
            af3 af3Var = this.f;
            cp8 cp8Var = this.L;
            ConcurrentHashMap concurrentHashMap = af3Var.o;
            ze3 ze3Var = (ze3) concurrentHashMap.get(cp8Var);
            if (ze3Var != null) {
                int i = ze3Var.a - 1;
                ze3Var.a = i;
                if (i == 0) {
                    concurrentHashMap.remove(cp8Var);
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
                k7f.o("DefaultTrackSelector is accessed on the wrong thread.", Thread.currentThread().equals(hg3Var.h));
            }
            if (Build.VERSION.SDK_INT >= 32 && (cyaVar = hg3Var.i) != null) {
                cyaVar.e();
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
            qj9 qj9Var = this.a[i];
            ei0 ei0Var2 = qj9Var.a;
            k7f.p(ei0Var2.n == 0);
            ei0Var2.t();
            qj9Var.e = false;
            ei0 ei0Var3 = qj9Var.c;
            if (ei0Var3 != null) {
                k7f.p(ei0Var3.n == 0);
                ei0Var3.t();
                qj9Var.f = false;
            }
        }
    }

    public final void M(int i, int i2, zta ztaVar) {
        this.Z.a(1);
        m67 m67Var = this.I;
        m67Var.getClass();
        k7f.f(i >= 0 && i <= i2 && i2 <= m67Var.c.size());
        m67Var.k = ztaVar;
        m67Var.f(i, i2);
        u(m67Var.b(), false);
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
        f07 f07Var = this.H;
        d07 d07Var = f07Var.i;
        d07 f2 = f07Var.f();
        jcc jccVar = null;
        d07 d07Var2 = d07Var;
        boolean z2 = true;
        while (d07Var2 != null && d07Var2.e) {
            ho8 ho8Var = this.Y;
            jcc j = d07Var2.j(f, ho8Var.a, ho8Var.l);
            jcc jccVar2 = d07Var2 == this.H.i ? j : jccVar;
            jcc jccVar3 = d07Var2.o;
            ca4[] ca4VarArr = (ca4[]) j.d;
            boolean z3 = false;
            if (((ca4[]) jccVar3.d).length == ca4VarArr.length) {
                int i3 = 0;
                while (i3 < ca4VarArr.length) {
                    if (j.p(jccVar3, i3)) {
                        i3++;
                        jccVar2 = jccVar2;
                        j = j;
                    }
                }
                jcc jccVar4 = jccVar2;
                if (d07Var2 == f2) {
                    z2 = false;
                }
                d07Var2 = d07Var2.m;
                jccVar = jccVar4;
            }
            f07 f07Var2 = this.H;
            if (z2) {
                d07 d07Var3 = f07Var2.i;
                boolean z4 = (f07Var2.s(d07Var3) & 1) != 0;
                boolean[] zArr = new boolean[this.a.length];
                jccVar2.getClass();
                long a = d07Var3.a(jccVar2, this.Y.s, z4, zArr);
                ho8 ho8Var2 = this.Y;
                if (ho8Var2.e == 4 || a == ho8Var2.s) {
                    z = false;
                } else {
                    z = false;
                    z3 = true;
                }
                ho8 ho8Var3 = this.Y;
                boolean z5 = z;
                i = 4;
                this.Y = x(ho8Var3.b, a, ho8Var3.c, ho8Var3.d, z3, 5);
                if (z3) {
                    Q(a, true);
                }
                g();
                boolean[] zArr2 = new boolean[this.a.length];
                int i4 = z5;
                while (true) {
                    qj9[] qj9VarArr = this.a;
                    if (i4 >= qj9VarArr.length) {
                        break;
                    }
                    int c = qj9VarArr[i4].c();
                    zArr2[i4] = this.a[i4].j();
                    qj9 qj9Var = this.a[i4];
                    x1a x1aVar = d07Var3.c[i4];
                    bf3 bf3Var = this.y;
                    long j2 = this.n0;
                    boolean z6 = zArr[i4];
                    ei0 ei0Var = qj9Var.a;
                    if (qj9.k(ei0Var)) {
                        if (x1aVar != ei0Var.r) {
                            qj9Var.a(ei0Var, bf3Var);
                        } else if (z6) {
                            ei0Var.D(j2, z5, true);
                        }
                    }
                    ei0 ei0Var2 = qj9Var.c;
                    if (ei0Var2 != null && qj9.k(ei0Var2)) {
                        if (x1aVar != ei0Var2.r) {
                            qj9Var.a(ei0Var2, bf3Var);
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
                a0(d07Var3);
            } else {
                i = 4;
                f07Var2.s(d07Var2);
                if (d07Var2.e) {
                    long max = Math.max(d07Var2.g.b, this.n0 - d07Var2.p);
                    if (this.P) {
                        int i5 = 0;
                        while (true) {
                            qj9[] qj9VarArr2 = this.a;
                            if (i5 < qj9VarArr2.length) {
                                if (this.H.k[i5] == d07Var2 && qj9VarArr2[i5].h(d07Var2)) {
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
                    d07Var2.a(j, max, false, new boolean[d07Var2.j.length]);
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
        h2c h2cVar;
        h2c h2cVar2;
        z57 z57Var;
        acc accVar;
        jcc jccVar;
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
            } catch (c94 | RuntimeException e) {
                jqd.d("ExoPlayerImplInternal", "Disable failed.", e);
            }
        }
        this.u0 = -9223372036854775807L;
        if (z) {
            for (qj9 qj9Var : this.a) {
                try {
                    qj9Var.n();
                } catch (RuntimeException e2) {
                    jqd.d("ExoPlayerImplInternal", "Reset failed.", e2);
                }
            }
        }
        this.l0 = 0;
        ho8 ho8Var = this.Y;
        z57 z57Var2 = ho8Var.b;
        long j4 = ho8Var.s;
        if (!this.Y.b.c()) {
            ho8 ho8Var2 = this.Y;
            e2c e2cVar = this.w;
            z57 z57Var3 = ho8Var2.b;
            h2c h2cVar3 = ho8Var2.a;
            if (!h2cVar3.p() && !h2cVar3.g(z57Var3.a, e2cVar).f) {
                j = this.Y.s;
                if (z2) {
                    j2 = j4;
                    j3 = j;
                    z5 = false;
                } else {
                    this.m0 = null;
                    Pair m = m(this.Y.a);
                    z57Var2 = (z57) m.first;
                    long longValue = ((Long) m.second).longValue();
                    z5 = z57Var2.equals(this.Y.b) ? false : true;
                    j2 = longValue;
                    j3 = -9223372036854775807L;
                }
                this.H.b();
                this.f0 = false;
                h2cVar = this.Y.a;
                if (z3 || !(h2cVar instanceof lp8)) {
                    h2cVar2 = h2cVar;
                } else {
                    lp8 lp8Var = (lp8) h2cVar;
                    zta ztaVar = this.I.k;
                    h2c[] h2cVarArr = lp8Var.k;
                    h2c[] h2cVarArr2 = new h2c[h2cVarArr.length];
                    for (int i2 = 0; i2 < h2cVarArr.length; i2++) {
                        h2cVarArr2[i2] = new kp8(h2cVarArr[i2]);
                    }
                    h2cVar2 = new lp8(h2cVarArr2, lp8Var.l, ztaVar);
                    if (z57Var2.b != -1) {
                        h2cVar2.g(z57Var2.a, this.w);
                        int i3 = this.w.c;
                        g2c g2cVar = this.s;
                        h2cVar2.m(i3, g2cVar, 0L);
                        if (g2cVar.a()) {
                            z57Var = new z57(z57Var2.d, z57Var2.a);
                            ho8 ho8Var3 = this.Y;
                            int i4 = ho8Var3.e;
                            c94 c94Var = z4 ? null : ho8Var3.f;
                            if (z5) {
                                accVar = acc.d;
                                jccVar = this.e;
                                wu5 wu5Var = yu5.b;
                                list = ii9.e;
                            } else {
                                accVar = ho8Var3.h;
                                jccVar = ho8Var3.i;
                                list = ho8Var3.j;
                            }
                            this.Y = new ho8(h2cVar2, z57Var, j3, j2, i4, c94Var, false, accVar, jccVar, list, z57Var, ho8Var3.l, ho8Var3.m, ho8Var3.n, ho8Var3.o, j2, 0L, j2, 0L, false);
                            if (z3) {
                                f07 f07Var = this.H;
                                if (!f07Var.q.isEmpty()) {
                                    ArrayList arrayList = new ArrayList();
                                    for (int i5 = 0; i5 < f07Var.q.size(); i5++) {
                                        ((d07) f07Var.q.get(i5)).i();
                                    }
                                    f07Var.q = arrayList;
                                    f07Var.m = null;
                                    f07Var.p();
                                }
                                m67 m67Var = this.I;
                                HashMap hashMap = m67Var.g;
                                for (k67 k67Var : hashMap.values()) {
                                    try {
                                        k67Var.a.p(k67Var.b);
                                    } catch (RuntimeException e3) {
                                        jqd.d("MediaSourceList", "Failed to release child source.", e3);
                                    }
                                    bi0 bi0Var = k67Var.a;
                                    j67 j67Var = k67Var.c;
                                    bi0Var.s(j67Var);
                                    k67Var.a.r(j67Var);
                                }
                                hashMap.clear();
                                m67Var.h.clear();
                                m67Var.l = false;
                                return;
                            }
                            return;
                        }
                    }
                }
                z57Var = z57Var2;
                ho8 ho8Var32 = this.Y;
                int i42 = ho8Var32.e;
                if (z4) {
                }
                if (z5) {
                }
                this.Y = new ho8(h2cVar2, z57Var, j3, j2, i42, c94Var, false, accVar, jccVar, list, z57Var, ho8Var32.l, ho8Var32.m, ho8Var32.n, ho8Var32.o, j2, 0L, j2, 0L, false);
                if (z3) {
                }
            }
        }
        j = this.Y.c;
        if (z2) {
        }
        this.H.b();
        this.f0 = false;
        h2cVar = this.Y.a;
        if (z3) {
        }
        h2cVar2 = h2cVar;
        z57Var = z57Var2;
        ho8 ho8Var322 = this.Y;
        int i422 = ho8Var322.e;
        if (z4) {
        }
        if (z5) {
        }
        this.Y = new ho8(h2cVar2, z57Var, j3, j2, i422, c94Var, false, accVar, jccVar, list, z57Var, ho8Var322.l, ho8Var322.m, ho8Var322.n, ho8Var322.o, j2, 0L, j2, 0L, false);
        if (z3) {
        }
    }

    public final void P() {
        d07 d07Var = this.H.i;
        this.c0 = d07Var != null && d07Var.g.h && this.b0;
    }

    public final void Q(long j, boolean z) {
        d07 d07Var = this.H.i;
        long j2 = j + (d07Var == null ? 1000000000000L : d07Var.p);
        this.n0 = j2;
        ((gh2) this.y.c).a(j2);
        for (qj9 qj9Var : this.a) {
            long j3 = this.n0;
            ei0 d = qj9Var.d(d07Var);
            if (d != null) {
                d.D(j3, false, z);
            }
        }
        for (d07 d07Var2 = r0.i; d07Var2 != null; d07Var2 = d07Var2.m) {
            for (ca4 ca4Var : (ca4[]) d07Var2.o.d) {
                if (ca4Var != null) {
                    ca4Var.s();
                }
            }
        }
    }

    public final void R(h2c h2cVar, h2c h2cVar2) {
        if (h2cVar.p() && h2cVar2.p()) {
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
        for (qj9 qj9Var : this.a) {
            long j3 = this.n0;
            long j4 = this.o0;
            ei0 ei0Var = qj9Var.c;
            ei0 ei0Var2 = qj9Var.a;
            long j5 = qj9.k(ei0Var2) ? ei0Var2.j(j3, j4) : Long.MAX_VALUE;
            if (ei0Var != null && ei0Var.n != 0) {
                j5 = Math.min(j5, ei0Var.j(j3, j4));
            }
            r2 = Math.min(r2, nmc.i0(j5));
        }
        if (this.Y.m()) {
            d07 d07Var = this.H.i;
            if ((d07Var != null ? d07Var.m : null) != null) {
                if ((nmc.T(r2) * this.Y.o.a) + this.n0 >= r1.e()) {
                    r2 = Math.min(r2, j2);
                }
            }
        }
        this.h.a.sendEmptyMessageAtTime(2, j + r2);
    }

    public final void V(boolean z) {
        z57 z57Var = this.H.i.g.a;
        long X = X(z57Var, this.Y.s, true, false);
        if (X != this.Y.s) {
            ho8 ho8Var = this.Y;
            this.Y = x(z57Var, X, ho8Var.c, ho8Var.d, z, 5);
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
    public final void W(z94 z94Var) {
        z57 u;
        boolean z;
        long j;
        long j2;
        boolean z2;
        z57 z57Var;
        long j3;
        long j4;
        long j5;
        long j6;
        ho8 ho8Var;
        int i;
        long j7;
        int i2;
        long j8;
        z57 z57Var2;
        long j9;
        long X;
        ho8 ho8Var2;
        z57 z57Var3;
        h2c h2cVar;
        long j10;
        aa4 aa4Var = this;
        if (aa4Var.V) {
            if (aa4Var.W != null) {
                aa4Var.X++;
                aa4Var.Z.a(1);
            }
            aa4Var.W = z94Var;
            return;
        }
        aa4Var.Z.a(1);
        Pair S = S(aa4Var.Y.a, z94Var, true, aa4Var.g0, aa4Var.h0, aa4Var.s, aa4Var.w);
        if (S == null) {
            Pair m = aa4Var.m(aa4Var.Y.a);
            u = (z57) m.first;
            j2 = ((Long) m.second).longValue();
            z = !aa4Var.Y.a.p();
            j = -9223372036854775807L;
        } else {
            Object obj = S.first;
            long longValue = ((Long) S.second).longValue();
            long j11 = z94Var.c == -9223372036854775807L ? -9223372036854775807L : longValue;
            f07 f07Var = aa4Var.H;
            ho8 ho8Var3 = aa4Var.Y;
            u = f07Var.u(ho8Var3, ho8Var3.a, obj, longValue, true, false);
            if (u.c()) {
                aa4Var.Y.a.g(u.a, aa4Var.w);
                if (aa4Var.w.e(u.b) == u.c) {
                    aa4Var.w.getClass();
                    ha haVar = ha.c;
                }
                aa4Var.w.getClass();
                ha.c.a(u.b).getClass();
                z = true;
                j = Math.max(j11, 0L);
                j2 = 0;
            } else {
                z = z94Var.c == -9223372036854775807L;
                j = j11;
                j2 = longValue;
            }
        }
        try {
            try {
                if (aa4Var.Y.a.p()) {
                    aa4Var.m0 = z94Var;
                } else {
                    ho8 ho8Var4 = aa4Var.Y;
                    if (S == null) {
                        if (ho8Var4.e != 1) {
                            aa4Var.o0(4);
                        }
                        aa4Var.O(false, true, false, true);
                    } else {
                        try {
                            if (u.equals(ho8Var4.b)) {
                                try {
                                    d07 d07Var = aa4Var.H.i;
                                    if (d07Var == null || !d07Var.e || j2 == 0) {
                                        j6 = j2;
                                    } else {
                                        bs6 bs6Var = d07Var.a;
                                        long j12 = aa4Var.s.l;
                                        if (aa4Var.U && j12 != -9223372036854775807L) {
                                            aa4Var.T.getClass();
                                        }
                                        j6 = bs6Var.h(j2, aa4Var.S);
                                    }
                                    if (nmc.i0(j6) == nmc.i0(aa4Var.Y.s) && ((i = (ho8Var = aa4Var.Y).e) == 2 || i == 3)) {
                                        j7 = ho8Var.s;
                                        i2 = 2;
                                        j8 = j7;
                                        z2 = z;
                                        z57Var2 = u;
                                        j9 = j;
                                        aa4Var.Y = aa4Var.x(z57Var2, j7, j9, j8, z2, i2);
                                    }
                                    z2 = z;
                                    z57Var = u;
                                    j5 = j;
                                } catch (Throwable th) {
                                    th = th;
                                    z2 = z;
                                    z57Var = u;
                                    j5 = j;
                                    j3 = j5;
                                    j4 = j2;
                                    aa4Var.Y = aa4Var.x(z57Var, j4, j3, j4, z2, 2);
                                    throw th;
                                }
                            } else {
                                z2 = z;
                                z57Var = u;
                                j5 = j;
                                j6 = j2;
                            }
                            aa4Var.C0(h2cVar, z57Var3, h2cVar, ho8Var2.b, j10, true);
                            z57Var2 = z57Var3;
                            j9 = j10;
                            j7 = X;
                            i2 = 2;
                            j8 = j7;
                            aa4Var = this;
                            aa4Var.Y = aa4Var.x(z57Var2, j7, j9, j8, z2, i2);
                        } catch (Throwable th2) {
                            th = th2;
                            z57Var = z57Var3;
                            j3 = j10;
                            j4 = X;
                            aa4Var.Y = aa4Var.x(z57Var, j4, j3, j4, z2, 2);
                            throw th;
                        }
                        X = aa4Var.X(z57Var, j6, aa4Var.z(), aa4Var.Y.e == 4);
                        z2 |= j2 != X;
                        ho8Var2 = aa4Var.Y;
                        z57Var3 = z57Var;
                        h2cVar = ho8Var2.a;
                        j10 = j5;
                    }
                }
                z2 = z;
                z57Var2 = u;
                j7 = j2;
                j9 = j;
                i2 = 2;
                j8 = j7;
                aa4Var = this;
                aa4Var.Y = aa4Var.x(z57Var2, j7, j9, j8, z2, i2);
            } catch (Throwable th3) {
                th = th3;
                z2 = z;
                z57Var = u;
                j4 = j2;
                j3 = j;
            }
        } catch (Throwable th4) {
            th = th4;
            z2 = z;
            z57Var = u;
            j3 = j;
        }
    }

    public final long X(z57 z57Var, long j, boolean z, boolean z2) {
        f07 f07Var;
        byte b;
        w0();
        boolean z3 = true;
        D0(false, true);
        if (z2 || this.Y.e == 3) {
            o0(2);
        }
        d07 d07Var = this.H.i;
        d07 d07Var2 = d07Var;
        while (d07Var2 != null && !z57Var.equals(d07Var2.g.a)) {
            d07Var2 = d07Var2.m;
        }
        if (z || d07Var != d07Var2 || (d07Var2 != null && d07Var2.p + j < 0)) {
            for (int i = 0; i < this.a.length; i++) {
                h(i);
            }
            this.u0 = -9223372036854775807L;
            if (d07Var2 != null) {
                while (true) {
                    f07Var = this.H;
                    if (f07Var.i == d07Var2) {
                        break;
                    }
                    f07Var.a();
                }
                f07Var.s(d07Var2);
                d07Var2.p = 1000000000000L;
                k7f.p(!z());
                k(this.H.d().e(), new boolean[this.a.length]);
                a0(d07Var2);
            }
        }
        g();
        if (this.U) {
            for (qj9 qj9Var : this.a) {
                if (qj9Var.j() && ((b = qj9Var.a.b) == 2 || b == 4)) {
                    this.V = true;
                    break;
                }
            }
        }
        f07 f07Var2 = this.H;
        if (d07Var2 != null) {
            f07Var2.s(d07Var2);
            if (!d07Var2.e) {
                d07Var2.g = d07Var2.g.b(j, -9223372036854775807L);
            } else if (d07Var2.f) {
                if (this.U) {
                    this.T.getClass();
                    if (!this.Y.a.p() && d07Var2.g.a.equals(this.Y.b)) {
                        long j2 = d07Var2.p + j;
                        boolean z4 = true;
                        for (qj9 qj9Var2 : this.a) {
                            if (qj9Var2.j()) {
                                ei0 d = qj9Var2.d(d07Var2);
                                z4 &= d != null && d.I(j2);
                            }
                        }
                        if (z4) {
                            bs6 bs6Var = d07Var2.a;
                            long j3 = this.Y.s;
                            y7a y7aVar = y7a.e;
                            if (bs6Var.h(j3, y7aVar) == d07Var2.a.h(j, y7aVar)) {
                                z3 = false;
                            }
                        }
                    }
                }
                j = d07Var2.a.m(j);
                d07Var2.a.n(j - this.x);
            }
            Q(j, z3);
            C();
        } else {
            f07Var2.b();
            Q(j, true);
        }
        t(false);
        this.h.h(2);
        return j;
    }

    public final void Y(gp8 gp8Var) {
        gp8Var.getClass();
        yqb yqbVar = this.h;
        if (gp8Var.e != this.r) {
            yqbVar.c(15, gp8Var).b();
            return;
        }
        synchronized (gp8Var) {
        }
        try {
            gp8Var.a.d(gp8Var.c, gp8Var.d);
            gp8Var.a(true);
            int i = this.Y.e;
            if (i == 3 || i == 2) {
                yqbVar.h(2);
            }
        } catch (Throwable th) {
            gp8Var.a(true);
            throw th;
        }
    }

    public final void Z(gp8 gp8Var) {
        Looper looper = gp8Var.e;
        if (looper.getThread().isAlive()) {
            this.F.a(looper, null).e(new vy3(this, gp8Var));
        } else {
            jqd.f("TAG", "Trying to send message on a dead thread.");
            gp8Var.a(false);
        }
    }

    @Override // b07
    public final void a(c07 c07Var) {
        this.h.c(8, c07Var).b();
    }

    public final void a0(d07 d07Var) {
        for (int i = 0; i < this.a.length; i++) {
            d07Var.h[i] = true;
        }
    }

    @Override // bpc
    public final void b(long j, long j2, hs4 hs4Var, MediaFormat mediaFormat) {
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
        cya cyaVar;
        aa4 aa4Var;
        hg3 hg3Var = this.d;
        if (!hg3Var.j.equals(y00Var)) {
            hg3Var.j = y00Var;
            if (hg3Var.g.A0 && Build.VERSION.SDK_INT >= 32 && (cyaVar = hg3Var.i) != null && cyaVar.b && (aa4Var = hg3Var.a) != null) {
                aa4Var.h.c(10, null).b();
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
                        jqd.f("AudioFocusManager", "Specify a proper usage in the audio attributes for audio focus handling. Using AUDIOFOCUS_GAIN by default.");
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
                        ct8.q(i, "Unidentified audio usage: ", "AudioFocusManager");
                        break;
                    case 16:
                        b = 4;
                        break;
                }
                k10Var.f = b;
                k7f.e("Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.", b != 1 || b == 0);
            }
            b = 0;
            k10Var.f = b;
            k7f.e("Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.", b != 1 || b == 0);
        }
        ho8 ho8Var = this.Y;
        boolean z2 = ho8Var.l;
        A0(k10Var.c(ho8Var.e, z2), ho8Var.n, ho8Var.m, z2);
    }

    @Override // hha
    public final void c(iha ihaVar) {
        this.h.c(9, (c07) ihaVar).b();
    }

    public final void c0(int i) {
        for (qj9 qj9Var : this.a) {
            ei0 ei0Var = qj9Var.a;
            byte b = ei0Var.b;
            if (b == 1 || b == 2) {
                ei0Var.d(10, Integer.valueOf(i));
                ei0 ei0Var2 = qj9Var.c;
                if (ei0Var2 != null) {
                    ei0Var2.d(10, Integer.valueOf(i));
                }
            }
        }
    }

    public final void d(v94 v94Var, int i) {
        this.Z.a(1);
        m67 m67Var = this.I;
        if (i == -1) {
            i = m67Var.c.size();
        }
        u(m67Var.a(i, v94Var.a, v94Var.b), false);
    }

    public final void d0(boolean z, eu2 eu2Var) {
        if (this.i0 != z) {
            this.i0 = z;
            if (!z) {
                for (qj9 qj9Var : this.a) {
                    qj9Var.n();
                }
            }
        }
        if (eu2Var != null) {
            eu2Var.e();
        }
    }

    public final void e() {
        for (qj9 qj9Var : this.a) {
            c4a c4aVar = this.U ? this.T : null;
            qj9Var.a.d(18, c4aVar);
            ei0 ei0Var = qj9Var.c;
            if (ei0Var != null) {
                ei0Var.d(18, c4aVar);
            }
        }
    }

    public final void e0(t94 t94Var) {
        for (qj9 qj9Var : this.a) {
            ei0 ei0Var = qj9Var.a;
            if (ei0Var.b == 4) {
                ei0Var.d(23, t94Var);
                ei0 ei0Var2 = qj9Var.c;
                if (ei0Var2 != null) {
                    ei0Var2.d(23, t94Var);
                }
            }
        }
    }

    public final boolean f() {
        if (this.P) {
            for (qj9 qj9Var : this.a) {
                if (qj9Var.g()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void f0(v94 v94Var) {
        this.Z.a(1);
        int i = v94Var.c;
        zta ztaVar = v94Var.b;
        ArrayList arrayList = v94Var.a;
        if (i != -1) {
            this.m0 = new z94(new lp8(arrayList, ztaVar), v94Var.c, v94Var.d);
        }
        m67 m67Var = this.I;
        ArrayList arrayList2 = m67Var.c;
        m67Var.f(0, arrayList2.size());
        u(m67Var.a(arrayList2.size(), arrayList, ztaVar), false);
    }

    public final void g() {
        ei0 ei0Var;
        if (this.P && f()) {
            for (qj9 qj9Var : this.a) {
                int c = qj9Var.c();
                bf3 bf3Var = this.y;
                if (qj9Var.g()) {
                    byte b = qj9Var.d;
                    byte b2 = 1;
                    boolean z = b == 5 || b == 2;
                    if (b != 5 && b != 3) {
                        b2 = 0;
                    }
                    if (z) {
                        try {
                            ei0Var = qj9Var.a;
                        } catch (RuntimeException e) {
                            jqd.d("RendererHolder", "Disable prewarming failed.", e);
                        }
                    } else {
                        ei0Var = qj9Var.c;
                        ei0Var.getClass();
                    }
                    qj9Var.a(ei0Var, bf3Var);
                    try {
                        qj9Var.l(z);
                    } catch (RuntimeException e2) {
                        jqd.d("RendererHolder", "Reset prewarming failed.", e2);
                    }
                    qj9Var.d = b2;
                }
                this.l0 -= c - qj9Var.c();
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
        qj9[] qj9VarArr = this.a;
        int c = qj9VarArr[i].c();
        qj9 qj9Var = qj9VarArr[i];
        ei0 ei0Var = qj9Var.a;
        bf3 bf3Var = this.y;
        qj9Var.a(ei0Var, bf3Var);
        ei0 ei0Var2 = qj9Var.c;
        if (ei0Var2 != null) {
            byte b = qj9Var.d;
            boolean z = true;
            if (b != 5 && b != 1 && b != 3) {
                z = false;
            }
            qj9Var.a(ei0Var2, bf3Var);
            qj9Var.l(false);
            if (z) {
                ei0 ei0Var3 = qj9Var.a;
                ei0Var2.getClass();
                ei0Var2.d(17, ei0Var3);
            }
        }
        qj9Var.d = (byte) 0;
        G(i, false);
        this.l0 -= c;
    }

    public final void h0(io8 io8Var) {
        this.h.g(16);
        bf3 bf3Var = this.y;
        bf3Var.b(io8Var);
        io8 e = bf3Var.e();
        w(e, e.a, true, true);
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i;
        yqb yqbVar;
        int i2;
        d07 d07Var;
        z57 z57Var;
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
                    W((z94) message.obj);
                    break;
                case 4:
                    h0((io8) message.obj);
                    break;
                case 5:
                    this.S = (y7a) message.obj;
                    break;
                case 6:
                    v0(false, true);
                    break;
                case 7:
                    K((eu2) message.obj);
                    return true;
                case 8:
                    v((c07) message.obj);
                    break;
                case 9:
                    r((c07) message.obj);
                    break;
                case 10:
                    this.d.i((icc) message.obj);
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
                    Y((gp8) message.obj);
                    break;
                case 15:
                    Z((gp8) message.obj);
                    break;
                case 16:
                    io8 io8Var = (io8) message.obj;
                    w(io8Var, io8Var.a, true, false);
                    break;
                case 17:
                    f0((v94) message.obj);
                    break;
                case 18:
                    d((v94) message.obj, message.arg1);
                    break;
                case 19:
                    I((w94) message.obj);
                    break;
                case 20:
                    M(message.arg1, message.arg2, (zta) message.obj);
                    break;
                case 21:
                    n0((zta) message.obj);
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
                    i0((e94) message.obj);
                    break;
                case 29:
                    J();
                    break;
                case rv7.S /* 30 */:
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
                    p0((bpc) message.obj);
                    break;
                case 36:
                    k0(((Boolean) message.obj).booleanValue());
                    break;
                case 37:
                    this.V = false;
                    z94 z94Var = this.W;
                    if (z94Var != null) {
                        W(z94Var);
                        this.W = null;
                        break;
                    }
                    break;
                case 38:
                    l0((c4a) message.obj);
                    break;
                case 39:
                    e0((t94) message.obj);
                    break;
                case 40:
                    c0(message.arg1);
                    break;
                default:
                    return false;
            }
        } catch (c94 e) {
            e = e;
            byte b = e.d;
            f07 f07Var = this.H;
            if (b == 1 && e.r == null) {
                qj9 qj9Var = this.a[e.f];
                d07 d07Var2 = f07Var.i;
                while (true) {
                    if (d07Var2 == null) {
                        d07Var2 = f07Var.d();
                        break;
                    }
                    if (qj9Var.i(d07Var2)) {
                        break;
                    }
                    d07Var2 = d07Var2.m;
                }
                if (d07Var2 != null) {
                    e = e.a(d07Var2.g.a);
                }
            }
            int i4 = e.f;
            byte b2 = e.d;
            yqb yqbVar2 = this.h;
            if (b2 == 1 && (z57Var = e.r) != null && A(i4, z57Var)) {
                this.v0 = true;
                g();
                d07 k = f07Var.k(i4);
                d07 d07Var3 = f07Var.i;
                if (d07Var3 != k) {
                    while (d07Var3 != null) {
                        d07 d07Var4 = d07Var3.m;
                        if (d07Var4 == k) {
                            break;
                        }
                        d07Var3 = d07Var4;
                    }
                }
                f07Var.s(d07Var3);
                if (this.Y.e != 4) {
                    C();
                    yqbVar2.h(2);
                }
            } else {
                c94 c94Var = this.r0;
                if (c94Var != null) {
                    c94Var.addSuppressed(e);
                    e = this.r0;
                }
                if (e.d != 1 || f07Var.i == f07Var.f()) {
                    yqbVar = yqbVar2;
                } else {
                    d07 d07Var5 = f07Var.i;
                    while (true) {
                        if (d07Var5 == null) {
                            d07Var5 = f07Var.d();
                            break;
                        }
                        if (d07Var5.g.a.equals(e.r)) {
                            break;
                        }
                        d07Var5 = d07Var5.m;
                    }
                    while (true) {
                        d07Var = f07Var.i;
                        if (d07Var == d07Var5) {
                            break;
                        }
                        f07Var.a();
                    }
                    k7f.k(d07Var);
                    E(message.what);
                    e07 e07Var = d07Var.g;
                    z57 z57Var2 = e07Var.a;
                    long j = e07Var.b;
                    yqbVar = yqbVar2;
                    this.Y = x(z57Var2, j, e07Var.d, j, true, 0);
                }
                if (e.s && (this.r0 == null || (i2 = e.a) == 5004 || i2 == 5003)) {
                    jqd.g("ExoPlayerImplInternal", "Recoverable renderer error", e);
                    if (this.r0 == null) {
                        this.r0 = e;
                    }
                    xqb c = yqbVar.c(25, e);
                    Handler handler = yqbVar.a;
                    Message message2 = c.a;
                    message2.getClass();
                    handler.sendMessageAtFrontOfQueue(message2);
                    c.a();
                } else {
                    jqd.d("ExoPlayerImplInternal", "Playback error", e);
                    v0(true, false);
                    this.Y = this.Y.f(e);
                }
            }
        } catch (fa3 e2) {
            s(e2, e2.a);
        } catch (hu3 e3) {
            s(e3, e3.a);
        } catch (IOException e4) {
            s(e4, 2000);
        } catch (RuntimeException e5) {
            c94 c94Var2 = new c94(2, e5, ((e5 instanceof IllegalStateException) || (e5 instanceof IllegalArgumentException)) ? 1004 : 1000);
            jqd.d("ExoPlayerImplInternal", "Playback error", c94Var2);
            v0(true, false);
            this.Y = this.Y.f(c94Var2);
        } catch (ti0 e6) {
            s(e6, 1002);
        } catch (v68 e7) {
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
        ho8 ho8Var;
        long j3;
        boolean z4;
        boolean z5;
        long j4;
        boolean z6;
        boolean z7;
        ho8 ho8Var2;
        int i2;
        byte b;
        long j5;
        e07 e;
        d07 d07Var;
        long j6;
        int i3;
        d07 d;
        d07 d2;
        byte b2;
        qj9[] qj9VarArr;
        f07 f07Var;
        boolean z8;
        d07 d07Var2;
        d07 d07Var3;
        int i4;
        d07 a;
        boolean z9;
        byte b3;
        int i5;
        int i6;
        int i7;
        boolean z10;
        d07[] d07VarArr;
        byte b4;
        d07 d07Var4;
        byte b5;
        byte b6;
        d07 c;
        d07 d07Var5;
        boolean z11;
        jcc jccVar;
        long j7;
        boolean z12;
        this.F.getClass();
        long uptimeMillis = SystemClock.uptimeMillis();
        this.h.g(2);
        ho8 ho8Var3 = this.Y;
        int i8 = ho8Var3.e;
        if (i8 == 1 || i8 == 4) {
            return;
        }
        int i9 = 0;
        if (ho8Var3.a.p() || !this.I.l) {
            j = uptimeMillis;
            i = 5;
        } else {
            this.H.r(this.n0);
            f07 f07Var2 = this.H;
            d07 d07Var6 = f07Var2.l;
            if (d07Var6 == null || (!d07Var6.g.i && d07Var6.g() && f07Var2.l.g.e != -9223372036854775807L && f07Var2.n < 100)) {
                f07 f07Var3 = this.H;
                long j8 = this.n0;
                ho8 ho8Var4 = this.Y;
                j5 = -9223372036854775807L;
                d07 d07Var7 = f07Var3.l;
                if (d07Var7 == null) {
                    j = uptimeMillis;
                    e = f07Var3.h(ho8Var4.a, ho8Var4.b, ho8Var4.c, ho8Var4.s, -9223372036854775807L);
                } else {
                    j = uptimeMillis;
                    e = f07Var3.e(ho8Var4.a, d07Var7, j8);
                }
                if (e != null) {
                    f07 f07Var4 = this.H;
                    d07 d07Var8 = f07Var4.l;
                    long j9 = d07Var8 == null ? 1000000000000L : (d07Var8.p + d07Var8.g.e) - e.b;
                    int i10 = 0;
                    while (true) {
                        if (i10 >= f07Var4.q.size()) {
                            d07Var = null;
                            break;
                        }
                        e07 e07Var = ((d07) f07Var4.q.get(i10)).g;
                        long j10 = e07Var.e;
                        long j11 = e.e;
                        if ((j10 == -9223372036854775807L || j10 == j11) && e07Var.b == e.b && e07Var.a.equals(e.a)) {
                            d07Var = (d07) f07Var4.q.remove(i10);
                            break;
                        }
                        i10++;
                    }
                    if (d07Var == null) {
                        aa4 aa4Var = (aa4) f07Var4.e.b;
                        ei0[] ei0VarArr = aa4Var.b;
                        hg3 hg3Var = aa4Var.d;
                        af3 af3Var = aa4Var.f;
                        cp8 cp8Var = aa4Var.L;
                        af3Var.getClass();
                        v37 v37Var = new v37(af3Var, cp8Var);
                        m67 m67Var = aa4Var.I;
                        jcc jccVar2 = aa4Var.e;
                        aa4Var.t0.getClass();
                        d07Var = new d07(ei0VarArr, j9, hg3Var, v37Var, m67Var, e, jccVar2);
                    } else {
                        d07Var.g = e;
                        d07Var.p = j9;
                    }
                    d07 d07Var9 = f07Var4.l;
                    if (d07Var9 == null) {
                        f07Var4.i = d07Var;
                        Arrays.fill(f07Var4.j, d07Var);
                        Arrays.fill(f07Var4.k, d07Var);
                    } else if (d07Var != d07Var9.m) {
                        d07Var9.b();
                        d07Var9.m = d07Var;
                        d07Var9.c();
                    }
                    f07Var4.o = null;
                    f07Var4.l = d07Var;
                    f07Var4.n++;
                    f07Var4.q();
                    if (!d07Var.d) {
                        long j12 = e.b;
                        d07Var.d = true;
                        d07Var.a.q(this, j12);
                    } else if (d07Var.e) {
                        this.h.c(8, d07Var.a).b();
                    }
                    if (this.H.i == d07Var) {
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
            f07 f07Var5 = this.H;
            long j13 = 10000000;
            if (!this.c0 && this.P && !this.v0 && !f() && (c = f07Var5.c()) != null && c == f07Var5.d() && (d07Var5 = c.m) != null && (z11 = d07Var5.e)) {
                k7f.p(z11);
                if (((long) ((d07Var5.e() - this.n0) / this.y.e().a)) > 10000000) {
                    j6 = 10000000;
                    i3 = 0;
                } else {
                    int i11 = 0;
                    while (true) {
                        d07[] d07VarArr2 = f07Var5.k;
                        if (i11 >= d07VarArr2.length) {
                            break;
                        }
                        d07 d07Var10 = d07VarArr2[i11];
                        d07Var10.getClass();
                        d07VarArr2[i11] = d07Var10.m;
                        f07Var5.q();
                        i11++;
                    }
                    qj9[] qj9VarArr2 = this.a;
                    i9 = 0;
                    d07 c2 = f07Var5.c();
                    if (c2 != null) {
                        jcc jccVar3 = c2.o;
                        boolean z13 = false;
                        while (i9 < qj9VarArr2.length) {
                            if (jccVar3.q(i9)) {
                                qj9 qj9Var = qj9VarArr2[i9];
                                if (qj9Var.c == null || qj9Var.g()) {
                                    jccVar = jccVar3;
                                    j7 = j13;
                                    z12 = false;
                                } else {
                                    qj9 qj9Var2 = qj9VarArr2[i9];
                                    k7f.p(!qj9Var2.g());
                                    if (qj9.k(qj9Var2.a)) {
                                        qj9Var2.d = (byte) 4;
                                    } else {
                                        ei0 ei0Var = qj9Var2.c;
                                        if (ei0Var != null && ei0Var.n != 0) {
                                            qj9Var2.d = (byte) 5;
                                        } else if (qj9Var2.d == 0) {
                                            qj9Var2.d = (byte) 2;
                                        } else {
                                            qj9Var2.d = (byte) 3;
                                        }
                                    }
                                    jccVar = jccVar3;
                                    j7 = j13;
                                    z12 = false;
                                    j(c2, i9, false, c2.e());
                                }
                            } else {
                                jccVar = jccVar3;
                                j7 = j13;
                                z12 = z13;
                            }
                            i9++;
                            z13 = z12;
                            jccVar3 = jccVar;
                            j13 = j7;
                        }
                        j6 = j13;
                        boolean z14 = z13;
                        i3 = z14;
                        if (f()) {
                            this.u0 = c2.a.p();
                            i3 = z14;
                            if (!c2.g()) {
                                f07Var5.s(c2);
                                t(z14);
                                C();
                                i3 = z14;
                            }
                        }
                    }
                }
                boolean z15 = this.P;
                qj9[] qj9VarArr3 = this.a;
                f07 f07Var6 = this.H;
                d = f07Var6.d();
                if (d != null) {
                    if (d.m != null && !this.c0) {
                        d07 d3 = f07Var6.d();
                        if (d3.e) {
                            qj9[] qj9VarArr4 = this.a;
                            int length = qj9VarArr4.length;
                            int i12 = i3;
                            while (true) {
                                if (i12 < length) {
                                    qj9 qj9Var3 = qj9VarArr4[i12];
                                    if (!qj9Var3.e(d3, qj9Var3.a) || !qj9Var3.e(d3, qj9Var3.c)) {
                                        break;
                                    } else {
                                        i12++;
                                    }
                                } else if (!f() || f07Var6.c() != f07Var6.d()) {
                                    d07 d07Var11 = d.m;
                                    if (d07Var11.e || this.n0 >= d07Var11.e()) {
                                        boolean z16 = d.m.e;
                                        if (z16) {
                                            k7f.p(z16);
                                        }
                                        jcc jccVar4 = d.o;
                                        int i13 = i3;
                                        while (true) {
                                            d07VarArr = f07Var6.j;
                                            if (i13 >= d07VarArr.length) {
                                                break;
                                            }
                                            d07[] d07VarArr3 = f07Var6.k;
                                            d07 d07Var12 = d07VarArr3[i13];
                                            d07 d07Var13 = d07VarArr[i13];
                                            if (d07Var12 == d07Var13) {
                                                d07Var13.getClass();
                                                d07VarArr3[i13] = d07Var13.m;
                                            }
                                            d07 d07Var14 = d07VarArr[i13];
                                            d07Var14.getClass();
                                            d07VarArr[i13] = d07Var14.m;
                                            f07Var6.q();
                                            d07VarArr[i13].getClass();
                                            i13++;
                                        }
                                        d07 d07Var15 = d07VarArr[i3];
                                        d07Var15.getClass();
                                        jcc jccVar5 = d07Var15.o;
                                        h2c h2cVar = this.Y.a;
                                        long j14 = j5;
                                        C0(h2cVar, d07Var15.g.a, h2cVar, d.g.a, -9223372036854775807L, false);
                                        if (d07Var15.e && ((z15 && this.u0 != j14) || d07Var15.a.p() != j14)) {
                                            this.u0 = j14;
                                            boolean z17 = z15 && !this.v0;
                                            if (z17) {
                                                int i14 = 0;
                                                while (true) {
                                                    if (i14 >= qj9VarArr3.length) {
                                                        break;
                                                    }
                                                    boolean q = jccVar5.q(i14);
                                                    ca4[] ca4VarArr = (ca4[]) jccVar5.d;
                                                    if (q && qj9VarArr3[i14].a.b != -2 && !tm7.a(ca4VarArr[i14].n().t, ca4VarArr[i14].n().l) && !qj9VarArr3[i14].g()) {
                                                        z17 = false;
                                                        break;
                                                    }
                                                    i14++;
                                                }
                                            }
                                            if (!z17) {
                                                long e2 = d07Var15.e();
                                                int length2 = qj9VarArr3.length;
                                                int i15 = 0;
                                                while (i15 < length2) {
                                                    qj9 qj9Var4 = qj9VarArr3[i15];
                                                    ei0 ei0Var2 = qj9Var4.c;
                                                    ei0 ei0Var3 = qj9Var4.a;
                                                    if (qj9.k(ei0Var3) && (b6 = qj9Var4.d) != 5 && b6 != 2) {
                                                        qj9.o(ei0Var3, e2);
                                                    }
                                                    if (ei0Var2 == null || ei0Var2.n == 0 || (b5 = qj9Var4.d) == 4 || b5 == 3) {
                                                        d07Var4 = d07Var15;
                                                    } else {
                                                        d07Var4 = d07Var15;
                                                        qj9.o(ei0Var2, e2);
                                                    }
                                                    i15++;
                                                    d07Var15 = d07Var4;
                                                }
                                                d07 d07Var16 = d07Var15;
                                                if (!d07Var16.g()) {
                                                    f07Var6.s(d07Var16);
                                                    t(false);
                                                    C();
                                                }
                                            }
                                        }
                                        for (qj9 qj9Var5 : qj9VarArr3) {
                                            long e3 = d07Var15.e();
                                            ei0 ei0Var4 = qj9Var5.a;
                                            int i16 = qj9Var5.b;
                                            boolean q2 = jccVar4.q(i16);
                                            boolean q3 = jccVar5.q(i16);
                                            ei0 ei0Var5 = qj9Var5.c;
                                            if (ei0Var5 == null || (b4 = qj9Var5.d) == 4 || b4 == 3 || (b4 == 0 && qj9.k(ei0Var4))) {
                                                ei0Var5 = ei0Var4;
                                            }
                                            if (q2 && !ei0Var5.E) {
                                                boolean z18 = ei0Var4.b == -2;
                                                pj9 pj9Var = ((pj9[]) jccVar4.c)[i16];
                                                pj9 pj9Var2 = ((pj9[]) jccVar5.c)[i16];
                                                if (!q3 || !Objects.equals(pj9Var2, pj9Var) || z18 || qj9Var5.g()) {
                                                    qj9.o(ei0Var5, e3);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else if (d.g.i || this.c0) {
                        for (qj9 qj9Var6 : qj9VarArr3) {
                            if (qj9Var6.i(d)) {
                                ei0 d4 = qj9Var6.d(d);
                                d4.getClass();
                                if (d4.m()) {
                                    long j15 = d.g.e;
                                    long j16 = (j15 == j5 || j15 == Long.MIN_VALUE) ? j5 : j15 + d.p;
                                    ei0 d5 = qj9Var6.d(d);
                                    d5.getClass();
                                    qj9.o(d5, j16);
                                }
                            }
                        }
                    }
                }
                f07 f07Var7 = this.H;
                d2 = f07Var7.d();
                if (d2 != null && f07Var7.i != d2) {
                    for (i7 = 0; i7 < this.a.length; i7++) {
                        if (!d2.h[i7]) {
                            d07 d6 = f07Var7.d();
                            jcc jccVar6 = d6.o;
                            qj9[] qj9VarArr5 = this.a;
                            boolean z19 = true;
                            for (qj9 qj9Var7 : qj9VarArr5) {
                                int c3 = qj9Var7.c();
                                bf3 bf3Var = this.y;
                                int m = qj9Var7.m(qj9Var7.a, d6, jccVar6, bf3Var);
                                int m2 = qj9Var7.m(qj9Var7.c, d6, jccVar6, bf3Var);
                                if (m == 1) {
                                    m = m2;
                                }
                                if ((m & 2) != 0 && (z10 = this.k0) && z10) {
                                    this.k0 = false;
                                    if (this.Y.p) {
                                        this.h.h(2);
                                    }
                                }
                                this.l0 -= c3 - qj9Var7.c();
                                z19 &= (m & 1) != 0;
                            }
                            if (z19) {
                                for (int i17 = 0; i17 < qj9VarArr5.length; i17++) {
                                    if (jccVar6.q(i17) && !qj9VarArr5[i17].i(d6)) {
                                        j(d6, i17, false, d6.e());
                                    }
                                }
                            }
                            b2 = 3;
                            if (z19) {
                                a0(f07Var7.d());
                            }
                            qj9VarArr = this.a;
                            f07Var = this.H;
                            z8 = false;
                            loop9: while (s0() && !this.c0 && (d07Var2 = f07Var.i) != null && (d07Var3 = d07Var2.m) != null && this.n0 >= d07Var3.e()) {
                                for (i4 = 0; i4 < this.a.length; i4++) {
                                    if (!d07Var3.h[i4]) {
                                        break loop9;
                                    }
                                }
                                if (z8) {
                                    E(-1);
                                }
                                this.v0 = false;
                                a = f07Var.a();
                                a.getClass();
                                if (this.Y.b.a.equals(a.g.a.a)) {
                                    z57 z57Var = this.Y.b;
                                    if (z57Var.b == -1) {
                                        z57 z57Var2 = a.g.a;
                                        if (z57Var2.b == -1 && z57Var.e != z57Var2.e) {
                                            z9 = true;
                                            e07 e07Var2 = a.g;
                                            z57 z57Var3 = e07Var2.a;
                                            boolean z20 = z9;
                                            long j17 = e07Var2.b;
                                            b3 = b2;
                                            this.Y = x(z57Var3, j17, e07Var2.d, j17, !z20, 0);
                                            P();
                                            B0();
                                            for (i5 = 0; i5 < qj9VarArr.length; i5++) {
                                                if ((!this.P ? false : this.a[i5].g()) && a == f07Var.k[i5]) {
                                                    qj9 qj9Var8 = qj9VarArr[i5];
                                                    byte b7 = qj9Var8.d;
                                                    if (b7 == 4 || b7 == 5) {
                                                        boolean z21 = b7 == 5;
                                                        ei0 ei0Var6 = qj9Var8.a;
                                                        ei0 ei0Var7 = qj9Var8.c;
                                                        if (z21) {
                                                            ei0Var7.getClass();
                                                            ei0Var7.d(17, ei0Var6);
                                                        } else {
                                                            ei0Var7.getClass();
                                                            ei0Var6.d(17, ei0Var7);
                                                        }
                                                        qj9Var8.d = qj9Var8.d == 5 ? (byte) 0 : (byte) 1;
                                                    } else if (b7 == 2) {
                                                        qj9Var8.d = (byte) 0;
                                                    } else if (b7 == b3) {
                                                        qj9Var8.d = (byte) 1;
                                                    }
                                                }
                                            }
                                            if (this.Y.e == b3) {
                                                u0();
                                            }
                                            jcc jccVar7 = f07Var.i.o;
                                            for (i6 = 0; i6 < qj9VarArr.length; i6++) {
                                                if (jccVar7.q(i6)) {
                                                    qj9 qj9Var9 = qj9VarArr[i6];
                                                    ei0 ei0Var8 = qj9Var9.c;
                                                    ei0 ei0Var9 = qj9Var9.a;
                                                    if (qj9.k(ei0Var9)) {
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
                                e07 e07Var22 = a.g;
                                z57 z57Var32 = e07Var22.a;
                                boolean z202 = z9;
                                long j172 = e07Var22.b;
                                b3 = b2;
                                this.Y = x(z57Var32, j172, e07Var22.d, j172, !z202, 0);
                                P();
                                B0();
                                while (i5 < qj9VarArr.length) {
                                }
                                if (this.Y.e == b3) {
                                }
                                jcc jccVar72 = f07Var.i.o;
                                while (i6 < qj9VarArr.length) {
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
                qj9VarArr = this.a;
                f07Var = this.H;
                z8 = false;
                loop9: while (s0()) {
                    while (i4 < this.a.length) {
                    }
                    if (z8) {
                    }
                    this.v0 = false;
                    a = f07Var.a();
                    a.getClass();
                    if (this.Y.b.a.equals(a.g.a.a)) {
                    }
                    z9 = false;
                    e07 e07Var222 = a.g;
                    z57 z57Var322 = e07Var222.a;
                    boolean z2022 = z9;
                    long j1722 = e07Var222.b;
                    b3 = b2;
                    this.Y = x(z57Var322, j1722, e07Var222.d, j1722, !z2022, 0);
                    P();
                    B0();
                    while (i5 < qj9VarArr.length) {
                    }
                    if (this.Y.e == b3) {
                    }
                    jcc jccVar722 = f07Var.i.o;
                    while (i6 < qj9VarArr.length) {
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
            qj9[] qj9VarArr32 = this.a;
            f07 f07Var62 = this.H;
            d = f07Var62.d();
            if (d != null) {
            }
            f07 f07Var72 = this.H;
            d2 = f07Var72.d();
            if (d2 != null) {
                while (i7 < this.a.length) {
                }
            }
            b2 = 3;
            qj9VarArr = this.a;
            f07Var = this.H;
            z8 = false;
            loop9: while (s0()) {
            }
            i = 5;
            this.t0.getClass();
        }
        d07 d07Var17 = this.H.i;
        long j18 = j;
        if (d07Var17 == null) {
            U(j18);
            return;
        }
        Trace.beginSection("doSomeWork");
        B0();
        if (d07Var17.e) {
            this.F.getClass();
            this.o0 = nmc.T(SystemClock.elapsedRealtime());
            d07Var17.a.n(this.Y.s - this.x);
            int i18 = 0;
            boolean z22 = false;
            z = true;
            z2 = true;
            while (true) {
                qj9[] qj9VarArr6 = this.a;
                if (i18 >= qj9VarArr6.length) {
                    break;
                }
                qj9 qj9Var10 = qj9VarArr6[i18];
                if (qj9Var10.c() == 0) {
                    G(i18, false);
                } else {
                    long j19 = this.n0;
                    long j20 = this.o0;
                    ei0 ei0Var10 = qj9Var10.c;
                    ei0 ei0Var11 = qj9Var10.a;
                    if (qj9.k(ei0Var11)) {
                        ei0Var11.B(j19, j20);
                    }
                    if (ei0Var10 != null && ei0Var10.n != 0) {
                        ei0Var10.B(j19, j20);
                    }
                    boolean z23 = z2 && qj9Var10.f();
                    boolean z24 = (this.V && qj9Var10.j() && ((b = qj9Var10.a.b) == 2 || b == 4) && !qj9Var10.f()) ? true : z22;
                    ei0 d7 = qj9Var10.d(d07Var17);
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
            d07Var17.a.k();
            z = true;
            z2 = true;
        }
        long j21 = d07Var17.g.e;
        if (z2 && d07Var17.e) {
            j2 = -9223372036854775807L;
            if (j21 == -9223372036854775807L || j21 <= this.Y.s) {
                z3 = true;
                if (z3 && this.c0) {
                    this.c0 = false;
                    int i19 = this.Y.n;
                    this.Z.a(0);
                    A0(this.Q.c(this.Y.e, false), i19, i, false);
                }
                if (z3 || !d07Var17.g.i) {
                    ho8Var = this.Y;
                    if (ho8Var.e != 2) {
                        f07 f07Var8 = this.H;
                        if (this.l0 == 0) {
                            z6 = B();
                            j3 = j2;
                        } else {
                            if (z) {
                                if (ho8Var.g) {
                                    d07 d07Var18 = f07Var8.i;
                                    long j22 = t0(ho8Var.a, d07Var18.g.a) ? this.J.h : j2;
                                    d07 d07Var19 = f07Var8.l;
                                    boolean z26 = d07Var19.g() && d07Var19.g.i;
                                    boolean z27 = d07Var19.g.a.c() && !d07Var19.e;
                                    if (!z26 && !z27) {
                                        long o = o(d07Var19.d());
                                        af3 af3Var2 = this.f;
                                        cp8 cp8Var2 = this.L;
                                        h2c h2cVar2 = this.Y.a;
                                        z57 z57Var4 = d07Var18.g.a;
                                        float f = this.y.e().a;
                                        j3 = j2;
                                        boolean z28 = this.Y.l;
                                        boolean z29 = this.d0;
                                        af3Var2.getClass();
                                        long j23 = j22;
                                        fz6 fz6Var = h2cVar2.m(h2cVar2.g(z57Var4.a, af3Var2.b).c, af3Var2.a, 0L).b.b;
                                        if (fz6Var != null) {
                                            String scheme = fz6Var.a.getScheme();
                                            if (TextUtils.isEmpty(scheme) || af3.q.contains(scheme)) {
                                                z5 = true;
                                                long H = nmc.H(o, f);
                                                j4 = !z29 ? z5 ? af3Var2.k : af3Var2.j : z5 ? af3Var2.i : af3Var2.h;
                                                if (j23 != j3) {
                                                    j4 = Math.min(j23 / 2, j4);
                                                }
                                                if (j4 > 0 && H < j4) {
                                                    if (!(!z5 ? af3Var2.l : false)) {
                                                        int b8 = af3Var2.b(cp8Var2);
                                                        ze3 ze3Var = (ze3) af3Var2.o.get(cp8Var2);
                                                        ze3Var.getClass();
                                                    }
                                                }
                                                z6 = true;
                                            }
                                        }
                                        z5 = false;
                                        long H2 = nmc.H(o, f);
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
                                        qj9[] qj9VarArr7 = this.a;
                                        if (i20 >= qj9VarArr7.length) {
                                            break;
                                        }
                                        if (qj9VarArr7[i20].i(d07Var17)) {
                                            F(i20);
                                        }
                                        i20++;
                                    }
                                    ho8 ho8Var5 = this.Y;
                                    if (!ho8Var5.g && ho8Var5.r < 500000 && y(this.H.l) && s0()) {
                                        long j24 = this.s0;
                                        wqb wqbVar = this.F;
                                        if (j24 == -9223372036854775807L) {
                                            wqbVar.getClass();
                                            this.s0 = SystemClock.elapsedRealtime();
                                        } else {
                                            wqbVar.getClass();
                                            if (SystemClock.elapsedRealtime() - this.s0 >= 4000) {
                                                throw new aob(0, 4000);
                                            }
                                        }
                                        boolean z30 = (s0() || this.Y.e != 3) ? false : z4;
                                        z7 = (!this.k0 && this.j0 && z30) ? z4 : false;
                                        ho8Var2 = this.Y;
                                        if (ho8Var2.p != z7) {
                                            ho8Var2 = ho8Var2.i(z7);
                                            this.Y = ho8Var2;
                                        }
                                        this.j0 = false;
                                        if (!z7 && (i2 = ho8Var2.e) != 4 && (z30 || i2 == 2 || (i2 == 3 && this.l0 != 0))) {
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
                                ho8Var2 = this.Y;
                                if (ho8Var2.p != z7) {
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
                            for (d07 d07Var20 = this.H.i; d07Var20 != null; d07Var20 = d07Var20.m) {
                                for (ca4 ca4Var : (ca4[]) d07Var20.o.d) {
                                    if (ca4Var != null) {
                                        ca4Var.t();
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
                    ho8Var2 = this.Y;
                    if (ho8Var2.p != z7) {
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
                ho8Var2 = this.Y;
                if (ho8Var2.p != z7) {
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
        ho8Var = this.Y;
        if (ho8Var.e != 2) {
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
        ho8Var2 = this.Y;
        if (ho8Var2.p != z7) {
        }
        this.j0 = false;
        if (!z7) {
        }
        Trace.endSection();
    }

    public final void i0(e94 e94Var) {
        this.t0 = e94Var;
        h2c h2cVar = this.Y.a;
        f07 f07Var = this.H;
        f07Var.getClass();
        e94Var.getClass();
        if (f07Var.q.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < f07Var.q.size(); i++) {
            ((d07) f07Var.q.get(i)).i();
        }
        f07Var.q = arrayList;
        f07Var.m = null;
        f07Var.p();
    }

    public final void j(d07 d07Var, int i, boolean z, long j) {
        qj9 qj9Var = this.a[i];
        boolean j2 = qj9Var.j();
        ei0 ei0Var = qj9Var.a;
        if (j2) {
            return;
        }
        boolean z2 = d07Var == this.H.i;
        jcc jccVar = d07Var.o;
        pj9 pj9Var = ((pj9[]) jccVar.c)[i];
        ca4 ca4Var = ((ca4[]) jccVar.d)[i];
        boolean z3 = s0() && this.Y.e == 3;
        boolean z4 = !z && z3;
        this.l0++;
        x1a x1aVar = d07Var.c[i];
        long j3 = d07Var.p;
        z57 z57Var = d07Var.g.a;
        ei0 ei0Var2 = qj9Var.c;
        int length = ca4Var != null ? ca4Var.length() : 0;
        hs4[] hs4VarArr = new hs4[length];
        for (int i2 = 0; i2 < length; i2++) {
            ca4Var.getClass();
            hs4VarArr[i2] = ca4Var.i(i2);
        }
        byte b = qj9Var.d;
        bf3 bf3Var = this.y;
        if (b == 0 || b == 2 || b == 5) {
            qj9Var.e = true;
            k7f.p(ei0Var.n == 0);
            ei0Var.d = pj9Var;
            ei0Var.H = z57Var;
            ei0Var.n = (byte) 1;
            ei0Var.r(z4, z2);
            ei0Var.C(hs4VarArr, x1aVar, j, j3, z57Var);
            ei0Var.D(j, z4, true);
            bf3Var.i(ei0Var);
        } else {
            qj9Var.f = true;
            ei0Var2.getClass();
            k7f.p(ei0Var2.n == 0);
            ei0Var2.d = pj9Var;
            ei0Var2.H = z57Var;
            ei0Var2.n = (byte) 1;
            ei0Var2.r(z4, z2);
            ei0Var2.C(hs4VarArr, x1aVar, j, j3, z57Var);
            ei0Var2.D(j, z4, true);
            bf3Var.i(ei0Var2);
        }
        u94 u94Var = new u94(this);
        ei0 d = qj9Var.d(d07Var);
        d.getClass();
        d.d(11, u94Var);
        if (z3 && z2) {
            qj9Var.p();
        }
    }

    public final void j0(int i) {
        this.g0 = i;
        h2c h2cVar = this.Y.a;
        f07 f07Var = this.H;
        f07Var.g = i;
        int w = f07Var.w(h2cVar);
        if ((w & 1) != 0) {
            V(true);
        } else if ((w & 2) != 0) {
            g();
        }
        t(false);
    }

    public final void k(long j, boolean[] zArr) {
        qj9[] qj9VarArr;
        aa4 aa4Var;
        long j2;
        k7f.p(!z());
        d07 d = this.H.d();
        jcc jccVar = d.o;
        int i = 0;
        while (true) {
            qj9VarArr = this.a;
            if (i >= qj9VarArr.length) {
                break;
            }
            if (!jccVar.q(i)) {
                qj9VarArr[i].n();
            }
            i++;
        }
        int i2 = 0;
        while (i2 < qj9VarArr.length) {
            if (!jccVar.q(i2) || qj9VarArr[i2].i(d)) {
                aa4Var = this;
                j2 = j;
            } else {
                aa4Var = this;
                j2 = j;
                aa4Var.j(d, i2, zArr[i2], j2);
            }
            i2++;
            this = aa4Var;
            j = j2;
        }
    }

    public final void k0(boolean z) {
        if (!z) {
            z94 z94Var = this.W;
            yqb yqbVar = this.h;
            if (z94Var != null && this.V && !yqbVar.a.hasMessages(37)) {
                this.X++;
            }
            int i = this.X;
            if (i > 0) {
                this.O.e(new f33((Object) this, i, (byte) 8));
            }
            this.X = 0;
            this.V = false;
            yqbVar.g(37);
            z94 z94Var2 = this.W;
            if (z94Var2 != null) {
                W(z94Var2);
                this.W = null;
                this.V = false;
            }
        }
        this.U = z;
        e();
    }

    public final long l(h2c h2cVar, Object obj, long j) {
        e2c e2cVar = this.w;
        int i = h2cVar.g(obj, e2cVar).c;
        g2c g2cVar = this.s;
        h2cVar.n(i, g2cVar);
        if (g2cVar.e != -9223372036854775807L && g2cVar.a() && g2cVar.h) {
            return nmc.T(nmc.E(g2cVar.f) - g2cVar.e) - (j + e2cVar.e);
        }
        return -9223372036854775807L;
    }

    public final void l0(c4a c4aVar) {
        this.T = c4aVar;
        e();
    }

    public final Pair m(h2c h2cVar) {
        long j = 0;
        if (h2cVar.p()) {
            return Pair.create(ho8.u, 0L);
        }
        int a = h2cVar.a(this.h0);
        Pair i = h2cVar.i(this.s, this.w, a, -9223372036854775807L);
        z57 u = this.H.u(this.Y, h2cVar, i.first, 0L, true, false);
        long longValue = ((Long) i.second).longValue();
        if (u.c()) {
            Object obj = u.a;
            e2c e2cVar = this.w;
            h2cVar.g(obj, e2cVar);
            if (u.c == e2cVar.e(u.b)) {
                ha haVar = ha.c;
            }
        } else {
            j = longValue;
        }
        return Pair.create(u, Long.valueOf(j));
    }

    public final void m0(boolean z) {
        this.h0 = z;
        h2c h2cVar = this.Y.a;
        f07 f07Var = this.H;
        f07Var.h = z;
        int w = f07Var.w(h2cVar);
        if ((w & 1) != 0) {
            V(true);
        } else if ((w & 2) != 0) {
            g();
        }
        t(false);
    }

    public final long n(d07 d07Var, int i) {
        if (d07Var == null) {
            return 0L;
        }
        if (d07Var.e) {
            qj9[] qj9VarArr = this.a;
            if (qj9VarArr[i].i(d07Var)) {
                ei0 d = qj9VarArr[i].d(d07Var);
                Objects.requireNonNull(d);
                return d.y;
            }
        }
        return d07Var.p;
    }

    public final void n0(zta ztaVar) {
        this.Z.a(1);
        m67 m67Var = this.I;
        int size = m67Var.c.size();
        if (ztaVar.c() != size) {
            ztaVar = ztaVar.a().b(0, size);
        }
        m67Var.k = ztaVar;
        u(m67Var.b(), false);
    }

    public final long o(long j) {
        d07 d07Var = this.H.l;
        if (d07Var == null) {
            return 0L;
        }
        return Math.max(0L, j - (this.n0 - d07Var.p));
    }

    public final void o0(int i) {
        ho8 ho8Var = this.Y;
        if (ho8Var.e != i) {
            if (i != 2) {
                this.s0 = -9223372036854775807L;
            }
            if (i != 3 && ho8Var.p) {
                ho8Var = ho8Var.i(false);
                this.Y = ho8Var;
            }
            this.Y = ho8Var.h(i);
        }
    }

    public final void p(int i) {
        ho8 ho8Var = this.Y;
        A0(i, ho8Var.n, ho8Var.m, ho8Var.l);
    }

    public final void p0(bpc bpcVar) {
        for (qj9 qj9Var : this.a) {
            ei0 ei0Var = qj9Var.a;
            byte b = ei0Var.b;
            if (b == 2 || b == 4) {
                ei0Var.d(7, bpcVar);
                ei0 ei0Var2 = qj9Var.c;
                if (ei0Var2 != null) {
                    ei0Var2.d(7, bpcVar);
                }
            }
        }
    }

    public final void q() {
        r0(this.w0);
    }

    public final void q0(Object obj, eu2 eu2Var) {
        for (qj9 qj9Var : this.a) {
            ei0 ei0Var = qj9Var.a;
            if (ei0Var.b == 2) {
                byte b = qj9Var.d;
                if (b == 5 || b == 3 || b == 1) {
                    ei0 ei0Var2 = qj9Var.c;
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

    public final void r(c07 c07Var) {
        f07 f07Var = this.H;
        d07 d07Var = f07Var.l;
        if (d07Var != null && d07Var.a == c07Var) {
            f07Var.r(this.n0);
            C();
            return;
        }
        d07 d07Var2 = f07Var.m;
        if (d07Var2 == null || d07Var2.a != c07Var) {
            return;
        }
        D();
    }

    public final void r0(float f) {
        this.w0 = f;
        float f2 = f * this.Q.g;
        for (qj9 qj9Var : this.a) {
            ei0 ei0Var = qj9Var.a;
            if (ei0Var.b == 1) {
                ei0Var.d(2, Float.valueOf(f2));
                ei0 ei0Var2 = qj9Var.c;
                if (ei0Var2 != null) {
                    ei0Var2.d(2, Float.valueOf(f2));
                }
            }
        }
    }

    public final void s(IOException iOException, int i) {
        c94 c94Var = new c94(0, iOException, i);
        d07 d07Var = this.H.i;
        if (d07Var != null) {
            c94Var = c94Var.a(d07Var.g.a);
        }
        jqd.d("ExoPlayerImplInternal", "Playback error", c94Var);
        v0(false, false);
        this.Y = this.Y.f(c94Var);
    }

    public final boolean s0() {
        ho8 ho8Var = this.Y;
        return ho8Var.l && ho8Var.n == 0;
    }

    public final void t(boolean z) {
        d07 d07Var = this.H.l;
        z57 z57Var = d07Var == null ? this.Y.b : d07Var.g.a;
        boolean equals = this.Y.k.equals(z57Var);
        if (!equals) {
            this.Y = this.Y.c(z57Var);
        }
        ho8 ho8Var = this.Y;
        ho8Var.q = d07Var == null ? ho8Var.s : d07Var.d();
        ho8 ho8Var2 = this.Y;
        ho8Var2.r = o(ho8Var2.q);
        if ((!equals || z) && d07Var != null && d07Var.e) {
            y0(d07Var.g.a, d07Var.o);
        }
    }

    public final boolean t0(h2c h2cVar, z57 z57Var) {
        if (z57Var.c() || h2cVar.p()) {
            return false;
        }
        int i = h2cVar.g(z57Var.a, this.w).c;
        g2c g2cVar = this.s;
        h2cVar.n(i, g2cVar);
        return g2cVar.a() && g2cVar.h && g2cVar.e != -9223372036854775807L;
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
    public final void u(h2c h2cVar, boolean z) {
        f07 f07Var;
        boolean z2;
        z57 z57Var;
        long j;
        h2c h2cVar2;
        g2c g2cVar;
        long j2;
        int i;
        long j3;
        int i2;
        boolean z3;
        boolean z4;
        boolean z5;
        int i3;
        boolean z6;
        ho8 ho8Var;
        e2c e2cVar;
        boolean z7;
        f07 f07Var2;
        long j4;
        h2c h2cVar3;
        long j5;
        long j6;
        int i4;
        h2c h2cVar4;
        y94 y94Var;
        int i5;
        long longValue;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        h2c h2cVar5;
        z57 z57Var2;
        qj9[] qj9VarArr;
        f07 f07Var3;
        boolean z12;
        long j7;
        long j8;
        ho8 ho8Var2 = this.Y;
        z94 z94Var = this.m0;
        f07 f07Var4 = this.H;
        int i6 = this.g0;
        boolean z13 = this.h0;
        g2c g2cVar2 = this.s;
        e2c e2cVar2 = this.w;
        boolean z14 = this.R;
        if (h2cVar.p()) {
            z57 z57Var3 = ho8.u;
            boolean z15 = (z57Var3.equals(ho8Var2.b) && ho8Var2.s == 0) ? false : true;
            h2cVar3 = h2cVar;
            y94Var = new y94(z57Var3, 0L, -9223372036854775807L, false, true, false, z15, z15 && z && !ho8Var2.a.p() && !ho8Var2.a.g(ho8Var2.b.a, e2cVar2).f, 4);
        } else {
            z57 z57Var4 = ho8Var2.b;
            Object obj = z57Var4.a;
            h2c h2cVar6 = ho8Var2.a;
            if (h2cVar6.p() || h2cVar6.g(z57Var4.a, e2cVar2).f) {
                f07Var = f07Var4;
                z2 = true;
            } else {
                f07Var = f07Var4;
                z2 = false;
            }
            long j9 = (ho8Var2.b.c() || z2) ? ho8Var2.c : ho8Var2.s;
            if (z94Var != null) {
                z57Var = z57Var4;
                j = 1;
                h2cVar2 = h2cVar;
                Pair S = S(h2cVar2, z94Var, true, i6, z13, g2cVar2, e2cVar2);
                if (S == null) {
                    i = h2cVar2.a(z13);
                    longValue = j9;
                    z11 = true;
                    z10 = false;
                    z9 = false;
                } else {
                    long j10 = z94Var.c;
                    Object obj2 = S.first;
                    if (j10 == -9223372036854775807L) {
                        i = h2cVar2.g(obj2, e2cVar2).c;
                        longValue = j9;
                        z8 = false;
                    } else {
                        longValue = ((Long) S.second).longValue();
                        obj = obj2;
                        i = -1;
                        z8 = true;
                    }
                    z9 = ho8Var2.e == 4;
                    z10 = z8;
                    z11 = false;
                }
                z4 = z11;
                z5 = z10;
                z3 = z9;
                i2 = -1;
                long j11 = longValue;
                g2cVar = g2cVar2;
                j2 = j11;
            } else {
                z57Var = z57Var4;
                j = 1;
                h2cVar2 = h2cVar;
                if (ho8Var2.a.p()) {
                    i = h2cVar2.a(z13);
                    g2cVar = g2cVar2;
                } else if (h2cVar2.b(obj) == -1) {
                    int T = T(g2cVar2, e2cVar2, i6, z13, obj, ho8Var2.a, h2cVar2);
                    g2cVar = g2cVar2;
                    h2cVar2 = h2cVar2;
                    e2cVar2 = e2cVar2;
                    if (T == -1) {
                        i3 = h2cVar2.a(z13);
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
                    g2cVar = g2cVar2;
                    if (j9 == -9223372036854775807L) {
                        int i7 = h2cVar2.g(obj, e2cVar2).c;
                        obj = obj;
                        i = i7;
                    } else if (z2) {
                        ho8Var2.a.g(z57Var.a, e2cVar2);
                        if (ho8Var2.a.m(e2cVar2.c, g2cVar, 0L).m == ho8Var2.a.b(z57Var.a)) {
                            Pair i8 = h2cVar2.i(g2cVar, e2cVar2, h2cVar2.g(obj, e2cVar2).c, j9 + e2cVar2.e);
                            obj = i8.first;
                            j3 = ((Long) i8.second).longValue();
                        } else if (h2cVar2.g(obj, e2cVar2).d != -9223372036854775807L) {
                            j3 = nmc.j(j9, 0L, e2cVar2.d - 1);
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
                Pair i9 = h2cVar2.i(g2cVar, e2cVar2, i, -9223372036854775807L);
                obj = i9.first;
                j2 = ((Long) i9.second).longValue();
                ho8Var = ho8Var2;
                e2cVar = e2cVar2;
                z7 = z14;
                f07Var2 = f07Var;
                j4 = -9223372036854775807L;
            } else {
                ho8Var = ho8Var2;
                e2cVar = e2cVar2;
                z7 = z14;
                f07Var2 = f07Var;
                j4 = j2;
            }
            Object obj3 = obj;
            z57 u = f07Var2.u(ho8Var, h2cVar, obj3, j2, z7, z2);
            ho8 ho8Var3 = ho8Var;
            h2cVar3 = h2cVar;
            int i10 = u.e;
            boolean z16 = i10 == i2 || ((i5 = z57Var.e) != i2 && i10 >= i5);
            boolean equals = z57Var.a.equals(obj3);
            boolean z17 = equals && !z57Var.c() && !u.c() && z16;
            if (!z2 && j9 == j4) {
                Object obj4 = z57Var.a;
                int i11 = z57Var.b;
                if (obj4.equals(u.a)) {
                    h2cVar3.g(u.a, e2cVar);
                    if (z57Var.c()) {
                        e2cVar.g(i11);
                    }
                    if (u.c()) {
                        e2cVar.g(u.b);
                    }
                }
            }
            if (z17) {
                u = z57Var;
            }
            if (!u.c()) {
                if (equals && z57Var.c()) {
                    h2cVar3.g(obj3, e2cVar).getClass();
                    fa a = ha.c.a(z57Var.b);
                    a.getClass();
                    long j12 = ho8Var3.c;
                    if (j12 == -9223372036854775807L || 0 > j12) {
                        int i12 = a.a;
                        int i13 = z57Var.c;
                        if (i12 > i13 && a.d[i13] == 2) {
                            long j13 = h2cVar3.g(obj3, e2cVar).d;
                            j5 = j13 != -9223372036854775807L ? Math.min(j13 - j, j2) : j2;
                            j6 = j5;
                        }
                    }
                }
                j5 = j2;
                j6 = j4;
            } else if (u.equals(z57Var)) {
                j6 = j4;
                j5 = ho8Var3.s;
            } else {
                h2cVar3.g(u.a, e2cVar);
                if (u.c == e2cVar.e(u.b)) {
                    ha haVar = ha.c;
                }
                j6 = j4;
                j5 = 0;
            }
            boolean z18 = (u.equals(ho8Var3.b) && j5 == ho8Var3.s) ? false : true;
            int i14 = h2cVar3.b(ho8Var3.b.a) == -1 ? 4 : 3;
            Object obj5 = u.a;
            Object obj6 = ho8Var3.b.a;
            boolean equals2 = obj5.equals(obj6);
            h2c h2cVar7 = obj6;
            if (equals2) {
                h2cVar7 = obj6;
                if (u.b != -1) {
                    h2cVar3.g(u.a, e2cVar).getClass();
                    fa a2 = ha.c.a(u.b);
                    int i15 = u.c;
                    int[] iArr = a2.d;
                    if (i15 < iArr.length) {
                        int i16 = iArr[i15];
                        h2cVar7 = i15;
                    }
                    i4 = 0;
                    h2cVar4 = i15;
                    y94Var = new y94(u, j5, j6, z3, z4, z5, z18, (z18 || !z || ho8Var3.a.p() || ho8Var3.a.g(ho8Var3.b.a, e2cVar).f) ? false : true, i4);
                }
            }
            i4 = i14;
            h2cVar4 = h2cVar7;
            y94Var = new y94(u, j5, j6, z3, z4, z5, z18, (z18 || !z || ho8Var3.a.p() || ho8Var3.a.g(ho8Var3.b.a, e2cVar).f) ? false : true, i4);
        }
        z57 z57Var5 = y94Var.a;
        long j14 = y94Var.b;
        try {
            if (y94Var.e) {
                if (this.Y.e != 1) {
                    o0(4);
                }
                O(false, false, false, true);
            }
            qj9[] qj9VarArr2 = this.a;
            int length = qj9VarArr2.length;
            int i17 = 0;
            h2c h2cVar8 = h2cVar4;
            while (i17 < length) {
                qj9 qj9Var = qj9VarArr2[i17];
                ei0 ei0Var = qj9Var.a;
                boolean equals3 = ei0Var.G.equals(h2cVar3);
                if (equals3 == 0) {
                    ei0Var.G = h2cVar3;
                    ei0Var.J();
                    ei0Var.z();
                }
                ei0 ei0Var2 = qj9Var.c;
                if (ei0Var2 != null && !ei0Var2.G.equals(h2cVar3)) {
                    ei0Var2.G = h2cVar3;
                    ei0Var2.J();
                    ei0Var2.z();
                }
                i17++;
                h2cVar8 = equals3;
            }
            try {
                if (y94Var.g) {
                    h2c h2cVar9 = h2cVar3;
                    if (!h2cVar9.p()) {
                        try {
                            for (d07 d07Var = this.H.i; d07Var != null; d07Var = d07Var.m) {
                                if (d07Var.g.a.equals(z57Var5)) {
                                    d07Var.g = this.H.l(h2cVar9, d07Var.g);
                                }
                            }
                            z57Var2 = z57Var5;
                            try {
                                j14 = X(z57Var2, j14, z(), y94Var.d);
                                ho8 ho8Var4 = this.Y;
                                z57 z57Var6 = z57Var2;
                                C0(h2cVar, z57Var6, ho8Var4.a, ho8Var4.b, !y94Var.f ? j14 : -9223372036854775807L, false);
                                if (!y94Var.g || y94Var.c != this.Y.c) {
                                    long j15 = y94Var.c;
                                    z12 = y94Var.h;
                                    if (z12) {
                                        j7 = this.Y.d;
                                        j8 = j14;
                                    } else {
                                        j8 = j14;
                                        j7 = j8;
                                    }
                                    this.Y = x(z57Var6, j8, j15, j7, z12, y94Var.i);
                                }
                                P();
                                R(h2cVar, this.Y.a);
                                this.Y = this.Y.j(h2cVar);
                                if (!h2cVar.p()) {
                                    this.m0 = null;
                                }
                                t(false);
                                this.h.h(2);
                            } catch (Throwable th) {
                                th = th;
                                j14 = j14;
                                h2cVar5 = h2cVar9;
                                ho8 ho8Var5 = this.Y;
                                h2c h2cVar10 = ho8Var5.a;
                                z57 z57Var7 = ho8Var5.b;
                                z57 z57Var8 = z57Var2;
                                C0(h2cVar5, z57Var8, h2cVar10, z57Var7, !y94Var.f ? j14 : -9223372036854775807L, false);
                                if (!y94Var.g) {
                                }
                                long j16 = y94Var.c;
                                boolean z19 = y94Var.h;
                                this.Y = x(z57Var8, j14, j16, !z19 ? j14 : this.Y.d, z19, y94Var.i);
                                P();
                                R(h2cVar5, this.Y.a);
                                this.Y = this.Y.j(h2cVar5);
                                if (!h2cVar5.p()) {
                                }
                                t(false);
                                this.h.h(2);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            z57Var2 = z57Var5;
                        }
                    }
                } else {
                    try {
                        long[] jArr = new long[this.a.length];
                        int i18 = 0;
                        while (true) {
                            qj9VarArr = this.a;
                            if (i18 >= qj9VarArr.length) {
                                break;
                            }
                            jArr[i18] = n(this.H.j[i18], i18);
                            i18++;
                        }
                        long[] jArr2 = new long[qj9VarArr.length];
                        int i19 = 0;
                        while (true) {
                            int length2 = this.a.length;
                            f07Var3 = this.H;
                            if (i19 >= length2) {
                                break;
                            }
                            jArr2[i19] = n(f07Var3.k[i19], i19);
                            i19++;
                        }
                        int x = f07Var3.x(h2cVar3, this.n0, jArr, jArr2);
                        if ((x & 1) != 0) {
                            V(false);
                        } else if ((x & 2) != 0) {
                            g();
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        h2cVar8 = h2cVar3;
                        h2cVar5 = h2cVar8;
                        z57Var2 = z57Var5;
                        ho8 ho8Var52 = this.Y;
                        h2c h2cVar102 = ho8Var52.a;
                        z57 z57Var72 = ho8Var52.b;
                        z57 z57Var82 = z57Var2;
                        C0(h2cVar5, z57Var82, h2cVar102, z57Var72, !y94Var.f ? j14 : -9223372036854775807L, false);
                        if (!y94Var.g || y94Var.c != this.Y.c) {
                            long j162 = y94Var.c;
                            boolean z192 = y94Var.h;
                            this.Y = x(z57Var82, j14, j162, !z192 ? j14 : this.Y.d, z192, y94Var.i);
                        }
                        P();
                        R(h2cVar5, this.Y.a);
                        this.Y = this.Y.j(h2cVar5);
                        if (!h2cVar5.p()) {
                            this.m0 = null;
                        }
                        t(false);
                        this.h.h(2);
                        throw th;
                    }
                }
                z57Var2 = z57Var5;
                ho8 ho8Var42 = this.Y;
                z57 z57Var62 = z57Var2;
                C0(h2cVar, z57Var62, ho8Var42.a, ho8Var42.b, !y94Var.f ? j14 : -9223372036854775807L, false);
                if (!y94Var.g) {
                }
                long j152 = y94Var.c;
                z12 = y94Var.h;
                if (z12) {
                }
                this.Y = x(z57Var62, j8, j152, j7, z12, y94Var.i);
                P();
                R(h2cVar, this.Y.a);
                this.Y = this.Y.j(h2cVar);
                if (!h2cVar.p()) {
                }
                t(false);
                this.h.h(2);
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Throwable th5) {
            th = th5;
            h2cVar5 = h2cVar3;
        }
    }

    public final void u0() {
        d07 d07Var = this.H.i;
        if (d07Var == null) {
            return;
        }
        jcc jccVar = d07Var.o;
        int i = 0;
        while (true) {
            qj9[] qj9VarArr = this.a;
            if (i >= qj9VarArr.length) {
                return;
            }
            if (jccVar.q(i)) {
                qj9VarArr[i].p();
            }
            i++;
        }
    }

    public final void v(c07 c07Var) {
        d07 d07Var;
        aa4 aa4Var;
        f07 f07Var = this.H;
        d07 d07Var2 = f07Var.l;
        bf3 bf3Var = this.y;
        if (d07Var2 == null || d07Var2.a != c07Var) {
            int i = 0;
            while (true) {
                if (i >= f07Var.q.size()) {
                    d07Var = null;
                    break;
                }
                d07Var = (d07) f07Var.q.get(i);
                if (d07Var.a == c07Var) {
                    break;
                } else {
                    i++;
                }
            }
            if (d07Var != null) {
                k7f.p(!d07Var.e);
                float f = bf3Var.e().a;
                ho8 ho8Var = this.Y;
                d07Var.f(f, ho8Var.a, ho8Var.l);
                d07 d07Var3 = f07Var.m;
                if (d07Var3 == null || d07Var3.a != c07Var) {
                    return;
                }
                D();
                return;
            }
            return;
        }
        d07Var2.getClass();
        if (!d07Var2.e) {
            float f2 = bf3Var.e().a;
            ho8 ho8Var2 = this.Y;
            d07Var2.f(f2, ho8Var2.a, ho8Var2.l);
        }
        y0(d07Var2.g.a, d07Var2.o);
        if (d07Var2 == f07Var.i) {
            Q(d07Var2.g.b, true);
            k7f.p(!z());
            k(f07Var.d().e(), new boolean[this.a.length]);
            a0(d07Var2);
            ho8 ho8Var3 = this.Y;
            z57 z57Var = ho8Var3.b;
            long j = d07Var2.g.b;
            aa4Var = this;
            aa4Var.Y = x(z57Var, j, ho8Var3.c, j, false, 5);
        } else {
            aa4Var = this;
        }
        aa4Var.C();
    }

    public final void v0(boolean z, boolean z2) {
        O(z || !this.i0, false, true, false);
        this.Z.a(z2 ? 1 : 0);
        af3 af3Var = this.f;
        ConcurrentHashMap concurrentHashMap = af3Var.o;
        cp8 cp8Var = this.L;
        ze3 ze3Var = (ze3) concurrentHashMap.get(cp8Var);
        if (ze3Var != null) {
            int i = ze3Var.a - 1;
            ze3Var.a = i;
            if (i == 0) {
                concurrentHashMap.remove(cp8Var);
                af3Var.d();
            }
        }
        this.Q.c(1, this.Y.l);
        o0(1);
    }

    public final void w(io8 io8Var, float f, boolean z, boolean z2) {
        int i;
        if (z) {
            if (z2) {
                this.Z.a(1);
            }
            this.Y = this.Y.g(io8Var);
        }
        float f2 = io8Var.a;
        d07 d07Var = this.H.i;
        while (true) {
            i = 0;
            if (d07Var == null) {
                break;
            }
            ca4[] ca4VarArr = (ca4[]) d07Var.o.d;
            int length = ca4VarArr.length;
            while (i < length) {
                ca4 ca4Var = ca4VarArr[i];
                if (ca4Var != null) {
                    ca4Var.q(f2);
                }
                i++;
            }
            d07Var = d07Var.m;
        }
        qj9[] qj9VarArr = this.a;
        int length2 = qj9VarArr.length;
        while (i < length2) {
            qj9 qj9Var = qj9VarArr[i];
            float f3 = io8Var.a;
            qj9Var.a.E(f, f3);
            ei0 ei0Var = qj9Var.c;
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
        for (qj9 qj9Var : this.a) {
            ei0 ei0Var = qj9Var.c;
            ei0 ei0Var2 = qj9Var.a;
            if (qj9.k(ei0Var2)) {
                qj9.b(ei0Var2);
            }
            if (ei0Var != null && ei0Var.n != 0) {
                qj9.b(ei0Var);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ho8 x(z57 z57Var, long j, long j2, long j3, boolean z, int i) {
        ii9 ii9Var;
        d07 d07Var;
        boolean z2;
        this.q0 = (!this.q0 && j == this.Y.s && z57Var.equals(this.Y.b)) ? false : true;
        P();
        ho8 ho8Var = this.Y;
        acc accVar = ho8Var.h;
        jcc jccVar = ho8Var.i;
        List list = ho8Var.j;
        if (this.I.l) {
            d07 d07Var2 = this.H.i;
            if (d07Var2 == null) {
                accVar = acc.d;
                jccVar = this.e;
            } else {
                accVar = d07Var2.n;
                jccVar = d07Var2.o;
            }
            ca4[] ca4VarArr = (ca4[]) jccVar.d;
            vu5 vu5Var = new vu5(4);
            boolean z3 = false;
            for (ca4 ca4Var : ca4VarArr) {
                if (ca4Var != null) {
                    km7 km7Var = ca4Var.i(0).m;
                    if (km7Var == null) {
                        vu5Var.c(new km7(new im7[0]));
                    } else {
                        vu5Var.c(km7Var);
                        z3 = true;
                    }
                }
            }
            if (z3) {
                ii9Var = vu5Var.f();
            } else {
                wu5 wu5Var = yu5.b;
                ii9Var = ii9.e;
            }
            list = ii9Var;
            if (d07Var2 != null) {
                e07 e07Var = d07Var2.g;
                if (e07Var.d != j2) {
                    d07Var2.g = e07Var.a(j2);
                }
            }
            qj9[] qj9VarArr = this.a;
            if (!z() && (d07Var = this.H.i) != null) {
                jcc jccVar2 = d07Var.o;
                int i2 = 0;
                boolean z4 = false;
                while (true) {
                    if (i2 >= qj9VarArr.length) {
                        z2 = true;
                        break;
                    }
                    if (jccVar2.q(i2)) {
                        if (qj9VarArr[i2].a.b != 1) {
                            z2 = false;
                            break;
                        }
                        if (((pj9[]) jccVar2.c)[i2].a != 0) {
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
        } else if (!z57Var.equals(ho8Var.b)) {
            accVar = acc.d;
            jccVar = this.e;
            wu5 wu5Var2 = yu5.b;
            list = ii9.e;
        }
        jcc jccVar3 = jccVar;
        List list2 = list;
        acc accVar2 = accVar;
        if (z) {
            x94 x94Var = this.Z;
            if (!x94Var.d || x94Var.e == 5) {
                x94Var.a = true;
                x94Var.d = true;
                x94Var.e = i;
            } else {
                k7f.f(i == 5);
            }
        }
        ho8 ho8Var2 = this.Y;
        return ho8Var2.d(z57Var, j, j2, j3, o(ho8Var2.q), accVar2, jccVar3, list2);
    }

    public final void x0() {
        d07 d07Var = this.H.l;
        boolean z = this.f0 || (d07Var != null && d07Var.a.d());
        ho8 ho8Var = this.Y;
        if (z != ho8Var.g) {
            this.Y = ho8Var.b(z);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c0 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y0(z57 z57Var, jcc jccVar) {
        boolean z;
        int length;
        int i;
        d07 d07Var = this.H.l;
        d07Var.getClass();
        o(d07Var.d());
        if (t0(this.Y.a, d07Var.g.a)) {
            long j = this.J.h;
        }
        h2c h2cVar = this.Y.a;
        float f = this.y.e().a;
        boolean z2 = this.Y.l;
        ca4[] ca4VarArr = (ca4[]) jccVar.d;
        af3 af3Var = this.f;
        af3Var.getClass();
        cv5 cv5Var = af3Var.n;
        cp8 cp8Var = this.L;
        Integer num = (Integer) cv5Var.get(cp8Var.a);
        int intValue = (num == null || num.intValue() == -1) ? -1 : num.intValue();
        ze3 ze3Var = (ze3) af3Var.o.get(cp8Var);
        ze3Var.getClass();
        if (intValue == -1) {
            fz6 fz6Var = h2cVar.m(h2cVar.g(z57Var.a, af3Var.b).c, af3Var.a, 0L).b.b;
            if (fz6Var != null) {
                String scheme = fz6Var.a.getScheme();
                if (TextUtils.isEmpty(scheme) || af3.q.contains(scheme)) {
                    z = true;
                    length = ca4VarArr.length;
                    i = 0;
                    int i2 = 0;
                    while (true) {
                        int i3 = 13107200;
                        if (i >= length) {
                            ca4 ca4Var = ca4VarArr[i];
                            if (ca4Var != null) {
                                switch (ca4Var.c().c) {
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
                                        id8.h();
                                        break;
                                }
                                return;
                            }
                            i++;
                        } else {
                            intValue = nmc.i(i2, 13107200, 210239488);
                        }
                    }
                }
            }
            z = false;
            length = ca4VarArr.length;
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
            f07 f07Var = this.H;
            if (f07Var.i != f07Var.j[i]) {
                return true;
            }
        }
        return false;
    }

    public final void z0(List list, int i, int i2) {
        this.Z.a(1);
        m67 m67Var = this.I;
        m67Var.getClass();
        ArrayList arrayList = m67Var.c;
        k7f.f(i >= 0 && i <= i2 && i2 <= arrayList.size());
        k7f.f(list.size() == i2 - i);
        for (int i3 = i; i3 < i2; i3++) {
            ((l67) arrayList.get(i3)).a.t((kz6) list.get(i3 - i));
        }
        u(m67Var.b(), false);
    }
}
