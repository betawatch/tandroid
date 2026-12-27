// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class mdb {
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
    public final /* synthetic */ ndb t;
    public float c = 1.0f;
    public boolean s = true;

    public mdb(ndb ndbVar) {
        this.t = ndbVar;
        int i = ndbVar.S;
        ndbVar.S = i + 1;
        this.b = i;
    }

    public final void a(Canvas canvas, long j, float f) {
        float f2;
        float f3;
        float f4;
        float f5;
        ndb ndbVar = this.t;
        boolean z = ndbVar.G;
        RectF rectF = ndbVar.c;
        float f6 = ndbVar.A;
        if (z) {
            int[] iArr = ndbVar.E;
            int i = this.l;
            int i2 = iArr[i];
            float[] fArr = ndbVar.D[i];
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
                canvas.rotate(f7, ndbVar.d[this.l].getWidth() / 2.0f, ndbVar.d[this.l].getHeight() / 2.0f);
            } else {
                f2 = 2.0f;
                f3 = 1000.0f;
            }
            long j2 = this.a - j;
            float i4 = j2 < 200 ? Utilities.i(1.0f - (j2 / 150.0f), 1.0f, 0.0f) : 0.0f;
            float f8 = this.q;
            if (f8 < 1.0f || a25.a != 1.0f) {
                float interpolation = an.H.getInterpolation(f8) * a25.a;
                canvas.scale(interpolation, interpolation, 0.0f, 0.0f);
            }
            if (ndbVar.f[this.l]) {
                float min = (Math.min(ndbVar.o, 3.5f) * (f6 / f3)) + this.r;
                this.r = min;
                canvas.scale((float) Math.cos(min * 3.141592653589793d), 1.0f, 0.0f, 0.0f);
            }
            fge fgeVar = ndbVar.l;
            Paint paint = fgeVar != null ? (Paint) fgeVar.a(Integer.valueOf(this.b)) : ndbVar.i;
            if (ndbVar.M) {
                f4 = f6;
                long j3 = this.o;
                float i5 = 1.0f - Utilities.i((j - j3) / Math.max(1L, this.a - j3), 1.0f, 0.0f);
                f5 = uwb.A((float) Math.sin((j * 0.011f) + this.p), 0.28f, 0.72f, uwb.B(i5, f2, 3.0f, i5 * i5));
                i4 = 0.0f;
            } else {
                f4 = f6;
                f5 = 1.0f;
            }
            float f9 = 1.0f - i4;
            paint.setAlpha((int) uwb.C(this.m, f9, f, f5));
            Bitmap bitmap = ndbVar.d[this.l];
            if (ndbVar.m) {
                float f10 = this.c * f9 * f * this.q * (ndbVar.M ? 0.75f + (f5 * 0.25f) : 1.0f);
                canvas.scale(f10, f10);
            }
            canvas.drawBitmap(bitmap, -(bitmap.getWidth() >> 1), -(bitmap.getHeight() >> 1), paint);
            canvas.restore();
        } else {
            f4 = f6;
            f3 = 1000.0f;
        }
        if (ndbVar.g) {
            return;
        }
        float M = (f4 / 660.0f) * an.M(4.0f);
        boolean z2 = ndbVar.f[this.l];
        float f11 = ndbVar.o;
        float min2 = z2 ? Math.min(f11, 3.5f) * 4.0f * M : M * f11;
        if (ndbVar.M) {
            long j4 = this.o;
            float i6 = 1.0f - Utilities.i((j - j4) / Math.max(1L, this.a - j4), 1.0f, 0.0f);
            min2 *= (2.2f * i6 * i6) + 0.15f;
            this.e = uwb.x(f4, f3, an.M(5.0f), this.e);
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
        i9f i9fVar;
        int abs;
        float f;
        float f2;
        float f3;
        i9f i9fVar2;
        int i;
        float f4;
        float f5;
        float f6;
        ndb ndbVar = this.t;
        int i2 = ndbVar.N;
        ArrayList arrayList = ndbVar.n;
        RectF rectF = ndbVar.a;
        if (i2 == 28) {
            i9fVar = Utilities.c;
            if (i9fVar.nextFloat() < 0.13f) {
                this.l = 0;
                abs = 0;
            } else {
                abs = (int) Math.floor((r7 * (ndbVar.d.length - 2)) + 1.0f);
                this.l = abs;
            }
        } else {
            i9fVar = Utilities.c;
            abs = Math.abs(((int) i9fVar.nextLong()) % ndbVar.d.length);
            this.l = abs;
        }
        this.a = i9fVar.nextInt(ndbVar.y * (ndbVar.f[abs] ? (short) 3 : (short) 1)) + ndbVar.x + j;
        this.o = j;
        this.p = i9fVar.nextFloat() * 6.28f;
        float f7 = 0.0f;
        this.n = 0.0f;
        float f8 = 0.6f;
        if (ndbVar.m) {
            this.c = (i9fVar.nextFloat() * 0.6f) + 0.4f;
        }
        if (ndbVar.B) {
            float abs2 = Math.abs(((int) i9fVar.nextLong()) % rectF.width()) + rectF.left;
            float abs3 = Math.abs(((int) i9fVar.nextLong()) % rectF.height()) + rectF.top;
            float f9 = 0.0f;
            int i3 = 0;
            while (i3 < 10) {
                float f10 = rectF.left;
                i9f i9fVar3 = Utilities.c;
                float f11 = f7;
                int i4 = i3;
                float abs4 = Math.abs(((int) i9fVar3.nextLong()) % rectF.width()) + f10;
                float abs5 = Math.abs(((int) i9fVar3.nextLong()) % rectF.height()) + rectF.top;
                float f12 = 2.1474836E9f;
                int i5 = 0;
                while (i5 < arrayList.size()) {
                    if (ndbVar.h) {
                        f5 = ((mdb) arrayList.get(i5)).f - abs4;
                        f4 = f8;
                        f6 = ((mdb) arrayList.get(i5)).g;
                    } else {
                        f4 = f8;
                        f5 = ((mdb) arrayList.get(i5)).d - abs4;
                        f6 = ((mdb) arrayList.get(i5)).e;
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
            if (ndbVar.I) {
                float width = rectF.width();
                float f16 = ndbVar.j;
                float z = jl4.z(width, f16, Math.abs(((int) i9fVar.nextLong()) % 1000) / 1000.0f, f16);
                float abs6 = Math.abs(((int) i9fVar.nextLong()) % 360);
                if (!ndbVar.f[this.l] || this.s) {
                    f3 = 0.0f;
                } else {
                    z = Math.min(z, an.M(10.0f));
                    f3 = an.M(30.0f) + 0.0f;
                }
                double d = z;
                double d2 = abs6;
                this.d = rectF.centerX() + 0.0f + ((float) (Math.sin(Math.toRadians(d2)) * d));
                this.e = rectF.centerY() + f3 + ndbVar.k + ((float) (Math.cos(Math.toRadians(d2)) * d));
            } else {
                this.d = Math.abs(((int) i9fVar.nextLong()) % rectF.width()) + rectF.left;
                this.e = Math.abs(((int) i9fVar.nextLong()) % rectF.height()) + rectF.top;
            }
        }
        if (ndbVar.f[this.l]) {
            this.r = Math.abs(Utilities.c.nextFloat() * 2.0f);
        }
        double radians = ndbVar.f[this.l] ? Math.toRadians(280.0f - (Utilities.c.nextFloat() * 200.0f)) : ndbVar.h ? Utilities.c.nextDouble() * 3.141592653589793d * 2.0d : Math.atan2(this.e - (rectF.centerY() + ndbVar.k), this.d - (rectF.centerX() + f));
        this.j = (float) Math.cos(radians);
        this.k = (float) Math.sin(radians);
        if (ndbVar.e[this.l]) {
            i9fVar2 = Utilities.c;
            this.m = (int) (((i9fVar2.nextInt(50) + 50) / 100.0f) * 120.0f);
        } else {
            i9fVar2 = Utilities.c;
            this.m = (int) (((i9fVar2.nextInt(50) + 50) / 100.0f) * 255.0f);
        }
        int i6 = ndbVar.N;
        if ((i6 == 6 && ((i = this.l) == 1 || i == 2)) || i6 == 9 || i6 == 3 || i6 == 7 || i6 == 24 || i6 == 11 || i6 == 22 || i6 == 4) {
            this.n = (int) (((((int) i9fVar2.nextLong()) % 100) / 100.0f) * 45.0f);
        }
        if (ndbVar.N != 101) {
            this.q = f;
        }
        if (ndbVar.h) {
            float min = (Math.min(rectF.width(), rectF.height()) * ((i9fVar2.nextFloat() * 1.2f) + f2)) / 2.0f;
            float cos = (((float) Math.cos(radians)) * min) + rectF.centerX() + 0.0f;
            this.d = cos;
            this.f = cos;
            float sin = (((float) Math.sin(radians)) * min) + rectF.centerY() + ndbVar.k;
            this.e = sin;
            this.g = sin;
        }
        this.s = false;
    }
}
