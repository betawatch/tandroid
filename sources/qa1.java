// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class qa1 extends fh0 {
    public final ya3 K;
    public final m28 L;
    public v74 M;
    public long N;

    public qa1() {
        super(6);
        this.K = new ya3(1, 0);
        this.L = new m28();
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
                String str = jhc.a;
                if (byteBuffer.remaining() != 16) {
                    fArr = null;
                } else {
                    byte[] array = byteBuffer.array();
                    int limit = byteBuffer.limit();
                    m28 m28Var = this.L;
                    m28Var.L(limit, array);
                    m28Var.N(byteBuffer.arrayOffset() + 4);
                    float[] fArr2 = new float[3];
                    for (int i = 0; i < 3; i++) {
                        fArr2[i] = Float.intBitsToFloat(m28Var.o());
                    }
                    fArr = fArr2;
                }
                if (fArr != null) {
                    this.M.a();
                }
            }
        }
    }

    @Override // fh0, zk8
    public final void d(int i, Object obj) {
        if (i == 8) {
            this.M = (v74) obj;
        }
    }

    @Override // fh0
    public final void q() {
        v74 v74Var = this.M;
        if (v74Var != null) {
            v74Var.c();
        }
    }

    @Override // fh0
    public final void s(long j, boolean z, boolean z2) {
        this.N = Long.MIN_VALUE;
        v74 v74Var = this.M;
        if (v74Var != null) {
            v74Var.c();
        }
    }
}
