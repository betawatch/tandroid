// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class nb1 extends di0 {
    public final bc3 K;
    public final z58 L;
    public x84 M;
    public long N;

    public nb1() {
        super(6);
        this.K = new bc3(1, 0);
        this.L = new z58();
    }

    @Override // di0
    public final void B(long j, long j2) {
        float[] fArr;
        while (!m() && this.N < 100000 + j) {
            bc3 bc3Var = this.K;
            bc3Var.clear();
            dq4 dq4Var = this.c;
            dq4Var.b();
            if (A(dq4Var, bc3Var, 0) != -4 || bc3Var.isEndOfStream()) {
                return;
            }
            long j3 = bc3Var.e;
            this.N = j3;
            boolean z = j3 < this.x;
            if (this.M != null && !z) {
                bc3Var.c();
                ByteBuffer byteBuffer = bc3Var.c;
                String str = wkc.a;
                if (byteBuffer.remaining() != 16) {
                    fArr = null;
                } else {
                    byte[] array = byteBuffer.array();
                    int limit = byteBuffer.limit();
                    z58 z58Var = this.L;
                    z58Var.L(limit, array);
                    z58Var.N(byteBuffer.arrayOffset() + 4);
                    float[] fArr2 = new float[3];
                    for (int i = 0; i < 3; i++) {
                        fArr2[i] = Float.intBitsToFloat(z58Var.o());
                    }
                    fArr = fArr2;
                }
                if (fArr != null) {
                    this.M.a();
                }
            }
        }
    }

    @Override // di0, mo8
    public final void d(int i, Object obj) {
        if (i == 8) {
            this.M = (x84) obj;
        }
    }

    @Override // di0
    public final void q() {
        x84 x84Var = this.M;
        if (x84Var != null) {
            x84Var.c();
        }
    }

    @Override // di0
    public final void s(long j, boolean z, boolean z2) {
        this.N = Long.MIN_VALUE;
        x84 x84Var = this.M;
        if (x84Var != null) {
            x84Var.c();
        }
    }
}
