// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class lc3 {
    public long a;
    public final m40 b;
    public final bk1 c;
    public final /* synthetic */ mc3 d;

    public lc3(mc3 mc3Var, m40 m40Var, bk1 bk1Var, long j) {
        this.d = mc3Var;
        this.b = m40Var;
        this.a = j;
        this.c = bk1Var;
    }

    public final void a(long j, ByteBuffer byteBuffer) {
        evh.f(j >= this.a);
        byteBuffer.position((((int) (j - this.a)) * this.b.d) + byteBuffer.position());
        this.a = j;
    }
}
