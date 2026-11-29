// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class tw3 extends qw3 {
    public static final Paint e = new Paint(2);
    public static final Rect f = new Rect();
    public pw3 c;
    public boolean d;

    @Override // qw3
    public final boolean a() {
        Bitmap[][] bitmapArr = uw3.f;
        pw3 pw3Var = this.c;
        return bitmapArr[pw3Var.a][pw3Var.b] != null;
    }

    @Override // qw3
    public final void b() {
        if (a()) {
            return;
        }
        pw3 pw3Var = this.c;
        uw3.i(pw3Var.a, pw3Var.b);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds;
        boolean z = this.d;
        pw3 pw3Var = this.c;
        if (!a()) {
            uw3.i(pw3Var.a, pw3Var.b);
            Paint paint = uw3.d;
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
            int i = z2 ? uw3.c : uw3.b;
            bounds = f;
            bounds.left = centerX - (i / 2);
            bounds.right = ((z2 ? uw3.c : uw3.b) / 2) + centerX;
            bounds.top = centerY - ((z2 ? uw3.c : uw3.b) / 2);
            bounds.bottom = ((z2 ? uw3.c : uw3.b) / 2) + centerY;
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
        canvas.drawBitmap(uw3.f[pw3Var.a][pw3Var.b], (Rect) null, bounds, e);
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
