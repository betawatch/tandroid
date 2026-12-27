// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class cs0 extends Drawable {
    public final Paint a = new Paint(1);
    public final RectF b = new RectF();
    public final int c;
    private final Path d;
    public boolean e;
    public int f;
    public final go g;
    public final go h;

    public cs0(int i) {
        Path path = new Path();
        this.d = path;
        f00 f00Var = new f00(this, (byte) 22);
        c93 c93Var = c93.h;
        this.g = new go(f00Var, 320L, c93Var, 0);
        this.h = new go(new f00(this, (byte) 22), 320L, c93Var, 0);
        this.c = i;
        path.moveTo(-an.M(6.5f), 0.0f);
        path.lineTo(an.M(6.5f), 0.0f);
        path.lineTo(0.0f, -an.M(6.16f));
        path.close();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        RectF rectF = this.b;
        rectF.set(bounds);
        rectF.inset(an.M(8.0f), an.M(8.0f));
        float f = this.c;
        Paint paint = this.a;
        canvas.drawRoundRect(rectF, f, f, paint);
        float e = this.g.e(this.e);
        float M = (rectF.right + an.M(8.0f)) - this.h.f(false, this.f);
        if (e > 0.0f) {
            canvas.save();
            canvas.translate(M, jl4.z(1.0f, e, an.M(6.16f), an.M(8.0f)));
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
