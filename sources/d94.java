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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class d94 implements Handler.Callback, fy6, imc {
    public static final long x0 = wjc.i0(10000);
    public final ArrayList E;
    public final eob F;
    public final k84 G;
    public final jy6 H;
    public final q47 I;
    public final be3 J;
    public final short K;
    public final vm8 L;
    public final boolean M;
    public final dc3 N;
    public final gob O;
    public final boolean P;
    public final b10 Q;
    public boolean R;
    public t5a S;
    public w1a T;
    public boolean U;
    public boolean V;
    public c94 W;
    public int X;
    public am8 Y;
    public a94 Z;
    public final gh9[] a;
    public boolean a0;
    public final th0[] b;
    public boolean b0;
    public final boolean[] c;
    public boolean c0;
    public final lf3 d;
    public boolean d0;
    public final p9c e;
    public long e0;
    public final de3 f;
    public boolean f0;
    public int g0;
    public final gob h;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public int l0;
    public c94 m0;
    public final etf n;
    public long n0;
    public long o0;
    public int p0;
    public boolean q0;
    public final Looper r;
    public f84 r0;
    public final mzb s;
    public long s0;
    public h84 t0;
    public long u0;
    public boolean v0;
    public final kzb w;
    public float w0;
    public final long x;
    public final ee3 y;

    /* JADX WARN: Type inference failed for: r9v5, types: [int, short] */
    public d94(Context context, th0[] th0VarArr, th0[] th0VarArr2, lf3 lf3Var, p9c p9cVar, de3 de3Var, kc3 kc3Var, int i, boolean z, dc3 dc3Var, t5a t5aVar, be3 be3Var, long j, boolean z2, Looper looper, eob eobVar, k84 k84Var, vm8 vm8Var, final imc imcVar, boolean z3) {
        h84 h84Var = h84.a;
        this.u0 = -9223372036854775807L;
        this.G = k84Var;
        this.d = lf3Var;
        this.e = p9cVar;
        this.f = de3Var;
        this.g0 = i;
        this.h0 = z;
        this.S = t5aVar;
        this.J = be3Var;
        this.K = (int) j;
        this.b0 = false;
        this.M = z2;
        this.F = eobVar;
        this.L = vm8Var;
        this.t0 = h84Var;
        this.N = dc3Var;
        this.w0 = 1.0f;
        this.T = w1a.b;
        this.R = z3;
        this.s0 = -9223372036854775807L;
        this.e0 = -9223372036854775807L;
        this.x = de3Var.m;
        jzb jzbVar = nzb.a;
        am8 k = am8.k(p9cVar);
        this.Y = k;
        this.Z = new a94(k);
        this.b = new th0[th0VarArr.length];
        this.c = new boolean[th0VarArr.length];
        lf3Var.getClass();
        this.a = new gh9[th0VarArr.length];
        boolean z4 = false;
        for (int i2 = 0; i2 < th0VarArr.length; i2++) {
            th0 th0Var = th0VarArr[i2];
            th0Var.e = i2;
            th0Var.f = vm8Var;
            th0Var.h = eobVar;
            this.b[i2] = th0Var;
            th0 th0Var2 = this.b[i2];
            synchronized (th0Var2.a) {
                th0Var2.J = lf3Var;
            }
            th0 th0Var3 = th0VarArr2[i2];
            if (th0Var3 != null) {
                th0Var3.e = i2;
                th0Var3.f = vm8Var;
                th0Var3.h = eobVar;
                z4 = true;
            }
            this.a[i2] = new gh9(th0VarArr[i2], th0Var3, i2);
        }
        this.P = z4;
        this.y = new ee3(this, eobVar);
        this.E = new ArrayList();
        this.s = new mzb();
        this.w = new kzb();
        q4f.p(lf3Var.a == null);
        lf3Var.a = this;
        lf3Var.b = kc3Var;
        lf3Var.g = lf3Var.f;
        this.q0 = true;
        gob a = eobVar.a(looper, null);
        this.O = a;
        this.H = new jy6(dc3Var, a, new kw3(this, (byte) 15), th0VarArr.length);
        this.I = new q47(this, dc3Var, a, vm8Var, kc3Var);
        etf etfVar = new etf((byte) 2);
        this.n = etfVar;
        Looper p = etfVar.p();
        this.r = p;
        gob a2 = eobVar.a(p, this);
        this.h = a2;
        this.Q = new b10(context, p, this);
        a2.c(35, new imc() { // from class: v84
            @Override // imc
            public final void b(long j2, long j3, mr4 mr4Var, MediaFormat mediaFormat) {
                imcVar.b(j2, j3, mr4Var, mediaFormat);
                d94.this.b(j2, j3, mr4Var, mediaFormat);
            }
        }).b();
        a2.c(39, new w84(this)).b();
    }

    public static Pair S(nzb nzbVar, c94 c94Var, boolean z, int i, boolean z2, mzb mzbVar, kzb kzbVar) {
        int T;
        nzb nzbVar2 = c94Var.a;
        if (nzbVar.p()) {
            return null;
        }
        nzb nzbVar3 = nzbVar2.p() ? nzbVar : nzbVar2;
        try {
            Pair i2 = nzbVar3.i(mzbVar, kzbVar, c94Var.b, c94Var.c);
            if (!nzbVar.equals(nzbVar3)) {
                if (nzbVar.b(i2.first) == -1) {
                    if (!z || (T = T(mzbVar, kzbVar, i, z2, i2.first, nzbVar3, nzbVar)) == -1) {
                        return null;
                    }
                    return nzbVar.i(mzbVar, kzbVar, T, -9223372036854775807L);
                }
                if (nzbVar3.g(i2.first, kzbVar).f && nzbVar3.m(kzbVar.c, mzbVar, 0L).m == nzbVar3.b(i2.first)) {
                    return nzbVar.i(mzbVar, kzbVar, nzbVar.g(i2.first, kzbVar).c, c94Var.c);
                }
            }
            return i2;
        } catch (IndexOutOfBoundsException unused) {
            return null;
        }
    }

    public static int T(mzb mzbVar, kzb kzbVar, int i, boolean z, Object obj, nzb nzbVar, nzb nzbVar2) {
        mzb mzbVar2 = mzbVar;
        nzb nzbVar3 = nzbVar;
        Object obj2 = nzbVar3.m(nzbVar3.g(obj, kzbVar).c, mzbVar, 0L).a;
        for (int i2 = 0; i2 < nzbVar2.o(); i2++) {
            if (nzbVar2.m(i2, mzbVar, 0L).a.equals(obj2)) {
                return i2;
            }
        }
        int b = nzbVar3.b(obj);
        int h = nzbVar3.h();
        int i3 = -1;
        int i4 = 0;
        while (i4 < h && i3 == -1) {
            nzb nzbVar4 = nzbVar3;
            int d = nzbVar4.d(b, kzbVar, mzbVar2, i, z);
            if (d == -1) {
                break;
            }
            i3 = nzbVar2.b(nzbVar4.l(d));
            i4++;
            nzbVar3 = nzbVar4;
            b = d;
            mzbVar2 = mzbVar;
        }
        if (i3 == -1) {
            return -1;
        }
        return nzbVar2.f(i3, kzbVar, false).c;
    }

    public static boolean y(hy6 hy6Var) {
        if (hy6Var != null) {
            try {
                tp6 tp6Var = hy6Var.a;
                if (hy6Var.e) {
                    for (rz9 rz9Var : hy6Var.c) {
                        if (rz9Var != null) {
                            rz9Var.g();
                        }
                    }
                } else {
                    tp6Var.j();
                }
                if ((!hy6Var.e ? 0L : tp6Var.e()) != Long.MIN_VALUE) {
                    return true;
                }
            } catch (IOException unused) {
            }
        }
        return false;
    }

    public final boolean A(int i, d47 d47Var) {
        jy6 jy6Var = this.H;
        hy6 hy6Var = jy6Var.k[i];
        if (hy6Var == null || !hy6Var.g.a.equals(d47Var)) {
            return false;
        }
        return this.a[i].h(jy6Var.k[i]);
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
        am8 am8Var = this.Y;
        if (am8Var.l == z2 && am8Var.n == i2 && am8Var.m == i3) {
            return;
        }
        this.Y = am8Var.e(i3, i2, z2);
        D0(false, false);
        jy6 jy6Var = this.H;
        for (hy6 hy6Var = jy6Var.i; hy6Var != null; hy6Var = hy6Var.m) {
            for (f94 f94Var : (f94[]) hy6Var.o.d) {
                if (f94Var != null) {
                    f94Var.h(z2);
                }
            }
        }
        if (!s0()) {
            w0();
            B0();
            am8 am8Var2 = this.Y;
            if (am8Var2.p) {
                this.Y = am8Var2.i(false);
            }
            jy6Var.r(this.n0);
            return;
        }
        int i4 = this.Y.e;
        gob gobVar = this.h;
        if (i4 != 3) {
            if (i4 == 2) {
                gobVar.h(2);
            }
        } else {
            ee3 ee3Var = this.y;
            ee3Var.b = true;
            ((pg2) ee3Var.c).b();
            u0();
            gobVar.h(2);
        }
    }

    public final boolean B() {
        hy6 hy6Var = this.H.i;
        long j = hy6Var.g.e;
        if (hy6Var.e) {
            return j == -9223372036854775807L || this.Y.s < j || !s0();
        }
        return false;
    }

    public final void B0() {
        long j;
        float f;
        long j2;
        hy6 hy6Var = this.H.i;
        if (hy6Var != null) {
            long n = hy6Var.e ? hy6Var.a.n() : -9223372036854775807L;
            if (n != -9223372036854775807L) {
                if (!hy6Var.g()) {
                    this.H.s(hy6Var);
                    f();
                    t(false);
                    C();
                }
                Q(n, true);
                if (n != this.Y.s) {
                    am8 am8Var = this.Y;
                    this.Y = x(am8Var.b, n, am8Var.c, n, true, 5);
                }
            } else {
                ee3 ee3Var = this.y;
                boolean z = z();
                pg2 pg2Var = (pg2) ee3Var.c;
                th0 th0Var = (th0) ee3Var.e;
                if (th0Var == null || th0Var.n() || ((z && ((th0) ee3Var.e).n != 2) || (!((th0) ee3Var.e).o() && (z || ((th0) ee3Var.e).m())))) {
                    ee3Var.a = true;
                    if (ee3Var.b) {
                        pg2Var.b();
                    }
                } else {
                    sq6 sq6Var = (sq6) ee3Var.f;
                    sq6Var.getClass();
                    long j3 = sq6Var.j();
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
                    bm8 i = sq6Var.i();
                    if (!i.equals((bm8) pg2Var.e)) {
                        pg2Var.c(i);
                        ((d94) ee3Var.d).h.c(16, i).b();
                    }
                }
                long j4 = ee3Var.j();
                this.n0 = j4;
                long j5 = j4 - hy6Var.p;
                long j6 = this.Y.s;
                if (!this.E.isEmpty() && !this.Y.b.c()) {
                    if (this.q0) {
                        this.q0 = false;
                    }
                    am8 am8Var2 = this.Y;
                    am8Var2.a.b(am8Var2.b.a);
                    int min = Math.min(this.p0, this.E.size());
                    if (min > 0 && this.E.get(min - 1) != null) {
                        ucc.d();
                        return;
                    } else {
                        if (min < this.E.size() && this.E.get(min) != null) {
                            ucc.d();
                            return;
                        }
                        this.p0 = min;
                    }
                }
                if (this.y.k()) {
                    boolean z2 = !this.Z.d;
                    am8 am8Var3 = this.Y;
                    this.Y = x(am8Var3.b, j5, am8Var3.c, j5, z2, 6);
                } else {
                    am8 am8Var4 = this.Y;
                    am8Var4.s = j5;
                    am8Var4.t = SystemClock.elapsedRealtime();
                }
            }
            this.Y.q = this.H.l.d();
            am8 am8Var5 = this.Y;
            am8Var5.r = o(am8Var5.q);
            am8 am8Var6 = this.Y;
            if (am8Var6.l && am8Var6.e == 3 && t0(am8Var6.a, am8Var6.b)) {
                am8 am8Var7 = this.Y;
                float f2 = 1.0f;
                if (am8Var7.o.a == 1.0f) {
                    be3 be3Var = this.J;
                    long l = l(am8Var7.a, am8Var7.b.a, am8Var7.s);
                    long j7 = this.Y.r;
                    if (be3Var.c != -9223372036854775807L) {
                        long j8 = l - j7;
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
                            float T = wjc.T(j);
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
                            j2 = wjc.j(l - ((long) (Math.max(0.0f, be3Var.k - 1.0f) / 1.0E-7f)), be3Var.h, j10);
                            be3Var.h = j2;
                            long j12 = be3Var.g;
                            if (j12 != -9223372036854775807L && j2 > j12) {
                                be3Var.h = j12;
                                j2 = j12;
                            }
                        }
                        long j13 = l - j2;
                        if (Math.abs(j13) < be3Var.a) {
                            be3Var.k = 1.0f;
                        } else {
                            f2 = wjc.h((f * j13) + 1.0f, be3Var.j, be3Var.i);
                            be3Var.k = f2;
                        }
                    }
                    if (this.y.i().a != f2) {
                        bm8 bm8Var = new bm8(f2, this.Y.o.b);
                        this.h.g(16);
                        this.y.c(bm8Var);
                        w(this.Y.o, this.y.i().a, false, false);
                    }
                }
            }
        }
    }

    public final void C() {
        boolean c;
        if (y(this.H.l)) {
            hy6 hy6Var = this.H.l;
            long o = o(!hy6Var.e ? 0L : hy6Var.a.e());
            hy6 hy6Var2 = this.H.i;
            long j = t0(this.Y.a, hy6Var.g.a) ? this.J.h : -9223372036854775807L;
            vm8 vm8Var = this.L;
            nzb nzbVar = this.Y.a;
            d47 d47Var = hy6Var.g.a;
            float f = this.y.i().a;
            boolean z = this.Y.l;
            qe6 qe6Var = new qe6(vm8Var, nzbVar, d47Var, o, f, this.d0, j);
            c = this.f.c(qe6Var);
            hy6 hy6Var3 = this.H.i;
            if (!c && hy6Var3.e && o < 500000 && this.x > 0) {
                hy6Var3.a.l(this.Y.s);
                c = this.f.c(qe6Var);
            }
        } else {
            c = false;
        }
        this.f0 = c;
        if (c) {
            hy6 hy6Var4 = this.H.l;
            hy6Var4.getClass();
            hf6 hf6Var = new hf6();
            hf6Var.a = this.n0 - hy6Var4.p;
            float f2 = this.y.i().a;
            q4f.f(f2 > 0.0f || f2 == -3.4028235E38f);
            hf6Var.b = f2;
            long j2 = this.e0;
            q4f.f(j2 >= 0 || j2 == -9223372036854775807L);
            hf6Var.c = j2;
            if6 if6Var = new if6(hf6Var);
            q4f.p(hy6Var4.m == null);
            hy6Var4.a.r(if6Var);
        }
        x0();
    }

    public final void C0(nzb nzbVar, d47 d47Var, nzb nzbVar2, d47 d47Var2, long j, boolean z) {
        boolean t0 = t0(nzbVar, d47Var);
        Object obj = d47Var.a;
        if (!t0) {
            bm8 bm8Var = d47Var.c() ? bm8.d : this.Y.o;
            ee3 ee3Var = this.y;
            if (ee3Var.i().equals(bm8Var)) {
                return;
            }
            this.h.g(16);
            ee3Var.c(bm8Var);
            w(this.Y.o, bm8Var.a, false, false);
            return;
        }
        kzb kzbVar = this.w;
        int i = nzbVar.g(obj, kzbVar).c;
        mzb mzbVar = this.s;
        nzbVar.n(i, mzbVar);
        hx6 hx6Var = mzbVar.i;
        String str = wjc.a;
        be3 be3Var = this.J;
        be3Var.getClass();
        be3Var.c = wjc.T(hx6Var.a);
        be3Var.f = wjc.T(hx6Var.b);
        be3Var.g = wjc.T(hx6Var.c);
        float f = hx6Var.d;
        if (f == -3.4028235E38f) {
            f = 0.97f;
        }
        be3Var.j = f;
        float f2 = hx6Var.e;
        if (f2 == -3.4028235E38f) {
            f2 = 1.03f;
        }
        be3Var.i = f2;
        if (f == 1.0f && f2 == 1.0f) {
            be3Var.c = -9223372036854775807L;
        }
        be3Var.a();
        if (j != -9223372036854775807L) {
            be3Var.d = l(nzbVar, obj, j);
            be3Var.a();
            return;
        }
        if (!Objects.equals(!nzbVar2.p() ? nzbVar2.m(nzbVar2.g(d47Var2.a, kzbVar).c, mzbVar, 0L).a : null, mzbVar.a) || z) {
            be3Var.d = -9223372036854775807L;
            be3Var.a();
        }
    }

    public final void D() {
        jy6 jy6Var = this.H;
        jy6Var.p();
        hy6 hy6Var = jy6Var.m;
        if (hy6Var != null) {
            tp6 tp6Var = hy6Var.a;
            if ((!hy6Var.d || hy6Var.e) && !tp6Var.f()) {
                nzb nzbVar = this.Y.a;
                if (hy6Var.e) {
                    tp6Var.s();
                }
                Iterator it = this.f.o.values().iterator();
                while (it.hasNext()) {
                    if (((ce3) it.next()).b) {
                        return;
                    }
                }
                if (!hy6Var.d) {
                    long j = hy6Var.g.b;
                    hy6Var.d = true;
                    tp6Var.o(this, j);
                    return;
                }
                hf6 hf6Var = new hf6();
                hf6Var.a = this.n0 - hy6Var.p;
                float f = this.y.i().a;
                q4f.f(f > 0.0f || f == -3.4028235E38f);
                hf6Var.b = f;
                long j2 = this.e0;
                q4f.f(j2 >= 0 || j2 == -9223372036854775807L);
                hf6Var.c = j2;
                if6 if6Var = new if6(hf6Var);
                q4f.p(hy6Var.m == null);
                tp6Var.r(if6Var);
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
        am8 am8Var = this.Y;
        boolean z = a94Var.a | (a94Var.b != am8Var);
        a94Var.a = z;
        a94Var.b = am8Var;
        if (z) {
            if (!am8Var.a.p()) {
                am8 am8Var2 = this.Y;
                boolean z2 = am8Var2.a.b(am8Var2.b.a) != -1;
                Locale locale = Locale.US;
                am8 am8Var3 = this.Y;
                q4f.o(String.format(locale, "periodUid %s not found in timeline %s with size %d triggered by msg %d", am8Var3.b.a, am8Var3.a.getClass().getName(), Integer.valueOf(this.Y.a.o()), Integer.valueOf(i)), z2);
            }
            a94 a94Var2 = this.Z;
            t84 t84Var = this.G.b;
            t84Var.j.e(new d24(t84Var, a94Var2, (byte) 8));
            this.Z = new a94(this.Y);
        }
    }

    public final void F(int i) {
        gh9 gh9Var = this.a[i];
        try {
            hy6 hy6Var = this.H.i;
            hy6Var.getClass();
            th0 d = gh9Var.d(hy6Var);
            d.getClass();
            rz9 rz9Var = d.r;
            rz9Var.getClass();
            rz9Var.g();
        } catch (IOException | RuntimeException e) {
            byte b = gh9Var.a.b;
            if (b != 3 && b != 5) {
                throw e;
            }
            p9c p9cVar = this.H.i.o;
            qnd.d("ExoPlayerImplInternal", "Disabling track due to error: ".concat(mr4.c(((f94[]) p9cVar.d)[i].n())), e);
            p9c p9cVar2 = new p9c((fh9[]) ((fh9[]) p9cVar.c).clone(), (f94[]) ((f94[]) p9cVar.d).clone(), (r9c) p9cVar.e, (sx4) p9cVar.f);
            ((fh9[]) p9cVar2.c)[i] = null;
            ((f94[]) p9cVar2.d)[i] = null;
            h(i);
            hy6 hy6Var2 = this.H.i;
            hy6Var2.a(p9cVar2, this.Y.s, false, new boolean[hy6Var2.j.length]);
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
        nzb b;
        this.Z.a(1);
        int i = z84Var.a;
        int i2 = z84Var.b;
        int i3 = z84Var.c;
        mra mraVar = z84Var.d;
        q47 q47Var = this.I;
        ArrayList arrayList = q47Var.c;
        q4f.f(i >= 0 && i <= i2 && i2 <= arrayList.size() && i3 >= 0);
        q47Var.k = mraVar;
        if (i == i2 || i == i3) {
            b = q47Var.b();
        } else {
            int min = Math.min(i, i3);
            int max = Math.max(((i2 - i) + i3) - 1, i2 - 1);
            int i4 = ((p47) arrayList.get(min)).d;
            wjc.S(i, i2, i3, arrayList);
            while (min <= max) {
                p47 p47Var = (p47) arrayList.get(min);
                p47Var.d = i4;
                i4 += p47Var.a.o.e.o();
                min++;
            }
            b = q47Var.b();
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
        q4f.o("Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper).", j == -1 || j == id);
        de3Var.p = id;
        vm8 vm8Var = this.L;
        ce3 ce3Var = (ce3) concurrentHashMap.get(vm8Var);
        if (ce3Var == null) {
            ce3 ce3Var2 = new ce3();
            ce3Var2.a = 1;
            concurrentHashMap.put(vm8Var, ce3Var2);
        } else {
            ce3Var.a++;
        }
        ce3 ce3Var3 = (ce3) concurrentHashMap.get(vm8Var);
        ce3Var3.getClass();
        Integer num = (Integer) de3Var.n.get(vm8Var.a);
        int intValue = (num == null || num.intValue() == -1) ? -1 : num.intValue();
        if (intValue == -1) {
            intValue = 13107200;
        }
        ce3Var3.c = intValue;
        ce3Var3.b = false;
        o0(this.Y.a.p() ? 4 : 2);
        am8 am8Var = this.Y;
        boolean z = am8Var.l;
        A0(this.Q.c(am8Var.e, z), am8Var.n, am8Var.m, z);
        q47 q47Var = this.I;
        ArrayList arrayList = q47Var.c;
        q4f.p(!q47Var.l);
        for (int i = 0; i < arrayList.size(); i++) {
            p47 p47Var = (p47) arrayList.get(i);
            q47Var.e(p47Var);
            q47Var.h.add(p47Var);
        }
        q47Var.l = true;
        this.h.h(2);
    }

    public final void K(kt2 kt2Var) {
        sva svaVar;
        try {
            O(true, false, true, false);
            L();
            de3 de3Var = this.f;
            vm8 vm8Var = this.L;
            ConcurrentHashMap concurrentHashMap = de3Var.o;
            ce3 ce3Var = (ce3) concurrentHashMap.get(vm8Var);
            if (ce3Var != null) {
                int i = ce3Var.a - 1;
                ce3Var.a = i;
                if (i == 0) {
                    concurrentHashMap.remove(vm8Var);
                    de3Var.d();
                }
            }
            if (de3Var.o.isEmpty()) {
                de3Var.p = -1L;
            }
            b10 b10Var = this.Q;
            b10Var.c = null;
            b10Var.a();
            b10Var.b(0);
            lf3 lf3Var = this.d;
            if (lf3Var.h != null) {
                q4f.o("DefaultTrackSelector is accessed on the wrong thread.", Thread.currentThread().equals(lf3Var.h));
            }
            if (Build.VERSION.SDK_INT >= 32 && (svaVar = lf3Var.i) != null) {
                svaVar.e();
                lf3Var.i = null;
            }
            lf3Var.a = null;
            lf3Var.b = null;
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
            gh9 gh9Var = this.a[i];
            th0 th0Var2 = gh9Var.a;
            q4f.p(th0Var2.n == 0);
            th0Var2.t();
            gh9Var.e = false;
            th0 th0Var3 = gh9Var.c;
            if (th0Var3 != null) {
                q4f.p(th0Var3.n == 0);
                th0Var3.t();
                gh9Var.f = false;
            }
        }
    }

    public final void M(int i, int i2, mra mraVar) {
        this.Z.a(1);
        q47 q47Var = this.I;
        q47Var.getClass();
        q4f.f(i >= 0 && i <= i2 && i2 <= q47Var.c.size());
        q47Var.k = mraVar;
        q47Var.f(i, i2);
        u(q47Var.b(), false);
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
        jy6 jy6Var = this.H;
        hy6 hy6Var = jy6Var.i;
        hy6 f2 = jy6Var.f();
        p9c p9cVar = null;
        hy6 hy6Var2 = hy6Var;
        boolean z2 = true;
        while (hy6Var2 != null && hy6Var2.e) {
            am8 am8Var = this.Y;
            p9c j = hy6Var2.j(f, am8Var.a, am8Var.l);
            p9c p9cVar2 = hy6Var2 == this.H.i ? j : p9cVar;
            p9c p9cVar3 = hy6Var2.o;
            f94[] f94VarArr = (f94[]) j.d;
            boolean z3 = false;
            if (((f94[]) p9cVar3.d).length == f94VarArr.length) {
                int i3 = 0;
                while (i3 < f94VarArr.length) {
                    if (j.p(p9cVar3, i3)) {
                        i3++;
                        p9cVar2 = p9cVar2;
                        j = j;
                    }
                }
                p9c p9cVar4 = p9cVar2;
                if (hy6Var2 == f2) {
                    z2 = false;
                }
                hy6Var2 = hy6Var2.m;
                p9cVar = p9cVar4;
            }
            jy6 jy6Var2 = this.H;
            if (z2) {
                hy6 hy6Var3 = jy6Var2.i;
                boolean z4 = (jy6Var2.s(hy6Var3) & 1) != 0;
                boolean[] zArr = new boolean[this.a.length];
                p9cVar2.getClass();
                long a = hy6Var3.a(p9cVar2, this.Y.s, z4, zArr);
                am8 am8Var2 = this.Y;
                if (am8Var2.e == 4 || a == am8Var2.s) {
                    z = false;
                } else {
                    z = false;
                    z3 = true;
                }
                am8 am8Var3 = this.Y;
                boolean z5 = z;
                i = 4;
                this.Y = x(am8Var3.b, a, am8Var3.c, am8Var3.d, z3, 5);
                if (z3) {
                    Q(a, true);
                }
                f();
                boolean[] zArr2 = new boolean[this.a.length];
                int i4 = z5;
                while (true) {
                    gh9[] gh9VarArr = this.a;
                    if (i4 >= gh9VarArr.length) {
                        break;
                    }
                    int c = gh9VarArr[i4].c();
                    zArr2[i4] = this.a[i4].j();
                    gh9 gh9Var = this.a[i4];
                    rz9 rz9Var = hy6Var3.c[i4];
                    ee3 ee3Var = this.y;
                    long j2 = this.n0;
                    boolean z6 = zArr[i4];
                    th0 th0Var = gh9Var.a;
                    if (gh9.k(th0Var)) {
                        if (rz9Var != th0Var.r) {
                            gh9Var.a(th0Var, ee3Var);
                        } else if (z6) {
                            th0Var.D(j2, z5, true);
                        }
                    }
                    th0 th0Var2 = gh9Var.c;
                    if (th0Var2 != null && gh9.k(th0Var2)) {
                        if (rz9Var != th0Var2.r) {
                            gh9Var.a(th0Var2, ee3Var);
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
                k(this.n0, zArr2);
                a0(hy6Var3);
            } else {
                i = 4;
                jy6Var2.s(hy6Var2);
                if (hy6Var2.e) {
                    long max = Math.max(hy6Var2.g.b, this.n0 - hy6Var2.p);
                    if (this.P) {
                        int i5 = 0;
                        while (true) {
                            gh9[] gh9VarArr2 = this.a;
                            if (i5 < gh9VarArr2.length) {
                                if (this.H.k[i5] == hy6Var2 && gh9VarArr2[i5].h(hy6Var2)) {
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
                    hy6Var2.a(j, max, false, new boolean[hy6Var2.j.length]);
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
        nzb nzbVar;
        nzb nzbVar2;
        d47 d47Var;
        g9c g9cVar;
        p9c p9cVar;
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
                h(i);
            } catch (f84 | RuntimeException e) {
                qnd.d("ExoPlayerImplInternal", "Disable failed.", e);
            }
        }
        this.u0 = -9223372036854775807L;
        if (z) {
            for (gh9 gh9Var : this.a) {
                try {
                    gh9Var.n();
                } catch (RuntimeException e2) {
                    qnd.d("ExoPlayerImplInternal", "Reset failed.", e2);
                }
            }
        }
        this.l0 = 0;
        am8 am8Var = this.Y;
        d47 d47Var2 = am8Var.b;
        long j4 = am8Var.s;
        if (!this.Y.b.c()) {
            am8 am8Var2 = this.Y;
            kzb kzbVar = this.w;
            d47 d47Var3 = am8Var2.b;
            nzb nzbVar3 = am8Var2.a;
            if (!nzbVar3.p() && !nzbVar3.g(d47Var3.a, kzbVar).f) {
                j = this.Y.s;
                if (z2) {
                    j2 = j4;
                    j3 = j;
                    z5 = false;
                } else {
                    this.m0 = null;
                    Pair m = m(this.Y.a);
                    d47Var2 = (d47) m.first;
                    long longValue = ((Long) m.second).longValue();
                    z5 = d47Var2.equals(this.Y.b) ? false : true;
                    j2 = longValue;
                    j3 = -9223372036854775807L;
                }
                this.H.b();
                this.f0 = false;
                nzbVar = this.Y.a;
                if (z3 || !(nzbVar instanceof en8)) {
                    nzbVar2 = nzbVar;
                } else {
                    en8 en8Var = (en8) nzbVar;
                    mra mraVar = this.I.k;
                    nzb[] nzbVarArr = en8Var.k;
                    nzb[] nzbVarArr2 = new nzb[nzbVarArr.length];
                    for (int i2 = 0; i2 < nzbVarArr.length; i2++) {
                        nzbVarArr2[i2] = new dn8(nzbVarArr[i2]);
                    }
                    nzbVar2 = new en8(nzbVarArr2, en8Var.l, mraVar);
                    if (d47Var2.b != -1) {
                        nzbVar2.g(d47Var2.a, this.w);
                        int i3 = this.w.c;
                        mzb mzbVar = this.s;
                        nzbVar2.m(i3, mzbVar, 0L);
                        if (mzbVar.a()) {
                            d47Var = new d47(d47Var2.d, d47Var2.a);
                            am8 am8Var3 = this.Y;
                            int i4 = am8Var3.e;
                            f84 f84Var = z4 ? null : am8Var3.f;
                            if (z5) {
                                g9cVar = g9c.d;
                                p9cVar = this.e;
                                ps5 ps5Var = rs5.b;
                                list = yf9.e;
                            } else {
                                g9cVar = am8Var3.h;
                                p9cVar = am8Var3.i;
                                list = am8Var3.j;
                            }
                            this.Y = new am8(nzbVar2, d47Var, j3, j2, i4, f84Var, false, g9cVar, p9cVar, list, d47Var, am8Var3.l, am8Var3.m, am8Var3.n, am8Var3.o, j2, 0L, j2, 0L, false);
                            if (z3) {
                                jy6 jy6Var = this.H;
                                if (!jy6Var.q.isEmpty()) {
                                    ArrayList arrayList = new ArrayList();
                                    for (int i5 = 0; i5 < jy6Var.q.size(); i5++) {
                                        ((hy6) jy6Var.q.get(i5)).i();
                                    }
                                    jy6Var.q = arrayList;
                                    jy6Var.m = null;
                                    jy6Var.p();
                                }
                                q47 q47Var = this.I;
                                HashMap hashMap = q47Var.g;
                                for (o47 o47Var : hashMap.values()) {
                                    try {
                                        o47Var.a.p(o47Var.b);
                                    } catch (RuntimeException e3) {
                                        qnd.d("MediaSourceList", "Failed to release child source.", e3);
                                    }
                                    qh0 qh0Var = o47Var.a;
                                    n47 n47Var = o47Var.c;
                                    qh0Var.s(n47Var);
                                    o47Var.a.r(n47Var);
                                }
                                hashMap.clear();
                                q47Var.h.clear();
                                q47Var.l = false;
                                return;
                            }
                            return;
                        }
                    }
                }
                d47Var = d47Var2;
                am8 am8Var32 = this.Y;
                int i42 = am8Var32.e;
                if (z4) {
                }
                if (z5) {
                }
                this.Y = new am8(nzbVar2, d47Var, j3, j2, i42, f84Var, false, g9cVar, p9cVar, list, d47Var, am8Var32.l, am8Var32.m, am8Var32.n, am8Var32.o, j2, 0L, j2, 0L, false);
                if (z3) {
                }
            }
        }
        j = this.Y.c;
        if (z2) {
        }
        this.H.b();
        this.f0 = false;
        nzbVar = this.Y.a;
        if (z3) {
        }
        nzbVar2 = nzbVar;
        d47Var = d47Var2;
        am8 am8Var322 = this.Y;
        int i422 = am8Var322.e;
        if (z4) {
        }
        if (z5) {
        }
        this.Y = new am8(nzbVar2, d47Var, j3, j2, i422, f84Var, false, g9cVar, p9cVar, list, d47Var, am8Var322.l, am8Var322.m, am8Var322.n, am8Var322.o, j2, 0L, j2, 0L, false);
        if (z3) {
        }
    }

    public final void P() {
        hy6 hy6Var = this.H.i;
        this.c0 = hy6Var != null && hy6Var.g.h && this.b0;
    }

    public final void Q(long j, boolean z) {
        hy6 hy6Var = this.H.i;
        long j2 = j + (hy6Var == null ? 1000000000000L : hy6Var.p);
        this.n0 = j2;
        ((pg2) this.y.c).a(j2);
        for (gh9 gh9Var : this.a) {
            long j3 = this.n0;
            th0 d = gh9Var.d(hy6Var);
            if (d != null) {
                d.D(j3, false, z);
            }
        }
        for (hy6 hy6Var2 = r0.i; hy6Var2 != null; hy6Var2 = hy6Var2.m) {
            for (f94 f94Var : (f94[]) hy6Var2.o.d) {
                if (f94Var != null) {
                    f94Var.s();
                }
            }
        }
    }

    public final void R(nzb nzbVar, nzb nzbVar2) {
        if (nzbVar.p() && nzbVar2.p()) {
            return;
        }
        ArrayList arrayList = this.E;
        int size = arrayList.size() - 1;
        if (size < 0) {
            Collections.sort(arrayList);
        } else {
            zt2.t(arrayList.get(size));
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
        for (gh9 gh9Var : this.a) {
            long j3 = this.n0;
            long j4 = this.o0;
            th0 th0Var = gh9Var.c;
            th0 th0Var2 = gh9Var.a;
            long g = gh9.k(th0Var2) ? th0Var2.g(j3, j4) : Long.MAX_VALUE;
            if (th0Var != null && th0Var.n != 0) {
                g = Math.min(g, th0Var.g(j3, j4));
            }
            r2 = Math.min(r2, wjc.i0(g));
        }
        if (this.Y.m()) {
            hy6 hy6Var = this.H.i;
            if ((hy6Var != null ? hy6Var.m : null) != null) {
                if ((wjc.T(r2) * this.Y.o.a) + this.n0 >= r1.e()) {
                    r2 = Math.min(r2, j2);
                }
            }
        }
        this.h.a.sendEmptyMessageAtTime(2, j + r2);
    }

    public final void V(boolean z) {
        d47 d47Var = this.H.i.g.a;
        long X = X(d47Var, this.Y.s, true, false);
        if (X != this.Y.s) {
            am8 am8Var = this.Y;
            this.Y = x(d47Var, X, am8Var.c, am8Var.d, z, 5);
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
        d47 u;
        boolean z;
        long j;
        long j2;
        boolean z2;
        d47 d47Var;
        long j3;
        long j4;
        long j5;
        long j6;
        am8 am8Var;
        int i;
        long j7;
        int i2;
        long j8;
        d47 d47Var2;
        long j9;
        long X;
        am8 am8Var2;
        d47 d47Var3;
        nzb nzbVar;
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
            Pair m = d94Var.m(d94Var.Y.a);
            u = (d47) m.first;
            j2 = ((Long) m.second).longValue();
            z = !d94Var.Y.a.p();
            j = -9223372036854775807L;
        } else {
            Object obj = S.first;
            long longValue = ((Long) S.second).longValue();
            long j11 = c94Var.c == -9223372036854775807L ? -9223372036854775807L : longValue;
            jy6 jy6Var = d94Var.H;
            am8 am8Var3 = d94Var.Y;
            u = jy6Var.u(am8Var3, am8Var3.a, obj, longValue, true, false);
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
                    am8 am8Var4 = d94Var.Y;
                    if (S == null) {
                        if (am8Var4.e != 1) {
                            d94Var.o0(4);
                        }
                        d94Var.O(false, true, false, true);
                    } else {
                        try {
                            if (u.equals(am8Var4.b)) {
                                try {
                                    hy6 hy6Var = d94Var.H.i;
                                    if (hy6Var == null || !hy6Var.e || j2 == 0) {
                                        j6 = j2;
                                    } else {
                                        tp6 tp6Var = hy6Var.a;
                                        long j12 = d94Var.s.l;
                                        if (d94Var.U && j12 != -9223372036854775807L) {
                                            d94Var.T.getClass();
                                        }
                                        j6 = tp6Var.h(j2, d94Var.S);
                                    }
                                    if (wjc.i0(j6) == wjc.i0(d94Var.Y.s) && ((i = (am8Var = d94Var.Y).e) == 2 || i == 3)) {
                                        j7 = am8Var.s;
                                        i2 = 2;
                                        j8 = j7;
                                        z2 = z;
                                        d47Var2 = u;
                                        j9 = j;
                                        d94Var.Y = d94Var.x(d47Var2, j7, j9, j8, z2, i2);
                                    }
                                    z2 = z;
                                    d47Var = u;
                                    j5 = j;
                                } catch (Throwable th) {
                                    th = th;
                                    z2 = z;
                                    d47Var = u;
                                    j5 = j;
                                    j3 = j5;
                                    j4 = j2;
                                    d94Var.Y = d94Var.x(d47Var, j4, j3, j4, z2, 2);
                                    throw th;
                                }
                            } else {
                                z2 = z;
                                d47Var = u;
                                j5 = j;
                                j6 = j2;
                            }
                            d94Var.C0(nzbVar, d47Var3, nzbVar, am8Var2.b, j10, true);
                            d47Var2 = d47Var3;
                            j9 = j10;
                            j7 = X;
                            i2 = 2;
                            j8 = j7;
                            d94Var = this;
                            d94Var.Y = d94Var.x(d47Var2, j7, j9, j8, z2, i2);
                        } catch (Throwable th2) {
                            th = th2;
                            d47Var = d47Var3;
                            j3 = j10;
                            j4 = X;
                            d94Var.Y = d94Var.x(d47Var, j4, j3, j4, z2, 2);
                            throw th;
                        }
                        X = d94Var.X(d47Var, j6, d94Var.z(), d94Var.Y.e == 4);
                        z2 |= j2 != X;
                        am8Var2 = d94Var.Y;
                        d47Var3 = d47Var;
                        nzbVar = am8Var2.a;
                        j10 = j5;
                    }
                }
                z2 = z;
                d47Var2 = u;
                j7 = j2;
                j9 = j;
                i2 = 2;
                j8 = j7;
                d94Var = this;
                d94Var.Y = d94Var.x(d47Var2, j7, j9, j8, z2, i2);
            } catch (Throwable th3) {
                th = th3;
                z2 = z;
                d47Var = u;
                j4 = j2;
                j3 = j;
            }
        } catch (Throwable th4) {
            th = th4;
            z2 = z;
            d47Var = u;
            j3 = j;
        }
    }

    public final long X(d47 d47Var, long j, boolean z, boolean z2) {
        jy6 jy6Var;
        byte b;
        w0();
        boolean z3 = true;
        D0(false, true);
        if (z2 || this.Y.e == 3) {
            o0(2);
        }
        hy6 hy6Var = this.H.i;
        hy6 hy6Var2 = hy6Var;
        while (hy6Var2 != null && !d47Var.equals(hy6Var2.g.a)) {
            hy6Var2 = hy6Var2.m;
        }
        if (z || hy6Var != hy6Var2 || (hy6Var2 != null && hy6Var2.p + j < 0)) {
            for (int i = 0; i < this.a.length; i++) {
                h(i);
            }
            this.u0 = -9223372036854775807L;
            if (hy6Var2 != null) {
                while (true) {
                    jy6Var = this.H;
                    if (jy6Var.i == hy6Var2) {
                        break;
                    }
                    jy6Var.a();
                }
                jy6Var.s(hy6Var2);
                hy6Var2.p = 1000000000000L;
                q4f.p(!z());
                k(this.H.d().e(), new boolean[this.a.length]);
                a0(hy6Var2);
            }
        }
        f();
        if (this.U) {
            for (gh9 gh9Var : this.a) {
                if (gh9Var.j() && ((b = gh9Var.a.b) == 2 || b == 4)) {
                    this.V = true;
                    break;
                }
            }
        }
        jy6 jy6Var2 = this.H;
        if (hy6Var2 != null) {
            jy6Var2.s(hy6Var2);
            if (!hy6Var2.e) {
                hy6Var2.g = hy6Var2.g.b(j, -9223372036854775807L);
            } else if (hy6Var2.f) {
                if (this.U) {
                    this.T.getClass();
                    if (!this.Y.a.p() && hy6Var2.g.a.equals(this.Y.b)) {
                        long j2 = hy6Var2.p + j;
                        boolean z4 = true;
                        for (gh9 gh9Var2 : this.a) {
                            if (gh9Var2.j()) {
                                th0 d = gh9Var2.d(hy6Var2);
                                z4 &= d != null && d.I(j2);
                            }
                        }
                        if (z4) {
                            tp6 tp6Var = hy6Var2.a;
                            long j3 = this.Y.s;
                            t5a t5aVar = t5a.e;
                            if (tp6Var.h(j3, t5aVar) == hy6Var2.a.h(j, t5aVar)) {
                                z3 = false;
                            }
                        }
                    }
                }
                j = hy6Var2.a.k(j);
                hy6Var2.a.l(j - this.x);
            }
            Q(j, z3);
            C();
        } else {
            jy6Var2.b();
            Q(j, true);
        }
        t(false);
        this.h.h(2);
        return j;
    }

    public final void Y(zm8 zm8Var) {
        zm8Var.getClass();
        gob gobVar = this.h;
        if (zm8Var.e != this.r) {
            gobVar.c(15, zm8Var).b();
            return;
        }
        synchronized (zm8Var) {
        }
        try {
            zm8Var.a.d(zm8Var.c, zm8Var.d);
            zm8Var.a(true);
            int i = this.Y.e;
            if (i == 3 || i == 2) {
                gobVar.h(2);
            }
        } catch (Throwable th) {
            zm8Var.a(true);
            throw th;
        }
    }

    public final void Z(zm8 zm8Var) {
        Looper looper = zm8Var.e;
        if (looper.getThread().isAlive()) {
            this.F.a(looper, null).e(new zx3(this, zm8Var));
        } else {
            qnd.f("TAG", "Trying to send message on a dead thread.");
            zm8Var.a(false);
        }
    }

    @Override // fy6
    public final void a(gy6 gy6Var) {
        this.h.c(8, gy6Var).b();
    }

    public final void a0(hy6 hy6Var) {
        for (int i = 0; i < this.a.length; i++) {
            hy6Var.h[i] = true;
        }
    }

    @Override // imc
    public final void b(long j, long j2, mr4 mr4Var, MediaFormat mediaFormat) {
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
        sva svaVar;
        d94 d94Var;
        lf3 lf3Var = this.d;
        if (!lf3Var.j.equals(o00Var)) {
            lf3Var.j = o00Var;
            if (lf3Var.g.A0 && Build.VERSION.SDK_INT >= 32 && (svaVar = lf3Var.i) != null && svaVar.b && (d94Var = lf3Var.a) != null) {
                d94Var.h.c(10, null).b();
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
                        qnd.f("AudioFocusManager", "Specify a proper usage in the audio attributes for audio focus handling. Using AUDIOFOCUS_GAIN by default.");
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
                q4f.e("Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.", b != 1 || b == 0);
            }
            b = 0;
            b10Var.f = b;
            q4f.e("Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.", b != 1 || b == 0);
        }
        am8 am8Var = this.Y;
        boolean z2 = am8Var.l;
        A0(b10Var.c(am8Var.e, z2), am8Var.n, am8Var.m, z2);
    }

    public final void c(y84 y84Var, int i) {
        this.Z.a(1);
        q47 q47Var = this.I;
        if (i == -1) {
            i = q47Var.c.size();
        }
        u(q47Var.a(i, y84Var.a, y84Var.b), false);
    }

    public final void c0(int i) {
        for (gh9 gh9Var : this.a) {
            th0 th0Var = gh9Var.a;
            byte b = th0Var.b;
            if (b == 1 || b == 2) {
                th0Var.d(10, Integer.valueOf(i));
                th0 th0Var2 = gh9Var.c;
                if (th0Var2 != null) {
                    th0Var2.d(10, Integer.valueOf(i));
                }
            }
        }
    }

    public final void d() {
        for (gh9 gh9Var : this.a) {
            w1a w1aVar = this.U ? this.T : null;
            gh9Var.a.d(18, w1aVar);
            th0 th0Var = gh9Var.c;
            if (th0Var != null) {
                th0Var.d(18, w1aVar);
            }
        }
    }

    public final void d0(boolean z, kt2 kt2Var) {
        if (this.i0 != z) {
            this.i0 = z;
            if (!z) {
                for (gh9 gh9Var : this.a) {
                    gh9Var.n();
                }
            }
        }
        if (kt2Var != null) {
            kt2Var.e();
        }
    }

    public final boolean e() {
        if (this.P) {
            for (gh9 gh9Var : this.a) {
                if (gh9Var.g()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void e0(w84 w84Var) {
        for (gh9 gh9Var : this.a) {
            th0 th0Var = gh9Var.a;
            if (th0Var.b == 4) {
                th0Var.d(23, w84Var);
                th0 th0Var2 = gh9Var.c;
                if (th0Var2 != null) {
                    th0Var2.d(23, w84Var);
                }
            }
        }
    }

    public final void f() {
        th0 th0Var;
        if (this.P && e()) {
            for (gh9 gh9Var : this.a) {
                int c = gh9Var.c();
                ee3 ee3Var = this.y;
                if (gh9Var.g()) {
                    byte b = gh9Var.d;
                    byte b2 = 1;
                    boolean z = b == 5 || b == 2;
                    if (b != 5 && b != 3) {
                        b2 = 0;
                    }
                    if (z) {
                        try {
                            th0Var = gh9Var.a;
                        } catch (RuntimeException e) {
                            qnd.d("RendererHolder", "Disable prewarming failed.", e);
                        }
                    } else {
                        th0Var = gh9Var.c;
                        th0Var.getClass();
                    }
                    gh9Var.a(th0Var, ee3Var);
                    try {
                        gh9Var.l(z);
                    } catch (RuntimeException e2) {
                        qnd.d("RendererHolder", "Reset prewarming failed.", e2);
                    }
                    gh9Var.d = b2;
                }
                this.l0 -= c - gh9Var.c();
            }
            this.u0 = -9223372036854775807L;
        }
    }

    public final void f0(y84 y84Var) {
        this.Z.a(1);
        int i = y84Var.c;
        mra mraVar = y84Var.b;
        ArrayList arrayList = y84Var.a;
        if (i != -1) {
            this.m0 = new c94(new en8(arrayList, mraVar), y84Var.c, y84Var.d);
        }
        q47 q47Var = this.I;
        ArrayList arrayList2 = q47Var.c;
        q47Var.f(0, arrayList2.size());
        u(q47Var.a(arrayList2.size(), arrayList, mraVar), false);
    }

    @Override // bfa
    public final void g(cfa cfaVar) {
        this.h.c(9, (gy6) cfaVar).b();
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
        gh9[] gh9VarArr = this.a;
        int c = gh9VarArr[i].c();
        gh9 gh9Var = gh9VarArr[i];
        th0 th0Var = gh9Var.a;
        ee3 ee3Var = this.y;
        gh9Var.a(th0Var, ee3Var);
        th0 th0Var2 = gh9Var.c;
        if (th0Var2 != null) {
            byte b = gh9Var.d;
            boolean z = true;
            if (b != 5 && b != 1 && b != 3) {
                z = false;
            }
            gh9Var.a(th0Var2, ee3Var);
            gh9Var.l(false);
            if (z) {
                th0 th0Var3 = gh9Var.a;
                th0Var2.getClass();
                th0Var2.d(17, th0Var3);
            }
        }
        gh9Var.d = (byte) 0;
        G(i, false);
        this.l0 -= c;
    }

    public final void h0(bm8 bm8Var) {
        this.h.g(16);
        ee3 ee3Var = this.y;
        ee3Var.c(bm8Var);
        bm8 i = ee3Var.i();
        w(i, i.a, true, true);
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i;
        gob gobVar;
        int i2;
        hy6 hy6Var;
        d47 d47Var;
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
                    W((c94) message.obj);
                    break;
                case 4:
                    h0((bm8) message.obj);
                    break;
                case 5:
                    this.S = (t5a) message.obj;
                    break;
                case 6:
                    v0(false, true);
                    break;
                case 7:
                    K((kt2) message.obj);
                    return true;
                case 8:
                    v((gy6) message.obj);
                    break;
                case 9:
                    r((gy6) message.obj);
                    break;
                case 10:
                    this.d.i((o9c) message.obj);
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
                    Y((zm8) message.obj);
                    break;
                case 15:
                    Z((zm8) message.obj);
                    break;
                case 16:
                    bm8 bm8Var = (bm8) message.obj;
                    w(bm8Var, bm8Var.a, true, false);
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
                    M(message.arg1, message.arg2, (mra) message.obj);
                    break;
                case 21:
                    n0((mra) message.obj);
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
                case rt7.S /* 30 */:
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
                    p(message.arg1);
                    break;
                case 34:
                    q();
                    break;
                case 35:
                    p0((imc) message.obj);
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
                    l0((w1a) message.obj);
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
            jy6 jy6Var = this.H;
            if (b == 1 && e.r == null) {
                gh9 gh9Var = this.a[e.f];
                hy6 hy6Var2 = jy6Var.i;
                while (true) {
                    if (hy6Var2 == null) {
                        hy6Var2 = jy6Var.d();
                        break;
                    }
                    if (gh9Var.i(hy6Var2)) {
                        break;
                    }
                    hy6Var2 = hy6Var2.m;
                }
                if (hy6Var2 != null) {
                    e = e.a(hy6Var2.g.a);
                }
            }
            int i4 = e.f;
            byte b2 = e.d;
            gob gobVar2 = this.h;
            if (b2 == 1 && (d47Var = e.r) != null && A(i4, d47Var)) {
                this.v0 = true;
                f();
                hy6 k = jy6Var.k(i4);
                hy6 hy6Var3 = jy6Var.i;
                if (hy6Var3 != k) {
                    while (hy6Var3 != null) {
                        hy6 hy6Var4 = hy6Var3.m;
                        if (hy6Var4 == k) {
                            break;
                        }
                        hy6Var3 = hy6Var4;
                    }
                }
                jy6Var.s(hy6Var3);
                if (this.Y.e != 4) {
                    C();
                    gobVar2.h(2);
                }
            } else {
                f84 f84Var = this.r0;
                if (f84Var != null) {
                    f84Var.addSuppressed(e);
                    e = this.r0;
                }
                if (e.d != 1 || jy6Var.i == jy6Var.f()) {
                    gobVar = gobVar2;
                } else {
                    hy6 hy6Var5 = jy6Var.i;
                    while (true) {
                        if (hy6Var5 == null) {
                            hy6Var5 = jy6Var.d();
                            break;
                        }
                        if (hy6Var5.g.a.equals(e.r)) {
                            break;
                        }
                        hy6Var5 = hy6Var5.m;
                    }
                    while (true) {
                        hy6Var = jy6Var.i;
                        if (hy6Var == hy6Var5) {
                            break;
                        }
                        jy6Var.a();
                    }
                    q4f.k(hy6Var);
                    E(message.what);
                    iy6 iy6Var = hy6Var.g;
                    d47 d47Var2 = iy6Var.a;
                    long j = iy6Var.b;
                    gobVar = gobVar2;
                    this.Y = x(d47Var2, j, iy6Var.d, j, true, 0);
                }
                if (e.s && (this.r0 == null || (i2 = e.a) == 5004 || i2 == 5003)) {
                    qnd.g("ExoPlayerImplInternal", "Recoverable renderer error", e);
                    if (this.r0 == null) {
                        this.r0 = e;
                    }
                    fob c = gobVar.c(25, e);
                    Handler handler = gobVar.a;
                    Message message2 = c.a;
                    message2.getClass();
                    handler.sendMessageAtFrontOfQueue(message2);
                    c.a();
                } else {
                    qnd.d("ExoPlayerImplInternal", "Playback error", e);
                    v0(true, false);
                    this.Y = this.Y.f(e);
                }
            }
        } catch (ii0 e2) {
            s(e2, 1002);
        } catch (j93 e3) {
            s(e3, e3.a);
        } catch (RuntimeException e4) {
            f84 f84Var2 = new f84(2, e4, ((e4 instanceof IllegalStateException) || (e4 instanceof IllegalArgumentException)) ? 1004 : 1000);
            qnd.d("ExoPlayerImplInternal", "Playback error", f84Var2);
            v0(true, false);
            this.Y = this.Y.f(f84Var2);
        } catch (lt3 e5) {
            s(e5, e5.a);
        } catch (o48 e6) {
            boolean z2 = e6.a;
            byte b3 = e6.b;
            if (b3 == 1) {
                i = z2 ? 3001 : 3003;
            } else {
                if (b3 == 4) {
                    i = z2 ? 3002 : 3004;
                }
                s(e6, r3);
            }
            r3 = i;
            s(e6, r3);
        } catch (IOException e7) {
            s(e7, 2000);
        }
        E(message.what);
        return true;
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
    public final void i() {
        long j;
        int i;
        boolean z;
        boolean z2;
        long j2;
        boolean z3;
        am8 am8Var;
        long j3;
        boolean z4;
        boolean z5;
        long j4;
        boolean z6;
        boolean z7;
        am8 am8Var2;
        int i2;
        byte b;
        long j5;
        iy6 e;
        hy6 hy6Var;
        long j6;
        int i3;
        hy6 d;
        hy6 d2;
        byte b2;
        gh9[] gh9VarArr;
        jy6 jy6Var;
        boolean z8;
        hy6 hy6Var2;
        hy6 hy6Var3;
        int i4;
        hy6 a;
        boolean z9;
        byte b3;
        int i5;
        int i6;
        int i7;
        boolean z10;
        hy6[] hy6VarArr;
        byte b4;
        hy6 hy6Var4;
        byte b5;
        byte b6;
        hy6 c;
        hy6 hy6Var5;
        boolean z11;
        p9c p9cVar;
        long j7;
        boolean z12;
        this.F.getClass();
        long uptimeMillis = SystemClock.uptimeMillis();
        this.h.g(2);
        am8 am8Var3 = this.Y;
        int i8 = am8Var3.e;
        if (i8 == 1 || i8 == 4) {
            return;
        }
        int i9 = 0;
        if (am8Var3.a.p() || !this.I.l) {
            j = uptimeMillis;
            i = 5;
        } else {
            this.H.r(this.n0);
            jy6 jy6Var2 = this.H;
            hy6 hy6Var6 = jy6Var2.l;
            if (hy6Var6 == null || (!hy6Var6.g.i && hy6Var6.g() && jy6Var2.l.g.e != -9223372036854775807L && jy6Var2.n < 100)) {
                jy6 jy6Var3 = this.H;
                long j8 = this.n0;
                am8 am8Var4 = this.Y;
                j5 = -9223372036854775807L;
                hy6 hy6Var7 = jy6Var3.l;
                if (hy6Var7 == null) {
                    j = uptimeMillis;
                    e = jy6Var3.h(am8Var4.a, am8Var4.b, am8Var4.c, am8Var4.s, -9223372036854775807L);
                } else {
                    j = uptimeMillis;
                    e = jy6Var3.e(am8Var4.a, hy6Var7, j8);
                }
                if (e != null) {
                    jy6 jy6Var4 = this.H;
                    hy6 hy6Var8 = jy6Var4.l;
                    long j9 = hy6Var8 == null ? 1000000000000L : (hy6Var8.p + hy6Var8.g.e) - e.b;
                    int i10 = 0;
                    while (true) {
                        if (i10 >= jy6Var4.q.size()) {
                            hy6Var = null;
                            break;
                        }
                        iy6 iy6Var = ((hy6) jy6Var4.q.get(i10)).g;
                        long j10 = iy6Var.e;
                        long j11 = e.e;
                        if ((j10 == -9223372036854775807L || j10 == j11) && iy6Var.b == e.b && iy6Var.a.equals(e.a)) {
                            hy6Var = (hy6) jy6Var4.q.remove(i10);
                            break;
                        }
                        i10++;
                    }
                    if (hy6Var == null) {
                        d94 d94Var = (d94) jy6Var4.e.b;
                        th0[] th0VarArr = d94Var.b;
                        lf3 lf3Var = d94Var.d;
                        de3 de3Var = d94Var.f;
                        vm8 vm8Var = d94Var.L;
                        de3Var.getClass();
                        z17 z17Var = new z17(de3Var, vm8Var);
                        q47 q47Var = d94Var.I;
                        p9c p9cVar2 = d94Var.e;
                        d94Var.t0.getClass();
                        hy6Var = new hy6(th0VarArr, j9, lf3Var, z17Var, q47Var, e, p9cVar2);
                    } else {
                        hy6Var.g = e;
                        hy6Var.p = j9;
                    }
                    hy6 hy6Var9 = jy6Var4.l;
                    if (hy6Var9 == null) {
                        jy6Var4.i = hy6Var;
                        Arrays.fill(jy6Var4.j, hy6Var);
                        Arrays.fill(jy6Var4.k, hy6Var);
                    } else if (hy6Var != hy6Var9.m) {
                        hy6Var9.b();
                        hy6Var9.m = hy6Var;
                        hy6Var9.c();
                    }
                    jy6Var4.o = null;
                    jy6Var4.l = hy6Var;
                    jy6Var4.n++;
                    jy6Var4.q();
                    if (!hy6Var.d) {
                        long j12 = e.b;
                        hy6Var.d = true;
                        hy6Var.a.o(this, j12);
                    } else if (hy6Var.e) {
                        this.h.c(8, hy6Var.a).b();
                    }
                    if (this.H.i == hy6Var) {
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
            jy6 jy6Var5 = this.H;
            long j13 = 10000000;
            if (!this.c0 && this.P && !this.v0 && !e() && (c = jy6Var5.c()) != null && c == jy6Var5.d() && (hy6Var5 = c.m) != null && (z11 = hy6Var5.e)) {
                q4f.p(z11);
                if (((long) ((hy6Var5.e() - this.n0) / this.y.i().a)) > 10000000) {
                    j6 = 10000000;
                    i3 = 0;
                } else {
                    int i11 = 0;
                    while (true) {
                        hy6[] hy6VarArr2 = jy6Var5.k;
                        if (i11 >= hy6VarArr2.length) {
                            break;
                        }
                        hy6 hy6Var10 = hy6VarArr2[i11];
                        hy6Var10.getClass();
                        hy6VarArr2[i11] = hy6Var10.m;
                        jy6Var5.q();
                        i11++;
                    }
                    gh9[] gh9VarArr2 = this.a;
                    i9 = 0;
                    hy6 c2 = jy6Var5.c();
                    if (c2 != null) {
                        p9c p9cVar3 = c2.o;
                        boolean z13 = false;
                        while (i9 < gh9VarArr2.length) {
                            if (p9cVar3.q(i9)) {
                                gh9 gh9Var = gh9VarArr2[i9];
                                if (gh9Var.c == null || gh9Var.g()) {
                                    p9cVar = p9cVar3;
                                    j7 = j13;
                                    z12 = false;
                                } else {
                                    gh9 gh9Var2 = gh9VarArr2[i9];
                                    q4f.p(!gh9Var2.g());
                                    if (gh9.k(gh9Var2.a)) {
                                        gh9Var2.d = (byte) 4;
                                    } else {
                                        th0 th0Var = gh9Var2.c;
                                        if (th0Var != null && th0Var.n != 0) {
                                            gh9Var2.d = (byte) 5;
                                        } else if (gh9Var2.d == 0) {
                                            gh9Var2.d = (byte) 2;
                                        } else {
                                            gh9Var2.d = (byte) 3;
                                        }
                                    }
                                    p9cVar = p9cVar3;
                                    j7 = j13;
                                    z12 = false;
                                    j(c2, i9, false, c2.e());
                                }
                            } else {
                                p9cVar = p9cVar3;
                                j7 = j13;
                                z12 = z13;
                            }
                            i9++;
                            z13 = z12;
                            p9cVar3 = p9cVar;
                            j13 = j7;
                        }
                        j6 = j13;
                        boolean z14 = z13;
                        i3 = z14;
                        if (e()) {
                            this.u0 = c2.a.n();
                            i3 = z14;
                            if (!c2.g()) {
                                jy6Var5.s(c2);
                                t(z14);
                                C();
                                i3 = z14;
                            }
                        }
                    }
                }
                boolean z15 = this.P;
                gh9[] gh9VarArr3 = this.a;
                jy6 jy6Var6 = this.H;
                d = jy6Var6.d();
                if (d != null) {
                    if (d.m != null && !this.c0) {
                        hy6 d3 = jy6Var6.d();
                        if (d3.e) {
                            gh9[] gh9VarArr4 = this.a;
                            int length = gh9VarArr4.length;
                            int i12 = i3;
                            while (true) {
                                if (i12 < length) {
                                    gh9 gh9Var3 = gh9VarArr4[i12];
                                    if (!gh9Var3.e(d3, gh9Var3.a) || !gh9Var3.e(d3, gh9Var3.c)) {
                                        break;
                                    } else {
                                        i12++;
                                    }
                                } else if (!e() || jy6Var6.c() != jy6Var6.d()) {
                                    hy6 hy6Var11 = d.m;
                                    if (hy6Var11.e || this.n0 >= hy6Var11.e()) {
                                        boolean z16 = d.m.e;
                                        if (z16) {
                                            q4f.p(z16);
                                        }
                                        p9c p9cVar4 = d.o;
                                        int i13 = i3;
                                        while (true) {
                                            hy6VarArr = jy6Var6.j;
                                            if (i13 >= hy6VarArr.length) {
                                                break;
                                            }
                                            hy6[] hy6VarArr3 = jy6Var6.k;
                                            hy6 hy6Var12 = hy6VarArr3[i13];
                                            hy6 hy6Var13 = hy6VarArr[i13];
                                            if (hy6Var12 == hy6Var13) {
                                                hy6Var13.getClass();
                                                hy6VarArr3[i13] = hy6Var13.m;
                                            }
                                            hy6 hy6Var14 = hy6VarArr[i13];
                                            hy6Var14.getClass();
                                            hy6VarArr[i13] = hy6Var14.m;
                                            jy6Var6.q();
                                            hy6VarArr[i13].getClass();
                                            i13++;
                                        }
                                        hy6 hy6Var15 = hy6VarArr[i3];
                                        hy6Var15.getClass();
                                        p9c p9cVar5 = hy6Var15.o;
                                        nzb nzbVar = this.Y.a;
                                        long j14 = j5;
                                        C0(nzbVar, hy6Var15.g.a, nzbVar, d.g.a, -9223372036854775807L, false);
                                        if (hy6Var15.e && ((z15 && this.u0 != j14) || hy6Var15.a.n() != j14)) {
                                            this.u0 = j14;
                                            boolean z17 = z15 && !this.v0;
                                            if (z17) {
                                                int i14 = 0;
                                                while (true) {
                                                    if (i14 >= gh9VarArr3.length) {
                                                        break;
                                                    }
                                                    boolean q = p9cVar5.q(i14);
                                                    f94[] f94VarArr = (f94[]) p9cVar5.d;
                                                    if (q && gh9VarArr3[i14].a.b != -2 && !uk7.a(f94VarArr[i14].n().t, f94VarArr[i14].n().l) && !gh9VarArr3[i14].g()) {
                                                        z17 = false;
                                                        break;
                                                    }
                                                    i14++;
                                                }
                                            }
                                            if (!z17) {
                                                long e2 = hy6Var15.e();
                                                int length2 = gh9VarArr3.length;
                                                int i15 = 0;
                                                while (i15 < length2) {
                                                    gh9 gh9Var4 = gh9VarArr3[i15];
                                                    th0 th0Var2 = gh9Var4.c;
                                                    th0 th0Var3 = gh9Var4.a;
                                                    if (gh9.k(th0Var3) && (b6 = gh9Var4.d) != 5 && b6 != 2) {
                                                        gh9.o(th0Var3, e2);
                                                    }
                                                    if (th0Var2 == null || th0Var2.n == 0 || (b5 = gh9Var4.d) == 4 || b5 == 3) {
                                                        hy6Var4 = hy6Var15;
                                                    } else {
                                                        hy6Var4 = hy6Var15;
                                                        gh9.o(th0Var2, e2);
                                                    }
                                                    i15++;
                                                    hy6Var15 = hy6Var4;
                                                }
                                                hy6 hy6Var16 = hy6Var15;
                                                if (!hy6Var16.g()) {
                                                    jy6Var6.s(hy6Var16);
                                                    t(false);
                                                    C();
                                                }
                                            }
                                        }
                                        for (gh9 gh9Var5 : gh9VarArr3) {
                                            long e3 = hy6Var15.e();
                                            th0 th0Var4 = gh9Var5.a;
                                            int i16 = gh9Var5.b;
                                            boolean q2 = p9cVar4.q(i16);
                                            boolean q3 = p9cVar5.q(i16);
                                            th0 th0Var5 = gh9Var5.c;
                                            if (th0Var5 == null || (b4 = gh9Var5.d) == 4 || b4 == 3 || (b4 == 0 && gh9.k(th0Var4))) {
                                                th0Var5 = th0Var4;
                                            }
                                            if (q2 && !th0Var5.E) {
                                                boolean z18 = th0Var4.b == -2;
                                                fh9 fh9Var = ((fh9[]) p9cVar4.c)[i16];
                                                fh9 fh9Var2 = ((fh9[]) p9cVar5.c)[i16];
                                                if (!q3 || !Objects.equals(fh9Var2, fh9Var) || z18 || gh9Var5.g()) {
                                                    gh9.o(th0Var5, e3);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else if (d.g.i || this.c0) {
                        for (gh9 gh9Var6 : gh9VarArr3) {
                            if (gh9Var6.i(d)) {
                                th0 d4 = gh9Var6.d(d);
                                d4.getClass();
                                if (d4.m()) {
                                    long j15 = d.g.e;
                                    long j16 = (j15 == j5 || j15 == Long.MIN_VALUE) ? j5 : j15 + d.p;
                                    th0 d5 = gh9Var6.d(d);
                                    d5.getClass();
                                    gh9.o(d5, j16);
                                }
                            }
                        }
                    }
                }
                jy6 jy6Var7 = this.H;
                d2 = jy6Var7.d();
                if (d2 != null && jy6Var7.i != d2) {
                    for (i7 = 0; i7 < this.a.length; i7++) {
                        if (!d2.h[i7]) {
                            hy6 d6 = jy6Var7.d();
                            p9c p9cVar6 = d6.o;
                            gh9[] gh9VarArr5 = this.a;
                            boolean z19 = true;
                            for (gh9 gh9Var7 : gh9VarArr5) {
                                int c3 = gh9Var7.c();
                                ee3 ee3Var = this.y;
                                int m = gh9Var7.m(gh9Var7.a, d6, p9cVar6, ee3Var);
                                int m2 = gh9Var7.m(gh9Var7.c, d6, p9cVar6, ee3Var);
                                if (m == 1) {
                                    m = m2;
                                }
                                if ((m & 2) != 0 && (z10 = this.k0) && z10) {
                                    this.k0 = false;
                                    if (this.Y.p) {
                                        this.h.h(2);
                                    }
                                }
                                this.l0 -= c3 - gh9Var7.c();
                                z19 &= (m & 1) != 0;
                            }
                            if (z19) {
                                for (int i17 = 0; i17 < gh9VarArr5.length; i17++) {
                                    if (p9cVar6.q(i17) && !gh9VarArr5[i17].i(d6)) {
                                        j(d6, i17, false, d6.e());
                                    }
                                }
                            }
                            b2 = 3;
                            if (z19) {
                                a0(jy6Var7.d());
                            }
                            gh9VarArr = this.a;
                            jy6Var = this.H;
                            z8 = false;
                            loop9: while (s0() && !this.c0 && (hy6Var2 = jy6Var.i) != null && (hy6Var3 = hy6Var2.m) != null && this.n0 >= hy6Var3.e()) {
                                for (i4 = 0; i4 < this.a.length; i4++) {
                                    if (!hy6Var3.h[i4]) {
                                        break loop9;
                                    }
                                }
                                if (z8) {
                                    E(-1);
                                }
                                this.v0 = false;
                                a = jy6Var.a();
                                a.getClass();
                                if (this.Y.b.a.equals(a.g.a.a)) {
                                    d47 d47Var = this.Y.b;
                                    if (d47Var.b == -1) {
                                        d47 d47Var2 = a.g.a;
                                        if (d47Var2.b == -1 && d47Var.e != d47Var2.e) {
                                            z9 = true;
                                            iy6 iy6Var2 = a.g;
                                            d47 d47Var3 = iy6Var2.a;
                                            boolean z20 = z9;
                                            long j17 = iy6Var2.b;
                                            b3 = b2;
                                            this.Y = x(d47Var3, j17, iy6Var2.d, j17, !z20, 0);
                                            P();
                                            B0();
                                            for (i5 = 0; i5 < gh9VarArr.length; i5++) {
                                                if ((!this.P ? false : this.a[i5].g()) && a == jy6Var.k[i5]) {
                                                    gh9 gh9Var8 = gh9VarArr[i5];
                                                    byte b7 = gh9Var8.d;
                                                    if (b7 == 4 || b7 == 5) {
                                                        boolean z21 = b7 == 5;
                                                        th0 th0Var6 = gh9Var8.a;
                                                        th0 th0Var7 = gh9Var8.c;
                                                        if (z21) {
                                                            th0Var7.getClass();
                                                            th0Var7.d(17, th0Var6);
                                                        } else {
                                                            th0Var7.getClass();
                                                            th0Var6.d(17, th0Var7);
                                                        }
                                                        gh9Var8.d = gh9Var8.d == 5 ? (byte) 0 : (byte) 1;
                                                    } else if (b7 == 2) {
                                                        gh9Var8.d = (byte) 0;
                                                    } else if (b7 == b3) {
                                                        gh9Var8.d = (byte) 1;
                                                    }
                                                }
                                            }
                                            if (this.Y.e == b3) {
                                                u0();
                                            }
                                            p9c p9cVar7 = jy6Var.i.o;
                                            for (i6 = 0; i6 < gh9VarArr.length; i6++) {
                                                if (p9cVar7.q(i6)) {
                                                    gh9 gh9Var9 = gh9VarArr[i6];
                                                    th0 th0Var8 = gh9Var9.c;
                                                    th0 th0Var9 = gh9Var9.a;
                                                    if (gh9.k(th0Var9)) {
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
                                iy6 iy6Var22 = a.g;
                                d47 d47Var32 = iy6Var22.a;
                                boolean z202 = z9;
                                long j172 = iy6Var22.b;
                                b3 = b2;
                                this.Y = x(d47Var32, j172, iy6Var22.d, j172, !z202, 0);
                                P();
                                B0();
                                while (i5 < gh9VarArr.length) {
                                }
                                if (this.Y.e == b3) {
                                }
                                p9c p9cVar72 = jy6Var.i.o;
                                while (i6 < gh9VarArr.length) {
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
                gh9VarArr = this.a;
                jy6Var = this.H;
                z8 = false;
                loop9: while (s0()) {
                    while (i4 < this.a.length) {
                    }
                    if (z8) {
                    }
                    this.v0 = false;
                    a = jy6Var.a();
                    a.getClass();
                    if (this.Y.b.a.equals(a.g.a.a)) {
                    }
                    z9 = false;
                    iy6 iy6Var222 = a.g;
                    d47 d47Var322 = iy6Var222.a;
                    boolean z2022 = z9;
                    long j1722 = iy6Var222.b;
                    b3 = b2;
                    this.Y = x(d47Var322, j1722, iy6Var222.d, j1722, !z2022, 0);
                    P();
                    B0();
                    while (i5 < gh9VarArr.length) {
                    }
                    if (this.Y.e == b3) {
                    }
                    p9c p9cVar722 = jy6Var.i.o;
                    while (i6 < gh9VarArr.length) {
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
            gh9[] gh9VarArr32 = this.a;
            jy6 jy6Var62 = this.H;
            d = jy6Var62.d();
            if (d != null) {
            }
            jy6 jy6Var72 = this.H;
            d2 = jy6Var72.d();
            if (d2 != null) {
                while (i7 < this.a.length) {
                }
            }
            b2 = 3;
            gh9VarArr = this.a;
            jy6Var = this.H;
            z8 = false;
            loop9: while (s0()) {
            }
            i = 5;
            this.t0.getClass();
        }
        hy6 hy6Var17 = this.H.i;
        long j18 = j;
        if (hy6Var17 == null) {
            U(j18);
            return;
        }
        Trace.beginSection("doSomeWork");
        B0();
        if (hy6Var17.e) {
            this.F.getClass();
            this.o0 = wjc.T(SystemClock.elapsedRealtime());
            hy6Var17.a.l(this.Y.s - this.x);
            int i18 = 0;
            boolean z22 = false;
            z = true;
            z2 = true;
            while (true) {
                gh9[] gh9VarArr6 = this.a;
                if (i18 >= gh9VarArr6.length) {
                    break;
                }
                gh9 gh9Var10 = gh9VarArr6[i18];
                if (gh9Var10.c() == 0) {
                    G(i18, false);
                } else {
                    long j19 = this.n0;
                    long j20 = this.o0;
                    th0 th0Var10 = gh9Var10.c;
                    th0 th0Var11 = gh9Var10.a;
                    if (gh9.k(th0Var11)) {
                        th0Var11.B(j19, j20);
                    }
                    if (th0Var10 != null && th0Var10.n != 0) {
                        th0Var10.B(j19, j20);
                    }
                    boolean z23 = z2 && gh9Var10.f();
                    boolean z24 = (this.V && gh9Var10.j() && ((b = gh9Var10.a.b) == 2 || b == 4) && !gh9Var10.f()) ? true : z22;
                    th0 d7 = gh9Var10.d(hy6Var17);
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
            hy6Var17.a.j();
            z = true;
            z2 = true;
        }
        long j21 = hy6Var17.g.e;
        if (z2 && hy6Var17.e) {
            j2 = -9223372036854775807L;
            if (j21 == -9223372036854775807L || j21 <= this.Y.s) {
                z3 = true;
                if (z3 && this.c0) {
                    this.c0 = false;
                    int i19 = this.Y.n;
                    this.Z.a(0);
                    A0(this.Q.c(this.Y.e, false), i19, i, false);
                }
                if (z3 || !hy6Var17.g.i) {
                    am8Var = this.Y;
                    if (am8Var.e != 2) {
                        jy6 jy6Var8 = this.H;
                        if (this.l0 == 0) {
                            z6 = B();
                            j3 = j2;
                        } else {
                            if (z) {
                                if (am8Var.g) {
                                    hy6 hy6Var18 = jy6Var8.i;
                                    long j22 = t0(am8Var.a, hy6Var18.g.a) ? this.J.h : j2;
                                    hy6 hy6Var19 = jy6Var8.l;
                                    boolean z26 = hy6Var19.g() && hy6Var19.g.i;
                                    boolean z27 = hy6Var19.g.a.c() && !hy6Var19.e;
                                    if (!z26 && !z27) {
                                        long o = o(hy6Var19.d());
                                        de3 de3Var2 = this.f;
                                        vm8 vm8Var2 = this.L;
                                        nzb nzbVar2 = this.Y.a;
                                        d47 d47Var4 = hy6Var18.g.a;
                                        float f = this.y.i().a;
                                        j3 = j2;
                                        boolean z28 = this.Y.l;
                                        boolean z29 = this.d0;
                                        de3Var2.getClass();
                                        long j23 = j22;
                                        ix6 ix6Var = nzbVar2.m(nzbVar2.g(d47Var4.a, de3Var2.b).c, de3Var2.a, 0L).b.b;
                                        if (ix6Var != null) {
                                            String scheme = ix6Var.a.getScheme();
                                            if (TextUtils.isEmpty(scheme) || de3.q.contains(scheme)) {
                                                z5 = true;
                                                long H = wjc.H(o, f);
                                                j4 = !z29 ? z5 ? de3Var2.k : de3Var2.j : z5 ? de3Var2.i : de3Var2.h;
                                                if (j23 != j3) {
                                                    j4 = Math.min(j23 / 2, j4);
                                                }
                                                if (j4 > 0 && H < j4) {
                                                    if (!(!z5 ? de3Var2.l : false)) {
                                                        int b8 = de3Var2.b(vm8Var2);
                                                        ce3 ce3Var = (ce3) de3Var2.o.get(vm8Var2);
                                                        ce3Var.getClass();
                                                    }
                                                }
                                                z6 = true;
                                            }
                                        }
                                        z5 = false;
                                        long H2 = wjc.H(o, f);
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
                                        gh9[] gh9VarArr7 = this.a;
                                        if (i20 >= gh9VarArr7.length) {
                                            break;
                                        }
                                        if (gh9VarArr7[i20].i(hy6Var17)) {
                                            F(i20);
                                        }
                                        i20++;
                                    }
                                    am8 am8Var5 = this.Y;
                                    if (!am8Var5.g && am8Var5.r < 500000 && y(this.H.l) && s0()) {
                                        long j24 = this.s0;
                                        eob eobVar = this.F;
                                        if (j24 == -9223372036854775807L) {
                                            eobVar.getClass();
                                            this.s0 = SystemClock.elapsedRealtime();
                                        } else {
                                            eobVar.getClass();
                                            if (SystemClock.elapsedRealtime() - this.s0 >= 4000) {
                                                throw new ilb(0, 4000);
                                            }
                                        }
                                        boolean z30 = (s0() || this.Y.e != 3) ? false : z4;
                                        z7 = (!this.k0 && this.j0 && z30) ? z4 : false;
                                        am8Var2 = this.Y;
                                        if (am8Var2.p != z7) {
                                            am8Var2 = am8Var2.i(z7);
                                            this.Y = am8Var2;
                                        }
                                        this.j0 = false;
                                        if (!z7 && (i2 = am8Var2.e) != 4 && (z30 || i2 == 2 || (i2 == 3 && this.l0 != 0))) {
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
                                am8Var2 = this.Y;
                                if (am8Var2.p != z7) {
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
                            for (hy6 hy6Var20 = this.H.i; hy6Var20 != null; hy6Var20 = hy6Var20.m) {
                                for (f94 f94Var : (f94[]) hy6Var20.o.d) {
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
                    am8Var2 = this.Y;
                    if (am8Var2.p != z7) {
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
                am8Var2 = this.Y;
                if (am8Var2.p != z7) {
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
        am8Var = this.Y;
        if (am8Var.e != 2) {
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
        am8Var2 = this.Y;
        if (am8Var2.p != z7) {
        }
        this.j0 = false;
        if (!z7) {
        }
        Trace.endSection();
    }

    public final void i0(h84 h84Var) {
        this.t0 = h84Var;
        nzb nzbVar = this.Y.a;
        jy6 jy6Var = this.H;
        jy6Var.getClass();
        h84Var.getClass();
        if (jy6Var.q.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jy6Var.q.size(); i++) {
            ((hy6) jy6Var.q.get(i)).i();
        }
        jy6Var.q = arrayList;
        jy6Var.m = null;
        jy6Var.p();
    }

    public final void j(hy6 hy6Var, int i, boolean z, long j) {
        gh9 gh9Var = this.a[i];
        boolean j2 = gh9Var.j();
        th0 th0Var = gh9Var.a;
        if (j2) {
            return;
        }
        boolean z2 = hy6Var == this.H.i;
        p9c p9cVar = hy6Var.o;
        fh9 fh9Var = ((fh9[]) p9cVar.c)[i];
        f94 f94Var = ((f94[]) p9cVar.d)[i];
        boolean z3 = s0() && this.Y.e == 3;
        boolean z4 = !z && z3;
        this.l0++;
        rz9 rz9Var = hy6Var.c[i];
        long j3 = hy6Var.p;
        d47 d47Var = hy6Var.g.a;
        th0 th0Var2 = gh9Var.c;
        int length = f94Var != null ? f94Var.length() : 0;
        mr4[] mr4VarArr = new mr4[length];
        for (int i2 = 0; i2 < length; i2++) {
            f94Var.getClass();
            mr4VarArr[i2] = f94Var.i(i2);
        }
        byte b = gh9Var.d;
        ee3 ee3Var = this.y;
        if (b == 0 || b == 2 || b == 5) {
            gh9Var.e = true;
            q4f.p(th0Var.n == 0);
            th0Var.d = fh9Var;
            th0Var.H = d47Var;
            th0Var.n = (byte) 1;
            th0Var.r(z4, z2);
            th0Var.C(mr4VarArr, rz9Var, j, j3, d47Var);
            th0Var.D(j, z4, true);
            ee3Var.f(th0Var);
        } else {
            gh9Var.f = true;
            th0Var2.getClass();
            q4f.p(th0Var2.n == 0);
            th0Var2.d = fh9Var;
            th0Var2.H = d47Var;
            th0Var2.n = (byte) 1;
            th0Var2.r(z4, z2);
            th0Var2.C(mr4VarArr, rz9Var, j, j3, d47Var);
            th0Var2.D(j, z4, true);
            ee3Var.f(th0Var2);
        }
        x84 x84Var = new x84(this);
        th0 d = gh9Var.d(hy6Var);
        d.getClass();
        d.d(11, x84Var);
        if (z3 && z2) {
            gh9Var.p();
        }
    }

    public final void j0(int i) {
        this.g0 = i;
        nzb nzbVar = this.Y.a;
        jy6 jy6Var = this.H;
        jy6Var.g = i;
        int w = jy6Var.w(nzbVar);
        if ((w & 1) != 0) {
            V(true);
        } else if ((w & 2) != 0) {
            f();
        }
        t(false);
    }

    public final void k(long j, boolean[] zArr) {
        gh9[] gh9VarArr;
        d94 d94Var;
        long j2;
        q4f.p(!z());
        hy6 d = this.H.d();
        p9c p9cVar = d.o;
        int i = 0;
        while (true) {
            gh9VarArr = this.a;
            if (i >= gh9VarArr.length) {
                break;
            }
            if (!p9cVar.q(i)) {
                gh9VarArr[i].n();
            }
            i++;
        }
        int i2 = 0;
        while (i2 < gh9VarArr.length) {
            if (!p9cVar.q(i2) || gh9VarArr[i2].i(d)) {
                d94Var = this;
                j2 = j;
            } else {
                d94Var = this;
                j2 = j;
                d94Var.j(d, i2, zArr[i2], j2);
            }
            i2++;
            this = d94Var;
            j = j2;
        }
    }

    public final void k0(boolean z) {
        if (!z) {
            c94 c94Var = this.W;
            gob gobVar = this.h;
            if (c94Var != null && this.V && !gobVar.a.hasMessages(37)) {
                this.X++;
            }
            int i = this.X;
            if (i > 0) {
                this.O.e(new en3((Object) this, i, (byte) 7));
            }
            this.X = 0;
            this.V = false;
            gobVar.g(37);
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

    public final long l(nzb nzbVar, Object obj, long j) {
        kzb kzbVar = this.w;
        int i = nzbVar.g(obj, kzbVar).c;
        mzb mzbVar = this.s;
        nzbVar.n(i, mzbVar);
        if (mzbVar.e != -9223372036854775807L && mzbVar.a() && mzbVar.h) {
            return wjc.T(wjc.E(mzbVar.f) - mzbVar.e) - (j + kzbVar.e);
        }
        return -9223372036854775807L;
    }

    public final void l0(w1a w1aVar) {
        this.T = w1aVar;
        d();
    }

    public final Pair m(nzb nzbVar) {
        long j = 0;
        if (nzbVar.p()) {
            return Pair.create(am8.u, 0L);
        }
        int a = nzbVar.a(this.h0);
        Pair i = nzbVar.i(this.s, this.w, a, -9223372036854775807L);
        d47 u = this.H.u(this.Y, nzbVar, i.first, 0L, true, false);
        long longValue = ((Long) i.second).longValue();
        if (u.c()) {
            Object obj = u.a;
            kzb kzbVar = this.w;
            nzbVar.g(obj, kzbVar);
            if (u.c == kzbVar.e(u.b)) {
                ea eaVar = ea.c;
            }
        } else {
            j = longValue;
        }
        return Pair.create(u, Long.valueOf(j));
    }

    public final void m0(boolean z) {
        this.h0 = z;
        nzb nzbVar = this.Y.a;
        jy6 jy6Var = this.H;
        jy6Var.h = z;
        int w = jy6Var.w(nzbVar);
        if ((w & 1) != 0) {
            V(true);
        } else if ((w & 2) != 0) {
            f();
        }
        t(false);
    }

    public final long n(hy6 hy6Var, int i) {
        if (hy6Var == null) {
            return 0L;
        }
        if (hy6Var.e) {
            gh9[] gh9VarArr = this.a;
            if (gh9VarArr[i].i(hy6Var)) {
                th0 d = gh9VarArr[i].d(hy6Var);
                Objects.requireNonNull(d);
                return d.y;
            }
        }
        return hy6Var.p;
    }

    public final void n0(mra mraVar) {
        this.Z.a(1);
        q47 q47Var = this.I;
        int size = q47Var.c.size();
        if (mraVar.c() != size) {
            mraVar = mraVar.a().b(0, size);
        }
        q47Var.k = mraVar;
        u(q47Var.b(), false);
    }

    public final long o(long j) {
        hy6 hy6Var = this.H.l;
        if (hy6Var == null) {
            return 0L;
        }
        return Math.max(0L, j - (this.n0 - hy6Var.p));
    }

    public final void o0(int i) {
        am8 am8Var = this.Y;
        if (am8Var.e != i) {
            if (i != 2) {
                this.s0 = -9223372036854775807L;
            }
            if (i != 3 && am8Var.p) {
                am8Var = am8Var.i(false);
                this.Y = am8Var;
            }
            this.Y = am8Var.h(i);
        }
    }

    public final void p(int i) {
        am8 am8Var = this.Y;
        A0(i, am8Var.n, am8Var.m, am8Var.l);
    }

    public final void p0(imc imcVar) {
        for (gh9 gh9Var : this.a) {
            th0 th0Var = gh9Var.a;
            byte b = th0Var.b;
            if (b == 2 || b == 4) {
                th0Var.d(7, imcVar);
                th0 th0Var2 = gh9Var.c;
                if (th0Var2 != null) {
                    th0Var2.d(7, imcVar);
                }
            }
        }
    }

    public final void q() {
        r0(this.w0);
    }

    public final void q0(Object obj, kt2 kt2Var) {
        for (gh9 gh9Var : this.a) {
            th0 th0Var = gh9Var.a;
            if (th0Var.b == 2) {
                byte b = gh9Var.d;
                if (b == 5 || b == 3 || b == 1) {
                    th0 th0Var2 = gh9Var.c;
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

    public final void r(gy6 gy6Var) {
        jy6 jy6Var = this.H;
        hy6 hy6Var = jy6Var.l;
        if (hy6Var != null && hy6Var.a == gy6Var) {
            jy6Var.r(this.n0);
            C();
            return;
        }
        hy6 hy6Var2 = jy6Var.m;
        if (hy6Var2 == null || hy6Var2.a != gy6Var) {
            return;
        }
        D();
    }

    public final void r0(float f) {
        this.w0 = f;
        float f2 = f * this.Q.g;
        for (gh9 gh9Var : this.a) {
            th0 th0Var = gh9Var.a;
            if (th0Var.b == 1) {
                th0Var.d(2, Float.valueOf(f2));
                th0 th0Var2 = gh9Var.c;
                if (th0Var2 != null) {
                    th0Var2.d(2, Float.valueOf(f2));
                }
            }
        }
    }

    public final void s(IOException iOException, int i) {
        f84 f84Var = new f84(0, iOException, i);
        hy6 hy6Var = this.H.i;
        if (hy6Var != null) {
            f84Var = f84Var.a(hy6Var.g.a);
        }
        qnd.d("ExoPlayerImplInternal", "Playback error", f84Var);
        v0(false, false);
        this.Y = this.Y.f(f84Var);
    }

    public final boolean s0() {
        am8 am8Var = this.Y;
        return am8Var.l && am8Var.n == 0;
    }

    public final void t(boolean z) {
        hy6 hy6Var = this.H.l;
        d47 d47Var = hy6Var == null ? this.Y.b : hy6Var.g.a;
        boolean equals = this.Y.k.equals(d47Var);
        if (!equals) {
            this.Y = this.Y.c(d47Var);
        }
        am8 am8Var = this.Y;
        am8Var.q = hy6Var == null ? am8Var.s : hy6Var.d();
        am8 am8Var2 = this.Y;
        am8Var2.r = o(am8Var2.q);
        if ((!equals || z) && hy6Var != null && hy6Var.e) {
            y0(hy6Var.g.a, hy6Var.o);
        }
    }

    public final boolean t0(nzb nzbVar, d47 d47Var) {
        if (d47Var.c() || nzbVar.p()) {
            return false;
        }
        int i = nzbVar.g(d47Var.a, this.w).c;
        mzb mzbVar = this.s;
        nzbVar.n(i, mzbVar);
        return mzbVar.a() && mzbVar.h && mzbVar.e != -9223372036854775807L;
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
    public final void u(nzb nzbVar, boolean z) {
        jy6 jy6Var;
        boolean z2;
        d47 d47Var;
        long j;
        nzb nzbVar2;
        mzb mzbVar;
        long j2;
        int i;
        long j3;
        int i2;
        boolean z3;
        boolean z4;
        boolean z5;
        int i3;
        boolean z6;
        am8 am8Var;
        kzb kzbVar;
        boolean z7;
        jy6 jy6Var2;
        long j4;
        nzb nzbVar3;
        long j5;
        long j6;
        int i4;
        nzb nzbVar4;
        b94 b94Var;
        int i5;
        long longValue;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        nzb nzbVar5;
        d47 d47Var2;
        gh9[] gh9VarArr;
        jy6 jy6Var3;
        boolean z12;
        long j7;
        long j8;
        am8 am8Var2 = this.Y;
        c94 c94Var = this.m0;
        jy6 jy6Var4 = this.H;
        int i6 = this.g0;
        boolean z13 = this.h0;
        mzb mzbVar2 = this.s;
        kzb kzbVar2 = this.w;
        boolean z14 = this.R;
        if (nzbVar.p()) {
            d47 d47Var3 = am8.u;
            boolean z15 = (d47Var3.equals(am8Var2.b) && am8Var2.s == 0) ? false : true;
            nzbVar3 = nzbVar;
            b94Var = new b94(d47Var3, 0L, -9223372036854775807L, false, true, false, z15, z15 && z && !am8Var2.a.p() && !am8Var2.a.g(am8Var2.b.a, kzbVar2).f, 4);
        } else {
            d47 d47Var4 = am8Var2.b;
            Object obj = d47Var4.a;
            nzb nzbVar6 = am8Var2.a;
            if (nzbVar6.p() || nzbVar6.g(d47Var4.a, kzbVar2).f) {
                jy6Var = jy6Var4;
                z2 = true;
            } else {
                jy6Var = jy6Var4;
                z2 = false;
            }
            long j9 = (am8Var2.b.c() || z2) ? am8Var2.c : am8Var2.s;
            if (c94Var != null) {
                d47Var = d47Var4;
                j = 1;
                nzbVar2 = nzbVar;
                Pair S = S(nzbVar2, c94Var, true, i6, z13, mzbVar2, kzbVar2);
                if (S == null) {
                    i = nzbVar2.a(z13);
                    longValue = j9;
                    z11 = true;
                    z10 = false;
                    z9 = false;
                } else {
                    long j10 = c94Var.c;
                    Object obj2 = S.first;
                    if (j10 == -9223372036854775807L) {
                        i = nzbVar2.g(obj2, kzbVar2).c;
                        longValue = j9;
                        z8 = false;
                    } else {
                        longValue = ((Long) S.second).longValue();
                        obj = obj2;
                        i = -1;
                        z8 = true;
                    }
                    z9 = am8Var2.e == 4;
                    z10 = z8;
                    z11 = false;
                }
                z4 = z11;
                z5 = z10;
                z3 = z9;
                i2 = -1;
                long j11 = longValue;
                mzbVar = mzbVar2;
                j2 = j11;
            } else {
                d47Var = d47Var4;
                j = 1;
                nzbVar2 = nzbVar;
                if (am8Var2.a.p()) {
                    i = nzbVar2.a(z13);
                    mzbVar = mzbVar2;
                } else if (nzbVar2.b(obj) == -1) {
                    int T = T(mzbVar2, kzbVar2, i6, z13, obj, am8Var2.a, nzbVar2);
                    mzbVar = mzbVar2;
                    nzbVar2 = nzbVar2;
                    kzbVar2 = kzbVar2;
                    if (T == -1) {
                        i3 = nzbVar2.a(z13);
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
                    mzbVar = mzbVar2;
                    if (j9 == -9223372036854775807L) {
                        int i7 = nzbVar2.g(obj, kzbVar2).c;
                        obj = obj;
                        i = i7;
                    } else if (z2) {
                        am8Var2.a.g(d47Var.a, kzbVar2);
                        if (am8Var2.a.m(kzbVar2.c, mzbVar, 0L).m == am8Var2.a.b(d47Var.a)) {
                            Pair i8 = nzbVar2.i(mzbVar, kzbVar2, nzbVar2.g(obj, kzbVar2).c, j9 + kzbVar2.e);
                            obj = i8.first;
                            j3 = ((Long) i8.second).longValue();
                        } else if (nzbVar2.g(obj, kzbVar2).d != -9223372036854775807L) {
                            j3 = wjc.j(j9, 0L, kzbVar2.d - 1);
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
                Pair i9 = nzbVar2.i(mzbVar, kzbVar2, i, -9223372036854775807L);
                obj = i9.first;
                j2 = ((Long) i9.second).longValue();
                am8Var = am8Var2;
                kzbVar = kzbVar2;
                z7 = z14;
                jy6Var2 = jy6Var;
                j4 = -9223372036854775807L;
            } else {
                am8Var = am8Var2;
                kzbVar = kzbVar2;
                z7 = z14;
                jy6Var2 = jy6Var;
                j4 = j2;
            }
            Object obj3 = obj;
            d47 u = jy6Var2.u(am8Var, nzbVar, obj3, j2, z7, z2);
            am8 am8Var3 = am8Var;
            nzbVar3 = nzbVar;
            int i10 = u.e;
            boolean z16 = i10 == i2 || ((i5 = d47Var.e) != i2 && i10 >= i5);
            boolean equals = d47Var.a.equals(obj3);
            boolean z17 = equals && !d47Var.c() && !u.c() && z16;
            if (!z2 && j9 == j4) {
                Object obj4 = d47Var.a;
                int i11 = d47Var.b;
                if (obj4.equals(u.a)) {
                    nzbVar3.g(u.a, kzbVar);
                    if (d47Var.c()) {
                        kzbVar.g(i11);
                    }
                    if (u.c()) {
                        kzbVar.g(u.b);
                    }
                }
            }
            if (z17) {
                u = d47Var;
            }
            if (!u.c()) {
                if (equals && d47Var.c()) {
                    nzbVar3.g(obj3, kzbVar).getClass();
                    ca a = ea.c.a(d47Var.b);
                    a.getClass();
                    long j12 = am8Var3.c;
                    if (j12 == -9223372036854775807L || 0 > j12) {
                        int i12 = a.a;
                        int i13 = d47Var.c;
                        if (i12 > i13 && a.d[i13] == 2) {
                            long j13 = nzbVar3.g(obj3, kzbVar).d;
                            j5 = j13 != -9223372036854775807L ? Math.min(j13 - j, j2) : j2;
                            j6 = j5;
                        }
                    }
                }
                j5 = j2;
                j6 = j4;
            } else if (u.equals(d47Var)) {
                j6 = j4;
                j5 = am8Var3.s;
            } else {
                nzbVar3.g(u.a, kzbVar);
                if (u.c == kzbVar.e(u.b)) {
                    ea eaVar = ea.c;
                }
                j6 = j4;
                j5 = 0;
            }
            boolean z18 = (u.equals(am8Var3.b) && j5 == am8Var3.s) ? false : true;
            int i14 = nzbVar3.b(am8Var3.b.a) == -1 ? 4 : 3;
            Object obj5 = u.a;
            Object obj6 = am8Var3.b.a;
            boolean equals2 = obj5.equals(obj6);
            nzb nzbVar7 = obj6;
            if (equals2) {
                nzbVar7 = obj6;
                if (u.b != -1) {
                    nzbVar3.g(u.a, kzbVar).getClass();
                    ca a2 = ea.c.a(u.b);
                    int i15 = u.c;
                    int[] iArr = a2.d;
                    if (i15 < iArr.length) {
                        int i16 = iArr[i15];
                        nzbVar7 = i15;
                    }
                    i4 = 0;
                    nzbVar4 = i15;
                    b94Var = new b94(u, j5, j6, z3, z4, z5, z18, (z18 || !z || am8Var3.a.p() || am8Var3.a.g(am8Var3.b.a, kzbVar).f) ? false : true, i4);
                }
            }
            i4 = i14;
            nzbVar4 = nzbVar7;
            b94Var = new b94(u, j5, j6, z3, z4, z5, z18, (z18 || !z || am8Var3.a.p() || am8Var3.a.g(am8Var3.b.a, kzbVar).f) ? false : true, i4);
        }
        d47 d47Var5 = b94Var.a;
        long j14 = b94Var.b;
        try {
            if (b94Var.e) {
                if (this.Y.e != 1) {
                    o0(4);
                }
                O(false, false, false, true);
            }
            gh9[] gh9VarArr2 = this.a;
            int length = gh9VarArr2.length;
            int i17 = 0;
            nzb nzbVar8 = nzbVar4;
            while (i17 < length) {
                gh9 gh9Var = gh9VarArr2[i17];
                th0 th0Var = gh9Var.a;
                boolean equals3 = th0Var.G.equals(nzbVar3);
                if (equals3 == 0) {
                    th0Var.G = nzbVar3;
                    th0Var.J();
                    th0Var.z();
                }
                th0 th0Var2 = gh9Var.c;
                if (th0Var2 != null && !th0Var2.G.equals(nzbVar3)) {
                    th0Var2.G = nzbVar3;
                    th0Var2.J();
                    th0Var2.z();
                }
                i17++;
                nzbVar8 = equals3;
            }
            try {
                if (b94Var.g) {
                    nzb nzbVar9 = nzbVar3;
                    if (!nzbVar9.p()) {
                        try {
                            for (hy6 hy6Var = this.H.i; hy6Var != null; hy6Var = hy6Var.m) {
                                if (hy6Var.g.a.equals(d47Var5)) {
                                    hy6Var.g = this.H.l(nzbVar9, hy6Var.g);
                                }
                            }
                            d47Var2 = d47Var5;
                            try {
                                j14 = X(d47Var2, j14, z(), b94Var.d);
                                am8 am8Var4 = this.Y;
                                d47 d47Var6 = d47Var2;
                                C0(nzbVar, d47Var6, am8Var4.a, am8Var4.b, !b94Var.f ? j14 : -9223372036854775807L, false);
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
                                    this.Y = x(d47Var6, j8, j15, j7, z12, b94Var.i);
                                }
                                P();
                                R(nzbVar, this.Y.a);
                                this.Y = this.Y.j(nzbVar);
                                if (!nzbVar.p()) {
                                    this.m0 = null;
                                }
                                t(false);
                                this.h.h(2);
                            } catch (Throwable th) {
                                th = th;
                                j14 = j14;
                                nzbVar5 = nzbVar9;
                                am8 am8Var5 = this.Y;
                                nzb nzbVar10 = am8Var5.a;
                                d47 d47Var7 = am8Var5.b;
                                d47 d47Var8 = d47Var2;
                                C0(nzbVar5, d47Var8, nzbVar10, d47Var7, !b94Var.f ? j14 : -9223372036854775807L, false);
                                if (!b94Var.g) {
                                }
                                long j16 = b94Var.c;
                                boolean z19 = b94Var.h;
                                this.Y = x(d47Var8, j14, j16, !z19 ? j14 : this.Y.d, z19, b94Var.i);
                                P();
                                R(nzbVar5, this.Y.a);
                                this.Y = this.Y.j(nzbVar5);
                                if (!nzbVar5.p()) {
                                }
                                t(false);
                                this.h.h(2);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            d47Var2 = d47Var5;
                        }
                    }
                } else {
                    try {
                        long[] jArr = new long[this.a.length];
                        int i18 = 0;
                        while (true) {
                            gh9VarArr = this.a;
                            if (i18 >= gh9VarArr.length) {
                                break;
                            }
                            jArr[i18] = n(this.H.j[i18], i18);
                            i18++;
                        }
                        long[] jArr2 = new long[gh9VarArr.length];
                        int i19 = 0;
                        while (true) {
                            int length2 = this.a.length;
                            jy6Var3 = this.H;
                            if (i19 >= length2) {
                                break;
                            }
                            jArr2[i19] = n(jy6Var3.k[i19], i19);
                            i19++;
                        }
                        int x = jy6Var3.x(nzbVar3, this.n0, jArr, jArr2);
                        if ((x & 1) != 0) {
                            V(false);
                        } else if ((x & 2) != 0) {
                            f();
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        nzbVar8 = nzbVar3;
                        nzbVar5 = nzbVar8;
                        d47Var2 = d47Var5;
                        am8 am8Var52 = this.Y;
                        nzb nzbVar102 = am8Var52.a;
                        d47 d47Var72 = am8Var52.b;
                        d47 d47Var82 = d47Var2;
                        C0(nzbVar5, d47Var82, nzbVar102, d47Var72, !b94Var.f ? j14 : -9223372036854775807L, false);
                        if (!b94Var.g || b94Var.c != this.Y.c) {
                            long j162 = b94Var.c;
                            boolean z192 = b94Var.h;
                            this.Y = x(d47Var82, j14, j162, !z192 ? j14 : this.Y.d, z192, b94Var.i);
                        }
                        P();
                        R(nzbVar5, this.Y.a);
                        this.Y = this.Y.j(nzbVar5);
                        if (!nzbVar5.p()) {
                            this.m0 = null;
                        }
                        t(false);
                        this.h.h(2);
                        throw th;
                    }
                }
                d47Var2 = d47Var5;
                am8 am8Var42 = this.Y;
                d47 d47Var62 = d47Var2;
                C0(nzbVar, d47Var62, am8Var42.a, am8Var42.b, !b94Var.f ? j14 : -9223372036854775807L, false);
                if (!b94Var.g) {
                }
                long j152 = b94Var.c;
                z12 = b94Var.h;
                if (z12) {
                }
                this.Y = x(d47Var62, j8, j152, j7, z12, b94Var.i);
                P();
                R(nzbVar, this.Y.a);
                this.Y = this.Y.j(nzbVar);
                if (!nzbVar.p()) {
                }
                t(false);
                this.h.h(2);
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Throwable th5) {
            th = th5;
            nzbVar5 = nzbVar3;
        }
    }

    public final void u0() {
        hy6 hy6Var = this.H.i;
        if (hy6Var == null) {
            return;
        }
        p9c p9cVar = hy6Var.o;
        int i = 0;
        while (true) {
            gh9[] gh9VarArr = this.a;
            if (i >= gh9VarArr.length) {
                return;
            }
            if (p9cVar.q(i)) {
                gh9VarArr[i].p();
            }
            i++;
        }
    }

    public final void v(gy6 gy6Var) {
        hy6 hy6Var;
        d94 d94Var;
        jy6 jy6Var = this.H;
        hy6 hy6Var2 = jy6Var.l;
        ee3 ee3Var = this.y;
        if (hy6Var2 == null || hy6Var2.a != gy6Var) {
            int i = 0;
            while (true) {
                if (i >= jy6Var.q.size()) {
                    hy6Var = null;
                    break;
                }
                hy6Var = (hy6) jy6Var.q.get(i);
                if (hy6Var.a == gy6Var) {
                    break;
                } else {
                    i++;
                }
            }
            if (hy6Var != null) {
                q4f.p(!hy6Var.e);
                float f = ee3Var.i().a;
                am8 am8Var = this.Y;
                hy6Var.f(f, am8Var.a, am8Var.l);
                hy6 hy6Var3 = jy6Var.m;
                if (hy6Var3 == null || hy6Var3.a != gy6Var) {
                    return;
                }
                D();
                return;
            }
            return;
        }
        hy6Var2.getClass();
        if (!hy6Var2.e) {
            float f2 = ee3Var.i().a;
            am8 am8Var2 = this.Y;
            hy6Var2.f(f2, am8Var2.a, am8Var2.l);
        }
        y0(hy6Var2.g.a, hy6Var2.o);
        if (hy6Var2 == jy6Var.i) {
            Q(hy6Var2.g.b, true);
            q4f.p(!z());
            k(jy6Var.d().e(), new boolean[this.a.length]);
            a0(hy6Var2);
            am8 am8Var3 = this.Y;
            d47 d47Var = am8Var3.b;
            long j = hy6Var2.g.b;
            d94Var = this;
            d94Var.Y = x(d47Var, j, am8Var3.c, j, false, 5);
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
        vm8 vm8Var = this.L;
        ce3 ce3Var = (ce3) concurrentHashMap.get(vm8Var);
        if (ce3Var != null) {
            int i = ce3Var.a - 1;
            ce3Var.a = i;
            if (i == 0) {
                concurrentHashMap.remove(vm8Var);
                de3Var.d();
            }
        }
        this.Q.c(1, this.Y.l);
        o0(1);
    }

    public final void w(bm8 bm8Var, float f, boolean z, boolean z2) {
        int i;
        if (z) {
            if (z2) {
                this.Z.a(1);
            }
            this.Y = this.Y.g(bm8Var);
        }
        float f2 = bm8Var.a;
        hy6 hy6Var = this.H.i;
        while (true) {
            i = 0;
            if (hy6Var == null) {
                break;
            }
            f94[] f94VarArr = (f94[]) hy6Var.o.d;
            int length = f94VarArr.length;
            while (i < length) {
                f94 f94Var = f94VarArr[i];
                if (f94Var != null) {
                    f94Var.q(f2);
                }
                i++;
            }
            hy6Var = hy6Var.m;
        }
        gh9[] gh9VarArr = this.a;
        int length2 = gh9VarArr.length;
        while (i < length2) {
            gh9 gh9Var = gh9VarArr[i];
            float f3 = bm8Var.a;
            gh9Var.a.E(f, f3);
            th0 th0Var = gh9Var.c;
            if (th0Var != null) {
                th0Var.E(f, f3);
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
        for (gh9 gh9Var : this.a) {
            th0 th0Var = gh9Var.c;
            th0 th0Var2 = gh9Var.a;
            if (gh9.k(th0Var2)) {
                gh9.b(th0Var2);
            }
            if (th0Var != null && th0Var.n != 0) {
                gh9.b(th0Var);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final am8 x(d47 d47Var, long j, long j2, long j3, boolean z, int i) {
        yf9 yf9Var;
        hy6 hy6Var;
        boolean z2;
        this.q0 = (!this.q0 && j == this.Y.s && d47Var.equals(this.Y.b)) ? false : true;
        P();
        am8 am8Var = this.Y;
        g9c g9cVar = am8Var.h;
        p9c p9cVar = am8Var.i;
        List list = am8Var.j;
        if (this.I.l) {
            hy6 hy6Var2 = this.H.i;
            if (hy6Var2 == null) {
                g9cVar = g9c.d;
                p9cVar = this.e;
            } else {
                g9cVar = hy6Var2.n;
                p9cVar = hy6Var2.o;
            }
            f94[] f94VarArr = (f94[]) p9cVar.d;
            os5 os5Var = new os5(4);
            boolean z3 = false;
            for (f94 f94Var : f94VarArr) {
                if (f94Var != null) {
                    lk7 lk7Var = f94Var.i(0).m;
                    if (lk7Var == null) {
                        os5Var.c(new lk7(new jk7[0]));
                    } else {
                        os5Var.c(lk7Var);
                        z3 = true;
                    }
                }
            }
            if (z3) {
                yf9Var = os5Var.f();
            } else {
                ps5 ps5Var = rs5.b;
                yf9Var = yf9.e;
            }
            list = yf9Var;
            if (hy6Var2 != null) {
                iy6 iy6Var = hy6Var2.g;
                if (iy6Var.d != j2) {
                    hy6Var2.g = iy6Var.a(j2);
                }
            }
            gh9[] gh9VarArr = this.a;
            if (!z() && (hy6Var = this.H.i) != null) {
                p9c p9cVar2 = hy6Var.o;
                int i2 = 0;
                boolean z4 = false;
                while (true) {
                    if (i2 >= gh9VarArr.length) {
                        z2 = true;
                        break;
                    }
                    if (p9cVar2.q(i2)) {
                        if (gh9VarArr[i2].a.b != 1) {
                            z2 = false;
                            break;
                        }
                        if (((fh9[]) p9cVar2.c)[i2].a != 0) {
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
        } else if (!d47Var.equals(am8Var.b)) {
            g9cVar = g9c.d;
            p9cVar = this.e;
            ps5 ps5Var2 = rs5.b;
            list = yf9.e;
        }
        p9c p9cVar3 = p9cVar;
        List list2 = list;
        g9c g9cVar2 = g9cVar;
        if (z) {
            a94 a94Var = this.Z;
            if (!a94Var.d || a94Var.e == 5) {
                a94Var.a = true;
                a94Var.d = true;
                a94Var.e = i;
            } else {
                q4f.f(i == 5);
            }
        }
        am8 am8Var2 = this.Y;
        return am8Var2.d(d47Var, j, j2, j3, o(am8Var2.q), g9cVar2, p9cVar3, list2);
    }

    public final void x0() {
        hy6 hy6Var = this.H.l;
        boolean z = this.f0 || (hy6Var != null && hy6Var.a.f());
        am8 am8Var = this.Y;
        if (z != am8Var.g) {
            this.Y = am8Var.b(z);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c0 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y0(d47 d47Var, p9c p9cVar) {
        boolean z;
        int length;
        int i;
        hy6 hy6Var = this.H.l;
        hy6Var.getClass();
        o(hy6Var.d());
        if (t0(this.Y.a, hy6Var.g.a)) {
            long j = this.J.h;
        }
        nzb nzbVar = this.Y.a;
        float f = this.y.i().a;
        boolean z2 = this.Y.l;
        f94[] f94VarArr = (f94[]) p9cVar.d;
        de3 de3Var = this.f;
        de3Var.getClass();
        vs5 vs5Var = de3Var.n;
        vm8 vm8Var = this.L;
        Integer num = (Integer) vs5Var.get(vm8Var.a);
        int intValue = (num == null || num.intValue() == -1) ? -1 : num.intValue();
        ce3 ce3Var = (ce3) de3Var.o.get(vm8Var);
        ce3Var.getClass();
        if (intValue == -1) {
            ix6 ix6Var = nzbVar.m(nzbVar.g(d47Var.a, de3Var.b).c, de3Var.a, 0L).b.b;
            if (ix6Var != null) {
                String scheme = ix6Var.a.getScheme();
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
                                        ab8.i();
                                        break;
                                }
                                return;
                            }
                            i++;
                        } else {
                            intValue = wjc.i(i2, 13107200, 210239488);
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
            jy6 jy6Var = this.H;
            if (jy6Var.i != jy6Var.j[i]) {
                return true;
            }
        }
        return false;
    }

    public final void z0(List list, int i, int i2) {
        this.Z.a(1);
        q47 q47Var = this.I;
        q47Var.getClass();
        ArrayList arrayList = q47Var.c;
        q4f.f(i >= 0 && i <= i2 && i2 <= arrayList.size());
        q4f.f(list.size() == i2 - i);
        for (int i3 = i; i3 < i2; i3++) {
            ((p47) arrayList.get(i3)).a.t((nx6) list.get(i3 - i));
        }
        u(q47Var.b(), false);
    }
}
