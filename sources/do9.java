// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RectF;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class do9 extends FrameLayout {
    public float H;
    public final Paint a;
    public final pa5 b;
    public final RectF c;
    public float d;
    public float e;
    public float f;
    public final Paint h;
    public float n;
    public boolean r;
    public float[] s;
    private final Path w;
    public final PathMeasure x;
    private final Path y;

    public do9(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        pa5 pa5Var = new pa5(this, (byte) 2);
        this.b = pa5Var;
        this.c = new RectF();
        this.f = 1.0f;
        Paint paint2 = new Paint(1);
        this.h = paint2;
        this.w = new Path();
        this.x = new PathMeasure();
        this.y = new Path();
        this.H = 1.0f;
        a(paint, 0.2f);
        a(pa5Var, 1.0f);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeWidth(pm.O(1.5f) + pm.M(4.0f));
        setWillNotDraw(false);
    }

    public static void a(Paint paint, float f) {
        paint.setColor(-1);
        paint.setAlpha(Math.round(f * 255.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(pm.M(4.0f));
        paint.setStrokeCap(Paint.Cap.ROUND);
    }

    public final void b(Canvas canvas) {
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        float min = (Math.min(getWidth(), getHeight()) / 2.0f) - this.e;
        float M = pm.M(20.0f) + min + pm.M(2.0f);
        float degrees = (float) Math.toDegrees(pm.M(120.0f) / M);
        float max = Math.max(0.0f, Math.min(1.0f, this.f)) * degrees;
        if (max > 0.01f) {
            float[] fArr = this.s;
            pa5 pa5Var = this.b;
            Paint paint = this.a;
            Paint paint2 = this.h;
            if (fArr == null) {
                RectF rectF = this.c;
                rectF.set(width - M, height - M, width + M, height + M);
                int alpha = pa5Var.getAlpha();
                paint2.setColor(-16777216);
                paint2.setAlpha(this.r ? 0 : Math.round(alpha * 0.06f));
                float f = max / 2.0f;
                float f2 = f + 90.0f;
                float f3 = -max;
                canvas.drawArc(rectF, f2, f3, false, paint2);
                paint.setAlpha(Math.round(((this.r ? 0.3f : 0.25f) - (this.n * 0.1f)) * alpha));
                canvas.drawArc(rectF, f2, f3, false, paint);
                float f4 = this.d * degrees;
                float f5 = (degrees / 2.0f) + 90.0f;
                float min2 = Math.min(f2, f5);
                float max2 = min2 - Math.max(90.0f - f, f5 - f4);
                if (max2 > 0.01f) {
                    canvas.drawArc(rectF, min2, -max2, false, pa5Var);
                    return;
                }
                return;
            }
            float M2 = pm.M(2.0f) + pm.M(20.0f);
            float f6 = degrees / 2.0f;
            float f7 = f6 + 90.0f;
            float f8 = 90.0f - f6;
            this.w.rewind();
            int i = 0;
            while (i <= 48) {
                float f9 = width;
                float f10 = tm6.f(f8 - f7, i, 48.0f, f7);
                float f11 = height;
                float f12 = min;
                double radians = Math.toRadians(f10);
                int length = fArr.length;
                float f13 = length * ((((f10 % 360.0f) + 360.0f) % 360.0f) / 360.0f);
                int i2 = (int) f13;
                int i3 = i2 % length;
                int i4 = (i3 + 1) % length;
                float f14 = fArr[i3];
                float f15 = ((((fArr[i4] - f14) * (f13 - i2)) + f14) * f12) + M2;
                float cos = (((float) Math.cos(radians)) * f15) + f9;
                float sin = (((float) Math.sin(radians)) * f15) + f11;
                Path path = this.w;
                if (i == 0) {
                    path.moveTo(cos, sin);
                } else {
                    path.lineTo(cos, sin);
                }
                i++;
                height = f11;
                min = f12;
                width = f9;
            }
            Path path2 = this.w;
            PathMeasure pathMeasure = this.x;
            pathMeasure.setPath(path2, false);
            float length2 = pathMeasure.getLength();
            float f16 = (max * 0.5f) / degrees;
            float f17 = 0.5f - f16;
            float f18 = f16 + 0.5f;
            int alpha2 = pa5Var.getAlpha();
            this.y.rewind();
            float f19 = length2 * f17;
            pathMeasure.getSegment(f19, length2 * f18, this.y, true);
            paint2.setColor(-16777216);
            paint2.setAlpha(this.r ? 0 : Math.round(alpha2 * 0.06f));
            canvas.drawPath(this.y, paint2);
            paint.setAlpha(Math.round(((this.r ? 0.3f : 0.25f) - (this.n * 0.1f)) * alpha2));
            canvas.drawPath(this.y, paint);
            float min3 = Math.min(f18, Math.max(f17, this.d));
            if (min3 > f17) {
                this.y.rewind();
                pathMeasure.getSegment(f19, length2 * min3, this.y, true);
                canvas.drawPath(this.y, pa5Var);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        float f = this.H;
        if (f <= 0.004f) {
            return;
        }
        if (f >= 1.0f) {
            b(canvas);
            return;
        }
        int saveLayerAlpha = canvas.saveLayerAlpha(0.0f, getHeight() / 2.0f, getWidth(), getHeight(), Math.round(this.H * 255.0f));
        b(canvas);
        canvas.restoreToCount(saveLayerAlpha);
    }

    public Paint getPaint() {
        return this.b;
    }

    public void setArcFade(float f) {
        if (this.H == f) {
            return;
        }
        this.H = f;
        invalidate();
    }

    public void setArcInset(float f) {
        this.e = f;
        invalidate();
    }

    public void setArcReveal(float f) {
        if (this.f == f) {
            return;
        }
        this.f = f;
        invalidate();
    }

    public void setDayTheme(boolean z) {
        if (this.r == z) {
            return;
        }
        this.r = z;
        invalidate();
    }

    public void setFlashK(float f) {
        if (this.n == f) {
            return;
        }
        this.n = f;
        int f2 = im2.f(f, -1, -16777216);
        pa5 pa5Var = this.b;
        pa5Var.setColor(Color.argb(pa5Var.getAlpha(), Color.red(f2), Color.green(f2), Color.blue(f2)));
        Paint paint = this.a;
        paint.setColor(Color.argb(paint.getAlpha(), Color.red(f2), Color.green(f2), Color.blue(f2)));
        invalidate();
    }

    public void setProgress(float f) {
        float max = Math.max(0.0f, Math.min(1.0f, f));
        if (this.d == max) {
            return;
        }
        this.d = max;
        invalidate();
    }

    public void setShapeRadii(float[] fArr) {
        this.s = fArr;
        invalidate();
    }
}
