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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class k4c extends FrameLayout implements iw5 {
    public final de0 a;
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
    public final /* synthetic */ l4c y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k4c(l4c l4cVar, Context context) {
        super(context);
        this.y = l4cVar;
        this.b = new Paint(1);
        setWillNotDraw(false);
        de0 de0Var = new de0(context);
        this.a = de0Var;
        addView(de0Var, rwe.d(20, 20.0f, 51, 12.0f, 10.0f, 0.0f, 0.0f));
    }

    @Override // iw5
    public final void e(RectF rectF) {
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
    }

    @Override // iw5
    public final void f(Canvas canvas, float f) {
        int v0 = xrb.v0(xrb.d6, this.y.e);
        Paint paint = this.b;
        paint.setColor(v0);
        RectF rectF = hl.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        canvas.drawRoundRect(rectF, hl.M(16.0f), hl.M(16.0f), paint);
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
        l4c l4cVar = this.y;
        TextPaint textPaint = l4cVar.q0;
        trb trbVar = l4cVar.e;
        float translationY = getTranslationY();
        Paint paint = this.b;
        if (translationY != 0.0f) {
            paint.setColor(xrb.v0(xrb.d6, trbVar));
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
            paint = paint;
        } else {
            canvas2 = canvas;
        }
        if (this.s) {
            paint.setColor(xrb.p1(0.06f, xrb.v0(xrb.G6, trbVar)));
            RectF rectF = hl.P;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            canvas2.drawRoundRect(rectF, hl.M(16.0f), hl.M(16.0f), paint);
        }
        int M = hl.M(12.0f);
        int width = getWidth() - hl.M(12.0f);
        if (this.d != null) {
            canvas2.save();
            canvas2.translate(hl.M(26.0f) + M, ((hl.M(20.0f) - this.d.getHeight()) / 2.0f) + hl.M(10.0f));
            this.d.draw(canvas2);
            canvas2.restore();
        }
        float f4 = width;
        if (this.f != null) {
            float width2 = f4 - r6.getWidth();
            canvas2.save();
            canvas2.translate(width2, ((hl.M(20.0f) - this.f.getHeight()) / 2.0f) + hl.M(10.0f));
            this.f.draw(canvas2);
            canvas2.restore();
            f = width2 - hl.M(6.0f);
        } else {
            f = f4;
        }
        int v0 = xrb.v0(xrb.y6, trbVar);
        if (!this.r || (drawable2 = this.x) == null) {
            f2 = 12.0f;
            f3 = 2.0f;
        } else {
            drawable2.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
            int M2 = hl.M(13.0f);
            int i = (int) f;
            f2 = 12.0f;
            f3 = 2.0f;
            this.x.setBounds(i - M2, hl.M(14.0f), i, hl.M(14.0f) + M2);
            this.x.draw(canvas2);
            f -= hl.M(6.0f) + M2;
        }
        if (this.n && (drawable = this.w) != null) {
            drawable.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
            int M3 = hl.M(f2);
            int i2 = (int) f;
            this.w.setBounds(i2 - M3, hl.M(14.0f), i2, hl.M(14.0f) + M3);
            this.w.draw(canvas2);
        }
        if (this.e != null) {
            canvas2.save();
            canvas2.translate(M, hl.M(34.0f));
            this.e.draw(canvas2);
            canvas2.restore();
        }
        if (this.h != null) {
            float max = Math.max(hl.M(23.0f), textPaint.measureText(this.h) + hl.M(14.0f));
            paint.setColor(xrb.v0(this.n ? xrb.V8 : xrb.U8, trbVar));
            RectF rectF2 = hl.P;
            rectF2.set(f4 - max, hl.M(34.0f), f4, hl.M(57.0f));
            canvas2.drawRoundRect(rectF2, hl.M(11.5f), hl.M(11.5f), paint);
            textPaint.setColor(xrb.v0(xrb.W8, trbVar));
            canvas2.drawText(this.h, rectF2.centerX() - (textPaint.measureText(this.h) / f3), rectF2.centerY() - ((textPaint.ascent() + textPaint.descent()) / f3), textPaint);
        }
        if (!this.c || this.s) {
            return;
        }
        paint.setColor(xrb.v0(xrb.d7, trbVar));
        canvas2.drawRect(M, getHeight() - 1, f4, getHeight(), paint);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        StaticLayout staticLayout = this.e;
        int height = (staticLayout == null || staticLayout.getText().length() <= 0) ? 0 : this.e.getHeight();
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(hl.M(48.0f), hl.M(height > hl.M(24.0f) ? 6.0f : 10.0f) + hl.M(34.0f) + height), TLObject.FLAG_30));
    }

    @Override // iw5
    public final /* synthetic */ void setScrimHidden(boolean z) {
        se4.a(this, z);
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        if ((getTranslationY() != 0.0f) != (f != 0.0f)) {
            invalidate();
        }
        super.setTranslationY(f);
    }
}
