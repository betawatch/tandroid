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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class dxa extends Drawable {
    public final Paint a;
    public final qj9 b;
    public final Drawable c;
    public final krd d;
    public int e;
    public int f;
    public int g;

    public dxa(Context context, View view, boolean z, int i, krd krdVar) {
        Paint paint = new Paint(1);
        this.a = paint;
        this.g = e38.d4;
        this.d = krdVar;
        this.e = ord.u0(ord.Qk, krdVar);
        this.f = ord.u0(ord.Rk, krdVar);
        paint.setShader(new LinearGradient(0.0f, 0.0f, an.M(56.0f), an.M(56.0f), new int[]{this.e, this.f}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
        if (!z) {
            this.b = null;
            Drawable e = w50.e(context, i);
            this.c = e;
            e.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            return;
        }
        qj9 qj9Var = new qj9(R.raw.story_repost, an.M(42.0f), an.M(42.0f), true, null);
        this.b = qj9Var;
        qj9Var.N(view);
        an.i3(new i55(qj9Var, (byte) 8), 450L);
        this.c = null;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Paint paint = this.a;
        krd krdVar = this.d;
        try {
            int u0 = ord.u0(ord.Qk, krdVar);
            int u02 = ord.u0(ord.Rk, krdVar);
            if (u0 != this.e || u02 != this.f) {
                this.e = u0;
                this.f = u02;
                paint.setShader(new LinearGradient(0.0f, 0.0f, an.M(56.0f), an.M(56.0f), new int[]{u0, u02}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
        canvas.save();
        canvas.translate(getBounds().left, getBounds().top);
        RectF rectF = an.P;
        rectF.set(0.0f, 0.0f, getBounds().width(), getBounds().height());
        paint.setAlpha(this.g);
        float min = (this.g / 255.0f) * (Math.min(getBounds().width(), getBounds().height()) / 2.0f);
        canvas.drawRoundRect(rectF, min, min, paint);
        canvas.restore();
        Drawable drawable = this.b;
        int M = an.M(drawable != null ? 20.0f : 15.0f);
        Rect rect = an.Q;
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
        return an.M(56.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return an.M(56.0f);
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
