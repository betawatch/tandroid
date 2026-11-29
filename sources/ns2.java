// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.SparseArray;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ns2 extends qw3 {
    public static final Paint i = new Paint(2);
    public static final Rect j = new Rect();
    public os2 c;
    public os2 d;
    public mn e;
    public mn f;
    public os2 g;
    public os2 h;

    public static void c(Canvas canvas, os2 os2Var, Rect rect, float f) {
        int i2;
        Bitmap bitmap = (Bitmap) os2.e.get(os2Var.c);
        if (bitmap != null) {
            Paint paint = os2Var.d ? ps2.b : i;
            if (f < 1.0f) {
                i2 = paint.getAlpha();
                paint.setAlpha((int) (i2 * f));
            } else {
                i2 = op7.d4;
            }
            canvas.drawBitmap(bitmap, (Rect) null, rect, paint);
            if (f < 1.0f) {
                paint.setAlpha(i2);
            }
        }
    }

    @Override // qw3
    public final boolean a() {
        os2 os2Var = this.c;
        SparseArray sparseArray = os2.e;
        return sparseArray.indexOfKey(os2Var.c) >= 0 && sparseArray.indexOfKey(this.d.c) >= 0;
    }

    @Override // qw3
    public final void b() {
        if (a()) {
            return;
        }
        this.c.a();
        this.d.a();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds;
        if (!a()) {
            b();
            Paint paint = uw3.d;
            paint.setColor(this.b);
            Rect bounds2 = getBounds();
            canvas.drawCircle(bounds2.centerX(), bounds2.centerY(), bounds2.width() * 0.4f, paint);
            return;
        }
        if (this.a) {
            Rect bounds3 = getBounds();
            int centerX = bounds3.centerX();
            int centerY = bounds3.centerY();
            boolean z = this.a;
            int i2 = z ? uw3.c : uw3.b;
            bounds = j;
            bounds.left = centerX - (i2 / 2);
            bounds.right = ((z ? uw3.c : uw3.b) / 2) + centerX;
            bounds.top = centerY - ((z ? uw3.c : uw3.b) / 2);
            bounds.bottom = ((z ? uw3.c : uw3.b) / 2) + centerY;
        } else {
            bounds = getBounds();
        }
        Rect rect = bounds;
        if (canvas.quickReject(rect.left, rect.top, rect.right, rect.bottom, Canvas.EdgeType.AA)) {
            return;
        }
        byte b = 15;
        if (this.g != null) {
            mn mnVar = this.e;
            if (mnVar == null) {
                mn mnVar2 = new mn(0.0f, new rd2(this, b), 0L, 320L, r53.g);
                this.e = mnVar2;
                mnVar = mnVar2;
            }
            float e = mnVar.e(false, 1.0f);
            c(canvas, this.g, rect, Math.min(1.0f, e * 1.5f));
            c(canvas, this.c, rect, 1.0f - e);
            if (e >= 1.0f) {
                this.c = this.g;
                this.g = null;
            }
        } else {
            c(canvas, this.c, rect, 1.0f);
        }
        if (this.h == null) {
            c(canvas, this.d, rect, 1.0f);
            return;
        }
        mn mnVar3 = this.f;
        if (mnVar3 == null) {
            mn mnVar4 = new mn(0.0f, new rd2(this, b), 0L, 320L, r53.g);
            this.f = mnVar4;
            mnVar3 = mnVar4;
        }
        float e2 = mnVar3.e(false, 1.0f);
        c(canvas, this.h, rect, Math.min(1.0f, 1.5f * e2));
        c(canvas, this.d, rect, 1.0f - e2);
        if (e2 >= 1.0f) {
            this.d = this.h;
            this.h = null;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i2) {
        i.setAlpha(i2);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
