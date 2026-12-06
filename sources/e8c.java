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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class e8c extends FrameLayout implements ry5 {
    public final gf0 a;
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
    public final /* synthetic */ f8c y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e8c(f8c f8cVar, Context context) {
        super(context);
        this.y = f8cVar;
        this.b = new Paint(1);
        setWillNotDraw(false);
        gf0 gf0Var = new gf0(context);
        this.a = gf0Var;
        addView(gf0Var, n0f.d(20, 20.0f, 51, 12.0f, 10.0f, 0.0f, 0.0f));
    }

    @Override // ry5
    public final void d(RectF rectF) {
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
    }

    @Override // ry5
    public final void e(Canvas canvas, float f) {
        int w0 = svb.w0(svb.d6, this.y.e);
        Paint paint = this.b;
        paint.setColor(w0);
        RectF rectF = ul.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        canvas.drawRoundRect(rectF, ul.M(16.0f), ul.M(16.0f), paint);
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
        f8c f8cVar = this.y;
        TextPaint textPaint = f8cVar.q0;
        nvb nvbVar = f8cVar.e;
        float translationY = getTranslationY();
        Paint paint = this.b;
        if (translationY != 0.0f) {
            paint.setColor(svb.w0(svb.d6, nvbVar));
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
            paint = paint;
        } else {
            canvas2 = canvas;
        }
        if (this.s) {
            paint.setColor(svb.r1(0.06f, svb.w0(svb.G6, nvbVar)));
            RectF rectF = ul.P;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            canvas2.drawRoundRect(rectF, ul.M(16.0f), ul.M(16.0f), paint);
        }
        int M = ul.M(12.0f);
        int width = getWidth() - ul.M(12.0f);
        if (this.d != null) {
            canvas2.save();
            canvas2.translate(ul.M(26.0f) + M, ((ul.M(20.0f) - this.d.getHeight()) / 2.0f) + ul.M(10.0f));
            this.d.draw(canvas2);
            canvas2.restore();
        }
        float f4 = width;
        if (this.f != null) {
            float width2 = f4 - r6.getWidth();
            canvas2.save();
            canvas2.translate(width2, ((ul.M(20.0f) - this.f.getHeight()) / 2.0f) + ul.M(10.0f));
            this.f.draw(canvas2);
            canvas2.restore();
            f = width2 - ul.M(6.0f);
        } else {
            f = f4;
        }
        int w0 = svb.w0(svb.y6, nvbVar);
        if (!this.r || (drawable2 = this.x) == null) {
            f2 = 12.0f;
            f3 = 2.0f;
        } else {
            drawable2.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN));
            int M2 = ul.M(13.0f);
            int i = (int) f;
            f2 = 12.0f;
            f3 = 2.0f;
            this.x.setBounds(i - M2, ul.M(14.0f), i, ul.M(14.0f) + M2);
            this.x.draw(canvas2);
            f -= ul.M(6.0f) + M2;
        }
        if (this.n && (drawable = this.w) != null) {
            drawable.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN));
            int M3 = ul.M(f2);
            int i2 = (int) f;
            this.w.setBounds(i2 - M3, ul.M(14.0f), i2, ul.M(14.0f) + M3);
            this.w.draw(canvas2);
        }
        if (this.e != null) {
            canvas2.save();
            canvas2.translate(M, ul.M(34.0f));
            this.e.draw(canvas2);
            canvas2.restore();
        }
        if (this.h != null) {
            float max = Math.max(ul.M(23.0f), textPaint.measureText(this.h) + ul.M(14.0f));
            paint.setColor(svb.w0(this.n ? svb.V8 : svb.U8, nvbVar));
            RectF rectF2 = ul.P;
            rectF2.set(f4 - max, ul.M(34.0f), f4, ul.M(57.0f));
            canvas2.drawRoundRect(rectF2, ul.M(11.5f), ul.M(11.5f), paint);
            textPaint.setColor(svb.w0(svb.W8, nvbVar));
            canvas2.drawText(this.h, rectF2.centerX() - (textPaint.measureText(this.h) / f3), rectF2.centerY() - ((textPaint.ascent() + textPaint.descent()) / f3), textPaint);
        }
        if (!this.c || this.s) {
            return;
        }
        paint.setColor(svb.w0(svb.d7, nvbVar));
        canvas2.drawRect(M, getHeight() - 1, f4, getHeight(), paint);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        StaticLayout staticLayout = this.e;
        int height = (staticLayout == null || staticLayout.getText().length() <= 0) ? 0 : this.e.getHeight();
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(ul.M(48.0f), ul.M(height > ul.M(24.0f) ? 6.0f : 10.0f) + ul.M(34.0f) + height), TLObject.FLAG_30));
    }

    @Override // ry5
    public final /* synthetic */ void setScrimHidden(boolean z) {
        xg4.a(this, z);
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        if ((getTranslationY() != 0.0f) != (f != 0.0f)) {
            invalidate();
        }
        super.setTranslationY(f);
    }
}
