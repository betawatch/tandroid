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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class gv7 extends View implements kvb {
    public final Paint a;
    public final Paint b;
    public final zm c;
    public final zn d;
    public int e;
    public float f;
    public ValueAnimator h;

    public gv7(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        n63 n63Var = n63.h;
        this.c = new zm(this, 0L, 320L, n63Var);
        zn znVar = new zn(false, true, true);
        this.d = znVar;
        this.f = 1.0f;
        paint.setColor(svb.x0(null, svb.Di, false));
        paint2.setColor(svb.x0(null, svb.h5, false));
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(ul.M(4.0f));
        znVar.setCallback(this);
        znVar.n(0.35f, 200L, n63Var);
        Paint.Style style = Paint.Style.FILL_AND_STROKE;
        TextPaint textPaint = znVar.a;
        textPaint.setStyle(style);
        textPaint.setStrokeWidth(ul.M(0.24f));
        textPaint.setStrokeJoin(Paint.Join.ROUND);
        znVar.w(ul.M(13.3f));
        znVar.u(svb.x0(null, svb.Hi, false));
        znVar.N = ul.M(64.0f);
        znVar.b = 1;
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
                ofFloat.addUpdateListener(new ud6(this, (byte) 4));
                this.h.addListener(new xw4(this, (byte) 24));
                f10.o(2.0f, this.h);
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
        zn znVar = this.d;
        float O = ul.O(12.66f) + znVar.c();
        float O2 = ul.O(20.3f);
        RectF rectF = ul.P;
        rectF.set((getWidth() - O) / 2.0f, (getHeight() - O2) / 2.0f, (getWidth() + O) / 2.0f, (getHeight() + O2) / 2.0f);
        int i = (int) (e * 255.0f);
        Paint paint = this.b;
        paint.setAlpha(i);
        canvas.drawRoundRect(rectF, ul.M(30.0f), ul.M(30.0f), paint);
        Paint paint2 = this.a;
        paint2.setAlpha(i);
        canvas.drawRoundRect(rectF, ul.M(30.0f), ul.M(30.0f), paint2);
        canvas.save();
        canvas.translate(0.0f, -ul.M(1.0f));
        znVar.setBounds(0, 0, getWidth(), getHeight());
        znVar.draw(canvas);
        canvas.restore();
        canvas.restore();
    }

    @Override // kvb
    public final void updateColors() {
        try {
            this.a.setColor(svb.x0(null, svb.Di, false));
            this.b.setColor(svb.x0(null, svb.h5, false));
            invalidate();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.d || super.verifyDrawable(drawable);
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
    }
}
