// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class czc extends Drawable {
    public final Paint a = new Paint(1);
    public final boolean b;
    public final int c;

    public czc(int i, boolean z) {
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
        float f = 0.5f * min;
        float max = Math.max(hl.M(1.0f), min * 0.22f) / 2.0f;
        canvas.drawRoundRect(exactCenterX - f, exactCenterY - max, exactCenterX + f, exactCenterY + max, max, max, paint);
        if (this.b) {
            canvas.drawRoundRect(exactCenterX - max, exactCenterY - f, exactCenterX + max, exactCenterY + f, max, max, paint);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return hl.M(20.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return hl.M(20.0f);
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
