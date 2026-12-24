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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class ke4 implements Handler.Callback, i77, u0d {
    public static final long A0 = ayc.n0(10000);
    public final ArrayList H;
    public final f1c I;
    public final qd4 J;
    public final m77 K;
    public final sd7 L;
    public final wh3 M;
    public final short N;
    public final jx8 O;
    public final boolean P;
    public final nf3 Q;
    public final h1c R;
    public final boolean S;
    public final p20 T;
    public boolean U;
    public jha V;
    public jda W;
    public boolean X;
    public boolean Y;
    public je4 Z;
    public final hs9[] a;
    public int a0;
    public final qj0[] b;
    public nw8 b0;
    public final boolean[] c;
    public he4 c0;
    public final kj3 d;
    public boolean d0;
    public final dy6 e;
    public boolean e0;
    public final yh3 f;
    public boolean f0;
    public boolean g0;
    public final h1c h;
    public long h0;
    public boolean i0;
    public int j0;
    public boolean k0;
    public boolean l0;
    public boolean m0;
    public final u8g n;
    public boolean n0;
    public int o0;
    public je4 p0;
    public long q0;
    public final Looper r;
    public long r0;
    public final vcc s;
    public int s0;
    public boolean t0;
    public jd4 u0;
    public long v0;
    public final tcc w;
    public ld4 w0;
    public final long x;
    public long x0;
    public final zh3 y;
    public boolean y0;
    public float z0;

    /* JADX WARN: Type inference failed for: r9v5, types: [int, short] */
    public ke4(Context context, qj0[] qj0VarArr, qj0[] qj0VarArr2, kj3 kj3Var, dy6 dy6Var, yh3 yh3Var, yf3 yf3Var, int i, boolean z, nf3 nf3Var, jha jhaVar, wh3 wh3Var, long j, boolean z2, Looper looper, f1c f1cVar, qd4 qd4Var, jx8 jx8Var, final u0d u0dVar, boolean z3) {
        ld4 ld4Var = ld4.a;
        this.x0 = -9223372036854775807L;
        this.J = qd4Var;
        this.d = kj3Var;
        this.e = dy6Var;
        this.f = yh3Var;
        this.j0 = i;
        this.k0 = z;
        this.V = jhaVar;
        this.M = wh3Var;
        this.N = (int) j;
        this.e0 = false;
        this.P = z2;
        this.I = f1cVar;
        this.O = jx8Var;
        this.w0 = ld4Var;
        this.Q = nf3Var;
        this.z0 = 1.0f;
        this.W = jda.b;
        this.U = z3;
        this.v0 = -9223372036854775807L;
        this.h0 = -9223372036854775807L;
        this.x = yh3Var.n;
        scc sccVar = wcc.a;
        nw8 k = nw8.k(dy6Var);
        this.b0 = k;
        this.c0 = new he4(k);
        this.b = new qj0[qj0VarArr.length];
        this.c = new boolean[qj0VarArr.length];
        kj3Var.getClass();
        this.a = new hs9[qj0VarArr.length];
        boolean z4 = false;
        for (int i2 = 0; i2 < qj0VarArr.length; i2++) {
            qj0 qj0Var = qj0VarArr[i2];
            qj0Var.e = i2;
            qj0Var.f = jx8Var;
            qj0Var.h = f1cVar;
            this.b[i2] = qj0Var;
            qj0 qj0Var2 = this.b[i2];
            synchronized (qj0Var2.a) {
                qj0Var2.M = kj3Var;
            }
            qj0 qj0Var3 = qj0VarArr2[i2];
            if (qj0Var3 != null) {
                qj0Var3.e = i2;
                qj0Var3.f = jx8Var;
                qj0Var3.h = f1cVar;
                z4 = true;
            }
            this.a[i2] = new hs9(qj0VarArr[i2], qj0Var3, i2);
        }
        this.S = z4;
        this.y = new zh3(this, f1cVar);
        this.H = new ArrayList();
        this.s = new vcc();
        this.w = new tcc();
        alf.q(kj3Var.a == null);
        kj3Var.a = this;
        kj3Var.b = yf3Var;
        kj3Var.g = kj3Var.f;
        this.t0 = true;
        h1c a = f1cVar.a(looper, null);
        this.R = a;
        this.K = new m77(nf3Var, a, new ay3((Object) this, (byte) 17), qj0VarArr.length);
        this.L = new sd7(this, nf3Var, a, jx8Var, yf3Var);
        u8g u8gVar = new u8g((byte) 3);
        this.n = u8gVar;
        Looper p = u8gVar.p();
        this.r = p;
        h1c a2 = f1cVar.a(p, this);
        this.h = a2;
        this.T = new p20(context, p, this);
        a2.c(35, new u0d() { // from class: ce4
            @Override // u0d
            public final void a(long j2, long j3, ix4 ix4Var, MediaFormat mediaFormat) {
                u0dVar.a(j2, j3, ix4Var, mediaFormat);
                ke4.this.a(j2, j3, ix4Var, mediaFormat);
            }
        }).b();
        a2.c(39, new de4(this)).b();
    }

    public static Pair S(wcc wccVar, je4 je4Var, boolean z, int i, boolean z2, vcc vccVar, tcc tccVar) {
        int T;
        wcc wccVar2 = je4Var.a;
        if (wccVar.p()) {
            return null;
        }
        wcc wccVar3 = wccVar2.p() ? wccVar : wccVar2;
        try {
            Pair i2 = wccVar3.i(vccVar, tccVar, je4Var.b, je4Var.c);
            if (!wccVar.equals(wccVar3)) {
                if (wccVar.b(i2.first) == -1) {
                    if (!z || (T = T(vccVar, tccVar, i, z2, i2.first, wccVar3, wccVar)) == -1) {
                        return null;
                    }
                    return wccVar.i(vccVar, tccVar, T, -9223372036854775807L);
                }
                if (wccVar3.g(i2.first, tccVar).f && wccVar3.m(tccVar.c, vccVar, 0L).m == wccVar3.b(i2.first)) {
                    return wccVar.i(vccVar, tccVar, wccVar.g(i2.first, tccVar).c, je4Var.c);
                }
            }
            return i2;
        } catch (IndexOutOfBoundsException unused) {
            return null;
        }
    }

    public static int T(vcc vccVar, tcc tccVar, int i, boolean z, Object obj, wcc wccVar, wcc wccVar2) {
        vcc vccVar2 = vccVar;
        wcc wccVar3 = wccVar;
        Object obj2 = wccVar3.m(wccVar3.g(obj, tccVar).c, vccVar, 0L).a;
        for (int i2 = 0; i2 < wccVar2.o(); i2++) {
            if (wccVar2.m(i2, vccVar, 0L).a.equals(obj2)) {
                return i2;
            }
        }
        int b = wccVar3.b(obj);
        int h = wccVar3.h();
        int i3 = -1;
        int i4 = 0;
        while (i4 < h && i3 == -1) {
            wcc wccVar4 = wccVar3;
            int d = wccVar4.d(b, tccVar, vccVar2, i, z);
            if (d == -1) {
                break;
            }
            i3 = wccVar2.b(wccVar4.l(d));
            i4++;
            wccVar3 = wccVar4;
            b = d;
            vccVar2 = vccVar;
        }
        if (i3 == -1) {
            return -1;
        }
        return wccVar2.f(i3, tccVar, false).c;
    }

    public static boolean x(k77 k77Var) {
        if (k77Var != null) {
            try {
                jz6 jz6Var = k77Var.a;
                if (k77Var.e) {
                    for (cba cbaVar : k77Var.c) {
                        if (cbaVar != null) {
                            cbaVar.g();
                        }
                    }
                } else {
                    jz6Var.k();
                }
                if ((!k77Var.e ? 0L : jz6Var.h()) != Long.MIN_VALUE) {
                    return true;
                }
            } catch (IOException unused) {
            }
        }
        return false;
    }

    public final boolean A() {
        k77 k77Var = this.K.i;
        long j = k77Var.g.e;
        if (k77Var.e) {
            return j == -9223372036854775807L || this.b0.s < j || !s0();
        }
        return false;
    }

    public final void A0(int i, int i2, int i3, boolean z) {
        boolean z2 = z && i != -1;
        if (i == -1) {
            i3 = 2;
        } else if (i3 == 2) {
            i3 = 1;
        }
        boolean z3 = this.X;
        if (i == 0) {
            i2 = 1;
        } else if (i2 == 1) {
            i2 = z3 ? 4 : 0;
        }
        nw8 nw8Var = this.b0;
        if (nw8Var.l == z2 && nw8Var.n == i2 && nw8Var.m == i3) {
            return;
        }
        this.b0 = nw8Var.e(i3, i2, z2);
        D0(false, false);
        m77 m77Var = this.K;
        for (k77 k77Var = m77Var.i; k77Var != null; k77Var = k77Var.m) {
            for (ne4 ne4Var : (ne4[]) k77Var.o.d) {
                if (ne4Var != null) {
                    ne4Var.h(z2);
                }
            }
        }
        if (!s0()) {
            w0();
            B0();
            nw8 nw8Var2 = this.b0;
            if (nw8Var2.p) {
                this.b0 = nw8Var2.i(false);
            }
            m77Var.r(this.q0);
            return;
        }
        int i4 = this.b0.e;
        h1c h1cVar = this.h;
        if (i4 != 3) {
            if (i4 == 2) {
                h1cVar.j(2);
            }
        } else {
            zh3 zh3Var = this.y;
            zh3Var.b = true;
            ((nj2) zh3Var.c).c();
            u0();
            h1cVar.j(2);
        }
    }

    public final void B() {
        boolean c;
        if (x(this.K.l)) {
            k77 k77Var = this.K.l;
            long m = m(!k77Var.e ? 0L : k77Var.a.h());
            k77 k77Var2 = this.K.i;
            long j = t0(this.b0.a, k77Var.g.a) ? this.M.h : -9223372036854775807L;
            jx8 jx8Var = this.O;
            wcc wccVar = this.b0.a;
            fd7 fd7Var = k77Var.g.a;
            float f = this.y.j().a;
            boolean z = this.b0.l;
            nn6 nn6Var = new nn6(jx8Var, wccVar, fd7Var, m, f, this.g0, j);
            c = this.f.c(nn6Var);
            k77 k77Var3 = this.K.i;
            if (!c && k77Var3.e && m < 500000 && this.x > 0) {
                k77Var3.a.n(this.b0.s);
                c = this.f.c(nn6Var);
            }
        } else {
            c = false;
        }
        this.i0 = c;
        if (c) {
            k77 k77Var4 = this.K.l;
            k77Var4.getClass();
            eo6 eo6Var = new eo6();
            eo6Var.a = this.q0 - k77Var4.p;
            float f2 = this.y.j().a;
            alf.f(f2 > 0.0f || f2 == -3.4028235E38f);
            eo6Var.b = f2;
            long j2 = this.h0;
            alf.f(j2 >= 0 || j2 == -9223372036854775807L);
            eo6Var.c = j2;
            fo6 fo6Var = new fo6(eo6Var);
            alf.q(k77Var4.m == null);
            k77Var4.a.t(fo6Var);
        }
        x0();
    }

    public final void B0() {
        long j;
        float f;
        long k;
        k77 k77Var = this.K.i;
        if (k77Var != null) {
            long p = k77Var.e ? k77Var.a.p() : -9223372036854775807L;
            if (p != -9223372036854775807L) {
                if (!k77Var.g()) {
                    this.K.s(k77Var);
                    e();
                    s(false);
                    B();
                }
                P(p, true);
                if (p != this.b0.s) {
                    nw8 nw8Var = this.b0;
                    this.b0 = w(nw8Var.b, p, nw8Var.c, p, true, 5);
                }
            } else {
                zh3 zh3Var = this.y;
                boolean y = y();
                nj2 nj2Var = (nj2) zh3Var.c;
                qj0 qj0Var = (qj0) zh3Var.e;
                if (qj0Var == null || qj0Var.l() || ((y && ((qj0) zh3Var.e).n != 2) || (!((qj0) zh3Var.e).m() && (y || ((qj0) zh3Var.e).k())))) {
                    zh3Var.a = true;
                    if (zh3Var.b) {
                        nj2Var.c();
                    }
                } else {
                    i07 i07Var = (i07) zh3Var.f;
                    i07Var.getClass();
                    long p2 = i07Var.p();
                    if (zh3Var.a) {
                        if (p2 >= nj2Var.p()) {
                            zh3Var.a = false;
                            if (zh3Var.b) {
                                nj2Var.c();
                            }
                        } else if (nj2Var.c) {
                            nj2Var.a(nj2Var.p());
                            nj2Var.c = false;
                        }
                    }
                    nj2Var.a(p2);
                    ow8 j2 = i07Var.j();
                    if (!j2.equals((ow8) nj2Var.e)) {
                        nj2Var.b(j2);
                        ((ke4) zh3Var.d).h.c(16, j2).b();
                    }
                }
                long p3 = zh3Var.p();
                this.q0 = p3;
                long j3 = p3 - k77Var.p;
                long j4 = this.b0.s;
                if (!this.H.isEmpty() && !this.b0.b.c()) {
                    if (this.t0) {
                        this.t0 = false;
                    }
                    nw8 nw8Var2 = this.b0;
                    nw8Var2.a.b(nw8Var2.b.a);
                    int min = Math.min(this.s0, this.H.size());
                    if (min > 0 && this.H.get(min - 1) != null) {
                        w5c.o();
                        return;
                    } else {
                        if (min < this.H.size() && this.H.get(min) != null) {
                            w5c.o();
                            return;
                        }
                        this.s0 = min;
                    }
                }
                if (this.y.s()) {
                    boolean z = !this.c0.d;
                    nw8 nw8Var3 = this.b0;
                    this.b0 = w(nw8Var3.b, j3, nw8Var3.c, j3, z, 6);
                } else {
                    nw8 nw8Var4 = this.b0;
                    nw8Var4.s = j3;
                    nw8Var4.t = SystemClock.elapsedRealtime();
                }
            }
            this.b0.q = this.K.l.d();
            nw8 nw8Var5 = this.b0;
            nw8Var5.r = m(nw8Var5.q);
            nw8 nw8Var6 = this.b0;
            if (nw8Var6.l && nw8Var6.e == 3 && t0(nw8Var6.a, nw8Var6.b)) {
                nw8 nw8Var7 = this.b0;
                float f2 = 1.0f;
                if (nw8Var7.o.a == 1.0f) {
                    wh3 wh3Var = this.M;
                    long j5 = j(nw8Var7.a, nw8Var7.b.a, nw8Var7.s);
                    long j6 = this.b0.r;
                    if (wh3Var.c != -9223372036854775807L) {
                        long j7 = j5 - j6;
                        long j8 = wh3Var.m;
                        if (j8 == -9223372036854775807L) {
                            wh3Var.m = j7;
                            wh3Var.n = 0L;
                        } else {
                            wh3Var.m = Math.max(j7, (long) ((j7 * 9.999871E-4f) + (j8 * 0.999f)));
                            wh3Var.n = (long) ((9.999871E-4f * Math.abs(j7 - r9)) + (wh3Var.n * 0.999f));
                        }
                        if (wh3Var.l != -9223372036854775807L) {
                            j = 1000;
                            if (SystemClock.elapsedRealtime() - wh3Var.l < 1000) {
                                f2 = wh3Var.k;
                            }
                        } else {
                            j = 1000;
                        }
                        wh3Var.l = SystemClock.elapsedRealtime();
                        long j9 = (wh3Var.n * 3) + wh3Var.m;
                        if (wh3Var.h > j9) {
                            float X = ayc.X(j);
                            f = 1.0E-7f;
                            long[] jArr = {j9, wh3Var.e, wh3Var.h - (((long) ((wh3Var.k - 1.0f) * X)) + ((long) ((wh3Var.i - 1.0f) * X)))};
                            k = jArr[0];
                            for (int i = 1; i < 3; i++) {
                                long j10 = jArr[i];
                                if (j10 > k) {
                                    k = j10;
                                }
                            }
                            wh3Var.h = k;
                        } else {
                            f = 1.0E-7f;
                            k = ayc.k(j5 - ((long) (Math.max(0.0f, wh3Var.k - 1.0f) / 1.0E-7f)), wh3Var.h, j9);
                            wh3Var.h = k;
                            long j11 = wh3Var.g;
                            if (j11 != -9223372036854775807L && k > j11) {
                                wh3Var.h = j11;
                                k = j11;
                            }
                        }
                        long j12 = j5 - k;
                        if (Math.abs(j12) < wh3Var.a) {
                            wh3Var.k = 1.0f;
                        } else {
                            f2 = ayc.i((f * j12) + 1.0f, wh3Var.j, wh3Var.i);
                            wh3Var.k = f2;
                        }
                    }
                    if (this.y.j().a != f2) {
                        ow8 ow8Var = new ow8(f2, this.b0.o.b);
                        this.h.i(16);
                        this.y.b(ow8Var);
                        v(this.b0.o, this.y.j().a, false, false);
                    }
                }
            }
        }
    }

    public final void C() {
        m77 m77Var = this.K;
        m77Var.p();
        k77 k77Var = m77Var.m;
        if (k77Var != null) {
            jz6 jz6Var = k77Var.a;
            if ((!k77Var.d || k77Var.e) && !jz6Var.f()) {
                wcc wccVar = this.b0.a;
                if (k77Var.e) {
                    jz6Var.v();
                }
                Iterator it = this.f.p.values().iterator();
                while (it.hasNext()) {
                    if (((xh3) it.next()).b) {
                        return;
                    }
                }
                if (!k77Var.d) {
                    long j = k77Var.g.b;
                    k77Var.d = true;
                    jz6Var.q(this, j);
                    return;
                }
                eo6 eo6Var = new eo6();
                eo6Var.a = this.q0 - k77Var.p;
                float f = this.y.j().a;
                alf.f(f > 0.0f || f == -3.4028235E38f);
                eo6Var.b = f;
                long j2 = this.h0;
                alf.f(j2 >= 0 || j2 == -9223372036854775807L);
                eo6Var.c = j2;
                fo6 fo6Var = new fo6(eo6Var);
                alf.q(k77Var.m == null);
                jz6Var.t(fo6Var);
            }
        }
    }

    public final void C0(wcc wccVar, fd7 fd7Var, wcc wccVar2, fd7 fd7Var2, long j, boolean z) {
        boolean t0 = t0(wccVar, fd7Var);
        Object obj = fd7Var.a;
        if (!t0) {
            ow8 ow8Var = fd7Var.c() ? ow8.d : this.b0.o;
            zh3 zh3Var = this.y;
            if (zh3Var.j().equals(ow8Var)) {
                return;
            }
            this.h.i(16);
            zh3Var.b(ow8Var);
            v(this.b0.o, ow8Var.a, false, false);
            return;
        }
        tcc tccVar = this.w;
        int i = wccVar.g(obj, tccVar).c;
        vcc vccVar = this.s;
        wccVar.n(i, vccVar);
        m67 m67Var = vccVar.i;
        String str = ayc.a;
        wh3 wh3Var = this.M;
        wh3Var.getClass();
        wh3Var.c = ayc.X(m67Var.a);
        wh3Var.f = ayc.X(m67Var.b);
        wh3Var.g = ayc.X(m67Var.c);
        float f = m67Var.d;
        if (f == -3.4028235E38f) {
            f = 0.97f;
        }
        wh3Var.j = f;
        float f2 = m67Var.e;
        if (f2 == -3.4028235E38f) {
            f2 = 1.03f;
        }
        wh3Var.i = f2;
        if (f == 1.0f && f2 == 1.0f) {
            wh3Var.c = -9223372036854775807L;
        }
        wh3Var.a();
        if (j != -9223372036854775807L) {
            wh3Var.d = j(wccVar, obj, j);
            wh3Var.a();
            return;
        }
        if (!Objects.equals(!wccVar2.p() ? wccVar2.m(wccVar2.g(fd7Var2.a, tccVar).c, vccVar, 0L).a : null, vccVar.a) || z) {
            wh3Var.d = -9223372036854775807L;
            wh3Var.a();
        }
    }

    public final void D(int i) {
        he4 he4Var = this.c0;
        nw8 nw8Var = this.b0;
        boolean z = he4Var.a | (he4Var.b != nw8Var);
        he4Var.a = z;
        he4Var.b = nw8Var;
        if (z) {
            if (!nw8Var.a.p()) {
                nw8 nw8Var2 = this.b0;
                boolean z2 = nw8Var2.a.b(nw8Var2.b.a) != -1;
                Locale locale = Locale.US;
                nw8 nw8Var3 = this.b0;
                alf.p(String.format(locale, "periodUid %s not found in timeline %s with size %d triggered by msg %d", nw8Var3.b.a, nw8Var3.a.getClass().getName(), Integer.valueOf(this.b0.a.o()), Integer.valueOf(i)), z2);
            }
            he4 he4Var2 = this.c0;
            ae4 ae4Var = this.J.b;
            ae4Var.j.f(new j34(ae4Var, he4Var2, (byte) 10));
            this.c0 = new he4(this.b0);
        }
    }

    public final void D0(boolean z, boolean z2) {
        long j;
        this.g0 = z;
        if (!z || z2) {
            j = -9223372036854775807L;
        } else {
            this.I.getClass();
            j = SystemClock.elapsedRealtime();
        }
        this.h0 = j;
    }

    public final void E(int i) {
        hs9 hs9Var = this.a[i];
        try {
            k77 k77Var = this.K.i;
            k77Var.getClass();
            qj0 d = hs9Var.d(k77Var);
            d.getClass();
            cba cbaVar = d.r;
            cbaVar.getClass();
            cbaVar.g();
        } catch (IOException | RuntimeException e) {
            byte b = hs9Var.a.b;
            if (b != 3 && b != 5) {
                throw e;
            }
            dy6 dy6Var = this.K.i.o;
            j3e.e("ExoPlayerImplInternal", "Disabling track due to error: ".concat(ix4.d(((ne4[]) dy6Var.d)[i].n())), e);
            dy6 dy6Var2 = new dy6((gs9[]) ((gs9[]) dy6Var.c).clone(), (ne4[]) ((ne4[]) dy6Var.d).clone(), (cnc) dy6Var.e, (y35) dy6Var.f);
            ((gs9[]) dy6Var2.c)[i] = null;
            ((ne4[]) dy6Var2.d)[i] = null;
            f(i);
            k77 k77Var2 = this.K.i;
            k77Var2.a(dy6Var2, this.b0.s, false, new boolean[k77Var2.j.length]);
        }
    }

    public final void F(int i, boolean z) {
        boolean[] zArr = this.c;
        if (zArr[i] != z) {
            zArr[i] = z;
            this.R.f(new be4((Object) this, i, z, (byte) 0));
        }
    }

    public final void G() {
        t(this.L.b(), true);
    }

    public final void H(ge4 ge4Var) {
        wcc b;
        this.c0.a(1);
        int i = ge4Var.a;
        int i2 = ge4Var.b;
        int i3 = ge4Var.c;
        k3b k3bVar = ge4Var.d;
        sd7 sd7Var = this.L;
        ArrayList arrayList = sd7Var.c;
        alf.f(i >= 0 && i <= i2 && i2 <= arrayList.size() && i3 >= 0);
        sd7Var.k = k3bVar;
        if (i == i2 || i == i3) {
            b = sd7Var.b();
        } else {
            int min = Math.min(i, i3);
            int max = Math.max(((i2 - i) + i3) - 1, i2 - 1);
            int i4 = ((rd7) arrayList.get(min)).d;
            ayc.W(i, i2, i3, arrayList);
            while (min <= max) {
                rd7 rd7Var = (rd7) arrayList.get(min);
                rd7Var.d = i4;
                i4 += rd7Var.a.o.e.o();
                min++;
            }
            b = sd7Var.b();
        }
        t(b, false);
    }

    public final void I() {
        this.c0.a(1);
        N(false, false, false, true);
        yh3 yh3Var = this.f;
        ConcurrentHashMap concurrentHashMap = yh3Var.p;
        long id = Thread.currentThread().getId();
        long j = yh3Var.q;
        alf.p("Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper).", j == -1 || j == id);
        yh3Var.q = id;
        jx8 jx8Var = this.O;
        xh3 xh3Var = (xh3) concurrentHashMap.get(jx8Var);
        if (xh3Var == null) {
            xh3 xh3Var2 = new xh3();
            xh3Var2.a = 1;
            concurrentHashMap.put(jx8Var, xh3Var2);
        } else {
            xh3Var.a++;
        }
        xh3 xh3Var3 = (xh3) concurrentHashMap.get(jx8Var);
        xh3Var3.getClass();
        Integer num = (Integer) yh3Var.o.get(jx8Var.a);
        int intValue = (num == null || num.intValue() == -1) ? yh3Var.l : num.intValue();
        if (intValue == -1) {
            intValue = 13107200;
        }
        xh3Var3.c = intValue;
        xh3Var3.b = false;
        o0(this.b0.a.p() ? 4 : 2);
        nw8 nw8Var = this.b0;
        boolean z = nw8Var.l;
        A0(this.T.c(nw8Var.e, z), nw8Var.n, nw8Var.m, z);
        sd7 sd7Var = this.L;
        ArrayList arrayList = sd7Var.c;
        alf.q(!sd7Var.l);
        for (int i = 0; i < arrayList.size(); i++) {
            rd7 rd7Var = (rd7) arrayList.get(i);
            sd7Var.e(rd7Var);
            sd7Var.h.add(rd7Var);
        }
        sd7Var.l = true;
        this.h.j(2);
    }

    public final void J(nw2 nw2Var) {
        x7b x7bVar;
        try {
            N(true, false, true, false);
            K();
            yh3 yh3Var = this.f;
            jx8 jx8Var = this.O;
            ConcurrentHashMap concurrentHashMap = yh3Var.p;
            xh3 xh3Var = (xh3) concurrentHashMap.get(jx8Var);
            if (xh3Var != null) {
                int i = xh3Var.a - 1;
                xh3Var.a = i;
                if (i == 0) {
                    concurrentHashMap.remove(jx8Var);
                    yh3Var.d();
                }
            }
            if (yh3Var.p.isEmpty()) {
                yh3Var.q = -1L;
            }
            p20 p20Var = this.T;
            p20Var.c = null;
            p20Var.a();
            p20Var.b(0);
            kj3 kj3Var = this.d;
            if (kj3Var.h != null) {
                alf.p("DefaultTrackSelector is accessed on the wrong thread.", Thread.currentThread().equals(kj3Var.h));
            }
            if (Build.VERSION.SDK_INT >= 32 && (x7bVar = kj3Var.i) != null) {
                x7bVar.e();
                kj3Var.i = null;
            }
            kj3Var.a = null;
            kj3Var.b = null;
            o0(1);
        } finally {
            this.h.h();
            this.n.r();
            nw2Var.e();
        }
    }

    public final void K() {
        for (int i = 0; i < this.a.length; i++) {
            qj0 qj0Var = this.b[i];
            synchronized (qj0Var.a) {
                qj0Var.M = null;
            }
            hs9 hs9Var = this.a[i];
            qj0 qj0Var2 = hs9Var.a;
            alf.q(qj0Var2.n == 0);
            qj0Var2.t();
            hs9Var.e = false;
            qj0 qj0Var3 = hs9Var.c;
            if (qj0Var3 != null) {
                alf.q(qj0Var3.n == 0);
                qj0Var3.t();
                hs9Var.f = false;
            }
        }
    }

    public final void L(int i, int i2, k3b k3bVar) {
        this.c0.a(1);
        sd7 sd7Var = this.L;
        sd7Var.getClass();
        alf.f(i >= 0 && i <= i2 && i2 <= sd7Var.c.size());
        sd7Var.k = k3bVar;
        sd7Var.f(i, i2);
        t(sd7Var.b(), false);
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0189 A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void M() {
        int i;
        int i2;
        boolean z;
        float f = this.y.j().a;
        m77 m77Var = this.K;
        k77 k77Var = m77Var.i;
        k77 f2 = m77Var.f();
        dy6 dy6Var = null;
        k77 k77Var2 = k77Var;
        boolean z2 = true;
        while (k77Var2 != null && k77Var2.e) {
            nw8 nw8Var = this.b0;
            dy6 j = k77Var2.j(f, nw8Var.a, nw8Var.l);
            dy6 dy6Var2 = k77Var2 == this.K.i ? j : dy6Var;
            dy6 dy6Var3 = k77Var2.o;
            ne4[] ne4VarArr = (ne4[]) j.d;
            boolean z3 = false;
            if (((ne4[]) dy6Var3.d).length == ne4VarArr.length) {
                int i3 = 0;
                while (i3 < ne4VarArr.length) {
                    if (j.q(dy6Var3, i3)) {
                        i3++;
                        dy6Var2 = dy6Var2;
                        j = j;
                    }
                }
                dy6 dy6Var4 = dy6Var2;
                if (k77Var2 == f2) {
                    z2 = false;
                }
                k77Var2 = k77Var2.m;
                dy6Var = dy6Var4;
            }
            m77 m77Var2 = this.K;
            if (z2) {
                k77 k77Var3 = m77Var2.i;
                boolean z4 = (m77Var2.s(k77Var3) & 1) != 0;
                boolean[] zArr = new boolean[this.a.length];
                dy6Var2.getClass();
                long a = k77Var3.a(dy6Var2, this.b0.s, z4, zArr);
                nw8 nw8Var2 = this.b0;
                if (nw8Var2.e == 4 || a == nw8Var2.s) {
                    z = false;
                } else {
                    z = false;
                    z3 = true;
                }
                nw8 nw8Var3 = this.b0;
                boolean z5 = z;
                i = 4;
                this.b0 = w(nw8Var3.b, a, nw8Var3.c, nw8Var3.d, z3, 5);
                if (z3) {
                    P(a, true);
                }
                e();
                boolean[] zArr2 = new boolean[this.a.length];
                int i4 = z5;
                while (true) {
                    hs9[] hs9VarArr = this.a;
                    if (i4 >= hs9VarArr.length) {
                        break;
                    }
                    int c = hs9VarArr[i4].c();
                    zArr2[i4] = this.a[i4].j();
                    hs9 hs9Var = this.a[i4];
                    cba cbaVar = k77Var3.c[i4];
                    zh3 zh3Var = this.y;
                    long j2 = this.q0;
                    boolean z6 = zArr[i4];
                    qj0 qj0Var = hs9Var.a;
                    if (hs9.k(qj0Var)) {
                        if (cbaVar != qj0Var.r) {
                            hs9Var.a(qj0Var, zh3Var);
                        } else if (z6) {
                            qj0Var.D(j2, z5, true);
                        }
                    }
                    qj0 qj0Var2 = hs9Var.c;
                    if (qj0Var2 != null && hs9.k(qj0Var2)) {
                        if (cbaVar != qj0Var2.r) {
                            hs9Var.a(qj0Var2, zh3Var);
                        } else if (z6) {
                            qj0Var2.D(j2, z5, true);
                        }
                    }
                    if (c - this.a[i4].c() > 0) {
                        F(i4, z5);
                    }
                    this.o0 -= c - this.a[i4].c();
                    i4++;
                }
                i(this.q0, zArr2);
                a0(k77Var3);
            } else {
                i = 4;
                m77Var2.s(k77Var2);
                if (k77Var2.e) {
                    long max = Math.max(k77Var2.g.b, this.q0 - k77Var2.p);
                    if (this.S) {
                        int i5 = 0;
                        while (true) {
                            hs9[] hs9VarArr2 = this.a;
                            if (i5 < hs9VarArr2.length) {
                                if (this.K.k[i5] == k77Var2 && hs9VarArr2[i5].h(k77Var2)) {
                                    e();
                                    break;
                                }
                                i5++;
                            } else {
                                break;
                            }
                        }
                    }
                    i2 = 4;
                    k77Var2.a(j, max, false, new boolean[k77Var2.j.length]);
                    s(true);
                    if (this.b0.e == i2) {
                        B();
                        B0();
                        this.h.j(2);
                        return;
                    }
                    return;
                }
            }
            i2 = i;
            s(true);
            if (this.b0.e == i2) {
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
    public final void N(boolean z, boolean z2, boolean z3, boolean z4) {
        long j;
        long j2;
        long j3;
        boolean z5;
        wcc wccVar;
        wcc wccVar2;
        fd7 fd7Var;
        smc smcVar;
        dy6 dy6Var;
        List list;
        this.h.i(2);
        this.Y = false;
        if (this.Z != null) {
            this.c0.a(1);
            this.Z = null;
        }
        this.u0 = null;
        D0(false, true);
        zh3 zh3Var = this.y;
        zh3Var.b = false;
        nj2 nj2Var = (nj2) zh3Var.c;
        if (nj2Var.c) {
            nj2Var.a(nj2Var.p());
            nj2Var.c = false;
        }
        this.q0 = 1000000000000L;
        for (int i = 0; i < this.a.length; i++) {
            try {
                f(i);
            } catch (RuntimeException | jd4 e) {
                j3e.e("ExoPlayerImplInternal", "Disable failed.", e);
            }
        }
        this.x0 = -9223372036854775807L;
        if (z) {
            for (hs9 hs9Var : this.a) {
                try {
                    hs9Var.n();
                } catch (RuntimeException e2) {
                    j3e.e("ExoPlayerImplInternal", "Reset failed.", e2);
                }
            }
        }
        this.o0 = 0;
        nw8 nw8Var = this.b0;
        fd7 fd7Var2 = nw8Var.b;
        long j4 = nw8Var.s;
        if (!this.b0.b.c()) {
            nw8 nw8Var2 = this.b0;
            tcc tccVar = this.w;
            fd7 fd7Var3 = nw8Var2.b;
            wcc wccVar3 = nw8Var2.a;
            if (!wccVar3.p() && !wccVar3.g(fd7Var3.a, tccVar).f) {
                j = this.b0.s;
                if (z2) {
                    j2 = j4;
                    j3 = j;
                    z5 = false;
                } else {
                    this.p0 = null;
                    Pair k = k(this.b0.a);
                    fd7Var2 = (fd7) k.first;
                    long longValue = ((Long) k.second).longValue();
                    z5 = fd7Var2.equals(this.b0.b) ? false : true;
                    j2 = longValue;
                    j3 = -9223372036854775807L;
                }
                this.K.b();
                this.i0 = false;
                wccVar = this.b0.a;
                if (z3 || !(wccVar instanceof sx8)) {
                    wccVar2 = wccVar;
                } else {
                    sx8 sx8Var = (sx8) wccVar;
                    k3b k3bVar = this.L.k;
                    wcc[] wccVarArr = sx8Var.k;
                    wcc[] wccVarArr2 = new wcc[wccVarArr.length];
                    for (int i2 = 0; i2 < wccVarArr.length; i2++) {
                        wccVarArr2[i2] = new rx8(wccVarArr[i2]);
                    }
                    wccVar2 = new sx8(wccVarArr2, sx8Var.l, k3bVar);
                    if (fd7Var2.b != -1) {
                        wccVar2.g(fd7Var2.a, this.w);
                        int i3 = this.w.c;
                        vcc vccVar = this.s;
                        wccVar2.m(i3, vccVar, 0L);
                        if (vccVar.a()) {
                            fd7Var = new fd7(fd7Var2.d, fd7Var2.a);
                            nw8 nw8Var3 = this.b0;
                            int i4 = nw8Var3.e;
                            jd4 jd4Var = z4 ? null : nw8Var3.f;
                            if (z5) {
                                smcVar = smc.d;
                                dy6Var = this.e;
                                bw4 bw4Var = b16.b;
                                list = zq9.e;
                            } else {
                                smcVar = nw8Var3.h;
                                dy6Var = nw8Var3.i;
                                list = nw8Var3.j;
                            }
                            this.b0 = new nw8(wccVar2, fd7Var, j3, j2, i4, jd4Var, false, smcVar, dy6Var, list, fd7Var, nw8Var3.l, nw8Var3.m, nw8Var3.n, nw8Var3.o, j2, 0L, j2, 0L, false);
                            if (z3) {
                                m77 m77Var = this.K;
                                if (!m77Var.q.isEmpty()) {
                                    ArrayList arrayList = new ArrayList();
                                    for (int i5 = 0; i5 < m77Var.q.size(); i5++) {
                                        ((k77) m77Var.q.get(i5)).i();
                                    }
                                    m77Var.q = arrayList;
                                    m77Var.m = null;
                                    m77Var.p();
                                }
                                sd7 sd7Var = this.L;
                                HashMap hashMap = sd7Var.g;
                                for (qd7 qd7Var : hashMap.values()) {
                                    try {
                                        qd7Var.a.p(qd7Var.b);
                                    } catch (RuntimeException e3) {
                                        j3e.e("MediaSourceList", "Failed to release child source.", e3);
                                    }
                                    nj0 nj0Var = qd7Var.a;
                                    pd7 pd7Var = qd7Var.c;
                                    nj0Var.s(pd7Var);
                                    qd7Var.a.r(pd7Var);
                                }
                                hashMap.clear();
                                sd7Var.h.clear();
                                sd7Var.l = false;
                                return;
                            }
                            return;
                        }
                    }
                }
                fd7Var = fd7Var2;
                nw8 nw8Var32 = this.b0;
                int i42 = nw8Var32.e;
                if (z4) {
                }
                if (z5) {
                }
                this.b0 = new nw8(wccVar2, fd7Var, j3, j2, i42, jd4Var, false, smcVar, dy6Var, list, fd7Var, nw8Var32.l, nw8Var32.m, nw8Var32.n, nw8Var32.o, j2, 0L, j2, 0L, false);
                if (z3) {
                }
            }
        }
        j = this.b0.c;
        if (z2) {
        }
        this.K.b();
        this.i0 = false;
        wccVar = this.b0.a;
        if (z3) {
        }
        wccVar2 = wccVar;
        fd7Var = fd7Var2;
        nw8 nw8Var322 = this.b0;
        int i422 = nw8Var322.e;
        if (z4) {
        }
        if (z5) {
        }
        this.b0 = new nw8(wccVar2, fd7Var, j3, j2, i422, jd4Var, false, smcVar, dy6Var, list, fd7Var, nw8Var322.l, nw8Var322.m, nw8Var322.n, nw8Var322.o, j2, 0L, j2, 0L, false);
        if (z3) {
        }
    }

    public final void O() {
        k77 k77Var = this.K.i;
        this.f0 = k77Var != null && k77Var.g.h && this.e0;
    }

    public final void P(long j, boolean z) {
        k77 k77Var = this.K.i;
        long j2 = j + (k77Var == null ? 1000000000000L : k77Var.p);
        this.q0 = j2;
        ((nj2) this.y.c).a(j2);
        for (hs9 hs9Var : this.a) {
            long j3 = this.q0;
            qj0 d = hs9Var.d(k77Var);
            if (d != null) {
                d.D(j3, false, z);
            }
        }
        for (k77 k77Var2 = r0.i; k77Var2 != null; k77Var2 = k77Var2.m) {
            for (ne4 ne4Var : (ne4[]) k77Var2.o.d) {
                if (ne4Var != null) {
                    ne4Var.s();
                }
            }
        }
    }

    public final void Q(wcc wccVar, wcc wccVar2) {
        if (wccVar.p() && wccVar2.p()) {
            return;
        }
        ArrayList arrayList = this.H;
        int size = arrayList.size() - 1;
        if (size < 0) {
            Collections.sort(arrayList);
        } else {
            ax2.u(arrayList.get(size));
            throw null;
        }
    }

    @Override // yqa
    public final void R(zqa zqaVar) {
        this.h.c(9, (j77) zqaVar).b();
    }

    public final void U(long j) {
        boolean z = this.P;
        long j2 = A0;
        if (!z) {
            if (!this.X) {
                if (this.b0.e != 3 || s0()) {
                    r2 = j2;
                }
                this.h.a.sendEmptyMessageAtTime(2, j + r2);
            }
            this.W.getClass();
        }
        r2 = this.b0.e != 3 ? j2 : 1000L;
        for (hs9 hs9Var : this.a) {
            long j3 = this.q0;
            long j4 = this.r0;
            qj0 qj0Var = hs9Var.c;
            qj0 qj0Var2 = hs9Var.a;
            long g = hs9.k(qj0Var2) ? qj0Var2.g(j3, j4) : Long.MAX_VALUE;
            if (qj0Var != null && qj0Var.n != 0) {
                g = Math.min(g, qj0Var.g(j3, j4));
            }
            r2 = Math.min(r2, ayc.n0(g));
        }
        if (this.b0.m()) {
            k77 k77Var = this.K.i;
            if ((k77Var != null ? k77Var.m : null) != null) {
                if ((ayc.X(r2) * this.b0.o.a) + this.q0 >= r1.e()) {
                    r2 = Math.min(r2, j2);
                }
            }
        }
        this.h.a.sendEmptyMessageAtTime(2, j + r2);
    }

    public final void V(boolean z) {
        fd7 fd7Var = this.K.i.g.a;
        long X = X(fd7Var, this.b0.s, true, false);
        if (X != this.b0.s) {
            nw8 nw8Var = this.b0;
            this.b0 = w(fd7Var, X, nw8Var.c, nw8Var.d, z, 5);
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
    public final void W(je4 je4Var) {
        fd7 u;
        boolean z;
        long j;
        long j2;
        boolean z2;
        fd7 fd7Var;
        long j3;
        long j4;
        long j5;
        long j6;
        nw8 nw8Var;
        int i;
        long j7;
        int i2;
        long j8;
        fd7 fd7Var2;
        long j9;
        long X;
        nw8 nw8Var2;
        fd7 fd7Var3;
        wcc wccVar;
        long j10;
        ke4 ke4Var = this;
        if (ke4Var.Y) {
            if (ke4Var.Z != null) {
                ke4Var.a0++;
                ke4Var.c0.a(1);
            }
            ke4Var.Z = je4Var;
            return;
        }
        ke4Var.c0.a(1);
        Pair S = S(ke4Var.b0.a, je4Var, true, ke4Var.j0, ke4Var.k0, ke4Var.s, ke4Var.w);
        if (S == null) {
            Pair k = ke4Var.k(ke4Var.b0.a);
            u = (fd7) k.first;
            j2 = ((Long) k.second).longValue();
            z = !ke4Var.b0.a.p();
            j = -9223372036854775807L;
        } else {
            Object obj = S.first;
            long longValue = ((Long) S.second).longValue();
            long j11 = je4Var.c == -9223372036854775807L ? -9223372036854775807L : longValue;
            m77 m77Var = ke4Var.K;
            nw8 nw8Var3 = ke4Var.b0;
            u = m77Var.u(nw8Var3, nw8Var3.a, obj, longValue, true, false);
            if (u.c()) {
                ke4Var.b0.a.g(u.a, ke4Var.w);
                if (ke4Var.w.e(u.b) == u.c) {
                    ke4Var.w.getClass();
                    ha haVar = ha.c;
                }
                ke4Var.w.getClass();
                ha.c.a(u.b).getClass();
                z = true;
                j = Math.max(j11, 0L);
                j2 = 0;
            } else {
                z = je4Var.c == -9223372036854775807L;
                j = j11;
                j2 = longValue;
            }
        }
        try {
            try {
                if (ke4Var.b0.a.p()) {
                    ke4Var.p0 = je4Var;
                } else {
                    nw8 nw8Var4 = ke4Var.b0;
                    if (S == null) {
                        if (nw8Var4.e != 1) {
                            ke4Var.o0(4);
                        }
                        ke4Var.N(false, true, false, true);
                    } else {
                        try {
                            if (u.equals(nw8Var4.b)) {
                                try {
                                    k77 k77Var = ke4Var.K.i;
                                    if (k77Var == null || !k77Var.e || j2 == 0) {
                                        j6 = j2;
                                    } else {
                                        jz6 jz6Var = k77Var.a;
                                        long j12 = ke4Var.s.l;
                                        if (ke4Var.X && j12 != -9223372036854775807L) {
                                            ke4Var.W.getClass();
                                        }
                                        j6 = jz6Var.i(j2, ke4Var.V);
                                    }
                                    if (ayc.n0(j6) == ayc.n0(ke4Var.b0.s) && ((i = (nw8Var = ke4Var.b0).e) == 2 || i == 3)) {
                                        j7 = nw8Var.s;
                                        i2 = 2;
                                        j8 = j7;
                                        z2 = z;
                                        fd7Var2 = u;
                                        j9 = j;
                                        ke4Var.b0 = ke4Var.w(fd7Var2, j7, j9, j8, z2, i2);
                                    }
                                    z2 = z;
                                    fd7Var = u;
                                    j5 = j;
                                } catch (Throwable th) {
                                    th = th;
                                    z2 = z;
                                    fd7Var = u;
                                    j5 = j;
                                    j3 = j5;
                                    j4 = j2;
                                    ke4Var.b0 = ke4Var.w(fd7Var, j4, j3, j4, z2, 2);
                                    throw th;
                                }
                            } else {
                                z2 = z;
                                fd7Var = u;
                                j5 = j;
                                j6 = j2;
                            }
                            ke4Var.C0(wccVar, fd7Var3, wccVar, nw8Var2.b, j10, true);
                            fd7Var2 = fd7Var3;
                            j9 = j10;
                            j7 = X;
                            i2 = 2;
                            j8 = j7;
                            ke4Var = this;
                            ke4Var.b0 = ke4Var.w(fd7Var2, j7, j9, j8, z2, i2);
                        } catch (Throwable th2) {
                            th = th2;
                            fd7Var = fd7Var3;
                            j3 = j10;
                            j4 = X;
                            ke4Var.b0 = ke4Var.w(fd7Var, j4, j3, j4, z2, 2);
                            throw th;
                        }
                        X = ke4Var.X(fd7Var, j6, ke4Var.y(), ke4Var.b0.e == 4);
                        z2 |= j2 != X;
                        nw8Var2 = ke4Var.b0;
                        fd7Var3 = fd7Var;
                        wccVar = nw8Var2.a;
                        j10 = j5;
                    }
                }
                z2 = z;
                fd7Var2 = u;
                j7 = j2;
                j9 = j;
                i2 = 2;
                j8 = j7;
                ke4Var = this;
                ke4Var.b0 = ke4Var.w(fd7Var2, j7, j9, j8, z2, i2);
            } catch (Throwable th3) {
                th = th3;
                z2 = z;
                fd7Var = u;
                j4 = j2;
                j3 = j;
            }
        } catch (Throwable th4) {
            th = th4;
            z2 = z;
            fd7Var = u;
            j3 = j;
        }
    }

    public final long X(fd7 fd7Var, long j, boolean z, boolean z2) {
        m77 m77Var;
        byte b;
        w0();
        boolean z3 = true;
        D0(false, true);
        if (z2 || this.b0.e == 3) {
            o0(2);
        }
        k77 k77Var = this.K.i;
        k77 k77Var2 = k77Var;
        while (k77Var2 != null && !fd7Var.equals(k77Var2.g.a)) {
            k77Var2 = k77Var2.m;
        }
        if (z || k77Var != k77Var2 || (k77Var2 != null && k77Var2.p + j < 0)) {
            for (int i = 0; i < this.a.length; i++) {
                f(i);
            }
            this.x0 = -9223372036854775807L;
            if (k77Var2 != null) {
                while (true) {
                    m77Var = this.K;
                    if (m77Var.i == k77Var2) {
                        break;
                    }
                    m77Var.a();
                }
                m77Var.s(k77Var2);
                k77Var2.p = 1000000000000L;
                alf.q(!y());
                i(this.K.d().e(), new boolean[this.a.length]);
                a0(k77Var2);
            }
        }
        e();
        if (this.X) {
            for (hs9 hs9Var : this.a) {
                if (hs9Var.j() && ((b = hs9Var.a.b) == 2 || b == 4)) {
                    this.Y = true;
                    break;
                }
            }
        }
        m77 m77Var2 = this.K;
        if (k77Var2 != null) {
            m77Var2.s(k77Var2);
            if (!k77Var2.e) {
                k77Var2.g = k77Var2.g.b(j, -9223372036854775807L);
            } else if (k77Var2.f) {
                if (this.X) {
                    this.W.getClass();
                    if (!this.b0.a.p() && k77Var2.g.a.equals(this.b0.b)) {
                        long j2 = k77Var2.p + j;
                        boolean z4 = true;
                        for (hs9 hs9Var2 : this.a) {
                            if (hs9Var2.j()) {
                                qj0 d = hs9Var2.d(k77Var2);
                                z4 &= d != null && d.I(j2);
                            }
                        }
                        if (z4) {
                            jz6 jz6Var = k77Var2.a;
                            long j3 = this.b0.s;
                            jha jhaVar = jha.e;
                            if (jz6Var.i(j3, jhaVar) == k77Var2.a.i(j, jhaVar)) {
                                z3 = false;
                            }
                        }
                    }
                }
                j = k77Var2.a.m(j);
                k77Var2.a.n(j - this.x);
            }
            P(j, z3);
            B();
        } else {
            m77Var2.b();
            P(j, true);
        }
        s(false);
        this.h.j(2);
        return j;
    }

    public final void Y(nx8 nx8Var) {
        nx8Var.getClass();
        h1c h1cVar = this.h;
        if (nx8Var.e != this.r) {
            h1cVar.c(15, nx8Var).b();
            return;
        }
        synchronized (nx8Var) {
        }
        try {
            nx8Var.a.d(nx8Var.c, nx8Var.d);
            nx8Var.a(true);
            int i = this.b0.e;
            if (i == 3 || i == 2) {
                h1cVar.j(2);
            }
        } catch (Throwable th) {
            nx8Var.a(true);
            throw th;
        }
    }

    public final void Z(nx8 nx8Var) {
        Looper looper = nx8Var.e;
        if (looper.getThread().isAlive()) {
            this.I.a(looper, null).f(new j24(this, nx8Var));
        } else {
            j3e.g("TAG", "Trying to send message on a dead thread.");
            nx8Var.a(false);
        }
    }

    @Override // u0d
    public final void a(long j, long j2, ix4 ix4Var, MediaFormat mediaFormat) {
        if (this.Y) {
            this.h.a(37).b();
        }
    }

    public final void a0(k77 k77Var) {
        for (int i = 0; i < this.a.length; i++) {
            k77Var.h[i] = true;
        }
    }

    public final void b(fe4 fe4Var, int i) {
        this.c0.a(1);
        sd7 sd7Var = this.L;
        if (i == -1) {
            i = sd7Var.c.size();
        }
        t(sd7Var.a(i, fe4Var.a, fe4Var.b), false);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0057, code lost:
    
        if (r7.a == 1) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b0(e20 e20Var, boolean z) {
        byte b;
        x7b x7bVar;
        ke4 ke4Var;
        kj3 kj3Var = this.d;
        if (!kj3Var.j.equals(e20Var)) {
            kj3Var.j = e20Var;
            if (kj3Var.g.A0 && Build.VERSION.SDK_INT >= 32 && (x7bVar = kj3Var.i) != null && x7bVar.b && (ke4Var = kj3Var.a) != null) {
                ke4Var.h.c(10, null).b();
            }
        }
        if (!z) {
            e20Var = null;
        }
        p20 p20Var = this.T;
        if (!Objects.equals(p20Var.d, e20Var)) {
            p20Var.d = e20Var;
            if (e20Var != null) {
                int i = e20Var.c;
                b = 3;
                switch (i) {
                    case 0:
                        j3e.g("AudioFocusManager", "Specify a proper usage in the audio attributes for audio focus handling. Using AUDIOFOCUS_GAIN by default.");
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
                        j19.q(i, "Unidentified audio usage: ", "AudioFocusManager");
                        break;
                    case 16:
                        b = 4;
                        break;
                }
                p20Var.f = b;
                alf.e("Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.", b != 1 || b == 0);
            }
            b = 0;
            p20Var.f = b;
            alf.e("Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.", b != 1 || b == 0);
        }
        nw8 nw8Var = this.b0;
        boolean z2 = nw8Var.l;
        A0(p20Var.c(nw8Var.e, z2), nw8Var.n, nw8Var.m, z2);
    }

    public final void c() {
        for (hs9 hs9Var : this.a) {
            jda jdaVar = this.X ? this.W : null;
            hs9Var.a.d(18, jdaVar);
            qj0 qj0Var = hs9Var.c;
            if (qj0Var != null) {
                qj0Var.d(18, jdaVar);
            }
        }
    }

    public final void c0(int i) {
        for (hs9 hs9Var : this.a) {
            qj0 qj0Var = hs9Var.a;
            byte b = qj0Var.b;
            if (b == 1 || b == 2) {
                qj0Var.d(10, Integer.valueOf(i));
                qj0 qj0Var2 = hs9Var.c;
                if (qj0Var2 != null) {
                    qj0Var2.d(10, Integer.valueOf(i));
                }
            }
        }
    }

    public final boolean d() {
        if (this.S) {
            for (hs9 hs9Var : this.a) {
                if (hs9Var.g()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void d0(boolean z, nw2 nw2Var) {
        if (this.l0 != z) {
            this.l0 = z;
            if (!z) {
                for (hs9 hs9Var : this.a) {
                    hs9Var.n();
                }
            }
        }
        if (nw2Var != null) {
            nw2Var.e();
        }
    }

    public final void e() {
        qj0 qj0Var;
        if (this.S && d()) {
            for (hs9 hs9Var : this.a) {
                int c = hs9Var.c();
                zh3 zh3Var = this.y;
                if (hs9Var.g()) {
                    byte b = hs9Var.d;
                    byte b2 = 1;
                    boolean z = b == 5 || b == 2;
                    if (b != 5 && b != 3) {
                        b2 = 0;
                    }
                    if (z) {
                        try {
                            qj0Var = hs9Var.a;
                        } catch (RuntimeException e) {
                            j3e.e("RendererHolder", "Disable prewarming failed.", e);
                        }
                    } else {
                        qj0Var = hs9Var.c;
                        qj0Var.getClass();
                    }
                    hs9Var.a(qj0Var, zh3Var);
                    try {
                        hs9Var.l(z);
                    } catch (RuntimeException e2) {
                        j3e.e("RendererHolder", "Reset prewarming failed.", e2);
                    }
                    hs9Var.d = b2;
                }
                this.o0 -= c - hs9Var.c();
            }
            this.x0 = -9223372036854775807L;
        }
    }

    public final void e0(de4 de4Var) {
        for (hs9 hs9Var : this.a) {
            qj0 qj0Var = hs9Var.a;
            if (qj0Var.b == 4) {
                qj0Var.d(23, de4Var);
                qj0 qj0Var2 = hs9Var.c;
                if (qj0Var2 != null) {
                    qj0Var2.d(23, de4Var);
                }
            }
        }
    }

    public final void f(int i) {
        hs9[] hs9VarArr = this.a;
        int c = hs9VarArr[i].c();
        hs9 hs9Var = hs9VarArr[i];
        qj0 qj0Var = hs9Var.a;
        zh3 zh3Var = this.y;
        hs9Var.a(qj0Var, zh3Var);
        qj0 qj0Var2 = hs9Var.c;
        if (qj0Var2 != null) {
            byte b = hs9Var.d;
            boolean z = true;
            if (b != 5 && b != 1 && b != 3) {
                z = false;
            }
            hs9Var.a(qj0Var2, zh3Var);
            hs9Var.l(false);
            if (z) {
                qj0 qj0Var3 = hs9Var.a;
                qj0Var2.getClass();
                qj0Var2.d(17, qj0Var3);
            }
        }
        hs9Var.d = (byte) 0;
        F(i, false);
        this.o0 -= c;
    }

    public final void f0(fe4 fe4Var) {
        this.c0.a(1);
        int i = fe4Var.c;
        k3b k3bVar = fe4Var.b;
        ArrayList arrayList = fe4Var.a;
        if (i != -1) {
            this.p0 = new je4(new sx8(arrayList, k3bVar), fe4Var.c, fe4Var.d);
        }
        sd7 sd7Var = this.L;
        ArrayList arrayList2 = sd7Var.c;
        sd7Var.f(0, arrayList2.size());
        t(sd7Var.a(arrayList2.size(), arrayList, k3bVar), false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:489:0x088a, code lost:
    
        if (r4 >= r5.c) goto L468;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x02f9, code lost:
    
        if (((long) ((r4.e() - r30.q0) / r30.y.j().a)) <= r18) goto L151;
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
    public final void g() {
        long j;
        int i;
        boolean z;
        boolean z2;
        long j2;
        boolean z3;
        nw8 nw8Var;
        long j3;
        boolean z4;
        boolean z5;
        long j4;
        boolean z6;
        boolean z7;
        nw8 nw8Var2;
        int i2;
        byte b;
        long j5;
        l77 e;
        k77 k77Var;
        long j6;
        int i3;
        k77 d;
        k77 d2;
        byte b2;
        hs9[] hs9VarArr;
        m77 m77Var;
        boolean z8;
        k77 k77Var2;
        k77 k77Var3;
        int i4;
        k77 a;
        boolean z9;
        byte b3;
        int i5;
        int i6;
        int i7;
        boolean z10;
        k77[] k77VarArr;
        byte b4;
        k77 k77Var4;
        byte b5;
        byte b6;
        k77 c;
        k77 k77Var5;
        boolean z11;
        dy6 dy6Var;
        long j7;
        boolean z12;
        this.I.getClass();
        long uptimeMillis = SystemClock.uptimeMillis();
        this.h.i(2);
        nw8 nw8Var3 = this.b0;
        int i8 = nw8Var3.e;
        if (i8 == 1 || i8 == 4) {
            return;
        }
        int i9 = 0;
        if (nw8Var3.a.p() || !this.L.l) {
            j = uptimeMillis;
            i = 5;
        } else {
            this.K.r(this.q0);
            m77 m77Var2 = this.K;
            k77 k77Var6 = m77Var2.l;
            if (k77Var6 == null || (!k77Var6.g.i && k77Var6.g() && m77Var2.l.g.e != -9223372036854775807L && m77Var2.n < 100)) {
                m77 m77Var3 = this.K;
                long j8 = this.q0;
                nw8 nw8Var4 = this.b0;
                j5 = -9223372036854775807L;
                k77 k77Var7 = m77Var3.l;
                if (k77Var7 == null) {
                    j = uptimeMillis;
                    e = m77Var3.h(nw8Var4.a, nw8Var4.b, nw8Var4.c, nw8Var4.s, -9223372036854775807L);
                } else {
                    j = uptimeMillis;
                    e = m77Var3.e(nw8Var4.a, k77Var7, j8);
                }
                if (e != null) {
                    m77 m77Var4 = this.K;
                    k77 k77Var8 = m77Var4.l;
                    long j9 = k77Var8 == null ? 1000000000000L : (k77Var8.p + k77Var8.g.e) - e.b;
                    int i10 = 0;
                    while (true) {
                        if (i10 >= m77Var4.q.size()) {
                            k77Var = null;
                            break;
                        }
                        l77 l77Var = ((k77) m77Var4.q.get(i10)).g;
                        long j10 = l77Var.e;
                        long j11 = e.e;
                        if ((j10 == -9223372036854775807L || j10 == j11) && l77Var.b == e.b && l77Var.a.equals(e.a)) {
                            k77Var = (k77) m77Var4.q.remove(i10);
                            break;
                        }
                        i10++;
                    }
                    if (k77Var == null) {
                        ke4 ke4Var = (ke4) m77Var4.e.b;
                        qj0[] qj0VarArr = ke4Var.b;
                        kj3 kj3Var = ke4Var.d;
                        yh3 yh3Var = ke4Var.f;
                        jx8 jx8Var = ke4Var.O;
                        yh3Var.getClass();
                        b73 b73Var = new b73(yh3Var, jx8Var);
                        sd7 sd7Var = ke4Var.L;
                        dy6 dy6Var2 = ke4Var.e;
                        ke4Var.w0.getClass();
                        k77Var = new k77(qj0VarArr, j9, kj3Var, b73Var, sd7Var, e, dy6Var2);
                    } else {
                        k77Var.g = e;
                        k77Var.p = j9;
                    }
                    k77 k77Var9 = m77Var4.l;
                    if (k77Var9 == null) {
                        m77Var4.i = k77Var;
                        Arrays.fill(m77Var4.j, k77Var);
                        Arrays.fill(m77Var4.k, k77Var);
                    } else if (k77Var != k77Var9.m) {
                        k77Var9.b();
                        k77Var9.m = k77Var;
                        k77Var9.c();
                    }
                    m77Var4.o = null;
                    m77Var4.l = k77Var;
                    m77Var4.n++;
                    m77Var4.q();
                    if (!k77Var.d) {
                        long j12 = e.b;
                        k77Var.d = true;
                        k77Var.a.q(this, j12);
                    } else if (k77Var.e) {
                        this.h.c(8, k77Var.a).b();
                    }
                    if (this.K.i == k77Var) {
                        P(e.b, true);
                    }
                    s(false);
                }
            } else {
                j5 = -9223372036854775807L;
                j = uptimeMillis;
            }
            if (this.i0) {
                this.i0 = x(this.K.l);
                x0();
            } else {
                B();
            }
            m77 m77Var5 = this.K;
            long j13 = 10000000;
            if (!this.f0 && this.S && !this.y0 && !d() && (c = m77Var5.c()) != null && c == m77Var5.d() && (k77Var5 = c.m) != null && (z11 = k77Var5.e)) {
                alf.q(z11);
                if (((long) ((k77Var5.e() - this.q0) / this.y.j().a)) > 10000000) {
                    j6 = 10000000;
                    i3 = 0;
                } else {
                    int i11 = 0;
                    while (true) {
                        k77[] k77VarArr2 = m77Var5.k;
                        if (i11 >= k77VarArr2.length) {
                            break;
                        }
                        k77 k77Var10 = k77VarArr2[i11];
                        k77Var10.getClass();
                        k77VarArr2[i11] = k77Var10.m;
                        m77Var5.q();
                        i11++;
                    }
                    hs9[] hs9VarArr2 = this.a;
                    i9 = 0;
                    k77 c2 = m77Var5.c();
                    if (c2 != null) {
                        dy6 dy6Var3 = c2.o;
                        boolean z13 = false;
                        while (i9 < hs9VarArr2.length) {
                            if (dy6Var3.r(i9)) {
                                hs9 hs9Var = hs9VarArr2[i9];
                                if (hs9Var.c == null || hs9Var.g()) {
                                    dy6Var = dy6Var3;
                                    j7 = j13;
                                    z12 = false;
                                } else {
                                    hs9 hs9Var2 = hs9VarArr2[i9];
                                    alf.q(!hs9Var2.g());
                                    if (hs9.k(hs9Var2.a)) {
                                        hs9Var2.d = (byte) 4;
                                    } else {
                                        qj0 qj0Var = hs9Var2.c;
                                        if (qj0Var != null && qj0Var.n != 0) {
                                            hs9Var2.d = (byte) 5;
                                        } else if (hs9Var2.d == 0) {
                                            hs9Var2.d = (byte) 2;
                                        } else {
                                            hs9Var2.d = (byte) 3;
                                        }
                                    }
                                    dy6Var = dy6Var3;
                                    j7 = j13;
                                    z12 = false;
                                    h(c2, i9, false, c2.e());
                                }
                            } else {
                                dy6Var = dy6Var3;
                                j7 = j13;
                                z12 = z13;
                            }
                            i9++;
                            z13 = z12;
                            dy6Var3 = dy6Var;
                            j13 = j7;
                        }
                        j6 = j13;
                        boolean z14 = z13;
                        i3 = z14;
                        if (d()) {
                            this.x0 = c2.a.p();
                            i3 = z14;
                            if (!c2.g()) {
                                m77Var5.s(c2);
                                s(z14);
                                B();
                                i3 = z14;
                            }
                        }
                    }
                }
                boolean z15 = this.S;
                hs9[] hs9VarArr3 = this.a;
                m77 m77Var6 = this.K;
                d = m77Var6.d();
                if (d != null) {
                    if (d.m != null && !this.f0) {
                        k77 d3 = m77Var6.d();
                        if (d3.e) {
                            hs9[] hs9VarArr4 = this.a;
                            int length = hs9VarArr4.length;
                            int i12 = i3;
                            while (true) {
                                if (i12 < length) {
                                    hs9 hs9Var3 = hs9VarArr4[i12];
                                    if (!hs9Var3.e(d3, hs9Var3.a) || !hs9Var3.e(d3, hs9Var3.c)) {
                                        break;
                                    } else {
                                        i12++;
                                    }
                                } else if (!d() || m77Var6.c() != m77Var6.d()) {
                                    k77 k77Var11 = d.m;
                                    if (k77Var11.e || this.q0 >= k77Var11.e()) {
                                        boolean z16 = d.m.e;
                                        if (z16) {
                                            alf.q(z16);
                                        }
                                        dy6 dy6Var4 = d.o;
                                        int i13 = i3;
                                        while (true) {
                                            k77VarArr = m77Var6.j;
                                            if (i13 >= k77VarArr.length) {
                                                break;
                                            }
                                            k77[] k77VarArr3 = m77Var6.k;
                                            k77 k77Var12 = k77VarArr3[i13];
                                            k77 k77Var13 = k77VarArr[i13];
                                            if (k77Var12 == k77Var13) {
                                                k77Var13.getClass();
                                                k77VarArr3[i13] = k77Var13.m;
                                            }
                                            k77 k77Var14 = k77VarArr[i13];
                                            k77Var14.getClass();
                                            k77VarArr[i13] = k77Var14.m;
                                            m77Var6.q();
                                            k77VarArr[i13].getClass();
                                            i13++;
                                        }
                                        k77 k77Var15 = k77VarArr[i3];
                                        k77Var15.getClass();
                                        dy6 dy6Var5 = k77Var15.o;
                                        wcc wccVar = this.b0.a;
                                        long j14 = j5;
                                        C0(wccVar, k77Var15.g.a, wccVar, d.g.a, -9223372036854775807L, false);
                                        if (k77Var15.e && ((z15 && this.x0 != j14) || k77Var15.a.p() != j14)) {
                                            this.x0 = j14;
                                            boolean z17 = z15 && !this.y0;
                                            if (z17) {
                                                int i14 = 0;
                                                while (true) {
                                                    if (i14 >= hs9VarArr3.length) {
                                                        break;
                                                    }
                                                    boolean r = dy6Var5.r(i14);
                                                    ne4[] ne4VarArr = (ne4[]) dy6Var5.d;
                                                    if (r && hs9VarArr3[i14].a.b != -2 && !zt7.a(ne4VarArr[i14].n().t, ne4VarArr[i14].n().l) && !hs9VarArr3[i14].g()) {
                                                        z17 = false;
                                                        break;
                                                    }
                                                    i14++;
                                                }
                                            }
                                            if (!z17) {
                                                long e2 = k77Var15.e();
                                                int length2 = hs9VarArr3.length;
                                                int i15 = 0;
                                                while (i15 < length2) {
                                                    hs9 hs9Var4 = hs9VarArr3[i15];
                                                    qj0 qj0Var2 = hs9Var4.c;
                                                    qj0 qj0Var3 = hs9Var4.a;
                                                    if (hs9.k(qj0Var3) && (b6 = hs9Var4.d) != 5 && b6 != 2) {
                                                        hs9.o(qj0Var3, e2);
                                                    }
                                                    if (qj0Var2 == null || qj0Var2.n == 0 || (b5 = hs9Var4.d) == 4 || b5 == 3) {
                                                        k77Var4 = k77Var15;
                                                    } else {
                                                        k77Var4 = k77Var15;
                                                        hs9.o(qj0Var2, e2);
                                                    }
                                                    i15++;
                                                    k77Var15 = k77Var4;
                                                }
                                                k77 k77Var16 = k77Var15;
                                                if (!k77Var16.g()) {
                                                    m77Var6.s(k77Var16);
                                                    s(false);
                                                    B();
                                                }
                                            }
                                        }
                                        for (hs9 hs9Var5 : hs9VarArr3) {
                                            long e3 = k77Var15.e();
                                            qj0 qj0Var4 = hs9Var5.a;
                                            int i16 = hs9Var5.b;
                                            boolean r2 = dy6Var4.r(i16);
                                            boolean r3 = dy6Var5.r(i16);
                                            qj0 qj0Var5 = hs9Var5.c;
                                            if (qj0Var5 == null || (b4 = hs9Var5.d) == 4 || b4 == 3 || (b4 == 0 && hs9.k(qj0Var4))) {
                                                qj0Var5 = qj0Var4;
                                            }
                                            if (r2 && !qj0Var5.H) {
                                                boolean z18 = qj0Var4.b == -2;
                                                gs9 gs9Var = ((gs9[]) dy6Var4.c)[i16];
                                                gs9 gs9Var2 = ((gs9[]) dy6Var5.c)[i16];
                                                if (!r3 || !Objects.equals(gs9Var2, gs9Var) || z18 || hs9Var5.g()) {
                                                    hs9.o(qj0Var5, e3);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else if (d.g.i || this.f0) {
                        for (hs9 hs9Var6 : hs9VarArr3) {
                            if (hs9Var6.i(d)) {
                                qj0 d4 = hs9Var6.d(d);
                                d4.getClass();
                                if (d4.k()) {
                                    long j15 = d.g.e;
                                    long j16 = (j15 == j5 || j15 == Long.MIN_VALUE) ? j5 : j15 + d.p;
                                    qj0 d5 = hs9Var6.d(d);
                                    d5.getClass();
                                    hs9.o(d5, j16);
                                }
                            }
                        }
                    }
                }
                m77 m77Var7 = this.K;
                d2 = m77Var7.d();
                if (d2 != null && m77Var7.i != d2) {
                    for (i7 = 0; i7 < this.a.length; i7++) {
                        if (!d2.h[i7]) {
                            k77 d6 = m77Var7.d();
                            dy6 dy6Var6 = d6.o;
                            hs9[] hs9VarArr5 = this.a;
                            boolean z19 = true;
                            for (hs9 hs9Var7 : hs9VarArr5) {
                                int c3 = hs9Var7.c();
                                zh3 zh3Var = this.y;
                                int m = hs9Var7.m(hs9Var7.a, d6, dy6Var6, zh3Var);
                                int m2 = hs9Var7.m(hs9Var7.c, d6, dy6Var6, zh3Var);
                                if (m == 1) {
                                    m = m2;
                                }
                                if ((m & 2) != 0 && (z10 = this.n0) && z10) {
                                    this.n0 = false;
                                    if (this.b0.p) {
                                        this.h.j(2);
                                    }
                                }
                                this.o0 -= c3 - hs9Var7.c();
                                z19 &= (m & 1) != 0;
                            }
                            if (z19) {
                                for (int i17 = 0; i17 < hs9VarArr5.length; i17++) {
                                    if (dy6Var6.r(i17) && !hs9VarArr5[i17].i(d6)) {
                                        h(d6, i17, false, d6.e());
                                    }
                                }
                            }
                            b2 = 3;
                            if (z19) {
                                a0(m77Var7.d());
                            }
                            hs9VarArr = this.a;
                            m77Var = this.K;
                            z8 = false;
                            loop9: while (s0() && !this.f0 && (k77Var2 = m77Var.i) != null && (k77Var3 = k77Var2.m) != null && this.q0 >= k77Var3.e()) {
                                for (i4 = 0; i4 < this.a.length; i4++) {
                                    if (!k77Var3.h[i4]) {
                                        break loop9;
                                    }
                                }
                                if (z8) {
                                    D(-1);
                                }
                                this.y0 = false;
                                a = m77Var.a();
                                a.getClass();
                                if (this.b0.b.a.equals(a.g.a.a)) {
                                    fd7 fd7Var = this.b0.b;
                                    if (fd7Var.b == -1) {
                                        fd7 fd7Var2 = a.g.a;
                                        if (fd7Var2.b == -1 && fd7Var.e != fd7Var2.e) {
                                            z9 = true;
                                            l77 l77Var2 = a.g;
                                            fd7 fd7Var3 = l77Var2.a;
                                            boolean z20 = z9;
                                            long j17 = l77Var2.b;
                                            b3 = b2;
                                            this.b0 = w(fd7Var3, j17, l77Var2.d, j17, !z20, 0);
                                            O();
                                            B0();
                                            for (i5 = 0; i5 < hs9VarArr.length; i5++) {
                                                if ((!this.S ? false : this.a[i5].g()) && a == m77Var.k[i5]) {
                                                    hs9 hs9Var8 = hs9VarArr[i5];
                                                    byte b7 = hs9Var8.d;
                                                    if (b7 == 4 || b7 == 5) {
                                                        boolean z21 = b7 == 5;
                                                        qj0 qj0Var6 = hs9Var8.a;
                                                        qj0 qj0Var7 = hs9Var8.c;
                                                        if (z21) {
                                                            qj0Var7.getClass();
                                                            qj0Var7.d(17, qj0Var6);
                                                        } else {
                                                            qj0Var7.getClass();
                                                            qj0Var6.d(17, qj0Var7);
                                                        }
                                                        hs9Var8.d = hs9Var8.d == 5 ? (byte) 0 : (byte) 1;
                                                    } else if (b7 == 2) {
                                                        hs9Var8.d = (byte) 0;
                                                    } else if (b7 == b3) {
                                                        hs9Var8.d = (byte) 1;
                                                    }
                                                }
                                            }
                                            if (this.b0.e == b3) {
                                                u0();
                                            }
                                            dy6 dy6Var7 = m77Var.i.o;
                                            for (i6 = 0; i6 < hs9VarArr.length; i6++) {
                                                if (dy6Var7.r(i6)) {
                                                    hs9 hs9Var9 = hs9VarArr[i6];
                                                    qj0 qj0Var8 = hs9Var9.c;
                                                    qj0 qj0Var9 = hs9Var9.a;
                                                    if (hs9.k(qj0Var9)) {
                                                        qj0Var9.f();
                                                    } else if (qj0Var8 != null && qj0Var8.n != 0) {
                                                        qj0Var8.f();
                                                    }
                                                }
                                            }
                                            b2 = b3;
                                            z8 = true;
                                        }
                                    }
                                }
                                z9 = false;
                                l77 l77Var22 = a.g;
                                fd7 fd7Var32 = l77Var22.a;
                                boolean z202 = z9;
                                long j172 = l77Var22.b;
                                b3 = b2;
                                this.b0 = w(fd7Var32, j172, l77Var22.d, j172, !z202, 0);
                                O();
                                B0();
                                while (i5 < hs9VarArr.length) {
                                }
                                if (this.b0.e == b3) {
                                }
                                dy6 dy6Var72 = m77Var.i.o;
                                while (i6 < hs9VarArr.length) {
                                }
                                b2 = b3;
                                z8 = true;
                            }
                            i = 5;
                            this.w0.getClass();
                        }
                    }
                }
                b2 = 3;
                hs9VarArr = this.a;
                m77Var = this.K;
                z8 = false;
                loop9: while (s0()) {
                    while (i4 < this.a.length) {
                    }
                    if (z8) {
                    }
                    this.y0 = false;
                    a = m77Var.a();
                    a.getClass();
                    if (this.b0.b.a.equals(a.g.a.a)) {
                    }
                    z9 = false;
                    l77 l77Var222 = a.g;
                    fd7 fd7Var322 = l77Var222.a;
                    boolean z2022 = z9;
                    long j1722 = l77Var222.b;
                    b3 = b2;
                    this.b0 = w(fd7Var322, j1722, l77Var222.d, j1722, !z2022, 0);
                    O();
                    B0();
                    while (i5 < hs9VarArr.length) {
                    }
                    if (this.b0.e == b3) {
                    }
                    dy6 dy6Var722 = m77Var.i.o;
                    while (i6 < hs9VarArr.length) {
                    }
                    b2 = b3;
                    z8 = true;
                }
                i = 5;
                this.w0.getClass();
            }
            j6 = 10000000;
            i3 = i9;
            boolean z152 = this.S;
            hs9[] hs9VarArr32 = this.a;
            m77 m77Var62 = this.K;
            d = m77Var62.d();
            if (d != null) {
            }
            m77 m77Var72 = this.K;
            d2 = m77Var72.d();
            if (d2 != null) {
                while (i7 < this.a.length) {
                }
            }
            b2 = 3;
            hs9VarArr = this.a;
            m77Var = this.K;
            z8 = false;
            loop9: while (s0()) {
            }
            i = 5;
            this.w0.getClass();
        }
        k77 k77Var17 = this.K.i;
        long j18 = j;
        if (k77Var17 == null) {
            U(j18);
            return;
        }
        Trace.beginSection("doSomeWork");
        B0();
        if (k77Var17.e) {
            this.I.getClass();
            this.r0 = ayc.X(SystemClock.elapsedRealtime());
            k77Var17.a.n(this.b0.s - this.x);
            int i18 = 0;
            boolean z22 = false;
            z = true;
            z2 = true;
            while (true) {
                hs9[] hs9VarArr6 = this.a;
                if (i18 >= hs9VarArr6.length) {
                    break;
                }
                hs9 hs9Var10 = hs9VarArr6[i18];
                if (hs9Var10.c() == 0) {
                    F(i18, false);
                } else {
                    long j19 = this.q0;
                    long j20 = this.r0;
                    qj0 qj0Var10 = hs9Var10.c;
                    qj0 qj0Var11 = hs9Var10.a;
                    if (hs9.k(qj0Var11)) {
                        qj0Var11.B(j19, j20);
                    }
                    if (qj0Var10 != null && qj0Var10.n != 0) {
                        qj0Var10.B(j19, j20);
                    }
                    boolean z23 = z2 && hs9Var10.f();
                    boolean z24 = (this.Y && hs9Var10.j() && ((b = hs9Var10.a.b) == 2 || b == 4) && !hs9Var10.f()) ? true : z22;
                    qj0 d7 = hs9Var10.d(k77Var17);
                    boolean z25 = d7 == null || d7.k() || d7.m() || d7.l();
                    F(i18, z25);
                    z = z && z25;
                    if (!z25) {
                        E(i18);
                    }
                    z22 = z24;
                    z2 = z23;
                }
                i18++;
            }
            if (this.Y && !z22 && !this.h.a.hasMessages(37)) {
                this.h.a(37).b();
            }
        } else {
            k77Var17.a.k();
            z = true;
            z2 = true;
        }
        long j21 = k77Var17.g.e;
        if (z2 && k77Var17.e) {
            j2 = -9223372036854775807L;
            if (j21 == -9223372036854775807L || j21 <= this.b0.s) {
                z3 = true;
                if (z3 && this.f0) {
                    this.f0 = false;
                    int i19 = this.b0.n;
                    this.c0.a(0);
                    A0(this.T.c(this.b0.e, false), i19, i, false);
                }
                if (z3 || !k77Var17.g.i) {
                    nw8Var = this.b0;
                    if (nw8Var.e != 2) {
                        m77 m77Var8 = this.K;
                        if (this.o0 == 0) {
                            z6 = A();
                            j3 = j2;
                        } else {
                            if (z) {
                                if (nw8Var.g) {
                                    k77 k77Var18 = m77Var8.i;
                                    long j22 = t0(nw8Var.a, k77Var18.g.a) ? this.M.h : j2;
                                    k77 k77Var19 = m77Var8.l;
                                    boolean z26 = k77Var19.g() && k77Var19.g.i;
                                    boolean z27 = k77Var19.g.a.c() && !k77Var19.e;
                                    if (!z26 && !z27) {
                                        long m3 = m(k77Var19.d());
                                        yh3 yh3Var2 = this.f;
                                        jx8 jx8Var2 = this.O;
                                        wcc wccVar2 = this.b0.a;
                                        fd7 fd7Var4 = k77Var18.g.a;
                                        float f = this.y.j().a;
                                        j3 = j2;
                                        boolean z28 = this.b0.l;
                                        boolean z29 = this.g0;
                                        yh3Var2.getClass();
                                        long j23 = j22;
                                        n67 n67Var = wccVar2.m(wccVar2.g(fd7Var4.a, yh3Var2.b).c, yh3Var2.a, 0L).b.b;
                                        if (n67Var != null) {
                                            String scheme = n67Var.a.getScheme();
                                            if (TextUtils.isEmpty(scheme) || yh3.r.contains(scheme)) {
                                                z5 = true;
                                                long J = ayc.J(m3, f);
                                                j4 = !z29 ? z5 ? yh3Var2.k : yh3Var2.j : z5 ? yh3Var2.i : yh3Var2.h;
                                                if (j23 != j3) {
                                                    j4 = Math.min(j23 / 2, j4);
                                                }
                                                if (j4 > 0 && J < j4) {
                                                    if (!(!z5 ? yh3Var2.m : false)) {
                                                        int b8 = yh3Var2.b(jx8Var2);
                                                        xh3 xh3Var = (xh3) yh3Var2.p.get(jx8Var2);
                                                        xh3Var.getClass();
                                                    }
                                                }
                                                z6 = true;
                                            }
                                        }
                                        z5 = false;
                                        long J2 = ayc.J(m3, f);
                                        if (!z29) {
                                        }
                                        if (j23 != j3) {
                                        }
                                        if (j4 > 0) {
                                            if (!(!z5 ? yh3Var2.m : false)) {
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
                            this.u0 = null;
                            if (s0()) {
                                D0(false, false);
                                zh3 zh3Var2 = this.y;
                                z4 = true;
                                zh3Var2.b = true;
                                ((nj2) zh3Var2.c).c();
                                u0();
                                if (this.b0.e == 2) {
                                    int i20 = 0;
                                    while (true) {
                                        hs9[] hs9VarArr7 = this.a;
                                        if (i20 >= hs9VarArr7.length) {
                                            break;
                                        }
                                        if (hs9VarArr7[i20].i(k77Var17)) {
                                            E(i20);
                                        }
                                        i20++;
                                    }
                                    nw8 nw8Var5 = this.b0;
                                    if (!nw8Var5.g && nw8Var5.r < 500000 && x(this.K.l) && s0()) {
                                        long j24 = this.v0;
                                        f1c f1cVar = this.I;
                                        if (j24 == -9223372036854775807L) {
                                            f1cVar.getClass();
                                            this.v0 = SystemClock.elapsedRealtime();
                                        } else {
                                            f1cVar.getClass();
                                            if (SystemClock.elapsedRealtime() - this.v0 >= 4000) {
                                                throw new yxb(0, 4000);
                                            }
                                        }
                                        boolean z30 = (s0() || this.b0.e != 3) ? false : z4;
                                        z7 = (!this.n0 && this.m0 && z30) ? z4 : false;
                                        nw8Var2 = this.b0;
                                        if (nw8Var2.p != z7) {
                                            nw8Var2 = nw8Var2.i(z7);
                                            this.b0 = nw8Var2;
                                        }
                                        this.m0 = false;
                                        if (!z7 && (i2 = nw8Var2.e) != 4 && (z30 || i2 == 2 || (i2 == 3 && this.o0 != 0))) {
                                            U(j18);
                                        }
                                        Trace.endSection();
                                    }
                                }
                                this.v0 = -9223372036854775807L;
                                if (s0()) {
                                }
                                if (!this.n0) {
                                }
                                nw8Var2 = this.b0;
                                if (nw8Var2.p != z7) {
                                }
                                this.m0 = false;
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
                    if (this.b0.e == 3 && (this.o0 != 0 ? !z : !A())) {
                        D0(s0(), false);
                        o0(2);
                        if (this.g0) {
                            for (k77 k77Var20 = this.K.i; k77Var20 != null; k77Var20 = k77Var20.m) {
                                for (ne4 ne4Var : (ne4[]) k77Var20.o.d) {
                                    if (ne4Var != null) {
                                        ne4Var.t();
                                    }
                                }
                            }
                            wh3 wh3Var = this.M;
                            long j25 = wh3Var.h;
                            if (j25 != j3) {
                                long j26 = j25 + wh3Var.b;
                                wh3Var.h = j26;
                                long j27 = wh3Var.g;
                                if (j27 != j3 && j26 > j27) {
                                    wh3Var.h = j27;
                                }
                                wh3Var.l = j3;
                            }
                        }
                        w0();
                    }
                    if (this.b0.e == 2) {
                    }
                    this.v0 = -9223372036854775807L;
                    if (s0()) {
                    }
                    if (!this.n0) {
                    }
                    nw8Var2 = this.b0;
                    if (nw8Var2.p != z7) {
                    }
                    this.m0 = false;
                    if (!z7) {
                    }
                    Trace.endSection();
                }
                o0(4);
                w0();
                z4 = true;
                if (this.b0.e == 2) {
                }
                this.v0 = -9223372036854775807L;
                if (s0()) {
                }
                if (!this.n0) {
                }
                nw8Var2 = this.b0;
                if (nw8Var2.p != z7) {
                }
                this.m0 = false;
                if (!z7) {
                }
                Trace.endSection();
            }
        } else {
            j2 = -9223372036854775807L;
        }
        z3 = false;
        if (z3) {
            this.f0 = false;
            int i192 = this.b0.n;
            this.c0.a(0);
            A0(this.T.c(this.b0.e, false), i192, i, false);
        }
        if (z3) {
        }
        nw8Var = this.b0;
        if (nw8Var.e != 2) {
        }
        z4 = true;
        if (this.b0.e == 3) {
            D0(s0(), false);
            o0(2);
            if (this.g0) {
            }
            w0();
        }
        if (this.b0.e == 2) {
        }
        this.v0 = -9223372036854775807L;
        if (s0()) {
        }
        if (!this.n0) {
        }
        nw8Var2 = this.b0;
        if (nw8Var2.p != z7) {
        }
        this.m0 = false;
        if (!z7) {
        }
        Trace.endSection();
    }

    public final void g0(boolean z) {
        this.e0 = z;
        O();
        if (this.f0 && y()) {
            V(true);
            s(false);
        }
    }

    public final void h(k77 k77Var, int i, boolean z, long j) {
        hs9 hs9Var = this.a[i];
        boolean j2 = hs9Var.j();
        qj0 qj0Var = hs9Var.a;
        if (j2) {
            return;
        }
        boolean z2 = k77Var == this.K.i;
        dy6 dy6Var = k77Var.o;
        gs9 gs9Var = ((gs9[]) dy6Var.c)[i];
        ne4 ne4Var = ((ne4[]) dy6Var.d)[i];
        boolean z3 = s0() && this.b0.e == 3;
        boolean z4 = !z && z3;
        this.o0++;
        cba cbaVar = k77Var.c[i];
        long j3 = k77Var.p;
        fd7 fd7Var = k77Var.g.a;
        qj0 qj0Var2 = hs9Var.c;
        int length = ne4Var != null ? ne4Var.length() : 0;
        ix4[] ix4VarArr = new ix4[length];
        for (int i2 = 0; i2 < length; i2++) {
            ne4Var.getClass();
            ix4VarArr[i2] = ne4Var.i(i2);
        }
        byte b = hs9Var.d;
        zh3 zh3Var = this.y;
        if (b == 0 || b == 2 || b == 5) {
            hs9Var.e = true;
            alf.q(qj0Var.n == 0);
            qj0Var.d = gs9Var;
            qj0Var.K = fd7Var;
            qj0Var.n = (byte) 1;
            qj0Var.q(z4, z2);
            qj0Var.C(ix4VarArr, cbaVar, j, j3, fd7Var);
            qj0Var.D(j, z4, true);
            zh3Var.f(qj0Var);
        } else {
            hs9Var.f = true;
            qj0Var2.getClass();
            alf.q(qj0Var2.n == 0);
            qj0Var2.d = gs9Var;
            qj0Var2.K = fd7Var;
            qj0Var2.n = (byte) 1;
            qj0Var2.q(z4, z2);
            qj0Var2.C(ix4VarArr, cbaVar, j, j3, fd7Var);
            qj0Var2.D(j, z4, true);
            zh3Var.f(qj0Var2);
        }
        ee4 ee4Var = new ee4(this);
        qj0 d = hs9Var.d(k77Var);
        d.getClass();
        d.d(11, ee4Var);
        if (z3 && z2) {
            hs9Var.p();
        }
    }

    public final void h0(ow8 ow8Var) {
        this.h.i(16);
        zh3 zh3Var = this.y;
        zh3Var.b(ow8Var);
        ow8 j = zh3Var.j();
        v(j, j.a, true, true);
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        h1c h1cVar;
        int i;
        k77 k77Var;
        fd7 fd7Var;
        int i2;
        try {
            switch (message.what) {
                case 1:
                    boolean z = message.arg1 != 0;
                    int i3 = message.arg2;
                    this.c0.a(1);
                    A0(this.T.c(this.b0.e, z), i3 >> 4, i3 & 15, z);
                    break;
                case 2:
                    g();
                    break;
                case 3:
                    W((je4) message.obj);
                    break;
                case 4:
                    h0((ow8) message.obj);
                    break;
                case 5:
                    this.V = (jha) message.obj;
                    break;
                case 6:
                    v0(false, true);
                    break;
                case 7:
                    J((nw2) message.obj);
                    return true;
                case 8:
                    u((j77) message.obj);
                    break;
                case 9:
                    p((j77) message.obj);
                    break;
                case 10:
                    this.d.i((anc) message.obj);
                    M();
                    break;
                case 11:
                    j0(message.arg1);
                    break;
                case 12:
                    m0(message.arg1 != 0);
                    break;
                case 13:
                    d0(message.arg1 != 0, (nw2) message.obj);
                    break;
                case 14:
                    Y((nx8) message.obj);
                    break;
                case 15:
                    Z((nx8) message.obj);
                    break;
                case 16:
                    ow8 ow8Var = (ow8) message.obj;
                    v(ow8Var, ow8Var.a, true, false);
                    break;
                case 17:
                    f0((fe4) message.obj);
                    break;
                case 18:
                    b((fe4) message.obj, message.arg1);
                    break;
                case 19:
                    H((ge4) message.obj);
                    break;
                case 20:
                    L(message.arg1, message.arg2, (k3b) message.obj);
                    break;
                case 21:
                    n0((k3b) message.obj);
                    break;
                case 22:
                    G();
                    break;
                case 23:
                    g0(message.arg1 != 0);
                    break;
                case 24:
                    this.U = message.arg1 != 0;
                    break;
                case 25:
                    M();
                    V(true);
                    break;
                case 26:
                    M();
                    V(true);
                    break;
                case 27:
                    z0((List) message.obj, message.arg1, message.arg2);
                    break;
                case 28:
                    i0((ld4) message.obj);
                    break;
                case 29:
                    I();
                    break;
                case j38.S /* 30 */:
                    Pair pair = (Pair) message.obj;
                    q0(pair.first, (nw2) pair.second);
                    break;
                case 31:
                    b0((e20) message.obj, message.arg1 != 0);
                    break;
                case 32:
                    r0(((Float) message.obj).floatValue());
                    break;
                case 33:
                    n(message.arg1);
                    break;
                case 34:
                    o();
                    break;
                case 35:
                    p0((u0d) message.obj);
                    break;
                case 36:
                    k0(((Boolean) message.obj).booleanValue());
                    break;
                case 37:
                    this.Y = false;
                    je4 je4Var = this.Z;
                    if (je4Var != null) {
                        W(je4Var);
                        this.Z = null;
                        break;
                    }
                    break;
                case 38:
                    l0((jda) message.obj);
                    break;
                case 39:
                    e0((de4) message.obj);
                    break;
                case 40:
                    c0(message.arg1);
                    break;
                default:
                    return false;
            }
        } catch (bf8 e) {
            boolean z2 = e.a;
            byte b = e.b;
            if (b == 1) {
                i2 = z2 ? 3001 : 3003;
            } else {
                if (b == 4) {
                    i2 = z2 ? 3002 : 3004;
                }
                q(e, r3);
            }
            r3 = i2;
            q(e, r3);
        } catch (ey3 e2) {
            q(e2, e2.a);
        } catch (fk0 e3) {
            q(e3, 1002);
        } catch (RuntimeException e4) {
            jd4 jd4Var = new jd4(2, e4, ((e4 instanceof IllegalStateException) || (e4 instanceof IllegalArgumentException)) ? 1004 : 1000);
            j3e.e("ExoPlayerImplInternal", "Playback error", jd4Var);
            v0(true, false);
            this.b0 = this.b0.f(jd4Var);
        } catch (pc3 e5) {
            q(e5, e5.a);
        } catch (IOException e6) {
            q(e6, 2000);
        } catch (jd4 e7) {
            e = e7;
            byte b2 = e.d;
            m77 m77Var = this.K;
            if (b2 == 1 && e.r == null) {
                hs9 hs9Var = this.a[e.f];
                k77 k77Var2 = m77Var.i;
                while (true) {
                    if (k77Var2 == null) {
                        k77Var2 = m77Var.d();
                        break;
                    }
                    if (hs9Var.i(k77Var2)) {
                        break;
                    }
                    k77Var2 = k77Var2.m;
                }
                if (k77Var2 != null) {
                    e = e.a(k77Var2.g.a);
                }
            }
            int i4 = e.f;
            byte b3 = e.d;
            h1c h1cVar2 = this.h;
            if (b3 == 1 && (fd7Var = e.r) != null && z(i4, fd7Var)) {
                this.y0 = true;
                e();
                k77 k = m77Var.k(i4);
                k77 k77Var3 = m77Var.i;
                if (k77Var3 != k) {
                    while (k77Var3 != null) {
                        k77 k77Var4 = k77Var3.m;
                        if (k77Var4 == k) {
                            break;
                        }
                        k77Var3 = k77Var4;
                    }
                }
                m77Var.s(k77Var3);
                if (this.b0.e != 4) {
                    B();
                    h1cVar2.j(2);
                }
            } else {
                jd4 jd4Var2 = this.u0;
                if (jd4Var2 != null) {
                    jd4Var2.addSuppressed(e);
                    e = this.u0;
                }
                if (e.d != 1 || m77Var.i == m77Var.f()) {
                    h1cVar = h1cVar2;
                } else {
                    k77 k77Var5 = m77Var.i;
                    while (true) {
                        if (k77Var5 == null) {
                            k77Var5 = m77Var.d();
                            break;
                        }
                        if (k77Var5.g.a.equals(e.r)) {
                            break;
                        }
                        k77Var5 = k77Var5.m;
                    }
                    while (true) {
                        k77Var = m77Var.i;
                        if (k77Var == k77Var5) {
                            break;
                        }
                        m77Var.a();
                    }
                    alf.k(k77Var);
                    D(message.what);
                    l77 l77Var = k77Var.g;
                    fd7 fd7Var2 = l77Var.a;
                    long j = l77Var.b;
                    h1cVar = h1cVar2;
                    this.b0 = w(fd7Var2, j, l77Var.d, j, true, 0);
                }
                if (e.s && (this.u0 == null || (i = e.a) == 5004 || i == 5003)) {
                    j3e.h("ExoPlayerImplInternal", "Recoverable renderer error", e);
                    if (this.u0 == null) {
                        this.u0 = e;
                    }
                    g1c c = h1cVar.c(25, e);
                    Handler handler = h1cVar.a;
                    Message message2 = c.a;
                    message2.getClass();
                    handler.sendMessageAtFrontOfQueue(message2);
                    c.a();
                } else {
                    j3e.e("ExoPlayerImplInternal", "Playback error", e);
                    v0(true, false);
                    this.b0 = this.b0.f(e);
                }
            }
        }
        D(message.what);
        return true;
    }

    public final void i(long j, boolean[] zArr) {
        hs9[] hs9VarArr;
        ke4 ke4Var;
        long j2;
        alf.q(!y());
        k77 d = this.K.d();
        dy6 dy6Var = d.o;
        int i = 0;
        while (true) {
            hs9VarArr = this.a;
            if (i >= hs9VarArr.length) {
                break;
            }
            if (!dy6Var.r(i)) {
                hs9VarArr[i].n();
            }
            i++;
        }
        int i2 = 0;
        while (i2 < hs9VarArr.length) {
            if (!dy6Var.r(i2) || hs9VarArr[i2].i(d)) {
                ke4Var = this;
                j2 = j;
            } else {
                ke4Var = this;
                j2 = j;
                ke4Var.h(d, i2, zArr[i2], j2);
            }
            i2++;
            this = ke4Var;
            j = j2;
        }
    }

    public final void i0(ld4 ld4Var) {
        this.w0 = ld4Var;
        wcc wccVar = this.b0.a;
        m77 m77Var = this.K;
        m77Var.getClass();
        ld4Var.getClass();
        if (m77Var.q.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < m77Var.q.size(); i++) {
            ((k77) m77Var.q.get(i)).i();
        }
        m77Var.q = arrayList;
        m77Var.m = null;
        m77Var.p();
    }

    public final long j(wcc wccVar, Object obj, long j) {
        tcc tccVar = this.w;
        int i = wccVar.g(obj, tccVar).c;
        vcc vccVar = this.s;
        wccVar.n(i, vccVar);
        if (vccVar.e != -9223372036854775807L && vccVar.a() && vccVar.h) {
            return ayc.X(ayc.G(vccVar.f) - vccVar.e) - (j + tccVar.e);
        }
        return -9223372036854775807L;
    }

    public final void j0(int i) {
        this.j0 = i;
        wcc wccVar = this.b0.a;
        m77 m77Var = this.K;
        m77Var.g = i;
        int w = m77Var.w(wccVar);
        if ((w & 1) != 0) {
            V(true);
        } else if ((w & 2) != 0) {
            e();
        }
        s(false);
    }

    public final Pair k(wcc wccVar) {
        long j = 0;
        if (wccVar.p()) {
            return Pair.create(nw8.u, 0L);
        }
        int a = wccVar.a(this.k0);
        Pair i = wccVar.i(this.s, this.w, a, -9223372036854775807L);
        fd7 u = this.K.u(this.b0, wccVar, i.first, 0L, true, false);
        long longValue = ((Long) i.second).longValue();
        if (u.c()) {
            Object obj = u.a;
            tcc tccVar = this.w;
            wccVar.g(obj, tccVar);
            if (u.c == tccVar.e(u.b)) {
                ha haVar = ha.c;
            }
        } else {
            j = longValue;
        }
        return Pair.create(u, Long.valueOf(j));
    }

    public final void k0(boolean z) {
        if (!z) {
            je4 je4Var = this.Z;
            h1c h1cVar = this.h;
            if (je4Var != null && this.Y && !h1cVar.a.hasMessages(37)) {
                this.a0++;
            }
            int i = this.a0;
            if (i > 0) {
                this.R.f(new n53((Object) this, i, (byte) 8));
            }
            this.a0 = 0;
            this.Y = false;
            h1cVar.i(37);
            je4 je4Var2 = this.Z;
            if (je4Var2 != null) {
                W(je4Var2);
                this.Z = null;
                this.Y = false;
            }
        }
        this.X = z;
        c();
    }

    public final long l(k77 k77Var, int i) {
        if (k77Var == null) {
            return 0L;
        }
        if (k77Var.e) {
            hs9[] hs9VarArr = this.a;
            if (hs9VarArr[i].i(k77Var)) {
                qj0 d = hs9VarArr[i].d(k77Var);
                Objects.requireNonNull(d);
                return d.y;
            }
        }
        return k77Var.p;
    }

    public final void l0(jda jdaVar) {
        this.W = jdaVar;
        c();
    }

    public final long m(long j) {
        k77 k77Var = this.K.l;
        if (k77Var == null) {
            return 0L;
        }
        return Math.max(0L, j - (this.q0 - k77Var.p));
    }

    public final void m0(boolean z) {
        this.k0 = z;
        wcc wccVar = this.b0.a;
        m77 m77Var = this.K;
        m77Var.h = z;
        int w = m77Var.w(wccVar);
        if ((w & 1) != 0) {
            V(true);
        } else if ((w & 2) != 0) {
            e();
        }
        s(false);
    }

    public final void n(int i) {
        nw8 nw8Var = this.b0;
        A0(i, nw8Var.n, nw8Var.m, nw8Var.l);
    }

    public final void n0(k3b k3bVar) {
        this.c0.a(1);
        sd7 sd7Var = this.L;
        int size = sd7Var.c.size();
        if (k3bVar.c() != size) {
            k3bVar = k3bVar.a().b(0, size);
        }
        sd7Var.k = k3bVar;
        t(sd7Var.b(), false);
    }

    public final void o() {
        r0(this.z0);
    }

    public final void o0(int i) {
        nw8 nw8Var = this.b0;
        if (nw8Var.e != i) {
            if (i != 2) {
                this.v0 = -9223372036854775807L;
            }
            if (i != 3 && nw8Var.p) {
                nw8Var = nw8Var.i(false);
                this.b0 = nw8Var;
            }
            this.b0 = nw8Var.h(i);
        }
    }

    public final void p(j77 j77Var) {
        m77 m77Var = this.K;
        k77 k77Var = m77Var.l;
        if (k77Var != null && k77Var.a == j77Var) {
            m77Var.r(this.q0);
            B();
            return;
        }
        k77 k77Var2 = m77Var.m;
        if (k77Var2 == null || k77Var2.a != j77Var) {
            return;
        }
        C();
    }

    public final void p0(u0d u0dVar) {
        for (hs9 hs9Var : this.a) {
            qj0 qj0Var = hs9Var.a;
            byte b = qj0Var.b;
            if (b == 2 || b == 4) {
                qj0Var.d(7, u0dVar);
                qj0 qj0Var2 = hs9Var.c;
                if (qj0Var2 != null) {
                    qj0Var2.d(7, u0dVar);
                }
            }
        }
    }

    public final void q(IOException iOException, int i) {
        jd4 jd4Var = new jd4(0, iOException, i);
        k77 k77Var = this.K.i;
        if (k77Var != null) {
            jd4Var = jd4Var.a(k77Var.g.a);
        }
        j3e.e("ExoPlayerImplInternal", "Playback error", jd4Var);
        v0(false, false);
        this.b0 = this.b0.f(jd4Var);
    }

    public final void q0(Object obj, nw2 nw2Var) {
        for (hs9 hs9Var : this.a) {
            qj0 qj0Var = hs9Var.a;
            if (qj0Var.b == 2) {
                byte b = hs9Var.d;
                if (b == 5 || b == 3 || b == 1) {
                    qj0 qj0Var2 = hs9Var.c;
                    qj0Var2.getClass();
                    qj0Var2.d(1, obj);
                } else {
                    qj0Var.d(1, obj);
                }
            }
        }
        int i = this.b0.e;
        if (i == 3 || i == 2) {
            this.h.j(2);
        }
        if (nw2Var != null) {
            nw2Var.e();
        }
    }

    @Override // i77
    public final void r(j77 j77Var) {
        this.h.c(8, j77Var).b();
    }

    public final void r0(float f) {
        this.z0 = f;
        float f2 = f * this.T.g;
        for (hs9 hs9Var : this.a) {
            qj0 qj0Var = hs9Var.a;
            if (qj0Var.b == 1) {
                qj0Var.d(2, Float.valueOf(f2));
                qj0 qj0Var2 = hs9Var.c;
                if (qj0Var2 != null) {
                    qj0Var2.d(2, Float.valueOf(f2));
                }
            }
        }
    }

    public final void s(boolean z) {
        k77 k77Var = this.K.l;
        fd7 fd7Var = k77Var == null ? this.b0.b : k77Var.g.a;
        boolean equals = this.b0.k.equals(fd7Var);
        if (!equals) {
            this.b0 = this.b0.c(fd7Var);
        }
        nw8 nw8Var = this.b0;
        nw8Var.q = k77Var == null ? nw8Var.s : k77Var.d();
        nw8 nw8Var2 = this.b0;
        nw8Var2.r = m(nw8Var2.q);
        if ((!equals || z) && k77Var != null && k77Var.e) {
            y0(k77Var.g.a, k77Var.o);
        }
    }

    public final boolean s0() {
        nw8 nw8Var = this.b0;
        return nw8Var.l && nw8Var.n == 0;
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
    public final void t(wcc wccVar, boolean z) {
        m77 m77Var;
        boolean z2;
        fd7 fd7Var;
        long j;
        wcc wccVar2;
        vcc vccVar;
        long j2;
        int i;
        long j3;
        int i2;
        boolean z3;
        boolean z4;
        boolean z5;
        int i3;
        boolean z6;
        nw8 nw8Var;
        tcc tccVar;
        boolean z7;
        m77 m77Var2;
        long j4;
        wcc wccVar3;
        long j5;
        long j6;
        int i4;
        wcc wccVar4;
        ie4 ie4Var;
        int i5;
        long longValue;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        wcc wccVar5;
        fd7 fd7Var2;
        hs9[] hs9VarArr;
        m77 m77Var3;
        boolean z12;
        long j7;
        long j8;
        nw8 nw8Var2 = this.b0;
        je4 je4Var = this.p0;
        m77 m77Var4 = this.K;
        int i6 = this.j0;
        boolean z13 = this.k0;
        vcc vccVar2 = this.s;
        tcc tccVar2 = this.w;
        boolean z14 = this.U;
        if (wccVar.p()) {
            fd7 fd7Var3 = nw8.u;
            boolean z15 = (fd7Var3.equals(nw8Var2.b) && nw8Var2.s == 0) ? false : true;
            wccVar3 = wccVar;
            ie4Var = new ie4(fd7Var3, 0L, -9223372036854775807L, false, true, false, z15, z15 && z && !nw8Var2.a.p() && !nw8Var2.a.g(nw8Var2.b.a, tccVar2).f, 4);
        } else {
            fd7 fd7Var4 = nw8Var2.b;
            Object obj = fd7Var4.a;
            wcc wccVar6 = nw8Var2.a;
            if (wccVar6.p() || wccVar6.g(fd7Var4.a, tccVar2).f) {
                m77Var = m77Var4;
                z2 = true;
            } else {
                m77Var = m77Var4;
                z2 = false;
            }
            long j9 = (nw8Var2.b.c() || z2) ? nw8Var2.c : nw8Var2.s;
            if (je4Var != null) {
                fd7Var = fd7Var4;
                j = 1;
                wccVar2 = wccVar;
                Pair S = S(wccVar2, je4Var, true, i6, z13, vccVar2, tccVar2);
                if (S == null) {
                    i = wccVar2.a(z13);
                    longValue = j9;
                    z11 = true;
                    z10 = false;
                    z9 = false;
                } else {
                    long j10 = je4Var.c;
                    Object obj2 = S.first;
                    if (j10 == -9223372036854775807L) {
                        i = wccVar2.g(obj2, tccVar2).c;
                        longValue = j9;
                        z8 = false;
                    } else {
                        longValue = ((Long) S.second).longValue();
                        obj = obj2;
                        i = -1;
                        z8 = true;
                    }
                    z9 = nw8Var2.e == 4;
                    z10 = z8;
                    z11 = false;
                }
                z4 = z11;
                z5 = z10;
                z3 = z9;
                i2 = -1;
                long j11 = longValue;
                vccVar = vccVar2;
                j2 = j11;
            } else {
                fd7Var = fd7Var4;
                j = 1;
                wccVar2 = wccVar;
                if (nw8Var2.a.p()) {
                    i = wccVar2.a(z13);
                    vccVar = vccVar2;
                } else if (wccVar2.b(obj) == -1) {
                    int T = T(vccVar2, tccVar2, i6, z13, obj, nw8Var2.a, wccVar2);
                    vccVar = vccVar2;
                    wccVar2 = wccVar2;
                    tccVar2 = tccVar2;
                    if (T == -1) {
                        i3 = wccVar2.a(z13);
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
                    vccVar = vccVar2;
                    if (j9 == -9223372036854775807L) {
                        int i7 = wccVar2.g(obj, tccVar2).c;
                        obj = obj;
                        i = i7;
                    } else if (z2) {
                        nw8Var2.a.g(fd7Var.a, tccVar2);
                        if (nw8Var2.a.m(tccVar2.c, vccVar, 0L).m == nw8Var2.a.b(fd7Var.a)) {
                            Pair i8 = wccVar2.i(vccVar, tccVar2, wccVar2.g(obj, tccVar2).c, j9 + tccVar2.e);
                            obj = i8.first;
                            j3 = ((Long) i8.second).longValue();
                        } else if (wccVar2.g(obj, tccVar2).d != -9223372036854775807L) {
                            j3 = ayc.k(j9, 0L, tccVar2.d - 1);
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
                Pair i9 = wccVar2.i(vccVar, tccVar2, i, -9223372036854775807L);
                obj = i9.first;
                j2 = ((Long) i9.second).longValue();
                nw8Var = nw8Var2;
                tccVar = tccVar2;
                z7 = z14;
                m77Var2 = m77Var;
                j4 = -9223372036854775807L;
            } else {
                nw8Var = nw8Var2;
                tccVar = tccVar2;
                z7 = z14;
                m77Var2 = m77Var;
                j4 = j2;
            }
            Object obj3 = obj;
            fd7 u = m77Var2.u(nw8Var, wccVar, obj3, j2, z7, z2);
            nw8 nw8Var3 = nw8Var;
            wccVar3 = wccVar;
            int i10 = u.e;
            boolean z16 = i10 == i2 || ((i5 = fd7Var.e) != i2 && i10 >= i5);
            boolean equals = fd7Var.a.equals(obj3);
            boolean z17 = equals && !fd7Var.c() && !u.c() && z16;
            if (!z2 && j9 == j4) {
                Object obj4 = fd7Var.a;
                int i11 = fd7Var.b;
                if (obj4.equals(u.a)) {
                    wccVar3.g(u.a, tccVar);
                    if (fd7Var.c()) {
                        tccVar.g(i11);
                    }
                    if (u.c()) {
                        tccVar.g(u.b);
                    }
                }
            }
            if (z17) {
                u = fd7Var;
            }
            if (!u.c()) {
                if (equals && fd7Var.c()) {
                    wccVar3.g(obj3, tccVar).getClass();
                    fa a = ha.c.a(fd7Var.b);
                    a.getClass();
                    long j12 = nw8Var3.c;
                    if (j12 == -9223372036854775807L || 0 > j12) {
                        int i12 = a.a;
                        int i13 = fd7Var.c;
                        if (i12 > i13 && a.d[i13] == 2) {
                            long j13 = wccVar3.g(obj3, tccVar).d;
                            j5 = j13 != -9223372036854775807L ? Math.min(j13 - j, j2) : j2;
                            j6 = j5;
                        }
                    }
                }
                j5 = j2;
                j6 = j4;
            } else if (u.equals(fd7Var)) {
                j6 = j4;
                j5 = nw8Var3.s;
            } else {
                wccVar3.g(u.a, tccVar);
                if (u.c == tccVar.e(u.b)) {
                    ha haVar = ha.c;
                }
                j6 = j4;
                j5 = 0;
            }
            boolean z18 = (u.equals(nw8Var3.b) && j5 == nw8Var3.s) ? false : true;
            int i14 = wccVar3.b(nw8Var3.b.a) == -1 ? 4 : 3;
            Object obj5 = u.a;
            Object obj6 = nw8Var3.b.a;
            boolean equals2 = obj5.equals(obj6);
            wcc wccVar7 = obj6;
            if (equals2) {
                wccVar7 = obj6;
                if (u.b != -1) {
                    wccVar3.g(u.a, tccVar).getClass();
                    fa a2 = ha.c.a(u.b);
                    int i15 = u.c;
                    int[] iArr = a2.d;
                    if (i15 < iArr.length) {
                        int i16 = iArr[i15];
                        wccVar7 = i15;
                    }
                    i4 = 0;
                    wccVar4 = i15;
                    ie4Var = new ie4(u, j5, j6, z3, z4, z5, z18, (z18 || !z || nw8Var3.a.p() || nw8Var3.a.g(nw8Var3.b.a, tccVar).f) ? false : true, i4);
                }
            }
            i4 = i14;
            wccVar4 = wccVar7;
            ie4Var = new ie4(u, j5, j6, z3, z4, z5, z18, (z18 || !z || nw8Var3.a.p() || nw8Var3.a.g(nw8Var3.b.a, tccVar).f) ? false : true, i4);
        }
        fd7 fd7Var5 = ie4Var.a;
        long j14 = ie4Var.b;
        try {
            if (ie4Var.e) {
                if (this.b0.e != 1) {
                    o0(4);
                }
                N(false, false, false, true);
            }
            hs9[] hs9VarArr2 = this.a;
            int length = hs9VarArr2.length;
            int i17 = 0;
            wcc wccVar8 = wccVar4;
            while (i17 < length) {
                hs9 hs9Var = hs9VarArr2[i17];
                qj0 qj0Var = hs9Var.a;
                boolean equals3 = qj0Var.J.equals(wccVar3);
                if (equals3 == 0) {
                    qj0Var.J = wccVar3;
                    qj0Var.J();
                    qj0Var.z();
                }
                qj0 qj0Var2 = hs9Var.c;
                if (qj0Var2 != null && !qj0Var2.J.equals(wccVar3)) {
                    qj0Var2.J = wccVar3;
                    qj0Var2.J();
                    qj0Var2.z();
                }
                i17++;
                wccVar8 = equals3;
            }
            try {
                if (ie4Var.g) {
                    wcc wccVar9 = wccVar3;
                    if (!wccVar9.p()) {
                        try {
                            for (k77 k77Var = this.K.i; k77Var != null; k77Var = k77Var.m) {
                                if (k77Var.g.a.equals(fd7Var5)) {
                                    k77Var.g = this.K.l(wccVar9, k77Var.g);
                                }
                            }
                            fd7Var2 = fd7Var5;
                            try {
                                j14 = X(fd7Var2, j14, y(), ie4Var.d);
                                nw8 nw8Var4 = this.b0;
                                fd7 fd7Var6 = fd7Var2;
                                C0(wccVar, fd7Var6, nw8Var4.a, nw8Var4.b, !ie4Var.f ? j14 : -9223372036854775807L, false);
                                if (!ie4Var.g || ie4Var.c != this.b0.c) {
                                    long j15 = ie4Var.c;
                                    z12 = ie4Var.h;
                                    if (z12) {
                                        j7 = this.b0.d;
                                        j8 = j14;
                                    } else {
                                        j8 = j14;
                                        j7 = j8;
                                    }
                                    this.b0 = w(fd7Var6, j8, j15, j7, z12, ie4Var.i);
                                }
                                O();
                                Q(wccVar, this.b0.a);
                                this.b0 = this.b0.j(wccVar);
                                if (!wccVar.p()) {
                                    this.p0 = null;
                                }
                                s(false);
                                this.h.j(2);
                            } catch (Throwable th) {
                                th = th;
                                j14 = j14;
                                wccVar5 = wccVar9;
                                nw8 nw8Var5 = this.b0;
                                wcc wccVar10 = nw8Var5.a;
                                fd7 fd7Var7 = nw8Var5.b;
                                fd7 fd7Var8 = fd7Var2;
                                C0(wccVar5, fd7Var8, wccVar10, fd7Var7, !ie4Var.f ? j14 : -9223372036854775807L, false);
                                if (!ie4Var.g) {
                                }
                                long j16 = ie4Var.c;
                                boolean z19 = ie4Var.h;
                                this.b0 = w(fd7Var8, j14, j16, !z19 ? j14 : this.b0.d, z19, ie4Var.i);
                                O();
                                Q(wccVar5, this.b0.a);
                                this.b0 = this.b0.j(wccVar5);
                                if (!wccVar5.p()) {
                                }
                                s(false);
                                this.h.j(2);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            fd7Var2 = fd7Var5;
                        }
                    }
                } else {
                    try {
                        long[] jArr = new long[this.a.length];
                        int i18 = 0;
                        while (true) {
                            hs9VarArr = this.a;
                            if (i18 >= hs9VarArr.length) {
                                break;
                            }
                            jArr[i18] = l(this.K.j[i18], i18);
                            i18++;
                        }
                        long[] jArr2 = new long[hs9VarArr.length];
                        int i19 = 0;
                        while (true) {
                            int length2 = this.a.length;
                            m77Var3 = this.K;
                            if (i19 >= length2) {
                                break;
                            }
                            jArr2[i19] = l(m77Var3.k[i19], i19);
                            i19++;
                        }
                        int x = m77Var3.x(wccVar3, this.q0, jArr, jArr2);
                        if ((x & 1) != 0) {
                            V(false);
                        } else if ((x & 2) != 0) {
                            e();
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        wccVar8 = wccVar3;
                        wccVar5 = wccVar8;
                        fd7Var2 = fd7Var5;
                        nw8 nw8Var52 = this.b0;
                        wcc wccVar102 = nw8Var52.a;
                        fd7 fd7Var72 = nw8Var52.b;
                        fd7 fd7Var82 = fd7Var2;
                        C0(wccVar5, fd7Var82, wccVar102, fd7Var72, !ie4Var.f ? j14 : -9223372036854775807L, false);
                        if (!ie4Var.g || ie4Var.c != this.b0.c) {
                            long j162 = ie4Var.c;
                            boolean z192 = ie4Var.h;
                            this.b0 = w(fd7Var82, j14, j162, !z192 ? j14 : this.b0.d, z192, ie4Var.i);
                        }
                        O();
                        Q(wccVar5, this.b0.a);
                        this.b0 = this.b0.j(wccVar5);
                        if (!wccVar5.p()) {
                            this.p0 = null;
                        }
                        s(false);
                        this.h.j(2);
                        throw th;
                    }
                }
                fd7Var2 = fd7Var5;
                nw8 nw8Var42 = this.b0;
                fd7 fd7Var62 = fd7Var2;
                C0(wccVar, fd7Var62, nw8Var42.a, nw8Var42.b, !ie4Var.f ? j14 : -9223372036854775807L, false);
                if (!ie4Var.g) {
                }
                long j152 = ie4Var.c;
                z12 = ie4Var.h;
                if (z12) {
                }
                this.b0 = w(fd7Var62, j8, j152, j7, z12, ie4Var.i);
                O();
                Q(wccVar, this.b0.a);
                this.b0 = this.b0.j(wccVar);
                if (!wccVar.p()) {
                }
                s(false);
                this.h.j(2);
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Throwable th5) {
            th = th5;
            wccVar5 = wccVar3;
        }
    }

    public final boolean t0(wcc wccVar, fd7 fd7Var) {
        if (fd7Var.c() || wccVar.p()) {
            return false;
        }
        int i = wccVar.g(fd7Var.a, this.w).c;
        vcc vccVar = this.s;
        wccVar.n(i, vccVar);
        return vccVar.a() && vccVar.h && vccVar.e != -9223372036854775807L;
    }

    public final void u(j77 j77Var) {
        k77 k77Var;
        ke4 ke4Var;
        m77 m77Var = this.K;
        k77 k77Var2 = m77Var.l;
        zh3 zh3Var = this.y;
        if (k77Var2 == null || k77Var2.a != j77Var) {
            int i = 0;
            while (true) {
                if (i >= m77Var.q.size()) {
                    k77Var = null;
                    break;
                }
                k77Var = (k77) m77Var.q.get(i);
                if (k77Var.a == j77Var) {
                    break;
                } else {
                    i++;
                }
            }
            if (k77Var != null) {
                alf.q(!k77Var.e);
                float f = zh3Var.j().a;
                nw8 nw8Var = this.b0;
                k77Var.f(f, nw8Var.a, nw8Var.l);
                k77 k77Var3 = m77Var.m;
                if (k77Var3 == null || k77Var3.a != j77Var) {
                    return;
                }
                C();
                return;
            }
            return;
        }
        k77Var2.getClass();
        if (!k77Var2.e) {
            float f2 = zh3Var.j().a;
            nw8 nw8Var2 = this.b0;
            k77Var2.f(f2, nw8Var2.a, nw8Var2.l);
        }
        y0(k77Var2.g.a, k77Var2.o);
        if (k77Var2 == m77Var.i) {
            P(k77Var2.g.b, true);
            alf.q(!y());
            i(m77Var.d().e(), new boolean[this.a.length]);
            a0(k77Var2);
            nw8 nw8Var3 = this.b0;
            fd7 fd7Var = nw8Var3.b;
            long j = k77Var2.g.b;
            ke4Var = this;
            ke4Var.b0 = w(fd7Var, j, nw8Var3.c, j, false, 5);
        } else {
            ke4Var = this;
        }
        ke4Var.B();
    }

    public final void u0() {
        k77 k77Var = this.K.i;
        if (k77Var == null) {
            return;
        }
        dy6 dy6Var = k77Var.o;
        int i = 0;
        while (true) {
            hs9[] hs9VarArr = this.a;
            if (i >= hs9VarArr.length) {
                return;
            }
            if (dy6Var.r(i)) {
                hs9VarArr[i].p();
            }
            i++;
        }
    }

    public final void v(ow8 ow8Var, float f, boolean z, boolean z2) {
        int i;
        if (z) {
            if (z2) {
                this.c0.a(1);
            }
            this.b0 = this.b0.g(ow8Var);
        }
        float f2 = ow8Var.a;
        k77 k77Var = this.K.i;
        while (true) {
            i = 0;
            if (k77Var == null) {
                break;
            }
            ne4[] ne4VarArr = (ne4[]) k77Var.o.d;
            int length = ne4VarArr.length;
            while (i < length) {
                ne4 ne4Var = ne4VarArr[i];
                if (ne4Var != null) {
                    ne4Var.q(f2);
                }
                i++;
            }
            k77Var = k77Var.m;
        }
        hs9[] hs9VarArr = this.a;
        int length2 = hs9VarArr.length;
        while (i < length2) {
            hs9 hs9Var = hs9VarArr[i];
            float f3 = ow8Var.a;
            hs9Var.a.E(f, f3);
            qj0 qj0Var = hs9Var.c;
            if (qj0Var != null) {
                qj0Var.E(f, f3);
            }
            i++;
        }
    }

    public final void v0(boolean z, boolean z2) {
        N(z || !this.l0, false, true, false);
        this.c0.a(z2 ? 1 : 0);
        yh3 yh3Var = this.f;
        ConcurrentHashMap concurrentHashMap = yh3Var.p;
        jx8 jx8Var = this.O;
        xh3 xh3Var = (xh3) concurrentHashMap.get(jx8Var);
        if (xh3Var != null) {
            int i = xh3Var.a - 1;
            xh3Var.a = i;
            if (i == 0) {
                concurrentHashMap.remove(jx8Var);
                yh3Var.d();
            }
        }
        this.T.c(1, this.b0.l);
        o0(1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final nw8 w(fd7 fd7Var, long j, long j2, long j3, boolean z, int i) {
        zq9 zq9Var;
        k77 k77Var;
        boolean z2;
        this.t0 = (!this.t0 && j == this.b0.s && fd7Var.equals(this.b0.b)) ? false : true;
        O();
        nw8 nw8Var = this.b0;
        smc smcVar = nw8Var.h;
        dy6 dy6Var = nw8Var.i;
        List list = nw8Var.j;
        if (this.L.l) {
            k77 k77Var2 = this.K.i;
            if (k77Var2 == null) {
                smcVar = smc.d;
                dy6Var = this.e;
            } else {
                smcVar = k77Var2.n;
                dy6Var = k77Var2.o;
            }
            ne4[] ne4VarArr = (ne4[]) dy6Var.d;
            z06 z06Var = new z06(4);
            boolean z3 = false;
            for (ne4 ne4Var : ne4VarArr) {
                if (ne4Var != null) {
                    qt7 qt7Var = ne4Var.i(0).m;
                    if (qt7Var == null) {
                        z06Var.c(new qt7(new ot7[0]));
                    } else {
                        z06Var.c(qt7Var);
                        z3 = true;
                    }
                }
            }
            if (z3) {
                zq9Var = z06Var.g();
            } else {
                bw4 bw4Var = b16.b;
                zq9Var = zq9.e;
            }
            list = zq9Var;
            if (k77Var2 != null) {
                l77 l77Var = k77Var2.g;
                if (l77Var.d != j2) {
                    k77Var2.g = l77Var.a(j2);
                }
            }
            hs9[] hs9VarArr = this.a;
            if (!y() && (k77Var = this.K.i) != null) {
                dy6 dy6Var2 = k77Var.o;
                int i2 = 0;
                boolean z4 = false;
                while (true) {
                    if (i2 >= hs9VarArr.length) {
                        z2 = true;
                        break;
                    }
                    if (dy6Var2.r(i2)) {
                        if (hs9VarArr[i2].a.b != 1) {
                            z2 = false;
                            break;
                        }
                        if (((gs9[]) dy6Var2.c)[i2].a != 0) {
                            z4 = true;
                        }
                    }
                    i2++;
                }
                boolean z5 = z4 && z2;
                if (z5 != this.n0) {
                    this.n0 = z5;
                    if (!z5 && this.b0.p) {
                        this.h.j(2);
                    }
                }
            }
        } else if (!fd7Var.equals(nw8Var.b)) {
            smcVar = smc.d;
            dy6Var = this.e;
            bw4 bw4Var2 = b16.b;
            list = zq9.e;
        }
        dy6 dy6Var3 = dy6Var;
        List list2 = list;
        smc smcVar2 = smcVar;
        if (z) {
            he4 he4Var = this.c0;
            if (!he4Var.d || he4Var.e == 5) {
                he4Var.a = true;
                he4Var.d = true;
                he4Var.e = i;
            } else {
                alf.f(i == 5);
            }
        }
        nw8 nw8Var2 = this.b0;
        return nw8Var2.d(fd7Var, j, j2, j3, m(nw8Var2.q), smcVar2, dy6Var3, list2);
    }

    public final void w0() {
        zh3 zh3Var = this.y;
        zh3Var.b = false;
        nj2 nj2Var = (nj2) zh3Var.c;
        if (nj2Var.c) {
            nj2Var.a(nj2Var.p());
            nj2Var.c = false;
        }
        for (hs9 hs9Var : this.a) {
            qj0 qj0Var = hs9Var.c;
            qj0 qj0Var2 = hs9Var.a;
            if (hs9.k(qj0Var2)) {
                hs9.b(qj0Var2);
            }
            if (qj0Var != null && qj0Var.n != 0) {
                hs9.b(qj0Var);
            }
        }
    }

    public final void x0() {
        k77 k77Var = this.K.l;
        boolean z = this.i0 || (k77Var != null && k77Var.a.f());
        nw8 nw8Var = this.b0;
        if (z != nw8Var.g) {
            this.b0 = nw8Var.b(z);
        }
    }

    public final boolean y() {
        for (int i = 0; i < this.a.length; i++) {
            m77 m77Var = this.K;
            if (m77Var.i != m77Var.j[i]) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c1 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y0(fd7 fd7Var, dy6 dy6Var) {
        boolean z;
        int length;
        int i;
        k77 k77Var = this.K.l;
        k77Var.getClass();
        m(k77Var.d());
        if (t0(this.b0.a, k77Var.g.a)) {
            long j = this.M.h;
        }
        wcc wccVar = this.b0.a;
        float f = this.y.j().a;
        boolean z2 = this.b0.l;
        ne4[] ne4VarArr = (ne4[]) dy6Var.d;
        yh3 yh3Var = this.f;
        yh3Var.getClass();
        f16 f16Var = yh3Var.o;
        jx8 jx8Var = this.O;
        Integer num = (Integer) f16Var.get(jx8Var.a);
        int intValue = (num == null || num.intValue() == -1) ? yh3Var.l : num.intValue();
        xh3 xh3Var = (xh3) yh3Var.p.get(jx8Var);
        xh3Var.getClass();
        if (intValue == -1) {
            n67 n67Var = wccVar.m(wccVar.g(fd7Var.a, yh3Var.b).c, yh3Var.a, 0L).b.b;
            if (n67Var != null) {
                String scheme = n67Var.a.getScheme();
                if (TextUtils.isEmpty(scheme) || yh3.r.contains(scheme)) {
                    z = true;
                    length = ne4VarArr.length;
                    i = 0;
                    int i2 = 0;
                    while (true) {
                        int i3 = 13107200;
                        if (i >= length) {
                            ne4 ne4Var = ne4VarArr[i];
                            if (ne4Var != null) {
                                switch (ne4Var.c().c) {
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
                                        qf8.d();
                                        break;
                                }
                                return;
                            }
                            i++;
                        } else {
                            intValue = ayc.j(i2, 13107200, 210239488);
                        }
                    }
                }
            }
            z = false;
            length = ne4VarArr.length;
            i = 0;
            int i22 = 0;
            while (true) {
                int i32 = 13107200;
                if (i >= length) {
                }
                i++;
            }
        }
        xh3Var.c = intValue;
        yh3Var.d();
    }

    public final boolean z(int i, fd7 fd7Var) {
        m77 m77Var = this.K;
        k77 k77Var = m77Var.k[i];
        if (k77Var == null || !k77Var.g.a.equals(fd7Var)) {
            return false;
        }
        return this.a[i].h(m77Var.k[i]);
    }

    public final void z0(List list, int i, int i2) {
        this.c0.a(1);
        sd7 sd7Var = this.L;
        sd7Var.getClass();
        ArrayList arrayList = sd7Var.c;
        alf.f(i >= 0 && i <= i2 && i2 <= arrayList.size());
        alf.f(list.size() == i2 - i);
        for (int i3 = i; i3 < i2; i3++) {
            ((rd7) arrayList.get(i3)).a.t((s67) list.get(i3 - i));
        }
        t(sd7Var.b(), false);
    }
}
