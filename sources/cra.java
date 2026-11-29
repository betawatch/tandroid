// default package

import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class cra implements p30 {
    public float b;
    public float c;
    public l30 d;
    public l30 e;
    public l30 f;
    public l30 g;
    public boolean h;
    public bra i;
    public ByteBuffer j;
    public ByteBuffer k;
    public long l;
    public long m;
    public boolean n;

    @Override // p30
    public final boolean a() {
        if (this.n) {
            bra braVar = this.i;
            if (braVar != null) {
                kze.p(braVar.k >= 0);
                if (braVar.i.o() * braVar.k * braVar.b == 0) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // p30
    public final ByteBuffer b() {
        bra braVar = this.i;
        if (braVar != null) {
            zqa zqaVar = braVar.i;
            int i = braVar.b;
            kze.p(braVar.k >= 0);
            int o = zqaVar.o() * braVar.k * i;
            if (o > 0) {
                if (this.j.capacity() < o) {
                    this.j = ByteBuffer.allocateDirect(o).order(ByteOrder.nativeOrder());
                } else {
                    this.j.clear();
                }
                ByteBuffer byteBuffer = this.j;
                kze.p(braVar.k >= 0);
                int min = Math.min(byteBuffer.remaining() / (zqaVar.o() * i), braVar.k);
                zqaVar.b(min, byteBuffer);
                braVar.k -= min;
                System.arraycopy(zqaVar.h(), min * i, zqaVar.h(), 0, braVar.k * i);
                this.j.flip();
                this.m += o;
                this.k = this.j;
            }
        }
        ByteBuffer byteBuffer2 = this.k;
        this.k = p30.a;
        return byteBuffer2;
    }

    @Override // p30
    public final void c(n30 n30Var) {
        if (isActive()) {
            l30 l30Var = this.d;
            this.f = l30Var;
            l30 l30Var2 = this.e;
            this.g = l30Var2;
            if (this.h) {
                this.i = new bra(l30Var.a, l30Var.b, this.b, this.c, l30Var2.a, l30Var.c == 4);
            } else {
                bra braVar = this.i;
                if (braVar != null) {
                    braVar.j = 0;
                    braVar.k = 0;
                    braVar.l = 0;
                    braVar.m = 0;
                    braVar.n = 0;
                    braVar.o = 0;
                    braVar.p = 0;
                    braVar.q = 0.0d;
                    braVar.i.flush();
                }
            }
        }
        this.k = p30.a;
        this.l = 0L;
        this.m = 0L;
        this.n = false;
    }

    @Override // p30
    public final void d(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            bra braVar = this.i;
            braVar.getClass();
            this.l += byteBuffer.remaining();
            int remaining = byteBuffer.remaining();
            int i = braVar.b;
            zqa zqaVar = braVar.i;
            int o = remaining / (zqaVar.o() * i);
            zqaVar.p(o);
            zqaVar.a(remaining, byteBuffer);
            braVar.j += o;
            braVar.b();
        }
    }

    @Override // p30
    public final l30 e(l30 l30Var) {
        int i = l30Var.c;
        if (i != 2 && i != 4) {
            throw new o30(l30Var);
        }
        int i2 = l30Var.a;
        this.d = l30Var;
        l30 l30Var2 = new l30(i2, l30Var.b, i);
        this.e = l30Var2;
        this.h = true;
        return l30Var2;
    }

    @Override // p30
    public final void f() {
        bra braVar = this.i;
        if (braVar != null) {
            int i = braVar.j;
            float f = braVar.c;
            float f2 = braVar.d;
            double d = f / f2;
            int i2 = braVar.k + ((int) (((((((i - r7) / d) + braVar.o) + braVar.q) + braVar.l) / (braVar.e * f2)) + 0.5d));
            braVar.q = 0.0d;
            zqa zqaVar = braVar.i;
            int i3 = braVar.h << 1;
            zqaVar.p(i + i3);
            zqaVar.c(i * braVar.b, i3);
            braVar.j += i3;
            braVar.b();
            if (braVar.k > i2) {
                braVar.k = Math.max(i2, 0);
            }
            braVar.j = 0;
            braVar.o = 0;
            braVar.l = 0;
        }
        this.n = true;
    }

    @Override // p30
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
        return i == i2 ? ifc.b0(j, j3, o, RoundingMode.DOWN) : ifc.b0(j, j3 * i2, o * i, RoundingMode.DOWN);
    }

    @Override // p30
    public final boolean isActive() {
        if (this.e.a != -1) {
            return Math.abs(this.b - 1.0f) >= 1.0E-4f || Math.abs(this.c - 1.0f) >= 1.0E-4f || this.e.a != this.d.a;
        }
        return false;
    }

    @Override // p30
    public final void reset() {
        this.b = 1.0f;
        this.c = 1.0f;
        l30 l30Var = l30.e;
        this.d = l30Var;
        this.e = l30Var;
        this.f = l30Var;
        this.g = l30Var;
        ByteBuffer byteBuffer = p30.a;
        this.j = byteBuffer;
        this.k = byteBuffer;
        this.h = false;
        this.i = null;
        this.l = 0L;
        this.m = 0L;
        this.n = false;
    }
}
