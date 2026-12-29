// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class h1i {
    public final on7 a(qn7 qn7Var) {
        ByteBuffer byteBuffer = qn7Var.c;
        byteBuffer.getClass();
        wyh.f(byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0);
        return b(qn7Var, byteBuffer);
    }

    public abstract on7 b(qn7 qn7Var, ByteBuffer byteBuffer);
}
