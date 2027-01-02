// default package

import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class pma implements k40 {
    public final boolean b;
    public int c;
    public float d = 1.0f;
    public float e = 1.0f;
    public g40 f;
    public g40 g;
    public g40 h;
    public g40 i;
    public boolean j;
    public oma k;
    public ByteBuffer l;
    public ByteBuffer m;
    public long n;
    public long o;
    public boolean p;

    public pma(boolean z) {
        g40 g40Var = g40.e;
        this.f = g40Var;
        this.g = g40Var;
        this.h = g40Var;
        this.i = g40Var;
        ByteBuffer byteBuffer = k40.a;
        this.l = byteBuffer;
        this.m = byteBuffer;
        this.c = -1;
        this.b = z;
    }

    @Override // k40
    public final boolean d() {
        if (this.p) {
            oma omaVar = this.k;
            if (omaVar != null) {
                d7i.q(omaVar.k >= 0);
                if (omaVar.i.o() * omaVar.k * omaVar.b == 0) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // k40
    public final ByteBuffer e() {
        oma omaVar = this.k;
        if (omaVar != null) {
            mma mmaVar = omaVar.i;
            int i = omaVar.b;
            d7i.q(omaVar.k >= 0);
            int o = mmaVar.o() * omaVar.k * i;
            if (o > 0) {
                if (this.l.capacity() < o) {
                    this.l = ByteBuffer.allocateDirect(o).order(ByteOrder.nativeOrder());
                } else {
                    this.l.clear();
                }
                ByteBuffer byteBuffer = this.l;
                d7i.q(omaVar.k >= 0);
                int min = Math.min(byteBuffer.remaining() / (mmaVar.o() * i), omaVar.k);
                mmaVar.c(min, byteBuffer);
                omaVar.k -= min;
                System.arraycopy(mmaVar.h(), min * i, mmaVar.h(), 0, omaVar.k * i);
                this.l.flip();
                this.o += o;
                this.m = this.l;
            }
        }
        ByteBuffer byteBuffer2 = this.m;
        this.m = k40.a;
        return byteBuffer2;
    }

    @Override // k40
    public final void f(i40 i40Var) {
        if (isActive()) {
            g40 g40Var = this.f;
            this.h = g40Var;
            g40 g40Var2 = this.g;
            this.i = g40Var2;
            if (this.j) {
                this.k = new oma(g40Var.a, g40Var.b, this.d, this.e, g40Var2.a, g40Var.c == 4);
            } else {
                oma omaVar = this.k;
                if (omaVar != null) {
                    omaVar.j = 0;
                    omaVar.k = 0;
                    omaVar.l = 0;
                    omaVar.m = 0;
                    omaVar.n = 0;
                    omaVar.o = 0;
                    omaVar.p = 0;
                    omaVar.q = 0.0d;
                    omaVar.i.flush();
                }
            }
        }
        this.m = k40.a;
        this.n = 0L;
        this.o = 0L;
        this.p = false;
    }

    @Override // k40
    public final void g(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            oma omaVar = this.k;
            omaVar.getClass();
            this.n += byteBuffer.remaining();
            int remaining = byteBuffer.remaining();
            int i = omaVar.b;
            mma mmaVar = omaVar.i;
            int o = remaining / (mmaVar.o() * i);
            mmaVar.p(o);
            mmaVar.a(remaining, byteBuffer);
            omaVar.j += o;
            omaVar.b();
        }
    }

    @Override // k40
    public final g40 h(g40 g40Var) {
        int i = g40Var.c;
        if (i != 2 && i != 4) {
            throw new j40(g40Var);
        }
        int i2 = this.c;
        if (i2 == -1) {
            i2 = g40Var.a;
        }
        this.f = g40Var;
        g40 g40Var2 = new g40(i2, g40Var.b, g40Var.c);
        this.g = g40Var2;
        this.j = true;
        return g40Var2;
    }

    @Override // k40
    public final void i() {
        oma omaVar = this.k;
        if (omaVar != null) {
            int i = omaVar.j;
            float f = omaVar.c;
            float f2 = omaVar.d;
            double d = f / f2;
            int i2 = omaVar.k + ((int) (((((((i - r7) / d) + omaVar.o) + omaVar.q) + omaVar.l) / (omaVar.e * f2)) + 0.5d));
            omaVar.q = 0.0d;
            mma mmaVar = omaVar.i;
            int i3 = omaVar.h << 1;
            mmaVar.p(i + i3);
            mmaVar.d(i * omaVar.b, i3);
            omaVar.j += i3;
            omaVar.b();
            if (omaVar.k > i2) {
                omaVar.k = Math.max(i2, 0);
            }
            omaVar.j = 0;
            omaVar.o = 0;
            omaVar.l = 0;
        }
        this.p = true;
    }

    @Override // k40
    public final boolean isActive() {
        if (this.g.a != -1) {
            return this.b || Math.abs(this.d - 1.0f) >= 1.0E-4f || Math.abs(this.e - 1.0f) >= 1.0E-4f || this.g.a != this.f.a;
        }
        return false;
    }

    @Override // k40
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
        return i == i2 ? ojf.g0(j, j3, o, RoundingMode.DOWN) : ojf.g0(j, j3 * i2, o * i, RoundingMode.DOWN);
    }

    @Override // k40
    public final void reset() {
        this.d = 1.0f;
        this.e = 1.0f;
        g40 g40Var = g40.e;
        this.f = g40Var;
        this.g = g40Var;
        this.h = g40Var;
        this.i = g40Var;
        ByteBuffer byteBuffer = k40.a;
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
