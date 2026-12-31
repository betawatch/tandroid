// default package

import android.graphics.Bitmap;
import android.util.SparseArray;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.LinkedHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class b20 implements pa5 {
    public final h40 a;
    public final ConcurrentLinkedQueue b;
    public final ConcurrentLinkedQueue c;
    public final ConcurrentLinkedQueue d;
    public final AtomicLong e;
    public final wna f;
    public g40 g;
    public g40 h;
    public boolean i;
    public boolean j;
    public long k;
    public boolean l;
    public boolean m;
    public boolean n;

    public b20(h40 h40Var, tw3 tw3Var, qq4 qq4Var) {
        h40 h40Var2 = new h40(qq4Var);
        a7i.e(h40Var2, (h40Var2.c == -1 || h40Var2.a == -1 || h40Var2.b == -1) ? false : true);
        this.b = new ConcurrentLinkedQueue();
        ByteBuffer order = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());
        for (int i = 0; i < 10; i++) {
            ia3 ia3Var = new ia3(2, 0);
            ia3Var.c = order;
            this.b.add(ia3Var);
        }
        this.c = new ConcurrentLinkedQueue();
        this.d = new ConcurrentLinkedQueue();
        wna wnaVar = new wna();
        h40 h40Var3 = h40.e;
        wnaVar.d = h40Var3;
        wnaVar.e = h40Var3;
        wnaVar.b = -9223372036854775807L;
        wnaVar.c = -9223372036854775807L;
        ByteBuffer byteBuffer = l40.a;
        wnaVar.f = byteBuffer;
        wnaVar.g = byteBuffer;
        wnaVar.h = byteBuffer;
        this.f = wnaVar;
        g40 g40Var = new g40(tw3Var.h);
        this.g = g40Var;
        h40 a = g40Var.a(h40Var2);
        g40 g40Var2 = this.g;
        j40 j40Var = j40.d;
        g40Var2.b(j40Var);
        g40 i2 = i(tw3Var, qq4Var.m, a, h40Var, wnaVar);
        this.h = i2;
        i2.b(j40Var);
        h40 h40Var4 = this.h.d;
        this.a = h40Var4;
        a7i.e(h40Var4, h40Var4.c == 2);
        this.e = new AtomicLong(-9223372036854775807L);
        this.k = -9223372036854775807L;
    }

    public static g40 i(tw3 tw3Var, ij7 ij7Var, h40 h40Var, h40 h40Var2, wna wnaVar) {
        int i;
        tr5 tr5Var = new tr5(4);
        tr5Var.c(wnaVar);
        tw3Var.getClass();
        tr5Var.d(tw3Var.f.a);
        int i2 = h40Var2.a;
        int i3 = h40Var2.b;
        if (i2 != -1) {
            lra lraVar = new lra(false);
            a7i.f(i2 == -1 || i2 > 0);
            lraVar.c = i2;
            tr5Var.c(lraVar);
        }
        if (i3 == 1 || i3 == 2) {
            kj1 kj1Var = new kj1();
            SparseArray sparseArray = (SparseArray) kj1Var.j;
            lj1 a = lj1.a(1, i3);
            sparseArray.put(a.a, a);
            lj1 a2 = lj1.a(2, i3);
            sparseArray.put(a2.a, a2);
            tr5Var.c(kj1Var);
        }
        g40 g40Var = new g40(tr5Var.g());
        h40 a3 = g40Var.a(h40Var);
        if ((i2 == -1 || i2 == a3.a) && ((i3 == -1 || i3 == a3.b) && ((i = h40Var2.c) == -1 || i == a3.c))) {
            return g40Var;
        }
        throw new k40("Audio can not be modified to match downstream format", h40Var);
    }

    @Override // sw9
    public final Surface a() {
        throw new UnsupportedOperationException();
    }

    @Override // sw9
    public final ia3 b() {
        a7i.q(!this.m);
        if (this.d.isEmpty()) {
            return (ia3) this.b.peek();
        }
        return null;
    }

    @Override // dy7
    public final void c(tw3 tw3Var, long j, qq4 qq4Var, boolean z) {
        a7i.q(!this.m);
        if (qq4Var == null) {
            a7i.p("Could not generate silent audio because duration is unknown.", j != -9223372036854775807L);
        } else {
            a7i.q(rj7.i(qq4Var.t));
            h40 h40Var = new h40(qq4Var);
            a7i.p(h40Var, (h40Var.c == -1 || h40Var.a == -1 || h40Var.b == -1) ? false : true);
        }
        this.d.add(new a20(tw3Var, j, qq4Var, z));
    }

    @Override // sw9
    public final int d() {
        throw new UnsupportedOperationException();
    }

    @Override // sw9
    public final int e(Bitmap bitmap, vt2 vt2Var) {
        throw new UnsupportedOperationException();
    }

    @Override // sw9
    public final void f() {
        throw new UnsupportedOperationException();
    }

    @Override // sw9
    public final boolean g() {
        a7i.q(!this.m);
        a7i.q(this.d.isEmpty());
        ia3 ia3Var = (ia3) this.b.remove();
        this.c.add(ia3Var);
        this.e.compareAndSet(-9223372036854775807L, ia3Var.e);
        LinkedHashMap linkedHashMap = y93.a;
        synchronized (y93.class) {
        }
        return true;
    }

    @Override // sw9
    public final boolean h(long j) {
        throw new UnsupportedOperationException();
    }

    public final ByteBuffer j() {
        ByteBuffer d;
        ij7 ij7Var;
        boolean z;
        h40 h40Var;
        a7i.q(!this.m);
        if (this.i) {
            if (this.g.f()) {
                g40 g40Var = this.g;
                while (true) {
                    ByteBuffer l = l();
                    if (l.hasRemaining()) {
                        g40Var.i(l);
                        if (l.hasRemaining()) {
                            break;
                        }
                    } else if (n()) {
                        g40Var.h();
                    }
                }
            }
            if (this.h.f()) {
                g40 g40Var2 = this.h;
                while (true) {
                    ByteBuffer k = k();
                    if (k.hasRemaining()) {
                        g40Var2.i(k);
                        if (k.hasRemaining()) {
                            break;
                        }
                    } else {
                        if (this.g.f() ? this.g.e() : n()) {
                            g40Var2.h();
                        }
                    }
                }
                d = this.h.d();
            } else {
                d = k();
            }
        } else {
            d = l40.a;
        }
        if (d.hasRemaining()) {
            d.remaining();
            LinkedHashMap linkedHashMap = y93.a;
            synchronized (y93.class) {
            }
            return d;
        }
        if (!m() && !this.d.isEmpty()) {
            wna wnaVar = this.f;
            h40 h40Var2 = this.a;
            a20 a20Var = (a20) this.d.poll();
            a20Var.getClass();
            long j = a20Var.b;
            tw3 tw3Var = a20Var.a;
            this.l = a20Var.d;
            qq4 qq4Var = a20Var.c;
            if (qq4Var != null) {
                this.k = j;
                h40Var = new h40(qq4Var);
                ij7Var = qq4Var.m;
                z = false;
            } else {
                if (tw3Var.f.a.isEmpty()) {
                    this.k = tw3Var.b(j);
                } else {
                    this.k = j;
                }
                this.e.compareAndSet(-9223372036854775807L, 0L);
                ij7Var = null;
                z = true;
                h40Var = h40Var2;
            }
            long j2 = this.k;
            wnaVar.getClass();
            a7i.f(j2 >= 0 || j2 == -9223372036854775807L);
            wnaVar.c = j2;
            if (this.i) {
                g40 g40Var3 = new g40(tw3Var.h);
                this.g = g40Var3;
                this.h = i(tw3Var, ij7Var, g40Var3.a(h40Var), h40Var2, wnaVar);
            }
            i40 i40Var = new i40((byte) 0);
            i40Var.a = 0L;
            j40 a = i40Var.a();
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
        return l40.a;
    }

    public final ByteBuffer k() {
        return this.g.f() ? this.g.d() : l();
    }

    public final ByteBuffer l() {
        while (true) {
            ConcurrentLinkedQueue concurrentLinkedQueue = this.c;
            ia3 ia3Var = (ia3) concurrentLinkedQueue.peek();
            if (ia3Var == null) {
                return l40.a;
            }
            boolean isEndOfStream = ia3Var.isEndOfStream();
            this.j = isEndOfStream;
            ConcurrentLinkedQueue concurrentLinkedQueue2 = this.b;
            if (isEndOfStream) {
                ia3 ia3Var2 = (ia3) concurrentLinkedQueue.remove();
                ia3Var2.clear();
                ia3Var2.e = 0L;
                concurrentLinkedQueue2.add(ia3Var2);
                return l40.a;
            }
            ByteBuffer byteBuffer = ia3Var.c;
            byteBuffer.getClass();
            if (byteBuffer.hasRemaining()) {
                return byteBuffer;
            }
            ia3 ia3Var3 = (ia3) concurrentLinkedQueue.remove();
            ia3Var3.clear();
            ia3Var3.e = 0L;
            concurrentLinkedQueue2.add(ia3Var3);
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
        LinkedHashMap linkedHashMap = y93.a;
        synchronized (y93.class) {
        }
        this.n = true;
    }
}
