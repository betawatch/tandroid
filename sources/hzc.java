// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class hzc extends Drawable {
    public final Paint a;
    public final Paint b;
    private final Path c;
    private final Path d;
    private final Path e;
    public float f;
    public float g;
    public float h;
    public int i;
    public int j;
    public float k;
    public float l;
    public float m;
    public long n;
    public float o;
    public float p;
    public float q;
    public long r;
    public float s;
    public final RectF t;

    public hzc() {
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new Paint(1);
        this.c = new Path();
        this.d = new Path();
        this.e = new Path();
        this.f = Float.NaN;
        this.i = -12566464;
        this.j = -13853712;
        this.o = -45.0f;
        this.p = -45.0f;
        this.q = -45.0f;
        this.t = new RectF();
        fr1.r(paint, Paint.Style.STROKE, 1.66f);
    }

    public final void a(boolean z) {
        this.l = this.k;
        this.m = z ? 1.0f : 0.0f;
        this.n = SystemClock.uptimeMillis();
        invalidateSelf();
    }

    public final void b(int i) {
        float f = ((((((i * 90.0f) - 45.0f) - this.o) % 360.0f) + 540.0f) % 360.0f) - 180.0f;
        float f2 = Math.abs(Math.abs(f) - 180.0f) >= 1.0f ? f : 180.0f;
        float f3 = this.o;
        this.p = f3;
        this.q = f3 + f2;
        this.r = SystemClock.uptimeMillis();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        long uptimeMillis = SystemClock.uptimeMillis();
        float min = Math.min(1.0f, (uptimeMillis - this.n) / 220.0f);
        float f = this.l;
        this.k = (i83.h.getInterpolation(min) * (this.m - f)) + f;
        boolean z = min < 1.0f;
        float min2 = Math.min(1.0f, (uptimeMillis - this.r) / 420.0f);
        float f2 = this.p;
        this.o = (i83.k.getInterpolation(min2) * (this.q - f2)) + f2;
        boolean z2 = min2 >= 1.0f ? z : true;
        float exactCenterX = getBounds().exactCenterX();
        float exactCenterY = getBounds().exactCenterY();
        float f3 = this.k;
        Paint paint = this.b;
        if (f3 > 0.0f && this.s > 0.0f) {
            paint.setColor(this.j);
            paint.setAlpha((int) (this.k * 255.0f));
            canvas.drawCircle(exactCenterX, exactCenterY, this.s, paint);
        }
        int f4 = lq2.f(this.k, this.i, -1);
        float O = cm.O(22.0f) / 72.0f;
        double radians = Math.toRadians(this.o);
        float y = y40.y((float) (Math.cos(radians) * 1.4142135623730951d), 12.5f, O, exactCenterX);
        float y2 = y40.y((float) (Math.sin(radians) * 1.4142135623730951d), 17.5f, O, exactCenterY);
        float f5 = this.o;
        if (f5 != this.f || exactCenterX != this.g || exactCenterY != this.h) {
            this.f = f5;
            this.g = exactCenterX;
            this.h = exactCenterY;
            Paint paint2 = this.a;
            paint2.setStrokeWidth(4.8f * O);
            paint2.setStrokeCap(Paint.Cap.ROUND);
            float f6 = 16.5f * O;
            float f7 = 25.5f * O;
            RectF rectF = this.t;
            rectF.set(exactCenterX - f6, exactCenterY - f7, exactCenterX + f6, exactCenterY + f7);
            this.c.rewind();
            Path path = this.c;
            float f8 = 6.0f * O;
            Path.Direction direction = Path.Direction.CW;
            path.addRoundRect(rectF, f8, f8, direction);
            paint2.getFillPath(this.c, this.e);
            this.d.rewind();
            this.d.addCircle(y, y2, 16.3f * O, direction);
            this.e.op(this.d, Path.Op.DIFFERENCE);
        }
        paint.setColor(f4);
        paint.setAlpha(v18.d4);
        canvas.drawPath(this.e, paint);
        canvas.drawCircle(y, y2, O * 11.0f, paint);
        if (z2) {
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return cm.M(30.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return cm.M(30.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
