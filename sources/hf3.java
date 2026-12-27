// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class hf3 {
    public long a;
    public final b50 b;
    public final ll1 c;
    public final /* synthetic */ if3 d;

    public hf3(if3 if3Var, b50 b50Var, ll1 ll1Var, long j) {
        this.d = if3Var;
        this.b = b50Var;
        this.a = j;
        this.c = ll1Var;
    }

    public final void a(long j, ByteBuffer byteBuffer) {
        v2h.f(j >= this.a);
        byteBuffer.position((((int) (j - this.a)) * this.b.d) + byteBuffer.position());
        this.a = j;
    }
}
