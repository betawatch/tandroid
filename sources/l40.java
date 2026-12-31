// default package

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public interface l40 {
    public static final ByteBuffer a = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());

    boolean d();

    ByteBuffer e();

    void f(j40 j40Var);

    void g(ByteBuffer byteBuffer);

    h40 h(h40 h40Var);

    void i();

    boolean isActive();

    long j(long j);

    void reset();
}
