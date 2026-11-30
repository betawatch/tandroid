// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class ea1 extends vg0 {
    public final ba3 K;
    public final b08 L;
    public x64 M;
    public long N;

    public ea1() {
        super(6);
        this.K = new ba3(1, 0);
        this.L = new b08();
    }

    @Override // vg0
    public final void B(long j, long j2) {
        float[] fArr;
        while (!m() && this.N < 100000 + j) {
            ba3 ba3Var = this.K;
            ba3Var.clear();
            vn4 vn4Var = this.c;
            vn4Var.t();
            if (A(vn4Var, ba3Var, 0) != -4 || ba3Var.isEndOfStream()) {
                return;
            }
            long j3 = ba3Var.e;
            this.N = j3;
            boolean z = j3 < this.x;
            if (this.M != null && !z) {
                ba3Var.d();
                ByteBuffer byteBuffer = ba3Var.c;
                String str = xec.a;
                if (byteBuffer.remaining() != 16) {
                    fArr = null;
                } else {
                    byte[] array = byteBuffer.array();
                    int limit = byteBuffer.limit();
                    b08 b08Var = this.L;
                    b08Var.L(limit, array);
                    b08Var.N(byteBuffer.arrayOffset() + 4);
                    float[] fArr2 = new float[3];
                    for (int i = 0; i < 3; i++) {
                        fArr2[i] = Float.intBitsToFloat(b08Var.o());
                    }
                    fArr = fArr2;
                }
                if (fArr != null) {
                    this.M.a();
                }
            }
        }
    }

    @Override // vg0, ni8
    public final void d(int i, Object obj) {
        if (i == 8) {
            this.M = (x64) obj;
        }
    }

    @Override // vg0
    public final void q() {
        x64 x64Var = this.M;
        if (x64Var != null) {
            x64Var.c();
        }
    }

    @Override // vg0
    public final void s(long j, boolean z, boolean z2) {
        this.N = Long.MIN_VALUE;
        x64 x64Var = this.M;
        if (x64Var != null) {
            x64Var.c();
        }
    }
}
