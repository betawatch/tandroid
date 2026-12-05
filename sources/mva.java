// default package

import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class mva implements n30 {
    public float b;
    public float c;
    public j30 d;
    public j30 e;
    public j30 f;
    public j30 g;
    public boolean h;
    public lva i;
    public ByteBuffer j;
    public ByteBuffer k;
    public long l;
    public long m;
    public boolean n;

    @Override // n30
    public final boolean a() {
        if (this.n) {
            lva lvaVar = this.i;
            if (lvaVar != null) {
                q4f.p(lvaVar.k >= 0);
                if (lvaVar.i.o() * lvaVar.k * lvaVar.b == 0) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // n30
    public final ByteBuffer b() {
        lva lvaVar = this.i;
        if (lvaVar != null) {
            jva jvaVar = lvaVar.i;
            int i = lvaVar.b;
            q4f.p(lvaVar.k >= 0);
            int o = jvaVar.o() * lvaVar.k * i;
            if (o > 0) {
                if (this.j.capacity() < o) {
                    this.j = ByteBuffer.allocateDirect(o).order(ByteOrder.nativeOrder());
                } else {
                    this.j.clear();
                }
                ByteBuffer byteBuffer = this.j;
                q4f.p(lvaVar.k >= 0);
                int min = Math.min(byteBuffer.remaining() / (jvaVar.o() * i), lvaVar.k);
                jvaVar.b(min, byteBuffer);
                lvaVar.k -= min;
                System.arraycopy(jvaVar.h(), min * i, jvaVar.h(), 0, lvaVar.k * i);
                this.j.flip();
                this.m += o;
                this.k = this.j;
            }
        }
        ByteBuffer byteBuffer2 = this.k;
        this.k = n30.a;
        return byteBuffer2;
    }

    @Override // n30
    public final void c(l30 l30Var) {
        if (isActive()) {
            j30 j30Var = this.d;
            this.f = j30Var;
            j30 j30Var2 = this.e;
            this.g = j30Var2;
            if (this.h) {
                this.i = new lva(j30Var.a, j30Var.b, this.b, this.c, j30Var2.a, j30Var.c == 4);
            } else {
                lva lvaVar = this.i;
                if (lvaVar != null) {
                    lvaVar.j = 0;
                    lvaVar.k = 0;
                    lvaVar.l = 0;
                    lvaVar.m = 0;
                    lvaVar.n = 0;
                    lvaVar.o = 0;
                    lvaVar.p = 0;
                    lvaVar.q = 0.0d;
                    lvaVar.i.flush();
                }
            }
        }
        this.k = n30.a;
        this.l = 0L;
        this.m = 0L;
        this.n = false;
    }

    @Override // n30
    public final void d(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            lva lvaVar = this.i;
            lvaVar.getClass();
            this.l += byteBuffer.remaining();
            int remaining = byteBuffer.remaining();
            int i = lvaVar.b;
            jva jvaVar = lvaVar.i;
            int o = remaining / (jvaVar.o() * i);
            jvaVar.p(o);
            jvaVar.a(remaining, byteBuffer);
            lvaVar.j += o;
            lvaVar.b();
        }
    }

    @Override // n30
    public final j30 e(j30 j30Var) {
        int i = j30Var.c;
        if (i != 2 && i != 4) {
            throw new m30(j30Var);
        }
        int i2 = j30Var.a;
        this.d = j30Var;
        j30 j30Var2 = new j30(i2, j30Var.b, i);
        this.e = j30Var2;
        this.h = true;
        return j30Var2;
    }

    @Override // n30
    public final void f() {
        lva lvaVar = this.i;
        if (lvaVar != null) {
            int i = lvaVar.j;
            float f = lvaVar.c;
            float f2 = lvaVar.d;
            double d = f / f2;
            int i2 = lvaVar.k + ((int) (((((((i - r7) / d) + lvaVar.o) + lvaVar.q) + lvaVar.l) / (lvaVar.e * f2)) + 0.5d));
            lvaVar.q = 0.0d;
            jva jvaVar = lvaVar.i;
            int i3 = lvaVar.h << 1;
            jvaVar.p(i + i3);
            jvaVar.c(i * lvaVar.b, i3);
            lvaVar.j += i3;
            lvaVar.b();
            if (lvaVar.k > i2) {
                lvaVar.k = Math.max(i2, 0);
            }
            lvaVar.j = 0;
            lvaVar.o = 0;
            lvaVar.l = 0;
        }
        this.n = true;
    }

    @Override // n30
    public final long g(long j) {
        if (this.m < 1024) {
            return (long) (j / this.b);
        }
        long j2 = this.l;
        this.i.getClass();
        long o = j2 - (r2.i.o() * (r2.j * r2.b));
        int i = this.g.a;
        int i2 = this.f.a;
        long j3 = this.m;
        return i == i2 ? wjc.b0(j, j3, o, RoundingMode.DOWN) : wjc.b0(j, j3 * i2, o * i, RoundingMode.DOWN);
    }

    @Override // n30
    public final boolean isActive() {
        if (this.e.a != -1) {
            return Math.abs(this.b - 1.0f) >= 1.0E-4f || Math.abs(this.c - 1.0f) >= 1.0E-4f || this.e.a != this.d.a;
        }
        return false;
    }

    @Override // n30
    public final void reset() {
        this.b = 1.0f;
        this.c = 1.0f;
        j30 j30Var = j30.e;
        this.d = j30Var;
        this.e = j30Var;
        this.f = j30Var;
        this.g = j30Var;
        ByteBuffer byteBuffer = n30.a;
        this.j = byteBuffer;
        this.k = byteBuffer;
        this.h = false;
        this.i = null;
        this.l = 0L;
        this.m = 0L;
        this.n = false;
    }
}
