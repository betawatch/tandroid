// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class a95 extends Drawable {
    public final int a;
    public final RectF b;
    public final Path c;
    public final Paint d;
    public final pib e;
    public boolean f;
    public w85 g;
    public jq3 h;
    public boolean i;

    public a95(int i, int i2, boolean z) {
        this.b = new RectF();
        this.c = new Path();
        Paint paint = new Paint(1);
        this.d = paint;
        this.a = i;
        paint.setColor(i2);
        if (!z || Build.VERSION.SDK_INT < 29) {
            this.e = null;
        } else {
            this.e = new pib(1, 25);
        }
    }

    public final void a() {
        byte b = 1;
        boolean z = this.e != null && this.i && ml6.e(131072);
        if (this.f == z) {
            return;
        }
        this.f = z;
        if (z) {
            xl2 e = xl2.e();
            w85 w85Var = new w85(this, b);
            this.g = w85Var;
            e.a(15, w85Var);
        } else {
            xl2.e().h(this.g);
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        canvas.drawPath(this.c, this.d);
        pib pibVar = this.e;
        if (pibVar != null) {
            if (this.f || !this.i) {
                canvas.save();
                canvas.clipPath(this.c);
                if (this.g == null) {
                    pibVar.d();
                }
                pibVar.a(canvas, this.a);
                canvas.restore();
                if (this.g == null) {
                    invalidateSelf();
                }
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        float min = Math.min(rect.width(), rect.height()) / 2.0f;
        RectF rectF = this.b;
        rectF.set(rect);
        this.c.rewind();
        this.c.addRoundRect(rectF, min, min, Path.Direction.CW);
        pib pibVar = this.e;
        if (pibVar != null) {
            pibVar.g(rectF);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.d.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.d.setColorFilter(colorFilter);
    }

    public a95(int i) {
        this(mr2.p(i, 128), i, true);
    }
}
