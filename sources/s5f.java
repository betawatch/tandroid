// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public abstract class s5f {
    public final ak7 a(ck7 ck7Var) {
        ByteBuffer byteBuffer = ck7Var.c;
        byteBuffer.getClass();
        v2f.f(byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0);
        return b(ck7Var, byteBuffer);
    }

    public abstract ak7 b(ck7 ck7Var, ByteBuffer byteBuffer);
}
