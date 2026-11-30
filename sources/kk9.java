// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class kk9 extends Drawable {
    public boolean c;
    public final Paint a = new Paint(1);
    public final mm b = new mm(new j99(this, 8), 420, v43.h, 0);
    public int d = lq7.d4;

    public kk9(int i) {
        a(i);
    }

    public final void a(int i) {
        this.a.setColor(i);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        float d = this.b.d(this.c);
        if (d <= 0.0f) {
            return;
        }
        Paint paint = this.a;
        paint.setAlpha((int) (this.d * d));
        paint.setShadowLayer(hl.M(12.0f) * d, 0.0f, hl.M(3.0f), xrb.p1(d, 805306368));
        Rect bounds = getBounds();
        float M = hl.M(8.0f) * d;
        float M2 = hl.M(0.0f) * d;
        float M3 = hl.M(12.0f) * d;
        canvas.drawRoundRect(bounds.left + M, bounds.top + M2, bounds.right - M, (hl.M(6.0f) * d) + (bounds.bottom - M2), M3, M3, paint);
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
