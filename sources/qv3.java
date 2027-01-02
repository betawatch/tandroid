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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class qv3 extends coa {
    public final u76 b0;
    public y76 c0;
    public boolean d0;
    public boolean e0;
    public boolean f0;

    public qv3(Context context) {
        super(null, context, true);
        this.b0 = new u76(this);
    }

    @Override // coa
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
            if (clickableSpanArr.length != 0 && !pm.E1()) {
                return clickableSpanArr[0];
            }
        }
        return null;
    }

    @Override // coa, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.save();
        if (!this.d0) {
            canvas.translate(this.e0 ? 0.0f : getPaddingLeft(), this.f0 ? 0.0f : getPaddingTop());
        }
        if (this.b0.h(canvas)) {
            invalidate();
        }
        canvas.restore();
        super.onDraw(canvas);
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        CharacterStyle characterStyle;
        u76 u76Var = this.b0;
        if (u76Var != null) {
            Layout layout = getLayout();
            ClickableSpan a = a((int) motionEvent.getX(), (int) motionEvent.getY());
            if (a != null && motionEvent.getAction() == 0) {
                y76 y76Var = new y76(a, null, motionEvent.getX(), motionEvent.getY(), 0);
                this.c0 = y76Var;
                u76Var.a(y76Var, null);
                SpannableString spannableString = new SpannableString(layout.getText());
                int spanStart = spannableString.getSpanStart(this.c0.i);
                int spanEnd = spannableString.getSpanEnd(this.c0.i);
                n76 b = this.c0.b();
                b.d(layout, spanStart, getPaddingTop());
                layout.getSelectionPath(spanStart, spanEnd, b);
                pm.i3(new yn3(this, y76Var, a, (byte) 1), ViewConfiguration.getLongPressTimeout());
                return true;
            }
            if (motionEvent.getAction() == 1) {
                u76Var.f(true);
                y76 y76Var2 = this.c0;
                if (y76Var2 != null && (characterStyle = y76Var2.i) == a) {
                    if (characterStyle != null) {
                        ((ClickableSpan) characterStyle).onClick(this);
                    }
                    this.c0 = null;
                    return true;
                }
                this.c0 = null;
            }
            if (motionEvent.getAction() == 3) {
                u76Var.f(true);
                this.c0 = null;
            }
        }
        return this.c0 != null || super.onTouchEvent(motionEvent);
    }

    @Override // coa
    public void setDisablePaddingsOffset(boolean z) {
        this.d0 = z;
    }

    @Override // coa
    public void setDisablePaddingsOffsetX(boolean z) {
        this.e0 = z;
    }

    @Override // coa
    public void setDisablePaddingsOffsetY(boolean z) {
        this.f0 = z;
    }

    @Override // coa, android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        super.setText(lw3.m(charSequence, getPaint().getFontMetricsInt(), false, null, 0), bufferType);
    }
}
