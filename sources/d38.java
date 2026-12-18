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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class d38 extends View implements c6c {
    public final Paint a;
    public final Paint b;
    public final hn c;
    public final jo d;
    public int e;
    public float f;
    public ValueAnimator h;

    public d38(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        i83 i83Var = i83.h;
        this.c = new hn(this, 0L, 320L, i83Var);
        jo joVar = new jo(false, true, true);
        this.d = joVar;
        this.f = 1.0f;
        paint.setColor(j6c.v0(null, j6c.xi, false));
        paint2.setColor(j6c.v0(null, j6c.b5, false));
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(cm.M(4.0f));
        joVar.setCallback(this);
        joVar.n(0.35f, 200L, i83Var);
        Paint.Style style = Paint.Style.FILL_AND_STROKE;
        TextPaint textPaint = joVar.a;
        textPaint.setStyle(style);
        textPaint.setStrokeWidth(cm.M(0.24f));
        textPaint.setStrokeJoin(Paint.Join.ROUND);
        joVar.w(cm.M(13.3f));
        joVar.u(j6c.v0(null, j6c.Bi, false));
        joVar.N = cm.M(64.0f);
        joVar.b = 1;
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
                ofFloat.addUpdateListener(new yk6(this, (byte) 8));
                this.h.addListener(new g15(this, (byte) 27));
                y40.p(2.0f, this.h);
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
        jo joVar = this.d;
        float O = cm.O(12.66f) + joVar.c();
        float O2 = cm.O(20.3f);
        RectF rectF = cm.P;
        rectF.set((getWidth() - O) / 2.0f, (getHeight() - O2) / 2.0f, (getWidth() + O) / 2.0f, (getHeight() + O2) / 2.0f);
        int i = (int) (e * 255.0f);
        Paint paint = this.b;
        paint.setAlpha(i);
        canvas.drawRoundRect(rectF, cm.M(30.0f), cm.M(30.0f), paint);
        Paint paint2 = this.a;
        paint2.setAlpha(i);
        canvas.drawRoundRect(rectF, cm.M(30.0f), cm.M(30.0f), paint2);
        canvas.save();
        canvas.translate(0.0f, -cm.M(1.0f));
        joVar.setBounds(0, 0, getWidth(), getHeight());
        joVar.draw(canvas);
        canvas.restore();
        canvas.restore();
    }

    @Override // c6c
    public final void updateColors() {
        try {
            this.a.setColor(j6c.v0(null, j6c.xi, false));
            this.b.setColor(j6c.v0(null, j6c.b5, false));
            invalidate();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.d || super.verifyDrawable(drawable);
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
    }
}
