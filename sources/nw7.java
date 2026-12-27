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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class nw7 implements eje {
    public final Context a;
    public final kq2 b;
    public final ts4 c;
    public final dje d;
    public final Executor e;
    public final SparseArray f;
    public final ScheduledExecutorService g;
    public final oj3 h;
    public final ArrayDeque i;
    public final SparseArray j;
    public final boolean k;
    public List l;
    public nch m;
    public qj3 n;
    public hj3 o;
    public x4b p;
    public boolean q;
    public boolean r;
    public long s;
    public volatile boolean t;

    public nw7(Context context, oj3 oj3Var, kq2 kq2Var, dje djeVar, Executor executor, boolean z) {
        v2h.f(g09.B(oj3Var));
        this.a = context;
        this.b = kq2Var;
        this.d = djeVar;
        this.e = executor;
        this.k = z;
        this.s = -9223372036854775807L;
        this.f = new SparseArray();
        String str = ufe.a;
        ScheduledExecutorService newSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor(new bw2("Effect:MultipleInputVideoGraph:Thread", (byte) 2));
        this.g = newSingleThreadScheduledExecutor;
        ts4 ts4Var = new ts4((byte) 14);
        this.c = ts4Var;
        DefaultVideoFrameProcessor$Factory$Builder b = oj3Var.b();
        b.b = ts4Var;
        b.a = newSingleThreadScheduledExecutor;
        this.h = b.build();
        this.i = new ArrayDeque();
        this.j = new SparseArray();
        this.p = x4b.c;
        uv4 uv4Var = r06.b;
        this.l = up9.e;
        this.m = nch.e;
    }

    public final uie a(int i) {
        String str = ufe.a;
        SparseArray sparseArray = this.f;
        v2h.q(sparseArray.indexOfKey(i) >= 0);
        return (uie) sparseArray.get(i);
    }

    public final void b() {
        boolean z;
        iud iudVar = (iud) this.i.peek();
        if (iudVar != null) {
            qj3 qj3Var = this.n;
            qj3Var.getClass();
            n95 n95Var = iudVar.a;
            int i = n95Var.c;
            int i2 = n95Var.d;
            x4b x4bVar = this.p;
            if (i != x4bVar.a || i2 != x4bVar.b) {
                ax4 ax4Var = new ax4();
                ax4Var.K = this.b;
                ax4Var.z = i;
                ax4Var.A = i2;
                qj3Var.h(3, 0L, new bx4(ax4Var), this.l);
                this.p = new x4b(i, i2);
            }
            int i3 = iudVar.a.a;
            long j = iudVar.b;
            v2h.q(!qj3Var.x);
            ew2 ew2Var = qj3Var.m;
            synchronized (ew2Var) {
                z = ew2Var.b;
            }
            if (!z || qj3Var.y) {
                return;
            }
            jv2 jv2Var = (jv2) qj3Var.f.j;
            jv2Var.getClass();
            jv2Var.j(i3, j);
            this.i.remove();
            if (this.q && this.i.isEmpty()) {
                qj3Var.k();
            }
        }
    }

    @Override // eje
    public final void d() {
        throw new UnsupportedOperationException();
    }

    @Override // eje
    public final void e() {
        v2h.q(this.f.size() == 0 && this.o == null && this.n == null && !this.r);
        qj3 c = this.h.c(this.a, this.b, this.k, bv3.a, new jc5(this, (byte) 12));
        this.n = c;
        kw7 kw7Var = new kw7(this);
        SparseArray sparseArray = (SparseArray) c.f.h;
        v2h.q(sparseArray.indexOfKey(3) >= 0);
        ((p26) sparseArray.get(3)).a.p(kw7Var);
        hj3 hj3Var = new hj3(this.a, this.c, this.g, new gk3(this, (byte) 26), new kw7(this));
        this.o = hj3Var;
        hj3Var.k = this.m;
    }

    @Override // eje
    public final boolean f(int i) {
        return ((qj3) a(i)).g();
    }

    @Override // eje
    public final void flush() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.f;
            if (i >= sparseArray.size()) {
                return;
            }
            ((qj3) ((uie) sparseArray.get(sparseArray.keyAt(i)))).e();
            i++;
        }
    }

    @Override // eje
    public final int g(int i) {
        jv2 jv2Var = (jv2) ((qj3) a(i)).f.j;
        if (jv2Var != null) {
            return jv2Var.g();
        }
        return 0;
    }

    @Override // eje
    public final void h(List list) {
        this.l = list;
    }

    @Override // eje
    public final void i(int i) {
        SparseArray sparseArray = this.f;
        String str = ufe.a;
        v2h.q(!(sparseArray.indexOfKey(i) >= 0));
        hj3 hj3Var = this.o;
        hj3Var.getClass();
        synchronized (hj3Var) {
            v2h.q(!ufe.l(hj3Var.f, i));
            hj3Var.f.put(i, new gj3());
            if (hj3Var.o == -1) {
                hj3Var.o = i;
            }
        }
        DefaultVideoFrameProcessor$Factory$Builder b = this.h.b();
        b.c = new qi((Object) this, i, (byte) 16);
        b.d = (byte) 2;
        this.f.put(i, b.build().c(this.a, this.b, true, this.e, new re(this, i, (byte) 9)));
    }

    @Override // eje
    public final Surface j(int i) {
        SparseArray sparseArray = (SparseArray) ((qj3) a(i)).f.h;
        String str = ufe.a;
        v2h.q(sparseArray.indexOfKey(1) >= 0);
        return ((p26) sparseArray.get(1)).a.f();
    }

    @Override // eje
    public final void k(long j) {
        qj3 qj3Var = this.n;
        qj3Var.getClass();
        v2h.p("Calling this method is not allowed when renderFramesAutomatically is enabled", !qj3Var.j);
        qj3Var.g.g(new cj3(qj3Var, j, (byte) 1));
    }

    @Override // eje
    public final void l(int i, int i2, bx4 bx4Var, List list, long j) {
        ((qj3) a(i)).h(i2, j, bx4Var, list);
    }

    @Override // eje
    public final void m(nch nchVar) {
        this.m = nchVar;
        hj3 hj3Var = this.o;
        if (hj3Var != null) {
            hj3Var.k = nchVar;
        }
    }

    @Override // eje
    public final boolean n(int i, Bitmap bitmap, ay2 ay2Var) {
        return ((qj3) a(i)).f(bitmap, ay2Var);
    }

    @Override // eje
    public final boolean o() {
        return this.t;
    }

    @Override // eje
    public final void p(ryb rybVar) {
        qj3 qj3Var = this.n;
        qj3Var.getClass();
        qj3Var.j(rybVar);
    }

    @Override // eje
    public final void q(int i) {
        ((qj3) a(i)).k();
    }

    @Override // eje
    public final void release() {
        if (this.r) {
            return;
        }
        byte b = 0;
        for (int i = 0; i < this.f.size(); i++) {
            SparseArray sparseArray = this.f;
            ((qj3) ((uie) sparseArray.get(sparseArray.keyAt(i)))).i();
        }
        hj3 hj3Var = this.o;
        if (hj3Var != null) {
            synchronized (hj3Var) {
                try {
                    hj3Var.e.e(new dj3(hj3Var, b));
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    throw new IllegalStateException(e);
                }
            }
            this.o = null;
        }
        qj3 qj3Var = this.n;
        if (qj3Var != null) {
            qj3Var.i();
            this.n = null;
        }
        this.g.submit(new o47(this, (byte) 14));
        this.g.shutdown();
        try {
            this.g.awaitTermination(1000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            flf.d("MultiInputVG", "Thread interrupted while waiting for executor service termination");
        }
        this.r = true;
    }
}
