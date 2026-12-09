// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.SparseArray;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class mt2 extends zx3 {
    public static final Paint i = new Paint(2);
    public static final Rect j = new Rect();
    public nt2 c;
    public nt2 d;
    public gn e;
    public gn f;
    public nt2 g;
    public nt2 h;

    public static void c(Canvas canvas, nt2 nt2Var, Rect rect, float f) {
        int i2;
        Bitmap bitmap = (Bitmap) nt2.e.get(nt2Var.c);
        if (bitmap != null) {
            Paint paint = nt2Var.d ? ot2.b : i;
            if (f < 1.0f) {
                i2 = paint.getAlpha();
                paint.setAlpha((int) (i2 * f));
            } else {
                i2 = dv7.d4;
            }
            canvas.drawBitmap(bitmap, (Rect) null, rect, paint);
            if (f < 1.0f) {
                paint.setAlpha(i2);
            }
        }
    }

    @Override // zx3
    public final boolean a() {
        nt2 nt2Var = this.c;
        SparseArray sparseArray = nt2.e;
        return sparseArray.indexOfKey(nt2Var.c) >= 0 && sparseArray.indexOfKey(this.d.c) >= 0;
    }

    @Override // zx3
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
            Paint paint = dy3.d;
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
            int i2 = z ? dy3.c : dy3.b;
            bounds = j;
            bounds.left = centerX - (i2 / 2);
            bounds.right = ((z ? dy3.c : dy3.b) / 2) + centerX;
            bounds.top = centerY - ((z ? dy3.c : dy3.b) / 2);
            bounds.bottom = ((z ? dy3.c : dy3.b) / 2) + centerY;
        } else {
            bounds = getBounds();
        }
        Rect rect = bounds;
        if (canvas.quickReject(rect.left, rect.top, rect.right, rect.bottom, Canvas.EdgeType.AA)) {
            return;
        }
        byte b = 17;
        if (this.g != null) {
            gn gnVar = this.e;
            if (gnVar == null) {
                gn gnVar2 = new gn(0.0f, new ab2(this, b), 0L, 320L, t63.g);
                this.e = gnVar2;
                gnVar = gnVar2;
            }
            float e = gnVar.e(false, 1.0f);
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
        gn gnVar3 = this.f;
        if (gnVar3 == null) {
            gn gnVar4 = new gn(0.0f, new ab2(this, b), 0L, 320L, t63.g);
            this.f = gnVar4;
            gnVar3 = gnVar4;
        }
        float e2 = gnVar3.e(false, 1.0f);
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
