// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class qb1 extends ei0 {
    public final nc3 K;
    public final v68 L;
    public n94 M;
    public long N;

    public qb1() {
        super(6);
        this.K = new nc3(1, 0);
        this.L = new v68();
    }

    @Override // ei0
    public final void B(long j, long j2) {
        float[] fArr;
        while (!m() && this.N < 100000 + j) {
            nc3 nc3Var = this.K;
            nc3Var.clear();
            rq4 rq4Var = this.c;
            rq4Var.h();
            if (A(rq4Var, nc3Var, 0) != -4 || nc3Var.isEndOfStream()) {
                return;
            }
            long j3 = nc3Var.e;
            this.N = j3;
            boolean z = j3 < this.x;
            if (this.M != null && !z) {
                nc3Var.e();
                ByteBuffer byteBuffer = nc3Var.c;
                String str = smc.a;
                if (byteBuffer.remaining() != 16) {
                    fArr = null;
                } else {
                    byte[] array = byteBuffer.array();
                    int limit = byteBuffer.limit();
                    v68 v68Var = this.L;
                    v68Var.L(limit, array);
                    v68Var.N(byteBuffer.arrayOffset() + 4);
                    float[] fArr2 = new float[3];
                    for (int i = 0; i < 3; i++) {
                        fArr2[i] = Float.intBitsToFloat(v68Var.o());
                    }
                    fArr = fArr2;
                }
                if (fArr != null) {
                    this.M.a();
                }
            }
        }
    }

    @Override // ei0, ip8
    public final void d(int i, Object obj) {
        if (i == 8) {
            this.M = (n94) obj;
        }
    }

    @Override // ei0
    public final void q() {
        n94 n94Var = this.M;
        if (n94Var != null) {
            n94Var.c();
        }
    }

    @Override // ei0
    public final void s(long j, boolean z, boolean z2) {
        this.N = Long.MIN_VALUE;
        n94 n94Var = this.M;
        if (n94Var != null) {
            n94Var.c();
        }
    }
}
