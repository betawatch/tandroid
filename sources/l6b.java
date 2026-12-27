// default package

import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class l6b implements f50 {
    public final boolean b;
    public int c;
    public float d = 1.0f;
    public float e = 1.0f;
    public b50 f;
    public b50 g;
    public b50 h;
    public b50 i;
    public boolean j;
    public k6b k;
    public ByteBuffer l;
    public ByteBuffer m;
    public long n;
    public long o;
    public boolean p;

    public l6b(boolean z) {
        b50 b50Var = b50.e;
        this.f = b50Var;
        this.g = b50Var;
        this.h = b50Var;
        this.i = b50Var;
        ByteBuffer byteBuffer = f50.a;
        this.l = byteBuffer;
        this.m = byteBuffer;
        this.c = -1;
        this.b = z;
    }

    @Override // f50
    public final boolean c() {
        if (this.p) {
            k6b k6bVar = this.k;
            if (k6bVar != null) {
                v2h.q(k6bVar.k >= 0);
                if (k6bVar.i.o() * k6bVar.k * k6bVar.b == 0) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // f50
    public final ByteBuffer d() {
        k6b k6bVar = this.k;
        if (k6bVar != null) {
            i6b i6bVar = k6bVar.i;
            int i = k6bVar.b;
            v2h.q(k6bVar.k >= 0);
            int o = i6bVar.o() * k6bVar.k * i;
            if (o > 0) {
                if (this.l.capacity() < o) {
                    this.l = ByteBuffer.allocateDirect(o).order(ByteOrder.nativeOrder());
                } else {
                    this.l.clear();
                }
                ByteBuffer byteBuffer = this.l;
                v2h.q(k6bVar.k >= 0);
                int min = Math.min(byteBuffer.remaining() / (i6bVar.o() * i), k6bVar.k);
                i6bVar.c(min, byteBuffer);
                k6bVar.k -= min;
                System.arraycopy(i6bVar.h(), min * i, i6bVar.h(), 0, k6bVar.k * i);
                this.l.flip();
                this.o += o;
                this.m = this.l;
            }
        }
        ByteBuffer byteBuffer2 = this.m;
        this.m = f50.a;
        return byteBuffer2;
    }

    @Override // f50
    public final void e(d50 d50Var) {
        if (isActive()) {
            b50 b50Var = this.f;
            this.h = b50Var;
            b50 b50Var2 = this.g;
            this.i = b50Var2;
            if (this.j) {
                this.k = new k6b(b50Var.a, b50Var.b, this.d, this.e, b50Var2.a, b50Var.c == 4);
            } else {
                k6b k6bVar = this.k;
                if (k6bVar != null) {
                    k6bVar.j = 0;
                    k6bVar.k = 0;
                    k6bVar.l = 0;
                    k6bVar.m = 0;
                    k6bVar.n = 0;
                    k6bVar.o = 0;
                    k6bVar.p = 0;
                    k6bVar.q = 0.0d;
                    k6bVar.i.flush();
                }
            }
        }
        this.m = f50.a;
        this.n = 0L;
        this.o = 0L;
        this.p = false;
    }

    @Override // f50
    public final void f(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            k6b k6bVar = this.k;
            k6bVar.getClass();
            this.n += byteBuffer.remaining();
            int remaining = byteBuffer.remaining();
            int i = k6bVar.b;
            i6b i6bVar = k6bVar.i;
            int o = remaining / (i6bVar.o() * i);
            i6bVar.p(o);
            i6bVar.a(remaining, byteBuffer);
            k6bVar.j += o;
            k6bVar.b();
        }
    }

    @Override // f50
    public final b50 g(b50 b50Var) {
        int i = b50Var.c;
        if (i != 2 && i != 4) {
            throw new e50(b50Var);
        }
        int i2 = this.c;
        if (i2 == -1) {
            i2 = b50Var.a;
        }
        this.f = b50Var;
        b50 b50Var2 = new b50(i2, b50Var.b, b50Var.c);
        this.g = b50Var2;
        this.j = true;
        return b50Var2;
    }

    @Override // f50
    public final void h() {
        k6b k6bVar = this.k;
        if (k6bVar != null) {
            int i = k6bVar.j;
            float f = k6bVar.c;
            float f2 = k6bVar.d;
            double d = f / f2;
            int i2 = k6bVar.k + ((int) (((((((i - r7) / d) + k6bVar.o) + k6bVar.q) + k6bVar.l) / (k6bVar.e * f2)) + 0.5d));
            k6bVar.q = 0.0d;
            i6b i6bVar = k6bVar.i;
            int i3 = k6bVar.h << 1;
            i6bVar.p(i + i3);
            i6bVar.d(i * k6bVar.b, i3);
            k6bVar.j += i3;
            k6bVar.b();
            if (k6bVar.k > i2) {
                k6bVar.k = Math.max(i2, 0);
            }
            k6bVar.j = 0;
            k6bVar.o = 0;
            k6bVar.l = 0;
        }
        this.p = true;
    }

    @Override // f50
    public final long i(long j) {
        if (this.o < 1024) {
            return (long) (j / this.d);
        }
        long j2 = this.n;
        this.k.getClass();
        long o = j2 - (r2.i.o() * (r2.j * r2.b));
        int i = this.i.a;
        int i2 = this.h.a;
        long j3 = this.o;
        return i == i2 ? ufe.g0(j, j3, o, RoundingMode.DOWN) : ufe.g0(j, j3 * i2, o * i, RoundingMode.DOWN);
    }

    @Override // f50
    public final boolean isActive() {
        if (this.g.a != -1) {
            return this.b || Math.abs(this.d - 1.0f) >= 1.0E-4f || Math.abs(this.e - 1.0f) >= 1.0E-4f || this.g.a != this.f.a;
        }
        return false;
    }

    @Override // f50
    public final void reset() {
        this.d = 1.0f;
        this.e = 1.0f;
        b50 b50Var = b50.e;
        this.f = b50Var;
        this.g = b50Var;
        this.h = b50Var;
        this.i = b50Var;
        ByteBuffer byteBuffer = f50.a;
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
