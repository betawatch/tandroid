// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final class g0d extends Drawable {
    public final Paint a = new Paint(1);
    public final boolean b;
    public final int c;

    public g0d(int i, boolean z) {
        this.b = z;
        this.c = i;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        float exactCenterX = bounds.exactCenterX();
        float exactCenterY = bounds.exactCenterY();
        float min = Math.min(bounds.width(), bounds.height()) / 2.0f;
        Paint paint = this.a;
        paint.setColor(-1);
        canvas.drawCircle(exactCenterX, exactCenterY, min, paint);
        paint.setColor(this.c);
        float f = 0.5927778f * min;
        float f2 = min * 0.14833334f;
        canvas.drawRoundRect(exactCenterX - f, exactCenterY - f2, exactCenterX + f, exactCenterY + f2, f2, f2, paint);
        if (this.b) {
            canvas.drawRoundRect(exactCenterX - f2, exactCenterY - f, exactCenterX + f2, exactCenterY + f, f2, f2, paint);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return gl.M(18.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return gl.M(18.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.a.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
