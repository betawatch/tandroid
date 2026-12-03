// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public abstract class kd2 extends Drawable {
    public final Paint a;
    public final RectF b;
    public final Path c;

    public kd2() {
        Paint paint = new Paint(1);
        this.a = paint;
        paint.setColor(-1);
        this.b = new RectF();
        this.c = new Path();
    }

    public abstract void a();

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        a();
        canvas.drawPath(this.c, this.a);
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
