// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class tma extends Drawable {
    public final Paint a;
    public final pa9 b;
    public final Drawable c;
    public final wie d;
    public int e;
    public int f;
    public int g;

    public tma(Context context, View view, boolean z, int i, wie wieVar) {
        Paint paint = new Paint(1);
        this.a = paint;
        this.g = yv7.d4;
        this.d = wieVar;
        this.e = aje.u0(aje.Qk, wieVar);
        this.f = aje.u0(aje.Rk, wieVar);
        paint.setShader(new LinearGradient(0.0f, 0.0f, nm.M(56.0f), nm.M(56.0f), new int[]{this.e, this.f}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
        if (!z) {
            this.b = null;
            Drawable e = h50.e(context, i);
            this.c = e;
            e.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            return;
        }
        pa9 pa9Var = new pa9(R.raw.story_repost, nm.M(42.0f), nm.M(42.0f), true, null);
        this.b = pa9Var;
        pa9Var.N(view);
        nm.i3(new h15(pa9Var, (byte) 8), 450L);
        this.c = null;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Paint paint = this.a;
        wie wieVar = this.d;
        try {
            int u0 = aje.u0(aje.Qk, wieVar);
            int u02 = aje.u0(aje.Rk, wieVar);
            if (u0 != this.e || u02 != this.f) {
                this.e = u0;
                this.f = u02;
                paint.setShader(new LinearGradient(0.0f, 0.0f, nm.M(56.0f), nm.M(56.0f), new int[]{u0, u02}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
        canvas.save();
        canvas.translate(getBounds().left, getBounds().top);
        RectF rectF = nm.P;
        rectF.set(0.0f, 0.0f, getBounds().width(), getBounds().height());
        paint.setAlpha(this.g);
        float min = (this.g / 255.0f) * (Math.min(getBounds().width(), getBounds().height()) / 2.0f);
        canvas.drawRoundRect(rectF, min, min, paint);
        canvas.restore();
        Drawable drawable = this.b;
        int M = nm.M(drawable != null ? 20.0f : 15.0f);
        Rect rect = nm.Q;
        rect.set(getBounds().centerX() - M, getBounds().centerY() - M, getBounds().centerX() + M, getBounds().centerY() + M);
        if (drawable == null) {
            drawable = this.c;
        }
        if (drawable != null) {
            drawable.setBounds(rect);
            drawable.setAlpha(this.g);
            drawable.draw(canvas);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return nm.M(56.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return nm.M(56.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.g = i;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
