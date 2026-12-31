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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class lb1 extends TextView {
    public q96 a;
    public ba6 b;
    public final x96 c;
    public final /* synthetic */ Paint d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lb1(Context context, Paint paint) {
        super(context);
        this.d = paint;
        this.c = new x96(this);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        q96 q96Var = this.a;
        if (q96Var != null) {
            canvas.drawPath(q96Var, this.d);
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
            eff[] effVarArr = (eff[]) spanned.getSpans(0, spanned.length(), eff.class);
            if (effVarArr == null || effVarArr.length <= 0) {
                return;
            }
            q96 q96Var = new q96(true);
            this.a = q96Var;
            q96Var.n = false;
            for (int i3 = 0; i3 < effVarArr.length; i3++) {
                int spanStart = spanned.getSpanStart(effVarArr[i3]);
                int spanEnd = spanned.getSpanEnd(effVarArr[i3]);
                this.a.d(getLayout(), spanStart, 0.0f);
                int i4 = getText() != null ? getPaint().baselineShift : 0;
                q96 q96Var2 = this.a;
                q96Var2.o = i4 != 0 ? pm.M(i4 > 0 ? 5.0f : -2.0f) + i4 : 0;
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
        x96 x96Var = this.c;
        if (action == 0 || motionEvent.getAction() == 1) {
            int lineForVertical = layout.getLineForVertical(y);
            float f = x;
            int offsetForHorizontal = layout.getOffsetForHorizontal(lineForVertical, f);
            float lineLeft = layout.getLineLeft(lineForVertical);
            if (lineLeft <= f && layout.getLineWidth(lineForVertical) + lineLeft >= f && y >= 0 && y <= layout.getHeight()) {
                Spannable spannable = (Spannable) layout.getText();
                ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                if (clickableSpanArr.length != 0) {
                    x96Var.e(true);
                    if (motionEvent.getAction() != 0) {
                        if (motionEvent.getAction() == 1) {
                            ba6 ba6Var = this.b;
                            if (ba6Var != null) {
                                CharacterStyle characterStyle = ba6Var.i;
                                ClickableSpan clickableSpan = clickableSpanArr[0];
                                if (characterStyle == clickableSpan) {
                                    clickableSpan.onClick(this);
                                }
                            }
                            this.b = null;
                        }
                        return true;
                    }
                    ba6 ba6Var2 = new ba6(clickableSpanArr[0], null, motionEvent.getX(), motionEvent.getY(), 0);
                    this.b = ba6Var2;
                    ba6Var2.d(771751935);
                    x96Var.a(this.b, null);
                    int spanStart = spannable.getSpanStart(this.b.i);
                    int spanEnd = spannable.getSpanEnd(this.b.i);
                    q96 b = this.b.b();
                    b.d(layout, spanStart, 0.0f);
                    layout.getSelectionPath(spanStart, spanEnd, b);
                    return true;
                }
            }
        }
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            x96Var.e(true);
            this.b = null;
        }
        return super.onTouchEvent(motionEvent);
    }
}
