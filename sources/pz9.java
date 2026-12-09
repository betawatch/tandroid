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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class pz9 implements v01 {
    public final HandlerThread a;
    public final Handler b;
    public final r11 c;
    public final jz9 d;
    public final g11 e;
    public b94 f;
    public oz9 g;
    public boolean h;
    public boolean l;
    public float i = 1.0f;
    public final ArrayDeque j = new ArrayDeque();
    public long k = -1;
    public int m = -1;
    public final gy9 n = new gy9(this, 2);
    public boolean o = true;
    public long p = -1;
    public long q = -1;

    public pz9(int i, TLRPC.InputGroupCall inputGroupCall, int i2, jz9 jz9Var) {
        this.d = jz9Var;
        HandlerThread handlerThread = new HandlerThread("RtmpStreamPlayer");
        this.a = handlerThread;
        handlerThread.start();
        this.b = new Handler(handlerThread.getLooper());
        this.c = new r11(i, inputGroupCall, i2, true, new og2(this, (byte) 6), new qj9(this, (byte) 15));
        this.e = new g11(this, false);
    }

    @Override // v01
    public final void a(String str) {
        if (o21.a) {
            mf4.b("[RtmpStream] ".concat(str));
        }
    }

    @Override // v01
    public final void b(float f) {
        b94 b94Var = this.f;
        if (b94Var != null) {
            b94Var.c(new pn8(f));
        }
    }

    @Override // v01
    public final void c(c11 c11Var) {
        int i;
        boolean z;
        ty6 ty6Var;
        au3 A;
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
            p68 p68Var = new p68(new gx9((byte) 3), (byte) 22);
            Object obj = new Object();
            egf egfVar = new egf((byte) 17);
            Uri parse = Uri.parse("tgstream://part/" + j);
            yy6 yy6Var = yy6.g;
            my6 my6Var = new my6();
            py6 py6Var = new py6();
            List list = Collections.EMPTY_LIST;
            au5 au5Var = cu5.b;
            mh9 mh9Var = mh9.e;
            ry6 ry6Var = new ry6();
            uy6 uy6Var = uy6.d;
            p5f.p(py6Var.b == null || py6Var.a != null);
            if (parse != null) {
                qy6 qy6Var = py6Var.a != null ? new qy6(py6Var) : null;
                z = false;
                ty6Var = new ty6(parse, null, qy6Var, null, list, null, mh9Var, -9223372036854775807L);
            } else {
                z = false;
                ty6Var = null;
            }
            yy6 yy6Var2 = new yy6("", new oy6(my6Var), ty6Var, new sy6(ry6Var), gz6.M, uy6Var);
            yy6Var2.b.getClass();
            boolean z2 = z;
            yy6Var2.b.getClass();
            qy6 qy6Var2 = yy6Var2.b.c;
            if (qy6Var2 == null) {
                A = au3.u;
            } else {
                synchronized (obj) {
                    A = qy6Var2.equals(null) ? null : j37.A(qy6Var2);
                    A.getClass();
                }
            }
            p49 p49Var = new p49(yy6Var2, n61Var, p68Var, A, egfVar, TLObject.FLAG_20, null);
            if (i2 != this.m) {
                StringBuilder sb = new StringBuilder("quality ");
                lu2.v(sb, this.m, " -> ", i2, " at ");
                sb.append(j);
                a(sb.toString());
                this.m = i2;
            }
            boolean isEmpty = arrayDeque.isEmpty();
            b94 b94Var = this.f;
            b94Var.y1();
            List singletonList = Collections.singletonList(p49Var);
            b94Var.y1();
            b94Var.Q0(b94Var.p.size(), singletonList);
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
        jz9 jz9Var = this.d;
        if (jz9Var != null) {
            jz9Var.onRejoinRequested();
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
        iz9 iz9Var = new iz9(this, runnable, (byte) 0);
        this.b.postDelayed(iz9Var, Math.max(0L, j));
        return new gg8((Object) this, (Object) iz9Var, (byte) 26);
    }

    public final void k(boolean z) {
        this.b.post(new lb8((byte) 9, (Object) this, z));
    }

    public final void l(oz9 oz9Var, Runnable runnable) {
        if (this.b.post(new zt9(this, oz9Var, runnable, (byte) 7)) || runnable == null) {
            return;
        }
        runnable.run();
    }

    @Override // v01
    public final void g(long j, int i, long j2) {
    }
}
