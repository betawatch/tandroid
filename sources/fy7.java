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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class fy7 extends View implements h0c {
    public final Paint a;
    public final Paint b;
    public final gn c;
    public final io d;
    public int e;
    public float f;
    public ValueAnimator h;

    public fy7(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        a73 a73Var = a73.h;
        this.c = new gn(this, 0L, 320L, a73Var);
        io ioVar = new io(false, true, true);
        this.d = ioVar;
        this.f = 1.0f;
        paint.setColor(p0c.v0(null, p0c.xi, false));
        paint2.setColor(p0c.v0(null, p0c.b5, false));
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(bm.M(4.0f));
        ioVar.setCallback(this);
        ioVar.n(0.35f, 200L, a73Var);
        Paint.Style style = Paint.Style.FILL_AND_STROKE;
        TextPaint textPaint = ioVar.a;
        textPaint.setStyle(style);
        textPaint.setStrokeWidth(bm.M(0.24f));
        textPaint.setStrokeJoin(Paint.Join.ROUND);
        ioVar.w(bm.M(13.3f));
        ioVar.u(p0c.v0(null, p0c.Bi, false));
        ioVar.N = bm.M(64.0f);
        ioVar.b = 1;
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
                ofFloat.addUpdateListener(new hg6(this, (byte) 7));
                this.h.addListener(new xx4(this, (byte) 27));
                o40.p(2.0f, this.h);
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
        io ioVar = this.d;
        float O = bm.O(12.66f) + ioVar.c();
        float O2 = bm.O(20.3f);
        RectF rectF = bm.P;
        rectF.set((getWidth() - O) / 2.0f, (getHeight() - O2) / 2.0f, (getWidth() + O) / 2.0f, (getHeight() + O2) / 2.0f);
        int i = (int) (f * 255.0f);
        Paint paint = this.b;
        paint.setAlpha(i);
        canvas.drawRoundRect(rectF, bm.M(30.0f), bm.M(30.0f), paint);
        Paint paint2 = this.a;
        paint2.setAlpha(i);
        canvas.drawRoundRect(rectF, bm.M(30.0f), bm.M(30.0f), paint2);
        canvas.save();
        canvas.translate(0.0f, -bm.M(1.0f));
        ioVar.setBounds(0, 0, getWidth(), getHeight());
        ioVar.draw(canvas);
        canvas.restore();
        canvas.restore();
    }

    @Override // h0c
    public final void updateColors() {
        try {
            this.a.setColor(p0c.v0(null, p0c.xi, false));
            this.b.setColor(p0c.v0(null, p0c.b5, false));
            invalidate();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.d || super.verifyDrawable(drawable);
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
    }
}
