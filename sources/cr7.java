// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.util.SparseArray;
import android.view.Surface;
import androidx.media3.effect.DefaultVideoFrameProcessor$Factory$Builder;
import java.util.ArrayDeque;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class cr7 implements aff {
    public final Context a;
    public final xn2 b;
    public final kf4 c;
    public final zef d;
    public final Executor e;
    public final SparseArray f;
    public final ScheduledExecutorService g;
    public final vg3 h;
    public final ArrayDeque i;
    public final SparseArray j;
    public final boolean k;
    public List l;
    public d8i m;
    public xg3 n;
    public og3 o;
    public pwa p;
    public boolean q;
    public boolean r;
    public long s;
    public volatile boolean t;

    public cr7(Context context, vg3 vg3Var, xn2 xn2Var, zef zefVar, Executor executor, boolean z) {
        wyh.f(nu8.B(vg3Var));
        this.a = context;
        this.b = xn2Var;
        this.d = zefVar;
        this.e = executor;
        this.k = z;
        this.s = -9223372036854775807L;
        this.f = new SparseArray();
        String str = lbf.a;
        ScheduledExecutorService newSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor(new ot2("Effect:MultipleInputVideoGraph:Thread", (byte) 2));
        this.g = newSingleThreadScheduledExecutor;
        kf4 kf4Var = new kf4((byte) 18);
        this.c = kf4Var;
        DefaultVideoFrameProcessor$Factory$Builder b = vg3Var.b();
        b.b = kf4Var;
        b.a = newSingleThreadScheduledExecutor;
        this.h = b.build();
        this.i = new ArrayDeque();
        this.j = new SparseArray();
        this.p = pwa.c;
        yr4 yr4Var = fv5.b;
        this.l = gj9.e;
        this.m = d8i.e;
    }

    public final qef a(int i) {
        String str = lbf.a;
        SparseArray sparseArray = this.f;
        wyh.q(sparseArray.indexOfKey(i) >= 0);
        return (qef) sparseArray.get(i);
    }

    public final void b() {
        boolean z;
        ype ypeVar = (ype) this.i.peek();
        if (ypeVar != null) {
            xg3 xg3Var = this.n;
            xg3Var.getClass();
            n55 n55Var = ypeVar.a;
            int i = n55Var.c;
            int i2 = n55Var.d;
            pwa pwaVar = this.p;
            if (i != pwaVar.a || i2 != pwaVar.b) {
                dt4 dt4Var = new dt4();
                dt4Var.K = this.b;
                dt4Var.z = i;
                dt4Var.A = i2;
                xg3Var.h(3, 0L, new et4(dt4Var), this.l);
                this.p = new pwa(i, i2);
            }
            int i3 = ypeVar.a.a;
            long j = ypeVar.b;
            wyh.q(!xg3Var.x);
            rt2 rt2Var = xg3Var.m;
            synchronized (rt2Var) {
                z = rt2Var.b;
            }
            if (!z || xg3Var.y) {
                return;
            }
            ws2 ws2Var = (ws2) xg3Var.f.j;
            ws2Var.getClass();
            ws2Var.j(i3, j);
            this.i.remove();
            if (this.q && this.i.isEmpty()) {
                xg3Var.k();
            }
        }
    }

    @Override // aff
    public final void d() {
        throw new UnsupportedOperationException();
    }

    @Override // aff
    public final void e() {
        wyh.q(this.f.size() == 0 && this.o == null && this.n == null && !this.r);
        xg3 c = this.h.c(this.a, this.b, this.k, cs3.a, new nk4(this));
        this.n = c;
        zq7 zq7Var = new zq7(this);
        SparseArray sparseArray = (SparseArray) c.f.h;
        wyh.q(sparseArray.indexOfKey(3) >= 0);
        ((dx5) sparseArray.get(3)).a.p(zq7Var);
        og3 og3Var = new og3(this.a, this.c, this.g, new cf3(this, (byte) 25), new zq7(this));
        this.o = og3Var;
        og3Var.k = this.m;
    }

    @Override // aff
    public final boolean f(int i) {
        return ((xg3) a(i)).g();
    }

    @Override // aff
    public final void flush() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.f;
            if (i >= sparseArray.size()) {
                return;
            }
            ((xg3) ((qef) sparseArray.get(sparseArray.keyAt(i)))).e();
            i++;
        }
    }

    @Override // aff
    public final int g(int i) {
        ws2 ws2Var = (ws2) ((xg3) a(i)).f.j;
        if (ws2Var != null) {
            return ws2Var.g();
        }
        return 0;
    }

    @Override // aff
    public final void h(List list) {
        this.l = list;
    }

    @Override // aff
    public final void i(int i) {
        SparseArray sparseArray = this.f;
        String str = lbf.a;
        wyh.q(!(sparseArray.indexOfKey(i) >= 0));
        og3 og3Var = this.o;
        og3Var.getClass();
        synchronized (og3Var) {
            wyh.q(!lbf.l(og3Var.f, i));
            og3Var.f.put(i, new ng3());
            if (og3Var.o == -1) {
                og3Var.o = i;
            }
        }
        DefaultVideoFrameProcessor$Factory$Builder b = this.h.b();
        b.c = new oi((Object) this, i, (byte) 16);
        b.d = (byte) 2;
        this.f.put(i, b.build().c(this.a, this.b, true, this.e, new ne(this, i, (byte) 10)));
    }

    @Override // aff
    public final Surface j(int i) {
        SparseArray sparseArray = (SparseArray) ((xg3) a(i)).f.h;
        String str = lbf.a;
        wyh.q(sparseArray.indexOfKey(1) >= 0);
        return ((dx5) sparseArray.get(1)).a.f();
    }

    @Override // aff
    public final void k(long j) {
        xg3 xg3Var = this.n;
        xg3Var.getClass();
        wyh.p("Calling this method is not allowed when renderFramesAutomatically is enabled", !xg3Var.j);
        xg3Var.g.g(new jg3(xg3Var, j, (byte) 1));
    }

    @Override // aff
    public final void l(int i, int i2, et4 et4Var, List list, long j) {
        ((xg3) a(i)).h(i2, j, et4Var, list);
    }

    @Override // aff
    public final void m(d8i d8iVar) {
        this.m = d8iVar;
        og3 og3Var = this.o;
        if (og3Var != null) {
            og3Var.k = d8iVar;
        }
    }

    @Override // aff
    public final boolean n(int i, Bitmap bitmap, kv2 kv2Var) {
        return ((xg3) a(i)).f(bitmap, kv2Var);
    }

    @Override // aff
    public final boolean o() {
        return this.t;
    }

    @Override // aff
    public final void p(iqb iqbVar) {
        xg3 xg3Var = this.n;
        xg3Var.getClass();
        xg3Var.j(iqbVar);
    }

    @Override // aff
    public final void q(int i) {
        ((xg3) a(i)).k();
    }

    @Override // aff
    public final void release() {
        if (this.r) {
            return;
        }
        byte b = 0;
        for (int i = 0; i < this.f.size(); i++) {
            SparseArray sparseArray = this.f;
            ((xg3) ((qef) sparseArray.get(sparseArray.keyAt(i)))).i();
        }
        og3 og3Var = this.o;
        if (og3Var != null) {
            synchronized (og3Var) {
                try {
                    og3Var.e.e(new kg3(og3Var, b));
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    throw new IllegalStateException(e);
                }
            }
            this.o = null;
        }
        xg3 xg3Var = this.n;
        if (xg3Var != null) {
            xg3Var.i();
            this.n = null;
        }
        this.g.submit(new yv6(this, (byte) 18));
        this.g.shutdown();
        try {
            this.g.awaitTermination(1000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            tgg.d("MultiInputVG", "Thread interrupted while waiting for executor service termination");
        }
        this.r = true;
    }
}
