// default package

import android.util.SparseArray;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class pf3 {
    public int b;
    public long h;
    public long j;
    public boolean k;
    public final SparseArray a = new SparseArray();
    public d50 c = d50.e;
    public int d = -1;
    public nf3[] e = new nf3[0];
    public long f = -9223372036854775807L;
    public long g = -1;
    public long i = Long.MAX_VALUE;

    public final int a(d50 d50Var, long j) {
        c();
        c();
        d50 d50Var2 = this.c;
        if (d50Var.a != d50Var2.a || !jfe.a(d50Var) || !jfe.a(d50Var2)) {
            throw new g50("Can not add source. MixerFormat=" + this.c, d50Var);
        }
        long s = swc.s(d50Var.a, j - this.f);
        int i = this.b;
        this.b = i + 1;
        this.a.append(i, new of3(this, d50Var, ql1.a(d50Var.b, this.c.b), s));
        LinkedHashMap linkedHashMap = pe3.a;
        synchronized (pe3.class) {
        }
        return i;
    }

    public final nf3 b(long j) {
        ByteBuffer order = ByteBuffer.allocateDirect(this.d * this.c.d).order(ByteOrder.nativeOrder());
        order.mark();
        return new nf3(order, j, j + this.d);
    }

    public final void c() {
        tjf.p("Audio mixer is not configured.", !this.c.equals(d50.e));
    }

    public final void d(d50 d50Var) {
        tjf.p("Audio mixer already configured.", this.c.equals(d50.e));
        if (!jfe.a(d50Var)) {
            throw new g50("Can not mix to this AudioFormat.", d50Var);
        }
        this.c = d50Var;
        this.d = (500 * d50Var.a) / 1000;
        this.f = 0L;
        LinkedHashMap linkedHashMap = pe3.a;
        synchronized (pe3.class) {
        }
        this.e = new nf3[]{b(0L), b(this.d)};
        this.g = Math.min(this.i, this.h + this.d);
    }

    public final ByteBuffer e() {
        c();
        if (f()) {
            return h50.a;
        }
        long j = this.i;
        if (this.a.size() == 0) {
            j = Math.min(j, this.j);
        }
        for (int i = 0; i < this.a.size(); i++) {
            j = Math.min(j, ((of3) this.a.valueAt(i)).a);
        }
        if (j <= this.h) {
            return h50.a;
        }
        nf3 nf3Var = this.e[0];
        long min = Math.min(j, nf3Var.b);
        ByteBuffer duplicate = ((ByteBuffer) nf3Var.c).duplicate();
        duplicate.position(((int) (this.h - nf3Var.a)) * this.c.d).limit(((int) (min - nf3Var.a)) * this.c.d);
        ByteBuffer order = duplicate.slice().order(ByteOrder.nativeOrder());
        if (min == nf3Var.b) {
            nf3[] nf3VarArr = this.e;
            nf3 nf3Var2 = nf3VarArr[1];
            nf3VarArr[0] = nf3Var2;
            nf3VarArr[1] = b(nf3Var2.b);
        }
        this.h = min;
        this.g = Math.min(this.i, min + this.d);
        order.remaining();
        LinkedHashMap linkedHashMap = pe3.a;
        synchronized (pe3.class) {
        }
        if (!this.k && f()) {
            pe3.c();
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
            String str = swc.a;
            tjf.p("Source not found.", sparseArray.indexOfKey(i) >= 0);
            of3 of3Var = (of3) sparseArray.get(i);
            if (of3Var.a < this.g) {
                long min = Math.min(of3Var.a + (byteBuffer.remaining() / of3Var.b.d), this.g);
                if (of3Var.c.d) {
                    of3Var.a(min, byteBuffer);
                    return;
                }
                long j2 = of3Var.a;
                long j3 = this.h;
                if (j2 < j3) {
                    of3Var.a(Math.min(min, j3), byteBuffer);
                    if (of3Var.a == min) {
                        return;
                    }
                }
                nf3[] nf3VarArr = this.e;
                int length = nf3VarArr.length;
                int i2 = 0;
                while (i2 < length) {
                    nf3 nf3Var = nf3VarArr[i2];
                    long j4 = of3Var.a;
                    if (j4 < nf3Var.b) {
                        int i3 = ((int) (j4 - nf3Var.a)) * this.c.d;
                        ByteBuffer byteBuffer2 = (ByteBuffer) nf3Var.c;
                        byteBuffer2.position(byteBuffer2.position() + i3);
                        long min2 = Math.min(min, nf3Var.b);
                        ByteBuffer byteBuffer3 = (ByteBuffer) nf3Var.c;
                        d50 d50Var = this.c;
                        tjf.f(min2 >= of3Var.a);
                        int i4 = (int) (min2 - of3Var.a);
                        d50 d50Var2 = of3Var.b;
                        ql1 ql1Var = of3Var.c;
                        of3Var.d.getClass();
                        j = min;
                        jfe.c(byteBuffer, d50Var2, byteBuffer3, d50Var, ql1Var, i4, true);
                        of3Var.a = min2;
                        ((ByteBuffer) nf3Var.c).reset();
                        if (of3Var.a == j) {
                            break;
                        }
                    } else {
                        j = min;
                    }
                    i2++;
                    min = j;
                }
                LinkedHashMap linkedHashMap = pe3.a;
                synchronized (pe3.class) {
                }
            }
        }
    }
}
