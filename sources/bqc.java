// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class bqc extends zh0 {
    public int i;
    public int j;
    public boolean k;
    public int l;
    public byte[] m;
    public int n;
    public long o;

    @Override // zh0
    public final d50 a(d50 d50Var) {
        if (!swc.P(d50Var.c)) {
            throw new g50(d50Var);
        }
        this.k = true;
        return (this.i == 0 && this.j == 0) ? d50.e : d50Var;
    }

    @Override // zh0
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

    @Override // zh0, h50
    public final boolean c() {
        return super.c() && this.n == 0;
    }

    @Override // zh0, h50
    public final ByteBuffer d() {
        int i;
        if (super.c() && (i = this.n) > 0) {
            l(i).put(this.m, 0, this.n).flip();
            this.n = 0;
        }
        return super.d();
    }

    @Override // h50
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
            int j = swc.j(length, 0, this.n);
            l.put(this.m, 0, j);
            int j2 = swc.j(length - j, 0, i2);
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

    @Override // zh0, h50
    public final long i(long j) {
        return Math.max(0L, j - swc.e0(this.b.a, this.j + this.i));
    }

    @Override // zh0
    public final void j() {
        if (this.k) {
            if (this.n > 0) {
                this.o += r0 / this.b.d;
            }
            this.n = 0;
        }
    }

    @Override // zh0
    public final void k() {
        this.m = swc.b;
    }
}
