// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class kaf {
    public final lm7 a(nm7 nm7Var) {
        ByteBuffer byteBuffer = nm7Var.c;
        byteBuffer.getClass();
        m7f.f(byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0);
        return b(nm7Var, byteBuffer);
    }

    public abstract lm7 b(nm7 nm7Var, ByteBuffer byteBuffer);
}
