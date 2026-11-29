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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ku9 implements m01 {
    public final HandlerThread a;
    public final Handler b;
    public final i11 c;
    public final eu9 d;
    public final x01 e;
    public v74 f;
    public ju9 g;
    public boolean h;
    public boolean l;
    public float i = 1.0f;
    public final ArrayDeque j = new ArrayDeque();
    public long k = -1;
    public int m = -1;
    public final zs9 n = new zs9(this, 2);
    public boolean o = true;
    public long p = -1;
    public long q = -1;

    public ku9(int i, TLRPC.InputGroupCall inputGroupCall, int i2, eu9 eu9Var) {
        this.d = eu9Var;
        HandlerThread handlerThread = new HandlerThread("RtmpStreamPlayer");
        this.a = handlerThread;
        handlerThread.start();
        this.b = new Handler(handlerThread.getLooper());
        this.c = new i11(i, inputGroupCall, i2, true, new vf2(this, (byte) 6), new y89((Object) this, (byte) 17));
        this.e = new x01(this, false);
    }

    @Override // m01
    public final void a(float f) {
        v74 v74Var = this.f;
        if (v74Var != null) {
            v74Var.c(new zh8(f));
        }
    }

    @Override // m01
    public final void b(t01 t01Var) {
        int i;
        boolean z;
        yu6 yu6Var;
        xs3 y;
        ArrayDeque arrayDeque = this.j;
        if (this.f != null) {
            byte[] bArr = t01Var.c;
            int i2 = t01Var.b;
            long j = t01Var.a;
            rd0 a = rd0.a(t01Var.d, bArr);
            if (a == null || (i = a.c) <= 0) {
                c("bad part " + j);
                return;
            }
            byte[] bArr2 = t01Var.c;
            int i3 = a.b;
            e61 e61Var = new e61(Arrays.copyOfRange(bArr2, i3, i + i3));
            ez7 ez7Var = new ez7(new vr8((byte) 25), (byte) 24);
            Object obj = new Object();
            iaf iafVar = new iaf((byte) 17);
            Uri parse = Uri.parse("tgstream://part/" + j);
            dv6 dv6Var = dv6.g;
            ru6 ru6Var = new ru6();
            uu6 uu6Var = new uu6();
            List list = Collections.EMPTY_LIST;
            iq5 iq5Var = kq5.b;
            bc9 bc9Var = bc9.e;
            wu6 wu6Var = new wu6();
            zu6 zu6Var = zu6.d;
            kze.p(uu6Var.b == null || uu6Var.a != null);
            if (parse != null) {
                vu6 vu6Var = uu6Var.a != null ? new vu6(uu6Var) : null;
                z = false;
                yu6Var = new yu6(parse, null, vu6Var, null, list, null, bc9Var, -9223372036854775807L);
            } else {
                z = false;
                yu6Var = null;
            }
            dv6 dv6Var2 = new dv6("", new tu6(ru6Var), yu6Var, new xu6(wu6Var), lv6.M, zu6Var);
            dv6Var2.b.getClass();
            boolean z2 = z;
            dv6Var2.b.getClass();
            vu6 vu6Var2 = dv6Var2.b.c;
            if (vu6Var2 == null) {
                y = xs3.u;
            } else {
                synchronized (obj) {
                    y = vu6Var2.equals(null) ? null : oz6.y(vu6Var2);
                    y.getClass();
                }
            }
            ty8 ty8Var = new ty8(dv6Var2, e61Var, ez7Var, y, iafVar, TLObject.FLAG_20, null);
            if (i2 != this.m) {
                StringBuilder sb = new StringBuilder("quality ");
                ht2.w(sb, this.m, " -> ", i2, " at ");
                sb.append(j);
                c(sb.toString());
                this.m = i2;
            }
            boolean isEmpty = arrayDeque.isEmpty();
            v74 v74Var = this.f;
            v74Var.y1();
            List singletonList = Collections.singletonList(ty8Var);
            v74Var.y1();
            v74Var.Q0(v74Var.p.size(), singletonList);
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

    @Override // m01
    public final void c(String str) {
        if (f21.a) {
            fd4.b("[RtmpStream] ".concat(str));
        }
    }

    @Override // m01
    public final void d(long j) {
        if (this.f == null) {
            return;
        }
        this.j.clear();
        this.f.t();
        this.k = j;
    }

    @Override // m01
    public final void e(d01 d01Var) {
        this.c.b(d01Var);
    }

    @Override // m01
    public final void f() {
        eu9 eu9Var = this.d;
        if (eu9Var != null) {
            eu9Var.onRejoinRequested();
        }
    }

    @Override // m01
    public final long h() {
        return SystemClock.elapsedRealtime();
    }

    @Override // m01
    public final wh i(q01 q01Var, p01 p01Var) {
        return this.c.a(q01Var, p01Var);
    }

    @Override // m01
    public final l01 j(Runnable runnable, long j) {
        du9 du9Var = new du9(this, runnable, (byte) 0);
        this.b.postDelayed(du9Var, Math.max(0L, j));
        return new va8((Object) this, (Object) du9Var, (byte) 27);
    }

    public final void k(boolean z) {
        this.b.post(new z58((byte) 9, (Object) this, z));
    }

    public final void l(ju9 ju9Var, Runnable runnable) {
        if (this.b.post(new cu9((Object) this, (Object) ju9Var, (Object) runnable, (byte) 0)) || runnable == null) {
            return;
        }
        runnable.run();
    }

    @Override // m01
    public final void g(long j, int i, long j2) {
    }
}
