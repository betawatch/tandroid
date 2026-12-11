// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class i3b {
    public long a;
    public final int b;
    public float d;
    public float e;
    public float f;
    public float g;
    public float h;
    public float i;
    public float j;
    public float k;
    public int l;
    public int m;
    public float n;
    public long o;
    public float p;
    public float q;
    public float r;
    public final /* synthetic */ j3b t;
    public float c = 1.0f;
    public boolean s = true;

    public i3b(j3b j3bVar) {
        this.t = j3bVar;
        int i = j3bVar.S;
        j3bVar.S = i + 1;
        this.b = i;
    }

    public final void a(Canvas canvas, long j, float f) {
        float f2;
        float f3;
        float f4;
        float f5;
        j3b j3bVar = this.t;
        boolean z = j3bVar.G;
        RectF rectF = j3bVar.c;
        float f6 = j3bVar.A;
        if (z) {
            int[] iArr = j3bVar.E;
            int i = this.l;
            int i2 = iArr[i];
            float[] fArr = j3bVar.D[i];
            int i3 = i2 << 1;
            this.h = fArr[i3];
            this.i = fArr[i3 + 1];
            iArr[i] = i2 + 1;
        } else {
            this.h = this.d;
            this.i = this.e;
        }
        if (rectF.isEmpty() || !rectF.contains(this.h, this.i)) {
            canvas.save();
            canvas.translate(this.h, this.i);
            float f7 = this.n;
            if (f7 != 0.0f) {
                f3 = 1000.0f;
                f2 = 2.0f;
                canvas.rotate(f7, j3bVar.d[this.l].getWidth() / 2.0f, j3bVar.d[this.l].getHeight() / 2.0f);
            } else {
                f2 = 2.0f;
                f3 = 1000.0f;
            }
            long j2 = this.a - j;
            float i4 = j2 < 200 ? Utilities.i(1.0f - (j2 / 150.0f), 1.0f, 0.0f) : 0.0f;
            float f8 = this.q;
            if (f8 < 1.0f || iw4.a != 1.0f) {
                float interpolation = am.H.getInterpolation(f8) * iw4.a;
                canvas.scale(interpolation, interpolation, 0.0f, 0.0f);
            }
            if (j3bVar.f[this.l]) {
                float min = (Math.min(j3bVar.o, 3.5f) * (f6 / f3)) + this.r;
                this.r = min;
                canvas.scale((float) Math.cos(min * 3.141592653589793d), 1.0f, 0.0f, 0.0f);
            }
            ykc ykcVar = j3bVar.l;
            Paint paint = ykcVar != null ? (Paint) ykcVar.a(Integer.valueOf(this.b)) : j3bVar.i;
            if (j3bVar.M) {
                f4 = f6;
                long j3 = this.o;
                float i5 = 1.0f - Utilities.i((j - j3) / Math.max(1L, this.a - j3), 1.0f, 0.0f);
                f5 = gwb.z((float) Math.sin((j * 0.011f) + this.p), 0.28f, 0.72f, gwb.B(i5, f2, 3.0f, i5 * i5));
                i4 = 0.0f;
            } else {
                f4 = f6;
                f5 = 1.0f;
            }
            float f9 = 1.0f - i4;
            paint.setAlpha((int) gwb.C(this.m, f9, f, f5));
            Bitmap bitmap = j3bVar.d[this.l];
            if (j3bVar.m) {
                float f10 = this.c * f9 * f * this.q * (j3bVar.M ? 0.75f + (f5 * 0.25f) : 1.0f);
                canvas.scale(f10, f10);
            }
            canvas.drawBitmap(bitmap, -(bitmap.getWidth() >> 1), -(bitmap.getHeight() >> 1), paint);
            canvas.restore();
        } else {
            f4 = f6;
            f3 = 1000.0f;
        }
        if (j3bVar.g) {
            return;
        }
        float M = (f4 / 660.0f) * am.M(4.0f);
        boolean z2 = j3bVar.f[this.l];
        float f11 = j3bVar.o;
        float min2 = z2 ? Math.min(f11, 3.5f) * 4.0f * M : M * f11;
        if (j3bVar.M) {
            long j4 = this.o;
            float i6 = 1.0f - Utilities.i((j - j4) / Math.max(1L, this.a - j4), 1.0f, 0.0f);
            min2 *= (2.2f * i6 * i6) + 0.15f;
            this.e = gp9.x(f4, f3, am.M(5.0f), this.e);
        }
        this.d = (this.j * min2) + this.d;
        this.e = (this.k * min2) + this.e;
        float f12 = this.q;
        if (f12 != 1.0f) {
            float f13 = (f4 / 200.0f) + f12;
            this.q = f13;
            if (f13 > 1.0f) {
                this.q = 1.0f;
            }
        }
    }

    public final void b(long j) {
        mcd mcdVar;
        int abs;
        float f;
        float f2;
        float f3;
        mcd mcdVar2;
        int i;
        float f4;
        float f5;
        float f6;
        j3b j3bVar = this.t;
        int i2 = j3bVar.N;
        ArrayList arrayList = j3bVar.n;
        RectF rectF = j3bVar.a;
        if (i2 == 28) {
            mcdVar = Utilities.c;
            if (mcdVar.nextFloat() < 0.13f) {
                this.l = 0;
                abs = 0;
            } else {
                abs = (int) Math.floor((r7 * (j3bVar.d.length - 2)) + 1.0f);
                this.l = abs;
            }
        } else {
            mcdVar = Utilities.c;
            abs = Math.abs(((int) mcdVar.nextLong()) % j3bVar.d.length);
            this.l = abs;
        }
        this.a = mcdVar.nextInt(j3bVar.y * (j3bVar.f[abs] ? (short) 3 : (short) 1)) + j3bVar.x + j;
        this.o = j;
        this.p = mcdVar.nextFloat() * 6.28f;
        float f7 = 0.0f;
        this.n = 0.0f;
        float f8 = 0.6f;
        if (j3bVar.m) {
            this.c = (mcdVar.nextFloat() * 0.6f) + 0.4f;
        }
        if (j3bVar.B) {
            float abs2 = Math.abs(((int) mcdVar.nextLong()) % rectF.width()) + rectF.left;
            float abs3 = Math.abs(((int) mcdVar.nextLong()) % rectF.height()) + rectF.top;
            float f9 = 0.0f;
            int i3 = 0;
            while (i3 < 10) {
                float f10 = rectF.left;
                mcd mcdVar3 = Utilities.c;
                float f11 = f7;
                int i4 = i3;
                float abs4 = Math.abs(((int) mcdVar3.nextLong()) % rectF.width()) + f10;
                float abs5 = Math.abs(((int) mcdVar3.nextLong()) % rectF.height()) + rectF.top;
                float f12 = 2.1474836E9f;
                int i5 = 0;
                while (i5 < arrayList.size()) {
                    if (j3bVar.h) {
                        f5 = ((i3b) arrayList.get(i5)).f - abs4;
                        f4 = f8;
                        f6 = ((i3b) arrayList.get(i5)).g;
                    } else {
                        f4 = f8;
                        f5 = ((i3b) arrayList.get(i5)).d - abs4;
                        f6 = ((i3b) arrayList.get(i5)).e;
                    }
                    float f13 = f6 - abs5;
                    float f14 = (f13 * f13) + (f5 * f5);
                    if (f14 < f12) {
                        f12 = f14;
                    }
                    i5++;
                    f8 = f4;
                }
                float f15 = f8;
                if (f12 > f9) {
                    abs2 = abs4;
                    f9 = f12;
                    abs3 = abs5;
                }
                i3 = i4 + 1;
                f7 = f11;
                f8 = f15;
            }
            f = f7;
            f2 = f8;
            this.d = abs2;
            this.e = abs3;
        } else {
            f = 0.0f;
            f2 = 0.6f;
            if (j3bVar.I) {
                float width = rectF.width();
                float f16 = j3bVar.j;
                float A = ah4.A(width, f16, Math.abs(((int) mcdVar.nextLong()) % 1000) / 1000.0f, f16);
                float abs6 = Math.abs(((int) mcdVar.nextLong()) % 360);
                if (!j3bVar.f[this.l] || this.s) {
                    f3 = 0.0f;
                } else {
                    A = Math.min(A, am.M(10.0f));
                    f3 = am.M(30.0f) + 0.0f;
                }
                double d = A;
                double d2 = abs6;
                this.d = rectF.centerX() + 0.0f + ((float) (Math.sin(Math.toRadians(d2)) * d));
                this.e = rectF.centerY() + f3 + j3bVar.k + ((float) (Math.cos(Math.toRadians(d2)) * d));
            } else {
                this.d = Math.abs(((int) mcdVar.nextLong()) % rectF.width()) + rectF.left;
                this.e = Math.abs(((int) mcdVar.nextLong()) % rectF.height()) + rectF.top;
            }
        }
        if (j3bVar.f[this.l]) {
            this.r = Math.abs(Utilities.c.nextFloat() * 2.0f);
        }
        double radians = j3bVar.f[this.l] ? Math.toRadians(280.0f - (Utilities.c.nextFloat() * 200.0f)) : j3bVar.h ? Utilities.c.nextDouble() * 3.141592653589793d * 2.0d : Math.atan2(this.e - (rectF.centerY() + j3bVar.k), this.d - (rectF.centerX() + f));
        this.j = (float) Math.cos(radians);
        this.k = (float) Math.sin(radians);
        if (j3bVar.e[this.l]) {
            mcdVar2 = Utilities.c;
            this.m = (int) (((mcdVar2.nextInt(50) + 50) / 100.0f) * 120.0f);
        } else {
            mcdVar2 = Utilities.c;
            this.m = (int) (((mcdVar2.nextInt(50) + 50) / 100.0f) * 255.0f);
        }
        int i6 = j3bVar.N;
        if ((i6 == 6 && ((i = this.l) == 1 || i == 2)) || i6 == 9 || i6 == 3 || i6 == 7 || i6 == 24 || i6 == 11 || i6 == 22 || i6 == 4) {
            this.n = (int) (((((int) mcdVar2.nextLong()) % 100) / 100.0f) * 45.0f);
        }
        if (j3bVar.N != 101) {
            this.q = f;
        }
        if (j3bVar.h) {
            float min = (Math.min(rectF.width(), rectF.height()) * ((mcdVar2.nextFloat() * 1.2f) + f2)) / 2.0f;
            float cos = (((float) Math.cos(radians)) * min) + rectF.centerX() + 0.0f;
            this.d = cos;
            this.f = cos;
            float sin = (((float) Math.sin(radians)) * min) + rectF.centerY() + j3bVar.k;
            this.e = sin;
            this.g = sin;
        }
        this.s = false;
    }
}
