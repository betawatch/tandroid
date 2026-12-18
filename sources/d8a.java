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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class d8a implements l11 {
    public final HandlerThread a;
    public final Handler b;
    public final h21 c;
    public final x7a d;
    public final w11 e;
    public vc4 f;
    public c8a g;
    public boolean h;
    public boolean l;
    public float i = 1.0f;
    public final ArrayDeque j = new ArrayDeque();
    public long k = -1;
    public int m = -1;
    public final u6a n = new u6a(this, 2);
    public boolean o = true;
    public long p = -1;
    public long q = -1;

    public d8a(int i, TLRPC.InputGroupCall inputGroupCall, int i2, x7a x7aVar) {
        this.d = x7aVar;
        HandlerThread handlerThread = new HandlerThread("RtmpStreamPlayer");
        this.a = handlerThread;
        handlerThread.start();
        this.b = new Handler(handlerThread.getLooper());
        this.c = new h21(i, inputGroupCall, i2, true, new zh2(this, (byte) 5), new dp9((Object) this, (byte) 16));
        this.e = new w11(this, false);
    }

    @Override // l11
    public final void a(String str) {
        if (g31.a) {
            pj4.b("[RtmpStream] ".concat(str));
        }
    }

    @Override // l11
    public final void b(float f) {
        vc4 vc4Var = this.f;
        if (vc4Var != null) {
            vc4Var.b(new bv8(f));
        }
    }

    @Override // l11
    public final void c(s11 s11Var) {
        int i;
        boolean z;
        b57 b57Var;
        dx3 l;
        ArrayDeque arrayDeque = this.j;
        if (this.f != null) {
            byte[] bArr = s11Var.c;
            int i2 = s11Var.b;
            long j = s11Var.a;
            le0 a = le0.a(s11Var.d, bArr);
            if (a == null || (i = a.c) <= 0) {
                a("bad part " + j);
                return;
            }
            byte[] bArr2 = s11Var.c;
            int i3 = a.b;
            h71 h71Var = new h71(Arrays.copyOfRange(bArr2, i3, i + i3));
            td8 td8Var = new td8(new xt9((byte) 9), (byte) 23);
            Object obj = new Object();
            ewe eweVar = new ewe();
            Uri parse = Uri.parse("tgstream://part/" + j);
            g57 g57Var = g57.g;
            u47 u47Var = new u47();
            x47 x47Var = new x47();
            List list = Collections.EMPTY_LIST;
            xu4 xu4Var = uz5.b;
            hp9 hp9Var = hp9.e;
            z47 z47Var = new z47();
            c57 c57Var = c57.d;
            nif.q(x47Var.b == null || x47Var.a != null);
            if (parse != null) {
                y47 y47Var = x47Var.a != null ? new y47(x47Var) : null;
                z = false;
                b57Var = new b57(parse, null, y47Var, null, list, null, hp9Var, -9223372036854775807L);
            } else {
                z = false;
                b57Var = null;
            }
            g57 g57Var2 = new g57("", new w47(u47Var), b57Var, new a57(z47Var), o57.M, c57Var);
            g57Var2.b.getClass();
            boolean z2 = z;
            g57Var2.b.getClass();
            y47 y47Var2 = g57Var2.b.c;
            if (y47Var2 == null) {
                l = dx3.u;
            } else {
                synchronized (obj) {
                    l = y47Var2.equals(null) ? null : re3.l(y47Var2);
                    l.getClass();
                }
            }
            ec9 ec9Var = new ec9(g57Var2, h71Var, td8Var, l, eweVar, TLObject.FLAG_20, null);
            if (i2 != this.m) {
                StringBuilder sb = new StringBuilder("quality ");
                xv2.w(sb, this.m, " -> ", i2, " at ");
                sb.append(j);
                a(sb.toString());
                this.m = i2;
            }
            boolean isEmpty = arrayDeque.isEmpty();
            vc4 vc4Var = this.f;
            vc4Var.B1();
            List singletonList = Collections.singletonList(ec9Var);
            vc4Var.B1();
            vc4Var.Q0(vc4Var.p.size(), singletonList);
            arrayDeque.addLast(Long.valueOf(j));
            if (!isEmpty) {
                if (this.l) {
                    this.l = z2;
                    this.f.k1(arrayDeque.size() - 1, 0L, z2);
                    return;
                }
                return;
            }
            long j2 = this.k;
            long max = j2 >= 0 ? Math.max(0L, j2 - j) : 0L;
            this.k = -1L;
            this.f.k1(z2 ? 1 : 0, max, z2);
            this.f.d();
        }
    }

    @Override // l11
    public final void d(long j) {
        if (this.f == null) {
            return;
        }
        this.j.clear();
        this.f.t();
        this.k = j;
    }

    @Override // l11
    public final void e(c11 c11Var) {
        this.c.b(c11Var);
    }

    @Override // l11
    public final void f() {
        x7a x7aVar = this.d;
        if (x7aVar != null) {
            x7aVar.onRejoinRequested();
        }
    }

    @Override // l11
    public final long h() {
        return SystemClock.elapsedRealtime();
    }

    @Override // l11
    public final rh i(p11 p11Var, o11 o11Var) {
        return this.c.a(p11Var, o11Var);
    }

    @Override // l11
    public final k11 j(Runnable runnable, long j) {
        w7a w7aVar = new w7a(this, runnable, (byte) 0);
        this.b.postDelayed(w7aVar, Math.max(0L, j));
        return new kk8((Object) this, (Object) w7aVar, (byte) 29);
    }

    public final void k(boolean z) {
        this.b.post(new lb8((byte) 9, (Object) this, z));
    }

    public final void l(c8a c8aVar, Runnable runnable) {
        if (this.b.post(new es9(this, c8aVar, runnable, (byte) 13)) || runnable == null) {
            return;
        }
        runnable.run();
    }

    @Override // l11
    public final void g(long j, int i, long j2) {
    }
}
