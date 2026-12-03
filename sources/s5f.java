// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public abstract class s5f {
    public final ak7 a(ck7 ck7Var) {
        ByteBuffer byteBuffer = ck7Var.c;
        byteBuffer.getClass();
        v2f.f(byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0);
        return b(ck7Var, byteBuffer);
    }

    public abstract ak7 b(ck7 ck7Var, ByteBuffer byteBuffer);
}
