// default package

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class bg0 implements m30 {
    public i30 b;
    public i30 c;
    public i30 d;
    public i30 e;
    public ByteBuffer f;
    public ByteBuffer g;
    public boolean h;

    public bg0() {
        ByteBuffer byteBuffer = m30.a;
        this.f = byteBuffer;
        this.g = byteBuffer;
        i30 i30Var = i30.e;
        this.d = i30Var;
        this.e = i30Var;
        this.b = i30Var;
        this.c = i30Var;
    }

    @Override // m30
    public boolean a() {
        return this.h && this.g == m30.a;
    }

    @Override // m30
    public ByteBuffer b() {
        ByteBuffer byteBuffer = this.g;
        this.g = m30.a;
        return byteBuffer;
    }

    @Override // m30
    public final void c(k30 k30Var) {
        this.g = m30.a;
        this.h = false;
        this.b = this.d;
        this.c = this.e;
        i();
    }

    @Override // m30
    public final i30 e(i30 i30Var) {
        this.d = i30Var;
        this.e = h(i30Var);
        return isActive() ? this.e : i30.e;
    }

    @Override // m30
    public final void f() {
        this.h = true;
        j();
    }

    public i30 h(i30 i30Var) {
        if (i30Var.c == 2) {
            return i30Var.a == -1 ? i30.e : i30Var;
        }
        throw new l30(i30Var);
    }

    @Override // m30
    public boolean isActive() {
        return this.e != i30.e;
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

    @Override // m30
    public final void reset() {
        ByteBuffer byteBuffer = m30.a;
        this.g = byteBuffer;
        this.h = false;
        this.f = byteBuffer;
        i30 i30Var = i30.e;
        this.d = i30Var;
        this.e = i30Var;
        this.b = i30Var;
        this.c = i30Var;
        k();
    }

    public void i() {
    }

    public void j() {
    }

    public void k() {
    }

    @Override // m30
    public long g(long j) {
        return j;
    }
}
