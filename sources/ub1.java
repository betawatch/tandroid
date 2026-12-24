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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class ub1 extends TextView {
    public kd6 a;
    public vd6 b;
    public final rd6 c;
    public final /* synthetic */ Paint d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ub1(Context context, Paint paint) {
        super(context);
        this.d = paint;
        this.c = new rd6(this);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        kd6 kd6Var = this.a;
        if (kd6Var != null) {
            canvas.drawPath(kd6Var, this.d);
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
            clc[] clcVarArr = (clc[]) spanned.getSpans(0, spanned.length(), clc.class);
            if (clcVarArr == null || clcVarArr.length <= 0) {
                return;
            }
            kd6 kd6Var = new kd6(true);
            this.a = kd6Var;
            kd6Var.n = false;
            for (int i3 = 0; i3 < clcVarArr.length; i3++) {
                int spanStart = spanned.getSpanStart(clcVarArr[i3]);
                int spanEnd = spanned.getSpanEnd(clcVarArr[i3]);
                this.a.d(getLayout(), spanStart, 0.0f);
                int i4 = getText() != null ? getPaint().baselineShift : 0;
                kd6 kd6Var2 = this.a;
                kd6Var2.o = i4 != 0 ? bm.M(i4 > 0 ? 5.0f : -2.0f) + i4 : 0;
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
        rd6 rd6Var = this.c;
        if (action == 0 || motionEvent.getAction() == 1) {
            int lineForVertical = layout.getLineForVertical(y);
            float f = x;
            int offsetForHorizontal = layout.getOffsetForHorizontal(lineForVertical, f);
            float lineLeft = layout.getLineLeft(lineForVertical);
            if (lineLeft <= f && layout.getLineWidth(lineForVertical) + lineLeft >= f && y >= 0 && y <= layout.getHeight()) {
                Spannable spannable = (Spannable) layout.getText();
                ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                if (clickableSpanArr.length != 0) {
                    rd6Var.e(true);
                    if (motionEvent.getAction() != 0) {
                        if (motionEvent.getAction() == 1) {
                            vd6 vd6Var = this.b;
                            if (vd6Var != null) {
                                CharacterStyle characterStyle = vd6Var.i;
                                ClickableSpan clickableSpan = clickableSpanArr[0];
                                if (characterStyle == clickableSpan) {
                                    clickableSpan.onClick(this);
                                }
                            }
                            this.b = null;
                        }
                        return true;
                    }
                    vd6 vd6Var2 = new vd6(clickableSpanArr[0], null, motionEvent.getX(), motionEvent.getY(), 0);
                    this.b = vd6Var2;
                    vd6Var2.d(771751935);
                    rd6Var.a(this.b, null);
                    int spanStart = spannable.getSpanStart(this.b.i);
                    int spanEnd = spannable.getSpanEnd(this.b.i);
                    kd6 b = this.b.b();
                    b.d(layout, spanStart, 0.0f);
                    layout.getSelectionPath(spanStart, spanEnd, b);
                    return true;
                }
            }
        }
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            rd6Var.e(true);
            this.b = null;
        }
        return super.onTouchEvent(motionEvent);
    }
}
