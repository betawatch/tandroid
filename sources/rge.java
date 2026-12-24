// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class rge {
    public static boolean a(d50 d50Var) {
        if (d50Var.a == -1 || d50Var.b == -1) {
            return false;
        }
        int i = d50Var.c;
        return i == 2 || i == 4;
    }

    public static float b(ByteBuffer byteBuffer, boolean z, boolean z2) {
        if (z2) {
            if (z) {
                return byteBuffer.getShort();
            }
            float f = byteBuffer.getFloat();
            return ayc.i(f * (f < 0.0f ? 32768 : 32767), -32768.0f, 32767.0f);
        }
        if (!z) {
            return byteBuffer.getFloat();
        }
        short s = byteBuffer.getShort();
        return s / (s < 0 ? 32768 : 32767);
    }

    public static void c(ByteBuffer byteBuffer, d50 d50Var, ByteBuffer byteBuffer2, d50 d50Var2, sl1 sl1Var, int i, boolean z) {
        int i2 = sl1Var.b;
        boolean z2 = d50Var.c == 2;
        boolean z3 = d50Var2.c == 2;
        int i3 = sl1Var.a;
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
                    fArr2[i7] = (sl1Var.c[(i8 * i2) + i7] * fArr[i8]) + fArr2[i7];
                }
                if (z3) {
                    byteBuffer2.putShort((short) ayc.i(fArr2[i7], -32768.0f, 32767.0f));
                } else {
                    byteBuffer2.putFloat(ayc.i(fArr2[i7], -1.0f, 1.0f));
                }
                fArr2[i7] = 0.0f;
            }
        }
    }
}
