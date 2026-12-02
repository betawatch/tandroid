// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.SparseArray;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class ks2 extends uw3 {
    public static final Paint i = new Paint(2);
    public static final Rect j = new Rect();
    public ls2 c;
    public ls2 d;
    public lm e;
    public lm f;
    public ls2 g;
    public ls2 h;

    public static void c(Canvas canvas, ls2 ls2Var, Rect rect, float f) {
        int i2;
        Bitmap bitmap = (Bitmap) ls2.e.get(ls2Var.c);
        if (bitmap != null) {
            Paint paint = ls2Var.d ? ms2.b : i;
            if (f < 1.0f) {
                i2 = paint.getAlpha();
                paint.setAlpha((int) (i2 * f));
            } else {
                i2 = or7.d4;
            }
            canvas.drawBitmap(bitmap, (Rect) null, rect, paint);
            if (f < 1.0f) {
                paint.setAlpha(i2);
            }
        }
    }

    @Override // uw3
    public final boolean a() {
        ls2 ls2Var = this.c;
        SparseArray sparseArray = ls2.e;
        return sparseArray.indexOfKey(ls2Var.c) >= 0 && sparseArray.indexOfKey(this.d.c) >= 0;
    }

    @Override // uw3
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
            Paint paint = yw3.d;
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
            int i2 = z ? yw3.c : yw3.b;
            bounds = j;
            bounds.left = centerX - (i2 / 2);
            bounds.right = ((z ? yw3.c : yw3.b) / 2) + centerX;
            bounds.top = centerY - ((z ? yw3.c : yw3.b) / 2);
            bounds.bottom = ((z ? yw3.c : yw3.b) / 2) + centerY;
        } else {
            bounds = getBounds();
        }
        Rect rect = bounds;
        if (canvas.quickReject(rect.left, rect.top, rect.right, rect.bottom, Canvas.EdgeType.AA)) {
            return;
        }
        byte b = 15;
        if (this.g != null) {
            lm lmVar = this.e;
            if (lmVar == null) {
                lm lmVar2 = new lm(0.0f, new od2(this, b), 0L, 320L, q53.g);
                this.e = lmVar2;
                lmVar = lmVar2;
            }
            float e = lmVar.e(false, 1.0f);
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
        lm lmVar3 = this.f;
        if (lmVar3 == null) {
            lm lmVar4 = new lm(0.0f, new od2(this, b), 0L, 320L, q53.g);
            this.f = lmVar4;
            lmVar3 = lmVar4;
        }
        float e2 = lmVar3.e(false, 1.0f);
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
