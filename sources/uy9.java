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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class uy9 implements q01 {
    public final HandlerThread a;
    public final Handler b;
    public final m11 c;
    public final oy9 d;
    public final b11 e;
    public x84 f;
    public ty9 g;
    public boolean h;
    public boolean l;
    public float i = 1.0f;
    public final ArrayDeque j = new ArrayDeque();
    public long k = -1;
    public int m = -1;
    public final jx9 n = new jx9(this, 2);
    public boolean o = true;
    public long p = -1;
    public long q = -1;

    public uy9(int i, TLRPC.InputGroupCall inputGroupCall, int i2, oy9 oy9Var) {
        this.d = oy9Var;
        HandlerThread handlerThread = new HandlerThread("RtmpStreamPlayer");
        this.a = handlerThread;
        handlerThread.start();
        this.b = new Handler(handlerThread.getLooper());
        this.c = new m11(i, inputGroupCall, i2, true, new kg2(this, (byte) 6), new am9(this, (byte) 14));
        this.e = new b11(this, false);
    }

    @Override // q01
    public final void a(String str) {
        if (j21.a) {
            if4.b("[RtmpStream] ".concat(str));
        }
    }

    @Override // q01
    public final void b(float f) {
        x84 x84Var = this.f;
        if (x84Var != null) {
            x84Var.c(new im8(f));
        }
    }

    @Override // q01
    public final void c(x01 x01Var) {
        int i;
        boolean z;
        ox6 ox6Var;
        wt3 y;
        ArrayDeque arrayDeque = this.j;
        if (this.f != null) {
            byte[] bArr = x01Var.c;
            int i2 = x01Var.b;
            long j = x01Var.a;
            ud0 a = ud0.a(x01Var.d, bArr);
            if (a == null || (i = a.c) <= 0) {
                a("bad part " + j);
                return;
            }
            byte[] bArr2 = x01Var.c;
            int i3 = a.b;
            i61 i61Var = new i61(Arrays.copyOfRange(bArr2, i3, i + i3));
            z58 z58Var = new z58(new kw9((byte) 3), (byte) 21);
            Object obj = new Object();
            lff lffVar = new lff((byte) 17);
            Uri parse = Uri.parse("tgstream://part/" + j);
            tx6 tx6Var = tx6.g;
            hx6 hx6Var = new hx6();
            kx6 kx6Var = new kx6();
            List list = Collections.EMPTY_LIST;
            ws5 ws5Var = ys5.b;
            ig9 ig9Var = ig9.e;
            mx6 mx6Var = new mx6();
            px6 px6Var = px6.d;
            u4f.p(kx6Var.b == null || kx6Var.a != null);
            if (parse != null) {
                lx6 lx6Var = kx6Var.a != null ? new lx6(kx6Var) : null;
                z = false;
                ox6Var = new ox6(parse, null, lx6Var, null, list, null, ig9Var, -9223372036854775807L);
            } else {
                z = false;
                ox6Var = null;
            }
            tx6 tx6Var2 = new tx6("", new jx6(hx6Var), ox6Var, new nx6(mx6Var), by6.M, px6Var);
            tx6Var2.b.getClass();
            boolean z2 = z;
            tx6Var2.b.getClass();
            lx6 lx6Var2 = tx6Var2.b.c;
            if (lx6Var2 == null) {
                y = wt3.u;
            } else {
                synchronized (obj) {
                    y = lx6Var2.equals(null) ? null : f27.y(lx6Var2);
                    y.getClass();
                }
            }
            e39 e39Var = new e39(tx6Var2, i61Var, z58Var, y, lffVar, TLObject.FLAG_20, null);
            if (i2 != this.m) {
                StringBuilder sb = new StringBuilder("quality ");
                gu2.v(sb, this.m, " -> ", i2, " at ");
                sb.append(j);
                a(sb.toString());
                this.m = i2;
            }
            boolean isEmpty = arrayDeque.isEmpty();
            x84 x84Var = this.f;
            x84Var.y1();
            List singletonList = Collections.singletonList(e39Var);
            x84Var.y1();
            x84Var.Q0(x84Var.p.size(), singletonList);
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

    @Override // q01
    public final void d(long j) {
        if (this.f == null) {
            return;
        }
        this.j.clear();
        this.f.t();
        this.k = j;
    }

    @Override // q01
    public final void e(h01 h01Var) {
        this.c.b(h01Var);
    }

    @Override // q01
    public final void f() {
        oy9 oy9Var = this.d;
        if (oy9Var != null) {
            oy9Var.onRejoinRequested();
        }
    }

    @Override // q01
    public final long h() {
        return SystemClock.elapsedRealtime();
    }

    @Override // q01
    public final kh i(u01 u01Var, t01 t01Var) {
        return this.c.a(u01Var, t01Var);
    }

    @Override // q01
    public final p01 j(Runnable runnable, long j) {
        ny9 ny9Var = new ny9(this, runnable, (byte) 0);
        this.b.postDelayed(ny9Var, Math.max(0L, j));
        return new bf8((Object) this, (Object) ny9Var, (byte) 26);
    }

    public final void k(boolean z) {
        this.b.post(new ga8((byte) 9, (Object) this, z));
    }

    public final void l(ty9 ty9Var, Runnable runnable) {
        if (this.b.post(new et9(this, ty9Var, runnable, (byte) 7)) || runnable == null) {
            return;
        }
        runnable.run();
    }

    @Override // q01
    public final void g(long j, int i, long j2) {
    }
}
