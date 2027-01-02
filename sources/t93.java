// default package

import android.util.SparseArray;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class t93 {
    public int b;
    public long h;
    public long j;
    public boolean k;
    public final SparseArray a = new SparseArray();
    public g40 c = g40.e;
    public int d = -1;
    public r93[] e = new r93[0];
    public long f = -9223372036854775807L;
    public long g = -1;
    public long i = Long.MAX_VALUE;

    public final int a(g40 g40Var, long j) {
        c();
        c();
        g40 g40Var2 = this.c;
        if (g40Var.a != g40Var2.a || !l1h.a(g40Var) || !l1h.a(g40Var2)) {
            throw new j40("Can not add source. MixerFormat=" + this.c, g40Var);
        }
        long s = ojf.s(g40Var.a, j - this.f);
        int i = this.b;
        this.b = i + 1;
        this.a.append(i, new s93(this, g40Var, ej1.a(g40Var.b, this.c.b), s));
        LinkedHashMap linkedHashMap = t83.a;
        synchronized (t83.class) {
        }
        return i;
    }

    public final r93 b(long j) {
        ByteBuffer order = ByteBuffer.allocateDirect(this.d * this.c.d).order(ByteOrder.nativeOrder());
        order.mark();
        return new r93(order, j, j + this.d);
    }

    public final void c() {
        d7i.p("Audio mixer is not configured.", !this.c.equals(g40.e));
    }

    public final void d(g40 g40Var) {
        d7i.p("Audio mixer already configured.", this.c.equals(g40.e));
        if (!l1h.a(g40Var)) {
            throw new j40("Can not mix to this AudioFormat.", g40Var);
        }
        this.c = g40Var;
        this.d = (500 * g40Var.a) / 1000;
        this.f = 0L;
        LinkedHashMap linkedHashMap = t83.a;
        synchronized (t83.class) {
        }
        this.e = new r93[]{b(0L), b(this.d)};
        this.g = Math.min(this.i, this.h + this.d);
    }

    public final ByteBuffer e() {
        c();
        if (f()) {
            return k40.a;
        }
        long j = this.i;
        if (this.a.size() == 0) {
            j = Math.min(j, this.j);
        }
        for (int i = 0; i < this.a.size(); i++) {
            j = Math.min(j, ((s93) this.a.valueAt(i)).a);
        }
        if (j <= this.h) {
            return k40.a;
        }
        r93 r93Var = this.e[0];
        long min = Math.min(j, r93Var.b);
        ByteBuffer duplicate = ((ByteBuffer) r93Var.c).duplicate();
        duplicate.position(((int) (this.h - r93Var.a)) * this.c.d).limit(((int) (min - r93Var.a)) * this.c.d);
        ByteBuffer order = duplicate.slice().order(ByteOrder.nativeOrder());
        if (min == r93Var.b) {
            r93[] r93VarArr = this.e;
            r93 r93Var2 = r93VarArr[1];
            r93VarArr[0] = r93Var2;
            r93VarArr[1] = b(r93Var2.b);
        }
        this.h = min;
        this.g = Math.min(this.i, min + this.d);
        order.remaining();
        LinkedHashMap linkedHashMap = t83.a;
        synchronized (t83.class) {
        }
        if (!this.k && f()) {
            t83.c();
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
            String str = ojf.a;
            d7i.p("Source not found.", sparseArray.indexOfKey(i) >= 0);
            s93 s93Var = (s93) sparseArray.get(i);
            if (s93Var.a < this.g) {
                long min = Math.min(s93Var.a + (byteBuffer.remaining() / s93Var.b.d), this.g);
                if (s93Var.c.d) {
                    s93Var.a(min, byteBuffer);
                    return;
                }
                long j2 = s93Var.a;
                long j3 = this.h;
                if (j2 < j3) {
                    s93Var.a(Math.min(min, j3), byteBuffer);
                    if (s93Var.a == min) {
                        return;
                    }
                }
                r93[] r93VarArr = this.e;
                int length = r93VarArr.length;
                int i2 = 0;
                while (i2 < length) {
                    r93 r93Var = r93VarArr[i2];
                    long j4 = s93Var.a;
                    if (j4 < r93Var.b) {
                        int i3 = ((int) (j4 - r93Var.a)) * this.c.d;
                        ByteBuffer byteBuffer2 = (ByteBuffer) r93Var.c;
                        byteBuffer2.position(byteBuffer2.position() + i3);
                        long min2 = Math.min(min, r93Var.b);
                        ByteBuffer byteBuffer3 = (ByteBuffer) r93Var.c;
                        g40 g40Var = this.c;
                        d7i.f(min2 >= s93Var.a);
                        int i4 = (int) (min2 - s93Var.a);
                        g40 g40Var2 = s93Var.b;
                        ej1 ej1Var = s93Var.c;
                        s93Var.d.getClass();
                        j = min;
                        l1h.c(byteBuffer, g40Var2, byteBuffer3, g40Var, ej1Var, i4, true);
                        s93Var.a = min2;
                        ((ByteBuffer) r93Var.c).reset();
                        if (s93Var.a == j) {
                            break;
                        }
                    } else {
                        j = min;
                    }
                    i2++;
                    min = j;
                }
                LinkedHashMap linkedHashMap = t83.a;
                synchronized (t83.class) {
                }
            }
        }
    }
}
