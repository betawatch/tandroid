// default package

import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class kwa implements w30 {
    public float b;
    public float c;
    public s30 d;
    public s30 e;
    public s30 f;
    public s30 g;
    public boolean h;
    public jwa i;
    public ByteBuffer j;
    public ByteBuffer k;
    public long l;
    public long m;
    public boolean n;

    @Override // w30
    public final boolean a() {
        if (this.n) {
            jwa jwaVar = this.i;
            if (jwaVar != null) {
                g5f.p(jwaVar.k >= 0);
                if (jwaVar.i.o() * jwaVar.k * jwaVar.b == 0) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // w30
    public final ByteBuffer b() {
        jwa jwaVar = this.i;
        if (jwaVar != null) {
            hwa hwaVar = jwaVar.i;
            int i = jwaVar.b;
            g5f.p(jwaVar.k >= 0);
            int o = hwaVar.o() * jwaVar.k * i;
            if (o > 0) {
                if (this.j.capacity() < o) {
                    this.j = ByteBuffer.allocateDirect(o).order(ByteOrder.nativeOrder());
                } else {
                    this.j.clear();
                }
                ByteBuffer byteBuffer = this.j;
                g5f.p(jwaVar.k >= 0);
                int min = Math.min(byteBuffer.remaining() / (hwaVar.o() * i), jwaVar.k);
                hwaVar.b(min, byteBuffer);
                jwaVar.k -= min;
                System.arraycopy(hwaVar.h(), min * i, hwaVar.h(), 0, jwaVar.k * i);
                this.j.flip();
                this.m += o;
                this.k = this.j;
            }
        }
        ByteBuffer byteBuffer2 = this.k;
        this.k = w30.a;
        return byteBuffer2;
    }

    @Override // w30
    public final void c(u30 u30Var) {
        if (isActive()) {
            s30 s30Var = this.d;
            this.f = s30Var;
            s30 s30Var2 = this.e;
            this.g = s30Var2;
            if (this.h) {
                this.i = new jwa(s30Var.a, s30Var.b, this.b, this.c, s30Var2.a, s30Var.c == 4);
            } else {
                jwa jwaVar = this.i;
                if (jwaVar != null) {
                    jwaVar.j = 0;
                    jwaVar.k = 0;
                    jwaVar.l = 0;
                    jwaVar.m = 0;
                    jwaVar.n = 0;
                    jwaVar.o = 0;
                    jwaVar.p = 0;
                    jwaVar.q = 0.0d;
                    jwaVar.i.flush();
                }
            }
        }
        this.k = w30.a;
        this.l = 0L;
        this.m = 0L;
        this.n = false;
    }

    @Override // w30
    public final void d(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            jwa jwaVar = this.i;
            jwaVar.getClass();
            this.l += byteBuffer.remaining();
            int remaining = byteBuffer.remaining();
            int i = jwaVar.b;
            hwa hwaVar = jwaVar.i;
            int o = remaining / (hwaVar.o() * i);
            hwaVar.p(o);
            hwaVar.a(remaining, byteBuffer);
            jwaVar.j += o;
            jwaVar.b();
        }
    }

    @Override // w30
    public final s30 e(s30 s30Var) {
        int i = s30Var.c;
        if (i != 2 && i != 4) {
            throw new v30(s30Var);
        }
        int i2 = s30Var.a;
        this.d = s30Var;
        s30 s30Var2 = new s30(i2, s30Var.b, i);
        this.e = s30Var2;
        this.h = true;
        return s30Var2;
    }

    @Override // w30
    public final void f() {
        jwa jwaVar = this.i;
        if (jwaVar != null) {
            int i = jwaVar.j;
            float f = jwaVar.c;
            float f2 = jwaVar.d;
            double d = f / f2;
            int i2 = jwaVar.k + ((int) (((((((i - r7) / d) + jwaVar.o) + jwaVar.q) + jwaVar.l) / (jwaVar.e * f2)) + 0.5d));
            jwaVar.q = 0.0d;
            hwa hwaVar = jwaVar.i;
            int i3 = jwaVar.h << 1;
            hwaVar.p(i + i3);
            hwaVar.c(i * jwaVar.b, i3);
            jwaVar.j += i3;
            jwaVar.b();
            if (jwaVar.k > i2) {
                jwaVar.k = Math.max(i2, 0);
            }
            jwaVar.j = 0;
            jwaVar.o = 0;
            jwaVar.l = 0;
        }
        this.n = true;
    }

    @Override // w30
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
        return i == i2 ? nkc.b0(j, j3, o, RoundingMode.DOWN) : nkc.b0(j, j3 * i2, o * i, RoundingMode.DOWN);
    }

    @Override // w30
    public final boolean isActive() {
        if (this.e.a != -1) {
            return Math.abs(this.b - 1.0f) >= 1.0E-4f || Math.abs(this.c - 1.0f) >= 1.0E-4f || this.e.a != this.d.a;
        }
        return false;
    }

    @Override // w30
    public final void reset() {
        this.b = 1.0f;
        this.c = 1.0f;
        s30 s30Var = s30.e;
        this.d = s30Var;
        this.e = s30Var;
        this.f = s30Var;
        this.g = s30Var;
        ByteBuffer byteBuffer = w30.a;
        this.j = byteBuffer;
        this.k = byteBuffer;
        this.h = false;
        this.i = null;
        this.l = 0L;
        this.m = 0L;
        this.n = false;
    }
}
