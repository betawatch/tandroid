// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class me3 {
    public long a;
    public final c40 b;
    public final tk1 c;
    public final /* synthetic */ ne3 d;

    public me3(ne3 ne3Var, c40 c40Var, tk1 tk1Var, long j) {
        this.d = ne3Var;
        this.b = c40Var;
        this.a = j;
        this.c = tk1Var;
    }

    public final void a(long j, ByteBuffer byteBuffer) {
        nif.f(j >= this.a);
        byteBuffer.position((((int) (j - this.a)) * this.b.d) + byteBuffer.position());
        this.a = j;
    }
}
