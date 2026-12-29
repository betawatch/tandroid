// default package

import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class dya implements q40 {
    public final boolean b;
    public int c;
    public float d = 1.0f;
    public float e = 1.0f;
    public m40 f;
    public m40 g;
    public m40 h;
    public m40 i;
    public boolean j;
    public cya k;
    public ByteBuffer l;
    public ByteBuffer m;
    public long n;
    public long o;
    public boolean p;

    public dya(boolean z) {
        m40 m40Var = m40.e;
        this.f = m40Var;
        this.g = m40Var;
        this.h = m40Var;
        this.i = m40Var;
        ByteBuffer byteBuffer = q40.a;
        this.l = byteBuffer;
        this.m = byteBuffer;
        this.c = -1;
        this.b = z;
    }

    @Override // q40
    public final boolean c() {
        if (this.p) {
            cya cyaVar = this.k;
            if (cyaVar != null) {
                wyh.q(cyaVar.k >= 0);
                if (cyaVar.i.o() * cyaVar.k * cyaVar.b == 0) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // q40
    public final ByteBuffer d() {
        cya cyaVar = this.k;
        if (cyaVar != null) {
            aya ayaVar = cyaVar.i;
            int i = cyaVar.b;
            wyh.q(cyaVar.k >= 0);
            int o = ayaVar.o() * cyaVar.k * i;
            if (o > 0) {
                if (this.l.capacity() < o) {
                    this.l = ByteBuffer.allocateDirect(o).order(ByteOrder.nativeOrder());
                } else {
                    this.l.clear();
                }
                ByteBuffer byteBuffer = this.l;
                wyh.q(cyaVar.k >= 0);
                int min = Math.min(byteBuffer.remaining() / (ayaVar.o() * i), cyaVar.k);
                ayaVar.c(min, byteBuffer);
                cyaVar.k -= min;
                System.arraycopy(ayaVar.h(), min * i, ayaVar.h(), 0, cyaVar.k * i);
                this.l.flip();
                this.o += o;
                this.m = this.l;
            }
        }
        ByteBuffer byteBuffer2 = this.m;
        this.m = q40.a;
        return byteBuffer2;
    }

    @Override // q40
    public final void e(o40 o40Var) {
        if (isActive()) {
            m40 m40Var = this.f;
            this.h = m40Var;
            m40 m40Var2 = this.g;
            this.i = m40Var2;
            if (this.j) {
                this.k = new cya(m40Var.a, m40Var.b, this.d, this.e, m40Var2.a, m40Var.c == 4);
            } else {
                cya cyaVar = this.k;
                if (cyaVar != null) {
                    cyaVar.j = 0;
                    cyaVar.k = 0;
                    cyaVar.l = 0;
                    cyaVar.m = 0;
                    cyaVar.n = 0;
                    cyaVar.o = 0;
                    cyaVar.p = 0;
                    cyaVar.q = 0.0d;
                    cyaVar.i.flush();
                }
            }
        }
        this.m = q40.a;
        this.n = 0L;
        this.o = 0L;
        this.p = false;
    }

    @Override // q40
    public final void f(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            cya cyaVar = this.k;
            cyaVar.getClass();
            this.n += byteBuffer.remaining();
            int remaining = byteBuffer.remaining();
            int i = cyaVar.b;
            aya ayaVar = cyaVar.i;
            int o = remaining / (ayaVar.o() * i);
            ayaVar.p(o);
            ayaVar.a(remaining, byteBuffer);
            cyaVar.j += o;
            cyaVar.b();
        }
    }

    @Override // q40
    public final m40 g(m40 m40Var) {
        int i = m40Var.c;
        if (i != 2 && i != 4) {
            throw new p40(m40Var);
        }
        int i2 = this.c;
        if (i2 == -1) {
            i2 = m40Var.a;
        }
        this.f = m40Var;
        m40 m40Var2 = new m40(i2, m40Var.b, m40Var.c);
        this.g = m40Var2;
        this.j = true;
        return m40Var2;
    }

    @Override // q40
    public final void h() {
        cya cyaVar = this.k;
        if (cyaVar != null) {
            int i = cyaVar.j;
            float f = cyaVar.c;
            float f2 = cyaVar.d;
            double d = f / f2;
            int i2 = cyaVar.k + ((int) (((((((i - r7) / d) + cyaVar.o) + cyaVar.q) + cyaVar.l) / (cyaVar.e * f2)) + 0.5d));
            cyaVar.q = 0.0d;
            aya ayaVar = cyaVar.i;
            int i3 = cyaVar.h << 1;
            ayaVar.p(i + i3);
            ayaVar.d(i * cyaVar.b, i3);
            cyaVar.j += i3;
            cyaVar.b();
            if (cyaVar.k > i2) {
                cyaVar.k = Math.max(i2, 0);
            }
            cyaVar.j = 0;
            cyaVar.o = 0;
            cyaVar.l = 0;
        }
        this.p = true;
    }

    @Override // q40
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
        return i == i2 ? lbf.g0(j, j3, o, RoundingMode.DOWN) : lbf.g0(j, j3 * i2, o * i, RoundingMode.DOWN);
    }

    @Override // q40
    public final boolean isActive() {
        if (this.g.a != -1) {
            return this.b || Math.abs(this.d - 1.0f) >= 1.0E-4f || Math.abs(this.e - 1.0f) >= 1.0E-4f || this.g.a != this.f.a;
        }
        return false;
    }

    @Override // q40
    public final void reset() {
        this.d = 1.0f;
        this.e = 1.0f;
        m40 m40Var = m40.e;
        this.f = m40Var;
        this.g = m40Var;
        this.h = m40Var;
        this.i = m40Var;
        ByteBuffer byteBuffer = q40.a;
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
