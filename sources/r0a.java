// default package

import android.net.Uri;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class r0a implements v01 {
    public final HandlerThread a;
    public final Handler b;
    public final r11 c;
    public final l0a d;
    public final g11 e;
    public r94 f;
    public q0a g;
    public boolean h;
    public boolean l;
    public float i = 1.0f;
    public final ArrayDeque j = new ArrayDeque();
    public long k = -1;
    public int m = -1;
    public final iz9 n = new iz9(this, 2);
    public boolean o = true;
    public long p = -1;
    public long q = -1;

    public r0a(int i, TLRPC.InputGroupCall inputGroupCall, int i2, l0a l0aVar) {
        this.d = l0aVar;
        HandlerThread handlerThread = new HandlerThread("RtmpStreamPlayer");
        this.a = handlerThread;
        handlerThread.start();
        this.b = new Handler(handlerThread.getLooper());
        this.c = new r11(i, inputGroupCall, i2, true, new wg2(this, (byte) 6), new wn9(this, (byte) 14));
        this.e = new g11(this, false);
    }

    @Override // v01
    public final void a(String str) {
        if (o21.a) {
            cg4.b("[RtmpStream] ".concat(str));
        }
    }

    @Override // v01
    public final void b(float f) {
        r94 r94Var = this.f;
        if (r94Var != null) {
            r94Var.b(new lo8(f));
        }
    }

    @Override // v01
    public final void c(c11 c11Var) {
        int i;
        boolean z;
        iz6 iz6Var;
        pu3 x;
        ArrayDeque arrayDeque = this.j;
        if (this.f != null) {
            byte[] bArr = c11Var.c;
            int i2 = c11Var.b;
            long j = c11Var.a;
            ae0 a = ae0.a(c11Var.d, bArr);
            if (a == null || (i = a.c) <= 0) {
                a("bad part " + j);
                return;
            }
            byte[] bArr2 = c11Var.c;
            int i3 = a.b;
            q61 q61Var = new q61(Arrays.copyOfRange(bArr2, i3, i + i3));
            a88 a88Var = new a88(new jy9((byte) 4), (byte) 21);
            Object obj = new Object();
            cif cifVar = new cif((byte) 17);
            Uri parse = Uri.parse("tgstream://part/" + j);
            nz6 nz6Var = nz6.g;
            bz6 bz6Var = new bz6();
            ez6 ez6Var = new ez6();
            List list = Collections.EMPTY_LIST;
            zu5 zu5Var = bv5.b;
            li9 li9Var = li9.e;
            gz6 gz6Var = new gz6();
            jz6 jz6Var = jz6.d;
            o7f.p(ez6Var.b == null || ez6Var.a != null);
            if (parse != null) {
                fz6 fz6Var = ez6Var.a != null ? new fz6(ez6Var) : null;
                z = false;
                iz6Var = new iz6(parse, null, fz6Var, null, list, null, li9Var, -9223372036854775807L);
            } else {
                z = false;
                iz6Var = null;
            }
            nz6 nz6Var2 = new nz6("", new dz6(bz6Var), iz6Var, new hz6(gz6Var), vz6.M, jz6Var);
            nz6Var2.b.getClass();
            boolean z2 = z;
            nz6Var2.b.getClass();
            fz6 fz6Var2 = nz6Var2.b.c;
            if (fz6Var2 == null) {
                x = pu3.u;
            } else {
                synchronized (obj) {
                    x = fz6Var2.equals(null) ? null : y37.x(fz6Var2);
                    x.getClass();
                }
            }
            m59 m59Var = new m59(nz6Var2, q61Var, a88Var, x, cifVar, TLObject.FLAG_20, null);
            if (i2 != this.m) {
                StringBuilder sb = new StringBuilder("quality ");
                zu2.v(sb, this.m, " -> ", i2, " at ");
                sb.append(j);
                a(sb.toString());
                this.m = i2;
            }
            boolean isEmpty = arrayDeque.isEmpty();
            r94 r94Var = this.f;
            r94Var.y1();
            List singletonList = Collections.singletonList(m59Var);
            r94Var.y1();
            r94Var.Q0(r94Var.p.size(), singletonList);
            arrayDeque.addLast(Long.valueOf(j));
            if (!isEmpty) {
                if (this.l) {
                    this.l = z2;
                    this.f.j1(arrayDeque.size() - 1, 0L, z2);
                    return;
                }
                return;
            }
            long j2 = this.k;
            long max = j2 >= 0 ? Math.max(0L, j2 - j) : 0L;
            this.k = -1L;
            this.f.j1(z2 ? 1 : 0, max, z2);
            this.f.a();
        }
    }

    @Override // v01
    public final void d(long j) {
        if (this.f == null) {
            return;
        }
        this.j.clear();
        this.f.t();
        this.k = j;
    }

    @Override // v01
    public final void e(m01 m01Var) {
        this.c.b(m01Var);
    }

    @Override // v01
    public final void f() {
        l0a l0aVar = this.d;
        if (l0aVar != null) {
            l0aVar.onRejoinRequested();
        }
    }

    @Override // v01
    public final long h() {
        return SystemClock.elapsedRealtime();
    }

    @Override // v01
    public final qh i(z01 z01Var, y01 y01Var) {
        return this.c.a(z01Var, y01Var);
    }

    @Override // v01
    public final u01 j(Runnable runnable, long j) {
        k0a k0aVar = new k0a(this, runnable, (byte) 0);
        this.b.postDelayed(k0aVar, Math.max(0L, j));
        return new se8((Object) this, (Object) k0aVar, (byte) 28);
    }

    public final void k(boolean z) {
        this.b.post(new kc8((byte) 9, (Object) this, z));
    }

    public final void l(q0a q0aVar, Runnable runnable) {
        if (this.b.post(new hq9((Object) this, (Object) q0aVar, (Object) runnable, (byte) 10)) || runnable == null) {
            return;
        }
        runnable.run();
    }

    @Override // v01
    public final void g(long j, int i, long j2) {
    }
}
