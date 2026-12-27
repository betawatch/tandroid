// default package

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class s3b implements f50 {
    public long b;
    public long c;
    public b50 d;
    public b50 e;
    public ByteBuffer f;
    public ByteBuffer g;
    public ByteBuffer h;
    public long i;
    public long j;
    public boolean k;

    @Override // f50
    public final boolean c() {
        return this.k && this.i >= this.j && !this.h.hasRemaining();
    }

    @Override // f50
    public final ByteBuffer d() {
        if (this.k && !this.h.hasRemaining()) {
            long j = this.i;
            long j2 = this.j;
            if (j < j2) {
                long j3 = (j2 - j) * this.d.d;
                i4h.q(j3 >= 0);
                if (this.g.capacity() == 0) {
                    this.g = ByteBuffer.allocateDirect(this.d.d << 12).order(ByteOrder.nativeOrder());
                }
                this.g.clear();
                if (j3 < this.g.capacity()) {
                    this.g.limit((int) j3);
                }
                this.i += this.g.remaining() / this.d.d;
                return this.g;
            }
        }
        ByteBuffer byteBuffer = this.h;
        this.h = f50.a;
        return byteBuffer;
    }

    @Override // f50
    public final void e(d50 d50Var) {
        b50 b50Var = this.e;
        this.d = b50Var;
        long j = this.c;
        this.b = j;
        this.j = ghe.s(b50Var.a, j);
        this.i = 0L;
        ByteBuffer byteBuffer = f50.a;
        this.g = byteBuffer;
        this.f = byteBuffer;
        this.h = byteBuffer;
        this.k = false;
        i4h.q(!isActive() || d50Var.a == 0);
    }

    @Override // f50
    public final void f(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            this.i += byteBuffer.remaining() / this.d.d;
            int remaining = byteBuffer.remaining();
            if (this.f.capacity() < remaining) {
                this.f = ByteBuffer.allocateDirect(remaining).order(ByteOrder.nativeOrder());
            } else {
                this.f.clear();
            }
            this.f.put(byteBuffer).flip();
            this.h = this.f;
        }
    }

    @Override // f50
    public final b50 g(b50 b50Var) {
        if (!ghe.P(b50Var.c)) {
            throw new e50(b50Var);
        }
        this.e = b50Var;
        return b50Var;
    }

    @Override // f50
    public final void h() {
        this.k = true;
    }

    @Override // f50
    public final boolean isActive() {
        return (this.d.equals(b50.e) || this.b == -9223372036854775807L) ? false : true;
    }

    @Override // f50
    public final void reset() {
        b50 b50Var = b50.e;
        this.e = b50Var;
        this.d = b50Var;
        this.j = 0L;
        this.b = -9223372036854775807L;
        this.c = -9223372036854775807L;
        this.i = 0L;
        ByteBuffer byteBuffer = f50.a;
        this.g = byteBuffer;
        this.f = byteBuffer;
        this.k = false;
    }

    @Override // f50
    public final long i(long j) {
        return j;
    }
}
