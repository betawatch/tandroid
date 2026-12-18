// default package

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class m2b implements g40 {
    public long b;
    public long c;
    public c40 d;
    public c40 e;
    public ByteBuffer f;
    public ByteBuffer g;
    public ByteBuffer h;
    public long i;
    public long j;
    public boolean k;

    @Override // g40
    public final boolean c() {
        return this.k && this.i >= this.j && !this.h.hasRemaining();
    }

    @Override // g40
    public final ByteBuffer d() {
        if (this.k && !this.h.hasRemaining()) {
            long j = this.i;
            long j2 = this.j;
            if (j < j2) {
                long j3 = (j2 - j) * this.d.d;
                nif.q(j3 >= 0);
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
        this.h = g40.a;
        return byteBuffer;
    }

    @Override // g40
    public final void e(e40 e40Var) {
        c40 c40Var = this.e;
        this.d = c40Var;
        long j = this.c;
        this.b = j;
        this.j = ovc.s(c40Var.a, j);
        this.i = 0L;
        ByteBuffer byteBuffer = g40.a;
        this.g = byteBuffer;
        this.f = byteBuffer;
        this.h = byteBuffer;
        this.k = false;
        nif.q(!isActive() || e40Var.a == 0);
    }

    @Override // g40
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

    @Override // g40
    public final c40 g(c40 c40Var) {
        if (!ovc.P(c40Var.c)) {
            throw new f40(c40Var);
        }
        this.e = c40Var;
        return c40Var;
    }

    @Override // g40
    public final void h() {
        this.k = true;
    }

    @Override // g40
    public final boolean isActive() {
        return (this.d.equals(c40.e) || this.b == -9223372036854775807L) ? false : true;
    }

    @Override // g40
    public final void reset() {
        c40 c40Var = c40.e;
        this.e = c40Var;
        this.d = c40Var;
        this.j = 0L;
        this.b = -9223372036854775807L;
        this.c = -9223372036854775807L;
        this.i = 0L;
        ByteBuffer byteBuffer = g40.a;
        this.g = byteBuffer;
        this.f = byteBuffer;
        this.k = false;
    }

    @Override // g40
    public final long i(long j) {
        return j;
    }
}
