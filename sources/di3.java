// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class di3 implements jx7 {
    public static final String b = w05.a;
    public final p16 a;

    public di3(p16 p16Var) {
        this.a = p16Var;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.a.close();
    }

    @Override // jx7
    public final void g(at7 at7Var) {
        this.a.g(at7Var);
    }

    @Override // jx7
    public final void h(int i, ByteBuffer byteBuffer, v31 v31Var) {
        this.a.h(i, byteBuffer, v31Var);
    }

    @Override // jx7
    public final int k(gx4 gx4Var) {
        return this.a.k(gx4Var);
    }
}
