// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class qy3 extends ny3 {
    public static final Paint e = new Paint(2);
    public static final Rect f = new Rect();
    public my3 c;
    public boolean d;

    @Override // ny3
    public final boolean a() {
        Bitmap[][] bitmapArr = ry3.f;
        my3 my3Var = this.c;
        return bitmapArr[my3Var.a][my3Var.b] != null;
    }

    @Override // ny3
    public final void b() {
        if (a()) {
            return;
        }
        my3 my3Var = this.c;
        ry3.i(my3Var.a, my3Var.b);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds;
        boolean z = this.d;
        my3 my3Var = this.c;
        if (!a()) {
            ry3.i(my3Var.a, my3Var.b);
            Paint paint = ry3.d;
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
            int i = z2 ? ry3.c : ry3.b;
            bounds = f;
            bounds.left = centerX - (i / 2);
            bounds.right = ((z2 ? ry3.c : ry3.b) / 2) + centerX;
            bounds.top = centerY - ((z2 ? ry3.c : ry3.b) / 2);
            bounds.bottom = ((z2 ? ry3.c : ry3.b) / 2) + centerY;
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
        canvas.drawBitmap(ry3.f[my3Var.a][my3Var.b], (Rect) null, bounds, e);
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
