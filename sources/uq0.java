// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class uq0 extends Drawable {
    public final ImageView a;
    public final Paint b;
    public final RectF c;
    public final long d;
    public final Drawable e;
    public boolean f;
    public float g;
    public boolean h;
    public final un i;
    public final un j;
    public final un k;
    public n39 l;

    public uq0(Context context, ImageView imageView) {
        Paint paint = new Paint(1);
        this.b = paint;
        this.c = new RectF();
        this.h = false;
        lz lzVar = new lz(this, (byte) 23);
        q33 q33Var = q33.h;
        this.i = new un(lzVar, 320L, q33Var, 0);
        this.j = new un(new lz(this, (byte) 23), 320L, q33Var, 0);
        this.k = new un(new lz(this, (byte) 23), 320L, q33Var, 0);
        this.a = imageView;
        this.d = System.currentTimeMillis();
        this.e = b50.e(context, R.drawable.search_files_filled);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(pm.M(2.0f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        float f;
        float f2;
        n39 n39Var;
        Canvas canvas2 = canvas;
        Rect bounds = getBounds();
        int centerX = bounds.centerX();
        int centerY = bounds.centerY();
        float e = this.k.e(this.h);
        float f3 = 0.0f;
        char c = 2;
        if (e < 1.0f) {
            float f4 = 1.0f - e;
            float f5 = (0.4f * f4) + 0.6f;
            canvas2.save();
            float f6 = centerX;
            float f7 = centerY;
            canvas2.scale(f5, f5, f6, f7);
            Drawable drawable = this.e;
            drawable.setBounds(op1.z(2, centerX, drawable), op1.y(2, centerY, drawable), op1.w(2, centerX, drawable), op1.j(2, centerY, drawable));
            drawable.setAlpha((int) (f4 * 255.0f));
            drawable.draw(canvas2);
            float M = pm.M(14.0f);
            int q1 = eve.q1(0.2f * f4, -1);
            Paint paint = this.b;
            paint.setColor(q1);
            canvas2.drawCircle(f6, f7, M, paint);
            float f8 = f4 * 1.0f;
            paint.setColor(eve.q1(f8, -1));
            float f9 = f6 - M;
            f2 = 255.0f;
            float f10 = f7 - M;
            float f11 = f6 + M;
            float f12 = f7 + M;
            RectF rectF = this.c;
            rectF.set(f9, f10, f11, f12);
            float e2 = this.i.e(this.f);
            paint.setColor(eve.q1((1.0f - e2) * f4 * 0.15f, -1));
            long currentTimeMillis = System.currentTimeMillis();
            long j = this.d;
            canvas2.drawArc(rectF, (-(((((currentTimeMillis - j) % 600) / 600.0f) - 1.0f) * 360.0f)) - 90.0f, -90.0f, false, paint);
            float currentTimeMillis2 = ((System.currentTimeMillis() - j) * 0.45f) % 5400.0f;
            float max = Math.max(0.0f, ((1520.0f * currentTimeMillis2) / 5400.0f) - 20.0f);
            int i = 0;
            while (i < 4) {
                x84 x84Var = qh2.h;
                float f13 = f3;
                x84Var.getInterpolation((currentTimeMillis2 - (i * 1350)) / 667.0f);
                max += x84Var.getInterpolation((currentTimeMillis2 - (r10 + 667)) / 667.0f) * 250.0f;
                i++;
                f3 = f13;
                c = c;
            }
            f = f3;
            paint.setColor(eve.q1(f8, -1));
            canvas2 = canvas;
            canvas2.drawArc(rectF, (-90.0f) - max, Math.max(0.02f, this.j.f(false, this.g)) * (-360.0f) * e2, false, paint);
            invalidateSelf();
            canvas2.restore();
        } else {
            f = 0.0f;
            f2 = 255.0f;
        }
        if (e <= f || (n39Var = this.l) == null) {
            return;
        }
        int i2 = n39Var.b / 2;
        int i3 = n39Var.c / 2;
        n39Var.setBounds(centerX - i2, centerY - i3, i2 + centerX, i3 + centerY);
        this.l.setAlpha((int) (e * f2));
        this.l.draw(canvas2);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return pm.M(40.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return pm.M(40.0f);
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
