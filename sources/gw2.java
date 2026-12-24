// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.SparseArray;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class gw2 extends q24 {
    public static final Paint i = new Paint(2);
    public static final Rect j = new Rect();
    public hw2 c;
    public hw2 d;
    public io e;
    public io f;
    public hw2 g;
    public hw2 h;

    public static void c(Canvas canvas, hw2 hw2Var, Rect rect, float f) {
        int i2;
        Bitmap bitmap = (Bitmap) hw2.e.get(hw2Var.c);
        if (bitmap != null) {
            Paint paint = hw2Var.d ? iw2.b : i;
            if (f < 1.0f) {
                i2 = paint.getAlpha();
                paint.setAlpha((int) (i2 * f));
            } else {
                i2 = j38.d4;
            }
            canvas.drawBitmap(bitmap, (Rect) null, rect, paint);
            if (f < 1.0f) {
                paint.setAlpha(i2);
            }
        }
    }

    @Override // q24
    public final boolean a() {
        hw2 hw2Var = this.c;
        SparseArray sparseArray = hw2.e;
        return sparseArray.indexOfKey(hw2Var.c) >= 0 && sparseArray.indexOfKey(this.d.c) >= 0;
    }

    @Override // q24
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
            Paint paint = u24.d;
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
            int i2 = z ? u24.c : u24.b;
            bounds = j;
            bounds.left = centerX - (i2 / 2);
            bounds.right = ((z ? u24.c : u24.b) / 2) + centerX;
            bounds.top = centerY - ((z ? u24.c : u24.b) / 2);
            bounds.bottom = ((z ? u24.c : u24.b) / 2) + centerY;
        } else {
            bounds = getBounds();
        }
        Rect rect = bounds;
        if (canvas.quickReject(rect.left, rect.top, rect.right, rect.bottom, Canvas.EdgeType.AA)) {
            return;
        }
        byte b = 16;
        if (this.g != null) {
            io ioVar = this.e;
            if (ioVar == null) {
                io ioVar2 = new io(0.0f, new mg2(this, b), 0L, 320L, m93.g);
                this.e = ioVar2;
                ioVar = ioVar2;
            }
            float f = ioVar.f(false, 1.0f);
            c(canvas, this.g, rect, Math.min(1.0f, f * 1.5f));
            c(canvas, this.c, rect, 1.0f - f);
            if (f >= 1.0f) {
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
        io ioVar3 = this.f;
        if (ioVar3 == null) {
            io ioVar4 = new io(0.0f, new mg2(this, b), 0L, 320L, m93.g);
            this.f = ioVar4;
            ioVar3 = ioVar4;
        }
        float f2 = ioVar3.f(false, 1.0f);
        c(canvas, this.h, rect, Math.min(1.0f, 1.5f * f2));
        c(canvas, this.d, rect, 1.0f - f2);
        if (f2 >= 1.0f) {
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
