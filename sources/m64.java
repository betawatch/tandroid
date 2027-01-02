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
import androidx.media3.effect.SingleInputVideoGraph$Factory;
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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class m64 implements ti8 {
    public final tq5 A;
    public final short B;
    public final jv4 C;
    public final mb0 D;
    public final l64 E;
    public final nf3 F;
    public final nf3 G;
    public int H;
    public boolean I;
    public int J;
    public byte K;
    public boolean L;
    public final yu9 M;
    public ry9 N;
    public jia O;
    public pi8 P;
    public xu6 Q;
    public xu6 R;
    public wo4 S;
    public Surface T;
    public Surface U;
    public SurfaceHolder V;
    public boolean W;
    public TextureView X;
    public final boolean Y;
    public bla Z;
    public final cze a;
    public h10 a0;
    public final hm6 b;
    public float b0;
    public final pi8 c;
    public float c0;
    public final fr2 d;
    public boolean d0;
    public final Context e;
    public t33 e0;
    public final m64 f;
    public final boolean f0;
    public final ni0[] g;
    public boolean g0;
    public final ni0[] h;
    public final int h0;
    public final md3 i;
    public boolean i0;
    public final reb j;
    public final of3 j0;
    public final c64 k;
    public bpf k0;
    public final w64 l;
    public final short l0;
    public final m96 m;
    public final short m0;
    public final CopyOnWriteArraySet n;
    public final short n0;
    public final aze o;
    public xu6 o0;
    public final ArrayList p;
    public ci8 p0;
    public final boolean q;
    public int q0;
    public final b17 r;
    public long r0;
    public final p93 s;
    public ce2 s0;
    public final Looper t;
    public final ArrayList t0;
    public final aa3 u;
    public final peb v;
    public final g64 w;
    public final h64 x;
    public final mi4 y;
    public final rxf z;

    static {
        qu6.a("media3.exoplayer");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [int, short] */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, m64] */
    /* JADX WARN: Type inference failed for: r1v12, types: [m64] */
    /* JADX WARN: Type inference failed for: r3v12, types: [int, short] */
    /* JADX WARN: Type inference failed for: r3v15, types: [int, short] */
    /* JADX WARN: Type inference failed for: r3v9, types: [int, short] */
    public m64(w54 w54Var) {
        int i;
        m64 m64Var;
        byte b = 0;
        m64 obj = new Object();
        obj.a = new cze();
        obj.t0 = new ArrayList();
        obj.d = new fr2();
        try {
            dog.f("ExoPlayerImpl", "Init " + Integer.toHexString(System.identityHashCode(obj)) + " [AndroidXMedia3/1.11.1] [" + ojf.a + "]");
            Context context = w54Var.a;
            obj.e = context.getApplicationContext();
            p41 p41Var = w54Var.h;
            peb pebVar = w54Var.b;
            p41Var.getClass();
            obj.s = new p93(pebVar);
            obj.h0 = w54Var.j;
            obj.a0 = w54Var.k;
            obj.Y = w54Var.l;
            obj.d0 = false;
            obj.B = w54Var.u;
            g64 g64Var = new g64(obj);
            obj.w = g64Var;
            obj.x = new h64();
            Handler handler = new Handler(w54Var.i);
            mb9 mb9Var = (mb9) w54Var.c.get();
            ni0[] b2 = mb9Var.b(handler, g64Var, g64Var, g64Var, g64Var);
            obj.g = b2;
            d7i.q(b2.length > 0);
            obj.h = new ni0[b2.length];
            int i2 = 0;
            while (true) {
                ni0[] ni0VarArr = obj.h;
                if (i2 >= ni0VarArr.length) {
                    break;
                }
                mb9Var.a(obj.g[i2]);
                ni0VarArr[i2] = null;
                i2++;
            }
            md3 md3Var = (md3) w54Var.e.get();
            obj.i = md3Var;
            obj.r = (b17) w54Var.d.get();
            aa3 d = aa3.d(w54Var.g.b);
            obj.u = d;
            obj.q = w54Var.m;
            obj.N = w54Var.n;
            obj.l0 = w54Var.p;
            obj.m0 = w54Var.q;
            obj.n0 = w54Var.r;
            obj.M = w54Var.o;
            Looper looper = w54Var.i;
            obj.t = looper;
            peb pebVar2 = w54Var.b;
            obj.v = pebVar2;
            obj.f = obj;
            obj.m = new m96(new CopyOnWriteArraySet(), looper, looper.getThread(), pebVar2, new cp3(obj, (byte) 22), true);
            CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
            obj.n = copyOnWriteArraySet;
            obj.p = new ArrayList();
            obj.O = new jia();
            ni0[] ni0VarArr2 = obj.g;
            hm6 hm6Var = new hm6(new kb9[ni0VarArr2.length], new z64[ni0VarArr2.length], w8f.b, null);
            obj.b = hm6Var;
            obj.o = new aze();
            oi8 oi8Var = new oi8();
            oi8Var.a.g(1, 2, 3, 13, 14, 15, 16, 17, 18, 19, 31, 20, 30, 21, 35, 22, 24, 27, 28, 32);
            md3Var.getClass();
            oi8Var.a(29, true);
            pi8 b3 = oi8Var.b();
            obj.c = b3;
            oi8 oi8Var2 = new oi8();
            n41 n41Var = oi8Var2.a;
            n41Var.e(b3.a);
            n41Var.c(4);
            n41Var.c(10);
            obj.P = oi8Var2.b();
            obj.j = pebVar2.a(looper, null);
            c64 c64Var = new c64(obj, b);
            obj.k = c64Var;
            obj.p0 = ci8.k(hm6Var);
            obj.s.W(obj, looper);
            yi8 yi8Var = new yi8(w54Var.B);
            w64 w64Var = new w64(obj.e, obj.g, obj.h, md3Var, hm6Var, (bc3) w54Var.f.get(), d, obj.H, obj.I, obj.s, obj.N, w54Var.s, w54Var.t, w54Var.C, looper, pebVar2, c64Var, yi8Var, obj.x, w54Var.D);
            reb rebVar = w64Var.h;
            obj.l = w64Var;
            Looper looper2 = w64Var.r;
            obj.b0 = 1.0f;
            obj.H = 0;
            xu6 xu6Var = xu6.M;
            obj.Q = xu6Var;
            obj.R = xu6Var;
            obj.o0 = xu6Var;
            obj.q0 = -1;
            obj.e0 = t33.d;
            obj.f0 = true;
            obj.y(obj.s);
            d.a(new Handler(looper), obj.s);
            copyOnWriteArraySet.add(obj.w);
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 31) {
                try {
                    Context context2 = obj.e;
                    boolean z = w54Var.z;
                    reb a = pebVar2.a(w64Var.r, null);
                    i = 31;
                    hi hiVar = new hi((Object) context2, z, (Object) obj, (Object) yi8Var, (byte) 17);
                    m64Var = obj;
                    a.f(hiVar);
                } catch (Throwable th) {
                    th = th;
                    obj = obj;
                    obj.d.e();
                    throw th;
                }
            } else {
                i = 31;
                m64Var = obj;
            }
            m64 m64Var2 = m64Var;
            try {
                jv4 jv4Var = new jv4((Object) 0, looper2, looper, pebVar2, new c64(m64Var, (byte) 1));
                m64Var2.C = jv4Var;
                jv4Var.m(new mw3((Object) m64Var2, (byte) 11));
                mi4 mi4Var = new mi4(w54Var.a, looper2, w54Var.i, m64Var2.w, pebVar2);
                m64Var2.y = mi4Var;
                mi4Var.k0();
                boolean z2 = (w54Var.v == Integer.MAX_VALUE || w54Var.w == Integer.MAX_VALUE || w54Var.x == Integer.MAX_VALUE || w54Var.y == Integer.MAX_VALUE) ? false : true;
                rxf rxfVar = new rxf(context, looper2, pebVar2);
                m64Var2.z = rxfVar;
                if (rxfVar.a != z2) {
                    rxfVar.a = z2;
                    rxfVar.a(z2, rxfVar.b);
                }
                m64Var2.A = new tq5(context, looper2, pebVar2);
                m64Var2.j0 = of3.c;
                m64Var2.k0 = bpf.d;
                m64Var2.Z = bla.c;
                m64Var2.E = i3 >= 34 ? new l64(m64Var2, context) : null;
                m64Var2.F = new nf3((byte) 6);
                m64Var2.G = new nf3((byte) 6);
                obj = m64Var2;
                obj.D = new mb0(obj, m64Var2.w, m64Var2.v, w54Var.v, w54Var.w, w54Var.x, w54Var.y);
                rebVar.c(38, obj.M).b();
                rebVar.d(obj.a0, i, 0, 0).b();
                obj.n1(1, 3, obj.a0);
                obj.n1(2, 4, Integer.valueOf(obj.Y ? 1 : 0));
                obj.n1(2, 5, 0);
                obj.n1(1, 9, Boolean.valueOf(obj.d0));
                obj.n1(6, 8, obj.x);
                obj.n1(-1, 16, Integer.valueOf(obj.h0));
                obj.d.e();
            } catch (Throwable th2) {
                th = th2;
                obj = m64Var2;
                obj.d.e();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static long a1(ci8 ci8Var) {
        cze czeVar = new cze();
        aze azeVar = new aze();
        ci8Var.a.g(ci8Var.b.a, azeVar);
        long j = ci8Var.c;
        return j == -9223372036854775807L ? ci8Var.a.m(azeVar.c, czeVar, 0L).k : azeVar.e + j;
    }

    public static ci8 d1(ci8 ci8Var, int i) {
        ci8 h = ci8Var.h(i);
        return (i == 1 || i == 4) ? h.b(false) : h;
    }

    @Override // ti8
    public final int A() {
        B1();
        if (!this.p0.a.p()) {
            ci8 ci8Var = this.p0;
            return ci8Var.a.b(ci8Var.b.a);
        }
        int i = this.q0;
        if (i == -1) {
            return 0;
        }
        return i;
    }

    @Override // ti8
    public final void A0(int i, pu6 pu6Var) {
        r0(xp5.u(pu6Var), i, i + 1);
    }

    public final void A1() {
        int h = h();
        tq5 tq5Var = this.A;
        rxf rxfVar = this.z;
        boolean z = false;
        if (h != 1) {
            if (h == 2 || h == 3) {
                B1();
                boolean z2 = this.p0.p;
                if (s() && !z2) {
                    z = true;
                }
                rxfVar.b(z);
                tq5Var.a(s());
                return;
            }
            if (h != 4) {
                fce.a();
                return;
            }
        }
        rxfVar.b(false);
        tq5Var.a(false);
    }

    @Override // ti8
    public final bpf B() {
        B1();
        return this.k0;
    }

    @Override // ti8
    public final Looper B0() {
        return this.t;
    }

    public final void B1() {
        this.d.b();
        Thread currentThread = Thread.currentThread();
        Looper looper = this.t;
        if (currentThread != looper.getThread()) {
            String name = Thread.currentThread().getName();
            String name2 = looper.getThread().getName();
            String str = ojf.a;
            Locale locale = Locale.US;
            String j = b50.j("Player is accessed on the wrong thread.\nCurrent thread: '", name, "'\nExpected thread: '", name2, "'\nSee https://developer.android.com/guide/topics/media/issues/player-accessed-on-wrong-thread");
            if (this.f0) {
                fce.b(j);
            } else {
                dog.h("ExoPlayerImpl", j, this.g0 ? null : new IllegalStateException());
                this.g0 = true;
            }
        }
    }

    @Override // ti8
    public final void C() {
        m1();
    }

    @Override // ti8
    public final void C0() {
        B1();
        if (this.b0 != 0.0f) {
            R(0.0f);
        }
    }

    @Override // ti8
    public final float D() {
        B1();
        return this.b0;
    }

    @Override // ti8
    public final void D0(pu6 pu6Var) {
        N0(xp5.u(pu6Var));
    }

    @Override // ti8
    public final void E() {
        k1(l0(), -9223372036854775807L, false);
    }

    @Override // ti8
    public final void E0() {
        B1();
    }

    @Override // ti8
    public final h10 F() {
        B1();
        return this.a0;
    }

    @Override // ti8
    public final boolean F0() {
        B1();
        return this.I;
    }

    @Override // ti8
    public final void G(int i, boolean z) {
        B1();
    }

    @Override // ti8
    public final u8f G0() {
        B1();
        return this.i.f;
    }

    @Override // ti8
    public final of3 H() {
        B1();
        return this.j0;
    }

    @Override // ti8
    public final long H0() {
        B1();
        if (this.p0.a.p()) {
            return this.r0;
        }
        ci8 ci8Var = this.p0;
        long j = 0;
        if (ci8Var.k.d != ci8Var.b.d) {
            return ojf.n0(ci8Var.a.m(l0(), this.a, 0L).l);
        }
        long j2 = ci8Var.q;
        if (this.p0.k.c()) {
            ci8 ci8Var2 = this.p0;
            ci8Var2.a.g(ci8Var2.k.a, this.o).d(this.p0.k.b);
        } else {
            j = j2;
        }
        ci8 ci8Var3 = this.p0;
        dze dzeVar = ci8Var3.a;
        Object obj = ci8Var3.k.a;
        aze azeVar = this.o;
        dzeVar.g(obj, azeVar);
        return ojf.n0(j + azeVar.e);
    }

    @Override // ti8
    public final void I() {
        B1();
    }

    @Override // ti8
    public final void I0(int i) {
        B1();
    }

    @Override // ti8
    public final void J(int i, int i2) {
        B1();
    }

    @Override // ti8
    public final void J0() {
        int e;
        if (y0().p() || m()) {
            B1();
            return;
        }
        if (!b1()) {
            if (P0() && u0()) {
                k1(l0(), -9223372036854775807L, false);
                return;
            } else {
                B1();
                return;
            }
        }
        dze y0 = y0();
        if (y0.p()) {
            e = -1;
        } else {
            int l0 = l0();
            B1();
            int i = this.H;
            if (i == 1) {
                i = 0;
            }
            B1();
            e = y0.e(l0, i, this.I);
        }
        if (e == -1) {
            B1();
        } else if (e == l0()) {
            k1(l0(), -9223372036854775807L, true);
        } else {
            k1(e, -9223372036854775807L, false);
        }
    }

    @Override // ti8
    public final void K(int i) {
        B1();
    }

    @Override // ti8
    public final void K0() {
        B1();
        long l = l() + this.m0;
        long duration = getDuration();
        if (duration != -9223372036854775807L) {
            l = Math.min(l, duration);
        }
        l1(Math.max(l, 0L));
    }

    @Override // ti8
    public final int L() {
        B1();
        if (m()) {
            return this.p0.b.c;
        }
        return -1;
    }

    @Override // ti8
    public final void L0() {
        B1();
        long l = l() + (-this.l0);
        long duration = getDuration();
        if (duration != -9223372036854775807L) {
            l = Math.min(l, duration);
        }
        l1(Math.max(l, 0L));
    }

    @Override // ti8
    public final void M(u8f u8fVar) {
        B1();
        md3 md3Var = this.i;
        md3Var.getClass();
        u8f G0 = G0();
        if (!u8fVar.equals(md3Var.f)) {
            md3Var.m(u8fVar);
        }
        if (G0.equals(u8fVar)) {
            return;
        }
        this.m.e(19, new ur3((Object) u8fVar, (byte) 12));
    }

    @Override // ti8
    public final xu6 M0() {
        B1();
        return this.Q;
    }

    @Override // ti8
    public final boolean N() {
        return true;
    }

    @Override // ti8
    public final void N0(List list) {
        B1();
        ArrayList U0 = U0(list);
        B1();
        p1(-1, -9223372036854775807L, U0, true);
    }

    @Override // ti8
    public final void O(int i) {
        P(i, i + 1);
    }

    @Override // ti8
    public final long O0() {
        B1();
        return this.l0;
    }

    @Override // ti8
    public final void P(int i, int i2) {
        B1();
        d7i.f(i >= 0 && i2 >= i);
        int size = this.p.size();
        int min = Math.min(i2, size);
        if (i >= size || i == min) {
            return;
        }
        ci8 i1 = i1(this.p0, i, min);
        z1(i1, 0, !i1.b.a.equals(this.p0.b.a), 4, X0(i1), -1, false);
    }

    @Override // ti8
    public final boolean P0() {
        dze y0 = y0();
        return !y0.p() && y0.m(l0(), this.a, 0L).a();
    }

    @Override // ti8
    public final void Q(SurfaceHolder surfaceHolder) {
        B1();
        if (surfaceHolder == null) {
            B1();
            j1();
            t1(null);
            g1(0, 0);
            return;
        }
        j1();
        this.W = true;
        this.V = surfaceHolder;
        surfaceHolder.addCallback(this.w);
        Surface surface = surfaceHolder.getSurface();
        if (surface == null || !surface.isValid()) {
            t1(null);
            g1(0, 0);
        } else {
            t1(surface);
            Rect surfaceFrame = surfaceHolder.getSurfaceFrame();
            g1(surfaceFrame.width(), surfaceFrame.height());
        }
    }

    public final void Q0(int i, List list) {
        B1();
        d7i.f(i >= 0);
        int min = Math.min(i, this.p.size());
        if (!this.p0.a.p()) {
            z1(R0(this.p0, min, list), 0, false, 5, -9223372036854775807L, -1, false);
            return;
        }
        boolean z = this.q0 == -1;
        B1();
        p1(-1, -9223372036854775807L, list, z);
    }

    @Override // ti8
    public final void R(float f) {
        B1();
        float i = ojf.i(f, 0.0f, 1.0f);
        float f2 = this.b0;
        if (f2 == i) {
            return;
        }
        if (i != 0.0f) {
            f2 = i;
        }
        this.c0 = f2;
        this.b0 = i;
        this.l.h.c(32, Float.valueOf(i)).b();
        this.m.e(22, new rc(i, (byte) 2));
    }

    public final ci8 R0(ci8 ci8Var, int i, List list) {
        dze dzeVar = ci8Var.a;
        this.J++;
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (true) {
            int size = list.size();
            ArrayList arrayList2 = this.p;
            if (i2 >= size) {
                this.O = this.O.b(i, arrayList.size());
                hj8 hj8Var = new hj8(arrayList2, this.O);
                ci8 e1 = e1(ci8Var, hj8Var, Z0(dzeVar, hj8Var, Y0(ci8Var), W0(ci8Var)));
                this.l.h.d(new r64(arrayList, this.O, -1, -9223372036854775807L), 18, i, 0).b();
                return e1;
            }
            o17 o17Var = new o17((ki0) list.get(i2), this.q);
            arrayList.add(o17Var);
            arrayList2.add(i2 + i, new i64(o17Var.b, o17Var.a));
            i2++;
        }
    }

    @Override // ti8
    public final void S() {
        if (y0().p() || m()) {
            B1();
            return;
        }
        boolean c1 = c1();
        if (P0() && !c0()) {
            if (c1) {
                m1();
                return;
            } else {
                B1();
                return;
            }
        }
        if (c1) {
            long l = l();
            B1();
            if (l <= this.n0) {
                m1();
                return;
            }
        }
        l1(0L);
    }

    public final xu6 S0() {
        dze y0 = y0();
        if (y0.p()) {
            return this.o0;
        }
        pu6 pu6Var = y0.m(l0(), this.a, 0L).b;
        vu6 a = this.o0.a();
        xu6 xu6Var = pu6Var.d;
        if (xu6Var != null) {
            xp5 xp5Var = xu6Var.L;
            byte[] bArr = xu6Var.k;
            CharSequence charSequence = xu6Var.a;
            if (charSequence != null) {
                a.a = charSequence;
            }
            CharSequence charSequence2 = xu6Var.b;
            if (charSequence2 != null) {
                a.b = charSequence2;
            }
            CharSequence charSequence3 = xu6Var.c;
            if (charSequence3 != null) {
                a.c = charSequence3;
            }
            CharSequence charSequence4 = xu6Var.d;
            if (charSequence4 != null) {
                a.d = charSequence4;
            }
            CharSequence charSequence5 = xu6Var.e;
            if (charSequence5 != null) {
                a.e = charSequence5;
            }
            CharSequence charSequence6 = xu6Var.f;
            if (charSequence6 != null) {
                a.f = charSequence6;
            }
            CharSequence charSequence7 = xu6Var.g;
            if (charSequence7 != null) {
                a.g = charSequence7;
            }
            Long l = xu6Var.h;
            if (l != null) {
                d7i.f(l.longValue() >= 0);
                a.h = l;
            }
            e49 e49Var = xu6Var.i;
            if (e49Var != null) {
                a.i = e49Var;
            }
            e49 e49Var2 = xu6Var.j;
            if (e49Var2 != null) {
                a.j = e49Var2;
            }
            Uri uri = xu6Var.n;
            if (uri != null || bArr != null) {
                a.n = uri;
                a.b(bArr, xu6Var.m);
                a.l = xu6Var.l;
            }
            Integer num = xu6Var.o;
            if (num != null) {
                a.o = num;
            }
            Integer num2 = xu6Var.p;
            if (num2 != null) {
                a.p = num2;
            }
            Integer num3 = xu6Var.q;
            if (num3 != null) {
                a.q = num3;
            }
            Boolean bool = xu6Var.r;
            if (bool != null) {
                a.r = bool;
            }
            Boolean bool2 = xu6Var.s;
            if (bool2 != null) {
                a.s = bool2;
            }
            Integer num4 = xu6Var.t;
            if (num4 != null) {
                a.t = num4;
            }
            Integer num5 = xu6Var.u;
            if (num5 != null) {
                a.t = num5;
            }
            Integer num6 = xu6Var.v;
            if (num6 != null) {
                a.u = num6;
            }
            Integer num7 = xu6Var.w;
            if (num7 != null) {
                a.v = num7;
            }
            Integer num8 = xu6Var.x;
            if (num8 != null) {
                a.w = num8;
            }
            Integer num9 = xu6Var.y;
            if (num9 != null) {
                a.x = num9;
            }
            Integer num10 = xu6Var.z;
            if (num10 != null) {
                a.y = num10;
            }
            CharSequence charSequence8 = xu6Var.A;
            if (charSequence8 != null) {
                a.z = charSequence8;
            }
            CharSequence charSequence9 = xu6Var.B;
            if (charSequence9 != null) {
                a.A = charSequence9;
            }
            CharSequence charSequence10 = xu6Var.C;
            if (charSequence10 != null) {
                a.B = charSequence10;
            }
            CharSequence charSequence11 = xu6Var.D;
            if (charSequence11 != null) {
                a.C = charSequence11;
            }
            Integer num11 = xu6Var.E;
            if (num11 != null) {
                a.D = num11;
            }
            Integer num12 = xu6Var.F;
            if (num12 != null) {
                a.E = num12;
            }
            CharSequence charSequence12 = xu6Var.G;
            if (charSequence12 != null) {
                a.F = charSequence12;
            }
            CharSequence charSequence13 = xu6Var.H;
            if (charSequence13 != null) {
                a.G = charSequence13;
            }
            CharSequence charSequence14 = xu6Var.I;
            if (charSequence14 != null) {
                a.H = charSequence14;
            }
            Integer num13 = xu6Var.J;
            if (num13 != null) {
                a.I = num13;
            }
            Bundle bundle = xu6Var.K;
            if (bundle != null) {
                a.J = bundle;
            }
            if (!xp5Var.isEmpty()) {
                a.K = xp5.q(xp5Var);
            }
        }
        return new xu6(a);
    }

    @Override // ti8
    public final void T(List list, int i, long j) {
        B1();
        ArrayList U0 = U0(list);
        B1();
        p1(i, j, U0, false);
    }

    public final void T0(TextureView textureView) {
        B1();
        if (textureView == null || textureView != this.X) {
            return;
        }
        B1();
        j1();
        t1(null);
        g1(0, 0);
    }

    @Override // ti8
    public final v54 U() {
        B1();
        return this.p0.f;
    }

    public final ArrayList U0(List list) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            arrayList.add(this.r.d((pu6) list.get(i)));
        }
        return arrayList;
    }

    @Override // ti8
    public final void V(boolean z) {
        B1();
        y1(1, z);
    }

    public final cj8 V0(bj8 bj8Var) {
        int Y0 = Y0(this.p0);
        dze dzeVar = this.p0.a;
        if (Y0 == -1) {
            Y0 = 0;
        }
        w64 w64Var = this.l;
        return new cj8(w64Var, bj8Var, dzeVar, Y0, w64Var.r);
    }

    @Override // ti8
    public final void W(int i) {
        k1(i, -9223372036854775807L, false);
    }

    public final long W0(ci8 ci8Var) {
        c17 c17Var = ci8Var.b;
        long j = ci8Var.c;
        dze dzeVar = ci8Var.a;
        if (!c17Var.c()) {
            return ojf.n0(X0(ci8Var));
        }
        Object obj = ci8Var.b.a;
        aze azeVar = this.o;
        dzeVar.g(obj, azeVar);
        if (j == -9223372036854775807L) {
            return ojf.n0(dzeVar.m(Y0(ci8Var), this.a, 0L).k);
        }
        return ojf.n0(j) + ojf.n0(azeVar.e);
    }

    @Override // ti8
    public final long X() {
        B1();
        return this.m0;
    }

    public final long X0(ci8 ci8Var) {
        if (ci8Var.a.p()) {
            return ojf.X(this.r0);
        }
        long l = ci8Var.p ? ci8Var.l() : ci8Var.s;
        if (ci8Var.b.c()) {
            return l;
        }
        dze dzeVar = ci8Var.a;
        Object obj = ci8Var.b.a;
        aze azeVar = this.o;
        dzeVar.g(obj, azeVar);
        return l + azeVar.e;
    }

    @Override // ti8
    public final long Y() {
        B1();
        return W0(this.p0);
    }

    public final int Y0(ci8 ci8Var) {
        return ci8Var.a.p() ? this.q0 : ci8Var.a.g(ci8Var.b.a, this.o).c;
    }

    @Override // ti8
    public final void Z(int i, List list) {
        B1();
        Q0(i, U0(list));
    }

    public final Pair Z0(dze dzeVar, hj8 hj8Var, int i, long j) {
        long j2 = -9223372036854775807L;
        int i2 = -1;
        if (dzeVar.p() || hj8Var.p()) {
            if (dzeVar.p() || !hj8Var.p()) {
                i2 = i;
                j2 = j;
            }
            return f1(hj8Var, i2, j2);
        }
        Pair i3 = dzeVar.i(this.a, this.o, i, ojf.X(j));
        Object obj = i3.first;
        if (hj8Var.b(obj) != -1) {
            return i3;
        }
        int T = w64.T(this.a, this.o, this.H, this.I, obj, dzeVar, hj8Var);
        if (T == -1) {
            return f1(hj8Var, -1, -9223372036854775807L);
        }
        cze czeVar = this.a;
        hj8Var.m(T, czeVar, 0L);
        return f1(hj8Var, T, ojf.n0(czeVar.k));
    }

    @Override // ti8
    public final void a() {
        B1();
        ci8 ci8Var = this.p0;
        if (ci8Var.e != 1) {
            return;
        }
        ci8 f = ci8Var.f(null);
        ci8 d1 = d1(f, f.a.p() ? 4 : 2);
        this.J++;
        this.l.h.a(29).b();
        z1(d1, 1, false, 5, -9223372036854775807L, -1, false);
    }

    @Override // ti8
    public final void a0() {
        B1();
        if (this.b0 == 0.0f) {
            float f = this.c0;
            if (f != 0.0f) {
                R(f);
            }
        }
    }

    @Override // ti8
    public final void b() {
        V(false);
    }

    @Override // ti8
    public final long b0() {
        B1();
        if (!m()) {
            return H0();
        }
        ci8 ci8Var = this.p0;
        return ci8Var.k.equals(ci8Var.b) ? ojf.n0(this.p0.q) : getDuration();
    }

    public final boolean b1() {
        int e;
        dze y0 = y0();
        if (y0.p()) {
            e = -1;
        } else {
            int l0 = l0();
            B1();
            int i = this.H;
            if (i == 1) {
                i = 0;
            }
            B1();
            e = y0.e(l0, i, this.I);
        }
        return e != -1;
    }

    @Override // ti8
    public final void c(float f) {
        e(new di8(f, g().b));
    }

    @Override // ti8
    public final boolean c0() {
        dze y0 = y0();
        return !y0.p() && y0.m(l0(), this.a, 0L).g;
    }

    public final boolean c1() {
        int k;
        dze y0 = y0();
        if (y0.p()) {
            k = -1;
        } else {
            int l0 = l0();
            B1();
            int i = this.H;
            if (i == 1) {
                i = 0;
            }
            B1();
            k = y0.k(l0, i, this.I);
        }
        return k != -1;
    }

    @Override // ti8
    public final boolean d() {
        B1();
        return this.p0.g;
    }

    @Override // ti8
    public final void d0() {
        int e;
        dze y0 = y0();
        if (y0.p()) {
            e = -1;
        } else {
            int l0 = l0();
            B1();
            int i = this.H;
            if (i == 1) {
                i = 0;
            }
            B1();
            e = y0.e(l0, i, this.I);
        }
        if (e == -1) {
            B1();
        } else if (e == l0()) {
            k1(l0(), -9223372036854775807L, true);
        } else {
            k1(e, -9223372036854775807L, false);
        }
    }

    @Override // ti8
    public final void e(di8 di8Var) {
        B1();
        if (this.p0.o.equals(di8Var)) {
            return;
        }
        ci8 g = this.p0.g(di8Var);
        this.J++;
        this.l.h.c(4, di8Var).b();
        z1(g, 0, false, 5, -9223372036854775807L, -1, false);
    }

    @Override // ti8
    public final void e0(int i) {
        B1();
    }

    public final ci8 e1(ci8 ci8Var, dze dzeVar, Pair pair) {
        m8f m8fVar;
        hm6 hm6Var;
        List list;
        d7i.f(dzeVar.p() || pair != null);
        dze dzeVar2 = ci8Var.a;
        long W0 = W0(ci8Var);
        ci8 j = ci8Var.j(dzeVar);
        if (dzeVar.p()) {
            c17 c17Var = ci8.u;
            long X = ojf.X(this.r0);
            m8f m8fVar2 = m8f.d;
            hm6 hm6Var2 = this.b;
            sn4 sn4Var = xp5.b;
            ci8 c = j.d(c17Var, X, X, X, 0L, m8fVar2, hm6Var2, da9.e).c(c17Var);
            c.q = c.s;
            return c;
        }
        Object obj = j.b.a;
        String str = ojf.a;
        boolean equals = obj.equals(pair.first);
        c17 c17Var2 = !equals ? new c17(pair.first) : j.b;
        long longValue = ((Long) pair.second).longValue();
        long X2 = ojf.X(W0);
        if (!dzeVar2.p()) {
            X2 -= dzeVar2.g(obj, this.o).e;
            if (equals && X2 - longValue == 1 && X2 == dzeVar2.g(obj, this.o).d) {
                X2--;
            }
        }
        if (!equals || longValue < X2) {
            c17 c17Var3 = c17Var2;
            d7i.q(!c17Var3.c());
            if (equals) {
                m8fVar = j.h;
                hm6Var = j.i;
                list = j.j;
            } else {
                m8fVar = m8f.d;
                hm6Var = this.b;
                sn4 sn4Var2 = xp5.b;
                list = da9.e;
            }
            ci8 c2 = j.d(c17Var3, longValue, longValue, longValue, 0L, m8fVar, hm6Var, list).c(c17Var3);
            c2.q = longValue;
            return c2;
        }
        if (longValue != X2) {
            c17 c17Var4 = c17Var2;
            d7i.q(!c17Var4.c());
            long max = Math.max(0L, j.r - (longValue - X2));
            long j2 = j.q;
            if (j.k.equals(j.b)) {
                j2 = longValue + max;
            }
            ci8 d = j.d(c17Var4, longValue, longValue, longValue, max, j.h, j.i, j.j);
            d.q = j2;
            return d;
        }
        int b = dzeVar.b(j.k.a);
        if (b != -1 && dzeVar.f(b, this.o, false).c == dzeVar.g(c17Var2.a, this.o).c) {
            return j;
        }
        dzeVar.g(c17Var2.a, this.o);
        boolean c3 = c17Var2.c();
        aze azeVar = this.o;
        long a = c3 ? azeVar.a(c17Var2.b, c17Var2.c) : azeVar.d;
        c17 c17Var5 = c17Var2;
        ci8 c4 = j.d(c17Var5, j.s, j.s, j.d, a - j.s, j.h, j.i, j.j).c(c17Var5);
        c4.q = a;
        return c4;
    }

    @Override // ti8
    public final void f(long j) {
        l1(j);
    }

    @Override // ti8
    public final w8f f0() {
        B1();
        return (w8f) this.p0.i.e;
    }

    public final Pair f1(dze dzeVar, int i, long j) {
        if (dzeVar.p()) {
            this.q0 = i;
            if (j == -9223372036854775807L) {
                j = 0;
            }
            this.r0 = j;
            return null;
        }
        if (i == -1 || i >= dzeVar.o()) {
            i = dzeVar.a(this.I);
            j = ojf.n0(dzeVar.m(i, this.a, 0L).k);
        }
        return dzeVar.i(this.a, this.o, i, ojf.X(j));
    }

    @Override // ti8
    public final di8 g() {
        B1();
        return this.p0.o;
    }

    @Override // ti8
    public final xu6 g0() {
        B1();
        return this.R;
    }

    public final void g1(int i, int i2) {
        bla blaVar = this.Z;
        if (i == blaVar.a && i2 == blaVar.b) {
            return;
        }
        this.Z = new bla(i, i2);
        ce2 ce2Var = this.s0;
        if (ce2Var != null) {
            ce2Var.execute(new nu((Object) this, i, i2, (byte) 6));
            return;
        }
        this.m.e(24, new cn0(i, i2, (byte) 1));
        n1(2, 14, new bla(i, i2));
    }

    @Override // ti8
    public final long getDuration() {
        B1();
        if (!m()) {
            return z();
        }
        ci8 ci8Var = this.p0;
        c17 c17Var = ci8Var.b;
        dze dzeVar = ci8Var.a;
        Object obj = c17Var.a;
        aze azeVar = this.o;
        dzeVar.g(obj, azeVar);
        return ojf.n0(azeVar.a(c17Var.b, c17Var.c));
    }

    @Override // ti8
    public final int h() {
        B1();
        return this.p0.e;
    }

    @Override // ti8
    public final t33 h0() {
        B1();
        return this.e0;
    }

    public final void h1() {
        boolean z;
        dog.f("ExoPlayerImpl", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.11.1] [" + ojf.a + "] [" + qu6.b() + "]");
        B1();
        this.y.k0();
        this.z.b(false);
        this.A.a(false);
        l64 l64Var = this.E;
        if (l64Var != null && Build.VERSION.SDK_INT >= 34) {
            l64Var.a();
        }
        mb0 mb0Var = this.D;
        ((reb) mb0Var.f).h();
        ((m64) mb0Var.a).p0((w40) mb0Var.b);
        w64 w64Var = this.l;
        if (w64Var.d0 || !w64Var.r.getThread().isAlive()) {
            z = true;
        } else {
            w64Var.d0 = true;
            fr2 fr2Var = new fr2(w64Var.I);
            w64Var.h.c(7, fr2Var).b();
            z = fr2Var.c(w64Var.N);
        }
        if (!z) {
            this.m.e(10, new cp3((byte) 21));
        }
        this.m.d();
        this.j.h();
        aa3 aa3Var = this.u;
        p93 p93Var = this.s;
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) aa3Var.c.a;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            bg0 bg0Var = (bg0) it.next();
            if (bg0Var.b == p93Var) {
                bg0Var.c = true;
                copyOnWriteArrayList.remove(bg0Var);
            }
        }
        ci8 ci8Var = this.p0;
        if (ci8Var.p) {
            ci8Var = ci8Var.a();
            this.p0 = ci8Var;
        }
        ci8 d1 = d1(ci8Var, 1);
        this.p0 = d1;
        ci8 c = d1.c(d1.b);
        this.p0 = c;
        c.q = c.s;
        this.p0.r = 0L;
        p93 p93Var2 = this.s;
        reb rebVar = p93Var2.n;
        rebVar.getClass();
        rebVar.f(new w82(p93Var2, (byte) 28));
        j1();
        Surface surface = this.U;
        if (surface != null) {
            surface.release();
            this.U = null;
        }
        this.e0 = t33.d;
        this.i0 = true;
        if (this.p0.a.p()) {
            return;
        }
        ci8 ci8Var2 = this.p0;
        boolean z2 = ci8Var2.a.b(ci8Var2.b.a) != -1;
        Locale locale = Locale.US;
        ci8 ci8Var3 = this.p0;
        d7i.p(String.format(locale, "periodUid %s not found in timeline %s with size %d", ci8Var3.b.a, ci8Var3.a.getClass().getName(), Integer.valueOf(this.p0.a.o())), z2);
    }

    @Override // ti8
    public final int i() {
        B1();
        return 0;
    }

    @Override // ti8
    public final void i0(h10 h10Var, boolean z) {
        B1();
        if (this.i0) {
            return;
        }
        boolean equals = Objects.equals(this.a0, h10Var);
        m96 m96Var = this.m;
        if (!equals) {
            this.a0 = h10Var;
            n1(1, 3, h10Var);
            m96Var.c(20, new ur3((Object) h10Var, (byte) 11));
        }
        this.l.h.d(this.a0, 31, z ? 1 : 0, 0).b();
        m96Var.b();
    }

    public final ci8 i1(ci8 ci8Var, int i, int i2) {
        ArrayList arrayList;
        int Y0 = Y0(ci8Var);
        long W0 = W0(ci8Var);
        dze dzeVar = ci8Var.a;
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
        jia jiaVar = this.O;
        int i4 = i2 - i;
        int[] iArr = jiaVar.b;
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
        this.O = new jia(iArr2, new Random(jiaVar.a.nextLong()));
        hj8 hj8Var = new hj8(arrayList, this.O);
        ci8 e1 = e1(ci8Var, hj8Var, Z0(dzeVar, hj8Var, Y0, W0));
        int i9 = e1.e;
        if (i9 != 1 && i9 != 4 && Y0 >= i && Y0 < i2) {
            if (w64.T(this.a, this.o, this.H, this.I, ci8Var.b.a, dzeVar, hj8Var) == -1) {
                e1 = d1(e1, 4);
            }
        }
        this.l.h.d(this.O, 20, i, i2).b();
        return e1;
    }

    @Override // ti8
    public final boolean j() {
        return h() == 3 && s() && v0() == 0;
    }

    @Override // ti8
    public final void j0(xu6 xu6Var) {
        B1();
        xu6Var.getClass();
        if (xu6Var.equals(this.R)) {
            return;
        }
        this.R = xu6Var;
        this.m.e(15, new c64(this, (byte) 3));
    }

    public final void j1() {
        TextureView textureView = this.X;
        g64 g64Var = this.w;
        if (textureView != null) {
            if (textureView.getSurfaceTextureListener() != g64Var) {
                dog.g("ExoPlayerImpl", "SurfaceTextureListener already unset or replaced.");
            } else {
                this.X.setSurfaceTextureListener(null);
            }
            this.X = null;
        }
        SurfaceHolder surfaceHolder = this.V;
        if (surfaceHolder != null) {
            surfaceHolder.removeCallback(g64Var);
            this.V = null;
        }
    }

    @Override // ti8
    public final void k() {
        V(true);
    }

    @Override // ti8
    public final int k0() {
        B1();
        if (m()) {
            return this.p0.b.b;
        }
        return -1;
    }

    public final void k1(int i, long j, boolean z) {
        B1();
        if (i != -1) {
            d7i.f(i >= 0);
            dze dzeVar = this.p0.a;
            if (dzeVar.p() || i < dzeVar.o()) {
                p93 p93Var = this.s;
                if (!p93Var.r) {
                    cl Q = p93Var.Q();
                    p93Var.r = true;
                    p93Var.V(Q, -1, new ql2(Q, (byte) 17));
                }
                this.J++;
                if (m()) {
                    dog.g("ExoPlayerImpl", "seekTo ignored because an ad is playing");
                    t64 t64Var = new t64(this.p0);
                    t64Var.a(1);
                    m64 m64Var = this.k.b;
                    m64Var.j.f(new yw3(m64Var, t64Var, (byte) 10));
                    return;
                }
                ci8 ci8Var = this.p0;
                int i2 = ci8Var.e;
                if (i2 == 3 || (i2 == 4 && !dzeVar.p())) {
                    ci8Var = this.p0.h(2);
                }
                int l0 = l0();
                ci8 e1 = e1(ci8Var, dzeVar, f1(dzeVar, i, j));
                this.l.h.c(3, new v64(dzeVar, i, ojf.X(j))).b();
                z1(e1, 0, true, 1, X0(e1), l0, z);
            }
        }
    }

    @Override // ti8
    public final long l() {
        B1();
        return ojf.n0(X0(this.p0));
    }

    @Override // ti8
    public final int l0() {
        B1();
        int Y0 = Y0(this.p0);
        if (Y0 == -1) {
            return 0;
        }
        return Y0;
    }

    public final void l1(long j) {
        k1(l0(), j, false);
    }

    @Override // ti8
    public final boolean m() {
        B1();
        return this.p0.b.c();
    }

    @Override // ti8
    public final boolean m0(int i) {
        B1();
        return this.P.a(i);
    }

    public final void m1() {
        int k;
        dze y0 = y0();
        if (y0.p()) {
            k = -1;
        } else {
            int l0 = l0();
            B1();
            int i = this.H;
            if (i == 1) {
                i = 0;
            }
            B1();
            k = y0.k(l0, i, this.I);
        }
        if (k == -1) {
            B1();
        } else if (k == l0()) {
            k1(l0(), -9223372036854775807L, true);
        } else {
            k1(k, -9223372036854775807L, false);
        }
    }

    @Override // ti8
    public final long n() {
        dze y0 = y0();
        if (y0.p()) {
            return -9223372036854775807L;
        }
        int l0 = l0();
        cze czeVar = this.a;
        if (y0.m(l0, czeVar, 0L).e == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return (ojf.G(czeVar.f) - czeVar.e) - Y();
    }

    @Override // ti8
    public final void n0(int i) {
        B1();
        if (this.H != i) {
            this.H = i;
            this.l.h.b(11, i, 0).b();
            zf zfVar = new zf(i, (byte) 4);
            m96 m96Var = this.m;
            m96Var.c(8, zfVar);
            x1();
            m96Var.b();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void n1(int i, int i2, Object obj) {
        for (ni0 ni0Var : this.g) {
            if (i == -1 || ni0Var.b == i) {
                cj8 V0 = V0(ni0Var);
                d7i.q(!V0.f);
                V0.c = i2;
                d7i.q(!V0.f);
                V0.d = obj;
                V0.b();
            }
        }
        for (ni0 ni0Var2 : this.h) {
            if (ni0Var2 != null && (i == -1 || ni0Var2.b == i)) {
                cj8 V02 = V0(ni0Var2);
                d7i.q(!V02.f);
                V02.c = i2;
                d7i.q(!V02.f);
                V02.d = obj;
                V02.b();
            }
        }
    }

    @Override // ti8
    public final long o() {
        B1();
        return ojf.n0(this.p0.r);
    }

    @Override // ti8
    public final void o0(boolean z) {
        B1();
    }

    public final void o1(ki0 ki0Var, boolean z) {
        B1();
        List singletonList = Collections.singletonList(ki0Var);
        B1();
        p1(-1, -9223372036854775807L, singletonList, z);
    }

    @Override // ti8
    public final void p(int i, long j) {
        k1(i, j, false);
    }

    @Override // ti8
    public final void p0(ri8 ri8Var) {
        B1();
        ri8Var.getClass();
        m96 m96Var = this.m;
        if (m96Var.j) {
            d7i.q(Thread.currentThread() == m96Var.b);
        }
        CopyOnWriteArraySet copyOnWriteArraySet = m96Var.e;
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            l96 l96Var = (l96) it.next();
            if (l96Var.a.equals(ri8Var)) {
                k96 k96Var = m96Var.d;
                l96Var.d = true;
                if (k96Var != null && l96Var.c) {
                    l96Var.c = false;
                    k96Var.h(l96Var.a, l96Var.b.p());
                }
                copyOnWriteArraySet.remove(l96Var);
            }
        }
    }

    public final void p1(int i, long j, List list, boolean z) {
        int i2;
        long j2;
        int Y0 = Y0(this.p0);
        long l = l();
        this.J++;
        ArrayList arrayList = this.p;
        arrayList.clear();
        ArrayList arrayList2 = new ArrayList();
        for (int i3 = 0; i3 < list.size(); i3++) {
            o17 o17Var = new o17((ki0) list.get(i3), this.q);
            arrayList2.add(o17Var);
            arrayList.add(i3, new i64(o17Var.b, o17Var.a));
        }
        this.O = this.O.a().b(0, arrayList2.size());
        hj8 hj8Var = new hj8(arrayList, this.O);
        boolean p = hj8Var.p();
        int i4 = hj8Var.g;
        if (!p && i >= i4) {
            throw new gj2();
        }
        if (z) {
            j2 = -9223372036854775807L;
            i2 = hj8Var.a(this.I);
        } else if (i == -1) {
            i2 = Y0;
            j2 = l;
        } else {
            i2 = i;
            j2 = j;
        }
        ci8 e1 = e1(this.p0, hj8Var, f1(hj8Var, i2, j2));
        int i5 = e1.e;
        if (i5 == 1) {
            i5 = 1;
        } else {
            if (!hj8Var.p()) {
                if (i2 != -1) {
                    if (i2 < i4) {
                        i5 = 2;
                    }
                }
            }
            i5 = 4;
        }
        ci8 d1 = d1(e1, i5);
        this.l.h.c(17, new r64(arrayList2, this.O, i2, ojf.X(j2))).b();
        z1(d1, 0, (this.p0.b.a.equals(d1.b.a) || this.p0.a.p()) ? false : true, 4, X0(d1), -1, false);
    }

    @Override // ti8
    public final pi8 q() {
        B1();
        return this.P;
    }

    @Override // ti8
    public final void q0(pu6 pu6Var) {
        N0(xp5.u(pu6Var));
    }

    public final void q1(ry9 ry9Var) {
        B1();
        if (ry9Var == null) {
            ry9Var = ry9.f;
        }
        if (this.N.equals(ry9Var)) {
            return;
        }
        this.N = ry9Var;
        this.l.h.c(5, ry9Var).b();
    }

    @Override // ti8
    public final void r(pu6 pu6Var, long j) {
        T(xp5.u(pu6Var), 0, j);
    }

    @Override // ti8
    public final void r0(List list, int i, int i2) {
        B1();
        d7i.f(i >= 0 && i2 >= i);
        ArrayList arrayList = this.p;
        int size = arrayList.size();
        if (i > size) {
            return;
        }
        int min = Math.min(i2, size);
        if (min - i == list.size()) {
            for (int i3 = i; i3 < min; i3++) {
                if (((i64) arrayList.get(i3)).b.k.a((pu6) list.get(i3 - i))) {
                }
            }
            this.J++;
            this.l.h.d(list, 27, i, min).b();
            for (int i4 = i; i4 < min; i4++) {
                i64 i64Var = (i64) arrayList.get(i4);
                dze dzeVar = i64Var.c;
                pu6 pu6Var = (pu6) list.get(i4 - i);
                i64Var.c = dzeVar instanceof tze ? new tze(((tze) dzeVar).e, pu6Var) : new tze(dzeVar, pu6Var);
            }
            z1(this.p0.j(new hj8(arrayList, this.O)), 0, false, 4, -9223372036854775807L, -1, false);
            return;
        }
        ArrayList U0 = U0(list);
        if (!this.p0.a.p()) {
            ci8 i1 = i1(R0(this.p0, min, U0), i, min);
            z1(i1, 0, !i1.b.a.equals(this.p0.b.a), 4, X0(i1), -1, false);
        } else {
            boolean z = this.q0 == -1;
            B1();
            p1(-1, -9223372036854775807L, U0, z);
        }
    }

    public final void r1(List list) {
        B1();
        try {
            SingleInputVideoGraph$Factory.class.getConstructor(rmf.class);
            n1(2, 13, list);
        } catch (ClassNotFoundException | NoSuchMethodException e) {
            cp3.e("Could not find required lib-effect dependencies.", e);
        }
    }

    @Override // ti8
    public final boolean s() {
        B1();
        return this.p0.l;
    }

    @Override // ti8
    public final void s0(int i, int i2) {
        if (i != i2) {
            t0(i, i + 1, i2);
        }
    }

    public final void s1(jmf jmfVar) {
        B1();
        cj8 V0 = V0(this.x);
        d7i.q(!V0.f);
        V0.c = (byte) 7;
        d7i.q(!V0.f);
        V0.d = jmfVar;
        V0.b();
    }

    @Override // ti8
    public final void stop() {
        B1();
        w1(null);
        sn4 sn4Var = xp5.b;
        this.e0 = new t33(this.p0.s, da9.e);
    }

    @Override // ti8
    public final void t() {
        P(0, ConnectionsManager.DEFAULT_DATACENTER_ID);
    }

    @Override // ti8
    public final void t0(int i, int i2, int i3) {
        B1();
        d7i.f(i >= 0 && i <= i2 && i3 >= 0);
        ArrayList arrayList = this.p;
        int size = arrayList.size();
        int min = Math.min(i2, size);
        int min2 = Math.min(i3, size - (min - i));
        if (i >= size || i == min || i == min2) {
            return;
        }
        dze y0 = y0();
        this.J++;
        ojf.W(i, min, min2, arrayList);
        jia jiaVar = this.O;
        jiaVar.getClass();
        this.O = jiaVar;
        hj8 hj8Var = new hj8(arrayList, this.O);
        ci8 ci8Var = this.p0;
        ci8 e1 = e1(ci8Var, hj8Var, Z0(y0, hj8Var, Y0(ci8Var), W0(this.p0)));
        jia jiaVar2 = this.O;
        w64 w64Var = this.l;
        w64Var.getClass();
        w64Var.h.c(19, new s64(i, min, min2, jiaVar2)).b();
        z1(e1, 0, false, 5, -9223372036854775807L, -1, false);
    }

    public final void t1(Surface surface) {
        Surface surface2 = this.T;
        boolean z = true;
        boolean z2 = (surface2 == null || surface2 == surface) ? false : true;
        long j = z2 ? this.B : -9223372036854775807L;
        w64 w64Var = this.l;
        if (!w64Var.d0 && w64Var.r.getThread().isAlive()) {
            fr2 fr2Var = new fr2(w64Var.I);
            w64Var.h.c(30, new Pair(surface, fr2Var)).b();
            if (j != -9223372036854775807L) {
                z = fr2Var.c(j);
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
        w1(new v54(2, new x64(3), 1003));
    }

    @Override // ti8
    public final pu6 u() {
        dze y0 = y0();
        if (y0.p()) {
            return null;
        }
        return y0.m(l0(), this.a, 0L).b;
    }

    @Override // ti8
    public final boolean u0() {
        dze y0 = y0();
        return !y0.p() && y0.m(l0(), this.a, 0L).h;
    }

    public final void u1(Surface surface) {
        B1();
        j1();
        t1(surface);
        int i = surface == null ? 0 : -1;
        g1(i, i);
    }

    @Override // ti8
    public final void v(boolean z) {
        B1();
        if (this.I != z) {
            this.I = z;
            this.l.h.b(12, z ? 1 : 0, 0).b();
            d64 d64Var = new d64((byte) 0, z);
            m96 m96Var = this.m;
            m96Var.c(9, d64Var);
            x1();
            m96Var.b();
        }
    }

    @Override // ti8
    public final int v0() {
        B1();
        return this.p0.n;
    }

    public final void v1(TextureView textureView) {
        B1();
        if (textureView == null) {
            B1();
            j1();
            t1(null);
            g1(0, 0);
            return;
        }
        j1();
        this.X = textureView;
        if (textureView.getSurfaceTextureListener() != null) {
            dog.g("ExoPlayerImpl", "Replacing existing SurfaceTextureListener.");
        }
        textureView.setSurfaceTextureListener(this.w);
        SurfaceTexture surfaceTexture = textureView.isAvailable() ? textureView.getSurfaceTexture() : null;
        if (surfaceTexture == null) {
            t1(null);
            g1(0, 0);
        } else {
            Surface surface = new Surface(surfaceTexture);
            t1(surface);
            this.U = surface;
            g1(textureView.getWidth(), textureView.getHeight());
        }
    }

    @Override // ti8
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
        return ojf.j(ojf.b0(b0, duration), 0, 100);
    }

    @Override // ti8
    public final void w0(List list) {
        Z(ConnectionsManager.DEFAULT_DATACENTER_ID, list);
    }

    public final void w1(v54 v54Var) {
        ci8 ci8Var = this.p0;
        ci8 c = ci8Var.c(ci8Var.b);
        c.q = c.s;
        c.r = 0L;
        ci8 d1 = d1(c, 1);
        if (v54Var != null) {
            d1 = d1.f(v54Var);
        }
        this.J++;
        this.l.h.a(6).b();
        z1(d1, 0, false, 5, -9223372036854775807L, -1, false);
    }

    @Override // ti8
    public final long x() {
        B1();
        return this.n0;
    }

    @Override // ti8
    public final int x0() {
        B1();
        return this.H;
    }

    public final void x1() {
        pi8 pi8Var = this.P;
        String str = ojf.a;
        m64 m64Var = this.f;
        boolean m = m64Var.m();
        boolean c0 = m64Var.c0();
        boolean c1 = m64Var.c1();
        boolean b1 = m64Var.b1();
        boolean P0 = m64Var.P0();
        boolean u0 = m64Var.u0();
        boolean p = m64Var.y0().p();
        oi8 oi8Var = new oi8();
        oi8Var.a.e(this.c.a);
        boolean z = !m;
        oi8Var.a(4, z);
        boolean z2 = false;
        oi8Var.a(5, c0 && !m);
        oi8Var.a(6, c1 && !m);
        oi8Var.a(7, !p && (c1 || !P0 || c0) && !m);
        oi8Var.a(8, b1 && !m);
        oi8Var.a(9, !p && (b1 || (P0 && u0)) && !m);
        oi8Var.a(10, z);
        oi8Var.a(11, c0 && !m);
        if (c0 && !m) {
            z2 = true;
        }
        oi8Var.a(12, z2);
        pi8 b = oi8Var.b();
        this.P = b;
        if (b.equals(pi8Var)) {
            return;
        }
        this.m.c(13, new c64(this, (byte) 2));
    }

    @Override // ti8
    public final void y(ri8 ri8Var) {
        ri8Var.getClass();
        this.m.a(ri8Var);
    }

    @Override // ti8
    public final dze y0() {
        B1();
        return this.p0.a;
    }

    public final void y1(int i, boolean z) {
        ci8 ci8Var = this.p0;
        int i2 = ci8Var.n;
        int i3 = (i2 != 1 || z) ? 0 : 1;
        if (ci8Var.l == z && i2 == i3 && ci8Var.m == i) {
            return;
        }
        this.J++;
        if (ci8Var.p) {
            ci8Var = ci8Var.a();
        }
        ci8 e = ci8Var.e(i, i3, z);
        this.l.h.b(1, z ? 1 : 0, (i3 << 4) | i).b();
        z1(e, 0, false, 5, -9223372036854775807L, -1, false);
    }

    @Override // ti8
    public final long z() {
        dze y0 = y0();
        if (y0.p()) {
            return -9223372036854775807L;
        }
        return ojf.n0(y0.m(l0(), this.a, 0L).l);
    }

    @Override // ti8
    public final boolean z0() {
        B1();
        return false;
    }

    public final void z1(final ci8 ci8Var, int i, boolean z, int i2, long j, int i3, boolean z2) {
        int i4;
        Pair pair;
        int i5;
        pu6 pu6Var;
        int i6;
        boolean z3;
        boolean z4;
        int i7;
        int i8;
        Object obj;
        pu6 pu6Var2;
        Object obj2;
        long j2;
        long j3;
        long j4;
        long a1;
        Object obj3;
        pu6 pu6Var3;
        Object obj4;
        ci8 ci8Var2 = this.p0;
        this.p0 = ci8Var;
        if (!ci8Var.a.p()) {
            d7i.p(String.format(Locale.US, "periodUid %s not found in timeline %s with size %d", ci8Var.b.a, ci8Var.a.getClass().getName(), Integer.valueOf(ci8Var.a.o())), ci8Var.a.b(ci8Var.b.a) != -1);
        }
        boolean equals = ci8Var2.a.equals(ci8Var.a);
        cze czeVar = this.a;
        aze azeVar = this.o;
        dze dzeVar = ci8Var2.a;
        c17 c17Var = ci8Var2.b;
        dze dzeVar2 = ci8Var.a;
        c17 c17Var2 = ci8Var.b;
        if (dzeVar2.p() && dzeVar.p()) {
            pair = new Pair(Boolean.FALSE, -1);
            i4 = 0;
        } else {
            i4 = 0;
            if (dzeVar2.p() != dzeVar.p()) {
                pair = new Pair(Boolean.TRUE, 3);
            } else if (dzeVar.m(dzeVar.g(c17Var.a, azeVar).c, czeVar, 0L).a.equals(dzeVar2.m(dzeVar2.g(c17Var2.a, azeVar).c, czeVar, 0L).a)) {
                pair = (z && i2 == 0 && c17Var.d < c17Var2.d) ? new Pair(Boolean.TRUE, 0) : (z && i2 == 1 && z2) ? new Pair(Boolean.TRUE, 2) : new Pair(Boolean.FALSE, -1);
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
                    fce.a();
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
            pu6Var = !ci8Var.a.p() ? ci8Var.a.m(ci8Var.a.g(ci8Var.b.a, this.o).c, this.a, 0L).b : null;
            this.o0 = xu6.M;
        } else {
            pu6Var = null;
        }
        if (booleanValue || !ci8Var2.j.equals(ci8Var.j)) {
            vu6 a = this.o0.a();
            List list = ci8Var.j;
            for (int i9 = i4; i9 < list.size(); i9++) {
                tg7 tg7Var = (tg7) list.get(i9);
                int i10 = i4;
                while (true) {
                    rg7[] rg7VarArr = tg7Var.a;
                    if (i10 < rg7VarArr.length) {
                        rg7VarArr[i10].b(a);
                        i10++;
                    }
                }
            }
            this.o0 = new xu6(a);
        }
        xu6 S0 = S0();
        boolean equals2 = S0.equals(this.Q);
        this.Q = S0;
        int i11 = ci8Var2.l != ci8Var.l ? 1 : i4;
        int i12 = ci8Var2.e != ci8Var.e ? 1 : i4;
        if (i12 != 0 || i11 != 0) {
            A1();
        }
        int i13 = ci8Var2.g != ci8Var.g ? 1 : i4;
        if (!equals) {
            this.m.c(i4, new s51(ci8Var, i));
        }
        if (z) {
            aze azeVar2 = new aze();
            if (ci8Var2.a.p()) {
                i6 = i11;
                z3 = equals2;
                z4 = booleanValue;
                i7 = i3;
                i8 = i7;
                obj = null;
                pu6Var2 = null;
                obj2 = null;
            } else {
                Object obj5 = ci8Var2.b.a;
                ci8Var2.a.g(obj5, azeVar2);
                int i14 = azeVar2.c;
                int b = ci8Var2.a.b(obj5);
                i6 = i11;
                z3 = equals2;
                z4 = booleanValue;
                obj = ci8Var2.a.m(i14, this.a, 0L).a;
                pu6Var2 = this.a.b;
                obj2 = obj5;
                i7 = i14;
                i8 = b;
            }
            c17 c17Var3 = ci8Var2.b;
            if (i2 == 0) {
                boolean c = c17Var3.c();
                c17 c17Var4 = ci8Var2.b;
                if (c) {
                    j4 = azeVar2.a(c17Var4.b, c17Var4.c);
                    a1 = a1(ci8Var2);
                } else if (c17Var4.e != -1) {
                    j4 = a1(this.p0);
                    a1 = j4;
                } else {
                    j2 = azeVar2.e;
                    j3 = azeVar2.d;
                    j4 = j2 + j3;
                    a1 = j4;
                }
            } else if (c17Var3.c()) {
                j4 = ci8Var2.s;
                a1 = a1(ci8Var2);
            } else {
                j2 = azeVar2.e;
                j3 = ci8Var2.s;
                j4 = j2 + j3;
                a1 = j4;
            }
            long n0 = ojf.n0(j4);
            long n02 = ojf.n0(a1);
            c17 c17Var5 = ci8Var2.b;
            si8 si8Var = new si8(obj, i7, pu6Var2, obj2, i8, n0, n02, c17Var5.b, c17Var5.c);
            cze czeVar2 = this.a;
            int l0 = l0();
            int A = A();
            if (this.p0.a.p()) {
                obj3 = null;
                pu6Var3 = null;
                obj4 = null;
            } else {
                ci8 ci8Var3 = this.p0;
                Object obj6 = ci8Var3.b.a;
                ci8Var3.a.g(obj6, this.o);
                A = this.p0.a.b(obj6);
                Object obj7 = this.p0.a.m(l0, czeVar2, 0L).a;
                pu6Var3 = czeVar2.b;
                obj4 = obj6;
                obj3 = obj7;
            }
            int i15 = A;
            long n03 = ojf.n0(j);
            long n04 = this.p0.b.c() ? ojf.n0(a1(this.p0)) : n03;
            c17 c17Var6 = this.p0.b;
            this.m.c(11, new e64(i2, si8Var, new si8(obj3, l0, pu6Var3, obj4, i15, n03, n04, c17Var6.b, c17Var6.c)));
        } else {
            i6 = i11;
            z3 = equals2;
            z4 = booleanValue;
        }
        final byte b2 = 8;
        if (z4) {
            this.m.c(1, new ri(pu6Var, intValue, b2));
        }
        final byte b3 = 7;
        byte b4 = 10;
        if (ci8Var2.f != ci8Var.f) {
            this.m.c(10, new j96() { // from class: b64
                @Override // j96
                public final void invoke(Object obj8) {
                    byte b5 = b3;
                    ci8 ci8Var4 = ci8Var;
                    ri8 ri8Var = (ri8) obj8;
                    switch (b5) {
                        case 0:
                            ri8Var.l(ci8Var4.g);
                            ri8Var.p(ci8Var4.g);
                            break;
                        case 1:
                            ri8Var.I(ci8Var4.e, ci8Var4.l);
                            break;
                        case 2:
                            ri8Var.t(ci8Var4.e);
                            break;
                        case 3:
                            ri8Var.q(ci8Var4.m, ci8Var4.l);
                            break;
                        case 4:
                            ri8Var.i(ci8Var4.n);
                            break;
                        case 5:
                            ri8Var.P(ci8Var4.m());
                            break;
                        case 6:
                            ri8Var.K(ci8Var4.o);
                            break;
                        case 7:
                            ri8Var.E(ci8Var4.f);
                            break;
                        case 8:
                            ri8Var.F(ci8Var4.f);
                            break;
                        default:
                            ri8Var.z((w8f) ci8Var4.i.e);
                            break;
                    }
                }
            });
            if (ci8Var.f != null) {
                this.m.c(10, new j96() { // from class: b64
                    @Override // j96
                    public final void invoke(Object obj8) {
                        byte b5 = b2;
                        ci8 ci8Var4 = ci8Var;
                        ri8 ri8Var = (ri8) obj8;
                        switch (b5) {
                            case 0:
                                ri8Var.l(ci8Var4.g);
                                ri8Var.p(ci8Var4.g);
                                break;
                            case 1:
                                ri8Var.I(ci8Var4.e, ci8Var4.l);
                                break;
                            case 2:
                                ri8Var.t(ci8Var4.e);
                                break;
                            case 3:
                                ri8Var.q(ci8Var4.m, ci8Var4.l);
                                break;
                            case 4:
                                ri8Var.i(ci8Var4.n);
                                break;
                            case 5:
                                ri8Var.P(ci8Var4.m());
                                break;
                            case 6:
                                ri8Var.K(ci8Var4.o);
                                break;
                            case 7:
                                ri8Var.E(ci8Var4.f);
                                break;
                            case 8:
                                ri8Var.F(ci8Var4.f);
                                break;
                            default:
                                ri8Var.z((w8f) ci8Var4.i.e);
                                break;
                        }
                    }
                });
            }
        }
        hm6 hm6Var = ci8Var2.i;
        hm6 hm6Var2 = ci8Var.i;
        if (hm6Var != hm6Var2) {
            md3 md3Var = this.i;
            jv4 jv4Var = (jv4) hm6Var2.f;
            md3Var.getClass();
            md3Var.c = jv4Var;
            final byte b5 = 9;
            this.m.c(2, new j96() { // from class: b64
                @Override // j96
                public final void invoke(Object obj8) {
                    byte b52 = b5;
                    ci8 ci8Var4 = ci8Var;
                    ri8 ri8Var = (ri8) obj8;
                    switch (b52) {
                        case 0:
                            ri8Var.l(ci8Var4.g);
                            ri8Var.p(ci8Var4.g);
                            break;
                        case 1:
                            ri8Var.I(ci8Var4.e, ci8Var4.l);
                            break;
                        case 2:
                            ri8Var.t(ci8Var4.e);
                            break;
                        case 3:
                            ri8Var.q(ci8Var4.m, ci8Var4.l);
                            break;
                        case 4:
                            ri8Var.i(ci8Var4.n);
                            break;
                        case 5:
                            ri8Var.P(ci8Var4.m());
                            break;
                        case 6:
                            ri8Var.K(ci8Var4.o);
                            break;
                        case 7:
                            ri8Var.E(ci8Var4.f);
                            break;
                        case 8:
                            ri8Var.F(ci8Var4.f);
                            break;
                        default:
                            ri8Var.z((w8f) ci8Var4.i.e);
                            break;
                    }
                }
            });
        }
        if (!z3) {
            this.m.c(14, new ur3(this.Q, b4));
        }
        if (i13 != 0) {
            final byte b6 = 0;
            this.m.c(3, new j96() { // from class: b64
                @Override // j96
                public final void invoke(Object obj8) {
                    byte b52 = b6;
                    ci8 ci8Var4 = ci8Var;
                    ri8 ri8Var = (ri8) obj8;
                    switch (b52) {
                        case 0:
                            ri8Var.l(ci8Var4.g);
                            ri8Var.p(ci8Var4.g);
                            break;
                        case 1:
                            ri8Var.I(ci8Var4.e, ci8Var4.l);
                            break;
                        case 2:
                            ri8Var.t(ci8Var4.e);
                            break;
                        case 3:
                            ri8Var.q(ci8Var4.m, ci8Var4.l);
                            break;
                        case 4:
                            ri8Var.i(ci8Var4.n);
                            break;
                        case 5:
                            ri8Var.P(ci8Var4.m());
                            break;
                        case 6:
                            ri8Var.K(ci8Var4.o);
                            break;
                        case 7:
                            ri8Var.E(ci8Var4.f);
                            break;
                        case 8:
                            ri8Var.F(ci8Var4.f);
                            break;
                        default:
                            ri8Var.z((w8f) ci8Var4.i.e);
                            break;
                    }
                }
            });
        }
        if (i12 != 0 || i6 != 0) {
            final byte b7 = 1;
            this.m.c(-1, new j96() { // from class: b64
                @Override // j96
                public final void invoke(Object obj8) {
                    byte b52 = b7;
                    ci8 ci8Var4 = ci8Var;
                    ri8 ri8Var = (ri8) obj8;
                    switch (b52) {
                        case 0:
                            ri8Var.l(ci8Var4.g);
                            ri8Var.p(ci8Var4.g);
                            break;
                        case 1:
                            ri8Var.I(ci8Var4.e, ci8Var4.l);
                            break;
                        case 2:
                            ri8Var.t(ci8Var4.e);
                            break;
                        case 3:
                            ri8Var.q(ci8Var4.m, ci8Var4.l);
                            break;
                        case 4:
                            ri8Var.i(ci8Var4.n);
                            break;
                        case 5:
                            ri8Var.P(ci8Var4.m());
                            break;
                        case 6:
                            ri8Var.K(ci8Var4.o);
                            break;
                        case 7:
                            ri8Var.E(ci8Var4.f);
                            break;
                        case 8:
                            ri8Var.F(ci8Var4.f);
                            break;
                        default:
                            ri8Var.z((w8f) ci8Var4.i.e);
                            break;
                    }
                }
            });
        }
        final byte b8 = 4;
        if (i12 != 0) {
            final byte b9 = 2;
            this.m.c(4, new j96() { // from class: b64
                @Override // j96
                public final void invoke(Object obj8) {
                    byte b52 = b9;
                    ci8 ci8Var4 = ci8Var;
                    ri8 ri8Var = (ri8) obj8;
                    switch (b52) {
                        case 0:
                            ri8Var.l(ci8Var4.g);
                            ri8Var.p(ci8Var4.g);
                            break;
                        case 1:
                            ri8Var.I(ci8Var4.e, ci8Var4.l);
                            break;
                        case 2:
                            ri8Var.t(ci8Var4.e);
                            break;
                        case 3:
                            ri8Var.q(ci8Var4.m, ci8Var4.l);
                            break;
                        case 4:
                            ri8Var.i(ci8Var4.n);
                            break;
                        case 5:
                            ri8Var.P(ci8Var4.m());
                            break;
                        case 6:
                            ri8Var.K(ci8Var4.o);
                            break;
                        case 7:
                            ri8Var.E(ci8Var4.f);
                            break;
                        case 8:
                            ri8Var.F(ci8Var4.f);
                            break;
                        default:
                            ri8Var.z((w8f) ci8Var4.i.e);
                            break;
                    }
                }
            });
        }
        final byte b10 = 5;
        if (i6 != 0 || ci8Var2.m != ci8Var.m) {
            final byte b11 = 3;
            this.m.c(5, new j96() { // from class: b64
                @Override // j96
                public final void invoke(Object obj8) {
                    byte b52 = b11;
                    ci8 ci8Var4 = ci8Var;
                    ri8 ri8Var = (ri8) obj8;
                    switch (b52) {
                        case 0:
                            ri8Var.l(ci8Var4.g);
                            ri8Var.p(ci8Var4.g);
                            break;
                        case 1:
                            ri8Var.I(ci8Var4.e, ci8Var4.l);
                            break;
                        case 2:
                            ri8Var.t(ci8Var4.e);
                            break;
                        case 3:
                            ri8Var.q(ci8Var4.m, ci8Var4.l);
                            break;
                        case 4:
                            ri8Var.i(ci8Var4.n);
                            break;
                        case 5:
                            ri8Var.P(ci8Var4.m());
                            break;
                        case 6:
                            ri8Var.K(ci8Var4.o);
                            break;
                        case 7:
                            ri8Var.E(ci8Var4.f);
                            break;
                        case 8:
                            ri8Var.F(ci8Var4.f);
                            break;
                        default:
                            ri8Var.z((w8f) ci8Var4.i.e);
                            break;
                    }
                }
            });
        }
        final byte b12 = 6;
        if (ci8Var2.n != ci8Var.n) {
            this.m.c(6, new j96() { // from class: b64
                @Override // j96
                public final void invoke(Object obj8) {
                    byte b52 = b8;
                    ci8 ci8Var4 = ci8Var;
                    ri8 ri8Var = (ri8) obj8;
                    switch (b52) {
                        case 0:
                            ri8Var.l(ci8Var4.g);
                            ri8Var.p(ci8Var4.g);
                            break;
                        case 1:
                            ri8Var.I(ci8Var4.e, ci8Var4.l);
                            break;
                        case 2:
                            ri8Var.t(ci8Var4.e);
                            break;
                        case 3:
                            ri8Var.q(ci8Var4.m, ci8Var4.l);
                            break;
                        case 4:
                            ri8Var.i(ci8Var4.n);
                            break;
                        case 5:
                            ri8Var.P(ci8Var4.m());
                            break;
                        case 6:
                            ri8Var.K(ci8Var4.o);
                            break;
                        case 7:
                            ri8Var.E(ci8Var4.f);
                            break;
                        case 8:
                            ri8Var.F(ci8Var4.f);
                            break;
                        default:
                            ri8Var.z((w8f) ci8Var4.i.e);
                            break;
                    }
                }
            });
        }
        if (ci8Var2.m() != ci8Var.m()) {
            this.m.c(7, new j96() { // from class: b64
                @Override // j96
                public final void invoke(Object obj8) {
                    byte b52 = b10;
                    ci8 ci8Var4 = ci8Var;
                    ri8 ri8Var = (ri8) obj8;
                    switch (b52) {
                        case 0:
                            ri8Var.l(ci8Var4.g);
                            ri8Var.p(ci8Var4.g);
                            break;
                        case 1:
                            ri8Var.I(ci8Var4.e, ci8Var4.l);
                            break;
                        case 2:
                            ri8Var.t(ci8Var4.e);
                            break;
                        case 3:
                            ri8Var.q(ci8Var4.m, ci8Var4.l);
                            break;
                        case 4:
                            ri8Var.i(ci8Var4.n);
                            break;
                        case 5:
                            ri8Var.P(ci8Var4.m());
                            break;
                        case 6:
                            ri8Var.K(ci8Var4.o);
                            break;
                        case 7:
                            ri8Var.E(ci8Var4.f);
                            break;
                        case 8:
                            ri8Var.F(ci8Var4.f);
                            break;
                        default:
                            ri8Var.z((w8f) ci8Var4.i.e);
                            break;
                    }
                }
            });
        }
        if (!ci8Var2.o.equals(ci8Var.o)) {
            this.m.c(12, new j96() { // from class: b64
                @Override // j96
                public final void invoke(Object obj8) {
                    byte b52 = b12;
                    ci8 ci8Var4 = ci8Var;
                    ri8 ri8Var = (ri8) obj8;
                    switch (b52) {
                        case 0:
                            ri8Var.l(ci8Var4.g);
                            ri8Var.p(ci8Var4.g);
                            break;
                        case 1:
                            ri8Var.I(ci8Var4.e, ci8Var4.l);
                            break;
                        case 2:
                            ri8Var.t(ci8Var4.e);
                            break;
                        case 3:
                            ri8Var.q(ci8Var4.m, ci8Var4.l);
                            break;
                        case 4:
                            ri8Var.i(ci8Var4.n);
                            break;
                        case 5:
                            ri8Var.P(ci8Var4.m());
                            break;
                        case 6:
                            ri8Var.K(ci8Var4.o);
                            break;
                        case 7:
                            ri8Var.E(ci8Var4.f);
                            break;
                        case 8:
                            ri8Var.F(ci8Var4.f);
                            break;
                        default:
                            ri8Var.z((w8f) ci8Var4.i.e);
                            break;
                    }
                }
            });
        }
        x1();
        this.m.b();
        if (ci8Var2.p != ci8Var.p) {
            Iterator it = this.n.iterator();
            while (it.hasNext()) {
                ((g64) it.next()).a.A1();
            }
        }
    }
}
