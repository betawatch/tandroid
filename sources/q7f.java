// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class q7f {
    public final rk7 a(tk7 tk7Var) {
        ByteBuffer byteBuffer = tk7Var.c;
        byteBuffer.getClass();
        u4f.f(byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0);
        return b(tk7Var, byteBuffer);
    }

    public abstract rk7 b(tk7 tk7Var, ByteBuffer byteBuffer);
}
