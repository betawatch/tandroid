// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class qb1 extends ei0 {
    public final nc3 K;
    public final s68 L;
    public m94 M;
    public long N;

    public qb1() {
        super(6);
        this.K = new nc3(1, 0);
        this.L = new s68();
    }

    @Override // ei0
    public final void B(long j, long j2) {
        float[] fArr;
        while (!m() && this.N < 100000 + j) {
            nc3 nc3Var = this.K;
            nc3Var.clear();
            qq4 qq4Var = this.c;
            qq4Var.h();
            if (A(qq4Var, nc3Var, 0) != -4 || nc3Var.isEndOfStream()) {
                return;
            }
            long j3 = nc3Var.e;
            this.N = j3;
            boolean z = j3 < this.x;
            if (this.M != null && !z) {
                nc3Var.e();
                ByteBuffer byteBuffer = nc3Var.c;
                String str = nmc.a;
                if (byteBuffer.remaining() != 16) {
                    fArr = null;
                } else {
                    byte[] array = byteBuffer.array();
                    int limit = byteBuffer.limit();
                    s68 s68Var = this.L;
                    s68Var.L(limit, array);
                    s68Var.N(byteBuffer.arrayOffset() + 4);
                    float[] fArr2 = new float[3];
                    for (int i = 0; i < 3; i++) {
                        fArr2[i] = Float.intBitsToFloat(s68Var.o());
                    }
                    fArr = fArr2;
                }
                if (fArr != null) {
                    this.M.a();
                }
            }
        }
    }

    @Override // ei0, fp8
    public final void d(int i, Object obj) {
        if (i == 8) {
            this.M = (m94) obj;
        }
    }

    @Override // ei0
    public final void q() {
        m94 m94Var = this.M;
        if (m94Var != null) {
            m94Var.c();
        }
    }

    @Override // ei0
    public final void s(long j, boolean z, boolean z2) {
        this.N = Long.MIN_VALUE;
        m94 m94Var = this.M;
        if (m94Var != null) {
            m94Var.c();
        }
    }
}
