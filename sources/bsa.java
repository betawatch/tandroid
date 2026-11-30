// default package

import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class bsa implements p20 {
    public float b;
    public float c;
    public l20 d;
    public l20 e;
    public l20 f;
    public l20 g;
    public boolean h;
    public asa i;
    public ByteBuffer j;
    public ByteBuffer k;
    public long l;
    public long m;
    public boolean n;

    @Override // p20
    public final boolean a() {
        if (this.n) {
            asa asaVar = this.i;
            if (asaVar != null) {
                u0f.p(asaVar.k >= 0);
                if (asaVar.i.o() * asaVar.k * asaVar.b == 0) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // p20
    public final ByteBuffer b() {
        asa asaVar = this.i;
        if (asaVar != null) {
            yra yraVar = asaVar.i;
            int i = asaVar.b;
            u0f.p(asaVar.k >= 0);
            int o = yraVar.o() * asaVar.k * i;
            if (o > 0) {
                if (this.j.capacity() < o) {
                    this.j = ByteBuffer.allocateDirect(o).order(ByteOrder.nativeOrder());
                } else {
                    this.j.clear();
                }
                ByteBuffer byteBuffer = this.j;
                u0f.p(asaVar.k >= 0);
                int min = Math.min(byteBuffer.remaining() / (yraVar.o() * i), asaVar.k);
                yraVar.b(min, byteBuffer);
                asaVar.k -= min;
                System.arraycopy(yraVar.h(), min * i, yraVar.h(), 0, asaVar.k * i);
                this.j.flip();
                this.m += o;
                this.k = this.j;
            }
        }
        ByteBuffer byteBuffer2 = this.k;
        this.k = p20.a;
        return byteBuffer2;
    }

    @Override // p20
    public final void c(n20 n20Var) {
        if (isActive()) {
            l20 l20Var = this.d;
            this.f = l20Var;
            l20 l20Var2 = this.e;
            this.g = l20Var2;
            if (this.h) {
                this.i = new asa(l20Var.a, l20Var.b, this.b, this.c, l20Var2.a, l20Var.c == 4);
            } else {
                asa asaVar = this.i;
                if (asaVar != null) {
                    asaVar.j = 0;
                    asaVar.k = 0;
                    asaVar.l = 0;
                    asaVar.m = 0;
                    asaVar.n = 0;
                    asaVar.o = 0;
                    asaVar.p = 0;
                    asaVar.q = 0.0d;
                    asaVar.i.flush();
                }
            }
        }
        this.k = p20.a;
        this.l = 0L;
        this.m = 0L;
        this.n = false;
    }

    @Override // p20
    public final void d(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            asa asaVar = this.i;
            asaVar.getClass();
            this.l += byteBuffer.remaining();
            int remaining = byteBuffer.remaining();
            int i = asaVar.b;
            yra yraVar = asaVar.i;
            int o = remaining / (yraVar.o() * i);
            yraVar.p(o);
            yraVar.a(remaining, byteBuffer);
            asaVar.j += o;
            asaVar.b();
        }
    }

    @Override // p20
    public final l20 e(l20 l20Var) {
        int i = l20Var.c;
        if (i != 2 && i != 4) {
            throw new o20(l20Var);
        }
        int i2 = l20Var.a;
        this.d = l20Var;
        l20 l20Var2 = new l20(i2, l20Var.b, i);
        this.e = l20Var2;
        this.h = true;
        return l20Var2;
    }

    @Override // p20
    public final void f() {
        asa asaVar = this.i;
        if (asaVar != null) {
            int i = asaVar.j;
            float f = asaVar.c;
            float f2 = asaVar.d;
            double d = f / f2;
            int i2 = asaVar.k + ((int) (((((((i - r7) / d) + asaVar.o) + asaVar.q) + asaVar.l) / (asaVar.e * f2)) + 0.5d));
            asaVar.q = 0.0d;
            yra yraVar = asaVar.i;
            int i3 = asaVar.h << 1;
            yraVar.p(i + i3);
            yraVar.c(i * asaVar.b, i3);
            asaVar.j += i3;
            asaVar.b();
            if (asaVar.k > i2) {
                asaVar.k = Math.max(i2, 0);
            }
            asaVar.j = 0;
            asaVar.o = 0;
            asaVar.l = 0;
        }
        this.n = true;
    }

    @Override // p20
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
        return i == i2 ? egc.b0(j, j3, o, RoundingMode.DOWN) : egc.b0(j, j3 * i2, o * i, RoundingMode.DOWN);
    }

    @Override // p20
    public final boolean isActive() {
        if (this.e.a != -1) {
            return Math.abs(this.b - 1.0f) >= 1.0E-4f || Math.abs(this.c - 1.0f) >= 1.0E-4f || this.e.a != this.d.a;
        }
        return false;
    }

    @Override // p20
    public final void reset() {
        this.b = 1.0f;
        this.c = 1.0f;
        l20 l20Var = l20.e;
        this.d = l20Var;
        this.e = l20Var;
        this.f = l20Var;
        this.g = l20Var;
        ByteBuffer byteBuffer = p20.a;
        this.j = byteBuffer;
        this.k = byteBuffer;
        this.h = false;
        this.i = null;
        this.l = 0L;
        this.m = 0L;
        this.n = false;
    }
}
