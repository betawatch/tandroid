// default package

import android.graphics.Bitmap;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class p64 extends a1a implements hd5 {
    public static final ByteBuffer q = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());
    public final dt4 e;
    public final long f;
    public final AtomicLong g;
    public final ConcurrentLinkedQueue h;
    public final ConcurrentLinkedQueue i;
    public volatile boolean j;
    public long k;
    public boolean l;
    public boolean m;
    public long n;
    public wb3 o;
    public boolean p;

    public p64(dt4 dt4Var, aye ayeVar, tq7 tq7Var, un2 un2Var, long j) {
        super(dt4Var, tq7Var);
        this.e = dt4Var;
        this.f = j;
        this.g = new AtomicLong();
        this.h = new ConcurrentLinkedQueue();
        this.i = new ConcurrentLinkedQueue();
        un2Var.E(ayeVar);
    }

    @Override // x0a
    public final Surface a() {
        throw new UnsupportedOperationException();
    }

    @Override // x0a
    public final wb3 b() {
        if (this.o == null) {
            wb3 wb3Var = (wb3) this.h.poll();
            this.o = wb3Var;
            if (!this.m) {
                if (wb3Var == null) {
                    wb3 wb3Var2 = new wb3(2, 0);
                    this.o = wb3Var2;
                    wb3Var2.c = q;
                } else {
                    long j = this.n;
                    wb3Var.c.getClass();
                    this.n = j - r0.capacity();
                }
            }
        }
        return this.o;
    }

    @Override // u08
    public final void c(jy3 jy3Var, long j, dt4 dt4Var, boolean z) {
        AtomicLong atomicLong = this.g;
        this.k = atomicLong.get();
        this.l = z;
        atomicLong.addAndGet(j);
        this.p = false;
    }

    @Override // x0a
    public final int d() {
        throw new UnsupportedOperationException();
    }

    @Override // x0a
    public final int e(Bitmap bitmap, jv2 jv2Var) {
        throw new UnsupportedOperationException();
    }

    @Override // x0a
    public final void f() {
        throw new UnsupportedOperationException();
    }

    @Override // x0a
    public final boolean g() {
        wb3 wb3Var = this.o;
        wb3Var.getClass();
        this.o = null;
        if (wb3Var.isEndOfStream()) {
            this.j = true;
        } else {
            long j = this.k + this.f + wb3Var.e;
            wb3Var.e = j;
            if (!this.l && j >= this.g.get() + this.f) {
                this.p = true;
            }
            if (this.p) {
                wb3Var.clear();
                wb3Var.e = 0L;
                this.h.add(wb3Var);
            } else {
                this.i.add(wb3Var);
            }
        }
        if (!this.m) {
            int size = this.i.size() + this.h.size();
            long j2 = this.n;
            wb3Var.c.getClass();
            long capacity = j2 + r0.capacity();
            this.n = capacity;
            this.m = size >= 10 && (size >= 200 || capacity >= 2097152);
        }
        return true;
    }

    @Override // x0a
    public final boolean h(long j) {
        throw new UnsupportedOperationException();
    }

    @Override // a1a
    public final wb3 k() {
        return (wb3) this.i.peek();
    }

    @Override // a1a
    public final dt4 l() {
        return this.e;
    }

    @Override // a1a
    public final boolean m() {
        return this.j && this.i.isEmpty();
    }

    @Override // a1a
    public final void p() {
        wb3 wb3Var = (wb3) this.i.remove();
        wb3Var.clear();
        wb3Var.e = 0L;
        this.h.add(wb3Var);
    }

    @Override // a1a
    public final hd5 j(jy3 jy3Var, dt4 dt4Var, int i) {
        return this;
    }
}
