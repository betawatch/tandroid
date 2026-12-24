// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class qf3 {
    public long a;
    public final d50 b;
    public final sl1 c;
    public final /* synthetic */ rf3 d;

    public qf3(rf3 rf3Var, d50 d50Var, sl1 sl1Var, long j) {
        this.d = rf3Var;
        this.b = d50Var;
        this.a = j;
        this.c = sl1Var;
    }

    public final void a(long j, ByteBuffer byteBuffer) {
        alf.f(j >= this.a);
        byteBuffer.position((((int) (j - this.a)) * this.b.d) + byteBuffer.position());
        this.a = j;
    }
}
