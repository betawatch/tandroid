// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class hc3 implements al7 {
    public static final String b = js4.a;
    public final pq5 a;

    public hc3(pq5 pq5Var) {
        this.a = pq5Var;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.a.close();
    }

    @Override // al7
    public final void g(rg7 rg7Var) {
        this.a.g(rg7Var);
    }

    @Override // al7
    public final void h(int i, ByteBuffer byteBuffer, z11 z11Var) {
        this.a.h(i, byteBuffer, z11Var);
    }

    @Override // al7
    public final int k(wo4 wo4Var) {
        return this.a.k(wo4Var);
    }
}
