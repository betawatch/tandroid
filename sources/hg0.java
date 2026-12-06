// default package

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class hg0 implements s30 {
    public o30 b;
    public o30 c;
    public o30 d;
    public o30 e;
    public ByteBuffer f;
    public ByteBuffer g;
    public boolean h;

    public hg0() {
        ByteBuffer byteBuffer = s30.a;
        this.f = byteBuffer;
        this.g = byteBuffer;
        o30 o30Var = o30.e;
        this.d = o30Var;
        this.e = o30Var;
        this.b = o30Var;
        this.c = o30Var;
    }

    @Override // s30
    public boolean a() {
        return this.h && this.g == s30.a;
    }

    @Override // s30
    public ByteBuffer b() {
        ByteBuffer byteBuffer = this.g;
        this.g = s30.a;
        return byteBuffer;
    }

    @Override // s30
    public final void c(q30 q30Var) {
        this.g = s30.a;
        this.h = false;
        this.b = this.d;
        this.c = this.e;
        i();
    }

    @Override // s30
    public final o30 e(o30 o30Var) {
        this.d = o30Var;
        this.e = h(o30Var);
        return isActive() ? this.e : o30.e;
    }

    @Override // s30
    public final void f() {
        this.h = true;
        j();
    }

    public o30 h(o30 o30Var) {
        if (o30Var.c == 2) {
            return o30Var.a == -1 ? o30.e : o30Var;
        }
        throw new r30(o30Var);
    }

    @Override // s30
    public boolean isActive() {
        return this.e != o30.e;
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

    @Override // s30
    public final void reset() {
        ByteBuffer byteBuffer = s30.a;
        this.g = byteBuffer;
        this.h = false;
        this.f = byteBuffer;
        o30 o30Var = o30.e;
        this.d = o30Var;
        this.e = o30Var;
        this.b = o30Var;
        this.c = o30Var;
        k();
    }

    public void i() {
    }

    public void j() {
    }

    public void k() {
    }

    @Override // s30
    public long g(long j) {
        return j;
    }
}
