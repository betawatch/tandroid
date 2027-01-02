// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class kw3 extends hw3 {
    public static final Paint e = new Paint(2);
    public static final Rect f = new Rect();
    public gw3 c;
    public boolean d;

    @Override // hw3
    public final boolean a() {
        Bitmap[][] bitmapArr = lw3.f;
        gw3 gw3Var = this.c;
        return bitmapArr[gw3Var.a][gw3Var.b] != null;
    }

    @Override // hw3
    public final void b() {
        if (a()) {
            return;
        }
        gw3 gw3Var = this.c;
        lw3.i(gw3Var.a, gw3Var.b);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds;
        boolean z = this.d;
        gw3 gw3Var = this.c;
        if (!a()) {
            lw3.i(gw3Var.a, gw3Var.b);
            Paint paint = lw3.d;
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
            int i = z2 ? lw3.c : lw3.b;
            bounds = f;
            bounds.left = centerX - (i / 2);
            bounds.right = ((z2 ? lw3.c : lw3.b) / 2) + centerX;
            bounds.top = centerY - ((z2 ? lw3.c : lw3.b) / 2);
            bounds.bottom = ((z2 ? lw3.c : lw3.b) / 2) + centerY;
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
        canvas.drawBitmap(lw3.f[gw3Var.a][gw3Var.b], (Rect) null, bounds, e);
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
