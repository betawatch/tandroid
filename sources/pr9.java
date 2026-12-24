// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class pr9 extends Drawable {
    public boolean c;
    public final Paint a = new Paint(1);
    public final gn b = new gn(new j69(this, 23), 420, a73.h, 0);
    public int d = xw7.d4;

    public pr9(int i) {
        a(i);
    }

    public final void a(int i) {
        this.a.setColor(i);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        float e = this.b.e(this.c);
        if (e <= 0.0f) {
            return;
        }
        Paint paint = this.a;
        paint.setAlpha((int) (this.d * e));
        paint.setShadowLayer(bm.M(12.0f) * e, 0.0f, bm.M(3.0f), p0c.p1(e, 805306368));
        Rect bounds = getBounds();
        float M = bm.M(8.0f) * e;
        float M2 = bm.M(0.0f) * e;
        float M3 = bm.M(12.0f) * e;
        canvas.drawRoundRect(bounds.left + M, bounds.top + M2, bounds.right - M, (bm.M(6.0f) * e) + (bounds.bottom - M2), M3, M3, paint);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.d = i;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.a.setColorFilter(colorFilter);
    }
}
