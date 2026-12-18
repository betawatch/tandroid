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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ejc extends FrameLayout implements x56 {
    public final xf0 a;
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
    public final /* synthetic */ fjc y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ejc(fjc fjcVar, Context context) {
        super(context);
        this.y = fjcVar;
        this.b = new Paint(1);
        setWillNotDraw(false);
        xf0 xf0Var = new xf0(context);
        this.a = xf0Var;
        addView(xf0Var, zdf.d(20, 20.0f, 51, 12.0f, 10.0f, 0.0f, 0.0f));
    }

    @Override // x56
    public final void d(RectF rectF) {
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
    }

    @Override // x56
    public final void f(Canvas canvas, float f) {
        int u0 = j6c.u0(j6c.X5, this.y.e);
        Paint paint = this.b;
        paint.setColor(u0);
        RectF rectF = cm.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        canvas.drawRoundRect(rectF, cm.M(16.0f), cm.M(16.0f), paint);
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
        fjc fjcVar = this.y;
        TextPaint textPaint = fjcVar.t0;
        f6c f6cVar = fjcVar.e;
        float translationY = getTranslationY();
        Paint paint = this.b;
        if (translationY != 0.0f) {
            paint.setColor(j6c.u0(j6c.X5, f6cVar));
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
            paint = paint;
        } else {
            canvas2 = canvas;
        }
        if (this.s) {
            paint.setColor(j6c.p1(0.06f, j6c.u0(j6c.A6, f6cVar)));
            RectF rectF = cm.P;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            canvas2.drawRoundRect(rectF, cm.M(16.0f), cm.M(16.0f), paint);
        }
        int M = cm.M(12.0f);
        int width = getWidth() - cm.M(12.0f);
        if (this.d != null) {
            canvas2.save();
            canvas2.translate(cm.M(26.0f) + M, ((cm.M(20.0f) - this.d.getHeight()) / 2.0f) + cm.M(10.0f));
            this.d.draw(canvas2);
            canvas2.restore();
        }
        float f4 = width;
        if (this.f != null) {
            float width2 = f4 - r6.getWidth();
            canvas2.save();
            canvas2.translate(width2, ((cm.M(20.0f) - this.f.getHeight()) / 2.0f) + cm.M(10.0f));
            this.f.draw(canvas2);
            canvas2.restore();
            f = width2 - cm.M(6.0f);
        } else {
            f = f4;
        }
        int u0 = j6c.u0(j6c.s6, f6cVar);
        if (!this.r || (drawable2 = this.x) == null) {
            f2 = 12.0f;
            f3 = 2.0f;
        } else {
            drawable2.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
            int M2 = cm.M(13.0f);
            int i = (int) f;
            f2 = 12.0f;
            f3 = 2.0f;
            this.x.setBounds(i - M2, cm.M(14.0f), i, cm.M(14.0f) + M2);
            this.x.draw(canvas2);
            f -= cm.M(6.0f) + M2;
        }
        if (this.n && (drawable = this.w) != null) {
            drawable.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
            int M3 = cm.M(f2);
            int i2 = (int) f;
            this.w.setBounds(i2 - M3, cm.M(14.0f), i2, cm.M(14.0f) + M3);
            this.w.draw(canvas2);
        }
        if (this.e != null) {
            canvas2.save();
            canvas2.translate(M, cm.M(34.0f));
            this.e.draw(canvas2);
            canvas2.restore();
        }
        if (this.h != null) {
            float max = Math.max(cm.M(23.0f), textPaint.measureText(this.h) + cm.M(14.0f));
            paint.setColor(j6c.u0(this.n ? j6c.P8 : j6c.O8, f6cVar));
            RectF rectF2 = cm.P;
            rectF2.set(f4 - max, cm.M(34.0f), f4, cm.M(57.0f));
            canvas2.drawRoundRect(rectF2, cm.M(11.5f), cm.M(11.5f), paint);
            textPaint.setColor(j6c.u0(j6c.Q8, f6cVar));
            canvas2.drawText(this.h, rectF2.centerX() - (textPaint.measureText(this.h) / f3), rectF2.centerY() - ((textPaint.ascent() + textPaint.descent()) / f3), textPaint);
        }
        if (!this.c || this.s) {
            return;
        }
        paint.setColor(j6c.u0(j6c.X6, f6cVar));
        canvas2.drawRect(M, getHeight() - 1, f4, getHeight(), paint);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        StaticLayout staticLayout = this.e;
        int height = (staticLayout == null || staticLayout.getText().length() <= 0) ? 0 : this.e.getHeight();
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(cm.M(48.0f), cm.M(height > cm.M(24.0f) ? 6.0f : 10.0f) + cm.M(34.0f) + height), TLObject.FLAG_30));
    }

    @Override // x56
    public final /* synthetic */ void setScrimHidden(boolean z) {
        nk4.b(this, z);
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        if ((getTranslationY() != 0.0f) != (f != 0.0f)) {
            invalidate();
        }
        super.setTranslationY(f);
    }
}
