// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class byb extends Drawable {
    public final float[] b;
    private Path a = new Path();
    public boolean c = true;

    public byb(float f, float f2, float f3, float f4) {
        this.b = new float[]{r2, r2, r2, r2, r2, r2, r2, r2};
        float M = bm.M(f);
        float M2 = bm.M(f2);
        float M3 = bm.M(f3);
        float M4 = bm.M(f4);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        if (this.c) {
            this.c = false;
            this.a.reset();
            RectF rectF = bm.P;
            rectF.set(getBounds());
            this.a.addRoundRect(rectF, this.b, Path.Direction.CW);
        }
        canvas.drawPath(this.a, eyb.z);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        this.c = true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }

    public byb(float f, float f2) {
        this.b = new float[]{r2, r2, r2, r2, r2, r2, r2, r2};
        float M = bm.M(f);
        float M2 = bm.M(f2);
    }
}
