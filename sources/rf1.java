// default package

import android.graphics.PointF;
import androidx.car.app.model.CarIcon;
import androidx.core.graphics.drawable.IconCompat;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class rf1 implements nz3 {
    public static final rf1 c = new rf1(new int[]{1, 2});
    public final /* synthetic */ byte a = 1;
    public int[] b;

    public rf1(String str, Charset charset) {
        int i;
        mz3 mz3Var = new mz3(str, charset);
        int i2 = 0;
        int i3 = -1;
        if (!str.isEmpty()) {
            CharsetEncoder[] charsetEncoderArr = mz3Var.a;
            if (charsetEncoderArr.length != 1) {
                int length = str.length();
                it7[][] it7VarArr = (it7[][]) Array.newInstance((Class<?>) it7.class, length + 1, charsetEncoderArr.length);
                c(str, mz3Var, it7VarArr, 0, null);
                for (int i4 = 1; i4 <= length; i4++) {
                    for (int i5 = 0; i5 < charsetEncoderArr.length; i5++) {
                        it7 it7Var = it7VarArr[i4][i5];
                        if (it7Var != null && i4 < length) {
                            c(str, mz3Var, it7VarArr, i4, it7Var);
                        }
                    }
                    for (int i6 = 0; i6 < charsetEncoderArr.length; i6++) {
                        it7VarArr[i4 - 1][i6] = null;
                    }
                }
                int i7 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                for (int i8 = 0; i8 < charsetEncoderArr.length; i8++) {
                    it7 it7Var2 = it7VarArr[length][i8];
                    if (it7Var2 != null && (i = it7Var2.f) < i7) {
                        i3 = i8;
                        i7 = i;
                    }
                }
                if (i3 < 0) {
                    ujd.b(cz6.n("Failed to encode \"", str, "\""));
                    throw null;
                }
                ArrayList arrayList = new ArrayList();
                it7 it7Var3 = it7VarArr[length][i3];
                while (it7Var3 != null) {
                    it7 it7Var4 = it7Var3.e;
                    int i9 = it7Var3.d;
                    if (it7Var3.c) {
                        arrayList.add(0, 1000);
                    } else {
                        byte b = it7Var3.b;
                        int i10 = it7Var3.a;
                        byte[] bytes = b == 2 ? str.substring(i10, i10 + 2).getBytes(charsetEncoderArr[i9].charset()) : String.valueOf(str.charAt(i10)).getBytes(charsetEncoderArr[i9].charset());
                        for (int length2 = bytes.length - 1; length2 >= 0; length2--) {
                            arrayList.add(0, Integer.valueOf(bytes[length2] & 255));
                        }
                    }
                    if ((it7Var4 == null ? 0 : it7Var4.d) != i9) {
                        arrayList.add(0, Integer.valueOf(in1.a(charsetEncoderArr[i9].charset()).a[0] + 256));
                    }
                    it7Var3 = it7Var4;
                }
                int size = arrayList.size();
                int[] iArr = new int[size];
                while (i2 < size) {
                    iArr[i2] = ((Integer) arrayList.get(i2)).intValue();
                    i2++;
                }
                this.b = iArr;
                return;
            }
        }
        this.b = new int[str.length()];
        while (i2 < this.b.length) {
            char charAt = str.charAt(i2);
            int[] iArr2 = this.b;
            if (charAt == 65535) {
                charAt = 1000;
            }
            iArr2[i2] = charAt;
            i2++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void c(String str, mz3 mz3Var, it7[][] it7VarArr, int i, it7 it7Var) {
        it7 it7Var2;
        it7 it7Var3;
        int i2 = i;
        CharsetEncoder[] charsetEncoderArr = mz3Var.a;
        char charAt = str.charAt(i2);
        String substring = mz3.c(i2, str) ? str.substring(i2, i2 + 2) : null;
        int i3 = mz3Var.b;
        int length = charsetEncoderArr.length;
        if (i3 < 0 || (substring == null ? !(charAt == 65535 || mz3.b(charsetEncoderArr[i3], charAt)) : !mz3Var.a(i3, substring))) {
            i3 = 0;
        } else {
            length = i3 + 1;
        }
        int i4 = length;
        int i5 = i3;
        while (i5 < i4) {
            if (substring != null) {
                if (!mz3Var.a(i5, substring)) {
                    i5++;
                    i2 = i;
                }
                int i6 = substring == null ? 2 : 1;
                it7Var2 = new it7(str, i2, i6, mz3Var, i5, it7Var);
                it7[] it7VarArr2 = it7VarArr[i2 + i6];
                int i7 = it7Var2.d;
                it7Var3 = it7VarArr2[i7];
                if (it7Var3 != null || it7Var3.f > it7Var2.f) {
                    it7VarArr2[i7] = it7Var2;
                }
                i5++;
                i2 = i;
            } else {
                if (charAt != 65535 && !mz3.b(charsetEncoderArr[i5], charAt)) {
                    i5++;
                    i2 = i;
                }
                int i62 = substring == null ? 2 : 1;
                it7Var2 = new it7(str, i2, i62, mz3Var, i5, it7Var);
                it7[] it7VarArr22 = it7VarArr[i2 + i62];
                int i72 = it7Var2.d;
                it7Var3 = it7VarArr22[i72];
                if (it7Var3 != null) {
                }
                it7VarArr22[i72] = it7Var2;
                i5++;
                i2 = i;
            }
        }
    }

    public static float[] d(ArrayList arrayList) {
        float f;
        int i;
        int i2;
        float f2;
        double d;
        double d2;
        double[] dArr;
        ArrayList arrayList2;
        float f3;
        int i3;
        int size = arrayList.size();
        int i4 = 0;
        int i5 = 0;
        while (true) {
            f = 255.0f;
            if (i5 >= size) {
                break;
            }
            PointF pointF = (PointF) arrayList.get(i5);
            pointF.x *= 255.0f;
            pointF.y *= 255.0f;
            i5++;
        }
        int size2 = arrayList.size();
        int i6 = 1;
        double d3 = 1.0d;
        if (size2 <= 0 || size2 == 1) {
            i = 0;
            i2 = 1;
            f2 = 255.0f;
            d = 1.0d;
            d2 = 6.0d;
            dArr = null;
        } else {
            char c2 = 2;
            double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size2, 3);
            double[] dArr3 = new double[size2];
            double[] dArr4 = dArr2[0];
            dArr4[1] = 1.0d;
            double d4 = 0.0d;
            dArr4[0] = 0.0d;
            dArr4[2] = 0.0d;
            int i7 = 1;
            while (true) {
                i3 = size2 - 1;
                if (i7 >= i3) {
                    break;
                }
                PointF pointF2 = (PointF) arrayList.get(i7 - 1);
                PointF pointF3 = (PointF) arrayList.get(i7);
                int i8 = i7 + 1;
                double d5 = d3;
                PointF pointF4 = (PointF) arrayList.get(i8);
                double[] dArr5 = dArr2[i7];
                char c3 = c2;
                float f4 = pointF3.x;
                double d6 = d4;
                int i9 = i4;
                int i10 = i6;
                double d7 = f4 - pointF2.x;
                dArr5[i9] = d7 / 6.0d;
                float f5 = pointF4.x;
                float f6 = f;
                dArr5[i10] = (f5 - r14) / 3.0d;
                double d8 = f5 - f4;
                dArr5[c3] = d8 / 6.0d;
                float f7 = pointF4.y;
                float f8 = pointF3.y;
                dArr3[i7] = ((f7 - f8) / d8) - ((f8 - pointF2.y) / d7);
                i7 = i8;
                c2 = c3;
                d3 = d5;
                d4 = d6;
                i4 = i9;
                i6 = i10;
                f = f6;
            }
            i = i4;
            i2 = i6;
            f2 = f;
            d = d3;
            char c4 = c2;
            double d9 = d4;
            d2 = 6.0d;
            dArr3[i] = d9;
            dArr3[i3] = d9;
            double[] dArr6 = dArr2[i3];
            dArr6[i2] = d;
            dArr6[i] = d9;
            dArr6[c4] = d9;
            for (int i11 = i2; i11 < size2; i11++) {
                double[] dArr7 = dArr2[i11];
                double d10 = dArr7[i];
                int i12 = i11 - 1;
                double[] dArr8 = dArr2[i12];
                double d11 = d10 / dArr8[i2];
                dArr7[i2] = dArr7[i2] - (dArr8[c4] * d11);
                dArr7[i] = d9;
                dArr3[i11] = dArr3[i11] - (d11 * dArr3[i12]);
            }
            for (int i13 = size2 - 2; i13 >= 0; i13--) {
                double[] dArr9 = dArr2[i13];
                double d12 = dArr9[c4];
                int i14 = i13 + 1;
                double[] dArr10 = dArr2[i14];
                double d13 = d12 / dArr10[i2];
                dArr9[i2] = dArr9[i2] - (dArr10[i] * d13);
                dArr9[c4] = d9;
                dArr3[i13] = dArr3[i13] - (d13 * dArr3[i14]);
            }
            dArr = new double[size2];
            for (int i15 = i; i15 < size2; i15++) {
                dArr[i15] = dArr3[i15] / dArr2[i15][i2];
            }
        }
        int length = dArr.length;
        if (length < i2) {
            arrayList2 = null;
            f3 = 0.0f;
        } else {
            arrayList2 = new ArrayList(length + 1);
            int i16 = i;
            while (i16 < length - 1) {
                PointF pointF5 = (PointF) arrayList.get(i16);
                int i17 = i16 + 1;
                PointF pointF6 = (PointF) arrayList.get(i17);
                int i18 = (int) pointF5.x;
                while (true) {
                    float f9 = pointF6.x;
                    if (i18 < ((int) f9)) {
                        float f10 = i18;
                        PointF pointF7 = pointF5;
                        double d14 = f9 - pointF5.x;
                        double d15 = (f10 - r12) / d14;
                        double d16 = d - d15;
                        int i19 = length;
                        double[] dArr11 = dArr;
                        float f11 = (float) (((((((d15 * d15) * d15) - d15) * dArr11[i17]) + ((((d16 * d16) * d16) - d16) * dArr11[i16])) * ((d14 * d14) / d2)) + (pointF6.y * d15) + (pointF7.y * d16));
                        if (f11 > f2) {
                            f11 = f2;
                        } else if (f11 < 0.0f) {
                            f11 = 0.0f;
                        }
                        arrayList2.add(new PointF(f10, f11));
                        i18++;
                        dArr = dArr11;
                        pointF5 = pointF7;
                        length = i19;
                    }
                }
                i16 = i17;
            }
            f3 = 0.0f;
            arrayList2.add((PointF) w50.g(1, arrayList));
        }
        int i20 = i;
        float f12 = ((PointF) arrayList2.get(i20)).x;
        if (f12 > f3) {
            for (int i21 = (int) f12; i21 >= 0; i21--) {
                arrayList2.add(i20, new PointF(i21, f3));
            }
        }
        float f13 = ((PointF) w50.g(1, arrayList2)).x;
        if (f13 < f2) {
            for (int i22 = ((int) f13) + 1; i22 <= 255; i22++) {
                arrayList2.add(new PointF(i22, f2));
            }
        }
        float[] fArr = new float[arrayList2.size()];
        int size3 = arrayList2.size();
        while (i20 < size3) {
            PointF pointF8 = (PointF) arrayList2.get(i20);
            float sqrt = (float) Math.sqrt(Math.pow(pointF8.x - pointF8.y, 2.0d));
            if (pointF8.x > pointF8.y) {
                sqrt = -sqrt;
            }
            fArr[i20] = sqrt;
            i20++;
        }
        return fArr;
    }

    @Override // nz3
    public final int a(int i) {
        int[] iArr = this.b;
        if (i < 0 || i >= iArr.length) {
            av3.f(String.valueOf(i));
            return 0;
        }
        if (b(i)) {
            return iArr[i] - 256;
        }
        no6.j(jl4.p(i, "value at ", " is not an ECI but a character"));
        return 0;
    }

    @Override // nz3
    public final boolean b(int i) {
        if (i >= 0) {
            int[] iArr = this.b;
            if (i < iArr.length) {
                int i2 = iArr[i];
                return i2 > 255 && i2 <= 999;
            }
        }
        av3.f(String.valueOf(i));
        return false;
    }

    @Override // nz3
    public final char charAt(int i) {
        int[] iArr = this.b;
        if (i < 0 || i >= iArr.length) {
            av3.f(String.valueOf(i));
            return (char) 0;
        }
        if (b(i)) {
            no6.j(jl4.p(i, "value at ", " is not a character but an ECI"));
            return (char) 0;
        }
        if (i < 0 || i >= iArr.length) {
            av3.f(String.valueOf(i));
            return (char) 0;
        }
        int i2 = iArr[i];
        if (i2 == 1000) {
            return (char) 65535;
        }
        return (char) i2;
    }

    public final void e(CarIcon carIcon) {
        if (carIcon == null || carIcon.getType() != 1) {
            return;
        }
        IconCompat icon = carIcon.getIcon();
        if (icon == null) {
            ujd.b("Custom icon does not have a backing IconCompat");
            return;
        }
        int i = icon.i();
        for (int i2 : this.b) {
            if (i == i2) {
                if (i != 4 || "content".equalsIgnoreCase(icon.j().getScheme())) {
                    return;
                }
                no6.i(icon, "Unsupported URI scheme for: ");
                return;
            }
        }
        no6.j(uwb.i(i, "Custom icon type is not allowed: "));
    }

    @Override // nz3
    public final int length() {
        return this.b.length;
    }

    @Override // nz3
    public final CharSequence subSequence(int i, int i2) {
        if (i < 0 || i > i2 || i2 > this.b.length) {
            av3.f(String.valueOf(i));
            return null;
        }
        StringBuilder sb = new StringBuilder();
        while (i < i2) {
            if (b(i)) {
                no6.j(jl4.p(i, "value at ", " is not a character but an ECI"));
                return null;
            }
            sb.append(charAt(i));
            i++;
        }
        return sb;
    }

    public final String toString() {
        switch (this.a) {
            case 2:
                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < this.b.length; i++) {
                    if (i > 0) {
                        sb.append(", ");
                    }
                    if (b(i)) {
                        sb.append("ECI(");
                        sb.append(a(i));
                        sb.append(')');
                    } else if (charAt(i) < 128) {
                        sb.append('\'');
                        sb.append(charAt(i));
                        sb.append('\'');
                    } else {
                        sb.append((int) charAt(i));
                    }
                }
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ rf1() {
    }

    public rf1(int[] iArr) {
        this.b = iArr;
    }
}
