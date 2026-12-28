// default package

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class dh0 implements q40 {
    public m40 b;
    public m40 c;
    public m40 d;
    public m40 e;
    public ByteBuffer f;
    public ByteBuffer g;
    public boolean h;

    public dh0() {
        ByteBuffer byteBuffer = q40.a;
        this.f = byteBuffer;
        this.g = byteBuffer;
        m40 m40Var = m40.e;
        this.d = m40Var;
        this.e = m40Var;
        this.b = m40Var;
        this.c = m40Var;
    }

    public m40 a(m40 m40Var) {
        if (m40Var.c == 2) {
            return m40Var.a == -1 ? m40.e : m40Var;
        }
        throw new p40(m40Var);
    }

    @Override // q40
    public boolean c() {
        return this.h && this.g == q40.a;
    }

    @Override // q40
    public ByteBuffer d() {
        ByteBuffer byteBuffer = this.g;
        this.g = q40.a;
        return byteBuffer;
    }

    @Override // q40
    public final void e(o40 o40Var) {
        this.g = q40.a;
        this.h = false;
        this.b = this.d;
        this.c = this.e;
        b();
    }

    @Override // q40
    public final m40 g(m40 m40Var) {
        this.d = m40Var;
        this.e = a(m40Var);
        return isActive() ? this.e : m40.e;
    }

    @Override // q40
    public final void h() {
        this.h = true;
        j();
    }

    @Override // q40
    public boolean isActive() {
        return this.e != m40.e;
    }

    public final ByteBuffer l(int i) {
        if (this.f.capacity() < i) {
            this.f = ByteBuffer.allocateDirect(i).order(ByteOrder.nativeOrder());
        } else {
            this.f.clear();
        }
        ByteBuffer byteBuffer = this.f;
        this.g = byteBuffer;
        return byteBuffer;
    }

    @Override // q40
    public final void reset() {
        ByteBuffer byteBuffer = q40.a;
        this.g = byteBuffer;
        this.h = false;
        this.f = byteBuffer;
        m40 m40Var = m40.e;
        this.d = m40Var;
        this.e = m40Var;
        this.b = m40Var;
        this.c = m40Var;
        k();
    }

    public void b() {
    }

    public void j() {
    }

    public void k() {
    }

    @Override // q40
    public long i(long j) {
        return j;
    }
}
