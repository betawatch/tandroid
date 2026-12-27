// default package

import android.graphics.Bitmap;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class fa4 extends paa implements lh5 {
    public static final ByteBuffer q = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());
    public final cx4 e;
    public final long f;
    public final AtomicLong g;
    public final ConcurrentLinkedQueue h;
    public final ConcurrentLinkedQueue i;
    public volatile boolean j;
    public long k;
    public boolean l;
    public boolean m;
    public long n;
    public te3 o;
    public boolean p;

    public fa4(cx4 cx4Var, y6e y6eVar, xx7 xx7Var, jq2 jq2Var, long j) {
        super(cx4Var, xx7Var);
        this.e = cx4Var;
        this.f = j;
        this.g = new AtomicLong();
        this.h = new ConcurrentLinkedQueue();
        this.i = new ConcurrentLinkedQueue();
        jq2Var.A(y6eVar);
    }

    @Override // maa
    public final Surface a() {
        throw new UnsupportedOperationException();
    }

    @Override // maa
    public final te3 b() {
        if (this.o == null) {
            te3 te3Var = (te3) this.h.poll();
            this.o = te3Var;
            if (!this.m) {
                if (te3Var == null) {
                    te3 te3Var2 = new te3(2, 0);
                    this.o = te3Var2;
                    te3Var2.c = q;
                } else {
                    long j = this.n;
                    te3Var.c.getClass();
                    this.n = j - r0.capacity();
                }
            }
        }
        return this.o;
    }

    @Override // k88
    public final void c(l14 l14Var, long j, cx4 cx4Var, boolean z) {
        AtomicLong atomicLong = this.g;
        this.k = atomicLong.get();
        this.l = z;
        atomicLong.addAndGet(j);
        this.p = false;
    }

    @Override // maa
    public final int d() {
        throw new UnsupportedOperationException();
    }

    @Override // maa
    public final int e(Bitmap bitmap, by2 by2Var) {
        throw new UnsupportedOperationException();
    }

    @Override // maa
    public final void f() {
        throw new UnsupportedOperationException();
    }

    @Override // maa
    public final boolean g() {
        te3 te3Var = this.o;
        te3Var.getClass();
        this.o = null;
        if (te3Var.isEndOfStream()) {
            this.j = true;
        } else {
            long j = this.k + this.f + te3Var.e;
            te3Var.e = j;
            if (!this.l && j >= this.g.get() + this.f) {
                this.p = true;
            }
            if (this.p) {
                te3Var.clear();
                te3Var.e = 0L;
                this.h.add(te3Var);
            } else {
                this.i.add(te3Var);
            }
        }
        if (!this.m) {
            int size = this.i.size() + this.h.size();
            long j2 = this.n;
            te3Var.c.getClass();
            long capacity = j2 + r0.capacity();
            this.n = capacity;
            this.m = size >= 10 && (size >= 200 || capacity >= 2097152);
        }
        return true;
    }

    @Override // maa
    public final boolean h(long j) {
        throw new UnsupportedOperationException();
    }

    @Override // paa
    public final te3 k() {
        return (te3) this.i.peek();
    }

    @Override // paa
    public final cx4 l() {
        return this.e;
    }

    @Override // paa
    public final boolean m() {
        return this.j && this.i.isEmpty();
    }

    @Override // paa
    public final void p() {
        te3 te3Var = (te3) this.i.remove();
        te3Var.clear();
        te3Var.e = 0L;
        this.h.add(te3Var);
    }

    @Override // paa
    public final lh5 j(l14 l14Var, cx4 cx4Var, int i) {
        return this;
    }
}
