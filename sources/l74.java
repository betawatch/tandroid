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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class l74 implements Handler.Callback, av6, jhc {
    public static final long x0 = xec.i0(10000);
    public final ArrayList E;
    public final ljb F;
    public final s64 G;
    public final ev6 H;
    public final m17 I;
    public final lc3 J;
    public final short K;
    public final ki8 L;
    public final boolean M;
    public final na3 N;
    public final njb O;
    public final boolean P;
    public final c00 Q;
    public boolean R;
    public l1a S;
    public px9 T;
    public boolean U;
    public boolean V;
    public k74 W;
    public int X;
    public ph8 Y;
    public i74 Z;
    public final zc9[] a;
    public boolean a0;
    public final vg0[] b;
    public boolean b0;
    public final boolean[] c;
    public boolean c0;
    public final ud3 d;
    public boolean d0;
    public final u4c e;
    public long e0;
    public final nc3 f;
    public boolean f0;
    public int g0;
    public final njb h;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public int l0;
    public k74 m0;
    public final vnf n;
    public long n0;
    public long o0;
    public int p0;
    public boolean q0;
    public final Looper r;
    public n64 r0;
    public final pub s;
    public long s0;
    public p64 t0;
    public long u0;
    public boolean v0;
    public final nub w;
    public float w0;
    public final long x;
    public final oc3 y;

    /* JADX WARN: Type inference failed for: r9v5, types: [int, short] */
    public l74(Context context, vg0[] vg0VarArr, vg0[] vg0VarArr2, ud3 ud3Var, u4c u4cVar, nc3 nc3Var, ua3 ua3Var, int i, boolean z, na3 na3Var, l1a l1aVar, lc3 lc3Var, long j, boolean z2, Looper looper, ljb ljbVar, s64 s64Var, ki8 ki8Var, final jhc jhcVar, boolean z3) {
        p64 p64Var = p64.a;
        this.u0 = -9223372036854775807L;
        this.G = s64Var;
        this.d = ud3Var;
        this.e = u4cVar;
        this.f = nc3Var;
        this.g0 = i;
        this.h0 = z;
        this.S = l1aVar;
        this.J = lc3Var;
        this.K = (int) j;
        this.b0 = false;
        this.M = z2;
        this.F = ljbVar;
        this.L = ki8Var;
        this.t0 = p64Var;
        this.N = na3Var;
        this.w0 = 1.0f;
        this.T = px9.b;
        this.R = z3;
        this.s0 = -9223372036854775807L;
        this.e0 = -9223372036854775807L;
        this.x = nc3Var.m;
        mub mubVar = qub.a;
        ph8 k = ph8.k(u4cVar);
        this.Y = k;
        this.Z = new i74(k);
        this.b = new vg0[vg0VarArr.length];
        this.c = new boolean[vg0VarArr.length];
        ud3Var.getClass();
        this.a = new zc9[vg0VarArr.length];
        boolean z4 = false;
        for (int i2 = 0; i2 < vg0VarArr.length; i2++) {
            vg0 vg0Var = vg0VarArr[i2];
            vg0Var.e = i2;
            vg0Var.f = ki8Var;
            vg0Var.h = ljbVar;
            this.b[i2] = vg0Var;
            vg0 vg0Var2 = this.b[i2];
            synchronized (vg0Var2.a) {
                vg0Var2.J = ud3Var;
            }
            vg0 vg0Var3 = vg0VarArr2[i2];
            if (vg0Var3 != null) {
                vg0Var3.e = i2;
                vg0Var3.f = ki8Var;
                vg0Var3.h = ljbVar;
                z4 = true;
            }
            this.a[i2] = new zc9(vg0VarArr[i2], vg0Var3, i2);
        }
        this.P = z4;
        this.y = new oc3(this, ljbVar);
        this.E = new ArrayList();
        this.s = new pub();
        this.w = new nub();
        yye.p(ud3Var.a == null);
        ud3Var.a = this;
        ud3Var.b = ua3Var;
        ud3Var.g = ud3Var.f;
        this.q0 = true;
        njb a = ljbVar.a(looper, null);
        this.O = a;
        this.H = new ev6(na3Var, a, new ou3(this, (byte) 15), vg0VarArr.length);
        this.I = new m17(this, na3Var, a, ki8Var, ua3Var);
        vnf vnfVar = new vnf((byte) 2);
        this.n = vnfVar;
        Looper p = vnfVar.p();
        this.r = p;
        njb a2 = ljbVar.a(p, this);
        this.h = a2;
        this.Q = new c00(context, p, this);
        a2.c(35, new jhc() { // from class: d74
            @Override // jhc
            public final void b(long j2, long j3, ip4 ip4Var, MediaFormat mediaFormat) {
                jhcVar.b(j2, j3, ip4Var, mediaFormat);
                l74.this.b(j2, j3, ip4Var, mediaFormat);
            }
        }).b();
        a2.c(39, new e74(this)).b();
    }

    public static Pair S(qub qubVar, k74 k74Var, boolean z, int i, boolean z2, pub pubVar, nub nubVar) {
        int T;
        qub qubVar2 = k74Var.a;
        if (qubVar.p()) {
            return null;
        }
        qub qubVar3 = qubVar2.p() ? qubVar : qubVar2;
        try {
            Pair i2 = qubVar3.i(pubVar, nubVar, k74Var.b, k74Var.c);
            if (!qubVar.equals(qubVar3)) {
                if (qubVar.b(i2.first) == -1) {
                    if (!z || (T = T(pubVar, nubVar, i, z2, i2.first, qubVar3, qubVar)) == -1) {
                        return null;
                    }
                    return qubVar.i(pubVar, nubVar, T, -9223372036854775807L);
                }
                if (qubVar3.g(i2.first, nubVar).f && qubVar3.m(nubVar.c, pubVar, 0L).m == qubVar3.b(i2.first)) {
                    return qubVar.i(pubVar, nubVar, qubVar.g(i2.first, nubVar).c, k74Var.c);
                }
            }
            return i2;
        } catch (IndexOutOfBoundsException unused) {
            return null;
        }
    }

    public static int T(pub pubVar, nub nubVar, int i, boolean z, Object obj, qub qubVar, qub qubVar2) {
        pub pubVar2 = pubVar;
        qub qubVar3 = qubVar;
        Object obj2 = qubVar3.m(qubVar3.g(obj, nubVar).c, pubVar, 0L).a;
        for (int i2 = 0; i2 < qubVar2.o(); i2++) {
            if (qubVar2.m(i2, pubVar, 0L).a.equals(obj2)) {
                return i2;
            }
        }
        int b = qubVar3.b(obj);
        int h = qubVar3.h();
        int i3 = -1;
        int i4 = 0;
        while (i4 < h && i3 == -1) {
            qub qubVar4 = qubVar3;
            int d = qubVar4.d(b, nubVar, pubVar2, i, z);
            if (d == -1) {
                break;
            }
            i3 = qubVar2.b(qubVar4.l(d));
            i4++;
            qubVar3 = qubVar4;
            b = d;
            pubVar2 = pubVar;
        }
        if (i3 == -1) {
            return -1;
        }
        return qubVar2.f(i3, nubVar, false).c;
    }

    public static boolean y(cv6 cv6Var) {
        if (cv6Var != null) {
            try {
                om6 om6Var = cv6Var.a;
                if (cv6Var.e) {
                    for (jv9 jv9Var : cv6Var.c) {
                        if (jv9Var != null) {
                            jv9Var.g();
                        }
                    }
                } else {
                    om6Var.l();
                }
                if ((!cv6Var.e ? 0L : om6Var.h()) != Long.MIN_VALUE) {
                    return true;
                }
            } catch (IOException unused) {
            }
        }
        return false;
    }

    public final boolean A(int i, z07 z07Var) {
        ev6 ev6Var = this.H;
        cv6 cv6Var = ev6Var.k[i];
        if (cv6Var == null || !cv6Var.g.a.equals(z07Var)) {
            return false;
        }
        return this.a[i].h(ev6Var.k[i]);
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
        ph8 ph8Var = this.Y;
        if (ph8Var.l == z2 && ph8Var.n == i2 && ph8Var.m == i3) {
            return;
        }
        this.Y = ph8Var.e(i3, i2, z2);
        D0(false, false);
        ev6 ev6Var = this.H;
        for (cv6 cv6Var = ev6Var.i; cv6Var != null; cv6Var = cv6Var.m) {
            for (n74 n74Var : (n74[]) cv6Var.o.d) {
                if (n74Var != null) {
                    n74Var.h(z2);
                }
            }
        }
        if (!s0()) {
            w0();
            B0();
            ph8 ph8Var2 = this.Y;
            if (ph8Var2.p) {
                this.Y = ph8Var2.i(false);
            }
            ev6Var.r(this.n0);
            return;
        }
        int i4 = this.Y.e;
        njb njbVar = this.h;
        if (i4 != 3) {
            if (i4 == 2) {
                njbVar.h(2);
            }
        } else {
            oc3 oc3Var = this.y;
            oc3Var.b = true;
            ((if2) oc3Var.c).b();
            u0();
            njbVar.h(2);
        }
    }

    public final boolean B() {
        cv6 cv6Var = this.H.i;
        long j = cv6Var.g.e;
        if (cv6Var.e) {
            return j == -9223372036854775807L || this.Y.s < j || !s0();
        }
        return false;
    }

    public final void B0() {
        long j;
        float f;
        long j2;
        cv6 cv6Var = this.H.i;
        if (cv6Var != null) {
            long p = cv6Var.e ? cv6Var.a.p() : -9223372036854775807L;
            if (p != -9223372036854775807L) {
                if (!cv6Var.g()) {
                    this.H.s(cv6Var);
                    g();
                    t(false);
                    C();
                }
                Q(p, true);
                if (p != this.Y.s) {
                    ph8 ph8Var = this.Y;
                    this.Y = x(ph8Var.b, p, ph8Var.c, p, true, 5);
                }
            } else {
                oc3 oc3Var = this.y;
                boolean z = z();
                if2 if2Var = (if2) oc3Var.c;
                vg0 vg0Var = (vg0) oc3Var.e;
                if (vg0Var == null || vg0Var.n() || ((z && ((vg0) oc3Var.e).n != 2) || (!((vg0) oc3Var.e).o() && (z || ((vg0) oc3Var.e).m())))) {
                    oc3Var.a = true;
                    if (oc3Var.b) {
                        if2Var.b();
                    }
                } else {
                    mn6 mn6Var = (mn6) oc3Var.f;
                    mn6Var.getClass();
                    long g = mn6Var.g();
                    if (oc3Var.a) {
                        if (g >= if2Var.g()) {
                            oc3Var.a = false;
                            if (oc3Var.b) {
                                if2Var.b();
                            }
                        } else if (if2Var.c) {
                            if2Var.a(if2Var.g());
                            if2Var.c = false;
                        }
                    }
                    if2Var.a(g);
                    qh8 f2 = mn6Var.f();
                    if (!f2.equals((qh8) if2Var.e)) {
                        if2Var.c(f2);
                        ((l74) oc3Var.d).h.c(16, f2).b();
                    }
                }
                long g2 = oc3Var.g();
                this.n0 = g2;
                long j3 = g2 - cv6Var.p;
                long j4 = this.Y.s;
                if (!this.E.isEmpty() && !this.Y.b.c()) {
                    if (this.q0) {
                        this.q0 = false;
                    }
                    ph8 ph8Var2 = this.Y;
                    ph8Var2.a.b(ph8Var2.b.a);
                    int min = Math.min(this.p0, this.E.size());
                    if (min > 0 && this.E.get(min - 1) != null) {
                        wtb.o();
                        return;
                    } else {
                        if (min < this.E.size() && this.E.get(min) != null) {
                            wtb.o();
                            return;
                        }
                        this.p0 = min;
                    }
                }
                if (this.y.h()) {
                    boolean z2 = !this.Z.d;
                    ph8 ph8Var3 = this.Y;
                    this.Y = x(ph8Var3.b, j3, ph8Var3.c, j3, z2, 6);
                } else {
                    ph8 ph8Var4 = this.Y;
                    ph8Var4.s = j3;
                    ph8Var4.t = SystemClock.elapsedRealtime();
                }
            }
            this.Y.q = this.H.l.d();
            ph8 ph8Var5 = this.Y;
            ph8Var5.r = o(ph8Var5.q);
            ph8 ph8Var6 = this.Y;
            if (ph8Var6.l && ph8Var6.e == 3 && t0(ph8Var6.a, ph8Var6.b)) {
                ph8 ph8Var7 = this.Y;
                float f3 = 1.0f;
                if (ph8Var7.o.a == 1.0f) {
                    lc3 lc3Var = this.J;
                    long l = l(ph8Var7.a, ph8Var7.b.a, ph8Var7.s);
                    long j5 = this.Y.r;
                    if (lc3Var.c != -9223372036854775807L) {
                        long j6 = l - j5;
                        long j7 = lc3Var.m;
                        if (j7 == -9223372036854775807L) {
                            lc3Var.m = j6;
                            lc3Var.n = 0L;
                        } else {
                            lc3Var.m = Math.max(j6, (long) ((j6 * 9.999871E-4f) + (j7 * 0.999f)));
                            lc3Var.n = (long) ((9.999871E-4f * Math.abs(j6 - r9)) + (lc3Var.n * 0.999f));
                        }
                        if (lc3Var.l != -9223372036854775807L) {
                            j = 1000;
                            if (SystemClock.elapsedRealtime() - lc3Var.l < 1000) {
                                f3 = lc3Var.k;
                            }
                        } else {
                            j = 1000;
                        }
                        lc3Var.l = SystemClock.elapsedRealtime();
                        long j8 = (lc3Var.n * 3) + lc3Var.m;
                        if (lc3Var.h > j8) {
                            float T = xec.T(j);
                            f = 1.0E-7f;
                            long[] jArr = {j8, lc3Var.e, lc3Var.h - (((long) ((lc3Var.k - 1.0f) * T)) + ((long) ((lc3Var.i - 1.0f) * T)))};
                            j2 = jArr[0];
                            for (int i = 1; i < 3; i++) {
                                long j9 = jArr[i];
                                if (j9 > j2) {
                                    j2 = j9;
                                }
                            }
                            lc3Var.h = j2;
                        } else {
                            f = 1.0E-7f;
                            j2 = xec.j(l - ((long) (Math.max(0.0f, lc3Var.k - 1.0f) / 1.0E-7f)), lc3Var.h, j8);
                            lc3Var.h = j2;
                            long j10 = lc3Var.g;
                            if (j10 != -9223372036854775807L && j2 > j10) {
                                lc3Var.h = j10;
                                j2 = j10;
                            }
                        }
                        long j11 = l - j2;
                        if (Math.abs(j11) < lc3Var.a) {
                            lc3Var.k = 1.0f;
                        } else {
                            f3 = xec.h((f * j11) + 1.0f, lc3Var.j, lc3Var.i);
                            lc3Var.k = f3;
                        }
                    }
                    if (this.y.f().a != f3) {
                        qh8 qh8Var = new qh8(f3, this.Y.o.b);
                        this.h.g(16);
                        this.y.c(qh8Var);
                        w(this.Y.o, this.y.f().a, false, false);
                    }
                }
            }
        }
    }

    public final void C() {
        boolean c;
        if (y(this.H.l)) {
            cv6 cv6Var = this.H.l;
            long o = o(!cv6Var.e ? 0L : cv6Var.a.h());
            cv6 cv6Var2 = this.H.i;
            long j = t0(this.Y.a, cv6Var.g.a) ? this.J.h : -9223372036854775807L;
            ki8 ki8Var = this.L;
            qub qubVar = this.Y.a;
            z07 z07Var = cv6Var.g.a;
            float f = this.y.f().a;
            boolean z = this.Y.l;
            jb6 jb6Var = new jb6(ki8Var, qubVar, z07Var, o, f, this.d0, j);
            c = this.f.c(jb6Var);
            cv6 cv6Var3 = this.H.i;
            if (!c && cv6Var3.e && o < 500000 && this.x > 0) {
                cv6Var3.a.n(this.Y.s);
                c = this.f.c(jb6Var);
            }
        } else {
            c = false;
        }
        this.f0 = c;
        if (c) {
            cv6 cv6Var4 = this.H.l;
            cv6Var4.getClass();
            ac6 ac6Var = new ac6();
            ac6Var.a = this.n0 - cv6Var4.p;
            float f2 = this.y.f().a;
            yye.f(f2 > 0.0f || f2 == -3.4028235E38f);
            ac6Var.b = f2;
            long j2 = this.e0;
            yye.f(j2 >= 0 || j2 == -9223372036854775807L);
            ac6Var.c = j2;
            bc6 bc6Var = new bc6(ac6Var);
            yye.p(cv6Var4.m == null);
            cv6Var4.a.s(bc6Var);
        }
        x0();
    }

    public final void C0(qub qubVar, z07 z07Var, qub qubVar2, z07 z07Var2, long j, boolean z) {
        boolean t0 = t0(qubVar, z07Var);
        Object obj = z07Var.a;
        if (!t0) {
            qh8 qh8Var = z07Var.c() ? qh8.d : this.Y.o;
            oc3 oc3Var = this.y;
            if (oc3Var.f().equals(qh8Var)) {
                return;
            }
            this.h.g(16);
            oc3Var.c(qh8Var);
            w(this.Y.o, qh8Var.a, false, false);
            return;
        }
        nub nubVar = this.w;
        int i = qubVar.g(obj, nubVar).c;
        pub pubVar = this.s;
        qubVar.n(i, pubVar);
        du6 du6Var = pubVar.i;
        String str = xec.a;
        lc3 lc3Var = this.J;
        lc3Var.getClass();
        lc3Var.c = xec.T(du6Var.a);
        lc3Var.f = xec.T(du6Var.b);
        lc3Var.g = xec.T(du6Var.c);
        float f = du6Var.d;
        if (f == -3.4028235E38f) {
            f = 0.97f;
        }
        lc3Var.j = f;
        float f2 = du6Var.e;
        if (f2 == -3.4028235E38f) {
            f2 = 1.03f;
        }
        lc3Var.i = f2;
        if (f == 1.0f && f2 == 1.0f) {
            lc3Var.c = -9223372036854775807L;
        }
        lc3Var.a();
        if (j != -9223372036854775807L) {
            lc3Var.d = l(qubVar, obj, j);
            lc3Var.a();
            return;
        }
        if (!Objects.equals(!qubVar2.p() ? qubVar2.m(qubVar2.g(z07Var2.a, nubVar).c, pubVar, 0L).a : null, pubVar.a) || z) {
            lc3Var.d = -9223372036854775807L;
            lc3Var.a();
        }
    }

    public final void D() {
        ev6 ev6Var = this.H;
        ev6Var.p();
        cv6 cv6Var = ev6Var.m;
        if (cv6Var != null) {
            om6 om6Var = cv6Var.a;
            if ((!cv6Var.d || cv6Var.e) && !om6Var.e()) {
                qub qubVar = this.Y.a;
                if (cv6Var.e) {
                    om6Var.t();
                }
                Iterator it = this.f.o.values().iterator();
                while (it.hasNext()) {
                    if (((mc3) it.next()).b) {
                        return;
                    }
                }
                if (!cv6Var.d) {
                    long j = cv6Var.g.b;
                    cv6Var.d = true;
                    om6Var.q(this, j);
                    return;
                }
                ac6 ac6Var = new ac6();
                ac6Var.a = this.n0 - cv6Var.p;
                float f = this.y.f().a;
                yye.f(f > 0.0f || f == -3.4028235E38f);
                ac6Var.b = f;
                long j2 = this.e0;
                yye.f(j2 >= 0 || j2 == -9223372036854775807L);
                ac6Var.c = j2;
                bc6 bc6Var = new bc6(ac6Var);
                yye.p(cv6Var.m == null);
                om6Var.s(bc6Var);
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
        i74 i74Var = this.Z;
        ph8 ph8Var = this.Y;
        boolean z = i74Var.a | (i74Var.b != ph8Var);
        i74Var.a = z;
        i74Var.b = ph8Var;
        if (z) {
            if (!ph8Var.a.p()) {
                ph8 ph8Var2 = this.Y;
                boolean z2 = ph8Var2.a.b(ph8Var2.b.a) != -1;
                Locale locale = Locale.US;
                ph8 ph8Var3 = this.Y;
                yye.o(String.format(locale, "periodUid %s not found in timeline %s with size %d triggered by msg %d", ph8Var3.b.a, ph8Var3.a.getClass().getName(), Integer.valueOf(this.Y.a.o()), Integer.valueOf(i)), z2);
            }
            i74 i74Var2 = this.Z;
            b74 b74Var = this.G.b;
            b74Var.j.e(new ey3(b74Var, i74Var2, (byte) 9));
            this.Z = new i74(this.Y);
        }
    }

    public final void F(int i) {
        zc9 zc9Var = this.a[i];
        try {
            cv6 cv6Var = this.H.i;
            cv6Var.getClass();
            vg0 d = zc9Var.d(cv6Var);
            d.getClass();
            jv9 jv9Var = d.r;
            jv9Var.getClass();
            jv9Var.g();
        } catch (IOException | RuntimeException e) {
            byte b = zc9Var.a.b;
            if (b != 3 && b != 5) {
                throw e;
            }
            u4c u4cVar = this.H.i.o;
            bid.d("ExoPlayerImplInternal", "Disabling track due to error: ".concat(ip4.c(((n74[]) u4cVar.d)[i].n())), e);
            u4c u4cVar2 = new u4c((yc9[]) ((yc9[]) u4cVar.c).clone(), (n74[]) ((n74[]) u4cVar.d).clone(), (w4c) u4cVar.e, (ko) u4cVar.f);
            ((yc9[]) u4cVar2.c)[i] = null;
            ((n74[]) u4cVar2.d)[i] = null;
            h(i);
            cv6 cv6Var2 = this.H.i;
            cv6Var2.a(u4cVar2, this.Y.s, false, new boolean[cv6Var2.j.length]);
        }
    }

    public final void G(int i, boolean z) {
        boolean[] zArr = this.c;
        if (zArr[i] != z) {
            zArr[i] = z;
            this.O.e(new c74((Object) this, i, z, (byte) 0));
        }
    }

    public final void H() {
        u(this.I.b(), true);
    }

    public final void I(h74 h74Var) {
        qub b;
        this.Z.a(1);
        int i = h74Var.a;
        int i2 = h74Var.b;
        int i3 = h74Var.c;
        bna bnaVar = h74Var.d;
        m17 m17Var = this.I;
        ArrayList arrayList = m17Var.c;
        yye.f(i >= 0 && i <= i2 && i2 <= arrayList.size() && i3 >= 0);
        m17Var.k = bnaVar;
        if (i == i2 || i == i3) {
            b = m17Var.b();
        } else {
            int min = Math.min(i, i3);
            int max = Math.max(((i2 - i) + i3) - 1, i2 - 1);
            int i4 = ((l17) arrayList.get(min)).d;
            xec.S(i, i2, i3, arrayList);
            while (min <= max) {
                l17 l17Var = (l17) arrayList.get(min);
                l17Var.d = i4;
                i4 += l17Var.a.o.e.o();
                min++;
            }
            b = m17Var.b();
        }
        u(b, false);
    }

    public final void J() {
        this.Z.a(1);
        O(false, false, false, true);
        nc3 nc3Var = this.f;
        ConcurrentHashMap concurrentHashMap = nc3Var.o;
        long id = Thread.currentThread().getId();
        long j = nc3Var.p;
        yye.o("Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper).", j == -1 || j == id);
        nc3Var.p = id;
        ki8 ki8Var = this.L;
        mc3 mc3Var = (mc3) concurrentHashMap.get(ki8Var);
        if (mc3Var == null) {
            mc3 mc3Var2 = new mc3();
            mc3Var2.a = 1;
            concurrentHashMap.put(ki8Var, mc3Var2);
        } else {
            mc3Var.a++;
        }
        mc3 mc3Var3 = (mc3) concurrentHashMap.get(ki8Var);
        mc3Var3.getClass();
        Integer num = (Integer) nc3Var.n.get(ki8Var.a);
        int intValue = (num == null || num.intValue() == -1) ? -1 : num.intValue();
        if (intValue == -1) {
            intValue = 13107200;
        }
        mc3Var3.c = intValue;
        mc3Var3.b = false;
        o0(this.Y.a.p() ? 4 : 2);
        ph8 ph8Var = this.Y;
        boolean z = ph8Var.l;
        A0(this.Q.c(ph8Var.e, z), ph8Var.n, ph8Var.m, z);
        m17 m17Var = this.I;
        ArrayList arrayList = m17Var.c;
        yye.p(!m17Var.l);
        for (int i = 0; i < arrayList.size(); i++) {
            l17 l17Var = (l17) arrayList.get(i);
            m17Var.e(l17Var);
            m17Var.h.add(l17Var);
        }
        m17Var.l = true;
        this.h.h(2);
    }

    public final void K(xr2 xr2Var) {
        zqa zqaVar;
        try {
            O(true, false, true, false);
            L();
            nc3 nc3Var = this.f;
            ki8 ki8Var = this.L;
            ConcurrentHashMap concurrentHashMap = nc3Var.o;
            mc3 mc3Var = (mc3) concurrentHashMap.get(ki8Var);
            if (mc3Var != null) {
                int i = mc3Var.a - 1;
                mc3Var.a = i;
                if (i == 0) {
                    concurrentHashMap.remove(ki8Var);
                    nc3Var.d();
                }
            }
            if (nc3Var.o.isEmpty()) {
                nc3Var.p = -1L;
            }
            c00 c00Var = this.Q;
            c00Var.c = null;
            c00Var.a();
            c00Var.b(0);
            ud3 ud3Var = this.d;
            if (ud3Var.h != null) {
                yye.o("DefaultTrackSelector is accessed on the wrong thread.", Thread.currentThread().equals(ud3Var.h));
            }
            if (Build.VERSION.SDK_INT >= 32 && (zqaVar = ud3Var.i) != null) {
                zqaVar.e();
                ud3Var.i = null;
            }
            ud3Var.a = null;
            ud3Var.b = null;
            o0(1);
        } finally {
            this.h.f();
            this.n.r();
            xr2Var.e();
        }
    }

    public final void L() {
        for (int i = 0; i < this.a.length; i++) {
            vg0 vg0Var = this.b[i];
            synchronized (vg0Var.a) {
                vg0Var.J = null;
            }
            zc9 zc9Var = this.a[i];
            vg0 vg0Var2 = zc9Var.a;
            yye.p(vg0Var2.n == 0);
            vg0Var2.t();
            zc9Var.e = false;
            vg0 vg0Var3 = zc9Var.c;
            if (vg0Var3 != null) {
                yye.p(vg0Var3.n == 0);
                vg0Var3.t();
                zc9Var.f = false;
            }
        }
    }

    public final void M(int i, int i2, bna bnaVar) {
        this.Z.a(1);
        m17 m17Var = this.I;
        m17Var.getClass();
        yye.f(i >= 0 && i <= i2 && i2 <= m17Var.c.size());
        m17Var.k = bnaVar;
        m17Var.f(i, i2);
        u(m17Var.b(), false);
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
        float f = this.y.f().a;
        ev6 ev6Var = this.H;
        cv6 cv6Var = ev6Var.i;
        cv6 f2 = ev6Var.f();
        u4c u4cVar = null;
        cv6 cv6Var2 = cv6Var;
        boolean z2 = true;
        while (cv6Var2 != null && cv6Var2.e) {
            ph8 ph8Var = this.Y;
            u4c j = cv6Var2.j(f, ph8Var.a, ph8Var.l);
            u4c u4cVar2 = cv6Var2 == this.H.i ? j : u4cVar;
            u4c u4cVar3 = cv6Var2.o;
            n74[] n74VarArr = (n74[]) j.d;
            boolean z3 = false;
            if (((n74[]) u4cVar3.d).length == n74VarArr.length) {
                int i3 = 0;
                while (i3 < n74VarArr.length) {
                    if (j.p(u4cVar3, i3)) {
                        i3++;
                        u4cVar2 = u4cVar2;
                        j = j;
                    }
                }
                u4c u4cVar4 = u4cVar2;
                if (cv6Var2 == f2) {
                    z2 = false;
                }
                cv6Var2 = cv6Var2.m;
                u4cVar = u4cVar4;
            }
            ev6 ev6Var2 = this.H;
            if (z2) {
                cv6 cv6Var3 = ev6Var2.i;
                boolean z4 = (ev6Var2.s(cv6Var3) & 1) != 0;
                boolean[] zArr = new boolean[this.a.length];
                u4cVar2.getClass();
                long a = cv6Var3.a(u4cVar2, this.Y.s, z4, zArr);
                ph8 ph8Var2 = this.Y;
                if (ph8Var2.e == 4 || a == ph8Var2.s) {
                    z = false;
                } else {
                    z = false;
                    z3 = true;
                }
                ph8 ph8Var3 = this.Y;
                boolean z5 = z;
                i = 4;
                this.Y = x(ph8Var3.b, a, ph8Var3.c, ph8Var3.d, z3, 5);
                if (z3) {
                    Q(a, true);
                }
                g();
                boolean[] zArr2 = new boolean[this.a.length];
                int i4 = z5;
                while (true) {
                    zc9[] zc9VarArr = this.a;
                    if (i4 >= zc9VarArr.length) {
                        break;
                    }
                    int c = zc9VarArr[i4].c();
                    zArr2[i4] = this.a[i4].j();
                    zc9 zc9Var = this.a[i4];
                    jv9 jv9Var = cv6Var3.c[i4];
                    oc3 oc3Var = this.y;
                    long j2 = this.n0;
                    boolean z6 = zArr[i4];
                    vg0 vg0Var = zc9Var.a;
                    if (zc9.k(vg0Var)) {
                        if (jv9Var != vg0Var.r) {
                            zc9Var.a(vg0Var, oc3Var);
                        } else if (z6) {
                            vg0Var.D(j2, z5, true);
                        }
                    }
                    vg0 vg0Var2 = zc9Var.c;
                    if (vg0Var2 != null && zc9.k(vg0Var2)) {
                        if (jv9Var != vg0Var2.r) {
                            zc9Var.a(vg0Var2, oc3Var);
                        } else if (z6) {
                            vg0Var2.D(j2, z5, true);
                        }
                    }
                    if (c - this.a[i4].c() > 0) {
                        G(i4, z5);
                    }
                    this.l0 -= c - this.a[i4].c();
                    i4++;
                }
                k(this.n0, zArr2);
                a0(cv6Var3);
            } else {
                i = 4;
                ev6Var2.s(cv6Var2);
                if (cv6Var2.e) {
                    long max = Math.max(cv6Var2.g.b, this.n0 - cv6Var2.p);
                    if (this.P) {
                        int i5 = 0;
                        while (true) {
                            zc9[] zc9VarArr2 = this.a;
                            if (i5 < zc9VarArr2.length) {
                                if (this.H.k[i5] == cv6Var2 && zc9VarArr2[i5].h(cv6Var2)) {
                                    g();
                                    break;
                                }
                                i5++;
                            } else {
                                break;
                            }
                        }
                    }
                    i2 = 4;
                    cv6Var2.a(j, max, false, new boolean[cv6Var2.j.length]);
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
        qub qubVar;
        qub qubVar2;
        z07 z07Var;
        l4c l4cVar;
        u4c u4cVar;
        List list;
        this.h.g(2);
        this.V = false;
        if (this.W != null) {
            this.Z.a(1);
            this.W = null;
        }
        this.r0 = null;
        D0(false, true);
        oc3 oc3Var = this.y;
        oc3Var.b = false;
        if2 if2Var = (if2) oc3Var.c;
        if (if2Var.c) {
            if2Var.a(if2Var.g());
            if2Var.c = false;
        }
        this.n0 = 1000000000000L;
        for (int i = 0; i < this.a.length; i++) {
            try {
                h(i);
            } catch (RuntimeException | n64 e) {
                bid.d("ExoPlayerImplInternal", "Disable failed.", e);
            }
        }
        this.u0 = -9223372036854775807L;
        if (z) {
            for (zc9 zc9Var : this.a) {
                try {
                    zc9Var.n();
                } catch (RuntimeException e2) {
                    bid.d("ExoPlayerImplInternal", "Reset failed.", e2);
                }
            }
        }
        this.l0 = 0;
        ph8 ph8Var = this.Y;
        z07 z07Var2 = ph8Var.b;
        long j4 = ph8Var.s;
        if (!this.Y.b.c()) {
            ph8 ph8Var2 = this.Y;
            nub nubVar = this.w;
            z07 z07Var3 = ph8Var2.b;
            qub qubVar3 = ph8Var2.a;
            if (!qubVar3.p() && !qubVar3.g(z07Var3.a, nubVar).f) {
                j = this.Y.s;
                if (z2) {
                    j2 = j4;
                    j3 = j;
                    z5 = false;
                } else {
                    this.m0 = null;
                    Pair m = m(this.Y.a);
                    z07Var2 = (z07) m.first;
                    long longValue = ((Long) m.second).longValue();
                    z5 = z07Var2.equals(this.Y.b) ? false : true;
                    j2 = longValue;
                    j3 = -9223372036854775807L;
                }
                this.H.b();
                this.f0 = false;
                qubVar = this.Y.a;
                if (z3 || !(qubVar instanceof ti8)) {
                    qubVar2 = qubVar;
                } else {
                    ti8 ti8Var = (ti8) qubVar;
                    bna bnaVar = this.I.k;
                    qub[] qubVarArr = ti8Var.k;
                    qub[] qubVarArr2 = new qub[qubVarArr.length];
                    for (int i2 = 0; i2 < qubVarArr.length; i2++) {
                        qubVarArr2[i2] = new si8(qubVarArr[i2]);
                    }
                    qubVar2 = new ti8(qubVarArr2, ti8Var.l, bnaVar);
                    if (z07Var2.b != -1) {
                        qubVar2.g(z07Var2.a, this.w);
                        int i3 = this.w.c;
                        pub pubVar = this.s;
                        qubVar2.m(i3, pubVar, 0L);
                        if (pubVar.a()) {
                            z07Var = new z07(z07Var2.d, z07Var2.a);
                            ph8 ph8Var3 = this.Y;
                            int i4 = ph8Var3.e;
                            n64 n64Var = z4 ? null : ph8Var3.f;
                            if (z5) {
                                l4cVar = l4c.d;
                                u4cVar = this.e;
                                mp5 mp5Var = op5.b;
                                list = rb9.e;
                            } else {
                                l4cVar = ph8Var3.h;
                                u4cVar = ph8Var3.i;
                                list = ph8Var3.j;
                            }
                            this.Y = new ph8(qubVar2, z07Var, j3, j2, i4, n64Var, false, l4cVar, u4cVar, list, z07Var, ph8Var3.l, ph8Var3.m, ph8Var3.n, ph8Var3.o, j2, 0L, j2, 0L, false);
                            if (z3) {
                                ev6 ev6Var = this.H;
                                if (!ev6Var.q.isEmpty()) {
                                    ArrayList arrayList = new ArrayList();
                                    for (int i5 = 0; i5 < ev6Var.q.size(); i5++) {
                                        ((cv6) ev6Var.q.get(i5)).i();
                                    }
                                    ev6Var.q = arrayList;
                                    ev6Var.m = null;
                                    ev6Var.p();
                                }
                                m17 m17Var = this.I;
                                HashMap hashMap = m17Var.g;
                                for (k17 k17Var : hashMap.values()) {
                                    try {
                                        k17Var.a.p(k17Var.b);
                                    } catch (RuntimeException e3) {
                                        bid.d("MediaSourceList", "Failed to release child source.", e3);
                                    }
                                    rg0 rg0Var = k17Var.a;
                                    j17 j17Var = k17Var.c;
                                    rg0Var.s(j17Var);
                                    k17Var.a.r(j17Var);
                                }
                                hashMap.clear();
                                m17Var.h.clear();
                                m17Var.l = false;
                                return;
                            }
                            return;
                        }
                    }
                }
                z07Var = z07Var2;
                ph8 ph8Var32 = this.Y;
                int i42 = ph8Var32.e;
                if (z4) {
                }
                if (z5) {
                }
                this.Y = new ph8(qubVar2, z07Var, j3, j2, i42, n64Var, false, l4cVar, u4cVar, list, z07Var, ph8Var32.l, ph8Var32.m, ph8Var32.n, ph8Var32.o, j2, 0L, j2, 0L, false);
                if (z3) {
                }
            }
        }
        j = this.Y.c;
        if (z2) {
        }
        this.H.b();
        this.f0 = false;
        qubVar = this.Y.a;
        if (z3) {
        }
        qubVar2 = qubVar;
        z07Var = z07Var2;
        ph8 ph8Var322 = this.Y;
        int i422 = ph8Var322.e;
        if (z4) {
        }
        if (z5) {
        }
        this.Y = new ph8(qubVar2, z07Var, j3, j2, i422, n64Var, false, l4cVar, u4cVar, list, z07Var, ph8Var322.l, ph8Var322.m, ph8Var322.n, ph8Var322.o, j2, 0L, j2, 0L, false);
        if (z3) {
        }
    }

    public final void P() {
        cv6 cv6Var = this.H.i;
        this.c0 = cv6Var != null && cv6Var.g.h && this.b0;
    }

    public final void Q(long j, boolean z) {
        cv6 cv6Var = this.H.i;
        long j2 = j + (cv6Var == null ? 1000000000000L : cv6Var.p);
        this.n0 = j2;
        ((if2) this.y.c).a(j2);
        for (zc9 zc9Var : this.a) {
            long j3 = this.n0;
            vg0 d = zc9Var.d(cv6Var);
            if (d != null) {
                d.D(j3, false, z);
            }
        }
        for (cv6 cv6Var2 = r0.i; cv6Var2 != null; cv6Var2 = cv6Var2.m) {
            for (n74 n74Var : (n74[]) cv6Var2.o.d) {
                if (n74Var != null) {
                    n74Var.s();
                }
            }
        }
    }

    public final void R(qub qubVar, qub qubVar2) {
        if (qubVar.p() && qubVar2.p()) {
            return;
        }
        ArrayList arrayList = this.E;
        int size = arrayList.size() - 1;
        if (size < 0) {
            Collections.sort(arrayList);
        } else {
            ks2.u(arrayList.get(size));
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
        for (zc9 zc9Var : this.a) {
            long j3 = this.n0;
            long j4 = this.o0;
            vg0 vg0Var = zc9Var.c;
            vg0 vg0Var2 = zc9Var.a;
            long j5 = zc9.k(vg0Var2) ? vg0Var2.j(j3, j4) : Long.MAX_VALUE;
            if (vg0Var != null && vg0Var.n != 0) {
                j5 = Math.min(j5, vg0Var.j(j3, j4));
            }
            r2 = Math.min(r2, xec.i0(j5));
        }
        if (this.Y.m()) {
            cv6 cv6Var = this.H.i;
            if ((cv6Var != null ? cv6Var.m : null) != null) {
                if ((xec.T(r2) * this.Y.o.a) + this.n0 >= r1.e()) {
                    r2 = Math.min(r2, j2);
                }
            }
        }
        this.h.a.sendEmptyMessageAtTime(2, j + r2);
    }

    public final void V(boolean z) {
        z07 z07Var = this.H.i.g.a;
        long X = X(z07Var, this.Y.s, true, false);
        if (X != this.Y.s) {
            ph8 ph8Var = this.Y;
            this.Y = x(z07Var, X, ph8Var.c, ph8Var.d, z, 5);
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
    public final void W(k74 k74Var) {
        z07 u;
        boolean z;
        long j;
        long j2;
        boolean z2;
        z07 z07Var;
        long j3;
        long j4;
        long j5;
        long j6;
        ph8 ph8Var;
        int i;
        long j7;
        int i2;
        long j8;
        z07 z07Var2;
        long j9;
        long X;
        ph8 ph8Var2;
        z07 z07Var3;
        qub qubVar;
        long j10;
        l74 l74Var = this;
        if (l74Var.V) {
            if (l74Var.W != null) {
                l74Var.X++;
                l74Var.Z.a(1);
            }
            l74Var.W = k74Var;
            return;
        }
        l74Var.Z.a(1);
        Pair S = S(l74Var.Y.a, k74Var, true, l74Var.g0, l74Var.h0, l74Var.s, l74Var.w);
        if (S == null) {
            Pair m = l74Var.m(l74Var.Y.a);
            u = (z07) m.first;
            j2 = ((Long) m.second).longValue();
            z = !l74Var.Y.a.p();
            j = -9223372036854775807L;
        } else {
            Object obj = S.first;
            long longValue = ((Long) S.second).longValue();
            long j11 = k74Var.c == -9223372036854775807L ? -9223372036854775807L : longValue;
            ev6 ev6Var = l74Var.H;
            ph8 ph8Var3 = l74Var.Y;
            u = ev6Var.u(ph8Var3, ph8Var3.a, obj, longValue, true, false);
            if (u.c()) {
                l74Var.Y.a.g(u.a, l74Var.w);
                if (l74Var.w.e(u.b) == u.c) {
                    l74Var.w.getClass();
                    da daVar = da.c;
                }
                l74Var.w.getClass();
                da.c.a(u.b).getClass();
                z = true;
                j = Math.max(j11, 0L);
                j2 = 0;
            } else {
                z = k74Var.c == -9223372036854775807L;
                j = j11;
                j2 = longValue;
            }
        }
        try {
            try {
                if (l74Var.Y.a.p()) {
                    l74Var.m0 = k74Var;
                } else {
                    ph8 ph8Var4 = l74Var.Y;
                    if (S == null) {
                        if (ph8Var4.e != 1) {
                            l74Var.o0(4);
                        }
                        l74Var.O(false, true, false, true);
                    } else {
                        try {
                            if (u.equals(ph8Var4.b)) {
                                try {
                                    cv6 cv6Var = l74Var.H.i;
                                    if (cv6Var == null || !cv6Var.e || j2 == 0) {
                                        j6 = j2;
                                    } else {
                                        om6 om6Var = cv6Var.a;
                                        long j12 = l74Var.s.l;
                                        if (l74Var.U && j12 != -9223372036854775807L) {
                                            l74Var.T.getClass();
                                        }
                                        j6 = om6Var.j(j2, l74Var.S);
                                    }
                                    if (xec.i0(j6) == xec.i0(l74Var.Y.s) && ((i = (ph8Var = l74Var.Y).e) == 2 || i == 3)) {
                                        j7 = ph8Var.s;
                                        i2 = 2;
                                        j8 = j7;
                                        z2 = z;
                                        z07Var2 = u;
                                        j9 = j;
                                        l74Var.Y = l74Var.x(z07Var2, j7, j9, j8, z2, i2);
                                    }
                                    z2 = z;
                                    z07Var = u;
                                    j5 = j;
                                } catch (Throwable th) {
                                    th = th;
                                    z2 = z;
                                    z07Var = u;
                                    j5 = j;
                                    j3 = j5;
                                    j4 = j2;
                                    l74Var.Y = l74Var.x(z07Var, j4, j3, j4, z2, 2);
                                    throw th;
                                }
                            } else {
                                z2 = z;
                                z07Var = u;
                                j5 = j;
                                j6 = j2;
                            }
                            l74Var.C0(qubVar, z07Var3, qubVar, ph8Var2.b, j10, true);
                            z07Var2 = z07Var3;
                            j9 = j10;
                            j7 = X;
                            i2 = 2;
                            j8 = j7;
                            l74Var = this;
                            l74Var.Y = l74Var.x(z07Var2, j7, j9, j8, z2, i2);
                        } catch (Throwable th2) {
                            th = th2;
                            z07Var = z07Var3;
                            j3 = j10;
                            j4 = X;
                            l74Var.Y = l74Var.x(z07Var, j4, j3, j4, z2, 2);
                            throw th;
                        }
                        X = l74Var.X(z07Var, j6, l74Var.z(), l74Var.Y.e == 4);
                        z2 |= j2 != X;
                        ph8Var2 = l74Var.Y;
                        z07Var3 = z07Var;
                        qubVar = ph8Var2.a;
                        j10 = j5;
                    }
                }
                z2 = z;
                z07Var2 = u;
                j7 = j2;
                j9 = j;
                i2 = 2;
                j8 = j7;
                l74Var = this;
                l74Var.Y = l74Var.x(z07Var2, j7, j9, j8, z2, i2);
            } catch (Throwable th3) {
                th = th3;
                z2 = z;
                z07Var = u;
                j4 = j2;
                j3 = j;
            }
        } catch (Throwable th4) {
            th = th4;
            z2 = z;
            z07Var = u;
            j3 = j;
        }
    }

    public final long X(z07 z07Var, long j, boolean z, boolean z2) {
        ev6 ev6Var;
        byte b;
        w0();
        boolean z3 = true;
        D0(false, true);
        if (z2 || this.Y.e == 3) {
            o0(2);
        }
        cv6 cv6Var = this.H.i;
        cv6 cv6Var2 = cv6Var;
        while (cv6Var2 != null && !z07Var.equals(cv6Var2.g.a)) {
            cv6Var2 = cv6Var2.m;
        }
        if (z || cv6Var != cv6Var2 || (cv6Var2 != null && cv6Var2.p + j < 0)) {
            for (int i = 0; i < this.a.length; i++) {
                h(i);
            }
            this.u0 = -9223372036854775807L;
            if (cv6Var2 != null) {
                while (true) {
                    ev6Var = this.H;
                    if (ev6Var.i == cv6Var2) {
                        break;
                    }
                    ev6Var.a();
                }
                ev6Var.s(cv6Var2);
                cv6Var2.p = 1000000000000L;
                yye.p(!z());
                k(this.H.d().e(), new boolean[this.a.length]);
                a0(cv6Var2);
            }
        }
        g();
        if (this.U) {
            for (zc9 zc9Var : this.a) {
                if (zc9Var.j() && ((b = zc9Var.a.b) == 2 || b == 4)) {
                    this.V = true;
                    break;
                }
            }
        }
        ev6 ev6Var2 = this.H;
        if (cv6Var2 != null) {
            ev6Var2.s(cv6Var2);
            if (!cv6Var2.e) {
                cv6Var2.g = cv6Var2.g.b(j, -9223372036854775807L);
            } else if (cv6Var2.f) {
                if (this.U) {
                    this.T.getClass();
                    if (!this.Y.a.p() && cv6Var2.g.a.equals(this.Y.b)) {
                        long j2 = cv6Var2.p + j;
                        boolean z4 = true;
                        for (zc9 zc9Var2 : this.a) {
                            if (zc9Var2.j()) {
                                vg0 d = zc9Var2.d(cv6Var2);
                                z4 &= d != null && d.I(j2);
                            }
                        }
                        if (z4) {
                            om6 om6Var = cv6Var2.a;
                            long j3 = this.Y.s;
                            l1a l1aVar = l1a.e;
                            if (om6Var.j(j3, l1aVar) == cv6Var2.a.j(j, l1aVar)) {
                                z3 = false;
                            }
                        }
                    }
                }
                j = cv6Var2.a.m(j);
                cv6Var2.a.n(j - this.x);
            }
            Q(j, z3);
            C();
        } else {
            ev6Var2.b();
            Q(j, true);
        }
        t(false);
        this.h.h(2);
        return j;
    }

    public final void Y(oi8 oi8Var) {
        oi8Var.getClass();
        njb njbVar = this.h;
        if (oi8Var.e != this.r) {
            njbVar.c(15, oi8Var).b();
            return;
        }
        synchronized (oi8Var) {
        }
        try {
            oi8Var.a.d(oi8Var.c, oi8Var.d);
            oi8Var.a(true);
            int i = this.Y.e;
            if (i == 3 || i == 2) {
                njbVar.h(2);
            }
        } catch (Throwable th) {
            oi8Var.a(true);
            throw th;
        }
    }

    public final void Z(oi8 oi8Var) {
        Looper looper = oi8Var.e;
        if (looper.getThread().isAlive()) {
            this.F.a(looper, null).e(new uw3(this, oi8Var));
        } else {
            bid.f("TAG", "Trying to send message on a dead thread.");
            oi8Var.a(false);
        }
    }

    @Override // av6
    public final void a(bv6 bv6Var) {
        this.h.c(8, bv6Var).b();
    }

    public final void a0(cv6 cv6Var) {
        for (int i = 0; i < this.a.length; i++) {
            cv6Var.h[i] = true;
        }
    }

    @Override // jhc
    public final void b(long j, long j2, ip4 ip4Var, MediaFormat mediaFormat) {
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
    public final void b0(nz nzVar, boolean z) {
        byte b;
        zqa zqaVar;
        l74 l74Var;
        ud3 ud3Var = this.d;
        if (!ud3Var.j.equals(nzVar)) {
            ud3Var.j = nzVar;
            if (ud3Var.g.A0 && Build.VERSION.SDK_INT >= 32 && (zqaVar = ud3Var.i) != null && zqaVar.b && (l74Var = ud3Var.a) != null) {
                l74Var.h.c(10, null).b();
            }
        }
        if (!z) {
            nzVar = null;
        }
        c00 c00Var = this.Q;
        if (!Objects.equals(c00Var.d, nzVar)) {
            c00Var.d = nzVar;
            if (nzVar != null) {
                int i = nzVar.c;
                b = 3;
                switch (i) {
                    case 0:
                        bid.f("AudioFocusManager", "Specify a proper usage in the audio attributes for audio focus handling. Using AUDIOFOCUS_GAIN by default.");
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
                        b00.p(i, "Unidentified audio usage: ", "AudioFocusManager");
                        break;
                    case 16:
                        b = 4;
                        break;
                }
                c00Var.f = b;
                yye.e("Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.", b != 1 || b == 0);
            }
            b = 0;
            c00Var.f = b;
            yye.e("Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.", b != 1 || b == 0);
        }
        ph8 ph8Var = this.Y;
        boolean z2 = ph8Var.l;
        A0(c00Var.c(ph8Var.e, z2), ph8Var.n, ph8Var.m, z2);
    }

    public final void c(g74 g74Var, int i) {
        this.Z.a(1);
        m17 m17Var = this.I;
        if (i == -1) {
            i = m17Var.c.size();
        }
        u(m17Var.a(i, g74Var.a, g74Var.b), false);
    }

    public final void c0(int i) {
        for (zc9 zc9Var : this.a) {
            vg0 vg0Var = zc9Var.a;
            byte b = vg0Var.b;
            if (b == 1 || b == 2) {
                vg0Var.d(10, Integer.valueOf(i));
                vg0 vg0Var2 = zc9Var.c;
                if (vg0Var2 != null) {
                    vg0Var2.d(10, Integer.valueOf(i));
                }
            }
        }
    }

    public final void d() {
        for (zc9 zc9Var : this.a) {
            px9 px9Var = this.U ? this.T : null;
            zc9Var.a.d(18, px9Var);
            vg0 vg0Var = zc9Var.c;
            if (vg0Var != null) {
                vg0Var.d(18, px9Var);
            }
        }
    }

    public final void d0(boolean z, xr2 xr2Var) {
        if (this.i0 != z) {
            this.i0 = z;
            if (!z) {
                for (zc9 zc9Var : this.a) {
                    zc9Var.n();
                }
            }
        }
        if (xr2Var != null) {
            xr2Var.e();
        }
    }

    public final boolean e() {
        if (this.P) {
            for (zc9 zc9Var : this.a) {
                if (zc9Var.g()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void e0(e74 e74Var) {
        for (zc9 zc9Var : this.a) {
            vg0 vg0Var = zc9Var.a;
            if (vg0Var.b == 4) {
                vg0Var.d(23, e74Var);
                vg0 vg0Var2 = zc9Var.c;
                if (vg0Var2 != null) {
                    vg0Var2.d(23, e74Var);
                }
            }
        }
    }

    @Override // uaa
    public final void f(vaa vaaVar) {
        this.h.c(9, (bv6) vaaVar).b();
    }

    public final void f0(g74 g74Var) {
        this.Z.a(1);
        int i = g74Var.c;
        bna bnaVar = g74Var.b;
        ArrayList arrayList = g74Var.a;
        if (i != -1) {
            this.m0 = new k74(new ti8(arrayList, bnaVar), g74Var.c, g74Var.d);
        }
        m17 m17Var = this.I;
        ArrayList arrayList2 = m17Var.c;
        m17Var.f(0, arrayList2.size());
        u(m17Var.a(arrayList2.size(), arrayList, bnaVar), false);
    }

    public final void g() {
        vg0 vg0Var;
        if (this.P && e()) {
            for (zc9 zc9Var : this.a) {
                int c = zc9Var.c();
                oc3 oc3Var = this.y;
                if (zc9Var.g()) {
                    byte b = zc9Var.d;
                    byte b2 = 1;
                    boolean z = b == 5 || b == 2;
                    if (b != 5 && b != 3) {
                        b2 = 0;
                    }
                    if (z) {
                        try {
                            vg0Var = zc9Var.a;
                        } catch (RuntimeException e) {
                            bid.d("RendererHolder", "Disable prewarming failed.", e);
                        }
                    } else {
                        vg0Var = zc9Var.c;
                        vg0Var.getClass();
                    }
                    zc9Var.a(vg0Var, oc3Var);
                    try {
                        zc9Var.l(z);
                    } catch (RuntimeException e2) {
                        bid.d("RendererHolder", "Reset prewarming failed.", e2);
                    }
                    zc9Var.d = b2;
                }
                this.l0 -= c - zc9Var.c();
            }
            this.u0 = -9223372036854775807L;
        }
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
        zc9[] zc9VarArr = this.a;
        int c = zc9VarArr[i].c();
        zc9 zc9Var = zc9VarArr[i];
        vg0 vg0Var = zc9Var.a;
        oc3 oc3Var = this.y;
        zc9Var.a(vg0Var, oc3Var);
        vg0 vg0Var2 = zc9Var.c;
        if (vg0Var2 != null) {
            byte b = zc9Var.d;
            boolean z = true;
            if (b != 5 && b != 1 && b != 3) {
                z = false;
            }
            zc9Var.a(vg0Var2, oc3Var);
            zc9Var.l(false);
            if (z) {
                vg0 vg0Var3 = zc9Var.a;
                vg0Var2.getClass();
                vg0Var2.d(17, vg0Var3);
            }
        }
        zc9Var.d = (byte) 0;
        G(i, false);
        this.l0 -= c;
    }

    public final void h0(qh8 qh8Var) {
        this.h.g(16);
        oc3 oc3Var = this.y;
        oc3Var.c(qh8Var);
        qh8 f = oc3Var.f();
        w(f, f.a, true, true);
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        njb njbVar;
        int i;
        cv6 cv6Var;
        z07 z07Var;
        int i2;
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
                    W((k74) message.obj);
                    break;
                case 4:
                    h0((qh8) message.obj);
                    break;
                case 5:
                    this.S = (l1a) message.obj;
                    break;
                case 6:
                    v0(false, true);
                    break;
                case 7:
                    K((xr2) message.obj);
                    return true;
                case 8:
                    v((bv6) message.obj);
                    break;
                case 9:
                    r((bv6) message.obj);
                    break;
                case 10:
                    this.d.i((t4c) message.obj);
                    N();
                    break;
                case 11:
                    j0(message.arg1);
                    break;
                case 12:
                    m0(message.arg1 != 0);
                    break;
                case 13:
                    d0(message.arg1 != 0, (xr2) message.obj);
                    break;
                case 14:
                    Y((oi8) message.obj);
                    break;
                case 15:
                    Z((oi8) message.obj);
                    break;
                case 16:
                    qh8 qh8Var = (qh8) message.obj;
                    w(qh8Var, qh8Var.a, true, false);
                    break;
                case 17:
                    f0((g74) message.obj);
                    break;
                case 18:
                    c((g74) message.obj, message.arg1);
                    break;
                case 19:
                    I((h74) message.obj);
                    break;
                case 20:
                    M(message.arg1, message.arg2, (bna) message.obj);
                    break;
                case 21:
                    n0((bna) message.obj);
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
                    i0((p64) message.obj);
                    break;
                case 29:
                    J();
                    break;
                case ep7.S /* 30 */:
                    Pair pair = (Pair) message.obj;
                    q0(pair.first, (xr2) pair.second);
                    break;
                case 31:
                    b0((nz) message.obj, message.arg1 != 0);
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
                    p0((jhc) message.obj);
                    break;
                case 36:
                    k0(((Boolean) message.obj).booleanValue());
                    break;
                case 37:
                    this.V = false;
                    k74 k74Var = this.W;
                    if (k74Var != null) {
                        W(k74Var);
                        this.W = null;
                        break;
                    }
                    break;
                case 38:
                    l0((px9) message.obj);
                    break;
                case 39:
                    e0((e74) message.obj);
                    break;
                case 40:
                    c0(message.arg1);
                    break;
                default:
                    return false;
            }
        } catch (e08 e) {
            boolean z2 = e.a;
            byte b = e.b;
            if (b == 1) {
                i2 = z2 ? 3001 : 3003;
            } else {
                if (b == 4) {
                    i2 = z2 ? 3002 : 3004;
                }
                s(e, r3);
            }
            r3 = i2;
            s(e, r3);
        } catch (RuntimeException e2) {
            n64 n64Var = new n64(2, e2, ((e2 instanceof IllegalStateException) || (e2 instanceof IllegalArgumentException)) ? 1004 : 1000);
            bid.d("ExoPlayerImplInternal", "Playback error", n64Var);
            v0(true, false);
            this.Y = this.Y.f(n64Var);
        } catch (kh0 e3) {
            s(e3, 1002);
        } catch (n64 e4) {
            e = e4;
            byte b2 = e.d;
            ev6 ev6Var = this.H;
            if (b2 == 1 && e.r == null) {
                zc9 zc9Var = this.a[e.f];
                cv6 cv6Var2 = ev6Var.i;
                while (true) {
                    if (cv6Var2 == null) {
                        cv6Var2 = ev6Var.d();
                        break;
                    }
                    if (zc9Var.i(cv6Var2)) {
                        break;
                    }
                    cv6Var2 = cv6Var2.m;
                }
                if (cv6Var2 != null) {
                    e = e.a(cv6Var2.g.a);
                }
            }
            int i4 = e.f;
            byte b3 = e.d;
            njb njbVar2 = this.h;
            if (b3 == 1 && (z07Var = e.r) != null && A(i4, z07Var)) {
                this.v0 = true;
                g();
                cv6 k = ev6Var.k(i4);
                cv6 cv6Var3 = ev6Var.i;
                if (cv6Var3 != k) {
                    while (cv6Var3 != null) {
                        cv6 cv6Var4 = cv6Var3.m;
                        if (cv6Var4 == k) {
                            break;
                        }
                        cv6Var3 = cv6Var4;
                    }
                }
                ev6Var.s(cv6Var3);
                if (this.Y.e != 4) {
                    C();
                    njbVar2.h(2);
                }
            } else {
                n64 n64Var2 = this.r0;
                if (n64Var2 != null) {
                    n64Var2.addSuppressed(e);
                    e = this.r0;
                }
                if (e.d != 1 || ev6Var.i == ev6Var.f()) {
                    njbVar = njbVar2;
                } else {
                    cv6 cv6Var5 = ev6Var.i;
                    while (true) {
                        if (cv6Var5 == null) {
                            cv6Var5 = ev6Var.d();
                            break;
                        }
                        if (cv6Var5.g.a.equals(e.r)) {
                            break;
                        }
                        cv6Var5 = cv6Var5.m;
                    }
                    while (true) {
                        cv6Var = ev6Var.i;
                        if (cv6Var == cv6Var5) {
                            break;
                        }
                        ev6Var.a();
                    }
                    yye.k(cv6Var);
                    E(message.what);
                    dv6 dv6Var = cv6Var.g;
                    z07 z07Var2 = dv6Var.a;
                    long j = dv6Var.b;
                    njbVar = njbVar2;
                    this.Y = x(z07Var2, j, dv6Var.d, j, true, 0);
                }
                if (e.s && (this.r0 == null || (i = e.a) == 5004 || i == 5003)) {
                    bid.g("ExoPlayerImplInternal", "Recoverable renderer error", e);
                    if (this.r0 == null) {
                        this.r0 = e;
                    }
                    mjb c = njbVar.c(25, e);
                    Handler handler = njbVar.a;
                    Message message2 = c.a;
                    message2.getClass();
                    handler.sendMessageAtFrontOfQueue(message2);
                    c.a();
                } else {
                    bid.d("ExoPlayerImplInternal", "Playback error", e);
                    v0(true, false);
                    this.Y = this.Y.f(e);
                }
            }
        } catch (sr3 e5) {
            s(e5, e5.a);
        } catch (t73 e6) {
            s(e6, e6.a);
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
    
        if (((long) ((r4.e() - r30.n0) / r30.y.f().a)) <= r18) goto L151;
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
        ph8 ph8Var;
        long j3;
        boolean z4;
        boolean z5;
        long j4;
        boolean z6;
        boolean z7;
        ph8 ph8Var2;
        int i2;
        byte b;
        long j5;
        dv6 e;
        cv6 cv6Var;
        long j6;
        int i3;
        cv6 d;
        cv6 d2;
        byte b2;
        zc9[] zc9VarArr;
        ev6 ev6Var;
        boolean z8;
        cv6 cv6Var2;
        cv6 cv6Var3;
        int i4;
        cv6 a;
        boolean z9;
        byte b3;
        int i5;
        int i6;
        int i7;
        boolean z10;
        cv6[] cv6VarArr;
        byte b4;
        cv6 cv6Var4;
        byte b5;
        byte b6;
        cv6 c;
        cv6 cv6Var5;
        boolean z11;
        u4c u4cVar;
        long j7;
        boolean z12;
        this.F.getClass();
        long uptimeMillis = SystemClock.uptimeMillis();
        this.h.g(2);
        ph8 ph8Var3 = this.Y;
        int i8 = ph8Var3.e;
        if (i8 == 1 || i8 == 4) {
            return;
        }
        int i9 = 0;
        if (ph8Var3.a.p() || !this.I.l) {
            j = uptimeMillis;
            i = 5;
        } else {
            this.H.r(this.n0);
            ev6 ev6Var2 = this.H;
            cv6 cv6Var6 = ev6Var2.l;
            if (cv6Var6 == null || (!cv6Var6.g.i && cv6Var6.g() && ev6Var2.l.g.e != -9223372036854775807L && ev6Var2.n < 100)) {
                ev6 ev6Var3 = this.H;
                long j8 = this.n0;
                ph8 ph8Var4 = this.Y;
                j5 = -9223372036854775807L;
                cv6 cv6Var7 = ev6Var3.l;
                if (cv6Var7 == null) {
                    j = uptimeMillis;
                    e = ev6Var3.h(ph8Var4.a, ph8Var4.b, ph8Var4.c, ph8Var4.s, -9223372036854775807L);
                } else {
                    j = uptimeMillis;
                    e = ev6Var3.e(ph8Var4.a, cv6Var7, j8);
                }
                if (e != null) {
                    ev6 ev6Var4 = this.H;
                    cv6 cv6Var8 = ev6Var4.l;
                    long j9 = cv6Var8 == null ? 1000000000000L : (cv6Var8.p + cv6Var8.g.e) - e.b;
                    int i10 = 0;
                    while (true) {
                        if (i10 >= ev6Var4.q.size()) {
                            cv6Var = null;
                            break;
                        }
                        dv6 dv6Var = ((cv6) ev6Var4.q.get(i10)).g;
                        long j10 = dv6Var.e;
                        long j11 = e.e;
                        if ((j10 == -9223372036854775807L || j10 == j11) && dv6Var.b == e.b && dv6Var.a.equals(e.a)) {
                            cv6Var = (cv6) ev6Var4.q.remove(i10);
                            break;
                        }
                        i10++;
                    }
                    if (cv6Var == null) {
                        l74 l74Var = (l74) ev6Var4.e.b;
                        vg0[] vg0VarArr = l74Var.b;
                        ud3 ud3Var = l74Var.d;
                        nc3 nc3Var = l74Var.f;
                        ki8 ki8Var = l74Var.L;
                        nc3Var.getClass();
                        vy6 vy6Var = new vy6(nc3Var, ki8Var);
                        m17 m17Var = l74Var.I;
                        u4c u4cVar2 = l74Var.e;
                        l74Var.t0.getClass();
                        cv6Var = new cv6(vg0VarArr, j9, ud3Var, vy6Var, m17Var, e, u4cVar2);
                    } else {
                        cv6Var.g = e;
                        cv6Var.p = j9;
                    }
                    cv6 cv6Var9 = ev6Var4.l;
                    if (cv6Var9 == null) {
                        ev6Var4.i = cv6Var;
                        Arrays.fill(ev6Var4.j, cv6Var);
                        Arrays.fill(ev6Var4.k, cv6Var);
                    } else if (cv6Var != cv6Var9.m) {
                        cv6Var9.b();
                        cv6Var9.m = cv6Var;
                        cv6Var9.c();
                    }
                    ev6Var4.o = null;
                    ev6Var4.l = cv6Var;
                    ev6Var4.n++;
                    ev6Var4.q();
                    if (!cv6Var.d) {
                        long j12 = e.b;
                        cv6Var.d = true;
                        cv6Var.a.q(this, j12);
                    } else if (cv6Var.e) {
                        this.h.c(8, cv6Var.a).b();
                    }
                    if (this.H.i == cv6Var) {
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
            ev6 ev6Var5 = this.H;
            long j13 = 10000000;
            if (!this.c0 && this.P && !this.v0 && !e() && (c = ev6Var5.c()) != null && c == ev6Var5.d() && (cv6Var5 = c.m) != null && (z11 = cv6Var5.e)) {
                yye.p(z11);
                if (((long) ((cv6Var5.e() - this.n0) / this.y.f().a)) > 10000000) {
                    j6 = 10000000;
                    i3 = 0;
                } else {
                    int i11 = 0;
                    while (true) {
                        cv6[] cv6VarArr2 = ev6Var5.k;
                        if (i11 >= cv6VarArr2.length) {
                            break;
                        }
                        cv6 cv6Var10 = cv6VarArr2[i11];
                        cv6Var10.getClass();
                        cv6VarArr2[i11] = cv6Var10.m;
                        ev6Var5.q();
                        i11++;
                    }
                    zc9[] zc9VarArr2 = this.a;
                    i9 = 0;
                    cv6 c2 = ev6Var5.c();
                    if (c2 != null) {
                        u4c u4cVar3 = c2.o;
                        boolean z13 = false;
                        while (i9 < zc9VarArr2.length) {
                            if (u4cVar3.q(i9)) {
                                zc9 zc9Var = zc9VarArr2[i9];
                                if (zc9Var.c == null || zc9Var.g()) {
                                    u4cVar = u4cVar3;
                                    j7 = j13;
                                    z12 = false;
                                } else {
                                    zc9 zc9Var2 = zc9VarArr2[i9];
                                    yye.p(!zc9Var2.g());
                                    if (zc9.k(zc9Var2.a)) {
                                        zc9Var2.d = (byte) 4;
                                    } else {
                                        vg0 vg0Var = zc9Var2.c;
                                        if (vg0Var != null && vg0Var.n != 0) {
                                            zc9Var2.d = (byte) 5;
                                        } else if (zc9Var2.d == 0) {
                                            zc9Var2.d = (byte) 2;
                                        } else {
                                            zc9Var2.d = (byte) 3;
                                        }
                                    }
                                    u4cVar = u4cVar3;
                                    j7 = j13;
                                    z12 = false;
                                    j(c2, i9, false, c2.e());
                                }
                            } else {
                                u4cVar = u4cVar3;
                                j7 = j13;
                                z12 = z13;
                            }
                            i9++;
                            z13 = z12;
                            u4cVar3 = u4cVar;
                            j13 = j7;
                        }
                        j6 = j13;
                        boolean z14 = z13;
                        i3 = z14;
                        if (e()) {
                            this.u0 = c2.a.p();
                            i3 = z14;
                            if (!c2.g()) {
                                ev6Var5.s(c2);
                                t(z14);
                                C();
                                i3 = z14;
                            }
                        }
                    }
                }
                boolean z15 = this.P;
                zc9[] zc9VarArr3 = this.a;
                ev6 ev6Var6 = this.H;
                d = ev6Var6.d();
                if (d != null) {
                    if (d.m != null && !this.c0) {
                        cv6 d3 = ev6Var6.d();
                        if (d3.e) {
                            zc9[] zc9VarArr4 = this.a;
                            int length = zc9VarArr4.length;
                            int i12 = i3;
                            while (true) {
                                if (i12 < length) {
                                    zc9 zc9Var3 = zc9VarArr4[i12];
                                    if (!zc9Var3.e(d3, zc9Var3.a) || !zc9Var3.e(d3, zc9Var3.c)) {
                                        break;
                                    } else {
                                        i12++;
                                    }
                                } else if (!e() || ev6Var6.c() != ev6Var6.d()) {
                                    cv6 cv6Var11 = d.m;
                                    if (cv6Var11.e || this.n0 >= cv6Var11.e()) {
                                        boolean z16 = d.m.e;
                                        if (z16) {
                                            yye.p(z16);
                                        }
                                        u4c u4cVar4 = d.o;
                                        int i13 = i3;
                                        while (true) {
                                            cv6VarArr = ev6Var6.j;
                                            if (i13 >= cv6VarArr.length) {
                                                break;
                                            }
                                            cv6[] cv6VarArr3 = ev6Var6.k;
                                            cv6 cv6Var12 = cv6VarArr3[i13];
                                            cv6 cv6Var13 = cv6VarArr[i13];
                                            if (cv6Var12 == cv6Var13) {
                                                cv6Var13.getClass();
                                                cv6VarArr3[i13] = cv6Var13.m;
                                            }
                                            cv6 cv6Var14 = cv6VarArr[i13];
                                            cv6Var14.getClass();
                                            cv6VarArr[i13] = cv6Var14.m;
                                            ev6Var6.q();
                                            cv6VarArr[i13].getClass();
                                            i13++;
                                        }
                                        cv6 cv6Var15 = cv6VarArr[i3];
                                        cv6Var15.getClass();
                                        u4c u4cVar5 = cv6Var15.o;
                                        qub qubVar = this.Y.a;
                                        long j14 = j5;
                                        C0(qubVar, cv6Var15.g.a, qubVar, d.g.a, -9223372036854775807L, false);
                                        if (cv6Var15.e && ((z15 && this.u0 != j14) || cv6Var15.a.p() != j14)) {
                                            this.u0 = j14;
                                            boolean z17 = z15 && !this.v0;
                                            if (z17) {
                                                int i14 = 0;
                                                while (true) {
                                                    if (i14 >= zc9VarArr3.length) {
                                                        break;
                                                    }
                                                    boolean q = u4cVar5.q(i14);
                                                    n74[] n74VarArr = (n74[]) u4cVar5.d;
                                                    if (q && zc9VarArr3[i14].a.b != -2 && !lh7.a(n74VarArr[i14].n().t, n74VarArr[i14].n().l) && !zc9VarArr3[i14].g()) {
                                                        z17 = false;
                                                        break;
                                                    }
                                                    i14++;
                                                }
                                            }
                                            if (!z17) {
                                                long e2 = cv6Var15.e();
                                                int length2 = zc9VarArr3.length;
                                                int i15 = 0;
                                                while (i15 < length2) {
                                                    zc9 zc9Var4 = zc9VarArr3[i15];
                                                    vg0 vg0Var2 = zc9Var4.c;
                                                    vg0 vg0Var3 = zc9Var4.a;
                                                    if (zc9.k(vg0Var3) && (b6 = zc9Var4.d) != 5 && b6 != 2) {
                                                        zc9.o(vg0Var3, e2);
                                                    }
                                                    if (vg0Var2 == null || vg0Var2.n == 0 || (b5 = zc9Var4.d) == 4 || b5 == 3) {
                                                        cv6Var4 = cv6Var15;
                                                    } else {
                                                        cv6Var4 = cv6Var15;
                                                        zc9.o(vg0Var2, e2);
                                                    }
                                                    i15++;
                                                    cv6Var15 = cv6Var4;
                                                }
                                                cv6 cv6Var16 = cv6Var15;
                                                if (!cv6Var16.g()) {
                                                    ev6Var6.s(cv6Var16);
                                                    t(false);
                                                    C();
                                                }
                                            }
                                        }
                                        for (zc9 zc9Var5 : zc9VarArr3) {
                                            long e3 = cv6Var15.e();
                                            vg0 vg0Var4 = zc9Var5.a;
                                            int i16 = zc9Var5.b;
                                            boolean q2 = u4cVar4.q(i16);
                                            boolean q3 = u4cVar5.q(i16);
                                            vg0 vg0Var5 = zc9Var5.c;
                                            if (vg0Var5 == null || (b4 = zc9Var5.d) == 4 || b4 == 3 || (b4 == 0 && zc9.k(vg0Var4))) {
                                                vg0Var5 = vg0Var4;
                                            }
                                            if (q2 && !vg0Var5.E) {
                                                boolean z18 = vg0Var4.b == -2;
                                                yc9 yc9Var = ((yc9[]) u4cVar4.c)[i16];
                                                yc9 yc9Var2 = ((yc9[]) u4cVar5.c)[i16];
                                                if (!q3 || !Objects.equals(yc9Var2, yc9Var) || z18 || zc9Var5.g()) {
                                                    zc9.o(vg0Var5, e3);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else if (d.g.i || this.c0) {
                        for (zc9 zc9Var6 : zc9VarArr3) {
                            if (zc9Var6.i(d)) {
                                vg0 d4 = zc9Var6.d(d);
                                d4.getClass();
                                if (d4.m()) {
                                    long j15 = d.g.e;
                                    long j16 = (j15 == j5 || j15 == Long.MIN_VALUE) ? j5 : j15 + d.p;
                                    vg0 d5 = zc9Var6.d(d);
                                    d5.getClass();
                                    zc9.o(d5, j16);
                                }
                            }
                        }
                    }
                }
                ev6 ev6Var7 = this.H;
                d2 = ev6Var7.d();
                if (d2 != null && ev6Var7.i != d2) {
                    for (i7 = 0; i7 < this.a.length; i7++) {
                        if (!d2.h[i7]) {
                            cv6 d6 = ev6Var7.d();
                            u4c u4cVar6 = d6.o;
                            zc9[] zc9VarArr5 = this.a;
                            boolean z19 = true;
                            for (zc9 zc9Var7 : zc9VarArr5) {
                                int c3 = zc9Var7.c();
                                oc3 oc3Var = this.y;
                                int m = zc9Var7.m(zc9Var7.a, d6, u4cVar6, oc3Var);
                                int m2 = zc9Var7.m(zc9Var7.c, d6, u4cVar6, oc3Var);
                                if (m == 1) {
                                    m = m2;
                                }
                                if ((m & 2) != 0 && (z10 = this.k0) && z10) {
                                    this.k0 = false;
                                    if (this.Y.p) {
                                        this.h.h(2);
                                    }
                                }
                                this.l0 -= c3 - zc9Var7.c();
                                z19 &= (m & 1) != 0;
                            }
                            if (z19) {
                                for (int i17 = 0; i17 < zc9VarArr5.length; i17++) {
                                    if (u4cVar6.q(i17) && !zc9VarArr5[i17].i(d6)) {
                                        j(d6, i17, false, d6.e());
                                    }
                                }
                            }
                            b2 = 3;
                            if (z19) {
                                a0(ev6Var7.d());
                            }
                            zc9VarArr = this.a;
                            ev6Var = this.H;
                            z8 = false;
                            loop9: while (s0() && !this.c0 && (cv6Var2 = ev6Var.i) != null && (cv6Var3 = cv6Var2.m) != null && this.n0 >= cv6Var3.e()) {
                                for (i4 = 0; i4 < this.a.length; i4++) {
                                    if (!cv6Var3.h[i4]) {
                                        break loop9;
                                    }
                                }
                                if (z8) {
                                    E(-1);
                                }
                                this.v0 = false;
                                a = ev6Var.a();
                                a.getClass();
                                if (this.Y.b.a.equals(a.g.a.a)) {
                                    z07 z07Var = this.Y.b;
                                    if (z07Var.b == -1) {
                                        z07 z07Var2 = a.g.a;
                                        if (z07Var2.b == -1 && z07Var.e != z07Var2.e) {
                                            z9 = true;
                                            dv6 dv6Var2 = a.g;
                                            z07 z07Var3 = dv6Var2.a;
                                            boolean z20 = z9;
                                            long j17 = dv6Var2.b;
                                            b3 = b2;
                                            this.Y = x(z07Var3, j17, dv6Var2.d, j17, !z20, 0);
                                            P();
                                            B0();
                                            for (i5 = 0; i5 < zc9VarArr.length; i5++) {
                                                if ((!this.P ? false : this.a[i5].g()) && a == ev6Var.k[i5]) {
                                                    zc9 zc9Var8 = zc9VarArr[i5];
                                                    byte b7 = zc9Var8.d;
                                                    if (b7 == 4 || b7 == 5) {
                                                        boolean z21 = b7 == 5;
                                                        vg0 vg0Var6 = zc9Var8.a;
                                                        vg0 vg0Var7 = zc9Var8.c;
                                                        if (z21) {
                                                            vg0Var7.getClass();
                                                            vg0Var7.d(17, vg0Var6);
                                                        } else {
                                                            vg0Var7.getClass();
                                                            vg0Var6.d(17, vg0Var7);
                                                        }
                                                        zc9Var8.d = zc9Var8.d == 5 ? (byte) 0 : (byte) 1;
                                                    } else if (b7 == 2) {
                                                        zc9Var8.d = (byte) 0;
                                                    } else if (b7 == b3) {
                                                        zc9Var8.d = (byte) 1;
                                                    }
                                                }
                                            }
                                            if (this.Y.e == b3) {
                                                u0();
                                            }
                                            u4c u4cVar7 = ev6Var.i.o;
                                            for (i6 = 0; i6 < zc9VarArr.length; i6++) {
                                                if (u4cVar7.q(i6)) {
                                                    zc9 zc9Var9 = zc9VarArr[i6];
                                                    vg0 vg0Var8 = zc9Var9.c;
                                                    vg0 vg0Var9 = zc9Var9.a;
                                                    if (zc9.k(vg0Var9)) {
                                                        vg0Var9.i();
                                                    } else if (vg0Var8 != null && vg0Var8.n != 0) {
                                                        vg0Var8.i();
                                                    }
                                                }
                                            }
                                            b2 = b3;
                                            z8 = true;
                                        }
                                    }
                                }
                                z9 = false;
                                dv6 dv6Var22 = a.g;
                                z07 z07Var32 = dv6Var22.a;
                                boolean z202 = z9;
                                long j172 = dv6Var22.b;
                                b3 = b2;
                                this.Y = x(z07Var32, j172, dv6Var22.d, j172, !z202, 0);
                                P();
                                B0();
                                while (i5 < zc9VarArr.length) {
                                }
                                if (this.Y.e == b3) {
                                }
                                u4c u4cVar72 = ev6Var.i.o;
                                while (i6 < zc9VarArr.length) {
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
                zc9VarArr = this.a;
                ev6Var = this.H;
                z8 = false;
                loop9: while (s0()) {
                    while (i4 < this.a.length) {
                    }
                    if (z8) {
                    }
                    this.v0 = false;
                    a = ev6Var.a();
                    a.getClass();
                    if (this.Y.b.a.equals(a.g.a.a)) {
                    }
                    z9 = false;
                    dv6 dv6Var222 = a.g;
                    z07 z07Var322 = dv6Var222.a;
                    boolean z2022 = z9;
                    long j1722 = dv6Var222.b;
                    b3 = b2;
                    this.Y = x(z07Var322, j1722, dv6Var222.d, j1722, !z2022, 0);
                    P();
                    B0();
                    while (i5 < zc9VarArr.length) {
                    }
                    if (this.Y.e == b3) {
                    }
                    u4c u4cVar722 = ev6Var.i.o;
                    while (i6 < zc9VarArr.length) {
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
            zc9[] zc9VarArr32 = this.a;
            ev6 ev6Var62 = this.H;
            d = ev6Var62.d();
            if (d != null) {
            }
            ev6 ev6Var72 = this.H;
            d2 = ev6Var72.d();
            if (d2 != null) {
                while (i7 < this.a.length) {
                }
            }
            b2 = 3;
            zc9VarArr = this.a;
            ev6Var = this.H;
            z8 = false;
            loop9: while (s0()) {
            }
            i = 5;
            this.t0.getClass();
        }
        cv6 cv6Var17 = this.H.i;
        long j18 = j;
        if (cv6Var17 == null) {
            U(j18);
            return;
        }
        Trace.beginSection("doSomeWork");
        B0();
        if (cv6Var17.e) {
            this.F.getClass();
            this.o0 = xec.T(SystemClock.elapsedRealtime());
            cv6Var17.a.n(this.Y.s - this.x);
            int i18 = 0;
            boolean z22 = false;
            z = true;
            z2 = true;
            while (true) {
                zc9[] zc9VarArr6 = this.a;
                if (i18 >= zc9VarArr6.length) {
                    break;
                }
                zc9 zc9Var10 = zc9VarArr6[i18];
                if (zc9Var10.c() == 0) {
                    G(i18, false);
                } else {
                    long j19 = this.n0;
                    long j20 = this.o0;
                    vg0 vg0Var10 = zc9Var10.c;
                    vg0 vg0Var11 = zc9Var10.a;
                    if (zc9.k(vg0Var11)) {
                        vg0Var11.B(j19, j20);
                    }
                    if (vg0Var10 != null && vg0Var10.n != 0) {
                        vg0Var10.B(j19, j20);
                    }
                    boolean z23 = z2 && zc9Var10.f();
                    boolean z24 = (this.V && zc9Var10.j() && ((b = zc9Var10.a.b) == 2 || b == 4) && !zc9Var10.f()) ? true : z22;
                    vg0 d7 = zc9Var10.d(cv6Var17);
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
            cv6Var17.a.l();
            z = true;
            z2 = true;
        }
        long j21 = cv6Var17.g.e;
        if (z2 && cv6Var17.e) {
            j2 = -9223372036854775807L;
            if (j21 == -9223372036854775807L || j21 <= this.Y.s) {
                z3 = true;
                if (z3 && this.c0) {
                    this.c0 = false;
                    int i19 = this.Y.n;
                    this.Z.a(0);
                    A0(this.Q.c(this.Y.e, false), i19, i, false);
                }
                if (z3 || !cv6Var17.g.i) {
                    ph8Var = this.Y;
                    if (ph8Var.e != 2) {
                        ev6 ev6Var8 = this.H;
                        if (this.l0 == 0) {
                            z6 = B();
                            j3 = j2;
                        } else {
                            if (z) {
                                if (ph8Var.g) {
                                    cv6 cv6Var18 = ev6Var8.i;
                                    long j22 = t0(ph8Var.a, cv6Var18.g.a) ? this.J.h : j2;
                                    cv6 cv6Var19 = ev6Var8.l;
                                    boolean z26 = cv6Var19.g() && cv6Var19.g.i;
                                    boolean z27 = cv6Var19.g.a.c() && !cv6Var19.e;
                                    if (!z26 && !z27) {
                                        long o = o(cv6Var19.d());
                                        nc3 nc3Var2 = this.f;
                                        ki8 ki8Var2 = this.L;
                                        qub qubVar2 = this.Y.a;
                                        z07 z07Var4 = cv6Var18.g.a;
                                        float f = this.y.f().a;
                                        j3 = j2;
                                        boolean z28 = this.Y.l;
                                        boolean z29 = this.d0;
                                        nc3Var2.getClass();
                                        long j23 = j22;
                                        eu6 eu6Var = qubVar2.m(qubVar2.g(z07Var4.a, nc3Var2.b).c, nc3Var2.a, 0L).b.b;
                                        if (eu6Var != null) {
                                            String scheme = eu6Var.a.getScheme();
                                            if (TextUtils.isEmpty(scheme) || nc3.q.contains(scheme)) {
                                                z5 = true;
                                                long H = xec.H(o, f);
                                                j4 = !z29 ? z5 ? nc3Var2.k : nc3Var2.j : z5 ? nc3Var2.i : nc3Var2.h;
                                                if (j23 != j3) {
                                                    j4 = Math.min(j23 / 2, j4);
                                                }
                                                if (j4 > 0 && H < j4) {
                                                    if (!(!z5 ? nc3Var2.l : false)) {
                                                        int b8 = nc3Var2.b(ki8Var2);
                                                        mc3 mc3Var = (mc3) nc3Var2.o.get(ki8Var2);
                                                        mc3Var.getClass();
                                                    }
                                                }
                                                z6 = true;
                                            }
                                        }
                                        z5 = false;
                                        long H2 = xec.H(o, f);
                                        if (!z29) {
                                        }
                                        if (j23 != j3) {
                                        }
                                        if (j4 > 0) {
                                            if (!(!z5 ? nc3Var2.l : false)) {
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
                                oc3 oc3Var2 = this.y;
                                z4 = true;
                                oc3Var2.b = true;
                                ((if2) oc3Var2.c).b();
                                u0();
                                if (this.Y.e == 2) {
                                    int i20 = 0;
                                    while (true) {
                                        zc9[] zc9VarArr7 = this.a;
                                        if (i20 >= zc9VarArr7.length) {
                                            break;
                                        }
                                        if (zc9VarArr7[i20].i(cv6Var17)) {
                                            F(i20);
                                        }
                                        i20++;
                                    }
                                    ph8 ph8Var5 = this.Y;
                                    if (!ph8Var5.g && ph8Var5.r < 500000 && y(this.H.l) && s0()) {
                                        long j24 = this.s0;
                                        ljb ljbVar = this.F;
                                        if (j24 == -9223372036854775807L) {
                                            ljbVar.getClass();
                                            this.s0 = SystemClock.elapsedRealtime();
                                        } else {
                                            ljbVar.getClass();
                                            if (SystemClock.elapsedRealtime() - this.s0 >= 4000) {
                                                throw new pgb(0, 4000);
                                            }
                                        }
                                        boolean z30 = (s0() || this.Y.e != 3) ? false : z4;
                                        z7 = (!this.k0 && this.j0 && z30) ? z4 : false;
                                        ph8Var2 = this.Y;
                                        if (ph8Var2.p != z7) {
                                            ph8Var2 = ph8Var2.i(z7);
                                            this.Y = ph8Var2;
                                        }
                                        this.j0 = false;
                                        if (!z7 && (i2 = ph8Var2.e) != 4 && (z30 || i2 == 2 || (i2 == 3 && this.l0 != 0))) {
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
                                ph8Var2 = this.Y;
                                if (ph8Var2.p != z7) {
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
                            for (cv6 cv6Var20 = this.H.i; cv6Var20 != null; cv6Var20 = cv6Var20.m) {
                                for (n74 n74Var : (n74[]) cv6Var20.o.d) {
                                    if (n74Var != null) {
                                        n74Var.t();
                                    }
                                }
                            }
                            lc3 lc3Var = this.J;
                            long j25 = lc3Var.h;
                            if (j25 != j3) {
                                long j26 = j25 + lc3Var.b;
                                lc3Var.h = j26;
                                long j27 = lc3Var.g;
                                if (j27 != j3 && j26 > j27) {
                                    lc3Var.h = j27;
                                }
                                lc3Var.l = j3;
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
                    ph8Var2 = this.Y;
                    if (ph8Var2.p != z7) {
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
                ph8Var2 = this.Y;
                if (ph8Var2.p != z7) {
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
        ph8Var = this.Y;
        if (ph8Var.e != 2) {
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
        ph8Var2 = this.Y;
        if (ph8Var2.p != z7) {
        }
        this.j0 = false;
        if (!z7) {
        }
        Trace.endSection();
    }

    public final void i0(p64 p64Var) {
        this.t0 = p64Var;
        qub qubVar = this.Y.a;
        ev6 ev6Var = this.H;
        ev6Var.getClass();
        p64Var.getClass();
        if (ev6Var.q.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < ev6Var.q.size(); i++) {
            ((cv6) ev6Var.q.get(i)).i();
        }
        ev6Var.q = arrayList;
        ev6Var.m = null;
        ev6Var.p();
    }

    public final void j(cv6 cv6Var, int i, boolean z, long j) {
        zc9 zc9Var = this.a[i];
        boolean j2 = zc9Var.j();
        vg0 vg0Var = zc9Var.a;
        if (j2) {
            return;
        }
        boolean z2 = cv6Var == this.H.i;
        u4c u4cVar = cv6Var.o;
        yc9 yc9Var = ((yc9[]) u4cVar.c)[i];
        n74 n74Var = ((n74[]) u4cVar.d)[i];
        boolean z3 = s0() && this.Y.e == 3;
        boolean z4 = !z && z3;
        this.l0++;
        jv9 jv9Var = cv6Var.c[i];
        long j3 = cv6Var.p;
        z07 z07Var = cv6Var.g.a;
        vg0 vg0Var2 = zc9Var.c;
        int length = n74Var != null ? n74Var.length() : 0;
        ip4[] ip4VarArr = new ip4[length];
        for (int i2 = 0; i2 < length; i2++) {
            n74Var.getClass();
            ip4VarArr[i2] = n74Var.i(i2);
        }
        byte b = zc9Var.d;
        oc3 oc3Var = this.y;
        if (b == 0 || b == 2 || b == 5) {
            zc9Var.e = true;
            yye.p(vg0Var.n == 0);
            vg0Var.d = yc9Var;
            vg0Var.H = z07Var;
            vg0Var.n = (byte) 1;
            vg0Var.r(z4, z2);
            vg0Var.C(ip4VarArr, jv9Var, j, j3, z07Var);
            vg0Var.D(j, z4, true);
            oc3Var.i(vg0Var);
        } else {
            zc9Var.f = true;
            vg0Var2.getClass();
            yye.p(vg0Var2.n == 0);
            vg0Var2.d = yc9Var;
            vg0Var2.H = z07Var;
            vg0Var2.n = (byte) 1;
            vg0Var2.r(z4, z2);
            vg0Var2.C(ip4VarArr, jv9Var, j, j3, z07Var);
            vg0Var2.D(j, z4, true);
            oc3Var.i(vg0Var2);
        }
        f74 f74Var = new f74(this);
        vg0 d = zc9Var.d(cv6Var);
        d.getClass();
        d.d(11, f74Var);
        if (z3 && z2) {
            zc9Var.p();
        }
    }

    public final void j0(int i) {
        this.g0 = i;
        qub qubVar = this.Y.a;
        ev6 ev6Var = this.H;
        ev6Var.g = i;
        int w = ev6Var.w(qubVar);
        if ((w & 1) != 0) {
            V(true);
        } else if ((w & 2) != 0) {
            g();
        }
        t(false);
    }

    public final void k(long j, boolean[] zArr) {
        zc9[] zc9VarArr;
        l74 l74Var;
        long j2;
        yye.p(!z());
        cv6 d = this.H.d();
        u4c u4cVar = d.o;
        int i = 0;
        while (true) {
            zc9VarArr = this.a;
            if (i >= zc9VarArr.length) {
                break;
            }
            if (!u4cVar.q(i)) {
                zc9VarArr[i].n();
            }
            i++;
        }
        int i2 = 0;
        while (i2 < zc9VarArr.length) {
            if (!u4cVar.q(i2) || zc9VarArr[i2].i(d)) {
                l74Var = this;
                j2 = j;
            } else {
                l74Var = this;
                j2 = j;
                l74Var.j(d, i2, zArr[i2], j2);
            }
            i2++;
            this = l74Var;
            j = j2;
        }
    }

    public final void k0(boolean z) {
        if (!z) {
            k74 k74Var = this.W;
            njb njbVar = this.h;
            if (k74Var != null && this.V && !njbVar.a.hasMessages(37)) {
                this.X++;
            }
            int i = this.X;
            if (i > 0) {
                this.O.e(new rl3((Object) this, i, (byte) 6));
            }
            this.X = 0;
            this.V = false;
            njbVar.g(37);
            k74 k74Var2 = this.W;
            if (k74Var2 != null) {
                W(k74Var2);
                this.W = null;
                this.V = false;
            }
        }
        this.U = z;
        d();
    }

    public final long l(qub qubVar, Object obj, long j) {
        nub nubVar = this.w;
        int i = qubVar.g(obj, nubVar).c;
        pub pubVar = this.s;
        qubVar.n(i, pubVar);
        if (pubVar.e != -9223372036854775807L && pubVar.a() && pubVar.h) {
            return xec.T(xec.E(pubVar.f) - pubVar.e) - (j + nubVar.e);
        }
        return -9223372036854775807L;
    }

    public final void l0(px9 px9Var) {
        this.T = px9Var;
        d();
    }

    public final Pair m(qub qubVar) {
        long j = 0;
        if (qubVar.p()) {
            return Pair.create(ph8.u, 0L);
        }
        int a = qubVar.a(this.h0);
        Pair i = qubVar.i(this.s, this.w, a, -9223372036854775807L);
        z07 u = this.H.u(this.Y, qubVar, i.first, 0L, true, false);
        long longValue = ((Long) i.second).longValue();
        if (u.c()) {
            Object obj = u.a;
            nub nubVar = this.w;
            qubVar.g(obj, nubVar);
            if (u.c == nubVar.e(u.b)) {
                da daVar = da.c;
            }
        } else {
            j = longValue;
        }
        return Pair.create(u, Long.valueOf(j));
    }

    public final void m0(boolean z) {
        this.h0 = z;
        qub qubVar = this.Y.a;
        ev6 ev6Var = this.H;
        ev6Var.h = z;
        int w = ev6Var.w(qubVar);
        if ((w & 1) != 0) {
            V(true);
        } else if ((w & 2) != 0) {
            g();
        }
        t(false);
    }

    public final long n(cv6 cv6Var, int i) {
        if (cv6Var == null) {
            return 0L;
        }
        if (cv6Var.e) {
            zc9[] zc9VarArr = this.a;
            if (zc9VarArr[i].i(cv6Var)) {
                vg0 d = zc9VarArr[i].d(cv6Var);
                Objects.requireNonNull(d);
                return d.y;
            }
        }
        return cv6Var.p;
    }

    public final void n0(bna bnaVar) {
        this.Z.a(1);
        m17 m17Var = this.I;
        int size = m17Var.c.size();
        if (bnaVar.c() != size) {
            bnaVar = bnaVar.a().b(0, size);
        }
        m17Var.k = bnaVar;
        u(m17Var.b(), false);
    }

    public final long o(long j) {
        cv6 cv6Var = this.H.l;
        if (cv6Var == null) {
            return 0L;
        }
        return Math.max(0L, j - (this.n0 - cv6Var.p));
    }

    public final void o0(int i) {
        ph8 ph8Var = this.Y;
        if (ph8Var.e != i) {
            if (i != 2) {
                this.s0 = -9223372036854775807L;
            }
            if (i != 3 && ph8Var.p) {
                ph8Var = ph8Var.i(false);
                this.Y = ph8Var;
            }
            this.Y = ph8Var.h(i);
        }
    }

    public final void p(int i) {
        ph8 ph8Var = this.Y;
        A0(i, ph8Var.n, ph8Var.m, ph8Var.l);
    }

    public final void p0(jhc jhcVar) {
        for (zc9 zc9Var : this.a) {
            vg0 vg0Var = zc9Var.a;
            byte b = vg0Var.b;
            if (b == 2 || b == 4) {
                vg0Var.d(7, jhcVar);
                vg0 vg0Var2 = zc9Var.c;
                if (vg0Var2 != null) {
                    vg0Var2.d(7, jhcVar);
                }
            }
        }
    }

    public final void q() {
        r0(this.w0);
    }

    public final void q0(Object obj, xr2 xr2Var) {
        for (zc9 zc9Var : this.a) {
            vg0 vg0Var = zc9Var.a;
            if (vg0Var.b == 2) {
                byte b = zc9Var.d;
                if (b == 5 || b == 3 || b == 1) {
                    vg0 vg0Var2 = zc9Var.c;
                    vg0Var2.getClass();
                    vg0Var2.d(1, obj);
                } else {
                    vg0Var.d(1, obj);
                }
            }
        }
        int i = this.Y.e;
        if (i == 3 || i == 2) {
            this.h.h(2);
        }
        if (xr2Var != null) {
            xr2Var.e();
        }
    }

    public final void r(bv6 bv6Var) {
        ev6 ev6Var = this.H;
        cv6 cv6Var = ev6Var.l;
        if (cv6Var != null && cv6Var.a == bv6Var) {
            ev6Var.r(this.n0);
            C();
            return;
        }
        cv6 cv6Var2 = ev6Var.m;
        if (cv6Var2 == null || cv6Var2.a != bv6Var) {
            return;
        }
        D();
    }

    public final void r0(float f) {
        this.w0 = f;
        float f2 = f * this.Q.g;
        for (zc9 zc9Var : this.a) {
            vg0 vg0Var = zc9Var.a;
            if (vg0Var.b == 1) {
                vg0Var.d(2, Float.valueOf(f2));
                vg0 vg0Var2 = zc9Var.c;
                if (vg0Var2 != null) {
                    vg0Var2.d(2, Float.valueOf(f2));
                }
            }
        }
    }

    public final void s(IOException iOException, int i) {
        n64 n64Var = new n64(0, iOException, i);
        cv6 cv6Var = this.H.i;
        if (cv6Var != null) {
            n64Var = n64Var.a(cv6Var.g.a);
        }
        bid.d("ExoPlayerImplInternal", "Playback error", n64Var);
        v0(false, false);
        this.Y = this.Y.f(n64Var);
    }

    public final boolean s0() {
        ph8 ph8Var = this.Y;
        return ph8Var.l && ph8Var.n == 0;
    }

    public final void t(boolean z) {
        cv6 cv6Var = this.H.l;
        z07 z07Var = cv6Var == null ? this.Y.b : cv6Var.g.a;
        boolean equals = this.Y.k.equals(z07Var);
        if (!equals) {
            this.Y = this.Y.c(z07Var);
        }
        ph8 ph8Var = this.Y;
        ph8Var.q = cv6Var == null ? ph8Var.s : cv6Var.d();
        ph8 ph8Var2 = this.Y;
        ph8Var2.r = o(ph8Var2.q);
        if ((!equals || z) && cv6Var != null && cv6Var.e) {
            y0(cv6Var.g.a, cv6Var.o);
        }
    }

    public final boolean t0(qub qubVar, z07 z07Var) {
        if (z07Var.c() || qubVar.p()) {
            return false;
        }
        int i = qubVar.g(z07Var.a, this.w).c;
        pub pubVar = this.s;
        qubVar.n(i, pubVar);
        return pubVar.a() && pubVar.h && pubVar.e != -9223372036854775807L;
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
    public final void u(qub qubVar, boolean z) {
        ev6 ev6Var;
        boolean z2;
        z07 z07Var;
        long j;
        qub qubVar2;
        pub pubVar;
        long j2;
        int i;
        long j3;
        int i2;
        boolean z3;
        boolean z4;
        boolean z5;
        int i3;
        boolean z6;
        ph8 ph8Var;
        nub nubVar;
        boolean z7;
        ev6 ev6Var2;
        long j4;
        qub qubVar3;
        long j5;
        long j6;
        int i4;
        qub qubVar4;
        j74 j74Var;
        int i5;
        long longValue;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        qub qubVar5;
        z07 z07Var2;
        zc9[] zc9VarArr;
        ev6 ev6Var3;
        boolean z12;
        long j7;
        long j8;
        ph8 ph8Var2 = this.Y;
        k74 k74Var = this.m0;
        ev6 ev6Var4 = this.H;
        int i6 = this.g0;
        boolean z13 = this.h0;
        pub pubVar2 = this.s;
        nub nubVar2 = this.w;
        boolean z14 = this.R;
        if (qubVar.p()) {
            z07 z07Var3 = ph8.u;
            boolean z15 = (z07Var3.equals(ph8Var2.b) && ph8Var2.s == 0) ? false : true;
            qubVar3 = qubVar;
            j74Var = new j74(z07Var3, 0L, -9223372036854775807L, false, true, false, z15, z15 && z && !ph8Var2.a.p() && !ph8Var2.a.g(ph8Var2.b.a, nubVar2).f, 4);
        } else {
            z07 z07Var4 = ph8Var2.b;
            Object obj = z07Var4.a;
            qub qubVar6 = ph8Var2.a;
            if (qubVar6.p() || qubVar6.g(z07Var4.a, nubVar2).f) {
                ev6Var = ev6Var4;
                z2 = true;
            } else {
                ev6Var = ev6Var4;
                z2 = false;
            }
            long j9 = (ph8Var2.b.c() || z2) ? ph8Var2.c : ph8Var2.s;
            if (k74Var != null) {
                z07Var = z07Var4;
                j = 1;
                qubVar2 = qubVar;
                Pair S = S(qubVar2, k74Var, true, i6, z13, pubVar2, nubVar2);
                if (S == null) {
                    i = qubVar2.a(z13);
                    longValue = j9;
                    z11 = true;
                    z10 = false;
                    z9 = false;
                } else {
                    long j10 = k74Var.c;
                    Object obj2 = S.first;
                    if (j10 == -9223372036854775807L) {
                        i = qubVar2.g(obj2, nubVar2).c;
                        longValue = j9;
                        z8 = false;
                    } else {
                        longValue = ((Long) S.second).longValue();
                        obj = obj2;
                        i = -1;
                        z8 = true;
                    }
                    z9 = ph8Var2.e == 4;
                    z10 = z8;
                    z11 = false;
                }
                z4 = z11;
                z5 = z10;
                z3 = z9;
                i2 = -1;
                long j11 = longValue;
                pubVar = pubVar2;
                j2 = j11;
            } else {
                z07Var = z07Var4;
                j = 1;
                qubVar2 = qubVar;
                if (ph8Var2.a.p()) {
                    i = qubVar2.a(z13);
                    pubVar = pubVar2;
                } else if (qubVar2.b(obj) == -1) {
                    int T = T(pubVar2, nubVar2, i6, z13, obj, ph8Var2.a, qubVar2);
                    pubVar = pubVar2;
                    qubVar2 = qubVar2;
                    nubVar2 = nubVar2;
                    if (T == -1) {
                        i3 = qubVar2.a(z13);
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
                    pubVar = pubVar2;
                    if (j9 == -9223372036854775807L) {
                        int i7 = qubVar2.g(obj, nubVar2).c;
                        obj = obj;
                        i = i7;
                    } else if (z2) {
                        ph8Var2.a.g(z07Var.a, nubVar2);
                        if (ph8Var2.a.m(nubVar2.c, pubVar, 0L).m == ph8Var2.a.b(z07Var.a)) {
                            Pair i8 = qubVar2.i(pubVar, nubVar2, qubVar2.g(obj, nubVar2).c, j9 + nubVar2.e);
                            obj = i8.first;
                            j3 = ((Long) i8.second).longValue();
                        } else if (qubVar2.g(obj, nubVar2).d != -9223372036854775807L) {
                            j3 = xec.j(j9, 0L, nubVar2.d - 1);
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
                Pair i9 = qubVar2.i(pubVar, nubVar2, i, -9223372036854775807L);
                obj = i9.first;
                j2 = ((Long) i9.second).longValue();
                ph8Var = ph8Var2;
                nubVar = nubVar2;
                z7 = z14;
                ev6Var2 = ev6Var;
                j4 = -9223372036854775807L;
            } else {
                ph8Var = ph8Var2;
                nubVar = nubVar2;
                z7 = z14;
                ev6Var2 = ev6Var;
                j4 = j2;
            }
            Object obj3 = obj;
            z07 u = ev6Var2.u(ph8Var, qubVar, obj3, j2, z7, z2);
            ph8 ph8Var3 = ph8Var;
            qubVar3 = qubVar;
            int i10 = u.e;
            boolean z16 = i10 == i2 || ((i5 = z07Var.e) != i2 && i10 >= i5);
            boolean equals = z07Var.a.equals(obj3);
            boolean z17 = equals && !z07Var.c() && !u.c() && z16;
            if (!z2 && j9 == j4) {
                Object obj4 = z07Var.a;
                int i11 = z07Var.b;
                if (obj4.equals(u.a)) {
                    qubVar3.g(u.a, nubVar);
                    if (z07Var.c()) {
                        nubVar.g(i11);
                    }
                    if (u.c()) {
                        nubVar.g(u.b);
                    }
                }
            }
            if (z17) {
                u = z07Var;
            }
            if (!u.c()) {
                if (equals && z07Var.c()) {
                    qubVar3.g(obj3, nubVar).getClass();
                    ba a = da.c.a(z07Var.b);
                    a.getClass();
                    long j12 = ph8Var3.c;
                    if (j12 == -9223372036854775807L || 0 > j12) {
                        int i12 = a.a;
                        int i13 = z07Var.c;
                        if (i12 > i13 && a.d[i13] == 2) {
                            long j13 = qubVar3.g(obj3, nubVar).d;
                            j5 = j13 != -9223372036854775807L ? Math.min(j13 - j, j2) : j2;
                            j6 = j5;
                        }
                    }
                }
                j5 = j2;
                j6 = j4;
            } else if (u.equals(z07Var)) {
                j6 = j4;
                j5 = ph8Var3.s;
            } else {
                qubVar3.g(u.a, nubVar);
                if (u.c == nubVar.e(u.b)) {
                    da daVar = da.c;
                }
                j6 = j4;
                j5 = 0;
            }
            boolean z18 = (u.equals(ph8Var3.b) && j5 == ph8Var3.s) ? false : true;
            int i14 = qubVar3.b(ph8Var3.b.a) == -1 ? 4 : 3;
            Object obj5 = u.a;
            Object obj6 = ph8Var3.b.a;
            boolean equals2 = obj5.equals(obj6);
            qub qubVar7 = obj6;
            if (equals2) {
                qubVar7 = obj6;
                if (u.b != -1) {
                    qubVar3.g(u.a, nubVar).getClass();
                    ba a2 = da.c.a(u.b);
                    int i15 = u.c;
                    int[] iArr = a2.d;
                    if (i15 < iArr.length) {
                        int i16 = iArr[i15];
                        qubVar7 = i15;
                    }
                    i4 = 0;
                    qubVar4 = i15;
                    j74Var = new j74(u, j5, j6, z3, z4, z5, z18, (z18 || !z || ph8Var3.a.p() || ph8Var3.a.g(ph8Var3.b.a, nubVar).f) ? false : true, i4);
                }
            }
            i4 = i14;
            qubVar4 = qubVar7;
            j74Var = new j74(u, j5, j6, z3, z4, z5, z18, (z18 || !z || ph8Var3.a.p() || ph8Var3.a.g(ph8Var3.b.a, nubVar).f) ? false : true, i4);
        }
        z07 z07Var5 = j74Var.a;
        long j14 = j74Var.b;
        try {
            if (j74Var.e) {
                if (this.Y.e != 1) {
                    o0(4);
                }
                O(false, false, false, true);
            }
            zc9[] zc9VarArr2 = this.a;
            int length = zc9VarArr2.length;
            int i17 = 0;
            qub qubVar8 = qubVar4;
            while (i17 < length) {
                zc9 zc9Var = zc9VarArr2[i17];
                vg0 vg0Var = zc9Var.a;
                boolean equals3 = vg0Var.G.equals(qubVar3);
                if (equals3 == 0) {
                    vg0Var.G = qubVar3;
                    vg0Var.J();
                    vg0Var.z();
                }
                vg0 vg0Var2 = zc9Var.c;
                if (vg0Var2 != null && !vg0Var2.G.equals(qubVar3)) {
                    vg0Var2.G = qubVar3;
                    vg0Var2.J();
                    vg0Var2.z();
                }
                i17++;
                qubVar8 = equals3;
            }
            try {
                if (j74Var.g) {
                    qub qubVar9 = qubVar3;
                    if (!qubVar9.p()) {
                        try {
                            for (cv6 cv6Var = this.H.i; cv6Var != null; cv6Var = cv6Var.m) {
                                if (cv6Var.g.a.equals(z07Var5)) {
                                    cv6Var.g = this.H.l(qubVar9, cv6Var.g);
                                }
                            }
                            z07Var2 = z07Var5;
                            try {
                                j14 = X(z07Var2, j14, z(), j74Var.d);
                                ph8 ph8Var4 = this.Y;
                                z07 z07Var6 = z07Var2;
                                C0(qubVar, z07Var6, ph8Var4.a, ph8Var4.b, !j74Var.f ? j14 : -9223372036854775807L, false);
                                if (!j74Var.g || j74Var.c != this.Y.c) {
                                    long j15 = j74Var.c;
                                    z12 = j74Var.h;
                                    if (z12) {
                                        j7 = this.Y.d;
                                        j8 = j14;
                                    } else {
                                        j8 = j14;
                                        j7 = j8;
                                    }
                                    this.Y = x(z07Var6, j8, j15, j7, z12, j74Var.i);
                                }
                                P();
                                R(qubVar, this.Y.a);
                                this.Y = this.Y.j(qubVar);
                                if (!qubVar.p()) {
                                    this.m0 = null;
                                }
                                t(false);
                                this.h.h(2);
                            } catch (Throwable th) {
                                th = th;
                                j14 = j14;
                                qubVar5 = qubVar9;
                                ph8 ph8Var5 = this.Y;
                                qub qubVar10 = ph8Var5.a;
                                z07 z07Var7 = ph8Var5.b;
                                z07 z07Var8 = z07Var2;
                                C0(qubVar5, z07Var8, qubVar10, z07Var7, !j74Var.f ? j14 : -9223372036854775807L, false);
                                if (!j74Var.g) {
                                }
                                long j16 = j74Var.c;
                                boolean z19 = j74Var.h;
                                this.Y = x(z07Var8, j14, j16, !z19 ? j14 : this.Y.d, z19, j74Var.i);
                                P();
                                R(qubVar5, this.Y.a);
                                this.Y = this.Y.j(qubVar5);
                                if (!qubVar5.p()) {
                                }
                                t(false);
                                this.h.h(2);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            z07Var2 = z07Var5;
                        }
                    }
                } else {
                    try {
                        long[] jArr = new long[this.a.length];
                        int i18 = 0;
                        while (true) {
                            zc9VarArr = this.a;
                            if (i18 >= zc9VarArr.length) {
                                break;
                            }
                            jArr[i18] = n(this.H.j[i18], i18);
                            i18++;
                        }
                        long[] jArr2 = new long[zc9VarArr.length];
                        int i19 = 0;
                        while (true) {
                            int length2 = this.a.length;
                            ev6Var3 = this.H;
                            if (i19 >= length2) {
                                break;
                            }
                            jArr2[i19] = n(ev6Var3.k[i19], i19);
                            i19++;
                        }
                        int x = ev6Var3.x(qubVar3, this.n0, jArr, jArr2);
                        if ((x & 1) != 0) {
                            V(false);
                        } else if ((x & 2) != 0) {
                            g();
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        qubVar8 = qubVar3;
                        qubVar5 = qubVar8;
                        z07Var2 = z07Var5;
                        ph8 ph8Var52 = this.Y;
                        qub qubVar102 = ph8Var52.a;
                        z07 z07Var72 = ph8Var52.b;
                        z07 z07Var82 = z07Var2;
                        C0(qubVar5, z07Var82, qubVar102, z07Var72, !j74Var.f ? j14 : -9223372036854775807L, false);
                        if (!j74Var.g || j74Var.c != this.Y.c) {
                            long j162 = j74Var.c;
                            boolean z192 = j74Var.h;
                            this.Y = x(z07Var82, j14, j162, !z192 ? j14 : this.Y.d, z192, j74Var.i);
                        }
                        P();
                        R(qubVar5, this.Y.a);
                        this.Y = this.Y.j(qubVar5);
                        if (!qubVar5.p()) {
                            this.m0 = null;
                        }
                        t(false);
                        this.h.h(2);
                        throw th;
                    }
                }
                z07Var2 = z07Var5;
                ph8 ph8Var42 = this.Y;
                z07 z07Var62 = z07Var2;
                C0(qubVar, z07Var62, ph8Var42.a, ph8Var42.b, !j74Var.f ? j14 : -9223372036854775807L, false);
                if (!j74Var.g) {
                }
                long j152 = j74Var.c;
                z12 = j74Var.h;
                if (z12) {
                }
                this.Y = x(z07Var62, j8, j152, j7, z12, j74Var.i);
                P();
                R(qubVar, this.Y.a);
                this.Y = this.Y.j(qubVar);
                if (!qubVar.p()) {
                }
                t(false);
                this.h.h(2);
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Throwable th5) {
            th = th5;
            qubVar5 = qubVar3;
        }
    }

    public final void u0() {
        cv6 cv6Var = this.H.i;
        if (cv6Var == null) {
            return;
        }
        u4c u4cVar = cv6Var.o;
        int i = 0;
        while (true) {
            zc9[] zc9VarArr = this.a;
            if (i >= zc9VarArr.length) {
                return;
            }
            if (u4cVar.q(i)) {
                zc9VarArr[i].p();
            }
            i++;
        }
    }

    public final void v(bv6 bv6Var) {
        cv6 cv6Var;
        l74 l74Var;
        ev6 ev6Var = this.H;
        cv6 cv6Var2 = ev6Var.l;
        oc3 oc3Var = this.y;
        if (cv6Var2 == null || cv6Var2.a != bv6Var) {
            int i = 0;
            while (true) {
                if (i >= ev6Var.q.size()) {
                    cv6Var = null;
                    break;
                }
                cv6Var = (cv6) ev6Var.q.get(i);
                if (cv6Var.a == bv6Var) {
                    break;
                } else {
                    i++;
                }
            }
            if (cv6Var != null) {
                yye.p(!cv6Var.e);
                float f = oc3Var.f().a;
                ph8 ph8Var = this.Y;
                cv6Var.f(f, ph8Var.a, ph8Var.l);
                cv6 cv6Var3 = ev6Var.m;
                if (cv6Var3 == null || cv6Var3.a != bv6Var) {
                    return;
                }
                D();
                return;
            }
            return;
        }
        cv6Var2.getClass();
        if (!cv6Var2.e) {
            float f2 = oc3Var.f().a;
            ph8 ph8Var2 = this.Y;
            cv6Var2.f(f2, ph8Var2.a, ph8Var2.l);
        }
        y0(cv6Var2.g.a, cv6Var2.o);
        if (cv6Var2 == ev6Var.i) {
            Q(cv6Var2.g.b, true);
            yye.p(!z());
            k(ev6Var.d().e(), new boolean[this.a.length]);
            a0(cv6Var2);
            ph8 ph8Var3 = this.Y;
            z07 z07Var = ph8Var3.b;
            long j = cv6Var2.g.b;
            l74Var = this;
            l74Var.Y = x(z07Var, j, ph8Var3.c, j, false, 5);
        } else {
            l74Var = this;
        }
        l74Var.C();
    }

    public final void v0(boolean z, boolean z2) {
        O(z || !this.i0, false, true, false);
        this.Z.a(z2 ? 1 : 0);
        nc3 nc3Var = this.f;
        ConcurrentHashMap concurrentHashMap = nc3Var.o;
        ki8 ki8Var = this.L;
        mc3 mc3Var = (mc3) concurrentHashMap.get(ki8Var);
        if (mc3Var != null) {
            int i = mc3Var.a - 1;
            mc3Var.a = i;
            if (i == 0) {
                concurrentHashMap.remove(ki8Var);
                nc3Var.d();
            }
        }
        this.Q.c(1, this.Y.l);
        o0(1);
    }

    public final void w(qh8 qh8Var, float f, boolean z, boolean z2) {
        int i;
        if (z) {
            if (z2) {
                this.Z.a(1);
            }
            this.Y = this.Y.g(qh8Var);
        }
        float f2 = qh8Var.a;
        cv6 cv6Var = this.H.i;
        while (true) {
            i = 0;
            if (cv6Var == null) {
                break;
            }
            n74[] n74VarArr = (n74[]) cv6Var.o.d;
            int length = n74VarArr.length;
            while (i < length) {
                n74 n74Var = n74VarArr[i];
                if (n74Var != null) {
                    n74Var.q(f2);
                }
                i++;
            }
            cv6Var = cv6Var.m;
        }
        zc9[] zc9VarArr = this.a;
        int length2 = zc9VarArr.length;
        while (i < length2) {
            zc9 zc9Var = zc9VarArr[i];
            float f3 = qh8Var.a;
            zc9Var.a.E(f, f3);
            vg0 vg0Var = zc9Var.c;
            if (vg0Var != null) {
                vg0Var.E(f, f3);
            }
            i++;
        }
    }

    public final void w0() {
        oc3 oc3Var = this.y;
        oc3Var.b = false;
        if2 if2Var = (if2) oc3Var.c;
        if (if2Var.c) {
            if2Var.a(if2Var.g());
            if2Var.c = false;
        }
        for (zc9 zc9Var : this.a) {
            vg0 vg0Var = zc9Var.c;
            vg0 vg0Var2 = zc9Var.a;
            if (zc9.k(vg0Var2)) {
                zc9.b(vg0Var2);
            }
            if (vg0Var != null && vg0Var.n != 0) {
                zc9.b(vg0Var);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ph8 x(z07 z07Var, long j, long j2, long j3, boolean z, int i) {
        rb9 rb9Var;
        cv6 cv6Var;
        boolean z2;
        this.q0 = (!this.q0 && j == this.Y.s && z07Var.equals(this.Y.b)) ? false : true;
        P();
        ph8 ph8Var = this.Y;
        l4c l4cVar = ph8Var.h;
        u4c u4cVar = ph8Var.i;
        List list = ph8Var.j;
        if (this.I.l) {
            cv6 cv6Var2 = this.H.i;
            if (cv6Var2 == null) {
                l4cVar = l4c.d;
                u4cVar = this.e;
            } else {
                l4cVar = cv6Var2.n;
                u4cVar = cv6Var2.o;
            }
            n74[] n74VarArr = (n74[]) u4cVar.d;
            lp5 lp5Var = new lp5(4);
            boolean z3 = false;
            for (n74 n74Var : n74VarArr) {
                if (n74Var != null) {
                    ch7 ch7Var = n74Var.i(0).m;
                    if (ch7Var == null) {
                        lp5Var.c(new ch7(new ah7[0]));
                    } else {
                        lp5Var.c(ch7Var);
                        z3 = true;
                    }
                }
            }
            if (z3) {
                rb9Var = lp5Var.f();
            } else {
                mp5 mp5Var = op5.b;
                rb9Var = rb9.e;
            }
            list = rb9Var;
            if (cv6Var2 != null) {
                dv6 dv6Var = cv6Var2.g;
                if (dv6Var.d != j2) {
                    cv6Var2.g = dv6Var.a(j2);
                }
            }
            zc9[] zc9VarArr = this.a;
            if (!z() && (cv6Var = this.H.i) != null) {
                u4c u4cVar2 = cv6Var.o;
                int i2 = 0;
                boolean z4 = false;
                while (true) {
                    if (i2 >= zc9VarArr.length) {
                        z2 = true;
                        break;
                    }
                    if (u4cVar2.q(i2)) {
                        if (zc9VarArr[i2].a.b != 1) {
                            z2 = false;
                            break;
                        }
                        if (((yc9[]) u4cVar2.c)[i2].a != 0) {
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
        } else if (!z07Var.equals(ph8Var.b)) {
            l4cVar = l4c.d;
            u4cVar = this.e;
            mp5 mp5Var2 = op5.b;
            list = rb9.e;
        }
        u4c u4cVar3 = u4cVar;
        List list2 = list;
        l4c l4cVar2 = l4cVar;
        if (z) {
            i74 i74Var = this.Z;
            if (!i74Var.d || i74Var.e == 5) {
                i74Var.a = true;
                i74Var.d = true;
                i74Var.e = i;
            } else {
                yye.f(i == 5);
            }
        }
        ph8 ph8Var2 = this.Y;
        return ph8Var2.d(z07Var, j, j2, j3, o(ph8Var2.q), l4cVar2, u4cVar3, list2);
    }

    public final void x0() {
        cv6 cv6Var = this.H.l;
        boolean z = this.f0 || (cv6Var != null && cv6Var.a.e());
        ph8 ph8Var = this.Y;
        if (z != ph8Var.g) {
            this.Y = ph8Var.b(z);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c0 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y0(z07 z07Var, u4c u4cVar) {
        boolean z;
        int length;
        int i;
        cv6 cv6Var = this.H.l;
        cv6Var.getClass();
        o(cv6Var.d());
        if (t0(this.Y.a, cv6Var.g.a)) {
            long j = this.J.h;
        }
        qub qubVar = this.Y.a;
        float f = this.y.f().a;
        boolean z2 = this.Y.l;
        n74[] n74VarArr = (n74[]) u4cVar.d;
        nc3 nc3Var = this.f;
        nc3Var.getClass();
        sp5 sp5Var = nc3Var.n;
        ki8 ki8Var = this.L;
        Integer num = (Integer) sp5Var.get(ki8Var.a);
        int intValue = (num == null || num.intValue() == -1) ? -1 : num.intValue();
        mc3 mc3Var = (mc3) nc3Var.o.get(ki8Var);
        mc3Var.getClass();
        if (intValue == -1) {
            eu6 eu6Var = qubVar.m(qubVar.g(z07Var.a, nc3Var.b).c, nc3Var.a, 0L).b.b;
            if (eu6Var != null) {
                String scheme = eu6Var.a.getScheme();
                if (TextUtils.isEmpty(scheme) || nc3.q.contains(scheme)) {
                    z = true;
                    length = n74VarArr.length;
                    i = 0;
                    int i2 = 0;
                    while (true) {
                        int i3 = 13107200;
                        if (i >= length) {
                            n74 n74Var = n74VarArr[i];
                            if (n74Var != null) {
                                switch (n74Var.c().c) {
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
                                        q09.c();
                                        break;
                                }
                                return;
                            }
                            i++;
                        } else {
                            intValue = xec.i(i2, 13107200, 210239488);
                        }
                    }
                }
            }
            z = false;
            length = n74VarArr.length;
            i = 0;
            int i22 = 0;
            while (true) {
                int i32 = 13107200;
                if (i >= length) {
                }
                i++;
            }
        }
        mc3Var.c = intValue;
        nc3Var.d();
    }

    public final boolean z() {
        for (int i = 0; i < this.a.length; i++) {
            ev6 ev6Var = this.H;
            if (ev6Var.i != ev6Var.j[i]) {
                return true;
            }
        }
        return false;
    }

    public final void z0(List list, int i, int i2) {
        this.Z.a(1);
        m17 m17Var = this.I;
        m17Var.getClass();
        ArrayList arrayList = m17Var.c;
        yye.f(i >= 0 && i <= i2 && i2 <= arrayList.size());
        yye.f(list.size() == i2 - i);
        for (int i3 = i; i3 < i2; i3++) {
            ((l17) arrayList.get(i3)).a.t((ju6) list.get(i3 - i));
        }
        u(m17Var.b(), false);
    }
}
