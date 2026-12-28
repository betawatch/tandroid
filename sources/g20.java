// default package

import android.graphics.Bitmap;
import android.util.SparseArray;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.LinkedHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class g20 implements hd5 {
    public final m40 a;
    public final ConcurrentLinkedQueue b;
    public final ConcurrentLinkedQueue c;
    public final ConcurrentLinkedQueue d;
    public final AtomicLong e;
    public final usa f;
    public l40 g;
    public l40 h;
    public boolean i;
    public boolean j;
    public long k;
    public boolean l;
    public boolean m;
    public boolean n;

    public g20(m40 m40Var, jy3 jy3Var, dt4 dt4Var) {
        m40 m40Var2 = new m40(dt4Var);
        evh.e(m40Var2, (m40Var2.c == -1 || m40Var2.a == -1 || m40Var2.b == -1) ? false : true);
        this.b = new ConcurrentLinkedQueue();
        ByteBuffer order = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());
        for (int i = 0; i < 10; i++) {
            wb3 wb3Var = new wb3(2, 0);
            wb3Var.c = order;
            this.b.add(wb3Var);
        }
        this.c = new ConcurrentLinkedQueue();
        this.d = new ConcurrentLinkedQueue();
        usa usaVar = new usa();
        m40 m40Var3 = m40.e;
        usaVar.d = m40Var3;
        usaVar.e = m40Var3;
        usaVar.b = -9223372036854775807L;
        usaVar.c = -9223372036854775807L;
        ByteBuffer byteBuffer = q40.a;
        usaVar.f = byteBuffer;
        usaVar.g = byteBuffer;
        usaVar.h = byteBuffer;
        this.f = usaVar;
        l40 l40Var = new l40(jy3Var.h);
        this.g = l40Var;
        m40 a = l40Var.a(m40Var2);
        l40 l40Var2 = this.g;
        o40 o40Var = o40.d;
        l40Var2.b(o40Var);
        l40 i2 = i(jy3Var, dt4Var.m, a, m40Var, usaVar);
        this.h = i2;
        i2.b(o40Var);
        m40 m40Var4 = this.h.d;
        this.a = m40Var4;
        evh.e(m40Var4, m40Var4.c == 2);
        this.e = new AtomicLong(-9223372036854775807L);
        this.k = -9223372036854775807L;
    }

    public static l40 i(jy3 jy3Var, jm7 jm7Var, m40 m40Var, m40 m40Var2, usa usaVar) {
        int i;
        bv5 bv5Var = new bv5(4);
        bv5Var.c(usaVar);
        jy3Var.getClass();
        bv5Var.d(jy3Var.f.a);
        int i2 = m40Var2.a;
        int i3 = m40Var2.b;
        if (i2 != -1) {
            iwa iwaVar = new iwa(false);
            evh.f(i2 == -1 || i2 > 0);
            iwaVar.c = i2;
            bv5Var.c(iwaVar);
        }
        if (i3 == 1 || i3 == 2) {
            ak1 ak1Var = new ak1();
            SparseArray sparseArray = (SparseArray) ak1Var.j;
            bk1 a = bk1.a(1, i3);
            sparseArray.put(a.a, a);
            bk1 a2 = bk1.a(2, i3);
            sparseArray.put(a2.a, a2);
            bv5Var.c(ak1Var);
        }
        l40 l40Var = new l40(bv5Var.g());
        m40 a3 = l40Var.a(m40Var);
        if ((i2 == -1 || i2 == a3.a) && ((i3 == -1 || i3 == a3.b) && ((i = m40Var2.c) == -1 || i == a3.c))) {
            return l40Var;
        }
        throw new p40("Audio can not be modified to match downstream format", m40Var);
    }

    @Override // x0a
    public final Surface a() {
        throw new UnsupportedOperationException();
    }

    @Override // x0a
    public final wb3 b() {
        evh.q(!this.m);
        if (this.d.isEmpty()) {
            return (wb3) this.b.peek();
        }
        return null;
    }

    @Override // u08
    public final void c(jy3 jy3Var, long j, dt4 dt4Var, boolean z) {
        evh.q(!this.m);
        if (dt4Var == null) {
            evh.p("Could not generate silent audio because duration is unknown.", j != -9223372036854775807L);
        } else {
            evh.q(sm7.i(dt4Var.t));
            m40 m40Var = new m40(dt4Var);
            evh.p(m40Var, (m40Var.c == -1 || m40Var.a == -1 || m40Var.b == -1) ? false : true);
        }
        this.d.add(new f20(jy3Var, j, dt4Var, z));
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
        evh.q(!this.m);
        evh.q(this.d.isEmpty());
        wb3 wb3Var = (wb3) this.b.remove();
        this.c.add(wb3Var);
        this.e.compareAndSet(-9223372036854775807L, wb3Var.e);
        LinkedHashMap linkedHashMap = mb3.a;
        synchronized (mb3.class) {
        }
        return true;
    }

    @Override // x0a
    public final boolean h(long j) {
        throw new UnsupportedOperationException();
    }

    public final ByteBuffer j() {
        ByteBuffer d;
        jm7 jm7Var;
        boolean z;
        m40 m40Var;
        evh.q(!this.m);
        if (this.i) {
            if (this.g.f()) {
                l40 l40Var = this.g;
                while (true) {
                    ByteBuffer l = l();
                    if (l.hasRemaining()) {
                        l40Var.i(l);
                        if (l.hasRemaining()) {
                            break;
                        }
                    } else if (n()) {
                        l40Var.h();
                    }
                }
            }
            if (this.h.f()) {
                l40 l40Var2 = this.h;
                while (true) {
                    ByteBuffer k = k();
                    if (k.hasRemaining()) {
                        l40Var2.i(k);
                        if (k.hasRemaining()) {
                            break;
                        }
                    } else {
                        if (this.g.f() ? this.g.e() : n()) {
                            l40Var2.h();
                        }
                    }
                }
                d = this.h.d();
            } else {
                d = k();
            }
        } else {
            d = q40.a;
        }
        if (d.hasRemaining()) {
            d.remaining();
            LinkedHashMap linkedHashMap = mb3.a;
            synchronized (mb3.class) {
            }
            return d;
        }
        if (!m() && !this.d.isEmpty()) {
            usa usaVar = this.f;
            m40 m40Var2 = this.a;
            f20 f20Var = (f20) this.d.poll();
            f20Var.getClass();
            long j = f20Var.b;
            jy3 jy3Var = f20Var.a;
            this.l = f20Var.d;
            dt4 dt4Var = f20Var.c;
            if (dt4Var != null) {
                this.k = j;
                m40Var = new m40(dt4Var);
                jm7Var = dt4Var.m;
                z = false;
            } else {
                if (jy3Var.f.a.isEmpty()) {
                    this.k = jy3Var.b(j);
                } else {
                    this.k = j;
                }
                this.e.compareAndSet(-9223372036854775807L, 0L);
                jm7Var = null;
                z = true;
                m40Var = m40Var2;
            }
            long j2 = this.k;
            usaVar.getClass();
            evh.f(j2 >= 0 || j2 == -9223372036854775807L);
            usaVar.c = j2;
            if (this.i) {
                l40 l40Var3 = new l40(jy3Var.h);
                this.g = l40Var3;
                this.h = i(jy3Var, jm7Var, l40Var3.a(m40Var), m40Var2, usaVar);
            }
            n40 n40Var = new n40((byte) 0);
            n40Var.a = 0L;
            o40 a = n40Var.a();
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
        return q40.a;
    }

    public final ByteBuffer k() {
        return this.g.f() ? this.g.d() : l();
    }

    public final ByteBuffer l() {
        while (true) {
            ConcurrentLinkedQueue concurrentLinkedQueue = this.c;
            wb3 wb3Var = (wb3) concurrentLinkedQueue.peek();
            if (wb3Var == null) {
                return q40.a;
            }
            boolean isEndOfStream = wb3Var.isEndOfStream();
            this.j = isEndOfStream;
            ConcurrentLinkedQueue concurrentLinkedQueue2 = this.b;
            if (isEndOfStream) {
                wb3 wb3Var2 = (wb3) concurrentLinkedQueue.remove();
                wb3Var2.clear();
                wb3Var2.e = 0L;
                concurrentLinkedQueue2.add(wb3Var2);
                return q40.a;
            }
            ByteBuffer byteBuffer = wb3Var.c;
            byteBuffer.getClass();
            if (byteBuffer.hasRemaining()) {
                return byteBuffer;
            }
            wb3 wb3Var3 = (wb3) concurrentLinkedQueue.remove();
            wb3Var3.clear();
            wb3Var3.e = 0L;
            concurrentLinkedQueue2.add(wb3Var3);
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
        LinkedHashMap linkedHashMap = mb3.a;
        synchronized (mb3.class) {
        }
        this.n = true;
    }
}
