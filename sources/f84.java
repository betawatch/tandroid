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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class f84 implements Handler.Callback, uv6, uhc {
    public static final long x0 = ifc.i0(10000);
    public final ArrayList E;
    public final vjb F;
    public final m74 G;
    public final yv6 H;
    public final f27 I;
    public final kd3 J;
    public final short K;
    public final ti8 L;
    public final boolean M;
    public final mb3 N;
    public final xjb O;
    public final boolean P;
    public final c10 Q;
    public boolean R;
    public t1a S;
    public xx9 T;
    public boolean U;
    public boolean V;
    public e84 W;
    public int X;
    public yh8 Y;
    public c84 Z;
    public final jd9[] a;
    public boolean a0;
    public final vh0[] b;
    public boolean b0;
    public final boolean[] c;
    public boolean c0;
    public final ue3 d;
    public boolean d0;
    public final e5c e;
    public long e0;
    public final md3 f;
    public boolean f0;
    public int g0;
    public final xjb h;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public int l0;
    public e84 m0;
    public final hof n;
    public long n0;
    public long o0;
    public int p0;
    public boolean q0;
    public final Looper r;
    public i74 r0;
    public final bvb s;
    public long s0;
    public k74 t0;
    public long u0;
    public boolean v0;
    public final zub w;
    public float w0;
    public final long x;
    public final nd3 y;

    /* JADX WARN: Type inference failed for: r9v5, types: [int, short] */
    public f84(Context context, vh0[] vh0VarArr, vh0[] vh0VarArr2, ue3 ue3Var, e5c e5cVar, md3 md3Var, tb3 tb3Var, int i, boolean z, mb3 mb3Var, t1a t1aVar, kd3 kd3Var, long j, boolean z2, Looper looper, vjb vjbVar, m74 m74Var, ti8 ti8Var, final uhc uhcVar, boolean z3) {
        k74 k74Var = k74.a;
        this.u0 = -9223372036854775807L;
        this.G = m74Var;
        this.d = ue3Var;
        this.e = e5cVar;
        this.f = md3Var;
        this.g0 = i;
        this.h0 = z;
        this.S = t1aVar;
        this.J = kd3Var;
        this.K = (int) j;
        this.b0 = false;
        this.M = z2;
        this.F = vjbVar;
        this.L = ti8Var;
        this.t0 = k74Var;
        this.N = mb3Var;
        this.w0 = 1.0f;
        this.T = xx9.b;
        this.R = z3;
        this.s0 = -9223372036854775807L;
        this.e0 = -9223372036854775807L;
        this.x = md3Var.m;
        yub yubVar = cvb.a;
        yh8 k = yh8.k(e5cVar);
        this.Y = k;
        this.Z = new c84(k);
        this.b = new vh0[vh0VarArr.length];
        this.c = new boolean[vh0VarArr.length];
        ue3Var.getClass();
        this.a = new jd9[vh0VarArr.length];
        boolean z4 = false;
        for (int i2 = 0; i2 < vh0VarArr.length; i2++) {
            vh0 vh0Var = vh0VarArr[i2];
            vh0Var.e = i2;
            vh0Var.f = ti8Var;
            vh0Var.h = vjbVar;
            this.b[i2] = vh0Var;
            vh0 vh0Var2 = this.b[i2];
            synchronized (vh0Var2.a) {
                vh0Var2.J = ue3Var;
            }
            vh0 vh0Var3 = vh0VarArr2[i2];
            if (vh0Var3 != null) {
                vh0Var3.e = i2;
                vh0Var3.f = ti8Var;
                vh0Var3.h = vjbVar;
                z4 = true;
            }
            this.a[i2] = new jd9(vh0VarArr[i2], vh0Var3, i2);
        }
        this.P = z4;
        this.y = new nd3(this, vjbVar);
        this.E = new ArrayList();
        this.s = new bvb();
        this.w = new zub();
        kze.p(ue3Var.a == null);
        ue3Var.a = this;
        ue3Var.b = tb3Var;
        ue3Var.g = ue3Var.f;
        this.q0 = true;
        xjb a = vjbVar.a(looper, null);
        this.O = a;
        this.H = new yv6(mb3Var, a, new ks3(this, (byte) 17), vh0VarArr.length);
        this.I = new f27(this, mb3Var, a, ti8Var, tb3Var);
        hof hofVar = new hof((byte) 2);
        this.n = hofVar;
        Looper p = hofVar.p();
        this.r = p;
        xjb a2 = vjbVar.a(p, this);
        this.h = a2;
        this.Q = new c10(context, p, this);
        a2.c(35, new uhc() { // from class: x74
            @Override // uhc
            public final void b(long j2, long j3, np4 np4Var, MediaFormat mediaFormat) {
                uhcVar.b(j2, j3, np4Var, mediaFormat);
                f84.this.b(j2, j3, np4Var, mediaFormat);
            }
        }).b();
        a2.c(39, new y74(this)).b();
    }

    public static Pair S(cvb cvbVar, e84 e84Var, boolean z, int i, boolean z2, bvb bvbVar, zub zubVar) {
        int T;
        cvb cvbVar2 = e84Var.a;
        if (cvbVar.p()) {
            return null;
        }
        cvb cvbVar3 = cvbVar2.p() ? cvbVar : cvbVar2;
        try {
            Pair i2 = cvbVar3.i(bvbVar, zubVar, e84Var.b, e84Var.c);
            if (!cvbVar.equals(cvbVar3)) {
                if (cvbVar.b(i2.first) == -1) {
                    if (!z || (T = T(bvbVar, zubVar, i, z2, i2.first, cvbVar3, cvbVar)) == -1) {
                        return null;
                    }
                    return cvbVar.i(bvbVar, zubVar, T, -9223372036854775807L);
                }
                if (cvbVar3.g(i2.first, zubVar).f && cvbVar3.m(zubVar.c, bvbVar, 0L).m == cvbVar3.b(i2.first)) {
                    return cvbVar.i(bvbVar, zubVar, cvbVar.g(i2.first, zubVar).c, e84Var.c);
                }
            }
            return i2;
        } catch (IndexOutOfBoundsException unused) {
            return null;
        }
    }

    public static int T(bvb bvbVar, zub zubVar, int i, boolean z, Object obj, cvb cvbVar, cvb cvbVar2) {
        bvb bvbVar2 = bvbVar;
        cvb cvbVar3 = cvbVar;
        Object obj2 = cvbVar3.m(cvbVar3.g(obj, zubVar).c, bvbVar, 0L).a;
        for (int i2 = 0; i2 < cvbVar2.o(); i2++) {
            if (cvbVar2.m(i2, bvbVar, 0L).a.equals(obj2)) {
                return i2;
            }
        }
        int b = cvbVar3.b(obj);
        int h = cvbVar3.h();
        int i3 = -1;
        int i4 = 0;
        while (i4 < h && i3 == -1) {
            cvb cvbVar4 = cvbVar3;
            int d = cvbVar4.d(b, zubVar, bvbVar2, i, z);
            if (d == -1) {
                break;
            }
            i3 = cvbVar2.b(cvbVar4.l(d));
            i4++;
            cvbVar3 = cvbVar4;
            b = d;
            bvbVar2 = bvbVar;
        }
        if (i3 == -1) {
            return -1;
        }
        return cvbVar2.f(i3, zubVar, false).c;
    }

    public static boolean y(wv6 wv6Var) {
        if (wv6Var != null) {
            try {
                in6 in6Var = wv6Var.a;
                if (wv6Var.e) {
                    for (tv9 tv9Var : wv6Var.c) {
                        if (tv9Var != null) {
                            tv9Var.g();
                        }
                    }
                } else {
                    in6Var.j();
                }
                if ((!wv6Var.e ? 0L : in6Var.f()) != Long.MIN_VALUE) {
                    return true;
                }
            } catch (IOException unused) {
            }
        }
        return false;
    }

    public final boolean A(int i, s17 s17Var) {
        yv6 yv6Var = this.H;
        wv6 wv6Var = yv6Var.k[i];
        if (wv6Var == null || !wv6Var.g.a.equals(s17Var)) {
            return false;
        }
        return this.a[i].h(yv6Var.k[i]);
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
        yh8 yh8Var = this.Y;
        if (yh8Var.l == z2 && yh8Var.n == i2 && yh8Var.m == i3) {
            return;
        }
        this.Y = yh8Var.e(i3, i2, z2);
        D0(false, false);
        yv6 yv6Var = this.H;
        for (wv6 wv6Var = yv6Var.i; wv6Var != null; wv6Var = wv6Var.m) {
            for (h84 h84Var : (h84[]) wv6Var.o.d) {
                if (h84Var != null) {
                    h84Var.h(z2);
                }
            }
        }
        if (!s0()) {
            w0();
            B0();
            yh8 yh8Var2 = this.Y;
            if (yh8Var2.p) {
                this.Y = yh8Var2.i(false);
            }
            yv6Var.r(this.n0);
            return;
        }
        int i4 = this.Y.e;
        xjb xjbVar = this.h;
        if (i4 != 3) {
            if (i4 == 2) {
                xjbVar.h(2);
            }
        } else {
            nd3 nd3Var = this.y;
            nd3Var.b = true;
            ((fg2) nd3Var.c).b();
            u0();
            xjbVar.h(2);
        }
    }

    public final boolean B() {
        wv6 wv6Var = this.H.i;
        long j = wv6Var.g.e;
        if (wv6Var.e) {
            return j == -9223372036854775807L || this.Y.s < j || !s0();
        }
        return false;
    }

    public final void B0() {
        long j;
        float f;
        long j2;
        wv6 wv6Var = this.H.i;
        if (wv6Var != null) {
            long n = wv6Var.e ? wv6Var.a.n() : -9223372036854775807L;
            if (n != -9223372036854775807L) {
                if (!wv6Var.g()) {
                    this.H.s(wv6Var);
                    f();
                    t(false);
                    C();
                }
                Q(n, true);
                if (n != this.Y.s) {
                    yh8 yh8Var = this.Y;
                    this.Y = x(yh8Var.b, n, yh8Var.c, n, true, 5);
                }
            } else {
                nd3 nd3Var = this.y;
                boolean z = z();
                fg2 fg2Var = (fg2) nd3Var.c;
                vh0 vh0Var = (vh0) nd3Var.e;
                if (vh0Var == null || vh0Var.n() || ((z && ((vh0) nd3Var.e).n != 2) || (!((vh0) nd3Var.e).o() && (z || ((vh0) nd3Var.e).m())))) {
                    nd3Var.a = true;
                    if (nd3Var.b) {
                        fg2Var.b();
                    }
                } else {
                    fo6 fo6Var = (fo6) nd3Var.f;
                    fo6Var.getClass();
                    long g = fo6Var.g();
                    if (nd3Var.a) {
                        if (g >= fg2Var.g()) {
                            nd3Var.a = false;
                            if (nd3Var.b) {
                                fg2Var.b();
                            }
                        } else if (fg2Var.c) {
                            fg2Var.a(fg2Var.g());
                            fg2Var.c = false;
                        }
                    }
                    fg2Var.a(g);
                    zh8 f2 = fo6Var.f();
                    if (!f2.equals((zh8) fg2Var.e)) {
                        fg2Var.c(f2);
                        ((f84) nd3Var.d).h.c(16, f2).b();
                    }
                }
                long g2 = nd3Var.g();
                this.n0 = g2;
                long j3 = g2 - wv6Var.p;
                long j4 = this.Y.s;
                if (!this.E.isEmpty() && !this.Y.b.c()) {
                    if (this.q0) {
                        this.q0 = false;
                    }
                    yh8 yh8Var2 = this.Y;
                    yh8Var2.a.b(yh8Var2.b.a);
                    int min = Math.min(this.p0, this.E.size());
                    if (min > 0 && this.E.get(min - 1) != null) {
                        xjc.d();
                        return;
                    } else {
                        if (min < this.E.size() && this.E.get(min) != null) {
                            xjc.d();
                            return;
                        }
                        this.p0 = min;
                    }
                }
                if (this.y.h()) {
                    boolean z2 = !this.Z.d;
                    yh8 yh8Var3 = this.Y;
                    this.Y = x(yh8Var3.b, j3, yh8Var3.c, j3, z2, 6);
                } else {
                    yh8 yh8Var4 = this.Y;
                    yh8Var4.s = j3;
                    yh8Var4.t = SystemClock.elapsedRealtime();
                }
            }
            this.Y.q = this.H.l.d();
            yh8 yh8Var5 = this.Y;
            yh8Var5.r = n(yh8Var5.q);
            yh8 yh8Var6 = this.Y;
            if (yh8Var6.l && yh8Var6.e == 3 && t0(yh8Var6.a, yh8Var6.b)) {
                yh8 yh8Var7 = this.Y;
                float f3 = 1.0f;
                if (yh8Var7.o.a == 1.0f) {
                    kd3 kd3Var = this.J;
                    long k = k(yh8Var7.a, yh8Var7.b.a, yh8Var7.s);
                    long j5 = this.Y.r;
                    if (kd3Var.c != -9223372036854775807L) {
                        long j6 = k - j5;
                        long j7 = kd3Var.m;
                        if (j7 == -9223372036854775807L) {
                            kd3Var.m = j6;
                            kd3Var.n = 0L;
                        } else {
                            kd3Var.m = Math.max(j6, (long) ((j6 * 9.999871E-4f) + (j7 * 0.999f)));
                            kd3Var.n = (long) ((9.999871E-4f * Math.abs(j6 - r9)) + (kd3Var.n * 0.999f));
                        }
                        if (kd3Var.l != -9223372036854775807L) {
                            j = 1000;
                            if (SystemClock.elapsedRealtime() - kd3Var.l < 1000) {
                                f3 = kd3Var.k;
                            }
                        } else {
                            j = 1000;
                        }
                        kd3Var.l = SystemClock.elapsedRealtime();
                        long j8 = (kd3Var.n * 3) + kd3Var.m;
                        if (kd3Var.h > j8) {
                            float T = ifc.T(j);
                            f = 1.0E-7f;
                            long[] jArr = {j8, kd3Var.e, kd3Var.h - (((long) ((kd3Var.k - 1.0f) * T)) + ((long) ((kd3Var.i - 1.0f) * T)))};
                            j2 = jArr[0];
                            for (int i = 1; i < 3; i++) {
                                long j9 = jArr[i];
                                if (j9 > j2) {
                                    j2 = j9;
                                }
                            }
                            kd3Var.h = j2;
                        } else {
                            f = 1.0E-7f;
                            j2 = ifc.j(k - ((long) (Math.max(0.0f, kd3Var.k - 1.0f) / 1.0E-7f)), kd3Var.h, j8);
                            kd3Var.h = j2;
                            long j10 = kd3Var.g;
                            if (j10 != -9223372036854775807L && j2 > j10) {
                                kd3Var.h = j10;
                                j2 = j10;
                            }
                        }
                        long j11 = k - j2;
                        if (Math.abs(j11) < kd3Var.a) {
                            kd3Var.k = 1.0f;
                        } else {
                            f3 = ifc.h((f * j11) + 1.0f, kd3Var.j, kd3Var.i);
                            kd3Var.k = f3;
                        }
                    }
                    if (this.y.f().a != f3) {
                        zh8 zh8Var = new zh8(f3, this.Y.o.b);
                        this.h.g(16);
                        this.y.c(zh8Var);
                        w(this.Y.o, this.y.f().a, false, false);
                    }
                }
            }
        }
    }

    public final void C() {
        boolean c;
        if (y(this.H.l)) {
            wv6 wv6Var = this.H.l;
            long n = n(!wv6Var.e ? 0L : wv6Var.a.f());
            wv6 wv6Var2 = this.H.i;
            long j = t0(this.Y.a, wv6Var.g.a) ? this.J.h : -9223372036854775807L;
            ti8 ti8Var = this.L;
            cvb cvbVar = this.Y.a;
            s17 s17Var = wv6Var.g.a;
            float f = this.y.f().a;
            boolean z = this.Y.l;
            ec6 ec6Var = new ec6(ti8Var, cvbVar, s17Var, n, f, this.d0, j);
            c = this.f.c(ec6Var);
            wv6 wv6Var3 = this.H.i;
            if (!c && wv6Var3.e && n < 500000 && this.x > 0) {
                wv6Var3.a.l(this.Y.s);
                c = this.f.c(ec6Var);
            }
        } else {
            c = false;
        }
        this.f0 = c;
        if (c) {
            wv6 wv6Var4 = this.H.l;
            wv6Var4.getClass();
            vc6 vc6Var = new vc6();
            vc6Var.a = this.n0 - wv6Var4.p;
            float f2 = this.y.f().a;
            kze.f(f2 > 0.0f || f2 == -3.4028235E38f);
            vc6Var.b = f2;
            long j2 = this.e0;
            kze.f(j2 >= 0 || j2 == -9223372036854775807L);
            vc6Var.c = j2;
            wc6 wc6Var = new wc6(vc6Var);
            kze.p(wv6Var4.m == null);
            wv6Var4.a.s(wc6Var);
        }
        x0();
    }

    public final void C0(cvb cvbVar, s17 s17Var, cvb cvbVar2, s17 s17Var2, long j, boolean z) {
        boolean t0 = t0(cvbVar, s17Var);
        Object obj = s17Var.a;
        if (!t0) {
            zh8 zh8Var = s17Var.c() ? zh8.d : this.Y.o;
            nd3 nd3Var = this.y;
            if (nd3Var.f().equals(zh8Var)) {
                return;
            }
            this.h.g(16);
            nd3Var.c(zh8Var);
            w(this.Y.o, zh8Var.a, false, false);
            return;
        }
        zub zubVar = this.w;
        int i = cvbVar.g(obj, zubVar).c;
        bvb bvbVar = this.s;
        cvbVar.n(i, bvbVar);
        xu6 xu6Var = bvbVar.i;
        String str = ifc.a;
        kd3 kd3Var = this.J;
        kd3Var.getClass();
        kd3Var.c = ifc.T(xu6Var.a);
        kd3Var.f = ifc.T(xu6Var.b);
        kd3Var.g = ifc.T(xu6Var.c);
        float f = xu6Var.d;
        if (f == -3.4028235E38f) {
            f = 0.97f;
        }
        kd3Var.j = f;
        float f2 = xu6Var.e;
        if (f2 == -3.4028235E38f) {
            f2 = 1.03f;
        }
        kd3Var.i = f2;
        if (f == 1.0f && f2 == 1.0f) {
            kd3Var.c = -9223372036854775807L;
        }
        kd3Var.a();
        if (j != -9223372036854775807L) {
            kd3Var.d = k(cvbVar, obj, j);
            kd3Var.a();
            return;
        }
        if (!Objects.equals(!cvbVar2.p() ? cvbVar2.m(cvbVar2.g(s17Var2.a, zubVar).c, bvbVar, 0L).a : null, bvbVar.a) || z) {
            kd3Var.d = -9223372036854775807L;
            kd3Var.a();
        }
    }

    public final void D() {
        yv6 yv6Var = this.H;
        yv6Var.p();
        wv6 wv6Var = yv6Var.m;
        if (wv6Var != null) {
            in6 in6Var = wv6Var.a;
            if ((!wv6Var.d || wv6Var.e) && !in6Var.e()) {
                cvb cvbVar = this.Y.a;
                if (wv6Var.e) {
                    in6Var.t();
                }
                Iterator it = this.f.o.values().iterator();
                while (it.hasNext()) {
                    if (((ld3) it.next()).b) {
                        return;
                    }
                }
                if (!wv6Var.d) {
                    long j = wv6Var.g.b;
                    wv6Var.d = true;
                    in6Var.o(this, j);
                    return;
                }
                vc6 vc6Var = new vc6();
                vc6Var.a = this.n0 - wv6Var.p;
                float f = this.y.f().a;
                kze.f(f > 0.0f || f == -3.4028235E38f);
                vc6Var.b = f;
                long j2 = this.e0;
                kze.f(j2 >= 0 || j2 == -9223372036854775807L);
                vc6Var.c = j2;
                wc6 wc6Var = new wc6(vc6Var);
                kze.p(wv6Var.m == null);
                in6Var.s(wc6Var);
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
        c84 c84Var = this.Z;
        yh8 yh8Var = this.Y;
        boolean z = c84Var.a | (c84Var.b != yh8Var);
        c84Var.a = z;
        c84Var.b = yh8Var;
        if (z) {
            if (!yh8Var.a.p()) {
                yh8 yh8Var2 = this.Y;
                boolean z2 = yh8Var2.a.b(yh8Var2.b.a) != -1;
                Locale locale = Locale.US;
                yh8 yh8Var3 = this.Y;
                kze.o(String.format(locale, "periodUid %s not found in timeline %s with size %d triggered by msg %d", yh8Var3.b.a, yh8Var3.a.getClass().getName(), Integer.valueOf(this.Y.a.o()), Integer.valueOf(i)), z2);
            }
            c84 c84Var2 = this.Z;
            v74 v74Var = this.G.b;
            v74Var.j.e(new lx3(v74Var, c84Var2, (byte) 10));
            this.Z = new c84(this.Y);
        }
    }

    public final void F(int i) {
        jd9 jd9Var = this.a[i];
        try {
            wv6 wv6Var = this.H.i;
            wv6Var.getClass();
            vh0 d = jd9Var.d(wv6Var);
            d.getClass();
            tv9 tv9Var = d.r;
            tv9Var.getClass();
            tv9Var.g();
        } catch (IOException | RuntimeException e) {
            byte b = jd9Var.a.b;
            if (b != 3 && b != 5) {
                throw e;
            }
            e5c e5cVar = this.H.i.o;
            rid.d("ExoPlayerImplInternal", "Disabling track due to error: ".concat(np4.c(((h84[]) e5cVar.d)[i].n())), e);
            e5c e5cVar2 = new e5c((id9[]) ((id9[]) e5cVar.c).clone(), (h84[]) ((h84[]) e5cVar.d).clone(), (g5c) e5cVar.e, (sv4) e5cVar.f);
            ((id9[]) e5cVar2.c)[i] = null;
            ((h84[]) e5cVar2.d)[i] = null;
            g(i);
            wv6 wv6Var2 = this.H.i;
            wv6Var2.a(e5cVar2, this.Y.s, false, new boolean[wv6Var2.j.length]);
        }
    }

    public final void G(int i, boolean z) {
        boolean[] zArr = this.c;
        if (zArr[i] != z) {
            zArr[i] = z;
            this.O.e(new w74((Object) this, i, z, (byte) 0));
        }
    }

    public final void H() {
        u(this.I.b(), true);
    }

    public final void I(b84 b84Var) {
        cvb b;
        this.Z.a(1);
        int i = b84Var.a;
        int i2 = b84Var.b;
        int i3 = b84Var.c;
        kna knaVar = b84Var.d;
        f27 f27Var = this.I;
        ArrayList arrayList = f27Var.c;
        kze.f(i >= 0 && i <= i2 && i2 <= arrayList.size() && i3 >= 0);
        f27Var.k = knaVar;
        if (i == i2 || i == i3) {
            b = f27Var.b();
        } else {
            int min = Math.min(i, i3);
            int max = Math.max(((i2 - i) + i3) - 1, i2 - 1);
            int i4 = ((e27) arrayList.get(min)).d;
            ifc.S(i, i2, i3, arrayList);
            while (min <= max) {
                e27 e27Var = (e27) arrayList.get(min);
                e27Var.d = i4;
                i4 += e27Var.a.o.e.o();
                min++;
            }
            b = f27Var.b();
        }
        u(b, false);
    }

    public final void J() {
        this.Z.a(1);
        O(false, false, false, true);
        md3 md3Var = this.f;
        ConcurrentHashMap concurrentHashMap = md3Var.o;
        long id = Thread.currentThread().getId();
        long j = md3Var.p;
        kze.o("Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper).", j == -1 || j == id);
        md3Var.p = id;
        ti8 ti8Var = this.L;
        ld3 ld3Var = (ld3) concurrentHashMap.get(ti8Var);
        if (ld3Var == null) {
            ld3 ld3Var2 = new ld3();
            ld3Var2.a = 1;
            concurrentHashMap.put(ti8Var, ld3Var2);
        } else {
            ld3Var.a++;
        }
        ld3 ld3Var3 = (ld3) concurrentHashMap.get(ti8Var);
        ld3Var3.getClass();
        Integer num = (Integer) md3Var.n.get(ti8Var.a);
        int intValue = (num == null || num.intValue() == -1) ? -1 : num.intValue();
        if (intValue == -1) {
            intValue = 13107200;
        }
        ld3Var3.c = intValue;
        ld3Var3.b = false;
        o0(this.Y.a.p() ? 4 : 2);
        yh8 yh8Var = this.Y;
        boolean z = yh8Var.l;
        A0(this.Q.c(yh8Var.e, z), yh8Var.n, yh8Var.m, z);
        f27 f27Var = this.I;
        ArrayList arrayList = f27Var.c;
        kze.p(!f27Var.l);
        for (int i = 0; i < arrayList.size(); i++) {
            e27 e27Var = (e27) arrayList.get(i);
            f27Var.e(e27Var);
            f27Var.h.add(e27Var);
        }
        f27Var.l = true;
        this.h.h(2);
    }

    public final void K(us2 us2Var) {
        ira iraVar;
        try {
            O(true, false, true, false);
            L();
            md3 md3Var = this.f;
            ti8 ti8Var = this.L;
            ConcurrentHashMap concurrentHashMap = md3Var.o;
            ld3 ld3Var = (ld3) concurrentHashMap.get(ti8Var);
            if (ld3Var != null) {
                int i = ld3Var.a - 1;
                ld3Var.a = i;
                if (i == 0) {
                    concurrentHashMap.remove(ti8Var);
                    md3Var.d();
                }
            }
            if (md3Var.o.isEmpty()) {
                md3Var.p = -1L;
            }
            c10 c10Var = this.Q;
            c10Var.c = null;
            c10Var.a();
            c10Var.b(0);
            ue3 ue3Var = this.d;
            if (ue3Var.h != null) {
                kze.o("DefaultTrackSelector is accessed on the wrong thread.", Thread.currentThread().equals(ue3Var.h));
            }
            if (Build.VERSION.SDK_INT >= 32 && (iraVar = ue3Var.i) != null) {
                iraVar.e();
                ue3Var.i = null;
            }
            ue3Var.a = null;
            ue3Var.b = null;
            o0(1);
        } finally {
            this.h.f();
            this.n.r();
            us2Var.e();
        }
    }

    public final void L() {
        for (int i = 0; i < this.a.length; i++) {
            vh0 vh0Var = this.b[i];
            synchronized (vh0Var.a) {
                vh0Var.J = null;
            }
            jd9 jd9Var = this.a[i];
            vh0 vh0Var2 = jd9Var.a;
            kze.p(vh0Var2.n == 0);
            vh0Var2.t();
            jd9Var.e = false;
            vh0 vh0Var3 = jd9Var.c;
            if (vh0Var3 != null) {
                kze.p(vh0Var3.n == 0);
                vh0Var3.t();
                jd9Var.f = false;
            }
        }
    }

    public final void M(int i, int i2, kna knaVar) {
        this.Z.a(1);
        f27 f27Var = this.I;
        f27Var.getClass();
        kze.f(i >= 0 && i <= i2 && i2 <= f27Var.c.size());
        f27Var.k = knaVar;
        f27Var.f(i, i2);
        u(f27Var.b(), false);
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
        float f = this.y.f().a;
        yv6 yv6Var = this.H;
        wv6 wv6Var = yv6Var.i;
        wv6 f2 = yv6Var.f();
        e5c e5cVar = null;
        wv6 wv6Var2 = wv6Var;
        boolean z2 = true;
        while (wv6Var2 != null && wv6Var2.e) {
            yh8 yh8Var = this.Y;
            e5c j = wv6Var2.j(f, yh8Var.a, yh8Var.l);
            e5c e5cVar2 = wv6Var2 == this.H.i ? j : e5cVar;
            e5c e5cVar3 = wv6Var2.o;
            h84[] h84VarArr = (h84[]) j.d;
            boolean z3 = false;
            if (((h84[]) e5cVar3.d).length == h84VarArr.length) {
                int i3 = 0;
                while (i3 < h84VarArr.length) {
                    if (j.p(e5cVar3, i3)) {
                        i3++;
                        e5cVar2 = e5cVar2;
                        j = j;
                    }
                }
                e5c e5cVar4 = e5cVar2;
                if (wv6Var2 == f2) {
                    z2 = false;
                }
                wv6Var2 = wv6Var2.m;
                e5cVar = e5cVar4;
            }
            yv6 yv6Var2 = this.H;
            if (z2) {
                wv6 wv6Var3 = yv6Var2.i;
                boolean z4 = (yv6Var2.s(wv6Var3) & 1) != 0;
                boolean[] zArr = new boolean[this.a.length];
                e5cVar2.getClass();
                long a = wv6Var3.a(e5cVar2, this.Y.s, z4, zArr);
                yh8 yh8Var2 = this.Y;
                if (yh8Var2.e == 4 || a == yh8Var2.s) {
                    z = false;
                } else {
                    z = false;
                    z3 = true;
                }
                yh8 yh8Var3 = this.Y;
                boolean z5 = z;
                i = 4;
                this.Y = x(yh8Var3.b, a, yh8Var3.c, yh8Var3.d, z3, 5);
                if (z3) {
                    Q(a, true);
                }
                f();
                boolean[] zArr2 = new boolean[this.a.length];
                int i4 = z5;
                while (true) {
                    jd9[] jd9VarArr = this.a;
                    if (i4 >= jd9VarArr.length) {
                        break;
                    }
                    int c = jd9VarArr[i4].c();
                    zArr2[i4] = this.a[i4].j();
                    jd9 jd9Var = this.a[i4];
                    tv9 tv9Var = wv6Var3.c[i4];
                    nd3 nd3Var = this.y;
                    long j2 = this.n0;
                    boolean z6 = zArr[i4];
                    vh0 vh0Var = jd9Var.a;
                    if (jd9.k(vh0Var)) {
                        if (tv9Var != vh0Var.r) {
                            jd9Var.a(vh0Var, nd3Var);
                        } else if (z6) {
                            vh0Var.D(j2, z5, true);
                        }
                    }
                    vh0 vh0Var2 = jd9Var.c;
                    if (vh0Var2 != null && jd9.k(vh0Var2)) {
                        if (tv9Var != vh0Var2.r) {
                            jd9Var.a(vh0Var2, nd3Var);
                        } else if (z6) {
                            vh0Var2.D(j2, z5, true);
                        }
                    }
                    if (c - this.a[i4].c() > 0) {
                        G(i4, z5);
                    }
                    this.l0 -= c - this.a[i4].c();
                    i4++;
                }
                j(this.n0, zArr2);
                a0(wv6Var3);
            } else {
                i = 4;
                yv6Var2.s(wv6Var2);
                if (wv6Var2.e) {
                    long max = Math.max(wv6Var2.g.b, this.n0 - wv6Var2.p);
                    if (this.P) {
                        int i5 = 0;
                        while (true) {
                            jd9[] jd9VarArr2 = this.a;
                            if (i5 < jd9VarArr2.length) {
                                if (this.H.k[i5] == wv6Var2 && jd9VarArr2[i5].h(wv6Var2)) {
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
                    wv6Var2.a(j, max, false, new boolean[wv6Var2.j.length]);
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
        cvb cvbVar;
        cvb cvbVar2;
        s17 s17Var;
        v4c v4cVar;
        e5c e5cVar;
        List list;
        this.h.g(2);
        this.V = false;
        if (this.W != null) {
            this.Z.a(1);
            this.W = null;
        }
        this.r0 = null;
        D0(false, true);
        nd3 nd3Var = this.y;
        nd3Var.b = false;
        fg2 fg2Var = (fg2) nd3Var.c;
        if (fg2Var.c) {
            fg2Var.a(fg2Var.g());
            fg2Var.c = false;
        }
        this.n0 = 1000000000000L;
        for (int i = 0; i < this.a.length; i++) {
            try {
                g(i);
            } catch (i74 | RuntimeException e) {
                rid.d("ExoPlayerImplInternal", "Disable failed.", e);
            }
        }
        this.u0 = -9223372036854775807L;
        if (z) {
            for (jd9 jd9Var : this.a) {
                try {
                    jd9Var.n();
                } catch (RuntimeException e2) {
                    rid.d("ExoPlayerImplInternal", "Reset failed.", e2);
                }
            }
        }
        this.l0 = 0;
        yh8 yh8Var = this.Y;
        s17 s17Var2 = yh8Var.b;
        long j4 = yh8Var.s;
        if (!this.Y.b.c()) {
            yh8 yh8Var2 = this.Y;
            zub zubVar = this.w;
            s17 s17Var3 = yh8Var2.b;
            cvb cvbVar3 = yh8Var2.a;
            if (!cvbVar3.p() && !cvbVar3.g(s17Var3.a, zubVar).f) {
                j = this.Y.s;
                if (z2) {
                    j2 = j4;
                    j3 = j;
                    z5 = false;
                } else {
                    this.m0 = null;
                    Pair l = l(this.Y.a);
                    s17Var2 = (s17) l.first;
                    long longValue = ((Long) l.second).longValue();
                    z5 = s17Var2.equals(this.Y.b) ? false : true;
                    j2 = longValue;
                    j3 = -9223372036854775807L;
                }
                this.H.b();
                this.f0 = false;
                cvbVar = this.Y.a;
                if (z3 || !(cvbVar instanceof dj8)) {
                    cvbVar2 = cvbVar;
                } else {
                    dj8 dj8Var = (dj8) cvbVar;
                    kna knaVar = this.I.k;
                    cvb[] cvbVarArr = dj8Var.k;
                    cvb[] cvbVarArr2 = new cvb[cvbVarArr.length];
                    for (int i2 = 0; i2 < cvbVarArr.length; i2++) {
                        cvbVarArr2[i2] = new cj8(cvbVarArr[i2]);
                    }
                    cvbVar2 = new dj8(cvbVarArr2, dj8Var.l, knaVar);
                    if (s17Var2.b != -1) {
                        cvbVar2.g(s17Var2.a, this.w);
                        int i3 = this.w.c;
                        bvb bvbVar = this.s;
                        cvbVar2.m(i3, bvbVar, 0L);
                        if (bvbVar.a()) {
                            s17Var = new s17(s17Var2.d, s17Var2.a);
                            yh8 yh8Var3 = this.Y;
                            int i4 = yh8Var3.e;
                            i74 i74Var = z4 ? null : yh8Var3.f;
                            if (z5) {
                                v4cVar = v4c.d;
                                e5cVar = this.e;
                                iq5 iq5Var = kq5.b;
                                list = bc9.e;
                            } else {
                                v4cVar = yh8Var3.h;
                                e5cVar = yh8Var3.i;
                                list = yh8Var3.j;
                            }
                            this.Y = new yh8(cvbVar2, s17Var, j3, j2, i4, i74Var, false, v4cVar, e5cVar, list, s17Var, yh8Var3.l, yh8Var3.m, yh8Var3.n, yh8Var3.o, j2, 0L, j2, 0L, false);
                            if (z3) {
                                yv6 yv6Var = this.H;
                                if (!yv6Var.q.isEmpty()) {
                                    ArrayList arrayList = new ArrayList();
                                    for (int i5 = 0; i5 < yv6Var.q.size(); i5++) {
                                        ((wv6) yv6Var.q.get(i5)).i();
                                    }
                                    yv6Var.q = arrayList;
                                    yv6Var.m = null;
                                    yv6Var.p();
                                }
                                f27 f27Var = this.I;
                                HashMap hashMap = f27Var.g;
                                for (d27 d27Var : hashMap.values()) {
                                    try {
                                        d27Var.a.p(d27Var.b);
                                    } catch (RuntimeException e3) {
                                        rid.d("MediaSourceList", "Failed to release child source.", e3);
                                    }
                                    sh0 sh0Var = d27Var.a;
                                    c27 c27Var = d27Var.c;
                                    sh0Var.s(c27Var);
                                    d27Var.a.r(c27Var);
                                }
                                hashMap.clear();
                                f27Var.h.clear();
                                f27Var.l = false;
                                return;
                            }
                            return;
                        }
                    }
                }
                s17Var = s17Var2;
                yh8 yh8Var32 = this.Y;
                int i42 = yh8Var32.e;
                if (z4) {
                }
                if (z5) {
                }
                this.Y = new yh8(cvbVar2, s17Var, j3, j2, i42, i74Var, false, v4cVar, e5cVar, list, s17Var, yh8Var32.l, yh8Var32.m, yh8Var32.n, yh8Var32.o, j2, 0L, j2, 0L, false);
                if (z3) {
                }
            }
        }
        j = this.Y.c;
        if (z2) {
        }
        this.H.b();
        this.f0 = false;
        cvbVar = this.Y.a;
        if (z3) {
        }
        cvbVar2 = cvbVar;
        s17Var = s17Var2;
        yh8 yh8Var322 = this.Y;
        int i422 = yh8Var322.e;
        if (z4) {
        }
        if (z5) {
        }
        this.Y = new yh8(cvbVar2, s17Var, j3, j2, i422, i74Var, false, v4cVar, e5cVar, list, s17Var, yh8Var322.l, yh8Var322.m, yh8Var322.n, yh8Var322.o, j2, 0L, j2, 0L, false);
        if (z3) {
        }
    }

    public final void P() {
        wv6 wv6Var = this.H.i;
        this.c0 = wv6Var != null && wv6Var.g.h && this.b0;
    }

    public final void Q(long j, boolean z) {
        wv6 wv6Var = this.H.i;
        long j2 = j + (wv6Var == null ? 1000000000000L : wv6Var.p);
        this.n0 = j2;
        ((fg2) this.y.c).a(j2);
        for (jd9 jd9Var : this.a) {
            long j3 = this.n0;
            vh0 d = jd9Var.d(wv6Var);
            if (d != null) {
                d.D(j3, false, z);
            }
        }
        for (wv6 wv6Var2 = r0.i; wv6Var2 != null; wv6Var2 = wv6Var2.m) {
            for (h84 h84Var : (h84[]) wv6Var2.o.d) {
                if (h84Var != null) {
                    h84Var.s();
                }
            }
        }
    }

    public final void R(cvb cvbVar, cvb cvbVar2) {
        if (cvbVar.p() && cvbVar2.p()) {
            return;
        }
        ArrayList arrayList = this.E;
        int size = arrayList.size() - 1;
        if (size < 0) {
            Collections.sort(arrayList);
        } else {
            ht2.u(arrayList.get(size));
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
        for (jd9 jd9Var : this.a) {
            long j3 = this.n0;
            long j4 = this.o0;
            vh0 vh0Var = jd9Var.c;
            vh0 vh0Var2 = jd9Var.a;
            long j5 = jd9.k(vh0Var2) ? vh0Var2.j(j3, j4) : Long.MAX_VALUE;
            if (vh0Var != null && vh0Var.n != 0) {
                j5 = Math.min(j5, vh0Var.j(j3, j4));
            }
            r2 = Math.min(r2, ifc.i0(j5));
        }
        if (this.Y.m()) {
            wv6 wv6Var = this.H.i;
            if ((wv6Var != null ? wv6Var.m : null) != null) {
                if ((ifc.T(r2) * this.Y.o.a) + this.n0 >= r1.e()) {
                    r2 = Math.min(r2, j2);
                }
            }
        }
        this.h.a.sendEmptyMessageAtTime(2, j + r2);
    }

    public final void V(boolean z) {
        s17 s17Var = this.H.i.g.a;
        long X = X(s17Var, this.Y.s, true, false);
        if (X != this.Y.s) {
            yh8 yh8Var = this.Y;
            this.Y = x(s17Var, X, yh8Var.c, yh8Var.d, z, 5);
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
    public final void W(e84 e84Var) {
        s17 u;
        boolean z;
        long j;
        long j2;
        boolean z2;
        s17 s17Var;
        long j3;
        long j4;
        long j5;
        long j6;
        yh8 yh8Var;
        int i;
        long j7;
        int i2;
        long j8;
        s17 s17Var2;
        long j9;
        long X;
        yh8 yh8Var2;
        s17 s17Var3;
        cvb cvbVar;
        long j10;
        f84 f84Var = this;
        if (f84Var.V) {
            if (f84Var.W != null) {
                f84Var.X++;
                f84Var.Z.a(1);
            }
            f84Var.W = e84Var;
            return;
        }
        f84Var.Z.a(1);
        Pair S = S(f84Var.Y.a, e84Var, true, f84Var.g0, f84Var.h0, f84Var.s, f84Var.w);
        if (S == null) {
            Pair l = f84Var.l(f84Var.Y.a);
            u = (s17) l.first;
            j2 = ((Long) l.second).longValue();
            z = !f84Var.Y.a.p();
            j = -9223372036854775807L;
        } else {
            Object obj = S.first;
            long longValue = ((Long) S.second).longValue();
            long j11 = e84Var.c == -9223372036854775807L ? -9223372036854775807L : longValue;
            yv6 yv6Var = f84Var.H;
            yh8 yh8Var3 = f84Var.Y;
            u = yv6Var.u(yh8Var3, yh8Var3.a, obj, longValue, true, false);
            if (u.c()) {
                f84Var.Y.a.g(u.a, f84Var.w);
                if (f84Var.w.e(u.b) == u.c) {
                    f84Var.w.getClass();
                    ea eaVar = ea.c;
                }
                f84Var.w.getClass();
                ea.c.a(u.b).getClass();
                z = true;
                j = Math.max(j11, 0L);
                j2 = 0;
            } else {
                z = e84Var.c == -9223372036854775807L;
                j = j11;
                j2 = longValue;
            }
        }
        try {
            try {
                if (f84Var.Y.a.p()) {
                    f84Var.m0 = e84Var;
                } else {
                    yh8 yh8Var4 = f84Var.Y;
                    if (S == null) {
                        if (yh8Var4.e != 1) {
                            f84Var.o0(4);
                        }
                        f84Var.O(false, true, false, true);
                    } else {
                        try {
                            if (u.equals(yh8Var4.b)) {
                                try {
                                    wv6 wv6Var = f84Var.H.i;
                                    if (wv6Var == null || !wv6Var.e || j2 == 0) {
                                        j6 = j2;
                                    } else {
                                        in6 in6Var = wv6Var.a;
                                        long j12 = f84Var.s.l;
                                        if (f84Var.U && j12 != -9223372036854775807L) {
                                            f84Var.T.getClass();
                                        }
                                        j6 = in6Var.h(j2, f84Var.S);
                                    }
                                    if (ifc.i0(j6) == ifc.i0(f84Var.Y.s) && ((i = (yh8Var = f84Var.Y).e) == 2 || i == 3)) {
                                        j7 = yh8Var.s;
                                        i2 = 2;
                                        j8 = j7;
                                        z2 = z;
                                        s17Var2 = u;
                                        j9 = j;
                                        f84Var.Y = f84Var.x(s17Var2, j7, j9, j8, z2, i2);
                                    }
                                    z2 = z;
                                    s17Var = u;
                                    j5 = j;
                                } catch (Throwable th) {
                                    th = th;
                                    z2 = z;
                                    s17Var = u;
                                    j5 = j;
                                    j3 = j5;
                                    j4 = j2;
                                    f84Var.Y = f84Var.x(s17Var, j4, j3, j4, z2, 2);
                                    throw th;
                                }
                            } else {
                                z2 = z;
                                s17Var = u;
                                j5 = j;
                                j6 = j2;
                            }
                            f84Var.C0(cvbVar, s17Var3, cvbVar, yh8Var2.b, j10, true);
                            s17Var2 = s17Var3;
                            j9 = j10;
                            j7 = X;
                            i2 = 2;
                            j8 = j7;
                            f84Var = this;
                            f84Var.Y = f84Var.x(s17Var2, j7, j9, j8, z2, i2);
                        } catch (Throwable th2) {
                            th = th2;
                            s17Var = s17Var3;
                            j3 = j10;
                            j4 = X;
                            f84Var.Y = f84Var.x(s17Var, j4, j3, j4, z2, 2);
                            throw th;
                        }
                        X = f84Var.X(s17Var, j6, f84Var.z(), f84Var.Y.e == 4);
                        z2 |= j2 != X;
                        yh8Var2 = f84Var.Y;
                        s17Var3 = s17Var;
                        cvbVar = yh8Var2.a;
                        j10 = j5;
                    }
                }
                z2 = z;
                s17Var2 = u;
                j7 = j2;
                j9 = j;
                i2 = 2;
                j8 = j7;
                f84Var = this;
                f84Var.Y = f84Var.x(s17Var2, j7, j9, j8, z2, i2);
            } catch (Throwable th3) {
                th = th3;
                z2 = z;
                s17Var = u;
                j4 = j2;
                j3 = j;
            }
        } catch (Throwable th4) {
            th = th4;
            z2 = z;
            s17Var = u;
            j3 = j;
        }
    }

    public final long X(s17 s17Var, long j, boolean z, boolean z2) {
        yv6 yv6Var;
        byte b;
        w0();
        boolean z3 = true;
        D0(false, true);
        if (z2 || this.Y.e == 3) {
            o0(2);
        }
        wv6 wv6Var = this.H.i;
        wv6 wv6Var2 = wv6Var;
        while (wv6Var2 != null && !s17Var.equals(wv6Var2.g.a)) {
            wv6Var2 = wv6Var2.m;
        }
        if (z || wv6Var != wv6Var2 || (wv6Var2 != null && wv6Var2.p + j < 0)) {
            for (int i = 0; i < this.a.length; i++) {
                g(i);
            }
            this.u0 = -9223372036854775807L;
            if (wv6Var2 != null) {
                while (true) {
                    yv6Var = this.H;
                    if (yv6Var.i == wv6Var2) {
                        break;
                    }
                    yv6Var.a();
                }
                yv6Var.s(wv6Var2);
                wv6Var2.p = 1000000000000L;
                kze.p(!z());
                j(this.H.d().e(), new boolean[this.a.length]);
                a0(wv6Var2);
            }
        }
        f();
        if (this.U) {
            for (jd9 jd9Var : this.a) {
                if (jd9Var.j() && ((b = jd9Var.a.b) == 2 || b == 4)) {
                    this.V = true;
                    break;
                }
            }
        }
        yv6 yv6Var2 = this.H;
        if (wv6Var2 != null) {
            yv6Var2.s(wv6Var2);
            if (!wv6Var2.e) {
                wv6Var2.g = wv6Var2.g.b(j, -9223372036854775807L);
            } else if (wv6Var2.f) {
                if (this.U) {
                    this.T.getClass();
                    if (!this.Y.a.p() && wv6Var2.g.a.equals(this.Y.b)) {
                        long j2 = wv6Var2.p + j;
                        boolean z4 = true;
                        for (jd9 jd9Var2 : this.a) {
                            if (jd9Var2.j()) {
                                vh0 d = jd9Var2.d(wv6Var2);
                                z4 &= d != null && d.I(j2);
                            }
                        }
                        if (z4) {
                            in6 in6Var = wv6Var2.a;
                            long j3 = this.Y.s;
                            t1a t1aVar = t1a.e;
                            if (in6Var.h(j3, t1aVar) == wv6Var2.a.h(j, t1aVar)) {
                                z3 = false;
                            }
                        }
                    }
                }
                j = wv6Var2.a.k(j);
                wv6Var2.a.l(j - this.x);
            }
            Q(j, z3);
            C();
        } else {
            yv6Var2.b();
            Q(j, true);
        }
        t(false);
        this.h.h(2);
        return j;
    }

    public final void Y(xi8 xi8Var) {
        xi8Var.getClass();
        xjb xjbVar = this.h;
        if (xi8Var.e != this.r) {
            xjbVar.c(15, xi8Var).b();
            return;
        }
        synchronized (xi8Var) {
        }
        try {
            xi8Var.a.d(xi8Var.c, xi8Var.d);
            xi8Var.a(true);
            int i = this.Y.e;
            if (i == 3 || i == 2) {
                xjbVar.h(2);
            }
        } catch (Throwable th) {
            xi8Var.a(true);
            throw th;
        }
    }

    public final void Z(xi8 xi8Var) {
        Looper looper = xi8Var.e;
        if (looper.getThread().isAlive()) {
            this.F.a(looper, null).e(new zw3(this, xi8Var));
        } else {
            rid.f("TAG", "Trying to send message on a dead thread.");
            xi8Var.a(false);
        }
    }

    @Override // uv6
    public final void a(vv6 vv6Var) {
        this.h.c(8, vv6Var).b();
    }

    public final void a0(wv6 wv6Var) {
        for (int i = 0; i < this.a.length; i++) {
            wv6Var.h[i] = true;
        }
    }

    @Override // uhc
    public final void b(long j, long j2, np4 np4Var, MediaFormat mediaFormat) {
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
    public final void b0(o00 o00Var, boolean z) {
        byte b;
        ira iraVar;
        f84 f84Var;
        ue3 ue3Var = this.d;
        if (!ue3Var.j.equals(o00Var)) {
            ue3Var.j = o00Var;
            if (ue3Var.g.A0 && Build.VERSION.SDK_INT >= 32 && (iraVar = ue3Var.i) != null && iraVar.b && (f84Var = ue3Var.a) != null) {
                f84Var.h.c(10, null).b();
            }
        }
        if (!z) {
            o00Var = null;
        }
        c10 c10Var = this.Q;
        if (!Objects.equals(c10Var.d, o00Var)) {
            c10Var.d = o00Var;
            if (o00Var != null) {
                int i = o00Var.c;
                b = 3;
                switch (i) {
                    case 0:
                        rid.f("AudioFocusManager", "Specify a proper usage in the audio attributes for audio focus handling. Using AUDIOFOCUS_GAIN by default.");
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
                        b10.p(i, "Unidentified audio usage: ", "AudioFocusManager");
                        break;
                    case 16:
                        b = 4;
                        break;
                }
                c10Var.f = b;
                kze.e("Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.", b != 1 || b == 0);
            }
            b = 0;
            c10Var.f = b;
            kze.e("Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.", b != 1 || b == 0);
        }
        yh8 yh8Var = this.Y;
        boolean z2 = yh8Var.l;
        A0(c10Var.c(yh8Var.e, z2), yh8Var.n, yh8Var.m, z2);
    }

    public final void c(a84 a84Var, int i) {
        this.Z.a(1);
        f27 f27Var = this.I;
        if (i == -1) {
            i = f27Var.c.size();
        }
        u(f27Var.a(i, a84Var.a, a84Var.b), false);
    }

    public final void c0(int i) {
        for (jd9 jd9Var : this.a) {
            vh0 vh0Var = jd9Var.a;
            byte b = vh0Var.b;
            if (b == 1 || b == 2) {
                vh0Var.d(10, Integer.valueOf(i));
                vh0 vh0Var2 = jd9Var.c;
                if (vh0Var2 != null) {
                    vh0Var2.d(10, Integer.valueOf(i));
                }
            }
        }
    }

    public final void d() {
        for (jd9 jd9Var : this.a) {
            xx9 xx9Var = this.U ? this.T : null;
            jd9Var.a.d(18, xx9Var);
            vh0 vh0Var = jd9Var.c;
            if (vh0Var != null) {
                vh0Var.d(18, xx9Var);
            }
        }
    }

    public final void d0(boolean z, us2 us2Var) {
        if (this.i0 != z) {
            this.i0 = z;
            if (!z) {
                for (jd9 jd9Var : this.a) {
                    jd9Var.n();
                }
            }
        }
        if (us2Var != null) {
            us2Var.e();
        }
    }

    public final boolean e() {
        if (this.P) {
            for (jd9 jd9Var : this.a) {
                if (jd9Var.g()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void e0(y74 y74Var) {
        for (jd9 jd9Var : this.a) {
            vh0 vh0Var = jd9Var.a;
            if (vh0Var.b == 4) {
                vh0Var.d(23, y74Var);
                vh0 vh0Var2 = jd9Var.c;
                if (vh0Var2 != null) {
                    vh0Var2.d(23, y74Var);
                }
            }
        }
    }

    public final void f() {
        vh0 vh0Var;
        if (this.P && e()) {
            for (jd9 jd9Var : this.a) {
                int c = jd9Var.c();
                nd3 nd3Var = this.y;
                if (jd9Var.g()) {
                    byte b = jd9Var.d;
                    byte b2 = 1;
                    boolean z = b == 5 || b == 2;
                    if (b != 5 && b != 3) {
                        b2 = 0;
                    }
                    if (z) {
                        try {
                            vh0Var = jd9Var.a;
                        } catch (RuntimeException e) {
                            rid.d("RendererHolder", "Disable prewarming failed.", e);
                        }
                    } else {
                        vh0Var = jd9Var.c;
                        vh0Var.getClass();
                    }
                    jd9Var.a(vh0Var, nd3Var);
                    try {
                        jd9Var.l(z);
                    } catch (RuntimeException e2) {
                        rid.d("RendererHolder", "Reset prewarming failed.", e2);
                    }
                    jd9Var.d = b2;
                }
                this.l0 -= c - jd9Var.c();
            }
            this.u0 = -9223372036854775807L;
        }
    }

    public final void f0(a84 a84Var) {
        this.Z.a(1);
        int i = a84Var.c;
        kna knaVar = a84Var.b;
        ArrayList arrayList = a84Var.a;
        if (i != -1) {
            this.m0 = new e84(new dj8(arrayList, knaVar), a84Var.c, a84Var.d);
        }
        f27 f27Var = this.I;
        ArrayList arrayList2 = f27Var.c;
        f27Var.f(0, arrayList2.size());
        u(f27Var.a(arrayList2.size(), arrayList, knaVar), false);
    }

    public final void g(int i) {
        jd9[] jd9VarArr = this.a;
        int c = jd9VarArr[i].c();
        jd9 jd9Var = jd9VarArr[i];
        vh0 vh0Var = jd9Var.a;
        nd3 nd3Var = this.y;
        jd9Var.a(vh0Var, nd3Var);
        vh0 vh0Var2 = jd9Var.c;
        if (vh0Var2 != null) {
            byte b = jd9Var.d;
            boolean z = true;
            if (b != 5 && b != 1 && b != 3) {
                z = false;
            }
            jd9Var.a(vh0Var2, nd3Var);
            jd9Var.l(false);
            if (z) {
                vh0 vh0Var3 = jd9Var.a;
                vh0Var2.getClass();
                vh0Var2.d(17, vh0Var3);
            }
        }
        jd9Var.d = (byte) 0;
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
    
        if (((long) ((r4.e() - r30.n0) / r30.y.f().a)) <= r18) goto L151;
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
        yh8 yh8Var;
        long j3;
        boolean z4;
        boolean z5;
        long j4;
        boolean z6;
        boolean z7;
        yh8 yh8Var2;
        int i2;
        byte b;
        long j5;
        xv6 e;
        wv6 wv6Var;
        long j6;
        int i3;
        wv6 d;
        wv6 d2;
        byte b2;
        jd9[] jd9VarArr;
        yv6 yv6Var;
        boolean z8;
        wv6 wv6Var2;
        wv6 wv6Var3;
        int i4;
        wv6 a;
        boolean z9;
        byte b3;
        int i5;
        int i6;
        int i7;
        boolean z10;
        wv6[] wv6VarArr;
        byte b4;
        wv6 wv6Var4;
        byte b5;
        byte b6;
        wv6 c;
        wv6 wv6Var5;
        boolean z11;
        e5c e5cVar;
        long j7;
        boolean z12;
        this.F.getClass();
        long uptimeMillis = SystemClock.uptimeMillis();
        this.h.g(2);
        yh8 yh8Var3 = this.Y;
        int i8 = yh8Var3.e;
        if (i8 == 1 || i8 == 4) {
            return;
        }
        int i9 = 0;
        if (yh8Var3.a.p() || !this.I.l) {
            j = uptimeMillis;
            i = 5;
        } else {
            this.H.r(this.n0);
            yv6 yv6Var2 = this.H;
            wv6 wv6Var6 = yv6Var2.l;
            if (wv6Var6 == null || (!wv6Var6.g.i && wv6Var6.g() && yv6Var2.l.g.e != -9223372036854775807L && yv6Var2.n < 100)) {
                yv6 yv6Var3 = this.H;
                long j8 = this.n0;
                yh8 yh8Var4 = this.Y;
                j5 = -9223372036854775807L;
                wv6 wv6Var7 = yv6Var3.l;
                if (wv6Var7 == null) {
                    j = uptimeMillis;
                    e = yv6Var3.h(yh8Var4.a, yh8Var4.b, yh8Var4.c, yh8Var4.s, -9223372036854775807L);
                } else {
                    j = uptimeMillis;
                    e = yv6Var3.e(yh8Var4.a, wv6Var7, j8);
                }
                if (e != null) {
                    yv6 yv6Var4 = this.H;
                    wv6 wv6Var8 = yv6Var4.l;
                    long j9 = wv6Var8 == null ? 1000000000000L : (wv6Var8.p + wv6Var8.g.e) - e.b;
                    int i10 = 0;
                    while (true) {
                        if (i10 >= yv6Var4.q.size()) {
                            wv6Var = null;
                            break;
                        }
                        xv6 xv6Var = ((wv6) yv6Var4.q.get(i10)).g;
                        long j10 = xv6Var.e;
                        long j11 = e.e;
                        if ((j10 == -9223372036854775807L || j10 == j11) && xv6Var.b == e.b && xv6Var.a.equals(e.a)) {
                            wv6Var = (wv6) yv6Var4.q.remove(i10);
                            break;
                        }
                        i10++;
                    }
                    if (wv6Var == null) {
                        f84 f84Var = (f84) yv6Var4.e.b;
                        vh0[] vh0VarArr = f84Var.b;
                        ue3 ue3Var = f84Var.d;
                        md3 md3Var = f84Var.f;
                        ti8 ti8Var = f84Var.L;
                        md3Var.getClass();
                        oz6 oz6Var = new oz6(md3Var, ti8Var);
                        f27 f27Var = f84Var.I;
                        e5c e5cVar2 = f84Var.e;
                        f84Var.t0.getClass();
                        wv6Var = new wv6(vh0VarArr, j9, ue3Var, oz6Var, f27Var, e, e5cVar2);
                    } else {
                        wv6Var.g = e;
                        wv6Var.p = j9;
                    }
                    wv6 wv6Var9 = yv6Var4.l;
                    if (wv6Var9 == null) {
                        yv6Var4.i = wv6Var;
                        Arrays.fill(yv6Var4.j, wv6Var);
                        Arrays.fill(yv6Var4.k, wv6Var);
                    } else if (wv6Var != wv6Var9.m) {
                        wv6Var9.b();
                        wv6Var9.m = wv6Var;
                        wv6Var9.c();
                    }
                    yv6Var4.o = null;
                    yv6Var4.l = wv6Var;
                    yv6Var4.n++;
                    yv6Var4.q();
                    if (!wv6Var.d) {
                        long j12 = e.b;
                        wv6Var.d = true;
                        wv6Var.a.o(this, j12);
                    } else if (wv6Var.e) {
                        this.h.c(8, wv6Var.a).b();
                    }
                    if (this.H.i == wv6Var) {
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
            yv6 yv6Var5 = this.H;
            long j13 = 10000000;
            if (!this.c0 && this.P && !this.v0 && !e() && (c = yv6Var5.c()) != null && c == yv6Var5.d() && (wv6Var5 = c.m) != null && (z11 = wv6Var5.e)) {
                kze.p(z11);
                if (((long) ((wv6Var5.e() - this.n0) / this.y.f().a)) > 10000000) {
                    j6 = 10000000;
                    i3 = 0;
                } else {
                    int i11 = 0;
                    while (true) {
                        wv6[] wv6VarArr2 = yv6Var5.k;
                        if (i11 >= wv6VarArr2.length) {
                            break;
                        }
                        wv6 wv6Var10 = wv6VarArr2[i11];
                        wv6Var10.getClass();
                        wv6VarArr2[i11] = wv6Var10.m;
                        yv6Var5.q();
                        i11++;
                    }
                    jd9[] jd9VarArr2 = this.a;
                    i9 = 0;
                    wv6 c2 = yv6Var5.c();
                    if (c2 != null) {
                        e5c e5cVar3 = c2.o;
                        boolean z13 = false;
                        while (i9 < jd9VarArr2.length) {
                            if (e5cVar3.q(i9)) {
                                jd9 jd9Var = jd9VarArr2[i9];
                                if (jd9Var.c == null || jd9Var.g()) {
                                    e5cVar = e5cVar3;
                                    j7 = j13;
                                    z12 = false;
                                } else {
                                    jd9 jd9Var2 = jd9VarArr2[i9];
                                    kze.p(!jd9Var2.g());
                                    if (jd9.k(jd9Var2.a)) {
                                        jd9Var2.d = (byte) 4;
                                    } else {
                                        vh0 vh0Var = jd9Var2.c;
                                        if (vh0Var != null && vh0Var.n != 0) {
                                            jd9Var2.d = (byte) 5;
                                        } else if (jd9Var2.d == 0) {
                                            jd9Var2.d = (byte) 2;
                                        } else {
                                            jd9Var2.d = (byte) 3;
                                        }
                                    }
                                    e5cVar = e5cVar3;
                                    j7 = j13;
                                    z12 = false;
                                    i(c2, i9, false, c2.e());
                                }
                            } else {
                                e5cVar = e5cVar3;
                                j7 = j13;
                                z12 = z13;
                            }
                            i9++;
                            z13 = z12;
                            e5cVar3 = e5cVar;
                            j13 = j7;
                        }
                        j6 = j13;
                        boolean z14 = z13;
                        i3 = z14;
                        if (e()) {
                            this.u0 = c2.a.n();
                            i3 = z14;
                            if (!c2.g()) {
                                yv6Var5.s(c2);
                                t(z14);
                                C();
                                i3 = z14;
                            }
                        }
                    }
                }
                boolean z15 = this.P;
                jd9[] jd9VarArr3 = this.a;
                yv6 yv6Var6 = this.H;
                d = yv6Var6.d();
                if (d != null) {
                    if (d.m != null && !this.c0) {
                        wv6 d3 = yv6Var6.d();
                        if (d3.e) {
                            jd9[] jd9VarArr4 = this.a;
                            int length = jd9VarArr4.length;
                            int i12 = i3;
                            while (true) {
                                if (i12 < length) {
                                    jd9 jd9Var3 = jd9VarArr4[i12];
                                    if (!jd9Var3.e(d3, jd9Var3.a) || !jd9Var3.e(d3, jd9Var3.c)) {
                                        break;
                                    } else {
                                        i12++;
                                    }
                                } else if (!e() || yv6Var6.c() != yv6Var6.d()) {
                                    wv6 wv6Var11 = d.m;
                                    if (wv6Var11.e || this.n0 >= wv6Var11.e()) {
                                        boolean z16 = d.m.e;
                                        if (z16) {
                                            kze.p(z16);
                                        }
                                        e5c e5cVar4 = d.o;
                                        int i13 = i3;
                                        while (true) {
                                            wv6VarArr = yv6Var6.j;
                                            if (i13 >= wv6VarArr.length) {
                                                break;
                                            }
                                            wv6[] wv6VarArr3 = yv6Var6.k;
                                            wv6 wv6Var12 = wv6VarArr3[i13];
                                            wv6 wv6Var13 = wv6VarArr[i13];
                                            if (wv6Var12 == wv6Var13) {
                                                wv6Var13.getClass();
                                                wv6VarArr3[i13] = wv6Var13.m;
                                            }
                                            wv6 wv6Var14 = wv6VarArr[i13];
                                            wv6Var14.getClass();
                                            wv6VarArr[i13] = wv6Var14.m;
                                            yv6Var6.q();
                                            wv6VarArr[i13].getClass();
                                            i13++;
                                        }
                                        wv6 wv6Var15 = wv6VarArr[i3];
                                        wv6Var15.getClass();
                                        e5c e5cVar5 = wv6Var15.o;
                                        cvb cvbVar = this.Y.a;
                                        long j14 = j5;
                                        C0(cvbVar, wv6Var15.g.a, cvbVar, d.g.a, -9223372036854775807L, false);
                                        if (wv6Var15.e && ((z15 && this.u0 != j14) || wv6Var15.a.n() != j14)) {
                                            this.u0 = j14;
                                            boolean z17 = z15 && !this.v0;
                                            if (z17) {
                                                int i14 = 0;
                                                while (true) {
                                                    if (i14 >= jd9VarArr3.length) {
                                                        break;
                                                    }
                                                    boolean q = e5cVar5.q(i14);
                                                    h84[] h84VarArr = (h84[]) e5cVar5.d;
                                                    if (q && jd9VarArr3[i14].a.b != -2 && !hi7.a(h84VarArr[i14].n().t, h84VarArr[i14].n().l) && !jd9VarArr3[i14].g()) {
                                                        z17 = false;
                                                        break;
                                                    }
                                                    i14++;
                                                }
                                            }
                                            if (!z17) {
                                                long e2 = wv6Var15.e();
                                                int length2 = jd9VarArr3.length;
                                                int i15 = 0;
                                                while (i15 < length2) {
                                                    jd9 jd9Var4 = jd9VarArr3[i15];
                                                    vh0 vh0Var2 = jd9Var4.c;
                                                    vh0 vh0Var3 = jd9Var4.a;
                                                    if (jd9.k(vh0Var3) && (b6 = jd9Var4.d) != 5 && b6 != 2) {
                                                        jd9.o(vh0Var3, e2);
                                                    }
                                                    if (vh0Var2 == null || vh0Var2.n == 0 || (b5 = jd9Var4.d) == 4 || b5 == 3) {
                                                        wv6Var4 = wv6Var15;
                                                    } else {
                                                        wv6Var4 = wv6Var15;
                                                        jd9.o(vh0Var2, e2);
                                                    }
                                                    i15++;
                                                    wv6Var15 = wv6Var4;
                                                }
                                                wv6 wv6Var16 = wv6Var15;
                                                if (!wv6Var16.g()) {
                                                    yv6Var6.s(wv6Var16);
                                                    t(false);
                                                    C();
                                                }
                                            }
                                        }
                                        for (jd9 jd9Var5 : jd9VarArr3) {
                                            long e3 = wv6Var15.e();
                                            vh0 vh0Var4 = jd9Var5.a;
                                            int i16 = jd9Var5.b;
                                            boolean q2 = e5cVar4.q(i16);
                                            boolean q3 = e5cVar5.q(i16);
                                            vh0 vh0Var5 = jd9Var5.c;
                                            if (vh0Var5 == null || (b4 = jd9Var5.d) == 4 || b4 == 3 || (b4 == 0 && jd9.k(vh0Var4))) {
                                                vh0Var5 = vh0Var4;
                                            }
                                            if (q2 && !vh0Var5.E) {
                                                boolean z18 = vh0Var4.b == -2;
                                                id9 id9Var = ((id9[]) e5cVar4.c)[i16];
                                                id9 id9Var2 = ((id9[]) e5cVar5.c)[i16];
                                                if (!q3 || !Objects.equals(id9Var2, id9Var) || z18 || jd9Var5.g()) {
                                                    jd9.o(vh0Var5, e3);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else if (d.g.i || this.c0) {
                        for (jd9 jd9Var6 : jd9VarArr3) {
                            if (jd9Var6.i(d)) {
                                vh0 d4 = jd9Var6.d(d);
                                d4.getClass();
                                if (d4.m()) {
                                    long j15 = d.g.e;
                                    long j16 = (j15 == j5 || j15 == Long.MIN_VALUE) ? j5 : j15 + d.p;
                                    vh0 d5 = jd9Var6.d(d);
                                    d5.getClass();
                                    jd9.o(d5, j16);
                                }
                            }
                        }
                    }
                }
                yv6 yv6Var7 = this.H;
                d2 = yv6Var7.d();
                if (d2 != null && yv6Var7.i != d2) {
                    for (i7 = 0; i7 < this.a.length; i7++) {
                        if (!d2.h[i7]) {
                            wv6 d6 = yv6Var7.d();
                            e5c e5cVar6 = d6.o;
                            jd9[] jd9VarArr5 = this.a;
                            boolean z19 = true;
                            for (jd9 jd9Var7 : jd9VarArr5) {
                                int c3 = jd9Var7.c();
                                nd3 nd3Var = this.y;
                                int m = jd9Var7.m(jd9Var7.a, d6, e5cVar6, nd3Var);
                                int m2 = jd9Var7.m(jd9Var7.c, d6, e5cVar6, nd3Var);
                                if (m == 1) {
                                    m = m2;
                                }
                                if ((m & 2) != 0 && (z10 = this.k0) && z10) {
                                    this.k0 = false;
                                    if (this.Y.p) {
                                        this.h.h(2);
                                    }
                                }
                                this.l0 -= c3 - jd9Var7.c();
                                z19 &= (m & 1) != 0;
                            }
                            if (z19) {
                                for (int i17 = 0; i17 < jd9VarArr5.length; i17++) {
                                    if (e5cVar6.q(i17) && !jd9VarArr5[i17].i(d6)) {
                                        i(d6, i17, false, d6.e());
                                    }
                                }
                            }
                            b2 = 3;
                            if (z19) {
                                a0(yv6Var7.d());
                            }
                            jd9VarArr = this.a;
                            yv6Var = this.H;
                            z8 = false;
                            loop9: while (s0() && !this.c0 && (wv6Var2 = yv6Var.i) != null && (wv6Var3 = wv6Var2.m) != null && this.n0 >= wv6Var3.e()) {
                                for (i4 = 0; i4 < this.a.length; i4++) {
                                    if (!wv6Var3.h[i4]) {
                                        break loop9;
                                    }
                                }
                                if (z8) {
                                    E(-1);
                                }
                                this.v0 = false;
                                a = yv6Var.a();
                                a.getClass();
                                if (this.Y.b.a.equals(a.g.a.a)) {
                                    s17 s17Var = this.Y.b;
                                    if (s17Var.b == -1) {
                                        s17 s17Var2 = a.g.a;
                                        if (s17Var2.b == -1 && s17Var.e != s17Var2.e) {
                                            z9 = true;
                                            xv6 xv6Var2 = a.g;
                                            s17 s17Var3 = xv6Var2.a;
                                            boolean z20 = z9;
                                            long j17 = xv6Var2.b;
                                            b3 = b2;
                                            this.Y = x(s17Var3, j17, xv6Var2.d, j17, !z20, 0);
                                            P();
                                            B0();
                                            for (i5 = 0; i5 < jd9VarArr.length; i5++) {
                                                if ((!this.P ? false : this.a[i5].g()) && a == yv6Var.k[i5]) {
                                                    jd9 jd9Var8 = jd9VarArr[i5];
                                                    byte b7 = jd9Var8.d;
                                                    if (b7 == 4 || b7 == 5) {
                                                        boolean z21 = b7 == 5;
                                                        vh0 vh0Var6 = jd9Var8.a;
                                                        vh0 vh0Var7 = jd9Var8.c;
                                                        if (z21) {
                                                            vh0Var7.getClass();
                                                            vh0Var7.d(17, vh0Var6);
                                                        } else {
                                                            vh0Var7.getClass();
                                                            vh0Var6.d(17, vh0Var7);
                                                        }
                                                        jd9Var8.d = jd9Var8.d == 5 ? (byte) 0 : (byte) 1;
                                                    } else if (b7 == 2) {
                                                        jd9Var8.d = (byte) 0;
                                                    } else if (b7 == b3) {
                                                        jd9Var8.d = (byte) 1;
                                                    }
                                                }
                                            }
                                            if (this.Y.e == b3) {
                                                u0();
                                            }
                                            e5c e5cVar7 = yv6Var.i.o;
                                            for (i6 = 0; i6 < jd9VarArr.length; i6++) {
                                                if (e5cVar7.q(i6)) {
                                                    jd9 jd9Var9 = jd9VarArr[i6];
                                                    vh0 vh0Var8 = jd9Var9.c;
                                                    vh0 vh0Var9 = jd9Var9.a;
                                                    if (jd9.k(vh0Var9)) {
                                                        vh0Var9.i();
                                                    } else if (vh0Var8 != null && vh0Var8.n != 0) {
                                                        vh0Var8.i();
                                                    }
                                                }
                                            }
                                            b2 = b3;
                                            z8 = true;
                                        }
                                    }
                                }
                                z9 = false;
                                xv6 xv6Var22 = a.g;
                                s17 s17Var32 = xv6Var22.a;
                                boolean z202 = z9;
                                long j172 = xv6Var22.b;
                                b3 = b2;
                                this.Y = x(s17Var32, j172, xv6Var22.d, j172, !z202, 0);
                                P();
                                B0();
                                while (i5 < jd9VarArr.length) {
                                }
                                if (this.Y.e == b3) {
                                }
                                e5c e5cVar72 = yv6Var.i.o;
                                while (i6 < jd9VarArr.length) {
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
                jd9VarArr = this.a;
                yv6Var = this.H;
                z8 = false;
                loop9: while (s0()) {
                    while (i4 < this.a.length) {
                    }
                    if (z8) {
                    }
                    this.v0 = false;
                    a = yv6Var.a();
                    a.getClass();
                    if (this.Y.b.a.equals(a.g.a.a)) {
                    }
                    z9 = false;
                    xv6 xv6Var222 = a.g;
                    s17 s17Var322 = xv6Var222.a;
                    boolean z2022 = z9;
                    long j1722 = xv6Var222.b;
                    b3 = b2;
                    this.Y = x(s17Var322, j1722, xv6Var222.d, j1722, !z2022, 0);
                    P();
                    B0();
                    while (i5 < jd9VarArr.length) {
                    }
                    if (this.Y.e == b3) {
                    }
                    e5c e5cVar722 = yv6Var.i.o;
                    while (i6 < jd9VarArr.length) {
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
            jd9[] jd9VarArr32 = this.a;
            yv6 yv6Var62 = this.H;
            d = yv6Var62.d();
            if (d != null) {
            }
            yv6 yv6Var72 = this.H;
            d2 = yv6Var72.d();
            if (d2 != null) {
                while (i7 < this.a.length) {
                }
            }
            b2 = 3;
            jd9VarArr = this.a;
            yv6Var = this.H;
            z8 = false;
            loop9: while (s0()) {
            }
            i = 5;
            this.t0.getClass();
        }
        wv6 wv6Var17 = this.H.i;
        long j18 = j;
        if (wv6Var17 == null) {
            U(j18);
            return;
        }
        Trace.beginSection("doSomeWork");
        B0();
        if (wv6Var17.e) {
            this.F.getClass();
            this.o0 = ifc.T(SystemClock.elapsedRealtime());
            wv6Var17.a.l(this.Y.s - this.x);
            int i18 = 0;
            boolean z22 = false;
            z = true;
            z2 = true;
            while (true) {
                jd9[] jd9VarArr6 = this.a;
                if (i18 >= jd9VarArr6.length) {
                    break;
                }
                jd9 jd9Var10 = jd9VarArr6[i18];
                if (jd9Var10.c() == 0) {
                    G(i18, false);
                } else {
                    long j19 = this.n0;
                    long j20 = this.o0;
                    vh0 vh0Var10 = jd9Var10.c;
                    vh0 vh0Var11 = jd9Var10.a;
                    if (jd9.k(vh0Var11)) {
                        vh0Var11.B(j19, j20);
                    }
                    if (vh0Var10 != null && vh0Var10.n != 0) {
                        vh0Var10.B(j19, j20);
                    }
                    boolean z23 = z2 && jd9Var10.f();
                    boolean z24 = (this.V && jd9Var10.j() && ((b = jd9Var10.a.b) == 2 || b == 4) && !jd9Var10.f()) ? true : z22;
                    vh0 d7 = jd9Var10.d(wv6Var17);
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
            wv6Var17.a.j();
            z = true;
            z2 = true;
        }
        long j21 = wv6Var17.g.e;
        if (z2 && wv6Var17.e) {
            j2 = -9223372036854775807L;
            if (j21 == -9223372036854775807L || j21 <= this.Y.s) {
                z3 = true;
                if (z3 && this.c0) {
                    this.c0 = false;
                    int i19 = this.Y.n;
                    this.Z.a(0);
                    A0(this.Q.c(this.Y.e, false), i19, i, false);
                }
                if (z3 || !wv6Var17.g.i) {
                    yh8Var = this.Y;
                    if (yh8Var.e != 2) {
                        yv6 yv6Var8 = this.H;
                        if (this.l0 == 0) {
                            z6 = B();
                            j3 = j2;
                        } else {
                            if (z) {
                                if (yh8Var.g) {
                                    wv6 wv6Var18 = yv6Var8.i;
                                    long j22 = t0(yh8Var.a, wv6Var18.g.a) ? this.J.h : j2;
                                    wv6 wv6Var19 = yv6Var8.l;
                                    boolean z26 = wv6Var19.g() && wv6Var19.g.i;
                                    boolean z27 = wv6Var19.g.a.c() && !wv6Var19.e;
                                    if (!z26 && !z27) {
                                        long n = n(wv6Var19.d());
                                        md3 md3Var2 = this.f;
                                        ti8 ti8Var2 = this.L;
                                        cvb cvbVar2 = this.Y.a;
                                        s17 s17Var4 = wv6Var18.g.a;
                                        float f = this.y.f().a;
                                        j3 = j2;
                                        boolean z28 = this.Y.l;
                                        boolean z29 = this.d0;
                                        md3Var2.getClass();
                                        long j23 = j22;
                                        yu6 yu6Var = cvbVar2.m(cvbVar2.g(s17Var4.a, md3Var2.b).c, md3Var2.a, 0L).b.b;
                                        if (yu6Var != null) {
                                            String scheme = yu6Var.a.getScheme();
                                            if (TextUtils.isEmpty(scheme) || md3.q.contains(scheme)) {
                                                z5 = true;
                                                long H = ifc.H(n, f);
                                                j4 = !z29 ? z5 ? md3Var2.k : md3Var2.j : z5 ? md3Var2.i : md3Var2.h;
                                                if (j23 != j3) {
                                                    j4 = Math.min(j23 / 2, j4);
                                                }
                                                if (j4 > 0 && H < j4) {
                                                    if (!(!z5 ? md3Var2.l : false)) {
                                                        int b8 = md3Var2.b(ti8Var2);
                                                        ld3 ld3Var = (ld3) md3Var2.o.get(ti8Var2);
                                                        ld3Var.getClass();
                                                    }
                                                }
                                                z6 = true;
                                            }
                                        }
                                        z5 = false;
                                        long H2 = ifc.H(n, f);
                                        if (!z29) {
                                        }
                                        if (j23 != j3) {
                                        }
                                        if (j4 > 0) {
                                            if (!(!z5 ? md3Var2.l : false)) {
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
                                nd3 nd3Var2 = this.y;
                                z4 = true;
                                nd3Var2.b = true;
                                ((fg2) nd3Var2.c).b();
                                u0();
                                if (this.Y.e == 2) {
                                    int i20 = 0;
                                    while (true) {
                                        jd9[] jd9VarArr7 = this.a;
                                        if (i20 >= jd9VarArr7.length) {
                                            break;
                                        }
                                        if (jd9VarArr7[i20].i(wv6Var17)) {
                                            F(i20);
                                        }
                                        i20++;
                                    }
                                    yh8 yh8Var5 = this.Y;
                                    if (!yh8Var5.g && yh8Var5.r < 500000 && y(this.H.l) && s0()) {
                                        long j24 = this.s0;
                                        vjb vjbVar = this.F;
                                        if (j24 == -9223372036854775807L) {
                                            vjbVar.getClass();
                                            this.s0 = SystemClock.elapsedRealtime();
                                        } else {
                                            vjbVar.getClass();
                                            if (SystemClock.elapsedRealtime() - this.s0 >= 4000) {
                                                throw new zgb(0, 4000);
                                            }
                                        }
                                        boolean z30 = (s0() || this.Y.e != 3) ? false : z4;
                                        z7 = (!this.k0 && this.j0 && z30) ? z4 : false;
                                        yh8Var2 = this.Y;
                                        if (yh8Var2.p != z7) {
                                            yh8Var2 = yh8Var2.i(z7);
                                            this.Y = yh8Var2;
                                        }
                                        this.j0 = false;
                                        if (!z7 && (i2 = yh8Var2.e) != 4 && (z30 || i2 == 2 || (i2 == 3 && this.l0 != 0))) {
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
                                yh8Var2 = this.Y;
                                if (yh8Var2.p != z7) {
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
                            for (wv6 wv6Var20 = this.H.i; wv6Var20 != null; wv6Var20 = wv6Var20.m) {
                                for (h84 h84Var : (h84[]) wv6Var20.o.d) {
                                    if (h84Var != null) {
                                        h84Var.t();
                                    }
                                }
                            }
                            kd3 kd3Var = this.J;
                            long j25 = kd3Var.h;
                            if (j25 != j3) {
                                long j26 = j25 + kd3Var.b;
                                kd3Var.h = j26;
                                long j27 = kd3Var.g;
                                if (j27 != j3 && j26 > j27) {
                                    kd3Var.h = j27;
                                }
                                kd3Var.l = j3;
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
                    yh8Var2 = this.Y;
                    if (yh8Var2.p != z7) {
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
                yh8Var2 = this.Y;
                if (yh8Var2.p != z7) {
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
        yh8Var = this.Y;
        if (yh8Var.e != 2) {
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
        yh8Var2 = this.Y;
        if (yh8Var2.p != z7) {
        }
        this.j0 = false;
        if (!z7) {
        }
        Trace.endSection();
    }

    public final void h0(zh8 zh8Var) {
        this.h.g(16);
        nd3 nd3Var = this.y;
        nd3Var.c(zh8Var);
        zh8 f = nd3Var.f();
        w(f, f.a, true, true);
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i;
        xjb xjbVar;
        int i2;
        wv6 wv6Var;
        s17 s17Var;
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
                    W((e84) message.obj);
                    break;
                case 4:
                    h0((zh8) message.obj);
                    break;
                case 5:
                    this.S = (t1a) message.obj;
                    break;
                case 6:
                    v0(false, true);
                    break;
                case 7:
                    K((us2) message.obj);
                    return true;
                case 8:
                    v((vv6) message.obj);
                    break;
                case 9:
                    q((vv6) message.obj);
                    break;
                case 10:
                    this.d.i((d5c) message.obj);
                    N();
                    break;
                case 11:
                    j0(message.arg1);
                    break;
                case 12:
                    m0(message.arg1 != 0);
                    break;
                case 13:
                    d0(message.arg1 != 0, (us2) message.obj);
                    break;
                case 14:
                    Y((xi8) message.obj);
                    break;
                case 15:
                    Z((xi8) message.obj);
                    break;
                case 16:
                    zh8 zh8Var = (zh8) message.obj;
                    w(zh8Var, zh8Var.a, true, false);
                    break;
                case 17:
                    f0((a84) message.obj);
                    break;
                case 18:
                    c((a84) message.obj, message.arg1);
                    break;
                case 19:
                    I((b84) message.obj);
                    break;
                case 20:
                    M(message.arg1, message.arg2, (kna) message.obj);
                    break;
                case 21:
                    n0((kna) message.obj);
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
                    i0((k74) message.obj);
                    break;
                case 29:
                    J();
                    break;
                case op7.S /* 30 */:
                    Pair pair = (Pair) message.obj;
                    q0(pair.first, (us2) pair.second);
                    break;
                case 31:
                    b0((o00) message.obj, message.arg1 != 0);
                    break;
                case 32:
                    r0(((Float) message.obj).floatValue());
                    break;
                case 33:
                    o(message.arg1);
                    break;
                case 34:
                    p();
                    break;
                case 35:
                    p0((uhc) message.obj);
                    break;
                case 36:
                    k0(((Boolean) message.obj).booleanValue());
                    break;
                case 37:
                    this.V = false;
                    e84 e84Var = this.W;
                    if (e84Var != null) {
                        W(e84Var);
                        this.W = null;
                        break;
                    }
                    break;
                case 38:
                    l0((xx9) message.obj);
                    break;
                case 39:
                    e0((y74) message.obj);
                    break;
                case 40:
                    c0(message.arg1);
                    break;
                default:
                    return false;
            }
        } catch (i74 e) {
            e = e;
            byte b = e.d;
            yv6 yv6Var = this.H;
            if (b == 1 && e.r == null) {
                jd9 jd9Var = this.a[e.f];
                wv6 wv6Var2 = yv6Var.i;
                while (true) {
                    if (wv6Var2 == null) {
                        wv6Var2 = yv6Var.d();
                        break;
                    }
                    if (jd9Var.i(wv6Var2)) {
                        break;
                    }
                    wv6Var2 = wv6Var2.m;
                }
                if (wv6Var2 != null) {
                    e = e.a(wv6Var2.g.a);
                }
            }
            int i4 = e.f;
            byte b2 = e.d;
            xjb xjbVar2 = this.h;
            if (b2 == 1 && (s17Var = e.r) != null && A(i4, s17Var)) {
                this.v0 = true;
                f();
                wv6 k = yv6Var.k(i4);
                wv6 wv6Var3 = yv6Var.i;
                if (wv6Var3 != k) {
                    while (wv6Var3 != null) {
                        wv6 wv6Var4 = wv6Var3.m;
                        if (wv6Var4 == k) {
                            break;
                        }
                        wv6Var3 = wv6Var4;
                    }
                }
                yv6Var.s(wv6Var3);
                if (this.Y.e != 4) {
                    C();
                    xjbVar2.h(2);
                }
            } else {
                i74 i74Var = this.r0;
                if (i74Var != null) {
                    i74Var.addSuppressed(e);
                    e = this.r0;
                }
                if (e.d != 1 || yv6Var.i == yv6Var.f()) {
                    xjbVar = xjbVar2;
                } else {
                    wv6 wv6Var5 = yv6Var.i;
                    while (true) {
                        if (wv6Var5 == null) {
                            wv6Var5 = yv6Var.d();
                            break;
                        }
                        if (wv6Var5.g.a.equals(e.r)) {
                            break;
                        }
                        wv6Var5 = wv6Var5.m;
                    }
                    while (true) {
                        wv6Var = yv6Var.i;
                        if (wv6Var == wv6Var5) {
                            break;
                        }
                        yv6Var.a();
                    }
                    kze.k(wv6Var);
                    E(message.what);
                    xv6 xv6Var = wv6Var.g;
                    s17 s17Var2 = xv6Var.a;
                    long j = xv6Var.b;
                    xjbVar = xjbVar2;
                    this.Y = x(s17Var2, j, xv6Var.d, j, true, 0);
                }
                if (e.s && (this.r0 == null || (i2 = e.a) == 5004 || i2 == 5003)) {
                    rid.g("ExoPlayerImplInternal", "Recoverable renderer error", e);
                    if (this.r0 == null) {
                        this.r0 = e;
                    }
                    wjb c = xjbVar.c(25, e);
                    Handler handler = xjbVar.a;
                    Message message2 = c.a;
                    message2.getClass();
                    handler.sendMessageAtFrontOfQueue(message2);
                    c.a();
                } else {
                    rid.d("ExoPlayerImplInternal", "Playback error", e);
                    v0(true, false);
                    this.Y = this.Y.f(e);
                }
            }
        } catch (RuntimeException e2) {
            i74 i74Var2 = new i74(2, e2, ((e2 instanceof IllegalStateException) || (e2 instanceof IllegalArgumentException)) ? 1004 : 1000);
            rid.d("ExoPlayerImplInternal", "Playback error", i74Var2);
            v0(true, false);
            this.Y = this.Y.f(i74Var2);
        } catch (ki0 e3) {
            s(e3, 1002);
        } catch (q08 e4) {
            boolean z2 = e4.a;
            byte b3 = e4.b;
            if (b3 == 1) {
                i = z2 ? 3001 : 3003;
            } else {
                if (b3 == 4) {
                    i = z2 ? 3002 : 3004;
                }
                s(e4, r3);
            }
            r3 = i;
            s(e4, r3);
        } catch (qs3 e5) {
            s(e5, e5.a);
        } catch (s83 e6) {
            s(e6, e6.a);
        } catch (IOException e7) {
            s(e7, 2000);
        }
        E(message.what);
        return true;
    }

    public final void i(wv6 wv6Var, int i, boolean z, long j) {
        jd9 jd9Var = this.a[i];
        boolean j2 = jd9Var.j();
        vh0 vh0Var = jd9Var.a;
        if (j2) {
            return;
        }
        boolean z2 = wv6Var == this.H.i;
        e5c e5cVar = wv6Var.o;
        id9 id9Var = ((id9[]) e5cVar.c)[i];
        h84 h84Var = ((h84[]) e5cVar.d)[i];
        boolean z3 = s0() && this.Y.e == 3;
        boolean z4 = !z && z3;
        this.l0++;
        tv9 tv9Var = wv6Var.c[i];
        long j3 = wv6Var.p;
        s17 s17Var = wv6Var.g.a;
        vh0 vh0Var2 = jd9Var.c;
        int length = h84Var != null ? h84Var.length() : 0;
        np4[] np4VarArr = new np4[length];
        for (int i2 = 0; i2 < length; i2++) {
            h84Var.getClass();
            np4VarArr[i2] = h84Var.i(i2);
        }
        byte b = jd9Var.d;
        nd3 nd3Var = this.y;
        if (b == 0 || b == 2 || b == 5) {
            jd9Var.e = true;
            kze.p(vh0Var.n == 0);
            vh0Var.d = id9Var;
            vh0Var.H = s17Var;
            vh0Var.n = (byte) 1;
            vh0Var.r(z4, z2);
            vh0Var.C(np4VarArr, tv9Var, j, j3, s17Var);
            vh0Var.D(j, z4, true);
            nd3Var.i(vh0Var);
        } else {
            jd9Var.f = true;
            vh0Var2.getClass();
            kze.p(vh0Var2.n == 0);
            vh0Var2.d = id9Var;
            vh0Var2.H = s17Var;
            vh0Var2.n = (byte) 1;
            vh0Var2.r(z4, z2);
            vh0Var2.C(np4VarArr, tv9Var, j, j3, s17Var);
            vh0Var2.D(j, z4, true);
            nd3Var.i(vh0Var2);
        }
        z74 z74Var = new z74(this);
        vh0 d = jd9Var.d(wv6Var);
        d.getClass();
        d.d(11, z74Var);
        if (z3 && z2) {
            jd9Var.p();
        }
    }

    public final void i0(k74 k74Var) {
        this.t0 = k74Var;
        cvb cvbVar = this.Y.a;
        yv6 yv6Var = this.H;
        yv6Var.getClass();
        k74Var.getClass();
        if (yv6Var.q.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < yv6Var.q.size(); i++) {
            ((wv6) yv6Var.q.get(i)).i();
        }
        yv6Var.q = arrayList;
        yv6Var.m = null;
        yv6Var.p();
    }

    public final void j(long j, boolean[] zArr) {
        jd9[] jd9VarArr;
        f84 f84Var;
        long j2;
        kze.p(!z());
        wv6 d = this.H.d();
        e5c e5cVar = d.o;
        int i = 0;
        while (true) {
            jd9VarArr = this.a;
            if (i >= jd9VarArr.length) {
                break;
            }
            if (!e5cVar.q(i)) {
                jd9VarArr[i].n();
            }
            i++;
        }
        int i2 = 0;
        while (i2 < jd9VarArr.length) {
            if (!e5cVar.q(i2) || jd9VarArr[i2].i(d)) {
                f84Var = this;
                j2 = j;
            } else {
                f84Var = this;
                j2 = j;
                f84Var.i(d, i2, zArr[i2], j2);
            }
            i2++;
            this = f84Var;
            j = j2;
        }
    }

    public final void j0(int i) {
        this.g0 = i;
        cvb cvbVar = this.Y.a;
        yv6 yv6Var = this.H;
        yv6Var.g = i;
        int w = yv6Var.w(cvbVar);
        if ((w & 1) != 0) {
            V(true);
        } else if ((w & 2) != 0) {
            f();
        }
        t(false);
    }

    public final long k(cvb cvbVar, Object obj, long j) {
        zub zubVar = this.w;
        int i = cvbVar.g(obj, zubVar).c;
        bvb bvbVar = this.s;
        cvbVar.n(i, bvbVar);
        if (bvbVar.e != -9223372036854775807L && bvbVar.a() && bvbVar.h) {
            return ifc.T(ifc.E(bvbVar.f) - bvbVar.e) - (j + zubVar.e);
        }
        return -9223372036854775807L;
    }

    public final void k0(boolean z) {
        if (!z) {
            e84 e84Var = this.W;
            xjb xjbVar = this.h;
            if (e84Var != null && this.V && !xjbVar.a.hasMessages(37)) {
                this.X++;
            }
            int i = this.X;
            if (i > 0) {
                this.O.e(new om3((Object) this, i, (byte) 6));
            }
            this.X = 0;
            this.V = false;
            xjbVar.g(37);
            e84 e84Var2 = this.W;
            if (e84Var2 != null) {
                W(e84Var2);
                this.W = null;
                this.V = false;
            }
        }
        this.U = z;
        d();
    }

    public final Pair l(cvb cvbVar) {
        long j = 0;
        if (cvbVar.p()) {
            return Pair.create(yh8.u, 0L);
        }
        int a = cvbVar.a(this.h0);
        Pair i = cvbVar.i(this.s, this.w, a, -9223372036854775807L);
        s17 u = this.H.u(this.Y, cvbVar, i.first, 0L, true, false);
        long longValue = ((Long) i.second).longValue();
        if (u.c()) {
            Object obj = u.a;
            zub zubVar = this.w;
            cvbVar.g(obj, zubVar);
            if (u.c == zubVar.e(u.b)) {
                ea eaVar = ea.c;
            }
        } else {
            j = longValue;
        }
        return Pair.create(u, Long.valueOf(j));
    }

    public final void l0(xx9 xx9Var) {
        this.T = xx9Var;
        d();
    }

    public final long m(wv6 wv6Var, int i) {
        if (wv6Var == null) {
            return 0L;
        }
        if (wv6Var.e) {
            jd9[] jd9VarArr = this.a;
            if (jd9VarArr[i].i(wv6Var)) {
                vh0 d = jd9VarArr[i].d(wv6Var);
                Objects.requireNonNull(d);
                return d.y;
            }
        }
        return wv6Var.p;
    }

    public final void m0(boolean z) {
        this.h0 = z;
        cvb cvbVar = this.Y.a;
        yv6 yv6Var = this.H;
        yv6Var.h = z;
        int w = yv6Var.w(cvbVar);
        if ((w & 1) != 0) {
            V(true);
        } else if ((w & 2) != 0) {
            f();
        }
        t(false);
    }

    public final long n(long j) {
        wv6 wv6Var = this.H.l;
        if (wv6Var == null) {
            return 0L;
        }
        return Math.max(0L, j - (this.n0 - wv6Var.p));
    }

    public final void n0(kna knaVar) {
        this.Z.a(1);
        f27 f27Var = this.I;
        int size = f27Var.c.size();
        if (knaVar.c() != size) {
            knaVar = knaVar.a().b(0, size);
        }
        f27Var.k = knaVar;
        u(f27Var.b(), false);
    }

    public final void o(int i) {
        yh8 yh8Var = this.Y;
        A0(i, yh8Var.n, yh8Var.m, yh8Var.l);
    }

    public final void o0(int i) {
        yh8 yh8Var = this.Y;
        if (yh8Var.e != i) {
            if (i != 2) {
                this.s0 = -9223372036854775807L;
            }
            if (i != 3 && yh8Var.p) {
                yh8Var = yh8Var.i(false);
                this.Y = yh8Var;
            }
            this.Y = yh8Var.h(i);
        }
    }

    public final void p() {
        r0(this.w0);
    }

    public final void p0(uhc uhcVar) {
        for (jd9 jd9Var : this.a) {
            vh0 vh0Var = jd9Var.a;
            byte b = vh0Var.b;
            if (b == 2 || b == 4) {
                vh0Var.d(7, uhcVar);
                vh0 vh0Var2 = jd9Var.c;
                if (vh0Var2 != null) {
                    vh0Var2.d(7, uhcVar);
                }
            }
        }
    }

    public final void q(vv6 vv6Var) {
        yv6 yv6Var = this.H;
        wv6 wv6Var = yv6Var.l;
        if (wv6Var != null && wv6Var.a == vv6Var) {
            yv6Var.r(this.n0);
            C();
            return;
        }
        wv6 wv6Var2 = yv6Var.m;
        if (wv6Var2 == null || wv6Var2.a != vv6Var) {
            return;
        }
        D();
    }

    public final void q0(Object obj, us2 us2Var) {
        for (jd9 jd9Var : this.a) {
            vh0 vh0Var = jd9Var.a;
            if (vh0Var.b == 2) {
                byte b = jd9Var.d;
                if (b == 5 || b == 3 || b == 1) {
                    vh0 vh0Var2 = jd9Var.c;
                    vh0Var2.getClass();
                    vh0Var2.d(1, obj);
                } else {
                    vh0Var.d(1, obj);
                }
            }
        }
        int i = this.Y.e;
        if (i == 3 || i == 2) {
            this.h.h(2);
        }
        if (us2Var != null) {
            us2Var.e();
        }
    }

    @Override // aba
    public final void r(bba bbaVar) {
        this.h.c(9, (vv6) bbaVar).b();
    }

    public final void r0(float f) {
        this.w0 = f;
        float f2 = f * this.Q.g;
        for (jd9 jd9Var : this.a) {
            vh0 vh0Var = jd9Var.a;
            if (vh0Var.b == 1) {
                vh0Var.d(2, Float.valueOf(f2));
                vh0 vh0Var2 = jd9Var.c;
                if (vh0Var2 != null) {
                    vh0Var2.d(2, Float.valueOf(f2));
                }
            }
        }
    }

    public final void s(IOException iOException, int i) {
        i74 i74Var = new i74(0, iOException, i);
        wv6 wv6Var = this.H.i;
        if (wv6Var != null) {
            i74Var = i74Var.a(wv6Var.g.a);
        }
        rid.d("ExoPlayerImplInternal", "Playback error", i74Var);
        v0(false, false);
        this.Y = this.Y.f(i74Var);
    }

    public final boolean s0() {
        yh8 yh8Var = this.Y;
        return yh8Var.l && yh8Var.n == 0;
    }

    public final void t(boolean z) {
        wv6 wv6Var = this.H.l;
        s17 s17Var = wv6Var == null ? this.Y.b : wv6Var.g.a;
        boolean equals = this.Y.k.equals(s17Var);
        if (!equals) {
            this.Y = this.Y.c(s17Var);
        }
        yh8 yh8Var = this.Y;
        yh8Var.q = wv6Var == null ? yh8Var.s : wv6Var.d();
        yh8 yh8Var2 = this.Y;
        yh8Var2.r = n(yh8Var2.q);
        if ((!equals || z) && wv6Var != null && wv6Var.e) {
            y0(wv6Var.g.a, wv6Var.o);
        }
    }

    public final boolean t0(cvb cvbVar, s17 s17Var) {
        if (s17Var.c() || cvbVar.p()) {
            return false;
        }
        int i = cvbVar.g(s17Var.a, this.w).c;
        bvb bvbVar = this.s;
        cvbVar.n(i, bvbVar);
        return bvbVar.a() && bvbVar.h && bvbVar.e != -9223372036854775807L;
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
    public final void u(cvb cvbVar, boolean z) {
        yv6 yv6Var;
        boolean z2;
        s17 s17Var;
        long j;
        cvb cvbVar2;
        bvb bvbVar;
        long j2;
        int i;
        long j3;
        int i2;
        boolean z3;
        boolean z4;
        boolean z5;
        int i3;
        boolean z6;
        yh8 yh8Var;
        zub zubVar;
        boolean z7;
        yv6 yv6Var2;
        long j4;
        cvb cvbVar3;
        long j5;
        long j6;
        int i4;
        cvb cvbVar4;
        d84 d84Var;
        int i5;
        long longValue;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        cvb cvbVar5;
        s17 s17Var2;
        jd9[] jd9VarArr;
        yv6 yv6Var3;
        boolean z12;
        long j7;
        long j8;
        yh8 yh8Var2 = this.Y;
        e84 e84Var = this.m0;
        yv6 yv6Var4 = this.H;
        int i6 = this.g0;
        boolean z13 = this.h0;
        bvb bvbVar2 = this.s;
        zub zubVar2 = this.w;
        boolean z14 = this.R;
        if (cvbVar.p()) {
            s17 s17Var3 = yh8.u;
            boolean z15 = (s17Var3.equals(yh8Var2.b) && yh8Var2.s == 0) ? false : true;
            cvbVar3 = cvbVar;
            d84Var = new d84(s17Var3, 0L, -9223372036854775807L, false, true, false, z15, z15 && z && !yh8Var2.a.p() && !yh8Var2.a.g(yh8Var2.b.a, zubVar2).f, 4);
        } else {
            s17 s17Var4 = yh8Var2.b;
            Object obj = s17Var4.a;
            cvb cvbVar6 = yh8Var2.a;
            if (cvbVar6.p() || cvbVar6.g(s17Var4.a, zubVar2).f) {
                yv6Var = yv6Var4;
                z2 = true;
            } else {
                yv6Var = yv6Var4;
                z2 = false;
            }
            long j9 = (yh8Var2.b.c() || z2) ? yh8Var2.c : yh8Var2.s;
            if (e84Var != null) {
                s17Var = s17Var4;
                j = 1;
                cvbVar2 = cvbVar;
                Pair S = S(cvbVar2, e84Var, true, i6, z13, bvbVar2, zubVar2);
                if (S == null) {
                    i = cvbVar2.a(z13);
                    longValue = j9;
                    z11 = true;
                    z10 = false;
                    z9 = false;
                } else {
                    long j10 = e84Var.c;
                    Object obj2 = S.first;
                    if (j10 == -9223372036854775807L) {
                        i = cvbVar2.g(obj2, zubVar2).c;
                        longValue = j9;
                        z8 = false;
                    } else {
                        longValue = ((Long) S.second).longValue();
                        obj = obj2;
                        i = -1;
                        z8 = true;
                    }
                    z9 = yh8Var2.e == 4;
                    z10 = z8;
                    z11 = false;
                }
                z4 = z11;
                z5 = z10;
                z3 = z9;
                i2 = -1;
                long j11 = longValue;
                bvbVar = bvbVar2;
                j2 = j11;
            } else {
                s17Var = s17Var4;
                j = 1;
                cvbVar2 = cvbVar;
                if (yh8Var2.a.p()) {
                    i = cvbVar2.a(z13);
                    bvbVar = bvbVar2;
                } else if (cvbVar2.b(obj) == -1) {
                    int T = T(bvbVar2, zubVar2, i6, z13, obj, yh8Var2.a, cvbVar2);
                    bvbVar = bvbVar2;
                    cvbVar2 = cvbVar2;
                    zubVar2 = zubVar2;
                    if (T == -1) {
                        i3 = cvbVar2.a(z13);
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
                    bvbVar = bvbVar2;
                    if (j9 == -9223372036854775807L) {
                        int i7 = cvbVar2.g(obj, zubVar2).c;
                        obj = obj;
                        i = i7;
                    } else if (z2) {
                        yh8Var2.a.g(s17Var.a, zubVar2);
                        if (yh8Var2.a.m(zubVar2.c, bvbVar, 0L).m == yh8Var2.a.b(s17Var.a)) {
                            Pair i8 = cvbVar2.i(bvbVar, zubVar2, cvbVar2.g(obj, zubVar2).c, j9 + zubVar2.e);
                            obj = i8.first;
                            j3 = ((Long) i8.second).longValue();
                        } else if (cvbVar2.g(obj, zubVar2).d != -9223372036854775807L) {
                            j3 = ifc.j(j9, 0L, zubVar2.d - 1);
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
                Pair i9 = cvbVar2.i(bvbVar, zubVar2, i, -9223372036854775807L);
                obj = i9.first;
                j2 = ((Long) i9.second).longValue();
                yh8Var = yh8Var2;
                zubVar = zubVar2;
                z7 = z14;
                yv6Var2 = yv6Var;
                j4 = -9223372036854775807L;
            } else {
                yh8Var = yh8Var2;
                zubVar = zubVar2;
                z7 = z14;
                yv6Var2 = yv6Var;
                j4 = j2;
            }
            Object obj3 = obj;
            s17 u = yv6Var2.u(yh8Var, cvbVar, obj3, j2, z7, z2);
            yh8 yh8Var3 = yh8Var;
            cvbVar3 = cvbVar;
            int i10 = u.e;
            boolean z16 = i10 == i2 || ((i5 = s17Var.e) != i2 && i10 >= i5);
            boolean equals = s17Var.a.equals(obj3);
            boolean z17 = equals && !s17Var.c() && !u.c() && z16;
            if (!z2 && j9 == j4) {
                Object obj4 = s17Var.a;
                int i11 = s17Var.b;
                if (obj4.equals(u.a)) {
                    cvbVar3.g(u.a, zubVar);
                    if (s17Var.c()) {
                        zubVar.g(i11);
                    }
                    if (u.c()) {
                        zubVar.g(u.b);
                    }
                }
            }
            if (z17) {
                u = s17Var;
            }
            if (!u.c()) {
                if (equals && s17Var.c()) {
                    cvbVar3.g(obj3, zubVar).getClass();
                    ca a = ea.c.a(s17Var.b);
                    a.getClass();
                    long j12 = yh8Var3.c;
                    if (j12 == -9223372036854775807L || 0 > j12) {
                        int i12 = a.a;
                        int i13 = s17Var.c;
                        if (i12 > i13 && a.d[i13] == 2) {
                            long j13 = cvbVar3.g(obj3, zubVar).d;
                            j5 = j13 != -9223372036854775807L ? Math.min(j13 - j, j2) : j2;
                            j6 = j5;
                        }
                    }
                }
                j5 = j2;
                j6 = j4;
            } else if (u.equals(s17Var)) {
                j6 = j4;
                j5 = yh8Var3.s;
            } else {
                cvbVar3.g(u.a, zubVar);
                if (u.c == zubVar.e(u.b)) {
                    ea eaVar = ea.c;
                }
                j6 = j4;
                j5 = 0;
            }
            boolean z18 = (u.equals(yh8Var3.b) && j5 == yh8Var3.s) ? false : true;
            int i14 = cvbVar3.b(yh8Var3.b.a) == -1 ? 4 : 3;
            Object obj5 = u.a;
            Object obj6 = yh8Var3.b.a;
            boolean equals2 = obj5.equals(obj6);
            cvb cvbVar7 = obj6;
            if (equals2) {
                cvbVar7 = obj6;
                if (u.b != -1) {
                    cvbVar3.g(u.a, zubVar).getClass();
                    ca a2 = ea.c.a(u.b);
                    int i15 = u.c;
                    int[] iArr = a2.d;
                    if (i15 < iArr.length) {
                        int i16 = iArr[i15];
                        cvbVar7 = i15;
                    }
                    i4 = 0;
                    cvbVar4 = i15;
                    d84Var = new d84(u, j5, j6, z3, z4, z5, z18, (z18 || !z || yh8Var3.a.p() || yh8Var3.a.g(yh8Var3.b.a, zubVar).f) ? false : true, i4);
                }
            }
            i4 = i14;
            cvbVar4 = cvbVar7;
            d84Var = new d84(u, j5, j6, z3, z4, z5, z18, (z18 || !z || yh8Var3.a.p() || yh8Var3.a.g(yh8Var3.b.a, zubVar).f) ? false : true, i4);
        }
        s17 s17Var5 = d84Var.a;
        long j14 = d84Var.b;
        try {
            if (d84Var.e) {
                if (this.Y.e != 1) {
                    o0(4);
                }
                O(false, false, false, true);
            }
            jd9[] jd9VarArr2 = this.a;
            int length = jd9VarArr2.length;
            int i17 = 0;
            cvb cvbVar8 = cvbVar4;
            while (i17 < length) {
                jd9 jd9Var = jd9VarArr2[i17];
                vh0 vh0Var = jd9Var.a;
                boolean equals3 = vh0Var.G.equals(cvbVar3);
                if (equals3 == 0) {
                    vh0Var.G = cvbVar3;
                    vh0Var.J();
                    vh0Var.z();
                }
                vh0 vh0Var2 = jd9Var.c;
                if (vh0Var2 != null && !vh0Var2.G.equals(cvbVar3)) {
                    vh0Var2.G = cvbVar3;
                    vh0Var2.J();
                    vh0Var2.z();
                }
                i17++;
                cvbVar8 = equals3;
            }
            try {
                if (d84Var.g) {
                    cvb cvbVar9 = cvbVar3;
                    if (!cvbVar9.p()) {
                        try {
                            for (wv6 wv6Var = this.H.i; wv6Var != null; wv6Var = wv6Var.m) {
                                if (wv6Var.g.a.equals(s17Var5)) {
                                    wv6Var.g = this.H.l(cvbVar9, wv6Var.g);
                                }
                            }
                            s17Var2 = s17Var5;
                            try {
                                j14 = X(s17Var2, j14, z(), d84Var.d);
                                yh8 yh8Var4 = this.Y;
                                s17 s17Var6 = s17Var2;
                                C0(cvbVar, s17Var6, yh8Var4.a, yh8Var4.b, !d84Var.f ? j14 : -9223372036854775807L, false);
                                if (!d84Var.g || d84Var.c != this.Y.c) {
                                    long j15 = d84Var.c;
                                    z12 = d84Var.h;
                                    if (z12) {
                                        j7 = this.Y.d;
                                        j8 = j14;
                                    } else {
                                        j8 = j14;
                                        j7 = j8;
                                    }
                                    this.Y = x(s17Var6, j8, j15, j7, z12, d84Var.i);
                                }
                                P();
                                R(cvbVar, this.Y.a);
                                this.Y = this.Y.j(cvbVar);
                                if (!cvbVar.p()) {
                                    this.m0 = null;
                                }
                                t(false);
                                this.h.h(2);
                            } catch (Throwable th) {
                                th = th;
                                j14 = j14;
                                cvbVar5 = cvbVar9;
                                yh8 yh8Var5 = this.Y;
                                cvb cvbVar10 = yh8Var5.a;
                                s17 s17Var7 = yh8Var5.b;
                                s17 s17Var8 = s17Var2;
                                C0(cvbVar5, s17Var8, cvbVar10, s17Var7, !d84Var.f ? j14 : -9223372036854775807L, false);
                                if (!d84Var.g) {
                                }
                                long j16 = d84Var.c;
                                boolean z19 = d84Var.h;
                                this.Y = x(s17Var8, j14, j16, !z19 ? j14 : this.Y.d, z19, d84Var.i);
                                P();
                                R(cvbVar5, this.Y.a);
                                this.Y = this.Y.j(cvbVar5);
                                if (!cvbVar5.p()) {
                                }
                                t(false);
                                this.h.h(2);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            s17Var2 = s17Var5;
                        }
                    }
                } else {
                    try {
                        long[] jArr = new long[this.a.length];
                        int i18 = 0;
                        while (true) {
                            jd9VarArr = this.a;
                            if (i18 >= jd9VarArr.length) {
                                break;
                            }
                            jArr[i18] = m(this.H.j[i18], i18);
                            i18++;
                        }
                        long[] jArr2 = new long[jd9VarArr.length];
                        int i19 = 0;
                        while (true) {
                            int length2 = this.a.length;
                            yv6Var3 = this.H;
                            if (i19 >= length2) {
                                break;
                            }
                            jArr2[i19] = m(yv6Var3.k[i19], i19);
                            i19++;
                        }
                        int x = yv6Var3.x(cvbVar3, this.n0, jArr, jArr2);
                        if ((x & 1) != 0) {
                            V(false);
                        } else if ((x & 2) != 0) {
                            f();
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        cvbVar8 = cvbVar3;
                        cvbVar5 = cvbVar8;
                        s17Var2 = s17Var5;
                        yh8 yh8Var52 = this.Y;
                        cvb cvbVar102 = yh8Var52.a;
                        s17 s17Var72 = yh8Var52.b;
                        s17 s17Var82 = s17Var2;
                        C0(cvbVar5, s17Var82, cvbVar102, s17Var72, !d84Var.f ? j14 : -9223372036854775807L, false);
                        if (!d84Var.g || d84Var.c != this.Y.c) {
                            long j162 = d84Var.c;
                            boolean z192 = d84Var.h;
                            this.Y = x(s17Var82, j14, j162, !z192 ? j14 : this.Y.d, z192, d84Var.i);
                        }
                        P();
                        R(cvbVar5, this.Y.a);
                        this.Y = this.Y.j(cvbVar5);
                        if (!cvbVar5.p()) {
                            this.m0 = null;
                        }
                        t(false);
                        this.h.h(2);
                        throw th;
                    }
                }
                s17Var2 = s17Var5;
                yh8 yh8Var42 = this.Y;
                s17 s17Var62 = s17Var2;
                C0(cvbVar, s17Var62, yh8Var42.a, yh8Var42.b, !d84Var.f ? j14 : -9223372036854775807L, false);
                if (!d84Var.g) {
                }
                long j152 = d84Var.c;
                z12 = d84Var.h;
                if (z12) {
                }
                this.Y = x(s17Var62, j8, j152, j7, z12, d84Var.i);
                P();
                R(cvbVar, this.Y.a);
                this.Y = this.Y.j(cvbVar);
                if (!cvbVar.p()) {
                }
                t(false);
                this.h.h(2);
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Throwable th5) {
            th = th5;
            cvbVar5 = cvbVar3;
        }
    }

    public final void u0() {
        wv6 wv6Var = this.H.i;
        if (wv6Var == null) {
            return;
        }
        e5c e5cVar = wv6Var.o;
        int i = 0;
        while (true) {
            jd9[] jd9VarArr = this.a;
            if (i >= jd9VarArr.length) {
                return;
            }
            if (e5cVar.q(i)) {
                jd9VarArr[i].p();
            }
            i++;
        }
    }

    public final void v(vv6 vv6Var) {
        wv6 wv6Var;
        f84 f84Var;
        yv6 yv6Var = this.H;
        wv6 wv6Var2 = yv6Var.l;
        nd3 nd3Var = this.y;
        if (wv6Var2 == null || wv6Var2.a != vv6Var) {
            int i = 0;
            while (true) {
                if (i >= yv6Var.q.size()) {
                    wv6Var = null;
                    break;
                }
                wv6Var = (wv6) yv6Var.q.get(i);
                if (wv6Var.a == vv6Var) {
                    break;
                } else {
                    i++;
                }
            }
            if (wv6Var != null) {
                kze.p(!wv6Var.e);
                float f = nd3Var.f().a;
                yh8 yh8Var = this.Y;
                wv6Var.f(f, yh8Var.a, yh8Var.l);
                wv6 wv6Var3 = yv6Var.m;
                if (wv6Var3 == null || wv6Var3.a != vv6Var) {
                    return;
                }
                D();
                return;
            }
            return;
        }
        wv6Var2.getClass();
        if (!wv6Var2.e) {
            float f2 = nd3Var.f().a;
            yh8 yh8Var2 = this.Y;
            wv6Var2.f(f2, yh8Var2.a, yh8Var2.l);
        }
        y0(wv6Var2.g.a, wv6Var2.o);
        if (wv6Var2 == yv6Var.i) {
            Q(wv6Var2.g.b, true);
            kze.p(!z());
            j(yv6Var.d().e(), new boolean[this.a.length]);
            a0(wv6Var2);
            yh8 yh8Var3 = this.Y;
            s17 s17Var = yh8Var3.b;
            long j = wv6Var2.g.b;
            f84Var = this;
            f84Var.Y = x(s17Var, j, yh8Var3.c, j, false, 5);
        } else {
            f84Var = this;
        }
        f84Var.C();
    }

    public final void v0(boolean z, boolean z2) {
        O(z || !this.i0, false, true, false);
        this.Z.a(z2 ? 1 : 0);
        md3 md3Var = this.f;
        ConcurrentHashMap concurrentHashMap = md3Var.o;
        ti8 ti8Var = this.L;
        ld3 ld3Var = (ld3) concurrentHashMap.get(ti8Var);
        if (ld3Var != null) {
            int i = ld3Var.a - 1;
            ld3Var.a = i;
            if (i == 0) {
                concurrentHashMap.remove(ti8Var);
                md3Var.d();
            }
        }
        this.Q.c(1, this.Y.l);
        o0(1);
    }

    public final void w(zh8 zh8Var, float f, boolean z, boolean z2) {
        int i;
        if (z) {
            if (z2) {
                this.Z.a(1);
            }
            this.Y = this.Y.g(zh8Var);
        }
        float f2 = zh8Var.a;
        wv6 wv6Var = this.H.i;
        while (true) {
            i = 0;
            if (wv6Var == null) {
                break;
            }
            h84[] h84VarArr = (h84[]) wv6Var.o.d;
            int length = h84VarArr.length;
            while (i < length) {
                h84 h84Var = h84VarArr[i];
                if (h84Var != null) {
                    h84Var.q(f2);
                }
                i++;
            }
            wv6Var = wv6Var.m;
        }
        jd9[] jd9VarArr = this.a;
        int length2 = jd9VarArr.length;
        while (i < length2) {
            jd9 jd9Var = jd9VarArr[i];
            float f3 = zh8Var.a;
            jd9Var.a.E(f, f3);
            vh0 vh0Var = jd9Var.c;
            if (vh0Var != null) {
                vh0Var.E(f, f3);
            }
            i++;
        }
    }

    public final void w0() {
        nd3 nd3Var = this.y;
        nd3Var.b = false;
        fg2 fg2Var = (fg2) nd3Var.c;
        if (fg2Var.c) {
            fg2Var.a(fg2Var.g());
            fg2Var.c = false;
        }
        for (jd9 jd9Var : this.a) {
            vh0 vh0Var = jd9Var.c;
            vh0 vh0Var2 = jd9Var.a;
            if (jd9.k(vh0Var2)) {
                jd9.b(vh0Var2);
            }
            if (vh0Var != null && vh0Var.n != 0) {
                jd9.b(vh0Var);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final yh8 x(s17 s17Var, long j, long j2, long j3, boolean z, int i) {
        bc9 bc9Var;
        wv6 wv6Var;
        boolean z2;
        this.q0 = (!this.q0 && j == this.Y.s && s17Var.equals(this.Y.b)) ? false : true;
        P();
        yh8 yh8Var = this.Y;
        v4c v4cVar = yh8Var.h;
        e5c e5cVar = yh8Var.i;
        List list = yh8Var.j;
        if (this.I.l) {
            wv6 wv6Var2 = this.H.i;
            if (wv6Var2 == null) {
                v4cVar = v4c.d;
                e5cVar = this.e;
            } else {
                v4cVar = wv6Var2.n;
                e5cVar = wv6Var2.o;
            }
            h84[] h84VarArr = (h84[]) e5cVar.d;
            hq5 hq5Var = new hq5(4);
            boolean z3 = false;
            for (h84 h84Var : h84VarArr) {
                if (h84Var != null) {
                    yh7 yh7Var = h84Var.i(0).m;
                    if (yh7Var == null) {
                        hq5Var.c(new yh7(new wh7[0]));
                    } else {
                        hq5Var.c(yh7Var);
                        z3 = true;
                    }
                }
            }
            if (z3) {
                bc9Var = hq5Var.f();
            } else {
                iq5 iq5Var = kq5.b;
                bc9Var = bc9.e;
            }
            list = bc9Var;
            if (wv6Var2 != null) {
                xv6 xv6Var = wv6Var2.g;
                if (xv6Var.d != j2) {
                    wv6Var2.g = xv6Var.a(j2);
                }
            }
            jd9[] jd9VarArr = this.a;
            if (!z() && (wv6Var = this.H.i) != null) {
                e5c e5cVar2 = wv6Var.o;
                int i2 = 0;
                boolean z4 = false;
                while (true) {
                    if (i2 >= jd9VarArr.length) {
                        z2 = true;
                        break;
                    }
                    if (e5cVar2.q(i2)) {
                        if (jd9VarArr[i2].a.b != 1) {
                            z2 = false;
                            break;
                        }
                        if (((id9[]) e5cVar2.c)[i2].a != 0) {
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
        } else if (!s17Var.equals(yh8Var.b)) {
            v4cVar = v4c.d;
            e5cVar = this.e;
            iq5 iq5Var2 = kq5.b;
            list = bc9.e;
        }
        e5c e5cVar3 = e5cVar;
        List list2 = list;
        v4c v4cVar2 = v4cVar;
        if (z) {
            c84 c84Var = this.Z;
            if (!c84Var.d || c84Var.e == 5) {
                c84Var.a = true;
                c84Var.d = true;
                c84Var.e = i;
            } else {
                kze.f(i == 5);
            }
        }
        yh8 yh8Var2 = this.Y;
        return yh8Var2.d(s17Var, j, j2, j3, n(yh8Var2.q), v4cVar2, e5cVar3, list2);
    }

    public final void x0() {
        wv6 wv6Var = this.H.l;
        boolean z = this.f0 || (wv6Var != null && wv6Var.a.e());
        yh8 yh8Var = this.Y;
        if (z != yh8Var.g) {
            this.Y = yh8Var.b(z);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c0 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y0(s17 s17Var, e5c e5cVar) {
        boolean z;
        int length;
        int i;
        wv6 wv6Var = this.H.l;
        wv6Var.getClass();
        n(wv6Var.d());
        if (t0(this.Y.a, wv6Var.g.a)) {
            long j = this.J.h;
        }
        cvb cvbVar = this.Y.a;
        float f = this.y.f().a;
        boolean z2 = this.Y.l;
        h84[] h84VarArr = (h84[]) e5cVar.d;
        md3 md3Var = this.f;
        md3Var.getClass();
        oq5 oq5Var = md3Var.n;
        ti8 ti8Var = this.L;
        Integer num = (Integer) oq5Var.get(ti8Var.a);
        int intValue = (num == null || num.intValue() == -1) ? -1 : num.intValue();
        ld3 ld3Var = (ld3) md3Var.o.get(ti8Var);
        ld3Var.getClass();
        if (intValue == -1) {
            yu6 yu6Var = cvbVar.m(cvbVar.g(s17Var.a, md3Var.b).c, md3Var.a, 0L).b.b;
            if (yu6Var != null) {
                String scheme = yu6Var.a.getScheme();
                if (TextUtils.isEmpty(scheme) || md3.q.contains(scheme)) {
                    z = true;
                    length = h84VarArr.length;
                    i = 0;
                    int i2 = 0;
                    while (true) {
                        int i3 = 13107200;
                        if (i >= length) {
                            h84 h84Var = h84VarArr[i];
                            if (h84Var != null) {
                                switch (h84Var.c().c) {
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
                                        vr8.c();
                                        break;
                                }
                                return;
                            }
                            i++;
                        } else {
                            intValue = ifc.i(i2, 13107200, 210239488);
                        }
                    }
                }
            }
            z = false;
            length = h84VarArr.length;
            i = 0;
            int i22 = 0;
            while (true) {
                int i32 = 13107200;
                if (i >= length) {
                }
                i++;
            }
        }
        ld3Var.c = intValue;
        md3Var.d();
    }

    public final boolean z() {
        for (int i = 0; i < this.a.length; i++) {
            yv6 yv6Var = this.H;
            if (yv6Var.i != yv6Var.j[i]) {
                return true;
            }
        }
        return false;
    }

    public final void z0(List list, int i, int i2) {
        this.Z.a(1);
        f27 f27Var = this.I;
        f27Var.getClass();
        ArrayList arrayList = f27Var.c;
        kze.f(i >= 0 && i <= i2 && i2 <= arrayList.size());
        kze.f(list.size() == i2 - i);
        for (int i3 = i; i3 < i2; i3++) {
            ((e27) arrayList.get(i3)).a.t((dv6) list.get(i3 - i));
        }
        u(f27Var.b(), false);
    }
}
