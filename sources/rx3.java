// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class rx3 extends ox3 {
    public static final Paint e = new Paint(2);
    public static final Rect f = new Rect();
    public nx3 c;
    public boolean d;

    @Override // ox3
    public final boolean a() {
        Bitmap[][] bitmapArr = sx3.f;
        nx3 nx3Var = this.c;
        return bitmapArr[nx3Var.a][nx3Var.b] != null;
    }

    @Override // ox3
    public final void b() {
        if (a()) {
            return;
        }
        nx3 nx3Var = this.c;
        sx3.i(nx3Var.a, nx3Var.b);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds;
        boolean z = this.d;
        nx3 nx3Var = this.c;
        if (!a()) {
            sx3.i(nx3Var.a, nx3Var.b);
            Paint paint = sx3.d;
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
            int i = z2 ? sx3.c : sx3.b;
            bounds = f;
            bounds.left = centerX - (i / 2);
            bounds.right = ((z2 ? sx3.c : sx3.b) / 2) + centerX;
            bounds.top = centerY - ((z2 ? sx3.c : sx3.b) / 2);
            bounds.bottom = ((z2 ? sx3.c : sx3.b) / 2) + centerY;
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
        canvas.drawBitmap(sx3.f[nx3Var.a][nx3Var.b], (Rect) null, bounds, e);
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
