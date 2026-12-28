// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class cf3 implements pq7 {
    public static final String b = sw4.a;
    public final vv5 a;

    public cf3(vv5 vv5Var) {
        this.a = vv5Var;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.a.close();
    }

    @Override // pq7
    public final void g(hm7 hm7Var) {
        this.a.g(hm7Var);
    }

    @Override // pq7
    public final void h(int i, ByteBuffer byteBuffer, p21 p21Var) {
        this.a.h(i, byteBuffer, p21Var);
    }

    @Override // pq7
    public final int k(dt4 dt4Var) {
        return this.a.k(dt4Var);
    }
}
