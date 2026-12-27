// default package

import android.util.SparseArray;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class if3 {
    public int b;
    public long h;
    public long j;
    public boolean k;
    public final SparseArray a = new SparseArray();
    public b50 c = b50.e;
    public int d = -1;
    public gf3[] e = new gf3[0];
    public long f = -9223372036854775807L;
    public long g = -1;
    public long i = Long.MAX_VALUE;

    public final int a(b50 b50Var, long j) {
        c();
        c();
        b50 b50Var2 = this.c;
        if (b50Var.a != b50Var2.a || !myf.a(b50Var) || !myf.a(b50Var2)) {
            throw new e50("Can not add source. MixerFormat=" + this.c, b50Var);
        }
        long s = ufe.s(b50Var.a, j - this.f);
        int i = this.b;
        this.b = i + 1;
        this.a.append(i, new hf3(this, b50Var, ll1.a(b50Var.b, this.c.b), s));
        LinkedHashMap linkedHashMap = ie3.a;
        synchronized (ie3.class) {
        }
        return i;
    }

    public final gf3 b(long j) {
        ByteBuffer order = ByteBuffer.allocateDirect(this.d * this.c.d).order(ByteOrder.nativeOrder());
        order.mark();
        return new gf3(order, j, j + this.d);
    }

    public final void c() {
        v2h.p("Audio mixer is not configured.", !this.c.equals(b50.e));
    }

    public final void d(b50 b50Var) {
        v2h.p("Audio mixer already configured.", this.c.equals(b50.e));
        if (!myf.a(b50Var)) {
            throw new e50("Can not mix to this AudioFormat.", b50Var);
        }
        this.c = b50Var;
        this.d = (500 * b50Var.a) / 1000;
        this.f = 0L;
        LinkedHashMap linkedHashMap = ie3.a;
        synchronized (ie3.class) {
        }
        this.e = new gf3[]{b(0L), b(this.d)};
        this.g = Math.min(this.i, this.h + this.d);
    }

    public final ByteBuffer e() {
        c();
        if (f()) {
            return f50.a;
        }
        long j = this.i;
        if (this.a.size() == 0) {
            j = Math.min(j, this.j);
        }
        for (int i = 0; i < this.a.size(); i++) {
            j = Math.min(j, ((hf3) this.a.valueAt(i)).a);
        }
        if (j <= this.h) {
            return f50.a;
        }
        gf3 gf3Var = this.e[0];
        long min = Math.min(j, gf3Var.b);
        ByteBuffer duplicate = ((ByteBuffer) gf3Var.c).duplicate();
        duplicate.position(((int) (this.h - gf3Var.a)) * this.c.d).limit(((int) (min - gf3Var.a)) * this.c.d);
        ByteBuffer order = duplicate.slice().order(ByteOrder.nativeOrder());
        if (min == gf3Var.b) {
            gf3[] gf3VarArr = this.e;
            gf3 gf3Var2 = gf3VarArr[1];
            gf3VarArr[0] = gf3Var2;
            gf3VarArr[1] = b(gf3Var2.b);
        }
        this.h = min;
        this.g = Math.min(this.i, min + this.d);
        order.remaining();
        LinkedHashMap linkedHashMap = ie3.a;
        synchronized (ie3.class) {
        }
        if (!this.k && f()) {
            ie3.c();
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
            String str = ufe.a;
            v2h.p("Source not found.", sparseArray.indexOfKey(i) >= 0);
            hf3 hf3Var = (hf3) sparseArray.get(i);
            if (hf3Var.a < this.g) {
                long min = Math.min(hf3Var.a + (byteBuffer.remaining() / hf3Var.b.d), this.g);
                if (hf3Var.c.d) {
                    hf3Var.a(min, byteBuffer);
                    return;
                }
                long j2 = hf3Var.a;
                long j3 = this.h;
                if (j2 < j3) {
                    hf3Var.a(Math.min(min, j3), byteBuffer);
                    if (hf3Var.a == min) {
                        return;
                    }
                }
                gf3[] gf3VarArr = this.e;
                int length = gf3VarArr.length;
                int i2 = 0;
                while (i2 < length) {
                    gf3 gf3Var = gf3VarArr[i2];
                    long j4 = hf3Var.a;
                    if (j4 < gf3Var.b) {
                        int i3 = ((int) (j4 - gf3Var.a)) * this.c.d;
                        ByteBuffer byteBuffer2 = (ByteBuffer) gf3Var.c;
                        byteBuffer2.position(byteBuffer2.position() + i3);
                        long min2 = Math.min(min, gf3Var.b);
                        ByteBuffer byteBuffer3 = (ByteBuffer) gf3Var.c;
                        b50 b50Var = this.c;
                        v2h.f(min2 >= hf3Var.a);
                        int i4 = (int) (min2 - hf3Var.a);
                        b50 b50Var2 = hf3Var.b;
                        ll1 ll1Var = hf3Var.c;
                        hf3Var.d.getClass();
                        j = min;
                        myf.c(byteBuffer, b50Var2, byteBuffer3, b50Var, ll1Var, i4, true);
                        hf3Var.a = min2;
                        ((ByteBuffer) gf3Var.c).reset();
                        if (hf3Var.a == j) {
                            break;
                        }
                    } else {
                        j = min;
                    }
                    i2++;
                    min = j;
                }
                LinkedHashMap linkedHashMap = ie3.a;
                synchronized (ie3.class) {
                }
            }
        }
    }
}
