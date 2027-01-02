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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ir9 implements o01 {
    public final HandlerThread a;
    public final Handler b;
    public final l11 c;
    public final cr9 d;
    public final z01 e;
    public m64 f;
    public hr9 g;
    public boolean h;
    public boolean l;
    public float i = 1.0f;
    public final ArrayDeque j = new ArrayDeque();
    public long k = -1;
    public int m = -1;
    public final dq9 n = new dq9(this, 2);
    public boolean o = true;
    public long p = -1;
    public long q = -1;

    public ir9(int i, j0c j0cVar, int i2, cr9 cr9Var) {
        this.d = cr9Var;
        HandlerThread handlerThread = new HandlerThread("RtmpStreamPlayer");
        this.a = handlerThread;
        handlerThread.start();
        this.b = new Handler(handlerThread.getLooper());
        this.c = new l11(i, j0cVar, i2, true, new ce2(this, (byte) 5), new jx8((Object) this, (byte) 24));
        this.e = new z01(this, false);
    }

    @Override // o01
    public final void a(float f) {
        m64 m64Var = this.f;
        if (m64Var != null) {
            m64Var.e(new di8(f));
        }
    }

    @Override // o01
    public final void b(v01 v01Var) {
        int i;
        na3 na3Var;
        boolean z;
        ku6 ku6Var;
        na3 j;
        fs3 fs3Var;
        ArrayDeque arrayDeque = this.j;
        if (this.f != null) {
            byte[] bArr = v01Var.c;
            int i2 = v01Var.b;
            long j2 = v01Var.a;
            ke0 a = ke0.a(v01Var.d, bArr);
            if (a == null || (i = a.c) <= 0) {
                d("bad part " + j2);
                return;
            }
            byte[] bArr2 = v01Var.c;
            int i3 = a.b;
            g61 g61Var = new g61(Arrays.copyOfRange(bArr2, i3, i + i3));
            jx8 jx8Var = new jx8((Object) new bl9((byte) 8), (byte) 1);
            Object obj = new Object();
            kfi kfiVar = new kfi();
            Uri parse = Uri.parse("tgstream://part/" + j2);
            pu6 pu6Var = pu6.g;
            du6 du6Var = new du6();
            gu6 gu6Var = new gu6();
            List list = Collections.EMPTY_LIST;
            sn4 sn4Var = xp5.b;
            da9 da9Var = da9.e;
            iu6 iu6Var = new iu6();
            mu6 mu6Var = mu6.d;
            d7i.q(gu6Var.b == null || gu6Var.a != null);
            if (parse != null) {
                hu6 hu6Var = gu6Var.a != null ? new hu6(gu6Var) : null;
                z = false;
                hu6 hu6Var2 = hu6Var;
                na3Var = null;
                ku6Var = new ku6(parse, null, hu6Var2, null, list, null, da9Var, -9223372036854775807L);
            } else {
                na3Var = null;
                z = false;
                ku6Var = null;
            }
            pu6 pu6Var2 = new pu6("", new fu6(du6Var), ku6Var, new ju6(iu6Var), xu6.M, mu6Var);
            pu6Var2.b.getClass();
            pu6Var2.b.getClass();
            hu6 hu6Var3 = pu6Var2.b.c;
            if (hu6Var3 == null) {
                fs3Var = fs3.u;
            } else {
                synchronized (obj) {
                    j = !hu6Var3.equals(na3Var) ? qg2.j(hu6Var3) : na3Var;
                    j.getClass();
                }
                fs3Var = j;
            }
            fs3 fs3Var2 = fs3Var;
            boolean z2 = z;
            xx8 xx8Var = new xx8(pu6Var2, g61Var, jx8Var, fs3Var2, kfiVar, TLObject.FLAG_20, null);
            if (i2 != this.m) {
                StringBuilder sb = new StringBuilder("quality ");
                sr2.v(sb, this.m, " -> ", i2, " at ");
                sb.append(j2);
                d(sb.toString());
                this.m = i2;
            }
            boolean isEmpty = arrayDeque.isEmpty();
            m64 m64Var = this.f;
            m64Var.B1();
            List singletonList = Collections.singletonList(xx8Var);
            m64Var.B1();
            m64Var.Q0(m64Var.p.size(), singletonList);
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

    @Override // o01
    public final void c(long j) {
        if (this.f == null) {
            return;
        }
        this.j.clear();
        this.f.t();
        this.k = j;
    }

    @Override // o01
    public final void d(String str) {
        if (i21.a) {
            xc4.b("[RtmpStream] ".concat(str));
        }
    }

    @Override // o01
    public final void e(f01 f01Var) {
        this.c.b(f01Var);
    }

    @Override // o01
    public final void f() {
        cr9 cr9Var = this.d;
        if (cr9Var != null) {
            cr9Var.onRejoinRequested();
        }
    }

    @Override // o01
    public final long h() {
        return SystemClock.elapsedRealtime();
    }

    @Override // o01
    public final ri i(s01 s01Var, r01 r01Var) {
        return this.c.a(s01Var, r01Var);
    }

    @Override // o01
    public final n01 j(Runnable runnable, long j) {
        br9 br9Var = new br9(this, runnable, (byte) 0);
        this.b.postDelayed(br9Var, Math.max(0L, j));
        return new qo9((Object) this, (Object) br9Var, (byte) 1);
    }

    public final void k(boolean z) {
        this.b.post(new hu7((Object) this, z, (byte) 10));
    }

    public final void l(hr9 hr9Var, Runnable runnable) {
        if (this.b.post(new qv8(this, hr9Var, runnable, (byte) 19)) || runnable == null) {
            return;
        }
        runnable.run();
    }

    @Override // o01
    public final void g(long j, int i, long j2) {
    }
}
