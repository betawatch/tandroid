// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class b7h {
    public final mt7 a(ot7 ot7Var) {
        ByteBuffer byteBuffer = ot7Var.c;
        byteBuffer.getClass();
        i4h.f(byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0);
        return b(ot7Var, byteBuffer);
    }

    public abstract mt7 b(ot7 ot7Var, ByteBuffer byteBuffer);
}
