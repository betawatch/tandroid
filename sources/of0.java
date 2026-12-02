// default package

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public abstract class of0 implements z20 {
    public v20 b;
    public v20 c;
    public v20 d;
    public v20 e;
    public ByteBuffer f;
    public ByteBuffer g;
    public boolean h;

    public of0() {
        ByteBuffer byteBuffer = z20.a;
        this.f = byteBuffer;
        this.g = byteBuffer;
        v20 v20Var = v20.e;
        this.d = v20Var;
        this.e = v20Var;
        this.b = v20Var;
        this.c = v20Var;
    }

    @Override // z20
    public boolean a() {
        return this.h && this.g == z20.a;
    }

    @Override // z20
    public ByteBuffer b() {
        ByteBuffer byteBuffer = this.g;
        this.g = z20.a;
        return byteBuffer;
    }

    @Override // z20
    public final void c(x20 x20Var) {
        this.g = z20.a;
        this.h = false;
        this.b = this.d;
        this.c = this.e;
        i();
    }

    @Override // z20
    public final v20 e(v20 v20Var) {
        this.d = v20Var;
        this.e = h(v20Var);
        return isActive() ? this.e : v20.e;
    }

    @Override // z20
    public final void f() {
        this.h = true;
        j();
    }

    public v20 h(v20 v20Var) {
        if (v20Var.c == 2) {
            return v20Var.a == -1 ? v20.e : v20Var;
        }
        throw new y20(v20Var);
    }

    @Override // z20
    public boolean isActive() {
        return this.e != v20.e;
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

    @Override // z20
    public final void reset() {
        ByteBuffer byteBuffer = z20.a;
        this.g = byteBuffer;
        this.h = false;
        this.f = byteBuffer;
        v20 v20Var = v20.e;
        this.d = v20Var;
        this.e = v20Var;
        this.b = v20Var;
        this.c = v20Var;
        k();
    }

    public void i() {
    }

    public void j() {
    }

    public void k() {
    }

    @Override // z20
    public long g(long j) {
        return j;
    }
}
