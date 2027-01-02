// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class s93 {
    public long a;
    public final g40 b;
    public final ej1 c;
    public final /* synthetic */ t93 d;

    public s93(t93 t93Var, g40 g40Var, ej1 ej1Var, long j) {
        this.d = t93Var;
        this.b = g40Var;
        this.a = j;
        this.c = ej1Var;
    }

    public final void a(long j, ByteBuffer byteBuffer) {
        d7i.f(j >= this.a);
        byteBuffer.position((((int) (j - this.a)) * this.b.d) + byteBuffer.position());
        this.a = j;
    }
}
