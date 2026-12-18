// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class hc1 extends qi0 {
    public final xd3 N;
    public final jd8 O;
    public qc4 P;
    public long Q;

    public hc1() {
        super(6);
        this.N = new xd3(1, 0);
        this.O = new jd8();
    }

    @Override // qi0
    public final void B(long j, long j2) {
        float[] fArr;
        while (!k() && this.Q < 100000 + j) {
            xd3 xd3Var = this.N;
            xd3Var.clear();
            bb4 bb4Var = this.c;
            bb4Var.b();
            if (A(bb4Var, xd3Var, 0) != -4 || xd3Var.isEndOfStream()) {
                return;
            }
            long j3 = xd3Var.e;
            this.Q = j3;
            boolean z = j3 < this.x;
            if (this.P != null && !z) {
                xd3Var.e();
                ByteBuffer byteBuffer = xd3Var.c;
                String str = ovc.a;
                if (byteBuffer.remaining() != 16) {
                    fArr = null;
                } else {
                    byte[] array = byteBuffer.array();
                    int limit = byteBuffer.limit();
                    jd8 jd8Var = this.O;
                    jd8Var.L(limit, array);
                    jd8Var.N(byteBuffer.arrayOffset() + 4);
                    float[] fArr2 = new float[3];
                    for (int i = 0; i < 3; i++) {
                        fArr2[i] = Float.intBitsToFloat(jd8Var.o());
                    }
                    fArr = fArr2;
                }
                if (fArr != null) {
                    this.P.b();
                }
            }
        }
    }

    @Override // qi0
    public final int G(ew4 ew4Var) {
        return "application/x-camera-motion".equals(ew4Var.t) ? le9.c(4, 0, 0, 0) : le9.c(0, 0, 0, 0);
    }

    @Override // qi0, zv8
    public final void d(int i, Object obj) {
        if (i == 8) {
            this.P = (qc4) obj;
        }
    }

    @Override // qi0
    public final String i() {
        return "CameraMotionRenderer";
    }

    @Override // qi0
    public final void o() {
        qc4 qc4Var = this.P;
        if (qc4Var != null) {
            qc4Var.c();
        }
    }

    @Override // qi0
    public final void s(long j, boolean z, boolean z2) {
        this.Q = Long.MIN_VALUE;
        qc4 qc4Var = this.P;
        if (qc4Var != null) {
            qc4Var.c();
        }
    }
}
