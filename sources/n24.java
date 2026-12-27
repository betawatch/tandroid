// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class n24 extends k24 {
    public static final Paint e = new Paint(2);
    public static final Rect f = new Rect();
    public j24 c;
    public boolean d;

    @Override // k24
    public final boolean a() {
        Bitmap[][] bitmapArr = o24.f;
        j24 j24Var = this.c;
        return bitmapArr[j24Var.a][j24Var.b] != null;
    }

    @Override // k24
    public final void b() {
        if (a()) {
            return;
        }
        j24 j24Var = this.c;
        o24.i(j24Var.a, j24Var.b);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds;
        boolean z = this.d;
        j24 j24Var = this.c;
        if (!a()) {
            o24.i(j24Var.a, j24Var.b);
            Paint paint = o24.d;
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
            int i = z2 ? o24.c : o24.b;
            bounds = f;
            bounds.left = centerX - (i / 2);
            bounds.right = ((z2 ? o24.c : o24.b) / 2) + centerX;
            bounds.top = centerY - ((z2 ? o24.c : o24.b) / 2);
            bounds.bottom = ((z2 ? o24.c : o24.b) / 2) + centerY;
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
        canvas.drawBitmap(o24.f[j24Var.a][j24Var.b], (Rect) null, bounds, e);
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
