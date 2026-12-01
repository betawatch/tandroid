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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class lw9 implements yz0 {
    public final HandlerThread a;
    public final Handler b;
    public final u01 c;
    public final fw9 d;
    public final j01 e;
    public z74 f;
    public kw9 g;
    public boolean h;
    public boolean l;
    public float i = 1.0f;
    public final ArrayDeque j = new ArrayDeque();
    public long k = -1;
    public int m = -1;
    public final av9 n = new av9(this, 2);
    public boolean o = true;
    public long p = -1;
    public long q = -1;

    public lw9(int i, TLRPC.InputGroupCall inputGroupCall, int i2, fw9 fw9Var) {
        this.d = fw9Var;
        HandlerThread handlerThread = new HandlerThread("RtmpStreamPlayer");
        this.a = handlerThread;
        handlerThread.start();
        this.b = new Handler(handlerThread.getLooper());
        this.c = new u01(i, inputGroupCall, i2, true, new sf2(this, (byte) 6), new fg9(this, (byte) 15));
        this.e = new j01(this, false);
    }

    @Override // yz0
    public final void a(float f) {
        z74 z74Var = this.f;
        if (z74Var != null) {
            z74Var.c(new ck8(f));
        }
    }

    @Override // yz0
    public final void b(f01 f01Var) {
        int i;
        cc3 cc3Var;
        ew6 ew6Var;
        cc3 A;
        xs3 xs3Var;
        ArrayDeque arrayDeque = this.j;
        if (this.f != null) {
            byte[] bArr = f01Var.c;
            int i2 = f01Var.b;
            long j = f01Var.a;
            bd0 a = bd0.a(f01Var.d, bArr);
            if (a == null || (i = a.c) <= 0) {
                c("bad part " + j);
                return;
            }
            byte[] bArr2 = f01Var.c;
            int i3 = a.b;
            q51 q51Var = new q51(Arrays.copyOfRange(bArr2, i3, i + i3));
            d38 d38Var = new d38(new dw9((byte) 0), (byte) 22);
            Object obj = new Object();
            qcf qcfVar = new qcf((byte) 17);
            Uri parse = Uri.parse("tgstream://part/" + j);
            jw6 jw6Var = jw6.g;
            xv6 xv6Var = new xv6();
            aw6 aw6Var = new aw6();
            List list = Collections.EMPTY_LIST;
            nr5 nr5Var = pr5.b;
            ce9 ce9Var = ce9.e;
            cw6 cw6Var = new cw6();
            fw6 fw6Var = fw6.d;
            x1f.p(aw6Var.b == null || aw6Var.a != null);
            if (parse != null) {
                bw6 bw6Var = aw6Var.a != null ? new bw6(aw6Var) : null;
                cc3Var = null;
                ew6Var = new ew6(parse, null, bw6Var, null, list, null, ce9Var, -9223372036854775807L);
            } else {
                cc3Var = null;
                ew6Var = null;
            }
            jw6 jw6Var2 = new jw6("", new zv6(xv6Var), ew6Var, new dw6(cw6Var), rw6.M, fw6Var);
            jw6Var2.b.getClass();
            jw6Var2.b.getClass();
            bw6 bw6Var2 = jw6Var2.b.c;
            if (bw6Var2 == null) {
                xs3Var = xs3.u;
            } else {
                synchronized (obj) {
                    A = !bw6Var2.equals(cc3Var) ? v07.A(bw6Var2) : cc3Var;
                    A.getClass();
                }
                xs3Var = A;
            }
            w09 w09Var = new w09(jw6Var2, q51Var, d38Var, xs3Var, qcfVar, TLObject.FLAG_20, null);
            if (i2 != this.m) {
                StringBuilder sb = new StringBuilder("quality ");
                et2.v(sb, this.m, " -> ", i2, " at ");
                sb.append(j);
                c(sb.toString());
                this.m = i2;
            }
            boolean isEmpty = arrayDeque.isEmpty();
            z74 z74Var = this.f;
            z74Var.y1();
            List singletonList = Collections.singletonList(w09Var);
            z74Var.y1();
            z74Var.Q0(z74Var.p.size(), singletonList);
            arrayDeque.addLast(Long.valueOf(j));
            if (!isEmpty) {
                if (this.l) {
                    this.l = false;
                    this.f.j1(arrayDeque.size() - 1, 0L, false);
                    return;
                }
                return;
            }
            long j2 = this.k;
            long max = j2 >= 0 ? Math.max(0L, j2 - j) : 0L;
            this.k = -1L;
            this.f.j1(0, max, false);
            this.f.a();
        }
    }

    @Override // yz0
    public final void c(String str) {
        if (r11.a) {
            ae4.b("[RtmpStream] ".concat(str));
        }
    }

    @Override // yz0
    public final void d(long j) {
        if (this.f == null) {
            return;
        }
        this.j.clear();
        this.f.t();
        this.k = j;
    }

    @Override // yz0
    public final void e(pz0 pz0Var) {
        this.c.b(pz0Var);
    }

    @Override // yz0
    public final void f() {
        fw9 fw9Var = this.d;
        if (fw9Var != null) {
            fw9Var.onRejoinRequested();
        }
    }

    @Override // yz0
    public final long h() {
        return SystemClock.elapsedRealtime();
    }

    @Override // yz0
    public final vg i(c01 c01Var, b01 b01Var) {
        return this.c.a(c01Var, b01Var);
    }

    @Override // yz0
    public final xz0 j(Runnable runnable, long j) {
        ew9 ew9Var = new ew9(this, runnable, (byte) 0);
        this.b.postDelayed(ew9Var, Math.max(0L, j));
        return new vc8((Object) this, (Object) ew9Var, (byte) 27);
    }

    public final void k(boolean z) {
        this.b.post(new a88((byte) 9, (Object) this, z));
    }

    public final void l(kw9 kw9Var, Runnable runnable) {
        if (this.b.post(new os9((Object) this, (Object) kw9Var, (Object) runnable, (byte) 5)) || runnable == null) {
            return;
        }
        runnable.run();
    }

    @Override // yz0
    public final void g(long j, int i, long j2) {
    }
}
