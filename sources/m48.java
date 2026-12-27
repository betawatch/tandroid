// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class m48 extends View implements hrd {
    public final Paint a;
    public final Paint b;
    public final go c;
    public final hp d;
    public int e;
    public float f;
    public ValueAnimator h;

    public m48(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        d93 d93Var = d93.h;
        this.c = new go(this, 0L, 320L, d93Var);
        hp hpVar = new hp(false, true, true);
        this.d = hpVar;
        this.f = 1.0f;
        paint.setColor(ord.v0(null, ord.xi, false));
        paint2.setColor(ord.v0(null, ord.b5, false));
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(an.M(4.0f));
        hpVar.setCallback(this);
        hpVar.n(0.35f, 200L, d93Var);
        Paint.Style style = Paint.Style.FILL_AND_STROKE;
        TextPaint textPaint = hpVar.a;
        textPaint.setStyle(style);
        textPaint.setStrokeWidth(an.M(0.24f));
        textPaint.setStrokeJoin(Paint.Join.ROUND);
        hpVar.w(an.M(13.3f));
        hpVar.u(ord.v0(null, ord.Bi, false));
        hpVar.N = an.M(64.0f);
        hpVar.b = 1;
    }

    public final boolean a(int i) {
        int i2 = this.e;
        if (i2 != i) {
            r1 = i2 < i;
            this.e = i;
            this.d.t(i > 0 ? String.valueOf(i) : "", true, true);
            if (r1) {
                ValueAnimator valueAnimator = this.h;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.h = null;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.h = ofFloat;
                ofFloat.addUpdateListener(new lg6(this, (byte) 10));
                this.h.addListener(new jo4(this, (byte) 29));
                w50.p(2.0f, this.h);
                this.h.setDuration(200L);
                this.h.start();
            }
        }
        return r1;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f = this.c.f(false, this.e > 0 ? 1.0f : 0.0f);
        canvas.save();
        float f2 = this.f;
        canvas.scale(f2 * f, f2 * f, getWidth() / 2.0f, getHeight() / 2.0f);
        hp hpVar = this.d;
        float O = an.O(12.66f) + hpVar.c();
        float O2 = an.O(20.3f);
        RectF rectF = an.P;
        rectF.set((getWidth() - O) / 2.0f, (getHeight() - O2) / 2.0f, (getWidth() + O) / 2.0f, (getHeight() + O2) / 2.0f);
        int i = (int) (f * 255.0f);
        Paint paint = this.b;
        paint.setAlpha(i);
        canvas.drawRoundRect(rectF, an.M(30.0f), an.M(30.0f), paint);
        Paint paint2 = this.a;
        paint2.setAlpha(i);
        canvas.drawRoundRect(rectF, an.M(30.0f), an.M(30.0f), paint2);
        canvas.save();
        canvas.translate(0.0f, -an.M(1.0f));
        hpVar.setBounds(0, 0, getWidth(), getHeight());
        hpVar.draw(canvas);
        canvas.restore();
        canvas.restore();
    }

    @Override // hrd
    public final void updateColors() {
        try {
            this.a.setColor(ord.v0(null, ord.xi, false));
            this.b.setColor(ord.v0(null, ord.b5, false));
            invalidate();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.d || super.verifyDrawable(drawable);
    }

    @Override // hrd
    public final void addColorKeys(HashSet hashSet) {
    }
}
