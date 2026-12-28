// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class mz3 extends jz3 {
    public static final Paint e = new Paint(2);
    public static final Rect f = new Rect();
    public iz3 c;
    public boolean d;

    @Override // jz3
    public final boolean a() {
        Bitmap[][] bitmapArr = nz3.f;
        iz3 iz3Var = this.c;
        return bitmapArr[iz3Var.a][iz3Var.b] != null;
    }

    @Override // jz3
    public final void b() {
        if (a()) {
            return;
        }
        iz3 iz3Var = this.c;
        nz3.i(iz3Var.a, iz3Var.b);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds;
        boolean z = this.d;
        iz3 iz3Var = this.c;
        if (!a()) {
            nz3.i(iz3Var.a, iz3Var.b);
            Paint paint = nz3.d;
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
            int i = z2 ? nz3.c : nz3.b;
            bounds = f;
            bounds.left = centerX - (i / 2);
            bounds.right = ((z2 ? nz3.c : nz3.b) / 2) + centerX;
            bounds.top = centerY - ((z2 ? nz3.c : nz3.b) / 2);
            bounds.bottom = ((z2 ? nz3.c : nz3.b) / 2) + centerY;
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
        canvas.drawBitmap(nz3.f[iz3Var.a][iz3Var.b], (Rect) null, bounds, e);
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
