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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class p0a implements v01 {
    public final HandlerThread a;
    public final Handler b;
    public final r11 c;
    public final j0a d;
    public final g11 e;
    public r94 f;
    public o0a g;
    public boolean h;
    public boolean l;
    public float i = 1.0f;
    public final ArrayDeque j = new ArrayDeque();
    public long k = -1;
    public int m = -1;
    public final gz9 n = new gz9(this, 2);
    public boolean o = true;
    public long p = -1;
    public long q = -1;

    public p0a(int i, TLRPC.InputGroupCall inputGroupCall, int i2, j0a j0aVar) {
        this.d = j0aVar;
        HandlerThread handlerThread = new HandlerThread("RtmpStreamPlayer");
        this.a = handlerThread;
        handlerThread.start();
        this.b = new Handler(handlerThread.getLooper());
        this.c = new r11(i, inputGroupCall, i2, true, new wg2(this, (byte) 6), new un9(this, (byte) 14));
        this.e = new g11(this, false);
    }

    @Override // v01
    public final void a(String str) {
        if (o21.a) {
            cg4.b("[RtmpStream] ".concat(str));
        }
    }

    @Override // v01
    public final void b(float f) {
        r94 r94Var = this.f;
        if (r94Var != null) {
            r94Var.b(new jo8(f));
        }
    }

    @Override // v01
    public final void c(c11 c11Var) {
        int i;
        boolean z;
        gz6 gz6Var;
        pu3 x;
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
            y78 y78Var = new y78(new hy9((byte) 4), (byte) 21);
            Object obj = new Object();
            aif aifVar = new aif((byte) 17);
            Uri parse = Uri.parse("tgstream://part/" + j);
            lz6 lz6Var = lz6.g;
            zy6 zy6Var = new zy6();
            cz6 cz6Var = new cz6();
            List list = Collections.EMPTY_LIST;
            xu5 xu5Var = zu5.b;
            ji9 ji9Var = ji9.e;
            ez6 ez6Var = new ez6();
            hz6 hz6Var = hz6.d;
            m7f.p(cz6Var.b == null || cz6Var.a != null);
            if (parse != null) {
                dz6 dz6Var = cz6Var.a != null ? new dz6(cz6Var) : null;
                z = false;
                gz6Var = new gz6(parse, null, dz6Var, null, list, null, ji9Var, -9223372036854775807L);
            } else {
                z = false;
                gz6Var = null;
            }
            lz6 lz6Var2 = new lz6("", new bz6(zy6Var), gz6Var, new fz6(ez6Var), tz6.M, hz6Var);
            lz6Var2.b.getClass();
            boolean z2 = z;
            lz6Var2.b.getClass();
            dz6 dz6Var2 = lz6Var2.b.c;
            if (dz6Var2 == null) {
                x = pu3.u;
            } else {
                synchronized (obj) {
                    x = dz6Var2.equals(null) ? null : w37.x(dz6Var2);
                    x.getClass();
                }
            }
            k59 k59Var = new k59(lz6Var2, q61Var, y78Var, x, aifVar, TLObject.FLAG_20, null);
            if (i2 != this.m) {
                StringBuilder sb = new StringBuilder("quality ");
                zu2.v(sb, this.m, " -> ", i2, " at ");
                sb.append(j);
                a(sb.toString());
                this.m = i2;
            }
            boolean isEmpty = arrayDeque.isEmpty();
            r94 r94Var = this.f;
            r94Var.y1();
            List singletonList = Collections.singletonList(k59Var);
            r94Var.y1();
            r94Var.Q0(r94Var.p.size(), singletonList);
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
        j0a j0aVar = this.d;
        if (j0aVar != null) {
            j0aVar.onRejoinRequested();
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
        i0a i0aVar = new i0a(this, runnable, (byte) 0);
        this.b.postDelayed(i0aVar, Math.max(0L, j));
        return new qe8((Object) this, (Object) i0aVar, (byte) 28);
    }

    public final void k(boolean z) {
        this.b.post(new ic8((byte) 9, (Object) this, z));
    }

    public final void l(o0a o0aVar, Runnable runnable) {
        if (this.b.post(new fq9((Object) this, (Object) o0aVar, (Object) runnable, (byte) 10)) || runnable == null) {
            return;
        }
        runnable.run();
    }

    @Override // v01
    public final void g(long j, int i, long j2) {
    }
}
