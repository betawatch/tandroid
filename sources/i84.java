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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class i84 implements Handler.Callback, ax6, zjc {
    public static final long x0 = mhc.i0(10000);
    public final ArrayList E;
    public final ylb F;
    public final p74 G;
    public final ex6 H;
    public final l37 I;
    public final id3 J;
    public final short K;
    public final yk8 L;
    public final boolean M;
    public final kb3 N;
    public final amb O;
    public final boolean P;
    public final n00 Q;
    public boolean R;
    public v3a S;
    public zz9 T;
    public boolean U;
    public boolean V;
    public h84 W;
    public int X;
    public dk8 Y;
    public f84 Z;
    public final lf9[] a;
    public boolean a0;
    public final fh0[] b;
    public boolean b0;
    public final boolean[] c;
    public boolean c0;
    public final se3 d;
    public boolean d0;
    public final i7c e;
    public long e0;
    public final kd3 f;
    public boolean f0;
    public int g0;
    public final amb h;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public int l0;
    public h84 m0;
    public final qqf n;
    public long n0;
    public long o0;
    public int p0;
    public boolean q0;
    public final Looper r;
    public k74 r0;
    public final dxb s;
    public long s0;
    public m74 t0;
    public long u0;
    public boolean v0;
    public final bxb w;
    public float w0;
    public final long x;
    public final ld3 y;

    /* JADX WARN: Type inference failed for: r9v5, types: [int, short] */
    public i84(Context context, fh0[] fh0VarArr, fh0[] fh0VarArr2, se3 se3Var, i7c i7cVar, kd3 kd3Var, rb3 rb3Var, int i, boolean z, kb3 kb3Var, v3a v3aVar, id3 id3Var, long j, boolean z2, Looper looper, ylb ylbVar, p74 p74Var, yk8 yk8Var, final zjc zjcVar, boolean z3) {
        m74 m74Var = m74.a;
        this.u0 = -9223372036854775807L;
        this.G = p74Var;
        this.d = se3Var;
        this.e = i7cVar;
        this.f = kd3Var;
        this.g0 = i;
        this.h0 = z;
        this.S = v3aVar;
        this.J = id3Var;
        this.K = (int) j;
        this.b0 = false;
        this.M = z2;
        this.F = ylbVar;
        this.L = yk8Var;
        this.t0 = m74Var;
        this.N = kb3Var;
        this.w0 = 1.0f;
        this.T = zz9.b;
        this.R = z3;
        this.s0 = -9223372036854775807L;
        this.e0 = -9223372036854775807L;
        this.x = kd3Var.m;
        axb axbVar = exb.a;
        dk8 k = dk8.k(i7cVar);
        this.Y = k;
        this.Z = new f84(k);
        this.b = new fh0[fh0VarArr.length];
        this.c = new boolean[fh0VarArr.length];
        se3Var.getClass();
        this.a = new lf9[fh0VarArr.length];
        boolean z4 = false;
        for (int i2 = 0; i2 < fh0VarArr.length; i2++) {
            fh0 fh0Var = fh0VarArr[i2];
            fh0Var.e = i2;
            fh0Var.f = yk8Var;
            fh0Var.h = ylbVar;
            this.b[i2] = fh0Var;
            fh0 fh0Var2 = this.b[i2];
            synchronized (fh0Var2.a) {
                fh0Var2.J = se3Var;
            }
            fh0 fh0Var3 = fh0VarArr2[i2];
            if (fh0Var3 != null) {
                fh0Var3.e = i2;
                fh0Var3.f = yk8Var;
                fh0Var3.h = ylbVar;
                z4 = true;
            }
            this.a[i2] = new lf9(fh0VarArr[i2], fh0Var3, i2);
        }
        this.P = z4;
        this.y = new ld3(this, ylbVar);
        this.E = new ArrayList();
        this.s = new dxb();
        this.w = new bxb();
        y1f.p(se3Var.a == null);
        se3Var.a = this;
        se3Var.b = rb3Var;
        se3Var.g = se3Var.f;
        this.q0 = true;
        amb a = ylbVar.a(looper, null);
        this.O = a;
        this.H = new ex6(kb3Var, a, new ov3(this, (byte) 15), fh0VarArr.length);
        this.I = new l37(this, kb3Var, a, yk8Var, rb3Var);
        qqf qqfVar = new qqf((byte) 2);
        this.n = qqfVar;
        Looper p = qqfVar.p();
        this.r = p;
        amb a2 = ylbVar.a(p, this);
        this.h = a2;
        this.Q = new n00(context, p, this);
        a2.c(35, new zjc() { // from class: a84
            @Override // zjc
            public final void b(long j2, long j3, jq4 jq4Var, MediaFormat mediaFormat) {
                zjcVar.b(j2, j3, jq4Var, mediaFormat);
                i84.this.b(j2, j3, jq4Var, mediaFormat);
            }
        }).b();
        a2.c(39, new b84(this)).b();
    }

    public static Pair S(exb exbVar, h84 h84Var, boolean z, int i, boolean z2, dxb dxbVar, bxb bxbVar) {
        int T;
        exb exbVar2 = h84Var.a;
        if (exbVar.p()) {
            return null;
        }
        exb exbVar3 = exbVar2.p() ? exbVar : exbVar2;
        try {
            Pair i2 = exbVar3.i(dxbVar, bxbVar, h84Var.b, h84Var.c);
            if (!exbVar.equals(exbVar3)) {
                if (exbVar.b(i2.first) == -1) {
                    if (!z || (T = T(dxbVar, bxbVar, i, z2, i2.first, exbVar3, exbVar)) == -1) {
                        return null;
                    }
                    return exbVar.i(dxbVar, bxbVar, T, -9223372036854775807L);
                }
                if (exbVar3.g(i2.first, bxbVar).f && exbVar3.m(bxbVar.c, dxbVar, 0L).m == exbVar3.b(i2.first)) {
                    return exbVar.i(dxbVar, bxbVar, exbVar.g(i2.first, bxbVar).c, h84Var.c);
                }
            }
            return i2;
        } catch (IndexOutOfBoundsException unused) {
            return null;
        }
    }

    public static int T(dxb dxbVar, bxb bxbVar, int i, boolean z, Object obj, exb exbVar, exb exbVar2) {
        dxb dxbVar2 = dxbVar;
        exb exbVar3 = exbVar;
        Object obj2 = exbVar3.m(exbVar3.g(obj, bxbVar).c, dxbVar, 0L).a;
        for (int i2 = 0; i2 < exbVar2.o(); i2++) {
            if (exbVar2.m(i2, dxbVar, 0L).a.equals(obj2)) {
                return i2;
            }
        }
        int b = exbVar3.b(obj);
        int h = exbVar3.h();
        int i3 = -1;
        int i4 = 0;
        while (i4 < h && i3 == -1) {
            exb exbVar4 = exbVar3;
            int d = exbVar4.d(b, bxbVar, dxbVar2, i, z);
            if (d == -1) {
                break;
            }
            i3 = exbVar2.b(exbVar4.l(d));
            i4++;
            exbVar3 = exbVar4;
            b = d;
            dxbVar2 = dxbVar;
        }
        if (i3 == -1) {
            return -1;
        }
        return exbVar2.f(i3, bxbVar, false).c;
    }

    public static boolean x(cx6 cx6Var) {
        if (cx6Var != null) {
            try {
                oo6 oo6Var = cx6Var.a;
                if (cx6Var.e) {
                    for (ux9 ux9Var : cx6Var.c) {
                        if (ux9Var != null) {
                            ux9Var.g();
                        }
                    }
                } else {
                    oo6Var.j();
                }
                if ((!cx6Var.e ? 0L : oo6Var.e()) != Long.MIN_VALUE) {
                    return true;
                }
            } catch (IOException unused) {
            }
        }
        return false;
    }

    public final boolean A(int i, y27 y27Var) {
        ex6 ex6Var = this.H;
        cx6 cx6Var = ex6Var.k[i];
        if (cx6Var == null || !cx6Var.g.a.equals(y27Var)) {
            return false;
        }
        return this.a[i].h(ex6Var.k[i]);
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
        dk8 dk8Var = this.Y;
        if (dk8Var.l == z2 && dk8Var.n == i2 && dk8Var.m == i3) {
            return;
        }
        this.Y = dk8Var.e(i3, i2, z2);
        D0(false, false);
        ex6 ex6Var = this.H;
        for (cx6 cx6Var = ex6Var.i; cx6Var != null; cx6Var = cx6Var.m) {
            for (k84 k84Var : (k84[]) cx6Var.o.d) {
                if (k84Var != null) {
                    k84Var.h(z2);
                }
            }
        }
        if (!s0()) {
            w0();
            B0();
            dk8 dk8Var2 = this.Y;
            if (dk8Var2.p) {
                this.Y = dk8Var2.i(false);
            }
            ex6Var.r(this.n0);
            return;
        }
        int i4 = this.Y.e;
        amb ambVar = this.h;
        if (i4 != 3) {
            if (i4 == 2) {
                ambVar.h(2);
            }
        } else {
            ld3 ld3Var = this.y;
            ld3Var.b = true;
            ((cg2) ld3Var.c).b();
            u0();
            ambVar.h(2);
        }
    }

    public final boolean B() {
        cx6 cx6Var = this.H.i;
        long j = cx6Var.g.e;
        if (cx6Var.e) {
            return j == -9223372036854775807L || this.Y.s < j || !s0();
        }
        return false;
    }

    public final void B0() {
        long j;
        float f;
        long j2;
        cx6 cx6Var = this.H.i;
        if (cx6Var != null) {
            long n = cx6Var.e ? cx6Var.a.n() : -9223372036854775807L;
            if (n != -9223372036854775807L) {
                if (!cx6Var.g()) {
                    this.H.s(cx6Var);
                    f();
                    s(false);
                    C();
                }
                Q(n, true);
                if (n != this.Y.s) {
                    dk8 dk8Var = this.Y;
                    this.Y = w(dk8Var.b, n, dk8Var.c, n, true, 5);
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
                    mp6 mp6Var = (mp6) ld3Var.f;
                    mp6Var.getClass();
                    long j3 = mp6Var.j();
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
                    ek8 i = mp6Var.i();
                    if (!i.equals((ek8) cg2Var.e)) {
                        cg2Var.c(i);
                        ((i84) ld3Var.d).h.c(16, i).b();
                    }
                }
                long j4 = ld3Var.j();
                this.n0 = j4;
                long j5 = j4 - cx6Var.p;
                long j6 = this.Y.s;
                if (!this.E.isEmpty() && !this.Y.b.c()) {
                    if (this.q0) {
                        this.q0 = false;
                    }
                    dk8 dk8Var2 = this.Y;
                    dk8Var2.a.b(dk8Var2.b.a);
                    int min = Math.min(this.p0, this.E.size());
                    if (min > 0 && this.E.get(min - 1) != null) {
                        nic.d();
                        return;
                    } else {
                        if (min < this.E.size() && this.E.get(min) != null) {
                            nic.d();
                            return;
                        }
                        this.p0 = min;
                    }
                }
                if (this.y.k()) {
                    boolean z = !this.Z.d;
                    dk8 dk8Var3 = this.Y;
                    this.Y = w(dk8Var3.b, j5, dk8Var3.c, j5, z, 6);
                } else {
                    dk8 dk8Var4 = this.Y;
                    dk8Var4.s = j5;
                    dk8Var4.t = SystemClock.elapsedRealtime();
                }
            }
            this.Y.q = this.H.l.d();
            dk8 dk8Var5 = this.Y;
            dk8Var5.r = n(dk8Var5.q);
            dk8 dk8Var6 = this.Y;
            if (dk8Var6.l && dk8Var6.e == 3 && t0(dk8Var6.a, dk8Var6.b)) {
                dk8 dk8Var7 = this.Y;
                float f2 = 1.0f;
                if (dk8Var7.o.a == 1.0f) {
                    id3 id3Var = this.J;
                    long k = k(dk8Var7.a, dk8Var7.b.a, dk8Var7.s);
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
                            float T = mhc.T(j);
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
                            j2 = mhc.j(k - ((long) (Math.max(0.0f, id3Var.k - 1.0f) / 1.0E-7f)), id3Var.h, j10);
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
                            f2 = mhc.h((f * j13) + 1.0f, id3Var.j, id3Var.i);
                            id3Var.k = f2;
                        }
                    }
                    if (this.y.i().a != f2) {
                        ek8 ek8Var = new ek8(f2, this.Y.o.b);
                        this.h.g(16);
                        this.y.c(ek8Var);
                        v(this.Y.o, this.y.i().a, false, false);
                    }
                }
            }
        }
    }

    public final void C() {
        boolean c;
        if (x(this.H.l)) {
            cx6 cx6Var = this.H.l;
            long n = n(!cx6Var.e ? 0L : cx6Var.a.e());
            cx6 cx6Var2 = this.H.i;
            long j = t0(this.Y.a, cx6Var.g.a) ? this.J.h : -9223372036854775807L;
            yk8 yk8Var = this.L;
            exb exbVar = this.Y.a;
            y27 y27Var = cx6Var.g.a;
            float f = this.y.i().a;
            boolean z = this.Y.l;
            kd6 kd6Var = new kd6(yk8Var, exbVar, y27Var, n, f, this.d0, j);
            c = this.f.c(kd6Var);
            cx6 cx6Var3 = this.H.i;
            if (!c && cx6Var3.e && n < 500000 && this.x > 0) {
                cx6Var3.a.l(this.Y.s);
                c = this.f.c(kd6Var);
            }
        } else {
            c = false;
        }
        this.f0 = c;
        if (c) {
            cx6 cx6Var4 = this.H.l;
            cx6Var4.getClass();
            be6 be6Var = new be6();
            be6Var.a = this.n0 - cx6Var4.p;
            float f2 = this.y.i().a;
            y1f.f(f2 > 0.0f || f2 == -3.4028235E38f);
            be6Var.b = f2;
            long j2 = this.e0;
            y1f.f(j2 >= 0 || j2 == -9223372036854775807L);
            be6Var.c = j2;
            ce6 ce6Var = new ce6(be6Var);
            y1f.p(cx6Var4.m == null);
            cx6Var4.a.r(ce6Var);
        }
        x0();
    }

    public final void C0(exb exbVar, y27 y27Var, exb exbVar2, y27 y27Var2, long j, boolean z) {
        boolean t0 = t0(exbVar, y27Var);
        Object obj = y27Var.a;
        if (!t0) {
            ek8 ek8Var = y27Var.c() ? ek8.d : this.Y.o;
            ld3 ld3Var = this.y;
            if (ld3Var.i().equals(ek8Var)) {
                return;
            }
            this.h.g(16);
            ld3Var.c(ek8Var);
            v(this.Y.o, ek8Var.a, false, false);
            return;
        }
        bxb bxbVar = this.w;
        int i = exbVar.g(obj, bxbVar).c;
        dxb dxbVar = this.s;
        exbVar.n(i, dxbVar);
        cw6 cw6Var = dxbVar.i;
        String str = mhc.a;
        id3 id3Var = this.J;
        id3Var.getClass();
        id3Var.c = mhc.T(cw6Var.a);
        id3Var.f = mhc.T(cw6Var.b);
        id3Var.g = mhc.T(cw6Var.c);
        float f = cw6Var.d;
        if (f == -3.4028235E38f) {
            f = 0.97f;
        }
        id3Var.j = f;
        float f2 = cw6Var.e;
        if (f2 == -3.4028235E38f) {
            f2 = 1.03f;
        }
        id3Var.i = f2;
        if (f == 1.0f && f2 == 1.0f) {
            id3Var.c = -9223372036854775807L;
        }
        id3Var.a();
        if (j != -9223372036854775807L) {
            id3Var.d = k(exbVar, obj, j);
            id3Var.a();
            return;
        }
        if (!Objects.equals(!exbVar2.p() ? exbVar2.m(exbVar2.g(y27Var2.a, bxbVar).c, dxbVar, 0L).a : null, dxbVar.a) || z) {
            id3Var.d = -9223372036854775807L;
            id3Var.a();
        }
    }

    public final void D() {
        ex6 ex6Var = this.H;
        ex6Var.p();
        cx6 cx6Var = ex6Var.m;
        if (cx6Var != null) {
            oo6 oo6Var = cx6Var.a;
            if ((!cx6Var.d || cx6Var.e) && !oo6Var.f()) {
                exb exbVar = this.Y.a;
                if (cx6Var.e) {
                    oo6Var.s();
                }
                Iterator it = this.f.o.values().iterator();
                while (it.hasNext()) {
                    if (((jd3) it.next()).b) {
                        return;
                    }
                }
                if (!cx6Var.d) {
                    long j = cx6Var.g.b;
                    cx6Var.d = true;
                    oo6Var.o(this, j);
                    return;
                }
                be6 be6Var = new be6();
                be6Var.a = this.n0 - cx6Var.p;
                float f = this.y.i().a;
                y1f.f(f > 0.0f || f == -3.4028235E38f);
                be6Var.b = f;
                long j2 = this.e0;
                y1f.f(j2 >= 0 || j2 == -9223372036854775807L);
                be6Var.c = j2;
                ce6 ce6Var = new ce6(be6Var);
                y1f.p(cx6Var.m == null);
                oo6Var.r(ce6Var);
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
        f84 f84Var = this.Z;
        dk8 dk8Var = this.Y;
        boolean z = f84Var.a | (f84Var.b != dk8Var);
        f84Var.a = z;
        f84Var.b = dk8Var;
        if (z) {
            if (!dk8Var.a.p()) {
                dk8 dk8Var2 = this.Y;
                boolean z2 = dk8Var2.a.b(dk8Var2.b.a) != -1;
                Locale locale = Locale.US;
                dk8 dk8Var3 = this.Y;
                y1f.o(String.format(locale, "periodUid %s not found in timeline %s with size %d triggered by msg %d", dk8Var3.b.a, dk8Var3.a.getClass().getName(), Integer.valueOf(this.Y.a.o()), Integer.valueOf(i)), z2);
            }
            f84 f84Var2 = this.Z;
            y74 y74Var = this.G.b;
            y74Var.j.e(new h14(y74Var, f84Var2, (byte) 8));
            this.Z = new f84(this.Y);
        }
    }

    public final void F(int i) {
        lf9 lf9Var = this.a[i];
        try {
            cx6 cx6Var = this.H.i;
            cx6Var.getClass();
            fh0 d = lf9Var.d(cx6Var);
            d.getClass();
            ux9 ux9Var = d.r;
            ux9Var.getClass();
            ux9Var.g();
        } catch (IOException | RuntimeException e) {
            byte b = lf9Var.a.b;
            if (b != 3 && b != 5) {
                throw e;
            }
            i7c i7cVar = this.H.i.o;
            bld.d("ExoPlayerImplInternal", "Disabling track due to error: ".concat(jq4.c(((k84[]) i7cVar.d)[i].n())), e);
            i7c i7cVar2 = new i7c((kf9[]) ((kf9[]) i7cVar.c).clone(), (k84[]) ((k84[]) i7cVar.d).clone(), (k7c) i7cVar.e, (ow4) i7cVar.f);
            ((kf9[]) i7cVar2.c)[i] = null;
            ((k84[]) i7cVar2.d)[i] = null;
            g(i);
            cx6 cx6Var2 = this.H.i;
            cx6Var2.a(i7cVar2, this.Y.s, false, new boolean[cx6Var2.j.length]);
        }
    }

    public final void G(int i, boolean z) {
        boolean[] zArr = this.c;
        if (zArr[i] != z) {
            zArr[i] = z;
            this.O.e(new z74((Object) this, i, z, (byte) 0));
        }
    }

    public final void H() {
        t(this.I.b(), true);
    }

    public final void I(e84 e84Var) {
        exb b;
        this.Z.a(1);
        int i = e84Var.a;
        int i2 = e84Var.b;
        int i3 = e84Var.c;
        qpa qpaVar = e84Var.d;
        l37 l37Var = this.I;
        ArrayList arrayList = l37Var.c;
        y1f.f(i >= 0 && i <= i2 && i2 <= arrayList.size() && i3 >= 0);
        l37Var.k = qpaVar;
        if (i == i2 || i == i3) {
            b = l37Var.b();
        } else {
            int min = Math.min(i, i3);
            int max = Math.max(((i2 - i) + i3) - 1, i2 - 1);
            int i4 = ((k37) arrayList.get(min)).d;
            mhc.S(i, i2, i3, arrayList);
            while (min <= max) {
                k37 k37Var = (k37) arrayList.get(min);
                k37Var.d = i4;
                i4 += k37Var.a.o.e.o();
                min++;
            }
            b = l37Var.b();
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
        y1f.o("Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper).", j == -1 || j == id);
        kd3Var.p = id;
        yk8 yk8Var = this.L;
        jd3 jd3Var = (jd3) concurrentHashMap.get(yk8Var);
        if (jd3Var == null) {
            jd3 jd3Var2 = new jd3();
            jd3Var2.a = 1;
            concurrentHashMap.put(yk8Var, jd3Var2);
        } else {
            jd3Var.a++;
        }
        jd3 jd3Var3 = (jd3) concurrentHashMap.get(yk8Var);
        jd3Var3.getClass();
        Integer num = (Integer) kd3Var.n.get(yk8Var.a);
        int intValue = (num == null || num.intValue() == -1) ? -1 : num.intValue();
        if (intValue == -1) {
            intValue = 13107200;
        }
        jd3Var3.c = intValue;
        jd3Var3.b = false;
        o0(this.Y.a.p() ? 4 : 2);
        dk8 dk8Var = this.Y;
        boolean z = dk8Var.l;
        A0(this.Q.c(dk8Var.e, z), dk8Var.n, dk8Var.m, z);
        l37 l37Var = this.I;
        ArrayList arrayList = l37Var.c;
        y1f.p(!l37Var.l);
        for (int i = 0; i < arrayList.size(); i++) {
            k37 k37Var = (k37) arrayList.get(i);
            l37Var.e(k37Var);
            l37Var.h.add(k37Var);
        }
        l37Var.l = true;
        this.h.h(2);
    }

    public final void K(rs2 rs2Var) {
        mta mtaVar;
        try {
            O(true, false, true, false);
            L();
            kd3 kd3Var = this.f;
            yk8 yk8Var = this.L;
            ConcurrentHashMap concurrentHashMap = kd3Var.o;
            jd3 jd3Var = (jd3) concurrentHashMap.get(yk8Var);
            if (jd3Var != null) {
                int i = jd3Var.a - 1;
                jd3Var.a = i;
                if (i == 0) {
                    concurrentHashMap.remove(yk8Var);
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
                y1f.o("DefaultTrackSelector is accessed on the wrong thread.", Thread.currentThread().equals(se3Var.h));
            }
            if (Build.VERSION.SDK_INT >= 32 && (mtaVar = se3Var.i) != null) {
                mtaVar.e();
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
            lf9 lf9Var = this.a[i];
            fh0 fh0Var2 = lf9Var.a;
            y1f.p(fh0Var2.n == 0);
            fh0Var2.t();
            lf9Var.e = false;
            fh0 fh0Var3 = lf9Var.c;
            if (fh0Var3 != null) {
                y1f.p(fh0Var3.n == 0);
                fh0Var3.t();
                lf9Var.f = false;
            }
        }
    }

    public final void M(int i, int i2, qpa qpaVar) {
        this.Z.a(1);
        l37 l37Var = this.I;
        l37Var.getClass();
        y1f.f(i >= 0 && i <= i2 && i2 <= l37Var.c.size());
        l37Var.k = qpaVar;
        l37Var.f(i, i2);
        t(l37Var.b(), false);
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
        ex6 ex6Var = this.H;
        cx6 cx6Var = ex6Var.i;
        cx6 f2 = ex6Var.f();
        i7c i7cVar = null;
        cx6 cx6Var2 = cx6Var;
        boolean z2 = true;
        while (cx6Var2 != null && cx6Var2.e) {
            dk8 dk8Var = this.Y;
            i7c j = cx6Var2.j(f, dk8Var.a, dk8Var.l);
            i7c i7cVar2 = cx6Var2 == this.H.i ? j : i7cVar;
            i7c i7cVar3 = cx6Var2.o;
            k84[] k84VarArr = (k84[]) j.d;
            boolean z3 = false;
            if (((k84[]) i7cVar3.d).length == k84VarArr.length) {
                int i3 = 0;
                while (i3 < k84VarArr.length) {
                    if (j.p(i7cVar3, i3)) {
                        i3++;
                        i7cVar2 = i7cVar2;
                        j = j;
                    }
                }
                i7c i7cVar4 = i7cVar2;
                if (cx6Var2 == f2) {
                    z2 = false;
                }
                cx6Var2 = cx6Var2.m;
                i7cVar = i7cVar4;
            }
            ex6 ex6Var2 = this.H;
            if (z2) {
                cx6 cx6Var3 = ex6Var2.i;
                boolean z4 = (ex6Var2.s(cx6Var3) & 1) != 0;
                boolean[] zArr = new boolean[this.a.length];
                i7cVar2.getClass();
                long a = cx6Var3.a(i7cVar2, this.Y.s, z4, zArr);
                dk8 dk8Var2 = this.Y;
                if (dk8Var2.e == 4 || a == dk8Var2.s) {
                    z = false;
                } else {
                    z = false;
                    z3 = true;
                }
                dk8 dk8Var3 = this.Y;
                boolean z5 = z;
                i = 4;
                this.Y = w(dk8Var3.b, a, dk8Var3.c, dk8Var3.d, z3, 5);
                if (z3) {
                    Q(a, true);
                }
                f();
                boolean[] zArr2 = new boolean[this.a.length];
                int i4 = z5;
                while (true) {
                    lf9[] lf9VarArr = this.a;
                    if (i4 >= lf9VarArr.length) {
                        break;
                    }
                    int c = lf9VarArr[i4].c();
                    zArr2[i4] = this.a[i4].j();
                    lf9 lf9Var = this.a[i4];
                    ux9 ux9Var = cx6Var3.c[i4];
                    ld3 ld3Var = this.y;
                    long j2 = this.n0;
                    boolean z6 = zArr[i4];
                    fh0 fh0Var = lf9Var.a;
                    if (lf9.k(fh0Var)) {
                        if (ux9Var != fh0Var.r) {
                            lf9Var.a(fh0Var, ld3Var);
                        } else if (z6) {
                            fh0Var.D(j2, z5, true);
                        }
                    }
                    fh0 fh0Var2 = lf9Var.c;
                    if (fh0Var2 != null && lf9.k(fh0Var2)) {
                        if (ux9Var != fh0Var2.r) {
                            lf9Var.a(fh0Var2, ld3Var);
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
                a0(cx6Var3);
            } else {
                i = 4;
                ex6Var2.s(cx6Var2);
                if (cx6Var2.e) {
                    long max = Math.max(cx6Var2.g.b, this.n0 - cx6Var2.p);
                    if (this.P) {
                        int i5 = 0;
                        while (true) {
                            lf9[] lf9VarArr2 = this.a;
                            if (i5 < lf9VarArr2.length) {
                                if (this.H.k[i5] == cx6Var2 && lf9VarArr2[i5].h(cx6Var2)) {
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
                    cx6Var2.a(j, max, false, new boolean[cx6Var2.j.length]);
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
        exb exbVar;
        exb exbVar2;
        y27 y27Var;
        z6c z6cVar;
        i7c i7cVar;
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
            } catch (RuntimeException | k74 e) {
                bld.d("ExoPlayerImplInternal", "Disable failed.", e);
            }
        }
        this.u0 = -9223372036854775807L;
        if (z) {
            for (lf9 lf9Var : this.a) {
                try {
                    lf9Var.n();
                } catch (RuntimeException e2) {
                    bld.d("ExoPlayerImplInternal", "Reset failed.", e2);
                }
            }
        }
        this.l0 = 0;
        dk8 dk8Var = this.Y;
        y27 y27Var2 = dk8Var.b;
        long j4 = dk8Var.s;
        if (!this.Y.b.c()) {
            dk8 dk8Var2 = this.Y;
            bxb bxbVar = this.w;
            y27 y27Var3 = dk8Var2.b;
            exb exbVar3 = dk8Var2.a;
            if (!exbVar3.p() && !exbVar3.g(y27Var3.a, bxbVar).f) {
                j = this.Y.s;
                if (z2) {
                    j2 = j4;
                    j3 = j;
                    z5 = false;
                } else {
                    this.m0 = null;
                    Pair l = l(this.Y.a);
                    y27Var2 = (y27) l.first;
                    long longValue = ((Long) l.second).longValue();
                    z5 = y27Var2.equals(this.Y.b) ? false : true;
                    j2 = longValue;
                    j3 = -9223372036854775807L;
                }
                this.H.b();
                this.f0 = false;
                exbVar = this.Y.a;
                if (z3 || !(exbVar instanceof hl8)) {
                    exbVar2 = exbVar;
                } else {
                    hl8 hl8Var = (hl8) exbVar;
                    qpa qpaVar = this.I.k;
                    exb[] exbVarArr = hl8Var.k;
                    exb[] exbVarArr2 = new exb[exbVarArr.length];
                    for (int i2 = 0; i2 < exbVarArr.length; i2++) {
                        exbVarArr2[i2] = new gl8(exbVarArr[i2]);
                    }
                    exbVar2 = new hl8(exbVarArr2, hl8Var.l, qpaVar);
                    if (y27Var2.b != -1) {
                        exbVar2.g(y27Var2.a, this.w);
                        int i3 = this.w.c;
                        dxb dxbVar = this.s;
                        exbVar2.m(i3, dxbVar, 0L);
                        if (dxbVar.a()) {
                            y27Var = new y27(y27Var2.d, y27Var2.a);
                            dk8 dk8Var3 = this.Y;
                            int i4 = dk8Var3.e;
                            k74 k74Var = z4 ? null : dk8Var3.f;
                            if (z5) {
                                z6cVar = z6c.d;
                                i7cVar = this.e;
                                mr5 mr5Var = or5.b;
                                list = de9.e;
                            } else {
                                z6cVar = dk8Var3.h;
                                i7cVar = dk8Var3.i;
                                list = dk8Var3.j;
                            }
                            this.Y = new dk8(exbVar2, y27Var, j3, j2, i4, k74Var, false, z6cVar, i7cVar, list, y27Var, dk8Var3.l, dk8Var3.m, dk8Var3.n, dk8Var3.o, j2, 0L, j2, 0L, false);
                            if (z3) {
                                ex6 ex6Var = this.H;
                                if (!ex6Var.q.isEmpty()) {
                                    ArrayList arrayList = new ArrayList();
                                    for (int i5 = 0; i5 < ex6Var.q.size(); i5++) {
                                        ((cx6) ex6Var.q.get(i5)).i();
                                    }
                                    ex6Var.q = arrayList;
                                    ex6Var.m = null;
                                    ex6Var.p();
                                }
                                l37 l37Var = this.I;
                                HashMap hashMap = l37Var.g;
                                for (j37 j37Var : hashMap.values()) {
                                    try {
                                        j37Var.a.p(j37Var.b);
                                    } catch (RuntimeException e3) {
                                        bld.d("MediaSourceList", "Failed to release child source.", e3);
                                    }
                                    ch0 ch0Var = j37Var.a;
                                    i37 i37Var = j37Var.c;
                                    ch0Var.s(i37Var);
                                    j37Var.a.r(i37Var);
                                }
                                hashMap.clear();
                                l37Var.h.clear();
                                l37Var.l = false;
                                return;
                            }
                            return;
                        }
                    }
                }
                y27Var = y27Var2;
                dk8 dk8Var32 = this.Y;
                int i42 = dk8Var32.e;
                if (z4) {
                }
                if (z5) {
                }
                this.Y = new dk8(exbVar2, y27Var, j3, j2, i42, k74Var, false, z6cVar, i7cVar, list, y27Var, dk8Var32.l, dk8Var32.m, dk8Var32.n, dk8Var32.o, j2, 0L, j2, 0L, false);
                if (z3) {
                }
            }
        }
        j = this.Y.c;
        if (z2) {
        }
        this.H.b();
        this.f0 = false;
        exbVar = this.Y.a;
        if (z3) {
        }
        exbVar2 = exbVar;
        y27Var = y27Var2;
        dk8 dk8Var322 = this.Y;
        int i422 = dk8Var322.e;
        if (z4) {
        }
        if (z5) {
        }
        this.Y = new dk8(exbVar2, y27Var, j3, j2, i422, k74Var, false, z6cVar, i7cVar, list, y27Var, dk8Var322.l, dk8Var322.m, dk8Var322.n, dk8Var322.o, j2, 0L, j2, 0L, false);
        if (z3) {
        }
    }

    public final void P() {
        cx6 cx6Var = this.H.i;
        this.c0 = cx6Var != null && cx6Var.g.h && this.b0;
    }

    public final void Q(long j, boolean z) {
        cx6 cx6Var = this.H.i;
        long j2 = j + (cx6Var == null ? 1000000000000L : cx6Var.p);
        this.n0 = j2;
        ((cg2) this.y.c).a(j2);
        for (lf9 lf9Var : this.a) {
            long j3 = this.n0;
            fh0 d = lf9Var.d(cx6Var);
            if (d != null) {
                d.D(j3, false, z);
            }
        }
        for (cx6 cx6Var2 = r0.i; cx6Var2 != null; cx6Var2 = cx6Var2.m) {
            for (k84 k84Var : (k84[]) cx6Var2.o.d) {
                if (k84Var != null) {
                    k84Var.s();
                }
            }
        }
    }

    public final void R(exb exbVar, exb exbVar2) {
        if (exbVar.p() && exbVar2.p()) {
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
        for (lf9 lf9Var : this.a) {
            long j3 = this.n0;
            long j4 = this.o0;
            fh0 fh0Var = lf9Var.c;
            fh0 fh0Var2 = lf9Var.a;
            long g = lf9.k(fh0Var2) ? fh0Var2.g(j3, j4) : Long.MAX_VALUE;
            if (fh0Var != null && fh0Var.n != 0) {
                g = Math.min(g, fh0Var.g(j3, j4));
            }
            r2 = Math.min(r2, mhc.i0(g));
        }
        if (this.Y.m()) {
            cx6 cx6Var = this.H.i;
            if ((cx6Var != null ? cx6Var.m : null) != null) {
                if ((mhc.T(r2) * this.Y.o.a) + this.n0 >= r1.e()) {
                    r2 = Math.min(r2, j2);
                }
            }
        }
        this.h.a.sendEmptyMessageAtTime(2, j + r2);
    }

    public final void V(boolean z) {
        y27 y27Var = this.H.i.g.a;
        long X = X(y27Var, this.Y.s, true, false);
        if (X != this.Y.s) {
            dk8 dk8Var = this.Y;
            this.Y = w(y27Var, X, dk8Var.c, dk8Var.d, z, 5);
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
    public final void W(h84 h84Var) {
        y27 u;
        boolean z;
        long j;
        long j2;
        boolean z2;
        y27 y27Var;
        long j3;
        long j4;
        long j5;
        long j6;
        dk8 dk8Var;
        int i;
        long j7;
        int i2;
        long j8;
        y27 y27Var2;
        long j9;
        long X;
        dk8 dk8Var2;
        y27 y27Var3;
        exb exbVar;
        long j10;
        i84 i84Var = this;
        if (i84Var.V) {
            if (i84Var.W != null) {
                i84Var.X++;
                i84Var.Z.a(1);
            }
            i84Var.W = h84Var;
            return;
        }
        i84Var.Z.a(1);
        Pair S = S(i84Var.Y.a, h84Var, true, i84Var.g0, i84Var.h0, i84Var.s, i84Var.w);
        if (S == null) {
            Pair l = i84Var.l(i84Var.Y.a);
            u = (y27) l.first;
            j2 = ((Long) l.second).longValue();
            z = !i84Var.Y.a.p();
            j = -9223372036854775807L;
        } else {
            Object obj = S.first;
            long longValue = ((Long) S.second).longValue();
            long j11 = h84Var.c == -9223372036854775807L ? -9223372036854775807L : longValue;
            ex6 ex6Var = i84Var.H;
            dk8 dk8Var3 = i84Var.Y;
            u = ex6Var.u(dk8Var3, dk8Var3.a, obj, longValue, true, false);
            if (u.c()) {
                i84Var.Y.a.g(u.a, i84Var.w);
                if (i84Var.w.e(u.b) == u.c) {
                    i84Var.w.getClass();
                    da daVar = da.c;
                }
                i84Var.w.getClass();
                da.c.a(u.b).getClass();
                z = true;
                j = Math.max(j11, 0L);
                j2 = 0;
            } else {
                z = h84Var.c == -9223372036854775807L;
                j = j11;
                j2 = longValue;
            }
        }
        try {
            try {
                if (i84Var.Y.a.p()) {
                    i84Var.m0 = h84Var;
                } else {
                    dk8 dk8Var4 = i84Var.Y;
                    if (S == null) {
                        if (dk8Var4.e != 1) {
                            i84Var.o0(4);
                        }
                        i84Var.O(false, true, false, true);
                    } else {
                        try {
                            if (u.equals(dk8Var4.b)) {
                                try {
                                    cx6 cx6Var = i84Var.H.i;
                                    if (cx6Var == null || !cx6Var.e || j2 == 0) {
                                        j6 = j2;
                                    } else {
                                        oo6 oo6Var = cx6Var.a;
                                        long j12 = i84Var.s.l;
                                        if (i84Var.U && j12 != -9223372036854775807L) {
                                            i84Var.T.getClass();
                                        }
                                        j6 = oo6Var.h(j2, i84Var.S);
                                    }
                                    if (mhc.i0(j6) == mhc.i0(i84Var.Y.s) && ((i = (dk8Var = i84Var.Y).e) == 2 || i == 3)) {
                                        j7 = dk8Var.s;
                                        i2 = 2;
                                        j8 = j7;
                                        z2 = z;
                                        y27Var2 = u;
                                        j9 = j;
                                        i84Var.Y = i84Var.w(y27Var2, j7, j9, j8, z2, i2);
                                    }
                                    z2 = z;
                                    y27Var = u;
                                    j5 = j;
                                } catch (Throwable th) {
                                    th = th;
                                    z2 = z;
                                    y27Var = u;
                                    j5 = j;
                                    j3 = j5;
                                    j4 = j2;
                                    i84Var.Y = i84Var.w(y27Var, j4, j3, j4, z2, 2);
                                    throw th;
                                }
                            } else {
                                z2 = z;
                                y27Var = u;
                                j5 = j;
                                j6 = j2;
                            }
                            i84Var.C0(exbVar, y27Var3, exbVar, dk8Var2.b, j10, true);
                            y27Var2 = y27Var3;
                            j9 = j10;
                            j7 = X;
                            i2 = 2;
                            j8 = j7;
                            i84Var = this;
                            i84Var.Y = i84Var.w(y27Var2, j7, j9, j8, z2, i2);
                        } catch (Throwable th2) {
                            th = th2;
                            y27Var = y27Var3;
                            j3 = j10;
                            j4 = X;
                            i84Var.Y = i84Var.w(y27Var, j4, j3, j4, z2, 2);
                            throw th;
                        }
                        X = i84Var.X(y27Var, j6, i84Var.y(), i84Var.Y.e == 4);
                        z2 |= j2 != X;
                        dk8Var2 = i84Var.Y;
                        y27Var3 = y27Var;
                        exbVar = dk8Var2.a;
                        j10 = j5;
                    }
                }
                z2 = z;
                y27Var2 = u;
                j7 = j2;
                j9 = j;
                i2 = 2;
                j8 = j7;
                i84Var = this;
                i84Var.Y = i84Var.w(y27Var2, j7, j9, j8, z2, i2);
            } catch (Throwable th3) {
                th = th3;
                z2 = z;
                y27Var = u;
                j4 = j2;
                j3 = j;
            }
        } catch (Throwable th4) {
            th = th4;
            z2 = z;
            y27Var = u;
            j3 = j;
        }
    }

    public final long X(y27 y27Var, long j, boolean z, boolean z2) {
        ex6 ex6Var;
        byte b;
        w0();
        boolean z3 = true;
        D0(false, true);
        if (z2 || this.Y.e == 3) {
            o0(2);
        }
        cx6 cx6Var = this.H.i;
        cx6 cx6Var2 = cx6Var;
        while (cx6Var2 != null && !y27Var.equals(cx6Var2.g.a)) {
            cx6Var2 = cx6Var2.m;
        }
        if (z || cx6Var != cx6Var2 || (cx6Var2 != null && cx6Var2.p + j < 0)) {
            for (int i = 0; i < this.a.length; i++) {
                g(i);
            }
            this.u0 = -9223372036854775807L;
            if (cx6Var2 != null) {
                while (true) {
                    ex6Var = this.H;
                    if (ex6Var.i == cx6Var2) {
                        break;
                    }
                    ex6Var.a();
                }
                ex6Var.s(cx6Var2);
                cx6Var2.p = 1000000000000L;
                y1f.p(!y());
                j(this.H.d().e(), new boolean[this.a.length]);
                a0(cx6Var2);
            }
        }
        f();
        if (this.U) {
            for (lf9 lf9Var : this.a) {
                if (lf9Var.j() && ((b = lf9Var.a.b) == 2 || b == 4)) {
                    this.V = true;
                    break;
                }
            }
        }
        ex6 ex6Var2 = this.H;
        if (cx6Var2 != null) {
            ex6Var2.s(cx6Var2);
            if (!cx6Var2.e) {
                cx6Var2.g = cx6Var2.g.b(j, -9223372036854775807L);
            } else if (cx6Var2.f) {
                if (this.U) {
                    this.T.getClass();
                    if (!this.Y.a.p() && cx6Var2.g.a.equals(this.Y.b)) {
                        long j2 = cx6Var2.p + j;
                        boolean z4 = true;
                        for (lf9 lf9Var2 : this.a) {
                            if (lf9Var2.j()) {
                                fh0 d = lf9Var2.d(cx6Var2);
                                z4 &= d != null && d.I(j2);
                            }
                        }
                        if (z4) {
                            oo6 oo6Var = cx6Var2.a;
                            long j3 = this.Y.s;
                            v3a v3aVar = v3a.e;
                            if (oo6Var.h(j3, v3aVar) == cx6Var2.a.h(j, v3aVar)) {
                                z3 = false;
                            }
                        }
                    }
                }
                j = cx6Var2.a.k(j);
                cx6Var2.a.l(j - this.x);
            }
            Q(j, z3);
            C();
        } else {
            ex6Var2.b();
            Q(j, true);
        }
        s(false);
        this.h.h(2);
        return j;
    }

    public final void Y(cl8 cl8Var) {
        cl8Var.getClass();
        amb ambVar = this.h;
        if (cl8Var.e != this.r) {
            ambVar.c(15, cl8Var).b();
            return;
        }
        synchronized (cl8Var) {
        }
        try {
            cl8Var.a.d(cl8Var.c, cl8Var.d);
            cl8Var.a(true);
            int i = this.Y.e;
            if (i == 3 || i == 2) {
                ambVar.h(2);
            }
        } catch (Throwable th) {
            cl8Var.a(true);
            throw th;
        }
    }

    public final void Z(cl8 cl8Var) {
        Looper looper = cl8Var.e;
        if (looper.getThread().isAlive()) {
            this.F.a(looper, null).e(new zw3(this, cl8Var));
        } else {
            bld.f("TAG", "Trying to send message on a dead thread.");
            cl8Var.a(false);
        }
    }

    @Override // ax6
    public final void a(bx6 bx6Var) {
        this.h.c(8, bx6Var).b();
    }

    public final void a0(cx6 cx6Var) {
        for (int i = 0; i < this.a.length; i++) {
            cx6Var.h[i] = true;
        }
    }

    @Override // zjc
    public final void b(long j, long j2, jq4 jq4Var, MediaFormat mediaFormat) {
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
        mta mtaVar;
        i84 i84Var;
        se3 se3Var = this.d;
        if (!se3Var.j.equals(a00Var)) {
            se3Var.j = a00Var;
            if (se3Var.g.A0 && Build.VERSION.SDK_INT >= 32 && (mtaVar = se3Var.i) != null && mtaVar.b && (i84Var = se3Var.a) != null) {
                i84Var.h.c(10, null).b();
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
                        bld.f("AudioFocusManager", "Specify a proper usage in the audio attributes for audio focus handling. Using AUDIOFOCUS_GAIN by default.");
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
                y1f.e("Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.", b != 1 || b == 0);
            }
            b = 0;
            n00Var.f = b;
            y1f.e("Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.", b != 1 || b == 0);
        }
        dk8 dk8Var = this.Y;
        boolean z2 = dk8Var.l;
        A0(n00Var.c(dk8Var.e, z2), dk8Var.n, dk8Var.m, z2);
    }

    public final void c(d84 d84Var, int i) {
        this.Z.a(1);
        l37 l37Var = this.I;
        if (i == -1) {
            i = l37Var.c.size();
        }
        t(l37Var.a(i, d84Var.a, d84Var.b), false);
    }

    public final void c0(int i) {
        for (lf9 lf9Var : this.a) {
            fh0 fh0Var = lf9Var.a;
            byte b = fh0Var.b;
            if (b == 1 || b == 2) {
                fh0Var.d(10, Integer.valueOf(i));
                fh0 fh0Var2 = lf9Var.c;
                if (fh0Var2 != null) {
                    fh0Var2.d(10, Integer.valueOf(i));
                }
            }
        }
    }

    public final void d() {
        for (lf9 lf9Var : this.a) {
            zz9 zz9Var = this.U ? this.T : null;
            lf9Var.a.d(18, zz9Var);
            fh0 fh0Var = lf9Var.c;
            if (fh0Var != null) {
                fh0Var.d(18, zz9Var);
            }
        }
    }

    public final void d0(boolean z, rs2 rs2Var) {
        if (this.i0 != z) {
            this.i0 = z;
            if (!z) {
                for (lf9 lf9Var : this.a) {
                    lf9Var.n();
                }
            }
        }
        if (rs2Var != null) {
            rs2Var.e();
        }
    }

    public final boolean e() {
        if (this.P) {
            for (lf9 lf9Var : this.a) {
                if (lf9Var.g()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void e0(b84 b84Var) {
        for (lf9 lf9Var : this.a) {
            fh0 fh0Var = lf9Var.a;
            if (fh0Var.b == 4) {
                fh0Var.d(23, b84Var);
                fh0 fh0Var2 = lf9Var.c;
                if (fh0Var2 != null) {
                    fh0Var2.d(23, b84Var);
                }
            }
        }
    }

    public final void f() {
        fh0 fh0Var;
        if (this.P && e()) {
            for (lf9 lf9Var : this.a) {
                int c = lf9Var.c();
                ld3 ld3Var = this.y;
                if (lf9Var.g()) {
                    byte b = lf9Var.d;
                    byte b2 = 1;
                    boolean z = b == 5 || b == 2;
                    if (b != 5 && b != 3) {
                        b2 = 0;
                    }
                    if (z) {
                        try {
                            fh0Var = lf9Var.a;
                        } catch (RuntimeException e) {
                            bld.d("RendererHolder", "Disable prewarming failed.", e);
                        }
                    } else {
                        fh0Var = lf9Var.c;
                        fh0Var.getClass();
                    }
                    lf9Var.a(fh0Var, ld3Var);
                    try {
                        lf9Var.l(z);
                    } catch (RuntimeException e2) {
                        bld.d("RendererHolder", "Reset prewarming failed.", e2);
                    }
                    lf9Var.d = b2;
                }
                this.l0 -= c - lf9Var.c();
            }
            this.u0 = -9223372036854775807L;
        }
    }

    public final void f0(d84 d84Var) {
        this.Z.a(1);
        int i = d84Var.c;
        qpa qpaVar = d84Var.b;
        ArrayList arrayList = d84Var.a;
        if (i != -1) {
            this.m0 = new h84(new hl8(arrayList, qpaVar), d84Var.c, d84Var.d);
        }
        l37 l37Var = this.I;
        ArrayList arrayList2 = l37Var.c;
        l37Var.f(0, arrayList2.size());
        t(l37Var.a(arrayList2.size(), arrayList, qpaVar), false);
    }

    public final void g(int i) {
        lf9[] lf9VarArr = this.a;
        int c = lf9VarArr[i].c();
        lf9 lf9Var = lf9VarArr[i];
        fh0 fh0Var = lf9Var.a;
        ld3 ld3Var = this.y;
        lf9Var.a(fh0Var, ld3Var);
        fh0 fh0Var2 = lf9Var.c;
        if (fh0Var2 != null) {
            byte b = lf9Var.d;
            boolean z = true;
            if (b != 5 && b != 1 && b != 3) {
                z = false;
            }
            lf9Var.a(fh0Var2, ld3Var);
            lf9Var.l(false);
            if (z) {
                fh0 fh0Var3 = lf9Var.a;
                fh0Var2.getClass();
                fh0Var2.d(17, fh0Var3);
            }
        }
        lf9Var.d = (byte) 0;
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
        dk8 dk8Var;
        long j3;
        boolean z4;
        boolean z5;
        long j4;
        boolean z6;
        boolean z7;
        dk8 dk8Var2;
        int i2;
        byte b;
        long j5;
        dx6 e;
        cx6 cx6Var;
        long j6;
        int i3;
        cx6 d;
        cx6 d2;
        byte b2;
        lf9[] lf9VarArr;
        ex6 ex6Var;
        boolean z8;
        cx6 cx6Var2;
        cx6 cx6Var3;
        int i4;
        cx6 a;
        boolean z9;
        byte b3;
        int i5;
        int i6;
        int i7;
        boolean z10;
        cx6[] cx6VarArr;
        byte b4;
        cx6 cx6Var4;
        byte b5;
        byte b6;
        cx6 c;
        cx6 cx6Var5;
        boolean z11;
        i7c i7cVar;
        long j7;
        boolean z12;
        this.F.getClass();
        long uptimeMillis = SystemClock.uptimeMillis();
        this.h.g(2);
        dk8 dk8Var3 = this.Y;
        int i8 = dk8Var3.e;
        if (i8 == 1 || i8 == 4) {
            return;
        }
        int i9 = 0;
        if (dk8Var3.a.p() || !this.I.l) {
            j = uptimeMillis;
            i = 5;
        } else {
            this.H.r(this.n0);
            ex6 ex6Var2 = this.H;
            cx6 cx6Var6 = ex6Var2.l;
            if (cx6Var6 == null || (!cx6Var6.g.i && cx6Var6.g() && ex6Var2.l.g.e != -9223372036854775807L && ex6Var2.n < 100)) {
                ex6 ex6Var3 = this.H;
                long j8 = this.n0;
                dk8 dk8Var4 = this.Y;
                j5 = -9223372036854775807L;
                cx6 cx6Var7 = ex6Var3.l;
                if (cx6Var7 == null) {
                    j = uptimeMillis;
                    e = ex6Var3.h(dk8Var4.a, dk8Var4.b, dk8Var4.c, dk8Var4.s, -9223372036854775807L);
                } else {
                    j = uptimeMillis;
                    e = ex6Var3.e(dk8Var4.a, cx6Var7, j8);
                }
                if (e != null) {
                    ex6 ex6Var4 = this.H;
                    cx6 cx6Var8 = ex6Var4.l;
                    long j9 = cx6Var8 == null ? 1000000000000L : (cx6Var8.p + cx6Var8.g.e) - e.b;
                    int i10 = 0;
                    while (true) {
                        if (i10 >= ex6Var4.q.size()) {
                            cx6Var = null;
                            break;
                        }
                        dx6 dx6Var = ((cx6) ex6Var4.q.get(i10)).g;
                        long j10 = dx6Var.e;
                        long j11 = e.e;
                        if ((j10 == -9223372036854775807L || j10 == j11) && dx6Var.b == e.b && dx6Var.a.equals(e.a)) {
                            cx6Var = (cx6) ex6Var4.q.remove(i10);
                            break;
                        }
                        i10++;
                    }
                    if (cx6Var == null) {
                        i84 i84Var = (i84) ex6Var4.e.b;
                        fh0[] fh0VarArr = i84Var.b;
                        se3 se3Var = i84Var.d;
                        kd3 kd3Var = i84Var.f;
                        yk8 yk8Var = i84Var.L;
                        kd3Var.getClass();
                        u07 u07Var = new u07(kd3Var, yk8Var);
                        l37 l37Var = i84Var.I;
                        i7c i7cVar2 = i84Var.e;
                        i84Var.t0.getClass();
                        cx6Var = new cx6(fh0VarArr, j9, se3Var, u07Var, l37Var, e, i7cVar2);
                    } else {
                        cx6Var.g = e;
                        cx6Var.p = j9;
                    }
                    cx6 cx6Var9 = ex6Var4.l;
                    if (cx6Var9 == null) {
                        ex6Var4.i = cx6Var;
                        Arrays.fill(ex6Var4.j, cx6Var);
                        Arrays.fill(ex6Var4.k, cx6Var);
                    } else if (cx6Var != cx6Var9.m) {
                        cx6Var9.b();
                        cx6Var9.m = cx6Var;
                        cx6Var9.c();
                    }
                    ex6Var4.o = null;
                    ex6Var4.l = cx6Var;
                    ex6Var4.n++;
                    ex6Var4.q();
                    if (!cx6Var.d) {
                        long j12 = e.b;
                        cx6Var.d = true;
                        cx6Var.a.o(this, j12);
                    } else if (cx6Var.e) {
                        this.h.c(8, cx6Var.a).b();
                    }
                    if (this.H.i == cx6Var) {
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
            ex6 ex6Var5 = this.H;
            long j13 = 10000000;
            if (!this.c0 && this.P && !this.v0 && !e() && (c = ex6Var5.c()) != null && c == ex6Var5.d() && (cx6Var5 = c.m) != null && (z11 = cx6Var5.e)) {
                y1f.p(z11);
                if (((long) ((cx6Var5.e() - this.n0) / this.y.i().a)) > 10000000) {
                    j6 = 10000000;
                    i3 = 0;
                } else {
                    int i11 = 0;
                    while (true) {
                        cx6[] cx6VarArr2 = ex6Var5.k;
                        if (i11 >= cx6VarArr2.length) {
                            break;
                        }
                        cx6 cx6Var10 = cx6VarArr2[i11];
                        cx6Var10.getClass();
                        cx6VarArr2[i11] = cx6Var10.m;
                        ex6Var5.q();
                        i11++;
                    }
                    lf9[] lf9VarArr2 = this.a;
                    i9 = 0;
                    cx6 c2 = ex6Var5.c();
                    if (c2 != null) {
                        i7c i7cVar3 = c2.o;
                        boolean z13 = false;
                        while (i9 < lf9VarArr2.length) {
                            if (i7cVar3.q(i9)) {
                                lf9 lf9Var = lf9VarArr2[i9];
                                if (lf9Var.c == null || lf9Var.g()) {
                                    i7cVar = i7cVar3;
                                    j7 = j13;
                                    z12 = false;
                                } else {
                                    lf9 lf9Var2 = lf9VarArr2[i9];
                                    y1f.p(!lf9Var2.g());
                                    if (lf9.k(lf9Var2.a)) {
                                        lf9Var2.d = (byte) 4;
                                    } else {
                                        fh0 fh0Var = lf9Var2.c;
                                        if (fh0Var != null && fh0Var.n != 0) {
                                            lf9Var2.d = (byte) 5;
                                        } else if (lf9Var2.d == 0) {
                                            lf9Var2.d = (byte) 2;
                                        } else {
                                            lf9Var2.d = (byte) 3;
                                        }
                                    }
                                    i7cVar = i7cVar3;
                                    j7 = j13;
                                    z12 = false;
                                    i(c2, i9, false, c2.e());
                                }
                            } else {
                                i7cVar = i7cVar3;
                                j7 = j13;
                                z12 = z13;
                            }
                            i9++;
                            z13 = z12;
                            i7cVar3 = i7cVar;
                            j13 = j7;
                        }
                        j6 = j13;
                        boolean z14 = z13;
                        i3 = z14;
                        if (e()) {
                            this.u0 = c2.a.n();
                            i3 = z14;
                            if (!c2.g()) {
                                ex6Var5.s(c2);
                                s(z14);
                                C();
                                i3 = z14;
                            }
                        }
                    }
                }
                boolean z15 = this.P;
                lf9[] lf9VarArr3 = this.a;
                ex6 ex6Var6 = this.H;
                d = ex6Var6.d();
                if (d != null) {
                    if (d.m != null && !this.c0) {
                        cx6 d3 = ex6Var6.d();
                        if (d3.e) {
                            lf9[] lf9VarArr4 = this.a;
                            int length = lf9VarArr4.length;
                            int i12 = i3;
                            while (true) {
                                if (i12 < length) {
                                    lf9 lf9Var3 = lf9VarArr4[i12];
                                    if (!lf9Var3.e(d3, lf9Var3.a) || !lf9Var3.e(d3, lf9Var3.c)) {
                                        break;
                                    } else {
                                        i12++;
                                    }
                                } else if (!e() || ex6Var6.c() != ex6Var6.d()) {
                                    cx6 cx6Var11 = d.m;
                                    if (cx6Var11.e || this.n0 >= cx6Var11.e()) {
                                        boolean z16 = d.m.e;
                                        if (z16) {
                                            y1f.p(z16);
                                        }
                                        i7c i7cVar4 = d.o;
                                        int i13 = i3;
                                        while (true) {
                                            cx6VarArr = ex6Var6.j;
                                            if (i13 >= cx6VarArr.length) {
                                                break;
                                            }
                                            cx6[] cx6VarArr3 = ex6Var6.k;
                                            cx6 cx6Var12 = cx6VarArr3[i13];
                                            cx6 cx6Var13 = cx6VarArr[i13];
                                            if (cx6Var12 == cx6Var13) {
                                                cx6Var13.getClass();
                                                cx6VarArr3[i13] = cx6Var13.m;
                                            }
                                            cx6 cx6Var14 = cx6VarArr[i13];
                                            cx6Var14.getClass();
                                            cx6VarArr[i13] = cx6Var14.m;
                                            ex6Var6.q();
                                            cx6VarArr[i13].getClass();
                                            i13++;
                                        }
                                        cx6 cx6Var15 = cx6VarArr[i3];
                                        cx6Var15.getClass();
                                        i7c i7cVar5 = cx6Var15.o;
                                        exb exbVar = this.Y.a;
                                        long j14 = j5;
                                        C0(exbVar, cx6Var15.g.a, exbVar, d.g.a, -9223372036854775807L, false);
                                        if (cx6Var15.e && ((z15 && this.u0 != j14) || cx6Var15.a.n() != j14)) {
                                            this.u0 = j14;
                                            boolean z17 = z15 && !this.v0;
                                            if (z17) {
                                                int i14 = 0;
                                                while (true) {
                                                    if (i14 >= lf9VarArr3.length) {
                                                        break;
                                                    }
                                                    boolean q = i7cVar5.q(i14);
                                                    k84[] k84VarArr = (k84[]) i7cVar5.d;
                                                    if (q && lf9VarArr3[i14].a.b != -2 && !pj7.a(k84VarArr[i14].n().t, k84VarArr[i14].n().l) && !lf9VarArr3[i14].g()) {
                                                        z17 = false;
                                                        break;
                                                    }
                                                    i14++;
                                                }
                                            }
                                            if (!z17) {
                                                long e2 = cx6Var15.e();
                                                int length2 = lf9VarArr3.length;
                                                int i15 = 0;
                                                while (i15 < length2) {
                                                    lf9 lf9Var4 = lf9VarArr3[i15];
                                                    fh0 fh0Var2 = lf9Var4.c;
                                                    fh0 fh0Var3 = lf9Var4.a;
                                                    if (lf9.k(fh0Var3) && (b6 = lf9Var4.d) != 5 && b6 != 2) {
                                                        lf9.o(fh0Var3, e2);
                                                    }
                                                    if (fh0Var2 == null || fh0Var2.n == 0 || (b5 = lf9Var4.d) == 4 || b5 == 3) {
                                                        cx6Var4 = cx6Var15;
                                                    } else {
                                                        cx6Var4 = cx6Var15;
                                                        lf9.o(fh0Var2, e2);
                                                    }
                                                    i15++;
                                                    cx6Var15 = cx6Var4;
                                                }
                                                cx6 cx6Var16 = cx6Var15;
                                                if (!cx6Var16.g()) {
                                                    ex6Var6.s(cx6Var16);
                                                    s(false);
                                                    C();
                                                }
                                            }
                                        }
                                        for (lf9 lf9Var5 : lf9VarArr3) {
                                            long e3 = cx6Var15.e();
                                            fh0 fh0Var4 = lf9Var5.a;
                                            int i16 = lf9Var5.b;
                                            boolean q2 = i7cVar4.q(i16);
                                            boolean q3 = i7cVar5.q(i16);
                                            fh0 fh0Var5 = lf9Var5.c;
                                            if (fh0Var5 == null || (b4 = lf9Var5.d) == 4 || b4 == 3 || (b4 == 0 && lf9.k(fh0Var4))) {
                                                fh0Var5 = fh0Var4;
                                            }
                                            if (q2 && !fh0Var5.E) {
                                                boolean z18 = fh0Var4.b == -2;
                                                kf9 kf9Var = ((kf9[]) i7cVar4.c)[i16];
                                                kf9 kf9Var2 = ((kf9[]) i7cVar5.c)[i16];
                                                if (!q3 || !Objects.equals(kf9Var2, kf9Var) || z18 || lf9Var5.g()) {
                                                    lf9.o(fh0Var5, e3);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else if (d.g.i || this.c0) {
                        for (lf9 lf9Var6 : lf9VarArr3) {
                            if (lf9Var6.i(d)) {
                                fh0 d4 = lf9Var6.d(d);
                                d4.getClass();
                                if (d4.m()) {
                                    long j15 = d.g.e;
                                    long j16 = (j15 == j5 || j15 == Long.MIN_VALUE) ? j5 : j15 + d.p;
                                    fh0 d5 = lf9Var6.d(d);
                                    d5.getClass();
                                    lf9.o(d5, j16);
                                }
                            }
                        }
                    }
                }
                ex6 ex6Var7 = this.H;
                d2 = ex6Var7.d();
                if (d2 != null && ex6Var7.i != d2) {
                    for (i7 = 0; i7 < this.a.length; i7++) {
                        if (!d2.h[i7]) {
                            cx6 d6 = ex6Var7.d();
                            i7c i7cVar6 = d6.o;
                            lf9[] lf9VarArr5 = this.a;
                            boolean z19 = true;
                            for (lf9 lf9Var7 : lf9VarArr5) {
                                int c3 = lf9Var7.c();
                                ld3 ld3Var = this.y;
                                int m = lf9Var7.m(lf9Var7.a, d6, i7cVar6, ld3Var);
                                int m2 = lf9Var7.m(lf9Var7.c, d6, i7cVar6, ld3Var);
                                if (m == 1) {
                                    m = m2;
                                }
                                if ((m & 2) != 0 && (z10 = this.k0) && z10) {
                                    this.k0 = false;
                                    if (this.Y.p) {
                                        this.h.h(2);
                                    }
                                }
                                this.l0 -= c3 - lf9Var7.c();
                                z19 &= (m & 1) != 0;
                            }
                            if (z19) {
                                for (int i17 = 0; i17 < lf9VarArr5.length; i17++) {
                                    if (i7cVar6.q(i17) && !lf9VarArr5[i17].i(d6)) {
                                        i(d6, i17, false, d6.e());
                                    }
                                }
                            }
                            b2 = 3;
                            if (z19) {
                                a0(ex6Var7.d());
                            }
                            lf9VarArr = this.a;
                            ex6Var = this.H;
                            z8 = false;
                            loop9: while (s0() && !this.c0 && (cx6Var2 = ex6Var.i) != null && (cx6Var3 = cx6Var2.m) != null && this.n0 >= cx6Var3.e()) {
                                for (i4 = 0; i4 < this.a.length; i4++) {
                                    if (!cx6Var3.h[i4]) {
                                        break loop9;
                                    }
                                }
                                if (z8) {
                                    E(-1);
                                }
                                this.v0 = false;
                                a = ex6Var.a();
                                a.getClass();
                                if (this.Y.b.a.equals(a.g.a.a)) {
                                    y27 y27Var = this.Y.b;
                                    if (y27Var.b == -1) {
                                        y27 y27Var2 = a.g.a;
                                        if (y27Var2.b == -1 && y27Var.e != y27Var2.e) {
                                            z9 = true;
                                            dx6 dx6Var2 = a.g;
                                            y27 y27Var3 = dx6Var2.a;
                                            boolean z20 = z9;
                                            long j17 = dx6Var2.b;
                                            b3 = b2;
                                            this.Y = w(y27Var3, j17, dx6Var2.d, j17, !z20, 0);
                                            P();
                                            B0();
                                            for (i5 = 0; i5 < lf9VarArr.length; i5++) {
                                                if ((!this.P ? false : this.a[i5].g()) && a == ex6Var.k[i5]) {
                                                    lf9 lf9Var8 = lf9VarArr[i5];
                                                    byte b7 = lf9Var8.d;
                                                    if (b7 == 4 || b7 == 5) {
                                                        boolean z21 = b7 == 5;
                                                        fh0 fh0Var6 = lf9Var8.a;
                                                        fh0 fh0Var7 = lf9Var8.c;
                                                        if (z21) {
                                                            fh0Var7.getClass();
                                                            fh0Var7.d(17, fh0Var6);
                                                        } else {
                                                            fh0Var7.getClass();
                                                            fh0Var6.d(17, fh0Var7);
                                                        }
                                                        lf9Var8.d = lf9Var8.d == 5 ? (byte) 0 : (byte) 1;
                                                    } else if (b7 == 2) {
                                                        lf9Var8.d = (byte) 0;
                                                    } else if (b7 == b3) {
                                                        lf9Var8.d = (byte) 1;
                                                    }
                                                }
                                            }
                                            if (this.Y.e == b3) {
                                                u0();
                                            }
                                            i7c i7cVar7 = ex6Var.i.o;
                                            for (i6 = 0; i6 < lf9VarArr.length; i6++) {
                                                if (i7cVar7.q(i6)) {
                                                    lf9 lf9Var9 = lf9VarArr[i6];
                                                    fh0 fh0Var8 = lf9Var9.c;
                                                    fh0 fh0Var9 = lf9Var9.a;
                                                    if (lf9.k(fh0Var9)) {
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
                                dx6 dx6Var22 = a.g;
                                y27 y27Var32 = dx6Var22.a;
                                boolean z202 = z9;
                                long j172 = dx6Var22.b;
                                b3 = b2;
                                this.Y = w(y27Var32, j172, dx6Var22.d, j172, !z202, 0);
                                P();
                                B0();
                                while (i5 < lf9VarArr.length) {
                                }
                                if (this.Y.e == b3) {
                                }
                                i7c i7cVar72 = ex6Var.i.o;
                                while (i6 < lf9VarArr.length) {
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
                lf9VarArr = this.a;
                ex6Var = this.H;
                z8 = false;
                loop9: while (s0()) {
                    while (i4 < this.a.length) {
                    }
                    if (z8) {
                    }
                    this.v0 = false;
                    a = ex6Var.a();
                    a.getClass();
                    if (this.Y.b.a.equals(a.g.a.a)) {
                    }
                    z9 = false;
                    dx6 dx6Var222 = a.g;
                    y27 y27Var322 = dx6Var222.a;
                    boolean z2022 = z9;
                    long j1722 = dx6Var222.b;
                    b3 = b2;
                    this.Y = w(y27Var322, j1722, dx6Var222.d, j1722, !z2022, 0);
                    P();
                    B0();
                    while (i5 < lf9VarArr.length) {
                    }
                    if (this.Y.e == b3) {
                    }
                    i7c i7cVar722 = ex6Var.i.o;
                    while (i6 < lf9VarArr.length) {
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
            lf9[] lf9VarArr32 = this.a;
            ex6 ex6Var62 = this.H;
            d = ex6Var62.d();
            if (d != null) {
            }
            ex6 ex6Var72 = this.H;
            d2 = ex6Var72.d();
            if (d2 != null) {
                while (i7 < this.a.length) {
                }
            }
            b2 = 3;
            lf9VarArr = this.a;
            ex6Var = this.H;
            z8 = false;
            loop9: while (s0()) {
            }
            i = 5;
            this.t0.getClass();
        }
        cx6 cx6Var17 = this.H.i;
        long j18 = j;
        if (cx6Var17 == null) {
            U(j18);
            return;
        }
        Trace.beginSection("doSomeWork");
        B0();
        if (cx6Var17.e) {
            this.F.getClass();
            this.o0 = mhc.T(SystemClock.elapsedRealtime());
            cx6Var17.a.l(this.Y.s - this.x);
            int i18 = 0;
            boolean z22 = false;
            z = true;
            z2 = true;
            while (true) {
                lf9[] lf9VarArr6 = this.a;
                if (i18 >= lf9VarArr6.length) {
                    break;
                }
                lf9 lf9Var10 = lf9VarArr6[i18];
                if (lf9Var10.c() == 0) {
                    G(i18, false);
                } else {
                    long j19 = this.n0;
                    long j20 = this.o0;
                    fh0 fh0Var10 = lf9Var10.c;
                    fh0 fh0Var11 = lf9Var10.a;
                    if (lf9.k(fh0Var11)) {
                        fh0Var11.B(j19, j20);
                    }
                    if (fh0Var10 != null && fh0Var10.n != 0) {
                        fh0Var10.B(j19, j20);
                    }
                    boolean z23 = z2 && lf9Var10.f();
                    boolean z24 = (this.V && lf9Var10.j() && ((b = lf9Var10.a.b) == 2 || b == 4) && !lf9Var10.f()) ? true : z22;
                    fh0 d7 = lf9Var10.d(cx6Var17);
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
            cx6Var17.a.j();
            z = true;
            z2 = true;
        }
        long j21 = cx6Var17.g.e;
        if (z2 && cx6Var17.e) {
            j2 = -9223372036854775807L;
            if (j21 == -9223372036854775807L || j21 <= this.Y.s) {
                z3 = true;
                if (z3 && this.c0) {
                    this.c0 = false;
                    int i19 = this.Y.n;
                    this.Z.a(0);
                    A0(this.Q.c(this.Y.e, false), i19, i, false);
                }
                if (z3 || !cx6Var17.g.i) {
                    dk8Var = this.Y;
                    if (dk8Var.e != 2) {
                        ex6 ex6Var8 = this.H;
                        if (this.l0 == 0) {
                            z6 = B();
                            j3 = j2;
                        } else {
                            if (z) {
                                if (dk8Var.g) {
                                    cx6 cx6Var18 = ex6Var8.i;
                                    long j22 = t0(dk8Var.a, cx6Var18.g.a) ? this.J.h : j2;
                                    cx6 cx6Var19 = ex6Var8.l;
                                    boolean z26 = cx6Var19.g() && cx6Var19.g.i;
                                    boolean z27 = cx6Var19.g.a.c() && !cx6Var19.e;
                                    if (!z26 && !z27) {
                                        long n = n(cx6Var19.d());
                                        kd3 kd3Var2 = this.f;
                                        yk8 yk8Var2 = this.L;
                                        exb exbVar2 = this.Y.a;
                                        y27 y27Var4 = cx6Var18.g.a;
                                        float f = this.y.i().a;
                                        j3 = j2;
                                        boolean z28 = this.Y.l;
                                        boolean z29 = this.d0;
                                        kd3Var2.getClass();
                                        long j23 = j22;
                                        dw6 dw6Var = exbVar2.m(exbVar2.g(y27Var4.a, kd3Var2.b).c, kd3Var2.a, 0L).b.b;
                                        if (dw6Var != null) {
                                            String scheme = dw6Var.a.getScheme();
                                            if (TextUtils.isEmpty(scheme) || kd3.q.contains(scheme)) {
                                                z5 = true;
                                                long H = mhc.H(n, f);
                                                j4 = !z29 ? z5 ? kd3Var2.k : kd3Var2.j : z5 ? kd3Var2.i : kd3Var2.h;
                                                if (j23 != j3) {
                                                    j4 = Math.min(j23 / 2, j4);
                                                }
                                                if (j4 > 0 && H < j4) {
                                                    if (!(!z5 ? kd3Var2.l : false)) {
                                                        int b8 = kd3Var2.b(yk8Var2);
                                                        jd3 jd3Var = (jd3) kd3Var2.o.get(yk8Var2);
                                                        jd3Var.getClass();
                                                    }
                                                }
                                                z6 = true;
                                            }
                                        }
                                        z5 = false;
                                        long H2 = mhc.H(n, f);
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
                                        lf9[] lf9VarArr7 = this.a;
                                        if (i20 >= lf9VarArr7.length) {
                                            break;
                                        }
                                        if (lf9VarArr7[i20].i(cx6Var17)) {
                                            F(i20);
                                        }
                                        i20++;
                                    }
                                    dk8 dk8Var5 = this.Y;
                                    if (!dk8Var5.g && dk8Var5.r < 500000 && x(this.H.l) && s0()) {
                                        long j24 = this.s0;
                                        ylb ylbVar = this.F;
                                        if (j24 == -9223372036854775807L) {
                                            ylbVar.getClass();
                                            this.s0 = SystemClock.elapsedRealtime();
                                        } else {
                                            ylbVar.getClass();
                                            if (SystemClock.elapsedRealtime() - this.s0 >= 4000) {
                                                throw new cjb(0, 4000);
                                            }
                                        }
                                        boolean z30 = (s0() || this.Y.e != 3) ? false : z4;
                                        z7 = (!this.k0 && this.j0 && z30) ? z4 : false;
                                        dk8Var2 = this.Y;
                                        if (dk8Var2.p != z7) {
                                            dk8Var2 = dk8Var2.i(z7);
                                            this.Y = dk8Var2;
                                        }
                                        this.j0 = false;
                                        if (!z7 && (i2 = dk8Var2.e) != 4 && (z30 || i2 == 2 || (i2 == 3 && this.l0 != 0))) {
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
                                dk8Var2 = this.Y;
                                if (dk8Var2.p != z7) {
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
                            for (cx6 cx6Var20 = this.H.i; cx6Var20 != null; cx6Var20 = cx6Var20.m) {
                                for (k84 k84Var : (k84[]) cx6Var20.o.d) {
                                    if (k84Var != null) {
                                        k84Var.t();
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
                    dk8Var2 = this.Y;
                    if (dk8Var2.p != z7) {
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
                dk8Var2 = this.Y;
                if (dk8Var2.p != z7) {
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
        dk8Var = this.Y;
        if (dk8Var.e != 2) {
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
        dk8Var2 = this.Y;
        if (dk8Var2.p != z7) {
        }
        this.j0 = false;
        if (!z7) {
        }
        Trace.endSection();
    }

    public final void h0(ek8 ek8Var) {
        this.h.g(16);
        ld3 ld3Var = this.y;
        ld3Var.c(ek8Var);
        ek8 i = ld3Var.i();
        v(i, i.a, true, true);
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i;
        amb ambVar;
        int i2;
        cx6 cx6Var;
        y27 y27Var;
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
                    W((h84) message.obj);
                    break;
                case 4:
                    h0((ek8) message.obj);
                    break;
                case 5:
                    this.S = (v3a) message.obj;
                    break;
                case 6:
                    v0(false, true);
                    break;
                case 7:
                    K((rs2) message.obj);
                    return true;
                case 8:
                    u((bx6) message.obj);
                    break;
                case 9:
                    q((bx6) message.obj);
                    break;
                case 10:
                    this.d.i((h7c) message.obj);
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
                    Y((cl8) message.obj);
                    break;
                case 15:
                    Z((cl8) message.obj);
                    break;
                case 16:
                    ek8 ek8Var = (ek8) message.obj;
                    v(ek8Var, ek8Var.a, true, false);
                    break;
                case 17:
                    f0((d84) message.obj);
                    break;
                case 18:
                    c((d84) message.obj, message.arg1);
                    break;
                case 19:
                    I((e84) message.obj);
                    break;
                case 20:
                    M(message.arg1, message.arg2, (qpa) message.obj);
                    break;
                case 21:
                    n0((qpa) message.obj);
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
                    i0((m74) message.obj);
                    break;
                case 29:
                    J();
                    break;
                case or7.S /* 30 */:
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
                    p0((zjc) message.obj);
                    break;
                case 36:
                    k0(((Boolean) message.obj).booleanValue());
                    break;
                case 37:
                    this.V = false;
                    h84 h84Var = this.W;
                    if (h84Var != null) {
                        W(h84Var);
                        this.W = null;
                        break;
                    }
                    break;
                case 38:
                    l0((zz9) message.obj);
                    break;
                case 39:
                    e0((b84) message.obj);
                    break;
                case 40:
                    c0(message.arg1);
                    break;
                default:
                    return false;
            }
        } catch (RuntimeException e) {
            k74 k74Var = new k74(2, e, ((e instanceof IllegalStateException) || (e instanceof IllegalArgumentException)) ? 1004 : 1000);
            bld.d("ExoPlayerImplInternal", "Playback error", k74Var);
            v0(true, false);
            this.Y = this.Y.f(k74Var);
        } catch (k74 e2) {
            e = e2;
            byte b = e.d;
            ex6 ex6Var = this.H;
            if (b == 1 && e.r == null) {
                lf9 lf9Var = this.a[e.f];
                cx6 cx6Var2 = ex6Var.i;
                while (true) {
                    if (cx6Var2 == null) {
                        cx6Var2 = ex6Var.d();
                        break;
                    }
                    if (lf9Var.i(cx6Var2)) {
                        break;
                    }
                    cx6Var2 = cx6Var2.m;
                }
                if (cx6Var2 != null) {
                    e = e.a(cx6Var2.g.a);
                }
            }
            int i4 = e.f;
            byte b2 = e.d;
            amb ambVar2 = this.h;
            if (b2 == 1 && (y27Var = e.r) != null && A(i4, y27Var)) {
                this.v0 = true;
                f();
                cx6 k = ex6Var.k(i4);
                cx6 cx6Var3 = ex6Var.i;
                if (cx6Var3 != k) {
                    while (cx6Var3 != null) {
                        cx6 cx6Var4 = cx6Var3.m;
                        if (cx6Var4 == k) {
                            break;
                        }
                        cx6Var3 = cx6Var4;
                    }
                }
                ex6Var.s(cx6Var3);
                if (this.Y.e != 4) {
                    C();
                    ambVar2.h(2);
                }
            } else {
                k74 k74Var2 = this.r0;
                if (k74Var2 != null) {
                    k74Var2.addSuppressed(e);
                    e = this.r0;
                }
                if (e.d != 1 || ex6Var.i == ex6Var.f()) {
                    ambVar = ambVar2;
                } else {
                    cx6 cx6Var5 = ex6Var.i;
                    while (true) {
                        if (cx6Var5 == null) {
                            cx6Var5 = ex6Var.d();
                            break;
                        }
                        if (cx6Var5.g.a.equals(e.r)) {
                            break;
                        }
                        cx6Var5 = cx6Var5.m;
                    }
                    while (true) {
                        cx6Var = ex6Var.i;
                        if (cx6Var == cx6Var5) {
                            break;
                        }
                        ex6Var.a();
                    }
                    y1f.k(cx6Var);
                    E(message.what);
                    dx6 dx6Var = cx6Var.g;
                    y27 y27Var2 = dx6Var.a;
                    long j = dx6Var.b;
                    ambVar = ambVar2;
                    this.Y = w(y27Var2, j, dx6Var.d, j, true, 0);
                }
                if (e.s && (this.r0 == null || (i2 = e.a) == 5004 || i2 == 5003)) {
                    bld.g("ExoPlayerImplInternal", "Recoverable renderer error", e);
                    if (this.r0 == null) {
                        this.r0 = e;
                    }
                    zlb c = ambVar.c(25, e);
                    Handler handler = ambVar.a;
                    Message message2 = c.a;
                    message2.getClass();
                    handler.sendMessageAtFrontOfQueue(message2);
                    c.a();
                } else {
                    bld.d("ExoPlayerImplInternal", "Playback error", e);
                    v0(true, false);
                    this.Y = this.Y.f(e);
                }
            }
        } catch (ps3 e3) {
            r(e3, e3.a);
        } catch (q28 e4) {
            boolean z2 = e4.a;
            byte b3 = e4.b;
            if (b3 == 1) {
                i = z2 ? 3001 : 3003;
            } else {
                if (b3 == 4) {
                    i = z2 ? 3002 : 3004;
                }
                r(e4, r3);
            }
            r3 = i;
            r(e4, r3);
        } catch (q83 e5) {
            r(e5, e5.a);
        } catch (uh0 e6) {
            r(e6, 1002);
        } catch (IOException e7) {
            r(e7, 2000);
        }
        E(message.what);
        return true;
    }

    public final void i(cx6 cx6Var, int i, boolean z, long j) {
        lf9 lf9Var = this.a[i];
        boolean j2 = lf9Var.j();
        fh0 fh0Var = lf9Var.a;
        if (j2) {
            return;
        }
        boolean z2 = cx6Var == this.H.i;
        i7c i7cVar = cx6Var.o;
        kf9 kf9Var = ((kf9[]) i7cVar.c)[i];
        k84 k84Var = ((k84[]) i7cVar.d)[i];
        boolean z3 = s0() && this.Y.e == 3;
        boolean z4 = !z && z3;
        this.l0++;
        ux9 ux9Var = cx6Var.c[i];
        long j3 = cx6Var.p;
        y27 y27Var = cx6Var.g.a;
        fh0 fh0Var2 = lf9Var.c;
        int length = k84Var != null ? k84Var.length() : 0;
        jq4[] jq4VarArr = new jq4[length];
        for (int i2 = 0; i2 < length; i2++) {
            k84Var.getClass();
            jq4VarArr[i2] = k84Var.i(i2);
        }
        byte b = lf9Var.d;
        ld3 ld3Var = this.y;
        if (b == 0 || b == 2 || b == 5) {
            lf9Var.e = true;
            y1f.p(fh0Var.n == 0);
            fh0Var.d = kf9Var;
            fh0Var.H = y27Var;
            fh0Var.n = (byte) 1;
            fh0Var.r(z4, z2);
            fh0Var.C(jq4VarArr, ux9Var, j, j3, y27Var);
            fh0Var.D(j, z4, true);
            ld3Var.f(fh0Var);
        } else {
            lf9Var.f = true;
            fh0Var2.getClass();
            y1f.p(fh0Var2.n == 0);
            fh0Var2.d = kf9Var;
            fh0Var2.H = y27Var;
            fh0Var2.n = (byte) 1;
            fh0Var2.r(z4, z2);
            fh0Var2.C(jq4VarArr, ux9Var, j, j3, y27Var);
            fh0Var2.D(j, z4, true);
            ld3Var.f(fh0Var2);
        }
        c84 c84Var = new c84(this);
        fh0 d = lf9Var.d(cx6Var);
        d.getClass();
        d.d(11, c84Var);
        if (z3 && z2) {
            lf9Var.p();
        }
    }

    public final void i0(m74 m74Var) {
        this.t0 = m74Var;
        exb exbVar = this.Y.a;
        ex6 ex6Var = this.H;
        ex6Var.getClass();
        m74Var.getClass();
        if (ex6Var.q.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < ex6Var.q.size(); i++) {
            ((cx6) ex6Var.q.get(i)).i();
        }
        ex6Var.q = arrayList;
        ex6Var.m = null;
        ex6Var.p();
    }

    public final void j(long j, boolean[] zArr) {
        lf9[] lf9VarArr;
        i84 i84Var;
        long j2;
        y1f.p(!y());
        cx6 d = this.H.d();
        i7c i7cVar = d.o;
        int i = 0;
        while (true) {
            lf9VarArr = this.a;
            if (i >= lf9VarArr.length) {
                break;
            }
            if (!i7cVar.q(i)) {
                lf9VarArr[i].n();
            }
            i++;
        }
        int i2 = 0;
        while (i2 < lf9VarArr.length) {
            if (!i7cVar.q(i2) || lf9VarArr[i2].i(d)) {
                i84Var = this;
                j2 = j;
            } else {
                i84Var = this;
                j2 = j;
                i84Var.i(d, i2, zArr[i2], j2);
            }
            i2++;
            this = i84Var;
            j = j2;
        }
    }

    public final void j0(int i) {
        this.g0 = i;
        exb exbVar = this.Y.a;
        ex6 ex6Var = this.H;
        ex6Var.g = i;
        int w = ex6Var.w(exbVar);
        if ((w & 1) != 0) {
            V(true);
        } else if ((w & 2) != 0) {
            f();
        }
        s(false);
    }

    public final long k(exb exbVar, Object obj, long j) {
        bxb bxbVar = this.w;
        int i = exbVar.g(obj, bxbVar).c;
        dxb dxbVar = this.s;
        exbVar.n(i, dxbVar);
        if (dxbVar.e != -9223372036854775807L && dxbVar.a() && dxbVar.h) {
            return mhc.T(mhc.E(dxbVar.f) - dxbVar.e) - (j + bxbVar.e);
        }
        return -9223372036854775807L;
    }

    public final void k0(boolean z) {
        if (!z) {
            h84 h84Var = this.W;
            amb ambVar = this.h;
            if (h84Var != null && this.V && !ambVar.a.hasMessages(37)) {
                this.X++;
            }
            int i = this.X;
            if (i > 0) {
                this.O.e(new lm3((Object) this, i, (byte) 6));
            }
            this.X = 0;
            this.V = false;
            ambVar.g(37);
            h84 h84Var2 = this.W;
            if (h84Var2 != null) {
                W(h84Var2);
                this.W = null;
                this.V = false;
            }
        }
        this.U = z;
        d();
    }

    public final Pair l(exb exbVar) {
        long j = 0;
        if (exbVar.p()) {
            return Pair.create(dk8.u, 0L);
        }
        int a = exbVar.a(this.h0);
        Pair i = exbVar.i(this.s, this.w, a, -9223372036854775807L);
        y27 u = this.H.u(this.Y, exbVar, i.first, 0L, true, false);
        long longValue = ((Long) i.second).longValue();
        if (u.c()) {
            Object obj = u.a;
            bxb bxbVar = this.w;
            exbVar.g(obj, bxbVar);
            if (u.c == bxbVar.e(u.b)) {
                da daVar = da.c;
            }
        } else {
            j = longValue;
        }
        return Pair.create(u, Long.valueOf(j));
    }

    public final void l0(zz9 zz9Var) {
        this.T = zz9Var;
        d();
    }

    public final long m(cx6 cx6Var, int i) {
        if (cx6Var == null) {
            return 0L;
        }
        if (cx6Var.e) {
            lf9[] lf9VarArr = this.a;
            if (lf9VarArr[i].i(cx6Var)) {
                fh0 d = lf9VarArr[i].d(cx6Var);
                Objects.requireNonNull(d);
                return d.y;
            }
        }
        return cx6Var.p;
    }

    public final void m0(boolean z) {
        this.h0 = z;
        exb exbVar = this.Y.a;
        ex6 ex6Var = this.H;
        ex6Var.h = z;
        int w = ex6Var.w(exbVar);
        if ((w & 1) != 0) {
            V(true);
        } else if ((w & 2) != 0) {
            f();
        }
        s(false);
    }

    public final long n(long j) {
        cx6 cx6Var = this.H.l;
        if (cx6Var == null) {
            return 0L;
        }
        return Math.max(0L, j - (this.n0 - cx6Var.p));
    }

    public final void n0(qpa qpaVar) {
        this.Z.a(1);
        l37 l37Var = this.I;
        int size = l37Var.c.size();
        if (qpaVar.c() != size) {
            qpaVar = qpaVar.a().b(0, size);
        }
        l37Var.k = qpaVar;
        t(l37Var.b(), false);
    }

    public final void o(int i) {
        dk8 dk8Var = this.Y;
        A0(i, dk8Var.n, dk8Var.m, dk8Var.l);
    }

    public final void o0(int i) {
        dk8 dk8Var = this.Y;
        if (dk8Var.e != i) {
            if (i != 2) {
                this.s0 = -9223372036854775807L;
            }
            if (i != 3 && dk8Var.p) {
                dk8Var = dk8Var.i(false);
                this.Y = dk8Var;
            }
            this.Y = dk8Var.h(i);
        }
    }

    public final void p() {
        r0(this.w0);
    }

    public final void p0(zjc zjcVar) {
        for (lf9 lf9Var : this.a) {
            fh0 fh0Var = lf9Var.a;
            byte b = fh0Var.b;
            if (b == 2 || b == 4) {
                fh0Var.d(7, zjcVar);
                fh0 fh0Var2 = lf9Var.c;
                if (fh0Var2 != null) {
                    fh0Var2.d(7, zjcVar);
                }
            }
        }
    }

    public final void q(bx6 bx6Var) {
        ex6 ex6Var = this.H;
        cx6 cx6Var = ex6Var.l;
        if (cx6Var != null && cx6Var.a == bx6Var) {
            ex6Var.r(this.n0);
            C();
            return;
        }
        cx6 cx6Var2 = ex6Var.m;
        if (cx6Var2 == null || cx6Var2.a != bx6Var) {
            return;
        }
        D();
    }

    public final void q0(Object obj, rs2 rs2Var) {
        for (lf9 lf9Var : this.a) {
            fh0 fh0Var = lf9Var.a;
            if (fh0Var.b == 2) {
                byte b = lf9Var.d;
                if (b == 5 || b == 3 || b == 1) {
                    fh0 fh0Var2 = lf9Var.c;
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
        k74 k74Var = new k74(0, iOException, i);
        cx6 cx6Var = this.H.i;
        if (cx6Var != null) {
            k74Var = k74Var.a(cx6Var.g.a);
        }
        bld.d("ExoPlayerImplInternal", "Playback error", k74Var);
        v0(false, false);
        this.Y = this.Y.f(k74Var);
    }

    public final void r0(float f) {
        this.w0 = f;
        float f2 = f * this.Q.g;
        for (lf9 lf9Var : this.a) {
            fh0 fh0Var = lf9Var.a;
            if (fh0Var.b == 1) {
                fh0Var.d(2, Float.valueOf(f2));
                fh0 fh0Var2 = lf9Var.c;
                if (fh0Var2 != null) {
                    fh0Var2.d(2, Float.valueOf(f2));
                }
            }
        }
    }

    public final void s(boolean z) {
        cx6 cx6Var = this.H.l;
        y27 y27Var = cx6Var == null ? this.Y.b : cx6Var.g.a;
        boolean equals = this.Y.k.equals(y27Var);
        if (!equals) {
            this.Y = this.Y.c(y27Var);
        }
        dk8 dk8Var = this.Y;
        dk8Var.q = cx6Var == null ? dk8Var.s : cx6Var.d();
        dk8 dk8Var2 = this.Y;
        dk8Var2.r = n(dk8Var2.q);
        if ((!equals || z) && cx6Var != null && cx6Var.e) {
            y0(cx6Var.g.a, cx6Var.o);
        }
    }

    public final boolean s0() {
        dk8 dk8Var = this.Y;
        return dk8Var.l && dk8Var.n == 0;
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
    public final void t(exb exbVar, boolean z) {
        ex6 ex6Var;
        boolean z2;
        y27 y27Var;
        long j;
        exb exbVar2;
        dxb dxbVar;
        long j2;
        int i;
        long j3;
        int i2;
        boolean z3;
        boolean z4;
        boolean z5;
        int i3;
        boolean z6;
        dk8 dk8Var;
        bxb bxbVar;
        boolean z7;
        ex6 ex6Var2;
        long j4;
        exb exbVar3;
        long j5;
        long j6;
        int i4;
        exb exbVar4;
        g84 g84Var;
        int i5;
        long longValue;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        exb exbVar5;
        y27 y27Var2;
        lf9[] lf9VarArr;
        ex6 ex6Var3;
        boolean z12;
        long j7;
        long j8;
        dk8 dk8Var2 = this.Y;
        h84 h84Var = this.m0;
        ex6 ex6Var4 = this.H;
        int i6 = this.g0;
        boolean z13 = this.h0;
        dxb dxbVar2 = this.s;
        bxb bxbVar2 = this.w;
        boolean z14 = this.R;
        if (exbVar.p()) {
            y27 y27Var3 = dk8.u;
            boolean z15 = (y27Var3.equals(dk8Var2.b) && dk8Var2.s == 0) ? false : true;
            exbVar3 = exbVar;
            g84Var = new g84(y27Var3, 0L, -9223372036854775807L, false, true, false, z15, z15 && z && !dk8Var2.a.p() && !dk8Var2.a.g(dk8Var2.b.a, bxbVar2).f, 4);
        } else {
            y27 y27Var4 = dk8Var2.b;
            Object obj = y27Var4.a;
            exb exbVar6 = dk8Var2.a;
            if (exbVar6.p() || exbVar6.g(y27Var4.a, bxbVar2).f) {
                ex6Var = ex6Var4;
                z2 = true;
            } else {
                ex6Var = ex6Var4;
                z2 = false;
            }
            long j9 = (dk8Var2.b.c() || z2) ? dk8Var2.c : dk8Var2.s;
            if (h84Var != null) {
                y27Var = y27Var4;
                j = 1;
                exbVar2 = exbVar;
                Pair S = S(exbVar2, h84Var, true, i6, z13, dxbVar2, bxbVar2);
                if (S == null) {
                    i = exbVar2.a(z13);
                    longValue = j9;
                    z11 = true;
                    z10 = false;
                    z9 = false;
                } else {
                    long j10 = h84Var.c;
                    Object obj2 = S.first;
                    if (j10 == -9223372036854775807L) {
                        i = exbVar2.g(obj2, bxbVar2).c;
                        longValue = j9;
                        z8 = false;
                    } else {
                        longValue = ((Long) S.second).longValue();
                        obj = obj2;
                        i = -1;
                        z8 = true;
                    }
                    z9 = dk8Var2.e == 4;
                    z10 = z8;
                    z11 = false;
                }
                z4 = z11;
                z5 = z10;
                z3 = z9;
                i2 = -1;
                long j11 = longValue;
                dxbVar = dxbVar2;
                j2 = j11;
            } else {
                y27Var = y27Var4;
                j = 1;
                exbVar2 = exbVar;
                if (dk8Var2.a.p()) {
                    i = exbVar2.a(z13);
                    dxbVar = dxbVar2;
                } else if (exbVar2.b(obj) == -1) {
                    int T = T(dxbVar2, bxbVar2, i6, z13, obj, dk8Var2.a, exbVar2);
                    dxbVar = dxbVar2;
                    exbVar2 = exbVar2;
                    bxbVar2 = bxbVar2;
                    if (T == -1) {
                        i3 = exbVar2.a(z13);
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
                    dxbVar = dxbVar2;
                    if (j9 == -9223372036854775807L) {
                        int i7 = exbVar2.g(obj, bxbVar2).c;
                        obj = obj;
                        i = i7;
                    } else if (z2) {
                        dk8Var2.a.g(y27Var.a, bxbVar2);
                        if (dk8Var2.a.m(bxbVar2.c, dxbVar, 0L).m == dk8Var2.a.b(y27Var.a)) {
                            Pair i8 = exbVar2.i(dxbVar, bxbVar2, exbVar2.g(obj, bxbVar2).c, j9 + bxbVar2.e);
                            obj = i8.first;
                            j3 = ((Long) i8.second).longValue();
                        } else if (exbVar2.g(obj, bxbVar2).d != -9223372036854775807L) {
                            j3 = mhc.j(j9, 0L, bxbVar2.d - 1);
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
                Pair i9 = exbVar2.i(dxbVar, bxbVar2, i, -9223372036854775807L);
                obj = i9.first;
                j2 = ((Long) i9.second).longValue();
                dk8Var = dk8Var2;
                bxbVar = bxbVar2;
                z7 = z14;
                ex6Var2 = ex6Var;
                j4 = -9223372036854775807L;
            } else {
                dk8Var = dk8Var2;
                bxbVar = bxbVar2;
                z7 = z14;
                ex6Var2 = ex6Var;
                j4 = j2;
            }
            Object obj3 = obj;
            y27 u = ex6Var2.u(dk8Var, exbVar, obj3, j2, z7, z2);
            dk8 dk8Var3 = dk8Var;
            exbVar3 = exbVar;
            int i10 = u.e;
            boolean z16 = i10 == i2 || ((i5 = y27Var.e) != i2 && i10 >= i5);
            boolean equals = y27Var.a.equals(obj3);
            boolean z17 = equals && !y27Var.c() && !u.c() && z16;
            if (!z2 && j9 == j4) {
                Object obj4 = y27Var.a;
                int i11 = y27Var.b;
                if (obj4.equals(u.a)) {
                    exbVar3.g(u.a, bxbVar);
                    if (y27Var.c()) {
                        bxbVar.g(i11);
                    }
                    if (u.c()) {
                        bxbVar.g(u.b);
                    }
                }
            }
            if (z17) {
                u = y27Var;
            }
            if (!u.c()) {
                if (equals && y27Var.c()) {
                    exbVar3.g(obj3, bxbVar).getClass();
                    ba a = da.c.a(y27Var.b);
                    a.getClass();
                    long j12 = dk8Var3.c;
                    if (j12 == -9223372036854775807L || 0 > j12) {
                        int i12 = a.a;
                        int i13 = y27Var.c;
                        if (i12 > i13 && a.d[i13] == 2) {
                            long j13 = exbVar3.g(obj3, bxbVar).d;
                            j5 = j13 != -9223372036854775807L ? Math.min(j13 - j, j2) : j2;
                            j6 = j5;
                        }
                    }
                }
                j5 = j2;
                j6 = j4;
            } else if (u.equals(y27Var)) {
                j6 = j4;
                j5 = dk8Var3.s;
            } else {
                exbVar3.g(u.a, bxbVar);
                if (u.c == bxbVar.e(u.b)) {
                    da daVar = da.c;
                }
                j6 = j4;
                j5 = 0;
            }
            boolean z18 = (u.equals(dk8Var3.b) && j5 == dk8Var3.s) ? false : true;
            int i14 = exbVar3.b(dk8Var3.b.a) == -1 ? 4 : 3;
            Object obj5 = u.a;
            Object obj6 = dk8Var3.b.a;
            boolean equals2 = obj5.equals(obj6);
            exb exbVar7 = obj6;
            if (equals2) {
                exbVar7 = obj6;
                if (u.b != -1) {
                    exbVar3.g(u.a, bxbVar).getClass();
                    ba a2 = da.c.a(u.b);
                    int i15 = u.c;
                    int[] iArr = a2.d;
                    if (i15 < iArr.length) {
                        int i16 = iArr[i15];
                        exbVar7 = i15;
                    }
                    i4 = 0;
                    exbVar4 = i15;
                    g84Var = new g84(u, j5, j6, z3, z4, z5, z18, (z18 || !z || dk8Var3.a.p() || dk8Var3.a.g(dk8Var3.b.a, bxbVar).f) ? false : true, i4);
                }
            }
            i4 = i14;
            exbVar4 = exbVar7;
            g84Var = new g84(u, j5, j6, z3, z4, z5, z18, (z18 || !z || dk8Var3.a.p() || dk8Var3.a.g(dk8Var3.b.a, bxbVar).f) ? false : true, i4);
        }
        y27 y27Var5 = g84Var.a;
        long j14 = g84Var.b;
        try {
            if (g84Var.e) {
                if (this.Y.e != 1) {
                    o0(4);
                }
                O(false, false, false, true);
            }
            lf9[] lf9VarArr2 = this.a;
            int length = lf9VarArr2.length;
            int i17 = 0;
            exb exbVar8 = exbVar4;
            while (i17 < length) {
                lf9 lf9Var = lf9VarArr2[i17];
                fh0 fh0Var = lf9Var.a;
                boolean equals3 = fh0Var.G.equals(exbVar3);
                if (equals3 == 0) {
                    fh0Var.G = exbVar3;
                    fh0Var.J();
                    fh0Var.z();
                }
                fh0 fh0Var2 = lf9Var.c;
                if (fh0Var2 != null && !fh0Var2.G.equals(exbVar3)) {
                    fh0Var2.G = exbVar3;
                    fh0Var2.J();
                    fh0Var2.z();
                }
                i17++;
                exbVar8 = equals3;
            }
            try {
                if (g84Var.g) {
                    exb exbVar9 = exbVar3;
                    if (!exbVar9.p()) {
                        try {
                            for (cx6 cx6Var = this.H.i; cx6Var != null; cx6Var = cx6Var.m) {
                                if (cx6Var.g.a.equals(y27Var5)) {
                                    cx6Var.g = this.H.l(exbVar9, cx6Var.g);
                                }
                            }
                            y27Var2 = y27Var5;
                            try {
                                j14 = X(y27Var2, j14, y(), g84Var.d);
                                dk8 dk8Var4 = this.Y;
                                y27 y27Var6 = y27Var2;
                                C0(exbVar, y27Var6, dk8Var4.a, dk8Var4.b, !g84Var.f ? j14 : -9223372036854775807L, false);
                                if (!g84Var.g || g84Var.c != this.Y.c) {
                                    long j15 = g84Var.c;
                                    z12 = g84Var.h;
                                    if (z12) {
                                        j7 = this.Y.d;
                                        j8 = j14;
                                    } else {
                                        j8 = j14;
                                        j7 = j8;
                                    }
                                    this.Y = w(y27Var6, j8, j15, j7, z12, g84Var.i);
                                }
                                P();
                                R(exbVar, this.Y.a);
                                this.Y = this.Y.j(exbVar);
                                if (!exbVar.p()) {
                                    this.m0 = null;
                                }
                                s(false);
                                this.h.h(2);
                            } catch (Throwable th) {
                                th = th;
                                j14 = j14;
                                exbVar5 = exbVar9;
                                dk8 dk8Var5 = this.Y;
                                exb exbVar10 = dk8Var5.a;
                                y27 y27Var7 = dk8Var5.b;
                                y27 y27Var8 = y27Var2;
                                C0(exbVar5, y27Var8, exbVar10, y27Var7, !g84Var.f ? j14 : -9223372036854775807L, false);
                                if (!g84Var.g) {
                                }
                                long j16 = g84Var.c;
                                boolean z19 = g84Var.h;
                                this.Y = w(y27Var8, j14, j16, !z19 ? j14 : this.Y.d, z19, g84Var.i);
                                P();
                                R(exbVar5, this.Y.a);
                                this.Y = this.Y.j(exbVar5);
                                if (!exbVar5.p()) {
                                }
                                s(false);
                                this.h.h(2);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            y27Var2 = y27Var5;
                        }
                    }
                } else {
                    try {
                        long[] jArr = new long[this.a.length];
                        int i18 = 0;
                        while (true) {
                            lf9VarArr = this.a;
                            if (i18 >= lf9VarArr.length) {
                                break;
                            }
                            jArr[i18] = m(this.H.j[i18], i18);
                            i18++;
                        }
                        long[] jArr2 = new long[lf9VarArr.length];
                        int i19 = 0;
                        while (true) {
                            int length2 = this.a.length;
                            ex6Var3 = this.H;
                            if (i19 >= length2) {
                                break;
                            }
                            jArr2[i19] = m(ex6Var3.k[i19], i19);
                            i19++;
                        }
                        int x = ex6Var3.x(exbVar3, this.n0, jArr, jArr2);
                        if ((x & 1) != 0) {
                            V(false);
                        } else if ((x & 2) != 0) {
                            f();
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        exbVar8 = exbVar3;
                        exbVar5 = exbVar8;
                        y27Var2 = y27Var5;
                        dk8 dk8Var52 = this.Y;
                        exb exbVar102 = dk8Var52.a;
                        y27 y27Var72 = dk8Var52.b;
                        y27 y27Var82 = y27Var2;
                        C0(exbVar5, y27Var82, exbVar102, y27Var72, !g84Var.f ? j14 : -9223372036854775807L, false);
                        if (!g84Var.g || g84Var.c != this.Y.c) {
                            long j162 = g84Var.c;
                            boolean z192 = g84Var.h;
                            this.Y = w(y27Var82, j14, j162, !z192 ? j14 : this.Y.d, z192, g84Var.i);
                        }
                        P();
                        R(exbVar5, this.Y.a);
                        this.Y = this.Y.j(exbVar5);
                        if (!exbVar5.p()) {
                            this.m0 = null;
                        }
                        s(false);
                        this.h.h(2);
                        throw th;
                    }
                }
                y27Var2 = y27Var5;
                dk8 dk8Var42 = this.Y;
                y27 y27Var62 = y27Var2;
                C0(exbVar, y27Var62, dk8Var42.a, dk8Var42.b, !g84Var.f ? j14 : -9223372036854775807L, false);
                if (!g84Var.g) {
                }
                long j152 = g84Var.c;
                z12 = g84Var.h;
                if (z12) {
                }
                this.Y = w(y27Var62, j8, j152, j7, z12, g84Var.i);
                P();
                R(exbVar, this.Y.a);
                this.Y = this.Y.j(exbVar);
                if (!exbVar.p()) {
                }
                s(false);
                this.h.h(2);
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Throwable th5) {
            th = th5;
            exbVar5 = exbVar3;
        }
    }

    public final boolean t0(exb exbVar, y27 y27Var) {
        if (y27Var.c() || exbVar.p()) {
            return false;
        }
        int i = exbVar.g(y27Var.a, this.w).c;
        dxb dxbVar = this.s;
        exbVar.n(i, dxbVar);
        return dxbVar.a() && dxbVar.h && dxbVar.e != -9223372036854775807L;
    }

    public final void u(bx6 bx6Var) {
        cx6 cx6Var;
        i84 i84Var;
        ex6 ex6Var = this.H;
        cx6 cx6Var2 = ex6Var.l;
        ld3 ld3Var = this.y;
        if (cx6Var2 == null || cx6Var2.a != bx6Var) {
            int i = 0;
            while (true) {
                if (i >= ex6Var.q.size()) {
                    cx6Var = null;
                    break;
                }
                cx6Var = (cx6) ex6Var.q.get(i);
                if (cx6Var.a == bx6Var) {
                    break;
                } else {
                    i++;
                }
            }
            if (cx6Var != null) {
                y1f.p(!cx6Var.e);
                float f = ld3Var.i().a;
                dk8 dk8Var = this.Y;
                cx6Var.f(f, dk8Var.a, dk8Var.l);
                cx6 cx6Var3 = ex6Var.m;
                if (cx6Var3 == null || cx6Var3.a != bx6Var) {
                    return;
                }
                D();
                return;
            }
            return;
        }
        cx6Var2.getClass();
        if (!cx6Var2.e) {
            float f2 = ld3Var.i().a;
            dk8 dk8Var2 = this.Y;
            cx6Var2.f(f2, dk8Var2.a, dk8Var2.l);
        }
        y0(cx6Var2.g.a, cx6Var2.o);
        if (cx6Var2 == ex6Var.i) {
            Q(cx6Var2.g.b, true);
            y1f.p(!y());
            j(ex6Var.d().e(), new boolean[this.a.length]);
            a0(cx6Var2);
            dk8 dk8Var3 = this.Y;
            y27 y27Var = dk8Var3.b;
            long j = cx6Var2.g.b;
            i84Var = this;
            i84Var.Y = w(y27Var, j, dk8Var3.c, j, false, 5);
        } else {
            i84Var = this;
        }
        i84Var.C();
    }

    public final void u0() {
        cx6 cx6Var = this.H.i;
        if (cx6Var == null) {
            return;
        }
        i7c i7cVar = cx6Var.o;
        int i = 0;
        while (true) {
            lf9[] lf9VarArr = this.a;
            if (i >= lf9VarArr.length) {
                return;
            }
            if (i7cVar.q(i)) {
                lf9VarArr[i].p();
            }
            i++;
        }
    }

    public final void v(ek8 ek8Var, float f, boolean z, boolean z2) {
        int i;
        if (z) {
            if (z2) {
                this.Z.a(1);
            }
            this.Y = this.Y.g(ek8Var);
        }
        float f2 = ek8Var.a;
        cx6 cx6Var = this.H.i;
        while (true) {
            i = 0;
            if (cx6Var == null) {
                break;
            }
            k84[] k84VarArr = (k84[]) cx6Var.o.d;
            int length = k84VarArr.length;
            while (i < length) {
                k84 k84Var = k84VarArr[i];
                if (k84Var != null) {
                    k84Var.q(f2);
                }
                i++;
            }
            cx6Var = cx6Var.m;
        }
        lf9[] lf9VarArr = this.a;
        int length2 = lf9VarArr.length;
        while (i < length2) {
            lf9 lf9Var = lf9VarArr[i];
            float f3 = ek8Var.a;
            lf9Var.a.E(f, f3);
            fh0 fh0Var = lf9Var.c;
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
        yk8 yk8Var = this.L;
        jd3 jd3Var = (jd3) concurrentHashMap.get(yk8Var);
        if (jd3Var != null) {
            int i = jd3Var.a - 1;
            jd3Var.a = i;
            if (i == 0) {
                concurrentHashMap.remove(yk8Var);
                kd3Var.d();
            }
        }
        this.Q.c(1, this.Y.l);
        o0(1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final dk8 w(y27 y27Var, long j, long j2, long j3, boolean z, int i) {
        de9 de9Var;
        cx6 cx6Var;
        boolean z2;
        this.q0 = (!this.q0 && j == this.Y.s && y27Var.equals(this.Y.b)) ? false : true;
        P();
        dk8 dk8Var = this.Y;
        z6c z6cVar = dk8Var.h;
        i7c i7cVar = dk8Var.i;
        List list = dk8Var.j;
        if (this.I.l) {
            cx6 cx6Var2 = this.H.i;
            if (cx6Var2 == null) {
                z6cVar = z6c.d;
                i7cVar = this.e;
            } else {
                z6cVar = cx6Var2.n;
                i7cVar = cx6Var2.o;
            }
            k84[] k84VarArr = (k84[]) i7cVar.d;
            lr5 lr5Var = new lr5(4);
            boolean z3 = false;
            for (k84 k84Var : k84VarArr) {
                if (k84Var != null) {
                    gj7 gj7Var = k84Var.i(0).m;
                    if (gj7Var == null) {
                        lr5Var.c(new gj7(new ej7[0]));
                    } else {
                        lr5Var.c(gj7Var);
                        z3 = true;
                    }
                }
            }
            if (z3) {
                de9Var = lr5Var.f();
            } else {
                mr5 mr5Var = or5.b;
                de9Var = de9.e;
            }
            list = de9Var;
            if (cx6Var2 != null) {
                dx6 dx6Var = cx6Var2.g;
                if (dx6Var.d != j2) {
                    cx6Var2.g = dx6Var.a(j2);
                }
            }
            lf9[] lf9VarArr = this.a;
            if (!y() && (cx6Var = this.H.i) != null) {
                i7c i7cVar2 = cx6Var.o;
                int i2 = 0;
                boolean z4 = false;
                while (true) {
                    if (i2 >= lf9VarArr.length) {
                        z2 = true;
                        break;
                    }
                    if (i7cVar2.q(i2)) {
                        if (lf9VarArr[i2].a.b != 1) {
                            z2 = false;
                            break;
                        }
                        if (((kf9[]) i7cVar2.c)[i2].a != 0) {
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
        } else if (!y27Var.equals(dk8Var.b)) {
            z6cVar = z6c.d;
            i7cVar = this.e;
            mr5 mr5Var2 = or5.b;
            list = de9.e;
        }
        i7c i7cVar3 = i7cVar;
        List list2 = list;
        z6c z6cVar2 = z6cVar;
        if (z) {
            f84 f84Var = this.Z;
            if (!f84Var.d || f84Var.e == 5) {
                f84Var.a = true;
                f84Var.d = true;
                f84Var.e = i;
            } else {
                y1f.f(i == 5);
            }
        }
        dk8 dk8Var2 = this.Y;
        return dk8Var2.d(y27Var, j, j2, j3, n(dk8Var2.q), z6cVar2, i7cVar3, list2);
    }

    public final void w0() {
        ld3 ld3Var = this.y;
        ld3Var.b = false;
        cg2 cg2Var = (cg2) ld3Var.c;
        if (cg2Var.c) {
            cg2Var.a(cg2Var.j());
            cg2Var.c = false;
        }
        for (lf9 lf9Var : this.a) {
            fh0 fh0Var = lf9Var.c;
            fh0 fh0Var2 = lf9Var.a;
            if (lf9.k(fh0Var2)) {
                lf9.b(fh0Var2);
            }
            if (fh0Var != null && fh0Var.n != 0) {
                lf9.b(fh0Var);
            }
        }
    }

    public final void x0() {
        cx6 cx6Var = this.H.l;
        boolean z = this.f0 || (cx6Var != null && cx6Var.a.f());
        dk8 dk8Var = this.Y;
        if (z != dk8Var.g) {
            this.Y = dk8Var.b(z);
        }
    }

    public final boolean y() {
        for (int i = 0; i < this.a.length; i++) {
            ex6 ex6Var = this.H;
            if (ex6Var.i != ex6Var.j[i]) {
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
    public final void y0(y27 y27Var, i7c i7cVar) {
        boolean z;
        int length;
        int i;
        cx6 cx6Var = this.H.l;
        cx6Var.getClass();
        n(cx6Var.d());
        if (t0(this.Y.a, cx6Var.g.a)) {
            long j = this.J.h;
        }
        exb exbVar = this.Y.a;
        float f = this.y.i().a;
        boolean z2 = this.Y.l;
        k84[] k84VarArr = (k84[]) i7cVar.d;
        kd3 kd3Var = this.f;
        kd3Var.getClass();
        sr5 sr5Var = kd3Var.n;
        yk8 yk8Var = this.L;
        Integer num = (Integer) sr5Var.get(yk8Var.a);
        int intValue = (num == null || num.intValue() == -1) ? -1 : num.intValue();
        jd3 jd3Var = (jd3) kd3Var.o.get(yk8Var);
        jd3Var.getClass();
        if (intValue == -1) {
            dw6 dw6Var = exbVar.m(exbVar.g(y27Var.a, kd3Var.b).c, kd3Var.a, 0L).b.b;
            if (dw6Var != null) {
                String scheme = dw6Var.a.getScheme();
                if (TextUtils.isEmpty(scheme) || kd3.q.contains(scheme)) {
                    z = true;
                    length = k84VarArr.length;
                    i = 0;
                    int i2 = 0;
                    while (true) {
                        int i3 = 13107200;
                        if (i >= length) {
                            k84 k84Var = k84VarArr[i];
                            if (k84Var != null) {
                                switch (k84Var.c().c) {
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
                                        af8.d();
                                        break;
                                }
                                return;
                            }
                            i++;
                        } else {
                            intValue = mhc.i(i2, 13107200, 210239488);
                        }
                    }
                }
            }
            z = false;
            length = k84VarArr.length;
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

    @Override // fda
    public final void z(gda gdaVar) {
        this.h.c(9, (bx6) gdaVar).b();
    }

    public final void z0(List list, int i, int i2) {
        this.Z.a(1);
        l37 l37Var = this.I;
        l37Var.getClass();
        ArrayList arrayList = l37Var.c;
        y1f.f(i >= 0 && i <= i2 && i2 <= arrayList.size());
        y1f.f(list.size() == i2 - i);
        for (int i3 = i; i3 < i2; i3++) {
            ((k37) arrayList.get(i3)).a.t((iw6) list.get(i3 - i));
        }
        t(l37Var.b(), false);
    }
}
