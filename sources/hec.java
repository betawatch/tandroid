// default package

import android.text.TextPaint;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class hec extends gec {
    public hec(String str) {
        super(str.replace((char) 8238, ' '), (psb) null);
    }

    @Override // gec, android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setTypeface(pl.o());
        textPaint.setUnderlineText(false);
    }
}
