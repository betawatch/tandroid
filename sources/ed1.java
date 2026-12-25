// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ed1 extends qj0 {
    public final ze3 N;
    public final yd8 O;
    public td4 P;
    public long Q;

    public ed1() {
        super(6);
        this.N = new ze3(1, 0);
        this.O = new yd8();
    }

    @Override // qj0
    public final void B(long j, long j2) {
        float[] fArr;
        while (!k() && this.Q < 100000 + j) {
            ze3 ze3Var = this.N;
            ze3Var.clear();
            yi4 yi4Var = this.c;
            yi4Var.k();
            if (A(yi4Var, ze3Var, 0) != -4 || ze3Var.isEndOfStream()) {
                return;
            }
            long j3 = ze3Var.e;
            this.Q = j3;
            boolean z = j3 < this.x;
            if (this.P != null && !z) {
                ze3Var.c();
                ByteBuffer byteBuffer = ze3Var.c;
                String str = swc.a;
                if (byteBuffer.remaining() != 16) {
                    fArr = null;
                } else {
                    byte[] array = byteBuffer.array();
                    int limit = byteBuffer.limit();
                    yd8 yd8Var = this.O;
                    yd8Var.L(limit, array);
                    yd8Var.N(byteBuffer.arrayOffset() + 4);
                    float[] fArr2 = new float[3];
                    for (int i = 0; i < 3; i++) {
                        fArr2[i] = Float.intBitsToFloat(yd8Var.o());
                    }
                    fArr = fArr2;
                }
                if (fArr != null) {
                    this.P.b();
                }
            }
        }
    }

    @Override // qj0
    public final int G(gx4 gx4Var) {
        return "application/x-camera-motion".equals(gx4Var.t) ? hd9.b(4, 0, 0, 0) : hd9.b(0, 0, 0, 0);
    }

    @Override // qj0, mw8
    public final void d(int i, Object obj) {
        if (i == 8) {
            this.P = (td4) obj;
        }
    }

    @Override // qj0
    public final String i() {
        return "CameraMotionRenderer";
    }

    @Override // qj0
    public final void o() {
        td4 td4Var = this.P;
        if (td4Var != null) {
            td4Var.c();
        }
    }

    @Override // qj0
    public final void r(long j, boolean z, boolean z2) {
        this.Q = Long.MIN_VALUE;
        td4 td4Var = this.P;
        if (td4Var != null) {
            td4Var.c();
        }
    }
}
