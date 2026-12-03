// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class s5f {
    public final zj7 a(bk7 bk7Var) {
        ByteBuffer byteBuffer = bk7Var.c;
        byteBuffer.getClass();
        v2f.f(byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0);
        return b(bk7Var, byteBuffer);
    }

    public abstract zj7 b(bk7 bk7Var, ByteBuffer byteBuffer);
}
