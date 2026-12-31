// default package

import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public abstract class k4i {
    public static sk7 a(float[] fArr, float[] fArr2, float f, float f2, int[] iArr, float f3) {
        int[][] iArr2;
        float f4;
        float f5;
        int[][] iArr3;
        int length = fArr.length;
        sk7 sk7Var = new sk7();
        float f6 = 0.0f;
        if (length == 0) {
            sk7Var.a = Math.max(f, Math.min(f2, f3 > 0.0f ? f3 : 1.0f));
            sk7Var.b = new float[0];
            sk7Var.c = new int[0];
            sk7Var.e = new int[0];
            return sk7Var;
        }
        sk7Var.f = Float.MAX_VALUE;
        Integer[] numArr = new Integer[length];
        for (int i = 0; i < length; i++) {
            numArr[i] = Integer.valueOf(i);
        }
        if (iArr != null) {
            Arrays.sort(numArr, new q01(iArr, (byte) 8));
        }
        int[] iArr4 = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            iArr4[i2] = numArr[i2].intValue();
        }
        int i3 = 1;
        if (length <= 1) {
            iArr2 = new int[][]{iArr4};
        } else {
            Integer[] numArr2 = new Integer[length];
            for (int i4 = 0; i4 < length; i4++) {
                numArr2[i4] = Integer.valueOf(iArr4[i4]);
            }
            Arrays.sort(numArr2, new wn3(fArr, (byte) 3));
            int[] iArr5 = new int[length];
            int[] iArr6 = new int[length];
            for (int i5 = 0; i5 < length; i5++) {
                iArr5[i5] = numArr2[i5].intValue();
                iArr6[(length - 1) - i5] = numArr2[i5].intValue();
            }
            iArr2 = Arrays.equals(iArr5, iArr4) ? new int[][]{iArr4, iArr6} : Arrays.equals(iArr6, iArr4) ? new int[][]{iArr4, iArr5} : new int[][]{iArr4, iArr5, iArr6};
        }
        int[][] iArr7 = iArr2;
        if (length <= 8) {
            int i6 = length - 1;
            int i7 = 1 << i6;
            iArr3 = new int[i7][];
            int i8 = 0;
            while (i8 < i7) {
                int[] iArr8 = new int[Integer.bitCount(i8) + 1];
                float f7 = f6;
                int i9 = 0;
                int i10 = 1;
                for (int i11 = 0; i11 < i6; i11++) {
                    if ((i8 & (1 << i11)) != 0) {
                        iArr8[i9] = i10;
                        i10 = 1;
                        i9++;
                    } else {
                        i10++;
                    }
                }
                iArr8[i9] = i10;
                iArr3[i8] = iArr8;
                i8++;
                f6 = f7;
            }
            f4 = f6;
            f5 = 1.0f;
        } else {
            f4 = 0.0f;
            ArrayList arrayList = new ArrayList();
            int i12 = 1;
            while (i12 <= length) {
                int i13 = length / i12;
                int i14 = length % i12;
                int[] iArr9 = new int[i12];
                int[] iArr10 = new int[i12];
                int i15 = 0;
                while (i15 < i12) {
                    iArr9[i15] = i13 + (i15 < i14 ? i3 : 0);
                    iArr10[i15] = (i15 >= i12 - i14 ? 1 : 0) + i13;
                    i15++;
                    i3 = 1;
                }
                arrayList.add(iArr9);
                if (i14 != 0) {
                    arrayList.add(iArr10);
                }
                i12++;
                i3 = 1;
            }
            f5 = 1.0f;
            iArr3 = (int[][]) arrayList.toArray(new int[0][]);
        }
        float[] fArr3 = new float[length];
        for (int i16 = 0; i16 < length; i16++) {
            float f8 = fArr[i16];
            fArr3[i16] = f8 > f4 ? f5 / f8 : f4;
        }
        float[] fArr4 = new float[length];
        for (int i17 = 0; i17 < length; i17++) {
            fArr4[i17] = fArr2[i17];
        }
        rk7 rk7Var = new rk7(f, f2, f3, fArr, fArr4);
        rk7 rk7Var2 = new rk7(f5 / f2, f5 / f, f3 > f4 ? f5 / f3 : f4, fArr3, fArr4);
        int length2 = iArr7.length;
        int i18 = 0;
        while (i18 < length2) {
            int[] iArr11 = iArr7[i18];
            int i19 = 0;
            for (int i20 = 0; i20 < iArr11.length; i20++) {
                if (iArr11[i20] != iArr4[i20]) {
                    i19++;
                }
            }
            float f9 = i19 * 0.05f;
            int length3 = iArr3.length;
            int i21 = 0;
            while (i21 < length3) {
                int[] iArr12 = iArr3[i21];
                rk7 rk7Var3 = rk7Var;
                int[] iArr13 = iArr11;
                float f10 = f9;
                sk7 sk7Var2 = sk7Var;
                rk7Var3.a(iArr13, iArr12, f10, sk7Var2, false);
                if (iArr12.length > 1) {
                    rk7Var2.a(iArr13, iArr12, f10, sk7Var2, true);
                }
                i21++;
                sk7Var = sk7Var2;
                rk7Var = rk7Var3;
                iArr11 = iArr13;
                f9 = f10;
            }
            i18++;
            rk7Var = rk7Var;
        }
        return sk7Var;
    }
}
