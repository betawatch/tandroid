// default package

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class oqa implements lz, kz {
    public static final cx4 A;
    public static final cx4 B;
    public final tq9 a;
    public final f16 b;
    public final us4 c;
    public final jz d;
    public final f7e e;
    public final a1c f;
    public final HashMap g;
    public final HashMap h;
    public final r06 i;
    public final AtomicInteger j;
    public final AtomicInteger k;
    public boolean l;
    public int m;
    public lz n;
    public boolean o;
    public boolean p;
    public boolean q;
    public int r;
    public int s;
    public cx4 t;
    public cx4 u;
    public volatile boolean v;
    public volatile long w;
    public volatile long x;
    public volatile boolean y;
    public volatile boolean z;

    static {
        bx4 bx4Var = new bx4();
        bx4Var.s = vt7.n("audio/mp4a-latm");
        bx4Var.O = 44100;
        bx4Var.M = 2;
        A = new cx4(bx4Var);
        bx4 bx4Var2 = new bx4();
        bx4Var2.z = 16;
        bx4Var2.A = 16;
        bx4Var2.s = vt7.n("image/raw");
        bx4Var2.K = lq2.i;
        B = new cx4(bx4Var2);
    }

    public oqa(m14 m14Var, gf3 gf3Var, jz jzVar, f7e f7eVar, Looper looper) {
        f16 f16Var = m14Var.b;
        this.b = f16Var;
        tq9 tq9Var = m14Var.a;
        boolean z = false;
        if (!f16Var.contains(-2)) {
            r06 r06Var = new r06(4);
            vv4 listIterator = tq9Var.listIterator(0);
            while (listIterator.hasNext()) {
                l14 l14Var = (l14) listIterator.next();
                if (l14.d(l14Var.a)) {
                    r06Var.c(l14Var);
                } else {
                    k14 a = l14Var.a();
                    a.b = l14Var.b || !f16Var.contains(1);
                    a.c = l14Var.c || !f16Var.contains(2);
                    r06Var.c(new l14(a));
                }
            }
            tq9Var = r06Var.g();
        }
        this.a = tq9Var;
        us4 us4Var = new us4(this, gf3Var, z, (byte) 28);
        this.c = us4Var;
        this.d = jzVar;
        this.e = f7eVar;
        this.f = new a1c(new Handler(looper, null));
        this.g = new HashMap();
        this.h = new HashMap();
        this.i = new r06(4);
        this.j = new AtomicInteger();
        this.k = new AtomicInteger();
        this.l = true;
        this.n = us4Var.l((l14) tq9Var.get(0), looper, this, jzVar);
    }

    @Override // kz
    public final void a(qe4 qe4Var) {
        this.e.a(qe4Var);
    }

    @Override // lz
    public final int b(x50 x50Var) {
        int b = this.n.b(x50Var);
        int i = this.a.d;
        if (i == 1 || b == 0) {
            return b;
        }
        int b0 = ghe.b0(this.m, i);
        if (b == 2) {
            b0 += x50Var.a / i;
        }
        x50Var.a = b0;
        return 2;
    }

    @Override // kz
    public final void c(int i) {
        this.j.set(i);
        this.k.set(i);
    }

    @Override // lz
    public final x06 e() {
        return this.n.e();
    }

    @Override // kz
    public final void f(long j) {
        i4h.c(this.m, "Could not retrieve required duration for EditedMediaItem %s", j != -9223372036854775807L || j());
        this.x = ((l14) this.a.get(this.m)).b(j);
        this.w = j;
        if (this.a.d == 1) {
            this.e.getClass();
        }
    }

    @Override // kz
    public final boolean g(int i, cx4 cx4Var) {
        boolean z;
        boolean z2;
        boolean z3 = x9h.b(cx4Var.t) == 1;
        LinkedHashMap linkedHashMap = je3.a;
        synchronized (je3.class) {
        }
        if (z3) {
            this.t = cx4Var;
        } else {
            this.u = cx4Var;
        }
        if (!this.l) {
            boolean z4 = z3 ? this.p : this.q;
            if (z4) {
                return z4;
            }
            i4h.f((i & 1) != 0);
            return z4;
        }
        if (this.j.get() == 1) {
            boolean z5 = this.b.contains(1) && !z3;
            if (this.b.contains(2) && z3) {
                z2 = true;
                z = z5;
            } else {
                z2 = false;
                z = z5;
            }
        } else {
            z = false;
            z2 = false;
        }
        if (!this.o) {
            this.e.c(this.j.get() + ((z || z2) ? 1 : 0));
            this.o = true;
        }
        boolean g = this.e.g(i, cx4Var);
        if (z3) {
            this.p = g;
        } else {
            this.q = g;
        }
        if (z) {
            this.e.g(2, A);
            this.p = true;
        }
        if (z2) {
            this.e.g(2, B);
            this.q = true;
        }
        return g;
    }

    public final void h() {
        int i = this.r;
        tq9 tq9Var = this.a;
        int i2 = tq9Var.d * i;
        int i3 = this.m;
        if (i2 + i3 >= this.s) {
            x06 e = this.n.e();
            this.i.c(new se4(this.w, this.t, this.u, (String) e.get(1), (String) e.get(2)));
            this.s++;
        }
    }

    public final void i(Bitmap bitmap) {
        nqa nqaVar = (nqa) this.g.get(2);
        nqaVar.getClass();
        if (nqaVar.a.e(bitmap, new by2(30.0f, 0, this.w).a()) != 1) {
            this.f.g(new tja((Object) this, (Object) bitmap, (byte) 9), 10L);
        } else {
            nqaVar.f();
        }
    }

    public final boolean j() {
        return this.m == this.a.d - 1;
    }

    public final void k(int i, cx4 cx4Var) {
        k88 k88Var = (k88) this.h.get(Integer.valueOf(i));
        if (k88Var == null) {
            return;
        }
        l14 l14Var = (l14) this.a.get(this.m);
        long j = this.w;
        if (l14.d(l14Var.a) && i == 1) {
            cx4Var = null;
        }
        k88Var.c(l14Var, j, cx4Var, j());
    }

    @Override // kz
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public final nqa d(cx4 cx4Var) {
        nqa nqaVar;
        int b = x9h.b(cx4Var.t);
        ghe.M(b);
        LinkedHashMap linkedHashMap = je3.a;
        synchronized (je3.class) {
        }
        if (this.l) {
            if (b == 2) {
                this.z = true;
            } else {
                this.y = true;
            }
            maa d = this.e.d(cx4Var);
            if (d == null) {
                return null;
            }
            nqaVar = new nqa(this, d, b);
            this.g.put(Integer.valueOf(b), nqaVar);
            if (this.j.get() == 1) {
                if (this.b.contains(1) && b == 2) {
                    f7e f7eVar = this.e;
                    bx4 a = A.a();
                    a.s = vt7.n("audio/raw");
                    a.P = 2;
                    maa d2 = f7eVar.d(new cx4(a));
                    d2.getClass();
                    this.g.put(1, new nqa(this, d2, 1));
                } else if (this.b.contains(2) && b == 1) {
                    maa d3 = this.e.d(B);
                    d3.getClass();
                    this.g.put(2, new nqa(this, d3, 2));
                }
            }
        } else {
            String str = b == 1 ? "The preceding MediaItem does not contain any audio track. If the sequence starts with an item without audio track (like images), followed by items with audio tracks, then EditedMediaItemSequence.Builder.experimentalSetForceAudioTrack() needs to be set to true." : "The preceding MediaItem does not contain any video track. If the sequence starts with an item without video track (audio only), followed by items with video tracks, then EditedMediaItemSequence.Builder.experimentalSetForceVideoTrack() needs to be set to true.";
            nqaVar = (nqa) this.g.get(Integer.valueOf(b));
            i4h.l(nqaVar, str);
        }
        k(b, cx4Var);
        if (this.j.get() == 1 && this.g.size() == 2) {
            if (b == 1) {
                k(2, B);
                this.k.incrementAndGet();
                this.f.f(new yja(this, (byte) 9));
                return nqaVar;
            }
            k(1, null);
        }
        return nqaVar;
    }

    @Override // lz
    public final void release() {
        this.n.release();
        this.v = true;
    }

    @Override // lz
    public final void start() {
        this.n.start();
        if (this.a.d <= 1) {
            return;
        }
        this.e.getClass();
    }
}
