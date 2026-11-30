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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class n74 implements Handler.Callback, dw6, ric {
    public static final long x0 = egc.i0(10000);
    public final ArrayList E;
    public final skb F;
    public final u64 G;
    public final hw6 H;
    public final n27 I;
    public final oc3 J;
    public final short K;
    public final sj8 L;
    public final boolean M;
    public final qa3 N;
    public final ukb O;
    public final boolean P;
    public final c00 Q;
    public boolean R;
    public s2a S;
    public wy9 T;
    public boolean U;
    public boolean V;
    public m74 W;
    public int X;
    public xi8 Y;
    public k74 Z;
    public final ge9[] a;
    public boolean a0;
    public final vg0[] b;
    public boolean b0;
    public final boolean[] c;
    public boolean c0;
    public final xd3 d;
    public boolean d0;
    public final b6c e;
    public long e0;
    public final qc3 f;
    public boolean f0;
    public int g0;
    public final ukb h;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public int l0;
    public m74 m0;
    public final npf n;
    public long n0;
    public long o0;
    public int p0;
    public boolean q0;
    public final Looper r;
    public p64 r0;
    public final wvb s;
    public long s0;
    public r64 t0;
    public long u0;
    public boolean v0;
    public final uvb w;
    public float w0;
    public final long x;
    public final rc3 y;

    /* JADX WARN: Type inference failed for: r9v5, types: [int, short] */
    public n74(Context context, vg0[] vg0VarArr, vg0[] vg0VarArr2, xd3 xd3Var, b6c b6cVar, qc3 qc3Var, xa3 xa3Var, int i, boolean z, qa3 qa3Var, s2a s2aVar, oc3 oc3Var, long j, boolean z2, Looper looper, skb skbVar, u64 u64Var, sj8 sj8Var, final ric ricVar, boolean z3) {
        r64 r64Var = r64.a;
        this.u0 = -9223372036854775807L;
        this.G = u64Var;
        this.d = xd3Var;
        this.e = b6cVar;
        this.f = qc3Var;
        this.g0 = i;
        this.h0 = z;
        this.S = s2aVar;
        this.J = oc3Var;
        this.K = (int) j;
        this.b0 = false;
        this.M = z2;
        this.F = skbVar;
        this.L = sj8Var;
        this.t0 = r64Var;
        this.N = qa3Var;
        this.w0 = 1.0f;
        this.T = wy9.b;
        this.R = z3;
        this.s0 = -9223372036854775807L;
        this.e0 = -9223372036854775807L;
        this.x = qc3Var.m;
        tvb tvbVar = xvb.a;
        xi8 k = xi8.k(b6cVar);
        this.Y = k;
        this.Z = new k74(k);
        this.b = new vg0[vg0VarArr.length];
        this.c = new boolean[vg0VarArr.length];
        xd3Var.getClass();
        this.a = new ge9[vg0VarArr.length];
        boolean z4 = false;
        for (int i2 = 0; i2 < vg0VarArr.length; i2++) {
            vg0 vg0Var = vg0VarArr[i2];
            vg0Var.e = i2;
            vg0Var.f = sj8Var;
            vg0Var.h = skbVar;
            this.b[i2] = vg0Var;
            vg0 vg0Var2 = this.b[i2];
            synchronized (vg0Var2.a) {
                vg0Var2.J = xd3Var;
            }
            vg0 vg0Var3 = vg0VarArr2[i2];
            if (vg0Var3 != null) {
                vg0Var3.e = i2;
                vg0Var3.f = sj8Var;
                vg0Var3.h = skbVar;
                z4 = true;
            }
            this.a[i2] = new ge9(vg0VarArr[i2], vg0Var3, i2);
        }
        this.P = z4;
        this.y = new rc3(this, skbVar);
        this.E = new ArrayList();
        this.s = new wvb();
        this.w = new uvb();
        u0f.p(xd3Var.a == null);
        xd3Var.a = this;
        xd3Var.b = xa3Var;
        xd3Var.g = xd3Var.f;
        this.q0 = true;
        ukb a = skbVar.a(looper, null);
        this.O = a;
        this.H = new hw6(qa3Var, a, new yu3(this, (byte) 14), vg0VarArr.length);
        this.I = new n27(this, qa3Var, a, sj8Var, xa3Var);
        npf npfVar = new npf((byte) 2);
        this.n = npfVar;
        Looper p = npfVar.p();
        this.r = p;
        ukb a2 = skbVar.a(p, this);
        this.h = a2;
        this.Q = new c00(context, p, this);
        a2.c(35, new ric() { // from class: f74
            @Override // ric
            public final void b(long j2, long j3, np4 np4Var, MediaFormat mediaFormat) {
                ricVar.b(j2, j3, np4Var, mediaFormat);
                n74.this.b(j2, j3, np4Var, mediaFormat);
            }
        }).b();
        a2.c(39, new g74(this)).b();
    }

    public static Pair S(xvb xvbVar, m74 m74Var, boolean z, int i, boolean z2, wvb wvbVar, uvb uvbVar) {
        int T;
        xvb xvbVar2 = m74Var.a;
        if (xvbVar.p()) {
            return null;
        }
        xvb xvbVar3 = xvbVar2.p() ? xvbVar : xvbVar2;
        try {
            Pair i2 = xvbVar3.i(wvbVar, uvbVar, m74Var.b, m74Var.c);
            if (!xvbVar.equals(xvbVar3)) {
                if (xvbVar.b(i2.first) == -1) {
                    if (!z || (T = T(wvbVar, uvbVar, i, z2, i2.first, xvbVar3, xvbVar)) == -1) {
                        return null;
                    }
                    return xvbVar.i(wvbVar, uvbVar, T, -9223372036854775807L);
                }
                if (xvbVar3.g(i2.first, uvbVar).f && xvbVar3.m(uvbVar.c, wvbVar, 0L).m == xvbVar3.b(i2.first)) {
                    return xvbVar.i(wvbVar, uvbVar, xvbVar.g(i2.first, uvbVar).c, m74Var.c);
                }
            }
            return i2;
        } catch (IndexOutOfBoundsException unused) {
            return null;
        }
    }

    public static int T(wvb wvbVar, uvb uvbVar, int i, boolean z, Object obj, xvb xvbVar, xvb xvbVar2) {
        wvb wvbVar2 = wvbVar;
        xvb xvbVar3 = xvbVar;
        Object obj2 = xvbVar3.m(xvbVar3.g(obj, uvbVar).c, wvbVar, 0L).a;
        for (int i2 = 0; i2 < xvbVar2.o(); i2++) {
            if (xvbVar2.m(i2, wvbVar, 0L).a.equals(obj2)) {
                return i2;
            }
        }
        int b = xvbVar3.b(obj);
        int h = xvbVar3.h();
        int i3 = -1;
        int i4 = 0;
        while (i4 < h && i3 == -1) {
            xvb xvbVar4 = xvbVar3;
            int d = xvbVar4.d(b, uvbVar, wvbVar2, i, z);
            if (d == -1) {
                break;
            }
            i3 = xvbVar2.b(xvbVar4.l(d));
            i4++;
            xvbVar3 = xvbVar4;
            b = d;
            wvbVar2 = wvbVar;
        }
        if (i3 == -1) {
            return -1;
        }
        return xvbVar2.f(i3, uvbVar, false).c;
    }

    public static boolean y(fw6 fw6Var) {
        if (fw6Var != null) {
            try {
                rn6 rn6Var = fw6Var.a;
                if (fw6Var.e) {
                    for (rw9 rw9Var : fw6Var.c) {
                        if (rw9Var != null) {
                            rw9Var.g();
                        }
                    }
                } else {
                    rn6Var.k();
                }
                if ((!fw6Var.e ? 0L : rn6Var.f()) != Long.MIN_VALUE) {
                    return true;
                }
            } catch (IOException unused) {
            }
        }
        return false;
    }

    public final boolean A(int i, a27 a27Var) {
        hw6 hw6Var = this.H;
        fw6 fw6Var = hw6Var.k[i];
        if (fw6Var == null || !fw6Var.g.a.equals(a27Var)) {
            return false;
        }
        return this.a[i].h(hw6Var.k[i]);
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
        xi8 xi8Var = this.Y;
        if (xi8Var.l == z2 && xi8Var.n == i2 && xi8Var.m == i3) {
            return;
        }
        this.Y = xi8Var.e(i3, i2, z2);
        D0(false, false);
        hw6 hw6Var = this.H;
        for (fw6 fw6Var = hw6Var.i; fw6Var != null; fw6Var = fw6Var.m) {
            for (p74 p74Var : (p74[]) fw6Var.o.d) {
                if (p74Var != null) {
                    p74Var.h(z2);
                }
            }
        }
        if (!s0()) {
            w0();
            B0();
            xi8 xi8Var2 = this.Y;
            if (xi8Var2.p) {
                this.Y = xi8Var2.i(false);
            }
            hw6Var.r(this.n0);
            return;
        }
        int i4 = this.Y.e;
        ukb ukbVar = this.h;
        if (i4 != 3) {
            if (i4 == 2) {
                ukbVar.h(2);
            }
        } else {
            rc3 rc3Var = this.y;
            rc3Var.b = true;
            ((jf2) rc3Var.c).b();
            u0();
            ukbVar.h(2);
        }
    }

    public final boolean B() {
        fw6 fw6Var = this.H.i;
        long j = fw6Var.g.e;
        if (fw6Var.e) {
            return j == -9223372036854775807L || this.Y.s < j || !s0();
        }
        return false;
    }

    public final void B0() {
        long j;
        float f;
        long j2;
        fw6 fw6Var = this.H.i;
        if (fw6Var != null) {
            long o = fw6Var.e ? fw6Var.a.o() : -9223372036854775807L;
            if (o != -9223372036854775807L) {
                if (!fw6Var.g()) {
                    this.H.s(fw6Var);
                    f();
                    t(false);
                    C();
                }
                Q(o, true);
                if (o != this.Y.s) {
                    xi8 xi8Var = this.Y;
                    this.Y = x(xi8Var.b, o, xi8Var.c, o, true, 5);
                }
            } else {
                rc3 rc3Var = this.y;
                boolean z = z();
                jf2 jf2Var = (jf2) rc3Var.c;
                vg0 vg0Var = (vg0) rc3Var.e;
                if (vg0Var == null || vg0Var.n() || ((z && ((vg0) rc3Var.e).n != 2) || (!((vg0) rc3Var.e).o() && (z || ((vg0) rc3Var.e).m())))) {
                    rc3Var.a = true;
                    if (rc3Var.b) {
                        jf2Var.b();
                    }
                } else {
                    oo6 oo6Var = (oo6) rc3Var.f;
                    oo6Var.getClass();
                    long g = oo6Var.g();
                    if (rc3Var.a) {
                        if (g >= jf2Var.g()) {
                            rc3Var.a = false;
                            if (rc3Var.b) {
                                jf2Var.b();
                            }
                        } else if (jf2Var.c) {
                            jf2Var.a(jf2Var.g());
                            jf2Var.c = false;
                        }
                    }
                    jf2Var.a(g);
                    yi8 f2 = oo6Var.f();
                    if (!f2.equals((yi8) jf2Var.e)) {
                        jf2Var.c(f2);
                        ((n74) rc3Var.d).h.c(16, f2).b();
                    }
                }
                long g2 = rc3Var.g();
                this.n0 = g2;
                long j3 = g2 - fw6Var.p;
                long j4 = this.Y.s;
                if (!this.E.isEmpty() && !this.Y.b.c()) {
                    if (this.q0) {
                        this.q0 = false;
                    }
                    xi8 xi8Var2 = this.Y;
                    xi8Var2.a.b(xi8Var2.b.a);
                    int min = Math.min(this.p0, this.E.size());
                    if (min > 0 && this.E.get(min - 1) != null) {
                        fhc.d();
                        return;
                    } else {
                        if (min < this.E.size() && this.E.get(min) != null) {
                            fhc.d();
                            return;
                        }
                        this.p0 = min;
                    }
                }
                if (this.y.h()) {
                    boolean z2 = !this.Z.d;
                    xi8 xi8Var3 = this.Y;
                    this.Y = x(xi8Var3.b, j3, xi8Var3.c, j3, z2, 6);
                } else {
                    xi8 xi8Var4 = this.Y;
                    xi8Var4.s = j3;
                    xi8Var4.t = SystemClock.elapsedRealtime();
                }
            }
            this.Y.q = this.H.l.d();
            xi8 xi8Var5 = this.Y;
            xi8Var5.r = o(xi8Var5.q);
            xi8 xi8Var6 = this.Y;
            if (xi8Var6.l && xi8Var6.e == 3 && t0(xi8Var6.a, xi8Var6.b)) {
                xi8 xi8Var7 = this.Y;
                float f3 = 1.0f;
                if (xi8Var7.o.a == 1.0f) {
                    oc3 oc3Var = this.J;
                    long l = l(xi8Var7.a, xi8Var7.b.a, xi8Var7.s);
                    long j5 = this.Y.r;
                    if (oc3Var.c != -9223372036854775807L) {
                        long j6 = l - j5;
                        long j7 = oc3Var.m;
                        if (j7 == -9223372036854775807L) {
                            oc3Var.m = j6;
                            oc3Var.n = 0L;
                        } else {
                            oc3Var.m = Math.max(j6, (long) ((j6 * 9.999871E-4f) + (j7 * 0.999f)));
                            oc3Var.n = (long) ((9.999871E-4f * Math.abs(j6 - r9)) + (oc3Var.n * 0.999f));
                        }
                        if (oc3Var.l != -9223372036854775807L) {
                            j = 1000;
                            if (SystemClock.elapsedRealtime() - oc3Var.l < 1000) {
                                f3 = oc3Var.k;
                            }
                        } else {
                            j = 1000;
                        }
                        oc3Var.l = SystemClock.elapsedRealtime();
                        long j8 = (oc3Var.n * 3) + oc3Var.m;
                        if (oc3Var.h > j8) {
                            float T = egc.T(j);
                            f = 1.0E-7f;
                            long[] jArr = {j8, oc3Var.e, oc3Var.h - (((long) ((oc3Var.k - 1.0f) * T)) + ((long) ((oc3Var.i - 1.0f) * T)))};
                            j2 = jArr[0];
                            for (int i = 1; i < 3; i++) {
                                long j9 = jArr[i];
                                if (j9 > j2) {
                                    j2 = j9;
                                }
                            }
                            oc3Var.h = j2;
                        } else {
                            f = 1.0E-7f;
                            j2 = egc.j(l - ((long) (Math.max(0.0f, oc3Var.k - 1.0f) / 1.0E-7f)), oc3Var.h, j8);
                            oc3Var.h = j2;
                            long j10 = oc3Var.g;
                            if (j10 != -9223372036854775807L && j2 > j10) {
                                oc3Var.h = j10;
                                j2 = j10;
                            }
                        }
                        long j11 = l - j2;
                        if (Math.abs(j11) < oc3Var.a) {
                            oc3Var.k = 1.0f;
                        } else {
                            f3 = egc.h((f * j11) + 1.0f, oc3Var.j, oc3Var.i);
                            oc3Var.k = f3;
                        }
                    }
                    if (this.y.f().a != f3) {
                        yi8 yi8Var = new yi8(f3, this.Y.o.b);
                        this.h.g(16);
                        this.y.c(yi8Var);
                        w(this.Y.o, this.y.f().a, false, false);
                    }
                }
            }
        }
    }

    public final void C() {
        boolean c;
        if (y(this.H.l)) {
            fw6 fw6Var = this.H.l;
            long o = o(!fw6Var.e ? 0L : fw6Var.a.f());
            fw6 fw6Var2 = this.H.i;
            long j = t0(this.Y.a, fw6Var.g.a) ? this.J.h : -9223372036854775807L;
            sj8 sj8Var = this.L;
            xvb xvbVar = this.Y.a;
            a27 a27Var = fw6Var.g.a;
            float f = this.y.f().a;
            boolean z = this.Y.l;
            nc6 nc6Var = new nc6(sj8Var, xvbVar, a27Var, o, f, this.d0, j);
            c = this.f.c(nc6Var);
            fw6 fw6Var3 = this.H.i;
            if (!c && fw6Var3.e && o < 500000 && this.x > 0) {
                fw6Var3.a.m(this.Y.s);
                c = this.f.c(nc6Var);
            }
        } else {
            c = false;
        }
        this.f0 = c;
        if (c) {
            fw6 fw6Var4 = this.H.l;
            fw6Var4.getClass();
            ed6 ed6Var = new ed6();
            ed6Var.a = this.n0 - fw6Var4.p;
            float f2 = this.y.f().a;
            u0f.f(f2 > 0.0f || f2 == -3.4028235E38f);
            ed6Var.b = f2;
            long j2 = this.e0;
            u0f.f(j2 >= 0 || j2 == -9223372036854775807L);
            ed6Var.c = j2;
            fd6 fd6Var = new fd6(ed6Var);
            u0f.p(fw6Var4.m == null);
            fw6Var4.a.r(fd6Var);
        }
        x0();
    }

    public final void C0(xvb xvbVar, a27 a27Var, xvb xvbVar2, a27 a27Var2, long j, boolean z) {
        boolean t0 = t0(xvbVar, a27Var);
        Object obj = a27Var.a;
        if (!t0) {
            yi8 yi8Var = a27Var.c() ? yi8.d : this.Y.o;
            rc3 rc3Var = this.y;
            if (rc3Var.f().equals(yi8Var)) {
                return;
            }
            this.h.g(16);
            rc3Var.c(yi8Var);
            w(this.Y.o, yi8Var.a, false, false);
            return;
        }
        uvb uvbVar = this.w;
        int i = xvbVar.g(obj, uvbVar).c;
        wvb wvbVar = this.s;
        xvbVar.n(i, wvbVar);
        fv6 fv6Var = wvbVar.i;
        String str = egc.a;
        oc3 oc3Var = this.J;
        oc3Var.getClass();
        oc3Var.c = egc.T(fv6Var.a);
        oc3Var.f = egc.T(fv6Var.b);
        oc3Var.g = egc.T(fv6Var.c);
        float f = fv6Var.d;
        if (f == -3.4028235E38f) {
            f = 0.97f;
        }
        oc3Var.j = f;
        float f2 = fv6Var.e;
        if (f2 == -3.4028235E38f) {
            f2 = 1.03f;
        }
        oc3Var.i = f2;
        if (f == 1.0f && f2 == 1.0f) {
            oc3Var.c = -9223372036854775807L;
        }
        oc3Var.a();
        if (j != -9223372036854775807L) {
            oc3Var.d = l(xvbVar, obj, j);
            oc3Var.a();
            return;
        }
        if (!Objects.equals(!xvbVar2.p() ? xvbVar2.m(xvbVar2.g(a27Var2.a, uvbVar).c, wvbVar, 0L).a : null, wvbVar.a) || z) {
            oc3Var.d = -9223372036854775807L;
            oc3Var.a();
        }
    }

    public final void D() {
        hw6 hw6Var = this.H;
        hw6Var.p();
        fw6 fw6Var = hw6Var.m;
        if (fw6Var != null) {
            rn6 rn6Var = fw6Var.a;
            if ((!fw6Var.d || fw6Var.e) && !rn6Var.e()) {
                xvb xvbVar = this.Y.a;
                if (fw6Var.e) {
                    rn6Var.s();
                }
                Iterator it = this.f.o.values().iterator();
                while (it.hasNext()) {
                    if (((pc3) it.next()).b) {
                        return;
                    }
                }
                if (!fw6Var.d) {
                    long j = fw6Var.g.b;
                    fw6Var.d = true;
                    rn6Var.p(this, j);
                    return;
                }
                ed6 ed6Var = new ed6();
                ed6Var.a = this.n0 - fw6Var.p;
                float f = this.y.f().a;
                u0f.f(f > 0.0f || f == -3.4028235E38f);
                ed6Var.b = f;
                long j2 = this.e0;
                u0f.f(j2 >= 0 || j2 == -9223372036854775807L);
                ed6Var.c = j2;
                fd6 fd6Var = new fd6(ed6Var);
                u0f.p(fw6Var.m == null);
                rn6Var.r(fd6Var);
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
        k74 k74Var = this.Z;
        xi8 xi8Var = this.Y;
        boolean z = k74Var.a | (k74Var.b != xi8Var);
        k74Var.a = z;
        k74Var.b = xi8Var;
        if (z) {
            if (!xi8Var.a.p()) {
                xi8 xi8Var2 = this.Y;
                boolean z2 = xi8Var2.a.b(xi8Var2.b.a) != -1;
                Locale locale = Locale.US;
                xi8 xi8Var3 = this.Y;
                u0f.o(String.format(locale, "periodUid %s not found in timeline %s with size %d triggered by msg %d", xi8Var3.b.a, xi8Var3.a.getClass().getName(), Integer.valueOf(this.Y.a.o()), Integer.valueOf(i)), z2);
            }
            k74 k74Var2 = this.Z;
            d74 d74Var = this.G.b;
            d74Var.j.e(new hy3(d74Var, k74Var2, (byte) 9));
            this.Z = new k74(this.Y);
        }
    }

    public final void F(int i) {
        ge9 ge9Var = this.a[i];
        try {
            fw6 fw6Var = this.H.i;
            fw6Var.getClass();
            vg0 d = ge9Var.d(fw6Var);
            d.getClass();
            rw9 rw9Var = d.r;
            rw9Var.getClass();
            rw9Var.g();
        } catch (IOException | RuntimeException e) {
            byte b = ge9Var.a.b;
            if (b != 3 && b != 5) {
                throw e;
            }
            b6c b6cVar = this.H.i.o;
            xjd.d("ExoPlayerImplInternal", "Disabling track due to error: ".concat(np4.c(((p74[]) b6cVar.d)[i].n())), e);
            b6c b6cVar2 = new b6c((fe9[]) ((fe9[]) b6cVar.c).clone(), (p74[]) ((p74[]) b6cVar.d).clone(), (d6c) b6cVar.e, (sv4) b6cVar.f);
            ((fe9[]) b6cVar2.c)[i] = null;
            ((p74[]) b6cVar2.d)[i] = null;
            g(i);
            fw6 fw6Var2 = this.H.i;
            fw6Var2.a(b6cVar2, this.Y.s, false, new boolean[fw6Var2.j.length]);
        }
    }

    public final void G(int i, boolean z) {
        boolean[] zArr = this.c;
        if (zArr[i] != z) {
            zArr[i] = z;
            this.O.e(new e74((Object) this, i, z, (byte) 0));
        }
    }

    public final void H() {
        u(this.I.b(), true);
    }

    public final void I(j74 j74Var) {
        xvb b;
        this.Z.a(1);
        int i = j74Var.a;
        int i2 = j74Var.b;
        int i3 = j74Var.c;
        ioa ioaVar = j74Var.d;
        n27 n27Var = this.I;
        ArrayList arrayList = n27Var.c;
        u0f.f(i >= 0 && i <= i2 && i2 <= arrayList.size() && i3 >= 0);
        n27Var.k = ioaVar;
        if (i == i2 || i == i3) {
            b = n27Var.b();
        } else {
            int min = Math.min(i, i3);
            int max = Math.max(((i2 - i) + i3) - 1, i2 - 1);
            int i4 = ((m27) arrayList.get(min)).d;
            egc.S(i, i2, i3, arrayList);
            while (min <= max) {
                m27 m27Var = (m27) arrayList.get(min);
                m27Var.d = i4;
                i4 += m27Var.a.o.e.o();
                min++;
            }
            b = n27Var.b();
        }
        u(b, false);
    }

    public final void J() {
        this.Z.a(1);
        O(false, false, false, true);
        qc3 qc3Var = this.f;
        ConcurrentHashMap concurrentHashMap = qc3Var.o;
        long id = Thread.currentThread().getId();
        long j = qc3Var.p;
        u0f.o("Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper).", j == -1 || j == id);
        qc3Var.p = id;
        sj8 sj8Var = this.L;
        pc3 pc3Var = (pc3) concurrentHashMap.get(sj8Var);
        if (pc3Var == null) {
            pc3 pc3Var2 = new pc3();
            pc3Var2.a = 1;
            concurrentHashMap.put(sj8Var, pc3Var2);
        } else {
            pc3Var.a++;
        }
        pc3 pc3Var3 = (pc3) concurrentHashMap.get(sj8Var);
        pc3Var3.getClass();
        Integer num = (Integer) qc3Var.n.get(sj8Var.a);
        int intValue = (num == null || num.intValue() == -1) ? -1 : num.intValue();
        if (intValue == -1) {
            intValue = 13107200;
        }
        pc3Var3.c = intValue;
        pc3Var3.b = false;
        o0(this.Y.a.p() ? 4 : 2);
        xi8 xi8Var = this.Y;
        boolean z = xi8Var.l;
        A0(this.Q.c(xi8Var.e, z), xi8Var.n, xi8Var.m, z);
        n27 n27Var = this.I;
        ArrayList arrayList = n27Var.c;
        u0f.p(!n27Var.l);
        for (int i = 0; i < arrayList.size(); i++) {
            m27 m27Var = (m27) arrayList.get(i);
            n27Var.e(m27Var);
            n27Var.h.add(m27Var);
        }
        n27Var.l = true;
        this.h.h(2);
    }

    public final void K(yr2 yr2Var) {
        hsa hsaVar;
        try {
            O(true, false, true, false);
            L();
            qc3 qc3Var = this.f;
            sj8 sj8Var = this.L;
            ConcurrentHashMap concurrentHashMap = qc3Var.o;
            pc3 pc3Var = (pc3) concurrentHashMap.get(sj8Var);
            if (pc3Var != null) {
                int i = pc3Var.a - 1;
                pc3Var.a = i;
                if (i == 0) {
                    concurrentHashMap.remove(sj8Var);
                    qc3Var.d();
                }
            }
            if (qc3Var.o.isEmpty()) {
                qc3Var.p = -1L;
            }
            c00 c00Var = this.Q;
            c00Var.c = null;
            c00Var.a();
            c00Var.b(0);
            xd3 xd3Var = this.d;
            if (xd3Var.h != null) {
                u0f.o("DefaultTrackSelector is accessed on the wrong thread.", Thread.currentThread().equals(xd3Var.h));
            }
            if (Build.VERSION.SDK_INT >= 32 && (hsaVar = xd3Var.i) != null) {
                hsaVar.e();
                xd3Var.i = null;
            }
            xd3Var.a = null;
            xd3Var.b = null;
            o0(1);
        } finally {
            this.h.f();
            this.n.r();
            yr2Var.e();
        }
    }

    public final void L() {
        for (int i = 0; i < this.a.length; i++) {
            vg0 vg0Var = this.b[i];
            synchronized (vg0Var.a) {
                vg0Var.J = null;
            }
            ge9 ge9Var = this.a[i];
            vg0 vg0Var2 = ge9Var.a;
            u0f.p(vg0Var2.n == 0);
            vg0Var2.t();
            ge9Var.e = false;
            vg0 vg0Var3 = ge9Var.c;
            if (vg0Var3 != null) {
                u0f.p(vg0Var3.n == 0);
                vg0Var3.t();
                ge9Var.f = false;
            }
        }
    }

    public final void M(int i, int i2, ioa ioaVar) {
        this.Z.a(1);
        n27 n27Var = this.I;
        n27Var.getClass();
        u0f.f(i >= 0 && i <= i2 && i2 <= n27Var.c.size());
        n27Var.k = ioaVar;
        n27Var.f(i, i2);
        u(n27Var.b(), false);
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
        hw6 hw6Var = this.H;
        fw6 fw6Var = hw6Var.i;
        fw6 f2 = hw6Var.f();
        b6c b6cVar = null;
        fw6 fw6Var2 = fw6Var;
        boolean z2 = true;
        while (fw6Var2 != null && fw6Var2.e) {
            xi8 xi8Var = this.Y;
            b6c j = fw6Var2.j(f, xi8Var.a, xi8Var.l);
            b6c b6cVar2 = fw6Var2 == this.H.i ? j : b6cVar;
            b6c b6cVar3 = fw6Var2.o;
            p74[] p74VarArr = (p74[]) j.d;
            boolean z3 = false;
            if (((p74[]) b6cVar3.d).length == p74VarArr.length) {
                int i3 = 0;
                while (i3 < p74VarArr.length) {
                    if (j.p(b6cVar3, i3)) {
                        i3++;
                        b6cVar2 = b6cVar2;
                        j = j;
                    }
                }
                b6c b6cVar4 = b6cVar2;
                if (fw6Var2 == f2) {
                    z2 = false;
                }
                fw6Var2 = fw6Var2.m;
                b6cVar = b6cVar4;
            }
            hw6 hw6Var2 = this.H;
            if (z2) {
                fw6 fw6Var3 = hw6Var2.i;
                boolean z4 = (hw6Var2.s(fw6Var3) & 1) != 0;
                boolean[] zArr = new boolean[this.a.length];
                b6cVar2.getClass();
                long a = fw6Var3.a(b6cVar2, this.Y.s, z4, zArr);
                xi8 xi8Var2 = this.Y;
                if (xi8Var2.e == 4 || a == xi8Var2.s) {
                    z = false;
                } else {
                    z = false;
                    z3 = true;
                }
                xi8 xi8Var3 = this.Y;
                boolean z5 = z;
                i = 4;
                this.Y = x(xi8Var3.b, a, xi8Var3.c, xi8Var3.d, z3, 5);
                if (z3) {
                    Q(a, true);
                }
                f();
                boolean[] zArr2 = new boolean[this.a.length];
                int i4 = z5;
                while (true) {
                    ge9[] ge9VarArr = this.a;
                    if (i4 >= ge9VarArr.length) {
                        break;
                    }
                    int c = ge9VarArr[i4].c();
                    zArr2[i4] = this.a[i4].j();
                    ge9 ge9Var = this.a[i4];
                    rw9 rw9Var = fw6Var3.c[i4];
                    rc3 rc3Var = this.y;
                    long j2 = this.n0;
                    boolean z6 = zArr[i4];
                    vg0 vg0Var = ge9Var.a;
                    if (ge9.k(vg0Var)) {
                        if (rw9Var != vg0Var.r) {
                            ge9Var.a(vg0Var, rc3Var);
                        } else if (z6) {
                            vg0Var.D(j2, z5, true);
                        }
                    }
                    vg0 vg0Var2 = ge9Var.c;
                    if (vg0Var2 != null && ge9.k(vg0Var2)) {
                        if (rw9Var != vg0Var2.r) {
                            ge9Var.a(vg0Var2, rc3Var);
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
                a0(fw6Var3);
            } else {
                i = 4;
                hw6Var2.s(fw6Var2);
                if (fw6Var2.e) {
                    long max = Math.max(fw6Var2.g.b, this.n0 - fw6Var2.p);
                    if (this.P) {
                        int i5 = 0;
                        while (true) {
                            ge9[] ge9VarArr2 = this.a;
                            if (i5 < ge9VarArr2.length) {
                                if (this.H.k[i5] == fw6Var2 && ge9VarArr2[i5].h(fw6Var2)) {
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
                    fw6Var2.a(j, max, false, new boolean[fw6Var2.j.length]);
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
        xvb xvbVar;
        xvb xvbVar2;
        a27 a27Var;
        s5c s5cVar;
        b6c b6cVar;
        List list;
        this.h.g(2);
        this.V = false;
        if (this.W != null) {
            this.Z.a(1);
            this.W = null;
        }
        this.r0 = null;
        D0(false, true);
        rc3 rc3Var = this.y;
        rc3Var.b = false;
        jf2 jf2Var = (jf2) rc3Var.c;
        if (jf2Var.c) {
            jf2Var.a(jf2Var.g());
            jf2Var.c = false;
        }
        this.n0 = 1000000000000L;
        for (int i = 0; i < this.a.length; i++) {
            try {
                g(i);
            } catch (RuntimeException | p64 e) {
                xjd.d("ExoPlayerImplInternal", "Disable failed.", e);
            }
        }
        this.u0 = -9223372036854775807L;
        if (z) {
            for (ge9 ge9Var : this.a) {
                try {
                    ge9Var.n();
                } catch (RuntimeException e2) {
                    xjd.d("ExoPlayerImplInternal", "Reset failed.", e2);
                }
            }
        }
        this.l0 = 0;
        xi8 xi8Var = this.Y;
        a27 a27Var2 = xi8Var.b;
        long j4 = xi8Var.s;
        if (!this.Y.b.c()) {
            xi8 xi8Var2 = this.Y;
            uvb uvbVar = this.w;
            a27 a27Var3 = xi8Var2.b;
            xvb xvbVar3 = xi8Var2.a;
            if (!xvbVar3.p() && !xvbVar3.g(a27Var3.a, uvbVar).f) {
                j = this.Y.s;
                if (z2) {
                    j2 = j4;
                    j3 = j;
                    z5 = false;
                } else {
                    this.m0 = null;
                    Pair m = m(this.Y.a);
                    a27Var2 = (a27) m.first;
                    long longValue = ((Long) m.second).longValue();
                    z5 = a27Var2.equals(this.Y.b) ? false : true;
                    j2 = longValue;
                    j3 = -9223372036854775807L;
                }
                this.H.b();
                this.f0 = false;
                xvbVar = this.Y.a;
                if (z3 || !(xvbVar instanceof bk8)) {
                    xvbVar2 = xvbVar;
                } else {
                    bk8 bk8Var = (bk8) xvbVar;
                    ioa ioaVar = this.I.k;
                    xvb[] xvbVarArr = bk8Var.k;
                    xvb[] xvbVarArr2 = new xvb[xvbVarArr.length];
                    for (int i2 = 0; i2 < xvbVarArr.length; i2++) {
                        xvbVarArr2[i2] = new ak8(xvbVarArr[i2]);
                    }
                    xvbVar2 = new bk8(xvbVarArr2, bk8Var.l, ioaVar);
                    if (a27Var2.b != -1) {
                        xvbVar2.g(a27Var2.a, this.w);
                        int i3 = this.w.c;
                        wvb wvbVar = this.s;
                        xvbVar2.m(i3, wvbVar, 0L);
                        if (wvbVar.a()) {
                            a27Var = new a27(a27Var2.d, a27Var2.a);
                            xi8 xi8Var3 = this.Y;
                            int i4 = xi8Var3.e;
                            p64 p64Var = z4 ? null : xi8Var3.f;
                            if (z5) {
                                s5cVar = s5c.d;
                                b6cVar = this.e;
                                qq5 qq5Var = sq5.b;
                                list = yc9.e;
                            } else {
                                s5cVar = xi8Var3.h;
                                b6cVar = xi8Var3.i;
                                list = xi8Var3.j;
                            }
                            this.Y = new xi8(xvbVar2, a27Var, j3, j2, i4, p64Var, false, s5cVar, b6cVar, list, a27Var, xi8Var3.l, xi8Var3.m, xi8Var3.n, xi8Var3.o, j2, 0L, j2, 0L, false);
                            if (z3) {
                                hw6 hw6Var = this.H;
                                if (!hw6Var.q.isEmpty()) {
                                    ArrayList arrayList = new ArrayList();
                                    for (int i5 = 0; i5 < hw6Var.q.size(); i5++) {
                                        ((fw6) hw6Var.q.get(i5)).i();
                                    }
                                    hw6Var.q = arrayList;
                                    hw6Var.m = null;
                                    hw6Var.p();
                                }
                                n27 n27Var = this.I;
                                HashMap hashMap = n27Var.g;
                                for (l27 l27Var : hashMap.values()) {
                                    try {
                                        l27Var.a.p(l27Var.b);
                                    } catch (RuntimeException e3) {
                                        xjd.d("MediaSourceList", "Failed to release child source.", e3);
                                    }
                                    rg0 rg0Var = l27Var.a;
                                    k27 k27Var = l27Var.c;
                                    rg0Var.s(k27Var);
                                    l27Var.a.r(k27Var);
                                }
                                hashMap.clear();
                                n27Var.h.clear();
                                n27Var.l = false;
                                return;
                            }
                            return;
                        }
                    }
                }
                a27Var = a27Var2;
                xi8 xi8Var32 = this.Y;
                int i42 = xi8Var32.e;
                if (z4) {
                }
                if (z5) {
                }
                this.Y = new xi8(xvbVar2, a27Var, j3, j2, i42, p64Var, false, s5cVar, b6cVar, list, a27Var, xi8Var32.l, xi8Var32.m, xi8Var32.n, xi8Var32.o, j2, 0L, j2, 0L, false);
                if (z3) {
                }
            }
        }
        j = this.Y.c;
        if (z2) {
        }
        this.H.b();
        this.f0 = false;
        xvbVar = this.Y.a;
        if (z3) {
        }
        xvbVar2 = xvbVar;
        a27Var = a27Var2;
        xi8 xi8Var322 = this.Y;
        int i422 = xi8Var322.e;
        if (z4) {
        }
        if (z5) {
        }
        this.Y = new xi8(xvbVar2, a27Var, j3, j2, i422, p64Var, false, s5cVar, b6cVar, list, a27Var, xi8Var322.l, xi8Var322.m, xi8Var322.n, xi8Var322.o, j2, 0L, j2, 0L, false);
        if (z3) {
        }
    }

    public final void P() {
        fw6 fw6Var = this.H.i;
        this.c0 = fw6Var != null && fw6Var.g.h && this.b0;
    }

    public final void Q(long j, boolean z) {
        fw6 fw6Var = this.H.i;
        long j2 = j + (fw6Var == null ? 1000000000000L : fw6Var.p);
        this.n0 = j2;
        ((jf2) this.y.c).a(j2);
        for (ge9 ge9Var : this.a) {
            long j3 = this.n0;
            vg0 d = ge9Var.d(fw6Var);
            if (d != null) {
                d.D(j3, false, z);
            }
        }
        for (fw6 fw6Var2 = r0.i; fw6Var2 != null; fw6Var2 = fw6Var2.m) {
            for (p74 p74Var : (p74[]) fw6Var2.o.d) {
                if (p74Var != null) {
                    p74Var.s();
                }
            }
        }
    }

    public final void R(xvb xvbVar, xvb xvbVar2) {
        if (xvbVar.p() && xvbVar2.p()) {
            return;
        }
        ArrayList arrayList = this.E;
        int size = arrayList.size() - 1;
        if (size < 0) {
            Collections.sort(arrayList);
        } else {
            ls2.t(arrayList.get(size));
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
        for (ge9 ge9Var : this.a) {
            long j3 = this.n0;
            long j4 = this.o0;
            vg0 vg0Var = ge9Var.c;
            vg0 vg0Var2 = ge9Var.a;
            long j5 = ge9.k(vg0Var2) ? vg0Var2.j(j3, j4) : Long.MAX_VALUE;
            if (vg0Var != null && vg0Var.n != 0) {
                j5 = Math.min(j5, vg0Var.j(j3, j4));
            }
            r2 = Math.min(r2, egc.i0(j5));
        }
        if (this.Y.m()) {
            fw6 fw6Var = this.H.i;
            if ((fw6Var != null ? fw6Var.m : null) != null) {
                if ((egc.T(r2) * this.Y.o.a) + this.n0 >= r1.e()) {
                    r2 = Math.min(r2, j2);
                }
            }
        }
        this.h.a.sendEmptyMessageAtTime(2, j + r2);
    }

    public final void V(boolean z) {
        a27 a27Var = this.H.i.g.a;
        long X = X(a27Var, this.Y.s, true, false);
        if (X != this.Y.s) {
            xi8 xi8Var = this.Y;
            this.Y = x(a27Var, X, xi8Var.c, xi8Var.d, z, 5);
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
    public final void W(m74 m74Var) {
        a27 u;
        boolean z;
        long j;
        long j2;
        boolean z2;
        a27 a27Var;
        long j3;
        long j4;
        long j5;
        long j6;
        xi8 xi8Var;
        int i;
        long j7;
        int i2;
        long j8;
        a27 a27Var2;
        long j9;
        long X;
        xi8 xi8Var2;
        a27 a27Var3;
        xvb xvbVar;
        long j10;
        n74 n74Var = this;
        if (n74Var.V) {
            if (n74Var.W != null) {
                n74Var.X++;
                n74Var.Z.a(1);
            }
            n74Var.W = m74Var;
            return;
        }
        n74Var.Z.a(1);
        Pair S = S(n74Var.Y.a, m74Var, true, n74Var.g0, n74Var.h0, n74Var.s, n74Var.w);
        if (S == null) {
            Pair m = n74Var.m(n74Var.Y.a);
            u = (a27) m.first;
            j2 = ((Long) m.second).longValue();
            z = !n74Var.Y.a.p();
            j = -9223372036854775807L;
        } else {
            Object obj = S.first;
            long longValue = ((Long) S.second).longValue();
            long j11 = m74Var.c == -9223372036854775807L ? -9223372036854775807L : longValue;
            hw6 hw6Var = n74Var.H;
            xi8 xi8Var3 = n74Var.Y;
            u = hw6Var.u(xi8Var3, xi8Var3.a, obj, longValue, true, false);
            if (u.c()) {
                n74Var.Y.a.g(u.a, n74Var.w);
                if (n74Var.w.e(u.b) == u.c) {
                    n74Var.w.getClass();
                    ea eaVar = ea.c;
                }
                n74Var.w.getClass();
                ea.c.a(u.b).getClass();
                z = true;
                j = Math.max(j11, 0L);
                j2 = 0;
            } else {
                z = m74Var.c == -9223372036854775807L;
                j = j11;
                j2 = longValue;
            }
        }
        try {
            try {
                if (n74Var.Y.a.p()) {
                    n74Var.m0 = m74Var;
                } else {
                    xi8 xi8Var4 = n74Var.Y;
                    if (S == null) {
                        if (xi8Var4.e != 1) {
                            n74Var.o0(4);
                        }
                        n74Var.O(false, true, false, true);
                    } else {
                        try {
                            if (u.equals(xi8Var4.b)) {
                                try {
                                    fw6 fw6Var = n74Var.H.i;
                                    if (fw6Var == null || !fw6Var.e || j2 == 0) {
                                        j6 = j2;
                                    } else {
                                        rn6 rn6Var = fw6Var.a;
                                        long j12 = n74Var.s.l;
                                        if (n74Var.U && j12 != -9223372036854775807L) {
                                            n74Var.T.getClass();
                                        }
                                        j6 = rn6Var.i(j2, n74Var.S);
                                    }
                                    if (egc.i0(j6) == egc.i0(n74Var.Y.s) && ((i = (xi8Var = n74Var.Y).e) == 2 || i == 3)) {
                                        j7 = xi8Var.s;
                                        i2 = 2;
                                        j8 = j7;
                                        z2 = z;
                                        a27Var2 = u;
                                        j9 = j;
                                        n74Var.Y = n74Var.x(a27Var2, j7, j9, j8, z2, i2);
                                    }
                                    z2 = z;
                                    a27Var = u;
                                    j5 = j;
                                } catch (Throwable th) {
                                    th = th;
                                    z2 = z;
                                    a27Var = u;
                                    j5 = j;
                                    j3 = j5;
                                    j4 = j2;
                                    n74Var.Y = n74Var.x(a27Var, j4, j3, j4, z2, 2);
                                    throw th;
                                }
                            } else {
                                z2 = z;
                                a27Var = u;
                                j5 = j;
                                j6 = j2;
                            }
                            n74Var.C0(xvbVar, a27Var3, xvbVar, xi8Var2.b, j10, true);
                            a27Var2 = a27Var3;
                            j9 = j10;
                            j7 = X;
                            i2 = 2;
                            j8 = j7;
                            n74Var = this;
                            n74Var.Y = n74Var.x(a27Var2, j7, j9, j8, z2, i2);
                        } catch (Throwable th2) {
                            th = th2;
                            a27Var = a27Var3;
                            j3 = j10;
                            j4 = X;
                            n74Var.Y = n74Var.x(a27Var, j4, j3, j4, z2, 2);
                            throw th;
                        }
                        X = n74Var.X(a27Var, j6, n74Var.z(), n74Var.Y.e == 4);
                        z2 |= j2 != X;
                        xi8Var2 = n74Var.Y;
                        a27Var3 = a27Var;
                        xvbVar = xi8Var2.a;
                        j10 = j5;
                    }
                }
                z2 = z;
                a27Var2 = u;
                j7 = j2;
                j9 = j;
                i2 = 2;
                j8 = j7;
                n74Var = this;
                n74Var.Y = n74Var.x(a27Var2, j7, j9, j8, z2, i2);
            } catch (Throwable th3) {
                th = th3;
                z2 = z;
                a27Var = u;
                j4 = j2;
                j3 = j;
            }
        } catch (Throwable th4) {
            th = th4;
            z2 = z;
            a27Var = u;
            j3 = j;
        }
    }

    public final long X(a27 a27Var, long j, boolean z, boolean z2) {
        hw6 hw6Var;
        byte b;
        w0();
        boolean z3 = true;
        D0(false, true);
        if (z2 || this.Y.e == 3) {
            o0(2);
        }
        fw6 fw6Var = this.H.i;
        fw6 fw6Var2 = fw6Var;
        while (fw6Var2 != null && !a27Var.equals(fw6Var2.g.a)) {
            fw6Var2 = fw6Var2.m;
        }
        if (z || fw6Var != fw6Var2 || (fw6Var2 != null && fw6Var2.p + j < 0)) {
            for (int i = 0; i < this.a.length; i++) {
                g(i);
            }
            this.u0 = -9223372036854775807L;
            if (fw6Var2 != null) {
                while (true) {
                    hw6Var = this.H;
                    if (hw6Var.i == fw6Var2) {
                        break;
                    }
                    hw6Var.a();
                }
                hw6Var.s(fw6Var2);
                fw6Var2.p = 1000000000000L;
                u0f.p(!z());
                k(this.H.d().e(), new boolean[this.a.length]);
                a0(fw6Var2);
            }
        }
        f();
        if (this.U) {
            for (ge9 ge9Var : this.a) {
                if (ge9Var.j() && ((b = ge9Var.a.b) == 2 || b == 4)) {
                    this.V = true;
                    break;
                }
            }
        }
        hw6 hw6Var2 = this.H;
        if (fw6Var2 != null) {
            hw6Var2.s(fw6Var2);
            if (!fw6Var2.e) {
                fw6Var2.g = fw6Var2.g.b(j, -9223372036854775807L);
            } else if (fw6Var2.f) {
                if (this.U) {
                    this.T.getClass();
                    if (!this.Y.a.p() && fw6Var2.g.a.equals(this.Y.b)) {
                        long j2 = fw6Var2.p + j;
                        boolean z4 = true;
                        for (ge9 ge9Var2 : this.a) {
                            if (ge9Var2.j()) {
                                vg0 d = ge9Var2.d(fw6Var2);
                                z4 &= d != null && d.I(j2);
                            }
                        }
                        if (z4) {
                            rn6 rn6Var = fw6Var2.a;
                            long j3 = this.Y.s;
                            s2a s2aVar = s2a.e;
                            if (rn6Var.i(j3, s2aVar) == fw6Var2.a.i(j, s2aVar)) {
                                z3 = false;
                            }
                        }
                    }
                }
                j = fw6Var2.a.l(j);
                fw6Var2.a.m(j - this.x);
            }
            Q(j, z3);
            C();
        } else {
            hw6Var2.b();
            Q(j, true);
        }
        t(false);
        this.h.h(2);
        return j;
    }

    public final void Y(wj8 wj8Var) {
        wj8Var.getClass();
        ukb ukbVar = this.h;
        if (wj8Var.e != this.r) {
            ukbVar.c(15, wj8Var).b();
            return;
        }
        synchronized (wj8Var) {
        }
        try {
            wj8Var.a.d(wj8Var.c, wj8Var.d);
            wj8Var.a(true);
            int i = this.Y.e;
            if (i == 3 || i == 2) {
                ukbVar.h(2);
            }
        } catch (Throwable th) {
            wj8Var.a(true);
            throw th;
        }
    }

    public final void Z(wj8 wj8Var) {
        Looper looper = wj8Var.e;
        if (looper.getThread().isAlive()) {
            this.F.a(looper, null).e(new xw3(this, wj8Var));
        } else {
            xjd.f("TAG", "Trying to send message on a dead thread.");
            wj8Var.a(false);
        }
    }

    @Override // dw6
    public final void a(ew6 ew6Var) {
        this.h.c(8, ew6Var).b();
    }

    public final void a0(fw6 fw6Var) {
        for (int i = 0; i < this.a.length; i++) {
            fw6Var.h[i] = true;
        }
    }

    @Override // ric
    public final void b(long j, long j2, np4 np4Var, MediaFormat mediaFormat) {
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
        hsa hsaVar;
        n74 n74Var;
        xd3 xd3Var = this.d;
        if (!xd3Var.j.equals(nzVar)) {
            xd3Var.j = nzVar;
            if (xd3Var.g.A0 && Build.VERSION.SDK_INT >= 32 && (hsaVar = xd3Var.i) != null && hsaVar.b && (n74Var = xd3Var.a) != null) {
                n74Var.h.c(10, null).b();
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
                        xjd.f("AudioFocusManager", "Specify a proper usage in the audio attributes for audio focus handling. Using AUDIOFOCUS_GAIN by default.");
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
                u0f.e("Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.", b != 1 || b == 0);
            }
            b = 0;
            c00Var.f = b;
            u0f.e("Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.", b != 1 || b == 0);
        }
        xi8 xi8Var = this.Y;
        boolean z2 = xi8Var.l;
        A0(c00Var.c(xi8Var.e, z2), xi8Var.n, xi8Var.m, z2);
    }

    public final void c(i74 i74Var, int i) {
        this.Z.a(1);
        n27 n27Var = this.I;
        if (i == -1) {
            i = n27Var.c.size();
        }
        u(n27Var.a(i, i74Var.a, i74Var.b), false);
    }

    public final void c0(int i) {
        for (ge9 ge9Var : this.a) {
            vg0 vg0Var = ge9Var.a;
            byte b = vg0Var.b;
            if (b == 1 || b == 2) {
                vg0Var.d(10, Integer.valueOf(i));
                vg0 vg0Var2 = ge9Var.c;
                if (vg0Var2 != null) {
                    vg0Var2.d(10, Integer.valueOf(i));
                }
            }
        }
    }

    public final void d() {
        for (ge9 ge9Var : this.a) {
            wy9 wy9Var = this.U ? this.T : null;
            ge9Var.a.d(18, wy9Var);
            vg0 vg0Var = ge9Var.c;
            if (vg0Var != null) {
                vg0Var.d(18, wy9Var);
            }
        }
    }

    public final void d0(boolean z, yr2 yr2Var) {
        if (this.i0 != z) {
            this.i0 = z;
            if (!z) {
                for (ge9 ge9Var : this.a) {
                    ge9Var.n();
                }
            }
        }
        if (yr2Var != null) {
            yr2Var.e();
        }
    }

    public final boolean e() {
        if (this.P) {
            for (ge9 ge9Var : this.a) {
                if (ge9Var.g()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void e0(g74 g74Var) {
        for (ge9 ge9Var : this.a) {
            vg0 vg0Var = ge9Var.a;
            if (vg0Var.b == 4) {
                vg0Var.d(23, g74Var);
                vg0 vg0Var2 = ge9Var.c;
                if (vg0Var2 != null) {
                    vg0Var2.d(23, g74Var);
                }
            }
        }
    }

    public final void f() {
        vg0 vg0Var;
        if (this.P && e()) {
            for (ge9 ge9Var : this.a) {
                int c = ge9Var.c();
                rc3 rc3Var = this.y;
                if (ge9Var.g()) {
                    byte b = ge9Var.d;
                    byte b2 = 1;
                    boolean z = b == 5 || b == 2;
                    if (b != 5 && b != 3) {
                        b2 = 0;
                    }
                    if (z) {
                        try {
                            vg0Var = ge9Var.a;
                        } catch (RuntimeException e) {
                            xjd.d("RendererHolder", "Disable prewarming failed.", e);
                        }
                    } else {
                        vg0Var = ge9Var.c;
                        vg0Var.getClass();
                    }
                    ge9Var.a(vg0Var, rc3Var);
                    try {
                        ge9Var.l(z);
                    } catch (RuntimeException e2) {
                        xjd.d("RendererHolder", "Reset prewarming failed.", e2);
                    }
                    ge9Var.d = b2;
                }
                this.l0 -= c - ge9Var.c();
            }
            this.u0 = -9223372036854775807L;
        }
    }

    public final void f0(i74 i74Var) {
        this.Z.a(1);
        int i = i74Var.c;
        ioa ioaVar = i74Var.b;
        ArrayList arrayList = i74Var.a;
        if (i != -1) {
            this.m0 = new m74(new bk8(arrayList, ioaVar), i74Var.c, i74Var.d);
        }
        n27 n27Var = this.I;
        ArrayList arrayList2 = n27Var.c;
        n27Var.f(0, arrayList2.size());
        u(n27Var.a(arrayList2.size(), arrayList, ioaVar), false);
    }

    public final void g(int i) {
        ge9[] ge9VarArr = this.a;
        int c = ge9VarArr[i].c();
        ge9 ge9Var = ge9VarArr[i];
        vg0 vg0Var = ge9Var.a;
        rc3 rc3Var = this.y;
        ge9Var.a(vg0Var, rc3Var);
        vg0 vg0Var2 = ge9Var.c;
        if (vg0Var2 != null) {
            byte b = ge9Var.d;
            boolean z = true;
            if (b != 5 && b != 1 && b != 3) {
                z = false;
            }
            ge9Var.a(vg0Var2, rc3Var);
            ge9Var.l(false);
            if (z) {
                vg0 vg0Var3 = ge9Var.a;
                vg0Var2.getClass();
                vg0Var2.d(17, vg0Var3);
            }
        }
        ge9Var.d = (byte) 0;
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

    @Override // aca
    public final void h(bca bcaVar) {
        this.h.c(9, (ew6) bcaVar).b();
    }

    public final void h0(yi8 yi8Var) {
        this.h.g(16);
        rc3 rc3Var = this.y;
        rc3Var.c(yi8Var);
        yi8 f = rc3Var.f();
        w(f, f.a, true, true);
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        ukb ukbVar;
        int i;
        fw6 fw6Var;
        a27 a27Var;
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
                    W((m74) message.obj);
                    break;
                case 4:
                    h0((yi8) message.obj);
                    break;
                case 5:
                    this.S = (s2a) message.obj;
                    break;
                case 6:
                    v0(false, true);
                    break;
                case 7:
                    K((yr2) message.obj);
                    return true;
                case 8:
                    v((ew6) message.obj);
                    break;
                case 9:
                    r((ew6) message.obj);
                    break;
                case 10:
                    this.d.i((a6c) message.obj);
                    N();
                    break;
                case 11:
                    j0(message.arg1);
                    break;
                case 12:
                    m0(message.arg1 != 0);
                    break;
                case 13:
                    d0(message.arg1 != 0, (yr2) message.obj);
                    break;
                case 14:
                    Y((wj8) message.obj);
                    break;
                case 15:
                    Z((wj8) message.obj);
                    break;
                case 16:
                    yi8 yi8Var = (yi8) message.obj;
                    w(yi8Var, yi8Var.a, true, false);
                    break;
                case 17:
                    f0((i74) message.obj);
                    break;
                case 18:
                    c((i74) message.obj, message.arg1);
                    break;
                case 19:
                    I((j74) message.obj);
                    break;
                case 20:
                    M(message.arg1, message.arg2, (ioa) message.obj);
                    break;
                case 21:
                    n0((ioa) message.obj);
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
                    i0((r64) message.obj);
                    break;
                case 29:
                    J();
                    break;
                case lq7.S /* 30 */:
                    Pair pair = (Pair) message.obj;
                    q0(pair.first, (yr2) pair.second);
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
                    p0((ric) message.obj);
                    break;
                case 36:
                    k0(((Boolean) message.obj).booleanValue());
                    break;
                case 37:
                    this.V = false;
                    m74 m74Var = this.W;
                    if (m74Var != null) {
                        W(m74Var);
                        this.W = null;
                        break;
                    }
                    break;
                case 38:
                    l0((wy9) message.obj);
                    break;
                case 39:
                    e0((g74) message.obj);
                    break;
                case 40:
                    c0(message.arg1);
                    break;
                default:
                    return false;
            }
        } catch (kh0 e) {
            s(e, 1002);
        } catch (l18 e2) {
            boolean z2 = e2.a;
            byte b = e2.b;
            if (b == 1) {
                i2 = z2 ? 3001 : 3003;
            } else {
                if (b == 4) {
                    i2 = z2 ? 3002 : 3004;
                }
                s(e2, r3);
            }
            r3 = i2;
            s(e2, r3);
        } catch (w73 e3) {
            s(e3, e3.a);
        } catch (IOException e4) {
            s(e4, 2000);
        } catch (RuntimeException e5) {
            p64 p64Var = new p64(2, e5, ((e5 instanceof IllegalStateException) || (e5 instanceof IllegalArgumentException)) ? 1004 : 1000);
            xjd.d("ExoPlayerImplInternal", "Playback error", p64Var);
            v0(true, false);
            this.Y = this.Y.f(p64Var);
        } catch (p64 e6) {
            e = e6;
            byte b2 = e.d;
            hw6 hw6Var = this.H;
            if (b2 == 1 && e.r == null) {
                ge9 ge9Var = this.a[e.f];
                fw6 fw6Var2 = hw6Var.i;
                while (true) {
                    if (fw6Var2 == null) {
                        fw6Var2 = hw6Var.d();
                        break;
                    }
                    if (ge9Var.i(fw6Var2)) {
                        break;
                    }
                    fw6Var2 = fw6Var2.m;
                }
                if (fw6Var2 != null) {
                    e = e.a(fw6Var2.g.a);
                }
            }
            int i4 = e.f;
            byte b3 = e.d;
            ukb ukbVar2 = this.h;
            if (b3 == 1 && (a27Var = e.r) != null && A(i4, a27Var)) {
                this.v0 = true;
                f();
                fw6 k = hw6Var.k(i4);
                fw6 fw6Var3 = hw6Var.i;
                if (fw6Var3 != k) {
                    while (fw6Var3 != null) {
                        fw6 fw6Var4 = fw6Var3.m;
                        if (fw6Var4 == k) {
                            break;
                        }
                        fw6Var3 = fw6Var4;
                    }
                }
                hw6Var.s(fw6Var3);
                if (this.Y.e != 4) {
                    C();
                    ukbVar2.h(2);
                }
            } else {
                p64 p64Var2 = this.r0;
                if (p64Var2 != null) {
                    p64Var2.addSuppressed(e);
                    e = this.r0;
                }
                if (e.d != 1 || hw6Var.i == hw6Var.f()) {
                    ukbVar = ukbVar2;
                } else {
                    fw6 fw6Var5 = hw6Var.i;
                    while (true) {
                        if (fw6Var5 == null) {
                            fw6Var5 = hw6Var.d();
                            break;
                        }
                        if (fw6Var5.g.a.equals(e.r)) {
                            break;
                        }
                        fw6Var5 = fw6Var5.m;
                    }
                    while (true) {
                        fw6Var = hw6Var.i;
                        if (fw6Var == fw6Var5) {
                            break;
                        }
                        hw6Var.a();
                    }
                    u0f.k(fw6Var);
                    E(message.what);
                    gw6 gw6Var = fw6Var.g;
                    a27 a27Var2 = gw6Var.a;
                    long j = gw6Var.b;
                    ukbVar = ukbVar2;
                    this.Y = x(a27Var2, j, gw6Var.d, j, true, 0);
                }
                if (e.s && (this.r0 == null || (i = e.a) == 5004 || i == 5003)) {
                    xjd.g("ExoPlayerImplInternal", "Recoverable renderer error", e);
                    if (this.r0 == null) {
                        this.r0 = e;
                    }
                    tkb c = ukbVar.c(25, e);
                    Handler handler = ukbVar.a;
                    Message message2 = c.a;
                    message2.getClass();
                    handler.sendMessageAtFrontOfQueue(message2);
                    c.a();
                } else {
                    xjd.d("ExoPlayerImplInternal", "Playback error", e);
                    v0(true, false);
                    this.Y = this.Y.f(e);
                }
            }
        } catch (vr3 e7) {
            s(e7, e7.a);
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
        xi8 xi8Var;
        long j3;
        boolean z4;
        boolean z5;
        long j4;
        boolean z6;
        boolean z7;
        xi8 xi8Var2;
        int i2;
        byte b;
        long j5;
        gw6 e;
        fw6 fw6Var;
        long j6;
        int i3;
        fw6 d;
        fw6 d2;
        byte b2;
        ge9[] ge9VarArr;
        hw6 hw6Var;
        boolean z8;
        fw6 fw6Var2;
        fw6 fw6Var3;
        int i4;
        fw6 a;
        boolean z9;
        byte b3;
        int i5;
        int i6;
        int i7;
        boolean z10;
        fw6[] fw6VarArr;
        byte b4;
        fw6 fw6Var4;
        byte b5;
        byte b6;
        fw6 c;
        fw6 fw6Var5;
        boolean z11;
        b6c b6cVar;
        long j7;
        boolean z12;
        this.F.getClass();
        long uptimeMillis = SystemClock.uptimeMillis();
        this.h.g(2);
        xi8 xi8Var3 = this.Y;
        int i8 = xi8Var3.e;
        if (i8 == 1 || i8 == 4) {
            return;
        }
        int i9 = 0;
        if (xi8Var3.a.p() || !this.I.l) {
            j = uptimeMillis;
            i = 5;
        } else {
            this.H.r(this.n0);
            hw6 hw6Var2 = this.H;
            fw6 fw6Var6 = hw6Var2.l;
            if (fw6Var6 == null || (!fw6Var6.g.i && fw6Var6.g() && hw6Var2.l.g.e != -9223372036854775807L && hw6Var2.n < 100)) {
                hw6 hw6Var3 = this.H;
                long j8 = this.n0;
                xi8 xi8Var4 = this.Y;
                j5 = -9223372036854775807L;
                fw6 fw6Var7 = hw6Var3.l;
                if (fw6Var7 == null) {
                    j = uptimeMillis;
                    e = hw6Var3.h(xi8Var4.a, xi8Var4.b, xi8Var4.c, xi8Var4.s, -9223372036854775807L);
                } else {
                    j = uptimeMillis;
                    e = hw6Var3.e(xi8Var4.a, fw6Var7, j8);
                }
                if (e != null) {
                    hw6 hw6Var4 = this.H;
                    fw6 fw6Var8 = hw6Var4.l;
                    long j9 = fw6Var8 == null ? 1000000000000L : (fw6Var8.p + fw6Var8.g.e) - e.b;
                    int i10 = 0;
                    while (true) {
                        if (i10 >= hw6Var4.q.size()) {
                            fw6Var = null;
                            break;
                        }
                        gw6 gw6Var = ((fw6) hw6Var4.q.get(i10)).g;
                        long j10 = gw6Var.e;
                        long j11 = e.e;
                        if ((j10 == -9223372036854775807L || j10 == j11) && gw6Var.b == e.b && gw6Var.a.equals(e.a)) {
                            fw6Var = (fw6) hw6Var4.q.remove(i10);
                            break;
                        }
                        i10++;
                    }
                    if (fw6Var == null) {
                        n74 n74Var = (n74) hw6Var4.e.b;
                        vg0[] vg0VarArr = n74Var.b;
                        xd3 xd3Var = n74Var.d;
                        qc3 qc3Var = n74Var.f;
                        sj8 sj8Var = n74Var.L;
                        qc3Var.getClass();
                        wz6 wz6Var = new wz6(qc3Var, sj8Var);
                        n27 n27Var = n74Var.I;
                        b6c b6cVar2 = n74Var.e;
                        n74Var.t0.getClass();
                        fw6Var = new fw6(vg0VarArr, j9, xd3Var, wz6Var, n27Var, e, b6cVar2);
                    } else {
                        fw6Var.g = e;
                        fw6Var.p = j9;
                    }
                    fw6 fw6Var9 = hw6Var4.l;
                    if (fw6Var9 == null) {
                        hw6Var4.i = fw6Var;
                        Arrays.fill(hw6Var4.j, fw6Var);
                        Arrays.fill(hw6Var4.k, fw6Var);
                    } else if (fw6Var != fw6Var9.m) {
                        fw6Var9.b();
                        fw6Var9.m = fw6Var;
                        fw6Var9.c();
                    }
                    hw6Var4.o = null;
                    hw6Var4.l = fw6Var;
                    hw6Var4.n++;
                    hw6Var4.q();
                    if (!fw6Var.d) {
                        long j12 = e.b;
                        fw6Var.d = true;
                        fw6Var.a.p(this, j12);
                    } else if (fw6Var.e) {
                        this.h.c(8, fw6Var.a).b();
                    }
                    if (this.H.i == fw6Var) {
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
            hw6 hw6Var5 = this.H;
            long j13 = 10000000;
            if (!this.c0 && this.P && !this.v0 && !e() && (c = hw6Var5.c()) != null && c == hw6Var5.d() && (fw6Var5 = c.m) != null && (z11 = fw6Var5.e)) {
                u0f.p(z11);
                if (((long) ((fw6Var5.e() - this.n0) / this.y.f().a)) > 10000000) {
                    j6 = 10000000;
                    i3 = 0;
                } else {
                    int i11 = 0;
                    while (true) {
                        fw6[] fw6VarArr2 = hw6Var5.k;
                        if (i11 >= fw6VarArr2.length) {
                            break;
                        }
                        fw6 fw6Var10 = fw6VarArr2[i11];
                        fw6Var10.getClass();
                        fw6VarArr2[i11] = fw6Var10.m;
                        hw6Var5.q();
                        i11++;
                    }
                    ge9[] ge9VarArr2 = this.a;
                    i9 = 0;
                    fw6 c2 = hw6Var5.c();
                    if (c2 != null) {
                        b6c b6cVar3 = c2.o;
                        boolean z13 = false;
                        while (i9 < ge9VarArr2.length) {
                            if (b6cVar3.q(i9)) {
                                ge9 ge9Var = ge9VarArr2[i9];
                                if (ge9Var.c == null || ge9Var.g()) {
                                    b6cVar = b6cVar3;
                                    j7 = j13;
                                    z12 = false;
                                } else {
                                    ge9 ge9Var2 = ge9VarArr2[i9];
                                    u0f.p(!ge9Var2.g());
                                    if (ge9.k(ge9Var2.a)) {
                                        ge9Var2.d = (byte) 4;
                                    } else {
                                        vg0 vg0Var = ge9Var2.c;
                                        if (vg0Var != null && vg0Var.n != 0) {
                                            ge9Var2.d = (byte) 5;
                                        } else if (ge9Var2.d == 0) {
                                            ge9Var2.d = (byte) 2;
                                        } else {
                                            ge9Var2.d = (byte) 3;
                                        }
                                    }
                                    b6cVar = b6cVar3;
                                    j7 = j13;
                                    z12 = false;
                                    j(c2, i9, false, c2.e());
                                }
                            } else {
                                b6cVar = b6cVar3;
                                j7 = j13;
                                z12 = z13;
                            }
                            i9++;
                            z13 = z12;
                            b6cVar3 = b6cVar;
                            j13 = j7;
                        }
                        j6 = j13;
                        boolean z14 = z13;
                        i3 = z14;
                        if (e()) {
                            this.u0 = c2.a.o();
                            i3 = z14;
                            if (!c2.g()) {
                                hw6Var5.s(c2);
                                t(z14);
                                C();
                                i3 = z14;
                            }
                        }
                    }
                }
                boolean z15 = this.P;
                ge9[] ge9VarArr3 = this.a;
                hw6 hw6Var6 = this.H;
                d = hw6Var6.d();
                if (d != null) {
                    if (d.m != null && !this.c0) {
                        fw6 d3 = hw6Var6.d();
                        if (d3.e) {
                            ge9[] ge9VarArr4 = this.a;
                            int length = ge9VarArr4.length;
                            int i12 = i3;
                            while (true) {
                                if (i12 < length) {
                                    ge9 ge9Var3 = ge9VarArr4[i12];
                                    if (!ge9Var3.e(d3, ge9Var3.a) || !ge9Var3.e(d3, ge9Var3.c)) {
                                        break;
                                    } else {
                                        i12++;
                                    }
                                } else if (!e() || hw6Var6.c() != hw6Var6.d()) {
                                    fw6 fw6Var11 = d.m;
                                    if (fw6Var11.e || this.n0 >= fw6Var11.e()) {
                                        boolean z16 = d.m.e;
                                        if (z16) {
                                            u0f.p(z16);
                                        }
                                        b6c b6cVar4 = d.o;
                                        int i13 = i3;
                                        while (true) {
                                            fw6VarArr = hw6Var6.j;
                                            if (i13 >= fw6VarArr.length) {
                                                break;
                                            }
                                            fw6[] fw6VarArr3 = hw6Var6.k;
                                            fw6 fw6Var12 = fw6VarArr3[i13];
                                            fw6 fw6Var13 = fw6VarArr[i13];
                                            if (fw6Var12 == fw6Var13) {
                                                fw6Var13.getClass();
                                                fw6VarArr3[i13] = fw6Var13.m;
                                            }
                                            fw6 fw6Var14 = fw6VarArr[i13];
                                            fw6Var14.getClass();
                                            fw6VarArr[i13] = fw6Var14.m;
                                            hw6Var6.q();
                                            fw6VarArr[i13].getClass();
                                            i13++;
                                        }
                                        fw6 fw6Var15 = fw6VarArr[i3];
                                        fw6Var15.getClass();
                                        b6c b6cVar5 = fw6Var15.o;
                                        xvb xvbVar = this.Y.a;
                                        long j14 = j5;
                                        C0(xvbVar, fw6Var15.g.a, xvbVar, d.g.a, -9223372036854775807L, false);
                                        if (fw6Var15.e && ((z15 && this.u0 != j14) || fw6Var15.a.o() != j14)) {
                                            this.u0 = j14;
                                            boolean z17 = z15 && !this.v0;
                                            if (z17) {
                                                int i14 = 0;
                                                while (true) {
                                                    if (i14 >= ge9VarArr3.length) {
                                                        break;
                                                    }
                                                    boolean q = b6cVar5.q(i14);
                                                    p74[] p74VarArr = (p74[]) b6cVar5.d;
                                                    if (q && ge9VarArr3[i14].a.b != -2 && !oi7.a(p74VarArr[i14].n().t, p74VarArr[i14].n().l) && !ge9VarArr3[i14].g()) {
                                                        z17 = false;
                                                        break;
                                                    }
                                                    i14++;
                                                }
                                            }
                                            if (!z17) {
                                                long e2 = fw6Var15.e();
                                                int length2 = ge9VarArr3.length;
                                                int i15 = 0;
                                                while (i15 < length2) {
                                                    ge9 ge9Var4 = ge9VarArr3[i15];
                                                    vg0 vg0Var2 = ge9Var4.c;
                                                    vg0 vg0Var3 = ge9Var4.a;
                                                    if (ge9.k(vg0Var3) && (b6 = ge9Var4.d) != 5 && b6 != 2) {
                                                        ge9.o(vg0Var3, e2);
                                                    }
                                                    if (vg0Var2 == null || vg0Var2.n == 0 || (b5 = ge9Var4.d) == 4 || b5 == 3) {
                                                        fw6Var4 = fw6Var15;
                                                    } else {
                                                        fw6Var4 = fw6Var15;
                                                        ge9.o(vg0Var2, e2);
                                                    }
                                                    i15++;
                                                    fw6Var15 = fw6Var4;
                                                }
                                                fw6 fw6Var16 = fw6Var15;
                                                if (!fw6Var16.g()) {
                                                    hw6Var6.s(fw6Var16);
                                                    t(false);
                                                    C();
                                                }
                                            }
                                        }
                                        for (ge9 ge9Var5 : ge9VarArr3) {
                                            long e3 = fw6Var15.e();
                                            vg0 vg0Var4 = ge9Var5.a;
                                            int i16 = ge9Var5.b;
                                            boolean q2 = b6cVar4.q(i16);
                                            boolean q3 = b6cVar5.q(i16);
                                            vg0 vg0Var5 = ge9Var5.c;
                                            if (vg0Var5 == null || (b4 = ge9Var5.d) == 4 || b4 == 3 || (b4 == 0 && ge9.k(vg0Var4))) {
                                                vg0Var5 = vg0Var4;
                                            }
                                            if (q2 && !vg0Var5.E) {
                                                boolean z18 = vg0Var4.b == -2;
                                                fe9 fe9Var = ((fe9[]) b6cVar4.c)[i16];
                                                fe9 fe9Var2 = ((fe9[]) b6cVar5.c)[i16];
                                                if (!q3 || !Objects.equals(fe9Var2, fe9Var) || z18 || ge9Var5.g()) {
                                                    ge9.o(vg0Var5, e3);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else if (d.g.i || this.c0) {
                        for (ge9 ge9Var6 : ge9VarArr3) {
                            if (ge9Var6.i(d)) {
                                vg0 d4 = ge9Var6.d(d);
                                d4.getClass();
                                if (d4.m()) {
                                    long j15 = d.g.e;
                                    long j16 = (j15 == j5 || j15 == Long.MIN_VALUE) ? j5 : j15 + d.p;
                                    vg0 d5 = ge9Var6.d(d);
                                    d5.getClass();
                                    ge9.o(d5, j16);
                                }
                            }
                        }
                    }
                }
                hw6 hw6Var7 = this.H;
                d2 = hw6Var7.d();
                if (d2 != null && hw6Var7.i != d2) {
                    for (i7 = 0; i7 < this.a.length; i7++) {
                        if (!d2.h[i7]) {
                            fw6 d6 = hw6Var7.d();
                            b6c b6cVar6 = d6.o;
                            ge9[] ge9VarArr5 = this.a;
                            boolean z19 = true;
                            for (ge9 ge9Var7 : ge9VarArr5) {
                                int c3 = ge9Var7.c();
                                rc3 rc3Var = this.y;
                                int m = ge9Var7.m(ge9Var7.a, d6, b6cVar6, rc3Var);
                                int m2 = ge9Var7.m(ge9Var7.c, d6, b6cVar6, rc3Var);
                                if (m == 1) {
                                    m = m2;
                                }
                                if ((m & 2) != 0 && (z10 = this.k0) && z10) {
                                    this.k0 = false;
                                    if (this.Y.p) {
                                        this.h.h(2);
                                    }
                                }
                                this.l0 -= c3 - ge9Var7.c();
                                z19 &= (m & 1) != 0;
                            }
                            if (z19) {
                                for (int i17 = 0; i17 < ge9VarArr5.length; i17++) {
                                    if (b6cVar6.q(i17) && !ge9VarArr5[i17].i(d6)) {
                                        j(d6, i17, false, d6.e());
                                    }
                                }
                            }
                            b2 = 3;
                            if (z19) {
                                a0(hw6Var7.d());
                            }
                            ge9VarArr = this.a;
                            hw6Var = this.H;
                            z8 = false;
                            loop9: while (s0() && !this.c0 && (fw6Var2 = hw6Var.i) != null && (fw6Var3 = fw6Var2.m) != null && this.n0 >= fw6Var3.e()) {
                                for (i4 = 0; i4 < this.a.length; i4++) {
                                    if (!fw6Var3.h[i4]) {
                                        break loop9;
                                    }
                                }
                                if (z8) {
                                    E(-1);
                                }
                                this.v0 = false;
                                a = hw6Var.a();
                                a.getClass();
                                if (this.Y.b.a.equals(a.g.a.a)) {
                                    a27 a27Var = this.Y.b;
                                    if (a27Var.b == -1) {
                                        a27 a27Var2 = a.g.a;
                                        if (a27Var2.b == -1 && a27Var.e != a27Var2.e) {
                                            z9 = true;
                                            gw6 gw6Var2 = a.g;
                                            a27 a27Var3 = gw6Var2.a;
                                            boolean z20 = z9;
                                            long j17 = gw6Var2.b;
                                            b3 = b2;
                                            this.Y = x(a27Var3, j17, gw6Var2.d, j17, !z20, 0);
                                            P();
                                            B0();
                                            for (i5 = 0; i5 < ge9VarArr.length; i5++) {
                                                if ((!this.P ? false : this.a[i5].g()) && a == hw6Var.k[i5]) {
                                                    ge9 ge9Var8 = ge9VarArr[i5];
                                                    byte b7 = ge9Var8.d;
                                                    if (b7 == 4 || b7 == 5) {
                                                        boolean z21 = b7 == 5;
                                                        vg0 vg0Var6 = ge9Var8.a;
                                                        vg0 vg0Var7 = ge9Var8.c;
                                                        if (z21) {
                                                            vg0Var7.getClass();
                                                            vg0Var7.d(17, vg0Var6);
                                                        } else {
                                                            vg0Var7.getClass();
                                                            vg0Var6.d(17, vg0Var7);
                                                        }
                                                        ge9Var8.d = ge9Var8.d == 5 ? (byte) 0 : (byte) 1;
                                                    } else if (b7 == 2) {
                                                        ge9Var8.d = (byte) 0;
                                                    } else if (b7 == b3) {
                                                        ge9Var8.d = (byte) 1;
                                                    }
                                                }
                                            }
                                            if (this.Y.e == b3) {
                                                u0();
                                            }
                                            b6c b6cVar7 = hw6Var.i.o;
                                            for (i6 = 0; i6 < ge9VarArr.length; i6++) {
                                                if (b6cVar7.q(i6)) {
                                                    ge9 ge9Var9 = ge9VarArr[i6];
                                                    vg0 vg0Var8 = ge9Var9.c;
                                                    vg0 vg0Var9 = ge9Var9.a;
                                                    if (ge9.k(vg0Var9)) {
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
                                gw6 gw6Var22 = a.g;
                                a27 a27Var32 = gw6Var22.a;
                                boolean z202 = z9;
                                long j172 = gw6Var22.b;
                                b3 = b2;
                                this.Y = x(a27Var32, j172, gw6Var22.d, j172, !z202, 0);
                                P();
                                B0();
                                while (i5 < ge9VarArr.length) {
                                }
                                if (this.Y.e == b3) {
                                }
                                b6c b6cVar72 = hw6Var.i.o;
                                while (i6 < ge9VarArr.length) {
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
                ge9VarArr = this.a;
                hw6Var = this.H;
                z8 = false;
                loop9: while (s0()) {
                    while (i4 < this.a.length) {
                    }
                    if (z8) {
                    }
                    this.v0 = false;
                    a = hw6Var.a();
                    a.getClass();
                    if (this.Y.b.a.equals(a.g.a.a)) {
                    }
                    z9 = false;
                    gw6 gw6Var222 = a.g;
                    a27 a27Var322 = gw6Var222.a;
                    boolean z2022 = z9;
                    long j1722 = gw6Var222.b;
                    b3 = b2;
                    this.Y = x(a27Var322, j1722, gw6Var222.d, j1722, !z2022, 0);
                    P();
                    B0();
                    while (i5 < ge9VarArr.length) {
                    }
                    if (this.Y.e == b3) {
                    }
                    b6c b6cVar722 = hw6Var.i.o;
                    while (i6 < ge9VarArr.length) {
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
            ge9[] ge9VarArr32 = this.a;
            hw6 hw6Var62 = this.H;
            d = hw6Var62.d();
            if (d != null) {
            }
            hw6 hw6Var72 = this.H;
            d2 = hw6Var72.d();
            if (d2 != null) {
                while (i7 < this.a.length) {
                }
            }
            b2 = 3;
            ge9VarArr = this.a;
            hw6Var = this.H;
            z8 = false;
            loop9: while (s0()) {
            }
            i = 5;
            this.t0.getClass();
        }
        fw6 fw6Var17 = this.H.i;
        long j18 = j;
        if (fw6Var17 == null) {
            U(j18);
            return;
        }
        Trace.beginSection("doSomeWork");
        B0();
        if (fw6Var17.e) {
            this.F.getClass();
            this.o0 = egc.T(SystemClock.elapsedRealtime());
            fw6Var17.a.m(this.Y.s - this.x);
            int i18 = 0;
            boolean z22 = false;
            z = true;
            z2 = true;
            while (true) {
                ge9[] ge9VarArr6 = this.a;
                if (i18 >= ge9VarArr6.length) {
                    break;
                }
                ge9 ge9Var10 = ge9VarArr6[i18];
                if (ge9Var10.c() == 0) {
                    G(i18, false);
                } else {
                    long j19 = this.n0;
                    long j20 = this.o0;
                    vg0 vg0Var10 = ge9Var10.c;
                    vg0 vg0Var11 = ge9Var10.a;
                    if (ge9.k(vg0Var11)) {
                        vg0Var11.B(j19, j20);
                    }
                    if (vg0Var10 != null && vg0Var10.n != 0) {
                        vg0Var10.B(j19, j20);
                    }
                    boolean z23 = z2 && ge9Var10.f();
                    boolean z24 = (this.V && ge9Var10.j() && ((b = ge9Var10.a.b) == 2 || b == 4) && !ge9Var10.f()) ? true : z22;
                    vg0 d7 = ge9Var10.d(fw6Var17);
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
            fw6Var17.a.k();
            z = true;
            z2 = true;
        }
        long j21 = fw6Var17.g.e;
        if (z2 && fw6Var17.e) {
            j2 = -9223372036854775807L;
            if (j21 == -9223372036854775807L || j21 <= this.Y.s) {
                z3 = true;
                if (z3 && this.c0) {
                    this.c0 = false;
                    int i19 = this.Y.n;
                    this.Z.a(0);
                    A0(this.Q.c(this.Y.e, false), i19, i, false);
                }
                if (z3 || !fw6Var17.g.i) {
                    xi8Var = this.Y;
                    if (xi8Var.e != 2) {
                        hw6 hw6Var8 = this.H;
                        if (this.l0 == 0) {
                            z6 = B();
                            j3 = j2;
                        } else {
                            if (z) {
                                if (xi8Var.g) {
                                    fw6 fw6Var18 = hw6Var8.i;
                                    long j22 = t0(xi8Var.a, fw6Var18.g.a) ? this.J.h : j2;
                                    fw6 fw6Var19 = hw6Var8.l;
                                    boolean z26 = fw6Var19.g() && fw6Var19.g.i;
                                    boolean z27 = fw6Var19.g.a.c() && !fw6Var19.e;
                                    if (!z26 && !z27) {
                                        long o = o(fw6Var19.d());
                                        qc3 qc3Var2 = this.f;
                                        sj8 sj8Var2 = this.L;
                                        xvb xvbVar2 = this.Y.a;
                                        a27 a27Var4 = fw6Var18.g.a;
                                        float f = this.y.f().a;
                                        j3 = j2;
                                        boolean z28 = this.Y.l;
                                        boolean z29 = this.d0;
                                        qc3Var2.getClass();
                                        long j23 = j22;
                                        gv6 gv6Var = xvbVar2.m(xvbVar2.g(a27Var4.a, qc3Var2.b).c, qc3Var2.a, 0L).b.b;
                                        if (gv6Var != null) {
                                            String scheme = gv6Var.a.getScheme();
                                            if (TextUtils.isEmpty(scheme) || qc3.q.contains(scheme)) {
                                                z5 = true;
                                                long H = egc.H(o, f);
                                                j4 = !z29 ? z5 ? qc3Var2.k : qc3Var2.j : z5 ? qc3Var2.i : qc3Var2.h;
                                                if (j23 != j3) {
                                                    j4 = Math.min(j23 / 2, j4);
                                                }
                                                if (j4 > 0 && H < j4) {
                                                    if (!(!z5 ? qc3Var2.l : false)) {
                                                        int b8 = qc3Var2.b(sj8Var2);
                                                        pc3 pc3Var = (pc3) qc3Var2.o.get(sj8Var2);
                                                        pc3Var.getClass();
                                                    }
                                                }
                                                z6 = true;
                                            }
                                        }
                                        z5 = false;
                                        long H2 = egc.H(o, f);
                                        if (!z29) {
                                        }
                                        if (j23 != j3) {
                                        }
                                        if (j4 > 0) {
                                            if (!(!z5 ? qc3Var2.l : false)) {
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
                                rc3 rc3Var2 = this.y;
                                z4 = true;
                                rc3Var2.b = true;
                                ((jf2) rc3Var2.c).b();
                                u0();
                                if (this.Y.e == 2) {
                                    int i20 = 0;
                                    while (true) {
                                        ge9[] ge9VarArr7 = this.a;
                                        if (i20 >= ge9VarArr7.length) {
                                            break;
                                        }
                                        if (ge9VarArr7[i20].i(fw6Var17)) {
                                            F(i20);
                                        }
                                        i20++;
                                    }
                                    xi8 xi8Var5 = this.Y;
                                    if (!xi8Var5.g && xi8Var5.r < 500000 && y(this.H.l) && s0()) {
                                        long j24 = this.s0;
                                        skb skbVar = this.F;
                                        if (j24 == -9223372036854775807L) {
                                            skbVar.getClass();
                                            this.s0 = SystemClock.elapsedRealtime();
                                        } else {
                                            skbVar.getClass();
                                            if (SystemClock.elapsedRealtime() - this.s0 >= 4000) {
                                                throw new whb(0, 4000);
                                            }
                                        }
                                        boolean z30 = (s0() || this.Y.e != 3) ? false : z4;
                                        z7 = (!this.k0 && this.j0 && z30) ? z4 : false;
                                        xi8Var2 = this.Y;
                                        if (xi8Var2.p != z7) {
                                            xi8Var2 = xi8Var2.i(z7);
                                            this.Y = xi8Var2;
                                        }
                                        this.j0 = false;
                                        if (!z7 && (i2 = xi8Var2.e) != 4 && (z30 || i2 == 2 || (i2 == 3 && this.l0 != 0))) {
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
                                xi8Var2 = this.Y;
                                if (xi8Var2.p != z7) {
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
                            for (fw6 fw6Var20 = this.H.i; fw6Var20 != null; fw6Var20 = fw6Var20.m) {
                                for (p74 p74Var : (p74[]) fw6Var20.o.d) {
                                    if (p74Var != null) {
                                        p74Var.t();
                                    }
                                }
                            }
                            oc3 oc3Var = this.J;
                            long j25 = oc3Var.h;
                            if (j25 != j3) {
                                long j26 = j25 + oc3Var.b;
                                oc3Var.h = j26;
                                long j27 = oc3Var.g;
                                if (j27 != j3 && j26 > j27) {
                                    oc3Var.h = j27;
                                }
                                oc3Var.l = j3;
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
                    xi8Var2 = this.Y;
                    if (xi8Var2.p != z7) {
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
                xi8Var2 = this.Y;
                if (xi8Var2.p != z7) {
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
        xi8Var = this.Y;
        if (xi8Var.e != 2) {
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
        xi8Var2 = this.Y;
        if (xi8Var2.p != z7) {
        }
        this.j0 = false;
        if (!z7) {
        }
        Trace.endSection();
    }

    public final void i0(r64 r64Var) {
        this.t0 = r64Var;
        xvb xvbVar = this.Y.a;
        hw6 hw6Var = this.H;
        hw6Var.getClass();
        r64Var.getClass();
        if (hw6Var.q.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < hw6Var.q.size(); i++) {
            ((fw6) hw6Var.q.get(i)).i();
        }
        hw6Var.q = arrayList;
        hw6Var.m = null;
        hw6Var.p();
    }

    public final void j(fw6 fw6Var, int i, boolean z, long j) {
        ge9 ge9Var = this.a[i];
        boolean j2 = ge9Var.j();
        vg0 vg0Var = ge9Var.a;
        if (j2) {
            return;
        }
        boolean z2 = fw6Var == this.H.i;
        b6c b6cVar = fw6Var.o;
        fe9 fe9Var = ((fe9[]) b6cVar.c)[i];
        p74 p74Var = ((p74[]) b6cVar.d)[i];
        boolean z3 = s0() && this.Y.e == 3;
        boolean z4 = !z && z3;
        this.l0++;
        rw9 rw9Var = fw6Var.c[i];
        long j3 = fw6Var.p;
        a27 a27Var = fw6Var.g.a;
        vg0 vg0Var2 = ge9Var.c;
        int length = p74Var != null ? p74Var.length() : 0;
        np4[] np4VarArr = new np4[length];
        for (int i2 = 0; i2 < length; i2++) {
            p74Var.getClass();
            np4VarArr[i2] = p74Var.i(i2);
        }
        byte b = ge9Var.d;
        rc3 rc3Var = this.y;
        if (b == 0 || b == 2 || b == 5) {
            ge9Var.e = true;
            u0f.p(vg0Var.n == 0);
            vg0Var.d = fe9Var;
            vg0Var.H = a27Var;
            vg0Var.n = (byte) 1;
            vg0Var.r(z4, z2);
            vg0Var.C(np4VarArr, rw9Var, j, j3, a27Var);
            vg0Var.D(j, z4, true);
            rc3Var.i(vg0Var);
        } else {
            ge9Var.f = true;
            vg0Var2.getClass();
            u0f.p(vg0Var2.n == 0);
            vg0Var2.d = fe9Var;
            vg0Var2.H = a27Var;
            vg0Var2.n = (byte) 1;
            vg0Var2.r(z4, z2);
            vg0Var2.C(np4VarArr, rw9Var, j, j3, a27Var);
            vg0Var2.D(j, z4, true);
            rc3Var.i(vg0Var2);
        }
        h74 h74Var = new h74(this);
        vg0 d = ge9Var.d(fw6Var);
        d.getClass();
        d.d(11, h74Var);
        if (z3 && z2) {
            ge9Var.p();
        }
    }

    public final void j0(int i) {
        this.g0 = i;
        xvb xvbVar = this.Y.a;
        hw6 hw6Var = this.H;
        hw6Var.g = i;
        int w = hw6Var.w(xvbVar);
        if ((w & 1) != 0) {
            V(true);
        } else if ((w & 2) != 0) {
            f();
        }
        t(false);
    }

    public final void k(long j, boolean[] zArr) {
        ge9[] ge9VarArr;
        n74 n74Var;
        long j2;
        u0f.p(!z());
        fw6 d = this.H.d();
        b6c b6cVar = d.o;
        int i = 0;
        while (true) {
            ge9VarArr = this.a;
            if (i >= ge9VarArr.length) {
                break;
            }
            if (!b6cVar.q(i)) {
                ge9VarArr[i].n();
            }
            i++;
        }
        int i2 = 0;
        while (i2 < ge9VarArr.length) {
            if (!b6cVar.q(i2) || ge9VarArr[i2].i(d)) {
                n74Var = this;
                j2 = j;
            } else {
                n74Var = this;
                j2 = j;
                n74Var.j(d, i2, zArr[i2], j2);
            }
            i2++;
            this = n74Var;
            j = j2;
        }
    }

    public final void k0(boolean z) {
        if (!z) {
            m74 m74Var = this.W;
            ukb ukbVar = this.h;
            if (m74Var != null && this.V && !ukbVar.a.hasMessages(37)) {
                this.X++;
            }
            int i = this.X;
            if (i > 0) {
                this.O.e(new tl3((Object) this, i, (byte) 6));
            }
            this.X = 0;
            this.V = false;
            ukbVar.g(37);
            m74 m74Var2 = this.W;
            if (m74Var2 != null) {
                W(m74Var2);
                this.W = null;
                this.V = false;
            }
        }
        this.U = z;
        d();
    }

    public final long l(xvb xvbVar, Object obj, long j) {
        uvb uvbVar = this.w;
        int i = xvbVar.g(obj, uvbVar).c;
        wvb wvbVar = this.s;
        xvbVar.n(i, wvbVar);
        if (wvbVar.e != -9223372036854775807L && wvbVar.a() && wvbVar.h) {
            return egc.T(egc.E(wvbVar.f) - wvbVar.e) - (j + uvbVar.e);
        }
        return -9223372036854775807L;
    }

    public final void l0(wy9 wy9Var) {
        this.T = wy9Var;
        d();
    }

    public final Pair m(xvb xvbVar) {
        long j = 0;
        if (xvbVar.p()) {
            return Pair.create(xi8.u, 0L);
        }
        int a = xvbVar.a(this.h0);
        Pair i = xvbVar.i(this.s, this.w, a, -9223372036854775807L);
        a27 u = this.H.u(this.Y, xvbVar, i.first, 0L, true, false);
        long longValue = ((Long) i.second).longValue();
        if (u.c()) {
            Object obj = u.a;
            uvb uvbVar = this.w;
            xvbVar.g(obj, uvbVar);
            if (u.c == uvbVar.e(u.b)) {
                ea eaVar = ea.c;
            }
        } else {
            j = longValue;
        }
        return Pair.create(u, Long.valueOf(j));
    }

    public final void m0(boolean z) {
        this.h0 = z;
        xvb xvbVar = this.Y.a;
        hw6 hw6Var = this.H;
        hw6Var.h = z;
        int w = hw6Var.w(xvbVar);
        if ((w & 1) != 0) {
            V(true);
        } else if ((w & 2) != 0) {
            f();
        }
        t(false);
    }

    public final long n(fw6 fw6Var, int i) {
        if (fw6Var == null) {
            return 0L;
        }
        if (fw6Var.e) {
            ge9[] ge9VarArr = this.a;
            if (ge9VarArr[i].i(fw6Var)) {
                vg0 d = ge9VarArr[i].d(fw6Var);
                Objects.requireNonNull(d);
                return d.y;
            }
        }
        return fw6Var.p;
    }

    public final void n0(ioa ioaVar) {
        this.Z.a(1);
        n27 n27Var = this.I;
        int size = n27Var.c.size();
        if (ioaVar.c() != size) {
            ioaVar = ioaVar.a().b(0, size);
        }
        n27Var.k = ioaVar;
        u(n27Var.b(), false);
    }

    public final long o(long j) {
        fw6 fw6Var = this.H.l;
        if (fw6Var == null) {
            return 0L;
        }
        return Math.max(0L, j - (this.n0 - fw6Var.p));
    }

    public final void o0(int i) {
        xi8 xi8Var = this.Y;
        if (xi8Var.e != i) {
            if (i != 2) {
                this.s0 = -9223372036854775807L;
            }
            if (i != 3 && xi8Var.p) {
                xi8Var = xi8Var.i(false);
                this.Y = xi8Var;
            }
            this.Y = xi8Var.h(i);
        }
    }

    public final void p(int i) {
        xi8 xi8Var = this.Y;
        A0(i, xi8Var.n, xi8Var.m, xi8Var.l);
    }

    public final void p0(ric ricVar) {
        for (ge9 ge9Var : this.a) {
            vg0 vg0Var = ge9Var.a;
            byte b = vg0Var.b;
            if (b == 2 || b == 4) {
                vg0Var.d(7, ricVar);
                vg0 vg0Var2 = ge9Var.c;
                if (vg0Var2 != null) {
                    vg0Var2.d(7, ricVar);
                }
            }
        }
    }

    public final void q() {
        r0(this.w0);
    }

    public final void q0(Object obj, yr2 yr2Var) {
        for (ge9 ge9Var : this.a) {
            vg0 vg0Var = ge9Var.a;
            if (vg0Var.b == 2) {
                byte b = ge9Var.d;
                if (b == 5 || b == 3 || b == 1) {
                    vg0 vg0Var2 = ge9Var.c;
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
        if (yr2Var != null) {
            yr2Var.e();
        }
    }

    public final void r(ew6 ew6Var) {
        hw6 hw6Var = this.H;
        fw6 fw6Var = hw6Var.l;
        if (fw6Var != null && fw6Var.a == ew6Var) {
            hw6Var.r(this.n0);
            C();
            return;
        }
        fw6 fw6Var2 = hw6Var.m;
        if (fw6Var2 == null || fw6Var2.a != ew6Var) {
            return;
        }
        D();
    }

    public final void r0(float f) {
        this.w0 = f;
        float f2 = f * this.Q.g;
        for (ge9 ge9Var : this.a) {
            vg0 vg0Var = ge9Var.a;
            if (vg0Var.b == 1) {
                vg0Var.d(2, Float.valueOf(f2));
                vg0 vg0Var2 = ge9Var.c;
                if (vg0Var2 != null) {
                    vg0Var2.d(2, Float.valueOf(f2));
                }
            }
        }
    }

    public final void s(IOException iOException, int i) {
        p64 p64Var = new p64(0, iOException, i);
        fw6 fw6Var = this.H.i;
        if (fw6Var != null) {
            p64Var = p64Var.a(fw6Var.g.a);
        }
        xjd.d("ExoPlayerImplInternal", "Playback error", p64Var);
        v0(false, false);
        this.Y = this.Y.f(p64Var);
    }

    public final boolean s0() {
        xi8 xi8Var = this.Y;
        return xi8Var.l && xi8Var.n == 0;
    }

    public final void t(boolean z) {
        fw6 fw6Var = this.H.l;
        a27 a27Var = fw6Var == null ? this.Y.b : fw6Var.g.a;
        boolean equals = this.Y.k.equals(a27Var);
        if (!equals) {
            this.Y = this.Y.c(a27Var);
        }
        xi8 xi8Var = this.Y;
        xi8Var.q = fw6Var == null ? xi8Var.s : fw6Var.d();
        xi8 xi8Var2 = this.Y;
        xi8Var2.r = o(xi8Var2.q);
        if ((!equals || z) && fw6Var != null && fw6Var.e) {
            y0(fw6Var.g.a, fw6Var.o);
        }
    }

    public final boolean t0(xvb xvbVar, a27 a27Var) {
        if (a27Var.c() || xvbVar.p()) {
            return false;
        }
        int i = xvbVar.g(a27Var.a, this.w).c;
        wvb wvbVar = this.s;
        xvbVar.n(i, wvbVar);
        return wvbVar.a() && wvbVar.h && wvbVar.e != -9223372036854775807L;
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
    public final void u(xvb xvbVar, boolean z) {
        hw6 hw6Var;
        boolean z2;
        a27 a27Var;
        long j;
        xvb xvbVar2;
        wvb wvbVar;
        long j2;
        int i;
        long j3;
        int i2;
        boolean z3;
        boolean z4;
        boolean z5;
        int i3;
        boolean z6;
        xi8 xi8Var;
        uvb uvbVar;
        boolean z7;
        hw6 hw6Var2;
        long j4;
        xvb xvbVar3;
        long j5;
        long j6;
        int i4;
        xvb xvbVar4;
        l74 l74Var;
        int i5;
        long longValue;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        xvb xvbVar5;
        a27 a27Var2;
        ge9[] ge9VarArr;
        hw6 hw6Var3;
        boolean z12;
        long j7;
        long j8;
        xi8 xi8Var2 = this.Y;
        m74 m74Var = this.m0;
        hw6 hw6Var4 = this.H;
        int i6 = this.g0;
        boolean z13 = this.h0;
        wvb wvbVar2 = this.s;
        uvb uvbVar2 = this.w;
        boolean z14 = this.R;
        if (xvbVar.p()) {
            a27 a27Var3 = xi8.u;
            boolean z15 = (a27Var3.equals(xi8Var2.b) && xi8Var2.s == 0) ? false : true;
            xvbVar3 = xvbVar;
            l74Var = new l74(a27Var3, 0L, -9223372036854775807L, false, true, false, z15, z15 && z && !xi8Var2.a.p() && !xi8Var2.a.g(xi8Var2.b.a, uvbVar2).f, 4);
        } else {
            a27 a27Var4 = xi8Var2.b;
            Object obj = a27Var4.a;
            xvb xvbVar6 = xi8Var2.a;
            if (xvbVar6.p() || xvbVar6.g(a27Var4.a, uvbVar2).f) {
                hw6Var = hw6Var4;
                z2 = true;
            } else {
                hw6Var = hw6Var4;
                z2 = false;
            }
            long j9 = (xi8Var2.b.c() || z2) ? xi8Var2.c : xi8Var2.s;
            if (m74Var != null) {
                a27Var = a27Var4;
                j = 1;
                xvbVar2 = xvbVar;
                Pair S = S(xvbVar2, m74Var, true, i6, z13, wvbVar2, uvbVar2);
                if (S == null) {
                    i = xvbVar2.a(z13);
                    longValue = j9;
                    z11 = true;
                    z10 = false;
                    z9 = false;
                } else {
                    long j10 = m74Var.c;
                    Object obj2 = S.first;
                    if (j10 == -9223372036854775807L) {
                        i = xvbVar2.g(obj2, uvbVar2).c;
                        longValue = j9;
                        z8 = false;
                    } else {
                        longValue = ((Long) S.second).longValue();
                        obj = obj2;
                        i = -1;
                        z8 = true;
                    }
                    z9 = xi8Var2.e == 4;
                    z10 = z8;
                    z11 = false;
                }
                z4 = z11;
                z5 = z10;
                z3 = z9;
                i2 = -1;
                long j11 = longValue;
                wvbVar = wvbVar2;
                j2 = j11;
            } else {
                a27Var = a27Var4;
                j = 1;
                xvbVar2 = xvbVar;
                if (xi8Var2.a.p()) {
                    i = xvbVar2.a(z13);
                    wvbVar = wvbVar2;
                } else if (xvbVar2.b(obj) == -1) {
                    int T = T(wvbVar2, uvbVar2, i6, z13, obj, xi8Var2.a, xvbVar2);
                    wvbVar = wvbVar2;
                    xvbVar2 = xvbVar2;
                    uvbVar2 = uvbVar2;
                    if (T == -1) {
                        i3 = xvbVar2.a(z13);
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
                    wvbVar = wvbVar2;
                    if (j9 == -9223372036854775807L) {
                        int i7 = xvbVar2.g(obj, uvbVar2).c;
                        obj = obj;
                        i = i7;
                    } else if (z2) {
                        xi8Var2.a.g(a27Var.a, uvbVar2);
                        if (xi8Var2.a.m(uvbVar2.c, wvbVar, 0L).m == xi8Var2.a.b(a27Var.a)) {
                            Pair i8 = xvbVar2.i(wvbVar, uvbVar2, xvbVar2.g(obj, uvbVar2).c, j9 + uvbVar2.e);
                            obj = i8.first;
                            j3 = ((Long) i8.second).longValue();
                        } else if (xvbVar2.g(obj, uvbVar2).d != -9223372036854775807L) {
                            j3 = egc.j(j9, 0L, uvbVar2.d - 1);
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
                Pair i9 = xvbVar2.i(wvbVar, uvbVar2, i, -9223372036854775807L);
                obj = i9.first;
                j2 = ((Long) i9.second).longValue();
                xi8Var = xi8Var2;
                uvbVar = uvbVar2;
                z7 = z14;
                hw6Var2 = hw6Var;
                j4 = -9223372036854775807L;
            } else {
                xi8Var = xi8Var2;
                uvbVar = uvbVar2;
                z7 = z14;
                hw6Var2 = hw6Var;
                j4 = j2;
            }
            Object obj3 = obj;
            a27 u = hw6Var2.u(xi8Var, xvbVar, obj3, j2, z7, z2);
            xi8 xi8Var3 = xi8Var;
            xvbVar3 = xvbVar;
            int i10 = u.e;
            boolean z16 = i10 == i2 || ((i5 = a27Var.e) != i2 && i10 >= i5);
            boolean equals = a27Var.a.equals(obj3);
            boolean z17 = equals && !a27Var.c() && !u.c() && z16;
            if (!z2 && j9 == j4) {
                Object obj4 = a27Var.a;
                int i11 = a27Var.b;
                if (obj4.equals(u.a)) {
                    xvbVar3.g(u.a, uvbVar);
                    if (a27Var.c()) {
                        uvbVar.g(i11);
                    }
                    if (u.c()) {
                        uvbVar.g(u.b);
                    }
                }
            }
            if (z17) {
                u = a27Var;
            }
            if (!u.c()) {
                if (equals && a27Var.c()) {
                    xvbVar3.g(obj3, uvbVar).getClass();
                    ca a = ea.c.a(a27Var.b);
                    a.getClass();
                    long j12 = xi8Var3.c;
                    if (j12 == -9223372036854775807L || 0 > j12) {
                        int i12 = a.a;
                        int i13 = a27Var.c;
                        if (i12 > i13 && a.d[i13] == 2) {
                            long j13 = xvbVar3.g(obj3, uvbVar).d;
                            j5 = j13 != -9223372036854775807L ? Math.min(j13 - j, j2) : j2;
                            j6 = j5;
                        }
                    }
                }
                j5 = j2;
                j6 = j4;
            } else if (u.equals(a27Var)) {
                j6 = j4;
                j5 = xi8Var3.s;
            } else {
                xvbVar3.g(u.a, uvbVar);
                if (u.c == uvbVar.e(u.b)) {
                    ea eaVar = ea.c;
                }
                j6 = j4;
                j5 = 0;
            }
            boolean z18 = (u.equals(xi8Var3.b) && j5 == xi8Var3.s) ? false : true;
            int i14 = xvbVar3.b(xi8Var3.b.a) == -1 ? 4 : 3;
            Object obj5 = u.a;
            Object obj6 = xi8Var3.b.a;
            boolean equals2 = obj5.equals(obj6);
            xvb xvbVar7 = obj6;
            if (equals2) {
                xvbVar7 = obj6;
                if (u.b != -1) {
                    xvbVar3.g(u.a, uvbVar).getClass();
                    ca a2 = ea.c.a(u.b);
                    int i15 = u.c;
                    int[] iArr = a2.d;
                    if (i15 < iArr.length) {
                        int i16 = iArr[i15];
                        xvbVar7 = i15;
                    }
                    i4 = 0;
                    xvbVar4 = i15;
                    l74Var = new l74(u, j5, j6, z3, z4, z5, z18, (z18 || !z || xi8Var3.a.p() || xi8Var3.a.g(xi8Var3.b.a, uvbVar).f) ? false : true, i4);
                }
            }
            i4 = i14;
            xvbVar4 = xvbVar7;
            l74Var = new l74(u, j5, j6, z3, z4, z5, z18, (z18 || !z || xi8Var3.a.p() || xi8Var3.a.g(xi8Var3.b.a, uvbVar).f) ? false : true, i4);
        }
        a27 a27Var5 = l74Var.a;
        long j14 = l74Var.b;
        try {
            if (l74Var.e) {
                if (this.Y.e != 1) {
                    o0(4);
                }
                O(false, false, false, true);
            }
            ge9[] ge9VarArr2 = this.a;
            int length = ge9VarArr2.length;
            int i17 = 0;
            xvb xvbVar8 = xvbVar4;
            while (i17 < length) {
                ge9 ge9Var = ge9VarArr2[i17];
                vg0 vg0Var = ge9Var.a;
                boolean equals3 = vg0Var.G.equals(xvbVar3);
                if (equals3 == 0) {
                    vg0Var.G = xvbVar3;
                    vg0Var.J();
                    vg0Var.z();
                }
                vg0 vg0Var2 = ge9Var.c;
                if (vg0Var2 != null && !vg0Var2.G.equals(xvbVar3)) {
                    vg0Var2.G = xvbVar3;
                    vg0Var2.J();
                    vg0Var2.z();
                }
                i17++;
                xvbVar8 = equals3;
            }
            try {
                if (l74Var.g) {
                    xvb xvbVar9 = xvbVar3;
                    if (!xvbVar9.p()) {
                        try {
                            for (fw6 fw6Var = this.H.i; fw6Var != null; fw6Var = fw6Var.m) {
                                if (fw6Var.g.a.equals(a27Var5)) {
                                    fw6Var.g = this.H.l(xvbVar9, fw6Var.g);
                                }
                            }
                            a27Var2 = a27Var5;
                            try {
                                j14 = X(a27Var2, j14, z(), l74Var.d);
                                xi8 xi8Var4 = this.Y;
                                a27 a27Var6 = a27Var2;
                                C0(xvbVar, a27Var6, xi8Var4.a, xi8Var4.b, !l74Var.f ? j14 : -9223372036854775807L, false);
                                if (!l74Var.g || l74Var.c != this.Y.c) {
                                    long j15 = l74Var.c;
                                    z12 = l74Var.h;
                                    if (z12) {
                                        j7 = this.Y.d;
                                        j8 = j14;
                                    } else {
                                        j8 = j14;
                                        j7 = j8;
                                    }
                                    this.Y = x(a27Var6, j8, j15, j7, z12, l74Var.i);
                                }
                                P();
                                R(xvbVar, this.Y.a);
                                this.Y = this.Y.j(xvbVar);
                                if (!xvbVar.p()) {
                                    this.m0 = null;
                                }
                                t(false);
                                this.h.h(2);
                            } catch (Throwable th) {
                                th = th;
                                j14 = j14;
                                xvbVar5 = xvbVar9;
                                xi8 xi8Var5 = this.Y;
                                xvb xvbVar10 = xi8Var5.a;
                                a27 a27Var7 = xi8Var5.b;
                                a27 a27Var8 = a27Var2;
                                C0(xvbVar5, a27Var8, xvbVar10, a27Var7, !l74Var.f ? j14 : -9223372036854775807L, false);
                                if (!l74Var.g) {
                                }
                                long j16 = l74Var.c;
                                boolean z19 = l74Var.h;
                                this.Y = x(a27Var8, j14, j16, !z19 ? j14 : this.Y.d, z19, l74Var.i);
                                P();
                                R(xvbVar5, this.Y.a);
                                this.Y = this.Y.j(xvbVar5);
                                if (!xvbVar5.p()) {
                                }
                                t(false);
                                this.h.h(2);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            a27Var2 = a27Var5;
                        }
                    }
                } else {
                    try {
                        long[] jArr = new long[this.a.length];
                        int i18 = 0;
                        while (true) {
                            ge9VarArr = this.a;
                            if (i18 >= ge9VarArr.length) {
                                break;
                            }
                            jArr[i18] = n(this.H.j[i18], i18);
                            i18++;
                        }
                        long[] jArr2 = new long[ge9VarArr.length];
                        int i19 = 0;
                        while (true) {
                            int length2 = this.a.length;
                            hw6Var3 = this.H;
                            if (i19 >= length2) {
                                break;
                            }
                            jArr2[i19] = n(hw6Var3.k[i19], i19);
                            i19++;
                        }
                        int x = hw6Var3.x(xvbVar3, this.n0, jArr, jArr2);
                        if ((x & 1) != 0) {
                            V(false);
                        } else if ((x & 2) != 0) {
                            f();
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        xvbVar8 = xvbVar3;
                        xvbVar5 = xvbVar8;
                        a27Var2 = a27Var5;
                        xi8 xi8Var52 = this.Y;
                        xvb xvbVar102 = xi8Var52.a;
                        a27 a27Var72 = xi8Var52.b;
                        a27 a27Var82 = a27Var2;
                        C0(xvbVar5, a27Var82, xvbVar102, a27Var72, !l74Var.f ? j14 : -9223372036854775807L, false);
                        if (!l74Var.g || l74Var.c != this.Y.c) {
                            long j162 = l74Var.c;
                            boolean z192 = l74Var.h;
                            this.Y = x(a27Var82, j14, j162, !z192 ? j14 : this.Y.d, z192, l74Var.i);
                        }
                        P();
                        R(xvbVar5, this.Y.a);
                        this.Y = this.Y.j(xvbVar5);
                        if (!xvbVar5.p()) {
                            this.m0 = null;
                        }
                        t(false);
                        this.h.h(2);
                        throw th;
                    }
                }
                a27Var2 = a27Var5;
                xi8 xi8Var42 = this.Y;
                a27 a27Var62 = a27Var2;
                C0(xvbVar, a27Var62, xi8Var42.a, xi8Var42.b, !l74Var.f ? j14 : -9223372036854775807L, false);
                if (!l74Var.g) {
                }
                long j152 = l74Var.c;
                z12 = l74Var.h;
                if (z12) {
                }
                this.Y = x(a27Var62, j8, j152, j7, z12, l74Var.i);
                P();
                R(xvbVar, this.Y.a);
                this.Y = this.Y.j(xvbVar);
                if (!xvbVar.p()) {
                }
                t(false);
                this.h.h(2);
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Throwable th5) {
            th = th5;
            xvbVar5 = xvbVar3;
        }
    }

    public final void u0() {
        fw6 fw6Var = this.H.i;
        if (fw6Var == null) {
            return;
        }
        b6c b6cVar = fw6Var.o;
        int i = 0;
        while (true) {
            ge9[] ge9VarArr = this.a;
            if (i >= ge9VarArr.length) {
                return;
            }
            if (b6cVar.q(i)) {
                ge9VarArr[i].p();
            }
            i++;
        }
    }

    public final void v(ew6 ew6Var) {
        fw6 fw6Var;
        n74 n74Var;
        hw6 hw6Var = this.H;
        fw6 fw6Var2 = hw6Var.l;
        rc3 rc3Var = this.y;
        if (fw6Var2 == null || fw6Var2.a != ew6Var) {
            int i = 0;
            while (true) {
                if (i >= hw6Var.q.size()) {
                    fw6Var = null;
                    break;
                }
                fw6Var = (fw6) hw6Var.q.get(i);
                if (fw6Var.a == ew6Var) {
                    break;
                } else {
                    i++;
                }
            }
            if (fw6Var != null) {
                u0f.p(!fw6Var.e);
                float f = rc3Var.f().a;
                xi8 xi8Var = this.Y;
                fw6Var.f(f, xi8Var.a, xi8Var.l);
                fw6 fw6Var3 = hw6Var.m;
                if (fw6Var3 == null || fw6Var3.a != ew6Var) {
                    return;
                }
                D();
                return;
            }
            return;
        }
        fw6Var2.getClass();
        if (!fw6Var2.e) {
            float f2 = rc3Var.f().a;
            xi8 xi8Var2 = this.Y;
            fw6Var2.f(f2, xi8Var2.a, xi8Var2.l);
        }
        y0(fw6Var2.g.a, fw6Var2.o);
        if (fw6Var2 == hw6Var.i) {
            Q(fw6Var2.g.b, true);
            u0f.p(!z());
            k(hw6Var.d().e(), new boolean[this.a.length]);
            a0(fw6Var2);
            xi8 xi8Var3 = this.Y;
            a27 a27Var = xi8Var3.b;
            long j = fw6Var2.g.b;
            n74Var = this;
            n74Var.Y = x(a27Var, j, xi8Var3.c, j, false, 5);
        } else {
            n74Var = this;
        }
        n74Var.C();
    }

    public final void v0(boolean z, boolean z2) {
        O(z || !this.i0, false, true, false);
        this.Z.a(z2 ? 1 : 0);
        qc3 qc3Var = this.f;
        ConcurrentHashMap concurrentHashMap = qc3Var.o;
        sj8 sj8Var = this.L;
        pc3 pc3Var = (pc3) concurrentHashMap.get(sj8Var);
        if (pc3Var != null) {
            int i = pc3Var.a - 1;
            pc3Var.a = i;
            if (i == 0) {
                concurrentHashMap.remove(sj8Var);
                qc3Var.d();
            }
        }
        this.Q.c(1, this.Y.l);
        o0(1);
    }

    public final void w(yi8 yi8Var, float f, boolean z, boolean z2) {
        int i;
        if (z) {
            if (z2) {
                this.Z.a(1);
            }
            this.Y = this.Y.g(yi8Var);
        }
        float f2 = yi8Var.a;
        fw6 fw6Var = this.H.i;
        while (true) {
            i = 0;
            if (fw6Var == null) {
                break;
            }
            p74[] p74VarArr = (p74[]) fw6Var.o.d;
            int length = p74VarArr.length;
            while (i < length) {
                p74 p74Var = p74VarArr[i];
                if (p74Var != null) {
                    p74Var.q(f2);
                }
                i++;
            }
            fw6Var = fw6Var.m;
        }
        ge9[] ge9VarArr = this.a;
        int length2 = ge9VarArr.length;
        while (i < length2) {
            ge9 ge9Var = ge9VarArr[i];
            float f3 = yi8Var.a;
            ge9Var.a.E(f, f3);
            vg0 vg0Var = ge9Var.c;
            if (vg0Var != null) {
                vg0Var.E(f, f3);
            }
            i++;
        }
    }

    public final void w0() {
        rc3 rc3Var = this.y;
        rc3Var.b = false;
        jf2 jf2Var = (jf2) rc3Var.c;
        if (jf2Var.c) {
            jf2Var.a(jf2Var.g());
            jf2Var.c = false;
        }
        for (ge9 ge9Var : this.a) {
            vg0 vg0Var = ge9Var.c;
            vg0 vg0Var2 = ge9Var.a;
            if (ge9.k(vg0Var2)) {
                ge9.b(vg0Var2);
            }
            if (vg0Var != null && vg0Var.n != 0) {
                ge9.b(vg0Var);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final xi8 x(a27 a27Var, long j, long j2, long j3, boolean z, int i) {
        yc9 yc9Var;
        fw6 fw6Var;
        boolean z2;
        this.q0 = (!this.q0 && j == this.Y.s && a27Var.equals(this.Y.b)) ? false : true;
        P();
        xi8 xi8Var = this.Y;
        s5c s5cVar = xi8Var.h;
        b6c b6cVar = xi8Var.i;
        List list = xi8Var.j;
        if (this.I.l) {
            fw6 fw6Var2 = this.H.i;
            if (fw6Var2 == null) {
                s5cVar = s5c.d;
                b6cVar = this.e;
            } else {
                s5cVar = fw6Var2.n;
                b6cVar = fw6Var2.o;
            }
            p74[] p74VarArr = (p74[]) b6cVar.d;
            pq5 pq5Var = new pq5(4);
            boolean z3 = false;
            for (p74 p74Var : p74VarArr) {
                if (p74Var != null) {
                    fi7 fi7Var = p74Var.i(0).m;
                    if (fi7Var == null) {
                        pq5Var.c(new fi7(new di7[0]));
                    } else {
                        pq5Var.c(fi7Var);
                        z3 = true;
                    }
                }
            }
            if (z3) {
                yc9Var = pq5Var.f();
            } else {
                qq5 qq5Var = sq5.b;
                yc9Var = yc9.e;
            }
            list = yc9Var;
            if (fw6Var2 != null) {
                gw6 gw6Var = fw6Var2.g;
                if (gw6Var.d != j2) {
                    fw6Var2.g = gw6Var.a(j2);
                }
            }
            ge9[] ge9VarArr = this.a;
            if (!z() && (fw6Var = this.H.i) != null) {
                b6c b6cVar2 = fw6Var.o;
                int i2 = 0;
                boolean z4 = false;
                while (true) {
                    if (i2 >= ge9VarArr.length) {
                        z2 = true;
                        break;
                    }
                    if (b6cVar2.q(i2)) {
                        if (ge9VarArr[i2].a.b != 1) {
                            z2 = false;
                            break;
                        }
                        if (((fe9[]) b6cVar2.c)[i2].a != 0) {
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
        } else if (!a27Var.equals(xi8Var.b)) {
            s5cVar = s5c.d;
            b6cVar = this.e;
            qq5 qq5Var2 = sq5.b;
            list = yc9.e;
        }
        b6c b6cVar3 = b6cVar;
        List list2 = list;
        s5c s5cVar2 = s5cVar;
        if (z) {
            k74 k74Var = this.Z;
            if (!k74Var.d || k74Var.e == 5) {
                k74Var.a = true;
                k74Var.d = true;
                k74Var.e = i;
            } else {
                u0f.f(i == 5);
            }
        }
        xi8 xi8Var2 = this.Y;
        return xi8Var2.d(a27Var, j, j2, j3, o(xi8Var2.q), s5cVar2, b6cVar3, list2);
    }

    public final void x0() {
        fw6 fw6Var = this.H.l;
        boolean z = this.f0 || (fw6Var != null && fw6Var.a.e());
        xi8 xi8Var = this.Y;
        if (z != xi8Var.g) {
            this.Y = xi8Var.b(z);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c0 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y0(a27 a27Var, b6c b6cVar) {
        boolean z;
        int length;
        int i;
        fw6 fw6Var = this.H.l;
        fw6Var.getClass();
        o(fw6Var.d());
        if (t0(this.Y.a, fw6Var.g.a)) {
            long j = this.J.h;
        }
        xvb xvbVar = this.Y.a;
        float f = this.y.f().a;
        boolean z2 = this.Y.l;
        p74[] p74VarArr = (p74[]) b6cVar.d;
        qc3 qc3Var = this.f;
        qc3Var.getClass();
        wq5 wq5Var = qc3Var.n;
        sj8 sj8Var = this.L;
        Integer num = (Integer) wq5Var.get(sj8Var.a);
        int intValue = (num == null || num.intValue() == -1) ? -1 : num.intValue();
        pc3 pc3Var = (pc3) qc3Var.o.get(sj8Var);
        pc3Var.getClass();
        if (intValue == -1) {
            gv6 gv6Var = xvbVar.m(xvbVar.g(a27Var.a, qc3Var.b).c, qc3Var.a, 0L).b.b;
            if (gv6Var != null) {
                String scheme = gv6Var.a.getScheme();
                if (TextUtils.isEmpty(scheme) || qc3.q.contains(scheme)) {
                    z = true;
                    length = p74VarArr.length;
                    i = 0;
                    int i2 = 0;
                    while (true) {
                        int i3 = 13107200;
                        if (i >= length) {
                            p74 p74Var = p74VarArr[i];
                            if (p74Var != null) {
                                switch (p74Var.c().c) {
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
                                        vd8.d();
                                        break;
                                }
                                return;
                            }
                            i++;
                        } else {
                            intValue = egc.i(i2, 13107200, 210239488);
                        }
                    }
                }
            }
            z = false;
            length = p74VarArr.length;
            i = 0;
            int i22 = 0;
            while (true) {
                int i32 = 13107200;
                if (i >= length) {
                }
                i++;
            }
        }
        pc3Var.c = intValue;
        qc3Var.d();
    }

    public final boolean z() {
        for (int i = 0; i < this.a.length; i++) {
            hw6 hw6Var = this.H;
            if (hw6Var.i != hw6Var.j[i]) {
                return true;
            }
        }
        return false;
    }

    public final void z0(List list, int i, int i2) {
        this.Z.a(1);
        n27 n27Var = this.I;
        n27Var.getClass();
        ArrayList arrayList = n27Var.c;
        u0f.f(i >= 0 && i <= i2 && i2 <= arrayList.size());
        u0f.f(list.size() == i2 - i);
        for (int i3 = i; i3 < i2; i3++) {
            ((m27) arrayList.get(i3)).a.t((lv6) list.get(i3 - i));
        }
        u(n27Var.b(), false);
    }
}
