// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class h1f extends dh0 {
    public int i;
    public int j;
    public boolean k;
    public int l;
    public byte[] m;
    public int n;
    public long o;

    @Override // dh0
    public final m40 a(m40 m40Var) {
        if (!t7f.P(m40Var.c)) {
            throw new p40(m40Var);
        }
        this.k = true;
        return (this.i == 0 && this.j == 0) ? m40.e : m40Var;
    }

    @Override // dh0
    public final void b() {
        if (this.k) {
            this.k = false;
            int i = this.j;
            int i2 = this.b.d;
            this.m = new byte[i * i2];
            this.l = this.i * i2;
        }
        this.n = 0;
    }

    @Override // dh0, q40
    public final boolean c() {
        return super.c() && this.n == 0;
    }

    @Override // dh0, q40
    public final ByteBuffer d() {
        int i;
        if (super.c() && (i = this.n) > 0) {
            l(i).put(this.m, 0, this.n).flip();
            this.n = 0;
        }
        return super.d();
    }

    @Override // q40
    public final void f(ByteBuffer byteBuffer) {
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        int i = limit - position;
        if (i != 0) {
            int min = Math.min(i, this.l);
            this.o += min / this.b.d;
            this.l -= min;
            byteBuffer.position(position + min);
            if (this.l > 0) {
                return;
            }
            int i2 = i - min;
            int length = (this.n + i2) - this.m.length;
            ByteBuffer l = l(length);
            int j = t7f.j(length, 0, this.n);
            l.put(this.m, 0, j);
            int j2 = t7f.j(length - j, 0, i2);
            byteBuffer.limit(byteBuffer.position() + j2);
            l.put(byteBuffer);
            byteBuffer.limit(limit);
            int i3 = i2 - j2;
            int i4 = this.n - j;
            this.n = i4;
            byte[] bArr = this.m;
            System.arraycopy(bArr, j, bArr, 0, i4);
            byteBuffer.get(this.m, this.n, i3);
            this.n += i3;
            l.flip();
        }
    }

    @Override // dh0, q40
    public final long i(long j) {
        return Math.max(0L, j - t7f.e0(this.b.a, this.j + this.i));
    }

    @Override // dh0
    public final void j() {
        if (this.k) {
            if (this.n > 0) {
                this.o += r0 / this.b.d;
            }
            this.n = 0;
        }
    }

    @Override // dh0
    public final void k() {
        this.m = t7f.b;
    }
}
