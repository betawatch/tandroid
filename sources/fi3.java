// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class fi3 implements xx7 {
    public static final String b = y05.a;
    public final t16 a;

    public fi3(t16 t16Var) {
        this.a = t16Var;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.a.close();
    }

    @Override // xx7
    public final void g(ot7 ot7Var) {
        this.a.g(ot7Var);
    }

    @Override // xx7
    public final void h(int i, ByteBuffer byteBuffer, x31 x31Var) {
        this.a.h(i, byteBuffer, x31Var);
    }

    @Override // xx7
    public final int k(ix4 ix4Var) {
        return this.a.k(ix4Var);
    }
}
