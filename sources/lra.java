// default package

import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class lra implements l40 {
    public final boolean b;
    public int c;
    public float d = 1.0f;
    public float e = 1.0f;
    public h40 f;
    public h40 g;
    public h40 h;
    public h40 i;
    public boolean j;
    public kra k;
    public ByteBuffer l;
    public ByteBuffer m;
    public long n;
    public long o;
    public boolean p;

    public lra(boolean z) {
        h40 h40Var = h40.e;
        this.f = h40Var;
        this.g = h40Var;
        this.h = h40Var;
        this.i = h40Var;
        ByteBuffer byteBuffer = l40.a;
        this.l = byteBuffer;
        this.m = byteBuffer;
        this.c = -1;
        this.b = z;
    }

    @Override // l40
    public final boolean d() {
        if (this.p) {
            kra kraVar = this.k;
            if (kraVar != null) {
                a7i.q(kraVar.k >= 0);
                if (kraVar.i.o() * kraVar.k * kraVar.b == 0) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // l40
    public final ByteBuffer e() {
        kra kraVar = this.k;
        if (kraVar != null) {
            ira iraVar = kraVar.i;
            int i = kraVar.b;
            a7i.q(kraVar.k >= 0);
            int o = iraVar.o() * kraVar.k * i;
            if (o > 0) {
                if (this.l.capacity() < o) {
                    this.l = ByteBuffer.allocateDirect(o).order(ByteOrder.nativeOrder());
                } else {
                    this.l.clear();
                }
                ByteBuffer byteBuffer = this.l;
                a7i.q(kraVar.k >= 0);
                int min = Math.min(byteBuffer.remaining() / (iraVar.o() * i), kraVar.k);
                iraVar.c(min, byteBuffer);
                kraVar.k -= min;
                System.arraycopy(iraVar.h(), min * i, iraVar.h(), 0, kraVar.k * i);
                this.l.flip();
                this.o += o;
                this.m = this.l;
            }
        }
        ByteBuffer byteBuffer2 = this.m;
        this.m = l40.a;
        return byteBuffer2;
    }

    @Override // l40
    public final void f(j40 j40Var) {
        if (isActive()) {
            h40 h40Var = this.f;
            this.h = h40Var;
            h40 h40Var2 = this.g;
            this.i = h40Var2;
            if (this.j) {
                this.k = new kra(h40Var.a, h40Var.b, this.d, this.e, h40Var2.a, h40Var.c == 4);
            } else {
                kra kraVar = this.k;
                if (kraVar != null) {
                    kraVar.j = 0;
                    kraVar.k = 0;
                    kraVar.l = 0;
                    kraVar.m = 0;
                    kraVar.n = 0;
                    kraVar.o = 0;
                    kraVar.p = 0;
                    kraVar.q = 0.0d;
                    kraVar.i.flush();
                }
            }
        }
        this.m = l40.a;
        this.n = 0L;
        this.o = 0L;
        this.p = false;
    }

    @Override // l40
    public final void g(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            kra kraVar = this.k;
            kraVar.getClass();
            this.n += byteBuffer.remaining();
            int remaining = byteBuffer.remaining();
            int i = kraVar.b;
            ira iraVar = kraVar.i;
            int o = remaining / (iraVar.o() * i);
            iraVar.p(o);
            iraVar.a(remaining, byteBuffer);
            kraVar.j += o;
            kraVar.b();
        }
    }

    @Override // l40
    public final h40 h(h40 h40Var) {
        int i = h40Var.c;
        if (i != 2 && i != 4) {
            throw new k40(h40Var);
        }
        int i2 = this.c;
        if (i2 == -1) {
            i2 = h40Var.a;
        }
        this.f = h40Var;
        h40 h40Var2 = new h40(i2, h40Var.b, h40Var.c);
        this.g = h40Var2;
        this.j = true;
        return h40Var2;
    }

    @Override // l40
    public final void i() {
        kra kraVar = this.k;
        if (kraVar != null) {
            int i = kraVar.j;
            float f = kraVar.c;
            float f2 = kraVar.d;
            double d = f / f2;
            int i2 = kraVar.k + ((int) (((((((i - r7) / d) + kraVar.o) + kraVar.q) + kraVar.l) / (kraVar.e * f2)) + 0.5d));
            kraVar.q = 0.0d;
            ira iraVar = kraVar.i;
            int i3 = kraVar.h << 1;
            iraVar.p(i + i3);
            iraVar.d(i * kraVar.b, i3);
            kraVar.j += i3;
            kraVar.b();
            if (kraVar.k > i2) {
                kraVar.k = Math.max(i2, 0);
            }
            kraVar.j = 0;
            kraVar.o = 0;
            kraVar.l = 0;
        }
        this.p = true;
    }

    @Override // l40
    public final boolean isActive() {
        if (this.g.a != -1) {
            return this.b || Math.abs(this.d - 1.0f) >= 1.0E-4f || Math.abs(this.e - 1.0f) >= 1.0E-4f || this.g.a != this.f.a;
        }
        return false;
    }

    @Override // l40
    public final long j(long j) {
        if (this.o < 1024) {
            return (long) (j / this.d);
        }
        long j2 = this.n;
        this.k.getClass();
        long o = j2 - (r2.i.o() * (r2.j * r2.b));
        int i = this.i.a;
        int i2 = this.h.a;
        long j3 = this.o;
        return i == i2 ? pjf.g0(j, j3, o, RoundingMode.DOWN) : pjf.g0(j, j3 * i2, o * i, RoundingMode.DOWN);
    }

    @Override // l40
    public final void reset() {
        this.d = 1.0f;
        this.e = 1.0f;
        h40 h40Var = h40.e;
        this.f = h40Var;
        this.g = h40Var;
        this.h = h40Var;
        this.i = h40Var;
        ByteBuffer byteBuffer = l40.a;
        this.l = byteBuffer;
        this.m = byteBuffer;
        this.c = -1;
        this.j = false;
        this.k = null;
        this.n = 0L;
        this.o = 0L;
        this.p = false;
    }
}
