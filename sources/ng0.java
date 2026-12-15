// default package

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class ng0 implements w30 {
    public s30 b;
    public s30 c;
    public s30 d;
    public s30 e;
    public ByteBuffer f;
    public ByteBuffer g;
    public boolean h;

    public ng0() {
        ByteBuffer byteBuffer = w30.a;
        this.f = byteBuffer;
        this.g = byteBuffer;
        s30 s30Var = s30.e;
        this.d = s30Var;
        this.e = s30Var;
        this.b = s30Var;
        this.c = s30Var;
    }

    @Override // w30
    public boolean a() {
        return this.h && this.g == w30.a;
    }

    @Override // w30
    public ByteBuffer b() {
        ByteBuffer byteBuffer = this.g;
        this.g = w30.a;
        return byteBuffer;
    }

    @Override // w30
    public final void c(u30 u30Var) {
        this.g = w30.a;
        this.h = false;
        this.b = this.d;
        this.c = this.e;
        i();
    }

    @Override // w30
    public final s30 e(s30 s30Var) {
        this.d = s30Var;
        this.e = h(s30Var);
        return isActive() ? this.e : s30.e;
    }

    @Override // w30
    public final void f() {
        this.h = true;
        j();
    }

    public s30 h(s30 s30Var) {
        if (s30Var.c == 2) {
            return s30Var.a == -1 ? s30.e : s30Var;
        }
        throw new v30(s30Var);
    }

    @Override // w30
    public boolean isActive() {
        return this.e != s30.e;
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

    @Override // w30
    public final void reset() {
        ByteBuffer byteBuffer = w30.a;
        this.g = byteBuffer;
        this.h = false;
        this.f = byteBuffer;
        s30 s30Var = s30.e;
        this.d = s30Var;
        this.e = s30Var;
        this.b = s30Var;
        this.c = s30Var;
        k();
    }

    public void i() {
    }

    public void j() {
    }

    public void k() {
    }

    @Override // w30
    public long g(long j) {
        return j;
    }
}
