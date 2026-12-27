// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.Layout;
import android.text.SpannableString;
import android.text.style.CharacterStyle;
import android.text.style.ClickableSpan;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.TextView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class t14 extends x8b {
    public final mj6 b0;
    public qj6 c0;
    public boolean d0;
    public boolean e0;
    public boolean f0;

    public t14(Context context) {
        super(null, context, true);
        this.b0 = new mj6(this);
    }

    @Override // x8b
    public final ClickableSpan a(int i, int i2) {
        Layout layout = getLayout();
        if (layout == null) {
            return null;
        }
        int paddingLeft = i - getPaddingLeft();
        int paddingTop = i2 - getPaddingTop();
        int lineForVertical = layout.getLineForVertical(paddingTop);
        float f = paddingLeft;
        int offsetForHorizontal = layout.getOffsetForHorizontal(lineForVertical, f);
        float lineLeft = getLayout().getLineLeft(lineForVertical);
        if (lineLeft <= f && layout.getLineWidth(lineForVertical) + lineLeft >= f && paddingTop >= 0 && paddingTop <= layout.getHeight()) {
            ClickableSpan[] clickableSpanArr = (ClickableSpan[]) new SpannableString(layout.getText()).getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
            if (clickableSpanArr.length != 0 && !an.E1()) {
                return clickableSpanArr[0];
            }
        }
        return null;
    }

    @Override // x8b, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.save();
        if (!this.d0) {
            canvas.translate(this.e0 ? 0.0f : getPaddingLeft(), this.f0 ? 0.0f : getPaddingTop());
        }
        if (this.b0.g(canvas)) {
            invalidate();
        }
        canvas.restore();
        super.onDraw(canvas);
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        CharacterStyle characterStyle;
        mj6 mj6Var = this.b0;
        if (mj6Var != null) {
            Layout layout = getLayout();
            ClickableSpan a = a((int) motionEvent.getX(), (int) motionEvent.getY());
            if (a != null && motionEvent.getAction() == 0) {
                qj6 qj6Var = new qj6(a, null, motionEvent.getX(), motionEvent.getY(), 0);
                this.c0 = qj6Var;
                mj6Var.a(qj6Var, null);
                SpannableString spannableString = new SpannableString(layout.getText());
                int spanStart = spannableString.getSpanStart(this.c0.i);
                int spanEnd = spannableString.getSpanEnd(this.c0.i);
                fj6 b = this.c0.b();
                b.d(layout, spanStart, getPaddingTop());
                layout.getSelectionPath(spanStart, spanEnd, b);
                an.i3(new xt3(this, qj6Var, a, (byte) 1), ViewConfiguration.getLongPressTimeout());
                return true;
            }
            if (motionEvent.getAction() == 1) {
                mj6Var.e(true);
                qj6 qj6Var2 = this.c0;
                if (qj6Var2 != null && (characterStyle = qj6Var2.i) == a) {
                    if (characterStyle != null) {
                        ((ClickableSpan) characterStyle).onClick(this);
                    }
                    this.c0 = null;
                    return true;
                }
                this.c0 = null;
            }
            if (motionEvent.getAction() == 3) {
                mj6Var.e(true);
                this.c0 = null;
            }
        }
        return this.c0 != null || super.onTouchEvent(motionEvent);
    }

    @Override // x8b
    public void setDisablePaddingsOffset(boolean z) {
        this.d0 = z;
    }

    @Override // x8b
    public void setDisablePaddingsOffsetX(boolean z) {
        this.e0 = z;
    }

    @Override // x8b
    public void setDisablePaddingsOffsetY(boolean z) {
        this.f0 = z;
    }

    @Override // x8b, android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        super.setText(p24.m(charSequence, getPaint().getFontMetricsInt(), false, null, 0), bufferType);
    }
}
