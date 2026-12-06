// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.SparseArray;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ht2 extends ux3 {
    public static final Paint i = new Paint(2);
    public static final Rect j = new Rect();
    public it2 c;
    public it2 d;
    public zm e;
    public zm f;
    public it2 g;
    public it2 h;

    public static void c(Canvas canvas, it2 it2Var, Rect rect, float f) {
        int i2;
        Bitmap bitmap = (Bitmap) it2.e.get(it2Var.c);
        if (bitmap != null) {
            Paint paint = it2Var.d ? jt2.b : i;
            if (f < 1.0f) {
                i2 = paint.getAlpha();
                paint.setAlpha((int) (i2 * f));
            } else {
                i2 = yt7.d4;
            }
            canvas.drawBitmap(bitmap, (Rect) null, rect, paint);
            if (f < 1.0f) {
                paint.setAlpha(i2);
            }
        }
    }

    @Override // ux3
    public final boolean a() {
        it2 it2Var = this.c;
        SparseArray sparseArray = it2.e;
        return sparseArray.indexOfKey(it2Var.c) >= 0 && sparseArray.indexOfKey(this.d.c) >= 0;
    }

    @Override // ux3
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
            Paint paint = yx3.d;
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
            int i2 = z ? yx3.c : yx3.b;
            bounds = j;
            bounds.left = centerX - (i2 / 2);
            bounds.right = ((z ? yx3.c : yx3.b) / 2) + centerX;
            bounds.top = centerY - ((z ? yx3.c : yx3.b) / 2);
            bounds.bottom = ((z ? yx3.c : yx3.b) / 2) + centerY;
        } else {
            bounds = getBounds();
        }
        Rect rect = bounds;
        if (canvas.quickReject(rect.left, rect.top, rect.right, rect.bottom, Canvas.EdgeType.AA)) {
            return;
        }
        byte b = 15;
        if (this.g != null) {
            zm zmVar = this.e;
            if (zmVar == null) {
                zm zmVar2 = new zm(0.0f, new ge2(this, b), 0L, 320L, n63.g);
                this.e = zmVar2;
                zmVar = zmVar2;
            }
            float e = zmVar.e(false, 1.0f);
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
        zm zmVar3 = this.f;
        if (zmVar3 == null) {
            zm zmVar4 = new zm(0.0f, new ge2(this, b), 0L, 320L, n63.g);
            this.f = zmVar4;
            zmVar3 = zmVar4;
        }
        float e2 = zmVar3.e(false, 1.0f);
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
