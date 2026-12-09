// default package

import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class qwa implements x30 {
    public float b;
    public float c;
    public t30 d;
    public t30 e;
    public t30 f;
    public t30 g;
    public boolean h;
    public pwa i;
    public ByteBuffer j;
    public ByteBuffer k;
    public long l;
    public long m;
    public boolean n;

    @Override // x30
    public final boolean a() {
        if (this.n) {
            pwa pwaVar = this.i;
            if (pwaVar != null) {
                p5f.p(pwaVar.k >= 0);
                if (pwaVar.i.o() * pwaVar.k * pwaVar.b == 0) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // x30
    public final ByteBuffer b() {
        pwa pwaVar = this.i;
        if (pwaVar != null) {
            nwa nwaVar = pwaVar.i;
            int i = pwaVar.b;
            p5f.p(pwaVar.k >= 0);
            int o = nwaVar.o() * pwaVar.k * i;
            if (o > 0) {
                if (this.j.capacity() < o) {
                    this.j = ByteBuffer.allocateDirect(o).order(ByteOrder.nativeOrder());
                } else {
                    this.j.clear();
                }
                ByteBuffer byteBuffer = this.j;
                p5f.p(pwaVar.k >= 0);
                int min = Math.min(byteBuffer.remaining() / (nwaVar.o() * i), pwaVar.k);
                nwaVar.b(min, byteBuffer);
                pwaVar.k -= min;
                System.arraycopy(nwaVar.h(), min * i, nwaVar.h(), 0, pwaVar.k * i);
                this.j.flip();
                this.m += o;
                this.k = this.j;
            }
        }
        ByteBuffer byteBuffer2 = this.k;
        this.k = x30.a;
        return byteBuffer2;
    }

    @Override // x30
    public final void c(v30 v30Var) {
        if (isActive()) {
            t30 t30Var = this.d;
            this.f = t30Var;
            t30 t30Var2 = this.e;
            this.g = t30Var2;
            if (this.h) {
                this.i = new pwa(t30Var.a, t30Var.b, this.b, this.c, t30Var2.a, t30Var.c == 4);
            } else {
                pwa pwaVar = this.i;
                if (pwaVar != null) {
                    pwaVar.j = 0;
                    pwaVar.k = 0;
                    pwaVar.l = 0;
                    pwaVar.m = 0;
                    pwaVar.n = 0;
                    pwaVar.o = 0;
                    pwaVar.p = 0;
                    pwaVar.q = 0.0d;
                    pwaVar.i.flush();
                }
            }
        }
        this.k = x30.a;
        this.l = 0L;
        this.m = 0L;
        this.n = false;
    }

    @Override // x30
    public final void d(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            pwa pwaVar = this.i;
            pwaVar.getClass();
            this.l += byteBuffer.remaining();
            int remaining = byteBuffer.remaining();
            int i = pwaVar.b;
            nwa nwaVar = pwaVar.i;
            int o = remaining / (nwaVar.o() * i);
            nwaVar.p(o);
            nwaVar.a(remaining, byteBuffer);
            pwaVar.j += o;
            pwaVar.b();
        }
    }

    @Override // x30
    public final t30 e(t30 t30Var) {
        int i = t30Var.c;
        if (i != 2 && i != 4) {
            throw new w30(t30Var);
        }
        int i2 = t30Var.a;
        this.d = t30Var;
        t30 t30Var2 = new t30(i2, t30Var.b, i);
        this.e = t30Var2;
        this.h = true;
        return t30Var2;
    }

    @Override // x30
    public final void f() {
        pwa pwaVar = this.i;
        if (pwaVar != null) {
            int i = pwaVar.j;
            float f = pwaVar.c;
            float f2 = pwaVar.d;
            double d = f / f2;
            int i2 = pwaVar.k + ((int) (((((((i - r7) / d) + pwaVar.o) + pwaVar.q) + pwaVar.l) / (pwaVar.e * f2)) + 0.5d));
            pwaVar.q = 0.0d;
            nwa nwaVar = pwaVar.i;
            int i3 = pwaVar.h << 1;
            nwaVar.p(i + i3);
            nwaVar.c(i * pwaVar.b, i3);
            pwaVar.j += i3;
            pwaVar.b();
            if (pwaVar.k > i2) {
                pwaVar.k = Math.max(i2, 0);
            }
            pwaVar.j = 0;
            pwaVar.o = 0;
            pwaVar.l = 0;
        }
        this.n = true;
    }

    @Override // x30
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
        return i == i2 ? wkc.b0(j, j3, o, RoundingMode.DOWN) : wkc.b0(j, j3 * i2, o * i, RoundingMode.DOWN);
    }

    @Override // x30
    public final boolean isActive() {
        if (this.e.a != -1) {
            return Math.abs(this.b - 1.0f) >= 1.0E-4f || Math.abs(this.c - 1.0f) >= 1.0E-4f || this.e.a != this.d.a;
        }
        return false;
    }

    @Override // x30
    public final void reset() {
        this.b = 1.0f;
        this.c = 1.0f;
        t30 t30Var = t30.e;
        this.d = t30Var;
        this.e = t30Var;
        this.f = t30Var;
        this.g = t30Var;
        ByteBuffer byteBuffer = x30.a;
        this.j = byteBuffer;
        this.k = byteBuffer;
        this.h = false;
        this.i = null;
        this.l = 0L;
        this.m = 0L;
        this.n = false;
    }
}
