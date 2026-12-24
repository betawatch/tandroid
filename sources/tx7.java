// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class tx7 extends Drawable {
    public final Drawable a;
    public final Paint b;
    public final Paint c;
    public final io d;
    public boolean e;

    public tx7(Context context) {
        Paint paint = new Paint(1);
        this.b = paint;
        Paint paint2 = new Paint(1);
        this.c = paint2;
        this.d = new io(new j57(this, (byte) 18), 200L, m93.g, 0);
        this.a = y50.e(context, R.drawable.filled_sound_on);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(cn.O(1.566f));
        paint.setColor(-1);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        Paint.Join join = Paint.Join.ROUND;
        paint.setStrokeJoin(join);
        paint2.setStyle(style);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        paint2.setStrokeWidth(cn.O(4.5f));
        paint2.setColor(-65536);
        paint2.setStrokeCap(cap);
        paint2.setStrokeJoin(join);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        canvas.saveLayerAlpha(bounds.left, bounds.top, bounds.right, bounds.bottom, j38.d4, 31);
        Drawable drawable = this.a;
        drawable.setBounds(bounds);
        drawable.draw(canvas);
        float e = this.d.e(this.e);
        if (e > 0.0f) {
            float O = cn.O(0.783f);
            float centerX = (bounds.centerX() - cn.M(9.0f)) + O;
            float centerY = (bounds.centerY() - cn.M(9.0f)) + O;
            float M = (cn.M(9.0f) + bounds.centerX()) - O;
            float M2 = (cn.M(9.0f) + bounds.centerY()) - O;
            if (this.e) {
                centerX = cn.V1(M, centerX, e);
                centerY = cn.V1(M2, centerY, e);
            } else {
                M = cn.V1(centerX, M, e);
                M2 = cn.V1(centerY, M2, e);
            }
            float f = M2;
            float f2 = centerX;
            float f3 = centerY;
            float f4 = M;
            canvas.drawLine(f2, f3, f4, f, this.c);
            int min = (int) (Math.min(1.0f, e * 10.0f) * 255.0f);
            Paint paint = this.b;
            paint.setAlpha(min);
            canvas.drawLine(f2, f3, f4, f, paint);
        }
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return cn.M(24.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return cn.M(24.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.a.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
