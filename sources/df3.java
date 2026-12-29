// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class df3 implements ur7 {
    public static final String b = tw4.a;
    public final xv5 a;

    public df3(xv5 xv5Var) {
        this.a = xv5Var;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.a.close();
    }

    @Override // ur7
    public final void g(mn7 mn7Var) {
        this.a.g(mn7Var);
    }

    @Override // ur7
    public final void h(int i, ByteBuffer byteBuffer, q21 q21Var) {
        this.a.h(i, byteBuffer, q21Var);
    }

    @Override // ur7
    public final int k(et4 et4Var) {
        return this.a.k(et4Var);
    }
}
