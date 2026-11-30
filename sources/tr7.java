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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class tr7 extends View implements qrb {
    public final Paint a;
    public final Paint b;
    public final mm c;
    public final hn d;
    public int e;
    public float f;
    public ValueAnimator h;

    public tr7(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        v43 v43Var = v43.h;
        this.c = new mm(this, 0L, 320L, v43Var);
        hn hnVar = new hn(false, true, true);
        this.d = hnVar;
        this.f = 1.0f;
        paint.setColor(xrb.w0(null, xrb.Fi, false));
        paint2.setColor(xrb.w0(null, xrb.h5, false));
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(hl.M(4.0f));
        hnVar.setCallback(this);
        hnVar.n(0.35f, 200L, v43Var);
        Paint.Style style = Paint.Style.FILL_AND_STROKE;
        TextPaint textPaint = hnVar.a;
        textPaint.setStyle(style);
        textPaint.setStrokeWidth(hl.M(0.24f));
        textPaint.setStrokeJoin(Paint.Join.ROUND);
        hnVar.w(hl.M(13.3f));
        hnVar.u(xrb.w0(null, xrb.Ji, false));
        hnVar.N = hl.M(64.0f);
        hnVar.b = 1;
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
                ofFloat.addUpdateListener(new gi4(this, (byte) 27));
                this.h.addListener(new cf5(this, (byte) 18));
                b00.o(2.0f, this.h);
                this.h.setDuration(200L);
                this.h.start();
            }
        }
        return r1;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float e = this.c.e(false, this.e > 0 ? 1.0f : 0.0f);
        canvas.save();
        float f = this.f;
        canvas.scale(f * e, f * e, getWidth() / 2.0f, getHeight() / 2.0f);
        hn hnVar = this.d;
        float O = hl.O(12.66f) + hnVar.c();
        float O2 = hl.O(20.3f);
        RectF rectF = hl.P;
        rectF.set((getWidth() - O) / 2.0f, (getHeight() - O2) / 2.0f, (getWidth() + O) / 2.0f, (getHeight() + O2) / 2.0f);
        int i = (int) (e * 255.0f);
        Paint paint = this.b;
        paint.setAlpha(i);
        canvas.drawRoundRect(rectF, hl.M(30.0f), hl.M(30.0f), paint);
        Paint paint2 = this.a;
        paint2.setAlpha(i);
        canvas.drawRoundRect(rectF, hl.M(30.0f), hl.M(30.0f), paint2);
        canvas.save();
        canvas.translate(0.0f, -hl.M(1.0f));
        hnVar.setBounds(0, 0, getWidth(), getHeight());
        hnVar.draw(canvas);
        canvas.restore();
        canvas.restore();
    }

    @Override // qrb
    public final void updateColors() {
        try {
            this.a.setColor(xrb.w0(null, xrb.Fi, false));
            this.b.setColor(xrb.w0(null, xrb.h5, false));
            invalidate();
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.d || super.verifyDrawable(drawable);
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
    }
}
