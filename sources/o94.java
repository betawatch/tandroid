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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class o94 implements uo8 {
    public final qv5 A;
    public final short B;
    public final oy4 C;
    public final za0 D;
    public final n94 E;
    public final r37 F;
    public final r37 G;
    public int H;
    public boolean I;
    public int J;
    public byte K;
    public boolean L;
    public final z3a M;
    public v7a N;
    public wta O;
    public qo8 P;
    public pz6 Q;
    public pz6 R;
    public fs4 S;
    public Surface T;
    public Surface U;
    public SurfaceHolder V;
    public boolean W;
    public TextureView X;
    public final boolean Y;
    public fwa Z;
    public final z1c a;
    public y00 a0;
    public final ccc b;
    public float b0;
    public final qo8 c;
    public float c0;
    public final eu2 d;
    public boolean d0;
    public final Context e;
    public i73 e0;
    public final o94 f;
    public final boolean f0;
    public final ei0[] g;
    public boolean g0;
    public final ei0[] h;
    public final int h0;
    public final hg3 i;
    public boolean i0;
    public final rqb j;
    public final rh3 j0;
    public final f94 k;
    public iqc k0;
    public final y94 l;
    public final short l0;
    public final se6 m;
    public final short m0;
    public final CopyOnWriteArraySet n;
    public final short n0;
    public final x1c o;
    public pz6 o0;
    public final ArrayList p;
    public eo8 p0;
    public final boolean q;
    public int q0;
    public final v57 r;
    public long r0;
    public final zc3 s;
    public wg2 s0;
    public final Looper t;
    public final ArrayList t0;
    public final gd3 u;
    public final pqb v;
    public final j94 w;
    public final k94 x;
    public final tl4 y;
    public final uyc z;

    static {
        iz6.a("media3.exoplayer");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [int, short] */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, o94] */
    /* JADX WARN: Type inference failed for: r1v13, types: [o94] */
    /* JADX WARN: Type inference failed for: r4v5, types: [int, short] */
    /* JADX WARN: Type inference failed for: r4v7, types: [int, short] */
    /* JADX WARN: Type inference failed for: r4v9, types: [int, short] */
    public o94(b94 b94Var) {
        int i;
        byte b;
        o94 o94Var;
        byte b2 = 0;
        o94 obj = new Object();
        obj.a = new z1c();
        obj.t0 = new ArrayList();
        obj.d = new eu2();
        try {
            zpd.e("ExoPlayerImpl", "Init " + Integer.toHexString(System.identityHashCode(obj)) + " [AndroidXMedia3/1.11.1] [" + gmc.a + "]");
            Context context = b94Var.a;
            pqb pqbVar = b94Var.b;
            obj.e = context.getApplicationContext();
            b94Var.h.getClass();
            obj.s = new zc3(pqbVar);
            obj.h0 = b94Var.j;
            obj.a0 = b94Var.k;
            obj.Y = b94Var.l;
            obj.d0 = false;
            obj.B = b94Var.u;
            j94 j94Var = new j94(obj);
            obj.w = j94Var;
            obj.x = new k94();
            ei0[] d = ((kf3) b94Var.c.get()).d(new Handler(b94Var.i), j94Var, j94Var, j94Var, j94Var);
            obj.g = d;
            a7f.p(d.length > 0);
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
            hg3 hg3Var = (hg3) b94Var.e.get();
            obj.i = hg3Var;
            obj.r = (v57) b94Var.d.get();
            gd3 d2 = gd3.d(b94Var.g.b);
            obj.u = d2;
            obj.q = b94Var.m;
            obj.N = b94Var.n;
            obj.l0 = b94Var.p;
            obj.m0 = b94Var.q;
            obj.n0 = b94Var.r;
            obj.M = b94Var.o;
            Looper looper = b94Var.i;
            obj.t = looper;
            obj.v = pqbVar;
            obj.f = obj;
            obj.m = new se6(new CopyOnWriteArraySet(), looper, looper.getThread(), pqbVar, new tu3(obj, (byte) 18), true);
            CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
            obj.n = copyOnWriteArraySet;
            obj.p = new ArrayList();
            obj.O = new wta();
            ei0[] ei0VarArr2 = obj.g;
            ccc cccVar = new ccc(new mj9[ei0VarArr2.length], new aa4[ei0VarArr2.length], ecc.b, null);
            obj.b = cccVar;
            obj.o = new x1c();
            po8 po8Var = new po8();
            po8Var.a.e(1, 2, 3, 13, 14, 15, 16, 17, 18, 19, 31, 20, 30, 21, 35, 22, 24, 27, 28, 32);
            hg3Var.getClass();
            po8Var.a(29, true);
            qo8 b4 = po8Var.b();
            obj.c = b4;
            po8 po8Var2 = new po8();
            w41 w41Var = po8Var2.a;
            w41Var.c(b4.a);
            w41Var.b(4);
            w41Var.b(10);
            obj.P = po8Var2.b();
            obj.j = pqbVar.a(looper, null);
            f94 f94Var = new f94(obj, b2);
            obj.k = f94Var;
            obj.p0 = eo8.k(cccVar);
            obj.s.W(obj, looper);
            zo8 zo8Var = new zo8(b94Var.B);
            y94 y94Var = new y94(obj.e, obj.g, obj.h, hg3Var, cccVar, (af3) b94Var.f.get(), d2, obj.H, obj.I, obj.s, obj.N, b94Var.s, b94Var.t, b94Var.C, looper, pqbVar, f94Var, zo8Var, obj.x, b94Var.D);
            rqb rqbVar = y94Var.h;
            obj.l = y94Var;
            Looper looper2 = y94Var.r;
            obj.b0 = 1.0f;
            obj.H = 0;
            pz6 pz6Var = pz6.M;
            obj.Q = pz6Var;
            obj.R = pz6Var;
            obj.o0 = pz6Var;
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
                    boolean z = b94Var.z;
                    rqb a = pqbVar.a(y94Var.r, null);
                    i = i3;
                    b = 1;
                    fh fhVar = new fh((Object) context2, z, (Object) obj, (Object) zo8Var, (byte) 17);
                    o94Var = obj;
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
                o94Var = obj;
            }
            o94 o94Var2 = o94Var;
            try {
                oy4 oy4Var = new oy4((Object) 0, looper2, looper, pqbVar, new f94(o94Var, b));
                o94Var2.C = oy4Var;
                oy4Var.m(new ty3((Object) o94Var2, (byte) 10));
                Context context3 = b94Var.a;
                Looper looper3 = b94Var.i;
                j94 j94Var2 = o94Var2.w;
                tl4 tl4Var = new tl4();
                tl4Var.b = context3.getApplicationContext();
                tl4Var.d = pqbVar.a(looper2, null);
                tl4Var.c = new z00(tl4Var, pqbVar.a(looper3, null), j94Var2);
                o94Var2.y = tl4Var;
                tl4Var.G();
                boolean z2 = (b94Var.v == Integer.MAX_VALUE || b94Var.w == Integer.MAX_VALUE || b94Var.x == Integer.MAX_VALUE || b94Var.y == Integer.MAX_VALUE) ? 0 : b;
                uyc uycVar = new uyc(context, looper2, pqbVar);
                o94Var2.z = uycVar;
                if (uycVar.a != z2) {
                    uycVar.a = z2;
                    uycVar.a(z2, uycVar.b);
                }
                o94Var2.A = new qv5(context, looper2, pqbVar);
                o94Var2.j0 = rh3.c;
                o94Var2.k0 = iqc.d;
                o94Var2.Z = fwa.c;
                o94Var2.E = i >= 34 ? new n94(o94Var2, context) : null;
                o94Var2.F = new r37((byte) 24);
                o94Var2.G = new r37((byte) 24);
                obj = o94Var2;
                obj.D = new za0(obj, o94Var2.w, o94Var2.v, b94Var.v, b94Var.w, b94Var.x, b94Var.y);
                rqbVar.c(38, obj.M).b();
                y00 y00Var = obj.a0;
                rqbVar.getClass();
                qqb d3 = rqb.d();
                d3.a = rqbVar.a.obtainMessage(31, 0, 0, y00Var);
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
                obj = o94Var2;
                obj.d.e();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static long Z0(eo8 eo8Var) {
        z1c z1cVar = new z1c();
        x1c x1cVar = new x1c();
        eo8Var.a.g(eo8Var.b.a, x1cVar);
        long j = eo8Var.c;
        return j == -9223372036854775807L ? eo8Var.a.m(x1cVar.c, z1cVar, 0L).k : x1cVar.e + j;
    }

    public static eo8 c1(eo8 eo8Var, int i) {
        eo8 h = eo8Var.h(i);
        return (i == 1 || i == 4) ? h.b(false) : h;
    }

    @Override // uo8
    public final int A() {
        y1();
        if (!this.p0.a.p()) {
            eo8 eo8Var = this.p0;
            return eo8Var.a.b(eo8Var.b.a);
        }
        int i = this.q0;
        if (i == -1) {
            return 0;
        }
        return i;
    }

    @Override // uo8
    public final void A0(int i, hz6 hz6Var) {
        r0(wu5.u(hz6Var), i, i + 1);
    }

    @Override // uo8
    public final iqc B() {
        y1();
        return this.k0;
    }

    @Override // uo8
    public final Looper B0() {
        return this.t;
    }

    @Override // uo8
    public final void C() {
        l1();
    }

    @Override // uo8
    public final void C0() {
        y1();
        if (this.b0 != 0.0f) {
            R(0.0f);
        }
    }

    @Override // uo8
    public final float D() {
        y1();
        return this.b0;
    }

    @Override // uo8
    public final void D0(hz6 hz6Var) {
        N0(wu5.u(hz6Var));
    }

    @Override // uo8
    public final void E() {
        j1(l0(), -9223372036854775807L, false);
    }

    @Override // uo8
    public final void E0() {
        y1();
    }

    @Override // uo8
    public final y00 F() {
        y1();
        return this.a0;
    }

    @Override // uo8
    public final boolean F0() {
        y1();
        return this.I;
    }

    @Override // uo8
    public final void G(int i, boolean z) {
        y1();
    }

    @Override // uo8
    public final bcc G0() {
        y1();
        return this.i.f;
    }

    @Override // uo8
    public final rh3 H() {
        y1();
        return this.j0;
    }

    @Override // uo8
    public final long H0() {
        y1();
        if (this.p0.a.p()) {
            return this.r0;
        }
        eo8 eo8Var = this.p0;
        long j = 0;
        if (eo8Var.k.d != eo8Var.b.d) {
            return gmc.i0(eo8Var.a.m(l0(), this.a, 0L).l);
        }
        long j2 = eo8Var.q;
        if (this.p0.k.c()) {
            eo8 eo8Var2 = this.p0;
            eo8Var2.a.g(eo8Var2.k.a, this.o).d(this.p0.k.b);
        } else {
            j = j2;
        }
        eo8 eo8Var3 = this.p0;
        a2c a2cVar = eo8Var3.a;
        Object obj = eo8Var3.k.a;
        x1c x1cVar = this.o;
        a2cVar.g(obj, x1cVar);
        return gmc.i0(j + x1cVar.e);
    }

    @Override // uo8
    public final void I() {
        y1();
    }

    @Override // uo8
    public final void I0(int i) {
        y1();
    }

    @Override // uo8
    public final void J(int i, int i2) {
        y1();
    }

    @Override // uo8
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
        a2c y0 = y0();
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

    @Override // uo8
    public final void K(int i) {
        y1();
    }

    @Override // uo8
    public final void K0() {
        y1();
        long n = n() + this.m0;
        long duration = getDuration();
        if (duration != -9223372036854775807L) {
            n = Math.min(n, duration);
        }
        k1(Math.max(n, 0L));
    }

    @Override // uo8
    public final int L() {
        y1();
        if (j()) {
            return this.p0.b.c;
        }
        return -1;
    }

    @Override // uo8
    public final void L0() {
        y1();
        long n = n() + (-this.l0);
        long duration = getDuration();
        if (duration != -9223372036854775807L) {
            n = Math.min(n, duration);
        }
        k1(Math.max(n, 0L));
    }

    @Override // uo8
    public final void M(bcc bccVar) {
        y1();
        hg3 hg3Var = this.i;
        hg3Var.getClass();
        bcc G0 = G0();
        if (!bccVar.equals(hg3Var.f)) {
            hg3Var.m(bccVar);
        }
        if (G0.equals(bccVar)) {
            return;
        }
        this.m.e(19, new ex3(bccVar, (byte) 10));
    }

    @Override // uo8
    public final pz6 M0() {
        y1();
        return this.Q;
    }

    @Override // uo8
    public final boolean N() {
        return true;
    }

    @Override // uo8
    public final void N0(List list) {
        y1();
        ArrayList T0 = T0(list);
        y1();
        o1(-1, -9223372036854775807L, T0, true);
    }

    @Override // uo8
    public final void O(int i) {
        P(i, i + 1);
    }

    @Override // uo8
    public final long O0() {
        y1();
        return this.l0;
    }

    @Override // uo8
    public final void P(int i, int i2) {
        y1();
        a7f.f(i >= 0 && i2 >= i);
        int size = this.p.size();
        int min = Math.min(i2, size);
        if (i >= size || i == min) {
            return;
        }
        eo8 h1 = h1(this.p0, i, min);
        w1(h1, 0, !h1.b.a.equals(this.p0.b.a), 4, W0(h1), -1, false);
    }

    @Override // uo8
    public final boolean P0() {
        a2c y0 = y0();
        return !y0.p() && y0.m(l0(), this.a, 0L).a();
    }

    @Override // uo8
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
        a7f.f(i >= 0);
        int min = Math.min(i, this.p.size());
        if (!this.p0.a.p()) {
            w1(R0(this.p0, min, list), 0, false, 5, -9223372036854775807L, -1, false);
            return;
        }
        boolean z = this.q0 == -1;
        y1();
        o1(-1, -9223372036854775807L, list, z);
    }

    @Override // uo8
    public final void R(float f) {
        y1();
        float h = gmc.h(f, 0.0f, 1.0f);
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
        this.m.e(22, new e94(h, (byte) 0));
    }

    public final eo8 R0(eo8 eo8Var, int i, List list) {
        a2c a2cVar = eo8Var.a;
        this.J++;
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (true) {
            int size = list.size();
            ArrayList arrayList2 = this.p;
            if (i2 >= size) {
                this.O = this.O.b(i, arrayList.size());
                ip8 ip8Var = new ip8(arrayList2, this.O);
                eo8 d1 = d1(eo8Var, ip8Var, Y0(a2cVar, ip8Var, X0(eo8Var), V0(eo8Var)));
                wta wtaVar = this.O;
                rqb rqbVar = this.l.h;
                t94 t94Var = new t94(arrayList, wtaVar, -1, -9223372036854775807L);
                rqbVar.getClass();
                qqb d = rqb.d();
                d.a = rqbVar.a.obtainMessage(18, i, 0, t94Var);
                d.b();
                return d1;
            }
            i67 i67Var = new i67((bi0) list.get(i2), this.q);
            arrayList.add(i67Var);
            arrayList2.add(i2 + i, new l94(i67Var.b, i67Var.a));
            i2++;
        }
    }

    @Override // uo8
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

    public final pz6 S0() {
        a2c y0 = y0();
        if (y0.p()) {
            return this.o0;
        }
        hz6 hz6Var = y0.m(l0(), this.a, 0L).b;
        nz6 a = this.o0.a();
        pz6 pz6Var = hz6Var.d;
        if (pz6Var != null) {
            wu5 wu5Var = pz6Var.L;
            byte[] bArr = pz6Var.k;
            CharSequence charSequence = pz6Var.a;
            if (charSequence != null) {
                a.a = charSequence;
            }
            CharSequence charSequence2 = pz6Var.b;
            if (charSequence2 != null) {
                a.b = charSequence2;
            }
            CharSequence charSequence3 = pz6Var.c;
            if (charSequence3 != null) {
                a.c = charSequence3;
            }
            CharSequence charSequence4 = pz6Var.d;
            if (charSequence4 != null) {
                a.d = charSequence4;
            }
            CharSequence charSequence5 = pz6Var.e;
            if (charSequence5 != null) {
                a.e = charSequence5;
            }
            CharSequence charSequence6 = pz6Var.f;
            if (charSequence6 != null) {
                a.f = charSequence6;
            }
            CharSequence charSequence7 = pz6Var.g;
            if (charSequence7 != null) {
                a.g = charSequence7;
            }
            Long l = pz6Var.h;
            if (l != null) {
                a7f.f(l.longValue() >= 0);
                a.h = l;
            }
            rb9 rb9Var = pz6Var.i;
            if (rb9Var != null) {
                a.i = rb9Var;
            }
            rb9 rb9Var2 = pz6Var.j;
            if (rb9Var2 != null) {
                a.j = rb9Var2;
            }
            Uri uri = pz6Var.n;
            if (uri != null || bArr != null) {
                a.n = uri;
                a.b(bArr, pz6Var.m);
                a.l = pz6Var.l;
            }
            Integer num = pz6Var.o;
            if (num != null) {
                a.o = num;
            }
            Integer num2 = pz6Var.p;
            if (num2 != null) {
                a.p = num2;
            }
            Integer num3 = pz6Var.q;
            if (num3 != null) {
                a.q = num3;
            }
            Boolean bool = pz6Var.r;
            if (bool != null) {
                a.r = bool;
            }
            Boolean bool2 = pz6Var.s;
            if (bool2 != null) {
                a.s = bool2;
            }
            Integer num4 = pz6Var.t;
            if (num4 != null) {
                a.t = num4;
            }
            Integer num5 = pz6Var.u;
            if (num5 != null) {
                a.t = num5;
            }
            Integer num6 = pz6Var.v;
            if (num6 != null) {
                a.u = num6;
            }
            Integer num7 = pz6Var.w;
            if (num7 != null) {
                a.v = num7;
            }
            Integer num8 = pz6Var.x;
            if (num8 != null) {
                a.w = num8;
            }
            Integer num9 = pz6Var.y;
            if (num9 != null) {
                a.x = num9;
            }
            Integer num10 = pz6Var.z;
            if (num10 != null) {
                a.y = num10;
            }
            CharSequence charSequence8 = pz6Var.A;
            if (charSequence8 != null) {
                a.z = charSequence8;
            }
            CharSequence charSequence9 = pz6Var.B;
            if (charSequence9 != null) {
                a.A = charSequence9;
            }
            CharSequence charSequence10 = pz6Var.C;
            if (charSequence10 != null) {
                a.B = charSequence10;
            }
            CharSequence charSequence11 = pz6Var.D;
            if (charSequence11 != null) {
                a.C = charSequence11;
            }
            Integer num11 = pz6Var.E;
            if (num11 != null) {
                a.D = num11;
            }
            Integer num12 = pz6Var.F;
            if (num12 != null) {
                a.E = num12;
            }
            CharSequence charSequence12 = pz6Var.G;
            if (charSequence12 != null) {
                a.F = charSequence12;
            }
            CharSequence charSequence13 = pz6Var.H;
            if (charSequence13 != null) {
                a.G = charSequence13;
            }
            CharSequence charSequence14 = pz6Var.I;
            if (charSequence14 != null) {
                a.H = charSequence14;
            }
            Integer num13 = pz6Var.J;
            if (num13 != null) {
                a.I = num13;
            }
            Bundle bundle = pz6Var.K;
            if (bundle != null) {
                a.J = bundle;
            }
            if (!wu5Var.isEmpty()) {
                a.K = wu5.q(wu5Var);
            }
        }
        return new pz6(a);
    }

    @Override // uo8
    public final void T(List list, int i, long j) {
        y1();
        ArrayList T0 = T0(list);
        y1();
        o1(i, j, T0, false);
    }

    public final ArrayList T0(List list) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            arrayList.add(this.r.d((hz6) list.get(i)));
        }
        return arrayList;
    }

    @Override // uo8
    public final a94 U() {
        y1();
        return this.p0.f;
    }

    public final dp8 U0(cp8 cp8Var) {
        int X0 = X0(this.p0);
        a2c a2cVar = this.p0.a;
        if (X0 == -1) {
            X0 = 0;
        }
        y94 y94Var = this.l;
        return new dp8(y94Var, cp8Var, a2cVar, X0, y94Var.r);
    }

    @Override // uo8
    public final void V(boolean z) {
        y1();
        v1(1, z);
    }

    public final long V0(eo8 eo8Var) {
        w57 w57Var = eo8Var.b;
        long j = eo8Var.c;
        a2c a2cVar = eo8Var.a;
        if (!w57Var.c()) {
            return gmc.i0(W0(eo8Var));
        }
        Object obj = eo8Var.b.a;
        x1c x1cVar = this.o;
        a2cVar.g(obj, x1cVar);
        if (j == -9223372036854775807L) {
            return gmc.i0(a2cVar.m(X0(eo8Var), this.a, 0L).k);
        }
        return gmc.i0(j) + gmc.i0(x1cVar.e);
    }

    @Override // uo8
    public final void W(int i) {
        j1(i, -9223372036854775807L, false);
    }

    public final long W0(eo8 eo8Var) {
        if (eo8Var.a.p()) {
            return gmc.T(this.r0);
        }
        long l = eo8Var.p ? eo8Var.l() : eo8Var.s;
        if (eo8Var.b.c()) {
            return l;
        }
        a2c a2cVar = eo8Var.a;
        Object obj = eo8Var.b.a;
        x1c x1cVar = this.o;
        a2cVar.g(obj, x1cVar);
        return l + x1cVar.e;
    }

    @Override // uo8
    public final long X() {
        y1();
        return this.m0;
    }

    public final int X0(eo8 eo8Var) {
        return eo8Var.a.p() ? this.q0 : eo8Var.a.g(eo8Var.b.a, this.o).c;
    }

    @Override // uo8
    public final long Y() {
        y1();
        return V0(this.p0);
    }

    public final Pair Y0(a2c a2cVar, ip8 ip8Var, int i, long j) {
        long j2 = -9223372036854775807L;
        int i2 = -1;
        if (a2cVar.p() || ip8Var.p()) {
            if (a2cVar.p() || !ip8Var.p()) {
                i2 = i;
                j2 = j;
            }
            return e1(ip8Var, i2, j2);
        }
        Pair i3 = a2cVar.i(this.a, this.o, i, gmc.T(j));
        Object obj = i3.first;
        if (ip8Var.b(obj) != -1) {
            return i3;
        }
        int T = y94.T(this.a, this.o, this.H, this.I, obj, a2cVar, ip8Var);
        if (T == -1) {
            return e1(ip8Var, -1, -9223372036854775807L);
        }
        z1c z1cVar = this.a;
        ip8Var.m(T, z1cVar, 0L);
        return e1(ip8Var, T, gmc.i0(z1cVar.k));
    }

    @Override // uo8
    public final void Z(int i, List list) {
        y1();
        Q0(i, T0(list));
    }

    @Override // uo8
    public final void a() {
        y1();
        eo8 eo8Var = this.p0;
        if (eo8Var.e != 1) {
            return;
        }
        eo8 f = eo8Var.f(null);
        eo8 c1 = c1(f, f.a.p() ? 4 : 2);
        this.J++;
        this.l.h.a(29).b();
        w1(c1, 1, false, 5, -9223372036854775807L, -1, false);
    }

    @Override // uo8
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
        a2c y0 = y0();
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

    @Override // uo8
    public final void b(fo8 fo8Var) {
        y1();
        if (this.p0.o.equals(fo8Var)) {
            return;
        }
        eo8 g = this.p0.g(fo8Var);
        this.J++;
        this.l.h.c(4, fo8Var).b();
        w1(g, 0, false, 5, -9223372036854775807L, -1, false);
    }

    @Override // uo8
    public final long b0() {
        y1();
        if (!j()) {
            return H0();
        }
        eo8 eo8Var = this.p0;
        return eo8Var.k.equals(eo8Var.b) ? gmc.i0(this.p0.q) : getDuration();
    }

    public final boolean b1() {
        int k;
        a2c y0 = y0();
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

    @Override // uo8
    public final void c(float f) {
        b(new fo8(f, e().b));
    }

    @Override // uo8
    public final boolean c0() {
        a2c y0 = y0();
        return !y0.p() && y0.m(l0(), this.a, 0L).g;
    }

    @Override // uo8
    public final boolean d() {
        y1();
        return this.p0.g;
    }

    @Override // uo8
    public final void d0() {
        int e;
        a2c y0 = y0();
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

    public final eo8 d1(eo8 eo8Var, a2c a2cVar, Pair pair) {
        tbc tbcVar;
        ccc cccVar;
        List list;
        a7f.f(a2cVar.p() || pair != null);
        a2c a2cVar2 = eo8Var.a;
        long V0 = V0(eo8Var);
        eo8 j = eo8Var.j(a2cVar);
        if (a2cVar.p()) {
            w57 w57Var = eo8.u;
            long T = gmc.T(this.r0);
            tbc tbcVar2 = tbc.d;
            ccc cccVar2 = this.b;
            uu5 uu5Var = wu5.b;
            eo8 c = j.d(w57Var, T, T, T, 0L, tbcVar2, cccVar2, fi9.e).c(w57Var);
            c.q = c.s;
            return c;
        }
        Object obj = j.b.a;
        String str = gmc.a;
        boolean equals = obj.equals(pair.first);
        w57 w57Var2 = !equals ? new w57(pair.first) : j.b;
        long longValue = ((Long) pair.second).longValue();
        long T2 = gmc.T(V0);
        if (!a2cVar2.p()) {
            T2 -= a2cVar2.g(obj, this.o).e;
            if (equals && T2 - longValue == 1 && T2 == a2cVar2.g(obj, this.o).d) {
                T2--;
            }
        }
        if (!equals || longValue < T2) {
            w57 w57Var3 = w57Var2;
            a7f.p(!w57Var3.c());
            if (equals) {
                tbcVar = j.h;
                cccVar = j.i;
                list = j.j;
            } else {
                tbcVar = tbc.d;
                cccVar = this.b;
                uu5 uu5Var2 = wu5.b;
                list = fi9.e;
            }
            eo8 c2 = j.d(w57Var3, longValue, longValue, longValue, 0L, tbcVar, cccVar, list).c(w57Var3);
            c2.q = longValue;
            return c2;
        }
        if (longValue != T2) {
            w57 w57Var4 = w57Var2;
            a7f.p(!w57Var4.c());
            long max = Math.max(0L, j.r - (longValue - T2));
            long j2 = j.q;
            if (j.k.equals(j.b)) {
                j2 = longValue + max;
            }
            eo8 d = j.d(w57Var4, longValue, longValue, longValue, max, j.h, j.i, j.j);
            d.q = j2;
            return d;
        }
        int b = a2cVar.b(j.k.a);
        if (b != -1 && a2cVar.f(b, this.o, false).c == a2cVar.g(w57Var2.a, this.o).c) {
            return j;
        }
        a2cVar.g(w57Var2.a, this.o);
        boolean c3 = w57Var2.c();
        x1c x1cVar = this.o;
        long a = c3 ? x1cVar.a(w57Var2.b, w57Var2.c) : x1cVar.d;
        w57 w57Var5 = w57Var2;
        eo8 c4 = j.d(w57Var5, j.s, j.s, j.d, a - j.s, j.h, j.i, j.j).c(w57Var5);
        c4.q = a;
        return c4;
    }

    @Override // uo8
    public final fo8 e() {
        y1();
        return this.p0.o;
    }

    @Override // uo8
    public final void e0(int i) {
        y1();
    }

    public final Pair e1(a2c a2cVar, int i, long j) {
        if (a2cVar.p()) {
            this.q0 = i;
            if (j == -9223372036854775807L) {
                j = 0;
            }
            this.r0 = j;
            return null;
        }
        if (i == -1 || i >= a2cVar.o()) {
            i = a2cVar.a(this.I);
            j = gmc.i0(a2cVar.m(i, this.a, 0L).k);
        }
        return a2cVar.i(this.a, this.o, i, gmc.T(j));
    }

    @Override // uo8
    public final void f() {
        V(false);
    }

    @Override // uo8
    public final ecc f0() {
        y1();
        return (ecc) this.p0.i.e;
    }

    public final void f1(int i, int i2) {
        fwa fwaVar = this.Z;
        if (i == fwaVar.a && i2 == fwaVar.b) {
            return;
        }
        this.Z = new fwa(i, i2);
        wg2 wg2Var = this.s0;
        if (wg2Var != null) {
            wg2Var.execute(new au((Object) this, i, i2, (byte) 7));
            return;
        }
        this.m.e(24, new vm0(i, i2, (byte) 1));
        m1(2, 14, new fwa(i, i2));
    }

    @Override // uo8
    public final void g(long j) {
        k1(j);
    }

    @Override // uo8
    public final pz6 g0() {
        y1();
        return this.R;
    }

    public final void g1() {
        boolean z;
        zpd.e("ExoPlayerImpl", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.11.1] [" + gmc.a + "] [" + iz6.b() + "]");
        y1();
        this.y.G();
        this.z.b(false);
        this.A.a(false);
        n94 n94Var = this.E;
        if (n94Var != null && Build.VERSION.SDK_INT >= 34) {
            n94Var.a();
        }
        za0 za0Var = this.D;
        ((rqb) za0Var.f).f();
        ((o94) za0Var.a).p0((j40) za0Var.b);
        y94 y94Var = this.l;
        if (y94Var.a0 || !y94Var.r.getThread().isAlive()) {
            z = true;
        } else {
            y94Var.a0 = true;
            eu2 eu2Var = new eu2(y94Var.F);
            y94Var.h.c(7, eu2Var).b();
            z = eu2Var.c(y94Var.K);
        }
        if (!z) {
            this.m.e(10, new tu3((byte) 17));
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
        eo8 eo8Var = this.p0;
        if (eo8Var.p) {
            eo8Var = eo8Var.a();
            this.p0 = eo8Var;
        }
        eo8 c1 = c1(eo8Var, 1);
        this.p0 = c1;
        eo8 c = c1.c(c1.b);
        this.p0 = c;
        c.q = c.s;
        this.p0.r = 0L;
        zc3 zc3Var2 = this.s;
        rqb rqbVar = zc3Var2.n;
        rqbVar.getClass();
        rqbVar.e(new pe2(zc3Var2, (byte) 26));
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
        eo8 eo8Var2 = this.p0;
        boolean z2 = eo8Var2.a.b(eo8Var2.b.a) != -1;
        Locale locale = Locale.US;
        eo8 eo8Var3 = this.p0;
        a7f.o(String.format(locale, "periodUid %s not found in timeline %s with size %d", eo8Var3.b.a, eo8Var3.a.getClass().getName(), Integer.valueOf(this.p0.a.o())), z2);
    }

    @Override // uo8
    public final long getDuration() {
        y1();
        if (!j()) {
            return z();
        }
        eo8 eo8Var = this.p0;
        w57 w57Var = eo8Var.b;
        a2c a2cVar = eo8Var.a;
        Object obj = w57Var.a;
        x1c x1cVar = this.o;
        a2cVar.g(obj, x1cVar);
        return gmc.i0(x1cVar.a(w57Var.b, w57Var.c));
    }

    @Override // uo8
    public final int h() {
        y1();
        return this.p0.e;
    }

    @Override // uo8
    public final i73 h0() {
        y1();
        return this.e0;
    }

    public final eo8 h1(eo8 eo8Var, int i, int i2) {
        ArrayList arrayList;
        int X0 = X0(eo8Var);
        long V0 = V0(eo8Var);
        a2c a2cVar = eo8Var.a;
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
        wta wtaVar = this.O;
        int i4 = i2 - i;
        int[] iArr = wtaVar.b;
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
        this.O = new wta(iArr2, new Random(wtaVar.a.nextLong()));
        ip8 ip8Var = new ip8(arrayList, this.O);
        eo8 d1 = d1(eo8Var, ip8Var, Y0(a2cVar, ip8Var, X0, V0));
        int i9 = d1.e;
        if (i9 != 1 && i9 != 4 && X0 >= i && X0 < i2) {
            if (y94.T(this.a, this.o, this.H, this.I, eo8Var.b.a, a2cVar, ip8Var) == -1) {
                d1 = c1(d1, 4);
            }
        }
        wta wtaVar2 = this.O;
        rqb rqbVar = this.l.h;
        rqbVar.getClass();
        qqb d = rqb.d();
        d.a = rqbVar.a.obtainMessage(20, i, i2, wtaVar2);
        d.b();
        return d1;
    }

    @Override // uo8
    public final int i() {
        y1();
        return 0;
    }

    @Override // uo8
    public final void i0(y00 y00Var, boolean z) {
        y1();
        if (this.i0) {
            return;
        }
        boolean equals = Objects.equals(this.a0, y00Var);
        se6 se6Var = this.m;
        if (!equals) {
            this.a0 = y00Var;
            m1(1, 3, y00Var);
            se6Var.c(20, new ex3(y00Var, (byte) 9));
        }
        y00 y00Var2 = this.a0;
        rqb rqbVar = this.l.h;
        rqbVar.getClass();
        qqb d = rqb.d();
        d.a = rqbVar.a.obtainMessage(31, z ? 1 : 0, 0, y00Var2);
        d.b();
        se6Var.b();
    }

    public final void i1() {
        TextureView textureView = this.X;
        j94 j94Var = this.w;
        if (textureView != null) {
            if (textureView.getSurfaceTextureListener() != j94Var) {
                zpd.f("ExoPlayerImpl", "SurfaceTextureListener already unset or replaced.");
            } else {
                this.X.setSurfaceTextureListener(null);
            }
            this.X = null;
        }
        SurfaceHolder surfaceHolder = this.V;
        if (surfaceHolder != null) {
            surfaceHolder.removeCallback(j94Var);
            this.V = null;
        }
    }

    @Override // uo8
    public final boolean j() {
        y1();
        return this.p0.b.c();
    }

    @Override // uo8
    public final void j0(pz6 pz6Var) {
        y1();
        pz6Var.getClass();
        if (pz6Var.equals(this.R)) {
            return;
        }
        this.R = pz6Var;
        this.m.e(15, new f94(this, (byte) 3));
    }

    public final void j1(int i, long j, boolean z) {
        y1();
        if (i != -1) {
            a7f.f(i >= 0);
            a2c a2cVar = this.p0.a;
            if (a2cVar.p() || i < a2cVar.o()) {
                zc3 zc3Var = this.s;
                if (!zc3Var.r) {
                    ok Q = zc3Var.Q();
                    zc3Var.r = true;
                    zc3Var.V(Q, -1, new ow2(Q, (byte) 15));
                }
                this.J++;
                if (j()) {
                    zpd.f("ExoPlayerImpl", "seekTo ignored because an ad is playing");
                    v94 v94Var = new v94(this.p0);
                    v94Var.a(1);
                    o94 o94Var = this.k.b;
                    o94Var.j.e(new x24(o94Var, v94Var, (byte) 7));
                    return;
                }
                eo8 eo8Var = this.p0;
                int i2 = eo8Var.e;
                if (i2 == 3 || (i2 == 4 && !a2cVar.p())) {
                    eo8Var = this.p0.h(2);
                }
                int l0 = l0();
                eo8 d1 = d1(eo8Var, a2cVar, e1(a2cVar, i, j));
                this.l.h.c(3, new x94(a2cVar, i, gmc.T(j))).b();
                w1(d1, 0, true, 1, W0(d1), l0, z);
            }
        }
    }

    @Override // uo8
    public final boolean k() {
        return h() == 3 && s() && v0() == 0;
    }

    @Override // uo8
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

    @Override // uo8
    public final void l() {
        V(true);
    }

    @Override // uo8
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
        a2c y0 = y0();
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

    @Override // uo8
    public final long m() {
        a2c y0 = y0();
        if (y0.p()) {
            return -9223372036854775807L;
        }
        int l0 = l0();
        z1c z1cVar = this.a;
        if (y0.m(l0, z1cVar, 0L).e == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return (gmc.E(z1cVar.f) - z1cVar.e) - Y();
    }

    @Override // uo8
    public final boolean m0(int i) {
        y1();
        return this.P.a(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void m1(int i, int i2, Object obj) {
        for (ei0 ei0Var : this.g) {
            if (i == -1 || ei0Var.b == i) {
                dp8 U0 = U0(ei0Var);
                a7f.p(!U0.f);
                U0.c = i2;
                a7f.p(!U0.f);
                U0.d = obj;
                U0.b();
            }
        }
        for (ei0 ei0Var2 : this.h) {
            if (ei0Var2 != null && (i == -1 || ei0Var2.b == i)) {
                dp8 U02 = U0(ei0Var2);
                a7f.p(!U02.f);
                U02.c = i2;
                a7f.p(!U02.f);
                U02.d = obj;
                U02.b();
            }
        }
    }

    @Override // uo8
    public final long n() {
        y1();
        return gmc.i0(W0(this.p0));
    }

    @Override // uo8
    public final void n0(int i) {
        y1();
        if (this.H != i) {
            this.H = i;
            this.l.h.b(11, i, 0).b();
            te teVar = new te(i, (byte) 3);
            se6 se6Var = this.m;
            se6Var.c(8, teVar);
            u1();
            se6Var.b();
        }
    }

    public final void n1(bi0 bi0Var, boolean z) {
        y1();
        List singletonList = Collections.singletonList(bi0Var);
        y1();
        o1(-1, -9223372036854775807L, singletonList, z);
    }

    @Override // uo8
    public final long o() {
        y1();
        return gmc.i0(this.p0.r);
    }

    @Override // uo8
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
            i67 i67Var = new i67((bi0) list.get(i3), this.q);
            arrayList2.add(i67Var);
            arrayList.add(i3, new l94(i67Var.b, i67Var.a));
        }
        this.O = this.O.a().b(0, arrayList2.size());
        ip8 ip8Var = new ip8(arrayList, this.O);
        boolean p = ip8Var.p();
        int i4 = ip8Var.g;
        if (!p && i >= i4) {
            throw new fm2();
        }
        if (z) {
            j2 = -9223372036854775807L;
            i2 = ip8Var.a(this.I);
        } else if (i == -1) {
            i2 = X0;
            j2 = n;
        } else {
            i2 = i;
            j2 = j;
        }
        eo8 d1 = d1(this.p0, ip8Var, e1(ip8Var, i2, j2));
        int i5 = d1.e;
        if (i5 == 1) {
            i5 = 1;
        } else {
            if (!ip8Var.p()) {
                if (i2 != -1) {
                    if (i2 < i4) {
                        i5 = 2;
                    }
                }
            }
            i5 = 4;
        }
        eo8 c1 = c1(d1, i5);
        this.l.h.c(17, new t94(arrayList2, this.O, i2, gmc.T(j2))).b();
        w1(c1, 0, (this.p0.b.a.equals(c1.b.a) || this.p0.a.p()) ? false : true, 4, W0(c1), -1, false);
    }

    @Override // uo8
    public final void p(int i, long j) {
        j1(i, j, false);
    }

    @Override // uo8
    public final void p0(so8 so8Var) {
        y1();
        so8Var.getClass();
        se6 se6Var = this.m;
        if (se6Var.i) {
            a7f.p(Thread.currentThread() == se6Var.a);
        }
        CopyOnWriteArraySet copyOnWriteArraySet = se6Var.d;
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            re6 re6Var = (re6) it.next();
            if (re6Var.a.equals(so8Var)) {
                qe6 qe6Var = se6Var.c;
                re6Var.d = true;
                if (qe6Var != null && re6Var.c) {
                    re6Var.c = false;
                    qe6Var.e(re6Var.a, re6Var.b.f());
                }
                copyOnWriteArraySet.remove(re6Var);
            }
        }
    }

    public final void p1(v7a v7aVar) {
        y1();
        if (v7aVar == null) {
            v7aVar = v7a.f;
        }
        if (this.N.equals(v7aVar)) {
            return;
        }
        this.N = v7aVar;
        this.l.h.c(5, v7aVar).b();
    }

    @Override // uo8
    public final qo8 q() {
        y1();
        return this.P;
    }

    @Override // uo8
    public final void q0(hz6 hz6Var) {
        N0(wu5.u(hz6Var));
    }

    public final void q1(Surface surface) {
        Surface surface2 = this.T;
        boolean z = true;
        boolean z2 = (surface2 == null || surface2 == surface) ? false : true;
        long j = z2 ? this.B : -9223372036854775807L;
        y94 y94Var = this.l;
        if (!y94Var.a0 && y94Var.r.getThread().isAlive()) {
            eu2 eu2Var = new eu2(y94Var.F);
            y94Var.h.c(30, new Pair(surface, eu2Var)).b();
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
        t1(new a94(2, new ks2("Detaching surface timed out."), 1003));
    }

    @Override // uo8
    public final void r(hz6 hz6Var, long j) {
        T(wu5.u(hz6Var), 0, j);
    }

    @Override // uo8
    public final void r0(List list, int i, int i2) {
        y1();
        a7f.f(i >= 0 && i2 >= i);
        ArrayList arrayList = this.p;
        int size = arrayList.size();
        if (i > size) {
            return;
        }
        int min = Math.min(i2, size);
        if (min - i == list.size()) {
            for (int i3 = i; i3 < min; i3++) {
                if (((l94) arrayList.get(i3)).b.k.a((hz6) list.get(i3 - i))) {
                }
            }
            this.J++;
            rqb rqbVar = this.l.h;
            rqbVar.getClass();
            qqb d = rqb.d();
            d.a = rqbVar.a.obtainMessage(27, i, min, list);
            d.b();
            for (int i4 = i; i4 < min; i4++) {
                l94 l94Var = (l94) arrayList.get(i4);
                a2c a2cVar = l94Var.c;
                hz6 hz6Var = (hz6) list.get(i4 - i);
                l94Var.c = a2cVar instanceof l2c ? new l2c(((l2c) a2cVar).e, hz6Var) : new l2c(a2cVar, hz6Var);
            }
            w1(this.p0.j(new ip8(arrayList, this.O)), 0, false, 4, -9223372036854775807L, -1, false);
            return;
        }
        ArrayList T0 = T0(list);
        if (!this.p0.a.p()) {
            eo8 h1 = h1(R0(this.p0, min, T0), i, min);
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

    @Override // uo8
    public final boolean s() {
        y1();
        return this.p0.l;
    }

    @Override // uo8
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
            zpd.f("ExoPlayerImpl", "Replacing existing SurfaceTextureListener.");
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

    @Override // uo8
    public final void stop() {
        y1();
        t1(null);
        uu5 uu5Var = wu5.b;
        this.e0 = new i73(this.p0.s, fi9.e);
    }

    @Override // uo8
    public final void t() {
        P(0, ConnectionsManager.DEFAULT_DATACENTER_ID);
    }

    @Override // uo8
    public final void t0(int i, int i2, int i3) {
        y1();
        a7f.f(i >= 0 && i <= i2 && i3 >= 0);
        ArrayList arrayList = this.p;
        int size = arrayList.size();
        int min = Math.min(i2, size);
        int min2 = Math.min(i3, size - (min - i));
        if (i >= size || i == min || i == min2) {
            return;
        }
        a2c y0 = y0();
        this.J++;
        gmc.S(i, min, min2, arrayList);
        wta wtaVar = this.O;
        wtaVar.getClass();
        this.O = wtaVar;
        ip8 ip8Var = new ip8(arrayList, this.O);
        eo8 eo8Var = this.p0;
        eo8 d1 = d1(eo8Var, ip8Var, Y0(y0, ip8Var, X0(eo8Var), V0(this.p0)));
        wta wtaVar2 = this.O;
        y94 y94Var = this.l;
        y94Var.getClass();
        y94Var.h.c(19, new u94(i, min, min2, wtaVar2)).b();
        w1(d1, 0, false, 5, -9223372036854775807L, -1, false);
    }

    public final void t1(a94 a94Var) {
        eo8 eo8Var = this.p0;
        eo8 c = eo8Var.c(eo8Var.b);
        c.q = c.s;
        c.r = 0L;
        eo8 c1 = c1(c, 1);
        if (a94Var != null) {
            c1 = c1.f(a94Var);
        }
        this.J++;
        this.l.h.a(6).b();
        w1(c1, 0, false, 5, -9223372036854775807L, -1, false);
    }

    @Override // uo8
    public final hz6 u() {
        a2c y0 = y0();
        if (y0.p()) {
            return null;
        }
        return y0.m(l0(), this.a, 0L).b;
    }

    @Override // uo8
    public final boolean u0() {
        a2c y0 = y0();
        return !y0.p() && y0.m(l0(), this.a, 0L).h;
    }

    public final void u1() {
        qo8 qo8Var = this.P;
        String str = gmc.a;
        o94 o94Var = this.f;
        boolean j = o94Var.j();
        boolean c0 = o94Var.c0();
        boolean b1 = o94Var.b1();
        boolean a1 = o94Var.a1();
        boolean P0 = o94Var.P0();
        boolean u0 = o94Var.u0();
        boolean p = o94Var.y0().p();
        po8 po8Var = new po8();
        po8Var.a.c(this.c.a);
        boolean z = !j;
        po8Var.a(4, z);
        boolean z2 = false;
        po8Var.a(5, c0 && !j);
        po8Var.a(6, b1 && !j);
        po8Var.a(7, !p && (b1 || !P0 || c0) && !j);
        po8Var.a(8, a1 && !j);
        po8Var.a(9, !p && (a1 || (P0 && u0)) && !j);
        po8Var.a(10, z);
        po8Var.a(11, c0 && !j);
        if (c0 && !j) {
            z2 = true;
        }
        po8Var.a(12, z2);
        qo8 b = po8Var.b();
        this.P = b;
        if (b.equals(qo8Var)) {
            return;
        }
        this.m.c(13, new f94(this, (byte) 2));
    }

    @Override // uo8
    public final void v(boolean z) {
        y1();
        if (this.I != z) {
            this.I = z;
            this.l.h.b(12, z ? 1 : 0, 0).b();
            g94 g94Var = new g94((byte) 0, z);
            se6 se6Var = this.m;
            se6Var.c(9, g94Var);
            u1();
            se6Var.b();
        }
    }

    @Override // uo8
    public final int v0() {
        y1();
        return this.p0.n;
    }

    public final void v1(int i, boolean z) {
        eo8 eo8Var = this.p0;
        int i2 = eo8Var.n;
        int i3 = (i2 != 1 || z) ? 0 : 1;
        if (eo8Var.l == z && i2 == i3 && eo8Var.m == i) {
            return;
        }
        this.J++;
        if (eo8Var.p) {
            eo8Var = eo8Var.a();
        }
        eo8 e = eo8Var.e(i, i3, z);
        this.l.h.b(1, z ? 1 : 0, (i3 << 4) | i).b();
        w1(e, 0, false, 5, -9223372036854775807L, -1, false);
    }

    @Override // uo8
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
        String str = gmc.a;
        long d = s3f.d(b0, 100L);
        return gmc.i(v0f.d((d == Long.MAX_VALUE || d == Long.MIN_VALUE) ? b0 / (duration / 100) : d / duration), 0, 100);
    }

    @Override // uo8
    public final void w0(List list) {
        Z(ConnectionsManager.DEFAULT_DATACENTER_ID, list);
    }

    public final void w1(final eo8 eo8Var, int i, boolean z, int i2, long j, int i3, boolean z2) {
        int i4;
        Pair pair;
        int i5;
        hz6 hz6Var;
        int i6;
        boolean z3;
        boolean z4;
        int i7;
        int i8;
        Object obj;
        hz6 hz6Var2;
        Object obj2;
        long j2;
        long j3;
        long j4;
        long Z0;
        Object obj3;
        hz6 hz6Var3;
        Object obj4;
        eo8 eo8Var2 = this.p0;
        this.p0 = eo8Var;
        if (!eo8Var.a.p()) {
            a7f.o(String.format(Locale.US, "periodUid %s not found in timeline %s with size %d", eo8Var.b.a, eo8Var.a.getClass().getName(), Integer.valueOf(eo8Var.a.o())), eo8Var.a.b(eo8Var.b.a) != -1);
        }
        boolean equals = eo8Var2.a.equals(eo8Var.a);
        z1c z1cVar = this.a;
        x1c x1cVar = this.o;
        a2c a2cVar = eo8Var2.a;
        w57 w57Var = eo8Var2.b;
        a2c a2cVar2 = eo8Var.a;
        w57 w57Var2 = eo8Var.b;
        if (a2cVar2.p() && a2cVar.p()) {
            pair = new Pair(Boolean.FALSE, -1);
            i4 = 0;
        } else {
            i4 = 0;
            if (a2cVar2.p() != a2cVar.p()) {
                pair = new Pair(Boolean.TRUE, 3);
            } else if (a2cVar.m(a2cVar.g(w57Var.a, x1cVar).c, z1cVar, 0L).a.equals(a2cVar2.m(a2cVar2.g(w57Var2.a, x1cVar).c, z1cVar, 0L).a)) {
                pair = (z && i2 == 0 && w57Var.d < w57Var2.d) ? new Pair(Boolean.TRUE, 0) : (z && i2 == 1 && z2) ? new Pair(Boolean.TRUE, 2) : new Pair(Boolean.FALSE, -1);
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
                    irb.a();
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
            hz6Var = !eo8Var.a.p() ? eo8Var.a.m(eo8Var.a.g(eo8Var.b.a, this.o).c, this.a, 0L).b : null;
            this.o0 = pz6.M;
        } else {
            hz6Var = null;
        }
        if (booleanValue || !eo8Var2.j.equals(eo8Var.j)) {
            nz6 a = this.o0.a();
            List list = eo8Var.j;
            for (int i9 = i4; i9 < list.size(); i9++) {
                hm7 hm7Var = (hm7) list.get(i9);
                int i10 = i4;
                while (true) {
                    fm7[] fm7VarArr = hm7Var.a;
                    if (i10 < fm7VarArr.length) {
                        fm7VarArr[i10].b(a);
                        i10++;
                    }
                }
            }
            this.o0 = new pz6(a);
        }
        pz6 S0 = S0();
        boolean equals2 = S0.equals(this.Q);
        this.Q = S0;
        int i11 = eo8Var2.l != eo8Var.l ? 1 : i4;
        int i12 = eo8Var2.e != eo8Var.e ? 1 : i4;
        if (i12 != 0 || i11 != 0) {
            x1();
        }
        int i13 = eo8Var2.g != eo8Var.g ? 1 : i4;
        if (!equals) {
            this.m.c(i4, new c61(eo8Var, i));
        }
        if (z) {
            x1c x1cVar2 = new x1c();
            if (eo8Var2.a.p()) {
                i6 = i11;
                z3 = equals2;
                z4 = booleanValue;
                i7 = i3;
                i8 = i7;
                obj = null;
                hz6Var2 = null;
                obj2 = null;
            } else {
                Object obj5 = eo8Var2.b.a;
                eo8Var2.a.g(obj5, x1cVar2);
                int i14 = x1cVar2.c;
                int b = eo8Var2.a.b(obj5);
                i6 = i11;
                z3 = equals2;
                z4 = booleanValue;
                obj = eo8Var2.a.m(i14, this.a, 0L).a;
                hz6Var2 = this.a.b;
                obj2 = obj5;
                i7 = i14;
                i8 = b;
            }
            w57 w57Var3 = eo8Var2.b;
            if (i2 == 0) {
                boolean c = w57Var3.c();
                w57 w57Var4 = eo8Var2.b;
                if (c) {
                    j4 = x1cVar2.a(w57Var4.b, w57Var4.c);
                    Z0 = Z0(eo8Var2);
                } else if (w57Var4.e != -1) {
                    j4 = Z0(this.p0);
                    Z0 = j4;
                } else {
                    j2 = x1cVar2.e;
                    j3 = x1cVar2.d;
                    j4 = j2 + j3;
                    Z0 = j4;
                }
            } else if (w57Var3.c()) {
                j4 = eo8Var2.s;
                Z0 = Z0(eo8Var2);
            } else {
                j2 = x1cVar2.e;
                j3 = eo8Var2.s;
                j4 = j2 + j3;
                Z0 = j4;
            }
            long i0 = gmc.i0(j4);
            long i02 = gmc.i0(Z0);
            w57 w57Var5 = eo8Var2.b;
            to8 to8Var = new to8(obj, i7, hz6Var2, obj2, i8, i0, i02, w57Var5.b, w57Var5.c);
            z1c z1cVar2 = this.a;
            int l0 = l0();
            int A = A();
            if (this.p0.a.p()) {
                obj3 = null;
                hz6Var3 = null;
                obj4 = null;
            } else {
                eo8 eo8Var3 = this.p0;
                Object obj6 = eo8Var3.b.a;
                eo8Var3.a.g(obj6, this.o);
                A = this.p0.a.b(obj6);
                Object obj7 = this.p0.a.m(l0, z1cVar2, 0L).a;
                hz6Var3 = z1cVar2.b;
                obj4 = obj6;
                obj3 = obj7;
            }
            int i15 = A;
            long i03 = gmc.i0(j);
            long i04 = this.p0.b.c() ? gmc.i0(Z0(this.p0)) : i03;
            w57 w57Var6 = this.p0.b;
            this.m.c(11, new h94(i2, to8Var, new to8(obj3, l0, hz6Var3, obj4, i15, i03, i04, w57Var6.b, w57Var6.c)));
        } else {
            i6 = i11;
            z3 = equals2;
            z4 = booleanValue;
        }
        final byte b2 = 7;
        if (z4) {
            this.m.c(1, new qh(hz6Var, intValue, b2));
        }
        final byte b3 = 8;
        if (eo8Var2.f != eo8Var.f) {
            this.m.c(10, new pe6() { // from class: d94
                @Override // pe6
                public final void invoke(Object obj8) {
                    byte b4 = b2;
                    eo8 eo8Var4 = eo8Var;
                    so8 so8Var = (so8) obj8;
                    switch (b4) {
                        case 0:
                            so8Var.f(eo8Var4.g);
                            so8Var.o(eo8Var4.g);
                            break;
                        case 1:
                            so8Var.H(eo8Var4.e, eo8Var4.l);
                            break;
                        case 2:
                            so8Var.t(eo8Var4.e);
                            break;
                        case 3:
                            so8Var.p(eo8Var4.m, eo8Var4.l);
                            break;
                        case 4:
                            so8Var.c(eo8Var4.n);
                            break;
                        case 5:
                            so8Var.P(eo8Var4.m());
                            break;
                        case 6:
                            so8Var.J(eo8Var4.o);
                            break;
                        case 7:
                            so8Var.E(eo8Var4.f);
                            break;
                        case 8:
                            so8Var.F(eo8Var4.f);
                            break;
                        default:
                            so8Var.z((ecc) eo8Var4.i.e);
                            break;
                    }
                }
            });
            if (eo8Var.f != null) {
                this.m.c(10, new pe6() { // from class: d94
                    @Override // pe6
                    public final void invoke(Object obj8) {
                        byte b4 = b3;
                        eo8 eo8Var4 = eo8Var;
                        so8 so8Var = (so8) obj8;
                        switch (b4) {
                            case 0:
                                so8Var.f(eo8Var4.g);
                                so8Var.o(eo8Var4.g);
                                break;
                            case 1:
                                so8Var.H(eo8Var4.e, eo8Var4.l);
                                break;
                            case 2:
                                so8Var.t(eo8Var4.e);
                                break;
                            case 3:
                                so8Var.p(eo8Var4.m, eo8Var4.l);
                                break;
                            case 4:
                                so8Var.c(eo8Var4.n);
                                break;
                            case 5:
                                so8Var.P(eo8Var4.m());
                                break;
                            case 6:
                                so8Var.J(eo8Var4.o);
                                break;
                            case 7:
                                so8Var.E(eo8Var4.f);
                                break;
                            case 8:
                                so8Var.F(eo8Var4.f);
                                break;
                            default:
                                so8Var.z((ecc) eo8Var4.i.e);
                                break;
                        }
                    }
                });
            }
        }
        ccc cccVar = eo8Var2.i;
        ccc cccVar2 = eo8Var.i;
        if (cccVar != cccVar2) {
            hg3 hg3Var = this.i;
            oy4 oy4Var = (oy4) cccVar2.f;
            hg3Var.getClass();
            hg3Var.c = oy4Var;
            final byte b4 = 9;
            this.m.c(2, new pe6() { // from class: d94
                @Override // pe6
                public final void invoke(Object obj8) {
                    byte b42 = b4;
                    eo8 eo8Var4 = eo8Var;
                    so8 so8Var = (so8) obj8;
                    switch (b42) {
                        case 0:
                            so8Var.f(eo8Var4.g);
                            so8Var.o(eo8Var4.g);
                            break;
                        case 1:
                            so8Var.H(eo8Var4.e, eo8Var4.l);
                            break;
                        case 2:
                            so8Var.t(eo8Var4.e);
                            break;
                        case 3:
                            so8Var.p(eo8Var4.m, eo8Var4.l);
                            break;
                        case 4:
                            so8Var.c(eo8Var4.n);
                            break;
                        case 5:
                            so8Var.P(eo8Var4.m());
                            break;
                        case 6:
                            so8Var.J(eo8Var4.o);
                            break;
                        case 7:
                            so8Var.E(eo8Var4.f);
                            break;
                        case 8:
                            so8Var.F(eo8Var4.f);
                            break;
                        default:
                            so8Var.z((ecc) eo8Var4.i.e);
                            break;
                    }
                }
            });
        }
        if (!z3) {
            this.m.c(14, new ex3(this.Q, b3));
        }
        if (i13 != 0) {
            final byte b5 = 0;
            this.m.c(3, new pe6() { // from class: d94
                @Override // pe6
                public final void invoke(Object obj8) {
                    byte b42 = b5;
                    eo8 eo8Var4 = eo8Var;
                    so8 so8Var = (so8) obj8;
                    switch (b42) {
                        case 0:
                            so8Var.f(eo8Var4.g);
                            so8Var.o(eo8Var4.g);
                            break;
                        case 1:
                            so8Var.H(eo8Var4.e, eo8Var4.l);
                            break;
                        case 2:
                            so8Var.t(eo8Var4.e);
                            break;
                        case 3:
                            so8Var.p(eo8Var4.m, eo8Var4.l);
                            break;
                        case 4:
                            so8Var.c(eo8Var4.n);
                            break;
                        case 5:
                            so8Var.P(eo8Var4.m());
                            break;
                        case 6:
                            so8Var.J(eo8Var4.o);
                            break;
                        case 7:
                            so8Var.E(eo8Var4.f);
                            break;
                        case 8:
                            so8Var.F(eo8Var4.f);
                            break;
                        default:
                            so8Var.z((ecc) eo8Var4.i.e);
                            break;
                    }
                }
            });
        }
        if (i12 != 0 || i6 != 0) {
            final byte b6 = 1;
            this.m.c(-1, new pe6() { // from class: d94
                @Override // pe6
                public final void invoke(Object obj8) {
                    byte b42 = b6;
                    eo8 eo8Var4 = eo8Var;
                    so8 so8Var = (so8) obj8;
                    switch (b42) {
                        case 0:
                            so8Var.f(eo8Var4.g);
                            so8Var.o(eo8Var4.g);
                            break;
                        case 1:
                            so8Var.H(eo8Var4.e, eo8Var4.l);
                            break;
                        case 2:
                            so8Var.t(eo8Var4.e);
                            break;
                        case 3:
                            so8Var.p(eo8Var4.m, eo8Var4.l);
                            break;
                        case 4:
                            so8Var.c(eo8Var4.n);
                            break;
                        case 5:
                            so8Var.P(eo8Var4.m());
                            break;
                        case 6:
                            so8Var.J(eo8Var4.o);
                            break;
                        case 7:
                            so8Var.E(eo8Var4.f);
                            break;
                        case 8:
                            so8Var.F(eo8Var4.f);
                            break;
                        default:
                            so8Var.z((ecc) eo8Var4.i.e);
                            break;
                    }
                }
            });
        }
        final byte b7 = 4;
        if (i12 != 0) {
            final byte b8 = 2;
            this.m.c(4, new pe6() { // from class: d94
                @Override // pe6
                public final void invoke(Object obj8) {
                    byte b42 = b8;
                    eo8 eo8Var4 = eo8Var;
                    so8 so8Var = (so8) obj8;
                    switch (b42) {
                        case 0:
                            so8Var.f(eo8Var4.g);
                            so8Var.o(eo8Var4.g);
                            break;
                        case 1:
                            so8Var.H(eo8Var4.e, eo8Var4.l);
                            break;
                        case 2:
                            so8Var.t(eo8Var4.e);
                            break;
                        case 3:
                            so8Var.p(eo8Var4.m, eo8Var4.l);
                            break;
                        case 4:
                            so8Var.c(eo8Var4.n);
                            break;
                        case 5:
                            so8Var.P(eo8Var4.m());
                            break;
                        case 6:
                            so8Var.J(eo8Var4.o);
                            break;
                        case 7:
                            so8Var.E(eo8Var4.f);
                            break;
                        case 8:
                            so8Var.F(eo8Var4.f);
                            break;
                        default:
                            so8Var.z((ecc) eo8Var4.i.e);
                            break;
                    }
                }
            });
        }
        final byte b9 = 5;
        if (i6 != 0 || eo8Var2.m != eo8Var.m) {
            final byte b10 = 3;
            this.m.c(5, new pe6() { // from class: d94
                @Override // pe6
                public final void invoke(Object obj8) {
                    byte b42 = b10;
                    eo8 eo8Var4 = eo8Var;
                    so8 so8Var = (so8) obj8;
                    switch (b42) {
                        case 0:
                            so8Var.f(eo8Var4.g);
                            so8Var.o(eo8Var4.g);
                            break;
                        case 1:
                            so8Var.H(eo8Var4.e, eo8Var4.l);
                            break;
                        case 2:
                            so8Var.t(eo8Var4.e);
                            break;
                        case 3:
                            so8Var.p(eo8Var4.m, eo8Var4.l);
                            break;
                        case 4:
                            so8Var.c(eo8Var4.n);
                            break;
                        case 5:
                            so8Var.P(eo8Var4.m());
                            break;
                        case 6:
                            so8Var.J(eo8Var4.o);
                            break;
                        case 7:
                            so8Var.E(eo8Var4.f);
                            break;
                        case 8:
                            so8Var.F(eo8Var4.f);
                            break;
                        default:
                            so8Var.z((ecc) eo8Var4.i.e);
                            break;
                    }
                }
            });
        }
        final byte b11 = 6;
        if (eo8Var2.n != eo8Var.n) {
            this.m.c(6, new pe6() { // from class: d94
                @Override // pe6
                public final void invoke(Object obj8) {
                    byte b42 = b7;
                    eo8 eo8Var4 = eo8Var;
                    so8 so8Var = (so8) obj8;
                    switch (b42) {
                        case 0:
                            so8Var.f(eo8Var4.g);
                            so8Var.o(eo8Var4.g);
                            break;
                        case 1:
                            so8Var.H(eo8Var4.e, eo8Var4.l);
                            break;
                        case 2:
                            so8Var.t(eo8Var4.e);
                            break;
                        case 3:
                            so8Var.p(eo8Var4.m, eo8Var4.l);
                            break;
                        case 4:
                            so8Var.c(eo8Var4.n);
                            break;
                        case 5:
                            so8Var.P(eo8Var4.m());
                            break;
                        case 6:
                            so8Var.J(eo8Var4.o);
                            break;
                        case 7:
                            so8Var.E(eo8Var4.f);
                            break;
                        case 8:
                            so8Var.F(eo8Var4.f);
                            break;
                        default:
                            so8Var.z((ecc) eo8Var4.i.e);
                            break;
                    }
                }
            });
        }
        if (eo8Var2.m() != eo8Var.m()) {
            this.m.c(7, new pe6() { // from class: d94
                @Override // pe6
                public final void invoke(Object obj8) {
                    byte b42 = b9;
                    eo8 eo8Var4 = eo8Var;
                    so8 so8Var = (so8) obj8;
                    switch (b42) {
                        case 0:
                            so8Var.f(eo8Var4.g);
                            so8Var.o(eo8Var4.g);
                            break;
                        case 1:
                            so8Var.H(eo8Var4.e, eo8Var4.l);
                            break;
                        case 2:
                            so8Var.t(eo8Var4.e);
                            break;
                        case 3:
                            so8Var.p(eo8Var4.m, eo8Var4.l);
                            break;
                        case 4:
                            so8Var.c(eo8Var4.n);
                            break;
                        case 5:
                            so8Var.P(eo8Var4.m());
                            break;
                        case 6:
                            so8Var.J(eo8Var4.o);
                            break;
                        case 7:
                            so8Var.E(eo8Var4.f);
                            break;
                        case 8:
                            so8Var.F(eo8Var4.f);
                            break;
                        default:
                            so8Var.z((ecc) eo8Var4.i.e);
                            break;
                    }
                }
            });
        }
        if (!eo8Var2.o.equals(eo8Var.o)) {
            this.m.c(12, new pe6() { // from class: d94
                @Override // pe6
                public final void invoke(Object obj8) {
                    byte b42 = b11;
                    eo8 eo8Var4 = eo8Var;
                    so8 so8Var = (so8) obj8;
                    switch (b42) {
                        case 0:
                            so8Var.f(eo8Var4.g);
                            so8Var.o(eo8Var4.g);
                            break;
                        case 1:
                            so8Var.H(eo8Var4.e, eo8Var4.l);
                            break;
                        case 2:
                            so8Var.t(eo8Var4.e);
                            break;
                        case 3:
                            so8Var.p(eo8Var4.m, eo8Var4.l);
                            break;
                        case 4:
                            so8Var.c(eo8Var4.n);
                            break;
                        case 5:
                            so8Var.P(eo8Var4.m());
                            break;
                        case 6:
                            so8Var.J(eo8Var4.o);
                            break;
                        case 7:
                            so8Var.E(eo8Var4.f);
                            break;
                        case 8:
                            so8Var.F(eo8Var4.f);
                            break;
                        default:
                            so8Var.z((ecc) eo8Var4.i.e);
                            break;
                    }
                }
            });
        }
        u1();
        this.m.b();
        if (eo8Var2.p != eo8Var.p) {
            Iterator it = this.n.iterator();
            while (it.hasNext()) {
                ((j94) it.next()).a.x1();
            }
        }
    }

    @Override // uo8
    public final long x() {
        y1();
        return this.n0;
    }

    @Override // uo8
    public final int x0() {
        y1();
        return this.H;
    }

    public final void x1() {
        int h = h();
        qv5 qv5Var = this.A;
        uyc uycVar = this.z;
        boolean z = false;
        if (h != 1) {
            if (h == 2 || h == 3) {
                y1();
                boolean z2 = this.p0.p;
                if (s() && !z2) {
                    z = true;
                }
                uycVar.b(z);
                qv5Var.a(s());
                return;
            }
            if (h != 4) {
                irb.a();
                return;
            }
        }
        uycVar.b(false);
        qv5Var.a(false);
    }

    @Override // uo8
    public final void y(so8 so8Var) {
        so8Var.getClass();
        this.m.a(so8Var);
    }

    @Override // uo8
    public final a2c y0() {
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
            String str = gmc.a;
            Locale locale = Locale.US;
            String k = o40.k("Player is accessed on the wrong thread.\nCurrent thread: '", name, "'\nExpected thread: '", name2, "'\nSee https://developer.android.com/guide/topics/media/issues/player-accessed-on-wrong-thread");
            if (this.f0) {
                irb.b(k);
            } else {
                zpd.g("ExoPlayerImpl", k, this.g0 ? null : new IllegalStateException());
                this.g0 = true;
            }
        }
    }

    @Override // uo8
    public final long z() {
        a2c y0 = y0();
        if (y0.p()) {
            return -9223372036854775807L;
        }
        return gmc.i0(y0.m(l0(), this.a, 0L).l);
    }

    @Override // uo8
    public final boolean z0() {
        y1();
        return false;
    }
}
