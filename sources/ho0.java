// default package

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ho0 {
    public int d;
    public boolean e;
    public int f;
    public float i;
    public float j;
    public float o;
    public float p;
    public float q;
    public float r;
    public float t;
    public float u;
    public float v;
    public float w;
    public long x;
    public final Rect a = new Rect();
    public final float[] b = new float[8];
    public final float[] c = new float[8];
    public float g = 0.75f;
    public final float h = 1.5f;
    final Path k = new Path();
    public boolean l = true;
    public final Rect m = new Rect();
    public int n = -1;
    public final RectF s = new RectF();
    public final Matrix y = new Matrix();
    public final RectF z = new RectF();
    public final float[] A = new float[4];

    public static long f(int i, long j) {
        return (j ^ i) * 1099511628211L;
    }

    public final void a() {
        float width;
        float height;
        float[] fArr;
        float f;
        float f2;
        float[] fArr2 = this.b;
        this.l = ylf.a(fArr2);
        Rect rect = this.a;
        Rect rect2 = this.m;
        rect2.set(rect);
        int i = this.d;
        rect2.inset(i, i);
        RectF rectF = this.s;
        rectF.set(rect2);
        this.k.rewind();
        if (e()) {
            int i2 = this.n;
            boolean z = i2 == 0 || i2 == 2;
            if (i2 == 0) {
                rectF.left += this.p;
            } else if (i2 == 1) {
                rectF.top += this.p;
            } else if (i2 != 2) {
                rectF.bottom -= this.p;
            } else {
                rectF.right -= this.p;
            }
            if (z) {
                width = rectF.height();
                height = rectF.width();
            } else {
                width = rectF.width();
                height = rectF.height();
            }
            int i3 = this.n;
            int i4 = i3 != 0 ? i3 != 1 ? i3 != 2 ? 2 : 1 : 0 : 3;
            float max = Math.max(0.0f, Math.min(width, height) / 2.0f);
            int i5 = 0;
            while (true) {
                fArr = this.A;
                if (i5 >= 4) {
                    break;
                }
                fArr[i5] = Math.min(fArr2[((i4 + i5) % 4) << 1], max);
                i5++;
            }
            float f3 = fArr[0];
            float f4 = fArr[1];
            float f5 = fArr[2];
            float f6 = fArr[3];
            float f7 = this.p;
            float min = Math.min(this.q, f7);
            float f8 = this.r;
            float f9 = xyb.f(min, f8, 0.41421354f, f7);
            this.u = f9;
            int i6 = this.n;
            if (i6 == 0) {
                f = rectF.bottom;
                f2 = this.o;
            } else if (i6 == 1) {
                f = this.o;
                f2 = rectF.left;
            } else if (i6 != 2) {
                f = rectF.right;
                f2 = this.o;
            } else {
                f = this.o;
                f2 = rectF.top;
            }
            float f10 = f - f2;
            float f11 = f3 + f9;
            float f12 = width - f4;
            float f13 = f12 - f9;
            float a = f11 <= f13 ? qhf.a(f10, f11, f13) : width / 2.0f;
            this.t = a;
            this.v = a - f3;
            this.w = f12 - a;
            this.k.moveTo(f3, 0.0f);
            float f14 = this.u;
            float f15 = a - f14;
            float f16 = f15 - f8;
            float f17 = width;
            float f18 = f8 * (-2.0f);
            float f19 = a;
            float f20 = f15 + f8;
            RectF rectF2 = this.z;
            rectF2.set(f16, f18, f20, 0.0f);
            float f21 = height;
            this.k.arcTo(rectF2, 90.0f, -45.0f, false);
            float f22 = -f7;
            rectF2.set(f19 - min, f22, f19 + min, (min * 2.0f) + f22);
            this.k.arcTo(rectF2, 225.0f, 90.0f, false);
            float f23 = f19 + f14;
            rectF2.set(f23 - f8, f18, f23 + f8, 0.0f);
            this.k.arcTo(rectF2, 135.0f, -45.0f, false);
            b(f17 - (f4 * 2.0f), 0.0f, f4, 270.0f);
            float f24 = f5 * 2.0f;
            b(f17 - f24, f21 - f24, f5, 0.0f);
            b(0.0f, f21 - (f6 * 2.0f), f6, 90.0f);
            b(0.0f, 0.0f, f3, 180.0f);
            int i7 = this.n;
            Matrix matrix = this.y;
            if (i7 == 0) {
                matrix.setRotate(-90.0f);
                matrix.postTranslate(rectF.left, rectF.bottom);
            } else if (i7 == 1) {
                matrix.setTranslate(rectF.left, rectF.top);
            } else if (i7 != 2) {
                matrix.setRotate(180.0f);
                matrix.postTranslate(rectF.right, rectF.bottom);
            } else {
                matrix.setRotate(90.0f);
                matrix.postTranslate(rectF.right, rectF.top);
            }
            this.k.transform(matrix);
            long f25 = f(Math.round(f8 * 4.0f), f(Math.round(min * 4.0f), f(Math.round(f7 * 4.0f), f(Math.round(f19 * 4.0f), f(Math.round(f21 * 4.0f), f(Math.round(f17 * 4.0f), f(this.n, -3750763034362895579L)))))));
            for (float f26 : fArr) {
                f25 = f(Math.round(f26 * 4.0f), f25);
            }
            this.x = f(Math.round((rectF.top - rect2.top) * 4.0f), f(Math.round((rectF.left - rect2.left) * 4.0f), f25));
        } else {
            this.k.addRoundRect(rect2.left, rect2.top, rect2.right, rect2.bottom, fArr2, Path.Direction.CW);
        }
        this.k.close();
    }

    public final void b(float f, float f2, float f3, float f4) {
        if (f3 <= 0.0f) {
            this.k.lineTo(f, f2);
            return;
        }
        float f5 = f3 * 2.0f;
        RectF rectF = this.z;
        rectF.set(f, f2, f + f5, f5 + f2);
        this.k.arcTo(rectF, f4, 90.0f, false);
    }

    public final void c(Canvas canvas, Paint paint) {
        if (!this.l || e()) {
            canvas.drawPath(this.k, paint);
            return;
        }
        Rect rect = this.m;
        float f = rect.left;
        float f2 = rect.top;
        float f3 = rect.right;
        float f4 = rect.bottom;
        float f5 = this.b[0];
        canvas.drawRoundRect(f, f2, f3, f4, f5, f5, paint);
    }

    public final void d(Canvas canvas, Paint paint, boolean z) {
        if (!z || e()) {
            c(canvas, paint);
            return;
        }
        Rect rect = this.m;
        float f = rect.top;
        float[] fArr = this.b;
        float a = qhf.a((fArr[0] * 2.0f) + f, f, rect.bottom);
        canvas.save();
        Rect rect2 = this.a;
        canvas.clipRect(rect2.left, rect2.top, rect2.right, a);
        float f2 = rect.left;
        float f3 = rect.top;
        float f4 = rect.right;
        float f5 = fArr[0];
        canvas.drawRoundRect(f2, f3, f4, a, f5, f5, paint);
        canvas.restore();
    }

    public final boolean e() {
        return this.n != -1 && this.p > 0.0f;
    }
}
