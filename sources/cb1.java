// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class cb1 extends sh0 {
    public final rb3 K;
    public final d38 L;
    public p84 M;
    public long N;

    public cb1() {
        super(6);
        this.K = new rb3(1, 0);
        this.L = new d38();
    }

    @Override // sh0
    public final void B(long j, long j2) {
        float[] fArr;
        while (!m() && this.N < 100000 + j) {
            rb3 rb3Var = this.K;
            rb3Var.clear();
            em4 em4Var = this.c;
            em4Var.i();
            if (A(em4Var, rb3Var, 0) != -4 || rb3Var.isEndOfStream()) {
                return;
            }
            long j3 = rb3Var.e;
            this.N = j3;
            boolean z = j3 < this.x;
            if (this.M != null && !z) {
                rb3Var.e();
                ByteBuffer byteBuffer = rb3Var.c;
                String str = hic.a;
                if (byteBuffer.remaining() != 16) {
                    fArr = null;
                } else {
                    byte[] array = byteBuffer.array();
                    int limit = byteBuffer.limit();
                    d38 d38Var = this.L;
                    d38Var.L(limit, array);
                    d38Var.N(byteBuffer.arrayOffset() + 4);
                    float[] fArr2 = new float[3];
                    for (int i = 0; i < 3; i++) {
                        fArr2[i] = Float.intBitsToFloat(d38Var.o());
                    }
                    fArr = fArr2;
                }
                if (fArr != null) {
                    this.M.a();
                }
            }
        }
    }

    @Override // sh0, rl8
    public final void d(int i, Object obj) {
        if (i == 8) {
            this.M = (p84) obj;
        }
    }

    @Override // sh0
    public final void q() {
        p84 p84Var = this.M;
        if (p84Var != null) {
            p84Var.c();
        }
    }

    @Override // sh0
    public final void s(long j, boolean z, boolean z2) {
        this.N = Long.MIN_VALUE;
        p84 p84Var = this.M;
        if (p84Var != null) {
            p84Var.c();
        }
    }
}
