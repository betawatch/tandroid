// default package

import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class tqa implements p20 {
    public float b;
    public float c;
    public l20 d;
    public l20 e;
    public l20 f;
    public l20 g;
    public boolean h;
    public sqa i;
    public ByteBuffer j;
    public ByteBuffer k;
    public long l;
    public long m;
    public boolean n;

    @Override // p20
    public final boolean a() {
        if (this.n) {
            sqa sqaVar = this.i;
            if (sqaVar != null) {
                yye.p(sqaVar.k >= 0);
                if (sqaVar.i.o() * sqaVar.k * sqaVar.b == 0) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // p20
    public final ByteBuffer b() {
        sqa sqaVar = this.i;
        if (sqaVar != null) {
            qqa qqaVar = sqaVar.i;
            int i = sqaVar.b;
            yye.p(sqaVar.k >= 0);
            int o = qqaVar.o() * sqaVar.k * i;
            if (o > 0) {
                if (this.j.capacity() < o) {
                    this.j = ByteBuffer.allocateDirect(o).order(ByteOrder.nativeOrder());
                } else {
                    this.j.clear();
                }
                ByteBuffer byteBuffer = this.j;
                yye.p(sqaVar.k >= 0);
                int min = Math.min(byteBuffer.remaining() / (qqaVar.o() * i), sqaVar.k);
                qqaVar.b(min, byteBuffer);
                sqaVar.k -= min;
                System.arraycopy(qqaVar.h(), min * i, qqaVar.h(), 0, sqaVar.k * i);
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
                this.i = new sqa(l20Var.a, l20Var.b, this.b, this.c, l20Var2.a, l20Var.c == 4);
            } else {
                sqa sqaVar = this.i;
                if (sqaVar != null) {
                    sqaVar.j = 0;
                    sqaVar.k = 0;
                    sqaVar.l = 0;
                    sqaVar.m = 0;
                    sqaVar.n = 0;
                    sqaVar.o = 0;
                    sqaVar.p = 0;
                    sqaVar.q = 0.0d;
                    sqaVar.i.flush();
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
            sqa sqaVar = this.i;
            sqaVar.getClass();
            this.l += byteBuffer.remaining();
            int remaining = byteBuffer.remaining();
            int i = sqaVar.b;
            qqa qqaVar = sqaVar.i;
            int o = remaining / (qqaVar.o() * i);
            qqaVar.p(o);
            qqaVar.a(remaining, byteBuffer);
            sqaVar.j += o;
            sqaVar.b();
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
        sqa sqaVar = this.i;
        if (sqaVar != null) {
            int i = sqaVar.j;
            float f = sqaVar.c;
            float f2 = sqaVar.d;
            double d = f / f2;
            int i2 = sqaVar.k + ((int) (((((((i - r7) / d) + sqaVar.o) + sqaVar.q) + sqaVar.l) / (sqaVar.e * f2)) + 0.5d));
            sqaVar.q = 0.0d;
            qqa qqaVar = sqaVar.i;
            int i3 = sqaVar.h << 1;
            qqaVar.p(i + i3);
            qqaVar.c(i * sqaVar.b, i3);
            sqaVar.j += i3;
            sqaVar.b();
            if (sqaVar.k > i2) {
                sqaVar.k = Math.max(i2, 0);
            }
            sqaVar.j = 0;
            sqaVar.o = 0;
            sqaVar.l = 0;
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
        return i == i2 ? xec.b0(j, j3, o, RoundingMode.DOWN) : xec.b0(j, j3 * i2, o * i, RoundingMode.DOWN);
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
