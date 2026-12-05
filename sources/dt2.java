// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.SparseArray;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class dt2 extends qx3 {
    public static final Paint i = new Paint(2);
    public static final Rect j = new Rect();
    public et2 c;
    public et2 d;
    public um e;
    public um f;
    public et2 g;
    public et2 h;

    public static void c(Canvas canvas, et2 et2Var, Rect rect, float f) {
        int i2;
        Bitmap bitmap = (Bitmap) et2.e.get(et2Var.c);
        if (bitmap != null) {
            Paint paint = et2Var.d ? ft2.b : i;
            if (f < 1.0f) {
                i2 = paint.getAlpha();
                paint.setAlpha((int) (i2 * f));
            } else {
                i2 = rt7.d4;
            }
            canvas.drawBitmap(bitmap, (Rect) null, rect, paint);
            if (f < 1.0f) {
                paint.setAlpha(i2);
            }
        }
    }

    @Override // qx3
    public final boolean a() {
        et2 et2Var = this.c;
        SparseArray sparseArray = et2.e;
        return sparseArray.indexOfKey(et2Var.c) >= 0 && sparseArray.indexOfKey(this.d.c) >= 0;
    }

    @Override // qx3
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
            boolean z = this.a;
            int i2 = z ? ux3.c : ux3.b;
            bounds = j;
            bounds.left = centerX - (i2 / 2);
            bounds.right = ((z ? ux3.c : ux3.b) / 2) + centerX;
            bounds.top = centerY - ((z ? ux3.c : ux3.b) / 2);
            bounds.bottom = ((z ? ux3.c : ux3.b) / 2) + centerY;
        } else {
            bounds = getBounds();
        }
        Rect rect = bounds;
        if (canvas.quickReject(rect.left, rect.top, rect.right, rect.bottom, Canvas.EdgeType.AA)) {
            return;
        }
        byte b = 15;
        if (this.g != null) {
            um umVar = this.e;
            if (umVar == null) {
                um umVar2 = new um(0.0f, new be2(this, b), 0L, 320L, j63.g);
                this.e = umVar2;
                umVar = umVar2;
            }
            float e = umVar.e(false, 1.0f);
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
        um umVar3 = this.f;
        if (umVar3 == null) {
            um umVar4 = new um(0.0f, new be2(this, b), 0L, 320L, j63.g);
            this.f = umVar4;
            umVar3 = umVar4;
        }
        float e2 = umVar3.e(false, 1.0f);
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
