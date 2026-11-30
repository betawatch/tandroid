// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class aw3 extends xv3 {
    public static final Paint e = new Paint(2);
    public static final Rect f = new Rect();
    public wv3 c;
    public boolean d;

    @Override // xv3
    public final boolean a() {
        Bitmap[][] bitmapArr = bw3.f;
        wv3 wv3Var = this.c;
        return bitmapArr[wv3Var.a][wv3Var.b] != null;
    }

    @Override // xv3
    public final void b() {
        if (a()) {
            return;
        }
        wv3 wv3Var = this.c;
        bw3.i(wv3Var.a, wv3Var.b);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds;
        boolean z = this.d;
        wv3 wv3Var = this.c;
        if (!a()) {
            bw3.i(wv3Var.a, wv3Var.b);
            Paint paint = bw3.d;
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
            int i = z2 ? bw3.c : bw3.b;
            bounds = f;
            bounds.left = centerX - (i / 2);
            bounds.right = ((z2 ? bw3.c : bw3.b) / 2) + centerX;
            bounds.top = centerY - ((z2 ? bw3.c : bw3.b) / 2);
            bounds.bottom = ((z2 ? bw3.c : bw3.b) / 2) + centerY;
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
        canvas.drawBitmap(bw3.f[wv3Var.a][wv3Var.b], (Rect) null, bounds, e);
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
