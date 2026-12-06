// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ib1 extends yh0 {
    public final wb3 K;
    public final r48 L;
    public t84 M;
    public long N;

    public ib1() {
        super(6);
        this.K = new wb3(1, 0);
        this.L = new r48();
    }

    @Override // yh0
    public final void B(long j, long j2) {
        float[] fArr;
        while (!m() && this.N < 100000 + j) {
            wb3 wb3Var = this.K;
            wb3Var.clear();
            xp4 xp4Var = this.c;
            xp4Var.b();
            if (A(xp4Var, wb3Var, 0) != -4 || wb3Var.isEndOfStream()) {
                return;
            }
            long j3 = wb3Var.e;
            this.N = j3;
            boolean z = j3 < this.x;
            if (this.M != null && !z) {
                wb3Var.e();
                ByteBuffer byteBuffer = wb3Var.c;
                String str = dkc.a;
                if (byteBuffer.remaining() != 16) {
                    fArr = null;
                } else {
                    byte[] array = byteBuffer.array();
                    int limit = byteBuffer.limit();
                    r48 r48Var = this.L;
                    r48Var.L(limit, array);
                    r48Var.N(byteBuffer.arrayOffset() + 4);
                    float[] fArr2 = new float[3];
                    for (int i = 0; i < 3; i++) {
                        fArr2[i] = Float.intBitsToFloat(r48Var.o());
                    }
                    fArr = fArr2;
                }
                if (fArr != null) {
                    this.M.a();
                }
            }
        }
    }

    @Override // yh0, fn8
    public final void d(int i, Object obj) {
        if (i == 8) {
            this.M = (t84) obj;
        }
    }

    @Override // yh0
    public final void q() {
        t84 t84Var = this.M;
        if (t84Var != null) {
            t84Var.c();
        }
    }

    @Override // yh0
    public final void s(long j, boolean z, boolean z2) {
        this.N = Long.MIN_VALUE;
        t84 t84Var = this.M;
        if (t84Var != null) {
            t84Var.c();
        }
    }
}
