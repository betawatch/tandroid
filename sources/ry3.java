// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class ry3 extends oy3 {
    public static final Paint e = new Paint(2);
    public static final Rect f = new Rect();
    public ny3 c;
    public boolean d;

    @Override // oy3
    public final boolean a() {
        Bitmap[][] bitmapArr = sy3.f;
        ny3 ny3Var = this.c;
        return bitmapArr[ny3Var.a][ny3Var.b] != null;
    }

    @Override // oy3
    public final void b() {
        if (a()) {
            return;
        }
        ny3 ny3Var = this.c;
        sy3.i(ny3Var.a, ny3Var.b);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds;
        boolean z = this.d;
        ny3 ny3Var = this.c;
        if (!a()) {
            sy3.i(ny3Var.a, ny3Var.b);
            Paint paint = sy3.d;
            paint.setColor(this.b);
            Rect bounds2 = getBounds();
            canvas.drawCircle(bounds2.centerX(), bounds2.centerY(), bounds2.width() * 0.4f, paint);
            return;
        }
        if (this.a) {
            Rect bounds3 = getBounds();
            int centerX = bounds3.centerX();
            int centerY = bounds3.centerY();
            boolean z2 = this.a;
            int i = z2 ? sy3.c : sy3.b;
            bounds = f;
            bounds.left = centerX - (i / 2);
            bounds.right = ((z2 ? sy3.c : sy3.b) / 2) + centerX;
            bounds.top = centerY - ((z2 ? sy3.c : sy3.b) / 2);
            bounds.bottom = ((z2 ? sy3.c : sy3.b) / 2) + centerY;
        } else {
            bounds = getBounds();
        }
        if (canvas.quickReject(bounds.left, bounds.top, bounds.right, bounds.bottom, Canvas.EdgeType.AA)) {
            return;
        }
        if (z) {
            canvas.save();
            canvas.scale(-1.0f, 1.0f, bounds.centerX(), bounds.centerY());
        }
        canvas.drawBitmap(sy3.f[ny3Var.a][ny3Var.b], (Rect) null, bounds, e);
        if (z) {
            canvas.restore();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        e.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
