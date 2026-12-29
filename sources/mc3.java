// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class mc3 {
    public long a;
    public final m40 b;
    public final ck1 c;
    public final /* synthetic */ nc3 d;

    public mc3(nc3 nc3Var, m40 m40Var, ck1 ck1Var, long j) {
        this.d = nc3Var;
        this.b = m40Var;
        this.a = j;
        this.c = ck1Var;
    }

    public final void a(long j, ByteBuffer byteBuffer) {
        wyh.f(j >= this.a);
        byteBuffer.position((((int) (j - this.a)) * this.b.d) + byteBuffer.position());
        this.a = j;
    }
}
