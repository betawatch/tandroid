// default package

import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class gta implements z20 {
    public float b;
    public float c;
    public v20 d;
    public v20 e;
    public v20 f;
    public v20 g;
    public boolean h;
    public fta i;
    public ByteBuffer j;
    public ByteBuffer k;
    public long l;
    public long m;
    public boolean n;

    @Override // z20
    public final boolean a() {
        if (this.n) {
            fta ftaVar = this.i;
            if (ftaVar != null) {
                y1f.p(ftaVar.k >= 0);
                if (ftaVar.i.o() * ftaVar.k * ftaVar.b == 0) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // z20
    public final ByteBuffer b() {
        fta ftaVar = this.i;
        if (ftaVar != null) {
            dta dtaVar = ftaVar.i;
            int i = ftaVar.b;
            y1f.p(ftaVar.k >= 0);
            int o = dtaVar.o() * ftaVar.k * i;
            if (o > 0) {
                if (this.j.capacity() < o) {
                    this.j = ByteBuffer.allocateDirect(o).order(ByteOrder.nativeOrder());
                } else {
                    this.j.clear();
                }
                ByteBuffer byteBuffer = this.j;
                y1f.p(ftaVar.k >= 0);
                int min = Math.min(byteBuffer.remaining() / (dtaVar.o() * i), ftaVar.k);
                dtaVar.b(min, byteBuffer);
                ftaVar.k -= min;
                System.arraycopy(dtaVar.h(), min * i, dtaVar.h(), 0, ftaVar.k * i);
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
                this.i = new fta(v20Var.a, v20Var.b, this.b, this.c, v20Var2.a, v20Var.c == 4);
            } else {
                fta ftaVar = this.i;
                if (ftaVar != null) {
                    ftaVar.j = 0;
                    ftaVar.k = 0;
                    ftaVar.l = 0;
                    ftaVar.m = 0;
                    ftaVar.n = 0;
                    ftaVar.o = 0;
                    ftaVar.p = 0;
                    ftaVar.q = 0.0d;
                    ftaVar.i.flush();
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
            fta ftaVar = this.i;
            ftaVar.getClass();
            this.l += byteBuffer.remaining();
            int remaining = byteBuffer.remaining();
            int i = ftaVar.b;
            dta dtaVar = ftaVar.i;
            int o = remaining / (dtaVar.o() * i);
            dtaVar.p(o);
            dtaVar.a(remaining, byteBuffer);
            ftaVar.j += o;
            ftaVar.b();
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
        fta ftaVar = this.i;
        if (ftaVar != null) {
            int i = ftaVar.j;
            float f = ftaVar.c;
            float f2 = ftaVar.d;
            double d = f / f2;
            int i2 = ftaVar.k + ((int) (((((((i - r7) / d) + ftaVar.o) + ftaVar.q) + ftaVar.l) / (ftaVar.e * f2)) + 0.5d));
            ftaVar.q = 0.0d;
            dta dtaVar = ftaVar.i;
            int i3 = ftaVar.h << 1;
            dtaVar.p(i + i3);
            dtaVar.c(i * ftaVar.b, i3);
            ftaVar.j += i3;
            ftaVar.b();
            if (ftaVar.k > i2) {
                ftaVar.k = Math.max(i2, 0);
            }
            ftaVar.j = 0;
            ftaVar.o = 0;
            ftaVar.l = 0;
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
        return i == i2 ? mhc.b0(j, j3, o, RoundingMode.DOWN) : mhc.b0(j, j3 * i2, o * i, RoundingMode.DOWN);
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
