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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class fx7 implements o1d {
    public final Context a;
    public final tq2 b;
    public final ct4 c;
    public final n1d d;
    public final Executor e;
    public final SparseArray f;
    public final ScheduledExecutorService g;
    public final yj3 h;
    public final ArrayDeque i;
    public final SparseArray j;
    public final boolean k;
    public List l;
    public wuf m;
    public ak3 n;
    public rj3 o;
    public d6b p;
    public boolean q;
    public boolean r;
    public long s;
    public volatile boolean t;

    public fx7(Context context, yj3 yj3Var, tq2 tq2Var, n1d n1dVar, Executor executor, boolean z) {
        alf.f(j19.B(yj3Var));
        this.a = context;
        this.b = tq2Var;
        this.d = n1dVar;
        this.e = executor;
        this.k = z;
        this.s = -9223372036854775807L;
        this.f = new SparseArray();
        String str = ayc.a;
        ScheduledExecutorService newSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor(new kw2("Effect:MultipleInputVideoGraph:Thread", (byte) 2));
        this.g = newSingleThreadScheduledExecutor;
        ct4 ct4Var = new ct4((byte) 14);
        this.c = ct4Var;
        DefaultVideoFrameProcessor$Factory$Builder b = yj3Var.b();
        b.b = ct4Var;
        b.a = newSingleThreadScheduledExecutor;
        this.h = b.build();
        this.i = new ArrayDeque();
        this.j = new SparseArray();
        this.p = d6b.c;
        bw4 bw4Var = b16.b;
        this.l = zq9.e;
        this.m = wuf.e;
    }

    public final e1d a(int i) {
        String str = ayc.a;
        SparseArray sparseArray = this.f;
        alf.q(sparseArray.indexOfKey(i) >= 0);
        return (e1d) sparseArray.get(i);
    }

    public final void b() {
        boolean z;
        rcc rccVar = (rcc) this.i.peek();
        if (rccVar != null) {
            ak3 ak3Var = this.n;
            ak3Var.getClass();
            u95 u95Var = rccVar.a;
            int i = u95Var.c;
            int i2 = u95Var.d;
            d6b d6bVar = this.p;
            if (i != d6bVar.a || i2 != d6bVar.b) {
                hx4 hx4Var = new hx4();
                hx4Var.K = this.b;
                hx4Var.z = i;
                hx4Var.A = i2;
                ak3Var.h(3, 0L, new ix4(hx4Var), this.l);
                this.p = new d6b(i, i2);
            }
            int i3 = rccVar.a.a;
            long j = rccVar.b;
            alf.q(!ak3Var.x);
            nw2 nw2Var = ak3Var.m;
            synchronized (nw2Var) {
                z = nw2Var.b;
            }
            if (!z || ak3Var.y) {
                return;
            }
            sv2 sv2Var = (sv2) ak3Var.f.j;
            sv2Var.getClass();
            sv2Var.j(i3, j);
            this.i.remove();
            if (this.q && this.i.isEmpty()) {
                ak3Var.k();
            }
        }
    }

    @Override // o1d
    public final void d() {
        throw new UnsupportedOperationException();
    }

    @Override // o1d
    public final void e() {
        alf.q(this.f.size() == 0 && this.o == null && this.n == null && !this.r);
        ak3 c = this.h.c(this.a, this.b, this.k, iv3.a, new lo4(this, (byte) 21));
        this.n = c;
        cx7 cx7Var = new cx7(this);
        SparseArray sparseArray = (SparseArray) c.f.h;
        alf.q(sparseArray.indexOfKey(3) >= 0);
        ((z26) sparseArray.get(3)).a.p(cx7Var);
        rj3 rj3Var = new rj3(this.a, this.c, this.g, new oo4(this, (byte) 20), new cx7(this));
        this.o = rj3Var;
        rj3Var.k = this.m;
    }

    @Override // o1d
    public final boolean f(int i) {
        return ((ak3) a(i)).g();
    }

    @Override // o1d
    public final void flush() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.f;
            if (i >= sparseArray.size()) {
                return;
            }
            ((ak3) ((e1d) sparseArray.get(sparseArray.keyAt(i)))).e();
            i++;
        }
    }

    @Override // o1d
    public final int g(int i) {
        sv2 sv2Var = (sv2) ((ak3) a(i)).f.j;
        if (sv2Var != null) {
            return sv2Var.g();
        }
        return 0;
    }

    @Override // o1d
    public final void h(List list) {
        this.l = list;
    }

    @Override // o1d
    public final void i(int i) {
        SparseArray sparseArray = this.f;
        String str = ayc.a;
        alf.q(!(sparseArray.indexOfKey(i) >= 0));
        rj3 rj3Var = this.o;
        rj3Var.getClass();
        synchronized (rj3Var) {
            alf.q(!ayc.l(rj3Var.f, i));
            rj3Var.f.put(i, new qj3());
            if (rj3Var.o == -1) {
                rj3Var.o = i;
            }
        }
        DefaultVideoFrameProcessor$Factory$Builder b = this.h.b();
        b.c = new ri((Object) this, i, (byte) 16);
        b.d = (byte) 2;
        this.f.put(i, b.build().c(this.a, this.b, true, this.e, new re(this, i, (byte) 9)));
    }

    @Override // o1d
    public final Surface j(int i) {
        SparseArray sparseArray = (SparseArray) ((ak3) a(i)).f.h;
        String str = ayc.a;
        alf.q(sparseArray.indexOfKey(1) >= 0);
        return ((z26) sparseArray.get(1)).a.f();
    }

    @Override // o1d
    public final void k(long j) {
        ak3 ak3Var = this.n;
        ak3Var.getClass();
        alf.p("Calling this method is not allowed when renderFramesAutomatically is enabled", !ak3Var.j);
        ak3Var.g.g(new mj3(ak3Var, j, (byte) 1));
    }

    @Override // o1d
    public final void l(int i, int i2, ix4 ix4Var, List list, long j) {
        ((ak3) a(i)).h(i2, j, ix4Var, list);
    }

    @Override // o1d
    public final void m(wuf wufVar) {
        this.m = wufVar;
        rj3 rj3Var = this.o;
        if (rj3Var != null) {
            rj3Var.k = wufVar;
        }
    }

    @Override // o1d
    public final boolean n(int i, Bitmap bitmap, jy2 jy2Var) {
        return ((ak3) a(i)).f(bitmap, jy2Var);
    }

    @Override // o1d
    public final boolean o() {
        return this.t;
    }

    @Override // o1d
    public final void p(f0c f0cVar) {
        ak3 ak3Var = this.n;
        ak3Var.getClass();
        ak3Var.j(f0cVar);
    }

    @Override // o1d
    public final void q(int i) {
        ((ak3) a(i)).k();
    }

    @Override // o1d
    public final void release() {
        if (this.r) {
            return;
        }
        byte b = 0;
        for (int i = 0; i < this.f.size(); i++) {
            SparseArray sparseArray = this.f;
            ((ak3) ((e1d) sparseArray.get(sparseArray.keyAt(i)))).i();
        }
        rj3 rj3Var = this.o;
        if (rj3Var != null) {
            synchronized (rj3Var) {
                try {
                    rj3Var.e.e(new nj3(rj3Var, b));
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    throw new IllegalStateException(e);
                }
            }
            this.o = null;
        }
        ak3 ak3Var = this.n;
        if (ak3Var != null) {
            ak3Var.i();
            this.n = null;
        }
        this.g.submit(new j57(this, (byte) 14));
        this.g.shutdown();
        try {
            this.g.awaitTermination(1000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            j3e.d("MultiInputVG", "Thread interrupted while waiting for executor service termination");
        }
        this.r = true;
    }
}
