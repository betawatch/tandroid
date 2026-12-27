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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class l9a implements f21 {
    public final HandlerThread a;
    public final Handler b;
    public final c31 c;
    public final e9a d;
    public final q21 e;
    public td4 f;
    public k9a g;
    public boolean h;
    public boolean l;
    public float i = 1.0f;
    public final ArrayDeque j = new ArrayDeque();
    public long k = -1;
    public int m = -1;
    public final b8a n = new b8a(this, 2);
    public boolean o = true;
    public long p = -1;
    public long q = -1;

    public l9a(int i, TLRPC.InputGroupCall inputGroupCall, int i2, e9a e9aVar) {
        this.d = e9aVar;
        HandlerThread handlerThread = new HandlerThread("RtmpStreamPlayer");
        this.a = handlerThread;
        handlerThread.start();
        this.b = new Handler(handlerThread.getLooper());
        this.c = new c31(i, inputGroupCall, i2, true, new ui2(this, (byte) 5), new ui9((Object) this, (byte) 20));
        this.e = new q21(this, false);
    }

    @Override // f21
    public final void a(String str) {
        if (a41.a) {
            mk4.b("[RtmpStream] ".concat(str));
        }
    }

    @Override // f21
    public final void b(float f) {
        td4 td4Var = this.f;
        if (td4Var != null) {
            td4Var.a(new jw8(f));
        }
    }

    @Override // f21
    public final void c(m21 m21Var) {
        int i;
        boolean z;
        g67 g67Var;
        fy3 j;
        ArrayDeque arrayDeque = this.j;
        if (this.f != null) {
            byte[] bArr = m21Var.c;
            int i2 = m21Var.b;
            long j2 = m21Var.a;
            jf0 a = jf0.a(m21Var.d, bArr);
            if (a == null || (i = a.c) <= 0) {
                a("bad part " + j2);
                return;
            }
            byte[] bArr2 = m21Var.c;
            int i3 = a.b;
            b81 b81Var = new b81(Arrays.copyOfRange(bArr2, i3, i + i3));
            ha8 ha8Var = new ha8(new jv9((byte) 9), (byte) 27);
            Object obj = new Object();
            yhg yhgVar = new yhg();
            Uri parse = Uri.parse("tgstream://part/" + j2);
            l67 l67Var = l67.g;
            z57 z57Var = new z57();
            c67 c67Var = new c67();
            List list = Collections.EMPTY_LIST;
            vv4 vv4Var = t06.b;
            tq9 tq9Var = tq9.e;
            e67 e67Var = new e67();
            h67 h67Var = h67.d;
            i4h.q(c67Var.b == null || c67Var.a != null);
            if (parse != null) {
                d67 d67Var = c67Var.a != null ? new d67(c67Var) : null;
                z = false;
                g67Var = new g67(parse, null, d67Var, null, list, null, tq9Var, -9223372036854775807L);
            } else {
                z = false;
                g67Var = null;
            }
            l67 l67Var2 = new l67("", new b67(z57Var), g67Var, new f67(e67Var), t67.M, h67Var);
            l67Var2.b.getClass();
            boolean z2 = z;
            l67Var2.b.getClass();
            d67 d67Var2 = l67Var2.b.c;
            if (d67Var2 == null) {
                j = fy3.u;
            } else {
                synchronized (obj) {
                    j = d67Var2.equals(null) ? null : t63.j(d67Var2);
                    j.getClass();
                }
            }
            sd9 sd9Var = new sd9(l67Var2, b81Var, ha8Var, j, yhgVar, TLObject.FLAG_20, null);
            if (i2 != this.m) {
                StringBuilder sb = new StringBuilder("quality ");
                sw2.w(sb, this.m, " -> ", i2, " at ");
                sb.append(j2);
                a(sb.toString());
                this.m = i2;
            }
            boolean isEmpty = arrayDeque.isEmpty();
            td4 td4Var = this.f;
            td4Var.B1();
            List singletonList = Collections.singletonList(sd9Var);
            td4Var.B1();
            td4Var.Q0(td4Var.p.size(), singletonList);
            arrayDeque.addLast(Long.valueOf(j2));
            if (!isEmpty) {
                if (this.l) {
                    this.l = z2;
                    this.f.k1(arrayDeque.size() - 1, 0L, z2);
                    return;
                }
                return;
            }
            long j3 = this.k;
            long max = j3 >= 0 ? Math.max(0L, j3 - j2) : 0L;
            this.k = -1L;
            this.f.k1(z2 ? 1 : 0, max, z2);
            this.f.d();
        }
    }

    @Override // f21
    public final void d(long j) {
        if (this.f == null) {
            return;
        }
        this.j.clear();
        this.f.t();
        this.k = j;
    }

    @Override // f21
    public final void e(w11 w11Var) {
        this.c.b(w11Var);
    }

    @Override // f21
    public final void f() {
        e9a e9aVar = this.d;
        if (e9aVar != null) {
            e9aVar.onRejoinRequested();
        }
    }

    @Override // f21
    public final long h() {
        return SystemClock.elapsedRealtime();
    }

    @Override // f21
    public final qi i(j21 j21Var, i21 i21Var) {
        return this.c.a(j21Var, i21Var);
    }

    @Override // f21
    public final e21 j(Runnable runnable, long j) {
        d9a d9aVar = new d9a(this, runnable, (byte) 0);
        this.b.postDelayed(d9aVar, Math.max(0L, j));
        return new m6a((Object) this, (Object) d9aVar, (byte) 1);
    }

    public final void k(boolean z) {
        this.b.post(new vc8((byte) 9, (Object) this, z));
    }

    public final void l(k9a k9aVar, Runnable runnable) {
        if (this.b.post(new zc9(this, k9aVar, runnable, (byte) 18)) || runnable == null) {
            return;
        }
        runnable.run();
    }

    @Override // f21
    public final void g(long j, int i, long j2) {
    }
}
