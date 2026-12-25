// default package

import android.graphics.Bitmap;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ja4 extends x9a implements qh5 {
    public static final ByteBuffer q = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());
    public final gx4 e;
    public final long f;
    public final AtomicLong g;
    public final ConcurrentLinkedQueue h;
    public final ConcurrentLinkedQueue i;
    public volatile boolean j;
    public long k;
    public boolean l;
    public boolean m;
    public long n;
    public ze3 o;
    public boolean p;

    public ja4(gx4 gx4Var, mmc mmcVar, nx7 nx7Var, pq2 pq2Var, long j) {
        super(gx4Var, nx7Var);
        this.e = gx4Var;
        this.f = j;
        this.g = new AtomicLong();
        this.h = new ConcurrentLinkedQueue();
        this.i = new ConcurrentLinkedQueue();
        pq2Var.C(mmcVar);
    }

    @Override // u9a
    public final Surface a() {
        throw new UnsupportedOperationException();
    }

    @Override // u9a
    public final ze3 b() {
        if (this.o == null) {
            ze3 ze3Var = (ze3) this.h.poll();
            this.o = ze3Var;
            if (!this.m) {
                if (ze3Var == null) {
                    ze3 ze3Var2 = new ze3(2, 0);
                    this.o = ze3Var2;
                    ze3Var2.c = q;
                } else {
                    long j = this.n;
                    ze3Var.c.getClass();
                    this.n = j - r0.capacity();
                }
            }
        }
        return this.o;
    }

    @Override // s78
    public final void c(o14 o14Var, long j, gx4 gx4Var, boolean z) {
        AtomicLong atomicLong = this.g;
        this.k = atomicLong.get();
        this.l = z;
        atomicLong.addAndGet(j);
        this.p = false;
    }

    @Override // u9a
    public final int d() {
        throw new UnsupportedOperationException();
    }

    @Override // u9a
    public final int e(Bitmap bitmap, hy2 hy2Var) {
        throw new UnsupportedOperationException();
    }

    @Override // u9a
    public final void f() {
        throw new UnsupportedOperationException();
    }

    @Override // u9a
    public final boolean g() {
        ze3 ze3Var = this.o;
        ze3Var.getClass();
        this.o = null;
        if (ze3Var.isEndOfStream()) {
            this.j = true;
        } else {
            long j = this.k + this.f + ze3Var.e;
            ze3Var.e = j;
            if (!this.l && j >= this.g.get() + this.f) {
                this.p = true;
            }
            if (this.p) {
                ze3Var.clear();
                ze3Var.e = 0L;
                this.h.add(ze3Var);
            } else {
                this.i.add(ze3Var);
            }
        }
        if (!this.m) {
            int size = this.i.size() + this.h.size();
            long j2 = this.n;
            ze3Var.c.getClass();
            long capacity = j2 + r0.capacity();
            this.n = capacity;
            this.m = size >= 10 && (size >= 200 || capacity >= 2097152);
        }
        return true;
    }

    @Override // u9a
    public final boolean h(long j) {
        throw new UnsupportedOperationException();
    }

    @Override // x9a
    public final ze3 k() {
        return (ze3) this.i.peek();
    }

    @Override // x9a
    public final gx4 l() {
        return this.e;
    }

    @Override // x9a
    public final boolean m() {
        return this.j && this.i.isEmpty();
    }

    @Override // x9a
    public final void p() {
        ze3 ze3Var = (ze3) this.i.remove();
        ze3Var.clear();
        ze3Var.e = 0L;
        this.h.add(ze3Var);
    }

    @Override // x9a
    public final qh5 j(o14 o14Var, gx4 gx4Var, int i) {
        return this;
    }
}
