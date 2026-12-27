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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class s14 extends y7b {
    public final kj6 b0;
    public oj6 c0;
    public boolean d0;
    public boolean e0;
    public boolean f0;

    public s14(Context context) {
        super(null, context, true);
        this.b0 = new kj6(this);
    }

    @Override // y7b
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

    @Override // y7b, android.widget.TextView, android.view.View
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
        kj6 kj6Var = this.b0;
        if (kj6Var != null) {
            Layout layout = getLayout();
            ClickableSpan a = a((int) motionEvent.getX(), (int) motionEvent.getY());
            if (a != null && motionEvent.getAction() == 0) {
                oj6 oj6Var = new oj6(a, null, motionEvent.getX(), motionEvent.getY(), 0);
                this.c0 = oj6Var;
                kj6Var.a(oj6Var, null);
                SpannableString spannableString = new SpannableString(layout.getText());
                int spanStart = spannableString.getSpanStart(this.c0.i);
                int spanEnd = spannableString.getSpanEnd(this.c0.i);
                dj6 b = this.c0.b();
                b.d(layout, spanStart, getPaddingTop());
                layout.getSelectionPath(spanStart, spanEnd, b);
                an.i3(new wt3(this, oj6Var, a, (byte) 1), ViewConfiguration.getLongPressTimeout());
                return true;
            }
            if (motionEvent.getAction() == 1) {
                kj6Var.e(true);
                oj6 oj6Var2 = this.c0;
                if (oj6Var2 != null && (characterStyle = oj6Var2.i) == a) {
                    if (characterStyle != null) {
                        ((ClickableSpan) characterStyle).onClick(this);
                    }
                    this.c0 = null;
                    return true;
                }
                this.c0 = null;
            }
            if (motionEvent.getAction() == 3) {
                kj6Var.e(true);
                this.c0 = null;
            }
        }
        return this.c0 != null || super.onTouchEvent(motionEvent);
    }

    @Override // y7b
    public void setDisablePaddingsOffset(boolean z) {
        this.d0 = z;
    }

    @Override // y7b
    public void setDisablePaddingsOffsetX(boolean z) {
        this.e0 = z;
    }

    @Override // y7b
    public void setDisablePaddingsOffsetY(boolean z) {
        this.f0 = z;
    }

    @Override // y7b, android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        super.setText(o24.m(charSequence, getPaint().getFontMetricsInt(), false, null, 0), bufferType);
    }
}
