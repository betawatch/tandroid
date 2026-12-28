// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.text.Editable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.MotionEvent;
import java.util.ArrayList;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class irf extends EditTextBoldCursor {
    public final sn Q1;
    public final sn R1;
    public float S1;
    public float T1;
    public final /* synthetic */ mrf U1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public irf(mrf mrfVar, Context context) {
        super(context);
        this.U1 = mrfVar;
        this.Q1 = new sn(180L, this, h63.h);
        this.R1 = new sn(320L, this, mrf.W);
        this.S1 = 1.0f;
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor
    public final void n(Canvas canvas, GradientDrawable gradientDrawable) {
        gradientDrawable.setCornerRadius(nm.O(1.5f));
        int lineBaseline = getLayout().getLineBaseline(0);
        Rect bounds = gradientDrawable.getBounds();
        float f = lineBaseline;
        int round = Math.round(((bounds.top - lineBaseline) * this.S1) + f);
        int round2 = Math.round(((bounds.bottom - lineBaseline) * this.S1) + f);
        int i = bounds.left;
        int width = bounds.width();
        if (this.T1 > 0.0f) {
            float f2 = i;
            i = Math.round((((((((getWidth() + getScrollX()) - getCompoundPaddingLeft()) - getCompoundPaddingRight()) - getPaint().measureText("0")) - width) - f2) * this.T1) + f2);
        }
        gradientDrawable.setBounds(i, round, width + i, round2);
        gradientDrawable.draw(canvas);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0082  */
    @Override // org.telegram.ui.Components.EditTextBoldCursor, rx3, android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        float lineLeft;
        int size;
        Editable text = getText();
        int max = Math.max(TextUtils.indexOf((CharSequence) text, '.'), TextUtils.indexOf((CharSequence) text, ','));
        int i = 0;
        this.S1 = this.Q1.f(false, (max < 0 || getSelectionStart() <= max) ? 1.0f : 0.6363636f);
        this.T1 = this.R1.e(length() == 0);
        super.onDraw(canvas);
        mrf mrfVar = this.U1;
        if (mrfVar.M >= 1.0f) {
            return;
        }
        TextPaint paint = getPaint();
        float textSize = paint.getTextSize();
        float compoundPaddingLeft = getCompoundPaddingLeft();
        if (length() != 0) {
            if (getLayout() != null) {
                lineLeft = getLayout().getLineLeft(0);
            }
            float f = compoundPaddingLeft;
            int baseline = getBaseline();
            ArrayList arrayList = mrfVar.P;
            size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                krf krfVar = (krf) obj;
                paint.setTextSize(krfVar.b ? (28.0f * textSize) / 44.0f : textSize);
                krfVar.c.b(canvas, paint, krfVar.a, f, baseline);
            }
            paint.setTextSize(textSize);
        }
        lineLeft = getScrollX() + mrfVar.R;
        compoundPaddingLeft += lineLeft;
        float f2 = compoundPaddingLeft;
        int baseline2 = getBaseline();
        ArrayList arrayList2 = mrfVar.P;
        size = arrayList2.size();
        while (i < size) {
        }
        paint.setTextSize(textSize);
    }

    @Override // rx3, android.widget.TextView
    public final void onSelectionChanged(int i, int i2) {
        super.onSelectionChanged(i, i2);
        if (i != i2) {
            this.U1.b();
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 0) {
            this.U1.b();
            this.R1.a(length() == 0);
        }
        return super.onTouchEvent(motionEvent);
    }
}
