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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class mve extends FrameLayout implements f16 {
    public final cg0 a;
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
    public final /* synthetic */ nve y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mve(nve nveVar, Context context) {
        super(context);
        this.y = nveVar;
        this.b = new Paint(1);
        setWillNotDraw(false);
        cg0 cg0Var = new cg0(context);
        this.a = cg0Var;
        addView(cg0Var, nqh.d(20, 20.0f, 51, 12.0f, 10.0f, 0.0f, 0.0f));
    }

    @Override // f16
    public final void d(RectF rectF) {
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
    }

    @Override // f16
    public final void e(Canvas canvas, float f) {
        int u0 = aje.u0(aje.X5, this.y.e);
        Paint paint = this.b;
        paint.setColor(u0);
        RectF rectF = nm.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        canvas.drawRoundRect(rectF, nm.M(16.0f), nm.M(16.0f), paint);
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
        nve nveVar = this.y;
        TextPaint textPaint = nveVar.t0;
        wie wieVar = nveVar.e;
        float translationY = getTranslationY();
        Paint paint = this.b;
        if (translationY != 0.0f) {
            paint.setColor(aje.u0(aje.X5, wieVar));
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
            paint = paint;
        } else {
            canvas2 = canvas;
        }
        if (this.s) {
            paint.setColor(aje.q1(0.06f, aje.u0(aje.A6, wieVar)));
            RectF rectF = nm.P;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            canvas2.drawRoundRect(rectF, nm.M(16.0f), nm.M(16.0f), paint);
        }
        int M = nm.M(12.0f);
        int width = getWidth() - nm.M(12.0f);
        if (this.d != null) {
            canvas2.save();
            canvas2.translate(nm.M(26.0f) + M, ((nm.M(20.0f) - this.d.getHeight()) / 2.0f) + nm.M(10.0f));
            this.d.draw(canvas2);
            canvas2.restore();
        }
        float f4 = width;
        if (this.f != null) {
            float width2 = f4 - r6.getWidth();
            canvas2.save();
            canvas2.translate(width2, ((nm.M(20.0f) - this.f.getHeight()) / 2.0f) + nm.M(10.0f));
            this.f.draw(canvas2);
            canvas2.restore();
            f = width2 - nm.M(6.0f);
        } else {
            f = f4;
        }
        int u0 = aje.u0(aje.s6, wieVar);
        if (!this.r || (drawable2 = this.x) == null) {
            f2 = 12.0f;
            f3 = 2.0f;
        } else {
            drawable2.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
            int M2 = nm.M(13.0f);
            int i = (int) f;
            f2 = 12.0f;
            f3 = 2.0f;
            this.x.setBounds(i - M2, nm.M(14.0f), i, nm.M(14.0f) + M2);
            this.x.draw(canvas2);
            f -= nm.M(6.0f) + M2;
        }
        if (this.n && (drawable = this.w) != null) {
            drawable.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
            int M3 = nm.M(f2);
            int i2 = (int) f;
            this.w.setBounds(i2 - M3, nm.M(14.0f), i2, nm.M(14.0f) + M3);
            this.w.draw(canvas2);
        }
        if (this.e != null) {
            canvas2.save();
            canvas2.translate(M, nm.M(34.0f));
            this.e.draw(canvas2);
            canvas2.restore();
        }
        if (this.h != null) {
            float max = Math.max(nm.M(23.0f), textPaint.measureText(this.h) + nm.M(14.0f));
            paint.setColor(aje.u0(this.n ? aje.P8 : aje.O8, wieVar));
            RectF rectF2 = nm.P;
            rectF2.set(f4 - max, nm.M(34.0f), f4, nm.M(57.0f));
            canvas2.drawRoundRect(rectF2, nm.M(11.5f), nm.M(11.5f), paint);
            textPaint.setColor(aje.u0(aje.Q8, wieVar));
            canvas2.drawText(this.h, rectF2.centerX() - (textPaint.measureText(this.h) / f3), rectF2.centerY() - ((textPaint.ascent() + textPaint.descent()) / f3), textPaint);
        }
        if (!this.c || this.s) {
            return;
        }
        paint.setColor(aje.u0(aje.X6, wieVar));
        canvas2.drawRect(M, getHeight() - 1, f4, getHeight(), paint);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        StaticLayout staticLayout = this.e;
        int height = (staticLayout == null || staticLayout.getText().length() <= 0) ? 0 : this.e.getHeight();
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(nm.M(48.0f), nm.M(height > nm.M(24.0f) ? 6.0f : 10.0f) + nm.M(34.0f) + height), TLObject.FLAG_30));
    }

    @Override // f16
    public final /* synthetic */ void setScrimHidden(boolean z) {
        rh4.b(this, z);
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        if ((getTranslationY() != 0.0f) != (f != 0.0f)) {
            invalidate();
        }
        super.setTranslationY(f);
    }
}
