// default package

import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class uva implements s30 {
    public float b;
    public float c;
    public o30 d;
    public o30 e;
    public o30 f;
    public o30 g;
    public boolean h;
    public tva i;
    public ByteBuffer j;
    public ByteBuffer k;
    public long l;
    public long m;
    public boolean n;

    @Override // s30
    public final boolean a() {
        if (this.n) {
            tva tvaVar = this.i;
            if (tvaVar != null) {
                u4f.p(tvaVar.k >= 0);
                if (tvaVar.i.o() * tvaVar.k * tvaVar.b == 0) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // s30
    public final ByteBuffer b() {
        tva tvaVar = this.i;
        if (tvaVar != null) {
            rva rvaVar = tvaVar.i;
            int i = tvaVar.b;
            u4f.p(tvaVar.k >= 0);
            int o = rvaVar.o() * tvaVar.k * i;
            if (o > 0) {
                if (this.j.capacity() < o) {
                    this.j = ByteBuffer.allocateDirect(o).order(ByteOrder.nativeOrder());
                } else {
                    this.j.clear();
                }
                ByteBuffer byteBuffer = this.j;
                u4f.p(tvaVar.k >= 0);
                int min = Math.min(byteBuffer.remaining() / (rvaVar.o() * i), tvaVar.k);
                rvaVar.b(min, byteBuffer);
                tvaVar.k -= min;
                System.arraycopy(rvaVar.h(), min * i, rvaVar.h(), 0, tvaVar.k * i);
                this.j.flip();
                this.m += o;
                this.k = this.j;
            }
        }
        ByteBuffer byteBuffer2 = this.k;
        this.k = s30.a;
        return byteBuffer2;
    }

    @Override // s30
    public final void c(q30 q30Var) {
        if (isActive()) {
            o30 o30Var = this.d;
            this.f = o30Var;
            o30 o30Var2 = this.e;
            this.g = o30Var2;
            if (this.h) {
                this.i = new tva(o30Var.a, o30Var.b, this.b, this.c, o30Var2.a, o30Var.c == 4);
            } else {
                tva tvaVar = this.i;
                if (tvaVar != null) {
                    tvaVar.j = 0;
                    tvaVar.k = 0;
                    tvaVar.l = 0;
                    tvaVar.m = 0;
                    tvaVar.n = 0;
                    tvaVar.o = 0;
                    tvaVar.p = 0;
                    tvaVar.q = 0.0d;
                    tvaVar.i.flush();
                }
            }
        }
        this.k = s30.a;
        this.l = 0L;
        this.m = 0L;
        this.n = false;
    }

    @Override // s30
    public final void d(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            tva tvaVar = this.i;
            tvaVar.getClass();
            this.l += byteBuffer.remaining();
            int remaining = byteBuffer.remaining();
            int i = tvaVar.b;
            rva rvaVar = tvaVar.i;
            int o = remaining / (rvaVar.o() * i);
            rvaVar.p(o);
            rvaVar.a(remaining, byteBuffer);
            tvaVar.j += o;
            tvaVar.b();
        }
    }

    @Override // s30
    public final o30 e(o30 o30Var) {
        int i = o30Var.c;
        if (i != 2 && i != 4) {
            throw new r30(o30Var);
        }
        int i2 = o30Var.a;
        this.d = o30Var;
        o30 o30Var2 = new o30(i2, o30Var.b, i);
        this.e = o30Var2;
        this.h = true;
        return o30Var2;
    }

    @Override // s30
    public final void f() {
        tva tvaVar = this.i;
        if (tvaVar != null) {
            int i = tvaVar.j;
            float f = tvaVar.c;
            float f2 = tvaVar.d;
            double d = f / f2;
            int i2 = tvaVar.k + ((int) (((((((i - r7) / d) + tvaVar.o) + tvaVar.q) + tvaVar.l) / (tvaVar.e * f2)) + 0.5d));
            tvaVar.q = 0.0d;
            rva rvaVar = tvaVar.i;
            int i3 = tvaVar.h << 1;
            rvaVar.p(i + i3);
            rvaVar.c(i * tvaVar.b, i3);
            tvaVar.j += i3;
            tvaVar.b();
            if (tvaVar.k > i2) {
                tvaVar.k = Math.max(i2, 0);
            }
            tvaVar.j = 0;
            tvaVar.o = 0;
            tvaVar.l = 0;
        }
        this.n = true;
    }

    @Override // s30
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
        return i == i2 ? dkc.b0(j, j3, o, RoundingMode.DOWN) : dkc.b0(j, j3 * i2, o * i, RoundingMode.DOWN);
    }

    @Override // s30
    public final boolean isActive() {
        if (this.e.a != -1) {
            return Math.abs(this.b - 1.0f) >= 1.0E-4f || Math.abs(this.c - 1.0f) >= 1.0E-4f || this.e.a != this.d.a;
        }
        return false;
    }

    @Override // s30
    public final void reset() {
        this.b = 1.0f;
        this.c = 1.0f;
        o30 o30Var = o30.e;
        this.d = o30Var;
        this.e = o30Var;
        this.f = o30Var;
        this.g = o30Var;
        ByteBuffer byteBuffer = s30.a;
        this.j = byteBuffer;
        this.k = byteBuffer;
        this.h = false;
        this.i = null;
        this.l = 0L;
        this.m = 0L;
        this.n = false;
    }
}
