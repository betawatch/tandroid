// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class k9i {
    public final ij7 a(kj7 kj7Var) {
        ByteBuffer byteBuffer = kj7Var.c;
        byteBuffer.getClass();
        a7i.f(byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0);
        return b(kj7Var, byteBuffer);
    }

    public abstract ij7 b(kj7 kj7Var, ByteBuffer byteBuffer);
}
