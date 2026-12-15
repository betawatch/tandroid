// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class iaf {
    public final km7 a(mm7 mm7Var) {
        ByteBuffer byteBuffer = mm7Var.c;
        byteBuffer.getClass();
        k7f.f(byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0);
        return b(mm7Var, byteBuffer);
    }

    public abstract km7 b(mm7 mm7Var, ByteBuffer byteBuffer);
}
