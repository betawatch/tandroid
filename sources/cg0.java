// default package

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public abstract class cg0 implements n30 {
    public j30 b;
    public j30 c;
    public j30 d;
    public j30 e;
    public ByteBuffer f;
    public ByteBuffer g;
    public boolean h;

    public cg0() {
        ByteBuffer byteBuffer = n30.a;
        this.f = byteBuffer;
        this.g = byteBuffer;
        j30 j30Var = j30.e;
        this.d = j30Var;
        this.e = j30Var;
        this.b = j30Var;
        this.c = j30Var;
    }

    @Override // n30
    public boolean a() {
        return this.h && this.g == n30.a;
    }

    @Override // n30
    public ByteBuffer b() {
        ByteBuffer byteBuffer = this.g;
        this.g = n30.a;
        return byteBuffer;
    }

    @Override // n30
    public final void c(l30 l30Var) {
        this.g = n30.a;
        this.h = false;
        this.b = this.d;
        this.c = this.e;
        i();
    }

    @Override // n30
    public final j30 e(j30 j30Var) {
        this.d = j30Var;
        this.e = h(j30Var);
        return isActive() ? this.e : j30.e;
    }

    @Override // n30
    public final void f() {
        this.h = true;
        j();
    }

    public j30 h(j30 j30Var) {
        if (j30Var.c == 2) {
            return j30Var.a == -1 ? j30.e : j30Var;
        }
        throw new m30(j30Var);
    }

    @Override // n30
    public boolean isActive() {
        return this.e != j30.e;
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

    @Override // n30
    public final void reset() {
        ByteBuffer byteBuffer = n30.a;
        this.g = byteBuffer;
        this.h = false;
        this.f = byteBuffer;
        j30 j30Var = j30.e;
        this.d = j30Var;
        this.e = j30Var;
        this.b = j30Var;
        this.c = j30Var;
        k();
    }

    public void i() {
    }

    public void j() {
    }

    public void k() {
    }

    @Override // n30
    public long g(long j) {
        return j;
    }
}
