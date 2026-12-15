// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.Layout;
import android.text.SpannableString;
import android.text.style.CharacterStyle;
import android.text.style.ClickableSpan;
import android.view.MotionEvent;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class bd6 extends sva {
    public final rxb O0;
    public final ad6 P0;
    public ed6 Q0;

    public bd6(Context context, rxb rxbVar) {
        super(context);
        this.P0 = new ad6(this);
        this.O0 = rxbVar;
    }

    @Override // sva, android.view.View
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
    @Override // sva, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ClickableSpan clickableSpan;
        CharacterStyle characterStyle;
        ad6 ad6Var = this.P0;
        if (ad6Var != null) {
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
                            ed6 ed6Var = new ed6(clickableSpan, this.O0, motionEvent.getX(), motionEvent.getY(), 0);
                            this.Q0 = ed6Var;
                            ad6Var.a(ed6Var, null);
                            SpannableString spannableString = new SpannableString(layout.getText());
                            int spanStart = spannableString.getSpanStart(this.Q0.i);
                            int spanEnd = spannableString.getSpanEnd(this.Q0.i);
                            tc6 b = this.Q0.b();
                            b.d(layout, spanStart, 0.0f);
                            layout.getSelectionPath(spanStart, spanEnd, b);
                            return true;
                        }
                        if (motionEvent.getAction() == 1) {
                            ad6Var.e(true);
                            ed6 ed6Var2 = this.Q0;
                            if (ed6Var2 != null && (characterStyle = ed6Var2.i) == clickableSpan) {
                                if (characterStyle instanceof ClickableSpan) {
                                    ((ClickableSpan) characterStyle).onClick(this);
                                }
                                this.Q0 = null;
                                return true;
                            }
                            this.Q0 = null;
                        }
                        if (motionEvent.getAction() == 3) {
                            ad6Var.e(true);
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
