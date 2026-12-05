// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class l7f {
    public final lk7 a(nk7 nk7Var) {
        ByteBuffer byteBuffer = nk7Var.c;
        byteBuffer.getClass();
        q4f.f(byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0);
        return b(nk7Var, byteBuffer);
    }

    public abstract lk7 b(nk7 nk7Var, ByteBuffer byteBuffer);
}
