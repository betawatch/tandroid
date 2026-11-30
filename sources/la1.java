// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.text.Spannable;
import android.text.Spanned;
import android.text.style.CharacterStyle;
import android.text.style.ClickableSpan;
import android.view.MotionEvent;
import android.widget.TextView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class la1 extends TextView {
    public i76 a;
    public t76 b;
    public final p76 c;
    public final /* synthetic */ Paint d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public la1(Context context, Paint paint) {
        super(context);
        this.d = paint;
        this.c = new p76(this);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        i76 i76Var = this.a;
        if (i76Var != null) {
            canvas.drawPath(i76Var, this.d);
        }
        if (this.c.g(canvas)) {
            invalidate();
        }
        super.onDraw(canvas);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (getText() instanceof Spanned) {
            Spanned spanned = (Spanned) getText();
            xac[] xacVarArr = (xac[]) spanned.getSpans(0, spanned.length(), xac.class);
            if (xacVarArr == null || xacVarArr.length <= 0) {
                return;
            }
            i76 i76Var = new i76(true);
            this.a = i76Var;
            i76Var.n = false;
            for (int i3 = 0; i3 < xacVarArr.length; i3++) {
                int spanStart = spanned.getSpanStart(xacVarArr[i3]);
                int spanEnd = spanned.getSpanEnd(xacVarArr[i3]);
                this.a.d(getLayout(), spanStart, 0.0f);
                int i4 = getText() != null ? getPaint().baselineShift : 0;
                i76 i76Var2 = this.a;
                i76Var2.o = i4 != 0 ? gl.M(i4 > 0 ? 5.0f : -2.0f) + i4 : 0;
                getLayout().getSelectionPath(spanStart, spanEnd, this.a);
            }
            this.a.n = true;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Layout layout = getLayout();
        int x = (int) (motionEvent.getX() - 0.0f);
        int y = (int) (motionEvent.getY() - 0.0f);
        int action = motionEvent.getAction();
        p76 p76Var = this.c;
        if (action == 0 || motionEvent.getAction() == 1) {
            int lineForVertical = layout.getLineForVertical(y);
            float f = x;
            int offsetForHorizontal = layout.getOffsetForHorizontal(lineForVertical, f);
            float lineLeft = layout.getLineLeft(lineForVertical);
            if (lineLeft <= f && layout.getLineWidth(lineForVertical) + lineLeft >= f && y >= 0 && y <= layout.getHeight()) {
                Spannable spannable = (Spannable) layout.getText();
                ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                if (clickableSpanArr.length != 0) {
                    p76Var.e(true);
                    if (motionEvent.getAction() != 0) {
                        if (motionEvent.getAction() == 1) {
                            t76 t76Var = this.b;
                            if (t76Var != null) {
                                CharacterStyle characterStyle = t76Var.i;
                                ClickableSpan clickableSpan = clickableSpanArr[0];
                                if (characterStyle == clickableSpan) {
                                    clickableSpan.onClick(this);
                                }
                            }
                            this.b = null;
                        }
                        return true;
                    }
                    t76 t76Var2 = new t76(clickableSpanArr[0], null, motionEvent.getX(), motionEvent.getY(), 0);
                    this.b = t76Var2;
                    t76Var2.d(771751935);
                    p76Var.a(this.b, null);
                    int spanStart = spannable.getSpanStart(this.b.i);
                    int spanEnd = spannable.getSpanEnd(this.b.i);
                    i76 b = this.b.b();
                    b.d(layout, spanStart, 0.0f);
                    layout.getSelectionPath(spanStart, spanEnd, b);
                    return true;
                }
            }
        }
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            p76Var.e(true);
            this.b = null;
        }
        return super.onTouchEvent(motionEvent);
    }
}
