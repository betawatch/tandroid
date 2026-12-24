// default package

import android.text.Layout;
import android.text.TextPaint;
import java.text.BreakIterator;
import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public abstract class jof {
    public static int[] a(int i, int i2, int i3, ArrayList arrayList) {
        int[] iArr = null;
        for (int i4 = 1; i4 <= 4; i4++) {
            iArr = c(i, i4, i3, arrayList);
            int i5 = 0;
            for (int i6 : iArr) {
                i5 += i6;
            }
            if (i5 <= i2) {
                break;
            }
        }
        if (iArr == null) {
            return new int[Math.max(0, i)];
        }
        int i7 = 0;
        for (int i8 : iArr) {
            i7 += i8;
        }
        int i9 = i2 - i7;
        if (i9 > 0) {
            int[] c = c(i, 1, i3, arrayList);
            int i10 = 0;
            for (int i11 = 0; i11 < i; i11++) {
                i10 += Math.max(0, c[i11] - iArr[i11]);
            }
            if (i10 > 0) {
                float min = Math.min(1.0f, i9 / i10);
                for (int i12 = 0; i12 < i; i12++) {
                    iArr[i12] = iArr[i12] + ((int) Math.floor(Math.max(0, c[i12] - r1) * min));
                }
            }
        }
        return iArr;
    }

    public static u2c b(CharSequence charSequence, TextPaint textPaint, int i, int i2, int i3, int i4, int i5) {
        float f;
        float measureText;
        float measureText2;
        u2c u2cVar = new u2c();
        u2cVar.a = i;
        int i6 = 1;
        u2cVar.b = Math.max(1, i2);
        u2cVar.c = i3;
        int i7 = 0;
        u2cVar.e = Math.max(0, Math.min(i4, i5));
        if (charSequence == null || charSequence.length() == 0 || textPaint == null) {
            u2cVar.d = u2cVar.e;
            u2cVar.g = true;
            return u2cVar;
        }
        int length = charSequence.length();
        for (int i8 = 0; i8 < length; i8++) {
            if (charSequence.charAt(i8) == '\n') {
                i6++;
            }
        }
        u2cVar.f = new float[i6];
        int length2 = charSequence.length();
        int i9 = 0;
        int i10 = 0;
        while (true) {
            f = 0.0f;
            if (i7 > length2) {
                break;
            }
            if (i7 == length2 || charSequence.charAt(i7) == '\n') {
                float[] fArr = u2cVar.f;
                int i11 = i10 + 1;
                if (i7 > i9) {
                    try {
                        measureText2 = Layout.getDesiredWidth(charSequence, i9, i7, textPaint);
                    } catch (Exception unused) {
                        measureText2 = textPaint.measureText(charSequence, i9, i7);
                    }
                    f = measureText2;
                }
                fArr[i10] = f;
                i9 = i7 + 1;
                i10 = i11;
            }
            i7++;
        }
        String charSequence2 = charSequence.toString();
        BreakIterator lineInstance = BreakIterator.getLineInstance();
        lineInstance.setText(charSequence2);
        int first = lineInstance.first();
        while (true) {
            int i12 = first;
            first = lineInstance.next();
            if (first == -1) {
                u2cVar.d = Math.min(u2cVar.e, (int) Math.ceil(f));
                return u2cVar;
            }
            int i13 = first;
            while (true) {
                if (i13 <= i12) {
                    break;
                }
                if (!Character.isWhitespace(charSequence2.charAt(i13 - 1))) {
                    try {
                        measureText = Layout.getDesiredWidth(charSequence, i12, i13, textPaint);
                    } catch (Exception unused2) {
                        measureText = textPaint.measureText(charSequence, i12, i13);
                    }
                    f = Math.max(f, measureText);
                    break;
                }
                i13--;
            }
        }
    }

    public static int[] c(int i, int i2, int i3, ArrayList arrayList) {
        int i4;
        int i5;
        int max = Math.max(0, i);
        int[] iArr = new int[max];
        for (int i6 = 0; i6 < max; i6++) {
            iArr[i6] = i3;
        }
        int size = arrayList.size();
        for (int i7 = 0; i7 < size; i7++) {
            u2c u2cVar = (u2c) arrayList.get(i7);
            if (u2cVar.b == 1 && (i5 = u2cVar.a) >= 0 && i5 < i) {
                iArr[i5] = Math.max(iArr[i5], u2cVar.b(i2));
            }
        }
        int size2 = arrayList.size();
        for (int i8 = 0; i8 < size2; i8++) {
            u2c u2cVar2 = (u2c) arrayList.get(i8);
            int i9 = u2cVar2.b;
            if (i9 > 1 && (i4 = u2cVar2.a) >= 0 && i4 < i) {
                int min = Math.min(i, i4 + i9);
                int i10 = 0;
                for (int i11 = u2cVar2.a; i11 < min; i11++) {
                    i10 += iArr[i11];
                }
                int b = u2cVar2.b(i2) - i10;
                for (int i12 = u2cVar2.a; i12 < min && b > 0; i12++) {
                    int i13 = min - i12;
                    int i14 = ((b + i13) - 1) / i13;
                    iArr[i12] = iArr[i12] + i14;
                    b -= i14;
                }
            }
        }
        return iArr;
    }
}
