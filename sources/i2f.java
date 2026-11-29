// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class i2f {
    public final yh7 a(ai7 ai7Var) {
        ByteBuffer byteBuffer = ai7Var.c;
        byteBuffer.getClass();
        kze.f(byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0);
        return b(ai7Var, byteBuffer);
    }

    public abstract yh7 b(ai7 ai7Var, ByteBuffer byteBuffer);
}
