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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class c7f extends FrameLayout implements tv5 {
    public final vf0 a;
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
    public final /* synthetic */ d7f y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c7f(d7f d7fVar, Context context) {
        super(context);
        this.y = d7fVar;
        this.b = new Paint(1);
        setWillNotDraw(false);
        vf0 vf0Var = new vf0(context);
        this.a = vf0Var;
        boolean z = md6.a0;
        addView(vf0Var, f2i.d(20, 20.0f, (z ? 5 : 3) | 48, z ? 0.0f : 12.0f, 10.0f, z ? 12.0f : 0.0f, 0.0f));
    }

    @Override // tv5
    public final void c(RectF rectF) {
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
    }

    @Override // tv5
    public final void d(Canvas canvas, float f) {
        int u0 = eve.u0(eve.X5, this.y.e);
        Paint paint = this.b;
        paint.setColor(u0);
        RectF rectF = pm.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        canvas.drawRoundRect(rectF, pm.M(16.0f), pm.M(16.0f), paint);
        draw(canvas);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        float f;
        float f2;
        float f3;
        RectF rectF;
        Drawable drawable;
        Drawable drawable2;
        d7f d7fVar = this.y;
        TextPaint textPaint = d7fVar.t0;
        ave aveVar = d7fVar.e;
        float translationY = getTranslationY();
        Paint paint = this.b;
        if (translationY != 0.0f) {
            paint.setColor(eve.u0(eve.X5, aveVar));
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
            paint = paint;
        } else {
            canvas2 = canvas;
        }
        if (this.s) {
            paint.setColor(eve.q1(0.06f, eve.u0(eve.A6, aveVar)));
            RectF rectF2 = pm.P;
            rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
            canvas2.drawRoundRect(rectF2, pm.M(16.0f), pm.M(16.0f), paint);
        }
        int M = pm.M(12.0f);
        int width = getWidth() - pm.M(12.0f);
        boolean z = md6.a0;
        if (this.d != null) {
            canvas2.save();
            int M2 = pm.M(26.0f);
            f = 12.0f;
            canvas2.translate(z ? (width - M2) - this.d.getLineRight(0) : M2 + M, ((pm.M(20.0f) - this.d.getHeight()) / 2.0f) + pm.M(10.0f));
            this.d.draw(canvas2);
            canvas2.restore();
        } else {
            f = 12.0f;
        }
        float f4 = z ? M : width;
        if (this.f != null) {
            if (!z) {
                f4 -= r10.getWidth();
            }
            canvas2.save();
            canvas2.translate(f4, ((pm.M(20.0f) - this.f.getHeight()) / 2.0f) + pm.M(10.0f));
            this.f.draw(canvas2);
            canvas2.restore();
            f4 += z ? pm.M(6.0f) + this.f.getWidth() : -pm.M(6.0f);
        }
        int u0 = eve.u0(eve.s6, aveVar);
        if (!this.r || (drawable2 = this.x) == null) {
            f2 = 2.0f;
            f3 = 14.0f;
        } else {
            f3 = 14.0f;
            drawable2.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
            int M3 = pm.M(13.0f);
            Drawable drawable3 = this.x;
            if (z) {
                int i = (int) f4;
                f2 = 2.0f;
                drawable3.setBounds(i, pm.M(14.0f), i + M3, pm.M(14.0f) + M3);
                f4 += pm.M(6.0f) + M3;
            } else {
                f2 = 2.0f;
                int i2 = (int) f4;
                drawable3.setBounds(i2 - M3, pm.M(14.0f), i2, pm.M(14.0f) + M3);
                f4 -= pm.M(6.0f) + M3;
            }
            this.x.draw(canvas2);
        }
        if (this.n && (drawable = this.w) != null) {
            drawable.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
            int M4 = pm.M(f);
            Drawable drawable4 = this.w;
            int i3 = (int) f4;
            if (z) {
                drawable4.setBounds(i3, pm.M(f3), i3 + M4, pm.M(f3) + M4);
            } else {
                drawable4.setBounds(i3 - M4, pm.M(f3), i3, pm.M(f3) + M4);
            }
            this.w.draw(canvas2);
        }
        if (this.e != null) {
            float f5 = M;
            if (z) {
                float f6 = 0.0f;
                for (int i4 = 0; i4 < this.e.getLineCount(); i4++) {
                    f6 = Math.max(f6, this.e.getLineRight(i4));
                }
                f5 = width - f6;
            }
            canvas2.save();
            canvas2.translate(f5, pm.M(34.0f));
            this.e.draw(canvas2);
            canvas2.restore();
        }
        if (this.h != null) {
            float max = Math.max(pm.M(23.0f), textPaint.measureText(this.h) + pm.M(f3));
            paint.setColor(eve.u0(this.n ? eve.P8 : eve.O8, aveVar));
            if (z) {
                rectF = pm.P;
                float f7 = M;
                rectF.set(f7, pm.M(34.0f), max + f7, pm.M(57.0f));
            } else {
                rectF = pm.P;
                float f8 = width;
                rectF.set(f8 - max, pm.M(34.0f), f8, pm.M(57.0f));
            }
            canvas2.drawRoundRect(rectF, pm.M(11.5f), pm.M(11.5f), paint);
            textPaint.setColor(eve.u0(eve.Q8, aveVar));
            canvas2.drawText(this.h, rectF.centerX() - (textPaint.measureText(this.h) / f2), rectF.centerY() - ((textPaint.ascent() + textPaint.descent()) / f2), textPaint);
        }
        if (!this.c || this.s) {
            return;
        }
        paint.setColor(eve.u0(eve.X6, aveVar));
        canvas2.drawRect(M, getHeight() - 1, width, getHeight(), paint);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        StaticLayout staticLayout = this.e;
        int height = (staticLayout == null || staticLayout.getText().length() <= 0) ? 0 : this.e.getHeight();
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(pm.M(48.0f), pm.M(height > pm.M(24.0f) ? 6.0f : 10.0f) + pm.M(34.0f) + height), TLObject.FLAG_30));
    }

    @Override // tv5
    public final /* synthetic */ void setScrimHidden(boolean z) {
        vd4.a(this, z);
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        if ((getTranslationY() != 0.0f) != (f != 0.0f)) {
            invalidate();
        }
        super.setTranslationY(f);
    }
}
