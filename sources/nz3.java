// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class nz3 extends kz3 {
    public static final Paint e = new Paint(2);
    public static final Rect f = new Rect();
    public jz3 c;
    public boolean d;

    @Override // kz3
    public final boolean a() {
        Bitmap[][] bitmapArr = oz3.f;
        jz3 jz3Var = this.c;
        return bitmapArr[jz3Var.a][jz3Var.b] != null;
    }

    @Override // kz3
    public final void b() {
        if (a()) {
            return;
        }
        jz3 jz3Var = this.c;
        oz3.i(jz3Var.a, jz3Var.b);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds;
        boolean z = this.d;
        jz3 jz3Var = this.c;
        if (!a()) {
            oz3.i(jz3Var.a, jz3Var.b);
            Paint paint = oz3.d;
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
            int i = z2 ? oz3.c : oz3.b;
            bounds = f;
            bounds.left = centerX - (i / 2);
            bounds.right = ((z2 ? oz3.c : oz3.b) / 2) + centerX;
            bounds.top = centerY - ((z2 ? oz3.c : oz3.b) / 2);
            bounds.bottom = ((z2 ? oz3.c : oz3.b) / 2) + centerY;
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
        canvas.drawBitmap(oz3.f[jz3Var.a][jz3Var.b], (Rect) null, bounds, e);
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
