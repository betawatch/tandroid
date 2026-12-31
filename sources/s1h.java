// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class s1h {
    public static boolean a(h40 h40Var) {
        if (h40Var.a == -1 || h40Var.b == -1) {
            return false;
        }
        int i = h40Var.c;
        return i == 2 || i == 4;
    }

    public static float b(ByteBuffer byteBuffer, boolean z, boolean z2) {
        if (z2) {
            if (z) {
                return byteBuffer.getShort();
            }
            float f = byteBuffer.getFloat();
            return pjf.i(f * (f < 0.0f ? 32768 : 32767), -32768.0f, 32767.0f);
        }
        if (!z) {
            return byteBuffer.getFloat();
        }
        short s = byteBuffer.getShort();
        return s / (s < 0 ? 32768 : 32767);
    }

    public static void c(ByteBuffer byteBuffer, h40 h40Var, ByteBuffer byteBuffer2, h40 h40Var2, lj1 lj1Var, int i, boolean z) {
        int i2 = lj1Var.b;
        boolean z2 = h40Var.c == 2;
        boolean z3 = h40Var2.c == 2;
        int i3 = lj1Var.a;
        float[] fArr = new float[i3];
        float[] fArr2 = new float[i2];
        for (int i4 = 0; i4 < i; i4++) {
            if (z) {
                int position = byteBuffer2.position();
                for (int i5 = 0; i5 < i2; i5++) {
                    fArr2[i5] = b(byteBuffer2, z3, z3);
                }
                byteBuffer2.position(position);
            }
            for (int i6 = 0; i6 < i3; i6++) {
                fArr[i6] = b(byteBuffer, z2, z3);
            }
            for (int i7 = 0; i7 < i2; i7++) {
                for (int i8 = 0; i8 < i3; i8++) {
                    fArr2[i7] = (lj1Var.c[(i8 * i2) + i7] * fArr[i8]) + fArr2[i7];
                }
                if (z3) {
                    byteBuffer2.putShort((short) pjf.i(fArr2[i7], -32768.0f, 32767.0f));
                } else {
                    byteBuffer2.putFloat(pjf.i(fArr2[i7], -1.0f, 1.0f));
                }
                fArr2[i7] = 0.0f;
            }
        }
    }
}
