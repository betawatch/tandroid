// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class clf {
    public final es7 a(gs7 gs7Var) {
        ByteBuffer byteBuffer = gs7Var.c;
        byteBuffer.getClass();
        nif.f(byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0);
        return b(gs7Var, byteBuffer);
    }

    public abstract es7 b(gs7 gs7Var, ByteBuffer byteBuffer);
}
