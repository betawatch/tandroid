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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class qv9 implements t01 {
    public final HandlerThread a;
    public final Handler b;
    public final q11 c;
    public final kv9 d;
    public final e11 e;
    public e84 f;
    public pv9 g;
    public boolean h;
    public boolean l;
    public float i = 1.0f;
    public final ArrayDeque j = new ArrayDeque();
    public long k = -1;
    public int m = -1;
    public final mu9 n = new mu9(this, 2);
    public boolean o = true;
    public long p = -1;
    public long q = -1;

    public qv9(int i, c2c c2cVar, int i2, kv9 kv9Var) {
        this.d = kv9Var;
        HandlerThread handlerThread = new HandlerThread("RtmpStreamPlayer");
        this.a = handlerThread;
        handlerThread.start();
        this.b = new Handler(handlerThread.getLooper());
        this.c = new q11(i, c2cVar, i2, true, new xe2(this, (byte) 5), new s09((Object) this, (byte) 24));
        this.e = new e11(this, false);
    }

    @Override // t01
    public final void a(float f) {
        e84 e84Var = this.f;
        if (e84Var != null) {
            e84Var.b(new xk8(f));
        }
    }

    @Override // t01
    public final void b(a11 a11Var) {
        int i;
        sb3 sb3Var;
        boolean z;
        sw6 sw6Var;
        sb3 j;
        pt3 pt3Var;
        ArrayDeque arrayDeque = this.j;
        if (this.f != null) {
            byte[] bArr = a11Var.c;
            int i2 = a11Var.b;
            long j2 = a11Var.a;
            le0 a = le0.a(a11Var.d, bArr);
            if (a == null || (i = a.c) <= 0) {
                d("bad part " + j2);
                return;
            }
            byte[] bArr2 = a11Var.c;
            int i3 = a.b;
            m61 m61Var = new m61(Arrays.copyOfRange(bArr2, i3, i + i3));
            s09 s09Var = new s09((Object) new gp9((byte) 8), (byte) 1);
            Object obj = new Object();
            rfi rfiVar = new rfi();
            Uri parse = Uri.parse("tgstream://part/" + j2);
            ww6 ww6Var = ww6.g;
            lw6 lw6Var = new lw6();
            ow6 ow6Var = new ow6();
            List list = Collections.EMPTY_LIST;
            mp4 mp4Var = vr5.b;
            wd9 wd9Var = wd9.e;
            qw6 qw6Var = new qw6();
            tw6 tw6Var = tw6.d;
            a7i.q(ow6Var.b == null || ow6Var.a != null);
            if (parse != null) {
                pw6 pw6Var = ow6Var.a != null ? new pw6(ow6Var) : null;
                z = false;
                pw6 pw6Var2 = pw6Var;
                sb3Var = null;
                sw6Var = new sw6(parse, null, pw6Var2, null, list, null, wd9Var, -9223372036854775807L);
            } else {
                sb3Var = null;
                z = false;
                sw6Var = null;
            }
            ww6 ww6Var2 = new ww6("", new nw6(lw6Var), sw6Var, new rw6(qw6Var), ex6.M, tw6Var);
            ww6Var2.b.getClass();
            ww6Var2.b.getClass();
            pw6 pw6Var3 = ww6Var2.b.c;
            if (pw6Var3 == null) {
                pt3Var = pt3.u;
            } else {
                synchronized (obj) {
                    j = !pw6Var3.equals(sb3Var) ? oh2.j(pw6Var3) : sb3Var;
                    j.getClass();
                }
                pt3Var = j;
            }
            pt3 pt3Var2 = pt3Var;
            boolean z2 = z;
            g19 g19Var = new g19(ww6Var2, m61Var, s09Var, pt3Var2, rfiVar, TLObject.FLAG_20, null);
            if (i2 != this.m) {
                StringBuilder sb = new StringBuilder("quality ");
                os2.w(sb, this.m, " -> ", i2, " at ");
                sb.append(j2);
                d(sb.toString());
                this.m = i2;
            }
            boolean isEmpty = arrayDeque.isEmpty();
            e84 e84Var = this.f;
            e84Var.B1();
            List singletonList = Collections.singletonList(g19Var);
            e84Var.B1();
            e84Var.Q0(e84Var.p.size(), singletonList);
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
            this.f.a();
        }
    }

    @Override // t01
    public final void c(long j) {
        if (this.f == null) {
            return;
        }
        this.j.clear();
        this.f.t();
        this.k = j;
    }

    @Override // t01
    public final void d(String str) {
        if (n21.a) {
            qe4.b("[RtmpStream] ".concat(str));
        }
    }

    @Override // t01
    public final void e(k01 k01Var) {
        this.c.b(k01Var);
    }

    @Override // t01
    public final void f() {
        kv9 kv9Var = this.d;
        if (kv9Var != null) {
            kv9Var.onRejoinRequested();
        }
    }

    @Override // t01
    public final long h() {
        return SystemClock.elapsedRealtime();
    }

    @Override // t01
    public final qi i(x01 x01Var, w01 w01Var) {
        return this.c.a(x01Var, w01Var);
    }

    @Override // t01
    public final s01 j(Runnable runnable, long j) {
        jv9 jv9Var = new jv9(this, runnable, (byte) 0);
        this.b.postDelayed(jv9Var, Math.max(0L, j));
        return new zs9((Object) this, (Object) jv9Var, (byte) 1);
    }

    public final void k(boolean z) {
        this.b.post(new xw7((Object) this, z, (byte) 10));
    }

    public final void l(pv9 pv9Var, Runnable runnable) {
        if (this.b.post(new yy8(this, pv9Var, runnable, (byte) 19)) || runnable == null) {
            return;
        }
        runnable.run();
    }

    @Override // t01
    public final void g(long j, int i, long j2) {
    }
}
