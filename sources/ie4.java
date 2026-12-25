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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ie4 implements Handler.Callback, t67, izc {
    public static final long A0 = swc.n0(10000);
    public final ArrayList H;
    public final yzb I;
    public final od4 J;
    public final x67 K;
    public final dd7 L;
    public final uh3 M;
    public final short N;
    public final jw8 O;
    public final boolean P;
    public final lf3 Q;
    public final a0c R;
    public final boolean S;
    public final p20 T;
    public boolean U;
    public jga V;
    public jca W;
    public boolean X;
    public boolean Y;
    public he4 Z;
    public final hr9[] a;
    public int a0;
    public final qj0[] b;
    public nv8 b0;
    public final boolean[] c;
    public fe4 c0;
    public final ij3 d;
    public boolean d0;
    public final rlc e;
    public boolean e0;
    public final wh3 f;
    public boolean f0;
    public boolean g0;
    public final a0c h;
    public long h0;
    public boolean i0;
    public int j0;
    public boolean k0;
    public boolean l0;
    public boolean m0;
    public final l7g n;
    public boolean n0;
    public int o0;
    public he4 p0;
    public long q0;
    public final Looper r;
    public long r0;
    public final kbc s;
    public int s0;
    public boolean t0;
    public hd4 u0;
    public long v0;
    public final ibc w;
    public jd4 w0;
    public final long x;
    public long x0;
    public final xh3 y;
    public boolean y0;
    public float z0;

    /* JADX WARN: Type inference failed for: r9v5, types: [int, short] */
    public ie4(Context context, qj0[] qj0VarArr, qj0[] qj0VarArr2, ij3 ij3Var, rlc rlcVar, wh3 wh3Var, wf3 wf3Var, int i, boolean z, lf3 lf3Var, jga jgaVar, uh3 uh3Var, long j, boolean z2, Looper looper, yzb yzbVar, od4 od4Var, jw8 jw8Var, final izc izcVar, boolean z3) {
        jd4 jd4Var = jd4.a;
        this.x0 = -9223372036854775807L;
        this.J = od4Var;
        this.d = ij3Var;
        this.e = rlcVar;
        this.f = wh3Var;
        this.j0 = i;
        this.k0 = z;
        this.V = jgaVar;
        this.M = uh3Var;
        this.N = (int) j;
        this.e0 = false;
        this.P = z2;
        this.I = yzbVar;
        this.O = jw8Var;
        this.w0 = jd4Var;
        this.Q = lf3Var;
        this.z0 = 1.0f;
        this.W = jca.b;
        this.U = z3;
        this.v0 = -9223372036854775807L;
        this.h0 = -9223372036854775807L;
        this.x = wh3Var.n;
        hbc hbcVar = lbc.a;
        nv8 k = nv8.k(rlcVar);
        this.b0 = k;
        this.c0 = new fe4(k);
        this.b = new qj0[qj0VarArr.length];
        this.c = new boolean[qj0VarArr.length];
        ij3Var.getClass();
        this.a = new hr9[qj0VarArr.length];
        boolean z4 = false;
        for (int i2 = 0; i2 < qj0VarArr.length; i2++) {
            qj0 qj0Var = qj0VarArr[i2];
            qj0Var.e = i2;
            qj0Var.f = jw8Var;
            qj0Var.h = yzbVar;
            this.b[i2] = qj0Var;
            qj0 qj0Var2 = this.b[i2];
            synchronized (qj0Var2.a) {
                qj0Var2.M = ij3Var;
            }
            qj0 qj0Var3 = qj0VarArr2[i2];
            if (qj0Var3 != null) {
                qj0Var3.e = i2;
                qj0Var3.f = jw8Var;
                qj0Var3.h = yzbVar;
                z4 = true;
            }
            this.a[i2] = new hr9(qj0VarArr[i2], qj0Var3, i2);
        }
        this.S = z4;
        this.y = new xh3(this, yzbVar);
        this.H = new ArrayList();
        this.s = new kbc();
        this.w = new ibc();
        tjf.q(ij3Var.a == null);
        ij3Var.a = this;
        ij3Var.b = wf3Var;
        ij3Var.g = ij3Var.f;
        this.t0 = true;
        a0c a = yzbVar.a(looper, null);
        this.R = a;
        this.K = new x67(lf3Var, a, new yx3((Object) this, (byte) 17), qj0VarArr.length);
        this.L = new dd7(this, lf3Var, a, jw8Var, wf3Var);
        l7g l7gVar = new l7g((byte) 3);
        this.n = l7gVar;
        Looper p = l7gVar.p();
        this.r = p;
        a0c a2 = yzbVar.a(p, this);
        this.h = a2;
        this.T = new p20(context, p, this);
        a2.c(35, new izc() { // from class: ae4
            @Override // izc
            public final void a(long j2, long j3, gx4 gx4Var, MediaFormat mediaFormat) {
                izcVar.a(j2, j3, gx4Var, mediaFormat);
                ie4.this.a(j2, j3, gx4Var, mediaFormat);
            }
        }).b();
        a2.c(39, new be4(this)).b();
    }

    public static Pair S(lbc lbcVar, he4 he4Var, boolean z, int i, boolean z2, kbc kbcVar, ibc ibcVar) {
        int T;
        lbc lbcVar2 = he4Var.a;
        if (lbcVar.p()) {
            return null;
        }
        lbc lbcVar3 = lbcVar2.p() ? lbcVar : lbcVar2;
        try {
            Pair i2 = lbcVar3.i(kbcVar, ibcVar, he4Var.b, he4Var.c);
            if (!lbcVar.equals(lbcVar3)) {
                if (lbcVar.b(i2.first) == -1) {
                    if (!z || (T = T(kbcVar, ibcVar, i, z2, i2.first, lbcVar3, lbcVar)) == -1) {
                        return null;
                    }
                    return lbcVar.i(kbcVar, ibcVar, T, -9223372036854775807L);
                }
                if (lbcVar3.g(i2.first, ibcVar).f && lbcVar3.m(ibcVar.c, kbcVar, 0L).m == lbcVar3.b(i2.first)) {
                    return lbcVar.i(kbcVar, ibcVar, lbcVar.g(i2.first, ibcVar).c, he4Var.c);
                }
            }
            return i2;
        } catch (IndexOutOfBoundsException unused) {
            return null;
        }
    }

    public static int T(kbc kbcVar, ibc ibcVar, int i, boolean z, Object obj, lbc lbcVar, lbc lbcVar2) {
        kbc kbcVar2 = kbcVar;
        lbc lbcVar3 = lbcVar;
        Object obj2 = lbcVar3.m(lbcVar3.g(obj, ibcVar).c, kbcVar, 0L).a;
        for (int i2 = 0; i2 < lbcVar2.o(); i2++) {
            if (lbcVar2.m(i2, kbcVar, 0L).a.equals(obj2)) {
                return i2;
            }
        }
        int b = lbcVar3.b(obj);
        int h = lbcVar3.h();
        int i3 = -1;
        int i4 = 0;
        while (i4 < h && i3 == -1) {
            lbc lbcVar4 = lbcVar3;
            int d = lbcVar4.d(b, ibcVar, kbcVar2, i, z);
            if (d == -1) {
                break;
            }
            i3 = lbcVar2.b(lbcVar4.l(d));
            i4++;
            lbcVar3 = lbcVar4;
            b = d;
            kbcVar2 = kbcVar;
        }
        if (i3 == -1) {
            return -1;
        }
        return lbcVar2.f(i3, ibcVar, false).c;
    }

    public static boolean x(v67 v67Var) {
        if (v67Var != null) {
            try {
                uy6 uy6Var = v67Var.a;
                if (v67Var.e) {
                    for (caa caaVar : v67Var.c) {
                        if (caaVar != null) {
                            caaVar.g();
                        }
                    }
                } else {
                    uy6Var.k();
                }
                if ((!v67Var.e ? 0L : uy6Var.h()) != Long.MIN_VALUE) {
                    return true;
                }
            } catch (IOException unused) {
            }
        }
        return false;
    }

    public final boolean A() {
        v67 v67Var = this.K.i;
        long j = v67Var.g.e;
        if (v67Var.e) {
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
        nv8 nv8Var = this.b0;
        if (nv8Var.l == z2 && nv8Var.n == i2 && nv8Var.m == i3) {
            return;
        }
        this.b0 = nv8Var.e(i3, i2, z2);
        D0(false, false);
        x67 x67Var = this.K;
        for (v67 v67Var = x67Var.i; v67Var != null; v67Var = v67Var.m) {
            for (le4 le4Var : (le4[]) v67Var.o.d) {
                if (le4Var != null) {
                    le4Var.h(z2);
                }
            }
        }
        if (!s0()) {
            w0();
            B0();
            nv8 nv8Var2 = this.b0;
            if (nv8Var2.p) {
                this.b0 = nv8Var2.i(false);
            }
            x67Var.r(this.q0);
            return;
        }
        int i4 = this.b0.e;
        a0c a0cVar = this.h;
        if (i4 != 3) {
            if (i4 == 2) {
                a0cVar.j(2);
            }
        } else {
            xh3 xh3Var = this.y;
            xh3Var.b = true;
            ((lj2) xh3Var.c).c();
            u0();
            a0cVar.j(2);
        }
    }

    public final void B() {
        boolean c;
        if (x(this.K.l)) {
            v67 v67Var = this.K.l;
            long m = m(!v67Var.e ? 0L : v67Var.a.h());
            v67 v67Var2 = this.K.i;
            long j = t0(this.b0.a, v67Var.g.a) ? this.M.h : -9223372036854775807L;
            jw8 jw8Var = this.O;
            lbc lbcVar = this.b0.a;
            qc7 qc7Var = v67Var.g.a;
            float f = this.y.j().a;
            boolean z = this.b0.l;
            kn6 kn6Var = new kn6(jw8Var, lbcVar, qc7Var, m, f, this.g0, j);
            c = this.f.c(kn6Var);
            v67 v67Var3 = this.K.i;
            if (!c && v67Var3.e && m < 500000 && this.x > 0) {
                v67Var3.a.n(this.b0.s);
                c = this.f.c(kn6Var);
            }
        } else {
            c = false;
        }
        this.i0 = c;
        if (c) {
            v67 v67Var4 = this.K.l;
            v67Var4.getClass();
            bo6 bo6Var = new bo6();
            bo6Var.a = this.q0 - v67Var4.p;
            float f2 = this.y.j().a;
            tjf.f(f2 > 0.0f || f2 == -3.4028235E38f);
            bo6Var.b = f2;
            long j2 = this.h0;
            tjf.f(j2 >= 0 || j2 == -9223372036854775807L);
            bo6Var.c = j2;
            co6 co6Var = new co6(bo6Var);
            tjf.q(v67Var4.m == null);
            v67Var4.a.t(co6Var);
        }
        x0();
    }

    public final void B0() {
        long j;
        float f;
        long k;
        v67 v67Var = this.K.i;
        if (v67Var != null) {
            long p = v67Var.e ? v67Var.a.p() : -9223372036854775807L;
            if (p != -9223372036854775807L) {
                if (!v67Var.g()) {
                    this.K.s(v67Var);
                    e();
                    s(false);
                    B();
                }
                P(p, true);
                if (p != this.b0.s) {
                    nv8 nv8Var = this.b0;
                    this.b0 = w(nv8Var.b, p, nv8Var.c, p, true, 5);
                }
            } else {
                xh3 xh3Var = this.y;
                boolean y = y();
                lj2 lj2Var = (lj2) xh3Var.c;
                qj0 qj0Var = (qj0) xh3Var.e;
                if (qj0Var == null || qj0Var.l() || ((y && ((qj0) xh3Var.e).n != 2) || (!((qj0) xh3Var.e).m() && (y || ((qj0) xh3Var.e).k())))) {
                    xh3Var.a = true;
                    if (xh3Var.b) {
                        lj2Var.c();
                    }
                } else {
                    tz6 tz6Var = (tz6) xh3Var.f;
                    tz6Var.getClass();
                    long p2 = tz6Var.p();
                    if (xh3Var.a) {
                        if (p2 >= lj2Var.p()) {
                            xh3Var.a = false;
                            if (xh3Var.b) {
                                lj2Var.c();
                            }
                        } else if (lj2Var.c) {
                            lj2Var.a(lj2Var.p());
                            lj2Var.c = false;
                        }
                    }
                    lj2Var.a(p2);
                    ov8 j2 = tz6Var.j();
                    if (!j2.equals((ov8) lj2Var.e)) {
                        lj2Var.b(j2);
                        ((ie4) xh3Var.d).h.c(16, j2).b();
                    }
                }
                long p3 = xh3Var.p();
                this.q0 = p3;
                long j3 = p3 - v67Var.p;
                long j4 = this.b0.s;
                if (!this.H.isEmpty() && !this.b0.b.c()) {
                    if (this.t0) {
                        this.t0 = false;
                    }
                    nv8 nv8Var2 = this.b0;
                    nv8Var2.a.b(nv8Var2.b.a);
                    int min = Math.min(this.s0, this.H.size());
                    if (min > 0 && this.H.get(min - 1) != null) {
                        qac.n();
                        return;
                    } else {
                        if (min < this.H.size() && this.H.get(min) != null) {
                            qac.n();
                            return;
                        }
                        this.s0 = min;
                    }
                }
                if (this.y.s()) {
                    boolean z = !this.c0.d;
                    nv8 nv8Var3 = this.b0;
                    this.b0 = w(nv8Var3.b, j3, nv8Var3.c, j3, z, 6);
                } else {
                    nv8 nv8Var4 = this.b0;
                    nv8Var4.s = j3;
                    nv8Var4.t = SystemClock.elapsedRealtime();
                }
            }
            this.b0.q = this.K.l.d();
            nv8 nv8Var5 = this.b0;
            nv8Var5.r = m(nv8Var5.q);
            nv8 nv8Var6 = this.b0;
            if (nv8Var6.l && nv8Var6.e == 3 && t0(nv8Var6.a, nv8Var6.b)) {
                nv8 nv8Var7 = this.b0;
                float f2 = 1.0f;
                if (nv8Var7.o.a == 1.0f) {
                    uh3 uh3Var = this.M;
                    long j5 = j(nv8Var7.a, nv8Var7.b.a, nv8Var7.s);
                    long j6 = this.b0.r;
                    if (uh3Var.c != -9223372036854775807L) {
                        long j7 = j5 - j6;
                        long j8 = uh3Var.m;
                        if (j8 == -9223372036854775807L) {
                            uh3Var.m = j7;
                            uh3Var.n = 0L;
                        } else {
                            uh3Var.m = Math.max(j7, (long) ((j7 * 9.999871E-4f) + (j8 * 0.999f)));
                            uh3Var.n = (long) ((9.999871E-4f * Math.abs(j7 - r9)) + (uh3Var.n * 0.999f));
                        }
                        if (uh3Var.l != -9223372036854775807L) {
                            j = 1000;
                            if (SystemClock.elapsedRealtime() - uh3Var.l < 1000) {
                                f2 = uh3Var.k;
                            }
                        } else {
                            j = 1000;
                        }
                        uh3Var.l = SystemClock.elapsedRealtime();
                        long j9 = (uh3Var.n * 3) + uh3Var.m;
                        if (uh3Var.h > j9) {
                            float X = swc.X(j);
                            f = 1.0E-7f;
                            long[] jArr = {j9, uh3Var.e, uh3Var.h - (((long) ((uh3Var.k - 1.0f) * X)) + ((long) ((uh3Var.i - 1.0f) * X)))};
                            k = jArr[0];
                            for (int i = 1; i < 3; i++) {
                                long j10 = jArr[i];
                                if (j10 > k) {
                                    k = j10;
                                }
                            }
                            uh3Var.h = k;
                        } else {
                            f = 1.0E-7f;
                            k = swc.k(j5 - ((long) (Math.max(0.0f, uh3Var.k - 1.0f) / 1.0E-7f)), uh3Var.h, j9);
                            uh3Var.h = k;
                            long j11 = uh3Var.g;
                            if (j11 != -9223372036854775807L && k > j11) {
                                uh3Var.h = j11;
                                k = j11;
                            }
                        }
                        long j12 = j5 - k;
                        if (Math.abs(j12) < uh3Var.a) {
                            uh3Var.k = 1.0f;
                        } else {
                            f2 = swc.i((f * j12) + 1.0f, uh3Var.j, uh3Var.i);
                            uh3Var.k = f2;
                        }
                    }
                    if (this.y.j().a != f2) {
                        ov8 ov8Var = new ov8(f2, this.b0.o.b);
                        this.h.i(16);
                        this.y.b(ov8Var);
                        v(this.b0.o, this.y.j().a, false, false);
                    }
                }
            }
        }
    }

    public final void C() {
        x67 x67Var = this.K;
        x67Var.p();
        v67 v67Var = x67Var.m;
        if (v67Var != null) {
            uy6 uy6Var = v67Var.a;
            if ((!v67Var.d || v67Var.e) && !uy6Var.f()) {
                lbc lbcVar = this.b0.a;
                if (v67Var.e) {
                    uy6Var.v();
                }
                Iterator it = this.f.p.values().iterator();
                while (it.hasNext()) {
                    if (((vh3) it.next()).b) {
                        return;
                    }
                }
                if (!v67Var.d) {
                    long j = v67Var.g.b;
                    v67Var.d = true;
                    uy6Var.q(this, j);
                    return;
                }
                bo6 bo6Var = new bo6();
                bo6Var.a = this.q0 - v67Var.p;
                float f = this.y.j().a;
                tjf.f(f > 0.0f || f == -3.4028235E38f);
                bo6Var.b = f;
                long j2 = this.h0;
                tjf.f(j2 >= 0 || j2 == -9223372036854775807L);
                bo6Var.c = j2;
                co6 co6Var = new co6(bo6Var);
                tjf.q(v67Var.m == null);
                uy6Var.t(co6Var);
            }
        }
    }

    public final void C0(lbc lbcVar, qc7 qc7Var, lbc lbcVar2, qc7 qc7Var2, long j, boolean z) {
        boolean t0 = t0(lbcVar, qc7Var);
        Object obj = qc7Var.a;
        if (!t0) {
            ov8 ov8Var = qc7Var.c() ? ov8.d : this.b0.o;
            xh3 xh3Var = this.y;
            if (xh3Var.j().equals(ov8Var)) {
                return;
            }
            this.h.i(16);
            xh3Var.b(ov8Var);
            v(this.b0.o, ov8Var.a, false, false);
            return;
        }
        ibc ibcVar = this.w;
        int i = lbcVar.g(obj, ibcVar).c;
        kbc kbcVar = this.s;
        lbcVar.n(i, kbcVar);
        x57 x57Var = kbcVar.i;
        String str = swc.a;
        uh3 uh3Var = this.M;
        uh3Var.getClass();
        uh3Var.c = swc.X(x57Var.a);
        uh3Var.f = swc.X(x57Var.b);
        uh3Var.g = swc.X(x57Var.c);
        float f = x57Var.d;
        if (f == -3.4028235E38f) {
            f = 0.97f;
        }
        uh3Var.j = f;
        float f2 = x57Var.e;
        if (f2 == -3.4028235E38f) {
            f2 = 1.03f;
        }
        uh3Var.i = f2;
        if (f == 1.0f && f2 == 1.0f) {
            uh3Var.c = -9223372036854775807L;
        }
        uh3Var.a();
        if (j != -9223372036854775807L) {
            uh3Var.d = j(lbcVar, obj, j);
            uh3Var.a();
            return;
        }
        if (!Objects.equals(!lbcVar2.p() ? lbcVar2.m(lbcVar2.g(qc7Var2.a, ibcVar).c, kbcVar, 0L).a : null, kbcVar.a) || z) {
            uh3Var.d = -9223372036854775807L;
            uh3Var.a();
        }
    }

    public final void D(int i) {
        fe4 fe4Var = this.c0;
        nv8 nv8Var = this.b0;
        boolean z = fe4Var.a | (fe4Var.b != nv8Var);
        fe4Var.a = z;
        fe4Var.b = nv8Var;
        if (z) {
            if (!nv8Var.a.p()) {
                nv8 nv8Var2 = this.b0;
                boolean z2 = nv8Var2.a.b(nv8Var2.b.a) != -1;
                Locale locale = Locale.US;
                nv8 nv8Var3 = this.b0;
                tjf.p(String.format(locale, "periodUid %s not found in timeline %s with size %d triggered by msg %d", nv8Var3.b.a, nv8Var3.a.getClass().getName(), Integer.valueOf(this.b0.a.o()), Integer.valueOf(i)), z2);
            }
            fe4 fe4Var2 = this.c0;
            yd4 yd4Var = this.J.b;
            yd4Var.j.f(new h34(yd4Var, fe4Var2, (byte) 10));
            this.c0 = new fe4(this.b0);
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
        hr9 hr9Var = this.a[i];
        try {
            v67 v67Var = this.K.i;
            v67Var.getClass();
            qj0 d = hr9Var.d(v67Var);
            d.getClass();
            caa caaVar = d.r;
            caaVar.getClass();
            caaVar.g();
        } catch (IOException | RuntimeException e) {
            byte b = hr9Var.a.b;
            if (b != 3 && b != 5) {
                throw e;
            }
            rlc rlcVar = this.K.i.o;
            b2e.e("ExoPlayerImplInternal", "Disabling track due to error: ".concat(gx4.d(((le4[]) rlcVar.d)[i].n())), e);
            rlc rlcVar2 = new rlc((gr9[]) ((gr9[]) rlcVar.c).clone(), (le4[]) ((le4[]) rlcVar.d).clone(), (tlc) rlcVar.e, (w35) rlcVar.f);
            ((gr9[]) rlcVar2.c)[i] = null;
            ((le4[]) rlcVar2.d)[i] = null;
            f(i);
            v67 v67Var2 = this.K.i;
            v67Var2.a(rlcVar2, this.b0.s, false, new boolean[v67Var2.j.length]);
        }
    }

    public final void F(int i, boolean z) {
        boolean[] zArr = this.c;
        if (zArr[i] != z) {
            zArr[i] = z;
            this.R.f(new zd4((Object) this, i, z, (byte) 0));
        }
    }

    public final void G() {
        t(this.L.b(), true);
    }

    public final void H(ee4 ee4Var) {
        lbc b;
        this.c0.a(1);
        int i = ee4Var.a;
        int i2 = ee4Var.b;
        int i3 = ee4Var.c;
        k2b k2bVar = ee4Var.d;
        dd7 dd7Var = this.L;
        ArrayList arrayList = dd7Var.c;
        tjf.f(i >= 0 && i <= i2 && i2 <= arrayList.size() && i3 >= 0);
        dd7Var.k = k2bVar;
        if (i == i2 || i == i3) {
            b = dd7Var.b();
        } else {
            int min = Math.min(i, i3);
            int max = Math.max(((i2 - i) + i3) - 1, i2 - 1);
            int i4 = ((cd7) arrayList.get(min)).d;
            swc.W(i, i2, i3, arrayList);
            while (min <= max) {
                cd7 cd7Var = (cd7) arrayList.get(min);
                cd7Var.d = i4;
                i4 += cd7Var.a.o.e.o();
                min++;
            }
            b = dd7Var.b();
        }
        t(b, false);
    }

    public final void I() {
        this.c0.a(1);
        N(false, false, false, true);
        wh3 wh3Var = this.f;
        ConcurrentHashMap concurrentHashMap = wh3Var.p;
        long id = Thread.currentThread().getId();
        long j = wh3Var.q;
        tjf.p("Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper).", j == -1 || j == id);
        wh3Var.q = id;
        jw8 jw8Var = this.O;
        vh3 vh3Var = (vh3) concurrentHashMap.get(jw8Var);
        if (vh3Var == null) {
            vh3 vh3Var2 = new vh3();
            vh3Var2.a = 1;
            concurrentHashMap.put(jw8Var, vh3Var2);
        } else {
            vh3Var.a++;
        }
        vh3 vh3Var3 = (vh3) concurrentHashMap.get(jw8Var);
        vh3Var3.getClass();
        Integer num = (Integer) wh3Var.o.get(jw8Var.a);
        int intValue = (num == null || num.intValue() == -1) ? wh3Var.l : num.intValue();
        if (intValue == -1) {
            intValue = 13107200;
        }
        vh3Var3.c = intValue;
        vh3Var3.b = false;
        o0(this.b0.a.p() ? 4 : 2);
        nv8 nv8Var = this.b0;
        boolean z = nv8Var.l;
        A0(this.T.c(nv8Var.e, z), nv8Var.n, nv8Var.m, z);
        dd7 dd7Var = this.L;
        ArrayList arrayList = dd7Var.c;
        tjf.q(!dd7Var.l);
        for (int i = 0; i < arrayList.size(); i++) {
            cd7 cd7Var = (cd7) arrayList.get(i);
            dd7Var.e(cd7Var);
            dd7Var.h.add(cd7Var);
        }
        dd7Var.l = true;
        this.h.j(2);
    }

    public final void J(lw2 lw2Var) {
        y6b y6bVar;
        try {
            N(true, false, true, false);
            K();
            wh3 wh3Var = this.f;
            jw8 jw8Var = this.O;
            ConcurrentHashMap concurrentHashMap = wh3Var.p;
            vh3 vh3Var = (vh3) concurrentHashMap.get(jw8Var);
            if (vh3Var != null) {
                int i = vh3Var.a - 1;
                vh3Var.a = i;
                if (i == 0) {
                    concurrentHashMap.remove(jw8Var);
                    wh3Var.d();
                }
            }
            if (wh3Var.p.isEmpty()) {
                wh3Var.q = -1L;
            }
            p20 p20Var = this.T;
            p20Var.c = null;
            p20Var.a();
            p20Var.b(0);
            ij3 ij3Var = this.d;
            if (ij3Var.h != null) {
                tjf.p("DefaultTrackSelector is accessed on the wrong thread.", Thread.currentThread().equals(ij3Var.h));
            }
            if (Build.VERSION.SDK_INT >= 32 && (y6bVar = ij3Var.i) != null) {
                y6bVar.e();
                ij3Var.i = null;
            }
            ij3Var.a = null;
            ij3Var.b = null;
            o0(1);
        } finally {
            this.h.h();
            this.n.r();
            lw2Var.e();
        }
    }

    public final void K() {
        for (int i = 0; i < this.a.length; i++) {
            qj0 qj0Var = this.b[i];
            synchronized (qj0Var.a) {
                qj0Var.M = null;
            }
            hr9 hr9Var = this.a[i];
            qj0 qj0Var2 = hr9Var.a;
            tjf.q(qj0Var2.n == 0);
            qj0Var2.t();
            hr9Var.e = false;
            qj0 qj0Var3 = hr9Var.c;
            if (qj0Var3 != null) {
                tjf.q(qj0Var3.n == 0);
                qj0Var3.t();
                hr9Var.f = false;
            }
        }
    }

    public final void L(int i, int i2, k2b k2bVar) {
        this.c0.a(1);
        dd7 dd7Var = this.L;
        dd7Var.getClass();
        tjf.f(i >= 0 && i <= i2 && i2 <= dd7Var.c.size());
        dd7Var.k = k2bVar;
        dd7Var.f(i, i2);
        t(dd7Var.b(), false);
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
        x67 x67Var = this.K;
        v67 v67Var = x67Var.i;
        v67 f2 = x67Var.f();
        rlc rlcVar = null;
        v67 v67Var2 = v67Var;
        boolean z2 = true;
        while (v67Var2 != null && v67Var2.e) {
            nv8 nv8Var = this.b0;
            rlc j = v67Var2.j(f, nv8Var.a, nv8Var.l);
            rlc rlcVar2 = v67Var2 == this.K.i ? j : rlcVar;
            rlc rlcVar3 = v67Var2.o;
            le4[] le4VarArr = (le4[]) j.d;
            boolean z3 = false;
            if (((le4[]) rlcVar3.d).length == le4VarArr.length) {
                int i3 = 0;
                while (i3 < le4VarArr.length) {
                    if (j.p(rlcVar3, i3)) {
                        i3++;
                        rlcVar2 = rlcVar2;
                        j = j;
                    }
                }
                rlc rlcVar4 = rlcVar2;
                if (v67Var2 == f2) {
                    z2 = false;
                }
                v67Var2 = v67Var2.m;
                rlcVar = rlcVar4;
            }
            x67 x67Var2 = this.K;
            if (z2) {
                v67 v67Var3 = x67Var2.i;
                boolean z4 = (x67Var2.s(v67Var3) & 1) != 0;
                boolean[] zArr = new boolean[this.a.length];
                rlcVar2.getClass();
                long a = v67Var3.a(rlcVar2, this.b0.s, z4, zArr);
                nv8 nv8Var2 = this.b0;
                if (nv8Var2.e == 4 || a == nv8Var2.s) {
                    z = false;
                } else {
                    z = false;
                    z3 = true;
                }
                nv8 nv8Var3 = this.b0;
                boolean z5 = z;
                i = 4;
                this.b0 = w(nv8Var3.b, a, nv8Var3.c, nv8Var3.d, z3, 5);
                if (z3) {
                    P(a, true);
                }
                e();
                boolean[] zArr2 = new boolean[this.a.length];
                int i4 = z5;
                while (true) {
                    hr9[] hr9VarArr = this.a;
                    if (i4 >= hr9VarArr.length) {
                        break;
                    }
                    int c = hr9VarArr[i4].c();
                    zArr2[i4] = this.a[i4].j();
                    hr9 hr9Var = this.a[i4];
                    caa caaVar = v67Var3.c[i4];
                    xh3 xh3Var = this.y;
                    long j2 = this.q0;
                    boolean z6 = zArr[i4];
                    qj0 qj0Var = hr9Var.a;
                    if (hr9.k(qj0Var)) {
                        if (caaVar != qj0Var.r) {
                            hr9Var.a(qj0Var, xh3Var);
                        } else if (z6) {
                            qj0Var.D(j2, z5, true);
                        }
                    }
                    qj0 qj0Var2 = hr9Var.c;
                    if (qj0Var2 != null && hr9.k(qj0Var2)) {
                        if (caaVar != qj0Var2.r) {
                            hr9Var.a(qj0Var2, xh3Var);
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
                a0(v67Var3);
            } else {
                i = 4;
                x67Var2.s(v67Var2);
                if (v67Var2.e) {
                    long max = Math.max(v67Var2.g.b, this.q0 - v67Var2.p);
                    if (this.S) {
                        int i5 = 0;
                        while (true) {
                            hr9[] hr9VarArr2 = this.a;
                            if (i5 < hr9VarArr2.length) {
                                if (this.K.k[i5] == v67Var2 && hr9VarArr2[i5].h(v67Var2)) {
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
                    v67Var2.a(j, max, false, new boolean[v67Var2.j.length]);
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
        lbc lbcVar;
        lbc lbcVar2;
        qc7 qc7Var;
        ilc ilcVar;
        rlc rlcVar;
        List list;
        this.h.i(2);
        this.Y = false;
        if (this.Z != null) {
            this.c0.a(1);
            this.Z = null;
        }
        this.u0 = null;
        D0(false, true);
        xh3 xh3Var = this.y;
        xh3Var.b = false;
        lj2 lj2Var = (lj2) xh3Var.c;
        if (lj2Var.c) {
            lj2Var.a(lj2Var.p());
            lj2Var.c = false;
        }
        this.q0 = 1000000000000L;
        for (int i = 0; i < this.a.length; i++) {
            try {
                f(i);
            } catch (hd4 | RuntimeException e) {
                b2e.e("ExoPlayerImplInternal", "Disable failed.", e);
            }
        }
        this.x0 = -9223372036854775807L;
        if (z) {
            for (hr9 hr9Var : this.a) {
                try {
                    hr9Var.n();
                } catch (RuntimeException e2) {
                    b2e.e("ExoPlayerImplInternal", "Reset failed.", e2);
                }
            }
        }
        this.o0 = 0;
        nv8 nv8Var = this.b0;
        qc7 qc7Var2 = nv8Var.b;
        long j4 = nv8Var.s;
        if (!this.b0.b.c()) {
            nv8 nv8Var2 = this.b0;
            ibc ibcVar = this.w;
            qc7 qc7Var3 = nv8Var2.b;
            lbc lbcVar3 = nv8Var2.a;
            if (!lbcVar3.p() && !lbcVar3.g(qc7Var3.a, ibcVar).f) {
                j = this.b0.s;
                if (z2) {
                    j2 = j4;
                    j3 = j;
                    z5 = false;
                } else {
                    this.p0 = null;
                    Pair k = k(this.b0.a);
                    qc7Var2 = (qc7) k.first;
                    long longValue = ((Long) k.second).longValue();
                    z5 = qc7Var2.equals(this.b0.b) ? false : true;
                    j2 = longValue;
                    j3 = -9223372036854775807L;
                }
                this.K.b();
                this.i0 = false;
                lbcVar = this.b0.a;
                if (z3 || !(lbcVar instanceof sw8)) {
                    lbcVar2 = lbcVar;
                } else {
                    sw8 sw8Var = (sw8) lbcVar;
                    k2b k2bVar = this.L.k;
                    lbc[] lbcVarArr = sw8Var.k;
                    lbc[] lbcVarArr2 = new lbc[lbcVarArr.length];
                    for (int i2 = 0; i2 < lbcVarArr.length; i2++) {
                        lbcVarArr2[i2] = new rw8(lbcVarArr[i2]);
                    }
                    lbcVar2 = new sw8(lbcVarArr2, sw8Var.l, k2bVar);
                    if (qc7Var2.b != -1) {
                        lbcVar2.g(qc7Var2.a, this.w);
                        int i3 = this.w.c;
                        kbc kbcVar = this.s;
                        lbcVar2.m(i3, kbcVar, 0L);
                        if (kbcVar.a()) {
                            qc7Var = new qc7(qc7Var2.d, qc7Var2.a);
                            nv8 nv8Var3 = this.b0;
                            int i4 = nv8Var3.e;
                            hd4 hd4Var = z4 ? null : nv8Var3.f;
                            if (z5) {
                                ilcVar = ilc.d;
                                rlcVar = this.e;
                                zv4 zv4Var = x06.b;
                                list = zp9.e;
                            } else {
                                ilcVar = nv8Var3.h;
                                rlcVar = nv8Var3.i;
                                list = nv8Var3.j;
                            }
                            this.b0 = new nv8(lbcVar2, qc7Var, j3, j2, i4, hd4Var, false, ilcVar, rlcVar, list, qc7Var, nv8Var3.l, nv8Var3.m, nv8Var3.n, nv8Var3.o, j2, 0L, j2, 0L, false);
                            if (z3) {
                                x67 x67Var = this.K;
                                if (!x67Var.q.isEmpty()) {
                                    ArrayList arrayList = new ArrayList();
                                    for (int i5 = 0; i5 < x67Var.q.size(); i5++) {
                                        ((v67) x67Var.q.get(i5)).i();
                                    }
                                    x67Var.q = arrayList;
                                    x67Var.m = null;
                                    x67Var.p();
                                }
                                dd7 dd7Var = this.L;
                                HashMap hashMap = dd7Var.g;
                                for (bd7 bd7Var : hashMap.values()) {
                                    try {
                                        bd7Var.a.p(bd7Var.b);
                                    } catch (RuntimeException e3) {
                                        b2e.e("MediaSourceList", "Failed to release child source.", e3);
                                    }
                                    nj0 nj0Var = bd7Var.a;
                                    ad7 ad7Var = bd7Var.c;
                                    nj0Var.s(ad7Var);
                                    bd7Var.a.r(ad7Var);
                                }
                                hashMap.clear();
                                dd7Var.h.clear();
                                dd7Var.l = false;
                                return;
                            }
                            return;
                        }
                    }
                }
                qc7Var = qc7Var2;
                nv8 nv8Var32 = this.b0;
                int i42 = nv8Var32.e;
                if (z4) {
                }
                if (z5) {
                }
                this.b0 = new nv8(lbcVar2, qc7Var, j3, j2, i42, hd4Var, false, ilcVar, rlcVar, list, qc7Var, nv8Var32.l, nv8Var32.m, nv8Var32.n, nv8Var32.o, j2, 0L, j2, 0L, false);
                if (z3) {
                }
            }
        }
        j = this.b0.c;
        if (z2) {
        }
        this.K.b();
        this.i0 = false;
        lbcVar = this.b0.a;
        if (z3) {
        }
        lbcVar2 = lbcVar;
        qc7Var = qc7Var2;
        nv8 nv8Var322 = this.b0;
        int i422 = nv8Var322.e;
        if (z4) {
        }
        if (z5) {
        }
        this.b0 = new nv8(lbcVar2, qc7Var, j3, j2, i422, hd4Var, false, ilcVar, rlcVar, list, qc7Var, nv8Var322.l, nv8Var322.m, nv8Var322.n, nv8Var322.o, j2, 0L, j2, 0L, false);
        if (z3) {
        }
    }

    public final void O() {
        v67 v67Var = this.K.i;
        this.f0 = v67Var != null && v67Var.g.h && this.e0;
    }

    public final void P(long j, boolean z) {
        v67 v67Var = this.K.i;
        long j2 = j + (v67Var == null ? 1000000000000L : v67Var.p);
        this.q0 = j2;
        ((lj2) this.y.c).a(j2);
        for (hr9 hr9Var : this.a) {
            long j3 = this.q0;
            qj0 d = hr9Var.d(v67Var);
            if (d != null) {
                d.D(j3, false, z);
            }
        }
        for (v67 v67Var2 = r0.i; v67Var2 != null; v67Var2 = v67Var2.m) {
            for (le4 le4Var : (le4[]) v67Var2.o.d) {
                if (le4Var != null) {
                    le4Var.s();
                }
            }
        }
    }

    public final void Q(lbc lbcVar, lbc lbcVar2) {
        if (lbcVar.p() && lbcVar2.p()) {
            return;
        }
        ArrayList arrayList = this.H;
        int size = arrayList.size() - 1;
        if (size < 0) {
            Collections.sort(arrayList);
        } else {
            yw2.u(arrayList.get(size));
            throw null;
        }
    }

    @Override // ypa
    public final void R(zpa zpaVar) {
        this.h.c(9, (u67) zpaVar).b();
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
        for (hr9 hr9Var : this.a) {
            long j3 = this.q0;
            long j4 = this.r0;
            qj0 qj0Var = hr9Var.c;
            qj0 qj0Var2 = hr9Var.a;
            long g = hr9.k(qj0Var2) ? qj0Var2.g(j3, j4) : Long.MAX_VALUE;
            if (qj0Var != null && qj0Var.n != 0) {
                g = Math.min(g, qj0Var.g(j3, j4));
            }
            r2 = Math.min(r2, swc.n0(g));
        }
        if (this.b0.m()) {
            v67 v67Var = this.K.i;
            if ((v67Var != null ? v67Var.m : null) != null) {
                if ((swc.X(r2) * this.b0.o.a) + this.q0 >= r1.e()) {
                    r2 = Math.min(r2, j2);
                }
            }
        }
        this.h.a.sendEmptyMessageAtTime(2, j + r2);
    }

    public final void V(boolean z) {
        qc7 qc7Var = this.K.i.g.a;
        long X = X(qc7Var, this.b0.s, true, false);
        if (X != this.b0.s) {
            nv8 nv8Var = this.b0;
            this.b0 = w(qc7Var, X, nv8Var.c, nv8Var.d, z, 5);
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
    public final void W(he4 he4Var) {
        qc7 u;
        boolean z;
        long j;
        long j2;
        boolean z2;
        qc7 qc7Var;
        long j3;
        long j4;
        long j5;
        long j6;
        nv8 nv8Var;
        int i;
        long j7;
        int i2;
        long j8;
        qc7 qc7Var2;
        long j9;
        long X;
        nv8 nv8Var2;
        qc7 qc7Var3;
        lbc lbcVar;
        long j10;
        ie4 ie4Var = this;
        if (ie4Var.Y) {
            if (ie4Var.Z != null) {
                ie4Var.a0++;
                ie4Var.c0.a(1);
            }
            ie4Var.Z = he4Var;
            return;
        }
        ie4Var.c0.a(1);
        Pair S = S(ie4Var.b0.a, he4Var, true, ie4Var.j0, ie4Var.k0, ie4Var.s, ie4Var.w);
        if (S == null) {
            Pair k = ie4Var.k(ie4Var.b0.a);
            u = (qc7) k.first;
            j2 = ((Long) k.second).longValue();
            z = !ie4Var.b0.a.p();
            j = -9223372036854775807L;
        } else {
            Object obj = S.first;
            long longValue = ((Long) S.second).longValue();
            long j11 = he4Var.c == -9223372036854775807L ? -9223372036854775807L : longValue;
            x67 x67Var = ie4Var.K;
            nv8 nv8Var3 = ie4Var.b0;
            u = x67Var.u(nv8Var3, nv8Var3.a, obj, longValue, true, false);
            if (u.c()) {
                ie4Var.b0.a.g(u.a, ie4Var.w);
                if (ie4Var.w.e(u.b) == u.c) {
                    ie4Var.w.getClass();
                    ha haVar = ha.c;
                }
                ie4Var.w.getClass();
                ha.c.a(u.b).getClass();
                z = true;
                j = Math.max(j11, 0L);
                j2 = 0;
            } else {
                z = he4Var.c == -9223372036854775807L;
                j = j11;
                j2 = longValue;
            }
        }
        try {
            try {
                if (ie4Var.b0.a.p()) {
                    ie4Var.p0 = he4Var;
                } else {
                    nv8 nv8Var4 = ie4Var.b0;
                    if (S == null) {
                        if (nv8Var4.e != 1) {
                            ie4Var.o0(4);
                        }
                        ie4Var.N(false, true, false, true);
                    } else {
                        try {
                            if (u.equals(nv8Var4.b)) {
                                try {
                                    v67 v67Var = ie4Var.K.i;
                                    if (v67Var == null || !v67Var.e || j2 == 0) {
                                        j6 = j2;
                                    } else {
                                        uy6 uy6Var = v67Var.a;
                                        long j12 = ie4Var.s.l;
                                        if (ie4Var.X && j12 != -9223372036854775807L) {
                                            ie4Var.W.getClass();
                                        }
                                        j6 = uy6Var.i(j2, ie4Var.V);
                                    }
                                    if (swc.n0(j6) == swc.n0(ie4Var.b0.s) && ((i = (nv8Var = ie4Var.b0).e) == 2 || i == 3)) {
                                        j7 = nv8Var.s;
                                        i2 = 2;
                                        j8 = j7;
                                        z2 = z;
                                        qc7Var2 = u;
                                        j9 = j;
                                        ie4Var.b0 = ie4Var.w(qc7Var2, j7, j9, j8, z2, i2);
                                    }
                                    z2 = z;
                                    qc7Var = u;
                                    j5 = j;
                                } catch (Throwable th) {
                                    th = th;
                                    z2 = z;
                                    qc7Var = u;
                                    j5 = j;
                                    j3 = j5;
                                    j4 = j2;
                                    ie4Var.b0 = ie4Var.w(qc7Var, j4, j3, j4, z2, 2);
                                    throw th;
                                }
                            } else {
                                z2 = z;
                                qc7Var = u;
                                j5 = j;
                                j6 = j2;
                            }
                            ie4Var.C0(lbcVar, qc7Var3, lbcVar, nv8Var2.b, j10, true);
                            qc7Var2 = qc7Var3;
                            j9 = j10;
                            j7 = X;
                            i2 = 2;
                            j8 = j7;
                            ie4Var = this;
                            ie4Var.b0 = ie4Var.w(qc7Var2, j7, j9, j8, z2, i2);
                        } catch (Throwable th2) {
                            th = th2;
                            qc7Var = qc7Var3;
                            j3 = j10;
                            j4 = X;
                            ie4Var.b0 = ie4Var.w(qc7Var, j4, j3, j4, z2, 2);
                            throw th;
                        }
                        X = ie4Var.X(qc7Var, j6, ie4Var.y(), ie4Var.b0.e == 4);
                        z2 |= j2 != X;
                        nv8Var2 = ie4Var.b0;
                        qc7Var3 = qc7Var;
                        lbcVar = nv8Var2.a;
                        j10 = j5;
                    }
                }
                z2 = z;
                qc7Var2 = u;
                j7 = j2;
                j9 = j;
                i2 = 2;
                j8 = j7;
                ie4Var = this;
                ie4Var.b0 = ie4Var.w(qc7Var2, j7, j9, j8, z2, i2);
            } catch (Throwable th3) {
                th = th3;
                z2 = z;
                qc7Var = u;
                j4 = j2;
                j3 = j;
            }
        } catch (Throwable th4) {
            th = th4;
            z2 = z;
            qc7Var = u;
            j3 = j;
        }
    }

    public final long X(qc7 qc7Var, long j, boolean z, boolean z2) {
        x67 x67Var;
        byte b;
        w0();
        boolean z3 = true;
        D0(false, true);
        if (z2 || this.b0.e == 3) {
            o0(2);
        }
        v67 v67Var = this.K.i;
        v67 v67Var2 = v67Var;
        while (v67Var2 != null && !qc7Var.equals(v67Var2.g.a)) {
            v67Var2 = v67Var2.m;
        }
        if (z || v67Var != v67Var2 || (v67Var2 != null && v67Var2.p + j < 0)) {
            for (int i = 0; i < this.a.length; i++) {
                f(i);
            }
            this.x0 = -9223372036854775807L;
            if (v67Var2 != null) {
                while (true) {
                    x67Var = this.K;
                    if (x67Var.i == v67Var2) {
                        break;
                    }
                    x67Var.a();
                }
                x67Var.s(v67Var2);
                v67Var2.p = 1000000000000L;
                tjf.q(!y());
                i(this.K.d().e(), new boolean[this.a.length]);
                a0(v67Var2);
            }
        }
        e();
        if (this.X) {
            for (hr9 hr9Var : this.a) {
                if (hr9Var.j() && ((b = hr9Var.a.b) == 2 || b == 4)) {
                    this.Y = true;
                    break;
                }
            }
        }
        x67 x67Var2 = this.K;
        if (v67Var2 != null) {
            x67Var2.s(v67Var2);
            if (!v67Var2.e) {
                v67Var2.g = v67Var2.g.b(j, -9223372036854775807L);
            } else if (v67Var2.f) {
                if (this.X) {
                    this.W.getClass();
                    if (!this.b0.a.p() && v67Var2.g.a.equals(this.b0.b)) {
                        long j2 = v67Var2.p + j;
                        boolean z4 = true;
                        for (hr9 hr9Var2 : this.a) {
                            if (hr9Var2.j()) {
                                qj0 d = hr9Var2.d(v67Var2);
                                z4 &= d != null && d.I(j2);
                            }
                        }
                        if (z4) {
                            uy6 uy6Var = v67Var2.a;
                            long j3 = this.b0.s;
                            jga jgaVar = jga.e;
                            if (uy6Var.i(j3, jgaVar) == v67Var2.a.i(j, jgaVar)) {
                                z3 = false;
                            }
                        }
                    }
                }
                j = v67Var2.a.m(j);
                v67Var2.a.n(j - this.x);
            }
            P(j, z3);
            B();
        } else {
            x67Var2.b();
            P(j, true);
        }
        s(false);
        this.h.j(2);
        return j;
    }

    public final void Y(nw8 nw8Var) {
        nw8Var.getClass();
        a0c a0cVar = this.h;
        if (nw8Var.e != this.r) {
            a0cVar.c(15, nw8Var).b();
            return;
        }
        synchronized (nw8Var) {
        }
        try {
            nw8Var.a.d(nw8Var.c, nw8Var.d);
            nw8Var.a(true);
            int i = this.b0.e;
            if (i == 3 || i == 2) {
                a0cVar.j(2);
            }
        } catch (Throwable th) {
            nw8Var.a(true);
            throw th;
        }
    }

    public final void Z(nw8 nw8Var) {
        Looper looper = nw8Var.e;
        if (looper.getThread().isAlive()) {
            this.I.a(looper, null).f(new b24(this, nw8Var));
        } else {
            b2e.g("TAG", "Trying to send message on a dead thread.");
            nw8Var.a(false);
        }
    }

    @Override // izc
    public final void a(long j, long j2, gx4 gx4Var, MediaFormat mediaFormat) {
        if (this.Y) {
            this.h.a(37).b();
        }
    }

    public final void a0(v67 v67Var) {
        for (int i = 0; i < this.a.length; i++) {
            v67Var.h[i] = true;
        }
    }

    public final void b(de4 de4Var, int i) {
        this.c0.a(1);
        dd7 dd7Var = this.L;
        if (i == -1) {
            i = dd7Var.c.size();
        }
        t(dd7Var.a(i, de4Var.a, de4Var.b), false);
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
        y6b y6bVar;
        ie4 ie4Var;
        ij3 ij3Var = this.d;
        if (!ij3Var.j.equals(e20Var)) {
            ij3Var.j = e20Var;
            if (ij3Var.g.A0 && Build.VERSION.SDK_INT >= 32 && (y6bVar = ij3Var.i) != null && y6bVar.b && (ie4Var = ij3Var.a) != null) {
                ie4Var.h.c(10, null).b();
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
                        b2e.g("AudioFocusManager", "Specify a proper usage in the audio attributes for audio focus handling. Using AUDIOFOCUS_GAIN by default.");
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
                        k09.q(i, "Unidentified audio usage: ", "AudioFocusManager");
                        break;
                    case 16:
                        b = 4;
                        break;
                }
                p20Var.f = b;
                tjf.e("Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.", b != 1 || b == 0);
            }
            b = 0;
            p20Var.f = b;
            tjf.e("Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.", b != 1 || b == 0);
        }
        nv8 nv8Var = this.b0;
        boolean z2 = nv8Var.l;
        A0(p20Var.c(nv8Var.e, z2), nv8Var.n, nv8Var.m, z2);
    }

    public final void c() {
        for (hr9 hr9Var : this.a) {
            jca jcaVar = this.X ? this.W : null;
            hr9Var.a.d(18, jcaVar);
            qj0 qj0Var = hr9Var.c;
            if (qj0Var != null) {
                qj0Var.d(18, jcaVar);
            }
        }
    }

    public final void c0(int i) {
        for (hr9 hr9Var : this.a) {
            qj0 qj0Var = hr9Var.a;
            byte b = qj0Var.b;
            if (b == 1 || b == 2) {
                qj0Var.d(10, Integer.valueOf(i));
                qj0 qj0Var2 = hr9Var.c;
                if (qj0Var2 != null) {
                    qj0Var2.d(10, Integer.valueOf(i));
                }
            }
        }
    }

    public final boolean d() {
        if (this.S) {
            for (hr9 hr9Var : this.a) {
                if (hr9Var.g()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void d0(boolean z, lw2 lw2Var) {
        if (this.l0 != z) {
            this.l0 = z;
            if (!z) {
                for (hr9 hr9Var : this.a) {
                    hr9Var.n();
                }
            }
        }
        if (lw2Var != null) {
            lw2Var.e();
        }
    }

    public final void e() {
        qj0 qj0Var;
        if (this.S && d()) {
            for (hr9 hr9Var : this.a) {
                int c = hr9Var.c();
                xh3 xh3Var = this.y;
                if (hr9Var.g()) {
                    byte b = hr9Var.d;
                    byte b2 = 1;
                    boolean z = b == 5 || b == 2;
                    if (b != 5 && b != 3) {
                        b2 = 0;
                    }
                    if (z) {
                        try {
                            qj0Var = hr9Var.a;
                        } catch (RuntimeException e) {
                            b2e.e("RendererHolder", "Disable prewarming failed.", e);
                        }
                    } else {
                        qj0Var = hr9Var.c;
                        qj0Var.getClass();
                    }
                    hr9Var.a(qj0Var, xh3Var);
                    try {
                        hr9Var.l(z);
                    } catch (RuntimeException e2) {
                        b2e.e("RendererHolder", "Reset prewarming failed.", e2);
                    }
                    hr9Var.d = b2;
                }
                this.o0 -= c - hr9Var.c();
            }
            this.x0 = -9223372036854775807L;
        }
    }

    public final void e0(be4 be4Var) {
        for (hr9 hr9Var : this.a) {
            qj0 qj0Var = hr9Var.a;
            if (qj0Var.b == 4) {
                qj0Var.d(23, be4Var);
                qj0 qj0Var2 = hr9Var.c;
                if (qj0Var2 != null) {
                    qj0Var2.d(23, be4Var);
                }
            }
        }
    }

    public final void f(int i) {
        hr9[] hr9VarArr = this.a;
        int c = hr9VarArr[i].c();
        hr9 hr9Var = hr9VarArr[i];
        qj0 qj0Var = hr9Var.a;
        xh3 xh3Var = this.y;
        hr9Var.a(qj0Var, xh3Var);
        qj0 qj0Var2 = hr9Var.c;
        if (qj0Var2 != null) {
            byte b = hr9Var.d;
            boolean z = true;
            if (b != 5 && b != 1 && b != 3) {
                z = false;
            }
            hr9Var.a(qj0Var2, xh3Var);
            hr9Var.l(false);
            if (z) {
                qj0 qj0Var3 = hr9Var.a;
                qj0Var2.getClass();
                qj0Var2.d(17, qj0Var3);
            }
        }
        hr9Var.d = (byte) 0;
        F(i, false);
        this.o0 -= c;
    }

    public final void f0(de4 de4Var) {
        this.c0.a(1);
        int i = de4Var.c;
        k2b k2bVar = de4Var.b;
        ArrayList arrayList = de4Var.a;
        if (i != -1) {
            this.p0 = new he4(new sw8(arrayList, k2bVar), de4Var.c, de4Var.d);
        }
        dd7 dd7Var = this.L;
        ArrayList arrayList2 = dd7Var.c;
        dd7Var.f(0, arrayList2.size());
        t(dd7Var.a(arrayList2.size(), arrayList, k2bVar), false);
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
        nv8 nv8Var;
        long j3;
        boolean z4;
        boolean z5;
        long j4;
        boolean z6;
        boolean z7;
        nv8 nv8Var2;
        int i2;
        byte b;
        long j5;
        w67 e;
        v67 v67Var;
        long j6;
        int i3;
        v67 d;
        v67 d2;
        byte b2;
        hr9[] hr9VarArr;
        x67 x67Var;
        boolean z8;
        v67 v67Var2;
        v67 v67Var3;
        int i4;
        v67 a;
        boolean z9;
        byte b3;
        int i5;
        int i6;
        int i7;
        boolean z10;
        v67[] v67VarArr;
        byte b4;
        v67 v67Var4;
        byte b5;
        byte b6;
        v67 c;
        v67 v67Var5;
        boolean z11;
        rlc rlcVar;
        long j7;
        boolean z12;
        this.I.getClass();
        long uptimeMillis = SystemClock.uptimeMillis();
        this.h.i(2);
        nv8 nv8Var3 = this.b0;
        int i8 = nv8Var3.e;
        if (i8 == 1 || i8 == 4) {
            return;
        }
        int i9 = 0;
        if (nv8Var3.a.p() || !this.L.l) {
            j = uptimeMillis;
            i = 5;
        } else {
            this.K.r(this.q0);
            x67 x67Var2 = this.K;
            v67 v67Var6 = x67Var2.l;
            if (v67Var6 == null || (!v67Var6.g.i && v67Var6.g() && x67Var2.l.g.e != -9223372036854775807L && x67Var2.n < 100)) {
                x67 x67Var3 = this.K;
                long j8 = this.q0;
                nv8 nv8Var4 = this.b0;
                j5 = -9223372036854775807L;
                v67 v67Var7 = x67Var3.l;
                if (v67Var7 == null) {
                    j = uptimeMillis;
                    e = x67Var3.h(nv8Var4.a, nv8Var4.b, nv8Var4.c, nv8Var4.s, -9223372036854775807L);
                } else {
                    j = uptimeMillis;
                    e = x67Var3.e(nv8Var4.a, v67Var7, j8);
                }
                if (e != null) {
                    x67 x67Var4 = this.K;
                    v67 v67Var8 = x67Var4.l;
                    long j9 = v67Var8 == null ? 1000000000000L : (v67Var8.p + v67Var8.g.e) - e.b;
                    int i10 = 0;
                    while (true) {
                        if (i10 >= x67Var4.q.size()) {
                            v67Var = null;
                            break;
                        }
                        w67 w67Var = ((v67) x67Var4.q.get(i10)).g;
                        long j10 = w67Var.e;
                        long j11 = e.e;
                        if ((j10 == -9223372036854775807L || j10 == j11) && w67Var.b == e.b && w67Var.a.equals(e.a)) {
                            v67Var = (v67) x67Var4.q.remove(i10);
                            break;
                        }
                        i10++;
                    }
                    if (v67Var == null) {
                        ie4 ie4Var = (ie4) x67Var4.e.b;
                        qj0[] qj0VarArr = ie4Var.b;
                        ij3 ij3Var = ie4Var.d;
                        wh3 wh3Var = ie4Var.f;
                        jw8 jw8Var = ie4Var.O;
                        wh3Var.getClass();
                        z63 z63Var = new z63(wh3Var, jw8Var);
                        dd7 dd7Var = ie4Var.L;
                        rlc rlcVar2 = ie4Var.e;
                        ie4Var.w0.getClass();
                        v67Var = new v67(qj0VarArr, j9, ij3Var, z63Var, dd7Var, e, rlcVar2);
                    } else {
                        v67Var.g = e;
                        v67Var.p = j9;
                    }
                    v67 v67Var9 = x67Var4.l;
                    if (v67Var9 == null) {
                        x67Var4.i = v67Var;
                        Arrays.fill(x67Var4.j, v67Var);
                        Arrays.fill(x67Var4.k, v67Var);
                    } else if (v67Var != v67Var9.m) {
                        v67Var9.b();
                        v67Var9.m = v67Var;
                        v67Var9.c();
                    }
                    x67Var4.o = null;
                    x67Var4.l = v67Var;
                    x67Var4.n++;
                    x67Var4.q();
                    if (!v67Var.d) {
                        long j12 = e.b;
                        v67Var.d = true;
                        v67Var.a.q(this, j12);
                    } else if (v67Var.e) {
                        this.h.c(8, v67Var.a).b();
                    }
                    if (this.K.i == v67Var) {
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
            x67 x67Var5 = this.K;
            long j13 = 10000000;
            if (!this.f0 && this.S && !this.y0 && !d() && (c = x67Var5.c()) != null && c == x67Var5.d() && (v67Var5 = c.m) != null && (z11 = v67Var5.e)) {
                tjf.q(z11);
                if (((long) ((v67Var5.e() - this.q0) / this.y.j().a)) > 10000000) {
                    j6 = 10000000;
                    i3 = 0;
                } else {
                    int i11 = 0;
                    while (true) {
                        v67[] v67VarArr2 = x67Var5.k;
                        if (i11 >= v67VarArr2.length) {
                            break;
                        }
                        v67 v67Var10 = v67VarArr2[i11];
                        v67Var10.getClass();
                        v67VarArr2[i11] = v67Var10.m;
                        x67Var5.q();
                        i11++;
                    }
                    hr9[] hr9VarArr2 = this.a;
                    i9 = 0;
                    v67 c2 = x67Var5.c();
                    if (c2 != null) {
                        rlc rlcVar3 = c2.o;
                        boolean z13 = false;
                        while (i9 < hr9VarArr2.length) {
                            if (rlcVar3.q(i9)) {
                                hr9 hr9Var = hr9VarArr2[i9];
                                if (hr9Var.c == null || hr9Var.g()) {
                                    rlcVar = rlcVar3;
                                    j7 = j13;
                                    z12 = false;
                                } else {
                                    hr9 hr9Var2 = hr9VarArr2[i9];
                                    tjf.q(!hr9Var2.g());
                                    if (hr9.k(hr9Var2.a)) {
                                        hr9Var2.d = (byte) 4;
                                    } else {
                                        qj0 qj0Var = hr9Var2.c;
                                        if (qj0Var != null && qj0Var.n != 0) {
                                            hr9Var2.d = (byte) 5;
                                        } else if (hr9Var2.d == 0) {
                                            hr9Var2.d = (byte) 2;
                                        } else {
                                            hr9Var2.d = (byte) 3;
                                        }
                                    }
                                    rlcVar = rlcVar3;
                                    j7 = j13;
                                    z12 = false;
                                    h(c2, i9, false, c2.e());
                                }
                            } else {
                                rlcVar = rlcVar3;
                                j7 = j13;
                                z12 = z13;
                            }
                            i9++;
                            z13 = z12;
                            rlcVar3 = rlcVar;
                            j13 = j7;
                        }
                        j6 = j13;
                        boolean z14 = z13;
                        i3 = z14;
                        if (d()) {
                            this.x0 = c2.a.p();
                            i3 = z14;
                            if (!c2.g()) {
                                x67Var5.s(c2);
                                s(z14);
                                B();
                                i3 = z14;
                            }
                        }
                    }
                }
                boolean z15 = this.S;
                hr9[] hr9VarArr3 = this.a;
                x67 x67Var6 = this.K;
                d = x67Var6.d();
                if (d != null) {
                    if (d.m != null && !this.f0) {
                        v67 d3 = x67Var6.d();
                        if (d3.e) {
                            hr9[] hr9VarArr4 = this.a;
                            int length = hr9VarArr4.length;
                            int i12 = i3;
                            while (true) {
                                if (i12 < length) {
                                    hr9 hr9Var3 = hr9VarArr4[i12];
                                    if (!hr9Var3.e(d3, hr9Var3.a) || !hr9Var3.e(d3, hr9Var3.c)) {
                                        break;
                                    } else {
                                        i12++;
                                    }
                                } else if (!d() || x67Var6.c() != x67Var6.d()) {
                                    v67 v67Var11 = d.m;
                                    if (v67Var11.e || this.q0 >= v67Var11.e()) {
                                        boolean z16 = d.m.e;
                                        if (z16) {
                                            tjf.q(z16);
                                        }
                                        rlc rlcVar4 = d.o;
                                        int i13 = i3;
                                        while (true) {
                                            v67VarArr = x67Var6.j;
                                            if (i13 >= v67VarArr.length) {
                                                break;
                                            }
                                            v67[] v67VarArr3 = x67Var6.k;
                                            v67 v67Var12 = v67VarArr3[i13];
                                            v67 v67Var13 = v67VarArr[i13];
                                            if (v67Var12 == v67Var13) {
                                                v67Var13.getClass();
                                                v67VarArr3[i13] = v67Var13.m;
                                            }
                                            v67 v67Var14 = v67VarArr[i13];
                                            v67Var14.getClass();
                                            v67VarArr[i13] = v67Var14.m;
                                            x67Var6.q();
                                            v67VarArr[i13].getClass();
                                            i13++;
                                        }
                                        v67 v67Var15 = v67VarArr[i3];
                                        v67Var15.getClass();
                                        rlc rlcVar5 = v67Var15.o;
                                        lbc lbcVar = this.b0.a;
                                        long j14 = j5;
                                        C0(lbcVar, v67Var15.g.a, lbcVar, d.g.a, -9223372036854775807L, false);
                                        if (v67Var15.e && ((z15 && this.x0 != j14) || v67Var15.a.p() != j14)) {
                                            this.x0 = j14;
                                            boolean z17 = z15 && !this.y0;
                                            if (z17) {
                                                int i14 = 0;
                                                while (true) {
                                                    if (i14 >= hr9VarArr3.length) {
                                                        break;
                                                    }
                                                    boolean q = rlcVar5.q(i14);
                                                    le4[] le4VarArr = (le4[]) rlcVar5.d;
                                                    if (q && hr9VarArr3[i14].a.b != -2 && !lt7.a(le4VarArr[i14].n().t, le4VarArr[i14].n().l) && !hr9VarArr3[i14].g()) {
                                                        z17 = false;
                                                        break;
                                                    }
                                                    i14++;
                                                }
                                            }
                                            if (!z17) {
                                                long e2 = v67Var15.e();
                                                int length2 = hr9VarArr3.length;
                                                int i15 = 0;
                                                while (i15 < length2) {
                                                    hr9 hr9Var4 = hr9VarArr3[i15];
                                                    qj0 qj0Var2 = hr9Var4.c;
                                                    qj0 qj0Var3 = hr9Var4.a;
                                                    if (hr9.k(qj0Var3) && (b6 = hr9Var4.d) != 5 && b6 != 2) {
                                                        hr9.o(qj0Var3, e2);
                                                    }
                                                    if (qj0Var2 == null || qj0Var2.n == 0 || (b5 = hr9Var4.d) == 4 || b5 == 3) {
                                                        v67Var4 = v67Var15;
                                                    } else {
                                                        v67Var4 = v67Var15;
                                                        hr9.o(qj0Var2, e2);
                                                    }
                                                    i15++;
                                                    v67Var15 = v67Var4;
                                                }
                                                v67 v67Var16 = v67Var15;
                                                if (!v67Var16.g()) {
                                                    x67Var6.s(v67Var16);
                                                    s(false);
                                                    B();
                                                }
                                            }
                                        }
                                        for (hr9 hr9Var5 : hr9VarArr3) {
                                            long e3 = v67Var15.e();
                                            qj0 qj0Var4 = hr9Var5.a;
                                            int i16 = hr9Var5.b;
                                            boolean q2 = rlcVar4.q(i16);
                                            boolean q3 = rlcVar5.q(i16);
                                            qj0 qj0Var5 = hr9Var5.c;
                                            if (qj0Var5 == null || (b4 = hr9Var5.d) == 4 || b4 == 3 || (b4 == 0 && hr9.k(qj0Var4))) {
                                                qj0Var5 = qj0Var4;
                                            }
                                            if (q2 && !qj0Var5.H) {
                                                boolean z18 = qj0Var4.b == -2;
                                                gr9 gr9Var = ((gr9[]) rlcVar4.c)[i16];
                                                gr9 gr9Var2 = ((gr9[]) rlcVar5.c)[i16];
                                                if (!q3 || !Objects.equals(gr9Var2, gr9Var) || z18 || hr9Var5.g()) {
                                                    hr9.o(qj0Var5, e3);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else if (d.g.i || this.f0) {
                        for (hr9 hr9Var6 : hr9VarArr3) {
                            if (hr9Var6.i(d)) {
                                qj0 d4 = hr9Var6.d(d);
                                d4.getClass();
                                if (d4.k()) {
                                    long j15 = d.g.e;
                                    long j16 = (j15 == j5 || j15 == Long.MIN_VALUE) ? j5 : j15 + d.p;
                                    qj0 d5 = hr9Var6.d(d);
                                    d5.getClass();
                                    hr9.o(d5, j16);
                                }
                            }
                        }
                    }
                }
                x67 x67Var7 = this.K;
                d2 = x67Var7.d();
                if (d2 != null && x67Var7.i != d2) {
                    for (i7 = 0; i7 < this.a.length; i7++) {
                        if (!d2.h[i7]) {
                            v67 d6 = x67Var7.d();
                            rlc rlcVar6 = d6.o;
                            hr9[] hr9VarArr5 = this.a;
                            boolean z19 = true;
                            for (hr9 hr9Var7 : hr9VarArr5) {
                                int c3 = hr9Var7.c();
                                xh3 xh3Var = this.y;
                                int m = hr9Var7.m(hr9Var7.a, d6, rlcVar6, xh3Var);
                                int m2 = hr9Var7.m(hr9Var7.c, d6, rlcVar6, xh3Var);
                                if (m == 1) {
                                    m = m2;
                                }
                                if ((m & 2) != 0 && (z10 = this.n0) && z10) {
                                    this.n0 = false;
                                    if (this.b0.p) {
                                        this.h.j(2);
                                    }
                                }
                                this.o0 -= c3 - hr9Var7.c();
                                z19 &= (m & 1) != 0;
                            }
                            if (z19) {
                                for (int i17 = 0; i17 < hr9VarArr5.length; i17++) {
                                    if (rlcVar6.q(i17) && !hr9VarArr5[i17].i(d6)) {
                                        h(d6, i17, false, d6.e());
                                    }
                                }
                            }
                            b2 = 3;
                            if (z19) {
                                a0(x67Var7.d());
                            }
                            hr9VarArr = this.a;
                            x67Var = this.K;
                            z8 = false;
                            loop9: while (s0() && !this.f0 && (v67Var2 = x67Var.i) != null && (v67Var3 = v67Var2.m) != null && this.q0 >= v67Var3.e()) {
                                for (i4 = 0; i4 < this.a.length; i4++) {
                                    if (!v67Var3.h[i4]) {
                                        break loop9;
                                    }
                                }
                                if (z8) {
                                    D(-1);
                                }
                                this.y0 = false;
                                a = x67Var.a();
                                a.getClass();
                                if (this.b0.b.a.equals(a.g.a.a)) {
                                    qc7 qc7Var = this.b0.b;
                                    if (qc7Var.b == -1) {
                                        qc7 qc7Var2 = a.g.a;
                                        if (qc7Var2.b == -1 && qc7Var.e != qc7Var2.e) {
                                            z9 = true;
                                            w67 w67Var2 = a.g;
                                            qc7 qc7Var3 = w67Var2.a;
                                            boolean z20 = z9;
                                            long j17 = w67Var2.b;
                                            b3 = b2;
                                            this.b0 = w(qc7Var3, j17, w67Var2.d, j17, !z20, 0);
                                            O();
                                            B0();
                                            for (i5 = 0; i5 < hr9VarArr.length; i5++) {
                                                if ((!this.S ? false : this.a[i5].g()) && a == x67Var.k[i5]) {
                                                    hr9 hr9Var8 = hr9VarArr[i5];
                                                    byte b7 = hr9Var8.d;
                                                    if (b7 == 4 || b7 == 5) {
                                                        boolean z21 = b7 == 5;
                                                        qj0 qj0Var6 = hr9Var8.a;
                                                        qj0 qj0Var7 = hr9Var8.c;
                                                        if (z21) {
                                                            qj0Var7.getClass();
                                                            qj0Var7.d(17, qj0Var6);
                                                        } else {
                                                            qj0Var7.getClass();
                                                            qj0Var6.d(17, qj0Var7);
                                                        }
                                                        hr9Var8.d = hr9Var8.d == 5 ? (byte) 0 : (byte) 1;
                                                    } else if (b7 == 2) {
                                                        hr9Var8.d = (byte) 0;
                                                    } else if (b7 == b3) {
                                                        hr9Var8.d = (byte) 1;
                                                    }
                                                }
                                            }
                                            if (this.b0.e == b3) {
                                                u0();
                                            }
                                            rlc rlcVar7 = x67Var.i.o;
                                            for (i6 = 0; i6 < hr9VarArr.length; i6++) {
                                                if (rlcVar7.q(i6)) {
                                                    hr9 hr9Var9 = hr9VarArr[i6];
                                                    qj0 qj0Var8 = hr9Var9.c;
                                                    qj0 qj0Var9 = hr9Var9.a;
                                                    if (hr9.k(qj0Var9)) {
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
                                w67 w67Var22 = a.g;
                                qc7 qc7Var32 = w67Var22.a;
                                boolean z202 = z9;
                                long j172 = w67Var22.b;
                                b3 = b2;
                                this.b0 = w(qc7Var32, j172, w67Var22.d, j172, !z202, 0);
                                O();
                                B0();
                                while (i5 < hr9VarArr.length) {
                                }
                                if (this.b0.e == b3) {
                                }
                                rlc rlcVar72 = x67Var.i.o;
                                while (i6 < hr9VarArr.length) {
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
                hr9VarArr = this.a;
                x67Var = this.K;
                z8 = false;
                loop9: while (s0()) {
                    while (i4 < this.a.length) {
                    }
                    if (z8) {
                    }
                    this.y0 = false;
                    a = x67Var.a();
                    a.getClass();
                    if (this.b0.b.a.equals(a.g.a.a)) {
                    }
                    z9 = false;
                    w67 w67Var222 = a.g;
                    qc7 qc7Var322 = w67Var222.a;
                    boolean z2022 = z9;
                    long j1722 = w67Var222.b;
                    b3 = b2;
                    this.b0 = w(qc7Var322, j1722, w67Var222.d, j1722, !z2022, 0);
                    O();
                    B0();
                    while (i5 < hr9VarArr.length) {
                    }
                    if (this.b0.e == b3) {
                    }
                    rlc rlcVar722 = x67Var.i.o;
                    while (i6 < hr9VarArr.length) {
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
            hr9[] hr9VarArr32 = this.a;
            x67 x67Var62 = this.K;
            d = x67Var62.d();
            if (d != null) {
            }
            x67 x67Var72 = this.K;
            d2 = x67Var72.d();
            if (d2 != null) {
                while (i7 < this.a.length) {
                }
            }
            b2 = 3;
            hr9VarArr = this.a;
            x67Var = this.K;
            z8 = false;
            loop9: while (s0()) {
            }
            i = 5;
            this.w0.getClass();
        }
        v67 v67Var17 = this.K.i;
        long j18 = j;
        if (v67Var17 == null) {
            U(j18);
            return;
        }
        Trace.beginSection("doSomeWork");
        B0();
        if (v67Var17.e) {
            this.I.getClass();
            this.r0 = swc.X(SystemClock.elapsedRealtime());
            v67Var17.a.n(this.b0.s - this.x);
            int i18 = 0;
            boolean z22 = false;
            z = true;
            z2 = true;
            while (true) {
                hr9[] hr9VarArr6 = this.a;
                if (i18 >= hr9VarArr6.length) {
                    break;
                }
                hr9 hr9Var10 = hr9VarArr6[i18];
                if (hr9Var10.c() == 0) {
                    F(i18, false);
                } else {
                    long j19 = this.q0;
                    long j20 = this.r0;
                    qj0 qj0Var10 = hr9Var10.c;
                    qj0 qj0Var11 = hr9Var10.a;
                    if (hr9.k(qj0Var11)) {
                        qj0Var11.B(j19, j20);
                    }
                    if (qj0Var10 != null && qj0Var10.n != 0) {
                        qj0Var10.B(j19, j20);
                    }
                    boolean z23 = z2 && hr9Var10.f();
                    boolean z24 = (this.Y && hr9Var10.j() && ((b = hr9Var10.a.b) == 2 || b == 4) && !hr9Var10.f()) ? true : z22;
                    qj0 d7 = hr9Var10.d(v67Var17);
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
            v67Var17.a.k();
            z = true;
            z2 = true;
        }
        long j21 = v67Var17.g.e;
        if (z2 && v67Var17.e) {
            j2 = -9223372036854775807L;
            if (j21 == -9223372036854775807L || j21 <= this.b0.s) {
                z3 = true;
                if (z3 && this.f0) {
                    this.f0 = false;
                    int i19 = this.b0.n;
                    this.c0.a(0);
                    A0(this.T.c(this.b0.e, false), i19, i, false);
                }
                if (z3 || !v67Var17.g.i) {
                    nv8Var = this.b0;
                    if (nv8Var.e != 2) {
                        x67 x67Var8 = this.K;
                        if (this.o0 == 0) {
                            z6 = A();
                            j3 = j2;
                        } else {
                            if (z) {
                                if (nv8Var.g) {
                                    v67 v67Var18 = x67Var8.i;
                                    long j22 = t0(nv8Var.a, v67Var18.g.a) ? this.M.h : j2;
                                    v67 v67Var19 = x67Var8.l;
                                    boolean z26 = v67Var19.g() && v67Var19.g.i;
                                    boolean z27 = v67Var19.g.a.c() && !v67Var19.e;
                                    if (!z26 && !z27) {
                                        long m3 = m(v67Var19.d());
                                        wh3 wh3Var2 = this.f;
                                        jw8 jw8Var2 = this.O;
                                        lbc lbcVar2 = this.b0.a;
                                        qc7 qc7Var4 = v67Var18.g.a;
                                        float f = this.y.j().a;
                                        j3 = j2;
                                        boolean z28 = this.b0.l;
                                        boolean z29 = this.g0;
                                        wh3Var2.getClass();
                                        long j23 = j22;
                                        y57 y57Var = lbcVar2.m(lbcVar2.g(qc7Var4.a, wh3Var2.b).c, wh3Var2.a, 0L).b.b;
                                        if (y57Var != null) {
                                            String scheme = y57Var.a.getScheme();
                                            if (TextUtils.isEmpty(scheme) || wh3.r.contains(scheme)) {
                                                z5 = true;
                                                long J = swc.J(m3, f);
                                                j4 = !z29 ? z5 ? wh3Var2.k : wh3Var2.j : z5 ? wh3Var2.i : wh3Var2.h;
                                                if (j23 != j3) {
                                                    j4 = Math.min(j23 / 2, j4);
                                                }
                                                if (j4 > 0 && J < j4) {
                                                    if (!(!z5 ? wh3Var2.m : false)) {
                                                        int b8 = wh3Var2.b(jw8Var2);
                                                        vh3 vh3Var = (vh3) wh3Var2.p.get(jw8Var2);
                                                        vh3Var.getClass();
                                                    }
                                                }
                                                z6 = true;
                                            }
                                        }
                                        z5 = false;
                                        long J2 = swc.J(m3, f);
                                        if (!z29) {
                                        }
                                        if (j23 != j3) {
                                        }
                                        if (j4 > 0) {
                                            if (!(!z5 ? wh3Var2.m : false)) {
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
                                xh3 xh3Var2 = this.y;
                                z4 = true;
                                xh3Var2.b = true;
                                ((lj2) xh3Var2.c).c();
                                u0();
                                if (this.b0.e == 2) {
                                    int i20 = 0;
                                    while (true) {
                                        hr9[] hr9VarArr7 = this.a;
                                        if (i20 >= hr9VarArr7.length) {
                                            break;
                                        }
                                        if (hr9VarArr7[i20].i(v67Var17)) {
                                            E(i20);
                                        }
                                        i20++;
                                    }
                                    nv8 nv8Var5 = this.b0;
                                    if (!nv8Var5.g && nv8Var5.r < 500000 && x(this.K.l) && s0()) {
                                        long j24 = this.v0;
                                        yzb yzbVar = this.I;
                                        if (j24 == -9223372036854775807L) {
                                            yzbVar.getClass();
                                            this.v0 = SystemClock.elapsedRealtime();
                                        } else {
                                            yzbVar.getClass();
                                            if (SystemClock.elapsedRealtime() - this.v0 >= 4000) {
                                                throw new axb(0, 4000);
                                            }
                                        }
                                        boolean z30 = (s0() || this.b0.e != 3) ? false : z4;
                                        z7 = (!this.n0 && this.m0 && z30) ? z4 : false;
                                        nv8Var2 = this.b0;
                                        if (nv8Var2.p != z7) {
                                            nv8Var2 = nv8Var2.i(z7);
                                            this.b0 = nv8Var2;
                                        }
                                        this.m0 = false;
                                        if (!z7 && (i2 = nv8Var2.e) != 4 && (z30 || i2 == 2 || (i2 == 3 && this.o0 != 0))) {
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
                                nv8Var2 = this.b0;
                                if (nv8Var2.p != z7) {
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
                            for (v67 v67Var20 = this.K.i; v67Var20 != null; v67Var20 = v67Var20.m) {
                                for (le4 le4Var : (le4[]) v67Var20.o.d) {
                                    if (le4Var != null) {
                                        le4Var.t();
                                    }
                                }
                            }
                            uh3 uh3Var = this.M;
                            long j25 = uh3Var.h;
                            if (j25 != j3) {
                                long j26 = j25 + uh3Var.b;
                                uh3Var.h = j26;
                                long j27 = uh3Var.g;
                                if (j27 != j3 && j26 > j27) {
                                    uh3Var.h = j27;
                                }
                                uh3Var.l = j3;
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
                    nv8Var2 = this.b0;
                    if (nv8Var2.p != z7) {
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
                nv8Var2 = this.b0;
                if (nv8Var2.p != z7) {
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
        nv8Var = this.b0;
        if (nv8Var.e != 2) {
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
        nv8Var2 = this.b0;
        if (nv8Var2.p != z7) {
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

    public final void h(v67 v67Var, int i, boolean z, long j) {
        hr9 hr9Var = this.a[i];
        boolean j2 = hr9Var.j();
        qj0 qj0Var = hr9Var.a;
        if (j2) {
            return;
        }
        boolean z2 = v67Var == this.K.i;
        rlc rlcVar = v67Var.o;
        gr9 gr9Var = ((gr9[]) rlcVar.c)[i];
        le4 le4Var = ((le4[]) rlcVar.d)[i];
        boolean z3 = s0() && this.b0.e == 3;
        boolean z4 = !z && z3;
        this.o0++;
        caa caaVar = v67Var.c[i];
        long j3 = v67Var.p;
        qc7 qc7Var = v67Var.g.a;
        qj0 qj0Var2 = hr9Var.c;
        int length = le4Var != null ? le4Var.length() : 0;
        gx4[] gx4VarArr = new gx4[length];
        for (int i2 = 0; i2 < length; i2++) {
            le4Var.getClass();
            gx4VarArr[i2] = le4Var.i(i2);
        }
        byte b = hr9Var.d;
        xh3 xh3Var = this.y;
        if (b == 0 || b == 2 || b == 5) {
            hr9Var.e = true;
            tjf.q(qj0Var.n == 0);
            qj0Var.d = gr9Var;
            qj0Var.K = qc7Var;
            qj0Var.n = (byte) 1;
            qj0Var.q(z4, z2);
            qj0Var.C(gx4VarArr, caaVar, j, j3, qc7Var);
            qj0Var.D(j, z4, true);
            xh3Var.f(qj0Var);
        } else {
            hr9Var.f = true;
            qj0Var2.getClass();
            tjf.q(qj0Var2.n == 0);
            qj0Var2.d = gr9Var;
            qj0Var2.K = qc7Var;
            qj0Var2.n = (byte) 1;
            qj0Var2.q(z4, z2);
            qj0Var2.C(gx4VarArr, caaVar, j, j3, qc7Var);
            qj0Var2.D(j, z4, true);
            xh3Var.f(qj0Var2);
        }
        ce4 ce4Var = new ce4(this);
        qj0 d = hr9Var.d(v67Var);
        d.getClass();
        d.d(11, ce4Var);
        if (z3 && z2) {
            hr9Var.p();
        }
    }

    public final void h0(ov8 ov8Var) {
        this.h.i(16);
        xh3 xh3Var = this.y;
        xh3Var.b(ov8Var);
        ov8 j = xh3Var.j();
        v(j, j.a, true, true);
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        a0c a0cVar;
        int i;
        v67 v67Var;
        qc7 qc7Var;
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
                    W((he4) message.obj);
                    break;
                case 4:
                    h0((ov8) message.obj);
                    break;
                case 5:
                    this.V = (jga) message.obj;
                    break;
                case 6:
                    v0(false, true);
                    break;
                case 7:
                    J((lw2) message.obj);
                    return true;
                case 8:
                    u((u67) message.obj);
                    break;
                case 9:
                    p((u67) message.obj);
                    break;
                case 10:
                    this.d.i((qlc) message.obj);
                    M();
                    break;
                case 11:
                    j0(message.arg1);
                    break;
                case 12:
                    m0(message.arg1 != 0);
                    break;
                case 13:
                    d0(message.arg1 != 0, (lw2) message.obj);
                    break;
                case 14:
                    Y((nw8) message.obj);
                    break;
                case 15:
                    Z((nw8) message.obj);
                    break;
                case 16:
                    ov8 ov8Var = (ov8) message.obj;
                    v(ov8Var, ov8Var.a, true, false);
                    break;
                case 17:
                    f0((de4) message.obj);
                    break;
                case 18:
                    b((de4) message.obj, message.arg1);
                    break;
                case 19:
                    H((ee4) message.obj);
                    break;
                case 20:
                    L(message.arg1, message.arg2, (k2b) message.obj);
                    break;
                case 21:
                    n0((k2b) message.obj);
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
                    i0((jd4) message.obj);
                    break;
                case 29:
                    I();
                    break;
                case v28.S /* 30 */:
                    Pair pair = (Pair) message.obj;
                    q0(pair.first, (lw2) pair.second);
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
                    p0((izc) message.obj);
                    break;
                case 36:
                    k0(((Boolean) message.obj).booleanValue());
                    break;
                case 37:
                    this.Y = false;
                    he4 he4Var = this.Z;
                    if (he4Var != null) {
                        W(he4Var);
                        this.Z = null;
                        break;
                    }
                    break;
                case 38:
                    l0((jca) message.obj);
                    break;
                case 39:
                    e0((be4) message.obj);
                    break;
                case 40:
                    c0(message.arg1);
                    break;
                default:
                    return false;
            }
        } catch (be8 e) {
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
        } catch (cy3 e2) {
            q(e2, e2.a);
        } catch (fk0 e3) {
            q(e3, 1002);
        } catch (hd4 e4) {
            e = e4;
            byte b2 = e.d;
            x67 x67Var = this.K;
            if (b2 == 1 && e.r == null) {
                hr9 hr9Var = this.a[e.f];
                v67 v67Var2 = x67Var.i;
                while (true) {
                    if (v67Var2 == null) {
                        v67Var2 = x67Var.d();
                        break;
                    }
                    if (hr9Var.i(v67Var2)) {
                        break;
                    }
                    v67Var2 = v67Var2.m;
                }
                if (v67Var2 != null) {
                    e = e.a(v67Var2.g.a);
                }
            }
            int i4 = e.f;
            byte b3 = e.d;
            a0c a0cVar2 = this.h;
            if (b3 == 1 && (qc7Var = e.r) != null && z(i4, qc7Var)) {
                this.y0 = true;
                e();
                v67 k = x67Var.k(i4);
                v67 v67Var3 = x67Var.i;
                if (v67Var3 != k) {
                    while (v67Var3 != null) {
                        v67 v67Var4 = v67Var3.m;
                        if (v67Var4 == k) {
                            break;
                        }
                        v67Var3 = v67Var4;
                    }
                }
                x67Var.s(v67Var3);
                if (this.b0.e != 4) {
                    B();
                    a0cVar2.j(2);
                }
            } else {
                hd4 hd4Var = this.u0;
                if (hd4Var != null) {
                    hd4Var.addSuppressed(e);
                    e = this.u0;
                }
                if (e.d != 1 || x67Var.i == x67Var.f()) {
                    a0cVar = a0cVar2;
                } else {
                    v67 v67Var5 = x67Var.i;
                    while (true) {
                        if (v67Var5 == null) {
                            v67Var5 = x67Var.d();
                            break;
                        }
                        if (v67Var5.g.a.equals(e.r)) {
                            break;
                        }
                        v67Var5 = v67Var5.m;
                    }
                    while (true) {
                        v67Var = x67Var.i;
                        if (v67Var == v67Var5) {
                            break;
                        }
                        x67Var.a();
                    }
                    tjf.k(v67Var);
                    D(message.what);
                    w67 w67Var = v67Var.g;
                    qc7 qc7Var2 = w67Var.a;
                    long j = w67Var.b;
                    a0cVar = a0cVar2;
                    this.b0 = w(qc7Var2, j, w67Var.d, j, true, 0);
                }
                if (e.s && (this.u0 == null || (i = e.a) == 5004 || i == 5003)) {
                    b2e.h("ExoPlayerImplInternal", "Recoverable renderer error", e);
                    if (this.u0 == null) {
                        this.u0 = e;
                    }
                    zzb c = a0cVar.c(25, e);
                    Handler handler = a0cVar.a;
                    Message message2 = c.a;
                    message2.getClass();
                    handler.sendMessageAtFrontOfQueue(message2);
                    c.a();
                } else {
                    b2e.e("ExoPlayerImplInternal", "Playback error", e);
                    v0(true, false);
                    this.b0 = this.b0.f(e);
                }
            }
        } catch (nc3 e5) {
            q(e5, e5.a);
        } catch (IOException e6) {
            q(e6, 2000);
        } catch (RuntimeException e7) {
            hd4 hd4Var2 = new hd4(2, e7, ((e7 instanceof IllegalStateException) || (e7 instanceof IllegalArgumentException)) ? 1004 : 1000);
            b2e.e("ExoPlayerImplInternal", "Playback error", hd4Var2);
            v0(true, false);
            this.b0 = this.b0.f(hd4Var2);
        }
        D(message.what);
        return true;
    }

    public final void i(long j, boolean[] zArr) {
        hr9[] hr9VarArr;
        ie4 ie4Var;
        long j2;
        tjf.q(!y());
        v67 d = this.K.d();
        rlc rlcVar = d.o;
        int i = 0;
        while (true) {
            hr9VarArr = this.a;
            if (i >= hr9VarArr.length) {
                break;
            }
            if (!rlcVar.q(i)) {
                hr9VarArr[i].n();
            }
            i++;
        }
        int i2 = 0;
        while (i2 < hr9VarArr.length) {
            if (!rlcVar.q(i2) || hr9VarArr[i2].i(d)) {
                ie4Var = this;
                j2 = j;
            } else {
                ie4Var = this;
                j2 = j;
                ie4Var.h(d, i2, zArr[i2], j2);
            }
            i2++;
            this = ie4Var;
            j = j2;
        }
    }

    public final void i0(jd4 jd4Var) {
        this.w0 = jd4Var;
        lbc lbcVar = this.b0.a;
        x67 x67Var = this.K;
        x67Var.getClass();
        jd4Var.getClass();
        if (x67Var.q.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < x67Var.q.size(); i++) {
            ((v67) x67Var.q.get(i)).i();
        }
        x67Var.q = arrayList;
        x67Var.m = null;
        x67Var.p();
    }

    public final long j(lbc lbcVar, Object obj, long j) {
        ibc ibcVar = this.w;
        int i = lbcVar.g(obj, ibcVar).c;
        kbc kbcVar = this.s;
        lbcVar.n(i, kbcVar);
        if (kbcVar.e != -9223372036854775807L && kbcVar.a() && kbcVar.h) {
            return swc.X(swc.G(kbcVar.f) - kbcVar.e) - (j + ibcVar.e);
        }
        return -9223372036854775807L;
    }

    public final void j0(int i) {
        this.j0 = i;
        lbc lbcVar = this.b0.a;
        x67 x67Var = this.K;
        x67Var.g = i;
        int w = x67Var.w(lbcVar);
        if ((w & 1) != 0) {
            V(true);
        } else if ((w & 2) != 0) {
            e();
        }
        s(false);
    }

    public final Pair k(lbc lbcVar) {
        long j = 0;
        if (lbcVar.p()) {
            return Pair.create(nv8.u, 0L);
        }
        int a = lbcVar.a(this.k0);
        Pair i = lbcVar.i(this.s, this.w, a, -9223372036854775807L);
        qc7 u = this.K.u(this.b0, lbcVar, i.first, 0L, true, false);
        long longValue = ((Long) i.second).longValue();
        if (u.c()) {
            Object obj = u.a;
            ibc ibcVar = this.w;
            lbcVar.g(obj, ibcVar);
            if (u.c == ibcVar.e(u.b)) {
                ha haVar = ha.c;
            }
        } else {
            j = longValue;
        }
        return Pair.create(u, Long.valueOf(j));
    }

    public final void k0(boolean z) {
        if (!z) {
            he4 he4Var = this.Z;
            a0c a0cVar = this.h;
            if (he4Var != null && this.Y && !a0cVar.a.hasMessages(37)) {
                this.a0++;
            }
            int i = this.a0;
            if (i > 0) {
                this.R.f(new l53((Object) this, i, (byte) 8));
            }
            this.a0 = 0;
            this.Y = false;
            a0cVar.i(37);
            he4 he4Var2 = this.Z;
            if (he4Var2 != null) {
                W(he4Var2);
                this.Z = null;
                this.Y = false;
            }
        }
        this.X = z;
        c();
    }

    public final long l(v67 v67Var, int i) {
        if (v67Var == null) {
            return 0L;
        }
        if (v67Var.e) {
            hr9[] hr9VarArr = this.a;
            if (hr9VarArr[i].i(v67Var)) {
                qj0 d = hr9VarArr[i].d(v67Var);
                Objects.requireNonNull(d);
                return d.y;
            }
        }
        return v67Var.p;
    }

    public final void l0(jca jcaVar) {
        this.W = jcaVar;
        c();
    }

    public final long m(long j) {
        v67 v67Var = this.K.l;
        if (v67Var == null) {
            return 0L;
        }
        return Math.max(0L, j - (this.q0 - v67Var.p));
    }

    public final void m0(boolean z) {
        this.k0 = z;
        lbc lbcVar = this.b0.a;
        x67 x67Var = this.K;
        x67Var.h = z;
        int w = x67Var.w(lbcVar);
        if ((w & 1) != 0) {
            V(true);
        } else if ((w & 2) != 0) {
            e();
        }
        s(false);
    }

    public final void n(int i) {
        nv8 nv8Var = this.b0;
        A0(i, nv8Var.n, nv8Var.m, nv8Var.l);
    }

    public final void n0(k2b k2bVar) {
        this.c0.a(1);
        dd7 dd7Var = this.L;
        int size = dd7Var.c.size();
        if (k2bVar.c() != size) {
            k2bVar = k2bVar.a().b(0, size);
        }
        dd7Var.k = k2bVar;
        t(dd7Var.b(), false);
    }

    public final void o() {
        r0(this.z0);
    }

    public final void o0(int i) {
        nv8 nv8Var = this.b0;
        if (nv8Var.e != i) {
            if (i != 2) {
                this.v0 = -9223372036854775807L;
            }
            if (i != 3 && nv8Var.p) {
                nv8Var = nv8Var.i(false);
                this.b0 = nv8Var;
            }
            this.b0 = nv8Var.h(i);
        }
    }

    public final void p(u67 u67Var) {
        x67 x67Var = this.K;
        v67 v67Var = x67Var.l;
        if (v67Var != null && v67Var.a == u67Var) {
            x67Var.r(this.q0);
            B();
            return;
        }
        v67 v67Var2 = x67Var.m;
        if (v67Var2 == null || v67Var2.a != u67Var) {
            return;
        }
        C();
    }

    public final void p0(izc izcVar) {
        for (hr9 hr9Var : this.a) {
            qj0 qj0Var = hr9Var.a;
            byte b = qj0Var.b;
            if (b == 2 || b == 4) {
                qj0Var.d(7, izcVar);
                qj0 qj0Var2 = hr9Var.c;
                if (qj0Var2 != null) {
                    qj0Var2.d(7, izcVar);
                }
            }
        }
    }

    public final void q(IOException iOException, int i) {
        hd4 hd4Var = new hd4(0, iOException, i);
        v67 v67Var = this.K.i;
        if (v67Var != null) {
            hd4Var = hd4Var.a(v67Var.g.a);
        }
        b2e.e("ExoPlayerImplInternal", "Playback error", hd4Var);
        v0(false, false);
        this.b0 = this.b0.f(hd4Var);
    }

    public final void q0(Object obj, lw2 lw2Var) {
        for (hr9 hr9Var : this.a) {
            qj0 qj0Var = hr9Var.a;
            if (qj0Var.b == 2) {
                byte b = hr9Var.d;
                if (b == 5 || b == 3 || b == 1) {
                    qj0 qj0Var2 = hr9Var.c;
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
        if (lw2Var != null) {
            lw2Var.e();
        }
    }

    @Override // t67
    public final void r(u67 u67Var) {
        this.h.c(8, u67Var).b();
    }

    public final void r0(float f) {
        this.z0 = f;
        float f2 = f * this.T.g;
        for (hr9 hr9Var : this.a) {
            qj0 qj0Var = hr9Var.a;
            if (qj0Var.b == 1) {
                qj0Var.d(2, Float.valueOf(f2));
                qj0 qj0Var2 = hr9Var.c;
                if (qj0Var2 != null) {
                    qj0Var2.d(2, Float.valueOf(f2));
                }
            }
        }
    }

    public final void s(boolean z) {
        v67 v67Var = this.K.l;
        qc7 qc7Var = v67Var == null ? this.b0.b : v67Var.g.a;
        boolean equals = this.b0.k.equals(qc7Var);
        if (!equals) {
            this.b0 = this.b0.c(qc7Var);
        }
        nv8 nv8Var = this.b0;
        nv8Var.q = v67Var == null ? nv8Var.s : v67Var.d();
        nv8 nv8Var2 = this.b0;
        nv8Var2.r = m(nv8Var2.q);
        if ((!equals || z) && v67Var != null && v67Var.e) {
            y0(v67Var.g.a, v67Var.o);
        }
    }

    public final boolean s0() {
        nv8 nv8Var = this.b0;
        return nv8Var.l && nv8Var.n == 0;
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
    public final void t(lbc lbcVar, boolean z) {
        x67 x67Var;
        boolean z2;
        qc7 qc7Var;
        long j;
        lbc lbcVar2;
        kbc kbcVar;
        long j2;
        int i;
        long j3;
        int i2;
        boolean z3;
        boolean z4;
        boolean z5;
        int i3;
        boolean z6;
        nv8 nv8Var;
        ibc ibcVar;
        boolean z7;
        x67 x67Var2;
        long j4;
        lbc lbcVar3;
        long j5;
        long j6;
        int i4;
        lbc lbcVar4;
        ge4 ge4Var;
        int i5;
        long longValue;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        lbc lbcVar5;
        qc7 qc7Var2;
        hr9[] hr9VarArr;
        x67 x67Var3;
        boolean z12;
        long j7;
        long j8;
        nv8 nv8Var2 = this.b0;
        he4 he4Var = this.p0;
        x67 x67Var4 = this.K;
        int i6 = this.j0;
        boolean z13 = this.k0;
        kbc kbcVar2 = this.s;
        ibc ibcVar2 = this.w;
        boolean z14 = this.U;
        if (lbcVar.p()) {
            qc7 qc7Var3 = nv8.u;
            boolean z15 = (qc7Var3.equals(nv8Var2.b) && nv8Var2.s == 0) ? false : true;
            lbcVar3 = lbcVar;
            ge4Var = new ge4(qc7Var3, 0L, -9223372036854775807L, false, true, false, z15, z15 && z && !nv8Var2.a.p() && !nv8Var2.a.g(nv8Var2.b.a, ibcVar2).f, 4);
        } else {
            qc7 qc7Var4 = nv8Var2.b;
            Object obj = qc7Var4.a;
            lbc lbcVar6 = nv8Var2.a;
            if (lbcVar6.p() || lbcVar6.g(qc7Var4.a, ibcVar2).f) {
                x67Var = x67Var4;
                z2 = true;
            } else {
                x67Var = x67Var4;
                z2 = false;
            }
            long j9 = (nv8Var2.b.c() || z2) ? nv8Var2.c : nv8Var2.s;
            if (he4Var != null) {
                qc7Var = qc7Var4;
                j = 1;
                lbcVar2 = lbcVar;
                Pair S = S(lbcVar2, he4Var, true, i6, z13, kbcVar2, ibcVar2);
                if (S == null) {
                    i = lbcVar2.a(z13);
                    longValue = j9;
                    z11 = true;
                    z10 = false;
                    z9 = false;
                } else {
                    long j10 = he4Var.c;
                    Object obj2 = S.first;
                    if (j10 == -9223372036854775807L) {
                        i = lbcVar2.g(obj2, ibcVar2).c;
                        longValue = j9;
                        z8 = false;
                    } else {
                        longValue = ((Long) S.second).longValue();
                        obj = obj2;
                        i = -1;
                        z8 = true;
                    }
                    z9 = nv8Var2.e == 4;
                    z10 = z8;
                    z11 = false;
                }
                z4 = z11;
                z5 = z10;
                z3 = z9;
                i2 = -1;
                long j11 = longValue;
                kbcVar = kbcVar2;
                j2 = j11;
            } else {
                qc7Var = qc7Var4;
                j = 1;
                lbcVar2 = lbcVar;
                if (nv8Var2.a.p()) {
                    i = lbcVar2.a(z13);
                    kbcVar = kbcVar2;
                } else if (lbcVar2.b(obj) == -1) {
                    int T = T(kbcVar2, ibcVar2, i6, z13, obj, nv8Var2.a, lbcVar2);
                    kbcVar = kbcVar2;
                    lbcVar2 = lbcVar2;
                    ibcVar2 = ibcVar2;
                    if (T == -1) {
                        i3 = lbcVar2.a(z13);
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
                    kbcVar = kbcVar2;
                    if (j9 == -9223372036854775807L) {
                        int i7 = lbcVar2.g(obj, ibcVar2).c;
                        obj = obj;
                        i = i7;
                    } else if (z2) {
                        nv8Var2.a.g(qc7Var.a, ibcVar2);
                        if (nv8Var2.a.m(ibcVar2.c, kbcVar, 0L).m == nv8Var2.a.b(qc7Var.a)) {
                            Pair i8 = lbcVar2.i(kbcVar, ibcVar2, lbcVar2.g(obj, ibcVar2).c, j9 + ibcVar2.e);
                            obj = i8.first;
                            j3 = ((Long) i8.second).longValue();
                        } else if (lbcVar2.g(obj, ibcVar2).d != -9223372036854775807L) {
                            j3 = swc.k(j9, 0L, ibcVar2.d - 1);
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
                Pair i9 = lbcVar2.i(kbcVar, ibcVar2, i, -9223372036854775807L);
                obj = i9.first;
                j2 = ((Long) i9.second).longValue();
                nv8Var = nv8Var2;
                ibcVar = ibcVar2;
                z7 = z14;
                x67Var2 = x67Var;
                j4 = -9223372036854775807L;
            } else {
                nv8Var = nv8Var2;
                ibcVar = ibcVar2;
                z7 = z14;
                x67Var2 = x67Var;
                j4 = j2;
            }
            Object obj3 = obj;
            qc7 u = x67Var2.u(nv8Var, lbcVar, obj3, j2, z7, z2);
            nv8 nv8Var3 = nv8Var;
            lbcVar3 = lbcVar;
            int i10 = u.e;
            boolean z16 = i10 == i2 || ((i5 = qc7Var.e) != i2 && i10 >= i5);
            boolean equals = qc7Var.a.equals(obj3);
            boolean z17 = equals && !qc7Var.c() && !u.c() && z16;
            if (!z2 && j9 == j4) {
                Object obj4 = qc7Var.a;
                int i11 = qc7Var.b;
                if (obj4.equals(u.a)) {
                    lbcVar3.g(u.a, ibcVar);
                    if (qc7Var.c()) {
                        ibcVar.g(i11);
                    }
                    if (u.c()) {
                        ibcVar.g(u.b);
                    }
                }
            }
            if (z17) {
                u = qc7Var;
            }
            if (!u.c()) {
                if (equals && qc7Var.c()) {
                    lbcVar3.g(obj3, ibcVar).getClass();
                    fa a = ha.c.a(qc7Var.b);
                    a.getClass();
                    long j12 = nv8Var3.c;
                    if (j12 == -9223372036854775807L || 0 > j12) {
                        int i12 = a.a;
                        int i13 = qc7Var.c;
                        if (i12 > i13 && a.d[i13] == 2) {
                            long j13 = lbcVar3.g(obj3, ibcVar).d;
                            j5 = j13 != -9223372036854775807L ? Math.min(j13 - j, j2) : j2;
                            j6 = j5;
                        }
                    }
                }
                j5 = j2;
                j6 = j4;
            } else if (u.equals(qc7Var)) {
                j6 = j4;
                j5 = nv8Var3.s;
            } else {
                lbcVar3.g(u.a, ibcVar);
                if (u.c == ibcVar.e(u.b)) {
                    ha haVar = ha.c;
                }
                j6 = j4;
                j5 = 0;
            }
            boolean z18 = (u.equals(nv8Var3.b) && j5 == nv8Var3.s) ? false : true;
            int i14 = lbcVar3.b(nv8Var3.b.a) == -1 ? 4 : 3;
            Object obj5 = u.a;
            Object obj6 = nv8Var3.b.a;
            boolean equals2 = obj5.equals(obj6);
            lbc lbcVar7 = obj6;
            if (equals2) {
                lbcVar7 = obj6;
                if (u.b != -1) {
                    lbcVar3.g(u.a, ibcVar).getClass();
                    fa a2 = ha.c.a(u.b);
                    int i15 = u.c;
                    int[] iArr = a2.d;
                    if (i15 < iArr.length) {
                        int i16 = iArr[i15];
                        lbcVar7 = i15;
                    }
                    i4 = 0;
                    lbcVar4 = i15;
                    ge4Var = new ge4(u, j5, j6, z3, z4, z5, z18, (z18 || !z || nv8Var3.a.p() || nv8Var3.a.g(nv8Var3.b.a, ibcVar).f) ? false : true, i4);
                }
            }
            i4 = i14;
            lbcVar4 = lbcVar7;
            ge4Var = new ge4(u, j5, j6, z3, z4, z5, z18, (z18 || !z || nv8Var3.a.p() || nv8Var3.a.g(nv8Var3.b.a, ibcVar).f) ? false : true, i4);
        }
        qc7 qc7Var5 = ge4Var.a;
        long j14 = ge4Var.b;
        try {
            if (ge4Var.e) {
                if (this.b0.e != 1) {
                    o0(4);
                }
                N(false, false, false, true);
            }
            hr9[] hr9VarArr2 = this.a;
            int length = hr9VarArr2.length;
            int i17 = 0;
            lbc lbcVar8 = lbcVar4;
            while (i17 < length) {
                hr9 hr9Var = hr9VarArr2[i17];
                qj0 qj0Var = hr9Var.a;
                boolean equals3 = qj0Var.J.equals(lbcVar3);
                if (equals3 == 0) {
                    qj0Var.J = lbcVar3;
                    qj0Var.J();
                    qj0Var.z();
                }
                qj0 qj0Var2 = hr9Var.c;
                if (qj0Var2 != null && !qj0Var2.J.equals(lbcVar3)) {
                    qj0Var2.J = lbcVar3;
                    qj0Var2.J();
                    qj0Var2.z();
                }
                i17++;
                lbcVar8 = equals3;
            }
            try {
                if (ge4Var.g) {
                    lbc lbcVar9 = lbcVar3;
                    if (!lbcVar9.p()) {
                        try {
                            for (v67 v67Var = this.K.i; v67Var != null; v67Var = v67Var.m) {
                                if (v67Var.g.a.equals(qc7Var5)) {
                                    v67Var.g = this.K.l(lbcVar9, v67Var.g);
                                }
                            }
                            qc7Var2 = qc7Var5;
                            try {
                                j14 = X(qc7Var2, j14, y(), ge4Var.d);
                                nv8 nv8Var4 = this.b0;
                                qc7 qc7Var6 = qc7Var2;
                                C0(lbcVar, qc7Var6, nv8Var4.a, nv8Var4.b, !ge4Var.f ? j14 : -9223372036854775807L, false);
                                if (!ge4Var.g || ge4Var.c != this.b0.c) {
                                    long j15 = ge4Var.c;
                                    z12 = ge4Var.h;
                                    if (z12) {
                                        j7 = this.b0.d;
                                        j8 = j14;
                                    } else {
                                        j8 = j14;
                                        j7 = j8;
                                    }
                                    this.b0 = w(qc7Var6, j8, j15, j7, z12, ge4Var.i);
                                }
                                O();
                                Q(lbcVar, this.b0.a);
                                this.b0 = this.b0.j(lbcVar);
                                if (!lbcVar.p()) {
                                    this.p0 = null;
                                }
                                s(false);
                                this.h.j(2);
                            } catch (Throwable th) {
                                th = th;
                                j14 = j14;
                                lbcVar5 = lbcVar9;
                                nv8 nv8Var5 = this.b0;
                                lbc lbcVar10 = nv8Var5.a;
                                qc7 qc7Var7 = nv8Var5.b;
                                qc7 qc7Var8 = qc7Var2;
                                C0(lbcVar5, qc7Var8, lbcVar10, qc7Var7, !ge4Var.f ? j14 : -9223372036854775807L, false);
                                if (!ge4Var.g) {
                                }
                                long j16 = ge4Var.c;
                                boolean z19 = ge4Var.h;
                                this.b0 = w(qc7Var8, j14, j16, !z19 ? j14 : this.b0.d, z19, ge4Var.i);
                                O();
                                Q(lbcVar5, this.b0.a);
                                this.b0 = this.b0.j(lbcVar5);
                                if (!lbcVar5.p()) {
                                }
                                s(false);
                                this.h.j(2);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            qc7Var2 = qc7Var5;
                        }
                    }
                } else {
                    try {
                        long[] jArr = new long[this.a.length];
                        int i18 = 0;
                        while (true) {
                            hr9VarArr = this.a;
                            if (i18 >= hr9VarArr.length) {
                                break;
                            }
                            jArr[i18] = l(this.K.j[i18], i18);
                            i18++;
                        }
                        long[] jArr2 = new long[hr9VarArr.length];
                        int i19 = 0;
                        while (true) {
                            int length2 = this.a.length;
                            x67Var3 = this.K;
                            if (i19 >= length2) {
                                break;
                            }
                            jArr2[i19] = l(x67Var3.k[i19], i19);
                            i19++;
                        }
                        int x = x67Var3.x(lbcVar3, this.q0, jArr, jArr2);
                        if ((x & 1) != 0) {
                            V(false);
                        } else if ((x & 2) != 0) {
                            e();
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        lbcVar8 = lbcVar3;
                        lbcVar5 = lbcVar8;
                        qc7Var2 = qc7Var5;
                        nv8 nv8Var52 = this.b0;
                        lbc lbcVar102 = nv8Var52.a;
                        qc7 qc7Var72 = nv8Var52.b;
                        qc7 qc7Var82 = qc7Var2;
                        C0(lbcVar5, qc7Var82, lbcVar102, qc7Var72, !ge4Var.f ? j14 : -9223372036854775807L, false);
                        if (!ge4Var.g || ge4Var.c != this.b0.c) {
                            long j162 = ge4Var.c;
                            boolean z192 = ge4Var.h;
                            this.b0 = w(qc7Var82, j14, j162, !z192 ? j14 : this.b0.d, z192, ge4Var.i);
                        }
                        O();
                        Q(lbcVar5, this.b0.a);
                        this.b0 = this.b0.j(lbcVar5);
                        if (!lbcVar5.p()) {
                            this.p0 = null;
                        }
                        s(false);
                        this.h.j(2);
                        throw th;
                    }
                }
                qc7Var2 = qc7Var5;
                nv8 nv8Var42 = this.b0;
                qc7 qc7Var62 = qc7Var2;
                C0(lbcVar, qc7Var62, nv8Var42.a, nv8Var42.b, !ge4Var.f ? j14 : -9223372036854775807L, false);
                if (!ge4Var.g) {
                }
                long j152 = ge4Var.c;
                z12 = ge4Var.h;
                if (z12) {
                }
                this.b0 = w(qc7Var62, j8, j152, j7, z12, ge4Var.i);
                O();
                Q(lbcVar, this.b0.a);
                this.b0 = this.b0.j(lbcVar);
                if (!lbcVar.p()) {
                }
                s(false);
                this.h.j(2);
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Throwable th5) {
            th = th5;
            lbcVar5 = lbcVar3;
        }
    }

    public final boolean t0(lbc lbcVar, qc7 qc7Var) {
        if (qc7Var.c() || lbcVar.p()) {
            return false;
        }
        int i = lbcVar.g(qc7Var.a, this.w).c;
        kbc kbcVar = this.s;
        lbcVar.n(i, kbcVar);
        return kbcVar.a() && kbcVar.h && kbcVar.e != -9223372036854775807L;
    }

    public final void u(u67 u67Var) {
        v67 v67Var;
        ie4 ie4Var;
        x67 x67Var = this.K;
        v67 v67Var2 = x67Var.l;
        xh3 xh3Var = this.y;
        if (v67Var2 == null || v67Var2.a != u67Var) {
            int i = 0;
            while (true) {
                if (i >= x67Var.q.size()) {
                    v67Var = null;
                    break;
                }
                v67Var = (v67) x67Var.q.get(i);
                if (v67Var.a == u67Var) {
                    break;
                } else {
                    i++;
                }
            }
            if (v67Var != null) {
                tjf.q(!v67Var.e);
                float f = xh3Var.j().a;
                nv8 nv8Var = this.b0;
                v67Var.f(f, nv8Var.a, nv8Var.l);
                v67 v67Var3 = x67Var.m;
                if (v67Var3 == null || v67Var3.a != u67Var) {
                    return;
                }
                C();
                return;
            }
            return;
        }
        v67Var2.getClass();
        if (!v67Var2.e) {
            float f2 = xh3Var.j().a;
            nv8 nv8Var2 = this.b0;
            v67Var2.f(f2, nv8Var2.a, nv8Var2.l);
        }
        y0(v67Var2.g.a, v67Var2.o);
        if (v67Var2 == x67Var.i) {
            P(v67Var2.g.b, true);
            tjf.q(!y());
            i(x67Var.d().e(), new boolean[this.a.length]);
            a0(v67Var2);
            nv8 nv8Var3 = this.b0;
            qc7 qc7Var = nv8Var3.b;
            long j = v67Var2.g.b;
            ie4Var = this;
            ie4Var.b0 = w(qc7Var, j, nv8Var3.c, j, false, 5);
        } else {
            ie4Var = this;
        }
        ie4Var.B();
    }

    public final void u0() {
        v67 v67Var = this.K.i;
        if (v67Var == null) {
            return;
        }
        rlc rlcVar = v67Var.o;
        int i = 0;
        while (true) {
            hr9[] hr9VarArr = this.a;
            if (i >= hr9VarArr.length) {
                return;
            }
            if (rlcVar.q(i)) {
                hr9VarArr[i].p();
            }
            i++;
        }
    }

    public final void v(ov8 ov8Var, float f, boolean z, boolean z2) {
        int i;
        if (z) {
            if (z2) {
                this.c0.a(1);
            }
            this.b0 = this.b0.g(ov8Var);
        }
        float f2 = ov8Var.a;
        v67 v67Var = this.K.i;
        while (true) {
            i = 0;
            if (v67Var == null) {
                break;
            }
            le4[] le4VarArr = (le4[]) v67Var.o.d;
            int length = le4VarArr.length;
            while (i < length) {
                le4 le4Var = le4VarArr[i];
                if (le4Var != null) {
                    le4Var.q(f2);
                }
                i++;
            }
            v67Var = v67Var.m;
        }
        hr9[] hr9VarArr = this.a;
        int length2 = hr9VarArr.length;
        while (i < length2) {
            hr9 hr9Var = hr9VarArr[i];
            float f3 = ov8Var.a;
            hr9Var.a.E(f, f3);
            qj0 qj0Var = hr9Var.c;
            if (qj0Var != null) {
                qj0Var.E(f, f3);
            }
            i++;
        }
    }

    public final void v0(boolean z, boolean z2) {
        N(z || !this.l0, false, true, false);
        this.c0.a(z2 ? 1 : 0);
        wh3 wh3Var = this.f;
        ConcurrentHashMap concurrentHashMap = wh3Var.p;
        jw8 jw8Var = this.O;
        vh3 vh3Var = (vh3) concurrentHashMap.get(jw8Var);
        if (vh3Var != null) {
            int i = vh3Var.a - 1;
            vh3Var.a = i;
            if (i == 0) {
                concurrentHashMap.remove(jw8Var);
                wh3Var.d();
            }
        }
        this.T.c(1, this.b0.l);
        o0(1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final nv8 w(qc7 qc7Var, long j, long j2, long j3, boolean z, int i) {
        zp9 zp9Var;
        v67 v67Var;
        boolean z2;
        this.t0 = (!this.t0 && j == this.b0.s && qc7Var.equals(this.b0.b)) ? false : true;
        O();
        nv8 nv8Var = this.b0;
        ilc ilcVar = nv8Var.h;
        rlc rlcVar = nv8Var.i;
        List list = nv8Var.j;
        if (this.L.l) {
            v67 v67Var2 = this.K.i;
            if (v67Var2 == null) {
                ilcVar = ilc.d;
                rlcVar = this.e;
            } else {
                ilcVar = v67Var2.n;
                rlcVar = v67Var2.o;
            }
            le4[] le4VarArr = (le4[]) rlcVar.d;
            v06 v06Var = new v06(4);
            boolean z3 = false;
            for (le4 le4Var : le4VarArr) {
                if (le4Var != null) {
                    ct7 ct7Var = le4Var.i(0).m;
                    if (ct7Var == null) {
                        v06Var.c(new ct7(new at7[0]));
                    } else {
                        v06Var.c(ct7Var);
                        z3 = true;
                    }
                }
            }
            if (z3) {
                zp9Var = v06Var.g();
            } else {
                zv4 zv4Var = x06.b;
                zp9Var = zp9.e;
            }
            list = zp9Var;
            if (v67Var2 != null) {
                w67 w67Var = v67Var2.g;
                if (w67Var.d != j2) {
                    v67Var2.g = w67Var.a(j2);
                }
            }
            hr9[] hr9VarArr = this.a;
            if (!y() && (v67Var = this.K.i) != null) {
                rlc rlcVar2 = v67Var.o;
                int i2 = 0;
                boolean z4 = false;
                while (true) {
                    if (i2 >= hr9VarArr.length) {
                        z2 = true;
                        break;
                    }
                    if (rlcVar2.q(i2)) {
                        if (hr9VarArr[i2].a.b != 1) {
                            z2 = false;
                            break;
                        }
                        if (((gr9[]) rlcVar2.c)[i2].a != 0) {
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
        } else if (!qc7Var.equals(nv8Var.b)) {
            ilcVar = ilc.d;
            rlcVar = this.e;
            zv4 zv4Var2 = x06.b;
            list = zp9.e;
        }
        rlc rlcVar3 = rlcVar;
        List list2 = list;
        ilc ilcVar2 = ilcVar;
        if (z) {
            fe4 fe4Var = this.c0;
            if (!fe4Var.d || fe4Var.e == 5) {
                fe4Var.a = true;
                fe4Var.d = true;
                fe4Var.e = i;
            } else {
                tjf.f(i == 5);
            }
        }
        nv8 nv8Var2 = this.b0;
        return nv8Var2.d(qc7Var, j, j2, j3, m(nv8Var2.q), ilcVar2, rlcVar3, list2);
    }

    public final void w0() {
        xh3 xh3Var = this.y;
        xh3Var.b = false;
        lj2 lj2Var = (lj2) xh3Var.c;
        if (lj2Var.c) {
            lj2Var.a(lj2Var.p());
            lj2Var.c = false;
        }
        for (hr9 hr9Var : this.a) {
            qj0 qj0Var = hr9Var.c;
            qj0 qj0Var2 = hr9Var.a;
            if (hr9.k(qj0Var2)) {
                hr9.b(qj0Var2);
            }
            if (qj0Var != null && qj0Var.n != 0) {
                hr9.b(qj0Var);
            }
        }
    }

    public final void x0() {
        v67 v67Var = this.K.l;
        boolean z = this.i0 || (v67Var != null && v67Var.a.f());
        nv8 nv8Var = this.b0;
        if (z != nv8Var.g) {
            this.b0 = nv8Var.b(z);
        }
    }

    public final boolean y() {
        for (int i = 0; i < this.a.length; i++) {
            x67 x67Var = this.K;
            if (x67Var.i != x67Var.j[i]) {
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
    public final void y0(qc7 qc7Var, rlc rlcVar) {
        boolean z;
        int length;
        int i;
        v67 v67Var = this.K.l;
        v67Var.getClass();
        m(v67Var.d());
        if (t0(this.b0.a, v67Var.g.a)) {
            long j = this.M.h;
        }
        lbc lbcVar = this.b0.a;
        float f = this.y.j().a;
        boolean z2 = this.b0.l;
        le4[] le4VarArr = (le4[]) rlcVar.d;
        wh3 wh3Var = this.f;
        wh3Var.getClass();
        b16 b16Var = wh3Var.o;
        jw8 jw8Var = this.O;
        Integer num = (Integer) b16Var.get(jw8Var.a);
        int intValue = (num == null || num.intValue() == -1) ? wh3Var.l : num.intValue();
        vh3 vh3Var = (vh3) wh3Var.p.get(jw8Var);
        vh3Var.getClass();
        if (intValue == -1) {
            y57 y57Var = lbcVar.m(lbcVar.g(qc7Var.a, wh3Var.b).c, wh3Var.a, 0L).b.b;
            if (y57Var != null) {
                String scheme = y57Var.a.getScheme();
                if (TextUtils.isEmpty(scheme) || wh3.r.contains(scheme)) {
                    z = true;
                    length = le4VarArr.length;
                    i = 0;
                    int i2 = 0;
                    while (true) {
                        int i3 = 13107200;
                        if (i >= length) {
                            le4 le4Var = le4VarArr[i];
                            if (le4Var != null) {
                                switch (le4Var.c().c) {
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
                                        qe8.d();
                                        break;
                                }
                                return;
                            }
                            i++;
                        } else {
                            intValue = swc.j(i2, 13107200, 210239488);
                        }
                    }
                }
            }
            z = false;
            length = le4VarArr.length;
            i = 0;
            int i22 = 0;
            while (true) {
                int i32 = 13107200;
                if (i >= length) {
                }
                i++;
            }
        }
        vh3Var.c = intValue;
        wh3Var.d();
    }

    public final boolean z(int i, qc7 qc7Var) {
        x67 x67Var = this.K;
        v67 v67Var = x67Var.k[i];
        if (v67Var == null || !v67Var.g.a.equals(qc7Var)) {
            return false;
        }
        return this.a[i].h(x67Var.k[i]);
    }

    public final void z0(List list, int i, int i2) {
        this.c0.a(1);
        dd7 dd7Var = this.L;
        dd7Var.getClass();
        ArrayList arrayList = dd7Var.c;
        tjf.f(i >= 0 && i <= i2 && i2 <= arrayList.size());
        tjf.f(list.size() == i2 - i);
        for (int i3 = i; i3 < i2; i3++) {
            ((cd7) arrayList.get(i3)).a.t((d67) list.get(i3 - i));
        }
        t(dd7Var.b(), false);
    }
}
