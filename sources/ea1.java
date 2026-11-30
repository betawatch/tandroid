// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ea1 extends vg0 {
    public final ea3 K;
    public final i18 L;
    public z64 M;
    public long N;

    public ea1() {
        super(6);
        this.K = new ea3(1, 0);
        this.L = new i18();
    }

    @Override // vg0
    public final void B(long j, long j2) {
        float[] fArr;
        while (!m() && this.N < 100000 + j) {
            ea3 ea3Var = this.K;
            ea3Var.clear();
            ao4 ao4Var = this.c;
            ao4Var.s();
            if (A(ao4Var, ea3Var, 0) != -4 || ea3Var.isEndOfStream()) {
                return;
            }
            long j3 = ea3Var.e;
            this.N = j3;
            boolean z = j3 < this.x;
            if (this.M != null && !z) {
                ea3Var.d();
                ByteBuffer byteBuffer = ea3Var.c;
                String str = egc.a;
                if (byteBuffer.remaining() != 16) {
                    fArr = null;
                } else {
                    byte[] array = byteBuffer.array();
                    int limit = byteBuffer.limit();
                    i18 i18Var = this.L;
                    i18Var.L(limit, array);
                    i18Var.N(byteBuffer.arrayOffset() + 4);
                    float[] fArr2 = new float[3];
                    for (int i = 0; i < 3; i++) {
                        fArr2[i] = Float.intBitsToFloat(i18Var.o());
                    }
                    fArr = fArr2;
                }
                if (fArr != null) {
                    this.M.a();
                }
            }
        }
    }

    @Override // vg0, vj8
    public final void d(int i, Object obj) {
        if (i == 8) {
            this.M = (z64) obj;
        }
    }

    @Override // vg0
    public final void q() {
        z64 z64Var = this.M;
        if (z64Var != null) {
            z64Var.c();
        }
    }

    @Override // vg0
    public final void s(long j, boolean z, boolean z2) {
        this.N = Long.MIN_VALUE;
        z64 z64Var = this.M;
        if (z64Var != null) {
            z64Var.c();
        }
    }
}
