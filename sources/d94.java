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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class d94 implements Handler.Callback, tx6, ukc {
    public static final long x0 = hic.i0(10000);
    public final ArrayList E;
    public final rmb F;
    public final k84 G;
    public final xx6 H;
    public final f47 I;
    public final be3 J;
    public final short K;
    public final ol8 L;
    public final boolean M;
    public final dc3 N;
    public final tmb O;
    public final boolean P;
    public final a10 Q;
    public boolean R;
    public l4a S;
    public p0a T;
    public boolean U;
    public boolean V;
    public c94 W;
    public int X;
    public tk8 Y;
    public a94 Z;
    public final bg9[] a;
    public boolean a0;
    public final sh0[] b;
    public boolean b0;
    public final boolean[] c;
    public boolean c0;
    public final lf3 d;
    public boolean d0;
    public final b8c e;
    public long e0;
    public final de3 f;
    public boolean f0;
    public int g0;
    public final tmb h;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public int l0;
    public c94 m0;
    public final qrf n;
    public long n0;
    public long o0;
    public int p0;
    public boolean q0;
    public final Looper r;
    public f84 r0;
    public final wxb s;
    public long s0;
    public h84 t0;
    public long u0;
    public boolean v0;
    public final uxb w;
    public float w0;
    public final long x;
    public final ee3 y;

    /* JADX WARN: Type inference failed for: r9v5, types: [int, short] */
    public d94(Context context, sh0[] sh0VarArr, sh0[] sh0VarArr2, lf3 lf3Var, b8c b8cVar, de3 de3Var, kc3 kc3Var, int i, boolean z, dc3 dc3Var, l4a l4aVar, be3 be3Var, long j, boolean z2, Looper looper, rmb rmbVar, k84 k84Var, ol8 ol8Var, final ukc ukcVar, boolean z3) {
        h84 h84Var = h84.a;
        this.u0 = -9223372036854775807L;
        this.G = k84Var;
        this.d = lf3Var;
        this.e = b8cVar;
        this.f = de3Var;
        this.g0 = i;
        this.h0 = z;
        this.S = l4aVar;
        this.J = be3Var;
        this.K = (int) j;
        this.b0 = false;
        this.M = z2;
        this.F = rmbVar;
        this.L = ol8Var;
        this.t0 = h84Var;
        this.N = dc3Var;
        this.w0 = 1.0f;
        this.T = p0a.b;
        this.R = z3;
        this.s0 = -9223372036854775807L;
        this.e0 = -9223372036854775807L;
        this.x = de3Var.m;
        txb txbVar = xxb.a;
        tk8 k = tk8.k(b8cVar);
        this.Y = k;
        this.Z = new a94(k);
        this.b = new sh0[sh0VarArr.length];
        this.c = new boolean[sh0VarArr.length];
        lf3Var.getClass();
        this.a = new bg9[sh0VarArr.length];
        boolean z4 = false;
        for (int i2 = 0; i2 < sh0VarArr.length; i2++) {
            sh0 sh0Var = sh0VarArr[i2];
            sh0Var.e = i2;
            sh0Var.f = ol8Var;
            sh0Var.h = rmbVar;
            this.b[i2] = sh0Var;
            sh0 sh0Var2 = this.b[i2];
            synchronized (sh0Var2.a) {
                sh0Var2.J = lf3Var;
            }
            sh0 sh0Var3 = sh0VarArr2[i2];
            if (sh0Var3 != null) {
                sh0Var3.e = i2;
                sh0Var3.f = ol8Var;
                sh0Var3.h = rmbVar;
                z4 = true;
            }
            this.a[i2] = new bg9(sh0VarArr[i2], sh0Var3, i2);
        }
        this.P = z4;
        this.y = new ee3(this, rmbVar);
        this.E = new ArrayList();
        this.s = new wxb();
        this.w = new uxb();
        w2f.p(lf3Var.a == null);
        lf3Var.a = this;
        lf3Var.b = kc3Var;
        lf3Var.g = lf3Var.f;
        this.q0 = true;
        tmb a = rmbVar.a(looper, null);
        this.O = a;
        this.H = new xx6(dc3Var, a, new iw3(this, (byte) 15), sh0VarArr.length);
        this.I = new f47(this, dc3Var, a, ol8Var, kc3Var);
        qrf qrfVar = new qrf((byte) 2);
        this.n = qrfVar;
        Looper p = qrfVar.p();
        this.r = p;
        tmb a2 = rmbVar.a(p, this);
        this.h = a2;
        this.Q = new a10(context, p, this);
        a2.c(35, new ukc() { // from class: v84
            @Override // ukc
            public final void b(long j2, long j3, dr4 dr4Var, MediaFormat mediaFormat) {
                ukcVar.b(j2, j3, dr4Var, mediaFormat);
                d94.this.b(j2, j3, dr4Var, mediaFormat);
            }
        }).b();
        a2.c(39, new w84(this)).b();
    }

    public static Pair S(xxb xxbVar, c94 c94Var, boolean z, int i, boolean z2, wxb wxbVar, uxb uxbVar) {
        int T;
        xxb xxbVar2 = c94Var.a;
        if (xxbVar.p()) {
            return null;
        }
        xxb xxbVar3 = xxbVar2.p() ? xxbVar : xxbVar2;
        try {
            Pair i2 = xxbVar3.i(wxbVar, uxbVar, c94Var.b, c94Var.c);
            if (!xxbVar.equals(xxbVar3)) {
                if (xxbVar.b(i2.first) == -1) {
                    if (!z || (T = T(wxbVar, uxbVar, i, z2, i2.first, xxbVar3, xxbVar)) == -1) {
                        return null;
                    }
                    return xxbVar.i(wxbVar, uxbVar, T, -9223372036854775807L);
                }
                if (xxbVar3.g(i2.first, uxbVar).f && xxbVar3.m(uxbVar.c, wxbVar, 0L).m == xxbVar3.b(i2.first)) {
                    return xxbVar.i(wxbVar, uxbVar, xxbVar.g(i2.first, uxbVar).c, c94Var.c);
                }
            }
            return i2;
        } catch (IndexOutOfBoundsException unused) {
            return null;
        }
    }

    public static int T(wxb wxbVar, uxb uxbVar, int i, boolean z, Object obj, xxb xxbVar, xxb xxbVar2) {
        wxb wxbVar2 = wxbVar;
        xxb xxbVar3 = xxbVar;
        Object obj2 = xxbVar3.m(xxbVar3.g(obj, uxbVar).c, wxbVar, 0L).a;
        for (int i2 = 0; i2 < xxbVar2.o(); i2++) {
            if (xxbVar2.m(i2, wxbVar, 0L).a.equals(obj2)) {
                return i2;
            }
        }
        int b = xxbVar3.b(obj);
        int h = xxbVar3.h();
        int i3 = -1;
        int i4 = 0;
        while (i4 < h && i3 == -1) {
            xxb xxbVar4 = xxbVar3;
            int d = xxbVar4.d(b, uxbVar, wxbVar2, i, z);
            if (d == -1) {
                break;
            }
            i3 = xxbVar2.b(xxbVar4.l(d));
            i4++;
            xxbVar3 = xxbVar4;
            b = d;
            wxbVar2 = wxbVar;
        }
        if (i3 == -1) {
            return -1;
        }
        return xxbVar2.f(i3, uxbVar, false).c;
    }

    public static boolean y(vx6 vx6Var) {
        if (vx6Var != null) {
            try {
                ip6 ip6Var = vx6Var.a;
                if (vx6Var.e) {
                    for (ky9 ky9Var : vx6Var.c) {
                        if (ky9Var != null) {
                            ky9Var.g();
                        }
                    }
                } else {
                    ip6Var.j();
                }
                if ((!vx6Var.e ? 0L : ip6Var.e()) != Long.MIN_VALUE) {
                    return true;
                }
            } catch (IOException unused) {
            }
        }
        return false;
    }

    public final boolean A(int i, s37 s37Var) {
        xx6 xx6Var = this.H;
        vx6 vx6Var = xx6Var.k[i];
        if (vx6Var == null || !vx6Var.g.a.equals(s37Var)) {
            return false;
        }
        return this.a[i].h(xx6Var.k[i]);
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
        tk8 tk8Var = this.Y;
        if (tk8Var.l == z2 && tk8Var.n == i2 && tk8Var.m == i3) {
            return;
        }
        this.Y = tk8Var.e(i3, i2, z2);
        D0(false, false);
        xx6 xx6Var = this.H;
        for (vx6 vx6Var = xx6Var.i; vx6Var != null; vx6Var = vx6Var.m) {
            for (f94 f94Var : (f94[]) vx6Var.o.d) {
                if (f94Var != null) {
                    f94Var.h(z2);
                }
            }
        }
        if (!s0()) {
            w0();
            B0();
            tk8 tk8Var2 = this.Y;
            if (tk8Var2.p) {
                this.Y = tk8Var2.i(false);
            }
            xx6Var.r(this.n0);
            return;
        }
        int i4 = this.Y.e;
        tmb tmbVar = this.h;
        if (i4 != 3) {
            if (i4 == 2) {
                tmbVar.h(2);
            }
        } else {
            ee3 ee3Var = this.y;
            ee3Var.b = true;
            ((pg2) ee3Var.c).b();
            u0();
            tmbVar.h(2);
        }
    }

    public final boolean B() {
        vx6 vx6Var = this.H.i;
        long j = vx6Var.g.e;
        if (vx6Var.e) {
            return j == -9223372036854775807L || this.Y.s < j || !s0();
        }
        return false;
    }

    public final void B0() {
        long j;
        float f;
        long j2;
        vx6 vx6Var = this.H.i;
        if (vx6Var != null) {
            long n = vx6Var.e ? vx6Var.a.n() : -9223372036854775807L;
            if (n != -9223372036854775807L) {
                if (!vx6Var.g()) {
                    this.H.s(vx6Var);
                    f();
                    s(false);
                    C();
                }
                Q(n, true);
                if (n != this.Y.s) {
                    tk8 tk8Var = this.Y;
                    this.Y = x(tk8Var.b, n, tk8Var.c, n, true, 5);
                }
            } else {
                ee3 ee3Var = this.y;
                boolean z = z();
                pg2 pg2Var = (pg2) ee3Var.c;
                sh0 sh0Var = (sh0) ee3Var.e;
                if (sh0Var == null || sh0Var.n() || ((z && ((sh0) ee3Var.e).n != 2) || (!((sh0) ee3Var.e).o() && (z || ((sh0) ee3Var.e).m())))) {
                    ee3Var.a = true;
                    if (ee3Var.b) {
                        pg2Var.b();
                    }
                } else {
                    gq6 gq6Var = (gq6) ee3Var.f;
                    gq6Var.getClass();
                    long j3 = gq6Var.j();
                    if (ee3Var.a) {
                        if (j3 >= pg2Var.j()) {
                            ee3Var.a = false;
                            if (ee3Var.b) {
                                pg2Var.b();
                            }
                        } else if (pg2Var.c) {
                            pg2Var.a(pg2Var.j());
                            pg2Var.c = false;
                        }
                    }
                    pg2Var.a(j3);
                    uk8 i = gq6Var.i();
                    if (!i.equals((uk8) pg2Var.e)) {
                        pg2Var.c(i);
                        ((d94) ee3Var.d).h.c(16, i).b();
                    }
                }
                long j4 = ee3Var.j();
                this.n0 = j4;
                long j5 = j4 - vx6Var.p;
                long j6 = this.Y.s;
                if (!this.E.isEmpty() && !this.Y.b.c()) {
                    if (this.q0) {
                        this.q0 = false;
                    }
                    tk8 tk8Var2 = this.Y;
                    tk8Var2.a.b(tk8Var2.b.a);
                    int min = Math.min(this.p0, this.E.size());
                    if (min > 0 && this.E.get(min - 1) != null) {
                        rkc.c();
                        return;
                    } else {
                        if (min < this.E.size() && this.E.get(min) != null) {
                            rkc.c();
                            return;
                        }
                        this.p0 = min;
                    }
                }
                if (this.y.k()) {
                    boolean z2 = !this.Z.d;
                    tk8 tk8Var3 = this.Y;
                    this.Y = x(tk8Var3.b, j5, tk8Var3.c, j5, z2, 6);
                } else {
                    tk8 tk8Var4 = this.Y;
                    tk8Var4.s = j5;
                    tk8Var4.t = SystemClock.elapsedRealtime();
                }
            }
            this.Y.q = this.H.l.d();
            tk8 tk8Var5 = this.Y;
            tk8Var5.r = n(tk8Var5.q);
            tk8 tk8Var6 = this.Y;
            if (tk8Var6.l && tk8Var6.e == 3 && t0(tk8Var6.a, tk8Var6.b)) {
                tk8 tk8Var7 = this.Y;
                float f2 = 1.0f;
                if (tk8Var7.o.a == 1.0f) {
                    be3 be3Var = this.J;
                    long k = k(tk8Var7.a, tk8Var7.b.a, tk8Var7.s);
                    long j7 = this.Y.r;
                    if (be3Var.c != -9223372036854775807L) {
                        long j8 = k - j7;
                        long j9 = be3Var.m;
                        if (j9 == -9223372036854775807L) {
                            be3Var.m = j8;
                            be3Var.n = 0L;
                        } else {
                            be3Var.m = Math.max(j8, (long) ((j8 * 9.999871E-4f) + (j9 * 0.999f)));
                            be3Var.n = (long) ((9.999871E-4f * Math.abs(j8 - r9)) + (be3Var.n * 0.999f));
                        }
                        if (be3Var.l != -9223372036854775807L) {
                            j = 1000;
                            if (SystemClock.elapsedRealtime() - be3Var.l < 1000) {
                                f2 = be3Var.k;
                            }
                        } else {
                            j = 1000;
                        }
                        be3Var.l = SystemClock.elapsedRealtime();
                        long j10 = (be3Var.n * 3) + be3Var.m;
                        if (be3Var.h > j10) {
                            float T = hic.T(j);
                            f = 1.0E-7f;
                            long[] jArr = {j10, be3Var.e, be3Var.h - (((long) ((be3Var.k - 1.0f) * T)) + ((long) ((be3Var.i - 1.0f) * T)))};
                            j2 = jArr[0];
                            for (int i2 = 1; i2 < 3; i2++) {
                                long j11 = jArr[i2];
                                if (j11 > j2) {
                                    j2 = j11;
                                }
                            }
                            be3Var.h = j2;
                        } else {
                            f = 1.0E-7f;
                            j2 = hic.j(k - ((long) (Math.max(0.0f, be3Var.k - 1.0f) / 1.0E-7f)), be3Var.h, j10);
                            be3Var.h = j2;
                            long j12 = be3Var.g;
                            if (j12 != -9223372036854775807L && j2 > j12) {
                                be3Var.h = j12;
                                j2 = j12;
                            }
                        }
                        long j13 = k - j2;
                        if (Math.abs(j13) < be3Var.a) {
                            be3Var.k = 1.0f;
                        } else {
                            f2 = hic.h((f * j13) + 1.0f, be3Var.j, be3Var.i);
                            be3Var.k = f2;
                        }
                    }
                    if (this.y.i().a != f2) {
                        uk8 uk8Var = new uk8(f2, this.Y.o.b);
                        this.h.g(16);
                        this.y.c(uk8Var);
                        w(this.Y.o, this.y.i().a, false, false);
                    }
                }
            }
        }
    }

    public final void C() {
        boolean c;
        if (y(this.H.l)) {
            vx6 vx6Var = this.H.l;
            long n = n(!vx6Var.e ? 0L : vx6Var.a.e());
            vx6 vx6Var2 = this.H.i;
            long j = t0(this.Y.a, vx6Var.g.a) ? this.J.h : -9223372036854775807L;
            ol8 ol8Var = this.L;
            xxb xxbVar = this.Y.a;
            s37 s37Var = vx6Var.g.a;
            float f = this.y.i().a;
            boolean z = this.Y.l;
            fe6 fe6Var = new fe6(ol8Var, xxbVar, s37Var, n, f, this.d0, j);
            c = this.f.c(fe6Var);
            vx6 vx6Var3 = this.H.i;
            if (!c && vx6Var3.e && n < 500000 && this.x > 0) {
                vx6Var3.a.l(this.Y.s);
                c = this.f.c(fe6Var);
            }
        } else {
            c = false;
        }
        this.f0 = c;
        if (c) {
            vx6 vx6Var4 = this.H.l;
            vx6Var4.getClass();
            we6 we6Var = new we6();
            we6Var.a = this.n0 - vx6Var4.p;
            float f2 = this.y.i().a;
            w2f.f(f2 > 0.0f || f2 == -3.4028235E38f);
            we6Var.b = f2;
            long j2 = this.e0;
            w2f.f(j2 >= 0 || j2 == -9223372036854775807L);
            we6Var.c = j2;
            xe6 xe6Var = new xe6(we6Var);
            w2f.p(vx6Var4.m == null);
            vx6Var4.a.r(xe6Var);
        }
        x0();
    }

    public final void C0(xxb xxbVar, s37 s37Var, xxb xxbVar2, s37 s37Var2, long j, boolean z) {
        boolean t0 = t0(xxbVar, s37Var);
        Object obj = s37Var.a;
        if (!t0) {
            uk8 uk8Var = s37Var.c() ? uk8.d : this.Y.o;
            ee3 ee3Var = this.y;
            if (ee3Var.i().equals(uk8Var)) {
                return;
            }
            this.h.g(16);
            ee3Var.c(uk8Var);
            w(this.Y.o, uk8Var.a, false, false);
            return;
        }
        uxb uxbVar = this.w;
        int i = xxbVar.g(obj, uxbVar).c;
        wxb wxbVar = this.s;
        xxbVar.n(i, wxbVar);
        ww6 ww6Var = wxbVar.i;
        String str = hic.a;
        be3 be3Var = this.J;
        be3Var.getClass();
        be3Var.c = hic.T(ww6Var.a);
        be3Var.f = hic.T(ww6Var.b);
        be3Var.g = hic.T(ww6Var.c);
        float f = ww6Var.d;
        if (f == -3.4028235E38f) {
            f = 0.97f;
        }
        be3Var.j = f;
        float f2 = ww6Var.e;
        if (f2 == -3.4028235E38f) {
            f2 = 1.03f;
        }
        be3Var.i = f2;
        if (f == 1.0f && f2 == 1.0f) {
            be3Var.c = -9223372036854775807L;
        }
        be3Var.a();
        if (j != -9223372036854775807L) {
            be3Var.d = k(xxbVar, obj, j);
            be3Var.a();
            return;
        }
        if (!Objects.equals(!xxbVar2.p() ? xxbVar2.m(xxbVar2.g(s37Var2.a, uxbVar).c, wxbVar, 0L).a : null, wxbVar.a) || z) {
            be3Var.d = -9223372036854775807L;
            be3Var.a();
        }
    }

    public final void D() {
        xx6 xx6Var = this.H;
        xx6Var.p();
        vx6 vx6Var = xx6Var.m;
        if (vx6Var != null) {
            ip6 ip6Var = vx6Var.a;
            if ((!vx6Var.d || vx6Var.e) && !ip6Var.f()) {
                xxb xxbVar = this.Y.a;
                if (vx6Var.e) {
                    ip6Var.s();
                }
                Iterator it = this.f.o.values().iterator();
                while (it.hasNext()) {
                    if (((ce3) it.next()).b) {
                        return;
                    }
                }
                if (!vx6Var.d) {
                    long j = vx6Var.g.b;
                    vx6Var.d = true;
                    ip6Var.o(this, j);
                    return;
                }
                we6 we6Var = new we6();
                we6Var.a = this.n0 - vx6Var.p;
                float f = this.y.i().a;
                w2f.f(f > 0.0f || f == -3.4028235E38f);
                we6Var.b = f;
                long j2 = this.e0;
                w2f.f(j2 >= 0 || j2 == -9223372036854775807L);
                we6Var.c = j2;
                xe6 xe6Var = new xe6(we6Var);
                w2f.p(vx6Var.m == null);
                ip6Var.r(xe6Var);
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
        a94 a94Var = this.Z;
        tk8 tk8Var = this.Y;
        boolean z = a94Var.a | (a94Var.b != tk8Var);
        a94Var.a = z;
        a94Var.b = tk8Var;
        if (z) {
            if (!tk8Var.a.p()) {
                tk8 tk8Var2 = this.Y;
                boolean z2 = tk8Var2.a.b(tk8Var2.b.a) != -1;
                Locale locale = Locale.US;
                tk8 tk8Var3 = this.Y;
                w2f.o(String.format(locale, "periodUid %s not found in timeline %s with size %d triggered by msg %d", tk8Var3.b.a, tk8Var3.a.getClass().getName(), Integer.valueOf(this.Y.a.o()), Integer.valueOf(i)), z2);
            }
            a94 a94Var2 = this.Z;
            t84 t84Var = this.G.b;
            t84Var.j.e(new c24(t84Var, a94Var2, (byte) 8));
            this.Z = new a94(this.Y);
        }
    }

    public final void F(int i) {
        bg9 bg9Var = this.a[i];
        try {
            vx6 vx6Var = this.H.i;
            vx6Var.getClass();
            sh0 d = bg9Var.d(vx6Var);
            d.getClass();
            ky9 ky9Var = d.r;
            ky9Var.getClass();
            ky9Var.g();
        } catch (IOException | RuntimeException e) {
            byte b = bg9Var.a.b;
            if (b != 3 && b != 5) {
                throw e;
            }
            b8c b8cVar = this.H.i.o;
            bmd.d("ExoPlayerImplInternal", "Disabling track due to error: ".concat(dr4.c(((f94[]) b8cVar.d)[i].n())), e);
            b8c b8cVar2 = new b8c((ag9[]) ((ag9[]) b8cVar.c).clone(), (f94[]) ((f94[]) b8cVar.d).clone(), (d8c) b8cVar.e, (jx4) b8cVar.f);
            ((ag9[]) b8cVar2.c)[i] = null;
            ((f94[]) b8cVar2.d)[i] = null;
            g(i);
            vx6 vx6Var2 = this.H.i;
            vx6Var2.a(b8cVar2, this.Y.s, false, new boolean[vx6Var2.j.length]);
        }
    }

    public final void G(int i, boolean z) {
        boolean[] zArr = this.c;
        if (zArr[i] != z) {
            zArr[i] = z;
            this.O.e(new u84((Object) this, i, z, (byte) 0));
        }
    }

    public final void H() {
        u(this.I.b(), true);
    }

    public final void I(z84 z84Var) {
        xxb b;
        this.Z.a(1);
        int i = z84Var.a;
        int i2 = z84Var.b;
        int i3 = z84Var.c;
        gqa gqaVar = z84Var.d;
        f47 f47Var = this.I;
        ArrayList arrayList = f47Var.c;
        w2f.f(i >= 0 && i <= i2 && i2 <= arrayList.size() && i3 >= 0);
        f47Var.k = gqaVar;
        if (i == i2 || i == i3) {
            b = f47Var.b();
        } else {
            int min = Math.min(i, i3);
            int max = Math.max(((i2 - i) + i3) - 1, i2 - 1);
            int i4 = ((e47) arrayList.get(min)).d;
            hic.S(i, i2, i3, arrayList);
            while (min <= max) {
                e47 e47Var = (e47) arrayList.get(min);
                e47Var.d = i4;
                i4 += e47Var.a.o.e.o();
                min++;
            }
            b = f47Var.b();
        }
        u(b, false);
    }

    public final void J() {
        this.Z.a(1);
        O(false, false, false, true);
        de3 de3Var = this.f;
        ConcurrentHashMap concurrentHashMap = de3Var.o;
        long id = Thread.currentThread().getId();
        long j = de3Var.p;
        w2f.o("Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper).", j == -1 || j == id);
        de3Var.p = id;
        ol8 ol8Var = this.L;
        ce3 ce3Var = (ce3) concurrentHashMap.get(ol8Var);
        if (ce3Var == null) {
            ce3 ce3Var2 = new ce3();
            ce3Var2.a = 1;
            concurrentHashMap.put(ol8Var, ce3Var2);
        } else {
            ce3Var.a++;
        }
        ce3 ce3Var3 = (ce3) concurrentHashMap.get(ol8Var);
        ce3Var3.getClass();
        Integer num = (Integer) de3Var.n.get(ol8Var.a);
        int intValue = (num == null || num.intValue() == -1) ? -1 : num.intValue();
        if (intValue == -1) {
            intValue = 13107200;
        }
        ce3Var3.c = intValue;
        ce3Var3.b = false;
        o0(this.Y.a.p() ? 4 : 2);
        tk8 tk8Var = this.Y;
        boolean z = tk8Var.l;
        A0(this.Q.c(tk8Var.e, z), tk8Var.n, tk8Var.m, z);
        f47 f47Var = this.I;
        ArrayList arrayList = f47Var.c;
        w2f.p(!f47Var.l);
        for (int i = 0; i < arrayList.size(); i++) {
            e47 e47Var = (e47) arrayList.get(i);
            f47Var.e(e47Var);
            f47Var.h.add(e47Var);
        }
        f47Var.l = true;
        this.h.h(2);
    }

    public final void K(jt2 jt2Var) {
        fua fuaVar;
        try {
            O(true, false, true, false);
            L();
            de3 de3Var = this.f;
            ol8 ol8Var = this.L;
            ConcurrentHashMap concurrentHashMap = de3Var.o;
            ce3 ce3Var = (ce3) concurrentHashMap.get(ol8Var);
            if (ce3Var != null) {
                int i = ce3Var.a - 1;
                ce3Var.a = i;
                if (i == 0) {
                    concurrentHashMap.remove(ol8Var);
                    de3Var.d();
                }
            }
            if (de3Var.o.isEmpty()) {
                de3Var.p = -1L;
            }
            a10 a10Var = this.Q;
            a10Var.c = null;
            a10Var.a();
            a10Var.b(0);
            lf3 lf3Var = this.d;
            if (lf3Var.h != null) {
                w2f.o("DefaultTrackSelector is accessed on the wrong thread.", Thread.currentThread().equals(lf3Var.h));
            }
            if (Build.VERSION.SDK_INT >= 32 && (fuaVar = lf3Var.i) != null) {
                fuaVar.e();
                lf3Var.i = null;
            }
            lf3Var.a = null;
            lf3Var.b = null;
            o0(1);
        } finally {
            this.h.f();
            this.n.r();
            jt2Var.e();
        }
    }

    public final void L() {
        for (int i = 0; i < this.a.length; i++) {
            sh0 sh0Var = this.b[i];
            synchronized (sh0Var.a) {
                sh0Var.J = null;
            }
            bg9 bg9Var = this.a[i];
            sh0 sh0Var2 = bg9Var.a;
            w2f.p(sh0Var2.n == 0);
            sh0Var2.t();
            bg9Var.e = false;
            sh0 sh0Var3 = bg9Var.c;
            if (sh0Var3 != null) {
                w2f.p(sh0Var3.n == 0);
                sh0Var3.t();
                bg9Var.f = false;
            }
        }
    }

    public final void M(int i, int i2, gqa gqaVar) {
        this.Z.a(1);
        f47 f47Var = this.I;
        f47Var.getClass();
        w2f.f(i >= 0 && i <= i2 && i2 <= f47Var.c.size());
        f47Var.k = gqaVar;
        f47Var.f(i, i2);
        u(f47Var.b(), false);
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
        float f = this.y.i().a;
        xx6 xx6Var = this.H;
        vx6 vx6Var = xx6Var.i;
        vx6 f2 = xx6Var.f();
        b8c b8cVar = null;
        vx6 vx6Var2 = vx6Var;
        boolean z2 = true;
        while (vx6Var2 != null && vx6Var2.e) {
            tk8 tk8Var = this.Y;
            b8c j = vx6Var2.j(f, tk8Var.a, tk8Var.l);
            b8c b8cVar2 = vx6Var2 == this.H.i ? j : b8cVar;
            b8c b8cVar3 = vx6Var2.o;
            f94[] f94VarArr = (f94[]) j.d;
            boolean z3 = false;
            if (((f94[]) b8cVar3.d).length == f94VarArr.length) {
                int i3 = 0;
                while (i3 < f94VarArr.length) {
                    if (j.p(b8cVar3, i3)) {
                        i3++;
                        b8cVar2 = b8cVar2;
                        j = j;
                    }
                }
                b8c b8cVar4 = b8cVar2;
                if (vx6Var2 == f2) {
                    z2 = false;
                }
                vx6Var2 = vx6Var2.m;
                b8cVar = b8cVar4;
            }
            xx6 xx6Var2 = this.H;
            if (z2) {
                vx6 vx6Var3 = xx6Var2.i;
                boolean z4 = (xx6Var2.s(vx6Var3) & 1) != 0;
                boolean[] zArr = new boolean[this.a.length];
                b8cVar2.getClass();
                long a = vx6Var3.a(b8cVar2, this.Y.s, z4, zArr);
                tk8 tk8Var2 = this.Y;
                if (tk8Var2.e == 4 || a == tk8Var2.s) {
                    z = false;
                } else {
                    z = false;
                    z3 = true;
                }
                tk8 tk8Var3 = this.Y;
                boolean z5 = z;
                i = 4;
                this.Y = x(tk8Var3.b, a, tk8Var3.c, tk8Var3.d, z3, 5);
                if (z3) {
                    Q(a, true);
                }
                f();
                boolean[] zArr2 = new boolean[this.a.length];
                int i4 = z5;
                while (true) {
                    bg9[] bg9VarArr = this.a;
                    if (i4 >= bg9VarArr.length) {
                        break;
                    }
                    int c = bg9VarArr[i4].c();
                    zArr2[i4] = this.a[i4].j();
                    bg9 bg9Var = this.a[i4];
                    ky9 ky9Var = vx6Var3.c[i4];
                    ee3 ee3Var = this.y;
                    long j2 = this.n0;
                    boolean z6 = zArr[i4];
                    sh0 sh0Var = bg9Var.a;
                    if (bg9.k(sh0Var)) {
                        if (ky9Var != sh0Var.r) {
                            bg9Var.a(sh0Var, ee3Var);
                        } else if (z6) {
                            sh0Var.D(j2, z5, true);
                        }
                    }
                    sh0 sh0Var2 = bg9Var.c;
                    if (sh0Var2 != null && bg9.k(sh0Var2)) {
                        if (ky9Var != sh0Var2.r) {
                            bg9Var.a(sh0Var2, ee3Var);
                        } else if (z6) {
                            sh0Var2.D(j2, z5, true);
                        }
                    }
                    if (c - this.a[i4].c() > 0) {
                        G(i4, z5);
                    }
                    this.l0 -= c - this.a[i4].c();
                    i4++;
                }
                j(this.n0, zArr2);
                a0(vx6Var3);
            } else {
                i = 4;
                xx6Var2.s(vx6Var2);
                if (vx6Var2.e) {
                    long max = Math.max(vx6Var2.g.b, this.n0 - vx6Var2.p);
                    if (this.P) {
                        int i5 = 0;
                        while (true) {
                            bg9[] bg9VarArr2 = this.a;
                            if (i5 < bg9VarArr2.length) {
                                if (this.H.k[i5] == vx6Var2 && bg9VarArr2[i5].h(vx6Var2)) {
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
                    vx6Var2.a(j, max, false, new boolean[vx6Var2.j.length]);
                    s(true);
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
            s(true);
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
        xxb xxbVar;
        xxb xxbVar2;
        s37 s37Var;
        s7c s7cVar;
        b8c b8cVar;
        List list;
        this.h.g(2);
        this.V = false;
        if (this.W != null) {
            this.Z.a(1);
            this.W = null;
        }
        this.r0 = null;
        D0(false, true);
        ee3 ee3Var = this.y;
        ee3Var.b = false;
        pg2 pg2Var = (pg2) ee3Var.c;
        if (pg2Var.c) {
            pg2Var.a(pg2Var.j());
            pg2Var.c = false;
        }
        this.n0 = 1000000000000L;
        for (int i = 0; i < this.a.length; i++) {
            try {
                g(i);
            } catch (f84 | RuntimeException e) {
                bmd.d("ExoPlayerImplInternal", "Disable failed.", e);
            }
        }
        this.u0 = -9223372036854775807L;
        if (z) {
            for (bg9 bg9Var : this.a) {
                try {
                    bg9Var.n();
                } catch (RuntimeException e2) {
                    bmd.d("ExoPlayerImplInternal", "Reset failed.", e2);
                }
            }
        }
        this.l0 = 0;
        tk8 tk8Var = this.Y;
        s37 s37Var2 = tk8Var.b;
        long j4 = tk8Var.s;
        if (!this.Y.b.c()) {
            tk8 tk8Var2 = this.Y;
            uxb uxbVar = this.w;
            s37 s37Var3 = tk8Var2.b;
            xxb xxbVar3 = tk8Var2.a;
            if (!xxbVar3.p() && !xxbVar3.g(s37Var3.a, uxbVar).f) {
                j = this.Y.s;
                if (z2) {
                    j2 = j4;
                    j3 = j;
                    z5 = false;
                } else {
                    this.m0 = null;
                    Pair l = l(this.Y.a);
                    s37Var2 = (s37) l.first;
                    long longValue = ((Long) l.second).longValue();
                    z5 = s37Var2.equals(this.Y.b) ? false : true;
                    j2 = longValue;
                    j3 = -9223372036854775807L;
                }
                this.H.b();
                this.f0 = false;
                xxbVar = this.Y.a;
                if (z3 || !(xxbVar instanceof xl8)) {
                    xxbVar2 = xxbVar;
                } else {
                    xl8 xl8Var = (xl8) xxbVar;
                    gqa gqaVar = this.I.k;
                    xxb[] xxbVarArr = xl8Var.k;
                    xxb[] xxbVarArr2 = new xxb[xxbVarArr.length];
                    for (int i2 = 0; i2 < xxbVarArr.length; i2++) {
                        xxbVarArr2[i2] = new wl8(xxbVarArr[i2]);
                    }
                    xxbVar2 = new xl8(xxbVarArr2, xl8Var.l, gqaVar);
                    if (s37Var2.b != -1) {
                        xxbVar2.g(s37Var2.a, this.w);
                        int i3 = this.w.c;
                        wxb wxbVar = this.s;
                        xxbVar2.m(i3, wxbVar, 0L);
                        if (wxbVar.a()) {
                            s37Var = new s37(s37Var2.d, s37Var2.a);
                            tk8 tk8Var3 = this.Y;
                            int i4 = tk8Var3.e;
                            f84 f84Var = z4 ? null : tk8Var3.f;
                            if (z5) {
                                s7cVar = s7c.d;
                                b8cVar = this.e;
                                hs5 hs5Var = js5.b;
                                list = te9.e;
                            } else {
                                s7cVar = tk8Var3.h;
                                b8cVar = tk8Var3.i;
                                list = tk8Var3.j;
                            }
                            this.Y = new tk8(xxbVar2, s37Var, j3, j2, i4, f84Var, false, s7cVar, b8cVar, list, s37Var, tk8Var3.l, tk8Var3.m, tk8Var3.n, tk8Var3.o, j2, 0L, j2, 0L, false);
                            if (z3) {
                                xx6 xx6Var = this.H;
                                if (!xx6Var.q.isEmpty()) {
                                    ArrayList arrayList = new ArrayList();
                                    for (int i5 = 0; i5 < xx6Var.q.size(); i5++) {
                                        ((vx6) xx6Var.q.get(i5)).i();
                                    }
                                    xx6Var.q = arrayList;
                                    xx6Var.m = null;
                                    xx6Var.p();
                                }
                                f47 f47Var = this.I;
                                HashMap hashMap = f47Var.g;
                                for (d47 d47Var : hashMap.values()) {
                                    try {
                                        d47Var.a.p(d47Var.b);
                                    } catch (RuntimeException e3) {
                                        bmd.d("MediaSourceList", "Failed to release child source.", e3);
                                    }
                                    ph0 ph0Var = d47Var.a;
                                    c47 c47Var = d47Var.c;
                                    ph0Var.s(c47Var);
                                    d47Var.a.r(c47Var);
                                }
                                hashMap.clear();
                                f47Var.h.clear();
                                f47Var.l = false;
                                return;
                            }
                            return;
                        }
                    }
                }
                s37Var = s37Var2;
                tk8 tk8Var32 = this.Y;
                int i42 = tk8Var32.e;
                if (z4) {
                }
                if (z5) {
                }
                this.Y = new tk8(xxbVar2, s37Var, j3, j2, i42, f84Var, false, s7cVar, b8cVar, list, s37Var, tk8Var32.l, tk8Var32.m, tk8Var32.n, tk8Var32.o, j2, 0L, j2, 0L, false);
                if (z3) {
                }
            }
        }
        j = this.Y.c;
        if (z2) {
        }
        this.H.b();
        this.f0 = false;
        xxbVar = this.Y.a;
        if (z3) {
        }
        xxbVar2 = xxbVar;
        s37Var = s37Var2;
        tk8 tk8Var322 = this.Y;
        int i422 = tk8Var322.e;
        if (z4) {
        }
        if (z5) {
        }
        this.Y = new tk8(xxbVar2, s37Var, j3, j2, i422, f84Var, false, s7cVar, b8cVar, list, s37Var, tk8Var322.l, tk8Var322.m, tk8Var322.n, tk8Var322.o, j2, 0L, j2, 0L, false);
        if (z3) {
        }
    }

    public final void P() {
        vx6 vx6Var = this.H.i;
        this.c0 = vx6Var != null && vx6Var.g.h && this.b0;
    }

    public final void Q(long j, boolean z) {
        vx6 vx6Var = this.H.i;
        long j2 = j + (vx6Var == null ? 1000000000000L : vx6Var.p);
        this.n0 = j2;
        ((pg2) this.y.c).a(j2);
        for (bg9 bg9Var : this.a) {
            long j3 = this.n0;
            sh0 d = bg9Var.d(vx6Var);
            if (d != null) {
                d.D(j3, false, z);
            }
        }
        for (vx6 vx6Var2 = r0.i; vx6Var2 != null; vx6Var2 = vx6Var2.m) {
            for (f94 f94Var : (f94[]) vx6Var2.o.d) {
                if (f94Var != null) {
                    f94Var.s();
                }
            }
        }
    }

    public final void R(xxb xxbVar, xxb xxbVar2) {
        if (xxbVar.p() && xxbVar2.p()) {
            return;
        }
        ArrayList arrayList = this.E;
        int size = arrayList.size() - 1;
        if (size < 0) {
            Collections.sort(arrayList);
        } else {
            wt2.u(arrayList.get(size));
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
        for (bg9 bg9Var : this.a) {
            long j3 = this.n0;
            long j4 = this.o0;
            sh0 sh0Var = bg9Var.c;
            sh0 sh0Var2 = bg9Var.a;
            long g = bg9.k(sh0Var2) ? sh0Var2.g(j3, j4) : Long.MAX_VALUE;
            if (sh0Var != null && sh0Var.n != 0) {
                g = Math.min(g, sh0Var.g(j3, j4));
            }
            r2 = Math.min(r2, hic.i0(g));
        }
        if (this.Y.m()) {
            vx6 vx6Var = this.H.i;
            if ((vx6Var != null ? vx6Var.m : null) != null) {
                if ((hic.T(r2) * this.Y.o.a) + this.n0 >= r1.e()) {
                    r2 = Math.min(r2, j2);
                }
            }
        }
        this.h.a.sendEmptyMessageAtTime(2, j + r2);
    }

    public final void V(boolean z) {
        s37 s37Var = this.H.i.g.a;
        long X = X(s37Var, this.Y.s, true, false);
        if (X != this.Y.s) {
            tk8 tk8Var = this.Y;
            this.Y = x(s37Var, X, tk8Var.c, tk8Var.d, z, 5);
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
    public final void W(c94 c94Var) {
        s37 u;
        boolean z;
        long j;
        long j2;
        boolean z2;
        s37 s37Var;
        long j3;
        long j4;
        long j5;
        long j6;
        tk8 tk8Var;
        int i;
        long j7;
        int i2;
        long j8;
        s37 s37Var2;
        long j9;
        long X;
        tk8 tk8Var2;
        s37 s37Var3;
        xxb xxbVar;
        long j10;
        d94 d94Var = this;
        if (d94Var.V) {
            if (d94Var.W != null) {
                d94Var.X++;
                d94Var.Z.a(1);
            }
            d94Var.W = c94Var;
            return;
        }
        d94Var.Z.a(1);
        Pair S = S(d94Var.Y.a, c94Var, true, d94Var.g0, d94Var.h0, d94Var.s, d94Var.w);
        if (S == null) {
            Pair l = d94Var.l(d94Var.Y.a);
            u = (s37) l.first;
            j2 = ((Long) l.second).longValue();
            z = !d94Var.Y.a.p();
            j = -9223372036854775807L;
        } else {
            Object obj = S.first;
            long longValue = ((Long) S.second).longValue();
            long j11 = c94Var.c == -9223372036854775807L ? -9223372036854775807L : longValue;
            xx6 xx6Var = d94Var.H;
            tk8 tk8Var3 = d94Var.Y;
            u = xx6Var.u(tk8Var3, tk8Var3.a, obj, longValue, true, false);
            if (u.c()) {
                d94Var.Y.a.g(u.a, d94Var.w);
                if (d94Var.w.e(u.b) == u.c) {
                    d94Var.w.getClass();
                    ea eaVar = ea.c;
                }
                d94Var.w.getClass();
                ea.c.a(u.b).getClass();
                z = true;
                j = Math.max(j11, 0L);
                j2 = 0;
            } else {
                z = c94Var.c == -9223372036854775807L;
                j = j11;
                j2 = longValue;
            }
        }
        try {
            try {
                if (d94Var.Y.a.p()) {
                    d94Var.m0 = c94Var;
                } else {
                    tk8 tk8Var4 = d94Var.Y;
                    if (S == null) {
                        if (tk8Var4.e != 1) {
                            d94Var.o0(4);
                        }
                        d94Var.O(false, true, false, true);
                    } else {
                        try {
                            if (u.equals(tk8Var4.b)) {
                                try {
                                    vx6 vx6Var = d94Var.H.i;
                                    if (vx6Var == null || !vx6Var.e || j2 == 0) {
                                        j6 = j2;
                                    } else {
                                        ip6 ip6Var = vx6Var.a;
                                        long j12 = d94Var.s.l;
                                        if (d94Var.U && j12 != -9223372036854775807L) {
                                            d94Var.T.getClass();
                                        }
                                        j6 = ip6Var.h(j2, d94Var.S);
                                    }
                                    if (hic.i0(j6) == hic.i0(d94Var.Y.s) && ((i = (tk8Var = d94Var.Y).e) == 2 || i == 3)) {
                                        j7 = tk8Var.s;
                                        i2 = 2;
                                        j8 = j7;
                                        z2 = z;
                                        s37Var2 = u;
                                        j9 = j;
                                        d94Var.Y = d94Var.x(s37Var2, j7, j9, j8, z2, i2);
                                    }
                                    z2 = z;
                                    s37Var = u;
                                    j5 = j;
                                } catch (Throwable th) {
                                    th = th;
                                    z2 = z;
                                    s37Var = u;
                                    j5 = j;
                                    j3 = j5;
                                    j4 = j2;
                                    d94Var.Y = d94Var.x(s37Var, j4, j3, j4, z2, 2);
                                    throw th;
                                }
                            } else {
                                z2 = z;
                                s37Var = u;
                                j5 = j;
                                j6 = j2;
                            }
                            d94Var.C0(xxbVar, s37Var3, xxbVar, tk8Var2.b, j10, true);
                            s37Var2 = s37Var3;
                            j9 = j10;
                            j7 = X;
                            i2 = 2;
                            j8 = j7;
                            d94Var = this;
                            d94Var.Y = d94Var.x(s37Var2, j7, j9, j8, z2, i2);
                        } catch (Throwable th2) {
                            th = th2;
                            s37Var = s37Var3;
                            j3 = j10;
                            j4 = X;
                            d94Var.Y = d94Var.x(s37Var, j4, j3, j4, z2, 2);
                            throw th;
                        }
                        X = d94Var.X(s37Var, j6, d94Var.z(), d94Var.Y.e == 4);
                        z2 |= j2 != X;
                        tk8Var2 = d94Var.Y;
                        s37Var3 = s37Var;
                        xxbVar = tk8Var2.a;
                        j10 = j5;
                    }
                }
                z2 = z;
                s37Var2 = u;
                j7 = j2;
                j9 = j;
                i2 = 2;
                j8 = j7;
                d94Var = this;
                d94Var.Y = d94Var.x(s37Var2, j7, j9, j8, z2, i2);
            } catch (Throwable th3) {
                th = th3;
                z2 = z;
                s37Var = u;
                j4 = j2;
                j3 = j;
            }
        } catch (Throwable th4) {
            th = th4;
            z2 = z;
            s37Var = u;
            j3 = j;
        }
    }

    public final long X(s37 s37Var, long j, boolean z, boolean z2) {
        xx6 xx6Var;
        byte b;
        w0();
        boolean z3 = true;
        D0(false, true);
        if (z2 || this.Y.e == 3) {
            o0(2);
        }
        vx6 vx6Var = this.H.i;
        vx6 vx6Var2 = vx6Var;
        while (vx6Var2 != null && !s37Var.equals(vx6Var2.g.a)) {
            vx6Var2 = vx6Var2.m;
        }
        if (z || vx6Var != vx6Var2 || (vx6Var2 != null && vx6Var2.p + j < 0)) {
            for (int i = 0; i < this.a.length; i++) {
                g(i);
            }
            this.u0 = -9223372036854775807L;
            if (vx6Var2 != null) {
                while (true) {
                    xx6Var = this.H;
                    if (xx6Var.i == vx6Var2) {
                        break;
                    }
                    xx6Var.a();
                }
                xx6Var.s(vx6Var2);
                vx6Var2.p = 1000000000000L;
                w2f.p(!z());
                j(this.H.d().e(), new boolean[this.a.length]);
                a0(vx6Var2);
            }
        }
        f();
        if (this.U) {
            for (bg9 bg9Var : this.a) {
                if (bg9Var.j() && ((b = bg9Var.a.b) == 2 || b == 4)) {
                    this.V = true;
                    break;
                }
            }
        }
        xx6 xx6Var2 = this.H;
        if (vx6Var2 != null) {
            xx6Var2.s(vx6Var2);
            if (!vx6Var2.e) {
                vx6Var2.g = vx6Var2.g.b(j, -9223372036854775807L);
            } else if (vx6Var2.f) {
                if (this.U) {
                    this.T.getClass();
                    if (!this.Y.a.p() && vx6Var2.g.a.equals(this.Y.b)) {
                        long j2 = vx6Var2.p + j;
                        boolean z4 = true;
                        for (bg9 bg9Var2 : this.a) {
                            if (bg9Var2.j()) {
                                sh0 d = bg9Var2.d(vx6Var2);
                                z4 &= d != null && d.I(j2);
                            }
                        }
                        if (z4) {
                            ip6 ip6Var = vx6Var2.a;
                            long j3 = this.Y.s;
                            l4a l4aVar = l4a.e;
                            if (ip6Var.h(j3, l4aVar) == vx6Var2.a.h(j, l4aVar)) {
                                z3 = false;
                            }
                        }
                    }
                }
                j = vx6Var2.a.k(j);
                vx6Var2.a.l(j - this.x);
            }
            Q(j, z3);
            C();
        } else {
            xx6Var2.b();
            Q(j, true);
        }
        s(false);
        this.h.h(2);
        return j;
    }

    public final void Y(sl8 sl8Var) {
        sl8Var.getClass();
        tmb tmbVar = this.h;
        if (sl8Var.e != this.r) {
            tmbVar.c(15, sl8Var).b();
            return;
        }
        synchronized (sl8Var) {
        }
        try {
            sl8Var.a.d(sl8Var.c, sl8Var.d);
            sl8Var.a(true);
            int i = this.Y.e;
            if (i == 3 || i == 2) {
                tmbVar.h(2);
            }
        } catch (Throwable th) {
            sl8Var.a(true);
            throw th;
        }
    }

    public final void Z(sl8 sl8Var) {
        Looper looper = sl8Var.e;
        if (looper.getThread().isAlive()) {
            this.F.a(looper, null).e(new xx3(this, sl8Var));
        } else {
            bmd.f("TAG", "Trying to send message on a dead thread.");
            sl8Var.a(false);
        }
    }

    @Override // tx6
    public final void a(ux6 ux6Var) {
        this.h.c(8, ux6Var).b();
    }

    public final void a0(vx6 vx6Var) {
        for (int i = 0; i < this.a.length; i++) {
            vx6Var.h[i] = true;
        }
    }

    @Override // ukc
    public final void b(long j, long j2, dr4 dr4Var, MediaFormat mediaFormat) {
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
    public final void b0(n00 n00Var, boolean z) {
        byte b;
        fua fuaVar;
        d94 d94Var;
        lf3 lf3Var = this.d;
        if (!lf3Var.j.equals(n00Var)) {
            lf3Var.j = n00Var;
            if (lf3Var.g.A0 && Build.VERSION.SDK_INT >= 32 && (fuaVar = lf3Var.i) != null && fuaVar.b && (d94Var = lf3Var.a) != null) {
                d94Var.h.c(10, null).b();
            }
        }
        if (!z) {
            n00Var = null;
        }
        a10 a10Var = this.Q;
        if (!Objects.equals(a10Var.d, n00Var)) {
            a10Var.d = n00Var;
            if (n00Var != null) {
                int i = n00Var.c;
                b = 3;
                switch (i) {
                    case 0:
                        bmd.f("AudioFocusManager", "Specify a proper usage in the audio attributes for audio focus handling. Using AUDIOFOCUS_GAIN by default.");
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
                        z00.p(i, "Unidentified audio usage: ", "AudioFocusManager");
                        break;
                    case 16:
                        b = 4;
                        break;
                }
                a10Var.f = b;
                w2f.e("Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.", b != 1 || b == 0);
            }
            b = 0;
            a10Var.f = b;
            w2f.e("Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.", b != 1 || b == 0);
        }
        tk8 tk8Var = this.Y;
        boolean z2 = tk8Var.l;
        A0(a10Var.c(tk8Var.e, z2), tk8Var.n, tk8Var.m, z2);
    }

    public final void c(y84 y84Var, int i) {
        this.Z.a(1);
        f47 f47Var = this.I;
        if (i == -1) {
            i = f47Var.c.size();
        }
        u(f47Var.a(i, y84Var.a, y84Var.b), false);
    }

    public final void c0(int i) {
        for (bg9 bg9Var : this.a) {
            sh0 sh0Var = bg9Var.a;
            byte b = sh0Var.b;
            if (b == 1 || b == 2) {
                sh0Var.d(10, Integer.valueOf(i));
                sh0 sh0Var2 = bg9Var.c;
                if (sh0Var2 != null) {
                    sh0Var2.d(10, Integer.valueOf(i));
                }
            }
        }
    }

    public final void d() {
        for (bg9 bg9Var : this.a) {
            p0a p0aVar = this.U ? this.T : null;
            bg9Var.a.d(18, p0aVar);
            sh0 sh0Var = bg9Var.c;
            if (sh0Var != null) {
                sh0Var.d(18, p0aVar);
            }
        }
    }

    public final void d0(boolean z, jt2 jt2Var) {
        if (this.i0 != z) {
            this.i0 = z;
            if (!z) {
                for (bg9 bg9Var : this.a) {
                    bg9Var.n();
                }
            }
        }
        if (jt2Var != null) {
            jt2Var.e();
        }
    }

    public final boolean e() {
        if (this.P) {
            for (bg9 bg9Var : this.a) {
                if (bg9Var.g()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void e0(w84 w84Var) {
        for (bg9 bg9Var : this.a) {
            sh0 sh0Var = bg9Var.a;
            if (sh0Var.b == 4) {
                sh0Var.d(23, w84Var);
                sh0 sh0Var2 = bg9Var.c;
                if (sh0Var2 != null) {
                    sh0Var2.d(23, w84Var);
                }
            }
        }
    }

    public final void f() {
        sh0 sh0Var;
        if (this.P && e()) {
            for (bg9 bg9Var : this.a) {
                int c = bg9Var.c();
                ee3 ee3Var = this.y;
                if (bg9Var.g()) {
                    byte b = bg9Var.d;
                    byte b2 = 1;
                    boolean z = b == 5 || b == 2;
                    if (b != 5 && b != 3) {
                        b2 = 0;
                    }
                    if (z) {
                        try {
                            sh0Var = bg9Var.a;
                        } catch (RuntimeException e) {
                            bmd.d("RendererHolder", "Disable prewarming failed.", e);
                        }
                    } else {
                        sh0Var = bg9Var.c;
                        sh0Var.getClass();
                    }
                    bg9Var.a(sh0Var, ee3Var);
                    try {
                        bg9Var.l(z);
                    } catch (RuntimeException e2) {
                        bmd.d("RendererHolder", "Reset prewarming failed.", e2);
                    }
                    bg9Var.d = b2;
                }
                this.l0 -= c - bg9Var.c();
            }
            this.u0 = -9223372036854775807L;
        }
    }

    public final void f0(y84 y84Var) {
        this.Z.a(1);
        int i = y84Var.c;
        gqa gqaVar = y84Var.b;
        ArrayList arrayList = y84Var.a;
        if (i != -1) {
            this.m0 = new c94(new xl8(arrayList, gqaVar), y84Var.c, y84Var.d);
        }
        f47 f47Var = this.I;
        ArrayList arrayList2 = f47Var.c;
        f47Var.f(0, arrayList2.size());
        u(f47Var.a(arrayList2.size(), arrayList, gqaVar), false);
    }

    public final void g(int i) {
        bg9[] bg9VarArr = this.a;
        int c = bg9VarArr[i].c();
        bg9 bg9Var = bg9VarArr[i];
        sh0 sh0Var = bg9Var.a;
        ee3 ee3Var = this.y;
        bg9Var.a(sh0Var, ee3Var);
        sh0 sh0Var2 = bg9Var.c;
        if (sh0Var2 != null) {
            byte b = bg9Var.d;
            boolean z = true;
            if (b != 5 && b != 1 && b != 3) {
                z = false;
            }
            bg9Var.a(sh0Var2, ee3Var);
            bg9Var.l(false);
            if (z) {
                sh0 sh0Var3 = bg9Var.a;
                sh0Var2.getClass();
                sh0Var2.d(17, sh0Var3);
            }
        }
        bg9Var.d = (byte) 0;
        G(i, false);
        this.l0 -= c;
    }

    public final void g0(boolean z) {
        this.b0 = z;
        P();
        if (this.c0 && z()) {
            V(true);
            s(false);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:489:0x088a, code lost:
    
        if (r4 >= r5.c) goto L468;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x02f9, code lost:
    
        if (((long) ((r4.e() - r30.n0) / r30.y.i().a)) <= r18) goto L151;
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
        tk8 tk8Var;
        long j3;
        boolean z4;
        boolean z5;
        long j4;
        boolean z6;
        boolean z7;
        tk8 tk8Var2;
        int i2;
        byte b;
        long j5;
        wx6 e;
        vx6 vx6Var;
        long j6;
        int i3;
        vx6 d;
        vx6 d2;
        byte b2;
        bg9[] bg9VarArr;
        xx6 xx6Var;
        boolean z8;
        vx6 vx6Var2;
        vx6 vx6Var3;
        int i4;
        vx6 a;
        boolean z9;
        byte b3;
        int i5;
        int i6;
        int i7;
        boolean z10;
        vx6[] vx6VarArr;
        byte b4;
        vx6 vx6Var4;
        byte b5;
        byte b6;
        vx6 c;
        vx6 vx6Var5;
        boolean z11;
        b8c b8cVar;
        long j7;
        boolean z12;
        this.F.getClass();
        long uptimeMillis = SystemClock.uptimeMillis();
        this.h.g(2);
        tk8 tk8Var3 = this.Y;
        int i8 = tk8Var3.e;
        if (i8 == 1 || i8 == 4) {
            return;
        }
        int i9 = 0;
        if (tk8Var3.a.p() || !this.I.l) {
            j = uptimeMillis;
            i = 5;
        } else {
            this.H.r(this.n0);
            xx6 xx6Var2 = this.H;
            vx6 vx6Var6 = xx6Var2.l;
            if (vx6Var6 == null || (!vx6Var6.g.i && vx6Var6.g() && xx6Var2.l.g.e != -9223372036854775807L && xx6Var2.n < 100)) {
                xx6 xx6Var3 = this.H;
                long j8 = this.n0;
                tk8 tk8Var4 = this.Y;
                j5 = -9223372036854775807L;
                vx6 vx6Var7 = xx6Var3.l;
                if (vx6Var7 == null) {
                    j = uptimeMillis;
                    e = xx6Var3.h(tk8Var4.a, tk8Var4.b, tk8Var4.c, tk8Var4.s, -9223372036854775807L);
                } else {
                    j = uptimeMillis;
                    e = xx6Var3.e(tk8Var4.a, vx6Var7, j8);
                }
                if (e != null) {
                    xx6 xx6Var4 = this.H;
                    vx6 vx6Var8 = xx6Var4.l;
                    long j9 = vx6Var8 == null ? 1000000000000L : (vx6Var8.p + vx6Var8.g.e) - e.b;
                    int i10 = 0;
                    while (true) {
                        if (i10 >= xx6Var4.q.size()) {
                            vx6Var = null;
                            break;
                        }
                        wx6 wx6Var = ((vx6) xx6Var4.q.get(i10)).g;
                        long j10 = wx6Var.e;
                        long j11 = e.e;
                        if ((j10 == -9223372036854775807L || j10 == j11) && wx6Var.b == e.b && wx6Var.a.equals(e.a)) {
                            vx6Var = (vx6) xx6Var4.q.remove(i10);
                            break;
                        }
                        i10++;
                    }
                    if (vx6Var == null) {
                        d94 d94Var = (d94) xx6Var4.e.b;
                        sh0[] sh0VarArr = d94Var.b;
                        lf3 lf3Var = d94Var.d;
                        de3 de3Var = d94Var.f;
                        ol8 ol8Var = d94Var.L;
                        de3Var.getClass();
                        o17 o17Var = new o17(de3Var, ol8Var);
                        f47 f47Var = d94Var.I;
                        b8c b8cVar2 = d94Var.e;
                        d94Var.t0.getClass();
                        vx6Var = new vx6(sh0VarArr, j9, lf3Var, o17Var, f47Var, e, b8cVar2);
                    } else {
                        vx6Var.g = e;
                        vx6Var.p = j9;
                    }
                    vx6 vx6Var9 = xx6Var4.l;
                    if (vx6Var9 == null) {
                        xx6Var4.i = vx6Var;
                        Arrays.fill(xx6Var4.j, vx6Var);
                        Arrays.fill(xx6Var4.k, vx6Var);
                    } else if (vx6Var != vx6Var9.m) {
                        vx6Var9.b();
                        vx6Var9.m = vx6Var;
                        vx6Var9.c();
                    }
                    xx6Var4.o = null;
                    xx6Var4.l = vx6Var;
                    xx6Var4.n++;
                    xx6Var4.q();
                    if (!vx6Var.d) {
                        long j12 = e.b;
                        vx6Var.d = true;
                        vx6Var.a.o(this, j12);
                    } else if (vx6Var.e) {
                        this.h.c(8, vx6Var.a).b();
                    }
                    if (this.H.i == vx6Var) {
                        Q(e.b, true);
                    }
                    s(false);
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
            xx6 xx6Var5 = this.H;
            long j13 = 10000000;
            if (!this.c0 && this.P && !this.v0 && !e() && (c = xx6Var5.c()) != null && c == xx6Var5.d() && (vx6Var5 = c.m) != null && (z11 = vx6Var5.e)) {
                w2f.p(z11);
                if (((long) ((vx6Var5.e() - this.n0) / this.y.i().a)) > 10000000) {
                    j6 = 10000000;
                    i3 = 0;
                } else {
                    int i11 = 0;
                    while (true) {
                        vx6[] vx6VarArr2 = xx6Var5.k;
                        if (i11 >= vx6VarArr2.length) {
                            break;
                        }
                        vx6 vx6Var10 = vx6VarArr2[i11];
                        vx6Var10.getClass();
                        vx6VarArr2[i11] = vx6Var10.m;
                        xx6Var5.q();
                        i11++;
                    }
                    bg9[] bg9VarArr2 = this.a;
                    i9 = 0;
                    vx6 c2 = xx6Var5.c();
                    if (c2 != null) {
                        b8c b8cVar3 = c2.o;
                        boolean z13 = false;
                        while (i9 < bg9VarArr2.length) {
                            if (b8cVar3.q(i9)) {
                                bg9 bg9Var = bg9VarArr2[i9];
                                if (bg9Var.c == null || bg9Var.g()) {
                                    b8cVar = b8cVar3;
                                    j7 = j13;
                                    z12 = false;
                                } else {
                                    bg9 bg9Var2 = bg9VarArr2[i9];
                                    w2f.p(!bg9Var2.g());
                                    if (bg9.k(bg9Var2.a)) {
                                        bg9Var2.d = (byte) 4;
                                    } else {
                                        sh0 sh0Var = bg9Var2.c;
                                        if (sh0Var != null && sh0Var.n != 0) {
                                            bg9Var2.d = (byte) 5;
                                        } else if (bg9Var2.d == 0) {
                                            bg9Var2.d = (byte) 2;
                                        } else {
                                            bg9Var2.d = (byte) 3;
                                        }
                                    }
                                    b8cVar = b8cVar3;
                                    j7 = j13;
                                    z12 = false;
                                    i(c2, i9, false, c2.e());
                                }
                            } else {
                                b8cVar = b8cVar3;
                                j7 = j13;
                                z12 = z13;
                            }
                            i9++;
                            z13 = z12;
                            b8cVar3 = b8cVar;
                            j13 = j7;
                        }
                        j6 = j13;
                        boolean z14 = z13;
                        i3 = z14;
                        if (e()) {
                            this.u0 = c2.a.n();
                            i3 = z14;
                            if (!c2.g()) {
                                xx6Var5.s(c2);
                                s(z14);
                                C();
                                i3 = z14;
                            }
                        }
                    }
                }
                boolean z15 = this.P;
                bg9[] bg9VarArr3 = this.a;
                xx6 xx6Var6 = this.H;
                d = xx6Var6.d();
                if (d != null) {
                    if (d.m != null && !this.c0) {
                        vx6 d3 = xx6Var6.d();
                        if (d3.e) {
                            bg9[] bg9VarArr4 = this.a;
                            int length = bg9VarArr4.length;
                            int i12 = i3;
                            while (true) {
                                if (i12 < length) {
                                    bg9 bg9Var3 = bg9VarArr4[i12];
                                    if (!bg9Var3.e(d3, bg9Var3.a) || !bg9Var3.e(d3, bg9Var3.c)) {
                                        break;
                                    } else {
                                        i12++;
                                    }
                                } else if (!e() || xx6Var6.c() != xx6Var6.d()) {
                                    vx6 vx6Var11 = d.m;
                                    if (vx6Var11.e || this.n0 >= vx6Var11.e()) {
                                        boolean z16 = d.m.e;
                                        if (z16) {
                                            w2f.p(z16);
                                        }
                                        b8c b8cVar4 = d.o;
                                        int i13 = i3;
                                        while (true) {
                                            vx6VarArr = xx6Var6.j;
                                            if (i13 >= vx6VarArr.length) {
                                                break;
                                            }
                                            vx6[] vx6VarArr3 = xx6Var6.k;
                                            vx6 vx6Var12 = vx6VarArr3[i13];
                                            vx6 vx6Var13 = vx6VarArr[i13];
                                            if (vx6Var12 == vx6Var13) {
                                                vx6Var13.getClass();
                                                vx6VarArr3[i13] = vx6Var13.m;
                                            }
                                            vx6 vx6Var14 = vx6VarArr[i13];
                                            vx6Var14.getClass();
                                            vx6VarArr[i13] = vx6Var14.m;
                                            xx6Var6.q();
                                            vx6VarArr[i13].getClass();
                                            i13++;
                                        }
                                        vx6 vx6Var15 = vx6VarArr[i3];
                                        vx6Var15.getClass();
                                        b8c b8cVar5 = vx6Var15.o;
                                        xxb xxbVar = this.Y.a;
                                        long j14 = j5;
                                        C0(xxbVar, vx6Var15.g.a, xxbVar, d.g.a, -9223372036854775807L, false);
                                        if (vx6Var15.e && ((z15 && this.u0 != j14) || vx6Var15.a.n() != j14)) {
                                            this.u0 = j14;
                                            boolean z17 = z15 && !this.v0;
                                            if (z17) {
                                                int i14 = 0;
                                                while (true) {
                                                    if (i14 >= bg9VarArr3.length) {
                                                        break;
                                                    }
                                                    boolean q = b8cVar5.q(i14);
                                                    f94[] f94VarArr = (f94[]) b8cVar5.d;
                                                    if (q && bg9VarArr3[i14].a.b != -2 && !jk7.a(f94VarArr[i14].n().t, f94VarArr[i14].n().l) && !bg9VarArr3[i14].g()) {
                                                        z17 = false;
                                                        break;
                                                    }
                                                    i14++;
                                                }
                                            }
                                            if (!z17) {
                                                long e2 = vx6Var15.e();
                                                int length2 = bg9VarArr3.length;
                                                int i15 = 0;
                                                while (i15 < length2) {
                                                    bg9 bg9Var4 = bg9VarArr3[i15];
                                                    sh0 sh0Var2 = bg9Var4.c;
                                                    sh0 sh0Var3 = bg9Var4.a;
                                                    if (bg9.k(sh0Var3) && (b6 = bg9Var4.d) != 5 && b6 != 2) {
                                                        bg9.o(sh0Var3, e2);
                                                    }
                                                    if (sh0Var2 == null || sh0Var2.n == 0 || (b5 = bg9Var4.d) == 4 || b5 == 3) {
                                                        vx6Var4 = vx6Var15;
                                                    } else {
                                                        vx6Var4 = vx6Var15;
                                                        bg9.o(sh0Var2, e2);
                                                    }
                                                    i15++;
                                                    vx6Var15 = vx6Var4;
                                                }
                                                vx6 vx6Var16 = vx6Var15;
                                                if (!vx6Var16.g()) {
                                                    xx6Var6.s(vx6Var16);
                                                    s(false);
                                                    C();
                                                }
                                            }
                                        }
                                        for (bg9 bg9Var5 : bg9VarArr3) {
                                            long e3 = vx6Var15.e();
                                            sh0 sh0Var4 = bg9Var5.a;
                                            int i16 = bg9Var5.b;
                                            boolean q2 = b8cVar4.q(i16);
                                            boolean q3 = b8cVar5.q(i16);
                                            sh0 sh0Var5 = bg9Var5.c;
                                            if (sh0Var5 == null || (b4 = bg9Var5.d) == 4 || b4 == 3 || (b4 == 0 && bg9.k(sh0Var4))) {
                                                sh0Var5 = sh0Var4;
                                            }
                                            if (q2 && !sh0Var5.E) {
                                                boolean z18 = sh0Var4.b == -2;
                                                ag9 ag9Var = ((ag9[]) b8cVar4.c)[i16];
                                                ag9 ag9Var2 = ((ag9[]) b8cVar5.c)[i16];
                                                if (!q3 || !Objects.equals(ag9Var2, ag9Var) || z18 || bg9Var5.g()) {
                                                    bg9.o(sh0Var5, e3);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else if (d.g.i || this.c0) {
                        for (bg9 bg9Var6 : bg9VarArr3) {
                            if (bg9Var6.i(d)) {
                                sh0 d4 = bg9Var6.d(d);
                                d4.getClass();
                                if (d4.m()) {
                                    long j15 = d.g.e;
                                    long j16 = (j15 == j5 || j15 == Long.MIN_VALUE) ? j5 : j15 + d.p;
                                    sh0 d5 = bg9Var6.d(d);
                                    d5.getClass();
                                    bg9.o(d5, j16);
                                }
                            }
                        }
                    }
                }
                xx6 xx6Var7 = this.H;
                d2 = xx6Var7.d();
                if (d2 != null && xx6Var7.i != d2) {
                    for (i7 = 0; i7 < this.a.length; i7++) {
                        if (!d2.h[i7]) {
                            vx6 d6 = xx6Var7.d();
                            b8c b8cVar6 = d6.o;
                            bg9[] bg9VarArr5 = this.a;
                            boolean z19 = true;
                            for (bg9 bg9Var7 : bg9VarArr5) {
                                int c3 = bg9Var7.c();
                                ee3 ee3Var = this.y;
                                int m = bg9Var7.m(bg9Var7.a, d6, b8cVar6, ee3Var);
                                int m2 = bg9Var7.m(bg9Var7.c, d6, b8cVar6, ee3Var);
                                if (m == 1) {
                                    m = m2;
                                }
                                if ((m & 2) != 0 && (z10 = this.k0) && z10) {
                                    this.k0 = false;
                                    if (this.Y.p) {
                                        this.h.h(2);
                                    }
                                }
                                this.l0 -= c3 - bg9Var7.c();
                                z19 &= (m & 1) != 0;
                            }
                            if (z19) {
                                for (int i17 = 0; i17 < bg9VarArr5.length; i17++) {
                                    if (b8cVar6.q(i17) && !bg9VarArr5[i17].i(d6)) {
                                        i(d6, i17, false, d6.e());
                                    }
                                }
                            }
                            b2 = 3;
                            if (z19) {
                                a0(xx6Var7.d());
                            }
                            bg9VarArr = this.a;
                            xx6Var = this.H;
                            z8 = false;
                            loop9: while (s0() && !this.c0 && (vx6Var2 = xx6Var.i) != null && (vx6Var3 = vx6Var2.m) != null && this.n0 >= vx6Var3.e()) {
                                for (i4 = 0; i4 < this.a.length; i4++) {
                                    if (!vx6Var3.h[i4]) {
                                        break loop9;
                                    }
                                }
                                if (z8) {
                                    E(-1);
                                }
                                this.v0 = false;
                                a = xx6Var.a();
                                a.getClass();
                                if (this.Y.b.a.equals(a.g.a.a)) {
                                    s37 s37Var = this.Y.b;
                                    if (s37Var.b == -1) {
                                        s37 s37Var2 = a.g.a;
                                        if (s37Var2.b == -1 && s37Var.e != s37Var2.e) {
                                            z9 = true;
                                            wx6 wx6Var2 = a.g;
                                            s37 s37Var3 = wx6Var2.a;
                                            boolean z20 = z9;
                                            long j17 = wx6Var2.b;
                                            b3 = b2;
                                            this.Y = x(s37Var3, j17, wx6Var2.d, j17, !z20, 0);
                                            P();
                                            B0();
                                            for (i5 = 0; i5 < bg9VarArr.length; i5++) {
                                                if ((!this.P ? false : this.a[i5].g()) && a == xx6Var.k[i5]) {
                                                    bg9 bg9Var8 = bg9VarArr[i5];
                                                    byte b7 = bg9Var8.d;
                                                    if (b7 == 4 || b7 == 5) {
                                                        boolean z21 = b7 == 5;
                                                        sh0 sh0Var6 = bg9Var8.a;
                                                        sh0 sh0Var7 = bg9Var8.c;
                                                        if (z21) {
                                                            sh0Var7.getClass();
                                                            sh0Var7.d(17, sh0Var6);
                                                        } else {
                                                            sh0Var7.getClass();
                                                            sh0Var6.d(17, sh0Var7);
                                                        }
                                                        bg9Var8.d = bg9Var8.d == 5 ? (byte) 0 : (byte) 1;
                                                    } else if (b7 == 2) {
                                                        bg9Var8.d = (byte) 0;
                                                    } else if (b7 == b3) {
                                                        bg9Var8.d = (byte) 1;
                                                    }
                                                }
                                            }
                                            if (this.Y.e == b3) {
                                                u0();
                                            }
                                            b8c b8cVar7 = xx6Var.i.o;
                                            for (i6 = 0; i6 < bg9VarArr.length; i6++) {
                                                if (b8cVar7.q(i6)) {
                                                    bg9 bg9Var9 = bg9VarArr[i6];
                                                    sh0 sh0Var8 = bg9Var9.c;
                                                    sh0 sh0Var9 = bg9Var9.a;
                                                    if (bg9.k(sh0Var9)) {
                                                        sh0Var9.f();
                                                    } else if (sh0Var8 != null && sh0Var8.n != 0) {
                                                        sh0Var8.f();
                                                    }
                                                }
                                            }
                                            b2 = b3;
                                            z8 = true;
                                        }
                                    }
                                }
                                z9 = false;
                                wx6 wx6Var22 = a.g;
                                s37 s37Var32 = wx6Var22.a;
                                boolean z202 = z9;
                                long j172 = wx6Var22.b;
                                b3 = b2;
                                this.Y = x(s37Var32, j172, wx6Var22.d, j172, !z202, 0);
                                P();
                                B0();
                                while (i5 < bg9VarArr.length) {
                                }
                                if (this.Y.e == b3) {
                                }
                                b8c b8cVar72 = xx6Var.i.o;
                                while (i6 < bg9VarArr.length) {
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
                bg9VarArr = this.a;
                xx6Var = this.H;
                z8 = false;
                loop9: while (s0()) {
                    while (i4 < this.a.length) {
                    }
                    if (z8) {
                    }
                    this.v0 = false;
                    a = xx6Var.a();
                    a.getClass();
                    if (this.Y.b.a.equals(a.g.a.a)) {
                    }
                    z9 = false;
                    wx6 wx6Var222 = a.g;
                    s37 s37Var322 = wx6Var222.a;
                    boolean z2022 = z9;
                    long j1722 = wx6Var222.b;
                    b3 = b2;
                    this.Y = x(s37Var322, j1722, wx6Var222.d, j1722, !z2022, 0);
                    P();
                    B0();
                    while (i5 < bg9VarArr.length) {
                    }
                    if (this.Y.e == b3) {
                    }
                    b8c b8cVar722 = xx6Var.i.o;
                    while (i6 < bg9VarArr.length) {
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
            bg9[] bg9VarArr32 = this.a;
            xx6 xx6Var62 = this.H;
            d = xx6Var62.d();
            if (d != null) {
            }
            xx6 xx6Var72 = this.H;
            d2 = xx6Var72.d();
            if (d2 != null) {
                while (i7 < this.a.length) {
                }
            }
            b2 = 3;
            bg9VarArr = this.a;
            xx6Var = this.H;
            z8 = false;
            loop9: while (s0()) {
            }
            i = 5;
            this.t0.getClass();
        }
        vx6 vx6Var17 = this.H.i;
        long j18 = j;
        if (vx6Var17 == null) {
            U(j18);
            return;
        }
        Trace.beginSection("doSomeWork");
        B0();
        if (vx6Var17.e) {
            this.F.getClass();
            this.o0 = hic.T(SystemClock.elapsedRealtime());
            vx6Var17.a.l(this.Y.s - this.x);
            int i18 = 0;
            boolean z22 = false;
            z = true;
            z2 = true;
            while (true) {
                bg9[] bg9VarArr6 = this.a;
                if (i18 >= bg9VarArr6.length) {
                    break;
                }
                bg9 bg9Var10 = bg9VarArr6[i18];
                if (bg9Var10.c() == 0) {
                    G(i18, false);
                } else {
                    long j19 = this.n0;
                    long j20 = this.o0;
                    sh0 sh0Var10 = bg9Var10.c;
                    sh0 sh0Var11 = bg9Var10.a;
                    if (bg9.k(sh0Var11)) {
                        sh0Var11.B(j19, j20);
                    }
                    if (sh0Var10 != null && sh0Var10.n != 0) {
                        sh0Var10.B(j19, j20);
                    }
                    boolean z23 = z2 && bg9Var10.f();
                    boolean z24 = (this.V && bg9Var10.j() && ((b = bg9Var10.a.b) == 2 || b == 4) && !bg9Var10.f()) ? true : z22;
                    sh0 d7 = bg9Var10.d(vx6Var17);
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
            vx6Var17.a.j();
            z = true;
            z2 = true;
        }
        long j21 = vx6Var17.g.e;
        if (z2 && vx6Var17.e) {
            j2 = -9223372036854775807L;
            if (j21 == -9223372036854775807L || j21 <= this.Y.s) {
                z3 = true;
                if (z3 && this.c0) {
                    this.c0 = false;
                    int i19 = this.Y.n;
                    this.Z.a(0);
                    A0(this.Q.c(this.Y.e, false), i19, i, false);
                }
                if (z3 || !vx6Var17.g.i) {
                    tk8Var = this.Y;
                    if (tk8Var.e != 2) {
                        xx6 xx6Var8 = this.H;
                        if (this.l0 == 0) {
                            z6 = B();
                            j3 = j2;
                        } else {
                            if (z) {
                                if (tk8Var.g) {
                                    vx6 vx6Var18 = xx6Var8.i;
                                    long j22 = t0(tk8Var.a, vx6Var18.g.a) ? this.J.h : j2;
                                    vx6 vx6Var19 = xx6Var8.l;
                                    boolean z26 = vx6Var19.g() && vx6Var19.g.i;
                                    boolean z27 = vx6Var19.g.a.c() && !vx6Var19.e;
                                    if (!z26 && !z27) {
                                        long n = n(vx6Var19.d());
                                        de3 de3Var2 = this.f;
                                        ol8 ol8Var2 = this.L;
                                        xxb xxbVar2 = this.Y.a;
                                        s37 s37Var4 = vx6Var18.g.a;
                                        float f = this.y.i().a;
                                        j3 = j2;
                                        boolean z28 = this.Y.l;
                                        boolean z29 = this.d0;
                                        de3Var2.getClass();
                                        long j23 = j22;
                                        xw6 xw6Var = xxbVar2.m(xxbVar2.g(s37Var4.a, de3Var2.b).c, de3Var2.a, 0L).b.b;
                                        if (xw6Var != null) {
                                            String scheme = xw6Var.a.getScheme();
                                            if (TextUtils.isEmpty(scheme) || de3.q.contains(scheme)) {
                                                z5 = true;
                                                long H = hic.H(n, f);
                                                j4 = !z29 ? z5 ? de3Var2.k : de3Var2.j : z5 ? de3Var2.i : de3Var2.h;
                                                if (j23 != j3) {
                                                    j4 = Math.min(j23 / 2, j4);
                                                }
                                                if (j4 > 0 && H < j4) {
                                                    if (!(!z5 ? de3Var2.l : false)) {
                                                        int b8 = de3Var2.b(ol8Var2);
                                                        ce3 ce3Var = (ce3) de3Var2.o.get(ol8Var2);
                                                        ce3Var.getClass();
                                                    }
                                                }
                                                z6 = true;
                                            }
                                        }
                                        z5 = false;
                                        long H2 = hic.H(n, f);
                                        if (!z29) {
                                        }
                                        if (j23 != j3) {
                                        }
                                        if (j4 > 0) {
                                            if (!(!z5 ? de3Var2.l : false)) {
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
                                ee3 ee3Var2 = this.y;
                                z4 = true;
                                ee3Var2.b = true;
                                ((pg2) ee3Var2.c).b();
                                u0();
                                if (this.Y.e == 2) {
                                    int i20 = 0;
                                    while (true) {
                                        bg9[] bg9VarArr7 = this.a;
                                        if (i20 >= bg9VarArr7.length) {
                                            break;
                                        }
                                        if (bg9VarArr7[i20].i(vx6Var17)) {
                                            F(i20);
                                        }
                                        i20++;
                                    }
                                    tk8 tk8Var5 = this.Y;
                                    if (!tk8Var5.g && tk8Var5.r < 500000 && y(this.H.l) && s0()) {
                                        long j24 = this.s0;
                                        rmb rmbVar = this.F;
                                        if (j24 == -9223372036854775807L) {
                                            rmbVar.getClass();
                                            this.s0 = SystemClock.elapsedRealtime();
                                        } else {
                                            rmbVar.getClass();
                                            if (SystemClock.elapsedRealtime() - this.s0 >= 4000) {
                                                throw new vjb(0, 4000);
                                            }
                                        }
                                        boolean z30 = (s0() || this.Y.e != 3) ? false : z4;
                                        z7 = (!this.k0 && this.j0 && z30) ? z4 : false;
                                        tk8Var2 = this.Y;
                                        if (tk8Var2.p != z7) {
                                            tk8Var2 = tk8Var2.i(z7);
                                            this.Y = tk8Var2;
                                        }
                                        this.j0 = false;
                                        if (!z7 && (i2 = tk8Var2.e) != 4 && (z30 || i2 == 2 || (i2 == 3 && this.l0 != 0))) {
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
                                tk8Var2 = this.Y;
                                if (tk8Var2.p != z7) {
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
                            for (vx6 vx6Var20 = this.H.i; vx6Var20 != null; vx6Var20 = vx6Var20.m) {
                                for (f94 f94Var : (f94[]) vx6Var20.o.d) {
                                    if (f94Var != null) {
                                        f94Var.t();
                                    }
                                }
                            }
                            be3 be3Var = this.J;
                            long j25 = be3Var.h;
                            if (j25 != j3) {
                                long j26 = j25 + be3Var.b;
                                be3Var.h = j26;
                                long j27 = be3Var.g;
                                if (j27 != j3 && j26 > j27) {
                                    be3Var.h = j27;
                                }
                                be3Var.l = j3;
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
                    tk8Var2 = this.Y;
                    if (tk8Var2.p != z7) {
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
                tk8Var2 = this.Y;
                if (tk8Var2.p != z7) {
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
        tk8Var = this.Y;
        if (tk8Var.e != 2) {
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
        tk8Var2 = this.Y;
        if (tk8Var2.p != z7) {
        }
        this.j0 = false;
        if (!z7) {
        }
        Trace.endSection();
    }

    public final void h0(uk8 uk8Var) {
        this.h.g(16);
        ee3 ee3Var = this.y;
        ee3Var.c(uk8Var);
        uk8 i = ee3Var.i();
        w(i, i.a, true, true);
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i;
        tmb tmbVar;
        int i2;
        vx6 vx6Var;
        s37 s37Var;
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
                    W((c94) message.obj);
                    break;
                case 4:
                    h0((uk8) message.obj);
                    break;
                case 5:
                    this.S = (l4a) message.obj;
                    break;
                case 6:
                    v0(false, true);
                    break;
                case 7:
                    K((jt2) message.obj);
                    return true;
                case 8:
                    v((ux6) message.obj);
                    break;
                case 9:
                    q((ux6) message.obj);
                    break;
                case 10:
                    this.d.i((a8c) message.obj);
                    N();
                    break;
                case 11:
                    j0(message.arg1);
                    break;
                case 12:
                    m0(message.arg1 != 0);
                    break;
                case 13:
                    d0(message.arg1 != 0, (jt2) message.obj);
                    break;
                case 14:
                    Y((sl8) message.obj);
                    break;
                case 15:
                    Z((sl8) message.obj);
                    break;
                case 16:
                    uk8 uk8Var = (uk8) message.obj;
                    w(uk8Var, uk8Var.a, true, false);
                    break;
                case 17:
                    f0((y84) message.obj);
                    break;
                case 18:
                    c((y84) message.obj, message.arg1);
                    break;
                case 19:
                    I((z84) message.obj);
                    break;
                case 20:
                    M(message.arg1, message.arg2, (gqa) message.obj);
                    break;
                case 21:
                    n0((gqa) message.obj);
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
                    i0((h84) message.obj);
                    break;
                case 29:
                    J();
                    break;
                case es7.S /* 30 */:
                    Pair pair = (Pair) message.obj;
                    q0(pair.first, (jt2) pair.second);
                    break;
                case 31:
                    b0((n00) message.obj, message.arg1 != 0);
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
                    p0((ukc) message.obj);
                    break;
                case 36:
                    k0(((Boolean) message.obj).booleanValue());
                    break;
                case 37:
                    this.V = false;
                    c94 c94Var = this.W;
                    if (c94Var != null) {
                        W(c94Var);
                        this.W = null;
                        break;
                    }
                    break;
                case 38:
                    l0((p0a) message.obj);
                    break;
                case 39:
                    e0((w84) message.obj);
                    break;
                case 40:
                    c0(message.arg1);
                    break;
                default:
                    return false;
            }
        } catch (f84 e) {
            e = e;
            byte b = e.d;
            xx6 xx6Var = this.H;
            if (b == 1 && e.r == null) {
                bg9 bg9Var = this.a[e.f];
                vx6 vx6Var2 = xx6Var.i;
                while (true) {
                    if (vx6Var2 == null) {
                        vx6Var2 = xx6Var.d();
                        break;
                    }
                    if (bg9Var.i(vx6Var2)) {
                        break;
                    }
                    vx6Var2 = vx6Var2.m;
                }
                if (vx6Var2 != null) {
                    e = e.a(vx6Var2.g.a);
                }
            }
            int i4 = e.f;
            byte b2 = e.d;
            tmb tmbVar2 = this.h;
            if (b2 == 1 && (s37Var = e.r) != null && A(i4, s37Var)) {
                this.v0 = true;
                f();
                vx6 k = xx6Var.k(i4);
                vx6 vx6Var3 = xx6Var.i;
                if (vx6Var3 != k) {
                    while (vx6Var3 != null) {
                        vx6 vx6Var4 = vx6Var3.m;
                        if (vx6Var4 == k) {
                            break;
                        }
                        vx6Var3 = vx6Var4;
                    }
                }
                xx6Var.s(vx6Var3);
                if (this.Y.e != 4) {
                    C();
                    tmbVar2.h(2);
                }
            } else {
                f84 f84Var = this.r0;
                if (f84Var != null) {
                    f84Var.addSuppressed(e);
                    e = this.r0;
                }
                if (e.d != 1 || xx6Var.i == xx6Var.f()) {
                    tmbVar = tmbVar2;
                } else {
                    vx6 vx6Var5 = xx6Var.i;
                    while (true) {
                        if (vx6Var5 == null) {
                            vx6Var5 = xx6Var.d();
                            break;
                        }
                        if (vx6Var5.g.a.equals(e.r)) {
                            break;
                        }
                        vx6Var5 = vx6Var5.m;
                    }
                    while (true) {
                        vx6Var = xx6Var.i;
                        if (vx6Var == vx6Var5) {
                            break;
                        }
                        xx6Var.a();
                    }
                    w2f.k(vx6Var);
                    E(message.what);
                    wx6 wx6Var = vx6Var.g;
                    s37 s37Var2 = wx6Var.a;
                    long j = wx6Var.b;
                    tmbVar = tmbVar2;
                    this.Y = x(s37Var2, j, wx6Var.d, j, true, 0);
                }
                if (e.s && (this.r0 == null || (i2 = e.a) == 5004 || i2 == 5003)) {
                    bmd.g("ExoPlayerImplInternal", "Recoverable renderer error", e);
                    if (this.r0 == null) {
                        this.r0 = e;
                    }
                    smb c = tmbVar.c(25, e);
                    Handler handler = tmbVar.a;
                    Message message2 = c.a;
                    message2.getClass();
                    handler.sendMessageAtFrontOfQueue(message2);
                    c.a();
                } else {
                    bmd.d("ExoPlayerImplInternal", "Playback error", e);
                    v0(true, false);
                    this.Y = this.Y.f(e);
                }
            }
        } catch (g38 e2) {
            boolean z2 = e2.a;
            byte b3 = e2.b;
            if (b3 == 1) {
                i = z2 ? 3001 : 3003;
            } else {
                if (b3 == 4) {
                    i = z2 ? 3002 : 3004;
                }
                r(e2, r3);
            }
            r3 = i;
            r(e2, r3);
        } catch (hi0 e3) {
            r(e3, 1002);
        } catch (j93 e4) {
            r(e4, e4.a);
        } catch (RuntimeException e5) {
            f84 f84Var2 = new f84(2, e5, ((e5 instanceof IllegalStateException) || (e5 instanceof IllegalArgumentException)) ? 1004 : 1000);
            bmd.d("ExoPlayerImplInternal", "Playback error", f84Var2);
            v0(true, false);
            this.Y = this.Y.f(f84Var2);
        } catch (jt3 e6) {
            r(e6, e6.a);
        } catch (IOException e7) {
            r(e7, 2000);
        }
        E(message.what);
        return true;
    }

    public final void i(vx6 vx6Var, int i, boolean z, long j) {
        bg9 bg9Var = this.a[i];
        boolean j2 = bg9Var.j();
        sh0 sh0Var = bg9Var.a;
        if (j2) {
            return;
        }
        boolean z2 = vx6Var == this.H.i;
        b8c b8cVar = vx6Var.o;
        ag9 ag9Var = ((ag9[]) b8cVar.c)[i];
        f94 f94Var = ((f94[]) b8cVar.d)[i];
        boolean z3 = s0() && this.Y.e == 3;
        boolean z4 = !z && z3;
        this.l0++;
        ky9 ky9Var = vx6Var.c[i];
        long j3 = vx6Var.p;
        s37 s37Var = vx6Var.g.a;
        sh0 sh0Var2 = bg9Var.c;
        int length = f94Var != null ? f94Var.length() : 0;
        dr4[] dr4VarArr = new dr4[length];
        for (int i2 = 0; i2 < length; i2++) {
            f94Var.getClass();
            dr4VarArr[i2] = f94Var.i(i2);
        }
        byte b = bg9Var.d;
        ee3 ee3Var = this.y;
        if (b == 0 || b == 2 || b == 5) {
            bg9Var.e = true;
            w2f.p(sh0Var.n == 0);
            sh0Var.d = ag9Var;
            sh0Var.H = s37Var;
            sh0Var.n = (byte) 1;
            sh0Var.r(z4, z2);
            sh0Var.C(dr4VarArr, ky9Var, j, j3, s37Var);
            sh0Var.D(j, z4, true);
            ee3Var.f(sh0Var);
        } else {
            bg9Var.f = true;
            sh0Var2.getClass();
            w2f.p(sh0Var2.n == 0);
            sh0Var2.d = ag9Var;
            sh0Var2.H = s37Var;
            sh0Var2.n = (byte) 1;
            sh0Var2.r(z4, z2);
            sh0Var2.C(dr4VarArr, ky9Var, j, j3, s37Var);
            sh0Var2.D(j, z4, true);
            ee3Var.f(sh0Var2);
        }
        x84 x84Var = new x84(this);
        sh0 d = bg9Var.d(vx6Var);
        d.getClass();
        d.d(11, x84Var);
        if (z3 && z2) {
            bg9Var.p();
        }
    }

    public final void i0(h84 h84Var) {
        this.t0 = h84Var;
        xxb xxbVar = this.Y.a;
        xx6 xx6Var = this.H;
        xx6Var.getClass();
        h84Var.getClass();
        if (xx6Var.q.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < xx6Var.q.size(); i++) {
            ((vx6) xx6Var.q.get(i)).i();
        }
        xx6Var.q = arrayList;
        xx6Var.m = null;
        xx6Var.p();
    }

    public final void j(long j, boolean[] zArr) {
        bg9[] bg9VarArr;
        d94 d94Var;
        long j2;
        w2f.p(!z());
        vx6 d = this.H.d();
        b8c b8cVar = d.o;
        int i = 0;
        while (true) {
            bg9VarArr = this.a;
            if (i >= bg9VarArr.length) {
                break;
            }
            if (!b8cVar.q(i)) {
                bg9VarArr[i].n();
            }
            i++;
        }
        int i2 = 0;
        while (i2 < bg9VarArr.length) {
            if (!b8cVar.q(i2) || bg9VarArr[i2].i(d)) {
                d94Var = this;
                j2 = j;
            } else {
                d94Var = this;
                j2 = j;
                d94Var.i(d, i2, zArr[i2], j2);
            }
            i2++;
            this = d94Var;
            j = j2;
        }
    }

    public final void j0(int i) {
        this.g0 = i;
        xxb xxbVar = this.Y.a;
        xx6 xx6Var = this.H;
        xx6Var.g = i;
        int w = xx6Var.w(xxbVar);
        if ((w & 1) != 0) {
            V(true);
        } else if ((w & 2) != 0) {
            f();
        }
        s(false);
    }

    public final long k(xxb xxbVar, Object obj, long j) {
        uxb uxbVar = this.w;
        int i = xxbVar.g(obj, uxbVar).c;
        wxb wxbVar = this.s;
        xxbVar.n(i, wxbVar);
        if (wxbVar.e != -9223372036854775807L && wxbVar.a() && wxbVar.h) {
            return hic.T(hic.E(wxbVar.f) - wxbVar.e) - (j + uxbVar.e);
        }
        return -9223372036854775807L;
    }

    public final void k0(boolean z) {
        if (!z) {
            c94 c94Var = this.W;
            tmb tmbVar = this.h;
            if (c94Var != null && this.V && !tmbVar.a.hasMessages(37)) {
                this.X++;
            }
            int i = this.X;
            if (i > 0) {
                this.O.e(new en3((Object) this, i, (byte) 7));
            }
            this.X = 0;
            this.V = false;
            tmbVar.g(37);
            c94 c94Var2 = this.W;
            if (c94Var2 != null) {
                W(c94Var2);
                this.W = null;
                this.V = false;
            }
        }
        this.U = z;
        d();
    }

    public final Pair l(xxb xxbVar) {
        long j = 0;
        if (xxbVar.p()) {
            return Pair.create(tk8.u, 0L);
        }
        int a = xxbVar.a(this.h0);
        Pair i = xxbVar.i(this.s, this.w, a, -9223372036854775807L);
        s37 u = this.H.u(this.Y, xxbVar, i.first, 0L, true, false);
        long longValue = ((Long) i.second).longValue();
        if (u.c()) {
            Object obj = u.a;
            uxb uxbVar = this.w;
            xxbVar.g(obj, uxbVar);
            if (u.c == uxbVar.e(u.b)) {
                ea eaVar = ea.c;
            }
        } else {
            j = longValue;
        }
        return Pair.create(u, Long.valueOf(j));
    }

    public final void l0(p0a p0aVar) {
        this.T = p0aVar;
        d();
    }

    public final long m(vx6 vx6Var, int i) {
        if (vx6Var == null) {
            return 0L;
        }
        if (vx6Var.e) {
            bg9[] bg9VarArr = this.a;
            if (bg9VarArr[i].i(vx6Var)) {
                sh0 d = bg9VarArr[i].d(vx6Var);
                Objects.requireNonNull(d);
                return d.y;
            }
        }
        return vx6Var.p;
    }

    public final void m0(boolean z) {
        this.h0 = z;
        xxb xxbVar = this.Y.a;
        xx6 xx6Var = this.H;
        xx6Var.h = z;
        int w = xx6Var.w(xxbVar);
        if ((w & 1) != 0) {
            V(true);
        } else if ((w & 2) != 0) {
            f();
        }
        s(false);
    }

    public final long n(long j) {
        vx6 vx6Var = this.H.l;
        if (vx6Var == null) {
            return 0L;
        }
        return Math.max(0L, j - (this.n0 - vx6Var.p));
    }

    public final void n0(gqa gqaVar) {
        this.Z.a(1);
        f47 f47Var = this.I;
        int size = f47Var.c.size();
        if (gqaVar.c() != size) {
            gqaVar = gqaVar.a().b(0, size);
        }
        f47Var.k = gqaVar;
        u(f47Var.b(), false);
    }

    public final void o(int i) {
        tk8 tk8Var = this.Y;
        A0(i, tk8Var.n, tk8Var.m, tk8Var.l);
    }

    public final void o0(int i) {
        tk8 tk8Var = this.Y;
        if (tk8Var.e != i) {
            if (i != 2) {
                this.s0 = -9223372036854775807L;
            }
            if (i != 3 && tk8Var.p) {
                tk8Var = tk8Var.i(false);
                this.Y = tk8Var;
            }
            this.Y = tk8Var.h(i);
        }
    }

    public final void p() {
        r0(this.w0);
    }

    public final void p0(ukc ukcVar) {
        for (bg9 bg9Var : this.a) {
            sh0 sh0Var = bg9Var.a;
            byte b = sh0Var.b;
            if (b == 2 || b == 4) {
                sh0Var.d(7, ukcVar);
                sh0 sh0Var2 = bg9Var.c;
                if (sh0Var2 != null) {
                    sh0Var2.d(7, ukcVar);
                }
            }
        }
    }

    public final void q(ux6 ux6Var) {
        xx6 xx6Var = this.H;
        vx6 vx6Var = xx6Var.l;
        if (vx6Var != null && vx6Var.a == ux6Var) {
            xx6Var.r(this.n0);
            C();
            return;
        }
        vx6 vx6Var2 = xx6Var.m;
        if (vx6Var2 == null || vx6Var2.a != ux6Var) {
            return;
        }
        D();
    }

    public final void q0(Object obj, jt2 jt2Var) {
        for (bg9 bg9Var : this.a) {
            sh0 sh0Var = bg9Var.a;
            if (sh0Var.b == 2) {
                byte b = bg9Var.d;
                if (b == 5 || b == 3 || b == 1) {
                    sh0 sh0Var2 = bg9Var.c;
                    sh0Var2.getClass();
                    sh0Var2.d(1, obj);
                } else {
                    sh0Var.d(1, obj);
                }
            }
        }
        int i = this.Y.e;
        if (i == 3 || i == 2) {
            this.h.h(2);
        }
        if (jt2Var != null) {
            jt2Var.e();
        }
    }

    public final void r(IOException iOException, int i) {
        f84 f84Var = new f84(0, iOException, i);
        vx6 vx6Var = this.H.i;
        if (vx6Var != null) {
            f84Var = f84Var.a(vx6Var.g.a);
        }
        bmd.d("ExoPlayerImplInternal", "Playback error", f84Var);
        v0(false, false);
        this.Y = this.Y.f(f84Var);
    }

    public final void r0(float f) {
        this.w0 = f;
        float f2 = f * this.Q.g;
        for (bg9 bg9Var : this.a) {
            sh0 sh0Var = bg9Var.a;
            if (sh0Var.b == 1) {
                sh0Var.d(2, Float.valueOf(f2));
                sh0 sh0Var2 = bg9Var.c;
                if (sh0Var2 != null) {
                    sh0Var2.d(2, Float.valueOf(f2));
                }
            }
        }
    }

    public final void s(boolean z) {
        vx6 vx6Var = this.H.l;
        s37 s37Var = vx6Var == null ? this.Y.b : vx6Var.g.a;
        boolean equals = this.Y.k.equals(s37Var);
        if (!equals) {
            this.Y = this.Y.c(s37Var);
        }
        tk8 tk8Var = this.Y;
        tk8Var.q = vx6Var == null ? tk8Var.s : vx6Var.d();
        tk8 tk8Var2 = this.Y;
        tk8Var2.r = n(tk8Var2.q);
        if ((!equals || z) && vx6Var != null && vx6Var.e) {
            y0(vx6Var.g.a, vx6Var.o);
        }
    }

    public final boolean s0() {
        tk8 tk8Var = this.Y;
        return tk8Var.l && tk8Var.n == 0;
    }

    @Override // uda
    public final void t(vda vdaVar) {
        this.h.c(9, (ux6) vdaVar).b();
    }

    public final boolean t0(xxb xxbVar, s37 s37Var) {
        if (s37Var.c() || xxbVar.p()) {
            return false;
        }
        int i = xxbVar.g(s37Var.a, this.w).c;
        wxb wxbVar = this.s;
        xxbVar.n(i, wxbVar);
        return wxbVar.a() && wxbVar.h && wxbVar.e != -9223372036854775807L;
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
    public final void u(xxb xxbVar, boolean z) {
        xx6 xx6Var;
        boolean z2;
        s37 s37Var;
        long j;
        xxb xxbVar2;
        wxb wxbVar;
        long j2;
        int i;
        long j3;
        int i2;
        boolean z3;
        boolean z4;
        boolean z5;
        int i3;
        boolean z6;
        tk8 tk8Var;
        uxb uxbVar;
        boolean z7;
        xx6 xx6Var2;
        long j4;
        xxb xxbVar3;
        long j5;
        long j6;
        int i4;
        xxb xxbVar4;
        b94 b94Var;
        int i5;
        long longValue;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        xxb xxbVar5;
        s37 s37Var2;
        bg9[] bg9VarArr;
        xx6 xx6Var3;
        boolean z12;
        long j7;
        long j8;
        tk8 tk8Var2 = this.Y;
        c94 c94Var = this.m0;
        xx6 xx6Var4 = this.H;
        int i6 = this.g0;
        boolean z13 = this.h0;
        wxb wxbVar2 = this.s;
        uxb uxbVar2 = this.w;
        boolean z14 = this.R;
        if (xxbVar.p()) {
            s37 s37Var3 = tk8.u;
            boolean z15 = (s37Var3.equals(tk8Var2.b) && tk8Var2.s == 0) ? false : true;
            xxbVar3 = xxbVar;
            b94Var = new b94(s37Var3, 0L, -9223372036854775807L, false, true, false, z15, z15 && z && !tk8Var2.a.p() && !tk8Var2.a.g(tk8Var2.b.a, uxbVar2).f, 4);
        } else {
            s37 s37Var4 = tk8Var2.b;
            Object obj = s37Var4.a;
            xxb xxbVar6 = tk8Var2.a;
            if (xxbVar6.p() || xxbVar6.g(s37Var4.a, uxbVar2).f) {
                xx6Var = xx6Var4;
                z2 = true;
            } else {
                xx6Var = xx6Var4;
                z2 = false;
            }
            long j9 = (tk8Var2.b.c() || z2) ? tk8Var2.c : tk8Var2.s;
            if (c94Var != null) {
                s37Var = s37Var4;
                j = 1;
                xxbVar2 = xxbVar;
                Pair S = S(xxbVar2, c94Var, true, i6, z13, wxbVar2, uxbVar2);
                if (S == null) {
                    i = xxbVar2.a(z13);
                    longValue = j9;
                    z11 = true;
                    z10 = false;
                    z9 = false;
                } else {
                    long j10 = c94Var.c;
                    Object obj2 = S.first;
                    if (j10 == -9223372036854775807L) {
                        i = xxbVar2.g(obj2, uxbVar2).c;
                        longValue = j9;
                        z8 = false;
                    } else {
                        longValue = ((Long) S.second).longValue();
                        obj = obj2;
                        i = -1;
                        z8 = true;
                    }
                    z9 = tk8Var2.e == 4;
                    z10 = z8;
                    z11 = false;
                }
                z4 = z11;
                z5 = z10;
                z3 = z9;
                i2 = -1;
                long j11 = longValue;
                wxbVar = wxbVar2;
                j2 = j11;
            } else {
                s37Var = s37Var4;
                j = 1;
                xxbVar2 = xxbVar;
                if (tk8Var2.a.p()) {
                    i = xxbVar2.a(z13);
                    wxbVar = wxbVar2;
                } else if (xxbVar2.b(obj) == -1) {
                    int T = T(wxbVar2, uxbVar2, i6, z13, obj, tk8Var2.a, xxbVar2);
                    wxbVar = wxbVar2;
                    xxbVar2 = xxbVar2;
                    uxbVar2 = uxbVar2;
                    if (T == -1) {
                        i3 = xxbVar2.a(z13);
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
                    wxbVar = wxbVar2;
                    if (j9 == -9223372036854775807L) {
                        int i7 = xxbVar2.g(obj, uxbVar2).c;
                        obj = obj;
                        i = i7;
                    } else if (z2) {
                        tk8Var2.a.g(s37Var.a, uxbVar2);
                        if (tk8Var2.a.m(uxbVar2.c, wxbVar, 0L).m == tk8Var2.a.b(s37Var.a)) {
                            Pair i8 = xxbVar2.i(wxbVar, uxbVar2, xxbVar2.g(obj, uxbVar2).c, j9 + uxbVar2.e);
                            obj = i8.first;
                            j3 = ((Long) i8.second).longValue();
                        } else if (xxbVar2.g(obj, uxbVar2).d != -9223372036854775807L) {
                            j3 = hic.j(j9, 0L, uxbVar2.d - 1);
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
                Pair i9 = xxbVar2.i(wxbVar, uxbVar2, i, -9223372036854775807L);
                obj = i9.first;
                j2 = ((Long) i9.second).longValue();
                tk8Var = tk8Var2;
                uxbVar = uxbVar2;
                z7 = z14;
                xx6Var2 = xx6Var;
                j4 = -9223372036854775807L;
            } else {
                tk8Var = tk8Var2;
                uxbVar = uxbVar2;
                z7 = z14;
                xx6Var2 = xx6Var;
                j4 = j2;
            }
            Object obj3 = obj;
            s37 u = xx6Var2.u(tk8Var, xxbVar, obj3, j2, z7, z2);
            tk8 tk8Var3 = tk8Var;
            xxbVar3 = xxbVar;
            int i10 = u.e;
            boolean z16 = i10 == i2 || ((i5 = s37Var.e) != i2 && i10 >= i5);
            boolean equals = s37Var.a.equals(obj3);
            boolean z17 = equals && !s37Var.c() && !u.c() && z16;
            if (!z2 && j9 == j4) {
                Object obj4 = s37Var.a;
                int i11 = s37Var.b;
                if (obj4.equals(u.a)) {
                    xxbVar3.g(u.a, uxbVar);
                    if (s37Var.c()) {
                        uxbVar.g(i11);
                    }
                    if (u.c()) {
                        uxbVar.g(u.b);
                    }
                }
            }
            if (z17) {
                u = s37Var;
            }
            if (!u.c()) {
                if (equals && s37Var.c()) {
                    xxbVar3.g(obj3, uxbVar).getClass();
                    ca a = ea.c.a(s37Var.b);
                    a.getClass();
                    long j12 = tk8Var3.c;
                    if (j12 == -9223372036854775807L || 0 > j12) {
                        int i12 = a.a;
                        int i13 = s37Var.c;
                        if (i12 > i13 && a.d[i13] == 2) {
                            long j13 = xxbVar3.g(obj3, uxbVar).d;
                            j5 = j13 != -9223372036854775807L ? Math.min(j13 - j, j2) : j2;
                            j6 = j5;
                        }
                    }
                }
                j5 = j2;
                j6 = j4;
            } else if (u.equals(s37Var)) {
                j6 = j4;
                j5 = tk8Var3.s;
            } else {
                xxbVar3.g(u.a, uxbVar);
                if (u.c == uxbVar.e(u.b)) {
                    ea eaVar = ea.c;
                }
                j6 = j4;
                j5 = 0;
            }
            boolean z18 = (u.equals(tk8Var3.b) && j5 == tk8Var3.s) ? false : true;
            int i14 = xxbVar3.b(tk8Var3.b.a) == -1 ? 4 : 3;
            Object obj5 = u.a;
            Object obj6 = tk8Var3.b.a;
            boolean equals2 = obj5.equals(obj6);
            xxb xxbVar7 = obj6;
            if (equals2) {
                xxbVar7 = obj6;
                if (u.b != -1) {
                    xxbVar3.g(u.a, uxbVar).getClass();
                    ca a2 = ea.c.a(u.b);
                    int i15 = u.c;
                    int[] iArr = a2.d;
                    if (i15 < iArr.length) {
                        int i16 = iArr[i15];
                        xxbVar7 = i15;
                    }
                    i4 = 0;
                    xxbVar4 = i15;
                    b94Var = new b94(u, j5, j6, z3, z4, z5, z18, (z18 || !z || tk8Var3.a.p() || tk8Var3.a.g(tk8Var3.b.a, uxbVar).f) ? false : true, i4);
                }
            }
            i4 = i14;
            xxbVar4 = xxbVar7;
            b94Var = new b94(u, j5, j6, z3, z4, z5, z18, (z18 || !z || tk8Var3.a.p() || tk8Var3.a.g(tk8Var3.b.a, uxbVar).f) ? false : true, i4);
        }
        s37 s37Var5 = b94Var.a;
        long j14 = b94Var.b;
        try {
            if (b94Var.e) {
                if (this.Y.e != 1) {
                    o0(4);
                }
                O(false, false, false, true);
            }
            bg9[] bg9VarArr2 = this.a;
            int length = bg9VarArr2.length;
            int i17 = 0;
            xxb xxbVar8 = xxbVar4;
            while (i17 < length) {
                bg9 bg9Var = bg9VarArr2[i17];
                sh0 sh0Var = bg9Var.a;
                boolean equals3 = sh0Var.G.equals(xxbVar3);
                if (equals3 == 0) {
                    sh0Var.G = xxbVar3;
                    sh0Var.J();
                    sh0Var.z();
                }
                sh0 sh0Var2 = bg9Var.c;
                if (sh0Var2 != null && !sh0Var2.G.equals(xxbVar3)) {
                    sh0Var2.G = xxbVar3;
                    sh0Var2.J();
                    sh0Var2.z();
                }
                i17++;
                xxbVar8 = equals3;
            }
            try {
                if (b94Var.g) {
                    xxb xxbVar9 = xxbVar3;
                    if (!xxbVar9.p()) {
                        try {
                            for (vx6 vx6Var = this.H.i; vx6Var != null; vx6Var = vx6Var.m) {
                                if (vx6Var.g.a.equals(s37Var5)) {
                                    vx6Var.g = this.H.l(xxbVar9, vx6Var.g);
                                }
                            }
                            s37Var2 = s37Var5;
                            try {
                                j14 = X(s37Var2, j14, z(), b94Var.d);
                                tk8 tk8Var4 = this.Y;
                                s37 s37Var6 = s37Var2;
                                C0(xxbVar, s37Var6, tk8Var4.a, tk8Var4.b, !b94Var.f ? j14 : -9223372036854775807L, false);
                                if (!b94Var.g || b94Var.c != this.Y.c) {
                                    long j15 = b94Var.c;
                                    z12 = b94Var.h;
                                    if (z12) {
                                        j7 = this.Y.d;
                                        j8 = j14;
                                    } else {
                                        j8 = j14;
                                        j7 = j8;
                                    }
                                    this.Y = x(s37Var6, j8, j15, j7, z12, b94Var.i);
                                }
                                P();
                                R(xxbVar, this.Y.a);
                                this.Y = this.Y.j(xxbVar);
                                if (!xxbVar.p()) {
                                    this.m0 = null;
                                }
                                s(false);
                                this.h.h(2);
                            } catch (Throwable th) {
                                th = th;
                                j14 = j14;
                                xxbVar5 = xxbVar9;
                                tk8 tk8Var5 = this.Y;
                                xxb xxbVar10 = tk8Var5.a;
                                s37 s37Var7 = tk8Var5.b;
                                s37 s37Var8 = s37Var2;
                                C0(xxbVar5, s37Var8, xxbVar10, s37Var7, !b94Var.f ? j14 : -9223372036854775807L, false);
                                if (!b94Var.g) {
                                }
                                long j16 = b94Var.c;
                                boolean z19 = b94Var.h;
                                this.Y = x(s37Var8, j14, j16, !z19 ? j14 : this.Y.d, z19, b94Var.i);
                                P();
                                R(xxbVar5, this.Y.a);
                                this.Y = this.Y.j(xxbVar5);
                                if (!xxbVar5.p()) {
                                }
                                s(false);
                                this.h.h(2);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            s37Var2 = s37Var5;
                        }
                    }
                } else {
                    try {
                        long[] jArr = new long[this.a.length];
                        int i18 = 0;
                        while (true) {
                            bg9VarArr = this.a;
                            if (i18 >= bg9VarArr.length) {
                                break;
                            }
                            jArr[i18] = m(this.H.j[i18], i18);
                            i18++;
                        }
                        long[] jArr2 = new long[bg9VarArr.length];
                        int i19 = 0;
                        while (true) {
                            int length2 = this.a.length;
                            xx6Var3 = this.H;
                            if (i19 >= length2) {
                                break;
                            }
                            jArr2[i19] = m(xx6Var3.k[i19], i19);
                            i19++;
                        }
                        int x = xx6Var3.x(xxbVar3, this.n0, jArr, jArr2);
                        if ((x & 1) != 0) {
                            V(false);
                        } else if ((x & 2) != 0) {
                            f();
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        xxbVar8 = xxbVar3;
                        xxbVar5 = xxbVar8;
                        s37Var2 = s37Var5;
                        tk8 tk8Var52 = this.Y;
                        xxb xxbVar102 = tk8Var52.a;
                        s37 s37Var72 = tk8Var52.b;
                        s37 s37Var82 = s37Var2;
                        C0(xxbVar5, s37Var82, xxbVar102, s37Var72, !b94Var.f ? j14 : -9223372036854775807L, false);
                        if (!b94Var.g || b94Var.c != this.Y.c) {
                            long j162 = b94Var.c;
                            boolean z192 = b94Var.h;
                            this.Y = x(s37Var82, j14, j162, !z192 ? j14 : this.Y.d, z192, b94Var.i);
                        }
                        P();
                        R(xxbVar5, this.Y.a);
                        this.Y = this.Y.j(xxbVar5);
                        if (!xxbVar5.p()) {
                            this.m0 = null;
                        }
                        s(false);
                        this.h.h(2);
                        throw th;
                    }
                }
                s37Var2 = s37Var5;
                tk8 tk8Var42 = this.Y;
                s37 s37Var62 = s37Var2;
                C0(xxbVar, s37Var62, tk8Var42.a, tk8Var42.b, !b94Var.f ? j14 : -9223372036854775807L, false);
                if (!b94Var.g) {
                }
                long j152 = b94Var.c;
                z12 = b94Var.h;
                if (z12) {
                }
                this.Y = x(s37Var62, j8, j152, j7, z12, b94Var.i);
                P();
                R(xxbVar, this.Y.a);
                this.Y = this.Y.j(xxbVar);
                if (!xxbVar.p()) {
                }
                s(false);
                this.h.h(2);
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Throwable th5) {
            th = th5;
            xxbVar5 = xxbVar3;
        }
    }

    public final void u0() {
        vx6 vx6Var = this.H.i;
        if (vx6Var == null) {
            return;
        }
        b8c b8cVar = vx6Var.o;
        int i = 0;
        while (true) {
            bg9[] bg9VarArr = this.a;
            if (i >= bg9VarArr.length) {
                return;
            }
            if (b8cVar.q(i)) {
                bg9VarArr[i].p();
            }
            i++;
        }
    }

    public final void v(ux6 ux6Var) {
        vx6 vx6Var;
        d94 d94Var;
        xx6 xx6Var = this.H;
        vx6 vx6Var2 = xx6Var.l;
        ee3 ee3Var = this.y;
        if (vx6Var2 == null || vx6Var2.a != ux6Var) {
            int i = 0;
            while (true) {
                if (i >= xx6Var.q.size()) {
                    vx6Var = null;
                    break;
                }
                vx6Var = (vx6) xx6Var.q.get(i);
                if (vx6Var.a == ux6Var) {
                    break;
                } else {
                    i++;
                }
            }
            if (vx6Var != null) {
                w2f.p(!vx6Var.e);
                float f = ee3Var.i().a;
                tk8 tk8Var = this.Y;
                vx6Var.f(f, tk8Var.a, tk8Var.l);
                vx6 vx6Var3 = xx6Var.m;
                if (vx6Var3 == null || vx6Var3.a != ux6Var) {
                    return;
                }
                D();
                return;
            }
            return;
        }
        vx6Var2.getClass();
        if (!vx6Var2.e) {
            float f2 = ee3Var.i().a;
            tk8 tk8Var2 = this.Y;
            vx6Var2.f(f2, tk8Var2.a, tk8Var2.l);
        }
        y0(vx6Var2.g.a, vx6Var2.o);
        if (vx6Var2 == xx6Var.i) {
            Q(vx6Var2.g.b, true);
            w2f.p(!z());
            j(xx6Var.d().e(), new boolean[this.a.length]);
            a0(vx6Var2);
            tk8 tk8Var3 = this.Y;
            s37 s37Var = tk8Var3.b;
            long j = vx6Var2.g.b;
            d94Var = this;
            d94Var.Y = x(s37Var, j, tk8Var3.c, j, false, 5);
        } else {
            d94Var = this;
        }
        d94Var.C();
    }

    public final void v0(boolean z, boolean z2) {
        O(z || !this.i0, false, true, false);
        this.Z.a(z2 ? 1 : 0);
        de3 de3Var = this.f;
        ConcurrentHashMap concurrentHashMap = de3Var.o;
        ol8 ol8Var = this.L;
        ce3 ce3Var = (ce3) concurrentHashMap.get(ol8Var);
        if (ce3Var != null) {
            int i = ce3Var.a - 1;
            ce3Var.a = i;
            if (i == 0) {
                concurrentHashMap.remove(ol8Var);
                de3Var.d();
            }
        }
        this.Q.c(1, this.Y.l);
        o0(1);
    }

    public final void w(uk8 uk8Var, float f, boolean z, boolean z2) {
        int i;
        if (z) {
            if (z2) {
                this.Z.a(1);
            }
            this.Y = this.Y.g(uk8Var);
        }
        float f2 = uk8Var.a;
        vx6 vx6Var = this.H.i;
        while (true) {
            i = 0;
            if (vx6Var == null) {
                break;
            }
            f94[] f94VarArr = (f94[]) vx6Var.o.d;
            int length = f94VarArr.length;
            while (i < length) {
                f94 f94Var = f94VarArr[i];
                if (f94Var != null) {
                    f94Var.q(f2);
                }
                i++;
            }
            vx6Var = vx6Var.m;
        }
        bg9[] bg9VarArr = this.a;
        int length2 = bg9VarArr.length;
        while (i < length2) {
            bg9 bg9Var = bg9VarArr[i];
            float f3 = uk8Var.a;
            bg9Var.a.E(f, f3);
            sh0 sh0Var = bg9Var.c;
            if (sh0Var != null) {
                sh0Var.E(f, f3);
            }
            i++;
        }
    }

    public final void w0() {
        ee3 ee3Var = this.y;
        ee3Var.b = false;
        pg2 pg2Var = (pg2) ee3Var.c;
        if (pg2Var.c) {
            pg2Var.a(pg2Var.j());
            pg2Var.c = false;
        }
        for (bg9 bg9Var : this.a) {
            sh0 sh0Var = bg9Var.c;
            sh0 sh0Var2 = bg9Var.a;
            if (bg9.k(sh0Var2)) {
                bg9.b(sh0Var2);
            }
            if (sh0Var != null && sh0Var.n != 0) {
                bg9.b(sh0Var);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final tk8 x(s37 s37Var, long j, long j2, long j3, boolean z, int i) {
        te9 te9Var;
        vx6 vx6Var;
        boolean z2;
        this.q0 = (!this.q0 && j == this.Y.s && s37Var.equals(this.Y.b)) ? false : true;
        P();
        tk8 tk8Var = this.Y;
        s7c s7cVar = tk8Var.h;
        b8c b8cVar = tk8Var.i;
        List list = tk8Var.j;
        if (this.I.l) {
            vx6 vx6Var2 = this.H.i;
            if (vx6Var2 == null) {
                s7cVar = s7c.d;
                b8cVar = this.e;
            } else {
                s7cVar = vx6Var2.n;
                b8cVar = vx6Var2.o;
            }
            f94[] f94VarArr = (f94[]) b8cVar.d;
            gs5 gs5Var = new gs5(4);
            boolean z3 = false;
            for (f94 f94Var : f94VarArr) {
                if (f94Var != null) {
                    ak7 ak7Var = f94Var.i(0).m;
                    if (ak7Var == null) {
                        gs5Var.c(new ak7(new yj7[0]));
                    } else {
                        gs5Var.c(ak7Var);
                        z3 = true;
                    }
                }
            }
            if (z3) {
                te9Var = gs5Var.f();
            } else {
                hs5 hs5Var = js5.b;
                te9Var = te9.e;
            }
            list = te9Var;
            if (vx6Var2 != null) {
                wx6 wx6Var = vx6Var2.g;
                if (wx6Var.d != j2) {
                    vx6Var2.g = wx6Var.a(j2);
                }
            }
            bg9[] bg9VarArr = this.a;
            if (!z() && (vx6Var = this.H.i) != null) {
                b8c b8cVar2 = vx6Var.o;
                int i2 = 0;
                boolean z4 = false;
                while (true) {
                    if (i2 >= bg9VarArr.length) {
                        z2 = true;
                        break;
                    }
                    if (b8cVar2.q(i2)) {
                        if (bg9VarArr[i2].a.b != 1) {
                            z2 = false;
                            break;
                        }
                        if (((ag9[]) b8cVar2.c)[i2].a != 0) {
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
        } else if (!s37Var.equals(tk8Var.b)) {
            s7cVar = s7c.d;
            b8cVar = this.e;
            hs5 hs5Var2 = js5.b;
            list = te9.e;
        }
        b8c b8cVar3 = b8cVar;
        List list2 = list;
        s7c s7cVar2 = s7cVar;
        if (z) {
            a94 a94Var = this.Z;
            if (!a94Var.d || a94Var.e == 5) {
                a94Var.a = true;
                a94Var.d = true;
                a94Var.e = i;
            } else {
                w2f.f(i == 5);
            }
        }
        tk8 tk8Var2 = this.Y;
        return tk8Var2.d(s37Var, j, j2, j3, n(tk8Var2.q), s7cVar2, b8cVar3, list2);
    }

    public final void x0() {
        vx6 vx6Var = this.H.l;
        boolean z = this.f0 || (vx6Var != null && vx6Var.a.f());
        tk8 tk8Var = this.Y;
        if (z != tk8Var.g) {
            this.Y = tk8Var.b(z);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c0 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y0(s37 s37Var, b8c b8cVar) {
        boolean z;
        int length;
        int i;
        vx6 vx6Var = this.H.l;
        vx6Var.getClass();
        n(vx6Var.d());
        if (t0(this.Y.a, vx6Var.g.a)) {
            long j = this.J.h;
        }
        xxb xxbVar = this.Y.a;
        float f = this.y.i().a;
        boolean z2 = this.Y.l;
        f94[] f94VarArr = (f94[]) b8cVar.d;
        de3 de3Var = this.f;
        de3Var.getClass();
        ns5 ns5Var = de3Var.n;
        ol8 ol8Var = this.L;
        Integer num = (Integer) ns5Var.get(ol8Var.a);
        int intValue = (num == null || num.intValue() == -1) ? -1 : num.intValue();
        ce3 ce3Var = (ce3) de3Var.o.get(ol8Var);
        ce3Var.getClass();
        if (intValue == -1) {
            xw6 xw6Var = xxbVar.m(xxbVar.g(s37Var.a, de3Var.b).c, de3Var.a, 0L).b.b;
            if (xw6Var != null) {
                String scheme = xw6Var.a.getScheme();
                if (TextUtils.isEmpty(scheme) || de3.q.contains(scheme)) {
                    z = true;
                    length = f94VarArr.length;
                    i = 0;
                    int i2 = 0;
                    while (true) {
                        int i3 = 13107200;
                        if (i >= length) {
                            f94 f94Var = f94VarArr[i];
                            if (f94Var != null) {
                                switch (f94Var.c().c) {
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
                                        zf8.d();
                                        break;
                                }
                                return;
                            }
                            i++;
                        } else {
                            intValue = hic.i(i2, 13107200, 210239488);
                        }
                    }
                }
            }
            z = false;
            length = f94VarArr.length;
            i = 0;
            int i22 = 0;
            while (true) {
                int i32 = 13107200;
                if (i >= length) {
                }
                i++;
            }
        }
        ce3Var.c = intValue;
        de3Var.d();
    }

    public final boolean z() {
        for (int i = 0; i < this.a.length; i++) {
            xx6 xx6Var = this.H;
            if (xx6Var.i != xx6Var.j[i]) {
                return true;
            }
        }
        return false;
    }

    public final void z0(List list, int i, int i2) {
        this.Z.a(1);
        f47 f47Var = this.I;
        f47Var.getClass();
        ArrayList arrayList = f47Var.c;
        w2f.f(i >= 0 && i <= i2 && i2 <= arrayList.size());
        w2f.f(list.size() == i2 - i);
        for (int i3 = i; i3 < i2; i3++) {
            ((e47) arrayList.get(i3)).a.t((cx6) list.get(i3 - i));
        }
        u(f47Var.b(), false);
    }
}
