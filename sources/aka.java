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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class aka extends Drawable {
    public final Paint a;
    public final k79 b;
    public final Drawable c;
    public final rtb d;
    public int e;
    public int f;
    public int g;

    public aka(Context context, View view, boolean z, int i, rtb rtbVar) {
        Paint paint = new Paint(1);
        this.a = paint;
        this.g = ds7.d4;
        this.d = rtbVar;
        this.e = wtb.v0(wtb.Yk, rtbVar);
        this.f = wtb.v0(wtb.Zk, rtbVar);
        paint.setShader(new LinearGradient(0.0f, 0.0f, ol.M(56.0f), ol.M(56.0f), new int[]{this.e, this.f}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
        if (!z) {
            this.b = null;
            Drawable e = z00.e(context, i);
            this.c = e;
            e.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            return;
        }
        k79 k79Var = new k79(R.raw.story_repost, ol.M(42.0f), ol.M(42.0f), true, null);
        this.b = k79Var;
        k79Var.N(view);
        ol.e3(new am1(k79Var, (byte) 8), 450L);
        this.c = null;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Paint paint = this.a;
        rtb rtbVar = this.d;
        try {
            int v0 = wtb.v0(wtb.Yk, rtbVar);
            int v02 = wtb.v0(wtb.Zk, rtbVar);
            if (v0 != this.e || v02 != this.f) {
                this.e = v0;
                this.f = v02;
                paint.setShader(new LinearGradient(0.0f, 0.0f, ol.M(56.0f), ol.M(56.0f), new int[]{v0, v02}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
        canvas.save();
        canvas.translate(getBounds().left, getBounds().top);
        RectF rectF = ol.P;
        rectF.set(0.0f, 0.0f, getBounds().width(), getBounds().height());
        paint.setAlpha(this.g);
        float min = (this.g / 255.0f) * (Math.min(getBounds().width(), getBounds().height()) / 2.0f);
        canvas.drawRoundRect(rectF, min, min, paint);
        canvas.restore();
        Drawable drawable = this.b;
        int M = ol.M(drawable != null ? 20.0f : 15.0f);
        Rect rect = ol.Q;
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
        return ol.M(56.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return ol.M(56.0f);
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
