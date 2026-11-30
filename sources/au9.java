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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class au9 implements nz0 {
    public final HandlerThread a;
    public final Handler b;
    public final j01 c;
    public final ut9 d;
    public final yz0 e;
    public b74 f;
    public zt9 g;
    public boolean h;
    public boolean l;
    public float i = 1.0f;
    public final ArrayDeque j = new ArrayDeque();
    public long k = -1;
    public int m = -1;
    public final rs9 n = new rs9(this, 2);
    public boolean o = true;
    public long p = -1;
    public long q = -1;

    public au9(int i, TLRPC.InputGroupCall inputGroupCall, int i2, ut9 ut9Var) {
        this.d = ut9Var;
        HandlerThread handlerThread = new HandlerThread("RtmpStreamPlayer");
        this.a = handlerThread;
        handlerThread.start();
        this.b = new Handler(handlerThread.getLooper());
        this.c = new j01(i, inputGroupCall, i2, true, new ye2(this, (byte) 6), new ud9(this, (byte) 15));
        this.e = new yz0(this, false);
    }

    @Override // nz0
    public final void a(float f) {
        b74 b74Var = this.f;
        if (b74Var != null) {
            b74Var.c(new qh8(f));
        }
    }

    @Override // nz0
    public final void b(uz0 uz0Var) {
        int i;
        boolean z;
        eu6 eu6Var;
        zr3 x;
        ArrayDeque arrayDeque = this.j;
        if (this.f != null) {
            byte[] bArr = uz0Var.c;
            int i2 = uz0Var.b;
            long j = uz0Var.a;
            rc0 a = rc0.a(uz0Var.d, bArr);
            if (a == null || (i = a.c) <= 0) {
                c("bad part " + j);
                return;
            }
            byte[] bArr2 = uz0Var.c;
            int i3 = a.b;
            f51 f51Var = new f51(Arrays.copyOfRange(bArr2, i3, i + i3));
            t08 t08Var = new t08((Object) new q09((byte) 19), (byte) 22);
            Object obj = new Object();
            w9f w9fVar = new w9f((byte) 17);
            Uri parse = Uri.parse("tgstream://part/" + j);
            ju6 ju6Var = ju6.g;
            xt6 xt6Var = new xt6();
            au6 au6Var = new au6();
            List list = Collections.EMPTY_LIST;
            mp5 mp5Var = op5.b;
            rb9 rb9Var = rb9.e;
            cu6 cu6Var = new cu6();
            fu6 fu6Var = fu6.d;
            yye.p(au6Var.b == null || au6Var.a != null);
            if (parse != null) {
                bu6 bu6Var = au6Var.a != null ? new bu6(au6Var) : null;
                z = false;
                eu6Var = new eu6(parse, null, bu6Var, null, list, null, rb9Var, -9223372036854775807L);
            } else {
                z = false;
                eu6Var = null;
            }
            ju6 ju6Var2 = new ju6("", new zt6(xt6Var), eu6Var, new du6(cu6Var), ru6.M, fu6Var);
            ju6Var2.b.getClass();
            boolean z2 = z;
            ju6Var2.b.getClass();
            bu6 bu6Var2 = ju6Var2.b.c;
            if (bu6Var2 == null) {
                x = zr3.u;
            } else {
                synchronized (obj) {
                    x = bu6Var2.equals(null) ? null : vy6.x(bu6Var2);
                    x.getClass();
                }
            }
            ky8 ky8Var = new ky8(ju6Var2, f51Var, t08Var, x, w9fVar, TLObject.FLAG_20, null);
            if (i2 != this.m) {
                StringBuilder sb = new StringBuilder("quality ");
                ks2.w(sb, this.m, " -> ", i2, " at ");
                sb.append(j);
                c(sb.toString());
                this.m = i2;
            }
            boolean isEmpty = arrayDeque.isEmpty();
            b74 b74Var = this.f;
            b74Var.y1();
            List singletonList = Collections.singletonList(ky8Var);
            b74Var.y1();
            b74Var.Q0(b74Var.p.size(), singletonList);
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

    @Override // nz0
    public final void c(String str) {
        if (g11.a) {
            yc4.b("[RtmpStream] ".concat(str));
        }
    }

    @Override // nz0
    public final void d(long j) {
        if (this.f == null) {
            return;
        }
        this.j.clear();
        this.f.t();
        this.k = j;
    }

    @Override // nz0
    public final void e(ez0 ez0Var) {
        this.c.b(ez0Var);
    }

    @Override // nz0
    public final void f() {
        ut9 ut9Var = this.d;
        if (ut9Var != null) {
            ut9Var.onRejoinRequested();
        }
    }

    @Override // nz0
    public final long h() {
        return SystemClock.elapsedRealtime();
    }

    @Override // nz0
    public final vg i(rz0 rz0Var, qz0 qz0Var) {
        return this.c.a(rz0Var, qz0Var);
    }

    @Override // nz0
    public final mz0 j(Runnable runnable, long j) {
        tt9 tt9Var = new tt9(this, runnable, (byte) 0);
        this.b.postDelayed(tt9Var, Math.max(0L, j));
        return new ka8((Object) this, (Object) tt9Var, (byte) 27);
    }

    public final void k(boolean z) {
        this.b.post(new q58((byte) 9, (Object) this, z));
    }

    public final void l(zt9 zt9Var, Runnable runnable) {
        if (this.b.post(new hp9((Object) this, (Object) zt9Var, (Object) runnable, (byte) 6)) || runnable == null) {
            return;
        }
        runnable.run();
    }

    @Override // nz0
    public final void g(long j, int i, long j2) {
    }
}
