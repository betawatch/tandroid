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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class m8a implements e21 {
    public final HandlerThread a;
    public final Handler b;
    public final b31 c;
    public final f8a d;
    public final p21 e;
    public sd4 f;
    public l8a g;
    public boolean h;
    public boolean l;
    public float i = 1.0f;
    public final ArrayDeque j = new ArrayDeque();
    public long k = -1;
    public int m = -1;
    public final c7a n = new c7a(this, 2);
    public boolean o = true;
    public long p = -1;
    public long q = -1;

    public m8a(int i, TLRPC.InputGroupCall inputGroupCall, int i2, f8a f8aVar) {
        this.d = f8aVar;
        HandlerThread handlerThread = new HandlerThread("RtmpStreamPlayer");
        this.a = handlerThread;
        handlerThread.start();
        this.b = new Handler(handlerThread.getLooper());
        this.c = new b31(i, inputGroupCall, i2, true, new ti2(this, (byte) 5), new uj9((Object) this, (byte) 18));
        this.e = new p21(this, false);
    }

    @Override // e21
    public final void a(String str) {
        if (z31.a) {
            lk4.b("[RtmpStream] ".concat(str));
        }
    }

    @Override // e21
    public final void b(float f) {
        sd4 sd4Var = this.f;
        if (sd4Var != null) {
            sd4Var.a(new jv8(f));
        }
    }

    @Override // e21
    public final void c(l21 l21Var) {
        int i;
        boolean z;
        s57 s57Var;
        ey3 j;
        ArrayDeque arrayDeque = this.j;
        if (this.f != null) {
            byte[] bArr = l21Var.c;
            int i2 = l21Var.b;
            long j2 = l21Var.a;
            jf0 a = jf0.a(l21Var.d, bArr);
            if (a == null || (i = a.c) <= 0) {
                a("bad part " + j2);
                return;
            }
            byte[] bArr2 = l21Var.c;
            int i3 = a.b;
            a81 a81Var = new a81(Arrays.copyOfRange(bArr2, i3, i + i3));
            yb8 yb8Var = new yb8(new ku9((byte) 9), (byte) 25);
            Object obj = new Object();
            jgg jggVar = new jgg();
            Uri parse = Uri.parse("tgstream://part/" + j2);
            x57 x57Var = x57.g;
            l57 l57Var = new l57();
            o57 o57Var = new o57();
            List list = Collections.EMPTY_LIST;
            uv4 uv4Var = r06.b;
            up9 up9Var = up9.e;
            q57 q57Var = new q57();
            t57 t57Var = t57.d;
            v2h.q(o57Var.b == null || o57Var.a != null);
            if (parse != null) {
                p57 p57Var = o57Var.a != null ? new p57(o57Var) : null;
                z = false;
                s57Var = new s57(parse, null, p57Var, null, list, null, up9Var, -9223372036854775807L);
            } else {
                z = false;
                s57Var = null;
            }
            x57 x57Var2 = new x57("", new n57(l57Var), s57Var, new r57(q57Var), f67.M, t57Var);
            x57Var2.b.getClass();
            boolean z2 = z;
            x57Var2.b.getClass();
            p57 p57Var2 = x57Var2.b.c;
            if (p57Var2 == null) {
                j = ey3.u;
            } else {
                synchronized (obj) {
                    j = p57Var2.equals(null) ? null : s63.j(p57Var2);
                    j.getClass();
                }
            }
            sc9 sc9Var = new sc9(x57Var2, a81Var, yb8Var, j, jggVar, TLObject.FLAG_20, null);
            if (i2 != this.m) {
                StringBuilder sb = new StringBuilder("quality ");
                rw2.w(sb, this.m, " -> ", i2, " at ");
                sb.append(j2);
                a(sb.toString());
                this.m = i2;
            }
            boolean isEmpty = arrayDeque.isEmpty();
            sd4 sd4Var = this.f;
            sd4Var.B1();
            List singletonList = Collections.singletonList(sc9Var);
            sd4Var.B1();
            sd4Var.Q0(sd4Var.p.size(), singletonList);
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

    @Override // e21
    public final void d(long j) {
        if (this.f == null) {
            return;
        }
        this.j.clear();
        this.f.t();
        this.k = j;
    }

    @Override // e21
    public final void e(v11 v11Var) {
        this.c.b(v11Var);
    }

    @Override // e21
    public final void f() {
        f8a f8aVar = this.d;
        if (f8aVar != null) {
            f8aVar.onRejoinRequested();
        }
    }

    @Override // e21
    public final long h() {
        return SystemClock.elapsedRealtime();
    }

    @Override // e21
    public final qi i(i21 i21Var, h21 h21Var) {
        return this.c.a(i21Var, h21Var);
    }

    @Override // e21
    public final d21 j(Runnable runnable, long j) {
        e8a e8aVar = new e8a(this, runnable, (byte) 0);
        this.b.postDelayed(e8aVar, Math.max(0L, j));
        return new m5a((Object) this, (Object) e8aVar, (byte) 1);
    }

    public final void k(boolean z) {
        this.b.post(new hj8((byte) 8, (Object) this, z));
    }

    public final void l(l8a l8aVar, Runnable runnable) {
        if (this.b.post(new dg9((Object) this, (Object) l8aVar, (Object) runnable, (byte) 17)) || runnable == null) {
            return;
        }
        runnable.run();
    }

    @Override // e21
    public final void g(long j, int i, long j2) {
    }
}
