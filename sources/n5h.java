// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class n5h {
    public final ys7 a(at7 at7Var) {
        ByteBuffer byteBuffer = at7Var.c;
        byteBuffer.getClass();
        v2h.f(byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0);
        return b(at7Var, byteBuffer);
    }

    public abstract ys7 b(at7 at7Var, ByteBuffer byteBuffer);
}
