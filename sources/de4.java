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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class de4 implements Handler.Callback, b77, zje {
    public static final long A0 = ghe.n0(10000);
    public final ArrayList H;
    public final y0c I;
    public final jd4 J;
    public final f77 K;
    public final kd7 L;
    public final oh3 M;
    public final short N;
    public final ex8 O;
    public final boolean P;
    public final ff3 Q;
    public final a1c R;
    public final boolean S;
    public final n20 T;
    public boolean U;
    public bha V;
    public bda W;
    public boolean X;
    public boolean Y;
    public ce4 Z;
    public final bs9[] a;
    public int a0;
    public final nj0[] b;
    public iw8 b0;
    public final boolean[] c;
    public ae4 c0;
    public final bj3 d;
    public boolean d0;
    public final wx6 e;
    public boolean e0;
    public final qh3 f;
    public boolean f0;
    public boolean g0;
    public final a1c h;
    public long h0;
    public boolean i0;
    public int j0;
    public boolean k0;
    public boolean l0;
    public boolean m0;
    public final bsh n;
    public boolean n0;
    public int o0;
    public ce4 p0;
    public long q0;
    public final Looper r;
    public long r0;
    public final zvd s;
    public int s0;
    public boolean t0;
    public cd4 u0;
    public long v0;
    public final xvd w;
    public ed4 w0;
    public final long x;
    public long x0;
    public final rh3 y;
    public boolean y0;
    public float z0;

    /* JADX WARN: Type inference failed for: r9v5, types: [int, short] */
    public de4(Context context, nj0[] nj0VarArr, nj0[] nj0VarArr2, bj3 bj3Var, wx6 wx6Var, qh3 qh3Var, qf3 qf3Var, int i, boolean z, ff3 ff3Var, bha bhaVar, oh3 oh3Var, long j, boolean z2, Looper looper, y0c y0cVar, jd4 jd4Var, ex8 ex8Var, final zje zjeVar, boolean z3) {
        ed4 ed4Var = ed4.a;
        this.x0 = -9223372036854775807L;
        this.J = jd4Var;
        this.d = bj3Var;
        this.e = wx6Var;
        this.f = qh3Var;
        this.j0 = i;
        this.k0 = z;
        this.V = bhaVar;
        this.M = oh3Var;
        this.N = (int) j;
        this.e0 = false;
        this.P = z2;
        this.I = y0cVar;
        this.O = ex8Var;
        this.w0 = ed4Var;
        this.Q = ff3Var;
        this.z0 = 1.0f;
        this.W = bda.b;
        this.U = z3;
        this.v0 = -9223372036854775807L;
        this.h0 = -9223372036854775807L;
        this.x = qh3Var.n;
        wvd wvdVar = awd.a;
        iw8 k = iw8.k(wx6Var);
        this.b0 = k;
        this.c0 = new ae4(k);
        this.b = new nj0[nj0VarArr.length];
        this.c = new boolean[nj0VarArr.length];
        bj3Var.getClass();
        this.a = new bs9[nj0VarArr.length];
        boolean z4 = false;
        for (int i2 = 0; i2 < nj0VarArr.length; i2++) {
            nj0 nj0Var = nj0VarArr[i2];
            nj0Var.e = i2;
            nj0Var.f = ex8Var;
            nj0Var.h = y0cVar;
            this.b[i2] = nj0Var;
            nj0 nj0Var2 = this.b[i2];
            synchronized (nj0Var2.a) {
                nj0Var2.M = bj3Var;
            }
            nj0 nj0Var3 = nj0VarArr2[i2];
            if (nj0Var3 != null) {
                nj0Var3.e = i2;
                nj0Var3.f = ex8Var;
                nj0Var3.h = y0cVar;
                z4 = true;
            }
            this.a[i2] = new bs9(nj0VarArr[i2], nj0Var3, i2);
        }
        this.S = z4;
        this.y = new rh3(this, y0cVar);
        this.H = new ArrayList();
        this.s = new zvd();
        this.w = new xvd();
        i4h.q(bj3Var.a == null);
        bj3Var.a = this;
        bj3Var.b = qf3Var;
        bj3Var.g = bj3Var.f;
        this.t0 = true;
        a1c a = y0cVar.a(looper, null);
        this.R = a;
        this.K = new f77(ff3Var, a, new ux3((Object) this, (byte) 17), nj0VarArr.length);
        this.L = new kd7(this, ff3Var, a, ex8Var, qf3Var);
        bsh bshVar = new bsh((byte) 3);
        this.n = bshVar;
        Looper p = bshVar.p();
        this.r = p;
        a1c a2 = y0cVar.a(p, this);
        this.h = a2;
        this.T = new n20(context, p, this);
        a2.c(35, new zje() { // from class: vd4
            @Override // zje
            public final void a(long j2, long j3, cx4 cx4Var, MediaFormat mediaFormat) {
                zjeVar.a(j2, j3, cx4Var, mediaFormat);
                de4.this.a(j2, j3, cx4Var, mediaFormat);
            }
        }).b();
        a2.c(39, new wd4(this)).b();
    }

    public static Pair R(awd awdVar, ce4 ce4Var, boolean z, int i, boolean z2, zvd zvdVar, xvd xvdVar) {
        int S;
        awd awdVar2 = ce4Var.a;
        if (awdVar.p()) {
            return null;
        }
        awd awdVar3 = awdVar2.p() ? awdVar : awdVar2;
        try {
            Pair i2 = awdVar3.i(zvdVar, xvdVar, ce4Var.b, ce4Var.c);
            if (!awdVar.equals(awdVar3)) {
                if (awdVar.b(i2.first) == -1) {
                    if (!z || (S = S(zvdVar, xvdVar, i, z2, i2.first, awdVar3, awdVar)) == -1) {
                        return null;
                    }
                    return awdVar.i(zvdVar, xvdVar, S, -9223372036854775807L);
                }
                if (awdVar3.g(i2.first, xvdVar).f && awdVar3.m(xvdVar.c, zvdVar, 0L).m == awdVar3.b(i2.first)) {
                    return awdVar.i(zvdVar, xvdVar, awdVar.g(i2.first, xvdVar).c, ce4Var.c);
                }
            }
            return i2;
        } catch (IndexOutOfBoundsException unused) {
            return null;
        }
    }

    public static int S(zvd zvdVar, xvd xvdVar, int i, boolean z, Object obj, awd awdVar, awd awdVar2) {
        zvd zvdVar2 = zvdVar;
        awd awdVar3 = awdVar;
        Object obj2 = awdVar3.m(awdVar3.g(obj, xvdVar).c, zvdVar, 0L).a;
        for (int i2 = 0; i2 < awdVar2.o(); i2++) {
            if (awdVar2.m(i2, zvdVar, 0L).a.equals(obj2)) {
                return i2;
            }
        }
        int b = awdVar3.b(obj);
        int h = awdVar3.h();
        int i3 = -1;
        int i4 = 0;
        while (i4 < h && i3 == -1) {
            awd awdVar4 = awdVar3;
            int d = awdVar4.d(b, xvdVar, zvdVar2, i, z);
            if (d == -1) {
                break;
            }
            i3 = awdVar2.b(awdVar4.l(d));
            i4++;
            awdVar3 = awdVar4;
            b = d;
            zvdVar2 = zvdVar;
        }
        if (i3 == -1) {
            return -1;
        }
        return awdVar2.f(i3, xvdVar, false).c;
    }

    public static boolean x(d77 d77Var) {
        if (d77Var != null) {
            try {
                bz6 bz6Var = d77Var.a;
                if (d77Var.e) {
                    for (uaa uaaVar : d77Var.c) {
                        if (uaaVar != null) {
                            uaaVar.b();
                        }
                    }
                } else {
                    bz6Var.k();
                }
                if ((!d77Var.e ? 0L : bz6Var.h()) != Long.MIN_VALUE) {
                    return true;
                }
            } catch (IOException unused) {
            }
        }
        return false;
    }

    public final boolean A() {
        d77 d77Var = this.K.i;
        long j = d77Var.g.e;
        if (d77Var.e) {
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
        iw8 iw8Var = this.b0;
        if (iw8Var.l == z2 && iw8Var.n == i2 && iw8Var.m == i3) {
            return;
        }
        this.b0 = iw8Var.e(i3, i2, z2);
        D0(false, false);
        f77 f77Var = this.K;
        for (d77 d77Var = f77Var.i; d77Var != null; d77Var = d77Var.m) {
            for (ge4 ge4Var : (ge4[]) d77Var.o.d) {
                if (ge4Var != null) {
                    ge4Var.h(z2);
                }
            }
        }
        if (!s0()) {
            w0();
            B0();
            iw8 iw8Var2 = this.b0;
            if (iw8Var2.p) {
                this.b0 = iw8Var2.i(false);
            }
            f77Var.r(this.q0);
            return;
        }
        int i4 = this.b0.e;
        a1c a1cVar = this.h;
        if (i4 != 3) {
            if (i4 == 2) {
                a1cVar.j(2);
            }
        } else {
            rh3 rh3Var = this.y;
            rh3Var.b = true;
            ((ej2) rh3Var.c).c();
            u0();
            a1cVar.j(2);
        }
    }

    public final void B() {
        boolean c;
        if (x(this.K.l)) {
            d77 d77Var = this.K.l;
            long m = m(!d77Var.e ? 0L : d77Var.a.h());
            d77 d77Var2 = this.K.i;
            long j = t0(this.b0.a, d77Var.g.a) ? this.M.h : -9223372036854775807L;
            ex8 ex8Var = this.O;
            awd awdVar = this.b0.a;
            xc7 xc7Var = d77Var.g.a;
            float f = this.y.k().a;
            boolean z = this.b0.l;
            gn6 gn6Var = new gn6(ex8Var, awdVar, xc7Var, m, f, this.g0, j);
            c = this.f.c(gn6Var);
            d77 d77Var3 = this.K.i;
            if (!c && d77Var3.e && m < 500000 && this.x > 0) {
                d77Var3.a.m(this.b0.s);
                c = this.f.c(gn6Var);
            }
        } else {
            c = false;
        }
        this.i0 = c;
        if (c) {
            d77 d77Var4 = this.K.l;
            d77Var4.getClass();
            xn6 xn6Var = new xn6();
            xn6Var.a = this.q0 - d77Var4.p;
            float f2 = this.y.k().a;
            i4h.f(f2 > 0.0f || f2 == -3.4028235E38f);
            xn6Var.b = f2;
            long j2 = this.h0;
            i4h.f(j2 >= 0 || j2 == -9223372036854775807L);
            xn6Var.c = j2;
            yn6 yn6Var = new yn6(xn6Var);
            i4h.q(d77Var4.m == null);
            d77Var4.a.s(yn6Var);
        }
        x0();
    }

    public final void B0() {
        long j;
        float f;
        long k;
        d77 d77Var = this.K.i;
        if (d77Var != null) {
            long o = d77Var.e ? d77Var.a.o() : -9223372036854775807L;
            if (o != -9223372036854775807L) {
                if (!d77Var.g()) {
                    this.K.s(d77Var);
                    e();
                    r(false);
                    B();
                }
                P(o, true);
                if (o != this.b0.s) {
                    iw8 iw8Var = this.b0;
                    this.b0 = v(iw8Var.b, o, iw8Var.c, o, true, 5);
                }
            } else {
                rh3 rh3Var = this.y;
                boolean y = y();
                ej2 ej2Var = (ej2) rh3Var.c;
                nj0 nj0Var = (nj0) rh3Var.e;
                if (nj0Var == null || nj0Var.l() || ((y && ((nj0) rh3Var.e).n != 2) || (!((nj0) rh3Var.e).m() && (y || ((nj0) rh3Var.e).j())))) {
                    rh3Var.a = true;
                    if (rh3Var.b) {
                        ej2Var.c();
                    }
                } else {
                    a07 a07Var = (a07) rh3Var.f;
                    a07Var.getClass();
                    long o2 = a07Var.o();
                    if (rh3Var.a) {
                        if (o2 >= ej2Var.o()) {
                            rh3Var.a = false;
                            if (rh3Var.b) {
                                ej2Var.c();
                            }
                        } else if (ej2Var.c) {
                            ej2Var.b(ej2Var.o());
                            ej2Var.c = false;
                        }
                    }
                    ej2Var.b(o2);
                    jw8 k2 = a07Var.k();
                    if (!k2.equals((jw8) ej2Var.e)) {
                        ej2Var.a(k2);
                        ((de4) rh3Var.d).h.c(16, k2).b();
                    }
                }
                long o3 = rh3Var.o();
                this.q0 = o3;
                long j2 = o3 - d77Var.p;
                long j3 = this.b0.s;
                if (!this.H.isEmpty() && !this.b0.b.c()) {
                    if (this.t0) {
                        this.t0 = false;
                    }
                    iw8 iw8Var2 = this.b0;
                    iw8Var2.a.b(iw8Var2.b.a);
                    int min = Math.min(this.s0, this.H.size());
                    if (min > 0 && this.H.get(min - 1) != null) {
                        zwd.f();
                        return;
                    } else {
                        if (min < this.H.size() && this.H.get(min) != null) {
                            zwd.f();
                            return;
                        }
                        this.s0 = min;
                    }
                }
                if (this.y.q()) {
                    boolean z = !this.c0.d;
                    iw8 iw8Var3 = this.b0;
                    this.b0 = v(iw8Var3.b, j2, iw8Var3.c, j2, z, 6);
                } else {
                    iw8 iw8Var4 = this.b0;
                    iw8Var4.s = j2;
                    iw8Var4.t = SystemClock.elapsedRealtime();
                }
            }
            this.b0.q = this.K.l.d();
            iw8 iw8Var5 = this.b0;
            iw8Var5.r = m(iw8Var5.q);
            iw8 iw8Var6 = this.b0;
            if (iw8Var6.l && iw8Var6.e == 3 && t0(iw8Var6.a, iw8Var6.b)) {
                iw8 iw8Var7 = this.b0;
                float f2 = 1.0f;
                if (iw8Var7.o.a == 1.0f) {
                    oh3 oh3Var = this.M;
                    long j4 = j(iw8Var7.a, iw8Var7.b.a, iw8Var7.s);
                    long j5 = this.b0.r;
                    if (oh3Var.c != -9223372036854775807L) {
                        long j6 = j4 - j5;
                        long j7 = oh3Var.m;
                        if (j7 == -9223372036854775807L) {
                            oh3Var.m = j6;
                            oh3Var.n = 0L;
                        } else {
                            oh3Var.m = Math.max(j6, (long) ((j6 * 9.999871E-4f) + (j7 * 0.999f)));
                            oh3Var.n = (long) ((9.999871E-4f * Math.abs(j6 - r9)) + (oh3Var.n * 0.999f));
                        }
                        if (oh3Var.l != -9223372036854775807L) {
                            j = 1000;
                            if (SystemClock.elapsedRealtime() - oh3Var.l < 1000) {
                                f2 = oh3Var.k;
                            }
                        } else {
                            j = 1000;
                        }
                        oh3Var.l = SystemClock.elapsedRealtime();
                        long j8 = (oh3Var.n * 3) + oh3Var.m;
                        if (oh3Var.h > j8) {
                            float X = ghe.X(j);
                            f = 1.0E-7f;
                            long[] jArr = {j8, oh3Var.e, oh3Var.h - (((long) ((oh3Var.k - 1.0f) * X)) + ((long) ((oh3Var.i - 1.0f) * X)))};
                            k = jArr[0];
                            for (int i = 1; i < 3; i++) {
                                long j9 = jArr[i];
                                if (j9 > k) {
                                    k = j9;
                                }
                            }
                            oh3Var.h = k;
                        } else {
                            f = 1.0E-7f;
                            k = ghe.k(j4 - ((long) (Math.max(0.0f, oh3Var.k - 1.0f) / 1.0E-7f)), oh3Var.h, j8);
                            oh3Var.h = k;
                            long j10 = oh3Var.g;
                            if (j10 != -9223372036854775807L && k > j10) {
                                oh3Var.h = j10;
                                k = j10;
                            }
                        }
                        long j11 = j4 - k;
                        if (Math.abs(j11) < oh3Var.a) {
                            oh3Var.k = 1.0f;
                        } else {
                            f2 = ghe.i((f * j11) + 1.0f, oh3Var.j, oh3Var.i);
                            oh3Var.k = f2;
                        }
                    }
                    if (this.y.k().a != f2) {
                        jw8 jw8Var = new jw8(f2, this.b0.o.b);
                        this.h.i(16);
                        this.y.a(jw8Var);
                        u(this.b0.o, this.y.k().a, false, false);
                    }
                }
            }
        }
    }

    public final void C() {
        f77 f77Var = this.K;
        f77Var.p();
        d77 d77Var = f77Var.m;
        if (d77Var != null) {
            bz6 bz6Var = d77Var.a;
            if ((!d77Var.d || d77Var.e) && !bz6Var.f()) {
                awd awdVar = this.b0.a;
                if (d77Var.e) {
                    bz6Var.t();
                }
                Iterator it = this.f.p.values().iterator();
                while (it.hasNext()) {
                    if (((ph3) it.next()).b) {
                        return;
                    }
                }
                if (!d77Var.d) {
                    long j = d77Var.g.b;
                    d77Var.d = true;
                    bz6Var.q(this, j);
                    return;
                }
                xn6 xn6Var = new xn6();
                xn6Var.a = this.q0 - d77Var.p;
                float f = this.y.k().a;
                i4h.f(f > 0.0f || f == -3.4028235E38f);
                xn6Var.b = f;
                long j2 = this.h0;
                i4h.f(j2 >= 0 || j2 == -9223372036854775807L);
                xn6Var.c = j2;
                yn6 yn6Var = new yn6(xn6Var);
                i4h.q(d77Var.m == null);
                bz6Var.s(yn6Var);
            }
        }
    }

    public final void C0(awd awdVar, xc7 xc7Var, awd awdVar2, xc7 xc7Var2, long j, boolean z) {
        boolean t0 = t0(awdVar, xc7Var);
        Object obj = xc7Var.a;
        if (!t0) {
            jw8 jw8Var = xc7Var.c() ? jw8.d : this.b0.o;
            rh3 rh3Var = this.y;
            if (rh3Var.k().equals(jw8Var)) {
                return;
            }
            this.h.i(16);
            rh3Var.a(jw8Var);
            u(this.b0.o, jw8Var.a, false, false);
            return;
        }
        xvd xvdVar = this.w;
        int i = awdVar.g(obj, xvdVar).c;
        zvd zvdVar = this.s;
        awdVar.n(i, zvdVar);
        f67 f67Var = zvdVar.i;
        String str = ghe.a;
        oh3 oh3Var = this.M;
        oh3Var.getClass();
        oh3Var.c = ghe.X(f67Var.a);
        oh3Var.f = ghe.X(f67Var.b);
        oh3Var.g = ghe.X(f67Var.c);
        float f = f67Var.d;
        if (f == -3.4028235E38f) {
            f = 0.97f;
        }
        oh3Var.j = f;
        float f2 = f67Var.e;
        if (f2 == -3.4028235E38f) {
            f2 = 1.03f;
        }
        oh3Var.i = f2;
        if (f == 1.0f && f2 == 1.0f) {
            oh3Var.c = -9223372036854775807L;
        }
        oh3Var.a();
        if (j != -9223372036854775807L) {
            oh3Var.d = j(awdVar, obj, j);
            oh3Var.a();
            return;
        }
        if (!Objects.equals(!awdVar2.p() ? awdVar2.m(awdVar2.g(xc7Var2.a, xvdVar).c, zvdVar, 0L).a : null, zvdVar.a) || z) {
            oh3Var.d = -9223372036854775807L;
            oh3Var.a();
        }
    }

    public final void D(int i) {
        ae4 ae4Var = this.c0;
        iw8 iw8Var = this.b0;
        boolean z = ae4Var.a | (ae4Var.b != iw8Var);
        ae4Var.a = z;
        ae4Var.b = iw8Var;
        if (z) {
            if (!iw8Var.a.p()) {
                iw8 iw8Var2 = this.b0;
                boolean z2 = iw8Var2.a.b(iw8Var2.b.a) != -1;
                Locale locale = Locale.US;
                iw8 iw8Var3 = this.b0;
                i4h.p(String.format(locale, "periodUid %s not found in timeline %s with size %d triggered by msg %d", iw8Var3.b.a, iw8Var3.a.getClass().getName(), Integer.valueOf(this.b0.a.o()), Integer.valueOf(i)), z2);
            }
            ae4 ae4Var2 = this.c0;
            td4 td4Var = this.J.b;
            td4Var.j.f(new e34(td4Var, ae4Var2, (byte) 10));
            this.c0 = new ae4(this.b0);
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
        bs9 bs9Var = this.a[i];
        try {
            d77 d77Var = this.K.i;
            d77Var.getClass();
            nj0 d = bs9Var.d(d77Var);
            d.getClass();
            uaa uaaVar = d.r;
            uaaVar.getClass();
            uaaVar.b();
        } catch (IOException | RuntimeException e) {
            byte b = bs9Var.a.b;
            if (b != 3 && b != 5) {
                throw e;
            }
            wx6 wx6Var = this.K.i.o;
            rmf.e("ExoPlayerImplInternal", "Disabling track due to error: ".concat(cx4.d(((ge4[]) wx6Var.d)[i].n())), e);
            wx6 wx6Var2 = new wx6((as9[]) ((as9[]) wx6Var.c).clone(), (ge4[]) ((ge4[]) wx6Var.d).clone(), (g6e) wx6Var.e, (t35) wx6Var.f);
            ((as9[]) wx6Var2.c)[i] = null;
            ((ge4[]) wx6Var2.d)[i] = null;
            f(i);
            d77 d77Var2 = this.K.i;
            d77Var2.a(wx6Var2, this.b0.s, false, new boolean[d77Var2.j.length]);
        }
    }

    public final void F(int i, boolean z) {
        boolean[] zArr = this.c;
        if (zArr[i] != z) {
            zArr[i] = z;
            this.R.f(new ud4((Object) this, i, z, (byte) 0));
        }
    }

    public final void G() {
        s(this.L.b(), true);
    }

    public final void H(zd4 zd4Var) {
        awd b;
        this.c0.a(1);
        int i = zd4Var.a;
        int i2 = zd4Var.b;
        int i3 = zd4Var.c;
        c3b c3bVar = zd4Var.d;
        kd7 kd7Var = this.L;
        ArrayList arrayList = kd7Var.c;
        i4h.f(i >= 0 && i <= i2 && i2 <= arrayList.size() && i3 >= 0);
        kd7Var.k = c3bVar;
        if (i == i2 || i == i3) {
            b = kd7Var.b();
        } else {
            int min = Math.min(i, i3);
            int max = Math.max(((i2 - i) + i3) - 1, i2 - 1);
            int i4 = ((jd7) arrayList.get(min)).d;
            ghe.W(i, i2, i3, arrayList);
            while (min <= max) {
                jd7 jd7Var = (jd7) arrayList.get(min);
                jd7Var.d = i4;
                i4 += jd7Var.a.o.e.o();
                min++;
            }
            b = kd7Var.b();
        }
        s(b, false);
    }

    public final void I() {
        this.c0.a(1);
        N(false, false, false, true);
        qh3 qh3Var = this.f;
        ConcurrentHashMap concurrentHashMap = qh3Var.p;
        long id = Thread.currentThread().getId();
        long j = qh3Var.q;
        i4h.p("Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper).", j == -1 || j == id);
        qh3Var.q = id;
        ex8 ex8Var = this.O;
        ph3 ph3Var = (ph3) concurrentHashMap.get(ex8Var);
        if (ph3Var == null) {
            ph3 ph3Var2 = new ph3();
            ph3Var2.a = 1;
            concurrentHashMap.put(ex8Var, ph3Var2);
        } else {
            ph3Var.a++;
        }
        ph3 ph3Var3 = (ph3) concurrentHashMap.get(ex8Var);
        ph3Var3.getClass();
        Integer num = (Integer) qh3Var.o.get(ex8Var.a);
        int intValue = (num == null || num.intValue() == -1) ? qh3Var.l : num.intValue();
        if (intValue == -1) {
            intValue = 13107200;
        }
        ph3Var3.c = intValue;
        ph3Var3.b = false;
        o0(this.b0.a.p() ? 4 : 2);
        iw8 iw8Var = this.b0;
        boolean z = iw8Var.l;
        A0(this.T.c(iw8Var.e, z), iw8Var.n, iw8Var.m, z);
        kd7 kd7Var = this.L;
        ArrayList arrayList = kd7Var.c;
        i4h.q(!kd7Var.l);
        for (int i = 0; i < arrayList.size(); i++) {
            jd7 jd7Var = (jd7) arrayList.get(i);
            kd7Var.e(jd7Var);
            kd7Var.h.add(jd7Var);
        }
        kd7Var.l = true;
        this.h.j(2);
    }

    public final void J(fw2 fw2Var) {
        q7b q7bVar;
        try {
            N(true, false, true, false);
            K();
            qh3 qh3Var = this.f;
            ex8 ex8Var = this.O;
            ConcurrentHashMap concurrentHashMap = qh3Var.p;
            ph3 ph3Var = (ph3) concurrentHashMap.get(ex8Var);
            if (ph3Var != null) {
                int i = ph3Var.a - 1;
                ph3Var.a = i;
                if (i == 0) {
                    concurrentHashMap.remove(ex8Var);
                    qh3Var.d();
                }
            }
            if (qh3Var.p.isEmpty()) {
                qh3Var.q = -1L;
            }
            n20 n20Var = this.T;
            n20Var.c = null;
            n20Var.a();
            n20Var.b(0);
            bj3 bj3Var = this.d;
            if (bj3Var.h != null) {
                i4h.p("DefaultTrackSelector is accessed on the wrong thread.", Thread.currentThread().equals(bj3Var.h));
            }
            if (Build.VERSION.SDK_INT >= 32 && (q7bVar = bj3Var.i) != null) {
                q7bVar.e();
                bj3Var.i = null;
            }
            bj3Var.a = null;
            bj3Var.b = null;
            o0(1);
        } finally {
            this.h.h();
            this.n.r();
            fw2Var.e();
        }
    }

    public final void K() {
        for (int i = 0; i < this.a.length; i++) {
            nj0 nj0Var = this.b[i];
            synchronized (nj0Var.a) {
                nj0Var.M = null;
            }
            bs9 bs9Var = this.a[i];
            nj0 nj0Var2 = bs9Var.a;
            i4h.q(nj0Var2.n == 0);
            nj0Var2.t();
            bs9Var.e = false;
            nj0 nj0Var3 = bs9Var.c;
            if (nj0Var3 != null) {
                i4h.q(nj0Var3.n == 0);
                nj0Var3.t();
                bs9Var.f = false;
            }
        }
    }

    public final void L(int i, int i2, c3b c3bVar) {
        this.c0.a(1);
        kd7 kd7Var = this.L;
        kd7Var.getClass();
        i4h.f(i >= 0 && i <= i2 && i2 <= kd7Var.c.size());
        kd7Var.k = c3bVar;
        kd7Var.f(i, i2);
        s(kd7Var.b(), false);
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
        float f = this.y.k().a;
        f77 f77Var = this.K;
        d77 d77Var = f77Var.i;
        d77 f2 = f77Var.f();
        wx6 wx6Var = null;
        d77 d77Var2 = d77Var;
        boolean z2 = true;
        while (d77Var2 != null && d77Var2.e) {
            iw8 iw8Var = this.b0;
            wx6 j = d77Var2.j(f, iw8Var.a, iw8Var.l);
            wx6 wx6Var2 = d77Var2 == this.K.i ? j : wx6Var;
            wx6 wx6Var3 = d77Var2.o;
            ge4[] ge4VarArr = (ge4[]) j.d;
            boolean z3 = false;
            if (((ge4[]) wx6Var3.d).length == ge4VarArr.length) {
                int i3 = 0;
                while (i3 < ge4VarArr.length) {
                    if (j.q(wx6Var3, i3)) {
                        i3++;
                        wx6Var2 = wx6Var2;
                        j = j;
                    }
                }
                wx6 wx6Var4 = wx6Var2;
                if (d77Var2 == f2) {
                    z2 = false;
                }
                d77Var2 = d77Var2.m;
                wx6Var = wx6Var4;
            }
            f77 f77Var2 = this.K;
            if (z2) {
                d77 d77Var3 = f77Var2.i;
                boolean z4 = (f77Var2.s(d77Var3) & 1) != 0;
                boolean[] zArr = new boolean[this.a.length];
                wx6Var2.getClass();
                long a = d77Var3.a(wx6Var2, this.b0.s, z4, zArr);
                iw8 iw8Var2 = this.b0;
                if (iw8Var2.e == 4 || a == iw8Var2.s) {
                    z = false;
                } else {
                    z = false;
                    z3 = true;
                }
                iw8 iw8Var3 = this.b0;
                boolean z5 = z;
                i = 4;
                this.b0 = v(iw8Var3.b, a, iw8Var3.c, iw8Var3.d, z3, 5);
                if (z3) {
                    P(a, true);
                }
                e();
                boolean[] zArr2 = new boolean[this.a.length];
                int i4 = z5;
                while (true) {
                    bs9[] bs9VarArr = this.a;
                    if (i4 >= bs9VarArr.length) {
                        break;
                    }
                    int c = bs9VarArr[i4].c();
                    zArr2[i4] = this.a[i4].j();
                    bs9 bs9Var = this.a[i4];
                    uaa uaaVar = d77Var3.c[i4];
                    rh3 rh3Var = this.y;
                    long j2 = this.q0;
                    boolean z6 = zArr[i4];
                    nj0 nj0Var = bs9Var.a;
                    if (bs9.k(nj0Var)) {
                        if (uaaVar != nj0Var.r) {
                            bs9Var.a(nj0Var, rh3Var);
                        } else if (z6) {
                            nj0Var.D(j2, z5, true);
                        }
                    }
                    nj0 nj0Var2 = bs9Var.c;
                    if (nj0Var2 != null && bs9.k(nj0Var2)) {
                        if (uaaVar != nj0Var2.r) {
                            bs9Var.a(nj0Var2, rh3Var);
                        } else if (z6) {
                            nj0Var2.D(j2, z5, true);
                        }
                    }
                    if (c - this.a[i4].c() > 0) {
                        F(i4, z5);
                    }
                    this.o0 -= c - this.a[i4].c();
                    i4++;
                }
                i(this.q0, zArr2);
                Z(d77Var3);
            } else {
                i = 4;
                f77Var2.s(d77Var2);
                if (d77Var2.e) {
                    long max = Math.max(d77Var2.g.b, this.q0 - d77Var2.p);
                    if (this.S) {
                        int i5 = 0;
                        while (true) {
                            bs9[] bs9VarArr2 = this.a;
                            if (i5 < bs9VarArr2.length) {
                                if (this.K.k[i5] == d77Var2 && bs9VarArr2[i5].h(d77Var2)) {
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
                    d77Var2.a(j, max, false, new boolean[d77Var2.j.length]);
                    r(true);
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
            r(true);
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
        awd awdVar;
        awd awdVar2;
        xc7 xc7Var;
        w5e w5eVar;
        wx6 wx6Var;
        List list;
        this.h.i(2);
        this.Y = false;
        if (this.Z != null) {
            this.c0.a(1);
            this.Z = null;
        }
        this.u0 = null;
        D0(false, true);
        rh3 rh3Var = this.y;
        rh3Var.b = false;
        ej2 ej2Var = (ej2) rh3Var.c;
        if (ej2Var.c) {
            ej2Var.b(ej2Var.o());
            ej2Var.c = false;
        }
        this.q0 = 1000000000000L;
        for (int i = 0; i < this.a.length; i++) {
            try {
                f(i);
            } catch (cd4 | RuntimeException e) {
                rmf.e("ExoPlayerImplInternal", "Disable failed.", e);
            }
        }
        this.x0 = -9223372036854775807L;
        if (z) {
            for (bs9 bs9Var : this.a) {
                try {
                    bs9Var.n();
                } catch (RuntimeException e2) {
                    rmf.e("ExoPlayerImplInternal", "Reset failed.", e2);
                }
            }
        }
        this.o0 = 0;
        iw8 iw8Var = this.b0;
        xc7 xc7Var2 = iw8Var.b;
        long j4 = iw8Var.s;
        if (!this.b0.b.c()) {
            iw8 iw8Var2 = this.b0;
            xvd xvdVar = this.w;
            xc7 xc7Var3 = iw8Var2.b;
            awd awdVar3 = iw8Var2.a;
            if (!awdVar3.p() && !awdVar3.g(xc7Var3.a, xvdVar).f) {
                j = this.b0.s;
                if (z2) {
                    j2 = j4;
                    j3 = j;
                    z5 = false;
                } else {
                    this.p0 = null;
                    Pair k = k(this.b0.a);
                    xc7Var2 = (xc7) k.first;
                    long longValue = ((Long) k.second).longValue();
                    z5 = xc7Var2.equals(this.b0.b) ? false : true;
                    j2 = longValue;
                    j3 = -9223372036854775807L;
                }
                this.K.b();
                this.i0 = false;
                awdVar = this.b0.a;
                if (z3 || !(awdVar instanceof nx8)) {
                    awdVar2 = awdVar;
                } else {
                    nx8 nx8Var = (nx8) awdVar;
                    c3b c3bVar = this.L.k;
                    awd[] awdVarArr = nx8Var.k;
                    awd[] awdVarArr2 = new awd[awdVarArr.length];
                    for (int i2 = 0; i2 < awdVarArr.length; i2++) {
                        awdVarArr2[i2] = new mx8(awdVarArr[i2]);
                    }
                    awdVar2 = new nx8(awdVarArr2, nx8Var.l, c3bVar);
                    if (xc7Var2.b != -1) {
                        awdVar2.g(xc7Var2.a, this.w);
                        int i3 = this.w.c;
                        zvd zvdVar = this.s;
                        awdVar2.m(i3, zvdVar, 0L);
                        if (zvdVar.a()) {
                            xc7Var = new xc7(xc7Var2.d, xc7Var2.a);
                            iw8 iw8Var3 = this.b0;
                            int i4 = iw8Var3.e;
                            cd4 cd4Var = z4 ? null : iw8Var3.f;
                            if (z5) {
                                w5eVar = w5e.d;
                                wx6Var = this.e;
                                vv4 vv4Var = t06.b;
                                list = tq9.e;
                            } else {
                                w5eVar = iw8Var3.h;
                                wx6Var = iw8Var3.i;
                                list = iw8Var3.j;
                            }
                            this.b0 = new iw8(awdVar2, xc7Var, j3, j2, i4, cd4Var, false, w5eVar, wx6Var, list, xc7Var, iw8Var3.l, iw8Var3.m, iw8Var3.n, iw8Var3.o, j2, 0L, j2, 0L, false);
                            if (z3) {
                                f77 f77Var = this.K;
                                if (!f77Var.q.isEmpty()) {
                                    ArrayList arrayList = new ArrayList();
                                    for (int i5 = 0; i5 < f77Var.q.size(); i5++) {
                                        ((d77) f77Var.q.get(i5)).i();
                                    }
                                    f77Var.q = arrayList;
                                    f77Var.m = null;
                                    f77Var.p();
                                }
                                kd7 kd7Var = this.L;
                                HashMap hashMap = kd7Var.g;
                                for (id7 id7Var : hashMap.values()) {
                                    try {
                                        id7Var.a.p(id7Var.b);
                                    } catch (RuntimeException e3) {
                                        rmf.e("MediaSourceList", "Failed to release child source.", e3);
                                    }
                                    kj0 kj0Var = id7Var.a;
                                    hd7 hd7Var = id7Var.c;
                                    kj0Var.s(hd7Var);
                                    id7Var.a.r(hd7Var);
                                }
                                hashMap.clear();
                                kd7Var.h.clear();
                                kd7Var.l = false;
                                return;
                            }
                            return;
                        }
                    }
                }
                xc7Var = xc7Var2;
                iw8 iw8Var32 = this.b0;
                int i42 = iw8Var32.e;
                if (z4) {
                }
                if (z5) {
                }
                this.b0 = new iw8(awdVar2, xc7Var, j3, j2, i42, cd4Var, false, w5eVar, wx6Var, list, xc7Var, iw8Var32.l, iw8Var32.m, iw8Var32.n, iw8Var32.o, j2, 0L, j2, 0L, false);
                if (z3) {
                }
            }
        }
        j = this.b0.c;
        if (z2) {
        }
        this.K.b();
        this.i0 = false;
        awdVar = this.b0.a;
        if (z3) {
        }
        awdVar2 = awdVar;
        xc7Var = xc7Var2;
        iw8 iw8Var322 = this.b0;
        int i422 = iw8Var322.e;
        if (z4) {
        }
        if (z5) {
        }
        this.b0 = new iw8(awdVar2, xc7Var, j3, j2, i422, cd4Var, false, w5eVar, wx6Var, list, xc7Var, iw8Var322.l, iw8Var322.m, iw8Var322.n, iw8Var322.o, j2, 0L, j2, 0L, false);
        if (z3) {
        }
    }

    public final void O() {
        d77 d77Var = this.K.i;
        this.f0 = d77Var != null && d77Var.g.h && this.e0;
    }

    public final void P(long j, boolean z) {
        d77 d77Var = this.K.i;
        long j2 = j + (d77Var == null ? 1000000000000L : d77Var.p);
        this.q0 = j2;
        ((ej2) this.y.c).b(j2);
        for (bs9 bs9Var : this.a) {
            long j3 = this.q0;
            nj0 d = bs9Var.d(d77Var);
            if (d != null) {
                d.D(j3, false, z);
            }
        }
        for (d77 d77Var2 = r0.i; d77Var2 != null; d77Var2 = d77Var2.m) {
            for (ge4 ge4Var : (ge4[]) d77Var2.o.d) {
                if (ge4Var != null) {
                    ge4Var.s();
                }
            }
        }
    }

    public final void Q(awd awdVar, awd awdVar2) {
        if (awdVar.p() && awdVar2.p()) {
            return;
        }
        ArrayList arrayList = this.H;
        int size = arrayList.size() - 1;
        if (size < 0) {
            Collections.sort(arrayList);
        } else {
            sw2.u(arrayList.get(size));
            throw null;
        }
    }

    public final void T(long j) {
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
        for (bs9 bs9Var : this.a) {
            long j3 = this.q0;
            long j4 = this.r0;
            nj0 nj0Var = bs9Var.c;
            nj0 nj0Var2 = bs9Var.a;
            long g = bs9.k(nj0Var2) ? nj0Var2.g(j3, j4) : Long.MAX_VALUE;
            if (nj0Var != null && nj0Var.n != 0) {
                g = Math.min(g, nj0Var.g(j3, j4));
            }
            r2 = Math.min(r2, ghe.n0(g));
        }
        if (this.b0.m()) {
            d77 d77Var = this.K.i;
            if ((d77Var != null ? d77Var.m : null) != null) {
                if ((ghe.X(r2) * this.b0.o.a) + this.q0 >= r1.e()) {
                    r2 = Math.min(r2, j2);
                }
            }
        }
        this.h.a.sendEmptyMessageAtTime(2, j + r2);
    }

    public final void U(boolean z) {
        xc7 xc7Var = this.K.i.g.a;
        long W = W(xc7Var, this.b0.s, true, false);
        if (W != this.b0.s) {
            iw8 iw8Var = this.b0;
            this.b0 = v(xc7Var, W, iw8Var.c, iw8Var.d, z, 5);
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
    public final void V(ce4 ce4Var) {
        xc7 u;
        boolean z;
        long j;
        long j2;
        boolean z2;
        xc7 xc7Var;
        long j3;
        long j4;
        long j5;
        long j6;
        iw8 iw8Var;
        int i;
        long j7;
        int i2;
        long j8;
        xc7 xc7Var2;
        long j9;
        long W;
        iw8 iw8Var2;
        xc7 xc7Var3;
        awd awdVar;
        long j10;
        de4 de4Var = this;
        if (de4Var.Y) {
            if (de4Var.Z != null) {
                de4Var.a0++;
                de4Var.c0.a(1);
            }
            de4Var.Z = ce4Var;
            return;
        }
        de4Var.c0.a(1);
        Pair R = R(de4Var.b0.a, ce4Var, true, de4Var.j0, de4Var.k0, de4Var.s, de4Var.w);
        if (R == null) {
            Pair k = de4Var.k(de4Var.b0.a);
            u = (xc7) k.first;
            j2 = ((Long) k.second).longValue();
            z = !de4Var.b0.a.p();
            j = -9223372036854775807L;
        } else {
            Object obj = R.first;
            long longValue = ((Long) R.second).longValue();
            long j11 = ce4Var.c == -9223372036854775807L ? -9223372036854775807L : longValue;
            f77 f77Var = de4Var.K;
            iw8 iw8Var3 = de4Var.b0;
            u = f77Var.u(iw8Var3, iw8Var3.a, obj, longValue, true, false);
            if (u.c()) {
                de4Var.b0.a.g(u.a, de4Var.w);
                if (de4Var.w.e(u.b) == u.c) {
                    de4Var.w.getClass();
                    ha haVar = ha.c;
                }
                de4Var.w.getClass();
                ha.c.a(u.b).getClass();
                z = true;
                j = Math.max(j11, 0L);
                j2 = 0;
            } else {
                z = ce4Var.c == -9223372036854775807L;
                j = j11;
                j2 = longValue;
            }
        }
        try {
            try {
                if (de4Var.b0.a.p()) {
                    de4Var.p0 = ce4Var;
                } else {
                    iw8 iw8Var4 = de4Var.b0;
                    if (R == null) {
                        if (iw8Var4.e != 1) {
                            de4Var.o0(4);
                        }
                        de4Var.N(false, true, false, true);
                    } else {
                        try {
                            if (u.equals(iw8Var4.b)) {
                                try {
                                    d77 d77Var = de4Var.K.i;
                                    if (d77Var == null || !d77Var.e || j2 == 0) {
                                        j6 = j2;
                                    } else {
                                        bz6 bz6Var = d77Var.a;
                                        long j12 = de4Var.s.l;
                                        if (de4Var.X && j12 != -9223372036854775807L) {
                                            de4Var.W.getClass();
                                        }
                                        j6 = bz6Var.i(j2, de4Var.V);
                                    }
                                    if (ghe.n0(j6) == ghe.n0(de4Var.b0.s) && ((i = (iw8Var = de4Var.b0).e) == 2 || i == 3)) {
                                        j7 = iw8Var.s;
                                        i2 = 2;
                                        j8 = j7;
                                        z2 = z;
                                        xc7Var2 = u;
                                        j9 = j;
                                        de4Var.b0 = de4Var.v(xc7Var2, j7, j9, j8, z2, i2);
                                    }
                                    z2 = z;
                                    xc7Var = u;
                                    j5 = j;
                                } catch (Throwable th) {
                                    th = th;
                                    z2 = z;
                                    xc7Var = u;
                                    j5 = j;
                                    j3 = j5;
                                    j4 = j2;
                                    de4Var.b0 = de4Var.v(xc7Var, j4, j3, j4, z2, 2);
                                    throw th;
                                }
                            } else {
                                z2 = z;
                                xc7Var = u;
                                j5 = j;
                                j6 = j2;
                            }
                            de4Var.C0(awdVar, xc7Var3, awdVar, iw8Var2.b, j10, true);
                            xc7Var2 = xc7Var3;
                            j9 = j10;
                            j7 = W;
                            i2 = 2;
                            j8 = j7;
                            de4Var = this;
                            de4Var.b0 = de4Var.v(xc7Var2, j7, j9, j8, z2, i2);
                        } catch (Throwable th2) {
                            th = th2;
                            xc7Var = xc7Var3;
                            j3 = j10;
                            j4 = W;
                            de4Var.b0 = de4Var.v(xc7Var, j4, j3, j4, z2, 2);
                            throw th;
                        }
                        W = de4Var.W(xc7Var, j6, de4Var.y(), de4Var.b0.e == 4);
                        z2 |= j2 != W;
                        iw8Var2 = de4Var.b0;
                        xc7Var3 = xc7Var;
                        awdVar = iw8Var2.a;
                        j10 = j5;
                    }
                }
                z2 = z;
                xc7Var2 = u;
                j7 = j2;
                j9 = j;
                i2 = 2;
                j8 = j7;
                de4Var = this;
                de4Var.b0 = de4Var.v(xc7Var2, j7, j9, j8, z2, i2);
            } catch (Throwable th3) {
                th = th3;
                z2 = z;
                xc7Var = u;
                j4 = j2;
                j3 = j;
            }
        } catch (Throwable th4) {
            th = th4;
            z2 = z;
            xc7Var = u;
            j3 = j;
        }
    }

    public final long W(xc7 xc7Var, long j, boolean z, boolean z2) {
        f77 f77Var;
        byte b;
        w0();
        boolean z3 = true;
        D0(false, true);
        if (z2 || this.b0.e == 3) {
            o0(2);
        }
        d77 d77Var = this.K.i;
        d77 d77Var2 = d77Var;
        while (d77Var2 != null && !xc7Var.equals(d77Var2.g.a)) {
            d77Var2 = d77Var2.m;
        }
        if (z || d77Var != d77Var2 || (d77Var2 != null && d77Var2.p + j < 0)) {
            for (int i = 0; i < this.a.length; i++) {
                f(i);
            }
            this.x0 = -9223372036854775807L;
            if (d77Var2 != null) {
                while (true) {
                    f77Var = this.K;
                    if (f77Var.i == d77Var2) {
                        break;
                    }
                    f77Var.a();
                }
                f77Var.s(d77Var2);
                d77Var2.p = 1000000000000L;
                i4h.q(!y());
                i(this.K.d().e(), new boolean[this.a.length]);
                Z(d77Var2);
            }
        }
        e();
        if (this.X) {
            for (bs9 bs9Var : this.a) {
                if (bs9Var.j() && ((b = bs9Var.a.b) == 2 || b == 4)) {
                    this.Y = true;
                    break;
                }
            }
        }
        f77 f77Var2 = this.K;
        if (d77Var2 != null) {
            f77Var2.s(d77Var2);
            if (!d77Var2.e) {
                d77Var2.g = d77Var2.g.b(j, -9223372036854775807L);
            } else if (d77Var2.f) {
                if (this.X) {
                    this.W.getClass();
                    if (!this.b0.a.p() && d77Var2.g.a.equals(this.b0.b)) {
                        long j2 = d77Var2.p + j;
                        boolean z4 = true;
                        for (bs9 bs9Var2 : this.a) {
                            if (bs9Var2.j()) {
                                nj0 d = bs9Var2.d(d77Var2);
                                z4 &= d != null && d.I(j2);
                            }
                        }
                        if (z4) {
                            bz6 bz6Var = d77Var2.a;
                            long j3 = this.b0.s;
                            bha bhaVar = bha.e;
                            if (bz6Var.i(j3, bhaVar) == d77Var2.a.i(j, bhaVar)) {
                                z3 = false;
                            }
                        }
                    }
                }
                j = d77Var2.a.l(j);
                d77Var2.a.m(j - this.x);
            }
            P(j, z3);
            B();
        } else {
            f77Var2.b();
            P(j, true);
        }
        r(false);
        this.h.j(2);
        return j;
    }

    public final void X(ix8 ix8Var) {
        ix8Var.getClass();
        a1c a1cVar = this.h;
        if (ix8Var.e != this.r) {
            a1cVar.c(15, ix8Var).b();
            return;
        }
        synchronized (ix8Var) {
        }
        try {
            ix8Var.a.d(ix8Var.c, ix8Var.d);
            ix8Var.a(true);
            int i = this.b0.e;
            if (i == 3 || i == 2) {
                a1cVar.j(2);
            }
        } catch (Throwable th) {
            ix8Var.a(true);
            throw th;
        }
    }

    public final void Y(ix8 ix8Var) {
        Looper looper = ix8Var.e;
        if (looper.getThread().isAlive()) {
            this.I.a(looper, null).f(new g24(this, ix8Var));
        } else {
            rmf.g("TAG", "Trying to send message on a dead thread.");
            ix8Var.a(false);
        }
    }

    public final void Z(d77 d77Var) {
        for (int i = 0; i < this.a.length; i++) {
            d77Var.h[i] = true;
        }
    }

    @Override // zje
    public final void a(long j, long j2, cx4 cx4Var, MediaFormat mediaFormat) {
        if (this.Y) {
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
    public final void a0(c20 c20Var, boolean z) {
        byte b;
        q7b q7bVar;
        de4 de4Var;
        bj3 bj3Var = this.d;
        if (!bj3Var.j.equals(c20Var)) {
            bj3Var.j = c20Var;
            if (bj3Var.g.A0 && Build.VERSION.SDK_INT >= 32 && (q7bVar = bj3Var.i) != null && q7bVar.b && (de4Var = bj3Var.a) != null) {
                de4Var.h.c(10, null).b();
            }
        }
        if (!z) {
            c20Var = null;
        }
        n20 n20Var = this.T;
        if (!Objects.equals(n20Var.d, c20Var)) {
            n20Var.d = c20Var;
            if (c20Var != null) {
                int i = c20Var.c;
                b = 3;
                switch (i) {
                    case 0:
                        rmf.g("AudioFocusManager", "Specify a proper usage in the audio attributes for audio focus handling. Using AUDIOFOCUS_GAIN by default.");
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
                        g19.q(i, "Unidentified audio usage: ", "AudioFocusManager");
                        break;
                    case 16:
                        b = 4;
                        break;
                }
                n20Var.f = b;
                i4h.e("Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.", b != 1 || b == 0);
            }
            b = 0;
            n20Var.f = b;
            i4h.e("Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.", b != 1 || b == 0);
        }
        iw8 iw8Var = this.b0;
        boolean z2 = iw8Var.l;
        A0(n20Var.c(iw8Var.e, z2), iw8Var.n, iw8Var.m, z2);
    }

    public final void b(yd4 yd4Var, int i) {
        this.c0.a(1);
        kd7 kd7Var = this.L;
        if (i == -1) {
            i = kd7Var.c.size();
        }
        s(kd7Var.a(i, yd4Var.a, yd4Var.b), false);
    }

    @Override // qqa
    public final void b0(rqa rqaVar) {
        this.h.c(9, (c77) rqaVar).b();
    }

    public final void c() {
        for (bs9 bs9Var : this.a) {
            bda bdaVar = this.X ? this.W : null;
            bs9Var.a.d(18, bdaVar);
            nj0 nj0Var = bs9Var.c;
            if (nj0Var != null) {
                nj0Var.d(18, bdaVar);
            }
        }
    }

    public final void c0(int i) {
        for (bs9 bs9Var : this.a) {
            nj0 nj0Var = bs9Var.a;
            byte b = nj0Var.b;
            if (b == 1 || b == 2) {
                nj0Var.d(10, Integer.valueOf(i));
                nj0 nj0Var2 = bs9Var.c;
                if (nj0Var2 != null) {
                    nj0Var2.d(10, Integer.valueOf(i));
                }
            }
        }
    }

    public final boolean d() {
        if (this.S) {
            for (bs9 bs9Var : this.a) {
                if (bs9Var.g()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void d0(boolean z, fw2 fw2Var) {
        if (this.l0 != z) {
            this.l0 = z;
            if (!z) {
                for (bs9 bs9Var : this.a) {
                    bs9Var.n();
                }
            }
        }
        if (fw2Var != null) {
            fw2Var.e();
        }
    }

    public final void e() {
        nj0 nj0Var;
        if (this.S && d()) {
            for (bs9 bs9Var : this.a) {
                int c = bs9Var.c();
                rh3 rh3Var = this.y;
                if (bs9Var.g()) {
                    byte b = bs9Var.d;
                    byte b2 = 1;
                    boolean z = b == 5 || b == 2;
                    if (b != 5 && b != 3) {
                        b2 = 0;
                    }
                    if (z) {
                        try {
                            nj0Var = bs9Var.a;
                        } catch (RuntimeException e) {
                            rmf.e("RendererHolder", "Disable prewarming failed.", e);
                        }
                    } else {
                        nj0Var = bs9Var.c;
                        nj0Var.getClass();
                    }
                    bs9Var.a(nj0Var, rh3Var);
                    try {
                        bs9Var.l(z);
                    } catch (RuntimeException e2) {
                        rmf.e("RendererHolder", "Reset prewarming failed.", e2);
                    }
                    bs9Var.d = b2;
                }
                this.o0 -= c - bs9Var.c();
            }
            this.x0 = -9223372036854775807L;
        }
    }

    public final void e0(wd4 wd4Var) {
        for (bs9 bs9Var : this.a) {
            nj0 nj0Var = bs9Var.a;
            if (nj0Var.b == 4) {
                nj0Var.d(23, wd4Var);
                nj0 nj0Var2 = bs9Var.c;
                if (nj0Var2 != null) {
                    nj0Var2.d(23, wd4Var);
                }
            }
        }
    }

    public final void f(int i) {
        bs9[] bs9VarArr = this.a;
        int c = bs9VarArr[i].c();
        bs9 bs9Var = bs9VarArr[i];
        nj0 nj0Var = bs9Var.a;
        rh3 rh3Var = this.y;
        bs9Var.a(nj0Var, rh3Var);
        nj0 nj0Var2 = bs9Var.c;
        if (nj0Var2 != null) {
            byte b = bs9Var.d;
            boolean z = true;
            if (b != 5 && b != 1 && b != 3) {
                z = false;
            }
            bs9Var.a(nj0Var2, rh3Var);
            bs9Var.l(false);
            if (z) {
                nj0 nj0Var3 = bs9Var.a;
                nj0Var2.getClass();
                nj0Var2.d(17, nj0Var3);
            }
        }
        bs9Var.d = (byte) 0;
        F(i, false);
        this.o0 -= c;
    }

    public final void f0(yd4 yd4Var) {
        this.c0.a(1);
        int i = yd4Var.c;
        c3b c3bVar = yd4Var.b;
        ArrayList arrayList = yd4Var.a;
        if (i != -1) {
            this.p0 = new ce4(new nx8(arrayList, c3bVar), yd4Var.c, yd4Var.d);
        }
        kd7 kd7Var = this.L;
        ArrayList arrayList2 = kd7Var.c;
        kd7Var.f(0, arrayList2.size());
        s(kd7Var.a(arrayList2.size(), arrayList, c3bVar), false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:489:0x088a, code lost:
    
        if (r4 >= r5.c) goto L468;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x02f9, code lost:
    
        if (((long) ((r4.e() - r30.q0) / r30.y.k().a)) <= r18) goto L151;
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
        iw8 iw8Var;
        long j3;
        boolean z4;
        boolean z5;
        long j4;
        boolean z6;
        boolean z7;
        iw8 iw8Var2;
        int i2;
        byte b;
        long j5;
        e77 e;
        d77 d77Var;
        long j6;
        int i3;
        d77 d;
        d77 d2;
        byte b2;
        bs9[] bs9VarArr;
        f77 f77Var;
        boolean z8;
        d77 d77Var2;
        d77 d77Var3;
        int i4;
        d77 a;
        boolean z9;
        byte b3;
        int i5;
        int i6;
        int i7;
        boolean z10;
        d77[] d77VarArr;
        byte b4;
        d77 d77Var4;
        byte b5;
        byte b6;
        d77 c;
        d77 d77Var5;
        boolean z11;
        wx6 wx6Var;
        long j7;
        boolean z12;
        this.I.getClass();
        long uptimeMillis = SystemClock.uptimeMillis();
        this.h.i(2);
        iw8 iw8Var3 = this.b0;
        int i8 = iw8Var3.e;
        if (i8 == 1 || i8 == 4) {
            return;
        }
        int i9 = 0;
        if (iw8Var3.a.p() || !this.L.l) {
            j = uptimeMillis;
            i = 5;
        } else {
            this.K.r(this.q0);
            f77 f77Var2 = this.K;
            d77 d77Var6 = f77Var2.l;
            if (d77Var6 == null || (!d77Var6.g.i && d77Var6.g() && f77Var2.l.g.e != -9223372036854775807L && f77Var2.n < 100)) {
                f77 f77Var3 = this.K;
                long j8 = this.q0;
                iw8 iw8Var4 = this.b0;
                j5 = -9223372036854775807L;
                d77 d77Var7 = f77Var3.l;
                if (d77Var7 == null) {
                    j = uptimeMillis;
                    e = f77Var3.h(iw8Var4.a, iw8Var4.b, iw8Var4.c, iw8Var4.s, -9223372036854775807L);
                } else {
                    j = uptimeMillis;
                    e = f77Var3.e(iw8Var4.a, d77Var7, j8);
                }
                if (e != null) {
                    f77 f77Var4 = this.K;
                    d77 d77Var8 = f77Var4.l;
                    long j9 = d77Var8 == null ? 1000000000000L : (d77Var8.p + d77Var8.g.e) - e.b;
                    int i10 = 0;
                    while (true) {
                        if (i10 >= f77Var4.q.size()) {
                            d77Var = null;
                            break;
                        }
                        e77 e77Var = ((d77) f77Var4.q.get(i10)).g;
                        long j10 = e77Var.e;
                        long j11 = e.e;
                        if ((j10 == -9223372036854775807L || j10 == j11) && e77Var.b == e.b && e77Var.a.equals(e.a)) {
                            d77Var = (d77) f77Var4.q.remove(i10);
                            break;
                        }
                        i10++;
                    }
                    if (d77Var == null) {
                        de4 de4Var = (de4) f77Var4.e.b;
                        nj0[] nj0VarArr = de4Var.b;
                        bj3 bj3Var = de4Var.d;
                        qh3 qh3Var = de4Var.f;
                        ex8 ex8Var = de4Var.O;
                        qh3Var.getClass();
                        t63 t63Var = new t63(qh3Var, ex8Var);
                        kd7 kd7Var = de4Var.L;
                        wx6 wx6Var2 = de4Var.e;
                        de4Var.w0.getClass();
                        d77Var = new d77(nj0VarArr, j9, bj3Var, t63Var, kd7Var, e, wx6Var2);
                    } else {
                        d77Var.g = e;
                        d77Var.p = j9;
                    }
                    d77 d77Var9 = f77Var4.l;
                    if (d77Var9 == null) {
                        f77Var4.i = d77Var;
                        Arrays.fill(f77Var4.j, d77Var);
                        Arrays.fill(f77Var4.k, d77Var);
                    } else if (d77Var != d77Var9.m) {
                        d77Var9.b();
                        d77Var9.m = d77Var;
                        d77Var9.c();
                    }
                    f77Var4.o = null;
                    f77Var4.l = d77Var;
                    f77Var4.n++;
                    f77Var4.q();
                    if (!d77Var.d) {
                        long j12 = e.b;
                        d77Var.d = true;
                        d77Var.a.q(this, j12);
                    } else if (d77Var.e) {
                        this.h.c(8, d77Var.a).b();
                    }
                    if (this.K.i == d77Var) {
                        P(e.b, true);
                    }
                    r(false);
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
            f77 f77Var5 = this.K;
            long j13 = 10000000;
            if (!this.f0 && this.S && !this.y0 && !d() && (c = f77Var5.c()) != null && c == f77Var5.d() && (d77Var5 = c.m) != null && (z11 = d77Var5.e)) {
                i4h.q(z11);
                if (((long) ((d77Var5.e() - this.q0) / this.y.k().a)) > 10000000) {
                    j6 = 10000000;
                    i3 = 0;
                } else {
                    int i11 = 0;
                    while (true) {
                        d77[] d77VarArr2 = f77Var5.k;
                        if (i11 >= d77VarArr2.length) {
                            break;
                        }
                        d77 d77Var10 = d77VarArr2[i11];
                        d77Var10.getClass();
                        d77VarArr2[i11] = d77Var10.m;
                        f77Var5.q();
                        i11++;
                    }
                    bs9[] bs9VarArr2 = this.a;
                    i9 = 0;
                    d77 c2 = f77Var5.c();
                    if (c2 != null) {
                        wx6 wx6Var3 = c2.o;
                        boolean z13 = false;
                        while (i9 < bs9VarArr2.length) {
                            if (wx6Var3.r(i9)) {
                                bs9 bs9Var = bs9VarArr2[i9];
                                if (bs9Var.c == null || bs9Var.g()) {
                                    wx6Var = wx6Var3;
                                    j7 = j13;
                                    z12 = false;
                                } else {
                                    bs9 bs9Var2 = bs9VarArr2[i9];
                                    i4h.q(!bs9Var2.g());
                                    if (bs9.k(bs9Var2.a)) {
                                        bs9Var2.d = (byte) 4;
                                    } else {
                                        nj0 nj0Var = bs9Var2.c;
                                        if (nj0Var != null && nj0Var.n != 0) {
                                            bs9Var2.d = (byte) 5;
                                        } else if (bs9Var2.d == 0) {
                                            bs9Var2.d = (byte) 2;
                                        } else {
                                            bs9Var2.d = (byte) 3;
                                        }
                                    }
                                    wx6Var = wx6Var3;
                                    j7 = j13;
                                    z12 = false;
                                    h(c2, i9, false, c2.e());
                                }
                            } else {
                                wx6Var = wx6Var3;
                                j7 = j13;
                                z12 = z13;
                            }
                            i9++;
                            z13 = z12;
                            wx6Var3 = wx6Var;
                            j13 = j7;
                        }
                        j6 = j13;
                        boolean z14 = z13;
                        i3 = z14;
                        if (d()) {
                            this.x0 = c2.a.o();
                            i3 = z14;
                            if (!c2.g()) {
                                f77Var5.s(c2);
                                r(z14);
                                B();
                                i3 = z14;
                            }
                        }
                    }
                }
                boolean z15 = this.S;
                bs9[] bs9VarArr3 = this.a;
                f77 f77Var6 = this.K;
                d = f77Var6.d();
                if (d != null) {
                    if (d.m != null && !this.f0) {
                        d77 d3 = f77Var6.d();
                        if (d3.e) {
                            bs9[] bs9VarArr4 = this.a;
                            int length = bs9VarArr4.length;
                            int i12 = i3;
                            while (true) {
                                if (i12 < length) {
                                    bs9 bs9Var3 = bs9VarArr4[i12];
                                    if (!bs9Var3.e(d3, bs9Var3.a) || !bs9Var3.e(d3, bs9Var3.c)) {
                                        break;
                                    } else {
                                        i12++;
                                    }
                                } else if (!d() || f77Var6.c() != f77Var6.d()) {
                                    d77 d77Var11 = d.m;
                                    if (d77Var11.e || this.q0 >= d77Var11.e()) {
                                        boolean z16 = d.m.e;
                                        if (z16) {
                                            i4h.q(z16);
                                        }
                                        wx6 wx6Var4 = d.o;
                                        int i13 = i3;
                                        while (true) {
                                            d77VarArr = f77Var6.j;
                                            if (i13 >= d77VarArr.length) {
                                                break;
                                            }
                                            d77[] d77VarArr3 = f77Var6.k;
                                            d77 d77Var12 = d77VarArr3[i13];
                                            d77 d77Var13 = d77VarArr[i13];
                                            if (d77Var12 == d77Var13) {
                                                d77Var13.getClass();
                                                d77VarArr3[i13] = d77Var13.m;
                                            }
                                            d77 d77Var14 = d77VarArr[i13];
                                            d77Var14.getClass();
                                            d77VarArr[i13] = d77Var14.m;
                                            f77Var6.q();
                                            d77VarArr[i13].getClass();
                                            i13++;
                                        }
                                        d77 d77Var15 = d77VarArr[i3];
                                        d77Var15.getClass();
                                        wx6 wx6Var5 = d77Var15.o;
                                        awd awdVar = this.b0.a;
                                        long j14 = j5;
                                        C0(awdVar, d77Var15.g.a, awdVar, d.g.a, -9223372036854775807L, false);
                                        if (d77Var15.e && ((z15 && this.x0 != j14) || d77Var15.a.o() != j14)) {
                                            this.x0 = j14;
                                            boolean z17 = z15 && !this.y0;
                                            if (z17) {
                                                int i14 = 0;
                                                while (true) {
                                                    if (i14 >= bs9VarArr3.length) {
                                                        break;
                                                    }
                                                    boolean r = wx6Var5.r(i14);
                                                    ge4[] ge4VarArr = (ge4[]) wx6Var5.d;
                                                    if (r && bs9VarArr3[i14].a.b != -2 && !vt7.a(ge4VarArr[i14].n().t, ge4VarArr[i14].n().l) && !bs9VarArr3[i14].g()) {
                                                        z17 = false;
                                                        break;
                                                    }
                                                    i14++;
                                                }
                                            }
                                            if (!z17) {
                                                long e2 = d77Var15.e();
                                                int length2 = bs9VarArr3.length;
                                                int i15 = 0;
                                                while (i15 < length2) {
                                                    bs9 bs9Var4 = bs9VarArr3[i15];
                                                    nj0 nj0Var2 = bs9Var4.c;
                                                    nj0 nj0Var3 = bs9Var4.a;
                                                    if (bs9.k(nj0Var3) && (b6 = bs9Var4.d) != 5 && b6 != 2) {
                                                        bs9.o(nj0Var3, e2);
                                                    }
                                                    if (nj0Var2 == null || nj0Var2.n == 0 || (b5 = bs9Var4.d) == 4 || b5 == 3) {
                                                        d77Var4 = d77Var15;
                                                    } else {
                                                        d77Var4 = d77Var15;
                                                        bs9.o(nj0Var2, e2);
                                                    }
                                                    i15++;
                                                    d77Var15 = d77Var4;
                                                }
                                                d77 d77Var16 = d77Var15;
                                                if (!d77Var16.g()) {
                                                    f77Var6.s(d77Var16);
                                                    r(false);
                                                    B();
                                                }
                                            }
                                        }
                                        for (bs9 bs9Var5 : bs9VarArr3) {
                                            long e3 = d77Var15.e();
                                            nj0 nj0Var4 = bs9Var5.a;
                                            int i16 = bs9Var5.b;
                                            boolean r2 = wx6Var4.r(i16);
                                            boolean r3 = wx6Var5.r(i16);
                                            nj0 nj0Var5 = bs9Var5.c;
                                            if (nj0Var5 == null || (b4 = bs9Var5.d) == 4 || b4 == 3 || (b4 == 0 && bs9.k(nj0Var4))) {
                                                nj0Var5 = nj0Var4;
                                            }
                                            if (r2 && !nj0Var5.H) {
                                                boolean z18 = nj0Var4.b == -2;
                                                as9 as9Var = ((as9[]) wx6Var4.c)[i16];
                                                as9 as9Var2 = ((as9[]) wx6Var5.c)[i16];
                                                if (!r3 || !Objects.equals(as9Var2, as9Var) || z18 || bs9Var5.g()) {
                                                    bs9.o(nj0Var5, e3);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else if (d.g.i || this.f0) {
                        for (bs9 bs9Var6 : bs9VarArr3) {
                            if (bs9Var6.i(d)) {
                                nj0 d4 = bs9Var6.d(d);
                                d4.getClass();
                                if (d4.j()) {
                                    long j15 = d.g.e;
                                    long j16 = (j15 == j5 || j15 == Long.MIN_VALUE) ? j5 : j15 + d.p;
                                    nj0 d5 = bs9Var6.d(d);
                                    d5.getClass();
                                    bs9.o(d5, j16);
                                }
                            }
                        }
                    }
                }
                f77 f77Var7 = this.K;
                d2 = f77Var7.d();
                if (d2 != null && f77Var7.i != d2) {
                    for (i7 = 0; i7 < this.a.length; i7++) {
                        if (!d2.h[i7]) {
                            d77 d6 = f77Var7.d();
                            wx6 wx6Var6 = d6.o;
                            bs9[] bs9VarArr5 = this.a;
                            boolean z19 = true;
                            for (bs9 bs9Var7 : bs9VarArr5) {
                                int c3 = bs9Var7.c();
                                rh3 rh3Var = this.y;
                                int m = bs9Var7.m(bs9Var7.a, d6, wx6Var6, rh3Var);
                                int m2 = bs9Var7.m(bs9Var7.c, d6, wx6Var6, rh3Var);
                                if (m == 1) {
                                    m = m2;
                                }
                                if ((m & 2) != 0 && (z10 = this.n0) && z10) {
                                    this.n0 = false;
                                    if (this.b0.p) {
                                        this.h.j(2);
                                    }
                                }
                                this.o0 -= c3 - bs9Var7.c();
                                z19 &= (m & 1) != 0;
                            }
                            if (z19) {
                                for (int i17 = 0; i17 < bs9VarArr5.length; i17++) {
                                    if (wx6Var6.r(i17) && !bs9VarArr5[i17].i(d6)) {
                                        h(d6, i17, false, d6.e());
                                    }
                                }
                            }
                            b2 = 3;
                            if (z19) {
                                Z(f77Var7.d());
                            }
                            bs9VarArr = this.a;
                            f77Var = this.K;
                            z8 = false;
                            loop9: while (s0() && !this.f0 && (d77Var2 = f77Var.i) != null && (d77Var3 = d77Var2.m) != null && this.q0 >= d77Var3.e()) {
                                for (i4 = 0; i4 < this.a.length; i4++) {
                                    if (!d77Var3.h[i4]) {
                                        break loop9;
                                    }
                                }
                                if (z8) {
                                    D(-1);
                                }
                                this.y0 = false;
                                a = f77Var.a();
                                a.getClass();
                                if (this.b0.b.a.equals(a.g.a.a)) {
                                    xc7 xc7Var = this.b0.b;
                                    if (xc7Var.b == -1) {
                                        xc7 xc7Var2 = a.g.a;
                                        if (xc7Var2.b == -1 && xc7Var.e != xc7Var2.e) {
                                            z9 = true;
                                            e77 e77Var2 = a.g;
                                            xc7 xc7Var3 = e77Var2.a;
                                            boolean z20 = z9;
                                            long j17 = e77Var2.b;
                                            b3 = b2;
                                            this.b0 = v(xc7Var3, j17, e77Var2.d, j17, !z20, 0);
                                            O();
                                            B0();
                                            for (i5 = 0; i5 < bs9VarArr.length; i5++) {
                                                if ((!this.S ? false : this.a[i5].g()) && a == f77Var.k[i5]) {
                                                    bs9 bs9Var8 = bs9VarArr[i5];
                                                    byte b7 = bs9Var8.d;
                                                    if (b7 == 4 || b7 == 5) {
                                                        boolean z21 = b7 == 5;
                                                        nj0 nj0Var6 = bs9Var8.a;
                                                        nj0 nj0Var7 = bs9Var8.c;
                                                        if (z21) {
                                                            nj0Var7.getClass();
                                                            nj0Var7.d(17, nj0Var6);
                                                        } else {
                                                            nj0Var7.getClass();
                                                            nj0Var6.d(17, nj0Var7);
                                                        }
                                                        bs9Var8.d = bs9Var8.d == 5 ? (byte) 0 : (byte) 1;
                                                    } else if (b7 == 2) {
                                                        bs9Var8.d = (byte) 0;
                                                    } else if (b7 == b3) {
                                                        bs9Var8.d = (byte) 1;
                                                    }
                                                }
                                            }
                                            if (this.b0.e == b3) {
                                                u0();
                                            }
                                            wx6 wx6Var7 = f77Var.i.o;
                                            for (i6 = 0; i6 < bs9VarArr.length; i6++) {
                                                if (wx6Var7.r(i6)) {
                                                    bs9 bs9Var9 = bs9VarArr[i6];
                                                    nj0 nj0Var8 = bs9Var9.c;
                                                    nj0 nj0Var9 = bs9Var9.a;
                                                    if (bs9.k(nj0Var9)) {
                                                        nj0Var9.f();
                                                    } else if (nj0Var8 != null && nj0Var8.n != 0) {
                                                        nj0Var8.f();
                                                    }
                                                }
                                            }
                                            b2 = b3;
                                            z8 = true;
                                        }
                                    }
                                }
                                z9 = false;
                                e77 e77Var22 = a.g;
                                xc7 xc7Var32 = e77Var22.a;
                                boolean z202 = z9;
                                long j172 = e77Var22.b;
                                b3 = b2;
                                this.b0 = v(xc7Var32, j172, e77Var22.d, j172, !z202, 0);
                                O();
                                B0();
                                while (i5 < bs9VarArr.length) {
                                }
                                if (this.b0.e == b3) {
                                }
                                wx6 wx6Var72 = f77Var.i.o;
                                while (i6 < bs9VarArr.length) {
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
                bs9VarArr = this.a;
                f77Var = this.K;
                z8 = false;
                loop9: while (s0()) {
                    while (i4 < this.a.length) {
                    }
                    if (z8) {
                    }
                    this.y0 = false;
                    a = f77Var.a();
                    a.getClass();
                    if (this.b0.b.a.equals(a.g.a.a)) {
                    }
                    z9 = false;
                    e77 e77Var222 = a.g;
                    xc7 xc7Var322 = e77Var222.a;
                    boolean z2022 = z9;
                    long j1722 = e77Var222.b;
                    b3 = b2;
                    this.b0 = v(xc7Var322, j1722, e77Var222.d, j1722, !z2022, 0);
                    O();
                    B0();
                    while (i5 < bs9VarArr.length) {
                    }
                    if (this.b0.e == b3) {
                    }
                    wx6 wx6Var722 = f77Var.i.o;
                    while (i6 < bs9VarArr.length) {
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
            bs9[] bs9VarArr32 = this.a;
            f77 f77Var62 = this.K;
            d = f77Var62.d();
            if (d != null) {
            }
            f77 f77Var72 = this.K;
            d2 = f77Var72.d();
            if (d2 != null) {
                while (i7 < this.a.length) {
                }
            }
            b2 = 3;
            bs9VarArr = this.a;
            f77Var = this.K;
            z8 = false;
            loop9: while (s0()) {
            }
            i = 5;
            this.w0.getClass();
        }
        d77 d77Var17 = this.K.i;
        long j18 = j;
        if (d77Var17 == null) {
            T(j18);
            return;
        }
        Trace.beginSection("doSomeWork");
        B0();
        if (d77Var17.e) {
            this.I.getClass();
            this.r0 = ghe.X(SystemClock.elapsedRealtime());
            d77Var17.a.m(this.b0.s - this.x);
            int i18 = 0;
            boolean z22 = false;
            z = true;
            z2 = true;
            while (true) {
                bs9[] bs9VarArr6 = this.a;
                if (i18 >= bs9VarArr6.length) {
                    break;
                }
                bs9 bs9Var10 = bs9VarArr6[i18];
                if (bs9Var10.c() == 0) {
                    F(i18, false);
                } else {
                    long j19 = this.q0;
                    long j20 = this.r0;
                    nj0 nj0Var10 = bs9Var10.c;
                    nj0 nj0Var11 = bs9Var10.a;
                    if (bs9.k(nj0Var11)) {
                        nj0Var11.B(j19, j20);
                    }
                    if (nj0Var10 != null && nj0Var10.n != 0) {
                        nj0Var10.B(j19, j20);
                    }
                    boolean z23 = z2 && bs9Var10.f();
                    boolean z24 = (this.Y && bs9Var10.j() && ((b = bs9Var10.a.b) == 2 || b == 4) && !bs9Var10.f()) ? true : z22;
                    nj0 d7 = bs9Var10.d(d77Var17);
                    boolean z25 = d7 == null || d7.j() || d7.m() || d7.l();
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
            d77Var17.a.k();
            z = true;
            z2 = true;
        }
        long j21 = d77Var17.g.e;
        if (z2 && d77Var17.e) {
            j2 = -9223372036854775807L;
            if (j21 == -9223372036854775807L || j21 <= this.b0.s) {
                z3 = true;
                if (z3 && this.f0) {
                    this.f0 = false;
                    int i19 = this.b0.n;
                    this.c0.a(0);
                    A0(this.T.c(this.b0.e, false), i19, i, false);
                }
                if (z3 || !d77Var17.g.i) {
                    iw8Var = this.b0;
                    if (iw8Var.e != 2) {
                        f77 f77Var8 = this.K;
                        if (this.o0 == 0) {
                            z6 = A();
                            j3 = j2;
                        } else {
                            if (z) {
                                if (iw8Var.g) {
                                    d77 d77Var18 = f77Var8.i;
                                    long j22 = t0(iw8Var.a, d77Var18.g.a) ? this.M.h : j2;
                                    d77 d77Var19 = f77Var8.l;
                                    boolean z26 = d77Var19.g() && d77Var19.g.i;
                                    boolean z27 = d77Var19.g.a.c() && !d77Var19.e;
                                    if (!z26 && !z27) {
                                        long m3 = m(d77Var19.d());
                                        qh3 qh3Var2 = this.f;
                                        ex8 ex8Var2 = this.O;
                                        awd awdVar2 = this.b0.a;
                                        xc7 xc7Var4 = d77Var18.g.a;
                                        float f = this.y.k().a;
                                        j3 = j2;
                                        boolean z28 = this.b0.l;
                                        boolean z29 = this.g0;
                                        qh3Var2.getClass();
                                        long j23 = j22;
                                        g67 g67Var = awdVar2.m(awdVar2.g(xc7Var4.a, qh3Var2.b).c, qh3Var2.a, 0L).b.b;
                                        if (g67Var != null) {
                                            String scheme = g67Var.a.getScheme();
                                            if (TextUtils.isEmpty(scheme) || qh3.r.contains(scheme)) {
                                                z5 = true;
                                                long J = ghe.J(m3, f);
                                                j4 = !z29 ? z5 ? qh3Var2.k : qh3Var2.j : z5 ? qh3Var2.i : qh3Var2.h;
                                                if (j23 != j3) {
                                                    j4 = Math.min(j23 / 2, j4);
                                                }
                                                if (j4 > 0 && J < j4) {
                                                    if (!(!z5 ? qh3Var2.m : false)) {
                                                        int b8 = qh3Var2.b(ex8Var2);
                                                        ph3 ph3Var = (ph3) qh3Var2.p.get(ex8Var2);
                                                        ph3Var.getClass();
                                                    }
                                                }
                                                z6 = true;
                                            }
                                        }
                                        z5 = false;
                                        long J2 = ghe.J(m3, f);
                                        if (!z29) {
                                        }
                                        if (j23 != j3) {
                                        }
                                        if (j4 > 0) {
                                            if (!(!z5 ? qh3Var2.m : false)) {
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
                                rh3 rh3Var2 = this.y;
                                z4 = true;
                                rh3Var2.b = true;
                                ((ej2) rh3Var2.c).c();
                                u0();
                                if (this.b0.e == 2) {
                                    int i20 = 0;
                                    while (true) {
                                        bs9[] bs9VarArr7 = this.a;
                                        if (i20 >= bs9VarArr7.length) {
                                            break;
                                        }
                                        if (bs9VarArr7[i20].i(d77Var17)) {
                                            E(i20);
                                        }
                                        i20++;
                                    }
                                    iw8 iw8Var5 = this.b0;
                                    if (!iw8Var5.g && iw8Var5.r < 500000 && x(this.K.l) && s0()) {
                                        long j24 = this.v0;
                                        y0c y0cVar = this.I;
                                        if (j24 == -9223372036854775807L) {
                                            y0cVar.getClass();
                                            this.v0 = SystemClock.elapsedRealtime();
                                        } else {
                                            y0cVar.getClass();
                                            if (SystemClock.elapsedRealtime() - this.v0 >= 4000) {
                                                throw new rxb(0, 4000);
                                            }
                                        }
                                        boolean z30 = (s0() || this.b0.e != 3) ? false : z4;
                                        z7 = (!this.n0 && this.m0 && z30) ? z4 : false;
                                        iw8Var2 = this.b0;
                                        if (iw8Var2.p != z7) {
                                            iw8Var2 = iw8Var2.i(z7);
                                            this.b0 = iw8Var2;
                                        }
                                        this.m0 = false;
                                        if (!z7 && (i2 = iw8Var2.e) != 4 && (z30 || i2 == 2 || (i2 == 3 && this.o0 != 0))) {
                                            T(j18);
                                        }
                                        Trace.endSection();
                                    }
                                }
                                this.v0 = -9223372036854775807L;
                                if (s0()) {
                                }
                                if (!this.n0) {
                                }
                                iw8Var2 = this.b0;
                                if (iw8Var2.p != z7) {
                                }
                                this.m0 = false;
                                if (!z7) {
                                    T(j18);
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
                            for (d77 d77Var20 = this.K.i; d77Var20 != null; d77Var20 = d77Var20.m) {
                                for (ge4 ge4Var : (ge4[]) d77Var20.o.d) {
                                    if (ge4Var != null) {
                                        ge4Var.t();
                                    }
                                }
                            }
                            oh3 oh3Var = this.M;
                            long j25 = oh3Var.h;
                            if (j25 != j3) {
                                long j26 = j25 + oh3Var.b;
                                oh3Var.h = j26;
                                long j27 = oh3Var.g;
                                if (j27 != j3 && j26 > j27) {
                                    oh3Var.h = j27;
                                }
                                oh3Var.l = j3;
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
                    iw8Var2 = this.b0;
                    if (iw8Var2.p != z7) {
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
                iw8Var2 = this.b0;
                if (iw8Var2.p != z7) {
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
        iw8Var = this.b0;
        if (iw8Var.e != 2) {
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
        iw8Var2 = this.b0;
        if (iw8Var2.p != z7) {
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
            U(true);
            r(false);
        }
    }

    public final void h(d77 d77Var, int i, boolean z, long j) {
        bs9 bs9Var = this.a[i];
        boolean j2 = bs9Var.j();
        nj0 nj0Var = bs9Var.a;
        if (j2) {
            return;
        }
        boolean z2 = d77Var == this.K.i;
        wx6 wx6Var = d77Var.o;
        as9 as9Var = ((as9[]) wx6Var.c)[i];
        ge4 ge4Var = ((ge4[]) wx6Var.d)[i];
        boolean z3 = s0() && this.b0.e == 3;
        boolean z4 = !z && z3;
        this.o0++;
        uaa uaaVar = d77Var.c[i];
        long j3 = d77Var.p;
        xc7 xc7Var = d77Var.g.a;
        nj0 nj0Var2 = bs9Var.c;
        int length = ge4Var != null ? ge4Var.length() : 0;
        cx4[] cx4VarArr = new cx4[length];
        for (int i2 = 0; i2 < length; i2++) {
            ge4Var.getClass();
            cx4VarArr[i2] = ge4Var.i(i2);
        }
        byte b = bs9Var.d;
        rh3 rh3Var = this.y;
        if (b == 0 || b == 2 || b == 5) {
            bs9Var.e = true;
            i4h.q(nj0Var.n == 0);
            nj0Var.d = as9Var;
            nj0Var.K = xc7Var;
            nj0Var.n = (byte) 1;
            nj0Var.r(z4, z2);
            nj0Var.C(cx4VarArr, uaaVar, j, j3, xc7Var);
            nj0Var.D(j, z4, true);
            rh3Var.f(nj0Var);
        } else {
            bs9Var.f = true;
            nj0Var2.getClass();
            i4h.q(nj0Var2.n == 0);
            nj0Var2.d = as9Var;
            nj0Var2.K = xc7Var;
            nj0Var2.n = (byte) 1;
            nj0Var2.r(z4, z2);
            nj0Var2.C(cx4VarArr, uaaVar, j, j3, xc7Var);
            nj0Var2.D(j, z4, true);
            rh3Var.f(nj0Var2);
        }
        xd4 xd4Var = new xd4(this);
        nj0 d = bs9Var.d(d77Var);
        d.getClass();
        d.d(11, xd4Var);
        if (z3 && z2) {
            bs9Var.p();
        }
    }

    public final void h0(jw8 jw8Var) {
        this.h.i(16);
        rh3 rh3Var = this.y;
        rh3Var.a(jw8Var);
        jw8 k = rh3Var.k();
        u(k, k.a, true, true);
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i;
        a1c a1cVar;
        int i2;
        d77 d77Var;
        xc7 xc7Var;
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
                    V((ce4) message.obj);
                    break;
                case 4:
                    h0((jw8) message.obj);
                    break;
                case 5:
                    this.V = (bha) message.obj;
                    break;
                case 6:
                    v0(false, true);
                    break;
                case 7:
                    J((fw2) message.obj);
                    return true;
                case 8:
                    t((c77) message.obj);
                    break;
                case 9:
                    p((c77) message.obj);
                    break;
                case 10:
                    this.d.i((e6e) message.obj);
                    M();
                    break;
                case 11:
                    j0(message.arg1);
                    break;
                case 12:
                    m0(message.arg1 != 0);
                    break;
                case 13:
                    d0(message.arg1 != 0, (fw2) message.obj);
                    break;
                case 14:
                    X((ix8) message.obj);
                    break;
                case 15:
                    Y((ix8) message.obj);
                    break;
                case 16:
                    jw8 jw8Var = (jw8) message.obj;
                    u(jw8Var, jw8Var.a, true, false);
                    break;
                case 17:
                    f0((yd4) message.obj);
                    break;
                case 18:
                    b((yd4) message.obj, message.arg1);
                    break;
                case 19:
                    H((zd4) message.obj);
                    break;
                case 20:
                    L(message.arg1, message.arg2, (c3b) message.obj);
                    break;
                case 21:
                    n0((c3b) message.obj);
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
                    U(true);
                    break;
                case 26:
                    M();
                    U(true);
                    break;
                case 27:
                    z0((List) message.obj, message.arg1, message.arg2);
                    break;
                case 28:
                    i0((ed4) message.obj);
                    break;
                case 29:
                    I();
                    break;
                case e38.S /* 30 */:
                    Pair pair = (Pair) message.obj;
                    q0(pair.first, (fw2) pair.second);
                    break;
                case 31:
                    a0((c20) message.obj, message.arg1 != 0);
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
                    p0((zje) message.obj);
                    break;
                case 36:
                    k0(((Boolean) message.obj).booleanValue());
                    break;
                case 37:
                    this.Y = false;
                    ce4 ce4Var = this.Z;
                    if (ce4Var != null) {
                        V(ce4Var);
                        this.Z = null;
                        break;
                    }
                    break;
                case 38:
                    l0((bda) message.obj);
                    break;
                case 39:
                    e0((wd4) message.obj);
                    break;
                case 40:
                    c0(message.arg1);
                    break;
                default:
                    return false;
            }
        } catch (cd4 e) {
            e = e;
            byte b = e.d;
            f77 f77Var = this.K;
            if (b == 1 && e.r == null) {
                bs9 bs9Var = this.a[e.f];
                d77 d77Var2 = f77Var.i;
                while (true) {
                    if (d77Var2 == null) {
                        d77Var2 = f77Var.d();
                        break;
                    }
                    if (bs9Var.i(d77Var2)) {
                        break;
                    }
                    d77Var2 = d77Var2.m;
                }
                if (d77Var2 != null) {
                    e = e.a(d77Var2.g.a);
                }
            }
            int i4 = e.f;
            byte b2 = e.d;
            a1c a1cVar2 = this.h;
            if (b2 == 1 && (xc7Var = e.r) != null && z(i4, xc7Var)) {
                this.y0 = true;
                e();
                d77 k = f77Var.k(i4);
                d77 d77Var3 = f77Var.i;
                if (d77Var3 != k) {
                    while (d77Var3 != null) {
                        d77 d77Var4 = d77Var3.m;
                        if (d77Var4 == k) {
                            break;
                        }
                        d77Var3 = d77Var4;
                    }
                }
                f77Var.s(d77Var3);
                if (this.b0.e != 4) {
                    B();
                    a1cVar2.j(2);
                }
            } else {
                cd4 cd4Var = this.u0;
                if (cd4Var != null) {
                    cd4Var.addSuppressed(e);
                    e = this.u0;
                }
                if (e.d != 1 || f77Var.i == f77Var.f()) {
                    a1cVar = a1cVar2;
                } else {
                    d77 d77Var5 = f77Var.i;
                    while (true) {
                        if (d77Var5 == null) {
                            d77Var5 = f77Var.d();
                            break;
                        }
                        if (d77Var5.g.a.equals(e.r)) {
                            break;
                        }
                        d77Var5 = d77Var5.m;
                    }
                    while (true) {
                        d77Var = f77Var.i;
                        if (d77Var == d77Var5) {
                            break;
                        }
                        f77Var.a();
                    }
                    i4h.k(d77Var);
                    D(message.what);
                    e77 e77Var = d77Var.g;
                    xc7 xc7Var2 = e77Var.a;
                    long j = e77Var.b;
                    a1cVar = a1cVar2;
                    this.b0 = v(xc7Var2, j, e77Var.d, j, true, 0);
                }
                if (e.s && (this.u0 == null || (i2 = e.a) == 5004 || i2 == 5003)) {
                    rmf.h("ExoPlayerImplInternal", "Recoverable renderer error", e);
                    if (this.u0 == null) {
                        this.u0 = e;
                    }
                    z0c c = a1cVar.c(25, e);
                    Handler handler = a1cVar.a;
                    Message message2 = c.a;
                    message2.getClass();
                    handler.sendMessageAtFrontOfQueue(message2);
                    c.a();
                } else {
                    rmf.e("ExoPlayerImplInternal", "Playback error", e);
                    v0(true, false);
                    this.b0 = this.b0.f(e);
                }
            }
        } catch (ck0 e2) {
            q(e2, 1002);
        } catch (hc3 e3) {
            q(e3, e3.a);
        } catch (IOException e4) {
            q(e4, 2000);
        } catch (RuntimeException e5) {
            cd4 cd4Var2 = new cd4(2, e5, ((e5 instanceof IllegalStateException) || (e5 instanceof IllegalArgumentException)) ? 1004 : 1000);
            rmf.e("ExoPlayerImplInternal", "Playback error", cd4Var2);
            v0(true, false);
            this.b0 = this.b0.f(cd4Var2);
        } catch (we8 e6) {
            boolean z2 = e6.a;
            byte b3 = e6.b;
            if (b3 == 1) {
                i = z2 ? 3001 : 3003;
            } else {
                if (b3 == 4) {
                    i = z2 ? 3002 : 3004;
                }
                q(e6, r3);
            }
            r3 = i;
            q(e6, r3);
        } catch (yx3 e7) {
            q(e7, e7.a);
        }
        D(message.what);
        return true;
    }

    public final void i(long j, boolean[] zArr) {
        bs9[] bs9VarArr;
        de4 de4Var;
        long j2;
        i4h.q(!y());
        d77 d = this.K.d();
        wx6 wx6Var = d.o;
        int i = 0;
        while (true) {
            bs9VarArr = this.a;
            if (i >= bs9VarArr.length) {
                break;
            }
            if (!wx6Var.r(i)) {
                bs9VarArr[i].n();
            }
            i++;
        }
        int i2 = 0;
        while (i2 < bs9VarArr.length) {
            if (!wx6Var.r(i2) || bs9VarArr[i2].i(d)) {
                de4Var = this;
                j2 = j;
            } else {
                de4Var = this;
                j2 = j;
                de4Var.h(d, i2, zArr[i2], j2);
            }
            i2++;
            this = de4Var;
            j = j2;
        }
    }

    public final void i0(ed4 ed4Var) {
        this.w0 = ed4Var;
        awd awdVar = this.b0.a;
        f77 f77Var = this.K;
        f77Var.getClass();
        ed4Var.getClass();
        if (f77Var.q.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < f77Var.q.size(); i++) {
            ((d77) f77Var.q.get(i)).i();
        }
        f77Var.q = arrayList;
        f77Var.m = null;
        f77Var.p();
    }

    public final long j(awd awdVar, Object obj, long j) {
        xvd xvdVar = this.w;
        int i = awdVar.g(obj, xvdVar).c;
        zvd zvdVar = this.s;
        awdVar.n(i, zvdVar);
        if (zvdVar.e != -9223372036854775807L && zvdVar.a() && zvdVar.h) {
            return ghe.X(ghe.G(zvdVar.f) - zvdVar.e) - (j + xvdVar.e);
        }
        return -9223372036854775807L;
    }

    public final void j0(int i) {
        this.j0 = i;
        awd awdVar = this.b0.a;
        f77 f77Var = this.K;
        f77Var.g = i;
        int w = f77Var.w(awdVar);
        if ((w & 1) != 0) {
            U(true);
        } else if ((w & 2) != 0) {
            e();
        }
        r(false);
    }

    public final Pair k(awd awdVar) {
        long j = 0;
        if (awdVar.p()) {
            return Pair.create(iw8.u, 0L);
        }
        int a = awdVar.a(this.k0);
        Pair i = awdVar.i(this.s, this.w, a, -9223372036854775807L);
        xc7 u = this.K.u(this.b0, awdVar, i.first, 0L, true, false);
        long longValue = ((Long) i.second).longValue();
        if (u.c()) {
            Object obj = u.a;
            xvd xvdVar = this.w;
            awdVar.g(obj, xvdVar);
            if (u.c == xvdVar.e(u.b)) {
                ha haVar = ha.c;
            }
        } else {
            j = longValue;
        }
        return Pair.create(u, Long.valueOf(j));
    }

    public final void k0(boolean z) {
        if (!z) {
            ce4 ce4Var = this.Z;
            a1c a1cVar = this.h;
            if (ce4Var != null && this.Y && !a1cVar.a.hasMessages(37)) {
                this.a0++;
            }
            int i = this.a0;
            if (i > 0) {
                this.R.f(new f53((Object) this, i, (byte) 8));
            }
            this.a0 = 0;
            this.Y = false;
            a1cVar.i(37);
            ce4 ce4Var2 = this.Z;
            if (ce4Var2 != null) {
                V(ce4Var2);
                this.Z = null;
                this.Y = false;
            }
        }
        this.X = z;
        c();
    }

    public final long l(d77 d77Var, int i) {
        if (d77Var == null) {
            return 0L;
        }
        if (d77Var.e) {
            bs9[] bs9VarArr = this.a;
            if (bs9VarArr[i].i(d77Var)) {
                nj0 d = bs9VarArr[i].d(d77Var);
                Objects.requireNonNull(d);
                return d.y;
            }
        }
        return d77Var.p;
    }

    public final void l0(bda bdaVar) {
        this.W = bdaVar;
        c();
    }

    public final long m(long j) {
        d77 d77Var = this.K.l;
        if (d77Var == null) {
            return 0L;
        }
        return Math.max(0L, j - (this.q0 - d77Var.p));
    }

    public final void m0(boolean z) {
        this.k0 = z;
        awd awdVar = this.b0.a;
        f77 f77Var = this.K;
        f77Var.h = z;
        int w = f77Var.w(awdVar);
        if ((w & 1) != 0) {
            U(true);
        } else if ((w & 2) != 0) {
            e();
        }
        r(false);
    }

    public final void n(int i) {
        iw8 iw8Var = this.b0;
        A0(i, iw8Var.n, iw8Var.m, iw8Var.l);
    }

    public final void n0(c3b c3bVar) {
        this.c0.a(1);
        kd7 kd7Var = this.L;
        int size = kd7Var.c.size();
        if (c3bVar.c() != size) {
            c3bVar = c3bVar.a().b(0, size);
        }
        kd7Var.k = c3bVar;
        s(kd7Var.b(), false);
    }

    public final void o() {
        r0(this.z0);
    }

    public final void o0(int i) {
        iw8 iw8Var = this.b0;
        if (iw8Var.e != i) {
            if (i != 2) {
                this.v0 = -9223372036854775807L;
            }
            if (i != 3 && iw8Var.p) {
                iw8Var = iw8Var.i(false);
                this.b0 = iw8Var;
            }
            this.b0 = iw8Var.h(i);
        }
    }

    public final void p(c77 c77Var) {
        f77 f77Var = this.K;
        d77 d77Var = f77Var.l;
        if (d77Var != null && d77Var.a == c77Var) {
            f77Var.r(this.q0);
            B();
            return;
        }
        d77 d77Var2 = f77Var.m;
        if (d77Var2 == null || d77Var2.a != c77Var) {
            return;
        }
        C();
    }

    public final void p0(zje zjeVar) {
        for (bs9 bs9Var : this.a) {
            nj0 nj0Var = bs9Var.a;
            byte b = nj0Var.b;
            if (b == 2 || b == 4) {
                nj0Var.d(7, zjeVar);
                nj0 nj0Var2 = bs9Var.c;
                if (nj0Var2 != null) {
                    nj0Var2.d(7, zjeVar);
                }
            }
        }
    }

    public final void q(IOException iOException, int i) {
        cd4 cd4Var = new cd4(0, iOException, i);
        d77 d77Var = this.K.i;
        if (d77Var != null) {
            cd4Var = cd4Var.a(d77Var.g.a);
        }
        rmf.e("ExoPlayerImplInternal", "Playback error", cd4Var);
        v0(false, false);
        this.b0 = this.b0.f(cd4Var);
    }

    public final void q0(Object obj, fw2 fw2Var) {
        for (bs9 bs9Var : this.a) {
            nj0 nj0Var = bs9Var.a;
            if (nj0Var.b == 2) {
                byte b = bs9Var.d;
                if (b == 5 || b == 3 || b == 1) {
                    nj0 nj0Var2 = bs9Var.c;
                    nj0Var2.getClass();
                    nj0Var2.d(1, obj);
                } else {
                    nj0Var.d(1, obj);
                }
            }
        }
        int i = this.b0.e;
        if (i == 3 || i == 2) {
            this.h.j(2);
        }
        if (fw2Var != null) {
            fw2Var.e();
        }
    }

    public final void r(boolean z) {
        d77 d77Var = this.K.l;
        xc7 xc7Var = d77Var == null ? this.b0.b : d77Var.g.a;
        boolean equals = this.b0.k.equals(xc7Var);
        if (!equals) {
            this.b0 = this.b0.c(xc7Var);
        }
        iw8 iw8Var = this.b0;
        iw8Var.q = d77Var == null ? iw8Var.s : d77Var.d();
        iw8 iw8Var2 = this.b0;
        iw8Var2.r = m(iw8Var2.q);
        if ((!equals || z) && d77Var != null && d77Var.e) {
            y0(d77Var.g.a, d77Var.o);
        }
    }

    public final void r0(float f) {
        this.z0 = f;
        float f2 = f * this.T.g;
        for (bs9 bs9Var : this.a) {
            nj0 nj0Var = bs9Var.a;
            if (nj0Var.b == 1) {
                nj0Var.d(2, Float.valueOf(f2));
                nj0 nj0Var2 = bs9Var.c;
                if (nj0Var2 != null) {
                    nj0Var2.d(2, Float.valueOf(f2));
                }
            }
        }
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
    public final void s(awd awdVar, boolean z) {
        f77 f77Var;
        boolean z2;
        xc7 xc7Var;
        long j;
        awd awdVar2;
        zvd zvdVar;
        long j2;
        int i;
        long j3;
        int i2;
        boolean z3;
        boolean z4;
        boolean z5;
        int i3;
        boolean z6;
        iw8 iw8Var;
        xvd xvdVar;
        boolean z7;
        f77 f77Var2;
        long j4;
        awd awdVar3;
        long j5;
        long j6;
        int i4;
        awd awdVar4;
        be4 be4Var;
        int i5;
        long longValue;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        awd awdVar5;
        xc7 xc7Var2;
        bs9[] bs9VarArr;
        f77 f77Var3;
        boolean z12;
        long j7;
        long j8;
        iw8 iw8Var2 = this.b0;
        ce4 ce4Var = this.p0;
        f77 f77Var4 = this.K;
        int i6 = this.j0;
        boolean z13 = this.k0;
        zvd zvdVar2 = this.s;
        xvd xvdVar2 = this.w;
        boolean z14 = this.U;
        if (awdVar.p()) {
            xc7 xc7Var3 = iw8.u;
            boolean z15 = (xc7Var3.equals(iw8Var2.b) && iw8Var2.s == 0) ? false : true;
            awdVar3 = awdVar;
            be4Var = new be4(xc7Var3, 0L, -9223372036854775807L, false, true, false, z15, z15 && z && !iw8Var2.a.p() && !iw8Var2.a.g(iw8Var2.b.a, xvdVar2).f, 4);
        } else {
            xc7 xc7Var4 = iw8Var2.b;
            Object obj = xc7Var4.a;
            awd awdVar6 = iw8Var2.a;
            if (awdVar6.p() || awdVar6.g(xc7Var4.a, xvdVar2).f) {
                f77Var = f77Var4;
                z2 = true;
            } else {
                f77Var = f77Var4;
                z2 = false;
            }
            long j9 = (iw8Var2.b.c() || z2) ? iw8Var2.c : iw8Var2.s;
            if (ce4Var != null) {
                xc7Var = xc7Var4;
                j = 1;
                awdVar2 = awdVar;
                Pair R = R(awdVar2, ce4Var, true, i6, z13, zvdVar2, xvdVar2);
                if (R == null) {
                    i = awdVar2.a(z13);
                    longValue = j9;
                    z11 = true;
                    z10 = false;
                    z9 = false;
                } else {
                    long j10 = ce4Var.c;
                    Object obj2 = R.first;
                    if (j10 == -9223372036854775807L) {
                        i = awdVar2.g(obj2, xvdVar2).c;
                        longValue = j9;
                        z8 = false;
                    } else {
                        longValue = ((Long) R.second).longValue();
                        obj = obj2;
                        i = -1;
                        z8 = true;
                    }
                    z9 = iw8Var2.e == 4;
                    z10 = z8;
                    z11 = false;
                }
                z4 = z11;
                z5 = z10;
                z3 = z9;
                i2 = -1;
                long j11 = longValue;
                zvdVar = zvdVar2;
                j2 = j11;
            } else {
                xc7Var = xc7Var4;
                j = 1;
                awdVar2 = awdVar;
                if (iw8Var2.a.p()) {
                    i = awdVar2.a(z13);
                    zvdVar = zvdVar2;
                } else if (awdVar2.b(obj) == -1) {
                    int S = S(zvdVar2, xvdVar2, i6, z13, obj, iw8Var2.a, awdVar2);
                    zvdVar = zvdVar2;
                    awdVar2 = awdVar2;
                    xvdVar2 = xvdVar2;
                    if (S == -1) {
                        i3 = awdVar2.a(z13);
                        z6 = true;
                    } else {
                        i3 = S;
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
                    zvdVar = zvdVar2;
                    if (j9 == -9223372036854775807L) {
                        int i7 = awdVar2.g(obj, xvdVar2).c;
                        obj = obj;
                        i = i7;
                    } else if (z2) {
                        iw8Var2.a.g(xc7Var.a, xvdVar2);
                        if (iw8Var2.a.m(xvdVar2.c, zvdVar, 0L).m == iw8Var2.a.b(xc7Var.a)) {
                            Pair i8 = awdVar2.i(zvdVar, xvdVar2, awdVar2.g(obj, xvdVar2).c, j9 + xvdVar2.e);
                            obj = i8.first;
                            j3 = ((Long) i8.second).longValue();
                        } else if (awdVar2.g(obj, xvdVar2).d != -9223372036854775807L) {
                            j3 = ghe.k(j9, 0L, xvdVar2.d - 1);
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
                Pair i9 = awdVar2.i(zvdVar, xvdVar2, i, -9223372036854775807L);
                obj = i9.first;
                j2 = ((Long) i9.second).longValue();
                iw8Var = iw8Var2;
                xvdVar = xvdVar2;
                z7 = z14;
                f77Var2 = f77Var;
                j4 = -9223372036854775807L;
            } else {
                iw8Var = iw8Var2;
                xvdVar = xvdVar2;
                z7 = z14;
                f77Var2 = f77Var;
                j4 = j2;
            }
            Object obj3 = obj;
            xc7 u = f77Var2.u(iw8Var, awdVar, obj3, j2, z7, z2);
            iw8 iw8Var3 = iw8Var;
            awdVar3 = awdVar;
            int i10 = u.e;
            boolean z16 = i10 == i2 || ((i5 = xc7Var.e) != i2 && i10 >= i5);
            boolean equals = xc7Var.a.equals(obj3);
            boolean z17 = equals && !xc7Var.c() && !u.c() && z16;
            if (!z2 && j9 == j4) {
                Object obj4 = xc7Var.a;
                int i11 = xc7Var.b;
                if (obj4.equals(u.a)) {
                    awdVar3.g(u.a, xvdVar);
                    if (xc7Var.c()) {
                        xvdVar.g(i11);
                    }
                    if (u.c()) {
                        xvdVar.g(u.b);
                    }
                }
            }
            if (z17) {
                u = xc7Var;
            }
            if (!u.c()) {
                if (equals && xc7Var.c()) {
                    awdVar3.g(obj3, xvdVar).getClass();
                    fa a = ha.c.a(xc7Var.b);
                    a.getClass();
                    long j12 = iw8Var3.c;
                    if (j12 == -9223372036854775807L || 0 > j12) {
                        int i12 = a.a;
                        int i13 = xc7Var.c;
                        if (i12 > i13 && a.d[i13] == 2) {
                            long j13 = awdVar3.g(obj3, xvdVar).d;
                            j5 = j13 != -9223372036854775807L ? Math.min(j13 - j, j2) : j2;
                            j6 = j5;
                        }
                    }
                }
                j5 = j2;
                j6 = j4;
            } else if (u.equals(xc7Var)) {
                j6 = j4;
                j5 = iw8Var3.s;
            } else {
                awdVar3.g(u.a, xvdVar);
                if (u.c == xvdVar.e(u.b)) {
                    ha haVar = ha.c;
                }
                j6 = j4;
                j5 = 0;
            }
            boolean z18 = (u.equals(iw8Var3.b) && j5 == iw8Var3.s) ? false : true;
            int i14 = awdVar3.b(iw8Var3.b.a) == -1 ? 4 : 3;
            Object obj5 = u.a;
            Object obj6 = iw8Var3.b.a;
            boolean equals2 = obj5.equals(obj6);
            awd awdVar7 = obj6;
            if (equals2) {
                awdVar7 = obj6;
                if (u.b != -1) {
                    awdVar3.g(u.a, xvdVar).getClass();
                    fa a2 = ha.c.a(u.b);
                    int i15 = u.c;
                    int[] iArr = a2.d;
                    if (i15 < iArr.length) {
                        int i16 = iArr[i15];
                        awdVar7 = i15;
                    }
                    i4 = 0;
                    awdVar4 = i15;
                    be4Var = new be4(u, j5, j6, z3, z4, z5, z18, (z18 || !z || iw8Var3.a.p() || iw8Var3.a.g(iw8Var3.b.a, xvdVar).f) ? false : true, i4);
                }
            }
            i4 = i14;
            awdVar4 = awdVar7;
            be4Var = new be4(u, j5, j6, z3, z4, z5, z18, (z18 || !z || iw8Var3.a.p() || iw8Var3.a.g(iw8Var3.b.a, xvdVar).f) ? false : true, i4);
        }
        xc7 xc7Var5 = be4Var.a;
        long j14 = be4Var.b;
        try {
            if (be4Var.e) {
                if (this.b0.e != 1) {
                    o0(4);
                }
                N(false, false, false, true);
            }
            bs9[] bs9VarArr2 = this.a;
            int length = bs9VarArr2.length;
            int i17 = 0;
            awd awdVar8 = awdVar4;
            while (i17 < length) {
                bs9 bs9Var = bs9VarArr2[i17];
                nj0 nj0Var = bs9Var.a;
                boolean equals3 = nj0Var.J.equals(awdVar3);
                if (equals3 == 0) {
                    nj0Var.J = awdVar3;
                    nj0Var.J();
                    nj0Var.z();
                }
                nj0 nj0Var2 = bs9Var.c;
                if (nj0Var2 != null && !nj0Var2.J.equals(awdVar3)) {
                    nj0Var2.J = awdVar3;
                    nj0Var2.J();
                    nj0Var2.z();
                }
                i17++;
                awdVar8 = equals3;
            }
            try {
                if (be4Var.g) {
                    awd awdVar9 = awdVar3;
                    if (!awdVar9.p()) {
                        try {
                            for (d77 d77Var = this.K.i; d77Var != null; d77Var = d77Var.m) {
                                if (d77Var.g.a.equals(xc7Var5)) {
                                    d77Var.g = this.K.l(awdVar9, d77Var.g);
                                }
                            }
                            xc7Var2 = xc7Var5;
                            try {
                                j14 = W(xc7Var2, j14, y(), be4Var.d);
                                iw8 iw8Var4 = this.b0;
                                xc7 xc7Var6 = xc7Var2;
                                C0(awdVar, xc7Var6, iw8Var4.a, iw8Var4.b, !be4Var.f ? j14 : -9223372036854775807L, false);
                                if (!be4Var.g || be4Var.c != this.b0.c) {
                                    long j15 = be4Var.c;
                                    z12 = be4Var.h;
                                    if (z12) {
                                        j7 = this.b0.d;
                                        j8 = j14;
                                    } else {
                                        j8 = j14;
                                        j7 = j8;
                                    }
                                    this.b0 = v(xc7Var6, j8, j15, j7, z12, be4Var.i);
                                }
                                O();
                                Q(awdVar, this.b0.a);
                                this.b0 = this.b0.j(awdVar);
                                if (!awdVar.p()) {
                                    this.p0 = null;
                                }
                                r(false);
                                this.h.j(2);
                            } catch (Throwable th) {
                                th = th;
                                j14 = j14;
                                awdVar5 = awdVar9;
                                iw8 iw8Var5 = this.b0;
                                awd awdVar10 = iw8Var5.a;
                                xc7 xc7Var7 = iw8Var5.b;
                                xc7 xc7Var8 = xc7Var2;
                                C0(awdVar5, xc7Var8, awdVar10, xc7Var7, !be4Var.f ? j14 : -9223372036854775807L, false);
                                if (!be4Var.g) {
                                }
                                long j16 = be4Var.c;
                                boolean z19 = be4Var.h;
                                this.b0 = v(xc7Var8, j14, j16, !z19 ? j14 : this.b0.d, z19, be4Var.i);
                                O();
                                Q(awdVar5, this.b0.a);
                                this.b0 = this.b0.j(awdVar5);
                                if (!awdVar5.p()) {
                                }
                                r(false);
                                this.h.j(2);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            xc7Var2 = xc7Var5;
                        }
                    }
                } else {
                    try {
                        long[] jArr = new long[this.a.length];
                        int i18 = 0;
                        while (true) {
                            bs9VarArr = this.a;
                            if (i18 >= bs9VarArr.length) {
                                break;
                            }
                            jArr[i18] = l(this.K.j[i18], i18);
                            i18++;
                        }
                        long[] jArr2 = new long[bs9VarArr.length];
                        int i19 = 0;
                        while (true) {
                            int length2 = this.a.length;
                            f77Var3 = this.K;
                            if (i19 >= length2) {
                                break;
                            }
                            jArr2[i19] = l(f77Var3.k[i19], i19);
                            i19++;
                        }
                        int x = f77Var3.x(awdVar3, this.q0, jArr, jArr2);
                        if ((x & 1) != 0) {
                            U(false);
                        } else if ((x & 2) != 0) {
                            e();
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        awdVar8 = awdVar3;
                        awdVar5 = awdVar8;
                        xc7Var2 = xc7Var5;
                        iw8 iw8Var52 = this.b0;
                        awd awdVar102 = iw8Var52.a;
                        xc7 xc7Var72 = iw8Var52.b;
                        xc7 xc7Var82 = xc7Var2;
                        C0(awdVar5, xc7Var82, awdVar102, xc7Var72, !be4Var.f ? j14 : -9223372036854775807L, false);
                        if (!be4Var.g || be4Var.c != this.b0.c) {
                            long j162 = be4Var.c;
                            boolean z192 = be4Var.h;
                            this.b0 = v(xc7Var82, j14, j162, !z192 ? j14 : this.b0.d, z192, be4Var.i);
                        }
                        O();
                        Q(awdVar5, this.b0.a);
                        this.b0 = this.b0.j(awdVar5);
                        if (!awdVar5.p()) {
                            this.p0 = null;
                        }
                        r(false);
                        this.h.j(2);
                        throw th;
                    }
                }
                xc7Var2 = xc7Var5;
                iw8 iw8Var42 = this.b0;
                xc7 xc7Var62 = xc7Var2;
                C0(awdVar, xc7Var62, iw8Var42.a, iw8Var42.b, !be4Var.f ? j14 : -9223372036854775807L, false);
                if (!be4Var.g) {
                }
                long j152 = be4Var.c;
                z12 = be4Var.h;
                if (z12) {
                }
                this.b0 = v(xc7Var62, j8, j152, j7, z12, be4Var.i);
                O();
                Q(awdVar, this.b0.a);
                this.b0 = this.b0.j(awdVar);
                if (!awdVar.p()) {
                }
                r(false);
                this.h.j(2);
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Throwable th5) {
            th = th5;
            awdVar5 = awdVar3;
        }
    }

    public final boolean s0() {
        iw8 iw8Var = this.b0;
        return iw8Var.l && iw8Var.n == 0;
    }

    public final void t(c77 c77Var) {
        d77 d77Var;
        de4 de4Var;
        f77 f77Var = this.K;
        d77 d77Var2 = f77Var.l;
        rh3 rh3Var = this.y;
        if (d77Var2 == null || d77Var2.a != c77Var) {
            int i = 0;
            while (true) {
                if (i >= f77Var.q.size()) {
                    d77Var = null;
                    break;
                }
                d77Var = (d77) f77Var.q.get(i);
                if (d77Var.a == c77Var) {
                    break;
                } else {
                    i++;
                }
            }
            if (d77Var != null) {
                i4h.q(!d77Var.e);
                float f = rh3Var.k().a;
                iw8 iw8Var = this.b0;
                d77Var.f(f, iw8Var.a, iw8Var.l);
                d77 d77Var3 = f77Var.m;
                if (d77Var3 == null || d77Var3.a != c77Var) {
                    return;
                }
                C();
                return;
            }
            return;
        }
        d77Var2.getClass();
        if (!d77Var2.e) {
            float f2 = rh3Var.k().a;
            iw8 iw8Var2 = this.b0;
            d77Var2.f(f2, iw8Var2.a, iw8Var2.l);
        }
        y0(d77Var2.g.a, d77Var2.o);
        if (d77Var2 == f77Var.i) {
            P(d77Var2.g.b, true);
            i4h.q(!y());
            i(f77Var.d().e(), new boolean[this.a.length]);
            Z(d77Var2);
            iw8 iw8Var3 = this.b0;
            xc7 xc7Var = iw8Var3.b;
            long j = d77Var2.g.b;
            de4Var = this;
            de4Var.b0 = v(xc7Var, j, iw8Var3.c, j, false, 5);
        } else {
            de4Var = this;
        }
        de4Var.B();
    }

    public final boolean t0(awd awdVar, xc7 xc7Var) {
        if (xc7Var.c() || awdVar.p()) {
            return false;
        }
        int i = awdVar.g(xc7Var.a, this.w).c;
        zvd zvdVar = this.s;
        awdVar.n(i, zvdVar);
        return zvdVar.a() && zvdVar.h && zvdVar.e != -9223372036854775807L;
    }

    public final void u(jw8 jw8Var, float f, boolean z, boolean z2) {
        int i;
        if (z) {
            if (z2) {
                this.c0.a(1);
            }
            this.b0 = this.b0.g(jw8Var);
        }
        float f2 = jw8Var.a;
        d77 d77Var = this.K.i;
        while (true) {
            i = 0;
            if (d77Var == null) {
                break;
            }
            ge4[] ge4VarArr = (ge4[]) d77Var.o.d;
            int length = ge4VarArr.length;
            while (i < length) {
                ge4 ge4Var = ge4VarArr[i];
                if (ge4Var != null) {
                    ge4Var.q(f2);
                }
                i++;
            }
            d77Var = d77Var.m;
        }
        bs9[] bs9VarArr = this.a;
        int length2 = bs9VarArr.length;
        while (i < length2) {
            bs9 bs9Var = bs9VarArr[i];
            float f3 = jw8Var.a;
            bs9Var.a.E(f, f3);
            nj0 nj0Var = bs9Var.c;
            if (nj0Var != null) {
                nj0Var.E(f, f3);
            }
            i++;
        }
    }

    public final void u0() {
        d77 d77Var = this.K.i;
        if (d77Var == null) {
            return;
        }
        wx6 wx6Var = d77Var.o;
        int i = 0;
        while (true) {
            bs9[] bs9VarArr = this.a;
            if (i >= bs9VarArr.length) {
                return;
            }
            if (wx6Var.r(i)) {
                bs9VarArr[i].p();
            }
            i++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final iw8 v(xc7 xc7Var, long j, long j2, long j3, boolean z, int i) {
        tq9 tq9Var;
        d77 d77Var;
        boolean z2;
        this.t0 = (!this.t0 && j == this.b0.s && xc7Var.equals(this.b0.b)) ? false : true;
        O();
        iw8 iw8Var = this.b0;
        w5e w5eVar = iw8Var.h;
        wx6 wx6Var = iw8Var.i;
        List list = iw8Var.j;
        if (this.L.l) {
            d77 d77Var2 = this.K.i;
            if (d77Var2 == null) {
                w5eVar = w5e.d;
                wx6Var = this.e;
            } else {
                w5eVar = d77Var2.n;
                wx6Var = d77Var2.o;
            }
            ge4[] ge4VarArr = (ge4[]) wx6Var.d;
            r06 r06Var = new r06(4);
            boolean z3 = false;
            for (ge4 ge4Var : ge4VarArr) {
                if (ge4Var != null) {
                    mt7 mt7Var = ge4Var.i(0).m;
                    if (mt7Var == null) {
                        r06Var.c(new mt7(new kt7[0]));
                    } else {
                        r06Var.c(mt7Var);
                        z3 = true;
                    }
                }
            }
            if (z3) {
                tq9Var = r06Var.g();
            } else {
                vv4 vv4Var = t06.b;
                tq9Var = tq9.e;
            }
            list = tq9Var;
            if (d77Var2 != null) {
                e77 e77Var = d77Var2.g;
                if (e77Var.d != j2) {
                    d77Var2.g = e77Var.a(j2);
                }
            }
            bs9[] bs9VarArr = this.a;
            if (!y() && (d77Var = this.K.i) != null) {
                wx6 wx6Var2 = d77Var.o;
                int i2 = 0;
                boolean z4 = false;
                while (true) {
                    if (i2 >= bs9VarArr.length) {
                        z2 = true;
                        break;
                    }
                    if (wx6Var2.r(i2)) {
                        if (bs9VarArr[i2].a.b != 1) {
                            z2 = false;
                            break;
                        }
                        if (((as9[]) wx6Var2.c)[i2].a != 0) {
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
        } else if (!xc7Var.equals(iw8Var.b)) {
            w5eVar = w5e.d;
            wx6Var = this.e;
            vv4 vv4Var2 = t06.b;
            list = tq9.e;
        }
        wx6 wx6Var3 = wx6Var;
        List list2 = list;
        w5e w5eVar2 = w5eVar;
        if (z) {
            ae4 ae4Var = this.c0;
            if (!ae4Var.d || ae4Var.e == 5) {
                ae4Var.a = true;
                ae4Var.d = true;
                ae4Var.e = i;
            } else {
                i4h.f(i == 5);
            }
        }
        iw8 iw8Var2 = this.b0;
        return iw8Var2.d(xc7Var, j, j2, j3, m(iw8Var2.q), w5eVar2, wx6Var3, list2);
    }

    public final void v0(boolean z, boolean z2) {
        N(z || !this.l0, false, true, false);
        this.c0.a(z2 ? 1 : 0);
        qh3 qh3Var = this.f;
        ConcurrentHashMap concurrentHashMap = qh3Var.p;
        ex8 ex8Var = this.O;
        ph3 ph3Var = (ph3) concurrentHashMap.get(ex8Var);
        if (ph3Var != null) {
            int i = ph3Var.a - 1;
            ph3Var.a = i;
            if (i == 0) {
                concurrentHashMap.remove(ex8Var);
                qh3Var.d();
            }
        }
        this.T.c(1, this.b0.l);
        o0(1);
    }

    @Override // b77
    public final void w(c77 c77Var) {
        this.h.c(8, c77Var).b();
    }

    public final void w0() {
        rh3 rh3Var = this.y;
        rh3Var.b = false;
        ej2 ej2Var = (ej2) rh3Var.c;
        if (ej2Var.c) {
            ej2Var.b(ej2Var.o());
            ej2Var.c = false;
        }
        for (bs9 bs9Var : this.a) {
            nj0 nj0Var = bs9Var.c;
            nj0 nj0Var2 = bs9Var.a;
            if (bs9.k(nj0Var2)) {
                bs9.b(nj0Var2);
            }
            if (nj0Var != null && nj0Var.n != 0) {
                bs9.b(nj0Var);
            }
        }
    }

    public final void x0() {
        d77 d77Var = this.K.l;
        boolean z = this.i0 || (d77Var != null && d77Var.a.f());
        iw8 iw8Var = this.b0;
        if (z != iw8Var.g) {
            this.b0 = iw8Var.b(z);
        }
    }

    public final boolean y() {
        for (int i = 0; i < this.a.length; i++) {
            f77 f77Var = this.K;
            if (f77Var.i != f77Var.j[i]) {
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
    public final void y0(xc7 xc7Var, wx6 wx6Var) {
        boolean z;
        int length;
        int i;
        d77 d77Var = this.K.l;
        d77Var.getClass();
        m(d77Var.d());
        if (t0(this.b0.a, d77Var.g.a)) {
            long j = this.M.h;
        }
        awd awdVar = this.b0.a;
        float f = this.y.k().a;
        boolean z2 = this.b0.l;
        ge4[] ge4VarArr = (ge4[]) wx6Var.d;
        qh3 qh3Var = this.f;
        qh3Var.getClass();
        x06 x06Var = qh3Var.o;
        ex8 ex8Var = this.O;
        Integer num = (Integer) x06Var.get(ex8Var.a);
        int intValue = (num == null || num.intValue() == -1) ? qh3Var.l : num.intValue();
        ph3 ph3Var = (ph3) qh3Var.p.get(ex8Var);
        ph3Var.getClass();
        if (intValue == -1) {
            g67 g67Var = awdVar.m(awdVar.g(xc7Var.a, qh3Var.b).c, qh3Var.a, 0L).b.b;
            if (g67Var != null) {
                String scheme = g67Var.a.getScheme();
                if (TextUtils.isEmpty(scheme) || qh3.r.contains(scheme)) {
                    z = true;
                    length = ge4VarArr.length;
                    i = 0;
                    int i2 = 0;
                    while (true) {
                        int i3 = 13107200;
                        if (i >= length) {
                            ge4 ge4Var = ge4VarArr[i];
                            if (ge4Var != null) {
                                switch (ge4Var.c().c) {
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
                                        lf8.d();
                                        break;
                                }
                                return;
                            }
                            i++;
                        } else {
                            intValue = ghe.j(i2, 13107200, 210239488);
                        }
                    }
                }
            }
            z = false;
            length = ge4VarArr.length;
            i = 0;
            int i22 = 0;
            while (true) {
                int i32 = 13107200;
                if (i >= length) {
                }
                i++;
            }
        }
        ph3Var.c = intValue;
        qh3Var.d();
    }

    public final boolean z(int i, xc7 xc7Var) {
        f77 f77Var = this.K;
        d77 d77Var = f77Var.k[i];
        if (d77Var == null || !d77Var.g.a.equals(xc7Var)) {
            return false;
        }
        return this.a[i].h(f77Var.k[i]);
    }

    public final void z0(List list, int i, int i2) {
        this.c0.a(1);
        kd7 kd7Var = this.L;
        kd7Var.getClass();
        ArrayList arrayList = kd7Var.c;
        i4h.f(i >= 0 && i <= i2 && i2 <= arrayList.size());
        i4h.f(list.size() == i2 - i);
        for (int i3 = i; i3 < i2; i3++) {
            ((jd7) arrayList.get(i3)).a.t((l67) list.get(i3 - i));
        }
        s(kd7Var.b(), false);
    }
}
