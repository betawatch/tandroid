// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.SparseArray;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class ct2 extends ox3 {
    public static final Paint i = new Paint(2);
    public static final Rect j = new Rect();
    public dt2 c;
    public dt2 d;
    public tm e;
    public tm f;
    public dt2 g;
    public dt2 h;

    public static void c(Canvas canvas, dt2 dt2Var, Rect rect, float f) {
        int i2;
        Bitmap bitmap = (Bitmap) dt2.e.get(dt2Var.c);
        if (bitmap != null) {
            Paint paint = dt2Var.d ? et2.b : i;
            if (f < 1.0f) {
                i2 = paint.getAlpha();
                paint.setAlpha((int) (i2 * f));
            } else {
                i2 = es7.d4;
            }
            canvas.drawBitmap(bitmap, (Rect) null, rect, paint);
            if (f < 1.0f) {
                paint.setAlpha(i2);
            }
        }
    }

    @Override // ox3
    public final boolean a() {
        dt2 dt2Var = this.c;
        SparseArray sparseArray = dt2.e;
        return sparseArray.indexOfKey(dt2Var.c) >= 0 && sparseArray.indexOfKey(this.d.c) >= 0;
    }

    @Override // ox3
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
            boolean z = this.a;
            int i2 = z ? sx3.c : sx3.b;
            bounds = j;
            bounds.left = centerX - (i2 / 2);
            bounds.right = ((z ? sx3.c : sx3.b) / 2) + centerX;
            bounds.top = centerY - ((z ? sx3.c : sx3.b) / 2);
            bounds.bottom = ((z ? sx3.c : sx3.b) / 2) + centerY;
        } else {
            bounds = getBounds();
        }
        Rect rect = bounds;
        if (canvas.quickReject(rect.left, rect.top, rect.right, rect.bottom, Canvas.EdgeType.AA)) {
            return;
        }
        byte b = 15;
        if (this.g != null) {
            tm tmVar = this.e;
            if (tmVar == null) {
                tm tmVar2 = new tm(0.0f, new be2(this, b), 0L, 320L, j63.g);
                this.e = tmVar2;
                tmVar = tmVar2;
            }
            float e = tmVar.e(false, 1.0f);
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
        tm tmVar3 = this.f;
        if (tmVar3 == null) {
            tm tmVar4 = new tm(0.0f, new be2(this, b), 0L, 320L, j63.g);
            this.f = tmVar4;
            tmVar3 = tmVar4;
        }
        float e2 = tmVar3.e(false, 1.0f);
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
