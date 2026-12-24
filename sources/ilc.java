// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ilc extends FrameLayout implements f76 {
    public final yg0 a;
    public final Paint b;
    public boolean c;
    public StaticLayout d;
    public StaticLayout e;
    public StaticLayout f;
    public String h;
    public boolean n;
    public boolean r;
    public boolean s;
    public Drawable w;
    public Drawable x;
    public final /* synthetic */ jlc y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ilc(jlc jlcVar, Context context) {
        super(context);
        this.y = jlcVar;
        this.b = new Paint(1);
        setWillNotDraw(false);
        yg0 yg0Var = new yg0(context);
        this.a = yg0Var;
        addView(yg0Var, mgf.d(20, 20.0f, 51, 12.0f, 10.0f, 0.0f, 0.0f));
    }

    @Override // f76
    public final void d(RectF rectF) {
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
    }

    @Override // f76
    public final void e(Canvas canvas, float f) {
        int u0 = l8c.u0(l8c.X5, this.y.e);
        Paint paint = this.b;
        paint.setColor(u0);
        RectF rectF = cn.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        canvas.drawRoundRect(rectF, cn.M(16.0f), cn.M(16.0f), paint);
        draw(canvas);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        float f;
        float f2;
        float f3;
        Drawable drawable;
        Drawable drawable2;
        jlc jlcVar = this.y;
        TextPaint textPaint = jlcVar.t0;
        h8c h8cVar = jlcVar.e;
        float translationY = getTranslationY();
        Paint paint = this.b;
        if (translationY != 0.0f) {
            paint.setColor(l8c.u0(l8c.X5, h8cVar));
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
            paint = paint;
        } else {
            canvas2 = canvas;
        }
        if (this.s) {
            paint.setColor(l8c.q1(0.06f, l8c.u0(l8c.A6, h8cVar)));
            RectF rectF = cn.P;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            canvas2.drawRoundRect(rectF, cn.M(16.0f), cn.M(16.0f), paint);
        }
        int M = cn.M(12.0f);
        int width = getWidth() - cn.M(12.0f);
        if (this.d != null) {
            canvas2.save();
            canvas2.translate(cn.M(26.0f) + M, ((cn.M(20.0f) - this.d.getHeight()) / 2.0f) + cn.M(10.0f));
            this.d.draw(canvas2);
            canvas2.restore();
        }
        float f4 = width;
        if (this.f != null) {
            float width2 = f4 - r6.getWidth();
            canvas2.save();
            canvas2.translate(width2, ((cn.M(20.0f) - this.f.getHeight()) / 2.0f) + cn.M(10.0f));
            this.f.draw(canvas2);
            canvas2.restore();
            f = width2 - cn.M(6.0f);
        } else {
            f = f4;
        }
        int u0 = l8c.u0(l8c.s6, h8cVar);
        if (!this.r || (drawable2 = this.x) == null) {
            f2 = 12.0f;
            f3 = 2.0f;
        } else {
            drawable2.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
            int M2 = cn.M(13.0f);
            int i = (int) f;
            f2 = 12.0f;
            f3 = 2.0f;
            this.x.setBounds(i - M2, cn.M(14.0f), i, cn.M(14.0f) + M2);
            this.x.draw(canvas2);
            f -= cn.M(6.0f) + M2;
        }
        if (this.n && (drawable = this.w) != null) {
            drawable.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
            int M3 = cn.M(f2);
            int i2 = (int) f;
            this.w.setBounds(i2 - M3, cn.M(14.0f), i2, cn.M(14.0f) + M3);
            this.w.draw(canvas2);
        }
        if (this.e != null) {
            canvas2.save();
            canvas2.translate(M, cn.M(34.0f));
            this.e.draw(canvas2);
            canvas2.restore();
        }
        if (this.h != null) {
            float max = Math.max(cn.M(23.0f), textPaint.measureText(this.h) + cn.M(14.0f));
            paint.setColor(l8c.u0(this.n ? l8c.P8 : l8c.O8, h8cVar));
            RectF rectF2 = cn.P;
            rectF2.set(f4 - max, cn.M(34.0f), f4, cn.M(57.0f));
            canvas2.drawRoundRect(rectF2, cn.M(11.5f), cn.M(11.5f), paint);
            textPaint.setColor(l8c.u0(l8c.Q8, h8cVar));
            canvas2.drawText(this.h, rectF2.centerX() - (textPaint.measureText(this.h) / f3), rectF2.centerY() - ((textPaint.ascent() + textPaint.descent()) / f3), textPaint);
        }
        if (!this.c || this.s) {
            return;
        }
        paint.setColor(l8c.u0(l8c.X6, h8cVar));
        canvas2.drawRect(M, getHeight() - 1, f4, getHeight(), paint);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        StaticLayout staticLayout = this.e;
        int height = (staticLayout == null || staticLayout.getText().length() <= 0) ? 0 : this.e.getHeight();
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(cn.M(48.0f), cn.M(height > cn.M(24.0f) ? 6.0f : 10.0f) + cn.M(34.0f) + height), TLObject.FLAG_30));
    }

    @Override // f76
    public final /* synthetic */ void setScrimHidden(boolean z) {
        rl4.b(this, z);
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        if ((getTranslationY() != 0.0f) != (f != 0.0f)) {
            invalidate();
        }
        super.setTranslationY(f);
    }
}
