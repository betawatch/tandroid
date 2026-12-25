// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class hmf {
    public final ct7 a(et7 et7Var) {
        ByteBuffer byteBuffer = et7Var.c;
        byteBuffer.getClass();
        tjf.f(byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0);
        return b(et7Var, byteBuffer);
    }

    public abstract ct7 b(et7 et7Var, ByteBuffer byteBuffer);
}
