// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public abstract class bu8 extends View {
    public Bitmap a;
    public final Paint b;
    public final Paint c;
    public final Paint d;
    public float e;
    public float f;
    private Path h;
    public final Rect n;
    public final RectF r;
    public int s;
    public boolean w;
    public lx2 x;
    public float y;

    public bu8(Context context, Bitmap bitmap) {
        super(context);
        Paint paint = new Paint(1);
        this.b = paint;
        Paint paint2 = new Paint(1);
        this.c = paint2;
        Paint paint3 = new Paint(1);
        this.d = paint3;
        this.e = 0.5f;
        this.f = 0.5f;
        this.h = new Path();
        this.n = new Rect();
        this.r = new RectF();
        this.a = bitmap;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(cm.M(4.0f));
        paint.setColor(-1);
        paint2.setStyle(style);
        paint2.setStrokeWidth(cm.M(1.0f));
        paint2.setColor(-1711276033);
        paint3.setStyle(style);
        paint3.setStrokeWidth(cm.M(12.0f));
    }

    public final void a(boolean z) {
        if (this.w) {
            return;
        }
        this.w = true;
        ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(150L);
        duration.setInterpolator(i83.f);
        byte b = 21;
        duration.addUpdateListener(new yk6(this, b));
        duration.addListener(new ro4(b, this, z));
        duration.start();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ((yp2) this).H.q1.e();
        this.a.recycle();
        this.a = null;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float min = Math.min(getWidth(), getHeight()) * 0.2f;
        float width = this.e * getWidth();
        float height = this.f * getHeight();
        int round = Math.round(this.e * this.a.getWidth());
        int round2 = Math.round(this.f * this.a.getHeight());
        int pixel = this.a.getPixel(Utilities.j(round, r5.getWidth() - 1, 0), Utilities.j(round2, this.a.getHeight() - 1, 0));
        this.s = pixel;
        Paint paint = this.d;
        paint.setColor(pixel);
        float f = this.y;
        if (f == 0.0f || f == 1.0f) {
            canvas.save();
        } else {
            RectF rectF = cm.P;
            rectF.set(width - min, height - min, width + min, height + min);
            canvas.saveLayerAlpha(rectF, (int) (this.y * 255.0f), 31);
        }
        float f2 = (this.y * 0.5f) + 0.5f;
        canvas.scale(f2, f2, width, height);
        this.h.rewind();
        Path path = this.h;
        Path.Direction direction = Path.Direction.CW;
        path.addCircle(width, height, min, direction);
        canvas.clipPath(this.h);
        Rect rect = this.n;
        rect.set(round - 4, round2 - 4, round + 4, round2 + 4);
        RectF rectF2 = this.r;
        rectF2.set(width - min, height - min, width + min, height + min);
        canvas.drawBitmap(this.a, rect, rectF2, (Paint) null);
        float strokeWidth = min - (paint.getStrokeWidth() / 2.0f);
        canvas.drawCircle(width, height, strokeWidth, paint);
        float strokeWidth2 = strokeWidth - (paint.getStrokeWidth() / 2.0f);
        Paint paint2 = this.b;
        float strokeWidth3 = strokeWidth2 - (paint2.getStrokeWidth() / 2.0f);
        canvas.drawCircle(width, height, strokeWidth3, paint2);
        float strokeWidth4 = strokeWidth3 - (paint2.getStrokeWidth() / 2.0f);
        this.h.rewind();
        this.h.addCircle(width, height, strokeWidth4, direction);
        canvas.clipPath(this.h);
        float f3 = (strokeWidth4 * 2.0f) / 8.0f;
        this.h.rewind();
        float f4 = -3.5f;
        for (float f5 = -3.5f; f5 < 4.5f; f5 += 1.0f) {
            float f6 = (f5 * f3) + width;
            this.h.moveTo(f6, height - strokeWidth4);
            this.h.lineTo(f6, height + strokeWidth4);
        }
        while (true) {
            Path path2 = this.h;
            if (f4 >= 4.5f) {
                canvas.drawPath(path2, this.c);
                float f7 = f3 / 2.0f;
                rectF2.set(width - f7, height - f7, width + f7, height + f7);
                canvas.drawRoundRect(rectF2, cm.M(1.0f), cm.M(1.0f), paint2);
                canvas.restore();
                return;
            }
            float f8 = (f4 * f3) + height;
            path2.moveTo(width - strokeWidth4, f8);
            this.h.lineTo(width + strokeWidth4, f8);
            f4 += 1.0f;
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i == 0 || i2 == 0 || i3 == 0 || i4 == 0 || !isLaidOut()) {
            return;
        }
        this.e = (i3 * this.e) / i;
        this.f = (i4 * this.f) / i2;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.e = motionEvent.getX() / getWidth();
            this.f = motionEvent.getY() / getHeight();
            invalidate();
            getParent().requestDisallowInterceptTouchEvent(true);
            return true;
        }
        if (actionMasked == 1) {
            a(true);
            return true;
        }
        if (actionMasked != 2) {
            if (actionMasked != 3) {
                return true;
            }
            a(false);
            return true;
        }
        this.e = motionEvent.getX() / getWidth();
        this.f = motionEvent.getY() / getHeight();
        invalidate();
        return true;
    }

    public void setColorListener(lx2 lx2Var) {
        this.x = lx2Var;
    }
}
