// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public abstract class t5f {
    public final ak7 a(ck7 ck7Var) {
        ByteBuffer byteBuffer = ck7Var.c;
        byteBuffer.getClass();
        w2f.f(byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0);
        return b(ck7Var, byteBuffer);
    }

    public abstract ak7 b(ck7 ck7Var, ByteBuffer byteBuffer);
}
