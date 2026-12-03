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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class d94 implements Handler.Callback, sx6, tkc {
    public static final long x0 = gic.i0(10000);
    public final ArrayList E;
    public final qmb F;
    public final k84 G;
    public final wx6 H;
    public final e47 I;
    public final be3 J;
    public final short K;
    public final nl8 L;
    public final boolean M;
    public final dc3 N;
    public final smb O;
    public final boolean P;
    public final a10 Q;
    public boolean R;
    public k4a S;
    public o0a T;
    public boolean U;
    public boolean V;
    public c94 W;
    public int X;
    public sk8 Y;
    public a94 Z;
    public final ag9[] a;
    public boolean a0;
    public final sh0[] b;
    public boolean b0;
    public final boolean[] c;
    public boolean c0;
    public final lf3 d;
    public boolean d0;
    public final a8c e;
    public long e0;
    public final de3 f;
    public boolean f0;
    public int g0;
    public final smb h;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public int l0;
    public c94 m0;
    public final prf n;
    public long n0;
    public long o0;
    public int p0;
    public boolean q0;
    public final Looper r;
    public f84 r0;
    public final vxb s;
    public long s0;
    public h84 t0;
    public long u0;
    public boolean v0;
    public final txb w;
    public float w0;
    public final long x;
    public final ee3 y;

    /* JADX WARN: Type inference failed for: r9v5, types: [int, short] */
    public d94(Context context, sh0[] sh0VarArr, sh0[] sh0VarArr2, lf3 lf3Var, a8c a8cVar, de3 de3Var, kc3 kc3Var, int i, boolean z, dc3 dc3Var, k4a k4aVar, be3 be3Var, long j, boolean z2, Looper looper, qmb qmbVar, k84 k84Var, nl8 nl8Var, final tkc tkcVar, boolean z3) {
        h84 h84Var = h84.a;
        this.u0 = -9223372036854775807L;
        this.G = k84Var;
        this.d = lf3Var;
        this.e = a8cVar;
        this.f = de3Var;
        this.g0 = i;
        this.h0 = z;
        this.S = k4aVar;
        this.J = be3Var;
        this.K = (int) j;
        this.b0 = false;
        this.M = z2;
        this.F = qmbVar;
        this.L = nl8Var;
        this.t0 = h84Var;
        this.N = dc3Var;
        this.w0 = 1.0f;
        this.T = o0a.b;
        this.R = z3;
        this.s0 = -9223372036854775807L;
        this.e0 = -9223372036854775807L;
        this.x = de3Var.m;
        sxb sxbVar = wxb.a;
        sk8 k = sk8.k(a8cVar);
        this.Y = k;
        this.Z = new a94(k);
        this.b = new sh0[sh0VarArr.length];
        this.c = new boolean[sh0VarArr.length];
        lf3Var.getClass();
        this.a = new ag9[sh0VarArr.length];
        boolean z4 = false;
        for (int i2 = 0; i2 < sh0VarArr.length; i2++) {
            sh0 sh0Var = sh0VarArr[i2];
            sh0Var.e = i2;
            sh0Var.f = nl8Var;
            sh0Var.h = qmbVar;
            this.b[i2] = sh0Var;
            sh0 sh0Var2 = this.b[i2];
            synchronized (sh0Var2.a) {
                sh0Var2.J = lf3Var;
            }
            sh0 sh0Var3 = sh0VarArr2[i2];
            if (sh0Var3 != null) {
                sh0Var3.e = i2;
                sh0Var3.f = nl8Var;
                sh0Var3.h = qmbVar;
                z4 = true;
            }
            this.a[i2] = new ag9(sh0VarArr[i2], sh0Var3, i2);
        }
        this.P = z4;
        this.y = new ee3(this, qmbVar);
        this.E = new ArrayList();
        this.s = new vxb();
        this.w = new txb();
        v2f.p(lf3Var.a == null);
        lf3Var.a = this;
        lf3Var.b = kc3Var;
        lf3Var.g = lf3Var.f;
        this.q0 = true;
        smb a = qmbVar.a(looper, null);
        this.O = a;
        this.H = new wx6(dc3Var, a, new iw3(this, (byte) 15), sh0VarArr.length);
        this.I = new e47(this, dc3Var, a, nl8Var, kc3Var);
        prf prfVar = new prf((byte) 2);
        this.n = prfVar;
        Looper p = prfVar.p();
        this.r = p;
        smb a2 = qmbVar.a(p, this);
        this.h = a2;
        this.Q = new a10(context, p, this);
        a2.c(35, new tkc() { // from class: v84
            @Override // tkc
            public final void b(long j2, long j3, cr4 cr4Var, MediaFormat mediaFormat) {
                tkcVar.b(j2, j3, cr4Var, mediaFormat);
                d94.this.b(j2, j3, cr4Var, mediaFormat);
            }
        }).b();
        a2.c(39, new w84(this)).b();
    }

    public static Pair S(wxb wxbVar, c94 c94Var, boolean z, int i, boolean z2, vxb vxbVar, txb txbVar) {
        int T;
        wxb wxbVar2 = c94Var.a;
        if (wxbVar.p()) {
            return null;
        }
        wxb wxbVar3 = wxbVar2.p() ? wxbVar : wxbVar2;
        try {
            Pair i2 = wxbVar3.i(vxbVar, txbVar, c94Var.b, c94Var.c);
            if (!wxbVar.equals(wxbVar3)) {
                if (wxbVar.b(i2.first) == -1) {
                    if (!z || (T = T(vxbVar, txbVar, i, z2, i2.first, wxbVar3, wxbVar)) == -1) {
                        return null;
                    }
                    return wxbVar.i(vxbVar, txbVar, T, -9223372036854775807L);
                }
                if (wxbVar3.g(i2.first, txbVar).f && wxbVar3.m(txbVar.c, vxbVar, 0L).m == wxbVar3.b(i2.first)) {
                    return wxbVar.i(vxbVar, txbVar, wxbVar.g(i2.first, txbVar).c, c94Var.c);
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

    public static boolean y(ux6 ux6Var) {
        if (ux6Var != null) {
            try {
                hp6 hp6Var = ux6Var.a;
                if (ux6Var.e) {
                    for (jy9 jy9Var : ux6Var.c) {
                        if (jy9Var != null) {
                            jy9Var.g();
                        }
                    }
                } else {
                    hp6Var.j();
                }
                if ((!ux6Var.e ? 0L : hp6Var.e()) != Long.MIN_VALUE) {
                    return true;
                }
            } catch (IOException unused) {
            }
        }
        return false;
    }

    public final boolean A(int i, r37 r37Var) {
        wx6 wx6Var = this.H;
        ux6 ux6Var = wx6Var.k[i];
        if (ux6Var == null || !ux6Var.g.a.equals(r37Var)) {
            return false;
        }
        return this.a[i].h(wx6Var.k[i]);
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
        sk8 sk8Var = this.Y;
        if (sk8Var.l == z2 && sk8Var.n == i2 && sk8Var.m == i3) {
            return;
        }
        this.Y = sk8Var.e(i3, i2, z2);
        D0(false, false);
        wx6 wx6Var = this.H;
        for (ux6 ux6Var = wx6Var.i; ux6Var != null; ux6Var = ux6Var.m) {
            for (f94 f94Var : (f94[]) ux6Var.o.d) {
                if (f94Var != null) {
                    f94Var.h(z2);
                }
            }
        }
        if (!s0()) {
            w0();
            B0();
            sk8 sk8Var2 = this.Y;
            if (sk8Var2.p) {
                this.Y = sk8Var2.i(false);
            }
            wx6Var.r(this.n0);
            return;
        }
        int i4 = this.Y.e;
        smb smbVar = this.h;
        if (i4 != 3) {
            if (i4 == 2) {
                smbVar.h(2);
            }
        } else {
            ee3 ee3Var = this.y;
            ee3Var.b = true;
            ((pg2) ee3Var.c).b();
            u0();
            smbVar.h(2);
        }
    }

    public final boolean B() {
        ux6 ux6Var = this.H.i;
        long j = ux6Var.g.e;
        if (ux6Var.e) {
            return j == -9223372036854775807L || this.Y.s < j || !s0();
        }
        return false;
    }

    public final void B0() {
        long j;
        float f;
        long j2;
        ux6 ux6Var = this.H.i;
        if (ux6Var != null) {
            long n = ux6Var.e ? ux6Var.a.n() : -9223372036854775807L;
            if (n != -9223372036854775807L) {
                if (!ux6Var.g()) {
                    this.H.s(ux6Var);
                    f();
                    s(false);
                    C();
                }
                Q(n, true);
                if (n != this.Y.s) {
                    sk8 sk8Var = this.Y;
                    this.Y = x(sk8Var.b, n, sk8Var.c, n, true, 5);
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
                    fq6 fq6Var = (fq6) ee3Var.f;
                    fq6Var.getClass();
                    long j3 = fq6Var.j();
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
                    tk8 i = fq6Var.i();
                    if (!i.equals((tk8) pg2Var.e)) {
                        pg2Var.c(i);
                        ((d94) ee3Var.d).h.c(16, i).b();
                    }
                }
                long j4 = ee3Var.j();
                this.n0 = j4;
                long j5 = j4 - ux6Var.p;
                long j6 = this.Y.s;
                if (!this.E.isEmpty() && !this.Y.b.c()) {
                    if (this.q0) {
                        this.q0 = false;
                    }
                    sk8 sk8Var2 = this.Y;
                    sk8Var2.a.b(sk8Var2.b.a);
                    int min = Math.min(this.p0, this.E.size());
                    if (min > 0 && this.E.get(min - 1) != null) {
                        qkc.c();
                        return;
                    } else {
                        if (min < this.E.size() && this.E.get(min) != null) {
                            qkc.c();
                            return;
                        }
                        this.p0 = min;
                    }
                }
                if (this.y.k()) {
                    boolean z2 = !this.Z.d;
                    sk8 sk8Var3 = this.Y;
                    this.Y = x(sk8Var3.b, j5, sk8Var3.c, j5, z2, 6);
                } else {
                    sk8 sk8Var4 = this.Y;
                    sk8Var4.s = j5;
                    sk8Var4.t = SystemClock.elapsedRealtime();
                }
            }
            this.Y.q = this.H.l.d();
            sk8 sk8Var5 = this.Y;
            sk8Var5.r = n(sk8Var5.q);
            sk8 sk8Var6 = this.Y;
            if (sk8Var6.l && sk8Var6.e == 3 && t0(sk8Var6.a, sk8Var6.b)) {
                sk8 sk8Var7 = this.Y;
                float f2 = 1.0f;
                if (sk8Var7.o.a == 1.0f) {
                    be3 be3Var = this.J;
                    long k = k(sk8Var7.a, sk8Var7.b.a, sk8Var7.s);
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
                            float T = gic.T(j);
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
                            j2 = gic.j(k - ((long) (Math.max(0.0f, be3Var.k - 1.0f) / 1.0E-7f)), be3Var.h, j10);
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
                            f2 = gic.h((f * j13) + 1.0f, be3Var.j, be3Var.i);
                            be3Var.k = f2;
                        }
                    }
                    if (this.y.i().a != f2) {
                        tk8 tk8Var = new tk8(f2, this.Y.o.b);
                        this.h.g(16);
                        this.y.c(tk8Var);
                        w(this.Y.o, this.y.i().a, false, false);
                    }
                }
            }
        }
    }

    public final void C() {
        boolean c;
        if (y(this.H.l)) {
            ux6 ux6Var = this.H.l;
            long n = n(!ux6Var.e ? 0L : ux6Var.a.e());
            ux6 ux6Var2 = this.H.i;
            long j = t0(this.Y.a, ux6Var.g.a) ? this.J.h : -9223372036854775807L;
            nl8 nl8Var = this.L;
            wxb wxbVar = this.Y.a;
            r37 r37Var = ux6Var.g.a;
            float f = this.y.i().a;
            boolean z = this.Y.l;
            ee6 ee6Var = new ee6(nl8Var, wxbVar, r37Var, n, f, this.d0, j);
            c = this.f.c(ee6Var);
            ux6 ux6Var3 = this.H.i;
            if (!c && ux6Var3.e && n < 500000 && this.x > 0) {
                ux6Var3.a.l(this.Y.s);
                c = this.f.c(ee6Var);
            }
        } else {
            c = false;
        }
        this.f0 = c;
        if (c) {
            ux6 ux6Var4 = this.H.l;
            ux6Var4.getClass();
            ve6 ve6Var = new ve6();
            ve6Var.a = this.n0 - ux6Var4.p;
            float f2 = this.y.i().a;
            v2f.f(f2 > 0.0f || f2 == -3.4028235E38f);
            ve6Var.b = f2;
            long j2 = this.e0;
            v2f.f(j2 >= 0 || j2 == -9223372036854775807L);
            ve6Var.c = j2;
            we6 we6Var = new we6(ve6Var);
            v2f.p(ux6Var4.m == null);
            ux6Var4.a.r(we6Var);
        }
        x0();
    }

    public final void C0(wxb wxbVar, r37 r37Var, wxb wxbVar2, r37 r37Var2, long j, boolean z) {
        boolean t0 = t0(wxbVar, r37Var);
        Object obj = r37Var.a;
        if (!t0) {
            tk8 tk8Var = r37Var.c() ? tk8.d : this.Y.o;
            ee3 ee3Var = this.y;
            if (ee3Var.i().equals(tk8Var)) {
                return;
            }
            this.h.g(16);
            ee3Var.c(tk8Var);
            w(this.Y.o, tk8Var.a, false, false);
            return;
        }
        txb txbVar = this.w;
        int i = wxbVar.g(obj, txbVar).c;
        vxb vxbVar = this.s;
        wxbVar.n(i, vxbVar);
        vw6 vw6Var = vxbVar.i;
        String str = gic.a;
        be3 be3Var = this.J;
        be3Var.getClass();
        be3Var.c = gic.T(vw6Var.a);
        be3Var.f = gic.T(vw6Var.b);
        be3Var.g = gic.T(vw6Var.c);
        float f = vw6Var.d;
        if (f == -3.4028235E38f) {
            f = 0.97f;
        }
        be3Var.j = f;
        float f2 = vw6Var.e;
        if (f2 == -3.4028235E38f) {
            f2 = 1.03f;
        }
        be3Var.i = f2;
        if (f == 1.0f && f2 == 1.0f) {
            be3Var.c = -9223372036854775807L;
        }
        be3Var.a();
        if (j != -9223372036854775807L) {
            be3Var.d = k(wxbVar, obj, j);
            be3Var.a();
            return;
        }
        if (!Objects.equals(!wxbVar2.p() ? wxbVar2.m(wxbVar2.g(r37Var2.a, txbVar).c, vxbVar, 0L).a : null, vxbVar.a) || z) {
            be3Var.d = -9223372036854775807L;
            be3Var.a();
        }
    }

    public final void D() {
        wx6 wx6Var = this.H;
        wx6Var.p();
        ux6 ux6Var = wx6Var.m;
        if (ux6Var != null) {
            hp6 hp6Var = ux6Var.a;
            if ((!ux6Var.d || ux6Var.e) && !hp6Var.f()) {
                wxb wxbVar = this.Y.a;
                if (ux6Var.e) {
                    hp6Var.s();
                }
                Iterator it = this.f.o.values().iterator();
                while (it.hasNext()) {
                    if (((ce3) it.next()).b) {
                        return;
                    }
                }
                if (!ux6Var.d) {
                    long j = ux6Var.g.b;
                    ux6Var.d = true;
                    hp6Var.o(this, j);
                    return;
                }
                ve6 ve6Var = new ve6();
                ve6Var.a = this.n0 - ux6Var.p;
                float f = this.y.i().a;
                v2f.f(f > 0.0f || f == -3.4028235E38f);
                ve6Var.b = f;
                long j2 = this.e0;
                v2f.f(j2 >= 0 || j2 == -9223372036854775807L);
                ve6Var.c = j2;
                we6 we6Var = new we6(ve6Var);
                v2f.p(ux6Var.m == null);
                hp6Var.r(we6Var);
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
        sk8 sk8Var = this.Y;
        boolean z = a94Var.a | (a94Var.b != sk8Var);
        a94Var.a = z;
        a94Var.b = sk8Var;
        if (z) {
            if (!sk8Var.a.p()) {
                sk8 sk8Var2 = this.Y;
                boolean z2 = sk8Var2.a.b(sk8Var2.b.a) != -1;
                Locale locale = Locale.US;
                sk8 sk8Var3 = this.Y;
                v2f.o(String.format(locale, "periodUid %s not found in timeline %s with size %d triggered by msg %d", sk8Var3.b.a, sk8Var3.a.getClass().getName(), Integer.valueOf(this.Y.a.o()), Integer.valueOf(i)), z2);
            }
            a94 a94Var2 = this.Z;
            t84 t84Var = this.G.b;
            t84Var.j.e(new c24(t84Var, a94Var2, (byte) 8));
            this.Z = new a94(this.Y);
        }
    }

    public final void F(int i) {
        ag9 ag9Var = this.a[i];
        try {
            ux6 ux6Var = this.H.i;
            ux6Var.getClass();
            sh0 d = ag9Var.d(ux6Var);
            d.getClass();
            jy9 jy9Var = d.r;
            jy9Var.getClass();
            jy9Var.g();
        } catch (IOException | RuntimeException e) {
            byte b = ag9Var.a.b;
            if (b != 3 && b != 5) {
                throw e;
            }
            a8c a8cVar = this.H.i.o;
            amd.d("ExoPlayerImplInternal", "Disabling track due to error: ".concat(cr4.c(((f94[]) a8cVar.d)[i].n())), e);
            a8c a8cVar2 = new a8c((zf9[]) ((zf9[]) a8cVar.c).clone(), (f94[]) ((f94[]) a8cVar.d).clone(), (c8c) a8cVar.e, (ix4) a8cVar.f);
            ((zf9[]) a8cVar2.c)[i] = null;
            ((f94[]) a8cVar2.d)[i] = null;
            g(i);
            ux6 ux6Var2 = this.H.i;
            ux6Var2.a(a8cVar2, this.Y.s, false, new boolean[ux6Var2.j.length]);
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
        wxb b;
        this.Z.a(1);
        int i = z84Var.a;
        int i2 = z84Var.b;
        int i3 = z84Var.c;
        fqa fqaVar = z84Var.d;
        e47 e47Var = this.I;
        ArrayList arrayList = e47Var.c;
        v2f.f(i >= 0 && i <= i2 && i2 <= arrayList.size() && i3 >= 0);
        e47Var.k = fqaVar;
        if (i == i2 || i == i3) {
            b = e47Var.b();
        } else {
            int min = Math.min(i, i3);
            int max = Math.max(((i2 - i) + i3) - 1, i2 - 1);
            int i4 = ((d47) arrayList.get(min)).d;
            gic.S(i, i2, i3, arrayList);
            while (min <= max) {
                d47 d47Var = (d47) arrayList.get(min);
                d47Var.d = i4;
                i4 += d47Var.a.o.e.o();
                min++;
            }
            b = e47Var.b();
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
        v2f.o("Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper).", j == -1 || j == id);
        de3Var.p = id;
        nl8 nl8Var = this.L;
        ce3 ce3Var = (ce3) concurrentHashMap.get(nl8Var);
        if (ce3Var == null) {
            ce3 ce3Var2 = new ce3();
            ce3Var2.a = 1;
            concurrentHashMap.put(nl8Var, ce3Var2);
        } else {
            ce3Var.a++;
        }
        ce3 ce3Var3 = (ce3) concurrentHashMap.get(nl8Var);
        ce3Var3.getClass();
        Integer num = (Integer) de3Var.n.get(nl8Var.a);
        int intValue = (num == null || num.intValue() == -1) ? -1 : num.intValue();
        if (intValue == -1) {
            intValue = 13107200;
        }
        ce3Var3.c = intValue;
        ce3Var3.b = false;
        o0(this.Y.a.p() ? 4 : 2);
        sk8 sk8Var = this.Y;
        boolean z = sk8Var.l;
        A0(this.Q.c(sk8Var.e, z), sk8Var.n, sk8Var.m, z);
        e47 e47Var = this.I;
        ArrayList arrayList = e47Var.c;
        v2f.p(!e47Var.l);
        for (int i = 0; i < arrayList.size(); i++) {
            d47 d47Var = (d47) arrayList.get(i);
            e47Var.e(d47Var);
            e47Var.h.add(d47Var);
        }
        e47Var.l = true;
        this.h.h(2);
    }

    public final void K(jt2 jt2Var) {
        eua euaVar;
        try {
            O(true, false, true, false);
            L();
            de3 de3Var = this.f;
            nl8 nl8Var = this.L;
            ConcurrentHashMap concurrentHashMap = de3Var.o;
            ce3 ce3Var = (ce3) concurrentHashMap.get(nl8Var);
            if (ce3Var != null) {
                int i = ce3Var.a - 1;
                ce3Var.a = i;
                if (i == 0) {
                    concurrentHashMap.remove(nl8Var);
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
                v2f.o("DefaultTrackSelector is accessed on the wrong thread.", Thread.currentThread().equals(lf3Var.h));
            }
            if (Build.VERSION.SDK_INT >= 32 && (euaVar = lf3Var.i) != null) {
                euaVar.e();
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
            ag9 ag9Var = this.a[i];
            sh0 sh0Var2 = ag9Var.a;
            v2f.p(sh0Var2.n == 0);
            sh0Var2.t();
            ag9Var.e = false;
            sh0 sh0Var3 = ag9Var.c;
            if (sh0Var3 != null) {
                v2f.p(sh0Var3.n == 0);
                sh0Var3.t();
                ag9Var.f = false;
            }
        }
    }

    public final void M(int i, int i2, fqa fqaVar) {
        this.Z.a(1);
        e47 e47Var = this.I;
        e47Var.getClass();
        v2f.f(i >= 0 && i <= i2 && i2 <= e47Var.c.size());
        e47Var.k = fqaVar;
        e47Var.f(i, i2);
        u(e47Var.b(), false);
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
        wx6 wx6Var = this.H;
        ux6 ux6Var = wx6Var.i;
        ux6 f2 = wx6Var.f();
        a8c a8cVar = null;
        ux6 ux6Var2 = ux6Var;
        boolean z2 = true;
        while (ux6Var2 != null && ux6Var2.e) {
            sk8 sk8Var = this.Y;
            a8c j = ux6Var2.j(f, sk8Var.a, sk8Var.l);
            a8c a8cVar2 = ux6Var2 == this.H.i ? j : a8cVar;
            a8c a8cVar3 = ux6Var2.o;
            f94[] f94VarArr = (f94[]) j.d;
            boolean z3 = false;
            if (((f94[]) a8cVar3.d).length == f94VarArr.length) {
                int i3 = 0;
                while (i3 < f94VarArr.length) {
                    if (j.p(a8cVar3, i3)) {
                        i3++;
                        a8cVar2 = a8cVar2;
                        j = j;
                    }
                }
                a8c a8cVar4 = a8cVar2;
                if (ux6Var2 == f2) {
                    z2 = false;
                }
                ux6Var2 = ux6Var2.m;
                a8cVar = a8cVar4;
            }
            wx6 wx6Var2 = this.H;
            if (z2) {
                ux6 ux6Var3 = wx6Var2.i;
                boolean z4 = (wx6Var2.s(ux6Var3) & 1) != 0;
                boolean[] zArr = new boolean[this.a.length];
                a8cVar2.getClass();
                long a = ux6Var3.a(a8cVar2, this.Y.s, z4, zArr);
                sk8 sk8Var2 = this.Y;
                if (sk8Var2.e == 4 || a == sk8Var2.s) {
                    z = false;
                } else {
                    z = false;
                    z3 = true;
                }
                sk8 sk8Var3 = this.Y;
                boolean z5 = z;
                i = 4;
                this.Y = x(sk8Var3.b, a, sk8Var3.c, sk8Var3.d, z3, 5);
                if (z3) {
                    Q(a, true);
                }
                f();
                boolean[] zArr2 = new boolean[this.a.length];
                int i4 = z5;
                while (true) {
                    ag9[] ag9VarArr = this.a;
                    if (i4 >= ag9VarArr.length) {
                        break;
                    }
                    int c = ag9VarArr[i4].c();
                    zArr2[i4] = this.a[i4].j();
                    ag9 ag9Var = this.a[i4];
                    jy9 jy9Var = ux6Var3.c[i4];
                    ee3 ee3Var = this.y;
                    long j2 = this.n0;
                    boolean z6 = zArr[i4];
                    sh0 sh0Var = ag9Var.a;
                    if (ag9.k(sh0Var)) {
                        if (jy9Var != sh0Var.r) {
                            ag9Var.a(sh0Var, ee3Var);
                        } else if (z6) {
                            sh0Var.D(j2, z5, true);
                        }
                    }
                    sh0 sh0Var2 = ag9Var.c;
                    if (sh0Var2 != null && ag9.k(sh0Var2)) {
                        if (jy9Var != sh0Var2.r) {
                            ag9Var.a(sh0Var2, ee3Var);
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
                a0(ux6Var3);
            } else {
                i = 4;
                wx6Var2.s(ux6Var2);
                if (ux6Var2.e) {
                    long max = Math.max(ux6Var2.g.b, this.n0 - ux6Var2.p);
                    if (this.P) {
                        int i5 = 0;
                        while (true) {
                            ag9[] ag9VarArr2 = this.a;
                            if (i5 < ag9VarArr2.length) {
                                if (this.H.k[i5] == ux6Var2 && ag9VarArr2[i5].h(ux6Var2)) {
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
                    ux6Var2.a(j, max, false, new boolean[ux6Var2.j.length]);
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
        r37 r37Var;
        r7c r7cVar;
        a8c a8cVar;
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
                amd.d("ExoPlayerImplInternal", "Disable failed.", e);
            }
        }
        this.u0 = -9223372036854775807L;
        if (z) {
            for (ag9 ag9Var : this.a) {
                try {
                    ag9Var.n();
                } catch (RuntimeException e2) {
                    amd.d("ExoPlayerImplInternal", "Reset failed.", e2);
                }
            }
        }
        this.l0 = 0;
        sk8 sk8Var = this.Y;
        r37 r37Var2 = sk8Var.b;
        long j4 = sk8Var.s;
        if (!this.Y.b.c()) {
            sk8 sk8Var2 = this.Y;
            txb txbVar = this.w;
            r37 r37Var3 = sk8Var2.b;
            wxb wxbVar3 = sk8Var2.a;
            if (!wxbVar3.p() && !wxbVar3.g(r37Var3.a, txbVar).f) {
                j = this.Y.s;
                if (z2) {
                    j2 = j4;
                    j3 = j;
                    z5 = false;
                } else {
                    this.m0 = null;
                    Pair l = l(this.Y.a);
                    r37Var2 = (r37) l.first;
                    long longValue = ((Long) l.second).longValue();
                    z5 = r37Var2.equals(this.Y.b) ? false : true;
                    j2 = longValue;
                    j3 = -9223372036854775807L;
                }
                this.H.b();
                this.f0 = false;
                wxbVar = this.Y.a;
                if (z3 || !(wxbVar instanceof wl8)) {
                    wxbVar2 = wxbVar;
                } else {
                    wl8 wl8Var = (wl8) wxbVar;
                    fqa fqaVar = this.I.k;
                    wxb[] wxbVarArr = wl8Var.k;
                    wxb[] wxbVarArr2 = new wxb[wxbVarArr.length];
                    for (int i2 = 0; i2 < wxbVarArr.length; i2++) {
                        wxbVarArr2[i2] = new vl8(wxbVarArr[i2]);
                    }
                    wxbVar2 = new wl8(wxbVarArr2, wl8Var.l, fqaVar);
                    if (r37Var2.b != -1) {
                        wxbVar2.g(r37Var2.a, this.w);
                        int i3 = this.w.c;
                        vxb vxbVar = this.s;
                        wxbVar2.m(i3, vxbVar, 0L);
                        if (vxbVar.a()) {
                            r37Var = new r37(r37Var2.d, r37Var2.a);
                            sk8 sk8Var3 = this.Y;
                            int i4 = sk8Var3.e;
                            f84 f84Var = z4 ? null : sk8Var3.f;
                            if (z5) {
                                r7cVar = r7c.d;
                                a8cVar = this.e;
                                gs5 gs5Var = is5.b;
                                list = se9.e;
                            } else {
                                r7cVar = sk8Var3.h;
                                a8cVar = sk8Var3.i;
                                list = sk8Var3.j;
                            }
                            this.Y = new sk8(wxbVar2, r37Var, j3, j2, i4, f84Var, false, r7cVar, a8cVar, list, r37Var, sk8Var3.l, sk8Var3.m, sk8Var3.n, sk8Var3.o, j2, 0L, j2, 0L, false);
                            if (z3) {
                                wx6 wx6Var = this.H;
                                if (!wx6Var.q.isEmpty()) {
                                    ArrayList arrayList = new ArrayList();
                                    for (int i5 = 0; i5 < wx6Var.q.size(); i5++) {
                                        ((ux6) wx6Var.q.get(i5)).i();
                                    }
                                    wx6Var.q = arrayList;
                                    wx6Var.m = null;
                                    wx6Var.p();
                                }
                                e47 e47Var = this.I;
                                HashMap hashMap = e47Var.g;
                                for (c47 c47Var : hashMap.values()) {
                                    try {
                                        c47Var.a.p(c47Var.b);
                                    } catch (RuntimeException e3) {
                                        amd.d("MediaSourceList", "Failed to release child source.", e3);
                                    }
                                    ph0 ph0Var = c47Var.a;
                                    b47 b47Var = c47Var.c;
                                    ph0Var.s(b47Var);
                                    c47Var.a.r(b47Var);
                                }
                                hashMap.clear();
                                e47Var.h.clear();
                                e47Var.l = false;
                                return;
                            }
                            return;
                        }
                    }
                }
                r37Var = r37Var2;
                sk8 sk8Var32 = this.Y;
                int i42 = sk8Var32.e;
                if (z4) {
                }
                if (z5) {
                }
                this.Y = new sk8(wxbVar2, r37Var, j3, j2, i42, f84Var, false, r7cVar, a8cVar, list, r37Var, sk8Var32.l, sk8Var32.m, sk8Var32.n, sk8Var32.o, j2, 0L, j2, 0L, false);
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
        r37Var = r37Var2;
        sk8 sk8Var322 = this.Y;
        int i422 = sk8Var322.e;
        if (z4) {
        }
        if (z5) {
        }
        this.Y = new sk8(wxbVar2, r37Var, j3, j2, i422, f84Var, false, r7cVar, a8cVar, list, r37Var, sk8Var322.l, sk8Var322.m, sk8Var322.n, sk8Var322.o, j2, 0L, j2, 0L, false);
        if (z3) {
        }
    }

    public final void P() {
        ux6 ux6Var = this.H.i;
        this.c0 = ux6Var != null && ux6Var.g.h && this.b0;
    }

    public final void Q(long j, boolean z) {
        ux6 ux6Var = this.H.i;
        long j2 = j + (ux6Var == null ? 1000000000000L : ux6Var.p);
        this.n0 = j2;
        ((pg2) this.y.c).a(j2);
        for (ag9 ag9Var : this.a) {
            long j3 = this.n0;
            sh0 d = ag9Var.d(ux6Var);
            if (d != null) {
                d.D(j3, false, z);
            }
        }
        for (ux6 ux6Var2 = r0.i; ux6Var2 != null; ux6Var2 = ux6Var2.m) {
            for (f94 f94Var : (f94[]) ux6Var2.o.d) {
                if (f94Var != null) {
                    f94Var.s();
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
        for (ag9 ag9Var : this.a) {
            long j3 = this.n0;
            long j4 = this.o0;
            sh0 sh0Var = ag9Var.c;
            sh0 sh0Var2 = ag9Var.a;
            long g = ag9.k(sh0Var2) ? sh0Var2.g(j3, j4) : Long.MAX_VALUE;
            if (sh0Var != null && sh0Var.n != 0) {
                g = Math.min(g, sh0Var.g(j3, j4));
            }
            r2 = Math.min(r2, gic.i0(g));
        }
        if (this.Y.m()) {
            ux6 ux6Var = this.H.i;
            if ((ux6Var != null ? ux6Var.m : null) != null) {
                if ((gic.T(r2) * this.Y.o.a) + this.n0 >= r1.e()) {
                    r2 = Math.min(r2, j2);
                }
            }
        }
        this.h.a.sendEmptyMessageAtTime(2, j + r2);
    }

    public final void V(boolean z) {
        r37 r37Var = this.H.i.g.a;
        long X = X(r37Var, this.Y.s, true, false);
        if (X != this.Y.s) {
            sk8 sk8Var = this.Y;
            this.Y = x(r37Var, X, sk8Var.c, sk8Var.d, z, 5);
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
        r37 u;
        boolean z;
        long j;
        long j2;
        boolean z2;
        r37 r37Var;
        long j3;
        long j4;
        long j5;
        long j6;
        sk8 sk8Var;
        int i;
        long j7;
        int i2;
        long j8;
        r37 r37Var2;
        long j9;
        long X;
        sk8 sk8Var2;
        r37 r37Var3;
        wxb wxbVar;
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
            u = (r37) l.first;
            j2 = ((Long) l.second).longValue();
            z = !d94Var.Y.a.p();
            j = -9223372036854775807L;
        } else {
            Object obj = S.first;
            long longValue = ((Long) S.second).longValue();
            long j11 = c94Var.c == -9223372036854775807L ? -9223372036854775807L : longValue;
            wx6 wx6Var = d94Var.H;
            sk8 sk8Var3 = d94Var.Y;
            u = wx6Var.u(sk8Var3, sk8Var3.a, obj, longValue, true, false);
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
                    sk8 sk8Var4 = d94Var.Y;
                    if (S == null) {
                        if (sk8Var4.e != 1) {
                            d94Var.o0(4);
                        }
                        d94Var.O(false, true, false, true);
                    } else {
                        try {
                            if (u.equals(sk8Var4.b)) {
                                try {
                                    ux6 ux6Var = d94Var.H.i;
                                    if (ux6Var == null || !ux6Var.e || j2 == 0) {
                                        j6 = j2;
                                    } else {
                                        hp6 hp6Var = ux6Var.a;
                                        long j12 = d94Var.s.l;
                                        if (d94Var.U && j12 != -9223372036854775807L) {
                                            d94Var.T.getClass();
                                        }
                                        j6 = hp6Var.h(j2, d94Var.S);
                                    }
                                    if (gic.i0(j6) == gic.i0(d94Var.Y.s) && ((i = (sk8Var = d94Var.Y).e) == 2 || i == 3)) {
                                        j7 = sk8Var.s;
                                        i2 = 2;
                                        j8 = j7;
                                        z2 = z;
                                        r37Var2 = u;
                                        j9 = j;
                                        d94Var.Y = d94Var.x(r37Var2, j7, j9, j8, z2, i2);
                                    }
                                    z2 = z;
                                    r37Var = u;
                                    j5 = j;
                                } catch (Throwable th) {
                                    th = th;
                                    z2 = z;
                                    r37Var = u;
                                    j5 = j;
                                    j3 = j5;
                                    j4 = j2;
                                    d94Var.Y = d94Var.x(r37Var, j4, j3, j4, z2, 2);
                                    throw th;
                                }
                            } else {
                                z2 = z;
                                r37Var = u;
                                j5 = j;
                                j6 = j2;
                            }
                            d94Var.C0(wxbVar, r37Var3, wxbVar, sk8Var2.b, j10, true);
                            r37Var2 = r37Var3;
                            j9 = j10;
                            j7 = X;
                            i2 = 2;
                            j8 = j7;
                            d94Var = this;
                            d94Var.Y = d94Var.x(r37Var2, j7, j9, j8, z2, i2);
                        } catch (Throwable th2) {
                            th = th2;
                            r37Var = r37Var3;
                            j3 = j10;
                            j4 = X;
                            d94Var.Y = d94Var.x(r37Var, j4, j3, j4, z2, 2);
                            throw th;
                        }
                        X = d94Var.X(r37Var, j6, d94Var.z(), d94Var.Y.e == 4);
                        z2 |= j2 != X;
                        sk8Var2 = d94Var.Y;
                        r37Var3 = r37Var;
                        wxbVar = sk8Var2.a;
                        j10 = j5;
                    }
                }
                z2 = z;
                r37Var2 = u;
                j7 = j2;
                j9 = j;
                i2 = 2;
                j8 = j7;
                d94Var = this;
                d94Var.Y = d94Var.x(r37Var2, j7, j9, j8, z2, i2);
            } catch (Throwable th3) {
                th = th3;
                z2 = z;
                r37Var = u;
                j4 = j2;
                j3 = j;
            }
        } catch (Throwable th4) {
            th = th4;
            z2 = z;
            r37Var = u;
            j3 = j;
        }
    }

    public final long X(r37 r37Var, long j, boolean z, boolean z2) {
        wx6 wx6Var;
        byte b;
        w0();
        boolean z3 = true;
        D0(false, true);
        if (z2 || this.Y.e == 3) {
            o0(2);
        }
        ux6 ux6Var = this.H.i;
        ux6 ux6Var2 = ux6Var;
        while (ux6Var2 != null && !r37Var.equals(ux6Var2.g.a)) {
            ux6Var2 = ux6Var2.m;
        }
        if (z || ux6Var != ux6Var2 || (ux6Var2 != null && ux6Var2.p + j < 0)) {
            for (int i = 0; i < this.a.length; i++) {
                g(i);
            }
            this.u0 = -9223372036854775807L;
            if (ux6Var2 != null) {
                while (true) {
                    wx6Var = this.H;
                    if (wx6Var.i == ux6Var2) {
                        break;
                    }
                    wx6Var.a();
                }
                wx6Var.s(ux6Var2);
                ux6Var2.p = 1000000000000L;
                v2f.p(!z());
                j(this.H.d().e(), new boolean[this.a.length]);
                a0(ux6Var2);
            }
        }
        f();
        if (this.U) {
            for (ag9 ag9Var : this.a) {
                if (ag9Var.j() && ((b = ag9Var.a.b) == 2 || b == 4)) {
                    this.V = true;
                    break;
                }
            }
        }
        wx6 wx6Var2 = this.H;
        if (ux6Var2 != null) {
            wx6Var2.s(ux6Var2);
            if (!ux6Var2.e) {
                ux6Var2.g = ux6Var2.g.b(j, -9223372036854775807L);
            } else if (ux6Var2.f) {
                if (this.U) {
                    this.T.getClass();
                    if (!this.Y.a.p() && ux6Var2.g.a.equals(this.Y.b)) {
                        long j2 = ux6Var2.p + j;
                        boolean z4 = true;
                        for (ag9 ag9Var2 : this.a) {
                            if (ag9Var2.j()) {
                                sh0 d = ag9Var2.d(ux6Var2);
                                z4 &= d != null && d.I(j2);
                            }
                        }
                        if (z4) {
                            hp6 hp6Var = ux6Var2.a;
                            long j3 = this.Y.s;
                            k4a k4aVar = k4a.e;
                            if (hp6Var.h(j3, k4aVar) == ux6Var2.a.h(j, k4aVar)) {
                                z3 = false;
                            }
                        }
                    }
                }
                j = ux6Var2.a.k(j);
                ux6Var2.a.l(j - this.x);
            }
            Q(j, z3);
            C();
        } else {
            wx6Var2.b();
            Q(j, true);
        }
        s(false);
        this.h.h(2);
        return j;
    }

    public final void Y(rl8 rl8Var) {
        rl8Var.getClass();
        smb smbVar = this.h;
        if (rl8Var.e != this.r) {
            smbVar.c(15, rl8Var).b();
            return;
        }
        synchronized (rl8Var) {
        }
        try {
            rl8Var.a.d(rl8Var.c, rl8Var.d);
            rl8Var.a(true);
            int i = this.Y.e;
            if (i == 3 || i == 2) {
                smbVar.h(2);
            }
        } catch (Throwable th) {
            rl8Var.a(true);
            throw th;
        }
    }

    public final void Z(rl8 rl8Var) {
        Looper looper = rl8Var.e;
        if (looper.getThread().isAlive()) {
            this.F.a(looper, null).e(new xx3(this, rl8Var));
        } else {
            amd.f("TAG", "Trying to send message on a dead thread.");
            rl8Var.a(false);
        }
    }

    @Override // sx6
    public final void a(tx6 tx6Var) {
        this.h.c(8, tx6Var).b();
    }

    public final void a0(ux6 ux6Var) {
        for (int i = 0; i < this.a.length; i++) {
            ux6Var.h[i] = true;
        }
    }

    @Override // tkc
    public final void b(long j, long j2, cr4 cr4Var, MediaFormat mediaFormat) {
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
        eua euaVar;
        d94 d94Var;
        lf3 lf3Var = this.d;
        if (!lf3Var.j.equals(n00Var)) {
            lf3Var.j = n00Var;
            if (lf3Var.g.A0 && Build.VERSION.SDK_INT >= 32 && (euaVar = lf3Var.i) != null && euaVar.b && (d94Var = lf3Var.a) != null) {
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
                        z00.p(i, "Unidentified audio usage: ", "AudioFocusManager");
                        break;
                    case 16:
                        b = 4;
                        break;
                }
                a10Var.f = b;
                v2f.e("Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.", b != 1 || b == 0);
            }
            b = 0;
            a10Var.f = b;
            v2f.e("Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.", b != 1 || b == 0);
        }
        sk8 sk8Var = this.Y;
        boolean z2 = sk8Var.l;
        A0(a10Var.c(sk8Var.e, z2), sk8Var.n, sk8Var.m, z2);
    }

    public final void c(y84 y84Var, int i) {
        this.Z.a(1);
        e47 e47Var = this.I;
        if (i == -1) {
            i = e47Var.c.size();
        }
        u(e47Var.a(i, y84Var.a, y84Var.b), false);
    }

    public final void c0(int i) {
        for (ag9 ag9Var : this.a) {
            sh0 sh0Var = ag9Var.a;
            byte b = sh0Var.b;
            if (b == 1 || b == 2) {
                sh0Var.d(10, Integer.valueOf(i));
                sh0 sh0Var2 = ag9Var.c;
                if (sh0Var2 != null) {
                    sh0Var2.d(10, Integer.valueOf(i));
                }
            }
        }
    }

    public final void d() {
        for (ag9 ag9Var : this.a) {
            o0a o0aVar = this.U ? this.T : null;
            ag9Var.a.d(18, o0aVar);
            sh0 sh0Var = ag9Var.c;
            if (sh0Var != null) {
                sh0Var.d(18, o0aVar);
            }
        }
    }

    public final void d0(boolean z, jt2 jt2Var) {
        if (this.i0 != z) {
            this.i0 = z;
            if (!z) {
                for (ag9 ag9Var : this.a) {
                    ag9Var.n();
                }
            }
        }
        if (jt2Var != null) {
            jt2Var.e();
        }
    }

    public final boolean e() {
        if (this.P) {
            for (ag9 ag9Var : this.a) {
                if (ag9Var.g()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void e0(w84 w84Var) {
        for (ag9 ag9Var : this.a) {
            sh0 sh0Var = ag9Var.a;
            if (sh0Var.b == 4) {
                sh0Var.d(23, w84Var);
                sh0 sh0Var2 = ag9Var.c;
                if (sh0Var2 != null) {
                    sh0Var2.d(23, w84Var);
                }
            }
        }
    }

    public final void f() {
        sh0 sh0Var;
        if (this.P && e()) {
            for (ag9 ag9Var : this.a) {
                int c = ag9Var.c();
                ee3 ee3Var = this.y;
                if (ag9Var.g()) {
                    byte b = ag9Var.d;
                    byte b2 = 1;
                    boolean z = b == 5 || b == 2;
                    if (b != 5 && b != 3) {
                        b2 = 0;
                    }
                    if (z) {
                        try {
                            sh0Var = ag9Var.a;
                        } catch (RuntimeException e) {
                            amd.d("RendererHolder", "Disable prewarming failed.", e);
                        }
                    } else {
                        sh0Var = ag9Var.c;
                        sh0Var.getClass();
                    }
                    ag9Var.a(sh0Var, ee3Var);
                    try {
                        ag9Var.l(z);
                    } catch (RuntimeException e2) {
                        amd.d("RendererHolder", "Reset prewarming failed.", e2);
                    }
                    ag9Var.d = b2;
                }
                this.l0 -= c - ag9Var.c();
            }
            this.u0 = -9223372036854775807L;
        }
    }

    public final void f0(y84 y84Var) {
        this.Z.a(1);
        int i = y84Var.c;
        fqa fqaVar = y84Var.b;
        ArrayList arrayList = y84Var.a;
        if (i != -1) {
            this.m0 = new c94(new wl8(arrayList, fqaVar), y84Var.c, y84Var.d);
        }
        e47 e47Var = this.I;
        ArrayList arrayList2 = e47Var.c;
        e47Var.f(0, arrayList2.size());
        u(e47Var.a(arrayList2.size(), arrayList, fqaVar), false);
    }

    public final void g(int i) {
        ag9[] ag9VarArr = this.a;
        int c = ag9VarArr[i].c();
        ag9 ag9Var = ag9VarArr[i];
        sh0 sh0Var = ag9Var.a;
        ee3 ee3Var = this.y;
        ag9Var.a(sh0Var, ee3Var);
        sh0 sh0Var2 = ag9Var.c;
        if (sh0Var2 != null) {
            byte b = ag9Var.d;
            boolean z = true;
            if (b != 5 && b != 1 && b != 3) {
                z = false;
            }
            ag9Var.a(sh0Var2, ee3Var);
            ag9Var.l(false);
            if (z) {
                sh0 sh0Var3 = ag9Var.a;
                sh0Var2.getClass();
                sh0Var2.d(17, sh0Var3);
            }
        }
        ag9Var.d = (byte) 0;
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
        sk8 sk8Var;
        long j3;
        boolean z4;
        boolean z5;
        long j4;
        boolean z6;
        boolean z7;
        sk8 sk8Var2;
        int i2;
        byte b;
        long j5;
        vx6 e;
        ux6 ux6Var;
        long j6;
        int i3;
        ux6 d;
        ux6 d2;
        byte b2;
        ag9[] ag9VarArr;
        wx6 wx6Var;
        boolean z8;
        ux6 ux6Var2;
        ux6 ux6Var3;
        int i4;
        ux6 a;
        boolean z9;
        byte b3;
        int i5;
        int i6;
        int i7;
        boolean z10;
        ux6[] ux6VarArr;
        byte b4;
        ux6 ux6Var4;
        byte b5;
        byte b6;
        ux6 c;
        ux6 ux6Var5;
        boolean z11;
        a8c a8cVar;
        long j7;
        boolean z12;
        this.F.getClass();
        long uptimeMillis = SystemClock.uptimeMillis();
        this.h.g(2);
        sk8 sk8Var3 = this.Y;
        int i8 = sk8Var3.e;
        if (i8 == 1 || i8 == 4) {
            return;
        }
        int i9 = 0;
        if (sk8Var3.a.p() || !this.I.l) {
            j = uptimeMillis;
            i = 5;
        } else {
            this.H.r(this.n0);
            wx6 wx6Var2 = this.H;
            ux6 ux6Var6 = wx6Var2.l;
            if (ux6Var6 == null || (!ux6Var6.g.i && ux6Var6.g() && wx6Var2.l.g.e != -9223372036854775807L && wx6Var2.n < 100)) {
                wx6 wx6Var3 = this.H;
                long j8 = this.n0;
                sk8 sk8Var4 = this.Y;
                j5 = -9223372036854775807L;
                ux6 ux6Var7 = wx6Var3.l;
                if (ux6Var7 == null) {
                    j = uptimeMillis;
                    e = wx6Var3.h(sk8Var4.a, sk8Var4.b, sk8Var4.c, sk8Var4.s, -9223372036854775807L);
                } else {
                    j = uptimeMillis;
                    e = wx6Var3.e(sk8Var4.a, ux6Var7, j8);
                }
                if (e != null) {
                    wx6 wx6Var4 = this.H;
                    ux6 ux6Var8 = wx6Var4.l;
                    long j9 = ux6Var8 == null ? 1000000000000L : (ux6Var8.p + ux6Var8.g.e) - e.b;
                    int i10 = 0;
                    while (true) {
                        if (i10 >= wx6Var4.q.size()) {
                            ux6Var = null;
                            break;
                        }
                        vx6 vx6Var = ((ux6) wx6Var4.q.get(i10)).g;
                        long j10 = vx6Var.e;
                        long j11 = e.e;
                        if ((j10 == -9223372036854775807L || j10 == j11) && vx6Var.b == e.b && vx6Var.a.equals(e.a)) {
                            ux6Var = (ux6) wx6Var4.q.remove(i10);
                            break;
                        }
                        i10++;
                    }
                    if (ux6Var == null) {
                        d94 d94Var = (d94) wx6Var4.e.b;
                        sh0[] sh0VarArr = d94Var.b;
                        lf3 lf3Var = d94Var.d;
                        de3 de3Var = d94Var.f;
                        nl8 nl8Var = d94Var.L;
                        de3Var.getClass();
                        n17 n17Var = new n17(de3Var, nl8Var);
                        e47 e47Var = d94Var.I;
                        a8c a8cVar2 = d94Var.e;
                        d94Var.t0.getClass();
                        ux6Var = new ux6(sh0VarArr, j9, lf3Var, n17Var, e47Var, e, a8cVar2);
                    } else {
                        ux6Var.g = e;
                        ux6Var.p = j9;
                    }
                    ux6 ux6Var9 = wx6Var4.l;
                    if (ux6Var9 == null) {
                        wx6Var4.i = ux6Var;
                        Arrays.fill(wx6Var4.j, ux6Var);
                        Arrays.fill(wx6Var4.k, ux6Var);
                    } else if (ux6Var != ux6Var9.m) {
                        ux6Var9.b();
                        ux6Var9.m = ux6Var;
                        ux6Var9.c();
                    }
                    wx6Var4.o = null;
                    wx6Var4.l = ux6Var;
                    wx6Var4.n++;
                    wx6Var4.q();
                    if (!ux6Var.d) {
                        long j12 = e.b;
                        ux6Var.d = true;
                        ux6Var.a.o(this, j12);
                    } else if (ux6Var.e) {
                        this.h.c(8, ux6Var.a).b();
                    }
                    if (this.H.i == ux6Var) {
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
            wx6 wx6Var5 = this.H;
            long j13 = 10000000;
            if (!this.c0 && this.P && !this.v0 && !e() && (c = wx6Var5.c()) != null && c == wx6Var5.d() && (ux6Var5 = c.m) != null && (z11 = ux6Var5.e)) {
                v2f.p(z11);
                if (((long) ((ux6Var5.e() - this.n0) / this.y.i().a)) > 10000000) {
                    j6 = 10000000;
                    i3 = 0;
                } else {
                    int i11 = 0;
                    while (true) {
                        ux6[] ux6VarArr2 = wx6Var5.k;
                        if (i11 >= ux6VarArr2.length) {
                            break;
                        }
                        ux6 ux6Var10 = ux6VarArr2[i11];
                        ux6Var10.getClass();
                        ux6VarArr2[i11] = ux6Var10.m;
                        wx6Var5.q();
                        i11++;
                    }
                    ag9[] ag9VarArr2 = this.a;
                    i9 = 0;
                    ux6 c2 = wx6Var5.c();
                    if (c2 != null) {
                        a8c a8cVar3 = c2.o;
                        boolean z13 = false;
                        while (i9 < ag9VarArr2.length) {
                            if (a8cVar3.q(i9)) {
                                ag9 ag9Var = ag9VarArr2[i9];
                                if (ag9Var.c == null || ag9Var.g()) {
                                    a8cVar = a8cVar3;
                                    j7 = j13;
                                    z12 = false;
                                } else {
                                    ag9 ag9Var2 = ag9VarArr2[i9];
                                    v2f.p(!ag9Var2.g());
                                    if (ag9.k(ag9Var2.a)) {
                                        ag9Var2.d = (byte) 4;
                                    } else {
                                        sh0 sh0Var = ag9Var2.c;
                                        if (sh0Var != null && sh0Var.n != 0) {
                                            ag9Var2.d = (byte) 5;
                                        } else if (ag9Var2.d == 0) {
                                            ag9Var2.d = (byte) 2;
                                        } else {
                                            ag9Var2.d = (byte) 3;
                                        }
                                    }
                                    a8cVar = a8cVar3;
                                    j7 = j13;
                                    z12 = false;
                                    i(c2, i9, false, c2.e());
                                }
                            } else {
                                a8cVar = a8cVar3;
                                j7 = j13;
                                z12 = z13;
                            }
                            i9++;
                            z13 = z12;
                            a8cVar3 = a8cVar;
                            j13 = j7;
                        }
                        j6 = j13;
                        boolean z14 = z13;
                        i3 = z14;
                        if (e()) {
                            this.u0 = c2.a.n();
                            i3 = z14;
                            if (!c2.g()) {
                                wx6Var5.s(c2);
                                s(z14);
                                C();
                                i3 = z14;
                            }
                        }
                    }
                }
                boolean z15 = this.P;
                ag9[] ag9VarArr3 = this.a;
                wx6 wx6Var6 = this.H;
                d = wx6Var6.d();
                if (d != null) {
                    if (d.m != null && !this.c0) {
                        ux6 d3 = wx6Var6.d();
                        if (d3.e) {
                            ag9[] ag9VarArr4 = this.a;
                            int length = ag9VarArr4.length;
                            int i12 = i3;
                            while (true) {
                                if (i12 < length) {
                                    ag9 ag9Var3 = ag9VarArr4[i12];
                                    if (!ag9Var3.e(d3, ag9Var3.a) || !ag9Var3.e(d3, ag9Var3.c)) {
                                        break;
                                    } else {
                                        i12++;
                                    }
                                } else if (!e() || wx6Var6.c() != wx6Var6.d()) {
                                    ux6 ux6Var11 = d.m;
                                    if (ux6Var11.e || this.n0 >= ux6Var11.e()) {
                                        boolean z16 = d.m.e;
                                        if (z16) {
                                            v2f.p(z16);
                                        }
                                        a8c a8cVar4 = d.o;
                                        int i13 = i3;
                                        while (true) {
                                            ux6VarArr = wx6Var6.j;
                                            if (i13 >= ux6VarArr.length) {
                                                break;
                                            }
                                            ux6[] ux6VarArr3 = wx6Var6.k;
                                            ux6 ux6Var12 = ux6VarArr3[i13];
                                            ux6 ux6Var13 = ux6VarArr[i13];
                                            if (ux6Var12 == ux6Var13) {
                                                ux6Var13.getClass();
                                                ux6VarArr3[i13] = ux6Var13.m;
                                            }
                                            ux6 ux6Var14 = ux6VarArr[i13];
                                            ux6Var14.getClass();
                                            ux6VarArr[i13] = ux6Var14.m;
                                            wx6Var6.q();
                                            ux6VarArr[i13].getClass();
                                            i13++;
                                        }
                                        ux6 ux6Var15 = ux6VarArr[i3];
                                        ux6Var15.getClass();
                                        a8c a8cVar5 = ux6Var15.o;
                                        wxb wxbVar = this.Y.a;
                                        long j14 = j5;
                                        C0(wxbVar, ux6Var15.g.a, wxbVar, d.g.a, -9223372036854775807L, false);
                                        if (ux6Var15.e && ((z15 && this.u0 != j14) || ux6Var15.a.n() != j14)) {
                                            this.u0 = j14;
                                            boolean z17 = z15 && !this.v0;
                                            if (z17) {
                                                int i14 = 0;
                                                while (true) {
                                                    if (i14 >= ag9VarArr3.length) {
                                                        break;
                                                    }
                                                    boolean q = a8cVar5.q(i14);
                                                    f94[] f94VarArr = (f94[]) a8cVar5.d;
                                                    if (q && ag9VarArr3[i14].a.b != -2 && !ik7.a(f94VarArr[i14].n().t, f94VarArr[i14].n().l) && !ag9VarArr3[i14].g()) {
                                                        z17 = false;
                                                        break;
                                                    }
                                                    i14++;
                                                }
                                            }
                                            if (!z17) {
                                                long e2 = ux6Var15.e();
                                                int length2 = ag9VarArr3.length;
                                                int i15 = 0;
                                                while (i15 < length2) {
                                                    ag9 ag9Var4 = ag9VarArr3[i15];
                                                    sh0 sh0Var2 = ag9Var4.c;
                                                    sh0 sh0Var3 = ag9Var4.a;
                                                    if (ag9.k(sh0Var3) && (b6 = ag9Var4.d) != 5 && b6 != 2) {
                                                        ag9.o(sh0Var3, e2);
                                                    }
                                                    if (sh0Var2 == null || sh0Var2.n == 0 || (b5 = ag9Var4.d) == 4 || b5 == 3) {
                                                        ux6Var4 = ux6Var15;
                                                    } else {
                                                        ux6Var4 = ux6Var15;
                                                        ag9.o(sh0Var2, e2);
                                                    }
                                                    i15++;
                                                    ux6Var15 = ux6Var4;
                                                }
                                                ux6 ux6Var16 = ux6Var15;
                                                if (!ux6Var16.g()) {
                                                    wx6Var6.s(ux6Var16);
                                                    s(false);
                                                    C();
                                                }
                                            }
                                        }
                                        for (ag9 ag9Var5 : ag9VarArr3) {
                                            long e3 = ux6Var15.e();
                                            sh0 sh0Var4 = ag9Var5.a;
                                            int i16 = ag9Var5.b;
                                            boolean q2 = a8cVar4.q(i16);
                                            boolean q3 = a8cVar5.q(i16);
                                            sh0 sh0Var5 = ag9Var5.c;
                                            if (sh0Var5 == null || (b4 = ag9Var5.d) == 4 || b4 == 3 || (b4 == 0 && ag9.k(sh0Var4))) {
                                                sh0Var5 = sh0Var4;
                                            }
                                            if (q2 && !sh0Var5.E) {
                                                boolean z18 = sh0Var4.b == -2;
                                                zf9 zf9Var = ((zf9[]) a8cVar4.c)[i16];
                                                zf9 zf9Var2 = ((zf9[]) a8cVar5.c)[i16];
                                                if (!q3 || !Objects.equals(zf9Var2, zf9Var) || z18 || ag9Var5.g()) {
                                                    ag9.o(sh0Var5, e3);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else if (d.g.i || this.c0) {
                        for (ag9 ag9Var6 : ag9VarArr3) {
                            if (ag9Var6.i(d)) {
                                sh0 d4 = ag9Var6.d(d);
                                d4.getClass();
                                if (d4.m()) {
                                    long j15 = d.g.e;
                                    long j16 = (j15 == j5 || j15 == Long.MIN_VALUE) ? j5 : j15 + d.p;
                                    sh0 d5 = ag9Var6.d(d);
                                    d5.getClass();
                                    ag9.o(d5, j16);
                                }
                            }
                        }
                    }
                }
                wx6 wx6Var7 = this.H;
                d2 = wx6Var7.d();
                if (d2 != null && wx6Var7.i != d2) {
                    for (i7 = 0; i7 < this.a.length; i7++) {
                        if (!d2.h[i7]) {
                            ux6 d6 = wx6Var7.d();
                            a8c a8cVar6 = d6.o;
                            ag9[] ag9VarArr5 = this.a;
                            boolean z19 = true;
                            for (ag9 ag9Var7 : ag9VarArr5) {
                                int c3 = ag9Var7.c();
                                ee3 ee3Var = this.y;
                                int m = ag9Var7.m(ag9Var7.a, d6, a8cVar6, ee3Var);
                                int m2 = ag9Var7.m(ag9Var7.c, d6, a8cVar6, ee3Var);
                                if (m == 1) {
                                    m = m2;
                                }
                                if ((m & 2) != 0 && (z10 = this.k0) && z10) {
                                    this.k0 = false;
                                    if (this.Y.p) {
                                        this.h.h(2);
                                    }
                                }
                                this.l0 -= c3 - ag9Var7.c();
                                z19 &= (m & 1) != 0;
                            }
                            if (z19) {
                                for (int i17 = 0; i17 < ag9VarArr5.length; i17++) {
                                    if (a8cVar6.q(i17) && !ag9VarArr5[i17].i(d6)) {
                                        i(d6, i17, false, d6.e());
                                    }
                                }
                            }
                            b2 = 3;
                            if (z19) {
                                a0(wx6Var7.d());
                            }
                            ag9VarArr = this.a;
                            wx6Var = this.H;
                            z8 = false;
                            loop9: while (s0() && !this.c0 && (ux6Var2 = wx6Var.i) != null && (ux6Var3 = ux6Var2.m) != null && this.n0 >= ux6Var3.e()) {
                                for (i4 = 0; i4 < this.a.length; i4++) {
                                    if (!ux6Var3.h[i4]) {
                                        break loop9;
                                    }
                                }
                                if (z8) {
                                    E(-1);
                                }
                                this.v0 = false;
                                a = wx6Var.a();
                                a.getClass();
                                if (this.Y.b.a.equals(a.g.a.a)) {
                                    r37 r37Var = this.Y.b;
                                    if (r37Var.b == -1) {
                                        r37 r37Var2 = a.g.a;
                                        if (r37Var2.b == -1 && r37Var.e != r37Var2.e) {
                                            z9 = true;
                                            vx6 vx6Var2 = a.g;
                                            r37 r37Var3 = vx6Var2.a;
                                            boolean z20 = z9;
                                            long j17 = vx6Var2.b;
                                            b3 = b2;
                                            this.Y = x(r37Var3, j17, vx6Var2.d, j17, !z20, 0);
                                            P();
                                            B0();
                                            for (i5 = 0; i5 < ag9VarArr.length; i5++) {
                                                if ((!this.P ? false : this.a[i5].g()) && a == wx6Var.k[i5]) {
                                                    ag9 ag9Var8 = ag9VarArr[i5];
                                                    byte b7 = ag9Var8.d;
                                                    if (b7 == 4 || b7 == 5) {
                                                        boolean z21 = b7 == 5;
                                                        sh0 sh0Var6 = ag9Var8.a;
                                                        sh0 sh0Var7 = ag9Var8.c;
                                                        if (z21) {
                                                            sh0Var7.getClass();
                                                            sh0Var7.d(17, sh0Var6);
                                                        } else {
                                                            sh0Var7.getClass();
                                                            sh0Var6.d(17, sh0Var7);
                                                        }
                                                        ag9Var8.d = ag9Var8.d == 5 ? (byte) 0 : (byte) 1;
                                                    } else if (b7 == 2) {
                                                        ag9Var8.d = (byte) 0;
                                                    } else if (b7 == b3) {
                                                        ag9Var8.d = (byte) 1;
                                                    }
                                                }
                                            }
                                            if (this.Y.e == b3) {
                                                u0();
                                            }
                                            a8c a8cVar7 = wx6Var.i.o;
                                            for (i6 = 0; i6 < ag9VarArr.length; i6++) {
                                                if (a8cVar7.q(i6)) {
                                                    ag9 ag9Var9 = ag9VarArr[i6];
                                                    sh0 sh0Var8 = ag9Var9.c;
                                                    sh0 sh0Var9 = ag9Var9.a;
                                                    if (ag9.k(sh0Var9)) {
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
                                vx6 vx6Var22 = a.g;
                                r37 r37Var32 = vx6Var22.a;
                                boolean z202 = z9;
                                long j172 = vx6Var22.b;
                                b3 = b2;
                                this.Y = x(r37Var32, j172, vx6Var22.d, j172, !z202, 0);
                                P();
                                B0();
                                while (i5 < ag9VarArr.length) {
                                }
                                if (this.Y.e == b3) {
                                }
                                a8c a8cVar72 = wx6Var.i.o;
                                while (i6 < ag9VarArr.length) {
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
                ag9VarArr = this.a;
                wx6Var = this.H;
                z8 = false;
                loop9: while (s0()) {
                    while (i4 < this.a.length) {
                    }
                    if (z8) {
                    }
                    this.v0 = false;
                    a = wx6Var.a();
                    a.getClass();
                    if (this.Y.b.a.equals(a.g.a.a)) {
                    }
                    z9 = false;
                    vx6 vx6Var222 = a.g;
                    r37 r37Var322 = vx6Var222.a;
                    boolean z2022 = z9;
                    long j1722 = vx6Var222.b;
                    b3 = b2;
                    this.Y = x(r37Var322, j1722, vx6Var222.d, j1722, !z2022, 0);
                    P();
                    B0();
                    while (i5 < ag9VarArr.length) {
                    }
                    if (this.Y.e == b3) {
                    }
                    a8c a8cVar722 = wx6Var.i.o;
                    while (i6 < ag9VarArr.length) {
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
            ag9[] ag9VarArr32 = this.a;
            wx6 wx6Var62 = this.H;
            d = wx6Var62.d();
            if (d != null) {
            }
            wx6 wx6Var72 = this.H;
            d2 = wx6Var72.d();
            if (d2 != null) {
                while (i7 < this.a.length) {
                }
            }
            b2 = 3;
            ag9VarArr = this.a;
            wx6Var = this.H;
            z8 = false;
            loop9: while (s0()) {
            }
            i = 5;
            this.t0.getClass();
        }
        ux6 ux6Var17 = this.H.i;
        long j18 = j;
        if (ux6Var17 == null) {
            U(j18);
            return;
        }
        Trace.beginSection("doSomeWork");
        B0();
        if (ux6Var17.e) {
            this.F.getClass();
            this.o0 = gic.T(SystemClock.elapsedRealtime());
            ux6Var17.a.l(this.Y.s - this.x);
            int i18 = 0;
            boolean z22 = false;
            z = true;
            z2 = true;
            while (true) {
                ag9[] ag9VarArr6 = this.a;
                if (i18 >= ag9VarArr6.length) {
                    break;
                }
                ag9 ag9Var10 = ag9VarArr6[i18];
                if (ag9Var10.c() == 0) {
                    G(i18, false);
                } else {
                    long j19 = this.n0;
                    long j20 = this.o0;
                    sh0 sh0Var10 = ag9Var10.c;
                    sh0 sh0Var11 = ag9Var10.a;
                    if (ag9.k(sh0Var11)) {
                        sh0Var11.B(j19, j20);
                    }
                    if (sh0Var10 != null && sh0Var10.n != 0) {
                        sh0Var10.B(j19, j20);
                    }
                    boolean z23 = z2 && ag9Var10.f();
                    boolean z24 = (this.V && ag9Var10.j() && ((b = ag9Var10.a.b) == 2 || b == 4) && !ag9Var10.f()) ? true : z22;
                    sh0 d7 = ag9Var10.d(ux6Var17);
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
            ux6Var17.a.j();
            z = true;
            z2 = true;
        }
        long j21 = ux6Var17.g.e;
        if (z2 && ux6Var17.e) {
            j2 = -9223372036854775807L;
            if (j21 == -9223372036854775807L || j21 <= this.Y.s) {
                z3 = true;
                if (z3 && this.c0) {
                    this.c0 = false;
                    int i19 = this.Y.n;
                    this.Z.a(0);
                    A0(this.Q.c(this.Y.e, false), i19, i, false);
                }
                if (z3 || !ux6Var17.g.i) {
                    sk8Var = this.Y;
                    if (sk8Var.e != 2) {
                        wx6 wx6Var8 = this.H;
                        if (this.l0 == 0) {
                            z6 = B();
                            j3 = j2;
                        } else {
                            if (z) {
                                if (sk8Var.g) {
                                    ux6 ux6Var18 = wx6Var8.i;
                                    long j22 = t0(sk8Var.a, ux6Var18.g.a) ? this.J.h : j2;
                                    ux6 ux6Var19 = wx6Var8.l;
                                    boolean z26 = ux6Var19.g() && ux6Var19.g.i;
                                    boolean z27 = ux6Var19.g.a.c() && !ux6Var19.e;
                                    if (!z26 && !z27) {
                                        long n = n(ux6Var19.d());
                                        de3 de3Var2 = this.f;
                                        nl8 nl8Var2 = this.L;
                                        wxb wxbVar2 = this.Y.a;
                                        r37 r37Var4 = ux6Var18.g.a;
                                        float f = this.y.i().a;
                                        j3 = j2;
                                        boolean z28 = this.Y.l;
                                        boolean z29 = this.d0;
                                        de3Var2.getClass();
                                        long j23 = j22;
                                        ww6 ww6Var = wxbVar2.m(wxbVar2.g(r37Var4.a, de3Var2.b).c, de3Var2.a, 0L).b.b;
                                        if (ww6Var != null) {
                                            String scheme = ww6Var.a.getScheme();
                                            if (TextUtils.isEmpty(scheme) || de3.q.contains(scheme)) {
                                                z5 = true;
                                                long H = gic.H(n, f);
                                                j4 = !z29 ? z5 ? de3Var2.k : de3Var2.j : z5 ? de3Var2.i : de3Var2.h;
                                                if (j23 != j3) {
                                                    j4 = Math.min(j23 / 2, j4);
                                                }
                                                if (j4 > 0 && H < j4) {
                                                    if (!(!z5 ? de3Var2.l : false)) {
                                                        int b8 = de3Var2.b(nl8Var2);
                                                        ce3 ce3Var = (ce3) de3Var2.o.get(nl8Var2);
                                                        ce3Var.getClass();
                                                    }
                                                }
                                                z6 = true;
                                            }
                                        }
                                        z5 = false;
                                        long H2 = gic.H(n, f);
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
                                        ag9[] ag9VarArr7 = this.a;
                                        if (i20 >= ag9VarArr7.length) {
                                            break;
                                        }
                                        if (ag9VarArr7[i20].i(ux6Var17)) {
                                            F(i20);
                                        }
                                        i20++;
                                    }
                                    sk8 sk8Var5 = this.Y;
                                    if (!sk8Var5.g && sk8Var5.r < 500000 && y(this.H.l) && s0()) {
                                        long j24 = this.s0;
                                        qmb qmbVar = this.F;
                                        if (j24 == -9223372036854775807L) {
                                            qmbVar.getClass();
                                            this.s0 = SystemClock.elapsedRealtime();
                                        } else {
                                            qmbVar.getClass();
                                            if (SystemClock.elapsedRealtime() - this.s0 >= 4000) {
                                                throw new ujb(0, 4000);
                                            }
                                        }
                                        boolean z30 = (s0() || this.Y.e != 3) ? false : z4;
                                        z7 = (!this.k0 && this.j0 && z30) ? z4 : false;
                                        sk8Var2 = this.Y;
                                        if (sk8Var2.p != z7) {
                                            sk8Var2 = sk8Var2.i(z7);
                                            this.Y = sk8Var2;
                                        }
                                        this.j0 = false;
                                        if (!z7 && (i2 = sk8Var2.e) != 4 && (z30 || i2 == 2 || (i2 == 3 && this.l0 != 0))) {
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
                                sk8Var2 = this.Y;
                                if (sk8Var2.p != z7) {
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
                            for (ux6 ux6Var20 = this.H.i; ux6Var20 != null; ux6Var20 = ux6Var20.m) {
                                for (f94 f94Var : (f94[]) ux6Var20.o.d) {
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
                    sk8Var2 = this.Y;
                    if (sk8Var2.p != z7) {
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
                sk8Var2 = this.Y;
                if (sk8Var2.p != z7) {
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
        sk8Var = this.Y;
        if (sk8Var.e != 2) {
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
        sk8Var2 = this.Y;
        if (sk8Var2.p != z7) {
        }
        this.j0 = false;
        if (!z7) {
        }
        Trace.endSection();
    }

    public final void h0(tk8 tk8Var) {
        this.h.g(16);
        ee3 ee3Var = this.y;
        ee3Var.c(tk8Var);
        tk8 i = ee3Var.i();
        w(i, i.a, true, true);
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        smb smbVar;
        int i;
        ux6 ux6Var;
        r37 r37Var;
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
                    W((c94) message.obj);
                    break;
                case 4:
                    h0((tk8) message.obj);
                    break;
                case 5:
                    this.S = (k4a) message.obj;
                    break;
                case 6:
                    v0(false, true);
                    break;
                case 7:
                    K((jt2) message.obj);
                    return true;
                case 8:
                    v((tx6) message.obj);
                    break;
                case 9:
                    q((tx6) message.obj);
                    break;
                case 10:
                    this.d.i((z7c) message.obj);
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
                    Y((rl8) message.obj);
                    break;
                case 15:
                    Z((rl8) message.obj);
                    break;
                case 16:
                    tk8 tk8Var = (tk8) message.obj;
                    w(tk8Var, tk8Var.a, true, false);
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
                    M(message.arg1, message.arg2, (fqa) message.obj);
                    break;
                case 21:
                    n0((fqa) message.obj);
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
                case ds7.S /* 30 */:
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
                    p0((tkc) message.obj);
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
                    l0((o0a) message.obj);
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
        } catch (f38 e) {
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
        } catch (f84 e2) {
            e = e2;
            byte b2 = e.d;
            wx6 wx6Var = this.H;
            if (b2 == 1 && e.r == null) {
                ag9 ag9Var = this.a[e.f];
                ux6 ux6Var2 = wx6Var.i;
                while (true) {
                    if (ux6Var2 == null) {
                        ux6Var2 = wx6Var.d();
                        break;
                    }
                    if (ag9Var.i(ux6Var2)) {
                        break;
                    }
                    ux6Var2 = ux6Var2.m;
                }
                if (ux6Var2 != null) {
                    e = e.a(ux6Var2.g.a);
                }
            }
            int i4 = e.f;
            byte b3 = e.d;
            smb smbVar2 = this.h;
            if (b3 == 1 && (r37Var = e.r) != null && A(i4, r37Var)) {
                this.v0 = true;
                f();
                ux6 k = wx6Var.k(i4);
                ux6 ux6Var3 = wx6Var.i;
                if (ux6Var3 != k) {
                    while (ux6Var3 != null) {
                        ux6 ux6Var4 = ux6Var3.m;
                        if (ux6Var4 == k) {
                            break;
                        }
                        ux6Var3 = ux6Var4;
                    }
                }
                wx6Var.s(ux6Var3);
                if (this.Y.e != 4) {
                    C();
                    smbVar2.h(2);
                }
            } else {
                f84 f84Var = this.r0;
                if (f84Var != null) {
                    f84Var.addSuppressed(e);
                    e = this.r0;
                }
                if (e.d != 1 || wx6Var.i == wx6Var.f()) {
                    smbVar = smbVar2;
                } else {
                    ux6 ux6Var5 = wx6Var.i;
                    while (true) {
                        if (ux6Var5 == null) {
                            ux6Var5 = wx6Var.d();
                            break;
                        }
                        if (ux6Var5.g.a.equals(e.r)) {
                            break;
                        }
                        ux6Var5 = ux6Var5.m;
                    }
                    while (true) {
                        ux6Var = wx6Var.i;
                        if (ux6Var == ux6Var5) {
                            break;
                        }
                        wx6Var.a();
                    }
                    v2f.k(ux6Var);
                    E(message.what);
                    vx6 vx6Var = ux6Var.g;
                    r37 r37Var2 = vx6Var.a;
                    long j = vx6Var.b;
                    smbVar = smbVar2;
                    this.Y = x(r37Var2, j, vx6Var.d, j, true, 0);
                }
                if (e.s && (this.r0 == null || (i = e.a) == 5004 || i == 5003)) {
                    amd.g("ExoPlayerImplInternal", "Recoverable renderer error", e);
                    if (this.r0 == null) {
                        this.r0 = e;
                    }
                    rmb c = smbVar.c(25, e);
                    Handler handler = smbVar.a;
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
        } catch (hi0 e3) {
            r(e3, 1002);
        } catch (j93 e4) {
            r(e4, e4.a);
        } catch (RuntimeException e5) {
            f84 f84Var2 = new f84(2, e5, ((e5 instanceof IllegalStateException) || (e5 instanceof IllegalArgumentException)) ? 1004 : 1000);
            amd.d("ExoPlayerImplInternal", "Playback error", f84Var2);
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

    public final void i(ux6 ux6Var, int i, boolean z, long j) {
        ag9 ag9Var = this.a[i];
        boolean j2 = ag9Var.j();
        sh0 sh0Var = ag9Var.a;
        if (j2) {
            return;
        }
        boolean z2 = ux6Var == this.H.i;
        a8c a8cVar = ux6Var.o;
        zf9 zf9Var = ((zf9[]) a8cVar.c)[i];
        f94 f94Var = ((f94[]) a8cVar.d)[i];
        boolean z3 = s0() && this.Y.e == 3;
        boolean z4 = !z && z3;
        this.l0++;
        jy9 jy9Var = ux6Var.c[i];
        long j3 = ux6Var.p;
        r37 r37Var = ux6Var.g.a;
        sh0 sh0Var2 = ag9Var.c;
        int length = f94Var != null ? f94Var.length() : 0;
        cr4[] cr4VarArr = new cr4[length];
        for (int i2 = 0; i2 < length; i2++) {
            f94Var.getClass();
            cr4VarArr[i2] = f94Var.i(i2);
        }
        byte b = ag9Var.d;
        ee3 ee3Var = this.y;
        if (b == 0 || b == 2 || b == 5) {
            ag9Var.e = true;
            v2f.p(sh0Var.n == 0);
            sh0Var.d = zf9Var;
            sh0Var.H = r37Var;
            sh0Var.n = (byte) 1;
            sh0Var.r(z4, z2);
            sh0Var.C(cr4VarArr, jy9Var, j, j3, r37Var);
            sh0Var.D(j, z4, true);
            ee3Var.f(sh0Var);
        } else {
            ag9Var.f = true;
            sh0Var2.getClass();
            v2f.p(sh0Var2.n == 0);
            sh0Var2.d = zf9Var;
            sh0Var2.H = r37Var;
            sh0Var2.n = (byte) 1;
            sh0Var2.r(z4, z2);
            sh0Var2.C(cr4VarArr, jy9Var, j, j3, r37Var);
            sh0Var2.D(j, z4, true);
            ee3Var.f(sh0Var2);
        }
        x84 x84Var = new x84(this);
        sh0 d = ag9Var.d(ux6Var);
        d.getClass();
        d.d(11, x84Var);
        if (z3 && z2) {
            ag9Var.p();
        }
    }

    public final void i0(h84 h84Var) {
        this.t0 = h84Var;
        wxb wxbVar = this.Y.a;
        wx6 wx6Var = this.H;
        wx6Var.getClass();
        h84Var.getClass();
        if (wx6Var.q.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < wx6Var.q.size(); i++) {
            ((ux6) wx6Var.q.get(i)).i();
        }
        wx6Var.q = arrayList;
        wx6Var.m = null;
        wx6Var.p();
    }

    public final void j(long j, boolean[] zArr) {
        ag9[] ag9VarArr;
        d94 d94Var;
        long j2;
        v2f.p(!z());
        ux6 d = this.H.d();
        a8c a8cVar = d.o;
        int i = 0;
        while (true) {
            ag9VarArr = this.a;
            if (i >= ag9VarArr.length) {
                break;
            }
            if (!a8cVar.q(i)) {
                ag9VarArr[i].n();
            }
            i++;
        }
        int i2 = 0;
        while (i2 < ag9VarArr.length) {
            if (!a8cVar.q(i2) || ag9VarArr[i2].i(d)) {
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
        wxb wxbVar = this.Y.a;
        wx6 wx6Var = this.H;
        wx6Var.g = i;
        int w = wx6Var.w(wxbVar);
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
            return gic.T(gic.E(vxbVar.f) - vxbVar.e) - (j + txbVar.e);
        }
        return -9223372036854775807L;
    }

    public final void k0(boolean z) {
        if (!z) {
            c94 c94Var = this.W;
            smb smbVar = this.h;
            if (c94Var != null && this.V && !smbVar.a.hasMessages(37)) {
                this.X++;
            }
            int i = this.X;
            if (i > 0) {
                this.O.e(new en3((Object) this, i, (byte) 7));
            }
            this.X = 0;
            this.V = false;
            smbVar.g(37);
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

    public final Pair l(wxb wxbVar) {
        long j = 0;
        if (wxbVar.p()) {
            return Pair.create(sk8.u, 0L);
        }
        int a = wxbVar.a(this.h0);
        Pair i = wxbVar.i(this.s, this.w, a, -9223372036854775807L);
        r37 u = this.H.u(this.Y, wxbVar, i.first, 0L, true, false);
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

    public final void l0(o0a o0aVar) {
        this.T = o0aVar;
        d();
    }

    public final long m(ux6 ux6Var, int i) {
        if (ux6Var == null) {
            return 0L;
        }
        if (ux6Var.e) {
            ag9[] ag9VarArr = this.a;
            if (ag9VarArr[i].i(ux6Var)) {
                sh0 d = ag9VarArr[i].d(ux6Var);
                Objects.requireNonNull(d);
                return d.y;
            }
        }
        return ux6Var.p;
    }

    public final void m0(boolean z) {
        this.h0 = z;
        wxb wxbVar = this.Y.a;
        wx6 wx6Var = this.H;
        wx6Var.h = z;
        int w = wx6Var.w(wxbVar);
        if ((w & 1) != 0) {
            V(true);
        } else if ((w & 2) != 0) {
            f();
        }
        s(false);
    }

    public final long n(long j) {
        ux6 ux6Var = this.H.l;
        if (ux6Var == null) {
            return 0L;
        }
        return Math.max(0L, j - (this.n0 - ux6Var.p));
    }

    public final void n0(fqa fqaVar) {
        this.Z.a(1);
        e47 e47Var = this.I;
        int size = e47Var.c.size();
        if (fqaVar.c() != size) {
            fqaVar = fqaVar.a().b(0, size);
        }
        e47Var.k = fqaVar;
        u(e47Var.b(), false);
    }

    public final void o(int i) {
        sk8 sk8Var = this.Y;
        A0(i, sk8Var.n, sk8Var.m, sk8Var.l);
    }

    public final void o0(int i) {
        sk8 sk8Var = this.Y;
        if (sk8Var.e != i) {
            if (i != 2) {
                this.s0 = -9223372036854775807L;
            }
            if (i != 3 && sk8Var.p) {
                sk8Var = sk8Var.i(false);
                this.Y = sk8Var;
            }
            this.Y = sk8Var.h(i);
        }
    }

    public final void p() {
        r0(this.w0);
    }

    public final void p0(tkc tkcVar) {
        for (ag9 ag9Var : this.a) {
            sh0 sh0Var = ag9Var.a;
            byte b = sh0Var.b;
            if (b == 2 || b == 4) {
                sh0Var.d(7, tkcVar);
                sh0 sh0Var2 = ag9Var.c;
                if (sh0Var2 != null) {
                    sh0Var2.d(7, tkcVar);
                }
            }
        }
    }

    public final void q(tx6 tx6Var) {
        wx6 wx6Var = this.H;
        ux6 ux6Var = wx6Var.l;
        if (ux6Var != null && ux6Var.a == tx6Var) {
            wx6Var.r(this.n0);
            C();
            return;
        }
        ux6 ux6Var2 = wx6Var.m;
        if (ux6Var2 == null || ux6Var2.a != tx6Var) {
            return;
        }
        D();
    }

    public final void q0(Object obj, jt2 jt2Var) {
        for (ag9 ag9Var : this.a) {
            sh0 sh0Var = ag9Var.a;
            if (sh0Var.b == 2) {
                byte b = ag9Var.d;
                if (b == 5 || b == 3 || b == 1) {
                    sh0 sh0Var2 = ag9Var.c;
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
        ux6 ux6Var = this.H.i;
        if (ux6Var != null) {
            f84Var = f84Var.a(ux6Var.g.a);
        }
        amd.d("ExoPlayerImplInternal", "Playback error", f84Var);
        v0(false, false);
        this.Y = this.Y.f(f84Var);
    }

    public final void r0(float f) {
        this.w0 = f;
        float f2 = f * this.Q.g;
        for (ag9 ag9Var : this.a) {
            sh0 sh0Var = ag9Var.a;
            if (sh0Var.b == 1) {
                sh0Var.d(2, Float.valueOf(f2));
                sh0 sh0Var2 = ag9Var.c;
                if (sh0Var2 != null) {
                    sh0Var2.d(2, Float.valueOf(f2));
                }
            }
        }
    }

    public final void s(boolean z) {
        ux6 ux6Var = this.H.l;
        r37 r37Var = ux6Var == null ? this.Y.b : ux6Var.g.a;
        boolean equals = this.Y.k.equals(r37Var);
        if (!equals) {
            this.Y = this.Y.c(r37Var);
        }
        sk8 sk8Var = this.Y;
        sk8Var.q = ux6Var == null ? sk8Var.s : ux6Var.d();
        sk8 sk8Var2 = this.Y;
        sk8Var2.r = n(sk8Var2.q);
        if ((!equals || z) && ux6Var != null && ux6Var.e) {
            y0(ux6Var.g.a, ux6Var.o);
        }
    }

    public final boolean s0() {
        sk8 sk8Var = this.Y;
        return sk8Var.l && sk8Var.n == 0;
    }

    @Override // tda
    public final void t(uda udaVar) {
        this.h.c(9, (tx6) udaVar).b();
    }

    public final boolean t0(wxb wxbVar, r37 r37Var) {
        if (r37Var.c() || wxbVar.p()) {
            return false;
        }
        int i = wxbVar.g(r37Var.a, this.w).c;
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
        wx6 wx6Var;
        boolean z2;
        r37 r37Var;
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
        sk8 sk8Var;
        txb txbVar;
        boolean z7;
        wx6 wx6Var2;
        long j4;
        wxb wxbVar3;
        long j5;
        long j6;
        int i4;
        wxb wxbVar4;
        b94 b94Var;
        int i5;
        long longValue;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        wxb wxbVar5;
        r37 r37Var2;
        ag9[] ag9VarArr;
        wx6 wx6Var3;
        boolean z12;
        long j7;
        long j8;
        sk8 sk8Var2 = this.Y;
        c94 c94Var = this.m0;
        wx6 wx6Var4 = this.H;
        int i6 = this.g0;
        boolean z13 = this.h0;
        vxb vxbVar2 = this.s;
        txb txbVar2 = this.w;
        boolean z14 = this.R;
        if (wxbVar.p()) {
            r37 r37Var3 = sk8.u;
            boolean z15 = (r37Var3.equals(sk8Var2.b) && sk8Var2.s == 0) ? false : true;
            wxbVar3 = wxbVar;
            b94Var = new b94(r37Var3, 0L, -9223372036854775807L, false, true, false, z15, z15 && z && !sk8Var2.a.p() && !sk8Var2.a.g(sk8Var2.b.a, txbVar2).f, 4);
        } else {
            r37 r37Var4 = sk8Var2.b;
            Object obj = r37Var4.a;
            wxb wxbVar6 = sk8Var2.a;
            if (wxbVar6.p() || wxbVar6.g(r37Var4.a, txbVar2).f) {
                wx6Var = wx6Var4;
                z2 = true;
            } else {
                wx6Var = wx6Var4;
                z2 = false;
            }
            long j9 = (sk8Var2.b.c() || z2) ? sk8Var2.c : sk8Var2.s;
            if (c94Var != null) {
                r37Var = r37Var4;
                j = 1;
                wxbVar2 = wxbVar;
                Pair S = S(wxbVar2, c94Var, true, i6, z13, vxbVar2, txbVar2);
                if (S == null) {
                    i = wxbVar2.a(z13);
                    longValue = j9;
                    z11 = true;
                    z10 = false;
                    z9 = false;
                } else {
                    long j10 = c94Var.c;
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
                    z9 = sk8Var2.e == 4;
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
                r37Var = r37Var4;
                j = 1;
                wxbVar2 = wxbVar;
                if (sk8Var2.a.p()) {
                    i = wxbVar2.a(z13);
                    vxbVar = vxbVar2;
                } else if (wxbVar2.b(obj) == -1) {
                    int T = T(vxbVar2, txbVar2, i6, z13, obj, sk8Var2.a, wxbVar2);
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
                        sk8Var2.a.g(r37Var.a, txbVar2);
                        if (sk8Var2.a.m(txbVar2.c, vxbVar, 0L).m == sk8Var2.a.b(r37Var.a)) {
                            Pair i8 = wxbVar2.i(vxbVar, txbVar2, wxbVar2.g(obj, txbVar2).c, j9 + txbVar2.e);
                            obj = i8.first;
                            j3 = ((Long) i8.second).longValue();
                        } else if (wxbVar2.g(obj, txbVar2).d != -9223372036854775807L) {
                            j3 = gic.j(j9, 0L, txbVar2.d - 1);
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
                sk8Var = sk8Var2;
                txbVar = txbVar2;
                z7 = z14;
                wx6Var2 = wx6Var;
                j4 = -9223372036854775807L;
            } else {
                sk8Var = sk8Var2;
                txbVar = txbVar2;
                z7 = z14;
                wx6Var2 = wx6Var;
                j4 = j2;
            }
            Object obj3 = obj;
            r37 u = wx6Var2.u(sk8Var, wxbVar, obj3, j2, z7, z2);
            sk8 sk8Var3 = sk8Var;
            wxbVar3 = wxbVar;
            int i10 = u.e;
            boolean z16 = i10 == i2 || ((i5 = r37Var.e) != i2 && i10 >= i5);
            boolean equals = r37Var.a.equals(obj3);
            boolean z17 = equals && !r37Var.c() && !u.c() && z16;
            if (!z2 && j9 == j4) {
                Object obj4 = r37Var.a;
                int i11 = r37Var.b;
                if (obj4.equals(u.a)) {
                    wxbVar3.g(u.a, txbVar);
                    if (r37Var.c()) {
                        txbVar.g(i11);
                    }
                    if (u.c()) {
                        txbVar.g(u.b);
                    }
                }
            }
            if (z17) {
                u = r37Var;
            }
            if (!u.c()) {
                if (equals && r37Var.c()) {
                    wxbVar3.g(obj3, txbVar).getClass();
                    ca a = ea.c.a(r37Var.b);
                    a.getClass();
                    long j12 = sk8Var3.c;
                    if (j12 == -9223372036854775807L || 0 > j12) {
                        int i12 = a.a;
                        int i13 = r37Var.c;
                        if (i12 > i13 && a.d[i13] == 2) {
                            long j13 = wxbVar3.g(obj3, txbVar).d;
                            j5 = j13 != -9223372036854775807L ? Math.min(j13 - j, j2) : j2;
                            j6 = j5;
                        }
                    }
                }
                j5 = j2;
                j6 = j4;
            } else if (u.equals(r37Var)) {
                j6 = j4;
                j5 = sk8Var3.s;
            } else {
                wxbVar3.g(u.a, txbVar);
                if (u.c == txbVar.e(u.b)) {
                    ea eaVar = ea.c;
                }
                j6 = j4;
                j5 = 0;
            }
            boolean z18 = (u.equals(sk8Var3.b) && j5 == sk8Var3.s) ? false : true;
            int i14 = wxbVar3.b(sk8Var3.b.a) == -1 ? 4 : 3;
            Object obj5 = u.a;
            Object obj6 = sk8Var3.b.a;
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
                    b94Var = new b94(u, j5, j6, z3, z4, z5, z18, (z18 || !z || sk8Var3.a.p() || sk8Var3.a.g(sk8Var3.b.a, txbVar).f) ? false : true, i4);
                }
            }
            i4 = i14;
            wxbVar4 = wxbVar7;
            b94Var = new b94(u, j5, j6, z3, z4, z5, z18, (z18 || !z || sk8Var3.a.p() || sk8Var3.a.g(sk8Var3.b.a, txbVar).f) ? false : true, i4);
        }
        r37 r37Var5 = b94Var.a;
        long j14 = b94Var.b;
        try {
            if (b94Var.e) {
                if (this.Y.e != 1) {
                    o0(4);
                }
                O(false, false, false, true);
            }
            ag9[] ag9VarArr2 = this.a;
            int length = ag9VarArr2.length;
            int i17 = 0;
            wxb wxbVar8 = wxbVar4;
            while (i17 < length) {
                ag9 ag9Var = ag9VarArr2[i17];
                sh0 sh0Var = ag9Var.a;
                boolean equals3 = sh0Var.G.equals(wxbVar3);
                if (equals3 == 0) {
                    sh0Var.G = wxbVar3;
                    sh0Var.J();
                    sh0Var.z();
                }
                sh0 sh0Var2 = ag9Var.c;
                if (sh0Var2 != null && !sh0Var2.G.equals(wxbVar3)) {
                    sh0Var2.G = wxbVar3;
                    sh0Var2.J();
                    sh0Var2.z();
                }
                i17++;
                wxbVar8 = equals3;
            }
            try {
                if (b94Var.g) {
                    wxb wxbVar9 = wxbVar3;
                    if (!wxbVar9.p()) {
                        try {
                            for (ux6 ux6Var = this.H.i; ux6Var != null; ux6Var = ux6Var.m) {
                                if (ux6Var.g.a.equals(r37Var5)) {
                                    ux6Var.g = this.H.l(wxbVar9, ux6Var.g);
                                }
                            }
                            r37Var2 = r37Var5;
                            try {
                                j14 = X(r37Var2, j14, z(), b94Var.d);
                                sk8 sk8Var4 = this.Y;
                                r37 r37Var6 = r37Var2;
                                C0(wxbVar, r37Var6, sk8Var4.a, sk8Var4.b, !b94Var.f ? j14 : -9223372036854775807L, false);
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
                                    this.Y = x(r37Var6, j8, j15, j7, z12, b94Var.i);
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
                                sk8 sk8Var5 = this.Y;
                                wxb wxbVar10 = sk8Var5.a;
                                r37 r37Var7 = sk8Var5.b;
                                r37 r37Var8 = r37Var2;
                                C0(wxbVar5, r37Var8, wxbVar10, r37Var7, !b94Var.f ? j14 : -9223372036854775807L, false);
                                if (!b94Var.g) {
                                }
                                long j16 = b94Var.c;
                                boolean z19 = b94Var.h;
                                this.Y = x(r37Var8, j14, j16, !z19 ? j14 : this.Y.d, z19, b94Var.i);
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
                            r37Var2 = r37Var5;
                        }
                    }
                } else {
                    try {
                        long[] jArr = new long[this.a.length];
                        int i18 = 0;
                        while (true) {
                            ag9VarArr = this.a;
                            if (i18 >= ag9VarArr.length) {
                                break;
                            }
                            jArr[i18] = m(this.H.j[i18], i18);
                            i18++;
                        }
                        long[] jArr2 = new long[ag9VarArr.length];
                        int i19 = 0;
                        while (true) {
                            int length2 = this.a.length;
                            wx6Var3 = this.H;
                            if (i19 >= length2) {
                                break;
                            }
                            jArr2[i19] = m(wx6Var3.k[i19], i19);
                            i19++;
                        }
                        int x = wx6Var3.x(wxbVar3, this.n0, jArr, jArr2);
                        if ((x & 1) != 0) {
                            V(false);
                        } else if ((x & 2) != 0) {
                            f();
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        wxbVar8 = wxbVar3;
                        wxbVar5 = wxbVar8;
                        r37Var2 = r37Var5;
                        sk8 sk8Var52 = this.Y;
                        wxb wxbVar102 = sk8Var52.a;
                        r37 r37Var72 = sk8Var52.b;
                        r37 r37Var82 = r37Var2;
                        C0(wxbVar5, r37Var82, wxbVar102, r37Var72, !b94Var.f ? j14 : -9223372036854775807L, false);
                        if (!b94Var.g || b94Var.c != this.Y.c) {
                            long j162 = b94Var.c;
                            boolean z192 = b94Var.h;
                            this.Y = x(r37Var82, j14, j162, !z192 ? j14 : this.Y.d, z192, b94Var.i);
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
                r37Var2 = r37Var5;
                sk8 sk8Var42 = this.Y;
                r37 r37Var62 = r37Var2;
                C0(wxbVar, r37Var62, sk8Var42.a, sk8Var42.b, !b94Var.f ? j14 : -9223372036854775807L, false);
                if (!b94Var.g) {
                }
                long j152 = b94Var.c;
                z12 = b94Var.h;
                if (z12) {
                }
                this.Y = x(r37Var62, j8, j152, j7, z12, b94Var.i);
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
        ux6 ux6Var = this.H.i;
        if (ux6Var == null) {
            return;
        }
        a8c a8cVar = ux6Var.o;
        int i = 0;
        while (true) {
            ag9[] ag9VarArr = this.a;
            if (i >= ag9VarArr.length) {
                return;
            }
            if (a8cVar.q(i)) {
                ag9VarArr[i].p();
            }
            i++;
        }
    }

    public final void v(tx6 tx6Var) {
        ux6 ux6Var;
        d94 d94Var;
        wx6 wx6Var = this.H;
        ux6 ux6Var2 = wx6Var.l;
        ee3 ee3Var = this.y;
        if (ux6Var2 == null || ux6Var2.a != tx6Var) {
            int i = 0;
            while (true) {
                if (i >= wx6Var.q.size()) {
                    ux6Var = null;
                    break;
                }
                ux6Var = (ux6) wx6Var.q.get(i);
                if (ux6Var.a == tx6Var) {
                    break;
                } else {
                    i++;
                }
            }
            if (ux6Var != null) {
                v2f.p(!ux6Var.e);
                float f = ee3Var.i().a;
                sk8 sk8Var = this.Y;
                ux6Var.f(f, sk8Var.a, sk8Var.l);
                ux6 ux6Var3 = wx6Var.m;
                if (ux6Var3 == null || ux6Var3.a != tx6Var) {
                    return;
                }
                D();
                return;
            }
            return;
        }
        ux6Var2.getClass();
        if (!ux6Var2.e) {
            float f2 = ee3Var.i().a;
            sk8 sk8Var2 = this.Y;
            ux6Var2.f(f2, sk8Var2.a, sk8Var2.l);
        }
        y0(ux6Var2.g.a, ux6Var2.o);
        if (ux6Var2 == wx6Var.i) {
            Q(ux6Var2.g.b, true);
            v2f.p(!z());
            j(wx6Var.d().e(), new boolean[this.a.length]);
            a0(ux6Var2);
            sk8 sk8Var3 = this.Y;
            r37 r37Var = sk8Var3.b;
            long j = ux6Var2.g.b;
            d94Var = this;
            d94Var.Y = x(r37Var, j, sk8Var3.c, j, false, 5);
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
        nl8 nl8Var = this.L;
        ce3 ce3Var = (ce3) concurrentHashMap.get(nl8Var);
        if (ce3Var != null) {
            int i = ce3Var.a - 1;
            ce3Var.a = i;
            if (i == 0) {
                concurrentHashMap.remove(nl8Var);
                de3Var.d();
            }
        }
        this.Q.c(1, this.Y.l);
        o0(1);
    }

    public final void w(tk8 tk8Var, float f, boolean z, boolean z2) {
        int i;
        if (z) {
            if (z2) {
                this.Z.a(1);
            }
            this.Y = this.Y.g(tk8Var);
        }
        float f2 = tk8Var.a;
        ux6 ux6Var = this.H.i;
        while (true) {
            i = 0;
            if (ux6Var == null) {
                break;
            }
            f94[] f94VarArr = (f94[]) ux6Var.o.d;
            int length = f94VarArr.length;
            while (i < length) {
                f94 f94Var = f94VarArr[i];
                if (f94Var != null) {
                    f94Var.q(f2);
                }
                i++;
            }
            ux6Var = ux6Var.m;
        }
        ag9[] ag9VarArr = this.a;
        int length2 = ag9VarArr.length;
        while (i < length2) {
            ag9 ag9Var = ag9VarArr[i];
            float f3 = tk8Var.a;
            ag9Var.a.E(f, f3);
            sh0 sh0Var = ag9Var.c;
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
        for (ag9 ag9Var : this.a) {
            sh0 sh0Var = ag9Var.c;
            sh0 sh0Var2 = ag9Var.a;
            if (ag9.k(sh0Var2)) {
                ag9.b(sh0Var2);
            }
            if (sh0Var != null && sh0Var.n != 0) {
                ag9.b(sh0Var);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final sk8 x(r37 r37Var, long j, long j2, long j3, boolean z, int i) {
        se9 se9Var;
        ux6 ux6Var;
        boolean z2;
        this.q0 = (!this.q0 && j == this.Y.s && r37Var.equals(this.Y.b)) ? false : true;
        P();
        sk8 sk8Var = this.Y;
        r7c r7cVar = sk8Var.h;
        a8c a8cVar = sk8Var.i;
        List list = sk8Var.j;
        if (this.I.l) {
            ux6 ux6Var2 = this.H.i;
            if (ux6Var2 == null) {
                r7cVar = r7c.d;
                a8cVar = this.e;
            } else {
                r7cVar = ux6Var2.n;
                a8cVar = ux6Var2.o;
            }
            f94[] f94VarArr = (f94[]) a8cVar.d;
            fs5 fs5Var = new fs5(4);
            boolean z3 = false;
            for (f94 f94Var : f94VarArr) {
                if (f94Var != null) {
                    zj7 zj7Var = f94Var.i(0).m;
                    if (zj7Var == null) {
                        fs5Var.c(new zj7(new xj7[0]));
                    } else {
                        fs5Var.c(zj7Var);
                        z3 = true;
                    }
                }
            }
            if (z3) {
                se9Var = fs5Var.f();
            } else {
                gs5 gs5Var = is5.b;
                se9Var = se9.e;
            }
            list = se9Var;
            if (ux6Var2 != null) {
                vx6 vx6Var = ux6Var2.g;
                if (vx6Var.d != j2) {
                    ux6Var2.g = vx6Var.a(j2);
                }
            }
            ag9[] ag9VarArr = this.a;
            if (!z() && (ux6Var = this.H.i) != null) {
                a8c a8cVar2 = ux6Var.o;
                int i2 = 0;
                boolean z4 = false;
                while (true) {
                    if (i2 >= ag9VarArr.length) {
                        z2 = true;
                        break;
                    }
                    if (a8cVar2.q(i2)) {
                        if (ag9VarArr[i2].a.b != 1) {
                            z2 = false;
                            break;
                        }
                        if (((zf9[]) a8cVar2.c)[i2].a != 0) {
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
        } else if (!r37Var.equals(sk8Var.b)) {
            r7cVar = r7c.d;
            a8cVar = this.e;
            gs5 gs5Var2 = is5.b;
            list = se9.e;
        }
        a8c a8cVar3 = a8cVar;
        List list2 = list;
        r7c r7cVar2 = r7cVar;
        if (z) {
            a94 a94Var = this.Z;
            if (!a94Var.d || a94Var.e == 5) {
                a94Var.a = true;
                a94Var.d = true;
                a94Var.e = i;
            } else {
                v2f.f(i == 5);
            }
        }
        sk8 sk8Var2 = this.Y;
        return sk8Var2.d(r37Var, j, j2, j3, n(sk8Var2.q), r7cVar2, a8cVar3, list2);
    }

    public final void x0() {
        ux6 ux6Var = this.H.l;
        boolean z = this.f0 || (ux6Var != null && ux6Var.a.f());
        sk8 sk8Var = this.Y;
        if (z != sk8Var.g) {
            this.Y = sk8Var.b(z);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c0 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y0(r37 r37Var, a8c a8cVar) {
        boolean z;
        int length;
        int i;
        ux6 ux6Var = this.H.l;
        ux6Var.getClass();
        n(ux6Var.d());
        if (t0(this.Y.a, ux6Var.g.a)) {
            long j = this.J.h;
        }
        wxb wxbVar = this.Y.a;
        float f = this.y.i().a;
        boolean z2 = this.Y.l;
        f94[] f94VarArr = (f94[]) a8cVar.d;
        de3 de3Var = this.f;
        de3Var.getClass();
        ms5 ms5Var = de3Var.n;
        nl8 nl8Var = this.L;
        Integer num = (Integer) ms5Var.get(nl8Var.a);
        int intValue = (num == null || num.intValue() == -1) ? -1 : num.intValue();
        ce3 ce3Var = (ce3) de3Var.o.get(nl8Var);
        ce3Var.getClass();
        if (intValue == -1) {
            ww6 ww6Var = wxbVar.m(wxbVar.g(r37Var.a, de3Var.b).c, de3Var.a, 0L).b.b;
            if (ww6Var != null) {
                String scheme = ww6Var.a.getScheme();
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
                                        yf8.d();
                                        break;
                                }
                                return;
                            }
                            i++;
                        } else {
                            intValue = gic.i(i2, 13107200, 210239488);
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
            wx6 wx6Var = this.H;
            if (wx6Var.i != wx6Var.j[i]) {
                return true;
            }
        }
        return false;
    }

    public final void z0(List list, int i, int i2) {
        this.Z.a(1);
        e47 e47Var = this.I;
        e47Var.getClass();
        ArrayList arrayList = e47Var.c;
        v2f.f(i >= 0 && i <= i2 && i2 <= arrayList.size());
        v2f.f(list.size() == i2 - i);
        for (int i3 = i; i3 < i2; i3++) {
            ((d47) arrayList.get(i3)).a.t((bx6) list.get(i3 - i));
        }
        u(e47Var.b(), false);
    }
}
