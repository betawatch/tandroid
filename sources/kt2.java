// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.SparseArray;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class kt2 extends kz3 {
    public static final Paint i = new Paint(2);
    public static final Rect j = new Rect();
    public lt2 c;
    public lt2 d;
    public sn e;
    public sn f;
    public lt2 g;
    public lt2 h;

    public static void c(Canvas canvas, lt2 lt2Var, Rect rect, float f) {
        int i2;
        Bitmap bitmap = (Bitmap) lt2.e.get(lt2Var.c);
        if (bitmap != null) {
            Paint paint = lt2Var.d ? mt2.b : i;
            if (f < 1.0f) {
                i2 = paint.getAlpha();
                paint.setAlpha((int) (i2 * f));
            } else {
                i2 = ex7.d4;
            }
            canvas.drawBitmap(bitmap, (Rect) null, rect, paint);
            if (f < 1.0f) {
                paint.setAlpha(i2);
            }
        }
    }

    @Override // kz3
    public final boolean a() {
        lt2 lt2Var = this.c;
        SparseArray sparseArray = lt2.e;
        return sparseArray.indexOfKey(lt2Var.c) >= 0 && sparseArray.indexOfKey(this.d.c) >= 0;
    }

    @Override // kz3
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
            boolean z = this.a;
            int i2 = z ? oz3.c : oz3.b;
            bounds = j;
            bounds.left = centerX - (i2 / 2);
            bounds.right = ((z ? oz3.c : oz3.b) / 2) + centerX;
            bounds.top = centerY - ((z ? oz3.c : oz3.b) / 2);
            bounds.bottom = ((z ? oz3.c : oz3.b) / 2) + centerY;
        } else {
            bounds = getBounds();
        }
        Rect rect = bounds;
        if (canvas.quickReject(rect.left, rect.top, rect.right, rect.bottom, Canvas.EdgeType.AA)) {
            return;
        }
        byte b = 17;
        if (this.g != null) {
            sn snVar = this.e;
            if (snVar == null) {
                sn snVar2 = new sn(0.0f, new wa2(this, b), 0L, 320L, i63.g);
                this.e = snVar2;
                snVar = snVar2;
            }
            float f = snVar.f(false, 1.0f);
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
        sn snVar3 = this.f;
        if (snVar3 == null) {
            sn snVar4 = new sn(0.0f, new wa2(this, b), 0L, 320L, i63.g);
            this.f = snVar4;
            snVar3 = snVar4;
        }
        float f2 = snVar3.f(false, 1.0f);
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
