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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class l94 implements Handler.Callback, pz6, lnc {
    public static final long x0 = wkc.i0(10000);
    public final ArrayList E;
    public final ipb F;
    public final s84 G;
    public final tz6 H;
    public final a67 I;
    public final me3 J;
    public final short K;
    public final jo8 L;
    public final boolean M;
    public final nc3 N;
    public final kpb O;
    public final boolean P;
    public final l10 Q;
    public boolean R;
    public x6a S;
    public c3a T;
    public boolean U;
    public boolean V;
    public k94 W;
    public int X;
    public on8 Y;
    public i94 Z;
    public final ui9[] a;
    public boolean a0;
    public final di0[] b;
    public boolean b0;
    public final boolean[] c;
    public boolean c0;
    public final vf3 d;
    public boolean d0;
    public final pac e;
    public long e0;
    public final oe3 f;
    public boolean f0;
    public int g0;
    public final kpb h;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public int l0;
    public k94 m0;
    public final duf n;
    public long n0;
    public long o0;
    public int p0;
    public boolean q0;
    public final Looper r;
    public n84 r0;
    public final n0c s;
    public long s0;
    public p84 t0;
    public long u0;
    public boolean v0;
    public final l0c w;
    public float w0;
    public final long x;
    public final pe3 y;

    /* JADX WARN: Type inference failed for: r9v5, types: [int, short] */
    public l94(Context context, di0[] di0VarArr, di0[] di0VarArr2, vf3 vf3Var, pac pacVar, oe3 oe3Var, uc3 uc3Var, int i, boolean z, nc3 nc3Var, x6a x6aVar, me3 me3Var, long j, boolean z2, Looper looper, ipb ipbVar, s84 s84Var, jo8 jo8Var, final lnc lncVar, boolean z3) {
        p84 p84Var = p84.a;
        this.u0 = -9223372036854775807L;
        this.G = s84Var;
        this.d = vf3Var;
        this.e = pacVar;
        this.f = oe3Var;
        this.g0 = i;
        this.h0 = z;
        this.S = x6aVar;
        this.J = me3Var;
        this.K = (int) j;
        this.b0 = false;
        this.M = z2;
        this.F = ipbVar;
        this.L = jo8Var;
        this.t0 = p84Var;
        this.N = nc3Var;
        this.w0 = 1.0f;
        this.T = c3a.b;
        this.R = z3;
        this.s0 = -9223372036854775807L;
        this.e0 = -9223372036854775807L;
        this.x = oe3Var.m;
        k0c k0cVar = o0c.a;
        on8 k = on8.k(pacVar);
        this.Y = k;
        this.Z = new i94(k);
        this.b = new di0[di0VarArr.length];
        this.c = new boolean[di0VarArr.length];
        vf3Var.getClass();
        this.a = new ui9[di0VarArr.length];
        boolean z4 = false;
        for (int i2 = 0; i2 < di0VarArr.length; i2++) {
            di0 di0Var = di0VarArr[i2];
            di0Var.e = i2;
            di0Var.f = jo8Var;
            di0Var.h = ipbVar;
            this.b[i2] = di0Var;
            di0 di0Var2 = this.b[i2];
            synchronized (di0Var2.a) {
                di0Var2.J = vf3Var;
            }
            di0 di0Var3 = di0VarArr2[i2];
            if (di0Var3 != null) {
                di0Var3.e = i2;
                di0Var3.f = jo8Var;
                di0Var3.h = ipbVar;
                z4 = true;
            }
            this.a[i2] = new ui9(di0VarArr[i2], di0Var3, i2);
        }
        this.P = z4;
        this.y = new pe3(this, ipbVar);
        this.E = new ArrayList();
        this.s = new n0c();
        this.w = new l0c();
        p5f.p(vf3Var.a == null);
        vf3Var.a = this;
        vf3Var.b = uc3Var;
        vf3Var.g = vf3Var.f;
        this.q0 = true;
        kpb a = ipbVar.a(looper, null);
        this.O = a;
        this.H = new tz6(nc3Var, a, new nw3(this, (byte) 16), di0VarArr.length);
        this.I = new a67(this, nc3Var, a, jo8Var, uc3Var);
        duf dufVar = new duf((byte) 2);
        this.n = dufVar;
        Looper p = dufVar.p();
        this.r = p;
        kpb a2 = ipbVar.a(p, this);
        this.h = a2;
        this.Q = new l10(context, p, this);
        a2.c(35, new lnc() { // from class: d94
            @Override // lnc
            public final void b(long j2, long j3, ur4 ur4Var, MediaFormat mediaFormat) {
                lncVar.b(j2, j3, ur4Var, mediaFormat);
                l94.this.b(j2, j3, ur4Var, mediaFormat);
            }
        }).b();
        a2.c(39, new e94(this)).b();
    }

    public static Pair S(o0c o0cVar, k94 k94Var, boolean z, int i, boolean z2, n0c n0cVar, l0c l0cVar) {
        int T;
        o0c o0cVar2 = k94Var.a;
        if (o0cVar.p()) {
            return null;
        }
        o0c o0cVar3 = o0cVar2.p() ? o0cVar : o0cVar2;
        try {
            Pair i2 = o0cVar3.i(n0cVar, l0cVar, k94Var.b, k94Var.c);
            if (!o0cVar.equals(o0cVar3)) {
                if (o0cVar.b(i2.first) == -1) {
                    if (!z || (T = T(n0cVar, l0cVar, i, z2, i2.first, o0cVar3, o0cVar)) == -1) {
                        return null;
                    }
                    return o0cVar.i(n0cVar, l0cVar, T, -9223372036854775807L);
                }
                if (o0cVar3.g(i2.first, l0cVar).f && o0cVar3.m(l0cVar.c, n0cVar, 0L).m == o0cVar3.b(i2.first)) {
                    return o0cVar.i(n0cVar, l0cVar, o0cVar.g(i2.first, l0cVar).c, k94Var.c);
                }
            }
            return i2;
        } catch (IndexOutOfBoundsException unused) {
            return null;
        }
    }

    public static int T(n0c n0cVar, l0c l0cVar, int i, boolean z, Object obj, o0c o0cVar, o0c o0cVar2) {
        n0c n0cVar2 = n0cVar;
        o0c o0cVar3 = o0cVar;
        Object obj2 = o0cVar3.m(o0cVar3.g(obj, l0cVar).c, n0cVar, 0L).a;
        for (int i2 = 0; i2 < o0cVar2.o(); i2++) {
            if (o0cVar2.m(i2, n0cVar, 0L).a.equals(obj2)) {
                return i2;
            }
        }
        int b = o0cVar3.b(obj);
        int h = o0cVar3.h();
        int i3 = -1;
        int i4 = 0;
        while (i4 < h && i3 == -1) {
            o0c o0cVar4 = o0cVar3;
            int d = o0cVar4.d(b, l0cVar, n0cVar2, i, z);
            if (d == -1) {
                break;
            }
            i3 = o0cVar2.b(o0cVar4.l(d));
            i4++;
            o0cVar3 = o0cVar4;
            b = d;
            n0cVar2 = n0cVar;
        }
        if (i3 == -1) {
            return -1;
        }
        return o0cVar2.f(i3, l0cVar, false).c;
    }

    public static boolean y(rz6 rz6Var) {
        if (rz6Var != null) {
            try {
                gr6 gr6Var = rz6Var.a;
                if (rz6Var.e) {
                    for (x0a x0aVar : rz6Var.c) {
                        if (x0aVar != null) {
                            x0aVar.f();
                        }
                    }
                } else {
                    gr6Var.k();
                }
                if ((!rz6Var.e ? 0L : gr6Var.g()) != Long.MIN_VALUE) {
                    return true;
                }
            } catch (IOException unused) {
            }
        }
        return false;
    }

    public final boolean A(int i, n57 n57Var) {
        tz6 tz6Var = this.H;
        rz6 rz6Var = tz6Var.k[i];
        if (rz6Var == null || !rz6Var.g.a.equals(n57Var)) {
            return false;
        }
        return this.a[i].h(tz6Var.k[i]);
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
        on8 on8Var = this.Y;
        if (on8Var.l == z2 && on8Var.n == i2 && on8Var.m == i3) {
            return;
        }
        this.Y = on8Var.e(i3, i2, z2);
        D0(false, false);
        tz6 tz6Var = this.H;
        for (rz6 rz6Var = tz6Var.i; rz6Var != null; rz6Var = rz6Var.m) {
            for (n94 n94Var : (n94[]) rz6Var.o.d) {
                if (n94Var != null) {
                    n94Var.h(z2);
                }
            }
        }
        if (!s0()) {
            w0();
            B0();
            on8 on8Var2 = this.Y;
            if (on8Var2.p) {
                this.Y = on8Var2.i(false);
            }
            tz6Var.r(this.n0);
            return;
        }
        int i4 = this.Y.e;
        kpb kpbVar = this.h;
        if (i4 != 3) {
            if (i4 == 2) {
                kpbVar.h(2);
            }
        } else {
            pe3 pe3Var = this.y;
            pe3Var.b = true;
            ((yg2) pe3Var.c).b();
            u0();
            kpbVar.h(2);
        }
    }

    public final boolean B() {
        rz6 rz6Var = this.H.i;
        long j = rz6Var.g.e;
        if (rz6Var.e) {
            return j == -9223372036854775807L || this.Y.s < j || !s0();
        }
        return false;
    }

    public final void B0() {
        long j;
        float f;
        long j2;
        rz6 rz6Var = this.H.i;
        if (rz6Var != null) {
            long p = rz6Var.e ? rz6Var.a.p() : -9223372036854775807L;
            if (p != -9223372036854775807L) {
                if (!rz6Var.g()) {
                    this.H.s(rz6Var);
                    f();
                    t(false);
                    C();
                }
                Q(p, true);
                if (p != this.Y.s) {
                    on8 on8Var = this.Y;
                    this.Y = x(on8Var.b, p, on8Var.c, p, true, 5);
                }
            } else {
                pe3 pe3Var = this.y;
                boolean z = z();
                yg2 yg2Var = (yg2) pe3Var.c;
                di0 di0Var = (di0) pe3Var.e;
                if (di0Var == null || di0Var.n() || ((z && ((di0) pe3Var.e).n != 2) || (!((di0) pe3Var.e).o() && (z || ((di0) pe3Var.e).m())))) {
                    pe3Var.a = true;
                    if (pe3Var.b) {
                        yg2Var.b();
                    }
                } else {
                    ds6 ds6Var = (ds6) pe3Var.f;
                    ds6Var.getClass();
                    long k = ds6Var.k();
                    if (pe3Var.a) {
                        if (k >= yg2Var.k()) {
                            pe3Var.a = false;
                            if (pe3Var.b) {
                                yg2Var.b();
                            }
                        } else if (yg2Var.c) {
                            yg2Var.a(yg2Var.k());
                            yg2Var.c = false;
                        }
                    }
                    yg2Var.a(k);
                    pn8 j3 = ds6Var.j();
                    if (!j3.equals((pn8) yg2Var.e)) {
                        yg2Var.c(j3);
                        ((l94) pe3Var.d).h.c(16, j3).b();
                    }
                }
                long k2 = pe3Var.k();
                this.n0 = k2;
                long j4 = k2 - rz6Var.p;
                long j5 = this.Y.s;
                if (!this.E.isEmpty() && !this.Y.b.c()) {
                    if (this.q0) {
                        this.q0 = false;
                    }
                    on8 on8Var2 = this.Y;
                    on8Var2.a.b(on8Var2.b.a);
                    int min = Math.min(this.p0, this.E.size());
                    if (min > 0 && this.E.get(min - 1) != null) {
                        ffc.d();
                        return;
                    } else {
                        if (min < this.E.size() && this.E.get(min) != null) {
                            ffc.d();
                            return;
                        }
                        this.p0 = min;
                    }
                }
                if (this.y.l()) {
                    boolean z2 = !this.Z.d;
                    on8 on8Var3 = this.Y;
                    this.Y = x(on8Var3.b, j4, on8Var3.c, j4, z2, 6);
                } else {
                    on8 on8Var4 = this.Y;
                    on8Var4.s = j4;
                    on8Var4.t = SystemClock.elapsedRealtime();
                }
            }
            this.Y.q = this.H.l.d();
            on8 on8Var5 = this.Y;
            on8Var5.r = n(on8Var5.q);
            on8 on8Var6 = this.Y;
            if (on8Var6.l && on8Var6.e == 3 && t0(on8Var6.a, on8Var6.b)) {
                on8 on8Var7 = this.Y;
                float f2 = 1.0f;
                if (on8Var7.o.a == 1.0f) {
                    me3 me3Var = this.J;
                    long k3 = k(on8Var7.a, on8Var7.b.a, on8Var7.s);
                    long j6 = this.Y.r;
                    if (me3Var.c != -9223372036854775807L) {
                        long j7 = k3 - j6;
                        long j8 = me3Var.m;
                        if (j8 == -9223372036854775807L) {
                            me3Var.m = j7;
                            me3Var.n = 0L;
                        } else {
                            me3Var.m = Math.max(j7, (long) ((j7 * 9.999871E-4f) + (j8 * 0.999f)));
                            me3Var.n = (long) ((9.999871E-4f * Math.abs(j7 - r9)) + (me3Var.n * 0.999f));
                        }
                        if (me3Var.l != -9223372036854775807L) {
                            j = 1000;
                            if (SystemClock.elapsedRealtime() - me3Var.l < 1000) {
                                f2 = me3Var.k;
                            }
                        } else {
                            j = 1000;
                        }
                        me3Var.l = SystemClock.elapsedRealtime();
                        long j9 = (me3Var.n * 3) + me3Var.m;
                        if (me3Var.h > j9) {
                            float T = wkc.T(j);
                            f = 1.0E-7f;
                            long[] jArr = {j9, me3Var.e, me3Var.h - (((long) ((me3Var.k - 1.0f) * T)) + ((long) ((me3Var.i - 1.0f) * T)))};
                            j2 = jArr[0];
                            for (int i = 1; i < 3; i++) {
                                long j10 = jArr[i];
                                if (j10 > j2) {
                                    j2 = j10;
                                }
                            }
                            me3Var.h = j2;
                        } else {
                            f = 1.0E-7f;
                            j2 = wkc.j(k3 - ((long) (Math.max(0.0f, me3Var.k - 1.0f) / 1.0E-7f)), me3Var.h, j9);
                            me3Var.h = j2;
                            long j11 = me3Var.g;
                            if (j11 != -9223372036854775807L && j2 > j11) {
                                me3Var.h = j11;
                                j2 = j11;
                            }
                        }
                        long j12 = k3 - j2;
                        if (Math.abs(j12) < me3Var.a) {
                            me3Var.k = 1.0f;
                        } else {
                            f2 = wkc.h((f * j12) + 1.0f, me3Var.j, me3Var.i);
                            me3Var.k = f2;
                        }
                    }
                    if (this.y.j().a != f2) {
                        pn8 pn8Var = new pn8(f2, this.Y.o.b);
                        this.h.g(16);
                        this.y.c(pn8Var);
                        w(this.Y.o, this.y.j().a, false, false);
                    }
                }
            }
        }
    }

    public final void C() {
        boolean c;
        if (y(this.H.l)) {
            rz6 rz6Var = this.H.l;
            long n = n(!rz6Var.e ? 0L : rz6Var.a.g());
            rz6 rz6Var2 = this.H.i;
            long j = t0(this.Y.a, rz6Var.g.a) ? this.J.h : -9223372036854775807L;
            jo8 jo8Var = this.L;
            o0c o0cVar = this.Y.a;
            n57 n57Var = rz6Var.g.a;
            float f = this.y.j().a;
            boolean z = this.Y.l;
            ag6 ag6Var = new ag6(jo8Var, o0cVar, n57Var, n, f, this.d0, j);
            c = this.f.c(ag6Var);
            rz6 rz6Var3 = this.H.i;
            if (!c && rz6Var3.e && n < 500000 && this.x > 0) {
                rz6Var3.a.m(this.Y.s);
                c = this.f.c(ag6Var);
            }
        } else {
            c = false;
        }
        this.f0 = c;
        if (c) {
            rz6 rz6Var4 = this.H.l;
            rz6Var4.getClass();
            rg6 rg6Var = new rg6();
            rg6Var.a = this.n0 - rz6Var4.p;
            float f2 = this.y.j().a;
            p5f.f(f2 > 0.0f || f2 == -3.4028235E38f);
            rg6Var.b = f2;
            long j2 = this.e0;
            p5f.f(j2 >= 0 || j2 == -9223372036854775807L);
            rg6Var.c = j2;
            sg6 sg6Var = new sg6(rg6Var);
            p5f.p(rz6Var4.m == null);
            rz6Var4.a.s(sg6Var);
        }
        x0();
    }

    public final void C0(o0c o0cVar, n57 n57Var, o0c o0cVar2, n57 n57Var2, long j, boolean z) {
        boolean t0 = t0(o0cVar, n57Var);
        Object obj = n57Var.a;
        if (!t0) {
            pn8 pn8Var = n57Var.c() ? pn8.d : this.Y.o;
            pe3 pe3Var = this.y;
            if (pe3Var.j().equals(pn8Var)) {
                return;
            }
            this.h.g(16);
            pe3Var.c(pn8Var);
            w(this.Y.o, pn8Var.a, false, false);
            return;
        }
        l0c l0cVar = this.w;
        int i = o0cVar.g(obj, l0cVar).c;
        n0c n0cVar = this.s;
        o0cVar.n(i, n0cVar);
        sy6 sy6Var = n0cVar.i;
        String str = wkc.a;
        me3 me3Var = this.J;
        me3Var.getClass();
        me3Var.c = wkc.T(sy6Var.a);
        me3Var.f = wkc.T(sy6Var.b);
        me3Var.g = wkc.T(sy6Var.c);
        float f = sy6Var.d;
        if (f == -3.4028235E38f) {
            f = 0.97f;
        }
        me3Var.j = f;
        float f2 = sy6Var.e;
        if (f2 == -3.4028235E38f) {
            f2 = 1.03f;
        }
        me3Var.i = f2;
        if (f == 1.0f && f2 == 1.0f) {
            me3Var.c = -9223372036854775807L;
        }
        me3Var.a();
        if (j != -9223372036854775807L) {
            me3Var.d = k(o0cVar, obj, j);
            me3Var.a();
            return;
        }
        if (!Objects.equals(!o0cVar2.p() ? o0cVar2.m(o0cVar2.g(n57Var2.a, l0cVar).c, n0cVar, 0L).a : null, n0cVar.a) || z) {
            me3Var.d = -9223372036854775807L;
            me3Var.a();
        }
    }

    public final void D() {
        tz6 tz6Var = this.H;
        tz6Var.p();
        rz6 rz6Var = tz6Var.m;
        if (rz6Var != null) {
            gr6 gr6Var = rz6Var.a;
            if ((!rz6Var.d || rz6Var.e) && !gr6Var.e()) {
                o0c o0cVar = this.Y.a;
                if (rz6Var.e) {
                    gr6Var.t();
                }
                Iterator it = this.f.o.values().iterator();
                while (it.hasNext()) {
                    if (((ne3) it.next()).b) {
                        return;
                    }
                }
                if (!rz6Var.d) {
                    long j = rz6Var.g.b;
                    rz6Var.d = true;
                    gr6Var.q(this, j);
                    return;
                }
                rg6 rg6Var = new rg6();
                rg6Var.a = this.n0 - rz6Var.p;
                float f = this.y.j().a;
                p5f.f(f > 0.0f || f == -3.4028235E38f);
                rg6Var.b = f;
                long j2 = this.e0;
                p5f.f(j2 >= 0 || j2 == -9223372036854775807L);
                rg6Var.c = j2;
                sg6 sg6Var = new sg6(rg6Var);
                p5f.p(rz6Var.m == null);
                gr6Var.s(sg6Var);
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
        i94 i94Var = this.Z;
        on8 on8Var = this.Y;
        boolean z = i94Var.a | (i94Var.b != on8Var);
        i94Var.a = z;
        i94Var.b = on8Var;
        if (z) {
            if (!on8Var.a.p()) {
                on8 on8Var2 = this.Y;
                boolean z2 = on8Var2.a.b(on8Var2.b.a) != -1;
                Locale locale = Locale.US;
                on8 on8Var3 = this.Y;
                p5f.o(String.format(locale, "periodUid %s not found in timeline %s with size %d triggered by msg %d", on8Var3.b.a, on8Var3.a.getClass().getName(), Integer.valueOf(this.Y.a.o()), Integer.valueOf(i)), z2);
            }
            i94 i94Var2 = this.Z;
            b94 b94Var = this.G.b;
            b94Var.j.e(new i04(b94Var, i94Var2, (byte) 9));
            this.Z = new i94(this.Y);
        }
    }

    public final void F(int i) {
        ui9 ui9Var = this.a[i];
        try {
            rz6 rz6Var = this.H.i;
            rz6Var.getClass();
            di0 d = ui9Var.d(rz6Var);
            d.getClass();
            x0a x0aVar = d.r;
            x0aVar.getClass();
            x0aVar.f();
        } catch (IOException | RuntimeException e) {
            byte b = ui9Var.a.b;
            if (b != 3 && b != 5) {
                throw e;
            }
            pac pacVar = this.H.i.o;
            ood.d("ExoPlayerImplInternal", "Disabling track due to error: ".concat(ur4.c(((n94[]) pacVar.d)[i].n())), e);
            pac pacVar2 = new pac((ti9[]) ((ti9[]) pacVar.c).clone(), (n94[]) ((n94[]) pacVar.d).clone(), (rac) pacVar.e, (cy4) pacVar.f);
            ((ti9[]) pacVar2.c)[i] = null;
            ((n94[]) pacVar2.d)[i] = null;
            g(i);
            rz6 rz6Var2 = this.H.i;
            rz6Var2.a(pacVar2, this.Y.s, false, new boolean[rz6Var2.j.length]);
        }
    }

    public final void G(int i, boolean z) {
        boolean[] zArr = this.c;
        if (zArr[i] != z) {
            zArr[i] = z;
            this.O.e(new c94((Object) this, i, z, (byte) 0));
        }
    }

    public final void H() {
        u(this.I.b(), true);
    }

    public final void I(h94 h94Var) {
        o0c b;
        this.Z.a(1);
        int i = h94Var.a;
        int i2 = h94Var.b;
        int i3 = h94Var.c;
        vsa vsaVar = h94Var.d;
        a67 a67Var = this.I;
        ArrayList arrayList = a67Var.c;
        p5f.f(i >= 0 && i <= i2 && i2 <= arrayList.size() && i3 >= 0);
        a67Var.k = vsaVar;
        if (i == i2 || i == i3) {
            b = a67Var.b();
        } else {
            int min = Math.min(i, i3);
            int max = Math.max(((i2 - i) + i3) - 1, i2 - 1);
            int i4 = ((z57) arrayList.get(min)).d;
            wkc.S(i, i2, i3, arrayList);
            while (min <= max) {
                z57 z57Var = (z57) arrayList.get(min);
                z57Var.d = i4;
                i4 += z57Var.a.o.e.o();
                min++;
            }
            b = a67Var.b();
        }
        u(b, false);
    }

    public final void J() {
        this.Z.a(1);
        O(false, false, false, true);
        oe3 oe3Var = this.f;
        ConcurrentHashMap concurrentHashMap = oe3Var.o;
        long id = Thread.currentThread().getId();
        long j = oe3Var.p;
        p5f.o("Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper).", j == -1 || j == id);
        oe3Var.p = id;
        jo8 jo8Var = this.L;
        ne3 ne3Var = (ne3) concurrentHashMap.get(jo8Var);
        if (ne3Var == null) {
            ne3 ne3Var2 = new ne3();
            ne3Var2.a = 1;
            concurrentHashMap.put(jo8Var, ne3Var2);
        } else {
            ne3Var.a++;
        }
        ne3 ne3Var3 = (ne3) concurrentHashMap.get(jo8Var);
        ne3Var3.getClass();
        Integer num = (Integer) oe3Var.n.get(jo8Var.a);
        int intValue = (num == null || num.intValue() == -1) ? -1 : num.intValue();
        if (intValue == -1) {
            intValue = 13107200;
        }
        ne3Var3.c = intValue;
        ne3Var3.b = false;
        o0(this.Y.a.p() ? 4 : 2);
        on8 on8Var = this.Y;
        boolean z = on8Var.l;
        A0(this.Q.c(on8Var.e, z), on8Var.n, on8Var.m, z);
        a67 a67Var = this.I;
        ArrayList arrayList = a67Var.c;
        p5f.p(!a67Var.l);
        for (int i = 0; i < arrayList.size(); i++) {
            z57 z57Var = (z57) arrayList.get(i);
            a67Var.e(z57Var);
            a67Var.h.add(z57Var);
        }
        a67Var.l = true;
        this.h.h(2);
    }

    public final void K(tt2 tt2Var) {
        wwa wwaVar;
        try {
            O(true, false, true, false);
            L();
            oe3 oe3Var = this.f;
            jo8 jo8Var = this.L;
            ConcurrentHashMap concurrentHashMap = oe3Var.o;
            ne3 ne3Var = (ne3) concurrentHashMap.get(jo8Var);
            if (ne3Var != null) {
                int i = ne3Var.a - 1;
                ne3Var.a = i;
                if (i == 0) {
                    concurrentHashMap.remove(jo8Var);
                    oe3Var.d();
                }
            }
            if (oe3Var.o.isEmpty()) {
                oe3Var.p = -1L;
            }
            l10 l10Var = this.Q;
            l10Var.c = null;
            l10Var.a();
            l10Var.b(0);
            vf3 vf3Var = this.d;
            if (vf3Var.h != null) {
                p5f.o("DefaultTrackSelector is accessed on the wrong thread.", Thread.currentThread().equals(vf3Var.h));
            }
            if (Build.VERSION.SDK_INT >= 32 && (wwaVar = vf3Var.i) != null) {
                wwaVar.e();
                vf3Var.i = null;
            }
            vf3Var.a = null;
            vf3Var.b = null;
            o0(1);
        } finally {
            this.h.f();
            this.n.r();
            tt2Var.e();
        }
    }

    public final void L() {
        for (int i = 0; i < this.a.length; i++) {
            di0 di0Var = this.b[i];
            synchronized (di0Var.a) {
                di0Var.J = null;
            }
            ui9 ui9Var = this.a[i];
            di0 di0Var2 = ui9Var.a;
            p5f.p(di0Var2.n == 0);
            di0Var2.t();
            ui9Var.e = false;
            di0 di0Var3 = ui9Var.c;
            if (di0Var3 != null) {
                p5f.p(di0Var3.n == 0);
                di0Var3.t();
                ui9Var.f = false;
            }
        }
    }

    public final void M(int i, int i2, vsa vsaVar) {
        this.Z.a(1);
        a67 a67Var = this.I;
        a67Var.getClass();
        p5f.f(i >= 0 && i <= i2 && i2 <= a67Var.c.size());
        a67Var.k = vsaVar;
        a67Var.f(i, i2);
        u(a67Var.b(), false);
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
        tz6 tz6Var = this.H;
        rz6 rz6Var = tz6Var.i;
        rz6 f2 = tz6Var.f();
        pac pacVar = null;
        rz6 rz6Var2 = rz6Var;
        boolean z2 = true;
        while (rz6Var2 != null && rz6Var2.e) {
            on8 on8Var = this.Y;
            pac j = rz6Var2.j(f, on8Var.a, on8Var.l);
            pac pacVar2 = rz6Var2 == this.H.i ? j : pacVar;
            pac pacVar3 = rz6Var2.o;
            n94[] n94VarArr = (n94[]) j.d;
            boolean z3 = false;
            if (((n94[]) pacVar3.d).length == n94VarArr.length) {
                int i3 = 0;
                while (i3 < n94VarArr.length) {
                    if (j.p(pacVar3, i3)) {
                        i3++;
                        pacVar2 = pacVar2;
                        j = j;
                    }
                }
                pac pacVar4 = pacVar2;
                if (rz6Var2 == f2) {
                    z2 = false;
                }
                rz6Var2 = rz6Var2.m;
                pacVar = pacVar4;
            }
            tz6 tz6Var2 = this.H;
            if (z2) {
                rz6 rz6Var3 = tz6Var2.i;
                boolean z4 = (tz6Var2.s(rz6Var3) & 1) != 0;
                boolean[] zArr = new boolean[this.a.length];
                pacVar2.getClass();
                long a = rz6Var3.a(pacVar2, this.Y.s, z4, zArr);
                on8 on8Var2 = this.Y;
                if (on8Var2.e == 4 || a == on8Var2.s) {
                    z = false;
                } else {
                    z = false;
                    z3 = true;
                }
                on8 on8Var3 = this.Y;
                boolean z5 = z;
                i = 4;
                this.Y = x(on8Var3.b, a, on8Var3.c, on8Var3.d, z3, 5);
                if (z3) {
                    Q(a, true);
                }
                f();
                boolean[] zArr2 = new boolean[this.a.length];
                int i4 = z5;
                while (true) {
                    ui9[] ui9VarArr = this.a;
                    if (i4 >= ui9VarArr.length) {
                        break;
                    }
                    int c = ui9VarArr[i4].c();
                    zArr2[i4] = this.a[i4].j();
                    ui9 ui9Var = this.a[i4];
                    x0a x0aVar = rz6Var3.c[i4];
                    pe3 pe3Var = this.y;
                    long j2 = this.n0;
                    boolean z6 = zArr[i4];
                    di0 di0Var = ui9Var.a;
                    if (ui9.k(di0Var)) {
                        if (x0aVar != di0Var.r) {
                            ui9Var.a(di0Var, pe3Var);
                        } else if (z6) {
                            di0Var.D(j2, z5, true);
                        }
                    }
                    di0 di0Var2 = ui9Var.c;
                    if (di0Var2 != null && ui9.k(di0Var2)) {
                        if (x0aVar != di0Var2.r) {
                            ui9Var.a(di0Var2, pe3Var);
                        } else if (z6) {
                            di0Var2.D(j2, z5, true);
                        }
                    }
                    if (c - this.a[i4].c() > 0) {
                        G(i4, z5);
                    }
                    this.l0 -= c - this.a[i4].c();
                    i4++;
                }
                j(this.n0, zArr2);
                a0(rz6Var3);
            } else {
                i = 4;
                tz6Var2.s(rz6Var2);
                if (rz6Var2.e) {
                    long max = Math.max(rz6Var2.g.b, this.n0 - rz6Var2.p);
                    if (this.P) {
                        int i5 = 0;
                        while (true) {
                            ui9[] ui9VarArr2 = this.a;
                            if (i5 < ui9VarArr2.length) {
                                if (this.H.k[i5] == rz6Var2 && ui9VarArr2[i5].h(rz6Var2)) {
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
                    rz6Var2.a(j, max, false, new boolean[rz6Var2.j.length]);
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
        o0c o0cVar;
        o0c o0cVar2;
        n57 n57Var;
        gac gacVar;
        pac pacVar;
        List list;
        this.h.g(2);
        this.V = false;
        if (this.W != null) {
            this.Z.a(1);
            this.W = null;
        }
        this.r0 = null;
        D0(false, true);
        pe3 pe3Var = this.y;
        pe3Var.b = false;
        yg2 yg2Var = (yg2) pe3Var.c;
        if (yg2Var.c) {
            yg2Var.a(yg2Var.k());
            yg2Var.c = false;
        }
        this.n0 = 1000000000000L;
        for (int i = 0; i < this.a.length; i++) {
            try {
                g(i);
            } catch (RuntimeException | n84 e) {
                ood.d("ExoPlayerImplInternal", "Disable failed.", e);
            }
        }
        this.u0 = -9223372036854775807L;
        if (z) {
            for (ui9 ui9Var : this.a) {
                try {
                    ui9Var.n();
                } catch (RuntimeException e2) {
                    ood.d("ExoPlayerImplInternal", "Reset failed.", e2);
                }
            }
        }
        this.l0 = 0;
        on8 on8Var = this.Y;
        n57 n57Var2 = on8Var.b;
        long j4 = on8Var.s;
        if (!this.Y.b.c()) {
            on8 on8Var2 = this.Y;
            l0c l0cVar = this.w;
            n57 n57Var3 = on8Var2.b;
            o0c o0cVar3 = on8Var2.a;
            if (!o0cVar3.p() && !o0cVar3.g(n57Var3.a, l0cVar).f) {
                j = this.Y.s;
                if (z2) {
                    j2 = j4;
                    j3 = j;
                    z5 = false;
                } else {
                    this.m0 = null;
                    Pair l = l(this.Y.a);
                    n57Var2 = (n57) l.first;
                    long longValue = ((Long) l.second).longValue();
                    z5 = n57Var2.equals(this.Y.b) ? false : true;
                    j2 = longValue;
                    j3 = -9223372036854775807L;
                }
                this.H.b();
                this.f0 = false;
                o0cVar = this.Y.a;
                if (z3 || !(o0cVar instanceof so8)) {
                    o0cVar2 = o0cVar;
                } else {
                    so8 so8Var = (so8) o0cVar;
                    vsa vsaVar = this.I.k;
                    o0c[] o0cVarArr = so8Var.k;
                    o0c[] o0cVarArr2 = new o0c[o0cVarArr.length];
                    for (int i2 = 0; i2 < o0cVarArr.length; i2++) {
                        o0cVarArr2[i2] = new ro8(o0cVarArr[i2]);
                    }
                    o0cVar2 = new so8(o0cVarArr2, so8Var.l, vsaVar);
                    if (n57Var2.b != -1) {
                        o0cVar2.g(n57Var2.a, this.w);
                        int i3 = this.w.c;
                        n0c n0cVar = this.s;
                        o0cVar2.m(i3, n0cVar, 0L);
                        if (n0cVar.a()) {
                            n57Var = new n57(n57Var2.d, n57Var2.a);
                            on8 on8Var3 = this.Y;
                            int i4 = on8Var3.e;
                            n84 n84Var = z4 ? null : on8Var3.f;
                            if (z5) {
                                gacVar = gac.d;
                                pacVar = this.e;
                                au5 au5Var = cu5.b;
                                list = mh9.e;
                            } else {
                                gacVar = on8Var3.h;
                                pacVar = on8Var3.i;
                                list = on8Var3.j;
                            }
                            this.Y = new on8(o0cVar2, n57Var, j3, j2, i4, n84Var, false, gacVar, pacVar, list, n57Var, on8Var3.l, on8Var3.m, on8Var3.n, on8Var3.o, j2, 0L, j2, 0L, false);
                            if (z3) {
                                tz6 tz6Var = this.H;
                                if (!tz6Var.q.isEmpty()) {
                                    ArrayList arrayList = new ArrayList();
                                    for (int i5 = 0; i5 < tz6Var.q.size(); i5++) {
                                        ((rz6) tz6Var.q.get(i5)).i();
                                    }
                                    tz6Var.q = arrayList;
                                    tz6Var.m = null;
                                    tz6Var.p();
                                }
                                a67 a67Var = this.I;
                                HashMap hashMap = a67Var.g;
                                for (y57 y57Var : hashMap.values()) {
                                    try {
                                        y57Var.a.p(y57Var.b);
                                    } catch (RuntimeException e3) {
                                        ood.d("MediaSourceList", "Failed to release child source.", e3);
                                    }
                                    ai0 ai0Var = y57Var.a;
                                    x57 x57Var = y57Var.c;
                                    ai0Var.s(x57Var);
                                    y57Var.a.r(x57Var);
                                }
                                hashMap.clear();
                                a67Var.h.clear();
                                a67Var.l = false;
                                return;
                            }
                            return;
                        }
                    }
                }
                n57Var = n57Var2;
                on8 on8Var32 = this.Y;
                int i42 = on8Var32.e;
                if (z4) {
                }
                if (z5) {
                }
                this.Y = new on8(o0cVar2, n57Var, j3, j2, i42, n84Var, false, gacVar, pacVar, list, n57Var, on8Var32.l, on8Var32.m, on8Var32.n, on8Var32.o, j2, 0L, j2, 0L, false);
                if (z3) {
                }
            }
        }
        j = this.Y.c;
        if (z2) {
        }
        this.H.b();
        this.f0 = false;
        o0cVar = this.Y.a;
        if (z3) {
        }
        o0cVar2 = o0cVar;
        n57Var = n57Var2;
        on8 on8Var322 = this.Y;
        int i422 = on8Var322.e;
        if (z4) {
        }
        if (z5) {
        }
        this.Y = new on8(o0cVar2, n57Var, j3, j2, i422, n84Var, false, gacVar, pacVar, list, n57Var, on8Var322.l, on8Var322.m, on8Var322.n, on8Var322.o, j2, 0L, j2, 0L, false);
        if (z3) {
        }
    }

    public final void P() {
        rz6 rz6Var = this.H.i;
        this.c0 = rz6Var != null && rz6Var.g.h && this.b0;
    }

    public final void Q(long j, boolean z) {
        rz6 rz6Var = this.H.i;
        long j2 = j + (rz6Var == null ? 1000000000000L : rz6Var.p);
        this.n0 = j2;
        ((yg2) this.y.c).a(j2);
        for (ui9 ui9Var : this.a) {
            long j3 = this.n0;
            di0 d = ui9Var.d(rz6Var);
            if (d != null) {
                d.D(j3, false, z);
            }
        }
        for (rz6 rz6Var2 = r0.i; rz6Var2 != null; rz6Var2 = rz6Var2.m) {
            for (n94 n94Var : (n94[]) rz6Var2.o.d) {
                if (n94Var != null) {
                    n94Var.s();
                }
            }
        }
    }

    public final void R(o0c o0cVar, o0c o0cVar2) {
        if (o0cVar.p() && o0cVar2.p()) {
            return;
        }
        ArrayList arrayList = this.E;
        int size = arrayList.size() - 1;
        if (size < 0) {
            Collections.sort(arrayList);
        } else {
            lu2.t(arrayList.get(size));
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
        for (ui9 ui9Var : this.a) {
            long j3 = this.n0;
            long j4 = this.o0;
            di0 di0Var = ui9Var.c;
            di0 di0Var2 = ui9Var.a;
            long g = ui9.k(di0Var2) ? di0Var2.g(j3, j4) : Long.MAX_VALUE;
            if (di0Var != null && di0Var.n != 0) {
                g = Math.min(g, di0Var.g(j3, j4));
            }
            r2 = Math.min(r2, wkc.i0(g));
        }
        if (this.Y.m()) {
            rz6 rz6Var = this.H.i;
            if ((rz6Var != null ? rz6Var.m : null) != null) {
                if ((wkc.T(r2) * this.Y.o.a) + this.n0 >= r1.e()) {
                    r2 = Math.min(r2, j2);
                }
            }
        }
        this.h.a.sendEmptyMessageAtTime(2, j + r2);
    }

    public final void V(boolean z) {
        n57 n57Var = this.H.i.g.a;
        long X = X(n57Var, this.Y.s, true, false);
        if (X != this.Y.s) {
            on8 on8Var = this.Y;
            this.Y = x(n57Var, X, on8Var.c, on8Var.d, z, 5);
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
    public final void W(k94 k94Var) {
        n57 u;
        boolean z;
        long j;
        long j2;
        boolean z2;
        n57 n57Var;
        long j3;
        long j4;
        long j5;
        long j6;
        on8 on8Var;
        int i;
        long j7;
        int i2;
        long j8;
        n57 n57Var2;
        long j9;
        long X;
        on8 on8Var2;
        n57 n57Var3;
        o0c o0cVar;
        long j10;
        l94 l94Var = this;
        if (l94Var.V) {
            if (l94Var.W != null) {
                l94Var.X++;
                l94Var.Z.a(1);
            }
            l94Var.W = k94Var;
            return;
        }
        l94Var.Z.a(1);
        Pair S = S(l94Var.Y.a, k94Var, true, l94Var.g0, l94Var.h0, l94Var.s, l94Var.w);
        if (S == null) {
            Pair l = l94Var.l(l94Var.Y.a);
            u = (n57) l.first;
            j2 = ((Long) l.second).longValue();
            z = !l94Var.Y.a.p();
            j = -9223372036854775807L;
        } else {
            Object obj = S.first;
            long longValue = ((Long) S.second).longValue();
            long j11 = k94Var.c == -9223372036854775807L ? -9223372036854775807L : longValue;
            tz6 tz6Var = l94Var.H;
            on8 on8Var3 = l94Var.Y;
            u = tz6Var.u(on8Var3, on8Var3.a, obj, longValue, true, false);
            if (u.c()) {
                l94Var.Y.a.g(u.a, l94Var.w);
                if (l94Var.w.e(u.b) == u.c) {
                    l94Var.w.getClass();
                    ga gaVar = ga.c;
                }
                l94Var.w.getClass();
                ga.c.a(u.b).getClass();
                z = true;
                j = Math.max(j11, 0L);
                j2 = 0;
            } else {
                z = k94Var.c == -9223372036854775807L;
                j = j11;
                j2 = longValue;
            }
        }
        try {
            try {
                if (l94Var.Y.a.p()) {
                    l94Var.m0 = k94Var;
                } else {
                    on8 on8Var4 = l94Var.Y;
                    if (S == null) {
                        if (on8Var4.e != 1) {
                            l94Var.o0(4);
                        }
                        l94Var.O(false, true, false, true);
                    } else {
                        try {
                            if (u.equals(on8Var4.b)) {
                                try {
                                    rz6 rz6Var = l94Var.H.i;
                                    if (rz6Var == null || !rz6Var.e || j2 == 0) {
                                        j6 = j2;
                                    } else {
                                        gr6 gr6Var = rz6Var.a;
                                        long j12 = l94Var.s.l;
                                        if (l94Var.U && j12 != -9223372036854775807L) {
                                            l94Var.T.getClass();
                                        }
                                        j6 = gr6Var.i(j2, l94Var.S);
                                    }
                                    if (wkc.i0(j6) == wkc.i0(l94Var.Y.s) && ((i = (on8Var = l94Var.Y).e) == 2 || i == 3)) {
                                        j7 = on8Var.s;
                                        i2 = 2;
                                        j8 = j7;
                                        z2 = z;
                                        n57Var2 = u;
                                        j9 = j;
                                        l94Var.Y = l94Var.x(n57Var2, j7, j9, j8, z2, i2);
                                    }
                                    z2 = z;
                                    n57Var = u;
                                    j5 = j;
                                } catch (Throwable th) {
                                    th = th;
                                    z2 = z;
                                    n57Var = u;
                                    j5 = j;
                                    j3 = j5;
                                    j4 = j2;
                                    l94Var.Y = l94Var.x(n57Var, j4, j3, j4, z2, 2);
                                    throw th;
                                }
                            } else {
                                z2 = z;
                                n57Var = u;
                                j5 = j;
                                j6 = j2;
                            }
                            l94Var.C0(o0cVar, n57Var3, o0cVar, on8Var2.b, j10, true);
                            n57Var2 = n57Var3;
                            j9 = j10;
                            j7 = X;
                            i2 = 2;
                            j8 = j7;
                            l94Var = this;
                            l94Var.Y = l94Var.x(n57Var2, j7, j9, j8, z2, i2);
                        } catch (Throwable th2) {
                            th = th2;
                            n57Var = n57Var3;
                            j3 = j10;
                            j4 = X;
                            l94Var.Y = l94Var.x(n57Var, j4, j3, j4, z2, 2);
                            throw th;
                        }
                        X = l94Var.X(n57Var, j6, l94Var.z(), l94Var.Y.e == 4);
                        z2 |= j2 != X;
                        on8Var2 = l94Var.Y;
                        n57Var3 = n57Var;
                        o0cVar = on8Var2.a;
                        j10 = j5;
                    }
                }
                z2 = z;
                n57Var2 = u;
                j7 = j2;
                j9 = j;
                i2 = 2;
                j8 = j7;
                l94Var = this;
                l94Var.Y = l94Var.x(n57Var2, j7, j9, j8, z2, i2);
            } catch (Throwable th3) {
                th = th3;
                z2 = z;
                n57Var = u;
                j4 = j2;
                j3 = j;
            }
        } catch (Throwable th4) {
            th = th4;
            z2 = z;
            n57Var = u;
            j3 = j;
        }
    }

    public final long X(n57 n57Var, long j, boolean z, boolean z2) {
        tz6 tz6Var;
        byte b;
        w0();
        boolean z3 = true;
        D0(false, true);
        if (z2 || this.Y.e == 3) {
            o0(2);
        }
        rz6 rz6Var = this.H.i;
        rz6 rz6Var2 = rz6Var;
        while (rz6Var2 != null && !n57Var.equals(rz6Var2.g.a)) {
            rz6Var2 = rz6Var2.m;
        }
        if (z || rz6Var != rz6Var2 || (rz6Var2 != null && rz6Var2.p + j < 0)) {
            for (int i = 0; i < this.a.length; i++) {
                g(i);
            }
            this.u0 = -9223372036854775807L;
            if (rz6Var2 != null) {
                while (true) {
                    tz6Var = this.H;
                    if (tz6Var.i == rz6Var2) {
                        break;
                    }
                    tz6Var.a();
                }
                tz6Var.s(rz6Var2);
                rz6Var2.p = 1000000000000L;
                p5f.p(!z());
                j(this.H.d().e(), new boolean[this.a.length]);
                a0(rz6Var2);
            }
        }
        f();
        if (this.U) {
            for (ui9 ui9Var : this.a) {
                if (ui9Var.j() && ((b = ui9Var.a.b) == 2 || b == 4)) {
                    this.V = true;
                    break;
                }
            }
        }
        tz6 tz6Var2 = this.H;
        if (rz6Var2 != null) {
            tz6Var2.s(rz6Var2);
            if (!rz6Var2.e) {
                rz6Var2.g = rz6Var2.g.b(j, -9223372036854775807L);
            } else if (rz6Var2.f) {
                if (this.U) {
                    this.T.getClass();
                    if (!this.Y.a.p() && rz6Var2.g.a.equals(this.Y.b)) {
                        long j2 = rz6Var2.p + j;
                        boolean z4 = true;
                        for (ui9 ui9Var2 : this.a) {
                            if (ui9Var2.j()) {
                                di0 d = ui9Var2.d(rz6Var2);
                                z4 &= d != null && d.I(j2);
                            }
                        }
                        if (z4) {
                            gr6 gr6Var = rz6Var2.a;
                            long j3 = this.Y.s;
                            x6a x6aVar = x6a.e;
                            if (gr6Var.i(j3, x6aVar) == rz6Var2.a.i(j, x6aVar)) {
                                z3 = false;
                            }
                        }
                    }
                }
                j = rz6Var2.a.l(j);
                rz6Var2.a.m(j - this.x);
            }
            Q(j, z3);
            C();
        } else {
            tz6Var2.b();
            Q(j, true);
        }
        t(false);
        this.h.h(2);
        return j;
    }

    public final void Y(no8 no8Var) {
        no8Var.getClass();
        kpb kpbVar = this.h;
        if (no8Var.e != this.r) {
            kpbVar.c(15, no8Var).b();
            return;
        }
        synchronized (no8Var) {
        }
        try {
            no8Var.a.d(no8Var.c, no8Var.d);
            no8Var.a(true);
            int i = this.Y.e;
            if (i == 3 || i == 2) {
                kpbVar.h(2);
            }
        } catch (Throwable th) {
            no8Var.a(true);
            throw th;
        }
    }

    public final void Z(no8 no8Var) {
        Looper looper = no8Var.e;
        if (looper.getThread().isAlive()) {
            this.F.a(looper, null).e(new ux3(this, no8Var));
        } else {
            ood.f("TAG", "Trying to send message on a dead thread.");
            no8Var.a(false);
        }
    }

    @Override // pz6
    public final void a(qz6 qz6Var) {
        this.h.c(8, qz6Var).b();
    }

    public final void a0(rz6 rz6Var) {
        for (int i = 0; i < this.a.length; i++) {
            rz6Var.h[i] = true;
        }
    }

    @Override // lnc
    public final void b(long j, long j2, ur4 ur4Var, MediaFormat mediaFormat) {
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
        wwa wwaVar;
        l94 l94Var;
        vf3 vf3Var = this.d;
        if (!vf3Var.j.equals(y00Var)) {
            vf3Var.j = y00Var;
            if (vf3Var.g.A0 && Build.VERSION.SDK_INT >= 32 && (wwaVar = vf3Var.i) != null && wwaVar.b && (l94Var = vf3Var.a) != null) {
                l94Var.h.c(10, null).b();
            }
        }
        if (!z) {
            y00Var = null;
        }
        l10 l10Var = this.Q;
        if (!Objects.equals(l10Var.d, y00Var)) {
            l10Var.d = y00Var;
            if (y00Var != null) {
                int i = y00Var.c;
                b = 3;
                switch (i) {
                    case 0:
                        ood.f("AudioFocusManager", "Specify a proper usage in the audio attributes for audio focus handling. Using AUDIOFOCUS_GAIN by default.");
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
                        k10.p(i, "Unidentified audio usage: ", "AudioFocusManager");
                        break;
                    case 16:
                        b = 4;
                        break;
                }
                l10Var.f = b;
                p5f.e("Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.", b != 1 || b == 0);
            }
            b = 0;
            l10Var.f = b;
            p5f.e("Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.", b != 1 || b == 0);
        }
        on8 on8Var = this.Y;
        boolean z2 = on8Var.l;
        A0(l10Var.c(on8Var.e, z2), on8Var.n, on8Var.m, z2);
    }

    public final void c(g94 g94Var, int i) {
        this.Z.a(1);
        a67 a67Var = this.I;
        if (i == -1) {
            i = a67Var.c.size();
        }
        u(a67Var.a(i, g94Var.a, g94Var.b), false);
    }

    public final void c0(int i) {
        for (ui9 ui9Var : this.a) {
            di0 di0Var = ui9Var.a;
            byte b = di0Var.b;
            if (b == 1 || b == 2) {
                di0Var.d(10, Integer.valueOf(i));
                di0 di0Var2 = ui9Var.c;
                if (di0Var2 != null) {
                    di0Var2.d(10, Integer.valueOf(i));
                }
            }
        }
    }

    public final void d() {
        for (ui9 ui9Var : this.a) {
            c3a c3aVar = this.U ? this.T : null;
            ui9Var.a.d(18, c3aVar);
            di0 di0Var = ui9Var.c;
            if (di0Var != null) {
                di0Var.d(18, c3aVar);
            }
        }
    }

    public final void d0(boolean z, tt2 tt2Var) {
        if (this.i0 != z) {
            this.i0 = z;
            if (!z) {
                for (ui9 ui9Var : this.a) {
                    ui9Var.n();
                }
            }
        }
        if (tt2Var != null) {
            tt2Var.e();
        }
    }

    public final boolean e() {
        if (this.P) {
            for (ui9 ui9Var : this.a) {
                if (ui9Var.g()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void e0(e94 e94Var) {
        for (ui9 ui9Var : this.a) {
            di0 di0Var = ui9Var.a;
            if (di0Var.b == 4) {
                di0Var.d(23, e94Var);
                di0 di0Var2 = ui9Var.c;
                if (di0Var2 != null) {
                    di0Var2.d(23, e94Var);
                }
            }
        }
    }

    public final void f() {
        di0 di0Var;
        if (this.P && e()) {
            for (ui9 ui9Var : this.a) {
                int c = ui9Var.c();
                pe3 pe3Var = this.y;
                if (ui9Var.g()) {
                    byte b = ui9Var.d;
                    byte b2 = 1;
                    boolean z = b == 5 || b == 2;
                    if (b != 5 && b != 3) {
                        b2 = 0;
                    }
                    if (z) {
                        try {
                            di0Var = ui9Var.a;
                        } catch (RuntimeException e) {
                            ood.d("RendererHolder", "Disable prewarming failed.", e);
                        }
                    } else {
                        di0Var = ui9Var.c;
                        di0Var.getClass();
                    }
                    ui9Var.a(di0Var, pe3Var);
                    try {
                        ui9Var.l(z);
                    } catch (RuntimeException e2) {
                        ood.d("RendererHolder", "Reset prewarming failed.", e2);
                    }
                    ui9Var.d = b2;
                }
                this.l0 -= c - ui9Var.c();
            }
            this.u0 = -9223372036854775807L;
        }
    }

    public final void f0(g94 g94Var) {
        this.Z.a(1);
        int i = g94Var.c;
        vsa vsaVar = g94Var.b;
        ArrayList arrayList = g94Var.a;
        if (i != -1) {
            this.m0 = new k94(new so8(arrayList, vsaVar), g94Var.c, g94Var.d);
        }
        a67 a67Var = this.I;
        ArrayList arrayList2 = a67Var.c;
        a67Var.f(0, arrayList2.size());
        u(a67Var.a(arrayList2.size(), arrayList, vsaVar), false);
    }

    public final void g(int i) {
        ui9[] ui9VarArr = this.a;
        int c = ui9VarArr[i].c();
        ui9 ui9Var = ui9VarArr[i];
        di0 di0Var = ui9Var.a;
        pe3 pe3Var = this.y;
        ui9Var.a(di0Var, pe3Var);
        di0 di0Var2 = ui9Var.c;
        if (di0Var2 != null) {
            byte b = ui9Var.d;
            boolean z = true;
            if (b != 5 && b != 1 && b != 3) {
                z = false;
            }
            ui9Var.a(di0Var2, pe3Var);
            ui9Var.l(false);
            if (z) {
                di0 di0Var3 = ui9Var.a;
                di0Var2.getClass();
                di0Var2.d(17, di0Var3);
            }
        }
        ui9Var.d = (byte) 0;
        G(i, false);
        this.l0 -= c;
    }

    public final void g0(boolean z) {
        this.b0 = z;
        P();
        if (this.c0 && z()) {
            V(true);
            t(false);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:489:0x088a, code lost:
    
        if (r4 >= r5.c) goto L468;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x02f9, code lost:
    
        if (((long) ((r4.e() - r30.n0) / r30.y.j().a)) <= r18) goto L151;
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
        on8 on8Var;
        long j3;
        boolean z4;
        boolean z5;
        long j4;
        boolean z6;
        boolean z7;
        on8 on8Var2;
        int i2;
        byte b;
        long j5;
        sz6 e;
        rz6 rz6Var;
        long j6;
        int i3;
        rz6 d;
        rz6 d2;
        byte b2;
        ui9[] ui9VarArr;
        tz6 tz6Var;
        boolean z8;
        rz6 rz6Var2;
        rz6 rz6Var3;
        int i4;
        rz6 a;
        boolean z9;
        byte b3;
        int i5;
        int i6;
        int i7;
        boolean z10;
        rz6[] rz6VarArr;
        byte b4;
        rz6 rz6Var4;
        byte b5;
        byte b6;
        rz6 c;
        rz6 rz6Var5;
        boolean z11;
        pac pacVar;
        long j7;
        boolean z12;
        this.F.getClass();
        long uptimeMillis = SystemClock.uptimeMillis();
        this.h.g(2);
        on8 on8Var3 = this.Y;
        int i8 = on8Var3.e;
        if (i8 == 1 || i8 == 4) {
            return;
        }
        int i9 = 0;
        if (on8Var3.a.p() || !this.I.l) {
            j = uptimeMillis;
            i = 5;
        } else {
            this.H.r(this.n0);
            tz6 tz6Var2 = this.H;
            rz6 rz6Var6 = tz6Var2.l;
            if (rz6Var6 == null || (!rz6Var6.g.i && rz6Var6.g() && tz6Var2.l.g.e != -9223372036854775807L && tz6Var2.n < 100)) {
                tz6 tz6Var3 = this.H;
                long j8 = this.n0;
                on8 on8Var4 = this.Y;
                j5 = -9223372036854775807L;
                rz6 rz6Var7 = tz6Var3.l;
                if (rz6Var7 == null) {
                    j = uptimeMillis;
                    e = tz6Var3.h(on8Var4.a, on8Var4.b, on8Var4.c, on8Var4.s, -9223372036854775807L);
                } else {
                    j = uptimeMillis;
                    e = tz6Var3.e(on8Var4.a, rz6Var7, j8);
                }
                if (e != null) {
                    tz6 tz6Var4 = this.H;
                    rz6 rz6Var8 = tz6Var4.l;
                    long j9 = rz6Var8 == null ? 1000000000000L : (rz6Var8.p + rz6Var8.g.e) - e.b;
                    int i10 = 0;
                    while (true) {
                        if (i10 >= tz6Var4.q.size()) {
                            rz6Var = null;
                            break;
                        }
                        sz6 sz6Var = ((rz6) tz6Var4.q.get(i10)).g;
                        long j10 = sz6Var.e;
                        long j11 = e.e;
                        if ((j10 == -9223372036854775807L || j10 == j11) && sz6Var.b == e.b && sz6Var.a.equals(e.a)) {
                            rz6Var = (rz6) tz6Var4.q.remove(i10);
                            break;
                        }
                        i10++;
                    }
                    if (rz6Var == null) {
                        l94 l94Var = (l94) tz6Var4.e.b;
                        di0[] di0VarArr = l94Var.b;
                        vf3 vf3Var = l94Var.d;
                        oe3 oe3Var = l94Var.f;
                        jo8 jo8Var = l94Var.L;
                        oe3Var.getClass();
                        j37 j37Var = new j37(oe3Var, jo8Var);
                        a67 a67Var = l94Var.I;
                        pac pacVar2 = l94Var.e;
                        l94Var.t0.getClass();
                        rz6Var = new rz6(di0VarArr, j9, vf3Var, j37Var, a67Var, e, pacVar2);
                    } else {
                        rz6Var.g = e;
                        rz6Var.p = j9;
                    }
                    rz6 rz6Var9 = tz6Var4.l;
                    if (rz6Var9 == null) {
                        tz6Var4.i = rz6Var;
                        Arrays.fill(tz6Var4.j, rz6Var);
                        Arrays.fill(tz6Var4.k, rz6Var);
                    } else if (rz6Var != rz6Var9.m) {
                        rz6Var9.b();
                        rz6Var9.m = rz6Var;
                        rz6Var9.c();
                    }
                    tz6Var4.o = null;
                    tz6Var4.l = rz6Var;
                    tz6Var4.n++;
                    tz6Var4.q();
                    if (!rz6Var.d) {
                        long j12 = e.b;
                        rz6Var.d = true;
                        rz6Var.a.q(this, j12);
                    } else if (rz6Var.e) {
                        this.h.c(8, rz6Var.a).b();
                    }
                    if (this.H.i == rz6Var) {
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
            tz6 tz6Var5 = this.H;
            long j13 = 10000000;
            if (!this.c0 && this.P && !this.v0 && !e() && (c = tz6Var5.c()) != null && c == tz6Var5.d() && (rz6Var5 = c.m) != null && (z11 = rz6Var5.e)) {
                p5f.p(z11);
                if (((long) ((rz6Var5.e() - this.n0) / this.y.j().a)) > 10000000) {
                    j6 = 10000000;
                    i3 = 0;
                } else {
                    int i11 = 0;
                    while (true) {
                        rz6[] rz6VarArr2 = tz6Var5.k;
                        if (i11 >= rz6VarArr2.length) {
                            break;
                        }
                        rz6 rz6Var10 = rz6VarArr2[i11];
                        rz6Var10.getClass();
                        rz6VarArr2[i11] = rz6Var10.m;
                        tz6Var5.q();
                        i11++;
                    }
                    ui9[] ui9VarArr2 = this.a;
                    i9 = 0;
                    rz6 c2 = tz6Var5.c();
                    if (c2 != null) {
                        pac pacVar3 = c2.o;
                        boolean z13 = false;
                        while (i9 < ui9VarArr2.length) {
                            if (pacVar3.q(i9)) {
                                ui9 ui9Var = ui9VarArr2[i9];
                                if (ui9Var.c == null || ui9Var.g()) {
                                    pacVar = pacVar3;
                                    j7 = j13;
                                    z12 = false;
                                } else {
                                    ui9 ui9Var2 = ui9VarArr2[i9];
                                    p5f.p(!ui9Var2.g());
                                    if (ui9.k(ui9Var2.a)) {
                                        ui9Var2.d = (byte) 4;
                                    } else {
                                        di0 di0Var = ui9Var2.c;
                                        if (di0Var != null && di0Var.n != 0) {
                                            ui9Var2.d = (byte) 5;
                                        } else if (ui9Var2.d == 0) {
                                            ui9Var2.d = (byte) 2;
                                        } else {
                                            ui9Var2.d = (byte) 3;
                                        }
                                    }
                                    pacVar = pacVar3;
                                    j7 = j13;
                                    z12 = false;
                                    i(c2, i9, false, c2.e());
                                }
                            } else {
                                pacVar = pacVar3;
                                j7 = j13;
                                z12 = z13;
                            }
                            i9++;
                            z13 = z12;
                            pacVar3 = pacVar;
                            j13 = j7;
                        }
                        j6 = j13;
                        boolean z14 = z13;
                        i3 = z14;
                        if (e()) {
                            this.u0 = c2.a.p();
                            i3 = z14;
                            if (!c2.g()) {
                                tz6Var5.s(c2);
                                t(z14);
                                C();
                                i3 = z14;
                            }
                        }
                    }
                }
                boolean z15 = this.P;
                ui9[] ui9VarArr3 = this.a;
                tz6 tz6Var6 = this.H;
                d = tz6Var6.d();
                if (d != null) {
                    if (d.m != null && !this.c0) {
                        rz6 d3 = tz6Var6.d();
                        if (d3.e) {
                            ui9[] ui9VarArr4 = this.a;
                            int length = ui9VarArr4.length;
                            int i12 = i3;
                            while (true) {
                                if (i12 < length) {
                                    ui9 ui9Var3 = ui9VarArr4[i12];
                                    if (!ui9Var3.e(d3, ui9Var3.a) || !ui9Var3.e(d3, ui9Var3.c)) {
                                        break;
                                    } else {
                                        i12++;
                                    }
                                } else if (!e() || tz6Var6.c() != tz6Var6.d()) {
                                    rz6 rz6Var11 = d.m;
                                    if (rz6Var11.e || this.n0 >= rz6Var11.e()) {
                                        boolean z16 = d.m.e;
                                        if (z16) {
                                            p5f.p(z16);
                                        }
                                        pac pacVar4 = d.o;
                                        int i13 = i3;
                                        while (true) {
                                            rz6VarArr = tz6Var6.j;
                                            if (i13 >= rz6VarArr.length) {
                                                break;
                                            }
                                            rz6[] rz6VarArr3 = tz6Var6.k;
                                            rz6 rz6Var12 = rz6VarArr3[i13];
                                            rz6 rz6Var13 = rz6VarArr[i13];
                                            if (rz6Var12 == rz6Var13) {
                                                rz6Var13.getClass();
                                                rz6VarArr3[i13] = rz6Var13.m;
                                            }
                                            rz6 rz6Var14 = rz6VarArr[i13];
                                            rz6Var14.getClass();
                                            rz6VarArr[i13] = rz6Var14.m;
                                            tz6Var6.q();
                                            rz6VarArr[i13].getClass();
                                            i13++;
                                        }
                                        rz6 rz6Var15 = rz6VarArr[i3];
                                        rz6Var15.getClass();
                                        pac pacVar5 = rz6Var15.o;
                                        o0c o0cVar = this.Y.a;
                                        long j14 = j5;
                                        C0(o0cVar, rz6Var15.g.a, o0cVar, d.g.a, -9223372036854775807L, false);
                                        if (rz6Var15.e && ((z15 && this.u0 != j14) || rz6Var15.a.p() != j14)) {
                                            this.u0 = j14;
                                            boolean z17 = z15 && !this.v0;
                                            if (z17) {
                                                int i14 = 0;
                                                while (true) {
                                                    if (i14 >= ui9VarArr3.length) {
                                                        break;
                                                    }
                                                    boolean q = pacVar5.q(i14);
                                                    n94[] n94VarArr = (n94[]) pacVar5.d;
                                                    if (q && ui9VarArr3[i14].a.b != -2 && !gm7.a(n94VarArr[i14].n().t, n94VarArr[i14].n().l) && !ui9VarArr3[i14].g()) {
                                                        z17 = false;
                                                        break;
                                                    }
                                                    i14++;
                                                }
                                            }
                                            if (!z17) {
                                                long e2 = rz6Var15.e();
                                                int length2 = ui9VarArr3.length;
                                                int i15 = 0;
                                                while (i15 < length2) {
                                                    ui9 ui9Var4 = ui9VarArr3[i15];
                                                    di0 di0Var2 = ui9Var4.c;
                                                    di0 di0Var3 = ui9Var4.a;
                                                    if (ui9.k(di0Var3) && (b6 = ui9Var4.d) != 5 && b6 != 2) {
                                                        ui9.o(di0Var3, e2);
                                                    }
                                                    if (di0Var2 == null || di0Var2.n == 0 || (b5 = ui9Var4.d) == 4 || b5 == 3) {
                                                        rz6Var4 = rz6Var15;
                                                    } else {
                                                        rz6Var4 = rz6Var15;
                                                        ui9.o(di0Var2, e2);
                                                    }
                                                    i15++;
                                                    rz6Var15 = rz6Var4;
                                                }
                                                rz6 rz6Var16 = rz6Var15;
                                                if (!rz6Var16.g()) {
                                                    tz6Var6.s(rz6Var16);
                                                    t(false);
                                                    C();
                                                }
                                            }
                                        }
                                        for (ui9 ui9Var5 : ui9VarArr3) {
                                            long e3 = rz6Var15.e();
                                            di0 di0Var4 = ui9Var5.a;
                                            int i16 = ui9Var5.b;
                                            boolean q2 = pacVar4.q(i16);
                                            boolean q3 = pacVar5.q(i16);
                                            di0 di0Var5 = ui9Var5.c;
                                            if (di0Var5 == null || (b4 = ui9Var5.d) == 4 || b4 == 3 || (b4 == 0 && ui9.k(di0Var4))) {
                                                di0Var5 = di0Var4;
                                            }
                                            if (q2 && !di0Var5.E) {
                                                boolean z18 = di0Var4.b == -2;
                                                ti9 ti9Var = ((ti9[]) pacVar4.c)[i16];
                                                ti9 ti9Var2 = ((ti9[]) pacVar5.c)[i16];
                                                if (!q3 || !Objects.equals(ti9Var2, ti9Var) || z18 || ui9Var5.g()) {
                                                    ui9.o(di0Var5, e3);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else if (d.g.i || this.c0) {
                        for (ui9 ui9Var6 : ui9VarArr3) {
                            if (ui9Var6.i(d)) {
                                di0 d4 = ui9Var6.d(d);
                                d4.getClass();
                                if (d4.m()) {
                                    long j15 = d.g.e;
                                    long j16 = (j15 == j5 || j15 == Long.MIN_VALUE) ? j5 : j15 + d.p;
                                    di0 d5 = ui9Var6.d(d);
                                    d5.getClass();
                                    ui9.o(d5, j16);
                                }
                            }
                        }
                    }
                }
                tz6 tz6Var7 = this.H;
                d2 = tz6Var7.d();
                if (d2 != null && tz6Var7.i != d2) {
                    for (i7 = 0; i7 < this.a.length; i7++) {
                        if (!d2.h[i7]) {
                            rz6 d6 = tz6Var7.d();
                            pac pacVar6 = d6.o;
                            ui9[] ui9VarArr5 = this.a;
                            boolean z19 = true;
                            for (ui9 ui9Var7 : ui9VarArr5) {
                                int c3 = ui9Var7.c();
                                pe3 pe3Var = this.y;
                                int m = ui9Var7.m(ui9Var7.a, d6, pacVar6, pe3Var);
                                int m2 = ui9Var7.m(ui9Var7.c, d6, pacVar6, pe3Var);
                                if (m == 1) {
                                    m = m2;
                                }
                                if ((m & 2) != 0 && (z10 = this.k0) && z10) {
                                    this.k0 = false;
                                    if (this.Y.p) {
                                        this.h.h(2);
                                    }
                                }
                                this.l0 -= c3 - ui9Var7.c();
                                z19 &= (m & 1) != 0;
                            }
                            if (z19) {
                                for (int i17 = 0; i17 < ui9VarArr5.length; i17++) {
                                    if (pacVar6.q(i17) && !ui9VarArr5[i17].i(d6)) {
                                        i(d6, i17, false, d6.e());
                                    }
                                }
                            }
                            b2 = 3;
                            if (z19) {
                                a0(tz6Var7.d());
                            }
                            ui9VarArr = this.a;
                            tz6Var = this.H;
                            z8 = false;
                            loop9: while (s0() && !this.c0 && (rz6Var2 = tz6Var.i) != null && (rz6Var3 = rz6Var2.m) != null && this.n0 >= rz6Var3.e()) {
                                for (i4 = 0; i4 < this.a.length; i4++) {
                                    if (!rz6Var3.h[i4]) {
                                        break loop9;
                                    }
                                }
                                if (z8) {
                                    E(-1);
                                }
                                this.v0 = false;
                                a = tz6Var.a();
                                a.getClass();
                                if (this.Y.b.a.equals(a.g.a.a)) {
                                    n57 n57Var = this.Y.b;
                                    if (n57Var.b == -1) {
                                        n57 n57Var2 = a.g.a;
                                        if (n57Var2.b == -1 && n57Var.e != n57Var2.e) {
                                            z9 = true;
                                            sz6 sz6Var2 = a.g;
                                            n57 n57Var3 = sz6Var2.a;
                                            boolean z20 = z9;
                                            long j17 = sz6Var2.b;
                                            b3 = b2;
                                            this.Y = x(n57Var3, j17, sz6Var2.d, j17, !z20, 0);
                                            P();
                                            B0();
                                            for (i5 = 0; i5 < ui9VarArr.length; i5++) {
                                                if ((!this.P ? false : this.a[i5].g()) && a == tz6Var.k[i5]) {
                                                    ui9 ui9Var8 = ui9VarArr[i5];
                                                    byte b7 = ui9Var8.d;
                                                    if (b7 == 4 || b7 == 5) {
                                                        boolean z21 = b7 == 5;
                                                        di0 di0Var6 = ui9Var8.a;
                                                        di0 di0Var7 = ui9Var8.c;
                                                        if (z21) {
                                                            di0Var7.getClass();
                                                            di0Var7.d(17, di0Var6);
                                                        } else {
                                                            di0Var7.getClass();
                                                            di0Var6.d(17, di0Var7);
                                                        }
                                                        ui9Var8.d = ui9Var8.d == 5 ? (byte) 0 : (byte) 1;
                                                    } else if (b7 == 2) {
                                                        ui9Var8.d = (byte) 0;
                                                    } else if (b7 == b3) {
                                                        ui9Var8.d = (byte) 1;
                                                    }
                                                }
                                            }
                                            if (this.Y.e == b3) {
                                                u0();
                                            }
                                            pac pacVar7 = tz6Var.i.o;
                                            for (i6 = 0; i6 < ui9VarArr.length; i6++) {
                                                if (pacVar7.q(i6)) {
                                                    ui9 ui9Var9 = ui9VarArr[i6];
                                                    di0 di0Var8 = ui9Var9.c;
                                                    di0 di0Var9 = ui9Var9.a;
                                                    if (ui9.k(di0Var9)) {
                                                        di0Var9.f();
                                                    } else if (di0Var8 != null && di0Var8.n != 0) {
                                                        di0Var8.f();
                                                    }
                                                }
                                            }
                                            b2 = b3;
                                            z8 = true;
                                        }
                                    }
                                }
                                z9 = false;
                                sz6 sz6Var22 = a.g;
                                n57 n57Var32 = sz6Var22.a;
                                boolean z202 = z9;
                                long j172 = sz6Var22.b;
                                b3 = b2;
                                this.Y = x(n57Var32, j172, sz6Var22.d, j172, !z202, 0);
                                P();
                                B0();
                                while (i5 < ui9VarArr.length) {
                                }
                                if (this.Y.e == b3) {
                                }
                                pac pacVar72 = tz6Var.i.o;
                                while (i6 < ui9VarArr.length) {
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
                ui9VarArr = this.a;
                tz6Var = this.H;
                z8 = false;
                loop9: while (s0()) {
                    while (i4 < this.a.length) {
                    }
                    if (z8) {
                    }
                    this.v0 = false;
                    a = tz6Var.a();
                    a.getClass();
                    if (this.Y.b.a.equals(a.g.a.a)) {
                    }
                    z9 = false;
                    sz6 sz6Var222 = a.g;
                    n57 n57Var322 = sz6Var222.a;
                    boolean z2022 = z9;
                    long j1722 = sz6Var222.b;
                    b3 = b2;
                    this.Y = x(n57Var322, j1722, sz6Var222.d, j1722, !z2022, 0);
                    P();
                    B0();
                    while (i5 < ui9VarArr.length) {
                    }
                    if (this.Y.e == b3) {
                    }
                    pac pacVar722 = tz6Var.i.o;
                    while (i6 < ui9VarArr.length) {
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
            ui9[] ui9VarArr32 = this.a;
            tz6 tz6Var62 = this.H;
            d = tz6Var62.d();
            if (d != null) {
            }
            tz6 tz6Var72 = this.H;
            d2 = tz6Var72.d();
            if (d2 != null) {
                while (i7 < this.a.length) {
                }
            }
            b2 = 3;
            ui9VarArr = this.a;
            tz6Var = this.H;
            z8 = false;
            loop9: while (s0()) {
            }
            i = 5;
            this.t0.getClass();
        }
        rz6 rz6Var17 = this.H.i;
        long j18 = j;
        if (rz6Var17 == null) {
            U(j18);
            return;
        }
        Trace.beginSection("doSomeWork");
        B0();
        if (rz6Var17.e) {
            this.F.getClass();
            this.o0 = wkc.T(SystemClock.elapsedRealtime());
            rz6Var17.a.m(this.Y.s - this.x);
            int i18 = 0;
            boolean z22 = false;
            z = true;
            z2 = true;
            while (true) {
                ui9[] ui9VarArr6 = this.a;
                if (i18 >= ui9VarArr6.length) {
                    break;
                }
                ui9 ui9Var10 = ui9VarArr6[i18];
                if (ui9Var10.c() == 0) {
                    G(i18, false);
                } else {
                    long j19 = this.n0;
                    long j20 = this.o0;
                    di0 di0Var10 = ui9Var10.c;
                    di0 di0Var11 = ui9Var10.a;
                    if (ui9.k(di0Var11)) {
                        di0Var11.B(j19, j20);
                    }
                    if (di0Var10 != null && di0Var10.n != 0) {
                        di0Var10.B(j19, j20);
                    }
                    boolean z23 = z2 && ui9Var10.f();
                    boolean z24 = (this.V && ui9Var10.j() && ((b = ui9Var10.a.b) == 2 || b == 4) && !ui9Var10.f()) ? true : z22;
                    di0 d7 = ui9Var10.d(rz6Var17);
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
            rz6Var17.a.k();
            z = true;
            z2 = true;
        }
        long j21 = rz6Var17.g.e;
        if (z2 && rz6Var17.e) {
            j2 = -9223372036854775807L;
            if (j21 == -9223372036854775807L || j21 <= this.Y.s) {
                z3 = true;
                if (z3 && this.c0) {
                    this.c0 = false;
                    int i19 = this.Y.n;
                    this.Z.a(0);
                    A0(this.Q.c(this.Y.e, false), i19, i, false);
                }
                if (z3 || !rz6Var17.g.i) {
                    on8Var = this.Y;
                    if (on8Var.e != 2) {
                        tz6 tz6Var8 = this.H;
                        if (this.l0 == 0) {
                            z6 = B();
                            j3 = j2;
                        } else {
                            if (z) {
                                if (on8Var.g) {
                                    rz6 rz6Var18 = tz6Var8.i;
                                    long j22 = t0(on8Var.a, rz6Var18.g.a) ? this.J.h : j2;
                                    rz6 rz6Var19 = tz6Var8.l;
                                    boolean z26 = rz6Var19.g() && rz6Var19.g.i;
                                    boolean z27 = rz6Var19.g.a.c() && !rz6Var19.e;
                                    if (!z26 && !z27) {
                                        long n = n(rz6Var19.d());
                                        oe3 oe3Var2 = this.f;
                                        jo8 jo8Var2 = this.L;
                                        o0c o0cVar2 = this.Y.a;
                                        n57 n57Var4 = rz6Var18.g.a;
                                        float f = this.y.j().a;
                                        j3 = j2;
                                        boolean z28 = this.Y.l;
                                        boolean z29 = this.d0;
                                        oe3Var2.getClass();
                                        long j23 = j22;
                                        ty6 ty6Var = o0cVar2.m(o0cVar2.g(n57Var4.a, oe3Var2.b).c, oe3Var2.a, 0L).b.b;
                                        if (ty6Var != null) {
                                            String scheme = ty6Var.a.getScheme();
                                            if (TextUtils.isEmpty(scheme) || oe3.q.contains(scheme)) {
                                                z5 = true;
                                                long H = wkc.H(n, f);
                                                j4 = !z29 ? z5 ? oe3Var2.k : oe3Var2.j : z5 ? oe3Var2.i : oe3Var2.h;
                                                if (j23 != j3) {
                                                    j4 = Math.min(j23 / 2, j4);
                                                }
                                                if (j4 > 0 && H < j4) {
                                                    if (!(!z5 ? oe3Var2.l : false)) {
                                                        int b8 = oe3Var2.b(jo8Var2);
                                                        ne3 ne3Var = (ne3) oe3Var2.o.get(jo8Var2);
                                                        ne3Var.getClass();
                                                    }
                                                }
                                                z6 = true;
                                            }
                                        }
                                        z5 = false;
                                        long H2 = wkc.H(n, f);
                                        if (!z29) {
                                        }
                                        if (j23 != j3) {
                                        }
                                        if (j4 > 0) {
                                            if (!(!z5 ? oe3Var2.l : false)) {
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
                                pe3 pe3Var2 = this.y;
                                z4 = true;
                                pe3Var2.b = true;
                                ((yg2) pe3Var2.c).b();
                                u0();
                                if (this.Y.e == 2) {
                                    int i20 = 0;
                                    while (true) {
                                        ui9[] ui9VarArr7 = this.a;
                                        if (i20 >= ui9VarArr7.length) {
                                            break;
                                        }
                                        if (ui9VarArr7[i20].i(rz6Var17)) {
                                            F(i20);
                                        }
                                        i20++;
                                    }
                                    on8 on8Var5 = this.Y;
                                    if (!on8Var5.g && on8Var5.r < 500000 && y(this.H.l) && s0()) {
                                        long j24 = this.s0;
                                        ipb ipbVar = this.F;
                                        if (j24 == -9223372036854775807L) {
                                            ipbVar.getClass();
                                            this.s0 = SystemClock.elapsedRealtime();
                                        } else {
                                            ipbVar.getClass();
                                            if (SystemClock.elapsedRealtime() - this.s0 >= 4000) {
                                                throw new mmb(0, 4000);
                                            }
                                        }
                                        boolean z30 = (s0() || this.Y.e != 3) ? false : z4;
                                        z7 = (!this.k0 && this.j0 && z30) ? z4 : false;
                                        on8Var2 = this.Y;
                                        if (on8Var2.p != z7) {
                                            on8Var2 = on8Var2.i(z7);
                                            this.Y = on8Var2;
                                        }
                                        this.j0 = false;
                                        if (!z7 && (i2 = on8Var2.e) != 4 && (z30 || i2 == 2 || (i2 == 3 && this.l0 != 0))) {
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
                                on8Var2 = this.Y;
                                if (on8Var2.p != z7) {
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
                            for (rz6 rz6Var20 = this.H.i; rz6Var20 != null; rz6Var20 = rz6Var20.m) {
                                for (n94 n94Var : (n94[]) rz6Var20.o.d) {
                                    if (n94Var != null) {
                                        n94Var.t();
                                    }
                                }
                            }
                            me3 me3Var = this.J;
                            long j25 = me3Var.h;
                            if (j25 != j3) {
                                long j26 = j25 + me3Var.b;
                                me3Var.h = j26;
                                long j27 = me3Var.g;
                                if (j27 != j3 && j26 > j27) {
                                    me3Var.h = j27;
                                }
                                me3Var.l = j3;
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
                    on8Var2 = this.Y;
                    if (on8Var2.p != z7) {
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
                on8Var2 = this.Y;
                if (on8Var2.p != z7) {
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
        on8Var = this.Y;
        if (on8Var.e != 2) {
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
        on8Var2 = this.Y;
        if (on8Var2.p != z7) {
        }
        this.j0 = false;
        if (!z7) {
        }
        Trace.endSection();
    }

    public final void h0(pn8 pn8Var) {
        this.h.g(16);
        pe3 pe3Var = this.y;
        pe3Var.c(pn8Var);
        pn8 j = pe3Var.j();
        w(j, j.a, true, true);
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        kpb kpbVar;
        int i;
        rz6 rz6Var;
        n57 n57Var;
        int i2;
        try {
            switch (message.what) {
                case 1:
                    boolean z = message.arg1 != 0;
                    int i3 = message.arg2;
                    this.Z.a(1);
                    A0(this.Q.c(this.Y.e, z), i3 >> 4, i3 & 15, z);
                    break;
                case 2:
                    h();
                    break;
                case 3:
                    W((k94) message.obj);
                    break;
                case 4:
                    h0((pn8) message.obj);
                    break;
                case 5:
                    this.S = (x6a) message.obj;
                    break;
                case 6:
                    v0(false, true);
                    break;
                case 7:
                    K((tt2) message.obj);
                    return true;
                case 8:
                    v((qz6) message.obj);
                    break;
                case 9:
                    r((qz6) message.obj);
                    break;
                case 10:
                    this.d.i((oac) message.obj);
                    N();
                    break;
                case 11:
                    j0(message.arg1);
                    break;
                case 12:
                    m0(message.arg1 != 0);
                    break;
                case 13:
                    d0(message.arg1 != 0, (tt2) message.obj);
                    break;
                case 14:
                    Y((no8) message.obj);
                    break;
                case 15:
                    Z((no8) message.obj);
                    break;
                case 16:
                    pn8 pn8Var = (pn8) message.obj;
                    w(pn8Var, pn8Var.a, true, false);
                    break;
                case 17:
                    f0((g94) message.obj);
                    break;
                case 18:
                    c((g94) message.obj, message.arg1);
                    break;
                case 19:
                    I((h94) message.obj);
                    break;
                case 20:
                    M(message.arg1, message.arg2, (vsa) message.obj);
                    break;
                case 21:
                    n0((vsa) message.obj);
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
                    i0((p84) message.obj);
                    break;
                case 29:
                    J();
                    break;
                case dv7.S /* 30 */:
                    Pair pair = (Pair) message.obj;
                    q0(pair.first, (tt2) pair.second);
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
                    p0((lnc) message.obj);
                    break;
                case 36:
                    k0(((Boolean) message.obj).booleanValue());
                    break;
                case 37:
                    this.V = false;
                    k94 k94Var = this.W;
                    if (k94Var != null) {
                        W(k94Var);
                        this.W = null;
                        break;
                    }
                    break;
                case 38:
                    l0((c3a) message.obj);
                    break;
                case 39:
                    e0((e94) message.obj);
                    break;
                case 40:
                    c0(message.arg1);
                    break;
                default:
                    return false;
            }
        } catch (c68 e) {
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
            n84 n84Var = new n84(2, e2, ((e2 instanceof IllegalStateException) || (e2 instanceof IllegalArgumentException)) ? 1004 : 1000);
            ood.d("ExoPlayerImplInternal", "Playback error", n84Var);
            v0(true, false);
            this.Y = this.Y.f(n84Var);
        } catch (n84 e3) {
            e = e3;
            byte b2 = e.d;
            tz6 tz6Var = this.H;
            if (b2 == 1 && e.r == null) {
                ui9 ui9Var = this.a[e.f];
                rz6 rz6Var2 = tz6Var.i;
                while (true) {
                    if (rz6Var2 == null) {
                        rz6Var2 = tz6Var.d();
                        break;
                    }
                    if (ui9Var.i(rz6Var2)) {
                        break;
                    }
                    rz6Var2 = rz6Var2.m;
                }
                if (rz6Var2 != null) {
                    e = e.a(rz6Var2.g.a);
                }
            }
            int i4 = e.f;
            byte b3 = e.d;
            kpb kpbVar2 = this.h;
            if (b3 == 1 && (n57Var = e.r) != null && A(i4, n57Var)) {
                this.v0 = true;
                f();
                rz6 k = tz6Var.k(i4);
                rz6 rz6Var3 = tz6Var.i;
                if (rz6Var3 != k) {
                    while (rz6Var3 != null) {
                        rz6 rz6Var4 = rz6Var3.m;
                        if (rz6Var4 == k) {
                            break;
                        }
                        rz6Var3 = rz6Var4;
                    }
                }
                tz6Var.s(rz6Var3);
                if (this.Y.e != 4) {
                    C();
                    kpbVar2.h(2);
                }
            } else {
                n84 n84Var2 = this.r0;
                if (n84Var2 != null) {
                    n84Var2.addSuppressed(e);
                    e = this.r0;
                }
                if (e.d != 1 || tz6Var.i == tz6Var.f()) {
                    kpbVar = kpbVar2;
                } else {
                    rz6 rz6Var5 = tz6Var.i;
                    while (true) {
                        if (rz6Var5 == null) {
                            rz6Var5 = tz6Var.d();
                            break;
                        }
                        if (rz6Var5.g.a.equals(e.r)) {
                            break;
                        }
                        rz6Var5 = rz6Var5.m;
                    }
                    while (true) {
                        rz6Var = tz6Var.i;
                        if (rz6Var == rz6Var5) {
                            break;
                        }
                        tz6Var.a();
                    }
                    p5f.k(rz6Var);
                    E(message.what);
                    sz6 sz6Var = rz6Var.g;
                    n57 n57Var2 = sz6Var.a;
                    long j = sz6Var.b;
                    kpbVar = kpbVar2;
                    this.Y = x(n57Var2, j, sz6Var.d, j, true, 0);
                }
                if (e.s && (this.r0 == null || (i = e.a) == 5004 || i == 5003)) {
                    ood.g("ExoPlayerImplInternal", "Recoverable renderer error", e);
                    if (this.r0 == null) {
                        this.r0 = e;
                    }
                    jpb c = kpbVar.c(25, e);
                    Handler handler = kpbVar.a;
                    Message message2 = c.a;
                    message2.getClass();
                    handler.sendMessageAtFrontOfQueue(message2);
                    c.a();
                } else {
                    ood.d("ExoPlayerImplInternal", "Playback error", e);
                    v0(true, false);
                    this.Y = this.Y.f(e);
                }
            }
        } catch (si0 e4) {
            s(e4, 1002);
        } catch (t93 e5) {
            s(e5, e5.a);
        } catch (tt3 e6) {
            s(e6, e6.a);
        } catch (IOException e7) {
            s(e7, 2000);
        }
        E(message.what);
        return true;
    }

    public final void i(rz6 rz6Var, int i, boolean z, long j) {
        ui9 ui9Var = this.a[i];
        boolean j2 = ui9Var.j();
        di0 di0Var = ui9Var.a;
        if (j2) {
            return;
        }
        boolean z2 = rz6Var == this.H.i;
        pac pacVar = rz6Var.o;
        ti9 ti9Var = ((ti9[]) pacVar.c)[i];
        n94 n94Var = ((n94[]) pacVar.d)[i];
        boolean z3 = s0() && this.Y.e == 3;
        boolean z4 = !z && z3;
        this.l0++;
        x0a x0aVar = rz6Var.c[i];
        long j3 = rz6Var.p;
        n57 n57Var = rz6Var.g.a;
        di0 di0Var2 = ui9Var.c;
        int length = n94Var != null ? n94Var.length() : 0;
        ur4[] ur4VarArr = new ur4[length];
        for (int i2 = 0; i2 < length; i2++) {
            n94Var.getClass();
            ur4VarArr[i2] = n94Var.i(i2);
        }
        byte b = ui9Var.d;
        pe3 pe3Var = this.y;
        if (b == 0 || b == 2 || b == 5) {
            ui9Var.e = true;
            p5f.p(di0Var.n == 0);
            di0Var.d = ti9Var;
            di0Var.H = n57Var;
            di0Var.n = (byte) 1;
            di0Var.r(z4, z2);
            di0Var.C(ur4VarArr, x0aVar, j, j3, n57Var);
            di0Var.D(j, z4, true);
            pe3Var.f(di0Var);
        } else {
            ui9Var.f = true;
            di0Var2.getClass();
            p5f.p(di0Var2.n == 0);
            di0Var2.d = ti9Var;
            di0Var2.H = n57Var;
            di0Var2.n = (byte) 1;
            di0Var2.r(z4, z2);
            di0Var2.C(ur4VarArr, x0aVar, j, j3, n57Var);
            di0Var2.D(j, z4, true);
            pe3Var.f(di0Var2);
        }
        f94 f94Var = new f94(this);
        di0 d = ui9Var.d(rz6Var);
        d.getClass();
        d.d(11, f94Var);
        if (z3 && z2) {
            ui9Var.p();
        }
    }

    public final void i0(p84 p84Var) {
        this.t0 = p84Var;
        o0c o0cVar = this.Y.a;
        tz6 tz6Var = this.H;
        tz6Var.getClass();
        p84Var.getClass();
        if (tz6Var.q.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < tz6Var.q.size(); i++) {
            ((rz6) tz6Var.q.get(i)).i();
        }
        tz6Var.q = arrayList;
        tz6Var.m = null;
        tz6Var.p();
    }

    public final void j(long j, boolean[] zArr) {
        ui9[] ui9VarArr;
        l94 l94Var;
        long j2;
        p5f.p(!z());
        rz6 d = this.H.d();
        pac pacVar = d.o;
        int i = 0;
        while (true) {
            ui9VarArr = this.a;
            if (i >= ui9VarArr.length) {
                break;
            }
            if (!pacVar.q(i)) {
                ui9VarArr[i].n();
            }
            i++;
        }
        int i2 = 0;
        while (i2 < ui9VarArr.length) {
            if (!pacVar.q(i2) || ui9VarArr[i2].i(d)) {
                l94Var = this;
                j2 = j;
            } else {
                l94Var = this;
                j2 = j;
                l94Var.i(d, i2, zArr[i2], j2);
            }
            i2++;
            this = l94Var;
            j = j2;
        }
    }

    public final void j0(int i) {
        this.g0 = i;
        o0c o0cVar = this.Y.a;
        tz6 tz6Var = this.H;
        tz6Var.g = i;
        int w = tz6Var.w(o0cVar);
        if ((w & 1) != 0) {
            V(true);
        } else if ((w & 2) != 0) {
            f();
        }
        t(false);
    }

    public final long k(o0c o0cVar, Object obj, long j) {
        l0c l0cVar = this.w;
        int i = o0cVar.g(obj, l0cVar).c;
        n0c n0cVar = this.s;
        o0cVar.n(i, n0cVar);
        if (n0cVar.e != -9223372036854775807L && n0cVar.a() && n0cVar.h) {
            return wkc.T(wkc.E(n0cVar.f) - n0cVar.e) - (j + l0cVar.e);
        }
        return -9223372036854775807L;
    }

    public final void k0(boolean z) {
        if (!z) {
            k94 k94Var = this.W;
            kpb kpbVar = this.h;
            if (k94Var != null && this.V && !kpbVar.a.hasMessages(37)) {
                this.X++;
            }
            int i = this.X;
            if (i > 0) {
                this.O.e(new v23((Object) this, i, (byte) 8));
            }
            this.X = 0;
            this.V = false;
            kpbVar.g(37);
            k94 k94Var2 = this.W;
            if (k94Var2 != null) {
                W(k94Var2);
                this.W = null;
                this.V = false;
            }
        }
        this.U = z;
        d();
    }

    public final Pair l(o0c o0cVar) {
        long j = 0;
        if (o0cVar.p()) {
            return Pair.create(on8.u, 0L);
        }
        int a = o0cVar.a(this.h0);
        Pair i = o0cVar.i(this.s, this.w, a, -9223372036854775807L);
        n57 u = this.H.u(this.Y, o0cVar, i.first, 0L, true, false);
        long longValue = ((Long) i.second).longValue();
        if (u.c()) {
            Object obj = u.a;
            l0c l0cVar = this.w;
            o0cVar.g(obj, l0cVar);
            if (u.c == l0cVar.e(u.b)) {
                ga gaVar = ga.c;
            }
        } else {
            j = longValue;
        }
        return Pair.create(u, Long.valueOf(j));
    }

    public final void l0(c3a c3aVar) {
        this.T = c3aVar;
        d();
    }

    public final long m(rz6 rz6Var, int i) {
        if (rz6Var == null) {
            return 0L;
        }
        if (rz6Var.e) {
            ui9[] ui9VarArr = this.a;
            if (ui9VarArr[i].i(rz6Var)) {
                di0 d = ui9VarArr[i].d(rz6Var);
                Objects.requireNonNull(d);
                return d.y;
            }
        }
        return rz6Var.p;
    }

    public final void m0(boolean z) {
        this.h0 = z;
        o0c o0cVar = this.Y.a;
        tz6 tz6Var = this.H;
        tz6Var.h = z;
        int w = tz6Var.w(o0cVar);
        if ((w & 1) != 0) {
            V(true);
        } else if ((w & 2) != 0) {
            f();
        }
        t(false);
    }

    public final long n(long j) {
        rz6 rz6Var = this.H.l;
        if (rz6Var == null) {
            return 0L;
        }
        return Math.max(0L, j - (this.n0 - rz6Var.p));
    }

    public final void n0(vsa vsaVar) {
        this.Z.a(1);
        a67 a67Var = this.I;
        int size = a67Var.c.size();
        if (vsaVar.c() != size) {
            vsaVar = vsaVar.a().b(0, size);
        }
        a67Var.k = vsaVar;
        u(a67Var.b(), false);
    }

    @Override // hga
    public final void o(iga igaVar) {
        this.h.c(9, (qz6) igaVar).b();
    }

    public final void o0(int i) {
        on8 on8Var = this.Y;
        if (on8Var.e != i) {
            if (i != 2) {
                this.s0 = -9223372036854775807L;
            }
            if (i != 3 && on8Var.p) {
                on8Var = on8Var.i(false);
                this.Y = on8Var;
            }
            this.Y = on8Var.h(i);
        }
    }

    public final void p(int i) {
        on8 on8Var = this.Y;
        A0(i, on8Var.n, on8Var.m, on8Var.l);
    }

    public final void p0(lnc lncVar) {
        for (ui9 ui9Var : this.a) {
            di0 di0Var = ui9Var.a;
            byte b = di0Var.b;
            if (b == 2 || b == 4) {
                di0Var.d(7, lncVar);
                di0 di0Var2 = ui9Var.c;
                if (di0Var2 != null) {
                    di0Var2.d(7, lncVar);
                }
            }
        }
    }

    public final void q() {
        r0(this.w0);
    }

    public final void q0(Object obj, tt2 tt2Var) {
        for (ui9 ui9Var : this.a) {
            di0 di0Var = ui9Var.a;
            if (di0Var.b == 2) {
                byte b = ui9Var.d;
                if (b == 5 || b == 3 || b == 1) {
                    di0 di0Var2 = ui9Var.c;
                    di0Var2.getClass();
                    di0Var2.d(1, obj);
                } else {
                    di0Var.d(1, obj);
                }
            }
        }
        int i = this.Y.e;
        if (i == 3 || i == 2) {
            this.h.h(2);
        }
        if (tt2Var != null) {
            tt2Var.e();
        }
    }

    public final void r(qz6 qz6Var) {
        tz6 tz6Var = this.H;
        rz6 rz6Var = tz6Var.l;
        if (rz6Var != null && rz6Var.a == qz6Var) {
            tz6Var.r(this.n0);
            C();
            return;
        }
        rz6 rz6Var2 = tz6Var.m;
        if (rz6Var2 == null || rz6Var2.a != qz6Var) {
            return;
        }
        D();
    }

    public final void r0(float f) {
        this.w0 = f;
        float f2 = f * this.Q.g;
        for (ui9 ui9Var : this.a) {
            di0 di0Var = ui9Var.a;
            if (di0Var.b == 1) {
                di0Var.d(2, Float.valueOf(f2));
                di0 di0Var2 = ui9Var.c;
                if (di0Var2 != null) {
                    di0Var2.d(2, Float.valueOf(f2));
                }
            }
        }
    }

    public final void s(IOException iOException, int i) {
        n84 n84Var = new n84(0, iOException, i);
        rz6 rz6Var = this.H.i;
        if (rz6Var != null) {
            n84Var = n84Var.a(rz6Var.g.a);
        }
        ood.d("ExoPlayerImplInternal", "Playback error", n84Var);
        v0(false, false);
        this.Y = this.Y.f(n84Var);
    }

    public final boolean s0() {
        on8 on8Var = this.Y;
        return on8Var.l && on8Var.n == 0;
    }

    public final void t(boolean z) {
        rz6 rz6Var = this.H.l;
        n57 n57Var = rz6Var == null ? this.Y.b : rz6Var.g.a;
        boolean equals = this.Y.k.equals(n57Var);
        if (!equals) {
            this.Y = this.Y.c(n57Var);
        }
        on8 on8Var = this.Y;
        on8Var.q = rz6Var == null ? on8Var.s : rz6Var.d();
        on8 on8Var2 = this.Y;
        on8Var2.r = n(on8Var2.q);
        if ((!equals || z) && rz6Var != null && rz6Var.e) {
            y0(rz6Var.g.a, rz6Var.o);
        }
    }

    public final boolean t0(o0c o0cVar, n57 n57Var) {
        if (n57Var.c() || o0cVar.p()) {
            return false;
        }
        int i = o0cVar.g(n57Var.a, this.w).c;
        n0c n0cVar = this.s;
        o0cVar.n(i, n0cVar);
        return n0cVar.a() && n0cVar.h && n0cVar.e != -9223372036854775807L;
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
    public final void u(o0c o0cVar, boolean z) {
        tz6 tz6Var;
        boolean z2;
        n57 n57Var;
        long j;
        o0c o0cVar2;
        n0c n0cVar;
        long j2;
        int i;
        long j3;
        int i2;
        boolean z3;
        boolean z4;
        boolean z5;
        int i3;
        boolean z6;
        on8 on8Var;
        l0c l0cVar;
        boolean z7;
        tz6 tz6Var2;
        long j4;
        o0c o0cVar3;
        long j5;
        long j6;
        int i4;
        o0c o0cVar4;
        j94 j94Var;
        int i5;
        long longValue;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        o0c o0cVar5;
        n57 n57Var2;
        ui9[] ui9VarArr;
        tz6 tz6Var3;
        boolean z12;
        long j7;
        long j8;
        on8 on8Var2 = this.Y;
        k94 k94Var = this.m0;
        tz6 tz6Var4 = this.H;
        int i6 = this.g0;
        boolean z13 = this.h0;
        n0c n0cVar2 = this.s;
        l0c l0cVar2 = this.w;
        boolean z14 = this.R;
        if (o0cVar.p()) {
            n57 n57Var3 = on8.u;
            boolean z15 = (n57Var3.equals(on8Var2.b) && on8Var2.s == 0) ? false : true;
            o0cVar3 = o0cVar;
            j94Var = new j94(n57Var3, 0L, -9223372036854775807L, false, true, false, z15, z15 && z && !on8Var2.a.p() && !on8Var2.a.g(on8Var2.b.a, l0cVar2).f, 4);
        } else {
            n57 n57Var4 = on8Var2.b;
            Object obj = n57Var4.a;
            o0c o0cVar6 = on8Var2.a;
            if (o0cVar6.p() || o0cVar6.g(n57Var4.a, l0cVar2).f) {
                tz6Var = tz6Var4;
                z2 = true;
            } else {
                tz6Var = tz6Var4;
                z2 = false;
            }
            long j9 = (on8Var2.b.c() || z2) ? on8Var2.c : on8Var2.s;
            if (k94Var != null) {
                n57Var = n57Var4;
                j = 1;
                o0cVar2 = o0cVar;
                Pair S = S(o0cVar2, k94Var, true, i6, z13, n0cVar2, l0cVar2);
                if (S == null) {
                    i = o0cVar2.a(z13);
                    longValue = j9;
                    z11 = true;
                    z10 = false;
                    z9 = false;
                } else {
                    long j10 = k94Var.c;
                    Object obj2 = S.first;
                    if (j10 == -9223372036854775807L) {
                        i = o0cVar2.g(obj2, l0cVar2).c;
                        longValue = j9;
                        z8 = false;
                    } else {
                        longValue = ((Long) S.second).longValue();
                        obj = obj2;
                        i = -1;
                        z8 = true;
                    }
                    z9 = on8Var2.e == 4;
                    z10 = z8;
                    z11 = false;
                }
                z4 = z11;
                z5 = z10;
                z3 = z9;
                i2 = -1;
                long j11 = longValue;
                n0cVar = n0cVar2;
                j2 = j11;
            } else {
                n57Var = n57Var4;
                j = 1;
                o0cVar2 = o0cVar;
                if (on8Var2.a.p()) {
                    i = o0cVar2.a(z13);
                    n0cVar = n0cVar2;
                } else if (o0cVar2.b(obj) == -1) {
                    int T = T(n0cVar2, l0cVar2, i6, z13, obj, on8Var2.a, o0cVar2);
                    n0cVar = n0cVar2;
                    o0cVar2 = o0cVar2;
                    l0cVar2 = l0cVar2;
                    if (T == -1) {
                        i3 = o0cVar2.a(z13);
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
                    n0cVar = n0cVar2;
                    if (j9 == -9223372036854775807L) {
                        int i7 = o0cVar2.g(obj, l0cVar2).c;
                        obj = obj;
                        i = i7;
                    } else if (z2) {
                        on8Var2.a.g(n57Var.a, l0cVar2);
                        if (on8Var2.a.m(l0cVar2.c, n0cVar, 0L).m == on8Var2.a.b(n57Var.a)) {
                            Pair i8 = o0cVar2.i(n0cVar, l0cVar2, o0cVar2.g(obj, l0cVar2).c, j9 + l0cVar2.e);
                            obj = i8.first;
                            j3 = ((Long) i8.second).longValue();
                        } else if (o0cVar2.g(obj, l0cVar2).d != -9223372036854775807L) {
                            j3 = wkc.j(j9, 0L, l0cVar2.d - 1);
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
                Pair i9 = o0cVar2.i(n0cVar, l0cVar2, i, -9223372036854775807L);
                obj = i9.first;
                j2 = ((Long) i9.second).longValue();
                on8Var = on8Var2;
                l0cVar = l0cVar2;
                z7 = z14;
                tz6Var2 = tz6Var;
                j4 = -9223372036854775807L;
            } else {
                on8Var = on8Var2;
                l0cVar = l0cVar2;
                z7 = z14;
                tz6Var2 = tz6Var;
                j4 = j2;
            }
            Object obj3 = obj;
            n57 u = tz6Var2.u(on8Var, o0cVar, obj3, j2, z7, z2);
            on8 on8Var3 = on8Var;
            o0cVar3 = o0cVar;
            int i10 = u.e;
            boolean z16 = i10 == i2 || ((i5 = n57Var.e) != i2 && i10 >= i5);
            boolean equals = n57Var.a.equals(obj3);
            boolean z17 = equals && !n57Var.c() && !u.c() && z16;
            if (!z2 && j9 == j4) {
                Object obj4 = n57Var.a;
                int i11 = n57Var.b;
                if (obj4.equals(u.a)) {
                    o0cVar3.g(u.a, l0cVar);
                    if (n57Var.c()) {
                        l0cVar.g(i11);
                    }
                    if (u.c()) {
                        l0cVar.g(u.b);
                    }
                }
            }
            if (z17) {
                u = n57Var;
            }
            if (!u.c()) {
                if (equals && n57Var.c()) {
                    o0cVar3.g(obj3, l0cVar).getClass();
                    ea a = ga.c.a(n57Var.b);
                    a.getClass();
                    long j12 = on8Var3.c;
                    if (j12 == -9223372036854775807L || 0 > j12) {
                        int i12 = a.a;
                        int i13 = n57Var.c;
                        if (i12 > i13 && a.d[i13] == 2) {
                            long j13 = o0cVar3.g(obj3, l0cVar).d;
                            j5 = j13 != -9223372036854775807L ? Math.min(j13 - j, j2) : j2;
                            j6 = j5;
                        }
                    }
                }
                j5 = j2;
                j6 = j4;
            } else if (u.equals(n57Var)) {
                j6 = j4;
                j5 = on8Var3.s;
            } else {
                o0cVar3.g(u.a, l0cVar);
                if (u.c == l0cVar.e(u.b)) {
                    ga gaVar = ga.c;
                }
                j6 = j4;
                j5 = 0;
            }
            boolean z18 = (u.equals(on8Var3.b) && j5 == on8Var3.s) ? false : true;
            int i14 = o0cVar3.b(on8Var3.b.a) == -1 ? 4 : 3;
            Object obj5 = u.a;
            Object obj6 = on8Var3.b.a;
            boolean equals2 = obj5.equals(obj6);
            o0c o0cVar7 = obj6;
            if (equals2) {
                o0cVar7 = obj6;
                if (u.b != -1) {
                    o0cVar3.g(u.a, l0cVar).getClass();
                    ea a2 = ga.c.a(u.b);
                    int i15 = u.c;
                    int[] iArr = a2.d;
                    if (i15 < iArr.length) {
                        int i16 = iArr[i15];
                        o0cVar7 = i15;
                    }
                    i4 = 0;
                    o0cVar4 = i15;
                    j94Var = new j94(u, j5, j6, z3, z4, z5, z18, (z18 || !z || on8Var3.a.p() || on8Var3.a.g(on8Var3.b.a, l0cVar).f) ? false : true, i4);
                }
            }
            i4 = i14;
            o0cVar4 = o0cVar7;
            j94Var = new j94(u, j5, j6, z3, z4, z5, z18, (z18 || !z || on8Var3.a.p() || on8Var3.a.g(on8Var3.b.a, l0cVar).f) ? false : true, i4);
        }
        n57 n57Var5 = j94Var.a;
        long j14 = j94Var.b;
        try {
            if (j94Var.e) {
                if (this.Y.e != 1) {
                    o0(4);
                }
                O(false, false, false, true);
            }
            ui9[] ui9VarArr2 = this.a;
            int length = ui9VarArr2.length;
            int i17 = 0;
            o0c o0cVar8 = o0cVar4;
            while (i17 < length) {
                ui9 ui9Var = ui9VarArr2[i17];
                di0 di0Var = ui9Var.a;
                boolean equals3 = di0Var.G.equals(o0cVar3);
                if (equals3 == 0) {
                    di0Var.G = o0cVar3;
                    di0Var.J();
                    di0Var.z();
                }
                di0 di0Var2 = ui9Var.c;
                if (di0Var2 != null && !di0Var2.G.equals(o0cVar3)) {
                    di0Var2.G = o0cVar3;
                    di0Var2.J();
                    di0Var2.z();
                }
                i17++;
                o0cVar8 = equals3;
            }
            try {
                if (j94Var.g) {
                    o0c o0cVar9 = o0cVar3;
                    if (!o0cVar9.p()) {
                        try {
                            for (rz6 rz6Var = this.H.i; rz6Var != null; rz6Var = rz6Var.m) {
                                if (rz6Var.g.a.equals(n57Var5)) {
                                    rz6Var.g = this.H.l(o0cVar9, rz6Var.g);
                                }
                            }
                            n57Var2 = n57Var5;
                            try {
                                j14 = X(n57Var2, j14, z(), j94Var.d);
                                on8 on8Var4 = this.Y;
                                n57 n57Var6 = n57Var2;
                                C0(o0cVar, n57Var6, on8Var4.a, on8Var4.b, !j94Var.f ? j14 : -9223372036854775807L, false);
                                if (!j94Var.g || j94Var.c != this.Y.c) {
                                    long j15 = j94Var.c;
                                    z12 = j94Var.h;
                                    if (z12) {
                                        j7 = this.Y.d;
                                        j8 = j14;
                                    } else {
                                        j8 = j14;
                                        j7 = j8;
                                    }
                                    this.Y = x(n57Var6, j8, j15, j7, z12, j94Var.i);
                                }
                                P();
                                R(o0cVar, this.Y.a);
                                this.Y = this.Y.j(o0cVar);
                                if (!o0cVar.p()) {
                                    this.m0 = null;
                                }
                                t(false);
                                this.h.h(2);
                            } catch (Throwable th) {
                                th = th;
                                j14 = j14;
                                o0cVar5 = o0cVar9;
                                on8 on8Var5 = this.Y;
                                o0c o0cVar10 = on8Var5.a;
                                n57 n57Var7 = on8Var5.b;
                                n57 n57Var8 = n57Var2;
                                C0(o0cVar5, n57Var8, o0cVar10, n57Var7, !j94Var.f ? j14 : -9223372036854775807L, false);
                                if (!j94Var.g) {
                                }
                                long j16 = j94Var.c;
                                boolean z19 = j94Var.h;
                                this.Y = x(n57Var8, j14, j16, !z19 ? j14 : this.Y.d, z19, j94Var.i);
                                P();
                                R(o0cVar5, this.Y.a);
                                this.Y = this.Y.j(o0cVar5);
                                if (!o0cVar5.p()) {
                                }
                                t(false);
                                this.h.h(2);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            n57Var2 = n57Var5;
                        }
                    }
                } else {
                    try {
                        long[] jArr = new long[this.a.length];
                        int i18 = 0;
                        while (true) {
                            ui9VarArr = this.a;
                            if (i18 >= ui9VarArr.length) {
                                break;
                            }
                            jArr[i18] = m(this.H.j[i18], i18);
                            i18++;
                        }
                        long[] jArr2 = new long[ui9VarArr.length];
                        int i19 = 0;
                        while (true) {
                            int length2 = this.a.length;
                            tz6Var3 = this.H;
                            if (i19 >= length2) {
                                break;
                            }
                            jArr2[i19] = m(tz6Var3.k[i19], i19);
                            i19++;
                        }
                        int x = tz6Var3.x(o0cVar3, this.n0, jArr, jArr2);
                        if ((x & 1) != 0) {
                            V(false);
                        } else if ((x & 2) != 0) {
                            f();
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        o0cVar8 = o0cVar3;
                        o0cVar5 = o0cVar8;
                        n57Var2 = n57Var5;
                        on8 on8Var52 = this.Y;
                        o0c o0cVar102 = on8Var52.a;
                        n57 n57Var72 = on8Var52.b;
                        n57 n57Var82 = n57Var2;
                        C0(o0cVar5, n57Var82, o0cVar102, n57Var72, !j94Var.f ? j14 : -9223372036854775807L, false);
                        if (!j94Var.g || j94Var.c != this.Y.c) {
                            long j162 = j94Var.c;
                            boolean z192 = j94Var.h;
                            this.Y = x(n57Var82, j14, j162, !z192 ? j14 : this.Y.d, z192, j94Var.i);
                        }
                        P();
                        R(o0cVar5, this.Y.a);
                        this.Y = this.Y.j(o0cVar5);
                        if (!o0cVar5.p()) {
                            this.m0 = null;
                        }
                        t(false);
                        this.h.h(2);
                        throw th;
                    }
                }
                n57Var2 = n57Var5;
                on8 on8Var42 = this.Y;
                n57 n57Var62 = n57Var2;
                C0(o0cVar, n57Var62, on8Var42.a, on8Var42.b, !j94Var.f ? j14 : -9223372036854775807L, false);
                if (!j94Var.g) {
                }
                long j152 = j94Var.c;
                z12 = j94Var.h;
                if (z12) {
                }
                this.Y = x(n57Var62, j8, j152, j7, z12, j94Var.i);
                P();
                R(o0cVar, this.Y.a);
                this.Y = this.Y.j(o0cVar);
                if (!o0cVar.p()) {
                }
                t(false);
                this.h.h(2);
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Throwable th5) {
            th = th5;
            o0cVar5 = o0cVar3;
        }
    }

    public final void u0() {
        rz6 rz6Var = this.H.i;
        if (rz6Var == null) {
            return;
        }
        pac pacVar = rz6Var.o;
        int i = 0;
        while (true) {
            ui9[] ui9VarArr = this.a;
            if (i >= ui9VarArr.length) {
                return;
            }
            if (pacVar.q(i)) {
                ui9VarArr[i].p();
            }
            i++;
        }
    }

    public final void v(qz6 qz6Var) {
        rz6 rz6Var;
        l94 l94Var;
        tz6 tz6Var = this.H;
        rz6 rz6Var2 = tz6Var.l;
        pe3 pe3Var = this.y;
        if (rz6Var2 == null || rz6Var2.a != qz6Var) {
            int i = 0;
            while (true) {
                if (i >= tz6Var.q.size()) {
                    rz6Var = null;
                    break;
                }
                rz6Var = (rz6) tz6Var.q.get(i);
                if (rz6Var.a == qz6Var) {
                    break;
                } else {
                    i++;
                }
            }
            if (rz6Var != null) {
                p5f.p(!rz6Var.e);
                float f = pe3Var.j().a;
                on8 on8Var = this.Y;
                rz6Var.f(f, on8Var.a, on8Var.l);
                rz6 rz6Var3 = tz6Var.m;
                if (rz6Var3 == null || rz6Var3.a != qz6Var) {
                    return;
                }
                D();
                return;
            }
            return;
        }
        rz6Var2.getClass();
        if (!rz6Var2.e) {
            float f2 = pe3Var.j().a;
            on8 on8Var2 = this.Y;
            rz6Var2.f(f2, on8Var2.a, on8Var2.l);
        }
        y0(rz6Var2.g.a, rz6Var2.o);
        if (rz6Var2 == tz6Var.i) {
            Q(rz6Var2.g.b, true);
            p5f.p(!z());
            j(tz6Var.d().e(), new boolean[this.a.length]);
            a0(rz6Var2);
            on8 on8Var3 = this.Y;
            n57 n57Var = on8Var3.b;
            long j = rz6Var2.g.b;
            l94Var = this;
            l94Var.Y = x(n57Var, j, on8Var3.c, j, false, 5);
        } else {
            l94Var = this;
        }
        l94Var.C();
    }

    public final void v0(boolean z, boolean z2) {
        O(z || !this.i0, false, true, false);
        this.Z.a(z2 ? 1 : 0);
        oe3 oe3Var = this.f;
        ConcurrentHashMap concurrentHashMap = oe3Var.o;
        jo8 jo8Var = this.L;
        ne3 ne3Var = (ne3) concurrentHashMap.get(jo8Var);
        if (ne3Var != null) {
            int i = ne3Var.a - 1;
            ne3Var.a = i;
            if (i == 0) {
                concurrentHashMap.remove(jo8Var);
                oe3Var.d();
            }
        }
        this.Q.c(1, this.Y.l);
        o0(1);
    }

    public final void w(pn8 pn8Var, float f, boolean z, boolean z2) {
        int i;
        if (z) {
            if (z2) {
                this.Z.a(1);
            }
            this.Y = this.Y.g(pn8Var);
        }
        float f2 = pn8Var.a;
        rz6 rz6Var = this.H.i;
        while (true) {
            i = 0;
            if (rz6Var == null) {
                break;
            }
            n94[] n94VarArr = (n94[]) rz6Var.o.d;
            int length = n94VarArr.length;
            while (i < length) {
                n94 n94Var = n94VarArr[i];
                if (n94Var != null) {
                    n94Var.q(f2);
                }
                i++;
            }
            rz6Var = rz6Var.m;
        }
        ui9[] ui9VarArr = this.a;
        int length2 = ui9VarArr.length;
        while (i < length2) {
            ui9 ui9Var = ui9VarArr[i];
            float f3 = pn8Var.a;
            ui9Var.a.E(f, f3);
            di0 di0Var = ui9Var.c;
            if (di0Var != null) {
                di0Var.E(f, f3);
            }
            i++;
        }
    }

    public final void w0() {
        pe3 pe3Var = this.y;
        pe3Var.b = false;
        yg2 yg2Var = (yg2) pe3Var.c;
        if (yg2Var.c) {
            yg2Var.a(yg2Var.k());
            yg2Var.c = false;
        }
        for (ui9 ui9Var : this.a) {
            di0 di0Var = ui9Var.c;
            di0 di0Var2 = ui9Var.a;
            if (ui9.k(di0Var2)) {
                ui9.b(di0Var2);
            }
            if (di0Var != null && di0Var.n != 0) {
                ui9.b(di0Var);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final on8 x(n57 n57Var, long j, long j2, long j3, boolean z, int i) {
        mh9 mh9Var;
        rz6 rz6Var;
        boolean z2;
        this.q0 = (!this.q0 && j == this.Y.s && n57Var.equals(this.Y.b)) ? false : true;
        P();
        on8 on8Var = this.Y;
        gac gacVar = on8Var.h;
        pac pacVar = on8Var.i;
        List list = on8Var.j;
        if (this.I.l) {
            rz6 rz6Var2 = this.H.i;
            if (rz6Var2 == null) {
                gacVar = gac.d;
                pacVar = this.e;
            } else {
                gacVar = rz6Var2.n;
                pacVar = rz6Var2.o;
            }
            n94[] n94VarArr = (n94[]) pacVar.d;
            zt5 zt5Var = new zt5(4);
            boolean z3 = false;
            for (n94 n94Var : n94VarArr) {
                if (n94Var != null) {
                    xl7 xl7Var = n94Var.i(0).m;
                    if (xl7Var == null) {
                        zt5Var.c(new xl7(new vl7[0]));
                    } else {
                        zt5Var.c(xl7Var);
                        z3 = true;
                    }
                }
            }
            if (z3) {
                mh9Var = zt5Var.f();
            } else {
                au5 au5Var = cu5.b;
                mh9Var = mh9.e;
            }
            list = mh9Var;
            if (rz6Var2 != null) {
                sz6 sz6Var = rz6Var2.g;
                if (sz6Var.d != j2) {
                    rz6Var2.g = sz6Var.a(j2);
                }
            }
            ui9[] ui9VarArr = this.a;
            if (!z() && (rz6Var = this.H.i) != null) {
                pac pacVar2 = rz6Var.o;
                int i2 = 0;
                boolean z4 = false;
                while (true) {
                    if (i2 >= ui9VarArr.length) {
                        z2 = true;
                        break;
                    }
                    if (pacVar2.q(i2)) {
                        if (ui9VarArr[i2].a.b != 1) {
                            z2 = false;
                            break;
                        }
                        if (((ti9[]) pacVar2.c)[i2].a != 0) {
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
        } else if (!n57Var.equals(on8Var.b)) {
            gacVar = gac.d;
            pacVar = this.e;
            au5 au5Var2 = cu5.b;
            list = mh9.e;
        }
        pac pacVar3 = pacVar;
        List list2 = list;
        gac gacVar2 = gacVar;
        if (z) {
            i94 i94Var = this.Z;
            if (!i94Var.d || i94Var.e == 5) {
                i94Var.a = true;
                i94Var.d = true;
                i94Var.e = i;
            } else {
                p5f.f(i == 5);
            }
        }
        on8 on8Var2 = this.Y;
        return on8Var2.d(n57Var, j, j2, j3, n(on8Var2.q), gacVar2, pacVar3, list2);
    }

    public final void x0() {
        rz6 rz6Var = this.H.l;
        boolean z = this.f0 || (rz6Var != null && rz6Var.a.e());
        on8 on8Var = this.Y;
        if (z != on8Var.g) {
            this.Y = on8Var.b(z);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c0 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y0(n57 n57Var, pac pacVar) {
        boolean z;
        int length;
        int i;
        rz6 rz6Var = this.H.l;
        rz6Var.getClass();
        n(rz6Var.d());
        if (t0(this.Y.a, rz6Var.g.a)) {
            long j = this.J.h;
        }
        o0c o0cVar = this.Y.a;
        float f = this.y.j().a;
        boolean z2 = this.Y.l;
        n94[] n94VarArr = (n94[]) pacVar.d;
        oe3 oe3Var = this.f;
        oe3Var.getClass();
        gu5 gu5Var = oe3Var.n;
        jo8 jo8Var = this.L;
        Integer num = (Integer) gu5Var.get(jo8Var.a);
        int intValue = (num == null || num.intValue() == -1) ? -1 : num.intValue();
        ne3 ne3Var = (ne3) oe3Var.o.get(jo8Var);
        ne3Var.getClass();
        if (intValue == -1) {
            ty6 ty6Var = o0cVar.m(o0cVar.g(n57Var.a, oe3Var.b).c, oe3Var.a, 0L).b.b;
            if (ty6Var != null) {
                String scheme = ty6Var.a.getScheme();
                if (TextUtils.isEmpty(scheme) || oe3.q.contains(scheme)) {
                    z = true;
                    length = n94VarArr.length;
                    i = 0;
                    int i2 = 0;
                    while (true) {
                        int i3 = 13107200;
                        if (i >= length) {
                            n94 n94Var = n94VarArr[i];
                            if (n94Var != null) {
                                switch (n94Var.c().c) {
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
                                        mc8.i();
                                        break;
                                }
                                return;
                            }
                            i++;
                        } else {
                            intValue = wkc.i(i2, 13107200, 210239488);
                        }
                    }
                }
            }
            z = false;
            length = n94VarArr.length;
            i = 0;
            int i22 = 0;
            while (true) {
                int i32 = 13107200;
                if (i >= length) {
                }
                i++;
            }
        }
        ne3Var.c = intValue;
        oe3Var.d();
    }

    public final boolean z() {
        for (int i = 0; i < this.a.length; i++) {
            tz6 tz6Var = this.H;
            if (tz6Var.i != tz6Var.j[i]) {
                return true;
            }
        }
        return false;
    }

    public final void z0(List list, int i, int i2) {
        this.Z.a(1);
        a67 a67Var = this.I;
        a67Var.getClass();
        ArrayList arrayList = a67Var.c;
        p5f.f(i >= 0 && i <= i2 && i2 <= arrayList.size());
        p5f.f(list.size() == i2 - i);
        for (int i3 = i; i3 < i2; i3++) {
            ((z57) arrayList.get(i3)).a.t((yy6) list.get(i3 - i));
        }
        u(a67Var.b(), false);
    }
}
