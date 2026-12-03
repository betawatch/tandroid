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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class bx9 implements l01 {
    public final HandlerThread a;
    public final Handler b;
    public final h11 c;
    public final vw9 d;
    public final w01 e;
    public u84 f;
    public ax9 g;
    public boolean h;
    public boolean l;
    public float i = 1.0f;
    public final ArrayDeque j = new ArrayDeque();
    public long k = -1;
    public int m = -1;
    public final rv9 n = new rv9(this, 2);
    public boolean o = true;
    public long p = -1;
    public long q = -1;

    public bx9(int i, TLRPC.InputGroupCall inputGroupCall, int i2, vw9 vw9Var) {
        this.d = vw9Var;
        HandlerThread handlerThread = new HandlerThread("RtmpStreamPlayer");
        this.a = handlerThread;
        handlerThread.start();
        this.b = new Handler(handlerThread.getLooper());
        this.c = new h11(i, inputGroupCall, i2, true, new gg2(this, (byte) 6), new jk9(this, (byte) 14));
        this.e = new w01(this, false);
    }

    @Override // l01
    public final void a(float f) {
        u84 u84Var = this.f;
        if (u84Var != null) {
            u84Var.c(new uk8(f));
        }
    }

    @Override // l01
    public final void b(s01 s01Var) {
        int i;
        boolean z;
        yw6 yw6Var;
        rt3 A;
        ArrayDeque arrayDeque = this.j;
        if (this.f != null) {
            byte[] bArr = s01Var.c;
            int i2 = s01Var.b;
            long j = s01Var.a;
            pd0 a = pd0.a(s01Var.d, bArr);
            if (a == null || (i = a.c) <= 0) {
                c("bad part " + j);
                return;
            }
            byte[] bArr2 = s01Var.c;
            int i3 = a.b;
            d61 d61Var = new d61(Arrays.copyOfRange(bArr2, i3, i + i3));
            i48 i48Var = new i48(new zf8((byte) 29), (byte) 21);
            Object obj = new Object();
            qdf qdfVar = new qdf((byte) 17);
            Uri parse = Uri.parse("tgstream://part/" + j);
            dx6 dx6Var = dx6.g;
            rw6 rw6Var = new rw6();
            uw6 uw6Var = new uw6();
            List list = Collections.EMPTY_LIST;
            is5 is5Var = ks5.b;
            te9 te9Var = te9.e;
            ww6 ww6Var = new ww6();
            zw6 zw6Var = zw6.d;
            v2f.p(uw6Var.b == null || uw6Var.a != null);
            if (parse != null) {
                vw6 vw6Var = uw6Var.a != null ? new vw6(uw6Var) : null;
                z = false;
                yw6Var = new yw6(parse, null, vw6Var, null, list, null, te9Var, -9223372036854775807L);
            } else {
                z = false;
                yw6Var = null;
            }
            dx6 dx6Var2 = new dx6("", new tw6(rw6Var), yw6Var, new xw6(ww6Var), lx6.M, zw6Var);
            dx6Var2.b.getClass();
            boolean z2 = z;
            dx6Var2.b.getClass();
            vw6 vw6Var2 = dx6Var2.b.c;
            if (vw6Var2 == null) {
                A = rt3.u;
            } else {
                synchronized (obj) {
                    A = vw6Var2.equals(null) ? null : p17.A(vw6Var2);
                    A.getClass();
                }
            }
            o19 o19Var = new o19(dx6Var2, d61Var, i48Var, A, qdfVar, TLObject.FLAG_20, null);
            if (i2 != this.m) {
                StringBuilder sb = new StringBuilder("quality ");
                zt2.w(sb, this.m, " -> ", i2, " at ");
                sb.append(j);
                c(sb.toString());
                this.m = i2;
            }
            boolean isEmpty = arrayDeque.isEmpty();
            u84 u84Var = this.f;
            u84Var.y1();
            List singletonList = Collections.singletonList(o19Var);
            u84Var.y1();
            u84Var.Q0(u84Var.p.size(), singletonList);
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

    @Override // l01
    public final void c(String str) {
        if (e21.a) {
            ve4.b("[RtmpStream] ".concat(str));
        }
    }

    @Override // l01
    public final void d(long j) {
        if (this.f == null) {
            return;
        }
        this.j.clear();
        this.f.t();
        this.k = j;
    }

    @Override // l01
    public final void e(c01 c01Var) {
        this.c.b(c01Var);
    }

    @Override // l01
    public final void f() {
        vw9 vw9Var = this.d;
        if (vw9Var != null) {
            vw9Var.onRejoinRequested();
        }
    }

    @Override // l01
    public final long h() {
        return SystemClock.elapsedRealtime();
    }

    @Override // l01
    public final eh i(p01 p01Var, o01 o01Var) {
        return this.c.a(p01Var, o01Var);
    }

    @Override // l01
    public final k01 j(Runnable runnable, long j) {
        uw9 uw9Var = new uw9(this, runnable, (byte) 0);
        this.b.postDelayed(uw9Var, Math.max(0L, j));
        return new md8((Object) this, (Object) uw9Var, (byte) 27);
    }

    public final void k(boolean z) {
        this.b.post(new r88((byte) 9, (Object) this, z));
    }

    public final void l(ax9 ax9Var, Runnable runnable) {
        if (this.b.post(new is9((Object) this, (Object) ax9Var, (Object) runnable, (byte) 6)) || runnable == null) {
            return;
        }
        runnable.run();
    }

    @Override // l01
    public final void g(long j, int i, long j2) {
    }
}
