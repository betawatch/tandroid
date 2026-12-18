// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class hr0 extends Drawable {
    public final Paint a = new Paint(1);
    public final RectF b = new RectF();
    public final int c;
    private final Path d;
    public boolean e;
    public int f;
    public final hn g;
    public final hn h;

    public hr0(int i) {
        Path path = new Path();
        this.d = path;
        a00 a00Var = new a00(this, (byte) 20);
        i83 i83Var = i83.h;
        this.g = new hn(a00Var, 320L, i83Var, 0);
        this.h = new hn(new a00(this, (byte) 20), 320L, i83Var, 0);
        this.c = i;
        path.moveTo(-cm.M(6.5f), 0.0f);
        path.lineTo(cm.M(6.5f), 0.0f);
        path.lineTo(0.0f, -cm.M(6.16f));
        path.close();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        RectF rectF = this.b;
        rectF.set(bounds);
        rectF.inset(cm.M(8.0f), cm.M(8.0f));
        float f = this.c;
        Paint paint = this.a;
        canvas.drawRoundRect(rectF, f, f, paint);
        float d = this.g.d(this.e);
        float M = (rectF.right + cm.M(8.0f)) - this.h.e(false, this.f);
        if (d > 0.0f) {
            canvas.save();
            canvas.translate(M, nk4.z(1.0f, d, cm.M(6.16f), cm.M(8.0f)));
            canvas.drawPath(this.d, paint);
            canvas.restore();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
