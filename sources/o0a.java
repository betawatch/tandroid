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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class o0a implements v01 {
    public final HandlerThread a;
    public final Handler b;
    public final r11 c;
    public final i0a d;
    public final g11 e;
    public q94 f;
    public n0a g;
    public boolean h;
    public boolean l;
    public float i = 1.0f;
    public final ArrayDeque j = new ArrayDeque();
    public long k = -1;
    public int m = -1;
    public final fz9 n = new fz9(this, 2);
    public boolean o = true;
    public long p = -1;
    public long q = -1;

    public o0a(int i, TLRPC.InputGroupCall inputGroupCall, int i2, i0a i0aVar) {
        this.d = i0aVar;
        HandlerThread handlerThread = new HandlerThread("RtmpStreamPlayer");
        this.a = handlerThread;
        handlerThread.start();
        this.b = new Handler(handlerThread.getLooper());
        this.c = new r11(i, inputGroupCall, i2, true, new wg2(this, (byte) 6), new tn9(this, (byte) 14));
        this.e = new g11(this, false);
    }

    @Override // v01
    public final void a(String str) {
        if (o21.a) {
            bg4.b("[RtmpStream] ".concat(str));
        }
    }

    @Override // v01
    public final void b(float f) {
        q94 q94Var = this.f;
        if (q94Var != null) {
            q94Var.b(new io8(f));
        }
    }

    @Override // v01
    public final void c(c11 c11Var) {
        int i;
        boolean z;
        fz6 fz6Var;
        ou3 x;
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
            x78 x78Var = new x78(new gy9((byte) 4), (byte) 21);
            Object obj = new Object();
            yhf yhfVar = new yhf((byte) 17);
            Uri parse = Uri.parse("tgstream://part/" + j);
            kz6 kz6Var = kz6.g;
            yy6 yy6Var = new yy6();
            bz6 bz6Var = new bz6();
            List list = Collections.EMPTY_LIST;
            wu5 wu5Var = yu5.b;
            ii9 ii9Var = ii9.e;
            dz6 dz6Var = new dz6();
            gz6 gz6Var = gz6.d;
            k7f.p(bz6Var.b == null || bz6Var.a != null);
            if (parse != null) {
                cz6 cz6Var = bz6Var.a != null ? new cz6(bz6Var) : null;
                z = false;
                fz6Var = new fz6(parse, null, cz6Var, null, list, null, ii9Var, -9223372036854775807L);
            } else {
                z = false;
                fz6Var = null;
            }
            kz6 kz6Var2 = new kz6("", new az6(yy6Var), fz6Var, new ez6(dz6Var), sz6.M, gz6Var);
            kz6Var2.b.getClass();
            boolean z2 = z;
            kz6Var2.b.getClass();
            cz6 cz6Var2 = kz6Var2.b.c;
            if (cz6Var2 == null) {
                x = ou3.u;
            } else {
                synchronized (obj) {
                    x = cz6Var2.equals(null) ? null : v37.x(cz6Var2);
                    x.getClass();
                }
            }
            j59 j59Var = new j59(kz6Var2, q61Var, x78Var, x, yhfVar, TLObject.FLAG_20, null);
            if (i2 != this.m) {
                StringBuilder sb = new StringBuilder("quality ");
                zu2.v(sb, this.m, " -> ", i2, " at ");
                sb.append(j);
                a(sb.toString());
                this.m = i2;
            }
            boolean isEmpty = arrayDeque.isEmpty();
            q94 q94Var = this.f;
            q94Var.y1();
            List singletonList = Collections.singletonList(j59Var);
            q94Var.y1();
            q94Var.Q0(q94Var.p.size(), singletonList);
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
        i0a i0aVar = this.d;
        if (i0aVar != null) {
            i0aVar.onRejoinRequested();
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
        h0a h0aVar = new h0a(this, runnable, (byte) 0);
        this.b.postDelayed(h0aVar, Math.max(0L, j));
        return new pe8((Object) this, (Object) h0aVar, (byte) 28);
    }

    public final void k(boolean z) {
        this.b.post(new hc8((byte) 9, (Object) this, z));
    }

    public final void l(n0a n0aVar, Runnable runnable) {
        if (this.b.post(new eq9((Object) this, (Object) n0aVar, (Object) runnable, (byte) 10)) || runnable == null) {
            return;
        }
        runnable.run();
    }

    @Override // v01
    public final void g(long j, int i, long j2) {
    }
}
