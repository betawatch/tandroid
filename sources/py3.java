// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class py3 extends my3 {
    public static final Paint e = new Paint(2);
    public static final Rect f = new Rect();
    public ly3 c;
    public boolean d;

    @Override // my3
    public final boolean a() {
        Bitmap[][] bitmapArr = qy3.f;
        ly3 ly3Var = this.c;
        return bitmapArr[ly3Var.a][ly3Var.b] != null;
    }

    @Override // my3
    public final void b() {
        if (a()) {
            return;
        }
        ly3 ly3Var = this.c;
        qy3.i(ly3Var.a, ly3Var.b);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds;
        boolean z = this.d;
        ly3 ly3Var = this.c;
        if (!a()) {
            qy3.i(ly3Var.a, ly3Var.b);
            Paint paint = qy3.d;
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
            int i = z2 ? qy3.c : qy3.b;
            bounds = f;
            bounds.left = centerX - (i / 2);
            bounds.right = ((z2 ? qy3.c : qy3.b) / 2) + centerX;
            bounds.top = centerY - ((z2 ? qy3.c : qy3.b) / 2);
            bounds.bottom = ((z2 ? qy3.c : qy3.b) / 2) + centerY;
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
        canvas.drawBitmap(qy3.f[ly3Var.a][ly3Var.b], (Rect) null, bounds, e);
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
