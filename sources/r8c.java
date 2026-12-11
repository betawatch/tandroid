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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class r8c extends FrameLayout implements tz5 {
    public final lf0 a;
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
    public final /* synthetic */ s8c y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r8c(s8c s8cVar, Context context) {
        super(context);
        this.y = s8cVar;
        this.b = new Paint(1);
        setWillNotDraw(false);
        lf0 lf0Var = new lf0(context);
        this.a = lf0Var;
        addView(lf0Var, b1f.d(20, 20.0f, 51, 12.0f, 10.0f, 0.0f, 0.0f));
    }

    @Override // tz5
    public final void d(RectF rectF) {
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
    }

    @Override // tz5
    public final void e(Canvas canvas, float f) {
        int w0 = jwb.w0(jwb.d6, this.y.e);
        Paint paint = this.b;
        paint.setColor(w0);
        RectF rectF = am.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        canvas.drawRoundRect(rectF, am.M(16.0f), am.M(16.0f), paint);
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
        s8c s8cVar = this.y;
        TextPaint textPaint = s8cVar.q0;
        ewb ewbVar = s8cVar.e;
        float translationY = getTranslationY();
        Paint paint = this.b;
        if (translationY != 0.0f) {
            paint.setColor(jwb.w0(jwb.d6, ewbVar));
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
            paint = paint;
        } else {
            canvas2 = canvas;
        }
        if (this.s) {
            paint.setColor(jwb.r1(0.06f, jwb.w0(jwb.G6, ewbVar)));
            RectF rectF = am.P;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            canvas2.drawRoundRect(rectF, am.M(16.0f), am.M(16.0f), paint);
        }
        int M = am.M(12.0f);
        int width = getWidth() - am.M(12.0f);
        if (this.d != null) {
            canvas2.save();
            canvas2.translate(am.M(26.0f) + M, ((am.M(20.0f) - this.d.getHeight()) / 2.0f) + am.M(10.0f));
            this.d.draw(canvas2);
            canvas2.restore();
        }
        float f4 = width;
        if (this.f != null) {
            float width2 = f4 - r6.getWidth();
            canvas2.save();
            canvas2.translate(width2, ((am.M(20.0f) - this.f.getHeight()) / 2.0f) + am.M(10.0f));
            this.f.draw(canvas2);
            canvas2.restore();
            f = width2 - am.M(6.0f);
        } else {
            f = f4;
        }
        int w0 = jwb.w0(jwb.y6, ewbVar);
        if (!this.r || (drawable2 = this.x) == null) {
            f2 = 12.0f;
            f3 = 2.0f;
        } else {
            drawable2.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN));
            int M2 = am.M(13.0f);
            int i = (int) f;
            f2 = 12.0f;
            f3 = 2.0f;
            this.x.setBounds(i - M2, am.M(14.0f), i, am.M(14.0f) + M2);
            this.x.draw(canvas2);
            f -= am.M(6.0f) + M2;
        }
        if (this.n && (drawable = this.w) != null) {
            drawable.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN));
            int M3 = am.M(f2);
            int i2 = (int) f;
            this.w.setBounds(i2 - M3, am.M(14.0f), i2, am.M(14.0f) + M3);
            this.w.draw(canvas2);
        }
        if (this.e != null) {
            canvas2.save();
            canvas2.translate(M, am.M(34.0f));
            this.e.draw(canvas2);
            canvas2.restore();
        }
        if (this.h != null) {
            float max = Math.max(am.M(23.0f), textPaint.measureText(this.h) + am.M(14.0f));
            paint.setColor(jwb.w0(this.n ? jwb.V8 : jwb.U8, ewbVar));
            RectF rectF2 = am.P;
            rectF2.set(f4 - max, am.M(34.0f), f4, am.M(57.0f));
            canvas2.drawRoundRect(rectF2, am.M(11.5f), am.M(11.5f), paint);
            textPaint.setColor(jwb.w0(jwb.W8, ewbVar));
            canvas2.drawText(this.h, rectF2.centerX() - (textPaint.measureText(this.h) / f3), rectF2.centerY() - ((textPaint.ascent() + textPaint.descent()) / f3), textPaint);
        }
        if (!this.c || this.s) {
            return;
        }
        paint.setColor(jwb.w0(jwb.d7, ewbVar));
        canvas2.drawRect(M, getHeight() - 1, f4, getHeight(), paint);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        StaticLayout staticLayout = this.e;
        int height = (staticLayout == null || staticLayout.getText().length() <= 0) ? 0 : this.e.getHeight();
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(am.M(48.0f), am.M(height > am.M(24.0f) ? 6.0f : 10.0f) + am.M(34.0f) + height), TLObject.FLAG_30));
    }

    @Override // tz5
    public final /* synthetic */ void setScrimHidden(boolean z) {
        ah4.a(this, z);
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        if ((getTranslationY() != 0.0f) != (f != 0.0f)) {
            invalidate();
        }
        super.setTranslationY(f);
    }
}
