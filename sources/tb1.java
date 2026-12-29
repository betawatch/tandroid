// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class tb1 extends ui0 {
    public final xb3 N;
    public final r88 O;
    public aa4 P;
    public long Q;

    public tb1() {
        super(6);
        this.N = new xb3(1, 0);
        this.O = new r88();
    }

    @Override // ui0
    public final void B(long j, long j2) {
        float[] fArr;
        while (!k() && this.Q < 100000 + j) {
            xb3 xb3Var = this.N;
            xb3Var.clear();
            ey3 ey3Var = this.c;
            ey3Var.b();
            if (A(ey3Var, xb3Var, 0) != -4 || xb3Var.isEndOfStream()) {
                return;
            }
            long j3 = xb3Var.e;
            this.Q = j3;
            boolean z = j3 < this.x;
            if (this.P != null && !z) {
                xb3Var.c();
                ByteBuffer byteBuffer = xb3Var.c;
                String str = lbf.a;
                if (byteBuffer.remaining() != 16) {
                    fArr = null;
                } else {
                    byte[] array = byteBuffer.array();
                    int limit = byteBuffer.limit();
                    r88 r88Var = this.O;
                    r88Var.L(limit, array);
                    r88Var.N(byteBuffer.arrayOffset() + 4);
                    float[] fArr2 = new float[3];
                    for (int i = 0; i < 3; i++) {
                        fArr2[i] = Float.intBitsToFloat(r88Var.o());
                    }
                    fArr = fArr2;
                }
                if (fArr != null) {
                    this.P.b();
                }
            }
        }
    }

    @Override // ui0
    public final int G(et4 et4Var) {
        return "application/x-camera-motion".equals(et4Var.t) ? y69.b(4, 0, 0, 0) : y69.b(0, 0, 0, 0);
    }

    @Override // ui0, pq8
    public final void d(int i, Object obj) {
        if (i == 8) {
            this.P = (aa4) obj;
        }
    }

    @Override // ui0
    public final String i() {
        return "CameraMotionRenderer";
    }

    @Override // ui0
    public final void p() {
        aa4 aa4Var = this.P;
        if (aa4Var != null) {
            aa4Var.c();
        }
    }

    @Override // ui0
    public final void r(long j, boolean z, boolean z2) {
        this.Q = Long.MIN_VALUE;
        aa4 aa4Var = this.P;
        if (aa4Var != null) {
            aa4Var.c();
        }
    }
}
