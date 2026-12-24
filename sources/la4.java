// default package

import android.graphics.Bitmap;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class la4 extends xaa implements uh5 {
    public static final ByteBuffer q = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());
    public final ix4 e;
    public final long f;
    public final AtomicLong g;
    public final ConcurrentLinkedQueue h;
    public final ConcurrentLinkedQueue i;
    public volatile boolean j;
    public long k;
    public boolean l;
    public boolean m;
    public long n;
    public bf3 o;
    public boolean p;

    public la4(ix4 ix4Var, unc uncVar, by7 by7Var, rq2 rq2Var, long j) {
        super(ix4Var, by7Var);
        this.e = ix4Var;
        this.f = j;
        this.g = new AtomicLong();
        this.h = new ConcurrentLinkedQueue();
        this.i = new ConcurrentLinkedQueue();
        rq2Var.C(uncVar);
    }

    @Override // uaa
    public final Surface a() {
        throw new UnsupportedOperationException();
    }

    @Override // uaa
    public final bf3 b() {
        if (this.o == null) {
            bf3 bf3Var = (bf3) this.h.poll();
            this.o = bf3Var;
            if (!this.m) {
                if (bf3Var == null) {
                    bf3 bf3Var2 = new bf3(2, 0);
                    this.o = bf3Var2;
                    bf3Var2.c = q;
                } else {
                    long j = this.n;
                    bf3Var.c.getClass();
                    this.n = j - r0.capacity();
                }
            }
        }
        return this.o;
    }

    @Override // p88
    public final void c(q14 q14Var, long j, ix4 ix4Var, boolean z) {
        AtomicLong atomicLong = this.g;
        this.k = atomicLong.get();
        this.l = z;
        atomicLong.addAndGet(j);
        this.p = false;
    }

    @Override // uaa
    public final int d() {
        throw new UnsupportedOperationException();
    }

    @Override // uaa
    public final int e(Bitmap bitmap, jy2 jy2Var) {
        throw new UnsupportedOperationException();
    }

    @Override // uaa
    public final void f() {
        throw new UnsupportedOperationException();
    }

    @Override // uaa
    public final boolean g() {
        bf3 bf3Var = this.o;
        bf3Var.getClass();
        this.o = null;
        if (bf3Var.isEndOfStream()) {
            this.j = true;
        } else {
            long j = this.k + this.f + bf3Var.e;
            bf3Var.e = j;
            if (!this.l && j >= this.g.get() + this.f) {
                this.p = true;
            }
            if (this.p) {
                bf3Var.clear();
                bf3Var.e = 0L;
                this.h.add(bf3Var);
            } else {
                this.i.add(bf3Var);
            }
        }
        if (!this.m) {
            int size = this.i.size() + this.h.size();
            long j2 = this.n;
            bf3Var.c.getClass();
            long capacity = j2 + r0.capacity();
            this.n = capacity;
            this.m = size >= 10 && (size >= 200 || capacity >= 2097152);
        }
        return true;
    }

    @Override // uaa
    public final boolean h(long j) {
        throw new UnsupportedOperationException();
    }

    @Override // xaa
    public final bf3 k() {
        return (bf3) this.i.peek();
    }

    @Override // xaa
    public final ix4 l() {
        return this.e;
    }

    @Override // xaa
    public final boolean m() {
        return this.j && this.i.isEmpty();
    }

    @Override // xaa
    public final void p() {
        bf3 bf3Var = (bf3) this.i.remove();
        bf3Var.clear();
        bf3Var.e = 0L;
        this.h.add(bf3Var);
    }

    @Override // xaa
    public final uh5 j(q14 q14Var, ix4 ix4Var, int i) {
        return this;
    }
}
