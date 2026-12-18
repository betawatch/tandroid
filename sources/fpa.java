// default package

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class fpa implements ny, my {
    public static final ew4 A;
    public static final ew4 B;
    public final hp9 a;
    public final g06 b;
    public final bb4 c;
    public final ly d;
    public final xlc e;
    public final fzb f;
    public final HashMap g;
    public final HashMap h;
    public final sz5 i;
    public final AtomicInteger j;
    public final AtomicInteger k;
    public boolean l;
    public int m;
    public ny n;
    public boolean o;
    public boolean p;
    public boolean q;
    public int r;
    public int s;
    public ew4 t;
    public ew4 u;
    public volatile boolean v;
    public volatile long w;
    public volatile long x;
    public volatile boolean y;
    public volatile boolean z;

    static {
        dw4 dw4Var = new dw4();
        dw4Var.s = ns7.n("audio/mp4a-latm");
        dw4Var.O = 44100;
        dw4Var.M = 2;
        A = new ew4(dw4Var);
        dw4 dw4Var2 = new dw4();
        dw4Var2.z = 16;
        dw4Var2.A = 16;
        dw4Var2.s = ns7.n("image/raw");
        dw4Var2.K = rp2.i;
        B = new ew4(dw4Var2);
    }

    public fpa(k04 k04Var, ke3 ke3Var, ly lyVar, xlc xlcVar, Looper looper) {
        g06 g06Var = k04Var.b;
        this.b = g06Var;
        hp9 hp9Var = k04Var.a;
        boolean z = false;
        if (!g06Var.contains(-2)) {
            sz5 sz5Var = new sz5(4);
            xu4 listIterator = hp9Var.listIterator(0);
            while (listIterator.hasNext()) {
                j04 j04Var = (j04) listIterator.next();
                if (j04.d(j04Var.a)) {
                    sz5Var.c(j04Var);
                } else {
                    i04 a = j04Var.a();
                    a.b = j04Var.b || !g06Var.contains(1);
                    a.c = j04Var.c || !g06Var.contains(2);
                    sz5Var.c(new j04(a));
                }
            }
            hp9Var = sz5Var.g();
        }
        this.a = hp9Var;
        bb4 bb4Var = new bb4(this, ke3Var, z, (byte) 29);
        this.c = bb4Var;
        this.d = lyVar;
        this.e = xlcVar;
        this.f = new fzb(new Handler(looper, null));
        this.g = new HashMap();
        this.h = new HashMap();
        this.i = new sz5(4);
        this.j = new AtomicInteger();
        this.k = new AtomicInteger();
        this.l = true;
        this.n = bb4Var.e((j04) hp9Var.get(0), looper, this, lyVar);
    }

    @Override // my
    public final void a(td4 td4Var) {
        this.e.a(td4Var);
    }

    @Override // ny
    public final int b(z40 z40Var) {
        int b = this.n.b(z40Var);
        int i = this.a.d;
        if (i == 1 || b == 0) {
            return b;
        }
        int b0 = ovc.b0(this.m, i);
        if (b == 2) {
            b0 += z40Var.a / i;
        }
        z40Var.a = b0;
        return 2;
    }

    @Override // my
    public final void c(int i) {
        this.j.set(i);
        this.k.set(i);
    }

    @Override // ny
    public final yz5 e() {
        return this.n.e();
    }

    @Override // my
    public final void f(long j) {
        nif.c(this.m, "Could not retrieve required duration for EditedMediaItem %s", j != -9223372036854775807L || j());
        this.x = ((j04) this.a.get(this.m)).b(j);
        this.w = j;
        if (this.a.d == 1) {
            this.e.getClass();
        }
    }

    @Override // my
    public final boolean g(int i, ew4 ew4Var) {
        boolean z;
        boolean z2;
        boolean z3 = xnf.b(ew4Var.t) == 1;
        LinkedHashMap linkedHashMap = nd3.a;
        synchronized (nd3.class) {
        }
        if (z3) {
            this.t = ew4Var;
        } else {
            this.u = ew4Var;
        }
        if (!this.l) {
            boolean z4 = z3 ? this.p : this.q;
            if (z4) {
                return z4;
            }
            nif.f((i & 1) != 0);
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
        boolean g = this.e.g(i, ew4Var);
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
        hp9 hp9Var = this.a;
        int i2 = hp9Var.d * i;
        int i3 = this.m;
        if (i2 + i3 >= this.s) {
            yz5 e = this.n.e();
            this.i.c(new vd4(this.w, this.t, this.u, (String) e.get(1), (String) e.get(2)));
            this.s++;
        }
    }

    public final void i(Bitmap bitmap) {
        epa epaVar = (epa) this.g.get(2);
        epaVar.getClass();
        if (epaVar.a.e(bitmap, new gx2(30.0f, 0, this.w).a()) != 1) {
            this.f.g(new gka((Object) this, (Object) bitmap, (byte) 7), 10L);
        } else {
            epaVar.f();
        }
    }

    public final boolean j() {
        return this.m == this.a.d - 1;
    }

    public final void k(int i, ew4 ew4Var) {
        a78 a78Var = (a78) this.h.get(Integer.valueOf(i));
        if (a78Var == null) {
            return;
        }
        j04 j04Var = (j04) this.a.get(this.m);
        long j = this.w;
        if (j04.d(j04Var.a) && i == 1) {
            ew4Var = null;
        }
        a78Var.c(j04Var, j, ew4Var, j());
    }

    @Override // my
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public final epa d(ew4 ew4Var) {
        epa epaVar;
        int b = xnf.b(ew4Var.t);
        ovc.M(b);
        LinkedHashMap linkedHashMap = nd3.a;
        synchronized (nd3.class) {
        }
        if (this.l) {
            if (b == 2) {
                this.z = true;
            } else {
                this.y = true;
            }
            g9a d = this.e.d(ew4Var);
            if (d == null) {
                return null;
            }
            epaVar = new epa(this, d, b);
            this.g.put(Integer.valueOf(b), epaVar);
            if (this.j.get() == 1) {
                if (this.b.contains(1) && b == 2) {
                    xlc xlcVar = this.e;
                    dw4 a = A.a();
                    a.s = ns7.n("audio/raw");
                    a.P = 2;
                    g9a d2 = xlcVar.d(new ew4(a));
                    d2.getClass();
                    this.g.put(1, new epa(this, d2, 1));
                } else if (this.b.contains(2) && b == 1) {
                    g9a d3 = this.e.d(B);
                    d3.getClass();
                    this.g.put(2, new epa(this, d3, 2));
                }
            }
        } else {
            String str = b == 1 ? "The preceding MediaItem does not contain any audio track. If the sequence starts with an item without audio track (like images), followed by items with audio tracks, then EditedMediaItemSequence.Builder.experimentalSetForceAudioTrack() needs to be set to true." : "The preceding MediaItem does not contain any video track. If the sequence starts with an item without video track (audio only), followed by items with video tracks, then EditedMediaItemSequence.Builder.experimentalSetForceVideoTrack() needs to be set to true.";
            epaVar = (epa) this.g.get(Integer.valueOf(b));
            nif.l(epaVar, str);
        }
        k(b, ew4Var);
        if (this.j.get() == 1 && this.g.size() == 2) {
            if (b == 1) {
                k(2, B);
                this.k.incrementAndGet();
                this.f.f(new cla(this, (byte) 5));
                return epaVar;
            }
            k(1, null);
        }
        return epaVar;
    }

    @Override // ny
    public final void release() {
        this.n.release();
        this.v = true;
    }

    @Override // ny
    public final void start() {
        this.n.start();
        if (this.a.d <= 1) {
            return;
        }
        this.e.getClass();
    }
}
