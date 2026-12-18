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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class fd4 implements Handler.Callback, w57, jyc {
    public static final long A0 = ovc.n0(10000);
    public final ArrayList H;
    public final dzb I;
    public final lc4 J;
    public final a67 K;
    public final fc7 L;
    public final sg3 M;
    public final short N;
    public final wv8 O;
    public final boolean P;
    public final je3 Q;
    public final fzb R;
    public final boolean S;
    public final p10 T;
    public boolean U;
    public tfa V;
    public vba W;
    public boolean X;
    public boolean Y;
    public ed4 Z;
    public final pq9[] a;
    public int a0;
    public final qi0[] b;
    public av8 b0;
    public final boolean[] c;
    public cd4 c0;
    public final fi3 d;
    public boolean d0;
    public final sw6 e;
    public boolean e0;
    public final ug3 f;
    public boolean f0;
    public boolean g0;
    public final fzb h;
    public long h0;
    public boolean i0;
    public int j0;
    public boolean k0;
    public boolean l0;
    public boolean m0;
    public final i6g n;
    public boolean n0;
    public int o0;
    public ed4 p0;
    public long q0;
    public final Looper r;
    public long r0;
    public final tac s;
    public int s0;
    public boolean t0;
    public dc4 u0;
    public long v0;
    public final rac w;
    public fc4 w0;
    public final long x;
    public long x0;
    public final vg3 y;
    public boolean y0;
    public float z0;

    /* JADX WARN: Type inference failed for: r9v5, types: [int, short] */
    public fd4(Context context, qi0[] qi0VarArr, qi0[] qi0VarArr2, fi3 fi3Var, sw6 sw6Var, ug3 ug3Var, ve3 ve3Var, int i, boolean z, je3 je3Var, tfa tfaVar, sg3 sg3Var, long j, boolean z2, Looper looper, dzb dzbVar, lc4 lc4Var, wv8 wv8Var, final jyc jycVar, boolean z3) {
        fc4 fc4Var = fc4.a;
        this.x0 = -9223372036854775807L;
        this.J = lc4Var;
        this.d = fi3Var;
        this.e = sw6Var;
        this.f = ug3Var;
        this.j0 = i;
        this.k0 = z;
        this.V = tfaVar;
        this.M = sg3Var;
        this.N = (int) j;
        this.e0 = false;
        this.P = z2;
        this.I = dzbVar;
        this.O = wv8Var;
        this.w0 = fc4Var;
        this.Q = je3Var;
        this.z0 = 1.0f;
        this.W = vba.b;
        this.U = z3;
        this.v0 = -9223372036854775807L;
        this.h0 = -9223372036854775807L;
        this.x = ug3Var.n;
        qac qacVar = uac.a;
        av8 k = av8.k(sw6Var);
        this.b0 = k;
        this.c0 = new cd4(k);
        this.b = new qi0[qi0VarArr.length];
        this.c = new boolean[qi0VarArr.length];
        fi3Var.getClass();
        this.a = new pq9[qi0VarArr.length];
        boolean z4 = false;
        for (int i2 = 0; i2 < qi0VarArr.length; i2++) {
            qi0 qi0Var = qi0VarArr[i2];
            qi0Var.e = i2;
            qi0Var.f = wv8Var;
            qi0Var.h = dzbVar;
            this.b[i2] = qi0Var;
            qi0 qi0Var2 = this.b[i2];
            synchronized (qi0Var2.a) {
                qi0Var2.M = fi3Var;
            }
            qi0 qi0Var3 = qi0VarArr2[i2];
            if (qi0Var3 != null) {
                qi0Var3.e = i2;
                qi0Var3.f = wv8Var;
                qi0Var3.h = dzbVar;
                z4 = true;
            }
            this.a[i2] = new pq9(qi0VarArr[i2], qi0Var3, i2);
        }
        this.S = z4;
        this.y = new vg3(this, dzbVar);
        this.H = new ArrayList();
        this.s = new tac();
        this.w = new rac();
        nif.q(fi3Var.a == null);
        fi3Var.a = this;
        fi3Var.b = ve3Var;
        fi3Var.g = fi3Var.f;
        this.t0 = true;
        fzb a = dzbVar.a(looper, null);
        this.R = a;
        this.K = new a67(je3Var, a, new b04((Object) this, (byte) 14), qi0VarArr.length);
        this.L = new fc7(this, je3Var, a, wv8Var, ve3Var);
        i6g i6gVar = new i6g((byte) 3);
        this.n = i6gVar;
        Looper p = i6gVar.p();
        this.r = p;
        fzb a2 = dzbVar.a(p, this);
        this.h = a2;
        this.T = new p10(context, p, this);
        a2.c(35, new jyc() { // from class: xc4
            @Override // jyc
            public final void a(long j2, long j3, ew4 ew4Var, MediaFormat mediaFormat) {
                jycVar.a(j2, j3, ew4Var, mediaFormat);
                fd4.this.a(j2, j3, ew4Var, mediaFormat);
            }
        }).b();
        a2.c(39, new yc4(this)).b();
    }

    public static Pair R(uac uacVar, ed4 ed4Var, boolean z, int i, boolean z2, tac tacVar, rac racVar) {
        int S;
        uac uacVar2 = ed4Var.a;
        if (uacVar.p()) {
            return null;
        }
        uac uacVar3 = uacVar2.p() ? uacVar : uacVar2;
        try {
            Pair i2 = uacVar3.i(tacVar, racVar, ed4Var.b, ed4Var.c);
            if (!uacVar.equals(uacVar3)) {
                if (uacVar.b(i2.first) == -1) {
                    if (!z || (S = S(tacVar, racVar, i, z2, i2.first, uacVar3, uacVar)) == -1) {
                        return null;
                    }
                    return uacVar.i(tacVar, racVar, S, -9223372036854775807L);
                }
                if (uacVar3.g(i2.first, racVar).f && uacVar3.m(racVar.c, tacVar, 0L).m == uacVar3.b(i2.first)) {
                    return uacVar.i(tacVar, racVar, uacVar.g(i2.first, racVar).c, ed4Var.c);
                }
            }
            return i2;
        } catch (IndexOutOfBoundsException unused) {
            return null;
        }
    }

    public static int S(tac tacVar, rac racVar, int i, boolean z, Object obj, uac uacVar, uac uacVar2) {
        tac tacVar2 = tacVar;
        uac uacVar3 = uacVar;
        Object obj2 = uacVar3.m(uacVar3.g(obj, racVar).c, tacVar, 0L).a;
        for (int i2 = 0; i2 < uacVar2.o(); i2++) {
            if (uacVar2.m(i2, tacVar, 0L).a.equals(obj2)) {
                return i2;
            }
        }
        int b = uacVar3.b(obj);
        int h = uacVar3.h();
        int i3 = -1;
        int i4 = 0;
        while (i4 < h && i3 == -1) {
            uac uacVar4 = uacVar3;
            int d = uacVar4.d(b, racVar, tacVar2, i, z);
            if (d == -1) {
                break;
            }
            i3 = uacVar2.b(uacVar4.l(d));
            i4++;
            uacVar3 = uacVar4;
            b = d;
            tacVar2 = tacVar;
        }
        if (i3 == -1) {
            return -1;
        }
        return uacVar2.f(i3, racVar, false).c;
    }

    public static boolean x(y57 y57Var) {
        if (y57Var != null) {
            try {
                yx6 yx6Var = y57Var.a;
                if (y57Var.e) {
                    for (o9a o9aVar : y57Var.c) {
                        if (o9aVar != null) {
                            o9aVar.g();
                        }
                    }
                } else {
                    yx6Var.l();
                }
                if ((!y57Var.e ? 0L : yx6Var.i()) != Long.MIN_VALUE) {
                    return true;
                }
            } catch (IOException unused) {
            }
        }
        return false;
    }

    public final boolean A() {
        y57 y57Var = this.K.i;
        long j = y57Var.g.e;
        if (y57Var.e) {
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
        av8 av8Var = this.b0;
        if (av8Var.l == z2 && av8Var.n == i2 && av8Var.m == i3) {
            return;
        }
        this.b0 = av8Var.e(i3, i2, z2);
        D0(false, false);
        a67 a67Var = this.K;
        for (y57 y57Var = a67Var.i; y57Var != null; y57Var = y57Var.m) {
            for (id4 id4Var : (id4[]) y57Var.o.d) {
                if (id4Var != null) {
                    id4Var.h(z2);
                }
            }
        }
        if (!s0()) {
            w0();
            B0();
            av8 av8Var2 = this.b0;
            if (av8Var2.p) {
                this.b0 = av8Var2.i(false);
            }
            a67Var.r(this.q0);
            return;
        }
        int i4 = this.b0.e;
        fzb fzbVar = this.h;
        if (i4 != 3) {
            if (i4 == 2) {
                fzbVar.j(2);
            }
        } else {
            vg3 vg3Var = this.y;
            vg3Var.b = true;
            ((ji2) vg3Var.c).c();
            u0();
            fzbVar.j(2);
        }
    }

    public final void B() {
        boolean c;
        if (x(this.K.l)) {
            y57 y57Var = this.K.l;
            long m = m(!y57Var.e ? 0L : y57Var.a.i());
            y57 y57Var2 = this.K.i;
            long j = t0(this.b0.a, y57Var.g.a) ? this.M.h : -9223372036854775807L;
            wv8 wv8Var = this.O;
            uac uacVar = this.b0.a;
            sb7 sb7Var = y57Var.g.a;
            float f = this.y.j().a;
            boolean z = this.b0.l;
            em6 em6Var = new em6(wv8Var, uacVar, sb7Var, m, f, this.g0, j);
            c = this.f.c(em6Var);
            y57 y57Var3 = this.K.i;
            if (!c && y57Var3.e && m < 500000 && this.x > 0) {
                y57Var3.a.n(this.b0.s);
                c = this.f.c(em6Var);
            }
        } else {
            c = false;
        }
        this.i0 = c;
        if (c) {
            y57 y57Var4 = this.K.l;
            y57Var4.getClass();
            vm6 vm6Var = new vm6();
            vm6Var.a = this.q0 - y57Var4.p;
            float f2 = this.y.j().a;
            nif.f(f2 > 0.0f || f2 == -3.4028235E38f);
            vm6Var.b = f2;
            long j2 = this.h0;
            nif.f(j2 >= 0 || j2 == -9223372036854775807L);
            vm6Var.c = j2;
            wm6 wm6Var = new wm6(vm6Var);
            nif.q(y57Var4.m == null);
            y57Var4.a.u(wm6Var);
        }
        x0();
    }

    public final void B0() {
        long j;
        float f;
        long k;
        y57 y57Var = this.K.i;
        if (y57Var != null) {
            long q = y57Var.e ? y57Var.a.q() : -9223372036854775807L;
            if (q != -9223372036854775807L) {
                if (!y57Var.g()) {
                    this.K.s(y57Var);
                    e();
                    s(false);
                    B();
                }
                P(q, true);
                if (q != this.b0.s) {
                    av8 av8Var = this.b0;
                    this.b0 = w(av8Var.b, q, av8Var.c, q, true, 5);
                }
            } else {
                vg3 vg3Var = this.y;
                boolean y = y();
                ji2 ji2Var = (ji2) vg3Var.c;
                qi0 qi0Var = (qi0) vg3Var.e;
                if (qi0Var == null || qi0Var.l() || ((y && ((qi0) vg3Var.e).n != 2) || (!((qi0) vg3Var.e).m() && (y || ((qi0) vg3Var.e).k())))) {
                    vg3Var.a = true;
                    if (vg3Var.b) {
                        ji2Var.c();
                    }
                } else {
                    xy6 xy6Var = (xy6) vg3Var.f;
                    xy6Var.getClass();
                    long p = xy6Var.p();
                    if (vg3Var.a) {
                        if (p >= ji2Var.p()) {
                            vg3Var.a = false;
                            if (vg3Var.b) {
                                ji2Var.c();
                            }
                        } else if (ji2Var.c) {
                            ji2Var.a(ji2Var.p());
                            ji2Var.c = false;
                        }
                    }
                    ji2Var.a(p);
                    bv8 j2 = xy6Var.j();
                    if (!j2.equals((bv8) ji2Var.e)) {
                        ji2Var.b(j2);
                        ((fd4) vg3Var.d).h.c(16, j2).b();
                    }
                }
                long p2 = vg3Var.p();
                this.q0 = p2;
                long j3 = p2 - y57Var.p;
                long j4 = this.b0.s;
                if (!this.H.isEmpty() && !this.b0.b.c()) {
                    if (this.t0) {
                        this.t0 = false;
                    }
                    av8 av8Var2 = this.b0;
                    av8Var2.a.b(av8Var2.b.a);
                    int min = Math.min(this.s0, this.H.size());
                    if (min > 0 && this.H.get(min - 1) != null) {
                        nhc.g();
                        return;
                    } else {
                        if (min < this.H.size() && this.H.get(min) != null) {
                            nhc.g();
                            return;
                        }
                        this.s0 = min;
                    }
                }
                if (this.y.r()) {
                    boolean z = !this.c0.d;
                    av8 av8Var3 = this.b0;
                    this.b0 = w(av8Var3.b, j3, av8Var3.c, j3, z, 6);
                } else {
                    av8 av8Var4 = this.b0;
                    av8Var4.s = j3;
                    av8Var4.t = SystemClock.elapsedRealtime();
                }
            }
            this.b0.q = this.K.l.d();
            av8 av8Var5 = this.b0;
            av8Var5.r = m(av8Var5.q);
            av8 av8Var6 = this.b0;
            if (av8Var6.l && av8Var6.e == 3 && t0(av8Var6.a, av8Var6.b)) {
                av8 av8Var7 = this.b0;
                float f2 = 1.0f;
                if (av8Var7.o.a == 1.0f) {
                    sg3 sg3Var = this.M;
                    long j5 = j(av8Var7.a, av8Var7.b.a, av8Var7.s);
                    long j6 = this.b0.r;
                    if (sg3Var.c != -9223372036854775807L) {
                        long j7 = j5 - j6;
                        long j8 = sg3Var.m;
                        if (j8 == -9223372036854775807L) {
                            sg3Var.m = j7;
                            sg3Var.n = 0L;
                        } else {
                            sg3Var.m = Math.max(j7, (long) ((j7 * 9.999871E-4f) + (j8 * 0.999f)));
                            sg3Var.n = (long) ((9.999871E-4f * Math.abs(j7 - r9)) + (sg3Var.n * 0.999f));
                        }
                        if (sg3Var.l != -9223372036854775807L) {
                            j = 1000;
                            if (SystemClock.elapsedRealtime() - sg3Var.l < 1000) {
                                f2 = sg3Var.k;
                            }
                        } else {
                            j = 1000;
                        }
                        sg3Var.l = SystemClock.elapsedRealtime();
                        long j9 = (sg3Var.n * 3) + sg3Var.m;
                        if (sg3Var.h > j9) {
                            float X = ovc.X(j);
                            f = 1.0E-7f;
                            long[] jArr = {j9, sg3Var.e, sg3Var.h - (((long) ((sg3Var.k - 1.0f) * X)) + ((long) ((sg3Var.i - 1.0f) * X)))};
                            k = jArr[0];
                            for (int i = 1; i < 3; i++) {
                                long j10 = jArr[i];
                                if (j10 > k) {
                                    k = j10;
                                }
                            }
                            sg3Var.h = k;
                        } else {
                            f = 1.0E-7f;
                            k = ovc.k(j5 - ((long) (Math.max(0.0f, sg3Var.k - 1.0f) / 1.0E-7f)), sg3Var.h, j9);
                            sg3Var.h = k;
                            long j11 = sg3Var.g;
                            if (j11 != -9223372036854775807L && k > j11) {
                                sg3Var.h = j11;
                                k = j11;
                            }
                        }
                        long j12 = j5 - k;
                        if (Math.abs(j12) < sg3Var.a) {
                            sg3Var.k = 1.0f;
                        } else {
                            f2 = ovc.i((f * j12) + 1.0f, sg3Var.j, sg3Var.i);
                            sg3Var.k = f2;
                        }
                    }
                    if (this.y.j().a != f2) {
                        bv8 bv8Var = new bv8(f2, this.b0.o.b);
                        this.h.i(16);
                        this.y.b(bv8Var);
                        v(this.b0.o, this.y.j().a, false, false);
                    }
                }
            }
        }
    }

    public final void C() {
        a67 a67Var = this.K;
        a67Var.p();
        y57 y57Var = a67Var.m;
        if (y57Var != null) {
            yx6 yx6Var = y57Var.a;
            if ((!y57Var.d || y57Var.e) && !yx6Var.f()) {
                uac uacVar = this.b0.a;
                if (y57Var.e) {
                    yx6Var.v();
                }
                Iterator it = this.f.p.values().iterator();
                while (it.hasNext()) {
                    if (((tg3) it.next()).b) {
                        return;
                    }
                }
                if (!y57Var.d) {
                    long j = y57Var.g.b;
                    y57Var.d = true;
                    yx6Var.s(this, j);
                    return;
                }
                vm6 vm6Var = new vm6();
                vm6Var.a = this.q0 - y57Var.p;
                float f = this.y.j().a;
                nif.f(f > 0.0f || f == -3.4028235E38f);
                vm6Var.b = f;
                long j2 = this.h0;
                nif.f(j2 >= 0 || j2 == -9223372036854775807L);
                vm6Var.c = j2;
                wm6 wm6Var = new wm6(vm6Var);
                nif.q(y57Var.m == null);
                yx6Var.u(wm6Var);
            }
        }
    }

    public final void C0(uac uacVar, sb7 sb7Var, uac uacVar2, sb7 sb7Var2, long j, boolean z) {
        boolean t0 = t0(uacVar, sb7Var);
        Object obj = sb7Var.a;
        if (!t0) {
            bv8 bv8Var = sb7Var.c() ? bv8.d : this.b0.o;
            vg3 vg3Var = this.y;
            if (vg3Var.j().equals(bv8Var)) {
                return;
            }
            this.h.i(16);
            vg3Var.b(bv8Var);
            v(this.b0.o, bv8Var.a, false, false);
            return;
        }
        rac racVar = this.w;
        int i = uacVar.g(obj, racVar).c;
        tac tacVar = this.s;
        uacVar.n(i, tacVar);
        a57 a57Var = tacVar.i;
        String str = ovc.a;
        sg3 sg3Var = this.M;
        sg3Var.getClass();
        sg3Var.c = ovc.X(a57Var.a);
        sg3Var.f = ovc.X(a57Var.b);
        sg3Var.g = ovc.X(a57Var.c);
        float f = a57Var.d;
        if (f == -3.4028235E38f) {
            f = 0.97f;
        }
        sg3Var.j = f;
        float f2 = a57Var.e;
        if (f2 == -3.4028235E38f) {
            f2 = 1.03f;
        }
        sg3Var.i = f2;
        if (f == 1.0f && f2 == 1.0f) {
            sg3Var.c = -9223372036854775807L;
        }
        sg3Var.a();
        if (j != -9223372036854775807L) {
            sg3Var.d = j(uacVar, obj, j);
            sg3Var.a();
            return;
        }
        if (!Objects.equals(!uacVar2.p() ? uacVar2.m(uacVar2.g(sb7Var2.a, racVar).c, tacVar, 0L).a : null, tacVar.a) || z) {
            sg3Var.d = -9223372036854775807L;
            sg3Var.a();
        }
    }

    public final void D(int i) {
        cd4 cd4Var = this.c0;
        av8 av8Var = this.b0;
        boolean z = cd4Var.a | (cd4Var.b != av8Var);
        cd4Var.a = z;
        cd4Var.b = av8Var;
        if (z) {
            if (!av8Var.a.p()) {
                av8 av8Var2 = this.b0;
                boolean z2 = av8Var2.a.b(av8Var2.b.a) != -1;
                Locale locale = Locale.US;
                av8 av8Var3 = this.b0;
                nif.p(String.format(locale, "periodUid %s not found in timeline %s with size %d triggered by msg %d", av8Var3.b.a, av8Var3.a.getClass().getName(), Integer.valueOf(this.b0.a.o()), Integer.valueOf(i)), z2);
            }
            cd4 cd4Var2 = this.c0;
            vc4 vc4Var = this.J.b;
            vc4Var.j.f(new s34(vc4Var, cd4Var2, (byte) 9));
            this.c0 = new cd4(this.b0);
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
        pq9 pq9Var = this.a[i];
        try {
            y57 y57Var = this.K.i;
            y57Var.getClass();
            qi0 d = pq9Var.d(y57Var);
            d.getClass();
            o9a o9aVar = d.r;
            o9aVar.getClass();
            o9aVar.g();
        } catch (IOException | RuntimeException e) {
            byte b = pq9Var.a.b;
            if (b != 3 && b != 5) {
                throw e;
            }
            sw6 sw6Var = this.K.i.o;
            v0e.e("ExoPlayerImplInternal", "Disabling track due to error: ".concat(ew4.d(((id4[]) sw6Var.d)[i].n())), e);
            sw6 sw6Var2 = new sw6((oq9[]) ((oq9[]) sw6Var.c).clone(), (id4[]) ((id4[]) sw6Var.d).clone(), (ykc) sw6Var.e, (u25) sw6Var.f);
            ((oq9[]) sw6Var2.c)[i] = null;
            ((id4[]) sw6Var2.d)[i] = null;
            f(i);
            y57 y57Var2 = this.K.i;
            y57Var2.a(sw6Var2, this.b0.s, false, new boolean[y57Var2.j.length]);
        }
    }

    public final void F(int i, boolean z) {
        boolean[] zArr = this.c;
        if (zArr[i] != z) {
            zArr[i] = z;
            this.R.f(new wc4((Object) this, i, z, (byte) 0));
        }
    }

    public final void G() {
        t(this.L.b(), true);
    }

    public final void H(bd4 bd4Var) {
        uac b;
        this.c0.a(1);
        int i = bd4Var.a;
        int i2 = bd4Var.b;
        int i3 = bd4Var.c;
        w1b w1bVar = bd4Var.d;
        fc7 fc7Var = this.L;
        ArrayList arrayList = fc7Var.c;
        nif.f(i >= 0 && i <= i2 && i2 <= arrayList.size() && i3 >= 0);
        fc7Var.k = w1bVar;
        if (i == i2 || i == i3) {
            b = fc7Var.b();
        } else {
            int min = Math.min(i, i3);
            int max = Math.max(((i2 - i) + i3) - 1, i2 - 1);
            int i4 = ((ec7) arrayList.get(min)).d;
            ovc.W(i, i2, i3, arrayList);
            while (min <= max) {
                ec7 ec7Var = (ec7) arrayList.get(min);
                ec7Var.d = i4;
                i4 += ec7Var.a.o.e.o();
                min++;
            }
            b = fc7Var.b();
        }
        t(b, false);
    }

    public final void I() {
        this.c0.a(1);
        N(false, false, false, true);
        ug3 ug3Var = this.f;
        ConcurrentHashMap concurrentHashMap = ug3Var.p;
        long id = Thread.currentThread().getId();
        long j = ug3Var.q;
        nif.p("Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper).", j == -1 || j == id);
        ug3Var.q = id;
        wv8 wv8Var = this.O;
        tg3 tg3Var = (tg3) concurrentHashMap.get(wv8Var);
        if (tg3Var == null) {
            tg3 tg3Var2 = new tg3();
            tg3Var2.a = 1;
            concurrentHashMap.put(wv8Var, tg3Var2);
        } else {
            tg3Var.a++;
        }
        tg3 tg3Var3 = (tg3) concurrentHashMap.get(wv8Var);
        tg3Var3.getClass();
        Integer num = (Integer) ug3Var.o.get(wv8Var.a);
        int intValue = (num == null || num.intValue() == -1) ? ug3Var.l : num.intValue();
        if (intValue == -1) {
            intValue = 13107200;
        }
        tg3Var3.c = intValue;
        tg3Var3.b = false;
        o0(this.b0.a.p() ? 4 : 2);
        av8 av8Var = this.b0;
        boolean z = av8Var.l;
        A0(this.T.c(av8Var.e, z), av8Var.n, av8Var.m, z);
        fc7 fc7Var = this.L;
        ArrayList arrayList = fc7Var.c;
        nif.q(!fc7Var.l);
        for (int i = 0; i < arrayList.size(); i++) {
            ec7 ec7Var = (ec7) arrayList.get(i);
            fc7Var.e(ec7Var);
            fc7Var.h.add(ec7Var);
        }
        fc7Var.l = true;
        this.h.j(2);
    }

    public final void J(kv2 kv2Var) {
        b6b b6bVar;
        try {
            N(true, false, true, false);
            K();
            ug3 ug3Var = this.f;
            wv8 wv8Var = this.O;
            ConcurrentHashMap concurrentHashMap = ug3Var.p;
            tg3 tg3Var = (tg3) concurrentHashMap.get(wv8Var);
            if (tg3Var != null) {
                int i = tg3Var.a - 1;
                tg3Var.a = i;
                if (i == 0) {
                    concurrentHashMap.remove(wv8Var);
                    ug3Var.d();
                }
            }
            if (ug3Var.p.isEmpty()) {
                ug3Var.q = -1L;
            }
            p10 p10Var = this.T;
            p10Var.c = null;
            p10Var.a();
            p10Var.b(0);
            fi3 fi3Var = this.d;
            if (fi3Var.h != null) {
                nif.p("DefaultTrackSelector is accessed on the wrong thread.", Thread.currentThread().equals(fi3Var.h));
            }
            if (Build.VERSION.SDK_INT >= 32 && (b6bVar = fi3Var.i) != null) {
                b6bVar.e();
                fi3Var.i = null;
            }
            fi3Var.a = null;
            fi3Var.b = null;
            o0(1);
        } finally {
            this.h.h();
            this.n.r();
            kv2Var.e();
        }
    }

    public final void K() {
        for (int i = 0; i < this.a.length; i++) {
            qi0 qi0Var = this.b[i];
            synchronized (qi0Var.a) {
                qi0Var.M = null;
            }
            pq9 pq9Var = this.a[i];
            qi0 qi0Var2 = pq9Var.a;
            nif.q(qi0Var2.n == 0);
            qi0Var2.t();
            pq9Var.e = false;
            qi0 qi0Var3 = pq9Var.c;
            if (qi0Var3 != null) {
                nif.q(qi0Var3.n == 0);
                qi0Var3.t();
                pq9Var.f = false;
            }
        }
    }

    public final void L(int i, int i2, w1b w1bVar) {
        this.c0.a(1);
        fc7 fc7Var = this.L;
        fc7Var.getClass();
        nif.f(i >= 0 && i <= i2 && i2 <= fc7Var.c.size());
        fc7Var.k = w1bVar;
        fc7Var.f(i, i2);
        t(fc7Var.b(), false);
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
        a67 a67Var = this.K;
        y57 y57Var = a67Var.i;
        y57 f2 = a67Var.f();
        sw6 sw6Var = null;
        y57 y57Var2 = y57Var;
        boolean z2 = true;
        while (y57Var2 != null && y57Var2.e) {
            av8 av8Var = this.b0;
            sw6 j = y57Var2.j(f, av8Var.a, av8Var.l);
            sw6 sw6Var2 = y57Var2 == this.K.i ? j : sw6Var;
            sw6 sw6Var3 = y57Var2.o;
            id4[] id4VarArr = (id4[]) j.d;
            boolean z3 = false;
            if (((id4[]) sw6Var3.d).length == id4VarArr.length) {
                int i3 = 0;
                while (i3 < id4VarArr.length) {
                    if (j.q(sw6Var3, i3)) {
                        i3++;
                        sw6Var2 = sw6Var2;
                        j = j;
                    }
                }
                sw6 sw6Var4 = sw6Var2;
                if (y57Var2 == f2) {
                    z2 = false;
                }
                y57Var2 = y57Var2.m;
                sw6Var = sw6Var4;
            }
            a67 a67Var2 = this.K;
            if (z2) {
                y57 y57Var3 = a67Var2.i;
                boolean z4 = (a67Var2.s(y57Var3) & 1) != 0;
                boolean[] zArr = new boolean[this.a.length];
                sw6Var2.getClass();
                long a = y57Var3.a(sw6Var2, this.b0.s, z4, zArr);
                av8 av8Var2 = this.b0;
                if (av8Var2.e == 4 || a == av8Var2.s) {
                    z = false;
                } else {
                    z = false;
                    z3 = true;
                }
                av8 av8Var3 = this.b0;
                boolean z5 = z;
                i = 4;
                this.b0 = w(av8Var3.b, a, av8Var3.c, av8Var3.d, z3, 5);
                if (z3) {
                    P(a, true);
                }
                e();
                boolean[] zArr2 = new boolean[this.a.length];
                int i4 = z5;
                while (true) {
                    pq9[] pq9VarArr = this.a;
                    if (i4 >= pq9VarArr.length) {
                        break;
                    }
                    int c = pq9VarArr[i4].c();
                    zArr2[i4] = this.a[i4].j();
                    pq9 pq9Var = this.a[i4];
                    o9a o9aVar = y57Var3.c[i4];
                    vg3 vg3Var = this.y;
                    long j2 = this.q0;
                    boolean z6 = zArr[i4];
                    qi0 qi0Var = pq9Var.a;
                    if (pq9.k(qi0Var)) {
                        if (o9aVar != qi0Var.r) {
                            pq9Var.a(qi0Var, vg3Var);
                        } else if (z6) {
                            qi0Var.D(j2, z5, true);
                        }
                    }
                    qi0 qi0Var2 = pq9Var.c;
                    if (qi0Var2 != null && pq9.k(qi0Var2)) {
                        if (o9aVar != qi0Var2.r) {
                            pq9Var.a(qi0Var2, vg3Var);
                        } else if (z6) {
                            qi0Var2.D(j2, z5, true);
                        }
                    }
                    if (c - this.a[i4].c() > 0) {
                        F(i4, z5);
                    }
                    this.o0 -= c - this.a[i4].c();
                    i4++;
                }
                i(this.q0, zArr2);
                a0(y57Var3);
            } else {
                i = 4;
                a67Var2.s(y57Var2);
                if (y57Var2.e) {
                    long max = Math.max(y57Var2.g.b, this.q0 - y57Var2.p);
                    if (this.S) {
                        int i5 = 0;
                        while (true) {
                            pq9[] pq9VarArr2 = this.a;
                            if (i5 < pq9VarArr2.length) {
                                if (this.K.k[i5] == y57Var2 && pq9VarArr2[i5].h(y57Var2)) {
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
                    y57Var2.a(j, max, false, new boolean[y57Var2.j.length]);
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
        uac uacVar;
        uac uacVar2;
        sb7 sb7Var;
        okc okcVar;
        sw6 sw6Var;
        List list;
        this.h.i(2);
        this.Y = false;
        if (this.Z != null) {
            this.c0.a(1);
            this.Z = null;
        }
        this.u0 = null;
        D0(false, true);
        vg3 vg3Var = this.y;
        vg3Var.b = false;
        ji2 ji2Var = (ji2) vg3Var.c;
        if (ji2Var.c) {
            ji2Var.a(ji2Var.p());
            ji2Var.c = false;
        }
        this.q0 = 1000000000000L;
        for (int i = 0; i < this.a.length; i++) {
            try {
                f(i);
            } catch (dc4 | RuntimeException e) {
                v0e.e("ExoPlayerImplInternal", "Disable failed.", e);
            }
        }
        this.x0 = -9223372036854775807L;
        if (z) {
            for (pq9 pq9Var : this.a) {
                try {
                    pq9Var.n();
                } catch (RuntimeException e2) {
                    v0e.e("ExoPlayerImplInternal", "Reset failed.", e2);
                }
            }
        }
        this.o0 = 0;
        av8 av8Var = this.b0;
        sb7 sb7Var2 = av8Var.b;
        long j4 = av8Var.s;
        if (!this.b0.b.c()) {
            av8 av8Var2 = this.b0;
            rac racVar = this.w;
            sb7 sb7Var3 = av8Var2.b;
            uac uacVar3 = av8Var2.a;
            if (!uacVar3.p() && !uacVar3.g(sb7Var3.a, racVar).f) {
                j = this.b0.s;
                if (z2) {
                    j2 = j4;
                    j3 = j;
                    z5 = false;
                } else {
                    this.p0 = null;
                    Pair k = k(this.b0.a);
                    sb7Var2 = (sb7) k.first;
                    long longValue = ((Long) k.second).longValue();
                    z5 = sb7Var2.equals(this.b0.b) ? false : true;
                    j2 = longValue;
                    j3 = -9223372036854775807L;
                }
                this.K.b();
                this.i0 = false;
                uacVar = this.b0.a;
                if (z3 || !(uacVar instanceof fw8)) {
                    uacVar2 = uacVar;
                } else {
                    fw8 fw8Var = (fw8) uacVar;
                    w1b w1bVar = this.L.k;
                    uac[] uacVarArr = fw8Var.k;
                    uac[] uacVarArr2 = new uac[uacVarArr.length];
                    for (int i2 = 0; i2 < uacVarArr.length; i2++) {
                        uacVarArr2[i2] = new ew8(uacVarArr[i2]);
                    }
                    uacVar2 = new fw8(uacVarArr2, fw8Var.l, w1bVar);
                    if (sb7Var2.b != -1) {
                        uacVar2.g(sb7Var2.a, this.w);
                        int i3 = this.w.c;
                        tac tacVar = this.s;
                        uacVar2.m(i3, tacVar, 0L);
                        if (tacVar.a()) {
                            sb7Var = new sb7(sb7Var2.d, sb7Var2.a);
                            av8 av8Var3 = this.b0;
                            int i4 = av8Var3.e;
                            dc4 dc4Var = z4 ? null : av8Var3.f;
                            if (z5) {
                                okcVar = okc.d;
                                sw6Var = this.e;
                                xu4 xu4Var = uz5.b;
                                list = hp9.e;
                            } else {
                                okcVar = av8Var3.h;
                                sw6Var = av8Var3.i;
                                list = av8Var3.j;
                            }
                            this.b0 = new av8(uacVar2, sb7Var, j3, j2, i4, dc4Var, false, okcVar, sw6Var, list, sb7Var, av8Var3.l, av8Var3.m, av8Var3.n, av8Var3.o, j2, 0L, j2, 0L, false);
                            if (z3) {
                                a67 a67Var = this.K;
                                if (!a67Var.q.isEmpty()) {
                                    ArrayList arrayList = new ArrayList();
                                    for (int i5 = 0; i5 < a67Var.q.size(); i5++) {
                                        ((y57) a67Var.q.get(i5)).i();
                                    }
                                    a67Var.q = arrayList;
                                    a67Var.m = null;
                                    a67Var.p();
                                }
                                fc7 fc7Var = this.L;
                                HashMap hashMap = fc7Var.g;
                                for (dc7 dc7Var : hashMap.values()) {
                                    try {
                                        dc7Var.a.p(dc7Var.b);
                                    } catch (RuntimeException e3) {
                                        v0e.e("MediaSourceList", "Failed to release child source.", e3);
                                    }
                                    ni0 ni0Var = dc7Var.a;
                                    cc7 cc7Var = dc7Var.c;
                                    ni0Var.s(cc7Var);
                                    dc7Var.a.r(cc7Var);
                                }
                                hashMap.clear();
                                fc7Var.h.clear();
                                fc7Var.l = false;
                                return;
                            }
                            return;
                        }
                    }
                }
                sb7Var = sb7Var2;
                av8 av8Var32 = this.b0;
                int i42 = av8Var32.e;
                if (z4) {
                }
                if (z5) {
                }
                this.b0 = new av8(uacVar2, sb7Var, j3, j2, i42, dc4Var, false, okcVar, sw6Var, list, sb7Var, av8Var32.l, av8Var32.m, av8Var32.n, av8Var32.o, j2, 0L, j2, 0L, false);
                if (z3) {
                }
            }
        }
        j = this.b0.c;
        if (z2) {
        }
        this.K.b();
        this.i0 = false;
        uacVar = this.b0.a;
        if (z3) {
        }
        uacVar2 = uacVar;
        sb7Var = sb7Var2;
        av8 av8Var322 = this.b0;
        int i422 = av8Var322.e;
        if (z4) {
        }
        if (z5) {
        }
        this.b0 = new av8(uacVar2, sb7Var, j3, j2, i422, dc4Var, false, okcVar, sw6Var, list, sb7Var, av8Var322.l, av8Var322.m, av8Var322.n, av8Var322.o, j2, 0L, j2, 0L, false);
        if (z3) {
        }
    }

    public final void O() {
        y57 y57Var = this.K.i;
        this.f0 = y57Var != null && y57Var.g.h && this.e0;
    }

    public final void P(long j, boolean z) {
        y57 y57Var = this.K.i;
        long j2 = j + (y57Var == null ? 1000000000000L : y57Var.p);
        this.q0 = j2;
        ((ji2) this.y.c).a(j2);
        for (pq9 pq9Var : this.a) {
            long j3 = this.q0;
            qi0 d = pq9Var.d(y57Var);
            if (d != null) {
                d.D(j3, false, z);
            }
        }
        for (y57 y57Var2 = r0.i; y57Var2 != null; y57Var2 = y57Var2.m) {
            for (id4 id4Var : (id4[]) y57Var2.o.d) {
                if (id4Var != null) {
                    id4Var.s();
                }
            }
        }
    }

    public final void Q(uac uacVar, uac uacVar2) {
        if (uacVar.p() && uacVar2.p()) {
            return;
        }
        ArrayList arrayList = this.H;
        int size = arrayList.size() - 1;
        if (size < 0) {
            Collections.sort(arrayList);
        } else {
            xv2.u(arrayList.get(size));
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
        for (pq9 pq9Var : this.a) {
            long j3 = this.q0;
            long j4 = this.r0;
            qi0 qi0Var = pq9Var.c;
            qi0 qi0Var2 = pq9Var.a;
            long g = pq9.k(qi0Var2) ? qi0Var2.g(j3, j4) : Long.MAX_VALUE;
            if (qi0Var != null && qi0Var.n != 0) {
                g = Math.min(g, qi0Var.g(j3, j4));
            }
            r2 = Math.min(r2, ovc.n0(g));
        }
        if (this.b0.m()) {
            y57 y57Var = this.K.i;
            if ((y57Var != null ? y57Var.m : null) != null) {
                if ((ovc.X(r2) * this.b0.o.a) + this.q0 >= r1.e()) {
                    r2 = Math.min(r2, j2);
                }
            }
        }
        this.h.a.sendEmptyMessageAtTime(2, j + r2);
    }

    public final void U(boolean z) {
        sb7 sb7Var = this.K.i.g.a;
        long X = X(sb7Var, this.b0.s, true, false);
        if (X != this.b0.s) {
            av8 av8Var = this.b0;
            this.b0 = w(sb7Var, X, av8Var.c, av8Var.d, z, 5);
        }
    }

    @Override // hpa
    public final void V(ipa ipaVar) {
        this.h.c(9, (x57) ipaVar).b();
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
    public final void W(ed4 ed4Var) {
        sb7 u;
        boolean z;
        long j;
        long j2;
        boolean z2;
        sb7 sb7Var;
        long j3;
        long j4;
        long j5;
        long j6;
        av8 av8Var;
        int i;
        long j7;
        int i2;
        long j8;
        sb7 sb7Var2;
        long j9;
        long X;
        av8 av8Var2;
        sb7 sb7Var3;
        uac uacVar;
        long j10;
        fd4 fd4Var = this;
        if (fd4Var.Y) {
            if (fd4Var.Z != null) {
                fd4Var.a0++;
                fd4Var.c0.a(1);
            }
            fd4Var.Z = ed4Var;
            return;
        }
        fd4Var.c0.a(1);
        Pair R = R(fd4Var.b0.a, ed4Var, true, fd4Var.j0, fd4Var.k0, fd4Var.s, fd4Var.w);
        if (R == null) {
            Pair k = fd4Var.k(fd4Var.b0.a);
            u = (sb7) k.first;
            j2 = ((Long) k.second).longValue();
            z = !fd4Var.b0.a.p();
            j = -9223372036854775807L;
        } else {
            Object obj = R.first;
            long longValue = ((Long) R.second).longValue();
            long j11 = ed4Var.c == -9223372036854775807L ? -9223372036854775807L : longValue;
            a67 a67Var = fd4Var.K;
            av8 av8Var3 = fd4Var.b0;
            u = a67Var.u(av8Var3, av8Var3.a, obj, longValue, true, false);
            if (u.c()) {
                fd4Var.b0.a.g(u.a, fd4Var.w);
                if (fd4Var.w.e(u.b) == u.c) {
                    fd4Var.w.getClass();
                    ha haVar = ha.c;
                }
                fd4Var.w.getClass();
                ha.c.a(u.b).getClass();
                z = true;
                j = Math.max(j11, 0L);
                j2 = 0;
            } else {
                z = ed4Var.c == -9223372036854775807L;
                j = j11;
                j2 = longValue;
            }
        }
        try {
            try {
                if (fd4Var.b0.a.p()) {
                    fd4Var.p0 = ed4Var;
                } else {
                    av8 av8Var4 = fd4Var.b0;
                    if (R == null) {
                        if (av8Var4.e != 1) {
                            fd4Var.o0(4);
                        }
                        fd4Var.N(false, true, false, true);
                    } else {
                        try {
                            if (u.equals(av8Var4.b)) {
                                try {
                                    y57 y57Var = fd4Var.K.i;
                                    if (y57Var == null || !y57Var.e || j2 == 0) {
                                        j6 = j2;
                                    } else {
                                        yx6 yx6Var = y57Var.a;
                                        long j12 = fd4Var.s.l;
                                        if (fd4Var.X && j12 != -9223372036854775807L) {
                                            fd4Var.W.getClass();
                                        }
                                        j6 = yx6Var.j(j2, fd4Var.V);
                                    }
                                    if (ovc.n0(j6) == ovc.n0(fd4Var.b0.s) && ((i = (av8Var = fd4Var.b0).e) == 2 || i == 3)) {
                                        j7 = av8Var.s;
                                        i2 = 2;
                                        j8 = j7;
                                        z2 = z;
                                        sb7Var2 = u;
                                        j9 = j;
                                        fd4Var.b0 = fd4Var.w(sb7Var2, j7, j9, j8, z2, i2);
                                    }
                                    z2 = z;
                                    sb7Var = u;
                                    j5 = j;
                                } catch (Throwable th) {
                                    th = th;
                                    z2 = z;
                                    sb7Var = u;
                                    j5 = j;
                                    j3 = j5;
                                    j4 = j2;
                                    fd4Var.b0 = fd4Var.w(sb7Var, j4, j3, j4, z2, 2);
                                    throw th;
                                }
                            } else {
                                z2 = z;
                                sb7Var = u;
                                j5 = j;
                                j6 = j2;
                            }
                            fd4Var.C0(uacVar, sb7Var3, uacVar, av8Var2.b, j10, true);
                            sb7Var2 = sb7Var3;
                            j9 = j10;
                            j7 = X;
                            i2 = 2;
                            j8 = j7;
                            fd4Var = this;
                            fd4Var.b0 = fd4Var.w(sb7Var2, j7, j9, j8, z2, i2);
                        } catch (Throwable th2) {
                            th = th2;
                            sb7Var = sb7Var3;
                            j3 = j10;
                            j4 = X;
                            fd4Var.b0 = fd4Var.w(sb7Var, j4, j3, j4, z2, 2);
                            throw th;
                        }
                        X = fd4Var.X(sb7Var, j6, fd4Var.y(), fd4Var.b0.e == 4);
                        z2 |= j2 != X;
                        av8Var2 = fd4Var.b0;
                        sb7Var3 = sb7Var;
                        uacVar = av8Var2.a;
                        j10 = j5;
                    }
                }
                z2 = z;
                sb7Var2 = u;
                j7 = j2;
                j9 = j;
                i2 = 2;
                j8 = j7;
                fd4Var = this;
                fd4Var.b0 = fd4Var.w(sb7Var2, j7, j9, j8, z2, i2);
            } catch (Throwable th3) {
                th = th3;
                z2 = z;
                sb7Var = u;
                j4 = j2;
                j3 = j;
            }
        } catch (Throwable th4) {
            th = th4;
            z2 = z;
            sb7Var = u;
            j3 = j;
        }
    }

    public final long X(sb7 sb7Var, long j, boolean z, boolean z2) {
        a67 a67Var;
        byte b;
        w0();
        boolean z3 = true;
        D0(false, true);
        if (z2 || this.b0.e == 3) {
            o0(2);
        }
        y57 y57Var = this.K.i;
        y57 y57Var2 = y57Var;
        while (y57Var2 != null && !sb7Var.equals(y57Var2.g.a)) {
            y57Var2 = y57Var2.m;
        }
        if (z || y57Var != y57Var2 || (y57Var2 != null && y57Var2.p + j < 0)) {
            for (int i = 0; i < this.a.length; i++) {
                f(i);
            }
            this.x0 = -9223372036854775807L;
            if (y57Var2 != null) {
                while (true) {
                    a67Var = this.K;
                    if (a67Var.i == y57Var2) {
                        break;
                    }
                    a67Var.a();
                }
                a67Var.s(y57Var2);
                y57Var2.p = 1000000000000L;
                nif.q(!y());
                i(this.K.d().e(), new boolean[this.a.length]);
                a0(y57Var2);
            }
        }
        e();
        if (this.X) {
            for (pq9 pq9Var : this.a) {
                if (pq9Var.j() && ((b = pq9Var.a.b) == 2 || b == 4)) {
                    this.Y = true;
                    break;
                }
            }
        }
        a67 a67Var2 = this.K;
        if (y57Var2 != null) {
            a67Var2.s(y57Var2);
            if (!y57Var2.e) {
                y57Var2.g = y57Var2.g.b(j, -9223372036854775807L);
            } else if (y57Var2.f) {
                if (this.X) {
                    this.W.getClass();
                    if (!this.b0.a.p() && y57Var2.g.a.equals(this.b0.b)) {
                        long j2 = y57Var2.p + j;
                        boolean z4 = true;
                        for (pq9 pq9Var2 : this.a) {
                            if (pq9Var2.j()) {
                                qi0 d = pq9Var2.d(y57Var2);
                                z4 &= d != null && d.I(j2);
                            }
                        }
                        if (z4) {
                            yx6 yx6Var = y57Var2.a;
                            long j3 = this.b0.s;
                            tfa tfaVar = tfa.e;
                            if (yx6Var.j(j3, tfaVar) == y57Var2.a.j(j, tfaVar)) {
                                z3 = false;
                            }
                        }
                    }
                }
                j = y57Var2.a.m(j);
                y57Var2.a.n(j - this.x);
            }
            P(j, z3);
            B();
        } else {
            a67Var2.b();
            P(j, true);
        }
        s(false);
        this.h.j(2);
        return j;
    }

    public final void Y(aw8 aw8Var) {
        aw8Var.getClass();
        fzb fzbVar = this.h;
        if (aw8Var.e != this.r) {
            fzbVar.c(15, aw8Var).b();
            return;
        }
        synchronized (aw8Var) {
        }
        try {
            aw8Var.a.d(aw8Var.c, aw8Var.d);
            aw8Var.a(true);
            int i = this.b0.e;
            if (i == 3 || i == 2) {
                fzbVar.j(2);
            }
        } catch (Throwable th) {
            aw8Var.a(true);
            throw th;
        }
    }

    public final void Z(aw8 aw8Var) {
        Looper looper = aw8Var.e;
        if (looper.getThread().isAlive()) {
            this.I.a(looper, null).f(new b24(this, aw8Var));
        } else {
            v0e.g("TAG", "Trying to send message on a dead thread.");
            aw8Var.a(false);
        }
    }

    @Override // jyc
    public final void a(long j, long j2, ew4 ew4Var, MediaFormat mediaFormat) {
        if (this.Y) {
            this.h.a(37).b();
        }
    }

    public final void a0(y57 y57Var) {
        for (int i = 0; i < this.a.length; i++) {
            y57Var.h[i] = true;
        }
    }

    public final void b(ad4 ad4Var, int i) {
        this.c0.a(1);
        fc7 fc7Var = this.L;
        if (i == -1) {
            i = fc7Var.c.size();
        }
        t(fc7Var.a(i, ad4Var.a, ad4Var.b), false);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0057, code lost:
    
        if (r7.a == 1) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b0(e10 e10Var, boolean z) {
        byte b;
        b6b b6bVar;
        fd4 fd4Var;
        fi3 fi3Var = this.d;
        if (!fi3Var.j.equals(e10Var)) {
            fi3Var.j = e10Var;
            if (fi3Var.g.A0 && Build.VERSION.SDK_INT >= 32 && (b6bVar = fi3Var.i) != null && b6bVar.b && (fd4Var = fi3Var.a) != null) {
                fd4Var.h.c(10, null).b();
            }
        }
        if (!z) {
            e10Var = null;
        }
        p10 p10Var = this.T;
        if (!Objects.equals(p10Var.d, e10Var)) {
            p10Var.d = e10Var;
            if (e10Var != null) {
                int i = e10Var.c;
                b = 3;
                switch (i) {
                    case 0:
                        v0e.g("AudioFocusManager", "Specify a proper usage in the audio attributes for audio focus handling. Using AUDIOFOCUS_GAIN by default.");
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
                        wz8.q(i, "Unidentified audio usage: ", "AudioFocusManager");
                        break;
                    case 16:
                        b = 4;
                        break;
                }
                p10Var.f = b;
                nif.e("Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.", b != 1 || b == 0);
            }
            b = 0;
            p10Var.f = b;
            nif.e("Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.", b != 1 || b == 0);
        }
        av8 av8Var = this.b0;
        boolean z2 = av8Var.l;
        A0(p10Var.c(av8Var.e, z2), av8Var.n, av8Var.m, z2);
    }

    public final void c() {
        for (pq9 pq9Var : this.a) {
            vba vbaVar = this.X ? this.W : null;
            pq9Var.a.d(18, vbaVar);
            qi0 qi0Var = pq9Var.c;
            if (qi0Var != null) {
                qi0Var.d(18, vbaVar);
            }
        }
    }

    public final void c0(int i) {
        for (pq9 pq9Var : this.a) {
            qi0 qi0Var = pq9Var.a;
            byte b = qi0Var.b;
            if (b == 1 || b == 2) {
                qi0Var.d(10, Integer.valueOf(i));
                qi0 qi0Var2 = pq9Var.c;
                if (qi0Var2 != null) {
                    qi0Var2.d(10, Integer.valueOf(i));
                }
            }
        }
    }

    public final boolean d() {
        if (this.S) {
            for (pq9 pq9Var : this.a) {
                if (pq9Var.g()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void d0(boolean z, kv2 kv2Var) {
        if (this.l0 != z) {
            this.l0 = z;
            if (!z) {
                for (pq9 pq9Var : this.a) {
                    pq9Var.n();
                }
            }
        }
        if (kv2Var != null) {
            kv2Var.e();
        }
    }

    public final void e() {
        qi0 qi0Var;
        if (this.S && d()) {
            for (pq9 pq9Var : this.a) {
                int c = pq9Var.c();
                vg3 vg3Var = this.y;
                if (pq9Var.g()) {
                    byte b = pq9Var.d;
                    byte b2 = 1;
                    boolean z = b == 5 || b == 2;
                    if (b != 5 && b != 3) {
                        b2 = 0;
                    }
                    if (z) {
                        try {
                            qi0Var = pq9Var.a;
                        } catch (RuntimeException e) {
                            v0e.e("RendererHolder", "Disable prewarming failed.", e);
                        }
                    } else {
                        qi0Var = pq9Var.c;
                        qi0Var.getClass();
                    }
                    pq9Var.a(qi0Var, vg3Var);
                    try {
                        pq9Var.l(z);
                    } catch (RuntimeException e2) {
                        v0e.e("RendererHolder", "Reset prewarming failed.", e2);
                    }
                    pq9Var.d = b2;
                }
                this.o0 -= c - pq9Var.c();
            }
            this.x0 = -9223372036854775807L;
        }
    }

    public final void e0(yc4 yc4Var) {
        for (pq9 pq9Var : this.a) {
            qi0 qi0Var = pq9Var.a;
            if (qi0Var.b == 4) {
                qi0Var.d(23, yc4Var);
                qi0 qi0Var2 = pq9Var.c;
                if (qi0Var2 != null) {
                    qi0Var2.d(23, yc4Var);
                }
            }
        }
    }

    public final void f(int i) {
        pq9[] pq9VarArr = this.a;
        int c = pq9VarArr[i].c();
        pq9 pq9Var = pq9VarArr[i];
        qi0 qi0Var = pq9Var.a;
        vg3 vg3Var = this.y;
        pq9Var.a(qi0Var, vg3Var);
        qi0 qi0Var2 = pq9Var.c;
        if (qi0Var2 != null) {
            byte b = pq9Var.d;
            boolean z = true;
            if (b != 5 && b != 1 && b != 3) {
                z = false;
            }
            pq9Var.a(qi0Var2, vg3Var);
            pq9Var.l(false);
            if (z) {
                qi0 qi0Var3 = pq9Var.a;
                qi0Var2.getClass();
                qi0Var2.d(17, qi0Var3);
            }
        }
        pq9Var.d = (byte) 0;
        F(i, false);
        this.o0 -= c;
    }

    public final void f0(ad4 ad4Var) {
        this.c0.a(1);
        int i = ad4Var.c;
        w1b w1bVar = ad4Var.b;
        ArrayList arrayList = ad4Var.a;
        if (i != -1) {
            this.p0 = new ed4(new fw8(arrayList, w1bVar), ad4Var.c, ad4Var.d);
        }
        fc7 fc7Var = this.L;
        ArrayList arrayList2 = fc7Var.c;
        fc7Var.f(0, arrayList2.size());
        t(fc7Var.a(arrayList2.size(), arrayList, w1bVar), false);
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
        av8 av8Var;
        long j3;
        boolean z4;
        boolean z5;
        long j4;
        boolean z6;
        boolean z7;
        av8 av8Var2;
        int i2;
        byte b;
        long j5;
        z57 e;
        y57 y57Var;
        long j6;
        int i3;
        y57 d;
        y57 d2;
        byte b2;
        pq9[] pq9VarArr;
        a67 a67Var;
        boolean z8;
        y57 y57Var2;
        y57 y57Var3;
        int i4;
        y57 a;
        boolean z9;
        byte b3;
        int i5;
        int i6;
        int i7;
        boolean z10;
        y57[] y57VarArr;
        byte b4;
        y57 y57Var4;
        byte b5;
        byte b6;
        y57 c;
        y57 y57Var5;
        boolean z11;
        sw6 sw6Var;
        long j7;
        boolean z12;
        this.I.getClass();
        long uptimeMillis = SystemClock.uptimeMillis();
        this.h.i(2);
        av8 av8Var3 = this.b0;
        int i8 = av8Var3.e;
        if (i8 == 1 || i8 == 4) {
            return;
        }
        int i9 = 0;
        if (av8Var3.a.p() || !this.L.l) {
            j = uptimeMillis;
            i = 5;
        } else {
            this.K.r(this.q0);
            a67 a67Var2 = this.K;
            y57 y57Var6 = a67Var2.l;
            if (y57Var6 == null || (!y57Var6.g.i && y57Var6.g() && a67Var2.l.g.e != -9223372036854775807L && a67Var2.n < 100)) {
                a67 a67Var3 = this.K;
                long j8 = this.q0;
                av8 av8Var4 = this.b0;
                j5 = -9223372036854775807L;
                y57 y57Var7 = a67Var3.l;
                if (y57Var7 == null) {
                    j = uptimeMillis;
                    e = a67Var3.h(av8Var4.a, av8Var4.b, av8Var4.c, av8Var4.s, -9223372036854775807L);
                } else {
                    j = uptimeMillis;
                    e = a67Var3.e(av8Var4.a, y57Var7, j8);
                }
                if (e != null) {
                    a67 a67Var4 = this.K;
                    y57 y57Var8 = a67Var4.l;
                    long j9 = y57Var8 == null ? 1000000000000L : (y57Var8.p + y57Var8.g.e) - e.b;
                    int i10 = 0;
                    while (true) {
                        if (i10 >= a67Var4.q.size()) {
                            y57Var = null;
                            break;
                        }
                        z57 z57Var = ((y57) a67Var4.q.get(i10)).g;
                        long j10 = z57Var.e;
                        long j11 = e.e;
                        if ((j10 == -9223372036854775807L || j10 == j11) && z57Var.b == e.b && z57Var.a.equals(e.a)) {
                            y57Var = (y57) a67Var4.q.remove(i10);
                            break;
                        }
                        i10++;
                    }
                    if (y57Var == null) {
                        fd4 fd4Var = (fd4) a67Var4.e.b;
                        qi0[] qi0VarArr = fd4Var.b;
                        fi3 fi3Var = fd4Var.d;
                        ug3 ug3Var = fd4Var.f;
                        wv8 wv8Var = fd4Var.O;
                        ug3Var.getClass();
                        re3 re3Var = new re3(ug3Var, wv8Var);
                        fc7 fc7Var = fd4Var.L;
                        sw6 sw6Var2 = fd4Var.e;
                        fd4Var.w0.getClass();
                        y57Var = new y57(qi0VarArr, j9, fi3Var, re3Var, fc7Var, e, sw6Var2);
                    } else {
                        y57Var.g = e;
                        y57Var.p = j9;
                    }
                    y57 y57Var9 = a67Var4.l;
                    if (y57Var9 == null) {
                        a67Var4.i = y57Var;
                        Arrays.fill(a67Var4.j, y57Var);
                        Arrays.fill(a67Var4.k, y57Var);
                    } else if (y57Var != y57Var9.m) {
                        y57Var9.b();
                        y57Var9.m = y57Var;
                        y57Var9.c();
                    }
                    a67Var4.o = null;
                    a67Var4.l = y57Var;
                    a67Var4.n++;
                    a67Var4.q();
                    if (!y57Var.d) {
                        long j12 = e.b;
                        y57Var.d = true;
                        y57Var.a.s(this, j12);
                    } else if (y57Var.e) {
                        this.h.c(8, y57Var.a).b();
                    }
                    if (this.K.i == y57Var) {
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
            a67 a67Var5 = this.K;
            long j13 = 10000000;
            if (!this.f0 && this.S && !this.y0 && !d() && (c = a67Var5.c()) != null && c == a67Var5.d() && (y57Var5 = c.m) != null && (z11 = y57Var5.e)) {
                nif.q(z11);
                if (((long) ((y57Var5.e() - this.q0) / this.y.j().a)) > 10000000) {
                    j6 = 10000000;
                    i3 = 0;
                } else {
                    int i11 = 0;
                    while (true) {
                        y57[] y57VarArr2 = a67Var5.k;
                        if (i11 >= y57VarArr2.length) {
                            break;
                        }
                        y57 y57Var10 = y57VarArr2[i11];
                        y57Var10.getClass();
                        y57VarArr2[i11] = y57Var10.m;
                        a67Var5.q();
                        i11++;
                    }
                    pq9[] pq9VarArr2 = this.a;
                    i9 = 0;
                    y57 c2 = a67Var5.c();
                    if (c2 != null) {
                        sw6 sw6Var3 = c2.o;
                        boolean z13 = false;
                        while (i9 < pq9VarArr2.length) {
                            if (sw6Var3.r(i9)) {
                                pq9 pq9Var = pq9VarArr2[i9];
                                if (pq9Var.c == null || pq9Var.g()) {
                                    sw6Var = sw6Var3;
                                    j7 = j13;
                                    z12 = false;
                                } else {
                                    pq9 pq9Var2 = pq9VarArr2[i9];
                                    nif.q(!pq9Var2.g());
                                    if (pq9.k(pq9Var2.a)) {
                                        pq9Var2.d = (byte) 4;
                                    } else {
                                        qi0 qi0Var = pq9Var2.c;
                                        if (qi0Var != null && qi0Var.n != 0) {
                                            pq9Var2.d = (byte) 5;
                                        } else if (pq9Var2.d == 0) {
                                            pq9Var2.d = (byte) 2;
                                        } else {
                                            pq9Var2.d = (byte) 3;
                                        }
                                    }
                                    sw6Var = sw6Var3;
                                    j7 = j13;
                                    z12 = false;
                                    h(c2, i9, false, c2.e());
                                }
                            } else {
                                sw6Var = sw6Var3;
                                j7 = j13;
                                z12 = z13;
                            }
                            i9++;
                            z13 = z12;
                            sw6Var3 = sw6Var;
                            j13 = j7;
                        }
                        j6 = j13;
                        boolean z14 = z13;
                        i3 = z14;
                        if (d()) {
                            this.x0 = c2.a.q();
                            i3 = z14;
                            if (!c2.g()) {
                                a67Var5.s(c2);
                                s(z14);
                                B();
                                i3 = z14;
                            }
                        }
                    }
                }
                boolean z15 = this.S;
                pq9[] pq9VarArr3 = this.a;
                a67 a67Var6 = this.K;
                d = a67Var6.d();
                if (d != null) {
                    if (d.m != null && !this.f0) {
                        y57 d3 = a67Var6.d();
                        if (d3.e) {
                            pq9[] pq9VarArr4 = this.a;
                            int length = pq9VarArr4.length;
                            int i12 = i3;
                            while (true) {
                                if (i12 < length) {
                                    pq9 pq9Var3 = pq9VarArr4[i12];
                                    if (!pq9Var3.e(d3, pq9Var3.a) || !pq9Var3.e(d3, pq9Var3.c)) {
                                        break;
                                    } else {
                                        i12++;
                                    }
                                } else if (!d() || a67Var6.c() != a67Var6.d()) {
                                    y57 y57Var11 = d.m;
                                    if (y57Var11.e || this.q0 >= y57Var11.e()) {
                                        boolean z16 = d.m.e;
                                        if (z16) {
                                            nif.q(z16);
                                        }
                                        sw6 sw6Var4 = d.o;
                                        int i13 = i3;
                                        while (true) {
                                            y57VarArr = a67Var6.j;
                                            if (i13 >= y57VarArr.length) {
                                                break;
                                            }
                                            y57[] y57VarArr3 = a67Var6.k;
                                            y57 y57Var12 = y57VarArr3[i13];
                                            y57 y57Var13 = y57VarArr[i13];
                                            if (y57Var12 == y57Var13) {
                                                y57Var13.getClass();
                                                y57VarArr3[i13] = y57Var13.m;
                                            }
                                            y57 y57Var14 = y57VarArr[i13];
                                            y57Var14.getClass();
                                            y57VarArr[i13] = y57Var14.m;
                                            a67Var6.q();
                                            y57VarArr[i13].getClass();
                                            i13++;
                                        }
                                        y57 y57Var15 = y57VarArr[i3];
                                        y57Var15.getClass();
                                        sw6 sw6Var5 = y57Var15.o;
                                        uac uacVar = this.b0.a;
                                        long j14 = j5;
                                        C0(uacVar, y57Var15.g.a, uacVar, d.g.a, -9223372036854775807L, false);
                                        if (y57Var15.e && ((z15 && this.x0 != j14) || y57Var15.a.q() != j14)) {
                                            this.x0 = j14;
                                            boolean z17 = z15 && !this.y0;
                                            if (z17) {
                                                int i14 = 0;
                                                while (true) {
                                                    if (i14 >= pq9VarArr3.length) {
                                                        break;
                                                    }
                                                    boolean r = sw6Var5.r(i14);
                                                    id4[] id4VarArr = (id4[]) sw6Var5.d;
                                                    if (r && pq9VarArr3[i14].a.b != -2 && !ns7.a(id4VarArr[i14].n().t, id4VarArr[i14].n().l) && !pq9VarArr3[i14].g()) {
                                                        z17 = false;
                                                        break;
                                                    }
                                                    i14++;
                                                }
                                            }
                                            if (!z17) {
                                                long e2 = y57Var15.e();
                                                int length2 = pq9VarArr3.length;
                                                int i15 = 0;
                                                while (i15 < length2) {
                                                    pq9 pq9Var4 = pq9VarArr3[i15];
                                                    qi0 qi0Var2 = pq9Var4.c;
                                                    qi0 qi0Var3 = pq9Var4.a;
                                                    if (pq9.k(qi0Var3) && (b6 = pq9Var4.d) != 5 && b6 != 2) {
                                                        pq9.o(qi0Var3, e2);
                                                    }
                                                    if (qi0Var2 == null || qi0Var2.n == 0 || (b5 = pq9Var4.d) == 4 || b5 == 3) {
                                                        y57Var4 = y57Var15;
                                                    } else {
                                                        y57Var4 = y57Var15;
                                                        pq9.o(qi0Var2, e2);
                                                    }
                                                    i15++;
                                                    y57Var15 = y57Var4;
                                                }
                                                y57 y57Var16 = y57Var15;
                                                if (!y57Var16.g()) {
                                                    a67Var6.s(y57Var16);
                                                    s(false);
                                                    B();
                                                }
                                            }
                                        }
                                        for (pq9 pq9Var5 : pq9VarArr3) {
                                            long e3 = y57Var15.e();
                                            qi0 qi0Var4 = pq9Var5.a;
                                            int i16 = pq9Var5.b;
                                            boolean r2 = sw6Var4.r(i16);
                                            boolean r3 = sw6Var5.r(i16);
                                            qi0 qi0Var5 = pq9Var5.c;
                                            if (qi0Var5 == null || (b4 = pq9Var5.d) == 4 || b4 == 3 || (b4 == 0 && pq9.k(qi0Var4))) {
                                                qi0Var5 = qi0Var4;
                                            }
                                            if (r2 && !qi0Var5.H) {
                                                boolean z18 = qi0Var4.b == -2;
                                                oq9 oq9Var = ((oq9[]) sw6Var4.c)[i16];
                                                oq9 oq9Var2 = ((oq9[]) sw6Var5.c)[i16];
                                                if (!r3 || !Objects.equals(oq9Var2, oq9Var) || z18 || pq9Var5.g()) {
                                                    pq9.o(qi0Var5, e3);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else if (d.g.i || this.f0) {
                        for (pq9 pq9Var6 : pq9VarArr3) {
                            if (pq9Var6.i(d)) {
                                qi0 d4 = pq9Var6.d(d);
                                d4.getClass();
                                if (d4.k()) {
                                    long j15 = d.g.e;
                                    long j16 = (j15 == j5 || j15 == Long.MIN_VALUE) ? j5 : j15 + d.p;
                                    qi0 d5 = pq9Var6.d(d);
                                    d5.getClass();
                                    pq9.o(d5, j16);
                                }
                            }
                        }
                    }
                }
                a67 a67Var7 = this.K;
                d2 = a67Var7.d();
                if (d2 != null && a67Var7.i != d2) {
                    for (i7 = 0; i7 < this.a.length; i7++) {
                        if (!d2.h[i7]) {
                            y57 d6 = a67Var7.d();
                            sw6 sw6Var6 = d6.o;
                            pq9[] pq9VarArr5 = this.a;
                            boolean z19 = true;
                            for (pq9 pq9Var7 : pq9VarArr5) {
                                int c3 = pq9Var7.c();
                                vg3 vg3Var = this.y;
                                int m = pq9Var7.m(pq9Var7.a, d6, sw6Var6, vg3Var);
                                int m2 = pq9Var7.m(pq9Var7.c, d6, sw6Var6, vg3Var);
                                if (m == 1) {
                                    m = m2;
                                }
                                if ((m & 2) != 0 && (z10 = this.n0) && z10) {
                                    this.n0 = false;
                                    if (this.b0.p) {
                                        this.h.j(2);
                                    }
                                }
                                this.o0 -= c3 - pq9Var7.c();
                                z19 &= (m & 1) != 0;
                            }
                            if (z19) {
                                for (int i17 = 0; i17 < pq9VarArr5.length; i17++) {
                                    if (sw6Var6.r(i17) && !pq9VarArr5[i17].i(d6)) {
                                        h(d6, i17, false, d6.e());
                                    }
                                }
                            }
                            b2 = 3;
                            if (z19) {
                                a0(a67Var7.d());
                            }
                            pq9VarArr = this.a;
                            a67Var = this.K;
                            z8 = false;
                            loop9: while (s0() && !this.f0 && (y57Var2 = a67Var.i) != null && (y57Var3 = y57Var2.m) != null && this.q0 >= y57Var3.e()) {
                                for (i4 = 0; i4 < this.a.length; i4++) {
                                    if (!y57Var3.h[i4]) {
                                        break loop9;
                                    }
                                }
                                if (z8) {
                                    D(-1);
                                }
                                this.y0 = false;
                                a = a67Var.a();
                                a.getClass();
                                if (this.b0.b.a.equals(a.g.a.a)) {
                                    sb7 sb7Var = this.b0.b;
                                    if (sb7Var.b == -1) {
                                        sb7 sb7Var2 = a.g.a;
                                        if (sb7Var2.b == -1 && sb7Var.e != sb7Var2.e) {
                                            z9 = true;
                                            z57 z57Var2 = a.g;
                                            sb7 sb7Var3 = z57Var2.a;
                                            boolean z20 = z9;
                                            long j17 = z57Var2.b;
                                            b3 = b2;
                                            this.b0 = w(sb7Var3, j17, z57Var2.d, j17, !z20, 0);
                                            O();
                                            B0();
                                            for (i5 = 0; i5 < pq9VarArr.length; i5++) {
                                                if ((!this.S ? false : this.a[i5].g()) && a == a67Var.k[i5]) {
                                                    pq9 pq9Var8 = pq9VarArr[i5];
                                                    byte b7 = pq9Var8.d;
                                                    if (b7 == 4 || b7 == 5) {
                                                        boolean z21 = b7 == 5;
                                                        qi0 qi0Var6 = pq9Var8.a;
                                                        qi0 qi0Var7 = pq9Var8.c;
                                                        if (z21) {
                                                            qi0Var7.getClass();
                                                            qi0Var7.d(17, qi0Var6);
                                                        } else {
                                                            qi0Var7.getClass();
                                                            qi0Var6.d(17, qi0Var7);
                                                        }
                                                        pq9Var8.d = pq9Var8.d == 5 ? (byte) 0 : (byte) 1;
                                                    } else if (b7 == 2) {
                                                        pq9Var8.d = (byte) 0;
                                                    } else if (b7 == b3) {
                                                        pq9Var8.d = (byte) 1;
                                                    }
                                                }
                                            }
                                            if (this.b0.e == b3) {
                                                u0();
                                            }
                                            sw6 sw6Var7 = a67Var.i.o;
                                            for (i6 = 0; i6 < pq9VarArr.length; i6++) {
                                                if (sw6Var7.r(i6)) {
                                                    pq9 pq9Var9 = pq9VarArr[i6];
                                                    qi0 qi0Var8 = pq9Var9.c;
                                                    qi0 qi0Var9 = pq9Var9.a;
                                                    if (pq9.k(qi0Var9)) {
                                                        qi0Var9.f();
                                                    } else if (qi0Var8 != null && qi0Var8.n != 0) {
                                                        qi0Var8.f();
                                                    }
                                                }
                                            }
                                            b2 = b3;
                                            z8 = true;
                                        }
                                    }
                                }
                                z9 = false;
                                z57 z57Var22 = a.g;
                                sb7 sb7Var32 = z57Var22.a;
                                boolean z202 = z9;
                                long j172 = z57Var22.b;
                                b3 = b2;
                                this.b0 = w(sb7Var32, j172, z57Var22.d, j172, !z202, 0);
                                O();
                                B0();
                                while (i5 < pq9VarArr.length) {
                                }
                                if (this.b0.e == b3) {
                                }
                                sw6 sw6Var72 = a67Var.i.o;
                                while (i6 < pq9VarArr.length) {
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
                pq9VarArr = this.a;
                a67Var = this.K;
                z8 = false;
                loop9: while (s0()) {
                    while (i4 < this.a.length) {
                    }
                    if (z8) {
                    }
                    this.y0 = false;
                    a = a67Var.a();
                    a.getClass();
                    if (this.b0.b.a.equals(a.g.a.a)) {
                    }
                    z9 = false;
                    z57 z57Var222 = a.g;
                    sb7 sb7Var322 = z57Var222.a;
                    boolean z2022 = z9;
                    long j1722 = z57Var222.b;
                    b3 = b2;
                    this.b0 = w(sb7Var322, j1722, z57Var222.d, j1722, !z2022, 0);
                    O();
                    B0();
                    while (i5 < pq9VarArr.length) {
                    }
                    if (this.b0.e == b3) {
                    }
                    sw6 sw6Var722 = a67Var.i.o;
                    while (i6 < pq9VarArr.length) {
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
            pq9[] pq9VarArr32 = this.a;
            a67 a67Var62 = this.K;
            d = a67Var62.d();
            if (d != null) {
            }
            a67 a67Var72 = this.K;
            d2 = a67Var72.d();
            if (d2 != null) {
                while (i7 < this.a.length) {
                }
            }
            b2 = 3;
            pq9VarArr = this.a;
            a67Var = this.K;
            z8 = false;
            loop9: while (s0()) {
            }
            i = 5;
            this.w0.getClass();
        }
        y57 y57Var17 = this.K.i;
        long j18 = j;
        if (y57Var17 == null) {
            T(j18);
            return;
        }
        Trace.beginSection("doSomeWork");
        B0();
        if (y57Var17.e) {
            this.I.getClass();
            this.r0 = ovc.X(SystemClock.elapsedRealtime());
            y57Var17.a.n(this.b0.s - this.x);
            int i18 = 0;
            boolean z22 = false;
            z = true;
            z2 = true;
            while (true) {
                pq9[] pq9VarArr6 = this.a;
                if (i18 >= pq9VarArr6.length) {
                    break;
                }
                pq9 pq9Var10 = pq9VarArr6[i18];
                if (pq9Var10.c() == 0) {
                    F(i18, false);
                } else {
                    long j19 = this.q0;
                    long j20 = this.r0;
                    qi0 qi0Var10 = pq9Var10.c;
                    qi0 qi0Var11 = pq9Var10.a;
                    if (pq9.k(qi0Var11)) {
                        qi0Var11.B(j19, j20);
                    }
                    if (qi0Var10 != null && qi0Var10.n != 0) {
                        qi0Var10.B(j19, j20);
                    }
                    boolean z23 = z2 && pq9Var10.f();
                    boolean z24 = (this.Y && pq9Var10.j() && ((b = pq9Var10.a.b) == 2 || b == 4) && !pq9Var10.f()) ? true : z22;
                    qi0 d7 = pq9Var10.d(y57Var17);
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
            y57Var17.a.l();
            z = true;
            z2 = true;
        }
        long j21 = y57Var17.g.e;
        if (z2 && y57Var17.e) {
            j2 = -9223372036854775807L;
            if (j21 == -9223372036854775807L || j21 <= this.b0.s) {
                z3 = true;
                if (z3 && this.f0) {
                    this.f0 = false;
                    int i19 = this.b0.n;
                    this.c0.a(0);
                    A0(this.T.c(this.b0.e, false), i19, i, false);
                }
                if (z3 || !y57Var17.g.i) {
                    av8Var = this.b0;
                    if (av8Var.e != 2) {
                        a67 a67Var8 = this.K;
                        if (this.o0 == 0) {
                            z6 = A();
                            j3 = j2;
                        } else {
                            if (z) {
                                if (av8Var.g) {
                                    y57 y57Var18 = a67Var8.i;
                                    long j22 = t0(av8Var.a, y57Var18.g.a) ? this.M.h : j2;
                                    y57 y57Var19 = a67Var8.l;
                                    boolean z26 = y57Var19.g() && y57Var19.g.i;
                                    boolean z27 = y57Var19.g.a.c() && !y57Var19.e;
                                    if (!z26 && !z27) {
                                        long m3 = m(y57Var19.d());
                                        ug3 ug3Var2 = this.f;
                                        wv8 wv8Var2 = this.O;
                                        uac uacVar2 = this.b0.a;
                                        sb7 sb7Var4 = y57Var18.g.a;
                                        float f = this.y.j().a;
                                        j3 = j2;
                                        boolean z28 = this.b0.l;
                                        boolean z29 = this.g0;
                                        ug3Var2.getClass();
                                        long j23 = j22;
                                        b57 b57Var = uacVar2.m(uacVar2.g(sb7Var4.a, ug3Var2.b).c, ug3Var2.a, 0L).b.b;
                                        if (b57Var != null) {
                                            String scheme = b57Var.a.getScheme();
                                            if (TextUtils.isEmpty(scheme) || ug3.r.contains(scheme)) {
                                                z5 = true;
                                                long J = ovc.J(m3, f);
                                                j4 = !z29 ? z5 ? ug3Var2.k : ug3Var2.j : z5 ? ug3Var2.i : ug3Var2.h;
                                                if (j23 != j3) {
                                                    j4 = Math.min(j23 / 2, j4);
                                                }
                                                if (j4 > 0 && J < j4) {
                                                    if (!(!z5 ? ug3Var2.m : false)) {
                                                        int b8 = ug3Var2.b(wv8Var2);
                                                        tg3 tg3Var = (tg3) ug3Var2.p.get(wv8Var2);
                                                        tg3Var.getClass();
                                                    }
                                                }
                                                z6 = true;
                                            }
                                        }
                                        z5 = false;
                                        long J2 = ovc.J(m3, f);
                                        if (!z29) {
                                        }
                                        if (j23 != j3) {
                                        }
                                        if (j4 > 0) {
                                            if (!(!z5 ? ug3Var2.m : false)) {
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
                                vg3 vg3Var2 = this.y;
                                z4 = true;
                                vg3Var2.b = true;
                                ((ji2) vg3Var2.c).c();
                                u0();
                                if (this.b0.e == 2) {
                                    int i20 = 0;
                                    while (true) {
                                        pq9[] pq9VarArr7 = this.a;
                                        if (i20 >= pq9VarArr7.length) {
                                            break;
                                        }
                                        if (pq9VarArr7[i20].i(y57Var17)) {
                                            E(i20);
                                        }
                                        i20++;
                                    }
                                    av8 av8Var5 = this.b0;
                                    if (!av8Var5.g && av8Var5.r < 500000 && x(this.K.l) && s0()) {
                                        long j24 = this.v0;
                                        dzb dzbVar = this.I;
                                        if (j24 == -9223372036854775807L) {
                                            dzbVar.getClass();
                                            this.v0 = SystemClock.elapsedRealtime();
                                        } else {
                                            dzbVar.getClass();
                                            if (SystemClock.elapsedRealtime() - this.v0 >= 4000) {
                                                throw new xvb(0, 4000);
                                            }
                                        }
                                        boolean z30 = (s0() || this.b0.e != 3) ? false : z4;
                                        z7 = (!this.n0 && this.m0 && z30) ? z4 : false;
                                        av8Var2 = this.b0;
                                        if (av8Var2.p != z7) {
                                            av8Var2 = av8Var2.i(z7);
                                            this.b0 = av8Var2;
                                        }
                                        this.m0 = false;
                                        if (!z7 && (i2 = av8Var2.e) != 4 && (z30 || i2 == 2 || (i2 == 3 && this.o0 != 0))) {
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
                                av8Var2 = this.b0;
                                if (av8Var2.p != z7) {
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
                            for (y57 y57Var20 = this.K.i; y57Var20 != null; y57Var20 = y57Var20.m) {
                                for (id4 id4Var : (id4[]) y57Var20.o.d) {
                                    if (id4Var != null) {
                                        id4Var.t();
                                    }
                                }
                            }
                            sg3 sg3Var = this.M;
                            long j25 = sg3Var.h;
                            if (j25 != j3) {
                                long j26 = j25 + sg3Var.b;
                                sg3Var.h = j26;
                                long j27 = sg3Var.g;
                                if (j27 != j3 && j26 > j27) {
                                    sg3Var.h = j27;
                                }
                                sg3Var.l = j3;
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
                    av8Var2 = this.b0;
                    if (av8Var2.p != z7) {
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
                av8Var2 = this.b0;
                if (av8Var2.p != z7) {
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
        av8Var = this.b0;
        if (av8Var.e != 2) {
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
        av8Var2 = this.b0;
        if (av8Var2.p != z7) {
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
            s(false);
        }
    }

    public final void h(y57 y57Var, int i, boolean z, long j) {
        pq9 pq9Var = this.a[i];
        boolean j2 = pq9Var.j();
        qi0 qi0Var = pq9Var.a;
        if (j2) {
            return;
        }
        boolean z2 = y57Var == this.K.i;
        sw6 sw6Var = y57Var.o;
        oq9 oq9Var = ((oq9[]) sw6Var.c)[i];
        id4 id4Var = ((id4[]) sw6Var.d)[i];
        boolean z3 = s0() && this.b0.e == 3;
        boolean z4 = !z && z3;
        this.o0++;
        o9a o9aVar = y57Var.c[i];
        long j3 = y57Var.p;
        sb7 sb7Var = y57Var.g.a;
        qi0 qi0Var2 = pq9Var.c;
        int length = id4Var != null ? id4Var.length() : 0;
        ew4[] ew4VarArr = new ew4[length];
        for (int i2 = 0; i2 < length; i2++) {
            id4Var.getClass();
            ew4VarArr[i2] = id4Var.i(i2);
        }
        byte b = pq9Var.d;
        vg3 vg3Var = this.y;
        if (b == 0 || b == 2 || b == 5) {
            pq9Var.e = true;
            nif.q(qi0Var.n == 0);
            qi0Var.d = oq9Var;
            qi0Var.K = sb7Var;
            qi0Var.n = (byte) 1;
            qi0Var.q(z4, z2);
            qi0Var.C(ew4VarArr, o9aVar, j, j3, sb7Var);
            qi0Var.D(j, z4, true);
            vg3Var.f(qi0Var);
        } else {
            pq9Var.f = true;
            qi0Var2.getClass();
            nif.q(qi0Var2.n == 0);
            qi0Var2.d = oq9Var;
            qi0Var2.K = sb7Var;
            qi0Var2.n = (byte) 1;
            qi0Var2.q(z4, z2);
            qi0Var2.C(ew4VarArr, o9aVar, j, j3, sb7Var);
            qi0Var2.D(j, z4, true);
            vg3Var.f(qi0Var2);
        }
        zc4 zc4Var = new zc4(this);
        qi0 d = pq9Var.d(y57Var);
        d.getClass();
        d.d(11, zc4Var);
        if (z3 && z2) {
            pq9Var.p();
        }
    }

    public final void h0(bv8 bv8Var) {
        this.h.i(16);
        vg3 vg3Var = this.y;
        vg3Var.b(bv8Var);
        bv8 j = vg3Var.j();
        v(j, j.a, true, true);
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i;
        fzb fzbVar;
        int i2;
        y57 y57Var;
        sb7 sb7Var;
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
                    W((ed4) message.obj);
                    break;
                case 4:
                    h0((bv8) message.obj);
                    break;
                case 5:
                    this.V = (tfa) message.obj;
                    break;
                case 6:
                    v0(false, true);
                    break;
                case 7:
                    J((kv2) message.obj);
                    return true;
                case 8:
                    u((x57) message.obj);
                    break;
                case 9:
                    p((x57) message.obj);
                    break;
                case 10:
                    this.d.i((wkc) message.obj);
                    M();
                    break;
                case 11:
                    j0(message.arg1);
                    break;
                case 12:
                    m0(message.arg1 != 0);
                    break;
                case 13:
                    d0(message.arg1 != 0, (kv2) message.obj);
                    break;
                case 14:
                    Y((aw8) message.obj);
                    break;
                case 15:
                    Z((aw8) message.obj);
                    break;
                case 16:
                    bv8 bv8Var = (bv8) message.obj;
                    v(bv8Var, bv8Var.a, true, false);
                    break;
                case 17:
                    f0((ad4) message.obj);
                    break;
                case 18:
                    b((ad4) message.obj, message.arg1);
                    break;
                case 19:
                    H((bd4) message.obj);
                    break;
                case 20:
                    L(message.arg1, message.arg2, (w1b) message.obj);
                    break;
                case 21:
                    n0((w1b) message.obj);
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
                    i0((fc4) message.obj);
                    break;
                case 29:
                    I();
                    break;
                case v18.S /* 30 */:
                    Pair pair = (Pair) message.obj;
                    q0(pair.first, (kv2) pair.second);
                    break;
                case 31:
                    b0((e10) message.obj, message.arg1 != 0);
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
                    p0((jyc) message.obj);
                    break;
                case 36:
                    k0(((Boolean) message.obj).booleanValue());
                    break;
                case 37:
                    this.Y = false;
                    ed4 ed4Var = this.Z;
                    if (ed4Var != null) {
                        W(ed4Var);
                        this.Z = null;
                        break;
                    }
                    break;
                case 38:
                    l0((vba) message.obj);
                    break;
                case 39:
                    e0((yc4) message.obj);
                    break;
                case 40:
                    c0(message.arg1);
                    break;
                default:
                    return false;
            }
        } catch (dc4 e) {
            e = e;
            byte b = e.d;
            a67 a67Var = this.K;
            if (b == 1 && e.r == null) {
                pq9 pq9Var = this.a[e.f];
                y57 y57Var2 = a67Var.i;
                while (true) {
                    if (y57Var2 == null) {
                        y57Var2 = a67Var.d();
                        break;
                    }
                    if (pq9Var.i(y57Var2)) {
                        break;
                    }
                    y57Var2 = y57Var2.m;
                }
                if (y57Var2 != null) {
                    e = e.a(y57Var2.g.a);
                }
            }
            int i4 = e.f;
            byte b2 = e.d;
            fzb fzbVar2 = this.h;
            if (b2 == 1 && (sb7Var = e.r) != null && z(i4, sb7Var)) {
                this.y0 = true;
                e();
                y57 k = a67Var.k(i4);
                y57 y57Var3 = a67Var.i;
                if (y57Var3 != k) {
                    while (y57Var3 != null) {
                        y57 y57Var4 = y57Var3.m;
                        if (y57Var4 == k) {
                            break;
                        }
                        y57Var3 = y57Var4;
                    }
                }
                a67Var.s(y57Var3);
                if (this.b0.e != 4) {
                    B();
                    fzbVar2.j(2);
                }
            } else {
                dc4 dc4Var = this.u0;
                if (dc4Var != null) {
                    dc4Var.addSuppressed(e);
                    e = this.u0;
                }
                if (e.d != 1 || a67Var.i == a67Var.f()) {
                    fzbVar = fzbVar2;
                } else {
                    y57 y57Var5 = a67Var.i;
                    while (true) {
                        if (y57Var5 == null) {
                            y57Var5 = a67Var.d();
                            break;
                        }
                        if (y57Var5.g.a.equals(e.r)) {
                            break;
                        }
                        y57Var5 = y57Var5.m;
                    }
                    while (true) {
                        y57Var = a67Var.i;
                        if (y57Var == y57Var5) {
                            break;
                        }
                        a67Var.a();
                    }
                    nif.k(y57Var);
                    D(message.what);
                    z57 z57Var = y57Var.g;
                    sb7 sb7Var2 = z57Var.a;
                    long j = z57Var.b;
                    fzbVar = fzbVar2;
                    this.b0 = w(sb7Var2, j, z57Var.d, j, true, 0);
                }
                if (e.s && (this.u0 == null || (i2 = e.a) == 5004 || i2 == 5003)) {
                    v0e.h("ExoPlayerImplInternal", "Recoverable renderer error", e);
                    if (this.u0 == null) {
                        this.u0 = e;
                    }
                    ezb c = fzbVar.c(25, e);
                    Handler handler = fzbVar.a;
                    Message message2 = c.a;
                    message2.getClass();
                    handler.sendMessageAtFrontOfQueue(message2);
                    c.a();
                } else {
                    v0e.e("ExoPlayerImplInternal", "Playback error", e);
                    v0(true, false);
                    this.b0 = this.b0.f(e);
                }
            }
        } catch (fj0 e2) {
            q(e2, 1002);
        } catch (RuntimeException e3) {
            dc4 dc4Var2 = new dc4(2, e3, ((e3 instanceof IllegalStateException) || (e3 instanceof IllegalArgumentException)) ? 1004 : 1000);
            v0e.e("ExoPlayerImplInternal", "Playback error", dc4Var2);
            v0(true, false);
            this.b0 = this.b0.f(dc4Var2);
        } catch (lb3 e4) {
            q(e4, e4.a);
        } catch (md8 e5) {
            boolean z2 = e5.a;
            byte b3 = e5.b;
            if (b3 == 1) {
                i = z2 ? 3001 : 3003;
            } else {
                if (b3 == 4) {
                    i = z2 ? 3002 : 3004;
                }
                q(e5, r3);
            }
            r3 = i;
            q(e5, r3);
        } catch (ww3 e6) {
            q(e6, e6.a);
        } catch (IOException e7) {
            q(e7, 2000);
        }
        D(message.what);
        return true;
    }

    public final void i(long j, boolean[] zArr) {
        pq9[] pq9VarArr;
        fd4 fd4Var;
        long j2;
        nif.q(!y());
        y57 d = this.K.d();
        sw6 sw6Var = d.o;
        int i = 0;
        while (true) {
            pq9VarArr = this.a;
            if (i >= pq9VarArr.length) {
                break;
            }
            if (!sw6Var.r(i)) {
                pq9VarArr[i].n();
            }
            i++;
        }
        int i2 = 0;
        while (i2 < pq9VarArr.length) {
            if (!sw6Var.r(i2) || pq9VarArr[i2].i(d)) {
                fd4Var = this;
                j2 = j;
            } else {
                fd4Var = this;
                j2 = j;
                fd4Var.h(d, i2, zArr[i2], j2);
            }
            i2++;
            this = fd4Var;
            j = j2;
        }
    }

    public final void i0(fc4 fc4Var) {
        this.w0 = fc4Var;
        uac uacVar = this.b0.a;
        a67 a67Var = this.K;
        a67Var.getClass();
        fc4Var.getClass();
        if (a67Var.q.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < a67Var.q.size(); i++) {
            ((y57) a67Var.q.get(i)).i();
        }
        a67Var.q = arrayList;
        a67Var.m = null;
        a67Var.p();
    }

    public final long j(uac uacVar, Object obj, long j) {
        rac racVar = this.w;
        int i = uacVar.g(obj, racVar).c;
        tac tacVar = this.s;
        uacVar.n(i, tacVar);
        if (tacVar.e != -9223372036854775807L && tacVar.a() && tacVar.h) {
            return ovc.X(ovc.G(tacVar.f) - tacVar.e) - (j + racVar.e);
        }
        return -9223372036854775807L;
    }

    public final void j0(int i) {
        this.j0 = i;
        uac uacVar = this.b0.a;
        a67 a67Var = this.K;
        a67Var.g = i;
        int w = a67Var.w(uacVar);
        if ((w & 1) != 0) {
            U(true);
        } else if ((w & 2) != 0) {
            e();
        }
        s(false);
    }

    public final Pair k(uac uacVar) {
        long j = 0;
        if (uacVar.p()) {
            return Pair.create(av8.u, 0L);
        }
        int a = uacVar.a(this.k0);
        Pair i = uacVar.i(this.s, this.w, a, -9223372036854775807L);
        sb7 u = this.K.u(this.b0, uacVar, i.first, 0L, true, false);
        long longValue = ((Long) i.second).longValue();
        if (u.c()) {
            Object obj = u.a;
            rac racVar = this.w;
            uacVar.g(obj, racVar);
            if (u.c == racVar.e(u.b)) {
                ha haVar = ha.c;
            }
        } else {
            j = longValue;
        }
        return Pair.create(u, Long.valueOf(j));
    }

    public final void k0(boolean z) {
        if (!z) {
            ed4 ed4Var = this.Z;
            fzb fzbVar = this.h;
            if (ed4Var != null && this.Y && !fzbVar.a.hasMessages(37)) {
                this.a0++;
            }
            int i = this.a0;
            if (i > 0) {
                this.R.f(new k43((Object) this, i, (byte) 8));
            }
            this.a0 = 0;
            this.Y = false;
            fzbVar.i(37);
            ed4 ed4Var2 = this.Z;
            if (ed4Var2 != null) {
                W(ed4Var2);
                this.Z = null;
                this.Y = false;
            }
        }
        this.X = z;
        c();
    }

    public final long l(y57 y57Var, int i) {
        if (y57Var == null) {
            return 0L;
        }
        if (y57Var.e) {
            pq9[] pq9VarArr = this.a;
            if (pq9VarArr[i].i(y57Var)) {
                qi0 d = pq9VarArr[i].d(y57Var);
                Objects.requireNonNull(d);
                return d.y;
            }
        }
        return y57Var.p;
    }

    public final void l0(vba vbaVar) {
        this.W = vbaVar;
        c();
    }

    public final long m(long j) {
        y57 y57Var = this.K.l;
        if (y57Var == null) {
            return 0L;
        }
        return Math.max(0L, j - (this.q0 - y57Var.p));
    }

    public final void m0(boolean z) {
        this.k0 = z;
        uac uacVar = this.b0.a;
        a67 a67Var = this.K;
        a67Var.h = z;
        int w = a67Var.w(uacVar);
        if ((w & 1) != 0) {
            U(true);
        } else if ((w & 2) != 0) {
            e();
        }
        s(false);
    }

    public final void n(int i) {
        av8 av8Var = this.b0;
        A0(i, av8Var.n, av8Var.m, av8Var.l);
    }

    public final void n0(w1b w1bVar) {
        this.c0.a(1);
        fc7 fc7Var = this.L;
        int size = fc7Var.c.size();
        if (w1bVar.c() != size) {
            w1bVar = w1bVar.a().b(0, size);
        }
        fc7Var.k = w1bVar;
        t(fc7Var.b(), false);
    }

    public final void o() {
        r0(this.z0);
    }

    public final void o0(int i) {
        av8 av8Var = this.b0;
        if (av8Var.e != i) {
            if (i != 2) {
                this.v0 = -9223372036854775807L;
            }
            if (i != 3 && av8Var.p) {
                av8Var = av8Var.i(false);
                this.b0 = av8Var;
            }
            this.b0 = av8Var.h(i);
        }
    }

    public final void p(x57 x57Var) {
        a67 a67Var = this.K;
        y57 y57Var = a67Var.l;
        if (y57Var != null && y57Var.a == x57Var) {
            a67Var.r(this.q0);
            B();
            return;
        }
        y57 y57Var2 = a67Var.m;
        if (y57Var2 == null || y57Var2.a != x57Var) {
            return;
        }
        C();
    }

    public final void p0(jyc jycVar) {
        for (pq9 pq9Var : this.a) {
            qi0 qi0Var = pq9Var.a;
            byte b = qi0Var.b;
            if (b == 2 || b == 4) {
                qi0Var.d(7, jycVar);
                qi0 qi0Var2 = pq9Var.c;
                if (qi0Var2 != null) {
                    qi0Var2.d(7, jycVar);
                }
            }
        }
    }

    public final void q(IOException iOException, int i) {
        dc4 dc4Var = new dc4(0, iOException, i);
        y57 y57Var = this.K.i;
        if (y57Var != null) {
            dc4Var = dc4Var.a(y57Var.g.a);
        }
        v0e.e("ExoPlayerImplInternal", "Playback error", dc4Var);
        v0(false, false);
        this.b0 = this.b0.f(dc4Var);
    }

    public final void q0(Object obj, kv2 kv2Var) {
        for (pq9 pq9Var : this.a) {
            qi0 qi0Var = pq9Var.a;
            if (qi0Var.b == 2) {
                byte b = pq9Var.d;
                if (b == 5 || b == 3 || b == 1) {
                    qi0 qi0Var2 = pq9Var.c;
                    qi0Var2.getClass();
                    qi0Var2.d(1, obj);
                } else {
                    qi0Var.d(1, obj);
                }
            }
        }
        int i = this.b0.e;
        if (i == 3 || i == 2) {
            this.h.j(2);
        }
        if (kv2Var != null) {
            kv2Var.e();
        }
    }

    @Override // w57
    public final void r(x57 x57Var) {
        this.h.c(8, x57Var).b();
    }

    public final void r0(float f) {
        this.z0 = f;
        float f2 = f * this.T.g;
        for (pq9 pq9Var : this.a) {
            qi0 qi0Var = pq9Var.a;
            if (qi0Var.b == 1) {
                qi0Var.d(2, Float.valueOf(f2));
                qi0 qi0Var2 = pq9Var.c;
                if (qi0Var2 != null) {
                    qi0Var2.d(2, Float.valueOf(f2));
                }
            }
        }
    }

    public final void s(boolean z) {
        y57 y57Var = this.K.l;
        sb7 sb7Var = y57Var == null ? this.b0.b : y57Var.g.a;
        boolean equals = this.b0.k.equals(sb7Var);
        if (!equals) {
            this.b0 = this.b0.c(sb7Var);
        }
        av8 av8Var = this.b0;
        av8Var.q = y57Var == null ? av8Var.s : y57Var.d();
        av8 av8Var2 = this.b0;
        av8Var2.r = m(av8Var2.q);
        if ((!equals || z) && y57Var != null && y57Var.e) {
            y0(y57Var.g.a, y57Var.o);
        }
    }

    public final boolean s0() {
        av8 av8Var = this.b0;
        return av8Var.l && av8Var.n == 0;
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
    public final void t(uac uacVar, boolean z) {
        a67 a67Var;
        boolean z2;
        sb7 sb7Var;
        long j;
        uac uacVar2;
        tac tacVar;
        long j2;
        int i;
        long j3;
        int i2;
        boolean z3;
        boolean z4;
        boolean z5;
        int i3;
        boolean z6;
        av8 av8Var;
        rac racVar;
        boolean z7;
        a67 a67Var2;
        long j4;
        uac uacVar3;
        long j5;
        long j6;
        int i4;
        uac uacVar4;
        dd4 dd4Var;
        int i5;
        long longValue;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        uac uacVar5;
        sb7 sb7Var2;
        pq9[] pq9VarArr;
        a67 a67Var3;
        boolean z12;
        long j7;
        long j8;
        av8 av8Var2 = this.b0;
        ed4 ed4Var = this.p0;
        a67 a67Var4 = this.K;
        int i6 = this.j0;
        boolean z13 = this.k0;
        tac tacVar2 = this.s;
        rac racVar2 = this.w;
        boolean z14 = this.U;
        if (uacVar.p()) {
            sb7 sb7Var3 = av8.u;
            boolean z15 = (sb7Var3.equals(av8Var2.b) && av8Var2.s == 0) ? false : true;
            uacVar3 = uacVar;
            dd4Var = new dd4(sb7Var3, 0L, -9223372036854775807L, false, true, false, z15, z15 && z && !av8Var2.a.p() && !av8Var2.a.g(av8Var2.b.a, racVar2).f, 4);
        } else {
            sb7 sb7Var4 = av8Var2.b;
            Object obj = sb7Var4.a;
            uac uacVar6 = av8Var2.a;
            if (uacVar6.p() || uacVar6.g(sb7Var4.a, racVar2).f) {
                a67Var = a67Var4;
                z2 = true;
            } else {
                a67Var = a67Var4;
                z2 = false;
            }
            long j9 = (av8Var2.b.c() || z2) ? av8Var2.c : av8Var2.s;
            if (ed4Var != null) {
                sb7Var = sb7Var4;
                j = 1;
                uacVar2 = uacVar;
                Pair R = R(uacVar2, ed4Var, true, i6, z13, tacVar2, racVar2);
                if (R == null) {
                    i = uacVar2.a(z13);
                    longValue = j9;
                    z11 = true;
                    z10 = false;
                    z9 = false;
                } else {
                    long j10 = ed4Var.c;
                    Object obj2 = R.first;
                    if (j10 == -9223372036854775807L) {
                        i = uacVar2.g(obj2, racVar2).c;
                        longValue = j9;
                        z8 = false;
                    } else {
                        longValue = ((Long) R.second).longValue();
                        obj = obj2;
                        i = -1;
                        z8 = true;
                    }
                    z9 = av8Var2.e == 4;
                    z10 = z8;
                    z11 = false;
                }
                z4 = z11;
                z5 = z10;
                z3 = z9;
                i2 = -1;
                long j11 = longValue;
                tacVar = tacVar2;
                j2 = j11;
            } else {
                sb7Var = sb7Var4;
                j = 1;
                uacVar2 = uacVar;
                if (av8Var2.a.p()) {
                    i = uacVar2.a(z13);
                    tacVar = tacVar2;
                } else if (uacVar2.b(obj) == -1) {
                    int S = S(tacVar2, racVar2, i6, z13, obj, av8Var2.a, uacVar2);
                    tacVar = tacVar2;
                    uacVar2 = uacVar2;
                    racVar2 = racVar2;
                    if (S == -1) {
                        i3 = uacVar2.a(z13);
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
                    tacVar = tacVar2;
                    if (j9 == -9223372036854775807L) {
                        int i7 = uacVar2.g(obj, racVar2).c;
                        obj = obj;
                        i = i7;
                    } else if (z2) {
                        av8Var2.a.g(sb7Var.a, racVar2);
                        if (av8Var2.a.m(racVar2.c, tacVar, 0L).m == av8Var2.a.b(sb7Var.a)) {
                            Pair i8 = uacVar2.i(tacVar, racVar2, uacVar2.g(obj, racVar2).c, j9 + racVar2.e);
                            obj = i8.first;
                            j3 = ((Long) i8.second).longValue();
                        } else if (uacVar2.g(obj, racVar2).d != -9223372036854775807L) {
                            j3 = ovc.k(j9, 0L, racVar2.d - 1);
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
                Pair i9 = uacVar2.i(tacVar, racVar2, i, -9223372036854775807L);
                obj = i9.first;
                j2 = ((Long) i9.second).longValue();
                av8Var = av8Var2;
                racVar = racVar2;
                z7 = z14;
                a67Var2 = a67Var;
                j4 = -9223372036854775807L;
            } else {
                av8Var = av8Var2;
                racVar = racVar2;
                z7 = z14;
                a67Var2 = a67Var;
                j4 = j2;
            }
            Object obj3 = obj;
            sb7 u = a67Var2.u(av8Var, uacVar, obj3, j2, z7, z2);
            av8 av8Var3 = av8Var;
            uacVar3 = uacVar;
            int i10 = u.e;
            boolean z16 = i10 == i2 || ((i5 = sb7Var.e) != i2 && i10 >= i5);
            boolean equals = sb7Var.a.equals(obj3);
            boolean z17 = equals && !sb7Var.c() && !u.c() && z16;
            if (!z2 && j9 == j4) {
                Object obj4 = sb7Var.a;
                int i11 = sb7Var.b;
                if (obj4.equals(u.a)) {
                    uacVar3.g(u.a, racVar);
                    if (sb7Var.c()) {
                        racVar.g(i11);
                    }
                    if (u.c()) {
                        racVar.g(u.b);
                    }
                }
            }
            if (z17) {
                u = sb7Var;
            }
            if (!u.c()) {
                if (equals && sb7Var.c()) {
                    uacVar3.g(obj3, racVar).getClass();
                    fa a = ha.c.a(sb7Var.b);
                    a.getClass();
                    long j12 = av8Var3.c;
                    if (j12 == -9223372036854775807L || 0 > j12) {
                        int i12 = a.a;
                        int i13 = sb7Var.c;
                        if (i12 > i13 && a.d[i13] == 2) {
                            long j13 = uacVar3.g(obj3, racVar).d;
                            j5 = j13 != -9223372036854775807L ? Math.min(j13 - j, j2) : j2;
                            j6 = j5;
                        }
                    }
                }
                j5 = j2;
                j6 = j4;
            } else if (u.equals(sb7Var)) {
                j6 = j4;
                j5 = av8Var3.s;
            } else {
                uacVar3.g(u.a, racVar);
                if (u.c == racVar.e(u.b)) {
                    ha haVar = ha.c;
                }
                j6 = j4;
                j5 = 0;
            }
            boolean z18 = (u.equals(av8Var3.b) && j5 == av8Var3.s) ? false : true;
            int i14 = uacVar3.b(av8Var3.b.a) == -1 ? 4 : 3;
            Object obj5 = u.a;
            Object obj6 = av8Var3.b.a;
            boolean equals2 = obj5.equals(obj6);
            uac uacVar7 = obj6;
            if (equals2) {
                uacVar7 = obj6;
                if (u.b != -1) {
                    uacVar3.g(u.a, racVar).getClass();
                    fa a2 = ha.c.a(u.b);
                    int i15 = u.c;
                    int[] iArr = a2.d;
                    if (i15 < iArr.length) {
                        int i16 = iArr[i15];
                        uacVar7 = i15;
                    }
                    i4 = 0;
                    uacVar4 = i15;
                    dd4Var = new dd4(u, j5, j6, z3, z4, z5, z18, (z18 || !z || av8Var3.a.p() || av8Var3.a.g(av8Var3.b.a, racVar).f) ? false : true, i4);
                }
            }
            i4 = i14;
            uacVar4 = uacVar7;
            dd4Var = new dd4(u, j5, j6, z3, z4, z5, z18, (z18 || !z || av8Var3.a.p() || av8Var3.a.g(av8Var3.b.a, racVar).f) ? false : true, i4);
        }
        sb7 sb7Var5 = dd4Var.a;
        long j14 = dd4Var.b;
        try {
            if (dd4Var.e) {
                if (this.b0.e != 1) {
                    o0(4);
                }
                N(false, false, false, true);
            }
            pq9[] pq9VarArr2 = this.a;
            int length = pq9VarArr2.length;
            int i17 = 0;
            uac uacVar8 = uacVar4;
            while (i17 < length) {
                pq9 pq9Var = pq9VarArr2[i17];
                qi0 qi0Var = pq9Var.a;
                boolean equals3 = qi0Var.J.equals(uacVar3);
                if (equals3 == 0) {
                    qi0Var.J = uacVar3;
                    qi0Var.J();
                    qi0Var.z();
                }
                qi0 qi0Var2 = pq9Var.c;
                if (qi0Var2 != null && !qi0Var2.J.equals(uacVar3)) {
                    qi0Var2.J = uacVar3;
                    qi0Var2.J();
                    qi0Var2.z();
                }
                i17++;
                uacVar8 = equals3;
            }
            try {
                if (dd4Var.g) {
                    uac uacVar9 = uacVar3;
                    if (!uacVar9.p()) {
                        try {
                            for (y57 y57Var = this.K.i; y57Var != null; y57Var = y57Var.m) {
                                if (y57Var.g.a.equals(sb7Var5)) {
                                    y57Var.g = this.K.l(uacVar9, y57Var.g);
                                }
                            }
                            sb7Var2 = sb7Var5;
                            try {
                                j14 = X(sb7Var2, j14, y(), dd4Var.d);
                                av8 av8Var4 = this.b0;
                                sb7 sb7Var6 = sb7Var2;
                                C0(uacVar, sb7Var6, av8Var4.a, av8Var4.b, !dd4Var.f ? j14 : -9223372036854775807L, false);
                                if (!dd4Var.g || dd4Var.c != this.b0.c) {
                                    long j15 = dd4Var.c;
                                    z12 = dd4Var.h;
                                    if (z12) {
                                        j7 = this.b0.d;
                                        j8 = j14;
                                    } else {
                                        j8 = j14;
                                        j7 = j8;
                                    }
                                    this.b0 = w(sb7Var6, j8, j15, j7, z12, dd4Var.i);
                                }
                                O();
                                Q(uacVar, this.b0.a);
                                this.b0 = this.b0.j(uacVar);
                                if (!uacVar.p()) {
                                    this.p0 = null;
                                }
                                s(false);
                                this.h.j(2);
                            } catch (Throwable th) {
                                th = th;
                                j14 = j14;
                                uacVar5 = uacVar9;
                                av8 av8Var5 = this.b0;
                                uac uacVar10 = av8Var5.a;
                                sb7 sb7Var7 = av8Var5.b;
                                sb7 sb7Var8 = sb7Var2;
                                C0(uacVar5, sb7Var8, uacVar10, sb7Var7, !dd4Var.f ? j14 : -9223372036854775807L, false);
                                if (!dd4Var.g) {
                                }
                                long j16 = dd4Var.c;
                                boolean z19 = dd4Var.h;
                                this.b0 = w(sb7Var8, j14, j16, !z19 ? j14 : this.b0.d, z19, dd4Var.i);
                                O();
                                Q(uacVar5, this.b0.a);
                                this.b0 = this.b0.j(uacVar5);
                                if (!uacVar5.p()) {
                                }
                                s(false);
                                this.h.j(2);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            sb7Var2 = sb7Var5;
                        }
                    }
                } else {
                    try {
                        long[] jArr = new long[this.a.length];
                        int i18 = 0;
                        while (true) {
                            pq9VarArr = this.a;
                            if (i18 >= pq9VarArr.length) {
                                break;
                            }
                            jArr[i18] = l(this.K.j[i18], i18);
                            i18++;
                        }
                        long[] jArr2 = new long[pq9VarArr.length];
                        int i19 = 0;
                        while (true) {
                            int length2 = this.a.length;
                            a67Var3 = this.K;
                            if (i19 >= length2) {
                                break;
                            }
                            jArr2[i19] = l(a67Var3.k[i19], i19);
                            i19++;
                        }
                        int x = a67Var3.x(uacVar3, this.q0, jArr, jArr2);
                        if ((x & 1) != 0) {
                            U(false);
                        } else if ((x & 2) != 0) {
                            e();
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        uacVar8 = uacVar3;
                        uacVar5 = uacVar8;
                        sb7Var2 = sb7Var5;
                        av8 av8Var52 = this.b0;
                        uac uacVar102 = av8Var52.a;
                        sb7 sb7Var72 = av8Var52.b;
                        sb7 sb7Var82 = sb7Var2;
                        C0(uacVar5, sb7Var82, uacVar102, sb7Var72, !dd4Var.f ? j14 : -9223372036854775807L, false);
                        if (!dd4Var.g || dd4Var.c != this.b0.c) {
                            long j162 = dd4Var.c;
                            boolean z192 = dd4Var.h;
                            this.b0 = w(sb7Var82, j14, j162, !z192 ? j14 : this.b0.d, z192, dd4Var.i);
                        }
                        O();
                        Q(uacVar5, this.b0.a);
                        this.b0 = this.b0.j(uacVar5);
                        if (!uacVar5.p()) {
                            this.p0 = null;
                        }
                        s(false);
                        this.h.j(2);
                        throw th;
                    }
                }
                sb7Var2 = sb7Var5;
                av8 av8Var42 = this.b0;
                sb7 sb7Var62 = sb7Var2;
                C0(uacVar, sb7Var62, av8Var42.a, av8Var42.b, !dd4Var.f ? j14 : -9223372036854775807L, false);
                if (!dd4Var.g) {
                }
                long j152 = dd4Var.c;
                z12 = dd4Var.h;
                if (z12) {
                }
                this.b0 = w(sb7Var62, j8, j152, j7, z12, dd4Var.i);
                O();
                Q(uacVar, this.b0.a);
                this.b0 = this.b0.j(uacVar);
                if (!uacVar.p()) {
                }
                s(false);
                this.h.j(2);
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Throwable th5) {
            th = th5;
            uacVar5 = uacVar3;
        }
    }

    public final boolean t0(uac uacVar, sb7 sb7Var) {
        if (sb7Var.c() || uacVar.p()) {
            return false;
        }
        int i = uacVar.g(sb7Var.a, this.w).c;
        tac tacVar = this.s;
        uacVar.n(i, tacVar);
        return tacVar.a() && tacVar.h && tacVar.e != -9223372036854775807L;
    }

    public final void u(x57 x57Var) {
        y57 y57Var;
        fd4 fd4Var;
        a67 a67Var = this.K;
        y57 y57Var2 = a67Var.l;
        vg3 vg3Var = this.y;
        if (y57Var2 == null || y57Var2.a != x57Var) {
            int i = 0;
            while (true) {
                if (i >= a67Var.q.size()) {
                    y57Var = null;
                    break;
                }
                y57Var = (y57) a67Var.q.get(i);
                if (y57Var.a == x57Var) {
                    break;
                } else {
                    i++;
                }
            }
            if (y57Var != null) {
                nif.q(!y57Var.e);
                float f = vg3Var.j().a;
                av8 av8Var = this.b0;
                y57Var.f(f, av8Var.a, av8Var.l);
                y57 y57Var3 = a67Var.m;
                if (y57Var3 == null || y57Var3.a != x57Var) {
                    return;
                }
                C();
                return;
            }
            return;
        }
        y57Var2.getClass();
        if (!y57Var2.e) {
            float f2 = vg3Var.j().a;
            av8 av8Var2 = this.b0;
            y57Var2.f(f2, av8Var2.a, av8Var2.l);
        }
        y0(y57Var2.g.a, y57Var2.o);
        if (y57Var2 == a67Var.i) {
            P(y57Var2.g.b, true);
            nif.q(!y());
            i(a67Var.d().e(), new boolean[this.a.length]);
            a0(y57Var2);
            av8 av8Var3 = this.b0;
            sb7 sb7Var = av8Var3.b;
            long j = y57Var2.g.b;
            fd4Var = this;
            fd4Var.b0 = w(sb7Var, j, av8Var3.c, j, false, 5);
        } else {
            fd4Var = this;
        }
        fd4Var.B();
    }

    public final void u0() {
        y57 y57Var = this.K.i;
        if (y57Var == null) {
            return;
        }
        sw6 sw6Var = y57Var.o;
        int i = 0;
        while (true) {
            pq9[] pq9VarArr = this.a;
            if (i >= pq9VarArr.length) {
                return;
            }
            if (sw6Var.r(i)) {
                pq9VarArr[i].p();
            }
            i++;
        }
    }

    public final void v(bv8 bv8Var, float f, boolean z, boolean z2) {
        int i;
        if (z) {
            if (z2) {
                this.c0.a(1);
            }
            this.b0 = this.b0.g(bv8Var);
        }
        float f2 = bv8Var.a;
        y57 y57Var = this.K.i;
        while (true) {
            i = 0;
            if (y57Var == null) {
                break;
            }
            id4[] id4VarArr = (id4[]) y57Var.o.d;
            int length = id4VarArr.length;
            while (i < length) {
                id4 id4Var = id4VarArr[i];
                if (id4Var != null) {
                    id4Var.q(f2);
                }
                i++;
            }
            y57Var = y57Var.m;
        }
        pq9[] pq9VarArr = this.a;
        int length2 = pq9VarArr.length;
        while (i < length2) {
            pq9 pq9Var = pq9VarArr[i];
            float f3 = bv8Var.a;
            pq9Var.a.E(f, f3);
            qi0 qi0Var = pq9Var.c;
            if (qi0Var != null) {
                qi0Var.E(f, f3);
            }
            i++;
        }
    }

    public final void v0(boolean z, boolean z2) {
        N(z || !this.l0, false, true, false);
        this.c0.a(z2 ? 1 : 0);
        ug3 ug3Var = this.f;
        ConcurrentHashMap concurrentHashMap = ug3Var.p;
        wv8 wv8Var = this.O;
        tg3 tg3Var = (tg3) concurrentHashMap.get(wv8Var);
        if (tg3Var != null) {
            int i = tg3Var.a - 1;
            tg3Var.a = i;
            if (i == 0) {
                concurrentHashMap.remove(wv8Var);
                ug3Var.d();
            }
        }
        this.T.c(1, this.b0.l);
        o0(1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final av8 w(sb7 sb7Var, long j, long j2, long j3, boolean z, int i) {
        hp9 hp9Var;
        y57 y57Var;
        boolean z2;
        this.t0 = (!this.t0 && j == this.b0.s && sb7Var.equals(this.b0.b)) ? false : true;
        O();
        av8 av8Var = this.b0;
        okc okcVar = av8Var.h;
        sw6 sw6Var = av8Var.i;
        List list = av8Var.j;
        if (this.L.l) {
            y57 y57Var2 = this.K.i;
            if (y57Var2 == null) {
                okcVar = okc.d;
                sw6Var = this.e;
            } else {
                okcVar = y57Var2.n;
                sw6Var = y57Var2.o;
            }
            id4[] id4VarArr = (id4[]) sw6Var.d;
            sz5 sz5Var = new sz5(4);
            boolean z3 = false;
            for (id4 id4Var : id4VarArr) {
                if (id4Var != null) {
                    es7 es7Var = id4Var.i(0).m;
                    if (es7Var == null) {
                        sz5Var.c(new es7(new cs7[0]));
                    } else {
                        sz5Var.c(es7Var);
                        z3 = true;
                    }
                }
            }
            if (z3) {
                hp9Var = sz5Var.g();
            } else {
                xu4 xu4Var = uz5.b;
                hp9Var = hp9.e;
            }
            list = hp9Var;
            if (y57Var2 != null) {
                z57 z57Var = y57Var2.g;
                if (z57Var.d != j2) {
                    y57Var2.g = z57Var.a(j2);
                }
            }
            pq9[] pq9VarArr = this.a;
            if (!y() && (y57Var = this.K.i) != null) {
                sw6 sw6Var2 = y57Var.o;
                int i2 = 0;
                boolean z4 = false;
                while (true) {
                    if (i2 >= pq9VarArr.length) {
                        z2 = true;
                        break;
                    }
                    if (sw6Var2.r(i2)) {
                        if (pq9VarArr[i2].a.b != 1) {
                            z2 = false;
                            break;
                        }
                        if (((oq9[]) sw6Var2.c)[i2].a != 0) {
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
        } else if (!sb7Var.equals(av8Var.b)) {
            okcVar = okc.d;
            sw6Var = this.e;
            xu4 xu4Var2 = uz5.b;
            list = hp9.e;
        }
        sw6 sw6Var3 = sw6Var;
        List list2 = list;
        okc okcVar2 = okcVar;
        if (z) {
            cd4 cd4Var = this.c0;
            if (!cd4Var.d || cd4Var.e == 5) {
                cd4Var.a = true;
                cd4Var.d = true;
                cd4Var.e = i;
            } else {
                nif.f(i == 5);
            }
        }
        av8 av8Var2 = this.b0;
        return av8Var2.d(sb7Var, j, j2, j3, m(av8Var2.q), okcVar2, sw6Var3, list2);
    }

    public final void w0() {
        vg3 vg3Var = this.y;
        vg3Var.b = false;
        ji2 ji2Var = (ji2) vg3Var.c;
        if (ji2Var.c) {
            ji2Var.a(ji2Var.p());
            ji2Var.c = false;
        }
        for (pq9 pq9Var : this.a) {
            qi0 qi0Var = pq9Var.c;
            qi0 qi0Var2 = pq9Var.a;
            if (pq9.k(qi0Var2)) {
                pq9.b(qi0Var2);
            }
            if (qi0Var != null && qi0Var.n != 0) {
                pq9.b(qi0Var);
            }
        }
    }

    public final void x0() {
        y57 y57Var = this.K.l;
        boolean z = this.i0 || (y57Var != null && y57Var.a.f());
        av8 av8Var = this.b0;
        if (z != av8Var.g) {
            this.b0 = av8Var.b(z);
        }
    }

    public final boolean y() {
        for (int i = 0; i < this.a.length; i++) {
            a67 a67Var = this.K;
            if (a67Var.i != a67Var.j[i]) {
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
    public final void y0(sb7 sb7Var, sw6 sw6Var) {
        boolean z;
        int length;
        int i;
        y57 y57Var = this.K.l;
        y57Var.getClass();
        m(y57Var.d());
        if (t0(this.b0.a, y57Var.g.a)) {
            long j = this.M.h;
        }
        uac uacVar = this.b0.a;
        float f = this.y.j().a;
        boolean z2 = this.b0.l;
        id4[] id4VarArr = (id4[]) sw6Var.d;
        ug3 ug3Var = this.f;
        ug3Var.getClass();
        yz5 yz5Var = ug3Var.o;
        wv8 wv8Var = this.O;
        Integer num = (Integer) yz5Var.get(wv8Var.a);
        int intValue = (num == null || num.intValue() == -1) ? ug3Var.l : num.intValue();
        tg3 tg3Var = (tg3) ug3Var.p.get(wv8Var);
        tg3Var.getClass();
        if (intValue == -1) {
            b57 b57Var = uacVar.m(uacVar.g(sb7Var.a, ug3Var.b).c, ug3Var.a, 0L).b.b;
            if (b57Var != null) {
                String scheme = b57Var.a.getScheme();
                if (TextUtils.isEmpty(scheme) || ug3.r.contains(scheme)) {
                    z = true;
                    length = id4VarArr.length;
                    i = 0;
                    int i2 = 0;
                    while (true) {
                        int i3 = 13107200;
                        if (i >= length) {
                            id4 id4Var = id4VarArr[i];
                            if (id4Var != null) {
                                switch (id4Var.c().c) {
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
                                        ce8.d();
                                        break;
                                }
                                return;
                            }
                            i++;
                        } else {
                            intValue = ovc.j(i2, 13107200, 210239488);
                        }
                    }
                }
            }
            z = false;
            length = id4VarArr.length;
            i = 0;
            int i22 = 0;
            while (true) {
                int i32 = 13107200;
                if (i >= length) {
                }
                i++;
            }
        }
        tg3Var.c = intValue;
        ug3Var.d();
    }

    public final boolean z(int i, sb7 sb7Var) {
        a67 a67Var = this.K;
        y57 y57Var = a67Var.k[i];
        if (y57Var == null || !y57Var.g.a.equals(sb7Var)) {
            return false;
        }
        return this.a[i].h(a67Var.k[i]);
    }

    public final void z0(List list, int i, int i2) {
        this.c0.a(1);
        fc7 fc7Var = this.L;
        fc7Var.getClass();
        ArrayList arrayList = fc7Var.c;
        nif.f(i >= 0 && i <= i2 && i2 <= arrayList.size());
        nif.f(list.size() == i2 - i);
        for (int i3 = i; i3 < i2; i3++) {
            ((ec7) arrayList.get(i3)).a.t((g57) list.get(i3 - i));
        }
        t(fc7Var.b(), false);
    }
}
