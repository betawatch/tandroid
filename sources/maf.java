// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class maf {
    public final nm7 a(pm7 pm7Var) {
        ByteBuffer byteBuffer = pm7Var.c;
        byteBuffer.getClass();
        o7f.f(byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0);
        return b(pm7Var, byteBuffer);
    }

    public abstract nm7 b(pm7 pm7Var, ByteBuffer byteBuffer);
}
