// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class pxh {
    public final jm7 a(lm7 lm7Var) {
        ByteBuffer byteBuffer = lm7Var.c;
        byteBuffer.getClass();
        evh.f(byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0);
        return b(lm7Var, byteBuffer);
    }

    public abstract jm7 b(lm7 lm7Var, ByteBuffer byteBuffer);
}
