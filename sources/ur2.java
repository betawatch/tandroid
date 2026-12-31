// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.SparseArray;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ur2 extends sx3 {
    public static final Paint i = new Paint(2);
    public static final Rect j = new Rect();
    public vr2 c;
    public vr2 d;
    public un e;
    public un f;
    public vr2 g;
    public vr2 h;

    public static void c(Canvas canvas, vr2 vr2Var, Rect rect, float f) {
        int i2;
        Bitmap bitmap = (Bitmap) vr2.e.get(vr2Var.c);
        if (bitmap != null) {
            Paint paint = vr2Var.d ? wr2.b : i;
            if (f < 1.0f) {
                i2 = paint.getAlpha();
                paint.setAlpha((int) (i2 * f));
            } else {
                i2 = ws7.d4;
            }
            canvas.drawBitmap(bitmap, (Rect) null, rect, paint);
            if (f < 1.0f) {
                paint.setAlpha(i2);
            }
        }
    }

    @Override // sx3
    public final boolean a() {
        vr2 vr2Var = this.c;
        SparseArray sparseArray = vr2.e;
        return sparseArray.indexOfKey(vr2Var.c) >= 0 && sparseArray.indexOfKey(this.d.c) >= 0;
    }

    @Override // sx3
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
            Paint paint = wx3.d;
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
            int i2 = z ? wx3.c : wx3.b;
            bounds = j;
            bounds.left = centerX - (i2 / 2);
            bounds.right = ((z ? wx3.c : wx3.b) / 2) + centerX;
            bounds.top = centerY - ((z ? wx3.c : wx3.b) / 2);
            bounds.bottom = ((z ? wx3.c : wx3.b) / 2) + centerY;
        } else {
            bounds = getBounds();
        }
        Rect rect = bounds;
        if (canvas.quickReject(rect.left, rect.top, rect.right, rect.bottom, Canvas.EdgeType.AA)) {
            return;
        }
        byte b = 17;
        if (this.g != null) {
            un unVar = this.e;
            if (unVar == null) {
                un unVar2 = new un(0.0f, new p92(this, b), 0L, 320L, t43.g);
                this.e = unVar2;
                unVar = unVar2;
            }
            float f = unVar.f(false, 1.0f);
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
        un unVar3 = this.f;
        if (unVar3 == null) {
            un unVar4 = new un(0.0f, new p92(this, b), 0L, 320L, t43.g);
            this.f = unVar4;
            unVar3 = unVar4;
        }
        float f2 = unVar3.f(false, 1.0f);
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
