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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class sr7 extends View implements xue {
    public final Paint a;
    public final Paint b;
    public final un c;
    public final wo d;
    public int e;
    public float f;
    public ValueAnimator h;

    public sr7(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        q33 q33Var = q33.h;
        this.c = new un(this, 0L, 320L, q33Var);
        wo woVar = new wo(false, true, true);
        this.d = woVar;
        this.f = 1.0f;
        paint.setColor(eve.v0(null, eve.xi, false));
        paint2.setColor(eve.v0(null, eve.b5, false));
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(pm.M(4.0f));
        woVar.setCallback(this);
        woVar.n(0.35f, 200L, q33Var);
        Paint.Style style = Paint.Style.FILL_AND_STROKE;
        TextPaint textPaint = woVar.a;
        textPaint.setStyle(style);
        textPaint.setStrokeWidth(pm.M(0.24f));
        textPaint.setStrokeJoin(Paint.Join.ROUND);
        woVar.w(pm.M(13.3f));
        woVar.u(eve.v0(null, eve.Bi, false));
        woVar.N = pm.M(64.0f);
        woVar.b = 1;
    }

    public final boolean a(int i) {
        int i2 = this.e;
        if (i2 == i) {
            return false;
        }
        boolean z = i2 < i;
        this.e = i;
        this.d.t(i > 0 ? String.valueOf(i) : "", true, true);
        if (z) {
            ValueAnimator valueAnimator = this.h;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.h = null;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.h = ofFloat;
            ofFloat.addUpdateListener(new x46(this, (byte) 10));
            this.h.addListener(new rr7(this, (byte) 0));
            b50.p(2.0f, this.h);
            this.h.setDuration(200L);
            this.h.start();
        }
        return z;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f = this.c.f(false, this.e > 0 ? 1.0f : 0.0f);
        canvas.save();
        float f2 = this.f;
        canvas.scale(f2 * f, f2 * f, getWidth() / 2.0f, getHeight() / 2.0f);
        wo woVar = this.d;
        float O = pm.O(12.66f) + woVar.c();
        float O2 = pm.O(20.3f);
        RectF rectF = pm.P;
        rectF.set((getWidth() - O) / 2.0f, (getHeight() - O2) / 2.0f, (getWidth() + O) / 2.0f, (getHeight() + O2) / 2.0f);
        int i = (int) (f * 255.0f);
        Paint paint = this.b;
        paint.setAlpha(i);
        canvas.drawRoundRect(rectF, pm.M(30.0f), pm.M(30.0f), paint);
        Paint paint2 = this.a;
        paint2.setAlpha(i);
        canvas.drawRoundRect(rectF, pm.M(30.0f), pm.M(30.0f), paint2);
        canvas.save();
        canvas.translate(0.0f, -pm.M(1.0f));
        woVar.setBounds(0, 0, getWidth(), getHeight());
        woVar.draw(canvas);
        canvas.restore();
        canvas.restore();
    }

    @Override // xue
    public final void updateColors() {
        try {
            this.a.setColor(eve.v0(null, eve.xi, false));
            this.b.setColor(eve.v0(null, eve.b5, false));
            invalidate();
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.d || super.verifyDrawable(drawable);
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }
}
