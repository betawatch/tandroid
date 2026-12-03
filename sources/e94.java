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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class e94 implements Handler.Callback, ux6, ukc {
    public static final long x0 = hic.i0(10000);
    public final ArrayList E;
    public final rmb F;
    public final l84 G;
    public final yx6 H;
    public final g47 I;
    public final ce3 J;
    public final short K;
    public final ol8 L;
    public final boolean M;
    public final ec3 N;
    public final tmb O;
    public final boolean P;
    public final b10 Q;
    public boolean R;
    public l4a S;
    public p0a T;
    public boolean U;
    public boolean V;
    public d94 W;
    public int X;
    public tk8 Y;
    public b94 Z;
    public final bg9[] a;
    public boolean a0;
    public final th0[] b;
    public boolean b0;
    public final boolean[] c;
    public boolean c0;
    public final mf3 d;
    public boolean d0;
    public final b8c e;
    public long e0;
    public final ee3 f;
    public boolean f0;
    public int g0;
    public final tmb h;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public int l0;
    public d94 m0;
    public final prf n;
    public long n0;
    public long o0;
    public int p0;
    public boolean q0;
    public final Looper r;
    public g84 r0;
    public final vxb s;
    public long s0;
    public i84 t0;
    public long u0;
    public boolean v0;
    public final txb w;
    public float w0;
    public final long x;
    public final fe3 y;

    /* JADX WARN: Type inference failed for: r9v5, types: [int, short] */
    public e94(Context context, th0[] th0VarArr, th0[] th0VarArr2, mf3 mf3Var, b8c b8cVar, ee3 ee3Var, lc3 lc3Var, int i, boolean z, ec3 ec3Var, l4a l4aVar, ce3 ce3Var, long j, boolean z2, Looper looper, rmb rmbVar, l84 l84Var, ol8 ol8Var, final ukc ukcVar, boolean z3) {
        i84 i84Var = i84.a;
        this.u0 = -9223372036854775807L;
        this.G = l84Var;
        this.d = mf3Var;
        this.e = b8cVar;
        this.f = ee3Var;
        this.g0 = i;
        this.h0 = z;
        this.S = l4aVar;
        this.J = ce3Var;
        this.K = (int) j;
        this.b0 = false;
        this.M = z2;
        this.F = rmbVar;
        this.L = ol8Var;
        this.t0 = i84Var;
        this.N = ec3Var;
        this.w0 = 1.0f;
        this.T = p0a.b;
        this.R = z3;
        this.s0 = -9223372036854775807L;
        this.e0 = -9223372036854775807L;
        this.x = ee3Var.m;
        sxb sxbVar = wxb.a;
        tk8 k = tk8.k(b8cVar);
        this.Y = k;
        this.Z = new b94(k);
        this.b = new th0[th0VarArr.length];
        this.c = new boolean[th0VarArr.length];
        mf3Var.getClass();
        this.a = new bg9[th0VarArr.length];
        boolean z4 = false;
        for (int i2 = 0; i2 < th0VarArr.length; i2++) {
            th0 th0Var = th0VarArr[i2];
            th0Var.e = i2;
            th0Var.f = ol8Var;
            th0Var.h = rmbVar;
            this.b[i2] = th0Var;
            th0 th0Var2 = this.b[i2];
            synchronized (th0Var2.a) {
                th0Var2.J = mf3Var;
            }
            th0 th0Var3 = th0VarArr2[i2];
            if (th0Var3 != null) {
                th0Var3.e = i2;
                th0Var3.f = ol8Var;
                th0Var3.h = rmbVar;
                z4 = true;
            }
            this.a[i2] = new bg9(th0VarArr[i2], th0Var3, i2);
        }
        this.P = z4;
        this.y = new fe3(this, rmbVar);
        this.E = new ArrayList();
        this.s = new vxb();
        this.w = new txb();
        v2f.p(mf3Var.a == null);
        mf3Var.a = this;
        mf3Var.b = lc3Var;
        mf3Var.g = mf3Var.f;
        this.q0 = true;
        tmb a = rmbVar.a(looper, null);
        this.O = a;
        this.H = new yx6(ec3Var, a, new jw3(this, (byte) 15), th0VarArr.length);
        this.I = new g47(this, ec3Var, a, ol8Var, lc3Var);
        prf prfVar = new prf((byte) 2);
        this.n = prfVar;
        Looper p = prfVar.p();
        this.r = p;
        tmb a2 = rmbVar.a(p, this);
        this.h = a2;
        this.Q = new b10(context, p, this);
        a2.c(35, new ukc() { // from class: w84
            @Override // ukc
            public final void b(long j2, long j3, er4 er4Var, MediaFormat mediaFormat) {
                ukcVar.b(j2, j3, er4Var, mediaFormat);
                e94.this.b(j2, j3, er4Var, mediaFormat);
            }
        }).b();
        a2.c(39, new x84(this)).b();
    }

    public static Pair S(wxb wxbVar, d94 d94Var, boolean z, int i, boolean z2, vxb vxbVar, txb txbVar) {
        int T;
        wxb wxbVar2 = d94Var.a;
        if (wxbVar.p()) {
            return null;
        }
        wxb wxbVar3 = wxbVar2.p() ? wxbVar : wxbVar2;
        try {
            Pair i2 = wxbVar3.i(vxbVar, txbVar, d94Var.b, d94Var.c);
            if (!wxbVar.equals(wxbVar3)) {
                if (wxbVar.b(i2.first) == -1) {
                    if (!z || (T = T(vxbVar, txbVar, i, z2, i2.first, wxbVar3, wxbVar)) == -1) {
                        return null;
                    }
                    return wxbVar.i(vxbVar, txbVar, T, -9223372036854775807L);
                }
                if (wxbVar3.g(i2.first, txbVar).f && wxbVar3.m(txbVar.c, vxbVar, 0L).m == wxbVar3.b(i2.first)) {
                    return wxbVar.i(vxbVar, txbVar, wxbVar.g(i2.first, txbVar).c, d94Var.c);
                }
            }
            return i2;
        } catch (IndexOutOfBoundsException unused) {
            return null;
        }
    }

    public static int T(vxb vxbVar, txb txbVar, int i, boolean z, Object obj, wxb wxbVar, wxb wxbVar2) {
        vxb vxbVar2 = vxbVar;
        wxb wxbVar3 = wxbVar;
        Object obj2 = wxbVar3.m(wxbVar3.g(obj, txbVar).c, vxbVar, 0L).a;
        for (int i2 = 0; i2 < wxbVar2.o(); i2++) {
            if (wxbVar2.m(i2, vxbVar, 0L).a.equals(obj2)) {
                return i2;
            }
        }
        int b = wxbVar3.b(obj);
        int h = wxbVar3.h();
        int i3 = -1;
        int i4 = 0;
        while (i4 < h && i3 == -1) {
            wxb wxbVar4 = wxbVar3;
            int d = wxbVar4.d(b, txbVar, vxbVar2, i, z);
            if (d == -1) {
                break;
            }
            i3 = wxbVar2.b(wxbVar4.l(d));
            i4++;
            wxbVar3 = wxbVar4;
            b = d;
            vxbVar2 = vxbVar;
        }
        if (i3 == -1) {
            return -1;
        }
        return wxbVar2.f(i3, txbVar, false).c;
    }

    public static boolean y(wx6 wx6Var) {
        if (wx6Var != null) {
            try {
                jp6 jp6Var = wx6Var.a;
                if (wx6Var.e) {
                    for (ky9 ky9Var : wx6Var.c) {
                        if (ky9Var != null) {
                            ky9Var.g();
                        }
                    }
                } else {
                    jp6Var.j();
                }
                if ((!wx6Var.e ? 0L : jp6Var.e()) != Long.MIN_VALUE) {
                    return true;
                }
            } catch (IOException unused) {
            }
        }
        return false;
    }

    public final boolean A(int i, t37 t37Var) {
        yx6 yx6Var = this.H;
        wx6 wx6Var = yx6Var.k[i];
        if (wx6Var == null || !wx6Var.g.a.equals(t37Var)) {
            return false;
        }
        return this.a[i].h(yx6Var.k[i]);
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
        yx6 yx6Var = this.H;
        for (wx6 wx6Var = yx6Var.i; wx6Var != null; wx6Var = wx6Var.m) {
            for (g94 g94Var : (g94[]) wx6Var.o.d) {
                if (g94Var != null) {
                    g94Var.h(z2);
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
            yx6Var.r(this.n0);
            return;
        }
        int i4 = this.Y.e;
        tmb tmbVar = this.h;
        if (i4 != 3) {
            if (i4 == 2) {
                tmbVar.h(2);
            }
        } else {
            fe3 fe3Var = this.y;
            fe3Var.b = true;
            ((qg2) fe3Var.c).b();
            u0();
            tmbVar.h(2);
        }
    }

    public final boolean B() {
        wx6 wx6Var = this.H.i;
        long j = wx6Var.g.e;
        if (wx6Var.e) {
            return j == -9223372036854775807L || this.Y.s < j || !s0();
        }
        return false;
    }

    public final void B0() {
        long j;
        float f;
        long j2;
        wx6 wx6Var = this.H.i;
        if (wx6Var != null) {
            long n = wx6Var.e ? wx6Var.a.n() : -9223372036854775807L;
            if (n != -9223372036854775807L) {
                if (!wx6Var.g()) {
                    this.H.s(wx6Var);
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
                fe3 fe3Var = this.y;
                boolean z = z();
                qg2 qg2Var = (qg2) fe3Var.c;
                th0 th0Var = (th0) fe3Var.e;
                if (th0Var == null || th0Var.n() || ((z && ((th0) fe3Var.e).n != 2) || (!((th0) fe3Var.e).o() && (z || ((th0) fe3Var.e).m())))) {
                    fe3Var.a = true;
                    if (fe3Var.b) {
                        qg2Var.b();
                    }
                } else {
                    hq6 hq6Var = (hq6) fe3Var.f;
                    hq6Var.getClass();
                    long j3 = hq6Var.j();
                    if (fe3Var.a) {
                        if (j3 >= qg2Var.j()) {
                            fe3Var.a = false;
                            if (fe3Var.b) {
                                qg2Var.b();
                            }
                        } else if (qg2Var.c) {
                            qg2Var.a(qg2Var.j());
                            qg2Var.c = false;
                        }
                    }
                    qg2Var.a(j3);
                    uk8 i = hq6Var.i();
                    if (!i.equals((uk8) qg2Var.e)) {
                        qg2Var.c(i);
                        ((e94) fe3Var.d).h.c(16, i).b();
                    }
                }
                long j4 = fe3Var.j();
                this.n0 = j4;
                long j5 = j4 - wx6Var.p;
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
                    ce3 ce3Var = this.J;
                    long k = k(tk8Var7.a, tk8Var7.b.a, tk8Var7.s);
                    long j7 = this.Y.r;
                    if (ce3Var.c != -9223372036854775807L) {
                        long j8 = k - j7;
                        long j9 = ce3Var.m;
                        if (j9 == -9223372036854775807L) {
                            ce3Var.m = j8;
                            ce3Var.n = 0L;
                        } else {
                            ce3Var.m = Math.max(j8, (long) ((j8 * 9.999871E-4f) + (j9 * 0.999f)));
                            ce3Var.n = (long) ((9.999871E-4f * Math.abs(j8 - r9)) + (ce3Var.n * 0.999f));
                        }
                        if (ce3Var.l != -9223372036854775807L) {
                            j = 1000;
                            if (SystemClock.elapsedRealtime() - ce3Var.l < 1000) {
                                f2 = ce3Var.k;
                            }
                        } else {
                            j = 1000;
                        }
                        ce3Var.l = SystemClock.elapsedRealtime();
                        long j10 = (ce3Var.n * 3) + ce3Var.m;
                        if (ce3Var.h > j10) {
                            float T = hic.T(j);
                            f = 1.0E-7f;
                            long[] jArr = {j10, ce3Var.e, ce3Var.h - (((long) ((ce3Var.k - 1.0f) * T)) + ((long) ((ce3Var.i - 1.0f) * T)))};
                            j2 = jArr[0];
                            for (int i2 = 1; i2 < 3; i2++) {
                                long j11 = jArr[i2];
                                if (j11 > j2) {
                                    j2 = j11;
                                }
                            }
                            ce3Var.h = j2;
                        } else {
                            f = 1.0E-7f;
                            j2 = hic.j(k - ((long) (Math.max(0.0f, ce3Var.k - 1.0f) / 1.0E-7f)), ce3Var.h, j10);
                            ce3Var.h = j2;
                            long j12 = ce3Var.g;
                            if (j12 != -9223372036854775807L && j2 > j12) {
                                ce3Var.h = j12;
                                j2 = j12;
                            }
                        }
                        long j13 = k - j2;
                        if (Math.abs(j13) < ce3Var.a) {
                            ce3Var.k = 1.0f;
                        } else {
                            f2 = hic.h((f * j13) + 1.0f, ce3Var.j, ce3Var.i);
                            ce3Var.k = f2;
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
            wx6 wx6Var = this.H.l;
            long n = n(!wx6Var.e ? 0L : wx6Var.a.e());
            wx6 wx6Var2 = this.H.i;
            long j = t0(this.Y.a, wx6Var.g.a) ? this.J.h : -9223372036854775807L;
            ol8 ol8Var = this.L;
            wxb wxbVar = this.Y.a;
            t37 t37Var = wx6Var.g.a;
            float f = this.y.i().a;
            boolean z = this.Y.l;
            ge6 ge6Var = new ge6(ol8Var, wxbVar, t37Var, n, f, this.d0, j);
            c = this.f.c(ge6Var);
            wx6 wx6Var3 = this.H.i;
            if (!c && wx6Var3.e && n < 500000 && this.x > 0) {
                wx6Var3.a.l(this.Y.s);
                c = this.f.c(ge6Var);
            }
        } else {
            c = false;
        }
        this.f0 = c;
        if (c) {
            wx6 wx6Var4 = this.H.l;
            wx6Var4.getClass();
            xe6 xe6Var = new xe6();
            xe6Var.a = this.n0 - wx6Var4.p;
            float f2 = this.y.i().a;
            v2f.f(f2 > 0.0f || f2 == -3.4028235E38f);
            xe6Var.b = f2;
            long j2 = this.e0;
            v2f.f(j2 >= 0 || j2 == -9223372036854775807L);
            xe6Var.c = j2;
            ye6 ye6Var = new ye6(xe6Var);
            v2f.p(wx6Var4.m == null);
            wx6Var4.a.r(ye6Var);
        }
        x0();
    }

    public final void C0(wxb wxbVar, t37 t37Var, wxb wxbVar2, t37 t37Var2, long j, boolean z) {
        boolean t0 = t0(wxbVar, t37Var);
        Object obj = t37Var.a;
        if (!t0) {
            uk8 uk8Var = t37Var.c() ? uk8.d : this.Y.o;
            fe3 fe3Var = this.y;
            if (fe3Var.i().equals(uk8Var)) {
                return;
            }
            this.h.g(16);
            fe3Var.c(uk8Var);
            w(this.Y.o, uk8Var.a, false, false);
            return;
        }
        txb txbVar = this.w;
        int i = wxbVar.g(obj, txbVar).c;
        vxb vxbVar = this.s;
        wxbVar.n(i, vxbVar);
        xw6 xw6Var = vxbVar.i;
        String str = hic.a;
        ce3 ce3Var = this.J;
        ce3Var.getClass();
        ce3Var.c = hic.T(xw6Var.a);
        ce3Var.f = hic.T(xw6Var.b);
        ce3Var.g = hic.T(xw6Var.c);
        float f = xw6Var.d;
        if (f == -3.4028235E38f) {
            f = 0.97f;
        }
        ce3Var.j = f;
        float f2 = xw6Var.e;
        if (f2 == -3.4028235E38f) {
            f2 = 1.03f;
        }
        ce3Var.i = f2;
        if (f == 1.0f && f2 == 1.0f) {
            ce3Var.c = -9223372036854775807L;
        }
        ce3Var.a();
        if (j != -9223372036854775807L) {
            ce3Var.d = k(wxbVar, obj, j);
            ce3Var.a();
            return;
        }
        if (!Objects.equals(!wxbVar2.p() ? wxbVar2.m(wxbVar2.g(t37Var2.a, txbVar).c, vxbVar, 0L).a : null, vxbVar.a) || z) {
            ce3Var.d = -9223372036854775807L;
            ce3Var.a();
        }
    }

    public final void D() {
        yx6 yx6Var = this.H;
        yx6Var.p();
        wx6 wx6Var = yx6Var.m;
        if (wx6Var != null) {
            jp6 jp6Var = wx6Var.a;
            if ((!wx6Var.d || wx6Var.e) && !jp6Var.f()) {
                wxb wxbVar = this.Y.a;
                if (wx6Var.e) {
                    jp6Var.s();
                }
                Iterator it = this.f.o.values().iterator();
                while (it.hasNext()) {
                    if (((de3) it.next()).b) {
                        return;
                    }
                }
                if (!wx6Var.d) {
                    long j = wx6Var.g.b;
                    wx6Var.d = true;
                    jp6Var.o(this, j);
                    return;
                }
                xe6 xe6Var = new xe6();
                xe6Var.a = this.n0 - wx6Var.p;
                float f = this.y.i().a;
                v2f.f(f > 0.0f || f == -3.4028235E38f);
                xe6Var.b = f;
                long j2 = this.e0;
                v2f.f(j2 >= 0 || j2 == -9223372036854775807L);
                xe6Var.c = j2;
                ye6 ye6Var = new ye6(xe6Var);
                v2f.p(wx6Var.m == null);
                jp6Var.r(ye6Var);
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
        b94 b94Var = this.Z;
        tk8 tk8Var = this.Y;
        boolean z = b94Var.a | (b94Var.b != tk8Var);
        b94Var.a = z;
        b94Var.b = tk8Var;
        if (z) {
            if (!tk8Var.a.p()) {
                tk8 tk8Var2 = this.Y;
                boolean z2 = tk8Var2.a.b(tk8Var2.b.a) != -1;
                Locale locale = Locale.US;
                tk8 tk8Var3 = this.Y;
                v2f.o(String.format(locale, "periodUid %s not found in timeline %s with size %d triggered by msg %d", tk8Var3.b.a, tk8Var3.a.getClass().getName(), Integer.valueOf(this.Y.a.o()), Integer.valueOf(i)), z2);
            }
            b94 b94Var2 = this.Z;
            u84 u84Var = this.G.b;
            u84Var.j.e(new d24(u84Var, b94Var2, (byte) 8));
            this.Z = new b94(this.Y);
        }
    }

    public final void F(int i) {
        bg9 bg9Var = this.a[i];
        try {
            wx6 wx6Var = this.H.i;
            wx6Var.getClass();
            th0 d = bg9Var.d(wx6Var);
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
            amd.d("ExoPlayerImplInternal", "Disabling track due to error: ".concat(er4.c(((g94[]) b8cVar.d)[i].n())), e);
            b8c b8cVar2 = new b8c((ag9[]) ((ag9[]) b8cVar.c).clone(), (g94[]) ((g94[]) b8cVar.d).clone(), (d8c) b8cVar.e, (kx4) b8cVar.f);
            ((ag9[]) b8cVar2.c)[i] = null;
            ((g94[]) b8cVar2.d)[i] = null;
            g(i);
            wx6 wx6Var2 = this.H.i;
            wx6Var2.a(b8cVar2, this.Y.s, false, new boolean[wx6Var2.j.length]);
        }
    }

    public final void G(int i, boolean z) {
        boolean[] zArr = this.c;
        if (zArr[i] != z) {
            zArr[i] = z;
            this.O.e(new v84((Object) this, i, z, (byte) 0));
        }
    }

    public final void H() {
        u(this.I.b(), true);
    }

    public final void I(a94 a94Var) {
        wxb b;
        this.Z.a(1);
        int i = a94Var.a;
        int i2 = a94Var.b;
        int i3 = a94Var.c;
        gqa gqaVar = a94Var.d;
        g47 g47Var = this.I;
        ArrayList arrayList = g47Var.c;
        v2f.f(i >= 0 && i <= i2 && i2 <= arrayList.size() && i3 >= 0);
        g47Var.k = gqaVar;
        if (i == i2 || i == i3) {
            b = g47Var.b();
        } else {
            int min = Math.min(i, i3);
            int max = Math.max(((i2 - i) + i3) - 1, i2 - 1);
            int i4 = ((f47) arrayList.get(min)).d;
            hic.S(i, i2, i3, arrayList);
            while (min <= max) {
                f47 f47Var = (f47) arrayList.get(min);
                f47Var.d = i4;
                i4 += f47Var.a.o.e.o();
                min++;
            }
            b = g47Var.b();
        }
        u(b, false);
    }

    public final void J() {
        this.Z.a(1);
        O(false, false, false, true);
        ee3 ee3Var = this.f;
        ConcurrentHashMap concurrentHashMap = ee3Var.o;
        long id = Thread.currentThread().getId();
        long j = ee3Var.p;
        v2f.o("Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper).", j == -1 || j == id);
        ee3Var.p = id;
        ol8 ol8Var = this.L;
        de3 de3Var = (de3) concurrentHashMap.get(ol8Var);
        if (de3Var == null) {
            de3 de3Var2 = new de3();
            de3Var2.a = 1;
            concurrentHashMap.put(ol8Var, de3Var2);
        } else {
            de3Var.a++;
        }
        de3 de3Var3 = (de3) concurrentHashMap.get(ol8Var);
        de3Var3.getClass();
        Integer num = (Integer) ee3Var.n.get(ol8Var.a);
        int intValue = (num == null || num.intValue() == -1) ? -1 : num.intValue();
        if (intValue == -1) {
            intValue = 13107200;
        }
        de3Var3.c = intValue;
        de3Var3.b = false;
        o0(this.Y.a.p() ? 4 : 2);
        tk8 tk8Var = this.Y;
        boolean z = tk8Var.l;
        A0(this.Q.c(tk8Var.e, z), tk8Var.n, tk8Var.m, z);
        g47 g47Var = this.I;
        ArrayList arrayList = g47Var.c;
        v2f.p(!g47Var.l);
        for (int i = 0; i < arrayList.size(); i++) {
            f47 f47Var = (f47) arrayList.get(i);
            g47Var.e(f47Var);
            g47Var.h.add(f47Var);
        }
        g47Var.l = true;
        this.h.h(2);
    }

    public final void K(kt2 kt2Var) {
        fua fuaVar;
        try {
            O(true, false, true, false);
            L();
            ee3 ee3Var = this.f;
            ol8 ol8Var = this.L;
            ConcurrentHashMap concurrentHashMap = ee3Var.o;
            de3 de3Var = (de3) concurrentHashMap.get(ol8Var);
            if (de3Var != null) {
                int i = de3Var.a - 1;
                de3Var.a = i;
                if (i == 0) {
                    concurrentHashMap.remove(ol8Var);
                    ee3Var.d();
                }
            }
            if (ee3Var.o.isEmpty()) {
                ee3Var.p = -1L;
            }
            b10 b10Var = this.Q;
            b10Var.c = null;
            b10Var.a();
            b10Var.b(0);
            mf3 mf3Var = this.d;
            if (mf3Var.h != null) {
                v2f.o("DefaultTrackSelector is accessed on the wrong thread.", Thread.currentThread().equals(mf3Var.h));
            }
            if (Build.VERSION.SDK_INT >= 32 && (fuaVar = mf3Var.i) != null) {
                fuaVar.e();
                mf3Var.i = null;
            }
            mf3Var.a = null;
            mf3Var.b = null;
            o0(1);
        } finally {
            this.h.f();
            this.n.r();
            kt2Var.e();
        }
    }

    public final void L() {
        for (int i = 0; i < this.a.length; i++) {
            th0 th0Var = this.b[i];
            synchronized (th0Var.a) {
                th0Var.J = null;
            }
            bg9 bg9Var = this.a[i];
            th0 th0Var2 = bg9Var.a;
            v2f.p(th0Var2.n == 0);
            th0Var2.t();
            bg9Var.e = false;
            th0 th0Var3 = bg9Var.c;
            if (th0Var3 != null) {
                v2f.p(th0Var3.n == 0);
                th0Var3.t();
                bg9Var.f = false;
            }
        }
    }

    public final void M(int i, int i2, gqa gqaVar) {
        this.Z.a(1);
        g47 g47Var = this.I;
        g47Var.getClass();
        v2f.f(i >= 0 && i <= i2 && i2 <= g47Var.c.size());
        g47Var.k = gqaVar;
        g47Var.f(i, i2);
        u(g47Var.b(), false);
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
        yx6 yx6Var = this.H;
        wx6 wx6Var = yx6Var.i;
        wx6 f2 = yx6Var.f();
        b8c b8cVar = null;
        wx6 wx6Var2 = wx6Var;
        boolean z2 = true;
        while (wx6Var2 != null && wx6Var2.e) {
            tk8 tk8Var = this.Y;
            b8c j = wx6Var2.j(f, tk8Var.a, tk8Var.l);
            b8c b8cVar2 = wx6Var2 == this.H.i ? j : b8cVar;
            b8c b8cVar3 = wx6Var2.o;
            g94[] g94VarArr = (g94[]) j.d;
            boolean z3 = false;
            if (((g94[]) b8cVar3.d).length == g94VarArr.length) {
                int i3 = 0;
                while (i3 < g94VarArr.length) {
                    if (j.p(b8cVar3, i3)) {
                        i3++;
                        b8cVar2 = b8cVar2;
                        j = j;
                    }
                }
                b8c b8cVar4 = b8cVar2;
                if (wx6Var2 == f2) {
                    z2 = false;
                }
                wx6Var2 = wx6Var2.m;
                b8cVar = b8cVar4;
            }
            yx6 yx6Var2 = this.H;
            if (z2) {
                wx6 wx6Var3 = yx6Var2.i;
                boolean z4 = (yx6Var2.s(wx6Var3) & 1) != 0;
                boolean[] zArr = new boolean[this.a.length];
                b8cVar2.getClass();
                long a = wx6Var3.a(b8cVar2, this.Y.s, z4, zArr);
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
                    ky9 ky9Var = wx6Var3.c[i4];
                    fe3 fe3Var = this.y;
                    long j2 = this.n0;
                    boolean z6 = zArr[i4];
                    th0 th0Var = bg9Var.a;
                    if (bg9.k(th0Var)) {
                        if (ky9Var != th0Var.r) {
                            bg9Var.a(th0Var, fe3Var);
                        } else if (z6) {
                            th0Var.D(j2, z5, true);
                        }
                    }
                    th0 th0Var2 = bg9Var.c;
                    if (th0Var2 != null && bg9.k(th0Var2)) {
                        if (ky9Var != th0Var2.r) {
                            bg9Var.a(th0Var2, fe3Var);
                        } else if (z6) {
                            th0Var2.D(j2, z5, true);
                        }
                    }
                    if (c - this.a[i4].c() > 0) {
                        G(i4, z5);
                    }
                    this.l0 -= c - this.a[i4].c();
                    i4++;
                }
                j(this.n0, zArr2);
                a0(wx6Var3);
            } else {
                i = 4;
                yx6Var2.s(wx6Var2);
                if (wx6Var2.e) {
                    long max = Math.max(wx6Var2.g.b, this.n0 - wx6Var2.p);
                    if (this.P) {
                        int i5 = 0;
                        while (true) {
                            bg9[] bg9VarArr2 = this.a;
                            if (i5 < bg9VarArr2.length) {
                                if (this.H.k[i5] == wx6Var2 && bg9VarArr2[i5].h(wx6Var2)) {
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
                    wx6Var2.a(j, max, false, new boolean[wx6Var2.j.length]);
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
        wxb wxbVar;
        wxb wxbVar2;
        t37 t37Var;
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
        fe3 fe3Var = this.y;
        fe3Var.b = false;
        qg2 qg2Var = (qg2) fe3Var.c;
        if (qg2Var.c) {
            qg2Var.a(qg2Var.j());
            qg2Var.c = false;
        }
        this.n0 = 1000000000000L;
        for (int i = 0; i < this.a.length; i++) {
            try {
                g(i);
            } catch (g84 | RuntimeException e) {
                amd.d("ExoPlayerImplInternal", "Disable failed.", e);
            }
        }
        this.u0 = -9223372036854775807L;
        if (z) {
            for (bg9 bg9Var : this.a) {
                try {
                    bg9Var.n();
                } catch (RuntimeException e2) {
                    amd.d("ExoPlayerImplInternal", "Reset failed.", e2);
                }
            }
        }
        this.l0 = 0;
        tk8 tk8Var = this.Y;
        t37 t37Var2 = tk8Var.b;
        long j4 = tk8Var.s;
        if (!this.Y.b.c()) {
            tk8 tk8Var2 = this.Y;
            txb txbVar = this.w;
            t37 t37Var3 = tk8Var2.b;
            wxb wxbVar3 = tk8Var2.a;
            if (!wxbVar3.p() && !wxbVar3.g(t37Var3.a, txbVar).f) {
                j = this.Y.s;
                if (z2) {
                    j2 = j4;
                    j3 = j;
                    z5 = false;
                } else {
                    this.m0 = null;
                    Pair l = l(this.Y.a);
                    t37Var2 = (t37) l.first;
                    long longValue = ((Long) l.second).longValue();
                    z5 = t37Var2.equals(this.Y.b) ? false : true;
                    j2 = longValue;
                    j3 = -9223372036854775807L;
                }
                this.H.b();
                this.f0 = false;
                wxbVar = this.Y.a;
                if (z3 || !(wxbVar instanceof xl8)) {
                    wxbVar2 = wxbVar;
                } else {
                    xl8 xl8Var = (xl8) wxbVar;
                    gqa gqaVar = this.I.k;
                    wxb[] wxbVarArr = xl8Var.k;
                    wxb[] wxbVarArr2 = new wxb[wxbVarArr.length];
                    for (int i2 = 0; i2 < wxbVarArr.length; i2++) {
                        wxbVarArr2[i2] = new wl8(wxbVarArr[i2]);
                    }
                    wxbVar2 = new xl8(wxbVarArr2, xl8Var.l, gqaVar);
                    if (t37Var2.b != -1) {
                        wxbVar2.g(t37Var2.a, this.w);
                        int i3 = this.w.c;
                        vxb vxbVar = this.s;
                        wxbVar2.m(i3, vxbVar, 0L);
                        if (vxbVar.a()) {
                            t37Var = new t37(t37Var2.d, t37Var2.a);
                            tk8 tk8Var3 = this.Y;
                            int i4 = tk8Var3.e;
                            g84 g84Var = z4 ? null : tk8Var3.f;
                            if (z5) {
                                s7cVar = s7c.d;
                                b8cVar = this.e;
                                is5 is5Var = ks5.b;
                                list = te9.e;
                            } else {
                                s7cVar = tk8Var3.h;
                                b8cVar = tk8Var3.i;
                                list = tk8Var3.j;
                            }
                            this.Y = new tk8(wxbVar2, t37Var, j3, j2, i4, g84Var, false, s7cVar, b8cVar, list, t37Var, tk8Var3.l, tk8Var3.m, tk8Var3.n, tk8Var3.o, j2, 0L, j2, 0L, false);
                            if (z3) {
                                yx6 yx6Var = this.H;
                                if (!yx6Var.q.isEmpty()) {
                                    ArrayList arrayList = new ArrayList();
                                    for (int i5 = 0; i5 < yx6Var.q.size(); i5++) {
                                        ((wx6) yx6Var.q.get(i5)).i();
                                    }
                                    yx6Var.q = arrayList;
                                    yx6Var.m = null;
                                    yx6Var.p();
                                }
                                g47 g47Var = this.I;
                                HashMap hashMap = g47Var.g;
                                for (e47 e47Var : hashMap.values()) {
                                    try {
                                        e47Var.a.p(e47Var.b);
                                    } catch (RuntimeException e3) {
                                        amd.d("MediaSourceList", "Failed to release child source.", e3);
                                    }
                                    qh0 qh0Var = e47Var.a;
                                    d47 d47Var = e47Var.c;
                                    qh0Var.s(d47Var);
                                    e47Var.a.r(d47Var);
                                }
                                hashMap.clear();
                                g47Var.h.clear();
                                g47Var.l = false;
                                return;
                            }
                            return;
                        }
                    }
                }
                t37Var = t37Var2;
                tk8 tk8Var32 = this.Y;
                int i42 = tk8Var32.e;
                if (z4) {
                }
                if (z5) {
                }
                this.Y = new tk8(wxbVar2, t37Var, j3, j2, i42, g84Var, false, s7cVar, b8cVar, list, t37Var, tk8Var32.l, tk8Var32.m, tk8Var32.n, tk8Var32.o, j2, 0L, j2, 0L, false);
                if (z3) {
                }
            }
        }
        j = this.Y.c;
        if (z2) {
        }
        this.H.b();
        this.f0 = false;
        wxbVar = this.Y.a;
        if (z3) {
        }
        wxbVar2 = wxbVar;
        t37Var = t37Var2;
        tk8 tk8Var322 = this.Y;
        int i422 = tk8Var322.e;
        if (z4) {
        }
        if (z5) {
        }
        this.Y = new tk8(wxbVar2, t37Var, j3, j2, i422, g84Var, false, s7cVar, b8cVar, list, t37Var, tk8Var322.l, tk8Var322.m, tk8Var322.n, tk8Var322.o, j2, 0L, j2, 0L, false);
        if (z3) {
        }
    }

    public final void P() {
        wx6 wx6Var = this.H.i;
        this.c0 = wx6Var != null && wx6Var.g.h && this.b0;
    }

    public final void Q(long j, boolean z) {
        wx6 wx6Var = this.H.i;
        long j2 = j + (wx6Var == null ? 1000000000000L : wx6Var.p);
        this.n0 = j2;
        ((qg2) this.y.c).a(j2);
        for (bg9 bg9Var : this.a) {
            long j3 = this.n0;
            th0 d = bg9Var.d(wx6Var);
            if (d != null) {
                d.D(j3, false, z);
            }
        }
        for (wx6 wx6Var2 = r0.i; wx6Var2 != null; wx6Var2 = wx6Var2.m) {
            for (g94 g94Var : (g94[]) wx6Var2.o.d) {
                if (g94Var != null) {
                    g94Var.s();
                }
            }
        }
    }

    public final void R(wxb wxbVar, wxb wxbVar2) {
        if (wxbVar.p() && wxbVar2.p()) {
            return;
        }
        ArrayList arrayList = this.E;
        int size = arrayList.size() - 1;
        if (size < 0) {
            Collections.sort(arrayList);
        } else {
            zt2.u(arrayList.get(size));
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
            th0 th0Var = bg9Var.c;
            th0 th0Var2 = bg9Var.a;
            long g = bg9.k(th0Var2) ? th0Var2.g(j3, j4) : Long.MAX_VALUE;
            if (th0Var != null && th0Var.n != 0) {
                g = Math.min(g, th0Var.g(j3, j4));
            }
            r2 = Math.min(r2, hic.i0(g));
        }
        if (this.Y.m()) {
            wx6 wx6Var = this.H.i;
            if ((wx6Var != null ? wx6Var.m : null) != null) {
                if ((hic.T(r2) * this.Y.o.a) + this.n0 >= r1.e()) {
                    r2 = Math.min(r2, j2);
                }
            }
        }
        this.h.a.sendEmptyMessageAtTime(2, j + r2);
    }

    public final void V(boolean z) {
        t37 t37Var = this.H.i.g.a;
        long X = X(t37Var, this.Y.s, true, false);
        if (X != this.Y.s) {
            tk8 tk8Var = this.Y;
            this.Y = x(t37Var, X, tk8Var.c, tk8Var.d, z, 5);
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
    public final void W(d94 d94Var) {
        t37 u;
        boolean z;
        long j;
        long j2;
        boolean z2;
        t37 t37Var;
        long j3;
        long j4;
        long j5;
        long j6;
        tk8 tk8Var;
        int i;
        long j7;
        int i2;
        long j8;
        t37 t37Var2;
        long j9;
        long X;
        tk8 tk8Var2;
        t37 t37Var3;
        wxb wxbVar;
        long j10;
        e94 e94Var = this;
        if (e94Var.V) {
            if (e94Var.W != null) {
                e94Var.X++;
                e94Var.Z.a(1);
            }
            e94Var.W = d94Var;
            return;
        }
        e94Var.Z.a(1);
        Pair S = S(e94Var.Y.a, d94Var, true, e94Var.g0, e94Var.h0, e94Var.s, e94Var.w);
        if (S == null) {
            Pair l = e94Var.l(e94Var.Y.a);
            u = (t37) l.first;
            j2 = ((Long) l.second).longValue();
            z = !e94Var.Y.a.p();
            j = -9223372036854775807L;
        } else {
            Object obj = S.first;
            long longValue = ((Long) S.second).longValue();
            long j11 = d94Var.c == -9223372036854775807L ? -9223372036854775807L : longValue;
            yx6 yx6Var = e94Var.H;
            tk8 tk8Var3 = e94Var.Y;
            u = yx6Var.u(tk8Var3, tk8Var3.a, obj, longValue, true, false);
            if (u.c()) {
                e94Var.Y.a.g(u.a, e94Var.w);
                if (e94Var.w.e(u.b) == u.c) {
                    e94Var.w.getClass();
                    ea eaVar = ea.c;
                }
                e94Var.w.getClass();
                ea.c.a(u.b).getClass();
                z = true;
                j = Math.max(j11, 0L);
                j2 = 0;
            } else {
                z = d94Var.c == -9223372036854775807L;
                j = j11;
                j2 = longValue;
            }
        }
        try {
            try {
                if (e94Var.Y.a.p()) {
                    e94Var.m0 = d94Var;
                } else {
                    tk8 tk8Var4 = e94Var.Y;
                    if (S == null) {
                        if (tk8Var4.e != 1) {
                            e94Var.o0(4);
                        }
                        e94Var.O(false, true, false, true);
                    } else {
                        try {
                            if (u.equals(tk8Var4.b)) {
                                try {
                                    wx6 wx6Var = e94Var.H.i;
                                    if (wx6Var == null || !wx6Var.e || j2 == 0) {
                                        j6 = j2;
                                    } else {
                                        jp6 jp6Var = wx6Var.a;
                                        long j12 = e94Var.s.l;
                                        if (e94Var.U && j12 != -9223372036854775807L) {
                                            e94Var.T.getClass();
                                        }
                                        j6 = jp6Var.h(j2, e94Var.S);
                                    }
                                    if (hic.i0(j6) == hic.i0(e94Var.Y.s) && ((i = (tk8Var = e94Var.Y).e) == 2 || i == 3)) {
                                        j7 = tk8Var.s;
                                        i2 = 2;
                                        j8 = j7;
                                        z2 = z;
                                        t37Var2 = u;
                                        j9 = j;
                                        e94Var.Y = e94Var.x(t37Var2, j7, j9, j8, z2, i2);
                                    }
                                    z2 = z;
                                    t37Var = u;
                                    j5 = j;
                                } catch (Throwable th) {
                                    th = th;
                                    z2 = z;
                                    t37Var = u;
                                    j5 = j;
                                    j3 = j5;
                                    j4 = j2;
                                    e94Var.Y = e94Var.x(t37Var, j4, j3, j4, z2, 2);
                                    throw th;
                                }
                            } else {
                                z2 = z;
                                t37Var = u;
                                j5 = j;
                                j6 = j2;
                            }
                            e94Var.C0(wxbVar, t37Var3, wxbVar, tk8Var2.b, j10, true);
                            t37Var2 = t37Var3;
                            j9 = j10;
                            j7 = X;
                            i2 = 2;
                            j8 = j7;
                            e94Var = this;
                            e94Var.Y = e94Var.x(t37Var2, j7, j9, j8, z2, i2);
                        } catch (Throwable th2) {
                            th = th2;
                            t37Var = t37Var3;
                            j3 = j10;
                            j4 = X;
                            e94Var.Y = e94Var.x(t37Var, j4, j3, j4, z2, 2);
                            throw th;
                        }
                        X = e94Var.X(t37Var, j6, e94Var.z(), e94Var.Y.e == 4);
                        z2 |= j2 != X;
                        tk8Var2 = e94Var.Y;
                        t37Var3 = t37Var;
                        wxbVar = tk8Var2.a;
                        j10 = j5;
                    }
                }
                z2 = z;
                t37Var2 = u;
                j7 = j2;
                j9 = j;
                i2 = 2;
                j8 = j7;
                e94Var = this;
                e94Var.Y = e94Var.x(t37Var2, j7, j9, j8, z2, i2);
            } catch (Throwable th3) {
                th = th3;
                z2 = z;
                t37Var = u;
                j4 = j2;
                j3 = j;
            }
        } catch (Throwable th4) {
            th = th4;
            z2 = z;
            t37Var = u;
            j3 = j;
        }
    }

    public final long X(t37 t37Var, long j, boolean z, boolean z2) {
        yx6 yx6Var;
        byte b;
        w0();
        boolean z3 = true;
        D0(false, true);
        if (z2 || this.Y.e == 3) {
            o0(2);
        }
        wx6 wx6Var = this.H.i;
        wx6 wx6Var2 = wx6Var;
        while (wx6Var2 != null && !t37Var.equals(wx6Var2.g.a)) {
            wx6Var2 = wx6Var2.m;
        }
        if (z || wx6Var != wx6Var2 || (wx6Var2 != null && wx6Var2.p + j < 0)) {
            for (int i = 0; i < this.a.length; i++) {
                g(i);
            }
            this.u0 = -9223372036854775807L;
            if (wx6Var2 != null) {
                while (true) {
                    yx6Var = this.H;
                    if (yx6Var.i == wx6Var2) {
                        break;
                    }
                    yx6Var.a();
                }
                yx6Var.s(wx6Var2);
                wx6Var2.p = 1000000000000L;
                v2f.p(!z());
                j(this.H.d().e(), new boolean[this.a.length]);
                a0(wx6Var2);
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
        yx6 yx6Var2 = this.H;
        if (wx6Var2 != null) {
            yx6Var2.s(wx6Var2);
            if (!wx6Var2.e) {
                wx6Var2.g = wx6Var2.g.b(j, -9223372036854775807L);
            } else if (wx6Var2.f) {
                if (this.U) {
                    this.T.getClass();
                    if (!this.Y.a.p() && wx6Var2.g.a.equals(this.Y.b)) {
                        long j2 = wx6Var2.p + j;
                        boolean z4 = true;
                        for (bg9 bg9Var2 : this.a) {
                            if (bg9Var2.j()) {
                                th0 d = bg9Var2.d(wx6Var2);
                                z4 &= d != null && d.I(j2);
                            }
                        }
                        if (z4) {
                            jp6 jp6Var = wx6Var2.a;
                            long j3 = this.Y.s;
                            l4a l4aVar = l4a.e;
                            if (jp6Var.h(j3, l4aVar) == wx6Var2.a.h(j, l4aVar)) {
                                z3 = false;
                            }
                        }
                    }
                }
                j = wx6Var2.a.k(j);
                wx6Var2.a.l(j - this.x);
            }
            Q(j, z3);
            C();
        } else {
            yx6Var2.b();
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
            this.F.a(looper, null).e(new yx3(this, sl8Var));
        } else {
            amd.f("TAG", "Trying to send message on a dead thread.");
            sl8Var.a(false);
        }
    }

    @Override // ux6
    public final void a(vx6 vx6Var) {
        this.h.c(8, vx6Var).b();
    }

    public final void a0(wx6 wx6Var) {
        for (int i = 0; i < this.a.length; i++) {
            wx6Var.h[i] = true;
        }
    }

    @Override // ukc
    public final void b(long j, long j2, er4 er4Var, MediaFormat mediaFormat) {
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
        fua fuaVar;
        e94 e94Var;
        mf3 mf3Var = this.d;
        if (!mf3Var.j.equals(o00Var)) {
            mf3Var.j = o00Var;
            if (mf3Var.g.A0 && Build.VERSION.SDK_INT >= 32 && (fuaVar = mf3Var.i) != null && fuaVar.b && (e94Var = mf3Var.a) != null) {
                e94Var.h.c(10, null).b();
            }
        }
        if (!z) {
            o00Var = null;
        }
        b10 b10Var = this.Q;
        if (!Objects.equals(b10Var.d, o00Var)) {
            b10Var.d = o00Var;
            if (o00Var != null) {
                int i = o00Var.c;
                b = 3;
                switch (i) {
                    case 0:
                        amd.f("AudioFocusManager", "Specify a proper usage in the audio attributes for audio focus handling. Using AUDIOFOCUS_GAIN by default.");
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
                        a10.p(i, "Unidentified audio usage: ", "AudioFocusManager");
                        break;
                    case 16:
                        b = 4;
                        break;
                }
                b10Var.f = b;
                v2f.e("Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.", b != 1 || b == 0);
            }
            b = 0;
            b10Var.f = b;
            v2f.e("Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.", b != 1 || b == 0);
        }
        tk8 tk8Var = this.Y;
        boolean z2 = tk8Var.l;
        A0(b10Var.c(tk8Var.e, z2), tk8Var.n, tk8Var.m, z2);
    }

    public final void c(z84 z84Var, int i) {
        this.Z.a(1);
        g47 g47Var = this.I;
        if (i == -1) {
            i = g47Var.c.size();
        }
        u(g47Var.a(i, z84Var.a, z84Var.b), false);
    }

    public final void c0(int i) {
        for (bg9 bg9Var : this.a) {
            th0 th0Var = bg9Var.a;
            byte b = th0Var.b;
            if (b == 1 || b == 2) {
                th0Var.d(10, Integer.valueOf(i));
                th0 th0Var2 = bg9Var.c;
                if (th0Var2 != null) {
                    th0Var2.d(10, Integer.valueOf(i));
                }
            }
        }
    }

    public final void d() {
        for (bg9 bg9Var : this.a) {
            p0a p0aVar = this.U ? this.T : null;
            bg9Var.a.d(18, p0aVar);
            th0 th0Var = bg9Var.c;
            if (th0Var != null) {
                th0Var.d(18, p0aVar);
            }
        }
    }

    public final void d0(boolean z, kt2 kt2Var) {
        if (this.i0 != z) {
            this.i0 = z;
            if (!z) {
                for (bg9 bg9Var : this.a) {
                    bg9Var.n();
                }
            }
        }
        if (kt2Var != null) {
            kt2Var.e();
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

    public final void e0(x84 x84Var) {
        for (bg9 bg9Var : this.a) {
            th0 th0Var = bg9Var.a;
            if (th0Var.b == 4) {
                th0Var.d(23, x84Var);
                th0 th0Var2 = bg9Var.c;
                if (th0Var2 != null) {
                    th0Var2.d(23, x84Var);
                }
            }
        }
    }

    public final void f() {
        th0 th0Var;
        if (this.P && e()) {
            for (bg9 bg9Var : this.a) {
                int c = bg9Var.c();
                fe3 fe3Var = this.y;
                if (bg9Var.g()) {
                    byte b = bg9Var.d;
                    byte b2 = 1;
                    boolean z = b == 5 || b == 2;
                    if (b != 5 && b != 3) {
                        b2 = 0;
                    }
                    if (z) {
                        try {
                            th0Var = bg9Var.a;
                        } catch (RuntimeException e) {
                            amd.d("RendererHolder", "Disable prewarming failed.", e);
                        }
                    } else {
                        th0Var = bg9Var.c;
                        th0Var.getClass();
                    }
                    bg9Var.a(th0Var, fe3Var);
                    try {
                        bg9Var.l(z);
                    } catch (RuntimeException e2) {
                        amd.d("RendererHolder", "Reset prewarming failed.", e2);
                    }
                    bg9Var.d = b2;
                }
                this.l0 -= c - bg9Var.c();
            }
            this.u0 = -9223372036854775807L;
        }
    }

    public final void f0(z84 z84Var) {
        this.Z.a(1);
        int i = z84Var.c;
        gqa gqaVar = z84Var.b;
        ArrayList arrayList = z84Var.a;
        if (i != -1) {
            this.m0 = new d94(new xl8(arrayList, gqaVar), z84Var.c, z84Var.d);
        }
        g47 g47Var = this.I;
        ArrayList arrayList2 = g47Var.c;
        g47Var.f(0, arrayList2.size());
        u(g47Var.a(arrayList2.size(), arrayList, gqaVar), false);
    }

    public final void g(int i) {
        bg9[] bg9VarArr = this.a;
        int c = bg9VarArr[i].c();
        bg9 bg9Var = bg9VarArr[i];
        th0 th0Var = bg9Var.a;
        fe3 fe3Var = this.y;
        bg9Var.a(th0Var, fe3Var);
        th0 th0Var2 = bg9Var.c;
        if (th0Var2 != null) {
            byte b = bg9Var.d;
            boolean z = true;
            if (b != 5 && b != 1 && b != 3) {
                z = false;
            }
            bg9Var.a(th0Var2, fe3Var);
            bg9Var.l(false);
            if (z) {
                th0 th0Var3 = bg9Var.a;
                th0Var2.getClass();
                th0Var2.d(17, th0Var3);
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
        xx6 e;
        wx6 wx6Var;
        long j6;
        int i3;
        wx6 d;
        wx6 d2;
        byte b2;
        bg9[] bg9VarArr;
        yx6 yx6Var;
        boolean z8;
        wx6 wx6Var2;
        wx6 wx6Var3;
        int i4;
        wx6 a;
        boolean z9;
        byte b3;
        int i5;
        int i6;
        int i7;
        boolean z10;
        wx6[] wx6VarArr;
        byte b4;
        wx6 wx6Var4;
        byte b5;
        byte b6;
        wx6 c;
        wx6 wx6Var5;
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
            yx6 yx6Var2 = this.H;
            wx6 wx6Var6 = yx6Var2.l;
            if (wx6Var6 == null || (!wx6Var6.g.i && wx6Var6.g() && yx6Var2.l.g.e != -9223372036854775807L && yx6Var2.n < 100)) {
                yx6 yx6Var3 = this.H;
                long j8 = this.n0;
                tk8 tk8Var4 = this.Y;
                j5 = -9223372036854775807L;
                wx6 wx6Var7 = yx6Var3.l;
                if (wx6Var7 == null) {
                    j = uptimeMillis;
                    e = yx6Var3.h(tk8Var4.a, tk8Var4.b, tk8Var4.c, tk8Var4.s, -9223372036854775807L);
                } else {
                    j = uptimeMillis;
                    e = yx6Var3.e(tk8Var4.a, wx6Var7, j8);
                }
                if (e != null) {
                    yx6 yx6Var4 = this.H;
                    wx6 wx6Var8 = yx6Var4.l;
                    long j9 = wx6Var8 == null ? 1000000000000L : (wx6Var8.p + wx6Var8.g.e) - e.b;
                    int i10 = 0;
                    while (true) {
                        if (i10 >= yx6Var4.q.size()) {
                            wx6Var = null;
                            break;
                        }
                        xx6 xx6Var = ((wx6) yx6Var4.q.get(i10)).g;
                        long j10 = xx6Var.e;
                        long j11 = e.e;
                        if ((j10 == -9223372036854775807L || j10 == j11) && xx6Var.b == e.b && xx6Var.a.equals(e.a)) {
                            wx6Var = (wx6) yx6Var4.q.remove(i10);
                            break;
                        }
                        i10++;
                    }
                    if (wx6Var == null) {
                        e94 e94Var = (e94) yx6Var4.e.b;
                        th0[] th0VarArr = e94Var.b;
                        mf3 mf3Var = e94Var.d;
                        ee3 ee3Var = e94Var.f;
                        ol8 ol8Var = e94Var.L;
                        ee3Var.getClass();
                        p17 p17Var = new p17(ee3Var, ol8Var);
                        g47 g47Var = e94Var.I;
                        b8c b8cVar2 = e94Var.e;
                        e94Var.t0.getClass();
                        wx6Var = new wx6(th0VarArr, j9, mf3Var, p17Var, g47Var, e, b8cVar2);
                    } else {
                        wx6Var.g = e;
                        wx6Var.p = j9;
                    }
                    wx6 wx6Var9 = yx6Var4.l;
                    if (wx6Var9 == null) {
                        yx6Var4.i = wx6Var;
                        Arrays.fill(yx6Var4.j, wx6Var);
                        Arrays.fill(yx6Var4.k, wx6Var);
                    } else if (wx6Var != wx6Var9.m) {
                        wx6Var9.b();
                        wx6Var9.m = wx6Var;
                        wx6Var9.c();
                    }
                    yx6Var4.o = null;
                    yx6Var4.l = wx6Var;
                    yx6Var4.n++;
                    yx6Var4.q();
                    if (!wx6Var.d) {
                        long j12 = e.b;
                        wx6Var.d = true;
                        wx6Var.a.o(this, j12);
                    } else if (wx6Var.e) {
                        this.h.c(8, wx6Var.a).b();
                    }
                    if (this.H.i == wx6Var) {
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
            yx6 yx6Var5 = this.H;
            long j13 = 10000000;
            if (!this.c0 && this.P && !this.v0 && !e() && (c = yx6Var5.c()) != null && c == yx6Var5.d() && (wx6Var5 = c.m) != null && (z11 = wx6Var5.e)) {
                v2f.p(z11);
                if (((long) ((wx6Var5.e() - this.n0) / this.y.i().a)) > 10000000) {
                    j6 = 10000000;
                    i3 = 0;
                } else {
                    int i11 = 0;
                    while (true) {
                        wx6[] wx6VarArr2 = yx6Var5.k;
                        if (i11 >= wx6VarArr2.length) {
                            break;
                        }
                        wx6 wx6Var10 = wx6VarArr2[i11];
                        wx6Var10.getClass();
                        wx6VarArr2[i11] = wx6Var10.m;
                        yx6Var5.q();
                        i11++;
                    }
                    bg9[] bg9VarArr2 = this.a;
                    i9 = 0;
                    wx6 c2 = yx6Var5.c();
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
                                    v2f.p(!bg9Var2.g());
                                    if (bg9.k(bg9Var2.a)) {
                                        bg9Var2.d = (byte) 4;
                                    } else {
                                        th0 th0Var = bg9Var2.c;
                                        if (th0Var != null && th0Var.n != 0) {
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
                                yx6Var5.s(c2);
                                s(z14);
                                C();
                                i3 = z14;
                            }
                        }
                    }
                }
                boolean z15 = this.P;
                bg9[] bg9VarArr3 = this.a;
                yx6 yx6Var6 = this.H;
                d = yx6Var6.d();
                if (d != null) {
                    if (d.m != null && !this.c0) {
                        wx6 d3 = yx6Var6.d();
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
                                } else if (!e() || yx6Var6.c() != yx6Var6.d()) {
                                    wx6 wx6Var11 = d.m;
                                    if (wx6Var11.e || this.n0 >= wx6Var11.e()) {
                                        boolean z16 = d.m.e;
                                        if (z16) {
                                            v2f.p(z16);
                                        }
                                        b8c b8cVar4 = d.o;
                                        int i13 = i3;
                                        while (true) {
                                            wx6VarArr = yx6Var6.j;
                                            if (i13 >= wx6VarArr.length) {
                                                break;
                                            }
                                            wx6[] wx6VarArr3 = yx6Var6.k;
                                            wx6 wx6Var12 = wx6VarArr3[i13];
                                            wx6 wx6Var13 = wx6VarArr[i13];
                                            if (wx6Var12 == wx6Var13) {
                                                wx6Var13.getClass();
                                                wx6VarArr3[i13] = wx6Var13.m;
                                            }
                                            wx6 wx6Var14 = wx6VarArr[i13];
                                            wx6Var14.getClass();
                                            wx6VarArr[i13] = wx6Var14.m;
                                            yx6Var6.q();
                                            wx6VarArr[i13].getClass();
                                            i13++;
                                        }
                                        wx6 wx6Var15 = wx6VarArr[i3];
                                        wx6Var15.getClass();
                                        b8c b8cVar5 = wx6Var15.o;
                                        wxb wxbVar = this.Y.a;
                                        long j14 = j5;
                                        C0(wxbVar, wx6Var15.g.a, wxbVar, d.g.a, -9223372036854775807L, false);
                                        if (wx6Var15.e && ((z15 && this.u0 != j14) || wx6Var15.a.n() != j14)) {
                                            this.u0 = j14;
                                            boolean z17 = z15 && !this.v0;
                                            if (z17) {
                                                int i14 = 0;
                                                while (true) {
                                                    if (i14 >= bg9VarArr3.length) {
                                                        break;
                                                    }
                                                    boolean q = b8cVar5.q(i14);
                                                    g94[] g94VarArr = (g94[]) b8cVar5.d;
                                                    if (q && bg9VarArr3[i14].a.b != -2 && !jk7.a(g94VarArr[i14].n().t, g94VarArr[i14].n().l) && !bg9VarArr3[i14].g()) {
                                                        z17 = false;
                                                        break;
                                                    }
                                                    i14++;
                                                }
                                            }
                                            if (!z17) {
                                                long e2 = wx6Var15.e();
                                                int length2 = bg9VarArr3.length;
                                                int i15 = 0;
                                                while (i15 < length2) {
                                                    bg9 bg9Var4 = bg9VarArr3[i15];
                                                    th0 th0Var2 = bg9Var4.c;
                                                    th0 th0Var3 = bg9Var4.a;
                                                    if (bg9.k(th0Var3) && (b6 = bg9Var4.d) != 5 && b6 != 2) {
                                                        bg9.o(th0Var3, e2);
                                                    }
                                                    if (th0Var2 == null || th0Var2.n == 0 || (b5 = bg9Var4.d) == 4 || b5 == 3) {
                                                        wx6Var4 = wx6Var15;
                                                    } else {
                                                        wx6Var4 = wx6Var15;
                                                        bg9.o(th0Var2, e2);
                                                    }
                                                    i15++;
                                                    wx6Var15 = wx6Var4;
                                                }
                                                wx6 wx6Var16 = wx6Var15;
                                                if (!wx6Var16.g()) {
                                                    yx6Var6.s(wx6Var16);
                                                    s(false);
                                                    C();
                                                }
                                            }
                                        }
                                        for (bg9 bg9Var5 : bg9VarArr3) {
                                            long e3 = wx6Var15.e();
                                            th0 th0Var4 = bg9Var5.a;
                                            int i16 = bg9Var5.b;
                                            boolean q2 = b8cVar4.q(i16);
                                            boolean q3 = b8cVar5.q(i16);
                                            th0 th0Var5 = bg9Var5.c;
                                            if (th0Var5 == null || (b4 = bg9Var5.d) == 4 || b4 == 3 || (b4 == 0 && bg9.k(th0Var4))) {
                                                th0Var5 = th0Var4;
                                            }
                                            if (q2 && !th0Var5.E) {
                                                boolean z18 = th0Var4.b == -2;
                                                ag9 ag9Var = ((ag9[]) b8cVar4.c)[i16];
                                                ag9 ag9Var2 = ((ag9[]) b8cVar5.c)[i16];
                                                if (!q3 || !Objects.equals(ag9Var2, ag9Var) || z18 || bg9Var5.g()) {
                                                    bg9.o(th0Var5, e3);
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
                                th0 d4 = bg9Var6.d(d);
                                d4.getClass();
                                if (d4.m()) {
                                    long j15 = d.g.e;
                                    long j16 = (j15 == j5 || j15 == Long.MIN_VALUE) ? j5 : j15 + d.p;
                                    th0 d5 = bg9Var6.d(d);
                                    d5.getClass();
                                    bg9.o(d5, j16);
                                }
                            }
                        }
                    }
                }
                yx6 yx6Var7 = this.H;
                d2 = yx6Var7.d();
                if (d2 != null && yx6Var7.i != d2) {
                    for (i7 = 0; i7 < this.a.length; i7++) {
                        if (!d2.h[i7]) {
                            wx6 d6 = yx6Var7.d();
                            b8c b8cVar6 = d6.o;
                            bg9[] bg9VarArr5 = this.a;
                            boolean z19 = true;
                            for (bg9 bg9Var7 : bg9VarArr5) {
                                int c3 = bg9Var7.c();
                                fe3 fe3Var = this.y;
                                int m = bg9Var7.m(bg9Var7.a, d6, b8cVar6, fe3Var);
                                int m2 = bg9Var7.m(bg9Var7.c, d6, b8cVar6, fe3Var);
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
                                a0(yx6Var7.d());
                            }
                            bg9VarArr = this.a;
                            yx6Var = this.H;
                            z8 = false;
                            loop9: while (s0() && !this.c0 && (wx6Var2 = yx6Var.i) != null && (wx6Var3 = wx6Var2.m) != null && this.n0 >= wx6Var3.e()) {
                                for (i4 = 0; i4 < this.a.length; i4++) {
                                    if (!wx6Var3.h[i4]) {
                                        break loop9;
                                    }
                                }
                                if (z8) {
                                    E(-1);
                                }
                                this.v0 = false;
                                a = yx6Var.a();
                                a.getClass();
                                if (this.Y.b.a.equals(a.g.a.a)) {
                                    t37 t37Var = this.Y.b;
                                    if (t37Var.b == -1) {
                                        t37 t37Var2 = a.g.a;
                                        if (t37Var2.b == -1 && t37Var.e != t37Var2.e) {
                                            z9 = true;
                                            xx6 xx6Var2 = a.g;
                                            t37 t37Var3 = xx6Var2.a;
                                            boolean z20 = z9;
                                            long j17 = xx6Var2.b;
                                            b3 = b2;
                                            this.Y = x(t37Var3, j17, xx6Var2.d, j17, !z20, 0);
                                            P();
                                            B0();
                                            for (i5 = 0; i5 < bg9VarArr.length; i5++) {
                                                if ((!this.P ? false : this.a[i5].g()) && a == yx6Var.k[i5]) {
                                                    bg9 bg9Var8 = bg9VarArr[i5];
                                                    byte b7 = bg9Var8.d;
                                                    if (b7 == 4 || b7 == 5) {
                                                        boolean z21 = b7 == 5;
                                                        th0 th0Var6 = bg9Var8.a;
                                                        th0 th0Var7 = bg9Var8.c;
                                                        if (z21) {
                                                            th0Var7.getClass();
                                                            th0Var7.d(17, th0Var6);
                                                        } else {
                                                            th0Var7.getClass();
                                                            th0Var6.d(17, th0Var7);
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
                                            b8c b8cVar7 = yx6Var.i.o;
                                            for (i6 = 0; i6 < bg9VarArr.length; i6++) {
                                                if (b8cVar7.q(i6)) {
                                                    bg9 bg9Var9 = bg9VarArr[i6];
                                                    th0 th0Var8 = bg9Var9.c;
                                                    th0 th0Var9 = bg9Var9.a;
                                                    if (bg9.k(th0Var9)) {
                                                        th0Var9.f();
                                                    } else if (th0Var8 != null && th0Var8.n != 0) {
                                                        th0Var8.f();
                                                    }
                                                }
                                            }
                                            b2 = b3;
                                            z8 = true;
                                        }
                                    }
                                }
                                z9 = false;
                                xx6 xx6Var22 = a.g;
                                t37 t37Var32 = xx6Var22.a;
                                boolean z202 = z9;
                                long j172 = xx6Var22.b;
                                b3 = b2;
                                this.Y = x(t37Var32, j172, xx6Var22.d, j172, !z202, 0);
                                P();
                                B0();
                                while (i5 < bg9VarArr.length) {
                                }
                                if (this.Y.e == b3) {
                                }
                                b8c b8cVar72 = yx6Var.i.o;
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
                yx6Var = this.H;
                z8 = false;
                loop9: while (s0()) {
                    while (i4 < this.a.length) {
                    }
                    if (z8) {
                    }
                    this.v0 = false;
                    a = yx6Var.a();
                    a.getClass();
                    if (this.Y.b.a.equals(a.g.a.a)) {
                    }
                    z9 = false;
                    xx6 xx6Var222 = a.g;
                    t37 t37Var322 = xx6Var222.a;
                    boolean z2022 = z9;
                    long j1722 = xx6Var222.b;
                    b3 = b2;
                    this.Y = x(t37Var322, j1722, xx6Var222.d, j1722, !z2022, 0);
                    P();
                    B0();
                    while (i5 < bg9VarArr.length) {
                    }
                    if (this.Y.e == b3) {
                    }
                    b8c b8cVar722 = yx6Var.i.o;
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
            yx6 yx6Var62 = this.H;
            d = yx6Var62.d();
            if (d != null) {
            }
            yx6 yx6Var72 = this.H;
            d2 = yx6Var72.d();
            if (d2 != null) {
                while (i7 < this.a.length) {
                }
            }
            b2 = 3;
            bg9VarArr = this.a;
            yx6Var = this.H;
            z8 = false;
            loop9: while (s0()) {
            }
            i = 5;
            this.t0.getClass();
        }
        wx6 wx6Var17 = this.H.i;
        long j18 = j;
        if (wx6Var17 == null) {
            U(j18);
            return;
        }
        Trace.beginSection("doSomeWork");
        B0();
        if (wx6Var17.e) {
            this.F.getClass();
            this.o0 = hic.T(SystemClock.elapsedRealtime());
            wx6Var17.a.l(this.Y.s - this.x);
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
                    th0 th0Var10 = bg9Var10.c;
                    th0 th0Var11 = bg9Var10.a;
                    if (bg9.k(th0Var11)) {
                        th0Var11.B(j19, j20);
                    }
                    if (th0Var10 != null && th0Var10.n != 0) {
                        th0Var10.B(j19, j20);
                    }
                    boolean z23 = z2 && bg9Var10.f();
                    boolean z24 = (this.V && bg9Var10.j() && ((b = bg9Var10.a.b) == 2 || b == 4) && !bg9Var10.f()) ? true : z22;
                    th0 d7 = bg9Var10.d(wx6Var17);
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
            wx6Var17.a.j();
            z = true;
            z2 = true;
        }
        long j21 = wx6Var17.g.e;
        if (z2 && wx6Var17.e) {
            j2 = -9223372036854775807L;
            if (j21 == -9223372036854775807L || j21 <= this.Y.s) {
                z3 = true;
                if (z3 && this.c0) {
                    this.c0 = false;
                    int i19 = this.Y.n;
                    this.Z.a(0);
                    A0(this.Q.c(this.Y.e, false), i19, i, false);
                }
                if (z3 || !wx6Var17.g.i) {
                    tk8Var = this.Y;
                    if (tk8Var.e != 2) {
                        yx6 yx6Var8 = this.H;
                        if (this.l0 == 0) {
                            z6 = B();
                            j3 = j2;
                        } else {
                            if (z) {
                                if (tk8Var.g) {
                                    wx6 wx6Var18 = yx6Var8.i;
                                    long j22 = t0(tk8Var.a, wx6Var18.g.a) ? this.J.h : j2;
                                    wx6 wx6Var19 = yx6Var8.l;
                                    boolean z26 = wx6Var19.g() && wx6Var19.g.i;
                                    boolean z27 = wx6Var19.g.a.c() && !wx6Var19.e;
                                    if (!z26 && !z27) {
                                        long n = n(wx6Var19.d());
                                        ee3 ee3Var2 = this.f;
                                        ol8 ol8Var2 = this.L;
                                        wxb wxbVar2 = this.Y.a;
                                        t37 t37Var4 = wx6Var18.g.a;
                                        float f = this.y.i().a;
                                        j3 = j2;
                                        boolean z28 = this.Y.l;
                                        boolean z29 = this.d0;
                                        ee3Var2.getClass();
                                        long j23 = j22;
                                        yw6 yw6Var = wxbVar2.m(wxbVar2.g(t37Var4.a, ee3Var2.b).c, ee3Var2.a, 0L).b.b;
                                        if (yw6Var != null) {
                                            String scheme = yw6Var.a.getScheme();
                                            if (TextUtils.isEmpty(scheme) || ee3.q.contains(scheme)) {
                                                z5 = true;
                                                long H = hic.H(n, f);
                                                j4 = !z29 ? z5 ? ee3Var2.k : ee3Var2.j : z5 ? ee3Var2.i : ee3Var2.h;
                                                if (j23 != j3) {
                                                    j4 = Math.min(j23 / 2, j4);
                                                }
                                                if (j4 > 0 && H < j4) {
                                                    if (!(!z5 ? ee3Var2.l : false)) {
                                                        int b8 = ee3Var2.b(ol8Var2);
                                                        de3 de3Var = (de3) ee3Var2.o.get(ol8Var2);
                                                        de3Var.getClass();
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
                                            if (!(!z5 ? ee3Var2.l : false)) {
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
                                fe3 fe3Var2 = this.y;
                                z4 = true;
                                fe3Var2.b = true;
                                ((qg2) fe3Var2.c).b();
                                u0();
                                if (this.Y.e == 2) {
                                    int i20 = 0;
                                    while (true) {
                                        bg9[] bg9VarArr7 = this.a;
                                        if (i20 >= bg9VarArr7.length) {
                                            break;
                                        }
                                        if (bg9VarArr7[i20].i(wx6Var17)) {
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
                            for (wx6 wx6Var20 = this.H.i; wx6Var20 != null; wx6Var20 = wx6Var20.m) {
                                for (g94 g94Var : (g94[]) wx6Var20.o.d) {
                                    if (g94Var != null) {
                                        g94Var.t();
                                    }
                                }
                            }
                            ce3 ce3Var = this.J;
                            long j25 = ce3Var.h;
                            if (j25 != j3) {
                                long j26 = j25 + ce3Var.b;
                                ce3Var.h = j26;
                                long j27 = ce3Var.g;
                                if (j27 != j3 && j26 > j27) {
                                    ce3Var.h = j27;
                                }
                                ce3Var.l = j3;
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
        fe3 fe3Var = this.y;
        fe3Var.c(uk8Var);
        uk8 i = fe3Var.i();
        w(i, i.a, true, true);
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        tmb tmbVar;
        int i;
        wx6 wx6Var;
        t37 t37Var;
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
                    W((d94) message.obj);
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
                    K((kt2) message.obj);
                    return true;
                case 8:
                    v((vx6) message.obj);
                    break;
                case 9:
                    q((vx6) message.obj);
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
                    d0(message.arg1 != 0, (kt2) message.obj);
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
                    f0((z84) message.obj);
                    break;
                case 18:
                    c((z84) message.obj, message.arg1);
                    break;
                case 19:
                    I((a94) message.obj);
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
                    i0((i84) message.obj);
                    break;
                case 29:
                    J();
                    break;
                case es7.S /* 30 */:
                    Pair pair = (Pair) message.obj;
                    q0(pair.first, (kt2) pair.second);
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
                    p0((ukc) message.obj);
                    break;
                case 36:
                    k0(((Boolean) message.obj).booleanValue());
                    break;
                case 37:
                    this.V = false;
                    d94 d94Var = this.W;
                    if (d94Var != null) {
                        W(d94Var);
                        this.W = null;
                        break;
                    }
                    break;
                case 38:
                    l0((p0a) message.obj);
                    break;
                case 39:
                    e0((x84) message.obj);
                    break;
                case 40:
                    c0(message.arg1);
                    break;
                default:
                    return false;
            }
        } catch (g38 e) {
            boolean z2 = e.a;
            byte b = e.b;
            if (b == 1) {
                i2 = z2 ? 3001 : 3003;
            } else {
                if (b == 4) {
                    i2 = z2 ? 3002 : 3004;
                }
                r(e, r3);
            }
            r3 = i2;
            r(e, r3);
        } catch (g84 e2) {
            e = e2;
            byte b2 = e.d;
            yx6 yx6Var = this.H;
            if (b2 == 1 && e.r == null) {
                bg9 bg9Var = this.a[e.f];
                wx6 wx6Var2 = yx6Var.i;
                while (true) {
                    if (wx6Var2 == null) {
                        wx6Var2 = yx6Var.d();
                        break;
                    }
                    if (bg9Var.i(wx6Var2)) {
                        break;
                    }
                    wx6Var2 = wx6Var2.m;
                }
                if (wx6Var2 != null) {
                    e = e.a(wx6Var2.g.a);
                }
            }
            int i4 = e.f;
            byte b3 = e.d;
            tmb tmbVar2 = this.h;
            if (b3 == 1 && (t37Var = e.r) != null && A(i4, t37Var)) {
                this.v0 = true;
                f();
                wx6 k = yx6Var.k(i4);
                wx6 wx6Var3 = yx6Var.i;
                if (wx6Var3 != k) {
                    while (wx6Var3 != null) {
                        wx6 wx6Var4 = wx6Var3.m;
                        if (wx6Var4 == k) {
                            break;
                        }
                        wx6Var3 = wx6Var4;
                    }
                }
                yx6Var.s(wx6Var3);
                if (this.Y.e != 4) {
                    C();
                    tmbVar2.h(2);
                }
            } else {
                g84 g84Var = this.r0;
                if (g84Var != null) {
                    g84Var.addSuppressed(e);
                    e = this.r0;
                }
                if (e.d != 1 || yx6Var.i == yx6Var.f()) {
                    tmbVar = tmbVar2;
                } else {
                    wx6 wx6Var5 = yx6Var.i;
                    while (true) {
                        if (wx6Var5 == null) {
                            wx6Var5 = yx6Var.d();
                            break;
                        }
                        if (wx6Var5.g.a.equals(e.r)) {
                            break;
                        }
                        wx6Var5 = wx6Var5.m;
                    }
                    while (true) {
                        wx6Var = yx6Var.i;
                        if (wx6Var == wx6Var5) {
                            break;
                        }
                        yx6Var.a();
                    }
                    v2f.k(wx6Var);
                    E(message.what);
                    xx6 xx6Var = wx6Var.g;
                    t37 t37Var2 = xx6Var.a;
                    long j = xx6Var.b;
                    tmbVar = tmbVar2;
                    this.Y = x(t37Var2, j, xx6Var.d, j, true, 0);
                }
                if (e.s && (this.r0 == null || (i = e.a) == 5004 || i == 5003)) {
                    amd.g("ExoPlayerImplInternal", "Recoverable renderer error", e);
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
                    amd.d("ExoPlayerImplInternal", "Playback error", e);
                    v0(true, false);
                    this.Y = this.Y.f(e);
                }
            }
        } catch (ii0 e3) {
            r(e3, 1002);
        } catch (RuntimeException e4) {
            g84 g84Var2 = new g84(2, e4, ((e4 instanceof IllegalStateException) || (e4 instanceof IllegalArgumentException)) ? 1004 : 1000);
            amd.d("ExoPlayerImplInternal", "Playback error", g84Var2);
            v0(true, false);
            this.Y = this.Y.f(g84Var2);
        } catch (k93 e5) {
            r(e5, e5.a);
        } catch (kt3 e6) {
            r(e6, e6.a);
        } catch (IOException e7) {
            r(e7, 2000);
        }
        E(message.what);
        return true;
    }

    public final void i(wx6 wx6Var, int i, boolean z, long j) {
        bg9 bg9Var = this.a[i];
        boolean j2 = bg9Var.j();
        th0 th0Var = bg9Var.a;
        if (j2) {
            return;
        }
        boolean z2 = wx6Var == this.H.i;
        b8c b8cVar = wx6Var.o;
        ag9 ag9Var = ((ag9[]) b8cVar.c)[i];
        g94 g94Var = ((g94[]) b8cVar.d)[i];
        boolean z3 = s0() && this.Y.e == 3;
        boolean z4 = !z && z3;
        this.l0++;
        ky9 ky9Var = wx6Var.c[i];
        long j3 = wx6Var.p;
        t37 t37Var = wx6Var.g.a;
        th0 th0Var2 = bg9Var.c;
        int length = g94Var != null ? g94Var.length() : 0;
        er4[] er4VarArr = new er4[length];
        for (int i2 = 0; i2 < length; i2++) {
            g94Var.getClass();
            er4VarArr[i2] = g94Var.i(i2);
        }
        byte b = bg9Var.d;
        fe3 fe3Var = this.y;
        if (b == 0 || b == 2 || b == 5) {
            bg9Var.e = true;
            v2f.p(th0Var.n == 0);
            th0Var.d = ag9Var;
            th0Var.H = t37Var;
            th0Var.n = (byte) 1;
            th0Var.r(z4, z2);
            th0Var.C(er4VarArr, ky9Var, j, j3, t37Var);
            th0Var.D(j, z4, true);
            fe3Var.f(th0Var);
        } else {
            bg9Var.f = true;
            th0Var2.getClass();
            v2f.p(th0Var2.n == 0);
            th0Var2.d = ag9Var;
            th0Var2.H = t37Var;
            th0Var2.n = (byte) 1;
            th0Var2.r(z4, z2);
            th0Var2.C(er4VarArr, ky9Var, j, j3, t37Var);
            th0Var2.D(j, z4, true);
            fe3Var.f(th0Var2);
        }
        y84 y84Var = new y84(this);
        th0 d = bg9Var.d(wx6Var);
        d.getClass();
        d.d(11, y84Var);
        if (z3 && z2) {
            bg9Var.p();
        }
    }

    public final void i0(i84 i84Var) {
        this.t0 = i84Var;
        wxb wxbVar = this.Y.a;
        yx6 yx6Var = this.H;
        yx6Var.getClass();
        i84Var.getClass();
        if (yx6Var.q.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < yx6Var.q.size(); i++) {
            ((wx6) yx6Var.q.get(i)).i();
        }
        yx6Var.q = arrayList;
        yx6Var.m = null;
        yx6Var.p();
    }

    public final void j(long j, boolean[] zArr) {
        bg9[] bg9VarArr;
        e94 e94Var;
        long j2;
        v2f.p(!z());
        wx6 d = this.H.d();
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
                e94Var = this;
                j2 = j;
            } else {
                e94Var = this;
                j2 = j;
                e94Var.i(d, i2, zArr[i2], j2);
            }
            i2++;
            this = e94Var;
            j = j2;
        }
    }

    public final void j0(int i) {
        this.g0 = i;
        wxb wxbVar = this.Y.a;
        yx6 yx6Var = this.H;
        yx6Var.g = i;
        int w = yx6Var.w(wxbVar);
        if ((w & 1) != 0) {
            V(true);
        } else if ((w & 2) != 0) {
            f();
        }
        s(false);
    }

    public final long k(wxb wxbVar, Object obj, long j) {
        txb txbVar = this.w;
        int i = wxbVar.g(obj, txbVar).c;
        vxb vxbVar = this.s;
        wxbVar.n(i, vxbVar);
        if (vxbVar.e != -9223372036854775807L && vxbVar.a() && vxbVar.h) {
            return hic.T(hic.E(vxbVar.f) - vxbVar.e) - (j + txbVar.e);
        }
        return -9223372036854775807L;
    }

    public final void k0(boolean z) {
        if (!z) {
            d94 d94Var = this.W;
            tmb tmbVar = this.h;
            if (d94Var != null && this.V && !tmbVar.a.hasMessages(37)) {
                this.X++;
            }
            int i = this.X;
            if (i > 0) {
                this.O.e(new fn3((Object) this, i, (byte) 7));
            }
            this.X = 0;
            this.V = false;
            tmbVar.g(37);
            d94 d94Var2 = this.W;
            if (d94Var2 != null) {
                W(d94Var2);
                this.W = null;
                this.V = false;
            }
        }
        this.U = z;
        d();
    }

    public final Pair l(wxb wxbVar) {
        long j = 0;
        if (wxbVar.p()) {
            return Pair.create(tk8.u, 0L);
        }
        int a = wxbVar.a(this.h0);
        Pair i = wxbVar.i(this.s, this.w, a, -9223372036854775807L);
        t37 u = this.H.u(this.Y, wxbVar, i.first, 0L, true, false);
        long longValue = ((Long) i.second).longValue();
        if (u.c()) {
            Object obj = u.a;
            txb txbVar = this.w;
            wxbVar.g(obj, txbVar);
            if (u.c == txbVar.e(u.b)) {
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

    public final long m(wx6 wx6Var, int i) {
        if (wx6Var == null) {
            return 0L;
        }
        if (wx6Var.e) {
            bg9[] bg9VarArr = this.a;
            if (bg9VarArr[i].i(wx6Var)) {
                th0 d = bg9VarArr[i].d(wx6Var);
                Objects.requireNonNull(d);
                return d.y;
            }
        }
        return wx6Var.p;
    }

    public final void m0(boolean z) {
        this.h0 = z;
        wxb wxbVar = this.Y.a;
        yx6 yx6Var = this.H;
        yx6Var.h = z;
        int w = yx6Var.w(wxbVar);
        if ((w & 1) != 0) {
            V(true);
        } else if ((w & 2) != 0) {
            f();
        }
        s(false);
    }

    public final long n(long j) {
        wx6 wx6Var = this.H.l;
        if (wx6Var == null) {
            return 0L;
        }
        return Math.max(0L, j - (this.n0 - wx6Var.p));
    }

    public final void n0(gqa gqaVar) {
        this.Z.a(1);
        g47 g47Var = this.I;
        int size = g47Var.c.size();
        if (gqaVar.c() != size) {
            gqaVar = gqaVar.a().b(0, size);
        }
        g47Var.k = gqaVar;
        u(g47Var.b(), false);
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
            th0 th0Var = bg9Var.a;
            byte b = th0Var.b;
            if (b == 2 || b == 4) {
                th0Var.d(7, ukcVar);
                th0 th0Var2 = bg9Var.c;
                if (th0Var2 != null) {
                    th0Var2.d(7, ukcVar);
                }
            }
        }
    }

    public final void q(vx6 vx6Var) {
        yx6 yx6Var = this.H;
        wx6 wx6Var = yx6Var.l;
        if (wx6Var != null && wx6Var.a == vx6Var) {
            yx6Var.r(this.n0);
            C();
            return;
        }
        wx6 wx6Var2 = yx6Var.m;
        if (wx6Var2 == null || wx6Var2.a != vx6Var) {
            return;
        }
        D();
    }

    public final void q0(Object obj, kt2 kt2Var) {
        for (bg9 bg9Var : this.a) {
            th0 th0Var = bg9Var.a;
            if (th0Var.b == 2) {
                byte b = bg9Var.d;
                if (b == 5 || b == 3 || b == 1) {
                    th0 th0Var2 = bg9Var.c;
                    th0Var2.getClass();
                    th0Var2.d(1, obj);
                } else {
                    th0Var.d(1, obj);
                }
            }
        }
        int i = this.Y.e;
        if (i == 3 || i == 2) {
            this.h.h(2);
        }
        if (kt2Var != null) {
            kt2Var.e();
        }
    }

    public final void r(IOException iOException, int i) {
        g84 g84Var = new g84(0, iOException, i);
        wx6 wx6Var = this.H.i;
        if (wx6Var != null) {
            g84Var = g84Var.a(wx6Var.g.a);
        }
        amd.d("ExoPlayerImplInternal", "Playback error", g84Var);
        v0(false, false);
        this.Y = this.Y.f(g84Var);
    }

    public final void r0(float f) {
        this.w0 = f;
        float f2 = f * this.Q.g;
        for (bg9 bg9Var : this.a) {
            th0 th0Var = bg9Var.a;
            if (th0Var.b == 1) {
                th0Var.d(2, Float.valueOf(f2));
                th0 th0Var2 = bg9Var.c;
                if (th0Var2 != null) {
                    th0Var2.d(2, Float.valueOf(f2));
                }
            }
        }
    }

    public final void s(boolean z) {
        wx6 wx6Var = this.H.l;
        t37 t37Var = wx6Var == null ? this.Y.b : wx6Var.g.a;
        boolean equals = this.Y.k.equals(t37Var);
        if (!equals) {
            this.Y = this.Y.c(t37Var);
        }
        tk8 tk8Var = this.Y;
        tk8Var.q = wx6Var == null ? tk8Var.s : wx6Var.d();
        tk8 tk8Var2 = this.Y;
        tk8Var2.r = n(tk8Var2.q);
        if ((!equals || z) && wx6Var != null && wx6Var.e) {
            y0(wx6Var.g.a, wx6Var.o);
        }
    }

    public final boolean s0() {
        tk8 tk8Var = this.Y;
        return tk8Var.l && tk8Var.n == 0;
    }

    @Override // uda
    public final void t(vda vdaVar) {
        this.h.c(9, (vx6) vdaVar).b();
    }

    public final boolean t0(wxb wxbVar, t37 t37Var) {
        if (t37Var.c() || wxbVar.p()) {
            return false;
        }
        int i = wxbVar.g(t37Var.a, this.w).c;
        vxb vxbVar = this.s;
        wxbVar.n(i, vxbVar);
        return vxbVar.a() && vxbVar.h && vxbVar.e != -9223372036854775807L;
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
    public final void u(wxb wxbVar, boolean z) {
        yx6 yx6Var;
        boolean z2;
        t37 t37Var;
        long j;
        wxb wxbVar2;
        vxb vxbVar;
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
        txb txbVar;
        boolean z7;
        yx6 yx6Var2;
        long j4;
        wxb wxbVar3;
        long j5;
        long j6;
        int i4;
        wxb wxbVar4;
        c94 c94Var;
        int i5;
        long longValue;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        wxb wxbVar5;
        t37 t37Var2;
        bg9[] bg9VarArr;
        yx6 yx6Var3;
        boolean z12;
        long j7;
        long j8;
        tk8 tk8Var2 = this.Y;
        d94 d94Var = this.m0;
        yx6 yx6Var4 = this.H;
        int i6 = this.g0;
        boolean z13 = this.h0;
        vxb vxbVar2 = this.s;
        txb txbVar2 = this.w;
        boolean z14 = this.R;
        if (wxbVar.p()) {
            t37 t37Var3 = tk8.u;
            boolean z15 = (t37Var3.equals(tk8Var2.b) && tk8Var2.s == 0) ? false : true;
            wxbVar3 = wxbVar;
            c94Var = new c94(t37Var3, 0L, -9223372036854775807L, false, true, false, z15, z15 && z && !tk8Var2.a.p() && !tk8Var2.a.g(tk8Var2.b.a, txbVar2).f, 4);
        } else {
            t37 t37Var4 = tk8Var2.b;
            Object obj = t37Var4.a;
            wxb wxbVar6 = tk8Var2.a;
            if (wxbVar6.p() || wxbVar6.g(t37Var4.a, txbVar2).f) {
                yx6Var = yx6Var4;
                z2 = true;
            } else {
                yx6Var = yx6Var4;
                z2 = false;
            }
            long j9 = (tk8Var2.b.c() || z2) ? tk8Var2.c : tk8Var2.s;
            if (d94Var != null) {
                t37Var = t37Var4;
                j = 1;
                wxbVar2 = wxbVar;
                Pair S = S(wxbVar2, d94Var, true, i6, z13, vxbVar2, txbVar2);
                if (S == null) {
                    i = wxbVar2.a(z13);
                    longValue = j9;
                    z11 = true;
                    z10 = false;
                    z9 = false;
                } else {
                    long j10 = d94Var.c;
                    Object obj2 = S.first;
                    if (j10 == -9223372036854775807L) {
                        i = wxbVar2.g(obj2, txbVar2).c;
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
                vxbVar = vxbVar2;
                j2 = j11;
            } else {
                t37Var = t37Var4;
                j = 1;
                wxbVar2 = wxbVar;
                if (tk8Var2.a.p()) {
                    i = wxbVar2.a(z13);
                    vxbVar = vxbVar2;
                } else if (wxbVar2.b(obj) == -1) {
                    int T = T(vxbVar2, txbVar2, i6, z13, obj, tk8Var2.a, wxbVar2);
                    vxbVar = vxbVar2;
                    wxbVar2 = wxbVar2;
                    txbVar2 = txbVar2;
                    if (T == -1) {
                        i3 = wxbVar2.a(z13);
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
                    vxbVar = vxbVar2;
                    if (j9 == -9223372036854775807L) {
                        int i7 = wxbVar2.g(obj, txbVar2).c;
                        obj = obj;
                        i = i7;
                    } else if (z2) {
                        tk8Var2.a.g(t37Var.a, txbVar2);
                        if (tk8Var2.a.m(txbVar2.c, vxbVar, 0L).m == tk8Var2.a.b(t37Var.a)) {
                            Pair i8 = wxbVar2.i(vxbVar, txbVar2, wxbVar2.g(obj, txbVar2).c, j9 + txbVar2.e);
                            obj = i8.first;
                            j3 = ((Long) i8.second).longValue();
                        } else if (wxbVar2.g(obj, txbVar2).d != -9223372036854775807L) {
                            j3 = hic.j(j9, 0L, txbVar2.d - 1);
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
                Pair i9 = wxbVar2.i(vxbVar, txbVar2, i, -9223372036854775807L);
                obj = i9.first;
                j2 = ((Long) i9.second).longValue();
                tk8Var = tk8Var2;
                txbVar = txbVar2;
                z7 = z14;
                yx6Var2 = yx6Var;
                j4 = -9223372036854775807L;
            } else {
                tk8Var = tk8Var2;
                txbVar = txbVar2;
                z7 = z14;
                yx6Var2 = yx6Var;
                j4 = j2;
            }
            Object obj3 = obj;
            t37 u = yx6Var2.u(tk8Var, wxbVar, obj3, j2, z7, z2);
            tk8 tk8Var3 = tk8Var;
            wxbVar3 = wxbVar;
            int i10 = u.e;
            boolean z16 = i10 == i2 || ((i5 = t37Var.e) != i2 && i10 >= i5);
            boolean equals = t37Var.a.equals(obj3);
            boolean z17 = equals && !t37Var.c() && !u.c() && z16;
            if (!z2 && j9 == j4) {
                Object obj4 = t37Var.a;
                int i11 = t37Var.b;
                if (obj4.equals(u.a)) {
                    wxbVar3.g(u.a, txbVar);
                    if (t37Var.c()) {
                        txbVar.g(i11);
                    }
                    if (u.c()) {
                        txbVar.g(u.b);
                    }
                }
            }
            if (z17) {
                u = t37Var;
            }
            if (!u.c()) {
                if (equals && t37Var.c()) {
                    wxbVar3.g(obj3, txbVar).getClass();
                    ca a = ea.c.a(t37Var.b);
                    a.getClass();
                    long j12 = tk8Var3.c;
                    if (j12 == -9223372036854775807L || 0 > j12) {
                        int i12 = a.a;
                        int i13 = t37Var.c;
                        if (i12 > i13 && a.d[i13] == 2) {
                            long j13 = wxbVar3.g(obj3, txbVar).d;
                            j5 = j13 != -9223372036854775807L ? Math.min(j13 - j, j2) : j2;
                            j6 = j5;
                        }
                    }
                }
                j5 = j2;
                j6 = j4;
            } else if (u.equals(t37Var)) {
                j6 = j4;
                j5 = tk8Var3.s;
            } else {
                wxbVar3.g(u.a, txbVar);
                if (u.c == txbVar.e(u.b)) {
                    ea eaVar = ea.c;
                }
                j6 = j4;
                j5 = 0;
            }
            boolean z18 = (u.equals(tk8Var3.b) && j5 == tk8Var3.s) ? false : true;
            int i14 = wxbVar3.b(tk8Var3.b.a) == -1 ? 4 : 3;
            Object obj5 = u.a;
            Object obj6 = tk8Var3.b.a;
            boolean equals2 = obj5.equals(obj6);
            wxb wxbVar7 = obj6;
            if (equals2) {
                wxbVar7 = obj6;
                if (u.b != -1) {
                    wxbVar3.g(u.a, txbVar).getClass();
                    ca a2 = ea.c.a(u.b);
                    int i15 = u.c;
                    int[] iArr = a2.d;
                    if (i15 < iArr.length) {
                        int i16 = iArr[i15];
                        wxbVar7 = i15;
                    }
                    i4 = 0;
                    wxbVar4 = i15;
                    c94Var = new c94(u, j5, j6, z3, z4, z5, z18, (z18 || !z || tk8Var3.a.p() || tk8Var3.a.g(tk8Var3.b.a, txbVar).f) ? false : true, i4);
                }
            }
            i4 = i14;
            wxbVar4 = wxbVar7;
            c94Var = new c94(u, j5, j6, z3, z4, z5, z18, (z18 || !z || tk8Var3.a.p() || tk8Var3.a.g(tk8Var3.b.a, txbVar).f) ? false : true, i4);
        }
        t37 t37Var5 = c94Var.a;
        long j14 = c94Var.b;
        try {
            if (c94Var.e) {
                if (this.Y.e != 1) {
                    o0(4);
                }
                O(false, false, false, true);
            }
            bg9[] bg9VarArr2 = this.a;
            int length = bg9VarArr2.length;
            int i17 = 0;
            wxb wxbVar8 = wxbVar4;
            while (i17 < length) {
                bg9 bg9Var = bg9VarArr2[i17];
                th0 th0Var = bg9Var.a;
                boolean equals3 = th0Var.G.equals(wxbVar3);
                if (equals3 == 0) {
                    th0Var.G = wxbVar3;
                    th0Var.J();
                    th0Var.z();
                }
                th0 th0Var2 = bg9Var.c;
                if (th0Var2 != null && !th0Var2.G.equals(wxbVar3)) {
                    th0Var2.G = wxbVar3;
                    th0Var2.J();
                    th0Var2.z();
                }
                i17++;
                wxbVar8 = equals3;
            }
            try {
                if (c94Var.g) {
                    wxb wxbVar9 = wxbVar3;
                    if (!wxbVar9.p()) {
                        try {
                            for (wx6 wx6Var = this.H.i; wx6Var != null; wx6Var = wx6Var.m) {
                                if (wx6Var.g.a.equals(t37Var5)) {
                                    wx6Var.g = this.H.l(wxbVar9, wx6Var.g);
                                }
                            }
                            t37Var2 = t37Var5;
                            try {
                                j14 = X(t37Var2, j14, z(), c94Var.d);
                                tk8 tk8Var4 = this.Y;
                                t37 t37Var6 = t37Var2;
                                C0(wxbVar, t37Var6, tk8Var4.a, tk8Var4.b, !c94Var.f ? j14 : -9223372036854775807L, false);
                                if (!c94Var.g || c94Var.c != this.Y.c) {
                                    long j15 = c94Var.c;
                                    z12 = c94Var.h;
                                    if (z12) {
                                        j7 = this.Y.d;
                                        j8 = j14;
                                    } else {
                                        j8 = j14;
                                        j7 = j8;
                                    }
                                    this.Y = x(t37Var6, j8, j15, j7, z12, c94Var.i);
                                }
                                P();
                                R(wxbVar, this.Y.a);
                                this.Y = this.Y.j(wxbVar);
                                if (!wxbVar.p()) {
                                    this.m0 = null;
                                }
                                s(false);
                                this.h.h(2);
                            } catch (Throwable th) {
                                th = th;
                                j14 = j14;
                                wxbVar5 = wxbVar9;
                                tk8 tk8Var5 = this.Y;
                                wxb wxbVar10 = tk8Var5.a;
                                t37 t37Var7 = tk8Var5.b;
                                t37 t37Var8 = t37Var2;
                                C0(wxbVar5, t37Var8, wxbVar10, t37Var7, !c94Var.f ? j14 : -9223372036854775807L, false);
                                if (!c94Var.g) {
                                }
                                long j16 = c94Var.c;
                                boolean z19 = c94Var.h;
                                this.Y = x(t37Var8, j14, j16, !z19 ? j14 : this.Y.d, z19, c94Var.i);
                                P();
                                R(wxbVar5, this.Y.a);
                                this.Y = this.Y.j(wxbVar5);
                                if (!wxbVar5.p()) {
                                }
                                s(false);
                                this.h.h(2);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            t37Var2 = t37Var5;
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
                            yx6Var3 = this.H;
                            if (i19 >= length2) {
                                break;
                            }
                            jArr2[i19] = m(yx6Var3.k[i19], i19);
                            i19++;
                        }
                        int x = yx6Var3.x(wxbVar3, this.n0, jArr, jArr2);
                        if ((x & 1) != 0) {
                            V(false);
                        } else if ((x & 2) != 0) {
                            f();
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        wxbVar8 = wxbVar3;
                        wxbVar5 = wxbVar8;
                        t37Var2 = t37Var5;
                        tk8 tk8Var52 = this.Y;
                        wxb wxbVar102 = tk8Var52.a;
                        t37 t37Var72 = tk8Var52.b;
                        t37 t37Var82 = t37Var2;
                        C0(wxbVar5, t37Var82, wxbVar102, t37Var72, !c94Var.f ? j14 : -9223372036854775807L, false);
                        if (!c94Var.g || c94Var.c != this.Y.c) {
                            long j162 = c94Var.c;
                            boolean z192 = c94Var.h;
                            this.Y = x(t37Var82, j14, j162, !z192 ? j14 : this.Y.d, z192, c94Var.i);
                        }
                        P();
                        R(wxbVar5, this.Y.a);
                        this.Y = this.Y.j(wxbVar5);
                        if (!wxbVar5.p()) {
                            this.m0 = null;
                        }
                        s(false);
                        this.h.h(2);
                        throw th;
                    }
                }
                t37Var2 = t37Var5;
                tk8 tk8Var42 = this.Y;
                t37 t37Var62 = t37Var2;
                C0(wxbVar, t37Var62, tk8Var42.a, tk8Var42.b, !c94Var.f ? j14 : -9223372036854775807L, false);
                if (!c94Var.g) {
                }
                long j152 = c94Var.c;
                z12 = c94Var.h;
                if (z12) {
                }
                this.Y = x(t37Var62, j8, j152, j7, z12, c94Var.i);
                P();
                R(wxbVar, this.Y.a);
                this.Y = this.Y.j(wxbVar);
                if (!wxbVar.p()) {
                }
                s(false);
                this.h.h(2);
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Throwable th5) {
            th = th5;
            wxbVar5 = wxbVar3;
        }
    }

    public final void u0() {
        wx6 wx6Var = this.H.i;
        if (wx6Var == null) {
            return;
        }
        b8c b8cVar = wx6Var.o;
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

    public final void v(vx6 vx6Var) {
        wx6 wx6Var;
        e94 e94Var;
        yx6 yx6Var = this.H;
        wx6 wx6Var2 = yx6Var.l;
        fe3 fe3Var = this.y;
        if (wx6Var2 == null || wx6Var2.a != vx6Var) {
            int i = 0;
            while (true) {
                if (i >= yx6Var.q.size()) {
                    wx6Var = null;
                    break;
                }
                wx6Var = (wx6) yx6Var.q.get(i);
                if (wx6Var.a == vx6Var) {
                    break;
                } else {
                    i++;
                }
            }
            if (wx6Var != null) {
                v2f.p(!wx6Var.e);
                float f = fe3Var.i().a;
                tk8 tk8Var = this.Y;
                wx6Var.f(f, tk8Var.a, tk8Var.l);
                wx6 wx6Var3 = yx6Var.m;
                if (wx6Var3 == null || wx6Var3.a != vx6Var) {
                    return;
                }
                D();
                return;
            }
            return;
        }
        wx6Var2.getClass();
        if (!wx6Var2.e) {
            float f2 = fe3Var.i().a;
            tk8 tk8Var2 = this.Y;
            wx6Var2.f(f2, tk8Var2.a, tk8Var2.l);
        }
        y0(wx6Var2.g.a, wx6Var2.o);
        if (wx6Var2 == yx6Var.i) {
            Q(wx6Var2.g.b, true);
            v2f.p(!z());
            j(yx6Var.d().e(), new boolean[this.a.length]);
            a0(wx6Var2);
            tk8 tk8Var3 = this.Y;
            t37 t37Var = tk8Var3.b;
            long j = wx6Var2.g.b;
            e94Var = this;
            e94Var.Y = x(t37Var, j, tk8Var3.c, j, false, 5);
        } else {
            e94Var = this;
        }
        e94Var.C();
    }

    public final void v0(boolean z, boolean z2) {
        O(z || !this.i0, false, true, false);
        this.Z.a(z2 ? 1 : 0);
        ee3 ee3Var = this.f;
        ConcurrentHashMap concurrentHashMap = ee3Var.o;
        ol8 ol8Var = this.L;
        de3 de3Var = (de3) concurrentHashMap.get(ol8Var);
        if (de3Var != null) {
            int i = de3Var.a - 1;
            de3Var.a = i;
            if (i == 0) {
                concurrentHashMap.remove(ol8Var);
                ee3Var.d();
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
        wx6 wx6Var = this.H.i;
        while (true) {
            i = 0;
            if (wx6Var == null) {
                break;
            }
            g94[] g94VarArr = (g94[]) wx6Var.o.d;
            int length = g94VarArr.length;
            while (i < length) {
                g94 g94Var = g94VarArr[i];
                if (g94Var != null) {
                    g94Var.q(f2);
                }
                i++;
            }
            wx6Var = wx6Var.m;
        }
        bg9[] bg9VarArr = this.a;
        int length2 = bg9VarArr.length;
        while (i < length2) {
            bg9 bg9Var = bg9VarArr[i];
            float f3 = uk8Var.a;
            bg9Var.a.E(f, f3);
            th0 th0Var = bg9Var.c;
            if (th0Var != null) {
                th0Var.E(f, f3);
            }
            i++;
        }
    }

    public final void w0() {
        fe3 fe3Var = this.y;
        fe3Var.b = false;
        qg2 qg2Var = (qg2) fe3Var.c;
        if (qg2Var.c) {
            qg2Var.a(qg2Var.j());
            qg2Var.c = false;
        }
        for (bg9 bg9Var : this.a) {
            th0 th0Var = bg9Var.c;
            th0 th0Var2 = bg9Var.a;
            if (bg9.k(th0Var2)) {
                bg9.b(th0Var2);
            }
            if (th0Var != null && th0Var.n != 0) {
                bg9.b(th0Var);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final tk8 x(t37 t37Var, long j, long j2, long j3, boolean z, int i) {
        te9 te9Var;
        wx6 wx6Var;
        boolean z2;
        this.q0 = (!this.q0 && j == this.Y.s && t37Var.equals(this.Y.b)) ? false : true;
        P();
        tk8 tk8Var = this.Y;
        s7c s7cVar = tk8Var.h;
        b8c b8cVar = tk8Var.i;
        List list = tk8Var.j;
        if (this.I.l) {
            wx6 wx6Var2 = this.H.i;
            if (wx6Var2 == null) {
                s7cVar = s7c.d;
                b8cVar = this.e;
            } else {
                s7cVar = wx6Var2.n;
                b8cVar = wx6Var2.o;
            }
            g94[] g94VarArr = (g94[]) b8cVar.d;
            hs5 hs5Var = new hs5(4);
            boolean z3 = false;
            for (g94 g94Var : g94VarArr) {
                if (g94Var != null) {
                    ak7 ak7Var = g94Var.i(0).m;
                    if (ak7Var == null) {
                        hs5Var.c(new ak7(new yj7[0]));
                    } else {
                        hs5Var.c(ak7Var);
                        z3 = true;
                    }
                }
            }
            if (z3) {
                te9Var = hs5Var.f();
            } else {
                is5 is5Var = ks5.b;
                te9Var = te9.e;
            }
            list = te9Var;
            if (wx6Var2 != null) {
                xx6 xx6Var = wx6Var2.g;
                if (xx6Var.d != j2) {
                    wx6Var2.g = xx6Var.a(j2);
                }
            }
            bg9[] bg9VarArr = this.a;
            if (!z() && (wx6Var = this.H.i) != null) {
                b8c b8cVar2 = wx6Var.o;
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
        } else if (!t37Var.equals(tk8Var.b)) {
            s7cVar = s7c.d;
            b8cVar = this.e;
            is5 is5Var2 = ks5.b;
            list = te9.e;
        }
        b8c b8cVar3 = b8cVar;
        List list2 = list;
        s7c s7cVar2 = s7cVar;
        if (z) {
            b94 b94Var = this.Z;
            if (!b94Var.d || b94Var.e == 5) {
                b94Var.a = true;
                b94Var.d = true;
                b94Var.e = i;
            } else {
                v2f.f(i == 5);
            }
        }
        tk8 tk8Var2 = this.Y;
        return tk8Var2.d(t37Var, j, j2, j3, n(tk8Var2.q), s7cVar2, b8cVar3, list2);
    }

    public final void x0() {
        wx6 wx6Var = this.H.l;
        boolean z = this.f0 || (wx6Var != null && wx6Var.a.f());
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
    public final void y0(t37 t37Var, b8c b8cVar) {
        boolean z;
        int length;
        int i;
        wx6 wx6Var = this.H.l;
        wx6Var.getClass();
        n(wx6Var.d());
        if (t0(this.Y.a, wx6Var.g.a)) {
            long j = this.J.h;
        }
        wxb wxbVar = this.Y.a;
        float f = this.y.i().a;
        boolean z2 = this.Y.l;
        g94[] g94VarArr = (g94[]) b8cVar.d;
        ee3 ee3Var = this.f;
        ee3Var.getClass();
        os5 os5Var = ee3Var.n;
        ol8 ol8Var = this.L;
        Integer num = (Integer) os5Var.get(ol8Var.a);
        int intValue = (num == null || num.intValue() == -1) ? -1 : num.intValue();
        de3 de3Var = (de3) ee3Var.o.get(ol8Var);
        de3Var.getClass();
        if (intValue == -1) {
            yw6 yw6Var = wxbVar.m(wxbVar.g(t37Var.a, ee3Var.b).c, ee3Var.a, 0L).b.b;
            if (yw6Var != null) {
                String scheme = yw6Var.a.getScheme();
                if (TextUtils.isEmpty(scheme) || ee3.q.contains(scheme)) {
                    z = true;
                    length = g94VarArr.length;
                    i = 0;
                    int i2 = 0;
                    while (true) {
                        int i3 = 13107200;
                        if (i >= length) {
                            g94 g94Var = g94VarArr[i];
                            if (g94Var != null) {
                                switch (g94Var.c().c) {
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
            length = g94VarArr.length;
            i = 0;
            int i22 = 0;
            while (true) {
                int i32 = 13107200;
                if (i >= length) {
                }
                i++;
            }
        }
        de3Var.c = intValue;
        ee3Var.d();
    }

    public final boolean z() {
        for (int i = 0; i < this.a.length; i++) {
            yx6 yx6Var = this.H;
            if (yx6Var.i != yx6Var.j[i]) {
                return true;
            }
        }
        return false;
    }

    public final void z0(List list, int i, int i2) {
        this.Z.a(1);
        g47 g47Var = this.I;
        g47Var.getClass();
        ArrayList arrayList = g47Var.c;
        v2f.f(i >= 0 && i <= i2 && i2 <= arrayList.size());
        v2f.f(list.size() == i2 - i);
        for (int i3 = i; i3 < i2; i3++) {
            ((f47) arrayList.get(i3)).a.t((dx6) list.get(i3 - i));
        }
        u(g47Var.b(), false);
    }
}
