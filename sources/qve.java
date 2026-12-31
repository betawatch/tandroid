// default package

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.text.Layout;
import android.text.TextPaint;
import android.text.TextUtils;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class qve extends hse {
    public int H;
    public float I;
    public ValueAnimator J;
    public Layout x;
    public float y;

    public final void d(String str, boolean z) {
        ValueAnimator valueAnimator = this.J;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.J = null;
        }
        if (!z || getHeight() <= 0 || getTextView().getLayout() == null || TextUtils.equals(str, getText())) {
            this.x = null;
            this.H = -1;
            this.I = 1.0f;
            getTextView().setAlpha(1.0f);
            setText(str);
            return;
        }
        this.x = getTextView().getLayout();
        this.y = getTextView().getTotalPaddingTop() + getTextView().getTop();
        this.H = getHeight();
        this.I = 0.0f;
        setText(str);
        getTextView().setAlpha(0.0f);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.J = ofFloat;
        ofFloat.setDuration(420L);
        this.J.setInterpolator(fa7.O);
        this.J.addUpdateListener(new fbb(this, (byte) 6));
        this.J.addListener(new msa(this, (byte) 14));
        this.J.start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        Layout layout = this.x;
        if (layout == null || this.I >= 1.0f) {
            return;
        }
        TextPaint paint = layout.getPaint();
        int alpha = paint.getAlpha();
        paint.setAlpha((int) ((1.0f - this.I) * alpha));
        canvas.save();
        canvas.translate(getTextView().getTotalPaddingLeft() + getTextView().getLeft(), this.y);
        this.x.draw(canvas);
        canvas.restore();
        paint.setAlpha(alpha);
    }

    @Override // hse, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.H >= 0) {
            setMeasuredDimension(getMeasuredWidth(), Math.round(pm.Y1(this.I, this.H, getMeasuredHeight())));
        }
    }
}
