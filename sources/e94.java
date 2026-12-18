// default package

import android.graphics.Bitmap;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class e94 extends j9a implements ng5 {
    public static final ByteBuffer q = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());
    public final ew4 e;
    public final long f;
    public final AtomicLong g;
    public final ConcurrentLinkedQueue h;
    public final ConcurrentLinkedQueue i;
    public volatile boolean j;
    public long k;
    public boolean l;
    public boolean m;
    public long n;
    public xd3 o;
    public boolean p;

    public e94(ew4 ew4Var, qlc qlcVar, qw7 qw7Var, pp2 pp2Var, long j) {
        super(ew4Var, qw7Var);
        this.e = ew4Var;
        this.f = j;
        this.g = new AtomicLong();
        this.h = new ConcurrentLinkedQueue();
        this.i = new ConcurrentLinkedQueue();
        pp2Var.C(qlcVar);
    }

    @Override // g9a
    public final Surface a() {
        throw new UnsupportedOperationException();
    }

    @Override // g9a
    public final xd3 b() {
        if (this.o == null) {
            xd3 xd3Var = (xd3) this.h.poll();
            this.o = xd3Var;
            if (!this.m) {
                if (xd3Var == null) {
                    xd3 xd3Var2 = new xd3(2, 0);
                    this.o = xd3Var2;
                    xd3Var2.c = q;
                } else {
                    long j = this.n;
                    xd3Var.c.getClass();
                    this.n = j - r0.capacity();
                }
            }
        }
        return this.o;
    }

    @Override // a78
    public final void c(j04 j04Var, long j, ew4 ew4Var, boolean z) {
        AtomicLong atomicLong = this.g;
        this.k = atomicLong.get();
        this.l = z;
        atomicLong.addAndGet(j);
        this.p = false;
    }

    @Override // g9a
    public final int d() {
        throw new UnsupportedOperationException();
    }

    @Override // g9a
    public final int e(Bitmap bitmap, gx2 gx2Var) {
        throw new UnsupportedOperationException();
    }

    @Override // g9a
    public final void f() {
        throw new UnsupportedOperationException();
    }

    @Override // g9a
    public final boolean g() {
        xd3 xd3Var = this.o;
        xd3Var.getClass();
        this.o = null;
        if (xd3Var.isEndOfStream()) {
            this.j = true;
        } else {
            long j = this.k + this.f + xd3Var.e;
            xd3Var.e = j;
            if (!this.l && j >= this.g.get() + this.f) {
                this.p = true;
            }
            if (this.p) {
                xd3Var.clear();
                xd3Var.e = 0L;
                this.h.add(xd3Var);
            } else {
                this.i.add(xd3Var);
            }
        }
        if (!this.m) {
            int size = this.i.size() + this.h.size();
            long j2 = this.n;
            xd3Var.c.getClass();
            long capacity = j2 + r0.capacity();
            this.n = capacity;
            this.m = size >= 10 && (size >= 200 || capacity >= 2097152);
        }
        return true;
    }

    @Override // g9a
    public final boolean h(long j) {
        throw new UnsupportedOperationException();
    }

    @Override // j9a
    public final xd3 k() {
        return (xd3) this.i.peek();
    }

    @Override // j9a
    public final ew4 l() {
        return this.e;
    }

    @Override // j9a
    public final boolean m() {
        return this.j && this.i.isEmpty();
    }

    @Override // j9a
    public final void p() {
        xd3 xd3Var = (xd3) this.i.remove();
        xd3Var.clear();
        xd3Var.e = 0L;
        this.h.add(xd3Var);
    }

    @Override // j9a
    public final ng5 j(j04 j04Var, ew4 ew4Var, int i) {
        return this;
    }
}
