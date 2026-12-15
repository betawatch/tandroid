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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class tac extends FrameLayout implements s06 {
    public final mf0 a;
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
    public final /* synthetic */ uac y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tac(uac uacVar, Context context) {
        super(context);
        this.y = uacVar;
        this.b = new Paint(1);
        setWillNotDraw(false);
        mf0 mf0Var = new mf0(context);
        this.a = mf0Var;
        addView(mf0Var, j3f.d(20, 20.0f, 51, 12.0f, 10.0f, 0.0f, 0.0f));
    }

    @Override // s06
    public final void d(RectF rectF) {
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
    }

    @Override // s06
    public final void e(Canvas canvas, float f) {
        int u0 = eyb.u0(eyb.X5, this.y.e);
        Paint paint = this.b;
        paint.setColor(u0);
        RectF rectF = bm.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        canvas.drawRoundRect(rectF, bm.M(16.0f), bm.M(16.0f), paint);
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
        uac uacVar = this.y;
        TextPaint textPaint = uacVar.q0;
        ayb aybVar = uacVar.e;
        float translationY = getTranslationY();
        Paint paint = this.b;
        if (translationY != 0.0f) {
            paint.setColor(eyb.u0(eyb.X5, aybVar));
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
            paint = paint;
        } else {
            canvas2 = canvas;
        }
        if (this.s) {
            paint.setColor(eyb.p1(0.06f, eyb.u0(eyb.A6, aybVar)));
            RectF rectF = bm.P;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            canvas2.drawRoundRect(rectF, bm.M(16.0f), bm.M(16.0f), paint);
        }
        int M = bm.M(12.0f);
        int width = getWidth() - bm.M(12.0f);
        if (this.d != null) {
            canvas2.save();
            canvas2.translate(bm.M(26.0f) + M, ((bm.M(20.0f) - this.d.getHeight()) / 2.0f) + bm.M(10.0f));
            this.d.draw(canvas2);
            canvas2.restore();
        }
        float f4 = width;
        if (this.f != null) {
            float width2 = f4 - r6.getWidth();
            canvas2.save();
            canvas2.translate(width2, ((bm.M(20.0f) - this.f.getHeight()) / 2.0f) + bm.M(10.0f));
            this.f.draw(canvas2);
            canvas2.restore();
            f = width2 - bm.M(6.0f);
        } else {
            f = f4;
        }
        int u0 = eyb.u0(eyb.s6, aybVar);
        if (!this.r || (drawable2 = this.x) == null) {
            f2 = 12.0f;
            f3 = 2.0f;
        } else {
            drawable2.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
            int M2 = bm.M(13.0f);
            int i = (int) f;
            f2 = 12.0f;
            f3 = 2.0f;
            this.x.setBounds(i - M2, bm.M(14.0f), i, bm.M(14.0f) + M2);
            this.x.draw(canvas2);
            f -= bm.M(6.0f) + M2;
        }
        if (this.n && (drawable = this.w) != null) {
            drawable.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
            int M3 = bm.M(f2);
            int i2 = (int) f;
            this.w.setBounds(i2 - M3, bm.M(14.0f), i2, bm.M(14.0f) + M3);
            this.w.draw(canvas2);
        }
        if (this.e != null) {
            canvas2.save();
            canvas2.translate(M, bm.M(34.0f));
            this.e.draw(canvas2);
            canvas2.restore();
        }
        if (this.h != null) {
            float max = Math.max(bm.M(23.0f), textPaint.measureText(this.h) + bm.M(14.0f));
            paint.setColor(eyb.u0(this.n ? eyb.P8 : eyb.O8, aybVar));
            RectF rectF2 = bm.P;
            rectF2.set(f4 - max, bm.M(34.0f), f4, bm.M(57.0f));
            canvas2.drawRoundRect(rectF2, bm.M(11.5f), bm.M(11.5f), paint);
            textPaint.setColor(eyb.u0(eyb.Q8, aybVar));
            canvas2.drawText(this.h, rectF2.centerX() - (textPaint.measureText(this.h) / f3), rectF2.centerY() - ((textPaint.ascent() + textPaint.descent()) / f3), textPaint);
        }
        if (!this.c || this.s) {
            return;
        }
        paint.setColor(eyb.u0(eyb.X6, aybVar));
        canvas2.drawRect(M, getHeight() - 1, f4, getHeight(), paint);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        StaticLayout staticLayout = this.e;
        int height = (staticLayout == null || staticLayout.getText().length() <= 0) ? 0 : this.e.getHeight();
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(bm.M(48.0f), bm.M(height > bm.M(24.0f) ? 6.0f : 10.0f) + bm.M(34.0f) + height), TLObject.FLAG_30));
    }

    @Override // s06
    public final /* synthetic */ void setScrimHidden(boolean z) {
        jo4.a(this, z);
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        if ((getTranslationY() != 0.0f) != (f != 0.0f)) {
            invalidate();
        }
        super.setTranslationY(f);
    }
}
