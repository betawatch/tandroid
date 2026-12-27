// default package

import android.graphics.Bitmap;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ea4 extends q9a implements jh5 {
    public static final ByteBuffer q = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());
    public final bx4 e;
    public final long f;
    public final AtomicLong g;
    public final ConcurrentLinkedQueue h;
    public final ConcurrentLinkedQueue i;
    public volatile boolean j;
    public long k;
    public boolean l;
    public boolean m;
    public long n;
    public se3 o;
    public boolean p;

    public ea4(bx4 bx4Var, m5e m5eVar, jx7 jx7Var, iq2 iq2Var, long j) {
        super(bx4Var, jx7Var);
        this.e = bx4Var;
        this.f = j;
        this.g = new AtomicLong();
        this.h = new ConcurrentLinkedQueue();
        this.i = new ConcurrentLinkedQueue();
        iq2Var.A(m5eVar);
    }

    @Override // n9a
    public final Surface a() {
        throw new UnsupportedOperationException();
    }

    @Override // n9a
    public final se3 b() {
        if (this.o == null) {
            se3 se3Var = (se3) this.h.poll();
            this.o = se3Var;
            if (!this.m) {
                if (se3Var == null) {
                    se3 se3Var2 = new se3(2, 0);
                    this.o = se3Var2;
                    se3Var2.c = q;
                } else {
                    long j = this.n;
                    se3Var.c.getClass();
                    this.n = j - r0.capacity();
                }
            }
        }
        return this.o;
    }

    @Override // n78
    public final void c(k14 k14Var, long j, bx4 bx4Var, boolean z) {
        AtomicLong atomicLong = this.g;
        this.k = atomicLong.get();
        this.l = z;
        atomicLong.addAndGet(j);
        this.p = false;
    }

    @Override // n9a
    public final int d() {
        throw new UnsupportedOperationException();
    }

    @Override // n9a
    public final int e(Bitmap bitmap, ay2 ay2Var) {
        throw new UnsupportedOperationException();
    }

    @Override // n9a
    public final void f() {
        throw new UnsupportedOperationException();
    }

    @Override // n9a
    public final boolean g() {
        se3 se3Var = this.o;
        se3Var.getClass();
        this.o = null;
        if (se3Var.isEndOfStream()) {
            this.j = true;
        } else {
            long j = this.k + this.f + se3Var.e;
            se3Var.e = j;
            if (!this.l && j >= this.g.get() + this.f) {
                this.p = true;
            }
            if (this.p) {
                se3Var.clear();
                se3Var.e = 0L;
                this.h.add(se3Var);
            } else {
                this.i.add(se3Var);
            }
        }
        if (!this.m) {
            int size = this.i.size() + this.h.size();
            long j2 = this.n;
            se3Var.c.getClass();
            long capacity = j2 + r0.capacity();
            this.n = capacity;
            this.m = size >= 10 && (size >= 200 || capacity >= 2097152);
        }
        return true;
    }

    @Override // n9a
    public final boolean h(long j) {
        throw new UnsupportedOperationException();
    }

    @Override // q9a
    public final se3 k() {
        return (se3) this.i.peek();
    }

    @Override // q9a
    public final bx4 l() {
        return this.e;
    }

    @Override // q9a
    public final boolean m() {
        return this.j && this.i.isEmpty();
    }

    @Override // q9a
    public final void p() {
        se3 se3Var = (se3) this.i.remove();
        se3Var.clear();
        se3Var.e = 0L;
        this.h.add(se3Var);
    }

    @Override // q9a
    public final jh5 j(k14 k14Var, bx4 bx4Var, int i) {
        return this;
    }
}
