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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class d48 extends View implements w6c {
    public final Paint a;
    public final Paint b;
    public final io c;
    public final jp d;
    public int e;
    public float f;
    public ValueAnimator h;

    public d48(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        k93 k93Var = k93.h;
        this.c = new io(this, 0L, 320L, k93Var);
        jp jpVar = new jp(false, true, true);
        this.d = jpVar;
        this.f = 1.0f;
        paint.setColor(d7c.v0(null, d7c.xi, false));
        paint2.setColor(d7c.v0(null, d7c.b5, false));
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(cn.M(4.0f));
        jpVar.setCallback(this);
        jpVar.n(0.35f, 200L, k93Var);
        Paint.Style style = Paint.Style.FILL_AND_STROKE;
        TextPaint textPaint = jpVar.a;
        textPaint.setStyle(style);
        textPaint.setStrokeWidth(cn.M(0.24f));
        textPaint.setStrokeJoin(Paint.Join.ROUND);
        jpVar.w(cn.M(13.3f));
        jpVar.u(d7c.v0(null, d7c.Bi, false));
        jpVar.N = cn.M(64.0f);
        jpVar.b = 1;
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
                ofFloat.addUpdateListener(new qg6(this, (byte) 10));
                this.h.addListener(new qo4(this, (byte) 29));
                y50.p(2.0f, this.h);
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
        jp jpVar = this.d;
        float O = cn.O(12.66f) + jpVar.c();
        float O2 = cn.O(20.3f);
        RectF rectF = cn.P;
        rectF.set((getWidth() - O) / 2.0f, (getHeight() - O2) / 2.0f, (getWidth() + O) / 2.0f, (getHeight() + O2) / 2.0f);
        int i = (int) (f * 255.0f);
        Paint paint = this.b;
        paint.setAlpha(i);
        canvas.drawRoundRect(rectF, cn.M(30.0f), cn.M(30.0f), paint);
        Paint paint2 = this.a;
        paint2.setAlpha(i);
        canvas.drawRoundRect(rectF, cn.M(30.0f), cn.M(30.0f), paint2);
        canvas.save();
        canvas.translate(0.0f, -cn.M(1.0f));
        jpVar.setBounds(0, 0, getWidth(), getHeight());
        jpVar.draw(canvas);
        canvas.restore();
        canvas.restore();
    }

    @Override // w6c
    public final void updateColors() {
        try {
            this.a.setColor(d7c.v0(null, d7c.xi, false));
            this.b.setColor(d7c.v0(null, d7c.b5, false));
            invalidate();
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.d || super.verifyDrawable(drawable);
    }

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
    }
}
