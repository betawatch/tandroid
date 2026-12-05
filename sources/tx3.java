// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class tx3 extends qx3 {
    public static final Paint e = new Paint(2);
    public static final Rect f = new Rect();
    public px3 c;
    public boolean d;

    @Override // qx3
    public final boolean a() {
        Bitmap[][] bitmapArr = ux3.f;
        px3 px3Var = this.c;
        return bitmapArr[px3Var.a][px3Var.b] != null;
    }

    @Override // qx3
    public final void b() {
        if (a()) {
            return;
        }
        px3 px3Var = this.c;
        ux3.i(px3Var.a, px3Var.b);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds;
        boolean z = this.d;
        px3 px3Var = this.c;
        if (!a()) {
            ux3.i(px3Var.a, px3Var.b);
            Paint paint = ux3.d;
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
            int i = z2 ? ux3.c : ux3.b;
            bounds = f;
            bounds.left = centerX - (i / 2);
            bounds.right = ((z2 ? ux3.c : ux3.b) / 2) + centerX;
            bounds.top = centerY - ((z2 ? ux3.c : ux3.b) / 2);
            bounds.bottom = ((z2 ? ux3.c : ux3.b) / 2) + centerY;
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
        canvas.drawBitmap(ux3.f[px3Var.a][px3Var.b], (Rect) null, bounds, e);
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
