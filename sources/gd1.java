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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class gd1 extends TextView {
    public dj6 a;
    public oj6 b;
    public final kj6 c;
    public final /* synthetic */ Paint d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gd1(Context context, Paint paint) {
        super(context);
        this.d = paint;
        this.c = new kj6(this);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        dj6 dj6Var = this.a;
        if (dj6Var != null) {
            canvas.drawPath(dj6Var, this.d);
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
            dbe[] dbeVarArr = (dbe[]) spanned.getSpans(0, spanned.length(), dbe.class);
            if (dbeVarArr == null || dbeVarArr.length <= 0) {
                return;
            }
            dj6 dj6Var = new dj6(true);
            this.a = dj6Var;
            dj6Var.n = false;
            for (int i3 = 0; i3 < dbeVarArr.length; i3++) {
                int spanStart = spanned.getSpanStart(dbeVarArr[i3]);
                int spanEnd = spanned.getSpanEnd(dbeVarArr[i3]);
                this.a.d(getLayout(), spanStart, 0.0f);
                int i4 = getText() != null ? getPaint().baselineShift : 0;
                dj6 dj6Var2 = this.a;
                dj6Var2.o = i4 != 0 ? an.M(i4 > 0 ? 5.0f : -2.0f) + i4 : 0;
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
        kj6 kj6Var = this.c;
        if (action == 0 || motionEvent.getAction() == 1) {
            int lineForVertical = layout.getLineForVertical(y);
            float f = x;
            int offsetForHorizontal = layout.getOffsetForHorizontal(lineForVertical, f);
            float lineLeft = layout.getLineLeft(lineForVertical);
            if (lineLeft <= f && layout.getLineWidth(lineForVertical) + lineLeft >= f && y >= 0 && y <= layout.getHeight()) {
                Spannable spannable = (Spannable) layout.getText();
                ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                if (clickableSpanArr.length != 0) {
                    kj6Var.e(true);
                    if (motionEvent.getAction() != 0) {
                        if (motionEvent.getAction() == 1) {
                            oj6 oj6Var = this.b;
                            if (oj6Var != null) {
                                CharacterStyle characterStyle = oj6Var.i;
                                ClickableSpan clickableSpan = clickableSpanArr[0];
                                if (characterStyle == clickableSpan) {
                                    clickableSpan.onClick(this);
                                }
                            }
                            this.b = null;
                        }
                        return true;
                    }
                    oj6 oj6Var2 = new oj6(clickableSpanArr[0], null, motionEvent.getX(), motionEvent.getY(), 0);
                    this.b = oj6Var2;
                    oj6Var2.d(771751935);
                    kj6Var.a(this.b, null);
                    int spanStart = spannable.getSpanStart(this.b.i);
                    int spanEnd = spannable.getSpanEnd(this.b.i);
                    dj6 b = this.b.b();
                    b.d(layout, spanStart, 0.0f);
                    layout.getSelectionPath(spanStart, spanEnd, b);
                    return true;
                }
            }
        }
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            kj6Var.e(true);
            this.b = null;
        }
        return super.onTouchEvent(motionEvent);
    }
}
