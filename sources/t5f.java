// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
