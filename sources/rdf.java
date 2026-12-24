// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class rdf {
    public final pn7 a(rn7 rn7Var) {
        ByteBuffer byteBuffer = rn7Var.c;
        byteBuffer.getClass();
        vaf.f(byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0);
        return b(rn7Var, byteBuffer);
    }

    public abstract pn7 b(rn7 rn7Var, ByteBuffer byteBuffer);
}
