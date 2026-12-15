// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class dd4 extends View {
    public boolean a;
    public boolean b;
    public long c;
    public long d;
    public final rxb e;
    public final Paint f;
    public final Paint h;
    public final RectF n;
    private final Path r;
    public long s;
    public float w;
    public static final f73 x = new f73(0.4d, 0.0d, 0.2d, 1.0d);
    public static final float[] y = {69.1f, 53.9f, 89.5f, 41.6f};
    public static final float[] E = {35.0f, 74.4f, 123.7f, 21.1f};

    public dd4(rxb rxbVar, Context context, boolean z) {
        super(context);
        this.d = -1L;
        this.f = new Paint(1);
        this.h = new Paint(1);
        this.n = new RectF();
        this.r = new Path();
        this.s = SystemClock.uptimeMillis();
        this.w = 1.0f;
        this.a = z;
        this.e = rxbVar;
        setLayoutParams(new ViewGroup.LayoutParams(bm.M(143.0f), bm.M(86.0f)));
        setImportantForAccessibility(2);
    }

    public static float c(float f, float f2, float f3) {
        return go4.z(f2, f, f3, f);
    }

    public static float d(float f) {
        return bm.O(f * 0.9f);
    }

    public static float e(float f, float f2, float f3) {
        return zu2.g(f, f2, f3, 1.0f, 0.0f);
    }

    public final void a(Canvas canvas, int i, float f, float f2, float f3, float f4, float f5, float f6) {
        if (f <= 0.0f || f4 <= 0.0f || f5 <= 0.0f) {
            return;
        }
        int p1 = vxb.p1(f, i);
        Paint paint = this.f;
        paint.setColor(p1);
        float d = d(f2);
        float d2 = d(f3);
        float d3 = d(f2 + f4);
        float d4 = d(f3 + f5);
        RectF rectF = this.n;
        rectF.set(d, d2, d3, d4);
        canvas.drawRoundRect(rectF, d(f6), d(f6), paint);
    }

    public final void b(Canvas canvas, boolean z, long j, long j2) {
        float f;
        boolean z2;
        float f2;
        float f3;
        int i;
        float f4;
        float f5;
        float[] fArr;
        float f6;
        int i2;
        float f7;
        dd4 dd4Var = this;
        Canvas canvas2 = canvas;
        float f8 = (j2 - j) % 3200;
        boolean z3 = f8 < 1500.0f;
        boolean z4 = z3 == z;
        float f9 = (z3 ? f8 : f8 - 1500.0f) + 567.0f;
        float f10 = f8 - 1500.0f;
        int u0 = vxb.u0(vxb.xi, dd4Var.e);
        float width = dd4Var.getWidth();
        float height = dd4Var.getHeight();
        RectF rectF = dd4Var.n;
        rectF.set(0.0f, 0.0f, width, height);
        float f11 = dd4Var.w;
        float interpolation = x.getInterpolation(z3 ? e(f9, 1033.0f, 633.0f) : e(f10, 440.0f, 250.0f));
        float f12 = z4 ? interpolation : 1.0f - interpolation;
        canvas2.save();
        dd4Var.r.rewind();
        dd4Var.r.addRoundRect(rectF, d(18.0f), d(18.0f), Path.Direction.CW);
        canvas2.clipPath(dd4Var.r);
        if (f11 > 0.0f) {
            float f13 = f12 * 60.0f;
            float f14 = (1.0f - f12) * f11;
            i = u0;
            float f15 = f14 * 0.47f;
            float f16 = f12;
            f2 = 0.0f;
            f3 = interpolation;
            dd4Var.a(canvas2, i, f15, 9.7f, 10.3f - f13, 7.3f, 7.3f, 3.65f);
            float f17 = f14 * 0.35f;
            a(canvas, i, f17, 19.7f, 12.0f - f13, 34.3f, 4.3f, 2.15f);
            float f18 = f14 * 0.2f;
            a(canvas, i, f18, 10.0f, 20.0f - f13, 107.3f, 3.3f, 1.65f);
            a(canvas, i, f18, 10.0f, 26.0f - f13, 83.7f, 3.3f, 1.65f);
            f = 1.0f;
            a(canvas, i, f14 * 0.275f, 127.3f, 10.0f - f13, 22.0f, 22.0f, 5.3f);
            float f19 = f14 * 0.153f;
            a(canvas, i, f19, 10.0f, 35.0f - f13, 139.0f, 0.5f, 0.0f);
            a(canvas, i, f19, 10.0f, f13 + 62.7f, 139.0f, 0.5f, 0.0f);
            a(canvas, i, f15, 9.7f, f13 + 66.0f, 7.3f, 7.3f, 3.65f);
            a(canvas, i, f17, 19.7f, f13 + 67.7f, 40.3f, 4.3f, 2.15f);
            a(canvas, i, f18, 10.0f, f13 + 75.7f, 129.3f, 3.7f, 1.85f);
            a(canvas, i, f18, 10.0f, f13 + 81.7f, 99.7f, 3.3f, 1.65f);
            float c = c(7.3f, 14.3f, f16);
            a(canvas, i, f11 * 0.47f, 9.7f, c(38.0f, 7.7f, f16), c, c, c / 2.0f);
            float c2 = c(4.3f, 5.3f, f16);
            a(canvas, i, f11 * 0.35f, c(19.7f, 29.7f, f16), c(39.7f, 10.7f, f16), c(34.3f, 46.0f, f16), c2, c2 / 2.0f);
            float c3 = c(3.7f, 4.7f, f16);
            float f20 = f11 * 0.2f;
            float f21 = c3 / 2.0f;
            z2 = z3;
            a(canvas, i, f20, c(10.0f, 30.0f, f16), c(47.7f, 21.0f, f16), c(107.7f, 117.3f, f16), c3, f21);
            a(canvas, i, f20, c(10.0f, 30.0f, f16), c(53.7f, 28.7f, f16), c(83.7f, 111.3f, f16), c3, f21);
            a(canvas, i, f20 * f16, c(10.0f, 30.0f, f16), c(53.7f, 36.7f, f16), c(83.7f, 79.7f, f16), c3, f21);
            dd4Var = this;
            canvas2 = canvas;
            dd4Var.a(canvas2, i, f11 * 0.275f, c(127.3f, 29.7f, f16), c(37.7f, 46.7f, f16), c(22.0f, 100.0f, f16), c(22.0f, 41.0f, f16), c(5.3f, 7.3f, f16));
        } else {
            f = 1.0f;
            z2 = z3;
            f2 = 0.0f;
            f3 = interpolation;
            i = u0;
        }
        canvas2.restore();
        float interpolation2 = f73.g.getInterpolation(e(f9, 567.0f, 200.0f));
        float e = e(f9, 600.0f, 400.0f);
        float e2 = e(f9, 1733.0f, 150.0f);
        float e3 = f - e(f9, 1733.0f, 233.0f);
        if (!z2 || interpolation2 <= f2 || e2 >= f) {
            return;
        }
        float[] fArr2 = E;
        float[] fArr3 = y;
        if (!z4) {
            fArr3 = fArr2;
            fArr2 = fArr3;
        }
        int i3 = 0;
        while (i3 < 2) {
            int i4 = i3 << 1;
            float f22 = fArr3[i4];
            int i5 = i4 + 1;
            float f23 = fArr3[i5];
            float c4 = c(f22, fArr2[i4], f3);
            float c5 = c(f23, fArr2[i5], f3);
            float f24 = e3;
            float[] fArr4 = fArr2;
            float f25 = interpolation2;
            float f26 = c4c.f(e2, 0.15f, f, c(6.7f, 9.6f, interpolation2));
            Paint paint = dd4Var.f;
            if (e <= f2 || e >= f) {
                f4 = e2;
                f5 = f26;
                fArr = fArr3;
            } else {
                paint.setColor(vxb.p1(dd4Var.w * (f - e) * 0.22f, i));
                f4 = e2;
                f5 = f26;
                fArr = fArr3;
                canvas2.drawCircle(d(c4), d(c5), d(c(1.2f, 1.65f, e) * 9.6f), paint);
            }
            float f27 = (1.0f - f4) * f25 * dd4Var.w;
            if (f27 <= f2) {
                f6 = e;
                i2 = i3;
                f = 1.0f;
            } else {
                float f28 = c4 - f22;
                f6 = e;
                float f29 = c5 - f23;
                float hypot = (float) Math.hypot(f28, f29);
                f = 1.0f;
                rectF.set(d((Math.min(f22, c4) - f5) - 1.0f), d((Math.min(f23, c5) - f5) - 1.0f), d(Math.max(f22, c4) + f5 + 1.0f), d(Math.max(f23, c5) + f5 + 1.0f));
                int saveLayerAlpha = canvas2.saveLayerAlpha(rectF, Math.round(f27 * 255.0f));
                if (hypot <= 0.5f || f24 <= f2) {
                    i2 = i3;
                    f7 = c4;
                } else {
                    float f30 = f28 / hypot;
                    float f31 = f29 / hypot;
                    float f32 = hypot + f22;
                    LinearGradient linearGradient = new LinearGradient(d(f22), d(f23), d(f32), d(f23), vxb.p1(f2, i), vxb.p1(f24 * 0.45f, i), Shader.TileMode.CLAMP);
                    Paint paint2 = dd4Var.h;
                    paint2.setShader(linearGradient);
                    canvas2.save();
                    i2 = i3;
                    f7 = c4;
                    canvas2.rotate((float) Math.toDegrees(Math.atan2(f31, f30)), d(f22), d(f23));
                    rectF.set(d(f22), d(f23 - f5), d(f32), d(f23 + f5));
                    canvas2.drawRoundRect(rectF, d(f5), d(f5), paint2);
                    canvas2.restore();
                }
                paint.setColor(i);
                canvas2.drawCircle(d(f7), d(c5), d(f5), paint);
                canvas2.restoreToCount(saveLayerAlpha);
            }
            i3 = i2 + 1;
            e3 = f24;
            fArr2 = fArr4;
            e = f6;
            interpolation2 = f25;
            e2 = f4;
            fArr3 = fArr;
            f2 = 0.0f;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        dd4 dd4Var;
        Canvas canvas2;
        long uptimeMillis = SystemClock.uptimeMillis();
        float min = this.d < 0 ? 1.0f : Math.min(1.0f, (uptimeMillis - r0) / 250.0f);
        if (min >= 1.0f) {
            this.d = -1L;
        }
        int u0 = vxb.u0(vxb.xi, this.e);
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.n;
        rectF.set(0.0f, 0.0f, width, height);
        int p1 = vxb.p1(0.106f, u0);
        Paint paint = this.f;
        paint.setColor(p1);
        canvas.drawRoundRect(rectF, d(18.0f), d(18.0f), paint);
        if (min < 1.0f) {
            this.w = 1.0f - min;
            dd4Var = this;
            canvas2 = canvas;
            dd4Var.b(canvas2, this.b, this.c, uptimeMillis);
        } else {
            dd4Var = this;
            canvas2 = canvas;
        }
        dd4Var.w = min;
        dd4Var.b(canvas2, dd4Var.a, dd4Var.s, uptimeMillis);
        dd4Var.w = 1.0f;
        dd4Var.invalidate();
    }
}
