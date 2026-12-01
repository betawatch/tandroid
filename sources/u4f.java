// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class u4f {
    public final gj7 a(ij7 ij7Var) {
        ByteBuffer byteBuffer = ij7Var.c;
        byteBuffer.getClass();
        x1f.f(byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0);
        return b(ij7Var, byteBuffer);
    }

    public abstract gj7 b(ij7 ij7Var, ByteBuffer byteBuffer);
}
