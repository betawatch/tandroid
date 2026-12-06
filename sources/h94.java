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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class h94 implements Handler.Callback, ky6, pmc {
    public static final long x0 = dkc.i0(10000);
    public final ArrayList E;
    public final mob F;
    public final o84 G;
    public final oy6 H;
    public final w47 I;
    public final he3 J;
    public final short K;
    public final cn8 L;
    public final boolean M;
    public final ic3 N;
    public final oob O;
    public final boolean P;
    public final g10 Q;
    public boolean R;
    public d6a S;
    public h2a T;
    public boolean U;
    public boolean V;
    public g94 W;
    public int X;
    public hm8 Y;
    public e94 Z;
    public final rh9[] a;
    public boolean a0;
    public final yh0[] b;
    public boolean b0;
    public final boolean[] c;
    public boolean c0;
    public final rf3 d;
    public boolean d0;
    public final v9c e;
    public long e0;
    public final je3 f;
    public boolean f0;
    public int g0;
    public final oob h;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public int l0;
    public g94 m0;
    public final ktf n;
    public long n0;
    public long o0;
    public int p0;
    public boolean q0;
    public final Looper r;
    public j84 r0;
    public final tzb s;
    public long s0;
    public l84 t0;
    public long u0;
    public boolean v0;
    public final rzb w;
    public float w0;
    public final long x;
    public final ke3 y;

    /* JADX WARN: Type inference failed for: r9v5, types: [int, short] */
    public h94(Context context, yh0[] yh0VarArr, yh0[] yh0VarArr2, rf3 rf3Var, v9c v9cVar, je3 je3Var, pc3 pc3Var, int i, boolean z, ic3 ic3Var, d6a d6aVar, he3 he3Var, long j, boolean z2, Looper looper, mob mobVar, o84 o84Var, cn8 cn8Var, final pmc pmcVar, boolean z3) {
        l84 l84Var = l84.a;
        this.u0 = -9223372036854775807L;
        this.G = o84Var;
        this.d = rf3Var;
        this.e = v9cVar;
        this.f = je3Var;
        this.g0 = i;
        this.h0 = z;
        this.S = d6aVar;
        this.J = he3Var;
        this.K = (int) j;
        this.b0 = false;
        this.M = z2;
        this.F = mobVar;
        this.L = cn8Var;
        this.t0 = l84Var;
        this.N = ic3Var;
        this.w0 = 1.0f;
        this.T = h2a.b;
        this.R = z3;
        this.s0 = -9223372036854775807L;
        this.e0 = -9223372036854775807L;
        this.x = je3Var.m;
        qzb qzbVar = uzb.a;
        hm8 k = hm8.k(v9cVar);
        this.Y = k;
        this.Z = new e94(k);
        this.b = new yh0[yh0VarArr.length];
        this.c = new boolean[yh0VarArr.length];
        rf3Var.getClass();
        this.a = new rh9[yh0VarArr.length];
        boolean z4 = false;
        for (int i2 = 0; i2 < yh0VarArr.length; i2++) {
            yh0 yh0Var = yh0VarArr[i2];
            yh0Var.e = i2;
            yh0Var.f = cn8Var;
            yh0Var.h = mobVar;
            this.b[i2] = yh0Var;
            yh0 yh0Var2 = this.b[i2];
            synchronized (yh0Var2.a) {
                yh0Var2.J = rf3Var;
            }
            yh0 yh0Var3 = yh0VarArr2[i2];
            if (yh0Var3 != null) {
                yh0Var3.e = i2;
                yh0Var3.f = cn8Var;
                yh0Var3.h = mobVar;
                z4 = true;
            }
            this.a[i2] = new rh9(yh0VarArr[i2], yh0Var3, i2);
        }
        this.P = z4;
        this.y = new ke3(this, mobVar);
        this.E = new ArrayList();
        this.s = new tzb();
        this.w = new rzb();
        u4f.p(rf3Var.a == null);
        rf3Var.a = this;
        rf3Var.b = pc3Var;
        rf3Var.g = rf3Var.f;
        this.q0 = true;
        oob a = mobVar.a(looper, null);
        this.O = a;
        this.H = new oy6(ic3Var, a, new ow3(this, (byte) 15), yh0VarArr.length);
        this.I = new w47(this, ic3Var, a, cn8Var, pc3Var);
        ktf ktfVar = new ktf((byte) 2);
        this.n = ktfVar;
        Looper p = ktfVar.p();
        this.r = p;
        oob a2 = mobVar.a(p, this);
        this.h = a2;
        this.Q = new g10(context, p, this);
        a2.c(35, new pmc() { // from class: z84
            @Override // pmc
            public final void b(long j2, long j3, or4 or4Var, MediaFormat mediaFormat) {
                pmcVar.b(j2, j3, or4Var, mediaFormat);
                h94.this.b(j2, j3, or4Var, mediaFormat);
            }
        }).b();
        a2.c(39, new a94(this)).b();
    }

    public static Pair S(uzb uzbVar, g94 g94Var, boolean z, int i, boolean z2, tzb tzbVar, rzb rzbVar) {
        int T;
        uzb uzbVar2 = g94Var.a;
        if (uzbVar.p()) {
            return null;
        }
        uzb uzbVar3 = uzbVar2.p() ? uzbVar : uzbVar2;
        try {
            Pair i2 = uzbVar3.i(tzbVar, rzbVar, g94Var.b, g94Var.c);
            if (!uzbVar.equals(uzbVar3)) {
                if (uzbVar.b(i2.first) == -1) {
                    if (!z || (T = T(tzbVar, rzbVar, i, z2, i2.first, uzbVar3, uzbVar)) == -1) {
                        return null;
                    }
                    return uzbVar.i(tzbVar, rzbVar, T, -9223372036854775807L);
                }
                if (uzbVar3.g(i2.first, rzbVar).f && uzbVar3.m(rzbVar.c, tzbVar, 0L).m == uzbVar3.b(i2.first)) {
                    return uzbVar.i(tzbVar, rzbVar, uzbVar.g(i2.first, rzbVar).c, g94Var.c);
                }
            }
            return i2;
        } catch (IndexOutOfBoundsException unused) {
            return null;
        }
    }

    public static int T(tzb tzbVar, rzb rzbVar, int i, boolean z, Object obj, uzb uzbVar, uzb uzbVar2) {
        tzb tzbVar2 = tzbVar;
        uzb uzbVar3 = uzbVar;
        Object obj2 = uzbVar3.m(uzbVar3.g(obj, rzbVar).c, tzbVar, 0L).a;
        for (int i2 = 0; i2 < uzbVar2.o(); i2++) {
            if (uzbVar2.m(i2, tzbVar, 0L).a.equals(obj2)) {
                return i2;
            }
        }
        int b = uzbVar3.b(obj);
        int h = uzbVar3.h();
        int i3 = -1;
        int i4 = 0;
        while (i4 < h && i3 == -1) {
            uzb uzbVar4 = uzbVar3;
            int d = uzbVar4.d(b, rzbVar, tzbVar2, i, z);
            if (d == -1) {
                break;
            }
            i3 = uzbVar2.b(uzbVar4.l(d));
            i4++;
            uzbVar3 = uzbVar4;
            b = d;
            tzbVar2 = tzbVar;
        }
        if (i3 == -1) {
            return -1;
        }
        return uzbVar2.f(i3, rzbVar, false).c;
    }

    public static boolean y(my6 my6Var) {
        if (my6Var != null) {
            try {
                zp6 zp6Var = my6Var.a;
                if (my6Var.e) {
                    for (c0a c0aVar : my6Var.c) {
                        if (c0aVar != null) {
                            c0aVar.f();
                        }
                    }
                } else {
                    zp6Var.j();
                }
                if ((!my6Var.e ? 0L : zp6Var.g()) != Long.MIN_VALUE) {
                    return true;
                }
            } catch (IOException unused) {
            }
        }
        return false;
    }

    public final boolean A(int i, j47 j47Var) {
        oy6 oy6Var = this.H;
        my6 my6Var = oy6Var.k[i];
        if (my6Var == null || !my6Var.g.a.equals(j47Var)) {
            return false;
        }
        return this.a[i].h(oy6Var.k[i]);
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
        hm8 hm8Var = this.Y;
        if (hm8Var.l == z2 && hm8Var.n == i2 && hm8Var.m == i3) {
            return;
        }
        this.Y = hm8Var.e(i3, i2, z2);
        D0(false, false);
        oy6 oy6Var = this.H;
        for (my6 my6Var = oy6Var.i; my6Var != null; my6Var = my6Var.m) {
            for (j94 j94Var : (j94[]) my6Var.o.d) {
                if (j94Var != null) {
                    j94Var.h(z2);
                }
            }
        }
        if (!s0()) {
            w0();
            B0();
            hm8 hm8Var2 = this.Y;
            if (hm8Var2.p) {
                this.Y = hm8Var2.i(false);
            }
            oy6Var.r(this.n0);
            return;
        }
        int i4 = this.Y.e;
        oob oobVar = this.h;
        if (i4 != 3) {
            if (i4 == 2) {
                oobVar.h(2);
            }
        } else {
            ke3 ke3Var = this.y;
            ke3Var.b = true;
            ((ug2) ke3Var.c).b();
            u0();
            oobVar.h(2);
        }
    }

    public final boolean B() {
        my6 my6Var = this.H.i;
        long j = my6Var.g.e;
        if (my6Var.e) {
            return j == -9223372036854775807L || this.Y.s < j || !s0();
        }
        return false;
    }

    public final void B0() {
        long j;
        float f;
        long j2;
        my6 my6Var = this.H.i;
        if (my6Var != null) {
            long n = my6Var.e ? my6Var.a.n() : -9223372036854775807L;
            if (n != -9223372036854775807L) {
                if (!my6Var.g()) {
                    this.H.s(my6Var);
                    f();
                    t(false);
                    C();
                }
                Q(n, true);
                if (n != this.Y.s) {
                    hm8 hm8Var = this.Y;
                    this.Y = x(hm8Var.b, n, hm8Var.c, n, true, 5);
                }
            } else {
                ke3 ke3Var = this.y;
                boolean z = z();
                ug2 ug2Var = (ug2) ke3Var.c;
                yh0 yh0Var = (yh0) ke3Var.e;
                if (yh0Var == null || yh0Var.n() || ((z && ((yh0) ke3Var.e).n != 2) || (!((yh0) ke3Var.e).o() && (z || ((yh0) ke3Var.e).m())))) {
                    ke3Var.a = true;
                    if (ke3Var.b) {
                        ug2Var.b();
                    }
                } else {
                    yq6 yq6Var = (yq6) ke3Var.f;
                    yq6Var.getClass();
                    long k = yq6Var.k();
                    if (ke3Var.a) {
                        if (k >= ug2Var.k()) {
                            ke3Var.a = false;
                            if (ke3Var.b) {
                                ug2Var.b();
                            }
                        } else if (ug2Var.c) {
                            ug2Var.a(ug2Var.k());
                            ug2Var.c = false;
                        }
                    }
                    ug2Var.a(k);
                    im8 j3 = yq6Var.j();
                    if (!j3.equals((im8) ug2Var.e)) {
                        ug2Var.c(j3);
                        ((h94) ke3Var.d).h.c(16, j3).b();
                    }
                }
                long k2 = ke3Var.k();
                this.n0 = k2;
                long j4 = k2 - my6Var.p;
                long j5 = this.Y.s;
                if (!this.E.isEmpty() && !this.Y.b.c()) {
                    if (this.q0) {
                        this.q0 = false;
                    }
                    hm8 hm8Var2 = this.Y;
                    hm8Var2.a.b(hm8Var2.b.a);
                    int min = Math.min(this.p0, this.E.size());
                    if (min > 0 && this.E.get(min - 1) != null) {
                        lec.d();
                        return;
                    } else {
                        if (min < this.E.size() && this.E.get(min) != null) {
                            lec.d();
                            return;
                        }
                        this.p0 = min;
                    }
                }
                if (this.y.l()) {
                    boolean z2 = !this.Z.d;
                    hm8 hm8Var3 = this.Y;
                    this.Y = x(hm8Var3.b, j4, hm8Var3.c, j4, z2, 6);
                } else {
                    hm8 hm8Var4 = this.Y;
                    hm8Var4.s = j4;
                    hm8Var4.t = SystemClock.elapsedRealtime();
                }
            }
            this.Y.q = this.H.l.d();
            hm8 hm8Var5 = this.Y;
            hm8Var5.r = n(hm8Var5.q);
            hm8 hm8Var6 = this.Y;
            if (hm8Var6.l && hm8Var6.e == 3 && t0(hm8Var6.a, hm8Var6.b)) {
                hm8 hm8Var7 = this.Y;
                float f2 = 1.0f;
                if (hm8Var7.o.a == 1.0f) {
                    he3 he3Var = this.J;
                    long k3 = k(hm8Var7.a, hm8Var7.b.a, hm8Var7.s);
                    long j6 = this.Y.r;
                    if (he3Var.c != -9223372036854775807L) {
                        long j7 = k3 - j6;
                        long j8 = he3Var.m;
                        if (j8 == -9223372036854775807L) {
                            he3Var.m = j7;
                            he3Var.n = 0L;
                        } else {
                            he3Var.m = Math.max(j7, (long) ((j7 * 9.999871E-4f) + (j8 * 0.999f)));
                            he3Var.n = (long) ((9.999871E-4f * Math.abs(j7 - r9)) + (he3Var.n * 0.999f));
                        }
                        if (he3Var.l != -9223372036854775807L) {
                            j = 1000;
                            if (SystemClock.elapsedRealtime() - he3Var.l < 1000) {
                                f2 = he3Var.k;
                            }
                        } else {
                            j = 1000;
                        }
                        he3Var.l = SystemClock.elapsedRealtime();
                        long j9 = (he3Var.n * 3) + he3Var.m;
                        if (he3Var.h > j9) {
                            float T = dkc.T(j);
                            f = 1.0E-7f;
                            long[] jArr = {j9, he3Var.e, he3Var.h - (((long) ((he3Var.k - 1.0f) * T)) + ((long) ((he3Var.i - 1.0f) * T)))};
                            j2 = jArr[0];
                            for (int i = 1; i < 3; i++) {
                                long j10 = jArr[i];
                                if (j10 > j2) {
                                    j2 = j10;
                                }
                            }
                            he3Var.h = j2;
                        } else {
                            f = 1.0E-7f;
                            j2 = dkc.j(k3 - ((long) (Math.max(0.0f, he3Var.k - 1.0f) / 1.0E-7f)), he3Var.h, j9);
                            he3Var.h = j2;
                            long j11 = he3Var.g;
                            if (j11 != -9223372036854775807L && j2 > j11) {
                                he3Var.h = j11;
                                j2 = j11;
                            }
                        }
                        long j12 = k3 - j2;
                        if (Math.abs(j12) < he3Var.a) {
                            he3Var.k = 1.0f;
                        } else {
                            f2 = dkc.h((f * j12) + 1.0f, he3Var.j, he3Var.i);
                            he3Var.k = f2;
                        }
                    }
                    if (this.y.j().a != f2) {
                        im8 im8Var = new im8(f2, this.Y.o.b);
                        this.h.g(16);
                        this.y.c(im8Var);
                        w(this.Y.o, this.y.j().a, false, false);
                    }
                }
            }
        }
    }

    public final void C() {
        boolean c;
        if (y(this.H.l)) {
            my6 my6Var = this.H.l;
            long n = n(!my6Var.e ? 0L : my6Var.a.g());
            my6 my6Var2 = this.H.i;
            long j = t0(this.Y.a, my6Var.g.a) ? this.J.h : -9223372036854775807L;
            cn8 cn8Var = this.L;
            uzb uzbVar = this.Y.a;
            j47 j47Var = my6Var.g.a;
            float f = this.y.j().a;
            boolean z = this.Y.l;
            ve6 ve6Var = new ve6(cn8Var, uzbVar, j47Var, n, f, this.d0, j);
            c = this.f.c(ve6Var);
            my6 my6Var3 = this.H.i;
            if (!c && my6Var3.e && n < 500000 && this.x > 0) {
                my6Var3.a.l(this.Y.s);
                c = this.f.c(ve6Var);
            }
        } else {
            c = false;
        }
        this.f0 = c;
        if (c) {
            my6 my6Var4 = this.H.l;
            my6Var4.getClass();
            mf6 mf6Var = new mf6();
            mf6Var.a = this.n0 - my6Var4.p;
            float f2 = this.y.j().a;
            u4f.f(f2 > 0.0f || f2 == -3.4028235E38f);
            mf6Var.b = f2;
            long j2 = this.e0;
            u4f.f(j2 >= 0 || j2 == -9223372036854775807L);
            mf6Var.c = j2;
            nf6 nf6Var = new nf6(mf6Var);
            u4f.p(my6Var4.m == null);
            my6Var4.a.r(nf6Var);
        }
        x0();
    }

    public final void C0(uzb uzbVar, j47 j47Var, uzb uzbVar2, j47 j47Var2, long j, boolean z) {
        boolean t0 = t0(uzbVar, j47Var);
        Object obj = j47Var.a;
        if (!t0) {
            im8 im8Var = j47Var.c() ? im8.d : this.Y.o;
            ke3 ke3Var = this.y;
            if (ke3Var.j().equals(im8Var)) {
                return;
            }
            this.h.g(16);
            ke3Var.c(im8Var);
            w(this.Y.o, im8Var.a, false, false);
            return;
        }
        rzb rzbVar = this.w;
        int i = uzbVar.g(obj, rzbVar).c;
        tzb tzbVar = this.s;
        uzbVar.n(i, tzbVar);
        nx6 nx6Var = tzbVar.i;
        String str = dkc.a;
        he3 he3Var = this.J;
        he3Var.getClass();
        he3Var.c = dkc.T(nx6Var.a);
        he3Var.f = dkc.T(nx6Var.b);
        he3Var.g = dkc.T(nx6Var.c);
        float f = nx6Var.d;
        if (f == -3.4028235E38f) {
            f = 0.97f;
        }
        he3Var.j = f;
        float f2 = nx6Var.e;
        if (f2 == -3.4028235E38f) {
            f2 = 1.03f;
        }
        he3Var.i = f2;
        if (f == 1.0f && f2 == 1.0f) {
            he3Var.c = -9223372036854775807L;
        }
        he3Var.a();
        if (j != -9223372036854775807L) {
            he3Var.d = k(uzbVar, obj, j);
            he3Var.a();
            return;
        }
        if (!Objects.equals(!uzbVar2.p() ? uzbVar2.m(uzbVar2.g(j47Var2.a, rzbVar).c, tzbVar, 0L).a : null, tzbVar.a) || z) {
            he3Var.d = -9223372036854775807L;
            he3Var.a();
        }
    }

    public final void D() {
        oy6 oy6Var = this.H;
        oy6Var.p();
        my6 my6Var = oy6Var.m;
        if (my6Var != null) {
            zp6 zp6Var = my6Var.a;
            if ((!my6Var.d || my6Var.e) && !zp6Var.e()) {
                uzb uzbVar = this.Y.a;
                if (my6Var.e) {
                    zp6Var.s();
                }
                Iterator it = this.f.o.values().iterator();
                while (it.hasNext()) {
                    if (((ie3) it.next()).b) {
                        return;
                    }
                }
                if (!my6Var.d) {
                    long j = my6Var.g.b;
                    my6Var.d = true;
                    zp6Var.o(this, j);
                    return;
                }
                mf6 mf6Var = new mf6();
                mf6Var.a = this.n0 - my6Var.p;
                float f = this.y.j().a;
                u4f.f(f > 0.0f || f == -3.4028235E38f);
                mf6Var.b = f;
                long j2 = this.e0;
                u4f.f(j2 >= 0 || j2 == -9223372036854775807L);
                mf6Var.c = j2;
                nf6 nf6Var = new nf6(mf6Var);
                u4f.p(my6Var.m == null);
                zp6Var.r(nf6Var);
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
        e94 e94Var = this.Z;
        hm8 hm8Var = this.Y;
        boolean z = e94Var.a | (e94Var.b != hm8Var);
        e94Var.a = z;
        e94Var.b = hm8Var;
        if (z) {
            if (!hm8Var.a.p()) {
                hm8 hm8Var2 = this.Y;
                boolean z2 = hm8Var2.a.b(hm8Var2.b.a) != -1;
                Locale locale = Locale.US;
                hm8 hm8Var3 = this.Y;
                u4f.o(String.format(locale, "periodUid %s not found in timeline %s with size %d triggered by msg %d", hm8Var3.b.a, hm8Var3.a.getClass().getName(), Integer.valueOf(this.Y.a.o()), Integer.valueOf(i)), z2);
            }
            e94 e94Var2 = this.Z;
            x84 x84Var = this.G.b;
            x84Var.j.e(new h24(x84Var, e94Var2, (byte) 8));
            this.Z = new e94(this.Y);
        }
    }

    public final void F(int i) {
        rh9 rh9Var = this.a[i];
        try {
            my6 my6Var = this.H.i;
            my6Var.getClass();
            yh0 d = rh9Var.d(my6Var);
            d.getClass();
            c0a c0aVar = d.r;
            c0aVar.getClass();
            c0aVar.f();
        } catch (IOException | RuntimeException e) {
            byte b = rh9Var.a.b;
            if (b != 3 && b != 5) {
                throw e;
            }
            v9c v9cVar = this.H.i.o;
            vnd.d("ExoPlayerImplInternal", "Disabling track due to error: ".concat(or4.c(((j94[]) v9cVar.d)[i].n())), e);
            v9c v9cVar2 = new v9c((qh9[]) ((qh9[]) v9cVar.c).clone(), (j94[]) ((j94[]) v9cVar.d).clone(), (x9c) v9cVar.e, (yx4) v9cVar.f);
            ((qh9[]) v9cVar2.c)[i] = null;
            ((j94[]) v9cVar2.d)[i] = null;
            g(i);
            my6 my6Var2 = this.H.i;
            my6Var2.a(v9cVar2, this.Y.s, false, new boolean[my6Var2.j.length]);
        }
    }

    public final void G(int i, boolean z) {
        boolean[] zArr = this.c;
        if (zArr[i] != z) {
            zArr[i] = z;
            this.O.e(new y84((Object) this, i, z, (byte) 0));
        }
    }

    public final void H() {
        u(this.I.b(), true);
    }

    public final void I(d94 d94Var) {
        uzb b;
        this.Z.a(1);
        int i = d94Var.a;
        int i2 = d94Var.b;
        int i3 = d94Var.c;
        zra zraVar = d94Var.d;
        w47 w47Var = this.I;
        ArrayList arrayList = w47Var.c;
        u4f.f(i >= 0 && i <= i2 && i2 <= arrayList.size() && i3 >= 0);
        w47Var.k = zraVar;
        if (i == i2 || i == i3) {
            b = w47Var.b();
        } else {
            int min = Math.min(i, i3);
            int max = Math.max(((i2 - i) + i3) - 1, i2 - 1);
            int i4 = ((v47) arrayList.get(min)).d;
            dkc.S(i, i2, i3, arrayList);
            while (min <= max) {
                v47 v47Var = (v47) arrayList.get(min);
                v47Var.d = i4;
                i4 += v47Var.a.o.e.o();
                min++;
            }
            b = w47Var.b();
        }
        u(b, false);
    }

    public final void J() {
        this.Z.a(1);
        O(false, false, false, true);
        je3 je3Var = this.f;
        ConcurrentHashMap concurrentHashMap = je3Var.o;
        long id = Thread.currentThread().getId();
        long j = je3Var.p;
        u4f.o("Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper).", j == -1 || j == id);
        je3Var.p = id;
        cn8 cn8Var = this.L;
        ie3 ie3Var = (ie3) concurrentHashMap.get(cn8Var);
        if (ie3Var == null) {
            ie3 ie3Var2 = new ie3();
            ie3Var2.a = 1;
            concurrentHashMap.put(cn8Var, ie3Var2);
        } else {
            ie3Var.a++;
        }
        ie3 ie3Var3 = (ie3) concurrentHashMap.get(cn8Var);
        ie3Var3.getClass();
        Integer num = (Integer) je3Var.n.get(cn8Var.a);
        int intValue = (num == null || num.intValue() == -1) ? -1 : num.intValue();
        if (intValue == -1) {
            intValue = 13107200;
        }
        ie3Var3.c = intValue;
        ie3Var3.b = false;
        o0(this.Y.a.p() ? 4 : 2);
        hm8 hm8Var = this.Y;
        boolean z = hm8Var.l;
        A0(this.Q.c(hm8Var.e, z), hm8Var.n, hm8Var.m, z);
        w47 w47Var = this.I;
        ArrayList arrayList = w47Var.c;
        u4f.p(!w47Var.l);
        for (int i = 0; i < arrayList.size(); i++) {
            v47 v47Var = (v47) arrayList.get(i);
            w47Var.e(v47Var);
            w47Var.h.add(v47Var);
        }
        w47Var.l = true;
        this.h.h(2);
    }

    public final void K(ot2 ot2Var) {
        awa awaVar;
        try {
            O(true, false, true, false);
            L();
            je3 je3Var = this.f;
            cn8 cn8Var = this.L;
            ConcurrentHashMap concurrentHashMap = je3Var.o;
            ie3 ie3Var = (ie3) concurrentHashMap.get(cn8Var);
            if (ie3Var != null) {
                int i = ie3Var.a - 1;
                ie3Var.a = i;
                if (i == 0) {
                    concurrentHashMap.remove(cn8Var);
                    je3Var.d();
                }
            }
            if (je3Var.o.isEmpty()) {
                je3Var.p = -1L;
            }
            g10 g10Var = this.Q;
            g10Var.c = null;
            g10Var.a();
            g10Var.b(0);
            rf3 rf3Var = this.d;
            if (rf3Var.h != null) {
                u4f.o("DefaultTrackSelector is accessed on the wrong thread.", Thread.currentThread().equals(rf3Var.h));
            }
            if (Build.VERSION.SDK_INT >= 32 && (awaVar = rf3Var.i) != null) {
                awaVar.e();
                rf3Var.i = null;
            }
            rf3Var.a = null;
            rf3Var.b = null;
            o0(1);
        } finally {
            this.h.f();
            this.n.r();
            ot2Var.e();
        }
    }

    public final void L() {
        for (int i = 0; i < this.a.length; i++) {
            yh0 yh0Var = this.b[i];
            synchronized (yh0Var.a) {
                yh0Var.J = null;
            }
            rh9 rh9Var = this.a[i];
            yh0 yh0Var2 = rh9Var.a;
            u4f.p(yh0Var2.n == 0);
            yh0Var2.t();
            rh9Var.e = false;
            yh0 yh0Var3 = rh9Var.c;
            if (yh0Var3 != null) {
                u4f.p(yh0Var3.n == 0);
                yh0Var3.t();
                rh9Var.f = false;
            }
        }
    }

    public final void M(int i, int i2, zra zraVar) {
        this.Z.a(1);
        w47 w47Var = this.I;
        w47Var.getClass();
        u4f.f(i >= 0 && i <= i2 && i2 <= w47Var.c.size());
        w47Var.k = zraVar;
        w47Var.f(i, i2);
        u(w47Var.b(), false);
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
        oy6 oy6Var = this.H;
        my6 my6Var = oy6Var.i;
        my6 f2 = oy6Var.f();
        v9c v9cVar = null;
        my6 my6Var2 = my6Var;
        boolean z2 = true;
        while (my6Var2 != null && my6Var2.e) {
            hm8 hm8Var = this.Y;
            v9c j = my6Var2.j(f, hm8Var.a, hm8Var.l);
            v9c v9cVar2 = my6Var2 == this.H.i ? j : v9cVar;
            v9c v9cVar3 = my6Var2.o;
            j94[] j94VarArr = (j94[]) j.d;
            boolean z3 = false;
            if (((j94[]) v9cVar3.d).length == j94VarArr.length) {
                int i3 = 0;
                while (i3 < j94VarArr.length) {
                    if (j.p(v9cVar3, i3)) {
                        i3++;
                        v9cVar2 = v9cVar2;
                        j = j;
                    }
                }
                v9c v9cVar4 = v9cVar2;
                if (my6Var2 == f2) {
                    z2 = false;
                }
                my6Var2 = my6Var2.m;
                v9cVar = v9cVar4;
            }
            oy6 oy6Var2 = this.H;
            if (z2) {
                my6 my6Var3 = oy6Var2.i;
                boolean z4 = (oy6Var2.s(my6Var3) & 1) != 0;
                boolean[] zArr = new boolean[this.a.length];
                v9cVar2.getClass();
                long a = my6Var3.a(v9cVar2, this.Y.s, z4, zArr);
                hm8 hm8Var2 = this.Y;
                if (hm8Var2.e == 4 || a == hm8Var2.s) {
                    z = false;
                } else {
                    z = false;
                    z3 = true;
                }
                hm8 hm8Var3 = this.Y;
                boolean z5 = z;
                i = 4;
                this.Y = x(hm8Var3.b, a, hm8Var3.c, hm8Var3.d, z3, 5);
                if (z3) {
                    Q(a, true);
                }
                f();
                boolean[] zArr2 = new boolean[this.a.length];
                int i4 = z5;
                while (true) {
                    rh9[] rh9VarArr = this.a;
                    if (i4 >= rh9VarArr.length) {
                        break;
                    }
                    int c = rh9VarArr[i4].c();
                    zArr2[i4] = this.a[i4].j();
                    rh9 rh9Var = this.a[i4];
                    c0a c0aVar = my6Var3.c[i4];
                    ke3 ke3Var = this.y;
                    long j2 = this.n0;
                    boolean z6 = zArr[i4];
                    yh0 yh0Var = rh9Var.a;
                    if (rh9.k(yh0Var)) {
                        if (c0aVar != yh0Var.r) {
                            rh9Var.a(yh0Var, ke3Var);
                        } else if (z6) {
                            yh0Var.D(j2, z5, true);
                        }
                    }
                    yh0 yh0Var2 = rh9Var.c;
                    if (yh0Var2 != null && rh9.k(yh0Var2)) {
                        if (c0aVar != yh0Var2.r) {
                            rh9Var.a(yh0Var2, ke3Var);
                        } else if (z6) {
                            yh0Var2.D(j2, z5, true);
                        }
                    }
                    if (c - this.a[i4].c() > 0) {
                        G(i4, z5);
                    }
                    this.l0 -= c - this.a[i4].c();
                    i4++;
                }
                j(this.n0, zArr2);
                a0(my6Var3);
            } else {
                i = 4;
                oy6Var2.s(my6Var2);
                if (my6Var2.e) {
                    long max = Math.max(my6Var2.g.b, this.n0 - my6Var2.p);
                    if (this.P) {
                        int i5 = 0;
                        while (true) {
                            rh9[] rh9VarArr2 = this.a;
                            if (i5 < rh9VarArr2.length) {
                                if (this.H.k[i5] == my6Var2 && rh9VarArr2[i5].h(my6Var2)) {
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
                    my6Var2.a(j, max, false, new boolean[my6Var2.j.length]);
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
        uzb uzbVar;
        uzb uzbVar2;
        j47 j47Var;
        m9c m9cVar;
        v9c v9cVar;
        List list;
        this.h.g(2);
        this.V = false;
        if (this.W != null) {
            this.Z.a(1);
            this.W = null;
        }
        this.r0 = null;
        D0(false, true);
        ke3 ke3Var = this.y;
        ke3Var.b = false;
        ug2 ug2Var = (ug2) ke3Var.c;
        if (ug2Var.c) {
            ug2Var.a(ug2Var.k());
            ug2Var.c = false;
        }
        this.n0 = 1000000000000L;
        for (int i = 0; i < this.a.length; i++) {
            try {
                g(i);
            } catch (j84 | RuntimeException e) {
                vnd.d("ExoPlayerImplInternal", "Disable failed.", e);
            }
        }
        this.u0 = -9223372036854775807L;
        if (z) {
            for (rh9 rh9Var : this.a) {
                try {
                    rh9Var.n();
                } catch (RuntimeException e2) {
                    vnd.d("ExoPlayerImplInternal", "Reset failed.", e2);
                }
            }
        }
        this.l0 = 0;
        hm8 hm8Var = this.Y;
        j47 j47Var2 = hm8Var.b;
        long j4 = hm8Var.s;
        if (!this.Y.b.c()) {
            hm8 hm8Var2 = this.Y;
            rzb rzbVar = this.w;
            j47 j47Var3 = hm8Var2.b;
            uzb uzbVar3 = hm8Var2.a;
            if (!uzbVar3.p() && !uzbVar3.g(j47Var3.a, rzbVar).f) {
                j = this.Y.s;
                if (z2) {
                    j2 = j4;
                    j3 = j;
                    z5 = false;
                } else {
                    this.m0 = null;
                    Pair l = l(this.Y.a);
                    j47Var2 = (j47) l.first;
                    long longValue = ((Long) l.second).longValue();
                    z5 = j47Var2.equals(this.Y.b) ? false : true;
                    j2 = longValue;
                    j3 = -9223372036854775807L;
                }
                this.H.b();
                this.f0 = false;
                uzbVar = this.Y.a;
                if (z3 || !(uzbVar instanceof ln8)) {
                    uzbVar2 = uzbVar;
                } else {
                    ln8 ln8Var = (ln8) uzbVar;
                    zra zraVar = this.I.k;
                    uzb[] uzbVarArr = ln8Var.k;
                    uzb[] uzbVarArr2 = new uzb[uzbVarArr.length];
                    for (int i2 = 0; i2 < uzbVarArr.length; i2++) {
                        uzbVarArr2[i2] = new kn8(uzbVarArr[i2]);
                    }
                    uzbVar2 = new ln8(uzbVarArr2, ln8Var.l, zraVar);
                    if (j47Var2.b != -1) {
                        uzbVar2.g(j47Var2.a, this.w);
                        int i3 = this.w.c;
                        tzb tzbVar = this.s;
                        uzbVar2.m(i3, tzbVar, 0L);
                        if (tzbVar.a()) {
                            j47Var = new j47(j47Var2.d, j47Var2.a);
                            hm8 hm8Var3 = this.Y;
                            int i4 = hm8Var3.e;
                            j84 j84Var = z4 ? null : hm8Var3.f;
                            if (z5) {
                                m9cVar = m9c.d;
                                v9cVar = this.e;
                                ws5 ws5Var = ys5.b;
                                list = ig9.e;
                            } else {
                                m9cVar = hm8Var3.h;
                                v9cVar = hm8Var3.i;
                                list = hm8Var3.j;
                            }
                            this.Y = new hm8(uzbVar2, j47Var, j3, j2, i4, j84Var, false, m9cVar, v9cVar, list, j47Var, hm8Var3.l, hm8Var3.m, hm8Var3.n, hm8Var3.o, j2, 0L, j2, 0L, false);
                            if (z3) {
                                oy6 oy6Var = this.H;
                                if (!oy6Var.q.isEmpty()) {
                                    ArrayList arrayList = new ArrayList();
                                    for (int i5 = 0; i5 < oy6Var.q.size(); i5++) {
                                        ((my6) oy6Var.q.get(i5)).i();
                                    }
                                    oy6Var.q = arrayList;
                                    oy6Var.m = null;
                                    oy6Var.p();
                                }
                                w47 w47Var = this.I;
                                HashMap hashMap = w47Var.g;
                                for (u47 u47Var : hashMap.values()) {
                                    try {
                                        u47Var.a.p(u47Var.b);
                                    } catch (RuntimeException e3) {
                                        vnd.d("MediaSourceList", "Failed to release child source.", e3);
                                    }
                                    uh0 uh0Var = u47Var.a;
                                    t47 t47Var = u47Var.c;
                                    uh0Var.s(t47Var);
                                    u47Var.a.r(t47Var);
                                }
                                hashMap.clear();
                                w47Var.h.clear();
                                w47Var.l = false;
                                return;
                            }
                            return;
                        }
                    }
                }
                j47Var = j47Var2;
                hm8 hm8Var32 = this.Y;
                int i42 = hm8Var32.e;
                if (z4) {
                }
                if (z5) {
                }
                this.Y = new hm8(uzbVar2, j47Var, j3, j2, i42, j84Var, false, m9cVar, v9cVar, list, j47Var, hm8Var32.l, hm8Var32.m, hm8Var32.n, hm8Var32.o, j2, 0L, j2, 0L, false);
                if (z3) {
                }
            }
        }
        j = this.Y.c;
        if (z2) {
        }
        this.H.b();
        this.f0 = false;
        uzbVar = this.Y.a;
        if (z3) {
        }
        uzbVar2 = uzbVar;
        j47Var = j47Var2;
        hm8 hm8Var322 = this.Y;
        int i422 = hm8Var322.e;
        if (z4) {
        }
        if (z5) {
        }
        this.Y = new hm8(uzbVar2, j47Var, j3, j2, i422, j84Var, false, m9cVar, v9cVar, list, j47Var, hm8Var322.l, hm8Var322.m, hm8Var322.n, hm8Var322.o, j2, 0L, j2, 0L, false);
        if (z3) {
        }
    }

    public final void P() {
        my6 my6Var = this.H.i;
        this.c0 = my6Var != null && my6Var.g.h && this.b0;
    }

    public final void Q(long j, boolean z) {
        my6 my6Var = this.H.i;
        long j2 = j + (my6Var == null ? 1000000000000L : my6Var.p);
        this.n0 = j2;
        ((ug2) this.y.c).a(j2);
        for (rh9 rh9Var : this.a) {
            long j3 = this.n0;
            yh0 d = rh9Var.d(my6Var);
            if (d != null) {
                d.D(j3, false, z);
            }
        }
        for (my6 my6Var2 = r0.i; my6Var2 != null; my6Var2 = my6Var2.m) {
            for (j94 j94Var : (j94[]) my6Var2.o.d) {
                if (j94Var != null) {
                    j94Var.s();
                }
            }
        }
    }

    public final void R(uzb uzbVar, uzb uzbVar2) {
        if (uzbVar.p() && uzbVar2.p()) {
            return;
        }
        ArrayList arrayList = this.E;
        int size = arrayList.size() - 1;
        if (size < 0) {
            Collections.sort(arrayList);
        } else {
            gu2.t(arrayList.get(size));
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
        for (rh9 rh9Var : this.a) {
            long j3 = this.n0;
            long j4 = this.o0;
            yh0 yh0Var = rh9Var.c;
            yh0 yh0Var2 = rh9Var.a;
            long g = rh9.k(yh0Var2) ? yh0Var2.g(j3, j4) : Long.MAX_VALUE;
            if (yh0Var != null && yh0Var.n != 0) {
                g = Math.min(g, yh0Var.g(j3, j4));
            }
            r2 = Math.min(r2, dkc.i0(g));
        }
        if (this.Y.m()) {
            my6 my6Var = this.H.i;
            if ((my6Var != null ? my6Var.m : null) != null) {
                if ((dkc.T(r2) * this.Y.o.a) + this.n0 >= r1.e()) {
                    r2 = Math.min(r2, j2);
                }
            }
        }
        this.h.a.sendEmptyMessageAtTime(2, j + r2);
    }

    public final void V(boolean z) {
        j47 j47Var = this.H.i.g.a;
        long X = X(j47Var, this.Y.s, true, false);
        if (X != this.Y.s) {
            hm8 hm8Var = this.Y;
            this.Y = x(j47Var, X, hm8Var.c, hm8Var.d, z, 5);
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
    public final void W(g94 g94Var) {
        j47 u;
        boolean z;
        long j;
        long j2;
        boolean z2;
        j47 j47Var;
        long j3;
        long j4;
        long j5;
        long j6;
        hm8 hm8Var;
        int i;
        long j7;
        int i2;
        long j8;
        j47 j47Var2;
        long j9;
        long X;
        hm8 hm8Var2;
        j47 j47Var3;
        uzb uzbVar;
        long j10;
        h94 h94Var = this;
        if (h94Var.V) {
            if (h94Var.W != null) {
                h94Var.X++;
                h94Var.Z.a(1);
            }
            h94Var.W = g94Var;
            return;
        }
        h94Var.Z.a(1);
        Pair S = S(h94Var.Y.a, g94Var, true, h94Var.g0, h94Var.h0, h94Var.s, h94Var.w);
        if (S == null) {
            Pair l = h94Var.l(h94Var.Y.a);
            u = (j47) l.first;
            j2 = ((Long) l.second).longValue();
            z = !h94Var.Y.a.p();
            j = -9223372036854775807L;
        } else {
            Object obj = S.first;
            long longValue = ((Long) S.second).longValue();
            long j11 = g94Var.c == -9223372036854775807L ? -9223372036854775807L : longValue;
            oy6 oy6Var = h94Var.H;
            hm8 hm8Var3 = h94Var.Y;
            u = oy6Var.u(hm8Var3, hm8Var3.a, obj, longValue, true, false);
            if (u.c()) {
                h94Var.Y.a.g(u.a, h94Var.w);
                if (h94Var.w.e(u.b) == u.c) {
                    h94Var.w.getClass();
                    ga gaVar = ga.c;
                }
                h94Var.w.getClass();
                ga.c.a(u.b).getClass();
                z = true;
                j = Math.max(j11, 0L);
                j2 = 0;
            } else {
                z = g94Var.c == -9223372036854775807L;
                j = j11;
                j2 = longValue;
            }
        }
        try {
            try {
                if (h94Var.Y.a.p()) {
                    h94Var.m0 = g94Var;
                } else {
                    hm8 hm8Var4 = h94Var.Y;
                    if (S == null) {
                        if (hm8Var4.e != 1) {
                            h94Var.o0(4);
                        }
                        h94Var.O(false, true, false, true);
                    } else {
                        try {
                            if (u.equals(hm8Var4.b)) {
                                try {
                                    my6 my6Var = h94Var.H.i;
                                    if (my6Var == null || !my6Var.e || j2 == 0) {
                                        j6 = j2;
                                    } else {
                                        zp6 zp6Var = my6Var.a;
                                        long j12 = h94Var.s.l;
                                        if (h94Var.U && j12 != -9223372036854775807L) {
                                            h94Var.T.getClass();
                                        }
                                        j6 = zp6Var.h(j2, h94Var.S);
                                    }
                                    if (dkc.i0(j6) == dkc.i0(h94Var.Y.s) && ((i = (hm8Var = h94Var.Y).e) == 2 || i == 3)) {
                                        j7 = hm8Var.s;
                                        i2 = 2;
                                        j8 = j7;
                                        z2 = z;
                                        j47Var2 = u;
                                        j9 = j;
                                        h94Var.Y = h94Var.x(j47Var2, j7, j9, j8, z2, i2);
                                    }
                                    z2 = z;
                                    j47Var = u;
                                    j5 = j;
                                } catch (Throwable th) {
                                    th = th;
                                    z2 = z;
                                    j47Var = u;
                                    j5 = j;
                                    j3 = j5;
                                    j4 = j2;
                                    h94Var.Y = h94Var.x(j47Var, j4, j3, j4, z2, 2);
                                    throw th;
                                }
                            } else {
                                z2 = z;
                                j47Var = u;
                                j5 = j;
                                j6 = j2;
                            }
                            h94Var.C0(uzbVar, j47Var3, uzbVar, hm8Var2.b, j10, true);
                            j47Var2 = j47Var3;
                            j9 = j10;
                            j7 = X;
                            i2 = 2;
                            j8 = j7;
                            h94Var = this;
                            h94Var.Y = h94Var.x(j47Var2, j7, j9, j8, z2, i2);
                        } catch (Throwable th2) {
                            th = th2;
                            j47Var = j47Var3;
                            j3 = j10;
                            j4 = X;
                            h94Var.Y = h94Var.x(j47Var, j4, j3, j4, z2, 2);
                            throw th;
                        }
                        X = h94Var.X(j47Var, j6, h94Var.z(), h94Var.Y.e == 4);
                        z2 |= j2 != X;
                        hm8Var2 = h94Var.Y;
                        j47Var3 = j47Var;
                        uzbVar = hm8Var2.a;
                        j10 = j5;
                    }
                }
                z2 = z;
                j47Var2 = u;
                j7 = j2;
                j9 = j;
                i2 = 2;
                j8 = j7;
                h94Var = this;
                h94Var.Y = h94Var.x(j47Var2, j7, j9, j8, z2, i2);
            } catch (Throwable th3) {
                th = th3;
                z2 = z;
                j47Var = u;
                j4 = j2;
                j3 = j;
            }
        } catch (Throwable th4) {
            th = th4;
            z2 = z;
            j47Var = u;
            j3 = j;
        }
    }

    public final long X(j47 j47Var, long j, boolean z, boolean z2) {
        oy6 oy6Var;
        byte b;
        w0();
        boolean z3 = true;
        D0(false, true);
        if (z2 || this.Y.e == 3) {
            o0(2);
        }
        my6 my6Var = this.H.i;
        my6 my6Var2 = my6Var;
        while (my6Var2 != null && !j47Var.equals(my6Var2.g.a)) {
            my6Var2 = my6Var2.m;
        }
        if (z || my6Var != my6Var2 || (my6Var2 != null && my6Var2.p + j < 0)) {
            for (int i = 0; i < this.a.length; i++) {
                g(i);
            }
            this.u0 = -9223372036854775807L;
            if (my6Var2 != null) {
                while (true) {
                    oy6Var = this.H;
                    if (oy6Var.i == my6Var2) {
                        break;
                    }
                    oy6Var.a();
                }
                oy6Var.s(my6Var2);
                my6Var2.p = 1000000000000L;
                u4f.p(!z());
                j(this.H.d().e(), new boolean[this.a.length]);
                a0(my6Var2);
            }
        }
        f();
        if (this.U) {
            for (rh9 rh9Var : this.a) {
                if (rh9Var.j() && ((b = rh9Var.a.b) == 2 || b == 4)) {
                    this.V = true;
                    break;
                }
            }
        }
        oy6 oy6Var2 = this.H;
        if (my6Var2 != null) {
            oy6Var2.s(my6Var2);
            if (!my6Var2.e) {
                my6Var2.g = my6Var2.g.b(j, -9223372036854775807L);
            } else if (my6Var2.f) {
                if (this.U) {
                    this.T.getClass();
                    if (!this.Y.a.p() && my6Var2.g.a.equals(this.Y.b)) {
                        long j2 = my6Var2.p + j;
                        boolean z4 = true;
                        for (rh9 rh9Var2 : this.a) {
                            if (rh9Var2.j()) {
                                yh0 d = rh9Var2.d(my6Var2);
                                z4 &= d != null && d.I(j2);
                            }
                        }
                        if (z4) {
                            zp6 zp6Var = my6Var2.a;
                            long j3 = this.Y.s;
                            d6a d6aVar = d6a.e;
                            if (zp6Var.h(j3, d6aVar) == my6Var2.a.h(j, d6aVar)) {
                                z3 = false;
                            }
                        }
                    }
                }
                j = my6Var2.a.k(j);
                my6Var2.a.l(j - this.x);
            }
            Q(j, z3);
            C();
        } else {
            oy6Var2.b();
            Q(j, true);
        }
        t(false);
        this.h.h(2);
        return j;
    }

    public final void Y(gn8 gn8Var) {
        gn8Var.getClass();
        oob oobVar = this.h;
        if (gn8Var.e != this.r) {
            oobVar.c(15, gn8Var).b();
            return;
        }
        synchronized (gn8Var) {
        }
        try {
            gn8Var.a.d(gn8Var.c, gn8Var.d);
            gn8Var.a(true);
            int i = this.Y.e;
            if (i == 3 || i == 2) {
                oobVar.h(2);
            }
        } catch (Throwable th) {
            gn8Var.a(true);
            throw th;
        }
    }

    public final void Z(gn8 gn8Var) {
        Looper looper = gn8Var.e;
        if (looper.getThread().isAlive()) {
            this.F.a(looper, null).e(new dy3(this, gn8Var));
        } else {
            vnd.f("TAG", "Trying to send message on a dead thread.");
            gn8Var.a(false);
        }
    }

    @Override // ky6
    public final void a(ly6 ly6Var) {
        this.h.c(8, ly6Var).b();
    }

    public final void a0(my6 my6Var) {
        for (int i = 0; i < this.a.length; i++) {
            my6Var.h[i] = true;
        }
    }

    @Override // pmc
    public final void b(long j, long j2, or4 or4Var, MediaFormat mediaFormat) {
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
    public final void b0(t00 t00Var, boolean z) {
        byte b;
        awa awaVar;
        h94 h94Var;
        rf3 rf3Var = this.d;
        if (!rf3Var.j.equals(t00Var)) {
            rf3Var.j = t00Var;
            if (rf3Var.g.A0 && Build.VERSION.SDK_INT >= 32 && (awaVar = rf3Var.i) != null && awaVar.b && (h94Var = rf3Var.a) != null) {
                h94Var.h.c(10, null).b();
            }
        }
        if (!z) {
            t00Var = null;
        }
        g10 g10Var = this.Q;
        if (!Objects.equals(g10Var.d, t00Var)) {
            g10Var.d = t00Var;
            if (t00Var != null) {
                int i = t00Var.c;
                b = 3;
                switch (i) {
                    case 0:
                        vnd.f("AudioFocusManager", "Specify a proper usage in the audio attributes for audio focus handling. Using AUDIOFOCUS_GAIN by default.");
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
                        f10.p(i, "Unidentified audio usage: ", "AudioFocusManager");
                        break;
                    case 16:
                        b = 4;
                        break;
                }
                g10Var.f = b;
                u4f.e("Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.", b != 1 || b == 0);
            }
            b = 0;
            g10Var.f = b;
            u4f.e("Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.", b != 1 || b == 0);
        }
        hm8 hm8Var = this.Y;
        boolean z2 = hm8Var.l;
        A0(g10Var.c(hm8Var.e, z2), hm8Var.n, hm8Var.m, z2);
    }

    public final void c(c94 c94Var, int i) {
        this.Z.a(1);
        w47 w47Var = this.I;
        if (i == -1) {
            i = w47Var.c.size();
        }
        u(w47Var.a(i, c94Var.a, c94Var.b), false);
    }

    public final void c0(int i) {
        for (rh9 rh9Var : this.a) {
            yh0 yh0Var = rh9Var.a;
            byte b = yh0Var.b;
            if (b == 1 || b == 2) {
                yh0Var.d(10, Integer.valueOf(i));
                yh0 yh0Var2 = rh9Var.c;
                if (yh0Var2 != null) {
                    yh0Var2.d(10, Integer.valueOf(i));
                }
            }
        }
    }

    public final void d() {
        for (rh9 rh9Var : this.a) {
            h2a h2aVar = this.U ? this.T : null;
            rh9Var.a.d(18, h2aVar);
            yh0 yh0Var = rh9Var.c;
            if (yh0Var != null) {
                yh0Var.d(18, h2aVar);
            }
        }
    }

    public final void d0(boolean z, ot2 ot2Var) {
        if (this.i0 != z) {
            this.i0 = z;
            if (!z) {
                for (rh9 rh9Var : this.a) {
                    rh9Var.n();
                }
            }
        }
        if (ot2Var != null) {
            ot2Var.e();
        }
    }

    public final boolean e() {
        if (this.P) {
            for (rh9 rh9Var : this.a) {
                if (rh9Var.g()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void e0(a94 a94Var) {
        for (rh9 rh9Var : this.a) {
            yh0 yh0Var = rh9Var.a;
            if (yh0Var.b == 4) {
                yh0Var.d(23, a94Var);
                yh0 yh0Var2 = rh9Var.c;
                if (yh0Var2 != null) {
                    yh0Var2.d(23, a94Var);
                }
            }
        }
    }

    public final void f() {
        yh0 yh0Var;
        if (this.P && e()) {
            for (rh9 rh9Var : this.a) {
                int c = rh9Var.c();
                ke3 ke3Var = this.y;
                if (rh9Var.g()) {
                    byte b = rh9Var.d;
                    byte b2 = 1;
                    boolean z = b == 5 || b == 2;
                    if (b != 5 && b != 3) {
                        b2 = 0;
                    }
                    if (z) {
                        try {
                            yh0Var = rh9Var.a;
                        } catch (RuntimeException e) {
                            vnd.d("RendererHolder", "Disable prewarming failed.", e);
                        }
                    } else {
                        yh0Var = rh9Var.c;
                        yh0Var.getClass();
                    }
                    rh9Var.a(yh0Var, ke3Var);
                    try {
                        rh9Var.l(z);
                    } catch (RuntimeException e2) {
                        vnd.d("RendererHolder", "Reset prewarming failed.", e2);
                    }
                    rh9Var.d = b2;
                }
                this.l0 -= c - rh9Var.c();
            }
            this.u0 = -9223372036854775807L;
        }
    }

    public final void f0(c94 c94Var) {
        this.Z.a(1);
        int i = c94Var.c;
        zra zraVar = c94Var.b;
        ArrayList arrayList = c94Var.a;
        if (i != -1) {
            this.m0 = new g94(new ln8(arrayList, zraVar), c94Var.c, c94Var.d);
        }
        w47 w47Var = this.I;
        ArrayList arrayList2 = w47Var.c;
        w47Var.f(0, arrayList2.size());
        u(w47Var.a(arrayList2.size(), arrayList, zraVar), false);
    }

    public final void g(int i) {
        rh9[] rh9VarArr = this.a;
        int c = rh9VarArr[i].c();
        rh9 rh9Var = rh9VarArr[i];
        yh0 yh0Var = rh9Var.a;
        ke3 ke3Var = this.y;
        rh9Var.a(yh0Var, ke3Var);
        yh0 yh0Var2 = rh9Var.c;
        if (yh0Var2 != null) {
            byte b = rh9Var.d;
            boolean z = true;
            if (b != 5 && b != 1 && b != 3) {
                z = false;
            }
            rh9Var.a(yh0Var2, ke3Var);
            rh9Var.l(false);
            if (z) {
                yh0 yh0Var3 = rh9Var.a;
                yh0Var2.getClass();
                yh0Var2.d(17, yh0Var3);
            }
        }
        rh9Var.d = (byte) 0;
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
        hm8 hm8Var;
        long j3;
        boolean z4;
        boolean z5;
        long j4;
        boolean z6;
        boolean z7;
        hm8 hm8Var2;
        int i2;
        byte b;
        long j5;
        ny6 e;
        my6 my6Var;
        long j6;
        int i3;
        my6 d;
        my6 d2;
        byte b2;
        rh9[] rh9VarArr;
        oy6 oy6Var;
        boolean z8;
        my6 my6Var2;
        my6 my6Var3;
        int i4;
        my6 a;
        boolean z9;
        byte b3;
        int i5;
        int i6;
        int i7;
        boolean z10;
        my6[] my6VarArr;
        byte b4;
        my6 my6Var4;
        byte b5;
        byte b6;
        my6 c;
        my6 my6Var5;
        boolean z11;
        v9c v9cVar;
        long j7;
        boolean z12;
        this.F.getClass();
        long uptimeMillis = SystemClock.uptimeMillis();
        this.h.g(2);
        hm8 hm8Var3 = this.Y;
        int i8 = hm8Var3.e;
        if (i8 == 1 || i8 == 4) {
            return;
        }
        int i9 = 0;
        if (hm8Var3.a.p() || !this.I.l) {
            j = uptimeMillis;
            i = 5;
        } else {
            this.H.r(this.n0);
            oy6 oy6Var2 = this.H;
            my6 my6Var6 = oy6Var2.l;
            if (my6Var6 == null || (!my6Var6.g.i && my6Var6.g() && oy6Var2.l.g.e != -9223372036854775807L && oy6Var2.n < 100)) {
                oy6 oy6Var3 = this.H;
                long j8 = this.n0;
                hm8 hm8Var4 = this.Y;
                j5 = -9223372036854775807L;
                my6 my6Var7 = oy6Var3.l;
                if (my6Var7 == null) {
                    j = uptimeMillis;
                    e = oy6Var3.h(hm8Var4.a, hm8Var4.b, hm8Var4.c, hm8Var4.s, -9223372036854775807L);
                } else {
                    j = uptimeMillis;
                    e = oy6Var3.e(hm8Var4.a, my6Var7, j8);
                }
                if (e != null) {
                    oy6 oy6Var4 = this.H;
                    my6 my6Var8 = oy6Var4.l;
                    long j9 = my6Var8 == null ? 1000000000000L : (my6Var8.p + my6Var8.g.e) - e.b;
                    int i10 = 0;
                    while (true) {
                        if (i10 >= oy6Var4.q.size()) {
                            my6Var = null;
                            break;
                        }
                        ny6 ny6Var = ((my6) oy6Var4.q.get(i10)).g;
                        long j10 = ny6Var.e;
                        long j11 = e.e;
                        if ((j10 == -9223372036854775807L || j10 == j11) && ny6Var.b == e.b && ny6Var.a.equals(e.a)) {
                            my6Var = (my6) oy6Var4.q.remove(i10);
                            break;
                        }
                        i10++;
                    }
                    if (my6Var == null) {
                        h94 h94Var = (h94) oy6Var4.e.b;
                        yh0[] yh0VarArr = h94Var.b;
                        rf3 rf3Var = h94Var.d;
                        je3 je3Var = h94Var.f;
                        cn8 cn8Var = h94Var.L;
                        je3Var.getClass();
                        f27 f27Var = new f27(je3Var, cn8Var);
                        w47 w47Var = h94Var.I;
                        v9c v9cVar2 = h94Var.e;
                        h94Var.t0.getClass();
                        my6Var = new my6(yh0VarArr, j9, rf3Var, f27Var, w47Var, e, v9cVar2);
                    } else {
                        my6Var.g = e;
                        my6Var.p = j9;
                    }
                    my6 my6Var9 = oy6Var4.l;
                    if (my6Var9 == null) {
                        oy6Var4.i = my6Var;
                        Arrays.fill(oy6Var4.j, my6Var);
                        Arrays.fill(oy6Var4.k, my6Var);
                    } else if (my6Var != my6Var9.m) {
                        my6Var9.b();
                        my6Var9.m = my6Var;
                        my6Var9.c();
                    }
                    oy6Var4.o = null;
                    oy6Var4.l = my6Var;
                    oy6Var4.n++;
                    oy6Var4.q();
                    if (!my6Var.d) {
                        long j12 = e.b;
                        my6Var.d = true;
                        my6Var.a.o(this, j12);
                    } else if (my6Var.e) {
                        this.h.c(8, my6Var.a).b();
                    }
                    if (this.H.i == my6Var) {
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
            oy6 oy6Var5 = this.H;
            long j13 = 10000000;
            if (!this.c0 && this.P && !this.v0 && !e() && (c = oy6Var5.c()) != null && c == oy6Var5.d() && (my6Var5 = c.m) != null && (z11 = my6Var5.e)) {
                u4f.p(z11);
                if (((long) ((my6Var5.e() - this.n0) / this.y.j().a)) > 10000000) {
                    j6 = 10000000;
                    i3 = 0;
                } else {
                    int i11 = 0;
                    while (true) {
                        my6[] my6VarArr2 = oy6Var5.k;
                        if (i11 >= my6VarArr2.length) {
                            break;
                        }
                        my6 my6Var10 = my6VarArr2[i11];
                        my6Var10.getClass();
                        my6VarArr2[i11] = my6Var10.m;
                        oy6Var5.q();
                        i11++;
                    }
                    rh9[] rh9VarArr2 = this.a;
                    i9 = 0;
                    my6 c2 = oy6Var5.c();
                    if (c2 != null) {
                        v9c v9cVar3 = c2.o;
                        boolean z13 = false;
                        while (i9 < rh9VarArr2.length) {
                            if (v9cVar3.q(i9)) {
                                rh9 rh9Var = rh9VarArr2[i9];
                                if (rh9Var.c == null || rh9Var.g()) {
                                    v9cVar = v9cVar3;
                                    j7 = j13;
                                    z12 = false;
                                } else {
                                    rh9 rh9Var2 = rh9VarArr2[i9];
                                    u4f.p(!rh9Var2.g());
                                    if (rh9.k(rh9Var2.a)) {
                                        rh9Var2.d = (byte) 4;
                                    } else {
                                        yh0 yh0Var = rh9Var2.c;
                                        if (yh0Var != null && yh0Var.n != 0) {
                                            rh9Var2.d = (byte) 5;
                                        } else if (rh9Var2.d == 0) {
                                            rh9Var2.d = (byte) 2;
                                        } else {
                                            rh9Var2.d = (byte) 3;
                                        }
                                    }
                                    v9cVar = v9cVar3;
                                    j7 = j13;
                                    z12 = false;
                                    i(c2, i9, false, c2.e());
                                }
                            } else {
                                v9cVar = v9cVar3;
                                j7 = j13;
                                z12 = z13;
                            }
                            i9++;
                            z13 = z12;
                            v9cVar3 = v9cVar;
                            j13 = j7;
                        }
                        j6 = j13;
                        boolean z14 = z13;
                        i3 = z14;
                        if (e()) {
                            this.u0 = c2.a.n();
                            i3 = z14;
                            if (!c2.g()) {
                                oy6Var5.s(c2);
                                t(z14);
                                C();
                                i3 = z14;
                            }
                        }
                    }
                }
                boolean z15 = this.P;
                rh9[] rh9VarArr3 = this.a;
                oy6 oy6Var6 = this.H;
                d = oy6Var6.d();
                if (d != null) {
                    if (d.m != null && !this.c0) {
                        my6 d3 = oy6Var6.d();
                        if (d3.e) {
                            rh9[] rh9VarArr4 = this.a;
                            int length = rh9VarArr4.length;
                            int i12 = i3;
                            while (true) {
                                if (i12 < length) {
                                    rh9 rh9Var3 = rh9VarArr4[i12];
                                    if (!rh9Var3.e(d3, rh9Var3.a) || !rh9Var3.e(d3, rh9Var3.c)) {
                                        break;
                                    } else {
                                        i12++;
                                    }
                                } else if (!e() || oy6Var6.c() != oy6Var6.d()) {
                                    my6 my6Var11 = d.m;
                                    if (my6Var11.e || this.n0 >= my6Var11.e()) {
                                        boolean z16 = d.m.e;
                                        if (z16) {
                                            u4f.p(z16);
                                        }
                                        v9c v9cVar4 = d.o;
                                        int i13 = i3;
                                        while (true) {
                                            my6VarArr = oy6Var6.j;
                                            if (i13 >= my6VarArr.length) {
                                                break;
                                            }
                                            my6[] my6VarArr3 = oy6Var6.k;
                                            my6 my6Var12 = my6VarArr3[i13];
                                            my6 my6Var13 = my6VarArr[i13];
                                            if (my6Var12 == my6Var13) {
                                                my6Var13.getClass();
                                                my6VarArr3[i13] = my6Var13.m;
                                            }
                                            my6 my6Var14 = my6VarArr[i13];
                                            my6Var14.getClass();
                                            my6VarArr[i13] = my6Var14.m;
                                            oy6Var6.q();
                                            my6VarArr[i13].getClass();
                                            i13++;
                                        }
                                        my6 my6Var15 = my6VarArr[i3];
                                        my6Var15.getClass();
                                        v9c v9cVar5 = my6Var15.o;
                                        uzb uzbVar = this.Y.a;
                                        long j14 = j5;
                                        C0(uzbVar, my6Var15.g.a, uzbVar, d.g.a, -9223372036854775807L, false);
                                        if (my6Var15.e && ((z15 && this.u0 != j14) || my6Var15.a.n() != j14)) {
                                            this.u0 = j14;
                                            boolean z17 = z15 && !this.v0;
                                            if (z17) {
                                                int i14 = 0;
                                                while (true) {
                                                    if (i14 >= rh9VarArr3.length) {
                                                        break;
                                                    }
                                                    boolean q = v9cVar5.q(i14);
                                                    j94[] j94VarArr = (j94[]) v9cVar5.d;
                                                    if (q && rh9VarArr3[i14].a.b != -2 && !al7.a(j94VarArr[i14].n().t, j94VarArr[i14].n().l) && !rh9VarArr3[i14].g()) {
                                                        z17 = false;
                                                        break;
                                                    }
                                                    i14++;
                                                }
                                            }
                                            if (!z17) {
                                                long e2 = my6Var15.e();
                                                int length2 = rh9VarArr3.length;
                                                int i15 = 0;
                                                while (i15 < length2) {
                                                    rh9 rh9Var4 = rh9VarArr3[i15];
                                                    yh0 yh0Var2 = rh9Var4.c;
                                                    yh0 yh0Var3 = rh9Var4.a;
                                                    if (rh9.k(yh0Var3) && (b6 = rh9Var4.d) != 5 && b6 != 2) {
                                                        rh9.o(yh0Var3, e2);
                                                    }
                                                    if (yh0Var2 == null || yh0Var2.n == 0 || (b5 = rh9Var4.d) == 4 || b5 == 3) {
                                                        my6Var4 = my6Var15;
                                                    } else {
                                                        my6Var4 = my6Var15;
                                                        rh9.o(yh0Var2, e2);
                                                    }
                                                    i15++;
                                                    my6Var15 = my6Var4;
                                                }
                                                my6 my6Var16 = my6Var15;
                                                if (!my6Var16.g()) {
                                                    oy6Var6.s(my6Var16);
                                                    t(false);
                                                    C();
                                                }
                                            }
                                        }
                                        for (rh9 rh9Var5 : rh9VarArr3) {
                                            long e3 = my6Var15.e();
                                            yh0 yh0Var4 = rh9Var5.a;
                                            int i16 = rh9Var5.b;
                                            boolean q2 = v9cVar4.q(i16);
                                            boolean q3 = v9cVar5.q(i16);
                                            yh0 yh0Var5 = rh9Var5.c;
                                            if (yh0Var5 == null || (b4 = rh9Var5.d) == 4 || b4 == 3 || (b4 == 0 && rh9.k(yh0Var4))) {
                                                yh0Var5 = yh0Var4;
                                            }
                                            if (q2 && !yh0Var5.E) {
                                                boolean z18 = yh0Var4.b == -2;
                                                qh9 qh9Var = ((qh9[]) v9cVar4.c)[i16];
                                                qh9 qh9Var2 = ((qh9[]) v9cVar5.c)[i16];
                                                if (!q3 || !Objects.equals(qh9Var2, qh9Var) || z18 || rh9Var5.g()) {
                                                    rh9.o(yh0Var5, e3);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else if (d.g.i || this.c0) {
                        for (rh9 rh9Var6 : rh9VarArr3) {
                            if (rh9Var6.i(d)) {
                                yh0 d4 = rh9Var6.d(d);
                                d4.getClass();
                                if (d4.m()) {
                                    long j15 = d.g.e;
                                    long j16 = (j15 == j5 || j15 == Long.MIN_VALUE) ? j5 : j15 + d.p;
                                    yh0 d5 = rh9Var6.d(d);
                                    d5.getClass();
                                    rh9.o(d5, j16);
                                }
                            }
                        }
                    }
                }
                oy6 oy6Var7 = this.H;
                d2 = oy6Var7.d();
                if (d2 != null && oy6Var7.i != d2) {
                    for (i7 = 0; i7 < this.a.length; i7++) {
                        if (!d2.h[i7]) {
                            my6 d6 = oy6Var7.d();
                            v9c v9cVar6 = d6.o;
                            rh9[] rh9VarArr5 = this.a;
                            boolean z19 = true;
                            for (rh9 rh9Var7 : rh9VarArr5) {
                                int c3 = rh9Var7.c();
                                ke3 ke3Var = this.y;
                                int m = rh9Var7.m(rh9Var7.a, d6, v9cVar6, ke3Var);
                                int m2 = rh9Var7.m(rh9Var7.c, d6, v9cVar6, ke3Var);
                                if (m == 1) {
                                    m = m2;
                                }
                                if ((m & 2) != 0 && (z10 = this.k0) && z10) {
                                    this.k0 = false;
                                    if (this.Y.p) {
                                        this.h.h(2);
                                    }
                                }
                                this.l0 -= c3 - rh9Var7.c();
                                z19 &= (m & 1) != 0;
                            }
                            if (z19) {
                                for (int i17 = 0; i17 < rh9VarArr5.length; i17++) {
                                    if (v9cVar6.q(i17) && !rh9VarArr5[i17].i(d6)) {
                                        i(d6, i17, false, d6.e());
                                    }
                                }
                            }
                            b2 = 3;
                            if (z19) {
                                a0(oy6Var7.d());
                            }
                            rh9VarArr = this.a;
                            oy6Var = this.H;
                            z8 = false;
                            loop9: while (s0() && !this.c0 && (my6Var2 = oy6Var.i) != null && (my6Var3 = my6Var2.m) != null && this.n0 >= my6Var3.e()) {
                                for (i4 = 0; i4 < this.a.length; i4++) {
                                    if (!my6Var3.h[i4]) {
                                        break loop9;
                                    }
                                }
                                if (z8) {
                                    E(-1);
                                }
                                this.v0 = false;
                                a = oy6Var.a();
                                a.getClass();
                                if (this.Y.b.a.equals(a.g.a.a)) {
                                    j47 j47Var = this.Y.b;
                                    if (j47Var.b == -1) {
                                        j47 j47Var2 = a.g.a;
                                        if (j47Var2.b == -1 && j47Var.e != j47Var2.e) {
                                            z9 = true;
                                            ny6 ny6Var2 = a.g;
                                            j47 j47Var3 = ny6Var2.a;
                                            boolean z20 = z9;
                                            long j17 = ny6Var2.b;
                                            b3 = b2;
                                            this.Y = x(j47Var3, j17, ny6Var2.d, j17, !z20, 0);
                                            P();
                                            B0();
                                            for (i5 = 0; i5 < rh9VarArr.length; i5++) {
                                                if ((!this.P ? false : this.a[i5].g()) && a == oy6Var.k[i5]) {
                                                    rh9 rh9Var8 = rh9VarArr[i5];
                                                    byte b7 = rh9Var8.d;
                                                    if (b7 == 4 || b7 == 5) {
                                                        boolean z21 = b7 == 5;
                                                        yh0 yh0Var6 = rh9Var8.a;
                                                        yh0 yh0Var7 = rh9Var8.c;
                                                        if (z21) {
                                                            yh0Var7.getClass();
                                                            yh0Var7.d(17, yh0Var6);
                                                        } else {
                                                            yh0Var7.getClass();
                                                            yh0Var6.d(17, yh0Var7);
                                                        }
                                                        rh9Var8.d = rh9Var8.d == 5 ? (byte) 0 : (byte) 1;
                                                    } else if (b7 == 2) {
                                                        rh9Var8.d = (byte) 0;
                                                    } else if (b7 == b3) {
                                                        rh9Var8.d = (byte) 1;
                                                    }
                                                }
                                            }
                                            if (this.Y.e == b3) {
                                                u0();
                                            }
                                            v9c v9cVar7 = oy6Var.i.o;
                                            for (i6 = 0; i6 < rh9VarArr.length; i6++) {
                                                if (v9cVar7.q(i6)) {
                                                    rh9 rh9Var9 = rh9VarArr[i6];
                                                    yh0 yh0Var8 = rh9Var9.c;
                                                    yh0 yh0Var9 = rh9Var9.a;
                                                    if (rh9.k(yh0Var9)) {
                                                        yh0Var9.f();
                                                    } else if (yh0Var8 != null && yh0Var8.n != 0) {
                                                        yh0Var8.f();
                                                    }
                                                }
                                            }
                                            b2 = b3;
                                            z8 = true;
                                        }
                                    }
                                }
                                z9 = false;
                                ny6 ny6Var22 = a.g;
                                j47 j47Var32 = ny6Var22.a;
                                boolean z202 = z9;
                                long j172 = ny6Var22.b;
                                b3 = b2;
                                this.Y = x(j47Var32, j172, ny6Var22.d, j172, !z202, 0);
                                P();
                                B0();
                                while (i5 < rh9VarArr.length) {
                                }
                                if (this.Y.e == b3) {
                                }
                                v9c v9cVar72 = oy6Var.i.o;
                                while (i6 < rh9VarArr.length) {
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
                rh9VarArr = this.a;
                oy6Var = this.H;
                z8 = false;
                loop9: while (s0()) {
                    while (i4 < this.a.length) {
                    }
                    if (z8) {
                    }
                    this.v0 = false;
                    a = oy6Var.a();
                    a.getClass();
                    if (this.Y.b.a.equals(a.g.a.a)) {
                    }
                    z9 = false;
                    ny6 ny6Var222 = a.g;
                    j47 j47Var322 = ny6Var222.a;
                    boolean z2022 = z9;
                    long j1722 = ny6Var222.b;
                    b3 = b2;
                    this.Y = x(j47Var322, j1722, ny6Var222.d, j1722, !z2022, 0);
                    P();
                    B0();
                    while (i5 < rh9VarArr.length) {
                    }
                    if (this.Y.e == b3) {
                    }
                    v9c v9cVar722 = oy6Var.i.o;
                    while (i6 < rh9VarArr.length) {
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
            rh9[] rh9VarArr32 = this.a;
            oy6 oy6Var62 = this.H;
            d = oy6Var62.d();
            if (d != null) {
            }
            oy6 oy6Var72 = this.H;
            d2 = oy6Var72.d();
            if (d2 != null) {
                while (i7 < this.a.length) {
                }
            }
            b2 = 3;
            rh9VarArr = this.a;
            oy6Var = this.H;
            z8 = false;
            loop9: while (s0()) {
            }
            i = 5;
            this.t0.getClass();
        }
        my6 my6Var17 = this.H.i;
        long j18 = j;
        if (my6Var17 == null) {
            U(j18);
            return;
        }
        Trace.beginSection("doSomeWork");
        B0();
        if (my6Var17.e) {
            this.F.getClass();
            this.o0 = dkc.T(SystemClock.elapsedRealtime());
            my6Var17.a.l(this.Y.s - this.x);
            int i18 = 0;
            boolean z22 = false;
            z = true;
            z2 = true;
            while (true) {
                rh9[] rh9VarArr6 = this.a;
                if (i18 >= rh9VarArr6.length) {
                    break;
                }
                rh9 rh9Var10 = rh9VarArr6[i18];
                if (rh9Var10.c() == 0) {
                    G(i18, false);
                } else {
                    long j19 = this.n0;
                    long j20 = this.o0;
                    yh0 yh0Var10 = rh9Var10.c;
                    yh0 yh0Var11 = rh9Var10.a;
                    if (rh9.k(yh0Var11)) {
                        yh0Var11.B(j19, j20);
                    }
                    if (yh0Var10 != null && yh0Var10.n != 0) {
                        yh0Var10.B(j19, j20);
                    }
                    boolean z23 = z2 && rh9Var10.f();
                    boolean z24 = (this.V && rh9Var10.j() && ((b = rh9Var10.a.b) == 2 || b == 4) && !rh9Var10.f()) ? true : z22;
                    yh0 d7 = rh9Var10.d(my6Var17);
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
            my6Var17.a.j();
            z = true;
            z2 = true;
        }
        long j21 = my6Var17.g.e;
        if (z2 && my6Var17.e) {
            j2 = -9223372036854775807L;
            if (j21 == -9223372036854775807L || j21 <= this.Y.s) {
                z3 = true;
                if (z3 && this.c0) {
                    this.c0 = false;
                    int i19 = this.Y.n;
                    this.Z.a(0);
                    A0(this.Q.c(this.Y.e, false), i19, i, false);
                }
                if (z3 || !my6Var17.g.i) {
                    hm8Var = this.Y;
                    if (hm8Var.e != 2) {
                        oy6 oy6Var8 = this.H;
                        if (this.l0 == 0) {
                            z6 = B();
                            j3 = j2;
                        } else {
                            if (z) {
                                if (hm8Var.g) {
                                    my6 my6Var18 = oy6Var8.i;
                                    long j22 = t0(hm8Var.a, my6Var18.g.a) ? this.J.h : j2;
                                    my6 my6Var19 = oy6Var8.l;
                                    boolean z26 = my6Var19.g() && my6Var19.g.i;
                                    boolean z27 = my6Var19.g.a.c() && !my6Var19.e;
                                    if (!z26 && !z27) {
                                        long n = n(my6Var19.d());
                                        je3 je3Var2 = this.f;
                                        cn8 cn8Var2 = this.L;
                                        uzb uzbVar2 = this.Y.a;
                                        j47 j47Var4 = my6Var18.g.a;
                                        float f = this.y.j().a;
                                        j3 = j2;
                                        boolean z28 = this.Y.l;
                                        boolean z29 = this.d0;
                                        je3Var2.getClass();
                                        long j23 = j22;
                                        ox6 ox6Var = uzbVar2.m(uzbVar2.g(j47Var4.a, je3Var2.b).c, je3Var2.a, 0L).b.b;
                                        if (ox6Var != null) {
                                            String scheme = ox6Var.a.getScheme();
                                            if (TextUtils.isEmpty(scheme) || je3.q.contains(scheme)) {
                                                z5 = true;
                                                long H = dkc.H(n, f);
                                                j4 = !z29 ? z5 ? je3Var2.k : je3Var2.j : z5 ? je3Var2.i : je3Var2.h;
                                                if (j23 != j3) {
                                                    j4 = Math.min(j23 / 2, j4);
                                                }
                                                if (j4 > 0 && H < j4) {
                                                    if (!(!z5 ? je3Var2.l : false)) {
                                                        int b8 = je3Var2.b(cn8Var2);
                                                        ie3 ie3Var = (ie3) je3Var2.o.get(cn8Var2);
                                                        ie3Var.getClass();
                                                    }
                                                }
                                                z6 = true;
                                            }
                                        }
                                        z5 = false;
                                        long H2 = dkc.H(n, f);
                                        if (!z29) {
                                        }
                                        if (j23 != j3) {
                                        }
                                        if (j4 > 0) {
                                            if (!(!z5 ? je3Var2.l : false)) {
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
                                ke3 ke3Var2 = this.y;
                                z4 = true;
                                ke3Var2.b = true;
                                ((ug2) ke3Var2.c).b();
                                u0();
                                if (this.Y.e == 2) {
                                    int i20 = 0;
                                    while (true) {
                                        rh9[] rh9VarArr7 = this.a;
                                        if (i20 >= rh9VarArr7.length) {
                                            break;
                                        }
                                        if (rh9VarArr7[i20].i(my6Var17)) {
                                            F(i20);
                                        }
                                        i20++;
                                    }
                                    hm8 hm8Var5 = this.Y;
                                    if (!hm8Var5.g && hm8Var5.r < 500000 && y(this.H.l) && s0()) {
                                        long j24 = this.s0;
                                        mob mobVar = this.F;
                                        if (j24 == -9223372036854775807L) {
                                            mobVar.getClass();
                                            this.s0 = SystemClock.elapsedRealtime();
                                        } else {
                                            mobVar.getClass();
                                            if (SystemClock.elapsedRealtime() - this.s0 >= 4000) {
                                                throw new qlb(0, 4000);
                                            }
                                        }
                                        boolean z30 = (s0() || this.Y.e != 3) ? false : z4;
                                        z7 = (!this.k0 && this.j0 && z30) ? z4 : false;
                                        hm8Var2 = this.Y;
                                        if (hm8Var2.p != z7) {
                                            hm8Var2 = hm8Var2.i(z7);
                                            this.Y = hm8Var2;
                                        }
                                        this.j0 = false;
                                        if (!z7 && (i2 = hm8Var2.e) != 4 && (z30 || i2 == 2 || (i2 == 3 && this.l0 != 0))) {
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
                                hm8Var2 = this.Y;
                                if (hm8Var2.p != z7) {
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
                            for (my6 my6Var20 = this.H.i; my6Var20 != null; my6Var20 = my6Var20.m) {
                                for (j94 j94Var : (j94[]) my6Var20.o.d) {
                                    if (j94Var != null) {
                                        j94Var.t();
                                    }
                                }
                            }
                            he3 he3Var = this.J;
                            long j25 = he3Var.h;
                            if (j25 != j3) {
                                long j26 = j25 + he3Var.b;
                                he3Var.h = j26;
                                long j27 = he3Var.g;
                                if (j27 != j3 && j26 > j27) {
                                    he3Var.h = j27;
                                }
                                he3Var.l = j3;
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
                    hm8Var2 = this.Y;
                    if (hm8Var2.p != z7) {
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
                hm8Var2 = this.Y;
                if (hm8Var2.p != z7) {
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
        hm8Var = this.Y;
        if (hm8Var.e != 2) {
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
        hm8Var2 = this.Y;
        if (hm8Var2.p != z7) {
        }
        this.j0 = false;
        if (!z7) {
        }
        Trace.endSection();
    }

    public final void h0(im8 im8Var) {
        this.h.g(16);
        ke3 ke3Var = this.y;
        ke3Var.c(im8Var);
        im8 j = ke3Var.j();
        w(j, j.a, true, true);
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i;
        oob oobVar;
        int i2;
        my6 my6Var;
        j47 j47Var;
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
                    W((g94) message.obj);
                    break;
                case 4:
                    h0((im8) message.obj);
                    break;
                case 5:
                    this.S = (d6a) message.obj;
                    break;
                case 6:
                    v0(false, true);
                    break;
                case 7:
                    K((ot2) message.obj);
                    return true;
                case 8:
                    v((ly6) message.obj);
                    break;
                case 9:
                    r((ly6) message.obj);
                    break;
                case 10:
                    this.d.i((u9c) message.obj);
                    N();
                    break;
                case 11:
                    j0(message.arg1);
                    break;
                case 12:
                    m0(message.arg1 != 0);
                    break;
                case 13:
                    d0(message.arg1 != 0, (ot2) message.obj);
                    break;
                case 14:
                    Y((gn8) message.obj);
                    break;
                case 15:
                    Z((gn8) message.obj);
                    break;
                case 16:
                    im8 im8Var = (im8) message.obj;
                    w(im8Var, im8Var.a, true, false);
                    break;
                case 17:
                    f0((c94) message.obj);
                    break;
                case 18:
                    c((c94) message.obj, message.arg1);
                    break;
                case 19:
                    I((d94) message.obj);
                    break;
                case 20:
                    M(message.arg1, message.arg2, (zra) message.obj);
                    break;
                case 21:
                    n0((zra) message.obj);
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
                    i0((l84) message.obj);
                    break;
                case 29:
                    J();
                    break;
                case yt7.S /* 30 */:
                    Pair pair = (Pair) message.obj;
                    q0(pair.first, (ot2) pair.second);
                    break;
                case 31:
                    b0((t00) message.obj, message.arg1 != 0);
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
                    p0((pmc) message.obj);
                    break;
                case 36:
                    k0(((Boolean) message.obj).booleanValue());
                    break;
                case 37:
                    this.V = false;
                    g94 g94Var = this.W;
                    if (g94Var != null) {
                        W(g94Var);
                        this.W = null;
                        break;
                    }
                    break;
                case 38:
                    l0((h2a) message.obj);
                    break;
                case 39:
                    e0((a94) message.obj);
                    break;
                case 40:
                    c0(message.arg1);
                    break;
                default:
                    return false;
            }
        } catch (j84 e) {
            e = e;
            byte b = e.d;
            oy6 oy6Var = this.H;
            if (b == 1 && e.r == null) {
                rh9 rh9Var = this.a[e.f];
                my6 my6Var2 = oy6Var.i;
                while (true) {
                    if (my6Var2 == null) {
                        my6Var2 = oy6Var.d();
                        break;
                    }
                    if (rh9Var.i(my6Var2)) {
                        break;
                    }
                    my6Var2 = my6Var2.m;
                }
                if (my6Var2 != null) {
                    e = e.a(my6Var2.g.a);
                }
            }
            int i4 = e.f;
            byte b2 = e.d;
            oob oobVar2 = this.h;
            if (b2 == 1 && (j47Var = e.r) != null && A(i4, j47Var)) {
                this.v0 = true;
                f();
                my6 k = oy6Var.k(i4);
                my6 my6Var3 = oy6Var.i;
                if (my6Var3 != k) {
                    while (my6Var3 != null) {
                        my6 my6Var4 = my6Var3.m;
                        if (my6Var4 == k) {
                            break;
                        }
                        my6Var3 = my6Var4;
                    }
                }
                oy6Var.s(my6Var3);
                if (this.Y.e != 4) {
                    C();
                    oobVar2.h(2);
                }
            } else {
                j84 j84Var = this.r0;
                if (j84Var != null) {
                    j84Var.addSuppressed(e);
                    e = this.r0;
                }
                if (e.d != 1 || oy6Var.i == oy6Var.f()) {
                    oobVar = oobVar2;
                } else {
                    my6 my6Var5 = oy6Var.i;
                    while (true) {
                        if (my6Var5 == null) {
                            my6Var5 = oy6Var.d();
                            break;
                        }
                        if (my6Var5.g.a.equals(e.r)) {
                            break;
                        }
                        my6Var5 = my6Var5.m;
                    }
                    while (true) {
                        my6Var = oy6Var.i;
                        if (my6Var == my6Var5) {
                            break;
                        }
                        oy6Var.a();
                    }
                    u4f.k(my6Var);
                    E(message.what);
                    ny6 ny6Var = my6Var.g;
                    j47 j47Var2 = ny6Var.a;
                    long j = ny6Var.b;
                    oobVar = oobVar2;
                    this.Y = x(j47Var2, j, ny6Var.d, j, true, 0);
                }
                if (e.s && (this.r0 == null || (i2 = e.a) == 5004 || i2 == 5003)) {
                    vnd.g("ExoPlayerImplInternal", "Recoverable renderer error", e);
                    if (this.r0 == null) {
                        this.r0 = e;
                    }
                    nob c = oobVar.c(25, e);
                    Handler handler = oobVar.a;
                    Message message2 = c.a;
                    message2.getClass();
                    handler.sendMessageAtFrontOfQueue(message2);
                    c.a();
                } else {
                    vnd.d("ExoPlayerImplInternal", "Playback error", e);
                    v0(true, false);
                    this.Y = this.Y.f(e);
                }
            }
        } catch (RuntimeException e2) {
            j84 j84Var2 = new j84(2, e2, ((e2 instanceof IllegalStateException) || (e2 instanceof IllegalArgumentException)) ? 1004 : 1000);
            vnd.d("ExoPlayerImplInternal", "Playback error", j84Var2);
            v0(true, false);
            this.Y = this.Y.f(j84Var2);
        } catch (ni0 e3) {
            s(e3, 1002);
        } catch (o93 e4) {
            s(e4, e4.a);
        } catch (pt3 e5) {
            s(e5, e5.a);
        } catch (u48 e6) {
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

    public final void i(my6 my6Var, int i, boolean z, long j) {
        rh9 rh9Var = this.a[i];
        boolean j2 = rh9Var.j();
        yh0 yh0Var = rh9Var.a;
        if (j2) {
            return;
        }
        boolean z2 = my6Var == this.H.i;
        v9c v9cVar = my6Var.o;
        qh9 qh9Var = ((qh9[]) v9cVar.c)[i];
        j94 j94Var = ((j94[]) v9cVar.d)[i];
        boolean z3 = s0() && this.Y.e == 3;
        boolean z4 = !z && z3;
        this.l0++;
        c0a c0aVar = my6Var.c[i];
        long j3 = my6Var.p;
        j47 j47Var = my6Var.g.a;
        yh0 yh0Var2 = rh9Var.c;
        int length = j94Var != null ? j94Var.length() : 0;
        or4[] or4VarArr = new or4[length];
        for (int i2 = 0; i2 < length; i2++) {
            j94Var.getClass();
            or4VarArr[i2] = j94Var.i(i2);
        }
        byte b = rh9Var.d;
        ke3 ke3Var = this.y;
        if (b == 0 || b == 2 || b == 5) {
            rh9Var.e = true;
            u4f.p(yh0Var.n == 0);
            yh0Var.d = qh9Var;
            yh0Var.H = j47Var;
            yh0Var.n = (byte) 1;
            yh0Var.r(z4, z2);
            yh0Var.C(or4VarArr, c0aVar, j, j3, j47Var);
            yh0Var.D(j, z4, true);
            ke3Var.f(yh0Var);
        } else {
            rh9Var.f = true;
            yh0Var2.getClass();
            u4f.p(yh0Var2.n == 0);
            yh0Var2.d = qh9Var;
            yh0Var2.H = j47Var;
            yh0Var2.n = (byte) 1;
            yh0Var2.r(z4, z2);
            yh0Var2.C(or4VarArr, c0aVar, j, j3, j47Var);
            yh0Var2.D(j, z4, true);
            ke3Var.f(yh0Var2);
        }
        b94 b94Var = new b94(this);
        yh0 d = rh9Var.d(my6Var);
        d.getClass();
        d.d(11, b94Var);
        if (z3 && z2) {
            rh9Var.p();
        }
    }

    public final void i0(l84 l84Var) {
        this.t0 = l84Var;
        uzb uzbVar = this.Y.a;
        oy6 oy6Var = this.H;
        oy6Var.getClass();
        l84Var.getClass();
        if (oy6Var.q.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < oy6Var.q.size(); i++) {
            ((my6) oy6Var.q.get(i)).i();
        }
        oy6Var.q = arrayList;
        oy6Var.m = null;
        oy6Var.p();
    }

    public final void j(long j, boolean[] zArr) {
        rh9[] rh9VarArr;
        h94 h94Var;
        long j2;
        u4f.p(!z());
        my6 d = this.H.d();
        v9c v9cVar = d.o;
        int i = 0;
        while (true) {
            rh9VarArr = this.a;
            if (i >= rh9VarArr.length) {
                break;
            }
            if (!v9cVar.q(i)) {
                rh9VarArr[i].n();
            }
            i++;
        }
        int i2 = 0;
        while (i2 < rh9VarArr.length) {
            if (!v9cVar.q(i2) || rh9VarArr[i2].i(d)) {
                h94Var = this;
                j2 = j;
            } else {
                h94Var = this;
                j2 = j;
                h94Var.i(d, i2, zArr[i2], j2);
            }
            i2++;
            this = h94Var;
            j = j2;
        }
    }

    public final void j0(int i) {
        this.g0 = i;
        uzb uzbVar = this.Y.a;
        oy6 oy6Var = this.H;
        oy6Var.g = i;
        int w = oy6Var.w(uzbVar);
        if ((w & 1) != 0) {
            V(true);
        } else if ((w & 2) != 0) {
            f();
        }
        t(false);
    }

    public final long k(uzb uzbVar, Object obj, long j) {
        rzb rzbVar = this.w;
        int i = uzbVar.g(obj, rzbVar).c;
        tzb tzbVar = this.s;
        uzbVar.n(i, tzbVar);
        if (tzbVar.e != -9223372036854775807L && tzbVar.a() && tzbVar.h) {
            return dkc.T(dkc.E(tzbVar.f) - tzbVar.e) - (j + rzbVar.e);
        }
        return -9223372036854775807L;
    }

    public final void k0(boolean z) {
        if (!z) {
            g94 g94Var = this.W;
            oob oobVar = this.h;
            if (g94Var != null && this.V && !oobVar.a.hasMessages(37)) {
                this.X++;
            }
            int i = this.X;
            if (i > 0) {
                this.O.e(new kn3((Object) this, i, (byte) 7));
            }
            this.X = 0;
            this.V = false;
            oobVar.g(37);
            g94 g94Var2 = this.W;
            if (g94Var2 != null) {
                W(g94Var2);
                this.W = null;
                this.V = false;
            }
        }
        this.U = z;
        d();
    }

    public final Pair l(uzb uzbVar) {
        long j = 0;
        if (uzbVar.p()) {
            return Pair.create(hm8.u, 0L);
        }
        int a = uzbVar.a(this.h0);
        Pair i = uzbVar.i(this.s, this.w, a, -9223372036854775807L);
        j47 u = this.H.u(this.Y, uzbVar, i.first, 0L, true, false);
        long longValue = ((Long) i.second).longValue();
        if (u.c()) {
            Object obj = u.a;
            rzb rzbVar = this.w;
            uzbVar.g(obj, rzbVar);
            if (u.c == rzbVar.e(u.b)) {
                ga gaVar = ga.c;
            }
        } else {
            j = longValue;
        }
        return Pair.create(u, Long.valueOf(j));
    }

    public final void l0(h2a h2aVar) {
        this.T = h2aVar;
        d();
    }

    public final long m(my6 my6Var, int i) {
        if (my6Var == null) {
            return 0L;
        }
        if (my6Var.e) {
            rh9[] rh9VarArr = this.a;
            if (rh9VarArr[i].i(my6Var)) {
                yh0 d = rh9VarArr[i].d(my6Var);
                Objects.requireNonNull(d);
                return d.y;
            }
        }
        return my6Var.p;
    }

    public final void m0(boolean z) {
        this.h0 = z;
        uzb uzbVar = this.Y.a;
        oy6 oy6Var = this.H;
        oy6Var.h = z;
        int w = oy6Var.w(uzbVar);
        if ((w & 1) != 0) {
            V(true);
        } else if ((w & 2) != 0) {
            f();
        }
        t(false);
    }

    public final long n(long j) {
        my6 my6Var = this.H.l;
        if (my6Var == null) {
            return 0L;
        }
        return Math.max(0L, j - (this.n0 - my6Var.p));
    }

    public final void n0(zra zraVar) {
        this.Z.a(1);
        w47 w47Var = this.I;
        int size = w47Var.c.size();
        if (zraVar.c() != size) {
            zraVar = zraVar.a().b(0, size);
        }
        w47Var.k = zraVar;
        u(w47Var.b(), false);
    }

    public final void o(int i) {
        hm8 hm8Var = this.Y;
        A0(i, hm8Var.n, hm8Var.m, hm8Var.l);
    }

    public final void o0(int i) {
        hm8 hm8Var = this.Y;
        if (hm8Var.e != i) {
            if (i != 2) {
                this.s0 = -9223372036854775807L;
            }
            if (i != 3 && hm8Var.p) {
                hm8Var = hm8Var.i(false);
                this.Y = hm8Var;
            }
            this.Y = hm8Var.h(i);
        }
    }

    public final void p() {
        r0(this.w0);
    }

    public final void p0(pmc pmcVar) {
        for (rh9 rh9Var : this.a) {
            yh0 yh0Var = rh9Var.a;
            byte b = yh0Var.b;
            if (b == 2 || b == 4) {
                yh0Var.d(7, pmcVar);
                yh0 yh0Var2 = rh9Var.c;
                if (yh0Var2 != null) {
                    yh0Var2.d(7, pmcVar);
                }
            }
        }
    }

    @Override // mfa
    public final void q(nfa nfaVar) {
        this.h.c(9, (ly6) nfaVar).b();
    }

    public final void q0(Object obj, ot2 ot2Var) {
        for (rh9 rh9Var : this.a) {
            yh0 yh0Var = rh9Var.a;
            if (yh0Var.b == 2) {
                byte b = rh9Var.d;
                if (b == 5 || b == 3 || b == 1) {
                    yh0 yh0Var2 = rh9Var.c;
                    yh0Var2.getClass();
                    yh0Var2.d(1, obj);
                } else {
                    yh0Var.d(1, obj);
                }
            }
        }
        int i = this.Y.e;
        if (i == 3 || i == 2) {
            this.h.h(2);
        }
        if (ot2Var != null) {
            ot2Var.e();
        }
    }

    public final void r(ly6 ly6Var) {
        oy6 oy6Var = this.H;
        my6 my6Var = oy6Var.l;
        if (my6Var != null && my6Var.a == ly6Var) {
            oy6Var.r(this.n0);
            C();
            return;
        }
        my6 my6Var2 = oy6Var.m;
        if (my6Var2 == null || my6Var2.a != ly6Var) {
            return;
        }
        D();
    }

    public final void r0(float f) {
        this.w0 = f;
        float f2 = f * this.Q.g;
        for (rh9 rh9Var : this.a) {
            yh0 yh0Var = rh9Var.a;
            if (yh0Var.b == 1) {
                yh0Var.d(2, Float.valueOf(f2));
                yh0 yh0Var2 = rh9Var.c;
                if (yh0Var2 != null) {
                    yh0Var2.d(2, Float.valueOf(f2));
                }
            }
        }
    }

    public final void s(IOException iOException, int i) {
        j84 j84Var = new j84(0, iOException, i);
        my6 my6Var = this.H.i;
        if (my6Var != null) {
            j84Var = j84Var.a(my6Var.g.a);
        }
        vnd.d("ExoPlayerImplInternal", "Playback error", j84Var);
        v0(false, false);
        this.Y = this.Y.f(j84Var);
    }

    public final boolean s0() {
        hm8 hm8Var = this.Y;
        return hm8Var.l && hm8Var.n == 0;
    }

    public final void t(boolean z) {
        my6 my6Var = this.H.l;
        j47 j47Var = my6Var == null ? this.Y.b : my6Var.g.a;
        boolean equals = this.Y.k.equals(j47Var);
        if (!equals) {
            this.Y = this.Y.c(j47Var);
        }
        hm8 hm8Var = this.Y;
        hm8Var.q = my6Var == null ? hm8Var.s : my6Var.d();
        hm8 hm8Var2 = this.Y;
        hm8Var2.r = n(hm8Var2.q);
        if ((!equals || z) && my6Var != null && my6Var.e) {
            y0(my6Var.g.a, my6Var.o);
        }
    }

    public final boolean t0(uzb uzbVar, j47 j47Var) {
        if (j47Var.c() || uzbVar.p()) {
            return false;
        }
        int i = uzbVar.g(j47Var.a, this.w).c;
        tzb tzbVar = this.s;
        uzbVar.n(i, tzbVar);
        return tzbVar.a() && tzbVar.h && tzbVar.e != -9223372036854775807L;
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
    public final void u(uzb uzbVar, boolean z) {
        oy6 oy6Var;
        boolean z2;
        j47 j47Var;
        long j;
        uzb uzbVar2;
        tzb tzbVar;
        long j2;
        int i;
        long j3;
        int i2;
        boolean z3;
        boolean z4;
        boolean z5;
        int i3;
        boolean z6;
        hm8 hm8Var;
        rzb rzbVar;
        boolean z7;
        oy6 oy6Var2;
        long j4;
        uzb uzbVar3;
        long j5;
        long j6;
        int i4;
        uzb uzbVar4;
        f94 f94Var;
        int i5;
        long longValue;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        uzb uzbVar5;
        j47 j47Var2;
        rh9[] rh9VarArr;
        oy6 oy6Var3;
        boolean z12;
        long j7;
        long j8;
        hm8 hm8Var2 = this.Y;
        g94 g94Var = this.m0;
        oy6 oy6Var4 = this.H;
        int i6 = this.g0;
        boolean z13 = this.h0;
        tzb tzbVar2 = this.s;
        rzb rzbVar2 = this.w;
        boolean z14 = this.R;
        if (uzbVar.p()) {
            j47 j47Var3 = hm8.u;
            boolean z15 = (j47Var3.equals(hm8Var2.b) && hm8Var2.s == 0) ? false : true;
            uzbVar3 = uzbVar;
            f94Var = new f94(j47Var3, 0L, -9223372036854775807L, false, true, false, z15, z15 && z && !hm8Var2.a.p() && !hm8Var2.a.g(hm8Var2.b.a, rzbVar2).f, 4);
        } else {
            j47 j47Var4 = hm8Var2.b;
            Object obj = j47Var4.a;
            uzb uzbVar6 = hm8Var2.a;
            if (uzbVar6.p() || uzbVar6.g(j47Var4.a, rzbVar2).f) {
                oy6Var = oy6Var4;
                z2 = true;
            } else {
                oy6Var = oy6Var4;
                z2 = false;
            }
            long j9 = (hm8Var2.b.c() || z2) ? hm8Var2.c : hm8Var2.s;
            if (g94Var != null) {
                j47Var = j47Var4;
                j = 1;
                uzbVar2 = uzbVar;
                Pair S = S(uzbVar2, g94Var, true, i6, z13, tzbVar2, rzbVar2);
                if (S == null) {
                    i = uzbVar2.a(z13);
                    longValue = j9;
                    z11 = true;
                    z10 = false;
                    z9 = false;
                } else {
                    long j10 = g94Var.c;
                    Object obj2 = S.first;
                    if (j10 == -9223372036854775807L) {
                        i = uzbVar2.g(obj2, rzbVar2).c;
                        longValue = j9;
                        z8 = false;
                    } else {
                        longValue = ((Long) S.second).longValue();
                        obj = obj2;
                        i = -1;
                        z8 = true;
                    }
                    z9 = hm8Var2.e == 4;
                    z10 = z8;
                    z11 = false;
                }
                z4 = z11;
                z5 = z10;
                z3 = z9;
                i2 = -1;
                long j11 = longValue;
                tzbVar = tzbVar2;
                j2 = j11;
            } else {
                j47Var = j47Var4;
                j = 1;
                uzbVar2 = uzbVar;
                if (hm8Var2.a.p()) {
                    i = uzbVar2.a(z13);
                    tzbVar = tzbVar2;
                } else if (uzbVar2.b(obj) == -1) {
                    int T = T(tzbVar2, rzbVar2, i6, z13, obj, hm8Var2.a, uzbVar2);
                    tzbVar = tzbVar2;
                    uzbVar2 = uzbVar2;
                    rzbVar2 = rzbVar2;
                    if (T == -1) {
                        i3 = uzbVar2.a(z13);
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
                    tzbVar = tzbVar2;
                    if (j9 == -9223372036854775807L) {
                        int i7 = uzbVar2.g(obj, rzbVar2).c;
                        obj = obj;
                        i = i7;
                    } else if (z2) {
                        hm8Var2.a.g(j47Var.a, rzbVar2);
                        if (hm8Var2.a.m(rzbVar2.c, tzbVar, 0L).m == hm8Var2.a.b(j47Var.a)) {
                            Pair i8 = uzbVar2.i(tzbVar, rzbVar2, uzbVar2.g(obj, rzbVar2).c, j9 + rzbVar2.e);
                            obj = i8.first;
                            j3 = ((Long) i8.second).longValue();
                        } else if (uzbVar2.g(obj, rzbVar2).d != -9223372036854775807L) {
                            j3 = dkc.j(j9, 0L, rzbVar2.d - 1);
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
                Pair i9 = uzbVar2.i(tzbVar, rzbVar2, i, -9223372036854775807L);
                obj = i9.first;
                j2 = ((Long) i9.second).longValue();
                hm8Var = hm8Var2;
                rzbVar = rzbVar2;
                z7 = z14;
                oy6Var2 = oy6Var;
                j4 = -9223372036854775807L;
            } else {
                hm8Var = hm8Var2;
                rzbVar = rzbVar2;
                z7 = z14;
                oy6Var2 = oy6Var;
                j4 = j2;
            }
            Object obj3 = obj;
            j47 u = oy6Var2.u(hm8Var, uzbVar, obj3, j2, z7, z2);
            hm8 hm8Var3 = hm8Var;
            uzbVar3 = uzbVar;
            int i10 = u.e;
            boolean z16 = i10 == i2 || ((i5 = j47Var.e) != i2 && i10 >= i5);
            boolean equals = j47Var.a.equals(obj3);
            boolean z17 = equals && !j47Var.c() && !u.c() && z16;
            if (!z2 && j9 == j4) {
                Object obj4 = j47Var.a;
                int i11 = j47Var.b;
                if (obj4.equals(u.a)) {
                    uzbVar3.g(u.a, rzbVar);
                    if (j47Var.c()) {
                        rzbVar.g(i11);
                    }
                    if (u.c()) {
                        rzbVar.g(u.b);
                    }
                }
            }
            if (z17) {
                u = j47Var;
            }
            if (!u.c()) {
                if (equals && j47Var.c()) {
                    uzbVar3.g(obj3, rzbVar).getClass();
                    ea a = ga.c.a(j47Var.b);
                    a.getClass();
                    long j12 = hm8Var3.c;
                    if (j12 == -9223372036854775807L || 0 > j12) {
                        int i12 = a.a;
                        int i13 = j47Var.c;
                        if (i12 > i13 && a.d[i13] == 2) {
                            long j13 = uzbVar3.g(obj3, rzbVar).d;
                            j5 = j13 != -9223372036854775807L ? Math.min(j13 - j, j2) : j2;
                            j6 = j5;
                        }
                    }
                }
                j5 = j2;
                j6 = j4;
            } else if (u.equals(j47Var)) {
                j6 = j4;
                j5 = hm8Var3.s;
            } else {
                uzbVar3.g(u.a, rzbVar);
                if (u.c == rzbVar.e(u.b)) {
                    ga gaVar = ga.c;
                }
                j6 = j4;
                j5 = 0;
            }
            boolean z18 = (u.equals(hm8Var3.b) && j5 == hm8Var3.s) ? false : true;
            int i14 = uzbVar3.b(hm8Var3.b.a) == -1 ? 4 : 3;
            Object obj5 = u.a;
            Object obj6 = hm8Var3.b.a;
            boolean equals2 = obj5.equals(obj6);
            uzb uzbVar7 = obj6;
            if (equals2) {
                uzbVar7 = obj6;
                if (u.b != -1) {
                    uzbVar3.g(u.a, rzbVar).getClass();
                    ea a2 = ga.c.a(u.b);
                    int i15 = u.c;
                    int[] iArr = a2.d;
                    if (i15 < iArr.length) {
                        int i16 = iArr[i15];
                        uzbVar7 = i15;
                    }
                    i4 = 0;
                    uzbVar4 = i15;
                    f94Var = new f94(u, j5, j6, z3, z4, z5, z18, (z18 || !z || hm8Var3.a.p() || hm8Var3.a.g(hm8Var3.b.a, rzbVar).f) ? false : true, i4);
                }
            }
            i4 = i14;
            uzbVar4 = uzbVar7;
            f94Var = new f94(u, j5, j6, z3, z4, z5, z18, (z18 || !z || hm8Var3.a.p() || hm8Var3.a.g(hm8Var3.b.a, rzbVar).f) ? false : true, i4);
        }
        j47 j47Var5 = f94Var.a;
        long j14 = f94Var.b;
        try {
            if (f94Var.e) {
                if (this.Y.e != 1) {
                    o0(4);
                }
                O(false, false, false, true);
            }
            rh9[] rh9VarArr2 = this.a;
            int length = rh9VarArr2.length;
            int i17 = 0;
            uzb uzbVar8 = uzbVar4;
            while (i17 < length) {
                rh9 rh9Var = rh9VarArr2[i17];
                yh0 yh0Var = rh9Var.a;
                boolean equals3 = yh0Var.G.equals(uzbVar3);
                if (equals3 == 0) {
                    yh0Var.G = uzbVar3;
                    yh0Var.J();
                    yh0Var.z();
                }
                yh0 yh0Var2 = rh9Var.c;
                if (yh0Var2 != null && !yh0Var2.G.equals(uzbVar3)) {
                    yh0Var2.G = uzbVar3;
                    yh0Var2.J();
                    yh0Var2.z();
                }
                i17++;
                uzbVar8 = equals3;
            }
            try {
                if (f94Var.g) {
                    uzb uzbVar9 = uzbVar3;
                    if (!uzbVar9.p()) {
                        try {
                            for (my6 my6Var = this.H.i; my6Var != null; my6Var = my6Var.m) {
                                if (my6Var.g.a.equals(j47Var5)) {
                                    my6Var.g = this.H.l(uzbVar9, my6Var.g);
                                }
                            }
                            j47Var2 = j47Var5;
                            try {
                                j14 = X(j47Var2, j14, z(), f94Var.d);
                                hm8 hm8Var4 = this.Y;
                                j47 j47Var6 = j47Var2;
                                C0(uzbVar, j47Var6, hm8Var4.a, hm8Var4.b, !f94Var.f ? j14 : -9223372036854775807L, false);
                                if (!f94Var.g || f94Var.c != this.Y.c) {
                                    long j15 = f94Var.c;
                                    z12 = f94Var.h;
                                    if (z12) {
                                        j7 = this.Y.d;
                                        j8 = j14;
                                    } else {
                                        j8 = j14;
                                        j7 = j8;
                                    }
                                    this.Y = x(j47Var6, j8, j15, j7, z12, f94Var.i);
                                }
                                P();
                                R(uzbVar, this.Y.a);
                                this.Y = this.Y.j(uzbVar);
                                if (!uzbVar.p()) {
                                    this.m0 = null;
                                }
                                t(false);
                                this.h.h(2);
                            } catch (Throwable th) {
                                th = th;
                                j14 = j14;
                                uzbVar5 = uzbVar9;
                                hm8 hm8Var5 = this.Y;
                                uzb uzbVar10 = hm8Var5.a;
                                j47 j47Var7 = hm8Var5.b;
                                j47 j47Var8 = j47Var2;
                                C0(uzbVar5, j47Var8, uzbVar10, j47Var7, !f94Var.f ? j14 : -9223372036854775807L, false);
                                if (!f94Var.g) {
                                }
                                long j16 = f94Var.c;
                                boolean z19 = f94Var.h;
                                this.Y = x(j47Var8, j14, j16, !z19 ? j14 : this.Y.d, z19, f94Var.i);
                                P();
                                R(uzbVar5, this.Y.a);
                                this.Y = this.Y.j(uzbVar5);
                                if (!uzbVar5.p()) {
                                }
                                t(false);
                                this.h.h(2);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            j47Var2 = j47Var5;
                        }
                    }
                } else {
                    try {
                        long[] jArr = new long[this.a.length];
                        int i18 = 0;
                        while (true) {
                            rh9VarArr = this.a;
                            if (i18 >= rh9VarArr.length) {
                                break;
                            }
                            jArr[i18] = m(this.H.j[i18], i18);
                            i18++;
                        }
                        long[] jArr2 = new long[rh9VarArr.length];
                        int i19 = 0;
                        while (true) {
                            int length2 = this.a.length;
                            oy6Var3 = this.H;
                            if (i19 >= length2) {
                                break;
                            }
                            jArr2[i19] = m(oy6Var3.k[i19], i19);
                            i19++;
                        }
                        int x = oy6Var3.x(uzbVar3, this.n0, jArr, jArr2);
                        if ((x & 1) != 0) {
                            V(false);
                        } else if ((x & 2) != 0) {
                            f();
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        uzbVar8 = uzbVar3;
                        uzbVar5 = uzbVar8;
                        j47Var2 = j47Var5;
                        hm8 hm8Var52 = this.Y;
                        uzb uzbVar102 = hm8Var52.a;
                        j47 j47Var72 = hm8Var52.b;
                        j47 j47Var82 = j47Var2;
                        C0(uzbVar5, j47Var82, uzbVar102, j47Var72, !f94Var.f ? j14 : -9223372036854775807L, false);
                        if (!f94Var.g || f94Var.c != this.Y.c) {
                            long j162 = f94Var.c;
                            boolean z192 = f94Var.h;
                            this.Y = x(j47Var82, j14, j162, !z192 ? j14 : this.Y.d, z192, f94Var.i);
                        }
                        P();
                        R(uzbVar5, this.Y.a);
                        this.Y = this.Y.j(uzbVar5);
                        if (!uzbVar5.p()) {
                            this.m0 = null;
                        }
                        t(false);
                        this.h.h(2);
                        throw th;
                    }
                }
                j47Var2 = j47Var5;
                hm8 hm8Var42 = this.Y;
                j47 j47Var62 = j47Var2;
                C0(uzbVar, j47Var62, hm8Var42.a, hm8Var42.b, !f94Var.f ? j14 : -9223372036854775807L, false);
                if (!f94Var.g) {
                }
                long j152 = f94Var.c;
                z12 = f94Var.h;
                if (z12) {
                }
                this.Y = x(j47Var62, j8, j152, j7, z12, f94Var.i);
                P();
                R(uzbVar, this.Y.a);
                this.Y = this.Y.j(uzbVar);
                if (!uzbVar.p()) {
                }
                t(false);
                this.h.h(2);
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Throwable th5) {
            th = th5;
            uzbVar5 = uzbVar3;
        }
    }

    public final void u0() {
        my6 my6Var = this.H.i;
        if (my6Var == null) {
            return;
        }
        v9c v9cVar = my6Var.o;
        int i = 0;
        while (true) {
            rh9[] rh9VarArr = this.a;
            if (i >= rh9VarArr.length) {
                return;
            }
            if (v9cVar.q(i)) {
                rh9VarArr[i].p();
            }
            i++;
        }
    }

    public final void v(ly6 ly6Var) {
        my6 my6Var;
        h94 h94Var;
        oy6 oy6Var = this.H;
        my6 my6Var2 = oy6Var.l;
        ke3 ke3Var = this.y;
        if (my6Var2 == null || my6Var2.a != ly6Var) {
            int i = 0;
            while (true) {
                if (i >= oy6Var.q.size()) {
                    my6Var = null;
                    break;
                }
                my6Var = (my6) oy6Var.q.get(i);
                if (my6Var.a == ly6Var) {
                    break;
                } else {
                    i++;
                }
            }
            if (my6Var != null) {
                u4f.p(!my6Var.e);
                float f = ke3Var.j().a;
                hm8 hm8Var = this.Y;
                my6Var.f(f, hm8Var.a, hm8Var.l);
                my6 my6Var3 = oy6Var.m;
                if (my6Var3 == null || my6Var3.a != ly6Var) {
                    return;
                }
                D();
                return;
            }
            return;
        }
        my6Var2.getClass();
        if (!my6Var2.e) {
            float f2 = ke3Var.j().a;
            hm8 hm8Var2 = this.Y;
            my6Var2.f(f2, hm8Var2.a, hm8Var2.l);
        }
        y0(my6Var2.g.a, my6Var2.o);
        if (my6Var2 == oy6Var.i) {
            Q(my6Var2.g.b, true);
            u4f.p(!z());
            j(oy6Var.d().e(), new boolean[this.a.length]);
            a0(my6Var2);
            hm8 hm8Var3 = this.Y;
            j47 j47Var = hm8Var3.b;
            long j = my6Var2.g.b;
            h94Var = this;
            h94Var.Y = x(j47Var, j, hm8Var3.c, j, false, 5);
        } else {
            h94Var = this;
        }
        h94Var.C();
    }

    public final void v0(boolean z, boolean z2) {
        O(z || !this.i0, false, true, false);
        this.Z.a(z2 ? 1 : 0);
        je3 je3Var = this.f;
        ConcurrentHashMap concurrentHashMap = je3Var.o;
        cn8 cn8Var = this.L;
        ie3 ie3Var = (ie3) concurrentHashMap.get(cn8Var);
        if (ie3Var != null) {
            int i = ie3Var.a - 1;
            ie3Var.a = i;
            if (i == 0) {
                concurrentHashMap.remove(cn8Var);
                je3Var.d();
            }
        }
        this.Q.c(1, this.Y.l);
        o0(1);
    }

    public final void w(im8 im8Var, float f, boolean z, boolean z2) {
        int i;
        if (z) {
            if (z2) {
                this.Z.a(1);
            }
            this.Y = this.Y.g(im8Var);
        }
        float f2 = im8Var.a;
        my6 my6Var = this.H.i;
        while (true) {
            i = 0;
            if (my6Var == null) {
                break;
            }
            j94[] j94VarArr = (j94[]) my6Var.o.d;
            int length = j94VarArr.length;
            while (i < length) {
                j94 j94Var = j94VarArr[i];
                if (j94Var != null) {
                    j94Var.q(f2);
                }
                i++;
            }
            my6Var = my6Var.m;
        }
        rh9[] rh9VarArr = this.a;
        int length2 = rh9VarArr.length;
        while (i < length2) {
            rh9 rh9Var = rh9VarArr[i];
            float f3 = im8Var.a;
            rh9Var.a.E(f, f3);
            yh0 yh0Var = rh9Var.c;
            if (yh0Var != null) {
                yh0Var.E(f, f3);
            }
            i++;
        }
    }

    public final void w0() {
        ke3 ke3Var = this.y;
        ke3Var.b = false;
        ug2 ug2Var = (ug2) ke3Var.c;
        if (ug2Var.c) {
            ug2Var.a(ug2Var.k());
            ug2Var.c = false;
        }
        for (rh9 rh9Var : this.a) {
            yh0 yh0Var = rh9Var.c;
            yh0 yh0Var2 = rh9Var.a;
            if (rh9.k(yh0Var2)) {
                rh9.b(yh0Var2);
            }
            if (yh0Var != null && yh0Var.n != 0) {
                rh9.b(yh0Var);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final hm8 x(j47 j47Var, long j, long j2, long j3, boolean z, int i) {
        ig9 ig9Var;
        my6 my6Var;
        boolean z2;
        this.q0 = (!this.q0 && j == this.Y.s && j47Var.equals(this.Y.b)) ? false : true;
        P();
        hm8 hm8Var = this.Y;
        m9c m9cVar = hm8Var.h;
        v9c v9cVar = hm8Var.i;
        List list = hm8Var.j;
        if (this.I.l) {
            my6 my6Var2 = this.H.i;
            if (my6Var2 == null) {
                m9cVar = m9c.d;
                v9cVar = this.e;
            } else {
                m9cVar = my6Var2.n;
                v9cVar = my6Var2.o;
            }
            j94[] j94VarArr = (j94[]) v9cVar.d;
            vs5 vs5Var = new vs5(4);
            boolean z3 = false;
            for (j94 j94Var : j94VarArr) {
                if (j94Var != null) {
                    rk7 rk7Var = j94Var.i(0).m;
                    if (rk7Var == null) {
                        vs5Var.c(new rk7(new pk7[0]));
                    } else {
                        vs5Var.c(rk7Var);
                        z3 = true;
                    }
                }
            }
            if (z3) {
                ig9Var = vs5Var.f();
            } else {
                ws5 ws5Var = ys5.b;
                ig9Var = ig9.e;
            }
            list = ig9Var;
            if (my6Var2 != null) {
                ny6 ny6Var = my6Var2.g;
                if (ny6Var.d != j2) {
                    my6Var2.g = ny6Var.a(j2);
                }
            }
            rh9[] rh9VarArr = this.a;
            if (!z() && (my6Var = this.H.i) != null) {
                v9c v9cVar2 = my6Var.o;
                int i2 = 0;
                boolean z4 = false;
                while (true) {
                    if (i2 >= rh9VarArr.length) {
                        z2 = true;
                        break;
                    }
                    if (v9cVar2.q(i2)) {
                        if (rh9VarArr[i2].a.b != 1) {
                            z2 = false;
                            break;
                        }
                        if (((qh9[]) v9cVar2.c)[i2].a != 0) {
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
        } else if (!j47Var.equals(hm8Var.b)) {
            m9cVar = m9c.d;
            v9cVar = this.e;
            ws5 ws5Var2 = ys5.b;
            list = ig9.e;
        }
        v9c v9cVar3 = v9cVar;
        List list2 = list;
        m9c m9cVar2 = m9cVar;
        if (z) {
            e94 e94Var = this.Z;
            if (!e94Var.d || e94Var.e == 5) {
                e94Var.a = true;
                e94Var.d = true;
                e94Var.e = i;
            } else {
                u4f.f(i == 5);
            }
        }
        hm8 hm8Var2 = this.Y;
        return hm8Var2.d(j47Var, j, j2, j3, n(hm8Var2.q), m9cVar2, v9cVar3, list2);
    }

    public final void x0() {
        my6 my6Var = this.H.l;
        boolean z = this.f0 || (my6Var != null && my6Var.a.e());
        hm8 hm8Var = this.Y;
        if (z != hm8Var.g) {
            this.Y = hm8Var.b(z);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c0 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y0(j47 j47Var, v9c v9cVar) {
        boolean z;
        int length;
        int i;
        my6 my6Var = this.H.l;
        my6Var.getClass();
        n(my6Var.d());
        if (t0(this.Y.a, my6Var.g.a)) {
            long j = this.J.h;
        }
        uzb uzbVar = this.Y.a;
        float f = this.y.j().a;
        boolean z2 = this.Y.l;
        j94[] j94VarArr = (j94[]) v9cVar.d;
        je3 je3Var = this.f;
        je3Var.getClass();
        ct5 ct5Var = je3Var.n;
        cn8 cn8Var = this.L;
        Integer num = (Integer) ct5Var.get(cn8Var.a);
        int intValue = (num == null || num.intValue() == -1) ? -1 : num.intValue();
        ie3 ie3Var = (ie3) je3Var.o.get(cn8Var);
        ie3Var.getClass();
        if (intValue == -1) {
            ox6 ox6Var = uzbVar.m(uzbVar.g(j47Var.a, je3Var.b).c, je3Var.a, 0L).b.b;
            if (ox6Var != null) {
                String scheme = ox6Var.a.getScheme();
                if (TextUtils.isEmpty(scheme) || je3.q.contains(scheme)) {
                    z = true;
                    length = j94VarArr.length;
                    i = 0;
                    int i2 = 0;
                    while (true) {
                        int i3 = 13107200;
                        if (i >= length) {
                            j94 j94Var = j94VarArr[i];
                            if (j94Var != null) {
                                switch (j94Var.c().c) {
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
                                        hb8.i();
                                        break;
                                }
                                return;
                            }
                            i++;
                        } else {
                            intValue = dkc.i(i2, 13107200, 210239488);
                        }
                    }
                }
            }
            z = false;
            length = j94VarArr.length;
            i = 0;
            int i22 = 0;
            while (true) {
                int i32 = 13107200;
                if (i >= length) {
                }
                i++;
            }
        }
        ie3Var.c = intValue;
        je3Var.d();
    }

    public final boolean z() {
        for (int i = 0; i < this.a.length; i++) {
            oy6 oy6Var = this.H;
            if (oy6Var.i != oy6Var.j[i]) {
                return true;
            }
        }
        return false;
    }

    public final void z0(List list, int i, int i2) {
        this.Z.a(1);
        w47 w47Var = this.I;
        w47Var.getClass();
        ArrayList arrayList = w47Var.c;
        u4f.f(i >= 0 && i <= i2 && i2 <= arrayList.size());
        u4f.f(list.size() == i2 - i);
        for (int i3 = i; i3 < i2; i3++) {
            ((v47) arrayList.get(i3)).a.t((tx6) list.get(i3 - i));
        }
        u(w47Var.b(), false);
    }
}
