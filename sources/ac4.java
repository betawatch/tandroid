// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ac4 extends TextView {
    public String a;
    public boolean b;
    public float c;
    public ValueAnimator d;
    public final TextPaint e;
    public final Paint f;
    public final RectF h;
    public Drawable n;

    public ac4(Context context) {
        super(context);
        this.e = new TextPaint(1);
        Paint paint = new Paint(1);
        this.f = paint;
        this.h = new RectF();
        paint.setColor(TLObject.FLAG_31);
    }

    public final void a(ac4 ac4Var) {
        ValueAnimator valueAnimator = this.d;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.d = null;
        String str = ac4Var.a;
        boolean z = (str == null || TextUtils.equals(this.a, str)) ? false : true;
        this.a = ac4Var.a;
        this.b = ac4Var.b;
        this.c = ac4Var.c;
        if (z) {
            super.requestLayout();
        }
        invalidate();
    }

    public final float b(String str) {
        if (str == null) {
            return 0.0f;
        }
        TextPaint paint = getPaint();
        TextPaint textPaint = this.e;
        textPaint.set(paint);
        textPaint.setColor(getCurrentTextColor());
        return textPaint.measureText(str) + pl.M(24.0f);
    }

    public final void c(boolean z, boolean z2) {
        if (this.b == z && (z2 || this.d == null)) {
            return;
        }
        this.b = z;
        ValueAnimator valueAnimator = this.d;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.d = null;
        float f = z ? 1.0f : 0.0f;
        if (!z2 || this.a == null || !isAttachedToWindow()) {
            this.c = f;
            invalidate();
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.c, f);
        this.d = ofFloat;
        ofFloat.addUpdateListener(new zb4(this, (byte) 0));
        this.d.setDuration(220L);
        this.d.setInterpolator(j63.f);
        this.d.start();
    }

    public final void d(String str) {
        if (!TextUtils.equals(this.a, str)) {
            boolean z = this.a == null || b(str) > ((float) getMeasuredWidth());
            this.a = str;
            if (z) {
                super.requestLayout();
            } else {
                invalidate();
            }
        }
        c(true, true);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        TextPaint paint = getPaint();
        TextPaint textPaint = this.e;
        textPaint.set(paint);
        textPaint.setColor(getCurrentTextColor());
        float f = this.a == null ? 0.0f : this.c;
        textPaint.set(getPaint());
        textPaint.setColor(getCurrentTextColor());
        float T1 = pl.T1(textPaint.measureText(getText().toString()) + pl.M(8.0f), b(this.a), f);
        float height = getHeight();
        float width = getWidth() - T1;
        float width2 = getWidth();
        RectF rectF = this.h;
        rectF.set(width, 0.0f, width2, height);
        canvas.drawRoundRect(rectF, pl.M(4.0f), pl.M(4.0f), this.f);
        Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
        float f2 = height / 2.0f;
        float A = zt2.A(fontMetrics.ascent, fontMetrics.descent, 2.0f, f2);
        float centerX = rectF.centerX();
        int alpha = textPaint.getAlpha();
        if (f < 1.0f) {
            String charSequence = getText().toString();
            textPaint.setAlpha((int) ((1.0f - f) * alpha));
            canvas.drawText(charSequence, centerX - (textPaint.measureText(charSequence) / 2.0f), A, textPaint);
        }
        if (f > 0.0f) {
            if (this.n == null) {
                this.n = getContext().getResources().getDrawable(R.drawable.video_muted).mutate();
            }
            float measureText = centerX - ((textPaint.measureText(this.a) + pl.M(16.0f)) / 2.0f);
            int i = (int) measureText;
            this.n.setBounds(i, (int) (f2 - pl.M(7.0f)), pl.M(14.0f) + i, (int) (f2 + pl.M(7.0f)));
            this.n.setAlpha((int) (255.0f * f));
            this.n.draw(canvas);
            textPaint.setAlpha((int) (alpha * f));
            canvas.drawText(this.a, measureText + pl.M(16.0f), A, textPaint);
        }
        textPaint.setAlpha(alpha);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        TextPaint paint = getPaint();
        TextPaint textPaint = this.e;
        textPaint.set(paint);
        textPaint.setColor(getCurrentTextColor());
        setMeasuredDimension((int) Math.ceil(Math.max(textPaint.measureText(getText().toString()) + pl.M(8.0f), b(this.a))), View.MeasureSpec.getMode(i2) == 1073741824 ? View.MeasureSpec.getSize(i2) : pl.M(16.0f));
    }
}
