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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class l0a implements v01 {
    public final HandlerThread a;
    public final Handler b;
    public final r11 c;
    public final f0a d;
    public final g11 e;
    public o94 f;
    public k0a g;
    public boolean h;
    public boolean l;
    public float i = 1.0f;
    public final ArrayDeque j = new ArrayDeque();
    public long k = -1;
    public int m = -1;
    public final cz9 n = new cz9(this, 2);
    public boolean o = true;
    public long p = -1;
    public long q = -1;

    public l0a(int i, TLRPC.InputGroupCall inputGroupCall, int i2, f0a f0aVar) {
        this.d = f0aVar;
        HandlerThread handlerThread = new HandlerThread("RtmpStreamPlayer");
        this.a = handlerThread;
        handlerThread.start();
        this.b = new Handler(handlerThread.getLooper());
        this.c = new r11(i, inputGroupCall, i2, true, new wg2(this, (byte) 6), new qn9(this, (byte) 14));
        this.e = new g11(this, false);
    }

    @Override // v01
    public final void a(String str) {
        if (o21.a) {
            zf4.b("[RtmpStream] ".concat(str));
        }
    }

    @Override // v01
    public final void b(float f) {
        o94 o94Var = this.f;
        if (o94Var != null) {
            o94Var.b(new fo8(f));
        }
    }

    @Override // v01
    public final void c(c11 c11Var) {
        int i;
        boolean z;
        cz6 cz6Var;
        mu3 y;
        ArrayDeque arrayDeque = this.j;
        if (this.f != null) {
            byte[] bArr = c11Var.c;
            int i2 = c11Var.b;
            long j = c11Var.a;
            ae0 a = ae0.a(c11Var.d, bArr);
            if (a == null || (i = a.c) <= 0) {
                a("bad part " + j);
                return;
            }
            byte[] bArr2 = c11Var.c;
            int i3 = a.b;
            q61 q61Var = new q61(Arrays.copyOfRange(bArr2, i3, i + i3));
            u78 u78Var = new u78(new dy9((byte) 4), (byte) 21);
            Object obj = new Object();
            ohf ohfVar = new ohf((byte) 17);
            Uri parse = Uri.parse("tgstream://part/" + j);
            hz6 hz6Var = hz6.g;
            vy6 vy6Var = new vy6();
            yy6 yy6Var = new yy6();
            List list = Collections.EMPTY_LIST;
            uu5 uu5Var = wu5.b;
            fi9 fi9Var = fi9.e;
            az6 az6Var = new az6();
            dz6 dz6Var = dz6.d;
            a7f.p(yy6Var.b == null || yy6Var.a != null);
            if (parse != null) {
                zy6 zy6Var = yy6Var.a != null ? new zy6(yy6Var) : null;
                z = false;
                cz6Var = new cz6(parse, null, zy6Var, null, list, null, fi9Var, -9223372036854775807L);
            } else {
                z = false;
                cz6Var = null;
            }
            hz6 hz6Var2 = new hz6("", new xy6(vy6Var), cz6Var, new bz6(az6Var), pz6.M, dz6Var);
            hz6Var2.b.getClass();
            boolean z2 = z;
            hz6Var2.b.getClass();
            zy6 zy6Var2 = hz6Var2.b.c;
            if (zy6Var2 == null) {
                y = mu3.u;
            } else {
                synchronized (obj) {
                    y = zy6Var2.equals(null) ? null : s37.y(zy6Var2);
                    y.getClass();
                }
            }
            g59 g59Var = new g59(hz6Var2, q61Var, u78Var, y, ohfVar, TLObject.FLAG_20, null);
            if (i2 != this.m) {
                StringBuilder sb = new StringBuilder("quality ");
                zu2.v(sb, this.m, " -> ", i2, " at ");
                sb.append(j);
                a(sb.toString());
                this.m = i2;
            }
            boolean isEmpty = arrayDeque.isEmpty();
            o94 o94Var = this.f;
            o94Var.y1();
            List singletonList = Collections.singletonList(g59Var);
            o94Var.y1();
            o94Var.Q0(o94Var.p.size(), singletonList);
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
        f0a f0aVar = this.d;
        if (f0aVar != null) {
            f0aVar.onRejoinRequested();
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
        e0a e0aVar = new e0a(this, runnable, (byte) 0);
        this.b.postDelayed(e0aVar, Math.max(0L, j));
        return new me8((Object) this, (Object) e0aVar, (byte) 28);
    }

    public final void k(boolean z) {
        this.b.post(new ec8((byte) 9, (Object) this, z));
    }

    public final void l(k0a k0aVar, Runnable runnable) {
        if (this.b.post(new aq9((Object) this, (Object) k0aVar, (Object) runnable, (byte) 10)) || runnable == null) {
            return;
        }
        runnable.run();
    }

    @Override // v01
    public final void g(long j, int i, long j2) {
    }
}
