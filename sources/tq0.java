// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class tq0 extends Drawable {
    public final Paint a = new Paint(1);
    public final RectF b = new RectF();
    public final int c;
    private final Path d;
    public boolean e;
    public int f;
    public final un g;
    public final un h;

    public tq0(int i) {
        Path path = new Path();
        this.d = path;
        lz lzVar = new lz(this, (byte) 22);
        q33 q33Var = q33.h;
        this.g = new un(lzVar, 320L, q33Var, 0);
        this.h = new un(new lz(this, (byte) 22), 320L, q33Var, 0);
        this.c = i;
        path.moveTo(-pm.M(6.5f), 0.0f);
        path.lineTo(pm.M(6.5f), 0.0f);
        path.lineTo(0.0f, -pm.M(6.16f));
        path.close();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        RectF rectF = this.b;
        rectF.set(bounds);
        rectF.inset(pm.M(8.0f), pm.M(8.0f));
        float f = this.c;
        Paint paint = this.a;
        canvas.drawRoundRect(rectF, f, f, paint);
        float e = this.g.e(this.e);
        float M = (rectF.right + pm.M(8.0f)) - this.h.f(false, this.f);
        if (e > 0.0f) {
            canvas.save();
            canvas.translate(M, vd4.A(1.0f, e, pm.M(6.16f), pm.M(8.0f)));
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
