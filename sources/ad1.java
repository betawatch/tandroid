// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ad1 extends nj0 {
    public final te3 N;
    public final te8 O;
    public od4 P;
    public long Q;

    public ad1() {
        super(6);
        this.N = new te3(1, 0);
        this.O = new te8();
    }

    @Override // nj0
    public final void B(long j, long j2) {
        float[] fArr;
        while (!j() && this.Q < 100000 + j) {
            te3 te3Var = this.N;
            te3Var.clear();
            ti4 ti4Var = this.c;
            ti4Var.k();
            if (A(ti4Var, te3Var, 0) != -4 || te3Var.isEndOfStream()) {
                return;
            }
            long j3 = te3Var.e;
            this.Q = j3;
            boolean z = j3 < this.x;
            if (this.P != null && !z) {
                te3Var.c();
                ByteBuffer byteBuffer = te3Var.c;
                String str = ghe.a;
                if (byteBuffer.remaining() != 16) {
                    fArr = null;
                } else {
                    byte[] array = byteBuffer.array();
                    int limit = byteBuffer.limit();
                    te8 te8Var = this.O;
                    te8Var.L(limit, array);
                    te8Var.N(byteBuffer.arrayOffset() + 4);
                    float[] fArr2 = new float[3];
                    for (int i = 0; i < 3; i++) {
                        fArr2[i] = Float.intBitsToFloat(te8Var.o());
                    }
                    fArr = fArr2;
                }
                if (fArr != null) {
                    this.P.b();
                }
            }
        }
    }

    @Override // nj0
    public final int G(cx4 cx4Var) {
        return "application/x-camera-motion".equals(cx4Var.t) ? de9.b(4, 0, 0, 0) : de9.b(0, 0, 0, 0);
    }

    @Override // nj0, hx8
    public final void d(int i, Object obj) {
        if (i == 8) {
            this.P = (od4) obj;
        }
    }

    @Override // nj0
    public final String i() {
        return "CameraMotionRenderer";
    }

    @Override // nj0
    public final void p() {
        od4 od4Var = this.P;
        if (od4Var != null) {
            od4Var.c();
        }
    }

    @Override // nj0
    public final void s(long j, boolean z, boolean z2) {
        this.Q = Long.MIN_VALUE;
        od4 od4Var = this.P;
        if (od4Var != null) {
            od4Var.c();
        }
    }
}
