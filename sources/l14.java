// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class l14 extends i14 {
    public static final Paint e = new Paint(2);
    public static final Rect f = new Rect();
    public h14 c;
    public boolean d;

    @Override // i14
    public final boolean a() {
        Bitmap[][] bitmapArr = m14.f;
        h14 h14Var = this.c;
        return bitmapArr[h14Var.a][h14Var.b] != null;
    }

    @Override // i14
    public final void b() {
        if (a()) {
            return;
        }
        h14 h14Var = this.c;
        m14.i(h14Var.a, h14Var.b);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds;
        boolean z = this.d;
        h14 h14Var = this.c;
        if (!a()) {
            m14.i(h14Var.a, h14Var.b);
            Paint paint = m14.d;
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
            int i = z2 ? m14.c : m14.b;
            bounds = f;
            bounds.left = centerX - (i / 2);
            bounds.right = ((z2 ? m14.c : m14.b) / 2) + centerX;
            bounds.top = centerY - ((z2 ? m14.c : m14.b) / 2);
            bounds.bottom = ((z2 ? m14.c : m14.b) / 2) + centerY;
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
        canvas.drawBitmap(m14.f[h14Var.a][h14Var.b], (Rect) null, bounds, e);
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
