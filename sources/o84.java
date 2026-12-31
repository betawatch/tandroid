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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class o84 implements Handler.Callback, ox6, jmf {
    public static final long A0 = pjf.n0(10000);
    public final ArrayList H;
    public final xjb I;
    public final u74 J;
    public final sx6 K;
    public final x37 L;
    public final dd3 M;
    public final short N;
    public final sl8 O;
    public final boolean P;
    public final ua3 Q;
    public final zjb R;
    public final boolean S;
    public final t10 T;
    public boolean U;
    public b3a V;
    public gz9 W;
    public boolean X;
    public boolean Y;
    public n84 Z;
    public final ef9[] a;
    public int a0;
    public final oi0[] b;
    public wk8 b0;
    public final boolean[] c;
    public l84 c0;
    public final qe3 d;
    public boolean d0;
    public final mo6 e;
    public boolean e0;
    public final fd3 f;
    public boolean f0;
    public boolean g0;
    public final zjb h;
    public long h0;
    public boolean i0;
    public int j0;
    public boolean k0;
    public boolean l0;
    public boolean m0;
    public final nti n;
    public boolean n0;
    public int o0;
    public n84 p0;
    public long q0;
    public final Looper r;
    public long r0;
    public final yye s;
    public int s0;
    public boolean t0;
    public n74 u0;
    public long v0;
    public final wye w;
    public p74 w0;
    public final long x;
    public long x0;
    public final gd3 y;
    public boolean y0;
    public float z0;

    /* JADX WARN: Type inference failed for: r9v5, types: [int, short] */
    public o84(Context context, oi0[] oi0VarArr, oi0[] oi0VarArr2, qe3 qe3Var, mo6 mo6Var, fd3 fd3Var, fb3 fb3Var, int i, boolean z, ua3 ua3Var, b3a b3aVar, dd3 dd3Var, long j, boolean z2, Looper looper, xjb xjbVar, u74 u74Var, sl8 sl8Var, final jmf jmfVar, boolean z3) {
        p74 p74Var = p74.a;
        this.x0 = -9223372036854775807L;
        this.J = u74Var;
        this.d = qe3Var;
        this.e = mo6Var;
        this.f = fd3Var;
        this.j0 = i;
        this.k0 = z;
        this.V = b3aVar;
        this.M = dd3Var;
        this.N = (int) j;
        this.e0 = false;
        this.P = z2;
        this.I = xjbVar;
        this.O = sl8Var;
        this.w0 = p74Var;
        this.Q = ua3Var;
        this.z0 = 1.0f;
        this.W = gz9.b;
        this.U = z3;
        this.v0 = -9223372036854775807L;
        this.h0 = -9223372036854775807L;
        this.x = fd3Var.n;
        vye vyeVar = zye.a;
        wk8 k = wk8.k(mo6Var);
        this.b0 = k;
        this.c0 = new l84(k);
        this.b = new oi0[oi0VarArr.length];
        this.c = new boolean[oi0VarArr.length];
        qe3Var.getClass();
        this.a = new ef9[oi0VarArr.length];
        boolean z4 = false;
        for (int i2 = 0; i2 < oi0VarArr.length; i2++) {
            oi0 oi0Var = oi0VarArr[i2];
            oi0Var.e = i2;
            oi0Var.f = sl8Var;
            oi0Var.h = xjbVar;
            this.b[i2] = oi0Var;
            oi0 oi0Var2 = this.b[i2];
            synchronized (oi0Var2.a) {
                oi0Var2.M = qe3Var;
            }
            oi0 oi0Var3 = oi0VarArr2[i2];
            if (oi0Var3 != null) {
                oi0Var3.e = i2;
                oi0Var3.f = sl8Var;
                oi0Var3.h = xjbVar;
                z4 = true;
            }
            this.a[i2] = new ef9(oi0VarArr[i2], oi0Var3, i2);
        }
        this.S = z4;
        this.y = new gd3(this, xjbVar);
        this.H = new ArrayList();
        this.s = new yye();
        this.w = new wye();
        a7i.q(qe3Var.a == null);
        qe3Var.a = this;
        qe3Var.b = fb3Var;
        qe3Var.g = qe3Var.f;
        this.t0 = true;
        zjb a = xjbVar.a(looper, null);
        this.R = a;
        this.K = new sx6(ua3Var, a, new et3((Object) this, (byte) 17), oi0VarArr.length);
        this.L = new x37(this, ua3Var, a, sl8Var, fb3Var);
        nti ntiVar = new nti((byte) 3);
        this.n = ntiVar;
        Looper p = ntiVar.p();
        this.r = p;
        zjb a2 = xjbVar.a(p, this);
        this.h = a2;
        this.T = new t10(context, p, this);
        a2.c(35, new jmf() { // from class: g84
            @Override // jmf
            public final void a(long j2, long j3, qq4 qq4Var, MediaFormat mediaFormat) {
                jmfVar.a(j2, j3, qq4Var, mediaFormat);
                o84.this.a(j2, j3, qq4Var, mediaFormat);
            }
        }).b();
        a2.c(39, new h84(this)).b();
    }

    public static Pair S(zye zyeVar, n84 n84Var, boolean z, int i, boolean z2, yye yyeVar, wye wyeVar) {
        int T;
        zye zyeVar2 = n84Var.a;
        if (zyeVar.p()) {
            return null;
        }
        zye zyeVar3 = zyeVar2.p() ? zyeVar : zyeVar2;
        try {
            Pair i2 = zyeVar3.i(yyeVar, wyeVar, n84Var.b, n84Var.c);
            if (!zyeVar.equals(zyeVar3)) {
                if (zyeVar.b(i2.first) == -1) {
                    if (!z || (T = T(yyeVar, wyeVar, i, z2, i2.first, zyeVar3, zyeVar)) == -1) {
                        return null;
                    }
                    return zyeVar.i(yyeVar, wyeVar, T, -9223372036854775807L);
                }
                if (zyeVar3.g(i2.first, wyeVar).f && zyeVar3.m(wyeVar.c, yyeVar, 0L).m == zyeVar3.b(i2.first)) {
                    return zyeVar.i(yyeVar, wyeVar, zyeVar.g(i2.first, wyeVar).c, n84Var.c);
                }
            }
            return i2;
        } catch (IndexOutOfBoundsException unused) {
            return null;
        }
    }

    public static int T(yye yyeVar, wye wyeVar, int i, boolean z, Object obj, zye zyeVar, zye zyeVar2) {
        yye yyeVar2 = yyeVar;
        zye zyeVar3 = zyeVar;
        Object obj2 = zyeVar3.m(zyeVar3.g(obj, wyeVar).c, yyeVar, 0L).a;
        for (int i2 = 0; i2 < zyeVar2.o(); i2++) {
            if (zyeVar2.m(i2, yyeVar, 0L).a.equals(obj2)) {
                return i2;
            }
        }
        int b = zyeVar3.b(obj);
        int h = zyeVar3.h();
        int i3 = -1;
        int i4 = 0;
        while (i4 < h && i3 == -1) {
            zye zyeVar4 = zyeVar3;
            int d = zyeVar4.d(b, wyeVar, yyeVar2, i, z);
            if (d == -1) {
                break;
            }
            i3 = zyeVar2.b(zyeVar4.l(d));
            i4++;
            zyeVar3 = zyeVar4;
            b = d;
            yyeVar2 = yyeVar;
        }
        if (i3 == -1) {
            return -1;
        }
        return zyeVar2.f(i3, wyeVar, false).c;
    }

    public static boolean y(qx6 qx6Var) {
        if (qx6Var != null) {
            try {
                pp6 pp6Var = qx6Var.a;
                if (qx6Var.e) {
                    for (ax9 ax9Var : qx6Var.c) {
                        if (ax9Var != null) {
                            ax9Var.c();
                        }
                    }
                } else {
                    pp6Var.k();
                }
                if ((!qx6Var.e ? 0L : pp6Var.h()) != Long.MIN_VALUE) {
                    return true;
                }
            } catch (IOException unused) {
            }
        }
        return false;
    }

    public final boolean A(int i, k37 k37Var) {
        sx6 sx6Var = this.K;
        qx6 qx6Var = sx6Var.k[i];
        if (qx6Var == null || !qx6Var.g.a.equals(k37Var)) {
            return false;
        }
        return this.a[i].h(sx6Var.k[i]);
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
        wk8 wk8Var = this.b0;
        if (wk8Var.l == z2 && wk8Var.n == i2 && wk8Var.m == i3) {
            return;
        }
        this.b0 = wk8Var.e(i3, i2, z2);
        D0(false, false);
        sx6 sx6Var = this.K;
        for (qx6 qx6Var = sx6Var.i; qx6Var != null; qx6Var = qx6Var.m) {
            for (r84 r84Var : (r84[]) qx6Var.o.d) {
                if (r84Var != null) {
                    r84Var.h(z2);
                }
            }
        }
        if (!s0()) {
            w0();
            B0();
            wk8 wk8Var2 = this.b0;
            if (wk8Var2.p) {
                this.b0 = wk8Var2.i(false);
            }
            sx6Var.r(this.q0);
            return;
        }
        int i4 = this.b0.e;
        zjb zjbVar = this.h;
        if (i4 != 3) {
            if (i4 == 2) {
                zjbVar.j(2);
            }
        } else {
            gd3 gd3Var = this.y;
            gd3Var.b = true;
            ((ff2) gd3Var.c).c();
            u0();
            zjbVar.j(2);
        }
    }

    public final boolean B() {
        qx6 qx6Var = this.K.i;
        long j = qx6Var.g.e;
        if (qx6Var.e) {
            return j == -9223372036854775807L || this.b0.s < j || !s0();
        }
        return false;
    }

    public final void B0() {
        long j;
        float f;
        long k;
        qx6 qx6Var = this.K.i;
        if (qx6Var != null) {
            long o = qx6Var.e ? qx6Var.a.o() : -9223372036854775807L;
            if (o != -9223372036854775807L) {
                if (!qx6Var.g()) {
                    this.K.s(qx6Var);
                    e();
                    t(false);
                    C();
                }
                Q(o, true);
                if (o != this.b0.s) {
                    wk8 wk8Var = this.b0;
                    this.b0 = x(wk8Var.b, o, wk8Var.c, o, true, 5);
                }
            } else {
                gd3 gd3Var = this.y;
                boolean z = z();
                ff2 ff2Var = (ff2) gd3Var.c;
                oi0 oi0Var = (oi0) gd3Var.e;
                if (oi0Var == null || oi0Var.l() || ((z && ((oi0) gd3Var.e).n != 2) || (!((oi0) gd3Var.e).m() && (z || ((oi0) gd3Var.e).k())))) {
                    gd3Var.a = true;
                    if (gd3Var.b) {
                        ff2Var.c();
                    }
                } else {
                    mq6 mq6Var = (mq6) gd3Var.f;
                    mq6Var.getClass();
                    long q = mq6Var.q();
                    if (gd3Var.a) {
                        if (q >= ff2Var.q()) {
                            gd3Var.a = false;
                            if (gd3Var.b) {
                                ff2Var.c();
                            }
                        } else if (ff2Var.c) {
                            ff2Var.a(ff2Var.q());
                            ff2Var.c = false;
                        }
                    }
                    ff2Var.a(q);
                    xk8 j2 = mq6Var.j();
                    if (!j2.equals((xk8) ff2Var.e)) {
                        ff2Var.b(j2);
                        ((o84) gd3Var.d).h.c(16, j2).b();
                    }
                }
                long q2 = gd3Var.q();
                this.q0 = q2;
                long j3 = q2 - qx6Var.p;
                long j4 = this.b0.s;
                if (!this.H.isEmpty() && !this.b0.b.c()) {
                    if (this.t0) {
                        this.t0 = false;
                    }
                    wk8 wk8Var2 = this.b0;
                    wk8Var2.a.b(wk8Var2.b.a);
                    int min = Math.min(this.s0, this.H.size());
                    if (min > 0 && this.H.get(min - 1) != null) {
                        v8f.e();
                        return;
                    } else {
                        if (min < this.H.size() && this.H.get(min) != null) {
                            v8f.e();
                            return;
                        }
                        this.s0 = min;
                    }
                }
                if (this.y.s()) {
                    boolean z2 = !this.c0.d;
                    wk8 wk8Var3 = this.b0;
                    this.b0 = x(wk8Var3.b, j3, wk8Var3.c, j3, z2, 6);
                } else {
                    wk8 wk8Var4 = this.b0;
                    wk8Var4.s = j3;
                    wk8Var4.t = SystemClock.elapsedRealtime();
                }
            }
            this.b0.q = this.K.l.d();
            wk8 wk8Var5 = this.b0;
            wk8Var5.r = m(wk8Var5.q);
            wk8 wk8Var6 = this.b0;
            if (wk8Var6.l && wk8Var6.e == 3 && t0(wk8Var6.a, wk8Var6.b)) {
                wk8 wk8Var7 = this.b0;
                float f2 = 1.0f;
                if (wk8Var7.o.a == 1.0f) {
                    dd3 dd3Var = this.M;
                    long j5 = j(wk8Var7.a, wk8Var7.b.a, wk8Var7.s);
                    long j6 = this.b0.r;
                    if (dd3Var.c != -9223372036854775807L) {
                        long j7 = j5 - j6;
                        long j8 = dd3Var.m;
                        if (j8 == -9223372036854775807L) {
                            dd3Var.m = j7;
                            dd3Var.n = 0L;
                        } else {
                            dd3Var.m = Math.max(j7, (long) ((j7 * 9.999871E-4f) + (j8 * 0.999f)));
                            dd3Var.n = (long) ((9.999871E-4f * Math.abs(j7 - r9)) + (dd3Var.n * 0.999f));
                        }
                        if (dd3Var.l != -9223372036854775807L) {
                            j = 1000;
                            if (SystemClock.elapsedRealtime() - dd3Var.l < 1000) {
                                f2 = dd3Var.k;
                            }
                        } else {
                            j = 1000;
                        }
                        dd3Var.l = SystemClock.elapsedRealtime();
                        long j9 = (dd3Var.n * 3) + dd3Var.m;
                        if (dd3Var.h > j9) {
                            float X = pjf.X(j);
                            f = 1.0E-7f;
                            long[] jArr = {j9, dd3Var.e, dd3Var.h - (((long) ((dd3Var.k - 1.0f) * X)) + ((long) ((dd3Var.i - 1.0f) * X)))};
                            k = jArr[0];
                            for (int i = 1; i < 3; i++) {
                                long j10 = jArr[i];
                                if (j10 > k) {
                                    k = j10;
                                }
                            }
                            dd3Var.h = k;
                        } else {
                            f = 1.0E-7f;
                            k = pjf.k(j5 - ((long) (Math.max(0.0f, dd3Var.k - 1.0f) / 1.0E-7f)), dd3Var.h, j9);
                            dd3Var.h = k;
                            long j11 = dd3Var.g;
                            if (j11 != -9223372036854775807L && k > j11) {
                                dd3Var.h = j11;
                                k = j11;
                            }
                        }
                        long j12 = j5 - k;
                        if (Math.abs(j12) < dd3Var.a) {
                            dd3Var.k = 1.0f;
                        } else {
                            f2 = pjf.i((f * j12) + 1.0f, dd3Var.j, dd3Var.i);
                            dd3Var.k = f2;
                        }
                    }
                    if (this.y.j().a != f2) {
                        xk8 xk8Var = new xk8(f2, this.b0.o.b);
                        this.h.i(16);
                        this.y.b(xk8Var);
                        w(this.b0.o, this.y.j().a, false, false);
                    }
                }
            }
        }
    }

    public final void C() {
        boolean c;
        if (y(this.K.l)) {
            qx6 qx6Var = this.K.l;
            long m = m(!qx6Var.e ? 0L : qx6Var.a.h());
            qx6 qx6Var2 = this.K.i;
            long j = t0(this.b0.a, qx6Var.g.a) ? this.M.h : -9223372036854775807L;
            sl8 sl8Var = this.O;
            zye zyeVar = this.b0.a;
            k37 k37Var = qx6Var.g.a;
            float f = this.y.j().a;
            boolean z = this.b0.l;
            qd6 qd6Var = new qd6(sl8Var, zyeVar, k37Var, m, f, this.g0, j);
            c = this.f.c(qd6Var);
            qx6 qx6Var3 = this.K.i;
            if (!c && qx6Var3.e && m < 500000 && this.x > 0) {
                qx6Var3.a.m(this.b0.s);
                c = this.f.c(qd6Var);
            }
        } else {
            c = false;
        }
        this.i0 = c;
        if (c) {
            qx6 qx6Var4 = this.K.l;
            qx6Var4.getClass();
            he6 he6Var = new he6();
            he6Var.a = this.q0 - qx6Var4.p;
            float f2 = this.y.j().a;
            a7i.f(f2 > 0.0f || f2 == -3.4028235E38f);
            he6Var.b = f2;
            long j2 = this.h0;
            a7i.f(j2 >= 0 || j2 == -9223372036854775807L);
            he6Var.c = j2;
            ie6 ie6Var = new ie6(he6Var);
            a7i.q(qx6Var4.m == null);
            qx6Var4.a.u(ie6Var);
        }
        x0();
    }

    public final void C0(zye zyeVar, k37 k37Var, zye zyeVar2, k37 k37Var2, long j, boolean z) {
        boolean t0 = t0(zyeVar, k37Var);
        Object obj = k37Var.a;
        if (!t0) {
            xk8 xk8Var = k37Var.c() ? xk8.d : this.b0.o;
            gd3 gd3Var = this.y;
            if (gd3Var.j().equals(xk8Var)) {
                return;
            }
            this.h.i(16);
            gd3Var.b(xk8Var);
            w(this.b0.o, xk8Var.a, false, false);
            return;
        }
        wye wyeVar = this.w;
        int i = zyeVar.g(obj, wyeVar).c;
        yye yyeVar = this.s;
        zyeVar.n(i, yyeVar);
        rw6 rw6Var = yyeVar.i;
        String str = pjf.a;
        dd3 dd3Var = this.M;
        dd3Var.getClass();
        dd3Var.c = pjf.X(rw6Var.a);
        dd3Var.f = pjf.X(rw6Var.b);
        dd3Var.g = pjf.X(rw6Var.c);
        float f = rw6Var.d;
        if (f == -3.4028235E38f) {
            f = 0.97f;
        }
        dd3Var.j = f;
        float f2 = rw6Var.e;
        if (f2 == -3.4028235E38f) {
            f2 = 1.03f;
        }
        dd3Var.i = f2;
        if (f == 1.0f && f2 == 1.0f) {
            dd3Var.c = -9223372036854775807L;
        }
        dd3Var.a();
        if (j != -9223372036854775807L) {
            dd3Var.d = j(zyeVar, obj, j);
            dd3Var.a();
            return;
        }
        if (!Objects.equals(!zyeVar2.p() ? zyeVar2.m(zyeVar2.g(k37Var2.a, wyeVar).c, yyeVar, 0L).a : null, yyeVar.a) || z) {
            dd3Var.d = -9223372036854775807L;
            dd3Var.a();
        }
    }

    public final void D() {
        sx6 sx6Var = this.K;
        sx6Var.p();
        qx6 qx6Var = sx6Var.m;
        if (qx6Var != null) {
            pp6 pp6Var = qx6Var.a;
            if ((!qx6Var.d || qx6Var.e) && !pp6Var.d()) {
                zye zyeVar = this.b0.a;
                if (qx6Var.e) {
                    pp6Var.v();
                }
                Iterator it = this.f.p.values().iterator();
                while (it.hasNext()) {
                    if (((ed3) it.next()).b) {
                        return;
                    }
                }
                if (!qx6Var.d) {
                    long j = qx6Var.g.b;
                    qx6Var.d = true;
                    pp6Var.q(this, j);
                    return;
                }
                he6 he6Var = new he6();
                he6Var.a = this.q0 - qx6Var.p;
                float f = this.y.j().a;
                a7i.f(f > 0.0f || f == -3.4028235E38f);
                he6Var.b = f;
                long j2 = this.h0;
                a7i.f(j2 >= 0 || j2 == -9223372036854775807L);
                he6Var.c = j2;
                ie6 ie6Var = new ie6(he6Var);
                a7i.q(qx6Var.m == null);
                pp6Var.u(ie6Var);
            }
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
        l84 l84Var = this.c0;
        wk8 wk8Var = this.b0;
        boolean z = l84Var.a | (l84Var.b != wk8Var);
        l84Var.a = z;
        l84Var.b = wk8Var;
        if (z) {
            if (!wk8Var.a.p()) {
                wk8 wk8Var2 = this.b0;
                boolean z2 = wk8Var2.a.b(wk8Var2.b.a) != -1;
                Locale locale = Locale.US;
                wk8 wk8Var3 = this.b0;
                a7i.p(String.format(locale, "periodUid %s not found in timeline %s with size %d triggered by msg %d", wk8Var3.b.a, wk8Var3.a.getClass().getName(), Integer.valueOf(this.b0.a.o()), Integer.valueOf(i)), z2);
            }
            l84 l84Var2 = this.c0;
            e84 e84Var = this.J.b;
            e84Var.j.f(new ly3(e84Var, l84Var2, (byte) 10));
            this.c0 = new l84(this.b0);
        }
    }

    public final void F(int i) {
        ef9 ef9Var = this.a[i];
        try {
            qx6 qx6Var = this.K.i;
            qx6Var.getClass();
            oi0 d = ef9Var.d(qx6Var);
            d.getClass();
            ax9 ax9Var = d.r;
            ax9Var.getClass();
            ax9Var.c();
        } catch (IOException | RuntimeException e) {
            byte b = ef9Var.a.b;
            if (b != 3 && b != 5) {
                throw e;
            }
            mo6 mo6Var = this.K.i.o;
            log.e("ExoPlayerImplInternal", "Disabling track due to error: ".concat(qq4.d(((r84[]) mo6Var.d)[i].n())), e);
            mo6 mo6Var2 = new mo6((df9[]) ((df9[]) mo6Var.c).clone(), (r84[]) ((r84[]) mo6Var.d).clone(), (t8f) mo6Var.e, (dx4) mo6Var.f);
            ((df9[]) mo6Var2.c)[i] = null;
            ((r84[]) mo6Var2.d)[i] = null;
            f(i);
            qx6 qx6Var2 = this.K.i;
            qx6Var2.a(mo6Var2, this.b0.s, false, new boolean[qx6Var2.j.length]);
        }
    }

    public final void G(int i, boolean z) {
        boolean[] zArr = this.c;
        if (zArr[i] != z) {
            zArr[i] = z;
            this.R.f(new f84((Object) this, i, z, (byte) 0));
        }
    }

    public final void H() {
        u(this.L.b(), true);
    }

    public final void I(k84 k84Var) {
        zye b;
        this.c0.a(1);
        int i = k84Var.a;
        int i2 = k84Var.b;
        int i3 = k84Var.c;
        fna fnaVar = k84Var.d;
        x37 x37Var = this.L;
        ArrayList arrayList = x37Var.c;
        a7i.f(i >= 0 && i <= i2 && i2 <= arrayList.size() && i3 >= 0);
        x37Var.k = fnaVar;
        if (i == i2 || i == i3) {
            b = x37Var.b();
        } else {
            int min = Math.min(i, i3);
            int max = Math.max(((i2 - i) + i3) - 1, i2 - 1);
            int i4 = ((w37) arrayList.get(min)).d;
            pjf.W(i, i2, i3, arrayList);
            while (min <= max) {
                w37 w37Var = (w37) arrayList.get(min);
                w37Var.d = i4;
                i4 += w37Var.a.o.e.o();
                min++;
            }
            b = x37Var.b();
        }
        u(b, false);
    }

    public final void J() {
        this.c0.a(1);
        O(false, false, false, true);
        fd3 fd3Var = this.f;
        ConcurrentHashMap concurrentHashMap = fd3Var.p;
        long id = Thread.currentThread().getId();
        long j = fd3Var.q;
        a7i.p("Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper).", j == -1 || j == id);
        fd3Var.q = id;
        sl8 sl8Var = this.O;
        ed3 ed3Var = (ed3) concurrentHashMap.get(sl8Var);
        if (ed3Var == null) {
            ed3 ed3Var2 = new ed3();
            ed3Var2.a = 1;
            concurrentHashMap.put(sl8Var, ed3Var2);
        } else {
            ed3Var.a++;
        }
        ed3 ed3Var3 = (ed3) concurrentHashMap.get(sl8Var);
        ed3Var3.getClass();
        Integer num = (Integer) fd3Var.o.get(sl8Var.a);
        int intValue = (num == null || num.intValue() == -1) ? fd3Var.l : num.intValue();
        if (intValue == -1) {
            intValue = 13107200;
        }
        ed3Var3.c = intValue;
        ed3Var3.b = false;
        o0(this.b0.a.p() ? 4 : 2);
        wk8 wk8Var = this.b0;
        boolean z = wk8Var.l;
        A0(this.T.c(wk8Var.e, z), wk8Var.n, wk8Var.m, z);
        x37 x37Var = this.L;
        ArrayList arrayList = x37Var.c;
        a7i.q(!x37Var.l);
        for (int i = 0; i < arrayList.size(); i++) {
            w37 w37Var = (w37) arrayList.get(i);
            x37Var.e(w37Var);
            x37Var.h.add(w37Var);
        }
        x37Var.l = true;
        this.h.j(2);
    }

    public final void K(bs2 bs2Var) {
        rra rraVar;
        try {
            O(true, false, true, false);
            L();
            fd3 fd3Var = this.f;
            sl8 sl8Var = this.O;
            ConcurrentHashMap concurrentHashMap = fd3Var.p;
            ed3 ed3Var = (ed3) concurrentHashMap.get(sl8Var);
            if (ed3Var != null) {
                int i = ed3Var.a - 1;
                ed3Var.a = i;
                if (i == 0) {
                    concurrentHashMap.remove(sl8Var);
                    fd3Var.d();
                }
            }
            if (fd3Var.p.isEmpty()) {
                fd3Var.q = -1L;
            }
            t10 t10Var = this.T;
            t10Var.c = null;
            t10Var.a();
            t10Var.b(0);
            qe3 qe3Var = this.d;
            if (qe3Var.h != null) {
                a7i.p("DefaultTrackSelector is accessed on the wrong thread.", Thread.currentThread().equals(qe3Var.h));
            }
            if (Build.VERSION.SDK_INT >= 32 && (rraVar = qe3Var.i) != null) {
                rraVar.e();
                qe3Var.i = null;
            }
            qe3Var.a = null;
            qe3Var.b = null;
            o0(1);
        } finally {
            this.h.h();
            this.n.r();
            bs2Var.e();
        }
    }

    public final void L() {
        for (int i = 0; i < this.a.length; i++) {
            oi0 oi0Var = this.b[i];
            synchronized (oi0Var.a) {
                oi0Var.M = null;
            }
            ef9 ef9Var = this.a[i];
            oi0 oi0Var2 = ef9Var.a;
            a7i.q(oi0Var2.n == 0);
            oi0Var2.t();
            ef9Var.e = false;
            oi0 oi0Var3 = ef9Var.c;
            if (oi0Var3 != null) {
                a7i.q(oi0Var3.n == 0);
                oi0Var3.t();
                ef9Var.f = false;
            }
        }
    }

    public final void M(int i, int i2, fna fnaVar) {
        this.c0.a(1);
        x37 x37Var = this.L;
        x37Var.getClass();
        a7i.f(i >= 0 && i <= i2 && i2 <= x37Var.c.size());
        x37Var.k = fnaVar;
        x37Var.f(i, i2);
        u(x37Var.b(), false);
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
        sx6 sx6Var = this.K;
        qx6 qx6Var = sx6Var.i;
        qx6 f2 = sx6Var.f();
        mo6 mo6Var = null;
        qx6 qx6Var2 = qx6Var;
        boolean z2 = true;
        while (qx6Var2 != null && qx6Var2.e) {
            wk8 wk8Var = this.b0;
            mo6 j = qx6Var2.j(f, wk8Var.a, wk8Var.l);
            mo6 mo6Var2 = qx6Var2 == this.K.i ? j : mo6Var;
            mo6 mo6Var3 = qx6Var2.o;
            r84[] r84VarArr = (r84[]) j.d;
            boolean z3 = false;
            if (((r84[]) mo6Var3.d).length == r84VarArr.length) {
                int i3 = 0;
                while (i3 < r84VarArr.length) {
                    if (j.t(mo6Var3, i3)) {
                        i3++;
                        mo6Var2 = mo6Var2;
                        j = j;
                    }
                }
                mo6 mo6Var4 = mo6Var2;
                if (qx6Var2 == f2) {
                    z2 = false;
                }
                qx6Var2 = qx6Var2.m;
                mo6Var = mo6Var4;
            }
            sx6 sx6Var2 = this.K;
            if (z2) {
                qx6 qx6Var3 = sx6Var2.i;
                boolean z4 = (sx6Var2.s(qx6Var3) & 1) != 0;
                boolean[] zArr = new boolean[this.a.length];
                mo6Var2.getClass();
                long a = qx6Var3.a(mo6Var2, this.b0.s, z4, zArr);
                wk8 wk8Var2 = this.b0;
                if (wk8Var2.e == 4 || a == wk8Var2.s) {
                    z = false;
                } else {
                    z = false;
                    z3 = true;
                }
                wk8 wk8Var3 = this.b0;
                boolean z5 = z;
                i = 4;
                this.b0 = x(wk8Var3.b, a, wk8Var3.c, wk8Var3.d, z3, 5);
                if (z3) {
                    Q(a, true);
                }
                e();
                boolean[] zArr2 = new boolean[this.a.length];
                int i4 = z5;
                while (true) {
                    ef9[] ef9VarArr = this.a;
                    if (i4 >= ef9VarArr.length) {
                        break;
                    }
                    int c = ef9VarArr[i4].c();
                    zArr2[i4] = this.a[i4].j();
                    ef9 ef9Var = this.a[i4];
                    ax9 ax9Var = qx6Var3.c[i4];
                    gd3 gd3Var = this.y;
                    long j2 = this.q0;
                    boolean z6 = zArr[i4];
                    oi0 oi0Var = ef9Var.a;
                    if (ef9.k(oi0Var)) {
                        if (ax9Var != oi0Var.r) {
                            ef9Var.a(oi0Var, gd3Var);
                        } else if (z6) {
                            oi0Var.D(j2, z5, true);
                        }
                    }
                    oi0 oi0Var2 = ef9Var.c;
                    if (oi0Var2 != null && ef9.k(oi0Var2)) {
                        if (ax9Var != oi0Var2.r) {
                            ef9Var.a(oi0Var2, gd3Var);
                        } else if (z6) {
                            oi0Var2.D(j2, z5, true);
                        }
                    }
                    if (c - this.a[i4].c() > 0) {
                        G(i4, z5);
                    }
                    this.o0 -= c - this.a[i4].c();
                    i4++;
                }
                i(this.q0, zArr2);
                a0(qx6Var3);
            } else {
                i = 4;
                sx6Var2.s(qx6Var2);
                if (qx6Var2.e) {
                    long max = Math.max(qx6Var2.g.b, this.q0 - qx6Var2.p);
                    if (this.S) {
                        int i5 = 0;
                        while (true) {
                            ef9[] ef9VarArr2 = this.a;
                            if (i5 < ef9VarArr2.length) {
                                if (this.K.k[i5] == qx6Var2 && ef9VarArr2[i5].h(qx6Var2)) {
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
                    qx6Var2.a(j, max, false, new boolean[qx6Var2.j.length]);
                    t(true);
                    if (this.b0.e == i2) {
                        C();
                        B0();
                        this.h.j(2);
                        return;
                    }
                    return;
                }
            }
            i2 = i;
            t(true);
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
    public final void O(boolean z, boolean z2, boolean z3, boolean z4) {
        long j;
        long j2;
        long j3;
        boolean z5;
        zye zyeVar;
        zye zyeVar2;
        k37 k37Var;
        j8f j8fVar;
        mo6 mo6Var;
        List list;
        this.h.i(2);
        this.Y = false;
        if (this.Z != null) {
            this.c0.a(1);
            this.Z = null;
        }
        this.u0 = null;
        D0(false, true);
        gd3 gd3Var = this.y;
        gd3Var.b = false;
        ff2 ff2Var = (ff2) gd3Var.c;
        if (ff2Var.c) {
            ff2Var.a(ff2Var.q());
            ff2Var.c = false;
        }
        this.q0 = 1000000000000L;
        for (int i = 0; i < this.a.length; i++) {
            try {
                f(i);
            } catch (RuntimeException | n74 e) {
                log.e("ExoPlayerImplInternal", "Disable failed.", e);
            }
        }
        this.x0 = -9223372036854775807L;
        if (z) {
            for (ef9 ef9Var : this.a) {
                try {
                    ef9Var.n();
                } catch (RuntimeException e2) {
                    log.e("ExoPlayerImplInternal", "Reset failed.", e2);
                }
            }
        }
        this.o0 = 0;
        wk8 wk8Var = this.b0;
        k37 k37Var2 = wk8Var.b;
        long j4 = wk8Var.s;
        if (!this.b0.b.c()) {
            wk8 wk8Var2 = this.b0;
            wye wyeVar = this.w;
            k37 k37Var3 = wk8Var2.b;
            zye zyeVar3 = wk8Var2.a;
            if (!zyeVar3.p() && !zyeVar3.g(k37Var3.a, wyeVar).f) {
                j = this.b0.s;
                if (z2) {
                    j2 = j4;
                    j3 = j;
                    z5 = false;
                } else {
                    this.p0 = null;
                    Pair k = k(this.b0.a);
                    k37Var2 = (k37) k.first;
                    long longValue = ((Long) k.second).longValue();
                    z5 = k37Var2.equals(this.b0.b) ? false : true;
                    j2 = longValue;
                    j3 = -9223372036854775807L;
                }
                this.K.b();
                this.i0 = false;
                zyeVar = this.b0.a;
                if (z3 || !(zyeVar instanceof bm8)) {
                    zyeVar2 = zyeVar;
                } else {
                    bm8 bm8Var = (bm8) zyeVar;
                    fna fnaVar = this.L.k;
                    zye[] zyeVarArr = bm8Var.k;
                    zye[] zyeVarArr2 = new zye[zyeVarArr.length];
                    for (int i2 = 0; i2 < zyeVarArr.length; i2++) {
                        zyeVarArr2[i2] = new am8(zyeVarArr[i2]);
                    }
                    zyeVar2 = new bm8(zyeVarArr2, bm8Var.l, fnaVar);
                    if (k37Var2.b != -1) {
                        zyeVar2.g(k37Var2.a, this.w);
                        int i3 = this.w.c;
                        yye yyeVar = this.s;
                        zyeVar2.m(i3, yyeVar, 0L);
                        if (yyeVar.a()) {
                            k37Var = new k37(k37Var2.d, k37Var2.a);
                            wk8 wk8Var3 = this.b0;
                            int i4 = wk8Var3.e;
                            n74 n74Var = z4 ? null : wk8Var3.f;
                            if (z5) {
                                j8fVar = j8f.d;
                                mo6Var = this.e;
                                mp4 mp4Var = vr5.b;
                                list = wd9.e;
                            } else {
                                j8fVar = wk8Var3.h;
                                mo6Var = wk8Var3.i;
                                list = wk8Var3.j;
                            }
                            this.b0 = new wk8(zyeVar2, k37Var, j3, j2, i4, n74Var, false, j8fVar, mo6Var, list, k37Var, wk8Var3.l, wk8Var3.m, wk8Var3.n, wk8Var3.o, j2, 0L, j2, 0L, false);
                            if (z3) {
                                sx6 sx6Var = this.K;
                                if (!sx6Var.q.isEmpty()) {
                                    ArrayList arrayList = new ArrayList();
                                    for (int i5 = 0; i5 < sx6Var.q.size(); i5++) {
                                        ((qx6) sx6Var.q.get(i5)).i();
                                    }
                                    sx6Var.q = arrayList;
                                    sx6Var.m = null;
                                    sx6Var.p();
                                }
                                x37 x37Var = this.L;
                                HashMap hashMap = x37Var.g;
                                for (v37 v37Var : hashMap.values()) {
                                    try {
                                        v37Var.a.p(v37Var.b);
                                    } catch (RuntimeException e3) {
                                        log.e("MediaSourceList", "Failed to release child source.", e3);
                                    }
                                    li0 li0Var = v37Var.a;
                                    u37 u37Var = v37Var.c;
                                    li0Var.s(u37Var);
                                    v37Var.a.r(u37Var);
                                }
                                hashMap.clear();
                                x37Var.h.clear();
                                x37Var.l = false;
                                return;
                            }
                            return;
                        }
                    }
                }
                k37Var = k37Var2;
                wk8 wk8Var32 = this.b0;
                int i42 = wk8Var32.e;
                if (z4) {
                }
                if (z5) {
                }
                this.b0 = new wk8(zyeVar2, k37Var, j3, j2, i42, n74Var, false, j8fVar, mo6Var, list, k37Var, wk8Var32.l, wk8Var32.m, wk8Var32.n, wk8Var32.o, j2, 0L, j2, 0L, false);
                if (z3) {
                }
            }
        }
        j = this.b0.c;
        if (z2) {
        }
        this.K.b();
        this.i0 = false;
        zyeVar = this.b0.a;
        if (z3) {
        }
        zyeVar2 = zyeVar;
        k37Var = k37Var2;
        wk8 wk8Var322 = this.b0;
        int i422 = wk8Var322.e;
        if (z4) {
        }
        if (z5) {
        }
        this.b0 = new wk8(zyeVar2, k37Var, j3, j2, i422, n74Var, false, j8fVar, mo6Var, list, k37Var, wk8Var322.l, wk8Var322.m, wk8Var322.n, wk8Var322.o, j2, 0L, j2, 0L, false);
        if (z3) {
        }
    }

    public final void P() {
        qx6 qx6Var = this.K.i;
        this.f0 = qx6Var != null && qx6Var.g.h && this.e0;
    }

    public final void Q(long j, boolean z) {
        qx6 qx6Var = this.K.i;
        long j2 = j + (qx6Var == null ? 1000000000000L : qx6Var.p);
        this.q0 = j2;
        ((ff2) this.y.c).a(j2);
        for (ef9 ef9Var : this.a) {
            long j3 = this.q0;
            oi0 d = ef9Var.d(qx6Var);
            if (d != null) {
                d.D(j3, false, z);
            }
        }
        for (qx6 qx6Var2 = r0.i; qx6Var2 != null; qx6Var2 = qx6Var2.m) {
            for (r84 r84Var : (r84[]) qx6Var2.o.d) {
                if (r84Var != null) {
                    r84Var.s();
                }
            }
        }
    }

    public final void R(zye zyeVar, zye zyeVar2) {
        if (zyeVar.p() && zyeVar2.p()) {
            return;
        }
        ArrayList arrayList = this.H;
        int size = arrayList.size() - 1;
        if (size < 0) {
            Collections.sort(arrayList);
        } else {
            os2.u(arrayList.get(size));
            throw null;
        }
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
        for (ef9 ef9Var : this.a) {
            long j3 = this.q0;
            long j4 = this.r0;
            oi0 oi0Var = ef9Var.c;
            oi0 oi0Var2 = ef9Var.a;
            long g = ef9.k(oi0Var2) ? oi0Var2.g(j3, j4) : Long.MAX_VALUE;
            if (oi0Var != null && oi0Var.n != 0) {
                g = Math.min(g, oi0Var.g(j3, j4));
            }
            r2 = Math.min(r2, pjf.n0(g));
        }
        if (this.b0.m()) {
            qx6 qx6Var = this.K.i;
            if ((qx6Var != null ? qx6Var.m : null) != null) {
                if ((pjf.X(r2) * this.b0.o.a) + this.q0 >= r1.e()) {
                    r2 = Math.min(r2, j2);
                }
            }
        }
        this.h.a.sendEmptyMessageAtTime(2, j + r2);
    }

    public final void V(boolean z) {
        k37 k37Var = this.K.i.g.a;
        long X = X(k37Var, this.b0.s, true, false);
        if (X != this.b0.s) {
            wk8 wk8Var = this.b0;
            this.b0 = x(k37Var, X, wk8Var.c, wk8Var.d, z, 5);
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
    public final void W(n84 n84Var) {
        k37 u;
        boolean z;
        long j;
        long j2;
        boolean z2;
        k37 k37Var;
        long j3;
        long j4;
        long j5;
        long j6;
        wk8 wk8Var;
        int i;
        long j7;
        int i2;
        long j8;
        k37 k37Var2;
        long j9;
        long X;
        wk8 wk8Var2;
        k37 k37Var3;
        zye zyeVar;
        long j10;
        o84 o84Var = this;
        if (o84Var.Y) {
            if (o84Var.Z != null) {
                o84Var.a0++;
                o84Var.c0.a(1);
            }
            o84Var.Z = n84Var;
            return;
        }
        o84Var.c0.a(1);
        Pair S = S(o84Var.b0.a, n84Var, true, o84Var.j0, o84Var.k0, o84Var.s, o84Var.w);
        if (S == null) {
            Pair k = o84Var.k(o84Var.b0.a);
            u = (k37) k.first;
            j2 = ((Long) k.second).longValue();
            z = !o84Var.b0.a.p();
            j = -9223372036854775807L;
        } else {
            Object obj = S.first;
            long longValue = ((Long) S.second).longValue();
            long j11 = n84Var.c == -9223372036854775807L ? -9223372036854775807L : longValue;
            sx6 sx6Var = o84Var.K;
            wk8 wk8Var3 = o84Var.b0;
            u = sx6Var.u(wk8Var3, wk8Var3.a, obj, longValue, true, false);
            if (u.c()) {
                o84Var.b0.a.g(u.a, o84Var.w);
                if (o84Var.w.e(u.b) == u.c) {
                    o84Var.w.getClass();
                    ha haVar = ha.c;
                }
                o84Var.w.getClass();
                ha.c.a(u.b).getClass();
                z = true;
                j = Math.max(j11, 0L);
                j2 = 0;
            } else {
                z = n84Var.c == -9223372036854775807L;
                j = j11;
                j2 = longValue;
            }
        }
        try {
            try {
                if (o84Var.b0.a.p()) {
                    o84Var.p0 = n84Var;
                } else {
                    wk8 wk8Var4 = o84Var.b0;
                    if (S == null) {
                        if (wk8Var4.e != 1) {
                            o84Var.o0(4);
                        }
                        o84Var.O(false, true, false, true);
                    } else {
                        try {
                            if (u.equals(wk8Var4.b)) {
                                try {
                                    qx6 qx6Var = o84Var.K.i;
                                    if (qx6Var == null || !qx6Var.e || j2 == 0) {
                                        j6 = j2;
                                    } else {
                                        pp6 pp6Var = qx6Var.a;
                                        long j12 = o84Var.s.l;
                                        if (o84Var.X && j12 != -9223372036854775807L) {
                                            o84Var.W.getClass();
                                        }
                                        j6 = pp6Var.i(j2, o84Var.V);
                                    }
                                    if (pjf.n0(j6) == pjf.n0(o84Var.b0.s) && ((i = (wk8Var = o84Var.b0).e) == 2 || i == 3)) {
                                        j7 = wk8Var.s;
                                        i2 = 2;
                                        j8 = j7;
                                        z2 = z;
                                        k37Var2 = u;
                                        j9 = j;
                                        o84Var.b0 = o84Var.x(k37Var2, j7, j9, j8, z2, i2);
                                    }
                                    z2 = z;
                                    k37Var = u;
                                    j5 = j;
                                } catch (Throwable th) {
                                    th = th;
                                    z2 = z;
                                    k37Var = u;
                                    j5 = j;
                                    j3 = j5;
                                    j4 = j2;
                                    o84Var.b0 = o84Var.x(k37Var, j4, j3, j4, z2, 2);
                                    throw th;
                                }
                            } else {
                                z2 = z;
                                k37Var = u;
                                j5 = j;
                                j6 = j2;
                            }
                            o84Var.C0(zyeVar, k37Var3, zyeVar, wk8Var2.b, j10, true);
                            k37Var2 = k37Var3;
                            j9 = j10;
                            j7 = X;
                            i2 = 2;
                            j8 = j7;
                            o84Var = this;
                            o84Var.b0 = o84Var.x(k37Var2, j7, j9, j8, z2, i2);
                        } catch (Throwable th2) {
                            th = th2;
                            k37Var = k37Var3;
                            j3 = j10;
                            j4 = X;
                            o84Var.b0 = o84Var.x(k37Var, j4, j3, j4, z2, 2);
                            throw th;
                        }
                        X = o84Var.X(k37Var, j6, o84Var.z(), o84Var.b0.e == 4);
                        z2 |= j2 != X;
                        wk8Var2 = o84Var.b0;
                        k37Var3 = k37Var;
                        zyeVar = wk8Var2.a;
                        j10 = j5;
                    }
                }
                z2 = z;
                k37Var2 = u;
                j7 = j2;
                j9 = j;
                i2 = 2;
                j8 = j7;
                o84Var = this;
                o84Var.b0 = o84Var.x(k37Var2, j7, j9, j8, z2, i2);
            } catch (Throwable th3) {
                th = th3;
                z2 = z;
                k37Var = u;
                j4 = j2;
                j3 = j;
            }
        } catch (Throwable th4) {
            th = th4;
            z2 = z;
            k37Var = u;
            j3 = j;
        }
    }

    public final long X(k37 k37Var, long j, boolean z, boolean z2) {
        sx6 sx6Var;
        byte b;
        w0();
        boolean z3 = true;
        D0(false, true);
        if (z2 || this.b0.e == 3) {
            o0(2);
        }
        qx6 qx6Var = this.K.i;
        qx6 qx6Var2 = qx6Var;
        while (qx6Var2 != null && !k37Var.equals(qx6Var2.g.a)) {
            qx6Var2 = qx6Var2.m;
        }
        if (z || qx6Var != qx6Var2 || (qx6Var2 != null && qx6Var2.p + j < 0)) {
            for (int i = 0; i < this.a.length; i++) {
                f(i);
            }
            this.x0 = -9223372036854775807L;
            if (qx6Var2 != null) {
                while (true) {
                    sx6Var = this.K;
                    if (sx6Var.i == qx6Var2) {
                        break;
                    }
                    sx6Var.a();
                }
                sx6Var.s(qx6Var2);
                qx6Var2.p = 1000000000000L;
                a7i.q(!z());
                i(this.K.d().e(), new boolean[this.a.length]);
                a0(qx6Var2);
            }
        }
        e();
        if (this.X) {
            for (ef9 ef9Var : this.a) {
                if (ef9Var.j() && ((b = ef9Var.a.b) == 2 || b == 4)) {
                    this.Y = true;
                    break;
                }
            }
        }
        sx6 sx6Var2 = this.K;
        if (qx6Var2 != null) {
            sx6Var2.s(qx6Var2);
            if (!qx6Var2.e) {
                qx6Var2.g = qx6Var2.g.b(j, -9223372036854775807L);
            } else if (qx6Var2.f) {
                if (this.X) {
                    this.W.getClass();
                    if (!this.b0.a.p() && qx6Var2.g.a.equals(this.b0.b)) {
                        long j2 = qx6Var2.p + j;
                        boolean z4 = true;
                        for (ef9 ef9Var2 : this.a) {
                            if (ef9Var2.j()) {
                                oi0 d = ef9Var2.d(qx6Var2);
                                z4 &= d != null && d.I(j2);
                            }
                        }
                        if (z4) {
                            pp6 pp6Var = qx6Var2.a;
                            long j3 = this.b0.s;
                            b3a b3aVar = b3a.e;
                            if (pp6Var.i(j3, b3aVar) == qx6Var2.a.i(j, b3aVar)) {
                                z3 = false;
                            }
                        }
                    }
                }
                j = qx6Var2.a.l(j);
                qx6Var2.a.m(j - this.x);
            }
            Q(j, z3);
            C();
        } else {
            sx6Var2.b();
            Q(j, true);
        }
        t(false);
        this.h.j(2);
        return j;
    }

    public final void Y(wl8 wl8Var) {
        wl8Var.getClass();
        zjb zjbVar = this.h;
        if (wl8Var.e != this.r) {
            zjbVar.c(15, wl8Var).b();
            return;
        }
        synchronized (wl8Var) {
        }
        try {
            wl8Var.a.d(wl8Var.c, wl8Var.d);
            wl8Var.a(true);
            int i = this.b0.e;
            if (i == 3 || i == 2) {
                zjbVar.j(2);
            }
        } catch (Throwable th) {
            wl8Var.a(true);
            throw th;
        }
    }

    public final void Z(wl8 wl8Var) {
        Looper looper = wl8Var.e;
        if (looper.getThread().isAlive()) {
            this.I.a(looper, null).f(new xx3(this, wl8Var));
        } else {
            log.g("TAG", "Trying to send message on a dead thread.");
            wl8Var.a(false);
        }
    }

    @Override // jmf
    public final void a(long j, long j2, qq4 qq4Var, MediaFormat mediaFormat) {
        if (this.Y) {
            this.h.a(37).b();
        }
    }

    public final void a0(qx6 qx6Var) {
        for (int i = 0; i < this.a.length; i++) {
            qx6Var.h[i] = true;
        }
    }

    public final void b(j84 j84Var, int i) {
        this.c0.a(1);
        x37 x37Var = this.L;
        if (i == -1) {
            i = x37Var.c.size();
        }
        u(x37Var.a(i, j84Var.a, j84Var.b), false);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0057, code lost:
    
        if (r7.a == 1) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b0(i10 i10Var, boolean z) {
        byte b;
        rra rraVar;
        o84 o84Var;
        qe3 qe3Var = this.d;
        if (!qe3Var.j.equals(i10Var)) {
            qe3Var.j = i10Var;
            if (qe3Var.g.A0 && Build.VERSION.SDK_INT >= 32 && (rraVar = qe3Var.i) != null && rraVar.b && (o84Var = qe3Var.a) != null) {
                o84Var.h.c(10, null).b();
            }
        }
        if (!z) {
            i10Var = null;
        }
        t10 t10Var = this.T;
        if (!Objects.equals(t10Var.d, i10Var)) {
            t10Var.d = i10Var;
            if (i10Var != null) {
                int i = i10Var.c;
                b = 3;
                switch (i) {
                    case 0:
                        log.g("AudioFocusManager", "Specify a proper usage in the audio attributes for audio focus handling. Using AUDIOFOCUS_GAIN by default.");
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
                        qp8.q(i, "Unidentified audio usage: ", "AudioFocusManager");
                        break;
                    case 16:
                        b = 4;
                        break;
                }
                t10Var.f = b;
                a7i.e("Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.", b != 1 || b == 0);
            }
            b = 0;
            t10Var.f = b;
            a7i.e("Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.", b != 1 || b == 0);
        }
        wk8 wk8Var = this.b0;
        boolean z2 = wk8Var.l;
        A0(t10Var.c(wk8Var.e, z2), wk8Var.n, wk8Var.m, z2);
    }

    public final void c() {
        for (ef9 ef9Var : this.a) {
            gz9 gz9Var = this.X ? this.W : null;
            ef9Var.a.d(18, gz9Var);
            oi0 oi0Var = ef9Var.c;
            if (oi0Var != null) {
                oi0Var.d(18, gz9Var);
            }
        }
    }

    public final void c0(int i) {
        for (ef9 ef9Var : this.a) {
            oi0 oi0Var = ef9Var.a;
            byte b = oi0Var.b;
            if (b == 1 || b == 2) {
                oi0Var.d(10, Integer.valueOf(i));
                oi0 oi0Var2 = ef9Var.c;
                if (oi0Var2 != null) {
                    oi0Var2.d(10, Integer.valueOf(i));
                }
            }
        }
    }

    public final boolean d() {
        if (this.S) {
            for (ef9 ef9Var : this.a) {
                if (ef9Var.g()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void d0(boolean z, bs2 bs2Var) {
        if (this.l0 != z) {
            this.l0 = z;
            if (!z) {
                for (ef9 ef9Var : this.a) {
                    ef9Var.n();
                }
            }
        }
        if (bs2Var != null) {
            bs2Var.e();
        }
    }

    public final void e() {
        oi0 oi0Var;
        if (this.S && d()) {
            for (ef9 ef9Var : this.a) {
                int c = ef9Var.c();
                gd3 gd3Var = this.y;
                if (ef9Var.g()) {
                    byte b = ef9Var.d;
                    byte b2 = 1;
                    boolean z = b == 5 || b == 2;
                    if (b != 5 && b != 3) {
                        b2 = 0;
                    }
                    if (z) {
                        try {
                            oi0Var = ef9Var.a;
                        } catch (RuntimeException e) {
                            log.e("RendererHolder", "Disable prewarming failed.", e);
                        }
                    } else {
                        oi0Var = ef9Var.c;
                        oi0Var.getClass();
                    }
                    ef9Var.a(oi0Var, gd3Var);
                    try {
                        ef9Var.l(z);
                    } catch (RuntimeException e2) {
                        log.e("RendererHolder", "Reset prewarming failed.", e2);
                    }
                    ef9Var.d = b2;
                }
                this.o0 -= c - ef9Var.c();
            }
            this.x0 = -9223372036854775807L;
        }
    }

    public final void e0(h84 h84Var) {
        for (ef9 ef9Var : this.a) {
            oi0 oi0Var = ef9Var.a;
            if (oi0Var.b == 4) {
                oi0Var.d(23, h84Var);
                oi0 oi0Var2 = ef9Var.c;
                if (oi0Var2 != null) {
                    oi0Var2.d(23, h84Var);
                }
            }
        }
    }

    public final void f(int i) {
        ef9[] ef9VarArr = this.a;
        int c = ef9VarArr[i].c();
        ef9 ef9Var = ef9VarArr[i];
        oi0 oi0Var = ef9Var.a;
        gd3 gd3Var = this.y;
        ef9Var.a(oi0Var, gd3Var);
        oi0 oi0Var2 = ef9Var.c;
        if (oi0Var2 != null) {
            byte b = ef9Var.d;
            boolean z = true;
            if (b != 5 && b != 1 && b != 3) {
                z = false;
            }
            ef9Var.a(oi0Var2, gd3Var);
            ef9Var.l(false);
            if (z) {
                oi0 oi0Var3 = ef9Var.a;
                oi0Var2.getClass();
                oi0Var2.d(17, oi0Var3);
            }
        }
        ef9Var.d = (byte) 0;
        G(i, false);
        this.o0 -= c;
    }

    public final void f0(j84 j84Var) {
        this.c0.a(1);
        int i = j84Var.c;
        fna fnaVar = j84Var.b;
        ArrayList arrayList = j84Var.a;
        if (i != -1) {
            this.p0 = new n84(new bm8(arrayList, fnaVar), j84Var.c, j84Var.d);
        }
        x37 x37Var = this.L;
        ArrayList arrayList2 = x37Var.c;
        x37Var.f(0, arrayList2.size());
        u(x37Var.a(arrayList2.size(), arrayList, fnaVar), false);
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
        wk8 wk8Var;
        long j3;
        boolean z4;
        boolean z5;
        long j4;
        boolean z6;
        boolean z7;
        wk8 wk8Var2;
        int i2;
        byte b;
        long j5;
        rx6 e;
        qx6 qx6Var;
        long j6;
        int i3;
        qx6 d;
        qx6 d2;
        byte b2;
        ef9[] ef9VarArr;
        sx6 sx6Var;
        boolean z8;
        qx6 qx6Var2;
        qx6 qx6Var3;
        int i4;
        qx6 a;
        boolean z9;
        byte b3;
        int i5;
        int i6;
        int i7;
        boolean z10;
        qx6[] qx6VarArr;
        byte b4;
        qx6 qx6Var4;
        byte b5;
        byte b6;
        qx6 c;
        qx6 qx6Var5;
        boolean z11;
        mo6 mo6Var;
        long j7;
        boolean z12;
        this.I.getClass();
        long uptimeMillis = SystemClock.uptimeMillis();
        this.h.i(2);
        wk8 wk8Var3 = this.b0;
        int i8 = wk8Var3.e;
        if (i8 == 1 || i8 == 4) {
            return;
        }
        int i9 = 0;
        if (wk8Var3.a.p() || !this.L.l) {
            j = uptimeMillis;
            i = 5;
        } else {
            this.K.r(this.q0);
            sx6 sx6Var2 = this.K;
            qx6 qx6Var6 = sx6Var2.l;
            if (qx6Var6 == null || (!qx6Var6.g.i && qx6Var6.g() && sx6Var2.l.g.e != -9223372036854775807L && sx6Var2.n < 100)) {
                sx6 sx6Var3 = this.K;
                long j8 = this.q0;
                wk8 wk8Var4 = this.b0;
                j5 = -9223372036854775807L;
                qx6 qx6Var7 = sx6Var3.l;
                if (qx6Var7 == null) {
                    j = uptimeMillis;
                    e = sx6Var3.h(wk8Var4.a, wk8Var4.b, wk8Var4.c, wk8Var4.s, -9223372036854775807L);
                } else {
                    j = uptimeMillis;
                    e = sx6Var3.e(wk8Var4.a, qx6Var7, j8);
                }
                if (e != null) {
                    sx6 sx6Var4 = this.K;
                    qx6 qx6Var8 = sx6Var4.l;
                    long j9 = qx6Var8 == null ? 1000000000000L : (qx6Var8.p + qx6Var8.g.e) - e.b;
                    int i10 = 0;
                    while (true) {
                        if (i10 >= sx6Var4.q.size()) {
                            qx6Var = null;
                            break;
                        }
                        rx6 rx6Var = ((qx6) sx6Var4.q.get(i10)).g;
                        long j10 = rx6Var.e;
                        long j11 = e.e;
                        if ((j10 == -9223372036854775807L || j10 == j11) && rx6Var.b == e.b && rx6Var.a.equals(e.a)) {
                            qx6Var = (qx6) sx6Var4.q.remove(i10);
                            break;
                        }
                        i10++;
                    }
                    if (qx6Var == null) {
                        o84 o84Var = (o84) sx6Var4.e.b;
                        oi0[] oi0VarArr = o84Var.b;
                        qe3 qe3Var = o84Var.d;
                        fd3 fd3Var = o84Var.f;
                        sl8 sl8Var = o84Var.O;
                        fd3Var.getClass();
                        oh2 oh2Var = new oh2(fd3Var, sl8Var);
                        x37 x37Var = o84Var.L;
                        mo6 mo6Var2 = o84Var.e;
                        o84Var.w0.getClass();
                        qx6Var = new qx6(oi0VarArr, j9, qe3Var, oh2Var, x37Var, e, mo6Var2);
                    } else {
                        qx6Var.g = e;
                        qx6Var.p = j9;
                    }
                    qx6 qx6Var9 = sx6Var4.l;
                    if (qx6Var9 == null) {
                        sx6Var4.i = qx6Var;
                        Arrays.fill(sx6Var4.j, qx6Var);
                        Arrays.fill(sx6Var4.k, qx6Var);
                    } else if (qx6Var != qx6Var9.m) {
                        qx6Var9.b();
                        qx6Var9.m = qx6Var;
                        qx6Var9.c();
                    }
                    sx6Var4.o = null;
                    sx6Var4.l = qx6Var;
                    sx6Var4.n++;
                    sx6Var4.q();
                    if (!qx6Var.d) {
                        long j12 = e.b;
                        qx6Var.d = true;
                        qx6Var.a.q(this, j12);
                    } else if (qx6Var.e) {
                        this.h.c(8, qx6Var.a).b();
                    }
                    if (this.K.i == qx6Var) {
                        Q(e.b, true);
                    }
                    t(false);
                }
            } else {
                j5 = -9223372036854775807L;
                j = uptimeMillis;
            }
            if (this.i0) {
                this.i0 = y(this.K.l);
                x0();
            } else {
                C();
            }
            sx6 sx6Var5 = this.K;
            long j13 = 10000000;
            if (!this.f0 && this.S && !this.y0 && !d() && (c = sx6Var5.c()) != null && c == sx6Var5.d() && (qx6Var5 = c.m) != null && (z11 = qx6Var5.e)) {
                a7i.q(z11);
                if (((long) ((qx6Var5.e() - this.q0) / this.y.j().a)) > 10000000) {
                    j6 = 10000000;
                    i3 = 0;
                } else {
                    int i11 = 0;
                    while (true) {
                        qx6[] qx6VarArr2 = sx6Var5.k;
                        if (i11 >= qx6VarArr2.length) {
                            break;
                        }
                        qx6 qx6Var10 = qx6VarArr2[i11];
                        qx6Var10.getClass();
                        qx6VarArr2[i11] = qx6Var10.m;
                        sx6Var5.q();
                        i11++;
                    }
                    ef9[] ef9VarArr2 = this.a;
                    i9 = 0;
                    qx6 c2 = sx6Var5.c();
                    if (c2 != null) {
                        mo6 mo6Var3 = c2.o;
                        boolean z13 = false;
                        while (i9 < ef9VarArr2.length) {
                            if (mo6Var3.u(i9)) {
                                ef9 ef9Var = ef9VarArr2[i9];
                                if (ef9Var.c == null || ef9Var.g()) {
                                    mo6Var = mo6Var3;
                                    j7 = j13;
                                    z12 = false;
                                } else {
                                    ef9 ef9Var2 = ef9VarArr2[i9];
                                    a7i.q(!ef9Var2.g());
                                    if (ef9.k(ef9Var2.a)) {
                                        ef9Var2.d = (byte) 4;
                                    } else {
                                        oi0 oi0Var = ef9Var2.c;
                                        if (oi0Var != null && oi0Var.n != 0) {
                                            ef9Var2.d = (byte) 5;
                                        } else if (ef9Var2.d == 0) {
                                            ef9Var2.d = (byte) 2;
                                        } else {
                                            ef9Var2.d = (byte) 3;
                                        }
                                    }
                                    mo6Var = mo6Var3;
                                    j7 = j13;
                                    z12 = false;
                                    h(c2, i9, false, c2.e());
                                }
                            } else {
                                mo6Var = mo6Var3;
                                j7 = j13;
                                z12 = z13;
                            }
                            i9++;
                            z13 = z12;
                            mo6Var3 = mo6Var;
                            j13 = j7;
                        }
                        j6 = j13;
                        boolean z14 = z13;
                        i3 = z14;
                        if (d()) {
                            this.x0 = c2.a.o();
                            i3 = z14;
                            if (!c2.g()) {
                                sx6Var5.s(c2);
                                t(z14);
                                C();
                                i3 = z14;
                            }
                        }
                    }
                }
                boolean z15 = this.S;
                ef9[] ef9VarArr3 = this.a;
                sx6 sx6Var6 = this.K;
                d = sx6Var6.d();
                if (d != null) {
                    if (d.m != null && !this.f0) {
                        qx6 d3 = sx6Var6.d();
                        if (d3.e) {
                            ef9[] ef9VarArr4 = this.a;
                            int length = ef9VarArr4.length;
                            int i12 = i3;
                            while (true) {
                                if (i12 < length) {
                                    ef9 ef9Var3 = ef9VarArr4[i12];
                                    if (!ef9Var3.e(d3, ef9Var3.a) || !ef9Var3.e(d3, ef9Var3.c)) {
                                        break;
                                    } else {
                                        i12++;
                                    }
                                } else if (!d() || sx6Var6.c() != sx6Var6.d()) {
                                    qx6 qx6Var11 = d.m;
                                    if (qx6Var11.e || this.q0 >= qx6Var11.e()) {
                                        boolean z16 = d.m.e;
                                        if (z16) {
                                            a7i.q(z16);
                                        }
                                        mo6 mo6Var4 = d.o;
                                        int i13 = i3;
                                        while (true) {
                                            qx6VarArr = sx6Var6.j;
                                            if (i13 >= qx6VarArr.length) {
                                                break;
                                            }
                                            qx6[] qx6VarArr3 = sx6Var6.k;
                                            qx6 qx6Var12 = qx6VarArr3[i13];
                                            qx6 qx6Var13 = qx6VarArr[i13];
                                            if (qx6Var12 == qx6Var13) {
                                                qx6Var13.getClass();
                                                qx6VarArr3[i13] = qx6Var13.m;
                                            }
                                            qx6 qx6Var14 = qx6VarArr[i13];
                                            qx6Var14.getClass();
                                            qx6VarArr[i13] = qx6Var14.m;
                                            sx6Var6.q();
                                            qx6VarArr[i13].getClass();
                                            i13++;
                                        }
                                        qx6 qx6Var15 = qx6VarArr[i3];
                                        qx6Var15.getClass();
                                        mo6 mo6Var5 = qx6Var15.o;
                                        zye zyeVar = this.b0.a;
                                        long j14 = j5;
                                        C0(zyeVar, qx6Var15.g.a, zyeVar, d.g.a, -9223372036854775807L, false);
                                        if (qx6Var15.e && ((z15 && this.x0 != j14) || qx6Var15.a.o() != j14)) {
                                            this.x0 = j14;
                                            boolean z17 = z15 && !this.y0;
                                            if (z17) {
                                                int i14 = 0;
                                                while (true) {
                                                    if (i14 >= ef9VarArr3.length) {
                                                        break;
                                                    }
                                                    boolean u = mo6Var5.u(i14);
                                                    r84[] r84VarArr = (r84[]) mo6Var5.d;
                                                    if (u && ef9VarArr3[i14].a.b != -2 && !rj7.a(r84VarArr[i14].n().t, r84VarArr[i14].n().l) && !ef9VarArr3[i14].g()) {
                                                        z17 = false;
                                                        break;
                                                    }
                                                    i14++;
                                                }
                                            }
                                            if (!z17) {
                                                long e2 = qx6Var15.e();
                                                int length2 = ef9VarArr3.length;
                                                int i15 = 0;
                                                while (i15 < length2) {
                                                    ef9 ef9Var4 = ef9VarArr3[i15];
                                                    oi0 oi0Var2 = ef9Var4.c;
                                                    oi0 oi0Var3 = ef9Var4.a;
                                                    if (ef9.k(oi0Var3) && (b6 = ef9Var4.d) != 5 && b6 != 2) {
                                                        ef9.o(oi0Var3, e2);
                                                    }
                                                    if (oi0Var2 == null || oi0Var2.n == 0 || (b5 = ef9Var4.d) == 4 || b5 == 3) {
                                                        qx6Var4 = qx6Var15;
                                                    } else {
                                                        qx6Var4 = qx6Var15;
                                                        ef9.o(oi0Var2, e2);
                                                    }
                                                    i15++;
                                                    qx6Var15 = qx6Var4;
                                                }
                                                qx6 qx6Var16 = qx6Var15;
                                                if (!qx6Var16.g()) {
                                                    sx6Var6.s(qx6Var16);
                                                    t(false);
                                                    C();
                                                }
                                            }
                                        }
                                        for (ef9 ef9Var5 : ef9VarArr3) {
                                            long e3 = qx6Var15.e();
                                            oi0 oi0Var4 = ef9Var5.a;
                                            int i16 = ef9Var5.b;
                                            boolean u2 = mo6Var4.u(i16);
                                            boolean u3 = mo6Var5.u(i16);
                                            oi0 oi0Var5 = ef9Var5.c;
                                            if (oi0Var5 == null || (b4 = ef9Var5.d) == 4 || b4 == 3 || (b4 == 0 && ef9.k(oi0Var4))) {
                                                oi0Var5 = oi0Var4;
                                            }
                                            if (u2 && !oi0Var5.H) {
                                                boolean z18 = oi0Var4.b == -2;
                                                df9 df9Var = ((df9[]) mo6Var4.c)[i16];
                                                df9 df9Var2 = ((df9[]) mo6Var5.c)[i16];
                                                if (!u3 || !Objects.equals(df9Var2, df9Var) || z18 || ef9Var5.g()) {
                                                    ef9.o(oi0Var5, e3);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else if (d.g.i || this.f0) {
                        for (ef9 ef9Var6 : ef9VarArr3) {
                            if (ef9Var6.i(d)) {
                                oi0 d4 = ef9Var6.d(d);
                                d4.getClass();
                                if (d4.k()) {
                                    long j15 = d.g.e;
                                    long j16 = (j15 == j5 || j15 == Long.MIN_VALUE) ? j5 : j15 + d.p;
                                    oi0 d5 = ef9Var6.d(d);
                                    d5.getClass();
                                    ef9.o(d5, j16);
                                }
                            }
                        }
                    }
                }
                sx6 sx6Var7 = this.K;
                d2 = sx6Var7.d();
                if (d2 != null && sx6Var7.i != d2) {
                    for (i7 = 0; i7 < this.a.length; i7++) {
                        if (!d2.h[i7]) {
                            qx6 d6 = sx6Var7.d();
                            mo6 mo6Var6 = d6.o;
                            ef9[] ef9VarArr5 = this.a;
                            boolean z19 = true;
                            for (ef9 ef9Var7 : ef9VarArr5) {
                                int c3 = ef9Var7.c();
                                gd3 gd3Var = this.y;
                                int m = ef9Var7.m(ef9Var7.a, d6, mo6Var6, gd3Var);
                                int m2 = ef9Var7.m(ef9Var7.c, d6, mo6Var6, gd3Var);
                                if (m == 1) {
                                    m = m2;
                                }
                                if ((m & 2) != 0 && (z10 = this.n0) && z10) {
                                    this.n0 = false;
                                    if (this.b0.p) {
                                        this.h.j(2);
                                    }
                                }
                                this.o0 -= c3 - ef9Var7.c();
                                z19 &= (m & 1) != 0;
                            }
                            if (z19) {
                                for (int i17 = 0; i17 < ef9VarArr5.length; i17++) {
                                    if (mo6Var6.u(i17) && !ef9VarArr5[i17].i(d6)) {
                                        h(d6, i17, false, d6.e());
                                    }
                                }
                            }
                            b2 = 3;
                            if (z19) {
                                a0(sx6Var7.d());
                            }
                            ef9VarArr = this.a;
                            sx6Var = this.K;
                            z8 = false;
                            loop9: while (s0() && !this.f0 && (qx6Var2 = sx6Var.i) != null && (qx6Var3 = qx6Var2.m) != null && this.q0 >= qx6Var3.e()) {
                                for (i4 = 0; i4 < this.a.length; i4++) {
                                    if (!qx6Var3.h[i4]) {
                                        break loop9;
                                    }
                                }
                                if (z8) {
                                    E(-1);
                                }
                                this.y0 = false;
                                a = sx6Var.a();
                                a.getClass();
                                if (this.b0.b.a.equals(a.g.a.a)) {
                                    k37 k37Var = this.b0.b;
                                    if (k37Var.b == -1) {
                                        k37 k37Var2 = a.g.a;
                                        if (k37Var2.b == -1 && k37Var.e != k37Var2.e) {
                                            z9 = true;
                                            rx6 rx6Var2 = a.g;
                                            k37 k37Var3 = rx6Var2.a;
                                            boolean z20 = z9;
                                            long j17 = rx6Var2.b;
                                            b3 = b2;
                                            this.b0 = x(k37Var3, j17, rx6Var2.d, j17, !z20, 0);
                                            P();
                                            B0();
                                            for (i5 = 0; i5 < ef9VarArr.length; i5++) {
                                                if ((!this.S ? false : this.a[i5].g()) && a == sx6Var.k[i5]) {
                                                    ef9 ef9Var8 = ef9VarArr[i5];
                                                    byte b7 = ef9Var8.d;
                                                    if (b7 == 4 || b7 == 5) {
                                                        boolean z21 = b7 == 5;
                                                        oi0 oi0Var6 = ef9Var8.a;
                                                        oi0 oi0Var7 = ef9Var8.c;
                                                        if (z21) {
                                                            oi0Var7.getClass();
                                                            oi0Var7.d(17, oi0Var6);
                                                        } else {
                                                            oi0Var7.getClass();
                                                            oi0Var6.d(17, oi0Var7);
                                                        }
                                                        ef9Var8.d = ef9Var8.d == 5 ? (byte) 0 : (byte) 1;
                                                    } else if (b7 == 2) {
                                                        ef9Var8.d = (byte) 0;
                                                    } else if (b7 == b3) {
                                                        ef9Var8.d = (byte) 1;
                                                    }
                                                }
                                            }
                                            if (this.b0.e == b3) {
                                                u0();
                                            }
                                            mo6 mo6Var7 = sx6Var.i.o;
                                            for (i6 = 0; i6 < ef9VarArr.length; i6++) {
                                                if (mo6Var7.u(i6)) {
                                                    ef9 ef9Var9 = ef9VarArr[i6];
                                                    oi0 oi0Var8 = ef9Var9.c;
                                                    oi0 oi0Var9 = ef9Var9.a;
                                                    if (ef9.k(oi0Var9)) {
                                                        oi0Var9.f();
                                                    } else if (oi0Var8 != null && oi0Var8.n != 0) {
                                                        oi0Var8.f();
                                                    }
                                                }
                                            }
                                            b2 = b3;
                                            z8 = true;
                                        }
                                    }
                                }
                                z9 = false;
                                rx6 rx6Var22 = a.g;
                                k37 k37Var32 = rx6Var22.a;
                                boolean z202 = z9;
                                long j172 = rx6Var22.b;
                                b3 = b2;
                                this.b0 = x(k37Var32, j172, rx6Var22.d, j172, !z202, 0);
                                P();
                                B0();
                                while (i5 < ef9VarArr.length) {
                                }
                                if (this.b0.e == b3) {
                                }
                                mo6 mo6Var72 = sx6Var.i.o;
                                while (i6 < ef9VarArr.length) {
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
                ef9VarArr = this.a;
                sx6Var = this.K;
                z8 = false;
                loop9: while (s0()) {
                    while (i4 < this.a.length) {
                    }
                    if (z8) {
                    }
                    this.y0 = false;
                    a = sx6Var.a();
                    a.getClass();
                    if (this.b0.b.a.equals(a.g.a.a)) {
                    }
                    z9 = false;
                    rx6 rx6Var222 = a.g;
                    k37 k37Var322 = rx6Var222.a;
                    boolean z2022 = z9;
                    long j1722 = rx6Var222.b;
                    b3 = b2;
                    this.b0 = x(k37Var322, j1722, rx6Var222.d, j1722, !z2022, 0);
                    P();
                    B0();
                    while (i5 < ef9VarArr.length) {
                    }
                    if (this.b0.e == b3) {
                    }
                    mo6 mo6Var722 = sx6Var.i.o;
                    while (i6 < ef9VarArr.length) {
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
            ef9[] ef9VarArr32 = this.a;
            sx6 sx6Var62 = this.K;
            d = sx6Var62.d();
            if (d != null) {
            }
            sx6 sx6Var72 = this.K;
            d2 = sx6Var72.d();
            if (d2 != null) {
                while (i7 < this.a.length) {
                }
            }
            b2 = 3;
            ef9VarArr = this.a;
            sx6Var = this.K;
            z8 = false;
            loop9: while (s0()) {
            }
            i = 5;
            this.w0.getClass();
        }
        qx6 qx6Var17 = this.K.i;
        long j18 = j;
        if (qx6Var17 == null) {
            U(j18);
            return;
        }
        Trace.beginSection("doSomeWork");
        B0();
        if (qx6Var17.e) {
            this.I.getClass();
            this.r0 = pjf.X(SystemClock.elapsedRealtime());
            qx6Var17.a.m(this.b0.s - this.x);
            int i18 = 0;
            boolean z22 = false;
            z = true;
            z2 = true;
            while (true) {
                ef9[] ef9VarArr6 = this.a;
                if (i18 >= ef9VarArr6.length) {
                    break;
                }
                ef9 ef9Var10 = ef9VarArr6[i18];
                if (ef9Var10.c() == 0) {
                    G(i18, false);
                } else {
                    long j19 = this.q0;
                    long j20 = this.r0;
                    oi0 oi0Var10 = ef9Var10.c;
                    oi0 oi0Var11 = ef9Var10.a;
                    if (ef9.k(oi0Var11)) {
                        oi0Var11.B(j19, j20);
                    }
                    if (oi0Var10 != null && oi0Var10.n != 0) {
                        oi0Var10.B(j19, j20);
                    }
                    boolean z23 = z2 && ef9Var10.f();
                    boolean z24 = (this.Y && ef9Var10.j() && ((b = ef9Var10.a.b) == 2 || b == 4) && !ef9Var10.f()) ? true : z22;
                    oi0 d7 = ef9Var10.d(qx6Var17);
                    boolean z25 = d7 == null || d7.k() || d7.m() || d7.l();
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
            if (this.Y && !z22 && !this.h.a.hasMessages(37)) {
                this.h.a(37).b();
            }
        } else {
            qx6Var17.a.k();
            z = true;
            z2 = true;
        }
        long j21 = qx6Var17.g.e;
        if (z2 && qx6Var17.e) {
            j2 = -9223372036854775807L;
            if (j21 == -9223372036854775807L || j21 <= this.b0.s) {
                z3 = true;
                if (z3 && this.f0) {
                    this.f0 = false;
                    int i19 = this.b0.n;
                    this.c0.a(0);
                    A0(this.T.c(this.b0.e, false), i19, i, false);
                }
                if (z3 || !qx6Var17.g.i) {
                    wk8Var = this.b0;
                    if (wk8Var.e != 2) {
                        sx6 sx6Var8 = this.K;
                        if (this.o0 == 0) {
                            z6 = B();
                            j3 = j2;
                        } else {
                            if (z) {
                                if (wk8Var.g) {
                                    qx6 qx6Var18 = sx6Var8.i;
                                    long j22 = t0(wk8Var.a, qx6Var18.g.a) ? this.M.h : j2;
                                    qx6 qx6Var19 = sx6Var8.l;
                                    boolean z26 = qx6Var19.g() && qx6Var19.g.i;
                                    boolean z27 = qx6Var19.g.a.c() && !qx6Var19.e;
                                    if (!z26 && !z27) {
                                        long m3 = m(qx6Var19.d());
                                        fd3 fd3Var2 = this.f;
                                        sl8 sl8Var2 = this.O;
                                        zye zyeVar2 = this.b0.a;
                                        k37 k37Var4 = qx6Var18.g.a;
                                        float f = this.y.j().a;
                                        j3 = j2;
                                        boolean z28 = this.b0.l;
                                        boolean z29 = this.g0;
                                        fd3Var2.getClass();
                                        long j23 = j22;
                                        sw6 sw6Var = zyeVar2.m(zyeVar2.g(k37Var4.a, fd3Var2.b).c, fd3Var2.a, 0L).b.b;
                                        if (sw6Var != null) {
                                            String scheme = sw6Var.a.getScheme();
                                            if (TextUtils.isEmpty(scheme) || fd3.r.contains(scheme)) {
                                                z5 = true;
                                                long J = pjf.J(m3, f);
                                                j4 = !z29 ? z5 ? fd3Var2.k : fd3Var2.j : z5 ? fd3Var2.i : fd3Var2.h;
                                                if (j23 != j3) {
                                                    j4 = Math.min(j23 / 2, j4);
                                                }
                                                if (j4 > 0 && J < j4) {
                                                    if (!(!z5 ? fd3Var2.m : false)) {
                                                        int b8 = fd3Var2.b(sl8Var2);
                                                        ed3 ed3Var = (ed3) fd3Var2.p.get(sl8Var2);
                                                        ed3Var.getClass();
                                                    }
                                                }
                                                z6 = true;
                                            }
                                        }
                                        z5 = false;
                                        long J2 = pjf.J(m3, f);
                                        if (!z29) {
                                        }
                                        if (j23 != j3) {
                                        }
                                        if (j4 > 0) {
                                            if (!(!z5 ? fd3Var2.m : false)) {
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
                                gd3 gd3Var2 = this.y;
                                z4 = true;
                                gd3Var2.b = true;
                                ((ff2) gd3Var2.c).c();
                                u0();
                                if (this.b0.e == 2) {
                                    int i20 = 0;
                                    while (true) {
                                        ef9[] ef9VarArr7 = this.a;
                                        if (i20 >= ef9VarArr7.length) {
                                            break;
                                        }
                                        if (ef9VarArr7[i20].i(qx6Var17)) {
                                            F(i20);
                                        }
                                        i20++;
                                    }
                                    wk8 wk8Var5 = this.b0;
                                    if (!wk8Var5.g && wk8Var5.r < 500000 && y(this.K.l) && s0()) {
                                        long j24 = this.v0;
                                        xjb xjbVar = this.I;
                                        if (j24 == -9223372036854775807L) {
                                            xjbVar.getClass();
                                            this.v0 = SystemClock.elapsedRealtime();
                                        } else {
                                            xjbVar.getClass();
                                            if (SystemClock.elapsedRealtime() - this.v0 >= 4000) {
                                                throw new tgb(0, 4000);
                                            }
                                        }
                                        boolean z30 = (s0() || this.b0.e != 3) ? false : z4;
                                        z7 = (!this.n0 && this.m0 && z30) ? z4 : false;
                                        wk8Var2 = this.b0;
                                        if (wk8Var2.p != z7) {
                                            wk8Var2 = wk8Var2.i(z7);
                                            this.b0 = wk8Var2;
                                        }
                                        this.m0 = false;
                                        if (!z7 && (i2 = wk8Var2.e) != 4 && (z30 || i2 == 2 || (i2 == 3 && this.o0 != 0))) {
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
                                wk8Var2 = this.b0;
                                if (wk8Var2.p != z7) {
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
                    if (this.b0.e == 3 && (this.o0 != 0 ? !z : !B())) {
                        D0(s0(), false);
                        o0(2);
                        if (this.g0) {
                            for (qx6 qx6Var20 = this.K.i; qx6Var20 != null; qx6Var20 = qx6Var20.m) {
                                for (r84 r84Var : (r84[]) qx6Var20.o.d) {
                                    if (r84Var != null) {
                                        r84Var.t();
                                    }
                                }
                            }
                            dd3 dd3Var = this.M;
                            long j25 = dd3Var.h;
                            if (j25 != j3) {
                                long j26 = j25 + dd3Var.b;
                                dd3Var.h = j26;
                                long j27 = dd3Var.g;
                                if (j27 != j3 && j26 > j27) {
                                    dd3Var.h = j27;
                                }
                                dd3Var.l = j3;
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
                    wk8Var2 = this.b0;
                    if (wk8Var2.p != z7) {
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
                wk8Var2 = this.b0;
                if (wk8Var2.p != z7) {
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
        wk8Var = this.b0;
        if (wk8Var.e != 2) {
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
        wk8Var2 = this.b0;
        if (wk8Var2.p != z7) {
        }
        this.m0 = false;
        if (!z7) {
        }
        Trace.endSection();
    }

    public final void g0(boolean z) {
        this.e0 = z;
        P();
        if (this.f0 && z()) {
            V(true);
            t(false);
        }
    }

    public final void h(qx6 qx6Var, int i, boolean z, long j) {
        ef9 ef9Var = this.a[i];
        boolean j2 = ef9Var.j();
        oi0 oi0Var = ef9Var.a;
        if (j2) {
            return;
        }
        boolean z2 = qx6Var == this.K.i;
        mo6 mo6Var = qx6Var.o;
        df9 df9Var = ((df9[]) mo6Var.c)[i];
        r84 r84Var = ((r84[]) mo6Var.d)[i];
        boolean z3 = s0() && this.b0.e == 3;
        boolean z4 = !z && z3;
        this.o0++;
        ax9 ax9Var = qx6Var.c[i];
        long j3 = qx6Var.p;
        k37 k37Var = qx6Var.g.a;
        oi0 oi0Var2 = ef9Var.c;
        int length = r84Var != null ? r84Var.length() : 0;
        qq4[] qq4VarArr = new qq4[length];
        for (int i2 = 0; i2 < length; i2++) {
            r84Var.getClass();
            qq4VarArr[i2] = r84Var.i(i2);
        }
        byte b = ef9Var.d;
        gd3 gd3Var = this.y;
        if (b == 0 || b == 2 || b == 5) {
            ef9Var.e = true;
            a7i.q(oi0Var.n == 0);
            oi0Var.d = df9Var;
            oi0Var.K = k37Var;
            oi0Var.n = (byte) 1;
            oi0Var.p(z4, z2);
            oi0Var.C(qq4VarArr, ax9Var, j, j3, k37Var);
            oi0Var.D(j, z4, true);
            gd3Var.f(oi0Var);
        } else {
            ef9Var.f = true;
            oi0Var2.getClass();
            a7i.q(oi0Var2.n == 0);
            oi0Var2.d = df9Var;
            oi0Var2.K = k37Var;
            oi0Var2.n = (byte) 1;
            oi0Var2.p(z4, z2);
            oi0Var2.C(qq4VarArr, ax9Var, j, j3, k37Var);
            oi0Var2.D(j, z4, true);
            gd3Var.f(oi0Var2);
        }
        i84 i84Var = new i84(this);
        oi0 d = ef9Var.d(qx6Var);
        d.getClass();
        d.d(11, i84Var);
        if (z3 && z2) {
            ef9Var.p();
        }
    }

    public final void h0(xk8 xk8Var) {
        this.h.i(16);
        gd3 gd3Var = this.y;
        gd3Var.b(xk8Var);
        xk8 j = gd3Var.j();
        w(j, j.a, true, true);
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        zjb zjbVar;
        int i;
        qx6 qx6Var;
        k37 k37Var;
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
                    W((n84) message.obj);
                    break;
                case 4:
                    h0((xk8) message.obj);
                    break;
                case 5:
                    this.V = (b3a) message.obj;
                    break;
                case 6:
                    v0(false, true);
                    break;
                case 7:
                    K((bs2) message.obj);
                    return true;
                case 8:
                    v((px6) message.obj);
                    break;
                case 9:
                    q((px6) message.obj);
                    break;
                case 10:
                    this.d.i((r8f) message.obj);
                    N();
                    break;
                case 11:
                    j0(message.arg1);
                    break;
                case 12:
                    m0(message.arg1 != 0);
                    break;
                case 13:
                    d0(message.arg1 != 0, (bs2) message.obj);
                    break;
                case 14:
                    Y((wl8) message.obj);
                    break;
                case 15:
                    Z((wl8) message.obj);
                    break;
                case 16:
                    xk8 xk8Var = (xk8) message.obj;
                    w(xk8Var, xk8Var.a, true, false);
                    break;
                case 17:
                    f0((j84) message.obj);
                    break;
                case 18:
                    b((j84) message.obj, message.arg1);
                    break;
                case 19:
                    I((k84) message.obj);
                    break;
                case 20:
                    M(message.arg1, message.arg2, (fna) message.obj);
                    break;
                case 21:
                    n0((fna) message.obj);
                    break;
                case 22:
                    H();
                    break;
                case 23:
                    g0(message.arg1 != 0);
                    break;
                case 24:
                    this.U = message.arg1 != 0;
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
                    i0((p74) message.obj);
                    break;
                case 29:
                    J();
                    break;
                case ws7.S /* 30 */:
                    Pair pair = (Pair) message.obj;
                    q0(pair.first, (bs2) pair.second);
                    break;
                case 31:
                    b0((i10) message.obj, message.arg1 != 0);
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
                    p0((jmf) message.obj);
                    break;
                case 36:
                    k0(((Boolean) message.obj).booleanValue());
                    break;
                case 37:
                    this.Y = false;
                    n84 n84Var = this.Z;
                    if (n84Var != null) {
                        W(n84Var);
                        this.Z = null;
                        break;
                    }
                    break;
                case 38:
                    l0((gz9) message.obj);
                    break;
                case 39:
                    e0((h84) message.obj);
                    break;
                case 40:
                    c0(message.arg1);
                    break;
                default:
                    return false;
            }
        } catch (dj0 e) {
            s(e, 1002);
        } catch (it3 e2) {
            s(e2, e2.a);
        } catch (RuntimeException e3) {
            n74 n74Var = new n74(2, e3, ((e3 instanceof IllegalStateException) || (e3 instanceof IllegalArgumentException)) ? 1004 : 1000);
            log.e("ExoPlayerImplInternal", "Playback error", n74Var);
            v0(true, false);
            this.b0 = this.b0.f(n74Var);
        } catch (k48 e4) {
            boolean z2 = e4.a;
            byte b = e4.b;
            if (b == 1) {
                i2 = z2 ? 3001 : 3003;
            } else {
                if (b == 4) {
                    i2 = z2 ? 3002 : 3004;
                }
                s(e4, r3);
            }
            r3 = i2;
            s(e4, r3);
        } catch (n74 e5) {
            e = e5;
            byte b2 = e.d;
            sx6 sx6Var = this.K;
            if (b2 == 1 && e.r == null) {
                ef9 ef9Var = this.a[e.f];
                qx6 qx6Var2 = sx6Var.i;
                while (true) {
                    if (qx6Var2 == null) {
                        qx6Var2 = sx6Var.d();
                        break;
                    }
                    if (ef9Var.i(qx6Var2)) {
                        break;
                    }
                    qx6Var2 = qx6Var2.m;
                }
                if (qx6Var2 != null) {
                    e = e.a(qx6Var2.g.a);
                }
            }
            int i4 = e.f;
            byte b3 = e.d;
            zjb zjbVar2 = this.h;
            if (b3 == 1 && (k37Var = e.r) != null && A(i4, k37Var)) {
                this.y0 = true;
                e();
                qx6 k = sx6Var.k(i4);
                qx6 qx6Var3 = sx6Var.i;
                if (qx6Var3 != k) {
                    while (qx6Var3 != null) {
                        qx6 qx6Var4 = qx6Var3.m;
                        if (qx6Var4 == k) {
                            break;
                        }
                        qx6Var3 = qx6Var4;
                    }
                }
                sx6Var.s(qx6Var3);
                if (this.b0.e != 4) {
                    C();
                    zjbVar2.j(2);
                }
            } else {
                n74 n74Var2 = this.u0;
                if (n74Var2 != null) {
                    n74Var2.addSuppressed(e);
                    e = this.u0;
                }
                if (e.d != 1 || sx6Var.i == sx6Var.f()) {
                    zjbVar = zjbVar2;
                } else {
                    qx6 qx6Var5 = sx6Var.i;
                    while (true) {
                        if (qx6Var5 == null) {
                            qx6Var5 = sx6Var.d();
                            break;
                        }
                        if (qx6Var5.g.a.equals(e.r)) {
                            break;
                        }
                        qx6Var5 = qx6Var5.m;
                    }
                    while (true) {
                        qx6Var = sx6Var.i;
                        if (qx6Var == qx6Var5) {
                            break;
                        }
                        sx6Var.a();
                    }
                    a7i.k(qx6Var);
                    E(message.what);
                    rx6 rx6Var = qx6Var.g;
                    k37 k37Var2 = rx6Var.a;
                    long j = rx6Var.b;
                    zjbVar = zjbVar2;
                    this.b0 = x(k37Var2, j, rx6Var.d, j, true, 0);
                }
                if (e.s && (this.u0 == null || (i = e.a) == 5004 || i == 5003)) {
                    log.h("ExoPlayerImplInternal", "Recoverable renderer error", e);
                    if (this.u0 == null) {
                        this.u0 = e;
                    }
                    yjb c = zjbVar.c(25, e);
                    Handler handler = zjbVar.a;
                    Message message2 = c.a;
                    message2.getClass();
                    handler.sendMessageAtFrontOfQueue(message2);
                    c.a();
                } else {
                    log.e("ExoPlayerImplInternal", "Playback error", e);
                    v0(true, false);
                    this.b0 = this.b0.f(e);
                }
            }
        } catch (w73 e6) {
            s(e6, e6.a);
        } catch (IOException e7) {
            s(e7, 2000);
        }
        E(message.what);
        return true;
    }

    public final void i(long j, boolean[] zArr) {
        ef9[] ef9VarArr;
        o84 o84Var;
        long j2;
        a7i.q(!z());
        qx6 d = this.K.d();
        mo6 mo6Var = d.o;
        int i = 0;
        while (true) {
            ef9VarArr = this.a;
            if (i >= ef9VarArr.length) {
                break;
            }
            if (!mo6Var.u(i)) {
                ef9VarArr[i].n();
            }
            i++;
        }
        int i2 = 0;
        while (i2 < ef9VarArr.length) {
            if (!mo6Var.u(i2) || ef9VarArr[i2].i(d)) {
                o84Var = this;
                j2 = j;
            } else {
                o84Var = this;
                j2 = j;
                o84Var.h(d, i2, zArr[i2], j2);
            }
            i2++;
            this = o84Var;
            j = j2;
        }
    }

    public final void i0(p74 p74Var) {
        this.w0 = p74Var;
        zye zyeVar = this.b0.a;
        sx6 sx6Var = this.K;
        sx6Var.getClass();
        p74Var.getClass();
        if (sx6Var.q.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < sx6Var.q.size(); i++) {
            ((qx6) sx6Var.q.get(i)).i();
        }
        sx6Var.q = arrayList;
        sx6Var.m = null;
        sx6Var.p();
    }

    public final long j(zye zyeVar, Object obj, long j) {
        wye wyeVar = this.w;
        int i = zyeVar.g(obj, wyeVar).c;
        yye yyeVar = this.s;
        zyeVar.n(i, yyeVar);
        if (yyeVar.e != -9223372036854775807L && yyeVar.a() && yyeVar.h) {
            return pjf.X(pjf.G(yyeVar.f) - yyeVar.e) - (j + wyeVar.e);
        }
        return -9223372036854775807L;
    }

    public final void j0(int i) {
        this.j0 = i;
        zye zyeVar = this.b0.a;
        sx6 sx6Var = this.K;
        sx6Var.g = i;
        int w = sx6Var.w(zyeVar);
        if ((w & 1) != 0) {
            V(true);
        } else if ((w & 2) != 0) {
            e();
        }
        t(false);
    }

    public final Pair k(zye zyeVar) {
        long j = 0;
        if (zyeVar.p()) {
            return Pair.create(wk8.u, 0L);
        }
        int a = zyeVar.a(this.k0);
        Pair i = zyeVar.i(this.s, this.w, a, -9223372036854775807L);
        k37 u = this.K.u(this.b0, zyeVar, i.first, 0L, true, false);
        long longValue = ((Long) i.second).longValue();
        if (u.c()) {
            Object obj = u.a;
            wye wyeVar = this.w;
            zyeVar.g(obj, wyeVar);
            if (u.c == wyeVar.e(u.b)) {
                ha haVar = ha.c;
            }
        } else {
            j = longValue;
        }
        return Pair.create(u, Long.valueOf(j));
    }

    public final void k0(boolean z) {
        if (!z) {
            n84 n84Var = this.Z;
            zjb zjbVar = this.h;
            if (n84Var != null && this.Y && !zjbVar.a.hasMessages(37)) {
                this.a0++;
            }
            int i = this.a0;
            if (i > 0) {
                this.R.f(new w03((Object) this, i, (byte) 8));
            }
            this.a0 = 0;
            this.Y = false;
            zjbVar.i(37);
            n84 n84Var2 = this.Z;
            if (n84Var2 != null) {
                W(n84Var2);
                this.Z = null;
                this.Y = false;
            }
        }
        this.X = z;
        c();
    }

    public final long l(qx6 qx6Var, int i) {
        if (qx6Var == null) {
            return 0L;
        }
        if (qx6Var.e) {
            ef9[] ef9VarArr = this.a;
            if (ef9VarArr[i].i(qx6Var)) {
                oi0 d = ef9VarArr[i].d(qx6Var);
                Objects.requireNonNull(d);
                return d.y;
            }
        }
        return qx6Var.p;
    }

    public final void l0(gz9 gz9Var) {
        this.W = gz9Var;
        c();
    }

    public final long m(long j) {
        qx6 qx6Var = this.K.l;
        if (qx6Var == null) {
            return 0L;
        }
        return Math.max(0L, j - (this.q0 - qx6Var.p));
    }

    public final void m0(boolean z) {
        this.k0 = z;
        zye zyeVar = this.b0.a;
        sx6 sx6Var = this.K;
        sx6Var.h = z;
        int w = sx6Var.w(zyeVar);
        if ((w & 1) != 0) {
            V(true);
        } else if ((w & 2) != 0) {
            e();
        }
        t(false);
    }

    public final void n(int i) {
        wk8 wk8Var = this.b0;
        A0(i, wk8Var.n, wk8Var.m, wk8Var.l);
    }

    public final void n0(fna fnaVar) {
        this.c0.a(1);
        x37 x37Var = this.L;
        int size = x37Var.c.size();
        if (fnaVar.c() != size) {
            fnaVar = fnaVar.a().b(0, size);
        }
        x37Var.k = fnaVar;
        u(x37Var.b(), false);
    }

    public final void o() {
        r0(this.z0);
    }

    public final void o0(int i) {
        wk8 wk8Var = this.b0;
        if (wk8Var.e != i) {
            if (i != 2) {
                this.v0 = -9223372036854775807L;
            }
            if (i != 3 && wk8Var.p) {
                wk8Var = wk8Var.i(false);
                this.b0 = wk8Var;
            }
            this.b0 = wk8Var.h(i);
        }
    }

    @Override // ox6
    public final void p(px6 px6Var) {
        this.h.c(8, px6Var).b();
    }

    public final void p0(jmf jmfVar) {
        for (ef9 ef9Var : this.a) {
            oi0 oi0Var = ef9Var.a;
            byte b = oi0Var.b;
            if (b == 2 || b == 4) {
                oi0Var.d(7, jmfVar);
                oi0 oi0Var2 = ef9Var.c;
                if (oi0Var2 != null) {
                    oi0Var2.d(7, jmfVar);
                }
            }
        }
    }

    public final void q(px6 px6Var) {
        sx6 sx6Var = this.K;
        qx6 qx6Var = sx6Var.l;
        if (qx6Var != null && qx6Var.a == px6Var) {
            sx6Var.r(this.q0);
            C();
            return;
        }
        qx6 qx6Var2 = sx6Var.m;
        if (qx6Var2 == null || qx6Var2.a != px6Var) {
            return;
        }
        D();
    }

    public final void q0(Object obj, bs2 bs2Var) {
        for (ef9 ef9Var : this.a) {
            oi0 oi0Var = ef9Var.a;
            if (oi0Var.b == 2) {
                byte b = ef9Var.d;
                if (b == 5 || b == 3 || b == 1) {
                    oi0 oi0Var2 = ef9Var.c;
                    oi0Var2.getClass();
                    oi0Var2.d(1, obj);
                } else {
                    oi0Var.d(1, obj);
                }
            }
        }
        int i = this.b0.e;
        if (i == 3 || i == 2) {
            this.h.j(2);
        }
        if (bs2Var != null) {
            bs2Var.e();
        }
    }

    @Override // aca
    public final void r(bca bcaVar) {
        this.h.c(9, (px6) bcaVar).b();
    }

    public final void r0(float f) {
        this.z0 = f;
        float f2 = f * this.T.g;
        for (ef9 ef9Var : this.a) {
            oi0 oi0Var = ef9Var.a;
            if (oi0Var.b == 1) {
                oi0Var.d(2, Float.valueOf(f2));
                oi0 oi0Var2 = ef9Var.c;
                if (oi0Var2 != null) {
                    oi0Var2.d(2, Float.valueOf(f2));
                }
            }
        }
    }

    public final void s(IOException iOException, int i) {
        n74 n74Var = new n74(0, iOException, i);
        qx6 qx6Var = this.K.i;
        if (qx6Var != null) {
            n74Var = n74Var.a(qx6Var.g.a);
        }
        log.e("ExoPlayerImplInternal", "Playback error", n74Var);
        v0(false, false);
        this.b0 = this.b0.f(n74Var);
    }

    public final boolean s0() {
        wk8 wk8Var = this.b0;
        return wk8Var.l && wk8Var.n == 0;
    }

    public final void t(boolean z) {
        qx6 qx6Var = this.K.l;
        k37 k37Var = qx6Var == null ? this.b0.b : qx6Var.g.a;
        boolean equals = this.b0.k.equals(k37Var);
        if (!equals) {
            this.b0 = this.b0.c(k37Var);
        }
        wk8 wk8Var = this.b0;
        wk8Var.q = qx6Var == null ? wk8Var.s : qx6Var.d();
        wk8 wk8Var2 = this.b0;
        wk8Var2.r = m(wk8Var2.q);
        if ((!equals || z) && qx6Var != null && qx6Var.e) {
            y0(qx6Var.g.a, qx6Var.o);
        }
    }

    public final boolean t0(zye zyeVar, k37 k37Var) {
        if (k37Var.c() || zyeVar.p()) {
            return false;
        }
        int i = zyeVar.g(k37Var.a, this.w).c;
        yye yyeVar = this.s;
        zyeVar.n(i, yyeVar);
        return yyeVar.a() && yyeVar.h && yyeVar.e != -9223372036854775807L;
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
    public final void u(zye zyeVar, boolean z) {
        sx6 sx6Var;
        boolean z2;
        k37 k37Var;
        long j;
        zye zyeVar2;
        yye yyeVar;
        long j2;
        int i;
        long j3;
        int i2;
        boolean z3;
        boolean z4;
        boolean z5;
        int i3;
        boolean z6;
        wk8 wk8Var;
        wye wyeVar;
        boolean z7;
        sx6 sx6Var2;
        long j4;
        zye zyeVar3;
        long j5;
        long j6;
        int i4;
        zye zyeVar4;
        m84 m84Var;
        int i5;
        long longValue;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        zye zyeVar5;
        k37 k37Var2;
        ef9[] ef9VarArr;
        sx6 sx6Var3;
        boolean z12;
        long j7;
        long j8;
        wk8 wk8Var2 = this.b0;
        n84 n84Var = this.p0;
        sx6 sx6Var4 = this.K;
        int i6 = this.j0;
        boolean z13 = this.k0;
        yye yyeVar2 = this.s;
        wye wyeVar2 = this.w;
        boolean z14 = this.U;
        if (zyeVar.p()) {
            k37 k37Var3 = wk8.u;
            boolean z15 = (k37Var3.equals(wk8Var2.b) && wk8Var2.s == 0) ? false : true;
            zyeVar3 = zyeVar;
            m84Var = new m84(k37Var3, 0L, -9223372036854775807L, false, true, false, z15, z15 && z && !wk8Var2.a.p() && !wk8Var2.a.g(wk8Var2.b.a, wyeVar2).f, 4);
        } else {
            k37 k37Var4 = wk8Var2.b;
            Object obj = k37Var4.a;
            zye zyeVar6 = wk8Var2.a;
            if (zyeVar6.p() || zyeVar6.g(k37Var4.a, wyeVar2).f) {
                sx6Var = sx6Var4;
                z2 = true;
            } else {
                sx6Var = sx6Var4;
                z2 = false;
            }
            long j9 = (wk8Var2.b.c() || z2) ? wk8Var2.c : wk8Var2.s;
            if (n84Var != null) {
                k37Var = k37Var4;
                j = 1;
                zyeVar2 = zyeVar;
                Pair S = S(zyeVar2, n84Var, true, i6, z13, yyeVar2, wyeVar2);
                if (S == null) {
                    i = zyeVar2.a(z13);
                    longValue = j9;
                    z11 = true;
                    z10 = false;
                    z9 = false;
                } else {
                    long j10 = n84Var.c;
                    Object obj2 = S.first;
                    if (j10 == -9223372036854775807L) {
                        i = zyeVar2.g(obj2, wyeVar2).c;
                        longValue = j9;
                        z8 = false;
                    } else {
                        longValue = ((Long) S.second).longValue();
                        obj = obj2;
                        i = -1;
                        z8 = true;
                    }
                    z9 = wk8Var2.e == 4;
                    z10 = z8;
                    z11 = false;
                }
                z4 = z11;
                z5 = z10;
                z3 = z9;
                i2 = -1;
                long j11 = longValue;
                yyeVar = yyeVar2;
                j2 = j11;
            } else {
                k37Var = k37Var4;
                j = 1;
                zyeVar2 = zyeVar;
                if (wk8Var2.a.p()) {
                    i = zyeVar2.a(z13);
                    yyeVar = yyeVar2;
                } else if (zyeVar2.b(obj) == -1) {
                    int T = T(yyeVar2, wyeVar2, i6, z13, obj, wk8Var2.a, zyeVar2);
                    yyeVar = yyeVar2;
                    zyeVar2 = zyeVar2;
                    wyeVar2 = wyeVar2;
                    if (T == -1) {
                        i3 = zyeVar2.a(z13);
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
                    yyeVar = yyeVar2;
                    if (j9 == -9223372036854775807L) {
                        int i7 = zyeVar2.g(obj, wyeVar2).c;
                        obj = obj;
                        i = i7;
                    } else if (z2) {
                        wk8Var2.a.g(k37Var.a, wyeVar2);
                        if (wk8Var2.a.m(wyeVar2.c, yyeVar, 0L).m == wk8Var2.a.b(k37Var.a)) {
                            Pair i8 = zyeVar2.i(yyeVar, wyeVar2, zyeVar2.g(obj, wyeVar2).c, j9 + wyeVar2.e);
                            obj = i8.first;
                            j3 = ((Long) i8.second).longValue();
                        } else if (zyeVar2.g(obj, wyeVar2).d != -9223372036854775807L) {
                            j3 = pjf.k(j9, 0L, wyeVar2.d - 1);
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
                Pair i9 = zyeVar2.i(yyeVar, wyeVar2, i, -9223372036854775807L);
                obj = i9.first;
                j2 = ((Long) i9.second).longValue();
                wk8Var = wk8Var2;
                wyeVar = wyeVar2;
                z7 = z14;
                sx6Var2 = sx6Var;
                j4 = -9223372036854775807L;
            } else {
                wk8Var = wk8Var2;
                wyeVar = wyeVar2;
                z7 = z14;
                sx6Var2 = sx6Var;
                j4 = j2;
            }
            Object obj3 = obj;
            k37 u = sx6Var2.u(wk8Var, zyeVar, obj3, j2, z7, z2);
            wk8 wk8Var3 = wk8Var;
            zyeVar3 = zyeVar;
            int i10 = u.e;
            boolean z16 = i10 == i2 || ((i5 = k37Var.e) != i2 && i10 >= i5);
            boolean equals = k37Var.a.equals(obj3);
            boolean z17 = equals && !k37Var.c() && !u.c() && z16;
            if (!z2 && j9 == j4) {
                Object obj4 = k37Var.a;
                int i11 = k37Var.b;
                if (obj4.equals(u.a)) {
                    zyeVar3.g(u.a, wyeVar);
                    if (k37Var.c()) {
                        wyeVar.g(i11);
                    }
                    if (u.c()) {
                        wyeVar.g(u.b);
                    }
                }
            }
            if (z17) {
                u = k37Var;
            }
            if (!u.c()) {
                if (equals && k37Var.c()) {
                    zyeVar3.g(obj3, wyeVar).getClass();
                    fa a = ha.c.a(k37Var.b);
                    a.getClass();
                    long j12 = wk8Var3.c;
                    if (j12 == -9223372036854775807L || 0 > j12) {
                        int i12 = a.a;
                        int i13 = k37Var.c;
                        if (i12 > i13 && a.d[i13] == 2) {
                            long j13 = zyeVar3.g(obj3, wyeVar).d;
                            j5 = j13 != -9223372036854775807L ? Math.min(j13 - j, j2) : j2;
                            j6 = j5;
                        }
                    }
                }
                j5 = j2;
                j6 = j4;
            } else if (u.equals(k37Var)) {
                j6 = j4;
                j5 = wk8Var3.s;
            } else {
                zyeVar3.g(u.a, wyeVar);
                if (u.c == wyeVar.e(u.b)) {
                    ha haVar = ha.c;
                }
                j6 = j4;
                j5 = 0;
            }
            boolean z18 = (u.equals(wk8Var3.b) && j5 == wk8Var3.s) ? false : true;
            int i14 = zyeVar3.b(wk8Var3.b.a) == -1 ? 4 : 3;
            Object obj5 = u.a;
            Object obj6 = wk8Var3.b.a;
            boolean equals2 = obj5.equals(obj6);
            zye zyeVar7 = obj6;
            if (equals2) {
                zyeVar7 = obj6;
                if (u.b != -1) {
                    zyeVar3.g(u.a, wyeVar).getClass();
                    fa a2 = ha.c.a(u.b);
                    int i15 = u.c;
                    int[] iArr = a2.d;
                    if (i15 < iArr.length) {
                        int i16 = iArr[i15];
                        zyeVar7 = i15;
                    }
                    i4 = 0;
                    zyeVar4 = i15;
                    m84Var = new m84(u, j5, j6, z3, z4, z5, z18, (z18 || !z || wk8Var3.a.p() || wk8Var3.a.g(wk8Var3.b.a, wyeVar).f) ? false : true, i4);
                }
            }
            i4 = i14;
            zyeVar4 = zyeVar7;
            m84Var = new m84(u, j5, j6, z3, z4, z5, z18, (z18 || !z || wk8Var3.a.p() || wk8Var3.a.g(wk8Var3.b.a, wyeVar).f) ? false : true, i4);
        }
        k37 k37Var5 = m84Var.a;
        long j14 = m84Var.b;
        try {
            if (m84Var.e) {
                if (this.b0.e != 1) {
                    o0(4);
                }
                O(false, false, false, true);
            }
            ef9[] ef9VarArr2 = this.a;
            int length = ef9VarArr2.length;
            int i17 = 0;
            zye zyeVar8 = zyeVar4;
            while (i17 < length) {
                ef9 ef9Var = ef9VarArr2[i17];
                oi0 oi0Var = ef9Var.a;
                boolean equals3 = oi0Var.J.equals(zyeVar3);
                if (equals3 == 0) {
                    oi0Var.J = zyeVar3;
                    oi0Var.J();
                    oi0Var.z();
                }
                oi0 oi0Var2 = ef9Var.c;
                if (oi0Var2 != null && !oi0Var2.J.equals(zyeVar3)) {
                    oi0Var2.J = zyeVar3;
                    oi0Var2.J();
                    oi0Var2.z();
                }
                i17++;
                zyeVar8 = equals3;
            }
            try {
                if (m84Var.g) {
                    zye zyeVar9 = zyeVar3;
                    if (!zyeVar9.p()) {
                        try {
                            for (qx6 qx6Var = this.K.i; qx6Var != null; qx6Var = qx6Var.m) {
                                if (qx6Var.g.a.equals(k37Var5)) {
                                    qx6Var.g = this.K.l(zyeVar9, qx6Var.g);
                                }
                            }
                            k37Var2 = k37Var5;
                            try {
                                j14 = X(k37Var2, j14, z(), m84Var.d);
                                wk8 wk8Var4 = this.b0;
                                k37 k37Var6 = k37Var2;
                                C0(zyeVar, k37Var6, wk8Var4.a, wk8Var4.b, !m84Var.f ? j14 : -9223372036854775807L, false);
                                if (!m84Var.g || m84Var.c != this.b0.c) {
                                    long j15 = m84Var.c;
                                    z12 = m84Var.h;
                                    if (z12) {
                                        j7 = this.b0.d;
                                        j8 = j14;
                                    } else {
                                        j8 = j14;
                                        j7 = j8;
                                    }
                                    this.b0 = x(k37Var6, j8, j15, j7, z12, m84Var.i);
                                }
                                P();
                                R(zyeVar, this.b0.a);
                                this.b0 = this.b0.j(zyeVar);
                                if (!zyeVar.p()) {
                                    this.p0 = null;
                                }
                                t(false);
                                this.h.j(2);
                            } catch (Throwable th) {
                                th = th;
                                j14 = j14;
                                zyeVar5 = zyeVar9;
                                wk8 wk8Var5 = this.b0;
                                zye zyeVar10 = wk8Var5.a;
                                k37 k37Var7 = wk8Var5.b;
                                k37 k37Var8 = k37Var2;
                                C0(zyeVar5, k37Var8, zyeVar10, k37Var7, !m84Var.f ? j14 : -9223372036854775807L, false);
                                if (!m84Var.g) {
                                }
                                long j16 = m84Var.c;
                                boolean z19 = m84Var.h;
                                this.b0 = x(k37Var8, j14, j16, !z19 ? j14 : this.b0.d, z19, m84Var.i);
                                P();
                                R(zyeVar5, this.b0.a);
                                this.b0 = this.b0.j(zyeVar5);
                                if (!zyeVar5.p()) {
                                }
                                t(false);
                                this.h.j(2);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            k37Var2 = k37Var5;
                        }
                    }
                } else {
                    try {
                        long[] jArr = new long[this.a.length];
                        int i18 = 0;
                        while (true) {
                            ef9VarArr = this.a;
                            if (i18 >= ef9VarArr.length) {
                                break;
                            }
                            jArr[i18] = l(this.K.j[i18], i18);
                            i18++;
                        }
                        long[] jArr2 = new long[ef9VarArr.length];
                        int i19 = 0;
                        while (true) {
                            int length2 = this.a.length;
                            sx6Var3 = this.K;
                            if (i19 >= length2) {
                                break;
                            }
                            jArr2[i19] = l(sx6Var3.k[i19], i19);
                            i19++;
                        }
                        int x = sx6Var3.x(zyeVar3, this.q0, jArr, jArr2);
                        if ((x & 1) != 0) {
                            V(false);
                        } else if ((x & 2) != 0) {
                            e();
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        zyeVar8 = zyeVar3;
                        zyeVar5 = zyeVar8;
                        k37Var2 = k37Var5;
                        wk8 wk8Var52 = this.b0;
                        zye zyeVar102 = wk8Var52.a;
                        k37 k37Var72 = wk8Var52.b;
                        k37 k37Var82 = k37Var2;
                        C0(zyeVar5, k37Var82, zyeVar102, k37Var72, !m84Var.f ? j14 : -9223372036854775807L, false);
                        if (!m84Var.g || m84Var.c != this.b0.c) {
                            long j162 = m84Var.c;
                            boolean z192 = m84Var.h;
                            this.b0 = x(k37Var82, j14, j162, !z192 ? j14 : this.b0.d, z192, m84Var.i);
                        }
                        P();
                        R(zyeVar5, this.b0.a);
                        this.b0 = this.b0.j(zyeVar5);
                        if (!zyeVar5.p()) {
                            this.p0 = null;
                        }
                        t(false);
                        this.h.j(2);
                        throw th;
                    }
                }
                k37Var2 = k37Var5;
                wk8 wk8Var42 = this.b0;
                k37 k37Var62 = k37Var2;
                C0(zyeVar, k37Var62, wk8Var42.a, wk8Var42.b, !m84Var.f ? j14 : -9223372036854775807L, false);
                if (!m84Var.g) {
                }
                long j152 = m84Var.c;
                z12 = m84Var.h;
                if (z12) {
                }
                this.b0 = x(k37Var62, j8, j152, j7, z12, m84Var.i);
                P();
                R(zyeVar, this.b0.a);
                this.b0 = this.b0.j(zyeVar);
                if (!zyeVar.p()) {
                }
                t(false);
                this.h.j(2);
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Throwable th5) {
            th = th5;
            zyeVar5 = zyeVar3;
        }
    }

    public final void u0() {
        qx6 qx6Var = this.K.i;
        if (qx6Var == null) {
            return;
        }
        mo6 mo6Var = qx6Var.o;
        int i = 0;
        while (true) {
            ef9[] ef9VarArr = this.a;
            if (i >= ef9VarArr.length) {
                return;
            }
            if (mo6Var.u(i)) {
                ef9VarArr[i].p();
            }
            i++;
        }
    }

    public final void v(px6 px6Var) {
        qx6 qx6Var;
        o84 o84Var;
        sx6 sx6Var = this.K;
        qx6 qx6Var2 = sx6Var.l;
        gd3 gd3Var = this.y;
        if (qx6Var2 == null || qx6Var2.a != px6Var) {
            int i = 0;
            while (true) {
                if (i >= sx6Var.q.size()) {
                    qx6Var = null;
                    break;
                }
                qx6Var = (qx6) sx6Var.q.get(i);
                if (qx6Var.a == px6Var) {
                    break;
                } else {
                    i++;
                }
            }
            if (qx6Var != null) {
                a7i.q(!qx6Var.e);
                float f = gd3Var.j().a;
                wk8 wk8Var = this.b0;
                qx6Var.f(f, wk8Var.a, wk8Var.l);
                qx6 qx6Var3 = sx6Var.m;
                if (qx6Var3 == null || qx6Var3.a != px6Var) {
                    return;
                }
                D();
                return;
            }
            return;
        }
        qx6Var2.getClass();
        if (!qx6Var2.e) {
            float f2 = gd3Var.j().a;
            wk8 wk8Var2 = this.b0;
            qx6Var2.f(f2, wk8Var2.a, wk8Var2.l);
        }
        y0(qx6Var2.g.a, qx6Var2.o);
        if (qx6Var2 == sx6Var.i) {
            Q(qx6Var2.g.b, true);
            a7i.q(!z());
            i(sx6Var.d().e(), new boolean[this.a.length]);
            a0(qx6Var2);
            wk8 wk8Var3 = this.b0;
            k37 k37Var = wk8Var3.b;
            long j = qx6Var2.g.b;
            o84Var = this;
            o84Var.b0 = x(k37Var, j, wk8Var3.c, j, false, 5);
        } else {
            o84Var = this;
        }
        o84Var.C();
    }

    public final void v0(boolean z, boolean z2) {
        O(z || !this.l0, false, true, false);
        this.c0.a(z2 ? 1 : 0);
        fd3 fd3Var = this.f;
        ConcurrentHashMap concurrentHashMap = fd3Var.p;
        sl8 sl8Var = this.O;
        ed3 ed3Var = (ed3) concurrentHashMap.get(sl8Var);
        if (ed3Var != null) {
            int i = ed3Var.a - 1;
            ed3Var.a = i;
            if (i == 0) {
                concurrentHashMap.remove(sl8Var);
                fd3Var.d();
            }
        }
        this.T.c(1, this.b0.l);
        o0(1);
    }

    public final void w(xk8 xk8Var, float f, boolean z, boolean z2) {
        int i;
        if (z) {
            if (z2) {
                this.c0.a(1);
            }
            this.b0 = this.b0.g(xk8Var);
        }
        float f2 = xk8Var.a;
        qx6 qx6Var = this.K.i;
        while (true) {
            i = 0;
            if (qx6Var == null) {
                break;
            }
            r84[] r84VarArr = (r84[]) qx6Var.o.d;
            int length = r84VarArr.length;
            while (i < length) {
                r84 r84Var = r84VarArr[i];
                if (r84Var != null) {
                    r84Var.q(f2);
                }
                i++;
            }
            qx6Var = qx6Var.m;
        }
        ef9[] ef9VarArr = this.a;
        int length2 = ef9VarArr.length;
        while (i < length2) {
            ef9 ef9Var = ef9VarArr[i];
            float f3 = xk8Var.a;
            ef9Var.a.E(f, f3);
            oi0 oi0Var = ef9Var.c;
            if (oi0Var != null) {
                oi0Var.E(f, f3);
            }
            i++;
        }
    }

    public final void w0() {
        gd3 gd3Var = this.y;
        gd3Var.b = false;
        ff2 ff2Var = (ff2) gd3Var.c;
        if (ff2Var.c) {
            ff2Var.a(ff2Var.q());
            ff2Var.c = false;
        }
        for (ef9 ef9Var : this.a) {
            oi0 oi0Var = ef9Var.c;
            oi0 oi0Var2 = ef9Var.a;
            if (ef9.k(oi0Var2)) {
                ef9.b(oi0Var2);
            }
            if (oi0Var != null && oi0Var.n != 0) {
                ef9.b(oi0Var);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final wk8 x(k37 k37Var, long j, long j2, long j3, boolean z, int i) {
        wd9 wd9Var;
        qx6 qx6Var;
        boolean z2;
        this.t0 = (!this.t0 && j == this.b0.s && k37Var.equals(this.b0.b)) ? false : true;
        P();
        wk8 wk8Var = this.b0;
        j8f j8fVar = wk8Var.h;
        mo6 mo6Var = wk8Var.i;
        List list = wk8Var.j;
        if (this.L.l) {
            qx6 qx6Var2 = this.K.i;
            if (qx6Var2 == null) {
                j8fVar = j8f.d;
                mo6Var = this.e;
            } else {
                j8fVar = qx6Var2.n;
                mo6Var = qx6Var2.o;
            }
            r84[] r84VarArr = (r84[]) mo6Var.d;
            tr5 tr5Var = new tr5(4);
            boolean z3 = false;
            for (r84 r84Var : r84VarArr) {
                if (r84Var != null) {
                    ij7 ij7Var = r84Var.i(0).m;
                    if (ij7Var == null) {
                        tr5Var.c(new ij7(new gj7[0]));
                    } else {
                        tr5Var.c(ij7Var);
                        z3 = true;
                    }
                }
            }
            if (z3) {
                wd9Var = tr5Var.g();
            } else {
                mp4 mp4Var = vr5.b;
                wd9Var = wd9.e;
            }
            list = wd9Var;
            if (qx6Var2 != null) {
                rx6 rx6Var = qx6Var2.g;
                if (rx6Var.d != j2) {
                    qx6Var2.g = rx6Var.a(j2);
                }
            }
            ef9[] ef9VarArr = this.a;
            if (!z() && (qx6Var = this.K.i) != null) {
                mo6 mo6Var2 = qx6Var.o;
                int i2 = 0;
                boolean z4 = false;
                while (true) {
                    if (i2 >= ef9VarArr.length) {
                        z2 = true;
                        break;
                    }
                    if (mo6Var2.u(i2)) {
                        if (ef9VarArr[i2].a.b != 1) {
                            z2 = false;
                            break;
                        }
                        if (((df9[]) mo6Var2.c)[i2].a != 0) {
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
        } else if (!k37Var.equals(wk8Var.b)) {
            j8fVar = j8f.d;
            mo6Var = this.e;
            mp4 mp4Var2 = vr5.b;
            list = wd9.e;
        }
        mo6 mo6Var3 = mo6Var;
        List list2 = list;
        j8f j8fVar2 = j8fVar;
        if (z) {
            l84 l84Var = this.c0;
            if (!l84Var.d || l84Var.e == 5) {
                l84Var.a = true;
                l84Var.d = true;
                l84Var.e = i;
            } else {
                a7i.f(i == 5);
            }
        }
        wk8 wk8Var2 = this.b0;
        return wk8Var2.d(k37Var, j, j2, j3, m(wk8Var2.q), j8fVar2, mo6Var3, list2);
    }

    public final void x0() {
        qx6 qx6Var = this.K.l;
        boolean z = this.i0 || (qx6Var != null && qx6Var.a.d());
        wk8 wk8Var = this.b0;
        if (z != wk8Var.g) {
            this.b0 = wk8Var.b(z);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c1 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y0(k37 k37Var, mo6 mo6Var) {
        boolean z;
        int length;
        int i;
        qx6 qx6Var = this.K.l;
        qx6Var.getClass();
        m(qx6Var.d());
        if (t0(this.b0.a, qx6Var.g.a)) {
            long j = this.M.h;
        }
        zye zyeVar = this.b0.a;
        float f = this.y.j().a;
        boolean z2 = this.b0.l;
        r84[] r84VarArr = (r84[]) mo6Var.d;
        fd3 fd3Var = this.f;
        fd3Var.getClass();
        zr5 zr5Var = fd3Var.o;
        sl8 sl8Var = this.O;
        Integer num = (Integer) zr5Var.get(sl8Var.a);
        int intValue = (num == null || num.intValue() == -1) ? fd3Var.l : num.intValue();
        ed3 ed3Var = (ed3) fd3Var.p.get(sl8Var);
        ed3Var.getClass();
        if (intValue == -1) {
            sw6 sw6Var = zyeVar.m(zyeVar.g(k37Var.a, fd3Var.b).c, fd3Var.a, 0L).b.b;
            if (sw6Var != null) {
                String scheme = sw6Var.a.getScheme();
                if (TextUtils.isEmpty(scheme) || fd3.r.contains(scheme)) {
                    z = true;
                    length = r84VarArr.length;
                    i = 0;
                    int i2 = 0;
                    while (true) {
                        int i3 = 13107200;
                        if (i >= length) {
                            r84 r84Var = r84VarArr[i];
                            if (r84Var != null) {
                                switch (r84Var.c().c) {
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
                                        h58.d();
                                        break;
                                }
                                return;
                            }
                            i++;
                        } else {
                            intValue = pjf.j(i2, 13107200, 210239488);
                        }
                    }
                }
            }
            z = false;
            length = r84VarArr.length;
            i = 0;
            int i22 = 0;
            while (true) {
                int i32 = 13107200;
                if (i >= length) {
                }
                i++;
            }
        }
        ed3Var.c = intValue;
        fd3Var.d();
    }

    public final boolean z() {
        for (int i = 0; i < this.a.length; i++) {
            sx6 sx6Var = this.K;
            if (sx6Var.i != sx6Var.j[i]) {
                return true;
            }
        }
        return false;
    }

    public final void z0(List list, int i, int i2) {
        this.c0.a(1);
        x37 x37Var = this.L;
        x37Var.getClass();
        ArrayList arrayList = x37Var.c;
        a7i.f(i >= 0 && i <= i2 && i2 <= arrayList.size());
        a7i.f(list.size() == i2 - i);
        for (int i3 = i; i3 < i2; i3++) {
            ((w37) arrayList.get(i3)).a.t((ww6) list.get(i3 - i));
        }
        u(x37Var.b(), false);
    }
}
