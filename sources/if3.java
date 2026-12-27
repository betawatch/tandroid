// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class if3 {
    public long a;
    public final b50 b;
    public final ml1 c;
    public final /* synthetic */ jf3 d;

    public if3(jf3 jf3Var, b50 b50Var, ml1 ml1Var, long j) {
        this.d = jf3Var;
        this.b = b50Var;
        this.a = j;
        this.c = ml1Var;
    }

    public final void a(long j, ByteBuffer byteBuffer) {
        i4h.f(j >= this.a);
        byteBuffer.position((((int) (j - this.a)) * this.b.d) + byteBuffer.position());
        this.a = j;
    }
}
