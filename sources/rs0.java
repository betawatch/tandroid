// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class rs0 extends Drawable {
    public final long a;
    public final Drawable b;
    public final Paint c;
    private final Path d;
    public boolean e;
    public final go f;

    public rs0(Context context) {
        Paint paint = new Paint(1);
        this.c = paint;
        Path path = new Path();
        this.d = path;
        this.e = false;
        this.f = new go(new f00(this, (byte) 26), 420L, c93.h, 0);
        this.a = System.currentTimeMillis();
        this.b = w50.e(context, R.drawable.ic_ab_other);
        paint.setPathEffect(new CornerPathEffect(an.M(1.0f)));
        path.rewind();
        path.moveTo(-an.O(1.33f), an.O(0.16f));
        path.lineTo(-an.O(1.33f), -an.O(3.5f));
        path.lineTo(an.O(1.33f), -an.O(3.5f));
        path.lineTo(an.O(1.33f), an.O(0.16f));
        path.lineTo(an.O(3.5f), an.O(0.16f));
        path.lineTo(0.0f, an.O(3.5f));
        path.lineTo(-an.O(3.5f), an.O(0.16f));
        path.close();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        Drawable drawable = this.b;
        drawable.setBounds(bounds);
        drawable.draw(canvas);
        float e = this.f.e(this.e);
        if (e > 0.0f) {
            canvas.save();
            canvas.translate(getBounds().centerX(), getBounds().centerY());
            canvas.translate(-an.O(8.166f), an.O(5.0f));
            float f = (e * 0.5f) + 0.5f;
            canvas.scale(f, f);
            int q1 = fqd.q1(0.4f, -1);
            Paint paint = this.c;
            paint.setColor(q1);
            canvas.drawPath(this.d, paint);
            float currentTimeMillis = ((System.currentTimeMillis() - this.a) % 450) / 450.0f;
            float f2 = 0.5f + currentTimeMillis;
            canvas.save();
            canvas.clipRect(-an.M(5.0f), an.V1(-an.O(3.5f), an.O(3.5f), currentTimeMillis), an.M(5.0f), an.V1(-an.O(3.5f), an.O(3.5f), f2));
            paint.setColor(fqd.q1(1.0f, -1));
            canvas.drawPath(this.d, paint);
            canvas.restore();
            if (f2 > 1.0f) {
                canvas.save();
                canvas.clipRect(-an.M(5.0f), an.V1(-an.O(3.5f), an.O(3.5f), 0.0f), an.M(5.0f), an.V1(-an.O(3.5f), an.O(3.5f), f2 - 1.0f));
                paint.setColor(fqd.q1(1.0f, -1));
                canvas.drawPath(this.d, paint);
                canvas.restore();
            }
            canvas.restore();
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.b.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.b.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.b.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.c.setColorFilter(colorFilter);
        this.b.setColorFilter(colorFilter);
    }
}
