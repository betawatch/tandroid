// default package

import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class fta implements z20 {
    public float b;
    public float c;
    public v20 d;
    public v20 e;
    public v20 f;
    public v20 g;
    public boolean h;
    public eta i;
    public ByteBuffer j;
    public ByteBuffer k;
    public long l;
    public long m;
    public boolean n;

    @Override // z20
    public final boolean a() {
        if (this.n) {
            eta etaVar = this.i;
            if (etaVar != null) {
                x1f.p(etaVar.k >= 0);
                if (etaVar.i.o() * etaVar.k * etaVar.b == 0) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // z20
    public final ByteBuffer b() {
        eta etaVar = this.i;
        if (etaVar != null) {
            cta ctaVar = etaVar.i;
            int i = etaVar.b;
            x1f.p(etaVar.k >= 0);
            int o = ctaVar.o() * etaVar.k * i;
            if (o > 0) {
                if (this.j.capacity() < o) {
                    this.j = ByteBuffer.allocateDirect(o).order(ByteOrder.nativeOrder());
                } else {
                    this.j.clear();
                }
                ByteBuffer byteBuffer = this.j;
                x1f.p(etaVar.k >= 0);
                int min = Math.min(byteBuffer.remaining() / (ctaVar.o() * i), etaVar.k);
                ctaVar.b(min, byteBuffer);
                etaVar.k -= min;
                System.arraycopy(ctaVar.h(), min * i, ctaVar.h(), 0, etaVar.k * i);
                this.j.flip();
                this.m += o;
                this.k = this.j;
            }
        }
        ByteBuffer byteBuffer2 = this.k;
        this.k = z20.a;
        return byteBuffer2;
    }

    @Override // z20
    public final void c(x20 x20Var) {
        if (isActive()) {
            v20 v20Var = this.d;
            this.f = v20Var;
            v20 v20Var2 = this.e;
            this.g = v20Var2;
            if (this.h) {
                this.i = new eta(v20Var.a, v20Var.b, this.b, this.c, v20Var2.a, v20Var.c == 4);
            } else {
                eta etaVar = this.i;
                if (etaVar != null) {
                    etaVar.j = 0;
                    etaVar.k = 0;
                    etaVar.l = 0;
                    etaVar.m = 0;
                    etaVar.n = 0;
                    etaVar.o = 0;
                    etaVar.p = 0;
                    etaVar.q = 0.0d;
                    etaVar.i.flush();
                }
            }
        }
        this.k = z20.a;
        this.l = 0L;
        this.m = 0L;
        this.n = false;
    }

    @Override // z20
    public final void d(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            eta etaVar = this.i;
            etaVar.getClass();
            this.l += byteBuffer.remaining();
            int remaining = byteBuffer.remaining();
            int i = etaVar.b;
            cta ctaVar = etaVar.i;
            int o = remaining / (ctaVar.o() * i);
            ctaVar.p(o);
            ctaVar.a(remaining, byteBuffer);
            etaVar.j += o;
            etaVar.b();
        }
    }

    @Override // z20
    public final v20 e(v20 v20Var) {
        int i = v20Var.c;
        if (i != 2 && i != 4) {
            throw new y20(v20Var);
        }
        int i2 = v20Var.a;
        this.d = v20Var;
        v20 v20Var2 = new v20(i2, v20Var.b, i);
        this.e = v20Var2;
        this.h = true;
        return v20Var2;
    }

    @Override // z20
    public final void f() {
        eta etaVar = this.i;
        if (etaVar != null) {
            int i = etaVar.j;
            float f = etaVar.c;
            float f2 = etaVar.d;
            double d = f / f2;
            int i2 = etaVar.k + ((int) (((((((i - r7) / d) + etaVar.o) + etaVar.q) + etaVar.l) / (etaVar.e * f2)) + 0.5d));
            etaVar.q = 0.0d;
            cta ctaVar = etaVar.i;
            int i3 = etaVar.h << 1;
            ctaVar.p(i + i3);
            ctaVar.c(i * etaVar.b, i3);
            etaVar.j += i3;
            etaVar.b();
            if (etaVar.k > i2) {
                etaVar.k = Math.max(i2, 0);
            }
            etaVar.j = 0;
            etaVar.o = 0;
            etaVar.l = 0;
        }
        this.n = true;
    }

    @Override // z20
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
        return i == i2 ? jhc.b0(j, j3, o, RoundingMode.DOWN) : jhc.b0(j, j3 * i2, o * i, RoundingMode.DOWN);
    }

    @Override // z20
    public final boolean isActive() {
        if (this.e.a != -1) {
            return Math.abs(this.b - 1.0f) >= 1.0E-4f || Math.abs(this.c - 1.0f) >= 1.0E-4f || this.e.a != this.d.a;
        }
        return false;
    }

    @Override // z20
    public final void reset() {
        this.b = 1.0f;
        this.c = 1.0f;
        v20 v20Var = v20.e;
        this.d = v20Var;
        this.e = v20Var;
        this.f = v20Var;
        this.g = v20Var;
        ByteBuffer byteBuffer = z20.a;
        this.j = byteBuffer;
        this.k = byteBuffer;
        this.h = false;
        this.i = null;
        this.l = 0L;
        this.m = 0L;
        this.n = false;
    }
}
