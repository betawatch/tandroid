// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class l8f {
    public final xl7 a(zl7 zl7Var) {
        ByteBuffer byteBuffer = zl7Var.c;
        byteBuffer.getClass();
        p5f.f(byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0);
        return b(zl7Var, byteBuffer);
    }

    public abstract xl7 b(zl7 zl7Var, ByteBuffer byteBuffer);
}
