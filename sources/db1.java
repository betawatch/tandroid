// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class db1 extends th0 {
    public final rb3 K;
    public final l48 L;
    public p84 M;
    public long N;

    public db1() {
        super(6);
        this.K = new rb3(1, 0);
        this.L = new l48();
    }

    @Override // th0
    public final void B(long j, long j2) {
        float[] fArr;
        while (!m() && this.N < 100000 + j) {
            rb3 rb3Var = this.K;
            rb3Var.clear();
            nm4 nm4Var = this.c;
            nm4Var.i();
            if (A(nm4Var, rb3Var, 0) != -4 || rb3Var.isEndOfStream()) {
                return;
            }
            long j3 = rb3Var.e;
            this.N = j3;
            boolean z = j3 < this.x;
            if (this.M != null && !z) {
                rb3Var.c();
                ByteBuffer byteBuffer = rb3Var.c;
                String str = wjc.a;
                if (byteBuffer.remaining() != 16) {
                    fArr = null;
                } else {
                    byte[] array = byteBuffer.array();
                    int limit = byteBuffer.limit();
                    l48 l48Var = this.L;
                    l48Var.L(limit, array);
                    l48Var.N(byteBuffer.arrayOffset() + 4);
                    float[] fArr2 = new float[3];
                    for (int i = 0; i < 3; i++) {
                        fArr2[i] = Float.intBitsToFloat(l48Var.o());
                    }
                    fArr = fArr2;
                }
                if (fArr != null) {
                    this.M.a();
                }
            }
        }
    }

    @Override // th0, ym8
    public final void d(int i, Object obj) {
        if (i == 8) {
            this.M = (p84) obj;
        }
    }

    @Override // th0
    public final void q() {
        p84 p84Var = this.M;
        if (p84Var != null) {
            p84Var.c();
        }
    }

    @Override // th0
    public final void s(long j, boolean z, boolean z2) {
        this.N = Long.MIN_VALUE;
        p84 p84Var = this.M;
        if (p84Var != null) {
            p84Var.c();
        }
    }
}
