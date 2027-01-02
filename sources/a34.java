// default package

import android.graphics.Bitmap;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class a34 extends ns9 implements t85 {
    public static final ByteBuffer q = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());
    public final wo4 e;
    public final long f;
    public final AtomicLong g;
    public final ConcurrentLinkedQueue h;
    public final ConcurrentLinkedQueue i;
    public volatile boolean j;
    public long k;
    public boolean l;
    public boolean m;
    public long n;
    public d93 o;
    public boolean p;

    public a34(wo4 wo4Var, o9f o9fVar, el7 el7Var, ll2 ll2Var, long j) {
        super(wo4Var, el7Var);
        this.e = wo4Var;
        this.f = j;
        this.g = new AtomicLong();
        this.h = new ConcurrentLinkedQueue();
        this.i = new ConcurrentLinkedQueue();
        ll2Var.F(o9fVar);
    }

    @Override // ks9
    public final Surface a() {
        throw new UnsupportedOperationException();
    }

    @Override // ks9
    public final d93 b() {
        if (this.o == null) {
            d93 d93Var = (d93) this.h.poll();
            this.o = d93Var;
            if (!this.m) {
                if (d93Var == null) {
                    d93 d93Var2 = new d93(2, 0);
                    this.o = d93Var2;
                    d93Var2.c = q;
                } else {
                    long j = this.n;
                    d93Var.c.getClass();
                    this.n = j - r0.capacity();
                }
            }
        }
        return this.o;
    }

    @Override // nv7
    public final void c(iv3 iv3Var, long j, wo4 wo4Var, boolean z) {
        AtomicLong atomicLong = this.g;
        this.k = atomicLong.get();
        this.l = z;
        atomicLong.addAndGet(j);
        this.p = false;
    }

    @Override // ks9
    public final int d() {
        throw new UnsupportedOperationException();
    }

    @Override // ks9
    public final int e(Bitmap bitmap, ys2 ys2Var) {
        throw new UnsupportedOperationException();
    }

    @Override // ks9
    public final void f() {
        throw new UnsupportedOperationException();
    }

    @Override // ks9
    public final boolean g() {
        d93 d93Var = this.o;
        d93Var.getClass();
        this.o = null;
        if (d93Var.isEndOfStream()) {
            this.j = true;
        } else {
            long j = this.k + this.f + d93Var.e;
            d93Var.e = j;
            if (!this.l && j >= this.g.get() + this.f) {
                this.p = true;
            }
            if (this.p) {
                d93Var.clear();
                d93Var.e = 0L;
                this.h.add(d93Var);
            } else {
                this.i.add(d93Var);
            }
        }
        if (!this.m) {
            int size = this.i.size() + this.h.size();
            long j2 = this.n;
            d93Var.c.getClass();
            long capacity = j2 + r0.capacity();
            this.n = capacity;
            this.m = size >= 10 && (size >= 200 || capacity >= 2097152);
        }
        return true;
    }

    @Override // ks9
    public final boolean h(long j) {
        throw new UnsupportedOperationException();
    }

    @Override // ns9
    public final d93 k() {
        return (d93) this.i.peek();
    }

    @Override // ns9
    public final wo4 l() {
        return this.e;
    }

    @Override // ns9
    public final boolean m() {
        return this.j && this.i.isEmpty();
    }

    @Override // ns9
    public final void p() {
        d93 d93Var = (d93) this.i.remove();
        d93Var.clear();
        d93Var.e = 0L;
        this.h.add(d93Var);
    }

    @Override // ns9
    public final t85 j(iv3 iv3Var, wo4 wo4Var, int i) {
        return this;
    }
}
