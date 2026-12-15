// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ny3 extends ky3 {
    public static final Paint e = new Paint(2);
    public static final Rect f = new Rect();
    public jy3 c;
    public boolean d;

    @Override // ky3
    public final boolean a() {
        Bitmap[][] bitmapArr = oy3.f;
        jy3 jy3Var = this.c;
        return bitmapArr[jy3Var.a][jy3Var.b] != null;
    }

    @Override // ky3
    public final void b() {
        if (a()) {
            return;
        }
        jy3 jy3Var = this.c;
        oy3.i(jy3Var.a, jy3Var.b);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds;
        boolean z = this.d;
        jy3 jy3Var = this.c;
        if (!a()) {
            oy3.i(jy3Var.a, jy3Var.b);
            Paint paint = oy3.d;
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
            int i = z2 ? oy3.c : oy3.b;
            bounds = f;
            bounds.left = centerX - (i / 2);
            bounds.right = ((z2 ? oy3.c : oy3.b) / 2) + centerX;
            bounds.top = centerY - ((z2 ? oy3.c : oy3.b) / 2);
            bounds.bottom = ((z2 ? oy3.c : oy3.b) / 2) + centerY;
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
        canvas.drawBitmap(oy3.f[jy3Var.a][jy3Var.b], (Rect) null, bounds, e);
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
