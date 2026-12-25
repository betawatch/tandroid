// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class of3 {
    public long a;
    public final d50 b;
    public final ql1 c;
    public final /* synthetic */ pf3 d;

    public of3(pf3 pf3Var, d50 d50Var, ql1 ql1Var, long j) {
        this.d = pf3Var;
        this.b = d50Var;
        this.a = j;
        this.c = ql1Var;
    }

    public final void a(long j, ByteBuffer byteBuffer) {
        tjf.f(j >= this.a);
        byteBuffer.position((((int) (j - this.a)) * this.b.d) + byteBuffer.position());
        this.a = j;
    }
}
