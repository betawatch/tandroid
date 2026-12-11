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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class gz9 implements v01 {
    public final HandlerThread a;
    public final Handler b;
    public final r11 c;
    public final az9 d;
    public final g11 e;
    public a94 f;
    public fz9 g;
    public boolean h;
    public boolean l;
    public float i = 1.0f;
    public final ArrayDeque j = new ArrayDeque();
    public long k = -1;
    public int m = -1;
    public final xx9 n = new xx9(this, 2);
    public boolean o = true;
    public long p = -1;
    public long q = -1;

    public gz9(int i, TLRPC.InputGroupCall inputGroupCall, int i2, az9 az9Var) {
        this.d = az9Var;
        HandlerThread handlerThread = new HandlerThread("RtmpStreamPlayer");
        this.a = handlerThread;
        handlerThread.start();
        this.b = new Handler(handlerThread.getLooper());
        this.c = new r11(i, inputGroupCall, i2, true, new ng2(this, (byte) 6), new hj9(this, (byte) 15));
        this.e = new g11(this, false);
    }

    @Override // v01
    public final void a(String str) {
        if (o21.a) {
            lf4.b("[RtmpStream] ".concat(str));
        }
    }

    @Override // v01
    public final void b(float f) {
        a94 a94Var = this.f;
        if (a94Var != null) {
            a94Var.c(new fn8(f));
        }
    }

    @Override // v01
    public final void c(c11 c11Var) {
        int i;
        boolean z;
        hy6 hy6Var;
        yt3 A;
        ArrayDeque arrayDeque = this.j;
        if (this.f != null) {
            byte[] bArr = c11Var.c;
            int i2 = c11Var.b;
            long j = c11Var.a;
            zd0 a = zd0.a(c11Var.d, bArr);
            if (a == null || (i = a.c) <= 0) {
                a("bad part " + j);
                return;
            }
            byte[] bArr2 = c11Var.c;
            int i3 = a.b;
            n61 n61Var = new n61(Arrays.copyOfRange(bArr2, i3, i + i3));
            e68 e68Var = new e68(new xw9((byte) 3), (byte) 22);
            Object obj = new Object();
            wff wffVar = new wff((byte) 17);
            Uri parse = Uri.parse("tgstream://part/" + j);
            my6 my6Var = my6.g;
            ay6 ay6Var = new ay6();
            dy6 dy6Var = new dy6();
            List list = Collections.EMPTY_LIST;
            zt5 zt5Var = bu5.b;
            dh9 dh9Var = dh9.e;
            fy6 fy6Var = new fy6();
            iy6 iy6Var = iy6.d;
            g5f.p(dy6Var.b == null || dy6Var.a != null);
            if (parse != null) {
                ey6 ey6Var = dy6Var.a != null ? new ey6(dy6Var) : null;
                z = false;
                hy6Var = new hy6(parse, null, ey6Var, null, list, null, dh9Var, -9223372036854775807L);
            } else {
                z = false;
                hy6Var = null;
            }
            my6 my6Var2 = new my6("", new cy6(ay6Var), hy6Var, new gy6(fy6Var), uy6.M, iy6Var);
            my6Var2.b.getClass();
            boolean z2 = z;
            my6Var2.b.getClass();
            ey6 ey6Var2 = my6Var2.b.c;
            if (ey6Var2 == null) {
                A = yt3.u;
            } else {
                synchronized (obj) {
                    A = ey6Var2.equals(null) ? null : x27.A(ey6Var2);
                    A.getClass();
                }
            }
            e49 e49Var = new e49(my6Var2, n61Var, e68Var, A, wffVar, TLObject.FLAG_20, null);
            if (i2 != this.m) {
                StringBuilder sb = new StringBuilder("quality ");
                ku2.v(sb, this.m, " -> ", i2, " at ");
                sb.append(j);
                a(sb.toString());
                this.m = i2;
            }
            boolean isEmpty = arrayDeque.isEmpty();
            a94 a94Var = this.f;
            a94Var.y1();
            List singletonList = Collections.singletonList(e49Var);
            a94Var.y1();
            a94Var.Q0(a94Var.p.size(), singletonList);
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
        az9 az9Var = this.d;
        if (az9Var != null) {
            az9Var.onRejoinRequested();
        }
    }

    @Override // v01
    public final long h() {
        return SystemClock.elapsedRealtime();
    }

    @Override // v01
    public final ph i(z01 z01Var, y01 y01Var) {
        return this.c.a(z01Var, y01Var);
    }

    @Override // v01
    public final u01 j(Runnable runnable, long j) {
        zy9 zy9Var = new zy9(this, runnable, (byte) 0);
        this.b.postDelayed(zy9Var, Math.max(0L, j));
        return new ld8((Object) this, (Object) zy9Var, (byte) 27);
    }

    public final void k(boolean z) {
        this.b.post(new cb8((byte) 9, (Object) this, z));
    }

    public final void l(fz9 fz9Var, Runnable runnable) {
        if (this.b.post(new ep9((Object) this, (Object) fz9Var, (Object) runnable, (byte) 8)) || runnable == null) {
            return;
        }
        runnable.run();
    }

    @Override // v01
    public final void g(long j, int i, long j2) {
    }
}
