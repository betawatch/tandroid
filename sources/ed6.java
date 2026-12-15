// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.Layout;
import android.text.SpannableString;
import android.text.style.CharacterStyle;
import android.text.style.ClickableSpan;
import android.view.MotionEvent;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ed6 extends wva {
    public final ayb O0;
    public final dd6 P0;
    public hd6 Q0;

    public ed6(Context context, ayb aybVar) {
        super(context);
        this.P0 = new dd6(this);
        this.O0 = aybVar;
    }

    @Override // wva, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        canvas.translate(getLayoutX(), getLayoutY());
        if (this.P0.g(canvas)) {
            invalidate();
        }
        canvas.restore();
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00d4  */
    @Override // wva, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ClickableSpan clickableSpan;
        CharacterStyle characterStyle;
        dd6 dd6Var = this.P0;
        if (dd6Var != null) {
            Layout layout = getLayout();
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            Layout layout2 = getLayout();
            if (layout2 != null) {
                int layoutX = (int) (x - getLayoutX());
                int layoutY = (int) (y - getLayoutY());
                int lineForVertical = layout2.getLineForVertical(layoutY);
                float f = layoutX;
                int offsetForHorizontal = layout2.getOffsetForHorizontal(lineForVertical, f);
                float lineLeft = layout2.getLineLeft(lineForVertical);
                if (lineLeft <= f && layout2.getLineWidth(lineForVertical) + lineLeft >= f && layoutY >= 0 && layoutY <= layout2.getHeight()) {
                    ClickableSpan[] clickableSpanArr = (ClickableSpan[]) new SpannableString(layout2.getText()).getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                    if (clickableSpanArr.length != 0 && !bm.D1()) {
                        clickableSpan = clickableSpanArr[0];
                        if (clickableSpan == null && motionEvent.getAction() == 0) {
                            hd6 hd6Var = new hd6(clickableSpan, this.O0, motionEvent.getX(), motionEvent.getY(), 0);
                            this.Q0 = hd6Var;
                            dd6Var.a(hd6Var, null);
                            SpannableString spannableString = new SpannableString(layout.getText());
                            int spanStart = spannableString.getSpanStart(this.Q0.i);
                            int spanEnd = spannableString.getSpanEnd(this.Q0.i);
                            wc6 b = this.Q0.b();
                            b.d(layout, spanStart, 0.0f);
                            layout.getSelectionPath(spanStart, spanEnd, b);
                            return true;
                        }
                        if (motionEvent.getAction() == 1) {
                            dd6Var.e(true);
                            hd6 hd6Var2 = this.Q0;
                            if (hd6Var2 != null && (characterStyle = hd6Var2.i) == clickableSpan) {
                                if (characterStyle instanceof ClickableSpan) {
                                    ((ClickableSpan) characterStyle).onClick(this);
                                }
                                this.Q0 = null;
                                return true;
                            }
                            this.Q0 = null;
                        }
                        if (motionEvent.getAction() == 3) {
                            dd6Var.e(true);
                            this.Q0 = null;
                        }
                    }
                }
            }
            clickableSpan = null;
            if (clickableSpan == null) {
            }
            if (motionEvent.getAction() == 1) {
            }
            if (motionEvent.getAction() == 3) {
            }
        }
        return this.Q0 != null || super.onTouchEvent(motionEvent);
    }
}
