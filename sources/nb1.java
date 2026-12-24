// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class nb1 extends ei0 {
    public final ic3 K;
    public final m88 L;
    public k94 M;
    public long N;

    public nb1() {
        super(6);
        this.K = new ic3(1, 0);
        this.L = new m88();
    }

    @Override // ei0
    public final void B(long j, long j2) {
        float[] fArr;
        while (!m() && this.N < 100000 + j) {
            ic3 ic3Var = this.K;
            ic3Var.clear();
            fn4 fn4Var = this.c;
            fn4Var.k();
            if (A(fn4Var, ic3Var, 0) != -4 || ic3Var.isEndOfStream()) {
                return;
            }
            long j3 = ic3Var.e;
            this.N = j3;
            boolean z = j3 < this.x;
            if (this.M != null && !z) {
                ic3Var.d();
                ByteBuffer byteBuffer = ic3Var.c;
                String str = spc.a;
                if (byteBuffer.remaining() != 16) {
                    fArr = null;
                } else {
                    byte[] array = byteBuffer.array();
                    int limit = byteBuffer.limit();
                    m88 m88Var = this.L;
                    m88Var.L(limit, array);
                    m88Var.N(byteBuffer.arrayOffset() + 4);
                    float[] fArr2 = new float[3];
                    for (int i = 0; i < 3; i++) {
                        fArr2[i] = Float.intBitsToFloat(m88Var.o());
                    }
                    fArr = fArr2;
                }
                if (fArr != null) {
                    this.M.a();
                }
            }
        }
    }

    @Override // ei0, yq8
    public final void d(int i, Object obj) {
        if (i == 8) {
            this.M = (k94) obj;
        }
    }

    @Override // ei0
    public final void q() {
        k94 k94Var = this.M;
        if (k94Var != null) {
            k94Var.c();
        }
    }

    @Override // ei0
    public final void s(long j, boolean z, boolean z2) {
        this.N = Long.MIN_VALUE;
        k94 k94Var = this.M;
        if (k94Var != null) {
            k94Var.c();
        }
    }
}
