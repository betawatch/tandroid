// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class gna extends Drawable {
    public final Paint a = new Paint(1);
    private final Path b = new Path();
    public final /* synthetic */ una c;

    public gna(una unaVar) {
        this.c = unaVar;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        float M = bm.M(25.0f);
        float f = bounds.top;
        una unaVar = this.c;
        float min = Math.min(f, unaVar.n1 - unaVar.h1.getY());
        int u0 = eyb.u0(eyb.b5, unaVar.H0);
        Paint paint = this.a;
        paint.setColor(u0);
        this.b.rewind();
        this.b.addRoundRect(bounds.left, min, bounds.right, bounds.bottom + M, M, M, Path.Direction.CW);
        canvas.save();
        canvas.clipRect(bounds);
        canvas.drawPath(this.b, paint);
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
