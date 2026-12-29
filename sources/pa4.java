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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class pa4 implements Handler.Callback, l17, gef {
    public static final long A0 = lbf.n0(10000);
    public final ArrayList H;
    public final irb I;
    public final v94 J;
    public final p17 K;
    public final u77 L;
    public final ue3 M;
    public final short N;
    public final mq8 O;
    public final boolean P;
    public final jc3 Q;
    public final krb R;
    public final boolean S;
    public final y10 T;
    public boolean U;
    public c9a V;
    public e5a W;
    public boolean X;
    public boolean Y;
    public oa4 Z;
    public final ok9[] a;
    public int a0;
    public final ui0[] b;
    public qp8 b0;
    public final boolean[] c;
    public ma4 c0;
    public final hg3 d;
    public boolean d0;
    public final fs6 e;
    public boolean e0;
    public final we3 f;
    public boolean f0;
    public boolean g0;
    public final krb h;
    public long h0;
    public boolean i0;
    public int j0;
    public boolean k0;
    public boolean l0;
    public boolean m0;
    public final cmi n;
    public boolean n0;
    public int o0;
    public oa4 p0;
    public long q0;
    public final Looper r;
    public long r0;
    public final cqe s;
    public int s0;
    public boolean t0;
    public o94 u0;
    public long v0;
    public final aqe w;
    public q94 w0;
    public final long x;
    public long x0;
    public final xe3 y;
    public boolean y0;
    public float z0;

    /* JADX WARN: Type inference failed for: r9v5, types: [int, short] */
    public pa4(Context context, ui0[] ui0VarArr, ui0[] ui0VarArr2, hg3 hg3Var, fs6 fs6Var, we3 we3Var, uc3 uc3Var, int i, boolean z, jc3 jc3Var, c9a c9aVar, ue3 ue3Var, long j, boolean z2, Looper looper, irb irbVar, v94 v94Var, mq8 mq8Var, final gef gefVar, boolean z3) {
        q94 q94Var = q94.a;
        this.x0 = -9223372036854775807L;
        this.J = v94Var;
        this.d = hg3Var;
        this.e = fs6Var;
        this.f = we3Var;
        this.j0 = i;
        this.k0 = z;
        this.V = c9aVar;
        this.M = ue3Var;
        this.N = (int) j;
        this.e0 = false;
        this.P = z2;
        this.I = irbVar;
        this.O = mq8Var;
        this.w0 = q94Var;
        this.Q = jc3Var;
        this.z0 = 1.0f;
        this.W = e5a.b;
        this.U = z3;
        this.v0 = -9223372036854775807L;
        this.h0 = -9223372036854775807L;
        this.x = we3Var.n;
        zpe zpeVar = dqe.a;
        qp8 k = qp8.k(fs6Var);
        this.b0 = k;
        this.c0 = new ma4(k);
        this.b = new ui0[ui0VarArr.length];
        this.c = new boolean[ui0VarArr.length];
        hg3Var.getClass();
        this.a = new ok9[ui0VarArr.length];
        boolean z4 = false;
        for (int i2 = 0; i2 < ui0VarArr.length; i2++) {
            ui0 ui0Var = ui0VarArr[i2];
            ui0Var.e = i2;
            ui0Var.f = mq8Var;
            ui0Var.h = irbVar;
            this.b[i2] = ui0Var;
            ui0 ui0Var2 = this.b[i2];
            synchronized (ui0Var2.a) {
                ui0Var2.M = hg3Var;
            }
            ui0 ui0Var3 = ui0VarArr2[i2];
            if (ui0Var3 != null) {
                ui0Var3.e = i2;
                ui0Var3.f = mq8Var;
                ui0Var3.h = irbVar;
                z4 = true;
            }
            this.a[i2] = new ok9(ui0VarArr[i2], ui0Var3, i2);
        }
        this.S = z4;
        this.y = new xe3(this, irbVar);
        this.H = new ArrayList();
        this.s = new cqe();
        this.w = new aqe();
        wyh.q(hg3Var.a == null);
        hg3Var.a = this;
        hg3Var.b = uc3Var;
        hg3Var.g = hg3Var.f;
        this.t0 = true;
        krb a = irbVar.a(looper, null);
        this.R = a;
        this.K = new p17(jc3Var, a, new uu3((Object) this, (byte) 17), ui0VarArr.length);
        this.L = new u77(this, jc3Var, a, mq8Var, uc3Var);
        cmi cmiVar = new cmi((byte) 3);
        this.n = cmiVar;
        Looper p = cmiVar.p();
        this.r = p;
        krb a2 = irbVar.a(p, this);
        this.h = a2;
        this.T = new y10(context, p, this);
        a2.c(35, new gef() { // from class: ha4
            @Override // gef
            public final void a(long j2, long j3, et4 et4Var, MediaFormat mediaFormat) {
                gefVar.a(j2, j3, et4Var, mediaFormat);
                pa4.this.a(j2, j3, et4Var, mediaFormat);
            }
        }).b();
        a2.c(39, new ia4(this)).b();
    }

    public static Pair S(dqe dqeVar, oa4 oa4Var, boolean z, int i, boolean z2, cqe cqeVar, aqe aqeVar) {
        int T;
        dqe dqeVar2 = oa4Var.a;
        if (dqeVar.p()) {
            return null;
        }
        dqe dqeVar3 = dqeVar2.p() ? dqeVar : dqeVar2;
        try {
            Pair i2 = dqeVar3.i(cqeVar, aqeVar, oa4Var.b, oa4Var.c);
            if (!dqeVar.equals(dqeVar3)) {
                if (dqeVar.b(i2.first) == -1) {
                    if (!z || (T = T(cqeVar, aqeVar, i, z2, i2.first, dqeVar3, dqeVar)) == -1) {
                        return null;
                    }
                    return dqeVar.i(cqeVar, aqeVar, T, -9223372036854775807L);
                }
                if (dqeVar3.g(i2.first, aqeVar).f && dqeVar3.m(aqeVar.c, cqeVar, 0L).m == dqeVar3.b(i2.first)) {
                    return dqeVar.i(cqeVar, aqeVar, dqeVar.g(i2.first, aqeVar).c, oa4Var.c);
                }
            }
            return i2;
        } catch (IndexOutOfBoundsException unused) {
            return null;
        }
    }

    public static int T(cqe cqeVar, aqe aqeVar, int i, boolean z, Object obj, dqe dqeVar, dqe dqeVar2) {
        cqe cqeVar2 = cqeVar;
        dqe dqeVar3 = dqeVar;
        Object obj2 = dqeVar3.m(dqeVar3.g(obj, aqeVar).c, cqeVar, 0L).a;
        for (int i2 = 0; i2 < dqeVar2.o(); i2++) {
            if (dqeVar2.m(i2, cqeVar, 0L).a.equals(obj2)) {
                return i2;
            }
        }
        int b = dqeVar3.b(obj);
        int h = dqeVar3.h();
        int i3 = -1;
        int i4 = 0;
        while (i4 < h && i3 == -1) {
            dqe dqeVar4 = dqeVar3;
            int d = dqeVar4.d(b, aqeVar, cqeVar2, i, z);
            if (d == -1) {
                break;
            }
            i3 = dqeVar2.b(dqeVar4.l(d));
            i4++;
            dqeVar3 = dqeVar4;
            b = d;
            cqeVar2 = cqeVar;
        }
        if (i3 == -1) {
            return -1;
        }
        return dqeVar2.f(i3, aqeVar, false).c;
    }

    public static boolean y(n17 n17Var) {
        if (n17Var != null) {
            try {
                kt6 kt6Var = n17Var.a;
                if (n17Var.e) {
                    for (y2a y2aVar : n17Var.c) {
                        if (y2aVar != null) {
                            y2aVar.e();
                        }
                    }
                } else {
                    kt6Var.l();
                }
                if ((!n17Var.e ? 0L : kt6Var.j()) != Long.MIN_VALUE) {
                    return true;
                }
            } catch (IOException unused) {
            }
        }
        return false;
    }

    public final boolean A(int i, h77 h77Var) {
        p17 p17Var = this.K;
        n17 n17Var = p17Var.k[i];
        if (n17Var == null || !n17Var.g.a.equals(h77Var)) {
            return false;
        }
        return this.a[i].h(p17Var.k[i]);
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
        qp8 qp8Var = this.b0;
        if (qp8Var.l == z2 && qp8Var.n == i2 && qp8Var.m == i3) {
            return;
        }
        this.b0 = qp8Var.e(i3, i2, z2);
        D0(false, false);
        p17 p17Var = this.K;
        for (n17 n17Var = p17Var.i; n17Var != null; n17Var = n17Var.m) {
            for (sa4 sa4Var : (sa4[]) n17Var.o.d) {
                if (sa4Var != null) {
                    sa4Var.h(z2);
                }
            }
        }
        if (!s0()) {
            w0();
            B0();
            qp8 qp8Var2 = this.b0;
            if (qp8Var2.p) {
                this.b0 = qp8Var2.i(false);
            }
            p17Var.r(this.q0);
            return;
        }
        int i4 = this.b0.e;
        krb krbVar = this.h;
        if (i4 != 3) {
            if (i4 == 2) {
                krbVar.j(2);
            }
        } else {
            xe3 xe3Var = this.y;
            xe3Var.b = true;
            ((sg2) xe3Var.c).b();
            u0();
            krbVar.j(2);
        }
    }

    public final boolean B() {
        n17 n17Var = this.K.i;
        long j = n17Var.g.e;
        if (n17Var.e) {
            return j == -9223372036854775807L || this.b0.s < j || !s0();
        }
        return false;
    }

    public final void B0() {
        long j;
        float f;
        long k;
        n17 n17Var = this.K.i;
        if (n17Var != null) {
            long q = n17Var.e ? n17Var.a.q() : -9223372036854775807L;
            if (q != -9223372036854775807L) {
                if (!n17Var.g()) {
                    this.K.s(n17Var);
                    f();
                    t(false);
                    C();
                }
                Q(q, true);
                if (q != this.b0.s) {
                    qp8 qp8Var = this.b0;
                    this.b0 = x(qp8Var.b, q, qp8Var.c, q, true, 5);
                }
            } else {
                xe3 xe3Var = this.y;
                boolean z = z();
                sg2 sg2Var = (sg2) xe3Var.c;
                ui0 ui0Var = (ui0) xe3Var.e;
                if (ui0Var == null || ui0Var.l() || ((z && ((ui0) xe3Var.e).n != 2) || (!((ui0) xe3Var.e).m() && (z || ((ui0) xe3Var.e).k())))) {
                    xe3Var.a = true;
                    if (xe3Var.b) {
                        sg2Var.b();
                    }
                } else {
                    ju6 ju6Var = (ju6) xe3Var.f;
                    ju6Var.getClass();
                    long o = ju6Var.o();
                    if (xe3Var.a) {
                        if (o >= sg2Var.o()) {
                            xe3Var.a = false;
                            if (xe3Var.b) {
                                sg2Var.b();
                            }
                        } else if (sg2Var.c) {
                            sg2Var.a(sg2Var.o());
                            sg2Var.c = false;
                        }
                    }
                    sg2Var.a(o);
                    rp8 j2 = ju6Var.j();
                    if (!j2.equals((rp8) sg2Var.e)) {
                        sg2Var.c(j2);
                        ((pa4) xe3Var.d).h.c(16, j2).b();
                    }
                }
                long o2 = xe3Var.o();
                this.q0 = o2;
                long j3 = o2 - n17Var.p;
                long j4 = this.b0.s;
                if (!this.H.isEmpty() && !this.b0.b.c()) {
                    if (this.t0) {
                        this.t0 = false;
                    }
                    qp8 qp8Var2 = this.b0;
                    qp8Var2.a.b(qp8Var2.b.a);
                    int min = Math.min(this.s0, this.H.size());
                    if (min > 0 && this.H.get(min - 1) != null) {
                        cze.e();
                        return;
                    } else {
                        if (min < this.H.size() && this.H.get(min) != null) {
                            cze.e();
                            return;
                        }
                        this.s0 = min;
                    }
                }
                if (this.y.s()) {
                    boolean z2 = !this.c0.d;
                    qp8 qp8Var3 = this.b0;
                    this.b0 = x(qp8Var3.b, j3, qp8Var3.c, j3, z2, 6);
                } else {
                    qp8 qp8Var4 = this.b0;
                    qp8Var4.s = j3;
                    qp8Var4.t = SystemClock.elapsedRealtime();
                }
            }
            this.b0.q = this.K.l.d();
            qp8 qp8Var5 = this.b0;
            qp8Var5.r = n(qp8Var5.q);
            qp8 qp8Var6 = this.b0;
            if (qp8Var6.l && qp8Var6.e == 3 && t0(qp8Var6.a, qp8Var6.b)) {
                qp8 qp8Var7 = this.b0;
                float f2 = 1.0f;
                if (qp8Var7.o.a == 1.0f) {
                    ue3 ue3Var = this.M;
                    long k2 = k(qp8Var7.a, qp8Var7.b.a, qp8Var7.s);
                    long j5 = this.b0.r;
                    if (ue3Var.c != -9223372036854775807L) {
                        long j6 = k2 - j5;
                        long j7 = ue3Var.m;
                        if (j7 == -9223372036854775807L) {
                            ue3Var.m = j6;
                            ue3Var.n = 0L;
                        } else {
                            ue3Var.m = Math.max(j6, (long) ((j6 * 9.999871E-4f) + (j7 * 0.999f)));
                            ue3Var.n = (long) ((9.999871E-4f * Math.abs(j6 - r9)) + (ue3Var.n * 0.999f));
                        }
                        if (ue3Var.l != -9223372036854775807L) {
                            j = 1000;
                            if (SystemClock.elapsedRealtime() - ue3Var.l < 1000) {
                                f2 = ue3Var.k;
                            }
                        } else {
                            j = 1000;
                        }
                        ue3Var.l = SystemClock.elapsedRealtime();
                        long j8 = (ue3Var.n * 3) + ue3Var.m;
                        if (ue3Var.h > j8) {
                            float X = lbf.X(j);
                            f = 1.0E-7f;
                            long[] jArr = {j8, ue3Var.e, ue3Var.h - (((long) ((ue3Var.k - 1.0f) * X)) + ((long) ((ue3Var.i - 1.0f) * X)))};
                            k = jArr[0];
                            for (int i = 1; i < 3; i++) {
                                long j9 = jArr[i];
                                if (j9 > k) {
                                    k = j9;
                                }
                            }
                            ue3Var.h = k;
                        } else {
                            f = 1.0E-7f;
                            k = lbf.k(k2 - ((long) (Math.max(0.0f, ue3Var.k - 1.0f) / 1.0E-7f)), ue3Var.h, j8);
                            ue3Var.h = k;
                            long j10 = ue3Var.g;
                            if (j10 != -9223372036854775807L && k > j10) {
                                ue3Var.h = j10;
                                k = j10;
                            }
                        }
                        long j11 = k2 - k;
                        if (Math.abs(j11) < ue3Var.a) {
                            ue3Var.k = 1.0f;
                        } else {
                            f2 = lbf.i((f * j11) + 1.0f, ue3Var.j, ue3Var.i);
                            ue3Var.k = f2;
                        }
                    }
                    if (this.y.j().a != f2) {
                        rp8 rp8Var = new rp8(f2, this.b0.o.b);
                        this.h.i(16);
                        this.y.c(rp8Var);
                        w(this.b0.o, this.y.j().a, false, false);
                    }
                }
            }
        }
    }

    public final void C() {
        boolean c;
        if (y(this.K.l)) {
            n17 n17Var = this.K.l;
            long n = n(!n17Var.e ? 0L : n17Var.a.j());
            n17 n17Var2 = this.K.i;
            long j = t0(this.b0.a, n17Var.g.a) ? this.M.h : -9223372036854775807L;
            mq8 mq8Var = this.O;
            dqe dqeVar = this.b0.a;
            h77 h77Var = n17Var.g.a;
            float f = this.y.j().a;
            boolean z = this.b0.l;
            eh6 eh6Var = new eh6(mq8Var, dqeVar, h77Var, n, f, this.g0, j);
            c = this.f.c(eh6Var);
            n17 n17Var3 = this.K.i;
            if (!c && n17Var3.e && n < 500000 && this.x > 0) {
                n17Var3.a.n(this.b0.s);
                c = this.f.c(eh6Var);
            }
        } else {
            c = false;
        }
        this.i0 = c;
        if (c) {
            n17 n17Var4 = this.K.l;
            n17Var4.getClass();
            vh6 vh6Var = new vh6();
            vh6Var.a = this.q0 - n17Var4.p;
            float f2 = this.y.j().a;
            wyh.f(f2 > 0.0f || f2 == -3.4028235E38f);
            vh6Var.b = f2;
            long j2 = this.h0;
            wyh.f(j2 >= 0 || j2 == -9223372036854775807L);
            vh6Var.c = j2;
            wh6 wh6Var = new wh6(vh6Var);
            wyh.q(n17Var4.m == null);
            n17Var4.a.t(wh6Var);
        }
        x0();
    }

    public final void C0(dqe dqeVar, h77 h77Var, dqe dqeVar2, h77 h77Var2, long j, boolean z) {
        boolean t0 = t0(dqeVar, h77Var);
        Object obj = h77Var.a;
        if (!t0) {
            rp8 rp8Var = h77Var.c() ? rp8.d : this.b0.o;
            xe3 xe3Var = this.y;
            if (xe3Var.j().equals(rp8Var)) {
                return;
            }
            this.h.i(16);
            xe3Var.c(rp8Var);
            w(this.b0.o, rp8Var.a, false, false);
            return;
        }
        aqe aqeVar = this.w;
        int i = dqeVar.g(obj, aqeVar).c;
        cqe cqeVar = this.s;
        dqeVar.n(i, cqeVar);
        o07 o07Var = cqeVar.i;
        String str = lbf.a;
        ue3 ue3Var = this.M;
        ue3Var.getClass();
        ue3Var.c = lbf.X(o07Var.a);
        ue3Var.f = lbf.X(o07Var.b);
        ue3Var.g = lbf.X(o07Var.c);
        float f = o07Var.d;
        if (f == -3.4028235E38f) {
            f = 0.97f;
        }
        ue3Var.j = f;
        float f2 = o07Var.e;
        if (f2 == -3.4028235E38f) {
            f2 = 1.03f;
        }
        ue3Var.i = f2;
        if (f == 1.0f && f2 == 1.0f) {
            ue3Var.c = -9223372036854775807L;
        }
        ue3Var.a();
        if (j != -9223372036854775807L) {
            ue3Var.d = k(dqeVar, obj, j);
            ue3Var.a();
            return;
        }
        if (!Objects.equals(!dqeVar2.p() ? dqeVar2.m(dqeVar2.g(h77Var2.a, aqeVar).c, cqeVar, 0L).a : null, cqeVar.a) || z) {
            ue3Var.d = -9223372036854775807L;
            ue3Var.a();
        }
    }

    public final void D() {
        p17 p17Var = this.K;
        p17Var.p();
        n17 n17Var = p17Var.m;
        if (n17Var != null) {
            kt6 kt6Var = n17Var.a;
            if ((!n17Var.d || n17Var.e) && !kt6Var.f()) {
                dqe dqeVar = this.b0.a;
                if (n17Var.e) {
                    kt6Var.u();
                }
                Iterator it = this.f.p.values().iterator();
                while (it.hasNext()) {
                    if (((ve3) it.next()).b) {
                        return;
                    }
                }
                if (!n17Var.d) {
                    long j = n17Var.g.b;
                    n17Var.d = true;
                    kt6Var.r(this, j);
                    return;
                }
                vh6 vh6Var = new vh6();
                vh6Var.a = this.q0 - n17Var.p;
                float f = this.y.j().a;
                wyh.f(f > 0.0f || f == -3.4028235E38f);
                vh6Var.b = f;
                long j2 = this.h0;
                wyh.f(j2 >= 0 || j2 == -9223372036854775807L);
                vh6Var.c = j2;
                wh6 wh6Var = new wh6(vh6Var);
                wyh.q(n17Var.m == null);
                kt6Var.t(wh6Var);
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
        ma4 ma4Var = this.c0;
        qp8 qp8Var = this.b0;
        boolean z = ma4Var.a | (ma4Var.b != qp8Var);
        ma4Var.a = z;
        ma4Var.b = qp8Var;
        if (z) {
            if (!qp8Var.a.p()) {
                qp8 qp8Var2 = this.b0;
                boolean z2 = qp8Var2.a.b(qp8Var2.b.a) != -1;
                Locale locale = Locale.US;
                qp8 qp8Var3 = this.b0;
                wyh.p(String.format(locale, "periodUid %s not found in timeline %s with size %d triggered by msg %d", qp8Var3.b.a, qp8Var3.a.getClass().getName(), Integer.valueOf(this.b0.a.o()), Integer.valueOf(i)), z2);
            }
            ma4 ma4Var2 = this.c0;
            fa4 fa4Var = this.J.b;
            fa4Var.j.f(new c04(fa4Var, ma4Var2, (byte) 10));
            this.c0 = new ma4(this.b0);
        }
    }

    public final void F(int i) {
        ok9 ok9Var = this.a[i];
        try {
            n17 n17Var = this.K.i;
            n17Var.getClass();
            ui0 d = ok9Var.d(n17Var);
            d.getClass();
            y2a y2aVar = d.r;
            y2aVar.getClass();
            y2aVar.e();
        } catch (IOException | RuntimeException e) {
            byte b = ok9Var.a.b;
            if (b != 3 && b != 5) {
                throw e;
            }
            fs6 fs6Var = this.K.i.o;
            tgg.e("ExoPlayerImplInternal", "Disabling track due to error: ".concat(et4.d(((sa4[]) fs6Var.d)[i].n())), e);
            fs6 fs6Var2 = new fs6((nk9[]) ((nk9[]) fs6Var.c).clone(), (sa4[]) ((sa4[]) fs6Var.d).clone(), (l0f) fs6Var.e, (tz4) fs6Var.f);
            ((nk9[]) fs6Var2.c)[i] = null;
            ((sa4[]) fs6Var2.d)[i] = null;
            g(i);
            n17 n17Var2 = this.K.i;
            n17Var2.a(fs6Var2, this.b0.s, false, new boolean[n17Var2.j.length]);
        }
    }

    public final void G(int i, boolean z) {
        boolean[] zArr = this.c;
        if (zArr[i] != z) {
            zArr[i] = z;
            this.R.f(new ga4((Object) this, i, z, (byte) 0));
        }
    }

    public final void H() {
        u(this.L.b(), true);
    }

    public final void I(la4 la4Var) {
        dqe b;
        this.c0.a(1);
        int i = la4Var.a;
        int i2 = la4Var.b;
        int i3 = la4Var.c;
        xta xtaVar = la4Var.d;
        u77 u77Var = this.L;
        ArrayList arrayList = u77Var.c;
        wyh.f(i >= 0 && i <= i2 && i2 <= arrayList.size() && i3 >= 0);
        u77Var.k = xtaVar;
        if (i == i2 || i == i3) {
            b = u77Var.b();
        } else {
            int min = Math.min(i, i3);
            int max = Math.max(((i2 - i) + i3) - 1, i2 - 1);
            int i4 = ((t77) arrayList.get(min)).d;
            lbf.W(i, i2, i3, arrayList);
            while (min <= max) {
                t77 t77Var = (t77) arrayList.get(min);
                t77Var.d = i4;
                i4 += t77Var.a.o.e.o();
                min++;
            }
            b = u77Var.b();
        }
        u(b, false);
    }

    public final void J() {
        this.c0.a(1);
        O(false, false, false, true);
        we3 we3Var = this.f;
        ConcurrentHashMap concurrentHashMap = we3Var.p;
        long id = Thread.currentThread().getId();
        long j = we3Var.q;
        wyh.p("Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper).", j == -1 || j == id);
        we3Var.q = id;
        mq8 mq8Var = this.O;
        ve3 ve3Var = (ve3) concurrentHashMap.get(mq8Var);
        if (ve3Var == null) {
            ve3 ve3Var2 = new ve3();
            ve3Var2.a = 1;
            concurrentHashMap.put(mq8Var, ve3Var2);
        } else {
            ve3Var.a++;
        }
        ve3 ve3Var3 = (ve3) concurrentHashMap.get(mq8Var);
        ve3Var3.getClass();
        Integer num = (Integer) we3Var.o.get(mq8Var.a);
        int intValue = (num == null || num.intValue() == -1) ? we3Var.l : num.intValue();
        if (intValue == -1) {
            intValue = 13107200;
        }
        ve3Var3.c = intValue;
        ve3Var3.b = false;
        o0(this.b0.a.p() ? 4 : 2);
        qp8 qp8Var = this.b0;
        boolean z = qp8Var.l;
        A0(this.T.c(qp8Var.e, z), qp8Var.n, qp8Var.m, z);
        u77 u77Var = this.L;
        ArrayList arrayList = u77Var.c;
        wyh.q(!u77Var.l);
        for (int i = 0; i < arrayList.size(); i++) {
            t77 t77Var = (t77) arrayList.get(i);
            u77Var.e(t77Var);
            u77Var.h.add(t77Var);
        }
        u77Var.l = true;
        this.h.j(2);
    }

    public final void K(rt2 rt2Var) {
        jya jyaVar;
        try {
            O(true, false, true, false);
            L();
            we3 we3Var = this.f;
            mq8 mq8Var = this.O;
            ConcurrentHashMap concurrentHashMap = we3Var.p;
            ve3 ve3Var = (ve3) concurrentHashMap.get(mq8Var);
            if (ve3Var != null) {
                int i = ve3Var.a - 1;
                ve3Var.a = i;
                if (i == 0) {
                    concurrentHashMap.remove(mq8Var);
                    we3Var.d();
                }
            }
            if (we3Var.p.isEmpty()) {
                we3Var.q = -1L;
            }
            y10 y10Var = this.T;
            y10Var.c = null;
            y10Var.a();
            y10Var.b(0);
            hg3 hg3Var = this.d;
            if (hg3Var.h != null) {
                wyh.p("DefaultTrackSelector is accessed on the wrong thread.", Thread.currentThread().equals(hg3Var.h));
            }
            if (Build.VERSION.SDK_INT >= 32 && (jyaVar = hg3Var.i) != null) {
                jyaVar.e();
                hg3Var.i = null;
            }
            hg3Var.a = null;
            hg3Var.b = null;
            o0(1);
        } finally {
            this.h.h();
            this.n.r();
            rt2Var.e();
        }
    }

    public final void L() {
        for (int i = 0; i < this.a.length; i++) {
            ui0 ui0Var = this.b[i];
            synchronized (ui0Var.a) {
                ui0Var.M = null;
            }
            ok9 ok9Var = this.a[i];
            ui0 ui0Var2 = ok9Var.a;
            wyh.q(ui0Var2.n == 0);
            ui0Var2.t();
            ok9Var.e = false;
            ui0 ui0Var3 = ok9Var.c;
            if (ui0Var3 != null) {
                wyh.q(ui0Var3.n == 0);
                ui0Var3.t();
                ok9Var.f = false;
            }
        }
    }

    public final void M(int i, int i2, xta xtaVar) {
        this.c0.a(1);
        u77 u77Var = this.L;
        u77Var.getClass();
        wyh.f(i >= 0 && i <= i2 && i2 <= u77Var.c.size());
        u77Var.k = xtaVar;
        u77Var.f(i, i2);
        u(u77Var.b(), false);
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
        p17 p17Var = this.K;
        n17 n17Var = p17Var.i;
        n17 f2 = p17Var.f();
        fs6 fs6Var = null;
        n17 n17Var2 = n17Var;
        boolean z2 = true;
        while (n17Var2 != null && n17Var2.e) {
            qp8 qp8Var = this.b0;
            fs6 j = n17Var2.j(f, qp8Var.a, qp8Var.l);
            fs6 fs6Var2 = n17Var2 == this.K.i ? j : fs6Var;
            fs6 fs6Var3 = n17Var2.o;
            sa4[] sa4VarArr = (sa4[]) j.d;
            boolean z3 = false;
            if (((sa4[]) fs6Var3.d).length == sa4VarArr.length) {
                int i3 = 0;
                while (i3 < sa4VarArr.length) {
                    if (j.r(fs6Var3, i3)) {
                        i3++;
                        fs6Var2 = fs6Var2;
                        j = j;
                    }
                }
                fs6 fs6Var4 = fs6Var2;
                if (n17Var2 == f2) {
                    z2 = false;
                }
                n17Var2 = n17Var2.m;
                fs6Var = fs6Var4;
            }
            p17 p17Var2 = this.K;
            if (z2) {
                n17 n17Var3 = p17Var2.i;
                boolean z4 = (p17Var2.s(n17Var3) & 1) != 0;
                boolean[] zArr = new boolean[this.a.length];
                fs6Var2.getClass();
                long a = n17Var3.a(fs6Var2, this.b0.s, z4, zArr);
                qp8 qp8Var2 = this.b0;
                if (qp8Var2.e == 4 || a == qp8Var2.s) {
                    z = false;
                } else {
                    z = false;
                    z3 = true;
                }
                qp8 qp8Var3 = this.b0;
                boolean z5 = z;
                i = 4;
                this.b0 = x(qp8Var3.b, a, qp8Var3.c, qp8Var3.d, z3, 5);
                if (z3) {
                    Q(a, true);
                }
                f();
                boolean[] zArr2 = new boolean[this.a.length];
                int i4 = z5;
                while (true) {
                    ok9[] ok9VarArr = this.a;
                    if (i4 >= ok9VarArr.length) {
                        break;
                    }
                    int c = ok9VarArr[i4].c();
                    zArr2[i4] = this.a[i4].j();
                    ok9 ok9Var = this.a[i4];
                    y2a y2aVar = n17Var3.c[i4];
                    xe3 xe3Var = this.y;
                    long j2 = this.q0;
                    boolean z6 = zArr[i4];
                    ui0 ui0Var = ok9Var.a;
                    if (ok9.k(ui0Var)) {
                        if (y2aVar != ui0Var.r) {
                            ok9Var.a(ui0Var, xe3Var);
                        } else if (z6) {
                            ui0Var.D(j2, z5, true);
                        }
                    }
                    ui0 ui0Var2 = ok9Var.c;
                    if (ui0Var2 != null && ok9.k(ui0Var2)) {
                        if (y2aVar != ui0Var2.r) {
                            ok9Var.a(ui0Var2, xe3Var);
                        } else if (z6) {
                            ui0Var2.D(j2, z5, true);
                        }
                    }
                    if (c - this.a[i4].c() > 0) {
                        G(i4, z5);
                    }
                    this.o0 -= c - this.a[i4].c();
                    i4++;
                }
                j(this.q0, zArr2);
                a0(n17Var3);
            } else {
                i = 4;
                p17Var2.s(n17Var2);
                if (n17Var2.e) {
                    long max = Math.max(n17Var2.g.b, this.q0 - n17Var2.p);
                    if (this.S) {
                        int i5 = 0;
                        while (true) {
                            ok9[] ok9VarArr2 = this.a;
                            if (i5 < ok9VarArr2.length) {
                                if (this.K.k[i5] == n17Var2 && ok9VarArr2[i5].h(n17Var2)) {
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
                    n17Var2.a(j, max, false, new boolean[n17Var2.j.length]);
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
        dqe dqeVar;
        dqe dqeVar2;
        h77 h77Var;
        b0f b0fVar;
        fs6 fs6Var;
        List list;
        this.h.i(2);
        this.Y = false;
        if (this.Z != null) {
            this.c0.a(1);
            this.Z = null;
        }
        this.u0 = null;
        D0(false, true);
        xe3 xe3Var = this.y;
        xe3Var.b = false;
        sg2 sg2Var = (sg2) xe3Var.c;
        if (sg2Var.c) {
            sg2Var.a(sg2Var.o());
            sg2Var.c = false;
        }
        this.q0 = 1000000000000L;
        for (int i = 0; i < this.a.length; i++) {
            try {
                g(i);
            } catch (RuntimeException | o94 e) {
                tgg.e("ExoPlayerImplInternal", "Disable failed.", e);
            }
        }
        this.x0 = -9223372036854775807L;
        if (z) {
            for (ok9 ok9Var : this.a) {
                try {
                    ok9Var.n();
                } catch (RuntimeException e2) {
                    tgg.e("ExoPlayerImplInternal", "Reset failed.", e2);
                }
            }
        }
        this.o0 = 0;
        qp8 qp8Var = this.b0;
        h77 h77Var2 = qp8Var.b;
        long j4 = qp8Var.s;
        if (!this.b0.b.c()) {
            qp8 qp8Var2 = this.b0;
            aqe aqeVar = this.w;
            h77 h77Var3 = qp8Var2.b;
            dqe dqeVar3 = qp8Var2.a;
            if (!dqeVar3.p() && !dqeVar3.g(h77Var3.a, aqeVar).f) {
                j = this.b0.s;
                if (z2) {
                    j2 = j4;
                    j3 = j;
                    z5 = false;
                } else {
                    this.p0 = null;
                    Pair l = l(this.b0.a);
                    h77Var2 = (h77) l.first;
                    long longValue = ((Long) l.second).longValue();
                    z5 = h77Var2.equals(this.b0.b) ? false : true;
                    j2 = longValue;
                    j3 = -9223372036854775807L;
                }
                this.K.b();
                this.i0 = false;
                dqeVar = this.b0.a;
                if (z3 || !(dqeVar instanceof vq8)) {
                    dqeVar2 = dqeVar;
                } else {
                    vq8 vq8Var = (vq8) dqeVar;
                    xta xtaVar = this.L.k;
                    dqe[] dqeVarArr = vq8Var.k;
                    dqe[] dqeVarArr2 = new dqe[dqeVarArr.length];
                    for (int i2 = 0; i2 < dqeVarArr.length; i2++) {
                        dqeVarArr2[i2] = new uq8(dqeVarArr[i2]);
                    }
                    dqeVar2 = new vq8(dqeVarArr2, vq8Var.l, xtaVar);
                    if (h77Var2.b != -1) {
                        dqeVar2.g(h77Var2.a, this.w);
                        int i3 = this.w.c;
                        cqe cqeVar = this.s;
                        dqeVar2.m(i3, cqeVar, 0L);
                        if (cqeVar.a()) {
                            h77Var = new h77(h77Var2.d, h77Var2.a);
                            qp8 qp8Var3 = this.b0;
                            int i4 = qp8Var3.e;
                            o94 o94Var = z4 ? null : qp8Var3.f;
                            if (z5) {
                                b0fVar = b0f.d;
                                fs6Var = this.e;
                                yr4 yr4Var = fv5.b;
                                list = gj9.e;
                            } else {
                                b0fVar = qp8Var3.h;
                                fs6Var = qp8Var3.i;
                                list = qp8Var3.j;
                            }
                            this.b0 = new qp8(dqeVar2, h77Var, j3, j2, i4, o94Var, false, b0fVar, fs6Var, list, h77Var, qp8Var3.l, qp8Var3.m, qp8Var3.n, qp8Var3.o, j2, 0L, j2, 0L, false);
                            if (z3) {
                                p17 p17Var = this.K;
                                if (!p17Var.q.isEmpty()) {
                                    ArrayList arrayList = new ArrayList();
                                    for (int i5 = 0; i5 < p17Var.q.size(); i5++) {
                                        ((n17) p17Var.q.get(i5)).i();
                                    }
                                    p17Var.q = arrayList;
                                    p17Var.m = null;
                                    p17Var.p();
                                }
                                u77 u77Var = this.L;
                                HashMap hashMap = u77Var.g;
                                for (s77 s77Var : hashMap.values()) {
                                    try {
                                        s77Var.a.p(s77Var.b);
                                    } catch (RuntimeException e3) {
                                        tgg.e("MediaSourceList", "Failed to release child source.", e3);
                                    }
                                    ri0 ri0Var = s77Var.a;
                                    r77 r77Var = s77Var.c;
                                    ri0Var.s(r77Var);
                                    s77Var.a.r(r77Var);
                                }
                                hashMap.clear();
                                u77Var.h.clear();
                                u77Var.l = false;
                                return;
                            }
                            return;
                        }
                    }
                }
                h77Var = h77Var2;
                qp8 qp8Var32 = this.b0;
                int i42 = qp8Var32.e;
                if (z4) {
                }
                if (z5) {
                }
                this.b0 = new qp8(dqeVar2, h77Var, j3, j2, i42, o94Var, false, b0fVar, fs6Var, list, h77Var, qp8Var32.l, qp8Var32.m, qp8Var32.n, qp8Var32.o, j2, 0L, j2, 0L, false);
                if (z3) {
                }
            }
        }
        j = this.b0.c;
        if (z2) {
        }
        this.K.b();
        this.i0 = false;
        dqeVar = this.b0.a;
        if (z3) {
        }
        dqeVar2 = dqeVar;
        h77Var = h77Var2;
        qp8 qp8Var322 = this.b0;
        int i422 = qp8Var322.e;
        if (z4) {
        }
        if (z5) {
        }
        this.b0 = new qp8(dqeVar2, h77Var, j3, j2, i422, o94Var, false, b0fVar, fs6Var, list, h77Var, qp8Var322.l, qp8Var322.m, qp8Var322.n, qp8Var322.o, j2, 0L, j2, 0L, false);
        if (z3) {
        }
    }

    public final void P() {
        n17 n17Var = this.K.i;
        this.f0 = n17Var != null && n17Var.g.h && this.e0;
    }

    public final void Q(long j, boolean z) {
        n17 n17Var = this.K.i;
        long j2 = j + (n17Var == null ? 1000000000000L : n17Var.p);
        this.q0 = j2;
        ((sg2) this.y.c).a(j2);
        for (ok9 ok9Var : this.a) {
            long j3 = this.q0;
            ui0 d = ok9Var.d(n17Var);
            if (d != null) {
                d.D(j3, false, z);
            }
        }
        for (n17 n17Var2 = r0.i; n17Var2 != null; n17Var2 = n17Var2.m) {
            for (sa4 sa4Var : (sa4[]) n17Var2.o.d) {
                if (sa4Var != null) {
                    sa4Var.s();
                }
            }
        }
    }

    public final void R(dqe dqeVar, dqe dqeVar2) {
        if (dqeVar.p() && dqeVar2.p()) {
            return;
        }
        ArrayList arrayList = this.H;
        int size = arrayList.size() - 1;
        if (size < 0) {
            Collections.sort(arrayList);
        } else {
            eu2.u(arrayList.get(size));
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
        for (ok9 ok9Var : this.a) {
            long j3 = this.q0;
            long j4 = this.r0;
            ui0 ui0Var = ok9Var.c;
            ui0 ui0Var2 = ok9Var.a;
            long g = ok9.k(ui0Var2) ? ui0Var2.g(j3, j4) : Long.MAX_VALUE;
            if (ui0Var != null && ui0Var.n != 0) {
                g = Math.min(g, ui0Var.g(j3, j4));
            }
            r2 = Math.min(r2, lbf.n0(g));
        }
        if (this.b0.m()) {
            n17 n17Var = this.K.i;
            if ((n17Var != null ? n17Var.m : null) != null) {
                if ((lbf.X(r2) * this.b0.o.a) + this.q0 >= r1.e()) {
                    r2 = Math.min(r2, j2);
                }
            }
        }
        this.h.a.sendEmptyMessageAtTime(2, j + r2);
    }

    public final void V(boolean z) {
        h77 h77Var = this.K.i.g.a;
        long X = X(h77Var, this.b0.s, true, false);
        if (X != this.b0.s) {
            qp8 qp8Var = this.b0;
            this.b0 = x(h77Var, X, qp8Var.c, qp8Var.d, z, 5);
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
    public final void W(oa4 oa4Var) {
        h77 u;
        boolean z;
        long j;
        long j2;
        boolean z2;
        h77 h77Var;
        long j3;
        long j4;
        long j5;
        long j6;
        qp8 qp8Var;
        int i;
        long j7;
        int i2;
        long j8;
        h77 h77Var2;
        long j9;
        long X;
        qp8 qp8Var2;
        h77 h77Var3;
        dqe dqeVar;
        long j10;
        pa4 pa4Var = this;
        if (pa4Var.Y) {
            if (pa4Var.Z != null) {
                pa4Var.a0++;
                pa4Var.c0.a(1);
            }
            pa4Var.Z = oa4Var;
            return;
        }
        pa4Var.c0.a(1);
        Pair S = S(pa4Var.b0.a, oa4Var, true, pa4Var.j0, pa4Var.k0, pa4Var.s, pa4Var.w);
        if (S == null) {
            Pair l = pa4Var.l(pa4Var.b0.a);
            u = (h77) l.first;
            j2 = ((Long) l.second).longValue();
            z = !pa4Var.b0.a.p();
            j = -9223372036854775807L;
        } else {
            Object obj = S.first;
            long longValue = ((Long) S.second).longValue();
            long j11 = oa4Var.c == -9223372036854775807L ? -9223372036854775807L : longValue;
            p17 p17Var = pa4Var.K;
            qp8 qp8Var3 = pa4Var.b0;
            u = p17Var.u(qp8Var3, qp8Var3.a, obj, longValue, true, false);
            if (u.c()) {
                pa4Var.b0.a.g(u.a, pa4Var.w);
                if (pa4Var.w.e(u.b) == u.c) {
                    pa4Var.w.getClass();
                    fa faVar = fa.c;
                }
                pa4Var.w.getClass();
                fa.c.a(u.b).getClass();
                z = true;
                j = Math.max(j11, 0L);
                j2 = 0;
            } else {
                z = oa4Var.c == -9223372036854775807L;
                j = j11;
                j2 = longValue;
            }
        }
        try {
            try {
                if (pa4Var.b0.a.p()) {
                    pa4Var.p0 = oa4Var;
                } else {
                    qp8 qp8Var4 = pa4Var.b0;
                    if (S == null) {
                        if (qp8Var4.e != 1) {
                            pa4Var.o0(4);
                        }
                        pa4Var.O(false, true, false, true);
                    } else {
                        try {
                            if (u.equals(qp8Var4.b)) {
                                try {
                                    n17 n17Var = pa4Var.K.i;
                                    if (n17Var == null || !n17Var.e || j2 == 0) {
                                        j6 = j2;
                                    } else {
                                        kt6 kt6Var = n17Var.a;
                                        long j12 = pa4Var.s.l;
                                        if (pa4Var.X && j12 != -9223372036854775807L) {
                                            pa4Var.W.getClass();
                                        }
                                        j6 = kt6Var.k(j2, pa4Var.V);
                                    }
                                    if (lbf.n0(j6) == lbf.n0(pa4Var.b0.s) && ((i = (qp8Var = pa4Var.b0).e) == 2 || i == 3)) {
                                        j7 = qp8Var.s;
                                        i2 = 2;
                                        j8 = j7;
                                        z2 = z;
                                        h77Var2 = u;
                                        j9 = j;
                                        pa4Var.b0 = pa4Var.x(h77Var2, j7, j9, j8, z2, i2);
                                    }
                                    z2 = z;
                                    h77Var = u;
                                    j5 = j;
                                } catch (Throwable th) {
                                    th = th;
                                    z2 = z;
                                    h77Var = u;
                                    j5 = j;
                                    j3 = j5;
                                    j4 = j2;
                                    pa4Var.b0 = pa4Var.x(h77Var, j4, j3, j4, z2, 2);
                                    throw th;
                                }
                            } else {
                                z2 = z;
                                h77Var = u;
                                j5 = j;
                                j6 = j2;
                            }
                            pa4Var.C0(dqeVar, h77Var3, dqeVar, qp8Var2.b, j10, true);
                            h77Var2 = h77Var3;
                            j9 = j10;
                            j7 = X;
                            i2 = 2;
                            j8 = j7;
                            pa4Var = this;
                            pa4Var.b0 = pa4Var.x(h77Var2, j7, j9, j8, z2, i2);
                        } catch (Throwable th2) {
                            th = th2;
                            h77Var = h77Var3;
                            j3 = j10;
                            j4 = X;
                            pa4Var.b0 = pa4Var.x(h77Var, j4, j3, j4, z2, 2);
                            throw th;
                        }
                        X = pa4Var.X(h77Var, j6, pa4Var.z(), pa4Var.b0.e == 4);
                        z2 |= j2 != X;
                        qp8Var2 = pa4Var.b0;
                        h77Var3 = h77Var;
                        dqeVar = qp8Var2.a;
                        j10 = j5;
                    }
                }
                z2 = z;
                h77Var2 = u;
                j7 = j2;
                j9 = j;
                i2 = 2;
                j8 = j7;
                pa4Var = this;
                pa4Var.b0 = pa4Var.x(h77Var2, j7, j9, j8, z2, i2);
            } catch (Throwable th3) {
                th = th3;
                z2 = z;
                h77Var = u;
                j4 = j2;
                j3 = j;
            }
        } catch (Throwable th4) {
            th = th4;
            z2 = z;
            h77Var = u;
            j3 = j;
        }
    }

    public final long X(h77 h77Var, long j, boolean z, boolean z2) {
        p17 p17Var;
        byte b;
        w0();
        boolean z3 = true;
        D0(false, true);
        if (z2 || this.b0.e == 3) {
            o0(2);
        }
        n17 n17Var = this.K.i;
        n17 n17Var2 = n17Var;
        while (n17Var2 != null && !h77Var.equals(n17Var2.g.a)) {
            n17Var2 = n17Var2.m;
        }
        if (z || n17Var != n17Var2 || (n17Var2 != null && n17Var2.p + j < 0)) {
            for (int i = 0; i < this.a.length; i++) {
                g(i);
            }
            this.x0 = -9223372036854775807L;
            if (n17Var2 != null) {
                while (true) {
                    p17Var = this.K;
                    if (p17Var.i == n17Var2) {
                        break;
                    }
                    p17Var.a();
                }
                p17Var.s(n17Var2);
                n17Var2.p = 1000000000000L;
                wyh.q(!z());
                j(this.K.d().e(), new boolean[this.a.length]);
                a0(n17Var2);
            }
        }
        f();
        if (this.X) {
            for (ok9 ok9Var : this.a) {
                if (ok9Var.j() && ((b = ok9Var.a.b) == 2 || b == 4)) {
                    this.Y = true;
                    break;
                }
            }
        }
        p17 p17Var2 = this.K;
        if (n17Var2 != null) {
            p17Var2.s(n17Var2);
            if (!n17Var2.e) {
                n17Var2.g = n17Var2.g.b(j, -9223372036854775807L);
            } else if (n17Var2.f) {
                if (this.X) {
                    this.W.getClass();
                    if (!this.b0.a.p() && n17Var2.g.a.equals(this.b0.b)) {
                        long j2 = n17Var2.p + j;
                        boolean z4 = true;
                        for (ok9 ok9Var2 : this.a) {
                            if (ok9Var2.j()) {
                                ui0 d = ok9Var2.d(n17Var2);
                                z4 &= d != null && d.I(j2);
                            }
                        }
                        if (z4) {
                            kt6 kt6Var = n17Var2.a;
                            long j3 = this.b0.s;
                            c9a c9aVar = c9a.e;
                            if (kt6Var.k(j3, c9aVar) == n17Var2.a.k(j, c9aVar)) {
                                z3 = false;
                            }
                        }
                    }
                }
                j = n17Var2.a.m(j);
                n17Var2.a.n(j - this.x);
            }
            Q(j, z3);
            C();
        } else {
            p17Var2.b();
            Q(j, true);
        }
        t(false);
        this.h.j(2);
        return j;
    }

    public final void Y(qq8 qq8Var) {
        qq8Var.getClass();
        krb krbVar = this.h;
        if (qq8Var.e != this.r) {
            krbVar.c(15, qq8Var).b();
            return;
        }
        synchronized (qq8Var) {
        }
        try {
            qq8Var.a.d(qq8Var.c, qq8Var.d);
            qq8Var.a(true);
            int i = this.b0.e;
            if (i == 3 || i == 2) {
                krbVar.j(2);
            }
        } catch (Throwable th) {
            qq8Var.a(true);
            throw th;
        }
    }

    public final void Z(qq8 qq8Var) {
        Looper looper = qq8Var.e;
        if (looper.getThread().isAlive()) {
            this.I.a(looper, null).f(new xy3(this, qq8Var));
        } else {
            tgg.g("TAG", "Trying to send message on a dead thread.");
            qq8Var.a(false);
        }
    }

    @Override // gef
    public final void a(long j, long j2, et4 et4Var, MediaFormat mediaFormat) {
        if (this.Y) {
            this.h.a(37).b();
        }
    }

    public final void a0(n17 n17Var) {
        for (int i = 0; i < this.a.length; i++) {
            n17Var.h[i] = true;
        }
    }

    public final void b(ka4 ka4Var, int i) {
        this.c0.a(1);
        u77 u77Var = this.L;
        if (i == -1) {
            i = u77Var.c.size();
        }
        u(u77Var.a(i, ka4Var.a, ka4Var.b), false);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0057, code lost:
    
        if (r7.a == 1) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b0(n10 n10Var, boolean z) {
        byte b;
        jya jyaVar;
        pa4 pa4Var;
        hg3 hg3Var = this.d;
        if (!hg3Var.j.equals(n10Var)) {
            hg3Var.j = n10Var;
            if (hg3Var.g.A0 && Build.VERSION.SDK_INT >= 32 && (jyaVar = hg3Var.i) != null && jyaVar.b && (pa4Var = hg3Var.a) != null) {
                pa4Var.h.c(10, null).b();
            }
        }
        if (!z) {
            n10Var = null;
        }
        y10 y10Var = this.T;
        if (!Objects.equals(y10Var.d, n10Var)) {
            y10Var.d = n10Var;
            if (n10Var != null) {
                int i = n10Var.c;
                b = 3;
                switch (i) {
                    case 0:
                        tgg.g("AudioFocusManager", "Specify a proper usage in the audio attributes for audio focus handling. Using AUDIOFOCUS_GAIN by default.");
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
                        nu8.q(i, "Unidentified audio usage: ", "AudioFocusManager");
                        break;
                    case 16:
                        b = 4;
                        break;
                }
                y10Var.f = b;
                wyh.e("Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.", b != 1 || b == 0);
            }
            b = 0;
            y10Var.f = b;
            wyh.e("Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.", b != 1 || b == 0);
        }
        qp8 qp8Var = this.b0;
        boolean z2 = qp8Var.l;
        A0(y10Var.c(qp8Var.e, z2), qp8Var.n, qp8Var.m, z2);
    }

    public final void c() {
        for (ok9 ok9Var : this.a) {
            e5a e5aVar = this.X ? this.W : null;
            ok9Var.a.d(18, e5aVar);
            ui0 ui0Var = ok9Var.c;
            if (ui0Var != null) {
                ui0Var.d(18, e5aVar);
            }
        }
    }

    public final void c0(int i) {
        for (ok9 ok9Var : this.a) {
            ui0 ui0Var = ok9Var.a;
            byte b = ui0Var.b;
            if (b == 1 || b == 2) {
                ui0Var.d(10, Integer.valueOf(i));
                ui0 ui0Var2 = ok9Var.c;
                if (ui0Var2 != null) {
                    ui0Var2.d(10, Integer.valueOf(i));
                }
            }
        }
    }

    @Override // l17
    public final void d(m17 m17Var) {
        this.h.c(8, m17Var).b();
    }

    public final void d0(boolean z, rt2 rt2Var) {
        if (this.l0 != z) {
            this.l0 = z;
            if (!z) {
                for (ok9 ok9Var : this.a) {
                    ok9Var.n();
                }
            }
        }
        if (rt2Var != null) {
            rt2Var.e();
        }
    }

    public final boolean e() {
        if (this.S) {
            for (ok9 ok9Var : this.a) {
                if (ok9Var.g()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void e0(ia4 ia4Var) {
        for (ok9 ok9Var : this.a) {
            ui0 ui0Var = ok9Var.a;
            if (ui0Var.b == 4) {
                ui0Var.d(23, ia4Var);
                ui0 ui0Var2 = ok9Var.c;
                if (ui0Var2 != null) {
                    ui0Var2.d(23, ia4Var);
                }
            }
        }
    }

    public final void f() {
        ui0 ui0Var;
        if (this.S && e()) {
            for (ok9 ok9Var : this.a) {
                int c = ok9Var.c();
                xe3 xe3Var = this.y;
                if (ok9Var.g()) {
                    byte b = ok9Var.d;
                    byte b2 = 1;
                    boolean z = b == 5 || b == 2;
                    if (b != 5 && b != 3) {
                        b2 = 0;
                    }
                    if (z) {
                        try {
                            ui0Var = ok9Var.a;
                        } catch (RuntimeException e) {
                            tgg.e("RendererHolder", "Disable prewarming failed.", e);
                        }
                    } else {
                        ui0Var = ok9Var.c;
                        ui0Var.getClass();
                    }
                    ok9Var.a(ui0Var, xe3Var);
                    try {
                        ok9Var.l(z);
                    } catch (RuntimeException e2) {
                        tgg.e("RendererHolder", "Reset prewarming failed.", e2);
                    }
                    ok9Var.d = b2;
                }
                this.o0 -= c - ok9Var.c();
            }
            this.x0 = -9223372036854775807L;
        }
    }

    public final void f0(ka4 ka4Var) {
        this.c0.a(1);
        int i = ka4Var.c;
        xta xtaVar = ka4Var.b;
        ArrayList arrayList = ka4Var.a;
        if (i != -1) {
            this.p0 = new oa4(new vq8(arrayList, xtaVar), ka4Var.c, ka4Var.d);
        }
        u77 u77Var = this.L;
        ArrayList arrayList2 = u77Var.c;
        u77Var.f(0, arrayList2.size());
        u(u77Var.a(arrayList2.size(), arrayList, xtaVar), false);
    }

    public final void g(int i) {
        ok9[] ok9VarArr = this.a;
        int c = ok9VarArr[i].c();
        ok9 ok9Var = ok9VarArr[i];
        ui0 ui0Var = ok9Var.a;
        xe3 xe3Var = this.y;
        ok9Var.a(ui0Var, xe3Var);
        ui0 ui0Var2 = ok9Var.c;
        if (ui0Var2 != null) {
            byte b = ok9Var.d;
            boolean z = true;
            if (b != 5 && b != 1 && b != 3) {
                z = false;
            }
            ok9Var.a(ui0Var2, xe3Var);
            ok9Var.l(false);
            if (z) {
                ui0 ui0Var3 = ok9Var.a;
                ui0Var2.getClass();
                ui0Var2.d(17, ui0Var3);
            }
        }
        ok9Var.d = (byte) 0;
        G(i, false);
        this.o0 -= c;
    }

    public final void g0(boolean z) {
        this.e0 = z;
        P();
        if (this.f0 && z()) {
            V(true);
            t(false);
        }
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
    public final void h() {
        long j;
        int i;
        boolean z;
        boolean z2;
        long j2;
        boolean z3;
        qp8 qp8Var;
        long j3;
        boolean z4;
        boolean z5;
        long j4;
        boolean z6;
        boolean z7;
        qp8 qp8Var2;
        int i2;
        byte b;
        long j5;
        o17 e;
        n17 n17Var;
        long j6;
        int i3;
        n17 d;
        n17 d2;
        byte b2;
        ok9[] ok9VarArr;
        p17 p17Var;
        boolean z8;
        n17 n17Var2;
        n17 n17Var3;
        int i4;
        n17 a;
        boolean z9;
        byte b3;
        int i5;
        int i6;
        int i7;
        boolean z10;
        n17[] n17VarArr;
        byte b4;
        n17 n17Var4;
        byte b5;
        byte b6;
        n17 c;
        n17 n17Var5;
        boolean z11;
        fs6 fs6Var;
        long j7;
        boolean z12;
        this.I.getClass();
        long uptimeMillis = SystemClock.uptimeMillis();
        this.h.i(2);
        qp8 qp8Var3 = this.b0;
        int i8 = qp8Var3.e;
        if (i8 == 1 || i8 == 4) {
            return;
        }
        int i9 = 0;
        if (qp8Var3.a.p() || !this.L.l) {
            j = uptimeMillis;
            i = 5;
        } else {
            this.K.r(this.q0);
            p17 p17Var2 = this.K;
            n17 n17Var6 = p17Var2.l;
            if (n17Var6 == null || (!n17Var6.g.i && n17Var6.g() && p17Var2.l.g.e != -9223372036854775807L && p17Var2.n < 100)) {
                p17 p17Var3 = this.K;
                long j8 = this.q0;
                qp8 qp8Var4 = this.b0;
                j5 = -9223372036854775807L;
                n17 n17Var7 = p17Var3.l;
                if (n17Var7 == null) {
                    j = uptimeMillis;
                    e = p17Var3.h(qp8Var4.a, qp8Var4.b, qp8Var4.c, qp8Var4.s, -9223372036854775807L);
                } else {
                    j = uptimeMillis;
                    e = p17Var3.e(qp8Var4.a, n17Var7, j8);
                }
                if (e != null) {
                    p17 p17Var4 = this.K;
                    n17 n17Var8 = p17Var4.l;
                    long j9 = n17Var8 == null ? 1000000000000L : (n17Var8.p + n17Var8.g.e) - e.b;
                    int i10 = 0;
                    while (true) {
                        if (i10 >= p17Var4.q.size()) {
                            n17Var = null;
                            break;
                        }
                        o17 o17Var = ((n17) p17Var4.q.get(i10)).g;
                        long j10 = o17Var.e;
                        long j11 = e.e;
                        if ((j10 == -9223372036854775807L || j10 == j11) && o17Var.b == e.b && o17Var.a.equals(e.a)) {
                            n17Var = (n17) p17Var4.q.remove(i10);
                            break;
                        }
                        i10++;
                    }
                    if (n17Var == null) {
                        pa4 pa4Var = (pa4) p17Var4.e.b;
                        ui0[] ui0VarArr = pa4Var.b;
                        hg3 hg3Var = pa4Var.d;
                        we3 we3Var = pa4Var.f;
                        mq8 mq8Var = pa4Var.O;
                        we3Var.getClass();
                        cl2 cl2Var = new cl2(we3Var, mq8Var);
                        u77 u77Var = pa4Var.L;
                        fs6 fs6Var2 = pa4Var.e;
                        pa4Var.w0.getClass();
                        n17Var = new n17(ui0VarArr, j9, hg3Var, cl2Var, u77Var, e, fs6Var2);
                    } else {
                        n17Var.g = e;
                        n17Var.p = j9;
                    }
                    n17 n17Var9 = p17Var4.l;
                    if (n17Var9 == null) {
                        p17Var4.i = n17Var;
                        Arrays.fill(p17Var4.j, n17Var);
                        Arrays.fill(p17Var4.k, n17Var);
                    } else if (n17Var != n17Var9.m) {
                        n17Var9.b();
                        n17Var9.m = n17Var;
                        n17Var9.c();
                    }
                    p17Var4.o = null;
                    p17Var4.l = n17Var;
                    p17Var4.n++;
                    p17Var4.q();
                    if (!n17Var.d) {
                        long j12 = e.b;
                        n17Var.d = true;
                        n17Var.a.r(this, j12);
                    } else if (n17Var.e) {
                        this.h.c(8, n17Var.a).b();
                    }
                    if (this.K.i == n17Var) {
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
            p17 p17Var5 = this.K;
            long j13 = 10000000;
            if (!this.f0 && this.S && !this.y0 && !e() && (c = p17Var5.c()) != null && c == p17Var5.d() && (n17Var5 = c.m) != null && (z11 = n17Var5.e)) {
                wyh.q(z11);
                if (((long) ((n17Var5.e() - this.q0) / this.y.j().a)) > 10000000) {
                    j6 = 10000000;
                    i3 = 0;
                } else {
                    int i11 = 0;
                    while (true) {
                        n17[] n17VarArr2 = p17Var5.k;
                        if (i11 >= n17VarArr2.length) {
                            break;
                        }
                        n17 n17Var10 = n17VarArr2[i11];
                        n17Var10.getClass();
                        n17VarArr2[i11] = n17Var10.m;
                        p17Var5.q();
                        i11++;
                    }
                    ok9[] ok9VarArr2 = this.a;
                    i9 = 0;
                    n17 c2 = p17Var5.c();
                    if (c2 != null) {
                        fs6 fs6Var3 = c2.o;
                        boolean z13 = false;
                        while (i9 < ok9VarArr2.length) {
                            if (fs6Var3.s(i9)) {
                                ok9 ok9Var = ok9VarArr2[i9];
                                if (ok9Var.c == null || ok9Var.g()) {
                                    fs6Var = fs6Var3;
                                    j7 = j13;
                                    z12 = false;
                                } else {
                                    ok9 ok9Var2 = ok9VarArr2[i9];
                                    wyh.q(!ok9Var2.g());
                                    if (ok9.k(ok9Var2.a)) {
                                        ok9Var2.d = (byte) 4;
                                    } else {
                                        ui0 ui0Var = ok9Var2.c;
                                        if (ui0Var != null && ui0Var.n != 0) {
                                            ok9Var2.d = (byte) 5;
                                        } else if (ok9Var2.d == 0) {
                                            ok9Var2.d = (byte) 2;
                                        } else {
                                            ok9Var2.d = (byte) 3;
                                        }
                                    }
                                    fs6Var = fs6Var3;
                                    j7 = j13;
                                    z12 = false;
                                    i(c2, i9, false, c2.e());
                                }
                            } else {
                                fs6Var = fs6Var3;
                                j7 = j13;
                                z12 = z13;
                            }
                            i9++;
                            z13 = z12;
                            fs6Var3 = fs6Var;
                            j13 = j7;
                        }
                        j6 = j13;
                        boolean z14 = z13;
                        i3 = z14;
                        if (e()) {
                            this.x0 = c2.a.q();
                            i3 = z14;
                            if (!c2.g()) {
                                p17Var5.s(c2);
                                t(z14);
                                C();
                                i3 = z14;
                            }
                        }
                    }
                }
                boolean z15 = this.S;
                ok9[] ok9VarArr3 = this.a;
                p17 p17Var6 = this.K;
                d = p17Var6.d();
                if (d != null) {
                    if (d.m != null && !this.f0) {
                        n17 d3 = p17Var6.d();
                        if (d3.e) {
                            ok9[] ok9VarArr4 = this.a;
                            int length = ok9VarArr4.length;
                            int i12 = i3;
                            while (true) {
                                if (i12 < length) {
                                    ok9 ok9Var3 = ok9VarArr4[i12];
                                    if (!ok9Var3.e(d3, ok9Var3.a) || !ok9Var3.e(d3, ok9Var3.c)) {
                                        break;
                                    } else {
                                        i12++;
                                    }
                                } else if (!e() || p17Var6.c() != p17Var6.d()) {
                                    n17 n17Var11 = d.m;
                                    if (n17Var11.e || this.q0 >= n17Var11.e()) {
                                        boolean z16 = d.m.e;
                                        if (z16) {
                                            wyh.q(z16);
                                        }
                                        fs6 fs6Var4 = d.o;
                                        int i13 = i3;
                                        while (true) {
                                            n17VarArr = p17Var6.j;
                                            if (i13 >= n17VarArr.length) {
                                                break;
                                            }
                                            n17[] n17VarArr3 = p17Var6.k;
                                            n17 n17Var12 = n17VarArr3[i13];
                                            n17 n17Var13 = n17VarArr[i13];
                                            if (n17Var12 == n17Var13) {
                                                n17Var13.getClass();
                                                n17VarArr3[i13] = n17Var13.m;
                                            }
                                            n17 n17Var14 = n17VarArr[i13];
                                            n17Var14.getClass();
                                            n17VarArr[i13] = n17Var14.m;
                                            p17Var6.q();
                                            n17VarArr[i13].getClass();
                                            i13++;
                                        }
                                        n17 n17Var15 = n17VarArr[i3];
                                        n17Var15.getClass();
                                        fs6 fs6Var5 = n17Var15.o;
                                        dqe dqeVar = this.b0.a;
                                        long j14 = j5;
                                        C0(dqeVar, n17Var15.g.a, dqeVar, d.g.a, -9223372036854775807L, false);
                                        if (n17Var15.e && ((z15 && this.x0 != j14) || n17Var15.a.q() != j14)) {
                                            this.x0 = j14;
                                            boolean z17 = z15 && !this.y0;
                                            if (z17) {
                                                int i14 = 0;
                                                while (true) {
                                                    if (i14 >= ok9VarArr3.length) {
                                                        break;
                                                    }
                                                    boolean s = fs6Var5.s(i14);
                                                    sa4[] sa4VarArr = (sa4[]) fs6Var5.d;
                                                    if (s && ok9VarArr3[i14].a.b != -2 && !xn7.a(sa4VarArr[i14].n().t, sa4VarArr[i14].n().l) && !ok9VarArr3[i14].g()) {
                                                        z17 = false;
                                                        break;
                                                    }
                                                    i14++;
                                                }
                                            }
                                            if (!z17) {
                                                long e2 = n17Var15.e();
                                                int length2 = ok9VarArr3.length;
                                                int i15 = 0;
                                                while (i15 < length2) {
                                                    ok9 ok9Var4 = ok9VarArr3[i15];
                                                    ui0 ui0Var2 = ok9Var4.c;
                                                    ui0 ui0Var3 = ok9Var4.a;
                                                    if (ok9.k(ui0Var3) && (b6 = ok9Var4.d) != 5 && b6 != 2) {
                                                        ok9.o(ui0Var3, e2);
                                                    }
                                                    if (ui0Var2 == null || ui0Var2.n == 0 || (b5 = ok9Var4.d) == 4 || b5 == 3) {
                                                        n17Var4 = n17Var15;
                                                    } else {
                                                        n17Var4 = n17Var15;
                                                        ok9.o(ui0Var2, e2);
                                                    }
                                                    i15++;
                                                    n17Var15 = n17Var4;
                                                }
                                                n17 n17Var16 = n17Var15;
                                                if (!n17Var16.g()) {
                                                    p17Var6.s(n17Var16);
                                                    t(false);
                                                    C();
                                                }
                                            }
                                        }
                                        for (ok9 ok9Var5 : ok9VarArr3) {
                                            long e3 = n17Var15.e();
                                            ui0 ui0Var4 = ok9Var5.a;
                                            int i16 = ok9Var5.b;
                                            boolean s2 = fs6Var4.s(i16);
                                            boolean s3 = fs6Var5.s(i16);
                                            ui0 ui0Var5 = ok9Var5.c;
                                            if (ui0Var5 == null || (b4 = ok9Var5.d) == 4 || b4 == 3 || (b4 == 0 && ok9.k(ui0Var4))) {
                                                ui0Var5 = ui0Var4;
                                            }
                                            if (s2 && !ui0Var5.H) {
                                                boolean z18 = ui0Var4.b == -2;
                                                nk9 nk9Var = ((nk9[]) fs6Var4.c)[i16];
                                                nk9 nk9Var2 = ((nk9[]) fs6Var5.c)[i16];
                                                if (!s3 || !Objects.equals(nk9Var2, nk9Var) || z18 || ok9Var5.g()) {
                                                    ok9.o(ui0Var5, e3);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else if (d.g.i || this.f0) {
                        for (ok9 ok9Var6 : ok9VarArr3) {
                            if (ok9Var6.i(d)) {
                                ui0 d4 = ok9Var6.d(d);
                                d4.getClass();
                                if (d4.k()) {
                                    long j15 = d.g.e;
                                    long j16 = (j15 == j5 || j15 == Long.MIN_VALUE) ? j5 : j15 + d.p;
                                    ui0 d5 = ok9Var6.d(d);
                                    d5.getClass();
                                    ok9.o(d5, j16);
                                }
                            }
                        }
                    }
                }
                p17 p17Var7 = this.K;
                d2 = p17Var7.d();
                if (d2 != null && p17Var7.i != d2) {
                    for (i7 = 0; i7 < this.a.length; i7++) {
                        if (!d2.h[i7]) {
                            n17 d6 = p17Var7.d();
                            fs6 fs6Var6 = d6.o;
                            ok9[] ok9VarArr5 = this.a;
                            boolean z19 = true;
                            for (ok9 ok9Var7 : ok9VarArr5) {
                                int c3 = ok9Var7.c();
                                xe3 xe3Var = this.y;
                                int m = ok9Var7.m(ok9Var7.a, d6, fs6Var6, xe3Var);
                                int m2 = ok9Var7.m(ok9Var7.c, d6, fs6Var6, xe3Var);
                                if (m == 1) {
                                    m = m2;
                                }
                                if ((m & 2) != 0 && (z10 = this.n0) && z10) {
                                    this.n0 = false;
                                    if (this.b0.p) {
                                        this.h.j(2);
                                    }
                                }
                                this.o0 -= c3 - ok9Var7.c();
                                z19 &= (m & 1) != 0;
                            }
                            if (z19) {
                                for (int i17 = 0; i17 < ok9VarArr5.length; i17++) {
                                    if (fs6Var6.s(i17) && !ok9VarArr5[i17].i(d6)) {
                                        i(d6, i17, false, d6.e());
                                    }
                                }
                            }
                            b2 = 3;
                            if (z19) {
                                a0(p17Var7.d());
                            }
                            ok9VarArr = this.a;
                            p17Var = this.K;
                            z8 = false;
                            loop9: while (s0() && !this.f0 && (n17Var2 = p17Var.i) != null && (n17Var3 = n17Var2.m) != null && this.q0 >= n17Var3.e()) {
                                for (i4 = 0; i4 < this.a.length; i4++) {
                                    if (!n17Var3.h[i4]) {
                                        break loop9;
                                    }
                                }
                                if (z8) {
                                    E(-1);
                                }
                                this.y0 = false;
                                a = p17Var.a();
                                a.getClass();
                                if (this.b0.b.a.equals(a.g.a.a)) {
                                    h77 h77Var = this.b0.b;
                                    if (h77Var.b == -1) {
                                        h77 h77Var2 = a.g.a;
                                        if (h77Var2.b == -1 && h77Var.e != h77Var2.e) {
                                            z9 = true;
                                            o17 o17Var2 = a.g;
                                            h77 h77Var3 = o17Var2.a;
                                            boolean z20 = z9;
                                            long j17 = o17Var2.b;
                                            b3 = b2;
                                            this.b0 = x(h77Var3, j17, o17Var2.d, j17, !z20, 0);
                                            P();
                                            B0();
                                            for (i5 = 0; i5 < ok9VarArr.length; i5++) {
                                                if ((!this.S ? false : this.a[i5].g()) && a == p17Var.k[i5]) {
                                                    ok9 ok9Var8 = ok9VarArr[i5];
                                                    byte b7 = ok9Var8.d;
                                                    if (b7 == 4 || b7 == 5) {
                                                        boolean z21 = b7 == 5;
                                                        ui0 ui0Var6 = ok9Var8.a;
                                                        ui0 ui0Var7 = ok9Var8.c;
                                                        if (z21) {
                                                            ui0Var7.getClass();
                                                            ui0Var7.d(17, ui0Var6);
                                                        } else {
                                                            ui0Var7.getClass();
                                                            ui0Var6.d(17, ui0Var7);
                                                        }
                                                        ok9Var8.d = ok9Var8.d == 5 ? (byte) 0 : (byte) 1;
                                                    } else if (b7 == 2) {
                                                        ok9Var8.d = (byte) 0;
                                                    } else if (b7 == b3) {
                                                        ok9Var8.d = (byte) 1;
                                                    }
                                                }
                                            }
                                            if (this.b0.e == b3) {
                                                u0();
                                            }
                                            fs6 fs6Var7 = p17Var.i.o;
                                            for (i6 = 0; i6 < ok9VarArr.length; i6++) {
                                                if (fs6Var7.s(i6)) {
                                                    ok9 ok9Var9 = ok9VarArr[i6];
                                                    ui0 ui0Var8 = ok9Var9.c;
                                                    ui0 ui0Var9 = ok9Var9.a;
                                                    if (ok9.k(ui0Var9)) {
                                                        ui0Var9.f();
                                                    } else if (ui0Var8 != null && ui0Var8.n != 0) {
                                                        ui0Var8.f();
                                                    }
                                                }
                                            }
                                            b2 = b3;
                                            z8 = true;
                                        }
                                    }
                                }
                                z9 = false;
                                o17 o17Var22 = a.g;
                                h77 h77Var32 = o17Var22.a;
                                boolean z202 = z9;
                                long j172 = o17Var22.b;
                                b3 = b2;
                                this.b0 = x(h77Var32, j172, o17Var22.d, j172, !z202, 0);
                                P();
                                B0();
                                while (i5 < ok9VarArr.length) {
                                }
                                if (this.b0.e == b3) {
                                }
                                fs6 fs6Var72 = p17Var.i.o;
                                while (i6 < ok9VarArr.length) {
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
                ok9VarArr = this.a;
                p17Var = this.K;
                z8 = false;
                loop9: while (s0()) {
                    while (i4 < this.a.length) {
                    }
                    if (z8) {
                    }
                    this.y0 = false;
                    a = p17Var.a();
                    a.getClass();
                    if (this.b0.b.a.equals(a.g.a.a)) {
                    }
                    z9 = false;
                    o17 o17Var222 = a.g;
                    h77 h77Var322 = o17Var222.a;
                    boolean z2022 = z9;
                    long j1722 = o17Var222.b;
                    b3 = b2;
                    this.b0 = x(h77Var322, j1722, o17Var222.d, j1722, !z2022, 0);
                    P();
                    B0();
                    while (i5 < ok9VarArr.length) {
                    }
                    if (this.b0.e == b3) {
                    }
                    fs6 fs6Var722 = p17Var.i.o;
                    while (i6 < ok9VarArr.length) {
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
            ok9[] ok9VarArr32 = this.a;
            p17 p17Var62 = this.K;
            d = p17Var62.d();
            if (d != null) {
            }
            p17 p17Var72 = this.K;
            d2 = p17Var72.d();
            if (d2 != null) {
                while (i7 < this.a.length) {
                }
            }
            b2 = 3;
            ok9VarArr = this.a;
            p17Var = this.K;
            z8 = false;
            loop9: while (s0()) {
            }
            i = 5;
            this.w0.getClass();
        }
        n17 n17Var17 = this.K.i;
        long j18 = j;
        if (n17Var17 == null) {
            U(j18);
            return;
        }
        Trace.beginSection("doSomeWork");
        B0();
        if (n17Var17.e) {
            this.I.getClass();
            this.r0 = lbf.X(SystemClock.elapsedRealtime());
            n17Var17.a.n(this.b0.s - this.x);
            int i18 = 0;
            boolean z22 = false;
            z = true;
            z2 = true;
            while (true) {
                ok9[] ok9VarArr6 = this.a;
                if (i18 >= ok9VarArr6.length) {
                    break;
                }
                ok9 ok9Var10 = ok9VarArr6[i18];
                if (ok9Var10.c() == 0) {
                    G(i18, false);
                } else {
                    long j19 = this.q0;
                    long j20 = this.r0;
                    ui0 ui0Var10 = ok9Var10.c;
                    ui0 ui0Var11 = ok9Var10.a;
                    if (ok9.k(ui0Var11)) {
                        ui0Var11.B(j19, j20);
                    }
                    if (ui0Var10 != null && ui0Var10.n != 0) {
                        ui0Var10.B(j19, j20);
                    }
                    boolean z23 = z2 && ok9Var10.f();
                    boolean z24 = (this.Y && ok9Var10.j() && ((b = ok9Var10.a.b) == 2 || b == 4) && !ok9Var10.f()) ? true : z22;
                    ui0 d7 = ok9Var10.d(n17Var17);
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
            n17Var17.a.l();
            z = true;
            z2 = true;
        }
        long j21 = n17Var17.g.e;
        if (z2 && n17Var17.e) {
            j2 = -9223372036854775807L;
            if (j21 == -9223372036854775807L || j21 <= this.b0.s) {
                z3 = true;
                if (z3 && this.f0) {
                    this.f0 = false;
                    int i19 = this.b0.n;
                    this.c0.a(0);
                    A0(this.T.c(this.b0.e, false), i19, i, false);
                }
                if (z3 || !n17Var17.g.i) {
                    qp8Var = this.b0;
                    if (qp8Var.e != 2) {
                        p17 p17Var8 = this.K;
                        if (this.o0 == 0) {
                            z6 = B();
                            j3 = j2;
                        } else {
                            if (z) {
                                if (qp8Var.g) {
                                    n17 n17Var18 = p17Var8.i;
                                    long j22 = t0(qp8Var.a, n17Var18.g.a) ? this.M.h : j2;
                                    n17 n17Var19 = p17Var8.l;
                                    boolean z26 = n17Var19.g() && n17Var19.g.i;
                                    boolean z27 = n17Var19.g.a.c() && !n17Var19.e;
                                    if (!z26 && !z27) {
                                        long n = n(n17Var19.d());
                                        we3 we3Var2 = this.f;
                                        mq8 mq8Var2 = this.O;
                                        dqe dqeVar2 = this.b0.a;
                                        h77 h77Var4 = n17Var18.g.a;
                                        float f = this.y.j().a;
                                        j3 = j2;
                                        boolean z28 = this.b0.l;
                                        boolean z29 = this.g0;
                                        we3Var2.getClass();
                                        long j23 = j22;
                                        p07 p07Var = dqeVar2.m(dqeVar2.g(h77Var4.a, we3Var2.b).c, we3Var2.a, 0L).b.b;
                                        if (p07Var != null) {
                                            String scheme = p07Var.a.getScheme();
                                            if (TextUtils.isEmpty(scheme) || we3.r.contains(scheme)) {
                                                z5 = true;
                                                long J = lbf.J(n, f);
                                                j4 = !z29 ? z5 ? we3Var2.k : we3Var2.j : z5 ? we3Var2.i : we3Var2.h;
                                                if (j23 != j3) {
                                                    j4 = Math.min(j23 / 2, j4);
                                                }
                                                if (j4 > 0 && J < j4) {
                                                    if (!(!z5 ? we3Var2.m : false)) {
                                                        int b8 = we3Var2.b(mq8Var2);
                                                        ve3 ve3Var = (ve3) we3Var2.p.get(mq8Var2);
                                                        ve3Var.getClass();
                                                    }
                                                }
                                                z6 = true;
                                            }
                                        }
                                        z5 = false;
                                        long J2 = lbf.J(n, f);
                                        if (!z29) {
                                        }
                                        if (j23 != j3) {
                                        }
                                        if (j4 > 0) {
                                            if (!(!z5 ? we3Var2.m : false)) {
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
                                xe3 xe3Var2 = this.y;
                                z4 = true;
                                xe3Var2.b = true;
                                ((sg2) xe3Var2.c).b();
                                u0();
                                if (this.b0.e == 2) {
                                    int i20 = 0;
                                    while (true) {
                                        ok9[] ok9VarArr7 = this.a;
                                        if (i20 >= ok9VarArr7.length) {
                                            break;
                                        }
                                        if (ok9VarArr7[i20].i(n17Var17)) {
                                            F(i20);
                                        }
                                        i20++;
                                    }
                                    qp8 qp8Var5 = this.b0;
                                    if (!qp8Var5.g && qp8Var5.r < 500000 && y(this.K.l) && s0()) {
                                        long j24 = this.v0;
                                        irb irbVar = this.I;
                                        if (j24 == -9223372036854775807L) {
                                            irbVar.getClass();
                                            this.v0 = SystemClock.elapsedRealtime();
                                        } else {
                                            irbVar.getClass();
                                            if (SystemClock.elapsedRealtime() - this.v0 >= 4000) {
                                                throw new dob(0, 4000);
                                            }
                                        }
                                        boolean z30 = (s0() || this.b0.e != 3) ? false : z4;
                                        z7 = (!this.n0 && this.m0 && z30) ? z4 : false;
                                        qp8Var2 = this.b0;
                                        if (qp8Var2.p != z7) {
                                            qp8Var2 = qp8Var2.i(z7);
                                            this.b0 = qp8Var2;
                                        }
                                        this.m0 = false;
                                        if (!z7 && (i2 = qp8Var2.e) != 4 && (z30 || i2 == 2 || (i2 == 3 && this.o0 != 0))) {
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
                                qp8Var2 = this.b0;
                                if (qp8Var2.p != z7) {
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
                            for (n17 n17Var20 = this.K.i; n17Var20 != null; n17Var20 = n17Var20.m) {
                                for (sa4 sa4Var : (sa4[]) n17Var20.o.d) {
                                    if (sa4Var != null) {
                                        sa4Var.t();
                                    }
                                }
                            }
                            ue3 ue3Var = this.M;
                            long j25 = ue3Var.h;
                            if (j25 != j3) {
                                long j26 = j25 + ue3Var.b;
                                ue3Var.h = j26;
                                long j27 = ue3Var.g;
                                if (j27 != j3 && j26 > j27) {
                                    ue3Var.h = j27;
                                }
                                ue3Var.l = j3;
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
                    qp8Var2 = this.b0;
                    if (qp8Var2.p != z7) {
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
                qp8Var2 = this.b0;
                if (qp8Var2.p != z7) {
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
        qp8Var = this.b0;
        if (qp8Var.e != 2) {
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
        qp8Var2 = this.b0;
        if (qp8Var2.p != z7) {
        }
        this.m0 = false;
        if (!z7) {
        }
        Trace.endSection();
    }

    public final void h0(rp8 rp8Var) {
        this.h.i(16);
        xe3 xe3Var = this.y;
        xe3Var.c(rp8Var);
        rp8 j = xe3Var.j();
        w(j, j.a, true, true);
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i;
        krb krbVar;
        int i2;
        n17 n17Var;
        h77 h77Var;
        try {
            switch (message.what) {
                case 1:
                    boolean z = message.arg1 != 0;
                    int i3 = message.arg2;
                    this.c0.a(1);
                    A0(this.T.c(this.b0.e, z), i3 >> 4, i3 & 15, z);
                    break;
                case 2:
                    h();
                    break;
                case 3:
                    W((oa4) message.obj);
                    break;
                case 4:
                    h0((rp8) message.obj);
                    break;
                case 5:
                    this.V = (c9a) message.obj;
                    break;
                case 6:
                    v0(false, true);
                    break;
                case 7:
                    K((rt2) message.obj);
                    return true;
                case 8:
                    v((m17) message.obj);
                    break;
                case 9:
                    r((m17) message.obj);
                    break;
                case 10:
                    this.d.i((j0f) message.obj);
                    N();
                    break;
                case 11:
                    j0(message.arg1);
                    break;
                case 12:
                    m0(message.arg1 != 0);
                    break;
                case 13:
                    d0(message.arg1 != 0, (rt2) message.obj);
                    break;
                case 14:
                    Y((qq8) message.obj);
                    break;
                case 15:
                    Z((qq8) message.obj);
                    break;
                case 16:
                    rp8 rp8Var = (rp8) message.obj;
                    w(rp8Var, rp8Var.a, true, false);
                    break;
                case 17:
                    f0((ka4) message.obj);
                    break;
                case 18:
                    b((ka4) message.obj, message.arg1);
                    break;
                case 19:
                    I((la4) message.obj);
                    break;
                case 20:
                    M(message.arg1, message.arg2, (xta) message.obj);
                    break;
                case 21:
                    n0((xta) message.obj);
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
                    i0((q94) message.obj);
                    break;
                case 29:
                    J();
                    break;
                case ex7.S /* 30 */:
                    Pair pair = (Pair) message.obj;
                    q0(pair.first, (rt2) pair.second);
                    break;
                case 31:
                    b0((n10) message.obj, message.arg1 != 0);
                    break;
                case 32:
                    r0(((Float) message.obj).floatValue());
                    break;
                case 33:
                    o(message.arg1);
                    break;
                case 34:
                    q();
                    break;
                case 35:
                    p0((gef) message.obj);
                    break;
                case 36:
                    k0(((Boolean) message.obj).booleanValue());
                    break;
                case 37:
                    this.Y = false;
                    oa4 oa4Var = this.Z;
                    if (oa4Var != null) {
                        W(oa4Var);
                        this.Z = null;
                        break;
                    }
                    break;
                case 38:
                    l0((e5a) message.obj);
                    break;
                case 39:
                    e0((ia4) message.obj);
                    break;
                case 40:
                    c0(message.arg1);
                    break;
                default:
                    return false;
            }
        } catch (RuntimeException e) {
            o94 o94Var = new o94(2, e, ((e instanceof IllegalStateException) || (e instanceof IllegalArgumentException)) ? 1004 : 1000);
            tgg.e("ExoPlayerImplInternal", "Playback error", o94Var);
            v0(true, false);
            this.b0 = this.b0.f(o94Var);
        } catch (jj0 e2) {
            s(e2, 1002);
        } catch (l93 e3) {
            s(e3, e3.a);
        } catch (IOException e4) {
            s(e4, 2000);
        } catch (o94 e5) {
            e = e5;
            byte b = e.d;
            p17 p17Var = this.K;
            if (b == 1 && e.r == null) {
                ok9 ok9Var = this.a[e.f];
                n17 n17Var2 = p17Var.i;
                while (true) {
                    if (n17Var2 == null) {
                        n17Var2 = p17Var.d();
                        break;
                    }
                    if (ok9Var.i(n17Var2)) {
                        break;
                    }
                    n17Var2 = n17Var2.m;
                }
                if (n17Var2 != null) {
                    e = e.a(n17Var2.g.a);
                }
            }
            int i4 = e.f;
            byte b2 = e.d;
            krb krbVar2 = this.h;
            if (b2 == 1 && (h77Var = e.r) != null && A(i4, h77Var)) {
                this.y0 = true;
                f();
                n17 k = p17Var.k(i4);
                n17 n17Var3 = p17Var.i;
                if (n17Var3 != k) {
                    while (n17Var3 != null) {
                        n17 n17Var4 = n17Var3.m;
                        if (n17Var4 == k) {
                            break;
                        }
                        n17Var3 = n17Var4;
                    }
                }
                p17Var.s(n17Var3);
                if (this.b0.e != 4) {
                    C();
                    krbVar2.j(2);
                }
            } else {
                o94 o94Var2 = this.u0;
                if (o94Var2 != null) {
                    o94Var2.addSuppressed(e);
                    e = this.u0;
                }
                if (e.d != 1 || p17Var.i == p17Var.f()) {
                    krbVar = krbVar2;
                } else {
                    n17 n17Var5 = p17Var.i;
                    while (true) {
                        if (n17Var5 == null) {
                            n17Var5 = p17Var.d();
                            break;
                        }
                        if (n17Var5.g.a.equals(e.r)) {
                            break;
                        }
                        n17Var5 = n17Var5.m;
                    }
                    while (true) {
                        n17Var = p17Var.i;
                        if (n17Var == n17Var5) {
                            break;
                        }
                        p17Var.a();
                    }
                    wyh.k(n17Var);
                    E(message.what);
                    o17 o17Var = n17Var.g;
                    h77 h77Var2 = o17Var.a;
                    long j = o17Var.b;
                    krbVar = krbVar2;
                    this.b0 = x(h77Var2, j, o17Var.d, j, true, 0);
                }
                if (e.s && (this.u0 == null || (i2 = e.a) == 5004 || i2 == 5003)) {
                    tgg.h("ExoPlayerImplInternal", "Recoverable renderer error", e);
                    if (this.u0 == null) {
                        this.u0 = e;
                    }
                    jrb c = krbVar.c(25, e);
                    Handler handler = krbVar.a;
                    Message message2 = c.a;
                    message2.getClass();
                    handler.sendMessageAtFrontOfQueue(message2);
                    c.a();
                } else {
                    tgg.e("ExoPlayerImplInternal", "Playback error", e);
                    v0(true, false);
                    this.b0 = this.b0.f(e);
                }
            }
        } catch (u88 e6) {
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
        } catch (yu3 e7) {
            s(e7, e7.a);
        }
        E(message.what);
        return true;
    }

    public final void i(n17 n17Var, int i, boolean z, long j) {
        ok9 ok9Var = this.a[i];
        boolean j2 = ok9Var.j();
        ui0 ui0Var = ok9Var.a;
        if (j2) {
            return;
        }
        boolean z2 = n17Var == this.K.i;
        fs6 fs6Var = n17Var.o;
        nk9 nk9Var = ((nk9[]) fs6Var.c)[i];
        sa4 sa4Var = ((sa4[]) fs6Var.d)[i];
        boolean z3 = s0() && this.b0.e == 3;
        boolean z4 = !z && z3;
        this.o0++;
        y2a y2aVar = n17Var.c[i];
        long j3 = n17Var.p;
        h77 h77Var = n17Var.g.a;
        ui0 ui0Var2 = ok9Var.c;
        int length = sa4Var != null ? sa4Var.length() : 0;
        et4[] et4VarArr = new et4[length];
        for (int i2 = 0; i2 < length; i2++) {
            sa4Var.getClass();
            et4VarArr[i2] = sa4Var.i(i2);
        }
        byte b = ok9Var.d;
        xe3 xe3Var = this.y;
        if (b == 0 || b == 2 || b == 5) {
            ok9Var.e = true;
            wyh.q(ui0Var.n == 0);
            ui0Var.d = nk9Var;
            ui0Var.K = h77Var;
            ui0Var.n = (byte) 1;
            ui0Var.q(z4, z2);
            ui0Var.C(et4VarArr, y2aVar, j, j3, h77Var);
            ui0Var.D(j, z4, true);
            xe3Var.f(ui0Var);
        } else {
            ok9Var.f = true;
            ui0Var2.getClass();
            wyh.q(ui0Var2.n == 0);
            ui0Var2.d = nk9Var;
            ui0Var2.K = h77Var;
            ui0Var2.n = (byte) 1;
            ui0Var2.q(z4, z2);
            ui0Var2.C(et4VarArr, y2aVar, j, j3, h77Var);
            ui0Var2.D(j, z4, true);
            xe3Var.f(ui0Var2);
        }
        ja4 ja4Var = new ja4(this);
        ui0 d = ok9Var.d(n17Var);
        d.getClass();
        d.d(11, ja4Var);
        if (z3 && z2) {
            ok9Var.p();
        }
    }

    public final void i0(q94 q94Var) {
        this.w0 = q94Var;
        dqe dqeVar = this.b0.a;
        p17 p17Var = this.K;
        p17Var.getClass();
        q94Var.getClass();
        if (p17Var.q.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < p17Var.q.size(); i++) {
            ((n17) p17Var.q.get(i)).i();
        }
        p17Var.q = arrayList;
        p17Var.m = null;
        p17Var.p();
    }

    public final void j(long j, boolean[] zArr) {
        ok9[] ok9VarArr;
        pa4 pa4Var;
        long j2;
        wyh.q(!z());
        n17 d = this.K.d();
        fs6 fs6Var = d.o;
        int i = 0;
        while (true) {
            ok9VarArr = this.a;
            if (i >= ok9VarArr.length) {
                break;
            }
            if (!fs6Var.s(i)) {
                ok9VarArr[i].n();
            }
            i++;
        }
        int i2 = 0;
        while (i2 < ok9VarArr.length) {
            if (!fs6Var.s(i2) || ok9VarArr[i2].i(d)) {
                pa4Var = this;
                j2 = j;
            } else {
                pa4Var = this;
                j2 = j;
                pa4Var.i(d, i2, zArr[i2], j2);
            }
            i2++;
            this = pa4Var;
            j = j2;
        }
    }

    public final void j0(int i) {
        this.j0 = i;
        dqe dqeVar = this.b0.a;
        p17 p17Var = this.K;
        p17Var.g = i;
        int w = p17Var.w(dqeVar);
        if ((w & 1) != 0) {
            V(true);
        } else if ((w & 2) != 0) {
            f();
        }
        t(false);
    }

    public final long k(dqe dqeVar, Object obj, long j) {
        aqe aqeVar = this.w;
        int i = dqeVar.g(obj, aqeVar).c;
        cqe cqeVar = this.s;
        dqeVar.n(i, cqeVar);
        if (cqeVar.e != -9223372036854775807L && cqeVar.a() && cqeVar.h) {
            return lbf.X(lbf.G(cqeVar.f) - cqeVar.e) - (j + aqeVar.e);
        }
        return -9223372036854775807L;
    }

    public final void k0(boolean z) {
        if (!z) {
            oa4 oa4Var = this.Z;
            krb krbVar = this.h;
            if (oa4Var != null && this.Y && !krbVar.a.hasMessages(37)) {
                this.a0++;
            }
            int i = this.a0;
            if (i > 0) {
                this.R.f(new l23((Object) this, i, (byte) 8));
            }
            this.a0 = 0;
            this.Y = false;
            krbVar.i(37);
            oa4 oa4Var2 = this.Z;
            if (oa4Var2 != null) {
                W(oa4Var2);
                this.Z = null;
                this.Y = false;
            }
        }
        this.X = z;
        c();
    }

    public final Pair l(dqe dqeVar) {
        long j = 0;
        if (dqeVar.p()) {
            return Pair.create(qp8.u, 0L);
        }
        int a = dqeVar.a(this.k0);
        Pair i = dqeVar.i(this.s, this.w, a, -9223372036854775807L);
        h77 u = this.K.u(this.b0, dqeVar, i.first, 0L, true, false);
        long longValue = ((Long) i.second).longValue();
        if (u.c()) {
            Object obj = u.a;
            aqe aqeVar = this.w;
            dqeVar.g(obj, aqeVar);
            if (u.c == aqeVar.e(u.b)) {
                fa faVar = fa.c;
            }
        } else {
            j = longValue;
        }
        return Pair.create(u, Long.valueOf(j));
    }

    public final void l0(e5a e5aVar) {
        this.W = e5aVar;
        c();
    }

    public final long m(n17 n17Var, int i) {
        if (n17Var == null) {
            return 0L;
        }
        if (n17Var.e) {
            ok9[] ok9VarArr = this.a;
            if (ok9VarArr[i].i(n17Var)) {
                ui0 d = ok9VarArr[i].d(n17Var);
                Objects.requireNonNull(d);
                return d.y;
            }
        }
        return n17Var.p;
    }

    public final void m0(boolean z) {
        this.k0 = z;
        dqe dqeVar = this.b0.a;
        p17 p17Var = this.K;
        p17Var.h = z;
        int w = p17Var.w(dqeVar);
        if ((w & 1) != 0) {
            V(true);
        } else if ((w & 2) != 0) {
            f();
        }
        t(false);
    }

    public final long n(long j) {
        n17 n17Var = this.K.l;
        if (n17Var == null) {
            return 0L;
        }
        return Math.max(0L, j - (this.q0 - n17Var.p));
    }

    public final void n0(xta xtaVar) {
        this.c0.a(1);
        u77 u77Var = this.L;
        int size = u77Var.c.size();
        if (xtaVar.c() != size) {
            xtaVar = xtaVar.a().b(0, size);
        }
        u77Var.k = xtaVar;
        u(u77Var.b(), false);
    }

    public final void o(int i) {
        qp8 qp8Var = this.b0;
        A0(i, qp8Var.n, qp8Var.m, qp8Var.l);
    }

    public final void o0(int i) {
        qp8 qp8Var = this.b0;
        if (qp8Var.e != i) {
            if (i != 2) {
                this.v0 = -9223372036854775807L;
            }
            if (i != 3 && qp8Var.p) {
                qp8Var = qp8Var.i(false);
                this.b0 = qp8Var;
            }
            this.b0 = qp8Var.h(i);
        }
    }

    @Override // hia
    public final void p(iia iiaVar) {
        this.h.c(9, (m17) iiaVar).b();
    }

    public final void p0(gef gefVar) {
        for (ok9 ok9Var : this.a) {
            ui0 ui0Var = ok9Var.a;
            byte b = ui0Var.b;
            if (b == 2 || b == 4) {
                ui0Var.d(7, gefVar);
                ui0 ui0Var2 = ok9Var.c;
                if (ui0Var2 != null) {
                    ui0Var2.d(7, gefVar);
                }
            }
        }
    }

    public final void q() {
        r0(this.z0);
    }

    public final void q0(Object obj, rt2 rt2Var) {
        for (ok9 ok9Var : this.a) {
            ui0 ui0Var = ok9Var.a;
            if (ui0Var.b == 2) {
                byte b = ok9Var.d;
                if (b == 5 || b == 3 || b == 1) {
                    ui0 ui0Var2 = ok9Var.c;
                    ui0Var2.getClass();
                    ui0Var2.d(1, obj);
                } else {
                    ui0Var.d(1, obj);
                }
            }
        }
        int i = this.b0.e;
        if (i == 3 || i == 2) {
            this.h.j(2);
        }
        if (rt2Var != null) {
            rt2Var.e();
        }
    }

    public final void r(m17 m17Var) {
        p17 p17Var = this.K;
        n17 n17Var = p17Var.l;
        if (n17Var != null && n17Var.a == m17Var) {
            p17Var.r(this.q0);
            C();
            return;
        }
        n17 n17Var2 = p17Var.m;
        if (n17Var2 == null || n17Var2.a != m17Var) {
            return;
        }
        D();
    }

    public final void r0(float f) {
        this.z0 = f;
        float f2 = f * this.T.g;
        for (ok9 ok9Var : this.a) {
            ui0 ui0Var = ok9Var.a;
            if (ui0Var.b == 1) {
                ui0Var.d(2, Float.valueOf(f2));
                ui0 ui0Var2 = ok9Var.c;
                if (ui0Var2 != null) {
                    ui0Var2.d(2, Float.valueOf(f2));
                }
            }
        }
    }

    public final void s(IOException iOException, int i) {
        o94 o94Var = new o94(0, iOException, i);
        n17 n17Var = this.K.i;
        if (n17Var != null) {
            o94Var = o94Var.a(n17Var.g.a);
        }
        tgg.e("ExoPlayerImplInternal", "Playback error", o94Var);
        v0(false, false);
        this.b0 = this.b0.f(o94Var);
    }

    public final boolean s0() {
        qp8 qp8Var = this.b0;
        return qp8Var.l && qp8Var.n == 0;
    }

    public final void t(boolean z) {
        n17 n17Var = this.K.l;
        h77 h77Var = n17Var == null ? this.b0.b : n17Var.g.a;
        boolean equals = this.b0.k.equals(h77Var);
        if (!equals) {
            this.b0 = this.b0.c(h77Var);
        }
        qp8 qp8Var = this.b0;
        qp8Var.q = n17Var == null ? qp8Var.s : n17Var.d();
        qp8 qp8Var2 = this.b0;
        qp8Var2.r = n(qp8Var2.q);
        if ((!equals || z) && n17Var != null && n17Var.e) {
            y0(n17Var.g.a, n17Var.o);
        }
    }

    public final boolean t0(dqe dqeVar, h77 h77Var) {
        if (h77Var.c() || dqeVar.p()) {
            return false;
        }
        int i = dqeVar.g(h77Var.a, this.w).c;
        cqe cqeVar = this.s;
        dqeVar.n(i, cqeVar);
        return cqeVar.a() && cqeVar.h && cqeVar.e != -9223372036854775807L;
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
    public final void u(dqe dqeVar, boolean z) {
        p17 p17Var;
        boolean z2;
        h77 h77Var;
        long j;
        dqe dqeVar2;
        cqe cqeVar;
        long j2;
        int i;
        long j3;
        int i2;
        boolean z3;
        boolean z4;
        boolean z5;
        int i3;
        boolean z6;
        qp8 qp8Var;
        aqe aqeVar;
        boolean z7;
        p17 p17Var2;
        long j4;
        dqe dqeVar3;
        long j5;
        long j6;
        int i4;
        dqe dqeVar4;
        na4 na4Var;
        int i5;
        long longValue;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        dqe dqeVar5;
        h77 h77Var2;
        ok9[] ok9VarArr;
        p17 p17Var3;
        boolean z12;
        long j7;
        long j8;
        qp8 qp8Var2 = this.b0;
        oa4 oa4Var = this.p0;
        p17 p17Var4 = this.K;
        int i6 = this.j0;
        boolean z13 = this.k0;
        cqe cqeVar2 = this.s;
        aqe aqeVar2 = this.w;
        boolean z14 = this.U;
        if (dqeVar.p()) {
            h77 h77Var3 = qp8.u;
            boolean z15 = (h77Var3.equals(qp8Var2.b) && qp8Var2.s == 0) ? false : true;
            dqeVar3 = dqeVar;
            na4Var = new na4(h77Var3, 0L, -9223372036854775807L, false, true, false, z15, z15 && z && !qp8Var2.a.p() && !qp8Var2.a.g(qp8Var2.b.a, aqeVar2).f, 4);
        } else {
            h77 h77Var4 = qp8Var2.b;
            Object obj = h77Var4.a;
            dqe dqeVar6 = qp8Var2.a;
            if (dqeVar6.p() || dqeVar6.g(h77Var4.a, aqeVar2).f) {
                p17Var = p17Var4;
                z2 = true;
            } else {
                p17Var = p17Var4;
                z2 = false;
            }
            long j9 = (qp8Var2.b.c() || z2) ? qp8Var2.c : qp8Var2.s;
            if (oa4Var != null) {
                h77Var = h77Var4;
                j = 1;
                dqeVar2 = dqeVar;
                Pair S = S(dqeVar2, oa4Var, true, i6, z13, cqeVar2, aqeVar2);
                if (S == null) {
                    i = dqeVar2.a(z13);
                    longValue = j9;
                    z11 = true;
                    z10 = false;
                    z9 = false;
                } else {
                    long j10 = oa4Var.c;
                    Object obj2 = S.first;
                    if (j10 == -9223372036854775807L) {
                        i = dqeVar2.g(obj2, aqeVar2).c;
                        longValue = j9;
                        z8 = false;
                    } else {
                        longValue = ((Long) S.second).longValue();
                        obj = obj2;
                        i = -1;
                        z8 = true;
                    }
                    z9 = qp8Var2.e == 4;
                    z10 = z8;
                    z11 = false;
                }
                z4 = z11;
                z5 = z10;
                z3 = z9;
                i2 = -1;
                long j11 = longValue;
                cqeVar = cqeVar2;
                j2 = j11;
            } else {
                h77Var = h77Var4;
                j = 1;
                dqeVar2 = dqeVar;
                if (qp8Var2.a.p()) {
                    i = dqeVar2.a(z13);
                    cqeVar = cqeVar2;
                } else if (dqeVar2.b(obj) == -1) {
                    int T = T(cqeVar2, aqeVar2, i6, z13, obj, qp8Var2.a, dqeVar2);
                    cqeVar = cqeVar2;
                    dqeVar2 = dqeVar2;
                    aqeVar2 = aqeVar2;
                    if (T == -1) {
                        i3 = dqeVar2.a(z13);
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
                    cqeVar = cqeVar2;
                    if (j9 == -9223372036854775807L) {
                        int i7 = dqeVar2.g(obj, aqeVar2).c;
                        obj = obj;
                        i = i7;
                    } else if (z2) {
                        qp8Var2.a.g(h77Var.a, aqeVar2);
                        if (qp8Var2.a.m(aqeVar2.c, cqeVar, 0L).m == qp8Var2.a.b(h77Var.a)) {
                            Pair i8 = dqeVar2.i(cqeVar, aqeVar2, dqeVar2.g(obj, aqeVar2).c, j9 + aqeVar2.e);
                            obj = i8.first;
                            j3 = ((Long) i8.second).longValue();
                        } else if (dqeVar2.g(obj, aqeVar2).d != -9223372036854775807L) {
                            j3 = lbf.k(j9, 0L, aqeVar2.d - 1);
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
                Pair i9 = dqeVar2.i(cqeVar, aqeVar2, i, -9223372036854775807L);
                obj = i9.first;
                j2 = ((Long) i9.second).longValue();
                qp8Var = qp8Var2;
                aqeVar = aqeVar2;
                z7 = z14;
                p17Var2 = p17Var;
                j4 = -9223372036854775807L;
            } else {
                qp8Var = qp8Var2;
                aqeVar = aqeVar2;
                z7 = z14;
                p17Var2 = p17Var;
                j4 = j2;
            }
            Object obj3 = obj;
            h77 u = p17Var2.u(qp8Var, dqeVar, obj3, j2, z7, z2);
            qp8 qp8Var3 = qp8Var;
            dqeVar3 = dqeVar;
            int i10 = u.e;
            boolean z16 = i10 == i2 || ((i5 = h77Var.e) != i2 && i10 >= i5);
            boolean equals = h77Var.a.equals(obj3);
            boolean z17 = equals && !h77Var.c() && !u.c() && z16;
            if (!z2 && j9 == j4) {
                Object obj4 = h77Var.a;
                int i11 = h77Var.b;
                if (obj4.equals(u.a)) {
                    dqeVar3.g(u.a, aqeVar);
                    if (h77Var.c()) {
                        aqeVar.g(i11);
                    }
                    if (u.c()) {
                        aqeVar.g(u.b);
                    }
                }
            }
            if (z17) {
                u = h77Var;
            }
            if (!u.c()) {
                if (equals && h77Var.c()) {
                    dqeVar3.g(obj3, aqeVar).getClass();
                    da a = fa.c.a(h77Var.b);
                    a.getClass();
                    long j12 = qp8Var3.c;
                    if (j12 == -9223372036854775807L || 0 > j12) {
                        int i12 = a.a;
                        int i13 = h77Var.c;
                        if (i12 > i13 && a.d[i13] == 2) {
                            long j13 = dqeVar3.g(obj3, aqeVar).d;
                            j5 = j13 != -9223372036854775807L ? Math.min(j13 - j, j2) : j2;
                            j6 = j5;
                        }
                    }
                }
                j5 = j2;
                j6 = j4;
            } else if (u.equals(h77Var)) {
                j6 = j4;
                j5 = qp8Var3.s;
            } else {
                dqeVar3.g(u.a, aqeVar);
                if (u.c == aqeVar.e(u.b)) {
                    fa faVar = fa.c;
                }
                j6 = j4;
                j5 = 0;
            }
            boolean z18 = (u.equals(qp8Var3.b) && j5 == qp8Var3.s) ? false : true;
            int i14 = dqeVar3.b(qp8Var3.b.a) == -1 ? 4 : 3;
            Object obj5 = u.a;
            Object obj6 = qp8Var3.b.a;
            boolean equals2 = obj5.equals(obj6);
            dqe dqeVar7 = obj6;
            if (equals2) {
                dqeVar7 = obj6;
                if (u.b != -1) {
                    dqeVar3.g(u.a, aqeVar).getClass();
                    da a2 = fa.c.a(u.b);
                    int i15 = u.c;
                    int[] iArr = a2.d;
                    if (i15 < iArr.length) {
                        int i16 = iArr[i15];
                        dqeVar7 = i15;
                    }
                    i4 = 0;
                    dqeVar4 = i15;
                    na4Var = new na4(u, j5, j6, z3, z4, z5, z18, (z18 || !z || qp8Var3.a.p() || qp8Var3.a.g(qp8Var3.b.a, aqeVar).f) ? false : true, i4);
                }
            }
            i4 = i14;
            dqeVar4 = dqeVar7;
            na4Var = new na4(u, j5, j6, z3, z4, z5, z18, (z18 || !z || qp8Var3.a.p() || qp8Var3.a.g(qp8Var3.b.a, aqeVar).f) ? false : true, i4);
        }
        h77 h77Var5 = na4Var.a;
        long j14 = na4Var.b;
        try {
            if (na4Var.e) {
                if (this.b0.e != 1) {
                    o0(4);
                }
                O(false, false, false, true);
            }
            ok9[] ok9VarArr2 = this.a;
            int length = ok9VarArr2.length;
            int i17 = 0;
            dqe dqeVar8 = dqeVar4;
            while (i17 < length) {
                ok9 ok9Var = ok9VarArr2[i17];
                ui0 ui0Var = ok9Var.a;
                boolean equals3 = ui0Var.J.equals(dqeVar3);
                if (equals3 == 0) {
                    ui0Var.J = dqeVar3;
                    ui0Var.J();
                    ui0Var.z();
                }
                ui0 ui0Var2 = ok9Var.c;
                if (ui0Var2 != null && !ui0Var2.J.equals(dqeVar3)) {
                    ui0Var2.J = dqeVar3;
                    ui0Var2.J();
                    ui0Var2.z();
                }
                i17++;
                dqeVar8 = equals3;
            }
            try {
                if (na4Var.g) {
                    dqe dqeVar9 = dqeVar3;
                    if (!dqeVar9.p()) {
                        try {
                            for (n17 n17Var = this.K.i; n17Var != null; n17Var = n17Var.m) {
                                if (n17Var.g.a.equals(h77Var5)) {
                                    n17Var.g = this.K.l(dqeVar9, n17Var.g);
                                }
                            }
                            h77Var2 = h77Var5;
                            try {
                                j14 = X(h77Var2, j14, z(), na4Var.d);
                                qp8 qp8Var4 = this.b0;
                                h77 h77Var6 = h77Var2;
                                C0(dqeVar, h77Var6, qp8Var4.a, qp8Var4.b, !na4Var.f ? j14 : -9223372036854775807L, false);
                                if (!na4Var.g || na4Var.c != this.b0.c) {
                                    long j15 = na4Var.c;
                                    z12 = na4Var.h;
                                    if (z12) {
                                        j7 = this.b0.d;
                                        j8 = j14;
                                    } else {
                                        j8 = j14;
                                        j7 = j8;
                                    }
                                    this.b0 = x(h77Var6, j8, j15, j7, z12, na4Var.i);
                                }
                                P();
                                R(dqeVar, this.b0.a);
                                this.b0 = this.b0.j(dqeVar);
                                if (!dqeVar.p()) {
                                    this.p0 = null;
                                }
                                t(false);
                                this.h.j(2);
                            } catch (Throwable th) {
                                th = th;
                                j14 = j14;
                                dqeVar5 = dqeVar9;
                                qp8 qp8Var5 = this.b0;
                                dqe dqeVar10 = qp8Var5.a;
                                h77 h77Var7 = qp8Var5.b;
                                h77 h77Var8 = h77Var2;
                                C0(dqeVar5, h77Var8, dqeVar10, h77Var7, !na4Var.f ? j14 : -9223372036854775807L, false);
                                if (!na4Var.g) {
                                }
                                long j16 = na4Var.c;
                                boolean z19 = na4Var.h;
                                this.b0 = x(h77Var8, j14, j16, !z19 ? j14 : this.b0.d, z19, na4Var.i);
                                P();
                                R(dqeVar5, this.b0.a);
                                this.b0 = this.b0.j(dqeVar5);
                                if (!dqeVar5.p()) {
                                }
                                t(false);
                                this.h.j(2);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            h77Var2 = h77Var5;
                        }
                    }
                } else {
                    try {
                        long[] jArr = new long[this.a.length];
                        int i18 = 0;
                        while (true) {
                            ok9VarArr = this.a;
                            if (i18 >= ok9VarArr.length) {
                                break;
                            }
                            jArr[i18] = m(this.K.j[i18], i18);
                            i18++;
                        }
                        long[] jArr2 = new long[ok9VarArr.length];
                        int i19 = 0;
                        while (true) {
                            int length2 = this.a.length;
                            p17Var3 = this.K;
                            if (i19 >= length2) {
                                break;
                            }
                            jArr2[i19] = m(p17Var3.k[i19], i19);
                            i19++;
                        }
                        int x = p17Var3.x(dqeVar3, this.q0, jArr, jArr2);
                        if ((x & 1) != 0) {
                            V(false);
                        } else if ((x & 2) != 0) {
                            f();
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        dqeVar8 = dqeVar3;
                        dqeVar5 = dqeVar8;
                        h77Var2 = h77Var5;
                        qp8 qp8Var52 = this.b0;
                        dqe dqeVar102 = qp8Var52.a;
                        h77 h77Var72 = qp8Var52.b;
                        h77 h77Var82 = h77Var2;
                        C0(dqeVar5, h77Var82, dqeVar102, h77Var72, !na4Var.f ? j14 : -9223372036854775807L, false);
                        if (!na4Var.g || na4Var.c != this.b0.c) {
                            long j162 = na4Var.c;
                            boolean z192 = na4Var.h;
                            this.b0 = x(h77Var82, j14, j162, !z192 ? j14 : this.b0.d, z192, na4Var.i);
                        }
                        P();
                        R(dqeVar5, this.b0.a);
                        this.b0 = this.b0.j(dqeVar5);
                        if (!dqeVar5.p()) {
                            this.p0 = null;
                        }
                        t(false);
                        this.h.j(2);
                        throw th;
                    }
                }
                h77Var2 = h77Var5;
                qp8 qp8Var42 = this.b0;
                h77 h77Var62 = h77Var2;
                C0(dqeVar, h77Var62, qp8Var42.a, qp8Var42.b, !na4Var.f ? j14 : -9223372036854775807L, false);
                if (!na4Var.g) {
                }
                long j152 = na4Var.c;
                z12 = na4Var.h;
                if (z12) {
                }
                this.b0 = x(h77Var62, j8, j152, j7, z12, na4Var.i);
                P();
                R(dqeVar, this.b0.a);
                this.b0 = this.b0.j(dqeVar);
                if (!dqeVar.p()) {
                }
                t(false);
                this.h.j(2);
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Throwable th5) {
            th = th5;
            dqeVar5 = dqeVar3;
        }
    }

    public final void u0() {
        n17 n17Var = this.K.i;
        if (n17Var == null) {
            return;
        }
        fs6 fs6Var = n17Var.o;
        int i = 0;
        while (true) {
            ok9[] ok9VarArr = this.a;
            if (i >= ok9VarArr.length) {
                return;
            }
            if (fs6Var.s(i)) {
                ok9VarArr[i].p();
            }
            i++;
        }
    }

    public final void v(m17 m17Var) {
        n17 n17Var;
        pa4 pa4Var;
        p17 p17Var = this.K;
        n17 n17Var2 = p17Var.l;
        xe3 xe3Var = this.y;
        if (n17Var2 == null || n17Var2.a != m17Var) {
            int i = 0;
            while (true) {
                if (i >= p17Var.q.size()) {
                    n17Var = null;
                    break;
                }
                n17Var = (n17) p17Var.q.get(i);
                if (n17Var.a == m17Var) {
                    break;
                } else {
                    i++;
                }
            }
            if (n17Var != null) {
                wyh.q(!n17Var.e);
                float f = xe3Var.j().a;
                qp8 qp8Var = this.b0;
                n17Var.f(f, qp8Var.a, qp8Var.l);
                n17 n17Var3 = p17Var.m;
                if (n17Var3 == null || n17Var3.a != m17Var) {
                    return;
                }
                D();
                return;
            }
            return;
        }
        n17Var2.getClass();
        if (!n17Var2.e) {
            float f2 = xe3Var.j().a;
            qp8 qp8Var2 = this.b0;
            n17Var2.f(f2, qp8Var2.a, qp8Var2.l);
        }
        y0(n17Var2.g.a, n17Var2.o);
        if (n17Var2 == p17Var.i) {
            Q(n17Var2.g.b, true);
            wyh.q(!z());
            j(p17Var.d().e(), new boolean[this.a.length]);
            a0(n17Var2);
            qp8 qp8Var3 = this.b0;
            h77 h77Var = qp8Var3.b;
            long j = n17Var2.g.b;
            pa4Var = this;
            pa4Var.b0 = x(h77Var, j, qp8Var3.c, j, false, 5);
        } else {
            pa4Var = this;
        }
        pa4Var.C();
    }

    public final void v0(boolean z, boolean z2) {
        O(z || !this.l0, false, true, false);
        this.c0.a(z2 ? 1 : 0);
        we3 we3Var = this.f;
        ConcurrentHashMap concurrentHashMap = we3Var.p;
        mq8 mq8Var = this.O;
        ve3 ve3Var = (ve3) concurrentHashMap.get(mq8Var);
        if (ve3Var != null) {
            int i = ve3Var.a - 1;
            ve3Var.a = i;
            if (i == 0) {
                concurrentHashMap.remove(mq8Var);
                we3Var.d();
            }
        }
        this.T.c(1, this.b0.l);
        o0(1);
    }

    public final void w(rp8 rp8Var, float f, boolean z, boolean z2) {
        int i;
        if (z) {
            if (z2) {
                this.c0.a(1);
            }
            this.b0 = this.b0.g(rp8Var);
        }
        float f2 = rp8Var.a;
        n17 n17Var = this.K.i;
        while (true) {
            i = 0;
            if (n17Var == null) {
                break;
            }
            sa4[] sa4VarArr = (sa4[]) n17Var.o.d;
            int length = sa4VarArr.length;
            while (i < length) {
                sa4 sa4Var = sa4VarArr[i];
                if (sa4Var != null) {
                    sa4Var.q(f2);
                }
                i++;
            }
            n17Var = n17Var.m;
        }
        ok9[] ok9VarArr = this.a;
        int length2 = ok9VarArr.length;
        while (i < length2) {
            ok9 ok9Var = ok9VarArr[i];
            float f3 = rp8Var.a;
            ok9Var.a.E(f, f3);
            ui0 ui0Var = ok9Var.c;
            if (ui0Var != null) {
                ui0Var.E(f, f3);
            }
            i++;
        }
    }

    public final void w0() {
        xe3 xe3Var = this.y;
        xe3Var.b = false;
        sg2 sg2Var = (sg2) xe3Var.c;
        if (sg2Var.c) {
            sg2Var.a(sg2Var.o());
            sg2Var.c = false;
        }
        for (ok9 ok9Var : this.a) {
            ui0 ui0Var = ok9Var.c;
            ui0 ui0Var2 = ok9Var.a;
            if (ok9.k(ui0Var2)) {
                ok9.b(ui0Var2);
            }
            if (ui0Var != null && ui0Var.n != 0) {
                ok9.b(ui0Var);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final qp8 x(h77 h77Var, long j, long j2, long j3, boolean z, int i) {
        gj9 gj9Var;
        n17 n17Var;
        boolean z2;
        this.t0 = (!this.t0 && j == this.b0.s && h77Var.equals(this.b0.b)) ? false : true;
        P();
        qp8 qp8Var = this.b0;
        b0f b0fVar = qp8Var.h;
        fs6 fs6Var = qp8Var.i;
        List list = qp8Var.j;
        if (this.L.l) {
            n17 n17Var2 = this.K.i;
            if (n17Var2 == null) {
                b0fVar = b0f.d;
                fs6Var = this.e;
            } else {
                b0fVar = n17Var2.n;
                fs6Var = n17Var2.o;
            }
            sa4[] sa4VarArr = (sa4[]) fs6Var.d;
            dv5 dv5Var = new dv5(4);
            boolean z3 = false;
            for (sa4 sa4Var : sa4VarArr) {
                if (sa4Var != null) {
                    on7 on7Var = sa4Var.i(0).m;
                    if (on7Var == null) {
                        dv5Var.c(new on7(new mn7[0]));
                    } else {
                        dv5Var.c(on7Var);
                        z3 = true;
                    }
                }
            }
            if (z3) {
                gj9Var = dv5Var.g();
            } else {
                yr4 yr4Var = fv5.b;
                gj9Var = gj9.e;
            }
            list = gj9Var;
            if (n17Var2 != null) {
                o17 o17Var = n17Var2.g;
                if (o17Var.d != j2) {
                    n17Var2.g = o17Var.a(j2);
                }
            }
            ok9[] ok9VarArr = this.a;
            if (!z() && (n17Var = this.K.i) != null) {
                fs6 fs6Var2 = n17Var.o;
                int i2 = 0;
                boolean z4 = false;
                while (true) {
                    if (i2 >= ok9VarArr.length) {
                        z2 = true;
                        break;
                    }
                    if (fs6Var2.s(i2)) {
                        if (ok9VarArr[i2].a.b != 1) {
                            z2 = false;
                            break;
                        }
                        if (((nk9[]) fs6Var2.c)[i2].a != 0) {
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
        } else if (!h77Var.equals(qp8Var.b)) {
            b0fVar = b0f.d;
            fs6Var = this.e;
            yr4 yr4Var2 = fv5.b;
            list = gj9.e;
        }
        fs6 fs6Var3 = fs6Var;
        List list2 = list;
        b0f b0fVar2 = b0fVar;
        if (z) {
            ma4 ma4Var = this.c0;
            if (!ma4Var.d || ma4Var.e == 5) {
                ma4Var.a = true;
                ma4Var.d = true;
                ma4Var.e = i;
            } else {
                wyh.f(i == 5);
            }
        }
        qp8 qp8Var2 = this.b0;
        return qp8Var2.d(h77Var, j, j2, j3, n(qp8Var2.q), b0fVar2, fs6Var3, list2);
    }

    public final void x0() {
        n17 n17Var = this.K.l;
        boolean z = this.i0 || (n17Var != null && n17Var.a.f());
        qp8 qp8Var = this.b0;
        if (z != qp8Var.g) {
            this.b0 = qp8Var.b(z);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c1 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y0(h77 h77Var, fs6 fs6Var) {
        boolean z;
        int length;
        int i;
        n17 n17Var = this.K.l;
        n17Var.getClass();
        n(n17Var.d());
        if (t0(this.b0.a, n17Var.g.a)) {
            long j = this.M.h;
        }
        dqe dqeVar = this.b0.a;
        float f = this.y.j().a;
        boolean z2 = this.b0.l;
        sa4[] sa4VarArr = (sa4[]) fs6Var.d;
        we3 we3Var = this.f;
        we3Var.getClass();
        jv5 jv5Var = we3Var.o;
        mq8 mq8Var = this.O;
        Integer num = (Integer) jv5Var.get(mq8Var.a);
        int intValue = (num == null || num.intValue() == -1) ? we3Var.l : num.intValue();
        ve3 ve3Var = (ve3) we3Var.p.get(mq8Var);
        ve3Var.getClass();
        if (intValue == -1) {
            p07 p07Var = dqeVar.m(dqeVar.g(h77Var.a, we3Var.b).c, we3Var.a, 0L).b.b;
            if (p07Var != null) {
                String scheme = p07Var.a.getScheme();
                if (TextUtils.isEmpty(scheme) || we3.r.contains(scheme)) {
                    z = true;
                    length = sa4VarArr.length;
                    i = 0;
                    int i2 = 0;
                    while (true) {
                        int i3 = 13107200;
                        if (i >= length) {
                            sa4 sa4Var = sa4VarArr[i];
                            if (sa4Var != null) {
                                switch (sa4Var.c().c) {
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
                                        s98.d();
                                        break;
                                }
                                return;
                            }
                            i++;
                        } else {
                            intValue = lbf.j(i2, 13107200, 210239488);
                        }
                    }
                }
            }
            z = false;
            length = sa4VarArr.length;
            i = 0;
            int i22 = 0;
            while (true) {
                int i32 = 13107200;
                if (i >= length) {
                }
                i++;
            }
        }
        ve3Var.c = intValue;
        we3Var.d();
    }

    public final boolean z() {
        for (int i = 0; i < this.a.length; i++) {
            p17 p17Var = this.K;
            if (p17Var.i != p17Var.j[i]) {
                return true;
            }
        }
        return false;
    }

    public final void z0(List list, int i, int i2) {
        this.c0.a(1);
        u77 u77Var = this.L;
        u77Var.getClass();
        ArrayList arrayList = u77Var.c;
        wyh.f(i >= 0 && i <= i2 && i2 <= arrayList.size());
        wyh.f(list.size() == i2 - i);
        for (int i3 = i; i3 < i2; i3++) {
            ((t77) arrayList.get(i3)).a.t((u07) list.get(i3 - i));
        }
        u(u77Var.b(), false);
    }
}
