// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public abstract class od2 extends Drawable {
    public final Paint a;
    public final RectF b;
    public final Path c;

    public od2() {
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
