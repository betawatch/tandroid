// default package

import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.SystemClock;
import java.util.Arrays;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class pzc {
    public int b;
    public int c;
    public int[] d;
    public float[] e;
    public float[] f;
    public float[] h;
    public int[] i;
    public final RectF a = new RectF();
    public final long g = SystemClock.uptimeMillis();
    public final Paint j = new Paint();
    public float k = -1.0f;

    public static float b(int i, int i2) {
        int i3 = (i * (-1640531527)) + i2;
        int i4 = (i3 ^ (i3 >>> 16)) * 2146121005;
        int i5 = (i4 ^ (i4 >>> 15)) * (-2073254261);
        return ((i5 ^ (i5 >>> 16)) >>> 8) * 5.9604645E-8f;
    }

    public final boolean a() {
        if (this.e != null) {
            float uptimeMillis = (SystemClock.uptimeMillis() - this.g) / 1000.0f;
            for (float f : this.e) {
                if (f > -1.0E7f && uptimeMillis - f < 1.205f) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void c(Bitmap bitmap, RectF rectF, float f, float f2) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        RectF rectF2 = this.a;
        boolean z = rectF2.equals(rectF) && width == this.b && height == this.c && this.e != null;
        int[] iArr = new int[width * height];
        this.d = iArr;
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        if (z) {
            return;
        }
        rectF2.set(rectF);
        this.b = width;
        this.c = height;
        int i = (width << 1) * 3;
        float[] fArr = new float[i];
        this.e = fArr;
        this.f = new float[i];
        Arrays.fill(fArr, -1.0E7f);
        Arrays.fill(this.f, -1.0f);
        d(f, f2, -1000.0f);
    }

    public final boolean d(float f, float f2, float f3) {
        float[] fArr;
        int i = 0;
        boolean z = false;
        while (i < 2) {
            for (int i2 = 0; i2 < this.b; i2++) {
                RectF rectF = this.a;
                float f4 = rectF.left;
                float width = rectF.width() * (i2 + 0.5f);
                int i3 = this.b;
                float f5 = (width / i3) + f4;
                boolean z2 = i != 0 ? f5 > f2 : f5 < f;
                int i4 = ((i3 * i) + i2) * 3;
                boolean z3 = this.e[i4] > -1.0E7f && this.f[i4] < 0.0f;
                if (z2) {
                    if (!z3) {
                        int i5 = 2;
                        while (true) {
                            fArr = this.e;
                            if (i5 <= 0) {
                                break;
                            }
                            int i6 = i4 + i5;
                            int i7 = i6 - 1;
                            fArr[i6] = fArr[i7];
                            float[] fArr2 = this.f;
                            fArr2[i6] = fArr2[i7];
                            i5--;
                        }
                        fArr[i4] = f3;
                        this.f[i4] = -1.0f;
                        z = true;
                    }
                } else if (z3) {
                    this.f[i4] = f3;
                }
            }
            i++;
        }
        return z;
    }
}
