// default package

import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.TextureView;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class r94 implements yo8 {
    public final tv5 A;
    public final short B;
    public final ry4 C;
    public final za0 D;
    public final q94 E;
    public final v37 F;
    public final v37 G;
    public int H;
    public boolean I;
    public int J;
    public byte K;
    public boolean L;
    public final d4a M;
    public z7a N;
    public aua O;
    public uo8 P;
    public tz6 Q;
    public tz6 R;
    public is4 S;
    public Surface T;
    public Surface U;
    public SurfaceHolder V;
    public boolean W;
    public TextureView X;
    public final boolean Y;
    public jwa Z;
    public final i2c a;
    public y00 a0;
    public final lcc b;
    public float b0;
    public final uo8 c;
    public float c0;
    public final eu2 d;
    public boolean d0;
    public final Context e;
    public i73 e0;
    public final r94 f;
    public final boolean f0;
    public final ei0[] g;
    public boolean g0;
    public final ei0[] h;
    public final int h0;
    public final hg3 i;
    public boolean i0;
    public final crb j;
    public final rh3 j0;
    public final i94 k;
    public sqc k0;
    public final ba4 l;
    public final short l0;
    public final ve6 m;
    public final short m0;
    public final CopyOnWriteArraySet n;
    public final short n0;
    public final g2c o;
    public tz6 o0;
    public final ArrayList p;
    public io8 p0;
    public final boolean q;
    public int q0;
    public final z57 r;
    public long r0;
    public final zc3 s;
    public wg2 s0;
    public final Looper t;
    public final ArrayList t0;
    public final gd3 u;
    public final arb v;
    public final m94 w;
    public final n94 x;
    public final wl4 y;
    public final fzc z;

    static {
        mz6.a("media3.exoplayer");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [int, short] */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, r94] */
    /* JADX WARN: Type inference failed for: r1v13, types: [r94] */
    /* JADX WARN: Type inference failed for: r4v5, types: [int, short] */
    /* JADX WARN: Type inference failed for: r4v7, types: [int, short] */
    /* JADX WARN: Type inference failed for: r4v9, types: [int, short] */
    public r94(e94 e94Var) {
        int i;
        byte b;
        r94 r94Var;
        byte b2 = 0;
        r94 obj = new Object();
        obj.a = new i2c();
        obj.t0 = new ArrayList();
        obj.d = new eu2();
        try {
            lqd.e("ExoPlayerImpl", "Init " + Integer.toHexString(System.identityHashCode(obj)) + " [AndroidXMedia3/1.11.1] [" + pmc.a + "]");
            Context context = e94Var.a;
            arb arbVar = e94Var.b;
            obj.e = context.getApplicationContext();
            e94Var.h.getClass();
            obj.s = new zc3(arbVar);
            obj.h0 = e94Var.j;
            obj.a0 = e94Var.k;
            obj.Y = e94Var.l;
            obj.d0 = false;
            obj.B = e94Var.u;
            m94 m94Var = new m94(obj);
            obj.w = m94Var;
            obj.x = new n94();
            ei0[] d = ((kf3) e94Var.c.get()).d(new Handler(e94Var.i), m94Var, m94Var, m94Var, m94Var);
            obj.g = d;
            m7f.p(d.length > 0);
            obj.h = new ei0[d.length];
            int i2 = 0;
            while (true) {
                ei0[] ei0VarArr = obj.h;
                if (i2 >= ei0VarArr.length) {
                    break;
                }
                byte b3 = obj.g[i2].b;
                ei0VarArr[i2] = null;
                i2++;
            }
            hg3 hg3Var = (hg3) e94Var.e.get();
            obj.i = hg3Var;
            obj.r = (z57) e94Var.d.get();
            gd3 d2 = gd3.d(e94Var.g.b);
            obj.u = d2;
            obj.q = e94Var.m;
            obj.N = e94Var.n;
            obj.l0 = e94Var.p;
            obj.m0 = e94Var.q;
            obj.n0 = e94Var.r;
            obj.M = e94Var.o;
            Looper looper = e94Var.i;
            obj.t = looper;
            obj.v = arbVar;
            obj.f = obj;
            obj.m = new ve6(new CopyOnWriteArraySet(), looper, looper.getThread(), arbVar, new wu3(obj, (byte) 18), true);
            CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
            obj.n = copyOnWriteArraySet;
            obj.p = new ArrayList();
            obj.O = new aua();
            ei0[] ei0VarArr2 = obj.g;
            lcc lccVar = new lcc(new qj9[ei0VarArr2.length], new da4[ei0VarArr2.length], ncc.b, null);
            obj.b = lccVar;
            obj.o = new g2c();
            to8 to8Var = new to8();
            to8Var.a.e(1, 2, 3, 13, 14, 15, 16, 17, 18, 19, 31, 20, 30, 21, 35, 22, 24, 27, 28, 32);
            hg3Var.getClass();
            to8Var.a(29, true);
            uo8 b4 = to8Var.b();
            obj.c = b4;
            to8 to8Var2 = new to8();
            w41 w41Var = to8Var2.a;
            w41Var.c(b4.a);
            w41Var.b(4);
            w41Var.b(10);
            obj.P = to8Var2.b();
            obj.j = arbVar.a(looper, null);
            i94 i94Var = new i94(obj, b2);
            obj.k = i94Var;
            obj.p0 = io8.k(lccVar);
            obj.s.W(obj, looper);
            dp8 dp8Var = new dp8(e94Var.B);
            ba4 ba4Var = new ba4(obj.e, obj.g, obj.h, hg3Var, lccVar, (af3) e94Var.f.get(), d2, obj.H, obj.I, obj.s, obj.N, e94Var.s, e94Var.t, e94Var.C, looper, arbVar, i94Var, dp8Var, obj.x, e94Var.D);
            crb crbVar = ba4Var.h;
            obj.l = ba4Var;
            Looper looper2 = ba4Var.r;
            obj.b0 = 1.0f;
            obj.H = 0;
            tz6 tz6Var = tz6.M;
            obj.Q = tz6Var;
            obj.R = tz6Var;
            obj.o0 = tz6Var;
            obj.q0 = -1;
            obj.e0 = i73.d;
            obj.f0 = true;
            obj.y(obj.s);
            d2.a(new Handler(looper), obj.s);
            copyOnWriteArraySet.add(obj.w);
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 31) {
                try {
                    Context context2 = obj.e;
                    boolean z = e94Var.z;
                    crb a = arbVar.a(ba4Var.r, null);
                    i = i3;
                    b = 1;
                    fh fhVar = new fh((Object) context2, z, (Object) obj, (Object) dp8Var, (byte) 17);
                    r94Var = obj;
                    a.e(fhVar);
                } catch (Throwable th) {
                    th = th;
                    obj = obj;
                    obj.d.e();
                    throw th;
                }
            } else {
                i = i3;
                b = 1;
                r94Var = obj;
            }
            r94 r94Var2 = r94Var;
            try {
                ry4 ry4Var = new ry4((Object) 0, looper2, looper, arbVar, new i94(r94Var, b));
                r94Var2.C = ry4Var;
                ry4Var.m(new wy3((Object) r94Var2, (byte) 10));
                Context context3 = e94Var.a;
                Looper looper3 = e94Var.i;
                m94 m94Var2 = r94Var2.w;
                wl4 wl4Var = new wl4();
                wl4Var.b = context3.getApplicationContext();
                wl4Var.d = arbVar.a(looper2, null);
                wl4Var.c = new z00(wl4Var, arbVar.a(looper3, null), m94Var2);
                r94Var2.y = wl4Var;
                wl4Var.G();
                boolean z2 = (e94Var.v == Integer.MAX_VALUE || e94Var.w == Integer.MAX_VALUE || e94Var.x == Integer.MAX_VALUE || e94Var.y == Integer.MAX_VALUE) ? 0 : b;
                fzc fzcVar = new fzc(context, looper2, arbVar);
                r94Var2.z = fzcVar;
                if (fzcVar.a != z2) {
                    fzcVar.a = z2;
                    fzcVar.a(z2, fzcVar.b);
                }
                r94Var2.A = new tv5(context, looper2, arbVar);
                r94Var2.j0 = rh3.c;
                r94Var2.k0 = sqc.d;
                r94Var2.Z = jwa.c;
                r94Var2.E = i >= 34 ? new q94(r94Var2, context) : null;
                r94Var2.F = new v37((byte) 24);
                r94Var2.G = new v37((byte) 24);
                obj = r94Var2;
                obj.D = new za0(obj, r94Var2.w, r94Var2.v, e94Var.v, e94Var.w, e94Var.x, e94Var.y);
                crbVar.c(38, obj.M).b();
                y00 y00Var = obj.a0;
                crbVar.getClass();
                brb d3 = crb.d();
                d3.a = crbVar.a.obtainMessage(31, 0, 0, y00Var);
                d3.b();
                obj.m1(b, 3, obj.a0);
                obj.m1(2, 4, Integer.valueOf(obj.Y ? 1 : 0));
                obj.m1(2, 5, 0);
                obj.m1(b, 9, Boolean.valueOf(obj.d0));
                obj.m1(6, 8, obj.x);
                obj.m1(-1, 16, Integer.valueOf(obj.h0));
                obj.d.e();
            } catch (Throwable th2) {
                th = th2;
                obj = r94Var2;
                obj.d.e();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static long Z0(io8 io8Var) {
        i2c i2cVar = new i2c();
        g2c g2cVar = new g2c();
        io8Var.a.g(io8Var.b.a, g2cVar);
        long j = io8Var.c;
        return j == -9223372036854775807L ? io8Var.a.m(g2cVar.c, i2cVar, 0L).k : g2cVar.e + j;
    }

    public static io8 c1(io8 io8Var, int i) {
        io8 h = io8Var.h(i);
        return (i == 1 || i == 4) ? h.b(false) : h;
    }

    @Override // yo8
    public final int A() {
        y1();
        if (!this.p0.a.p()) {
            io8 io8Var = this.p0;
            return io8Var.a.b(io8Var.b.a);
        }
        int i = this.q0;
        if (i == -1) {
            return 0;
        }
        return i;
    }

    @Override // yo8
    public final void A0(int i, lz6 lz6Var) {
        r0(zu5.u(lz6Var), i, i + 1);
    }

    @Override // yo8
    public final sqc B() {
        y1();
        return this.k0;
    }

    @Override // yo8
    public final Looper B0() {
        return this.t;
    }

    @Override // yo8
    public final void C() {
        l1();
    }

    @Override // yo8
    public final void C0() {
        y1();
        if (this.b0 != 0.0f) {
            R(0.0f);
        }
    }

    @Override // yo8
    public final float D() {
        y1();
        return this.b0;
    }

    @Override // yo8
    public final void D0(lz6 lz6Var) {
        N0(zu5.u(lz6Var));
    }

    @Override // yo8
    public final void E() {
        j1(l0(), -9223372036854775807L, false);
    }

    @Override // yo8
    public final void E0() {
        y1();
    }

    @Override // yo8
    public final y00 F() {
        y1();
        return this.a0;
    }

    @Override // yo8
    public final boolean F0() {
        y1();
        return this.I;
    }

    @Override // yo8
    public final void G(int i, boolean z) {
        y1();
    }

    @Override // yo8
    public final kcc G0() {
        y1();
        return this.i.f;
    }

    @Override // yo8
    public final rh3 H() {
        y1();
        return this.j0;
    }

    @Override // yo8
    public final long H0() {
        y1();
        if (this.p0.a.p()) {
            return this.r0;
        }
        io8 io8Var = this.p0;
        long j = 0;
        if (io8Var.k.d != io8Var.b.d) {
            return pmc.i0(io8Var.a.m(l0(), this.a, 0L).l);
        }
        long j2 = io8Var.q;
        if (this.p0.k.c()) {
            io8 io8Var2 = this.p0;
            io8Var2.a.g(io8Var2.k.a, this.o).d(this.p0.k.b);
        } else {
            j = j2;
        }
        io8 io8Var3 = this.p0;
        j2c j2cVar = io8Var3.a;
        Object obj = io8Var3.k.a;
        g2c g2cVar = this.o;
        j2cVar.g(obj, g2cVar);
        return pmc.i0(j + g2cVar.e);
    }

    @Override // yo8
    public final void I() {
        y1();
    }

    @Override // yo8
    public final void I0(int i) {
        y1();
    }

    @Override // yo8
    public final void J(int i, int i2) {
        y1();
    }

    @Override // yo8
    public final void J0() {
        int e;
        if (y0().p() || j()) {
            y1();
            return;
        }
        if (!a1()) {
            if (P0() && u0()) {
                j1(l0(), -9223372036854775807L, false);
                return;
            } else {
                y1();
                return;
            }
        }
        j2c y0 = y0();
        if (y0.p()) {
            e = -1;
        } else {
            int l0 = l0();
            y1();
            int i = this.H;
            if (i == 1) {
                i = 0;
            }
            y1();
            e = y0.e(l0, i, this.I);
        }
        if (e == -1) {
            y1();
        } else if (e == l0()) {
            j1(l0(), -9223372036854775807L, true);
        } else {
            j1(e, -9223372036854775807L, false);
        }
    }

    @Override // yo8
    public final void K(int i) {
        y1();
    }

    @Override // yo8
    public final void K0() {
        y1();
        long n = n() + this.m0;
        long duration = getDuration();
        if (duration != -9223372036854775807L) {
            n = Math.min(n, duration);
        }
        k1(Math.max(n, 0L));
    }

    @Override // yo8
    public final int L() {
        y1();
        if (j()) {
            return this.p0.b.c;
        }
        return -1;
    }

    @Override // yo8
    public final void L0() {
        y1();
        long n = n() + (-this.l0);
        long duration = getDuration();
        if (duration != -9223372036854775807L) {
            n = Math.min(n, duration);
        }
        k1(Math.max(n, 0L));
    }

    @Override // yo8
    public final void M(kcc kccVar) {
        y1();
        hg3 hg3Var = this.i;
        hg3Var.getClass();
        kcc G0 = G0();
        if (!kccVar.equals(hg3Var.f)) {
            hg3Var.m(kccVar);
        }
        if (G0.equals(kccVar)) {
            return;
        }
        this.m.e(19, new hx3(kccVar, (byte) 10));
    }

    @Override // yo8
    public final tz6 M0() {
        y1();
        return this.Q;
    }

    @Override // yo8
    public final boolean N() {
        return true;
    }

    @Override // yo8
    public final void N0(List list) {
        y1();
        ArrayList T0 = T0(list);
        y1();
        o1(-1, -9223372036854775807L, T0, true);
    }

    @Override // yo8
    public final void O(int i) {
        P(i, i + 1);
    }

    @Override // yo8
    public final long O0() {
        y1();
        return this.l0;
    }

    @Override // yo8
    public final void P(int i, int i2) {
        y1();
        m7f.f(i >= 0 && i2 >= i);
        int size = this.p.size();
        int min = Math.min(i2, size);
        if (i >= size || i == min) {
            return;
        }
        io8 h1 = h1(this.p0, i, min);
        w1(h1, 0, !h1.b.a.equals(this.p0.b.a), 4, W0(h1), -1, false);
    }

    @Override // yo8
    public final boolean P0() {
        j2c y0 = y0();
        return !y0.p() && y0.m(l0(), this.a, 0L).a();
    }

    @Override // yo8
    public final void Q(SurfaceHolder surfaceHolder) {
        y1();
        if (surfaceHolder == null) {
            y1();
            i1();
            q1(null);
            f1(0, 0);
            return;
        }
        i1();
        this.W = true;
        this.V = surfaceHolder;
        surfaceHolder.addCallback(this.w);
        Surface surface = surfaceHolder.getSurface();
        if (surface == null || !surface.isValid()) {
            q1(null);
            f1(0, 0);
        } else {
            q1(surface);
            Rect surfaceFrame = surfaceHolder.getSurfaceFrame();
            f1(surfaceFrame.width(), surfaceFrame.height());
        }
    }

    public final void Q0(int i, List list) {
        y1();
        m7f.f(i >= 0);
        int min = Math.min(i, this.p.size());
        if (!this.p0.a.p()) {
            w1(R0(this.p0, min, list), 0, false, 5, -9223372036854775807L, -1, false);
            return;
        }
        boolean z = this.q0 == -1;
        y1();
        o1(-1, -9223372036854775807L, list, z);
    }

    @Override // yo8
    public final void R(float f) {
        y1();
        float h = pmc.h(f, 0.0f, 1.0f);
        float f2 = this.b0;
        if (f2 == h) {
            return;
        }
        if (h != 0.0f) {
            f2 = h;
        }
        this.c0 = f2;
        this.b0 = h;
        this.l.h.c(32, Float.valueOf(h)).b();
        this.m.e(22, new h94(h, (byte) 0));
    }

    public final io8 R0(io8 io8Var, int i, List list) {
        j2c j2cVar = io8Var.a;
        this.J++;
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (true) {
            int size = list.size();
            ArrayList arrayList2 = this.p;
            if (i2 >= size) {
                this.O = this.O.b(i, arrayList.size());
                mp8 mp8Var = new mp8(arrayList2, this.O);
                io8 d1 = d1(io8Var, mp8Var, Y0(j2cVar, mp8Var, X0(io8Var), V0(io8Var)));
                aua auaVar = this.O;
                crb crbVar = this.l.h;
                w94 w94Var = new w94(arrayList, auaVar, -1, -9223372036854775807L);
                crbVar.getClass();
                brb d = crb.d();
                d.a = crbVar.a.obtainMessage(18, i, 0, w94Var);
                d.b();
                return d1;
            }
            m67 m67Var = new m67((bi0) list.get(i2), this.q);
            arrayList.add(m67Var);
            arrayList2.add(i2 + i, new o94(m67Var.b, m67Var.a));
            i2++;
        }
    }

    @Override // yo8
    public final void S() {
        if (y0().p() || j()) {
            y1();
            return;
        }
        boolean b1 = b1();
        if (P0() && !c0()) {
            if (b1) {
                l1();
                return;
            } else {
                y1();
                return;
            }
        }
        if (b1) {
            long n = n();
            y1();
            if (n <= this.n0) {
                l1();
                return;
            }
        }
        k1(0L);
    }

    public final tz6 S0() {
        j2c y0 = y0();
        if (y0.p()) {
            return this.o0;
        }
        lz6 lz6Var = y0.m(l0(), this.a, 0L).b;
        rz6 a = this.o0.a();
        tz6 tz6Var = lz6Var.d;
        if (tz6Var != null) {
            zu5 zu5Var = tz6Var.L;
            byte[] bArr = tz6Var.k;
            CharSequence charSequence = tz6Var.a;
            if (charSequence != null) {
                a.a = charSequence;
            }
            CharSequence charSequence2 = tz6Var.b;
            if (charSequence2 != null) {
                a.b = charSequence2;
            }
            CharSequence charSequence3 = tz6Var.c;
            if (charSequence3 != null) {
                a.c = charSequence3;
            }
            CharSequence charSequence4 = tz6Var.d;
            if (charSequence4 != null) {
                a.d = charSequence4;
            }
            CharSequence charSequence5 = tz6Var.e;
            if (charSequence5 != null) {
                a.e = charSequence5;
            }
            CharSequence charSequence6 = tz6Var.f;
            if (charSequence6 != null) {
                a.f = charSequence6;
            }
            CharSequence charSequence7 = tz6Var.g;
            if (charSequence7 != null) {
                a.g = charSequence7;
            }
            Long l = tz6Var.h;
            if (l != null) {
                m7f.f(l.longValue() >= 0);
                a.h = l;
            }
            vb9 vb9Var = tz6Var.i;
            if (vb9Var != null) {
                a.i = vb9Var;
            }
            vb9 vb9Var2 = tz6Var.j;
            if (vb9Var2 != null) {
                a.j = vb9Var2;
            }
            Uri uri = tz6Var.n;
            if (uri != null || bArr != null) {
                a.n = uri;
                a.b(bArr, tz6Var.m);
                a.l = tz6Var.l;
            }
            Integer num = tz6Var.o;
            if (num != null) {
                a.o = num;
            }
            Integer num2 = tz6Var.p;
            if (num2 != null) {
                a.p = num2;
            }
            Integer num3 = tz6Var.q;
            if (num3 != null) {
                a.q = num3;
            }
            Boolean bool = tz6Var.r;
            if (bool != null) {
                a.r = bool;
            }
            Boolean bool2 = tz6Var.s;
            if (bool2 != null) {
                a.s = bool2;
            }
            Integer num4 = tz6Var.t;
            if (num4 != null) {
                a.t = num4;
            }
            Integer num5 = tz6Var.u;
            if (num5 != null) {
                a.t = num5;
            }
            Integer num6 = tz6Var.v;
            if (num6 != null) {
                a.u = num6;
            }
            Integer num7 = tz6Var.w;
            if (num7 != null) {
                a.v = num7;
            }
            Integer num8 = tz6Var.x;
            if (num8 != null) {
                a.w = num8;
            }
            Integer num9 = tz6Var.y;
            if (num9 != null) {
                a.x = num9;
            }
            Integer num10 = tz6Var.z;
            if (num10 != null) {
                a.y = num10;
            }
            CharSequence charSequence8 = tz6Var.A;
            if (charSequence8 != null) {
                a.z = charSequence8;
            }
            CharSequence charSequence9 = tz6Var.B;
            if (charSequence9 != null) {
                a.A = charSequence9;
            }
            CharSequence charSequence10 = tz6Var.C;
            if (charSequence10 != null) {
                a.B = charSequence10;
            }
            CharSequence charSequence11 = tz6Var.D;
            if (charSequence11 != null) {
                a.C = charSequence11;
            }
            Integer num11 = tz6Var.E;
            if (num11 != null) {
                a.D = num11;
            }
            Integer num12 = tz6Var.F;
            if (num12 != null) {
                a.E = num12;
            }
            CharSequence charSequence12 = tz6Var.G;
            if (charSequence12 != null) {
                a.F = charSequence12;
            }
            CharSequence charSequence13 = tz6Var.H;
            if (charSequence13 != null) {
                a.G = charSequence13;
            }
            CharSequence charSequence14 = tz6Var.I;
            if (charSequence14 != null) {
                a.H = charSequence14;
            }
            Integer num13 = tz6Var.J;
            if (num13 != null) {
                a.I = num13;
            }
            Bundle bundle = tz6Var.K;
            if (bundle != null) {
                a.J = bundle;
            }
            if (!zu5Var.isEmpty()) {
                a.K = zu5.q(zu5Var);
            }
        }
        return new tz6(a);
    }

    @Override // yo8
    public final void T(List list, int i, long j) {
        y1();
        ArrayList T0 = T0(list);
        y1();
        o1(i, j, T0, false);
    }

    public final ArrayList T0(List list) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            arrayList.add(this.r.d((lz6) list.get(i)));
        }
        return arrayList;
    }

    @Override // yo8
    public final d94 U() {
        y1();
        return this.p0.f;
    }

    public final hp8 U0(gp8 gp8Var) {
        int X0 = X0(this.p0);
        j2c j2cVar = this.p0.a;
        if (X0 == -1) {
            X0 = 0;
        }
        ba4 ba4Var = this.l;
        return new hp8(ba4Var, gp8Var, j2cVar, X0, ba4Var.r);
    }

    @Override // yo8
    public final void V(boolean z) {
        y1();
        v1(1, z);
    }

    public final long V0(io8 io8Var) {
        a67 a67Var = io8Var.b;
        long j = io8Var.c;
        j2c j2cVar = io8Var.a;
        if (!a67Var.c()) {
            return pmc.i0(W0(io8Var));
        }
        Object obj = io8Var.b.a;
        g2c g2cVar = this.o;
        j2cVar.g(obj, g2cVar);
        if (j == -9223372036854775807L) {
            return pmc.i0(j2cVar.m(X0(io8Var), this.a, 0L).k);
        }
        return pmc.i0(j) + pmc.i0(g2cVar.e);
    }

    @Override // yo8
    public final void W(int i) {
        j1(i, -9223372036854775807L, false);
    }

    public final long W0(io8 io8Var) {
        if (io8Var.a.p()) {
            return pmc.T(this.r0);
        }
        long l = io8Var.p ? io8Var.l() : io8Var.s;
        if (io8Var.b.c()) {
            return l;
        }
        j2c j2cVar = io8Var.a;
        Object obj = io8Var.b.a;
        g2c g2cVar = this.o;
        j2cVar.g(obj, g2cVar);
        return l + g2cVar.e;
    }

    @Override // yo8
    public final long X() {
        y1();
        return this.m0;
    }

    public final int X0(io8 io8Var) {
        return io8Var.a.p() ? this.q0 : io8Var.a.g(io8Var.b.a, this.o).c;
    }

    @Override // yo8
    public final long Y() {
        y1();
        return V0(this.p0);
    }

    public final Pair Y0(j2c j2cVar, mp8 mp8Var, int i, long j) {
        long j2 = -9223372036854775807L;
        int i2 = -1;
        if (j2cVar.p() || mp8Var.p()) {
            if (j2cVar.p() || !mp8Var.p()) {
                i2 = i;
                j2 = j;
            }
            return e1(mp8Var, i2, j2);
        }
        Pair i3 = j2cVar.i(this.a, this.o, i, pmc.T(j));
        Object obj = i3.first;
        if (mp8Var.b(obj) != -1) {
            return i3;
        }
        int T = ba4.T(this.a, this.o, this.H, this.I, obj, j2cVar, mp8Var);
        if (T == -1) {
            return e1(mp8Var, -1, -9223372036854775807L);
        }
        i2c i2cVar = this.a;
        mp8Var.m(T, i2cVar, 0L);
        return e1(mp8Var, T, pmc.i0(i2cVar.k));
    }

    @Override // yo8
    public final void Z(int i, List list) {
        y1();
        Q0(i, T0(list));
    }

    @Override // yo8
    public final void a() {
        y1();
        io8 io8Var = this.p0;
        if (io8Var.e != 1) {
            return;
        }
        io8 f = io8Var.f(null);
        io8 c1 = c1(f, f.a.p() ? 4 : 2);
        this.J++;
        this.l.h.a(29).b();
        w1(c1, 1, false, 5, -9223372036854775807L, -1, false);
    }

    @Override // yo8
    public final void a0() {
        y1();
        if (this.b0 == 0.0f) {
            float f = this.c0;
            if (f != 0.0f) {
                R(f);
            }
        }
    }

    public final boolean a1() {
        int e;
        j2c y0 = y0();
        if (y0.p()) {
            e = -1;
        } else {
            int l0 = l0();
            y1();
            int i = this.H;
            if (i == 1) {
                i = 0;
            }
            y1();
            e = y0.e(l0, i, this.I);
        }
        return e != -1;
    }

    @Override // yo8
    public final void b(jo8 jo8Var) {
        y1();
        if (this.p0.o.equals(jo8Var)) {
            return;
        }
        io8 g = this.p0.g(jo8Var);
        this.J++;
        this.l.h.c(4, jo8Var).b();
        w1(g, 0, false, 5, -9223372036854775807L, -1, false);
    }

    @Override // yo8
    public final long b0() {
        y1();
        if (!j()) {
            return H0();
        }
        io8 io8Var = this.p0;
        return io8Var.k.equals(io8Var.b) ? pmc.i0(this.p0.q) : getDuration();
    }

    public final boolean b1() {
        int k;
        j2c y0 = y0();
        if (y0.p()) {
            k = -1;
        } else {
            int l0 = l0();
            y1();
            int i = this.H;
            if (i == 1) {
                i = 0;
            }
            y1();
            k = y0.k(l0, i, this.I);
        }
        return k != -1;
    }

    @Override // yo8
    public final void c(float f) {
        b(new jo8(f, e().b));
    }

    @Override // yo8
    public final boolean c0() {
        j2c y0 = y0();
        return !y0.p() && y0.m(l0(), this.a, 0L).g;
    }

    @Override // yo8
    public final boolean d() {
        y1();
        return this.p0.g;
    }

    @Override // yo8
    public final void d0() {
        int e;
        j2c y0 = y0();
        if (y0.p()) {
            e = -1;
        } else {
            int l0 = l0();
            y1();
            int i = this.H;
            if (i == 1) {
                i = 0;
            }
            y1();
            e = y0.e(l0, i, this.I);
        }
        if (e == -1) {
            y1();
        } else if (e == l0()) {
            j1(l0(), -9223372036854775807L, true);
        } else {
            j1(e, -9223372036854775807L, false);
        }
    }

    public final io8 d1(io8 io8Var, j2c j2cVar, Pair pair) {
        ccc cccVar;
        lcc lccVar;
        List list;
        m7f.f(j2cVar.p() || pair != null);
        j2c j2cVar2 = io8Var.a;
        long V0 = V0(io8Var);
        io8 j = io8Var.j(j2cVar);
        if (j2cVar.p()) {
            a67 a67Var = io8.u;
            long T = pmc.T(this.r0);
            ccc cccVar2 = ccc.d;
            lcc lccVar2 = this.b;
            xu5 xu5Var = zu5.b;
            io8 c = j.d(a67Var, T, T, T, 0L, cccVar2, lccVar2, ji9.e).c(a67Var);
            c.q = c.s;
            return c;
        }
        Object obj = j.b.a;
        String str = pmc.a;
        boolean equals = obj.equals(pair.first);
        a67 a67Var2 = !equals ? new a67(pair.first) : j.b;
        long longValue = ((Long) pair.second).longValue();
        long T2 = pmc.T(V0);
        if (!j2cVar2.p()) {
            T2 -= j2cVar2.g(obj, this.o).e;
            if (equals && T2 - longValue == 1 && T2 == j2cVar2.g(obj, this.o).d) {
                T2--;
            }
        }
        if (!equals || longValue < T2) {
            a67 a67Var3 = a67Var2;
            m7f.p(!a67Var3.c());
            if (equals) {
                cccVar = j.h;
                lccVar = j.i;
                list = j.j;
            } else {
                cccVar = ccc.d;
                lccVar = this.b;
                xu5 xu5Var2 = zu5.b;
                list = ji9.e;
            }
            io8 c2 = j.d(a67Var3, longValue, longValue, longValue, 0L, cccVar, lccVar, list).c(a67Var3);
            c2.q = longValue;
            return c2;
        }
        if (longValue != T2) {
            a67 a67Var4 = a67Var2;
            m7f.p(!a67Var4.c());
            long max = Math.max(0L, j.r - (longValue - T2));
            long j2 = j.q;
            if (j.k.equals(j.b)) {
                j2 = longValue + max;
            }
            io8 d = j.d(a67Var4, longValue, longValue, longValue, max, j.h, j.i, j.j);
            d.q = j2;
            return d;
        }
        int b = j2cVar.b(j.k.a);
        if (b != -1 && j2cVar.f(b, this.o, false).c == j2cVar.g(a67Var2.a, this.o).c) {
            return j;
        }
        j2cVar.g(a67Var2.a, this.o);
        boolean c3 = a67Var2.c();
        g2c g2cVar = this.o;
        long a = c3 ? g2cVar.a(a67Var2.b, a67Var2.c) : g2cVar.d;
        a67 a67Var5 = a67Var2;
        io8 c4 = j.d(a67Var5, j.s, j.s, j.d, a - j.s, j.h, j.i, j.j).c(a67Var5);
        c4.q = a;
        return c4;
    }

    @Override // yo8
    public final jo8 e() {
        y1();
        return this.p0.o;
    }

    @Override // yo8
    public final void e0(int i) {
        y1();
    }

    public final Pair e1(j2c j2cVar, int i, long j) {
        if (j2cVar.p()) {
            this.q0 = i;
            if (j == -9223372036854775807L) {
                j = 0;
            }
            this.r0 = j;
            return null;
        }
        if (i == -1 || i >= j2cVar.o()) {
            i = j2cVar.a(this.I);
            j = pmc.i0(j2cVar.m(i, this.a, 0L).k);
        }
        return j2cVar.i(this.a, this.o, i, pmc.T(j));
    }

    @Override // yo8
    public final void f() {
        V(false);
    }

    @Override // yo8
    public final ncc f0() {
        y1();
        return (ncc) this.p0.i.e;
    }

    public final void f1(int i, int i2) {
        jwa jwaVar = this.Z;
        if (i == jwaVar.a && i2 == jwaVar.b) {
            return;
        }
        this.Z = new jwa(i, i2);
        wg2 wg2Var = this.s0;
        if (wg2Var != null) {
            wg2Var.execute(new au((Object) this, i, i2, (byte) 7));
            return;
        }
        this.m.e(24, new vm0(i, i2, (byte) 1));
        m1(2, 14, new jwa(i, i2));
    }

    @Override // yo8
    public final void g(long j) {
        k1(j);
    }

    @Override // yo8
    public final tz6 g0() {
        y1();
        return this.R;
    }

    public final void g1() {
        boolean z;
        lqd.e("ExoPlayerImpl", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.11.1] [" + pmc.a + "] [" + mz6.b() + "]");
        y1();
        this.y.G();
        this.z.b(false);
        this.A.a(false);
        q94 q94Var = this.E;
        if (q94Var != null && Build.VERSION.SDK_INT >= 34) {
            q94Var.a();
        }
        za0 za0Var = this.D;
        ((crb) za0Var.f).f();
        ((r94) za0Var.a).p0((j40) za0Var.b);
        ba4 ba4Var = this.l;
        if (ba4Var.a0 || !ba4Var.r.getThread().isAlive()) {
            z = true;
        } else {
            ba4Var.a0 = true;
            eu2 eu2Var = new eu2(ba4Var.F);
            ba4Var.h.c(7, eu2Var).b();
            z = eu2Var.c(ba4Var.K);
        }
        if (!z) {
            this.m.e(10, new wu3((byte) 17));
        }
        this.m.d();
        this.j.f();
        gd3 gd3Var = this.u;
        zc3 zc3Var = this.s;
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) gd3Var.c.b;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            sf0 sf0Var = (sf0) it.next();
            if (sf0Var.b == zc3Var) {
                sf0Var.c = true;
                copyOnWriteArrayList.remove(sf0Var);
            }
        }
        io8 io8Var = this.p0;
        if (io8Var.p) {
            io8Var = io8Var.a();
            this.p0 = io8Var;
        }
        io8 c1 = c1(io8Var, 1);
        this.p0 = c1;
        io8 c = c1.c(c1.b);
        this.p0 = c;
        c.q = c.s;
        this.p0.r = 0L;
        zc3 zc3Var2 = this.s;
        crb crbVar = zc3Var2.n;
        crbVar.getClass();
        crbVar.e(new pe2(zc3Var2, (byte) 26));
        i1();
        Surface surface = this.U;
        if (surface != null) {
            surface.release();
            this.U = null;
        }
        this.e0 = i73.d;
        this.i0 = true;
        if (this.p0.a.p()) {
            return;
        }
        io8 io8Var2 = this.p0;
        boolean z2 = io8Var2.a.b(io8Var2.b.a) != -1;
        Locale locale = Locale.US;
        io8 io8Var3 = this.p0;
        m7f.o(String.format(locale, "periodUid %s not found in timeline %s with size %d", io8Var3.b.a, io8Var3.a.getClass().getName(), Integer.valueOf(this.p0.a.o())), z2);
    }

    @Override // yo8
    public final long getDuration() {
        y1();
        if (!j()) {
            return z();
        }
        io8 io8Var = this.p0;
        a67 a67Var = io8Var.b;
        j2c j2cVar = io8Var.a;
        Object obj = a67Var.a;
        g2c g2cVar = this.o;
        j2cVar.g(obj, g2cVar);
        return pmc.i0(g2cVar.a(a67Var.b, a67Var.c));
    }

    @Override // yo8
    public final int h() {
        y1();
        return this.p0.e;
    }

    @Override // yo8
    public final i73 h0() {
        y1();
        return this.e0;
    }

    public final io8 h1(io8 io8Var, int i, int i2) {
        ArrayList arrayList;
        int X0 = X0(io8Var);
        long V0 = V0(io8Var);
        j2c j2cVar = io8Var.a;
        this.J++;
        int i3 = i2 - 1;
        while (true) {
            arrayList = this.p;
            if (i3 < i) {
                break;
            }
            arrayList.remove(i3);
            i3--;
        }
        aua auaVar = this.O;
        int i4 = i2 - i;
        int[] iArr = auaVar.b;
        int[] iArr2 = new int[iArr.length - i4];
        int i5 = 0;
        for (int i6 = 0; i6 < iArr.length; i6++) {
            int i7 = iArr[i6];
            if (i7 < i || i7 >= i2) {
                int i8 = i6 - i5;
                if (i7 >= i) {
                    i7 -= i4;
                }
                iArr2[i8] = i7;
            } else {
                i5++;
            }
        }
        this.O = new aua(iArr2, new Random(auaVar.a.nextLong()));
        mp8 mp8Var = new mp8(arrayList, this.O);
        io8 d1 = d1(io8Var, mp8Var, Y0(j2cVar, mp8Var, X0, V0));
        int i9 = d1.e;
        if (i9 != 1 && i9 != 4 && X0 >= i && X0 < i2) {
            if (ba4.T(this.a, this.o, this.H, this.I, io8Var.b.a, j2cVar, mp8Var) == -1) {
                d1 = c1(d1, 4);
            }
        }
        aua auaVar2 = this.O;
        crb crbVar = this.l.h;
        crbVar.getClass();
        brb d = crb.d();
        d.a = crbVar.a.obtainMessage(20, i, i2, auaVar2);
        d.b();
        return d1;
    }

    @Override // yo8
    public final int i() {
        y1();
        return 0;
    }

    @Override // yo8
    public final void i0(y00 y00Var, boolean z) {
        y1();
        if (this.i0) {
            return;
        }
        boolean equals = Objects.equals(this.a0, y00Var);
        ve6 ve6Var = this.m;
        if (!equals) {
            this.a0 = y00Var;
            m1(1, 3, y00Var);
            ve6Var.c(20, new hx3(y00Var, (byte) 9));
        }
        y00 y00Var2 = this.a0;
        crb crbVar = this.l.h;
        crbVar.getClass();
        brb d = crb.d();
        d.a = crbVar.a.obtainMessage(31, z ? 1 : 0, 0, y00Var2);
        d.b();
        ve6Var.b();
    }

    public final void i1() {
        TextureView textureView = this.X;
        m94 m94Var = this.w;
        if (textureView != null) {
            if (textureView.getSurfaceTextureListener() != m94Var) {
                lqd.f("ExoPlayerImpl", "SurfaceTextureListener already unset or replaced.");
            } else {
                this.X.setSurfaceTextureListener(null);
            }
            this.X = null;
        }
        SurfaceHolder surfaceHolder = this.V;
        if (surfaceHolder != null) {
            surfaceHolder.removeCallback(m94Var);
            this.V = null;
        }
    }

    @Override // yo8
    public final boolean j() {
        y1();
        return this.p0.b.c();
    }

    @Override // yo8
    public final void j0(tz6 tz6Var) {
        y1();
        tz6Var.getClass();
        if (tz6Var.equals(this.R)) {
            return;
        }
        this.R = tz6Var;
        this.m.e(15, new i94(this, (byte) 3));
    }

    public final void j1(int i, long j, boolean z) {
        y1();
        if (i != -1) {
            m7f.f(i >= 0);
            j2c j2cVar = this.p0.a;
            if (j2cVar.p() || i < j2cVar.o()) {
                zc3 zc3Var = this.s;
                if (!zc3Var.r) {
                    ok Q = zc3Var.Q();
                    zc3Var.r = true;
                    zc3Var.V(Q, -1, new ow2(Q, (byte) 15));
                }
                this.J++;
                if (j()) {
                    lqd.f("ExoPlayerImpl", "seekTo ignored because an ad is playing");
                    y94 y94Var = new y94(this.p0);
                    y94Var.a(1);
                    r94 r94Var = this.k.b;
                    r94Var.j.e(new a34(r94Var, y94Var, (byte) 7));
                    return;
                }
                io8 io8Var = this.p0;
                int i2 = io8Var.e;
                if (i2 == 3 || (i2 == 4 && !j2cVar.p())) {
                    io8Var = this.p0.h(2);
                }
                int l0 = l0();
                io8 d1 = d1(io8Var, j2cVar, e1(j2cVar, i, j));
                this.l.h.c(3, new aa4(j2cVar, i, pmc.T(j))).b();
                w1(d1, 0, true, 1, W0(d1), l0, z);
            }
        }
    }

    @Override // yo8
    public final boolean k() {
        return h() == 3 && s() && v0() == 0;
    }

    @Override // yo8
    public final int k0() {
        y1();
        if (j()) {
            return this.p0.b.b;
        }
        return -1;
    }

    public final void k1(long j) {
        j1(l0(), j, false);
    }

    @Override // yo8
    public final void l() {
        V(true);
    }

    @Override // yo8
    public final int l0() {
        y1();
        int X0 = X0(this.p0);
        if (X0 == -1) {
            return 0;
        }
        return X0;
    }

    public final void l1() {
        int k;
        j2c y0 = y0();
        if (y0.p()) {
            k = -1;
        } else {
            int l0 = l0();
            y1();
            int i = this.H;
            if (i == 1) {
                i = 0;
            }
            y1();
            k = y0.k(l0, i, this.I);
        }
        if (k == -1) {
            y1();
        } else if (k == l0()) {
            j1(l0(), -9223372036854775807L, true);
        } else {
            j1(k, -9223372036854775807L, false);
        }
    }

    @Override // yo8
    public final long m() {
        j2c y0 = y0();
        if (y0.p()) {
            return -9223372036854775807L;
        }
        int l0 = l0();
        i2c i2cVar = this.a;
        if (y0.m(l0, i2cVar, 0L).e == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return (pmc.E(i2cVar.f) - i2cVar.e) - Y();
    }

    @Override // yo8
    public final boolean m0(int i) {
        y1();
        return this.P.a(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void m1(int i, int i2, Object obj) {
        for (ei0 ei0Var : this.g) {
            if (i == -1 || ei0Var.b == i) {
                hp8 U0 = U0(ei0Var);
                m7f.p(!U0.f);
                U0.c = i2;
                m7f.p(!U0.f);
                U0.d = obj;
                U0.b();
            }
        }
        for (ei0 ei0Var2 : this.h) {
            if (ei0Var2 != null && (i == -1 || ei0Var2.b == i)) {
                hp8 U02 = U0(ei0Var2);
                m7f.p(!U02.f);
                U02.c = i2;
                m7f.p(!U02.f);
                U02.d = obj;
                U02.b();
            }
        }
    }

    @Override // yo8
    public final long n() {
        y1();
        return pmc.i0(W0(this.p0));
    }

    @Override // yo8
    public final void n0(int i) {
        y1();
        if (this.H != i) {
            this.H = i;
            this.l.h.b(11, i, 0).b();
            te teVar = new te(i, (byte) 3);
            ve6 ve6Var = this.m;
            ve6Var.c(8, teVar);
            u1();
            ve6Var.b();
        }
    }

    public final void n1(bi0 bi0Var, boolean z) {
        y1();
        List singletonList = Collections.singletonList(bi0Var);
        y1();
        o1(-1, -9223372036854775807L, singletonList, z);
    }

    @Override // yo8
    public final long o() {
        y1();
        return pmc.i0(this.p0.r);
    }

    @Override // yo8
    public final void o0(boolean z) {
        y1();
    }

    public final void o1(int i, long j, List list, boolean z) {
        int i2;
        long j2;
        int X0 = X0(this.p0);
        long n = n();
        this.J++;
        ArrayList arrayList = this.p;
        arrayList.clear();
        ArrayList arrayList2 = new ArrayList();
        for (int i3 = 0; i3 < list.size(); i3++) {
            m67 m67Var = new m67((bi0) list.get(i3), this.q);
            arrayList2.add(m67Var);
            arrayList.add(i3, new o94(m67Var.b, m67Var.a));
        }
        this.O = this.O.a().b(0, arrayList2.size());
        mp8 mp8Var = new mp8(arrayList, this.O);
        boolean p = mp8Var.p();
        int i4 = mp8Var.g;
        if (!p && i >= i4) {
            throw new fm2();
        }
        if (z) {
            j2 = -9223372036854775807L;
            i2 = mp8Var.a(this.I);
        } else if (i == -1) {
            i2 = X0;
            j2 = n;
        } else {
            i2 = i;
            j2 = j;
        }
        io8 d1 = d1(this.p0, mp8Var, e1(mp8Var, i2, j2));
        int i5 = d1.e;
        if (i5 == 1) {
            i5 = 1;
        } else {
            if (!mp8Var.p()) {
                if (i2 != -1) {
                    if (i2 < i4) {
                        i5 = 2;
                    }
                }
            }
            i5 = 4;
        }
        io8 c1 = c1(d1, i5);
        this.l.h.c(17, new w94(arrayList2, this.O, i2, pmc.T(j2))).b();
        w1(c1, 0, (this.p0.b.a.equals(c1.b.a) || this.p0.a.p()) ? false : true, 4, W0(c1), -1, false);
    }

    @Override // yo8
    public final void p(int i, long j) {
        j1(i, j, false);
    }

    @Override // yo8
    public final void p0(wo8 wo8Var) {
        y1();
        wo8Var.getClass();
        ve6 ve6Var = this.m;
        if (ve6Var.i) {
            m7f.p(Thread.currentThread() == ve6Var.a);
        }
        CopyOnWriteArraySet copyOnWriteArraySet = ve6Var.d;
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            ue6 ue6Var = (ue6) it.next();
            if (ue6Var.a.equals(wo8Var)) {
                te6 te6Var = ve6Var.c;
                ue6Var.d = true;
                if (te6Var != null && ue6Var.c) {
                    ue6Var.c = false;
                    te6Var.e(ue6Var.a, ue6Var.b.f());
                }
                copyOnWriteArraySet.remove(ue6Var);
            }
        }
    }

    public final void p1(z7a z7aVar) {
        y1();
        if (z7aVar == null) {
            z7aVar = z7a.f;
        }
        if (this.N.equals(z7aVar)) {
            return;
        }
        this.N = z7aVar;
        this.l.h.c(5, z7aVar).b();
    }

    @Override // yo8
    public final uo8 q() {
        y1();
        return this.P;
    }

    @Override // yo8
    public final void q0(lz6 lz6Var) {
        N0(zu5.u(lz6Var));
    }

    public final void q1(Surface surface) {
        Surface surface2 = this.T;
        boolean z = true;
        boolean z2 = (surface2 == null || surface2 == surface) ? false : true;
        long j = z2 ? this.B : -9223372036854775807L;
        ba4 ba4Var = this.l;
        if (!ba4Var.a0 && ba4Var.r.getThread().isAlive()) {
            eu2 eu2Var = new eu2(ba4Var.F);
            ba4Var.h.c(30, new Pair(surface, eu2Var)).b();
            if (j != -9223372036854775807L) {
                z = eu2Var.c(j);
            }
        }
        if (z2) {
            Surface surface3 = this.T;
            Surface surface4 = this.U;
            if (surface3 == surface4) {
                try {
                    surface4.release();
                } catch (Throwable unused) {
                }
                this.U = null;
            }
        }
        this.T = surface;
        if (z) {
            return;
        }
        t1(new d94(2, new ks2("Detaching surface timed out."), 1003));
    }

    @Override // yo8
    public final void r(lz6 lz6Var, long j) {
        T(zu5.u(lz6Var), 0, j);
    }

    @Override // yo8
    public final void r0(List list, int i, int i2) {
        y1();
        m7f.f(i >= 0 && i2 >= i);
        ArrayList arrayList = this.p;
        int size = arrayList.size();
        if (i > size) {
            return;
        }
        int min = Math.min(i2, size);
        if (min - i == list.size()) {
            for (int i3 = i; i3 < min; i3++) {
                if (((o94) arrayList.get(i3)).b.k.a((lz6) list.get(i3 - i))) {
                }
            }
            this.J++;
            crb crbVar = this.l.h;
            crbVar.getClass();
            brb d = crb.d();
            d.a = crbVar.a.obtainMessage(27, i, min, list);
            d.b();
            for (int i4 = i; i4 < min; i4++) {
                o94 o94Var = (o94) arrayList.get(i4);
                j2c j2cVar = o94Var.c;
                lz6 lz6Var = (lz6) list.get(i4 - i);
                o94Var.c = j2cVar instanceof v2c ? new v2c(((v2c) j2cVar).e, lz6Var) : new v2c(j2cVar, lz6Var);
            }
            w1(this.p0.j(new mp8(arrayList, this.O)), 0, false, 4, -9223372036854775807L, -1, false);
            return;
        }
        ArrayList T0 = T0(list);
        if (!this.p0.a.p()) {
            io8 h1 = h1(R0(this.p0, min, T0), i, min);
            w1(h1, 0, !h1.b.a.equals(this.p0.b.a), 4, W0(h1), -1, false);
        } else {
            boolean z = this.q0 == -1;
            y1();
            o1(-1, -9223372036854775807L, T0, z);
        }
    }

    public final void r1(Surface surface) {
        y1();
        i1();
        q1(surface);
        int i = surface == null ? 0 : -1;
        f1(i, i);
    }

    @Override // yo8
    public final boolean s() {
        y1();
        return this.p0.l;
    }

    @Override // yo8
    public final void s0(int i, int i2) {
        if (i != i2) {
            t0(i, i + 1, i2);
        }
    }

    public final void s1(TextureView textureView) {
        y1();
        if (textureView == null) {
            y1();
            i1();
            q1(null);
            f1(0, 0);
            return;
        }
        i1();
        this.X = textureView;
        if (textureView.getSurfaceTextureListener() != null) {
            lqd.f("ExoPlayerImpl", "Replacing existing SurfaceTextureListener.");
        }
        textureView.setSurfaceTextureListener(this.w);
        SurfaceTexture surfaceTexture = textureView.isAvailable() ? textureView.getSurfaceTexture() : null;
        if (surfaceTexture == null) {
            q1(null);
            f1(0, 0);
        } else {
            Surface surface = new Surface(surfaceTexture);
            q1(surface);
            this.U = surface;
            f1(textureView.getWidth(), textureView.getHeight());
        }
    }

    @Override // yo8
    public final void stop() {
        y1();
        t1(null);
        xu5 xu5Var = zu5.b;
        this.e0 = new i73(this.p0.s, ji9.e);
    }

    @Override // yo8
    public final void t() {
        P(0, ConnectionsManager.DEFAULT_DATACENTER_ID);
    }

    @Override // yo8
    public final void t0(int i, int i2, int i3) {
        y1();
        m7f.f(i >= 0 && i <= i2 && i3 >= 0);
        ArrayList arrayList = this.p;
        int size = arrayList.size();
        int min = Math.min(i2, size);
        int min2 = Math.min(i3, size - (min - i));
        if (i >= size || i == min || i == min2) {
            return;
        }
        j2c y0 = y0();
        this.J++;
        pmc.S(i, min, min2, arrayList);
        aua auaVar = this.O;
        auaVar.getClass();
        this.O = auaVar;
        mp8 mp8Var = new mp8(arrayList, this.O);
        io8 io8Var = this.p0;
        io8 d1 = d1(io8Var, mp8Var, Y0(y0, mp8Var, X0(io8Var), V0(this.p0)));
        aua auaVar2 = this.O;
        ba4 ba4Var = this.l;
        ba4Var.getClass();
        ba4Var.h.c(19, new x94(i, min, min2, auaVar2)).b();
        w1(d1, 0, false, 5, -9223372036854775807L, -1, false);
    }

    public final void t1(d94 d94Var) {
        io8 io8Var = this.p0;
        io8 c = io8Var.c(io8Var.b);
        c.q = c.s;
        c.r = 0L;
        io8 c1 = c1(c, 1);
        if (d94Var != null) {
            c1 = c1.f(d94Var);
        }
        this.J++;
        this.l.h.a(6).b();
        w1(c1, 0, false, 5, -9223372036854775807L, -1, false);
    }

    @Override // yo8
    public final lz6 u() {
        j2c y0 = y0();
        if (y0.p()) {
            return null;
        }
        return y0.m(l0(), this.a, 0L).b;
    }

    @Override // yo8
    public final boolean u0() {
        j2c y0 = y0();
        return !y0.p() && y0.m(l0(), this.a, 0L).h;
    }

    public final void u1() {
        uo8 uo8Var = this.P;
        String str = pmc.a;
        r94 r94Var = this.f;
        boolean j = r94Var.j();
        boolean c0 = r94Var.c0();
        boolean b1 = r94Var.b1();
        boolean a1 = r94Var.a1();
        boolean P0 = r94Var.P0();
        boolean u0 = r94Var.u0();
        boolean p = r94Var.y0().p();
        to8 to8Var = new to8();
        to8Var.a.c(this.c.a);
        boolean z = !j;
        to8Var.a(4, z);
        boolean z2 = false;
        to8Var.a(5, c0 && !j);
        to8Var.a(6, b1 && !j);
        to8Var.a(7, !p && (b1 || !P0 || c0) && !j);
        to8Var.a(8, a1 && !j);
        to8Var.a(9, !p && (a1 || (P0 && u0)) && !j);
        to8Var.a(10, z);
        to8Var.a(11, c0 && !j);
        if (c0 && !j) {
            z2 = true;
        }
        to8Var.a(12, z2);
        uo8 b = to8Var.b();
        this.P = b;
        if (b.equals(uo8Var)) {
            return;
        }
        this.m.c(13, new i94(this, (byte) 2));
    }

    @Override // yo8
    public final void v(boolean z) {
        y1();
        if (this.I != z) {
            this.I = z;
            this.l.h.b(12, z ? 1 : 0, 0).b();
            j94 j94Var = new j94((byte) 0, z);
            ve6 ve6Var = this.m;
            ve6Var.c(9, j94Var);
            u1();
            ve6Var.b();
        }
    }

    @Override // yo8
    public final int v0() {
        y1();
        return this.p0.n;
    }

    public final void v1(int i, boolean z) {
        io8 io8Var = this.p0;
        int i2 = io8Var.n;
        int i3 = (i2 != 1 || z) ? 0 : 1;
        if (io8Var.l == z && i2 == i3 && io8Var.m == i) {
            return;
        }
        this.J++;
        if (io8Var.p) {
            io8Var = io8Var.a();
        }
        io8 e = io8Var.e(i, i3, z);
        this.l.h.b(1, z ? 1 : 0, (i3 << 4) | i).b();
        w1(e, 0, false, 5, -9223372036854775807L, -1, false);
    }

    @Override // yo8
    public final int w() {
        if (!m0(16)) {
            return 0;
        }
        long b0 = b0();
        long duration = getDuration();
        if (b0 == -9223372036854775807L || duration == -9223372036854775807L) {
            return 0;
        }
        if (duration == 0) {
            return 100;
        }
        String str = pmc.a;
        long d = e4f.d(b0, 100L);
        return pmc.i(h1f.d((d == Long.MAX_VALUE || d == Long.MIN_VALUE) ? b0 / (duration / 100) : d / duration), 0, 100);
    }

    @Override // yo8
    public final void w0(List list) {
        Z(ConnectionsManager.DEFAULT_DATACENTER_ID, list);
    }

    public final void w1(final io8 io8Var, int i, boolean z, int i2, long j, int i3, boolean z2) {
        int i4;
        Pair pair;
        int i5;
        lz6 lz6Var;
        int i6;
        boolean z3;
        boolean z4;
        int i7;
        int i8;
        Object obj;
        lz6 lz6Var2;
        Object obj2;
        long j2;
        long j3;
        long j4;
        long Z0;
        Object obj3;
        lz6 lz6Var3;
        Object obj4;
        io8 io8Var2 = this.p0;
        this.p0 = io8Var;
        if (!io8Var.a.p()) {
            m7f.o(String.format(Locale.US, "periodUid %s not found in timeline %s with size %d", io8Var.b.a, io8Var.a.getClass().getName(), Integer.valueOf(io8Var.a.o())), io8Var.a.b(io8Var.b.a) != -1);
        }
        boolean equals = io8Var2.a.equals(io8Var.a);
        i2c i2cVar = this.a;
        g2c g2cVar = this.o;
        j2c j2cVar = io8Var2.a;
        a67 a67Var = io8Var2.b;
        j2c j2cVar2 = io8Var.a;
        a67 a67Var2 = io8Var.b;
        if (j2cVar2.p() && j2cVar.p()) {
            pair = new Pair(Boolean.FALSE, -1);
            i4 = 0;
        } else {
            i4 = 0;
            if (j2cVar2.p() != j2cVar.p()) {
                pair = new Pair(Boolean.TRUE, 3);
            } else if (j2cVar.m(j2cVar.g(a67Var.a, g2cVar).c, i2cVar, 0L).a.equals(j2cVar2.m(j2cVar2.g(a67Var2.a, g2cVar).c, i2cVar, 0L).a)) {
                pair = (z && i2 == 0 && a67Var.d < a67Var2.d) ? new Pair(Boolean.TRUE, 0) : (z && i2 == 1 && z2) ? new Pair(Boolean.TRUE, 2) : new Pair(Boolean.FALSE, -1);
            } else {
                if (z) {
                    i5 = 1;
                    if (i2 != 0) {
                        if (i2 == 1) {
                            i5 = 2;
                        }
                    }
                    pair = new Pair(Boolean.TRUE, Integer.valueOf(i5));
                }
                if (equals) {
                    trb.a();
                    return;
                } else {
                    i5 = 3;
                    pair = new Pair(Boolean.TRUE, Integer.valueOf(i5));
                }
            }
        }
        boolean booleanValue = ((Boolean) pair.first).booleanValue();
        int intValue = ((Integer) pair.second).intValue();
        if (booleanValue) {
            lz6Var = !io8Var.a.p() ? io8Var.a.m(io8Var.a.g(io8Var.b.a, this.o).c, this.a, 0L).b : null;
            this.o0 = tz6.M;
        } else {
            lz6Var = null;
        }
        if (booleanValue || !io8Var2.j.equals(io8Var.j)) {
            rz6 a = this.o0.a();
            List list = io8Var.j;
            for (int i9 = i4; i9 < list.size(); i9++) {
                lm7 lm7Var = (lm7) list.get(i9);
                int i10 = i4;
                while (true) {
                    jm7[] jm7VarArr = lm7Var.a;
                    if (i10 < jm7VarArr.length) {
                        jm7VarArr[i10].b(a);
                        i10++;
                    }
                }
            }
            this.o0 = new tz6(a);
        }
        tz6 S0 = S0();
        boolean equals2 = S0.equals(this.Q);
        this.Q = S0;
        int i11 = io8Var2.l != io8Var.l ? 1 : i4;
        int i12 = io8Var2.e != io8Var.e ? 1 : i4;
        if (i12 != 0 || i11 != 0) {
            x1();
        }
        int i13 = io8Var2.g != io8Var.g ? 1 : i4;
        if (!equals) {
            this.m.c(i4, new c61(io8Var, i));
        }
        if (z) {
            g2c g2cVar2 = new g2c();
            if (io8Var2.a.p()) {
                i6 = i11;
                z3 = equals2;
                z4 = booleanValue;
                i7 = i3;
                i8 = i7;
                obj = null;
                lz6Var2 = null;
                obj2 = null;
            } else {
                Object obj5 = io8Var2.b.a;
                io8Var2.a.g(obj5, g2cVar2);
                int i14 = g2cVar2.c;
                int b = io8Var2.a.b(obj5);
                i6 = i11;
                z3 = equals2;
                z4 = booleanValue;
                obj = io8Var2.a.m(i14, this.a, 0L).a;
                lz6Var2 = this.a.b;
                obj2 = obj5;
                i7 = i14;
                i8 = b;
            }
            a67 a67Var3 = io8Var2.b;
            if (i2 == 0) {
                boolean c = a67Var3.c();
                a67 a67Var4 = io8Var2.b;
                if (c) {
                    j4 = g2cVar2.a(a67Var4.b, a67Var4.c);
                    Z0 = Z0(io8Var2);
                } else if (a67Var4.e != -1) {
                    j4 = Z0(this.p0);
                    Z0 = j4;
                } else {
                    j2 = g2cVar2.e;
                    j3 = g2cVar2.d;
                    j4 = j2 + j3;
                    Z0 = j4;
                }
            } else if (a67Var3.c()) {
                j4 = io8Var2.s;
                Z0 = Z0(io8Var2);
            } else {
                j2 = g2cVar2.e;
                j3 = io8Var2.s;
                j4 = j2 + j3;
                Z0 = j4;
            }
            long i0 = pmc.i0(j4);
            long i02 = pmc.i0(Z0);
            a67 a67Var5 = io8Var2.b;
            xo8 xo8Var = new xo8(obj, i7, lz6Var2, obj2, i8, i0, i02, a67Var5.b, a67Var5.c);
            i2c i2cVar2 = this.a;
            int l0 = l0();
            int A = A();
            if (this.p0.a.p()) {
                obj3 = null;
                lz6Var3 = null;
                obj4 = null;
            } else {
                io8 io8Var3 = this.p0;
                Object obj6 = io8Var3.b.a;
                io8Var3.a.g(obj6, this.o);
                A = this.p0.a.b(obj6);
                Object obj7 = this.p0.a.m(l0, i2cVar2, 0L).a;
                lz6Var3 = i2cVar2.b;
                obj4 = obj6;
                obj3 = obj7;
            }
            int i15 = A;
            long i03 = pmc.i0(j);
            long i04 = this.p0.b.c() ? pmc.i0(Z0(this.p0)) : i03;
            a67 a67Var6 = this.p0.b;
            this.m.c(11, new k94(i2, xo8Var, new xo8(obj3, l0, lz6Var3, obj4, i15, i03, i04, a67Var6.b, a67Var6.c)));
        } else {
            i6 = i11;
            z3 = equals2;
            z4 = booleanValue;
        }
        final byte b2 = 7;
        if (z4) {
            this.m.c(1, new qh(lz6Var, intValue, b2));
        }
        final byte b3 = 8;
        if (io8Var2.f != io8Var.f) {
            this.m.c(10, new se6() { // from class: g94
                @Override // se6
                public final void invoke(Object obj8) {
                    byte b4 = b2;
                    io8 io8Var4 = io8Var;
                    wo8 wo8Var = (wo8) obj8;
                    switch (b4) {
                        case 0:
                            wo8Var.f(io8Var4.g);
                            wo8Var.o(io8Var4.g);
                            break;
                        case 1:
                            wo8Var.H(io8Var4.e, io8Var4.l);
                            break;
                        case 2:
                            wo8Var.t(io8Var4.e);
                            break;
                        case 3:
                            wo8Var.p(io8Var4.m, io8Var4.l);
                            break;
                        case 4:
                            wo8Var.c(io8Var4.n);
                            break;
                        case 5:
                            wo8Var.P(io8Var4.m());
                            break;
                        case 6:
                            wo8Var.J(io8Var4.o);
                            break;
                        case 7:
                            wo8Var.E(io8Var4.f);
                            break;
                        case 8:
                            wo8Var.F(io8Var4.f);
                            break;
                        default:
                            wo8Var.z((ncc) io8Var4.i.e);
                            break;
                    }
                }
            });
            if (io8Var.f != null) {
                this.m.c(10, new se6() { // from class: g94
                    @Override // se6
                    public final void invoke(Object obj8) {
                        byte b4 = b3;
                        io8 io8Var4 = io8Var;
                        wo8 wo8Var = (wo8) obj8;
                        switch (b4) {
                            case 0:
                                wo8Var.f(io8Var4.g);
                                wo8Var.o(io8Var4.g);
                                break;
                            case 1:
                                wo8Var.H(io8Var4.e, io8Var4.l);
                                break;
                            case 2:
                                wo8Var.t(io8Var4.e);
                                break;
                            case 3:
                                wo8Var.p(io8Var4.m, io8Var4.l);
                                break;
                            case 4:
                                wo8Var.c(io8Var4.n);
                                break;
                            case 5:
                                wo8Var.P(io8Var4.m());
                                break;
                            case 6:
                                wo8Var.J(io8Var4.o);
                                break;
                            case 7:
                                wo8Var.E(io8Var4.f);
                                break;
                            case 8:
                                wo8Var.F(io8Var4.f);
                                break;
                            default:
                                wo8Var.z((ncc) io8Var4.i.e);
                                break;
                        }
                    }
                });
            }
        }
        lcc lccVar = io8Var2.i;
        lcc lccVar2 = io8Var.i;
        if (lccVar != lccVar2) {
            hg3 hg3Var = this.i;
            ry4 ry4Var = (ry4) lccVar2.f;
            hg3Var.getClass();
            hg3Var.c = ry4Var;
            final byte b4 = 9;
            this.m.c(2, new se6() { // from class: g94
                @Override // se6
                public final void invoke(Object obj8) {
                    byte b42 = b4;
                    io8 io8Var4 = io8Var;
                    wo8 wo8Var = (wo8) obj8;
                    switch (b42) {
                        case 0:
                            wo8Var.f(io8Var4.g);
                            wo8Var.o(io8Var4.g);
                            break;
                        case 1:
                            wo8Var.H(io8Var4.e, io8Var4.l);
                            break;
                        case 2:
                            wo8Var.t(io8Var4.e);
                            break;
                        case 3:
                            wo8Var.p(io8Var4.m, io8Var4.l);
                            break;
                        case 4:
                            wo8Var.c(io8Var4.n);
                            break;
                        case 5:
                            wo8Var.P(io8Var4.m());
                            break;
                        case 6:
                            wo8Var.J(io8Var4.o);
                            break;
                        case 7:
                            wo8Var.E(io8Var4.f);
                            break;
                        case 8:
                            wo8Var.F(io8Var4.f);
                            break;
                        default:
                            wo8Var.z((ncc) io8Var4.i.e);
                            break;
                    }
                }
            });
        }
        if (!z3) {
            this.m.c(14, new hx3(this.Q, b3));
        }
        if (i13 != 0) {
            final byte b5 = 0;
            this.m.c(3, new se6() { // from class: g94
                @Override // se6
                public final void invoke(Object obj8) {
                    byte b42 = b5;
                    io8 io8Var4 = io8Var;
                    wo8 wo8Var = (wo8) obj8;
                    switch (b42) {
                        case 0:
                            wo8Var.f(io8Var4.g);
                            wo8Var.o(io8Var4.g);
                            break;
                        case 1:
                            wo8Var.H(io8Var4.e, io8Var4.l);
                            break;
                        case 2:
                            wo8Var.t(io8Var4.e);
                            break;
                        case 3:
                            wo8Var.p(io8Var4.m, io8Var4.l);
                            break;
                        case 4:
                            wo8Var.c(io8Var4.n);
                            break;
                        case 5:
                            wo8Var.P(io8Var4.m());
                            break;
                        case 6:
                            wo8Var.J(io8Var4.o);
                            break;
                        case 7:
                            wo8Var.E(io8Var4.f);
                            break;
                        case 8:
                            wo8Var.F(io8Var4.f);
                            break;
                        default:
                            wo8Var.z((ncc) io8Var4.i.e);
                            break;
                    }
                }
            });
        }
        if (i12 != 0 || i6 != 0) {
            final byte b6 = 1;
            this.m.c(-1, new se6() { // from class: g94
                @Override // se6
                public final void invoke(Object obj8) {
                    byte b42 = b6;
                    io8 io8Var4 = io8Var;
                    wo8 wo8Var = (wo8) obj8;
                    switch (b42) {
                        case 0:
                            wo8Var.f(io8Var4.g);
                            wo8Var.o(io8Var4.g);
                            break;
                        case 1:
                            wo8Var.H(io8Var4.e, io8Var4.l);
                            break;
                        case 2:
                            wo8Var.t(io8Var4.e);
                            break;
                        case 3:
                            wo8Var.p(io8Var4.m, io8Var4.l);
                            break;
                        case 4:
                            wo8Var.c(io8Var4.n);
                            break;
                        case 5:
                            wo8Var.P(io8Var4.m());
                            break;
                        case 6:
                            wo8Var.J(io8Var4.o);
                            break;
                        case 7:
                            wo8Var.E(io8Var4.f);
                            break;
                        case 8:
                            wo8Var.F(io8Var4.f);
                            break;
                        default:
                            wo8Var.z((ncc) io8Var4.i.e);
                            break;
                    }
                }
            });
        }
        final byte b7 = 4;
        if (i12 != 0) {
            final byte b8 = 2;
            this.m.c(4, new se6() { // from class: g94
                @Override // se6
                public final void invoke(Object obj8) {
                    byte b42 = b8;
                    io8 io8Var4 = io8Var;
                    wo8 wo8Var = (wo8) obj8;
                    switch (b42) {
                        case 0:
                            wo8Var.f(io8Var4.g);
                            wo8Var.o(io8Var4.g);
                            break;
                        case 1:
                            wo8Var.H(io8Var4.e, io8Var4.l);
                            break;
                        case 2:
                            wo8Var.t(io8Var4.e);
                            break;
                        case 3:
                            wo8Var.p(io8Var4.m, io8Var4.l);
                            break;
                        case 4:
                            wo8Var.c(io8Var4.n);
                            break;
                        case 5:
                            wo8Var.P(io8Var4.m());
                            break;
                        case 6:
                            wo8Var.J(io8Var4.o);
                            break;
                        case 7:
                            wo8Var.E(io8Var4.f);
                            break;
                        case 8:
                            wo8Var.F(io8Var4.f);
                            break;
                        default:
                            wo8Var.z((ncc) io8Var4.i.e);
                            break;
                    }
                }
            });
        }
        final byte b9 = 5;
        if (i6 != 0 || io8Var2.m != io8Var.m) {
            final byte b10 = 3;
            this.m.c(5, new se6() { // from class: g94
                @Override // se6
                public final void invoke(Object obj8) {
                    byte b42 = b10;
                    io8 io8Var4 = io8Var;
                    wo8 wo8Var = (wo8) obj8;
                    switch (b42) {
                        case 0:
                            wo8Var.f(io8Var4.g);
                            wo8Var.o(io8Var4.g);
                            break;
                        case 1:
                            wo8Var.H(io8Var4.e, io8Var4.l);
                            break;
                        case 2:
                            wo8Var.t(io8Var4.e);
                            break;
                        case 3:
                            wo8Var.p(io8Var4.m, io8Var4.l);
                            break;
                        case 4:
                            wo8Var.c(io8Var4.n);
                            break;
                        case 5:
                            wo8Var.P(io8Var4.m());
                            break;
                        case 6:
                            wo8Var.J(io8Var4.o);
                            break;
                        case 7:
                            wo8Var.E(io8Var4.f);
                            break;
                        case 8:
                            wo8Var.F(io8Var4.f);
                            break;
                        default:
                            wo8Var.z((ncc) io8Var4.i.e);
                            break;
                    }
                }
            });
        }
        final byte b11 = 6;
        if (io8Var2.n != io8Var.n) {
            this.m.c(6, new se6() { // from class: g94
                @Override // se6
                public final void invoke(Object obj8) {
                    byte b42 = b7;
                    io8 io8Var4 = io8Var;
                    wo8 wo8Var = (wo8) obj8;
                    switch (b42) {
                        case 0:
                            wo8Var.f(io8Var4.g);
                            wo8Var.o(io8Var4.g);
                            break;
                        case 1:
                            wo8Var.H(io8Var4.e, io8Var4.l);
                            break;
                        case 2:
                            wo8Var.t(io8Var4.e);
                            break;
                        case 3:
                            wo8Var.p(io8Var4.m, io8Var4.l);
                            break;
                        case 4:
                            wo8Var.c(io8Var4.n);
                            break;
                        case 5:
                            wo8Var.P(io8Var4.m());
                            break;
                        case 6:
                            wo8Var.J(io8Var4.o);
                            break;
                        case 7:
                            wo8Var.E(io8Var4.f);
                            break;
                        case 8:
                            wo8Var.F(io8Var4.f);
                            break;
                        default:
                            wo8Var.z((ncc) io8Var4.i.e);
                            break;
                    }
                }
            });
        }
        if (io8Var2.m() != io8Var.m()) {
            this.m.c(7, new se6() { // from class: g94
                @Override // se6
                public final void invoke(Object obj8) {
                    byte b42 = b9;
                    io8 io8Var4 = io8Var;
                    wo8 wo8Var = (wo8) obj8;
                    switch (b42) {
                        case 0:
                            wo8Var.f(io8Var4.g);
                            wo8Var.o(io8Var4.g);
                            break;
                        case 1:
                            wo8Var.H(io8Var4.e, io8Var4.l);
                            break;
                        case 2:
                            wo8Var.t(io8Var4.e);
                            break;
                        case 3:
                            wo8Var.p(io8Var4.m, io8Var4.l);
                            break;
                        case 4:
                            wo8Var.c(io8Var4.n);
                            break;
                        case 5:
                            wo8Var.P(io8Var4.m());
                            break;
                        case 6:
                            wo8Var.J(io8Var4.o);
                            break;
                        case 7:
                            wo8Var.E(io8Var4.f);
                            break;
                        case 8:
                            wo8Var.F(io8Var4.f);
                            break;
                        default:
                            wo8Var.z((ncc) io8Var4.i.e);
                            break;
                    }
                }
            });
        }
        if (!io8Var2.o.equals(io8Var.o)) {
            this.m.c(12, new se6() { // from class: g94
                @Override // se6
                public final void invoke(Object obj8) {
                    byte b42 = b11;
                    io8 io8Var4 = io8Var;
                    wo8 wo8Var = (wo8) obj8;
                    switch (b42) {
                        case 0:
                            wo8Var.f(io8Var4.g);
                            wo8Var.o(io8Var4.g);
                            break;
                        case 1:
                            wo8Var.H(io8Var4.e, io8Var4.l);
                            break;
                        case 2:
                            wo8Var.t(io8Var4.e);
                            break;
                        case 3:
                            wo8Var.p(io8Var4.m, io8Var4.l);
                            break;
                        case 4:
                            wo8Var.c(io8Var4.n);
                            break;
                        case 5:
                            wo8Var.P(io8Var4.m());
                            break;
                        case 6:
                            wo8Var.J(io8Var4.o);
                            break;
                        case 7:
                            wo8Var.E(io8Var4.f);
                            break;
                        case 8:
                            wo8Var.F(io8Var4.f);
                            break;
                        default:
                            wo8Var.z((ncc) io8Var4.i.e);
                            break;
                    }
                }
            });
        }
        u1();
        this.m.b();
        if (io8Var2.p != io8Var.p) {
            Iterator it = this.n.iterator();
            while (it.hasNext()) {
                ((m94) it.next()).a.x1();
            }
        }
    }

    @Override // yo8
    public final long x() {
        y1();
        return this.n0;
    }

    @Override // yo8
    public final int x0() {
        y1();
        return this.H;
    }

    public final void x1() {
        int h = h();
        tv5 tv5Var = this.A;
        fzc fzcVar = this.z;
        boolean z = false;
        if (h != 1) {
            if (h == 2 || h == 3) {
                y1();
                boolean z2 = this.p0.p;
                if (s() && !z2) {
                    z = true;
                }
                fzcVar.b(z);
                tv5Var.a(s());
                return;
            }
            if (h != 4) {
                trb.a();
                return;
            }
        }
        fzcVar.b(false);
        tv5Var.a(false);
    }

    @Override // yo8
    public final void y(wo8 wo8Var) {
        wo8Var.getClass();
        this.m.a(wo8Var);
    }

    @Override // yo8
    public final j2c y0() {
        y1();
        return this.p0.a;
    }

    public final void y1() {
        this.d.b();
        Thread currentThread = Thread.currentThread();
        Looper looper = this.t;
        if (currentThread != looper.getThread()) {
            String name = Thread.currentThread().getName();
            String name2 = looper.getThread().getName();
            String str = pmc.a;
            Locale locale = Locale.US;
            String k = o40.k("Player is accessed on the wrong thread.\nCurrent thread: '", name, "'\nExpected thread: '", name2, "'\nSee https://developer.android.com/guide/topics/media/issues/player-accessed-on-wrong-thread");
            if (this.f0) {
                trb.b(k);
            } else {
                lqd.g("ExoPlayerImpl", k, this.g0 ? null : new IllegalStateException());
                this.g0 = true;
            }
        }
    }

    @Override // yo8
    public final long z() {
        j2c y0 = y0();
        if (y0.p()) {
            return -9223372036854775807L;
        }
        return pmc.i0(y0.m(l0(), this.a, 0L).l);
    }

    @Override // yo8
    public final boolean z0() {
        y1();
        return false;
    }
}
