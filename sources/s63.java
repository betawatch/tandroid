// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class s63 extends Drawable {
    public final Drawable a;
    public final RectF b = new RectF();
    public final Paint c;
    public final Paint d;
    public int e;
    public final int f;
    public float g;
    public boolean h;
    public float i;
    public float j;
    public float k;
    public ColorFilter l;

    public s63(Context context, int i) {
        Paint paint = new Paint(1);
        this.c = paint;
        Paint paint2 = new Paint(1);
        this.d = paint2;
        this.a = context.getDrawable(i);
        this.f = -1;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(bm.O(1.7f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint2.setColor(-16777216);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        paint2.setStyle(style);
        paint2.setStrokeWidth(bm.O(2.5f));
    }

    public final void a(boolean z, boolean z2) {
        if (this.h != z) {
            this.h = z;
            if (z2) {
                this.g = z ? 0.0f : 1.0f;
            } else {
                this.g = z ? 1.0f : 0.0f;
            }
            invalidateSelf();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x003b  */
    @Override // android.graphics.drawable.Drawable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void draw(Canvas canvas) {
        int t0;
        int i;
        boolean z = this.h;
        if (z) {
            float f = this.g;
            if (f != 1.0f) {
                this.g = f + 0.10666667f;
                invalidateSelf();
                if (this.g > 1.0f) {
                    this.g = 1.0f;
                }
                int i2 = this.f;
                t0 = i2 >= 0 ? -1 : p0c.t0(i2);
                i = this.e;
                Drawable drawable = this.a;
                Paint paint = this.c;
                if (i != t0) {
                    this.e = t0;
                    paint.setColor(t0);
                    if (this.l == null) {
                        drawable.setColorFilter(new PorterDuffColorFilter(t0, PorterDuff.Mode.MULTIPLY));
                    }
                }
                if (this.g != 0.0f) {
                    drawable.draw(canvas);
                    return;
                }
                Rect bounds = drawable.getBounds();
                RectF rectF = this.b;
                rectF.set(bounds);
                canvas.saveLayerAlpha(rectF, xw7.d4, 31);
                drawable.draw(canvas);
                float O = bm.O(4.5f) + rectF.left + this.i + this.j;
                float O2 = ((bm.O(4.5f) + rectF.top) - bm.M(1.0f)) + this.j;
                float M = ((rectF.right - bm.M(3.0f)) + this.i) - this.k;
                float M2 = ((rectF.bottom - bm.M(1.0f)) - bm.M(3.0f)) - this.k;
                boolean z2 = this.h;
                float f2 = this.g;
                if (z2) {
                    M = ho4.z(M, O, f2, O);
                    M2 = ho4.z(M2, O2, f2, O2);
                } else {
                    O = ho4.z(1.0f, f2, M - O, O);
                    O2 = ho4.z(1.0f, f2, M2 - O2, O2);
                }
                float f3 = M2;
                float f4 = O2;
                float f5 = M;
                float strokeWidth = f4 - paint.getStrokeWidth();
                float strokeWidth2 = f3 - paint.getStrokeWidth();
                Paint paint2 = this.d;
                float f6 = O;
                canvas.drawLine(f6, strokeWidth, f5, strokeWidth2, paint2);
                float strokeWidth3 = ((paint2.getStrokeWidth() - paint.getStrokeWidth()) / 2.0f) + 1.0f;
                canvas.drawLine(f6, f4 - strokeWidth3, f5, f3 - strokeWidth3, paint2);
                canvas.drawLine(f6, f4, f5, f3, paint);
                canvas.restore();
                return;
            }
        }
        if (!z) {
            float f7 = this.g;
            if (f7 != 0.0f) {
                this.g = f7 - 0.10666667f;
                invalidateSelf();
                if (this.g < 0.0f) {
                    this.g = 0.0f;
                }
            }
        }
        int i22 = this.f;
        if (i22 >= 0) {
        }
        i = this.e;
        Drawable drawable2 = this.a;
        Paint paint3 = this.c;
        if (i != t0) {
        }
        if (this.g != 0.0f) {
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.a.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.a.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setBounds(int i, int i2, int i3, int i4) {
        super.setBounds(i, i2, i3, i4);
        this.a.setBounds(i, i2, i3, i4);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        if (this.f >= 0) {
            return;
        }
        this.l = colorFilter;
        this.a.setColorFilter(colorFilter);
        this.c.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
    }
}
