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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class sd4 implements zv8 {
    public final n16 A;
    public final short B;
    public final s35 C;
    public final ic0 D;
    public final rd4 E;
    public final rl2 F;
    public final rl2 G;
    public int H;
    public boolean I;
    public int J;
    public byte K;
    public boolean L;
    public final cca M;
    public cga N;
    public d2b O;
    public vv8 P;
    public f67 Q;
    public f67 R;
    public bx4 S;
    public Surface T;
    public Surface U;
    public SurfaceHolder V;
    public boolean W;
    public TextureView X;
    public final boolean Y;
    public x4b Z;
    public final mud a;
    public c20 a0;
    public final s4e b;
    public float b0;
    public final vv8 c;
    public float c0;
    public final ew2 d;
    public boolean d0;
    public final Context e;
    public f93 e0;
    public final sd4 f;
    public final boolean f0;
    public final nj0[] g;
    public boolean g0;
    public final nj0[] h;
    public final int h0;
    public final aj3 i;
    public boolean i0;
    public final tzb j;
    public final dl3 j0;
    public final id4 k;
    public cle k0;
    public final ce4 l;
    public final short l0;
    public final cl6 m;
    public final short m0;
    public final CopyOnWriteArraySet n;
    public final short n0;
    public final kud o;
    public f67 o0;
    public final ArrayList p;
    public iv8 p0;
    public final boolean q;
    public int q0;
    public final ic7 r;
    public long r0;
    public final ef3 s;
    public ti2 s0;
    public final Looper t;
    public final ArrayList t0;
    public final pf3 u;
    public final rzb v;
    public final md4 w;
    public final nd4 x;
    public final lq4 y;
    public final vte z;

    static {
        y57.a("media3.exoplayer");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [int, short] */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, sd4] */
    /* JADX WARN: Type inference failed for: r1v13, types: [sd4] */
    /* JADX WARN: Type inference failed for: r3v12, types: [int, short] */
    /* JADX WARN: Type inference failed for: r3v15, types: [int, short] */
    /* JADX WARN: Type inference failed for: r3v9, types: [int, short] */
    public sd4(cd4 cd4Var) {
        int i;
        sd4 sd4Var;
        byte b = 0;
        sd4 obj = new Object();
        obj.a = new mud();
        obj.t0 = new ArrayList();
        obj.d = new ew2();
        try {
            flf.f("ExoPlayerImpl", "Init " + Integer.toHexString(System.identityHashCode(obj)) + " [AndroidXMedia3/1.11.1] [" + ufe.a + "]");
            Context context = cd4Var.a;
            obj.e = context.getApplicationContext();
            i61 i61Var = cd4Var.h;
            rzb rzbVar = cd4Var.b;
            i61Var.getClass();
            obj.s = new ef3(rzbVar);
            obj.h0 = cd4Var.j;
            obj.a0 = cd4Var.k;
            obj.Y = cd4Var.l;
            obj.d0 = false;
            obj.B = cd4Var.u;
            md4 md4Var = new md4(obj);
            obj.w = md4Var;
            obj.x = new nd4();
            Handler handler = new Handler(cd4Var.i);
            dr9 dr9Var = (dr9) cd4Var.c.get();
            nj0[] b2 = dr9Var.b(handler, md4Var, md4Var, md4Var, md4Var);
            obj.g = b2;
            v2h.q(b2.length > 0);
            obj.h = new nj0[b2.length];
            int i2 = 0;
            while (true) {
                nj0[] nj0VarArr = obj.h;
                if (i2 >= nj0VarArr.length) {
                    break;
                }
                dr9Var.a(obj.g[i2]);
                nj0VarArr[i2] = null;
                i2++;
            }
            aj3 aj3Var = (aj3) cd4Var.e.get();
            obj.i = aj3Var;
            obj.r = (ic7) cd4Var.d.get();
            pf3 d = pf3.d(cd4Var.g.b);
            obj.u = d;
            obj.q = cd4Var.m;
            obj.N = cd4Var.n;
            obj.l0 = cd4Var.p;
            obj.m0 = cd4Var.q;
            obj.n0 = cd4Var.r;
            obj.M = cd4Var.o;
            Looper looper = cd4Var.i;
            obj.t = looper;
            rzb rzbVar2 = cd4Var.b;
            obj.v = rzbVar2;
            obj.f = obj;
            obj.m = new cl6(new CopyOnWriteArraySet(), looper, looper.getThread(), rzbVar2, new av3(obj, (byte) 23), true);
            CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
            obj.n = copyOnWriteArraySet;
            obj.p = new ArrayList();
            obj.O = new d2b();
            nj0[] nj0VarArr2 = obj.g;
            s4e s4eVar = new s4e(new br9[nj0VarArr2.length], new fe4[nj0VarArr2.length], u4e.b, null);
            obj.b = s4eVar;
            obj.o = new kud();
            uv8 uv8Var = new uv8();
            uv8Var.a.d(1, 2, 3, 13, 14, 15, 16, 17, 18, 19, 31, 20, 30, 21, 35, 22, 24, 27, 28, 32);
            aj3Var.getClass();
            uv8Var.a(29, true);
            vv8 b3 = uv8Var.b();
            obj.c = b3;
            uv8 uv8Var2 = new uv8();
            g61 g61Var = uv8Var2.a;
            g61Var.c(b3.a);
            g61Var.b(4);
            g61Var.b(10);
            obj.P = uv8Var2.b();
            obj.j = rzbVar2.a(looper, null);
            id4 id4Var = new id4(obj, b);
            obj.k = id4Var;
            obj.p0 = iv8.k(s4eVar);
            obj.s.W(obj, looper);
            ew8 ew8Var = new ew8(cd4Var.B);
            ce4 ce4Var = new ce4(obj.e, obj.g, obj.h, aj3Var, s4eVar, (ph3) cd4Var.f.get(), d, obj.H, obj.I, obj.s, obj.N, cd4Var.s, cd4Var.t, cd4Var.C, looper, rzbVar2, id4Var, ew8Var, obj.x, cd4Var.D);
            tzb tzbVar = ce4Var.h;
            obj.l = ce4Var;
            Looper looper2 = ce4Var.r;
            obj.b0 = 1.0f;
            obj.H = 0;
            f67 f67Var = f67.M;
            obj.Q = f67Var;
            obj.R = f67Var;
            obj.o0 = f67Var;
            obj.q0 = -1;
            obj.e0 = f93.d;
            obj.f0 = true;
            obj.y(obj.s);
            d.a(new Handler(looper), obj.s);
            copyOnWriteArraySet.add(obj.w);
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 31) {
                try {
                    Context context2 = obj.e;
                    boolean z = cd4Var.z;
                    tzb a = rzbVar2.a(ce4Var.r, null);
                    i = 31;
                    fi fiVar = new fi((Object) context2, z, (Object) obj, (Object) ew8Var, (byte) 17);
                    sd4Var = obj;
                    a.f(fiVar);
                } catch (Throwable th) {
                    th = th;
                    obj = obj;
                    obj.d.e();
                    throw th;
                }
            } else {
                i = 31;
                sd4Var = obj;
            }
            sd4 sd4Var2 = sd4Var;
            try {
                s35 s35Var = new s35((Object) 0, looper2, looper, rzbVar2, new id4(sd4Var, (byte) 1));
                sd4Var2.C = s35Var;
                s35Var.m(new f24((Object) sd4Var2, (byte) 12));
                Context context3 = cd4Var.a;
                Looper looper3 = cd4Var.i;
                md4 md4Var2 = sd4Var2.w;
                lq4 lq4Var = new lq4();
                lq4Var.b = context3.getApplicationContext();
                lq4Var.d = rzbVar2.a(looper2, null);
                lq4Var.c = new d20(lq4Var, rzbVar2.a(looper3, null), md4Var2);
                sd4Var2.y = lq4Var;
                lq4Var.E();
                boolean z2 = (cd4Var.v == Integer.MAX_VALUE || cd4Var.w == Integer.MAX_VALUE || cd4Var.x == Integer.MAX_VALUE || cd4Var.y == Integer.MAX_VALUE) ? false : true;
                vte vteVar = new vte(context, looper2, rzbVar2);
                sd4Var2.z = vteVar;
                if (vteVar.a != z2) {
                    vteVar.a = z2;
                    vteVar.a(z2, vteVar.b);
                }
                sd4Var2.A = new n16(context, looper2, rzbVar2);
                sd4Var2.j0 = dl3.c;
                sd4Var2.k0 = cle.d;
                sd4Var2.Z = x4b.c;
                sd4Var2.E = i3 >= 34 ? new rd4(sd4Var2, context) : null;
                sd4Var2.F = new rl2((byte) 27);
                sd4Var2.G = new rl2((byte) 27);
                obj = sd4Var2;
                obj.D = new ic0(obj, sd4Var2.w, sd4Var2.v, cd4Var.v, cd4Var.w, cd4Var.x, cd4Var.y);
                tzbVar.c(38, obj.M).b();
                tzbVar.d(obj.a0, i, 0, 0).b();
                obj.n1(1, 3, obj.a0);
                obj.n1(2, 4, Integer.valueOf(obj.Y ? 1 : 0));
                obj.n1(2, 5, 0);
                obj.n1(1, 9, Boolean.valueOf(obj.d0));
                obj.n1(6, 8, obj.x);
                obj.n1(-1, 16, Integer.valueOf(obj.h0));
                obj.d.e();
            } catch (Throwable th2) {
                th = th2;
                obj = sd4Var2;
                obj.d.e();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static long a1(iv8 iv8Var) {
        mud mudVar = new mud();
        kud kudVar = new kud();
        iv8Var.a.g(iv8Var.b.a, kudVar);
        long j = iv8Var.c;
        return j == -9223372036854775807L ? iv8Var.a.m(kudVar.c, mudVar, 0L).k : kudVar.e + j;
    }

    public static iv8 d1(iv8 iv8Var, int i) {
        iv8 h = iv8Var.h(i);
        return (i == 1 || i == 4) ? h.b(false) : h;
    }

    @Override // zv8
    public final int A() {
        B1();
        if (!this.p0.a.p()) {
            iv8 iv8Var = this.p0;
            return iv8Var.a.b(iv8Var.b.a);
        }
        int i = this.q0;
        if (i == -1) {
            return 0;
        }
        return i;
    }

    @Override // zv8
    public final void A0(int i, x57 x57Var) {
        r0(r06.u(x57Var), i, i + 1);
    }

    public final void A1() {
        int h = h();
        n16 n16Var = this.A;
        vte vteVar = this.z;
        boolean z = false;
        if (h != 1) {
            if (h == 2 || h == 3) {
                B1();
                boolean z2 = this.p0.p;
                if (s() && !z2) {
                    z = true;
                }
                vteVar.b(z);
                n16Var.a(s());
                return;
            }
            if (h != 4) {
                ujd.a();
                return;
            }
        }
        vteVar.b(false);
        n16Var.a(false);
    }

    @Override // zv8
    public final cle B() {
        B1();
        return this.k0;
    }

    @Override // zv8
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
            String str = ufe.a;
            Locale locale = Locale.US;
            String j = w50.j("Player is accessed on the wrong thread.\nCurrent thread: '", name, "'\nExpected thread: '", name2, "'\nSee https://developer.android.com/guide/topics/media/issues/player-accessed-on-wrong-thread");
            if (this.f0) {
                ujd.b(j);
            } else {
                flf.h("ExoPlayerImpl", j, this.g0 ? null : new IllegalStateException());
                this.g0 = true;
            }
        }
    }

    @Override // zv8
    public final void C() {
        m1();
    }

    @Override // zv8
    public final void C0() {
        B1();
        if (this.b0 != 0.0f) {
            R(0.0f);
        }
    }

    @Override // zv8
    public final float D() {
        B1();
        return this.b0;
    }

    @Override // zv8
    public final void D0(x57 x57Var) {
        N0(r06.u(x57Var));
    }

    @Override // zv8
    public final void E() {
        k1(l0(), -9223372036854775807L, false);
    }

    @Override // zv8
    public final void E0() {
        B1();
    }

    @Override // zv8
    public final c20 F() {
        B1();
        return this.a0;
    }

    @Override // zv8
    public final boolean F0() {
        B1();
        return this.I;
    }

    @Override // zv8
    public final void G(int i, boolean z) {
        B1();
    }

    @Override // zv8
    public final r4e G0() {
        B1();
        return this.i.f;
    }

    @Override // zv8
    public final dl3 H() {
        B1();
        return this.j0;
    }

    @Override // zv8
    public final long H0() {
        B1();
        if (this.p0.a.p()) {
            return this.r0;
        }
        iv8 iv8Var = this.p0;
        long j = 0;
        if (iv8Var.k.d != iv8Var.b.d) {
            return ufe.n0(iv8Var.a.m(l0(), this.a, 0L).l);
        }
        long j2 = iv8Var.q;
        if (this.p0.k.c()) {
            iv8 iv8Var2 = this.p0;
            iv8Var2.a.g(iv8Var2.k.a, this.o).d(this.p0.k.b);
        } else {
            j = j2;
        }
        iv8 iv8Var3 = this.p0;
        nud nudVar = iv8Var3.a;
        Object obj = iv8Var3.k.a;
        kud kudVar = this.o;
        nudVar.g(obj, kudVar);
        return ufe.n0(j + kudVar.e);
    }

    @Override // zv8
    public final void I() {
        B1();
    }

    @Override // zv8
    public final void I0(int i) {
        B1();
    }

    @Override // zv8
    public final void J(int i, int i2) {
        B1();
    }

    @Override // zv8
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
        nud y0 = y0();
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

    @Override // zv8
    public final void K(int i) {
        B1();
    }

    @Override // zv8
    public final void K0() {
        B1();
        long j = j() + this.m0;
        long duration = getDuration();
        if (duration != -9223372036854775807L) {
            j = Math.min(j, duration);
        }
        l1(Math.max(j, 0L));
    }

    @Override // zv8
    public final int L() {
        B1();
        if (m()) {
            return this.p0.b.c;
        }
        return -1;
    }

    @Override // zv8
    public final void L0() {
        B1();
        long j = j() + (-this.l0);
        long duration = getDuration();
        if (duration != -9223372036854775807L) {
            j = Math.min(j, duration);
        }
        l1(Math.max(j, 0L));
    }

    @Override // zv8
    public final void M(r4e r4eVar) {
        B1();
        aj3 aj3Var = this.i;
        aj3Var.getClass();
        r4e G0 = G0();
        if (!r4eVar.equals(aj3Var.f)) {
            aj3Var.m(r4eVar);
        }
        if (G0.equals(r4eVar)) {
            return;
        }
        this.m.e(19, new tx3((Object) r4eVar, (byte) 12));
    }

    @Override // zv8
    public final f67 M0() {
        B1();
        return this.Q;
    }

    @Override // zv8
    public final boolean N() {
        return true;
    }

    @Override // zv8
    public final void N0(List list) {
        B1();
        ArrayList U0 = U0(list);
        B1();
        p1(-1, -9223372036854775807L, U0, true);
    }

    @Override // zv8
    public final void O(int i) {
        P(i, i + 1);
    }

    @Override // zv8
    public final long O0() {
        B1();
        return this.l0;
    }

    @Override // zv8
    public final void P(int i, int i2) {
        B1();
        v2h.f(i >= 0 && i2 >= i);
        int size = this.p.size();
        int min = Math.min(i2, size);
        if (i >= size || i == min) {
            return;
        }
        iv8 i1 = i1(this.p0, i, min);
        z1(i1, 0, !i1.b.a.equals(this.p0.b.a), 4, X0(i1), -1, false);
    }

    @Override // zv8
    public final boolean P0() {
        nud y0 = y0();
        return !y0.p() && y0.m(l0(), this.a, 0L).a();
    }

    @Override // zv8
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
        v2h.f(i >= 0);
        int min = Math.min(i, this.p.size());
        if (!this.p0.a.p()) {
            z1(R0(this.p0, min, list), 0, false, 5, -9223372036854775807L, -1, false);
            return;
        }
        boolean z = this.q0 == -1;
        B1();
        p1(-1, -9223372036854775807L, list, z);
    }

    @Override // zv8
    public final void R(float f) {
        B1();
        float i = ufe.i(f, 0.0f, 1.0f);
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
        this.m.e(22, new tc(i, (byte) 2));
    }

    public final iv8 R0(iv8 iv8Var, int i, List list) {
        nud nudVar = iv8Var.a;
        this.J++;
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (true) {
            int size = list.size();
            ArrayList arrayList2 = this.p;
            if (i2 >= size) {
                this.O = this.O.b(i, arrayList.size());
                nw8 nw8Var = new nw8(arrayList2, this.O);
                iv8 e1 = e1(iv8Var, nw8Var, Z0(nudVar, nw8Var, Y0(iv8Var), W0(iv8Var)));
                this.l.h.d(new xd4(arrayList, this.O, -1, -9223372036854775807L), 18, i, 0).b();
                return e1;
            }
            vc7 vc7Var = new vc7((kj0) list.get(i2), this.q);
            arrayList.add(vc7Var);
            arrayList2.add(i2 + i, new od4(vc7Var.b, vc7Var.a));
            i2++;
        }
    }

    @Override // zv8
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
            long j = j();
            B1();
            if (j <= this.n0) {
                m1();
                return;
            }
        }
        l1(0L);
    }

    public final f67 S0() {
        nud y0 = y0();
        if (y0.p()) {
            return this.o0;
        }
        x57 x57Var = y0.m(l0(), this.a, 0L).b;
        d67 a = this.o0.a();
        f67 f67Var = x57Var.d;
        if (f67Var != null) {
            r06 r06Var = f67Var.L;
            byte[] bArr = f67Var.k;
            CharSequence charSequence = f67Var.a;
            if (charSequence != null) {
                a.a = charSequence;
            }
            CharSequence charSequence2 = f67Var.b;
            if (charSequence2 != null) {
                a.b = charSequence2;
            }
            CharSequence charSequence3 = f67Var.c;
            if (charSequence3 != null) {
                a.c = charSequence3;
            }
            CharSequence charSequence4 = f67Var.d;
            if (charSequence4 != null) {
                a.d = charSequence4;
            }
            CharSequence charSequence5 = f67Var.e;
            if (charSequence5 != null) {
                a.e = charSequence5;
            }
            CharSequence charSequence6 = f67Var.f;
            if (charSequence6 != null) {
                a.f = charSequence6;
            }
            CharSequence charSequence7 = f67Var.g;
            if (charSequence7 != null) {
                a.g = charSequence7;
            }
            Long l = f67Var.h;
            if (l != null) {
                v2h.f(l.longValue() >= 0);
                a.h = l;
            }
            ij9 ij9Var = f67Var.i;
            if (ij9Var != null) {
                a.i = ij9Var;
            }
            ij9 ij9Var2 = f67Var.j;
            if (ij9Var2 != null) {
                a.j = ij9Var2;
            }
            Uri uri = f67Var.n;
            if (uri != null || bArr != null) {
                a.n = uri;
                a.b(bArr, f67Var.m);
                a.l = f67Var.l;
            }
            Integer num = f67Var.o;
            if (num != null) {
                a.o = num;
            }
            Integer num2 = f67Var.p;
            if (num2 != null) {
                a.p = num2;
            }
            Integer num3 = f67Var.q;
            if (num3 != null) {
                a.q = num3;
            }
            Boolean bool = f67Var.r;
            if (bool != null) {
                a.r = bool;
            }
            Boolean bool2 = f67Var.s;
            if (bool2 != null) {
                a.s = bool2;
            }
            Integer num4 = f67Var.t;
            if (num4 != null) {
                a.t = num4;
            }
            Integer num5 = f67Var.u;
            if (num5 != null) {
                a.t = num5;
            }
            Integer num6 = f67Var.v;
            if (num6 != null) {
                a.u = num6;
            }
            Integer num7 = f67Var.w;
            if (num7 != null) {
                a.v = num7;
            }
            Integer num8 = f67Var.x;
            if (num8 != null) {
                a.w = num8;
            }
            Integer num9 = f67Var.y;
            if (num9 != null) {
                a.x = num9;
            }
            Integer num10 = f67Var.z;
            if (num10 != null) {
                a.y = num10;
            }
            CharSequence charSequence8 = f67Var.A;
            if (charSequence8 != null) {
                a.z = charSequence8;
            }
            CharSequence charSequence9 = f67Var.B;
            if (charSequence9 != null) {
                a.A = charSequence9;
            }
            CharSequence charSequence10 = f67Var.C;
            if (charSequence10 != null) {
                a.B = charSequence10;
            }
            CharSequence charSequence11 = f67Var.D;
            if (charSequence11 != null) {
                a.C = charSequence11;
            }
            Integer num11 = f67Var.E;
            if (num11 != null) {
                a.D = num11;
            }
            Integer num12 = f67Var.F;
            if (num12 != null) {
                a.E = num12;
            }
            CharSequence charSequence12 = f67Var.G;
            if (charSequence12 != null) {
                a.F = charSequence12;
            }
            CharSequence charSequence13 = f67Var.H;
            if (charSequence13 != null) {
                a.G = charSequence13;
            }
            CharSequence charSequence14 = f67Var.I;
            if (charSequence14 != null) {
                a.H = charSequence14;
            }
            Integer num13 = f67Var.J;
            if (num13 != null) {
                a.I = num13;
            }
            Bundle bundle = f67Var.K;
            if (bundle != null) {
                a.J = bundle;
            }
            if (!r06Var.isEmpty()) {
                a.K = r06.q(r06Var);
            }
        }
        return new f67(a);
    }

    @Override // zv8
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

    @Override // zv8
    public final bd4 U() {
        B1();
        return this.p0.f;
    }

    public final ArrayList U0(List list) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            arrayList.add(this.r.d((x57) list.get(i)));
        }
        return arrayList;
    }

    @Override // zv8
    public final void V(boolean z) {
        B1();
        y1(1, z);
    }

    public final iw8 V0(hw8 hw8Var) {
        int Y0 = Y0(this.p0);
        nud nudVar = this.p0.a;
        if (Y0 == -1) {
            Y0 = 0;
        }
        ce4 ce4Var = this.l;
        return new iw8(ce4Var, hw8Var, nudVar, Y0, ce4Var.r);
    }

    @Override // zv8
    public final void W(int i) {
        k1(i, -9223372036854775807L, false);
    }

    public final long W0(iv8 iv8Var) {
        jc7 jc7Var = iv8Var.b;
        long j = iv8Var.c;
        nud nudVar = iv8Var.a;
        if (!jc7Var.c()) {
            return ufe.n0(X0(iv8Var));
        }
        Object obj = iv8Var.b.a;
        kud kudVar = this.o;
        nudVar.g(obj, kudVar);
        if (j == -9223372036854775807L) {
            return ufe.n0(nudVar.m(Y0(iv8Var), this.a, 0L).k);
        }
        return ufe.n0(j) + ufe.n0(kudVar.e);
    }

    @Override // zv8
    public final long X() {
        B1();
        return this.m0;
    }

    public final long X0(iv8 iv8Var) {
        if (iv8Var.a.p()) {
            return ufe.X(this.r0);
        }
        long l = iv8Var.p ? iv8Var.l() : iv8Var.s;
        if (iv8Var.b.c()) {
            return l;
        }
        nud nudVar = iv8Var.a;
        Object obj = iv8Var.b.a;
        kud kudVar = this.o;
        nudVar.g(obj, kudVar);
        return l + kudVar.e;
    }

    @Override // zv8
    public final long Y() {
        B1();
        return W0(this.p0);
    }

    public final int Y0(iv8 iv8Var) {
        return iv8Var.a.p() ? this.q0 : iv8Var.a.g(iv8Var.b.a, this.o).c;
    }

    @Override // zv8
    public final void Z(int i, List list) {
        B1();
        Q0(i, U0(list));
    }

    public final Pair Z0(nud nudVar, nw8 nw8Var, int i, long j) {
        long j2 = -9223372036854775807L;
        int i2 = -1;
        if (nudVar.p() || nw8Var.p()) {
            if (nudVar.p() || !nw8Var.p()) {
                i2 = i;
                j2 = j;
            }
            return f1(nw8Var, i2, j2);
        }
        Pair i3 = nudVar.i(this.a, this.o, i, ufe.X(j));
        Object obj = i3.first;
        if (nw8Var.b(obj) != -1) {
            return i3;
        }
        int S = ce4.S(this.a, this.o, this.H, this.I, obj, nudVar, nw8Var);
        if (S == -1) {
            return f1(nw8Var, -1, -9223372036854775807L);
        }
        mud mudVar = this.a;
        nw8Var.m(S, mudVar, 0L);
        return f1(nw8Var, S, ufe.n0(mudVar.k));
    }

    @Override // zv8
    public final void a(jv8 jv8Var) {
        B1();
        if (this.p0.o.equals(jv8Var)) {
            return;
        }
        iv8 g = this.p0.g(jv8Var);
        this.J++;
        this.l.h.c(4, jv8Var).b();
        z1(g, 0, false, 5, -9223372036854775807L, -1, false);
    }

    @Override // zv8
    public final void a0() {
        B1();
        if (this.b0 == 0.0f) {
            float f = this.c0;
            if (f != 0.0f) {
                R(f);
            }
        }
    }

    @Override // zv8
    public final void b() {
        V(false);
    }

    @Override // zv8
    public final long b0() {
        B1();
        if (!m()) {
            return H0();
        }
        iv8 iv8Var = this.p0;
        return iv8Var.k.equals(iv8Var.b) ? ufe.n0(this.p0.q) : getDuration();
    }

    public final boolean b1() {
        int e;
        nud y0 = y0();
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

    @Override // zv8
    public final void c(long j) {
        l1(j);
    }

    @Override // zv8
    public final boolean c0() {
        nud y0 = y0();
        return !y0.p() && y0.m(l0(), this.a, 0L).g;
    }

    public final boolean c1() {
        int k;
        nud y0 = y0();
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

    @Override // zv8
    public final void d() {
        B1();
        iv8 iv8Var = this.p0;
        if (iv8Var.e != 1) {
            return;
        }
        iv8 f = iv8Var.f(null);
        iv8 d1 = d1(f, f.a.p() ? 4 : 2);
        this.J++;
        this.l.h.a(29).b();
        z1(d1, 1, false, 5, -9223372036854775807L, -1, false);
    }

    @Override // zv8
    public final void d0() {
        int e;
        nud y0 = y0();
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

    @Override // zv8
    public final void e(float f) {
        a(new jv8(f, k().b));
    }

    @Override // zv8
    public final void e0(int i) {
        B1();
    }

    public final iv8 e1(iv8 iv8Var, nud nudVar, Pair pair) {
        j4e j4eVar;
        s4e s4eVar;
        List list;
        v2h.f(nudVar.p() || pair != null);
        nud nudVar2 = iv8Var.a;
        long W0 = W0(iv8Var);
        iv8 j = iv8Var.j(nudVar);
        if (nudVar.p()) {
            jc7 jc7Var = iv8.u;
            long X = ufe.X(this.r0);
            j4e j4eVar2 = j4e.d;
            s4e s4eVar2 = this.b;
            uv4 uv4Var = r06.b;
            iv8 c = j.d(jc7Var, X, X, X, 0L, j4eVar2, s4eVar2, up9.e).c(jc7Var);
            c.q = c.s;
            return c;
        }
        Object obj = j.b.a;
        String str = ufe.a;
        boolean equals = obj.equals(pair.first);
        jc7 jc7Var2 = !equals ? new jc7(pair.first) : j.b;
        long longValue = ((Long) pair.second).longValue();
        long X2 = ufe.X(W0);
        if (!nudVar2.p()) {
            X2 -= nudVar2.g(obj, this.o).e;
            if (equals && X2 - longValue == 1 && X2 == nudVar2.g(obj, this.o).d) {
                X2--;
            }
        }
        if (!equals || longValue < X2) {
            jc7 jc7Var3 = jc7Var2;
            v2h.q(!jc7Var3.c());
            if (equals) {
                j4eVar = j.h;
                s4eVar = j.i;
                list = j.j;
            } else {
                j4eVar = j4e.d;
                s4eVar = this.b;
                uv4 uv4Var2 = r06.b;
                list = up9.e;
            }
            iv8 c2 = j.d(jc7Var3, longValue, longValue, longValue, 0L, j4eVar, s4eVar, list).c(jc7Var3);
            c2.q = longValue;
            return c2;
        }
        if (longValue != X2) {
            jc7 jc7Var4 = jc7Var2;
            v2h.q(!jc7Var4.c());
            long max = Math.max(0L, j.r - (longValue - X2));
            long j2 = j.q;
            if (j.k.equals(j.b)) {
                j2 = longValue + max;
            }
            iv8 d = j.d(jc7Var4, longValue, longValue, longValue, max, j.h, j.i, j.j);
            d.q = j2;
            return d;
        }
        int b = nudVar.b(j.k.a);
        if (b != -1 && nudVar.f(b, this.o, false).c == nudVar.g(jc7Var2.a, this.o).c) {
            return j;
        }
        nudVar.g(jc7Var2.a, this.o);
        boolean c3 = jc7Var2.c();
        kud kudVar = this.o;
        long a = c3 ? kudVar.a(jc7Var2.b, jc7Var2.c) : kudVar.d;
        jc7 jc7Var5 = jc7Var2;
        iv8 c4 = j.d(jc7Var5, j.s, j.s, j.d, a - j.s, j.h, j.i, j.j).c(jc7Var5);
        c4.q = a;
        return c4;
    }

    @Override // zv8
    public final boolean f() {
        B1();
        return this.p0.g;
    }

    @Override // zv8
    public final u4e f0() {
        B1();
        return (u4e) this.p0.i.e;
    }

    public final Pair f1(nud nudVar, int i, long j) {
        if (nudVar.p()) {
            this.q0 = i;
            if (j == -9223372036854775807L) {
                j = 0;
            }
            this.r0 = j;
            return null;
        }
        if (i == -1 || i >= nudVar.o()) {
            i = nudVar.a(this.I);
            j = ufe.n0(nudVar.m(i, this.a, 0L).k);
        }
        return nudVar.i(this.a, this.o, i, ufe.X(j));
    }

    @Override // zv8
    public final boolean g() {
        return h() == 3 && s() && v0() == 0;
    }

    @Override // zv8
    public final f67 g0() {
        B1();
        return this.R;
    }

    public final void g1(int i, int i2) {
        x4b x4bVar = this.Z;
        if (i == x4bVar.a && i2 == x4bVar.b) {
            return;
        }
        this.Z = new x4b(i, i2);
        ti2 ti2Var = this.s0;
        if (ti2Var != null) {
            ti2Var.execute(new av((Object) this, i, i2, (byte) 6));
            return;
        }
        this.m.e(24, new ho0(i, i2, (byte) 1));
        n1(2, 14, new x4b(i, i2));
    }

    @Override // zv8
    public final long getDuration() {
        B1();
        if (!m()) {
            return z();
        }
        iv8 iv8Var = this.p0;
        jc7 jc7Var = iv8Var.b;
        nud nudVar = iv8Var.a;
        Object obj = jc7Var.a;
        kud kudVar = this.o;
        nudVar.g(obj, kudVar);
        return ufe.n0(kudVar.a(jc7Var.b, jc7Var.c));
    }

    @Override // zv8
    public final int h() {
        B1();
        return this.p0.e;
    }

    @Override // zv8
    public final f93 h0() {
        B1();
        return this.e0;
    }

    public final void h1() {
        boolean z;
        flf.f("ExoPlayerImpl", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.11.1] [" + ufe.a + "] [" + y57.b() + "]");
        B1();
        this.y.E();
        this.z.b(false);
        this.A.a(false);
        rd4 rd4Var = this.E;
        if (rd4Var != null && Build.VERSION.SDK_INT >= 34) {
            rd4Var.a();
        }
        ic0 ic0Var = this.D;
        ((tzb) ic0Var.f).h();
        ((sd4) ic0Var.a).p0((r50) ic0Var.b);
        ce4 ce4Var = this.l;
        if (ce4Var.d0 || !ce4Var.r.getThread().isAlive()) {
            z = true;
        } else {
            ce4Var.d0 = true;
            ew2 ew2Var = new ew2(ce4Var.I);
            ce4Var.h.c(7, ew2Var).b();
            z = ew2Var.c(ce4Var.N);
        }
        if (!z) {
            this.m.e(10, new av3((byte) 22));
        }
        this.m.d();
        this.j.h();
        pf3 pf3Var = this.u;
        ef3 ef3Var = this.s;
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) pf3Var.c.b;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            bh0 bh0Var = (bh0) it.next();
            if (bh0Var.b == ef3Var) {
                bh0Var.c = true;
                copyOnWriteArrayList.remove(bh0Var);
            }
        }
        iv8 iv8Var = this.p0;
        if (iv8Var.p) {
            iv8Var = iv8Var.a();
            this.p0 = iv8Var;
        }
        iv8 d1 = d1(iv8Var, 1);
        this.p0 = d1;
        iv8 c = d1.c(d1.b);
        this.p0 = c;
        c.q = c.s;
        this.p0.r = 0L;
        ef3 ef3Var2 = this.s;
        tzb tzbVar = ef3Var2.n;
        tzbVar.getClass();
        tzbVar.f(new wc2(ef3Var2, (byte) 28));
        j1();
        Surface surface = this.U;
        if (surface != null) {
            surface.release();
            this.U = null;
        }
        this.e0 = f93.d;
        this.i0 = true;
        if (this.p0.a.p()) {
            return;
        }
        iv8 iv8Var2 = this.p0;
        boolean z2 = iv8Var2.a.b(iv8Var2.b.a) != -1;
        Locale locale = Locale.US;
        iv8 iv8Var3 = this.p0;
        v2h.p(String.format(locale, "periodUid %s not found in timeline %s with size %d", iv8Var3.b.a, iv8Var3.a.getClass().getName(), Integer.valueOf(this.p0.a.o())), z2);
    }

    @Override // zv8
    public final void i() {
        V(true);
    }

    @Override // zv8
    public final void i0(c20 c20Var, boolean z) {
        B1();
        if (this.i0) {
            return;
        }
        boolean equals = Objects.equals(this.a0, c20Var);
        cl6 cl6Var = this.m;
        if (!equals) {
            this.a0 = c20Var;
            n1(1, 3, c20Var);
            cl6Var.c(20, new tx3((Object) c20Var, (byte) 11));
        }
        this.l.h.d(this.a0, 31, z ? 1 : 0, 0).b();
        cl6Var.b();
    }

    public final iv8 i1(iv8 iv8Var, int i, int i2) {
        ArrayList arrayList;
        int Y0 = Y0(iv8Var);
        long W0 = W0(iv8Var);
        nud nudVar = iv8Var.a;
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
        d2b d2bVar = this.O;
        int i4 = i2 - i;
        int[] iArr = d2bVar.b;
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
        this.O = new d2b(iArr2, new Random(d2bVar.a.nextLong()));
        nw8 nw8Var = new nw8(arrayList, this.O);
        iv8 e1 = e1(iv8Var, nw8Var, Z0(nudVar, nw8Var, Y0, W0));
        int i9 = e1.e;
        if (i9 != 1 && i9 != 4 && Y0 >= i && Y0 < i2) {
            if (ce4.S(this.a, this.o, this.H, this.I, iv8Var.b.a, nudVar, nw8Var) == -1) {
                e1 = d1(e1, 4);
            }
        }
        this.l.h.d(this.O, 20, i, i2).b();
        return e1;
    }

    @Override // zv8
    public final long j() {
        B1();
        return ufe.n0(X0(this.p0));
    }

    @Override // zv8
    public final void j0(f67 f67Var) {
        B1();
        f67Var.getClass();
        if (f67Var.equals(this.R)) {
            return;
        }
        this.R = f67Var;
        this.m.e(15, new id4(this, (byte) 3));
    }

    public final void j1() {
        TextureView textureView = this.X;
        md4 md4Var = this.w;
        if (textureView != null) {
            if (textureView.getSurfaceTextureListener() != md4Var) {
                flf.g("ExoPlayerImpl", "SurfaceTextureListener already unset or replaced.");
            } else {
                this.X.setSurfaceTextureListener(null);
            }
            this.X = null;
        }
        SurfaceHolder surfaceHolder = this.V;
        if (surfaceHolder != null) {
            surfaceHolder.removeCallback(md4Var);
            this.V = null;
        }
    }

    @Override // zv8
    public final jv8 k() {
        B1();
        return this.p0.o;
    }

    @Override // zv8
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
            v2h.f(i >= 0);
            nud nudVar = this.p0.a;
            if (nudVar.p() || i < nudVar.o()) {
                ef3 ef3Var = this.s;
                if (!ef3Var.r) {
                    nl Q = ef3Var.Q();
                    ef3Var.r = true;
                    ef3Var.V(Q, -1, new nq2(Q, (byte) 17));
                }
                this.J++;
                if (m()) {
                    flf.g("ExoPlayerImpl", "seekTo ignored because an ad is playing");
                    zd4 zd4Var = new zd4(this.p0);
                    zd4Var.a(1);
                    sd4 sd4Var = this.k.b;
                    sd4Var.j.f(new d34(sd4Var, zd4Var, (byte) 10));
                    return;
                }
                iv8 iv8Var = this.p0;
                int i2 = iv8Var.e;
                if (i2 == 3 || (i2 == 4 && !nudVar.p())) {
                    iv8Var = this.p0.h(2);
                }
                int l0 = l0();
                iv8 e1 = e1(iv8Var, nudVar, f1(nudVar, i, j));
                this.l.h.c(3, new be4(nudVar, i, ufe.X(j))).b();
                z1(e1, 0, true, 1, X0(e1), l0, z);
            }
        }
    }

    @Override // zv8
    public final int l() {
        B1();
        return 0;
    }

    @Override // zv8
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

    @Override // zv8
    public final boolean m() {
        B1();
        return this.p0.b.c();
    }

    @Override // zv8
    public final boolean m0(int i) {
        B1();
        return this.P.a(i);
    }

    public final void m1() {
        int k;
        nud y0 = y0();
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

    @Override // zv8
    public final long n() {
        nud y0 = y0();
        if (y0.p()) {
            return -9223372036854775807L;
        }
        int l0 = l0();
        mud mudVar = this.a;
        if (y0.m(l0, mudVar, 0L).e == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return (ufe.G(mudVar.f) - mudVar.e) - Y();
    }

    @Override // zv8
    public final void n0(int i) {
        B1();
        if (this.H != i) {
            this.H = i;
            this.l.h.b(11, i, 0).b();
            uf ufVar = new uf(i, (byte) 4);
            cl6 cl6Var = this.m;
            cl6Var.c(8, ufVar);
            x1();
            cl6Var.b();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void n1(int i, int i2, Object obj) {
        for (nj0 nj0Var : this.g) {
            if (i == -1 || nj0Var.b == i) {
                iw8 V0 = V0(nj0Var);
                v2h.q(!V0.f);
                V0.c = i2;
                v2h.q(!V0.f);
                V0.d = obj;
                V0.b();
            }
        }
        for (nj0 nj0Var2 : this.h) {
            if (nj0Var2 != null && (i == -1 || nj0Var2.b == i)) {
                iw8 V02 = V0(nj0Var2);
                v2h.q(!V02.f);
                V02.c = i2;
                v2h.q(!V02.f);
                V02.d = obj;
                V02.b();
            }
        }
    }

    @Override // zv8
    public final long o() {
        B1();
        return ufe.n0(this.p0.r);
    }

    @Override // zv8
    public final void o0(boolean z) {
        B1();
    }

    public final void o1(kj0 kj0Var, boolean z) {
        B1();
        List singletonList = Collections.singletonList(kj0Var);
        B1();
        p1(-1, -9223372036854775807L, singletonList, z);
    }

    @Override // zv8
    public final void p(int i, long j) {
        k1(i, j, false);
    }

    @Override // zv8
    public final void p0(xv8 xv8Var) {
        B1();
        xv8Var.getClass();
        cl6 cl6Var = this.m;
        if (cl6Var.j) {
            v2h.q(Thread.currentThread() == cl6Var.b);
        }
        CopyOnWriteArraySet copyOnWriteArraySet = cl6Var.e;
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            bl6 bl6Var = (bl6) it.next();
            if (bl6Var.a.equals(xv8Var)) {
                al6 al6Var = cl6Var.d;
                bl6Var.d = true;
                if (al6Var != null && bl6Var.c) {
                    bl6Var.c = false;
                    al6Var.g(bl6Var.a, bl6Var.b.f());
                }
                copyOnWriteArraySet.remove(bl6Var);
            }
        }
    }

    public final void p1(int i, long j, List list, boolean z) {
        int i2;
        long j2;
        int Y0 = Y0(this.p0);
        long j3 = j();
        this.J++;
        ArrayList arrayList = this.p;
        arrayList.clear();
        ArrayList arrayList2 = new ArrayList();
        for (int i3 = 0; i3 < list.size(); i3++) {
            vc7 vc7Var = new vc7((kj0) list.get(i3), this.q);
            arrayList2.add(vc7Var);
            arrayList.add(i3, new od4(vc7Var.b, vc7Var.a));
        }
        this.O = this.O.a().b(0, arrayList2.size());
        nw8 nw8Var = new nw8(arrayList, this.O);
        boolean p = nw8Var.p();
        int i4 = nw8Var.g;
        if (!p && i >= i4) {
            throw new co2();
        }
        if (z) {
            j2 = -9223372036854775807L;
            i2 = nw8Var.a(this.I);
        } else if (i == -1) {
            i2 = Y0;
            j2 = j3;
        } else {
            i2 = i;
            j2 = j;
        }
        iv8 e1 = e1(this.p0, nw8Var, f1(nw8Var, i2, j2));
        int i5 = e1.e;
        if (i5 == 1) {
            i5 = 1;
        } else {
            if (!nw8Var.p()) {
                if (i2 != -1) {
                    if (i2 < i4) {
                        i5 = 2;
                    }
                }
            }
            i5 = 4;
        }
        iv8 d1 = d1(e1, i5);
        this.l.h.c(17, new xd4(arrayList2, this.O, i2, ufe.X(j2))).b();
        z1(d1, 0, (this.p0.b.a.equals(d1.b.a) || this.p0.a.p()) ? false : true, 4, X0(d1), -1, false);
    }

    @Override // zv8
    public final vv8 q() {
        B1();
        return this.P;
    }

    @Override // zv8
    public final void q0(x57 x57Var) {
        N0(r06.u(x57Var));
    }

    public final void q1(cga cgaVar) {
        B1();
        if (cgaVar == null) {
            cgaVar = cga.f;
        }
        if (this.N.equals(cgaVar)) {
            return;
        }
        this.N = cgaVar;
        this.l.h.c(5, cgaVar).b();
    }

    @Override // zv8
    public final void r(x57 x57Var, long j) {
        T(r06.u(x57Var), 0, j);
    }

    @Override // zv8
    public final void r0(List list, int i, int i2) {
        B1();
        v2h.f(i >= 0 && i2 >= i);
        ArrayList arrayList = this.p;
        int size = arrayList.size();
        if (i > size) {
            return;
        }
        int min = Math.min(i2, size);
        if (min - i == list.size()) {
            for (int i3 = i; i3 < min; i3++) {
                if (((od4) arrayList.get(i3)).b.k.a((x57) list.get(i3 - i))) {
                }
            }
            this.J++;
            this.l.h.d(list, 27, i, min).b();
            for (int i4 = i; i4 < min; i4++) {
                od4 od4Var = (od4) arrayList.get(i4);
                nud nudVar = od4Var.c;
                x57 x57Var = (x57) list.get(i4 - i);
                od4Var.c = nudVar instanceof cvd ? new cvd(((cvd) nudVar).e, x57Var) : new cvd(nudVar, x57Var);
            }
            z1(this.p0.j(new nw8(arrayList, this.O)), 0, false, 4, -9223372036854775807L, -1, false);
            return;
        }
        ArrayList U0 = U0(list);
        if (!this.p0.a.p()) {
            iv8 i1 = i1(R0(this.p0, min, U0), i, min);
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
            SingleInputVideoGraph$Factory.class.getConstructor(sie.class);
            n1(2, 13, list);
        } catch (ClassNotFoundException | NoSuchMethodException e) {
            av3.e("Could not find required lib-effect dependencies.", e);
        }
    }

    @Override // zv8
    public final boolean s() {
        B1();
        return this.p0.l;
    }

    @Override // zv8
    public final void s0(int i, int i2) {
        if (i != i2) {
            t0(i, i + 1, i2);
        }
    }

    public final void s1(kie kieVar) {
        B1();
        iw8 V0 = V0(this.x);
        v2h.q(!V0.f);
        V0.c = (byte) 7;
        v2h.q(!V0.f);
        V0.d = kieVar;
        V0.b();
    }

    @Override // zv8
    public final void stop() {
        B1();
        w1(null);
        uv4 uv4Var = r06.b;
        this.e0 = new f93(this.p0.s, up9.e);
    }

    @Override // zv8
    public final void t() {
        P(0, ConnectionsManager.DEFAULT_DATACENTER_ID);
    }

    @Override // zv8
    public final void t0(int i, int i2, int i3) {
        B1();
        v2h.f(i >= 0 && i <= i2 && i3 >= 0);
        ArrayList arrayList = this.p;
        int size = arrayList.size();
        int min = Math.min(i2, size);
        int min2 = Math.min(i3, size - (min - i));
        if (i >= size || i == min || i == min2) {
            return;
        }
        nud y0 = y0();
        this.J++;
        ufe.W(i, min, min2, arrayList);
        d2b d2bVar = this.O;
        d2bVar.getClass();
        this.O = d2bVar;
        nw8 nw8Var = new nw8(arrayList, this.O);
        iv8 iv8Var = this.p0;
        iv8 e1 = e1(iv8Var, nw8Var, Z0(y0, nw8Var, Y0(iv8Var), W0(this.p0)));
        d2b d2bVar2 = this.O;
        ce4 ce4Var = this.l;
        ce4Var.getClass();
        ce4Var.h.c(19, new yd4(i, min, min2, d2bVar2)).b();
        z1(e1, 0, false, 5, -9223372036854775807L, -1, false);
    }

    public final void t1(Surface surface) {
        Surface surface2 = this.T;
        boolean z = true;
        boolean z2 = (surface2 == null || surface2 == surface) ? false : true;
        long j = z2 ? this.B : -9223372036854775807L;
        ce4 ce4Var = this.l;
        if (!ce4Var.d0 && ce4Var.r.getThread().isAlive()) {
            ew2 ew2Var = new ew2(ce4Var.I);
            ce4Var.h.c(30, new Pair(surface, ew2Var)).b();
            if (j != -9223372036854775807L) {
                z = ew2Var.c(j);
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
        w1(new bd4(2, new de4(3), 1003));
    }

    @Override // zv8
    public final x57 u() {
        nud y0 = y0();
        if (y0.p()) {
            return null;
        }
        return y0.m(l0(), this.a, 0L).b;
    }

    @Override // zv8
    public final boolean u0() {
        nud y0 = y0();
        return !y0.p() && y0.m(l0(), this.a, 0L).h;
    }

    public final void u1(Surface surface) {
        B1();
        j1();
        t1(surface);
        int i = surface == null ? 0 : -1;
        g1(i, i);
    }

    @Override // zv8
    public final void v(boolean z) {
        B1();
        if (this.I != z) {
            this.I = z;
            this.l.h.b(12, z ? 1 : 0, 0).b();
            jd4 jd4Var = new jd4((byte) 0, z);
            cl6 cl6Var = this.m;
            cl6Var.c(9, jd4Var);
            x1();
            cl6Var.b();
        }
    }

    @Override // zv8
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
            flf.g("ExoPlayerImpl", "Replacing existing SurfaceTextureListener.");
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

    @Override // zv8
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
        return ufe.j(ufe.b0(b0, duration), 0, 100);
    }

    @Override // zv8
    public final void w0(List list) {
        Z(ConnectionsManager.DEFAULT_DATACENTER_ID, list);
    }

    public final void w1(bd4 bd4Var) {
        iv8 iv8Var = this.p0;
        iv8 c = iv8Var.c(iv8Var.b);
        c.q = c.s;
        c.r = 0L;
        iv8 d1 = d1(c, 1);
        if (bd4Var != null) {
            d1 = d1.f(bd4Var);
        }
        this.J++;
        this.l.h.a(6).b();
        z1(d1, 0, false, 5, -9223372036854775807L, -1, false);
    }

    @Override // zv8
    public final long x() {
        B1();
        return this.n0;
    }

    @Override // zv8
    public final int x0() {
        B1();
        return this.H;
    }

    public final void x1() {
        vv8 vv8Var = this.P;
        String str = ufe.a;
        sd4 sd4Var = this.f;
        boolean m = sd4Var.m();
        boolean c0 = sd4Var.c0();
        boolean c1 = sd4Var.c1();
        boolean b1 = sd4Var.b1();
        boolean P0 = sd4Var.P0();
        boolean u0 = sd4Var.u0();
        boolean p = sd4Var.y0().p();
        uv8 uv8Var = new uv8();
        uv8Var.a.c(this.c.a);
        boolean z = !m;
        uv8Var.a(4, z);
        boolean z2 = false;
        uv8Var.a(5, c0 && !m);
        uv8Var.a(6, c1 && !m);
        uv8Var.a(7, !p && (c1 || !P0 || c0) && !m);
        uv8Var.a(8, b1 && !m);
        uv8Var.a(9, !p && (b1 || (P0 && u0)) && !m);
        uv8Var.a(10, z);
        uv8Var.a(11, c0 && !m);
        if (c0 && !m) {
            z2 = true;
        }
        uv8Var.a(12, z2);
        vv8 b = uv8Var.b();
        this.P = b;
        if (b.equals(vv8Var)) {
            return;
        }
        this.m.c(13, new id4(this, (byte) 2));
    }

    @Override // zv8
    public final void y(xv8 xv8Var) {
        xv8Var.getClass();
        this.m.a(xv8Var);
    }

    @Override // zv8
    public final nud y0() {
        B1();
        return this.p0.a;
    }

    public final void y1(int i, boolean z) {
        iv8 iv8Var = this.p0;
        int i2 = iv8Var.n;
        int i3 = (i2 != 1 || z) ? 0 : 1;
        if (iv8Var.l == z && i2 == i3 && iv8Var.m == i) {
            return;
        }
        this.J++;
        if (iv8Var.p) {
            iv8Var = iv8Var.a();
        }
        iv8 e = iv8Var.e(i, i3, z);
        this.l.h.b(1, z ? 1 : 0, (i3 << 4) | i).b();
        z1(e, 0, false, 5, -9223372036854775807L, -1, false);
    }

    @Override // zv8
    public final long z() {
        nud y0 = y0();
        if (y0.p()) {
            return -9223372036854775807L;
        }
        return ufe.n0(y0.m(l0(), this.a, 0L).l);
    }

    @Override // zv8
    public final boolean z0() {
        B1();
        return false;
    }

    public final void z1(final iv8 iv8Var, int i, boolean z, int i2, long j, int i3, boolean z2) {
        int i4;
        Pair pair;
        int i5;
        x57 x57Var;
        int i6;
        boolean z3;
        boolean z4;
        int i7;
        int i8;
        Object obj;
        x57 x57Var2;
        Object obj2;
        long j2;
        long j3;
        long j4;
        long a1;
        Object obj3;
        x57 x57Var3;
        Object obj4;
        iv8 iv8Var2 = this.p0;
        this.p0 = iv8Var;
        if (!iv8Var.a.p()) {
            v2h.p(String.format(Locale.US, "periodUid %s not found in timeline %s with size %d", iv8Var.b.a, iv8Var.a.getClass().getName(), Integer.valueOf(iv8Var.a.o())), iv8Var.a.b(iv8Var.b.a) != -1);
        }
        boolean equals = iv8Var2.a.equals(iv8Var.a);
        mud mudVar = this.a;
        kud kudVar = this.o;
        nud nudVar = iv8Var2.a;
        jc7 jc7Var = iv8Var2.b;
        nud nudVar2 = iv8Var.a;
        jc7 jc7Var2 = iv8Var.b;
        if (nudVar2.p() && nudVar.p()) {
            pair = new Pair(Boolean.FALSE, -1);
            i4 = 0;
        } else {
            i4 = 0;
            if (nudVar2.p() != nudVar.p()) {
                pair = new Pair(Boolean.TRUE, 3);
            } else if (nudVar.m(nudVar.g(jc7Var.a, kudVar).c, mudVar, 0L).a.equals(nudVar2.m(nudVar2.g(jc7Var2.a, kudVar).c, mudVar, 0L).a)) {
                pair = (z && i2 == 0 && jc7Var.d < jc7Var2.d) ? new Pair(Boolean.TRUE, 0) : (z && i2 == 1 && z2) ? new Pair(Boolean.TRUE, 2) : new Pair(Boolean.FALSE, -1);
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
                    ujd.a();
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
            x57Var = !iv8Var.a.p() ? iv8Var.a.m(iv8Var.a.g(iv8Var.b.a, this.o).c, this.a, 0L).b : null;
            this.o0 = f67.M;
        } else {
            x57Var = null;
        }
        if (booleanValue || !iv8Var2.j.equals(iv8Var.j)) {
            d67 a = this.o0.a();
            List list = iv8Var.j;
            for (int i9 = i4; i9 < list.size(); i9++) {
                ys7 ys7Var = (ys7) list.get(i9);
                int i10 = i4;
                while (true) {
                    ws7[] ws7VarArr = ys7Var.a;
                    if (i10 < ws7VarArr.length) {
                        ws7VarArr[i10].b(a);
                        i10++;
                    }
                }
            }
            this.o0 = new f67(a);
        }
        f67 S0 = S0();
        boolean equals2 = S0.equals(this.Q);
        this.Q = S0;
        int i11 = iv8Var2.l != iv8Var.l ? 1 : i4;
        int i12 = iv8Var2.e != iv8Var.e ? 1 : i4;
        if (i12 != 0 || i11 != 0) {
            A1();
        }
        int i13 = iv8Var2.g != iv8Var.g ? 1 : i4;
        if (!equals) {
            this.m.c(i4, new m71(iv8Var, i));
        }
        if (z) {
            kud kudVar2 = new kud();
            if (iv8Var2.a.p()) {
                i6 = i11;
                z3 = equals2;
                z4 = booleanValue;
                i7 = i3;
                i8 = i7;
                obj = null;
                x57Var2 = null;
                obj2 = null;
            } else {
                Object obj5 = iv8Var2.b.a;
                iv8Var2.a.g(obj5, kudVar2);
                int i14 = kudVar2.c;
                int b = iv8Var2.a.b(obj5);
                i6 = i11;
                z3 = equals2;
                z4 = booleanValue;
                obj = iv8Var2.a.m(i14, this.a, 0L).a;
                x57Var2 = this.a.b;
                obj2 = obj5;
                i7 = i14;
                i8 = b;
            }
            jc7 jc7Var3 = iv8Var2.b;
            if (i2 == 0) {
                boolean c = jc7Var3.c();
                jc7 jc7Var4 = iv8Var2.b;
                if (c) {
                    j4 = kudVar2.a(jc7Var4.b, jc7Var4.c);
                    a1 = a1(iv8Var2);
                } else if (jc7Var4.e != -1) {
                    j4 = a1(this.p0);
                    a1 = j4;
                } else {
                    j2 = kudVar2.e;
                    j3 = kudVar2.d;
                    j4 = j2 + j3;
                    a1 = j4;
                }
            } else if (jc7Var3.c()) {
                j4 = iv8Var2.s;
                a1 = a1(iv8Var2);
            } else {
                j2 = kudVar2.e;
                j3 = iv8Var2.s;
                j4 = j2 + j3;
                a1 = j4;
            }
            long n0 = ufe.n0(j4);
            long n02 = ufe.n0(a1);
            jc7 jc7Var5 = iv8Var2.b;
            yv8 yv8Var = new yv8(obj, i7, x57Var2, obj2, i8, n0, n02, jc7Var5.b, jc7Var5.c);
            mud mudVar2 = this.a;
            int l0 = l0();
            int A = A();
            if (this.p0.a.p()) {
                obj3 = null;
                x57Var3 = null;
                obj4 = null;
            } else {
                iv8 iv8Var3 = this.p0;
                Object obj6 = iv8Var3.b.a;
                iv8Var3.a.g(obj6, this.o);
                A = this.p0.a.b(obj6);
                Object obj7 = this.p0.a.m(l0, mudVar2, 0L).a;
                x57Var3 = mudVar2.b;
                obj4 = obj6;
                obj3 = obj7;
            }
            int i15 = A;
            long n03 = ufe.n0(j);
            long n04 = this.p0.b.c() ? ufe.n0(a1(this.p0)) : n03;
            jc7 jc7Var6 = this.p0.b;
            this.m.c(11, new kd4(i2, yv8Var, new yv8(obj3, l0, x57Var3, obj4, i15, n03, n04, jc7Var6.b, jc7Var6.c)));
        } else {
            i6 = i11;
            z3 = equals2;
            z4 = booleanValue;
        }
        final byte b2 = 8;
        if (z4) {
            this.m.c(1, new qi(x57Var, intValue, b2));
        }
        final byte b3 = 7;
        byte b4 = 10;
        if (iv8Var2.f != iv8Var.f) {
            this.m.c(10, new zk6() { // from class: hd4
                @Override // zk6
                public final void invoke(Object obj8) {
                    byte b5 = b3;
                    iv8 iv8Var4 = iv8Var;
                    xv8 xv8Var = (xv8) obj8;
                    switch (b5) {
                        case 0:
                            xv8Var.e(iv8Var4.g);
                            xv8Var.p(iv8Var4.g);
                            break;
                        case 1:
                            xv8Var.I(iv8Var4.e, iv8Var4.l);
                            break;
                        case 2:
                            xv8Var.u(iv8Var4.e);
                            break;
                        case 3:
                            xv8Var.q(iv8Var4.m, iv8Var4.l);
                            break;
                        case 4:
                            xv8Var.c(iv8Var4.n);
                            break;
                        case 5:
                            xv8Var.P(iv8Var4.m());
                            break;
                        case 6:
                            xv8Var.K(iv8Var4.o);
                            break;
                        case 7:
                            xv8Var.F(iv8Var4.f);
                            break;
                        case 8:
                            xv8Var.G(iv8Var4.f);
                            break;
                        default:
                            xv8Var.A((u4e) iv8Var4.i.e);
                            break;
                    }
                }
            });
            if (iv8Var.f != null) {
                this.m.c(10, new zk6() { // from class: hd4
                    @Override // zk6
                    public final void invoke(Object obj8) {
                        byte b5 = b2;
                        iv8 iv8Var4 = iv8Var;
                        xv8 xv8Var = (xv8) obj8;
                        switch (b5) {
                            case 0:
                                xv8Var.e(iv8Var4.g);
                                xv8Var.p(iv8Var4.g);
                                break;
                            case 1:
                                xv8Var.I(iv8Var4.e, iv8Var4.l);
                                break;
                            case 2:
                                xv8Var.u(iv8Var4.e);
                                break;
                            case 3:
                                xv8Var.q(iv8Var4.m, iv8Var4.l);
                                break;
                            case 4:
                                xv8Var.c(iv8Var4.n);
                                break;
                            case 5:
                                xv8Var.P(iv8Var4.m());
                                break;
                            case 6:
                                xv8Var.K(iv8Var4.o);
                                break;
                            case 7:
                                xv8Var.F(iv8Var4.f);
                                break;
                            case 8:
                                xv8Var.G(iv8Var4.f);
                                break;
                            default:
                                xv8Var.A((u4e) iv8Var4.i.e);
                                break;
                        }
                    }
                });
            }
        }
        s4e s4eVar = iv8Var2.i;
        s4e s4eVar2 = iv8Var.i;
        if (s4eVar != s4eVar2) {
            aj3 aj3Var = this.i;
            s35 s35Var = (s35) s4eVar2.f;
            aj3Var.getClass();
            aj3Var.c = s35Var;
            final byte b5 = 9;
            this.m.c(2, new zk6() { // from class: hd4
                @Override // zk6
                public final void invoke(Object obj8) {
                    byte b52 = b5;
                    iv8 iv8Var4 = iv8Var;
                    xv8 xv8Var = (xv8) obj8;
                    switch (b52) {
                        case 0:
                            xv8Var.e(iv8Var4.g);
                            xv8Var.p(iv8Var4.g);
                            break;
                        case 1:
                            xv8Var.I(iv8Var4.e, iv8Var4.l);
                            break;
                        case 2:
                            xv8Var.u(iv8Var4.e);
                            break;
                        case 3:
                            xv8Var.q(iv8Var4.m, iv8Var4.l);
                            break;
                        case 4:
                            xv8Var.c(iv8Var4.n);
                            break;
                        case 5:
                            xv8Var.P(iv8Var4.m());
                            break;
                        case 6:
                            xv8Var.K(iv8Var4.o);
                            break;
                        case 7:
                            xv8Var.F(iv8Var4.f);
                            break;
                        case 8:
                            xv8Var.G(iv8Var4.f);
                            break;
                        default:
                            xv8Var.A((u4e) iv8Var4.i.e);
                            break;
                    }
                }
            });
        }
        if (!z3) {
            this.m.c(14, new tx3(this.Q, b4));
        }
        if (i13 != 0) {
            final byte b6 = 0;
            this.m.c(3, new zk6() { // from class: hd4
                @Override // zk6
                public final void invoke(Object obj8) {
                    byte b52 = b6;
                    iv8 iv8Var4 = iv8Var;
                    xv8 xv8Var = (xv8) obj8;
                    switch (b52) {
                        case 0:
                            xv8Var.e(iv8Var4.g);
                            xv8Var.p(iv8Var4.g);
                            break;
                        case 1:
                            xv8Var.I(iv8Var4.e, iv8Var4.l);
                            break;
                        case 2:
                            xv8Var.u(iv8Var4.e);
                            break;
                        case 3:
                            xv8Var.q(iv8Var4.m, iv8Var4.l);
                            break;
                        case 4:
                            xv8Var.c(iv8Var4.n);
                            break;
                        case 5:
                            xv8Var.P(iv8Var4.m());
                            break;
                        case 6:
                            xv8Var.K(iv8Var4.o);
                            break;
                        case 7:
                            xv8Var.F(iv8Var4.f);
                            break;
                        case 8:
                            xv8Var.G(iv8Var4.f);
                            break;
                        default:
                            xv8Var.A((u4e) iv8Var4.i.e);
                            break;
                    }
                }
            });
        }
        if (i12 != 0 || i6 != 0) {
            final byte b7 = 1;
            this.m.c(-1, new zk6() { // from class: hd4
                @Override // zk6
                public final void invoke(Object obj8) {
                    byte b52 = b7;
                    iv8 iv8Var4 = iv8Var;
                    xv8 xv8Var = (xv8) obj8;
                    switch (b52) {
                        case 0:
                            xv8Var.e(iv8Var4.g);
                            xv8Var.p(iv8Var4.g);
                            break;
                        case 1:
                            xv8Var.I(iv8Var4.e, iv8Var4.l);
                            break;
                        case 2:
                            xv8Var.u(iv8Var4.e);
                            break;
                        case 3:
                            xv8Var.q(iv8Var4.m, iv8Var4.l);
                            break;
                        case 4:
                            xv8Var.c(iv8Var4.n);
                            break;
                        case 5:
                            xv8Var.P(iv8Var4.m());
                            break;
                        case 6:
                            xv8Var.K(iv8Var4.o);
                            break;
                        case 7:
                            xv8Var.F(iv8Var4.f);
                            break;
                        case 8:
                            xv8Var.G(iv8Var4.f);
                            break;
                        default:
                            xv8Var.A((u4e) iv8Var4.i.e);
                            break;
                    }
                }
            });
        }
        final byte b8 = 4;
        if (i12 != 0) {
            final byte b9 = 2;
            this.m.c(4, new zk6() { // from class: hd4
                @Override // zk6
                public final void invoke(Object obj8) {
                    byte b52 = b9;
                    iv8 iv8Var4 = iv8Var;
                    xv8 xv8Var = (xv8) obj8;
                    switch (b52) {
                        case 0:
                            xv8Var.e(iv8Var4.g);
                            xv8Var.p(iv8Var4.g);
                            break;
                        case 1:
                            xv8Var.I(iv8Var4.e, iv8Var4.l);
                            break;
                        case 2:
                            xv8Var.u(iv8Var4.e);
                            break;
                        case 3:
                            xv8Var.q(iv8Var4.m, iv8Var4.l);
                            break;
                        case 4:
                            xv8Var.c(iv8Var4.n);
                            break;
                        case 5:
                            xv8Var.P(iv8Var4.m());
                            break;
                        case 6:
                            xv8Var.K(iv8Var4.o);
                            break;
                        case 7:
                            xv8Var.F(iv8Var4.f);
                            break;
                        case 8:
                            xv8Var.G(iv8Var4.f);
                            break;
                        default:
                            xv8Var.A((u4e) iv8Var4.i.e);
                            break;
                    }
                }
            });
        }
        final byte b10 = 5;
        if (i6 != 0 || iv8Var2.m != iv8Var.m) {
            final byte b11 = 3;
            this.m.c(5, new zk6() { // from class: hd4
                @Override // zk6
                public final void invoke(Object obj8) {
                    byte b52 = b11;
                    iv8 iv8Var4 = iv8Var;
                    xv8 xv8Var = (xv8) obj8;
                    switch (b52) {
                        case 0:
                            xv8Var.e(iv8Var4.g);
                            xv8Var.p(iv8Var4.g);
                            break;
                        case 1:
                            xv8Var.I(iv8Var4.e, iv8Var4.l);
                            break;
                        case 2:
                            xv8Var.u(iv8Var4.e);
                            break;
                        case 3:
                            xv8Var.q(iv8Var4.m, iv8Var4.l);
                            break;
                        case 4:
                            xv8Var.c(iv8Var4.n);
                            break;
                        case 5:
                            xv8Var.P(iv8Var4.m());
                            break;
                        case 6:
                            xv8Var.K(iv8Var4.o);
                            break;
                        case 7:
                            xv8Var.F(iv8Var4.f);
                            break;
                        case 8:
                            xv8Var.G(iv8Var4.f);
                            break;
                        default:
                            xv8Var.A((u4e) iv8Var4.i.e);
                            break;
                    }
                }
            });
        }
        final byte b12 = 6;
        if (iv8Var2.n != iv8Var.n) {
            this.m.c(6, new zk6() { // from class: hd4
                @Override // zk6
                public final void invoke(Object obj8) {
                    byte b52 = b8;
                    iv8 iv8Var4 = iv8Var;
                    xv8 xv8Var = (xv8) obj8;
                    switch (b52) {
                        case 0:
                            xv8Var.e(iv8Var4.g);
                            xv8Var.p(iv8Var4.g);
                            break;
                        case 1:
                            xv8Var.I(iv8Var4.e, iv8Var4.l);
                            break;
                        case 2:
                            xv8Var.u(iv8Var4.e);
                            break;
                        case 3:
                            xv8Var.q(iv8Var4.m, iv8Var4.l);
                            break;
                        case 4:
                            xv8Var.c(iv8Var4.n);
                            break;
                        case 5:
                            xv8Var.P(iv8Var4.m());
                            break;
                        case 6:
                            xv8Var.K(iv8Var4.o);
                            break;
                        case 7:
                            xv8Var.F(iv8Var4.f);
                            break;
                        case 8:
                            xv8Var.G(iv8Var4.f);
                            break;
                        default:
                            xv8Var.A((u4e) iv8Var4.i.e);
                            break;
                    }
                }
            });
        }
        if (iv8Var2.m() != iv8Var.m()) {
            this.m.c(7, new zk6() { // from class: hd4
                @Override // zk6
                public final void invoke(Object obj8) {
                    byte b52 = b10;
                    iv8 iv8Var4 = iv8Var;
                    xv8 xv8Var = (xv8) obj8;
                    switch (b52) {
                        case 0:
                            xv8Var.e(iv8Var4.g);
                            xv8Var.p(iv8Var4.g);
                            break;
                        case 1:
                            xv8Var.I(iv8Var4.e, iv8Var4.l);
                            break;
                        case 2:
                            xv8Var.u(iv8Var4.e);
                            break;
                        case 3:
                            xv8Var.q(iv8Var4.m, iv8Var4.l);
                            break;
                        case 4:
                            xv8Var.c(iv8Var4.n);
                            break;
                        case 5:
                            xv8Var.P(iv8Var4.m());
                            break;
                        case 6:
                            xv8Var.K(iv8Var4.o);
                            break;
                        case 7:
                            xv8Var.F(iv8Var4.f);
                            break;
                        case 8:
                            xv8Var.G(iv8Var4.f);
                            break;
                        default:
                            xv8Var.A((u4e) iv8Var4.i.e);
                            break;
                    }
                }
            });
        }
        if (!iv8Var2.o.equals(iv8Var.o)) {
            this.m.c(12, new zk6() { // from class: hd4
                @Override // zk6
                public final void invoke(Object obj8) {
                    byte b52 = b12;
                    iv8 iv8Var4 = iv8Var;
                    xv8 xv8Var = (xv8) obj8;
                    switch (b52) {
                        case 0:
                            xv8Var.e(iv8Var4.g);
                            xv8Var.p(iv8Var4.g);
                            break;
                        case 1:
                            xv8Var.I(iv8Var4.e, iv8Var4.l);
                            break;
                        case 2:
                            xv8Var.u(iv8Var4.e);
                            break;
                        case 3:
                            xv8Var.q(iv8Var4.m, iv8Var4.l);
                            break;
                        case 4:
                            xv8Var.c(iv8Var4.n);
                            break;
                        case 5:
                            xv8Var.P(iv8Var4.m());
                            break;
                        case 6:
                            xv8Var.K(iv8Var4.o);
                            break;
                        case 7:
                            xv8Var.F(iv8Var4.f);
                            break;
                        case 8:
                            xv8Var.G(iv8Var4.f);
                            break;
                        default:
                            xv8Var.A((u4e) iv8Var4.i.e);
                            break;
                    }
                }
            });
        }
        x1();
        this.m.b();
        if (iv8Var2.p != iv8Var.p) {
            Iterator it = this.n.iterator();
            while (it.hasNext()) {
                ((md4) it.next()).a.A1();
            }
        }
    }
}
