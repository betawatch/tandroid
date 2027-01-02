// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class abi {
    public final tg7 a(vg7 vg7Var) {
        ByteBuffer byteBuffer = vg7Var.c;
        byteBuffer.getClass();
        d7i.f(byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0);
        return b(vg7Var, byteBuffer);
    }

    public abstract tg7 b(vg7 vg7Var, ByteBuffer byteBuffer);
}
