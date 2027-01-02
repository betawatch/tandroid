// default package

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class l7a implements ry, qy {
    public static final wo4 A;
    public static final wo4 B;
    public final da9 a;
    public final jq5 b;
    public final u38 c;
    public final py d;
    public final w9f e;
    public final reb f;
    public final HashMap g;
    public final HashMap h;
    public final vp5 i;
    public final AtomicInteger j;
    public final AtomicInteger k;
    public boolean l;
    public int m;
    public ry n;
    public boolean o;
    public boolean p;
    public boolean q;
    public int r;
    public int s;
    public wo4 t;
    public wo4 u;
    public volatile boolean v;
    public volatile long w;
    public volatile long x;
    public volatile boolean y;
    public volatile boolean z;

    static {
        vo4 vo4Var = new vo4();
        vo4Var.s = ch7.n("audio/mp4a-latm");
        vo4Var.O = 44100;
        vo4Var.M = 2;
        A = new wo4(vo4Var);
        vo4 vo4Var2 = new vo4();
        vo4Var2.z = 16;
        vo4Var2.A = 16;
        vo4Var2.s = ch7.n("image/raw");
        vo4Var2.K = nl2.i;
        B = new wo4(vo4Var2);
    }

    public l7a(jv3 jv3Var, q93 q93Var, py pyVar, w9f w9fVar, Looper looper) {
        jq5 jq5Var = jv3Var.b;
        this.b = jq5Var;
        da9 da9Var = jv3Var.a;
        if (!jq5Var.contains(-2)) {
            vp5 vp5Var = new vp5(4);
            sn4 listIterator = da9Var.listIterator(0);
            while (listIterator.hasNext()) {
                iv3 iv3Var = (iv3) listIterator.next();
                if (iv3.d(iv3Var.a)) {
                    vp5Var.c(iv3Var);
                } else {
                    hv3 a = iv3Var.a();
                    a.b = iv3Var.b || !jq5Var.contains(1);
                    a.c = iv3Var.c || !jq5Var.contains(2);
                    vp5Var.c(new iv3(a));
                }
            }
            da9Var = vp5Var.g();
        }
        this.a = da9Var;
        u38 u38Var = new u38(this, q93Var, (byte) 15);
        this.c = u38Var;
        this.d = pyVar;
        this.e = w9fVar;
        this.f = new reb(new Handler(looper, null));
        this.g = new HashMap();
        this.h = new HashMap();
        this.i = new vp5(4);
        this.j = new AtomicInteger();
        this.k = new AtomicInteger();
        this.l = true;
        this.n = u38Var.i((iv3) da9Var.get(0), looper, this, pyVar);
    }

    @Override // qy
    public final void a(j74 j74Var) {
        this.e.a(j74Var);
    }

    @Override // ry
    public final int b(c50 c50Var) {
        int b = this.n.b(c50Var);
        int i = this.a.d;
        if (i == 1 || b == 0) {
            return b;
        }
        int b0 = ojf.b0(this.m, i);
        if (b == 2) {
            b0 += c50Var.a / i;
        }
        c50Var.a = b0;
        return 2;
    }

    @Override // qy
    public final void c(int i) {
        this.j.set(i);
        this.k.set(i);
    }

    @Override // ry
    public final bq5 e() {
        return this.n.e();
    }

    @Override // qy
    public final void f(long j) {
        d7i.c(this.m, "Could not retrieve required duration for EditedMediaItem %s", j != -9223372036854775807L || j());
        this.x = ((iv3) this.a.get(this.m)).b(j);
        this.w = j;
        if (this.a.d == 1) {
            this.e.getClass();
        }
    }

    @Override // qy
    public final boolean g(int i, wo4 wo4Var) {
        boolean z;
        boolean z2;
        boolean z3 = nei.b(wo4Var.t) == 1;
        LinkedHashMap linkedHashMap = t83.a;
        synchronized (t83.class) {
        }
        if (z3) {
            this.t = wo4Var;
        } else {
            this.u = wo4Var;
        }
        if (!this.l) {
            boolean z4 = z3 ? this.p : this.q;
            if (z4) {
                return z4;
            }
            d7i.f((i & 1) != 0);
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
        boolean g = this.e.g(i, wo4Var);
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
        da9 da9Var = this.a;
        int i2 = da9Var.d * i;
        int i3 = this.m;
        if (i2 + i3 >= this.s) {
            bq5 e = this.n.e();
            this.i.c(new l74(this.w, this.t, this.u, (String) e.get(1), (String) e.get(2)));
            this.s++;
        }
    }

    public final void i(Bitmap bitmap) {
        k7a k7aVar = (k7a) this.g.get(2);
        k7aVar.getClass();
        if (k7aVar.a.e(bitmap, new ys2(30.0f, 0, this.w).a()) != 1) {
            this.f.g(new iy9((Object) this, (Object) bitmap, (byte) 11), 10L);
        } else {
            k7aVar.f();
        }
    }

    public final boolean j() {
        return this.m == this.a.d - 1;
    }

    public final void k(int i, wo4 wo4Var) {
        nv7 nv7Var = (nv7) this.h.get(Integer.valueOf(i));
        if (nv7Var == null) {
            return;
        }
        iv3 iv3Var = (iv3) this.a.get(this.m);
        long j = this.w;
        if (iv3.d(iv3Var.a) && i == 1) {
            wo4Var = null;
        }
        nv7Var.c(iv3Var, j, wo4Var, j());
    }

    @Override // qy
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public final k7a d(wo4 wo4Var) {
        k7a k7aVar;
        int b = nei.b(wo4Var.t);
        ojf.M(b);
        LinkedHashMap linkedHashMap = t83.a;
        synchronized (t83.class) {
        }
        if (this.l) {
            if (b == 2) {
                this.z = true;
            } else {
                this.y = true;
            }
            ks9 d = this.e.d(wo4Var);
            if (d == null) {
                return null;
            }
            k7aVar = new k7a(this, d, b);
            this.g.put(Integer.valueOf(b), k7aVar);
            if (this.j.get() == 1) {
                if (this.b.contains(1) && b == 2) {
                    w9f w9fVar = this.e;
                    vo4 a = A.a();
                    a.s = ch7.n("audio/raw");
                    a.P = 2;
                    ks9 d2 = w9fVar.d(new wo4(a));
                    d2.getClass();
                    this.g.put(1, new k7a(this, d2, 1));
                } else if (this.b.contains(2) && b == 1) {
                    ks9 d3 = this.e.d(B);
                    d3.getClass();
                    this.g.put(2, new k7a(this, d3, 2));
                }
            }
        } else {
            String str = b == 1 ? "The preceding MediaItem does not contain any audio track. If the sequence starts with an item without audio track (like images), followed by items with audio tracks, then EditedMediaItemSequence.Builder.experimentalSetForceAudioTrack() needs to be set to true." : "The preceding MediaItem does not contain any video track. If the sequence starts with an item without video track (audio only), followed by items with video tracks, then EditedMediaItemSequence.Builder.experimentalSetForceVideoTrack() needs to be set to true.";
            k7aVar = (k7a) this.g.get(Integer.valueOf(b));
            d7i.l(k7aVar, str);
        }
        k(b, wo4Var);
        if (this.j.get() == 1 && this.g.size() == 2) {
            if (b == 1) {
                k(2, B);
                this.k.incrementAndGet();
                this.f.f(new j1a(this, (byte) 10));
                return k7aVar;
            }
            k(1, null);
        }
        return k7aVar;
    }

    @Override // ry
    public final void release() {
        this.n.release();
        this.v = true;
    }

    @Override // ry
    public final void start() {
        this.n.start();
        if (this.a.d <= 1) {
            return;
        }
        this.e.getClass();
    }
}
