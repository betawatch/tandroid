// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class bh3 implements mw7 {
    public static final String b = tz4.a;
    public final m06 a;

    public bh3(m06 m06Var) {
        this.a = m06Var;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.a.close();
    }

    @Override // mw7
    public final void f(cs7 cs7Var) {
        this.a.f(cs7Var);
    }

    @Override // mw7
    public final void g(int i, ByteBuffer byteBuffer, x21 x21Var) {
        this.a.g(i, byteBuffer, x21Var);
    }

    @Override // mw7
    public final int j(ew4 ew4Var) {
        return this.a.j(ew4Var);
    }
}
