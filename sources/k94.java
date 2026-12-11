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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class k94 implements Handler.Callback, dz6, anc {
    public static final long x0 = nkc.i0(10000);
    public final ArrayList E;
    public final epb F;
    public final r84 G;
    public final hz6 H;
    public final o57 I;
    public final ke3 J;
    public final short K;
    public final zn8 L;
    public final boolean M;
    public final lc3 N;
    public final gpb O;
    public final boolean P;
    public final k10 Q;
    public boolean R;
    public r6a S;
    public t2a T;
    public boolean U;
    public boolean V;
    public j94 W;
    public int X;
    public en8 Y;
    public h94 Z;
    public final li9[] a;
    public boolean a0;
    public final ei0[] b;
    public boolean b0;
    public final boolean[] c;
    public boolean c0;
    public final uf3 d;
    public boolean d0;
    public final jac e;
    public long e0;
    public final me3 f;
    public boolean f0;
    public int g0;
    public final gpb h;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public int l0;
    public j94 m0;
    public final vtf n;
    public long n0;
    public long o0;
    public int p0;
    public boolean q0;
    public final Looper r;
    public m84 r0;
    public final i0c s;
    public long s0;
    public o84 t0;
    public long u0;
    public boolean v0;
    public final g0c w;
    public float w0;
    public final long x;
    public final ne3 y;

    /* JADX WARN: Type inference failed for: r9v5, types: [int, short] */
    public k94(Context context, ei0[] ei0VarArr, ei0[] ei0VarArr2, uf3 uf3Var, jac jacVar, me3 me3Var, sc3 sc3Var, int i, boolean z, lc3 lc3Var, r6a r6aVar, ke3 ke3Var, long j, boolean z2, Looper looper, epb epbVar, r84 r84Var, zn8 zn8Var, final anc ancVar, boolean z3) {
        o84 o84Var = o84.a;
        this.u0 = -9223372036854775807L;
        this.G = r84Var;
        this.d = uf3Var;
        this.e = jacVar;
        this.f = me3Var;
        this.g0 = i;
        this.h0 = z;
        this.S = r6aVar;
        this.J = ke3Var;
        this.K = (int) j;
        this.b0 = false;
        this.M = z2;
        this.F = epbVar;
        this.L = zn8Var;
        this.t0 = o84Var;
        this.N = lc3Var;
        this.w0 = 1.0f;
        this.T = t2a.b;
        this.R = z3;
        this.s0 = -9223372036854775807L;
        this.e0 = -9223372036854775807L;
        this.x = me3Var.m;
        f0c f0cVar = j0c.a;
        en8 k = en8.k(jacVar);
        this.Y = k;
        this.Z = new h94(k);
        this.b = new ei0[ei0VarArr.length];
        this.c = new boolean[ei0VarArr.length];
        uf3Var.getClass();
        this.a = new li9[ei0VarArr.length];
        boolean z4 = false;
        for (int i2 = 0; i2 < ei0VarArr.length; i2++) {
            ei0 ei0Var = ei0VarArr[i2];
            ei0Var.e = i2;
            ei0Var.f = zn8Var;
            ei0Var.h = epbVar;
            this.b[i2] = ei0Var;
            ei0 ei0Var2 = this.b[i2];
            synchronized (ei0Var2.a) {
                ei0Var2.J = uf3Var;
            }
            ei0 ei0Var3 = ei0VarArr2[i2];
            if (ei0Var3 != null) {
                ei0Var3.e = i2;
                ei0Var3.f = zn8Var;
                ei0Var3.h = epbVar;
                z4 = true;
            }
            this.a[i2] = new li9(ei0VarArr[i2], ei0Var3, i2);
        }
        this.P = z4;
        this.y = new ne3(this, epbVar);
        this.E = new ArrayList();
        this.s = new i0c();
        this.w = new g0c();
        g5f.p(uf3Var.a == null);
        uf3Var.a = this;
        uf3Var.b = sc3Var;
        uf3Var.g = uf3Var.f;
        this.q0 = true;
        gpb a = epbVar.a(looper, null);
        this.O = a;
        this.H = new hz6(lc3Var, a, new lw3(this, (byte) 16), ei0VarArr.length);
        this.I = new o57(this, lc3Var, a, zn8Var, sc3Var);
        vtf vtfVar = new vtf((byte) 2);
        this.n = vtfVar;
        Looper p = vtfVar.p();
        this.r = p;
        gpb a2 = epbVar.a(p, this);
        this.h = a2;
        this.Q = new k10(context, p, this);
        a2.c(35, new anc() { // from class: c94
            @Override // anc
            public final void b(long j2, long j3, sr4 sr4Var, MediaFormat mediaFormat) {
                ancVar.b(j2, j3, sr4Var, mediaFormat);
                k94.this.b(j2, j3, sr4Var, mediaFormat);
            }
        }).b();
        a2.c(39, new d94(this)).b();
    }

    public static Pair S(j0c j0cVar, j94 j94Var, boolean z, int i, boolean z2, i0c i0cVar, g0c g0cVar) {
        int T;
        j0c j0cVar2 = j94Var.a;
        if (j0cVar.p()) {
            return null;
        }
        j0c j0cVar3 = j0cVar2.p() ? j0cVar : j0cVar2;
        try {
            Pair i2 = j0cVar3.i(i0cVar, g0cVar, j94Var.b, j94Var.c);
            if (!j0cVar.equals(j0cVar3)) {
                if (j0cVar.b(i2.first) == -1) {
                    if (!z || (T = T(i0cVar, g0cVar, i, z2, i2.first, j0cVar3, j0cVar)) == -1) {
                        return null;
                    }
                    return j0cVar.i(i0cVar, g0cVar, T, -9223372036854775807L);
                }
                if (j0cVar3.g(i2.first, g0cVar).f && j0cVar3.m(g0cVar.c, i0cVar, 0L).m == j0cVar3.b(i2.first)) {
                    return j0cVar.i(i0cVar, g0cVar, j0cVar.g(i2.first, g0cVar).c, j94Var.c);
                }
            }
            return i2;
        } catch (IndexOutOfBoundsException unused) {
            return null;
        }
    }

    public static int T(i0c i0cVar, g0c g0cVar, int i, boolean z, Object obj, j0c j0cVar, j0c j0cVar2) {
        i0c i0cVar2 = i0cVar;
        j0c j0cVar3 = j0cVar;
        Object obj2 = j0cVar3.m(j0cVar3.g(obj, g0cVar).c, i0cVar, 0L).a;
        for (int i2 = 0; i2 < j0cVar2.o(); i2++) {
            if (j0cVar2.m(i2, i0cVar, 0L).a.equals(obj2)) {
                return i2;
            }
        }
        int b = j0cVar3.b(obj);
        int h = j0cVar3.h();
        int i3 = -1;
        int i4 = 0;
        while (i4 < h && i3 == -1) {
            j0c j0cVar4 = j0cVar3;
            int d = j0cVar4.d(b, g0cVar, i0cVar2, i, z);
            if (d == -1) {
                break;
            }
            i3 = j0cVar2.b(j0cVar4.l(d));
            i4++;
            j0cVar3 = j0cVar4;
            b = d;
            i0cVar2 = i0cVar;
        }
        if (i3 == -1) {
            return -1;
        }
        return j0cVar2.f(i3, g0cVar, false).c;
    }

    public static boolean y(fz6 fz6Var) {
        if (fz6Var != null) {
            try {
                fr6 fr6Var = fz6Var.a;
                if (fz6Var.e) {
                    for (o0a o0aVar : fz6Var.c) {
                        if (o0aVar != null) {
                            o0aVar.f();
                        }
                    }
                } else {
                    fr6Var.k();
                }
                if ((!fz6Var.e ? 0L : fr6Var.e()) != Long.MIN_VALUE) {
                    return true;
                }
            } catch (IOException unused) {
            }
        }
        return false;
    }

    public final boolean A(int i, b57 b57Var) {
        hz6 hz6Var = this.H;
        fz6 fz6Var = hz6Var.k[i];
        if (fz6Var == null || !fz6Var.g.a.equals(b57Var)) {
            return false;
        }
        return this.a[i].h(hz6Var.k[i]);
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
        en8 en8Var = this.Y;
        if (en8Var.l == z2 && en8Var.n == i2 && en8Var.m == i3) {
            return;
        }
        this.Y = en8Var.e(i3, i2, z2);
        D0(false, false);
        hz6 hz6Var = this.H;
        for (fz6 fz6Var = hz6Var.i; fz6Var != null; fz6Var = fz6Var.m) {
            for (m94 m94Var : (m94[]) fz6Var.o.d) {
                if (m94Var != null) {
                    m94Var.h(z2);
                }
            }
        }
        if (!s0()) {
            w0();
            B0();
            en8 en8Var2 = this.Y;
            if (en8Var2.p) {
                this.Y = en8Var2.i(false);
            }
            hz6Var.r(this.n0);
            return;
        }
        int i4 = this.Y.e;
        gpb gpbVar = this.h;
        if (i4 != 3) {
            if (i4 == 2) {
                gpbVar.h(2);
            }
        } else {
            ne3 ne3Var = this.y;
            ne3Var.b = true;
            ((xg2) ne3Var.c).b();
            u0();
            gpbVar.h(2);
        }
    }

    public final boolean B() {
        fz6 fz6Var = this.H.i;
        long j = fz6Var.g.e;
        if (fz6Var.e) {
            return j == -9223372036854775807L || this.Y.s < j || !s0();
        }
        return false;
    }

    public final void B0() {
        long j;
        float f;
        long j2;
        fz6 fz6Var = this.H.i;
        if (fz6Var != null) {
            long o = fz6Var.e ? fz6Var.a.o() : -9223372036854775807L;
            if (o != -9223372036854775807L) {
                if (!fz6Var.g()) {
                    this.H.s(fz6Var);
                    g();
                    t(false);
                    C();
                }
                Q(o, true);
                if (o != this.Y.s) {
                    en8 en8Var = this.Y;
                    this.Y = x(en8Var.b, o, en8Var.c, o, true, 5);
                }
            } else {
                ne3 ne3Var = this.y;
                boolean z = z();
                xg2 xg2Var = (xg2) ne3Var.c;
                ei0 ei0Var = (ei0) ne3Var.e;
                if (ei0Var == null || ei0Var.n() || ((z && ((ei0) ne3Var.e).n != 2) || (!((ei0) ne3Var.e).o() && (z || ((ei0) ne3Var.e).m())))) {
                    ne3Var.a = true;
                    if (ne3Var.b) {
                        xg2Var.b();
                    }
                } else {
                    cs6 cs6Var = (cs6) ne3Var.f;
                    cs6Var.getClass();
                    long k = cs6Var.k();
                    if (ne3Var.a) {
                        if (k >= xg2Var.k()) {
                            ne3Var.a = false;
                            if (ne3Var.b) {
                                xg2Var.b();
                            }
                        } else if (xg2Var.c) {
                            xg2Var.a(xg2Var.k());
                            xg2Var.c = false;
                        }
                    }
                    xg2Var.a(k);
                    fn8 j3 = cs6Var.j();
                    if (!j3.equals((fn8) xg2Var.e)) {
                        xg2Var.c(j3);
                        ((k94) ne3Var.d).h.c(16, j3).b();
                    }
                }
                long k2 = ne3Var.k();
                this.n0 = k2;
                long j4 = k2 - fz6Var.p;
                long j5 = this.Y.s;
                if (!this.E.isEmpty() && !this.Y.b.c()) {
                    if (this.q0) {
                        this.q0 = false;
                    }
                    en8 en8Var2 = this.Y;
                    en8Var2.a.b(en8Var2.b.a);
                    int min = Math.min(this.p0, this.E.size());
                    if (min > 0 && this.E.get(min - 1) != null) {
                        odc.d();
                        return;
                    } else {
                        if (min < this.E.size() && this.E.get(min) != null) {
                            odc.d();
                            return;
                        }
                        this.p0 = min;
                    }
                }
                if (this.y.l()) {
                    boolean z2 = !this.Z.d;
                    en8 en8Var3 = this.Y;
                    this.Y = x(en8Var3.b, j4, en8Var3.c, j4, z2, 6);
                } else {
                    en8 en8Var4 = this.Y;
                    en8Var4.s = j4;
                    en8Var4.t = SystemClock.elapsedRealtime();
                }
            }
            this.Y.q = this.H.l.d();
            en8 en8Var5 = this.Y;
            en8Var5.r = o(en8Var5.q);
            en8 en8Var6 = this.Y;
            if (en8Var6.l && en8Var6.e == 3 && t0(en8Var6.a, en8Var6.b)) {
                en8 en8Var7 = this.Y;
                float f2 = 1.0f;
                if (en8Var7.o.a == 1.0f) {
                    ke3 ke3Var = this.J;
                    long l = l(en8Var7.a, en8Var7.b.a, en8Var7.s);
                    long j6 = this.Y.r;
                    if (ke3Var.c != -9223372036854775807L) {
                        long j7 = l - j6;
                        long j8 = ke3Var.m;
                        if (j8 == -9223372036854775807L) {
                            ke3Var.m = j7;
                            ke3Var.n = 0L;
                        } else {
                            ke3Var.m = Math.max(j7, (long) ((j7 * 9.999871E-4f) + (j8 * 0.999f)));
                            ke3Var.n = (long) ((9.999871E-4f * Math.abs(j7 - r9)) + (ke3Var.n * 0.999f));
                        }
                        if (ke3Var.l != -9223372036854775807L) {
                            j = 1000;
                            if (SystemClock.elapsedRealtime() - ke3Var.l < 1000) {
                                f2 = ke3Var.k;
                            }
                        } else {
                            j = 1000;
                        }
                        ke3Var.l = SystemClock.elapsedRealtime();
                        long j9 = (ke3Var.n * 3) + ke3Var.m;
                        if (ke3Var.h > j9) {
                            float T = nkc.T(j);
                            f = 1.0E-7f;
                            long[] jArr = {j9, ke3Var.e, ke3Var.h - (((long) ((ke3Var.k - 1.0f) * T)) + ((long) ((ke3Var.i - 1.0f) * T)))};
                            j2 = jArr[0];
                            for (int i = 1; i < 3; i++) {
                                long j10 = jArr[i];
                                if (j10 > j2) {
                                    j2 = j10;
                                }
                            }
                            ke3Var.h = j2;
                        } else {
                            f = 1.0E-7f;
                            j2 = nkc.j(l - ((long) (Math.max(0.0f, ke3Var.k - 1.0f) / 1.0E-7f)), ke3Var.h, j9);
                            ke3Var.h = j2;
                            long j11 = ke3Var.g;
                            if (j11 != -9223372036854775807L && j2 > j11) {
                                ke3Var.h = j11;
                                j2 = j11;
                            }
                        }
                        long j12 = l - j2;
                        if (Math.abs(j12) < ke3Var.a) {
                            ke3Var.k = 1.0f;
                        } else {
                            f2 = nkc.h((f * j12) + 1.0f, ke3Var.j, ke3Var.i);
                            ke3Var.k = f2;
                        }
                    }
                    if (this.y.j().a != f2) {
                        fn8 fn8Var = new fn8(f2, this.Y.o.b);
                        this.h.g(16);
                        this.y.c(fn8Var);
                        w(this.Y.o, this.y.j().a, false, false);
                    }
                }
            }
        }
    }

    public final void C() {
        boolean c;
        if (y(this.H.l)) {
            fz6 fz6Var = this.H.l;
            long o = o(!fz6Var.e ? 0L : fz6Var.a.e());
            fz6 fz6Var2 = this.H.i;
            long j = t0(this.Y.a, fz6Var.g.a) ? this.J.h : -9223372036854775807L;
            zn8 zn8Var = this.L;
            j0c j0cVar = this.Y.a;
            b57 b57Var = fz6Var.g.a;
            float f = this.y.j().a;
            boolean z = this.Y.l;
            zf6 zf6Var = new zf6(zn8Var, j0cVar, b57Var, o, f, this.d0, j);
            c = this.f.c(zf6Var);
            fz6 fz6Var3 = this.H.i;
            if (!c && fz6Var3.e && o < 500000 && this.x > 0) {
                fz6Var3.a.m(this.Y.s);
                c = this.f.c(zf6Var);
            }
        } else {
            c = false;
        }
        this.f0 = c;
        if (c) {
            fz6 fz6Var4 = this.H.l;
            fz6Var4.getClass();
            qg6 qg6Var = new qg6();
            qg6Var.a = this.n0 - fz6Var4.p;
            float f2 = this.y.j().a;
            g5f.f(f2 > 0.0f || f2 == -3.4028235E38f);
            qg6Var.b = f2;
            long j2 = this.e0;
            g5f.f(j2 >= 0 || j2 == -9223372036854775807L);
            qg6Var.c = j2;
            rg6 rg6Var = new rg6(qg6Var);
            g5f.p(fz6Var4.m == null);
            fz6Var4.a.s(rg6Var);
        }
        x0();
    }

    public final void C0(j0c j0cVar, b57 b57Var, j0c j0cVar2, b57 b57Var2, long j, boolean z) {
        boolean t0 = t0(j0cVar, b57Var);
        Object obj = b57Var.a;
        if (!t0) {
            fn8 fn8Var = b57Var.c() ? fn8.d : this.Y.o;
            ne3 ne3Var = this.y;
            if (ne3Var.j().equals(fn8Var)) {
                return;
            }
            this.h.g(16);
            ne3Var.c(fn8Var);
            w(this.Y.o, fn8Var.a, false, false);
            return;
        }
        g0c g0cVar = this.w;
        int i = j0cVar.g(obj, g0cVar).c;
        i0c i0cVar = this.s;
        j0cVar.n(i, i0cVar);
        gy6 gy6Var = i0cVar.i;
        String str = nkc.a;
        ke3 ke3Var = this.J;
        ke3Var.getClass();
        ke3Var.c = nkc.T(gy6Var.a);
        ke3Var.f = nkc.T(gy6Var.b);
        ke3Var.g = nkc.T(gy6Var.c);
        float f = gy6Var.d;
        if (f == -3.4028235E38f) {
            f = 0.97f;
        }
        ke3Var.j = f;
        float f2 = gy6Var.e;
        if (f2 == -3.4028235E38f) {
            f2 = 1.03f;
        }
        ke3Var.i = f2;
        if (f == 1.0f && f2 == 1.0f) {
            ke3Var.c = -9223372036854775807L;
        }
        ke3Var.a();
        if (j != -9223372036854775807L) {
            ke3Var.d = l(j0cVar, obj, j);
            ke3Var.a();
            return;
        }
        if (!Objects.equals(!j0cVar2.p() ? j0cVar2.m(j0cVar2.g(b57Var2.a, g0cVar).c, i0cVar, 0L).a : null, i0cVar.a) || z) {
            ke3Var.d = -9223372036854775807L;
            ke3Var.a();
        }
    }

    public final void D() {
        hz6 hz6Var = this.H;
        hz6Var.p();
        fz6 fz6Var = hz6Var.m;
        if (fz6Var != null) {
            fr6 fr6Var = fz6Var.a;
            if ((!fz6Var.d || fz6Var.e) && !fr6Var.g()) {
                j0c j0cVar = this.Y.a;
                if (fz6Var.e) {
                    fr6Var.t();
                }
                Iterator it = this.f.o.values().iterator();
                while (it.hasNext()) {
                    if (((le3) it.next()).b) {
                        return;
                    }
                }
                if (!fz6Var.d) {
                    long j = fz6Var.g.b;
                    fz6Var.d = true;
                    fr6Var.p(this, j);
                    return;
                }
                qg6 qg6Var = new qg6();
                qg6Var.a = this.n0 - fz6Var.p;
                float f = this.y.j().a;
                g5f.f(f > 0.0f || f == -3.4028235E38f);
                qg6Var.b = f;
                long j2 = this.e0;
                g5f.f(j2 >= 0 || j2 == -9223372036854775807L);
                qg6Var.c = j2;
                rg6 rg6Var = new rg6(qg6Var);
                g5f.p(fz6Var.m == null);
                fr6Var.s(rg6Var);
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
        h94 h94Var = this.Z;
        en8 en8Var = this.Y;
        boolean z = h94Var.a | (h94Var.b != en8Var);
        h94Var.a = z;
        h94Var.b = en8Var;
        if (z) {
            if (!en8Var.a.p()) {
                en8 en8Var2 = this.Y;
                boolean z2 = en8Var2.a.b(en8Var2.b.a) != -1;
                Locale locale = Locale.US;
                en8 en8Var3 = this.Y;
                g5f.o(String.format(locale, "periodUid %s not found in timeline %s with size %d triggered by msg %d", en8Var3.b.a, en8Var3.a.getClass().getName(), Integer.valueOf(this.Y.a.o()), Integer.valueOf(i)), z2);
            }
            h94 h94Var2 = this.Z;
            a94 a94Var = this.G.b;
            a94Var.j.e(new g04(a94Var, h94Var2, (byte) 9));
            this.Z = new h94(this.Y);
        }
    }

    public final void F(int i) {
        li9 li9Var = this.a[i];
        try {
            fz6 fz6Var = this.H.i;
            fz6Var.getClass();
            ei0 d = li9Var.d(fz6Var);
            d.getClass();
            o0a o0aVar = d.r;
            o0aVar.getClass();
            o0aVar.f();
        } catch (IOException | RuntimeException e) {
            byte b = li9Var.a.b;
            if (b != 3 && b != 5) {
                throw e;
            }
            jac jacVar = this.H.i.o;
            hod.d("ExoPlayerImplInternal", "Disabling track due to error: ".concat(sr4.c(((m94[]) jacVar.d)[i].n())), e);
            jac jacVar2 = new jac((ki9[]) ((ki9[]) jacVar.c).clone(), (m94[]) ((m94[]) jacVar.d).clone(), (lac) jacVar.e, (ay4) jacVar.f);
            ((ki9[]) jacVar2.c)[i] = null;
            ((m94[]) jacVar2.d)[i] = null;
            h(i);
            fz6 fz6Var2 = this.H.i;
            fz6Var2.a(jacVar2, this.Y.s, false, new boolean[fz6Var2.j.length]);
        }
    }

    public final void G(int i, boolean z) {
        boolean[] zArr = this.c;
        if (zArr[i] != z) {
            zArr[i] = z;
            this.O.e(new b94((Object) this, i, z, (byte) 0));
        }
    }

    public final void H() {
        u(this.I.b(), true);
    }

    public final void I(g94 g94Var) {
        j0c b;
        this.Z.a(1);
        int i = g94Var.a;
        int i2 = g94Var.b;
        int i3 = g94Var.c;
        nsa nsaVar = g94Var.d;
        o57 o57Var = this.I;
        ArrayList arrayList = o57Var.c;
        g5f.f(i >= 0 && i <= i2 && i2 <= arrayList.size() && i3 >= 0);
        o57Var.k = nsaVar;
        if (i == i2 || i == i3) {
            b = o57Var.b();
        } else {
            int min = Math.min(i, i3);
            int max = Math.max(((i2 - i) + i3) - 1, i2 - 1);
            int i4 = ((n57) arrayList.get(min)).d;
            nkc.S(i, i2, i3, arrayList);
            while (min <= max) {
                n57 n57Var = (n57) arrayList.get(min);
                n57Var.d = i4;
                i4 += n57Var.a.o.e.o();
                min++;
            }
            b = o57Var.b();
        }
        u(b, false);
    }

    public final void J() {
        this.Z.a(1);
        O(false, false, false, true);
        me3 me3Var = this.f;
        ConcurrentHashMap concurrentHashMap = me3Var.o;
        long id = Thread.currentThread().getId();
        long j = me3Var.p;
        g5f.o("Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper).", j == -1 || j == id);
        me3Var.p = id;
        zn8 zn8Var = this.L;
        le3 le3Var = (le3) concurrentHashMap.get(zn8Var);
        if (le3Var == null) {
            le3 le3Var2 = new le3();
            le3Var2.a = 1;
            concurrentHashMap.put(zn8Var, le3Var2);
        } else {
            le3Var.a++;
        }
        le3 le3Var3 = (le3) concurrentHashMap.get(zn8Var);
        le3Var3.getClass();
        Integer num = (Integer) me3Var.n.get(zn8Var.a);
        int intValue = (num == null || num.intValue() == -1) ? -1 : num.intValue();
        if (intValue == -1) {
            intValue = 13107200;
        }
        le3Var3.c = intValue;
        le3Var3.b = false;
        o0(this.Y.a.p() ? 4 : 2);
        en8 en8Var = this.Y;
        boolean z = en8Var.l;
        A0(this.Q.c(en8Var.e, z), en8Var.n, en8Var.m, z);
        o57 o57Var = this.I;
        ArrayList arrayList = o57Var.c;
        g5f.p(!o57Var.l);
        for (int i = 0; i < arrayList.size(); i++) {
            n57 n57Var = (n57) arrayList.get(i);
            o57Var.e(n57Var);
            o57Var.h.add(n57Var);
        }
        o57Var.l = true;
        this.h.h(2);
    }

    public final void K(st2 st2Var) {
        qwa qwaVar;
        try {
            O(true, false, true, false);
            L();
            me3 me3Var = this.f;
            zn8 zn8Var = this.L;
            ConcurrentHashMap concurrentHashMap = me3Var.o;
            le3 le3Var = (le3) concurrentHashMap.get(zn8Var);
            if (le3Var != null) {
                int i = le3Var.a - 1;
                le3Var.a = i;
                if (i == 0) {
                    concurrentHashMap.remove(zn8Var);
                    me3Var.d();
                }
            }
            if (me3Var.o.isEmpty()) {
                me3Var.p = -1L;
            }
            k10 k10Var = this.Q;
            k10Var.c = null;
            k10Var.a();
            k10Var.b(0);
            uf3 uf3Var = this.d;
            if (uf3Var.h != null) {
                g5f.o("DefaultTrackSelector is accessed on the wrong thread.", Thread.currentThread().equals(uf3Var.h));
            }
            if (Build.VERSION.SDK_INT >= 32 && (qwaVar = uf3Var.i) != null) {
                qwaVar.e();
                uf3Var.i = null;
            }
            uf3Var.a = null;
            uf3Var.b = null;
            o0(1);
        } finally {
            this.h.f();
            this.n.r();
            st2Var.e();
        }
    }

    public final void L() {
        for (int i = 0; i < this.a.length; i++) {
            ei0 ei0Var = this.b[i];
            synchronized (ei0Var.a) {
                ei0Var.J = null;
            }
            li9 li9Var = this.a[i];
            ei0 ei0Var2 = li9Var.a;
            g5f.p(ei0Var2.n == 0);
            ei0Var2.t();
            li9Var.e = false;
            ei0 ei0Var3 = li9Var.c;
            if (ei0Var3 != null) {
                g5f.p(ei0Var3.n == 0);
                ei0Var3.t();
                li9Var.f = false;
            }
        }
    }

    public final void M(int i, int i2, nsa nsaVar) {
        this.Z.a(1);
        o57 o57Var = this.I;
        o57Var.getClass();
        g5f.f(i >= 0 && i <= i2 && i2 <= o57Var.c.size());
        o57Var.k = nsaVar;
        o57Var.f(i, i2);
        u(o57Var.b(), false);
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
        hz6 hz6Var = this.H;
        fz6 fz6Var = hz6Var.i;
        fz6 f2 = hz6Var.f();
        jac jacVar = null;
        fz6 fz6Var2 = fz6Var;
        boolean z2 = true;
        while (fz6Var2 != null && fz6Var2.e) {
            en8 en8Var = this.Y;
            jac j = fz6Var2.j(f, en8Var.a, en8Var.l);
            jac jacVar2 = fz6Var2 == this.H.i ? j : jacVar;
            jac jacVar3 = fz6Var2.o;
            m94[] m94VarArr = (m94[]) j.d;
            boolean z3 = false;
            if (((m94[]) jacVar3.d).length == m94VarArr.length) {
                int i3 = 0;
                while (i3 < m94VarArr.length) {
                    if (j.p(jacVar3, i3)) {
                        i3++;
                        jacVar2 = jacVar2;
                        j = j;
                    }
                }
                jac jacVar4 = jacVar2;
                if (fz6Var2 == f2) {
                    z2 = false;
                }
                fz6Var2 = fz6Var2.m;
                jacVar = jacVar4;
            }
            hz6 hz6Var2 = this.H;
            if (z2) {
                fz6 fz6Var3 = hz6Var2.i;
                boolean z4 = (hz6Var2.s(fz6Var3) & 1) != 0;
                boolean[] zArr = new boolean[this.a.length];
                jacVar2.getClass();
                long a = fz6Var3.a(jacVar2, this.Y.s, z4, zArr);
                en8 en8Var2 = this.Y;
                if (en8Var2.e == 4 || a == en8Var2.s) {
                    z = false;
                } else {
                    z = false;
                    z3 = true;
                }
                en8 en8Var3 = this.Y;
                boolean z5 = z;
                i = 4;
                this.Y = x(en8Var3.b, a, en8Var3.c, en8Var3.d, z3, 5);
                if (z3) {
                    Q(a, true);
                }
                g();
                boolean[] zArr2 = new boolean[this.a.length];
                int i4 = z5;
                while (true) {
                    li9[] li9VarArr = this.a;
                    if (i4 >= li9VarArr.length) {
                        break;
                    }
                    int c = li9VarArr[i4].c();
                    zArr2[i4] = this.a[i4].j();
                    li9 li9Var = this.a[i4];
                    o0a o0aVar = fz6Var3.c[i4];
                    ne3 ne3Var = this.y;
                    long j2 = this.n0;
                    boolean z6 = zArr[i4];
                    ei0 ei0Var = li9Var.a;
                    if (li9.k(ei0Var)) {
                        if (o0aVar != ei0Var.r) {
                            li9Var.a(ei0Var, ne3Var);
                        } else if (z6) {
                            ei0Var.D(j2, z5, true);
                        }
                    }
                    ei0 ei0Var2 = li9Var.c;
                    if (ei0Var2 != null && li9.k(ei0Var2)) {
                        if (o0aVar != ei0Var2.r) {
                            li9Var.a(ei0Var2, ne3Var);
                        } else if (z6) {
                            ei0Var2.D(j2, z5, true);
                        }
                    }
                    if (c - this.a[i4].c() > 0) {
                        G(i4, z5);
                    }
                    this.l0 -= c - this.a[i4].c();
                    i4++;
                }
                k(this.n0, zArr2);
                a0(fz6Var3);
            } else {
                i = 4;
                hz6Var2.s(fz6Var2);
                if (fz6Var2.e) {
                    long max = Math.max(fz6Var2.g.b, this.n0 - fz6Var2.p);
                    if (this.P) {
                        int i5 = 0;
                        while (true) {
                            li9[] li9VarArr2 = this.a;
                            if (i5 < li9VarArr2.length) {
                                if (this.H.k[i5] == fz6Var2 && li9VarArr2[i5].h(fz6Var2)) {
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
                    fz6Var2.a(j, max, false, new boolean[fz6Var2.j.length]);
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
        j0c j0cVar;
        j0c j0cVar2;
        b57 b57Var;
        aac aacVar;
        jac jacVar;
        List list;
        this.h.g(2);
        this.V = false;
        if (this.W != null) {
            this.Z.a(1);
            this.W = null;
        }
        this.r0 = null;
        D0(false, true);
        ne3 ne3Var = this.y;
        ne3Var.b = false;
        xg2 xg2Var = (xg2) ne3Var.c;
        if (xg2Var.c) {
            xg2Var.a(xg2Var.k());
            xg2Var.c = false;
        }
        this.n0 = 1000000000000L;
        for (int i = 0; i < this.a.length; i++) {
            try {
                h(i);
            } catch (RuntimeException | m84 e) {
                hod.d("ExoPlayerImplInternal", "Disable failed.", e);
            }
        }
        this.u0 = -9223372036854775807L;
        if (z) {
            for (li9 li9Var : this.a) {
                try {
                    li9Var.n();
                } catch (RuntimeException e2) {
                    hod.d("ExoPlayerImplInternal", "Reset failed.", e2);
                }
            }
        }
        this.l0 = 0;
        en8 en8Var = this.Y;
        b57 b57Var2 = en8Var.b;
        long j4 = en8Var.s;
        if (!this.Y.b.c()) {
            en8 en8Var2 = this.Y;
            g0c g0cVar = this.w;
            b57 b57Var3 = en8Var2.b;
            j0c j0cVar3 = en8Var2.a;
            if (!j0cVar3.p() && !j0cVar3.g(b57Var3.a, g0cVar).f) {
                j = this.Y.s;
                if (z2) {
                    j2 = j4;
                    j3 = j;
                    z5 = false;
                } else {
                    this.m0 = null;
                    Pair m = m(this.Y.a);
                    b57Var2 = (b57) m.first;
                    long longValue = ((Long) m.second).longValue();
                    z5 = b57Var2.equals(this.Y.b) ? false : true;
                    j2 = longValue;
                    j3 = -9223372036854775807L;
                }
                this.H.b();
                this.f0 = false;
                j0cVar = this.Y.a;
                if (z3 || !(j0cVar instanceof io8)) {
                    j0cVar2 = j0cVar;
                } else {
                    io8 io8Var = (io8) j0cVar;
                    nsa nsaVar = this.I.k;
                    j0c[] j0cVarArr = io8Var.k;
                    j0c[] j0cVarArr2 = new j0c[j0cVarArr.length];
                    for (int i2 = 0; i2 < j0cVarArr.length; i2++) {
                        j0cVarArr2[i2] = new ho8(j0cVarArr[i2]);
                    }
                    j0cVar2 = new io8(j0cVarArr2, io8Var.l, nsaVar);
                    if (b57Var2.b != -1) {
                        j0cVar2.g(b57Var2.a, this.w);
                        int i3 = this.w.c;
                        i0c i0cVar = this.s;
                        j0cVar2.m(i3, i0cVar, 0L);
                        if (i0cVar.a()) {
                            b57Var = new b57(b57Var2.d, b57Var2.a);
                            en8 en8Var3 = this.Y;
                            int i4 = en8Var3.e;
                            m84 m84Var = z4 ? null : en8Var3.f;
                            if (z5) {
                                aacVar = aac.d;
                                jacVar = this.e;
                                zt5 zt5Var = bu5.b;
                                list = dh9.e;
                            } else {
                                aacVar = en8Var3.h;
                                jacVar = en8Var3.i;
                                list = en8Var3.j;
                            }
                            this.Y = new en8(j0cVar2, b57Var, j3, j2, i4, m84Var, false, aacVar, jacVar, list, b57Var, en8Var3.l, en8Var3.m, en8Var3.n, en8Var3.o, j2, 0L, j2, 0L, false);
                            if (z3) {
                                hz6 hz6Var = this.H;
                                if (!hz6Var.q.isEmpty()) {
                                    ArrayList arrayList = new ArrayList();
                                    for (int i5 = 0; i5 < hz6Var.q.size(); i5++) {
                                        ((fz6) hz6Var.q.get(i5)).i();
                                    }
                                    hz6Var.q = arrayList;
                                    hz6Var.m = null;
                                    hz6Var.p();
                                }
                                o57 o57Var = this.I;
                                HashMap hashMap = o57Var.g;
                                for (m57 m57Var : hashMap.values()) {
                                    try {
                                        m57Var.a.p(m57Var.b);
                                    } catch (RuntimeException e3) {
                                        hod.d("MediaSourceList", "Failed to release child source.", e3);
                                    }
                                    bi0 bi0Var = m57Var.a;
                                    l57 l57Var = m57Var.c;
                                    bi0Var.s(l57Var);
                                    m57Var.a.r(l57Var);
                                }
                                hashMap.clear();
                                o57Var.h.clear();
                                o57Var.l = false;
                                return;
                            }
                            return;
                        }
                    }
                }
                b57Var = b57Var2;
                en8 en8Var32 = this.Y;
                int i42 = en8Var32.e;
                if (z4) {
                }
                if (z5) {
                }
                this.Y = new en8(j0cVar2, b57Var, j3, j2, i42, m84Var, false, aacVar, jacVar, list, b57Var, en8Var32.l, en8Var32.m, en8Var32.n, en8Var32.o, j2, 0L, j2, 0L, false);
                if (z3) {
                }
            }
        }
        j = this.Y.c;
        if (z2) {
        }
        this.H.b();
        this.f0 = false;
        j0cVar = this.Y.a;
        if (z3) {
        }
        j0cVar2 = j0cVar;
        b57Var = b57Var2;
        en8 en8Var322 = this.Y;
        int i422 = en8Var322.e;
        if (z4) {
        }
        if (z5) {
        }
        this.Y = new en8(j0cVar2, b57Var, j3, j2, i422, m84Var, false, aacVar, jacVar, list, b57Var, en8Var322.l, en8Var322.m, en8Var322.n, en8Var322.o, j2, 0L, j2, 0L, false);
        if (z3) {
        }
    }

    public final void P() {
        fz6 fz6Var = this.H.i;
        this.c0 = fz6Var != null && fz6Var.g.h && this.b0;
    }

    public final void Q(long j, boolean z) {
        fz6 fz6Var = this.H.i;
        long j2 = j + (fz6Var == null ? 1000000000000L : fz6Var.p);
        this.n0 = j2;
        ((xg2) this.y.c).a(j2);
        for (li9 li9Var : this.a) {
            long j3 = this.n0;
            ei0 d = li9Var.d(fz6Var);
            if (d != null) {
                d.D(j3, false, z);
            }
        }
        for (fz6 fz6Var2 = r0.i; fz6Var2 != null; fz6Var2 = fz6Var2.m) {
            for (m94 m94Var : (m94[]) fz6Var2.o.d) {
                if (m94Var != null) {
                    m94Var.s();
                }
            }
        }
    }

    public final void R(j0c j0cVar, j0c j0cVar2) {
        if (j0cVar.p() && j0cVar2.p()) {
            return;
        }
        ArrayList arrayList = this.E;
        int size = arrayList.size() - 1;
        if (size < 0) {
            Collections.sort(arrayList);
        } else {
            ku2.t(arrayList.get(size));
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
        for (li9 li9Var : this.a) {
            long j3 = this.n0;
            long j4 = this.o0;
            ei0 ei0Var = li9Var.c;
            ei0 ei0Var2 = li9Var.a;
            long g = li9.k(ei0Var2) ? ei0Var2.g(j3, j4) : Long.MAX_VALUE;
            if (ei0Var != null && ei0Var.n != 0) {
                g = Math.min(g, ei0Var.g(j3, j4));
            }
            r2 = Math.min(r2, nkc.i0(g));
        }
        if (this.Y.m()) {
            fz6 fz6Var = this.H.i;
            if ((fz6Var != null ? fz6Var.m : null) != null) {
                if ((nkc.T(r2) * this.Y.o.a) + this.n0 >= r1.e()) {
                    r2 = Math.min(r2, j2);
                }
            }
        }
        this.h.a.sendEmptyMessageAtTime(2, j + r2);
    }

    public final void V(boolean z) {
        b57 b57Var = this.H.i.g.a;
        long X = X(b57Var, this.Y.s, true, false);
        if (X != this.Y.s) {
            en8 en8Var = this.Y;
            this.Y = x(b57Var, X, en8Var.c, en8Var.d, z, 5);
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
    public final void W(j94 j94Var) {
        b57 u;
        boolean z;
        long j;
        long j2;
        boolean z2;
        b57 b57Var;
        long j3;
        long j4;
        long j5;
        long j6;
        en8 en8Var;
        int i;
        long j7;
        int i2;
        long j8;
        b57 b57Var2;
        long j9;
        long X;
        en8 en8Var2;
        b57 b57Var3;
        j0c j0cVar;
        long j10;
        k94 k94Var = this;
        if (k94Var.V) {
            if (k94Var.W != null) {
                k94Var.X++;
                k94Var.Z.a(1);
            }
            k94Var.W = j94Var;
            return;
        }
        k94Var.Z.a(1);
        Pair S = S(k94Var.Y.a, j94Var, true, k94Var.g0, k94Var.h0, k94Var.s, k94Var.w);
        if (S == null) {
            Pair m = k94Var.m(k94Var.Y.a);
            u = (b57) m.first;
            j2 = ((Long) m.second).longValue();
            z = !k94Var.Y.a.p();
            j = -9223372036854775807L;
        } else {
            Object obj = S.first;
            long longValue = ((Long) S.second).longValue();
            long j11 = j94Var.c == -9223372036854775807L ? -9223372036854775807L : longValue;
            hz6 hz6Var = k94Var.H;
            en8 en8Var3 = k94Var.Y;
            u = hz6Var.u(en8Var3, en8Var3.a, obj, longValue, true, false);
            if (u.c()) {
                k94Var.Y.a.g(u.a, k94Var.w);
                if (k94Var.w.e(u.b) == u.c) {
                    k94Var.w.getClass();
                    ga gaVar = ga.c;
                }
                k94Var.w.getClass();
                ga.c.a(u.b).getClass();
                z = true;
                j = Math.max(j11, 0L);
                j2 = 0;
            } else {
                z = j94Var.c == -9223372036854775807L;
                j = j11;
                j2 = longValue;
            }
        }
        try {
            try {
                if (k94Var.Y.a.p()) {
                    k94Var.m0 = j94Var;
                } else {
                    en8 en8Var4 = k94Var.Y;
                    if (S == null) {
                        if (en8Var4.e != 1) {
                            k94Var.o0(4);
                        }
                        k94Var.O(false, true, false, true);
                    } else {
                        try {
                            if (u.equals(en8Var4.b)) {
                                try {
                                    fz6 fz6Var = k94Var.H.i;
                                    if (fz6Var == null || !fz6Var.e || j2 == 0) {
                                        j6 = j2;
                                    } else {
                                        fr6 fr6Var = fz6Var.a;
                                        long j12 = k94Var.s.l;
                                        if (k94Var.U && j12 != -9223372036854775807L) {
                                            k94Var.T.getClass();
                                        }
                                        j6 = fr6Var.i(j2, k94Var.S);
                                    }
                                    if (nkc.i0(j6) == nkc.i0(k94Var.Y.s) && ((i = (en8Var = k94Var.Y).e) == 2 || i == 3)) {
                                        j7 = en8Var.s;
                                        i2 = 2;
                                        j8 = j7;
                                        z2 = z;
                                        b57Var2 = u;
                                        j9 = j;
                                        k94Var.Y = k94Var.x(b57Var2, j7, j9, j8, z2, i2);
                                    }
                                    z2 = z;
                                    b57Var = u;
                                    j5 = j;
                                } catch (Throwable th) {
                                    th = th;
                                    z2 = z;
                                    b57Var = u;
                                    j5 = j;
                                    j3 = j5;
                                    j4 = j2;
                                    k94Var.Y = k94Var.x(b57Var, j4, j3, j4, z2, 2);
                                    throw th;
                                }
                            } else {
                                z2 = z;
                                b57Var = u;
                                j5 = j;
                                j6 = j2;
                            }
                            k94Var.C0(j0cVar, b57Var3, j0cVar, en8Var2.b, j10, true);
                            b57Var2 = b57Var3;
                            j9 = j10;
                            j7 = X;
                            i2 = 2;
                            j8 = j7;
                            k94Var = this;
                            k94Var.Y = k94Var.x(b57Var2, j7, j9, j8, z2, i2);
                        } catch (Throwable th2) {
                            th = th2;
                            b57Var = b57Var3;
                            j3 = j10;
                            j4 = X;
                            k94Var.Y = k94Var.x(b57Var, j4, j3, j4, z2, 2);
                            throw th;
                        }
                        X = k94Var.X(b57Var, j6, k94Var.z(), k94Var.Y.e == 4);
                        z2 |= j2 != X;
                        en8Var2 = k94Var.Y;
                        b57Var3 = b57Var;
                        j0cVar = en8Var2.a;
                        j10 = j5;
                    }
                }
                z2 = z;
                b57Var2 = u;
                j7 = j2;
                j9 = j;
                i2 = 2;
                j8 = j7;
                k94Var = this;
                k94Var.Y = k94Var.x(b57Var2, j7, j9, j8, z2, i2);
            } catch (Throwable th3) {
                th = th3;
                z2 = z;
                b57Var = u;
                j4 = j2;
                j3 = j;
            }
        } catch (Throwable th4) {
            th = th4;
            z2 = z;
            b57Var = u;
            j3 = j;
        }
    }

    public final long X(b57 b57Var, long j, boolean z, boolean z2) {
        hz6 hz6Var;
        byte b;
        w0();
        boolean z3 = true;
        D0(false, true);
        if (z2 || this.Y.e == 3) {
            o0(2);
        }
        fz6 fz6Var = this.H.i;
        fz6 fz6Var2 = fz6Var;
        while (fz6Var2 != null && !b57Var.equals(fz6Var2.g.a)) {
            fz6Var2 = fz6Var2.m;
        }
        if (z || fz6Var != fz6Var2 || (fz6Var2 != null && fz6Var2.p + j < 0)) {
            for (int i = 0; i < this.a.length; i++) {
                h(i);
            }
            this.u0 = -9223372036854775807L;
            if (fz6Var2 != null) {
                while (true) {
                    hz6Var = this.H;
                    if (hz6Var.i == fz6Var2) {
                        break;
                    }
                    hz6Var.a();
                }
                hz6Var.s(fz6Var2);
                fz6Var2.p = 1000000000000L;
                g5f.p(!z());
                k(this.H.d().e(), new boolean[this.a.length]);
                a0(fz6Var2);
            }
        }
        g();
        if (this.U) {
            for (li9 li9Var : this.a) {
                if (li9Var.j() && ((b = li9Var.a.b) == 2 || b == 4)) {
                    this.V = true;
                    break;
                }
            }
        }
        hz6 hz6Var2 = this.H;
        if (fz6Var2 != null) {
            hz6Var2.s(fz6Var2);
            if (!fz6Var2.e) {
                fz6Var2.g = fz6Var2.g.b(j, -9223372036854775807L);
            } else if (fz6Var2.f) {
                if (this.U) {
                    this.T.getClass();
                    if (!this.Y.a.p() && fz6Var2.g.a.equals(this.Y.b)) {
                        long j2 = fz6Var2.p + j;
                        boolean z4 = true;
                        for (li9 li9Var2 : this.a) {
                            if (li9Var2.j()) {
                                ei0 d = li9Var2.d(fz6Var2);
                                z4 &= d != null && d.I(j2);
                            }
                        }
                        if (z4) {
                            fr6 fr6Var = fz6Var2.a;
                            long j3 = this.Y.s;
                            r6a r6aVar = r6a.e;
                            if (fr6Var.i(j3, r6aVar) == fz6Var2.a.i(j, r6aVar)) {
                                z3 = false;
                            }
                        }
                    }
                }
                j = fz6Var2.a.l(j);
                fz6Var2.a.m(j - this.x);
            }
            Q(j, z3);
            C();
        } else {
            hz6Var2.b();
            Q(j, true);
        }
        t(false);
        this.h.h(2);
        return j;
    }

    public final void Y(do8 do8Var) {
        do8Var.getClass();
        gpb gpbVar = this.h;
        if (do8Var.e != this.r) {
            gpbVar.c(15, do8Var).b();
            return;
        }
        synchronized (do8Var) {
        }
        try {
            do8Var.a.d(do8Var.c, do8Var.d);
            do8Var.a(true);
            int i = this.Y.e;
            if (i == 3 || i == 2) {
                gpbVar.h(2);
            }
        } catch (Throwable th) {
            do8Var.a(true);
            throw th;
        }
    }

    public final void Z(do8 do8Var) {
        Looper looper = do8Var.e;
        if (looper.getThread().isAlive()) {
            this.F.a(looper, null).e(new fy3(this, do8Var));
        } else {
            hod.f("TAG", "Trying to send message on a dead thread.");
            do8Var.a(false);
        }
    }

    @Override // dz6
    public final void a(ez6 ez6Var) {
        this.h.c(8, ez6Var).b();
    }

    public final void a0(fz6 fz6Var) {
        for (int i = 0; i < this.a.length; i++) {
            fz6Var.h[i] = true;
        }
    }

    @Override // anc
    public final void b(long j, long j2, sr4 sr4Var, MediaFormat mediaFormat) {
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
    public final void b0(x00 x00Var, boolean z) {
        byte b;
        qwa qwaVar;
        k94 k94Var;
        uf3 uf3Var = this.d;
        if (!uf3Var.j.equals(x00Var)) {
            uf3Var.j = x00Var;
            if (uf3Var.g.A0 && Build.VERSION.SDK_INT >= 32 && (qwaVar = uf3Var.i) != null && qwaVar.b && (k94Var = uf3Var.a) != null) {
                k94Var.h.c(10, null).b();
            }
        }
        if (!z) {
            x00Var = null;
        }
        k10 k10Var = this.Q;
        if (!Objects.equals(k10Var.d, x00Var)) {
            k10Var.d = x00Var;
            if (x00Var != null) {
                int i = x00Var.c;
                b = 3;
                switch (i) {
                    case 0:
                        hod.f("AudioFocusManager", "Specify a proper usage in the audio attributes for audio focus handling. Using AUDIOFOCUS_GAIN by default.");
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
                        j10.p(i, "Unidentified audio usage: ", "AudioFocusManager");
                        break;
                    case 16:
                        b = 4;
                        break;
                }
                k10Var.f = b;
                g5f.e("Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.", b != 1 || b == 0);
            }
            b = 0;
            k10Var.f = b;
            g5f.e("Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.", b != 1 || b == 0);
        }
        en8 en8Var = this.Y;
        boolean z2 = en8Var.l;
        A0(k10Var.c(en8Var.e, z2), en8Var.n, en8Var.m, z2);
    }

    public final void c(f94 f94Var, int i) {
        this.Z.a(1);
        o57 o57Var = this.I;
        if (i == -1) {
            i = o57Var.c.size();
        }
        u(o57Var.a(i, f94Var.a, f94Var.b), false);
    }

    public final void c0(int i) {
        for (li9 li9Var : this.a) {
            ei0 ei0Var = li9Var.a;
            byte b = ei0Var.b;
            if (b == 1 || b == 2) {
                ei0Var.d(10, Integer.valueOf(i));
                ei0 ei0Var2 = li9Var.c;
                if (ei0Var2 != null) {
                    ei0Var2.d(10, Integer.valueOf(i));
                }
            }
        }
    }

    public final void d() {
        for (li9 li9Var : this.a) {
            t2a t2aVar = this.U ? this.T : null;
            li9Var.a.d(18, t2aVar);
            ei0 ei0Var = li9Var.c;
            if (ei0Var != null) {
                ei0Var.d(18, t2aVar);
            }
        }
    }

    public final void d0(boolean z, st2 st2Var) {
        if (this.i0 != z) {
            this.i0 = z;
            if (!z) {
                for (li9 li9Var : this.a) {
                    li9Var.n();
                }
            }
        }
        if (st2Var != null) {
            st2Var.e();
        }
    }

    public final boolean e() {
        if (this.P) {
            for (li9 li9Var : this.a) {
                if (li9Var.g()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void e0(d94 d94Var) {
        for (li9 li9Var : this.a) {
            ei0 ei0Var = li9Var.a;
            if (ei0Var.b == 4) {
                ei0Var.d(23, d94Var);
                ei0 ei0Var2 = li9Var.c;
                if (ei0Var2 != null) {
                    ei0Var2.d(23, d94Var);
                }
            }
        }
    }

    @Override // zfa
    public final void f(aga agaVar) {
        this.h.c(9, (ez6) agaVar).b();
    }

    public final void f0(f94 f94Var) {
        this.Z.a(1);
        int i = f94Var.c;
        nsa nsaVar = f94Var.b;
        ArrayList arrayList = f94Var.a;
        if (i != -1) {
            this.m0 = new j94(new io8(arrayList, nsaVar), f94Var.c, f94Var.d);
        }
        o57 o57Var = this.I;
        ArrayList arrayList2 = o57Var.c;
        o57Var.f(0, arrayList2.size());
        u(o57Var.a(arrayList2.size(), arrayList, nsaVar), false);
    }

    public final void g() {
        ei0 ei0Var;
        if (this.P && e()) {
            for (li9 li9Var : this.a) {
                int c = li9Var.c();
                ne3 ne3Var = this.y;
                if (li9Var.g()) {
                    byte b = li9Var.d;
                    byte b2 = 1;
                    boolean z = b == 5 || b == 2;
                    if (b != 5 && b != 3) {
                        b2 = 0;
                    }
                    if (z) {
                        try {
                            ei0Var = li9Var.a;
                        } catch (RuntimeException e) {
                            hod.d("RendererHolder", "Disable prewarming failed.", e);
                        }
                    } else {
                        ei0Var = li9Var.c;
                        ei0Var.getClass();
                    }
                    li9Var.a(ei0Var, ne3Var);
                    try {
                        li9Var.l(z);
                    } catch (RuntimeException e2) {
                        hod.d("RendererHolder", "Reset prewarming failed.", e2);
                    }
                    li9Var.d = b2;
                }
                this.l0 -= c - li9Var.c();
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
        li9[] li9VarArr = this.a;
        int c = li9VarArr[i].c();
        li9 li9Var = li9VarArr[i];
        ei0 ei0Var = li9Var.a;
        ne3 ne3Var = this.y;
        li9Var.a(ei0Var, ne3Var);
        ei0 ei0Var2 = li9Var.c;
        if (ei0Var2 != null) {
            byte b = li9Var.d;
            boolean z = true;
            if (b != 5 && b != 1 && b != 3) {
                z = false;
            }
            li9Var.a(ei0Var2, ne3Var);
            li9Var.l(false);
            if (z) {
                ei0 ei0Var3 = li9Var.a;
                ei0Var2.getClass();
                ei0Var2.d(17, ei0Var3);
            }
        }
        li9Var.d = (byte) 0;
        G(i, false);
        this.l0 -= c;
    }

    public final void h0(fn8 fn8Var) {
        this.h.g(16);
        ne3 ne3Var = this.y;
        ne3Var.c(fn8Var);
        fn8 j = ne3Var.j();
        w(j, j.a, true, true);
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i;
        gpb gpbVar;
        int i2;
        fz6 fz6Var;
        b57 b57Var;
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
                    W((j94) message.obj);
                    break;
                case 4:
                    h0((fn8) message.obj);
                    break;
                case 5:
                    this.S = (r6a) message.obj;
                    break;
                case 6:
                    v0(false, true);
                    break;
                case 7:
                    K((st2) message.obj);
                    return true;
                case 8:
                    v((ez6) message.obj);
                    break;
                case 9:
                    r((ez6) message.obj);
                    break;
                case 10:
                    this.d.i((iac) message.obj);
                    N();
                    break;
                case 11:
                    j0(message.arg1);
                    break;
                case 12:
                    m0(message.arg1 != 0);
                    break;
                case 13:
                    d0(message.arg1 != 0, (st2) message.obj);
                    break;
                case 14:
                    Y((do8) message.obj);
                    break;
                case 15:
                    Z((do8) message.obj);
                    break;
                case 16:
                    fn8 fn8Var = (fn8) message.obj;
                    w(fn8Var, fn8Var.a, true, false);
                    break;
                case 17:
                    f0((f94) message.obj);
                    break;
                case 18:
                    c((f94) message.obj, message.arg1);
                    break;
                case 19:
                    I((g94) message.obj);
                    break;
                case 20:
                    M(message.arg1, message.arg2, (nsa) message.obj);
                    break;
                case 21:
                    n0((nsa) message.obj);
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
                    i0((o84) message.obj);
                    break;
                case 29:
                    J();
                    break;
                case ru7.S /* 30 */:
                    Pair pair = (Pair) message.obj;
                    q0(pair.first, (st2) pair.second);
                    break;
                case 31:
                    b0((x00) message.obj, message.arg1 != 0);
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
                    p0((anc) message.obj);
                    break;
                case 36:
                    k0(((Boolean) message.obj).booleanValue());
                    break;
                case 37:
                    this.V = false;
                    j94 j94Var = this.W;
                    if (j94Var != null) {
                        W(j94Var);
                        this.W = null;
                        break;
                    }
                    break;
                case 38:
                    l0((t2a) message.obj);
                    break;
                case 39:
                    e0((d94) message.obj);
                    break;
                case 40:
                    c0(message.arg1);
                    break;
                default:
                    return false;
            }
        } catch (RuntimeException e) {
            m84 m84Var = new m84(2, e, ((e instanceof IllegalStateException) || (e instanceof IllegalArgumentException)) ? 1004 : 1000);
            hod.d("ExoPlayerImplInternal", "Playback error", m84Var);
            v0(true, false);
            this.Y = this.Y.f(m84Var);
        } catch (m84 e2) {
            e = e2;
            byte b = e.d;
            hz6 hz6Var = this.H;
            if (b == 1 && e.r == null) {
                li9 li9Var = this.a[e.f];
                fz6 fz6Var2 = hz6Var.i;
                while (true) {
                    if (fz6Var2 == null) {
                        fz6Var2 = hz6Var.d();
                        break;
                    }
                    if (li9Var.i(fz6Var2)) {
                        break;
                    }
                    fz6Var2 = fz6Var2.m;
                }
                if (fz6Var2 != null) {
                    e = e.a(fz6Var2.g.a);
                }
            }
            int i4 = e.f;
            byte b2 = e.d;
            gpb gpbVar2 = this.h;
            if (b2 == 1 && (b57Var = e.r) != null && A(i4, b57Var)) {
                this.v0 = true;
                g();
                fz6 k = hz6Var.k(i4);
                fz6 fz6Var3 = hz6Var.i;
                if (fz6Var3 != k) {
                    while (fz6Var3 != null) {
                        fz6 fz6Var4 = fz6Var3.m;
                        if (fz6Var4 == k) {
                            break;
                        }
                        fz6Var3 = fz6Var4;
                    }
                }
                hz6Var.s(fz6Var3);
                if (this.Y.e != 4) {
                    C();
                    gpbVar2.h(2);
                }
            } else {
                m84 m84Var2 = this.r0;
                if (m84Var2 != null) {
                    m84Var2.addSuppressed(e);
                    e = this.r0;
                }
                if (e.d != 1 || hz6Var.i == hz6Var.f()) {
                    gpbVar = gpbVar2;
                } else {
                    fz6 fz6Var5 = hz6Var.i;
                    while (true) {
                        if (fz6Var5 == null) {
                            fz6Var5 = hz6Var.d();
                            break;
                        }
                        if (fz6Var5.g.a.equals(e.r)) {
                            break;
                        }
                        fz6Var5 = fz6Var5.m;
                    }
                    while (true) {
                        fz6Var = hz6Var.i;
                        if (fz6Var == fz6Var5) {
                            break;
                        }
                        hz6Var.a();
                    }
                    g5f.k(fz6Var);
                    E(message.what);
                    gz6 gz6Var = fz6Var.g;
                    b57 b57Var2 = gz6Var.a;
                    long j = gz6Var.b;
                    gpbVar = gpbVar2;
                    this.Y = x(b57Var2, j, gz6Var.d, j, true, 0);
                }
                if (e.s && (this.r0 == null || (i2 = e.a) == 5004 || i2 == 5003)) {
                    hod.g("ExoPlayerImplInternal", "Recoverable renderer error", e);
                    if (this.r0 == null) {
                        this.r0 = e;
                    }
                    fpb c = gpbVar.c(25, e);
                    Handler handler = gpbVar.a;
                    Message message2 = c.a;
                    message2.getClass();
                    handler.sendMessageAtFrontOfQueue(message2);
                    c.a();
                } else {
                    hod.d("ExoPlayerImplInternal", "Playback error", e);
                    v0(true, false);
                    this.Y = this.Y.f(e);
                }
            }
        } catch (r58 e3) {
            boolean z2 = e3.a;
            byte b3 = e3.b;
            if (b3 == 1) {
                i = z2 ? 3001 : 3003;
            } else {
                if (b3 == 4) {
                    i = z2 ? 3002 : 3004;
                }
                s(e3, r3);
            }
            r3 = i;
            s(e3, r3);
        } catch (r93 e4) {
            s(e4, e4.a);
        } catch (rt3 e5) {
            s(e5, e5.a);
        } catch (ti0 e6) {
            s(e6, 1002);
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
    
        if (((long) ((r4.e() - r30.n0) / r30.y.j().a)) <= r18) goto L151;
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
        en8 en8Var;
        long j3;
        boolean z4;
        boolean z5;
        long j4;
        boolean z6;
        boolean z7;
        en8 en8Var2;
        int i2;
        byte b;
        long j5;
        gz6 e;
        fz6 fz6Var;
        long j6;
        int i3;
        fz6 d;
        fz6 d2;
        byte b2;
        li9[] li9VarArr;
        hz6 hz6Var;
        boolean z8;
        fz6 fz6Var2;
        fz6 fz6Var3;
        int i4;
        fz6 a;
        boolean z9;
        byte b3;
        int i5;
        int i6;
        int i7;
        boolean z10;
        fz6[] fz6VarArr;
        byte b4;
        fz6 fz6Var4;
        byte b5;
        byte b6;
        fz6 c;
        fz6 fz6Var5;
        boolean z11;
        jac jacVar;
        long j7;
        boolean z12;
        this.F.getClass();
        long uptimeMillis = SystemClock.uptimeMillis();
        this.h.g(2);
        en8 en8Var3 = this.Y;
        int i8 = en8Var3.e;
        if (i8 == 1 || i8 == 4) {
            return;
        }
        int i9 = 0;
        if (en8Var3.a.p() || !this.I.l) {
            j = uptimeMillis;
            i = 5;
        } else {
            this.H.r(this.n0);
            hz6 hz6Var2 = this.H;
            fz6 fz6Var6 = hz6Var2.l;
            if (fz6Var6 == null || (!fz6Var6.g.i && fz6Var6.g() && hz6Var2.l.g.e != -9223372036854775807L && hz6Var2.n < 100)) {
                hz6 hz6Var3 = this.H;
                long j8 = this.n0;
                en8 en8Var4 = this.Y;
                j5 = -9223372036854775807L;
                fz6 fz6Var7 = hz6Var3.l;
                if (fz6Var7 == null) {
                    j = uptimeMillis;
                    e = hz6Var3.h(en8Var4.a, en8Var4.b, en8Var4.c, en8Var4.s, -9223372036854775807L);
                } else {
                    j = uptimeMillis;
                    e = hz6Var3.e(en8Var4.a, fz6Var7, j8);
                }
                if (e != null) {
                    hz6 hz6Var4 = this.H;
                    fz6 fz6Var8 = hz6Var4.l;
                    long j9 = fz6Var8 == null ? 1000000000000L : (fz6Var8.p + fz6Var8.g.e) - e.b;
                    int i10 = 0;
                    while (true) {
                        if (i10 >= hz6Var4.q.size()) {
                            fz6Var = null;
                            break;
                        }
                        gz6 gz6Var = ((fz6) hz6Var4.q.get(i10)).g;
                        long j10 = gz6Var.e;
                        long j11 = e.e;
                        if ((j10 == -9223372036854775807L || j10 == j11) && gz6Var.b == e.b && gz6Var.a.equals(e.a)) {
                            fz6Var = (fz6) hz6Var4.q.remove(i10);
                            break;
                        }
                        i10++;
                    }
                    if (fz6Var == null) {
                        k94 k94Var = (k94) hz6Var4.e.b;
                        ei0[] ei0VarArr = k94Var.b;
                        uf3 uf3Var = k94Var.d;
                        me3 me3Var = k94Var.f;
                        zn8 zn8Var = k94Var.L;
                        me3Var.getClass();
                        x27 x27Var = new x27(me3Var, zn8Var);
                        o57 o57Var = k94Var.I;
                        jac jacVar2 = k94Var.e;
                        k94Var.t0.getClass();
                        fz6Var = new fz6(ei0VarArr, j9, uf3Var, x27Var, o57Var, e, jacVar2);
                    } else {
                        fz6Var.g = e;
                        fz6Var.p = j9;
                    }
                    fz6 fz6Var9 = hz6Var4.l;
                    if (fz6Var9 == null) {
                        hz6Var4.i = fz6Var;
                        Arrays.fill(hz6Var4.j, fz6Var);
                        Arrays.fill(hz6Var4.k, fz6Var);
                    } else if (fz6Var != fz6Var9.m) {
                        fz6Var9.b();
                        fz6Var9.m = fz6Var;
                        fz6Var9.c();
                    }
                    hz6Var4.o = null;
                    hz6Var4.l = fz6Var;
                    hz6Var4.n++;
                    hz6Var4.q();
                    if (!fz6Var.d) {
                        long j12 = e.b;
                        fz6Var.d = true;
                        fz6Var.a.p(this, j12);
                    } else if (fz6Var.e) {
                        this.h.c(8, fz6Var.a).b();
                    }
                    if (this.H.i == fz6Var) {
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
            hz6 hz6Var5 = this.H;
            long j13 = 10000000;
            if (!this.c0 && this.P && !this.v0 && !e() && (c = hz6Var5.c()) != null && c == hz6Var5.d() && (fz6Var5 = c.m) != null && (z11 = fz6Var5.e)) {
                g5f.p(z11);
                if (((long) ((fz6Var5.e() - this.n0) / this.y.j().a)) > 10000000) {
                    j6 = 10000000;
                    i3 = 0;
                } else {
                    int i11 = 0;
                    while (true) {
                        fz6[] fz6VarArr2 = hz6Var5.k;
                        if (i11 >= fz6VarArr2.length) {
                            break;
                        }
                        fz6 fz6Var10 = fz6VarArr2[i11];
                        fz6Var10.getClass();
                        fz6VarArr2[i11] = fz6Var10.m;
                        hz6Var5.q();
                        i11++;
                    }
                    li9[] li9VarArr2 = this.a;
                    i9 = 0;
                    fz6 c2 = hz6Var5.c();
                    if (c2 != null) {
                        jac jacVar3 = c2.o;
                        boolean z13 = false;
                        while (i9 < li9VarArr2.length) {
                            if (jacVar3.q(i9)) {
                                li9 li9Var = li9VarArr2[i9];
                                if (li9Var.c == null || li9Var.g()) {
                                    jacVar = jacVar3;
                                    j7 = j13;
                                    z12 = false;
                                } else {
                                    li9 li9Var2 = li9VarArr2[i9];
                                    g5f.p(!li9Var2.g());
                                    if (li9.k(li9Var2.a)) {
                                        li9Var2.d = (byte) 4;
                                    } else {
                                        ei0 ei0Var = li9Var2.c;
                                        if (ei0Var != null && ei0Var.n != 0) {
                                            li9Var2.d = (byte) 5;
                                        } else if (li9Var2.d == 0) {
                                            li9Var2.d = (byte) 2;
                                        } else {
                                            li9Var2.d = (byte) 3;
                                        }
                                    }
                                    jacVar = jacVar3;
                                    j7 = j13;
                                    z12 = false;
                                    j(c2, i9, false, c2.e());
                                }
                            } else {
                                jacVar = jacVar3;
                                j7 = j13;
                                z12 = z13;
                            }
                            i9++;
                            z13 = z12;
                            jacVar3 = jacVar;
                            j13 = j7;
                        }
                        j6 = j13;
                        boolean z14 = z13;
                        i3 = z14;
                        if (e()) {
                            this.u0 = c2.a.o();
                            i3 = z14;
                            if (!c2.g()) {
                                hz6Var5.s(c2);
                                t(z14);
                                C();
                                i3 = z14;
                            }
                        }
                    }
                }
                boolean z15 = this.P;
                li9[] li9VarArr3 = this.a;
                hz6 hz6Var6 = this.H;
                d = hz6Var6.d();
                if (d != null) {
                    if (d.m != null && !this.c0) {
                        fz6 d3 = hz6Var6.d();
                        if (d3.e) {
                            li9[] li9VarArr4 = this.a;
                            int length = li9VarArr4.length;
                            int i12 = i3;
                            while (true) {
                                if (i12 < length) {
                                    li9 li9Var3 = li9VarArr4[i12];
                                    if (!li9Var3.e(d3, li9Var3.a) || !li9Var3.e(d3, li9Var3.c)) {
                                        break;
                                    } else {
                                        i12++;
                                    }
                                } else if (!e() || hz6Var6.c() != hz6Var6.d()) {
                                    fz6 fz6Var11 = d.m;
                                    if (fz6Var11.e || this.n0 >= fz6Var11.e()) {
                                        boolean z16 = d.m.e;
                                        if (z16) {
                                            g5f.p(z16);
                                        }
                                        jac jacVar4 = d.o;
                                        int i13 = i3;
                                        while (true) {
                                            fz6VarArr = hz6Var6.j;
                                            if (i13 >= fz6VarArr.length) {
                                                break;
                                            }
                                            fz6[] fz6VarArr3 = hz6Var6.k;
                                            fz6 fz6Var12 = fz6VarArr3[i13];
                                            fz6 fz6Var13 = fz6VarArr[i13];
                                            if (fz6Var12 == fz6Var13) {
                                                fz6Var13.getClass();
                                                fz6VarArr3[i13] = fz6Var13.m;
                                            }
                                            fz6 fz6Var14 = fz6VarArr[i13];
                                            fz6Var14.getClass();
                                            fz6VarArr[i13] = fz6Var14.m;
                                            hz6Var6.q();
                                            fz6VarArr[i13].getClass();
                                            i13++;
                                        }
                                        fz6 fz6Var15 = fz6VarArr[i3];
                                        fz6Var15.getClass();
                                        jac jacVar5 = fz6Var15.o;
                                        j0c j0cVar = this.Y.a;
                                        long j14 = j5;
                                        C0(j0cVar, fz6Var15.g.a, j0cVar, d.g.a, -9223372036854775807L, false);
                                        if (fz6Var15.e && ((z15 && this.u0 != j14) || fz6Var15.a.o() != j14)) {
                                            this.u0 = j14;
                                            boolean z17 = z15 && !this.v0;
                                            if (z17) {
                                                int i14 = 0;
                                                while (true) {
                                                    if (i14 >= li9VarArr3.length) {
                                                        break;
                                                    }
                                                    boolean q = jacVar5.q(i14);
                                                    m94[] m94VarArr = (m94[]) jacVar5.d;
                                                    if (q && li9VarArr3[i14].a.b != -2 && !tl7.a(m94VarArr[i14].n().t, m94VarArr[i14].n().l) && !li9VarArr3[i14].g()) {
                                                        z17 = false;
                                                        break;
                                                    }
                                                    i14++;
                                                }
                                            }
                                            if (!z17) {
                                                long e2 = fz6Var15.e();
                                                int length2 = li9VarArr3.length;
                                                int i15 = 0;
                                                while (i15 < length2) {
                                                    li9 li9Var4 = li9VarArr3[i15];
                                                    ei0 ei0Var2 = li9Var4.c;
                                                    ei0 ei0Var3 = li9Var4.a;
                                                    if (li9.k(ei0Var3) && (b6 = li9Var4.d) != 5 && b6 != 2) {
                                                        li9.o(ei0Var3, e2);
                                                    }
                                                    if (ei0Var2 == null || ei0Var2.n == 0 || (b5 = li9Var4.d) == 4 || b5 == 3) {
                                                        fz6Var4 = fz6Var15;
                                                    } else {
                                                        fz6Var4 = fz6Var15;
                                                        li9.o(ei0Var2, e2);
                                                    }
                                                    i15++;
                                                    fz6Var15 = fz6Var4;
                                                }
                                                fz6 fz6Var16 = fz6Var15;
                                                if (!fz6Var16.g()) {
                                                    hz6Var6.s(fz6Var16);
                                                    t(false);
                                                    C();
                                                }
                                            }
                                        }
                                        for (li9 li9Var5 : li9VarArr3) {
                                            long e3 = fz6Var15.e();
                                            ei0 ei0Var4 = li9Var5.a;
                                            int i16 = li9Var5.b;
                                            boolean q2 = jacVar4.q(i16);
                                            boolean q3 = jacVar5.q(i16);
                                            ei0 ei0Var5 = li9Var5.c;
                                            if (ei0Var5 == null || (b4 = li9Var5.d) == 4 || b4 == 3 || (b4 == 0 && li9.k(ei0Var4))) {
                                                ei0Var5 = ei0Var4;
                                            }
                                            if (q2 && !ei0Var5.E) {
                                                boolean z18 = ei0Var4.b == -2;
                                                ki9 ki9Var = ((ki9[]) jacVar4.c)[i16];
                                                ki9 ki9Var2 = ((ki9[]) jacVar5.c)[i16];
                                                if (!q3 || !Objects.equals(ki9Var2, ki9Var) || z18 || li9Var5.g()) {
                                                    li9.o(ei0Var5, e3);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else if (d.g.i || this.c0) {
                        for (li9 li9Var6 : li9VarArr3) {
                            if (li9Var6.i(d)) {
                                ei0 d4 = li9Var6.d(d);
                                d4.getClass();
                                if (d4.m()) {
                                    long j15 = d.g.e;
                                    long j16 = (j15 == j5 || j15 == Long.MIN_VALUE) ? j5 : j15 + d.p;
                                    ei0 d5 = li9Var6.d(d);
                                    d5.getClass();
                                    li9.o(d5, j16);
                                }
                            }
                        }
                    }
                }
                hz6 hz6Var7 = this.H;
                d2 = hz6Var7.d();
                if (d2 != null && hz6Var7.i != d2) {
                    for (i7 = 0; i7 < this.a.length; i7++) {
                        if (!d2.h[i7]) {
                            fz6 d6 = hz6Var7.d();
                            jac jacVar6 = d6.o;
                            li9[] li9VarArr5 = this.a;
                            boolean z19 = true;
                            for (li9 li9Var7 : li9VarArr5) {
                                int c3 = li9Var7.c();
                                ne3 ne3Var = this.y;
                                int m = li9Var7.m(li9Var7.a, d6, jacVar6, ne3Var);
                                int m2 = li9Var7.m(li9Var7.c, d6, jacVar6, ne3Var);
                                if (m == 1) {
                                    m = m2;
                                }
                                if ((m & 2) != 0 && (z10 = this.k0) && z10) {
                                    this.k0 = false;
                                    if (this.Y.p) {
                                        this.h.h(2);
                                    }
                                }
                                this.l0 -= c3 - li9Var7.c();
                                z19 &= (m & 1) != 0;
                            }
                            if (z19) {
                                for (int i17 = 0; i17 < li9VarArr5.length; i17++) {
                                    if (jacVar6.q(i17) && !li9VarArr5[i17].i(d6)) {
                                        j(d6, i17, false, d6.e());
                                    }
                                }
                            }
                            b2 = 3;
                            if (z19) {
                                a0(hz6Var7.d());
                            }
                            li9VarArr = this.a;
                            hz6Var = this.H;
                            z8 = false;
                            loop9: while (s0() && !this.c0 && (fz6Var2 = hz6Var.i) != null && (fz6Var3 = fz6Var2.m) != null && this.n0 >= fz6Var3.e()) {
                                for (i4 = 0; i4 < this.a.length; i4++) {
                                    if (!fz6Var3.h[i4]) {
                                        break loop9;
                                    }
                                }
                                if (z8) {
                                    E(-1);
                                }
                                this.v0 = false;
                                a = hz6Var.a();
                                a.getClass();
                                if (this.Y.b.a.equals(a.g.a.a)) {
                                    b57 b57Var = this.Y.b;
                                    if (b57Var.b == -1) {
                                        b57 b57Var2 = a.g.a;
                                        if (b57Var2.b == -1 && b57Var.e != b57Var2.e) {
                                            z9 = true;
                                            gz6 gz6Var2 = a.g;
                                            b57 b57Var3 = gz6Var2.a;
                                            boolean z20 = z9;
                                            long j17 = gz6Var2.b;
                                            b3 = b2;
                                            this.Y = x(b57Var3, j17, gz6Var2.d, j17, !z20, 0);
                                            P();
                                            B0();
                                            for (i5 = 0; i5 < li9VarArr.length; i5++) {
                                                if ((!this.P ? false : this.a[i5].g()) && a == hz6Var.k[i5]) {
                                                    li9 li9Var8 = li9VarArr[i5];
                                                    byte b7 = li9Var8.d;
                                                    if (b7 == 4 || b7 == 5) {
                                                        boolean z21 = b7 == 5;
                                                        ei0 ei0Var6 = li9Var8.a;
                                                        ei0 ei0Var7 = li9Var8.c;
                                                        if (z21) {
                                                            ei0Var7.getClass();
                                                            ei0Var7.d(17, ei0Var6);
                                                        } else {
                                                            ei0Var7.getClass();
                                                            ei0Var6.d(17, ei0Var7);
                                                        }
                                                        li9Var8.d = li9Var8.d == 5 ? (byte) 0 : (byte) 1;
                                                    } else if (b7 == 2) {
                                                        li9Var8.d = (byte) 0;
                                                    } else if (b7 == b3) {
                                                        li9Var8.d = (byte) 1;
                                                    }
                                                }
                                            }
                                            if (this.Y.e == b3) {
                                                u0();
                                            }
                                            jac jacVar7 = hz6Var.i.o;
                                            for (i6 = 0; i6 < li9VarArr.length; i6++) {
                                                if (jacVar7.q(i6)) {
                                                    li9 li9Var9 = li9VarArr[i6];
                                                    ei0 ei0Var8 = li9Var9.c;
                                                    ei0 ei0Var9 = li9Var9.a;
                                                    if (li9.k(ei0Var9)) {
                                                        ei0Var9.f();
                                                    } else if (ei0Var8 != null && ei0Var8.n != 0) {
                                                        ei0Var8.f();
                                                    }
                                                }
                                            }
                                            b2 = b3;
                                            z8 = true;
                                        }
                                    }
                                }
                                z9 = false;
                                gz6 gz6Var22 = a.g;
                                b57 b57Var32 = gz6Var22.a;
                                boolean z202 = z9;
                                long j172 = gz6Var22.b;
                                b3 = b2;
                                this.Y = x(b57Var32, j172, gz6Var22.d, j172, !z202, 0);
                                P();
                                B0();
                                while (i5 < li9VarArr.length) {
                                }
                                if (this.Y.e == b3) {
                                }
                                jac jacVar72 = hz6Var.i.o;
                                while (i6 < li9VarArr.length) {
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
                li9VarArr = this.a;
                hz6Var = this.H;
                z8 = false;
                loop9: while (s0()) {
                    while (i4 < this.a.length) {
                    }
                    if (z8) {
                    }
                    this.v0 = false;
                    a = hz6Var.a();
                    a.getClass();
                    if (this.Y.b.a.equals(a.g.a.a)) {
                    }
                    z9 = false;
                    gz6 gz6Var222 = a.g;
                    b57 b57Var322 = gz6Var222.a;
                    boolean z2022 = z9;
                    long j1722 = gz6Var222.b;
                    b3 = b2;
                    this.Y = x(b57Var322, j1722, gz6Var222.d, j1722, !z2022, 0);
                    P();
                    B0();
                    while (i5 < li9VarArr.length) {
                    }
                    if (this.Y.e == b3) {
                    }
                    jac jacVar722 = hz6Var.i.o;
                    while (i6 < li9VarArr.length) {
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
            li9[] li9VarArr32 = this.a;
            hz6 hz6Var62 = this.H;
            d = hz6Var62.d();
            if (d != null) {
            }
            hz6 hz6Var72 = this.H;
            d2 = hz6Var72.d();
            if (d2 != null) {
                while (i7 < this.a.length) {
                }
            }
            b2 = 3;
            li9VarArr = this.a;
            hz6Var = this.H;
            z8 = false;
            loop9: while (s0()) {
            }
            i = 5;
            this.t0.getClass();
        }
        fz6 fz6Var17 = this.H.i;
        long j18 = j;
        if (fz6Var17 == null) {
            U(j18);
            return;
        }
        Trace.beginSection("doSomeWork");
        B0();
        if (fz6Var17.e) {
            this.F.getClass();
            this.o0 = nkc.T(SystemClock.elapsedRealtime());
            fz6Var17.a.m(this.Y.s - this.x);
            int i18 = 0;
            boolean z22 = false;
            z = true;
            z2 = true;
            while (true) {
                li9[] li9VarArr6 = this.a;
                if (i18 >= li9VarArr6.length) {
                    break;
                }
                li9 li9Var10 = li9VarArr6[i18];
                if (li9Var10.c() == 0) {
                    G(i18, false);
                } else {
                    long j19 = this.n0;
                    long j20 = this.o0;
                    ei0 ei0Var10 = li9Var10.c;
                    ei0 ei0Var11 = li9Var10.a;
                    if (li9.k(ei0Var11)) {
                        ei0Var11.B(j19, j20);
                    }
                    if (ei0Var10 != null && ei0Var10.n != 0) {
                        ei0Var10.B(j19, j20);
                    }
                    boolean z23 = z2 && li9Var10.f();
                    boolean z24 = (this.V && li9Var10.j() && ((b = li9Var10.a.b) == 2 || b == 4) && !li9Var10.f()) ? true : z22;
                    ei0 d7 = li9Var10.d(fz6Var17);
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
            fz6Var17.a.k();
            z = true;
            z2 = true;
        }
        long j21 = fz6Var17.g.e;
        if (z2 && fz6Var17.e) {
            j2 = -9223372036854775807L;
            if (j21 == -9223372036854775807L || j21 <= this.Y.s) {
                z3 = true;
                if (z3 && this.c0) {
                    this.c0 = false;
                    int i19 = this.Y.n;
                    this.Z.a(0);
                    A0(this.Q.c(this.Y.e, false), i19, i, false);
                }
                if (z3 || !fz6Var17.g.i) {
                    en8Var = this.Y;
                    if (en8Var.e != 2) {
                        hz6 hz6Var8 = this.H;
                        if (this.l0 == 0) {
                            z6 = B();
                            j3 = j2;
                        } else {
                            if (z) {
                                if (en8Var.g) {
                                    fz6 fz6Var18 = hz6Var8.i;
                                    long j22 = t0(en8Var.a, fz6Var18.g.a) ? this.J.h : j2;
                                    fz6 fz6Var19 = hz6Var8.l;
                                    boolean z26 = fz6Var19.g() && fz6Var19.g.i;
                                    boolean z27 = fz6Var19.g.a.c() && !fz6Var19.e;
                                    if (!z26 && !z27) {
                                        long o = o(fz6Var19.d());
                                        me3 me3Var2 = this.f;
                                        zn8 zn8Var2 = this.L;
                                        j0c j0cVar2 = this.Y.a;
                                        b57 b57Var4 = fz6Var18.g.a;
                                        float f = this.y.j().a;
                                        j3 = j2;
                                        boolean z28 = this.Y.l;
                                        boolean z29 = this.d0;
                                        me3Var2.getClass();
                                        long j23 = j22;
                                        hy6 hy6Var = j0cVar2.m(j0cVar2.g(b57Var4.a, me3Var2.b).c, me3Var2.a, 0L).b.b;
                                        if (hy6Var != null) {
                                            String scheme = hy6Var.a.getScheme();
                                            if (TextUtils.isEmpty(scheme) || me3.q.contains(scheme)) {
                                                z5 = true;
                                                long H = nkc.H(o, f);
                                                j4 = !z29 ? z5 ? me3Var2.k : me3Var2.j : z5 ? me3Var2.i : me3Var2.h;
                                                if (j23 != j3) {
                                                    j4 = Math.min(j23 / 2, j4);
                                                }
                                                if (j4 > 0 && H < j4) {
                                                    if (!(!z5 ? me3Var2.l : false)) {
                                                        int b8 = me3Var2.b(zn8Var2);
                                                        le3 le3Var = (le3) me3Var2.o.get(zn8Var2);
                                                        le3Var.getClass();
                                                    }
                                                }
                                                z6 = true;
                                            }
                                        }
                                        z5 = false;
                                        long H2 = nkc.H(o, f);
                                        if (!z29) {
                                        }
                                        if (j23 != j3) {
                                        }
                                        if (j4 > 0) {
                                            if (!(!z5 ? me3Var2.l : false)) {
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
                                ne3 ne3Var2 = this.y;
                                z4 = true;
                                ne3Var2.b = true;
                                ((xg2) ne3Var2.c).b();
                                u0();
                                if (this.Y.e == 2) {
                                    int i20 = 0;
                                    while (true) {
                                        li9[] li9VarArr7 = this.a;
                                        if (i20 >= li9VarArr7.length) {
                                            break;
                                        }
                                        if (li9VarArr7[i20].i(fz6Var17)) {
                                            F(i20);
                                        }
                                        i20++;
                                    }
                                    en8 en8Var5 = this.Y;
                                    if (!en8Var5.g && en8Var5.r < 500000 && y(this.H.l) && s0()) {
                                        long j24 = this.s0;
                                        epb epbVar = this.F;
                                        if (j24 == -9223372036854775807L) {
                                            epbVar.getClass();
                                            this.s0 = SystemClock.elapsedRealtime();
                                        } else {
                                            epbVar.getClass();
                                            if (SystemClock.elapsedRealtime() - this.s0 >= 4000) {
                                                throw new hmb(0, 4000);
                                            }
                                        }
                                        boolean z30 = (s0() || this.Y.e != 3) ? false : z4;
                                        z7 = (!this.k0 && this.j0 && z30) ? z4 : false;
                                        en8Var2 = this.Y;
                                        if (en8Var2.p != z7) {
                                            en8Var2 = en8Var2.i(z7);
                                            this.Y = en8Var2;
                                        }
                                        this.j0 = false;
                                        if (!z7 && (i2 = en8Var2.e) != 4 && (z30 || i2 == 2 || (i2 == 3 && this.l0 != 0))) {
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
                                en8Var2 = this.Y;
                                if (en8Var2.p != z7) {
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
                            for (fz6 fz6Var20 = this.H.i; fz6Var20 != null; fz6Var20 = fz6Var20.m) {
                                for (m94 m94Var : (m94[]) fz6Var20.o.d) {
                                    if (m94Var != null) {
                                        m94Var.t();
                                    }
                                }
                            }
                            ke3 ke3Var = this.J;
                            long j25 = ke3Var.h;
                            if (j25 != j3) {
                                long j26 = j25 + ke3Var.b;
                                ke3Var.h = j26;
                                long j27 = ke3Var.g;
                                if (j27 != j3 && j26 > j27) {
                                    ke3Var.h = j27;
                                }
                                ke3Var.l = j3;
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
                    en8Var2 = this.Y;
                    if (en8Var2.p != z7) {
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
                en8Var2 = this.Y;
                if (en8Var2.p != z7) {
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
        en8Var = this.Y;
        if (en8Var.e != 2) {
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
        en8Var2 = this.Y;
        if (en8Var2.p != z7) {
        }
        this.j0 = false;
        if (!z7) {
        }
        Trace.endSection();
    }

    public final void i0(o84 o84Var) {
        this.t0 = o84Var;
        j0c j0cVar = this.Y.a;
        hz6 hz6Var = this.H;
        hz6Var.getClass();
        o84Var.getClass();
        if (hz6Var.q.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < hz6Var.q.size(); i++) {
            ((fz6) hz6Var.q.get(i)).i();
        }
        hz6Var.q = arrayList;
        hz6Var.m = null;
        hz6Var.p();
    }

    public final void j(fz6 fz6Var, int i, boolean z, long j) {
        li9 li9Var = this.a[i];
        boolean j2 = li9Var.j();
        ei0 ei0Var = li9Var.a;
        if (j2) {
            return;
        }
        boolean z2 = fz6Var == this.H.i;
        jac jacVar = fz6Var.o;
        ki9 ki9Var = ((ki9[]) jacVar.c)[i];
        m94 m94Var = ((m94[]) jacVar.d)[i];
        boolean z3 = s0() && this.Y.e == 3;
        boolean z4 = !z && z3;
        this.l0++;
        o0a o0aVar = fz6Var.c[i];
        long j3 = fz6Var.p;
        b57 b57Var = fz6Var.g.a;
        ei0 ei0Var2 = li9Var.c;
        int length = m94Var != null ? m94Var.length() : 0;
        sr4[] sr4VarArr = new sr4[length];
        for (int i2 = 0; i2 < length; i2++) {
            m94Var.getClass();
            sr4VarArr[i2] = m94Var.i(i2);
        }
        byte b = li9Var.d;
        ne3 ne3Var = this.y;
        if (b == 0 || b == 2 || b == 5) {
            li9Var.e = true;
            g5f.p(ei0Var.n == 0);
            ei0Var.d = ki9Var;
            ei0Var.H = b57Var;
            ei0Var.n = (byte) 1;
            ei0Var.r(z4, z2);
            ei0Var.C(sr4VarArr, o0aVar, j, j3, b57Var);
            ei0Var.D(j, z4, true);
            ne3Var.f(ei0Var);
        } else {
            li9Var.f = true;
            ei0Var2.getClass();
            g5f.p(ei0Var2.n == 0);
            ei0Var2.d = ki9Var;
            ei0Var2.H = b57Var;
            ei0Var2.n = (byte) 1;
            ei0Var2.r(z4, z2);
            ei0Var2.C(sr4VarArr, o0aVar, j, j3, b57Var);
            ei0Var2.D(j, z4, true);
            ne3Var.f(ei0Var2);
        }
        e94 e94Var = new e94(this);
        ei0 d = li9Var.d(fz6Var);
        d.getClass();
        d.d(11, e94Var);
        if (z3 && z2) {
            li9Var.p();
        }
    }

    public final void j0(int i) {
        this.g0 = i;
        j0c j0cVar = this.Y.a;
        hz6 hz6Var = this.H;
        hz6Var.g = i;
        int w = hz6Var.w(j0cVar);
        if ((w & 1) != 0) {
            V(true);
        } else if ((w & 2) != 0) {
            g();
        }
        t(false);
    }

    public final void k(long j, boolean[] zArr) {
        li9[] li9VarArr;
        k94 k94Var;
        long j2;
        g5f.p(!z());
        fz6 d = this.H.d();
        jac jacVar = d.o;
        int i = 0;
        while (true) {
            li9VarArr = this.a;
            if (i >= li9VarArr.length) {
                break;
            }
            if (!jacVar.q(i)) {
                li9VarArr[i].n();
            }
            i++;
        }
        int i2 = 0;
        while (i2 < li9VarArr.length) {
            if (!jacVar.q(i2) || li9VarArr[i2].i(d)) {
                k94Var = this;
                j2 = j;
            } else {
                k94Var = this;
                j2 = j;
                k94Var.j(d, i2, zArr[i2], j2);
            }
            i2++;
            this = k94Var;
            j = j2;
        }
    }

    public final void k0(boolean z) {
        if (!z) {
            j94 j94Var = this.W;
            gpb gpbVar = this.h;
            if (j94Var != null && this.V && !gpbVar.a.hasMessages(37)) {
                this.X++;
            }
            int i = this.X;
            if (i > 0) {
                this.O.e(new t23((Object) this, i, (byte) 8));
            }
            this.X = 0;
            this.V = false;
            gpbVar.g(37);
            j94 j94Var2 = this.W;
            if (j94Var2 != null) {
                W(j94Var2);
                this.W = null;
                this.V = false;
            }
        }
        this.U = z;
        d();
    }

    public final long l(j0c j0cVar, Object obj, long j) {
        g0c g0cVar = this.w;
        int i = j0cVar.g(obj, g0cVar).c;
        i0c i0cVar = this.s;
        j0cVar.n(i, i0cVar);
        if (i0cVar.e != -9223372036854775807L && i0cVar.a() && i0cVar.h) {
            return nkc.T(nkc.E(i0cVar.f) - i0cVar.e) - (j + g0cVar.e);
        }
        return -9223372036854775807L;
    }

    public final void l0(t2a t2aVar) {
        this.T = t2aVar;
        d();
    }

    public final Pair m(j0c j0cVar) {
        long j = 0;
        if (j0cVar.p()) {
            return Pair.create(en8.u, 0L);
        }
        int a = j0cVar.a(this.h0);
        Pair i = j0cVar.i(this.s, this.w, a, -9223372036854775807L);
        b57 u = this.H.u(this.Y, j0cVar, i.first, 0L, true, false);
        long longValue = ((Long) i.second).longValue();
        if (u.c()) {
            Object obj = u.a;
            g0c g0cVar = this.w;
            j0cVar.g(obj, g0cVar);
            if (u.c == g0cVar.e(u.b)) {
                ga gaVar = ga.c;
            }
        } else {
            j = longValue;
        }
        return Pair.create(u, Long.valueOf(j));
    }

    public final void m0(boolean z) {
        this.h0 = z;
        j0c j0cVar = this.Y.a;
        hz6 hz6Var = this.H;
        hz6Var.h = z;
        int w = hz6Var.w(j0cVar);
        if ((w & 1) != 0) {
            V(true);
        } else if ((w & 2) != 0) {
            g();
        }
        t(false);
    }

    public final long n(fz6 fz6Var, int i) {
        if (fz6Var == null) {
            return 0L;
        }
        if (fz6Var.e) {
            li9[] li9VarArr = this.a;
            if (li9VarArr[i].i(fz6Var)) {
                ei0 d = li9VarArr[i].d(fz6Var);
                Objects.requireNonNull(d);
                return d.y;
            }
        }
        return fz6Var.p;
    }

    public final void n0(nsa nsaVar) {
        this.Z.a(1);
        o57 o57Var = this.I;
        int size = o57Var.c.size();
        if (nsaVar.c() != size) {
            nsaVar = nsaVar.a().b(0, size);
        }
        o57Var.k = nsaVar;
        u(o57Var.b(), false);
    }

    public final long o(long j) {
        fz6 fz6Var = this.H.l;
        if (fz6Var == null) {
            return 0L;
        }
        return Math.max(0L, j - (this.n0 - fz6Var.p));
    }

    public final void o0(int i) {
        en8 en8Var = this.Y;
        if (en8Var.e != i) {
            if (i != 2) {
                this.s0 = -9223372036854775807L;
            }
            if (i != 3 && en8Var.p) {
                en8Var = en8Var.i(false);
                this.Y = en8Var;
            }
            this.Y = en8Var.h(i);
        }
    }

    public final void p(int i) {
        en8 en8Var = this.Y;
        A0(i, en8Var.n, en8Var.m, en8Var.l);
    }

    public final void p0(anc ancVar) {
        for (li9 li9Var : this.a) {
            ei0 ei0Var = li9Var.a;
            byte b = ei0Var.b;
            if (b == 2 || b == 4) {
                ei0Var.d(7, ancVar);
                ei0 ei0Var2 = li9Var.c;
                if (ei0Var2 != null) {
                    ei0Var2.d(7, ancVar);
                }
            }
        }
    }

    public final void q() {
        r0(this.w0);
    }

    public final void q0(Object obj, st2 st2Var) {
        for (li9 li9Var : this.a) {
            ei0 ei0Var = li9Var.a;
            if (ei0Var.b == 2) {
                byte b = li9Var.d;
                if (b == 5 || b == 3 || b == 1) {
                    ei0 ei0Var2 = li9Var.c;
                    ei0Var2.getClass();
                    ei0Var2.d(1, obj);
                } else {
                    ei0Var.d(1, obj);
                }
            }
        }
        int i = this.Y.e;
        if (i == 3 || i == 2) {
            this.h.h(2);
        }
        if (st2Var != null) {
            st2Var.e();
        }
    }

    public final void r(ez6 ez6Var) {
        hz6 hz6Var = this.H;
        fz6 fz6Var = hz6Var.l;
        if (fz6Var != null && fz6Var.a == ez6Var) {
            hz6Var.r(this.n0);
            C();
            return;
        }
        fz6 fz6Var2 = hz6Var.m;
        if (fz6Var2 == null || fz6Var2.a != ez6Var) {
            return;
        }
        D();
    }

    public final void r0(float f) {
        this.w0 = f;
        float f2 = f * this.Q.g;
        for (li9 li9Var : this.a) {
            ei0 ei0Var = li9Var.a;
            if (ei0Var.b == 1) {
                ei0Var.d(2, Float.valueOf(f2));
                ei0 ei0Var2 = li9Var.c;
                if (ei0Var2 != null) {
                    ei0Var2.d(2, Float.valueOf(f2));
                }
            }
        }
    }

    public final void s(IOException iOException, int i) {
        m84 m84Var = new m84(0, iOException, i);
        fz6 fz6Var = this.H.i;
        if (fz6Var != null) {
            m84Var = m84Var.a(fz6Var.g.a);
        }
        hod.d("ExoPlayerImplInternal", "Playback error", m84Var);
        v0(false, false);
        this.Y = this.Y.f(m84Var);
    }

    public final boolean s0() {
        en8 en8Var = this.Y;
        return en8Var.l && en8Var.n == 0;
    }

    public final void t(boolean z) {
        fz6 fz6Var = this.H.l;
        b57 b57Var = fz6Var == null ? this.Y.b : fz6Var.g.a;
        boolean equals = this.Y.k.equals(b57Var);
        if (!equals) {
            this.Y = this.Y.c(b57Var);
        }
        en8 en8Var = this.Y;
        en8Var.q = fz6Var == null ? en8Var.s : fz6Var.d();
        en8 en8Var2 = this.Y;
        en8Var2.r = o(en8Var2.q);
        if ((!equals || z) && fz6Var != null && fz6Var.e) {
            y0(fz6Var.g.a, fz6Var.o);
        }
    }

    public final boolean t0(j0c j0cVar, b57 b57Var) {
        if (b57Var.c() || j0cVar.p()) {
            return false;
        }
        int i = j0cVar.g(b57Var.a, this.w).c;
        i0c i0cVar = this.s;
        j0cVar.n(i, i0cVar);
        return i0cVar.a() && i0cVar.h && i0cVar.e != -9223372036854775807L;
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
    public final void u(j0c j0cVar, boolean z) {
        hz6 hz6Var;
        boolean z2;
        b57 b57Var;
        long j;
        j0c j0cVar2;
        i0c i0cVar;
        long j2;
        int i;
        long j3;
        int i2;
        boolean z3;
        boolean z4;
        boolean z5;
        int i3;
        boolean z6;
        en8 en8Var;
        g0c g0cVar;
        boolean z7;
        hz6 hz6Var2;
        long j4;
        j0c j0cVar3;
        long j5;
        long j6;
        int i4;
        j0c j0cVar4;
        i94 i94Var;
        int i5;
        long longValue;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        j0c j0cVar5;
        b57 b57Var2;
        li9[] li9VarArr;
        hz6 hz6Var3;
        boolean z12;
        long j7;
        long j8;
        en8 en8Var2 = this.Y;
        j94 j94Var = this.m0;
        hz6 hz6Var4 = this.H;
        int i6 = this.g0;
        boolean z13 = this.h0;
        i0c i0cVar2 = this.s;
        g0c g0cVar2 = this.w;
        boolean z14 = this.R;
        if (j0cVar.p()) {
            b57 b57Var3 = en8.u;
            boolean z15 = (b57Var3.equals(en8Var2.b) && en8Var2.s == 0) ? false : true;
            j0cVar3 = j0cVar;
            i94Var = new i94(b57Var3, 0L, -9223372036854775807L, false, true, false, z15, z15 && z && !en8Var2.a.p() && !en8Var2.a.g(en8Var2.b.a, g0cVar2).f, 4);
        } else {
            b57 b57Var4 = en8Var2.b;
            Object obj = b57Var4.a;
            j0c j0cVar6 = en8Var2.a;
            if (j0cVar6.p() || j0cVar6.g(b57Var4.a, g0cVar2).f) {
                hz6Var = hz6Var4;
                z2 = true;
            } else {
                hz6Var = hz6Var4;
                z2 = false;
            }
            long j9 = (en8Var2.b.c() || z2) ? en8Var2.c : en8Var2.s;
            if (j94Var != null) {
                b57Var = b57Var4;
                j = 1;
                j0cVar2 = j0cVar;
                Pair S = S(j0cVar2, j94Var, true, i6, z13, i0cVar2, g0cVar2);
                if (S == null) {
                    i = j0cVar2.a(z13);
                    longValue = j9;
                    z11 = true;
                    z10 = false;
                    z9 = false;
                } else {
                    long j10 = j94Var.c;
                    Object obj2 = S.first;
                    if (j10 == -9223372036854775807L) {
                        i = j0cVar2.g(obj2, g0cVar2).c;
                        longValue = j9;
                        z8 = false;
                    } else {
                        longValue = ((Long) S.second).longValue();
                        obj = obj2;
                        i = -1;
                        z8 = true;
                    }
                    z9 = en8Var2.e == 4;
                    z10 = z8;
                    z11 = false;
                }
                z4 = z11;
                z5 = z10;
                z3 = z9;
                i2 = -1;
                long j11 = longValue;
                i0cVar = i0cVar2;
                j2 = j11;
            } else {
                b57Var = b57Var4;
                j = 1;
                j0cVar2 = j0cVar;
                if (en8Var2.a.p()) {
                    i = j0cVar2.a(z13);
                    i0cVar = i0cVar2;
                } else if (j0cVar2.b(obj) == -1) {
                    int T = T(i0cVar2, g0cVar2, i6, z13, obj, en8Var2.a, j0cVar2);
                    i0cVar = i0cVar2;
                    j0cVar2 = j0cVar2;
                    g0cVar2 = g0cVar2;
                    if (T == -1) {
                        i3 = j0cVar2.a(z13);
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
                    i0cVar = i0cVar2;
                    if (j9 == -9223372036854775807L) {
                        int i7 = j0cVar2.g(obj, g0cVar2).c;
                        obj = obj;
                        i = i7;
                    } else if (z2) {
                        en8Var2.a.g(b57Var.a, g0cVar2);
                        if (en8Var2.a.m(g0cVar2.c, i0cVar, 0L).m == en8Var2.a.b(b57Var.a)) {
                            Pair i8 = j0cVar2.i(i0cVar, g0cVar2, j0cVar2.g(obj, g0cVar2).c, j9 + g0cVar2.e);
                            obj = i8.first;
                            j3 = ((Long) i8.second).longValue();
                        } else if (j0cVar2.g(obj, g0cVar2).d != -9223372036854775807L) {
                            j3 = nkc.j(j9, 0L, g0cVar2.d - 1);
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
                Pair i9 = j0cVar2.i(i0cVar, g0cVar2, i, -9223372036854775807L);
                obj = i9.first;
                j2 = ((Long) i9.second).longValue();
                en8Var = en8Var2;
                g0cVar = g0cVar2;
                z7 = z14;
                hz6Var2 = hz6Var;
                j4 = -9223372036854775807L;
            } else {
                en8Var = en8Var2;
                g0cVar = g0cVar2;
                z7 = z14;
                hz6Var2 = hz6Var;
                j4 = j2;
            }
            Object obj3 = obj;
            b57 u = hz6Var2.u(en8Var, j0cVar, obj3, j2, z7, z2);
            en8 en8Var3 = en8Var;
            j0cVar3 = j0cVar;
            int i10 = u.e;
            boolean z16 = i10 == i2 || ((i5 = b57Var.e) != i2 && i10 >= i5);
            boolean equals = b57Var.a.equals(obj3);
            boolean z17 = equals && !b57Var.c() && !u.c() && z16;
            if (!z2 && j9 == j4) {
                Object obj4 = b57Var.a;
                int i11 = b57Var.b;
                if (obj4.equals(u.a)) {
                    j0cVar3.g(u.a, g0cVar);
                    if (b57Var.c()) {
                        g0cVar.g(i11);
                    }
                    if (u.c()) {
                        g0cVar.g(u.b);
                    }
                }
            }
            if (z17) {
                u = b57Var;
            }
            if (!u.c()) {
                if (equals && b57Var.c()) {
                    j0cVar3.g(obj3, g0cVar).getClass();
                    ea a = ga.c.a(b57Var.b);
                    a.getClass();
                    long j12 = en8Var3.c;
                    if (j12 == -9223372036854775807L || 0 > j12) {
                        int i12 = a.a;
                        int i13 = b57Var.c;
                        if (i12 > i13 && a.d[i13] == 2) {
                            long j13 = j0cVar3.g(obj3, g0cVar).d;
                            j5 = j13 != -9223372036854775807L ? Math.min(j13 - j, j2) : j2;
                            j6 = j5;
                        }
                    }
                }
                j5 = j2;
                j6 = j4;
            } else if (u.equals(b57Var)) {
                j6 = j4;
                j5 = en8Var3.s;
            } else {
                j0cVar3.g(u.a, g0cVar);
                if (u.c == g0cVar.e(u.b)) {
                    ga gaVar = ga.c;
                }
                j6 = j4;
                j5 = 0;
            }
            boolean z18 = (u.equals(en8Var3.b) && j5 == en8Var3.s) ? false : true;
            int i14 = j0cVar3.b(en8Var3.b.a) == -1 ? 4 : 3;
            Object obj5 = u.a;
            Object obj6 = en8Var3.b.a;
            boolean equals2 = obj5.equals(obj6);
            j0c j0cVar7 = obj6;
            if (equals2) {
                j0cVar7 = obj6;
                if (u.b != -1) {
                    j0cVar3.g(u.a, g0cVar).getClass();
                    ea a2 = ga.c.a(u.b);
                    int i15 = u.c;
                    int[] iArr = a2.d;
                    if (i15 < iArr.length) {
                        int i16 = iArr[i15];
                        j0cVar7 = i15;
                    }
                    i4 = 0;
                    j0cVar4 = i15;
                    i94Var = new i94(u, j5, j6, z3, z4, z5, z18, (z18 || !z || en8Var3.a.p() || en8Var3.a.g(en8Var3.b.a, g0cVar).f) ? false : true, i4);
                }
            }
            i4 = i14;
            j0cVar4 = j0cVar7;
            i94Var = new i94(u, j5, j6, z3, z4, z5, z18, (z18 || !z || en8Var3.a.p() || en8Var3.a.g(en8Var3.b.a, g0cVar).f) ? false : true, i4);
        }
        b57 b57Var5 = i94Var.a;
        long j14 = i94Var.b;
        try {
            if (i94Var.e) {
                if (this.Y.e != 1) {
                    o0(4);
                }
                O(false, false, false, true);
            }
            li9[] li9VarArr2 = this.a;
            int length = li9VarArr2.length;
            int i17 = 0;
            j0c j0cVar8 = j0cVar4;
            while (i17 < length) {
                li9 li9Var = li9VarArr2[i17];
                ei0 ei0Var = li9Var.a;
                boolean equals3 = ei0Var.G.equals(j0cVar3);
                if (equals3 == 0) {
                    ei0Var.G = j0cVar3;
                    ei0Var.J();
                    ei0Var.z();
                }
                ei0 ei0Var2 = li9Var.c;
                if (ei0Var2 != null && !ei0Var2.G.equals(j0cVar3)) {
                    ei0Var2.G = j0cVar3;
                    ei0Var2.J();
                    ei0Var2.z();
                }
                i17++;
                j0cVar8 = equals3;
            }
            try {
                if (i94Var.g) {
                    j0c j0cVar9 = j0cVar3;
                    if (!j0cVar9.p()) {
                        try {
                            for (fz6 fz6Var = this.H.i; fz6Var != null; fz6Var = fz6Var.m) {
                                if (fz6Var.g.a.equals(b57Var5)) {
                                    fz6Var.g = this.H.l(j0cVar9, fz6Var.g);
                                }
                            }
                            b57Var2 = b57Var5;
                            try {
                                j14 = X(b57Var2, j14, z(), i94Var.d);
                                en8 en8Var4 = this.Y;
                                b57 b57Var6 = b57Var2;
                                C0(j0cVar, b57Var6, en8Var4.a, en8Var4.b, !i94Var.f ? j14 : -9223372036854775807L, false);
                                if (!i94Var.g || i94Var.c != this.Y.c) {
                                    long j15 = i94Var.c;
                                    z12 = i94Var.h;
                                    if (z12) {
                                        j7 = this.Y.d;
                                        j8 = j14;
                                    } else {
                                        j8 = j14;
                                        j7 = j8;
                                    }
                                    this.Y = x(b57Var6, j8, j15, j7, z12, i94Var.i);
                                }
                                P();
                                R(j0cVar, this.Y.a);
                                this.Y = this.Y.j(j0cVar);
                                if (!j0cVar.p()) {
                                    this.m0 = null;
                                }
                                t(false);
                                this.h.h(2);
                            } catch (Throwable th) {
                                th = th;
                                j14 = j14;
                                j0cVar5 = j0cVar9;
                                en8 en8Var5 = this.Y;
                                j0c j0cVar10 = en8Var5.a;
                                b57 b57Var7 = en8Var5.b;
                                b57 b57Var8 = b57Var2;
                                C0(j0cVar5, b57Var8, j0cVar10, b57Var7, !i94Var.f ? j14 : -9223372036854775807L, false);
                                if (!i94Var.g) {
                                }
                                long j16 = i94Var.c;
                                boolean z19 = i94Var.h;
                                this.Y = x(b57Var8, j14, j16, !z19 ? j14 : this.Y.d, z19, i94Var.i);
                                P();
                                R(j0cVar5, this.Y.a);
                                this.Y = this.Y.j(j0cVar5);
                                if (!j0cVar5.p()) {
                                }
                                t(false);
                                this.h.h(2);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            b57Var2 = b57Var5;
                        }
                    }
                } else {
                    try {
                        long[] jArr = new long[this.a.length];
                        int i18 = 0;
                        while (true) {
                            li9VarArr = this.a;
                            if (i18 >= li9VarArr.length) {
                                break;
                            }
                            jArr[i18] = n(this.H.j[i18], i18);
                            i18++;
                        }
                        long[] jArr2 = new long[li9VarArr.length];
                        int i19 = 0;
                        while (true) {
                            int length2 = this.a.length;
                            hz6Var3 = this.H;
                            if (i19 >= length2) {
                                break;
                            }
                            jArr2[i19] = n(hz6Var3.k[i19], i19);
                            i19++;
                        }
                        int x = hz6Var3.x(j0cVar3, this.n0, jArr, jArr2);
                        if ((x & 1) != 0) {
                            V(false);
                        } else if ((x & 2) != 0) {
                            g();
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        j0cVar8 = j0cVar3;
                        j0cVar5 = j0cVar8;
                        b57Var2 = b57Var5;
                        en8 en8Var52 = this.Y;
                        j0c j0cVar102 = en8Var52.a;
                        b57 b57Var72 = en8Var52.b;
                        b57 b57Var82 = b57Var2;
                        C0(j0cVar5, b57Var82, j0cVar102, b57Var72, !i94Var.f ? j14 : -9223372036854775807L, false);
                        if (!i94Var.g || i94Var.c != this.Y.c) {
                            long j162 = i94Var.c;
                            boolean z192 = i94Var.h;
                            this.Y = x(b57Var82, j14, j162, !z192 ? j14 : this.Y.d, z192, i94Var.i);
                        }
                        P();
                        R(j0cVar5, this.Y.a);
                        this.Y = this.Y.j(j0cVar5);
                        if (!j0cVar5.p()) {
                            this.m0 = null;
                        }
                        t(false);
                        this.h.h(2);
                        throw th;
                    }
                }
                b57Var2 = b57Var5;
                en8 en8Var42 = this.Y;
                b57 b57Var62 = b57Var2;
                C0(j0cVar, b57Var62, en8Var42.a, en8Var42.b, !i94Var.f ? j14 : -9223372036854775807L, false);
                if (!i94Var.g) {
                }
                long j152 = i94Var.c;
                z12 = i94Var.h;
                if (z12) {
                }
                this.Y = x(b57Var62, j8, j152, j7, z12, i94Var.i);
                P();
                R(j0cVar, this.Y.a);
                this.Y = this.Y.j(j0cVar);
                if (!j0cVar.p()) {
                }
                t(false);
                this.h.h(2);
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Throwable th5) {
            th = th5;
            j0cVar5 = j0cVar3;
        }
    }

    public final void u0() {
        fz6 fz6Var = this.H.i;
        if (fz6Var == null) {
            return;
        }
        jac jacVar = fz6Var.o;
        int i = 0;
        while (true) {
            li9[] li9VarArr = this.a;
            if (i >= li9VarArr.length) {
                return;
            }
            if (jacVar.q(i)) {
                li9VarArr[i].p();
            }
            i++;
        }
    }

    public final void v(ez6 ez6Var) {
        fz6 fz6Var;
        k94 k94Var;
        hz6 hz6Var = this.H;
        fz6 fz6Var2 = hz6Var.l;
        ne3 ne3Var = this.y;
        if (fz6Var2 == null || fz6Var2.a != ez6Var) {
            int i = 0;
            while (true) {
                if (i >= hz6Var.q.size()) {
                    fz6Var = null;
                    break;
                }
                fz6Var = (fz6) hz6Var.q.get(i);
                if (fz6Var.a == ez6Var) {
                    break;
                } else {
                    i++;
                }
            }
            if (fz6Var != null) {
                g5f.p(!fz6Var.e);
                float f = ne3Var.j().a;
                en8 en8Var = this.Y;
                fz6Var.f(f, en8Var.a, en8Var.l);
                fz6 fz6Var3 = hz6Var.m;
                if (fz6Var3 == null || fz6Var3.a != ez6Var) {
                    return;
                }
                D();
                return;
            }
            return;
        }
        fz6Var2.getClass();
        if (!fz6Var2.e) {
            float f2 = ne3Var.j().a;
            en8 en8Var2 = this.Y;
            fz6Var2.f(f2, en8Var2.a, en8Var2.l);
        }
        y0(fz6Var2.g.a, fz6Var2.o);
        if (fz6Var2 == hz6Var.i) {
            Q(fz6Var2.g.b, true);
            g5f.p(!z());
            k(hz6Var.d().e(), new boolean[this.a.length]);
            a0(fz6Var2);
            en8 en8Var3 = this.Y;
            b57 b57Var = en8Var3.b;
            long j = fz6Var2.g.b;
            k94Var = this;
            k94Var.Y = x(b57Var, j, en8Var3.c, j, false, 5);
        } else {
            k94Var = this;
        }
        k94Var.C();
    }

    public final void v0(boolean z, boolean z2) {
        O(z || !this.i0, false, true, false);
        this.Z.a(z2 ? 1 : 0);
        me3 me3Var = this.f;
        ConcurrentHashMap concurrentHashMap = me3Var.o;
        zn8 zn8Var = this.L;
        le3 le3Var = (le3) concurrentHashMap.get(zn8Var);
        if (le3Var != null) {
            int i = le3Var.a - 1;
            le3Var.a = i;
            if (i == 0) {
                concurrentHashMap.remove(zn8Var);
                me3Var.d();
            }
        }
        this.Q.c(1, this.Y.l);
        o0(1);
    }

    public final void w(fn8 fn8Var, float f, boolean z, boolean z2) {
        int i;
        if (z) {
            if (z2) {
                this.Z.a(1);
            }
            this.Y = this.Y.g(fn8Var);
        }
        float f2 = fn8Var.a;
        fz6 fz6Var = this.H.i;
        while (true) {
            i = 0;
            if (fz6Var == null) {
                break;
            }
            m94[] m94VarArr = (m94[]) fz6Var.o.d;
            int length = m94VarArr.length;
            while (i < length) {
                m94 m94Var = m94VarArr[i];
                if (m94Var != null) {
                    m94Var.q(f2);
                }
                i++;
            }
            fz6Var = fz6Var.m;
        }
        li9[] li9VarArr = this.a;
        int length2 = li9VarArr.length;
        while (i < length2) {
            li9 li9Var = li9VarArr[i];
            float f3 = fn8Var.a;
            li9Var.a.E(f, f3);
            ei0 ei0Var = li9Var.c;
            if (ei0Var != null) {
                ei0Var.E(f, f3);
            }
            i++;
        }
    }

    public final void w0() {
        ne3 ne3Var = this.y;
        ne3Var.b = false;
        xg2 xg2Var = (xg2) ne3Var.c;
        if (xg2Var.c) {
            xg2Var.a(xg2Var.k());
            xg2Var.c = false;
        }
        for (li9 li9Var : this.a) {
            ei0 ei0Var = li9Var.c;
            ei0 ei0Var2 = li9Var.a;
            if (li9.k(ei0Var2)) {
                li9.b(ei0Var2);
            }
            if (ei0Var != null && ei0Var.n != 0) {
                li9.b(ei0Var);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final en8 x(b57 b57Var, long j, long j2, long j3, boolean z, int i) {
        dh9 dh9Var;
        fz6 fz6Var;
        boolean z2;
        this.q0 = (!this.q0 && j == this.Y.s && b57Var.equals(this.Y.b)) ? false : true;
        P();
        en8 en8Var = this.Y;
        aac aacVar = en8Var.h;
        jac jacVar = en8Var.i;
        List list = en8Var.j;
        if (this.I.l) {
            fz6 fz6Var2 = this.H.i;
            if (fz6Var2 == null) {
                aacVar = aac.d;
                jacVar = this.e;
            } else {
                aacVar = fz6Var2.n;
                jacVar = fz6Var2.o;
            }
            m94[] m94VarArr = (m94[]) jacVar.d;
            yt5 yt5Var = new yt5(4);
            boolean z3 = false;
            for (m94 m94Var : m94VarArr) {
                if (m94Var != null) {
                    kl7 kl7Var = m94Var.i(0).m;
                    if (kl7Var == null) {
                        yt5Var.c(new kl7(new il7[0]));
                    } else {
                        yt5Var.c(kl7Var);
                        z3 = true;
                    }
                }
            }
            if (z3) {
                dh9Var = yt5Var.f();
            } else {
                zt5 zt5Var = bu5.b;
                dh9Var = dh9.e;
            }
            list = dh9Var;
            if (fz6Var2 != null) {
                gz6 gz6Var = fz6Var2.g;
                if (gz6Var.d != j2) {
                    fz6Var2.g = gz6Var.a(j2);
                }
            }
            li9[] li9VarArr = this.a;
            if (!z() && (fz6Var = this.H.i) != null) {
                jac jacVar2 = fz6Var.o;
                int i2 = 0;
                boolean z4 = false;
                while (true) {
                    if (i2 >= li9VarArr.length) {
                        z2 = true;
                        break;
                    }
                    if (jacVar2.q(i2)) {
                        if (li9VarArr[i2].a.b != 1) {
                            z2 = false;
                            break;
                        }
                        if (((ki9[]) jacVar2.c)[i2].a != 0) {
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
        } else if (!b57Var.equals(en8Var.b)) {
            aacVar = aac.d;
            jacVar = this.e;
            zt5 zt5Var2 = bu5.b;
            list = dh9.e;
        }
        jac jacVar3 = jacVar;
        List list2 = list;
        aac aacVar2 = aacVar;
        if (z) {
            h94 h94Var = this.Z;
            if (!h94Var.d || h94Var.e == 5) {
                h94Var.a = true;
                h94Var.d = true;
                h94Var.e = i;
            } else {
                g5f.f(i == 5);
            }
        }
        en8 en8Var2 = this.Y;
        return en8Var2.d(b57Var, j, j2, j3, o(en8Var2.q), aacVar2, jacVar3, list2);
    }

    public final void x0() {
        fz6 fz6Var = this.H.l;
        boolean z = this.f0 || (fz6Var != null && fz6Var.a.g());
        en8 en8Var = this.Y;
        if (z != en8Var.g) {
            this.Y = en8Var.b(z);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c0 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y0(b57 b57Var, jac jacVar) {
        boolean z;
        int length;
        int i;
        fz6 fz6Var = this.H.l;
        fz6Var.getClass();
        o(fz6Var.d());
        if (t0(this.Y.a, fz6Var.g.a)) {
            long j = this.J.h;
        }
        j0c j0cVar = this.Y.a;
        float f = this.y.j().a;
        boolean z2 = this.Y.l;
        m94[] m94VarArr = (m94[]) jacVar.d;
        me3 me3Var = this.f;
        me3Var.getClass();
        fu5 fu5Var = me3Var.n;
        zn8 zn8Var = this.L;
        Integer num = (Integer) fu5Var.get(zn8Var.a);
        int intValue = (num == null || num.intValue() == -1) ? -1 : num.intValue();
        le3 le3Var = (le3) me3Var.o.get(zn8Var);
        le3Var.getClass();
        if (intValue == -1) {
            hy6 hy6Var = j0cVar.m(j0cVar.g(b57Var.a, me3Var.b).c, me3Var.a, 0L).b.b;
            if (hy6Var != null) {
                String scheme = hy6Var.a.getScheme();
                if (TextUtils.isEmpty(scheme) || me3.q.contains(scheme)) {
                    z = true;
                    length = m94VarArr.length;
                    i = 0;
                    int i2 = 0;
                    while (true) {
                        int i3 = 13107200;
                        if (i >= length) {
                            m94 m94Var = m94VarArr[i];
                            if (m94Var != null) {
                                switch (m94Var.c().c) {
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
                                        dc8.i();
                                        break;
                                }
                                return;
                            }
                            i++;
                        } else {
                            intValue = nkc.i(i2, 13107200, 210239488);
                        }
                    }
                }
            }
            z = false;
            length = m94VarArr.length;
            i = 0;
            int i22 = 0;
            while (true) {
                int i32 = 13107200;
                if (i >= length) {
                }
                i++;
            }
        }
        le3Var.c = intValue;
        me3Var.d();
    }

    public final boolean z() {
        for (int i = 0; i < this.a.length; i++) {
            hz6 hz6Var = this.H;
            if (hz6Var.i != hz6Var.j[i]) {
                return true;
            }
        }
        return false;
    }

    public final void z0(List list, int i, int i2) {
        this.Z.a(1);
        o57 o57Var = this.I;
        o57Var.getClass();
        ArrayList arrayList = o57Var.c;
        g5f.f(i >= 0 && i <= i2 && i2 <= arrayList.size());
        g5f.f(list.size() == i2 - i);
        for (int i3 = i; i3 < i2; i3++) {
            ((n57) arrayList.get(i3)).a.t((my6) list.get(i3 - i));
        }
        u(o57Var.b(), false);
    }
}
