// default package

import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class txa implements w30 {
    public float b;
    public float c;
    public s30 d;
    public s30 e;
    public s30 f;
    public s30 g;
    public boolean h;
    public sxa i;
    public ByteBuffer j;
    public ByteBuffer k;
    public long l;
    public long m;
    public boolean n;

    @Override // w30
    public final boolean a() {
        if (this.n) {
            sxa sxaVar = this.i;
            if (sxaVar != null) {
                a7f.p(sxaVar.k >= 0);
                if (sxaVar.i.o() * sxaVar.k * sxaVar.b == 0) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // w30
    public final ByteBuffer b() {
        sxa sxaVar = this.i;
        if (sxaVar != null) {
            qxa qxaVar = sxaVar.i;
            int i = sxaVar.b;
            a7f.p(sxaVar.k >= 0);
            int o = qxaVar.o() * sxaVar.k * i;
            if (o > 0) {
                if (this.j.capacity() < o) {
                    this.j = ByteBuffer.allocateDirect(o).order(ByteOrder.nativeOrder());
                } else {
                    this.j.clear();
                }
                ByteBuffer byteBuffer = this.j;
                a7f.p(sxaVar.k >= 0);
                int min = Math.min(byteBuffer.remaining() / (qxaVar.o() * i), sxaVar.k);
                qxaVar.b(min, byteBuffer);
                sxaVar.k -= min;
                System.arraycopy(qxaVar.h(), min * i, qxaVar.h(), 0, sxaVar.k * i);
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
                this.i = new sxa(s30Var.a, s30Var.b, this.b, this.c, s30Var2.a, s30Var.c == 4);
            } else {
                sxa sxaVar = this.i;
                if (sxaVar != null) {
                    sxaVar.j = 0;
                    sxaVar.k = 0;
                    sxaVar.l = 0;
                    sxaVar.m = 0;
                    sxaVar.n = 0;
                    sxaVar.o = 0;
                    sxaVar.p = 0;
                    sxaVar.q = 0.0d;
                    sxaVar.i.flush();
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
            sxa sxaVar = this.i;
            sxaVar.getClass();
            this.l += byteBuffer.remaining();
            int remaining = byteBuffer.remaining();
            int i = sxaVar.b;
            qxa qxaVar = sxaVar.i;
            int o = remaining / (qxaVar.o() * i);
            qxaVar.p(o);
            qxaVar.a(remaining, byteBuffer);
            sxaVar.j += o;
            sxaVar.b();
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
        sxa sxaVar = this.i;
        if (sxaVar != null) {
            int i = sxaVar.j;
            float f = sxaVar.c;
            float f2 = sxaVar.d;
            double d = f / f2;
            int i2 = sxaVar.k + ((int) (((((((i - r7) / d) + sxaVar.o) + sxaVar.q) + sxaVar.l) / (sxaVar.e * f2)) + 0.5d));
            sxaVar.q = 0.0d;
            qxa qxaVar = sxaVar.i;
            int i3 = sxaVar.h << 1;
            qxaVar.p(i + i3);
            qxaVar.c(i * sxaVar.b, i3);
            sxaVar.j += i3;
            sxaVar.b();
            if (sxaVar.k > i2) {
                sxaVar.k = Math.max(i2, 0);
            }
            sxaVar.j = 0;
            sxaVar.o = 0;
            sxaVar.l = 0;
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
        return i == i2 ? gmc.b0(j, j3, o, RoundingMode.DOWN) : gmc.b0(j, j3 * i2, o * i, RoundingMode.DOWN);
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
