// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Editable;
import android.text.style.ReplacementSpan;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class lo9 extends ReplacementSpan {
    public final TL_iv.textButton a;
    public pp9 b;
    public View c;
    public int d = xgc.t0;
    public rtb e;

    public lo9(TL_iv.textButton textbutton) {
        this.a = textbutton;
    }

    public static boolean c(TL_keyboard.InlineButtonType inlineButtonType) {
        return (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl) || (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy) || (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile);
    }

    public final void a(int i, rtb rtbVar, View view) {
        View view2;
        pp9 pp9Var = this.b;
        if (pp9Var != null && (view2 = this.c) != null) {
            pp9Var.h = null;
            pp9Var.a.a.h(view2);
        }
        this.c = view;
        this.d = i;
        this.e = rtbVar;
        this.b = null;
        b();
    }

    public final pp9 b() {
        if (this.b == null) {
            int i = this.d;
            int M = ol.M(240.0f);
            pp9 pp9Var = new pp9(new qq9(i, M, this.e), M, this.a, Boolean.FALSE);
            this.b = pp9Var;
            View view = this.c;
            if (view != null) {
                pp9Var.a(view);
            }
        }
        return this.b;
    }

    public final void d(Editable editable) {
        int spanStart = editable.getSpanStart(this);
        int spanEnd = editable.getSpanEnd(this);
        if (spanStart < 0 || spanEnd <= spanStart) {
            return;
        }
        for (ReplacementSpan replacementSpan : (ReplacementSpan[]) editable.getSpans(spanStart, spanEnd, ReplacementSpan.class)) {
            if (replacementSpan != this) {
                int spanStart2 = editable.getSpanStart(replacementSpan);
                int spanEnd2 = editable.getSpanEnd(replacementSpan);
                if (spanStart2 < spanEnd && spanEnd2 > spanStart) {
                    editable.removeSpan(replacementSpan);
                }
            }
        }
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        b().draw(canvas, charSequence, i, i2, f, i3, i4, i5, paint);
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        return b().getSize(paint, charSequence, i, i2, fontMetricsInt);
    }
}
