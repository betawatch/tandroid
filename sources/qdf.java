// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class qdf {
    public final pn7 a(rn7 rn7Var) {
        ByteBuffer byteBuffer = rn7Var.c;
        byteBuffer.getClass();
        uaf.f(byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0);
        return b(rn7Var, byteBuffer);
    }

    public abstract pn7 b(rn7 rn7Var, ByteBuffer byteBuffer);
}
