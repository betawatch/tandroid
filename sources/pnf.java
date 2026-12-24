// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class pnf {
    public final qt7 a(st7 st7Var) {
        ByteBuffer byteBuffer = st7Var.c;
        byteBuffer.getClass();
        alf.f(byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0);
        return b(st7Var, byteBuffer);
    }

    public abstract qt7 b(st7 st7Var, ByteBuffer byteBuffer);
}
