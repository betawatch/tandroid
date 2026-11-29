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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class n3c extends FrameLayout implements aw5 {
    public final df0 a;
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
    public final /* synthetic */ o3c y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n3c(o3c o3cVar, Context context) {
        super(context);
        this.y = o3cVar;
        this.b = new Paint(1);
        setWillNotDraw(false);
        df0 df0Var = new df0(context);
        this.a = df0Var;
        addView(df0Var, dve.d(20, 20.0f, 51, 12.0f, 10.0f, 0.0f, 0.0f));
    }

    @Override // aw5
    public final void e(RectF rectF) {
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
    }

    @Override // aw5
    public final void f(Canvas canvas, float f) {
        int v0 = brb.v0(brb.d6, this.y.e);
        Paint paint = this.b;
        paint.setColor(v0);
        RectF rectF = hm.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        canvas.drawRoundRect(rectF, hm.L(16.0f), hm.L(16.0f), paint);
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
        o3c o3cVar = this.y;
        TextPaint textPaint = o3cVar.q0;
        wqb wqbVar = o3cVar.e;
        float translationY = getTranslationY();
        Paint paint = this.b;
        if (translationY != 0.0f) {
            paint.setColor(brb.v0(brb.d6, wqbVar));
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
            paint = paint;
        } else {
            canvas2 = canvas;
        }
        if (this.s) {
            paint.setColor(brb.p1(0.06f, brb.v0(brb.G6, wqbVar)));
            RectF rectF = hm.P;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            canvas2.drawRoundRect(rectF, hm.L(16.0f), hm.L(16.0f), paint);
        }
        int L = hm.L(12.0f);
        int width = getWidth() - hm.L(12.0f);
        if (this.d != null) {
            canvas2.save();
            canvas2.translate(hm.L(26.0f) + L, ((hm.L(20.0f) - this.d.getHeight()) / 2.0f) + hm.L(10.0f));
            this.d.draw(canvas2);
            canvas2.restore();
        }
        float f4 = width;
        if (this.f != null) {
            float width2 = f4 - r6.getWidth();
            canvas2.save();
            canvas2.translate(width2, ((hm.L(20.0f) - this.f.getHeight()) / 2.0f) + hm.L(10.0f));
            this.f.draw(canvas2);
            canvas2.restore();
            f = width2 - hm.L(6.0f);
        } else {
            f = f4;
        }
        int v0 = brb.v0(brb.y6, wqbVar);
        if (!this.r || (drawable2 = this.x) == null) {
            f2 = 12.0f;
            f3 = 2.0f;
        } else {
            drawable2.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
            int L2 = hm.L(13.0f);
            int i = (int) f;
            f2 = 12.0f;
            f3 = 2.0f;
            this.x.setBounds(i - L2, hm.L(14.0f), i, hm.L(14.0f) + L2);
            this.x.draw(canvas2);
            f -= hm.L(6.0f) + L2;
        }
        if (this.n && (drawable = this.w) != null) {
            drawable.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
            int L3 = hm.L(f2);
            int i2 = (int) f;
            this.w.setBounds(i2 - L3, hm.L(14.0f), i2, hm.L(14.0f) + L3);
            this.w.draw(canvas2);
        }
        if (this.e != null) {
            canvas2.save();
            canvas2.translate(L, hm.L(34.0f));
            this.e.draw(canvas2);
            canvas2.restore();
        }
        if (this.h != null) {
            float max = Math.max(hm.L(23.0f), textPaint.measureText(this.h) + hm.L(14.0f));
            paint.setColor(brb.v0(this.n ? brb.V8 : brb.U8, wqbVar));
            RectF rectF2 = hm.P;
            rectF2.set(f4 - max, hm.L(34.0f), f4, hm.L(57.0f));
            canvas2.drawRoundRect(rectF2, hm.L(11.5f), hm.L(11.5f), paint);
            textPaint.setColor(brb.v0(brb.W8, wqbVar));
            canvas2.drawText(this.h, rectF2.centerX() - (textPaint.measureText(this.h) / f3), rectF2.centerY() - ((textPaint.ascent() + textPaint.descent()) / f3), textPaint);
        }
        if (!this.c || this.s) {
            return;
        }
        paint.setColor(brb.v0(brb.d7, wqbVar));
        canvas2.drawRect(L, getHeight() - 1, f4, getHeight(), paint);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        StaticLayout staticLayout = this.e;
        int height = (staticLayout == null || staticLayout.getText().length() <= 0) ? 0 : this.e.getHeight();
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(hm.L(48.0f), hm.L(height > hm.L(24.0f) ? 6.0f : 10.0f) + hm.L(34.0f) + height), TLObject.FLAG_30));
    }

    @Override // aw5
    public final /* synthetic */ void setScrimHidden(boolean z) {
        te4.a(this, z);
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        if ((getTranslationY() != 0.0f) != (f != 0.0f)) {
            invalidate();
        }
        super.setTranslationY(f);
    }
}
