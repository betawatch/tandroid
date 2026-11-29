// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class eb1 extends vh0 {
    public final ab3 K;
    public final n08 L;
    public r74 M;
    public long N;

    public eb1() {
        super(6);
        this.K = new ab3(1, 0);
        this.L = new n08();
    }

    @Override // vh0
    public final void B(long j, long j2) {
        float[] fArr;
        while (!m() && this.N < 100000 + j) {
            ab3 ab3Var = this.K;
            ab3Var.clear();
            pk4 pk4Var = this.c;
            pk4Var.h();
            if (A(pk4Var, ab3Var, 0) != -4 || ab3Var.isEndOfStream()) {
                return;
            }
            long j3 = ab3Var.e;
            this.N = j3;
            boolean z = j3 < this.x;
            if (this.M != null && !z) {
                ab3Var.d();
                ByteBuffer byteBuffer = ab3Var.c;
                String str = ifc.a;
                if (byteBuffer.remaining() != 16) {
                    fArr = null;
                } else {
                    byte[] array = byteBuffer.array();
                    int limit = byteBuffer.limit();
                    n08 n08Var = this.L;
                    n08Var.L(limit, array);
                    n08Var.N(byteBuffer.arrayOffset() + 4);
                    float[] fArr2 = new float[3];
                    for (int i = 0; i < 3; i++) {
                        fArr2[i] = Float.intBitsToFloat(n08Var.o());
                    }
                    fArr = fArr2;
                }
                if (fArr != null) {
                    this.M.a();
                }
            }
        }
    }

    @Override // vh0, wi8
    public final void d(int i, Object obj) {
        if (i == 8) {
            this.M = (r74) obj;
        }
    }

    @Override // vh0
    public final void q() {
        r74 r74Var = this.M;
        if (r74Var != null) {
            r74Var.c();
        }
    }

    @Override // vh0
    public final void s(long j, boolean z, boolean z2) {
        this.N = Long.MIN_VALUE;
        r74 r74Var = this.M;
        if (r74Var != null) {
            r74Var.c();
        }
    }
}
