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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ce4 implements Handler.Callback, n67, kie {
    public static final long A0 = ufe.n0(10000);
    public final ArrayList H;
    public final rzb I;
    public final id4 J;
    public final r67 K;
    public final wc7 L;
    public final nh3 M;
    public final short N;
    public final ew8 O;
    public final boolean P;
    public final ef3 Q;
    public final tzb R;
    public final boolean S;
    public final n20 T;
    public boolean U;
    public cga V;
    public cca W;
    public boolean X;
    public boolean Y;
    public be4 Z;
    public final cr9[] a;
    public int a0;
    public final nj0[] b;
    public iv8 b0;
    public final boolean[] c;
    public zd4 c0;
    public final aj3 d;
    public boolean d0;
    public final s4e e;
    public boolean e0;
    public final ph3 f;
    public boolean f0;
    public boolean g0;
    public final tzb h;
    public long h0;
    public boolean i0;
    public int j0;
    public boolean k0;
    public boolean l0;
    public boolean m0;
    public final mqh n;
    public boolean n0;
    public int o0;
    public be4 p0;
    public long q0;
    public final Looper r;
    public long r0;
    public final mud s;
    public int s0;
    public boolean t0;
    public bd4 u0;
    public long v0;
    public final kud w;
    public dd4 w0;
    public final long x;
    public long x0;
    public final qh3 y;
    public boolean y0;
    public float z0;

    /* JADX WARN: Type inference failed for: r9v5, types: [int, short] */
    public ce4(Context context, nj0[] nj0VarArr, nj0[] nj0VarArr2, aj3 aj3Var, s4e s4eVar, ph3 ph3Var, pf3 pf3Var, int i, boolean z, ef3 ef3Var, cga cgaVar, nh3 nh3Var, long j, boolean z2, Looper looper, rzb rzbVar, id4 id4Var, ew8 ew8Var, final kie kieVar, boolean z3) {
        dd4 dd4Var = dd4.a;
        this.x0 = -9223372036854775807L;
        this.J = id4Var;
        this.d = aj3Var;
        this.e = s4eVar;
        this.f = ph3Var;
        this.j0 = i;
        this.k0 = z;
        this.V = cgaVar;
        this.M = nh3Var;
        this.N = (int) j;
        this.e0 = false;
        this.P = z2;
        this.I = rzbVar;
        this.O = ew8Var;
        this.w0 = dd4Var;
        this.Q = ef3Var;
        this.z0 = 1.0f;
        this.W = cca.b;
        this.U = z3;
        this.v0 = -9223372036854775807L;
        this.h0 = -9223372036854775807L;
        this.x = ph3Var.n;
        jud judVar = nud.a;
        iv8 k = iv8.k(s4eVar);
        this.b0 = k;
        this.c0 = new zd4(k);
        this.b = new nj0[nj0VarArr.length];
        this.c = new boolean[nj0VarArr.length];
        aj3Var.getClass();
        this.a = new cr9[nj0VarArr.length];
        boolean z4 = false;
        for (int i2 = 0; i2 < nj0VarArr.length; i2++) {
            nj0 nj0Var = nj0VarArr[i2];
            nj0Var.e = i2;
            nj0Var.f = ew8Var;
            nj0Var.h = rzbVar;
            this.b[i2] = nj0Var;
            nj0 nj0Var2 = this.b[i2];
            synchronized (nj0Var2.a) {
                nj0Var2.M = aj3Var;
            }
            nj0 nj0Var3 = nj0VarArr2[i2];
            if (nj0Var3 != null) {
                nj0Var3.e = i2;
                nj0Var3.f = ew8Var;
                nj0Var3.h = rzbVar;
                z4 = true;
            }
            this.a[i2] = new cr9(nj0VarArr[i2], nj0Var3, i2);
        }
        this.S = z4;
        this.y = new qh3(this, rzbVar);
        this.H = new ArrayList();
        this.s = new mud();
        this.w = new kud();
        v2h.q(aj3Var.a == null);
        aj3Var.a = this;
        aj3Var.b = pf3Var;
        aj3Var.g = aj3Var.f;
        this.t0 = true;
        tzb a = rzbVar.a(looper, null);
        this.R = a;
        this.K = new r67(ef3Var, a, new tx3((Object) this, (byte) 17), nj0VarArr.length);
        this.L = new wc7(this, ef3Var, a, ew8Var, pf3Var);
        mqh mqhVar = new mqh((byte) 3);
        this.n = mqhVar;
        Looper p = mqhVar.p();
        this.r = p;
        tzb a2 = rzbVar.a(p, this);
        this.h = a2;
        this.T = new n20(context, p, this);
        a2.c(35, new kie() { // from class: ud4
            @Override // kie
            public final void a(long j2, long j3, bx4 bx4Var, MediaFormat mediaFormat) {
                kieVar.a(j2, j3, bx4Var, mediaFormat);
                ce4.this.a(j2, j3, bx4Var, mediaFormat);
            }
        }).b();
        a2.c(39, new vd4(this)).b();
    }

    public static Pair R(nud nudVar, be4 be4Var, boolean z, int i, boolean z2, mud mudVar, kud kudVar) {
        int S;
        nud nudVar2 = be4Var.a;
        if (nudVar.p()) {
            return null;
        }
        nud nudVar3 = nudVar2.p() ? nudVar : nudVar2;
        try {
            Pair i2 = nudVar3.i(mudVar, kudVar, be4Var.b, be4Var.c);
            if (!nudVar.equals(nudVar3)) {
                if (nudVar.b(i2.first) == -1) {
                    if (!z || (S = S(mudVar, kudVar, i, z2, i2.first, nudVar3, nudVar)) == -1) {
                        return null;
                    }
                    return nudVar.i(mudVar, kudVar, S, -9223372036854775807L);
                }
                if (nudVar3.g(i2.first, kudVar).f && nudVar3.m(kudVar.c, mudVar, 0L).m == nudVar3.b(i2.first)) {
                    return nudVar.i(mudVar, kudVar, nudVar.g(i2.first, kudVar).c, be4Var.c);
                }
            }
            return i2;
        } catch (IndexOutOfBoundsException unused) {
            return null;
        }
    }

    public static int S(mud mudVar, kud kudVar, int i, boolean z, Object obj, nud nudVar, nud nudVar2) {
        mud mudVar2 = mudVar;
        nud nudVar3 = nudVar;
        Object obj2 = nudVar3.m(nudVar3.g(obj, kudVar).c, mudVar, 0L).a;
        for (int i2 = 0; i2 < nudVar2.o(); i2++) {
            if (nudVar2.m(i2, mudVar, 0L).a.equals(obj2)) {
                return i2;
            }
        }
        int b = nudVar3.b(obj);
        int h = nudVar3.h();
        int i3 = -1;
        int i4 = 0;
        while (i4 < h && i3 == -1) {
            nud nudVar4 = nudVar3;
            int d = nudVar4.d(b, kudVar, mudVar2, i, z);
            if (d == -1) {
                break;
            }
            i3 = nudVar2.b(nudVar4.l(d));
            i4++;
            nudVar3 = nudVar4;
            b = d;
            mudVar2 = mudVar;
        }
        if (i3 == -1) {
            return -1;
        }
        return nudVar2.f(i3, kudVar, false).c;
    }

    public static boolean x(p67 p67Var) {
        if (p67Var != null) {
            try {
                ny6 ny6Var = p67Var.a;
                if (p67Var.e) {
                    for (v9a v9aVar : p67Var.c) {
                        if (v9aVar != null) {
                            v9aVar.b();
                        }
                    }
                } else {
                    ny6Var.k();
                }
                if ((!p67Var.e ? 0L : ny6Var.h()) != Long.MIN_VALUE) {
                    return true;
                }
            } catch (IOException unused) {
            }
        }
        return false;
    }

    public final boolean A() {
        p67 p67Var = this.K.i;
        long j = p67Var.g.e;
        if (p67Var.e) {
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
        iv8 iv8Var = this.b0;
        if (iv8Var.l == z2 && iv8Var.n == i2 && iv8Var.m == i3) {
            return;
        }
        this.b0 = iv8Var.e(i3, i2, z2);
        D0(false, false);
        r67 r67Var = this.K;
        for (p67 p67Var = r67Var.i; p67Var != null; p67Var = p67Var.m) {
            for (fe4 fe4Var : (fe4[]) p67Var.o.d) {
                if (fe4Var != null) {
                    fe4Var.h(z2);
                }
            }
        }
        if (!s0()) {
            w0();
            B0();
            iv8 iv8Var2 = this.b0;
            if (iv8Var2.p) {
                this.b0 = iv8Var2.i(false);
            }
            r67Var.r(this.q0);
            return;
        }
        int i4 = this.b0.e;
        tzb tzbVar = this.h;
        if (i4 != 3) {
            if (i4 == 2) {
                tzbVar.j(2);
            }
        } else {
            qh3 qh3Var = this.y;
            qh3Var.b = true;
            ((dj2) qh3Var.c).c();
            u0();
            tzbVar.j(2);
        }
    }

    public final void B() {
        boolean c;
        if (x(this.K.l)) {
            p67 p67Var = this.K.l;
            long m = m(!p67Var.e ? 0L : p67Var.a.h());
            p67 p67Var2 = this.K.i;
            long j = t0(this.b0.a, p67Var.g.a) ? this.M.h : -9223372036854775807L;
            ew8 ew8Var = this.O;
            nud nudVar = this.b0.a;
            jc7 jc7Var = p67Var.g.a;
            float f = this.y.k().a;
            boolean z = this.b0.l;
            en6 en6Var = new en6(ew8Var, nudVar, jc7Var, m, f, this.g0, j);
            c = this.f.c(en6Var);
            p67 p67Var3 = this.K.i;
            if (!c && p67Var3.e && m < 500000 && this.x > 0) {
                p67Var3.a.m(this.b0.s);
                c = this.f.c(en6Var);
            }
        } else {
            c = false;
        }
        this.i0 = c;
        if (c) {
            p67 p67Var4 = this.K.l;
            p67Var4.getClass();
            vn6 vn6Var = new vn6();
            vn6Var.a = this.q0 - p67Var4.p;
            float f2 = this.y.k().a;
            v2h.f(f2 > 0.0f || f2 == -3.4028235E38f);
            vn6Var.b = f2;
            long j2 = this.h0;
            v2h.f(j2 >= 0 || j2 == -9223372036854775807L);
            vn6Var.c = j2;
            wn6 wn6Var = new wn6(vn6Var);
            v2h.q(p67Var4.m == null);
            p67Var4.a.s(wn6Var);
        }
        x0();
    }

    public final void B0() {
        long j;
        float f;
        long k;
        p67 p67Var = this.K.i;
        if (p67Var != null) {
            long o = p67Var.e ? p67Var.a.o() : -9223372036854775807L;
            if (o != -9223372036854775807L) {
                if (!p67Var.g()) {
                    this.K.s(p67Var);
                    e();
                    r(false);
                    B();
                }
                P(o, true);
                if (o != this.b0.s) {
                    iv8 iv8Var = this.b0;
                    this.b0 = v(iv8Var.b, o, iv8Var.c, o, true, 5);
                }
            } else {
                qh3 qh3Var = this.y;
                boolean y = y();
                dj2 dj2Var = (dj2) qh3Var.c;
                nj0 nj0Var = (nj0) qh3Var.e;
                if (nj0Var == null || nj0Var.l() || ((y && ((nj0) qh3Var.e).n != 2) || (!((nj0) qh3Var.e).m() && (y || ((nj0) qh3Var.e).j())))) {
                    qh3Var.a = true;
                    if (qh3Var.b) {
                        dj2Var.c();
                    }
                } else {
                    mz6 mz6Var = (mz6) qh3Var.f;
                    mz6Var.getClass();
                    long o2 = mz6Var.o();
                    if (qh3Var.a) {
                        if (o2 >= dj2Var.o()) {
                            qh3Var.a = false;
                            if (qh3Var.b) {
                                dj2Var.c();
                            }
                        } else if (dj2Var.c) {
                            dj2Var.b(dj2Var.o());
                            dj2Var.c = false;
                        }
                    }
                    dj2Var.b(o2);
                    jv8 k2 = mz6Var.k();
                    if (!k2.equals((jv8) dj2Var.e)) {
                        dj2Var.a(k2);
                        ((ce4) qh3Var.d).h.c(16, k2).b();
                    }
                }
                long o3 = qh3Var.o();
                this.q0 = o3;
                long j2 = o3 - p67Var.p;
                long j3 = this.b0.s;
                if (!this.H.isEmpty() && !this.b0.b.c()) {
                    if (this.t0) {
                        this.t0 = false;
                    }
                    iv8 iv8Var2 = this.b0;
                    iv8Var2.a.b(iv8Var2.b.a);
                    int min = Math.min(this.s0, this.H.size());
                    if (min > 0 && this.H.get(min - 1) != null) {
                        mvd.f();
                        return;
                    } else {
                        if (min < this.H.size() && this.H.get(min) != null) {
                            mvd.f();
                            return;
                        }
                        this.s0 = min;
                    }
                }
                if (this.y.q()) {
                    boolean z = !this.c0.d;
                    iv8 iv8Var3 = this.b0;
                    this.b0 = v(iv8Var3.b, j2, iv8Var3.c, j2, z, 6);
                } else {
                    iv8 iv8Var4 = this.b0;
                    iv8Var4.s = j2;
                    iv8Var4.t = SystemClock.elapsedRealtime();
                }
            }
            this.b0.q = this.K.l.d();
            iv8 iv8Var5 = this.b0;
            iv8Var5.r = m(iv8Var5.q);
            iv8 iv8Var6 = this.b0;
            if (iv8Var6.l && iv8Var6.e == 3 && t0(iv8Var6.a, iv8Var6.b)) {
                iv8 iv8Var7 = this.b0;
                float f2 = 1.0f;
                if (iv8Var7.o.a == 1.0f) {
                    nh3 nh3Var = this.M;
                    long j4 = j(iv8Var7.a, iv8Var7.b.a, iv8Var7.s);
                    long j5 = this.b0.r;
                    if (nh3Var.c != -9223372036854775807L) {
                        long j6 = j4 - j5;
                        long j7 = nh3Var.m;
                        if (j7 == -9223372036854775807L) {
                            nh3Var.m = j6;
                            nh3Var.n = 0L;
                        } else {
                            nh3Var.m = Math.max(j6, (long) ((j6 * 9.999871E-4f) + (j7 * 0.999f)));
                            nh3Var.n = (long) ((9.999871E-4f * Math.abs(j6 - r9)) + (nh3Var.n * 0.999f));
                        }
                        if (nh3Var.l != -9223372036854775807L) {
                            j = 1000;
                            if (SystemClock.elapsedRealtime() - nh3Var.l < 1000) {
                                f2 = nh3Var.k;
                            }
                        } else {
                            j = 1000;
                        }
                        nh3Var.l = SystemClock.elapsedRealtime();
                        long j8 = (nh3Var.n * 3) + nh3Var.m;
                        if (nh3Var.h > j8) {
                            float X = ufe.X(j);
                            f = 1.0E-7f;
                            long[] jArr = {j8, nh3Var.e, nh3Var.h - (((long) ((nh3Var.k - 1.0f) * X)) + ((long) ((nh3Var.i - 1.0f) * X)))};
                            k = jArr[0];
                            for (int i = 1; i < 3; i++) {
                                long j9 = jArr[i];
                                if (j9 > k) {
                                    k = j9;
                                }
                            }
                            nh3Var.h = k;
                        } else {
                            f = 1.0E-7f;
                            k = ufe.k(j4 - ((long) (Math.max(0.0f, nh3Var.k - 1.0f) / 1.0E-7f)), nh3Var.h, j8);
                            nh3Var.h = k;
                            long j10 = nh3Var.g;
                            if (j10 != -9223372036854775807L && k > j10) {
                                nh3Var.h = j10;
                                k = j10;
                            }
                        }
                        long j11 = j4 - k;
                        if (Math.abs(j11) < nh3Var.a) {
                            nh3Var.k = 1.0f;
                        } else {
                            f2 = ufe.i((f * j11) + 1.0f, nh3Var.j, nh3Var.i);
                            nh3Var.k = f2;
                        }
                    }
                    if (this.y.k().a != f2) {
                        jv8 jv8Var = new jv8(f2, this.b0.o.b);
                        this.h.i(16);
                        this.y.a(jv8Var);
                        u(this.b0.o, this.y.k().a, false, false);
                    }
                }
            }
        }
    }

    public final void C() {
        r67 r67Var = this.K;
        r67Var.p();
        p67 p67Var = r67Var.m;
        if (p67Var != null) {
            ny6 ny6Var = p67Var.a;
            if ((!p67Var.d || p67Var.e) && !ny6Var.f()) {
                nud nudVar = this.b0.a;
                if (p67Var.e) {
                    ny6Var.t();
                }
                Iterator it = this.f.p.values().iterator();
                while (it.hasNext()) {
                    if (((oh3) it.next()).b) {
                        return;
                    }
                }
                if (!p67Var.d) {
                    long j = p67Var.g.b;
                    p67Var.d = true;
                    ny6Var.q(this, j);
                    return;
                }
                vn6 vn6Var = new vn6();
                vn6Var.a = this.q0 - p67Var.p;
                float f = this.y.k().a;
                v2h.f(f > 0.0f || f == -3.4028235E38f);
                vn6Var.b = f;
                long j2 = this.h0;
                v2h.f(j2 >= 0 || j2 == -9223372036854775807L);
                vn6Var.c = j2;
                wn6 wn6Var = new wn6(vn6Var);
                v2h.q(p67Var.m == null);
                ny6Var.s(wn6Var);
            }
        }
    }

    public final void C0(nud nudVar, jc7 jc7Var, nud nudVar2, jc7 jc7Var2, long j, boolean z) {
        boolean t0 = t0(nudVar, jc7Var);
        Object obj = jc7Var.a;
        if (!t0) {
            jv8 jv8Var = jc7Var.c() ? jv8.d : this.b0.o;
            qh3 qh3Var = this.y;
            if (qh3Var.k().equals(jv8Var)) {
                return;
            }
            this.h.i(16);
            qh3Var.a(jv8Var);
            u(this.b0.o, jv8Var.a, false, false);
            return;
        }
        kud kudVar = this.w;
        int i = nudVar.g(obj, kudVar).c;
        mud mudVar = this.s;
        nudVar.n(i, mudVar);
        r57 r57Var = mudVar.i;
        String str = ufe.a;
        nh3 nh3Var = this.M;
        nh3Var.getClass();
        nh3Var.c = ufe.X(r57Var.a);
        nh3Var.f = ufe.X(r57Var.b);
        nh3Var.g = ufe.X(r57Var.c);
        float f = r57Var.d;
        if (f == -3.4028235E38f) {
            f = 0.97f;
        }
        nh3Var.j = f;
        float f2 = r57Var.e;
        if (f2 == -3.4028235E38f) {
            f2 = 1.03f;
        }
        nh3Var.i = f2;
        if (f == 1.0f && f2 == 1.0f) {
            nh3Var.c = -9223372036854775807L;
        }
        nh3Var.a();
        if (j != -9223372036854775807L) {
            nh3Var.d = j(nudVar, obj, j);
            nh3Var.a();
            return;
        }
        if (!Objects.equals(!nudVar2.p() ? nudVar2.m(nudVar2.g(jc7Var2.a, kudVar).c, mudVar, 0L).a : null, mudVar.a) || z) {
            nh3Var.d = -9223372036854775807L;
            nh3Var.a();
        }
    }

    public final void D(int i) {
        zd4 zd4Var = this.c0;
        iv8 iv8Var = this.b0;
        boolean z = zd4Var.a | (zd4Var.b != iv8Var);
        zd4Var.a = z;
        zd4Var.b = iv8Var;
        if (z) {
            if (!iv8Var.a.p()) {
                iv8 iv8Var2 = this.b0;
                boolean z2 = iv8Var2.a.b(iv8Var2.b.a) != -1;
                Locale locale = Locale.US;
                iv8 iv8Var3 = this.b0;
                v2h.p(String.format(locale, "periodUid %s not found in timeline %s with size %d triggered by msg %d", iv8Var3.b.a, iv8Var3.a.getClass().getName(), Integer.valueOf(this.b0.a.o()), Integer.valueOf(i)), z2);
            }
            zd4 zd4Var2 = this.c0;
            sd4 sd4Var = this.J.b;
            sd4Var.j.f(new d34(sd4Var, zd4Var2, (byte) 10));
            this.c0 = new zd4(this.b0);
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
        cr9 cr9Var = this.a[i];
        try {
            p67 p67Var = this.K.i;
            p67Var.getClass();
            nj0 d = cr9Var.d(p67Var);
            d.getClass();
            v9a v9aVar = d.r;
            v9aVar.getClass();
            v9aVar.b();
        } catch (IOException | RuntimeException e) {
            byte b = cr9Var.a.b;
            if (b != 3 && b != 5) {
                throw e;
            }
            s4e s4eVar = this.K.i.o;
            flf.e("ExoPlayerImplInternal", "Disabling track due to error: ".concat(bx4.d(((fe4[]) s4eVar.d)[i].n())), e);
            s4e s4eVar2 = new s4e((br9[]) ((br9[]) s4eVar.c).clone(), (fe4[]) ((fe4[]) s4eVar.d).clone(), (u4e) s4eVar.e, (s35) s4eVar.f);
            ((br9[]) s4eVar2.c)[i] = null;
            ((fe4[]) s4eVar2.d)[i] = null;
            f(i);
            p67 p67Var2 = this.K.i;
            p67Var2.a(s4eVar2, this.b0.s, false, new boolean[p67Var2.j.length]);
        }
    }

    public final void F(int i, boolean z) {
        boolean[] zArr = this.c;
        if (zArr[i] != z) {
            zArr[i] = z;
            this.R.f(new td4((Object) this, i, z, (byte) 0));
        }
    }

    public final void G() {
        s(this.L.b(), true);
    }

    public final void H(yd4 yd4Var) {
        nud b;
        this.c0.a(1);
        int i = yd4Var.a;
        int i2 = yd4Var.b;
        int i3 = yd4Var.c;
        d2b d2bVar = yd4Var.d;
        wc7 wc7Var = this.L;
        ArrayList arrayList = wc7Var.c;
        v2h.f(i >= 0 && i <= i2 && i2 <= arrayList.size() && i3 >= 0);
        wc7Var.k = d2bVar;
        if (i == i2 || i == i3) {
            b = wc7Var.b();
        } else {
            int min = Math.min(i, i3);
            int max = Math.max(((i2 - i) + i3) - 1, i2 - 1);
            int i4 = ((vc7) arrayList.get(min)).d;
            ufe.W(i, i2, i3, arrayList);
            while (min <= max) {
                vc7 vc7Var = (vc7) arrayList.get(min);
                vc7Var.d = i4;
                i4 += vc7Var.a.o.e.o();
                min++;
            }
            b = wc7Var.b();
        }
        s(b, false);
    }

    public final void I() {
        this.c0.a(1);
        N(false, false, false, true);
        ph3 ph3Var = this.f;
        ConcurrentHashMap concurrentHashMap = ph3Var.p;
        long id = Thread.currentThread().getId();
        long j = ph3Var.q;
        v2h.p("Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper).", j == -1 || j == id);
        ph3Var.q = id;
        ew8 ew8Var = this.O;
        oh3 oh3Var = (oh3) concurrentHashMap.get(ew8Var);
        if (oh3Var == null) {
            oh3 oh3Var2 = new oh3();
            oh3Var2.a = 1;
            concurrentHashMap.put(ew8Var, oh3Var2);
        } else {
            oh3Var.a++;
        }
        oh3 oh3Var3 = (oh3) concurrentHashMap.get(ew8Var);
        oh3Var3.getClass();
        Integer num = (Integer) ph3Var.o.get(ew8Var.a);
        int intValue = (num == null || num.intValue() == -1) ? ph3Var.l : num.intValue();
        if (intValue == -1) {
            intValue = 13107200;
        }
        oh3Var3.c = intValue;
        oh3Var3.b = false;
        o0(this.b0.a.p() ? 4 : 2);
        iv8 iv8Var = this.b0;
        boolean z = iv8Var.l;
        A0(this.T.c(iv8Var.e, z), iv8Var.n, iv8Var.m, z);
        wc7 wc7Var = this.L;
        ArrayList arrayList = wc7Var.c;
        v2h.q(!wc7Var.l);
        for (int i = 0; i < arrayList.size(); i++) {
            vc7 vc7Var = (vc7) arrayList.get(i);
            wc7Var.e(vc7Var);
            wc7Var.h.add(vc7Var);
        }
        wc7Var.l = true;
        this.h.j(2);
    }

    public final void J(ew2 ew2Var) {
        r6b r6bVar;
        try {
            N(true, false, true, false);
            K();
            ph3 ph3Var = this.f;
            ew8 ew8Var = this.O;
            ConcurrentHashMap concurrentHashMap = ph3Var.p;
            oh3 oh3Var = (oh3) concurrentHashMap.get(ew8Var);
            if (oh3Var != null) {
                int i = oh3Var.a - 1;
                oh3Var.a = i;
                if (i == 0) {
                    concurrentHashMap.remove(ew8Var);
                    ph3Var.d();
                }
            }
            if (ph3Var.p.isEmpty()) {
                ph3Var.q = -1L;
            }
            n20 n20Var = this.T;
            n20Var.c = null;
            n20Var.a();
            n20Var.b(0);
            aj3 aj3Var = this.d;
            if (aj3Var.h != null) {
                v2h.p("DefaultTrackSelector is accessed on the wrong thread.", Thread.currentThread().equals(aj3Var.h));
            }
            if (Build.VERSION.SDK_INT >= 32 && (r6bVar = aj3Var.i) != null) {
                r6bVar.e();
                aj3Var.i = null;
            }
            aj3Var.a = null;
            aj3Var.b = null;
            o0(1);
        } finally {
            this.h.h();
            this.n.r();
            ew2Var.e();
        }
    }

    public final void K() {
        for (int i = 0; i < this.a.length; i++) {
            nj0 nj0Var = this.b[i];
            synchronized (nj0Var.a) {
                nj0Var.M = null;
            }
            cr9 cr9Var = this.a[i];
            nj0 nj0Var2 = cr9Var.a;
            v2h.q(nj0Var2.n == 0);
            nj0Var2.t();
            cr9Var.e = false;
            nj0 nj0Var3 = cr9Var.c;
            if (nj0Var3 != null) {
                v2h.q(nj0Var3.n == 0);
                nj0Var3.t();
                cr9Var.f = false;
            }
        }
    }

    public final void L(int i, int i2, d2b d2bVar) {
        this.c0.a(1);
        wc7 wc7Var = this.L;
        wc7Var.getClass();
        v2h.f(i >= 0 && i <= i2 && i2 <= wc7Var.c.size());
        wc7Var.k = d2bVar;
        wc7Var.f(i, i2);
        s(wc7Var.b(), false);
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
        r67 r67Var = this.K;
        p67 p67Var = r67Var.i;
        p67 f2 = r67Var.f();
        s4e s4eVar = null;
        p67 p67Var2 = p67Var;
        boolean z2 = true;
        while (p67Var2 != null && p67Var2.e) {
            iv8 iv8Var = this.b0;
            s4e j = p67Var2.j(f, iv8Var.a, iv8Var.l);
            s4e s4eVar2 = p67Var2 == this.K.i ? j : s4eVar;
            s4e s4eVar3 = p67Var2.o;
            fe4[] fe4VarArr = (fe4[]) j.d;
            boolean z3 = false;
            if (((fe4[]) s4eVar3.d).length == fe4VarArr.length) {
                int i3 = 0;
                while (i3 < fe4VarArr.length) {
                    if (j.p(s4eVar3, i3)) {
                        i3++;
                        s4eVar2 = s4eVar2;
                        j = j;
                    }
                }
                s4e s4eVar4 = s4eVar2;
                if (p67Var2 == f2) {
                    z2 = false;
                }
                p67Var2 = p67Var2.m;
                s4eVar = s4eVar4;
            }
            r67 r67Var2 = this.K;
            if (z2) {
                p67 p67Var3 = r67Var2.i;
                boolean z4 = (r67Var2.s(p67Var3) & 1) != 0;
                boolean[] zArr = new boolean[this.a.length];
                s4eVar2.getClass();
                long a = p67Var3.a(s4eVar2, this.b0.s, z4, zArr);
                iv8 iv8Var2 = this.b0;
                if (iv8Var2.e == 4 || a == iv8Var2.s) {
                    z = false;
                } else {
                    z = false;
                    z3 = true;
                }
                iv8 iv8Var3 = this.b0;
                boolean z5 = z;
                i = 4;
                this.b0 = v(iv8Var3.b, a, iv8Var3.c, iv8Var3.d, z3, 5);
                if (z3) {
                    P(a, true);
                }
                e();
                boolean[] zArr2 = new boolean[this.a.length];
                int i4 = z5;
                while (true) {
                    cr9[] cr9VarArr = this.a;
                    if (i4 >= cr9VarArr.length) {
                        break;
                    }
                    int c = cr9VarArr[i4].c();
                    zArr2[i4] = this.a[i4].j();
                    cr9 cr9Var = this.a[i4];
                    v9a v9aVar = p67Var3.c[i4];
                    qh3 qh3Var = this.y;
                    long j2 = this.q0;
                    boolean z6 = zArr[i4];
                    nj0 nj0Var = cr9Var.a;
                    if (cr9.k(nj0Var)) {
                        if (v9aVar != nj0Var.r) {
                            cr9Var.a(nj0Var, qh3Var);
                        } else if (z6) {
                            nj0Var.D(j2, z5, true);
                        }
                    }
                    nj0 nj0Var2 = cr9Var.c;
                    if (nj0Var2 != null && cr9.k(nj0Var2)) {
                        if (v9aVar != nj0Var2.r) {
                            cr9Var.a(nj0Var2, qh3Var);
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
                Z(p67Var3);
            } else {
                i = 4;
                r67Var2.s(p67Var2);
                if (p67Var2.e) {
                    long max = Math.max(p67Var2.g.b, this.q0 - p67Var2.p);
                    if (this.S) {
                        int i5 = 0;
                        while (true) {
                            cr9[] cr9VarArr2 = this.a;
                            if (i5 < cr9VarArr2.length) {
                                if (this.K.k[i5] == p67Var2 && cr9VarArr2[i5].h(p67Var2)) {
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
                    p67Var2.a(j, max, false, new boolean[p67Var2.j.length]);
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
        nud nudVar;
        nud nudVar2;
        jc7 jc7Var;
        j4e j4eVar;
        s4e s4eVar;
        List list;
        this.h.i(2);
        this.Y = false;
        if (this.Z != null) {
            this.c0.a(1);
            this.Z = null;
        }
        this.u0 = null;
        D0(false, true);
        qh3 qh3Var = this.y;
        qh3Var.b = false;
        dj2 dj2Var = (dj2) qh3Var.c;
        if (dj2Var.c) {
            dj2Var.b(dj2Var.o());
            dj2Var.c = false;
        }
        this.q0 = 1000000000000L;
        for (int i = 0; i < this.a.length; i++) {
            try {
                f(i);
            } catch (bd4 | RuntimeException e) {
                flf.e("ExoPlayerImplInternal", "Disable failed.", e);
            }
        }
        this.x0 = -9223372036854775807L;
        if (z) {
            for (cr9 cr9Var : this.a) {
                try {
                    cr9Var.n();
                } catch (RuntimeException e2) {
                    flf.e("ExoPlayerImplInternal", "Reset failed.", e2);
                }
            }
        }
        this.o0 = 0;
        iv8 iv8Var = this.b0;
        jc7 jc7Var2 = iv8Var.b;
        long j4 = iv8Var.s;
        if (!this.b0.b.c()) {
            iv8 iv8Var2 = this.b0;
            kud kudVar = this.w;
            jc7 jc7Var3 = iv8Var2.b;
            nud nudVar3 = iv8Var2.a;
            if (!nudVar3.p() && !nudVar3.g(jc7Var3.a, kudVar).f) {
                j = this.b0.s;
                if (z2) {
                    j2 = j4;
                    j3 = j;
                    z5 = false;
                } else {
                    this.p0 = null;
                    Pair k = k(this.b0.a);
                    jc7Var2 = (jc7) k.first;
                    long longValue = ((Long) k.second).longValue();
                    z5 = jc7Var2.equals(this.b0.b) ? false : true;
                    j2 = longValue;
                    j3 = -9223372036854775807L;
                }
                this.K.b();
                this.i0 = false;
                nudVar = this.b0.a;
                if (z3 || !(nudVar instanceof nw8)) {
                    nudVar2 = nudVar;
                } else {
                    nw8 nw8Var = (nw8) nudVar;
                    d2b d2bVar = this.L.k;
                    nud[] nudVarArr = nw8Var.k;
                    nud[] nudVarArr2 = new nud[nudVarArr.length];
                    for (int i2 = 0; i2 < nudVarArr.length; i2++) {
                        nudVarArr2[i2] = new mw8(nudVarArr[i2]);
                    }
                    nudVar2 = new nw8(nudVarArr2, nw8Var.l, d2bVar);
                    if (jc7Var2.b != -1) {
                        nudVar2.g(jc7Var2.a, this.w);
                        int i3 = this.w.c;
                        mud mudVar = this.s;
                        nudVar2.m(i3, mudVar, 0L);
                        if (mudVar.a()) {
                            jc7Var = new jc7(jc7Var2.d, jc7Var2.a);
                            iv8 iv8Var3 = this.b0;
                            int i4 = iv8Var3.e;
                            bd4 bd4Var = z4 ? null : iv8Var3.f;
                            if (z5) {
                                j4eVar = j4e.d;
                                s4eVar = this.e;
                                uv4 uv4Var = r06.b;
                                list = up9.e;
                            } else {
                                j4eVar = iv8Var3.h;
                                s4eVar = iv8Var3.i;
                                list = iv8Var3.j;
                            }
                            this.b0 = new iv8(nudVar2, jc7Var, j3, j2, i4, bd4Var, false, j4eVar, s4eVar, list, jc7Var, iv8Var3.l, iv8Var3.m, iv8Var3.n, iv8Var3.o, j2, 0L, j2, 0L, false);
                            if (z3) {
                                r67 r67Var = this.K;
                                if (!r67Var.q.isEmpty()) {
                                    ArrayList arrayList = new ArrayList();
                                    for (int i5 = 0; i5 < r67Var.q.size(); i5++) {
                                        ((p67) r67Var.q.get(i5)).i();
                                    }
                                    r67Var.q = arrayList;
                                    r67Var.m = null;
                                    r67Var.p();
                                }
                                wc7 wc7Var = this.L;
                                HashMap hashMap = wc7Var.g;
                                for (uc7 uc7Var : hashMap.values()) {
                                    try {
                                        uc7Var.a.p(uc7Var.b);
                                    } catch (RuntimeException e3) {
                                        flf.e("MediaSourceList", "Failed to release child source.", e3);
                                    }
                                    kj0 kj0Var = uc7Var.a;
                                    tc7 tc7Var = uc7Var.c;
                                    kj0Var.s(tc7Var);
                                    uc7Var.a.r(tc7Var);
                                }
                                hashMap.clear();
                                wc7Var.h.clear();
                                wc7Var.l = false;
                                return;
                            }
                            return;
                        }
                    }
                }
                jc7Var = jc7Var2;
                iv8 iv8Var32 = this.b0;
                int i42 = iv8Var32.e;
                if (z4) {
                }
                if (z5) {
                }
                this.b0 = new iv8(nudVar2, jc7Var, j3, j2, i42, bd4Var, false, j4eVar, s4eVar, list, jc7Var, iv8Var32.l, iv8Var32.m, iv8Var32.n, iv8Var32.o, j2, 0L, j2, 0L, false);
                if (z3) {
                }
            }
        }
        j = this.b0.c;
        if (z2) {
        }
        this.K.b();
        this.i0 = false;
        nudVar = this.b0.a;
        if (z3) {
        }
        nudVar2 = nudVar;
        jc7Var = jc7Var2;
        iv8 iv8Var322 = this.b0;
        int i422 = iv8Var322.e;
        if (z4) {
        }
        if (z5) {
        }
        this.b0 = new iv8(nudVar2, jc7Var, j3, j2, i422, bd4Var, false, j4eVar, s4eVar, list, jc7Var, iv8Var322.l, iv8Var322.m, iv8Var322.n, iv8Var322.o, j2, 0L, j2, 0L, false);
        if (z3) {
        }
    }

    public final void O() {
        p67 p67Var = this.K.i;
        this.f0 = p67Var != null && p67Var.g.h && this.e0;
    }

    public final void P(long j, boolean z) {
        p67 p67Var = this.K.i;
        long j2 = j + (p67Var == null ? 1000000000000L : p67Var.p);
        this.q0 = j2;
        ((dj2) this.y.c).b(j2);
        for (cr9 cr9Var : this.a) {
            long j3 = this.q0;
            nj0 d = cr9Var.d(p67Var);
            if (d != null) {
                d.D(j3, false, z);
            }
        }
        for (p67 p67Var2 = r0.i; p67Var2 != null; p67Var2 = p67Var2.m) {
            for (fe4 fe4Var : (fe4[]) p67Var2.o.d) {
                if (fe4Var != null) {
                    fe4Var.s();
                }
            }
        }
    }

    public final void Q(nud nudVar, nud nudVar2) {
        if (nudVar.p() && nudVar2.p()) {
            return;
        }
        ArrayList arrayList = this.H;
        int size = arrayList.size() - 1;
        if (size < 0) {
            Collections.sort(arrayList);
        } else {
            rw2.u(arrayList.get(size));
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
        for (cr9 cr9Var : this.a) {
            long j3 = this.q0;
            long j4 = this.r0;
            nj0 nj0Var = cr9Var.c;
            nj0 nj0Var2 = cr9Var.a;
            long g = cr9.k(nj0Var2) ? nj0Var2.g(j3, j4) : Long.MAX_VALUE;
            if (nj0Var != null && nj0Var.n != 0) {
                g = Math.min(g, nj0Var.g(j3, j4));
            }
            r2 = Math.min(r2, ufe.n0(g));
        }
        if (this.b0.m()) {
            p67 p67Var = this.K.i;
            if ((p67Var != null ? p67Var.m : null) != null) {
                if ((ufe.X(r2) * this.b0.o.a) + this.q0 >= r1.e()) {
                    r2 = Math.min(r2, j2);
                }
            }
        }
        this.h.a.sendEmptyMessageAtTime(2, j + r2);
    }

    public final void U(boolean z) {
        jc7 jc7Var = this.K.i.g.a;
        long W = W(jc7Var, this.b0.s, true, false);
        if (W != this.b0.s) {
            iv8 iv8Var = this.b0;
            this.b0 = v(jc7Var, W, iv8Var.c, iv8Var.d, z, 5);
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
    public final void V(be4 be4Var) {
        jc7 u;
        boolean z;
        long j;
        long j2;
        boolean z2;
        jc7 jc7Var;
        long j3;
        long j4;
        long j5;
        long j6;
        iv8 iv8Var;
        int i;
        long j7;
        int i2;
        long j8;
        jc7 jc7Var2;
        long j9;
        long W;
        iv8 iv8Var2;
        jc7 jc7Var3;
        nud nudVar;
        long j10;
        ce4 ce4Var = this;
        if (ce4Var.Y) {
            if (ce4Var.Z != null) {
                ce4Var.a0++;
                ce4Var.c0.a(1);
            }
            ce4Var.Z = be4Var;
            return;
        }
        ce4Var.c0.a(1);
        Pair R = R(ce4Var.b0.a, be4Var, true, ce4Var.j0, ce4Var.k0, ce4Var.s, ce4Var.w);
        if (R == null) {
            Pair k = ce4Var.k(ce4Var.b0.a);
            u = (jc7) k.first;
            j2 = ((Long) k.second).longValue();
            z = !ce4Var.b0.a.p();
            j = -9223372036854775807L;
        } else {
            Object obj = R.first;
            long longValue = ((Long) R.second).longValue();
            long j11 = be4Var.c == -9223372036854775807L ? -9223372036854775807L : longValue;
            r67 r67Var = ce4Var.K;
            iv8 iv8Var3 = ce4Var.b0;
            u = r67Var.u(iv8Var3, iv8Var3.a, obj, longValue, true, false);
            if (u.c()) {
                ce4Var.b0.a.g(u.a, ce4Var.w);
                if (ce4Var.w.e(u.b) == u.c) {
                    ce4Var.w.getClass();
                    ha haVar = ha.c;
                }
                ce4Var.w.getClass();
                ha.c.a(u.b).getClass();
                z = true;
                j = Math.max(j11, 0L);
                j2 = 0;
            } else {
                z = be4Var.c == -9223372036854775807L;
                j = j11;
                j2 = longValue;
            }
        }
        try {
            try {
                if (ce4Var.b0.a.p()) {
                    ce4Var.p0 = be4Var;
                } else {
                    iv8 iv8Var4 = ce4Var.b0;
                    if (R == null) {
                        if (iv8Var4.e != 1) {
                            ce4Var.o0(4);
                        }
                        ce4Var.N(false, true, false, true);
                    } else {
                        try {
                            if (u.equals(iv8Var4.b)) {
                                try {
                                    p67 p67Var = ce4Var.K.i;
                                    if (p67Var == null || !p67Var.e || j2 == 0) {
                                        j6 = j2;
                                    } else {
                                        ny6 ny6Var = p67Var.a;
                                        long j12 = ce4Var.s.l;
                                        if (ce4Var.X && j12 != -9223372036854775807L) {
                                            ce4Var.W.getClass();
                                        }
                                        j6 = ny6Var.i(j2, ce4Var.V);
                                    }
                                    if (ufe.n0(j6) == ufe.n0(ce4Var.b0.s) && ((i = (iv8Var = ce4Var.b0).e) == 2 || i == 3)) {
                                        j7 = iv8Var.s;
                                        i2 = 2;
                                        j8 = j7;
                                        z2 = z;
                                        jc7Var2 = u;
                                        j9 = j;
                                        ce4Var.b0 = ce4Var.v(jc7Var2, j7, j9, j8, z2, i2);
                                    }
                                    z2 = z;
                                    jc7Var = u;
                                    j5 = j;
                                } catch (Throwable th) {
                                    th = th;
                                    z2 = z;
                                    jc7Var = u;
                                    j5 = j;
                                    j3 = j5;
                                    j4 = j2;
                                    ce4Var.b0 = ce4Var.v(jc7Var, j4, j3, j4, z2, 2);
                                    throw th;
                                }
                            } else {
                                z2 = z;
                                jc7Var = u;
                                j5 = j;
                                j6 = j2;
                            }
                            ce4Var.C0(nudVar, jc7Var3, nudVar, iv8Var2.b, j10, true);
                            jc7Var2 = jc7Var3;
                            j9 = j10;
                            j7 = W;
                            i2 = 2;
                            j8 = j7;
                            ce4Var = this;
                            ce4Var.b0 = ce4Var.v(jc7Var2, j7, j9, j8, z2, i2);
                        } catch (Throwable th2) {
                            th = th2;
                            jc7Var = jc7Var3;
                            j3 = j10;
                            j4 = W;
                            ce4Var.b0 = ce4Var.v(jc7Var, j4, j3, j4, z2, 2);
                            throw th;
                        }
                        W = ce4Var.W(jc7Var, j6, ce4Var.y(), ce4Var.b0.e == 4);
                        z2 |= j2 != W;
                        iv8Var2 = ce4Var.b0;
                        jc7Var3 = jc7Var;
                        nudVar = iv8Var2.a;
                        j10 = j5;
                    }
                }
                z2 = z;
                jc7Var2 = u;
                j7 = j2;
                j9 = j;
                i2 = 2;
                j8 = j7;
                ce4Var = this;
                ce4Var.b0 = ce4Var.v(jc7Var2, j7, j9, j8, z2, i2);
            } catch (Throwable th3) {
                th = th3;
                z2 = z;
                jc7Var = u;
                j4 = j2;
                j3 = j;
            }
        } catch (Throwable th4) {
            th = th4;
            z2 = z;
            jc7Var = u;
            j3 = j;
        }
    }

    public final long W(jc7 jc7Var, long j, boolean z, boolean z2) {
        r67 r67Var;
        byte b;
        w0();
        boolean z3 = true;
        D0(false, true);
        if (z2 || this.b0.e == 3) {
            o0(2);
        }
        p67 p67Var = this.K.i;
        p67 p67Var2 = p67Var;
        while (p67Var2 != null && !jc7Var.equals(p67Var2.g.a)) {
            p67Var2 = p67Var2.m;
        }
        if (z || p67Var != p67Var2 || (p67Var2 != null && p67Var2.p + j < 0)) {
            for (int i = 0; i < this.a.length; i++) {
                f(i);
            }
            this.x0 = -9223372036854775807L;
            if (p67Var2 != null) {
                while (true) {
                    r67Var = this.K;
                    if (r67Var.i == p67Var2) {
                        break;
                    }
                    r67Var.a();
                }
                r67Var.s(p67Var2);
                p67Var2.p = 1000000000000L;
                v2h.q(!y());
                i(this.K.d().e(), new boolean[this.a.length]);
                Z(p67Var2);
            }
        }
        e();
        if (this.X) {
            for (cr9 cr9Var : this.a) {
                if (cr9Var.j() && ((b = cr9Var.a.b) == 2 || b == 4)) {
                    this.Y = true;
                    break;
                }
            }
        }
        r67 r67Var2 = this.K;
        if (p67Var2 != null) {
            r67Var2.s(p67Var2);
            if (!p67Var2.e) {
                p67Var2.g = p67Var2.g.b(j, -9223372036854775807L);
            } else if (p67Var2.f) {
                if (this.X) {
                    this.W.getClass();
                    if (!this.b0.a.p() && p67Var2.g.a.equals(this.b0.b)) {
                        long j2 = p67Var2.p + j;
                        boolean z4 = true;
                        for (cr9 cr9Var2 : this.a) {
                            if (cr9Var2.j()) {
                                nj0 d = cr9Var2.d(p67Var2);
                                z4 &= d != null && d.I(j2);
                            }
                        }
                        if (z4) {
                            ny6 ny6Var = p67Var2.a;
                            long j3 = this.b0.s;
                            cga cgaVar = cga.e;
                            if (ny6Var.i(j3, cgaVar) == p67Var2.a.i(j, cgaVar)) {
                                z3 = false;
                            }
                        }
                    }
                }
                j = p67Var2.a.l(j);
                p67Var2.a.m(j - this.x);
            }
            P(j, z3);
            B();
        } else {
            r67Var2.b();
            P(j, true);
        }
        r(false);
        this.h.j(2);
        return j;
    }

    public final void X(iw8 iw8Var) {
        iw8Var.getClass();
        tzb tzbVar = this.h;
        if (iw8Var.e != this.r) {
            tzbVar.c(15, iw8Var).b();
            return;
        }
        synchronized (iw8Var) {
        }
        try {
            iw8Var.a.d(iw8Var.c, iw8Var.d);
            iw8Var.a(true);
            int i = this.b0.e;
            if (i == 3 || i == 2) {
                tzbVar.j(2);
            }
        } catch (Throwable th) {
            iw8Var.a(true);
            throw th;
        }
    }

    public final void Y(iw8 iw8Var) {
        Looper looper = iw8Var.e;
        if (looper.getThread().isAlive()) {
            this.I.a(looper, null).f(new f24(this, iw8Var));
        } else {
            flf.g("TAG", "Trying to send message on a dead thread.");
            iw8Var.a(false);
        }
    }

    public final void Z(p67 p67Var) {
        for (int i = 0; i < this.a.length; i++) {
            p67Var.h[i] = true;
        }
    }

    @Override // kie
    public final void a(long j, long j2, bx4 bx4Var, MediaFormat mediaFormat) {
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
        r6b r6bVar;
        ce4 ce4Var;
        aj3 aj3Var = this.d;
        if (!aj3Var.j.equals(c20Var)) {
            aj3Var.j = c20Var;
            if (aj3Var.g.A0 && Build.VERSION.SDK_INT >= 32 && (r6bVar = aj3Var.i) != null && r6bVar.b && (ce4Var = aj3Var.a) != null) {
                ce4Var.h.c(10, null).b();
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
                        flf.g("AudioFocusManager", "Specify a proper usage in the audio attributes for audio focus handling. Using AUDIOFOCUS_GAIN by default.");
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
                        g09.q(i, "Unidentified audio usage: ", "AudioFocusManager");
                        break;
                    case 16:
                        b = 4;
                        break;
                }
                n20Var.f = b;
                v2h.e("Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.", b != 1 || b == 0);
            }
            b = 0;
            n20Var.f = b;
            v2h.e("Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.", b != 1 || b == 0);
        }
        iv8 iv8Var = this.b0;
        boolean z2 = iv8Var.l;
        A0(n20Var.c(iv8Var.e, z2), iv8Var.n, iv8Var.m, z2);
    }

    public final void b(xd4 xd4Var, int i) {
        this.c0.a(1);
        wc7 wc7Var = this.L;
        if (i == -1) {
            i = wc7Var.c.size();
        }
        s(wc7Var.a(i, xd4Var.a, xd4Var.b), false);
    }

    public final void b0(int i) {
        for (cr9 cr9Var : this.a) {
            nj0 nj0Var = cr9Var.a;
            byte b = nj0Var.b;
            if (b == 1 || b == 2) {
                nj0Var.d(10, Integer.valueOf(i));
                nj0 nj0Var2 = cr9Var.c;
                if (nj0Var2 != null) {
                    nj0Var2.d(10, Integer.valueOf(i));
                }
            }
        }
    }

    public final void c() {
        for (cr9 cr9Var : this.a) {
            cca ccaVar = this.X ? this.W : null;
            cr9Var.a.d(18, ccaVar);
            nj0 nj0Var = cr9Var.c;
            if (nj0Var != null) {
                nj0Var.d(18, ccaVar);
            }
        }
    }

    @Override // rpa
    public final void c0(spa spaVar) {
        this.h.c(9, (o67) spaVar).b();
    }

    public final boolean d() {
        if (this.S) {
            for (cr9 cr9Var : this.a) {
                if (cr9Var.g()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void d0(boolean z, ew2 ew2Var) {
        if (this.l0 != z) {
            this.l0 = z;
            if (!z) {
                for (cr9 cr9Var : this.a) {
                    cr9Var.n();
                }
            }
        }
        if (ew2Var != null) {
            ew2Var.e();
        }
    }

    public final void e() {
        nj0 nj0Var;
        if (this.S && d()) {
            for (cr9 cr9Var : this.a) {
                int c = cr9Var.c();
                qh3 qh3Var = this.y;
                if (cr9Var.g()) {
                    byte b = cr9Var.d;
                    byte b2 = 1;
                    boolean z = b == 5 || b == 2;
                    if (b != 5 && b != 3) {
                        b2 = 0;
                    }
                    if (z) {
                        try {
                            nj0Var = cr9Var.a;
                        } catch (RuntimeException e) {
                            flf.e("RendererHolder", "Disable prewarming failed.", e);
                        }
                    } else {
                        nj0Var = cr9Var.c;
                        nj0Var.getClass();
                    }
                    cr9Var.a(nj0Var, qh3Var);
                    try {
                        cr9Var.l(z);
                    } catch (RuntimeException e2) {
                        flf.e("RendererHolder", "Reset prewarming failed.", e2);
                    }
                    cr9Var.d = b2;
                }
                this.o0 -= c - cr9Var.c();
            }
            this.x0 = -9223372036854775807L;
        }
    }

    public final void e0(vd4 vd4Var) {
        for (cr9 cr9Var : this.a) {
            nj0 nj0Var = cr9Var.a;
            if (nj0Var.b == 4) {
                nj0Var.d(23, vd4Var);
                nj0 nj0Var2 = cr9Var.c;
                if (nj0Var2 != null) {
                    nj0Var2.d(23, vd4Var);
                }
            }
        }
    }

    public final void f(int i) {
        cr9[] cr9VarArr = this.a;
        int c = cr9VarArr[i].c();
        cr9 cr9Var = cr9VarArr[i];
        nj0 nj0Var = cr9Var.a;
        qh3 qh3Var = this.y;
        cr9Var.a(nj0Var, qh3Var);
        nj0 nj0Var2 = cr9Var.c;
        if (nj0Var2 != null) {
            byte b = cr9Var.d;
            boolean z = true;
            if (b != 5 && b != 1 && b != 3) {
                z = false;
            }
            cr9Var.a(nj0Var2, qh3Var);
            cr9Var.l(false);
            if (z) {
                nj0 nj0Var3 = cr9Var.a;
                nj0Var2.getClass();
                nj0Var2.d(17, nj0Var3);
            }
        }
        cr9Var.d = (byte) 0;
        F(i, false);
        this.o0 -= c;
    }

    public final void f0(xd4 xd4Var) {
        this.c0.a(1);
        int i = xd4Var.c;
        d2b d2bVar = xd4Var.b;
        ArrayList arrayList = xd4Var.a;
        if (i != -1) {
            this.p0 = new be4(new nw8(arrayList, d2bVar), xd4Var.c, xd4Var.d);
        }
        wc7 wc7Var = this.L;
        ArrayList arrayList2 = wc7Var.c;
        wc7Var.f(0, arrayList2.size());
        s(wc7Var.a(arrayList2.size(), arrayList, d2bVar), false);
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
        iv8 iv8Var;
        long j3;
        boolean z4;
        boolean z5;
        long j4;
        boolean z6;
        boolean z7;
        iv8 iv8Var2;
        int i2;
        byte b;
        long j5;
        q67 e;
        p67 p67Var;
        long j6;
        int i3;
        p67 d;
        p67 d2;
        byte b2;
        cr9[] cr9VarArr;
        r67 r67Var;
        boolean z8;
        p67 p67Var2;
        p67 p67Var3;
        int i4;
        p67 a;
        boolean z9;
        byte b3;
        int i5;
        int i6;
        int i7;
        boolean z10;
        p67[] p67VarArr;
        byte b4;
        p67 p67Var4;
        byte b5;
        byte b6;
        p67 c;
        p67 p67Var5;
        boolean z11;
        s4e s4eVar;
        long j7;
        boolean z12;
        this.I.getClass();
        long uptimeMillis = SystemClock.uptimeMillis();
        this.h.i(2);
        iv8 iv8Var3 = this.b0;
        int i8 = iv8Var3.e;
        if (i8 == 1 || i8 == 4) {
            return;
        }
        int i9 = 0;
        if (iv8Var3.a.p() || !this.L.l) {
            j = uptimeMillis;
            i = 5;
        } else {
            this.K.r(this.q0);
            r67 r67Var2 = this.K;
            p67 p67Var6 = r67Var2.l;
            if (p67Var6 == null || (!p67Var6.g.i && p67Var6.g() && r67Var2.l.g.e != -9223372036854775807L && r67Var2.n < 100)) {
                r67 r67Var3 = this.K;
                long j8 = this.q0;
                iv8 iv8Var4 = this.b0;
                j5 = -9223372036854775807L;
                p67 p67Var7 = r67Var3.l;
                if (p67Var7 == null) {
                    j = uptimeMillis;
                    e = r67Var3.h(iv8Var4.a, iv8Var4.b, iv8Var4.c, iv8Var4.s, -9223372036854775807L);
                } else {
                    j = uptimeMillis;
                    e = r67Var3.e(iv8Var4.a, p67Var7, j8);
                }
                if (e != null) {
                    r67 r67Var4 = this.K;
                    p67 p67Var8 = r67Var4.l;
                    long j9 = p67Var8 == null ? 1000000000000L : (p67Var8.p + p67Var8.g.e) - e.b;
                    int i10 = 0;
                    while (true) {
                        if (i10 >= r67Var4.q.size()) {
                            p67Var = null;
                            break;
                        }
                        q67 q67Var = ((p67) r67Var4.q.get(i10)).g;
                        long j10 = q67Var.e;
                        long j11 = e.e;
                        if ((j10 == -9223372036854775807L || j10 == j11) && q67Var.b == e.b && q67Var.a.equals(e.a)) {
                            p67Var = (p67) r67Var4.q.remove(i10);
                            break;
                        }
                        i10++;
                    }
                    if (p67Var == null) {
                        ce4 ce4Var = (ce4) r67Var4.e.b;
                        nj0[] nj0VarArr = ce4Var.b;
                        aj3 aj3Var = ce4Var.d;
                        ph3 ph3Var = ce4Var.f;
                        ew8 ew8Var = ce4Var.O;
                        ph3Var.getClass();
                        s63 s63Var = new s63(ph3Var, ew8Var);
                        wc7 wc7Var = ce4Var.L;
                        s4e s4eVar2 = ce4Var.e;
                        ce4Var.w0.getClass();
                        p67Var = new p67(nj0VarArr, j9, aj3Var, s63Var, wc7Var, e, s4eVar2);
                    } else {
                        p67Var.g = e;
                        p67Var.p = j9;
                    }
                    p67 p67Var9 = r67Var4.l;
                    if (p67Var9 == null) {
                        r67Var4.i = p67Var;
                        Arrays.fill(r67Var4.j, p67Var);
                        Arrays.fill(r67Var4.k, p67Var);
                    } else if (p67Var != p67Var9.m) {
                        p67Var9.b();
                        p67Var9.m = p67Var;
                        p67Var9.c();
                    }
                    r67Var4.o = null;
                    r67Var4.l = p67Var;
                    r67Var4.n++;
                    r67Var4.q();
                    if (!p67Var.d) {
                        long j12 = e.b;
                        p67Var.d = true;
                        p67Var.a.q(this, j12);
                    } else if (p67Var.e) {
                        this.h.c(8, p67Var.a).b();
                    }
                    if (this.K.i == p67Var) {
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
            r67 r67Var5 = this.K;
            long j13 = 10000000;
            if (!this.f0 && this.S && !this.y0 && !d() && (c = r67Var5.c()) != null && c == r67Var5.d() && (p67Var5 = c.m) != null && (z11 = p67Var5.e)) {
                v2h.q(z11);
                if (((long) ((p67Var5.e() - this.q0) / this.y.k().a)) > 10000000) {
                    j6 = 10000000;
                    i3 = 0;
                } else {
                    int i11 = 0;
                    while (true) {
                        p67[] p67VarArr2 = r67Var5.k;
                        if (i11 >= p67VarArr2.length) {
                            break;
                        }
                        p67 p67Var10 = p67VarArr2[i11];
                        p67Var10.getClass();
                        p67VarArr2[i11] = p67Var10.m;
                        r67Var5.q();
                        i11++;
                    }
                    cr9[] cr9VarArr2 = this.a;
                    i9 = 0;
                    p67 c2 = r67Var5.c();
                    if (c2 != null) {
                        s4e s4eVar3 = c2.o;
                        boolean z13 = false;
                        while (i9 < cr9VarArr2.length) {
                            if (s4eVar3.q(i9)) {
                                cr9 cr9Var = cr9VarArr2[i9];
                                if (cr9Var.c == null || cr9Var.g()) {
                                    s4eVar = s4eVar3;
                                    j7 = j13;
                                    z12 = false;
                                } else {
                                    cr9 cr9Var2 = cr9VarArr2[i9];
                                    v2h.q(!cr9Var2.g());
                                    if (cr9.k(cr9Var2.a)) {
                                        cr9Var2.d = (byte) 4;
                                    } else {
                                        nj0 nj0Var = cr9Var2.c;
                                        if (nj0Var != null && nj0Var.n != 0) {
                                            cr9Var2.d = (byte) 5;
                                        } else if (cr9Var2.d == 0) {
                                            cr9Var2.d = (byte) 2;
                                        } else {
                                            cr9Var2.d = (byte) 3;
                                        }
                                    }
                                    s4eVar = s4eVar3;
                                    j7 = j13;
                                    z12 = false;
                                    h(c2, i9, false, c2.e());
                                }
                            } else {
                                s4eVar = s4eVar3;
                                j7 = j13;
                                z12 = z13;
                            }
                            i9++;
                            z13 = z12;
                            s4eVar3 = s4eVar;
                            j13 = j7;
                        }
                        j6 = j13;
                        boolean z14 = z13;
                        i3 = z14;
                        if (d()) {
                            this.x0 = c2.a.o();
                            i3 = z14;
                            if (!c2.g()) {
                                r67Var5.s(c2);
                                r(z14);
                                B();
                                i3 = z14;
                            }
                        }
                    }
                }
                boolean z15 = this.S;
                cr9[] cr9VarArr3 = this.a;
                r67 r67Var6 = this.K;
                d = r67Var6.d();
                if (d != null) {
                    if (d.m != null && !this.f0) {
                        p67 d3 = r67Var6.d();
                        if (d3.e) {
                            cr9[] cr9VarArr4 = this.a;
                            int length = cr9VarArr4.length;
                            int i12 = i3;
                            while (true) {
                                if (i12 < length) {
                                    cr9 cr9Var3 = cr9VarArr4[i12];
                                    if (!cr9Var3.e(d3, cr9Var3.a) || !cr9Var3.e(d3, cr9Var3.c)) {
                                        break;
                                    } else {
                                        i12++;
                                    }
                                } else if (!d() || r67Var6.c() != r67Var6.d()) {
                                    p67 p67Var11 = d.m;
                                    if (p67Var11.e || this.q0 >= p67Var11.e()) {
                                        boolean z16 = d.m.e;
                                        if (z16) {
                                            v2h.q(z16);
                                        }
                                        s4e s4eVar4 = d.o;
                                        int i13 = i3;
                                        while (true) {
                                            p67VarArr = r67Var6.j;
                                            if (i13 >= p67VarArr.length) {
                                                break;
                                            }
                                            p67[] p67VarArr3 = r67Var6.k;
                                            p67 p67Var12 = p67VarArr3[i13];
                                            p67 p67Var13 = p67VarArr[i13];
                                            if (p67Var12 == p67Var13) {
                                                p67Var13.getClass();
                                                p67VarArr3[i13] = p67Var13.m;
                                            }
                                            p67 p67Var14 = p67VarArr[i13];
                                            p67Var14.getClass();
                                            p67VarArr[i13] = p67Var14.m;
                                            r67Var6.q();
                                            p67VarArr[i13].getClass();
                                            i13++;
                                        }
                                        p67 p67Var15 = p67VarArr[i3];
                                        p67Var15.getClass();
                                        s4e s4eVar5 = p67Var15.o;
                                        nud nudVar = this.b0.a;
                                        long j14 = j5;
                                        C0(nudVar, p67Var15.g.a, nudVar, d.g.a, -9223372036854775807L, false);
                                        if (p67Var15.e && ((z15 && this.x0 != j14) || p67Var15.a.o() != j14)) {
                                            this.x0 = j14;
                                            boolean z17 = z15 && !this.y0;
                                            if (z17) {
                                                int i14 = 0;
                                                while (true) {
                                                    if (i14 >= cr9VarArr3.length) {
                                                        break;
                                                    }
                                                    boolean q = s4eVar5.q(i14);
                                                    fe4[] fe4VarArr = (fe4[]) s4eVar5.d;
                                                    if (q && cr9VarArr3[i14].a.b != -2 && !ht7.a(fe4VarArr[i14].n().t, fe4VarArr[i14].n().l) && !cr9VarArr3[i14].g()) {
                                                        z17 = false;
                                                        break;
                                                    }
                                                    i14++;
                                                }
                                            }
                                            if (!z17) {
                                                long e2 = p67Var15.e();
                                                int length2 = cr9VarArr3.length;
                                                int i15 = 0;
                                                while (i15 < length2) {
                                                    cr9 cr9Var4 = cr9VarArr3[i15];
                                                    nj0 nj0Var2 = cr9Var4.c;
                                                    nj0 nj0Var3 = cr9Var4.a;
                                                    if (cr9.k(nj0Var3) && (b6 = cr9Var4.d) != 5 && b6 != 2) {
                                                        cr9.o(nj0Var3, e2);
                                                    }
                                                    if (nj0Var2 == null || nj0Var2.n == 0 || (b5 = cr9Var4.d) == 4 || b5 == 3) {
                                                        p67Var4 = p67Var15;
                                                    } else {
                                                        p67Var4 = p67Var15;
                                                        cr9.o(nj0Var2, e2);
                                                    }
                                                    i15++;
                                                    p67Var15 = p67Var4;
                                                }
                                                p67 p67Var16 = p67Var15;
                                                if (!p67Var16.g()) {
                                                    r67Var6.s(p67Var16);
                                                    r(false);
                                                    B();
                                                }
                                            }
                                        }
                                        for (cr9 cr9Var5 : cr9VarArr3) {
                                            long e3 = p67Var15.e();
                                            nj0 nj0Var4 = cr9Var5.a;
                                            int i16 = cr9Var5.b;
                                            boolean q2 = s4eVar4.q(i16);
                                            boolean q3 = s4eVar5.q(i16);
                                            nj0 nj0Var5 = cr9Var5.c;
                                            if (nj0Var5 == null || (b4 = cr9Var5.d) == 4 || b4 == 3 || (b4 == 0 && cr9.k(nj0Var4))) {
                                                nj0Var5 = nj0Var4;
                                            }
                                            if (q2 && !nj0Var5.H) {
                                                boolean z18 = nj0Var4.b == -2;
                                                br9 br9Var = ((br9[]) s4eVar4.c)[i16];
                                                br9 br9Var2 = ((br9[]) s4eVar5.c)[i16];
                                                if (!q3 || !Objects.equals(br9Var2, br9Var) || z18 || cr9Var5.g()) {
                                                    cr9.o(nj0Var5, e3);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else if (d.g.i || this.f0) {
                        for (cr9 cr9Var6 : cr9VarArr3) {
                            if (cr9Var6.i(d)) {
                                nj0 d4 = cr9Var6.d(d);
                                d4.getClass();
                                if (d4.j()) {
                                    long j15 = d.g.e;
                                    long j16 = (j15 == j5 || j15 == Long.MIN_VALUE) ? j5 : j15 + d.p;
                                    nj0 d5 = cr9Var6.d(d);
                                    d5.getClass();
                                    cr9.o(d5, j16);
                                }
                            }
                        }
                    }
                }
                r67 r67Var7 = this.K;
                d2 = r67Var7.d();
                if (d2 != null && r67Var7.i != d2) {
                    for (i7 = 0; i7 < this.a.length; i7++) {
                        if (!d2.h[i7]) {
                            p67 d6 = r67Var7.d();
                            s4e s4eVar6 = d6.o;
                            cr9[] cr9VarArr5 = this.a;
                            boolean z19 = true;
                            for (cr9 cr9Var7 : cr9VarArr5) {
                                int c3 = cr9Var7.c();
                                qh3 qh3Var = this.y;
                                int m = cr9Var7.m(cr9Var7.a, d6, s4eVar6, qh3Var);
                                int m2 = cr9Var7.m(cr9Var7.c, d6, s4eVar6, qh3Var);
                                if (m == 1) {
                                    m = m2;
                                }
                                if ((m & 2) != 0 && (z10 = this.n0) && z10) {
                                    this.n0 = false;
                                    if (this.b0.p) {
                                        this.h.j(2);
                                    }
                                }
                                this.o0 -= c3 - cr9Var7.c();
                                z19 &= (m & 1) != 0;
                            }
                            if (z19) {
                                for (int i17 = 0; i17 < cr9VarArr5.length; i17++) {
                                    if (s4eVar6.q(i17) && !cr9VarArr5[i17].i(d6)) {
                                        h(d6, i17, false, d6.e());
                                    }
                                }
                            }
                            b2 = 3;
                            if (z19) {
                                Z(r67Var7.d());
                            }
                            cr9VarArr = this.a;
                            r67Var = this.K;
                            z8 = false;
                            loop9: while (s0() && !this.f0 && (p67Var2 = r67Var.i) != null && (p67Var3 = p67Var2.m) != null && this.q0 >= p67Var3.e()) {
                                for (i4 = 0; i4 < this.a.length; i4++) {
                                    if (!p67Var3.h[i4]) {
                                        break loop9;
                                    }
                                }
                                if (z8) {
                                    D(-1);
                                }
                                this.y0 = false;
                                a = r67Var.a();
                                a.getClass();
                                if (this.b0.b.a.equals(a.g.a.a)) {
                                    jc7 jc7Var = this.b0.b;
                                    if (jc7Var.b == -1) {
                                        jc7 jc7Var2 = a.g.a;
                                        if (jc7Var2.b == -1 && jc7Var.e != jc7Var2.e) {
                                            z9 = true;
                                            q67 q67Var2 = a.g;
                                            jc7 jc7Var3 = q67Var2.a;
                                            boolean z20 = z9;
                                            long j17 = q67Var2.b;
                                            b3 = b2;
                                            this.b0 = v(jc7Var3, j17, q67Var2.d, j17, !z20, 0);
                                            O();
                                            B0();
                                            for (i5 = 0; i5 < cr9VarArr.length; i5++) {
                                                if ((!this.S ? false : this.a[i5].g()) && a == r67Var.k[i5]) {
                                                    cr9 cr9Var8 = cr9VarArr[i5];
                                                    byte b7 = cr9Var8.d;
                                                    if (b7 == 4 || b7 == 5) {
                                                        boolean z21 = b7 == 5;
                                                        nj0 nj0Var6 = cr9Var8.a;
                                                        nj0 nj0Var7 = cr9Var8.c;
                                                        if (z21) {
                                                            nj0Var7.getClass();
                                                            nj0Var7.d(17, nj0Var6);
                                                        } else {
                                                            nj0Var7.getClass();
                                                            nj0Var6.d(17, nj0Var7);
                                                        }
                                                        cr9Var8.d = cr9Var8.d == 5 ? (byte) 0 : (byte) 1;
                                                    } else if (b7 == 2) {
                                                        cr9Var8.d = (byte) 0;
                                                    } else if (b7 == b3) {
                                                        cr9Var8.d = (byte) 1;
                                                    }
                                                }
                                            }
                                            if (this.b0.e == b3) {
                                                u0();
                                            }
                                            s4e s4eVar7 = r67Var.i.o;
                                            for (i6 = 0; i6 < cr9VarArr.length; i6++) {
                                                if (s4eVar7.q(i6)) {
                                                    cr9 cr9Var9 = cr9VarArr[i6];
                                                    nj0 nj0Var8 = cr9Var9.c;
                                                    nj0 nj0Var9 = cr9Var9.a;
                                                    if (cr9.k(nj0Var9)) {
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
                                q67 q67Var22 = a.g;
                                jc7 jc7Var32 = q67Var22.a;
                                boolean z202 = z9;
                                long j172 = q67Var22.b;
                                b3 = b2;
                                this.b0 = v(jc7Var32, j172, q67Var22.d, j172, !z202, 0);
                                O();
                                B0();
                                while (i5 < cr9VarArr.length) {
                                }
                                if (this.b0.e == b3) {
                                }
                                s4e s4eVar72 = r67Var.i.o;
                                while (i6 < cr9VarArr.length) {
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
                cr9VarArr = this.a;
                r67Var = this.K;
                z8 = false;
                loop9: while (s0()) {
                    while (i4 < this.a.length) {
                    }
                    if (z8) {
                    }
                    this.y0 = false;
                    a = r67Var.a();
                    a.getClass();
                    if (this.b0.b.a.equals(a.g.a.a)) {
                    }
                    z9 = false;
                    q67 q67Var222 = a.g;
                    jc7 jc7Var322 = q67Var222.a;
                    boolean z2022 = z9;
                    long j1722 = q67Var222.b;
                    b3 = b2;
                    this.b0 = v(jc7Var322, j1722, q67Var222.d, j1722, !z2022, 0);
                    O();
                    B0();
                    while (i5 < cr9VarArr.length) {
                    }
                    if (this.b0.e == b3) {
                    }
                    s4e s4eVar722 = r67Var.i.o;
                    while (i6 < cr9VarArr.length) {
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
            cr9[] cr9VarArr32 = this.a;
            r67 r67Var62 = this.K;
            d = r67Var62.d();
            if (d != null) {
            }
            r67 r67Var72 = this.K;
            d2 = r67Var72.d();
            if (d2 != null) {
                while (i7 < this.a.length) {
                }
            }
            b2 = 3;
            cr9VarArr = this.a;
            r67Var = this.K;
            z8 = false;
            loop9: while (s0()) {
            }
            i = 5;
            this.w0.getClass();
        }
        p67 p67Var17 = this.K.i;
        long j18 = j;
        if (p67Var17 == null) {
            T(j18);
            return;
        }
        Trace.beginSection("doSomeWork");
        B0();
        if (p67Var17.e) {
            this.I.getClass();
            this.r0 = ufe.X(SystemClock.elapsedRealtime());
            p67Var17.a.m(this.b0.s - this.x);
            int i18 = 0;
            boolean z22 = false;
            z = true;
            z2 = true;
            while (true) {
                cr9[] cr9VarArr6 = this.a;
                if (i18 >= cr9VarArr6.length) {
                    break;
                }
                cr9 cr9Var10 = cr9VarArr6[i18];
                if (cr9Var10.c() == 0) {
                    F(i18, false);
                } else {
                    long j19 = this.q0;
                    long j20 = this.r0;
                    nj0 nj0Var10 = cr9Var10.c;
                    nj0 nj0Var11 = cr9Var10.a;
                    if (cr9.k(nj0Var11)) {
                        nj0Var11.B(j19, j20);
                    }
                    if (nj0Var10 != null && nj0Var10.n != 0) {
                        nj0Var10.B(j19, j20);
                    }
                    boolean z23 = z2 && cr9Var10.f();
                    boolean z24 = (this.Y && cr9Var10.j() && ((b = cr9Var10.a.b) == 2 || b == 4) && !cr9Var10.f()) ? true : z22;
                    nj0 d7 = cr9Var10.d(p67Var17);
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
            p67Var17.a.k();
            z = true;
            z2 = true;
        }
        long j21 = p67Var17.g.e;
        if (z2 && p67Var17.e) {
            j2 = -9223372036854775807L;
            if (j21 == -9223372036854775807L || j21 <= this.b0.s) {
                z3 = true;
                if (z3 && this.f0) {
                    this.f0 = false;
                    int i19 = this.b0.n;
                    this.c0.a(0);
                    A0(this.T.c(this.b0.e, false), i19, i, false);
                }
                if (z3 || !p67Var17.g.i) {
                    iv8Var = this.b0;
                    if (iv8Var.e != 2) {
                        r67 r67Var8 = this.K;
                        if (this.o0 == 0) {
                            z6 = A();
                            j3 = j2;
                        } else {
                            if (z) {
                                if (iv8Var.g) {
                                    p67 p67Var18 = r67Var8.i;
                                    long j22 = t0(iv8Var.a, p67Var18.g.a) ? this.M.h : j2;
                                    p67 p67Var19 = r67Var8.l;
                                    boolean z26 = p67Var19.g() && p67Var19.g.i;
                                    boolean z27 = p67Var19.g.a.c() && !p67Var19.e;
                                    if (!z26 && !z27) {
                                        long m3 = m(p67Var19.d());
                                        ph3 ph3Var2 = this.f;
                                        ew8 ew8Var2 = this.O;
                                        nud nudVar2 = this.b0.a;
                                        jc7 jc7Var4 = p67Var18.g.a;
                                        float f = this.y.k().a;
                                        j3 = j2;
                                        boolean z28 = this.b0.l;
                                        boolean z29 = this.g0;
                                        ph3Var2.getClass();
                                        long j23 = j22;
                                        s57 s57Var = nudVar2.m(nudVar2.g(jc7Var4.a, ph3Var2.b).c, ph3Var2.a, 0L).b.b;
                                        if (s57Var != null) {
                                            String scheme = s57Var.a.getScheme();
                                            if (TextUtils.isEmpty(scheme) || ph3.r.contains(scheme)) {
                                                z5 = true;
                                                long J = ufe.J(m3, f);
                                                j4 = !z29 ? z5 ? ph3Var2.k : ph3Var2.j : z5 ? ph3Var2.i : ph3Var2.h;
                                                if (j23 != j3) {
                                                    j4 = Math.min(j23 / 2, j4);
                                                }
                                                if (j4 > 0 && J < j4) {
                                                    if (!(!z5 ? ph3Var2.m : false)) {
                                                        int b8 = ph3Var2.b(ew8Var2);
                                                        oh3 oh3Var = (oh3) ph3Var2.p.get(ew8Var2);
                                                        oh3Var.getClass();
                                                    }
                                                }
                                                z6 = true;
                                            }
                                        }
                                        z5 = false;
                                        long J2 = ufe.J(m3, f);
                                        if (!z29) {
                                        }
                                        if (j23 != j3) {
                                        }
                                        if (j4 > 0) {
                                            if (!(!z5 ? ph3Var2.m : false)) {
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
                                qh3 qh3Var2 = this.y;
                                z4 = true;
                                qh3Var2.b = true;
                                ((dj2) qh3Var2.c).c();
                                u0();
                                if (this.b0.e == 2) {
                                    int i20 = 0;
                                    while (true) {
                                        cr9[] cr9VarArr7 = this.a;
                                        if (i20 >= cr9VarArr7.length) {
                                            break;
                                        }
                                        if (cr9VarArr7[i20].i(p67Var17)) {
                                            E(i20);
                                        }
                                        i20++;
                                    }
                                    iv8 iv8Var5 = this.b0;
                                    if (!iv8Var5.g && iv8Var5.r < 500000 && x(this.K.l) && s0()) {
                                        long j24 = this.v0;
                                        rzb rzbVar = this.I;
                                        if (j24 == -9223372036854775807L) {
                                            rzbVar.getClass();
                                            this.v0 = SystemClock.elapsedRealtime();
                                        } else {
                                            rzbVar.getClass();
                                            if (SystemClock.elapsedRealtime() - this.v0 >= 4000) {
                                                throw new twb(0, 4000);
                                            }
                                        }
                                        boolean z30 = (s0() || this.b0.e != 3) ? false : z4;
                                        z7 = (!this.n0 && this.m0 && z30) ? z4 : false;
                                        iv8Var2 = this.b0;
                                        if (iv8Var2.p != z7) {
                                            iv8Var2 = iv8Var2.i(z7);
                                            this.b0 = iv8Var2;
                                        }
                                        this.m0 = false;
                                        if (!z7 && (i2 = iv8Var2.e) != 4 && (z30 || i2 == 2 || (i2 == 3 && this.o0 != 0))) {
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
                                iv8Var2 = this.b0;
                                if (iv8Var2.p != z7) {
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
                            for (p67 p67Var20 = this.K.i; p67Var20 != null; p67Var20 = p67Var20.m) {
                                for (fe4 fe4Var : (fe4[]) p67Var20.o.d) {
                                    if (fe4Var != null) {
                                        fe4Var.t();
                                    }
                                }
                            }
                            nh3 nh3Var = this.M;
                            long j25 = nh3Var.h;
                            if (j25 != j3) {
                                long j26 = j25 + nh3Var.b;
                                nh3Var.h = j26;
                                long j27 = nh3Var.g;
                                if (j27 != j3 && j26 > j27) {
                                    nh3Var.h = j27;
                                }
                                nh3Var.l = j3;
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
                    iv8Var2 = this.b0;
                    if (iv8Var2.p != z7) {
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
                iv8Var2 = this.b0;
                if (iv8Var2.p != z7) {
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
        iv8Var = this.b0;
        if (iv8Var.e != 2) {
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
        iv8Var2 = this.b0;
        if (iv8Var2.p != z7) {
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

    public final void h(p67 p67Var, int i, boolean z, long j) {
        cr9 cr9Var = this.a[i];
        boolean j2 = cr9Var.j();
        nj0 nj0Var = cr9Var.a;
        if (j2) {
            return;
        }
        boolean z2 = p67Var == this.K.i;
        s4e s4eVar = p67Var.o;
        br9 br9Var = ((br9[]) s4eVar.c)[i];
        fe4 fe4Var = ((fe4[]) s4eVar.d)[i];
        boolean z3 = s0() && this.b0.e == 3;
        boolean z4 = !z && z3;
        this.o0++;
        v9a v9aVar = p67Var.c[i];
        long j3 = p67Var.p;
        jc7 jc7Var = p67Var.g.a;
        nj0 nj0Var2 = cr9Var.c;
        int length = fe4Var != null ? fe4Var.length() : 0;
        bx4[] bx4VarArr = new bx4[length];
        for (int i2 = 0; i2 < length; i2++) {
            fe4Var.getClass();
            bx4VarArr[i2] = fe4Var.i(i2);
        }
        byte b = cr9Var.d;
        qh3 qh3Var = this.y;
        if (b == 0 || b == 2 || b == 5) {
            cr9Var.e = true;
            v2h.q(nj0Var.n == 0);
            nj0Var.d = br9Var;
            nj0Var.K = jc7Var;
            nj0Var.n = (byte) 1;
            nj0Var.r(z4, z2);
            nj0Var.C(bx4VarArr, v9aVar, j, j3, jc7Var);
            nj0Var.D(j, z4, true);
            qh3Var.f(nj0Var);
        } else {
            cr9Var.f = true;
            nj0Var2.getClass();
            v2h.q(nj0Var2.n == 0);
            nj0Var2.d = br9Var;
            nj0Var2.K = jc7Var;
            nj0Var2.n = (byte) 1;
            nj0Var2.r(z4, z2);
            nj0Var2.C(bx4VarArr, v9aVar, j, j3, jc7Var);
            nj0Var2.D(j, z4, true);
            qh3Var.f(nj0Var2);
        }
        wd4 wd4Var = new wd4(this);
        nj0 d = cr9Var.d(p67Var);
        d.getClass();
        d.d(11, wd4Var);
        if (z3 && z2) {
            cr9Var.p();
        }
    }

    public final void h0(jv8 jv8Var) {
        this.h.i(16);
        qh3 qh3Var = this.y;
        qh3Var.a(jv8Var);
        jv8 k = qh3Var.k();
        u(k, k.a, true, true);
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i;
        tzb tzbVar;
        int i2;
        p67 p67Var;
        jc7 jc7Var;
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
                    V((be4) message.obj);
                    break;
                case 4:
                    h0((jv8) message.obj);
                    break;
                case 5:
                    this.V = (cga) message.obj;
                    break;
                case 6:
                    v0(false, true);
                    break;
                case 7:
                    J((ew2) message.obj);
                    return true;
                case 8:
                    t((o67) message.obj);
                    break;
                case 9:
                    p((o67) message.obj);
                    break;
                case 10:
                    this.d.i((r4e) message.obj);
                    M();
                    break;
                case 11:
                    j0(message.arg1);
                    break;
                case 12:
                    m0(message.arg1 != 0);
                    break;
                case 13:
                    d0(message.arg1 != 0, (ew2) message.obj);
                    break;
                case 14:
                    X((iw8) message.obj);
                    break;
                case 15:
                    Y((iw8) message.obj);
                    break;
                case 16:
                    jv8 jv8Var = (jv8) message.obj;
                    u(jv8Var, jv8Var.a, true, false);
                    break;
                case 17:
                    f0((xd4) message.obj);
                    break;
                case 18:
                    b((xd4) message.obj, message.arg1);
                    break;
                case 19:
                    H((yd4) message.obj);
                    break;
                case 20:
                    L(message.arg1, message.arg2, (d2b) message.obj);
                    break;
                case 21:
                    n0((d2b) message.obj);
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
                    i0((dd4) message.obj);
                    break;
                case 29:
                    I();
                    break;
                case q28.S /* 30 */:
                    Pair pair = (Pair) message.obj;
                    q0(pair.first, (ew2) pair.second);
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
                    p0((kie) message.obj);
                    break;
                case 36:
                    k0(((Boolean) message.obj).booleanValue());
                    break;
                case 37:
                    this.Y = false;
                    be4 be4Var = this.Z;
                    if (be4Var != null) {
                        V(be4Var);
                        this.Z = null;
                        break;
                    }
                    break;
                case 38:
                    l0((cca) message.obj);
                    break;
                case 39:
                    e0((vd4) message.obj);
                    break;
                case 40:
                    b0(message.arg1);
                    break;
                default:
                    return false;
            }
        } catch (bd4 e) {
            e = e;
            byte b = e.d;
            r67 r67Var = this.K;
            if (b == 1 && e.r == null) {
                cr9 cr9Var = this.a[e.f];
                p67 p67Var2 = r67Var.i;
                while (true) {
                    if (p67Var2 == null) {
                        p67Var2 = r67Var.d();
                        break;
                    }
                    if (cr9Var.i(p67Var2)) {
                        break;
                    }
                    p67Var2 = p67Var2.m;
                }
                if (p67Var2 != null) {
                    e = e.a(p67Var2.g.a);
                }
            }
            int i4 = e.f;
            byte b2 = e.d;
            tzb tzbVar2 = this.h;
            if (b2 == 1 && (jc7Var = e.r) != null && z(i4, jc7Var)) {
                this.y0 = true;
                e();
                p67 k = r67Var.k(i4);
                p67 p67Var3 = r67Var.i;
                if (p67Var3 != k) {
                    while (p67Var3 != null) {
                        p67 p67Var4 = p67Var3.m;
                        if (p67Var4 == k) {
                            break;
                        }
                        p67Var3 = p67Var4;
                    }
                }
                r67Var.s(p67Var3);
                if (this.b0.e != 4) {
                    B();
                    tzbVar2.j(2);
                }
            } else {
                bd4 bd4Var = this.u0;
                if (bd4Var != null) {
                    bd4Var.addSuppressed(e);
                    e = this.u0;
                }
                if (e.d != 1 || r67Var.i == r67Var.f()) {
                    tzbVar = tzbVar2;
                } else {
                    p67 p67Var5 = r67Var.i;
                    while (true) {
                        if (p67Var5 == null) {
                            p67Var5 = r67Var.d();
                            break;
                        }
                        if (p67Var5.g.a.equals(e.r)) {
                            break;
                        }
                        p67Var5 = p67Var5.m;
                    }
                    while (true) {
                        p67Var = r67Var.i;
                        if (p67Var == p67Var5) {
                            break;
                        }
                        r67Var.a();
                    }
                    v2h.k(p67Var);
                    D(message.what);
                    q67 q67Var = p67Var.g;
                    jc7 jc7Var2 = q67Var.a;
                    long j = q67Var.b;
                    tzbVar = tzbVar2;
                    this.b0 = v(jc7Var2, j, q67Var.d, j, true, 0);
                }
                if (e.s && (this.u0 == null || (i2 = e.a) == 5004 || i2 == 5003)) {
                    flf.h("ExoPlayerImplInternal", "Recoverable renderer error", e);
                    if (this.u0 == null) {
                        this.u0 = e;
                    }
                    szb c = tzbVar.c(25, e);
                    Handler handler = tzbVar.a;
                    Message message2 = c.a;
                    message2.getClass();
                    handler.sendMessageAtFrontOfQueue(message2);
                    c.a();
                } else {
                    flf.e("ExoPlayerImplInternal", "Playback error", e);
                    v0(true, false);
                    this.b0 = this.b0.f(e);
                }
            }
        } catch (ck0 e2) {
            q(e2, 1002);
        } catch (gc3 e3) {
            q(e3, e3.a);
        } catch (IOException e4) {
            q(e4, 2000);
        } catch (RuntimeException e5) {
            bd4 bd4Var2 = new bd4(2, e5, ((e5 instanceof IllegalStateException) || (e5 instanceof IllegalArgumentException)) ? 1004 : 1000);
            flf.e("ExoPlayerImplInternal", "Playback error", bd4Var2);
            v0(true, false);
            this.b0 = this.b0.f(bd4Var2);
        } catch (wd8 e6) {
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
        } catch (xx3 e7) {
            q(e7, e7.a);
        }
        D(message.what);
        return true;
    }

    public final void i(long j, boolean[] zArr) {
        cr9[] cr9VarArr;
        ce4 ce4Var;
        long j2;
        v2h.q(!y());
        p67 d = this.K.d();
        s4e s4eVar = d.o;
        int i = 0;
        while (true) {
            cr9VarArr = this.a;
            if (i >= cr9VarArr.length) {
                break;
            }
            if (!s4eVar.q(i)) {
                cr9VarArr[i].n();
            }
            i++;
        }
        int i2 = 0;
        while (i2 < cr9VarArr.length) {
            if (!s4eVar.q(i2) || cr9VarArr[i2].i(d)) {
                ce4Var = this;
                j2 = j;
            } else {
                ce4Var = this;
                j2 = j;
                ce4Var.h(d, i2, zArr[i2], j2);
            }
            i2++;
            this = ce4Var;
            j = j2;
        }
    }

    public final void i0(dd4 dd4Var) {
        this.w0 = dd4Var;
        nud nudVar = this.b0.a;
        r67 r67Var = this.K;
        r67Var.getClass();
        dd4Var.getClass();
        if (r67Var.q.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < r67Var.q.size(); i++) {
            ((p67) r67Var.q.get(i)).i();
        }
        r67Var.q = arrayList;
        r67Var.m = null;
        r67Var.p();
    }

    public final long j(nud nudVar, Object obj, long j) {
        kud kudVar = this.w;
        int i = nudVar.g(obj, kudVar).c;
        mud mudVar = this.s;
        nudVar.n(i, mudVar);
        if (mudVar.e != -9223372036854775807L && mudVar.a() && mudVar.h) {
            return ufe.X(ufe.G(mudVar.f) - mudVar.e) - (j + kudVar.e);
        }
        return -9223372036854775807L;
    }

    public final void j0(int i) {
        this.j0 = i;
        nud nudVar = this.b0.a;
        r67 r67Var = this.K;
        r67Var.g = i;
        int w = r67Var.w(nudVar);
        if ((w & 1) != 0) {
            U(true);
        } else if ((w & 2) != 0) {
            e();
        }
        r(false);
    }

    public final Pair k(nud nudVar) {
        long j = 0;
        if (nudVar.p()) {
            return Pair.create(iv8.u, 0L);
        }
        int a = nudVar.a(this.k0);
        Pair i = nudVar.i(this.s, this.w, a, -9223372036854775807L);
        jc7 u = this.K.u(this.b0, nudVar, i.first, 0L, true, false);
        long longValue = ((Long) i.second).longValue();
        if (u.c()) {
            Object obj = u.a;
            kud kudVar = this.w;
            nudVar.g(obj, kudVar);
            if (u.c == kudVar.e(u.b)) {
                ha haVar = ha.c;
            }
        } else {
            j = longValue;
        }
        return Pair.create(u, Long.valueOf(j));
    }

    public final void k0(boolean z) {
        if (!z) {
            be4 be4Var = this.Z;
            tzb tzbVar = this.h;
            if (be4Var != null && this.Y && !tzbVar.a.hasMessages(37)) {
                this.a0++;
            }
            int i = this.a0;
            if (i > 0) {
                this.R.f(new e53((Object) this, i, (byte) 8));
            }
            this.a0 = 0;
            this.Y = false;
            tzbVar.i(37);
            be4 be4Var2 = this.Z;
            if (be4Var2 != null) {
                V(be4Var2);
                this.Z = null;
                this.Y = false;
            }
        }
        this.X = z;
        c();
    }

    public final long l(p67 p67Var, int i) {
        if (p67Var == null) {
            return 0L;
        }
        if (p67Var.e) {
            cr9[] cr9VarArr = this.a;
            if (cr9VarArr[i].i(p67Var)) {
                nj0 d = cr9VarArr[i].d(p67Var);
                Objects.requireNonNull(d);
                return d.y;
            }
        }
        return p67Var.p;
    }

    public final void l0(cca ccaVar) {
        this.W = ccaVar;
        c();
    }

    public final long m(long j) {
        p67 p67Var = this.K.l;
        if (p67Var == null) {
            return 0L;
        }
        return Math.max(0L, j - (this.q0 - p67Var.p));
    }

    public final void m0(boolean z) {
        this.k0 = z;
        nud nudVar = this.b0.a;
        r67 r67Var = this.K;
        r67Var.h = z;
        int w = r67Var.w(nudVar);
        if ((w & 1) != 0) {
            U(true);
        } else if ((w & 2) != 0) {
            e();
        }
        r(false);
    }

    public final void n(int i) {
        iv8 iv8Var = this.b0;
        A0(i, iv8Var.n, iv8Var.m, iv8Var.l);
    }

    public final void n0(d2b d2bVar) {
        this.c0.a(1);
        wc7 wc7Var = this.L;
        int size = wc7Var.c.size();
        if (d2bVar.c() != size) {
            d2bVar = d2bVar.a().b(0, size);
        }
        wc7Var.k = d2bVar;
        s(wc7Var.b(), false);
    }

    public final void o() {
        r0(this.z0);
    }

    public final void o0(int i) {
        iv8 iv8Var = this.b0;
        if (iv8Var.e != i) {
            if (i != 2) {
                this.v0 = -9223372036854775807L;
            }
            if (i != 3 && iv8Var.p) {
                iv8Var = iv8Var.i(false);
                this.b0 = iv8Var;
            }
            this.b0 = iv8Var.h(i);
        }
    }

    public final void p(o67 o67Var) {
        r67 r67Var = this.K;
        p67 p67Var = r67Var.l;
        if (p67Var != null && p67Var.a == o67Var) {
            r67Var.r(this.q0);
            B();
            return;
        }
        p67 p67Var2 = r67Var.m;
        if (p67Var2 == null || p67Var2.a != o67Var) {
            return;
        }
        C();
    }

    public final void p0(kie kieVar) {
        for (cr9 cr9Var : this.a) {
            nj0 nj0Var = cr9Var.a;
            byte b = nj0Var.b;
            if (b == 2 || b == 4) {
                nj0Var.d(7, kieVar);
                nj0 nj0Var2 = cr9Var.c;
                if (nj0Var2 != null) {
                    nj0Var2.d(7, kieVar);
                }
            }
        }
    }

    public final void q(IOException iOException, int i) {
        bd4 bd4Var = new bd4(0, iOException, i);
        p67 p67Var = this.K.i;
        if (p67Var != null) {
            bd4Var = bd4Var.a(p67Var.g.a);
        }
        flf.e("ExoPlayerImplInternal", "Playback error", bd4Var);
        v0(false, false);
        this.b0 = this.b0.f(bd4Var);
    }

    public final void q0(Object obj, ew2 ew2Var) {
        for (cr9 cr9Var : this.a) {
            nj0 nj0Var = cr9Var.a;
            if (nj0Var.b == 2) {
                byte b = cr9Var.d;
                if (b == 5 || b == 3 || b == 1) {
                    nj0 nj0Var2 = cr9Var.c;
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
        if (ew2Var != null) {
            ew2Var.e();
        }
    }

    public final void r(boolean z) {
        p67 p67Var = this.K.l;
        jc7 jc7Var = p67Var == null ? this.b0.b : p67Var.g.a;
        boolean equals = this.b0.k.equals(jc7Var);
        if (!equals) {
            this.b0 = this.b0.c(jc7Var);
        }
        iv8 iv8Var = this.b0;
        iv8Var.q = p67Var == null ? iv8Var.s : p67Var.d();
        iv8 iv8Var2 = this.b0;
        iv8Var2.r = m(iv8Var2.q);
        if ((!equals || z) && p67Var != null && p67Var.e) {
            y0(p67Var.g.a, p67Var.o);
        }
    }

    public final void r0(float f) {
        this.z0 = f;
        float f2 = f * this.T.g;
        for (cr9 cr9Var : this.a) {
            nj0 nj0Var = cr9Var.a;
            if (nj0Var.b == 1) {
                nj0Var.d(2, Float.valueOf(f2));
                nj0 nj0Var2 = cr9Var.c;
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
    public final void s(nud nudVar, boolean z) {
        r67 r67Var;
        boolean z2;
        jc7 jc7Var;
        long j;
        nud nudVar2;
        mud mudVar;
        long j2;
        int i;
        long j3;
        int i2;
        boolean z3;
        boolean z4;
        boolean z5;
        int i3;
        boolean z6;
        iv8 iv8Var;
        kud kudVar;
        boolean z7;
        r67 r67Var2;
        long j4;
        nud nudVar3;
        long j5;
        long j6;
        int i4;
        nud nudVar4;
        ae4 ae4Var;
        int i5;
        long longValue;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        nud nudVar5;
        jc7 jc7Var2;
        cr9[] cr9VarArr;
        r67 r67Var3;
        boolean z12;
        long j7;
        long j8;
        iv8 iv8Var2 = this.b0;
        be4 be4Var = this.p0;
        r67 r67Var4 = this.K;
        int i6 = this.j0;
        boolean z13 = this.k0;
        mud mudVar2 = this.s;
        kud kudVar2 = this.w;
        boolean z14 = this.U;
        if (nudVar.p()) {
            jc7 jc7Var3 = iv8.u;
            boolean z15 = (jc7Var3.equals(iv8Var2.b) && iv8Var2.s == 0) ? false : true;
            nudVar3 = nudVar;
            ae4Var = new ae4(jc7Var3, 0L, -9223372036854775807L, false, true, false, z15, z15 && z && !iv8Var2.a.p() && !iv8Var2.a.g(iv8Var2.b.a, kudVar2).f, 4);
        } else {
            jc7 jc7Var4 = iv8Var2.b;
            Object obj = jc7Var4.a;
            nud nudVar6 = iv8Var2.a;
            if (nudVar6.p() || nudVar6.g(jc7Var4.a, kudVar2).f) {
                r67Var = r67Var4;
                z2 = true;
            } else {
                r67Var = r67Var4;
                z2 = false;
            }
            long j9 = (iv8Var2.b.c() || z2) ? iv8Var2.c : iv8Var2.s;
            if (be4Var != null) {
                jc7Var = jc7Var4;
                j = 1;
                nudVar2 = nudVar;
                Pair R = R(nudVar2, be4Var, true, i6, z13, mudVar2, kudVar2);
                if (R == null) {
                    i = nudVar2.a(z13);
                    longValue = j9;
                    z11 = true;
                    z10 = false;
                    z9 = false;
                } else {
                    long j10 = be4Var.c;
                    Object obj2 = R.first;
                    if (j10 == -9223372036854775807L) {
                        i = nudVar2.g(obj2, kudVar2).c;
                        longValue = j9;
                        z8 = false;
                    } else {
                        longValue = ((Long) R.second).longValue();
                        obj = obj2;
                        i = -1;
                        z8 = true;
                    }
                    z9 = iv8Var2.e == 4;
                    z10 = z8;
                    z11 = false;
                }
                z4 = z11;
                z5 = z10;
                z3 = z9;
                i2 = -1;
                long j11 = longValue;
                mudVar = mudVar2;
                j2 = j11;
            } else {
                jc7Var = jc7Var4;
                j = 1;
                nudVar2 = nudVar;
                if (iv8Var2.a.p()) {
                    i = nudVar2.a(z13);
                    mudVar = mudVar2;
                } else if (nudVar2.b(obj) == -1) {
                    int S = S(mudVar2, kudVar2, i6, z13, obj, iv8Var2.a, nudVar2);
                    mudVar = mudVar2;
                    nudVar2 = nudVar2;
                    kudVar2 = kudVar2;
                    if (S == -1) {
                        i3 = nudVar2.a(z13);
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
                    mudVar = mudVar2;
                    if (j9 == -9223372036854775807L) {
                        int i7 = nudVar2.g(obj, kudVar2).c;
                        obj = obj;
                        i = i7;
                    } else if (z2) {
                        iv8Var2.a.g(jc7Var.a, kudVar2);
                        if (iv8Var2.a.m(kudVar2.c, mudVar, 0L).m == iv8Var2.a.b(jc7Var.a)) {
                            Pair i8 = nudVar2.i(mudVar, kudVar2, nudVar2.g(obj, kudVar2).c, j9 + kudVar2.e);
                            obj = i8.first;
                            j3 = ((Long) i8.second).longValue();
                        } else if (nudVar2.g(obj, kudVar2).d != -9223372036854775807L) {
                            j3 = ufe.k(j9, 0L, kudVar2.d - 1);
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
                Pair i9 = nudVar2.i(mudVar, kudVar2, i, -9223372036854775807L);
                obj = i9.first;
                j2 = ((Long) i9.second).longValue();
                iv8Var = iv8Var2;
                kudVar = kudVar2;
                z7 = z14;
                r67Var2 = r67Var;
                j4 = -9223372036854775807L;
            } else {
                iv8Var = iv8Var2;
                kudVar = kudVar2;
                z7 = z14;
                r67Var2 = r67Var;
                j4 = j2;
            }
            Object obj3 = obj;
            jc7 u = r67Var2.u(iv8Var, nudVar, obj3, j2, z7, z2);
            iv8 iv8Var3 = iv8Var;
            nudVar3 = nudVar;
            int i10 = u.e;
            boolean z16 = i10 == i2 || ((i5 = jc7Var.e) != i2 && i10 >= i5);
            boolean equals = jc7Var.a.equals(obj3);
            boolean z17 = equals && !jc7Var.c() && !u.c() && z16;
            if (!z2 && j9 == j4) {
                Object obj4 = jc7Var.a;
                int i11 = jc7Var.b;
                if (obj4.equals(u.a)) {
                    nudVar3.g(u.a, kudVar);
                    if (jc7Var.c()) {
                        kudVar.g(i11);
                    }
                    if (u.c()) {
                        kudVar.g(u.b);
                    }
                }
            }
            if (z17) {
                u = jc7Var;
            }
            if (!u.c()) {
                if (equals && jc7Var.c()) {
                    nudVar3.g(obj3, kudVar).getClass();
                    fa a = ha.c.a(jc7Var.b);
                    a.getClass();
                    long j12 = iv8Var3.c;
                    if (j12 == -9223372036854775807L || 0 > j12) {
                        int i12 = a.a;
                        int i13 = jc7Var.c;
                        if (i12 > i13 && a.d[i13] == 2) {
                            long j13 = nudVar3.g(obj3, kudVar).d;
                            j5 = j13 != -9223372036854775807L ? Math.min(j13 - j, j2) : j2;
                            j6 = j5;
                        }
                    }
                }
                j5 = j2;
                j6 = j4;
            } else if (u.equals(jc7Var)) {
                j6 = j4;
                j5 = iv8Var3.s;
            } else {
                nudVar3.g(u.a, kudVar);
                if (u.c == kudVar.e(u.b)) {
                    ha haVar = ha.c;
                }
                j6 = j4;
                j5 = 0;
            }
            boolean z18 = (u.equals(iv8Var3.b) && j5 == iv8Var3.s) ? false : true;
            int i14 = nudVar3.b(iv8Var3.b.a) == -1 ? 4 : 3;
            Object obj5 = u.a;
            Object obj6 = iv8Var3.b.a;
            boolean equals2 = obj5.equals(obj6);
            nud nudVar7 = obj6;
            if (equals2) {
                nudVar7 = obj6;
                if (u.b != -1) {
                    nudVar3.g(u.a, kudVar).getClass();
                    fa a2 = ha.c.a(u.b);
                    int i15 = u.c;
                    int[] iArr = a2.d;
                    if (i15 < iArr.length) {
                        int i16 = iArr[i15];
                        nudVar7 = i15;
                    }
                    i4 = 0;
                    nudVar4 = i15;
                    ae4Var = new ae4(u, j5, j6, z3, z4, z5, z18, (z18 || !z || iv8Var3.a.p() || iv8Var3.a.g(iv8Var3.b.a, kudVar).f) ? false : true, i4);
                }
            }
            i4 = i14;
            nudVar4 = nudVar7;
            ae4Var = new ae4(u, j5, j6, z3, z4, z5, z18, (z18 || !z || iv8Var3.a.p() || iv8Var3.a.g(iv8Var3.b.a, kudVar).f) ? false : true, i4);
        }
        jc7 jc7Var5 = ae4Var.a;
        long j14 = ae4Var.b;
        try {
            if (ae4Var.e) {
                if (this.b0.e != 1) {
                    o0(4);
                }
                N(false, false, false, true);
            }
            cr9[] cr9VarArr2 = this.a;
            int length = cr9VarArr2.length;
            int i17 = 0;
            nud nudVar8 = nudVar4;
            while (i17 < length) {
                cr9 cr9Var = cr9VarArr2[i17];
                nj0 nj0Var = cr9Var.a;
                boolean equals3 = nj0Var.J.equals(nudVar3);
                if (equals3 == 0) {
                    nj0Var.J = nudVar3;
                    nj0Var.J();
                    nj0Var.z();
                }
                nj0 nj0Var2 = cr9Var.c;
                if (nj0Var2 != null && !nj0Var2.J.equals(nudVar3)) {
                    nj0Var2.J = nudVar3;
                    nj0Var2.J();
                    nj0Var2.z();
                }
                i17++;
                nudVar8 = equals3;
            }
            try {
                if (ae4Var.g) {
                    nud nudVar9 = nudVar3;
                    if (!nudVar9.p()) {
                        try {
                            for (p67 p67Var = this.K.i; p67Var != null; p67Var = p67Var.m) {
                                if (p67Var.g.a.equals(jc7Var5)) {
                                    p67Var.g = this.K.l(nudVar9, p67Var.g);
                                }
                            }
                            jc7Var2 = jc7Var5;
                            try {
                                j14 = W(jc7Var2, j14, y(), ae4Var.d);
                                iv8 iv8Var4 = this.b0;
                                jc7 jc7Var6 = jc7Var2;
                                C0(nudVar, jc7Var6, iv8Var4.a, iv8Var4.b, !ae4Var.f ? j14 : -9223372036854775807L, false);
                                if (!ae4Var.g || ae4Var.c != this.b0.c) {
                                    long j15 = ae4Var.c;
                                    z12 = ae4Var.h;
                                    if (z12) {
                                        j7 = this.b0.d;
                                        j8 = j14;
                                    } else {
                                        j8 = j14;
                                        j7 = j8;
                                    }
                                    this.b0 = v(jc7Var6, j8, j15, j7, z12, ae4Var.i);
                                }
                                O();
                                Q(nudVar, this.b0.a);
                                this.b0 = this.b0.j(nudVar);
                                if (!nudVar.p()) {
                                    this.p0 = null;
                                }
                                r(false);
                                this.h.j(2);
                            } catch (Throwable th) {
                                th = th;
                                j14 = j14;
                                nudVar5 = nudVar9;
                                iv8 iv8Var5 = this.b0;
                                nud nudVar10 = iv8Var5.a;
                                jc7 jc7Var7 = iv8Var5.b;
                                jc7 jc7Var8 = jc7Var2;
                                C0(nudVar5, jc7Var8, nudVar10, jc7Var7, !ae4Var.f ? j14 : -9223372036854775807L, false);
                                if (!ae4Var.g) {
                                }
                                long j16 = ae4Var.c;
                                boolean z19 = ae4Var.h;
                                this.b0 = v(jc7Var8, j14, j16, !z19 ? j14 : this.b0.d, z19, ae4Var.i);
                                O();
                                Q(nudVar5, this.b0.a);
                                this.b0 = this.b0.j(nudVar5);
                                if (!nudVar5.p()) {
                                }
                                r(false);
                                this.h.j(2);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            jc7Var2 = jc7Var5;
                        }
                    }
                } else {
                    try {
                        long[] jArr = new long[this.a.length];
                        int i18 = 0;
                        while (true) {
                            cr9VarArr = this.a;
                            if (i18 >= cr9VarArr.length) {
                                break;
                            }
                            jArr[i18] = l(this.K.j[i18], i18);
                            i18++;
                        }
                        long[] jArr2 = new long[cr9VarArr.length];
                        int i19 = 0;
                        while (true) {
                            int length2 = this.a.length;
                            r67Var3 = this.K;
                            if (i19 >= length2) {
                                break;
                            }
                            jArr2[i19] = l(r67Var3.k[i19], i19);
                            i19++;
                        }
                        int x = r67Var3.x(nudVar3, this.q0, jArr, jArr2);
                        if ((x & 1) != 0) {
                            U(false);
                        } else if ((x & 2) != 0) {
                            e();
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        nudVar8 = nudVar3;
                        nudVar5 = nudVar8;
                        jc7Var2 = jc7Var5;
                        iv8 iv8Var52 = this.b0;
                        nud nudVar102 = iv8Var52.a;
                        jc7 jc7Var72 = iv8Var52.b;
                        jc7 jc7Var82 = jc7Var2;
                        C0(nudVar5, jc7Var82, nudVar102, jc7Var72, !ae4Var.f ? j14 : -9223372036854775807L, false);
                        if (!ae4Var.g || ae4Var.c != this.b0.c) {
                            long j162 = ae4Var.c;
                            boolean z192 = ae4Var.h;
                            this.b0 = v(jc7Var82, j14, j162, !z192 ? j14 : this.b0.d, z192, ae4Var.i);
                        }
                        O();
                        Q(nudVar5, this.b0.a);
                        this.b0 = this.b0.j(nudVar5);
                        if (!nudVar5.p()) {
                            this.p0 = null;
                        }
                        r(false);
                        this.h.j(2);
                        throw th;
                    }
                }
                jc7Var2 = jc7Var5;
                iv8 iv8Var42 = this.b0;
                jc7 jc7Var62 = jc7Var2;
                C0(nudVar, jc7Var62, iv8Var42.a, iv8Var42.b, !ae4Var.f ? j14 : -9223372036854775807L, false);
                if (!ae4Var.g) {
                }
                long j152 = ae4Var.c;
                z12 = ae4Var.h;
                if (z12) {
                }
                this.b0 = v(jc7Var62, j8, j152, j7, z12, ae4Var.i);
                O();
                Q(nudVar, this.b0.a);
                this.b0 = this.b0.j(nudVar);
                if (!nudVar.p()) {
                }
                r(false);
                this.h.j(2);
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Throwable th5) {
            th = th5;
            nudVar5 = nudVar3;
        }
    }

    public final boolean s0() {
        iv8 iv8Var = this.b0;
        return iv8Var.l && iv8Var.n == 0;
    }

    public final void t(o67 o67Var) {
        p67 p67Var;
        ce4 ce4Var;
        r67 r67Var = this.K;
        p67 p67Var2 = r67Var.l;
        qh3 qh3Var = this.y;
        if (p67Var2 == null || p67Var2.a != o67Var) {
            int i = 0;
            while (true) {
                if (i >= r67Var.q.size()) {
                    p67Var = null;
                    break;
                }
                p67Var = (p67) r67Var.q.get(i);
                if (p67Var.a == o67Var) {
                    break;
                } else {
                    i++;
                }
            }
            if (p67Var != null) {
                v2h.q(!p67Var.e);
                float f = qh3Var.k().a;
                iv8 iv8Var = this.b0;
                p67Var.f(f, iv8Var.a, iv8Var.l);
                p67 p67Var3 = r67Var.m;
                if (p67Var3 == null || p67Var3.a != o67Var) {
                    return;
                }
                C();
                return;
            }
            return;
        }
        p67Var2.getClass();
        if (!p67Var2.e) {
            float f2 = qh3Var.k().a;
            iv8 iv8Var2 = this.b0;
            p67Var2.f(f2, iv8Var2.a, iv8Var2.l);
        }
        y0(p67Var2.g.a, p67Var2.o);
        if (p67Var2 == r67Var.i) {
            P(p67Var2.g.b, true);
            v2h.q(!y());
            i(r67Var.d().e(), new boolean[this.a.length]);
            Z(p67Var2);
            iv8 iv8Var3 = this.b0;
            jc7 jc7Var = iv8Var3.b;
            long j = p67Var2.g.b;
            ce4Var = this;
            ce4Var.b0 = v(jc7Var, j, iv8Var3.c, j, false, 5);
        } else {
            ce4Var = this;
        }
        ce4Var.B();
    }

    public final boolean t0(nud nudVar, jc7 jc7Var) {
        if (jc7Var.c() || nudVar.p()) {
            return false;
        }
        int i = nudVar.g(jc7Var.a, this.w).c;
        mud mudVar = this.s;
        nudVar.n(i, mudVar);
        return mudVar.a() && mudVar.h && mudVar.e != -9223372036854775807L;
    }

    public final void u(jv8 jv8Var, float f, boolean z, boolean z2) {
        int i;
        if (z) {
            if (z2) {
                this.c0.a(1);
            }
            this.b0 = this.b0.g(jv8Var);
        }
        float f2 = jv8Var.a;
        p67 p67Var = this.K.i;
        while (true) {
            i = 0;
            if (p67Var == null) {
                break;
            }
            fe4[] fe4VarArr = (fe4[]) p67Var.o.d;
            int length = fe4VarArr.length;
            while (i < length) {
                fe4 fe4Var = fe4VarArr[i];
                if (fe4Var != null) {
                    fe4Var.q(f2);
                }
                i++;
            }
            p67Var = p67Var.m;
        }
        cr9[] cr9VarArr = this.a;
        int length2 = cr9VarArr.length;
        while (i < length2) {
            cr9 cr9Var = cr9VarArr[i];
            float f3 = jv8Var.a;
            cr9Var.a.E(f, f3);
            nj0 nj0Var = cr9Var.c;
            if (nj0Var != null) {
                nj0Var.E(f, f3);
            }
            i++;
        }
    }

    public final void u0() {
        p67 p67Var = this.K.i;
        if (p67Var == null) {
            return;
        }
        s4e s4eVar = p67Var.o;
        int i = 0;
        while (true) {
            cr9[] cr9VarArr = this.a;
            if (i >= cr9VarArr.length) {
                return;
            }
            if (s4eVar.q(i)) {
                cr9VarArr[i].p();
            }
            i++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final iv8 v(jc7 jc7Var, long j, long j2, long j3, boolean z, int i) {
        up9 up9Var;
        p67 p67Var;
        boolean z2;
        this.t0 = (!this.t0 && j == this.b0.s && jc7Var.equals(this.b0.b)) ? false : true;
        O();
        iv8 iv8Var = this.b0;
        j4e j4eVar = iv8Var.h;
        s4e s4eVar = iv8Var.i;
        List list = iv8Var.j;
        if (this.L.l) {
            p67 p67Var2 = this.K.i;
            if (p67Var2 == null) {
                j4eVar = j4e.d;
                s4eVar = this.e;
            } else {
                j4eVar = p67Var2.n;
                s4eVar = p67Var2.o;
            }
            fe4[] fe4VarArr = (fe4[]) s4eVar.d;
            p06 p06Var = new p06(4);
            boolean z3 = false;
            for (fe4 fe4Var : fe4VarArr) {
                if (fe4Var != null) {
                    ys7 ys7Var = fe4Var.i(0).m;
                    if (ys7Var == null) {
                        p06Var.c(new ys7(new ws7[0]));
                    } else {
                        p06Var.c(ys7Var);
                        z3 = true;
                    }
                }
            }
            if (z3) {
                up9Var = p06Var.g();
            } else {
                uv4 uv4Var = r06.b;
                up9Var = up9.e;
            }
            list = up9Var;
            if (p67Var2 != null) {
                q67 q67Var = p67Var2.g;
                if (q67Var.d != j2) {
                    p67Var2.g = q67Var.a(j2);
                }
            }
            cr9[] cr9VarArr = this.a;
            if (!y() && (p67Var = this.K.i) != null) {
                s4e s4eVar2 = p67Var.o;
                int i2 = 0;
                boolean z4 = false;
                while (true) {
                    if (i2 >= cr9VarArr.length) {
                        z2 = true;
                        break;
                    }
                    if (s4eVar2.q(i2)) {
                        if (cr9VarArr[i2].a.b != 1) {
                            z2 = false;
                            break;
                        }
                        if (((br9[]) s4eVar2.c)[i2].a != 0) {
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
        } else if (!jc7Var.equals(iv8Var.b)) {
            j4eVar = j4e.d;
            s4eVar = this.e;
            uv4 uv4Var2 = r06.b;
            list = up9.e;
        }
        s4e s4eVar3 = s4eVar;
        List list2 = list;
        j4e j4eVar2 = j4eVar;
        if (z) {
            zd4 zd4Var = this.c0;
            if (!zd4Var.d || zd4Var.e == 5) {
                zd4Var.a = true;
                zd4Var.d = true;
                zd4Var.e = i;
            } else {
                v2h.f(i == 5);
            }
        }
        iv8 iv8Var2 = this.b0;
        return iv8Var2.d(jc7Var, j, j2, j3, m(iv8Var2.q), j4eVar2, s4eVar3, list2);
    }

    public final void v0(boolean z, boolean z2) {
        N(z || !this.l0, false, true, false);
        this.c0.a(z2 ? 1 : 0);
        ph3 ph3Var = this.f;
        ConcurrentHashMap concurrentHashMap = ph3Var.p;
        ew8 ew8Var = this.O;
        oh3 oh3Var = (oh3) concurrentHashMap.get(ew8Var);
        if (oh3Var != null) {
            int i = oh3Var.a - 1;
            oh3Var.a = i;
            if (i == 0) {
                concurrentHashMap.remove(ew8Var);
                ph3Var.d();
            }
        }
        this.T.c(1, this.b0.l);
        o0(1);
    }

    @Override // n67
    public final void w(o67 o67Var) {
        this.h.c(8, o67Var).b();
    }

    public final void w0() {
        qh3 qh3Var = this.y;
        qh3Var.b = false;
        dj2 dj2Var = (dj2) qh3Var.c;
        if (dj2Var.c) {
            dj2Var.b(dj2Var.o());
            dj2Var.c = false;
        }
        for (cr9 cr9Var : this.a) {
            nj0 nj0Var = cr9Var.c;
            nj0 nj0Var2 = cr9Var.a;
            if (cr9.k(nj0Var2)) {
                cr9.b(nj0Var2);
            }
            if (nj0Var != null && nj0Var.n != 0) {
                cr9.b(nj0Var);
            }
        }
    }

    public final void x0() {
        p67 p67Var = this.K.l;
        boolean z = this.i0 || (p67Var != null && p67Var.a.f());
        iv8 iv8Var = this.b0;
        if (z != iv8Var.g) {
            this.b0 = iv8Var.b(z);
        }
    }

    public final boolean y() {
        for (int i = 0; i < this.a.length; i++) {
            r67 r67Var = this.K;
            if (r67Var.i != r67Var.j[i]) {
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
    public final void y0(jc7 jc7Var, s4e s4eVar) {
        boolean z;
        int length;
        int i;
        p67 p67Var = this.K.l;
        p67Var.getClass();
        m(p67Var.d());
        if (t0(this.b0.a, p67Var.g.a)) {
            long j = this.M.h;
        }
        nud nudVar = this.b0.a;
        float f = this.y.k().a;
        boolean z2 = this.b0.l;
        fe4[] fe4VarArr = (fe4[]) s4eVar.d;
        ph3 ph3Var = this.f;
        ph3Var.getClass();
        v06 v06Var = ph3Var.o;
        ew8 ew8Var = this.O;
        Integer num = (Integer) v06Var.get(ew8Var.a);
        int intValue = (num == null || num.intValue() == -1) ? ph3Var.l : num.intValue();
        oh3 oh3Var = (oh3) ph3Var.p.get(ew8Var);
        oh3Var.getClass();
        if (intValue == -1) {
            s57 s57Var = nudVar.m(nudVar.g(jc7Var.a, ph3Var.b).c, ph3Var.a, 0L).b.b;
            if (s57Var != null) {
                String scheme = s57Var.a.getScheme();
                if (TextUtils.isEmpty(scheme) || ph3.r.contains(scheme)) {
                    z = true;
                    length = fe4VarArr.length;
                    i = 0;
                    int i2 = 0;
                    while (true) {
                        int i3 = 13107200;
                        if (i >= length) {
                            fe4 fe4Var = fe4VarArr[i];
                            if (fe4Var != null) {
                                switch (fe4Var.c().c) {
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
                                        le8.d();
                                        break;
                                }
                                return;
                            }
                            i++;
                        } else {
                            intValue = ufe.j(i2, 13107200, 210239488);
                        }
                    }
                }
            }
            z = false;
            length = fe4VarArr.length;
            i = 0;
            int i22 = 0;
            while (true) {
                int i32 = 13107200;
                if (i >= length) {
                }
                i++;
            }
        }
        oh3Var.c = intValue;
        ph3Var.d();
    }

    public final boolean z(int i, jc7 jc7Var) {
        r67 r67Var = this.K;
        p67 p67Var = r67Var.k[i];
        if (p67Var == null || !p67Var.g.a.equals(jc7Var)) {
            return false;
        }
        return this.a[i].h(r67Var.k[i]);
    }

    public final void z0(List list, int i, int i2) {
        this.c0.a(1);
        wc7 wc7Var = this.L;
        wc7Var.getClass();
        ArrayList arrayList = wc7Var.c;
        v2h.f(i >= 0 && i <= i2 && i2 <= arrayList.size());
        v2h.f(list.size() == i2 - i);
        for (int i3 = i; i3 < i2; i3++) {
            ((vc7) arrayList.get(i3)).a.t((x57) list.get(i3 - i));
        }
        s(wc7Var.b(), false);
    }
}
