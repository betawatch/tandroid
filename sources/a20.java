// default package

import android.graphics.Bitmap;
import android.util.SparseArray;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.LinkedHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class a20 implements t85 {
    public final g40 a;
    public final ConcurrentLinkedQueue b;
    public final ConcurrentLinkedQueue c;
    public final ConcurrentLinkedQueue d;
    public final AtomicLong e;
    public final zia f;
    public f40 g;
    public f40 h;
    public boolean i;
    public boolean j;
    public long k;
    public boolean l;
    public boolean m;
    public boolean n;

    public a20(g40 g40Var, iv3 iv3Var, wo4 wo4Var) {
        g40 g40Var2 = new g40(wo4Var);
        d7i.e(g40Var2, (g40Var2.c == -1 || g40Var2.a == -1 || g40Var2.b == -1) ? false : true);
        this.b = new ConcurrentLinkedQueue();
        ByteBuffer order = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());
        for (int i = 0; i < 10; i++) {
            d93 d93Var = new d93(2, 0);
            d93Var.c = order;
            this.b.add(d93Var);
        }
        this.c = new ConcurrentLinkedQueue();
        this.d = new ConcurrentLinkedQueue();
        zia ziaVar = new zia();
        g40 g40Var3 = g40.e;
        ziaVar.d = g40Var3;
        ziaVar.e = g40Var3;
        ziaVar.b = -9223372036854775807L;
        ziaVar.c = -9223372036854775807L;
        ByteBuffer byteBuffer = k40.a;
        ziaVar.f = byteBuffer;
        ziaVar.g = byteBuffer;
        ziaVar.h = byteBuffer;
        this.f = ziaVar;
        f40 f40Var = new f40(iv3Var.h);
        this.g = f40Var;
        g40 a = f40Var.a(g40Var2);
        f40 f40Var2 = this.g;
        i40 i40Var = i40.d;
        f40Var2.b(i40Var);
        f40 i2 = i(iv3Var, wo4Var.m, a, g40Var, ziaVar);
        this.h = i2;
        i2.b(i40Var);
        g40 g40Var4 = this.h.d;
        this.a = g40Var4;
        d7i.e(g40Var4, g40Var4.c == 2);
        this.e = new AtomicLong(-9223372036854775807L);
        this.k = -9223372036854775807L;
    }

    public static f40 i(iv3 iv3Var, tg7 tg7Var, g40 g40Var, g40 g40Var2, zia ziaVar) {
        int i;
        vp5 vp5Var = new vp5(4);
        vp5Var.c(ziaVar);
        iv3Var.getClass();
        vp5Var.d(iv3Var.f.a);
        int i2 = g40Var2.a;
        int i3 = g40Var2.b;
        if (i2 != -1) {
            pma pmaVar = new pma(false);
            d7i.f(i2 == -1 || i2 > 0);
            pmaVar.c = i2;
            vp5Var.c(pmaVar);
        }
        if (i3 == 1 || i3 == 2) {
            dj1 dj1Var = new dj1();
            SparseArray sparseArray = (SparseArray) dj1Var.j;
            ej1 a = ej1.a(1, i3);
            sparseArray.put(a.a, a);
            ej1 a2 = ej1.a(2, i3);
            sparseArray.put(a2.a, a2);
            vp5Var.c(dj1Var);
        }
        f40 f40Var = new f40(vp5Var.g());
        g40 a3 = f40Var.a(g40Var);
        if ((i2 == -1 || i2 == a3.a) && ((i3 == -1 || i3 == a3.b) && ((i = g40Var2.c) == -1 || i == a3.c))) {
            return f40Var;
        }
        throw new j40("Audio can not be modified to match downstream format", g40Var);
    }

    @Override // ks9
    public final Surface a() {
        throw new UnsupportedOperationException();
    }

    @Override // ks9
    public final d93 b() {
        d7i.q(!this.m);
        if (this.d.isEmpty()) {
            return (d93) this.b.peek();
        }
        return null;
    }

    @Override // nv7
    public final void c(iv3 iv3Var, long j, wo4 wo4Var, boolean z) {
        d7i.q(!this.m);
        if (wo4Var == null) {
            d7i.p("Could not generate silent audio because duration is unknown.", j != -9223372036854775807L);
        } else {
            d7i.q(ch7.i(wo4Var.t));
            g40 g40Var = new g40(wo4Var);
            d7i.p(g40Var, (g40Var.c == -1 || g40Var.a == -1 || g40Var.b == -1) ? false : true);
        }
        this.d.add(new z10(iv3Var, j, wo4Var, z));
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
        d7i.q(!this.m);
        d7i.q(this.d.isEmpty());
        d93 d93Var = (d93) this.b.remove();
        this.c.add(d93Var);
        this.e.compareAndSet(-9223372036854775807L, d93Var.e);
        LinkedHashMap linkedHashMap = t83.a;
        synchronized (t83.class) {
        }
        return true;
    }

    @Override // ks9
    public final boolean h(long j) {
        throw new UnsupportedOperationException();
    }

    public final ByteBuffer j() {
        ByteBuffer d;
        tg7 tg7Var;
        boolean z;
        g40 g40Var;
        d7i.q(!this.m);
        if (this.i) {
            if (this.g.f()) {
                f40 f40Var = this.g;
                while (true) {
                    ByteBuffer l = l();
                    if (l.hasRemaining()) {
                        f40Var.i(l);
                        if (l.hasRemaining()) {
                            break;
                        }
                    } else if (n()) {
                        f40Var.h();
                    }
                }
            }
            if (this.h.f()) {
                f40 f40Var2 = this.h;
                while (true) {
                    ByteBuffer k = k();
                    if (k.hasRemaining()) {
                        f40Var2.i(k);
                        if (k.hasRemaining()) {
                            break;
                        }
                    } else {
                        if (this.g.f() ? this.g.e() : n()) {
                            f40Var2.h();
                        }
                    }
                }
                d = this.h.d();
            } else {
                d = k();
            }
        } else {
            d = k40.a;
        }
        if (d.hasRemaining()) {
            d.remaining();
            LinkedHashMap linkedHashMap = t83.a;
            synchronized (t83.class) {
            }
            return d;
        }
        if (!m() && !this.d.isEmpty()) {
            zia ziaVar = this.f;
            g40 g40Var2 = this.a;
            z10 z10Var = (z10) this.d.poll();
            z10Var.getClass();
            long j = z10Var.b;
            iv3 iv3Var = z10Var.a;
            this.l = z10Var.d;
            wo4 wo4Var = z10Var.c;
            if (wo4Var != null) {
                this.k = j;
                g40Var = new g40(wo4Var);
                tg7Var = wo4Var.m;
                z = false;
            } else {
                if (iv3Var.f.a.isEmpty()) {
                    this.k = iv3Var.b(j);
                } else {
                    this.k = j;
                }
                this.e.compareAndSet(-9223372036854775807L, 0L);
                tg7Var = null;
                z = true;
                g40Var = g40Var2;
            }
            long j2 = this.k;
            ziaVar.getClass();
            d7i.f(j2 >= 0 || j2 == -9223372036854775807L);
            ziaVar.c = j2;
            if (this.i) {
                f40 f40Var3 = new f40(iv3Var.h);
                this.g = f40Var3;
                this.h = i(iv3Var, tg7Var, f40Var3.a(g40Var), g40Var2, ziaVar);
            }
            h40 h40Var = new h40((byte) 0);
            h40Var.a = 0L;
            i40 a = h40Var.a();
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
        return k40.a;
    }

    public final ByteBuffer k() {
        return this.g.f() ? this.g.d() : l();
    }

    public final ByteBuffer l() {
        while (true) {
            ConcurrentLinkedQueue concurrentLinkedQueue = this.c;
            d93 d93Var = (d93) concurrentLinkedQueue.peek();
            if (d93Var == null) {
                return k40.a;
            }
            boolean isEndOfStream = d93Var.isEndOfStream();
            this.j = isEndOfStream;
            ConcurrentLinkedQueue concurrentLinkedQueue2 = this.b;
            if (isEndOfStream) {
                d93 d93Var2 = (d93) concurrentLinkedQueue.remove();
                d93Var2.clear();
                d93Var2.e = 0L;
                concurrentLinkedQueue2.add(d93Var2);
                return k40.a;
            }
            ByteBuffer byteBuffer = d93Var.c;
            byteBuffer.getClass();
            if (byteBuffer.hasRemaining()) {
                return byteBuffer;
            }
            d93 d93Var3 = (d93) concurrentLinkedQueue.remove();
            d93Var3.clear();
            d93Var3.e = 0L;
            concurrentLinkedQueue2.add(d93Var3);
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
        LinkedHashMap linkedHashMap = t83.a;
        synchronized (t83.class) {
        }
        this.n = true;
    }
}
