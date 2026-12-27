// default package

import android.graphics.Bitmap;
import android.util.SparseArray;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.LinkedHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class v20 implements jh5 {
    public final b50 a;
    public final ConcurrentLinkedQueue b;
    public final ConcurrentLinkedQueue c;
    public final ConcurrentLinkedQueue d;
    public final AtomicLong e;
    public final t2b f;
    public a50 g;
    public a50 h;
    public boolean i;
    public boolean j;
    public long k;
    public boolean l;
    public boolean m;
    public boolean n;

    public v20(b50 b50Var, k14 k14Var, bx4 bx4Var) {
        b50 b50Var2 = new b50(bx4Var);
        v2h.e(b50Var2, (b50Var2.c == -1 || b50Var2.a == -1 || b50Var2.b == -1) ? false : true);
        this.b = new ConcurrentLinkedQueue();
        ByteBuffer order = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());
        for (int i = 0; i < 10; i++) {
            se3 se3Var = new se3(2, 0);
            se3Var.c = order;
            this.b.add(se3Var);
        }
        this.c = new ConcurrentLinkedQueue();
        this.d = new ConcurrentLinkedQueue();
        t2b t2bVar = new t2b();
        b50 b50Var3 = b50.e;
        t2bVar.d = b50Var3;
        t2bVar.e = b50Var3;
        t2bVar.b = -9223372036854775807L;
        t2bVar.c = -9223372036854775807L;
        ByteBuffer byteBuffer = f50.a;
        t2bVar.f = byteBuffer;
        t2bVar.g = byteBuffer;
        t2bVar.h = byteBuffer;
        this.f = t2bVar;
        a50 a50Var = new a50(k14Var.h);
        this.g = a50Var;
        b50 a = a50Var.a(b50Var2);
        a50 a50Var2 = this.g;
        d50 d50Var = d50.d;
        a50Var2.b(d50Var);
        a50 i2 = i(k14Var, bx4Var.m, a, b50Var, t2bVar);
        this.h = i2;
        i2.b(d50Var);
        b50 b50Var4 = this.h.d;
        this.a = b50Var4;
        v2h.e(b50Var4, b50Var4.c == 2);
        this.e = new AtomicLong(-9223372036854775807L);
        this.k = -9223372036854775807L;
    }

    public static a50 i(k14 k14Var, ys7 ys7Var, b50 b50Var, b50 b50Var2, t2b t2bVar) {
        int i;
        p06 p06Var = new p06(4);
        p06Var.c(t2bVar);
        k14Var.getClass();
        p06Var.d(k14Var.f.a);
        int i2 = b50Var2.a;
        int i3 = b50Var2.b;
        if (i2 != -1) {
            l6b l6bVar = new l6b(false);
            v2h.f(i2 == -1 || i2 > 0);
            l6bVar.c = i2;
            p06Var.c(l6bVar);
        }
        if (i3 == 1 || i3 == 2) {
            kl1 kl1Var = new kl1();
            SparseArray sparseArray = (SparseArray) kl1Var.j;
            ll1 a = ll1.a(1, i3);
            sparseArray.put(a.a, a);
            ll1 a2 = ll1.a(2, i3);
            sparseArray.put(a2.a, a2);
            p06Var.c(kl1Var);
        }
        a50 a50Var = new a50(p06Var.g());
        b50 a3 = a50Var.a(b50Var);
        if ((i2 == -1 || i2 == a3.a) && ((i3 == -1 || i3 == a3.b) && ((i = b50Var2.c) == -1 || i == a3.c))) {
            return a50Var;
        }
        throw new e50("Audio can not be modified to match downstream format", b50Var);
    }

    @Override // n9a
    public final Surface a() {
        throw new UnsupportedOperationException();
    }

    @Override // n9a
    public final se3 b() {
        v2h.q(!this.m);
        if (this.d.isEmpty()) {
            return (se3) this.b.peek();
        }
        return null;
    }

    @Override // n78
    public final void c(k14 k14Var, long j, bx4 bx4Var, boolean z) {
        v2h.q(!this.m);
        if (bx4Var == null) {
            v2h.p("Could not generate silent audio because duration is unknown.", j != -9223372036854775807L);
        } else {
            v2h.q(ht7.i(bx4Var.t));
            b50 b50Var = new b50(bx4Var);
            v2h.p(b50Var, (b50Var.c == -1 || b50Var.a == -1 || b50Var.b == -1) ? false : true);
        }
        this.d.add(new u20(k14Var, j, bx4Var, z));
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
        v2h.q(!this.m);
        v2h.q(this.d.isEmpty());
        se3 se3Var = (se3) this.b.remove();
        this.c.add(se3Var);
        this.e.compareAndSet(-9223372036854775807L, se3Var.e);
        LinkedHashMap linkedHashMap = ie3.a;
        synchronized (ie3.class) {
        }
        return true;
    }

    @Override // n9a
    public final boolean h(long j) {
        throw new UnsupportedOperationException();
    }

    public final ByteBuffer j() {
        ByteBuffer d;
        ys7 ys7Var;
        boolean z;
        b50 b50Var;
        v2h.q(!this.m);
        if (this.i) {
            if (this.g.f()) {
                a50 a50Var = this.g;
                while (true) {
                    ByteBuffer l = l();
                    if (l.hasRemaining()) {
                        a50Var.i(l);
                        if (l.hasRemaining()) {
                            break;
                        }
                    } else if (n()) {
                        a50Var.h();
                    }
                }
            }
            if (this.h.f()) {
                a50 a50Var2 = this.h;
                while (true) {
                    ByteBuffer k = k();
                    if (k.hasRemaining()) {
                        a50Var2.i(k);
                        if (k.hasRemaining()) {
                            break;
                        }
                    } else {
                        if (this.g.f() ? this.g.e() : n()) {
                            a50Var2.h();
                        }
                    }
                }
                d = this.h.d();
            } else {
                d = k();
            }
        } else {
            d = f50.a;
        }
        if (d.hasRemaining()) {
            d.remaining();
            LinkedHashMap linkedHashMap = ie3.a;
            synchronized (ie3.class) {
            }
            return d;
        }
        if (!m() && !this.d.isEmpty()) {
            t2b t2bVar = this.f;
            b50 b50Var2 = this.a;
            u20 u20Var = (u20) this.d.poll();
            u20Var.getClass();
            long j = u20Var.b;
            k14 k14Var = u20Var.a;
            this.l = u20Var.d;
            bx4 bx4Var = u20Var.c;
            if (bx4Var != null) {
                this.k = j;
                b50Var = new b50(bx4Var);
                ys7Var = bx4Var.m;
                z = false;
            } else {
                if (k14Var.f.a.isEmpty()) {
                    this.k = k14Var.b(j);
                } else {
                    this.k = j;
                }
                this.e.compareAndSet(-9223372036854775807L, 0L);
                ys7Var = null;
                z = true;
                b50Var = b50Var2;
            }
            long j2 = this.k;
            t2bVar.getClass();
            v2h.f(j2 >= 0 || j2 == -9223372036854775807L);
            t2bVar.c = j2;
            if (this.i) {
                a50 a50Var3 = new a50(k14Var.h);
                this.g = a50Var3;
                this.h = i(k14Var, ys7Var, a50Var3.a(b50Var), b50Var2, t2bVar);
            }
            c50 c50Var = new c50((byte) 0);
            c50Var.a = 0L;
            d50 a = c50Var.a();
            this.g.b(a);
            this.h.b(a);
            this.j = false;
            this.i = true;
            if (z) {
                this.g.j();
                this.h.h();
            }
        }
        p();
        return f50.a;
    }

    public final ByteBuffer k() {
        return this.g.f() ? this.g.d() : l();
    }

    public final ByteBuffer l() {
        while (true) {
            ConcurrentLinkedQueue concurrentLinkedQueue = this.c;
            se3 se3Var = (se3) concurrentLinkedQueue.peek();
            if (se3Var == null) {
                return f50.a;
            }
            boolean isEndOfStream = se3Var.isEndOfStream();
            this.j = isEndOfStream;
            ConcurrentLinkedQueue concurrentLinkedQueue2 = this.b;
            if (isEndOfStream) {
                se3 se3Var2 = (se3) concurrentLinkedQueue.remove();
                se3Var2.clear();
                se3Var2.e = 0L;
                concurrentLinkedQueue2.add(se3Var2);
                return f50.a;
            }
            ByteBuffer byteBuffer = se3Var.c;
            byteBuffer.getClass();
            if (byteBuffer.hasRemaining()) {
                return byteBuffer;
            }
            se3 se3Var3 = (se3) concurrentLinkedQueue.remove();
            se3Var3.clear();
            se3Var3.e = 0L;
            concurrentLinkedQueue2.add(se3Var3);
        }
    }

    public final boolean m() {
        if (!this.i) {
            return false;
        }
        if (!this.c.isEmpty()) {
            return true;
        }
        if (!this.h.f() || this.h.e()) {
            return this.g.f() && !this.g.e();
        }
        return true;
    }

    public final boolean n() {
        return this.j || !this.d.isEmpty();
    }

    public final boolean o() {
        if (this.m) {
            return true;
        }
        if (m() || !this.d.isEmpty()) {
            return false;
        }
        return this.k != -9223372036854775807L ? this.l : this.j;
    }

    public final void p() {
        if (this.n || !o()) {
            return;
        }
        LinkedHashMap linkedHashMap = ie3.a;
        synchronized (ie3.class) {
        }
        this.n = true;
    }
}
