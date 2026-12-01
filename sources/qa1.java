// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class qa1 extends fh0 {
    public final ya3 K;
    public final n28 L;
    public u74 M;
    public long N;

    public qa1() {
        super(6);
        this.K = new ya3(1, 0);
        this.L = new n28();
    }

    @Override // fh0
    public final void B(long j, long j2) {
        float[] fArr;
        while (!m() && this.N < 100000 + j) {
            ya3 ya3Var = this.K;
            ya3Var.clear();
            jl4 jl4Var = this.c;
            jl4Var.g();
            if (A(jl4Var, ya3Var, 0) != -4 || ya3Var.isEndOfStream()) {
                return;
            }
            long j3 = ya3Var.e;
            this.N = j3;
            boolean z = j3 < this.x;
            if (this.M != null && !z) {
                ya3Var.c();
                ByteBuffer byteBuffer = ya3Var.c;
                String str = mhc.a;
                if (byteBuffer.remaining() != 16) {
                    fArr = null;
                } else {
                    byte[] array = byteBuffer.array();
                    int limit = byteBuffer.limit();
                    n28 n28Var = this.L;
                    n28Var.L(limit, array);
                    n28Var.N(byteBuffer.arrayOffset() + 4);
                    float[] fArr2 = new float[3];
                    for (int i = 0; i < 3; i++) {
                        fArr2[i] = Float.intBitsToFloat(n28Var.o());
                    }
                    fArr = fArr2;
                }
                if (fArr != null) {
                    this.M.a();
                }
            }
        }
    }

    @Override // fh0, bl8
    public final void d(int i, Object obj) {
        if (i == 8) {
            this.M = (u74) obj;
        }
    }

    @Override // fh0
    public final void q() {
        u74 u74Var = this.M;
        if (u74Var != null) {
            u74Var.c();
        }
    }

    @Override // fh0
    public final void s(long j, boolean z, boolean z2) {
        this.N = Long.MIN_VALUE;
        u74 u74Var = this.M;
        if (u74Var != null) {
            u74Var.c();
        }
    }
}
