// default package

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ppa implements lz, kz {
    public static final bx4 A;
    public static final bx4 B;
    public final up9 a;
    public final d16 b;
    public final ts4 c;
    public final jz d;
    public final t5e e;
    public final tzb f;
    public final HashMap g;
    public final HashMap h;
    public final p06 i;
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
    public bx4 t;
    public bx4 u;
    public volatile boolean v;
    public volatile long w;
    public volatile long x;
    public volatile boolean y;
    public volatile boolean z;

    static {
        ax4 ax4Var = new ax4();
        ax4Var.s = ht7.n("audio/mp4a-latm");
        ax4Var.O = 44100;
        ax4Var.M = 2;
        A = new bx4(ax4Var);
        ax4 ax4Var2 = new ax4();
        ax4Var2.z = 16;
        ax4Var2.A = 16;
        ax4Var2.s = ht7.n("image/raw");
        ax4Var2.K = kq2.i;
        B = new bx4(ax4Var2);
    }

    public ppa(l14 l14Var, ff3 ff3Var, jz jzVar, t5e t5eVar, Looper looper) {
        d16 d16Var = l14Var.b;
        this.b = d16Var;
        up9 up9Var = l14Var.a;
        boolean z = false;
        if (!d16Var.contains(-2)) {
            p06 p06Var = new p06(4);
            uv4 listIterator = up9Var.listIterator(0);
            while (listIterator.hasNext()) {
                k14 k14Var = (k14) listIterator.next();
                if (k14.d(k14Var.a)) {
                    p06Var.c(k14Var);
                } else {
                    j14 a = k14Var.a();
                    a.b = k14Var.b || !d16Var.contains(1);
                    a.c = k14Var.c || !d16Var.contains(2);
                    p06Var.c(new k14(a));
                }
            }
            up9Var = p06Var.g();
        }
        this.a = up9Var;
        ts4 ts4Var = new ts4(this, ff3Var, z, (byte) 28);
        this.c = ts4Var;
        this.d = jzVar;
        this.e = t5eVar;
        this.f = new tzb(new Handler(looper, null));
        this.g = new HashMap();
        this.h = new HashMap();
        this.i = new p06(4);
        this.j = new AtomicInteger();
        this.k = new AtomicInteger();
        this.l = true;
        this.n = ts4Var.l((k14) up9Var.get(0), looper, this, jzVar);
    }

    @Override // kz
    public final void a(pe4 pe4Var) {
        this.e.a(pe4Var);
    }

    @Override // lz
    public final int b(x50 x50Var) {
        int b = this.n.b(x50Var);
        int i = this.a.d;
        if (i == 1 || b == 0) {
            return b;
        }
        int b0 = ufe.b0(this.m, i);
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
    public final v06 e() {
        return this.n.e();
    }

    @Override // kz
    public final void f(long j) {
        v2h.c(this.m, "Could not retrieve required duration for EditedMediaItem %s", j != -9223372036854775807L || j());
        this.x = ((k14) this.a.get(this.m)).b(j);
        this.w = j;
        if (this.a.d == 1) {
            this.e.getClass();
        }
    }

    @Override // kz
    public final boolean g(int i, bx4 bx4Var) {
        boolean z;
        boolean z2;
        boolean z3 = j8h.b(bx4Var.t) == 1;
        LinkedHashMap linkedHashMap = ie3.a;
        synchronized (ie3.class) {
        }
        if (z3) {
            this.t = bx4Var;
        } else {
            this.u = bx4Var;
        }
        if (!this.l) {
            boolean z4 = z3 ? this.p : this.q;
            if (z4) {
                return z4;
            }
            v2h.f((i & 1) != 0);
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
        boolean g = this.e.g(i, bx4Var);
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
        up9 up9Var = this.a;
        int i2 = up9Var.d * i;
        int i3 = this.m;
        if (i2 + i3 >= this.s) {
            v06 e = this.n.e();
            this.i.c(new re4(this.w, this.t, this.u, (String) e.get(1), (String) e.get(2)));
            this.s++;
        }
    }

    public final void i(Bitmap bitmap) {
        opa opaVar = (opa) this.g.get(2);
        opaVar.getClass();
        if (opaVar.a.e(bitmap, new ay2(30.0f, 0, this.w).a()) != 1) {
            this.f.g(new oma((Object) this, (Object) bitmap, (byte) 6), 10L);
        } else {
            opaVar.f();
        }
    }

    public final boolean j() {
        return this.m == this.a.d - 1;
    }

    public final void k(int i, bx4 bx4Var) {
        n78 n78Var = (n78) this.h.get(Integer.valueOf(i));
        if (n78Var == null) {
            return;
        }
        k14 k14Var = (k14) this.a.get(this.m);
        long j = this.w;
        if (k14.d(k14Var.a) && i == 1) {
            bx4Var = null;
        }
        n78Var.c(k14Var, j, bx4Var, j());
    }

    @Override // kz
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public final opa d(bx4 bx4Var) {
        opa opaVar;
        int b = j8h.b(bx4Var.t);
        ufe.M(b);
        LinkedHashMap linkedHashMap = ie3.a;
        synchronized (ie3.class) {
        }
        if (this.l) {
            if (b == 2) {
                this.z = true;
            } else {
                this.y = true;
            }
            n9a d = this.e.d(bx4Var);
            if (d == null) {
                return null;
            }
            opaVar = new opa(this, d, b);
            this.g.put(Integer.valueOf(b), opaVar);
            if (this.j.get() == 1) {
                if (this.b.contains(1) && b == 2) {
                    t5e t5eVar = this.e;
                    ax4 a = A.a();
                    a.s = ht7.n("audio/raw");
                    a.P = 2;
                    n9a d2 = t5eVar.d(new bx4(a));
                    d2.getClass();
                    this.g.put(1, new opa(this, d2, 1));
                } else if (this.b.contains(2) && b == 1) {
                    n9a d3 = this.e.d(B);
                    d3.getClass();
                    this.g.put(2, new opa(this, d3, 2));
                }
            }
        } else {
            String str = b == 1 ? "The preceding MediaItem does not contain any audio track. If the sequence starts with an item without audio track (like images), followed by items with audio tracks, then EditedMediaItemSequence.Builder.experimentalSetForceAudioTrack() needs to be set to true." : "The preceding MediaItem does not contain any video track. If the sequence starts with an item without video track (audio only), followed by items with video tracks, then EditedMediaItemSequence.Builder.experimentalSetForceVideoTrack() needs to be set to true.";
            opaVar = (opa) this.g.get(Integer.valueOf(b));
            v2h.l(opaVar, str);
        }
        k(b, bx4Var);
        if (this.j.get() == 1 && this.g.size() == 2) {
            if (b == 1) {
                k(2, B);
                this.k.incrementAndGet();
                this.f.f(new xia(this, (byte) 9));
                return opaVar;
            }
            k(1, null);
        }
        return opaVar;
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
