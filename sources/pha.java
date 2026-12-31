// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class pha extends Drawable {
    public final Paint a = new Paint(1);
    private final Path b = new Path();
    public final /* synthetic */ bia c;

    public pha(bia biaVar) {
        this.c = biaVar;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        float M = pm.M(25.0f);
        float f = bounds.top;
        bia biaVar = this.c;
        float min = Math.min(f, biaVar.q1 - biaVar.k1.getY());
        int u0 = ave.u0(ave.b5, biaVar.K0);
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
