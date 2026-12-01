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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class j84 implements Handler.Callback, bx6, wjc {
    public static final long x0 = jhc.i0(10000);
    public final ArrayList E;
    public final xlb F;
    public final q74 G;
    public final fx6 H;
    public final m37 I;
    public final id3 J;
    public final short K;
    public final wk8 L;
    public final boolean M;
    public final kb3 N;
    public final zlb O;
    public final boolean P;
    public final n00 Q;
    public boolean R;
    public u3a S;
    public yz9 T;
    public boolean U;
    public boolean V;
    public i84 W;
    public int X;
    public bk8 Y;
    public g84 Z;
    public final kf9[] a;
    public boolean a0;
    public final fh0[] b;
    public boolean b0;
    public final boolean[] c;
    public boolean c0;
    public final se3 d;
    public boolean d0;
    public final g7c e;
    public long e0;
    public final kd3 f;
    public boolean f0;
    public int g0;
    public final zlb h;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public int l0;
    public i84 m0;
    public final pqf n;
    public long n0;
    public long o0;
    public int p0;
    public boolean q0;
    public final Looper r;
    public l74 r0;
    public final bxb s;
    public long s0;
    public n74 t0;
    public long u0;
    public boolean v0;
    public final zwb w;
    public float w0;
    public final long x;
    public final ld3 y;

    /* JADX WARN: Type inference failed for: r9v5, types: [int, short] */
    public j84(Context context, fh0[] fh0VarArr, fh0[] fh0VarArr2, se3 se3Var, g7c g7cVar, kd3 kd3Var, rb3 rb3Var, int i, boolean z, kb3 kb3Var, u3a u3aVar, id3 id3Var, long j, boolean z2, Looper looper, xlb xlbVar, q74 q74Var, wk8 wk8Var, final wjc wjcVar, boolean z3) {
        n74 n74Var = n74.a;
        this.u0 = -9223372036854775807L;
        this.G = q74Var;
        this.d = se3Var;
        this.e = g7cVar;
        this.f = kd3Var;
        this.g0 = i;
        this.h0 = z;
        this.S = u3aVar;
        this.J = id3Var;
        this.K = (int) j;
        this.b0 = false;
        this.M = z2;
        this.F = xlbVar;
        this.L = wk8Var;
        this.t0 = n74Var;
        this.N = kb3Var;
        this.w0 = 1.0f;
        this.T = yz9.b;
        this.R = z3;
        this.s0 = -9223372036854775807L;
        this.e0 = -9223372036854775807L;
        this.x = kd3Var.m;
        ywb ywbVar = cxb.a;
        bk8 k = bk8.k(g7cVar);
        this.Y = k;
        this.Z = new g84(k);
        this.b = new fh0[fh0VarArr.length];
        this.c = new boolean[fh0VarArr.length];
        se3Var.getClass();
        this.a = new kf9[fh0VarArr.length];
        boolean z4 = false;
        for (int i2 = 0; i2 < fh0VarArr.length; i2++) {
            fh0 fh0Var = fh0VarArr[i2];
            fh0Var.e = i2;
            fh0Var.f = wk8Var;
            fh0Var.h = xlbVar;
            this.b[i2] = fh0Var;
            fh0 fh0Var2 = this.b[i2];
            synchronized (fh0Var2.a) {
                fh0Var2.J = se3Var;
            }
            fh0 fh0Var3 = fh0VarArr2[i2];
            if (fh0Var3 != null) {
                fh0Var3.e = i2;
                fh0Var3.f = wk8Var;
                fh0Var3.h = xlbVar;
                z4 = true;
            }
            this.a[i2] = new kf9(fh0VarArr[i2], fh0Var3, i2);
        }
        this.P = z4;
        this.y = new ld3(this, xlbVar);
        this.E = new ArrayList();
        this.s = new bxb();
        this.w = new zwb();
        x1f.p(se3Var.a == null);
        se3Var.a = this;
        se3Var.b = rb3Var;
        se3Var.g = se3Var.f;
        this.q0 = true;
        zlb a = xlbVar.a(looper, null);
        this.O = a;
        this.H = new fx6(kb3Var, a, new pv3(this, (byte) 15), fh0VarArr.length);
        this.I = new m37(this, kb3Var, a, wk8Var, rb3Var);
        pqf pqfVar = new pqf((byte) 2);
        this.n = pqfVar;
        Looper p = pqfVar.p();
        this.r = p;
        zlb a2 = xlbVar.a(p, this);
        this.h = a2;
        this.Q = new n00(context, p, this);
        a2.c(35, new wjc() { // from class: b84
            @Override // wjc
            public final void b(long j2, long j3, kq4 kq4Var, MediaFormat mediaFormat) {
                wjcVar.b(j2, j3, kq4Var, mediaFormat);
                j84.this.b(j2, j3, kq4Var, mediaFormat);
            }
        }).b();
        a2.c(39, new c84(this)).b();
    }

    public static Pair S(cxb cxbVar, i84 i84Var, boolean z, int i, boolean z2, bxb bxbVar, zwb zwbVar) {
        int T;
        cxb cxbVar2 = i84Var.a;
        if (cxbVar.p()) {
            return null;
        }
        cxb cxbVar3 = cxbVar2.p() ? cxbVar : cxbVar2;
        try {
            Pair i2 = cxbVar3.i(bxbVar, zwbVar, i84Var.b, i84Var.c);
            if (!cxbVar.equals(cxbVar3)) {
                if (cxbVar.b(i2.first) == -1) {
                    if (!z || (T = T(bxbVar, zwbVar, i, z2, i2.first, cxbVar3, cxbVar)) == -1) {
                        return null;
                    }
                    return cxbVar.i(bxbVar, zwbVar, T, -9223372036854775807L);
                }
                if (cxbVar3.g(i2.first, zwbVar).f && cxbVar3.m(zwbVar.c, bxbVar, 0L).m == cxbVar3.b(i2.first)) {
                    return cxbVar.i(bxbVar, zwbVar, cxbVar.g(i2.first, zwbVar).c, i84Var.c);
                }
            }
            return i2;
        } catch (IndexOutOfBoundsException unused) {
            return null;
        }
    }

    public static int T(bxb bxbVar, zwb zwbVar, int i, boolean z, Object obj, cxb cxbVar, cxb cxbVar2) {
        bxb bxbVar2 = bxbVar;
        cxb cxbVar3 = cxbVar;
        Object obj2 = cxbVar3.m(cxbVar3.g(obj, zwbVar).c, bxbVar, 0L).a;
        for (int i2 = 0; i2 < cxbVar2.o(); i2++) {
            if (cxbVar2.m(i2, bxbVar, 0L).a.equals(obj2)) {
                return i2;
            }
        }
        int b = cxbVar3.b(obj);
        int h = cxbVar3.h();
        int i3 = -1;
        int i4 = 0;
        while (i4 < h && i3 == -1) {
            cxb cxbVar4 = cxbVar3;
            int d = cxbVar4.d(b, zwbVar, bxbVar2, i, z);
            if (d == -1) {
                break;
            }
            i3 = cxbVar2.b(cxbVar4.l(d));
            i4++;
            cxbVar3 = cxbVar4;
            b = d;
            bxbVar2 = bxbVar;
        }
        if (i3 == -1) {
            return -1;
        }
        return cxbVar2.f(i3, zwbVar, false).c;
    }

    public static boolean x(dx6 dx6Var) {
        if (dx6Var != null) {
            try {
                po6 po6Var = dx6Var.a;
                if (dx6Var.e) {
                    for (tx9 tx9Var : dx6Var.c) {
                        if (tx9Var != null) {
                            tx9Var.g();
                        }
                    }
                } else {
                    po6Var.j();
                }
                if ((!dx6Var.e ? 0L : po6Var.e()) != Long.MIN_VALUE) {
                    return true;
                }
            } catch (IOException unused) {
            }
        }
        return false;
    }

    public final boolean A(int i, z27 z27Var) {
        fx6 fx6Var = this.H;
        dx6 dx6Var = fx6Var.k[i];
        if (dx6Var == null || !dx6Var.g.a.equals(z27Var)) {
            return false;
        }
        return this.a[i].h(fx6Var.k[i]);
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
        bk8 bk8Var = this.Y;
        if (bk8Var.l == z2 && bk8Var.n == i2 && bk8Var.m == i3) {
            return;
        }
        this.Y = bk8Var.e(i3, i2, z2);
        D0(false, false);
        fx6 fx6Var = this.H;
        for (dx6 dx6Var = fx6Var.i; dx6Var != null; dx6Var = dx6Var.m) {
            for (l84 l84Var : (l84[]) dx6Var.o.d) {
                if (l84Var != null) {
                    l84Var.h(z2);
                }
            }
        }
        if (!s0()) {
            w0();
            B0();
            bk8 bk8Var2 = this.Y;
            if (bk8Var2.p) {
                this.Y = bk8Var2.i(false);
            }
            fx6Var.r(this.n0);
            return;
        }
        int i4 = this.Y.e;
        zlb zlbVar = this.h;
        if (i4 != 3) {
            if (i4 == 2) {
                zlbVar.h(2);
            }
        } else {
            ld3 ld3Var = this.y;
            ld3Var.b = true;
            ((cg2) ld3Var.c).b();
            u0();
            zlbVar.h(2);
        }
    }

    public final boolean B() {
        dx6 dx6Var = this.H.i;
        long j = dx6Var.g.e;
        if (dx6Var.e) {
            return j == -9223372036854775807L || this.Y.s < j || !s0();
        }
        return false;
    }

    public final void B0() {
        long j;
        float f;
        long j2;
        dx6 dx6Var = this.H.i;
        if (dx6Var != null) {
            long n = dx6Var.e ? dx6Var.a.n() : -9223372036854775807L;
            if (n != -9223372036854775807L) {
                if (!dx6Var.g()) {
                    this.H.s(dx6Var);
                    f();
                    s(false);
                    C();
                }
                Q(n, true);
                if (n != this.Y.s) {
                    bk8 bk8Var = this.Y;
                    this.Y = w(bk8Var.b, n, bk8Var.c, n, true, 5);
                }
            } else {
                ld3 ld3Var = this.y;
                boolean y = y();
                cg2 cg2Var = (cg2) ld3Var.c;
                fh0 fh0Var = (fh0) ld3Var.e;
                if (fh0Var == null || fh0Var.n() || ((y && ((fh0) ld3Var.e).n != 2) || (!((fh0) ld3Var.e).o() && (y || ((fh0) ld3Var.e).m())))) {
                    ld3Var.a = true;
                    if (ld3Var.b) {
                        cg2Var.b();
                    }
                } else {
                    np6 np6Var = (np6) ld3Var.f;
                    np6Var.getClass();
                    long j3 = np6Var.j();
                    if (ld3Var.a) {
                        if (j3 >= cg2Var.j()) {
                            ld3Var.a = false;
                            if (ld3Var.b) {
                                cg2Var.b();
                            }
                        } else if (cg2Var.c) {
                            cg2Var.a(cg2Var.j());
                            cg2Var.c = false;
                        }
                    }
                    cg2Var.a(j3);
                    ck8 i = np6Var.i();
                    if (!i.equals((ck8) cg2Var.e)) {
                        cg2Var.c(i);
                        ((j84) ld3Var.d).h.c(16, i).b();
                    }
                }
                long j4 = ld3Var.j();
                this.n0 = j4;
                long j5 = j4 - dx6Var.p;
                long j6 = this.Y.s;
                if (!this.E.isEmpty() && !this.Y.b.c()) {
                    if (this.q0) {
                        this.q0 = false;
                    }
                    bk8 bk8Var2 = this.Y;
                    bk8Var2.a.b(bk8Var2.b.a);
                    int min = Math.min(this.p0, this.E.size());
                    if (min > 0 && this.E.get(min - 1) != null) {
                        kic.d();
                        return;
                    } else {
                        if (min < this.E.size() && this.E.get(min) != null) {
                            kic.d();
                            return;
                        }
                        this.p0 = min;
                    }
                }
                if (this.y.k()) {
                    boolean z = !this.Z.d;
                    bk8 bk8Var3 = this.Y;
                    this.Y = w(bk8Var3.b, j5, bk8Var3.c, j5, z, 6);
                } else {
                    bk8 bk8Var4 = this.Y;
                    bk8Var4.s = j5;
                    bk8Var4.t = SystemClock.elapsedRealtime();
                }
            }
            this.Y.q = this.H.l.d();
            bk8 bk8Var5 = this.Y;
            bk8Var5.r = n(bk8Var5.q);
            bk8 bk8Var6 = this.Y;
            if (bk8Var6.l && bk8Var6.e == 3 && t0(bk8Var6.a, bk8Var6.b)) {
                bk8 bk8Var7 = this.Y;
                float f2 = 1.0f;
                if (bk8Var7.o.a == 1.0f) {
                    id3 id3Var = this.J;
                    long k = k(bk8Var7.a, bk8Var7.b.a, bk8Var7.s);
                    long j7 = this.Y.r;
                    if (id3Var.c != -9223372036854775807L) {
                        long j8 = k - j7;
                        long j9 = id3Var.m;
                        if (j9 == -9223372036854775807L) {
                            id3Var.m = j8;
                            id3Var.n = 0L;
                        } else {
                            id3Var.m = Math.max(j8, (long) ((j8 * 9.999871E-4f) + (j9 * 0.999f)));
                            id3Var.n = (long) ((9.999871E-4f * Math.abs(j8 - r9)) + (id3Var.n * 0.999f));
                        }
                        if (id3Var.l != -9223372036854775807L) {
                            j = 1000;
                            if (SystemClock.elapsedRealtime() - id3Var.l < 1000) {
                                f2 = id3Var.k;
                            }
                        } else {
                            j = 1000;
                        }
                        id3Var.l = SystemClock.elapsedRealtime();
                        long j10 = (id3Var.n * 3) + id3Var.m;
                        if (id3Var.h > j10) {
                            float T = jhc.T(j);
                            f = 1.0E-7f;
                            long[] jArr = {j10, id3Var.e, id3Var.h - (((long) ((id3Var.k - 1.0f) * T)) + ((long) ((id3Var.i - 1.0f) * T)))};
                            j2 = jArr[0];
                            for (int i2 = 1; i2 < 3; i2++) {
                                long j11 = jArr[i2];
                                if (j11 > j2) {
                                    j2 = j11;
                                }
                            }
                            id3Var.h = j2;
                        } else {
                            f = 1.0E-7f;
                            j2 = jhc.j(k - ((long) (Math.max(0.0f, id3Var.k - 1.0f) / 1.0E-7f)), id3Var.h, j10);
                            id3Var.h = j2;
                            long j12 = id3Var.g;
                            if (j12 != -9223372036854775807L && j2 > j12) {
                                id3Var.h = j12;
                                j2 = j12;
                            }
                        }
                        long j13 = k - j2;
                        if (Math.abs(j13) < id3Var.a) {
                            id3Var.k = 1.0f;
                        } else {
                            f2 = jhc.h((f * j13) + 1.0f, id3Var.j, id3Var.i);
                            id3Var.k = f2;
                        }
                    }
                    if (this.y.i().a != f2) {
                        ck8 ck8Var = new ck8(f2, this.Y.o.b);
                        this.h.g(16);
                        this.y.c(ck8Var);
                        v(this.Y.o, this.y.i().a, false, false);
                    }
                }
            }
        }
    }

    public final void C() {
        boolean c;
        if (x(this.H.l)) {
            dx6 dx6Var = this.H.l;
            long n = n(!dx6Var.e ? 0L : dx6Var.a.e());
            dx6 dx6Var2 = this.H.i;
            long j = t0(this.Y.a, dx6Var.g.a) ? this.J.h : -9223372036854775807L;
            wk8 wk8Var = this.L;
            cxb cxbVar = this.Y.a;
            z27 z27Var = dx6Var.g.a;
            float f = this.y.i().a;
            boolean z = this.Y.l;
            ld6 ld6Var = new ld6(wk8Var, cxbVar, z27Var, n, f, this.d0, j);
            c = this.f.c(ld6Var);
            dx6 dx6Var3 = this.H.i;
            if (!c && dx6Var3.e && n < 500000 && this.x > 0) {
                dx6Var3.a.l(this.Y.s);
                c = this.f.c(ld6Var);
            }
        } else {
            c = false;
        }
        this.f0 = c;
        if (c) {
            dx6 dx6Var4 = this.H.l;
            dx6Var4.getClass();
            ce6 ce6Var = new ce6();
            ce6Var.a = this.n0 - dx6Var4.p;
            float f2 = this.y.i().a;
            x1f.f(f2 > 0.0f || f2 == -3.4028235E38f);
            ce6Var.b = f2;
            long j2 = this.e0;
            x1f.f(j2 >= 0 || j2 == -9223372036854775807L);
            ce6Var.c = j2;
            de6 de6Var = new de6(ce6Var);
            x1f.p(dx6Var4.m == null);
            dx6Var4.a.r(de6Var);
        }
        x0();
    }

    public final void C0(cxb cxbVar, z27 z27Var, cxb cxbVar2, z27 z27Var2, long j, boolean z) {
        boolean t0 = t0(cxbVar, z27Var);
        Object obj = z27Var.a;
        if (!t0) {
            ck8 ck8Var = z27Var.c() ? ck8.d : this.Y.o;
            ld3 ld3Var = this.y;
            if (ld3Var.i().equals(ck8Var)) {
                return;
            }
            this.h.g(16);
            ld3Var.c(ck8Var);
            v(this.Y.o, ck8Var.a, false, false);
            return;
        }
        zwb zwbVar = this.w;
        int i = cxbVar.g(obj, zwbVar).c;
        bxb bxbVar = this.s;
        cxbVar.n(i, bxbVar);
        dw6 dw6Var = bxbVar.i;
        String str = jhc.a;
        id3 id3Var = this.J;
        id3Var.getClass();
        id3Var.c = jhc.T(dw6Var.a);
        id3Var.f = jhc.T(dw6Var.b);
        id3Var.g = jhc.T(dw6Var.c);
        float f = dw6Var.d;
        if (f == -3.4028235E38f) {
            f = 0.97f;
        }
        id3Var.j = f;
        float f2 = dw6Var.e;
        if (f2 == -3.4028235E38f) {
            f2 = 1.03f;
        }
        id3Var.i = f2;
        if (f == 1.0f && f2 == 1.0f) {
            id3Var.c = -9223372036854775807L;
        }
        id3Var.a();
        if (j != -9223372036854775807L) {
            id3Var.d = k(cxbVar, obj, j);
            id3Var.a();
            return;
        }
        if (!Objects.equals(!cxbVar2.p() ? cxbVar2.m(cxbVar2.g(z27Var2.a, zwbVar).c, bxbVar, 0L).a : null, bxbVar.a) || z) {
            id3Var.d = -9223372036854775807L;
            id3Var.a();
        }
    }

    public final void D() {
        fx6 fx6Var = this.H;
        fx6Var.p();
        dx6 dx6Var = fx6Var.m;
        if (dx6Var != null) {
            po6 po6Var = dx6Var.a;
            if ((!dx6Var.d || dx6Var.e) && !po6Var.f()) {
                cxb cxbVar = this.Y.a;
                if (dx6Var.e) {
                    po6Var.s();
                }
                Iterator it = this.f.o.values().iterator();
                while (it.hasNext()) {
                    if (((jd3) it.next()).b) {
                        return;
                    }
                }
                if (!dx6Var.d) {
                    long j = dx6Var.g.b;
                    dx6Var.d = true;
                    po6Var.o(this, j);
                    return;
                }
                ce6 ce6Var = new ce6();
                ce6Var.a = this.n0 - dx6Var.p;
                float f = this.y.i().a;
                x1f.f(f > 0.0f || f == -3.4028235E38f);
                ce6Var.b = f;
                long j2 = this.e0;
                x1f.f(j2 >= 0 || j2 == -9223372036854775807L);
                ce6Var.c = j2;
                de6 de6Var = new de6(ce6Var);
                x1f.p(dx6Var.m == null);
                po6Var.r(de6Var);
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
        g84 g84Var = this.Z;
        bk8 bk8Var = this.Y;
        boolean z = g84Var.a | (g84Var.b != bk8Var);
        g84Var.a = z;
        g84Var.b = bk8Var;
        if (z) {
            if (!bk8Var.a.p()) {
                bk8 bk8Var2 = this.Y;
                boolean z2 = bk8Var2.a.b(bk8Var2.b.a) != -1;
                Locale locale = Locale.US;
                bk8 bk8Var3 = this.Y;
                x1f.o(String.format(locale, "periodUid %s not found in timeline %s with size %d triggered by msg %d", bk8Var3.b.a, bk8Var3.a.getClass().getName(), Integer.valueOf(this.Y.a.o()), Integer.valueOf(i)), z2);
            }
            g84 g84Var2 = this.Z;
            z74 z74Var = this.G.b;
            z74Var.j.e(new i14(z74Var, g84Var2, (byte) 8));
            this.Z = new g84(this.Y);
        }
    }

    public final void F(int i) {
        kf9 kf9Var = this.a[i];
        try {
            dx6 dx6Var = this.H.i;
            dx6Var.getClass();
            fh0 d = kf9Var.d(dx6Var);
            d.getClass();
            tx9 tx9Var = d.r;
            tx9Var.getClass();
            tx9Var.g();
        } catch (IOException | RuntimeException e) {
            byte b = kf9Var.a.b;
            if (b != 3 && b != 5) {
                throw e;
            }
            g7c g7cVar = this.H.i.o;
            ald.d("ExoPlayerImplInternal", "Disabling track due to error: ".concat(kq4.c(((l84[]) g7cVar.d)[i].n())), e);
            g7c g7cVar2 = new g7c((jf9[]) ((jf9[]) g7cVar.c).clone(), (l84[]) ((l84[]) g7cVar.d).clone(), (i7c) g7cVar.e, (pw4) g7cVar.f);
            ((jf9[]) g7cVar2.c)[i] = null;
            ((l84[]) g7cVar2.d)[i] = null;
            g(i);
            dx6 dx6Var2 = this.H.i;
            dx6Var2.a(g7cVar2, this.Y.s, false, new boolean[dx6Var2.j.length]);
        }
    }

    public final void G(int i, boolean z) {
        boolean[] zArr = this.c;
        if (zArr[i] != z) {
            zArr[i] = z;
            this.O.e(new a84((Object) this, i, z, (byte) 0));
        }
    }

    public final void H() {
        t(this.I.b(), true);
    }

    public final void I(f84 f84Var) {
        cxb b;
        this.Z.a(1);
        int i = f84Var.a;
        int i2 = f84Var.b;
        int i3 = f84Var.c;
        ppa ppaVar = f84Var.d;
        m37 m37Var = this.I;
        ArrayList arrayList = m37Var.c;
        x1f.f(i >= 0 && i <= i2 && i2 <= arrayList.size() && i3 >= 0);
        m37Var.k = ppaVar;
        if (i == i2 || i == i3) {
            b = m37Var.b();
        } else {
            int min = Math.min(i, i3);
            int max = Math.max(((i2 - i) + i3) - 1, i2 - 1);
            int i4 = ((l37) arrayList.get(min)).d;
            jhc.S(i, i2, i3, arrayList);
            while (min <= max) {
                l37 l37Var = (l37) arrayList.get(min);
                l37Var.d = i4;
                i4 += l37Var.a.o.e.o();
                min++;
            }
            b = m37Var.b();
        }
        t(b, false);
    }

    public final void J() {
        this.Z.a(1);
        O(false, false, false, true);
        kd3 kd3Var = this.f;
        ConcurrentHashMap concurrentHashMap = kd3Var.o;
        long id = Thread.currentThread().getId();
        long j = kd3Var.p;
        x1f.o("Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper).", j == -1 || j == id);
        kd3Var.p = id;
        wk8 wk8Var = this.L;
        jd3 jd3Var = (jd3) concurrentHashMap.get(wk8Var);
        if (jd3Var == null) {
            jd3 jd3Var2 = new jd3();
            jd3Var2.a = 1;
            concurrentHashMap.put(wk8Var, jd3Var2);
        } else {
            jd3Var.a++;
        }
        jd3 jd3Var3 = (jd3) concurrentHashMap.get(wk8Var);
        jd3Var3.getClass();
        Integer num = (Integer) kd3Var.n.get(wk8Var.a);
        int intValue = (num == null || num.intValue() == -1) ? -1 : num.intValue();
        if (intValue == -1) {
            intValue = 13107200;
        }
        jd3Var3.c = intValue;
        jd3Var3.b = false;
        o0(this.Y.a.p() ? 4 : 2);
        bk8 bk8Var = this.Y;
        boolean z = bk8Var.l;
        A0(this.Q.c(bk8Var.e, z), bk8Var.n, bk8Var.m, z);
        m37 m37Var = this.I;
        ArrayList arrayList = m37Var.c;
        x1f.p(!m37Var.l);
        for (int i = 0; i < arrayList.size(); i++) {
            l37 l37Var = (l37) arrayList.get(i);
            m37Var.e(l37Var);
            m37Var.h.add(l37Var);
        }
        m37Var.l = true;
        this.h.h(2);
    }

    public final void K(rs2 rs2Var) {
        lta ltaVar;
        try {
            O(true, false, true, false);
            L();
            kd3 kd3Var = this.f;
            wk8 wk8Var = this.L;
            ConcurrentHashMap concurrentHashMap = kd3Var.o;
            jd3 jd3Var = (jd3) concurrentHashMap.get(wk8Var);
            if (jd3Var != null) {
                int i = jd3Var.a - 1;
                jd3Var.a = i;
                if (i == 0) {
                    concurrentHashMap.remove(wk8Var);
                    kd3Var.d();
                }
            }
            if (kd3Var.o.isEmpty()) {
                kd3Var.p = -1L;
            }
            n00 n00Var = this.Q;
            n00Var.c = null;
            n00Var.a();
            n00Var.b(0);
            se3 se3Var = this.d;
            if (se3Var.h != null) {
                x1f.o("DefaultTrackSelector is accessed on the wrong thread.", Thread.currentThread().equals(se3Var.h));
            }
            if (Build.VERSION.SDK_INT >= 32 && (ltaVar = se3Var.i) != null) {
                ltaVar.e();
                se3Var.i = null;
            }
            se3Var.a = null;
            se3Var.b = null;
            o0(1);
        } finally {
            this.h.f();
            this.n.r();
            rs2Var.e();
        }
    }

    public final void L() {
        for (int i = 0; i < this.a.length; i++) {
            fh0 fh0Var = this.b[i];
            synchronized (fh0Var.a) {
                fh0Var.J = null;
            }
            kf9 kf9Var = this.a[i];
            fh0 fh0Var2 = kf9Var.a;
            x1f.p(fh0Var2.n == 0);
            fh0Var2.t();
            kf9Var.e = false;
            fh0 fh0Var3 = kf9Var.c;
            if (fh0Var3 != null) {
                x1f.p(fh0Var3.n == 0);
                fh0Var3.t();
                kf9Var.f = false;
            }
        }
    }

    public final void M(int i, int i2, ppa ppaVar) {
        this.Z.a(1);
        m37 m37Var = this.I;
        m37Var.getClass();
        x1f.f(i >= 0 && i <= i2 && i2 <= m37Var.c.size());
        m37Var.k = ppaVar;
        m37Var.f(i, i2);
        t(m37Var.b(), false);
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
        fx6 fx6Var = this.H;
        dx6 dx6Var = fx6Var.i;
        dx6 f2 = fx6Var.f();
        g7c g7cVar = null;
        dx6 dx6Var2 = dx6Var;
        boolean z2 = true;
        while (dx6Var2 != null && dx6Var2.e) {
            bk8 bk8Var = this.Y;
            g7c j = dx6Var2.j(f, bk8Var.a, bk8Var.l);
            g7c g7cVar2 = dx6Var2 == this.H.i ? j : g7cVar;
            g7c g7cVar3 = dx6Var2.o;
            l84[] l84VarArr = (l84[]) j.d;
            boolean z3 = false;
            if (((l84[]) g7cVar3.d).length == l84VarArr.length) {
                int i3 = 0;
                while (i3 < l84VarArr.length) {
                    if (j.p(g7cVar3, i3)) {
                        i3++;
                        g7cVar2 = g7cVar2;
                        j = j;
                    }
                }
                g7c g7cVar4 = g7cVar2;
                if (dx6Var2 == f2) {
                    z2 = false;
                }
                dx6Var2 = dx6Var2.m;
                g7cVar = g7cVar4;
            }
            fx6 fx6Var2 = this.H;
            if (z2) {
                dx6 dx6Var3 = fx6Var2.i;
                boolean z4 = (fx6Var2.s(dx6Var3) & 1) != 0;
                boolean[] zArr = new boolean[this.a.length];
                g7cVar2.getClass();
                long a = dx6Var3.a(g7cVar2, this.Y.s, z4, zArr);
                bk8 bk8Var2 = this.Y;
                if (bk8Var2.e == 4 || a == bk8Var2.s) {
                    z = false;
                } else {
                    z = false;
                    z3 = true;
                }
                bk8 bk8Var3 = this.Y;
                boolean z5 = z;
                i = 4;
                this.Y = w(bk8Var3.b, a, bk8Var3.c, bk8Var3.d, z3, 5);
                if (z3) {
                    Q(a, true);
                }
                f();
                boolean[] zArr2 = new boolean[this.a.length];
                int i4 = z5;
                while (true) {
                    kf9[] kf9VarArr = this.a;
                    if (i4 >= kf9VarArr.length) {
                        break;
                    }
                    int c = kf9VarArr[i4].c();
                    zArr2[i4] = this.a[i4].j();
                    kf9 kf9Var = this.a[i4];
                    tx9 tx9Var = dx6Var3.c[i4];
                    ld3 ld3Var = this.y;
                    long j2 = this.n0;
                    boolean z6 = zArr[i4];
                    fh0 fh0Var = kf9Var.a;
                    if (kf9.k(fh0Var)) {
                        if (tx9Var != fh0Var.r) {
                            kf9Var.a(fh0Var, ld3Var);
                        } else if (z6) {
                            fh0Var.D(j2, z5, true);
                        }
                    }
                    fh0 fh0Var2 = kf9Var.c;
                    if (fh0Var2 != null && kf9.k(fh0Var2)) {
                        if (tx9Var != fh0Var2.r) {
                            kf9Var.a(fh0Var2, ld3Var);
                        } else if (z6) {
                            fh0Var2.D(j2, z5, true);
                        }
                    }
                    if (c - this.a[i4].c() > 0) {
                        G(i4, z5);
                    }
                    this.l0 -= c - this.a[i4].c();
                    i4++;
                }
                j(this.n0, zArr2);
                a0(dx6Var3);
            } else {
                i = 4;
                fx6Var2.s(dx6Var2);
                if (dx6Var2.e) {
                    long max = Math.max(dx6Var2.g.b, this.n0 - dx6Var2.p);
                    if (this.P) {
                        int i5 = 0;
                        while (true) {
                            kf9[] kf9VarArr2 = this.a;
                            if (i5 < kf9VarArr2.length) {
                                if (this.H.k[i5] == dx6Var2 && kf9VarArr2[i5].h(dx6Var2)) {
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
                    dx6Var2.a(j, max, false, new boolean[dx6Var2.j.length]);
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
        cxb cxbVar;
        cxb cxbVar2;
        z27 z27Var;
        x6c x6cVar;
        g7c g7cVar;
        List list;
        this.h.g(2);
        this.V = false;
        if (this.W != null) {
            this.Z.a(1);
            this.W = null;
        }
        this.r0 = null;
        D0(false, true);
        ld3 ld3Var = this.y;
        ld3Var.b = false;
        cg2 cg2Var = (cg2) ld3Var.c;
        if (cg2Var.c) {
            cg2Var.a(cg2Var.j());
            cg2Var.c = false;
        }
        this.n0 = 1000000000000L;
        for (int i = 0; i < this.a.length; i++) {
            try {
                g(i);
            } catch (RuntimeException | l74 e) {
                ald.d("ExoPlayerImplInternal", "Disable failed.", e);
            }
        }
        this.u0 = -9223372036854775807L;
        if (z) {
            for (kf9 kf9Var : this.a) {
                try {
                    kf9Var.n();
                } catch (RuntimeException e2) {
                    ald.d("ExoPlayerImplInternal", "Reset failed.", e2);
                }
            }
        }
        this.l0 = 0;
        bk8 bk8Var = this.Y;
        z27 z27Var2 = bk8Var.b;
        long j4 = bk8Var.s;
        if (!this.Y.b.c()) {
            bk8 bk8Var2 = this.Y;
            zwb zwbVar = this.w;
            z27 z27Var3 = bk8Var2.b;
            cxb cxbVar3 = bk8Var2.a;
            if (!cxbVar3.p() && !cxbVar3.g(z27Var3.a, zwbVar).f) {
                j = this.Y.s;
                if (z2) {
                    j2 = j4;
                    j3 = j;
                    z5 = false;
                } else {
                    this.m0 = null;
                    Pair l = l(this.Y.a);
                    z27Var2 = (z27) l.first;
                    long longValue = ((Long) l.second).longValue();
                    z5 = z27Var2.equals(this.Y.b) ? false : true;
                    j2 = longValue;
                    j3 = -9223372036854775807L;
                }
                this.H.b();
                this.f0 = false;
                cxbVar = this.Y.a;
                if (z3 || !(cxbVar instanceof gl8)) {
                    cxbVar2 = cxbVar;
                } else {
                    gl8 gl8Var = (gl8) cxbVar;
                    ppa ppaVar = this.I.k;
                    cxb[] cxbVarArr = gl8Var.k;
                    cxb[] cxbVarArr2 = new cxb[cxbVarArr.length];
                    for (int i2 = 0; i2 < cxbVarArr.length; i2++) {
                        cxbVarArr2[i2] = new fl8(cxbVarArr[i2]);
                    }
                    cxbVar2 = new gl8(cxbVarArr2, gl8Var.l, ppaVar);
                    if (z27Var2.b != -1) {
                        cxbVar2.g(z27Var2.a, this.w);
                        int i3 = this.w.c;
                        bxb bxbVar = this.s;
                        cxbVar2.m(i3, bxbVar, 0L);
                        if (bxbVar.a()) {
                            z27Var = new z27(z27Var2.d, z27Var2.a);
                            bk8 bk8Var3 = this.Y;
                            int i4 = bk8Var3.e;
                            l74 l74Var = z4 ? null : bk8Var3.f;
                            if (z5) {
                                x6cVar = x6c.d;
                                g7cVar = this.e;
                                nr5 nr5Var = pr5.b;
                                list = ce9.e;
                            } else {
                                x6cVar = bk8Var3.h;
                                g7cVar = bk8Var3.i;
                                list = bk8Var3.j;
                            }
                            this.Y = new bk8(cxbVar2, z27Var, j3, j2, i4, l74Var, false, x6cVar, g7cVar, list, z27Var, bk8Var3.l, bk8Var3.m, bk8Var3.n, bk8Var3.o, j2, 0L, j2, 0L, false);
                            if (z3) {
                                fx6 fx6Var = this.H;
                                if (!fx6Var.q.isEmpty()) {
                                    ArrayList arrayList = new ArrayList();
                                    for (int i5 = 0; i5 < fx6Var.q.size(); i5++) {
                                        ((dx6) fx6Var.q.get(i5)).i();
                                    }
                                    fx6Var.q = arrayList;
                                    fx6Var.m = null;
                                    fx6Var.p();
                                }
                                m37 m37Var = this.I;
                                HashMap hashMap = m37Var.g;
                                for (k37 k37Var : hashMap.values()) {
                                    try {
                                        k37Var.a.p(k37Var.b);
                                    } catch (RuntimeException e3) {
                                        ald.d("MediaSourceList", "Failed to release child source.", e3);
                                    }
                                    ch0 ch0Var = k37Var.a;
                                    j37 j37Var = k37Var.c;
                                    ch0Var.s(j37Var);
                                    k37Var.a.r(j37Var);
                                }
                                hashMap.clear();
                                m37Var.h.clear();
                                m37Var.l = false;
                                return;
                            }
                            return;
                        }
                    }
                }
                z27Var = z27Var2;
                bk8 bk8Var32 = this.Y;
                int i42 = bk8Var32.e;
                if (z4) {
                }
                if (z5) {
                }
                this.Y = new bk8(cxbVar2, z27Var, j3, j2, i42, l74Var, false, x6cVar, g7cVar, list, z27Var, bk8Var32.l, bk8Var32.m, bk8Var32.n, bk8Var32.o, j2, 0L, j2, 0L, false);
                if (z3) {
                }
            }
        }
        j = this.Y.c;
        if (z2) {
        }
        this.H.b();
        this.f0 = false;
        cxbVar = this.Y.a;
        if (z3) {
        }
        cxbVar2 = cxbVar;
        z27Var = z27Var2;
        bk8 bk8Var322 = this.Y;
        int i422 = bk8Var322.e;
        if (z4) {
        }
        if (z5) {
        }
        this.Y = new bk8(cxbVar2, z27Var, j3, j2, i422, l74Var, false, x6cVar, g7cVar, list, z27Var, bk8Var322.l, bk8Var322.m, bk8Var322.n, bk8Var322.o, j2, 0L, j2, 0L, false);
        if (z3) {
        }
    }

    public final void P() {
        dx6 dx6Var = this.H.i;
        this.c0 = dx6Var != null && dx6Var.g.h && this.b0;
    }

    public final void Q(long j, boolean z) {
        dx6 dx6Var = this.H.i;
        long j2 = j + (dx6Var == null ? 1000000000000L : dx6Var.p);
        this.n0 = j2;
        ((cg2) this.y.c).a(j2);
        for (kf9 kf9Var : this.a) {
            long j3 = this.n0;
            fh0 d = kf9Var.d(dx6Var);
            if (d != null) {
                d.D(j3, false, z);
            }
        }
        for (dx6 dx6Var2 = r0.i; dx6Var2 != null; dx6Var2 = dx6Var2.m) {
            for (l84 l84Var : (l84[]) dx6Var2.o.d) {
                if (l84Var != null) {
                    l84Var.s();
                }
            }
        }
    }

    public final void R(cxb cxbVar, cxb cxbVar2) {
        if (cxbVar.p() && cxbVar2.p()) {
            return;
        }
        ArrayList arrayList = this.E;
        int size = arrayList.size() - 1;
        if (size < 0) {
            Collections.sort(arrayList);
        } else {
            et2.t(arrayList.get(size));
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
        for (kf9 kf9Var : this.a) {
            long j3 = this.n0;
            long j4 = this.o0;
            fh0 fh0Var = kf9Var.c;
            fh0 fh0Var2 = kf9Var.a;
            long g = kf9.k(fh0Var2) ? fh0Var2.g(j3, j4) : Long.MAX_VALUE;
            if (fh0Var != null && fh0Var.n != 0) {
                g = Math.min(g, fh0Var.g(j3, j4));
            }
            r2 = Math.min(r2, jhc.i0(g));
        }
        if (this.Y.m()) {
            dx6 dx6Var = this.H.i;
            if ((dx6Var != null ? dx6Var.m : null) != null) {
                if ((jhc.T(r2) * this.Y.o.a) + this.n0 >= r1.e()) {
                    r2 = Math.min(r2, j2);
                }
            }
        }
        this.h.a.sendEmptyMessageAtTime(2, j + r2);
    }

    public final void V(boolean z) {
        z27 z27Var = this.H.i.g.a;
        long X = X(z27Var, this.Y.s, true, false);
        if (X != this.Y.s) {
            bk8 bk8Var = this.Y;
            this.Y = w(z27Var, X, bk8Var.c, bk8Var.d, z, 5);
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
    public final void W(i84 i84Var) {
        z27 u;
        boolean z;
        long j;
        long j2;
        boolean z2;
        z27 z27Var;
        long j3;
        long j4;
        long j5;
        long j6;
        bk8 bk8Var;
        int i;
        long j7;
        int i2;
        long j8;
        z27 z27Var2;
        long j9;
        long X;
        bk8 bk8Var2;
        z27 z27Var3;
        cxb cxbVar;
        long j10;
        j84 j84Var = this;
        if (j84Var.V) {
            if (j84Var.W != null) {
                j84Var.X++;
                j84Var.Z.a(1);
            }
            j84Var.W = i84Var;
            return;
        }
        j84Var.Z.a(1);
        Pair S = S(j84Var.Y.a, i84Var, true, j84Var.g0, j84Var.h0, j84Var.s, j84Var.w);
        if (S == null) {
            Pair l = j84Var.l(j84Var.Y.a);
            u = (z27) l.first;
            j2 = ((Long) l.second).longValue();
            z = !j84Var.Y.a.p();
            j = -9223372036854775807L;
        } else {
            Object obj = S.first;
            long longValue = ((Long) S.second).longValue();
            long j11 = i84Var.c == -9223372036854775807L ? -9223372036854775807L : longValue;
            fx6 fx6Var = j84Var.H;
            bk8 bk8Var3 = j84Var.Y;
            u = fx6Var.u(bk8Var3, bk8Var3.a, obj, longValue, true, false);
            if (u.c()) {
                j84Var.Y.a.g(u.a, j84Var.w);
                if (j84Var.w.e(u.b) == u.c) {
                    j84Var.w.getClass();
                    da daVar = da.c;
                }
                j84Var.w.getClass();
                da.c.a(u.b).getClass();
                z = true;
                j = Math.max(j11, 0L);
                j2 = 0;
            } else {
                z = i84Var.c == -9223372036854775807L;
                j = j11;
                j2 = longValue;
            }
        }
        try {
            try {
                if (j84Var.Y.a.p()) {
                    j84Var.m0 = i84Var;
                } else {
                    bk8 bk8Var4 = j84Var.Y;
                    if (S == null) {
                        if (bk8Var4.e != 1) {
                            j84Var.o0(4);
                        }
                        j84Var.O(false, true, false, true);
                    } else {
                        try {
                            if (u.equals(bk8Var4.b)) {
                                try {
                                    dx6 dx6Var = j84Var.H.i;
                                    if (dx6Var == null || !dx6Var.e || j2 == 0) {
                                        j6 = j2;
                                    } else {
                                        po6 po6Var = dx6Var.a;
                                        long j12 = j84Var.s.l;
                                        if (j84Var.U && j12 != -9223372036854775807L) {
                                            j84Var.T.getClass();
                                        }
                                        j6 = po6Var.h(j2, j84Var.S);
                                    }
                                    if (jhc.i0(j6) == jhc.i0(j84Var.Y.s) && ((i = (bk8Var = j84Var.Y).e) == 2 || i == 3)) {
                                        j7 = bk8Var.s;
                                        i2 = 2;
                                        j8 = j7;
                                        z2 = z;
                                        z27Var2 = u;
                                        j9 = j;
                                        j84Var.Y = j84Var.w(z27Var2, j7, j9, j8, z2, i2);
                                    }
                                    z2 = z;
                                    z27Var = u;
                                    j5 = j;
                                } catch (Throwable th) {
                                    th = th;
                                    z2 = z;
                                    z27Var = u;
                                    j5 = j;
                                    j3 = j5;
                                    j4 = j2;
                                    j84Var.Y = j84Var.w(z27Var, j4, j3, j4, z2, 2);
                                    throw th;
                                }
                            } else {
                                z2 = z;
                                z27Var = u;
                                j5 = j;
                                j6 = j2;
                            }
                            j84Var.C0(cxbVar, z27Var3, cxbVar, bk8Var2.b, j10, true);
                            z27Var2 = z27Var3;
                            j9 = j10;
                            j7 = X;
                            i2 = 2;
                            j8 = j7;
                            j84Var = this;
                            j84Var.Y = j84Var.w(z27Var2, j7, j9, j8, z2, i2);
                        } catch (Throwable th2) {
                            th = th2;
                            z27Var = z27Var3;
                            j3 = j10;
                            j4 = X;
                            j84Var.Y = j84Var.w(z27Var, j4, j3, j4, z2, 2);
                            throw th;
                        }
                        X = j84Var.X(z27Var, j6, j84Var.y(), j84Var.Y.e == 4);
                        z2 |= j2 != X;
                        bk8Var2 = j84Var.Y;
                        z27Var3 = z27Var;
                        cxbVar = bk8Var2.a;
                        j10 = j5;
                    }
                }
                z2 = z;
                z27Var2 = u;
                j7 = j2;
                j9 = j;
                i2 = 2;
                j8 = j7;
                j84Var = this;
                j84Var.Y = j84Var.w(z27Var2, j7, j9, j8, z2, i2);
            } catch (Throwable th3) {
                th = th3;
                z2 = z;
                z27Var = u;
                j4 = j2;
                j3 = j;
            }
        } catch (Throwable th4) {
            th = th4;
            z2 = z;
            z27Var = u;
            j3 = j;
        }
    }

    public final long X(z27 z27Var, long j, boolean z, boolean z2) {
        fx6 fx6Var;
        byte b;
        w0();
        boolean z3 = true;
        D0(false, true);
        if (z2 || this.Y.e == 3) {
            o0(2);
        }
        dx6 dx6Var = this.H.i;
        dx6 dx6Var2 = dx6Var;
        while (dx6Var2 != null && !z27Var.equals(dx6Var2.g.a)) {
            dx6Var2 = dx6Var2.m;
        }
        if (z || dx6Var != dx6Var2 || (dx6Var2 != null && dx6Var2.p + j < 0)) {
            for (int i = 0; i < this.a.length; i++) {
                g(i);
            }
            this.u0 = -9223372036854775807L;
            if (dx6Var2 != null) {
                while (true) {
                    fx6Var = this.H;
                    if (fx6Var.i == dx6Var2) {
                        break;
                    }
                    fx6Var.a();
                }
                fx6Var.s(dx6Var2);
                dx6Var2.p = 1000000000000L;
                x1f.p(!y());
                j(this.H.d().e(), new boolean[this.a.length]);
                a0(dx6Var2);
            }
        }
        f();
        if (this.U) {
            for (kf9 kf9Var : this.a) {
                if (kf9Var.j() && ((b = kf9Var.a.b) == 2 || b == 4)) {
                    this.V = true;
                    break;
                }
            }
        }
        fx6 fx6Var2 = this.H;
        if (dx6Var2 != null) {
            fx6Var2.s(dx6Var2);
            if (!dx6Var2.e) {
                dx6Var2.g = dx6Var2.g.b(j, -9223372036854775807L);
            } else if (dx6Var2.f) {
                if (this.U) {
                    this.T.getClass();
                    if (!this.Y.a.p() && dx6Var2.g.a.equals(this.Y.b)) {
                        long j2 = dx6Var2.p + j;
                        boolean z4 = true;
                        for (kf9 kf9Var2 : this.a) {
                            if (kf9Var2.j()) {
                                fh0 d = kf9Var2.d(dx6Var2);
                                z4 &= d != null && d.I(j2);
                            }
                        }
                        if (z4) {
                            po6 po6Var = dx6Var2.a;
                            long j3 = this.Y.s;
                            u3a u3aVar = u3a.e;
                            if (po6Var.h(j3, u3aVar) == dx6Var2.a.h(j, u3aVar)) {
                                z3 = false;
                            }
                        }
                    }
                }
                j = dx6Var2.a.k(j);
                dx6Var2.a.l(j - this.x);
            }
            Q(j, z3);
            C();
        } else {
            fx6Var2.b();
            Q(j, true);
        }
        s(false);
        this.h.h(2);
        return j;
    }

    public final void Y(al8 al8Var) {
        al8Var.getClass();
        zlb zlbVar = this.h;
        if (al8Var.e != this.r) {
            zlbVar.c(15, al8Var).b();
            return;
        }
        synchronized (al8Var) {
        }
        try {
            al8Var.a.d(al8Var.c, al8Var.d);
            al8Var.a(true);
            int i = this.Y.e;
            if (i == 3 || i == 2) {
                zlbVar.h(2);
            }
        } catch (Throwable th) {
            al8Var.a(true);
            throw th;
        }
    }

    public final void Z(al8 al8Var) {
        Looper looper = al8Var.e;
        if (looper.getThread().isAlive()) {
            this.F.a(looper, null).e(new px3(this, al8Var));
        } else {
            ald.f("TAG", "Trying to send message on a dead thread.");
            al8Var.a(false);
        }
    }

    @Override // bx6
    public final void a(cx6 cx6Var) {
        this.h.c(8, cx6Var).b();
    }

    public final void a0(dx6 dx6Var) {
        for (int i = 0; i < this.a.length; i++) {
            dx6Var.h[i] = true;
        }
    }

    @Override // wjc
    public final void b(long j, long j2, kq4 kq4Var, MediaFormat mediaFormat) {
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
    public final void b0(a00 a00Var, boolean z) {
        byte b;
        lta ltaVar;
        j84 j84Var;
        se3 se3Var = this.d;
        if (!se3Var.j.equals(a00Var)) {
            se3Var.j = a00Var;
            if (se3Var.g.A0 && Build.VERSION.SDK_INT >= 32 && (ltaVar = se3Var.i) != null && ltaVar.b && (j84Var = se3Var.a) != null) {
                j84Var.h.c(10, null).b();
            }
        }
        if (!z) {
            a00Var = null;
        }
        n00 n00Var = this.Q;
        if (!Objects.equals(n00Var.d, a00Var)) {
            n00Var.d = a00Var;
            if (a00Var != null) {
                int i = a00Var.c;
                b = 3;
                switch (i) {
                    case 0:
                        ald.f("AudioFocusManager", "Specify a proper usage in the audio attributes for audio focus handling. Using AUDIOFOCUS_GAIN by default.");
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
                        m00.p(i, "Unidentified audio usage: ", "AudioFocusManager");
                        break;
                    case 16:
                        b = 4;
                        break;
                }
                n00Var.f = b;
                x1f.e("Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.", b != 1 || b == 0);
            }
            b = 0;
            n00Var.f = b;
            x1f.e("Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.", b != 1 || b == 0);
        }
        bk8 bk8Var = this.Y;
        boolean z2 = bk8Var.l;
        A0(n00Var.c(bk8Var.e, z2), bk8Var.n, bk8Var.m, z2);
    }

    public final void c(e84 e84Var, int i) {
        this.Z.a(1);
        m37 m37Var = this.I;
        if (i == -1) {
            i = m37Var.c.size();
        }
        t(m37Var.a(i, e84Var.a, e84Var.b), false);
    }

    public final void c0(int i) {
        for (kf9 kf9Var : this.a) {
            fh0 fh0Var = kf9Var.a;
            byte b = fh0Var.b;
            if (b == 1 || b == 2) {
                fh0Var.d(10, Integer.valueOf(i));
                fh0 fh0Var2 = kf9Var.c;
                if (fh0Var2 != null) {
                    fh0Var2.d(10, Integer.valueOf(i));
                }
            }
        }
    }

    public final void d() {
        for (kf9 kf9Var : this.a) {
            yz9 yz9Var = this.U ? this.T : null;
            kf9Var.a.d(18, yz9Var);
            fh0 fh0Var = kf9Var.c;
            if (fh0Var != null) {
                fh0Var.d(18, yz9Var);
            }
        }
    }

    public final void d0(boolean z, rs2 rs2Var) {
        if (this.i0 != z) {
            this.i0 = z;
            if (!z) {
                for (kf9 kf9Var : this.a) {
                    kf9Var.n();
                }
            }
        }
        if (rs2Var != null) {
            rs2Var.e();
        }
    }

    public final boolean e() {
        if (this.P) {
            for (kf9 kf9Var : this.a) {
                if (kf9Var.g()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void e0(c84 c84Var) {
        for (kf9 kf9Var : this.a) {
            fh0 fh0Var = kf9Var.a;
            if (fh0Var.b == 4) {
                fh0Var.d(23, c84Var);
                fh0 fh0Var2 = kf9Var.c;
                if (fh0Var2 != null) {
                    fh0Var2.d(23, c84Var);
                }
            }
        }
    }

    public final void f() {
        fh0 fh0Var;
        if (this.P && e()) {
            for (kf9 kf9Var : this.a) {
                int c = kf9Var.c();
                ld3 ld3Var = this.y;
                if (kf9Var.g()) {
                    byte b = kf9Var.d;
                    byte b2 = 1;
                    boolean z = b == 5 || b == 2;
                    if (b != 5 && b != 3) {
                        b2 = 0;
                    }
                    if (z) {
                        try {
                            fh0Var = kf9Var.a;
                        } catch (RuntimeException e) {
                            ald.d("RendererHolder", "Disable prewarming failed.", e);
                        }
                    } else {
                        fh0Var = kf9Var.c;
                        fh0Var.getClass();
                    }
                    kf9Var.a(fh0Var, ld3Var);
                    try {
                        kf9Var.l(z);
                    } catch (RuntimeException e2) {
                        ald.d("RendererHolder", "Reset prewarming failed.", e2);
                    }
                    kf9Var.d = b2;
                }
                this.l0 -= c - kf9Var.c();
            }
            this.u0 = -9223372036854775807L;
        }
    }

    public final void f0(e84 e84Var) {
        this.Z.a(1);
        int i = e84Var.c;
        ppa ppaVar = e84Var.b;
        ArrayList arrayList = e84Var.a;
        if (i != -1) {
            this.m0 = new i84(new gl8(arrayList, ppaVar), e84Var.c, e84Var.d);
        }
        m37 m37Var = this.I;
        ArrayList arrayList2 = m37Var.c;
        m37Var.f(0, arrayList2.size());
        t(m37Var.a(arrayList2.size(), arrayList, ppaVar), false);
    }

    public final void g(int i) {
        kf9[] kf9VarArr = this.a;
        int c = kf9VarArr[i].c();
        kf9 kf9Var = kf9VarArr[i];
        fh0 fh0Var = kf9Var.a;
        ld3 ld3Var = this.y;
        kf9Var.a(fh0Var, ld3Var);
        fh0 fh0Var2 = kf9Var.c;
        if (fh0Var2 != null) {
            byte b = kf9Var.d;
            boolean z = true;
            if (b != 5 && b != 1 && b != 3) {
                z = false;
            }
            kf9Var.a(fh0Var2, ld3Var);
            kf9Var.l(false);
            if (z) {
                fh0 fh0Var3 = kf9Var.a;
                fh0Var2.getClass();
                fh0Var2.d(17, fh0Var3);
            }
        }
        kf9Var.d = (byte) 0;
        G(i, false);
        this.l0 -= c;
    }

    public final void g0(boolean z) {
        this.b0 = z;
        P();
        if (this.c0 && y()) {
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
        bk8 bk8Var;
        long j3;
        boolean z4;
        boolean z5;
        long j4;
        boolean z6;
        boolean z7;
        bk8 bk8Var2;
        int i2;
        byte b;
        long j5;
        ex6 e;
        dx6 dx6Var;
        long j6;
        int i3;
        dx6 d;
        dx6 d2;
        byte b2;
        kf9[] kf9VarArr;
        fx6 fx6Var;
        boolean z8;
        dx6 dx6Var2;
        dx6 dx6Var3;
        int i4;
        dx6 a;
        boolean z9;
        byte b3;
        int i5;
        int i6;
        int i7;
        boolean z10;
        dx6[] dx6VarArr;
        byte b4;
        dx6 dx6Var4;
        byte b5;
        byte b6;
        dx6 c;
        dx6 dx6Var5;
        boolean z11;
        g7c g7cVar;
        long j7;
        boolean z12;
        this.F.getClass();
        long uptimeMillis = SystemClock.uptimeMillis();
        this.h.g(2);
        bk8 bk8Var3 = this.Y;
        int i8 = bk8Var3.e;
        if (i8 == 1 || i8 == 4) {
            return;
        }
        int i9 = 0;
        if (bk8Var3.a.p() || !this.I.l) {
            j = uptimeMillis;
            i = 5;
        } else {
            this.H.r(this.n0);
            fx6 fx6Var2 = this.H;
            dx6 dx6Var6 = fx6Var2.l;
            if (dx6Var6 == null || (!dx6Var6.g.i && dx6Var6.g() && fx6Var2.l.g.e != -9223372036854775807L && fx6Var2.n < 100)) {
                fx6 fx6Var3 = this.H;
                long j8 = this.n0;
                bk8 bk8Var4 = this.Y;
                j5 = -9223372036854775807L;
                dx6 dx6Var7 = fx6Var3.l;
                if (dx6Var7 == null) {
                    j = uptimeMillis;
                    e = fx6Var3.h(bk8Var4.a, bk8Var4.b, bk8Var4.c, bk8Var4.s, -9223372036854775807L);
                } else {
                    j = uptimeMillis;
                    e = fx6Var3.e(bk8Var4.a, dx6Var7, j8);
                }
                if (e != null) {
                    fx6 fx6Var4 = this.H;
                    dx6 dx6Var8 = fx6Var4.l;
                    long j9 = dx6Var8 == null ? 1000000000000L : (dx6Var8.p + dx6Var8.g.e) - e.b;
                    int i10 = 0;
                    while (true) {
                        if (i10 >= fx6Var4.q.size()) {
                            dx6Var = null;
                            break;
                        }
                        ex6 ex6Var = ((dx6) fx6Var4.q.get(i10)).g;
                        long j10 = ex6Var.e;
                        long j11 = e.e;
                        if ((j10 == -9223372036854775807L || j10 == j11) && ex6Var.b == e.b && ex6Var.a.equals(e.a)) {
                            dx6Var = (dx6) fx6Var4.q.remove(i10);
                            break;
                        }
                        i10++;
                    }
                    if (dx6Var == null) {
                        j84 j84Var = (j84) fx6Var4.e.b;
                        fh0[] fh0VarArr = j84Var.b;
                        se3 se3Var = j84Var.d;
                        kd3 kd3Var = j84Var.f;
                        wk8 wk8Var = j84Var.L;
                        kd3Var.getClass();
                        v07 v07Var = new v07(kd3Var, wk8Var);
                        m37 m37Var = j84Var.I;
                        g7c g7cVar2 = j84Var.e;
                        j84Var.t0.getClass();
                        dx6Var = new dx6(fh0VarArr, j9, se3Var, v07Var, m37Var, e, g7cVar2);
                    } else {
                        dx6Var.g = e;
                        dx6Var.p = j9;
                    }
                    dx6 dx6Var9 = fx6Var4.l;
                    if (dx6Var9 == null) {
                        fx6Var4.i = dx6Var;
                        Arrays.fill(fx6Var4.j, dx6Var);
                        Arrays.fill(fx6Var4.k, dx6Var);
                    } else if (dx6Var != dx6Var9.m) {
                        dx6Var9.b();
                        dx6Var9.m = dx6Var;
                        dx6Var9.c();
                    }
                    fx6Var4.o = null;
                    fx6Var4.l = dx6Var;
                    fx6Var4.n++;
                    fx6Var4.q();
                    if (!dx6Var.d) {
                        long j12 = e.b;
                        dx6Var.d = true;
                        dx6Var.a.o(this, j12);
                    } else if (dx6Var.e) {
                        this.h.c(8, dx6Var.a).b();
                    }
                    if (this.H.i == dx6Var) {
                        Q(e.b, true);
                    }
                    s(false);
                }
            } else {
                j5 = -9223372036854775807L;
                j = uptimeMillis;
            }
            if (this.f0) {
                this.f0 = x(this.H.l);
                x0();
            } else {
                C();
            }
            fx6 fx6Var5 = this.H;
            long j13 = 10000000;
            if (!this.c0 && this.P && !this.v0 && !e() && (c = fx6Var5.c()) != null && c == fx6Var5.d() && (dx6Var5 = c.m) != null && (z11 = dx6Var5.e)) {
                x1f.p(z11);
                if (((long) ((dx6Var5.e() - this.n0) / this.y.i().a)) > 10000000) {
                    j6 = 10000000;
                    i3 = 0;
                } else {
                    int i11 = 0;
                    while (true) {
                        dx6[] dx6VarArr2 = fx6Var5.k;
                        if (i11 >= dx6VarArr2.length) {
                            break;
                        }
                        dx6 dx6Var10 = dx6VarArr2[i11];
                        dx6Var10.getClass();
                        dx6VarArr2[i11] = dx6Var10.m;
                        fx6Var5.q();
                        i11++;
                    }
                    kf9[] kf9VarArr2 = this.a;
                    i9 = 0;
                    dx6 c2 = fx6Var5.c();
                    if (c2 != null) {
                        g7c g7cVar3 = c2.o;
                        boolean z13 = false;
                        while (i9 < kf9VarArr2.length) {
                            if (g7cVar3.q(i9)) {
                                kf9 kf9Var = kf9VarArr2[i9];
                                if (kf9Var.c == null || kf9Var.g()) {
                                    g7cVar = g7cVar3;
                                    j7 = j13;
                                    z12 = false;
                                } else {
                                    kf9 kf9Var2 = kf9VarArr2[i9];
                                    x1f.p(!kf9Var2.g());
                                    if (kf9.k(kf9Var2.a)) {
                                        kf9Var2.d = (byte) 4;
                                    } else {
                                        fh0 fh0Var = kf9Var2.c;
                                        if (fh0Var != null && fh0Var.n != 0) {
                                            kf9Var2.d = (byte) 5;
                                        } else if (kf9Var2.d == 0) {
                                            kf9Var2.d = (byte) 2;
                                        } else {
                                            kf9Var2.d = (byte) 3;
                                        }
                                    }
                                    g7cVar = g7cVar3;
                                    j7 = j13;
                                    z12 = false;
                                    i(c2, i9, false, c2.e());
                                }
                            } else {
                                g7cVar = g7cVar3;
                                j7 = j13;
                                z12 = z13;
                            }
                            i9++;
                            z13 = z12;
                            g7cVar3 = g7cVar;
                            j13 = j7;
                        }
                        j6 = j13;
                        boolean z14 = z13;
                        i3 = z14;
                        if (e()) {
                            this.u0 = c2.a.n();
                            i3 = z14;
                            if (!c2.g()) {
                                fx6Var5.s(c2);
                                s(z14);
                                C();
                                i3 = z14;
                            }
                        }
                    }
                }
                boolean z15 = this.P;
                kf9[] kf9VarArr3 = this.a;
                fx6 fx6Var6 = this.H;
                d = fx6Var6.d();
                if (d != null) {
                    if (d.m != null && !this.c0) {
                        dx6 d3 = fx6Var6.d();
                        if (d3.e) {
                            kf9[] kf9VarArr4 = this.a;
                            int length = kf9VarArr4.length;
                            int i12 = i3;
                            while (true) {
                                if (i12 < length) {
                                    kf9 kf9Var3 = kf9VarArr4[i12];
                                    if (!kf9Var3.e(d3, kf9Var3.a) || !kf9Var3.e(d3, kf9Var3.c)) {
                                        break;
                                    } else {
                                        i12++;
                                    }
                                } else if (!e() || fx6Var6.c() != fx6Var6.d()) {
                                    dx6 dx6Var11 = d.m;
                                    if (dx6Var11.e || this.n0 >= dx6Var11.e()) {
                                        boolean z16 = d.m.e;
                                        if (z16) {
                                            x1f.p(z16);
                                        }
                                        g7c g7cVar4 = d.o;
                                        int i13 = i3;
                                        while (true) {
                                            dx6VarArr = fx6Var6.j;
                                            if (i13 >= dx6VarArr.length) {
                                                break;
                                            }
                                            dx6[] dx6VarArr3 = fx6Var6.k;
                                            dx6 dx6Var12 = dx6VarArr3[i13];
                                            dx6 dx6Var13 = dx6VarArr[i13];
                                            if (dx6Var12 == dx6Var13) {
                                                dx6Var13.getClass();
                                                dx6VarArr3[i13] = dx6Var13.m;
                                            }
                                            dx6 dx6Var14 = dx6VarArr[i13];
                                            dx6Var14.getClass();
                                            dx6VarArr[i13] = dx6Var14.m;
                                            fx6Var6.q();
                                            dx6VarArr[i13].getClass();
                                            i13++;
                                        }
                                        dx6 dx6Var15 = dx6VarArr[i3];
                                        dx6Var15.getClass();
                                        g7c g7cVar5 = dx6Var15.o;
                                        cxb cxbVar = this.Y.a;
                                        long j14 = j5;
                                        C0(cxbVar, dx6Var15.g.a, cxbVar, d.g.a, -9223372036854775807L, false);
                                        if (dx6Var15.e && ((z15 && this.u0 != j14) || dx6Var15.a.n() != j14)) {
                                            this.u0 = j14;
                                            boolean z17 = z15 && !this.v0;
                                            if (z17) {
                                                int i14 = 0;
                                                while (true) {
                                                    if (i14 >= kf9VarArr3.length) {
                                                        break;
                                                    }
                                                    boolean q = g7cVar5.q(i14);
                                                    l84[] l84VarArr = (l84[]) g7cVar5.d;
                                                    if (q && kf9VarArr3[i14].a.b != -2 && !pj7.a(l84VarArr[i14].n().t, l84VarArr[i14].n().l) && !kf9VarArr3[i14].g()) {
                                                        z17 = false;
                                                        break;
                                                    }
                                                    i14++;
                                                }
                                            }
                                            if (!z17) {
                                                long e2 = dx6Var15.e();
                                                int length2 = kf9VarArr3.length;
                                                int i15 = 0;
                                                while (i15 < length2) {
                                                    kf9 kf9Var4 = kf9VarArr3[i15];
                                                    fh0 fh0Var2 = kf9Var4.c;
                                                    fh0 fh0Var3 = kf9Var4.a;
                                                    if (kf9.k(fh0Var3) && (b6 = kf9Var4.d) != 5 && b6 != 2) {
                                                        kf9.o(fh0Var3, e2);
                                                    }
                                                    if (fh0Var2 == null || fh0Var2.n == 0 || (b5 = kf9Var4.d) == 4 || b5 == 3) {
                                                        dx6Var4 = dx6Var15;
                                                    } else {
                                                        dx6Var4 = dx6Var15;
                                                        kf9.o(fh0Var2, e2);
                                                    }
                                                    i15++;
                                                    dx6Var15 = dx6Var4;
                                                }
                                                dx6 dx6Var16 = dx6Var15;
                                                if (!dx6Var16.g()) {
                                                    fx6Var6.s(dx6Var16);
                                                    s(false);
                                                    C();
                                                }
                                            }
                                        }
                                        for (kf9 kf9Var5 : kf9VarArr3) {
                                            long e3 = dx6Var15.e();
                                            fh0 fh0Var4 = kf9Var5.a;
                                            int i16 = kf9Var5.b;
                                            boolean q2 = g7cVar4.q(i16);
                                            boolean q3 = g7cVar5.q(i16);
                                            fh0 fh0Var5 = kf9Var5.c;
                                            if (fh0Var5 == null || (b4 = kf9Var5.d) == 4 || b4 == 3 || (b4 == 0 && kf9.k(fh0Var4))) {
                                                fh0Var5 = fh0Var4;
                                            }
                                            if (q2 && !fh0Var5.E) {
                                                boolean z18 = fh0Var4.b == -2;
                                                jf9 jf9Var = ((jf9[]) g7cVar4.c)[i16];
                                                jf9 jf9Var2 = ((jf9[]) g7cVar5.c)[i16];
                                                if (!q3 || !Objects.equals(jf9Var2, jf9Var) || z18 || kf9Var5.g()) {
                                                    kf9.o(fh0Var5, e3);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else if (d.g.i || this.c0) {
                        for (kf9 kf9Var6 : kf9VarArr3) {
                            if (kf9Var6.i(d)) {
                                fh0 d4 = kf9Var6.d(d);
                                d4.getClass();
                                if (d4.m()) {
                                    long j15 = d.g.e;
                                    long j16 = (j15 == j5 || j15 == Long.MIN_VALUE) ? j5 : j15 + d.p;
                                    fh0 d5 = kf9Var6.d(d);
                                    d5.getClass();
                                    kf9.o(d5, j16);
                                }
                            }
                        }
                    }
                }
                fx6 fx6Var7 = this.H;
                d2 = fx6Var7.d();
                if (d2 != null && fx6Var7.i != d2) {
                    for (i7 = 0; i7 < this.a.length; i7++) {
                        if (!d2.h[i7]) {
                            dx6 d6 = fx6Var7.d();
                            g7c g7cVar6 = d6.o;
                            kf9[] kf9VarArr5 = this.a;
                            boolean z19 = true;
                            for (kf9 kf9Var7 : kf9VarArr5) {
                                int c3 = kf9Var7.c();
                                ld3 ld3Var = this.y;
                                int m = kf9Var7.m(kf9Var7.a, d6, g7cVar6, ld3Var);
                                int m2 = kf9Var7.m(kf9Var7.c, d6, g7cVar6, ld3Var);
                                if (m == 1) {
                                    m = m2;
                                }
                                if ((m & 2) != 0 && (z10 = this.k0) && z10) {
                                    this.k0 = false;
                                    if (this.Y.p) {
                                        this.h.h(2);
                                    }
                                }
                                this.l0 -= c3 - kf9Var7.c();
                                z19 &= (m & 1) != 0;
                            }
                            if (z19) {
                                for (int i17 = 0; i17 < kf9VarArr5.length; i17++) {
                                    if (g7cVar6.q(i17) && !kf9VarArr5[i17].i(d6)) {
                                        i(d6, i17, false, d6.e());
                                    }
                                }
                            }
                            b2 = 3;
                            if (z19) {
                                a0(fx6Var7.d());
                            }
                            kf9VarArr = this.a;
                            fx6Var = this.H;
                            z8 = false;
                            loop9: while (s0() && !this.c0 && (dx6Var2 = fx6Var.i) != null && (dx6Var3 = dx6Var2.m) != null && this.n0 >= dx6Var3.e()) {
                                for (i4 = 0; i4 < this.a.length; i4++) {
                                    if (!dx6Var3.h[i4]) {
                                        break loop9;
                                    }
                                }
                                if (z8) {
                                    E(-1);
                                }
                                this.v0 = false;
                                a = fx6Var.a();
                                a.getClass();
                                if (this.Y.b.a.equals(a.g.a.a)) {
                                    z27 z27Var = this.Y.b;
                                    if (z27Var.b == -1) {
                                        z27 z27Var2 = a.g.a;
                                        if (z27Var2.b == -1 && z27Var.e != z27Var2.e) {
                                            z9 = true;
                                            ex6 ex6Var2 = a.g;
                                            z27 z27Var3 = ex6Var2.a;
                                            boolean z20 = z9;
                                            long j17 = ex6Var2.b;
                                            b3 = b2;
                                            this.Y = w(z27Var3, j17, ex6Var2.d, j17, !z20, 0);
                                            P();
                                            B0();
                                            for (i5 = 0; i5 < kf9VarArr.length; i5++) {
                                                if ((!this.P ? false : this.a[i5].g()) && a == fx6Var.k[i5]) {
                                                    kf9 kf9Var8 = kf9VarArr[i5];
                                                    byte b7 = kf9Var8.d;
                                                    if (b7 == 4 || b7 == 5) {
                                                        boolean z21 = b7 == 5;
                                                        fh0 fh0Var6 = kf9Var8.a;
                                                        fh0 fh0Var7 = kf9Var8.c;
                                                        if (z21) {
                                                            fh0Var7.getClass();
                                                            fh0Var7.d(17, fh0Var6);
                                                        } else {
                                                            fh0Var7.getClass();
                                                            fh0Var6.d(17, fh0Var7);
                                                        }
                                                        kf9Var8.d = kf9Var8.d == 5 ? (byte) 0 : (byte) 1;
                                                    } else if (b7 == 2) {
                                                        kf9Var8.d = (byte) 0;
                                                    } else if (b7 == b3) {
                                                        kf9Var8.d = (byte) 1;
                                                    }
                                                }
                                            }
                                            if (this.Y.e == b3) {
                                                u0();
                                            }
                                            g7c g7cVar7 = fx6Var.i.o;
                                            for (i6 = 0; i6 < kf9VarArr.length; i6++) {
                                                if (g7cVar7.q(i6)) {
                                                    kf9 kf9Var9 = kf9VarArr[i6];
                                                    fh0 fh0Var8 = kf9Var9.c;
                                                    fh0 fh0Var9 = kf9Var9.a;
                                                    if (kf9.k(fh0Var9)) {
                                                        fh0Var9.f();
                                                    } else if (fh0Var8 != null && fh0Var8.n != 0) {
                                                        fh0Var8.f();
                                                    }
                                                }
                                            }
                                            b2 = b3;
                                            z8 = true;
                                        }
                                    }
                                }
                                z9 = false;
                                ex6 ex6Var22 = a.g;
                                z27 z27Var32 = ex6Var22.a;
                                boolean z202 = z9;
                                long j172 = ex6Var22.b;
                                b3 = b2;
                                this.Y = w(z27Var32, j172, ex6Var22.d, j172, !z202, 0);
                                P();
                                B0();
                                while (i5 < kf9VarArr.length) {
                                }
                                if (this.Y.e == b3) {
                                }
                                g7c g7cVar72 = fx6Var.i.o;
                                while (i6 < kf9VarArr.length) {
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
                kf9VarArr = this.a;
                fx6Var = this.H;
                z8 = false;
                loop9: while (s0()) {
                    while (i4 < this.a.length) {
                    }
                    if (z8) {
                    }
                    this.v0 = false;
                    a = fx6Var.a();
                    a.getClass();
                    if (this.Y.b.a.equals(a.g.a.a)) {
                    }
                    z9 = false;
                    ex6 ex6Var222 = a.g;
                    z27 z27Var322 = ex6Var222.a;
                    boolean z2022 = z9;
                    long j1722 = ex6Var222.b;
                    b3 = b2;
                    this.Y = w(z27Var322, j1722, ex6Var222.d, j1722, !z2022, 0);
                    P();
                    B0();
                    while (i5 < kf9VarArr.length) {
                    }
                    if (this.Y.e == b3) {
                    }
                    g7c g7cVar722 = fx6Var.i.o;
                    while (i6 < kf9VarArr.length) {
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
            kf9[] kf9VarArr32 = this.a;
            fx6 fx6Var62 = this.H;
            d = fx6Var62.d();
            if (d != null) {
            }
            fx6 fx6Var72 = this.H;
            d2 = fx6Var72.d();
            if (d2 != null) {
                while (i7 < this.a.length) {
                }
            }
            b2 = 3;
            kf9VarArr = this.a;
            fx6Var = this.H;
            z8 = false;
            loop9: while (s0()) {
            }
            i = 5;
            this.t0.getClass();
        }
        dx6 dx6Var17 = this.H.i;
        long j18 = j;
        if (dx6Var17 == null) {
            U(j18);
            return;
        }
        Trace.beginSection("doSomeWork");
        B0();
        if (dx6Var17.e) {
            this.F.getClass();
            this.o0 = jhc.T(SystemClock.elapsedRealtime());
            dx6Var17.a.l(this.Y.s - this.x);
            int i18 = 0;
            boolean z22 = false;
            z = true;
            z2 = true;
            while (true) {
                kf9[] kf9VarArr6 = this.a;
                if (i18 >= kf9VarArr6.length) {
                    break;
                }
                kf9 kf9Var10 = kf9VarArr6[i18];
                if (kf9Var10.c() == 0) {
                    G(i18, false);
                } else {
                    long j19 = this.n0;
                    long j20 = this.o0;
                    fh0 fh0Var10 = kf9Var10.c;
                    fh0 fh0Var11 = kf9Var10.a;
                    if (kf9.k(fh0Var11)) {
                        fh0Var11.B(j19, j20);
                    }
                    if (fh0Var10 != null && fh0Var10.n != 0) {
                        fh0Var10.B(j19, j20);
                    }
                    boolean z23 = z2 && kf9Var10.f();
                    boolean z24 = (this.V && kf9Var10.j() && ((b = kf9Var10.a.b) == 2 || b == 4) && !kf9Var10.f()) ? true : z22;
                    fh0 d7 = kf9Var10.d(dx6Var17);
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
            dx6Var17.a.j();
            z = true;
            z2 = true;
        }
        long j21 = dx6Var17.g.e;
        if (z2 && dx6Var17.e) {
            j2 = -9223372036854775807L;
            if (j21 == -9223372036854775807L || j21 <= this.Y.s) {
                z3 = true;
                if (z3 && this.c0) {
                    this.c0 = false;
                    int i19 = this.Y.n;
                    this.Z.a(0);
                    A0(this.Q.c(this.Y.e, false), i19, i, false);
                }
                if (z3 || !dx6Var17.g.i) {
                    bk8Var = this.Y;
                    if (bk8Var.e != 2) {
                        fx6 fx6Var8 = this.H;
                        if (this.l0 == 0) {
                            z6 = B();
                            j3 = j2;
                        } else {
                            if (z) {
                                if (bk8Var.g) {
                                    dx6 dx6Var18 = fx6Var8.i;
                                    long j22 = t0(bk8Var.a, dx6Var18.g.a) ? this.J.h : j2;
                                    dx6 dx6Var19 = fx6Var8.l;
                                    boolean z26 = dx6Var19.g() && dx6Var19.g.i;
                                    boolean z27 = dx6Var19.g.a.c() && !dx6Var19.e;
                                    if (!z26 && !z27) {
                                        long n = n(dx6Var19.d());
                                        kd3 kd3Var2 = this.f;
                                        wk8 wk8Var2 = this.L;
                                        cxb cxbVar2 = this.Y.a;
                                        z27 z27Var4 = dx6Var18.g.a;
                                        float f = this.y.i().a;
                                        j3 = j2;
                                        boolean z28 = this.Y.l;
                                        boolean z29 = this.d0;
                                        kd3Var2.getClass();
                                        long j23 = j22;
                                        ew6 ew6Var = cxbVar2.m(cxbVar2.g(z27Var4.a, kd3Var2.b).c, kd3Var2.a, 0L).b.b;
                                        if (ew6Var != null) {
                                            String scheme = ew6Var.a.getScheme();
                                            if (TextUtils.isEmpty(scheme) || kd3.q.contains(scheme)) {
                                                z5 = true;
                                                long H = jhc.H(n, f);
                                                j4 = !z29 ? z5 ? kd3Var2.k : kd3Var2.j : z5 ? kd3Var2.i : kd3Var2.h;
                                                if (j23 != j3) {
                                                    j4 = Math.min(j23 / 2, j4);
                                                }
                                                if (j4 > 0 && H < j4) {
                                                    if (!(!z5 ? kd3Var2.l : false)) {
                                                        int b8 = kd3Var2.b(wk8Var2);
                                                        jd3 jd3Var = (jd3) kd3Var2.o.get(wk8Var2);
                                                        jd3Var.getClass();
                                                    }
                                                }
                                                z6 = true;
                                            }
                                        }
                                        z5 = false;
                                        long H2 = jhc.H(n, f);
                                        if (!z29) {
                                        }
                                        if (j23 != j3) {
                                        }
                                        if (j4 > 0) {
                                            if (!(!z5 ? kd3Var2.l : false)) {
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
                                ld3 ld3Var2 = this.y;
                                z4 = true;
                                ld3Var2.b = true;
                                ((cg2) ld3Var2.c).b();
                                u0();
                                if (this.Y.e == 2) {
                                    int i20 = 0;
                                    while (true) {
                                        kf9[] kf9VarArr7 = this.a;
                                        if (i20 >= kf9VarArr7.length) {
                                            break;
                                        }
                                        if (kf9VarArr7[i20].i(dx6Var17)) {
                                            F(i20);
                                        }
                                        i20++;
                                    }
                                    bk8 bk8Var5 = this.Y;
                                    if (!bk8Var5.g && bk8Var5.r < 500000 && x(this.H.l) && s0()) {
                                        long j24 = this.s0;
                                        xlb xlbVar = this.F;
                                        if (j24 == -9223372036854775807L) {
                                            xlbVar.getClass();
                                            this.s0 = SystemClock.elapsedRealtime();
                                        } else {
                                            xlbVar.getClass();
                                            if (SystemClock.elapsedRealtime() - this.s0 >= 4000) {
                                                throw new bjb(0, 4000);
                                            }
                                        }
                                        boolean z30 = (s0() || this.Y.e != 3) ? false : z4;
                                        z7 = (!this.k0 && this.j0 && z30) ? z4 : false;
                                        bk8Var2 = this.Y;
                                        if (bk8Var2.p != z7) {
                                            bk8Var2 = bk8Var2.i(z7);
                                            this.Y = bk8Var2;
                                        }
                                        this.j0 = false;
                                        if (!z7 && (i2 = bk8Var2.e) != 4 && (z30 || i2 == 2 || (i2 == 3 && this.l0 != 0))) {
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
                                bk8Var2 = this.Y;
                                if (bk8Var2.p != z7) {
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
                            for (dx6 dx6Var20 = this.H.i; dx6Var20 != null; dx6Var20 = dx6Var20.m) {
                                for (l84 l84Var : (l84[]) dx6Var20.o.d) {
                                    if (l84Var != null) {
                                        l84Var.t();
                                    }
                                }
                            }
                            id3 id3Var = this.J;
                            long j25 = id3Var.h;
                            if (j25 != j3) {
                                long j26 = j25 + id3Var.b;
                                id3Var.h = j26;
                                long j27 = id3Var.g;
                                if (j27 != j3 && j26 > j27) {
                                    id3Var.h = j27;
                                }
                                id3Var.l = j3;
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
                    bk8Var2 = this.Y;
                    if (bk8Var2.p != z7) {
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
                bk8Var2 = this.Y;
                if (bk8Var2.p != z7) {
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
        bk8Var = this.Y;
        if (bk8Var.e != 2) {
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
        bk8Var2 = this.Y;
        if (bk8Var2.p != z7) {
        }
        this.j0 = false;
        if (!z7) {
        }
        Trace.endSection();
    }

    public final void h0(ck8 ck8Var) {
        this.h.g(16);
        ld3 ld3Var = this.y;
        ld3Var.c(ck8Var);
        ck8 i = ld3Var.i();
        v(i, i.a, true, true);
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i;
        zlb zlbVar;
        int i2;
        dx6 dx6Var;
        z27 z27Var;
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
                    W((i84) message.obj);
                    break;
                case 4:
                    h0((ck8) message.obj);
                    break;
                case 5:
                    this.S = (u3a) message.obj;
                    break;
                case 6:
                    v0(false, true);
                    break;
                case 7:
                    K((rs2) message.obj);
                    return true;
                case 8:
                    u((cx6) message.obj);
                    break;
                case 9:
                    q((cx6) message.obj);
                    break;
                case 10:
                    this.d.i((f7c) message.obj);
                    N();
                    break;
                case 11:
                    j0(message.arg1);
                    break;
                case 12:
                    m0(message.arg1 != 0);
                    break;
                case 13:
                    d0(message.arg1 != 0, (rs2) message.obj);
                    break;
                case 14:
                    Y((al8) message.obj);
                    break;
                case 15:
                    Z((al8) message.obj);
                    break;
                case 16:
                    ck8 ck8Var = (ck8) message.obj;
                    v(ck8Var, ck8Var.a, true, false);
                    break;
                case 17:
                    f0((e84) message.obj);
                    break;
                case 18:
                    c((e84) message.obj, message.arg1);
                    break;
                case 19:
                    I((f84) message.obj);
                    break;
                case 20:
                    M(message.arg1, message.arg2, (ppa) message.obj);
                    break;
                case 21:
                    n0((ppa) message.obj);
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
                    i0((n74) message.obj);
                    break;
                case 29:
                    J();
                    break;
                case nr7.S /* 30 */:
                    Pair pair = (Pair) message.obj;
                    q0(pair.first, (rs2) pair.second);
                    break;
                case 31:
                    b0((a00) message.obj, message.arg1 != 0);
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
                    p0((wjc) message.obj);
                    break;
                case 36:
                    k0(((Boolean) message.obj).booleanValue());
                    break;
                case 37:
                    this.V = false;
                    i84 i84Var = this.W;
                    if (i84Var != null) {
                        W(i84Var);
                        this.W = null;
                        break;
                    }
                    break;
                case 38:
                    l0((yz9) message.obj);
                    break;
                case 39:
                    e0((c84) message.obj);
                    break;
                case 40:
                    c0(message.arg1);
                    break;
                default:
                    return false;
            }
        } catch (RuntimeException e) {
            l74 l74Var = new l74(2, e, ((e instanceof IllegalStateException) || (e instanceof IllegalArgumentException)) ? 1004 : 1000);
            ald.d("ExoPlayerImplInternal", "Playback error", l74Var);
            v0(true, false);
            this.Y = this.Y.f(l74Var);
        } catch (l74 e2) {
            e = e2;
            byte b = e.d;
            fx6 fx6Var = this.H;
            if (b == 1 && e.r == null) {
                kf9 kf9Var = this.a[e.f];
                dx6 dx6Var2 = fx6Var.i;
                while (true) {
                    if (dx6Var2 == null) {
                        dx6Var2 = fx6Var.d();
                        break;
                    }
                    if (kf9Var.i(dx6Var2)) {
                        break;
                    }
                    dx6Var2 = dx6Var2.m;
                }
                if (dx6Var2 != null) {
                    e = e.a(dx6Var2.g.a);
                }
            }
            int i4 = e.f;
            byte b2 = e.d;
            zlb zlbVar2 = this.h;
            if (b2 == 1 && (z27Var = e.r) != null && A(i4, z27Var)) {
                this.v0 = true;
                f();
                dx6 k = fx6Var.k(i4);
                dx6 dx6Var3 = fx6Var.i;
                if (dx6Var3 != k) {
                    while (dx6Var3 != null) {
                        dx6 dx6Var4 = dx6Var3.m;
                        if (dx6Var4 == k) {
                            break;
                        }
                        dx6Var3 = dx6Var4;
                    }
                }
                fx6Var.s(dx6Var3);
                if (this.Y.e != 4) {
                    C();
                    zlbVar2.h(2);
                }
            } else {
                l74 l74Var2 = this.r0;
                if (l74Var2 != null) {
                    l74Var2.addSuppressed(e);
                    e = this.r0;
                }
                if (e.d != 1 || fx6Var.i == fx6Var.f()) {
                    zlbVar = zlbVar2;
                } else {
                    dx6 dx6Var5 = fx6Var.i;
                    while (true) {
                        if (dx6Var5 == null) {
                            dx6Var5 = fx6Var.d();
                            break;
                        }
                        if (dx6Var5.g.a.equals(e.r)) {
                            break;
                        }
                        dx6Var5 = dx6Var5.m;
                    }
                    while (true) {
                        dx6Var = fx6Var.i;
                        if (dx6Var == dx6Var5) {
                            break;
                        }
                        fx6Var.a();
                    }
                    x1f.k(dx6Var);
                    E(message.what);
                    ex6 ex6Var = dx6Var.g;
                    z27 z27Var2 = ex6Var.a;
                    long j = ex6Var.b;
                    zlbVar = zlbVar2;
                    this.Y = w(z27Var2, j, ex6Var.d, j, true, 0);
                }
                if (e.s && (this.r0 == null || (i2 = e.a) == 5004 || i2 == 5003)) {
                    ald.g("ExoPlayerImplInternal", "Recoverable renderer error", e);
                    if (this.r0 == null) {
                        this.r0 = e;
                    }
                    ylb c = zlbVar.c(25, e);
                    Handler handler = zlbVar.a;
                    Message message2 = c.a;
                    message2.getClass();
                    handler.sendMessageAtFrontOfQueue(message2);
                    c.a();
                } else {
                    ald.d("ExoPlayerImplInternal", "Playback error", e);
                    v0(true, false);
                    this.Y = this.Y.f(e);
                }
            }
        } catch (p28 e3) {
            boolean z2 = e3.a;
            byte b3 = e3.b;
            if (b3 == 1) {
                i = z2 ? 3001 : 3003;
            } else {
                if (b3 == 4) {
                    i = z2 ? 3002 : 3004;
                }
                r(e3, r3);
            }
            r3 = i;
            r(e3, r3);
        } catch (q83 e4) {
            r(e4, e4.a);
        } catch (qs3 e5) {
            r(e5, e5.a);
        } catch (uh0 e6) {
            r(e6, 1002);
        } catch (IOException e7) {
            r(e7, 2000);
        }
        E(message.what);
        return true;
    }

    public final void i(dx6 dx6Var, int i, boolean z, long j) {
        kf9 kf9Var = this.a[i];
        boolean j2 = kf9Var.j();
        fh0 fh0Var = kf9Var.a;
        if (j2) {
            return;
        }
        boolean z2 = dx6Var == this.H.i;
        g7c g7cVar = dx6Var.o;
        jf9 jf9Var = ((jf9[]) g7cVar.c)[i];
        l84 l84Var = ((l84[]) g7cVar.d)[i];
        boolean z3 = s0() && this.Y.e == 3;
        boolean z4 = !z && z3;
        this.l0++;
        tx9 tx9Var = dx6Var.c[i];
        long j3 = dx6Var.p;
        z27 z27Var = dx6Var.g.a;
        fh0 fh0Var2 = kf9Var.c;
        int length = l84Var != null ? l84Var.length() : 0;
        kq4[] kq4VarArr = new kq4[length];
        for (int i2 = 0; i2 < length; i2++) {
            l84Var.getClass();
            kq4VarArr[i2] = l84Var.i(i2);
        }
        byte b = kf9Var.d;
        ld3 ld3Var = this.y;
        if (b == 0 || b == 2 || b == 5) {
            kf9Var.e = true;
            x1f.p(fh0Var.n == 0);
            fh0Var.d = jf9Var;
            fh0Var.H = z27Var;
            fh0Var.n = (byte) 1;
            fh0Var.r(z4, z2);
            fh0Var.C(kq4VarArr, tx9Var, j, j3, z27Var);
            fh0Var.D(j, z4, true);
            ld3Var.f(fh0Var);
        } else {
            kf9Var.f = true;
            fh0Var2.getClass();
            x1f.p(fh0Var2.n == 0);
            fh0Var2.d = jf9Var;
            fh0Var2.H = z27Var;
            fh0Var2.n = (byte) 1;
            fh0Var2.r(z4, z2);
            fh0Var2.C(kq4VarArr, tx9Var, j, j3, z27Var);
            fh0Var2.D(j, z4, true);
            ld3Var.f(fh0Var2);
        }
        d84 d84Var = new d84(this);
        fh0 d = kf9Var.d(dx6Var);
        d.getClass();
        d.d(11, d84Var);
        if (z3 && z2) {
            kf9Var.p();
        }
    }

    public final void i0(n74 n74Var) {
        this.t0 = n74Var;
        cxb cxbVar = this.Y.a;
        fx6 fx6Var = this.H;
        fx6Var.getClass();
        n74Var.getClass();
        if (fx6Var.q.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < fx6Var.q.size(); i++) {
            ((dx6) fx6Var.q.get(i)).i();
        }
        fx6Var.q = arrayList;
        fx6Var.m = null;
        fx6Var.p();
    }

    public final void j(long j, boolean[] zArr) {
        kf9[] kf9VarArr;
        j84 j84Var;
        long j2;
        x1f.p(!y());
        dx6 d = this.H.d();
        g7c g7cVar = d.o;
        int i = 0;
        while (true) {
            kf9VarArr = this.a;
            if (i >= kf9VarArr.length) {
                break;
            }
            if (!g7cVar.q(i)) {
                kf9VarArr[i].n();
            }
            i++;
        }
        int i2 = 0;
        while (i2 < kf9VarArr.length) {
            if (!g7cVar.q(i2) || kf9VarArr[i2].i(d)) {
                j84Var = this;
                j2 = j;
            } else {
                j84Var = this;
                j2 = j;
                j84Var.i(d, i2, zArr[i2], j2);
            }
            i2++;
            this = j84Var;
            j = j2;
        }
    }

    public final void j0(int i) {
        this.g0 = i;
        cxb cxbVar = this.Y.a;
        fx6 fx6Var = this.H;
        fx6Var.g = i;
        int w = fx6Var.w(cxbVar);
        if ((w & 1) != 0) {
            V(true);
        } else if ((w & 2) != 0) {
            f();
        }
        s(false);
    }

    public final long k(cxb cxbVar, Object obj, long j) {
        zwb zwbVar = this.w;
        int i = cxbVar.g(obj, zwbVar).c;
        bxb bxbVar = this.s;
        cxbVar.n(i, bxbVar);
        if (bxbVar.e != -9223372036854775807L && bxbVar.a() && bxbVar.h) {
            return jhc.T(jhc.E(bxbVar.f) - bxbVar.e) - (j + zwbVar.e);
        }
        return -9223372036854775807L;
    }

    public final void k0(boolean z) {
        if (!z) {
            i84 i84Var = this.W;
            zlb zlbVar = this.h;
            if (i84Var != null && this.V && !zlbVar.a.hasMessages(37)) {
                this.X++;
            }
            int i = this.X;
            if (i > 0) {
                this.O.e(new lm3((Object) this, i, (byte) 6));
            }
            this.X = 0;
            this.V = false;
            zlbVar.g(37);
            i84 i84Var2 = this.W;
            if (i84Var2 != null) {
                W(i84Var2);
                this.W = null;
                this.V = false;
            }
        }
        this.U = z;
        d();
    }

    public final Pair l(cxb cxbVar) {
        long j = 0;
        if (cxbVar.p()) {
            return Pair.create(bk8.u, 0L);
        }
        int a = cxbVar.a(this.h0);
        Pair i = cxbVar.i(this.s, this.w, a, -9223372036854775807L);
        z27 u = this.H.u(this.Y, cxbVar, i.first, 0L, true, false);
        long longValue = ((Long) i.second).longValue();
        if (u.c()) {
            Object obj = u.a;
            zwb zwbVar = this.w;
            cxbVar.g(obj, zwbVar);
            if (u.c == zwbVar.e(u.b)) {
                da daVar = da.c;
            }
        } else {
            j = longValue;
        }
        return Pair.create(u, Long.valueOf(j));
    }

    public final void l0(yz9 yz9Var) {
        this.T = yz9Var;
        d();
    }

    public final long m(dx6 dx6Var, int i) {
        if (dx6Var == null) {
            return 0L;
        }
        if (dx6Var.e) {
            kf9[] kf9VarArr = this.a;
            if (kf9VarArr[i].i(dx6Var)) {
                fh0 d = kf9VarArr[i].d(dx6Var);
                Objects.requireNonNull(d);
                return d.y;
            }
        }
        return dx6Var.p;
    }

    public final void m0(boolean z) {
        this.h0 = z;
        cxb cxbVar = this.Y.a;
        fx6 fx6Var = this.H;
        fx6Var.h = z;
        int w = fx6Var.w(cxbVar);
        if ((w & 1) != 0) {
            V(true);
        } else if ((w & 2) != 0) {
            f();
        }
        s(false);
    }

    public final long n(long j) {
        dx6 dx6Var = this.H.l;
        if (dx6Var == null) {
            return 0L;
        }
        return Math.max(0L, j - (this.n0 - dx6Var.p));
    }

    public final void n0(ppa ppaVar) {
        this.Z.a(1);
        m37 m37Var = this.I;
        int size = m37Var.c.size();
        if (ppaVar.c() != size) {
            ppaVar = ppaVar.a().b(0, size);
        }
        m37Var.k = ppaVar;
        t(m37Var.b(), false);
    }

    public final void o(int i) {
        bk8 bk8Var = this.Y;
        A0(i, bk8Var.n, bk8Var.m, bk8Var.l);
    }

    public final void o0(int i) {
        bk8 bk8Var = this.Y;
        if (bk8Var.e != i) {
            if (i != 2) {
                this.s0 = -9223372036854775807L;
            }
            if (i != 3 && bk8Var.p) {
                bk8Var = bk8Var.i(false);
                this.Y = bk8Var;
            }
            this.Y = bk8Var.h(i);
        }
    }

    public final void p() {
        r0(this.w0);
    }

    public final void p0(wjc wjcVar) {
        for (kf9 kf9Var : this.a) {
            fh0 fh0Var = kf9Var.a;
            byte b = fh0Var.b;
            if (b == 2 || b == 4) {
                fh0Var.d(7, wjcVar);
                fh0 fh0Var2 = kf9Var.c;
                if (fh0Var2 != null) {
                    fh0Var2.d(7, wjcVar);
                }
            }
        }
    }

    public final void q(cx6 cx6Var) {
        fx6 fx6Var = this.H;
        dx6 dx6Var = fx6Var.l;
        if (dx6Var != null && dx6Var.a == cx6Var) {
            fx6Var.r(this.n0);
            C();
            return;
        }
        dx6 dx6Var2 = fx6Var.m;
        if (dx6Var2 == null || dx6Var2.a != cx6Var) {
            return;
        }
        D();
    }

    public final void q0(Object obj, rs2 rs2Var) {
        for (kf9 kf9Var : this.a) {
            fh0 fh0Var = kf9Var.a;
            if (fh0Var.b == 2) {
                byte b = kf9Var.d;
                if (b == 5 || b == 3 || b == 1) {
                    fh0 fh0Var2 = kf9Var.c;
                    fh0Var2.getClass();
                    fh0Var2.d(1, obj);
                } else {
                    fh0Var.d(1, obj);
                }
            }
        }
        int i = this.Y.e;
        if (i == 3 || i == 2) {
            this.h.h(2);
        }
        if (rs2Var != null) {
            rs2Var.e();
        }
    }

    public final void r(IOException iOException, int i) {
        l74 l74Var = new l74(0, iOException, i);
        dx6 dx6Var = this.H.i;
        if (dx6Var != null) {
            l74Var = l74Var.a(dx6Var.g.a);
        }
        ald.d("ExoPlayerImplInternal", "Playback error", l74Var);
        v0(false, false);
        this.Y = this.Y.f(l74Var);
    }

    public final void r0(float f) {
        this.w0 = f;
        float f2 = f * this.Q.g;
        for (kf9 kf9Var : this.a) {
            fh0 fh0Var = kf9Var.a;
            if (fh0Var.b == 1) {
                fh0Var.d(2, Float.valueOf(f2));
                fh0 fh0Var2 = kf9Var.c;
                if (fh0Var2 != null) {
                    fh0Var2.d(2, Float.valueOf(f2));
                }
            }
        }
    }

    public final void s(boolean z) {
        dx6 dx6Var = this.H.l;
        z27 z27Var = dx6Var == null ? this.Y.b : dx6Var.g.a;
        boolean equals = this.Y.k.equals(z27Var);
        if (!equals) {
            this.Y = this.Y.c(z27Var);
        }
        bk8 bk8Var = this.Y;
        bk8Var.q = dx6Var == null ? bk8Var.s : dx6Var.d();
        bk8 bk8Var2 = this.Y;
        bk8Var2.r = n(bk8Var2.q);
        if ((!equals || z) && dx6Var != null && dx6Var.e) {
            y0(dx6Var.g.a, dx6Var.o);
        }
    }

    public final boolean s0() {
        bk8 bk8Var = this.Y;
        return bk8Var.l && bk8Var.n == 0;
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
    public final void t(cxb cxbVar, boolean z) {
        fx6 fx6Var;
        boolean z2;
        z27 z27Var;
        long j;
        cxb cxbVar2;
        bxb bxbVar;
        long j2;
        int i;
        long j3;
        int i2;
        boolean z3;
        boolean z4;
        boolean z5;
        int i3;
        boolean z6;
        bk8 bk8Var;
        zwb zwbVar;
        boolean z7;
        fx6 fx6Var2;
        long j4;
        cxb cxbVar3;
        long j5;
        long j6;
        int i4;
        cxb cxbVar4;
        h84 h84Var;
        int i5;
        long longValue;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        cxb cxbVar5;
        z27 z27Var2;
        kf9[] kf9VarArr;
        fx6 fx6Var3;
        boolean z12;
        long j7;
        long j8;
        bk8 bk8Var2 = this.Y;
        i84 i84Var = this.m0;
        fx6 fx6Var4 = this.H;
        int i6 = this.g0;
        boolean z13 = this.h0;
        bxb bxbVar2 = this.s;
        zwb zwbVar2 = this.w;
        boolean z14 = this.R;
        if (cxbVar.p()) {
            z27 z27Var3 = bk8.u;
            boolean z15 = (z27Var3.equals(bk8Var2.b) && bk8Var2.s == 0) ? false : true;
            cxbVar3 = cxbVar;
            h84Var = new h84(z27Var3, 0L, -9223372036854775807L, false, true, false, z15, z15 && z && !bk8Var2.a.p() && !bk8Var2.a.g(bk8Var2.b.a, zwbVar2).f, 4);
        } else {
            z27 z27Var4 = bk8Var2.b;
            Object obj = z27Var4.a;
            cxb cxbVar6 = bk8Var2.a;
            if (cxbVar6.p() || cxbVar6.g(z27Var4.a, zwbVar2).f) {
                fx6Var = fx6Var4;
                z2 = true;
            } else {
                fx6Var = fx6Var4;
                z2 = false;
            }
            long j9 = (bk8Var2.b.c() || z2) ? bk8Var2.c : bk8Var2.s;
            if (i84Var != null) {
                z27Var = z27Var4;
                j = 1;
                cxbVar2 = cxbVar;
                Pair S = S(cxbVar2, i84Var, true, i6, z13, bxbVar2, zwbVar2);
                if (S == null) {
                    i = cxbVar2.a(z13);
                    longValue = j9;
                    z11 = true;
                    z10 = false;
                    z9 = false;
                } else {
                    long j10 = i84Var.c;
                    Object obj2 = S.first;
                    if (j10 == -9223372036854775807L) {
                        i = cxbVar2.g(obj2, zwbVar2).c;
                        longValue = j9;
                        z8 = false;
                    } else {
                        longValue = ((Long) S.second).longValue();
                        obj = obj2;
                        i = -1;
                        z8 = true;
                    }
                    z9 = bk8Var2.e == 4;
                    z10 = z8;
                    z11 = false;
                }
                z4 = z11;
                z5 = z10;
                z3 = z9;
                i2 = -1;
                long j11 = longValue;
                bxbVar = bxbVar2;
                j2 = j11;
            } else {
                z27Var = z27Var4;
                j = 1;
                cxbVar2 = cxbVar;
                if (bk8Var2.a.p()) {
                    i = cxbVar2.a(z13);
                    bxbVar = bxbVar2;
                } else if (cxbVar2.b(obj) == -1) {
                    int T = T(bxbVar2, zwbVar2, i6, z13, obj, bk8Var2.a, cxbVar2);
                    bxbVar = bxbVar2;
                    cxbVar2 = cxbVar2;
                    zwbVar2 = zwbVar2;
                    if (T == -1) {
                        i3 = cxbVar2.a(z13);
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
                    bxbVar = bxbVar2;
                    if (j9 == -9223372036854775807L) {
                        int i7 = cxbVar2.g(obj, zwbVar2).c;
                        obj = obj;
                        i = i7;
                    } else if (z2) {
                        bk8Var2.a.g(z27Var.a, zwbVar2);
                        if (bk8Var2.a.m(zwbVar2.c, bxbVar, 0L).m == bk8Var2.a.b(z27Var.a)) {
                            Pair i8 = cxbVar2.i(bxbVar, zwbVar2, cxbVar2.g(obj, zwbVar2).c, j9 + zwbVar2.e);
                            obj = i8.first;
                            j3 = ((Long) i8.second).longValue();
                        } else if (cxbVar2.g(obj, zwbVar2).d != -9223372036854775807L) {
                            j3 = jhc.j(j9, 0L, zwbVar2.d - 1);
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
                Pair i9 = cxbVar2.i(bxbVar, zwbVar2, i, -9223372036854775807L);
                obj = i9.first;
                j2 = ((Long) i9.second).longValue();
                bk8Var = bk8Var2;
                zwbVar = zwbVar2;
                z7 = z14;
                fx6Var2 = fx6Var;
                j4 = -9223372036854775807L;
            } else {
                bk8Var = bk8Var2;
                zwbVar = zwbVar2;
                z7 = z14;
                fx6Var2 = fx6Var;
                j4 = j2;
            }
            Object obj3 = obj;
            z27 u = fx6Var2.u(bk8Var, cxbVar, obj3, j2, z7, z2);
            bk8 bk8Var3 = bk8Var;
            cxbVar3 = cxbVar;
            int i10 = u.e;
            boolean z16 = i10 == i2 || ((i5 = z27Var.e) != i2 && i10 >= i5);
            boolean equals = z27Var.a.equals(obj3);
            boolean z17 = equals && !z27Var.c() && !u.c() && z16;
            if (!z2 && j9 == j4) {
                Object obj4 = z27Var.a;
                int i11 = z27Var.b;
                if (obj4.equals(u.a)) {
                    cxbVar3.g(u.a, zwbVar);
                    if (z27Var.c()) {
                        zwbVar.g(i11);
                    }
                    if (u.c()) {
                        zwbVar.g(u.b);
                    }
                }
            }
            if (z17) {
                u = z27Var;
            }
            if (!u.c()) {
                if (equals && z27Var.c()) {
                    cxbVar3.g(obj3, zwbVar).getClass();
                    ba a = da.c.a(z27Var.b);
                    a.getClass();
                    long j12 = bk8Var3.c;
                    if (j12 == -9223372036854775807L || 0 > j12) {
                        int i12 = a.a;
                        int i13 = z27Var.c;
                        if (i12 > i13 && a.d[i13] == 2) {
                            long j13 = cxbVar3.g(obj3, zwbVar).d;
                            j5 = j13 != -9223372036854775807L ? Math.min(j13 - j, j2) : j2;
                            j6 = j5;
                        }
                    }
                }
                j5 = j2;
                j6 = j4;
            } else if (u.equals(z27Var)) {
                j6 = j4;
                j5 = bk8Var3.s;
            } else {
                cxbVar3.g(u.a, zwbVar);
                if (u.c == zwbVar.e(u.b)) {
                    da daVar = da.c;
                }
                j6 = j4;
                j5 = 0;
            }
            boolean z18 = (u.equals(bk8Var3.b) && j5 == bk8Var3.s) ? false : true;
            int i14 = cxbVar3.b(bk8Var3.b.a) == -1 ? 4 : 3;
            Object obj5 = u.a;
            Object obj6 = bk8Var3.b.a;
            boolean equals2 = obj5.equals(obj6);
            cxb cxbVar7 = obj6;
            if (equals2) {
                cxbVar7 = obj6;
                if (u.b != -1) {
                    cxbVar3.g(u.a, zwbVar).getClass();
                    ba a2 = da.c.a(u.b);
                    int i15 = u.c;
                    int[] iArr = a2.d;
                    if (i15 < iArr.length) {
                        int i16 = iArr[i15];
                        cxbVar7 = i15;
                    }
                    i4 = 0;
                    cxbVar4 = i15;
                    h84Var = new h84(u, j5, j6, z3, z4, z5, z18, (z18 || !z || bk8Var3.a.p() || bk8Var3.a.g(bk8Var3.b.a, zwbVar).f) ? false : true, i4);
                }
            }
            i4 = i14;
            cxbVar4 = cxbVar7;
            h84Var = new h84(u, j5, j6, z3, z4, z5, z18, (z18 || !z || bk8Var3.a.p() || bk8Var3.a.g(bk8Var3.b.a, zwbVar).f) ? false : true, i4);
        }
        z27 z27Var5 = h84Var.a;
        long j14 = h84Var.b;
        try {
            if (h84Var.e) {
                if (this.Y.e != 1) {
                    o0(4);
                }
                O(false, false, false, true);
            }
            kf9[] kf9VarArr2 = this.a;
            int length = kf9VarArr2.length;
            int i17 = 0;
            cxb cxbVar8 = cxbVar4;
            while (i17 < length) {
                kf9 kf9Var = kf9VarArr2[i17];
                fh0 fh0Var = kf9Var.a;
                boolean equals3 = fh0Var.G.equals(cxbVar3);
                if (equals3 == 0) {
                    fh0Var.G = cxbVar3;
                    fh0Var.J();
                    fh0Var.z();
                }
                fh0 fh0Var2 = kf9Var.c;
                if (fh0Var2 != null && !fh0Var2.G.equals(cxbVar3)) {
                    fh0Var2.G = cxbVar3;
                    fh0Var2.J();
                    fh0Var2.z();
                }
                i17++;
                cxbVar8 = equals3;
            }
            try {
                if (h84Var.g) {
                    cxb cxbVar9 = cxbVar3;
                    if (!cxbVar9.p()) {
                        try {
                            for (dx6 dx6Var = this.H.i; dx6Var != null; dx6Var = dx6Var.m) {
                                if (dx6Var.g.a.equals(z27Var5)) {
                                    dx6Var.g = this.H.l(cxbVar9, dx6Var.g);
                                }
                            }
                            z27Var2 = z27Var5;
                            try {
                                j14 = X(z27Var2, j14, y(), h84Var.d);
                                bk8 bk8Var4 = this.Y;
                                z27 z27Var6 = z27Var2;
                                C0(cxbVar, z27Var6, bk8Var4.a, bk8Var4.b, !h84Var.f ? j14 : -9223372036854775807L, false);
                                if (!h84Var.g || h84Var.c != this.Y.c) {
                                    long j15 = h84Var.c;
                                    z12 = h84Var.h;
                                    if (z12) {
                                        j7 = this.Y.d;
                                        j8 = j14;
                                    } else {
                                        j8 = j14;
                                        j7 = j8;
                                    }
                                    this.Y = w(z27Var6, j8, j15, j7, z12, h84Var.i);
                                }
                                P();
                                R(cxbVar, this.Y.a);
                                this.Y = this.Y.j(cxbVar);
                                if (!cxbVar.p()) {
                                    this.m0 = null;
                                }
                                s(false);
                                this.h.h(2);
                            } catch (Throwable th) {
                                th = th;
                                j14 = j14;
                                cxbVar5 = cxbVar9;
                                bk8 bk8Var5 = this.Y;
                                cxb cxbVar10 = bk8Var5.a;
                                z27 z27Var7 = bk8Var5.b;
                                z27 z27Var8 = z27Var2;
                                C0(cxbVar5, z27Var8, cxbVar10, z27Var7, !h84Var.f ? j14 : -9223372036854775807L, false);
                                if (!h84Var.g) {
                                }
                                long j16 = h84Var.c;
                                boolean z19 = h84Var.h;
                                this.Y = w(z27Var8, j14, j16, !z19 ? j14 : this.Y.d, z19, h84Var.i);
                                P();
                                R(cxbVar5, this.Y.a);
                                this.Y = this.Y.j(cxbVar5);
                                if (!cxbVar5.p()) {
                                }
                                s(false);
                                this.h.h(2);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            z27Var2 = z27Var5;
                        }
                    }
                } else {
                    try {
                        long[] jArr = new long[this.a.length];
                        int i18 = 0;
                        while (true) {
                            kf9VarArr = this.a;
                            if (i18 >= kf9VarArr.length) {
                                break;
                            }
                            jArr[i18] = m(this.H.j[i18], i18);
                            i18++;
                        }
                        long[] jArr2 = new long[kf9VarArr.length];
                        int i19 = 0;
                        while (true) {
                            int length2 = this.a.length;
                            fx6Var3 = this.H;
                            if (i19 >= length2) {
                                break;
                            }
                            jArr2[i19] = m(fx6Var3.k[i19], i19);
                            i19++;
                        }
                        int x = fx6Var3.x(cxbVar3, this.n0, jArr, jArr2);
                        if ((x & 1) != 0) {
                            V(false);
                        } else if ((x & 2) != 0) {
                            f();
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        cxbVar8 = cxbVar3;
                        cxbVar5 = cxbVar8;
                        z27Var2 = z27Var5;
                        bk8 bk8Var52 = this.Y;
                        cxb cxbVar102 = bk8Var52.a;
                        z27 z27Var72 = bk8Var52.b;
                        z27 z27Var82 = z27Var2;
                        C0(cxbVar5, z27Var82, cxbVar102, z27Var72, !h84Var.f ? j14 : -9223372036854775807L, false);
                        if (!h84Var.g || h84Var.c != this.Y.c) {
                            long j162 = h84Var.c;
                            boolean z192 = h84Var.h;
                            this.Y = w(z27Var82, j14, j162, !z192 ? j14 : this.Y.d, z192, h84Var.i);
                        }
                        P();
                        R(cxbVar5, this.Y.a);
                        this.Y = this.Y.j(cxbVar5);
                        if (!cxbVar5.p()) {
                            this.m0 = null;
                        }
                        s(false);
                        this.h.h(2);
                        throw th;
                    }
                }
                z27Var2 = z27Var5;
                bk8 bk8Var42 = this.Y;
                z27 z27Var62 = z27Var2;
                C0(cxbVar, z27Var62, bk8Var42.a, bk8Var42.b, !h84Var.f ? j14 : -9223372036854775807L, false);
                if (!h84Var.g) {
                }
                long j152 = h84Var.c;
                z12 = h84Var.h;
                if (z12) {
                }
                this.Y = w(z27Var62, j8, j152, j7, z12, h84Var.i);
                P();
                R(cxbVar, this.Y.a);
                this.Y = this.Y.j(cxbVar);
                if (!cxbVar.p()) {
                }
                s(false);
                this.h.h(2);
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Throwable th5) {
            th = th5;
            cxbVar5 = cxbVar3;
        }
    }

    public final boolean t0(cxb cxbVar, z27 z27Var) {
        if (z27Var.c() || cxbVar.p()) {
            return false;
        }
        int i = cxbVar.g(z27Var.a, this.w).c;
        bxb bxbVar = this.s;
        cxbVar.n(i, bxbVar);
        return bxbVar.a() && bxbVar.h && bxbVar.e != -9223372036854775807L;
    }

    public final void u(cx6 cx6Var) {
        dx6 dx6Var;
        j84 j84Var;
        fx6 fx6Var = this.H;
        dx6 dx6Var2 = fx6Var.l;
        ld3 ld3Var = this.y;
        if (dx6Var2 == null || dx6Var2.a != cx6Var) {
            int i = 0;
            while (true) {
                if (i >= fx6Var.q.size()) {
                    dx6Var = null;
                    break;
                }
                dx6Var = (dx6) fx6Var.q.get(i);
                if (dx6Var.a == cx6Var) {
                    break;
                } else {
                    i++;
                }
            }
            if (dx6Var != null) {
                x1f.p(!dx6Var.e);
                float f = ld3Var.i().a;
                bk8 bk8Var = this.Y;
                dx6Var.f(f, bk8Var.a, bk8Var.l);
                dx6 dx6Var3 = fx6Var.m;
                if (dx6Var3 == null || dx6Var3.a != cx6Var) {
                    return;
                }
                D();
                return;
            }
            return;
        }
        dx6Var2.getClass();
        if (!dx6Var2.e) {
            float f2 = ld3Var.i().a;
            bk8 bk8Var2 = this.Y;
            dx6Var2.f(f2, bk8Var2.a, bk8Var2.l);
        }
        y0(dx6Var2.g.a, dx6Var2.o);
        if (dx6Var2 == fx6Var.i) {
            Q(dx6Var2.g.b, true);
            x1f.p(!y());
            j(fx6Var.d().e(), new boolean[this.a.length]);
            a0(dx6Var2);
            bk8 bk8Var3 = this.Y;
            z27 z27Var = bk8Var3.b;
            long j = dx6Var2.g.b;
            j84Var = this;
            j84Var.Y = w(z27Var, j, bk8Var3.c, j, false, 5);
        } else {
            j84Var = this;
        }
        j84Var.C();
    }

    public final void u0() {
        dx6 dx6Var = this.H.i;
        if (dx6Var == null) {
            return;
        }
        g7c g7cVar = dx6Var.o;
        int i = 0;
        while (true) {
            kf9[] kf9VarArr = this.a;
            if (i >= kf9VarArr.length) {
                return;
            }
            if (g7cVar.q(i)) {
                kf9VarArr[i].p();
            }
            i++;
        }
    }

    public final void v(ck8 ck8Var, float f, boolean z, boolean z2) {
        int i;
        if (z) {
            if (z2) {
                this.Z.a(1);
            }
            this.Y = this.Y.g(ck8Var);
        }
        float f2 = ck8Var.a;
        dx6 dx6Var = this.H.i;
        while (true) {
            i = 0;
            if (dx6Var == null) {
                break;
            }
            l84[] l84VarArr = (l84[]) dx6Var.o.d;
            int length = l84VarArr.length;
            while (i < length) {
                l84 l84Var = l84VarArr[i];
                if (l84Var != null) {
                    l84Var.q(f2);
                }
                i++;
            }
            dx6Var = dx6Var.m;
        }
        kf9[] kf9VarArr = this.a;
        int length2 = kf9VarArr.length;
        while (i < length2) {
            kf9 kf9Var = kf9VarArr[i];
            float f3 = ck8Var.a;
            kf9Var.a.E(f, f3);
            fh0 fh0Var = kf9Var.c;
            if (fh0Var != null) {
                fh0Var.E(f, f3);
            }
            i++;
        }
    }

    public final void v0(boolean z, boolean z2) {
        O(z || !this.i0, false, true, false);
        this.Z.a(z2 ? 1 : 0);
        kd3 kd3Var = this.f;
        ConcurrentHashMap concurrentHashMap = kd3Var.o;
        wk8 wk8Var = this.L;
        jd3 jd3Var = (jd3) concurrentHashMap.get(wk8Var);
        if (jd3Var != null) {
            int i = jd3Var.a - 1;
            jd3Var.a = i;
            if (i == 0) {
                concurrentHashMap.remove(wk8Var);
                kd3Var.d();
            }
        }
        this.Q.c(1, this.Y.l);
        o0(1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final bk8 w(z27 z27Var, long j, long j2, long j3, boolean z, int i) {
        ce9 ce9Var;
        dx6 dx6Var;
        boolean z2;
        this.q0 = (!this.q0 && j == this.Y.s && z27Var.equals(this.Y.b)) ? false : true;
        P();
        bk8 bk8Var = this.Y;
        x6c x6cVar = bk8Var.h;
        g7c g7cVar = bk8Var.i;
        List list = bk8Var.j;
        if (this.I.l) {
            dx6 dx6Var2 = this.H.i;
            if (dx6Var2 == null) {
                x6cVar = x6c.d;
                g7cVar = this.e;
            } else {
                x6cVar = dx6Var2.n;
                g7cVar = dx6Var2.o;
            }
            l84[] l84VarArr = (l84[]) g7cVar.d;
            mr5 mr5Var = new mr5(4);
            boolean z3 = false;
            for (l84 l84Var : l84VarArr) {
                if (l84Var != null) {
                    gj7 gj7Var = l84Var.i(0).m;
                    if (gj7Var == null) {
                        mr5Var.c(new gj7(new ej7[0]));
                    } else {
                        mr5Var.c(gj7Var);
                        z3 = true;
                    }
                }
            }
            if (z3) {
                ce9Var = mr5Var.f();
            } else {
                nr5 nr5Var = pr5.b;
                ce9Var = ce9.e;
            }
            list = ce9Var;
            if (dx6Var2 != null) {
                ex6 ex6Var = dx6Var2.g;
                if (ex6Var.d != j2) {
                    dx6Var2.g = ex6Var.a(j2);
                }
            }
            kf9[] kf9VarArr = this.a;
            if (!y() && (dx6Var = this.H.i) != null) {
                g7c g7cVar2 = dx6Var.o;
                int i2 = 0;
                boolean z4 = false;
                while (true) {
                    if (i2 >= kf9VarArr.length) {
                        z2 = true;
                        break;
                    }
                    if (g7cVar2.q(i2)) {
                        if (kf9VarArr[i2].a.b != 1) {
                            z2 = false;
                            break;
                        }
                        if (((jf9[]) g7cVar2.c)[i2].a != 0) {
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
        } else if (!z27Var.equals(bk8Var.b)) {
            x6cVar = x6c.d;
            g7cVar = this.e;
            nr5 nr5Var2 = pr5.b;
            list = ce9.e;
        }
        g7c g7cVar3 = g7cVar;
        List list2 = list;
        x6c x6cVar2 = x6cVar;
        if (z) {
            g84 g84Var = this.Z;
            if (!g84Var.d || g84Var.e == 5) {
                g84Var.a = true;
                g84Var.d = true;
                g84Var.e = i;
            } else {
                x1f.f(i == 5);
            }
        }
        bk8 bk8Var2 = this.Y;
        return bk8Var2.d(z27Var, j, j2, j3, n(bk8Var2.q), x6cVar2, g7cVar3, list2);
    }

    public final void w0() {
        ld3 ld3Var = this.y;
        ld3Var.b = false;
        cg2 cg2Var = (cg2) ld3Var.c;
        if (cg2Var.c) {
            cg2Var.a(cg2Var.j());
            cg2Var.c = false;
        }
        for (kf9 kf9Var : this.a) {
            fh0 fh0Var = kf9Var.c;
            fh0 fh0Var2 = kf9Var.a;
            if (kf9.k(fh0Var2)) {
                kf9.b(fh0Var2);
            }
            if (fh0Var != null && fh0Var.n != 0) {
                kf9.b(fh0Var);
            }
        }
    }

    public final void x0() {
        dx6 dx6Var = this.H.l;
        boolean z = this.f0 || (dx6Var != null && dx6Var.a.f());
        bk8 bk8Var = this.Y;
        if (z != bk8Var.g) {
            this.Y = bk8Var.b(z);
        }
    }

    public final boolean y() {
        for (int i = 0; i < this.a.length; i++) {
            fx6 fx6Var = this.H;
            if (fx6Var.i != fx6Var.j[i]) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c0 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y0(z27 z27Var, g7c g7cVar) {
        boolean z;
        int length;
        int i;
        dx6 dx6Var = this.H.l;
        dx6Var.getClass();
        n(dx6Var.d());
        if (t0(this.Y.a, dx6Var.g.a)) {
            long j = this.J.h;
        }
        cxb cxbVar = this.Y.a;
        float f = this.y.i().a;
        boolean z2 = this.Y.l;
        l84[] l84VarArr = (l84[]) g7cVar.d;
        kd3 kd3Var = this.f;
        kd3Var.getClass();
        tr5 tr5Var = kd3Var.n;
        wk8 wk8Var = this.L;
        Integer num = (Integer) tr5Var.get(wk8Var.a);
        int intValue = (num == null || num.intValue() == -1) ? -1 : num.intValue();
        jd3 jd3Var = (jd3) kd3Var.o.get(wk8Var);
        jd3Var.getClass();
        if (intValue == -1) {
            ew6 ew6Var = cxbVar.m(cxbVar.g(z27Var.a, kd3Var.b).c, kd3Var.a, 0L).b.b;
            if (ew6Var != null) {
                String scheme = ew6Var.a.getScheme();
                if (TextUtils.isEmpty(scheme) || kd3.q.contains(scheme)) {
                    z = true;
                    length = l84VarArr.length;
                    i = 0;
                    int i2 = 0;
                    while (true) {
                        int i3 = 13107200;
                        if (i >= length) {
                            l84 l84Var = l84VarArr[i];
                            if (l84Var != null) {
                                switch (l84Var.c().c) {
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
                                        ze8.d();
                                        break;
                                }
                                return;
                            }
                            i++;
                        } else {
                            intValue = jhc.i(i2, 13107200, 210239488);
                        }
                    }
                }
            }
            z = false;
            length = l84VarArr.length;
            i = 0;
            int i22 = 0;
            while (true) {
                int i32 = 13107200;
                if (i >= length) {
                }
                i++;
            }
        }
        jd3Var.c = intValue;
        kd3Var.d();
    }

    @Override // eda
    public final void z(fda fdaVar) {
        this.h.c(9, (cx6) fdaVar).b();
    }

    public final void z0(List list, int i, int i2) {
        this.Z.a(1);
        m37 m37Var = this.I;
        m37Var.getClass();
        ArrayList arrayList = m37Var.c;
        x1f.f(i >= 0 && i <= i2 && i2 <= arrayList.size());
        x1f.f(list.size() == i2 - i);
        for (int i3 = i; i3 < i2; i3++) {
            ((l37) arrayList.get(i3)).a.t((jw6) list.get(i3 - i));
        }
        t(m37Var.b(), false);
    }
}
