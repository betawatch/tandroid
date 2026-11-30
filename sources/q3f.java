// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class q3f {
    public final fi7 a(hi7 hi7Var) {
        ByteBuffer byteBuffer = hi7Var.c;
        byteBuffer.getClass();
        u0f.f(byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0);
        return b(hi7Var, byteBuffer);
    }

    public abstract fi7 b(hi7 hi7Var, ByteBuffer byteBuffer);
}
