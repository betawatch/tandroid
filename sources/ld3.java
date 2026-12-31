// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ld3 implements pn7 {
    public static final String b = du4.a;
    public final ns5 a;

    public ld3(ns5 ns5Var) {
        this.a = ns5Var;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.a.close();
    }

    @Override // pn7
    public final void g(gj7 gj7Var) {
        this.a.g(gj7Var);
    }

    @Override // pn7
    public final void h(int i, ByteBuffer byteBuffer, e21 e21Var) {
        this.a.h(i, byteBuffer, e21Var);
    }

    @Override // pn7
    public final int k(qq4 qq4Var) {
        return this.a.k(qq4Var);
    }
}
