// default package

import android.text.TextPaint;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class gec extends fec {
    public gec(String str) {
        super(str.replace((char) 8238, ' '), (osb) null);
    }

    @Override // fec, android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setTypeface(ol.o());
        textPaint.setUnderlineText(false);
    }
}
