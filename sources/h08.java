// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class h08 extends Drawable {
    public final Paint a;
    public final RectF b;
    public final float c;
    public float d;
    public final float e;

    public h08(float f, float f2, int i) {
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new RectF();
        paint.setColor(i);
        this.c = f;
        this.e = f2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        RectF rectF = this.b;
        rectF.set(bounds);
        float M = cn.M(4.0f) / this.e;
        int q1 = d7c.q1(this.d, 318767104);
        Paint paint = this.a;
        paint.setShadowLayer(M, 0.0f, 0.0f, q1);
        float f = this.d;
        float f2 = this.c;
        canvas.drawRoundRect(rectF, f2 * f, f2 * f, paint);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.d = i / 255.0f;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
