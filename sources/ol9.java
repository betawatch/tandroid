// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final class ol9 extends Drawable {
    public boolean c;
    public final Paint a = new Paint(1);
    public final lm b = new lm(new v89(this, 12), 420, q53.h, 0);
    public int d = or7.d4;

    public ol9(int i) {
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
        paint.setShadowLayer(gl.M(12.0f) * d, 0.0f, gl.M(3.0f), etb.p1(d, 805306368));
        Rect bounds = getBounds();
        float M = gl.M(8.0f) * d;
        float M2 = gl.M(0.0f) * d;
        float M3 = gl.M(12.0f) * d;
        canvas.drawRoundRect(bounds.left + M, bounds.top + M2, bounds.right - M, (gl.M(6.0f) * d) + (bounds.bottom - M2), M3, M3, paint);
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
