// default package

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class lga implements wy, vy {
    public static final dt4 A;
    public static final dt4 B;
    public final oh9 a;
    public final pv5 b;
    public final cj9 c;
    public final uy d;
    public final hye e;
    public final cpb f;
    public final HashMap g;
    public final HashMap h;
    public final bv5 i;
    public final AtomicInteger j;
    public final AtomicInteger k;
    public boolean l;
    public int m;
    public wy n;
    public boolean o;
    public boolean p;
    public boolean q;
    public int r;
    public int s;
    public dt4 t;
    public dt4 u;
    public volatile boolean v;
    public volatile long w;
    public volatile long x;
    public volatile boolean y;
    public volatile boolean z;

    static {
        ct4 ct4Var = new ct4();
        ct4Var.s = sm7.n("audio/mp4a-latm");
        ct4Var.O = 44100;
        ct4Var.M = 2;
        A = new dt4(ct4Var);
        ct4 ct4Var2 = new ct4();
        ct4Var2.z = 16;
        ct4Var2.A = 16;
        ct4Var2.s = sm7.n("image/raw");
        ct4Var2.K = wn2.i;
        B = new dt4(ct4Var2);
    }

    public lga(ky3 ky3Var, jc3 jc3Var, uy uyVar, hye hyeVar, Looper looper) {
        pv5 pv5Var = ky3Var.b;
        this.b = pv5Var;
        oh9 oh9Var = ky3Var.a;
        byte b = 4;
        if (!pv5Var.contains(-2)) {
            bv5 bv5Var = new bv5(4);
            xr4 listIterator = oh9Var.listIterator(0);
            while (listIterator.hasNext()) {
                jy3 jy3Var = (jy3) listIterator.next();
                if (jy3.d(jy3Var.a)) {
                    bv5Var.c(jy3Var);
                } else {
                    iy3 a = jy3Var.a();
                    a.b = jy3Var.b || !pv5Var.contains(1);
                    a.c = jy3Var.c || !pv5Var.contains(2);
                    bv5Var.c(new jy3(a));
                }
            }
            oh9Var = bv5Var.g();
        }
        this.a = oh9Var;
        cj9 cj9Var = new cj9(this, jc3Var, b);
        this.c = cj9Var;
        this.d = uyVar;
        this.e = hyeVar;
        this.f = new cpb(new Handler(looper, null));
        this.g = new HashMap();
        this.h = new HashMap();
        this.i = new bv5(4);
        this.j = new AtomicInteger();
        this.k = new AtomicInteger();
        this.l = true;
        this.n = cj9Var.o0((jy3) oh9Var.get(0), looper, this, uyVar);
    }

    @Override // vy
    public final void a(bb4 bb4Var) {
        this.e.a(bb4Var);
    }

    @Override // wy
    public final int b(i50 i50Var) {
        int b = this.n.b(i50Var);
        int i = this.a.d;
        if (i == 1 || b == 0) {
            return b;
        }
        int b0 = t7f.b0(this.m, i);
        if (b == 2) {
            b0 += i50Var.a / i;
        }
        i50Var.a = b0;
        return 2;
    }

    @Override // vy
    public final void c(int i) {
        this.j.set(i);
        this.k.set(i);
    }

    @Override // wy
    public final hv5 e() {
        return this.n.e();
    }

    @Override // vy
    public final void f(long j) {
        evh.c(this.m, "Could not retrieve required duration for EditedMediaItem %s", j != -9223372036854775807L || j());
        this.x = ((jy3) this.a.get(this.m)).b(j);
        this.w = j;
        if (this.a.d == 1) {
            this.e.getClass();
        }
    }

    @Override // vy
    public final boolean g(int i, dt4 dt4Var) {
        boolean z;
        boolean z2;
        boolean z3 = t0i.b(dt4Var.t) == 1;
        LinkedHashMap linkedHashMap = mb3.a;
        synchronized (mb3.class) {
        }
        if (z3) {
            this.t = dt4Var;
        } else {
            this.u = dt4Var;
        }
        if (!this.l) {
            boolean z4 = z3 ? this.p : this.q;
            if (z4) {
                return z4;
            }
            evh.f((i & 1) != 0);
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
        boolean g = this.e.g(i, dt4Var);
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
        oh9 oh9Var = this.a;
        int i2 = oh9Var.d * i;
        int i3 = this.m;
        if (i2 + i3 >= this.s) {
            hv5 e = this.n.e();
            this.i.c(new db4(this.w, this.t, this.u, (String) e.get(1), (String) e.get(2)));
            this.s++;
        }
    }

    public final void i(Bitmap bitmap) {
        kga kgaVar = (kga) this.g.get(2);
        kgaVar.getClass();
        if (kgaVar.a.e(bitmap, new jv2(30.0f, 0, this.w).a()) != 1) {
            this.f.g(new mda((Object) this, (Object) bitmap, (byte) 6), 10L);
        } else {
            kgaVar.f();
        }
    }

    public final boolean j() {
        return this.m == this.a.d - 1;
    }

    public final void k(int i, dt4 dt4Var) {
        u08 u08Var = (u08) this.h.get(Integer.valueOf(i));
        if (u08Var == null) {
            return;
        }
        jy3 jy3Var = (jy3) this.a.get(this.m);
        long j = this.w;
        if (jy3.d(jy3Var.a) && i == 1) {
            dt4Var = null;
        }
        u08Var.c(jy3Var, j, dt4Var, j());
    }

    @Override // vy
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public final kga d(dt4 dt4Var) {
        kga kgaVar;
        int b = t0i.b(dt4Var.t);
        t7f.M(b);
        LinkedHashMap linkedHashMap = mb3.a;
        synchronized (mb3.class) {
        }
        if (this.l) {
            if (b == 2) {
                this.z = true;
            } else {
                this.y = true;
            }
            x0a d = this.e.d(dt4Var);
            if (d == null) {
                return null;
            }
            kgaVar = new kga(this, d, b);
            this.g.put(Integer.valueOf(b), kgaVar);
            if (this.j.get() == 1) {
                if (this.b.contains(1) && b == 2) {
                    hye hyeVar = this.e;
                    ct4 a = A.a();
                    a.s = sm7.n("audio/raw");
                    a.P = 2;
                    x0a d2 = hyeVar.d(new dt4(a));
                    d2.getClass();
                    this.g.put(1, new kga(this, d2, 1));
                } else if (this.b.contains(2) && b == 1) {
                    x0a d3 = this.e.d(B);
                    d3.getClass();
                    this.g.put(2, new kga(this, d3, 2));
                }
            }
        } else {
            String str = b == 1 ? "The preceding MediaItem does not contain any audio track. If the sequence starts with an item without audio track (like images), followed by items with audio tracks, then EditedMediaItemSequence.Builder.experimentalSetForceAudioTrack() needs to be set to true." : "The preceding MediaItem does not contain any video track. If the sequence starts with an item without video track (audio only), followed by items with video tracks, then EditedMediaItemSequence.Builder.experimentalSetForceVideoTrack() needs to be set to true.";
            kgaVar = (kga) this.g.get(Integer.valueOf(b));
            evh.l(kgaVar, str);
        }
        k(b, dt4Var);
        if (this.j.get() == 1 && this.g.size() == 2) {
            if (b == 1) {
                k(2, B);
                this.k.incrementAndGet();
                this.f.f(new i7a(this, (byte) 12));
                return kgaVar;
            }
            k(1, null);
        }
        return kgaVar;
    }

    @Override // wy
    public final void release() {
        this.n.release();
        this.v = true;
    }

    @Override // wy
    public final void start() {
        this.n.start();
        if (this.a.d <= 1) {
            return;
        }
        this.e.getClass();
    }
}
