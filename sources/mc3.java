// default package

import android.util.SparseArray;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class mc3 {
    public int b;
    public long h;
    public long j;
    public boolean k;
    public final SparseArray a = new SparseArray();
    public m40 c = m40.e;
    public int d = -1;
    public kc3[] e = new kc3[0];
    public long f = -9223372036854775807L;
    public long g = -1;
    public long i = Long.MAX_VALUE;

    public final int a(m40 m40Var, long j) {
        c();
        c();
        m40 m40Var2 = this.c;
        if (m40Var.a != m40Var2.a || !jqg.a(m40Var) || !jqg.a(m40Var2)) {
            throw new p40("Can not add source. MixerFormat=" + this.c, m40Var);
        }
        long s = t7f.s(m40Var.a, j - this.f);
        int i = this.b;
        this.b = i + 1;
        this.a.append(i, new lc3(this, m40Var, bk1.a(m40Var.b, this.c.b), s));
        LinkedHashMap linkedHashMap = mb3.a;
        synchronized (mb3.class) {
        }
        return i;
    }

    public final kc3 b(long j) {
        ByteBuffer order = ByteBuffer.allocateDirect(this.d * this.c.d).order(ByteOrder.nativeOrder());
        order.mark();
        return new kc3(order, j, j + this.d);
    }

    public final void c() {
        evh.p("Audio mixer is not configured.", !this.c.equals(m40.e));
    }

    public final void d(m40 m40Var) {
        evh.p("Audio mixer already configured.", this.c.equals(m40.e));
        if (!jqg.a(m40Var)) {
            throw new p40("Can not mix to this AudioFormat.", m40Var);
        }
        this.c = m40Var;
        this.d = (500 * m40Var.a) / 1000;
        this.f = 0L;
        LinkedHashMap linkedHashMap = mb3.a;
        synchronized (mb3.class) {
        }
        this.e = new kc3[]{b(0L), b(this.d)};
        this.g = Math.min(this.i, this.h + this.d);
    }

    public final ByteBuffer e() {
        c();
        if (f()) {
            return q40.a;
        }
        long j = this.i;
        if (this.a.size() == 0) {
            j = Math.min(j, this.j);
        }
        for (int i = 0; i < this.a.size(); i++) {
            j = Math.min(j, ((lc3) this.a.valueAt(i)).a);
        }
        if (j <= this.h) {
            return q40.a;
        }
        kc3 kc3Var = this.e[0];
        long min = Math.min(j, kc3Var.b);
        ByteBuffer duplicate = ((ByteBuffer) kc3Var.c).duplicate();
        duplicate.position(((int) (this.h - kc3Var.a)) * this.c.d).limit(((int) (min - kc3Var.a)) * this.c.d);
        ByteBuffer order = duplicate.slice().order(ByteOrder.nativeOrder());
        if (min == kc3Var.b) {
            kc3[] kc3VarArr = this.e;
            kc3 kc3Var2 = kc3VarArr[1];
            kc3VarArr[0] = kc3Var2;
            kc3VarArr[1] = b(kc3Var2.b);
        }
        this.h = min;
        this.g = Math.min(this.i, min + this.d);
        order.remaining();
        LinkedHashMap linkedHashMap = mb3.a;
        synchronized (mb3.class) {
        }
        if (!this.k && f()) {
            mb3.c();
            this.k = true;
        }
        return order;
    }

    public final boolean f() {
        c();
        long j = this.h;
        if (j < this.i) {
            return j >= this.j && this.a.size() == 0;
        }
        return true;
    }

    public final void g(int i, ByteBuffer byteBuffer) {
        long j;
        c();
        if (byteBuffer.hasRemaining()) {
            SparseArray sparseArray = this.a;
            String str = t7f.a;
            evh.p("Source not found.", sparseArray.indexOfKey(i) >= 0);
            lc3 lc3Var = (lc3) sparseArray.get(i);
            if (lc3Var.a < this.g) {
                long min = Math.min(lc3Var.a + (byteBuffer.remaining() / lc3Var.b.d), this.g);
                if (lc3Var.c.d) {
                    lc3Var.a(min, byteBuffer);
                    return;
                }
                long j2 = lc3Var.a;
                long j3 = this.h;
                if (j2 < j3) {
                    lc3Var.a(Math.min(min, j3), byteBuffer);
                    if (lc3Var.a == min) {
                        return;
                    }
                }
                kc3[] kc3VarArr = this.e;
                int length = kc3VarArr.length;
                int i2 = 0;
                while (i2 < length) {
                    kc3 kc3Var = kc3VarArr[i2];
                    long j4 = lc3Var.a;
                    if (j4 < kc3Var.b) {
                        int i3 = ((int) (j4 - kc3Var.a)) * this.c.d;
                        ByteBuffer byteBuffer2 = (ByteBuffer) kc3Var.c;
                        byteBuffer2.position(byteBuffer2.position() + i3);
                        long min2 = Math.min(min, kc3Var.b);
                        ByteBuffer byteBuffer3 = (ByteBuffer) kc3Var.c;
                        m40 m40Var = this.c;
                        evh.f(min2 >= lc3Var.a);
                        int i4 = (int) (min2 - lc3Var.a);
                        m40 m40Var2 = lc3Var.b;
                        bk1 bk1Var = lc3Var.c;
                        lc3Var.d.getClass();
                        j = min;
                        jqg.c(byteBuffer, m40Var2, byteBuffer3, m40Var, bk1Var, i4, true);
                        lc3Var.a = min2;
                        ((ByteBuffer) kc3Var.c).reset();
                        if (lc3Var.a == j) {
                            break;
                        }
                    } else {
                        j = min;
                    }
                    i2++;
                    min = j;
                }
                LinkedHashMap linkedHashMap = mb3.a;
                synchronized (mb3.class) {
                }
            }
        }
    }
}
