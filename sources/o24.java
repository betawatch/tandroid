// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class o24 extends l24 {
    public static final Paint e = new Paint(2);
    public static final Rect f = new Rect();
    public k24 c;
    public boolean d;

    @Override // l24
    public final boolean a() {
        Bitmap[][] bitmapArr = p24.f;
        k24 k24Var = this.c;
        return bitmapArr[k24Var.a][k24Var.b] != null;
    }

    @Override // l24
    public final void b() {
        if (a()) {
            return;
        }
        k24 k24Var = this.c;
        p24.i(k24Var.a, k24Var.b);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds;
        boolean z = this.d;
        k24 k24Var = this.c;
        if (!a()) {
            p24.i(k24Var.a, k24Var.b);
            Paint paint = p24.d;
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
            int i = z2 ? p24.c : p24.b;
            bounds = f;
            bounds.left = centerX - (i / 2);
            bounds.right = ((z2 ? p24.c : p24.b) / 2) + centerX;
            bounds.top = centerY - ((z2 ? p24.c : p24.b) / 2);
            bounds.bottom = ((z2 ? p24.c : p24.b) / 2) + centerY;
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
        canvas.drawBitmap(p24.f[k24Var.a][k24Var.b], (Rect) null, bounds, e);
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
