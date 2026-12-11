// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class c8f {
    public final kl7 a(ml7 ml7Var) {
        ByteBuffer byteBuffer = ml7Var.c;
        byteBuffer.getClass();
        g5f.f(byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0);
        return b(ml7Var, byteBuffer);
    }

    public abstract kl7 b(ml7 ml7Var, ByteBuffer byteBuffer);
}
