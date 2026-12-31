// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class gz4 extends View {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public final RectF d;
    private final Path e;
    private final Path f;
    public final PathMeasure h;
    public float n;
    public boolean r;
    public float s;
    public ValueAnimator w;

    public gz4(Context context, wue wueVar) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        Paint paint3 = new Paint(1);
        this.c = paint3;
        this.d = new RectF();
        this.e = new Path();
        this.f = new Path();
        this.h = new PathMeasure();
        this.n = -1.0f;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(pm.M(1.4f));
        paint.setColor(en2.f(0.15f, ave.u0(ave.u6, wueVar), ave.u0(ave.X5, wueVar)));
        paint2.setColor(ave.u0(ave.xi, wueVar));
        paint3.setStyle(style);
        paint3.setStrokeWidth(pm.M(1.6f));
        paint3.setStrokeCap(Paint.Cap.ROUND);
        paint3.setStrokeJoin(Paint.Join.ROUND);
        paint3.setColor(ave.u0(ave.Bi, wueVar));
    }

    public final void a(boolean z, boolean z2) {
        if (this.r == z && (z2 || this.w == null)) {
            return;
        }
        this.r = z;
        ValueAnimator valueAnimator = this.w;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.w = null;
        }
        if (!z2 || !isAttachedToWindow()) {
            this.s = z ? 1.0f : 0.0f;
            invalidate();
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.s, z ? 1.0f : 0.0f);
        this.w = ofFloat;
        ofFloat.addUpdateListener(new nb4(this, (byte) 14));
        this.w.addListener(new qg4(this, (byte) 5));
        this.w.setDuration(200L);
        this.w.setInterpolator(t43.g);
        this.w.start();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        float width = getWidth();
        float height = getHeight();
        float min = Math.min(1.0f, this.s / 0.6f);
        float j = os2.j(this.s, 0.3f, 0.7f, 1.0f, 0.0f);
        RectF rectF = this.d;
        if (min < 1.0f) {
            Paint paint = this.a;
            float strokeWidth = paint.getStrokeWidth() / 2.0f;
            f = 0.6f;
            rectF.set(strokeWidth, strokeWidth, width - strokeWidth, height - strokeWidth);
            paint.setAlpha((int) ((1.0f - min) * 255.0f));
            canvas.drawRoundRect(rectF, pm.M(5.0f) - strokeWidth, pm.M(5.0f) - strokeWidth, paint);
        } else {
            f = 0.6f;
        }
        if (min > 0.0f) {
            float interpolation = (t43.k.getInterpolation(min) * 0.4f) + f;
            canvas.save();
            canvas.scale(interpolation, interpolation, width / 2.0f, height / 2.0f);
            Paint paint2 = this.b;
            paint2.setAlpha((int) (min * 255.0f));
            rectF.set(0.0f, 0.0f, width, height);
            canvas.drawRoundRect(rectF, pm.M(5.0f), pm.M(5.0f), paint2);
            canvas.restore();
        }
        if (j > 0.0f) {
            float f2 = this.n;
            PathMeasure pathMeasure = this.h;
            if (f2 != width) {
                this.n = width;
                float f3 = width / 18.0f;
                this.e.rewind();
                this.e.moveTo(4.5f * f3, 9.3f * f3);
                this.e.lineTo(7.6f * f3, 12.3f * f3);
                this.e.lineTo(13.6f * f3, f3 * 6.2f);
                pathMeasure.setPath(this.e, false);
            }
            this.f.rewind();
            pathMeasure.getSegment(0.0f, pathMeasure.getLength() * j, this.f, true);
            canvas.drawPath(this.f, this.c);
        }
    }

    public void setChecked(boolean z) {
        a(z, false);
    }
}
